package comercial.dao.entity;

import comercial.entity.TbCierreCajero;
import comercial.entity.TbRecaudacionDiaria;
import comercial.helper.Parametro;
import helper.Fecha;
import helper.Funciones;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;
import pojo.RecaudacionDiaria;

/**
 *
 * @author pablojesus
 */
@Repository
public class TbRecaudacionDiariaFacade extends AbstractFacade<TbRecaudacionDiaria> implements TbRecaudacionDiariaFacadeLocal {

    public TbRecaudacionDiariaFacade() {
        super(TbRecaudacionDiaria.class);
    }

    @Override
    public List<TbRecaudacionDiaria> buscarPorRecaudadorFecha(Session s, String dniRecaudador, Date dia) throws RuntimeException {
        List<TbRecaudacionDiaria> lista;
        Fecha f = new Fecha(dia);
        Calendar fi = f.getCalendar();
        fi.add(Calendar.DATE, -1);
        Calendar ff = f.getCalendar();
        ff.add(Calendar.DATE, 1);
        
        //PARA CONTEMPLAR CASO EN QUE RECAUDADOR PUEDE COBRAR EN MAS DE UNA OFICINA POR DIA
        
        String sql = """
                select r.tbRecaudadorPK.idCorrOficinaRecaudacion 
                from TbRecaudador r 
                where r.tbRecaudadorPK.dniRecaudador = :dniRecaudador
                """;
        
        Long idCorrOficinaRecaudacion = s.createQuery(sql, Long.class)
            .setParameter("dniRecaudador", dniRecaudador)
            .uniqueResult();
        
        String hql = """
    		from TbRecaudacionDiaria as o 
    		where o.dniRecaudador = :dniRecaudador 
    		and o.fecha between :fechaInicio and :fechaFin and o.idCorrOficinaRecaudacion = :idCorrOficinaRecaudacion""";
        
        Query<TbRecaudacionDiaria> criteria = s.createQuery(hql, TbRecaudacionDiaria.class);
        criteria.setParameter("dniRecaudador", dniRecaudador);
        criteria.setParameter("fechaInicio", fi.getTime());
        criteria.setParameter("fechaFin", ff.getTime());
        criteria.setParameter("idCorrOficinaRecaudacion", idCorrOficinaRecaudacion);
        lista = criteria.list();
        
        return lista;
    }

    @Override
    public List<TbRecaudacionDiaria> buscarRecaudacionPorOficinaFecha(Session s, long idCorrOficinaRecaudacion, Date dia) {
        List<TbRecaudacionDiaria> lista;
        Fecha f = new Fecha(dia);
        Calendar fi = f.getCalendar();
        fi.add(Calendar.DATE, -1);
        Calendar ff = f.getCalendar();
        ff.add(Calendar.DATE, 1);
        
        String hql = """
			from TbRecaudacionDiaria as o
			where o.idCorrOficinaRecaudacion = :idCorrOficinaRecaudacion
			and o.fecha between :fechaInicio and :fechaFin
			order by o.fecha, o.dniRecaudador
    		""";
        
        Query<TbRecaudacionDiaria> criteria = s.createQuery(hql, TbRecaudacionDiaria.class);
        criteria.setParameter("idCorrOficinaRecaudacion", idCorrOficinaRecaudacion);
        criteria.setParameter("fechaInicio", fi.getTime());
        criteria.setParameter("fechaFin", ff.getTime());
        lista = criteria.list();
        
        return lista;
    }

    @Override
    public List<String> buscarDnisRecaudadoresConOperacion(Session s, Date time, long idCorrOficinaRecaudacion) throws RuntimeException {
        Fecha f = new Fecha(time, Fecha.DATE_FORMAT_SIMPLE);
        List<String> listaDnis = null;
        String sql = "select distinct dni_recaudador from tb_recaudacion_diaria where id_corr_oficina_recaudacion= " + idCorrOficinaRecaudacion + " and fecha = '" + f.getFecha() + "'";
        verlog.debug(sql);
        
        Query query = s.createNativeQuery(sql);
        //query.addScalar("dni_recaudador", Hibernate.STRING); // TODO JAFETH
        
        List list = query.list();
        
        if (list != null) {
            listaDnis = new ArrayList<String>(list.size());
            for (Object object : list) {
                listaDnis.add(object.toString());
            }
        }
        
        return listaDnis;
    }

