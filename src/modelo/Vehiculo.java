package modelo;

public class Vehiculo {

    private String matricula;
    private String marca;
    private String modelo;
    private int anioFabricacion;
    private String tipoCombustible;
    private int numPlazas;
    private double precioPorDia;
    private String estado;

    public Vehiculo(String matricula, String marca, String modelo,
                    int anioFabricacion, String tipoCombustible,
                    int numPlazas, double precioPorDia, String estado) {

        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.anioFabricacion = anioFabricacion;
        this.tipoCombustible = tipoCombustible;
        this.numPlazas = numPlazas;
        this.precioPorDia = precioPorDia;
        this.estado = estado;
    }

    public String getMatricula() { return matricula; }

    public void setPrecioPorDia(double precioPorDia) {
        this.precioPorDia = precioPorDia;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Vehiculo{" +
                "matricula='" + matricula + '\'' +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}