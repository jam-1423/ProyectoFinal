package model;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nombre;
    private int dni;
    private String numeroCuenta;
    private int clave;
    private double saldo;
    private List<Transaccion> historial;

    public Usuario() {
    }

    public Usuario(String nombre, int dni, String numeroCuenta, int clave, double saldo) {
        this.nombre = nombre;
        this.dni = dni;
        this.numeroCuenta = numeroCuenta;
        this.clave = clave;
        this.saldo = saldo;
        this.historial = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public int getClave() {
        return clave;
    }

    public void setClave(int clave) {
        this.clave = clave;
    }

    public List<Transaccion> getHistorial() {
        return historial;
    }

    public void setHistorial(List<Transaccion> historial) {
        this.historial = historial;
    }


    public double getSaldo() {
        return saldo;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void agregarTransaccion(Transaccion transaccion) {
        historial.add(transaccion);
    }


    @Override
    public String toString() {
        return String.format("\n--- INFORMACION DEL USUARIO ---\nNombre: %s\nDNI: %d\nN° Cuenta: %s\nSaldo: S/ %.2f",
                nombre, dni, numeroCuenta, saldo);
    }
}
