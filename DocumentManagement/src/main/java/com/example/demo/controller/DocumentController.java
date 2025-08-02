package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.factory.Factory;
import com.example.demo.service.DocumentService;
import com.example.demo.service.ExcelService;
import com.example.demo.service.PdfService;
import com.example.demo.service.WordService;

@RestController
public class DocumentController {

	@GetMapping("print/{type}")
	String GetDocumentData(@PathVariable String type) {

//		PdfService ps = new PdfService();
//		           ps.GetDataFromDBForPDF();
//		           ps.ProcessDataFromDB();
//		           
//		return ps.PrintPDF();    

//		ExcelService es = new ExcelService();
//		es.GetDataFromDBExcel();
//		es.ProcessDataForExcel();

		// Calling Service as per Type
//		if (type.equals("pdf")) {
//			DocumentService ds = new PdfService();
//			ds.GetData();
//			ds.ProcessData();
//		    return	ds.Print();
//		}
//
//		if (type.equals("excel")) {
//			DocumentService ds = new ExcelService();
//			ds.GetData();
//			ds.ProcessData();
//		    return	ds.Print();
//		}
//
//		if (type.equals("word")) {
//
//			DocumentService ds = new WordService();
//			ds.GetData();
//			ds.ProcessData();
//		    return	ds.Print();
//		}
		DocumentService ds = Factory.CreateObject(type);
		

		return ds.Print();
	}
}
