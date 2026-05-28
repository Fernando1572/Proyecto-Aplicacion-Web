/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.listacompras.listacompras.model;

import jakarta.persistence.*;

/**
 * =========================================================
 * ENTIDAD CATEGORÍA
 * =========================================================
 * 
 * Esta clase representa la entidad "Categoria"
 * dentro de la base de datos.
 * 
 * Se utiliza para clasificar productos dentro
 * de la aplicación de lista de compras.
 * 
 * La clase está mapeada con JPA utilizando
 * anotaciones de persistencia.
 * 
 * =========================================================
 * TABLA RELACIONADA:
 * categoria
 * =========================================================
 * 
 * @author fer_g
 */
@Entity
@Table(name = "categoria")
public class Categoria {
    
    /**
     * =====================================================
     * ID DE LA CATEGORÍA
     * =====================================================
     *
     * Clave primaria generada automáticamente.
    */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cat_id")
    private Integer id;
    
    
    /**
     * =====================================================
     * NOMBRE DE LA CATEGORÍA
     * =====================================================
    */
    @Column(name = "cat_nombre", nullable = false, length = 50)
    private String nombre;
    
    /**
     * =====================================================
     * DESCRIPCIÓN DE LA CATEGORÍA
     * =====================================================
    */
    @Column(name = "cat_descripcion", length = 200)
    private String descripcion;
    
    /* =====================================================
            GETTERS Y SETTERS
       ===================================================== 
    */

    /**
     * Obtiene el ID de la categoráa.
     *
     * @return ID de la categoría
    */
    public Integer getId() {
        return id;
    }

    /**
     * Establece el ID de la categoría.
     * 
     * @param id Nuevo ID de la categoría.
    */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre de la categoría.
     * 
     * @return Nombre de la categoría.
    */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre de la categoría.
     * 
     * @param nombre Nuevo nombre de la categoría.
    */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la descripción de la categoría.
     * 
     * @return Descripción de la categoría.
    */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Establece la descripción de la categoría.
     * 
     * @param descripcion Nueva descripción de la categoría.
    */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
}
