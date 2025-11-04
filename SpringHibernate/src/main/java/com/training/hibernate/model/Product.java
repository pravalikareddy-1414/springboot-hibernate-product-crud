package com.training.hibernate.model;  // you can keep this, though usually it's ...entity

import jakarta.persistence.*;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // remove if you want to set pid manually
    private Integer pid;

    @Column(nullable = false)
    private String name;

    private Integer quantity;

    public Product() {} // required by JPA

    // getters/setters
    public Integer getPid() { return pid; }
    public void setPid(Integer pid) { this.pid = pid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}