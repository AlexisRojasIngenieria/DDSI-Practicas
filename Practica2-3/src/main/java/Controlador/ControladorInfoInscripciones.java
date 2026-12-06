
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import DDSI.GestionTablasInfoInscripciones;
import Modelo.Actividad;
import Modelo.Socio;
import Modelo.SocioDAO;
import Vista.VistaInfoInscripciones;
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
public class ControladorInfoInscripciones implements ActionListener
{
    private final VistaInfoInscripciones vistaInfoInscripciones;
    private final SessionFactory sessionFactory;
    private final VistaMensajes vistaMensajes;
    private final SocioDAO socioDAO;
    
    /**
     * Este metodo nos permite controlar las acciones que se llevarán acabo 
     * tras interaccionar con alguno de los elementos de la vista de actividad.
     */
    private void addListener()
    {
        vistaInfoInscripciones.botonBuscar.addActionListener( this );
    }
    
    private void dibujaRellenaTablaActividades( List<Actividad> listaActividades )
    {
        Session session = null;
        Transaction transaction = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            List<Actividad> actividades;
            
            actividades = listaActividades;
            GestionTablasInfoInscripciones.vaciarTablaActividades();
            GestionTablasInfoInscripciones.rellenarTablaActividades( actividades );
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( null , "Se ha producido un error al rellenar la tabla de Inscripciones:\n" + e.getMessage() , null , "error" );
            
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
     * Este metodo representa el constructor de la clase el cual nos permite 
     * inicializar todos los elementos que la forman.
     * 
     * @param sessionFactory: Parametro necesario para crear sesiones e 
     * interaccionar con la BD.
     */
    public ControladorInfoInscripciones( SessionFactory sessionFactory )
    {
        vistaInfoInscripciones = new VistaInfoInscripciones();
        this.sessionFactory = sessionFactory;
        vistaMensajes = new VistaMensajes();
        socioDAO = new SocioDAO();
        
        GestionTablasInfoInscripciones.inicializarTablaActividades( vistaInfoInscripciones );
        GestionTablasInfoInscripciones.dibujarTablaActividades( vistaInfoInscripciones );
        
        addListener();
        
        vistaInfoInscripciones.setVisible( true );
    }
    
    public void mostrarInfoSocio()
    {
        Transaction transaction = null;
        Session session = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            if( !vistaInfoInscripciones.insertaNumSocio.getText().equals( "" ) )
            {
                Socio socio = socioDAO.socioNumSocio( session , vistaInfoInscripciones.insertaNumSocio.getText() );
                
                if( socio != null )
                {
                    List<Actividad> actividades = new ArrayList<>( socio.getActividades() );
                    double porcentaje = 0 , cuotaCategoria = 0 ;
                    int costeTotal = 0;
                    
                    switch( socio.getCategoria() )
                    {
                        case 'B':
                            
                            porcentaje = 0.1;
                            
                            break;
                        case 'C':
                            
                            porcentaje = 0.2;
                            
                            break;
                        case 'D':
                            
                            porcentaje = 0.3;
                            
                            break;
                        case 'E':
                            
                            porcentaje = 0.4;
                            
                            break;
                    }
                    
                    if( !actividades.isEmpty() )
                    {
                        for( int i = 0 ; i < actividades.size() ; i++ )
                        {
                            costeTotal = costeTotal + actividades.get(i).getPrecioBaseMes();
                        }
                        
                        cuotaCategoria = costeTotal - ( costeTotal * porcentaje );
                        
                        dibujaRellenaTablaActividades( actividades );
                        
                        vistaInfoInscripciones.mostrarInfoInscripciones( socio , costeTotal , cuotaCategoria );
                    }
                }
                else
                {
                    throw new Exception( "Dicho numero de socio no se corresponde con ningún socio de nuestra base de datos." );
                }
            }
            else
            {
                throw new Exception( "No se ha introducido el código de ningún socio." );
            }
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( vistaInfoInscripciones , "Se ha producido un error al mostrar la información del socio:\n" + e.getMessage() , null , "error" );
            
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
                
                mostrarInfoSocio();
                
                break;
            default:
                
                vistaMensajes.panelMensaje( vistaInfoInscripciones , "Dicha accion no esta considerada en nuestro programa" , null , "error" );
                
                break;
        }
    }
}
