
package com.example.Taller.repository;

import com.example.Taller.entity.Product;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductRepository extends JpaRepository<Product, Long>{
    List<Product> findByCategory(String category); //Buscar o filtrar productos por categoria
    List<Product> findByNameContainingIgnoreCase(String name); //Buscar o filtrar productos por nombres
    
}
