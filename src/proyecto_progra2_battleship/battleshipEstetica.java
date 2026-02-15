/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_progra2_battleship;


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.io.IOException;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JToggleButton;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;



public class battleshipEstetica extends JPanel {
    private final int Filas =8;
    private final int Columnas =8;
    private int turno =1;
    private JLabel LblTurno;
   private int barcosColocados= 0;
   private int turnoDeColocacion= 1;
   private boolean faseAtaque = false;
   private int turnoAtaque = 1;
   
   
    private int[][] tableroLogico = new int[Filas][Columnas];
    
    public battleshipEstetica(){
        this.setOpaque(false);
    }

 public void procesarAccion(){
     Congifuracion cg = new Congifuracion();
//     int limite= cg.getCantidadBarcos();
//     
//     if(!faseAtaque){
//         Battleshiplogic loac =(turnoDeColocacion==1)? logicaJ1:logicaJ2;
//
//         if(loac.insertarBarco(fila, columna, barco, faseAtaque))
//                 }
//     
     
 }
    
    
    
    
    
    @Override
   protected void paintComponent(Graphics d){
       super.paintComponent(d);
       
       int size = Math.min(getWidth(), getHeight())/8;
       Color colorBorde = new Color(0,12,181);
           for(int i = 0; i<Filas; i++){
               for (int j = 0; j < Columnas; j++) {
                   
                   if((i+j)%2==0){
                       d.setColor(new Color(0 ,191, 255));
                   }else{
                        d.setColor(new Color(0 ,181, 255));
                   }
                   d.fillRect(j * size, i* size, size, size);
                   
                   d.setColor(colorBorde);
                   d.drawRect(j* size, i*size, size, size);
               }
   }
       
}

