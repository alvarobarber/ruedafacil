package main;

import dao.*;
import modelo.*;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ClienteDAO clienteDAO = new ClienteDAO();
        EmpleadoDAO empleadoDAO = new EmpleadoDAO();
        VehiculoDAO vehiculoDAO = new VehiculoDAO();
        AlquilerDAO alquilerDAO = new AlquilerDAO();
        CategoriaDAO categoriaDAO = new CategoriaDAO();

        int op;

        do {

            System.out.println("\n=== RUEDAFÁCIL ===");
            System.out.println("1. Añadir cliente");
            System.out.println("2. Añadir empleado");
            System.out.println("3. Añadir categoría");
            System.out.println("4. Añadir vehículo");
            System.out.println("5. Modificar vehículo");
            System.out.println("6. Eliminar vehículo");
            System.out.println("7. Nuevo alquiler");
            System.out.println("8. Vehículos por categoría");
            System.out.println("9. Historial cliente");
            System.out.println("0. Salir");

            op = Integer.parseInt(sc.nextLine());

            switch (op) {

                //Cliente
                case 1:

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("DNI: ");
                    String dni = sc.nextLine();

                    System.out.print("Teléfono: ");
                    String telefono = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Dirección: ");
                    String direccion = sc.nextLine();

                    System.out.print("Carnet: ");
                    String carnet = sc.nextLine();

                    clienteDAO.insertar(
                            new Cliente(
                                    0,
                                    nombre,
                                    telefono,
                                    email,
                                    direccion,
                                    carnet
                            )
                    );

                    System.out.println("Cliente añadido");
                    break;

                //Empleado
                case 2:

                    System.out.println("=== NUEVO EMPLEADO ===");

                    System.out.print("Nombre completo: ");
                    String nombreEmp = sc.nextLine();

                    System.out.print("Cargo: ");
                    String cargo = sc.nextLine();

                    System.out.print("Oficina: ");
                    String oficina = sc.nextLine();

                    System.out.print("Turno: ");
                    String turno = sc.nextLine();

                    System.out.print("Campo extra 1: ");
                    String extra1 = sc.nextLine();

                    System.out.print("Campo extra 2: ");
                    String extra2 = sc.nextLine();

                    System.out.print("Campo extra 3: ");
                    String extra3 = sc.nextLine();

                    System.out.print("Años experiencia: ");
                    int exp = Integer.parseInt(sc.nextLine());

                    Empleado emp = new Empleado(
                        0,
                        nombreEmp,
                        "",
                        "",
                        cargo,
                        oficina,
                        turno,
                        exp
                    );

                    empleadoDAO.insertar(emp);

                    System.out.println("Empleado añadido correctamente");

                    break;

                //Categoria
                case 3:

                    System.out.print("Nombre categoría: ");
                    String nomCat = sc.nextLine();

                    System.out.print("Descripción: ");
                    String descCat = sc.nextLine();

                    categoriaDAO.insertar(
                            new Categoria(nomCat, descCat)
                    );

                    System.out.println("Categoría añadida");
                    break;

                //Vehiculo
                case 4:

                    System.out.print("Matrícula: ");
                    String mat = sc.nextLine();

                    System.out.print("Marca: ");
                    String marca = sc.nextLine();

                    System.out.print("Modelo: ");
                    String mod = sc.nextLine();

                    System.out.print("Año: ");
                    int anio = Integer.parseInt(sc.nextLine());

                    System.out.print("Combustible: ");
                    String comb = sc.nextLine();

                    System.out.print("Plazas: ");
                    int plazas = Integer.parseInt(sc.nextLine());

                    System.out.print("Precio/día: ");
                    double precio = Double.parseDouble(sc.nextLine());

                    System.out.print("Estado: ");
                    String estado = sc.nextLine();


                    //Seleccion de categoria para guardar el vehiculo que se esta creando

                    System.out.println("\nCATEGORÍAS DISPONIBLES");

                    List<Categoria> categoriasVehiculo = categoriaDAO.listar();

                    //en caso de que no haya categorias aun
                    if (categoriasVehiculo.isEmpty()) {
                        System.out.println("No hay categorías disponibles");
                        break;
                    }

                    //Bucle for clasico para mostrar todas las categorias enumeradas
                    for (int i = 0; i < categoriasVehiculo.size(); i++) {
                        System.out.println((i + 1) + " - " + categoriasVehiculo.get(i).getNombre());
                    }

                    System.out.print("Selecciona categoría: ");
                    int opCatVehiculo = Integer.parseInt(sc.nextLine().trim()) - 1;

                    //en caso de seleccionar una categoria que no exista, da un error sin romper el programa
                    if (opCatVehiculo < 0 || opCatVehiculo >= categoriasVehiculo.size()) {
                        System.out.println("Categoría inválida");
                        break;
                    }

                    int catId = categoriasVehiculo.get(opCatVehiculo).getId();



                    vehiculoDAO.insertar(
                            new Vehiculo(mat, marca, mod, anio, comb, plazas, precio, estado, catId)
                    );

                    System.out.println("Vehículo añadido");
                    break;

                case 5:

                    System.out.print("Matrícula: ");
                    String mat2 = sc.nextLine();

                    System.out.print("Nuevo precio: ");
                    double precio2 = Double.parseDouble(sc.nextLine());

                    System.out.print("Nuevo estado: ");
                    String estado2 = sc.nextLine();

                    vehiculoDAO.actualizarPrecioEstado(mat2, precio2, estado2);

                    System.out.println("Vehículo actualizado");

                    break;

                case 6:

                    System.out.print("Matrícula del vehículo a eliminar: ");
                    String matriculaEliminar = sc.nextLine();

                    boolean eliminado = vehiculoDAO.eliminar(matriculaEliminar);

                    //en caso de que no se pueda eliminar el vehiculo, no se romperá el programa
                    if (eliminado) {
                        System.out.println("Vehículo eliminado");
                    } else {
                        System.out.println("No se pudo eliminar el vehículo");
                    }

                    break;

                //Alquiler
                case 7:

                    System.out.println("NUEVO ALQUILER");

                    System.out.println("\n¿Quién inicia el alquiler?");
                    System.out.println("1. Cliente");
                    System.out.println("2. Empleado");

                    //lee el resultado y lo pasa a numero
                    int tipo = Integer.parseInt(sc.nextLine().trim());

                    //declaración de variables para despues usarlas
                    Cliente clienteSel = null;
                    Empleado empleadoSel = null;

                    if (tipo == 1) {

                        clienteSel = seleccionarCliente(sc, clienteDAO);

                    } else if (tipo == 2) {

                        empleadoSel = seleccionarEmpleado(sc, empleadoDAO);

                    } else {
                        System.out.println("Opción inválida");
                        break;
                    }

                    Vehiculo vehiculoSel = seleccionarVehiculo(sc, vehiculoDAO);

                    if (vehiculoSel == null) {
                        System.out.println("Vehículo no válido");
                        break;
                    }

                    System.out.print("\nPrecio total: ");
                    double precio3 = Double.parseDouble(sc.nextLine().trim());

                    Date ahora = new Date();

                    Alquiler alquiler = new Alquiler();

                    alquiler.setFechaInicio(ahora);
                    //Establece determinadamente que el alquiler dura 3 dias
                    alquiler.setFechaDevolucionPrevista(new Date(System.currentTimeMillis() + 3L * 24 * 60 * 60 * 1000));
                    alquiler.setPrecioTotal(precio3);
                    alquiler.setEstadoContrato("ACTIVO");

                    alquiler.setClienteId(clienteSel != null ? clienteSel.getId() : null);
                    alquiler.setEmpleadoId(empleadoSel != null ? empleadoSel.getId() : null);

                    alquiler.setVehiculoMatricula(vehiculoSel.getMatricula());

                    alquilerDAO.insertar(alquiler);

                    System.out.println("\n✔ Alquiler creado correctamente");

                    break;

                case 8:


                    System.out.println(" VEHÍCULOS POR CATEGORÍA");

                    //Listar categorías
                    List<Categoria> categorias = categoriaDAO.listar();

                    if (categorias.isEmpty()) {
                        System.out.println("No hay categorías disponibles");
                        break;
                    }

                    for (int i = 0; i < categorias.size(); i++) {
                        System.out.println((i + 1) + " - " + categorias.get(i).getNombre());
                    }

                    System.out.print("Selecciona categoría: ");
                    int opCat = Integer.parseInt(sc.nextLine().trim()) - 1;

                    if (opCat < 0 || opCat >= categorias.size()) {
                        System.out.println("Categoría inválida");
                        break;
                    }

                    Categoria catSel = categorias.get(opCat);

                    //Obtener vehículos
                    List<Vehiculo> todos = vehiculoDAO.listar();

                    System.out.println("\n--- VEHÍCULOS DE LA CATEGORÍA: " + catSel.getNombre() + " ---");

                    boolean hay = false;

                    for (Vehiculo v : todos) {

                        if (v.getCategoriaId() == catSel.getId()) {
                            System.out.println(v.getMatricula() + " - " + v.getMarca() + " " + v.getModelo());
                            hay = true;
                        }
                    }

                    //en caso de que no se haya introducido aun vehiculos en la categoria
                    if (!hay) {
                        System.out.println("No hay vehículos en esta categoría");
                    }

                    break;

                //Historial de alquileres
                case 9:

                    System.out.print("ID cliente: ");
                    int idCliHist = Integer.parseInt(sc.nextLine());

                    List<Alquiler> historial = alquilerDAO.historialPorCliente(idCliHist);

                    for (Alquiler a2 : historial) {
                        System.out.println(a2);
                    }

                    break;
            }

        } while (op != 0);

        System.out.println("FIN DEL PROGRAMA");
    }

    //metodo para mostrar la lista de clientes en la consola
    private static Cliente seleccionarCliente(Scanner sc, ClienteDAO clienteDAO) {

        System.out.println("\n--- CLIENTES ---");

        List<Cliente> clientes = clienteDAO.listar();

        for (int i = 0; i < clientes.size(); i++) {
            System.out.println((i + 1) + " - " + clientes.get(i).getNombreCompleto());
        }

        System.out.print("Selecciona cliente: ");

        String input = sc.nextLine().trim();
        int op = Integer.parseInt(input);

        return clientes.get(op - 1);
    }

    private static Empleado seleccionarEmpleado(Scanner sc, EmpleadoDAO dao) {

        System.out.println("\n--- EMPLEADOS ---");

        List<Empleado> lista = dao.listar();

        for (Empleado e : lista) {
            System.out.println(e.getId() + " - " + e.getNombreCompleto());
        }

        System.out.print("Selecciona empleado: ");

        String input = sc.nextLine().trim();
        int id = Integer.parseInt(input);

        for (Empleado e : lista) {
            if (e.getId() == id) {
                return e;
            }
        }

        System.out.println("Empleado no válido");
        return null;
    }

    private static Vehiculo seleccionarVehiculo(Scanner sc, VehiculoDAO vehiculoDAO) {

        System.out.println("\n--- VEHÍCULOS DISPONIBLES ---");

        List<Vehiculo> disponibles = vehiculoDAO.listar();

        if (disponibles.isEmpty()) {
            System.out.println("No hay vehículos");
            return null;
        }

        for (int i = 0; i < disponibles.size(); i++) {
            System.out.println((i + 1) + " - " + disponibles.get(i).getMatricula());
        }

        System.out.print("Selecciona vehículo: ");
        int op = Integer.parseInt(sc.nextLine().trim()) - 1;

        if (op < 0 || op >= disponibles.size()) {
            System.out.println("Vehículo inválido");
            return null;
        }

        return disponibles.get(op);
    }
}

