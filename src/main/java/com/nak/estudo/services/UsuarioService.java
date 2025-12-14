package com.nak.estudo.services;

import org.springframework.stereotype.Service;

import com.nak.estudo.entitys.Usuario;
import com.nak.estudo.repository.UsuarioRepository;

@Service
public class UsuarioService {
     private final UsuarioRepository usuarioRepository;

     public UsuarioService(UsuarioRepository usuarioRepository) {
         this.usuarioRepository = usuarioRepository;
     }

     public void salvaUsuario(Usuario usuario) {
         usuarioRepository.saveAndFlush(usuario);
     }

     public Usuario buscaPorEmail(String email) {
         return usuarioRepository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Usuário não encontrado com email: " + email)
         );
     }

     public void deletePorEmail(String email) {
         Usuario usuario = buscaPorEmail(email);
         usuarioRepository.delete(usuario);
     }
}
