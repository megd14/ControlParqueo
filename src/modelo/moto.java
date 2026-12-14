/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author megd
 */
public class moto extends vehiculo {

    private static final long serialVersionUID = 1L;
    private int cascos;

    public moto(String placa, String procedencia, String zona, int espacio,
            double horas, boolean ticketPerdido, boolean lavado, int cascos) {
        super(placa, procedencia, zona, espacio, horas, ticketPerdido, lavado);
        setCascos(cascos);
    }//Fin Constructor

    public int getCascos() {
        return cascos;
    }//Fin del Metodo

    public void setCascos(int cascos) {
        if (cascos >= 0 && cascos <= 2) {
            this.cascos = cascos;
        } else {
            this.cascos = 0;
        }//Fin del If
    }//Fin del Metodo

    @Override
    public String getTipo() {
        return "Moto";
    }//Fin del Metodo

    @Override
    public String getDatoPropio() {
        return cascos + " casco(s) en custodia";
    }//Fin del Metodo

    @Override
    public double calcularTarifa() {
        return (getHorasCobradas() * 15 * getFactorZona()) + (cascos * 10);
    }//Fin del Metodo

    @Override
    public double getCostoLavado() {
        return 50;
    }//Fin del Metodo

}//Fin Class