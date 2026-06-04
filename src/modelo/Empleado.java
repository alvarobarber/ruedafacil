package modelo;

//getters
public class Empleado extends Persona {

    private String cargo;
    private String oficina;
    private String turno;
    private int experiencia;

    //herencia de atributos de persona
    public Empleado(int id, String nombreCompleto, String telefono,
                    String email, String cargo, String oficina,
                    String turno, int experiencia) {

        super(id, nombreCompleto, telefono, email);
        this.cargo = cargo;
        this.oficina = oficina;
        this.turno = turno;
        this.experiencia = experiencia;
    }

    //getters
    public String getCargo() {
        return cargo;
    }

    public String getOficina() {
        return oficina;
    }

    public String getTurno() {
        return turno;
    }

    public int getExperiencia() {
        return experiencia;
    }
}