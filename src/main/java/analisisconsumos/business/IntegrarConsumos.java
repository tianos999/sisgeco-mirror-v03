/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.business;

import java.io.File;
import java.sql.SQLException;

import analisisconsumos.dao.ConsultarDAOLocal;
import analisisconsumos.dao.IntegrarConsumosDAOLocal;

public class IntegrarConsumos implements IntegrarConsumosLocal {
    
    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
    @Override
    public String  ejecutaIntegracionTotfac( ) throws SQLException{        
        return integrarConsumosDAOLocal.ejecutaIntegracionTotfac();
    }

    @Override
    public String  ejecutarIntegracionTotfac( String desctinoLocalCopia, String nomjob ) throws SQLException{
        String ban = "";
        try {
            boolean eje_job = false;
            //
            if(eje_job == false){
                //
                ban = integrarConsumosDAOLocal.ejecutaIntegracionTotfac();
                //
                //verifica si el archivo de copia existe despues de ejecutar el proyecto de integracion
                if (ban.trim().equalsIgnoreCase("bien")) {
                    //
                    boolean seguir = true;
                    File archivoCopia = new File(desctinoLocalCopia);
                    while (seguir) {
                        try {
                            if (archivoCopia.exists()) {
                                ////
                                    seguir = false;
                                    ban = "bien";
                            }
                        } catch (Exception ex) {
                            //
                            
                        }
                    }
                }else{
                    ban = "El Trabajo de Integración de Resultados no puede ser iniciado";
                }
            }else{
                ban = "El Trabajo de IntegraciÃ³n de Resultados ya ha sido iniciado";
            }
        } catch (Exception ex) {

        }
        //
        return ban;
    }

    @Override
    public String procesarTotfac( String log_user ) throws Exception{
        return integrarConsumosDAOLocal.procesarTotfac(log_user);
    }

    public ConsultarDAOLocal getConsultarDAOLocal() {
        return consultarDAOLocal;
    }

    public void setConsultarDAOLocal(ConsultarDAOLocal consultarDAOLocal) {
        this.consultarDAOLocal = consultarDAOLocal;
    }

    public IntegrarConsumosDAOLocal getIntegrarConsumosDAOLocal() {
        return integrarConsumosDAOLocal;
    }

    public void setIntegrarConsumosDAOLocal(IntegrarConsumosDAOLocal integrarConsumosDAOLocal) {
        this.integrarConsumosDAOLocal = integrarConsumosDAOLocal;
    }
    
    IntegrarConsumosDAOLocal integrarConsumosDAOLocal;
    
    ConsultarDAOLocal consultarDAOLocal;
    
}
