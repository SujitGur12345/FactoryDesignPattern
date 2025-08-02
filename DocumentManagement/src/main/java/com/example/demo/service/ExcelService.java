package com.example.demo.service;

public class ExcelService implements DocumentService {

	@Override
	public void GetData() {
		// TODO Auto-generated method stub
		System.out.println("Fetching Data From DB For Excel");
		
	}

	@Override
	public void ProcessData() {
		// TODO Auto-generated method stub
		System.out.println("Process Data For Excel");
	}

	@Override
	public String Print() {
		// TODO Auto-generated method stub
		System.out.println("Print Excel");
		return "Excel";
	}

//	public void GetDataFromDBExcel(){
//		System.out.println("Fetching Data From DB For Excel");
//	}
//	
//	public void ProcessDataForExcel() {
//		System.out.println("Process Data For Excel");
//	}
//	
//	public String PrintExcel() {
//		
//		return "Excel";
//	}
}
