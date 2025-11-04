// com/training/hibernate/dao/ProductDao.java
package com.training.hibernate.dao;

import com.training.hibernate.model.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public class ProductDao {

  @PersistenceContext
  private EntityManager em;

  private Session session() {
    // Hibernate Session bound to current transaction by Spring
    return em.unwrap(Session.class);
  }

  @Transactional
  public String saveProduct(Product product) {
    session().persist(product);
    return "Product details saved";
  }

  @Transactional(readOnly = true)
  public List<Product> getProducts() {
    return session()
        .createQuery("from Product", Product.class)
        .getResultList();
  }

  @Transactional(readOnly = true)
  public Optional<Product> findProduct(Integer pid) {
    return Optional.ofNullable(session().get(Product.class, pid));
  }

  @Transactional
  public String deleteProduct(Integer pid) {
    Product pr = session().get(Product.class, pid);
    if (pr == null) return "Product not found";
    session().remove(pr);
    return "Product deleted";
  }
}
