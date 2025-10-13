package com.api.e_commerce.service;

import com.api.e_commerce.dto.PedidoDTO;
import com.api.e_commerce.exception.PedidoNotFoundException;
import com.api.e_commerce.exception.UsuarioNotFoundException;
import com.api.e_commerce.model.Pedido;
import com.api.e_commerce.model.Usuario;
import com.api.e_commerce.repository.PedidoRepository;
import com.api.e_commerce.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PedidoService {
    
    private final PedidoRepository pedidoRepository;
    private final UsuarioRepository usuarioRepository;
    
    @Transactional(readOnly = true)
    public List<PedidoDTO> getAllPedidos() {
        return pedidoRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public PedidoDTO getPedidoById(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new PedidoNotFoundException(id));
        return convertToDTO(pedido);
    }
    
    @Transactional(readOnly = true)
    public List<PedidoDTO> getPedidosByUsuarioId(Long usuarioId) {
        return pedidoRepository.findByUsuarioId(usuarioId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public PedidoDTO createPedido(PedidoDTO pedidoDTO) {
        Usuario usuario = usuarioRepository.findById(pedidoDTO.getUsuarioId())
                .orElseThrow(() -> new UsuarioNotFoundException(pedidoDTO.getUsuarioId()));
        
        Pedido pedido = new Pedido();
        pedido.setDetalle(pedidoDTO.getDetalle());
        pedido.setUsuario(usuario);
        
        Pedido savedPedido = pedidoRepository.save(pedido);
        return convertToDTO(savedPedido);
    }
    
    @Transactional
    public PedidoDTO updatePedido(Long id, PedidoDTO pedidoDTO) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new PedidoNotFoundException(id));
        
        pedido.setDetalle(pedidoDTO.getDetalle());
        
        if (pedidoDTO.getUsuarioId() != null && 
            !pedido.getUsuario().getId().equals(pedidoDTO.getUsuarioId())) {
            Usuario usuario = usuarioRepository.findById(pedidoDTO.getUsuarioId())
                    .orElseThrow(() -> new UsuarioNotFoundException(pedidoDTO.getUsuarioId()));
            pedido.setUsuario(usuario);
        }
        
        Pedido updatedPedido = pedidoRepository.save(pedido);
        return convertToDTO(updatedPedido);
    }
    
    @Transactional
    public void deletePedido(Long id) {
        if (!pedidoRepository.existsById(id)) {
            throw new PedidoNotFoundException(id);
        }
        pedidoRepository.deleteById(id);
    }
    
    private PedidoDTO convertToDTO(Pedido pedido) {
        PedidoDTO dto = new PedidoDTO();
        dto.setId(pedido.getId());
        dto.setDetalle(pedido.getDetalle());
        
        if (pedido.getUsuario() != null) {
            dto.setUsuarioId(pedido.getUsuario().getId());
            dto.setUsuarioNombre(pedido.getUsuario().getNombre());
            dto.setUsuarioEmail(pedido.getUsuario().getEmail());
        }
        
        return dto;
    }
}
