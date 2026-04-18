package com.ventamoviles.model;

import jakarta.persistence.*;

@Entity
@Table(name = "telefonos")
public class Telefono {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 100)
    private String modelo;

    @Column(nullable = false, length = 50)
    private String marca;

    @Column(nullable = false)
    private double precio;

    @Column(nullable = false)
    private int stock;

    public Telefono() {}

    public Telefono(String modelo, String marca, double precio, int stock) {
        this.modelo = modelo;
        this.marca  = marca;
        this.precio = precio;
        this.stock  = stock;
    }

    public int getId()        { return id; }
    public String getModelo() { return modelo; }
    public String getMarca()  { return marca; }
    public double getPrecio() { return precio; }
    public int getStock()     { return stock; }

    public void setId(int id)        { this.id = id; }
    public void setModelo(String m)  { this.modelo = m; }
    public void setMarca(String m)   { this.marca = m; }
    public void setPrecio(double p)  { this.precio = p; }
    public void setStock(int s)      { this.stock = s; }

    @Override
    public String toString() {
        return String.format("| %-4d | %-20s | %-12s | $%-8.2f | %-5d |",
                id, modelo, marca, precio, stock);
    }
}