package com.hogo.places.srvc.controller.file;

import com.hogo.places.srvc.controller.file.ValidImageHeightAndWidth;
import com.hogo.places.srvc.core.image.ImageServiceException;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class ImageHeightAndWidthValidator implements ConstraintValidator<ValidImageHeightAndWidth, MultipartFile> {
   @Override
   public void initialize(ValidImageHeightAndWidth constraintAnnotation) {

   }

   @Override
   public boolean isValid(MultipartFile value, ConstraintValidatorContext context) {
      boolean result = true;
      try {
         InputStream ipStr = new BufferedInputStream(new ByteArrayInputStream(value.getBytes()));
         BufferedImage bufferedImage = ImageIO.read(ipStr);
         if(bufferedImage.getHeight() < 440 || bufferedImage.getWidth() < 670) {
            result = false;
         }
      }catch (IOException e){
         throw new ImageServiceException(e);
      }
      return result;
   }
}
