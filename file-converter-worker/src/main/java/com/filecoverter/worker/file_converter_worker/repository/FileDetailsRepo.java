package com.filecoverter.worker.file_converter_worker.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filecoverter.worker.file_converter_worker.entity.FileDetails;



public interface FileDetailsRepo extends JpaRepository <FileDetails,UUID> {

}
