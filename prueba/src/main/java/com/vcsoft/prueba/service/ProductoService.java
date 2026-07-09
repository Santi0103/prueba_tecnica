package com.vcsoft.prueba.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vcsoft.prueba.entity.Producto;
import com.vcsoft.prueba.dto.ProductoRequestDTO;
import com.vcsoft.prueba.dto.ProductoResponseDTO;
import com.vcsoft.prueba.repository.ProductoRepository;
import com.vcsoft.prueba.util.ProductoUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoService {
    
    private final ProductoRepository productoRepository;

    @Transactional
    public ProductoResponseDTO registerProducto(ProductoRequestDTO request) {

        Producto producto = new Producto();
        producto.setNombre(request.getNombre());
        producto.setDescripcion(request.getDescripcion());
        producto.setPrecio(request.getPrecio());
        producto.setCantidad(request.getCantidad());

        return toResponse(productoRepository.save(producto));
    }

    @Transactional(readOnly = true)
    public List<ProductoResponseDTO> allProductos() {
        
        return productoRepository.findAll().stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    // @Transactional(readOnly = true)
    // public ProductoResponseDTO findByProductoId(Long id) {

    //     return toResponse(findOrThrow(id));
    // }
    
    // @Transactional(readOnly = true)
    // public List<ProductoResponseDTO> buscarProductoPorNombre(String nombre) {

    //     return productoRepository.findByNombreContaining(nombre).stream()
    //         .map(this::toResponse).collect(Collectors.toList());
    // }

    @Transactional(readOnly = true)
    public ProductoResponseDTO productoConMenosConsonantes() {

        Producto producto = ProductoUtil.productoConMenosConsonantes(productoRepository.findAll());

        if(producto == null) {
            throw new RuntimeException("No se encontraron productos");
        }
        return toResponse(producto);
    }

    @Transactional(readOnly = true)
    public Long primoMasCercanoDePrecioMin() {

        Long primo = ProductoUtil.primoMasCercanoDePrecioMin(productoRepository.findAll());

        if (primo == null) {
            throw new RuntimeException("No se encontraron productos registrados");
        }
        return primo;
    }

    @Transactional(readOnly = true)
    public Long sumaTotalCantidades() {

        return ProductoUtil.sumaTotalProductos(productoRepository.findAll());
    }

    private ProductoResponseDTO toResponse(Producto p) {
        
        ProductoResponseDTO dto = new ProductoResponseDTO();

        dto.setId(p.getId());
        dto.setNombre(p.getNombre());
        dto.setDescripcion(p.getDescripcion());
        dto.setPrecio(p.getPrecio());
        dto.setCantidad(p.getCantidad());

        return dto;
    }
}
