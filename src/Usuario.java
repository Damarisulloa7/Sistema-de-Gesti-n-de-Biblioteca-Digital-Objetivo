/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
package bibliotecadigital;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private final String id;
    private final String nombre;
    private final List<String> isbnsPrestados;

    public Usuario(String id, String nombre) {
        if (id == null || id.trim().isEmpty() || 
            nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("ID y nombre no pueden ser nulos o vacíos");
        }
        this.id = id;
        this.nombre = nombre;
        this.isbnsPrestados = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public List<String> getIsbnsPrestados() { return new ArrayList<>(isbnsPrestados); }

    public void agregarPrestamo(String isbn) {
        isbnsPrestados.add(isbn);
    }

    public void removerPrestamo(String isbn) {
        isbnsPrestados.remove(isbn);
    }
    
    @Override
    public String toString() {
        return "Usuario{" + "id=" + id + ", nombre=" + nombre + 
               ", isbnsPrestados=" + isbnsPrestados + '}';
    }
}
