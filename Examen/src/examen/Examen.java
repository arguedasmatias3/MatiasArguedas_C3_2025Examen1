/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examen;
import javax.swing.JOptionPane;

/**
 *
 * @author PCadmin
 */
public class Examen {
    
    public static void main(String[] args) {
            Agente agente = solAgente();
            int continuar =0;
            int numFacturas = 0;
            double bono=0;
            int puntos =0;
            boolean extra= false;
            String bonoextra ="";
            int total=0;
            
             while (continuar==0) {
                    Facturas facturas = solFacturas(); 
                    numFacturas++;
                    JOptionPane.showMessageDialog(null,facturas.toString());
                    if (facturas.getElectricos() >=1 && facturas.getAutomotriz() >=1 && facturas.getConstruccion() >=1) {
                        bono=bono+0.10*facturas.getMonto();
                        puntos=puntos+3;
                    }
                    
                    
                    if(facturas.getElectricos() >=1 && facturas.getAutomotriz() >=1 && facturas.getConstruccion() >=1) {
                            bono=bono;
                            puntos=puntos;
                        } else if(facturas.getElectricos() >=3){
                            bono=bono+0.04*facturas.getMonto();
                            puntos=puntos+1;
                            }else {
                            bono=bono+0.02*facturas.getMonto();
                        }
                    if(facturas.getElectricos() >=1 && facturas.getAutomotriz() >=1 && facturas.getConstruccion() >=1) {
                            bono=bono;
                            puntos=puntos;
                        } else if(facturas.getAutomotriz() >=4){
                            bono=bono+0.04*facturas.getMonto();
                            puntos=puntos+1;
                            }else {
                            bono=bono+0.02*facturas.getMonto();
                        }
                    if(facturas.getElectricos() >=1 && facturas.getAutomotriz() >=1 && facturas.getConstruccion() >=1) {
                            bono=bono;
                            puntos=puntos;
                        } else if(facturas.getConstruccion() >=4){
                            bono=bono+0.08*facturas.getMonto();
                            puntos=puntos+2;
                             
                        }
                    if(facturas.getMonto()>= 50000){
                        bono=bono+0.05*facturas.getMonto();
                        puntos=puntos+1;
                    }
                    if(facturas.getMonto()>= 300000){
                        bono=bono+20000;
                        extra=true;
                        bonoextra="SI";
                    }bonoextra="NO";
                    
                    total=facturas.getMonto();
                    String opcion=JOptionPane.showInputDialog("Tiene mas facturas que deba registrar?  Respuestas:SI/NO");
              
                     if (opcion.equalsIgnoreCase("NO")) {
                        continuar++; // sale del bucle
                     }
                     
             }JOptionPane.showMessageDialog(null,"El agente vendedor: " + agente.getNombre()
              + "  codigo:"+ agente.getCodigo()+"\n  Vendio un total de: "
              +total+"\n  Obtuvo un total de comisiones (bonos) de: "
              +bono+"\n  Puntos obtenidos por el vendedor: "+puntos+"\n4El agente "+bonoextra+" consigo el BONO EXTRA"
              +"\n  El agente vendedor "+agente.getVehiculo()+" tiene vehiculo propio  "
                      +"\nSucursal: "+agente.getSucursal());
             
    }
     public static Agente solAgente(){
        String nombre = JOptionPane.showInputDialog("Digite su nombre");
        String lectura =  JOptionPane.showInputDialog("Digite su cedula");
        int cedula=Integer.parseInt(lectura);
        String lectura2 =  JOptionPane.showInputDialog("Digite su codigo");
        int codigo=Integer.parseInt(lectura2);
        String sucursal =  JOptionPane.showInputDialog("Digite la sucursal a la que pertenece");
        String vehiculo =  JOptionPane.showInputDialog("Cuenta con vehiculo propio?   SI/NO");

        Agente agente = new Agente(nombre,cedula,codigo,sucursal,vehiculo);
        return agente;
     }
      public static Facturas solFacturas(){
        
        String cliente = JOptionPane.showInputDialog("Ingrese el nombre del cliente:");  
        
        String lectura3 = JOptionPane.showInputDialog("Ingrese la cedula del cliente:");
        int cedcliente=Integer.parseInt(lectura3);
        
        String lectura4 = JOptionPane.showInputDialog("Ingrese el  codigo de la factura:");
        int codigo=Integer.parseInt(lectura4);
        
        String lectura5 = JOptionPane.showInputDialog("Ingrese el  monto de la factura:");
        int monto=Integer.parseInt(lectura5);
        
        String lectura6 = JOptionPane.showInputDialog("Ingrese el  mes de la factura:");
        int mes=Integer.parseInt(lectura6);
        
        String lectura7 = JOptionPane.showInputDialog("Cuantos productos electricos"
                + " contiene la factura?");
        int electricos=Integer.parseInt(lectura7);
        String lectura8 = JOptionPane.showInputDialog("Cuantos productos de automotriz"
                + " contiene la factura?");
        int automotriz=Integer.parseInt(lectura8);
        String lectura9 = JOptionPane.showInputDialog("Cuantos productos de construccion"
                + " contiene la factura?");
        int construccion=Integer.parseInt(lectura9);
        Facturas facturas =new Facturas(cliente,cedcliente,codigo,monto,mes,
                 electricos,automotriz,construccion) ;
           return facturas;
     }

      
         
     }


