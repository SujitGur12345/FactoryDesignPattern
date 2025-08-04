package com.example.demo.services;

import org.springframework.stereotype.Service;

import com.example.demo.AbstractClass.DocumentServiceAB;

@Service
public class pdfService extends DocumentServiceAB {

	@Override
	public void processData() {
		// TODO Auto-generated method stub
		System.out.println("Process Data From PDF");
		
	}

	@Override
	public String printData() {
		// TODO Auto-generated method stub
		System.out.println("Print Data From PDF");
		return "PDF";
	}

}
