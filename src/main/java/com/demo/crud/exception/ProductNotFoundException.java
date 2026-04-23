package com.demo.crud.exception;

/**
 * Exceção de domínio lançada quando um produto não é encontrado.
 *
 * Estende RuntimeException (unchecked) para não poluir assinaturas de método.
 * Será capturada pelo GlobalExceptionHandler e mapeada para HTTP 404.
 */
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(Long id) {
        super("Produto não encontrado com id: " + id);
    }
}