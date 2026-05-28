/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.listacompras.listacompras.model;

import jakarta.persistence.*;

/**
 * =========================================================
 * ENTIDAD USUARIO
 * =========================================================
 *
 * Esta clase representa la tabla "usuario" en la base de datos.
 *
 * Contiene la información de los usuarios registrados:
 * - ID
 * - Nombre
 * - Usuario de inicio de sesión
 * - Contraseña
 *
 * @author fer_g
 */
@Entity
@Table(name = "usuario")
public class Usuario {

    /**
     * =====================================================
     * ID DEL USUARIO
     * =====================================================
     *
     * Clave primaria generada automáticamente.
    */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "usu_id")
    private Integer id;

    /**
     * =====================================================
     * NOMBRE DEL USUARIO
     * =====================================================
    */
    @Column(name = "usu_nombre")
    private String nombre;
    
    /**
     * =====================================================
     * NOMBRE DE INICIO DE SESIÓN
     * =====================================================
    */
    @Column(name = "usu_inicio")
    private String inicio;

    /**
     * =====================================================
     * CONTRASEÑA DEL USUARIO
     * =====================================================
    */
    @Column(name = "usu_contrasena")
    private String contrasena;

    /* =====================================================
       GETTERS Y SETTERS
       ===================================================== 
    */

     /**
     * Obtiene el ID del usuario.
     *
     * @return ID del usuario
    */
    public Integer getId() {
        return id;
    }
    
    /**
     * Establece el ID del usuario.
     *
     * @param id ID del usuario
    */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre del usuario.
     *
     * @return nombre del usuario
    */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del usuario.
     *
     * @param nombre nombre del usuario
    */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el nombre de inicio de sesión.
     *
     * @return usuario de inicio
    */
    public String getInicio() {
        return inicio;
    }
    /**
     * Establece el nombre de inicio de sesión.
     *
     * @param inicio usuario de inicio
    */
    public void setInicio(String inicio) {
        this.inicio = inicio;
    }

    /**
     * Obtiene la contraseña del usuario.
     *
     * @return contraseña del usuario
    */
    public String getContrasena() {
        return contrasena;
    }

    /**
     * Establece la contraseña del usuario.
     *
     * @param contrasena contraseña del usuario
    */
    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}
