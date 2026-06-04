package modelo;

//herencia
public class Cliente extends Persona {

    private String direccion;
    private String carnetConducir;

    //hereda atributos de persona mediante "super"
    public Cliente(int id, String nombreCompleto, String telefono, String email,
                   String direccion, String carnetConducir) {
        super(id, nombreCompleto, telefono, email);
        this.direccion = direccion;
        this.carnetConducir = carnetConducir;
    }

    //getters
    public String getDireccion() {
        return direccion;
    }

    public String getCarnetConducir() {
        return carnetConducir;
    }
}