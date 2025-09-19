package model;

import java.time.LocalDateTime;

public class Reserva {
    private Cliente cliente;
    private Habitacion habitacion;
    private LocalDateTime fechaEntrada;
    private LocalDateTime fechaSalida;
    private int diasEstadia;

    public Reserva(Cliente cliente, Habitacion habitacion, LocalDateTime fechaEntrada, int diasEstadia) {
        this.cliente = cliente;
        this.habitacion = habitacion;
        this.fechaEntrada = fechaEntrada;
        this.diasEstadia = diasEstadia;
        this.fechaSalida = fechaEntrada.plusDays(diasEstadia);
    }


    public Cliente getCliente() {
        return cliente;
    }


    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }


    public Habitacion getHabitacion() {
        return habitacion;
    }


    public void setHabitacion(Habitacion habitacion) {
        this.habitacion = habitacion;
    }


    public LocalDateTime getFechaEntrada() {
        return fechaEntrada;
    }


    public void setFechaEntrada(LocalDateTime fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }


    public LocalDateTime getFechaSalida() {
        return fechaSalida;
    }


    public void setFechaSalida(LocalDateTime fechaSalida) {
        this.fechaSalida = fechaSalida;
    }


    public int getDiasEstadia() {
        return diasEstadia;
    }


    public void setDiasEstadia(int diasEstadia) {
        this.diasEstadia = diasEstadia;
    }


    @Override
    public String toString() {
        return "Cliente: " + cliente.getNombre() +
               ", Habitación: " + habitacion.getNumero() +
               ", Entrada: " + fechaEntrada +
               ", Salida: " + fechaSalida;
    }
}