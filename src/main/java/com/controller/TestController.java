package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.model.Student;

@Controller
public class TestController {
 
        public String form() {
        	return "form.jsp";
        }
        
        public String display(@ModelAttribute Student student) {
        	
        	System.out.println(student.getId());
        	System.out.println(student.getName());
        	return "display.jsp";
        	
        }
}
