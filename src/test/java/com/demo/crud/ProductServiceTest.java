package com.demo.crud;

import com.demo.crud.dto.ProductRequestDTO;
import com.demo.crud.dto.ProductResponseDTO;
import com.demo.crud.exception.ProductNotFoundException;
import com.demo.crud.model.Product;
import com.demo.crud.repository.ProductRepository;
import com.demo.crud.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ProductService - Testes Unitários")
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private Product productFake;
    private ProductRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        // Criando Produto manual (sem builder)
        productFake = new Product();
        productFake.setId(1L);
        productFake.setName("Notebook Dell");
        productFake.setDescription("Core i7, 16GB RAM");
        productFake.setPrice(new BigDecimal("4500.00"));
        productFake.setStock(10);
        productFake.setCreatedAt(LocalDateTime.now());
        productFake.setUpdatedAt(LocalDateTime.now());

        // Criando RequestDTO manual (sem builder)
        requestDTO = new ProductRequestDTO();
        requestDTO.setName("Notebook Dell");
        requestDTO.setDescription("Core i7, 16GB RAM");
        requestDTO.setPrice(new BigDecimal("4500.00"));
        requestDTO.setStock(10);
    }

    @Test
    @DisplayName("Deve criar produto com sucesso")
    void shouldCreateProduct() {
        when(productRepository.save(any(Product.class))).thenReturn(productFake);

        ProductResponseDTO result = productService.create(requestDTO);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Notebook Dell");
        assertThat(result.getPrice()).isEqualByComparingTo("4500.00");
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    @DisplayName("Deve retornar lista de todos os produtos")
    void shouldFindAllProducts() {
        when(productRepository.findAll()).thenReturn(List.of(productFake));

        List<ProductResponseDTO> result = productService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Notebook Dell");
    }

    @Test
    @DisplayName("Deve buscar produto por ID com sucesso")
    void shouldFindProductById() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(productFake));

        ProductResponseDTO result = productService.findById(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Notebook Dell");
    }

    @Test
    @DisplayName("Deve lançar ProductNotFoundException ao buscar ID inexistente")
    void shouldThrowExceptionWhenProductNotFound() {
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.findById(99L))
                .isInstanceOf(ProductNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    @DisplayName("Deve deletar produto com sucesso")
    void shouldDeleteProduct() {
        when(productRepository.existsById(1L)).thenReturn(true);
        doNothing().when(productRepository).deleteById(1L);

        assertThatCode(() -> productService.delete(1L)).doesNotThrowAnyException();
        verify(productRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Deve lançar exceção ao tentar deletar produto inexistente")
    void shouldThrowWhenDeletingNonExistentProduct() {
        when(productRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> productService.delete(99L))
                .isInstanceOf(ProductNotFoundException.class);
    }
}