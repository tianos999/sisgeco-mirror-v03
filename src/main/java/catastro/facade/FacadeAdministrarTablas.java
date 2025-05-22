/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.facade;

import catastro.business.BusinessAdministrarTablasLocal;
import comercial.entity.TbCiclo;
import comercial.entity.TbCicloMedicion;
import comercial.entity.TbCicloMedicionPK;
import comercial.entity.TbCicloPK;
import comercial.entity.TbCiiu;
import comercial.entity.TbCiiuPK;
import comercial.entity.TbCliente;
import comercial.entity.TbClienteDireccion;
import comercial.entity.TbClienteOficinaVirtual;
import comercial.entity.TbClientePK;
import comercial.entity.TbGrupo;
import comercial.entity.TbManzana;
import comercial.entity.TbManzanaPK;
import comercial.entity.TbPeriodoPK;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorCalidadAgua;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbSectorComercialPK;
import comercial.entity.TbSectorDesague;
import comercial.entity.TbSectorOperacional;
import comercial.entity.TbServicio;
import comercial.entity.TbSuministro;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import exceptions.ExceptionAdministrarTablas;
import helperWeb.NombreConsultaSQL;
import java.util.List;
import pojo.BeanSectoresComerciales;
import pojo.ConexionesAgua;
import pojo.ca_TableBeanBinding_ObjetoTipo;
import to.TO_Ciclos;
import to.TO_Consulta;
import to.TO_SectorServicio;

/**
 *
 * @author pablojesus
 */
public class FacadeAdministrarTablas implements FacadeAdministrarTablasLocal {

    private BusinessAdministrarTablasLocal businessAdministrarTablasLocal;    
    
    //---------------------------------------------------------------------- 

    public BusinessAdministrarTablasLocal getBusinessAdministrarTablasLocal() {
        return businessAdministrarTablasLocal;
    }

    public void setBusinessAdministrarTablasLocal(BusinessAdministrarTablasLocal businessAdministrarTablasLocal) {
        this.businessAdministrarTablasLocal = businessAdministrarTablasLocal;
    }

    /******/
    
    @Override
    public Boolean registrarCliente(TbCliente tbCliente, TbClienteDireccion tbClienteDireccion, TbSuministro tbSuministro) throws exceptions.ExceptionAdministrarCliente, Exception {
        return businessAdministrarTablasLocal.registrarCliente(tbCliente, tbClienteDireccion, tbSuministro);
    }

    @Override
    public TbCliente buscarCliente(TbClientePK tbClientePK) throws Exception {
        return businessAdministrarTablasLocal.buscarCliente(tbClientePK);
    }

    @Override
    public Boolean actualizarCliente(TbCliente tbCliente, TbClienteDireccion tbClienteDireccion, TbSuministro tbSuministro) throws exceptions.ExceptionAdministrarCliente, Exception {
        return businessAdministrarTablasLocal.actualizarCliente(tbCliente, tbClienteDireccion, tbSuministro);
    }

    @Override
    public TbClienteDireccion actualizarClienteDireccion(TbClienteDireccion tbClienteDireccion) throws exceptions.ExceptionAdministrarCliente {
        return businessAdministrarTablasLocal.actualizarClienteDireccion(tbClienteDireccion);
    }

    @Override
    public TbClienteDireccion registrarClienteDireccion(TbClienteDireccion tbClienteDireccion) throws Exception {
        return businessAdministrarTablasLocal.registrarClienteDireccion(tbClienteDireccion);
    }

    @Override
    public TbClienteDireccion buscarClienteDireccion(Long idDireccionCliente) {
        return businessAdministrarTablasLocal.buscarClienteDireccion(idDireccionCliente);
    }

    @Override
    public void guardarServicio(TbServicio tbServicio) throws Exception {
        businessAdministrarTablasLocal.guardarServicio(tbServicio);
    }

    @Override
    public void actualizarServicio(TbServicio tbServicio) throws Exception {
        businessAdministrarTablasLocal.actualizarServicio(tbServicio);
    }

    @Override
    public TbServicio buscarServicio(int num_servicio) {
        return businessAdministrarTablasLocal.buscarServicio(num_servicio);
    }

    @Override
    public void eliminarServicio(TbServicio tbServicio) throws Exception {
        businessAdministrarTablasLocal.eliminarServicio(tbServicio);
    }

