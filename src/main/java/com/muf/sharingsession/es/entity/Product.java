package com.muf.sharingsession.es.entity;

import com.muf.sharingsession.es.constant.ErrorMessage;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

@Getter
@Setter
@Entity
@Table(name = "products")
public class Product {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "product_id", nullable = false)
  @NotEmpty(message = ErrorMessage.PRODUCT_ID_NOT_NULL)
  private Integer id;

  @Column(name = "name", nullable = false, length = 100)
  @NotBlank(message = ErrorMessage.PRODUCT_NAME_NOT_BLANK)
  private String name;

  @Column(name = "price", nullable = false, precision = 10, scale = 2)
  @DecimalMin(value = "0", message = ErrorMessage.PRODUCT_PRICE_MUST_POSITIVE)
  @NotEmpty(message = "not null")
  private BigDecimal price;

  @ColumnDefault("CURRENT_DATE")
  @Column(name = "date_added")
  @NotEmpty(message = ErrorMessage.PRODUCT_DATE_NOT_NULL)
  private LocalDate dateAdded;
}
