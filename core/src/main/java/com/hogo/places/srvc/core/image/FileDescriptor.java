package com.hogo.places.srvc.core.image;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.File;
import java.io.InputStream;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FileDescriptor {

   private String originalFilename;
   private String filename;
   private String extension;
   private String mimeType;
   private File file;
   private long size;
   private InputStream inputStream;
}
