package com.muf.sharingsession.es.dto;

import java.time.Instant;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.http.HttpStatus;

@EqualsAndHashCode(callSuper = true)
@Data
public class ApiSuccessResponse<T> extends BaseApiResponse {
  public List<T> data;

  public ApiSuccessResponse(
    int status, HttpStatus message, Instant timestamp, List<T> data) {
    super(status, message, timestamp);
    this.data = data;
  }
}

