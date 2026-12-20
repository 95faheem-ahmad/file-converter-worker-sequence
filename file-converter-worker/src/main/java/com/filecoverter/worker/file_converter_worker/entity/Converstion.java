package com.filecoverter.worker.file_converter_worker.entity;

import java.util.Set;

public enum Converstion {

	JPG_TO_PDF(Set.of("jpg", "jpeg", "png")),
	XLS_TO_CSV(Set.of("xls")),
	EXCEL_TO_PDF(Set.of("XLSX", "XLS"));
	


	private final Set<String> allowedExtension;

	Converstion(Set<String> allowedExtension) {
		this.allowedExtension = allowedExtension;
	}

	public boolean isSupported(String extension) {
		if (extension == null)
			return false;
		return allowedExtension.contains(extension.trim().toLowerCase());
	}

}
