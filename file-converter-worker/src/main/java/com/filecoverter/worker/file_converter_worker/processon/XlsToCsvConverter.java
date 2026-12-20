package com.filecoverter.worker.file_converter_worker.processon;

import org.springframework.stereotype.Component;

import com.filecoverter.worker.file_converter_worker.entity.Converstion;

@Component
public class XlsToCsvConverter implements FileConverter {

	public void convert() {
		
		
	}

	@Override
	public String getContentType() {
		
		return Converstion.EXCEL_TO_PDF.name();
	}
}
