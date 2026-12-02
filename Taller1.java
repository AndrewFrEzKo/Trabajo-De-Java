package taller;
import javax.swing.JOptionPane;

public class taller {  
    private string cedula;
    private string nombre;
    private string apellido;
    private string departamento;
    private int horasT;
    private int horasTS;
    private float salario, mayorSueldo = 0;
    private string empleadosMayor = "";
}

NUESTRO TEXTO CHIWIRE





    
package propuestos;

import javax.swing.JOptionPane;

package propuestos;

import javax.swing.JOptionPane;

/**
 * Ejercicio Propuesto #2 - Nómina para "N" trabajadores y mayor sueldo
 */
public class SalarioEmpleados {
    private final float PAGO_HORA = 50.0f;
    private final int LIMITE_HORAS = 40;
    private final float RECARGO_EXTRA = 1.5f; // 50% de recargo adicional

    private String cedula, apellido, nombre, departamento;
    private int horasSemanales, totalTrabajadores, contador = 0;
    private float salario, sueldoMayor = 0;
    private String ganadoresMayorSueldo = "";

    public SalarioEmpleados() {
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public int getHorasSemanales() {
        return horasSemanales;
    }

    public void setHorasSemanales(int horasSemanales) {
        this.horasSemanales = horasSemanales;
    }

    public void pedirCantidadTrabajadores() {
        totalTrabajadores = Integer.parseInt(
            JOptionPane.showInputDialog(null, "Ingrese la cantidad de trabajadores (N):", "Registro de Nómina", 3)
        );
    }

    public void leerDatosEmpleado() {
        contador++;
        cedula = JOptionPane.showInputDialog(null, "Ingrese la cédula (" + contador + " de " + totalTrabajadores + "):", "Datos del Trabajador", 3);
        apellido = JOptionPane.showInputDialog(null, "Ingrese el apellido (" + contador + " de " + totalTrabajadores + "):", "Datos del Trabajador", 3);
        nombre = JOptionPane.showInputDialog(null, "Ingrese el nombre (" + contador + " de " + totalTrabajadores + "):", "Datos del Trabajador", 3);
        departamento = JOptionPane.showInputDialog(null, "Ingrese el departamento (" + contador + " de " + totalTrabajadores + "):", "Datos del Trabajador", 3);
        horasSemanales = Integer.parseInt(
            JOptionPane.showInputDialog(null, "Ingrese las horas trabajadas en la semana (" + contador + " de " + totalTrabajadores + "):", "Datos del Trabajador", 3)
        );
    }

    public float calcularSalario() {
        if (horasSemanales > LIMITE_HORAS) {
            int horasExtras = horasSemanales - LIMITE_HORAS;
            salario = (LIMITE_HORAS * PAGO_HORA) + (horasExtras * PAGO_HORA * RECARGO_EXTRA);
        } else {
            salario = horasSemanales * PAGO_HORA;
        }
        return salario;
    }

    public void actualizarMayorSueldo() {
        String infoEmpleado = "\n• " + nombre + " " + apellido + " (C.I: " + cedula + " | Depto: " + departamento + ")";
        if (salario > sueldoMayor) {
            sueldoMayor = salario;
            ganadoresMayorSueldo = infoEmpleado;
        } else if (salario == sueldoMayor) {
            ganadoresMayorSueldo += infoEmpleado;
        }
    }

    public void mostrarReciboIndividual() {
        String mensaje = "";
        mensaje += "***** RECIBO DE PAGO SEMANAL *****";
        mensaje += "\nCédula: " + cedula;
        mensaje += "\nApellido y Nombre: " + apellido + " " + nombre;
        mensaje += "\nDepartamento: " + departamento;
        mensaje += "\nHoras Trabajadas: " + horasSemanales;
        mensaje += "\nSalario Semanal: " + salario + " Bs.";

        JOptionPane.showMessageDialog(null, mensaje, "Detalle del Salario", 1);
    }

    public void mostrarReporteMayorSueldo() {
        String mensaje = "";
        mensaje += "***** REPORTE DE MAYOR SUELDO *****";
        mensaje += "\nMayor sueldo registrado: " + sueldoMayor + " Bs.";
        mensaje += "\nEmpleado(s) con mayor sueldo:" + ganadoresMayorSueldo;

        JOptionPane.showMessageDialog(null, mensaje, "Mayor Sueldo", 1);
    }

    public static void main(String[] args) {
        SalarioEmpleados nomina = new SalarioEmpleados();
        nomina.pedirCantidadTrabajadores();

        for (int i = 0; i < nomina.totalTrabajadores; i++) {
            nomina.leerDatosEmpleado();
            nomina.calcularSalario();
            nomina.actualizarMayorSueldo();
            nomina.mostrarReciboIndividual();
        }

        nomina.mostrarReporteMayorSueldo();
        System.exit(0);
    }
}


//Segundo Ejemplo
package com.mycompany.propuestos;

import javax.swing.JOptionPane;

/**
 * Ejercicio Propuesto #2 - Nómina para "N" trabajadores y mayor sueldo
 */
public class Propuestos {
    private static final float PAGO_HORA = 50.0f;
    private static final int LIMITE_HORAS = 40;
    private static final float RECARGO_EXTRA = 1.5f;

