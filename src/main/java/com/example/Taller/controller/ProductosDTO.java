
package com.example.Taller.controller;

import com.example.Taller.dto.ProductDTO;
import com.example.Taller.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductosDTO {
    @Autowired
    private ProductService service;
    @Operation(summary = "Listar productos más seguro")
    @ApiResponse(responseCode = "200", description ="Consulta exitosa")
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    @GetMapping("/dto")
    public List<ProductDTO> listarDTO(){
            return service.listarDTO();
    }
    
    
}
