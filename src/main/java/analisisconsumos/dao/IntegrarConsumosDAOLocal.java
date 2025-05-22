/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.dao;



/**
 *
 * @author vanessa
 */

public interface IntegrarConsumosDAOLocal {

    public java.lang.String ejecutaIntegracionTotfac() throws java.sql.SQLException;

    public java.lang.String procesarTotfac(java.lang.String log_user) throws java.lang.Exception;

    
    
}
