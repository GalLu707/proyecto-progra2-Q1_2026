/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_progra2_battleship;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.JOptionPane;

public class ElGui extends JFrame {

    public Player oponente;

    ////////////////////////////////////////////////////////////////////////////////////
 
    public Player getOponente() {
        return oponente;
    }

    public void setOponente(Player oponente) {
        this.oponente = oponente;
    }

    public void VentanaRegistro() {
        // menu de inicio ocupa el boton de log in, crear player, y el de salir
        GestionU uu = GestionU.getInstance();
        setTitle("BattleShip");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1920, 1080);
        setLocationRelativeTo(null);

        PanelF cont = new PanelF("src/Imagenes/fondobs.jpg");
        cont.setLayout(new GridLayout(1, 1, 1, 0));

        PanelF tituloxd = new PanelF("src/Imagenes/titulo.png");

        add(cont);

        JPanel PanelBtn = new JPanel(new GridLayout(3, 1, 0, 20));
        PanelBtn.setBorder(BorderFactory.createEmptyBorder(300, 350, 300, 350));
        PanelBtn.setOpaque(false);

        JButton bt1 = new JButton("LogIn");
        JButton bt2 = new JButton("CrearPlayer");
        JButton bt3 = new JButton("Salir");

        cont.add(PanelBtn);

        PanelBtn.add(bt1);
        PanelBtn.add(bt2);
        PanelBtn.add(bt3);

        bt1.addActionListener(e -> {

            if (uu.getListaU().isEmpty()) {
                JOptionPane.showMessageDialog(this, "no hay usuarios, cree un usuario primero");
                return;
            } else {
                ingresarotravez().setVisible(true);
                this.dispose();
            }

        });
        bt2.addActionListener(e -> {
            this.dispose();

            
            Login().setVisible(true);
        });

