package com.hogo.places.srvc.core;

import java.security.NoSuchAlgorithmException;

public class HashException extends RuntimeException{
   public HashException(String message, NoSuchAlgorithmException noAlgoException){
      super(message, noAlgoException);
   }
}
