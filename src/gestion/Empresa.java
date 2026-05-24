package gestion;

import java.util.ArrayList;

public class Empresa {

    private ArrayList<modelo.Cliente> clientes = new ArrayList<>();
    private ArrayList<modelo.Vehiculo> vehiculos = new ArrayList<>();
    private ArrayList<modelo.Empleado> empleados = new ArrayList<>();
    private ArrayList<modelo.Alquiler> alquileres = new ArrayList<>();
    private ArrayList<modelo.Categoria> categorias = new ArrayList<>();

    // CLIENTES
    public void registrarCliente(modelo.Cliente c) {
        clientes.add(c);
    }

    // VEHICULOS
    public void registrarVehiculo(modelo.Vehiculo v) {
        vehiculos.add(v);
    }

    public void eliminarVehiculo(String matricula) {
        vehiculos.removeIf(v -> v.getMatricula().equals(matricula));
    }

    public void mostrarVehiculos() {
        for (modelo.Vehiculo v : vehiculos) {
            System.out.println(v);
        }
    }

    // ALQUILER
    public void registrarAlquiler(modelo.Alquiler a) {
        alquileres.add(a);
    }

    // CATEGORIA
    public void agregarCategoria(modelo.Categoria c) {
        categorias.add(c);
    }
}
