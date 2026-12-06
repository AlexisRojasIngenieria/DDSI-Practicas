/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Config.HibernateUtil;
import Vista.VistaConexion;
import Vista.VistaMensajes;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.hibernate.SessionFactory;

/**
 * Clase encargada de gestionar la conexión inicial de la aplicación con la base
 * de datos mediante Hibernate.
 * 
 * @author Alexis
 */
public class ControladorConexion implements ActionListener
{
    private final VistaConexion vistaConexion;
    private final VistaMensajes vistaMensajes;
    private String usuario, password;
    
    /**
     * Este nos permite definir el comportamiento de nuestro programa en función
     * de las interacciones que se llevan acabo con la vista Conexion.
     */
    private void addListener()
    {
        vistaConexion.botonEntrar.addActionListener( this );
        vistaConexion.botonSalir.addActionListener( this );
    }
    
    /**
     * Constructor de la clase el cual nos permite inicializar los parametros 
     * de esta.
     */
    public ControladorConexion()
    {
        vistaConexion = new VistaConexion();
        vistaMensajes = new VistaMensajes();
        
        addListener();
        
        vistaConexion.pack();
        vistaConexion.setLocationRelativeTo( null );
        vistaConexion.setResizable( false );
        vistaConexion.setVisible( true );
    }

    /**
     * Metodo encargado de gestionar las distintas interacciones.
     *
     * @param e: Interacción llevada acabo por el usuario.
     */
    @Override
    public void actionPerformed( ActionEvent e )
    {
        switch( e.getActionCommand() )
        {
            case "EntrarAplicacion":
            
                password = new String( vistaConexion.password.getPassword() );
                usuario = "DDSI_073";//vistaConexion.usuario.getText().trim();
                
                try
                {
                    SessionFactory sessionFactory = HibernateUtil.buildSessionFactory( usuario , password );
                    
                    if( sessionFactory == null || sessionFactory.isClosed() )
                    {
                        throw new Exception( "Error al introducir credenciales" );
                    }
                    else
                    {
                       vistaMensajes.panelMensaje( null , "Conexion correcta con Hibernate \nVa a acceder a la aplicacion" , null , "info" );
                       new ControladorPrincipal( sessionFactory );
                       vistaConexion.dispose();
                    }
                }
                catch( Exception ex )
                {
                    HibernateUtil.close();
                    vistaMensajes.panelMensaje( vistaConexion , "No se pudo conectar con la base de datos. \n" + ex.getMessage() , null , "error" );
                }
                
                break;
            case "SalirMenuConexion":
                
                vistaMensajes.panelMensaje( vistaConexion , "Salida correcta de la aplicacion" , null , "info" );
                vistaConexion.dispose();
                System.exit( 0 );
                
                break;
            default:
                
                vistaMensajes.panelMensaje( vistaConexion , "Acción no controlada." , null , "error" );
                
                break;
        }
    }
}
