/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import DDSI.GestionTablasSocios;
import Modelo.Monitor;
import Modelo.MonitorDAO;
import Modelo.Socio;
import Modelo.SocioDAO;
import Vista.VistaCRUDSocios;
import Vista.VistaMensajes;
import Vista.VistaSocio;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

/**
 * Controlador encargado de la gestión de los socios de la aplicación.
 *
 * @author Alexis
 */
public class ControladorSocio implements ActionListener
{
    private final VistaCRUDSocios vistaCRUDSocios;
    private final SimpleDateFormat formatoFecha;
    private final SessionFactory sessionFactory;
    private final VistaMensajes vistaMensajes;
    private final VistaSocio vistaSocio;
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
     * Asocia los listeners a los botones principales de la vista de socios, 
     * eliminando los anteriores para evitar duplicados.
     */
    private void addListener()
    {
        eliminarActionListeners( vistaSocio.botonActualizaSocio );
        eliminarActionListeners( vistaSocio.botonAltaSocio );
        eliminarActionListeners( vistaSocio.botonBajaSocio );
        
        vistaSocio.botonActualizaSocio.addActionListener( this );
        vistaSocio.botonAltaSocio.addActionListener( this );
        vistaSocio.botonBajaSocio.addActionListener( this );
    }
    
    /**
     * Asocia los listeners a los botones de la vista CRUD de socios, eliminando
     * los anteriores para evitar duplicados.
     */
    private void addListenerCRUD()
    {
        eliminarActionListeners( vistaCRUDSocios.botonInsertarActualizar );
        eliminarActionListeners( vistaCRUDSocios.botonCancelar );
        
        vistaCRUDSocios.botonInsertarActualizar.addActionListener( this );
        vistaCRUDSocios.botonCancelar.addActionListener( this );
    }
    
