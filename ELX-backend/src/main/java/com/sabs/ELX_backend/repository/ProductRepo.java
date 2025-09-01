package com.sabs.ELX_backend.repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;
import com.sabs.ELX_backend.Models.Product;
@Repository
public interface ProductRepo extends JpaRepository<Product,Integer>  {
  //  public List<Product> findByBrand(String brand) instead of defining a function to search by other features
  // you can write queries -> best option -> queries like JPQL (JPA Query Language) very similar to SQl where we give table names as class names and field names as method data anmes
  @Query("SELECT p from Product p WHERE "+
  "LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword,'%')) OR"+
  "LOWER(p.brand) LIKE LOWER(CONCAT('%', :keyword,'%')) OR"+
  "LOWER(p.category) LIKE LOWER(CONCAT('%', :keyword,'%'))")
  List<Product> searchProducts(String keyword);
}
