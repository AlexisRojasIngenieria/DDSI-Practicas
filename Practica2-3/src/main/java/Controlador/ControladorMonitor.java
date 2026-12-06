/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import DDSI.GestionTablasMonitor;
import Modelo.Monitor;
import Modelo.MonitorDAO;
import Modelo.Socio;
import Modelo.SocioDAO;
import Vista.VistaCRUDMonitores;
import Vista.VistaMensajes;
import Vista.VistaMonitor;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

/**
 * Clase encargada de gestionar todas las operaciones relacionadas con los 
 * monitores del sistema.
 *
 * @author Alexis
 */
public class ControladorMonitor implements ActionListener
{
    private final VistaCRUDMonitores vistaCRUDMonitores;
    private final SessionFactory sessionFactory;
    private final SimpleDateFormat formatoFecha;
    private final VistaMensajes vistaMensajes;
    private final VistaMonitor vistaMonitor;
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
     * Este nos permite definir el comportamiento de nuestro programa en función
     * de las interacciones que se llevan acabo con la vista Monitor.
     */
    private void addListener()
    {
        eliminarActionListeners(  vistaMonitor.actualizaMonitor );
        eliminarActionListeners( vistaMonitor.altaMonitor );
        eliminarActionListeners( vistaMonitor.bajaMonitor );
        
        vistaMonitor.actualizaMonitor.addActionListener( this );
        vistaMonitor.altaMonitor.addActionListener( this );
        vistaMonitor.bajaMonitor.addActionListener( this );
    }
    
    /**
     * Este nos permite definir el comportamiento de nuestro programa en función
     * de las interacciones que se llevan acabo con la vista de las operaciones
     * CRUD de los Monitores.
     */
    private void addListenerCRUD()
    {
        eliminarActionListeners( vistaCRUDMonitores.botonInsertarActualizar );
        eliminarActionListeners( vistaCRUDMonitores.botonCancelar );
        
        vistaCRUDMonitores.botonInsertarActualizar.addActionListener( this );
        vistaCRUDMonitores.botonCancelar.addActionListener( this );
    }
    