    @Override
    public TbRecaudacionDiaria buscarUltimaRecaudacionRecaudadorADia(Session s, String dniRecaudador, Date dia) {
        TbRecaudacionDiaria tbRecaudacionDiaria = null;
        Calendar instance = Calendar.getInstance();
        instance.setTime(dia);
        Funciones.setHoraCero(instance);
        dia.setTime(instance.getTimeInMillis());
        
        String hql = """
    		from TbRecaudacionDiaria as o 
    		where o.dniRecaudador = :dni 
    		and o.fecha <= :fecha 
    		order by fecha desc
    		""";
        
        Query<TbRecaudacionDiaria> createQuery = s.createQuery(hql, TbRecaudacionDiaria.class)
    		.setParameter("dni", dniRecaudador)
    		.setParameter("fecha", dia)
    		.setMaxResults(1);
       
        Object uniqueResult = createQuery.uniqueResult();
        
        if(uniqueResult!= null){
            tbRecaudacionDiaria = (TbRecaudacionDiaria) uniqueResult;
        }
        return tbRecaudacionDiaria;
    }
    
    @Override
    public TbRecaudacionDiaria buscarUltimaRecaudacionOficinaADia(Session s, long idOficina, Date dia) {
        TbRecaudacionDiaria tbRecaudacionDiaria = null;
        Calendar instance = Calendar.getInstance();
        instance.setTime(dia);
        Funciones.setHoraCero(instance);
        dia.setTime(instance.getTimeInMillis());
        
        String hql = """
    		from TbRecaudacionDiaria as o 
    		where o.idCorrOficinaRecaudacion = :idOficina 
    		and o.fecha <= :fecha 
    		order by fecha desc
    		""";
        
        Query<TbRecaudacionDiaria> createQuery = s.createQuery(hql, TbRecaudacionDiaria.class)
    		.setParameter("idOficina", idOficina)
    		.setParameter("fecha", dia)
    		.setMaxResults(1);
       
        TbRecaudacionDiaria uniqueResult = createQuery.uniqueResult();
        
        if (uniqueResult != null) {
            tbRecaudacionDiaria = uniqueResult;
        }
        return tbRecaudacionDiaria;
    }
    
    @Override
    public Long buscarTbRecaudacionDiariaPorTicket(Session s, Long idCorrTicket) throws RuntimeException{
        Long numTicket=null;
        Query q = s.createQuery("from TbRecaudacionDiaria as o where o.idCorrTicket = :idCorrTicket")
    		.setParameter("idCorrTicket", idCorrTicket)
    		.setMaxResults(1);
        
        TbRecaudacionDiaria rd= (TbRecaudacionDiaria)q.uniqueResult();
        
        if(rd!=null)numTicket=rd.getIdCorrTicket();
        return  numTicket;
    }
    
    @Override
    public RecaudacionDiaria obtenerDatosArchivoBcoProcesado(Session s, String planillaEntFin, Integer idEntFin) throws Exception{
        RecaudacionDiaria datos = null;
        TbRecaudacionDiaria trd;
        
        String hql = """
			FROM TbRecaudacionDiaria t "
			WHERE t.planillaEntidadFinanciera = :planillaEntFin 
			AND id_entidad_financiera = :idEntFin
			""";
        
        trd = (TbRecaudacionDiaria)s.createQuery(hql)
                .setParameter("planillaEntFin", planillaEntFin)
                .setParameter("idEntFin", idEntFin.shortValue())
                .setMaxResults(1)
                .uniqueResult();
        
        if(trd != null){
            datos = new RecaudacionDiaria();
            datos.setDniRecaudador(trd.getDniRecaudador());
            datos.setFecha(trd.getFecha());
        }
        
        return datos;
    }
    
