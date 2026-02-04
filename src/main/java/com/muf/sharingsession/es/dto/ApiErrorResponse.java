package com.muf.sharingsession.es.dto;

import java.time.Instant;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.http.HttpStatus;

/*
 POJO (Plan Old Java Object) -> Convert by Jackson to JSON
*/

@EqualsAndHashCode(callSuper = true)
@Data
public class ApiErrorResponse extends BaseApiResponse {
  private List<String> errors;

  public ApiErrorResponse(
      int status, HttpStatus message, List<String> errors, Instant timestamp) {
    super(status, message, timestamp);
    this.errors = errors;
  }

  public ApiErrorResponse(int status, HttpStatus message, String error, Instant timestamp) {
    super(status, message, timestamp);
    errors = Collections.singletonList(error);
  }
}

