/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package DDSI;

import Controlador.ControladorConexion;
import javax.swing.UIManager;
import javax.swing.plaf.nimbus.NimbusLookAndFeel;

/**
 *
 * @author Alexis
 */
public class Practica2
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)
    {
        new ControladorConexion();
        
        try
        {
            UIManager.setLookAndFeel( new NimbusLookAndFeel() );
        }
        catch(Exception ex)
        {
            System.err.println( "Mensaje de error" );
        }
    }
    
}
