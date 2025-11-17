/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionempleados;

/**
 *
 * @author PC 29
 */

public class Desarrollador extends Empleado implements InterfazReportable {
    private String lenguajeProgramacion;

    public Desarrollador(String lenguajeProgramacion, String nombre, int edad, double salario, int numeroHijos) throws Exception {
        super(nombre, edad, salario, numeroHijos);
        this.lenguajeProgramacion = lenguajeProgramacion;
    }

    @Override
    public double calcularBonificacion() {
        return this.numeroHijos * 20.0; 
    }
    
    public String generarReporte() {
        return "--- REPORTE DESARROLLADOR ---\n" +
               "Nombre: " + nombre + "\n" +
               "Lenguaje: " + lenguajeProgramacion + "\n" +
               "Salario:" + salario + "\n" +
               "Numero Hijos: " + numeroHijos + "\n" +
               "Bonificación: " + calcularBonificacion() + "\n" +
               "Total a Pagar: " + (salario + calcularBonificacion());
    }
}
