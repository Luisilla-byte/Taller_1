
package com.example.Taller.controller;

import com.example.Taller.entity.Product;
import com.example.Taller.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class buscarPorCategoria {
    @Autowired
    private ProductService service;
    @GetMapping("/category/{category}")
    @Operation(summary = "Buscar por Categoría")
    @ApiResponse(responseCode = "200", description ="Consulta exitosa")
    @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    public List<Product> buscarCategoria(@PathVariable String category){
        return service.buscarPorCategoria(category);
    }
}
