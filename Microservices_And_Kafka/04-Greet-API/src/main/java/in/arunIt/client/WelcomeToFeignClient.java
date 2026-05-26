package in.arunIt.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="WELCOME-API")

public interface WelcomeToFeignClient {
	
	@GetMapping("/welcome")
	public String invokeWelComeApi();
	

}