        bt3.addActionListener(e -> {
            int confirmacion = JOptionPane.showConfirmDialog(
                    null, "estas seguro", "cerrar Juego", JOptionPane.YES_NO_OPTION
            );
            if (confirmacion == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    static class PanelF extends JPanel {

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

    ///////////////////////////////////////////////////////////////////////////////////////

    public JFrame Login() {
        JFrame panel = new JFrame();
        PanelF cont = new PanelF("src/Imagenes/fondobs.jpg");

        panel.setTitle("Registro");

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        panel.setSize(1920, 1080);
        setLocationRelativeTo(null);
        panel.add(cont);

        cont.setLayout(new GridLayout(0, 2, 10, 0));
        cont.setBorder(BorderFactory.createEmptyBorder(300, 350, 300, 350));

        JTextField usuariotxt = new JTextField();
        JPasswordField contra = new JPasswordField();
        JButton btnEntrar = new JButton("Iniciar Sesion");
        JButton atrasataas = new JButton("regresar");

        btnEntrar.setFont(new Font("Comic Sans MS", Font.BOLD, 0x14));
        atrasataas.setFont(new Font("Comic Sans MS", Font.BOLD, 0x14));

        JLabel Usu = new JLabel("Usuarioo");
        JLabel contras = new JLabel("contraseña");
        Usu.setFont(new Font("Comic Sans MS", Font.BOLD, 0x14));
        contras.setFont(new Font("Comic Sans MS", Font.BOLD, 0x14));
        contras.setForeground(Color.WHITE);
        Usu.setForeground(Color.WHITE);
        cont.add(Usu);
        cont.add(usuariotxt);
        cont.add(contras);
        cont.add(contra);

        cont.add(atrasataas);
        cont.add(btnEntrar);

        btnEntrar.addActionListener(e -> {
            String nombre = usuariotxt.getText();
            String contrase = new String(contra.getPassword());

            GestionU sistemita = GestionU.getInstance();

            try {

                if (nombre.isEmpty() || contrase.isEmpty()) { // verifica que no esten vacio
                    throw new Exception("no dejes campos vacios porfis");

                } 
                if (!sistemita.esPasswordSegura(contrase)) { //verifica la contra

                    throw new Exception("la contraseña no es segura, añada un caracter especial y minimo 3 letras y una mayuscula");
              
                }
                
                if (sistemita.existeUsuario(nombre)) {
                            JOptionPane.showMessageDialog(this, "este usuario ya existe :c\n volviendo a la pantalla inicial");
                            panel.dispose();
                            VentanaRegistro();

                        }
                else {
        
                    usuariotxt.setText("");
                    contra.setText("");
                    JOptionPane.showMessageDialog(this, "usuario registrado con exito");
                    Player nuevog = new Player(nombre, contrase, 0);
                    sistemita.registrarU(nuevog);
                    menuPrincipal();
                    panel.setVisible(false);

                }


           
                    
               

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this, ex.getMessage());
            }

        });
        atrasataas.addActionListener(e -> {
            new ElGui().VentanaRegistro();
            panel.dispose();
        });

        panel.setResizable(true);
        panel.setVisible(true);

        return panel;
    }

    public JFrame menuPrincipal() {
        GestionU u = new GestionU();
        JFrame pantallaP = new JFrame();
        Battleshiplogic bg = new Battleshiplogic();
        Congifuracion cf = new Congifuracion();
        battleshipEstetica estetica = new battleshipEstetica();

        pantallaP.setTitle("Menú principal");
        JLabel ola = new JLabel();
        pantallaP.setSize(1920, 1080);
        PanelF cont = new PanelF("src/Imagenes/fondobs.jpg");
        ola.add(cont);
        cont.setLayout(new GridLayout(0, 1, 100, 10));

        cont.setBorder(BorderFactory.createEmptyBorder(300, 350, 300, 350));
        //botones 
        JButton JugarB = new JButton("Jugar BattleShip");
        JButton confi = new JButton("Configuracion");
        JButton reportes = new JButton("Reportes");
        JButton MiPerfil = new JButton("Mi perfil");
        JButton Salir = new JButton("Salir");

        JugarB.addActionListener(e -> {

            GestionU a= GestionU.getInstance();
            String user2 = JOptionPane.showInputDialog(null, "ingrese su oponente", "oponente", JOptionPane.QUESTION_MESSAGE);
            Player opencontrado = null;
            
            if (user2 != null) {
                
                for (Player p : a.getListaU()) {
                    if (p.getUsuario().equals(user2)) {
                        opencontrado = p;
                        opencontrado= oponente;
                        break;
                        
                    }
                  }
                
                
                   estetica.mostrarT().setVisible(true);
                pantallaP.dispose();

                
                    
                }
                 if (opencontrado != null) {

                if (opencontrado == a.getUserLogged()) {
                    JOptionPane.showMessageDialog(null, "no puedes jugar contra ti mismo");
                    return;
                }

             
            } else {

                JOptionPane.showMessageDialog(null, "Usuario no existe");

            }
                
                
            
           

        });

        confi.addActionListener(e -> {
            pantallaP.dispose();
            cf.Confi().setLocationRelativeTo(null);

        });
        Salir.addActionListener(e -> {
            VentanaRegistro();
            pantallaP.dispose();
        });

        pantallaP.add(cont);

        cont.add(JugarB);
        cont.add(confi);
        cont.add(reportes);
        cont.add(MiPerfil);
        cont.add(Salir);
        pantallaP.setVisible(true);
        return pantallaP;
    }

    public JFrame ingresarotravez() {
        JFrame panel = new JFrame();
        PanelF cont = new PanelF("src/Imagenes/fondobs.jpg");

        panel.setTitle("Log In");

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        panel.setSize(1920, 1080);
        setLocationRelativeTo(null);
        panel.add(cont);

        cont.setLayout(new GridLayout(0, 2, 10, 0));
        cont.setBorder(BorderFactory.createEmptyBorder(300, 350, 300, 350));

        JTextField usuariotxt = new JTextField();
        JPasswordField contra = new JPasswordField();
        JButton btnEntrar = new JButton("Iniciar Sesion");
        JButton atrasataas = new JButton("regresar");

        btnEntrar.setFont(new Font("Comic Sans MS", Font.BOLD, 0x14));
        atrasataas.setFont(new Font("Comic Sans MS", Font.BOLD, 0x14));

        JLabel Usu = new JLabel("Usuarioo");
        JLabel contras = new JLabel("contraseña");
        Usu.setFont(new Font("Comic Sans MS", Font.BOLD, 0x14));
        contras.setFont(new Font("Comic Sans MS", Font.BOLD, 0x14));
        contras.setForeground(Color.WHITE);
        Usu.setForeground(Color.WHITE);
        cont.add(Usu);
        cont.add(usuariotxt);
        cont.add(contras);
        cont.add(contra);

        cont.add(atrasataas);
        cont.add(btnEntrar);

        btnEntrar.addActionListener(e -> {
            String nombre = usuariotxt.getText();
            String contrase = new String(contra.getPassword());
            GestionU sistemita = GestionU.getInstance();
            Player Jugo = null;
            

            try {
                

                if (nombre.isEmpty() || contrase.isEmpty()) { // verifica que no esten vacio
                    throw new Exception("no dejes campos vacios porfis");

                }
                
                
                for(Player p : sistemita.getListaU()){
                    if(p.getUsuario().equals(nombre) && p.getContraseña().equals(contrase)){
                        Jugo=p;
                        
                        sistemita.setUserLogged(p);
                        break;
                    }
                }
                 
                
           if(Jugo != null){
               sistemita.setUserLogged(Jugo);
               JOptionPane.showMessageDialog(null, "Bienvenido de vuelta " + nombre);
               menuPrincipal();
               panel.dispose();
           }else{
               
               if (sistemita.existeUsuario(nombre)) {
                            JOptionPane.showMessageDialog(this, "el usuario existe, contraseña incorrecta");
                         

                        }
              
              
           }
                    
               

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(null, "esta mal en algo");
            }

        });
        atrasataas.addActionListener(e -> {
            new ElGui().VentanaRegistro();
            panel.dispose();
        });

        panel.setResizable(true);
        panel.setVisible(true);

        return panel;
    }

    
    
    
    
    
    
    
    
    
    
    
}

