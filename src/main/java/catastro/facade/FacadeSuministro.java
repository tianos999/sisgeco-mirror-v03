/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.facade;

import catastro.business.BussinessSuministroLocal;
import catastro.dao.AdministrarTablasDAOLocal;
import catastro.recurso.ObjetoRSMP;
import catastro.recurso.ObjetoRSUF;
import catastro.recurso.ObjetoRegistrarPredio;
import catastro.recurso.ObjetoRegistrarSuministro;
import catastro.recurso.ObjetoRptaCambioCodigoCatastralMasivo;
import catastro.recurso.RespuestaRegistrarSuministro;
import comercial.entity.TbCategoria;
import comercial.entity.TbCliente;
import comercial.entity.TbClientePK;
import comercial.entity.TbClienteRucEstablecimiento;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbConexionDesague;
import comercial.entity.TbConsumoEps;
import comercial.entity.TbContratoSuministro;
import comercial.entity.TbDesagueIndustrialFacturado;
import comercial.entity.TbDesagueIndustrialInspeccion;
import comercial.entity.TbDesagueIndustrialInspeccionAnexo02;
import comercial.entity.TbDocumentosEscaneados;
import comercial.entity.TbIncidenciaOperacional;
import comercial.entity.TbPredio;
import comercial.entity.TbPredioDireccion;
import comercial.entity.TbPredioTitular;
import comercial.entity.TbRecuperoDirecto;
import comercial.entity.TbRecuperoDirectoHecho;
import comercial.entity.TbRutaLectura;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorDesague;
import comercial.entity.TbSecuenciaLectura;
import comercial.entity.TbSecuenciaReparto;
import comercial.entity.TbSecuenciaRepartoPK;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroSubsidiado;
import comercial.entity.TbSuministroTitular;
import comercial.entity.TbSustentoCambio;
import comercial.entity.TbUnidadUso;
import comercial.entity.TbUnidadUsoCliente;
import comercial.entity.TbUnidadUsoNombreComercial;
import comercial.entity.TbUsuarioPotencialUnd;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.helper.Sesion;
import controlmedidores.dao.MantenimientoTablasTipoDAOLocal;
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionComercial;
import exceptions.ExceptionUsuario;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import otass.pojo.TO_FichaCatastralListas_Otass;
import pojo.DataUsuariosEmpresa;
import pojo.DatosReclamoRegistrarSuministro;
import pojo.DatosSuministroRegistrarSuministro;
import pojo.SolicitudSuministro;
import pojo.Suministro;
import pojo.SuministroConexiones;
import pojo.SuministroPadreConHIjos;
import pojo.SuministroSecuenciaRutasLecturas;
import pojo.SuministroUnidadesUso;
import pojo.TableBeanBinding_BuscarPredioPorNumInscripcion;
import pojo.TableBeanBinding_Cliente;
import pojo.TableBeanBinding_ClienteDireccion;
import pojo.TableBeanBinding_SecuenciaReparto;
import pojo.ca_Suministros_Secuenciar_x_Grupo;
import pojo.ca_TableBeanBinding_CambioCodCat;
import pojo.ca_TableBeanBinding_Suministros_Hijos;
import pojo.ca_TableBeanBinding_Suministros_x_CodCastastral;
import pojo.ca_TableBeanBinding_UnidadUso_Suministro;
import pojo.ca_TableBinding_SuministroPorPredio;
import pojo.med_TableBeanBinding_HistoricoConsumoPeriodo;
import to.TO_AdministrarSuministro;
import to.TO_Cliente;
import to.TO_Cliente_Problema_Web;
import to.TO_DatosGuardarSuministro;
import to.TO_DatosRegSum;
import to.TO_DatosSuministro;
import to.TO_FichaCatastral;
import to.TO_PromedioSuministro;
import to.TO_SecuenciarSuministro_x_Grupo;
import pojo.DataSuministroFactibilidad;
import pojo.ParametrosFormularioOficinaVirtual;
import to.TO_Consulta;
import to.TO_FichaCatastral_Listas;
import to.TO_SuministroCiclos;
import to.TO_SuministroFichaCatastral;
import to.TO_SuministroGrupo;
import to.TO_SuministroHeader;
import to.TO_SuministroSubsidiado;
import to.TO_TableBeanBinding_SumiUsuario;
import to.TO_UsuarioPotencialUnd;

/**
 *
 * @author cesar
 */
public class FacadeSuministro implements FacadeSuministroLocal {

    private BussinessSuministroLocal bussinessSuministroLocal;
    private MantenimientoTablasTipoDAOLocal mantenimientoTablasTipoLocal;
    @Autowired
    private AdministrarTablasDAOLocal administrarTablasDAOLocal;

    public void setMantenimientoTablasTipoLocal(MantenimientoTablasTipoDAOLocal mantenimientoTablasTipoLocal) {
        this.mantenimientoTablasTipoLocal = mantenimientoTablasTipoLocal;
    }

    public MantenimientoTablasTipoDAOLocal getMantenimientoTablasTipoLocal() {
        return mantenimientoTablasTipoLocal;
    }

    public BussinessSuministroLocal getBussinessSuministroLocal() {
        return bussinessSuministroLocal;
    }

    public void setBussinessSuministroLocal(BussinessSuministroLocal bussinessSuministroLocal) {
        this.bussinessSuministroLocal = bussinessSuministroLocal;
    }

    @Override
    public String registrarSuministro(TO_DatosGuardarSuministro to_datosGuardarSuministro) throws NullPointerException, IllegalArgumentException, Exception {
        return bussinessSuministroLocal.registrarSuministro(to_datosGuardarSuministro);
    }

    @Override
    public boolean actualizarSuministro(TbSuministro tbSuministro) throws NullPointerException, IllegalArgumentException, Exception {
        return bussinessSuministroLocal.actualizarSuministro(new ObjetoRegistrarSuministro(tbSuministro));
    }

