package klu.Spring_Boot_MVC_Annotations;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
@RequestMapping("/controller")
public class User_Controller {

	@GetMapping("/Welcome")
	//@ResponseBody
	public String display() {
		return "Welcome Controller";
	}
	@GetMapping("/d1")
	//@ResponseBody
	public String display1() {
		return "Controller from display1 method";
	}
	@GetMapping("/d2")
	public String  display2() {
		return "Controller from display2 method";
	}
	@GetMapping(value = "/d4")
	public String display4() {
		return "Controller from display4 method";
	}
	@GetMapping("/d3")
	public String display3() {
		return "Controller from display3 method";
	}
	@GetMapping(path = "/d5")
	public String display5() {
		return "Controller from display5 method";
	}
	@GetMapping(path ="/d6")
	public int display6() {
		return 10;
	}
	//with parameter name @Requestparam   http://localhost:1022/controller/d9?id=12
	@GetMapping("/d9")
	public int display9(@RequestParam("id") int uid) {
		return uid;
	}
	
	@GetMapping("/d11")
	public int display11(@RequestParam("i") int a,@RequestParam("j") int b) {
		return a+b;
	}
	@GetMapping("/d12")
	public String display12(@RequestParam("st") String name) {
		return name;
	}
	//without parameter name @PathVariable  http://localhost:1022/controller/d10/122
	@GetMapping("/d10/{id}")
	public int display10(@PathVariable("id") int uid1) {
		return uid1;
	}
	
}
