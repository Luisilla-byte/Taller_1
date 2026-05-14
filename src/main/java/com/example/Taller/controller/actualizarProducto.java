
package com.example.Taller.controller;

import com.example.Taller.entity.Product;
import com.example.Taller.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class actualizarProducto {
    @Autowired
    private ProductService service;
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar producto")
    @ApiResponse(responseCode = "200", description = "Producto encontrado")
    @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    public Product actualizar_producto(@PathVariable Long id, @Valid @RequestBody Product product){
        return service.ActualizarProducto(id, product);
    
    }
    
}
