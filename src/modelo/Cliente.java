package modelo;

public class Cliente {

    private String nombreCompleto;
    private String dni;
    private String telefono;
    private String email;
    private String direccion;
    private String numeroCarnet;

    public Cliente(String nombreCompleto, String dni, String telefono,
                   String email, String direccion, String numeroCarnet) {
        this.nombreCompleto = nombreCompleto;
        this.dni = dni;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
        this.numeroCarnet = numeroCarnet;
    }

    public String getNombreCompleto() { return nombreCompleto; }
    public String getDni() { return dni; }

    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    @Override
    public String toString() {
        return "Cliente{" +
                "nombre='" + nombreCompleto + '\'' +
                ", dni='" + dni + '\'' +
                '}';
    }
}