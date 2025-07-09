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
import org.springframework.stereotype.Service;


@Service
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
        Object resultadoNumMaxContratoPendiente = s.createNativeQuery("select max(id_corr_num_contrato_pendiente) from tb_contrato_suministro_pendiente", Object.class).uniqueResult();
        Object resultadoNumMaxContrato = s.createNativeQuery("select max(id_corr_num_contrato) from tb_contrato_suministro", Object.class).uniqueResult();
        //System.out.println("resultadoNumMaxContratoPendiente: "+resultadoNumMaxContratoPendiente);
        //System.out.println("resultadoNumMaxContrato: "+resultadoNumMaxContrato);
        if(resultadoNumMaxContratoPendiente != null){
            numMaxContratoPendiente = Long.parseLong(resultadoNumMaxContratoPendiente.toString());
            if(resultadoNumMaxContrato != null){
                numMaxContrato = Long.parseLong(resultadoNumMaxContrato.toString());
                if(numMaxContratoPendiente.compareTo(numMaxContrato)>0){
                    numMaxContratoPendiente++;
                    s.createNamedQuery("select setval('se_contrato_suministro',"+numMaxContratoPendiente+",false)",  Object.class).uniqueResult();
                }else{
                    numMaxContrato++;
                    s.createNamedQuery("select setval('se_contrato_suministro',"+numMaxContrato+",false)",  Object.class).uniqueResult();
                }
            }else{
                numMaxContratoPendiente++;
                s.createNamedQuery("select setval('se_contrato_suministro',"+numMaxContratoPendiente+",false)",  Object.class).uniqueResult();
            }
        }else if(resultadoNumMaxContrato != null){
            numMaxContrato = Long.parseLong(resultadoNumMaxContrato.toString());
            numMaxContrato++;
            s.createNamedQuery("select setval('se_contrato_suministro',"+numMaxContrato+",false)",  Object.class).uniqueResult();
        }
    }
    /*
    private void actualizandoSecuenciaProblemaReclamo(Session s) throws Exception{ // PROBLEMA Y RECLAMO AHORA TENDRAN DIFERENTES SECUENCIAS
        Long numMaxIdCorrProblema = null;
        Long numMaxIdCorrReclamo = null;
        Object resultadoNumMaxIdCorrProblema = s.createNamedQuery("select max(id_corr_tb_problemas) from tb_problema").uniqueResult();
        Object resultadoNumMaxIdCorrReclamo = s.createNamedQuery("select max(id_corr_reclamo) from tb_reclamo").uniqueResult();
        System.out.println("resultadoNumMaxIdCorrProblema: "+resultadoNumMaxIdCorrProblema);
        System.out.println("resultadoNumMaxIdCorrReclamo: "+resultadoNumMaxIdCorrReclamo);
        if(resultadoNumMaxIdCorrProblema != null){
            numMaxIdCorrProblema = Long.parseLong(resultadoNumMaxIdCorrProblema.toString());
            if(resultadoNumMaxIdCorrReclamo != null){
                numMaxIdCorrReclamo = Long.parseLong(resultadoNumMaxIdCorrReclamo.toString());
                if(numMaxIdCorrProblema.compareTo(numMaxIdCorrReclamo)>0){
                    numMaxIdCorrProblema++;
                    s.createNamedQuery("select setval('tb_reclamo_id_corr_reclamo_seq',"+numMaxIdCorrProblema+",false)").uniqueResult();
                }else{
                    numMaxIdCorrReclamo++;
                    s.createNamedQuery("select setval('tb_reclamo_id_corr_reclamo_seq',"+numMaxIdCorrReclamo+",false)").uniqueResult();
                }
            }else{
                numMaxIdCorrProblema++;
                s.createNamedQuery("select setval('tb_reclamo_id_corr_reclamo_seq',"+numMaxIdCorrProblema+",false)").uniqueResult();
            }
        }else if(resultadoNumMaxIdCorrReclamo != null){
            numMaxIdCorrReclamo = Long.parseLong(resultadoNumMaxIdCorrReclamo.toString());
            numMaxIdCorrReclamo++;
            s.createNamedQuery("select setval('tb_reclamo_id_corr_reclamo_seq',"+numMaxIdCorrReclamo+",false)").uniqueResult();
        }
    }*/
    private void actualizandoSecuenciaEstablecimiento(Session s) throws Exception{
        Long numMaxIdCorrnumMaxIdCorrClienteRucEstablecimiento = null;
        Long numMaxIdCorrSolicitudClienteRucEstablecimiento = null;
        Object resultadoNumMaxIdCorrClienteRucEstablecimiento = s.createNativeQuery("select max(id_corr_cliente_ruc_establecimiento) from tb_cliente_ruc_establecimiento",  Object.class).uniqueResult();
        Object resultadoNumMaxIdCorrSolicitudClienteRucEstablecimiento = s.createNativeQuery("select max(id_corr_solicitud_cliente_ruc_establecimiento) from tb_solicitud_cliente_ruc_establecimiento",  Object.class).uniqueResult();
        //System.out.println("resultadoNumMaxIdCorrClienteRucEstablecimiento: "+resultadoNumMaxIdCorrClienteRucEstablecimiento);
        //System.out.println("resultadoNumMaxIdCorrSolicitudClienteRucEstablecimiento: "+resultadoNumMaxIdCorrSolicitudClienteRucEstablecimiento);
        if(resultadoNumMaxIdCorrClienteRucEstablecimiento != null){
            numMaxIdCorrnumMaxIdCorrClienteRucEstablecimiento = Long.parseLong(resultadoNumMaxIdCorrClienteRucEstablecimiento.toString());
            if(resultadoNumMaxIdCorrSolicitudClienteRucEstablecimiento != null){
                numMaxIdCorrSolicitudClienteRucEstablecimiento = Long.parseLong(resultadoNumMaxIdCorrSolicitudClienteRucEstablecimiento.toString());
                if(numMaxIdCorrnumMaxIdCorrClienteRucEstablecimiento.compareTo(numMaxIdCorrSolicitudClienteRucEstablecimiento)>0){
                    numMaxIdCorrnumMaxIdCorrClienteRucEstablecimiento++;
                    s.createNamedQuery("select setval('se_corr_cliente_ruc_establecimiento',"+numMaxIdCorrnumMaxIdCorrClienteRucEstablecimiento+",false)",  Object.class).uniqueResult();
                }else{
                    numMaxIdCorrSolicitudClienteRucEstablecimiento++;
                    s.createNamedQuery("select setval('se_corr_cliente_ruc_establecimiento',"+numMaxIdCorrSolicitudClienteRucEstablecimiento+",false)",  Object.class).uniqueResult();
                }
            }else{
                numMaxIdCorrnumMaxIdCorrClienteRucEstablecimiento++;
                s.createNamedQuery("select setval('se_corr_cliente_ruc_establecimiento',"+numMaxIdCorrnumMaxIdCorrClienteRucEstablecimiento+",false)",  Object.class).uniqueResult();
            }
        }else if(resultadoNumMaxIdCorrSolicitudClienteRucEstablecimiento != null){
            numMaxIdCorrSolicitudClienteRucEstablecimiento = Long.parseLong(resultadoNumMaxIdCorrSolicitudClienteRucEstablecimiento.toString());
            numMaxIdCorrSolicitudClienteRucEstablecimiento++;
            s.createNamedQuery("select setval('se_corr_cliente_ruc_establecimiento',"+numMaxIdCorrSolicitudClienteRucEstablecimiento+",false)",  Object.class).uniqueResult();
        }
    }
    private void actualizandoSecuenciaSuministro(Session s) throws Exception{
        Long numMaxSuministroContratoPendiente = null;
        Long numMaxSuministroContrato = null;
        Object resultadoNumMaxSuministroContratoPendiente = s.createNativeQuery("select max(num_inscripcion) from tb_contrato_suministro_pendiente",  Object.class).uniqueResult();
        Object resultadoNumMaxSuministroContrato = s.createNativeQuery("select max(num_inscripcion) from tb_contrato_suministro",  Object.class).uniqueResult();
        //System.out.println("resultadoNumMaxSuministroContratoPendiente: "+resultadoNumMaxSuministroContratoPendiente);
        //System.out.println("resultadoNumMaxSuministroContrato: "+resultadoNumMaxSuministroContrato);
        if(resultadoNumMaxSuministroContratoPendiente != null){
            numMaxSuministroContratoPendiente = Long.parseLong(resultadoNumMaxSuministroContratoPendiente.toString());
            if(resultadoNumMaxSuministroContrato != null){
                numMaxSuministroContrato = Long.parseLong(resultadoNumMaxSuministroContrato.toString());
                if(numMaxSuministroContratoPendiente.compareTo(numMaxSuministroContrato)>0){
                    numMaxSuministroContratoPendiente++;
                    s.createNamedQuery("select setval('se_suministro',"+numMaxSuministroContratoPendiente+",false)", Object.class).uniqueResult();
                }else{
                    numMaxSuministroContrato++;
                    s.createNamedQuery("select setval('se_suministro',"+numMaxSuministroContrato+",false)", Object.class).uniqueResult();
                }
            }else{
                numMaxSuministroContratoPendiente++;
                s.createNamedQuery("select setval('se_suministro',"+numMaxSuministroContratoPendiente+",false)", Object.class).uniqueResult();
            }
        }else if(resultadoNumMaxSuministroContrato != null){
            numMaxSuministroContrato = Long.parseLong(resultadoNumMaxSuministroContrato.toString());
            numMaxSuministroContrato++;
            s.createNamedQuery("select setval('se_suministro',"+numMaxSuministroContrato+",false)", Object.class).uniqueResult();
        }
    }
    private void actualizandoSecuenciasSchemaContabilidad(Session s) throws Exception{
        Long numMaxIdCorrAsiento = null;
        Long numMaxIdCorrAsientoContableRv = null;
        Object resultadoNumMaxIdCorrAsiento = s.createNativeQuery("select max(id_corr_asientos) from contabilidad.tb_asientos_contables",  Object.class).uniqueResult();
        Object resultadoNumMaxIdCorrAsientoContableRv = s.createNativeQuery("select max(id_corr_tb_asientos_contables_rv) from contabilidad.tb_asientos_contables_rv",  Object.class).uniqueResult();
        //System.out.println("resultadoNumMaxIdCorrAsiento: "+resultadoNumMaxIdCorrAsiento);
        //System.out.println("resultadoNumMaxIdCorrAsientoContableRv: "+resultadoNumMaxIdCorrAsientoContableRv);
        if(resultadoNumMaxIdCorrAsiento != null){
            numMaxIdCorrAsiento = Long.parseLong(resultadoNumMaxIdCorrAsiento.toString());
            numMaxIdCorrAsiento++;
            s.createNamedQuery("select setval('contabilidad.tb_asientos_contables_id_corr_asientos_seq',"+numMaxIdCorrAsiento+",false)",  Object.class).uniqueResult();
            
        }
        if(resultadoNumMaxIdCorrAsientoContableRv != null){
            numMaxIdCorrAsientoContableRv = Long.parseLong(resultadoNumMaxIdCorrAsientoContableRv.toString());
            numMaxIdCorrAsientoContableRv++;
            s.createNamedQuery("select setval('contabilidad.tb_asientos_contables_rv_id_corr_tb_asientos_contables_rv_seq',"+numMaxIdCorrAsientoContableRv+",false)",  Object.class).uniqueResult();
        }
    }
}