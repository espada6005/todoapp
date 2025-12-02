package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello2Controller {
	@GetMapping("/hello2")
	public String syaHello(@RequestParam("name") String name) {
		return "Hello, world! " + " こんにちは " + name + " さん！";
	}
}
