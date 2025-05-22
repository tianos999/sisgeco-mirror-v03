/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.dao;

import comercial.entity.TbAccion;
import comercial.entity.TbAccionCliente;
import comercial.entity.TbTipoClasificacionAccionArea;
import java.util.List;
import org.hibernate.Session;
import sisgeco.seguridad.entity.TbSistema;

/**
 *
 * @author JACOSTA
 */
public interface RegistrarAccionesDAOLocal {

    public Boolean registraAccionIndividual(Session s,TbAccion tbAccion, TbAccionCliente tbAccionCliente, TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea) throws Exception;

    public Boolean registrarAccionMasivaOrGrupal(Session s,TbAccion tbAccion, List<TbAccionCliente> listaAccionClientes, TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea) throws Exception;

    public List<TbSistema> getListaSistemas() throws Exception;

    public Boolean updateAccion(Session s, TbAccion tbAccion) throws Exception;

    public TbAccion findAccion(Session s, Object id) throws Exception;
    
    public void anularTbAccion(Session s, TbAccion tbAccion, String motivo, String usuarioAnulacion)throws Exception;
    
    public TbAccion buscarAccionDeSolicitud(Session s, Long numSolicitud) throws Exception;
}
