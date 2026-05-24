package modelo;

import java.util.Date;

public class Alquiler {

    private Date fechaInicio;
    private Date fechaDevolucionPrevista;
    private Date fechaDevolucionReal;
    private double precioTotal;
    private String estadoContrato;

    public Alquiler(Date fechaInicio, Date fechaDevolucionPrevista,
                    Date fechaDevolucionReal, double precioTotal,
                    String estadoContrato) {

        this.fechaInicio = fechaInicio;
        this.fechaDevolucionPrevista = fechaDevolucionPrevista;
        this.fechaDevolucionReal = fechaDevolucionReal;
        this.precioTotal = precioTotal;
        this.estadoContrato = estadoContrato;
    }

    @Override
    public String toString() {
        return "Alquiler{" +
                "precioTotal=" + precioTotal +
                ", estado='" + estadoContrato + '\'' +
                '}';
    }
}
