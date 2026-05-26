package com.arunit.rest;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.arunit.dto.ProductCategoryDto;
import com.arunit.dto.ProductDto;
import com.arunit.response.ApiResponse;
import com.arunit.service.ProductService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class ProductRestController {
	
	@Autowired
	private ProductService productService;
	
	@GetMapping("/categories")
	public ResponseEntity<ApiResponse<List<ProductCategoryDto>>> productcategories(){
		List<ProductCategoryDto> allCategories = productService.findAllCategories();
		ApiResponse<List<ProductCategoryDto>> response = new ApiResponse<>();
		
		if(!allCategories.isEmpty()) {
			response.setStatus(200);
			response.setMessage("Fetched Categories Successfully");
			response.setData(allCategories);
			return new  ResponseEntity<ApiResponse<List<ProductCategoryDto>>>(response,HttpStatus.OK);
		}else {
			
			response.setStatus(500);
			response.setMessage("Fetched Categories Failed");
			response.setData(null);
			return new  ResponseEntity<ApiResponse<List<ProductCategoryDto>>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	@GetMapping("/products/{categoryId}")
	public ResponseEntity<ApiResponse<List<ProductDto>>> products(@PathVariable Long categoryId){
		List<ProductDto> products = productService.findProductByCategoryId(categoryId);
		ApiResponse<List<ProductDto>> response = new ApiResponse<>();
		if(!products.isEmpty()) {
			response.setStatus(200);
			response.setMessage("Products Fetched Succesfully");
			response.setData(products);
			return new ResponseEntity<ApiResponse<List<ProductDto>>>(response, HttpStatus.OK);
		}else {
				response.setStatus(200);
				response.setMessage("No Products Availeble");
				response.setData(Collections.emptyList());
				return new ResponseEntity<>(response, HttpStatus.OK);
		}}
	@GetMapping("/productsByName/{name}")
	public ResponseEntity<ApiResponse<List<ProductDto>>> getProductsByName(@PathVariable String name) {
	    List<ProductDto> products = productService.findByProductName(name);
	    ApiResponse<List<ProductDto>> response = new ApiResponse<>();

	    if (products == null || products.isEmpty()) {
	        response.setStatus(404);
	        response.setMessage("No products found with name: " + name);
	        response.setData(Collections.emptyList());

	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	    }

	    response.setStatus(200);
	    response.setMessage("Products fetched successfully");
	    response.setData(products);

	    return ResponseEntity.ok(response);
	}

	
	
	
	
/*@GetMapping("/productsByName/{name}")
public ResponseEntity<ApiResponse<List<ProductDto>>> getsProductsByName(@PathVariable String name){
	
	List<ProductDto> productt = productService.findByProductName(name);
	ApiResponse<List<ProductDto>> response = new ApiResponse<>();
	
	if(!productt.isEmpty()) {
		response.setStatus(200);
		response.setMessage("Products Fetched Succesfully");
		response.setData(productt);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}else {
			response.setStatus(404);
			response.setMessage("Products Fetched Failed");
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	}
}*/

/*@GetMapping("/product/{productId}")
public ResponseEntity<ApiResponse<ProductDto>> getProductByProductId(@PathVariable Long productId){
	ApiResponse<ProductDto> response = new ApiResponse<>();
	 ProductDto product = productService.findByProductId(productId);
	if(product !=null) {
		response.setStatus(200);
		response.setMessage("Product Fetched Succesfully");
		response.setData(product);
		return new ResponseEntity<ApiResponse<ProductDto>>(response, HttpStatus.OK);
	}else {
			response.setStatus(500);
			response.setMessage("No products found with ID");
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	}
}*/
	
	
	
	
	@GetMapping("/product/{productId}")
	public ResponseEntity<ApiResponse<ProductDto>> getProductByProductId(
	        @PathVariable Long productId) {

	    ApiResponse<ProductDto> response = new ApiResponse<>();
	    ProductDto product = productService.findByProductId(productId);

	    if (product != null) {
	        response.setStatus(200);
	        response.setMessage("Product fetched successfully");
	        response.setData(product);
	        return ResponseEntity.ok(response);
	    } 

	    response.setStatus(404);
	    response.setMessage("No products found with ID " + productId);
	    response.setData(null);
	    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

}












