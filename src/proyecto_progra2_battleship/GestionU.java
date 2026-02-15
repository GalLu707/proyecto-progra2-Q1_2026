 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_progra2_battleship;

import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author USER
 */
      public class GestionU{
           public static GestionU instance;
           private final ArrayList<Player> ListaU;
           private Player UserLogged;
           
           GestionU(){
               ListaU = new ArrayList<>();
               
           }
          public Player buscarop(String nombreo) {
              GestionU sis = GestionU.getInstance();

              for (Player p : sis.getListaU()) {
                  return p;
              }

              return null;

          }
  
           public static GestionU getInstance(){
               if(instance == null){
                   instance = new GestionU();
               }
               return instance;
           }
          
           public void registrarU(Player nuevo) throws Exception{
               for(Player u : ListaU) {
                   if(u.getUsuario().equalsIgnoreCase(nuevo.getUsuario())){
                     
                       throw new Exception ("el usuario ya existe");
                   }
               }
               ListaU.add(nuevo);
           }
           
           public boolean login(String user, String contra){
               for (Player u: ListaU) {
                   if(u.getUsuario().equals(user) && u.getContraseña().equals(contra)){
                       UserLogged =u;
                       return true;
                   }
               }
               return false;
           }

        public Player getUserLogged() {
            return UserLogged;
           }

    public void setUserLogged(Player UserLogged) {
        this.UserLogged = UserLogged;
    }
        
        
        
        
        public boolean hayUser(){
            return !ListaU.isEmpty();
        }
        

           public boolean esPasswordSegura(String password) {

               String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&*]).{3,}$";
               return password.matches(regex);
        }

//        public class GestionJuego {
//
//            private Player jugador1;
//            private Player jugador2;
//
//        }

        public boolean existeUsuario(String nombre) {
    for (Player u : ListaU) {
        if (u.getUsuario().equalsIgnoreCase(nombre)) {
            return true;
        }
    }
    return false;
}
        public boolean registrarUsuario(Player nuevo) {
    for (Player u : ListaU) {
        // Comparamos ignorando mayúsculas y minúsculas
        if (u.getUsuario().equalsIgnoreCase(nuevo.getUsuario())) {
            System.out.println("Error: El usuario ya existe.");
            return false; 
        }
    }
    ListaU.add(nuevo);
    return true;
}

    public ArrayList<Player> getListaU() {
        return ListaU;
    }
        public Player buscarUsuario(String nombre) {
        for (Player p : ListaU) {
            if (p.getUsuario().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;

    }
}