    @Override
    public boolean actualizarConexionAgua(TbConexionAgua tbConexionAgua) throws NullPointerException, IllegalArgumentException, Exception {
        return bussinessSuministroLocal.actualizarSuministro(new ObjetoRegistrarSuministro(tbConexionAgua));
    }

    @Override
    public boolean actualizarConexionDesague(TbConexionDesague tbConexionDesague) throws NullPointerException, IllegalArgumentException, Exception {
        return bussinessSuministroLocal.actualizarSuministro(new ObjetoRegistrarSuministro(tbConexionDesague));
    }

    @Override
    public boolean actualizarSuministroUsuario(TbSuministroTitular tbSuministroUsuarios) throws NullPointerException, IllegalArgumentException, Exception {
        ObjetoRegistrarSuministro objetoRegistrarSuministro = new ObjetoRegistrarSuministro();
        objetoRegistrarSuministro.setTbSuministroTitular(tbSuministroUsuarios);
        return bussinessSuministroLocal.actualizarSuministro(objetoRegistrarSuministro);
    }

    @Override
    public boolean actualizarUnidadesUso(List<TbUnidadUso> tbUnidadesUso) throws NullPointerException, IllegalArgumentException, Exception {
        ObjetoRegistrarSuministro objetoRegistrarSuministro = new ObjetoRegistrarSuministro();
        // objetoRegistrarSuministro.setTbUnidadesUso(tbUnidadesUso);
        return bussinessSuministroLocal.actualizarSuministro(objetoRegistrarSuministro);
    }

//    @Override
//    public List<TbSubcategoria> getTbSubcategoriaFacadeLocal(int num_cat, int num_ambito) {
//        return bussinessSuministroLocal.getTbSubcategoriaFacadeLocal(num_cat, num_ambito);
//    }
//    @Override
//    public String guardarSuministro(TbSuministro tbSuministro, TbConexionAgua tbConexionAgua, TbConexionDesague tbConexionDesague, List<TO_TableBeanBinding_UnidadUso> listaTOUnidadUso, TbSuministroTitular tbSuministroUsuario, TbPredio tbPredio, TbSolicitudServicio tbSolicitudServicio) throws Exception {
//        return bussinessSuministroLocal.guardarSuministro(tbSuministro, tbConexionAgua, tbConexionDesague, listaTOUnidadUso, tbSuministroUsuario, tbPredio, tbSolicitudServicio);
//    }
    @Override
    public String actualizar_codCatastral_individual(long num_inscripcion, int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote, TbSustentoCambio tbSustentoCambio) throws Exception {
        return bussinessSuministroLocal.actualizar_codCatastral_individual(num_inscripcion, id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote, tbSustentoCambio);
    }   

    @Override
    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministros_especifico(long num_inscripcion) throws Exception {
        return bussinessSuministroLocal.buscarSuministros_especifico(num_inscripcion);
    }
    
