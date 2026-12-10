package cl.duoc.gympower.model;

public class Plan {
    private int idPlan;
    private String nombrePlan;
    private String categoria;
    private int valorBase;
    private int duracionDias;

    public Plan() {
    }

    public Plan(int idPlan, String nombrePlan, String categoria, int valorBase, int duracionDias) {
        this.idPlan = idPlan;
        this.nombrePlan = nombrePlan;
        this.categoria = categoria;
        this.valorBase = valorBase;
        this.duracionDias = duracionDias;
    }

    public int getIdPlan() { return idPlan; }
    public void setIdPlan(int idPlan) { this.idPlan = idPlan; }

    public String getNombrePlan() { return nombrePlan; }
    public void setNombrePlan(String nombrePlan) { this.nombrePlan = nombrePlan; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public int getValorBase() { return valorBase; }
    public void setValorBase(int valorBase) { this.valorBase = valorBase; }

    public int getDuracionDias() { return duracionDias; }
    public void setDuracionDias(int duracionDias) { this.duracionDias = duracionDias; }

    @Override
    public String toString() {
        return nombrePlan + " ($" + valorBase + ")";
    }
}