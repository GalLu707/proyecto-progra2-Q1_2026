/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_progra2_battleship;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
public class Player {
//lo mas facil, la creacion del usuario y lo que se necesita
        private String usuario;
        private String contraseña;
        private int puntuacion;
        private ArrayList<String> HistorialPartida;
        private ArrayList<Barco> Bacoactual;

    @Override
    public String toString() {
        return "Player{" + "usuario=" + usuario + '}';
    }
        
        
        
        
        public Player(String usuario, String contraseña, int puntuacion){
            this.usuario= usuario;
            this.contraseña=contraseña;
            this.puntuacion= puntuacion;
            this.HistorialPartida = new ArrayList<>();
           
           
        }
        

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public void registrarResultado(String resultado){
        if(HistorialPartida.size()==10){
            HistorialPartida.remove(0);
        }
        HistorialPartida.add(resultado);
    }

    public ArrayList<String> getHistorialPartida() {
        return HistorialPartida;
    }
    
    
    
    
}

    