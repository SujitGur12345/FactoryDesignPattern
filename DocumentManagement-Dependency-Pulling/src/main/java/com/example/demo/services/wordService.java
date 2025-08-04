package com.example.demo.services;

import org.springframework.stereotype.Service;

import com.example.demo.AbstractClass.DocumentServiceAB;

@Service
public class wordService extends DocumentServiceAB {

	@Override
	public void processData() {
		// TODO Auto-generated method stub
		System.out.println("Process Data From Word");
		
	}

	@Override
	public String printData() {
		// TODO Auto-generated method stub
		System.out.println("Print Data From Word");
		return "Word";
	}

}
