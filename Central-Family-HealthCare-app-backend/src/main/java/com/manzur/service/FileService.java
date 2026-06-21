package com.manzur.service;

import com.manzur.entity.File;
import java.util.UUID;

public interface FileService {
    File uploadFile(String fileName, String contentType, byte[] fileData, UUID uploadedBy);
    byte[] downloadFile(UUID fileId);
    void deleteFile(UUID fileId);
}
