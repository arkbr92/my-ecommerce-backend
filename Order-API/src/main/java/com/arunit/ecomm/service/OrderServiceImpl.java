package com.arunit.ecomm.service;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.arunit.ecomm.dto.AddressDto;
import com.arunit.ecomm.dto.CustomerDto;
import com.arunit.ecomm.dto.OrderDto;
import com.arunit.ecomm.dto.OrderItemDto;
import com.arunit.ecomm.dto.PaymentCallBackDto;
import com.arunit.ecomm.entity.Address;
import com.arunit.ecomm.entity.Customer;
import com.arunit.ecomm.entity.Order;
import com.arunit.ecomm.entity.OrderItem;
import com.arunit.ecomm.repo.AddressRepo;
import com.arunit.ecomm.repo.CustomerRepository;
import com.arunit.ecomm.repo.OrderItemRepo;
import com.arunit.ecomm.repo.OrderRepo;
import com.arunit.ecomm.request.PurchaseOrderRequest;
import com.arunit.ecomm.respose.PurchaseOrdeeResponse;

import jakarta.transaction.Transactional;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private AddressRepo addressRepo;

    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private OrderItemRepo orderItemRepo;

    @Autowired
    private RazorPayService razorPayService;

    @Autowired
    private EmailService emailService;

    @Override
    @Transactional
    public PurchaseOrdeeResponse createOrder(PurchaseOrderRequest orderRequest) {
        CustomerDto customerDto = orderRequest.getCustomer();
        System.out.println("DEBUG: Incoming Email from Angular: " + customerDto.getEmail());
        AddressDto addressDto = orderRequest.getAddress();
        OrderDto orderDto = orderRequest.getOrder();
        List<OrderItemDto> orderItemsList = orderRequest.getOrderItems();

        // 1. Check/Save Customer
        Customer c = customerRepository.findByEmail(customerDto.getEmail());

        if (c == null) {
            c = new Customer();
            // Map firstName/lastName from Angular to the single 'name' field in your Entity
            String fullName = customerDto.getFirstName() + " " + customerDto.getLastName();
            c.setName(fullName.trim());
            c.setEmail(customerDto.getEmail());
            // c.setPhoneNo(customerDto.getPhoneNo()); // Add this if phone is in your form
            c=customerRepository.save(c);
        }else {
            // Optional: If customer exists, ensure 'c' is the managed version
            c = customerRepository.save(c); 
        }

        // 2. Save Address
        Address address = new Address();
        address.setHouseNum(addressDto.getHouseNum());
        address.setStreet(addressDto.getStreet());
        address.setCity(addressDto.getCity());
        address.setState(addressDto.getState());
        address.setZipCode(addressDto.getZipCode());
        addressRepo.save(address);

        // 3. Initialize Order
        Order neworder = new Order();
        String orderTrackingNumber = generateOrderTrackingNum();
        neworder.setOrderTrackingNum(orderTrackingNumber);

        // 4. RazorPay Integration
        com.razorpay.Order paymentOrder = razorPayService.createPaymentOrder(orderDto.getTotalPrice());
        
        neworder.setRazorPayOrderId(paymentOrder.get("id"));
        neworder.setOrderStatus(paymentOrder.get("status"));
        neworder.setTotalPrice(orderDto.getTotalPrice());
        neworder.setTotalQuantity(orderDto.getTotalQuantity());
        
        // CRITICAL FIX: Explicitly set the email from the DTO to the Order Entity
        neworder.setEmail(customerDto.getEmail());
        
        c.add(neworder);
        neworder.setAddress(address);
        
        // Save Order to get the ID for OrderItems
        orderRepo.save(neworder);

        // 5. Save Order Items
        for (OrderItemDto itemDto : orderItemsList) {
            OrderItem items = new OrderItem();
            BeanUtils.copyProperties(itemDto, items);
            items.setOrder(null);
            items.setOrder(neworder);
            orderItemRepo.save(items);
        }

        return PurchaseOrdeeResponse.builder()
                .razorpayOrderId(paymentOrder.get("id"))
                .orderStatus(paymentOrder.get("status"))
                .orderTrackingNum(orderTrackingNumber)
                .build();
    }

    @Override
    @Transactional
    public PurchaseOrdeeResponse updateOrder(PaymentCallBackDto paymentCallBackDto) {
        Order order = orderRepo.findByRazorPayOrderId(paymentCallBackDto.getRazorpayOrderId());

        if (order == null) {
            return PurchaseOrdeeResponse.builder()
                    .razorpayOrderId(paymentCallBackDto.getRazorpayOrderId())
                    .orderStatus("NOT_FOUND")
                    .build();
        }

        // Update Details
        order.setOrderStatus("Confirmed");
        order.setDeliveryDate(LocalDate.now().plusDays(4)); // Example: 4 days from now
        order.setRazorPayPaymentId(paymentCallBackDto.getRazorpayPaymentId());
        orderRepo.save(order);

        // Send Email
        if (order.getEmail() != null && !order.getEmail().isEmpty()) {
            try {
                String subject = "Order Confirmed - " + order.getOrderTrackingNum();
                String body = "Thank you! Your order has been placed successfully.\n" +
                              "Tracking Number: " + order.getOrderTrackingNum() + "\n" +
                              "Expected Delivery: " + order.getDeliveryDate();
                emailService.sendEmail(order.getEmail(), subject, body);
            } catch (Exception e) {
                System.err.println("SMTP Error: " + e.getMessage());
            }
        }

        return PurchaseOrdeeResponse.builder()
                .razorpayOrderId(paymentCallBackDto.getRazorpayOrderId())
                .orderStatus(order.getOrderStatus())
                .orderTrackingNum(order.getOrderTrackingNum())
                .build();
    }

    @Override
    public List<OrderDto> getOrderByEmail(String email) {
        List<OrderDto> dtosList = new ArrayList<>();
        List<Order> ordersList = orderRepo.findByEmail(email);
        for (Order order : ordersList) {
            OrderDto dto = new OrderDto();
            BeanUtils.copyProperties(order, dto);
            dtosList.add(dto);
        }
        return dtosList;
    }

    public String generateOrderTrackingNum() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String timeStamp = sdf.format(new Date());
        String randomUuid = UUID.randomUUID().toString().substring(0, 5).toUpperCase();
        return "OD" + timeStamp + randomUuid;
    }
}