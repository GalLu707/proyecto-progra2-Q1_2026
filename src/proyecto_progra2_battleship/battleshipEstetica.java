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
import java.awt.event.MouseEvent;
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
   private int turnoActual = 1;
   Battleshiplogic logica1 = new Battleshiplogic();
   Battleshiplogic logica2 = new Battleshiplogic();
   Barco barcoSeleccionado = null;
   int BarcosPuestos1=0;
   int BarcosPuestos2=0;
   boolean haActurno = false;
   boolean haPuestoBarcoEnEsteTurno = false;
boolean haDisparadoEnEsteTurno = false;
    private int[][] tableroLogico = new int[Filas][Columnas];
    
    public battleshipEstetica(){
        this.setOpaque(false);
    }
   
    
    
    
    
    
    @Override
   protected void paintComponent(Graphics d){
       super.paintComponent(d);   
       int size = Math.min(getWidth(), getHeight())/8;
       
       Color colorMar = (turnoActual==1 )? new Color(0,191,255): new Color(200,20,60);
       Color ColorOscuro = colorMar.darker();
       
       Color colorBarco = new Color(135,153,181);
       
       Battleshiplogic logicaActiva =(turnoActual==1)? logica1: logica2;
       int[][] mp = logicaActiva.getMapa();
       Congifuracion cf = new Congifuracion();
       
           for(int i = 0; i<Filas; i++){
               for (int j = 0; j < Columnas; j++) {
                   
                   if (mp[i][j] == 1 && cf.isTutorial()) { 
                d.setColor(colorBarco);
            } else {
                
                d.setColor(((i + j) % 2 == 0) ? colorMar : ColorOscuro);
            }
                   //d.setColor(((i+j)%2 ==0)? colorMar: ColorOscuro);
                   d.fillRect(j* size, i*size, size, size);
                   
                   d.setColor(new Color(0,12,181));
                   d.drawRect(j*size, i*size, size, size);
                  // Battleshiplogic logicaAc =(turnoActual ==1 )? logica1: logica2;
//                   if(logicaAc.getMapa()[i][j]==1){
//                       d.setColor(Color.DARK_GRAY);
//                       d.fillOval(j*size+5, i*size +5, size-10, size -10);
//                   }
//                 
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
       
       Iniciar.addActionListener(e->{
           Congifuracion ff = new Congifuracion();
           int limite = ff.getBarcosPermitidos();
           
           if(BarcosPuestos1== limite && BarcosPuestos2 == limite){
               faseAtaque = true;
               JOptionPane.showMessageDialog(null, "barcos listos para la batalla");
           }else{
               JOptionPane.showMessageDialog(null, "ambos jugadores deben de tener "+ limite+ "de barcos puestos");
           }
       });

        ponerBarcos.addActionListener(e->{ 
            if(barcoSeleccionado== null){
                JOptionPane.showMessageDialog(null, "selecione un tipo de barco primero");
                return;
            }
            
            String filaStr = JOptionPane.showInputDialog(null, "Ingrese la fila del barco", "posicionamiento", JOptionPane.QUESTION_MESSAGE);
            String colStr = JOptionPane.showInputDialog(null, "Ingrese la fila del barco", "posicionamiento", JOptionPane.QUESTION_MESSAGE);
            
            if(filaStr != null && colStr != null){
                try{
                    int fila= Integer.parseInt(filaStr.trim())-1;
                    int colu= Integer.parseInt(colStr.trim())-1;
                    
                    Battleshiplogic LogicaActiva =(turnoActual==1)?logica1:logica2;
                    boolean esVert = vertical.isSelected();
                    
                    if(LogicaActiva.insertarBarco(fila, colu, barcoSeleccionado, esVert)){
                        if(turnoActual ==1)BarcosPuestos1++;
                        else BarcosPuestos2++;
                        haActurno = true;
                        repaint();
                    }else{
                        JOptionPane.showMessageDialog(null, "Fuera de rango");
                    }
 
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, "introduzca datos validos");
                }
                
                
            }
          
            
        });

        Retirada.addActionListener(e->{
            
        });
        btnConfirmar.addActionListener(e->{
        
    if (!haActurno) {
        JOptionPane.showMessageDialog(null, "No has realizado ninguna acción este turno.");
        return;
    }

    
    turnoActual = (turnoActual == 1) ? 2 : 1;
    haActurno = false; 
    
    String colorMsg = (turnoActual == 1) ? "Azul (J1)" : "Rojo (J2)";
    JOptionPane.showMessageDialog(null, "Turno cambiado. Tablero: " + colorMsg);
    
    repaint(); // Esto dispara el color en paintComponent

        });
        tipoB.addActionListener(e->{
            

    String[] opciones = {"Portaaviones (5)", "Acorazado (4)", "Submarino (3)", "Destructor (2)"};
    String seleccion = (String) JOptionPane.showInputDialog(null, "Seleccione un barco:", 
            "Tipo de Barco", JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

    if (seleccion != null) {
        if (seleccion.contains("Portaaviones")) barcoSeleccionado = new portaaviones();
        else if (seleccion.contains("Acorazado")) barcoSeleccionado = new Acorazado();
        else if (seleccion.contains("Submarino")) barcoSeleccionado = new Submarino();
        else if (seleccion.contains("Destructor")) barcoSeleccionado = new Destructor();
        
       
    }

        });

        Iniciar.addActionListener(e->{
            Congifuracion cf = new Congifuracion();
    int limite = cf.getBarcosPermitidos();
    
    
//    if (barcosPuestosJ1 == limite && barcosPuestosJ2 == limite) {
//        faseAtaque = true;
//        modoTutorial = false; // Opcional: Desactivar tutorial al iniciar la batalla real
//        JOptionPane.showMessageDialog(null, "¡La batalla comienza! Turno de ataque para el Jugador 1.");
//        turnoActual = 1;
//        repaint();
//    } else {
//        int faltantes = (turnoActual == 1) ? (limite - barcosPuestosJ1) : (limite - barcosPuestosJ2);
//        JOptionPane.showMessageDialog(null, "Aún faltan " + faltantes + " barcos por colocar.");
//    }

            
            
        });

       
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

    private void cambiarTurnoCompleto() {
    turnoActual = (turnoActual == 1) ? 2 : 1;
    
    // Reiniciamos las banderas para el siguiente jugador
    haPuestoBarcoEnEsteTurno = false;
    haDisparadoEnEsteTurno = false;
    
    // El mensaje indica el cambio de color
    String color = (turnoActual == 1) ? "Azul" : "Rojo";
    JOptionPane.showMessageDialog(null, "Turno del Jugador " + turnoActual + " (Tablero " + color + ")");
    
    repaint(); // Esto llamará al paintComponent con el nuevo color
}
    
    // Dentro de tu MouseListener del tablero
//public void mouseClicked(MouseEvent e) {
//    if (!faseAtaque) {
//        if (barcoSeleccionado == null) {
//            JOptionPane.showMessageDialog(null, "Primero selecciona un tipo de barco.");
//            return;
//        }
//
//        Battleshiplogic logicaActiva = (turnoActual == 1) ? logica1 : logica2;
//        
//        // Intentar insertar
//        if (logicaActiva.insertarBarco(filaClic, colClic, barcoSeleccionado, btnVertical.isSelected())) {
//            haPuestoBarcoEnEsteTurno = true; // <--- ¡Acción validada!
//            barcoSeleccionado = null; // Resetear selección para que elija otro
//            repaint();
//        }
//    } else {
//        // Lógica de disparo
//        haDisparadoEnEsteTurno = true; // <--- ¡Acción validada!
//        repaint();
//    }
//}
}
