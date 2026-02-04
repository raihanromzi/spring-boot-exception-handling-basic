package com.muf.sharingsession.es.dto;

import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@Builder
@AllArgsConstructor
@Data
public class BaseApiResponse {
  private int status;
  private HttpStatus message;
  private Instant timestamp;
}


