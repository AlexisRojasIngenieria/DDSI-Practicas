/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Config;

import org.hibernate.HibernateException;
 import org.hibernate.SessionFactory;
 import org.hibernate.boot.Metadata;
 import org.hibernate.boot.MetadataSources;
 import org.hibernate.boot.registry.StandardServiceRegistry;
 import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

/**
 *
 * @author Alexis
 */
 
 public class HibernateUtil
 {
    private static  SessionFactory sessionFactory;
    private static StandardServiceRegistry serviceRegistry; 
    
    public static SessionFactory buildSessionFactory( String user , String pass )
    {
        try
        {
            serviceRegistry = new StandardServiceRegistryBuilder()
            .configure( "hibernate.cfg.xml" )
            .applySetting( "hibernate.connection.username" , user )
            .applySetting( "hibernate.connection.password" , pass )
            .applySetting( "hibernate.connection.url" , "jdbc:mariadb://172.18.1.241:3306/" + user)
            .build();
            Metadata metadata = new MetadataSources(serviceRegistry).getMetadataBuilder().build();
            sessionFactory = metadata.getSessionFactoryBuilder().build();
                
            return sessionFactory;
        }
        catch( HibernateException e ) 
        {
            if( serviceRegistry != null )
            {
                StandardServiceRegistryBuilder.destroy(serviceRegistry); serviceRegistry = null;
            }
            
            sessionFactory = null;
            
            return null;
        }
    }
    
    public static SessionFactory getSessionFactory()
    {
        if( sessionFactory == null )
        {
            throw new IllegalStateException( "La SessionFactory aún no está inicializada. Debe llamar al método buildSessionFactory() primero.");
        }
        
        return sessionFactory;
    }
    
    public static void close()
    {
        try
        {
            if( sessionFactory != null && !sessionFactory.isClosed() )
            {
                sessionFactory.close();
            }
        }
        finally 
        {
            sessionFactory = null;
            if( serviceRegistry != null )
            {
                StandardServiceRegistryBuilder.destroy(serviceRegistry); 
                serviceRegistry = null;
            }
        }
    }
 }
