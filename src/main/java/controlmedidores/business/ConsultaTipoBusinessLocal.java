/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.business;

import comercial.entity.TbDetalleClienteMedidorHistorico;
import comercial.entity.TbMedidoresInoperativos;
import comercial.entity.TbObjetoTipo;
import exceptions.ExceptionComercial;
import java.util.List;
import to.TO_Cliente_Nombre_Direccion;

public interface ConsultaTipoBusinessLocal {

    public java.util.List<comercial.entity.TbObjetoTipo> buscarObjetoTipo(java.lang.String idTabla) throws Exception;
    
    public java.util.List<comercial.entity.TbObjetoTipo> buscarObjetoTipoSC(java.lang.String idTabla) throws Exception;

    public java.util.List<comercial.entity.TbModeloMarca> buscarListaTbModeloMarca(comercial.entity.TbMarca tbMarca) throws Exception;

    public java.lang.String buscarIdTabla(java.lang.String descCampo) throws Exception;

    public comercial.entity.TbSuministro buscarClienteActualMedidor(comercial.entity.TbMedidor tbMedidor) throws Exception;

    public comercial.entity.TbSuministro buscarSuministro(String numInscripcion) throws ExceptionComercial,Exception;

    public void actualizarSecuenciaLecturaHabilitada(long numInscripcion, boolean habilitada) throws ExceptionComercial, Exception;
    
    public comercial.entity.TbMovimientoMedidor buscarUltimoMovimientoMedidor(comercial.entity.TbMedidor tbMedidor) throws Exception;

    public comercial.entity.TbPlanMantenimiento buscarTbPlanMantenimiento(java.lang.Object id) throws Exception;

    public comercial.entity.TbParametros buscarParametro(java.lang.String idParametro) throws Exception;
    
    public comercial.entity.TbParametros getParametro(java.lang.String idParametro) throws Exception;

    public java.util.List<comercial.entity.TbDistrito> buscarDistritos_sp(int regcod) throws Exception;

    public TbObjetoTipo buscarObjetoTipo(String idTabla, String idObjeto) throws Exception;

    public List<TbObjetoTipo> buscarAllObjetoTipo() throws Exception;
    
    public List<TO_Cliente_Nombre_Direccion> buscarClienteByNombreDireccion(int tipoBusqueda, String nombreCliente, String direccion) throws Exception;

    public List<TbMedidoresInoperativos> buscarMedidoresInoperativos(String idMedidor) throws Exception;

    public TbDetalleClienteMedidorHistorico buscarUltimoDetalleClienteMedidor(long numInscripcion, String idMedidor)throws Exception;
}
