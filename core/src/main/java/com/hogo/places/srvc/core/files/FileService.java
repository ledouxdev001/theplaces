package com.hogo.places.srvc.core.files;

import org.springframework.core.io.Resource;

import java.io.InputStream;

public interface FileService {
   void store(String domainRoot, String directory, InputStream inputStream, String filename);
   Resource getResource(String domainRoot, String directory, String filename);
}
