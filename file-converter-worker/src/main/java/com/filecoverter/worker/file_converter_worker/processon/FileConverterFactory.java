package com.filecoverter.worker.file_converter_worker.processon;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

@Component
public class FileConverterFactory {

	private final Map<String , FileConverter>registry;
	
	public FileConverterFactory(List<FileConverter>converterList) {
		
		this.registry=converterList.stream().collect(
			Collectors.toUnmodifiableMap(FileConverter::getContentType,Function.identity())	
				);
	}
	
	
	public FileConverter getContentType(String type) {
		return Optional.ofNullable(registry.get(type)).orElseThrow(()->new UnsupportedOperationException("No Processing availabel"));
	}
	
}
