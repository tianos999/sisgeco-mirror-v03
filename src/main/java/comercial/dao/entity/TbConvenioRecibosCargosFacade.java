/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbConvenioRecibos;
import comercial.entity.TbConvenioRecibosCargos;
import comercial.helper.Parametro;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.annotations.Parameter;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;
import org.hibernate.transform.Transformers;
import pojo.TableBeanBinding_TbConvenioRecibosCargos;
import pojo.TableBeanBinding_TbConvenioRecibosCargosFraccionamiento;

/**
 *
 * @author test
 */
public class TbConvenioRecibosCargosFacade extends AbstractFacade<TbConvenioRecibosCargos> implements TbConvenioRecibosCargosFacadeLocal {

    public TbConvenioRecibosCargosFacade() {
        super(TbConvenioRecibosCargos.class);
    }

    @Override
    public List<TbConvenioRecibosCargos> buscarTbConvenioRecibosCargosXIdCorrConvDoc(Session s, Long idCorrConveniosDocumentos) throws RuntimeException {
        List<TbConvenioRecibosCargos> tbConvenioRecibosCargos = null;
        try {
            Order order = Order.asc("tbConvenioRecibosCargosPK.idConcepto");
            Criteria createCriteria = s.createCriteria(TbConvenioRecibosCargos.class).add(Expression.eq("tbConvenioRecibosCargosPK.idCorrConvenioDocumentos", idCorrConveniosDocumentos)).addOrder(order);
            tbConvenioRecibosCargos = createCriteria.list();
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        }
        return tbConvenioRecibosCargos;
    }

    @Override
    public List<TbConvenioRecibosCargos> buscarTbConvenioRecibosCargosXIdCorrConvDocXPrioridad(Session s, TbConvenioRecibos tbConvenioRecibos) throws Exception {
        List<TbConvenioRecibosCargos> tbConvenioRecibosCargos = null;
        try {
            /*could not resolve property: tb_concepto_prioridad_pago_x_cuota_convenio
            Order order = Order.asc("tb_concepto_prioridad_pago_x_cuota_convenio.prioridad");
            Criteria createCriteria = s.createCriteria(TbConvenioRecibosCargos.class).setFetchMode("tb_concepto_prioridad_pago_x_cuota_convenio", FetchMode.JOIN).add(Expression.eq("tbConvenioRecibosCargosPK.idCorrConvenioDocumentos", idCorrConveniosDocumentos)).addOrder(order);
            tbConvenioRecibosCargos = createCriteria.list();
             */
            //error para mas de un recibo, @id idconcepto se repite. necesita anotacion para clave compuesta
            //Query consulta = s.getNamedQuery("TableBeanBinding_TbConvenioRecibosCargos.buscartbconvenioreciboscargosxprioridad").setLong(0, idCorrConveniosDocumentos);
            //List<TableBeanBinding_TbConvenioRecibosCargos> listAux = consulta.list();

            Query query1 = s.createSQLQuery("SELECT cast(COUNT(*) as int) FROM "
                    + "	tb_convenio_recibos_cargos crc LEFT JOIN"
                    + "	tb_concepto_prioridad_pago_x_cuota_convenio cppcc"
                    + "	on crc.id_concepto=cppcc.id_concepto "
                    + "	where id_corr_convenio_documentos= "+tbConvenioRecibos.getIdCorrConvenioDocumentos()+" AND cppcc.id_concepto IS NULL");
            if (query1 != null) {
                Integer faltantes = (Integer) query1.uniqueResult();
                if (faltantes > 0) {
                    throw new Exception("FALTA DEFINIR PRIORIDAD DE " + faltantes + " CONCEPTO(S) DEL RECIBO DE CONVENIO " + tbConvenioRecibos.getIdCorrConvenioDocumentos());
                } else {
                    Query query = s.createSQLQuery("select * from sp_rec_buscartbconvenioreciboscargosxprioridad(?)").setLong(0, tbConvenioRecibos.getIdCorrConvenioDocumentos());
                    if (query != null) {
                        List<TableBeanBinding_TbConvenioRecibosCargos> listAux = query.setResultTransformer(Transformers.aliasToBean(TableBeanBinding_TbConvenioRecibosCargos.class)).list();
                        if (listAux != null) {
                            tbConvenioRecibosCargos = new ArrayList<TbConvenioRecibosCargos>();
                            for (int i = 0; i < listAux.size(); i++) {
                                TableBeanBinding_TbConvenioRecibosCargos aux = listAux.get(i);
                                TbConvenioRecibosCargos tcrc = new TbConvenioRecibosCargos();
                                tcrc.setConceptoCargo(aux.getConceptoCargo());
                                tcrc.setFlagPendiente(aux.isFlagPendiente());
                                tcrc.setIdConcepto(aux.getIdConcepto().longValue());
                                tcrc.setIdCorrConvenioRecibosCargos(aux.getCorrConvenioRecibosCargos().longValue());
                                tcrc.setMontoPendienteActual(aux.getMontoPendienteActual());
                                tcrc.setMontoPendienteOriginal(aux.getMontoPendienteOriginal());
                                tcrc.setNumServicio(aux.getNumServicio()!=null?aux.getNumServicio().longValue():null);
                                if(aux.getIdConvenio()!= null){
                                    tcrc.setIdConvenio(aux.getIdConvenio().longValue());
                                    tcrc.setNumCuota(aux.getNumCuota());
                                }
                                tcrc.setTbConvenioRecibos(tbConvenioRecibos);
                                tbConvenioRecibosCargos.add(tcrc);
                            }
                        }
                    }

                }
            }




//            String sql;
//            sql = "select * from sp_cat_getManzanasBySectorComercial(?,?,?)";
//            Query q = s.createSQLQuery(sql).setInteger(0, idProvincia).setInteger(1, idDistrito).setInteger(2, idSectorComercial).setResultTransformer(Transformers.aliasToBean(ca_TableBeanBinding_ManzanasBySectorComercial.class));
//            if (q.list() != null) {
//                lista = q.list();
//                Collections.sort(lista);
//            }


            /*
            String sql = "select crc.id_corr_convenio_documentos, crc.id_concepto, crc.num_servicio, crc.concepto_cargo"
            + "crc.monto_pendiente_original, crc.monto_pendiente_actual, crc.flag_pendiente"
            + "from tb_convenio_recibos_cargos crc inner join"
            + "tb_concepto_prioridad_pago_x_cuota_convenio cppcc"
            + "on crc.id_concepto=cppcc.id_concepto"
            + "where id_corr_convenio_documentos=?"
            + "order by cppcc.prioridad desc";
            Query query=s.createSQLQuery(sql).setParameter(0, idCorrConveniosDocumentos);
            tbConvenioRecibosCargos=query.list();
             * */

        } catch (Exception e) {
            throw e;
        }
        return tbConvenioRecibosCargos;

    }
    
