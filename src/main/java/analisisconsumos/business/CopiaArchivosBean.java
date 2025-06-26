/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.business;

import java.io.File;

import helper.Archivo;

public class CopiaArchivosBean implements CopiaArchivosLocal {
    
    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method" or "Web Service > Add Operation")

    @Override
    public String copiaArchivoTotfac( File origen, File  destino) throws Exception{
        String ban = "bien";
        try{
            File directorio_destino = new File( destino.getAbsolutePath());
            if( !directorio_destino.exists()){
                 directorio_destino.mkdirs();//Creamos el directorio.
             }
            ////            
            File destino_copia;
            if( ban.trim().equalsIgnoreCase("bien") ){                
                destino_copia = new File(destino.getAbsolutePath() + "TOTFAC"+"1.DBF");
                //Eliminar el archivo en el destino
                if( destino.exists() ){
                    if(destino.delete()){
                        ////
                    }
                }
                if( destino_copia.exists() ){
                    if(destino_copia.delete()){
                        ////
                    }
                }
                //Copiar
                Archivo.copiarArchivos(origen, destino);
                ban = "bien";
            }
        }catch( Exception ex ){
            ban =  ex.getMessage();
            throw ex;
        }
        ////
        return ban;
    }

}
