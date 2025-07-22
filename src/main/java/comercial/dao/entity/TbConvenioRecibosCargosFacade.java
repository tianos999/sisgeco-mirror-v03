package comercial.dao.entity;

import comercial.entity.TbConvenioRecibos;
import comercial.entity.TbConvenioRecibosCargos;
import comercial.helper.Parametro;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.query.Query;
import org.hibernate.Session;
import org.hibernate.annotations.Parameter;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;

import pojo.TableBeanBinding_TbConvenioRecibosCargos;
import pojo.TableBeanBinding_TbConvenioRecibosCargosFraccionamiento;

/**
 *
 * @author test
 */
@Repository
public class TbConvenioRecibosCargosFacade extends AbstractFacade<TbConvenioRecibosCargos> implements TbConvenioRecibosCargosFacadeLocal {

    public TbConvenioRecibosCargosFacade() {
        super(TbConvenioRecibosCargos.class);
    }

    @Override
    public List<TbConvenioRecibosCargos> buscarTbConvenioRecibosCargosXIdCorrConvDoc(Session s, Long idCorrConveniosDocumentos) throws RuntimeException {
        List<TbConvenioRecibosCargos> tbConvenioRecibosCargos = null;
        try {
        	
            String hql = """
				FROM TbConvenioRecibosCargos tbConvenioRecibosCargos
				WHERE tbConvenioRecibosCargos.tbConvenioRecibosCargosPK.idCorrConvenioDocumentos = :tbConvenioRecibosCargosPK.idCorrConvenioDocumentos
				ORDER BY tbConvenioRecibosCargos.tbConvenioRecibosCargosPK.idConcepto
        			""";
        	
            Query<TbConvenioRecibosCargos> createCriteria = s.createQuery(hql, TbConvenioRecibosCargos.class)
        		.setParameter("tbConvenioRecibosCargosPK.idCorrConvenioDocumentos", idCorrConveniosDocumentos);
            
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

            Query query1 = s.createNativeQuery("SELECT cast(COUNT(*) as int) FROM "
                    + "	tb_convenio_recibos_cargos crc LEFT JOIN"
                    + "	tb_concepto_prioridad_pago_x_cuota_convenio cppcc"
                    + "	on crc.id_concepto=cppcc.id_concepto "
                    + "	where id_corr_convenio_documentos= "+tbConvenioRecibos.getIdCorrConvenioDocumentos()+" AND cppcc.id_concepto IS NULL");
            
            if (query1 != null) {
                Integer faltantes = (Integer) query1.uniqueResult();
                if (faltantes > 0) {
                    throw new Exception("FALTA DEFINIR PRIORIDAD DE " + faltantes + " CONCEPTO(S) DEL RECIBO DE CONVENIO " + tbConvenioRecibos.getIdCorrConvenioDocumentos());
                } else {
                    Query query = s.createNativeQuery("select * from sp_rec_buscartbconvenioreciboscargosxprioridad(?)")
                		.setParameter(0, tbConvenioRecibos.getIdCorrConvenioDocumentos());
                    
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
        } catch (Exception e) {
            throw e;
        }
        return tbConvenioRecibosCargos;

    }
    
    @Override
    public List<TbConvenioRecibosCargos> buscarTbConvenioRecibosCargosXIdCorrConvDocumento(Session s, Long idCorrConvenioDocumentos) throws Exception {
        List<TbConvenioRecibosCargos> tbConvenioRecibosCargos = null;
        try {

            Query query = s.createNativeQuery("select * from sp_rec_buscartbconvenioreciboscargosparafraccionamiento(?)")
        		.setParameter(0, idCorrConvenioDocumentos);
            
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

	@Override
	public List<TbConvenioRecibosCargos> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
