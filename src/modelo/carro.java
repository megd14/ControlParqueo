/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author megd
 */
public class carro extends vehiculo {

    private static final long serialVersionUID = 1L;
    private boolean pickup;

    public carro(String placa, String procedencia, String zona, int espacio,
            double horas, boolean ticketPerdido, boolean lavado, boolean pickup) {
        super(placa, procedencia, zona, espacio, horas, ticketPerdido, lavado);
        this.pickup = pickup;
    }//Fin Constructor

    public boolean isPickup() {
        return pickup;
    }//Fin del Metodo

    public void setPickup(boolean pickup) {
        this.pickup = pickup;
    }//Fin del Metodo

    @Override
    public String getTipo() {
        return "Carro";
    }//Fin del Metodo

    @Override
    public String getDatoPropio() {
        return pickup ? "Pickup / camioneta" : "Turismo";
    }//Fin del Metodo

    @Override
    public double calcularTarifa() {
        double tarifaHora = 30;
        if (pickup) {
            tarifaHora = 40;
        }//Fin del If
        return getHorasCobradas() * tarifaHora * getFactorZona();
    }//Fin del Metodo

    @Override
    public double getCostoLavado() {
        return pickup ? 150 : 100;
    }//Fin del Metodo

}//Fin Class