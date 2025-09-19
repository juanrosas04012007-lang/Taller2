package model;

public class Habitacion {
    private int numero;
    private String tipo;
    private double precio;
    private boolean disponible;

    public Habitacion(int numero, String tipo, double precio, boolean disponible) {
        this.numero = numero;
        this.tipo = tipo;
        this.precio = precio;
        this.disponible = disponible;
    }

   

    public int getNumero() {
        return numero;
    }



    public void setNumero(int numero) {
        this.numero = numero;
    }



    public String getTipo() {
        return tipo;
    }



    public void setTipo(String tipo) {
        this.tipo = tipo;
    }



    public double getPrecio() {
        return precio;
    }



    public void setPrecio(double precio) {
        this.precio = precio;
    }



    public boolean isDisponible() {
        return disponible;
    }



    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }



    @Override
    public String toString() {
        return "Número: " + numero + ", Tipo: " + tipo + ", Precio: $" + precio + ", Disponible: " + disponible;
    }
}
