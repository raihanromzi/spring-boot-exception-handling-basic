package com.muf.sharingsession.es.controller;

import com.muf.sharingsession.es.constant.ErrorMessage;
import com.muf.sharingsession.es.dto.ApiErrorResponse;
import com.muf.sharingsession.es.dto.ApiSuccessResponse;
import com.muf.sharingsession.es.dto.ProductResponse;
import com.muf.sharingsession.es.exception.ProductNotFoundException;
import com.muf.sharingsession.es.exception.ProductOkException;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/products")
public class ProductRestController {

  @GetMapping("/{id}")
  public ResponseEntity<ApiSuccessResponse<ProductResponse>> getProductById(@PathVariable int id) {
    /*
     SERVICE CALL
    */
    if (id == 1) {
      throw new ProductNotFoundException(
          ErrorMessage.PRODUCT_NOT_FOUND,
          HttpStatus.NOT_FOUND.getReasonPhrase(),
          HttpStatus.NOT_FOUND.value());
    }

    return new ResponseEntity<>(
        new ApiSuccessResponse<>(
            HttpStatus.OK.value(),
            HttpStatus.OK,
            Instant.now(),
            List.of(
                ProductResponse.builder()
                    .id(1)
                    .name("Sample")
                    .price(new BigDecimal(1000))
                    .dateAdded(LocalDate.now())
                    .build())),
        HttpStatus.OK);
  }

  @GetMapping("/error/{id}")
  public ResponseEntity<ApiSuccessResponse<ProductResponse>> getProductErrorCustomById(@PathVariable int id) {
    /*
     SERVICE CALL
    */
    if (id == 1) {
      throw new IllegalArgumentException(ErrorMessage.PRODUCT_NOT_FOUND);
    } else if (id == 2) {
      throw new ProductOkException(ErrorMessage.PRODUCT_OK);
    }

    return new ResponseEntity<>(
        new ApiSuccessResponse<>(
            HttpStatus.OK.value(),
            HttpStatus.OK,
            Instant.now(),
            List.of(
                ProductResponse.builder()
                    .id(1)
                    .name("Sample")
                    .price(new BigDecimal(1000))
                    .dateAdded(LocalDate.now())
                    .build())),
        HttpStatus.OK);
  }

  /*
     1. EXCEPTION HANDLER
  */
  @ExceptionHandler(ProductNotFoundException.class)
  public ResponseEntity<ApiErrorResponse> handleProductException(ProductNotFoundException ex) {

    return new ResponseEntity<>(
        new ApiErrorResponse(
            HttpStatus.NOT_FOUND.value(), HttpStatus.NOT_FOUND, ex.getMessage(), Instant.now()),
        HttpStatus.NOT_FOUND);
  }
}
