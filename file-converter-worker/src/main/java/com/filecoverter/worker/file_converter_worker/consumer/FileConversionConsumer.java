package com.filecoverter.worker.file_converter_worker.consumer;

import java.util.concurrent.TimeUnit;

import org.springframework.scheduling.annotation.Scheduled;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@AllArgsConstructor
public class FileConversionConsumer {

	@Scheduled(fixedRate = 30, timeUnit = TimeUnit.SECONDS)
	public void processFileConverted() {
   
		long start = System.currentTimeMillis();
		try {
       
			log.info("Schedular execution start : At : {}",start);
			
		}

		catch (Exception ex) {
			log.error("[processFileConverted] Exception occured {}", ex.getMessage());
		}

		finally {

			log.info("Schedular execution Completed :At: {}", System.currentTimeMillis()-start);
		}

	}
}
