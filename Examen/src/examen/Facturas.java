/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examen;

/**
 *
 * @author PCadmin
 */
public class Facturas {
    private String cliente;
    private int cedcliente;
    private int fcodigo;
    private int monto;
    private int mes;
    private int electricos;
    private int automotriz;
    private int construccion;
    
     public int getMonto() {
        return monto;
    }

    public void setMonto(int monto) {
        this.monto = monto;
    }
        public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }
     public int getElectricos() {
        return electricos;
    }

    public void setElectricos(int electricos) {
        this.electricos = electricos;
    }
    
    public int getAutomotriz() {
        return automotriz;
    }

    public void setAutomotriz(int automotriz) {
        this.automotriz = automotriz;
    }
    public int getConstruccion() {
        return construccion;
    }

    public void setConstruccion(int construccion) {
        this.construccion = construccion;
    }    
    public Facturas(String cliente,int cedcliente, int fcodigo,
    int monto,int mes, int electricos, int automotriz, int construccion) {
        this.cliente = cliente;
        this.cedcliente = cedcliente;
        this.monto = monto;
        this.fcodigo = fcodigo;
        this.mes = mes;
        this.electricos = electricos;
        this.automotriz= automotriz;
        this.construccion = construccion;
        
    }
    
    public String toString() {
        return "Cliente: " + cliente + "\nCedula: " + cedcliente +"\nCodigo Factura: "
                + fcodigo +"\nElectricos: " + electricos +"\nAutomotriz: "+ automotriz
                + "\nConstruccion: " + construccion+ "\nMontoFactura: " + monto;
    }
}
