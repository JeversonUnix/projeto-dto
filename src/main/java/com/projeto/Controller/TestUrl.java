package com.projeto.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestUrl {
	
	
	@GetMapping("/teste")
	public String urlTest() {
		
		return new String("AAAA");
	}

}
