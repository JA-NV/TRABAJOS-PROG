package Principal;

import javax.swing.JOptionPane;
/**
 *
 * @author User
 */
public class ProcesarDatos {
   
    
    private String matricula;
    private String nombre;
    private String apellidos;
    private String cuatri;
    private boolean datos = false;

    public void Capturardatos(String matricula, String nombre, String apellidos, String cuatri) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.cuatri = cuatri;
        this.datos = true;
    }
    
    public void Presentardatos() {
        if (!datos || matricula == null || nombre == null || apellidos == null ){
        JOptionPane.showMessageDialog(null,"No hay datos capturados. Primero complete los campos y capture", "Aviso", JOptionPane.WARNING_MESSAGE);
        return;
        }
        
String resumen = "Datos del participante\n" + "----------------\n" + "Matricula: " + (matricula) + "\n" + "Nombres: " + (nombre) + "\n"+ "Apellidos: " + (matricula) + "\n" + "Cuatrimestre: " + (cuatri != null ? cuatri : "N/A");
JOptionPane.showMessageDialog(null, resumen, "Informacion del Participante", JOptionPane.INFORMATION_MESSAGE);
}

  
    
}
