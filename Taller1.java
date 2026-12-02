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


 public class Taller {
    private final float PAGO_HORA = 50.0f;
    private final int LIMITE_HORAS = 40;
    private final float RECARGO_EXTRA = 1.5f; // 50% de recargo adicional

    private String cedula, apellido, nombre, departamento;
    private int horasSemanales, totalTrabajadores, contador = 0;
    private float salario, sueldoMayor = 0;
    private String ganadoresMayorSueldo = "";

    public Taller() {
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
        Taller nomina = new Taller();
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
