/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DDSI;

import Modelo.Actividad;
import Vista.VistaInfoInscripciones;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;

/**
 * Clase encargada de la gestión de la tabla de actividades en la vista.
 *
 * @author Alexis
 */
public class GestionTablasInfoInscripciones
{
    private static DefaultTableModel modeloTablaActividades;
    
    /**
     * Inicializa la tabla de actividades asociándole un modelo no editable.
     *
     * @param vistaInfoInscripciones
     */
    public static void inicializarTablaActividades( VistaInfoInscripciones vistaInfoInscripciones )
    {
        modeloTablaActividades = new DefaultTableModel()
        {
            @Override
            public boolean isCellEditable( int row , int column )
            {
                return false;
            }
        };
        
        vistaInfoInscripciones.tablaInfoInscripciones.setModel( modeloTablaActividades );
    }
    
    /**
     * Configura visualmente la tabla de actividades. Define las columnas, 
     * anchos, comportamiento del encabezado y habilita la ordenación 
     * automática.
     *
     * @param vistaInfoInscripciones
     */
    public static void dibujarTablaActividades( VistaInfoInscripciones vistaInfoInscripciones )
    {
        String[] columnas = { "Nombre" , "Dia" , "Hora" , "Precio" };
        modeloTablaActividades.setColumnIdentifiers( columnas );
        
        JTable t = vistaInfoInscripciones.tablaInfoInscripciones;
        t.setAutoResizeMode( JTable.AUTO_RESIZE_ALL_COLUMNS );
        t.getTableHeader().setResizingAllowed( false );
        t.getTableHeader().setReorderingAllowed( false );
        t.setAutoCreateRowSorter( true );
        
        int[] anchuras = { 50 , 50 , 50 , 50 };
        
        TableColumnModel modeloColumna = t.getColumnModel();
        
        for(int i = 0; i < anchuras.length; i++)
        {
            TableColumn columna = modeloColumna.getColumn(i);
            columna.setMinWidth( anchuras[i] );
            columna.setPreferredWidth(anchuras[i] );
        }
    }
    
    /**
     * Rellena la tabla de actividades con los datos proporcionados.
     *
     * @param actividades: Lista de objetos a mostrar en la tabla.
     */
    public static void rellenarTablaActividades( List<Actividad> actividades )
    {
        Object[] fila = new Object[4];
        
        for(int i = 0; i < actividades.size(); i++)
        {
            fila[0] = actividades.get(i).getNombre();
            fila[1] = actividades.get(i).getDia();
            fila[2] = actividades.get(i).getHora();
            fila[3] = actividades.get(i).getPrecioBaseMes();
         
            modeloTablaActividades.addRow( fila );
        }
    }
    
    /**
     * Elimina todas las filas de la tabla de actividades, dejando el modelo vacío.
     */
    public static void vaciarTablaActividades()
    {
        modeloTablaActividades.setRowCount( 0 );
    }
}
