package com.nak.estudo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nak.estudo.entitys.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
       
      Optional<Usuario> findByEmail(String email);
}
