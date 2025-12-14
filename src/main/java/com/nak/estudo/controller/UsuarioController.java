package com.nak.estudo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nak.estudo.entitys.Usuario;
import com.nak.estudo.services.UsuarioService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {


    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Void> salvarUsuario(@RequestBody Usuario usuario) {
        usuarioService.salvaUsuario(usuario);
      return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Usuario> obterUsuarioPorEmail(@RequestParam String email) {
        
        return ResponseEntity.ok(usuarioService.buscaPorEmail(email));
    }
}
