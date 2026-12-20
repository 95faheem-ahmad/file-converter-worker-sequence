package com.filecoverter.worker.file_converter_worker.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.filecoverter.worker.file_converter_worker.entity.ConversionJob;

import jakarta.transaction.Transactional;

public interface ConversionJobRepo extends JpaRepository<ConversionJob, UUID> {

	@Query(value = "SELECT * FROM conversion_job WHERE job_status IN ('QUEUED', 'FAILED') AND attempt < 3", nativeQuery = true)
	List<ConversionJob> fetchEligibleJob();

	@Modifying
	@Transactional
	@Query(value = "UPDATE conversion_job SET job_status = 'PROCESSING' WHERE id IN (:jobsIds)")

	void updateJobStatus(List<UUID> jobsIds);

}
