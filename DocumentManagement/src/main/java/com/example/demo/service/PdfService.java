package com.example.demo.service;

public class PdfService implements DocumentService {

	@Override
	public void GetData() {
		// TODO Auto-generated method stub
		System.out.println("Fetching Data From DB For PDF");
		
	}

	@Override
	public void ProcessData() {
		// TODO Auto-generated method stub
		System.out.println("Process Data From DB For PDF");
	}

	@Override
	public String Print() {
		// TODO Auto-generated method stub
		System.out.println("Print PDF");
		return "PDF ";
	}

	
//	public void GetDataFromDBForPDF(){
//		
//		System.out.println("Fetching Data From DB For PDF");
//	}
//	
//	public void ProcessDataFromDB(){
//		System.out.println("Process Data From DB For PDF");
//	}
//	
//	public String PrintPDF() {
//		
//		return "PDF ";
//	}
}
