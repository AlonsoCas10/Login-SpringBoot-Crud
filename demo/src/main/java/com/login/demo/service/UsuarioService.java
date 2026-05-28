package com.login.demo.service;

import com.login.demo.model.Usuario;

import java.util.List;

public interface UsuarioService {

    List<Usuario> listar();

    Usuario guardar(Usuario usuario);

    Usuario buscarPorId(Integer id);

    Usuario actualizar(Integer id, Usuario usuario);

    void eliminar(Integer id);

    Usuario login(String correo, String password);
}