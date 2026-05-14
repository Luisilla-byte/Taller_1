
package com.example.Taller.service;
import com.example.Taller.repository.ProductRepository;
import com.example.Taller.entity.Product;
import com.example.Taller.dto.ProductDTO;
import com.example.Taller.exception.ProductoNoEncontrado;
import org.springframework.data.domain.Pageable;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;


@Service
public class ProductService {
    @Autowired
    private ProductRepository repository;
    //Listar los productos
    public Page<Product> getProducts(Pageable pageable){
        return repository.findAll(pageable);
    }
    //Obtener Producto por Id
    public Product getProductById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> 
                        new ProductoNoEncontrado("Producto no encontrado"));
    }
    //Crear producto
    public List<Product> crearProducto(List<Product> product){
        for(Product p : product){
            p.setCreatedAt(LocalDateTime.now());
        }
        return repository.saveAll(product);
    }
    //Actualizar el producto
    public Product ActualizarProducto(Long id, Product product){
        Product productoExistente = repository.findById(id).orElse(null);
        if (productoExistente != null){
            productoExistente.setName(product.getName());
            productoExistente.setDescription(product.getDescription());
            productoExistente.setPrice(product.getPrice());
            productoExistente.setStock(product.getStock());
            productoExistente.setCategory(product.getCategory());
            return repository.save(productoExistente);
        
        }
        return null;
    
    }
    public String eliminarProducto (Long id){
        repository.deleteById(id);
        return "Producto Eliminado";
    }
    public List<Product> buscarPorCategoria(String category){
        return repository.findByCategory(category);
    }
    public List<Product> buscarPorNombre(String name){
        return repository.findByNameContainingIgnoreCase(name);
    }
    public List<ProductDTO> listarDTO(){
        List<Product> productos = repository.findAll();
        return productos.stream().map(product ->
                new ProductDTO(
                        product.getName(),
                        product.getPrice(),
                        product.getCategory()
                
                )
        ).toList();
    }
    
}

