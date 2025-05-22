/*
 * To change this template, choose Tools | Templates
 * and open the template in the 
 */
package controlmedidores.dao;

import comercial.entity.TbDetalleClienteMedidorHistorico;
import comercial.entity.TbDistrito;
import comercial.entity.TbMarca;
import comercial.entity.TbMedidor;
import comercial.entity.TbMedidoresInoperativos;
import comercial.entity.TbModeloMarca;
import comercial.entity.TbMovimientoMedidor;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbParametros;
import comercial.entity.TbPlanMantenimiento;
import comercial.entity.TbSuministro;
import exceptions.ExceptionComercial;
import java.util.List;
import org.hibernate.Session;
import to.TO_Cliente_Nombre_Direccion;

public interface ConsultaTipoDAOLocal {

    public List<TbObjetoTipo> buscarObjetoTipo(Session session, String idTabla) throws Exception;

    public List<TbModeloMarca> buscarListaTbModeloMarca(Session session, TbMarca tbMarca) throws Exception;

    public String buscarIdTabla(Session session, String descCampo) throws Exception;

    public TbSuministro buscarClienteActualMedidor(Session session, TbMedidor tbMedidor) throws Exception;

    public TbSuministro buscarSuministro(Session session, String numInscripcion) throws ExceptionComercial, Exception;

    public void actualizarSecuenciaLecturaHabilitada(Session s, long numInscripcion, boolean habilitada) throws ExceptionComercial, Exception;

    public TbMovimientoMedidor buscarUltimoMovimientoMedidor(Session session, TbMedidor tbMedidor) throws Exception;

    public TbPlanMantenimiento buscarTbPlanMantenimiento(Session session, Object id) throws Exception;

    public TbParametros buscarParametro(Session session, String idParametro) throws Exception;
    
    public List<TbDistrito> buscarDistritos_sp(Session session, int regcod) throws Exception;

    public TbObjetoTipo buscarObjetoTipo(Session session, String idTabla, String idObjeto) throws Exception;

    public List<TbObjetoTipo> buscarAllObjetoTipo(Session session) throws Exception;

    public List<TbMedidoresInoperativos> buscarMedidoresInoperativos(Session session, String idMedidor) throws Exception;
    
    public List<TO_Cliente_Nombre_Direccion> buscarClienteByNombreDireccion(Session session, int tipoBusqueda, String nombreCliente, String direccion) throws Exception;

    public TbDetalleClienteMedidorHistorico buscarUltimoDetalleClienteMedidor(Session session, long numInscripcion, String idMedidor) throws Exception;
}
