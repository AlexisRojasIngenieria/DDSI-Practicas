/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DDSI;

import Modelo.Actividad;
import Vista.VistaActividad;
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
public class GestionTablasActividades
{
    private static DefaultTableModel modeloTablaActividades;
    
    /**
     * Inicializa la tabla de actividades asociándole un modelo no editable.
     *
     * @param vistaActividad: Vista que contiene la tabla de actividades
     */
    public static void inicializarTablaActividad( VistaActividad vistaActividad )
    {
        modeloTablaActividades = new DefaultTableModel()
        {
            @Override
            public boolean isCellEditable( int row , int column )
            {
                return false;
            }
        };
        
        vistaActividad.tablaActividades.setModel( modeloTablaActividades );
    }
    
    /**
     * Configura visualmente la tabla de actividades. Define las columnas, 
     * anchos, comportamiento del encabezado y habilita la ordenación 
     * automática.
     *
     * @param vistaActividad: Vista que contiene la tabla de actividades
     */
    public static void dibujarTablaActividades( VistaActividad vistaActividad )
    {
        String[] columnas = { "Id" , "Nombre" , "Descripcion" , "Monitor Responsable" , "Dia" , "Hora" , "Precio Base" };
        modeloTablaActividades.setColumnIdentifiers( columnas );
        
        JTable t = vistaActividad.tablaActividades;
        t.setAutoResizeMode( JTable.AUTO_RESIZE_ALL_COLUMNS );
        t.getTableHeader().setResizingAllowed( false );
        t.getTableHeader().setReorderingAllowed( false );
        t.setAutoCreateRowSorter( true );
        
        int[] anchuras = { 60 , 100 , 300 , 150 , 50 , 50 , 50 };
        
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
     * @param actividad: Lista de objetos a mostrar en la tabla.
     */
    public static void rellenarTablaActividades( List<Actividad> actividad )
    {
        Object[] fila = new Object[7];
        
        for(int i = 0; i < actividad.size(); i++)
        {
            fila[0] = actividad.get(i).getIdActividad();
            fila[1] = actividad.get(i).getNombre();
            fila[2] = actividad.get(i).getDescripcion();
            
            if( actividad.get(i).getMonitorResponsable() != null )
            {
                fila[3] = actividad.get(i).getMonitorResponsable().getNombre();
            }
            else
            {
                fila[3] = null;
            }
            
            fila[4] = actividad.get(i).getDia();
            fila[5] = actividad.get(i).getHora();
            fila[6] = actividad.get(i).getPrecioBaseMes();
         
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