    @Override
    public TbRecaudacionDiaria buscarTbRecaudacionDiariaPorCodigoRecibo(Session s, Integer idTipoDoc, String serie, String codigo, String verificacion) throws RuntimeException{
        TbRecaudacionDiaria tbRecaudacionDiaria;
        
        String hql = """
			FROM TbRecaudacionDiaria t
			WHERE t.idTipoDocumentoPagado = :idTipoDocumentoPagado
			AND t.documentoSerie = :documentoSerie
			AND t.documentoCodigo = :documentoCodigo
			AND t.documentoVerificacion = :documentoVerificacion
			ORDER BY t.idCorrTicket DESC
			""";
        
        tbRecaudacionDiaria = (TbRecaudacionDiaria) s.createQuery(hql, TbRecaudacionDiaria.class)
                .setParameter("idTipoDocumentoPagado", idTipoDoc)
                .setParameter("documentoSerie", serie)
                .setParameter("documentoCodigo", codigo)
                .setParameter("documentoVerificacion", verificacion)
                .setMaxResults(1)
                .uniqueResult();
                
        return  tbRecaudacionDiaria;
    }
    
    @Override
    public TbRecaudacionDiaria buscarPorTicket(Session s, Long idCorrTicket) throws RuntimeException {
    	
        String hql = """
			FROM TbRecaudacionDiaria t
			WHERE t.idCorrTicket = :idCorrTicket
			ORDER BY t.idCorrRecaudacionDiaria ASC
			""";
    	
        return (TbRecaudacionDiaria) s.createQuery(hql, TbRecaudacionDiaria.class)
                .setParameter("idCorrTicket", idCorrTicket)
                .setMaxResults(1)
                .uniqueResult();
    }
    
    @Override
    public TbRecaudacionDiaria buscarPorDocumento(Session s, String serie, String codigo, String verificacion) throws RuntimeException {
        
        String hql = """
			FROM TbRecaudacionDiaria t
			WHERE t.documentoSerie = :documentoSerie
			AND t.documentoCodigo = :documentoCodigo
			AND t.documentoVerificacion = :documentoVerificacion
			ORDER BY t.idCorrRecaudacionDiaria ASC
			""";
    	
    	return (TbRecaudacionDiaria) s.createQuery(hql, TbRecaudacionDiaria.class)
                .setParameter("documentoSerie", serie)
                .setParameter("documentoCodigo", codigo)
                .setParameter("documentoVerificacion", verificacion)
                .setMaxResults(1)
                .uniqueResult();
    }
    
    @Override
    public List<TbRecaudacionDiaria> obtenerRecibosPorTicket(Session s, Long idCorrTicket)throws Exception{
        
        String hql = """
			FROM TbRecaudacionDiaria t
			WHERE t.idCorrTicket = :idCorrTicket
			order by t.idCorrRecaudacionDiaria ASC
			""";
    	
    	return s.createQuery(hql, TbRecaudacionDiaria.class)
			.setParameter("idCorrTicket", idCorrTicket)
			.list();
    }
    
    @Override
    public List<TbRecaudacionDiaria> obtenerRecaudacionPorDepositoYRecaudador(Session s, Long idCorrDeposito, String dniRecaudador)throws Exception{
        
        String hql = """
			FROM TbRecaudacionDiaria t
			WHERE t.idCorrTicket = :idCorrTicket
			order by t.idCorrRecaudacionDiaria ASC
			""";
    	
    	return s.createQuery(hql, TbRecaudacionDiaria.class)
			.setParameter("tbDepositosComerciales.idCorrDepositosComerciales", idCorrDeposito)
			.setParameter("dniRecaudador", dniRecaudador)
			.list();
    }
    
