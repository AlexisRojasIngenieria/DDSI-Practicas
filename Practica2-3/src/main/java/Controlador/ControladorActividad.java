
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import DDSI.GestionTablasActividades;
import Modelo.Actividad;
import Modelo.ActividadDAO;
import Modelo.Monitor;
import Modelo.MonitorDAO;
import Modelo.SocioDAO;
import Vista.VistaActividad;
import Vista.VistaCRUDActividades;
import Vista.VistaEstadisticas;
import Vista.VistaMensajes;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.procedure.ProcedureCall;

/**
 * Esta clase nos permite controlar todas las acciones relacionadas con el panel
 * de Actividades.
 * 
 * @author Alexis
 */
public class ControladorActividad implements ActionListener
{
    private final VistaCRUDActividades vistaCRUDActividades;
    private final VistaEstadisticas vistaEstadisticas;
    private final SessionFactory sessionFactory;
    private final VistaActividad vistaActividad;
    private final VistaMensajes vistaMensajes;
    private final ActividadDAO actividadDAO;
    private final MonitorDAO monitorDAO;
    private final SocioDAO socioDAO;
    
    /**
     * Este metodo nos permite eliminar todos los actionListeners anteriores 
     * del componente pasado por parametro.
     * 
     * @param componente: Componente cuyos action listeners queremos eliminar.
     */
    private static void eliminarActionListeners( Component componente )
    {
        if(componente instanceof JButton btn)
        {
            for( ActionListener al : btn.getActionListeners() )
            {
                btn.removeActionListener(al);
            }
        }
        if( componente instanceof JComboBox<?> combo )
        {
            for( ActionListener al : combo.getActionListeners() )
            {
                combo.removeActionListener(al);
            }
        }
    }
    
    /**
     * Este metodo nos permite controlar las acciones que se llevarán acabo 
     * tras interaccionar con alguno de los elementos de la vista de actividad.
     */
    private void addListener()
    {
        eliminarActionListeners( vistaActividad.estadisticasActividad );
        eliminarActionListeners( vistaActividad.actualizaActividad );
        eliminarActionListeners( vistaActividad.eliminarFiltro );
        eliminarActionListeners( vistaActividad.altaActividad );
        eliminarActionListeners( vistaActividad.bajaActividad );
        eliminarActionListeners( vistaActividad.campoFiltro );
        eliminarActionListeners( vistaActividad.filtro );
        
        vistaActividad.estadisticasActividad.addActionListener( this );
        vistaActividad.actualizaActividad.addActionListener( this );
        vistaActividad.eliminarFiltro.addActionListener( this );
        vistaActividad.altaActividad.addActionListener( this );
        vistaActividad.bajaActividad.addActionListener( this );
        vistaActividad.campoFiltro.addActionListener( this );
        vistaActividad.filtro.addActionListener( this );
    }
    
    
    /**
     * Este metodo nos permite controlar las acciones que se llevarán acabo 
     * tras interaccionar con alguno de los elementos de la vista de las 
     * operaciones CRUD de la actividad.
     */
    private void addListenerCRUD()
    {
        eliminarActionListeners( vistaCRUDActividades.botonInsertarActualizar );
        eliminarActionListeners( vistaCRUDActividades.botonCancelar );
        
        vistaCRUDActividades.botonInsertarActualizar.addActionListener( this );
        vistaCRUDActividades.botonCancelar.addActionListener( this );
    }
    
    /**
     * Este metodo nos permite controlar las acciones que se llevarán acabo 
     * tras interaccionar con alguno de los elementos de la vista de las 
     * estadísticas.
     */
    private void addListenerEstadistica()
    {
        eliminarActionListeners( vistaEstadisticas.aceptar );
        
        vistaEstadisticas.aceptar.addActionListener( this );
    }
    
