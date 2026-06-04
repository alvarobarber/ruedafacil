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
    private int categoriaId;

    public Vehiculo() {}

    //doble constructor para cualquier sentencia sql
    public Vehiculo(String matricula,
                    String marca,
                    String modelo,
                    int anioFabricacion,
                    String tipoCombustible,
                    int numPlazas,
                    double precioPorDia,
                    String estado,
                    int categoriaId) {

        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.anioFabricacion = anioFabricacion;
        this.tipoCombustible = tipoCombustible;
        this.numPlazas = numPlazas;
        this.precioPorDia = precioPorDia;
        this.estado = estado;
        this.categoriaId = categoriaId;
    }

    //getters
    public String getMatricula() { return matricula; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getAnioFabricacion() { return anioFabricacion; }
    public String getTipoCombustible() { return tipoCombustible; }
    public int getNumPlazas() { return numPlazas; }
    public double getPrecioPorDia() { return precioPorDia; }
    public String getEstado() { return estado; }
    public int getCategoriaId() { return categoriaId; }

    // setters (necesarios para modificar vehículo)
    public void setMatricula(String matricula) { this.matricula = matricula; }
    public void setPrecioPorDia(double precioPorDia) { this.precioPorDia = precioPorDia; }
    public void setEstado(String estado) { this.estado = estado; }
}