    @Override
    public List<TbServicio> obtenerTodosServicios() {
        return businessAdministrarTablasLocal.obtenerTodosServicios();
    }

    @Override
    public boolean guardarTbCiclo(TbCiclo tbCiclo) throws Exception {
        return this.businessAdministrarTablasLocal.guardarTbCiclo(tbCiclo);
    }

    @Override
    public boolean actualizarTbCiclo(TbCiclo tbCiclo) throws Exception {
        return this.businessAdministrarTablasLocal.actualizarTbCiclo(tbCiclo);
    }

    @Override
    public boolean eliminarTbCiclo(TbCiclo tbCiclo) throws Exception {
        return this.businessAdministrarTablasLocal.eliminarTbCiclo(tbCiclo);
    }

    @Override
    public boolean guardarTbCicloMedicion(TbCicloMedicion tbCicloMedicion) throws Exception {
        return this.businessAdministrarTablasLocal.guardarTbCicloMedicion(tbCicloMedicion);
    }

    @Override
    public boolean actualizarTbCicloMedicion(TbCicloMedicion tbCicloMedicion) throws Exception {
        return this.businessAdministrarTablasLocal.actualizarTbCicloMedicion(tbCicloMedicion);
    }

    @Override
    public boolean eliminarTbCicloMedicion(TbCicloMedicion tbCicloMedicion) throws Exception {
        return this.businessAdministrarTablasLocal.eliminarTbCicloMedicion(tbCicloMedicion);
    }

    @Override
    public List<TbCiclo> listarCiclos() {
        return this.businessAdministrarTablasLocal.listarCiclos();
    }

    @Override
    public List<TbCicloMedicion> listarCiclosMedicion() {
        return this.businessAdministrarTablasLocal.listarCiclosMedicion();
    }

    @Override
    public TbCiclo buscarTbCiclo(TbCicloPK tbCicloPK) {
        return this.businessAdministrarTablasLocal.buscarTbCiclo(tbCicloPK);
    }

    @Override
    public TbCicloMedicion buscarTbCicloMedicion(TbCicloMedicionPK tbCicloMedicionPK) {
        return this.businessAdministrarTablasLocal.buscarTbCicloMedicion(tbCicloMedicionPK);
    }

    @Override
    public List<TbGrupo> listarGrupos() {
        return businessAdministrarTablasLocal.listarGrupos();
    }

    @Override
    public List<TbCiclo> listarCiclos(int provincia, int distrito) throws Exception {
        return businessAdministrarTablasLocal.listarCiclos(provincia, distrito);
    }

    @Override
    public List<TO_Ciclos> getCiclos(int provincia, int distrito) throws Exception{
        return businessAdministrarTablasLocal.getCiclos(provincia, distrito);
    }    
    
    @Override
    public boolean guardarTbGrupo(TbGrupo tbGrupo) throws ExceptionAdministrarTablas {
        return businessAdministrarTablasLocal.guardarTbGrupo(tbGrupo);
    }

    @Override
    public TbGrupo buscarTbGrupo(int numGrupo) {
        return businessAdministrarTablasLocal.buscarTbGrupo(numGrupo);
    }

    @Override
    public boolean actualizarTbGrupo(TbGrupo tbGrupo) throws ExceptionAdministrarTablas {
        return businessAdministrarTablasLocal.actualizarTbGrupo(tbGrupo);
    }

    @Override
    public boolean eliminarTbGrupo(TbGrupo tbGrupo) throws ExceptionAdministrarTablas {
        return businessAdministrarTablasLocal.eliminarTbGrupo(tbGrupo);
    }

    @Override
    public String consultaDirectaSQL(String consulta, List<TO_Consulta> parametros) throws Exception {
        return businessAdministrarTablasLocal.consultaDirectaSQL(consulta, parametros);
    }

    @Override
    public String buscarnombre_Cliente(List<TO_Consulta> parametros) throws Exception {
        return businessAdministrarTablasLocal.consultaDirectaSQL(NombreConsultaSQL.NombreCLiente, parametros);
    }

    //Sectores Comerciales
    @Override
    public List<TbSectorComercial> buscaSectoresComerciales(int idProvincia, int idDistrito) throws Exception {
        return this.businessAdministrarTablasLocal.buscaSectoresComerciales(idProvincia, idDistrito);

    }
    
    @Override
    public List<TbSectorOperacional> buscaSectoresOperacionales(int idProvincia, int idDistrito) throws Exception {
        return this.businessAdministrarTablasLocal.buscaSectoresOperacionales(idProvincia, idDistrito);

    }

