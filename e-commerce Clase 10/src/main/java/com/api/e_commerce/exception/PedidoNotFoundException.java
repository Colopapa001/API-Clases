package com.api.e_commerce.exception;

public class PedidoNotFoundException extends RuntimeException {
    public PedidoNotFoundException(Long id) {
        super("Pedido no encontrado con ID: " + id);
    }
    
    public PedidoNotFoundException(String message) {
        super(message);
    }
}
