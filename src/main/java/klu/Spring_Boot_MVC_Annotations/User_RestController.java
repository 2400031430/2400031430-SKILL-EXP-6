package klu.Spring_Boot_MVC_Annotations;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/restcontroller")
public class User_RestController {
	@GetMapping("/d7")
public String display7() {
	return "Rest Controller from display7 method";
	
}
	@GetMapping("/d8")
	public String display8() {
		return "Rest Controller from display8 method";
		
	}
}