    @Override
    public List<ca_TableBeanBinding_ObjetoTipo> buscaSituacionConexion(String nombreColumna) throws Exception{ 
        return this.businessAdministrarTablasLocal.buscaSituacionConexion(nombreColumna);

    }

    @Override
    public boolean guardaSectorComercial(TbSectorComercial tbSectorComercial) throws Exception {
        return this.businessAdministrarTablasLocal.guardaSectorComercial(tbSectorComercial);
    }

    @Override
    public TbSectorComercial buscaSectorComercial(TbSectorComercialPK tbSectorComercialPK) throws Exception {
        return this.businessAdministrarTablasLocal.buscaSectorComercial(tbSectorComercialPK);
    }

    @Override
    public boolean eliminaSectorComercial(TbSectorComercialPK tbSectorComercialPK) throws Exception {
        return this.businessAdministrarTablasLocal.eliminaSectorComercial(tbSectorComercialPK);
    }

    @Override
    public void guardarTbManzana(TbManzana tbManzana) throws Exception {
        businessAdministrarTablasLocal.guardarTbManzana(tbManzana);
    }

    @Override
    public void actualizarTbManzana(TbManzana tbManzana) throws Exception {
        businessAdministrarTablasLocal.actualizarTbManzana(tbManzana);
    }

    @Override
    public TbManzana buscarTbManzana(TbManzanaPK tbManzanaPK) {
        return businessAdministrarTablasLocal.buscarTbManzana(tbManzanaPK);
    }

    @Override
    public void guardarTbVia(TbVia tbVia) throws Exception {
        businessAdministrarTablasLocal.guardarTbVia(tbVia);
    }

    @Override
    public void actualizarTbVia(TbVia tbVia) throws Exception {
        businessAdministrarTablasLocal.actualizarTbVia(tbVia);
    }

    @Override
    public void guardarTbZona(TbZona tbZona) throws Exception {
        businessAdministrarTablasLocal.guardarTbZona(tbZona);
    }

    @Override
    public void actualizarTbZona(TbZona tbZona) throws Exception {
        businessAdministrarTablasLocal.actualizarTbZona(tbZona);
    }

    @Override
    public List<TbCicloMedicion> buscarCiclosMedicionProvinciaDistrito(int id_provincia, int id_distrito, int idCiclo, TbPeriodoPK tbPeriodoPK) throws Exception {
        return businessAdministrarTablasLocal.buscarCiclosMedicionProvinciaDistrito(id_provincia, id_distrito, idCiclo, tbPeriodoPK);
    }
    
    @Override
    public int numeroCiclosPorProvinciaDistrito(int idProvincia, int idDistrito)throws Exception{
        return businessAdministrarTablasLocal.numeroCiclosPorProvinciaDistrito(idProvincia, idDistrito);
    }
    @Override
    public TO_SectorServicio buscarSectorAgua(int idProvincia, int idDistrito, int numSectorAgua) throws RuntimeException {
        return businessAdministrarTablasLocal.buscarSectorAgua(idProvincia, idDistrito, numSectorAgua);
    }

    @Override
    public TO_SectorServicio buscarSectorDesague(int idProvincia, int idDistrito, int numSectorDesague) throws RuntimeException {
        return businessAdministrarTablasLocal.buscarSectorDesague(idProvincia, idDistrito, numSectorDesague);
    }

    
    @Override
    public List<TO_SectorServicio> buscarTodosSectorAgua() throws RuntimeException {
        return businessAdministrarTablasLocal.buscarTodosSectorAgua();
    }

    @Override
    public List<TO_SectorServicio> buscarTodosSectorDesague() throws RuntimeException {
        return businessAdministrarTablasLocal.buscarTodosSectorDesague();
    }

    @Override
    public void registrarSectorAgua(TbSectorAgua tbSectorAgua) throws RuntimeException {
        businessAdministrarTablasLocal.registrarSectorAgua(tbSectorAgua);
    }

    @Override
    public void actualizarSectorAgua(TbSectorAgua tbSectorAgua) throws RuntimeException {
        businessAdministrarTablasLocal.actualizarSectorAgua(tbSectorAgua);
    }
    
    @Override
    public void guardarSectorCalidadAgua(TbSectorCalidadAgua tbSectorCalidadAgua) throws RuntimeException {
        businessAdministrarTablasLocal.guardarSectorCalidadAgua(tbSectorCalidadAgua);
    }

