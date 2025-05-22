/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.facade;

import comercial.entity.TbOficioRemisionExpedienteASunass;
import comercial.entity.TbReclamosResolucionesExtemporaneas;
import comercial.entity.TbRecursoApelacion;
import comercial.entity.TbRecursoApelacionPruebas;
import comercial.entity.TbRecursoApelacionSolicitante;
import comercial.entity.TbRecursoReconsideracion;
import comercial.entity.TbRecursoReconsideracionPruebas;
import comercial.entity.TbRecursoReconsideracionSolicitante;
import comercial.entity.TbSeguimientoRecursoApelacion;
import comercial.entity.TbSeguimientoRecursoReconsideracion;
import exceptions.ExceptionComercial;
import exceptions.ExceptionReclamos;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.DatosDerivarReclamo;
import pojo.ReclamoAtencion;
import pojo.ReclamoParaReconsideracion;
import reclamos.business.ApelacionBusinessLocal;
import reclamos.business.ReconsideracionBusinessLocal;
import to.TO_SeguimientoReclamo;

/**
 *
 * @author pjatoche
 */
public class ReconsideracionFacade implements ReconsideracionFacadeLocal {

    @Autowired
    private ReconsideracionBusinessLocal reconsideracionBusinessLocal;
    @Autowired
    private ApelacionBusinessLocal apelacionBusinessLocal;

    @Override
    public TO_SeguimientoReclamo buscarSeguimientoRecursoReconsideracion(long numReconsideracion) {
        return reconsideracionBusinessLocal.buscarSeguimientoRecursoReconsideracion(numReconsideracion);
    }

    @Override
    public void registrarRecursoReconsideracion(TbRecursoReconsideracion tbRecursoReconsideracion, TbRecursoReconsideracionSolicitante tbRecursoReconsideracionSolicitante, List<TbRecursoReconsideracionPruebas> listaTbRecursoReconsideracionPruebas, TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas) {
        reconsideracionBusinessLocal.registrarRecursoReconsideracion(tbRecursoReconsideracion, tbRecursoReconsideracionSolicitante, listaTbRecursoReconsideracionPruebas, tbReclamosResolucionesExtemporaneas);
    }

    @Override
    public ReclamoAtencion buscarDatosReconsideracionAtencion(int idArea, long numReconsideracion) throws Exception, ExceptionReclamos{
        return reconsideracionBusinessLocal.buscarDatosReconsideracionAtencion(idArea, numReconsideracion);
    }

    @Override
    public TbSeguimientoRecursoReconsideracion derivarRecursoReconsideracion(DatosDerivarReclamo ddr) {
        return reconsideracionBusinessLocal.derivarRecursoReconsideracion(ddr);
    }

    @Override
    public ReclamoParaReconsideracion buscarDatosReclamoParaReconsideracion(long numReclamo, int idTipoPlataformaT, String idTipoDocumento, String numDocumento) throws ExceptionComercial,Exception{
        return reconsideracionBusinessLocal.buscarDatosReclamoParaReconsideracion(numReclamo, idTipoPlataformaT, idTipoDocumento, numDocumento);
    }

    @Override
    public TbRecursoReconsideracion buscarTbRecursoReconsideracion(long numRecurso) {
        return reconsideracionBusinessLocal.buscarTbRecursoReconsideracion(numRecurso);
    }
    
    @Override
    public TbRecursoApelacion buscarTbRecursoApelacion(long numRecurso) {
        return reconsideracionBusinessLocal.buscarTbRecursoApelacion(numRecurso);
    }

    @Override
    public ReclamoAtencion buscarDatosApelacionAtencion(int idArea, long numApelacion) {
        return apelacionBusinessLocal.buscarDatosApelacionAtencion(idArea, numApelacion);
    }
    
    @Override
    public ReclamoAtencion buscarDatosApelacionParaDerivarASunass(Long numApelacion){
        return apelacionBusinessLocal.buscarDatosApelacionParaDerivarASunass(numApelacion);
    }
    
    @Override
    public TbSeguimientoRecursoApelacion enviarRecursoApelacionASunass(DatosDerivarReclamo ddr) throws Exception {
        return apelacionBusinessLocal.enviarRecursoApelacionASunass(ddr);
    }
    
    @Override
    public void notificarEnvioDeApelacionesASunass()throws Exception{
        apelacionBusinessLocal.notificarEnvioDeApelacionesASunass();
    }
    
    @Override
    public void registrarRecursoApelacion(TbRecursoApelacion tbRecursoApelacion, TbRecursoApelacionSolicitante tbRecursoApelacionSolicitante, List<TbRecursoApelacionPruebas> listaTbRecursoApelacionPruebases, TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas,TbOficioRemisionExpedienteASunass tbOficioRemisionExpedienteASunass) {
        apelacionBusinessLocal.registrarRecursoApelacion(tbRecursoApelacion, tbRecursoApelacionSolicitante, listaTbRecursoApelacionPruebases, tbReclamosResolucionesExtemporaneas,tbOficioRemisionExpedienteASunass);
    }

    @Override
    public TbSeguimientoRecursoApelacion derivarRecursoApelacion(DatosDerivarReclamo ddr) {
        return apelacionBusinessLocal.derivarRecursoApelacion(ddr);
    }

    @Override
    public TO_SeguimientoReclamo buscarSeguimientoRecursoApelacion(long numApelacion) {
        return apelacionBusinessLocal.buscarSeguimientoRecursoApelacion(numApelacion);
    }
}
