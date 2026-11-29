package com.ucb.tdd;

import java.util.ArrayList;
import java.util.List;

public class UsuarioService {

    private List<Usuario> usuarios = new ArrayList<>();
    private int siguienteId = 1;

    public Usuario crearUsuario(String nombre, String correo, String rol) throws Exception {

        if (nombre == null || nombre.equals("")) {
            throw new Exception("El nombre es obligatorio");
        }
        if (existeCorreo(correo)) {
            throw new Exception("El correo ya existe");
        }
        Usuario usuario = new Usuario(siguienteId, nombre, correo, rol);
        siguienteId++;
        usuarios.add(usuario);
        return usuario;
    }

    public Usuario buscarPorId(int id) throws Exception {

        for (Usuario usuario : usuarios) {
            if (usuario.getId() == id) {
                return usuario;
            }
        }
        throw new Exception("Usuario no encontrado");
    }

    public Usuario editarUsuario(int id, String nombre, String correo) throws Exception {

        Usuario usuario = buscarPorId(id);
        if (!correo.equals(usuario.getCorreo()) && existeCorreo(correo)) {
            throw new Exception("El correo ya esta en uso por otro usuario");
        }
        usuario.setNombre(nombre);
        usuario.setCorreo(correo);
        return usuario;
    }

    public void eliminarUsuario(int id, int idAdmin) throws Exception {

        if (id == idAdmin) {
            throw new Exception("No puedes eliminar tu propia cuenta de administrador");
        }
        Usuario usuario = buscarPorId(id);
        usuarios.remove(usuario);
    }

    public Usuario cambiarEstado(int id, String estado, int idAdmin) throws Exception {

        if (id == idAdmin) {
            throw new Exception("No puedes cambiar el estado de tu propia cuenta");
        }
        Usuario usuario = buscarPorId(id);
        usuario.setEstado(estado);
        return usuario;
    }

    public int cantidadUsuarios() {
        return usuarios.size();
    }

    private boolean existeCorreo(String correo) {

        for (Usuario usuario : usuarios) {
            if (usuario.getCorreo().equals(correo)) {
                return true;
            }
        }
        return false;
    }
}
