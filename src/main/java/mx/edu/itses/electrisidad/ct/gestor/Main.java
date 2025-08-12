/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electrisidad.ct.gestor;

/**
 *
 * @author cr430
 */
public class Main {
    public static void main(String[] args) {
        Estudiante estudiante1 = new Estudiante("Ana ", "2023001", 8.7);
        Estudiante estudiante2 = new Estudiante("Luis ", "2023002", 9.2);
        Estudiante estudiante3 = new Estudiante("Carlos ", "2023003", 7.5);

        Curso matematicas = new Curso("Matematicas ", "MAT-101");
        matematicas.agregarEstudiante(estudiante1);
        matematicas.agregarEstudiante(estudiante2);

        Curso fisica = new Curso("Fisica ", "FIS-201");
        fisica.agregarEstudiante(estudiante2);
        fisica.agregarEstudiante(estudiante3);

        matematicas.mostrarInformacionCurso();
        fisica.mostrarInformacionCurso();

        System.out.println("\nTotal de estudiantes registrados: " + Estudiante.getTotalEstudiantes());
    }
}