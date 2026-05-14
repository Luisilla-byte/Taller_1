
package com.example.Taller.controller;

import com.example.Taller.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.Taller.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@RestController
@RequestMapping("/products")
public class crear_producto {
    @Autowired
    private ProductService service;
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary="Crear producto")
    @ApiResponse(responseCode = "201", description = "Creación exitosa")
    @ApiResponse(responseCode = "400", description = "Error de validación")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    public List<Product> crearProducto(@Valid @RequestBody List<Product> product){
        return  service.crearProducto(product);
    }
    
}
