/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import jakarta.persistence.Query;
import java.util.List;
import org.hibernate.Session;

/**
 * DAO encargado de gestionar las operaciones de acceso a datos relacionadas con
 * la entidad Actividad. Proporciona métodos para realizar operaciones CRUD, 
 * búsquedas específicas y validaciones de negocio relacionadas con actividades.
 * 
 * @author Alexis
 */
public class ActividadDAO
{
    /**
     * Obtiene la actividad cuyo identificador se corresponde con el pasado por 
     * parametro.
     *
     * @param session: Sesión activa de Hibernate.
     * @param idActividad: Identificador de la actividad.
     * @return La actividad correspondiente al id o null si no existe.
     */
    public Actividad actividadID( Session session , String idActividad )
    {
        return session.find( Actividad.class , idActividad );
    }
    
    /**
     * Obtiene una lista de actividades cuyo nombre coincide exactamente con el 
     * valor indicado.
     *
     * @param session: Sesión activa de Hibernate.
     * @param nombre: Nombre de la actividad a buscar.
     * @return Lista de actividades que coinciden con el nombre.
     */
    public List<Actividad> actividadNombre( Session session , String nombre )
    {
        Query query = session.createNativeQuery( "SELECT * "
                                               + "FROM ACTIVIDAD "
                                               + "WHERE ACTIVIDAD.nombre = :nombre" , Actividad.class );
        query.setParameter( "nombre" , nombre );
        
        return query.getResultList();
    }
    
    /**
     * Inserta una nueva actividad en la base de datos.
     *
     * @param session: Sesión activa de Hibernate.
     * @param actividad: Actividad a insertar.
     */
    public void insertaActividad( Session session , Actividad actividad )
    {
        session.persist( actividad );
    }
    
    /**
     * Elimina una actividad de la base de datos a partir de su identificador.
     *
     * @param session: Sesión activa de Hibernate.
     * @param idActividad: Identificador de la actividad a eliminar.
     */
    public void eliminaActividad( Session session , String idActividad )
    {
        Actividad actividad = actividadID( session , idActividad );
        
        session.remove( actividad );
    }
    
    /**
     * Obtiene el identificador máximo de las actividades almacenadas.
     *
     * @param session: Sesión activa de Hibernate.
     * @return Identificador máximo de actividad.
     */
    public String idActividadMax( Session session )
    {
        Query query = session.createNativeQuery( "SELECT MAX( ACTIVIDAD.idActividad )"
                                               + "FROM ACTIVIDAD", Object.class );
        
        return ( String ) query.getSingleResult();
    }
    
    /**
     * Obtiene la lista completa de actividades.
     *
     * @param session: Sesión activa de Hibernate.
     * @return Lista de todas las actividades.
     */
    public List<Actividad> listaActividades( Session session )
    {
        Query query = session.createNativeQuery( "SELECT *"
                                               + "FROM ACTIVIDAD" , Actividad.class );
        
        return query.getResultList();
    }
    
    /**
     * Esta funcion comprueba si el monitor de la actividad esta realizando una actividad 
     * el mismo dia a la misma hora.
     * 
     * @param session: Sesión activa de Hibernate.
     * @param monitor: Monitor responsable de la actividad.
     * @param idActividad: Identificador de la actividad.
     * @param dia: Día de la actividad.
     * @param hora: Hora de la actividad.
     * @return devuelve true si la actividad es valida o false si la actividad no es valida.
     */
    public boolean compruebaMonitor( Session session , Monitor monitor , String idActividad , String dia , int hora )
    {
        boolean devuelve = false;
        
        Query query = session.createNativeQuery( "SELECT *"
                                               + "FROM ACTIVIDAD "
                                               + "WHERE ACTIVIDAD.dia = :dia AND ACTIVIDAD.hora = :hora AND ACTIVIDAD.monitorResponsable = :codMonitor" , Actividad.class );
        query.setParameter( "codMonitor" , monitor.getCodMonitor() );
        query.setParameter( "hora" , hora );
        query.setParameter( "dia" , dia );
        
        List<Actividad> actividades = query.getResultList();
        
        if( query.getResultList().isEmpty() || ( actividades.get(0).getIdActividad().equals( idActividad ) && actividades.size() == 1 ) )
        {
            devuelve = true;
        }
        
        return devuelve;
    }
    
    /**
     * Obtiene la lista de socios que realizan una actividad concreta.
     *
     * @param session: Sesión activa de Hibernate.
     * @param idActividad: Identificador de la actividad.
     * @return Lista de socios inscritos en la actividad.
     */
    public List<Socio> sociosActividad( Session session , String idActividad )
    {
        Query query = session.createNativeQuery( "SELECT SOCIO.numeroSocio , SOCIO.nombre , SOCIO.telefono , SOCIO.correo"
                                               + "FROM ACTIVIDAD INNER JOIN REALIZA ON( ACTIVIDAD.idActividad = REALIZA.idActividad ) INNER JOIN SOCIO ON( REALIZA.numeroSocio = SOCIO.numeroSocio )"
                                               + "WHERE ACTIVIDAD.idActividad = :idActividad" , Object.class );
        query.setParameter( "idActicidad" , idActividad );
        
        return query.getResultList();
    }
    
    /**
     * Filtra actividades en función de un campo y un texto de búsqueda.
     *
     * @param session: Sesión activa de Hibernate.
     * @param campo: Campo por el que se desea filtrar.
     * @param filtro: Texto de filtrado.
     * @return Lista de actividades que cumplen el filtro.
     */
    public List<Actividad> filtrarActividades( Session session , String campo , String filtro )
    {
        Query query = null;
        
        switch( campo )
        {
            case "socios":
                
                query = session.createNativeQuery( "SELECT * "
                                                 + "FROM ACTIVIDAD INNER JOIN REALIZA ON( ACTIVIDAD.idActividad = REALIZA.idActividad )"
                                                 + "WHERE REALIZA.numeroSocio LIKE :filtro" , Actividad.class );
                query.setParameter( "filtro" , filtro + "%" );
                
                break;
            default:
                
                query = session.createNativeQuery( "SELECT * "
                                                 + "FROM ACTIVIDAD "
                                                 + "WHERE ACTIVIDAD." + campo + " LIKE :filtro" , Actividad.class );
                query.setParameter( "filtro" , filtro + "%" );
                
                break;
        }
        
        return query.getResultList();
    }
}
