
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.Actividad;
import Modelo.Monitor;
import Modelo.MonitorDAO;
import Vista.VistaInfoActividades;
import Vista.VistaMensajes;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

/**
 * Esta clase nos permite controlar todas las acciones relacionadas con el panel
 * de Actividades.
 * 
 * @author Alexis
 */
public class ControladorInfoActividades implements ActionListener
{
    private final VistaInfoActividades vistaInfoActividades;
    private final SessionFactory sessionFactory;
    private final VistaMensajes vistaMensajes;
    private final MonitorDAO monitorDAO;
    
    /**
     * Este metodo nos permite controlar las acciones que se llevarán acabo 
     * tras interaccionar con alguno de los elementos de la vista de actividad.
     */
    private void addListener()
    {
        vistaInfoActividades.botonBuscar.addActionListener( this );
    }
    
    /**
     * Este metodo representa el constructor de la clase el cual nos permite 
     * inicializar todos los elementos que la forman.
     * 
     * @param sessionFactory: Parametro necesario para crear sesiones e 
     * interaccionar con la BD.
     */
    public ControladorInfoActividades( SessionFactory sessionFactory )
    {
        vistaInfoActividades = new VistaInfoActividades();
        this.sessionFactory = sessionFactory;
        vistaMensajes = new VistaMensajes();
        monitorDAO = new MonitorDAO();
        
        addListener();
        
        vistaInfoActividades.setVisible( true );
    }
    
    public void mostrarInfoMonitor()
    {
        Transaction transaction = null;
        Session session = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            if( !vistaInfoActividades.insertaDni.getText().equals( "" ) )
            {
                List<Monitor> monitor = monitorDAO.monitorDNI( session , vistaInfoActividades.insertaDni.getText() );
                List<Actividad> actividades = new ArrayList<>( monitor.getFirst().getActividades() );
                
                int numActividades = actividades.size(), numSocios = 0;
                
                for( int i = 0; i < actividades.size(); i++ )
                {
                    numSocios = actividades.get(i).getSocios().size() + numSocios;
                }
                
                if( !monitor.isEmpty() )
                {
                    vistaInfoActividades.mostrarInfoActividades( monitor.getFirst() , numActividades , numSocios );
                }
                else
                {
                    throw new Exception( "No existe ningún monitor con dicho DNI." );
                }
            }
            else
            {
                throw new Exception( "No has introducido ningún DNI." );
            }
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( vistaInfoActividades , "Se ha producido un error al mostrar la información del monitor:\n" + e.getMessage() , null , "error" );
            
            if( transaction != null && transaction.isActive() )
            {
                transaction.rollback();
            }
        }
        finally
        {
            if( session != null && session.isOpen() )
            {
                session.close();
            }
        }
    }
    
    /**
     * Este metodo nos permite definir como se comportará nuestro programa en 
     * función de las acciones que se llevén acabo.
     * 
     * @param e: Accion a controlar. 
     */
    @Override
    public void actionPerformed( ActionEvent e )
    {
        switch( e.getActionCommand() )
        {
            case "buscar":
                
                mostrarInfoMonitor();
                
                break;
            default:
                
                vistaMensajes.panelMensaje( vistaInfoActividades , "Dicha accion no esta considerada en nuestro programa" , null , "error" );
                
                break;
        }
    }
}
