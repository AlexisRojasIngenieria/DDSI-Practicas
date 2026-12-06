/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DDSI;

import Modelo.Socio;
import Vista.VistaSocio;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;

/**
 * Clase encargada de la gestión de la tabla de socios en la vista. Proporciona 
 * métodos estáticos para inicializar, configurar, rellenar y vaciar la tabla 
 * que muestra la información de los socios.
 * 
 * @author Alexis
 */
public class GestionTablasSocios
{
    private static DefaultTableModel modeloTablaSocios;
    
    /**
     * Inicializa la tabla de socios asignándole un modelo no editable.
     *
     * @param vistaSocio: Vista que contiene la tabla de socios.
     */
    public static void inicializarTablaSocios( VistaSocio vistaSocio )
    {
        modeloTablaSocios = new DefaultTableModel()
        {
            @Override
            public boolean isCellEditable( int row , int column )
            {
                return false;
            }
        };
        
        vistaSocio.tablaSocios.setModel( modeloTablaSocios );
    }
    
    /**
     * Configura el aspecto visual de la tabla de socios. Define las columnas, 
     * sus anchos, y deshabilita la reordenación y el redimensionado del 
     * encabezado. También habilita la ordenación automática por columnas. 
     *
     * @param vistaSocio: Vista que contiene la tabla de socios.
     */
    public static void dibujarTablaSocios( VistaSocio vistaSocio )
    {
        String[] columnas = { "Numero Socio" , "Nombre" , "DNI" , "Telefono" , "Correo" , "Fecha Entrada" , "Fecha de Nacimiento" , "Categoria" };
        modeloTablaSocios.setColumnIdentifiers( columnas );
        
        JTable t = vistaSocio.tablaSocios;
        t.setAutoResizeMode( JTable.AUTO_RESIZE_ALL_COLUMNS );
        t.getTableHeader().setResizingAllowed( false );
        t.getTableHeader().setReorderingAllowed( false );
        t.setAutoCreateRowSorter( true );
        
        int[] anchuras = { 90 , 200 , 100 , 100 , 200 , 100 , 100 , 100 };
        
        TableColumnModel modeloColumna = t.getColumnModel();
        
        for(int i = 0; i < anchuras.length; i++)
        {
            TableColumn columna = modeloColumna.getColumn(i);
            columna.setMinWidth( anchuras[i] );
            columna.setPreferredWidth( anchuras[i] );
        }
    }
    
    /**
     * Rellena la tabla de socios con los datos proporcionados.
     *
     * @param socios: Lista de objetos que se mostrarán en la tabla.
     */
    public static void rellenarTablaSocios( List<Socio> socios )
    {
        Object[] fila = new Object[8];
        
        for(int i = 0; i < socios.size(); i++)
        {
            fila[0] = socios.get(i).getNumeroSocio();
            fila[1] = socios.get(i).getNombre();
            fila[2] = socios.get(i).getDni();
            fila[3] = socios.get(i).getTelefono();
            fila[4] = socios.get(i).getCorreo();
            fila[5] = socios.get(i).getFechaEntrada();
            fila[6] = socios.get(i).getFechaNacimiento();
            fila[7] = socios.get(i).getCategoria();
         
            modeloTablaSocios.addRow( fila );
        }
    }
    
    /**
     * Elimina todas las filas de la tabla de socios, dejando el modelo 
     * completamente vacío.
     */
    public static void vaciarTablaSocios()
    {
        modeloTablaSocios.setRowCount( 0 );
    }
}
