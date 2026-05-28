package com.login.demo.service;

import com.login.demo.model.Usuario;
import com.login.demo.repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    @Override
    public List<Usuario> listar() {
        return repository.findAll();
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        return repository.save(usuario);
    }

    @Override
    public Usuario buscarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Usuario actualizar(Integer id, Usuario usuario) {

        Usuario u = repository.findById(id).orElse(null);

        if (u != null) {

            u.setNombre(usuario.getNombre());
            u.setCorreo(usuario.getCorreo());
            u.setPassword(usuario.getPassword());

            return repository.save(u);
        }

        return null;
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }

    @Override
    public Usuario login(String correo, String password) {

        Usuario usuario = repository.findByCorreo(correo);

        if(usuario != null &&
                usuario.getPassword().equals(password)) {

            return usuario;
        }

        return null;
    }
}