    /**
     * Este metodo nos permite rellenar la tabla de la vista Actividad con todas
     * las actividades existentes en nuestra base de datos.
     * 
     * @param listaActividades lista con las actividades existentes de la BD.
     */
    private void dibujaRellenaTablaActividades( List<Actividad> listaActividades )
    {
        GestionTablasActividades.dibujarTablaActividades( vistaActividad );
        Session session = null;
        Transaction transaction = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            List<Actividad> actividades;
            
            if( listaActividades == null )
            {
                actividades = actividadDAO.listaActividades( session );
            }
            else
            {
                actividades = listaActividades;
            }
                    
            GestionTablasActividades.vaciarTablaActividades();
            GestionTablasActividades.rellenarTablaActividades( actividades );
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( null , "Se ha producido un error al rellenar la tabla de actividades:\n" + e.getMessage() , null , "error" );
            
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
     * 
     * @param vistaActividad: Parametro necesario para poder acceder a los 
     * elementos presentes en la vista Actividad.
     */
    public ControladorActividad( SessionFactory sessionFactory , VistaActividad vistaActividad )
    {
        vistaEstadisticas = new VistaEstadisticas();
        vistaCRUDActividades = new VistaCRUDActividades();
        this.vistaActividad = vistaActividad;
        this.sessionFactory = sessionFactory;
        vistaMensajes = new VistaMensajes();
        actividadDAO = new ActividadDAO();
        monitorDAO = new MonitorDAO();
        socioDAO = new SocioDAO();
        
        addListenerEstadistica();
        addListenerCRUD();
        addListener();
        
        GestionTablasActividades.inicializarTablaActividad( vistaActividad );
        vistaActividad.campoFiltro.setSelectedIndex( 0 );
        dibujaRellenaTablaActividades( null );
        
        Transaction transaction = null;
        Session session = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            vistaCRUDActividades.inicializaMonitores( monitorDAO.listaMonitores( session ) );
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( vistaActividad , "Se ha producido un error al listar los monitores de la base de datos:\n" + e.getMessage() , null , "error" );
            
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
     * Este metodo nos permite dar de alta a una nueva actividad dentro de 
     * nuestra BD.
     */
    public void altaActividad()
    {
        Session session = null;
        Transaction transaction = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            if( !vistaCRUDActividades.insertaNombre.getText().equals("") && vistaCRUDActividades.insertaDia.getSelectedIndex() != 0 && vistaCRUDActividades.insertaHora.getSelectedIndex() != 0 && !vistaCRUDActividades.insertaPrecioBase.getText().equals("") )
            {
                if( Integer.parseInt( vistaCRUDActividades.insertaPrecioBase.getText() ) > 0 )
                {
                    List<Actividad> listaActividades = actividadDAO.actividadNombre( session , vistaCRUDActividades.insertaNombre.getText() );
                    Actividad actividad = actividadDAO.actividadID( session , vistaCRUDActividades.insertaId.getText() );
                    
                    if( actividad == null && listaActividades.isEmpty() )
                    {
                        actividad = new Actividad( vistaCRUDActividades.insertaId.getText() , vistaCRUDActividades.insertaNombre.getText() , vistaCRUDActividades.insertaDia.getSelectedItem().toString() , Integer.parseInt( vistaCRUDActividades.insertaHora.getSelectedItem().toString() ) , vistaCRUDActividades.insertaDescripcion.getText() , Integer.parseInt( vistaCRUDActividades.insertaPrecioBase.getText() ) );
                        
                        if( vistaCRUDActividades.insertaMonitorResponsable.getSelectedIndex() != 0 )
                        {
                            List<Monitor> monitores = monitorDAO.monitorNombre( session , vistaCRUDActividades.insertaMonitorResponsable.getSelectedItem().toString() );
                            
                            if( actividadDAO.compruebaMonitor( session , monitores.getFirst() , actividad.getIdActividad() , actividad.getDia() , actividad.getHora() ) )
                            {
                                actividad.setMonitorResponsable( monitores.getFirst() );
                            }
                            else
                            {
                                throw new Exception( "Ya existe una actividad con dicho monitor a la misma hora y dia." );
                            }
                        }
                        
                        int respuesta = vistaMensajes.panelOpciones( vistaCRUDActividades , "¿Estas seguro que deseas insertar a dicha actividad?" , null , "info" );
                        
                        if( respuesta == 0 )
                        {
                            actividadDAO.insertaActividad( session , actividad );
                            
                            vistaMensajes.panelMensaje( vistaCRUDActividades , "Se ha insertado correctamente la nueva actividad." , null , "info" );
                            vistaCRUDActividades.dispose();
                        }
                    }
                    else
                    {
                        throw new Exception( "Ya existe una actividad con dicho nombre o id." );
                    }
                }
                else
                {
                    throw new Exception( "El precio base de la actividad debe de ser mayor que 0." );
                }
            }
            else
            {
                throw new Exception( "Debes de introducir el nombre, el dia, la hora y el precio base de la actividad." );
            }
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( vistaCRUDActividades , "Se ha producido un error al insertar la nueva actividad en la base de datos:\n" + e.getMessage() , null , "error" );
            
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
     * Este metodo nos permite dar de baja la actividad seleccionada en la 
     * tabla de actividades del panel de actividades. En caso de no estar 
     * seleccionada ninguna actividad se mostrará una alerta.
     */
    public void bajaActividad()
    {
        Session session = null;
        Transaction transaction = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            int fila = vistaActividad.tablaActividades.getSelectedRow();
            
            if( fila != -1 )
            {
                String nombre = ( String ) vistaActividad.tablaActividades.getValueAt( fila , 1 );
                String idActividad = ( String ) vistaActividad.tablaActividades.getValueAt( fila , 0 );
                    
                int opcion = vistaMensajes.panelOpciones( vistaActividad , "¿Estas seguro que deseas eliminar la actividad " + nombre + " con id " + idActividad + "?" , null , "warning" );
                
                switch( opcion )
                {
                    case 0:
                            
                        actividadDAO.eliminaActividad( session , idActividad );
                    
                        dibujaRellenaTablaActividades( null );
                        vistaMensajes.panelMensaje( vistaActividad , "La Actividad con nombre " + nombre + " e id " + idActividad + " ha sido eliminada de la base de datos." , null , "info" );
                    
                    break;
                        case 2, -1:
                            
                            vistaMensajes.panelMensaje( vistaActividad , "No se ha realizado ninguna modificación en nuestra base de datos." , null , "info" );
                            
                            break;
                    }
            }
            else
            {
                throw new Exception( "No se ha especificado ninguna columna de la tabla actividad." );
            }
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( vistaActividad , "Se ha producido un error al dar de baja a un monitor de la base de datos:\n" + e.getMessage() , null , "error" );
            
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
     * Este metodo nos permite actualizar la actividad seleccionada en la tabla 
     * de actividades del panel de actividades. No se podrá repetir el nombre
     * si esto ocurre se mostrará una alerta, tampoco podrá haber dos 
     * actividades con el mismo monitor el mismo dia y a la misma hora.
     */
    public void actualizaActividad()
    {
        Session session = null;
        Transaction transaction = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            if( !vistaCRUDActividades.insertaNombre.getText().equals("") && vistaCRUDActividades.insertaDia.getSelectedIndex() != 0 && vistaCRUDActividades.insertaHora.getSelectedIndex() != 0 && !vistaCRUDActividades.insertaPrecioBase.getText().equals("") )
            {
                if( Integer.parseInt( vistaCRUDActividades.insertaPrecioBase.getText() ) > 0 )
                {
                    List<Actividad> listaActividades = actividadDAO.actividadNombre( session , vistaCRUDActividades.insertaNombre.getText() );
                    Actividad actividad = actividadDAO.actividadID( session, vistaCRUDActividades.insertaId.getText() );
                    
                    if( listaActividades.isEmpty() || listaActividades.getFirst().getIdActividad().equals( actividad.getIdActividad() ) )
                    {
                        if( vistaCRUDActividades.insertaMonitorResponsable.getSelectedIndex() != 0 )
                        {
                            List<Monitor> monitores = monitorDAO.monitorNombre( session , vistaCRUDActividades.insertaMonitorResponsable.getSelectedItem().toString() );
                            
                            if( actividadDAO.compruebaMonitor( session , monitores.getFirst() , vistaCRUDActividades.insertaId.getText() , vistaCRUDActividades.insertaDia.getSelectedItem().toString() , (Integer) vistaCRUDActividades.insertaHora.getSelectedItem() ) )
                            {
                                actividad.setMonitorResponsable( monitores.getFirst() );
                            }
                            else
                            {
                                throw new Exception( "Ya existe una actividad con dicho monitor a la misma hora y dia." );
                            }
                        }
                        
                        actividad.setHora( Integer.parseInt( vistaCRUDActividades.insertaHora.getSelectedItem().toString() ) );
                        actividad.setPrecioBaseMes( Integer.parseInt( vistaCRUDActividades.insertaPrecioBase.getText() ) );
                        actividad.setDia( vistaCRUDActividades.insertaDia.getSelectedItem().toString() );
                        actividad.setDescripcion( vistaCRUDActividades.insertaDescripcion.getText() );
                        actividad.setIdActividad( vistaCRUDActividades.insertaId.getText() );
                        actividad.setNombre( vistaCRUDActividades.insertaNombre.getText() );
                        
                        vistaMensajes.panelMensaje( vistaCRUDActividades , "La actividad se ha modificado correctamente." , null , "info" );
                        vistaCRUDActividades.dispose();
                    }
                    else
                    {
                        throw new Exception( "Ya existe una actividad con dicho nombre." );
                    }
                }
                else
                {
                    throw new Exception( "El precio base de la actividad debe de ser mayor que 0." );
                }
            }
            else
            {
                throw new Exception( "Debes de introducir el nombre, el dia, la hora y el precio base de la actividad." );
            }
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( vistaCRUDActividades , "Se ha producido un error al actualizar a una actividad de nuestra base de datos:\n" + e.getMessage() , null , "error" );
            
            if( transaction != null && transaction.isActive() )
            {
                transaction.rollback();
            }
        }
        finally
        {
            if( session != null && session.isOpen()  )
            {
                session.close();
            }
        }
    }
    
    /**
     * Este metodo nos permite filtrar las actividades que se mostrarán en la 
     * tabla de su panel en base a un filtro introducido por el usuario. 
     * 
     * @return devuelve las listas las cuales cumplen con el filtro introducido
     * por el usuario.
     */
    public List<Actividad> filtrar()
    {
        List<Actividad> actividades = null;
        Transaction transaction = null;
        Session session = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            if( !vistaActividad.filtro.getText().equals( "" ) )
            {
                String filtro;
                
                switch( vistaActividad.campoFiltro.getSelectedItem().toString() )
                {
                    case "monitorResponsable" :
                        
                        filtro = monitorDAO.monitorNombre( session , vistaActividad.filtro.getText() ).get( 0 ).getCodMonitor();
                        
                        break;
                    case "socios" :
                        
                        filtro = socioDAO.socioNombre( session , vistaActividad.filtro.getText() ).get( 0 ).getNumeroSocio();
                        
                        break;
                    default:
                        
                        filtro = vistaActividad.filtro.getText();
                        
                        break;
                }
                
                actividades = actividadDAO.filtrarActividades( session , vistaActividad.campoFiltro.getSelectedItem().toString() , filtro );
            }
            else
            {
                throw new Exception( "Debes de introducir algun tipo de filtro." );
            }
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( vistaActividad , "Se ha producido un error al realizar el filtrado:\n" + e.getMessage() , null , "error" );
            
            if( transaction != null && transaction.isActive() )
            {
                transaction.rollback();
            }
        }
        finally
        {
            if( session != null && session.isOpen()  )
            {
                session.close();
            }
        }
        
        return actividades;
    }
    
    /**
     * Este metodo nos permite mostrar la vista para dar de alta una nueva 
     * actividad en nuestra base de datos. 
     */
    public void mostrarAltaActividad()
    {
        Session session = null;
        Transaction transaction = null;
                
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            int numeroMax = Integer.parseInt( actividadDAO.idActividadMax( session ).replace( "AC" , "" ) );
            String idActividad;
            
            numeroMax++;
            
            if( numeroMax >= 10 )
            {
                idActividad = "AC" + numeroMax;
            }
            else
            {
                idActividad = "AC0" + numeroMax;
            }
            
            vistaCRUDActividades.altaActividad( idActividad );
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( vistaActividad , "Se ha producido un error al mostrar el menu de alta monitor:\n" + e.getMessage() , null , "error" );
            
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
     * Este metodo nos permite mostrar la vista para actualizar una actividad de 
     * nuestra base de datos. En caso de que no se haya seleccionado ninguna 
     * actividad se mostrará una alerta.
     */
    public void mostrarActualizaActividad()
    {
        Session session = null;
        Transaction transaction = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            int row = vistaActividad.tablaActividades.getSelectedRow();
            
            if( row != -1 )
            {
                String idActividad = ( String ) vistaActividad.tablaActividades.getValueAt( row , 0 );
                
                Actividad actividad = actividadDAO.actividadID( session , idActividad );
                
                vistaCRUDActividades.actualizaActividad( actividad );
            }
            else
            {
                throw new Exception( "No se ha especificado ninguna columna de la tabla actividad." );
            }
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( vistaActividad , "Se ha producido un error al mostrar el menu de actualización:\n" + e.getMessage() , null , "error" );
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
     * Este metodo nos permite mostrar la vista de las estadísticas de una 
     * actividad selecciona en la tabla de actividades presente en el panel de 
     * actividades. En caso de no ser seleccionada ninguna actividad se mostrará
     * una alerta
     */
    public void mostrarEstadisticas()
    {
        Transaction transaction = null;
        Session session = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            int row = vistaActividad.tablaActividades.getSelectedRow();
            
            if( row != -1 )
            {
                String idActividad = ( String ) vistaActividad.tablaActividades.getValueAt( row , 0 );
                
                int totalSocios = 0, mediaEdad = 0;
                float gananciaTotal = 0;
                char categoriaMax = 0;
                
                ProcedureCall procedimiento = session.createStoredProcedureCall( "estadisticasActividad" );
                procedimiento.registerParameter( "idActividad" , String.class , jakarta.persistence.ParameterMode.IN );
                procedimiento.registerStoredProcedureParameter( "totalSocios" , int.class , jakarta.persistence.ParameterMode.OUT );
                procedimiento.registerStoredProcedureParameter( "mediaEdad" , int.class , jakarta.persistence.ParameterMode.OUT );
                procedimiento.registerStoredProcedureParameter( "categoriaMax" , char.class , jakarta.persistence.ParameterMode.OUT );
                procedimiento.registerStoredProcedureParameter( "gananciaTotal" , float.class , jakarta.persistence.ParameterMode.OUT );
                procedimiento.setParameter( "idActividad" , idActividad );
                
                procedimiento.execute();
                
                totalSocios = (Integer) procedimiento.getOutputParameterValue("totalSocios");
                mediaEdad = (Integer) procedimiento.getOutputParameterValue("mediaEdad");
                categoriaMax = (Character) procedimiento.getOutputParameterValue("categoriaMax");
                gananciaTotal = (Float) procedimiento.getOutputParameterValue("gananciaTotal");
                
                vistaEstadisticas.setParametros( categoriaMax , gananciaTotal , totalSocios , mediaEdad );
            }
            else
            {
                throw new Exception( "No se ha especificado ninguna columna de la tabla actividad." );
            }
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( vistaActividad , "Se ha producido un error al mostrar las estadísticas de la actividad:\n" + e.getMessage() , null , "error" );
            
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
            case "altaActividad":
                
                mostrarAltaActividad();
                
                break;
            case "bajaActividad":
                
                bajaActividad();
                dibujaRellenaTablaActividades( null );
                
                break;
            case "actualizaActividad":
                
                mostrarActualizaActividad();
                
                break;
            case "insertarActividad":
                
                altaActividad();
                dibujaRellenaTablaActividades( null );
                
                break;
            case "actualizarActividad":
                
                actualizaActividad();
                dibujaRellenaTablaActividades( null );
                
                break;
            case "filtroModificado":
            
                if( vistaActividad.campoFiltro.getSelectedIndex() != 0 )
                {
                    List<Actividad> actividades = filtrar();
                    dibujaRellenaTablaActividades( actividades );
                }
                else
                {
                    vistaMensajes.panelMensaje( vistaActividad , "Debes de introducir un campo para poder filtrar." , null , "error" );
                }
                
                break;
            case "filtroSeleccionado":
            
                if( vistaActividad.campoFiltro.getSelectedIndex() == 0 )
                {
                    dibujaRellenaTablaActividades( null );
                    vistaActividad.filtro.setText( "" );
                }
                
                break;
            case "eliminarFiltro":
            
                vistaActividad.campoFiltro.setSelectedIndex( 0 );
                dibujaRellenaTablaActividades( null );
                vistaActividad.filtro.setText( "" );
                
                break;
            case "estadisticasActividad":
                
                mostrarEstadisticas();
                
                break;
            case "cancelar":
                
                vistaCRUDActividades.dispose();
                
                break;
            case "aceptar":
                
                vistaEstadisticas.dispose();
                
                break;
            default:
                
                vistaMensajes.panelMensaje( vistaActividad , "Dicha accion no esta considerada en nuestro programa" , null , "error" );
                
                break;
        }
    }
}
