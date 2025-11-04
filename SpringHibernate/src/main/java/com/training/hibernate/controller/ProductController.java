package com.training.hibernate.controller;

import com.training.hibernate.dao.ProductDao;
import com.training.hibernate.model.Product;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api") // optional base path
public class ProductController {

  private final ProductDao dao;

  public ProductController(ProductDao dao) {
    this.dao = dao;
  }

  @GetMapping("/products")
  public List<Product> findAll() {
    return dao.getProducts();
  }

  @GetMapping("/product/{id}")
  public ResponseEntity<Product> findProduct(@PathVariable("id") Integer id) {
    return dao.findProduct(id)
             .map(ResponseEntity::ok)
             .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping("/product")
  public String save(@RequestBody Product p) {
    return dao.saveProduct(p);
  }

  @DeleteMapping("/product/{id}")
  public String deleteProduct(@PathVariable("id") Integer id) {
    return dao.deleteProduct(id);
  }
}
