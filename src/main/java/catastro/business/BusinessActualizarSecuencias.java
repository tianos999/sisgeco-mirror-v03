/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package catastro.business;

import comercial.helper.Sesion;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import org.hibernate.Session;
import org.hibernate.jdbc.Work;

/**
 *
 * @author jacostap
 */
public class BusinessActualizarSecuencias implements BusinessActualizarSecuenciasLocal{
    @Override
    public void servicioActualizarSecuenciasDependientes() throws Exception{
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            //reseteandoyActualizandoSecuencias(s);
            actualizandoSecuenciaContratoSuministro(s);
            //actualizandoSecuenciaProblemaReclamo(s);
            actualizandoSecuenciaEstablecimiento(s);
            actualizandoSecuenciaSuministro(s);
            actualizandoSecuenciasSchemaContabilidad(s);
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    private void reseteandoyActualizandoSecuencias(Session s) throws Exception{
        s.doWork(new Work() {
            @Override
            public void execute(Connection cn) throws SQLException {
                CallableStatement cs = null;
                cs = cn.prepareCall("{ call a_resetear_forzado_secuencias() }");
                cs.execute();
                cs = cn.prepareCall("{ call a_actualizar_secuencias_con_valor_campo() }");
                cs.execute();
                cs.close();
            }
        });
        System.out.println("Se reseteo y actualizo secuencias Generales");
    }
    private void actualizandoSecuenciaContratoSuministro(Session s) throws Exception{
        Long numMaxContratoPendiente = null;
        Long numMaxContrato = null;
        Object resultadoNumMaxContratoPendiente = s.createSQLQuery("select max(id_corr_num_contrato_pendiente) from tb_contrato_suministro_pendiente").uniqueResult();
        Object resultadoNumMaxContrato = s.createSQLQuery("select max(id_corr_num_contrato) from tb_contrato_suministro").uniqueResult();
        //System.out.println("resultadoNumMaxContratoPendiente: "+resultadoNumMaxContratoPendiente);
        //System.out.println("resultadoNumMaxContrato: "+resultadoNumMaxContrato);
        if(resultadoNumMaxContratoPendiente != null){
            numMaxContratoPendiente = Long.parseLong(resultadoNumMaxContratoPendiente.toString());
            if(resultadoNumMaxContrato != null){
                numMaxContrato = Long.parseLong(resultadoNumMaxContrato.toString());
                if(numMaxContratoPendiente.compareTo(numMaxContrato)>0){
                    numMaxContratoPendiente++;
                    s.createSQLQuery("select setval('se_contrato_suministro',"+numMaxContratoPendiente+",false)").uniqueResult();
                }else{
                    numMaxContrato++;
                    s.createSQLQuery("select setval('se_contrato_suministro',"+numMaxContrato+",false)").uniqueResult();
                }
            }else{
                numMaxContratoPendiente++;
                s.createSQLQuery("select setval('se_contrato_suministro',"+numMaxContratoPendiente+",false)").uniqueResult();
            }
        }else if(resultadoNumMaxContrato != null){
            numMaxContrato = Long.parseLong(resultadoNumMaxContrato.toString());
            numMaxContrato++;
            s.createSQLQuery("select setval('se_contrato_suministro',"+numMaxContrato+",false)").uniqueResult();
        }
    }
    /*
    private void actualizandoSecuenciaProblemaReclamo(Session s) throws Exception{ // PROBLEMA Y RECLAMO AHORA TENDRAN DIFERENTES SECUENCIAS
        Long numMaxIdCorrProblema = null;
        Long numMaxIdCorrReclamo = null;
        Object resultadoNumMaxIdCorrProblema = s.createSQLQuery("select max(id_corr_tb_problemas) from tb_problema").uniqueResult();
        Object resultadoNumMaxIdCorrReclamo = s.createSQLQuery("select max(id_corr_reclamo) from tb_reclamo").uniqueResult();
        System.out.println("resultadoNumMaxIdCorrProblema: "+resultadoNumMaxIdCorrProblema);
        System.out.println("resultadoNumMaxIdCorrReclamo: "+resultadoNumMaxIdCorrReclamo);
        if(resultadoNumMaxIdCorrProblema != null){
            numMaxIdCorrProblema = Long.parseLong(resultadoNumMaxIdCorrProblema.toString());
            if(resultadoNumMaxIdCorrReclamo != null){
                numMaxIdCorrReclamo = Long.parseLong(resultadoNumMaxIdCorrReclamo.toString());
                if(numMaxIdCorrProblema.compareTo(numMaxIdCorrReclamo)>0){
                    numMaxIdCorrProblema++;
                    s.createSQLQuery("select setval('tb_reclamo_id_corr_reclamo_seq',"+numMaxIdCorrProblema+",false)").uniqueResult();
                }else{
                    numMaxIdCorrReclamo++;
                    s.createSQLQuery("select setval('tb_reclamo_id_corr_reclamo_seq',"+numMaxIdCorrReclamo+",false)").uniqueResult();
                }
            }else{
                numMaxIdCorrProblema++;
                s.createSQLQuery("select setval('tb_reclamo_id_corr_reclamo_seq',"+numMaxIdCorrProblema+",false)").uniqueResult();
            }
        }else if(resultadoNumMaxIdCorrReclamo != null){
            numMaxIdCorrReclamo = Long.parseLong(resultadoNumMaxIdCorrReclamo.toString());
            numMaxIdCorrReclamo++;
            s.createSQLQuery("select setval('tb_reclamo_id_corr_reclamo_seq',"+numMaxIdCorrReclamo+",false)").uniqueResult();
        }
    }*/
    private void actualizandoSecuenciaEstablecimiento(Session s) throws Exception{
        Long numMaxIdCorrnumMaxIdCorrClienteRucEstablecimiento = null;
        Long numMaxIdCorrSolicitudClienteRucEstablecimiento = null;
        Object resultadoNumMaxIdCorrClienteRucEstablecimiento = s.createSQLQuery("select max(id_corr_cliente_ruc_establecimiento) from tb_cliente_ruc_establecimiento").uniqueResult();
        Object resultadoNumMaxIdCorrSolicitudClienteRucEstablecimiento = s.createSQLQuery("select max(id_corr_solicitud_cliente_ruc_establecimiento) from tb_solicitud_cliente_ruc_establecimiento").uniqueResult();
        //System.out.println("resultadoNumMaxIdCorrClienteRucEstablecimiento: "+resultadoNumMaxIdCorrClienteRucEstablecimiento);
        //System.out.println("resultadoNumMaxIdCorrSolicitudClienteRucEstablecimiento: "+resultadoNumMaxIdCorrSolicitudClienteRucEstablecimiento);
        if(resultadoNumMaxIdCorrClienteRucEstablecimiento != null){
            numMaxIdCorrnumMaxIdCorrClienteRucEstablecimiento = Long.parseLong(resultadoNumMaxIdCorrClienteRucEstablecimiento.toString());
            if(resultadoNumMaxIdCorrSolicitudClienteRucEstablecimiento != null){
                numMaxIdCorrSolicitudClienteRucEstablecimiento = Long.parseLong(resultadoNumMaxIdCorrSolicitudClienteRucEstablecimiento.toString());
                if(numMaxIdCorrnumMaxIdCorrClienteRucEstablecimiento.compareTo(numMaxIdCorrSolicitudClienteRucEstablecimiento)>0){
                    numMaxIdCorrnumMaxIdCorrClienteRucEstablecimiento++;
                    s.createSQLQuery("select setval('se_corr_cliente_ruc_establecimiento',"+numMaxIdCorrnumMaxIdCorrClienteRucEstablecimiento+",false)").uniqueResult();
                }else{
                    numMaxIdCorrSolicitudClienteRucEstablecimiento++;
                    s.createSQLQuery("select setval('se_corr_cliente_ruc_establecimiento',"+numMaxIdCorrSolicitudClienteRucEstablecimiento+",false)").uniqueResult();
                }
            }else{
                numMaxIdCorrnumMaxIdCorrClienteRucEstablecimiento++;
                s.createSQLQuery("select setval('se_corr_cliente_ruc_establecimiento',"+numMaxIdCorrnumMaxIdCorrClienteRucEstablecimiento+",false)").uniqueResult();
            }
        }else if(resultadoNumMaxIdCorrSolicitudClienteRucEstablecimiento != null){
            numMaxIdCorrSolicitudClienteRucEstablecimiento = Long.parseLong(resultadoNumMaxIdCorrSolicitudClienteRucEstablecimiento.toString());
            numMaxIdCorrSolicitudClienteRucEstablecimiento++;
            s.createSQLQuery("select setval('se_corr_cliente_ruc_establecimiento',"+numMaxIdCorrSolicitudClienteRucEstablecimiento+",false)").uniqueResult();
        }
    }
    private void actualizandoSecuenciaSuministro(Session s) throws Exception{
        Long numMaxSuministroContratoPendiente = null;
        Long numMaxSuministroContrato = null;
        Object resultadoNumMaxSuministroContratoPendiente = s.createSQLQuery("select max(num_inscripcion) from tb_contrato_suministro_pendiente").uniqueResult();
        Object resultadoNumMaxSuministroContrato = s.createSQLQuery("select max(num_inscripcion) from tb_contrato_suministro").uniqueResult();
        //System.out.println("resultadoNumMaxSuministroContratoPendiente: "+resultadoNumMaxSuministroContratoPendiente);
        //System.out.println("resultadoNumMaxSuministroContrato: "+resultadoNumMaxSuministroContrato);
        if(resultadoNumMaxSuministroContratoPendiente != null){
            numMaxSuministroContratoPendiente = Long.parseLong(resultadoNumMaxSuministroContratoPendiente.toString());
            if(resultadoNumMaxSuministroContrato != null){
                numMaxSuministroContrato = Long.parseLong(resultadoNumMaxSuministroContrato.toString());
                if(numMaxSuministroContratoPendiente.compareTo(numMaxSuministroContrato)>0){
                    numMaxSuministroContratoPendiente++;
                    s.createSQLQuery("select setval('se_suministro',"+numMaxSuministroContratoPendiente+",false)").uniqueResult();
                }else{
                    numMaxSuministroContrato++;
                    s.createSQLQuery("select setval('se_suministro',"+numMaxSuministroContrato+",false)").uniqueResult();
                }
            }else{
                numMaxSuministroContratoPendiente++;
                s.createSQLQuery("select setval('se_suministro',"+numMaxSuministroContratoPendiente+",false)").uniqueResult();
            }
        }else if(resultadoNumMaxSuministroContrato != null){
            numMaxSuministroContrato = Long.parseLong(resultadoNumMaxSuministroContrato.toString());
            numMaxSuministroContrato++;
            s.createSQLQuery("select setval('se_suministro',"+numMaxSuministroContrato+",false)").uniqueResult();
        }
    }
    private void actualizandoSecuenciasSchemaContabilidad(Session s) throws Exception{
        Long numMaxIdCorrAsiento = null;
        Long numMaxIdCorrAsientoContableRv = null;
        Object resultadoNumMaxIdCorrAsiento = s.createSQLQuery("select max(id_corr_asientos) from contabilidad.tb_asientos_contables").uniqueResult();
        Object resultadoNumMaxIdCorrAsientoContableRv = s.createSQLQuery("select max(id_corr_tb_asientos_contables_rv) from contabilidad.tb_asientos_contables_rv").uniqueResult();
        //System.out.println("resultadoNumMaxIdCorrAsiento: "+resultadoNumMaxIdCorrAsiento);
        //System.out.println("resultadoNumMaxIdCorrAsientoContableRv: "+resultadoNumMaxIdCorrAsientoContableRv);
        if(resultadoNumMaxIdCorrAsiento != null){
            numMaxIdCorrAsiento = Long.parseLong(resultadoNumMaxIdCorrAsiento.toString());
            numMaxIdCorrAsiento++;
            s.createSQLQuery("select setval('contabilidad.tb_asientos_contables_id_corr_asientos_seq',"+numMaxIdCorrAsiento+",false)").uniqueResult();
            
        }
        if(resultadoNumMaxIdCorrAsientoContableRv != null){
            numMaxIdCorrAsientoContableRv = Long.parseLong(resultadoNumMaxIdCorrAsientoContableRv.toString());
            numMaxIdCorrAsientoContableRv++;
            s.createSQLQuery("select setval('contabilidad.tb_asientos_contables_rv_id_corr_tb_asientos_contables_rv_seq',"+numMaxIdCorrAsientoContableRv+",false)").uniqueResult();
        }
    }
}