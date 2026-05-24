package modelo;

public class Empleado {

    private String nombreCompleto;
    private String cargo;
    private String oficina;
    private String turno;
    private int aniosExperiencia;

    public Empleado(String nombreCompleto, String cargo, String oficina,
                    String turno, int aniosExperiencia) {
        this.nombreCompleto = nombreCompleto;
        this.cargo = cargo;
        this.oficina = oficina;
        this.turno = turno;
        this.aniosExperiencia = aniosExperiencia;
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "nombre='" + nombreCompleto + '\'' +
                ", cargo='" + cargo + '\'' +
                '}';
    }
}