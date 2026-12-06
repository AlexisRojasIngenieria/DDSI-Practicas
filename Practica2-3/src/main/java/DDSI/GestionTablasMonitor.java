/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DDSI;

import Modelo.Monitor;
import Vista.VistaMonitor;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;

/**
 * Clase encargada de la gestión de la tabla de monitores en la vista. 
 * Proporciona métodos estáticos para inicializar, configurar, rellenar y vaciar
 * la tabla que muestra la información de los monitores.
 *
 * @author Alexis
 */
public class GestionTablasMonitor
{
    private static DefaultTableModel modeloTablaMonitores;
    
    /**
     * Inicializa la tabla de monitores asignándole un modelo no editable.
     *
     * @param vistaMonitor: Vista que contiene la tabla de monitores.
     */
    public static void inicializarTablaMonitores( VistaMonitor vistaMonitor )
    {
        modeloTablaMonitores = new DefaultTableModel()
        {
            @Override
            public boolean isCellEditable( int row , int column )
            {
                return false;
            }
        };
        
        vistaMonitor.tablaMonitores.setModel( modeloTablaMonitores );
    }
    
    /**
     * Configura el aspecto visual de la tabla de monitores. Define las 
     * columnas, sus anchos, y deshabilita la reordenación y redimensionado del 
     * encabezado. También habilita la ordenación automática por columnas.
     *
     * @param vistaMonitor: Vista que contiene la tabla de monitores.
     */
    public static void dibujarTablaMonitores( VistaMonitor vistaMonitor )
    {
        String[] columnas = { "Codigo" , "Nombre" , "DNI" , "Telefono" , "Correo" , "Fecha Incorporacion" , "Nick" };
        modeloTablaMonitores.setColumnIdentifiers( columnas );
        
        JTable t = vistaMonitor.tablaMonitores;
        t.setAutoResizeMode( JTable.AUTO_RESIZE_ALL_COLUMNS );
        t.getTableHeader().setResizingAllowed( false );
        t.getTableHeader().setReorderingAllowed( false );
        t.setAutoCreateRowSorter( true );
        
        int[] anchuras = { 60 , 300 , 100 , 100 , 270 , 150 , 100 };
        
        TableColumnModel modeloColumna = t.getColumnModel();
        
        for(int i = 0; i < anchuras.length; i++)
        {
            TableColumn columna = modeloColumna.getColumn(i);
            columna.setMinWidth( anchuras[i] );
            columna.setPreferredWidth(anchuras[i] );
        }
    }
    
    /**
     * Rellena la tabla de monitores con los datos proporcionados.
     *
     * @param monitores: Lista de objetos a mostrar en la tabla.
     */
    public static void rellenarTablaMonitores( List<Monitor> monitores )
    {
        Object[] fila = new Object[7];
        
        for(int i = 0; i < monitores.size(); i++)
        {
            fila[0] = monitores.get(i).getCodMonitor() ;
            fila[1] = monitores.get(i).getNombre();
            fila[2] = monitores.get(i).getDni();
            fila[3] = monitores.get(i).getTelefono();
            fila[4] = monitores.get(i).getCorreo();
            fila[5] = monitores.get(i).getFechaEntrada();
            fila[6] = monitores.get(i).getNick();
         
            modeloTablaMonitores.addRow( fila );
        }
    }
    
    /**
     * Elimina todas las filas de la tabla de monitores, dejando el modelo 
     * vacío.
     */
    public static void vaciarTablaMonitores()
    {
        modeloTablaMonitores.setRowCount( 0 );
    }
}
