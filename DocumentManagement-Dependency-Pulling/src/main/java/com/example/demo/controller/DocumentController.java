package com.example.demo.controller;

import org.springframework.context.ApplicationContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.services.DocumentServices;
import com.example.demo.services.pdfService;
import com.example.demo.services.wordService;

@RestController
public class DocumentController {

	@Autowired
	ApplicationContext factory;
	DocumentServices ds;
	
	@GetMapping("print/{type}")
	String pirntInvoice(@PathVariable String type) {
		
		if(type.equals("pdfService"))
			 ds = (pdfService)factory.getBean(type);		//Dependency Pulling using Spring Object known as ApplicationContext
		                
		if(type.equals("wordService"))
			 ds = (wordService)factory.getBean(type);
		
		ds.readData();
	    ds.processData();
		return ds.printData();
		                 
		                 
		//return "null";
	}
}
