/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bibliotecadigital;

import java.util.stream.Collectors;

public class BibliotecaDigital {

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        
        // Registrar usuarios
        biblioteca.registrarUsuario(new Usuario("U1", "Ana"));
        biblioteca.registrarUsuario(new Usuario("U2", "Luis"));
        
        // Añadir libros
        biblioteca.añadirLibro(new Libro("ISBN-001", "Clean Code", "Robert C. Martin", "Software"));
        biblioteca.añadirLibro(new Libro("ISBN-002", "Effective Java", "Joshua Bloch", "Java"));
        biblioteca.añadirLibro(new Libro("ISBN-003", "Design Patterns", "Erich Gamma", "Software"));
        
        // Prestar libros
        biblioteca.prestarLibro("U1", "ISBN-001");
        biblioteca.prestarLibro("U2", "ISBN-002");
        
        // Listar préstamos de U1
        System.out.println("=== LIBROS PRESTADOS ===");
        System.out.println("Libros prestados a Ana: " + biblioteca.listarPrestados("U1"));
        
        // Devolver libro
        biblioteca.devolverLibro("U1", "ISBN-001");
        System.out.println("Después de devolver, libros prestados a Ana: " + biblioteca.listarPrestados("U1"));
        
        // Búsquedas
        System.out.println("\n=== BÚSQUEDAS ===");
        System.out.println("Búsqueda por autor 'Bloch': " + 
            biblioteca.buscarPorAutor("Bloch").stream()
                .map(Libro::getTitulo)
                .collect(Collectors.toList()));
                
        System.out.println("Búsqueda por categoría 'Software': " + 
            biblioteca.buscarPorCategoria("Software").stream()
                .map(Libro::getTitulo)
                .collect(Collectors.toList()));
        
        // Mostrar todos los libros en el catálogo
        System.out.println("\n=== CATÁLOGO COMPLETO ===");
        biblioteca.buscarPorTitulo("").forEach(System.out::println);
    }
}