    @Override
    public List<TbRecaudacionDiaria> buscarRecaudacionPorOficinaFechaRecaudadoresNoElectronicos(Session s, long idCorrOficinaRecaudacion, Date dia) {
        List<TbRecaudacionDiaria> lista;
        List<TbRecaudacionDiaria> listaFiltrada = new ArrayList<TbRecaudacionDiaria>();
        Boolean cajeroElectronicoVISANETCerroCaja = Boolean.FALSE;
        Boolean cajeroElectronicoCAJAPIURACerroCaja = Boolean.FALSE;
        Boolean cajeroElectronicoBILLETERAVIRTUALVISANET = Boolean.FALSE;
        Boolean cajeroElectronicoPAGOPROGRAMADOVISANET = Boolean.FALSE;
        Boolean cajeroElectronicoREDDIGITAL = Boolean.FALSE;
        Boolean cajeroElectronicoSCOTIABANK = Boolean.FALSE;
        Boolean cajeroElectronicoBANCODECREDITO = Boolean.FALSE;
        Boolean cajeroElectronicoCAJASULLANA = Boolean.FALSE;
        Boolean cajeroElectronicoBANCOCONTINENTAL = Boolean.FALSE;
        Boolean cajeroElectronicoAPPGOTITAS = Boolean.FALSE;
        Boolean cajeroElectronicoCAJAAREQUIPA = Boolean.FALSE;
        Fecha f = new Fecha(dia);
        Calendar fi = f.getCalendar();
        fi.add(Calendar.DATE, -1);
        Calendar ff = f.getCalendar();
        ff.add(Calendar.DATE, 1);
        
        String hql = """
			from TbRecaudacionDiaria as o
			where o.idCorrOficinaRecaudacion = :idCorrOficinaRecaudacion
			and o.fecha between :fechaInicio and :fechaFin
			order by o.fecha, o.dniRecaudador
			""";
        
        Query<TbRecaudacionDiaria> criteria = s.createQuery(hql, TbRecaudacionDiaria.class);
        criteria.setParameter("idCorrOficinaRecaudacion", idCorrOficinaRecaudacion);
        criteria.setParameter("fechaInicio", fi.getTime());
        criteria.setParameter("fechaFin", ff.getTime());
        lista = criteria.list();
        
        if(lista!= null && !lista.isEmpty()){
            String dniRecaudadorElectronico_VISANET = Parametro.codRecaudadorVISANET.getVal();
            String dniRecaudadorElectronico_CAJAPIURA = Parametro.codRecaudadorCAJAPIURA.getVal();
            String dniRecaudadorElectronico_BILLETERAVIRTUALVISANET = Parametro.codRecaudadorBILLETERAVIRTUALVISANET.getVal();
            String dniRecaudadorElectronico_PAGOPROGRAMADOVISANET = Parametro.codRecaudadorPAGOPROGRAMADOVISANET.getVal();
            String dniRecaudadorElectronico_REDDIGITAL = Parametro.codRecaudadorREDDIGITAL.getVal();
            String dniRecaudadorElectronico_SCOTIABANK = Parametro.codRecaudadorSCOTIABANK.getVal();
            String dniRecaudadorElectronico_BANCODECREDITO = Parametro.codRecaudadorBANCODECREDITO.getVal();
            String dniRecaudadorElectronico_CAJASULLANA = Parametro.codRecaudadorCAJASULLANA.getVal();
            String dniRecaudadorElectronico_BANCOCONTINENTAL = Parametro.codRecaudadorBANCOCONTINENTAL.getVal();
            String dniRecaudadorElectronico_APPGOTITAS = Parametro.codRecaudadorAPPGOTITAS.getVal();
            String dniRecaudadorElectronico_CAJAAREQUIPA = Parametro.codRecaudadorCAJAAREQUIPA.getVal();
            cajeroElectronicoVISANETCerroCaja = this.cajeroElectronicoCerroCajaSegunDiaACerrar(s, dniRecaudadorElectronico_VISANET, dia);
            cajeroElectronicoCAJAPIURACerroCaja = this.cajeroElectronicoCerroCajaSegunDiaACerrar(s, dniRecaudadorElectronico_CAJAPIURA, dia);
            cajeroElectronicoBILLETERAVIRTUALVISANET = this.cajeroElectronicoCerroCajaSegunDiaACerrar(s, dniRecaudadorElectronico_BILLETERAVIRTUALVISANET, dia);
            cajeroElectronicoPAGOPROGRAMADOVISANET = this.cajeroElectronicoCerroCajaSegunDiaACerrar(s, dniRecaudadorElectronico_PAGOPROGRAMADOVISANET, dia);
            cajeroElectronicoREDDIGITAL = this.cajeroElectronicoCerroCajaSegunDiaACerrar(s, dniRecaudadorElectronico_REDDIGITAL, dia);
            cajeroElectronicoSCOTIABANK = this.cajeroElectronicoCerroCajaSegunDiaACerrar(s, dniRecaudadorElectronico_SCOTIABANK, dia);
            cajeroElectronicoBANCODECREDITO = this.cajeroElectronicoCerroCajaSegunDiaACerrar(s, dniRecaudadorElectronico_BANCODECREDITO, dia);
            cajeroElectronicoCAJASULLANA = this.cajeroElectronicoCerroCajaSegunDiaACerrar(s, dniRecaudadorElectronico_CAJASULLANA, dia);
            cajeroElectronicoBANCOCONTINENTAL = this.cajeroElectronicoCerroCajaSegunDiaACerrar(s, dniRecaudadorElectronico_BANCOCONTINENTAL, dia);
            cajeroElectronicoAPPGOTITAS = this.cajeroElectronicoCerroCajaSegunDiaACerrar(s, dniRecaudadorElectronico_APPGOTITAS, dia);
            cajeroElectronicoCAJAAREQUIPA = this.cajeroElectronicoCerroCajaSegunDiaACerrar(s, dniRecaudadorElectronico_CAJAAREQUIPA, dia);
            
            for(TbRecaudacionDiaria tbRecaudacionDiaria : lista){
                String dniRecaudador = tbRecaudacionDiaria.getDniRecaudador();
                Parametro parametro = Parametro.getRecaudadorElectronico(dniRecaudador);
                if(parametro == null){//NO ES RECAUDADOR ELECTRONICO
                    listaFiltrada.add(tbRecaudacionDiaria);
                }else{
                    boolean agregarRecaudacionRecaudadorElectronico = agregarRecaudacionRecaudadorElectronico(dniRecaudador, dniRecaudadorElectronico_VISANET, cajeroElectronicoVISANETCerroCaja);
                    if(agregarRecaudacionRecaudadorElectronico){
                        listaFiltrada.add(tbRecaudacionDiaria);
                    }
                    agregarRecaudacionRecaudadorElectronico = agregarRecaudacionRecaudadorElectronico(dniRecaudador, dniRecaudadorElectronico_CAJAPIURA, cajeroElectronicoCAJAPIURACerroCaja);
                    if(agregarRecaudacionRecaudadorElectronico){
                        listaFiltrada.add(tbRecaudacionDiaria);
                    }
                    agregarRecaudacionRecaudadorElectronico = agregarRecaudacionRecaudadorElectronico(dniRecaudador, dniRecaudadorElectronico_BILLETERAVIRTUALVISANET, cajeroElectronicoBILLETERAVIRTUALVISANET);
                    if(agregarRecaudacionRecaudadorElectronico){
                        listaFiltrada.add(tbRecaudacionDiaria);
                    }
                    agregarRecaudacionRecaudadorElectronico = agregarRecaudacionRecaudadorElectronico(dniRecaudador, dniRecaudadorElectronico_PAGOPROGRAMADOVISANET, cajeroElectronicoPAGOPROGRAMADOVISANET);
                    if(agregarRecaudacionRecaudadorElectronico){
                        listaFiltrada.add(tbRecaudacionDiaria);
                    }
                    agregarRecaudacionRecaudadorElectronico = agregarRecaudacionRecaudadorElectronico(dniRecaudador, dniRecaudadorElectronico_REDDIGITAL, cajeroElectronicoREDDIGITAL);
                    if(agregarRecaudacionRecaudadorElectronico){
                        listaFiltrada.add(tbRecaudacionDiaria);
                    }
                    agregarRecaudacionRecaudadorElectronico = agregarRecaudacionRecaudadorElectronico(dniRecaudador, dniRecaudadorElectronico_SCOTIABANK, cajeroElectronicoSCOTIABANK);
                    if(agregarRecaudacionRecaudadorElectronico){
                        listaFiltrada.add(tbRecaudacionDiaria);
                    }
                    agregarRecaudacionRecaudadorElectronico = agregarRecaudacionRecaudadorElectronico(dniRecaudador, dniRecaudadorElectronico_BANCODECREDITO, cajeroElectronicoBANCODECREDITO);
                    if(agregarRecaudacionRecaudadorElectronico){
                        listaFiltrada.add(tbRecaudacionDiaria);
                    }
                    agregarRecaudacionRecaudadorElectronico = agregarRecaudacionRecaudadorElectronico(dniRecaudador, dniRecaudadorElectronico_CAJASULLANA, cajeroElectronicoCAJASULLANA);
                    if(agregarRecaudacionRecaudadorElectronico){
                        listaFiltrada.add(tbRecaudacionDiaria);
                    }
                    agregarRecaudacionRecaudadorElectronico = agregarRecaudacionRecaudadorElectronico(dniRecaudador, dniRecaudadorElectronico_BANCOCONTINENTAL, cajeroElectronicoBANCOCONTINENTAL);
                    if(agregarRecaudacionRecaudadorElectronico){
                        listaFiltrada.add(tbRecaudacionDiaria);
                    }
                    agregarRecaudacionRecaudadorElectronico = agregarRecaudacionRecaudadorElectronico(dniRecaudador, dniRecaudadorElectronico_APPGOTITAS, cajeroElectronicoAPPGOTITAS);
                    if(agregarRecaudacionRecaudadorElectronico){
                        listaFiltrada.add(tbRecaudacionDiaria);
                    }
                    agregarRecaudacionRecaudadorElectronico = agregarRecaudacionRecaudadorElectronico(dniRecaudador, dniRecaudadorElectronico_CAJAAREQUIPA, cajeroElectronicoCAJAAREQUIPA);
                    if(agregarRecaudacionRecaudadorElectronico){
                        listaFiltrada.add(tbRecaudacionDiaria);
                    }
                }
            }
        }
        return listaFiltrada;
    }
    
