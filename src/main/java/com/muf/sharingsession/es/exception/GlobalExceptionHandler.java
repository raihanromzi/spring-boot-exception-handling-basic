package com.muf.sharingsession.es.exception;

import com.muf.sharingsession.es.dto.ApiErrorResponse;
import java.time.Instant;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.Nullable;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/*
 2. GLOBAL EXCEPTION HANDLER
*/

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
  /*
  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<ApiErrorResponse> handleProductException(IllegalArgumentException ex) {

    return new ResponseEntity<>(
        new ApiErrorResponse(
            HttpStatus.INTERNAL_SERVER_ERROR.value(),
            HttpStatus.INTERNAL_SERVER_ERROR,
            ex.getMessage(),
            Instant.now()),
        HttpStatus.INTERNAL_SERVER_ERROR);
  }
   */

  /*
   3. ResponseEntityExceptionHandler
  */
  @Nullable
  @Override
  protected ResponseEntity<Object> handleHttpRequestMethodNotSupported(
      HttpRequestMethodNotSupportedException ex,
      HttpHeaders headers,
      HttpStatusCode status,
      WebRequest request) {
    return new ResponseEntity<>(
        new ApiErrorResponse(
            HttpStatus.INTERNAL_SERVER_ERROR.value(),
            HttpStatus.INTERNAL_SERVER_ERROR,
            ex.getMessage(),
            Instant.now()),
        HttpStatus.INTERNAL_SERVER_ERROR);
  }
}
