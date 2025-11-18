package demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldControllrr {
	
	@GetMapping("/message")
	public String getMesaage() {
		
		return "hello-world iam Saqlain Raza";
	}

}
