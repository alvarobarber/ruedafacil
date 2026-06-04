package dao;

import java.util.List;

//Creación de los metodos con parametros genericos que se aplicaran en las demas clases
public interface Crud<T> {

    void insertar(T obj);

    void actualizar(T obj);

    void eliminar(String id);

    List<T> listar();
}
