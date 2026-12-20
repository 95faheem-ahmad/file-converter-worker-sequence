package com.filecoverter.worker.file_converter_worker.processon;

import org.springframework.stereotype.Component;

import com.filecoverter.worker.file_converter_worker.entity.Converstion;

@Component
public class JpgToPdfConverter implements FileConverter {

	public void convert() {
		
		
	}

	@Override
	public String getContentType() {
	
		return Converstion.JPG_TO_PDF.name();
	}
}
