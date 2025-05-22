/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.dao;

import comercial.entity.TbQueja;
import comercial.entity.TbQuejaPruebas;
import comercial.dao.entity.TbReclamoFacadeLocal;
import comercial.entity.TbQuejaSolicitante;
import comercial.entity.TbReclamo;
import comercial.entity.TbReclamoDetalleRecibos;
import comercial.entity.TbReclamoInspeccionExterna;
import comercial.entity.TbReclamoInspeccionInterna;
import comercial.entity.TbReclamoInspeccionInternaInstalaciones;
import comercial.entity.TbReclamoInspeccionPersona;
import comercial.entity.TbReclamoMedidorPc;
import comercial.entity.TbReclamoMesesReclamados;
import comercial.entity.TbReclamoPruebas;
import comercial.entity.TbReclamoSolicitante;
import comercial.entity.TbReclamoActaExtrajudicial;
import comercial.entity.TbRecursoApelacion;
import comercial.entity.TbSeguimientoReclamos;
import comercial.entity.TbSeguimientoRecursoApelacion;
import comercial.entity.TbSeguimientoRecursoReconsideracion;
import comercial.entity.TbSolicitudAplicacion;
import comercial.entity.TbSolicitudAplicacionMesesRefacturar;
import comercial.helper.Parametro;
import java.math.BigInteger;
import java.text.ParseException;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import pojo.TableBeanBinding_Recurso_Apelacion;
import pojo.ca_TableBeanBinding_ReclamosPendientes;

/**
 *
 * @author jacosta
 */
public interface ReclamoDaoLocal {

    public void registrarReclamo(Session s, TbReclamo tbReclamo, TbReclamoSolicitante tbReclamoSolicitante, List<TbReclamoDetalleRecibos> listaTbReclamoDetalleRecibos, TbReclamoMedidorPc tbReclamoMedidorPc, List<TbReclamoPruebas> listaReclamoPruebases, List<TbReclamoMesesReclamados> listaMesesReclamados, TbReclamoInspeccionExterna TbReclamoInspeccionExterna, TbReclamoInspeccionPersona TbReclamoInspeccionPersona, TbReclamoInspeccionInterna tbReclamoInspeccionInterna) throws Exception;

    public void derivarReclamo(Session s, TbSeguimientoReclamos tbSeguimientoReclamos) throws HibernateException;

    public int buscarIdAreaActualReclamo(Session s, long numReclamo);
    /* En TbReclamoFacade.java
    public TbSeguimientoReclamos buscarUltimoSeguimientoReclamo(Session s, long numReclamo);
    
    public TbSeguimientoRecursoReconsideracion buscarUltimoSeguimientoRecursoReconsideracion(Session s, long numRecursoReconsideracion);
    
    public TbSeguimientoRecursoApelacion buscarUltimoSeguimientoRecursoApelacion(Session s, long numRecursoApelacion);
    */
    public TbReclamoInspeccionInterna buscarTbReclamoInspeccionInterna(Session s, Integer tipoBusqueda, Long numDocumento) throws Exception;

    public TbReclamoInspeccionExterna buscarTbReclamoInspeccionExterna(Session s, Integer tipoBusqueda, Long numDocumento) throws Exception;

    public TbReclamoInspeccionPersona buscarTbReclamoInspeccionPersona(Session s, Long idInspeccionPersona) throws Exception;

    public List<TbReclamoInspeccionInternaInstalaciones> buscarInspeccionInternaInstalaciones(Session s, Long idCorrReclamoInspeccionInterna) throws Exception;

    public void guardarInspeccionInternaExterna(Session s, TbReclamoInspeccionInterna trii, TbReclamoInspeccionPersona tripi, TbReclamoInspeccionExterna trie, List<TbReclamoInspeccionInternaInstalaciones> instalaciones);

    public BigInteger obtenerCorrelativoNotificacionInspeccion(Session s);

    public BigInteger obtenerCorrelativoNotificacionAudiencia(Session s);

    public List<ca_TableBeanBinding_ReclamosPendientes> obtenerReclamosPendientes(Session s, long numDoc, Parametro tipoDocReclamo, String idArea,int idProvincia, int idDistrito, String fechaInicial, String fechaFinal, Integer estadoProblema)throws ParseException;

    public Long guardarSolicitudAplicacion(Session s, TbRecursoApelacion ra , TbSolicitudAplicacion tsa, List<TbSolicitudAplicacionMesesRefacturar> list)throws Exception;
    
    public TbSolicitudAplicacion buscarSolicitudAplicacionPorNumRecursoApelacion(Session s, Long numRecursoApelacion) ;
    
    public TableBeanBinding_Recurso_Apelacion buscarTableBeanBindingRecursoApelacion(Session s, long numApelacion)throws Exception;
    
    public Long registrarActaExtrajudicial(Session s, TbReclamoActaExtrajudicial tbReclamoActaExtrajudicial, TbReclamoFacadeLocal tbReclamoFacadeLocal)throws Exception;    

    public Boolean registrarQueja(Session s, TbQueja tbQueja,TbQuejaSolicitante tbQuejaSolicitante,List<TbQuejaPruebas> listaQuejaPruebas) throws Exception;

}
