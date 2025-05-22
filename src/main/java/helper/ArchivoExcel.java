/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package helper;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import jxl.Workbook;
import jxl.write.Label;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author Vanessa
 */
public class ArchivoExcel {

    public ArchivoExcel() {

    }

    public static void escribirExcel( ArrayList dat, File file ){
        WritableWorkbook workbook = null;
        try{
            workbook = Workbook.createWorkbook( file );
            WritableSheet sheet = workbook.createSheet("Hoja 1", 0);
            int nfila = dat.size();
            int ncol = ( ( ArrayList ) dat.get(0) ).size();
            for( int i = 0; i < nfila; i++ ){
                if( i <=  65535){
                    for( int j = 0; j < ncol; j++ ){
                        //
                        Label label = new Label( j, i, ( ( ArrayList )dat.get(i) ).get(j).toString() );
                        sheet.addCell(label);
                    }
                }else{
                    new Exception("El maximo n&uacute;mero(65535) de filas permitido en una hoja de calculo ha sido excedido");
                }
            }
            workbook.write();
            workbook.close();
        }catch( Exception e ){
            verlog.warn(e.toString(),e);
            return;
        }
    }

    public static void escribirExcel( List dat, File file ) throws Exception{
        WritableWorkbook workbook = null;
        //
        try{
            workbook = Workbook.createWorkbook( file );
            WritableSheet sheet = workbook.createSheet("Hoja 1", 0);
            int nfila = dat.size();
             int ncol = ( (List) dat.get(0) ).size();
            for( int i = 0; i < nfila; i++ ){
                if( i <=  65535){
                    for( int j = 0; j < ncol; j++ ){
                        Object o = ( ( List )dat.get(i) ).get(j);
                        if(o == null ){
                            o = "";
                        }
                        Label label = new Label( j, i, o.toString() );
                        sheet.addCell(label);
                    }
                }else{
                    new Exception("El maximo n&uacute;mero(65535) de filas permitido en una hoja de calculo ha sido excedido");
                }
            }
             //
            workbook.write();
            workbook.close();
        }catch( Exception e ){
            verlog.warn(e.toString(),e);
            throw e;
        }
    }

    public static void escribirExcel( List dat, String ruta ) throws Exception{
        File file = new File(ruta + "xls");
        WritableWorkbook workbook = null;
        //
        try{
            workbook = Workbook.createWorkbook( file );
            WritableSheet sheet = workbook.createSheet("Hoja 1", 0);
            int nfila = dat.size();
             int ncol = ( (List) dat.get(0) ).size();
            for( int i = 0; i < nfila; i++ ){
                if( i <=  65535){
                    for( int j = 0; j < ncol; j++ ){
                        Object o = ( ( List )dat.get(i) ).get(j);
                        if(o == null ){
                            o = "";
                        }
                        Label label = new Label( j, i, o.toString() );
                        sheet.addCell(label);
                    }
                }else{
                    new Exception("El maximo n&uacute;mero(65535) de filas permitido en una hoja de calculo ha sido excedido");
                }
            }
             //
            workbook.write();
            workbook.close();
        }catch( Exception e ){
            verlog.warn(e.toString(),e);
            throw e;
        }
    }
    
  private static Logger verlog = LoggerFactory.getLogger(ArchivoExcel.class);
}