    public static void main(String[] args) {
        int total = Integer.parseInt(
            JOptionPane.showInputDialog(null, "Ingrese la cantidad de trabajadores (N):", "Registro de Nómina", JOptionPane.QUESTION_MESSAGE)
        );

        float sueldoMayor = 0;
        StringBuilder ganadores = new StringBuilder();

        for (int i = 1; i <= total; i++) {
            String etiqueta = " (" + i + " de " + total + ")";
            String cedula = JOptionPane.showInputDialog(null, "Ingrese la cédula" + etiqueta + ":", "Datos del Trabajador", JOptionPane.QUESTION_MESSAGE);
            String apellido = JOptionPane.showInputDialog(null, "Ingrese el apellido" + etiqueta + ":", "Datos del Trabajador", JOptionPane.QUESTION_MESSAGE);
            String nombre = JOptionPane.showInputDialog(null, "Ingrese el nombre" + etiqueta + ":", "Datos del Trabajador", JOptionPane.QUESTION_MESSAGE);
            String depto = JOptionPane.showInputDialog(null, "Ingrese el departamento" + etiqueta + ":", "Datos del Trabajador", JOptionPane.QUESTION_MESSAGE);
            int horas = Integer.parseInt(
                JOptionPane.showInputDialog(null, "Ingrese las horas trabajadas en la semana" + etiqueta + ":", "Datos del Trabajador", JOptionPane.QUESTION_MESSAGE)
            );

            float salario = calcularSalario(horas);

            String infoEmpleado = "\n• " + nombre + " " + apellido + " (C.I: " + cedula + " | Depto: " + depto + ")";
            if (salario > sueldoMayor) {
                sueldoMayor = salario;
                ganadores.setLength(0);
                ganadores.append(infoEmpleado);
            } else if (salario == sueldoMayor) {
                ganadores.append(infoEmpleado);
            }

            String recibo = "***** RECIBO DE PAGO SEMANAL *****"
                    + "\nCédula: " + cedula
                    + "\nApellido y Nombre: " + apellido + " " + nombre
                    + "\nDepartamento: " + depto
                    + "\nHoras Trabajadas: " + horas
                    + "\nSalario Semanal: " + salario + " Bs.";

            JOptionPane.showMessageDialog(null, recibo, "Detalle del Salario", JOptionPane.INFORMATION_MESSAGE);
        }

        String reporte = "***** REPORTE DE MAYOR SUELDO *****"
                + "\nMayor sueldo registrado: " + sueldoMayor + " Bs."
                + "\nEmpleado(s) con mayor sueldo:" + ganadores;

        JOptionPane.showMessageDialog(null, reporte, "Mayor Sueldo", JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }

    private static float calcularSalario(int horas) {
        if (horas > LIMITE_HORAS) {
            int extras = horas - LIMITE_HORAS;
            return (LIMITE_HORAS * PAGO_HORA) + (extras * PAGO_HORA * RECARGO_EXTRA);
        }
        return horas * PAGO_HORA;
    }
}
