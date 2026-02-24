package com.hogo.places.srvc.services.user;

import com.hogo.places.srvc.core.ResourceNotFound;
import com.hogo.places.srvc.core.files.FileService;
import com.hogo.places.srvc.core.image.FileDescriptor;
import com.hogo.places.srvc.core.image.ImageResource;
import com.hogo.places.srvc.core.image.ImageServiceException;
import com.hogo.places.srvc.core.system.SystemPropertyBean;
import com.hogo.places.srvc.core.system.SystemPropertyRepository;
import com.hogo.places.srvc.core.user.images.UserImageBean;
import com.hogo.places.srvc.core.user.images.UserImageRepository;
import com.hogo.places.srvc.core.user.images.UserImageService;
import org.springframework.core.io.Resource;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStream;
import java.util.Optional;

public class UserImageServiceImpl implements UserImageService {
   public static final String USER_FILES_ROOT_PATH = "user.files.root-path";
   private final UserImageRepository userImageRepository;
   private final SystemPropertyRepository systemPropertyRepository;
   private final FileService fileService;

   public UserImageServiceImpl(UserImageRepository userImageRepository, SystemPropertyRepository systemPropertyRepository,
                               FileService fileService) {
      this.userImageRepository = userImageRepository;
      this.systemPropertyRepository = systemPropertyRepository;
      this.fileService = fileService;
   }

   @Transactional(readOnly = true)
   @Override
   public Optional<UserImageBean> findUserIdAndIdProfilePicture(Long userId, Long imageId) {
      return userImageRepository.findUserIdAndIdProfilePicture(userId, imageId);
   }

   @Transactional
   @Override
   public UserImageBean create(Long userId, String clientId, FileDescriptor fileDescriptor) {

      UserImageBean userImageBean;
      Optional<UserImageBean> optional = userImageRepository.findByClientId(clientId);
      if(optional.isPresent()) {
         userImageBean = optional.get();
      } else {
         Optional<UserImageBean> actualImageProfile = userImageRepository.findProfilePicture(userId);
         if(actualImageProfile.isPresent()) {
            UserImageBean _actualImageProfile = actualImageProfile.get();
            _actualImageProfile.setDeleted(true);
            userImageRepository.save(_actualImageProfile);
         }

         userImageBean = new UserImageBean();
         userImageBean.setUserId(userId);
         userImageBean.setClientId(clientId);
         userImageBean.setOriginalName(fileDescriptor.getOriginalFilename());
         userImageBean.setExtension(fileDescriptor.getExtension());
         userImageBean.setMimeType(fileDescriptor.getMimeType());
         userImageBean = userImageRepository.save(userImageBean);
      }
      return userImageBean;
   }

   @Transactional(propagation = Propagation.NEVER)
   @Override
   public void store(Long userId, InputStream inputStream, String filename) {
      Optional<SystemPropertyBean> optional = systemPropertyRepository.findByName(USER_FILES_ROOT_PATH);
      if(optional.isEmpty()) {
         throw new ImageServiceException("property '" + USER_FILES_ROOT_PATH + "' not found");
      }
      String domainRoot = optional.get()
              .getValue();
      fileService.store(domainRoot, userId.toString(), inputStream, filename);
   }

   @Transactional(propagation = Propagation.NEVER)
   @Override
   public ImageResource get(Long userId, String filename, String mimeType) {
      Optional<SystemPropertyBean> optional = systemPropertyRepository.findByName(USER_FILES_ROOT_PATH);
      if(optional.isEmpty()) {
         throw new ImageServiceException("property '" + USER_FILES_ROOT_PATH + "' not found");
      }
      String domainRoot = optional.get()
              .getValue();
      Resource resource = fileService.getResource(domainRoot, userId.toString(), filename);

      return ImageResource.builder()
              .filename(filename)
              .resource(resource)
              .contentType(mimeType)
              .build();
   }

   @Override
   public void delete(Long userId, Long imageId) {
      Optional<UserImageBean> optional = userImageRepository.findById(imageId);
      if(optional.isEmpty()) {
         throw new ResourceNotFound("Image (" + imageId + ") not found for user (" + userId + ")");
      }

      UserImageBean userImageBean = optional.get();
      userImageBean.setDeleted(true);
      userImageRepository.save(userImageBean);
   }

   @Override
   public UserImageBean findProfilePicture(Long userId) {
      return userImageRepository.findProfilePicture(userId)
              .orElse(null);
   }
}
