/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidad;

import java.util.Objects;

/**
 *
 * @author UCV
 */
public class Producto {
    private String idproducto;
    private String descripcion;
    private double precio;
    private int stock;
    
    public Producto() {
    }

    public Producto(String idproducto, String descipcion, double precio, int stock) {
        this.idproducto = idproducto;
        this.descripcion = descipcion;
        this.precio = precio;
        this.stock = stock;
    }

    public String getIdproducto() {
        return idproducto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public void setIdproducto(String idproducto) {
        this.idproducto = idproducto;
    }

    public void setDescripcion(String descipcion) {
        this.descripcion = descipcion;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setStock(int stock) {
    }

    @Override
    public String toString() {
        return idproducto+", "+descripcion+", "+precio+", "+stock;
    }
    
}

