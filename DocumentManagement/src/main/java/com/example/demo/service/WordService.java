package com.example.demo.service;

public class WordService implements DocumentService{

	@Override
	public void GetData() {
		// TODO Auto-generated method stub
		System.out.println("Fetching Data From DB For Word");
	}

	@Override
	public void ProcessData() {
		// TODO Auto-generated method stub
		System.out.println("Process Data For Word");
	}

	@Override
	public String Print() {
		// TODO Auto-generated method stub
		System.out.println("Print Word");
		return "Word";
	}

}