    /**
     * Dibuja y rellena la tabla de socios con los datos obtenidos desde la 
     * base de datos.
     */
    private void dibujaRellenaTablaSocios()
    {
        GestionTablasSocios.dibujarTablaSocios( vistaSocio );
        Session session = null;
        Transaction transaction = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            List<Socio> socios = socioDAO.listaSocios( session );
            
            GestionTablasSocios.vaciarTablaSocios();
            GestionTablasSocios.rellenarTablaSocios( socios );
            
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( null , "Se ha producido un error al rellenar la tabla de socios:\n" + e.getMessage() , null , "error" );
            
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
     * Constructor del controlador de socios, este nos permite inicializar los distintos atributos de la clase.
     *
     * @param sessionFactory: Parametro necesario para crear sesiones e 
     * interaccionar con la BD.
     * 
     * @param vistaSocio: Vista principal de gestión de socios.
     */
    public ControladorSocio( SessionFactory sessionFactory , VistaSocio vistaSocio )
    {
        formatoFecha = new SimpleDateFormat("dd/MM/yyyy");
        vistaCRUDSocios = new VistaCRUDSocios();
        this.sessionFactory = sessionFactory;
        vistaMensajes = new VistaMensajes();
        monitorDAO = new MonitorDAO();
        this.vistaSocio = vistaSocio;
        socioDAO = new SocioDAO();
        
        addListenerCRUD();
        addListener();
        
        GestionTablasSocios.inicializarTablaSocios( vistaSocio );
        this.dibujaRellenaTablaSocios();
    }
    
    /**
     * Da de alta un nuevo socio en la base de datos tras validar
     * todos los campos introducidos.
     */
    public void altaSocio()
    {
        Session session = null;
        Transaction transaction = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            if( !vistaCRUDSocios.insertaDNI.getText().equals("") && !vistaCRUDSocios.insertaNombre.getText().equals("") && vistaCRUDSocios.insertaFechaE.getDate() != null && vistaCRUDSocios.insertaCategoria.getSelectedIndex() != 0 )
            {
                if( vistaCRUDSocios.insertaDNI.getText().matches("^\\d{8}[A-Z]$") )
                {
                    if( vistaCRUDSocios.insertaCorreo.getText().equals("") || vistaCRUDSocios.insertaCorreo.getText().matches("^[\\w]+@[\\w]+$") )
                    {
                        if( vistaCRUDSocios.insertaTelefono.getText().equals("") || vistaCRUDSocios.insertaTelefono.getText().matches("^\\d{9}$") )
                        {
                            LocalDate fechaActual = LocalDate.now();
                            
                            if( !vistaCRUDSocios.insertaFechaE.getDate().toInstant().atZone( ZoneId.systemDefault() ).toLocalDate().isBefore( fechaActual ) && ( vistaCRUDSocios.insertaFechaN.getDate() == null || vistaCRUDSocios.insertaFechaN.getDate().toInstant().atZone( ZoneId.systemDefault() ).toLocalDate().isBefore( fechaActual ) ) )
                            {
                                if( vistaCRUDSocios.insertaFechaN.getDate() == null || Period.between( vistaCRUDSocios.insertaFechaN.getDate().toInstant().atZone( ZoneId.systemDefault() ).toLocalDate() , fechaActual ).getYears() >= 18 )
                                {
                                    Socio socio = socioDAO.socioNumSocio( session , vistaCRUDSocios.insertaNumero.getText() );
                                    
                                    List<Monitor> monitores1 = monitorDAO.monitorNombre( session , vistaCRUDSocios.insertaNombre.getText() );
                                    List<Monitor> monitores2 = monitorDAO.monitorDNI( session , vistaCRUDSocios.insertaDNI.getText() );
                                    List<Socio> socios1 = socioDAO.socioNombre( session , vistaCRUDSocios.insertaNombre.getText() );
                                    List<Socio> socios2 = socioDAO.socioDNI( session , vistaCRUDSocios.insertaDNI.getText() );
                                    
                                    if( socio == null && socios1.isEmpty() && socios2.isEmpty() && monitores1.isEmpty() && monitores2.isEmpty() )
                                    {
                                        if( vistaCRUDSocios.insertaFechaN.getDate() != null )
                                        {
                                            socio = new Socio( vistaCRUDSocios.insertaNumero.getText() , vistaCRUDSocios.insertaNombre.getText() , vistaCRUDSocios.insertaDNI.getText() , formatoFecha.format( vistaCRUDSocios.insertaFechaN.getDate() ) , vistaCRUDSocios.insertaTelefono.getText() , vistaCRUDSocios.insertaCorreo.getText() , formatoFecha.format( vistaCRUDSocios.insertaFechaE.getDate() ) , vistaCRUDSocios.insertaCategoria.getSelectedItem().toString().charAt(0) );
                                        }   
                                        else
                                        {
                                            socio = new Socio( vistaCRUDSocios.insertaNumero.getText() , vistaCRUDSocios.insertaNombre.getText() , vistaCRUDSocios.insertaDNI.getText() , null , vistaCRUDSocios.insertaTelefono.getText() , vistaCRUDSocios.insertaCorreo.getText() , formatoFecha.format( vistaCRUDSocios.insertaFechaE.getDate() ) , vistaCRUDSocios.insertaCategoria.getSelectedItem().toString().charAt(0) );
                                        }
                                        
                                        int respuesta = vistaMensajes.panelOpciones( vistaCRUDSocios , "¿Estas seguro de que deseas dar de alta ha dicho socio?" , null , "info" );
                                        
                                        if( respuesta == 0 )
                                        {
                                            socioDAO.insertaSocio( session , socio );
                                            
                                            vistaMensajes.panelMensaje( vistaCRUDSocios , "Se ha dado de alta al nuevo socio." , null , "info" );
                                            vistaCRUDSocios.dispose();
                                        }
                                    }
                                    else
                                    {
                                        throw new Exception( "Ya existe una persona con dicho numero de socio, dni o nombre." );
                                    }
                                }
                                else
                                {
                                    throw new Exception( "El socio debe de ser mayor de edad." );
                                }
                            }
                            else
                            {
                                throw new Exception( "La fecha de entrada debe de ser igual o posteriores a la fecha Actual, mientras que la fecha de Nacimiento (opcional) deberá de ser anterior a la fecha Actual." );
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
                throw new Exception( "Debes de introducir el dni, el nombre, la fecha de entrada y la categoria del socio." );
            }
            
            transaction.commit();
        }
        catch(Exception e)
        {
            vistaMensajes.panelMensaje( vistaCRUDSocios , "Se ha producido un error al dar de alta al nuevo socio:\n" + e.getMessage() , null , "error" );
            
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
     * Da de baja al socio seleccionado en la tabla.
     */
    public void bajaSocio()
    {
        Session session = null;
        Transaction transaction = null;
                
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            int fila = vistaSocio.tablaSocios.getSelectedRow();
                
            if( fila != -1 )
            {
                String nombre = ( String ) vistaSocio.tablaSocios.getValueAt(fila , 1 );
                String numeroSocio = ( String ) vistaSocio.tablaSocios.getValueAt(fila , 0 );
                    
                int opcion = vistaMensajes.panelOpciones( vistaSocio , "¿Estas seguro que deseas eliminar a " + nombre + " con id " + numeroSocio + "?" , "Baja_Socio" , "warning" );
                
                switch( opcion )
                {
                    case 0:
                            
                        socioDAO.eliminaSocio( session , numeroSocio );
                        
                        this.dibujaRellenaTablaSocios();
                        
                        vistaMensajes.panelMensaje( vistaSocio , "El socio con nombre " + nombre + " e id " + numeroSocio + " ha sido eliminado de la base de datos." , null , "info" );
                            
                            break;
                        case 2, -1:
                            
                            vistaMensajes.panelMensaje( vistaSocio , "No se ha realizado ninguna modificación en nuestra base de datos." , null , "info" );
                            
                            break;
                }
            }
            else
            {
                throw new Exception( "No se ha especificado ninguna columna de la tabla socios" );
            }
                
            transaction.commit();
        }
        catch( Exception e )
        {
            vistaMensajes.panelMensaje( vistaSocio , "Se ha producido un error al intentar dar de baja a un socio de nuestra base de datos:\n" + e.getMessage() , null , "error" );
                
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
     * Actualiza los datos de un socio existente tras realizar
     * las validaciones correspondientes.
     */
    public void actualizaSocio()
    {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        
        try
        {
            if( !vistaCRUDSocios.insertaDNI.getText().equals("") && !vistaCRUDSocios.insertaNombre.getText().equals("") && vistaCRUDSocios.insertaFechaE.getDate() != null && vistaCRUDSocios.insertaCategoria.getSelectedIndex() != 0 )
            {
                if( vistaCRUDSocios.insertaDNI.getText().matches("^\\d{8}[A-Z]$") )
                {
                    if( vistaCRUDSocios.insertaCorreo.getText().equals("") || vistaCRUDSocios.insertaCorreo.getText().matches("^[\\w]+@[\\w]+$") )
                    {
                        if( vistaCRUDSocios.insertaTelefono.getText().equals("") || vistaCRUDSocios.insertaTelefono.getText().matches("^\\d{9}$") )
                        {
                            LocalDate fechaActual = LocalDate.now();
                            
                            if( !vistaCRUDSocios.insertaFechaE.getDate().toInstant().atZone( ZoneId.systemDefault() ).toLocalDate().isBefore( fechaActual ) && ( vistaCRUDSocios.insertaFechaN.getDate() == null || vistaCRUDSocios.insertaFechaN.getDate().toInstant().atZone( ZoneId.systemDefault() ).toLocalDate().isBefore( fechaActual ) ) )
                            {
                                if( vistaCRUDSocios.insertaFechaN.getDate() == null || Period.between( vistaCRUDSocios.insertaFechaN.getDate().toInstant().atZone( ZoneId.systemDefault() ).toLocalDate() , fechaActual ).getYears() >= 18 )
                                {
                                    Socio socio = socioDAO.socioNumSocio( session , vistaCRUDSocios.insertaNumero.getText() );
                                    
                                    List<Monitor> monitores1 = monitorDAO.monitorNombre( session , vistaCRUDSocios.insertaNombre.getText() );
                                    List<Monitor> monitores2 = monitorDAO.monitorDNI( session , vistaCRUDSocios.insertaDNI.getText() );
                                    List<Socio> socios1 = socioDAO.socioNombre( session , vistaCRUDSocios.insertaNombre.getText() );
                                    List<Socio> socios2 = socioDAO.socioDNI( session , vistaCRUDSocios.insertaDNI.getText() );
                                    
                                    if( !socios2.isEmpty() && !socios2.get(0).getNumeroSocio().equals( socio.getNumeroSocio() ) || ( !socios1.isEmpty() && !socios1.get(0).getNumeroSocio().equals( socio.getNumeroSocio() ) ) || !monitores1.isEmpty() || !monitores2.isEmpty() )
                                    {
                                        throw new Exception( "Ya existe una persona con dicho dni o nombre que no es él mismo." );
                                    }
                                    else
                                    {
                                        socio.setCategoria( vistaCRUDSocios.insertaCategoria.getSelectedItem().toString().charAt(0) );
                                        
                                        if( vistaCRUDSocios.insertaFechaN.getDate() != null )
                                        {
                                            socio.setFechaNacimiento( formatoFecha.format( vistaCRUDSocios.insertaFechaN.getDate() ) );
                                        }
                                        else
                                        {
                                            socio.setFechaNacimiento( null );
                                        }
                                        
                                        socio.setFechaEntrada( formatoFecha.format( vistaCRUDSocios.insertaFechaE.getDate() ) );
                                        socio.setTelefono( vistaCRUDSocios.insertaTelefono.getText() );
                                        socio.setCorreo( vistaCRUDSocios.insertaCorreo.getText() );
                                        socio.setNombre( vistaCRUDSocios.insertaNombre.getText() );
                                        socio.setDni( vistaCRUDSocios.insertaDNI.getText() );
                                        
                                        vistaMensajes.panelMensaje( vistaCRUDSocios , "El socio se ha modificado correctamente." , null , "info" );
                                        vistaCRUDSocios.dispose();
                                    }
                                }
                                else
                                {
                                    throw new Exception( "El socio debe de ser mayor de edad." );
                                }
                            }
                            else
                            {
                                throw new Exception( "La Fecha de Entrada debe de ser igual o posterior a la fecha Actual, mientras la Fecha de Nacimiento (opcional) deberá de ser anterior a la Fecha Actual." );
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
            vistaMensajes.panelMensaje( vistaCRUDSocios , "Se ha producido un error al actualizar a un socio de nuestra base de datos:\n" + e.getMessage() , null , "error" );
            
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
     * Muestra la ventana de alta de socio asignando automáticamente
     * el siguiente número de socio disponible.
     */
    public void mostrarAltaSocio()
    {
        Session session = null;
        Transaction transaction = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
                    
            String numeroMax = socioDAO.numeroSocioMax( session );
            
            int numeroSocio = Integer.parseInt( numeroMax.replace( "S" , "" ) );
            
            numeroSocio++;
            
            if( numeroSocio >= 100 )
            {
                numeroMax = "S";
            }
            else if( numeroSocio >= 10 )
            {
                numeroMax = "S0";
            }
            else
            {
                numeroMax = "S00";
            }
            
            vistaCRUDSocios.altaSocio( numeroMax + numeroSocio );
        }
        catch( Exception ex )
        {
            vistaMensajes.panelMensaje( vistaSocio , "Se ha producido un error al mostrar el menu de alta socio:\n" + ex.getMessage() , null , "error" );
            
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
     * Muestra la ventana de actualización del socio seleccionado
     * en la tabla.
     */
    public void mostrarActualizaSocio()
    {
        Session session = null;
        Transaction transaction = null;
        
        try
        {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            int row = vistaSocio.tablaSocios.getSelectedRow();
            
            if( row != -1 )
            {
                String numeroSocio = ( String ) vistaSocio.tablaSocios.getValueAt( row , 0 );
                
                Socio socio = socioDAO.socioNumSocio( session , numeroSocio );
                
                vistaCRUDSocios.actualizaSocio( socio );
            }
            else
            {
                throw new Exception( "No se ha especificado ninguna columna de la tabla socios." );
            }
            
            transaction.commit();
        }
        catch( Exception ex )
        {
            vistaMensajes.panelMensaje( vistaSocio , "Se ha producido un error al mostrar el menu de actualizacion:\n" + ex.getMessage() , null , "error" );
            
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
    public void actionPerformed(ActionEvent e)
    {
        switch( e.getActionCommand() )
        {
            case "altaSocio":
                
                mostrarAltaSocio();
                
                break;
            case "bajaSocio":
                
                bajaSocio();
                dibujaRellenaTablaSocios();
                
                break;
            case "actualizaSocio":
                
                mostrarActualizaSocio();
                
                break;
            case "insertarSocio":
                
                altaSocio();
                dibujaRellenaTablaSocios();
                
                break;
            case "actualizarSocio":
                
                actualizaSocio();
                dibujaRellenaTablaSocios();
                
                break;
            case "cancelar":
                
                vistaCRUDSocios.dispose();
                
                break;
            default:
                
                vistaMensajes.panelMensaje( vistaSocio , "Dicha accion no esta siendo controlada." , null , "error" );
                
                break;
        }
    }
}
