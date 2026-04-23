package com.demo.crud.service;

import com.demo.crud.dto.ProductRequestDTO;
import com.demo.crud.dto.ProductResponseDTO;
import com.demo.crud.exception.ProductNotFoundException;
import com.demo.crud.model.Product;
import com.demo.crud.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    // Criando o logger manualmente (substitui o @Slf4j)
    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository productRepository;

    // Construtor manual (substitui o @RequiredArgsConstructor)
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional
    public ProductResponseDTO create(ProductRequestDTO dto) {
        log.info("Criando produto: {}", dto.getName());

        // Criando o objeto via construtor e setters (substitui o .builder())
        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock() != null ? dto.getStock() : 0);

        Product saved = productRepository.save(product);
        log.info("Produto criado com id: {}", saved.getId());

        return ProductResponseDTO.fromEntity(saved);
    }

    @Transactional(readOnly = true)
    public List<ProductResponseDTO> findAll() {
        log.info("Buscando todos os produtos");
        return productRepository.findAll()
                .stream()
                .map(ProductResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ProductResponseDTO findById(Long id) {
        log.info("Buscando produto com id: {}", id);
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        return ProductResponseDTO.fromEntity(product);
    }

    @Transactional(readOnly = true)
    public List<ProductResponseDTO> findByName(String name) {
        log.info("Buscando produtos com nome contendo: {}", name);
        return productRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(ProductResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional
    public ProductResponseDTO update(Long id, ProductRequestDTO dto) {
        log.info("Atualizando produto com id: {}", id);
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        if (dto.getStock() != null) {
            product.setStock(dto.getStock());
        }

        Product updated = productRepository.save(product);
        return ProductResponseDTO.fromEntity(updated);
    }

    @Transactional
    public void delete(Long id) {
        log.info("Removendo produto com id: {}", id);
        if (!productRepository.existsById(id)) {
            throw new ProductNotFoundException(id);
        }
        productRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<ProductResponseDTO> findLowStock(Integer threshold) {
        log.info("Buscando produtos com estoque <= {}", threshold);
        return productRepository.findLowStock(threshold)
                .stream()
                .map(ProductResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }
}