package com.filecoverter.worker.file_converter_worker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class FileConverterWorkerApplication {

	public static void main(String[] args) {
		SpringApplication.run(FileConverterWorkerApplication.class, args);
	}

}
