package com.muf.sharingsession.es.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class ProductResponse {
  private int id;
  private String name;
  private BigDecimal price;
  private LocalDate dateAdded;
}
