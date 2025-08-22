package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaccion {
    private TipoTransaccion tipo;
    private double montoOriginal;
    private String monedaOriginal;
    private double montoEnSoles;
    private double saldoPosterior;
    private LocalDateTime fecha;

    public Transaccion() {
    }

    public Transaccion(TipoTransaccion tipo, double montoOriginal, String monedaOriginal, double montoEnSoles, double saldoPosterior) {
        this.tipo = tipo;
        this.montoOriginal = montoOriginal;
        this.monedaOriginal = monedaOriginal;
        this.montoEnSoles = montoEnSoles;
        this.saldoPosterior = saldoPosterior;
        this.fecha = LocalDateTime.now();
    }

    public TipoTransaccion getTipo() {
        return tipo;
    }

    public void setTipo(TipoTransaccion tipo) {
        this.tipo = tipo;
    }

    public double getMontoOriginal() {
        return montoOriginal;
    }

    public void setMontoOriginal(double montoOriginal) {
        this.montoOriginal = montoOriginal;
    }

    public String getMonedaOriginal() {
        return monedaOriginal;
    }

    public void setMonedaOriginal(String monedaOriginal) {
        this.monedaOriginal = monedaOriginal;
    }

    public double getMontoEnSoles() {
        return montoEnSoles;
    }

    public void setMontoEnSoles(double montoEnSoles) {
        this.montoEnSoles = montoEnSoles;
    }

    public double getSaldoPosterior() {
        return saldoPosterior;
    }

    public void setSaldoPosterior(double saldoPosterior) {
        this.saldoPosterior = saldoPosterior;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return String.format("[%s] %s - Monto: %.2f %s (S/ %.2f) | Saldo posterior: S/ %.2f",
                fecha.format(formatter), tipo, montoOriginal, monedaOriginal, montoEnSoles, saldoPosterior);
    }
}
