package cas.dao;

import comercial.entity.TbTipoClasificacionAccionArea;
import java.util.List;
import org.hibernate.Session;
import pojo.entity.TableBeanBinding_ImpedimentosPermanentesSuministro;


public interface ConsultaCASDAOLocal {

    public Boolean verificarExisteAccion(Session session, Long numInscri, int cod_tipo_accion) throws Exception;

    public TbTipoClasificacionAccionArea getTipoAccionBySistemaIndividuales(Session s,int codSistema, int codTipoAccion) throws Exception;

    public List<TbTipoClasificacionAccionArea> getTipoAccionBySistemaIndividuales(Session s,int codSistema) throws Exception;

    public List<TbTipoClasificacionAccionArea> getTipoAccionNotificacionesBySistema(Session s,int codSistema) throws Exception;

    public Integer getNumRegistrosAccionesBySistemaFechaRegistro(int codSistema, String fechaRegistro) throws Exception;

    public List<String> getTiposClasificacionAccion(Session s) throws Exception;

    public List<TbTipoClasificacionAccionArea> getTipoAccionBySistema(Session s,int codSistema) throws Exception;
    
    public List<TableBeanBinding_ImpedimentosPermanentesSuministro> getListaImpedimentosPermanentesSuministro(Session s,Long numInscripcion) throws Exception;
    
    public Boolean verificarExisteProgramaCortesMesCurso(Session session, Long numInscripcion, Integer mes, Integer anio, Boolean corteDrastico, String tipoServicio) throws Exception;
    
}