    private boolean agregarRecaudacionRecaudadorElectronico(String dniRecaudador, String dniRecaudadorElectronico, boolean cajeroElectronicoCerroCaja){
        Boolean agregarRecaudacionRecaudadorElectronico = Boolean.FALSE;
        if(dniRecaudador.equals(dniRecaudadorElectronico) && cajeroElectronicoCerroCaja){
            agregarRecaudacionRecaudadorElectronico = Boolean.TRUE;
        }
        return agregarRecaudacionRecaudadorElectronico;
    }
    private boolean cajeroElectronicoCerroCajaSegunDiaACerrar(Session s, String dniCajero, Date diaACerrar){
        Boolean cerroCaja = Boolean.FALSE;
        TbCierreCajero ultimoCierreCajero;
        
        String hql = """
                from TbCierreCajero as o 
                where o.dniRecaudador = :dniCajero 
                order by o.idCorrCierreOperador desc""";
        
        ultimoCierreCajero = s.createQuery(hql, TbCierreCajero.class)
            .setParameter("dniCajero", dniCajero)
            .setMaxResults(1)
            .uniqueResult();
        
        if (ultimoCierreCajero != null) {
            String fechaCierre = new Fecha(diaACerrar).getFecha();
            String fechaUltimoCierreCajero = new Fecha(ultimoCierreCajero.getFecha()).getFecha();
            if (fechaCierre.equals(fechaUltimoCierreCajero)) {
                cerroCaja = Boolean.TRUE;
            }
        }
        return cerroCaja;
    }
}
