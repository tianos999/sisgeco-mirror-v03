/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.business;

import cas.recurso.ObjetoAccionNoRegistrada;
import cas.recurso.ObjetoRegistrarAccion;
import comercial.entity.TbAccion;
import comercial.entity.TbIncidenciaOperacional;
import comercial.entity.TbUsuarioPotencialUnd;
import java.util.List;
import org.hibernate.Session;
import sisgeco.seguridad.entity.TbSistema;

/**
 *
 * @author JACOSTA
 */
public interface RegistrarAccionesBusinessLocal {

    public List<ObjetoAccionNoRegistrada> registrarAccionByLote(List<ObjetoRegistrarAccion> objetoRegistrarSuministros) throws NullPointerException, IllegalArgumentException, Exception;

    public boolean registraAccionIndividual(ObjetoRegistrarAccion objetoRegistrarAccion) throws NullPointerException, IllegalArgumentException, Exception;

    public List<ObjetoRegistrarAccion> registrarAccionMasivaOrGrupal(List<ObjetoRegistrarAccion> objetoRegistrarSuministros) throws Exception;

    public List<TbSistema> getListaSistemas() throws Exception;

    public Boolean updateAccion(TbAccion tbAccion) throws Exception;

    public TbAccion findAccion(Object id) throws Exception;
    
    public Boolean AnularAccion(List<Long> listaIdAcciones,String motivoAnulacion,String dniUsuarioAnulacion) throws Exception;
    
    public int actualizandoFechaEnvioAcciones(List<Long> acciones)throws Exception;
    
    public boolean registraAccionReaperturasSuministros(List<Long> listaSuministros, String idTipoService) throws Exception;
    
    public void guardarIncidenciaOperacional(TbIncidenciaOperacional tbIncidenciaOperacional) throws Exception;
    
    public boolean registraAccionesIndividuales(Session sesion, List<ObjetoRegistrarAccion> listaObjetoRegistrarAccion, TbUsuarioPotencialUnd tbUsuarioPotencialUnd) throws NullPointerException, IllegalArgumentException, Exception;

}
