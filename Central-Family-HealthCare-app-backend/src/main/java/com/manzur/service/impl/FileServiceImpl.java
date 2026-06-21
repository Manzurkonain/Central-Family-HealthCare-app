package com.manzur.service.impl;

import com.manzur.entity.File;
import com.manzur.repository.FileRepository;
import com.manzur.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class FileServiceImpl implements FileService {

    private final FileRepository fileRepository;

    @Override
    public File uploadFile(String fileName, String contentType, byte[] fileData, UUID uploadedBy) {
        String mockUrl = "http://localhost:8080/api/files/download/" + UUID.randomUUID();
        
        File fileMetadata = File.builder()
                .fileName(fileName)
                .fileType(contentType)
                .fileUrl(mockUrl)
                .uploadedBy(uploadedBy)
                .build();
                
        return fileRepository.save(fileMetadata);
    }

    @Override
    @Transactional(readOnly = true)
    public byte[] downloadFile(UUID fileId) {
        File fileMetadata = fileRepository.findById(fileId)
                .orElseThrow(() -> new IllegalArgumentException("File metadata not found with id: " + fileId));
                
        // Returning mock file bytes for development
        return ("Mock file content for: " + fileMetadata.getFileName()).getBytes();
    }

    @Override
    public void deleteFile(UUID fileId) {
        File fileMetadata = fileRepository.findById(fileId)
                .orElseThrow(() -> new IllegalArgumentException("File metadata not found with id: " + fileId));
                
        fileRepository.delete(fileMetadata);
    }
}
