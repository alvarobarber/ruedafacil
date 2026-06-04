package gestion;

import java.util.ArrayList;

public class Empresa {

    //Listas para almacenar los objetos
    private ArrayList<modelo.Cliente> clientes = new ArrayList<>();
    private ArrayList<modelo.Vehiculo> vehiculos = new ArrayList<>();
    private ArrayList<modelo.Empleado> empleado = new ArrayList<>();
    private ArrayList<modelo.Alquiler> alquileres = new ArrayList<>();
    private ArrayList<modelo.Categoria> categorias = new ArrayList<>();

    //Añadir cliente a la lista
    public void registrarCliente(modelo.Cliente c) {
        clientes.add(c);
    }

    //Añadir vehiculo a la lista
    public void registrarVehiculo(modelo.Vehiculo v) {
        vehiculos.add(v);
    }

    //Elimino los vehiculos que tienen "x" matricula, como las matriculas son UNIQUE, solo puede ser uno
    public void eliminarVehiculo(String matricula) {
        vehiculos.removeIf(v -> v.getMatricula().equals(matricula));
    }

    //Muestra los vehiculos en el orden en el que estan guardados
    public void mostrarVehiculos() {
        for (modelo.Vehiculo v : vehiculos) {
            System.out.println(v);
        }
    }

    //Añadir alquiler a la lista de alquileres
    public void registrarAlquiler(modelo.Alquiler a) {
        alquileres.add(a);
    }

    //Añadir categoria a la lista de categorias
    public void agregarCategoria(modelo.Categoria c) {
        categorias.add(c);
    }
}
