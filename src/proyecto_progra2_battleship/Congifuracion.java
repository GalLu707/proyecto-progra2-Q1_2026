/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_progra2_battleship;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JToggleButton;

public class Congifuracion {
    private JRadioButton reasy, rnormal, rexpert, rgenious;  
    private ButtonGroup grupodifi;
    private int BarcosP;
    private String Dificul;
    
    private int barcosPermitidos; 
    private boolean tutorial = true;// luego en false deberia ser modo arcade
    
    
    
    public void setConfi(String dif, int cant){
        this.Dificul = dif;
        this.BarcosP = cant;
    }

    public void setTutorial(boolean tutorial) {
        this.tutorial = tutorial;
    }
    
       
    public void crearPanelD(JPanel contenedor){
        reasy = new JRadioButton("modo facil(5 barcos)");
        rnormal = new JRadioButton("modo Normal(4 barcos)");
        rexpert = new JRadioButton("modo experto(2 barcos)");
        rgenious = new JRadioButton("modo genious(1 barcos)");
        
        grupodifi = new ButtonGroup();
        grupodifi.add(reasy);
        grupodifi.add(rnormal);
        grupodifi.add(rexpert);
        grupodifi.add(rgenious);
        
        rnormal.setSelected(true);
        
        

        contenedor.add(reasy);
        contenedor.add(rnormal);
        contenedor.add(rexpert);
        contenedor.add(rgenious);
        
    }

    public String getDificutadSelec() {
        if (reasy.isSelected()) {
            return "easy";
        } else if (rexpert.isSelected()) {
            return "experto";
        } else if (rgenious.isSelected()) {
            return "genio";
        }
        
        return "normal";
        
    }
    
    public int getCantidadBarcos(){
        String dif = getDificutadSelec();
        switch(dif){
            case "easy": return 5;
            case "experto": return 2;
            case "genio": return 1;
            
            default: return 4;
        }
    }

    
    //parte grafica-------------------------------------------------
    
public JFrame Confi(){
    
    JFrame pantallaP = new JFrame();
    
    pantallaP.setTitle("configuracion");
    JLabel ola = new JLabel();
    pantallaP.setSize(1920, 1080);
    PanelF cont = new PanelF("src/Imagenes/fondobs.jpg");
    
    pantallaP.setLocationRelativeTo(null);
    //cont.setLayout(new GridLayout(10,2,100,10));
   cont.setBorder(BorderFactory.createEmptyBorder(300, 350, 300, 350));

    JButton Dificultad= new JButton("Dificultad");
    JButton mododejuego= new JButton("modo de Juego");
    JButton regresar = new JButton("regresar");
    
    
    cont.setLayout(new GridLayout(0,1,100,10));
    pantallaP.add(cont);
    cont.add(Dificultad);
    cont.add(mododejuego);
    cont.add(regresar);
    
    Dificultad.addActionListener(e->{
        
        dificul().setVisible(true);
        
        pantallaP.dispose();
    });
    mododejuego.addActionListener(e ->{
        mododejue().setVisible(true);
        pantallaP.dispose();
        
    });
    
    regresar.addActionListener(e->{
        ElGui ng = new ElGui();
        ng.menuPrincipal().setVisible(true);
        pantallaP.dispose();
    });
    
    
    
    
    pantallaP.setVisible(true);
    
    
    return pantallaP;
}

public JFrame dificul(){
    JFrame pantaC = new JFrame();
    pantaC.setSize(1920, 1080);
      
    pantaC.setTitle("dificultad");
    pantaC.setLocationRelativeTo(null);
    JPanel c = new JPanel();
    c.setOpaque(false);
    c.setMaximumSize(new Dimension(200, 100));
    
    
    
    PanelF cont = new PanelF("src/Imagenes/fondobs.jpg");
    
    JButton confirmar = new JButton("confirmar");
    JButton regresar = new JButton("regresar");
    
    pantaC.add(cont);
  
    cont.add(regresar);
     cont.add(confirmar);
    crearPanelD(c);
    cont.add(c);
   cont.setBorder(BorderFactory.createEmptyBorder(300, 350, 300, 350));
 cont.setLayout(new GridLayout(1, 1, 10, 0));
   pantaC.setLayout(new GridLayout(0, 1, 10, 0));

   confirmar.addActionListener(e->{
       
       
       
       
   });
    
    regresar.addActionListener(e->{
        Confi().setVisible(true);
        pantaC.dispose();
        
    });
    
    
    
    
    
    
    pantaC.setVisible(true);
    return pantaC;
}




public JFrame mododejue(){
    JFrame pantaC = new JFrame();
    pantaC.setSize(1920, 1080);
    pantaC.setTitle("modo de juego");
    pantaC.setLocationRelativeTo(null);
    PanelF cont = new PanelF("src/Imagenes/fondobs.jpg");
    
    JToggleButton modoarcade = new JToggleButton("modo arcade");
    JToggleButton tuto = new JToggleButton("modo tutorial");
    JButton regresar = new JButton("regresar");
    JButton confirmar = new JButton("confirmar");
    
    pantaC.add(cont);
  
    cont.add(tuto);
    cont.add(modoarcade);
    cont.add(confirmar);
    cont.add(regresar);
    
   pantaC.setLayout(new GridLayout(1, 1, 10, 0));
   cont.setBorder(BorderFactory.createEmptyBorder(300, 350, 300, 350));

    
    regresar.addActionListener(e->{
        Confi().setVisible(true);
        pantaC.dispose();
        
    });
    
    
    
    
    
    
    pantaC.setVisible(true);
    return pantaC;
}

    
      class PanelF extends JPanel {

        private Image imagen;

        public PanelF(String texto) {
            try {
                imagen = ImageIO.read(new File(texto));
            } catch (IOException y) {
                System.err.print("error al cargar imagen " + y.getMessage());
            }

        }

        @Override
        protected void paintComponent(Graphics d) {
            super.paintComponent(d);

            if (imagen != null) {
                d.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
            }

        }
    }
    
    
}