    @Override
    public List<TbConvenioRecibosCargos> buscarTbConvenioRecibosCargosXIdCorrConvDocumento(Session s, Long idCorrConvenioDocumentos) throws Exception {
        List<TbConvenioRecibosCargos> tbConvenioRecibosCargos = null;
        try {

            Query query = s.createSQLQuery("select * from sp_rec_buscartbconvenioreciboscargosparafraccionamiento(?)").setLong(0, idCorrConvenioDocumentos);
                    if (query != null) {
                        List<TableBeanBinding_TbConvenioRecibosCargosFraccionamiento> listAux = query.setResultTransformer(Transformers.aliasToBean(TableBeanBinding_TbConvenioRecibosCargosFraccionamiento.class)).list();
                        if (listAux != null) {
                            tbConvenioRecibosCargos = new ArrayList<TbConvenioRecibosCargos>();
                            for (int i = 0; i < listAux.size(); i++) {
                                TableBeanBinding_TbConvenioRecibosCargosFraccionamiento aux = listAux.get(i);
                                TbConvenioRecibosCargos tcrc = new TbConvenioRecibosCargos();
                                if("1".equals(aux.getIdEstadoConvenioT())){//siempre debe de estar activo
                                    tcrc.setConceptoCargo(aux.getConceptoCargo());
                                    tcrc.setFlagPendiente(aux.isFlagPendiente());
                                    tcrc.setIdConcepto(aux.getIdConcepto().longValue());
                                    tcrc.setIdCorrConvenioRecibosCargos(aux.getCorrConvenioRecibosCargos().longValue());
                                    tcrc.setMontoPendienteActual(aux.getMontoPendienteActual());
                                    tcrc.setMontoPendienteOriginal(aux.getMontoPendienteOriginal());
                                    tcrc.setNumServicio(aux.getNumServicio()!=null?aux.getNumServicio().longValue():null);
                                    if(aux.getIdConvenio()!= null){
                                        tcrc.setIdConvenio(aux.getIdConvenio().longValue());
                                        tcrc.setNumCuota(aux.getNumCuota());
                                    }
                                    tbConvenioRecibosCargos.add(tcrc);
                                }else{
                                    throw new Exception("NO SE PUEDE ANULAR EL FRACCIONAMIENTO PORQUE EL CONVENIO POR DEUDA Nro " + aux.getIdConvenio() +" NO ESTA ACTIVO");
                                }

                            }
                        }
                    }
        } catch (Exception e) {
            throw e;
        }
        return tbConvenioRecibosCargos;

    }
}
