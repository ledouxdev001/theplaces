package com.hogo.places.srvc.core.image;

public class ImageServiceException extends RuntimeException {
   public ImageServiceException(String message) {
      super(message);
   }

   public ImageServiceException(String message, Throwable cause) {
      super(message, cause);
   }

   public ImageServiceException(Throwable cause) {
      super(cause);
   }
}
