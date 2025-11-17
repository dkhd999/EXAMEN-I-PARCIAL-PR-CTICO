/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionempleados;

/**
 *
 * @author PC 29
 */
public class Gerente extends Empleado {
    private static int idGerente = 0;
    private int equiposCargos;

    public Gerente() {
        idGerente++;
    }

    public Gerente(int equiposCargos, String nombre, int edad, double salario, int numeroHijos) throws Exception {
        super(nombre, edad, salario, numeroHijos);
        this.equiposCargos = equiposCargos;
    }

    public static int getIdGerente() {
        return idGerente;
    }

    public static void setIdGerente(int idGerente) {
        Gerente.idGerente = idGerente;
    }

    public int getEquiposCargos() {
        return equiposCargos;
    }

    public void setEquiposCargos(int equiposCargos) {
        this.equiposCargos = equiposCargos;
    }

    @Override
    public double calcularBonificacion() {
        return this.numeroHijos * 20.0; 
    }
    
    public String generarReporte() {
        return "--- Reporte Gerente ---\n" +
               "idGerente:" + idGerente + "\n" +
               "Nombre: " + nombre + "\n" +
               "NumeroEqupos" +equiposCargos+ "\n"+
               "Salario:" + salario + "\n" +
               "Numero Hijos: " + numeroHijos + "\n" +
               "Bonificación: " + calcularBonificacion() + "\n" +
               "Total a Pagar: " + (salario + calcularBonificacion());
    }
}

 



    
    
 
