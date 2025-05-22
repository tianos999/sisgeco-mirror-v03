/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package helper;


import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.swing.JFileChooser;


/**
 *
 * @author vanessa
 */
public class Archivo {

    public static String pedirNombreArchivo(){
        String ruta = "";
        File file = null;
        JFileChooser fileChooser = new JFileChooser();
            int seleccion = fileChooser.showSaveDialog(null);
            if (seleccion == JFileChooser.APPROVE_OPTION) {
                file = fileChooser.getSelectedFile();
                ruta = file.getPath()+".";
            } else {
                //MensajesDialogo.mensajeInformacion("Cancelado por el Usuario");
                ruta = "";
            }
        return ruta;
    }  

    public static void  eliminarArchivos( String ruta ){
        File file = null;        
        file = new File(  ruta );
        //
        if( file.exists() ){
            if(file.delete()){
                //
                file = null;
            }
        }
    }

    public static void  eliminarArchivos( File file ){
        //
        if( file.exists() ){
            if(file.delete()){
                //
                file = null;
            }
        }
    }

    public static void copiarArchivos(File src, File dst) throws IOException {
        InputStream in = new FileInputStream(src);
        OutputStream out = new FileOutputStream(dst);

        byte[] buf = new byte[1024];
        int len;
        while ((len = in.read(buf)) > 0) {
            out.write(buf, 0, len);
        }
        in.close();
        out.close();
    }

    public static void ejecutarExePrograma(String ruta){
        Runtime aplicacion = Runtime.getRuntime();
        try{
//            aplicacion.exec("C:/Windows/EXPLORER.EXE");
//            aplicacion.exec("C:/Windows/System32/NOTEPAD.EXE");
            aplicacion.exec( ruta );
        }
        catch(Exception e){
            
        }
    }

    public static void ejecutarExplorer(String ruta){
        try{
            //Runtime runInstance = Runtime.getRuntime();
//            runInstance .exec("C:\\Archivos de programa\\Internet Explorer\\iexplore.exe");
            //runInstance .exec("C:\\explorer.exe");
             Runtime.getRuntime().exec(new String [] { "rundll32", "url.dll,FileProtocolHandler", ruta });
        }
        catch(Exception e){
            
        }
    }
}
