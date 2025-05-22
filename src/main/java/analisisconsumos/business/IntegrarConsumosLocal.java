/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.business;

public interface IntegrarConsumosLocal {

    public java.lang.String ejecutaIntegracionTotfac() throws java.sql.SQLException;

    public java.lang.String ejecutarIntegracionTotfac(java.lang.String desctinoLocalCopia, java.lang.String nomjob) throws java.sql.SQLException;

    public java.lang.String procesarTotfac(java.lang.String log_user) throws java.lang.Exception;

    
    
}
