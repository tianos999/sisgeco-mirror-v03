/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

import com.svcon.jdbf.DBFReader;
import com.svcon.jdbf.JDBFException;

/**
 *
 * @author jacosta
 */
public class ReadDBF {

    public ReadDBF(DBFReader dbfr) {
        this.dbfr = dbfr;
    }
    
    public synchronized  Object[] getNextRegistro(){        
        try {            
            if(!hasNextRegistro()) {return null;}    
            return dbfr.nextRecord();
        } catch (JDBFException ex) {
            
            return null;
        }
    }

    public synchronized boolean hasNextRegistro(){
        return dbfr.hasNextRecord();
    }

    public synchronized  void cerrar(){
        try {
            if(dbfr!=null){
                dbfr.close();
            }
        } catch (JDBFException ex) {
            
        }
    }
    private DBFReader dbfr;
}
