package com.example.demo;

import java.util.Arrays;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class Registration2Controller {
	@PostMapping("/register")
	public ModelAndView register(@ModelAttribute RegistData registData,
			ModelAndView mav) {
		StringBuilder sb = new StringBuilder();
		sb.append("名前：" + registData.getName());
		sb.append(",パスワード：" + registData.getPassword());
		sb.append(",性別：" + registData.getGender());
		sb.append(",地域：" + registData.getArea());
		sb.append(",興味のある分野：" + Arrays.toString(registData.getInterest()));
		sb.append(",備考：" + registData.getRemarks().replaceAll("\n", ""));
		mav.setViewName("result");
		mav.addObject("registData", sb.toString());
		return mav;
	}
}
