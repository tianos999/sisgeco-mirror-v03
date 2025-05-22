/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package contabilidad.dao;

import comercial.entity.TbAsientosInterface;
import comercial.entity.TbDistrito;
import comercial.helper.Parametro;
import contabilidad.dao.entity.DAOTbAsientosContables;
import contabilidad.entity.TbAsientosContables;
import helper.Fecha;
import java.math.BigDecimal;
import java.util.Calendar;
import java.util.List;
import javax.sql.DataSource;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Restrictions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

/**
 *
 * @author jacosta
 */
public class AdministrarAsientosContabilidadDAO {

    private DataSourceTransactionManager dsComercialContabilidad;
    private DataSource dataSourceContabilidad;
    static Logger verlog = LoggerFactory.getLogger(AdministrarAsientosContabilidadDAO.class);

    public DataSourceTransactionManager getDsComercialContabilidad() {
        return dsComercialContabilidad;
    }

    public void setDsComercialContabilidad(DataSourceTransactionManager dsComercialContabilidad) {
        this.dsComercialContabilidad = dsComercialContabilidad;
        this.dataSourceContabilidad = dsComercialContabilidad.getDataSource();
    }

    public void guardarAsientoContable(Session s, long idConcepto, double cantidadConcepto, int tipoDocumento, int anio, int mes, String serie_documento, String numero_documento, String verificacion_documento, int idMomentoAsientoContable, BigDecimal precioServicio, int idProvincia, int idDistrito, Long num_inscripcion, String serie_documentoOri, String numero_documentoOri, String verificacion_documentoOri, String tipoReciboOrigen, Long numAsientoContableGenerado, Integer idProvinciaCancelado, Integer idDistritoCancelado, Integer anioOrigen,Integer mesOrigen, Integer idMomentoAsientoContableUtilizar, String cuentaContableUsar, String tipoCarteraContable) throws RuntimeException {
//        System.out.println("idConcepto: " + idConcepto + " - cantidadConcepto: " + cantidadConcepto + " - tipoDocumento: " + tipoDocumento + " - anio_mes: " + anio + "-" + mes + " - serieDocumento: " + serie_documento + " - numero_documento: " + numero_documento + " - verificacion_documento: " + verificacion_documento + " - idMomentoAsientoContable: " + idMomentoAsientoContable + " - precioServicio: " + precioServicio + " - idProvincia: " + idProvincia + " - idDistrito: " + idDistrito + " - num_inscripcion: " + num_inscripcion + " - serie_documentoOri: " + serie_documentoOri + " - numero_documentoOri: " + numero_documentoOri + " - numAsientoContableGenerado: " + numAsientoContableGenerado + " - anioOrigen_mesOrigen: " + anioOrigen + "-" + mesOrigen + " - idMomentoAsientoContableUtilizar: " + idMomentoAsientoContableUtilizar + " - cuentaContableUsar: " + cuentaContableUsar);        
        List<TbAsientosInterface> listaAsientosInterface = s.createCriteria(TbAsientosInterface.class).add(Expression.eq("tbConceptos.idConcepto", idConcepto)).list();
        TbDistrito distrito = (TbDistrito) s.createCriteria(TbDistrito.class).add(Restrictions.eq("tbDistritoPK.idProvincia", idProvincia)).add(Restrictions.eq("tbDistritoPK.idDistrito", idDistrito)).uniqueResult();
        int idMomentoAsientoContableUtilizarFinal = idMomentoAsientoContable;
        if (listaAsientosInterface != null && listaAsientosInterface.size() > 0) {
            for (TbAsientosInterface temp : listaAsientosInterface) {
                if (idMomentoAsientoContable == temp.getTbAsientosInterfacePK().getIdMomento()) {
                    try {
                        //System.out.println("GUARDANDO ASIENTO CONTABLE(Verifica 12 y 16) : idConcepto = " + idConcepto + " idMomentoAsientoContable = " + idMomentoAsientoContable);
                        long cuentaContableDebe = Long.parseLong(temp.getNroCuentaDebe());
                        long cuentaContableHaber = Long.parseLong(temp.getNroCuentaHaber());
                        long cuentaContableDebeReclas = Long.parseLong(temp.getReclasificacionCuentaDebe() != null ? !("").equals(temp.getReclasificacionCuentaDebe()) ? temp.getReclasificacionCuentaDebe() : "0" : "0");
                        long cuentaContableHaberReclas = Long.parseLong(temp.getReclasificacionCuentaHaber() != null ? !("").equals(temp.getReclasificacionCuentaHaber()) ? temp.getReclasificacionCuentaHaber() : "0" : "0");
                        //System.out.println("cuentaContableDebe = " + cuentaContableDebe + " cuentaContableHaber = " + cuentaContableHaber + " cuentaContableDebeReclas" + cuentaContableDebeReclas + " cuentaContableHaberReclas" + cuentaContableHaberReclas);
                        String cuentaContableAPoner = "";
                        String doce = "12";
                        String dieciSeis = "16";
                        String substringCuentaContable = "";
                        TbAsientosContables tbAsientosContables = null;
                        if(idMomentoAsientoContableUtilizar != null) idMomentoAsientoContableUtilizarFinal = idMomentoAsientoContableUtilizar;                                                
                        if (cuentaContableDebe > 0) {
//                            System.out.println("idConcepto: " + idConcepto + " - cantidadConcepto: " + cantidadConcepto + " - cuentaContableDebe: " + cuentaContableDebe);
                            if (idConcepto == Parametro.IdConcepto_CAJA.getInt() && null != distrito && null != distrito.getCuentaCaja()) temp.setNroCuentaDebe(distrito.getCuentaCaja());                            
                            cuentaContableAPoner = temp.getNroCuentaDebe();
                            if(cuentaContableUsar != null){
                                substringCuentaContable = cuentaContableAPoner.substring(0, 2);//CUENTA ORIGINAL
                                if(substringCuentaContable.compareTo(doce) == 0 || substringCuentaContable.compareTo(dieciSeis) == 0) cuentaContableAPoner = cuentaContableUsar;                                
                            }
                            tbAsientosContables = asignaTbAsientosContables(idConcepto, cantidadConcepto, tipoDocumento, anio, mes, serie_documento, numero_documento, verificacion_documento, Parametro.idTipoMovimiento_DEBE_ASIENTOS_CONTABLES.getInt(), cuentaContableAPoner, idMomentoAsientoContableUtilizarFinal, precioServicio, idProvincia, idDistrito, num_inscripcion, serie_documentoOri, numero_documentoOri, verificacion_documentoOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen,mesOrigen, Boolean.FALSE, tipoCarteraContable);                            
                            DAOTbAsientosContables.insertarAsientoContable(s, tbAsientosContables);
                        }
                        if (cuentaContableUsar == null || (cuentaContableUsar != null ? (((cuentaContableUsar.substring(0, 2)).compareTo(doce) == 0) || ((cuentaContableUsar.substring(0, 2)).compareTo(doce) == 0)) : Boolean.FALSE)) {//solo hacemos con cuentas 12 o cuando no se pase cuentaAPoner
                            //System.out.println(" >>>cuentaContableUsar = " + cuentaContableUsar);
                            if (cuentaContableUsar != null) {
                                //System.out.println("(cuentaContableUsar.substring(0, 2)).compareTo(doce) == 0 : " + ((cuentaContableUsar.substring(0, 2)).compareTo(doce) == 0));
                                //System.out.println("(cuentaContableUsar.substring(0, 2)).compareTo(doce) == 0 : " + ((cuentaContableUsar.substring(0, 2)).compareTo(doce) == 0));
                            }
                            //Para Reclasificacion Debe
                            if (cuentaContableDebeReclas > 0) {
                                //System.out.println("Reclasificacion Debe");
                                cuentaContableAPoner = temp.getReclasificacionCuentaDebe();
                                //System.out.println("idConcepto = " + idConcepto + " cuentaContableAPoner = " + cuentaContableAPoner);
                                tbAsientosContables = asignaTbAsientosContables(idConcepto, cantidadConcepto, tipoDocumento, anio, mes, serie_documento, numero_documento, verificacion_documento, Parametro.idTipoMovimiento_DEBE_ASIENTOS_CONTABLES.getInt(), cuentaContableAPoner, idMomentoAsientoContableUtilizarFinal, precioServicio, idProvincia, idDistrito, num_inscripcion, serie_documentoOri, numero_documentoOri, verificacion_documentoOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen, Boolean.TRUE, tipoCarteraContable);
                                DAOTbAsientosContables.insertarAsientoContable(s, tbAsientosContables);
                            }
                            //Para Reclasificacion Haber
                            if (cuentaContableHaberReclas > 0) {
                                //System.out.println("Reclasificacion Haber");
                                cuentaContableAPoner = temp.getReclasificacionCuentaHaber();
                                //System.out.println("idConcepto = " + idConcepto + " cuentaContableAPoner = " + cuentaContableAPoner);
                                tbAsientosContables = asignaTbAsientosContables(idConcepto, cantidadConcepto, tipoDocumento, anio, mes, serie_documento, numero_documento, verificacion_documento, Parametro.idTipoMovimiento_HABER_ASIENTOS_CONTABLES.getInt(), cuentaContableAPoner, idMomentoAsientoContableUtilizarFinal, precioServicio, idProvincia, idDistrito, num_inscripcion, serie_documentoOri, numero_documentoOri, verificacion_documentoOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen, Boolean.TRUE, tipoCarteraContable);
                                DAOTbAsientosContables.insertarAsientoContable(s, tbAsientosContables);
                            }
                        }
                        if (cuentaContableHaber > 0) {
//                            System.out.println("idConcepto: " + idConcepto + " - cantidadConcepto: " + cantidadConcepto + " - cuentaContableHaber: " + cuentaContableHaber);                            
                            if (idConcepto == Parametro.IdConcepto_CAJA.getInt() && null != distrito && null != distrito.getCuentaCaja()) temp.setNroCuentaHaber(distrito.getCuentaCaja());                            
                            cuentaContableAPoner = temp.getNroCuentaHaber();
                            if(cuentaContableUsar != null){
                                substringCuentaContable = cuentaContableAPoner.substring(0, 2);//CUENTA ORIGINAL
                                if(substringCuentaContable.compareTo(doce) == 0 || substringCuentaContable.compareTo(dieciSeis) == 0) cuentaContableAPoner = cuentaContableUsar;                                
                            }
                            tbAsientosContables = asignaTbAsientosContables(idConcepto, cantidadConcepto, tipoDocumento, anio, mes, serie_documento, numero_documento, verificacion_documento, Parametro.idTipoMovimiento_HABER_ASIENTOS_CONTABLES.getInt(), cuentaContableAPoner, idMomentoAsientoContableUtilizarFinal, precioServicio, idProvincia, idDistrito, num_inscripcion, serie_documentoOri, numero_documentoOri, verificacion_documentoOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen,mesOrigen, Boolean.FALSE, tipoCarteraContable);                            
                            DAOTbAsientosContables.insertarAsientoContable(s, tbAsientosContables);
                        }
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        throw new RuntimeException("NO SE GUARDO ASIENTO CONTABLE (Concepto = " + idConcepto + ") " + ex.getMessage());
                    }
                }

            }
        }

    }

