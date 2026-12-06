/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import java.awt.Component;
import javax.swing.JOptionPane;

/**
 * Clase de utilidad para mostrar mensajes y cuadros de diálogo en la aplicación.
 * 
 * Proporciona métodos para mostrar mensajes informativos, de advertencia o de error,
 * así como diálogos de confirmación con botones de opción.
 * 
 * Autor: Alexis
 */
public class VistaMensajes
{
    /**
     * Muestra un mensaje emergente con el tipo especificado.
     *
     * @param parent Componente padre sobre el que se centra el diálogo. Puede ser null.
     * @param message Mensaje a mostrar, puede ser String u objeto.
     * @param title Título del cuadro de diálogo.
     * @param messageType Tipo de mensaje: "error", "info" o "warning". Si no coincide, se mostrará advertencia por defecto.
     */
    public void panelMensaje( Component parent , Object message , String title , String messageType )
    {
        int tipoMensaje;
        
        switch( messageType )
        {
            case "error":
                
                tipoMensaje = JOptionPane.ERROR_MESSAGE;
                
                break;
                
            case "info":
                
                tipoMensaje = JOptionPane.INFORMATION_MESSAGE;
                
                break;
            
            case "warning":
                
                tipoMensaje = JOptionPane.WARNING_MESSAGE;
                
                break;
            default:
                
                tipoMensaje = JOptionPane.WARNING_MESSAGE;
                title = "El tipo de mensaje no coincide con ninguno de los actuales.";
                
                break;
        }
        
        JOptionPane.showMessageDialog( parent , message , title , tipoMensaje );
    }
    
    /**
     * Muestra un cuadro de diálogo de confirmación (Sí/No/Cancelar) con el tipo especificado.
     *
     * @param parent Componente padre sobre el que se centra el diálogo. Puede ser null.
     * @param message Mensaje a mostrar, puede ser String u objeto.
     * @param title Título del cuadro de diálogo.
     * @param messageType Tipo de mensaje: "error", "info" o "warning". Si no coincide, se mostrará advertencia por defecto.
     * @return int Valor indicando la opción seleccionada: JOptionPane.YES_OPTION, NO_OPTION o CANCEL_OPTION.
     */
    public int panelOpciones( Component parent , Object message , String title , String messageType )
    {
        int tipoMensaje;
        
        switch( messageType )
        {
            case "error":
                
                tipoMensaje = JOptionPane.ERROR_MESSAGE;
                
                break;
                
            case "info":
                
                tipoMensaje = JOptionPane.INFORMATION_MESSAGE;
                
                break;
            
            case "warning":
                
                tipoMensaje = JOptionPane.WARNING_MESSAGE;
                
                break;
            default:
                
                tipoMensaje = JOptionPane.WARNING_MESSAGE;
                title = "El tipo de mensaje no coincide con ninguno de los actuales.";
                
                break;
        }
        
        return JOptionPane.showConfirmDialog( parent , message , title , 2 , tipoMensaje );
    }
}
