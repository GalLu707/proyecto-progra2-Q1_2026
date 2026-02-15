/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_progra2_battleship;


public class Barco {
    protected String nombre;
    protected String codigo;
    protected int tamaño;
    protected int golpesrecibidos;
    
    public Barco(String nombre, String codigo, int tamaño){
        this.nombre = nombre;
        this.codigo= codigo;
        this.tamaño= tamaño;
        this.golpesrecibidos=0;
        
    }
    public boolean estaHundido(){
       return golpesrecibidos >= tamaño;
    }
    
    public void recibirGolpes(){
        golpesrecibidos++;
    }
    
    public String getCodigo(){
        return codigo;
    }

    public int getTamaño() {
        return tamaño;
    }
    
 
   
}
   class portaaviones extends Barco{
    public portaaviones(){
        super("Portaaviones", "PA", 5);
    }
    
}

class Acorazado extends Barco{
    public Acorazado(){
        super("Acorazado","AZ" ,4);
        
    }
}
class Submarino extends Barco{
    public Submarino(){
        super("Submarino", "SM", 3);
        
    }

}

class Destructor extends Barco{
    public Destructor(){
        super("Destructor", "DT",2);
    }
}