    @Override
    public void registrarSectorDesague(TbSectorDesague tbSectorDesague) throws RuntimeException {
        businessAdministrarTablasLocal.registrarSectorDesague(tbSectorDesague);
    }

    @Override
    public void actualizarSectorDesague(TbSectorDesague tbSectorDesague) throws RuntimeException {
        businessAdministrarTablasLocal.actualizarSectorDesague(tbSectorDesague);
    }

    @Override
    public List<TbCiiu> listarTbCiius() throws RuntimeException {
        return businessAdministrarTablasLocal.listarTbCiius();
    }

    @Override
    public TbCiiu buscarTbCiiu(TbCiiuPK tbCiiuPK) throws Exception {
        return businessAdministrarTablasLocal.buscarTbCiiu(tbCiiuPK);
    }

    @Override
    public void registrarTbCiiu(TbCiiu tbCiiu) throws Exception {
        businessAdministrarTablasLocal.registrarTbCiiu(tbCiiu);
    }

    @Override
    public void actualizarTbCiiu(TbCiiu tbCiiu) throws Exception {
        businessAdministrarTablasLocal.actualizarTbCiiu(tbCiiu);
    }

    @Override
    public void eliminarTbCiiu(TbCiiu tbCiiu) throws Exception {
        businessAdministrarTablasLocal.eliminarTbCiiu(tbCiiu);
    }

    @Override
    public void guardarRutaReparto(TbRutaReparto tbRutaReparto) throws Exception {
        businessAdministrarTablasLocal.guardarRutaReparto(tbRutaReparto);
    }

    @Override
    public void editarRutaReparto(TbRutaReparto tbRutaReparto) throws Exception {
        businessAdministrarTablasLocal.editarRutaReparto(tbRutaReparto);
    }

    @Override
    public void eliminarRutaReparto(TbRutaReparto tbRutaReparto) throws Exception {
        businessAdministrarTablasLocal.eliminarRutaReparto(tbRutaReparto);
    }

    @Override
    public Integer cantSecuencia_RutaReparto(int numCorreRutaReparto) throws Exception {
        return businessAdministrarTablasLocal.cantSecuencia_RutaReparto(numCorreRutaReparto);
    }
    
    @Override
     public boolean veriProvDisSec( int id_provincia, int id_distrito, int id_sector_comercial) throws Exception {
         return businessAdministrarTablasLocal.veriProvDisSec(id_provincia, id_distrito, id_sector_comercial);
     }
  
    @Override
     public boolean veriProvDisSecMzn( int id_provincia, int id_distrito, int id_sector_comercial, int id_manzana) throws Exception {
         return businessAdministrarTablasLocal.veriProvDisSecMzn(id_provincia, id_distrito, id_sector_comercial,id_manzana);
     }
     
     @Override
    public List<TbSectorCalidadAgua> buscarSectorCalidadAgua(int idProvincia, int idDistrito) throws Exception {
        return businessAdministrarTablasLocal.buscarSectorCalidadAgua(idProvincia, idDistrito);
    }
    
    @Override
    public List<TO_SectorServicio> buscarTodosSectorCalidadAgua() throws RuntimeException {
        return businessAdministrarTablasLocal.buscarTodosSectorCalidadAgua();
    }
    
    @Override
    public TO_SectorServicio buscarSectorCalidadAguaByNumSector(int numSectorCalidadAgua) throws RuntimeException {
        return businessAdministrarTablasLocal.buscarSectorCalidadAguaByNumSector(numSectorCalidadAgua);
    }
    
    @Override
    public List<ConexionesAgua> buscarConexionesAgua() throws Exception {
        return businessAdministrarTablasLocal.buscarConexionesAgua();
    }
    
    @Override
    public List<BeanSectoresComerciales> buscarSectoresComerciales(int idProvincia, int idDistrito, int idCiclo) throws Exception {
        return this.businessAdministrarTablasLocal.buscarSectoresComerciales(idProvincia, idDistrito, idCiclo);
    }
    
    @Override
    public void registrarClienteOficinaVirtual(TbClienteOficinaVirtual tbClienteOficinaVirtual) throws exceptions.ExceptionAdministrarCliente, Exception {
        businessAdministrarTablasLocal.registrarClienteOficinaVirtual(tbClienteOficinaVirtual);
    }
}
