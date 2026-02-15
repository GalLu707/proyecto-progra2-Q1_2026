/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_progra2_battleship;

import javax.swing.JOptionPane;

public class Battleshiplogic {

    private final int DIM = 8;
    private int [][] mapa;
    
    public Battleshiplogic(){
        mapa = new int[DIM][DIM];
    }

    public boolean puedecolocarse(int fila, int columna, int tamaño, boolean esVerti){
        battleshipEstetica be = new battleshipEstetica();
        if(esVerti){
            if(fila+ tamaño > DIM|| fila < 0)return false;
        } else{
            if(columna+ tamaño> DIM|| columna<0)return false;
        }
        
        for (int i = 0; i < tamaño; i++) {
            int r = esVerti ? fila + i : fila;
            int c = esVerti ? columna: columna +i;
            if(mapa[r][c] != 0)return false;
        }
        return true;
    }

    public boolean insertarBarco(int fila, int columna, Barco barco, boolean esverti){
        int tam = barco.getTamaño();
        
        if(puedecolocarse(fila, columna, tam, esverti)){
            for (int i = 0; i < tam; i++) {
                if(esverti){
                    mapa[fila+1][columna]=1;
                    
                }else{
                    mapa[fila][columna+i]=1;
                }
            }
            return true;
        }
        return true;
    }
    
    public int[][] getMapa(){
        return mapa;
    }
    
    
    public void colocarBarco(int f, int c){
        if (true) {// cambiar eso plox
            
        }
        mapa[f][c]= 1;
        //repaint();
    }
    public void generartablero(Player p){
        Barco[][] nuevoTablero = new Barco[8][8];
        //for(Barco b :)
    }
    
    private boolean espacioValido(){
      return true;  
    } 
    
}
    
    
    
    

