package com.example.motioncart.service;

import com.example.motioncart.dto.ProductDTO;
import com.example.motioncart.entity.Product;
import com.example.motioncart.repository.ProductRepository;
import com.example.motioncart.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class ProductServiceImplTest {
    private ProductRepository repo;
    private ProductServiceImpl service;

    @BeforeEach
    public void setup(){
        repo = Mockito.mock(ProductRepository.class);
        service = new ProductServiceImpl(repo);
    }

    @Test
    public void testCreate(){
        ProductDTO dto = ProductDTO.builder().name("X").description("d").price(10.0).stock(5).build();
        when(repo.save(any(Product.class))).thenAnswer(i -> { Product p = i.getArgument(0); p.setId(1L); return p; });
        Product created = service.create(dto);
        assertNotNull(created.getId());
        assertEquals("X", created.getName());
        verify(repo, times(1)).save(any());
    }

    @Test
    public void testUpdateNotFound(){
        when(repo.findById(1L)).thenReturn(Optional.empty());
        ProductDTO dto = new ProductDTO();
        assertThrows(RuntimeException.class, () -> service.update(1L, dto));
    }
}
