/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
package bibliotecadigital;

import java.util.*;
import java.util.stream.Collectors;

public class Biblioteca {
    private final Map<String, Libro> catalogoPorIsbn;
    private final Map<String, Usuario> usuariosPorId;
    private final Set<String> isbnsPrestados;

    public Biblioteca() {
        catalogoPorIsbn = new HashMap<>();
        usuariosPorId = new HashMap<>();
        isbnsPrestados = new HashSet<>();
    }

    public void añadirLibro(Libro libro) {
        catalogoPorIsbn.put(libro.getIsbn(), libro);
    }

    public void quitarLibro(String isbn) {
        if (isbnsPrestados.contains(isbn)) {
            throw new IllegalStateException("No se puede quitar un libro prestado");
        }
        catalogoPorIsbn.remove(isbn);
    }

    public void registrarUsuario(Usuario usuario) {
        usuariosPorId.put(usuario.getId(), usuario);
    }

    public void darBajaUsuario(String id) {
        Usuario usuario = usuariosPorId.get(id);
        if (usuario != null && !usuario.getIsbnsPrestados().isEmpty()) {
            throw new IllegalStateException("No se puede dar de baja a un usuario con libros prestados");
        }
        usuariosPorId.remove(id);
    }

    public void prestarLibro(String idUsuario, String isbn) {
        Usuario usuario = usuariosPorId.get(idUsuario);
        Libro libro = catalogoPorIsbn.get(isbn);

        if (usuario == null || libro == null) {
            throw new IllegalArgumentException("Usuario o libro no encontrado");
        }
        if (isbnsPrestados.contains(isbn)) {
            throw new IllegalStateException("El libro ya está prestado");
        }

        usuario.agregarPrestamo(isbn);
        isbnsPrestados.add(isbn);
    }

    public void devolverLibro(String idUsuario, String isbn) {
        Usuario usuario = usuariosPorId.get(idUsuario);
        if (usuario == null || !usuario.getIsbnsPrestados().contains(isbn)) {
            throw new IllegalArgumentException("Usuario no encontrado o no tiene este libro prestado");
        }

        usuario.removerPrestamo(isbn);
        isbnsPrestados.remove(isbn);
    }

    public List<Libro> buscarPorTitulo(String texto) {
        return catalogoPorIsbn.values().stream()
            .filter(libro -> libro.getTitulo().toLowerCase().contains(texto.toLowerCase()))
            .collect(Collectors.toList());
    }

    public List<Libro> buscarPorAutor(String texto) {
        return catalogoPorIsbn.values().stream()
            .filter(libro -> libro.getAutor().toLowerCase().contains(texto.toLowerCase()))
            .collect(Collectors.toList());
    }

    public List<Libro> buscarPorCategoria(String texto) {
        return catalogoPorIsbn.values().stream()
            .filter(libro -> libro.getCategoria().toLowerCase().contains(texto.toLowerCase()))
            .collect(Collectors.toList());
    }

    public List<String> listarPrestados(String idUsuario) {
        Usuario usuario = usuariosPorId.get(idUsuario);
        if (usuario == null) return Collections.emptyList();
        return usuario.getIsbnsPrestados();
    }
}
