package modelo;

public class Persona {

    protected int id;
    protected String nombreCompleto;
    protected String telefono;
    protected String email;


    public Persona(int id, String nombreCompleto, String telefono, String email) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.email = email;
    }


    //getters
    public int getId() {
        return id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }
}