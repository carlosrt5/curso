/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electrisidad.ct.gestor;

/**
 *
 * @author cr430
 */
import java.util.ArrayList;
import java.util.List;

import java.util.ArrayList;
import java.util.List;

public class Curso {
    private String nombre;
    private String codigo;
    private List<Estudiante> estudiantes;

    public Curso(String nombre, String codigo) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.estudiantes = new ArrayList<Estudiante>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void agregarEstudiante(Estudiante estudiante) {
        estudiantes.add(estudiante);
    }

    public double calcularPromedioGeneral() {
        if (estudiantes.isEmpty()) {
            return 0.0;
        }
        
        double suma = 0.0;
        for (Estudiante estudiante : estudiantes) {
            suma += estudiante.getPromedio();
        }
        return suma / estudiantes.size();
    }

    public void mostrarInformacionCurso() {
        System.out.println("\nEstudiantes en " + nombre + ":");
        for (Estudiante estudiante : estudiantes) {
            System.out.println("- " + estudiante.mostrarInformacion());
        }
        System.out.println("Promedio general del curso: " + calcularPromedioGeneral());
    }
}