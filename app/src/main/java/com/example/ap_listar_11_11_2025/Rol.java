package com.example.ap_listar_11_11_2025;

import androidx.annotation.NonNull;

public class Rol {
    public String nombre;
    public String descripcion;

    public Rol(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public Rol () {

    }

    public String getNombre () {
        return nombre;
    }
    public String getDescripcion () {
        return descripcion;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @NonNull
    @Override
    public String toString() {
        return nombre + " " + descripcion;
    }
}
