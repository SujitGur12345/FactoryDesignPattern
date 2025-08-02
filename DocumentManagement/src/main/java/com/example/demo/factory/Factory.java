package com.example.demo.factory;

import com.example.demo.service.DocumentService;
import com.example.demo.service.ExcelService;
import com.example.demo.service.PdfService;
import com.example.demo.service.WordService;

public class Factory {

	
  public static DocumentService CreateObject(String type){
		
		
	  if (type.equals("pdf")) {
			DocumentService ds = new PdfService();
			ds.GetData();
			ds.ProcessData();
		    return	ds;
		}

		if (type.equals("excel")) {
			DocumentService ds = new ExcelService();
			ds.GetData();
			ds.ProcessData();
		    return	ds;
		}

		if (type.equals("word")) {

			DocumentService ds = new WordService();
			ds.GetData();
			ds.ProcessData();
		    return	ds;
		}
		 
		return null;
	
	}
}
