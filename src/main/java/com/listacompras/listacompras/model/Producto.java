/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.listacompras.listacompras.model;

import java.math.BigDecimal;

import jakarta.persistence.*;

/**
 * =========================================================
 * ENTIDAD PRODUCTO
 * =========================================================
 *
 * Esta clase representa la tabla "producto"
 * dentro de la base de datos.
 *
 * Contiene la información relacionada con los productos:
 * - Categoría
 * - Nombre
 * - Descripción
 * - Imagen
 * - Precio
 *
 * @author fer_g
*/
@Entity
@Table(name = "producto")
public class Producto {
    
    /**
     * =====================================================
     * ID DEL PRODUCTO
     * =====================================================
     *
     * Clave primaria generada automáticamente.
    */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "prod_id")
    private Integer id;
    
    /**
     * =====================================================
     * RELACIÓN CON CATEGORÍA
     * =====================================================
     *
     * Una categoria puede o no contener muchos productos
     * Muchos productos pueden pertenecer a una sola categoría.
    */
    @ManyToOne
    @JoinColumn(name = "cat_id", nullable = false)
    private Categoria categoria;
    
    /**
     * =====================================================
     * NOMBRE DEL PRODUCTO
     * =====================================================
    */
    @Column(name = "prod_nombre", nullable = false, length = 50)
    private String nombre;
    
    /**
     * =====================================================
     * DESCRIPCIÓN DEL PRODUCTO
     * =====================================================
    */
    @Column(name = "prod_descripcion", length = 50)
    private String descripcion;
    
    /**
     * =====================================================
     * IMAGEN DEL PRODUCTO
     * =====================================================
     *
     * Guarda la ruta o URL de la imagen.
    */
    @Column(name = "prod_imagen", length = 250)
    private String imagen;
    
    /**
     * =====================================================
     * PRECIO DEL PRODUCTO
     * =====================================================
     *
     * Se utiliza BigDecimal para manejar
     * valores monetarios con precisión.
    */
    @Column(name = "prod_precio", precision = 10, scale = 2)
    private BigDecimal precio;
    
    /* =====================================================
       GETTERS Y SETTERS
       =====================================================
    */

    /**
     * Obtiene el ID del producto.
     *
     * @return ID del producto
    */
    public Integer getId() {
        return id;
    }

    /**
     * Establece el ID del producto.
     *
     * @param id ID del producto
    */
    public void setId(Integer id) {
        this.id = id;
    }
    
    /**
     * Obtiene la categoría del producto.
     *
     * @return categoría del producto
    */
    public Categoria getCategoria() {
        return categoria;
    }

    /**
     * Establece la categoría del producto.
     *
     * @param categoria categoría del producto
    */
    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    /**
     * Obtiene el nombre del producto.
     *
     * @return nombre del producto
    */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del producto.
     *
     * @param nombre nombre del producto
    */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la descripción del producto.
     *
     * @return descripción del producto
    */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Establece la descripción del producto.
     *
     * @param descripcion descripción del producto
    */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene la imagen del producto.
     *
     * @return ruta o URL de la imagen
    */
    public String getImagen() {
        return imagen;
    }

    /**
     * Establece la imagen del producto.
     *
     * @param imagen ruta o URL de la imagen
    */
    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    /**
     * Obtiene el precio del producto.
     *
     * @return precio del producto
    */
    public BigDecimal getPrecio() {
        return precio;
    }

    /**
     * Establece el precio del producto.
     *
     * @param precio precio del producto
    */
    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }
    
}