    public void guardarAsientoContableAplicacionNotaCredito(Session s, long idConcepto, double cantidadConcepto, int tipoDocumento, int anio, int mes, String serie_documento, String numero_documento, String verificacion_documento, int idMomentoAsientoContable, BigDecimal precioServicio, int idProvincia, int idDistrito, Long num_inscripcion, String serie_documentoOri, String numero_documentoOri, String verificacion_documentoOri, String tipoReciboOrigen, Long numAsientoContableGenerado, Integer idProvinciaCancelado, Integer idDistritoCancelado,Integer anioOrigen,Integer mesOrigen, String tipoCarteraContable) throws RuntimeException {
        List<TbAsientosInterface> listaAsientosInterface = s.createCriteria(TbAsientosInterface.class).add(Expression.eq("tbConceptos.idConcepto", idConcepto)).list();
        if (listaAsientosInterface != null && listaAsientosInterface.size() > 0) {
            for (TbAsientosInterface temp : listaAsientosInterface) {
                if (idMomentoAsientoContable == temp.getTbAsientosInterfacePK().getIdMomento()) {
                    try {
//                        System.out.println("Aplicacion NOta de credito | idConcepto = " + idConcepto + " idMomentoAsientoContable = " + idMomentoAsientoContable);
                        long cuentaContableDebe = Long.parseLong(temp.getNroCuentaDebe());
                        long cuentaContableHaber = Long.parseLong(temp.getNroCuentaHaber());
                        long cuentaContableDebeReclas = Long.parseLong(temp.getReclasificacionCuentaDebe()!= null ? !("").equals(temp.getReclasificacionCuentaDebe()) ? temp.getReclasificacionCuentaDebe() : "0" : "0");
                        long cuentaContableHaberReclas = Long.parseLong(temp.getReclasificacionCuentaHaber()!= null ? !("").equals(temp.getReclasificacionCuentaHaber()) ? temp.getReclasificacionCuentaHaber() : "0" : "0");
                        //System.out.println("cuentaContableDebe = " + cuentaContableDebe + " cuentaContableHaber = " + cuentaContableHaber + " cuentaContableDebeReclas = " + cuentaContableDebeReclas + " cuentaContableHaberReclas = " + cuentaContableHaberReclas);
                        TbAsientosContables tbAsientosContables = null;
                        if (idConcepto != Parametro.IdConcepto_REDONDEO.getInt()) {
                            if (cuentaContableHaber > 0) {
                                tbAsientosContables = asignaTbAsientosContables(idConcepto, cantidadConcepto, tipoDocumento, anio, mes, serie_documento, numero_documento, verificacion_documento, Parametro.idTipoMovimiento_DEBE_ASIENTOS_CONTABLES.getInt(), temp.getNroCuentaHaber(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), precioServicio, idProvincia, idDistrito, num_inscripcion, serie_documentoOri, numero_documentoOri, verificacion_documentoOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen,mesOrigen, Boolean.FALSE, tipoCarteraContable);
                                DAOTbAsientosContables.insertarAsientoContable(s, tbAsientosContables);
                            }     
                        } else {
                            if (cuentaContableDebe > 0) {
                                tbAsientosContables = asignaTbAsientosContables(idConcepto, cantidadConcepto, tipoDocumento, anio, mes, serie_documento, numero_documento, verificacion_documento, Parametro.idTipoMovimiento_HABER_ASIENTOS_CONTABLES.getInt(), temp.getNroCuentaDebe(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), precioServicio, idProvincia, idDistrito, num_inscripcion, serie_documentoOri, numero_documentoOri, verificacion_documentoOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen,mesOrigen, Boolean.FALSE, tipoCarteraContable);
                                DAOTbAsientosContables.insertarAsientoContable(s, tbAsientosContables);
                            }      
                        }
                        //Para Reclasificacion Haber
                        if (cuentaContableHaberReclas > 0) {
                            //System.out.println("Reclasificacion Haber");
                            tbAsientosContables = asignaTbAsientosContables(idConcepto, cantidadConcepto, tipoDocumento, anio, mes, serie_documento, numero_documento, verificacion_documento, Parametro.idTipoMovimiento_DEBE_ASIENTOS_CONTABLES.getInt(), temp.getReclasificacionCuentaHaber(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), precioServicio, idProvincia, idDistrito, num_inscripcion, serie_documentoOri, numero_documentoOri, verificacion_documentoOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen, Boolean.TRUE, tipoCarteraContable);
                            DAOTbAsientosContables.insertarAsientoContable(s, tbAsientosContables);
                        }
                        //Para Reclasificacion Debe
                        if (cuentaContableDebeReclas > 0) {
                            //System.out.println("Reclasificacion Debe");
                            tbAsientosContables = asignaTbAsientosContables(idConcepto, cantidadConcepto, tipoDocumento, anio, mes, serie_documento, numero_documento, verificacion_documento, Parametro.idTipoMovimiento_HABER_ASIENTOS_CONTABLES.getInt(), temp.getReclasificacionCuentaDebe(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), precioServicio, idProvincia, idDistrito, num_inscripcion, serie_documentoOri, numero_documentoOri, verificacion_documentoOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen, Boolean.TRUE, tipoCarteraContable);
                            DAOTbAsientosContables.insertarAsientoContable(s, tbAsientosContables);
                        }
                    } catch (Exception ex) {
//                        System.out.println("idConcepto = " + idConcepto);
//                        System.out.println("idMomentoAsientoContable = " + idMomentoAsientoContable);
//                        System.out.println("tipoDocumento = " + tipoDocumento);
//                        System.out.println("anio = " + anio);
//                        System.out.println("mes = " + mes);
//                        System.out.println("serie_documento,  numero_documento,  verificacion_documento = " + serie_documento + "-" + numero_documento + "-" + verificacion_documento);
//                        System.out.println("suminsitro = " + num_inscripcion);
//                        System.out.println("serie_documento,  numero_documento,  verificacion_documento = " + serie_documentoOri + "-" + numero_documentoOri + "-" + verificacion_documentoOri);
                        verlog.warn("NO SE GUARDO ASIENTO CONTABLE (Concepto = " + idConcepto + ") " + ex.getMessage(), ex);
                        throw new RuntimeException("NO SE GUARDO ASIENTO CONTABLE (Concepto = " + idConcepto + ") " + ex.getMessage());
                    }
                    break;
                }
            }
        }

    }
    //Copiado de guardarAsientoContableAplicacionNotaCredito()
    public void guardarAsientoContableAplicacionNotaCreditoElectronica(Session s, long idConcepto, double cantidadConcepto, int tipoDocumento, int anio, int mes, String serie_documento, String numero_documento, String verificacion_documento, int idMomentoAsientoContable, BigDecimal precioServicio, int idProvincia, int idDistrito, Long num_inscripcion, String serie_documentoOri, String numero_documentoOri, String verificacion_documentoOri, String tipoReciboOrigen, Long numAsientoContableGenerado, Integer idProvinciaCancelado, Integer idDistritoCancelado,Integer anioOrigen,Integer mesOrigen, String cuentaContableUsar, String tipoCarteraContable) throws RuntimeException {
        List<TbAsientosInterface> listaAsientosInterface = s.createCriteria(TbAsientosInterface.class).add(Expression.eq("tbConceptos.idConcepto", idConcepto)).list();
        if (listaAsientosInterface != null && listaAsientosInterface.size() > 0) {
            for (TbAsientosInterface temp : listaAsientosInterface) {
                if (idMomentoAsientoContable == temp.getTbAsientosInterfacePK().getIdMomento()) {
                    try {
                        long cuentaContableDebe = Long.parseLong(temp.getNroCuentaDebe());
                        long cuentaContableHaber = Long.parseLong(temp.getNroCuentaHaber());
                        long cuentaContableDebeReclas = Long.parseLong(temp.getReclasificacionCuentaDebe()!= null ? !("").equals(temp.getReclasificacionCuentaDebe()) ? temp.getReclasificacionCuentaDebe() : "0" : "0");
                        long cuentaContableHaberReclas = Long.parseLong(temp.getReclasificacionCuentaHaber()!= null ? !("").equals(temp.getReclasificacionCuentaHaber()) ? temp.getReclasificacionCuentaHaber() : "0" : "0");
                        String cuentaContableAPoner = "";
                        String doce = "12";
                        String dieciSeis = "16";
                        String substringCuentaContable = "";
                        TbAsientosContables tbAsientosContables = null;
                        if (idConcepto != Parametro.IdConcepto_REDONDEO.getInt()) {
                            if (cuentaContableHaber > 0) {
                                cuentaContableAPoner = temp.getNroCuentaHaber();
                                if(cuentaContableUsar != null){
                                    substringCuentaContable = cuentaContableAPoner.substring(0, 2);//CUENTA ORIGINAL
                                    if(substringCuentaContable.compareTo(doce) == 0 || substringCuentaContable.compareTo(dieciSeis) == 0) cuentaContableAPoner = cuentaContableUsar;                                
                                }
                                tbAsientosContables = asignaTbAsientosContables(idConcepto, cantidadConcepto, tipoDocumento, anio, mes, serie_documento, numero_documento, verificacion_documento, Parametro.idTipoMovimiento_DEBE_ASIENTOS_CONTABLES.getInt(), cuentaContableAPoner, Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), precioServicio, idProvincia, idDistrito, num_inscripcion, serie_documentoOri, numero_documentoOri, verificacion_documentoOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen,mesOrigen, Boolean.FALSE, tipoCarteraContable);
                                DAOTbAsientosContables.insertarAsientoContable(s, tbAsientosContables);
                            }
                        } else {
                            if (cuentaContableDebe > 0) {
                                cuentaContableAPoner = temp.getNroCuentaDebe();
                                if(cuentaContableUsar != null){
                                    substringCuentaContable = cuentaContableAPoner.substring(0, 2);//CUENTA ORIGINAL
                                    if(substringCuentaContable.compareTo(doce) == 0 || substringCuentaContable.compareTo(dieciSeis) == 0) cuentaContableAPoner = cuentaContableUsar;                                
                                }
                                tbAsientosContables = asignaTbAsientosContables(idConcepto, cantidadConcepto, tipoDocumento, anio, mes, serie_documento, numero_documento, verificacion_documento, Parametro.idTipoMovimiento_HABER_ASIENTOS_CONTABLES.getInt(), cuentaContableAPoner, Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), precioServicio, idProvincia, idDistrito, num_inscripcion, serie_documentoOri, numero_documentoOri, verificacion_documentoOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen,mesOrigen, Boolean.FALSE, tipoCarteraContable);
                                DAOTbAsientosContables.insertarAsientoContable(s, tbAsientosContables);
                            }   
                        }
                        //Para Reclasificacion Haber
                        if (cuentaContableHaberReclas > 0) {
                            //System.out.println("Reclasificacion Haber");
                            tbAsientosContables = asignaTbAsientosContables(idConcepto, cantidadConcepto, tipoDocumento, anio, mes, serie_documento, numero_documento, verificacion_documento, Parametro.idTipoMovimiento_DEBE_ASIENTOS_CONTABLES.getInt(), temp.getReclasificacionCuentaHaber(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), precioServicio, idProvincia, idDistrito, num_inscripcion, serie_documentoOri, numero_documentoOri, verificacion_documentoOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen, Boolean.TRUE, tipoCarteraContable);
                            DAOTbAsientosContables.insertarAsientoContable(s, tbAsientosContables);
                        }
                        //Para Reclasificacion Debe
                        if (cuentaContableDebeReclas > 0) {
                            //System.out.println("Reclasificacion Debe");
                            tbAsientosContables = asignaTbAsientosContables(idConcepto, cantidadConcepto, tipoDocumento, anio, mes, serie_documento, numero_documento, verificacion_documento, Parametro.idTipoMovimiento_HABER_ASIENTOS_CONTABLES.getInt(), temp.getReclasificacionCuentaDebe(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), precioServicio, idProvincia, idDistrito, num_inscripcion, serie_documentoOri, numero_documentoOri, verificacion_documentoOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen, Boolean.TRUE, tipoCarteraContable);
                            DAOTbAsientosContables.insertarAsientoContable(s, tbAsientosContables);
                        }
                    } catch (Exception ex) {
                        verlog.warn("NO SE GUARDO ASIENTO CONTABLE (Concepto = " + idConcepto + ") " + ex.getMessage(), ex);
                        throw new RuntimeException("NO SE GUARDO ASIENTO CONTABLE (Concepto = " + idConcepto + ") " + ex.getMessage());
                    }
                    break;
                }
            }
        }
    }

    public void guardarAsientoContableAplicacionNotaCobranza(Session s, long idConcepto, double cantidadConcepto, int tipoDocumento, int anio, int mes, String serie_documento, String numero_documento, String verificacion_documento, int idMomentoAsientoContable, BigDecimal precioServicio, int idProvincia, int idDistrito, Long num_inscripcion, String serie_documentoOri, String numero_documentoOri, String verificacion_documentoOri, String tipoReciboOrigen, Long numAsientoContableGenerado, Integer idProvinciaCancelado, Integer idDistritoCancelado,Integer anioOrigen,Integer mesOrigen) throws RuntimeException {
        List<TbAsientosInterface> listaAsientosInterface = s.createCriteria(TbAsientosInterface.class).add(Expression.eq("tbConceptos.idConcepto", idConcepto)).list();
        if (listaAsientosInterface != null && listaAsientosInterface.size() > 0) {
            for (TbAsientosInterface temp : listaAsientosInterface) {
                if (idMomentoAsientoContable == temp.getTbAsientosInterfacePK().getIdMomento()) {
                    try {
                        long cuentaContableDebe = Long.parseLong(temp.getNroCuentaDebe());
                        long cuentaContableHaber = Long.parseLong(temp.getNroCuentaHaber());
                        long cuentaContableDebeReclas = Long.parseLong(temp.getReclasificacionCuentaDebe()!= null ? !("").equals(temp.getReclasificacionCuentaDebe()) ? temp.getReclasificacionCuentaDebe() : "0" : "0");
                        long cuentaContableHaberReclas = Long.parseLong(temp.getReclasificacionCuentaHaber()!= null ? !("").equals(temp.getReclasificacionCuentaHaber()) ? temp.getReclasificacionCuentaHaber() : "0" : "0");
                        
                        TbAsientosContables tbAsientosContables = null;
                        if (cuentaContableHaber > 0) {
                            tbAsientosContables = asignaTbAsientosContables(idConcepto, cantidadConcepto, tipoDocumento, anio, mes, serie_documento, numero_documento, verificacion_documento, Parametro.idTipoMovimiento_HABER_ASIENTOS_CONTABLES.getInt(), temp.getNroCuentaHaber(), idMomentoAsientoContable, precioServicio, idProvincia, idDistrito, num_inscripcion, serie_documentoOri, numero_documentoOri, verificacion_documentoOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen,mesOrigen, Boolean.FALSE, null);
                            DAOTbAsientosContables.insertarAsientoContable(s, tbAsientosContables);
                        }
                        //Para Reclasificacion Haber
                        if (cuentaContableHaberReclas > 0) {
                            //System.out.println("Reclasificacion Haber");
                            tbAsientosContables = asignaTbAsientosContables(idConcepto, cantidadConcepto, tipoDocumento, anio, mes, serie_documento, numero_documento, verificacion_documento, Parametro.idTipoMovimiento_HABER_ASIENTOS_CONTABLES.getInt(), temp.getReclasificacionCuentaHaber(), idMomentoAsientoContable, precioServicio, idProvincia, idDistrito, num_inscripcion, serie_documentoOri, numero_documentoOri, verificacion_documentoOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen, Boolean.TRUE, null);
                            DAOTbAsientosContables.insertarAsientoContable(s, tbAsientosContables);
                        }
                        if (cuentaContableDebe > 0) {
                            tbAsientosContables = asignaTbAsientosContables(idConcepto, cantidadConcepto, tipoDocumento, anio, mes, serie_documento, numero_documento, verificacion_documento, Parametro.idTipoMovimiento_DEBE_ASIENTOS_CONTABLES.getInt(), temp.getNroCuentaDebe(), idMomentoAsientoContable, precioServicio, idProvincia, idDistrito, num_inscripcion, serie_documentoOri, numero_documentoOri, verificacion_documentoOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen,mesOrigen, Boolean.FALSE, null);
                            DAOTbAsientosContables.insertarAsientoContable(s, tbAsientosContables);
                        }
                        //Para Reclasificacion Debe
                        if (cuentaContableDebeReclas > 0) {
                            //System.out.println("Reclasificacion Debe");
                            tbAsientosContables = asignaTbAsientosContables(idConcepto, cantidadConcepto, tipoDocumento, anio, mes, serie_documento, numero_documento, verificacion_documento, Parametro.idTipoMovimiento_DEBE_ASIENTOS_CONTABLES.getInt(), temp.getReclasificacionCuentaDebe(), idMomentoAsientoContable, precioServicio, idProvincia, idDistrito, num_inscripcion, serie_documentoOri, numero_documentoOri, verificacion_documentoOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen, Boolean.TRUE, null);
                            DAOTbAsientosContables.insertarAsientoContable(s, tbAsientosContables);
                        }
                    } catch (Exception ex) {
                        verlog.warn("NO SE GUARDO ASIENTO CONTABLE (Concepto = " + idConcepto + ") " + ex.getMessage(), ex);
                        throw new RuntimeException("NO SE GUARDO ASIENTO CONTABLE (Concepto = " + idConcepto + ") " + ex.getMessage());
                    }
                    break;
                }
            }
        }

    }

    private TbAsientosContables asignaTbAsientosContables(long idConcepto, double cantidadConcepto, int tipoDocumento, int anio, int mes, String serie_documento, String numero_documento, String verificacion_documento, int tipoMovimientoAsiento, String numeroCuentaContable, int idMomentoAsientoContable, BigDecimal precioServicio, int idProvincia, int idDistrito, Long num_inscripcion, String serie_documentoOri, String numero_documentoOri, String verificacion_documentoOri, String tipoReciboOrigen, Long numAsientoContableGenerado, Integer idProvinciaCancelado, Integer idDistritoCancelado, Integer anioOrigen, Integer mesOrigen, Boolean flagReclasificacion, String tipoCarteraContable) {
        TbAsientosContables tbAsientosContables = new TbAsientosContables();
        tbAsientosContables.setAnio(anio);
        tbAsientosContables.setMes(mes);
        tbAsientosContables.setId_concepto(idConcepto);
        tbAsientosContables.setDocumento_numero(numero_documento);
        tbAsientosContables.setDocumento_serie(serie_documento);
        tbAsientosContables.setDocumento_verificacion(verificacion_documento);
        tbAsientosContables.setId_tipo_documento_sustento(tipoDocumento);
        tbAsientosContables.setMonto(precioServicio.multiply(new BigDecimal(cantidadConcepto)));
        tbAsientosContables.setHora_asiento(new Fecha(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_HOUR).getFecha());
        tbAsientosContables.setId_tipo_movimiento(tipoMovimientoAsiento);
        tbAsientosContables.setNumero_cuenta(numeroCuentaContable);
        tbAsientosContables.setId_momento(idMomentoAsientoContable);
        tbAsientosContables.setIdProvincia(idProvincia);
        tbAsientosContables.setIdDistrito(idDistrito);
        tbAsientosContables.setNumInscripcion(num_inscripcion);
        tbAsientosContables.setDocumentoSerieOri(serie_documentoOri);
        tbAsientosContables.setDocumentoNumeroOri(numero_documentoOri);
        tbAsientosContables.setDocumentoVerificacionOri(verificacion_documentoOri);
        tbAsientosContables.setIdTipoReciboOrigen(tipoReciboOrigen);
        tbAsientosContables.setNumAsientoContableGenerado(numAsientoContableGenerado);
        tbAsientosContables.setIdProvinciaCancelado(idProvinciaCancelado);
        tbAsientosContables.setIdDistritoCancelado(idDistritoCancelado);
        tbAsientosContables.setAnioOrigen(anioOrigen);
        tbAsientosContables.setMesOrigen(mesOrigen);
        tbAsientosContables.setFlagReclasificacion(flagReclasificacion);
        tbAsientosContables.setTipoCarteraContable(tipoCarteraContable);
        return tbAsientosContables;
    }

    public String insertarAsientoContableRecibosFacturacionGenerados(Session s, int v_anio_facturacion, int v_mes_facturacion, int v_id_provincia, int v_id_distrito, int v_id_ciclo) throws Exception {
        return DAOTbAsientosContables.insertarAsientoContableRecibosFacturacionGenerados(s, v_anio_facturacion, v_mes_facturacion, v_id_provincia, v_id_distrito, v_id_ciclo);
    }

    public Long insertarNumeroAsientoContable(Session s) throws RuntimeException {
        Long numAsientoContableGenerado = null;
        try {
            numAsientoContableGenerado = DAOTbAsientosContables.insertarNumeroAsientoContable(s);
        } catch (Exception ex) {
            verlog.warn("NO SE GUARDO NÚMERO DE ASIENTO CONTABLE " + ex.getMessage(), ex);
            throw new RuntimeException("NO SE GUARDO NÚMERO DE ASIENTO CONTABLE " + ex.getMessage());
        }
        return numAsientoContableGenerado;
    }
}
