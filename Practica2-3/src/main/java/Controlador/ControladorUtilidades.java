/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Actividad;
import Modelo.SocioDAO;
import Modelo.ActividadDAO;
import Modelo.Socio;
import Vista.VistaMensajes;
import Vista.VistaUtilidades;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.DefaultListModel;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

/**
 * Controlador encargado de la gestión de utilidades relacionadas con las actividades y socios.
 * 
 * @author Alexis
 */
public class ControladorUtilidades implements ActionListener
{
    private final DefaultListModel<String> modeloNoInscritas;
    private final DefaultListModel<String> modeloInscritas;
    private final VistaUtilidades vistaUtilidades;
    private final SessionFactory sessionFactory;
    private final VistaMensajes vistaMensajes;
    private final ActividadDAO actividadDAO;
    private final SocioDAO socioDAO;
    
    /**
     * Añade los listeners a los botones de la vista de utilidades.
     */
    private void addListener()
    {
        vistaUtilidades.insertaSocios.addActionListener( this );
        vistaUtilidades.altaSocio.addActionListener( this );
        vistaUtilidades.bajaSocio.addActionListener( this );
    }
    
    /**
     * Constructor del controlador de utilidades, este nos permitirá inicializar
     * los atributos de la clase.
     *
     * @param sessionFactory: Parametro necesario para crear sesiones e 
     * interaccionar con la BD.
     * 
     * @param vistaUtilidades: Vista de utilidades a controlar
     */
    public ControladorUtilidades( SessionFactory sessionFactory , VistaUtilidades vistaUtilidades )
    {
        modeloNoInscritas = new DefaultListModel<>();
        modeloInscritas = new DefaultListModel<>();
        this.vistaUtilidades = vistaUtilidades;
        this.sessionFactory = sessionFactory;
        vistaMensajes = new VistaMensajes();
        actividadDAO = new ActividadDAO();
        socioDAO = new SocioDAO();
        
        vistaUtilidades.actividadesNoInscritas.setModel( modeloNoInscritas );
        vistaUtilidades.actividadesInscritas.setModel( modeloInscritas );
        vistaUtilidades.insertaSocios.setSelectedIndex( 0 );
        
        addListener();
        
        Transaction transaction = null;
        Session session = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            vistaUtilidades.inicializaSocios( socioDAO.listaSocios( session ) );
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( vistaUtilidades , "Se ha producido un error al listar los socios de la base de datos:\n" + e.getMessage() , null , "error" );
            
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
     * Da de alta un socio en la actividad seleccionada. Valida que se haya 
     * seleccionado una actividad y un socio, y solicita confirmación al usuario
     * antes de realizar la operación.
     */
    public void altaSocio()
    {
        Transaction transaction = null;
        Session session = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            if( vistaUtilidades.actividadesNoInscritas.getSelectedIndex() != -1 )
            {
                Actividad actividad = actividadDAO.actividadID( session , vistaUtilidades.actividadesNoInscritas.getSelectedValue().split( " - " )[0] );
                Socio socio = socioDAO.socioNumSocio( session , vistaUtilidades.insertaSocios.getSelectedItem().toString().split( " - " )[0] );
                
                int respuesta = vistaMensajes.panelOpciones( vistaUtilidades , "¿Estas seguro que deseas dar de alta al socio " + socio.getNombre() + " de la actividad " + actividad.getNombre() + " ?" , null , "info" );
                    
                if( respuesta == 0 )
                {
                    actividad.altaSocio( socio );
                    
                    vistaMensajes.panelMensaje( vistaUtilidades , "La operación se ha realizado exitosamente." , null , "info" );
                }
            }
            else
            {
                throw new Exception( "Debes de seleccionar una actividad a la que no se encuentre inscrito el socio para darlo de alta" );
            }
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( vistaUtilidades , "Se ha producido un error al dar de alta a un socio de una actividad:\n" + e.getMessage() , null , "error" );
            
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
     * Da de baja un socio de la actividad seleccionada. Valida que se haya 
     * seleccionado una actividad y un socio, y solicita confirmación al usuario
     * antes de realizar la operación.
     */
    public void bajaSocio()
    {
        Transaction transaction = null;
        Session session = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            if( vistaUtilidades.actividadesInscritas.getSelectedIndex() != -1 )
            {
                Actividad actividad = actividadDAO.actividadID( session , vistaUtilidades.actividadesInscritas.getSelectedValue().split( " - " )[0] );
                Socio socio = socioDAO.socioNumSocio( session , vistaUtilidades.insertaSocios.getSelectedItem().toString().split( " - " )[0] );
                
                int respuesta = vistaMensajes.panelOpciones( vistaUtilidades , "¿Estas seguro que deseas dar de baja al socio " + socio.getNombre() + " de la actividad " + actividad.getNombre() + " ?" , null , "info" );
                    
                if( respuesta == 0 )
                {
                    actividad.bajaSocio( socio );
                    
                    vistaMensajes.panelMensaje( vistaUtilidades , "La operación se ha realizado exitosamente." , null , "info" );
                }
            }
            else
            {
                throw new Exception( "Debes de seleccionar una actividad a la que se encuentre inscrito el socio para darlo de baja" );
            }
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( vistaUtilidades , "Se ha producido un error al dar de baja al socio " + vistaUtilidades.insertaSocios.getSelectedItem().toString().split( " - " )[1] + " de la actividad " + vistaUtilidades.actividadesNoInscritas.getSelectedValue().split( " - " )[1] + " :\n" + e.getMessage() , null , "error" );
            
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
     * Muestra las actividades en las que el socio seleccionado está inscrito y 
     * aquellas en las que no lo está.
     */
    public void mostrarActividadesSocio()
    {
        Transaction transaction = null;
        Session session = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            vistaUtilidades.actividadesNoInscritas.setBackground( Color.WHITE );
            vistaUtilidades.actividadesInscritas.setBackground( Color.WHITE );
            modeloNoInscritas.clear();
            modeloInscritas.clear();
            
            String numSocio = vistaUtilidades.insertaSocios.getSelectedItem().toString().split( " - " )[0];
            
            List<Actividad> actividades1 = socioDAO.socioActividades( session , numSocio );
            
            for( int i = 0 ; i < actividades1.size() ; i++ )
            {
                modeloInscritas.addElement( actividades1.get( i ).getIdActividad() + " - " + actividades1.get( i ).getNombre() );
            }
            
            List<Actividad> actividades2 = actividadDAO.listaActividades( session );
            
            for( int i = 0 ; i < actividades2.size() ; i++ )
            {
                if( !actividades1.contains( actividades2.get( i ) ) )
                {
                    modeloNoInscritas.addElement( actividades2.get( i ).getIdActividad() + " - " + actividades2.get( i ).getNombre() );
                }
            }
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( vistaUtilidades , "Se ha producido un error al listar los socios de la base de datos:\n" + e.getMessage() , null , "error" );
            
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
     * Limpia los paneles de actividades, dejando los fondos grises y borrando 
     * las listas.
     */
    public void limpiaPaneles()
    {
        vistaUtilidades.actividadesNoInscritas.setBackground( Color.GRAY );
        vistaUtilidades.actividadesInscritas.setBackground( Color.GRAY );
        modeloNoInscritas.clear();
        modeloInscritas.clear();
    }
    
    /**
     * Gestiona los eventos de acción generados desde la vista.
     *
     * @param e Evento a gestionar.
     */
    @Override
    public void actionPerformed(ActionEvent e)
    {
        switch( e.getActionCommand() )
        {
            case "seleccionaSocio":
                
                if( vistaUtilidades.insertaSocios.getSelectedIndex() != 0 )
                {
                    mostrarActividadesSocio();
                }
                else
                {
                    limpiaPaneles();
                }
                
                break;
            case "altaSocio":
                
                altaSocio();
                mostrarActividadesSocio();
                
                break;
            case "bajaSocio":
                
                bajaSocio();
                mostrarActividadesSocio();
                
                break;
            case "cerrar":
                
                vistaUtilidades.setVisible( false );
                
                break;
            default:
                
                vistaMensajes.panelMensaje( vistaUtilidades , "Dicha accion no esta siendo controlada." , null , "error" );
                
                break;
        }
    }
}
