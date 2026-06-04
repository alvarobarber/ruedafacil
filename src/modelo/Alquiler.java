package modelo;

import java.util.Date;

public class Alquiler {

    private int id;
    private Date fechaInicio;
    private Date fechaDevolucionPrevista;
    private double precioTotal;
    private String estadoContrato;
    private Integer clienteId;
    private Integer empleadoId;
    private String vehiculoMatricula;

    public Alquiler() {}

    // Getters

    public int getId() {
        return id;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public Date getFechaDevolucionPrevista() {
        return fechaDevolucionPrevista;
    }

    public double getPrecioTotal() {
        return precioTotal;
    }

    public String getEstadoContrato() {
        return estadoContrato;
    }

    public Integer getClienteId() {
        return clienteId;
    }

    public Integer getEmpleadoId() {
        return empleadoId;
    }

    public String getVehiculoMatricula() {
        return vehiculoMatricula;
    }

    // Setters

    public void setId(int id) {
        this.id = id;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public void setFechaDevolucionPrevista(Date fechaDevolucionPrevista) {
        this.fechaDevolucionPrevista = fechaDevolucionPrevista;
    }

    //setters
    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
    }

    public void setEstadoContrato(String estadoContrato) {
        this.estadoContrato = estadoContrato;
    }

    public void setClienteId(Integer clienteId) {
        this.clienteId = clienteId;
    }

    public void setEmpleadoId(Integer empleadoId) {
        this.empleadoId = empleadoId;
    }

    public void setVehiculoMatricula(String vehiculoMatricula) {
        this.vehiculoMatricula = vehiculoMatricula;
    }


    //Uso de override para usar el metodo toString con los atributos exactos de alquiler
    @Override
    public String toString() {
        return "Alquiler{" +
                "id=" + id +
                ", fechaInicio=" + fechaInicio +
                ", fechaPrevista=" + fechaDevolucionPrevista +
                ", precio=" + precioTotal +
                ", estado='" + estadoContrato + '\'' +
                ", clienteId=" + clienteId +
                ", empleadoId=" + empleadoId +
                ", vehiculo='" + vehiculoMatricula + '\'' +
                '}';
    }
}