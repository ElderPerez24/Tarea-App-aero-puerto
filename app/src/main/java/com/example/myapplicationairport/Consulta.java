package com.example.myapplicationairport;

import java.io.Serializable;

public class Consulta implements Serializable {
    private String nacionalidad;
    private String sexo;
    private String huella;
    private long tiempoConsulta; // en milisegundos

    public Consulta(String nacionalidad, String sexo, String huella, long tiempoConsulta) {
        this.nacionalidad = nacionalidad;
        this.sexo = sexo;
        this.huella = huella;
        this.tiempoConsulta = tiempoConsulta;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public String getSexo() {
        return sexo;
    }

    public String getHuella() {
        return huella;
    }

    public long getTiempoConsulta() {
        return tiempoConsulta;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Consulta consulta = (Consulta) o;
        return huella.equals(consulta.huella);
    }

    @Override
    public int hashCode() {
        return huella.hashCode();
    }
}