    /**
     * Este metodo nos permite rellenar la tabla de la vista Monitoir con todos
     * los monitores existentes en nuestra base de datos.
     */
    private void dibujaRellenaTablaMonitores()
    {
        GestionTablasMonitor.dibujarTablaMonitores(vistaMonitor);
        Session session = null;
        Transaction transaction = null; 
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            List<Monitor> monitores = monitorDAO.listaMonitores( session );
            
            GestionTablasMonitor.vaciarTablaMonitores();
            GestionTablasMonitor.rellenarTablaMonitores( monitores );
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( null , "Se ha producido un error al rellenar la tabla de monitores:\n" + e.getMessage() , null , "error" );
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
     * Constructor del controlador de monitores el cual nos permitirá 
     * inicializar los parametros de esta clase.
     *
     * @param sessionFactory: Parametro necesario para crear sesiones e 
     * interaccionar con la BD.
     * 
     * @param vistaMonitor: Parametro necesario para poder acceder a los 
     * elementos presentes en la vista Monitor.
     */
    public ControladorMonitor( SessionFactory sessionFactory , VistaMonitor vistaMonitor )
    {
        formatoFecha = new SimpleDateFormat("dd/MM/yyyy");
        vistaCRUDMonitores = new VistaCRUDMonitores();
        this.sessionFactory = sessionFactory;
        vistaMensajes = new VistaMensajes();
        this.vistaMonitor = vistaMonitor;
        monitorDAO = new MonitorDAO();
        socioDAO = new SocioDAO();
        
        addListenerCRUD();
        addListener();
        
        GestionTablasMonitor.inicializarTablaMonitores( vistaMonitor );
        dibujaRellenaTablaMonitores();
    }
    
    /**
     * Inserta un nuevo monitor en la base de datos tras validar los datos 
     * introducidos por el usuario.
     */
    public void altaMonitor()
    {
        Session session = null;
        Transaction transaction = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            if( !vistaCRUDMonitores.insertaDNI.getText().equals("") && !vistaCRUDMonitores.insertaNombre.getText().equals("") && vistaCRUDMonitores.insertaFechaE.getDate() != null )
            {
                if( vistaCRUDMonitores.insertaDNI.getText().matches("^\\d{8}[A-Z]$") )
                {
                    if( vistaCRUDMonitores.insertaCorreo.getText().equals("") || vistaCRUDMonitores.insertaCorreo.getText().matches("^[\\w]+@[\\w]+$") )
                    {
                        if( vistaCRUDMonitores.insertaTelefono.getText().equals("") || vistaCRUDMonitores.insertaTelefono.getText().matches("^\\d{9}$") )
                        {
                            LocalDate fechaActual = LocalDate.now();
                            
                            if( !vistaCRUDMonitores.insertaFechaE.getDate().toInstant().atZone( ZoneId.systemDefault() ).toLocalDate().isBefore( fechaActual ) )
                            {
                                Monitor monitor = monitorDAO.monitorCodigo( session , vistaCRUDMonitores.insertaCodigo.getText() );
                
                                List<Monitor> monitores1 = monitorDAO.monitorNombre( session , vistaCRUDMonitores.insertaNombre.getText() );
                                List<Monitor> monitores2 = monitorDAO.monitorDNI( session , vistaCRUDMonitores.insertaDNI.getText() );
                                List<Socio> socios2 = socioDAO.socioNombre( session , vistaCRUDMonitores.insertaNombre.getText() );
                                List<Socio> socios1 = socioDAO.socioDNI( session , vistaCRUDMonitores.insertaDNI.getText() );
                
                                if( monitor == null && monitores1.isEmpty() && monitores2.isEmpty() && socios1.isEmpty() && socios2.isEmpty() )
                                {
                                    monitor = new Monitor( vistaCRUDMonitores.insertaCodigo.getText() , vistaCRUDMonitores.insertaNombre.getText() , vistaCRUDMonitores.insertaDNI.getText() , vistaCRUDMonitores.insertaTelefono.getText() , vistaCRUDMonitores.insertaCorreo.getText() , formatoFecha.format( vistaCRUDMonitores.insertaFechaE.getDate() ) , vistaCRUDMonitores.insertaNick.getText() );
                                    
                                    int respuesta = vistaMensajes.panelOpciones( vistaCRUDMonitores , "¿Estas seguro que deseas insertar a dicho monitor?" , null , "info" );
                                    
                                    if( respuesta == 0 )
                                    {
                                        monitorDAO.insertarMonitor( session , monitor );
                                        
                                        vistaMensajes.panelMensaje( vistaCRUDMonitores , "Se ha insertado correctamente el nuevo monitor." , null , "info" );
                                        vistaCRUDMonitores.dispose();
                                    }
                                }
                                else
                                {
                                    throw new Exception( "Ya existe una persona con dicho dni, codigo de monitor o nombre." );
                                }
                            }
                            else
                            {
                                throw new Exception( "La fecha de entrada debe de ser igual o posterior a la fecha Actual." );
                            }
                        }
                        else
                        {
                            throw new Exception( "El telefono debe de ser de la forma 111111111." );
                        }
                    }
                    else
                    {
                        throw new Exception( "El correo debe de ser de la forma xxx@xxx." );
                    }
                }
                else
                {
                    throw new Exception( "El dni debe de ser de la forma 11111111A." );
                }
            }
            else
            {
                throw new Exception( "Debes de introducir el dni, el nombre y la fecha de entrada del monitor." );
            }
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( vistaMonitor , "Se ha producido un error al insertar el nuevo monitor en la base de datos:\n" + e.getMessage() , null , "error" );
            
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
     * Este metodo nos permite dar de baja el monitor seleccionado en la 
     * tabla de monitores del panel de monitores. En caso de no estar 
     * seleccionado ningun monitor se mostrará una alerta.
     */
    public void bajaMonitor()
    {
        Session session = null;
        Transaction transaction = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            int fila = vistaMonitor.tablaMonitores.getSelectedRow();
            
            if( fila != -1 )
            {
                String nombre = ( String ) vistaMonitor.tablaMonitores.getValueAt( fila , 1 );
                String codigoMonitor = ( String ) vistaMonitor.tablaMonitores.getValueAt( fila , 0 );
                    
                int opcion = vistaMensajes.panelOpciones( vistaMonitor , "¿Estas seguro que deseas eliminar a " + nombre + " con id " + codigoMonitor + "?" , "Baja_Socio" , "warning" );
                
                switch( opcion )
                {
                    case 0:
                            
                        monitorDAO.eliminaMonitor( session , codigoMonitor );
                    
                        this.dibujaRellenaTablaMonitores();
                        vistaMensajes.panelMensaje( vistaMonitor , "El monitor con nombre " + nombre + " y codigo de monitor " + codigoMonitor + " ha sido eliminado de la base de datos." , null , "info" );
                    
                    break;
                        case 2, -1:
                            
                            vistaMensajes.panelMensaje( vistaMonitor , "No se ha realizado ninguna modificación en nuestra base de datos." , null , "info" );
                            
                            break;
                    }
            }
            else
            {
                throw new Exception( "No se ha especificado ninguna columna de la tabla monitores." );
            }
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( vistaMonitor , "Se ha producido un error al dar de baja a un monitor de la base de datos:\n" + e.getMessage() , null , "error" );
            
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
     * Actualiza los datos de un monitor existente tras validar
     * la información introducida.
     */
    public void actualizaMonitor()
    {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        
        try
        {
            if( !vistaCRUDMonitores.insertaDNI.getText().equals("") && !vistaCRUDMonitores.insertaNombre.getText().equals("") && vistaCRUDMonitores.insertaFechaE.getDate() != null )
            {
                if( vistaCRUDMonitores.insertaDNI.getText().matches("^\\d{8}[A-Z]$") )
                {
                    if( vistaCRUDMonitores.insertaCorreo.getText().equals("") || vistaCRUDMonitores.insertaCorreo.getText().matches("^[\\w]+@[\\w]+$") )
                    {
                        if( vistaCRUDMonitores.insertaTelefono.getText().equals("") || vistaCRUDMonitores.insertaTelefono.getText().matches("^\\d{9}$") )
                        {
                            LocalDate fechaActual = LocalDate.now();
                            
                            if( !vistaCRUDMonitores.insertaFechaE.getDate().toInstant().atZone( ZoneId.systemDefault() ).toLocalDate().isBefore( fechaActual ) )
                            {
                                Monitor monitor = monitorDAO.monitorCodigo( session , vistaCRUDMonitores.insertaCodigo.getText() );
                                
                                List<Monitor> monitores1 = monitorDAO.monitorNombre( session , vistaCRUDMonitores.insertaNombre.getText() );
                                List<Monitor> monitores2 = monitorDAO.monitorDNI( session , vistaCRUDMonitores.insertaDNI.getText() );
                                List<Socio> socios2 = socioDAO.socioNombre( session , vistaCRUDMonitores.insertaNombre.getText() );
                                List<Socio> socios1 = socioDAO.socioDNI( session , vistaCRUDMonitores.insertaDNI.getText() );
                                
                                if( ( !monitores2.isEmpty() && !monitores2.get(0).getCodMonitor().equals( monitor.getCodMonitor() ) ) || ( !monitores1.isEmpty() && !monitores1.get(0).getCodMonitor().equals( monitor.getCodMonitor() ) ) || !socios1.isEmpty() || !socios2.isEmpty() )
                                {
                                    throw new Exception( "Ya existe una persona con dicho dni que no es él mismo." );
                                }
                                else
                                {
                                    monitor.setFechaEntrada( formatoFecha.format( vistaCRUDMonitores.insertaFechaE.getDate() ) );
                                    monitor.setTelefono( vistaCRUDMonitores.insertaTelefono.getText() );
                                    monitor.setCorreo( vistaCRUDMonitores.insertaCorreo.getText() );
                                    monitor.setNombre( vistaCRUDMonitores.insertaNombre.getText() );
                                    monitor.setNick( vistaCRUDMonitores.insertaNick.getText() );
                                    monitor.setDni( vistaCRUDMonitores.insertaDNI.getText() );
                                    
                                    vistaMensajes.panelMensaje( vistaCRUDMonitores , "El monitor se ha modificado correctamente." , null , "info" );
                                    vistaCRUDMonitores.dispose();
                                }
                            }
                            else
                            {
                                throw new Exception( "La fecha de entrada debe de ser igual o posterior a la fecha Actual." );
                            }
                        }
                        else
                        {
                            throw new Exception( "El telefono debe de ser de la forma 111111111." );
                        }
                    }
                    else
                    {
                        throw new Exception( "El correo debe de ser de la forma xxx@xxx." );
                    }
                }
                else
                {
                    throw new Exception( "El dni debe de ser de la forma 11111111A." );
                }
            }
            else
            {
                throw new Exception( "Debes de introducir el dni, el nombre y la fecha de entrada del monitor." );
            }
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( vistaCRUDMonitores , "Se ha producido un error al actualizar a un monitor de nuestra base de datos:\n" + e.getMessage() , null , "error" );
            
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
     * Muestra el formulario de alta de monitor asignando automáticamente un 
     * nuevo código.
     */
    public void mostrarAltaMonitor()
    {
        Session session = null;
        Transaction transaction = null;
                
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            int numeroMax = Integer.parseInt( monitorDAO.codMonitorMax( session ).replace( "M" , "" ) );
            String codMonitor;
            
            numeroMax++;
            
            if( numeroMax >= 100 )
            {
                codMonitor = "M" + numeroMax;
            }
            else if( numeroMax >= 10 )
            {
                codMonitor = "M0" + numeroMax;
            }
            else
            {
                codMonitor = "M00" + numeroMax;
            }
            
            vistaCRUDMonitores.altaMonitor( codMonitor );
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( vistaCRUDMonitores , "Se ha producido un error al mostrar el menu de alta monitor:\n" + e.getMessage() , null , "error" );
            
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
     * Muestra el formulario de actualización del monitor seleccionado en 
     * la tabla.
     */
    public void mostrarActualizaMonitor()
    {
        Session session = null;
        Transaction transaction = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            int row = vistaMonitor.tablaMonitores.getSelectedRow();
            
            if( row != -1 )
            {
                String codigoMonitor = ( String ) vistaMonitor.tablaMonitores.getValueAt( row , 0 );
                
                Monitor monitor = monitorDAO.monitorCodigo( session , codigoMonitor );
                
                vistaCRUDMonitores.actualizaMonitor( monitor );
            }
            else
            {
                throw new Exception( "No se ha especificado ninguna columna de la tabla monitores." );
            }
            
            transaction.commit();
        }
        catch( Exception ex )
        {
            vistaMensajes.panelMensaje( vistaMonitor , "Se ha producido un error al mostrar el menu de actualizaciónª:\n" + ex.getMessage() , null , "error" );
            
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
     * Gestiona las acciones realizadas por el usuario en las vistas
     * relacionadas con los monitores.
     *
     * @param e: Interacción del usuario.
     */
    @Override
    public void actionPerformed( ActionEvent e )
    {
        switch( e.getActionCommand() )
        {
            case "altaMonitor":
                
                mostrarAltaMonitor();
                
                break;
            case "bajaMonitor":
                
                bajaMonitor();
                dibujaRellenaTablaMonitores();
                
                break;
            case "actualizaMonitor":
                
                mostrarActualizaMonitor();
                
                break;
            case "insertarMonitor":
                
                altaMonitor();
                dibujaRellenaTablaMonitores();
                
                break;
            case "actualizarMonitor":
                
                actualizaMonitor();
                dibujaRellenaTablaMonitores();
                
                break;
            case "cancelar":
                
                vistaCRUDMonitores.dispose();
                
                break;
            default:
                
                vistaMensajes.panelMensaje( vistaMonitor , "Dicha accion no esta considerada en nuestro programa" , null , "error" );
                
                break;
        }
    }
}
