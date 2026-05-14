
package com.example.Taller.controller;

import com.example.Taller.entity.Product;
import com.example.Taller.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class listado_productos {
    @Autowired
    private ProductService service;
    //Listar los productos
    @GetMapping
    @Operation(summary = "Listar productos")
    @ApiResponse(responseCode = "200", description ="Consulta exitosa")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    public Page<Product> getProducts(@ParameterObject Pageable pageable){
        return service.getProducts(pageable);
    }
    
}
