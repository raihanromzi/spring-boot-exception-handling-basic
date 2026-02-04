package com.muf.sharingsession.es.exception;

public class ProductNotFoundException extends BaseException {
  public ProductNotFoundException(String message, String errorCode, int status) {
    super(message, errorCode, status);
  }
}
