package com.hogo.places.srvc.core.user.images;

import com.hogo.places.srvc.core.image.FileDescriptor;
import com.hogo.places.srvc.core.image.ImageResource;

import java.io.InputStream;
import java.util.Optional;

public interface UserImageService {
   UserImageBean create(Long userId, String clientId, FileDescriptor fileDescriptor);
   void store(Long listingId, InputStream inputStream, String filename);
   ImageResource get(Long userId, String filename, String mimeType);
   void delete(Long userId, Long imageId);
   UserImageBean findProfilePicture(Long userId);
   Optional<UserImageBean> findUserIdAndIdProfilePicture(Long userId, Long imageId);
}
