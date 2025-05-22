/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;
import java.io.File;
import java.util.ArrayList;
import jxl.Cell;
import jxl.Sheet;
import jxl.Workbook;
/**
 *
 * @author pablojesus
 */
public class Importar_Excel {
    
    public Importar_Excel( File f ){
        this.arch = f;
        this.ncols = -1;    //Damos valores predeterminados
        this.nfilas = -1;
    }
     
    
    
    public ArrayList getDatosHoja( int sheet ) throws Exception{
        ArrayList arrTemp = null;
        ArrayList filaTemp = null;        
        
        arrTemp = new ArrayList( 1 );
        Workbook wb = null;
        Sheet sh = null;
        Cell cel = null;
        
        try{
            wb = Workbook.getWorkbook( arch );            
        }catch( Exception er ){
            throw er;
        }        
        sh = wb.getSheet( sheet );
        
        if( this.nfilas == -1 ){    //Cuando no haya ingresado la cantidad de filas
            this.nfilas = sh.getRows(); //Obtengo n?mero de filas
        }
        
        if( this.ncols == -1 ){     //Cuando no haya ingresado la cantidad de columnas            
            this.ncols = sh.getColumns(); //Obtengo n?mero de columnas
        }
                       
        for( int i = 1; i < nfilas; i++ ){
            filaTemp = new ArrayList( 1 );
            for( int j = 0; j < ncols; j++ ){
                cel = sh.getCell( j, i );                
                filaTemp.add( cel.getContents() );
            }
            arrTemp.add( filaTemp );            
        }
                
        //Estableciendo las clases( Por defecto las he puesto como String ) y los valores de las cabeceras
        identificadores = new ArrayList( 1 );
        clases = new ArrayList( 1 );        
        
        for( int i = 0; i < ncols; i++ ){
            cel = sh.getCell( i, 0 );
            identificadores.add( cel.getContents() );
            try{
                clases.add( Class.forName( "java.lang.String" ) );
            }catch( Exception er ){
                throw er;
            }
        }        
        return arrTemp;
    }            
       
    public ArrayList getIdentificadores(){
        return this.identificadores;
    }
    
    public ArrayList getClases(){
        return this.clases;
    }
    
    public ArrayList getDatosInfo(){
        return this.datos;
    }    
    
    public int getHoja() {
        return hoja;
    }
    
    public void setNumFilas( int fil ){
        this.nfilas = fil;
    }
    
    public int getNumFilas(  ){
        return this.nfilas ;
    }
    
    public void setNumColumnas( int col ){
        this.ncols = col;
    }
    
    public void setNumHoja( int hoja ){
        this.hoja = hoja;
    }
    
    private File arch;    
    private int hoja;
    private int ncols;
    private int nfilas;
    
    private ArrayList identificadores;
    private ArrayList clases;
    private ArrayList datos;      

}