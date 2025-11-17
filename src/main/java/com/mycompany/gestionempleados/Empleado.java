/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionempleados;

/**
 *
 * @author PC 29
 */
public abstract class Empleado implements InterfazReportable {
    private static int contadorTotal = 0; 
    String nombre;
    private int edad;
    double salario;
    int numeroHijos;


public  Empleado() { 
    contadorTotal++;
}

    public Empleado(String nombre, int edad, double salario, int numeroHijos) throws Exception {
        if (salario < 0) {
            throw new Exception("Error: El salario no peude ser negativo");
        }
        this.nombre = nombre;
        this.edad = edad;
        this.salario = salario;
        this.numeroHijos = numeroHijos;
   }
    // metodo
    public abstract double calcularBonificacion();
    
    public static int getContadorTotal() {
        return contadorTotal;
    }

    public static void setContadorTotal(int contadorTotal) {
        Empleado.contadorTotal = contadorTotal;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public int getNumeroHijos() {
        return numeroHijos;
    }

    public void setNumeroHijos(int numeroHijos) {
        this.numeroHijos = numeroHijos;
    }
    
    @Override
    public String toString() {
       return "--- Reporte Empleado ---\n" +
               "Nombre: " + nombre + "\n" +
               "Edad:" + edad + "\n" +
               "Salario:" + salario + "\n" +
               "Numero Hijos: " + numeroHijos + "\n" +
               "Bonificación: " + calcularBonificacion() + "\n" +
               "Total a Pagar:" + (salario + calcularBonificacion());
        
    }  
}

