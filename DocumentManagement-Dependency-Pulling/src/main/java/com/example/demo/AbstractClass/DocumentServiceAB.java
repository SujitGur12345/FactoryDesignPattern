package com.example.demo.AbstractClass;

import com.example.demo.services.DocumentServices;

abstract public class DocumentServiceAB  implements DocumentServices{

	@Override                         //Duplicate Code
	public void readData() {
		// TODO Auto-generated method stub
		System.out.println("Read Data From DB");
	}



}
