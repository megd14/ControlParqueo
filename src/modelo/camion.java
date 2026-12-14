/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author megd
 */
public class camion extends vehiculo {

    private static final long serialVersionUID = 1L;
    private int numeroEjes;

    public Camion(String placa, String procedencia, String zona, int espacio,
            double horas, boolean ticketPerdido, boolean lavado, int numeroEjes) {
        super(placa, procedencia, zona, espacio, horas, ticketPerdido, lavado);
        setNumeroEjes(numeroEjes);
    }//Fin Constructor

    public int getNumeroEjes() {
        return numeroEjes;
    }//Fin del Metodo

    public void setNumeroEjes(int numeroEjes) {
        if (numeroEjes >= 2 && numeroEjes <= 6) {
            this.numeroEjes = numeroEjes;
        } else {
            this.numeroEjes = 2;
        }//Fin del If
    }//Fin del Metodo

    @Override
    public String getTipo() {
        return "Camion";
    }//Fin del Metodo

    @Override
    public String getDatoPropio() {
        return numeroEjes + " ejes";
    }//Fin del Metodo

    @Override
    public double calcularTarifa() {
        return (getHorasCobradas() * 50 * getFactorZona()) + (numeroEjes * 25);
    }//Fin del Metodo

    @Override
    public double getCostoLavado() {
        return 250;
    }//Fin del Metodo

}//Fin Class