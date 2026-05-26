package in.arunIt.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import in.arunIt.client.WelcomeToFeignClient;

@RestController
public class GreetRestController {
	
	@Autowired
	private Environment env;
	@Autowired
	private WelcomeToFeignClient welcomeToFeignClient;

	@GetMapping("/greet")
	
	public String greetmsg() {
		
		String Wel = welcomeToFeignClient.invokeWelComeApi();
		
		String property = env.getProperty("server.port");
		String msg="Good Morning("+ property +")";
		return msg + Wel;
	}

}
