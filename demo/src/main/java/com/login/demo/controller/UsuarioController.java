package com.login.demo.controller;
import com.login.demo.model.Usuario;
import com.login.demo.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")

public class UsuarioController {

    @Autowired
    private UsuarioService service;

    @PostMapping("/login")
    public String login(@RequestBody Usuario usuario) {

        Usuario u = service.login(
                usuario.getCorreo(),
                usuario.getPassword()
        );

        if(u != null) {
            return "LOGIN CORRECTO";
        }

        return "CREDENCIALES INCORRECTAS";
    }
    
    @GetMapping
    public List<Usuario> listar() {
        return service.listar();
    }

    @PostMapping
    public Usuario guardar(@RequestBody Usuario usuario) {
        return service.guardar(usuario);
    }

    @GetMapping("/{id}")
    public Usuario buscar(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Usuario actualizar(@PathVariable Integer id,
                               @RequestBody Usuario usuario) {

        return service.actualizar(id, usuario);
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Integer id) {

        service.eliminar(id);

        return "Usuario eliminado";
    }

}