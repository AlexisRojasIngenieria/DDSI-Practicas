package DDSI;

import Config.HibernateUtil;
import Modelo.Actividad;
import Modelo.Monitor;
import Modelo.Socio;
import jakarta.persistence.Query;
import static java.lang.Thread.sleep;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Alexis
 */
public class Practica1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        SessionFactory sessionFactory= HibernateUtil.getSessionFactory();
        boolean finish;
        Scanner scan = new Scanner(System.in);
        
        do
        {
            finish = false;
            
            System.out.print( "\nMENU DE LA BASE DE DATOS: \n"
                              + "1. Información de los socios (HQL).\n"
                              + "2. Información de los socios (SQL Nativo).\n"
                              + "3. Información de los socios (Consulta nombrada).\n"
                              + "4. Nombre y teléfono de los socios.\n"
                              + "5. Nombre y categoría de los socios.\n"
                              + "6. Nombre de monitor por nick.\n"
                              + "7. Información de socio por nombre.\n"
                              + "8. Información de actividades por día y cuota.\n"
                              + "9. Información de socios por categoría (HQL).\n"
                              + "10.Información de socios por categoría (SQL nativo).\n"
                              + "11.Inserción de socio.\n"
                              + "12.Borrado de socio por DNI.\n"
                              + "13.Información de la actividad de la que es responsable un monitor por DNI.\n"
                              + "14.Información de las actividades en las que está inscrito un socio por DNI.\n"
                              + "15.Información de los socios inscritos en una actividad por nombre de la actividad.\n"
                              + "16.Inscripción de un socio en una actividad.\n"
                              + "17.Baja de un socio de una actividad.\n"
                              + "18.Mostrar el horario de un monitor por el DNI.\n"
                              + "19.Mostrar la cuota que paga un socio.\n"
                              + "20.Mostrar los socios que sean mayores a una edad.\n"
                              + "21.Salida.\n"
                              + "Introduce una opcion: ");
            
            int x = scan.nextInt();
            
            switch(x)
            {
                case 1:
                    
                    Session sesion1 = sessionFactory.openSession();
                    Transaction tr1 = sesion1.beginTransaction();
                    
                    try
                    {
                        Query query  = sesion1.createQuery( "SELECT s FROM Socio s" , Socio.class );
                        
                        List<Socio> socios = query.getResultList();
                        
                        for(int i = 0; i < socios.size(); i++)
                        {
                            System.out.println( "\nSocio " + socios.get(i).getNumeroSocio() + ":\n"
                                              + "Nombre(" + socios.get(i).getNombre() + ")\n"
                                              + "DNI(" + socios.get(i).getDni() + ")\n"
                                              + "Telefono(" + socios.get(i).getTelefono() + ")\n"
                                              + "Categoria(" + socios.get(i).getCategoria() + ")\n"
                                              + "Actividades(" + socios.get(i).getActividades() + ")\n"
                                              + "Correo(" + socios.get(i).getCorreo() + ")\n"
                                              + "Fecha nacimiento(" + socios.get(i).getFechaNacimiento() + ")\n"
                                              + "Fecha de Entrada(" + socios.get(i).getFechaEntrada() + ")"
                                              );
                            
                            Thread.sleep(1000);
                        }
                        
                        tr1.commit();
                    }
                    catch(Exception e)
                    {
                        tr1.rollback();
                        System.out.println( "Se ha producido un error al extraer los socios de la base de datos: " + e.getMessage() );
                    }
                    finally
                    {
                        if( sesion1 != null && sesion1.isOpen() )
                        {
                            sesion1.close();
                        }
                    }
                    
                    break;
                case 2:
                    
                    Session sesion2 = sessionFactory.openSession();
                    Transaction tr2 = sesion2.beginTransaction();
                    
                    try
                    {
                        Query query = sesion2.createNativeQuery( "SELECT * FROM SOCIO" , Socio.class );
                        
                        List<Socio> socios = query.getResultList();
                        
                        for(int i = 0; i < socios.size(); i++)
                        {
                            System.out.println( "\nSocio " + socios.get(i).getNumeroSocio() + ":\n"
                                              + "Nombre(" + socios.get(i).getNombre() + ")\n"
                                              + "DNI(" + socios.get(i).getDni() + ")\n"
                                              + "Telefono(" + socios.get(i).getTelefono() + ")\n"
                                              + "Categoria(" + socios.get(i).getCategoria() + ")\n"
                                              + "Actividades(" + socios.get(i).getActividades() + ")\n"
                                              + "Correo(" + socios.get(i).getCorreo() + ")\n"
                                              + "Fecha nacimiento(" + socios.get(i).getFechaNacimiento() + ")\n"
                                              + "Fecha de Entrada(" + socios.get(i).getFechaEntrada() + ")"
                                              );
                            
                            Thread.sleep(1000);
                        }
                        
                        tr2.commit();
                        
                    }
                    catch(Exception e)
                    {
                        tr2.rollback();
                        System.out.println("Se ha producido un error al extraer los socios de la base de datos: " + e.getMessage() );
                    }
                    finally
                    {
                        if( sesion2!=null && sesion2.isOpen() )
                        {
                            sesion2.close();
                        }
                    }
                    
                    break;
                case 3:
                    
                    Session sesion3 = sessionFactory.openSession();
                    Transaction tr3 = sesion3.beginTransaction();
                    
                    try
                    {
                        Query query = sesion3.createNamedQuery( "Socio.findAll()" , Socio.class);
                        
                        List<Socio> socios = query.getResultList();
                        
                        for(int i = 0; i < socios.size(); i++)
                        {
                            System.out.println( "\nSocio " + socios.get(i).getNumeroSocio() + ":\n"
                                              + "Nombre(" + socios.get(i).getNombre() + ")\n"
                                              + "DNI(" + socios.get(i).getDni() + ")\n"
                                              + "Telefono(" + socios.get(i).getTelefono() + ")\n"
                                              + "Categoria(" + socios.get(i).getCategoria() + ")\n"
                                              + "Actividades(" + socios.get(i).getActividades() + ")\n"
                                              + "Correo(" + socios.get(i).getCorreo() + ")\n"
                                              + "Fecha nacimiento(" + socios.get(i).getFechaNacimiento() + ")\n"
                                              + "Fecha de Entrada(" + socios.get(i).getFechaEntrada() + ")"
                                              );
                            
                            Thread.sleep(1000);
                        }
                        
                        tr3.commit();
                    }
                    catch(Exception e)
                    {
                        tr3.rollback();
                        System.out.println( "Se ha producido un error al extraer los socios de la base de datos: " + e.getMessage() );
                    }
                    finally
                    {
                        if( sesion3!=null && sesion3.isOpen() )
                        {
                            sesion3.close();
                        }
                    }
                    
                    break;
                case 4:
                    
                    Session sesion4 = sessionFactory.openSession();
                    Transaction tr4 = sesion4.beginTransaction();
                    
                    try
                    {
                        Query query = sesion4.createNativeQuery("SELECT SOCIO.nombre, SOCIO.telefono FROM SOCIO", Object.class);
                        
                        List<Object[]> objetos = query.getResultList();
                        
                        for(int i = 0; i < objetos.size(); i++)
                        {
                            System.out.println( "\nSocio " + (i+1) + ":\n"
                                              + "Nombre(" + objetos.get(i)[0] + ")\n"
                                              + "Telefono(" + objetos.get(i)[1] + ")"
                                              );
                            
                            Thread.sleep(1000);
                        }
                        
                        tr4.commit();
                    }
                    catch(Exception e)
                    {
                        tr4.rollback();
                        System.out.println( "Se ha producido un error al extraer los socios de la base de datos: " + e.getMessage() );
                    }
                    finally
                    {
                        if( sesion4!=null && sesion4.isOpen() )
                        {
                            sesion4.close();
                        }
                    }
                    
                    break;
                case 5:
                    
                    Session sesion5 = sessionFactory.openSession();
                    Transaction tr5 = sesion5.beginTransaction();
                    
                    try
                    {
                        Scanner scan1 = new Scanner(System.in);
                        
                        System.out.print("\nIntroduce la categoria de los socios a mostrar: ");
                        
                        String categoria = scan1.nextLine();
                        
                        Query query = sesion5.createNativeQuery("SELECT SOCIO.nombre FROM SOCIO WHERE SOCIO.categoria = :categoria", String.class);
                        query.setParameter("categoria", categoria);
                        
                        List<String> objetos = query.getResultList();
                        
                        for(int i = 0; i < objetos.size(); i++)
                        {
                            System.out.println( "\nSocio " + (i+1) + ":\n"
                                              + "Nombre(" + objetos.get(i) + ")\n"
                                              + "Categoria(" + categoria + ")"
                                              );
                            
                            Thread.sleep(1000);
                        }
                        
                        tr5.commit();
                    }
                    catch(Exception e)
                    {
                        tr5.rollback();
                        System.out.println( "Se ha producido al extraer datos de los socios de la base de datos: " + e.getMessage() );
                    }
                    finally
                    {
                        if( sesion5!=null && sesion5.isOpen() )
                        {
                            sesion5.close();
                        }
                    }
                    
                    break;
                case 6:
                    
                    Session sesion6 = sessionFactory.openSession();
                    Transaction tr6 = sesion6.beginTransaction();
                    
                    try
                    {
                        Scanner scan1 = new Scanner(System.in);
                        
                        System.out.print("\nIntroduce el nick del monitor a mostrar: ");

                        String nick = scan1.nextLine();
                        
                        Query query = sesion6.createNativeQuery("SELECT MONITOR.nombre FROM MONITOR WHERE SOCIO.nick = :nick", String.class);
                        query.setParameter("nick", nick);
                                
                        List<String> monitores = query.getResultList();
                        
                        for(int i = 0; i < monitores.size(); i++) 
                        {
                            System.out.println( "\nSocio " + (i+1) + ":\n"
                                              + "Nombre(" + monitores.get(i) + ")\n"
                                              + "Nick(" + nick + ")"
                                              );
                            
                            Thread.sleep(1000);
                        }
                        
                        tr6.commit();
                    }
                    catch(Exception e)
                    {
                        tr6.rollback();
                        System.out.println( "Se ha producido un error al extraer los datos del monitor de la base de datos: " + e.getMessage() );
                    }
                    finally
                    {
                        if( sesion6!=null && sesion6.isOpen() )
                        {
                            sesion6.close();
                        }
                    }
                    
                    break;
                    
                case 7:
                    
                    Session sesion7 = sessionFactory.openSession();
                    Transaction tr7 = sesion7.beginTransaction();
                    
                    try
                    {
                        Scanner scan1 = new Scanner(System.in);
                        
                        System.out.print("\nIntroduce el nombre del socio a mostrar: ");

                        String nombre = scan1.nextLine();
                        
                        Query query = sesion7.createNativeQuery("SELECT * FROM SOCIO WHERE SOCIO.nombre = :nombre" , Socio.class);
                        query.setParameter("nombre",nombre);
                        
                        List<Socio> socios = query.getResultList();
                        
                        for(int i = 0; i < socios.size(); i++) 
                        {
                            System.out.println( "\nSocio " + socios.get(i).getNumeroSocio() + ":\n"
                                              + "Nombre(" + nombre + ")\n"
                                              + "DNI(" + socios.get(i).getDni() + ")\n"
                                              + "Telefono(" + socios.get(i).getTelefono() + ")\n"
                                              + "Categoria(" + socios.get(i).getCategoria() + ")\n"
                                              + "Actividades(" + socios.get(i).getActividades() + ")\n"
                                              + "Correo(" + socios.get(i).getCorreo() + ")\n"
                                              + "Fecha nacimiento(" + socios.get(i).getFechaNacimiento() + ")\n"
                                              + "Fecha de Entrada(" + socios.get(i).getFechaEntrada() + ")"
                                              );
                            
                            Thread.sleep(1000);
                        }
                        
                        tr7.commit();
                    }
                    catch(Exception e)
                    {
                        tr7.rollback();
                        System.out.println( "Se ha producido al extraer datos de los socios de la base de datos: " + e.getMessage() );

                    }
                    finally
                    {
                        if( sesion7 != null && sesion7.isOpen() )
                        {
                            sesion7.close();
                        }
                    }
                    
                    break;
                
                case 8:
                    
                    Session sesion8 = sessionFactory.openSession();
                    Transaction tr8 = sesion8.beginTransaction();
                    
                    try
                    {
                        Scanner scan1 = new Scanner(System.in);
                        
                        System.out.print("\nIntroduce el dia de la actividad: ");
                        String dia = scan1.nextLine();
                        
                        System.out.print("\nIntroduce el valor minimo de la cuota de la actividad: ");
                        int precioBaseMes = scan1.nextInt();
                        
                        Query query = sesion8.createNativeQuery("SELECT * FROM ACTIVIDAD WHERE ACTIVIDAD.dia = :dia AND ACTIVIDAD.precioBaseMes > :precioBaseMes", Actividad.class);
                        query.setParameter( "dia", dia );
                        query.setParameter( "precioBaseMes", precioBaseMes );
                        
                        List<Actividad> actividades = query.getResultList();
                        
                        for(int i = 0; i < actividades.size(); i++)
                        {
                            System.out.println( "\nActividad " + actividades.get(i).getIdActividad() + ":\n"
                                              + "Nombre (" + actividades.get(i).getNombre() + ").\n"
                                              + "Dia (" + dia + ").\n" 
                                              + "Hora (" + actividades.get(i).getHora() + ").\n"
                                              + "Descripción (" + actividades.get(i).getDescripcion() + ")." 
                                              + "Precio base al mes (" + actividades.get(i).getPrecioBaseMes() + ").");
                            
                            Thread.sleep(1000);
                        }
                        
                        tr8.commit();
                    }
                    catch(Exception e)
                    {
                        tr8.rollback();
                        System.out.println( "Se ha producido un error al extraer los datos de las actividades: " + e.getMessage() );
                    }
                    finally
                    {
                        if( sesion8 != null && sesion8.isOpen() )
                        {
                            sesion8.close();
                        }
                    }
                    
                    break;
                    
                case 9:
                    
                    Session sesion9 = sessionFactory.openSession();
                    Transaction tr9 = sesion9.beginTransaction();
                    
                    try
                    {
                        Scanner scan1 = new Scanner(System.in);
                        
                        System.out.print("Introduce la categoria de los clientes que quieras buscar: ");
                        
                        String categoria = scan1.nextLine();
                        
                        Query query = sesion9.createNamedQuery("Socio.findByCategoria", Socio.class);
                        query.setParameter("categoria", categoria.charAt(0) );
                        
                        List<Socio> socios = query.getResultList();
                        
                        for(int i = 0; i < socios.size(); i++) 
                        {
                            System.out.println( "\nSocio " + socios.get(i).getNumeroSocio() + ":\n"
                                              + "Nombre(" + socios.get(i).getNombre() + ")\n"
                                              + "DNI(" + socios.get(i).getDni() + ")\n"
                                              + "Telefono(" + socios.get(i).getTelefono() + ")\n"
                                              + "Categoria(" + categoria + ")\n"
                                              + "Actividades(" + socios.get(i).getActividades() + ")\n"
                                              + "Correo(" + socios.get(i).getCorreo() + ")\n"
                                              + "Fecha nacimiento(" + socios.get(i).getFechaNacimiento() + ")\n"
                                              + "Fecha de Entrada(" + socios.get(i).getFechaEntrada() + ")"
                                              );
                            
                            Thread.sleep(1000);
                        }
                        
                        tr9.commit();
                    }
                    catch(Exception e)
                    {
                        tr9.rollback();
                        System.out.println( "Se ha producido un error al extraer los datos de los socios: " + e.getMessage() );
                    }
                    finally
                    {
                        if( sesion9 != null && sesion9.isOpen() )
                        {
                            sesion9.close();
                        }
                    }
                    
                    break;
                
                case 10:
                    
                    Session sesion10 = sessionFactory.openSession();
                    Transaction tr10 = sesion10.beginTransaction();
                    
                    try
                    {
                        Scanner scan1 = new Scanner(System.in);
                        
                        System.out.print("Introduce la categoria de los clientes a mostrar: ");
                        
                        String categoria = scan1.nextLine();
                        
                        Query query = sesion10.createNamedQuery( "Socio.findByCategoriaSQL" , Socio.class );
                        query.setParameter( "categoria" , categoria );
                        
                        List<Socio> socios = query.getResultList();
                        
                        for(int i = 0; i < socios.size(); i++) 
                        {
                            System.out.println( "\nSocio " + socios.get(i).getNumeroSocio() + ":\n"
                                              + "Nombre(" + socios.get(i).getNombre() + ")\n"
                                              + "DNI(" + socios.get(i).getDni() + ")\n"
                                              + "Telefono(" + socios.get(i).getTelefono() + ")\n"
                                              + "Categoria(" + categoria + ")\n"
                                              + "Actividades(" + socios.get(i).getActividades() + ")\n"
                                              + "Correo(" + socios.get(i).getCorreo() + ")\n"
                                              + "Fecha nacimiento(" + socios.get(i).getFechaNacimiento() + ")\n"
                                              + "Fecha de Entrada(" + socios.get(i).getFechaEntrada() + ")"
                                              );
                            
                            Thread.sleep(1000);
                        }
                        
                        tr10.commit();
                    }
                    catch(Exception e)
                    {
                        tr10.rollback();
                        System.out.println( "Se ha producido un error al extraer los datos de los socios: " + e.getMessage() );
                    }
                    finally
                    {
                        if( sesion10 != null && sesion10.isOpen() )
                        {
                            sesion10.close();
                        }
                    }
                    
                    break;

                
                case 11:
                    
                    Session sesion11 = sessionFactory.openSession();
                    Transaction tr11 = sesion11.beginTransaction();
                    
                    try
                    {
                        Scanner scan1 = new Scanner(System.in);
                        
                        System.out.print("Introduce el numero de socio: ");
                        String numSocio = scan1.next();
                        
                        Socio socio = sesion11.find(Socio.class,numSocio);
                        
                        if(socio != null)
                        {
                            System.out.println("\nYa existe un socio con dicho numero de socio.");
                        }
                        else
                        {
                            System.out.print("Introduce el nombre del socio: ");
                            scan1.nextLine();
                            String nombre = scan1.nextLine();
                        
                            System.out.print("Introduce el dni del socio: ");
                            String dni = scan1.next();
                            
                            Query query = sesion11.createNativeQuery("SELECT * FROM SOCIO WHERE SOCIO.dni = :dni", Socio.class);
                            query.setParameter("dni", dni);
                            
                            List<Socio> socios = query.getResultList();
                            
                            if(socios.isEmpty())
                            {
                                System.out.print("Introduce la fecha de entrada: ");
                                String fechaEntrada = scan1.next();
                        
                                System.out.print("Introduce la categoria del socio: ");
                                Character categoria = scan1.next().charAt(0);
                            
                                socio = new Socio(numSocio,nombre,dni,fechaEntrada,categoria);
                                sesion11.persist(socio);
                            }
                            else
                            {
                                System.out.println("\nYa existe un socio con dicho dni.");
                            }
                        }
                        
                        tr11.commit();
                    }
                    catch(Exception e)
                    {
                        tr11.rollback();
                        System.out.println( "\nSe ha producido un error al introducir el nuevo socio: " + e.getMessage() );
                    }
                    finally
                    {
                        if( sesion11 != null && sesion11.isOpen() )
                        {
                            sesion11.close();
                        }
                    }
                    
                    break;
                
                case 12:
                    
                    Session sesion12 = sessionFactory.openSession();
                    Transaction tr12 = sesion12.beginTransaction();
                    
                    try
                    {
                        Scanner scan1 = new Scanner(System.in);
                        
                        System.out.print("Introduce el dni del socio que desees eliminar: ");
                        String dni = scan1.next();
                        
                        Query query = sesion12.createNativeQuery("SELECT * FROM SOCIO WHERE SOCIO.dni = :dni", Socio.class);
                        query.setParameter("dni", dni);
                        
                        List<Socio> socios = query.getResultList();
                        
                        if( socios != null)
                        {
                            for(int i = 0; i < socios.size(); i++)
                            {
                                Socio socio = socios.get(i);
                                sesion12.remove(socio);
                            }
                        }
                        else
                        {
                            System.out.println("Dicho socio no existe dentro de nuestra base de datos.");
                        }
                        
                        tr12.commit();
                    }
                    catch(Exception e)
                    {
                        tr12.rollback();
                        System.out.println("\nSe ha producido un error al eliminar al socio de la base de datos: " + e.getMessage());
                    }
                    finally
                    {
                        if( sesion12 != null && sesion12.isOpen() )
                        {
                            sesion12.close();
                        }
                    }
                            
                    break;
                 
                case 13:
                    
                    Session sesion13 = sessionFactory.openSession();
                    Transaction tr13 = sesion13.beginTransaction();
                    
                    try
                    {
                        Scanner scan1 = new Scanner(System.in);
                        
                        System.out.print("Introduce el dni del monitor cuyas actividades quieres mostrar: ");
                        String dni = scan1.next();
                        
                        Query query = sesion13.createNamedQuery("SELECT * FROM MONITOR WHERE MONITOR.dni = :dni", Monitor.class);
                        query.setParameter("dni", dni);
                        
                        List<Monitor> monitores = query.getResultList();
                        
                        if(monitores != null)
                        {
                            for(int i = 0; i < monitores.size(); i++)
                            {
                                Object[] actividades = monitores.get(i).getActividades().toArray();
                            
                                for(int j = 0; j < actividades.length; j++)
                                {
                                    Actividad actividad = (Actividad) actividades[j];
                                    
                                    System.out.println( "Id: " + actividad.getIdActividad() + "\n" + 
                                                        "Nombre: " + actividad.getNombre() + "\n" +
                                                        "Descripcion: " + actividad.getDescripcion() + "\n" +
                                                        "Monitor: " + actividad.getMonitorResponsable() + "\n" +
                                                        "Precio base: " + actividad.getPrecioBaseMes()+ "\n" +
                                                        "Dia: " + actividad.getDia() + "\n" +
                                                        "Hora: " + actividad.getHora()
                                                       );
                                }
                            }
                        }
                        else
                        {
                            System.out.println("No existe ningun monitor con dicho dni.");
                        }
                        
                        tr13.commit();
                    }
                    catch(Exception e)
                    {
                        tr13.rollback();
                        System.out.println("Se ha producido un error al extraer la información del monitor de la base de datos: " + e.getMessage());
                    }
                    finally
                    {
                        if( sesion13 != null && sesion13.isOpen() )
                        {
                            sesion13.close();
                        }
                    }
                            
                    break;
                
                case 14:
                    
                    Session sesion14 = sessionFactory.openSession();
                    Transaction tr14 = sesion14.beginTransaction();
                    
                    try
                    {
                        Scanner scan1 = new Scanner(System.in);
                        
                        System.out.print("Introduce el dni del socio cuyas actividades quieras conocer: ");
                        String dni = scan1.next();
                        
                        Query query = sesion14.createNamedQuery("Socio.findByDni", Socio.class);
                        query.setParameter("dni", dni);
                        
                        List<Socio> socios = query.getResultList();
                        
                        if(socios != null)
                        {
                            for(int i = 0; i < socios.size(); i++)
                            {
                                Socio socio = socios.get(i);
                                Object[] actividades = socio.getActividades().toArray();
                            
                                for(int j = 0; j < actividades.length; j++)
                                {
                                    Actividad actividad = (Actividad) actividades[j];
                                
                                    System.out.println( "Id: " + actividad.getIdActividad() + "\n" +
                                                        "Nombre: " + actividad.getNombre() + "\n" +
                                                        "Descripcion: " + actividad.getDescripcion() + "\n" +
                                                        "Monitor: " + actividad.getMonitorResponsable() + "\n" +
                                                        "Precio base: " + actividad.getPrecioBaseMes() + "\n" +
                                                        "Dia: " + actividad.getDia() + "\n" +
                                                        "Hora: " + actividad.getHora()
                                                        );
                                }
                            }
                        }
                        else
                        {
                            System.out.println("No existe ningún socio con dicho dni.");
                        }
                        
                        tr14.commit();
                    }
                    catch(Exception e)
                    {
                        tr14.rollback();
                        System.out.println("");
                    }
                    finally
                    {
                        if( sesion14 != null && sesion14.isOpen() )
                        {
                            sesion14.close();
                        }
                    }
                            
                    break;
                
                case 15:
                    
                    Session sesion15 = sessionFactory.openSession();
                    Transaction tr15 = sesion15.beginTransaction();
                    
                    try
                    {
                        Scanner scan1 = new Scanner(System.in);

                        System.out.print("Introduce el nombre de la actividad cuyos socios quieres conocer: ");
                        String nombreActividad = scan1.next();
                        
                        Query query = sesion15.createNativeQuery("SELECT * FROM ACTIVIDAD WHERE ACTIVIDAD.nombre = :nombreActividad", Actividad.class);
                        query.setParameter("nombreActividad",nombreActividad);
                        
                        List<Actividad> actividades = query.getResultList();
                        
                        if(actividades != null)
                        {
                            for(int i = 0; i < actividades.size(); i++)
                            {
                                Object[] socios = actividades.get(i).getSocios().toArray();
                        
                                for(int j = 0; j < socios.length; j++)
                                {
                                    Socio socio = (Socio) socios[j];
                            
                                    System.out.println( "Socio numero: " + socio.getNumeroSocio() + "\n" +
                                                        "Nombre: " + socio.getNombre() + "\n" +
                                                        "Dni: " + socio.getDni() + "\n" +
                                                        "Fecha Nacimiento: " + socio.getFechaNacimiento() + "\n" +
                                                        "Telefono: " + socio.getTelefono() + "\n" +
                                                        "Correo: " + socio.getCorreo() + "\n" +
                                                        "Fecha entrada: " + socio.getFechaEntrada() + "\n"
                                                       );
                                }
                            }
                        }
                        else
                        {
                            System.out.println("No existe ninguna actividad ");
                        }
                        
                        tr15.commit();
                    }
                    catch( Exception e )
                    {
                        System.out.println("Se ha producido un error al extraer los datos de los socios de dicha actividad: " + e.getMessage() );
                    }
                    finally
                    {
                        if( sesion15 != null && !sesion15.isOpen() )
                        {
                            sesion15.close();
                        }
                    }
                            
                    break;
                
                case 16:
                    
                    Session sesion16 = sessionFactory.openSession();
                    Transaction tr16 = sesion16.beginTransaction();
                    
                    try
                    {
                        Scanner scan1 = new Scanner(System.in);
                        
                        System.out.print("Introduce el codigo del socio: ");
                        String codSocio = scan1.next();
                        
                        Socio socio = sesion16.find(Socio.class,codSocio);
                        
                        if( socio != null )
                        {
                            System.out.print("Introduce el codigo de la actividad: ");
                            String codActividad = scan1.next();
                        
                            Actividad actividad = sesion16.find(Actividad.class, codActividad);
                            
                            if( actividad != null )
                            {
                                Query query = sesion16.createNativeQuery("SELECT * FROM REALIZA WHERE REALIZA.idActividad = :codActividad AND REALIZA.numeroSocio = :codSocio", Object.class);
                                query.setParameter("codActividad",codActividad);
                                query.setParameter("codSocio",codSocio);
                                
                                List<Object[]> objetos = query.getResultList();
                                
                                if( objetos.isEmpty() )
                                {
                                    actividad.altaSocio(socio);
                                }
                                else
                                {
                                    System.out.println("Dicho socio ya esta asignado a dicha actividad.");
                                }
                            }
                            else
                            {
                                System.out.println("No existe ninguna actividad con dicho código");
                            }
                        }
                        else
                        {
                            System.out.println("No existe ningún socio con dicho codigo.");
                        }
                        
                        tr16.commit();
                    }
                    catch(Exception e)
                    {
                        tr16.rollback();
                        System.out.println("");
                    }
                    finally
                    {
                        if( sesion16 != null && sesion16.isOpen() )
                        {
                            sesion16.close();
                        }
                    }
                            
                    break;    
                
                case 17:
                    
                    Session sesion17 = sessionFactory.openSession();
                    Transaction tr17 = sesion17.beginTransaction();
                    
                    try
                    {
                        Scanner scan1 = new Scanner(System.in);
                        
                        System.out.print("Introduce el codigo del usuario que deseas dar de baja: ");
                        String codSocio = scan1.next();
                        
                        Socio socio = sesion17.find(Socio.class, codSocio);
                        
                        if( socio != null )
                        {
                            System.out.println("Introduce el código de la actividad de la cual quieres darlo de baja: ");
                            String codActividad = scan1.next();
                            
                            Actividad actividad = sesion17.find(Actividad.class, codActividad);
                            
                            if( actividad != null )
                            {
                                Query query = sesion17.createNativeQuery("SELECT * FROM REALIZA WHERE REALIZA.idActividad = :codActividad AND REALIZA.numeroSocio = :codSocio", Object.class);
                                query.setParameter("codActividad", codActividad);
                                query.setParameter("codSocio", codSocio);
                                
                                List<Object[]> objetos = query.getResultList();
                                
                                if( !objetos.isEmpty() )
                                {
                                    actividad.bajaSocio(socio);
                                }
                                else
                                {
                                    System.out.println("Dicho socio no realiza dicha actividad.");
                                }
                            }
                            else
                            {
                                System.out.println("No existe ninguna actividad con dicho codigo.");
                            }
                        }
                        else
                        {
                            System.out.println("No existe ningun socio con dicho codigo.");
                        }
                        
                        tr17.commit();
                    }
                    catch(Exception e)
                    {
                        tr17.rollback();
                        System.out.println("");
                    }
                    finally
                    {
                        if( sesion17 != null && sesion17.isOpen() )
                        {
                            sesion17.close();
                        }
                    }
                            
                    break;    
                
                case 18:
                    
                    Session sesion18 = sessionFactory.openSession();
                    Transaction tr18 = sesion18.beginTransaction();
                    
                    try
                    {
                        Scanner scan1 = new Scanner(System.in);
                        
                        String dni = scan1.next();
                        
                        Query query = sesion18.createNativeQuery("SELECT * FROM MONITOR WHERE MONITOR.dni = :dni", Monitor.class);
                        query.setParameter("dni", dni);
                        
                        List<Monitor> monitores = query.getResultList();
                        
                        if( !monitores.isEmpty() )
                        {
                            for(int i = 0; i < monitores.size(); i++)
                            {
                                Object[] actividades = monitores.get(i).getActividades().toArray();
                                
                                if( actividades != null )
                                {
                                    for(int j = 0; j < actividades.length; j++)
                                    {
                                        Actividad actividad = (Actividad) actividades[j];
                                    
                                        System.out.println( "Actividad: " + actividad.getNombre() + "\n"
                                                          + "Horario: " + actividad.getHora());
                                    }
                                }
                                else
                                {
                                    System.out.println("El monitor " + monitores.get(i).getNombre() + " no es responsable de ninguna actividad.");
                                }
                            }
                        }
                        else
                        {
                            System.out.println("No existe ningun monitor con dicho dni en la base de datos.");
                        }
                        
                        tr18.commit();
                    }
                    catch(Exception e)
                    {
                        tr18.rollback();
                        System.out.println("");
                    }
                    finally
                    {
                        if( sesion18 != null && sesion18.isOpen() )
                        {
                            sesion18.close();
                        }
                    }
                            
                    break;
                
                case 19:
                    
                    Session sesion19 = sessionFactory.openSession();
                    Transaction tr19 = sesion19.beginTransaction();
                    
                    try
                    {
                        Scanner scan1 = new Scanner(System.in);
                        
                        System.out.print("Introduce el codigo del socio cuya cuota quieras mostrar: ");
                        String codSocio = scan1.next();
                        
                        Socio socio = sesion19.find(Socio.class, codSocio);
                        
                        if( socio != null )
                        {
                            Object[] actividades = socio.getActividades().toArray();
                            
                            if( actividades != null )
                            {
                                System.out.println("Socio: " + socio.getNombre());
                                
                                for(int i = 0; i < actividades.length; i++)
                                {
                                    Actividad actividad = (Actividad) actividades[i];
                                    
                                    System.out.println( "Acticidad: " + actividad.getNombre() + "\n"
                                                      + "Cuota: " + actividad.getPrecioBaseMes()
                                                       );
                                }
                            }
                            else
                            {
                                System.out.println("Dicho socio no esta dado de alta en ninguna actividad.");
                            }
                        }
                        else
                        {
                            System.out.println("No existe ningun socio con dicho codigo.");
                        }
                        
                        tr19.commit();
                    }
                    catch(Exception e)
                    {
                        tr19.rollback();
                        System.out.println("");
                    }
                    finally
                    {
                        if( sesion19 != null && sesion19.isOpen() )
                        {
                            sesion19.close();
                        }
                    }
                            
                    break;
                
                case 20:
                    
                    Session sesion20 = sessionFactory.openSession();
                    Transaction tr20 = sesion20.beginTransaction();
                    
                    try
                    {
                        Scanner scan1 = new Scanner(System.in);
                        
                        System.out.print("Introduce la edad por la cual quieras filtrar los socios: ");
                        int edad = scan1.nextInt();
                        
                        Query query = sesion20.createNativeQuery("SELECT * FROM SOCIO", Socio.class);
                        
                        List<Socio> socios = query.getResultList();
                        
                        for(int i = 0; i < socios.size(); i++)
                        {
                            int edadSocio = 2025 - Integer.parseInt(socios.get(i).getFechaNacimiento().split("/")[2]);
                            
                            if( edad < edadSocio)
                            {
                                System.out.println( "Numero socio: " + socios.get(i).getNumeroSocio() + "\n"
                                                  + "Nombre: " + socios.get(i).getNombre()
                                                   );
                            }
                        }
                        
                        tr20.commit();
                    }
                    catch(Exception e)
                    {
                        tr20.rollback();
                        System.out.println("");
                    }
                    finally
                    {
                        if( sesion20 != null && sesion20.isOpen() )
                        {
                            sesion20.close();
                        }
                    }
                            
                    break;
                    
                case 21:
                    
                    finish = true;
                    
                    break;
                    
                default:
                    
                    System.out.println("\nDicha opcion no es valida.");
                    
                    break;
            }
        }while(!finish);
    }
}
