/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyectogestionbiblioteca;

import controlador.GestorLibros;
import controlador.GestorPrestamos;
import controlador.GestorUsuarios;
import modelo.Administrador;
import modelo.Categoria;
import modelo.Libro;

/**
 *
 * @author Elizabet
 */
public class ProyectoGestionBiblioteca {

    public static void main(String[] args) {
        
 // Crear gestores
        GestorLibros gestorLibros = new GestorLibros();
        GestorUsuarios gestorUsuarios = new GestorUsuarios();
        GestorPrestamos gestorPrestamos = new GestorPrestamos(gestorLibros, gestorUsuarios);

        // Crear categorías
        Categoria ficcion = new Categoria(1, "Ficción");
        Categoria distopia = new Categoria(2, "Distopía");
        Categoria realismo = new Categoria(3, "Realismo mágico");

        // Registrar libros
        gestorLibros.registrarLibro(new Libro(101, "El Principito", "Antoine de Saint-Exupéry", ficcion, 1943, 5, 5, true));
        gestorLibros.registrarLibro(new Libro(102, "1984", "George Orwell", distopia, 1949, 3, 3, true));
        gestorLibros.registrarLibro(new Libro(103, "Cien años de soledad", "Gabriel García Márquez", realismo, 1967, 4, 4, true));

        // Registrar un préstamo
        System.out.println("\n REGISTRANDO PRÉSTAMO...");
        gestorPrestamos.registrarPrestamo(101, "Elizabet");

        // Mostrar libros tras el préstamo
        System.out.println("\n DISPONIBILIDAD ACTUALIZADA:");
        gestorLibros.listarLibros();

    }
}
