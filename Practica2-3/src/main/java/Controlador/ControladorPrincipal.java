/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Vista.VistaMensajes;
import Vista.VistaPrincipal;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;
import org.hibernate.SessionFactory;

/**
 * Controlador principal de la aplicación.
 *
 * @author Alexis
 */
public class ControladorPrincipal implements ActionListener
{
    private final SessionFactory sessionFactory;
    private final VistaPrincipal vistaPrincipal;
    private final VistaMensajes vistaMensajes;
    
    /**
     * Asocia los listeners de acción a las opciones del menú principal.
     */
    private void addListener()
    {
        vistaPrincipal.opcionPantallaPrincipal.addActionListener( this );
        vistaPrincipal.opcionInfoInscripciones.addActionListener( this );
        vistaPrincipal.opcionInfoActividades.addActionListener( this );
        vistaPrincipal.opcionInscripciones.addActionListener( this );
        vistaPrincipal.opcionActividades.addActionListener( this );
        vistaPrincipal.opcionMonitores.addActionListener( this );
        vistaPrincipal.opcionSocios.addActionListener( this );
        vistaPrincipal.opcionSalir.addActionListener( this );
    }
    
    /**
     * Constructor del controlador principal, este nos permite inicializar los 
     * parametros de la clase.
     * 
     * @param sessionFactory: Parametro necesario para crear sesiones e 
     * interaccionar con la BD.
     */
    public ControladorPrincipal( SessionFactory sessionFactory)
    {
        this.vistaPrincipal = new VistaPrincipal();
        this.vistaMensajes = new VistaMensajes();
        this.sessionFactory = sessionFactory;
        
        addListener();
        
        vistaPrincipal.setSize( 1024 , 672 );
        vistaPrincipal.setLocationRelativeTo( null );
        vistaPrincipal.setResizable( false );
        vistaPrincipal.setVisible( true );
    }

    /**
     * Muestra el panel indicado y oculta el resto de paneles contenidos
     * en la vista principal.
     *
     * @param vistaPrincipal: Vista principal que contiene los paneles
     * @param jPanel: Panel que se desea mostrar
     */
    public void mostrarPanel( VistaPrincipal vistaPrincipal , JPanel jPanel )
    {
        Component component = null;
        
        for( int i = 0; i < vistaPrincipal.getContentPane().getComponentCount() ;i++)
        {
            component = vistaPrincipal.getContentPane().getComponent(i);
            
            if( component instanceof  JPanel panel && panel != jPanel)
            {
                panel.setVisible( false );
            }
        }
        
        jPanel.setVisible( true );
    }
    
    /**
     * Gestiona las acciones realizadas desde el menú principal
     * de la aplicación.
     *
     * @param e: Accion a controlar.
     */
    @Override
    public void actionPerformed(ActionEvent e)
    {
        switch( e.getActionCommand() )
        {
            case "PantallaPrincipal":
                
                mostrarPanel( vistaPrincipal , vistaPrincipal.vistaInicio );
                vistaPrincipal.setSize( 1024 , 672 );
                vistaPrincipal.setLocationRelativeTo( null );
                
                break;
            case "GestionMonitores":
                
                mostrarPanel( vistaPrincipal , vistaPrincipal.vistaMonitor );
                vistaPrincipal.setSize( 1200 , 500 );
                vistaPrincipal.setLocationRelativeTo( null );
                
                new ControladorMonitor( sessionFactory , vistaPrincipal.vistaMonitor );
                
                break;
            case "GestionSocios":
                
                vistaPrincipal.setSize( 1200 , 500 );
                vistaPrincipal.setLocationRelativeTo( null );
                mostrarPanel( vistaPrincipal , vistaPrincipal.vistaSocio );
                
                new ControladorSocio( sessionFactory , vistaPrincipal.vistaSocio );
                
                break;
            case "GestionActividades":
                
                mostrarPanel( vistaPrincipal , vistaPrincipal.vistaActividad );
                vistaPrincipal.setSize( 1200 , 500 );
                vistaPrincipal.setLocationRelativeTo( null );
                
                new ControladorActividad( sessionFactory , vistaPrincipal.vistaActividad );
                
                break;
            case "GestionUtilidades":
                
                mostrarPanel( vistaPrincipal , vistaPrincipal.vistaUtilidades );
                vistaPrincipal.setSize( 780 , 510 );
                vistaPrincipal.setLocationRelativeTo( null );
                
                new ControladorUtilidades( sessionFactory , vistaPrincipal.vistaUtilidades );
                
                break;
            case "infoActividades":
                    
                new ControladorInfoActividades( sessionFactory );
                
                break;
            case "infoInscripciones":
                    
                new ControladorInfoInscripciones( sessionFactory );
                
                break;
            case "Salir":
                
                int opcion = vistaMensajes.panelOpciones( vistaPrincipal , "¿Deseas salir de la aplicacion?" , null , "info" );
                
                switch( opcion )
                {
                    case 0:
                        
                        vistaPrincipal.dispose();
                        System.exit( 0 );
                        
                        break;
                    case 2 , -1:
                        
                        vistaMensajes.panelMensaje( null , "Has tomado la decision correcta ;)" , null , "info" );
                        
                        break;
                }
                
                break;
            default:
                
                vistaMensajes.panelMensaje( vistaPrincipal , "Dicha accion no esta siendo controlada" , null , "error" );
                
                break;
        }
    }
}