    public JFrame mostrarT() {
        JFrame FrameI = new JFrame();
        JPanel dentro = new JPanel();
        FrameI.setSize(1920, 1080);
        FrameI.setLocationRelativeTo(null);
        FrameI.setDefaultCloseOperation(EXIT_ON_CLOSE);
        FrameI.setTitle("tablerito");
        
        //constructores
        GestionU gu = new GestionU();
        ElGui g = new ElGui();
        battleshipEstetica tablero = new battleshipEstetica();
        
      //panel del fondo
        ElGui.PanelF holi = new ElGui.PanelF("src/Imagenes/fondobs.jpg");
        holi.setLayout(new BorderLayout());

       //se añade el panel al frame
        FrameI.add(holi);
        
        
        
        
        
     //la font de los botones
        Font uuu = new Font("Comic Sans MS", Font.BOLD, 0x14);
        
        JPanel Plate = new JPanel(new BorderLayout());
        Plate.setOpaque(false);
        
        
        //elementos de uno a uno
        JLabel User1 = new JLabel("JUGADOR 1: "+ gu.getUserLogged() );
        JLabel User2 = new JLabel("JUGADOR 2: " + g.oponente);
       //fonts 
        User1.setFont(uuu);
        User2.setFont(uuu);
        User1.setForeground(Color.WHITE);
        User2.setForeground(Color.WHITE);
        
        
        //cosas que van dentrodel panel al lado del tablero
       ButtonGroup bg = new ButtonGroup();
       
       JToggleButton vertical = new JToggleButton("Poner verticalmente");
       JToggleButton hori = new JToggleButton("Poner horizontalmente");
       bg.add(hori); bg.add(vertical);
       JButton btnConfirmar = new JButton("confirmar accion");
        JButton Retirada = new JButton("RETIRADA");
       JButton info = new JButton("info partida");
       JButton ponerBarcos = new JButton("Poner Barcos");
       JButton Iniciar = new JButton("Iniciar partida");
       JButton tipoB = new JButton("tipo de Barco");
       JPanel dere = new JPanel();
       JPanel izq = new JPanel();
       
       holi.add(izq);
       holi.add(dere);
       dere.setOpaque(false);
       izq.setOpaque(false);
       holi.setLayout(new GridLayout(1,2,10,20));
       izq.setLayout(new GridLayout(5,3,100,100));
       dere.setLayout(new GridLayout(1,1,10,20));

       

       
       //lado izquierdo de la pantalla
       
       izq.add(User1);
       izq.add(User2);
       izq.add(tipoB);
       izq.add(ponerBarcos);
       izq.add(Iniciar);
       izq.add(Retirada);
       izq.add(hori);
       izq.add(vertical);
       izq.add(btnConfirmar);
       izq.add(info);
       
       
       //lado derecho de la pantalla
       

  
//        // turno
//        LblTurno = new JLabel("esperando Inicio...");
//        LblTurno.setFont(uuu);
//        LblTurno.setForeground(Color.WHITE);
//       // LblTurno.setAlignmentX(Component.CENTER_ALIGNMENT);
//        
//        //panel para los botones pros
//       JPanel minipanel = new JPanel(new GridLayout(2,1,5,5));
//       minipanel.setOpaque(false);
//       minipanel.setMaximumSize(new Dimension(250,250));

//       btnConfirmar.setAlignmentX(Component.CENTER_ALIGNMENT);
//       
//       

//        
//        
//        JPanel panelB = new JPanel();
//        panelB.add(LblTurno);
//
//        
//        
//        
//        
//        panelB.setLayout(new BoxLayout(panelB, BoxLayout.Y_AXIS));
//        
//        Retirada.setFont(new Font("Comic Sans MS", Font.BOLD, 0x14));
//        ponerBarcos.setFont(new Font("Comic Sans MS", Font.BOLD, 0x14));
//        info.setFont(new Font("Comic Sans MS", Font.BOLD, 0x14));
//        
//        panelB.add(LblTurno);
//        panelB.add(User1);
//        panelB.add(User2);
//        
//        
//        panelB.add(ponerBarcos);
//        
//        panelB.add(Retirada);
//        
//        panelB.add(info);
//        hori.setSelected(true);
//        

//        
//        dentro.add(new JLabel("orientacion"));
//        dentro.add(hori);
//        dentro.add(vertical);
//        panelB.add(dentro);
//        panelB.add(minipanel);
//        dentro.add(Box.createVerticalStrut(15));
//        dentro.add(btnConfirmar);
//        
//        hori.addActionListener(e->{
//        if(hori.isSelected()){
//            vertical.setSelected(false);
//   
//        }
//    });
//        
//        vertical.addActionListener(e->{
//            if(vertical.isSelected()){
//            hori.setSelected(false);
//           }
//        });
////        JTextField posicion = new JTextField();
//        
//        
//        
//        
//        panelB.setOpaque(false);
//        panelB.setBorder(BorderFactory.createEmptyBorder(100, 100, 300, 350));
//
//        Plate.add(panelB, BorderLayout.SOUTH);
//        
//
//        
        ponerBarcos.addActionListener(e->{ 
            String filaStr = JOptionPane.showInputDialog(null, "Ingrese la fila del barco", "posicionamiento", JOptionPane.QUESTION_MESSAGE);
            String colStr = JOptionPane.showInputDialog(null, "Ingrese la fila del barco", "posicionamiento", JOptionPane.QUESTION_MESSAGE);
            
            if(filaStr != null && colStr != null){
                try{
                    int fila= Integer.parseInt(filaStr.trim())-1;
                    int colu= Integer.parseInt(colStr.trim())-1;
                    
                    if(fila>=0 && fila <8 && colu>=0 && colu<8){
                        //metodo para colocar barco
                    }else{
                        JOptionPane.showMessageDialog(null, "Fuera de rango");
                    }
 
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, "introduzca datos validos");
                }
                
                
            }
          
            
        });
//        
//        Plate.setOpaque(true);
//     


       
        dere.add(tablero, BorderLayout.CENTER);
        FrameI.setVisible(true);
        return FrameI;
    }
public void cambiarTurno(){
    GestionU gesti = GestionU.getInstance();
    
    turno =(turno ==1)?2:1;
    
    
    String nombrem;
    
    if(turno == 1){
        nombrem = gesti.getUserLogged().getUsuario();
        
    }else{
        ElGui g = new ElGui();
        nombrem = g.oponente.getUsuario();
      
       
    }
    
    
    String NombreActivo= gesti.getListaU().get(turno-1).getUsuario();
    LblTurno.setText("Turno de: " + NombreActivo);
    LblTurno.setForeground(turno == 1? Color.CYAN : Color.ORANGE);
}

    
}
