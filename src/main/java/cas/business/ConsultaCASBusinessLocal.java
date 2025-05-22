/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.business;

import comercial.entity.TbResultados;
import comercial.entity.TbTipoAccion;
import comercial.entity.TbTipoClasificacionAccionArea;
import java.util.Date;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;
import pojo.TableBeanBinding_ImpedimentosPermanentesSuministro;
import to.TO_ImpedimentosSuministro;

/**
 *
 * @author JACOSTA
 */
public interface ConsultaCASBusinessLocal {
    public boolean  verificarExisteAccion( Long numInscri, int cod_tipo_accion ) throws Exception;
    
    public TbTipoClasificacionAccionArea getTipoAccionBySistemaIndividuales( int codSistema, int codTipoAccion )throws Exception;
    
    public List<TbTipoClasificacionAccionArea> getTipoAccionBySistemaIndividuales( int codSistema )throws Exception;
    
    public List<TbTipoClasificacionAccionArea> getTipoAccionNotificacionesBySistema( int codSistema )throws Exception;
    
    public Integer  getNumRegistrosAccionesBySistemaFechaRegistro( int codSistema, String fechaRegistro ) throws Exception;
    
    public List<String> getTiposClasificacionAccion( )throws Exception;
    
    public List<TbTipoClasificacionAccionArea> getTipoAccionBySistema( int codSistema )throws Exception;
    
    public List<TbTipoAccion> getListaTipoAccion() throws Exception;
    
    public TbResultados getTbResultados(Long idAccion) throws Exception;
    
    public List<TableBeanBinding_ImpedimentosPermanentesSuministro> getListaImpedimentosPermanentesSuministro(Long numInscripcion) throws Exception;
    
    public TO_ImpedimentosSuministro obtenerImpedimentosSuministroTO(Long numInscripcion) throws Exception;
    
    public void levantarImpedimentoPermanenteSuministro(Long idCorrClienteImpedimento, Date fechaLevantamiento, String observacionLevantamiento,String dniUsuario)throws Exception;
    
    public Object[] levantarImpedimentosMasivo(int idProvincia, MultipartFile archivo) throws Exception;    
}
