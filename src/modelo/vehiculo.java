/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.Serializable;

/**
 *
 * @author megd
 */
public abstract class vehiculo implements Serializable, IExportable, ICargoExtra {

    private static final long serialVersionUID = 1L;
    public static final double MULTA_TICKET = 200.0;

    private String placa;
    private String procedencia;
    private String zona;
    private int espacio;
    private double horas;
    private boolean ticketPerdido;
    private boolean lavado;

    public vehiculo(String placa, String procedencia, String zona, int espacio,
            double horas, boolean ticketPerdido, boolean lavado) {
        if (placa.trim().equals("")) {
            this.placa = "SIN PLACA";
        } else {
            this.placa = placa.trim();
        }//Fin del If
        setProcedencia(procedencia);
        setZona(zona);
        setEspacio(espacio);
        setHoras(horas);
        this.ticketPerdido = ticketPerdido;
        this.lavado = lavado;
    }//Fin Constructor

    //La placa solo tiene getter
    public String getPlaca() {
        return placa;
    }//Fin del Metodo

    public String getProcedencia() {
        return procedencia;
    }//Fin del Metodo

    public void setProcedencia(String procedencia) {
        if (procedencia.trim().equals("")) {
            this.procedencia = "Honduras";
        } else {
            this.procedencia = procedencia;
        }//Fin del If
    }//Fin del Metodo

    public String getZona() {
        return zona;
    }//Fin del Metodo

    public void setZona(String zona) {
        if (zona.trim().equals("")) {
            this.zona = "Sol";
        } else {
            this.zona = zona;
        }//Fin del If
    }//Fin del Metodo

    public int getEspacio() {
        return espacio;
    }//Fin del Metodo

    public void setEspacio(int espacio) {
        if (espacio >= 1) {
            this.espacio = espacio;
        } else {
            this.espacio = 1;
        }//Fin del If
    }//Fin del Metodo

    public double getHoras() {
        return horas;
    }//Fin del Metodo

    public void setHoras(double horas) {
        if (horas > 0) {
            this.horas = horas;
        } else {
            this.horas = 0;
        }//Fin del If
    }//Fin del Metodo

    public boolean isTicketPerdido() {
        return ticketPerdido;
    }//Fin del Metodo

    public void setTicketPerdido(boolean ticketPerdido) {
        this.ticketPerdido = ticketPerdido;
    }//Fin del Metodo

    public boolean isLavado() {
        return lavado;
    }//Fin del Metodo

    public void setLavado(boolean lavado) {
        this.lavado = lavado;
    }//Fin del Metodo

    //Cobro por hora o fraccion, con 15 minutos de tolerancia
    public int getHorasCobradas() {
        if (horas <= 0.25) {
            return 0;
        }//Fin del If
        int enteras = (int) horas;
        if (horas > enteras) {
            enteras = enteras + 1;
        }//Fin del If
        return enteras;
    }//Fin del Metodo

    //Cada zona cambia el precio por hora
    public double getFactorZona() {
        double factor;
        switch (zona) {
            case "Sombra":
                factor = 1.20;
                break;
            case "Techada":
                factor = 1.35;
                break;
            case "Preferencial":
                factor = 0.50;
                break;
            default:
                factor = 1.0;
                break;
        }//Fin del Switch
        return factor;
    }//Fin del Metodo

    //Codigo del espacio, por ejemplo SB-03
    public static String codigoEspacio(String zona, int numero) {
        String prefijo;
        switch (zona) {
            case "Sombra":
                prefijo = "SB";
                break;
            case "Techada":
                prefijo = "TE";
                break;
            case "Preferencial":
                prefijo = "PR";
                break;
            case "Extranjeros":
                prefijo = "EX";
                break;
            default:
                prefijo = "SO";
                break;
        }//Fin del Switch
        return prefijo + "-" + (numero < 10 ? "0" : "") + numero;
    }//Fin del Metodo

    public String getCodigoEspacio() {
        return codigoEspacio(zona, espacio);
    }//Fin del Metodo

    //Metodos abstractos que cada hija debe sobrescribir
    public abstract String getTipo();

    public abstract String getDatoPropio();

    public abstract double calcularTarifa();

    public abstract double getCostoLavado();

    @Override
    public double calcularCargoExtra() {
        double cargo = 0;
        if (ticketPerdido) {
            cargo = cargo + MULTA_TICKET;
        }//Fin del If
        if (lavado) {
            cargo = cargo + getCostoLavado();
        }//Fin del If
        return cargo;
    }//Fin del Metodo

    public double calcularTotal() {
        return calcularTarifa() + calcularCargoExtra();
    }//Fin del Metodo

    @Override
    public String toCSV() {
        return getTipo() + "," + placa + "," + procedencia + "," + zona + ","
                + getCodigoEspacio() + "," + horas + "," + getHorasCobradas() + ","
                + getDatoPropio() + "," + (ticketPerdido ? "Si" : "No") + ","
                + (lavado ? "Si" : "No") + "," + calcularTotal();
    }//Fin del Metodo

}//Fin Class