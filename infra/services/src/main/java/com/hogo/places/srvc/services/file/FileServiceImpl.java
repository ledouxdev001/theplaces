package com.hogo.places.srvc.services.file;

import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.files.FileService;
import com.hogo.places.srvc.core.image.ImageServiceException;
import com.hogo.places.srvc.core.system.SystemPropertyBean;
import com.hogo.places.srvc.core.system.SystemPropertyRepository;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Optional;


public class FileServiceImpl implements FileService {
   private final SystemPropertyRepository systemPropertyRepository;

   public FileServiceImpl(SystemPropertyRepository systemPropertyRepository) {
      this.systemPropertyRepository = systemPropertyRepository;
   }

   @Transactional(propagation = Propagation.NEVER)
   @Override
   public void store(String domainRoot, String directory, InputStream inputStream, String filename) {
      Path baseListingPath = Paths.get(getRoot(domainRoot), directory);
      File rootFile = baseListingPath.toFile();
      if(!rootFile.isDirectory() || !rootFile.exists()) {
         try {
            java.nio.file.Files.createDirectories(baseListingPath);
         } catch (IOException e) {
            throw new ImageServiceException(e);
         }
      }

      try {
         java.nio.file.Files.copy(inputStream, baseListingPath.resolve(filename), StandardCopyOption.REPLACE_EXISTING);
      } catch (IOException e) {
         throw new ImageServiceException(e);
      }
   }

   @Transactional(propagation = Propagation.NEVER)
   @Override
   public Resource getResource(String domainRoot, String directory, String filename) {
      String root = getRoot(domainRoot);
      Path path = Paths.get(root);
      File rootFile = path.toFile();
      if(!rootFile.isDirectory() || !rootFile.exists()) {
         throw new ResourceNotFound(root + " not found");
      }
      try {
         Path baseListingPath = path.resolve(directory);
         Path file = baseListingPath.resolve(filename);
         Resource resource = new UrlResource(file.toUri());

         if (resource.exists() || resource.isReadable()) {
            return resource;
         } else {
            throw new ResourceNotFound(file.toFile()
                    .getAbsolutePath() + " not found");
         }
      } catch (MalformedURLException e) {
         throw new ImageServiceException("Error: " + e.getMessage());
      }
   }

   private String getRoot(String domainRoot) {
      Optional<SystemPropertyBean> optional = systemPropertyRepository.findByName("home.path");
      if(optional.isEmpty()) {
         throw new ImageServiceException("property 'home.path' not found");
      }

      return optional.get()
              .getValue()
              + FileSystems.getDefault().getSeparator() +
              domainRoot;
   }
}