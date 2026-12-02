package taller;
import javax.swing.JOptionPane;

public class taller {
    string cedula;
    string nombre;
    string apellido;
    string departamento;
    float horasT;
    float horasTS;
    
}

package propuestos;

import javax.swing.JOptionPane;

/**
 * Ejercicio Propuesto #2 - Salario para "N" trabajadores (sin arreglos)
 */
public class Trabajador {
    private final float PAGO_HORA = 50.0f;
    private final int HORAS_NORMALES = 40;
    private final float RECARGO_EXTRA = 1.50f; // 50% de recargo sobre hora normal

    private String cedula, apellido, nombre, departamento;
    private int horasTrabajadas, cantT, x = 0;
    private float salario, mayorSueldo = 0;
    private String empleadosMayor = "";

    public Trabajador() {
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

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    public void numeroTrabajadores() {
        cantT = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese la cantidad de trabajadores", "Nómina", 3));
    }

    public void obtenerDatos() {
        x++;
        cedula = JOptionPane.showInputDialog(null, "Ingrese la cédula " + x + " de " + cantT, "Registro del Trabajador", 3);
        apellido = JOptionPane.showInputDialog(null, "Ingrese el apellido " + x + " de " + cantT, "Registro del Trabajador", 3);
        nombre = JOptionPane.showInputDialog(null, "Ingrese el nombre " + x + " de " + cantT, "Registro del Trabajador", 3);
        departamento = JOptionPane.showInputDialog(null, "Ingrese el departamento " + x + " de " + cantT, "Registro del Trabajador", 3);
        horasTrabajadas = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese las horas trabajadas en la semana " + x + " de " + cantT, "Registro del Trabajador", 3));
    }

    public float calcularSalario() {
        if (horasTrabajadas > HORAS_NORMALES) {
            int horasExtras = horasTrabajadas - HORAS_NORMALES;
            salario = (HORAS_NORMALES * PAGO_HORA) + (horasExtras * PAGO_HORA * RECARGO_EXTRA);
        } else {
            salario = horasTrabajadas * PAGO_HORA;
        }
        return salario;
    }

    public void evaluarMayorSueldo() {
        String datosEmp = "\n- " + nombre + " " + apellido + " (C.I: " + cedula + ", Depto: " + departamento + ")";
        if (salario > mayorSueldo) {
            mayorSueldo = salario;
            empleadosMayor = datosEmp;
        } else if (salario == mayorSueldo) {
            empleadosMayor += datosEmp;
        }
    }

    public void imprimirTrabajador() {
        String msj = "";
        msj += "\n*****RECIBO DE PAGO*****";
        msj += "\nCédula: " + cedula;
        msj += "\nApellido y Nombre: " + apellido + " " + nombre;
        msj += "\nDepartamento: " + departamento;
        msj += "\nHoras Trabajadas: " + horasTrabajadas;
        msj += "\nSalario Semanal: " + salario + " Bs.";

        JOptionPane.showMessageDialog(null, msj, "Salario del Trabajador", 1);
    }

    public void imprimirMayorSueldo() {
        String msj = "";
        msj += "\n*****MAYOR SUELDO*****";
        msj += "\nMayor sueldo pagado: " + mayorSueldo + " Bs.";
        msj += "\nEmpleado(s) con mayor sueldo:" + empleadosMayor;

        JOptionPane.showMessageDialog(null, msj, "Reporte Final", 1);
    }

    public static void main(String[] args) {
        Trabajador t = new Trabajador();
        t.numeroTrabajadores();

        for (int i = 0; i < t.cantT; i++) {
            t.obtenerDatos();
            t.calcularSalario();
            t.evaluarMayorSueldo();
            t.imprimirTrabajador();
        }

        t.imprimirMayorSueldo();
        System.exit(0);
    }
}
