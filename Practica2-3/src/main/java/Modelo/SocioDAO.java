/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import jakarta.persistence.Query;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;

/**
 * DAO encargado de gestionar las operaciones de acceso a datos relacionadas con
 * los Socios. Proporciona métodos para realizar operaciones CRUD y consultas 
 * específicas sobre los socios del sistema.
 * 
 * @author Alexis
 */
public class SocioDAO
{
    /**
     * Inserta un nuevo socio en la base de datos.
     *
     * @param session: Sesión activa de Hibernate.
     * @param socio: Socio a insertar.
     * @throws Exception Si ocurre un error durante la inserción.
     */
    public void insertaSocio( Session session , Socio socio ) throws Exception
    {
        session.persist( socio );
    }
    
    /**
     * Elimina un socio de la base de datos a partir de su número de socio.
     *
     * @param session: Sesión activa de Hibernate.
     * @param numeroSocio: Número del socio a eliminar.
     */
    public void eliminaSocio( Session session , String numeroSocio )
    {
        Socio socio = socioNumSocio( session , numeroSocio );
        
        session.remove( socio );
    }
    
    /**
     * Obtiene la lista completa de socios almacenados.
     *
     * @param session: Sesión activa de Hibernate.
     * @return Lista de todos los socios.
     */
    public List<Socio> listaSocios( Session session )
    {
        Query query = session.createNativeQuery( "SELECT * "
                                               + "FROM SOCIO" , Socio.class );
        
        return query.getResultList();
    }
    
    /**
     * Obtiene un socio a partir de su número de socio.
     *
     * @param session: Sesión activa de Hibernate.
     * @param numeroSocio: Número del socio.
     * @return Socio correspondiente al número indicado o null si no existe.
     */
    public Socio socioNumSocio( Session session , String numeroSocio )
    {
        return session.find( Socio.class , numeroSocio );
    }
    
    /**
     * Obtiene una lista de socios cuyo DNI coincide exactamente con el valor 
     * indicado.
     *
     * @param session: Sesión activa de Hibernate.
     * @param dni: DNI del socio.
     * @return Lista de socios que coinciden con el DNI.
     */
    public List<Socio> socioDNI( Session session , String dni )
    {
        Query query = session.createNativeQuery( "SELECT * "
                                               + "FROM SOCIO "
                                               + "WHERE SOCIO.dni = :dni" , Socio.class );
        query.setParameter( "dni" , dni );
        
        return query.getResultList();
    }
    
    /**
     * Obtiene una lista de socios cuyo nombre coincide exactamente con el valor
     * indicado.
     *
     * @param session: Sesión activa de Hibernate.
     * @param nombre: Nombre del socio.
     * @return Lista de socios que coinciden con el nombre.
     */
    public List<Socio> socioNombre( Session session , String nombre )
    {
        Query query = session.createNativeQuery( "SELECT * "
                                               + "FROM SOCIO "
                                               + "WHERE SOCIO.nombre = :nombre" , Socio.class );
        query.setParameter( "nombre" , nombre );
        
        return query.getResultList();
    }
    
    /**
     * Obtiene el número máximo de socio registrado en la base de datos. Se 
     * utiliza normalmente para generar nuevos números de socio.
     *
     * @param session: Sesión activa de Hibernate.
     * @return Número de socio máximo.
     */
    public String numeroSocioMax( Session session )
    {
        Query query = session.createNativeQuery( "SELECT MAX( SOCIO.numeroSocio ) "
                                               + "FROM SOCIO" , Object.class );
        
        return (String) query.getSingleResult();
    }
    
    /**
     * Obtiene la lista de actividades asociadas a un socio concreto.
     *
     * @param session: Sesión activa de Hibernate.
     * @param numeroSocio: Número del socio.
     * @return Lista de actividades en las que participa el socio.
     */
    public List<Actividad> socioActividades( Session session , String numeroSocio )
    {
        Socio socio = socioNumSocio( session , numeroSocio );
        
        return new ArrayList<>( socio.getActividades() );
    }
}