    @Override
    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministros_CodCast(int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws Exception {
        return bussinessSuministroLocal.buscarSuministros_CodCast(id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote);
    }

    @Override
    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministros_CodCastTodos(
            int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws Exception {
        return bussinessSuministroLocal.buscarSuministros_CodCastTodos(id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote);
    }

    @Override
    public List<ObjetoRptaCambioCodigoCatastralMasivo> actualizar_codCatastral_masivo(List<Long> num_inscripcion, int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote, TbSustentoCambio tbSustentoCambio) {
        return bussinessSuministroLocal.actualizar_codCatastral_masivo(num_inscripcion, id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote, tbSustentoCambio);
    }

    @Override
    public List<TbSectorAgua> buscarTodosSectorAgua() throws Exception {
        Session s = Sesion.getSesionComercial();
        List<TbSectorAgua> lista = null;
        try {
            lista = administrarTablasDAOLocal.buscarTodosSectorAgua(s);
        } catch (Exception e) {
            throw e;
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }
        return lista;
    }

    @Override
    public List<TbSectorDesague> buscarTodosSectorDesague() throws Exception {
        List<TbSectorDesague> lista = null;
        Session s = Sesion.getSesionComercial();
        try {
            mantenimientoTablasTipoLocal.buscarTodosSectorDesague(s);
        } catch (Exception e) {
            throw e;
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }
        return lista;
    }

    @Override
    public TO_SuministroHeader buscarSuministroParaAnular(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return bussinessSuministroLocal.buscarSuministroParaAnular(numInscripcion);
    }

    @Override
    public TbSuministro buscarSuministroParaActivar(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return bussinessSuministroLocal.buscarSuministroParaActivar(numInscripcion);
    }

    @Override
    public TbSuministro buscarSuministro(Long numInscripcion,boolean permitirAnulados) throws RuntimeException {
        return this.bussinessSuministroLocal.buscarSuministro(numInscripcion, permitirAnulados);
    }
    @Override
    public TbSuministro consultarSuministro(Long numInscripcion) throws Exception {
        return this.bussinessSuministroLocal.consultarSuministro(numInscripcion);
    }

    @Override
    public SuministroConexiones buscarSuministroConexiones(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return this.bussinessSuministroLocal.buscarSuministroConexiones(numInscripcion);
    }

    @Override
    public TbSuministro buscarSuministro_E(Long numInscripcion) throws Exception {
        return this.bussinessSuministroLocal.buscarSuministro_E(numInscripcion);
    }

    @Override
    public List<TbUnidadUso> buscarUnidadUsobyNumInscri(Long numInscripcion) throws Exception {
        return this.bussinessSuministroLocal.buscarUnidadUsobyNumInscri(numInscripcion);
    }

    @Override
    public TbUnidadUso buscarUnidadUso(Long numUnidad) throws Exception {
        return this.bussinessSuministroLocal.buscarUnidadUso(numUnidad);
    }

    @Override
    public List<TbSuministroTitular> findSumiTitularByNumInscripcion(Long numInscripcion) throws Exception {
        return this.bussinessSuministroLocal.buscarSumiTitularByNumInscripcion(numInscripcion);
    }

    @Override
    public TbConexionAgua buscarConexionAgua(Long numInscripcion) throws Exception {
        return this.bussinessSuministroLocal.buscarConexionAgua(numInscripcion);
    }

    @Override
    public TbConexionDesague buscarConexionDesague(Long numInscripcion) throws Exception {
        return this.bussinessSuministroLocal.buscarConexionDesague(numInscripcion);
    }

    @Override
    public String f_getdescobjeto_idTabla(String idObjeto, String idTabla) throws Exception {
        return this.bussinessSuministroLocal.f_getdescobjeto_idTabla(idObjeto, idTabla);
    }

    @Override
    public boolean actualizarAllSuministro(ObjetoRegistrarSuministro objetoRegistrarSuministro, String cod_catastral_antig) throws NullPointerException, IllegalArgumentException, Exception {
        return this.bussinessSuministroLocal.actualizarAllSuministro(objetoRegistrarSuministro, cod_catastral_antig);
    }

    @Override
    public TbSuministroTitular buscarSuministroUsuario(Integer numAuto) throws Exception {
        return this.bussinessSuministroLocal.buscarSuministroUsuario(numAuto);
    }

    @Override
    public List<TbCliente> buscarClientes(String nombre_cliente, String id_tipo_documento_t, String id_cliente) throws Exception {
        return this.bussinessSuministroLocal.buscarClientes(nombre_cliente, id_tipo_documento_t, id_cliente);
    }

    @Override
    public TbUnidadUso findUnidUsobyNumInscriAndNumUnidad(Long numInscrip, Long numUnidad) throws Exception {
        return this.bussinessSuministroLocal.buscarUnidUsobyNumInscriAndNumUnidad(numInscrip, numUnidad);
    }

    @Override
    public boolean darBajaUnidadUso(TbUnidadUso tbUniduso, TbSuministro sumi) throws Exception {
        return this.bussinessSuministroLocal.darBajaUnidadUso(tbUniduso, sumi);
    }

    @Override
    public boolean guardarOrUpdateUnidadUsoSuministro(ObjetoRegistrarSuministro objRegis, boolean noChangeProrrateo, boolean noChangeCliente) throws Exception {
        return this.bussinessSuministroLocal.guardarOrUpdateUnidadUsoSuministro(objRegis, noChangeProrrateo, noChangeCliente);
    }

    @Override
    public void guardarDocumentoEscaneadoSuministro(TbDocumentosEscaneados tbDocumentosEscaneados) throws Exception {
        bussinessSuministroLocal.guardarDocumentoEscaneadoSuministro(tbDocumentosEscaneados);
    }

    @Override
    public boolean darBajaSuministroUnifamiliar(TbSuministro tbSuministro) throws Exception {
        return this.bussinessSuministroLocal.darBajaSuministroUnifamiliar(tbSuministro);
    }

    @Override
    public TbZona buscarZona(int numZona) throws Exception {
        return this.bussinessSuministroLocal.buscarZona(numZona);
    }

    @Override
    public TbVia buscarVia(int numVia) throws Exception {
        return this.bussinessSuministroLocal.buscarVia(numVia);
    }

    @Override
    public List<ca_TableBeanBinding_Suministros_Hijos> buscarSuministrosHijos(long num_inscrip_padre) throws Exception {
        return bussinessSuministroLocal.buscarSuministrosHijos(num_inscrip_padre);
    }

    @Override
    public boolean guardarOrUpdateSuministroUsuario(TbSuministroTitular tbSuministroUsuario, TbSuministro tbSuministro, boolean actuSuministro) throws Exception {
        return this.bussinessSuministroLocal.guardarOrUpdateSuministroUsuario(tbSuministroUsuario, tbSuministro, actuSuministro);
    }
    
    @Override
    public boolean reemplazarTitularSuministro(TbSuministroTitular tbSuministroUsuarioBaja, TbSuministroTitular tbSuministroUsuarioAlta, TbSuministro tbSuministro) throws Exception {
        return this.bussinessSuministroLocal.reemplazarTitularSuministro(tbSuministroUsuarioBaja, tbSuministroUsuarioAlta, tbSuministro);
    }

    @Override
    public List<TbUnidadUsoCliente> getListaClientesByUnidadUso(long numUnidadUso, long numInscripcion) throws Exception {
        return this.bussinessSuministroLocal.getListaClientesByUnidadUso(numUnidadUso, numInscripcion);
    }

    @Override
    public Boolean ingresarClienteUnidadUso(TbUnidadUsoCliente tbUnidadUsoCliente) throws Exception {
        return this.bussinessSuministroLocal.registrarClienteUnidadUso(tbUnidadUsoCliente);
    }

    @Override
    public Boolean actualizarClienteUnidadUso(TbUnidadUsoCliente tbUnidadUsoCliente) throws Exception {
        return this.bussinessSuministroLocal.actualizarClienteUnidadUso(tbUnidadUsoCliente);
    }

    @Override
    public TbUnidadUsoCliente getClienteUnidadUso(Integer numAuto) throws Exception {
        return this.bussinessSuministroLocal.getClienteUnidadUso(numAuto);
    }

    @Override
    public TbCliente buscarPropietario(long num_inscripcion) throws Exception {
        return bussinessSuministroLocal.buscarPropietario(num_inscripcion);
    }

    @Override
    public boolean darAltaUnidadUso(TbUnidadUso tbUniduso, TbSuministro sumi) throws Exception {
        return this.bussinessSuministroLocal.darAltaUnidadUso(tbUniduso, sumi);
    }

    public List<ca_TableBeanBinding_CambioCodCat> getRepCambioCodCatastral(String nro_documento) throws Exception {
        return bussinessSuministroLocal.getRepCambioCodCatastral(nro_documento);
    }

    @Override
    public List<ca_TableBinding_SuministroPorPredio> buscarSuministroHabilitadoPorNumPredio(Long numPredio) throws Exception {
        return bussinessSuministroLocal.buscarSuministroHabilitadoPorNumPredio(numPredio);
    }

    @Override
    public String buscarMedidorAsignado(Long num_inscripcion) throws Exception {
        return bussinessSuministroLocal.buscarMedidorAsignado(num_inscripcion);
    }

    @Override
    public boolean verificaSuministroPadre(Long numInscripcion) throws ExceptionAdministrarSuministro {
        return bussinessSuministroLocal.verificaSuministroPadre(numInscripcion);
    }

    @Override
    public boolean buscarSuministroxNumContrato(int numContrato) throws Exception {
        return bussinessSuministroLocal.buscarSuministroxNumContrato(numContrato);
    }

    @Override
    public TO_DatosRegSum buscarDatosSuministro(Integer numContrato, String tipoSuministro) throws ExceptionAdministrarSuministro, Exception {
        return this.bussinessSuministroLocal.buscarDatosSuministro(numContrato, tipoSuministro);
    }

    @Override
    public TO_DatosRegSum buscarDatosSuministroSecundario(Integer numContrato, long numInscripcionPadre, Long numPredio, String tipoSuministro) throws ExceptionAdministrarSuministro, Exception {
        return this.bussinessSuministroLocal.buscarDatosSuministroSecundario(numContrato, numInscripcionPadre, numPredio, tipoSuministro);
    }

    @Override
    public TO_DatosRegSum buscarDatosSuministroHijo(long numInscripcionPadre, Long numPredio, String tipoSuministro) throws ExceptionAdministrarSuministro, Exception {
        return this.bussinessSuministroLocal.buscarDatosSuministroHijo(numInscripcionPadre, numPredio, tipoSuministro);
    }

    @Override
    public List<ca_TableBeanBinding_UnidadUso_Suministro> buscarUnidadUso_Suministro(Long num_inscripcion) throws Exception {
        return bussinessSuministroLocal.buscarUnidadUso_Suministro(num_inscripcion);
    }

    @Override
    public SuministroUnidadesUso buscarSuministroUnidadesUso(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return this.bussinessSuministroLocal.buscarSuministroUnidadesUso(numInscripcion);
    }

    @Override
    public String findSumiTitularByNumInscripcionIdCliente(String numInscripcion, String idCliente) throws Exception {
        return bussinessSuministroLocal.buscarSumiTitularByNumInscripcionIdCliente(numInscripcion, idCliente);
    }

    @Override
    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministrosPorIdCliente(String idCliente) throws Exception {
        return bussinessSuministroLocal.buscarSuministrosPorIdCliente(idCliente);
    }

    @Override
    public TbCliente buscarCliente_UnidadUso(Long numUnidad) throws Exception {
        return bussinessSuministroLocal.buscarCliente_UnidadUso(numUnidad);
    }

    @Override
    public List<TbSuministroTitular> findSumiTitularByNumInscripcionByNativeSQL(Long numInscripcion) throws Exception {
        return bussinessSuministroLocal.buscarSumiTitularByNumInscripcionByNativeSQL(numInscripcion);
    }

    @Override
    public List<TO_TableBeanBinding_SumiUsuario> findSumiTitularByNumInscripcionByQuerySQL(Long numInscripcion) throws Exception {
        return bussinessSuministroLocal.buscarSumiTitularByNumInscripcionByQuerySQL(numInscripcion);
    }

    @Override
    public TableBeanBinding_BuscarPredioPorNumInscripcion buscarPredioPorNumInscripcion(Long numInscripcion) throws ExceptionAdministrarSuministro, Exception {
        return bussinessSuministroLocal.buscarPredioPorNumInscripcion(numInscripcion);
    }

    @Override
    public void actualizarUnidadUso(TbUnidadUso tbUnidadUso) throws Exception {
        this.bussinessSuministroLocal.actualizarUnidadUso(tbUnidadUso);
    }

    @Override
    public void eliminarUnidadUso(TbUnidadUso tbUnidadUso) throws Exception {
        this.bussinessSuministroLocal.eliminarUnidadUso(tbUnidadUso);
    }

    @Override
    public void registrarUnidadUso(TbUnidadUso tbUnidadUso) throws Exception {
        this.bussinessSuministroLocal.registrarUnidadUso(tbUnidadUso);
    }

    @Override
    public Long registrarPredioDesdeSuministroPadre(ObjetoRegistrarPredio orp, Long numInscripcionPadre) throws ExceptionAdministrarSuministro, Exception {
        return this.bussinessSuministroLocal.registrarPredioDesdeSuministroPadre(orp, numInscripcionPadre);
    }

    @Override
    public Long actualizarPredioSinComplementario(TbPredio tbPredio, TbPredioDireccion tbPredioDireccion, TbPredioTitular tbPredioTitular) throws Exception {
        return this.bussinessSuministroLocal.actualizarPredioSinComplementario(tbPredio, tbPredioDireccion, tbPredioTitular);
    }

    @Override
    public TbContratoSuministro buscarContrato(int numContrato) throws Exception {
        return this.bussinessSuministroLocal.buscarContrato(numContrato);
    }

    @Override
    public boolean actualizarContrato(TbContratoSuministro tbContratoSuministro) throws Exception {
        return this.bussinessSuministroLocal.actualizarContrato(tbContratoSuministro);
    }

    @Override
    public boolean isAsignadoCliente_UnidadUso(Long numUnidad) throws Exception {
        return bussinessSuministroLocal.isAsignadoCliente_UnidadUso(numUnidad);
    }

    @Override
    public Long buscarSuministroACPorNumInscripcionPadre(Long numInscripcion) throws Exception {
        return this.bussinessSuministroLocal.buscarSuministroACPorNumInscripcionPadre(numInscripcion);
    }

    @Override
    public TbUnidadUso registrarUnidadUso(TbUnidadUso tbUnidadUso, Long numInscripcion, TbClientePK cliente, List<TbUnidadUso> listaUnidProrr, TbUnidadUsoNombreComercial tbUnidadUsoNombreComercial) throws RuntimeException {
        return bussinessSuministroLocal.registrarUnidadUso(tbUnidadUso, numInscripcion, cliente, listaUnidProrr,tbUnidadUsoNombreComercial);
    }

    @Override
    public TbUnidadUso actualizarUnidadUso(TbUnidadUso tbUnidadUso, TbClientePK cliente, List<TbUnidadUso> listaUnidProrr,TbUnidadUsoNombreComercial tbUnidadUsoNombreComercial) throws RuntimeException {
        return bussinessSuministroLocal.actualizarUnidadUso(tbUnidadUso, cliente, listaUnidProrr,tbUnidadUsoNombreComercial);
    }

    @Override
    public TableBeanBinding_Cliente getTableBeanBinding_Cliente(TbClientePK tbClientePK) throws Exception {
        return this.bussinessSuministroLocal.buscarTableBeanBinding_Cliente(tbClientePK);
    }

    @Override
    public TableBeanBinding_ClienteDireccion getTableBeanBinding_ClienteDireccion(Long idDireccionCliente) throws Exception {
        return this.bussinessSuministroLocal.buscarTableBeanBinding_ClienteDireccion(idDireccionCliente);
    }

    @Override
    public boolean anularSuministro(long idSuministro, boolean opAnularPredio, boolean opAnularSuministroHijo, String observaciones) throws ExceptionAdministrarSuministro {
        return this.bussinessSuministroLocal.anularSuministro(idSuministro, opAnularPredio, opAnularSuministroHijo, observaciones);
    }

    @Override
    public boolean poseePredioContrato_Suministro(int numContrato) throws ExceptionAdministrarSuministro, Exception {
        return this.bussinessSuministroLocal.poseePredioContrato_Suministro(numContrato);
    }

    @Override
    public boolean activarSuministro(long idSuministro, boolean opActivarPredio, boolean opAactivarSuministroHijo, Boolean flagActivarFacturacion, String observaciones) throws ExceptionAdministrarSuministro {
        return this.bussinessSuministroLocal.activarSuministro(idSuministro, opActivarPredio, opAactivarSuministroHijo, flagActivarFacturacion, observaciones);
    }

    @Override
    public TO_SuministroHeader buscarContrato_Suministro(int numContrato, int tipoSuministro) throws ExceptionAdministrarSuministro, Exception {
        return this.bussinessSuministroLocal.buscarContrato_Suministro(numContrato, tipoSuministro);
    }

    @Override
    public TO_SuministroGrupo buscarTO_SuministroGrupo(Long nunInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return this.bussinessSuministroLocal.buscarTO_SuministroGrupo(nunInscripcion);
    }

    @Override
    public List<TO_SuministroGrupo> asignarGruposASuministros(List<TO_SuministroGrupo> suministroGrupos, Boolean grupoParaImpresionRecibos) throws Exception {
        return this.bussinessSuministroLocal.asignarGruposASuministros(suministroGrupos, grupoParaImpresionRecibos);
    }

    @Override
    public TO_SuministroGrupo buscarTO_SuministroConGrupo(Long numInscripcion) throws ExceptionAdministrarSuministro, Exception {
        return this.bussinessSuministroLocal.buscarTO_SuministroConGrupo(numInscripcion);
    }

    @Override
    public boolean asignarGrupoASuministro(Long numInscripcion, Integer numGrupo, Boolean retirarDeGrupo, String motivo, Boolean grupoParaImpresionRecibos) throws ExceptionAdministrarSuministro, Exception {
        return this.bussinessSuministroLocal.asignarGrupoASuministro(numInscripcion, numGrupo, retirarDeGrupo, motivo, grupoParaImpresionRecibos);
    }

    @Override
    public TO_SuministroCiclos buscarCambiarSumnistroCiclo(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return this.bussinessSuministroLocal.buscarCambiarSumnistroCiclo(numInscripcion);
    }

    @Override
    public boolean actualizarCicloSuministro(long numInscripcion, int idCiclo) throws ExceptionAdministrarSuministro, Exception {
        return this.bussinessSuministroLocal.actualizarCicloSuministro(numInscripcion, idCiclo);
    }

    @Override
    public TO_AdministrarSuministro cargarListaSuministroUsuario(long codigoSumi) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return this.bussinessSuministroLocal.cargarListaSuministroUsuario(codigoSumi);
    }

    @Override
    public TO_SuministroHeader buscarInfoSuministro(Long numInscripcion) throws RuntimeException {
        return bussinessSuministroLocal.buscarInfoSuministro(numInscripcion);
    }

    @Override
    public SuministroPadreConHIjos buscarSuministroPadreConHIjos(Long numInscirpcion) throws ExceptionAdministrarSuministro, Exception {
        return this.bussinessSuministroLocal.buscarSuministroPadreConHIjos(numInscirpcion);
    }

    @Override
    public SuministroSecuenciaRutasLecturas buscarSuministroSecuenciaLecturas(long nunInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return this.bussinessSuministroLocal.buscarSuministroSecuenciaLecturas(nunInscripcion);
    }

    @Override
    public List<TbRutaLectura> buscaRutaLectura(int idProvincia, int idDistrito) throws Exception {
        return this.bussinessSuministroLocal.buscaRutaLectura(idProvincia, idDistrito);
    }

    @Override
    public DataSuministroFactibilidad buscarServiciosSuministro(Long numInscripcion,Boolean independizacion) throws ExceptionAdministrarSuministro, ExceptionUsuario, Exception {
        return bussinessSuministroLocal.buscarServiciosSuministro(numInscripcion,independizacion);
    }

    @Override
    public void registrarConexionAgua(TbConexionAgua tbConexionAgua) throws ExceptionComercial, Exception {
        bussinessSuministroLocal.registrarConexionAgua(tbConexionAgua);
    }

    @Override
    public void registrarConexionDesague(TbConexionDesague tbConexionDesague) throws ExceptionComercial, Exception {
        bussinessSuministroLocal.registrarConexionDesague(tbConexionDesague);
    }

    @Override
    public List<TbSecuenciaLectura> buscarSecuenciasRutaLectura(int id_Ruta) throws Exception {
        return bussinessSuministroLocal.buscarSecuenciasRutaLectura(id_Ruta);

    }

    @Override
    public List<ca_Suministros_Secuenciar_x_Grupo> buscarSuministros_x_Grupo(int num_grupo) throws Exception {
        return bussinessSuministroLocal.buscarSuministros_x_Grupo(num_grupo);

    }

    @Override
    public List<Long> secuenciarSuministros_x_Grupo(List<TO_SecuenciarSuministro_x_Grupo> lista) {
        return bussinessSuministroLocal.secuenciarSuministros_x_Grupo(lista);
    }

    @Override
    public TO_PromedioSuministro buscarPromedioSuministro(Long numInscripcion) throws ExceptionAdministrarSuministro, Exception {
        return bussinessSuministroLocal.buscarPromedioSuministro(numInscripcion);
    }

    @Override
    public RespuestaRegistrarSuministro registrarSuministroUF(ObjetoRSUF objetoRSUF) throws RuntimeException {
        return bussinessSuministroLocal.registrarSuministroUF(objetoRSUF);
    }

    @Override
    public RespuestaRegistrarSuministro registrarSuministroMP(ObjetoRSMP objetoRSMP) throws RuntimeException {
        return bussinessSuministroLocal.registrarSuministroMP(objetoRSMP);
    }

    @Override
    public void darBajaUnidadUso(Long numUnidadUso, List<TbUnidadUso> tbUnidadUsos) throws RuntimeException {
        bussinessSuministroLocal.darBajaUnidadUso(numUnidadUso, tbUnidadUsos);
    }

    @Override
    public TbSecuenciaReparto buscarSecuenciaReparto(TbSecuenciaRepartoPK repartoPK) throws Exception {
        return bussinessSuministroLocal.buscarSecuenciaReparto(repartoPK);
    }

    @Override
    public TbRutaReparto buscarRutaReparto(int idCorrRutaReparto) throws Exception {
        return bussinessSuministroLocal.buscarRutaReparto(idCorrRutaReparto);
    }

    @Override
    public SuministroSecuenciaRutasLecturas buscarSuministroSecuenciaReparto(Long nunInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return bussinessSuministroLocal.buscarSuministroSecuenciaReparto(nunInscripcion);
    }

    @Override
    public boolean guardaSecuenciaReparto(Integer rutaReparto, Long inscripcion, Integer secuencia, String obs, Integer prov, Integer dist) throws Exception {
        return bussinessSuministroLocal.guardaSecuenciaReparto(rutaReparto, inscripcion, secuencia, obs, prov, dist);
    }

    @Override
    public SolicitudSuministro buscarInfoRptaSimpleSolicitud(long numSolicitud) throws RuntimeException {
        return bussinessSuministroLocal.buscarInfoRptaSimpleSolicitud(numSolicitud);
    }

    @Override
    public SolicitudSuministro buscarInfoRptaSimpleSolicitudOficioRespuesta(long numSolicitud) throws RuntimeException {
        return bussinessSuministroLocal.buscarInfoRptaSimpleSolicitudOficioRespuesta(numSolicitud);
    }

    @Override
    public List<TbRutaReparto> buscaRutasReparto(int idProvincia, int idDistrito) throws Exception {
        return bussinessSuministroLocal.buscaRutasReparto(idProvincia, idDistrito);
    }

    @Override
    public void darRespuestaCambioTitular(Boolean rpta, long numSolicitud, String razon) throws RuntimeException {
        bussinessSuministroLocal.darRespuestaCambioTitular(rpta, numSolicitud, razon);
    }

    @Override
    public SolicitudSuministro buscarInfoRptaSimpleSolicitudOficioRespuesta(long oficioNumero, int oficioAnio,long idCorrZonal) throws Exception,RuntimeException {
        return bussinessSuministroLocal.buscarInfoRptaSimpleSolicitudOficioRespuesta(oficioNumero, oficioAnio,idCorrZonal);
    }

    @Override
    public void realizarCambioTitular(long numSolicitud) throws Exception {
        bussinessSuministroLocal.realizarCambioTitular(numSolicitud);
    }

    @Override
    public List<TableBeanBinding_SecuenciaReparto> buscarTBBSecuenciasRutaReparto(int numCorrRuta) {
        return bussinessSuministroLocal.buscarTBBSecuenciasRutaReparto(numCorrRuta);
    }

    @Override
    public TbSuministroTitular buscarTbSuministroTitularDeSuministro(long numInscripcion) throws RuntimeException {
        return bussinessSuministroLocal.buscarTbSuministroTitularDeSuministro(numInscripcion);
    }

    @Override
    public List<TbCategoria> obtenerCategoriaDelSuministro(long numInscripcion) throws Exception {
        return bussinessSuministroLocal.obtenerCategoriaDelSuministro(numInscripcion);
    }

    @Override
    public Map<Long, Map> guardarInspeccionDesagueIndustrial(TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion, TbDesagueIndustrialInspeccionAnexo02 tbDesagueIndustrialInspeccionAnexo02, TbConexionDesague obj_toconexdesa) throws Exception {
        return bussinessSuministroLocal.guardarInspeccionDesagueIndustrial(tbDesagueIndustrialInspeccion, tbDesagueIndustrialInspeccionAnexo02, obj_toconexdesa);
    }

    @Override
    public TbDesagueIndustrialInspeccion buscarInspeccionDesagueIndustrialxSuministro(Long num_inscripcion) throws Exception {
        return bussinessSuministroLocal.buscarInspeccionDesagueIndustrialxSuministro(num_inscripcion);
    }

    @Override
    public List<TbDesagueIndustrialInspeccion> buscarInspeccionesDesagueIndustrialxSuministro(Long num_inscripcion) throws Exception {
        return bussinessSuministroLocal.buscarInspeccionesDesagueIndustrialxSuministro(num_inscripcion);
    }

    @Override
    public TbDesagueIndustrialInspeccion buscarInspeccionDesagueIndustrial(Long id) throws Exception {
        return bussinessSuministroLocal.buscarInspeccionDesagueIndustrial(id);
    }    
    
    @Override
    public TO_Cliente buscarSuministroTitular(Long numSuministro) throws Exception {
        return bussinessSuministroLocal.buscarSuministroTitular(numSuministro);
    }  
    
    @Override
    public TO_Cliente buscarSuministroTitularService(Long numSuministro) throws Exception {
        return bussinessSuministroLocal.buscarSuministroTitularService(numSuministro);
    }
    
    @Override
    public void verificarSuministro(Long inscripcion) throws Exception{
        bussinessSuministroLocal.buscarSuministro(inscripcion, false);
    }
    
    @Override
    public List<TbCategoria> obtenerCategoriasDelSuministro(Long numInscripcion) throws Exception{
        return bussinessSuministroLocal.obtenerCategoriaDelSuministro(numInscripcion);
    }
    
    @Override
    public List<med_TableBeanBinding_HistoricoConsumoPeriodo> obtenerHistoricoConsumoPorSuministro( Long numInscripcion) throws RuntimeException{
        return bussinessSuministroLocal.obtenerHistoricoConsumoPorSuministro(numInscripcion);
    }
    
    @Override
    public TO_SuministroHeader buscarSuministroEmitirInspeccionVMA( Long numInscripcion) throws RuntimeException{
        return bussinessSuministroLocal.buscarSuministroEmitirInspeccionVMA(numInscripcion);
    }

    @Override
    public TO_DatosSuministro buscarDatosSuministro(Long numInscripcion) throws Exception{
        return bussinessSuministroLocal.buscarDatosSuministro(numInscripcion);
    }
    
    @Override
    public DataUsuariosEmpresa buscarUsuarioEmpresaByNumSuministro(Long numSuministro) throws Exception{
        return bussinessSuministroLocal.buscarUsuarioEmpresaByNumSuministro(numSuministro);
    }
    
    @Override
    public List<DataUsuariosEmpresa> buscarUsuarioEmpresaByCodCatrastral(int idProvincia,int idDistrito,int idSector,int idManzana,int lote,int sublote) throws Exception{
        return bussinessSuministroLocal.buscarUsuarioEmpresaByCodCatrastral(idProvincia, idDistrito, idSector, idManzana, lote, sublote);
    }
    
    @Override
    public Long registrarNotificacionRecuperoUsuario(TbRecuperoDirecto tbRecuperoDirecto, List<TbRecuperoDirectoHecho> listaTbRecuperoDirectoHecho)throws Exception{
        return bussinessSuministroLocal.registrarNotificacionRecuperoUsuario(tbRecuperoDirecto, listaTbRecuperoDirectoHecho);
    }
    
    @Override
    public TbRecuperoDirecto obtenerRecuperoDirectoById(Long idCorrRecuperoDirecto) throws Exception{
        return bussinessSuministroLocal.obtenerRecuperoDirectoById(idCorrRecuperoDirecto);
    }
    
    @Override
    public void guardarRecuperoDesIndNoFacturado(Long numInscripcion, BigDecimal montoRecupero)throws Exception{
        bussinessSuministroLocal.guardarRecuperoDesIndNoFacturado(numInscripcion, montoRecupero);
    }
    
    @Override
    public TO_SuministroGrupo verificaSuministroParaProgramaCorteLevantamiento(Long nunInscripcion, Integer codTipoAccion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception{
        return this.bussinessSuministroLocal.verificaSuministroParaProgramaCorteLevantamiento(nunInscripcion, codTipoAccion);
    }
    
    @Override
    public DatosReclamoRegistrarSuministro buscarReclamoParaRegistrarSuministro(long numReclamo) throws Exception {
        return bussinessSuministroLocal.buscarReclamoParaRegistrarSuministro(numReclamo);
    }

    @Override
    public DatosReclamoRegistrarSuministro buscarReconsideracionParaRegistrarSuministro(long numRecursoReconsideracion) throws Exception {
        return bussinessSuministroLocal.buscarReconsideracionParaRegistrarSuministro(numRecursoReconsideracion);
    }

    @Override
    public DatosReclamoRegistrarSuministro buscarSolicitudAplicacionParaRegistrarSuministro(long numSolicitudAplicacion) throws Exception {
        return bussinessSuministroLocal.buscarSolicitudAplicacionParaRegistrarSuministro(numSolicitudAplicacion);
    }
    
    @Override
    public DatosSuministroRegistrarSuministro registrarSuministroReclamo(long numInscripcion, int tipoDocumentoReclamo, long numDocumentoReclamo, String idTipoDocumentoTitular, String numDocumentoTitular) throws Exception {
        return bussinessSuministroLocal.registrarSuministroReclamo(numInscripcion, tipoDocumentoReclamo, numDocumentoReclamo, idTipoDocumentoTitular, numDocumentoTitular);
    }
    
    @Override
    public TbClienteRucEstablecimiento buscarClienteRucEstablecimiento(long numInscripcion) throws Exception {
        return bussinessSuministroLocal.buscarClienteRucEstablecimiento(numInscripcion);
    }
    
    @Override
    public void guardarClienteRucEstablecimiento(long numInscripcion, long idCorrClienteRucEstablecimiento, String razonSocial) throws Exception {
        bussinessSuministroLocal.guardarClienteRucEstablecimiento(numInscripcion, idCorrClienteRucEstablecimiento, razonSocial);
    }
    
    @Override
    public TO_SuministroFichaCatastral buscarFichasCatastralesSuministro(Long numInscripcion) throws Exception {
        return bussinessSuministroLocal.buscarFichasCatastralesSuministro(numInscripcion);
    }
    
    @Override
    public TO_FichaCatastral obtenerDatosFichaCatastral(Long numInscripcion) throws Exception {
        return bussinessSuministroLocal.obtenerDatosFichaCatastral(numInscripcion);
    }
    
    @Override
    public TO_FichaCatastralListas_Otass obtenerDatosFichaCatastralListas() throws Exception{
        return bussinessSuministroLocal.obtenerDatosFichaCatastralListas();
    }
    
    @Override
    public void guardarFichaCatastral(TO_FichaCatastral toFicha) throws Exception {
        bussinessSuministroLocal.guardarFichaCatastral(toFicha);
    }
    
    @Override
    public void guardarDireccionRepartoRecibo(long numInscripcion, String direccionReparto) throws Exception {
        bussinessSuministroLocal.guardarDireccionRepartoRecibo(numInscripcion, direccionReparto);
    }
    
    @Override
    public void anularFichaCatastral(Long idCorrFichaCatastral, String motivoAnulacion) throws Exception{
        bussinessSuministroLocal.anularFichaCatastral(idCorrFichaCatastral, motivoAnulacion);
    }
     @Override
    public void registrarConsumoEps(TbConsumoEps consumo) throws Exception {
          bussinessSuministroLocal.registrarConsumoEps(consumo);
    } 
    
    @Override
    public TO_Cliente_Problema_Web buscarSuministroProblemaService(Long numSuministro) throws Exception {
        return bussinessSuministroLocal.buscarSuministroProblemaService(numSuministro);
    }
    
    @Override
    public TbDesagueIndustrialFacturado buscarUltimoTbDesagueIndustrialFacturadoxSuministro(Long num_inscripcion) throws Exception {
        return this.bussinessSuministroLocal.buscarUltimoTbDesagueIndustrialFacturadoxSuministro(num_inscripcion);
    }
    
    @Override
    public TbDesagueIndustrialInspeccion obtenerUltimoTbDesagueIndustrialInspeccionDeSuministro(Long num_inscripcion) throws Exception {
        return this.bussinessSuministroLocal.obtenerUltimoTbDesagueIndustrialInspeccionDeSuministro(num_inscripcion);
    }
    
    @Override
    public void actualizarTbDesagueIndustrialInspeccion(TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion) throws Exception {
        this.bussinessSuministroLocal.actualizarTbDesagueIndustrialInspeccion(tbDesagueIndustrialInspeccion);
    }
    
    @Override
    public List<TO_SuministroSubsidiado> buscarSuministrosSubsidiados_To() throws Exception {
        return bussinessSuministroLocal.buscarSuministrosSubsidiados_To();
    }
    
    @Override
    public void registrarSuministroSubsidiado(TbSuministroSubsidiado tbSuministroSubsidiado, Boolean isUpdate) throws Exception {
        this.bussinessSuministroLocal.registrarSuministroSubsidiado(tbSuministroSubsidiado,isUpdate);
    }
    
    @Override
    public TbSuministroSubsidiado verificarSuministroSubsidiado(Long numInscripcion) throws NullPointerException,Exception,NumberFormatException {
        return bussinessSuministroLocal.verificarSuministroSubsidiado(numInscripcion);
    }
    
    @Override
    public void anularSuministroSubsidiado(TO_SuministroSubsidiado toSuministroSubsidiado) throws Exception {
        this.bussinessSuministroLocal.anularSuministroSubsidiado(toSuministroSubsidiado);
    }

    @Override
    public List<TO_UsuarioPotencialUnd> buscarUsuariosPotencialesUnd(Integer tipoBusqueda, Long numInscripcion, Integer idProvincia, Integer idDistrito, Integer idCategoria, String idEstadoDesague, String codCiiu, Integer consumoMin, Integer consumoMax,String direccion) throws Exception {
        return bussinessSuministroLocal.buscarUsuariosPotencialesUnd(tipoBusqueda, numInscripcion, idProvincia, idDistrito, idCategoria, idEstadoDesague, codCiiu, consumoMin, consumoMax,direccion);
    }
    
    @Override
    public Integer guardarUsuariosPotencialesUnd(List<TbUsuarioPotencialUnd> lista) throws Exception {
        return bussinessSuministroLocal.guardarUsuariosPotencialesUnd(lista);
    }
    
    @Override
    public List<TO_Consulta> getListaSectoresOperacionalGis(int idProvincia, int idDistrito) throws Exception {
        return bussinessSuministroLocal.getListaSectoresOperacionalGis(idProvincia, idDistrito);
    }
    
     @Override
    public List<TO_Consulta> getListaInfraestructuraGis(int idProvincia, int idDistrito) throws Exception {
        return bussinessSuministroLocal.getListaInfraestructuraGis(idProvincia, idDistrito);
    }
    
    @Override
    public String obtenerNombreTitularSuministro(Long numInscripcion) throws Exception {
        return this.bussinessSuministroLocal.obtenerNombreTitularSuministro(numInscripcion);
    }
}    
