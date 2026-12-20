package com.filecoverter.worker.file_converter_worker.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.filecoverter.worker.file_converter_worker.entity.ConversionJob;
import com.filecoverter.worker.file_converter_worker.processon.JpgToPdfConverter;
import com.filecoverter.worker.file_converter_worker.processon.XlsToCsvConverter;
import com.filecoverter.worker.file_converter_worker.repository.ConversionJobRepo;
import com.filecoverter.worker.file_converter_worker.repository.FileDetailsRepo;
import com.filecoverter.worker.file_converter_worker.service.FileService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class FileServiceImplementation implements FileService {

	private final FileDetailsRepo fileDetailsRepo;
	private final ConversionJobRepo conversionJobRepo;
	
	private final JpgToPdfConverter jpgToPdfConverter;
	
	private final XlsToCsvConverter xlsToCsvConverter;

	@Override
	public void proessFileConversion() {

		List<ConversionJob> jobs = conversionJobRepo.fetchEligibleJob();

		processWorkder(jobs);
	}

	private void processWorkder(List<ConversionJob> jobs) {
		List<UUID> jobsIds = jobs.stream().map(job -> job.getId()).toList();

		List<UUID> fileIds = jobs.stream().map(job -> job.getFileDetailsId()).toList();

		updateJobStatus(jobsIds);

		jobs.forEach(job -> {

			
			//processConvertor(job);
			
		});

	}

	

//	private void processConvertor(ConversionJob job) {
//		String operation = job.getOperation();
//		
//		switch(operation) {
//		
//		case "JPG_TO_PDF":
//			jpgToPdfConverter.convert();
//			
//		case "XLS_TO_CSV":
//			xlsToCsvConverter.convert();
//		}
//	}

	@Transactional
	private void updateJobStatus(List<UUID> jobsIds) {

		conversionJobRepo.updateJobStatus(jobsIds);
	}

}
