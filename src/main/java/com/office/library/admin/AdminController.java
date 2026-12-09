package com.office.library.admin;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")	// 공통적인 요소
public class AdminController {
	
	@RequestMapping({"", "/"})	// 공통적인 요소를 뺀 나머지
	public String home() {
		System.out.println("[AdminController] home()");
		
		String nextPage = "admin/home";	// prefix + admin/home + suffix	= /WEB-INF/views/ admin/home .jsp
		
		return nextPage;
		
	}
	
}
