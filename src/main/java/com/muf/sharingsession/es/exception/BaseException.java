package com.muf.sharingsession.es.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor(force = true)
@Data
public class BaseException extends RuntimeException {
  private final String errorCode;
  private final int status;

  public BaseException(String message, String errorCode, int status) {
    super(message);
    this.errorCode = errorCode;
    this.status = status;
  }
}
