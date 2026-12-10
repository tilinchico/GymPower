package cl.duoc.gympower.model;

import java.time.LocalDate;

public class Cliente {
    private String rutCliente;
    private String nombreCompleto;
    private String telefono;
    private String correo;
    private LocalDate fechaRegistro;

    public Cliente() {
    }

    public Cliente(String rutCliente, String nombreCompleto, String telefono, String correo, LocalDate fechaRegistro) {
        this.rutCliente = rutCliente;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.correo = correo;
        this.fechaRegistro = fechaRegistro;
    }

    public String getRutCliente() { return rutCliente; }
    public void setRutCliente(String rutCliente) { this.rutCliente = rutCliente; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    @Override
    public String toString() {
        return rutCliente + " - " + nombreCompleto;
    }
}