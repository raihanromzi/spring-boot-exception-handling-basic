package com.muf.sharingsession.es.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/*
  3. @RESPONSESTATUS
 */
@ResponseStatus(value = HttpStatus.OK)
public class ProductOkException extends RuntimeException {
  public ProductOkException(String message) {
    super(message);
  }
}

