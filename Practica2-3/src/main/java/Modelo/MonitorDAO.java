/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import jakarta.persistence.Query;
import java.util.List;
import org.hibernate.Session;

/**
 * DAO encargado de gestionar las operaciones de acceso a 
 * datos relacionadas con la entidad {@link Monitor}. Proporciona métodos para 
 * realizar operaciones CRUD y consultas específicas sobre los monitores del 
 * sistema.
 * 
 * @author Alexis
 */
public class MonitorDAO
{
    /**
     * Obtiene el monitor cuyo código de monitor se corresponde con el codigo 
     * pasado por parametro.
     *
     * @param session: Sesión activa de Hibernate.
     * @param codMonitor: Código del monitor.
     * @return Devuelve el monitor correspondiente al código indicado o si 
     * no existe.
     */
    public Monitor monitorCodigo( Session session , String codMonitor )
    {
        return session.find( Monitor.class , codMonitor );
    }
    
    /**
     * Obtiene una lista de monitores cuyo DNI coincide exactamente con el 
     * valor indicado.
     *
     * @param session: Sesión activa de Hibernate.
     * @param dni: DNI del monitor.
     * @return Lista de monitores que coinciden con el DNI.
     */
    public List<Monitor> monitorDNI( Session session , String dni )
    {
        Query query = session.createNativeQuery( "SELECT * "
                                               + "FROM MONITOR "
                                               + "WHERE MONITOR.dni = :dni" , Monitor.class );
        query.setParameter( "dni" , dni );
        
        return query.getResultList();
    }
    
    /**
     * Obtiene una lista de monitores cuyo nombre coincide exactamente con el 
     * valor indicado.
     *
     * @param session: Sesión activa de Hibernate.
     * @param nombre: Nombre del monitor.
     * @return Lista de monitores que coinciden con el nombre.
     */
    public List<Monitor> monitorNombre( Session session , String nombre )
    {
        Query query = session.createNativeQuery( "SELECT * "
                                               + "FROM MONITOR "
                                               + "WHERE MONITOR.nombre = :nombre" , Monitor.class );
        query.setParameter( "nombre" , nombre );
        
        return query.getResultList();
    }
    
    /**
     * Inserta un nuevo monitor en la base de datos.
     *
     * @param session: Sesión activa de Hibernate.
     * @param monitor: Monitor a insertar.
     */
    public void insertarMonitor( Session session , Monitor monitor )
    {
        session.persist( monitor );
    }
    
    /**
     * Elimina un monitor de la base de datos a partir de su código.
     *
     * @param session: Sesión activa de Hibernate.
     * @param codigoMonitor: Código del monitor a eliminar.
     */
    public void eliminaMonitor( Session session , String codigoMonitor )
    {
        Monitor monitor = monitorCodigo( session , codigoMonitor );
        
        session.remove( monitor );
    }
    
    /**
     * Obtiene la lista completa de monitores almacenados.
     *
     * @param session: Sesión activa de Hibernate.
     * @return Lista con todos los monitores.
     */
    public List<Monitor> listaMonitores( Session session )
    {
        Query query = session.createNativeQuery( "SELECT * "
                                               + "FROM MONITOR", Monitor.class );
        
        return query.getResultList();
    }
    
    /**
     * Obtiene el código máximo de los monitores registrados. Se utiliza 
     * normalmente para generar nuevos códigos.
     *
     * @param session: Sesión activa de Hibernate.
     * @return Código máximo de monitor.
     */
    public String codMonitorMax( Session session )
    {
        Query query = session.createNativeQuery( "SELECT MAX( MONITOR.codMonitor )"
                                               + "FROM MONITOR", Object.class );
        
        return ( String ) query.getSingleResult();
    }
    
    /**
     * Obtiene la lista de actividades que realiza un monitor concreto.
     *
     * @param session: Sesión activa de Hibernate.
     * @param codMonitor: Código del monitor.
     * @return Lista de actividades asignadas al monitor.
     */
    public List<Actividad> actividadesMonitor( Session session , String codMonitor )
    {
        Query query = session.createNativeQuery( "SELECT * "
                                               + "FROM ACTIVIDAD INNER JOIN MONITOR ON ( ACTIVIDAD.monitorResponsable = MONITOR.codMonitor ) "
                                               + "WHERE MONITOR.codMonitor = :codMonitor" , Object.class );
        query.setParameter( "codMonitor" , codMonitor );
        
        return query.getResultList();
    }
}
