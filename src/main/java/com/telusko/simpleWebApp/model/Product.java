package com.telusko.simpleWebApp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor          // ✅ REQUIRED by JPA
@AllArgsConstructor
public class Product {

  @Id
  private Integer prodId;   // ✅ use Integer, not int
  private String prodName;
  private Integer prodPrice;
}
