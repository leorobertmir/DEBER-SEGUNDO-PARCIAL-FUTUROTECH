package com.relojmarcador.futurotech;

import java.time.LocalDateTime;

public class relojmarcadorEntity {
    private int id;
    private String nombre;
    private String tipoMarcacion;
    private LocalDateTime fechaHora;

    // Nuevos campos de auditoría
    private LocalDateTime feRegistro; // Corresponde a fe_registro en la BD
    private String usrCreacion;
    private String estado;
    private LocalDateTime fechaModificacion;
    private String usrModificacion;

    // Constructor completo para cuando se recupera de la base de datos
    public relojmarcadorEntity(int id, String nombre, String tipoMarcacion, LocalDateTime fechaHora,
                               LocalDateTime feRegistro, String usrCreacion, String estado,
                               LocalDateTime fechaModificacion, String usrModificacion) {
        this.id = id;
        this.nombre = nombre;
        this.tipoMarcacion = tipoMarcacion;
        this.fechaHora = fechaHora;
        this.feRegistro = feRegistro;
        this.usrCreacion = usrCreacion;
        this.estado = estado;
        this.fechaModificacion = fechaModificacion;
        this.usrModificacion = usrModificacion;
    }

    // Constructor para nuevas marcaciones (sin ID ni campos de auditoría que la BD o DAO gestionan)
    public relojmarcadorEntity(String nombre, String tipoMarcacion, LocalDateTime fechaHora) {
        this.nombre = nombre;
        this.tipoMarcacion = tipoMarcacion;
        this.fechaHora = fechaHora;
        // Los campos de auditoría se pueden inicializar aquí o se asume que la BD/DAO los manejará.
        // Los estableceremos en el DAO al insertar si no usamos los valores por defecto de la BD.
    }

    // Getters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTipoMarcacion() { return tipoMarcacion; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public LocalDateTime getFeRegistro() { return feRegistro; }
    public String getUsrCreacion() { return usrCreacion; }
    public String getEstado() { return estado; }
    public LocalDateTime getFechaModificacion() { return fechaModificacion; }
    public String getUsrModificacion() { return usrModificacion; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setTipoMarcacion(String tipoMarcacion) { this.tipoMarcacion = tipoMarcacion; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
    public void setFeRegistro(LocalDateTime feRegistro) { this.feRegistro = feRegistro; }
    public void setUsrCreacion(String usrCreacion) { this.usrCreacion = usrCreacion; }
    public void setEstado(String estado) { this.estado = estado; }
    public void setFechaModificacion(LocalDateTime fechaModificacion) { this.fechaModificacion = fechaModificacion; }
    public void setUsrModificacion(String usrModificacion) { this.usrModificacion = usrModificacion; }

    @Override
    public String toString() {
        return "relojmarcadorEntity{" +
               "id=" + id +
               ", nombre='" + nombre + '\'' +
               ", tipoMarcacion='" + tipoMarcacion + '\'' +
               ", fechaHora=" + fechaHora +
               ", feRegistro=" + feRegistro +
               ", usrCreacion='" + usrCreacion + '\'' +
               ", estado='" + estado + '\'' +
               ", fechaModificacion=" + fechaModificacion +
               ", usrModificacion='" + usrModificacion + '\'' +
               '}';
    }
}