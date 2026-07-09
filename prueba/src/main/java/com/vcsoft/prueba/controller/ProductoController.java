package com.vcsoft.prueba.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcsoft.prueba.dto.ProductoRequestDTO;
import com.vcsoft.prueba.dto.ProductoResponseDTO;
import com.vcsoft.prueba.service.ProductoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/productos")
@RequiredArgsConstructor
@Slf4j
public class ProductoController {
    
    private final ProductoService productoService;

    @PostMapping
    public ResponseEntity<ProductoResponseDTO> registerProducto(@Valid @RequestBody ProductoRequestDTO request) {

        try {
            ProductoResponseDTO response = productoService.registerProducto(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            log.error("Error al registrar el producto: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @GetMapping
    public ResponseEntity<List<ProductoResponseDTO>> allProductos() {
        
        try {
            return ResponseEntity.ok(productoService.allProductos());
        } catch (RuntimeException e) {
            log.error("Error al obtener los productos: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/menor-consonantes")
    public ResponseEntity<?> productoConMenosConsonantes() {
        
        try {
            return ResponseEntity.ok(productoService.productoConMenosConsonantes());
        } catch (RuntimeException e) {
            log.error("Error al obtener el producto con menos consonantes: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/primo-cercano-minimo")
    public ResponseEntity<?> primoMasCercanoDePrecioMin() {

        try {
            return ResponseEntity.ok(Map.of("primoCercano", productoService.primoMasCercanoDePrecioMin()));
        } catch (RuntimeException e) {
            log.error("Error al obtener el primo más cercano del precio mínimo: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", e.getMessage()));
        }
    }
    
    @GetMapping("/suma-precios")
    public ResponseEntity<?> sumaTotalCantidades() {

        try {
            return ResponseEntity.ok(Map.of("sumaTotal", productoService.sumaTotalCantidades()));
        } catch (RuntimeException e) {
            log.error("Error al obtener la suma total de cantidades: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("message", e.getMessage()));
        }
    }
    
    
}
