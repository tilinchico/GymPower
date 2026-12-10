package cl.duoc.gympower.model;

import java.time.LocalDate;

public class Inscripcion {
    private int idInscripcion;
    private String rutCliente;
    private String nombreCliente;
    private int idPlan;
    private String nombrePlan;
    private String categoriaPlan;
    private int valorBase;
    private LocalDate fechaInscripcion;
    private String estado;
    private double porcentajeDesc;
    private int valorFinal;

    public Inscripcion() {
    }

    public int getIdInscripcion() { return idInscripcion; }
    public void setIdInscripcion(int idInscripcion) { this.idInscripcion = idInscripcion; }

    public String getRutCliente() { return rutCliente; }
    public void setRutCliente(String rutCliente) { this.rutCliente = rutCliente; }

    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }

    public int getIdPlan() { return idPlan; }
    public void setIdPlan(int idPlan) { this.idPlan = idPlan; }

    public String getNombrePlan() { return nombrePlan; }
    public void setNombrePlan(String nombrePlan) { this.nombrePlan = nombrePlan; }

    public String getCategoriaPlan() { return categoriaPlan; }
    public void setCategoriaPlan(String categoriaPlan) { this.categoriaPlan = categoriaPlan; }

    public int getValorBase() { return valorBase; }
    public void setValorBase(int valorBase) { this.valorBase = valorBase; }

    public LocalDate getFechaInscripcion() { return fechaInscripcion; }
    public void setFechaInscripcion(LocalDate fechaInscripcion) { this.fechaInscripcion = fechaInscripcion; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public double getPorcentajeDesc() { return porcentajeDesc; }
    public void setPorcentajeDesc(double porcentajeDesc) { this.porcentajeDesc = porcentajeDesc; }

    public int getValorFinal() { return valorFinal; }
    public void setValorFinal(int valorFinal) { this.valorFinal = valorFinal; }
}