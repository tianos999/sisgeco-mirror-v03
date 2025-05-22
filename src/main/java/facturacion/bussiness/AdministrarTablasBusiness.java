/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.bussiness;

import catastro.business.BussinessSuministroLocal;
import catastro.dao.AdministrarSuministroDAOLocal;
import comercial.dao.entity.TbServicioFacadeLocal;
import comercial.entity.TbAmbitoTarifario;
import comercial.entity.TbAmbitoTarifarioCategoria;
import comercial.entity.TbAmbitoTarifarioCategoriaVolumenMinimo;
import comercial.entity.TbAmbitoTarifarioCategoriaVolumenesAsignados;
import comercial.entity.TbAmbitoTarifarioTarifa;
import comercial.entity.TbAsientosInterface;
import comercial.entity.TbBanco;
import comercial.entity.TbBancoEmpresa;
import comercial.entity.TbBancoEmpresaCuentaCorriente;
import comercial.entity.TbCargosSuministro;
import comercial.entity.TbCategoria;
import comercial.entity.TbCheque;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbConceptos;
import comercial.entity.TbDescuentosDesabastecimientoPadron;
import comercial.entity.TbDescuentosDesabastecimientoPadronDetalle;
import comercial.entity.TbDistritoAmbitoTarifario;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbParametros;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPeriodoEstadoDistrito;
import comercial.entity.TbPeriodoEstadoDistritoSimuladorFacturacion;
import comercial.entity.TbPeriodoEstadoDistritoSimuladorFacturacionPK;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbServicio;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroTitular;
import comercial.entity.TbSuministrosReciboDigital;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionAdministrarTablas;
import exceptions.ExceptionComercial;
import facturacion.dao.AdministrarTablasDAOLocal;
import helper.Fecha;
import helper.Funciones;
import helper.OrdenaListas;
import helper.Utiles_Convert_Entidad_TO;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import mac.business.RegistroSolicitudesLocal;
import mac.dao.AdministrarSolicitudesDAOLocal;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.multipart.MultipartFile;
import pojo.AmbitoTarifarioCategoriaVolumenesAsignados_TO;
import pojo.DatosSuministroReciboDigital;
import pojo.Desabastecimientos;
import pojo.ImporteGeneradosConsumoCategoria;
import pojo.ImporteGeneradosSuministro;
import pojo.InfoSuministroReciboDigital;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioFiltroListas;
import servicio.ServicioListas;
import to.ResponseAfiliaciacionVisanet;
import to.TO_AmbitoTarifario;
import to.TO_AmbitoTarifarioCategoria;
import to.TO_AmbitoTarifarioCategoriaVolumenesAsignados;
import to.TO_AmbitoTarifarioTarifa;
import to.TO_Cargo;
import to.TO_Categoria;
import to.TO_Periodo;
import to.TO_Respuesta;
import to.TO_SuministroCargos;
import to.TO_SuministroHeader;

/**
 *
 * @author kelly
 */
public class AdministrarTablasBusiness implements AdministrarTablasBusinessLocal {

    @Autowired
    private ServicioListas servicioListas;
    @Autowired
    private ServicioFiltroListas servicioFiltroListas;
    @Autowired
    private AdministrarSolicitudesDAOLocal administrarSolicitudesDAOLocal;
    AdministrarTablasDAOLocal administrarTablasDAOLocal;
    @Autowired
    private AdministrarSuministroDAOLocal administrarSuministroDAOLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private BussinessSuministroLocal bussinessSuministroLocal;
    @Autowired
    private RegistroSolicitudesLocal registroSolicitudesLocal;
    @Autowired
    private TbServicioFacadeLocal tbServicioFacadeLocal;
    private static Logger verlog = LoggerFactory.getLogger(AdministrarTablasBusiness.class);

    public AdministrarTablasDAOLocal getAdministrarTablasDAOLocal() {
        return administrarTablasDAOLocal;
    }

    public void setAdministrarTablasDAOLocal(AdministrarTablasDAOLocal administrarTablasDAOLocal) {
        this.administrarTablasDAOLocal = administrarTablasDAOLocal;
    }

    public AdministrarSuministroDAOLocal getAdministrarSuministroDAOLocal() {
        return administrarSuministroDAOLocal;
    }

    public void setAdministrarSuministroDAOLocal(AdministrarSuministroDAOLocal administrarSuministroDAOLocal) {
        this.administrarSuministroDAOLocal = administrarSuministroDAOLocal;
    }

    @Override
    public TbCategoria buscarCategoria(long idCategoria) throws Exception {
        Session s = null;
        TbCategoria categoria = null;
        try {
            s = Sesion.getSesionComercial();
            categoria = administrarTablasDAOLocal.buscarTbCategoria(s, idCategoria);
        } finally {
            Sesion.cerrarSession(s);
        }
        return categoria;
    }

    @Override
    public TO_Categoria buscarCategoria(Long idCategoria) throws RuntimeException {
        Session s = null;
        TO_Categoria categoria = null;
        try {
            s = Sesion.getSesionComercial();
            TbCategoria tbCategoria = administrarTablasDAOLocal.buscarTbCategoria(s, idCategoria);
            if (tbCategoria != null) {
                categoria = new TO_Categoria();
                categoria.setId(tbCategoria.getIdCorrCategoria());
                categoria.setAbreviatura(tbCategoria.getAbreviatura());
                categoria.setDescripcion(tbCategoria.getDescripcionCategoria());
                categoria.setIdClaseUnidUso(tbCategoria.getIdClaseUnidadUsoT());
                TbObjetoTipo tbObjetoTipo = ServicioListas.obtenerTbObjetoTipo(servicioListas.getListaClaseUnidadUso(), tbCategoria.getIdClaseUnidadUsoT());
                if (tbObjetoTipo != null) {
                    categoria.setDescClaseUnidUso(tbObjetoTipo.getDescripcion());
                }
            } else {
                verlog.warn("CATEGORIA NO ENCONTRADA");
                throw new RuntimeException("CATEGOR&Iacute;A NO ENCONTRADA");
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return categoria;
    }

    @Override
    public boolean eliminarCategoria(long tbCategoria) throws Exception {
        Session s = null;
        boolean b = false;
        try {
            s = Sesion.getSesionComercial();
            b = this.administrarTablasDAOLocal.eliminarCategoria(s, tbCategoria);
        } finally {
            Sesion.cerrarSession(s);
        }
        servicioListas.cargaListaCategoria();
        return b;
    }

    @Override
    public List<TbCategoria> obtenerTodasCategoria() throws RuntimeException {
        Session s = null;
        List<TbCategoria> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarTablasDAOLocal.obtenerTodasCategoria(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public boolean buscarCategoriaPorDescripcion(String descripcion) throws Exception {
        Session s = null;
        boolean b = false;
        try {
            s = Sesion.getSesionComercial();
            b = administrarTablasDAOLocal.buscarCategoriaPorDescripcion(s, descripcion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return b;
    }

    @Override
    public List<TbAmbitoTarifario> obtenerTodosAmbitosTarifarios() throws RuntimeException {
        Session s = null;
        List<TbAmbitoTarifario> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarTablasDAOLocal.obtenerTodosAmbitosTarifarios(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbAmbitoTarifario buscarAmbitoTarifario(long idAmbitoTarifario) throws RuntimeException {
        Session s = null;
        TbAmbitoTarifario tbAmbitoTarifario = null;
        try {
            s = Sesion.getSesionComercial();
            tbAmbitoTarifario = administrarTablasDAOLocal.buscarAmbitoTarifario(s, idAmbitoTarifario);
            Collection<TbAmbitoTarifarioCategoria> tbAmbitoTarifarioCategoriaCollection = tbAmbitoTarifario.getTbAmbitoTarifarioCategoriaCollection();
            for (TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria : tbAmbitoTarifarioCategoriaCollection) {
                TbCategoria tbCategoria = tbAmbitoTarifarioCategoria.getTbCategoria();
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbAmbitoTarifario;
    }

    @Override
    public List<TbAmbitoTarifarioCategoria> buscarAmbTarifarioCatPorAmbTarifario(long idAmbitoTarifario) throws Exception {
        Session s = null;
        List<TbAmbitoTarifarioCategoria> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarTablasDAOLocal.buscarAmbTarifarioCatPorAmbTarifario(s, idAmbitoTarifario);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbAmbitoTarifarioTarifa> buscarAmbTarifarioTarifPorAmbTarifarioCat(long idAmbitoTarifarioCat) throws Exception {
        Session s = null;
        List<TbAmbitoTarifarioTarifa> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarTablasDAOLocal.buscarAmbTarifarioTarifPorAmbTarifarioCat(s, idAmbitoTarifarioCat);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

//    @Override
//    public TbAmbitoTarifarioCategoria buscarAmbTarifarioCategoria(long idAmbitoTarifarioCat) throws Exception {
//        Session s = Sesion.getSesionComercial();
//        TbAmbitoTarifarioCategoria ambitoTarifarioCategoria = null;
//        try {
//            ambitoTarifarioCategoria = administrarTablasDAOLocal.buscarAmbTarifarioCategoria(s, idAmbitoTarifarioCat);
//        } finally {
//            if (s != null && s.isOpen()) {
//                s.close();
//            }
//        }
//        return ambitoTarifarioCategoria;
//    }
    @Override
    public TbAmbitoTarifarioTarifa buscarAmbTarifarioTarifa(long idAmbitoTarifarioTarifa) throws Exception {
        Session s = null;
        TbAmbitoTarifarioTarifa ambitoTarifarioTarifa = null;
        try {
            s = Sesion.getSesionComercial();
            ambitoTarifarioTarifa = administrarTablasDAOLocal.buscarAmbTarifarioTarifa(s, idAmbitoTarifarioTarifa);
        } finally {
            Sesion.cerrarSession(s);
        }
        return ambitoTarifarioTarifa;
    }

    @Override
    public boolean guardarActualizarAmbitoTarifario(TO_AmbitoTarifario to_AmbitoTarifario, boolean isNuevo) throws Exception {
        Session s = null;
        boolean b = false;
        try {
            s = Sesion.getSesionComercial();
            b = administrarTablasDAOLocal.guardarActualizarAmbitoTarifario(s, to_AmbitoTarifario, isNuevo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return b;
    }

    @Override
    public void actualizarAmbitoTarifarioCategoria(TO_AmbitoTarifarioCategoria to_AmbitoTarifarioCategoria, List<TO_AmbitoTarifarioTarifa> listTO_AmbitoTarifarioTarifa2, List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> listVolumenAsignados) throws RuntimeException {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            int i = 0;
            int volumenMinimo = to_AmbitoTarifarioCategoria.getVolumenMinimo();
            evaluarPMOAmbitoTarifarioCategoriaVolumenesAsignados(listVolumenAsignados);
            TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria = (TbAmbitoTarifarioCategoria) s.get(TbAmbitoTarifarioCategoria.class, to_AmbitoTarifarioCategoria.getAmbitoTarifarioCategoria());
            if (tbAmbitoTarifarioCategoria == null) {
                throw new ExceptionAdministrarTablas("NO EXISTE AMBITO CATEGORIA");
            }
            if (!tbAmbitoTarifarioCategoria.isHabilitado()) {
                throw new ExceptionAdministrarTablas("AMBITO CATEGORIA NO SE ENCUENTRA HABILITADA");
            }
            List<TO_AmbitoTarifarioTarifa> nuevaListaAgua = new ArrayList();
            List<TO_AmbitoTarifarioTarifa> nuevaListaDes = new ArrayList();
            for (TO_AmbitoTarifarioTarifa to_AmbitoTarifarioTarifa : listTO_AmbitoTarifarioTarifa2) {
                if (to_AmbitoTarifarioTarifa.getOperacion() != 3) {
                    if (to_AmbitoTarifarioTarifa.getIdTipoServicio().equals(Parametro.IdTipoServicioT_AGUA.getVal())) {
                        nuevaListaAgua.add(to_AmbitoTarifarioTarifa);
                    } else if (to_AmbitoTarifarioTarifa.getIdTipoServicio().equals(Parametro.IdTipoServicioT_DESAGUE.getVal())) {
                        nuevaListaDes.add(to_AmbitoTarifarioTarifa);
                    }
                }
            }
            if (!nuevaListaAgua.isEmpty() && !nuevaListaDes.isEmpty()) {
                JSONObject objRangosAgua = JSONObject.fromObject(verificarRangosAmbitoTarifarioTarifa(nuevaListaAgua, "AGUA"));
                JSONObject objRangosDesague = JSONObject.fromObject(verificarRangosAmbitoTarifarioTarifa(nuevaListaDes, "DESAGUE"));
                if (objRangosAgua.getBoolean("exito")) {
                    if (objRangosDesague.getBoolean("exito")) {
                        administrarTablasDAOLocal.actualizarAmbitoTarifarioCategoria(s, tbAmbitoTarifarioCategoria, listTO_AmbitoTarifarioTarifa2, listVolumenAsignados, volumenMinimo);
                    } else {
                        throw new ExceptionAdministrarTablas(objRangosDesague.getString("mensaje"));
                    }
                } else {
                    throw new ExceptionAdministrarTablas(objRangosAgua.getString("mensaje"));
                }
            } else {
                throw new ExceptionAdministrarTablas("DEBE EXISTIR AL MENOS UN RANGO DE CADA TIPO DE SERVICIO");
            }
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private void evaluarPMOAmbitoTarifarioCategoriaVolumenesAsignados(List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> listVolumenAsignados) {
        int contador = 0;
        for (TO_AmbitoTarifarioCategoriaVolumenesAsignados ambitoTarifarioCategoriaVolumenesAsignados : listVolumenAsignados) {
            if (ambitoTarifarioCategoriaVolumenesAsignados.isPmo()) {
                contador++;
            }
        }

        if (contador < 1) {
            throw new ExceptionAdministrarTablas("DEBE EXISTIR UN VOLUMEN ASIGNADO AL PMO");
        }
        if (contador > 1) {
            throw new ExceptionAdministrarTablas("DEBE EXISTIR SOLO UN VOLUMEN ASIGNADO AL PMO");
        }

    }

    @Override
    public void guardarAmbitoTarifarioCategoria(TO_AmbitoTarifarioCategoria to_AmbitoTarifarioCategoria, List<TO_AmbitoTarifarioTarifa> listTO_AmbitoTarifarioTarifa2, List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> listVolumenAsignados) throws RuntimeException {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            int volumenMinimo = to_AmbitoTarifarioCategoria.getVolumenMinimo();
            List<TO_AmbitoTarifarioTarifa> nuevaListaAgua = new ArrayList();
            List<TO_AmbitoTarifarioTarifa> nuevaListaDes = new ArrayList();
            evaluarPMOAmbitoTarifarioCategoriaVolumenesAsignados(listVolumenAsignados);
            for (TO_AmbitoTarifarioTarifa to_AmbitoTarifarioTarifa : listTO_AmbitoTarifarioTarifa2) {
                if (to_AmbitoTarifarioTarifa.getOperacion() != 3) {
                    if (to_AmbitoTarifarioTarifa.getIdTipoServicio().equals(Parametro.IdTipoServicioT_AGUA.getVal())) {
                        nuevaListaAgua.add(to_AmbitoTarifarioTarifa);
                    } else if (to_AmbitoTarifarioTarifa.getIdTipoServicio().equals(Parametro.IdTipoServicioT_DESAGUE.getVal())) {
                        nuevaListaDes.add(to_AmbitoTarifarioTarifa);
                    }
                }
            }
            if (!nuevaListaAgua.isEmpty() && !nuevaListaDes.isEmpty()) {
                JSONObject objRangosAgua = JSONObject.fromObject(verificarRangosAmbitoTarifarioTarifa(nuevaListaAgua, "AGUA"));
                JSONObject objRangosDesague = JSONObject.fromObject(verificarRangosAmbitoTarifarioTarifa(nuevaListaDes, "DESAGUE"));
                if (objRangosAgua.getBoolean("exito")) {
                    if (objRangosDesague.getBoolean("exito")) {
                        administrarTablasDAOLocal.guardarAmbitoTarifarioCategoria(s, to_AmbitoTarifarioCategoria, listTO_AmbitoTarifarioTarifa2, listVolumenAsignados, volumenMinimo);
                    } else {
                        throw new ExceptionAdministrarTablas(objRangosDesague.getString("mensaje"));
                    }
                } else {
                    throw new ExceptionAdministrarTablas(objRangosAgua.getString("mensaje"));
                }
            } else {
                throw new ExceptionAdministrarTablas("DEBE EXISTIR AL MENOS UN RANGO DE CADA TIPO DE SERVICIO");
            }
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private String verificarRangosAmbitoTarifarioTarifa(List<TO_AmbitoTarifarioTarifa> listTbAmbitoTarifarioTarifa, String descServicio) {

        boolean c = true;
        String rango = "";
        JSONObject rpta = new JSONObject();
        java.util.Collections.sort(listTbAmbitoTarifarioTarifa, new Comparator() {
            @Override
            public int compare(Object o1, Object o2) {
                TO_AmbitoTarifarioTarifa z1 = (TO_AmbitoTarifarioTarifa) o1;
                TO_AmbitoTarifarioTarifa z2 = (TO_AmbitoTarifarioTarifa) o2;
                return z1.getRangoMin() - z2.getRangoMin();
            }
        });
        int tam = listTbAmbitoTarifarioTarifa.size();
        if (listTbAmbitoTarifarioTarifa.get(0).getRangoMin() == 0) {
            if (listTbAmbitoTarifarioTarifa.get(tam - 1).getRangoMax() == Parametro.RangoMaximoTarifa.getInt()) {
                for (int i = 0; i < tam; i++) {
                    if ((i + 1) < tam) {
                        if (listTbAmbitoTarifarioTarifa.get(i).getRangoMax() != listTbAmbitoTarifarioTarifa.get(i + 1).getRangoMin()) {
                            c = false;
                            rango = "MINIMO '" + listTbAmbitoTarifarioTarifa.get(i).getRangoMax() + "'";
                            break;
                        }
                    }
                }
            } else {
                rango = "MAXIMO '" + Parametro.RangoMaximoTarifa.getInt() + "'";
                c = false;
            }
        } else {
            rango = "MINIMO '" + Parametro.RangoMinimoTarifa.getInt() + "'";
            c = false;
        }
        rpta.put("exito", c);
        rpta.put("mensaje", "RANGOS FALTANTES: NO SE ENCONTR&Oacute; RANGO " + rango + " EN EL SERVICIO DE " + descServicio);
        return rpta.toString();
    }

    @Override
    public void deshabilitarAmbitoTarifario(long idAmbitoTarifario) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbAmbitoTarifario tbAmbitoTarifario = administrarTablasDAOLocal.buscarAmbitoTarifario(s, idAmbitoTarifario);
            if (tbAmbitoTarifario == null) {
                throw new ExceptionAdministrarTablas("&Aacute;MBITO TARIFARIO NO ENCONTRADO");
            }
            if (!tbAmbitoTarifario.getHabilitado()) {
                throw new ExceptionAdministrarTablas("&Aacute;MBITO TARIFARIO SE ENCUENTRA DESHABILITADO");
            }
            tbAmbitoTarifario.setHabilitado(false);
            administrarTablasDAOLocal.actualizarAmbitoTarifario(s, tbAmbitoTarifario);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void deshabilitarAmbitoTarifarioCategoria(long idAmbitoTarifarioCategoria) throws RuntimeException {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbAmbitoTarifarioCategoria ambitoTarifarioCategoria = administrarTablasDAOLocal.buscarAmbitoTarifarioCategoria(s, idAmbitoTarifarioCategoria);
            if (ambitoTarifarioCategoria == null) {
                throw new ExceptionAdministrarTablas("&Aacute;MBITO TARIFARIO CATEGOR&Iacute;A NO ENCONTRADO");
            }
            if (!ambitoTarifarioCategoria.isHabilitado()) {
                throw new ExceptionAdministrarTablas("&Aacute;MBITO TARIFARIO CATEGOR&Iacute;A SE ENCUENTRA DESHABILITADO");
            }
            ambitoTarifarioCategoria.setHabilitado(false);
            administrarTablasDAOLocal.actualizarAmbitoTarifarioCategoria(s, ambitoTarifarioCategoria);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public List<TbCategoria> obtenerCategoriasDisponiblesParaTarifas(long idAmbitoTarifario) throws RuntimeException {
        Session s = null;
        List<TbCategoria> lista = null;
        try {
            s = Sesion.getSesionComercial();
            TbAmbitoTarifario tbAmbitoTarifario = administrarTablasDAOLocal.buscarAmbitoTarifario(s, idAmbitoTarifario);
            Collection<TbAmbitoTarifarioCategoria> tbAmbitoTarifarioCategoriaCollection = tbAmbitoTarifario.getTbAmbitoTarifarioCategoriaCollection();
            lista = new ArrayList<TbCategoria>(1);
            for (TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria : tbAmbitoTarifarioCategoriaCollection) {
                if (!tbAmbitoTarifarioCategoria.isHabilitado()) {
                    continue;
                }
                lista.add(tbAmbitoTarifarioCategoria.getTbCategoria());
            }
            List<TbCategoria> categorias = administrarTablasDAOLocal.obtenerTodasCategoria(s);
            categorias.removeAll(lista);
            lista.clear();
            lista.addAll(categorias);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public boolean guardaDistritoAmbitoTarifario(TbDistritoAmbitoTarifario tbDistritoAmbitoTarifario, long idAmbitoTarifario, String descripcion) throws Exception {
        Session s = null;
        boolean b = false;
        try {
            s = Sesion.getSesionComercial();
            b = administrarTablasDAOLocal.guardaDistritoAmbitoTarifario(s, tbDistritoAmbitoTarifario, idAmbitoTarifario, descripcion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return b;
    }

    @Override
    public TbAmbitoTarifario buscaDistritoAmbitoTarifario(int idProvincia, int idDistrito) throws Exception {
        Session s = null;
        TbAmbitoTarifario ambitoTarifario = null;
        try {
            s = Sesion.getSesionComercial();
            ambitoTarifario = administrarTablasDAOLocal.buscaDistritoAmbitoTarifario(s, idProvincia, idDistrito);
        } finally {
            Sesion.cerrarSession(s);
        }
        return ambitoTarifario;
    }

    @Override
    public boolean modificaDistritoAmbitoTarifario(int idProvincia, int idDistrito, long nuevoidAmbitoTarifario, long idAmbitoTarifario, String descripcion) throws Exception {
        Session s = null;
        boolean b = false;
        try {
            s = Sesion.getSesionComercial();
            b = administrarTablasDAOLocal.modificaDistritoAmbitoTarifario(s, idProvincia, idDistrito, nuevoidAmbitoTarifario, idAmbitoTarifario, descripcion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return b;
    }

    @Override
    public void guardarParametro(TbParametros tbParametros) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.guardarParametro(s, tbParametros);
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public void actualizarParametro(TbParametros tbParametros) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.actualizarParametro(s, tbParametros);
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public void eliminarParametro(TbParametros tbParametros) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.eliminarParametro(s, tbParametros);
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public TbParametros obtenerParametro(String id) {
        Session s = null;
        TbParametros parametros = null;
        try {
            s = Sesion.getSesionComercial();
            parametros = administrarTablasDAOLocal.obtenerParametro(s, id);
        } finally {
            Sesion.cerrarSession(s);
        }
        return parametros;
    }

    @Override
    public List<TbParametros> obtenerListaParametros() {
        Session s = null;
        List<TbParametros> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarTablasDAOLocal.obtenerListaParametros(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbConceptos> buscarTodosTbConceptos() {
        Session s = null;
        List<TbConceptos> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarTablasDAOLocal.buscarTodosTbConceptos(s);
            if (lista != null) {
                OrdenaListas.ordenarTbConceptos(lista, true);
            }
        } catch (RuntimeException r) {
            verlog.warn(r.getMessage(), r);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbConceptos buscarTbConceptos(Long idConcepto) {
        Session s = null;
        TbConceptos tbConceptos = null;
        try {
            s = Sesion.getSesionComercial();
            tbConceptos = administrarTablasDAOLocal.buscarTbConceptos(s, idConcepto);
        } catch (RuntimeException r) {
            verlog.warn(r.getMessage(), r);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbConceptos;
    }

    @Override
    public void actualizarTbConceptos(TbConceptos tbConceptos) throws RuntimeException {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.actualizarTbConceptos(s, tbConceptos);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void registrarTbConceptos(TbConceptos tbConceptos) throws RuntimeException {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.registrarTbConceptos(s, tbConceptos);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void habilitarTbConcepto(Long idConcepto, boolean habilitar) throws RuntimeException {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbConceptos tbConceptos = administrarTablasDAOLocal.buscarTbConceptos(s, idConcepto);
            tbConceptos.setFlagHabilitado(habilitar);
            administrarTablasDAOLocal.actualizarTbConceptos(s, tbConceptos);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void guardarActualizarTbConcepto(TbConceptos tbConcepto, boolean esNuevo) throws RuntimeException {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            if (esNuevo) {
                tbConcepto.setFlagHabilitado(true);
                administrarTablasDAOLocal.registrarTbConceptos(s, tbConcepto);
                administrarSolicitudesDAOLocal.registrarServicio(s, getTbServicioDeConcepto(tbConcepto));
            } else {
                TbConceptos tbc = administrarTablasDAOLocal.buscarTbConceptos(s, tbConcepto.getIdConcepto());
                if (tbc == null) {
                    throw new ExceptionComercial("NO EXISTE CONCEPTO");
                }
                tbc.setDescripcion(tbConcepto.getDescripcion());
                tbc.setImponible(tbConcepto.getImponible());
                tbc.setFlagHabilitado(true);
                tbc.setLiquidable(tbConcepto.getLiquidable());
                tbc.setMontoDependeFacturacion(tbConcepto.getMontoDependeFacturacion());
                tbc.setMonto(tbConcepto.getMonto());
                administrarTablasDAOLocal.actualizarTbConceptos(s, tbc);
            }
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private TbServicio getTbServicioDeConcepto(TbConceptos tbConcepto) {
        TbServicio tbServicio = new TbServicio();
        tbServicio.setDescripcion(tbConcepto.getDescripcion() + " - FACTURACIÓN COLATERALES");
        tbServicio.setFlagPago(true);
        tbServicio.setPrecio(BigDecimal.ZERO);
        tbServicio.setIdAreaReponsableT(Parametro.IdArea_FACTURACION.getVal());
        tbServicio.setTiempoAtencion(0);
        tbServicio.setIdTipoClienteT(Parametro.idTipoClienteT_CLIENTE.getVal());
        tbServicio.setFlagEspecificarCantidad(false);
        tbServicio.setFlagSolicitud(false);
        tbServicio.setFlagSolicitudSimple(false);
        tbServicio.setGeneraFactibilidad(false);
        tbServicio.setGeneraPpto(true);
        tbServicio.setFlagInscripcion(true);
        tbServicio.setDiametroConexion(BigDecimal.ZERO);
        tbServicio.setDiametroConexionRed(BigDecimal.ZERO);
        tbServicio.setIdTipoServicioT(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal());
        tbServicio.setIdClaseActividadT(Parametro.IdClaseActividadServ_FACTURACION_COLATERAL.getInt());
        tbServicio.setTbConceptos(tbConcepto);
        return tbServicio;
    }

    @Override
    public TbPeriodoEstadoDistrito buscarPeriodoEstado(int id_provincia, int id_distrito, int id_ciclo, int anio, int mes) throws Exception {
        Session s = null;
        TbPeriodoEstadoDistrito estadoDistrito;
        try {
            s = Sesion.getSesionConsultasComercial();
            estadoDistrito = administrarTablasDAOLocal.buscarPeriodoEstado(s, id_provincia, id_distrito, id_ciclo, anio, mes);

        } finally {
            Sesion.cerrarSession(s);
        }
        return estadoDistrito;
    }

    @Override
    public List<AmbitoTarifarioCategoriaVolumenesAsignados_TO> buscarAmbitoTarifarioCategoriaVolumenesAsignadosPorProvinciaDistritoCategoria(int id_provincia, int id_distrito, int id_corr_categoria) throws RuntimeException {
        List<AmbitoTarifarioCategoriaVolumenesAsignados_TO> listaAmbitoTarifarioCategoriaVolumenesAsignados = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            listaAmbitoTarifarioCategoriaVolumenesAsignados = administrarTablasDAOLocal.buscarAmbitoTarifarioCategoriaVolumenesAsignadosPorProvinciaDistritoCategoria(s, id_provincia, id_distrito, id_corr_categoria);
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaAmbitoTarifarioCategoriaVolumenesAsignados;
    }

    @Override
    public void registrarCategoria(TbCategoria tbCategoria) throws RuntimeException {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.registrarCategoria(s, tbCategoria);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void actualizarCategoria(TbCategoria tbCategoria) throws RuntimeException {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.actualizarCategoria(s, tbCategoria);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void registrarAmbitoTarifario(TbAmbitoTarifario tbAmbitoTarifario) throws RuntimeException {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbAmbitoTarifario.setHabilitado(true);
            administrarTablasDAOLocal.registrarAmbitoTarifario(s, tbAmbitoTarifario);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void actualizarAmbitoTarifario(TbAmbitoTarifario tbAmbitoTarifario) throws RuntimeException {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbAmbitoTarifario tbAmbitoTarifarioUp = administrarTablasDAOLocal.buscarAmbitoTarifario(s, tbAmbitoTarifario.getIdAmbitoTarifario());
            if (tbAmbitoTarifarioUp == null) {
                throw new ExceptionAdministrarTablas("&Aacute;MBITO TARIFARIO NO ENCONTRADO");
            }
            if (!tbAmbitoTarifarioUp.getHabilitado()) {
                throw new ExceptionAdministrarTablas("&Aacute;MBITO TARIFARIO SE ENCUENTRA DESHABILITADO");
            }

            tbAmbitoTarifarioUp.setCargoFijo(tbAmbitoTarifario.getCargoFijo());
            tbAmbitoTarifarioUp.setDescripcion(tbAmbitoTarifario.getDescripcion());
            administrarTablasDAOLocal.actualizarAmbitoTarifario(s, tbAmbitoTarifarioUp);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TbAmbitoTarifarioCategoria buscarAmbitoTarifarioCategoria(long idAmbitoTarifarioCategoria) {
        Session s = null;
        TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria = null;
        try {
            s = Sesion.getSesionComercial();
            tbAmbitoTarifarioCategoria = administrarTablasDAOLocal.buscarAmbitoTarifarioCategoria(s, idAmbitoTarifarioCategoria);
            if (tbAmbitoTarifarioCategoria != null) {
                Collection<TbAmbitoTarifarioCategoriaVolumenesAsignados> tbAmbitoTarifarioCategoriaVolumenesAsignadosCollection = tbAmbitoTarifarioCategoria.getTbAmbitoTarifarioCategoriaVolumenesAsignadosCollection();
                for (TbAmbitoTarifarioCategoriaVolumenesAsignados tbAmbitoTarifarioCategoriaVolumenesAsignados : tbAmbitoTarifarioCategoriaVolumenesAsignadosCollection) {
                }
                Collection<TbAmbitoTarifarioTarifa> tbAmbitoTarifarioTarifaCollection = tbAmbitoTarifarioCategoria.getTbAmbitoTarifarioTarifaCollection();
                for (TbAmbitoTarifarioTarifa tbAmbitoTarifarioTarifa : tbAmbitoTarifarioTarifaCollection) {
                }
                TbAmbitoTarifarioCategoriaVolumenMinimo tbAmbitoTarifarioCategoriaVolumenMinimo = tbAmbitoTarifarioCategoria.getTbAmbitoTarifarioCategoriaVolumenMinimo();
                TbAmbitoTarifario tbAmbitoTarifario = tbAmbitoTarifarioCategoria.getTbAmbitoTarifario();
                TbCategoria tbCategoria = tbAmbitoTarifarioCategoria.getTbCategoria();
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbAmbitoTarifarioCategoria;
    }

    @Override
    public List<TO_AmbitoTarifarioTarifa> buscarAmbitoTarifarioTarifas(long idAmbitoTarifarioCategoria) throws RuntimeException {
        Session s = null;
        List<TO_AmbitoTarifarioTarifa> lista = null;
        TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria = null;
        try {
            s = Sesion.getSesionComercial();
            tbAmbitoTarifarioCategoria = administrarTablasDAOLocal.buscarAmbitoTarifarioCategoria(s, idAmbitoTarifarioCategoria);
            if (tbAmbitoTarifarioCategoria == null) {
                throw new ExceptionAdministrarTablas("NO EXISTE AMBITO TARIFARIO");
            }
            lista = new ArrayList<TO_AmbitoTarifarioTarifa>(1);
            Collection<TbAmbitoTarifarioTarifa> tbAmbitoTarifarioTarifaCollection = tbAmbitoTarifarioCategoria.getTbAmbitoTarifarioTarifaCollection();
            for (TbAmbitoTarifarioTarifa tbAmbitoTarifarioTarifa : tbAmbitoTarifarioTarifaCollection) {
                TO_AmbitoTarifarioTarifa to_AmbitoTarifarioTarifa = new TO_AmbitoTarifarioTarifa();
                to_AmbitoTarifarioTarifa.setIdAmbitoTarifarioTarifa(tbAmbitoTarifarioTarifa.getIdCorrAmbitoTarifarioTarifa());
                to_AmbitoTarifarioTarifa.setIdTipoServicio(tbAmbitoTarifarioTarifa.getIdTipoServicioT());
                to_AmbitoTarifarioTarifa.setRangoMax(tbAmbitoTarifarioTarifa.getRangoMax());
                to_AmbitoTarifarioTarifa.setRangoMin(tbAmbitoTarifarioTarifa.getRangoMin());
                to_AmbitoTarifarioTarifa.setTarifa(tbAmbitoTarifarioTarifa.getTarifa().doubleValue());
                Parametro tipoServicio = Funciones.getTipoServicio(tbAmbitoTarifarioTarifa.getIdTipoServicioT());
                to_AmbitoTarifarioTarifa.setDescTipoServicio(tipoServicio.getDescripcion());
                lista.add(to_AmbitoTarifarioTarifa);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> buscarAmbitoTarifarioCategoriaVolumenesAsignados(long idAmbitoTarifarioCategoria) throws RuntimeException {
        Session s = null;
        List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> lista = null;
        TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria = null;
        try {
            s = Sesion.getSesionComercial();
            tbAmbitoTarifarioCategoria = administrarTablasDAOLocal.buscarAmbitoTarifarioCategoria(s, idAmbitoTarifarioCategoria);
            if (tbAmbitoTarifarioCategoria == null) {
                throw new ExceptionAdministrarTablas("NO EXISTE AMBITO TARIFARIO");
            }
            lista = new ArrayList<TO_AmbitoTarifarioCategoriaVolumenesAsignados>(1);
            Collection<TbAmbitoTarifarioCategoriaVolumenesAsignados> tbAmbitoTarifarioCategoriaVolumenesAsignadosCollection = tbAmbitoTarifarioCategoria.getTbAmbitoTarifarioCategoriaVolumenesAsignadosCollection();
            for (TbAmbitoTarifarioCategoriaVolumenesAsignados volumenesAsignados : tbAmbitoTarifarioCategoriaVolumenesAsignadosCollection) {
                if (!volumenesAsignados.isHabilitado()) {
                    continue;
                }
                TO_AmbitoTarifarioCategoriaVolumenesAsignados volasig = new TO_AmbitoTarifarioCategoriaVolumenesAsignados();
                volasig.setIdCorrCategoriaVolumenAsignado(volumenesAsignados.getIdCorrCategoriaVolumenAsignado());
                volasig.setIdAmbitoTarifarioCategoria(volumenesAsignados.getTbAmbitoTarifarioCategoria().getIdAmbitoTarifarioCategoria());
                volasig.setVolumenAsignado(volumenesAsignados.getVolumenAsignado());
                volasig.setPmo(volumenesAsignados.isPmo());
                lista.add(volasig);
            }

        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbBanco> buscarTodosTbBanco() {
        Session s = null;
        List<TbBanco> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarTablasDAOLocal.buscarTodosTbBanco(s);
//            if(lista!= null){
//                OrdenaListas.ordenarTbConceptos(lista, true);
//            }
            //verlog.debug("===============buscarTodosTbBanco===>"+lista.toString());
        } catch (RuntimeException r) {
            verlog.warn(r.getMessage(), r);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbBancoEmpresa> buscarTodosTbBancoEmpresa() {
        Session s = null;
        List<TbBancoEmpresa> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarTablasDAOLocal.buscarTodosTbBancoEmpresa(s);
            //verlog.debug("===============buscarTodosTbBanco===>"+lista.toString());
        } catch (RuntimeException r) {
            verlog.warn(r.getMessage(), r);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbAsientosInterface> buscarConceptosAsientos(long idConcepto) throws Exception {
        Session s = null;
        List<TbAsientosInterface> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarTablasDAOLocal.buscarConceptosAsientos(s, idConcepto);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public void guardarConceptosAsientos(List<TbAsientosInterface> listaTbAsientosInterface) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.guardarConceptosAsientos(s, listaTbAsientosInterface);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void eliminarCargo(Long idCargo, String observacion) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.eliminarCargo(s, idCargo, observacion);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TbCargosSuministro buscarTbCargo(Long idCargo) throws Exception {
        TbCargosSuministro cargo;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            cargo = administrarTablasDAOLocal.buscarTbCargo(s, idCargo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return cargo;
    }

    @Override
    public TO_SuministroCargos buscarSuministroCargos(Long numInscripcion) throws Exception {
        Session s = null;
        TO_SuministroCargos suministroCargo = new TO_SuministroCargos();
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministroL(s, numInscripcion);
            if (tbSuministro != null) {
                suministroCargo.setSuministro(helper.Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro));
                List<TbCargosSuministro> listaTbCargos = administrarTablasDAOLocal.buscarTbCargosSuministro(s, numInscripcion);
                if (listaTbCargos != null && !listaTbCargos.isEmpty()) {
                    suministroCargo.setCargos(helper.Utiles_Convert_Entidad_TO.convierteCargosATO(listaTbCargos));
                    System.out.println("suministro" + tbSuministro.getNombreTitularSuministro());
                } else {
                    throw new ExceptionComercial("SUMINISTRO NO TIENE CARGOS PENDIENTES POR FACTURAR");
                }
            } else {
                throw new ExceptionComercial("NO EXISTE SUMINISTRO");
            }
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return suministroCargo;
    }

    @Override
    public TO_SuministroCargos buscarSuministroCargosProximaFacturacion(Long numInscripcion) throws Exception {
        Session s = null;
        TO_SuministroCargos suministroCargo = new TO_SuministroCargos();
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministroL(s, numInscripcion);
            if (tbSuministro != null) {
                suministroCargo.setSuministro(helper.Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro));
                List<TbCargosSuministro> listaTbCargos = administrarTablasDAOLocal.buscarTbCargosSuministro(s, numInscripcion);
                if (listaTbCargos != null && !listaTbCargos.isEmpty()) {
                    suministroCargo.setCargos(helper.Utiles_Convert_Entidad_TO.convierteCargosATO(listaTbCargos));

                }
            } else {
                throw new ExceptionComercial("NO EXISTE SUMINISTRO");
            }
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return suministroCargo;
    }

    @Override
    public List<TO_Cargo> buscarCargosSuministro(Long numInscripcion) throws Exception {
        Session s = null;
        List<TO_Cargo> listaCargos = null;
        try {
            s = Sesion.getSesionComercial();
            List<TbCargosSuministro> listaTbCargos = administrarTablasDAOLocal.buscarTbCargosSuministro(s, numInscripcion);
            listaCargos = helper.Utiles_Convert_Entidad_TO.convierteCargosATO(listaTbCargos);
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaCargos;
    }

    @Override
    public List<TO_AmbitoTarifarioTarifa> buscarAmbitoTarifarioTarifaPorLocalidadCategoria(int idProvincia, int idDistrito, int idCategoria) throws RuntimeException {
        Session s = null;
        List<TO_AmbitoTarifarioTarifa> lista = null;
        TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria = null;
        TbDistritoAmbitoTarifario tbDistritoAmbitoTarifario = null;
        try {
            s = Sesion.getSesionComercial();
            tbDistritoAmbitoTarifario = (TbDistritoAmbitoTarifario) s.getNamedQuery("TbDistritoAmbitoTarifario.findByIdProvinciaIdDistrito").setInteger("idProvincia", idProvincia).setInteger("idDistrito", idDistrito).uniqueResult();
            if (tbDistritoAmbitoTarifario == null) {
                throw new ExceptionComercial("LA PROVINCIA- DISTRITO Y CATEGORÍA SELECCIONADA NO TIENE ASIGNADO UN ÁMBITO TARIFARIO");
            }
            TbAmbitoTarifario tbAmbitoTarifario = tbDistritoAmbitoTarifario.getIdAmbitoTarifario();
            if (!tbAmbitoTarifario.getHabilitado()) {
                throw new ExceptionComercial("ÁMBITO TARIFARIO NO ESTÁ HABILITADO");
            }
            tbAmbitoTarifarioCategoria = (TbAmbitoTarifarioCategoria) s.createQuery("from TbAmbitoTarifarioCategoria t WHERE t.tbAmbitoTarifario.idAmbitoTarifario=? and t.tbCategoria.idCorrCategoria=?").setLong(0, tbAmbitoTarifario.getIdAmbitoTarifario()).setLong(1, idCategoria).uniqueResult();
            if (tbAmbitoTarifarioCategoria == null) {
                throw new ExceptionComercial("NO EXISTE ÁMBITO TARIFARIO CATEGORÍA");
            }
            if (!tbAmbitoTarifarioCategoria.isHabilitado()) {
                throw new ExceptionComercial("ÁMBITO TARIFARIO CATEGORÍA NO ESTÁ HABILITADO");
            }

            Collection<TbAmbitoTarifarioTarifa> tbAmbitoTarifarioTarifaCollection = tbAmbitoTarifarioCategoria.getTbAmbitoTarifarioTarifaCollection();
            if (tbAmbitoTarifarioTarifaCollection == null || tbAmbitoTarifarioTarifaCollection.isEmpty()) {
                throw new ExceptionComercial("ÁMBITO TARIFARIO CATEGORÍA NO TIENE TARIFAS");
            }
            lista = new ArrayList<TO_AmbitoTarifarioTarifa>(1);
            for (TbAmbitoTarifarioTarifa tbAmbitoTarifarioTarifa : tbAmbitoTarifarioTarifaCollection) {
                TO_AmbitoTarifarioTarifa to_AmbitoTarifarioTarifa = new TO_AmbitoTarifarioTarifa();
                to_AmbitoTarifarioTarifa.setIdAmbitoTarifarioTarifa(tbAmbitoTarifarioTarifa.getIdCorrAmbitoTarifarioTarifa());
                to_AmbitoTarifarioTarifa.setIdTipoServicio(tbAmbitoTarifarioTarifa.getIdTipoServicioT());
                to_AmbitoTarifarioTarifa.setRangoMax(tbAmbitoTarifarioTarifa.getRangoMax());
                to_AmbitoTarifarioTarifa.setRangoMin(tbAmbitoTarifarioTarifa.getRangoMin());
                to_AmbitoTarifarioTarifa.setTarifa(tbAmbitoTarifarioTarifa.getTarifa().doubleValue());
                Parametro tipoServicio = Funciones.getTipoServicio(tbAmbitoTarifarioTarifa.getIdTipoServicioT());
                to_AmbitoTarifarioTarifa.setDescTipoServicio(tipoServicio.getDescripcion());
                lista.add(to_AmbitoTarifarioTarifa);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public ImporteGeneradosConsumoCategoria calcularImporteConsumoByProvinciaDistritoCategoria(int consumo, int idProvincia, int idDistrito, int idCategoria) throws Exception {
        return administrarTablasDAOLocal.calcularImporteConsumoByProvinciaDistritoCategoria(consumo, idProvincia, idDistrito, idCategoria);
    }

    @Override
    public List<ImporteGeneradosSuministro> calcularImporteConsumoSuministro(int consumo, long num_inscripcion) throws Exception {
        return administrarTablasDAOLocal.calcularImporteConsumoSuministro(consumo, num_inscripcion);
    }

    @Override
    public List<TO_Periodo> obtenerListaPeriodosTO() {
        Session s = null;
        List<TO_Periodo> lista = null;
        List<TbPeriodo> listaPeriodos = null;
        try {
            s = Sesion.getSesionComercial();
            listaPeriodos = s.createQuery("FROM TbPeriodo as t order by t.tbPeriodoPK.idPeriodoAnio desc,t.tbPeriodoPK.idPeriodoMes desc limit 120").list();
            lista = Utiles_Convert_Entidad_TO.convierteListaPeriodosATO(listaPeriodos);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbPeriodo obtenerPeriodo(int anio, int mes) throws Exception {
        Session s = null;
        TbPeriodo tbPeriodo = null;
        try {
            s = Sesion.getSesionComercial();
            tbPeriodo = this.administrarTablasDAOLocal.obtenerPeriodo(s, anio, mes);
            if (tbPeriodo == null) {
                throw new ExceptionComercial("PERIODO NO ENCONTRADO");
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbPeriodo;
    }

    @Override
    public List<TbBancoEmpresaCuentaCorriente> buscarTodosTbBancoEmpresaCuentaCorriente() {
        Session s = null;
        List<TbBancoEmpresaCuentaCorriente> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarTablasDAOLocal.buscarTodosTbBancoEmpresaCuentaCorriente(s);
        } catch (RuntimeException r) {
            verlog.warn(r.getMessage(), r);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TO_Respuesta obtenerListaServicios() {
        TO_Respuesta respuesta = new TO_Respuesta();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            /*Map condiciones = new HashMap();
             condiciones.put("idProvincia", idProvincia);
             condiciones.put("idDistrito", idDistrito);
             condiciones.put("idCategoriaPuntoT", String.valueOf(categoriaPunto));*/
            List<TbServicio> listaBD = s.createCriteria(TbServicio.class).add(Restrictions.in("idClaseActividadT", new Integer[]{2, 4})).addOrder(Order.asc("descripcion")).list();
            JSONArray array = new JSONArray();

            for (TbServicio o : listaBD) {
                TbConceptos tbConceptos = o.getTbConceptos();
                if(tbConceptos.isFlagHabilitado()){//SOLO SERVICIOS QUE SU CONCEPTO ESTÉ HABILITADO
                    JSONObject jsono = new JSONObject();
                    jsono.put("id", o.getNumServicio());
                    jsono.put("punto", o.getNumServicio());
                    jsono.put("descripcion", o.getDescripcion());
                    array.add(jsono);
                }
            }
            respuesta.setData(array.toString());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("Listado de Servicios");

        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarListaServicios.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("ERROR" + e.toString());
            verlog.warn("buscarListaServicios.htm --------- " + e.getMessage(), e);
        } finally {
            Sesion.cerrarSession(s);
        }
        return respuesta;
    }

    @Override
    public TO_Cargo buscarCargoByServicio(Integer numServicio) {
        TO_Cargo cargo = new TO_Cargo();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbConceptos concepto = (TbConceptos) s.createSQLQuery("SELECT c.* from tb_conceptos c INNER JOIN tb_servicio s ON s.id_concepto=c.id_concepto WHERE s.num_servicio=? ;")
                    .addEntity(TbConceptos.class)
                    .setInteger(0, numServicio).uniqueResult();
            if (concepto != null) {
                cargo.setIdConcepto(concepto.getIdConcepto());
                cargo.setConcepto(concepto.getDescripcion());
                cargo.setMonto(concepto.getMonto());
            }

        } catch (Exception e) {
            verlog.warn("buscarCargoByServicio --------- " + e.getMessage(), e);
        } finally {
            Sesion.cerrarSession(s);
        }
        return cargo;
    }

    @Override
    public Boolean guardarSuministroCargos(Long suministro, String cargos) {

        TbSuministro tbSuministro = null;
        TbCargosSuministro tbCargosSuministro = null;
        TbReciboFacturacion tbReciboFacturacion = null;
        Session s = null;
        Transaction tx = null;
        Boolean guardado = false;
        Fecha fechaEnSISGECO = new Fecha();
        int anio = fechaEnSISGECO.getAnio();
        int mes = fechaEnSISGECO.getMes() + 1;
        int dia = fechaEnSISGECO.getDiaMes();
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            Date now = Calendar.getInstance().getTime();
//            tbSuministro = new TbSuministro(suministro);
            tbSuministro = (TbSuministro)s.getNamedQuery("TbSuministro.findByNumInscripcion")
                    .setLong("numInscripcion",suministro)
                    .uniqueResult();
            JSONArray jsona = JSONArray.fromObject(cargos);
            tbReciboFacturacion = (TbReciboFacturacion)s.getNamedQuery("TbReciboFacturacion.getUltimoReciboIdProvinciaDistritoCiclo")
                    .setInteger("idProvincia", tbSuministro.getIdProvincia())
                    .setInteger("idDistrito", tbSuministro.getIdDistrito())
                    .setInteger("idCiclo", tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo())
                    .setMaxResults(1)
                    .uniqueResult();
            if(tbReciboFacturacion != null){
                if(tbReciboFacturacion.getMesFacturacion() == 12){
                    anio = tbReciboFacturacion.getAnioFacturacion() + 1;
                    mes = 1;
                }else{
                    anio = tbReciboFacturacion.getAnioFacturacion();
                    mes = tbReciboFacturacion.getMesFacturacion() + 1;
                }
            }else{
                if (dia > 0 && mes == 12) {//estamos fin de año
                    anio = anio + 1;
                    mes = 1;
                } else {
                    mes = mes + 1;
                }
            }
            for (int i = 0; i < jsona.size(); i++) {
                JSONObject jSONObject = jsona.getJSONObject(i);
                Integer numServicio = jSONObject.getInt("numServicio");
                Long idConcepto = jSONObject.getLong("idConcepto");
                TbConceptos tbConcepto = new TbConceptos(idConcepto);
                Double monto = jSONObject.getDouble("monto");
                String observacion = jSONObject.getString("observacion");
                tbCargosSuministro = new TbCargosSuministro();
                tbCargosSuministro.setFechaRegistro(now);

                //PRÓXIMA FACTURACIÓN
                tbCargosSuministro.setIdPeriodoMes(mes);
                tbCargosSuministro.setIdPeriodoAnio(anio);
                
                //System.out.println("Proximo periodo para facturar = " + tbCargosSuministro.getIdPeriodoMes() + "/" + tbCargosSuministro.getIdPeriodoAnio());
                tbCargosSuministro.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                tbCargosSuministro.setMonto(new BigDecimal(monto));
                tbCargosSuministro.setTbConceptos(tbConcepto);
                tbCargosSuministro.setNumServicio(numServicio);
                tbCargosSuministro.setTbSuministro(tbSuministro);
                tbCargosSuministro.setIdEstadoCargoT(Parametro.IdEstadoCargoSuministro_POR_FACTURAR.getVal());
                tbCargosSuministro.setObservacion(observacion);
                s.save(tbCargosSuministro);
                if (tbCargosSuministro.getIdCorrCargosSuministro() == null) {
                    guardado = false;
                    break;
                } else {
                    guardado = true;
                    TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
                    comportamientoComercial.setDescripcion("SE AGREGÓ CARGO POR SERVICIO " + numServicio + " CONCEPTO " + tbConcepto.getIdConcepto() + " CON MONTO " + monto + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
                    comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
                    comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_AGREGAR_CARGO_PROXIMA_FACTURACION.getVal());
                    comportamientoComercial.setNumAnexo(numServicio.toString());
                    comportamientoComercial.setTbSuministro(tbSuministro);
                    comportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                    comportamientoComercial.setValorNuevo(tbConcepto.getIdConcepto().toString());
                    s.save(comportamientoComercial);
                    System.out.println("se registró comportamiento comercial de cargo a suministro");
                }
            }
            s.flush();
            tx.commit();

        } catch (Exception re) {
            if (tx != null) {
                tx.rollback();
            }
            verlog.warn("guardarSuministroCargos --------- " + re.getMessage(), re);
        } finally {
            Sesion.cerrarSession(s);
        }
        return guardado;
    }
   
    @Override
    public TbCheque buscarTbCheque(Long idCorrCheque) {
        TbCheque tbCheque = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbCheque = (TbCheque) s.createCriteria(TbCheque.class).add(Restrictions.eq("idCorrCheque", idCorrCheque))
                    .uniqueResult();
        } catch (Exception re) {
            verlog.warn("buscarTbCheque --------- " + re.getMessage(), re);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbCheque;
    }
    
    @Override
    public TbCheque actualizarTbCheque(TbCheque tbCheque) {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.update(tbCheque);
            s.flush();
        } catch (Exception re) {
            verlog.warn("actualizarTbCheque --------- " + re.getMessage(), re);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbCheque;
    }

    @Override
    public TbCheque anularChequeTransferencia(Long idCorrCheque) {
        Session s = null;
        TbCheque tbCheque = null;
        try {
            s = Sesion.getSesionComercial();
            tbCheque = (TbCheque) s.createCriteria(TbCheque.class).add(Restrictions.eq("idCorrCheque", idCorrCheque))
                    .uniqueResult();
            tbCheque.setIdEstadoChequeT(((Integer) Parametro.IdEstadoCheque_ANULADO.getInt()).shortValue());
            tbCheque.setFechaAnulacion(new Fecha().getDate());
            tbCheque.setIdUsuarioAnulacion(servicioUsuario.getDniUsuario());
            s.update(tbCheque);
            s.flush();
        } catch (Exception re) {
            verlog.warn("anularChequeTransferencia --------- " + re.getMessage(), re);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbCheque;
    }

    @Override
    public String enviarPeticionQR(Integer mes, Integer anio, String fechaEmision, Integer cantidad) throws Exception {
        Session s = null;
        String idProceso = null;
        try {
            s = Sesion.getSesionComercial();
            idProceso = this.administrarTablasDAOLocal.enviarPeticionQR(s, mes, anio, fechaEmision, cantidad);
            
        } finally {
            Sesion.cerrarSession(s);
        }
        return idProceso;
    }
    
    @Override
    public String procesarRespuestaQR(String idProceso) throws Exception {
        Session s = null;
        String respuesta = null;
        try {
            s = Sesion.getSesionComercial();
            respuesta = this.administrarTablasDAOLocal.procesarRespuestaQR(s, idProceso);
            
        } finally {
            Sesion.cerrarSession(s);
        }
        return respuesta;
    }
    
    @Override
    public Boolean actualizarAfiliacionesPagoProgramado() throws Exception {
        Session s = null;
        Boolean resp = false;
        try {
            s = Sesion.getSesionComercial();
            resp = this.administrarTablasDAOLocal.actualizarAfiliacionesPagoProgramado(s);
            
        } finally {
            Sesion.cerrarSession(s);
        }
        return resp;
    }
    
    @Override
    public Boolean creacionCargosPagoProgramado() throws Exception {
        Session s = null;
        Boolean resp = false;
        try {
            s = Sesion.getSesionComercial();
            resp = this.administrarTablasDAOLocal.creacionCargosPagoProgramado(s);
            
        } finally {
            Sesion.cerrarSession(s);
        }
        return resp;
    }
    
    @Override
    public ResponseAfiliaciacionVisanet afiliarConTokenPagoProgramado() throws Exception {
        Session s = null;
        ResponseAfiliaciacionVisanet resp = null;
        try {
            s = Sesion.getSesionComercial();
            resp = this.administrarTablasDAOLocal.afiliarConTokenPagoProgramado(s);

        } finally {
            Sesion.cerrarSession(s);
        }
        return resp;
    }
    
    @Override
    public String obtenerLibreriaJSVisa() throws Exception {
        Session s = null;
        String resp = "";
        try {
            s = Sesion.getSesionComercial();
            resp = this.administrarTablasDAOLocal.obtenerLibreriaJSVisa(s);

        } finally {
            Sesion.cerrarSession(s);
        }
        return resp;
    }
    
    @Override
    public TbPeriodoEstadoDistritoSimuladorFacturacion buscarPeriodoEstadoDistritoSimuladorFacturacion(int anio, int mes, int id_provincia, int id_distrito) throws Exception {
        Session s = null;
        TbPeriodoEstadoDistritoSimuladorFacturacion estadoDistrito;
        try {
            s = Sesion.getSesionConsultasComercial();
            TbPeriodoEstadoDistritoSimuladorFacturacionPK tbPeriodoEstadoDistritoSimuladorFacturacionPK = new TbPeriodoEstadoDistritoSimuladorFacturacionPK(anio, mes, id_provincia, id_distrito);
            estadoDistrito = (TbPeriodoEstadoDistritoSimuladorFacturacion) s.get(TbPeriodoEstadoDistritoSimuladorFacturacion.class, tbPeriodoEstadoDistritoSimuladorFacturacionPK);
        } finally {
            Sesion.cerrarSession(s);
        }
        return estadoDistrito;
    }
    
    @Override
    public String registrarSolicitudAfiliacionReciboDigital(DatosSuministroReciboDigital datosSuministroReciboDigital) throws Exception {
        Session s = null;
        String tokenParaAfiliacion = null;
        try{
            if(datosSuministroReciboDigital == null){
                throw new ExceptionComercial("NO HAY DATOS QUE PROCESAR");
            }
            s = Sesion.getSesionConsultasComercial();
            TbSuministro tbSuministro = (TbSuministro)s.getNamedQuery("TbSuministro.findByNumInscripcion")
                    .setLong("numInscripcion", datosSuministroReciboDigital.getNumInscripcion())
                    .uniqueResult();
            if(tbSuministro == null){
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }
            if(!tbSuministro.getHabilitado()){
                throw new ExceptionComercial("SUMINISTRO SE ENCUENTRA EN ESTADO ANULADO");
            }
            if(!tbSuministro.getFlagFacturacion()){
                throw new ExceptionComercial("SUMINISTRO SE ENCUENTRA CON LA FACTURACIÓN CORTADA");
            }
            this.validarTitularSuministroParaAfiliacion(s, datosSuministroReciboDigital);
            TbSuministrosReciboDigital clienteAfiliadoReciboDigital = (TbSuministrosReciboDigital)s.getNamedQuery("TbSuministrosReciboDigital.findBySuministroAfiliado")
                    .setLong("numInscripcion", datosSuministroReciboDigital.getNumInscripcion())
                    .setString("idEstadoAfiliacion", Parametro.IdTipoEstadoAfiliacion_AFILIADO.getVal())
                    .setMaxResults(1)
                    .uniqueResult();
            if(clienteAfiliadoReciboDigital != null){
                throw new ExceptionComercial("YA HAY UN CLIENTE AFILIADO AL RECIBO DIGITAL DEL SUMINISTRO N° "+datosSuministroReciboDigital.getNumInscripcion());
            }
            TbSuministrosReciboDigital tbSuministrosReciboDigital = this.conviertePojoATbSuministrosReciboDigital(datosSuministroReciboDigital);
            if(tbSuministrosReciboDigital != null){
                tokenParaAfiliacion = sisgeco.seguridad.helper.Funciones.generaTokenAleatorio();
                Date fechaRegistro = Calendar.getInstance().getTime();
                tbSuministrosReciboDigital.setTokenParaAfiliacion(tokenParaAfiliacion);
                tbSuministrosReciboDigital.setTbSuministro(tbSuministro);
                tbSuministrosReciboDigital.setIdEstadoAfiliacion(Parametro.IdTipoEstadoAfiliacion_PENDIENTE.getVal());
                tbSuministrosReciboDigital.setFechaRegistro(fechaRegistro);
                tbSuministrosReciboDigital.setHoraRegistro(fechaRegistro);
                tbSuministrosReciboDigital.setDniUsuarioAfiliacion(this.servicioUsuario.getDniUsuarioPlataforma());
                s.save(tbSuministrosReciboDigital);
                s.flush();
                
            }
        }finally{
            Sesion.cerrarSession(s);
        }
        return tokenParaAfiliacion;
    }
    
    private TbSuministrosReciboDigital conviertePojoATbSuministrosReciboDigital(DatosSuministroReciboDigital datosSuministroReciboDigital){
        TbSuministrosReciboDigital tbSuministrosReciboDigital =null;
        if(datosSuministroReciboDigital != null){
            tbSuministrosReciboDigital = new TbSuministrosReciboDigital();
            tbSuministrosReciboDigital.setEsPersonaJuridica(datosSuministroReciboDigital.getEsPersonaJuridica());
            tbSuministrosReciboDigital.setIdTipoSolicitante(datosSuministroReciboDigital.getIdTipoSolicitante());
            tbSuministrosReciboDigital.setDescripcionOtroTipoSolicitante(datosSuministroReciboDigital.getDescripcionOtroTipoSolicitante());
            tbSuministrosReciboDigital.setIdTipoDocumentoT(datosSuministroReciboDigital.getIdTipoDocumentoT());
            tbSuministrosReciboDigital.setNumeroDocumento(datosSuministroReciboDigital.getNumeroDocumento());
            tbSuministrosReciboDigital.setApellidoPaterno(datosSuministroReciboDigital.getApellidoPaterno());
            tbSuministrosReciboDigital.setApellidoMaterno(datosSuministroReciboDigital.getApellidoMaterno());
            tbSuministrosReciboDigital.setNombres(datosSuministroReciboDigital.getNombres());
            tbSuministrosReciboDigital.setTelefonoFijo(datosSuministroReciboDigital.getTelefonoFijo());
            tbSuministrosReciboDigital.setTelefonoCelular(datosSuministroReciboDigital.getTelefonoCelular());
            tbSuministrosReciboDigital.setCorreoElectronico(datosSuministroReciboDigital.getCorreoElectronico());
        }
        return tbSuministrosReciboDigital;
    }
    
    @Override
    public void afiliarClienteAReciboDigital(String tokenParaAfiliacion) throws Exception {
        Session s = null;
        try{
            s = Sesion.getSesionConsultasComercial();
            TbSuministrosReciboDigital tbSuministrosReciboDigital = (TbSuministrosReciboDigital)s.getNamedQuery("TbSuministrosReciboDigital.findByTokenParaAfiliacion")
                    .setString("tokenParaAfiliacion", tokenParaAfiliacion)
                    .uniqueResult();
            if(tbSuministrosReciboDigital == null){
                throw new ExceptionComercial("TOKEN DE AFILIACIÓN NO ENCONTRADO");
            }
            Long numSuministro = tbSuministrosReciboDigital.getTbSuministro().getNumInscripcion();
            TbSuministrosReciboDigital clienteAfiliadoReciboDigital = (TbSuministrosReciboDigital)s.getNamedQuery("TbSuministrosReciboDigital.findBySuministroAfiliado")
                    .setLong("numInscripcion", numSuministro)
                    .setString("idEstadoAfiliacion", Parametro.IdTipoEstadoAfiliacion_AFILIADO.getVal())
                    .setMaxResults(1)
                    .uniqueResult();
            if(clienteAfiliadoReciboDigital != null){
                throw new ExceptionComercial("YA HAY UN CLIENTE AFILIADO AL RECIBO DIGITAL DEL SUMINISTRO N° "+numSuministro);
            }
            Parametro parametroEstadoAfilicionActual = Parametro.getTipoEstadoAfiliacion(tbSuministrosReciboDigital.getIdEstadoAfiliacion());
            switch (parametroEstadoAfilicionActual) {
                case IdTipoEstadoAfiliacion_PENDIENTE:                    
                    break;
                default:
                    throw new ExceptionComercial("YA NO PUEDE AFILIARSE. ESTADO ACTUAL DE AFILIACIÓN: "+parametroEstadoAfilicionActual.getDescripcion());
            }
            Date fechaAfiliacion = Calendar.getInstance().getTime();
            tbSuministrosReciboDigital.setIdEstadoAfiliacion(Parametro.IdTipoEstadoAfiliacion_AFILIADO.getVal());
            tbSuministrosReciboDigital.setFechaAfiliacion(fechaAfiliacion);
            tbSuministrosReciboDigital.setHoraAfiliacion(fechaAfiliacion);
            s.update(tbSuministrosReciboDigital);
            s.flush();
            registrarComportamientoComercialReciboDigital(s,tbSuministrosReciboDigital,"AFILIÓ");
        }finally{
            Sesion.cerrarSession(s);
        }
    }
    
    private void validarTitularSuministroParaAfiliacion(Session session, DatosSuministroReciboDigital datosSuministroReciboDigital) throws Exception{
        Parametro parametroTipoSolicitanteFraccionamiento = Parametro.getTipoSolicitanteConvenio(datosSuministroReciboDigital.getIdTipoSolicitante());
        Long numInscripcion = datosSuministroReciboDigital.getNumInscripcion();
        switch (parametroTipoSolicitanteFraccionamiento) {
            case IdTipoSolicitanteConvenio_TITULAR:
                TbSuministroTitular tbSuministroTitular = (TbSuministroTitular)session.getNamedQuery("TbSuministroTitular.findTitularSuministroHabilitadoBySuministro")
                    .setLong("numInscripcion", numInscripcion)
                    .setBoolean("habilitado", Boolean.TRUE)
                    .uniqueResult();
                if(tbSuministroTitular == null){
                    throw new ExceptionComercial("SUMINISTRO NO TIENE TITULAR HABILITADO");
                }
                String idTipoDocumentoSolicitante = datosSuministroReciboDigital.getIdTipoDocumentoT();
                String numDocumentoSolicitante = datosSuministroReciboDigital.getNumeroDocumento();
                String idTipoDocumentoTitularSuministro = tbSuministroTitular.getTbCliente().getTbClientePK().getIdTipoDocumentoT();
                String numeroDocumentoTitularSuministro = tbSuministroTitular.getTbCliente().getTbClientePK().getIdCliente();
                String tipoDocumentoCarnetExtranjeria = Parametro.IdTipoDocumentoT_CARNET_EXTRANJERIA.getVal();
                if(tipoDocumentoCarnetExtranjeria.equals(idTipoDocumentoTitularSuministro) || tipoDocumentoCarnetExtranjeria.equals(idTipoDocumentoSolicitante)){
                    if(idTipoDocumentoSolicitante.compareTo(idTipoDocumentoTitularSuministro)!=0){
                        throw new ExceptionComercial("TIPO DE DOCUMENTO DEL SOLICITANTE ES DIFERENTE AL TIPO DE DOCUMENTO DEL TITULAR DE SUMINISTRO");
                    }
                    
                    if(numDocumentoSolicitante.compareTo(numeroDocumentoTitularSuministro)!=0){
                        throw new ExceptionComercial("NÚMERO DE DOCUMENTO DEL SOLICITANTE ES DIFERENTE AL NÚMERO DE DOCUMENTO DEL TITULAR DE SUMINISTRO");
                    }
                }
                break;
        }
    }
    
    @Override
    public TbSuministrosReciboDigital buscarTbSuministroReciboDigitalParaDesafiliar(Long numInscripcion) throws Exception {
        Session s = null;
        TbSuministrosReciboDigital clienteAfiliadoReciboDigital = null;
        try{
            s = Sesion.getSesionConsultasComercial();
            TbSuministro tbSuministro = (TbSuministro)s.getNamedQuery("TbSuministro.findByNumInscripcion")
                    .setLong("numInscripcion", numInscripcion)
                    .uniqueResult();
            if(tbSuministro == null){
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }
            clienteAfiliadoReciboDigital = (TbSuministrosReciboDigital)s.getNamedQuery("TbSuministrosReciboDigital.findBySuministroAfiliado")
                    .setLong("numInscripcion", numInscripcion)
                    .setString("idEstadoAfiliacion", Parametro.IdTipoEstadoAfiliacion_AFILIADO.getVal())
                    .setMaxResults(1)
                    .uniqueResult();
            if(clienteAfiliadoReciboDigital == null){
                throw new ExceptionComercial("NO HAY CLIENTE AFILIADO AL RECIBO DIGITAL DEL SUMINISTRO N° "+numInscripcion);
            }
            String tokenParaDesafiliacion = sisgeco.seguridad.helper.Funciones.generaTokenAleatorio();
            clienteAfiliadoReciboDigital.setTokenParaDesafiliacion(tokenParaDesafiliacion);
            s.save(clienteAfiliadoReciboDigital);
            s.flush();
        }finally{
            Sesion.cerrarSession(s);
        }
        return clienteAfiliadoReciboDigital;
    }
    
    @Override
    public void desafiliarClienteAReciboDigital(String tokenParaDesafiliacion) throws Exception {
        Session s = null;
        try{
            s = Sesion.getSesionConsultasComercial();
            TbSuministrosReciboDigital tbSuministrosReciboDigital = (TbSuministrosReciboDigital)s.getNamedQuery("TbSuministrosReciboDigital.findByTokenParaDesafiliacion")
                    .setString("tokenParaDesafiliacion", tokenParaDesafiliacion)
                    .uniqueResult();
            if(tbSuministrosReciboDigital == null){
                throw new ExceptionComercial("TOKEN DE DESAFILIACIÓN NO ENCONTRADO");
            }
            Parametro parametroEstadoAfilicionActual = Parametro.getTipoEstadoAfiliacion(tbSuministrosReciboDigital.getIdEstadoAfiliacion());
            switch (parametroEstadoAfilicionActual) {
                case IdTipoEstadoAfiliacion_AFILIADO:                    
                    break;
                default:
                    throw new ExceptionComercial("NO PUEDE DESAFILIARSE. ESTADO ACTUAL DE AFILIACIÓN: "+parametroEstadoAfilicionActual.getDescripcion());
            }
            Date fechaDesafiliacion = Calendar.getInstance().getTime();
            tbSuministrosReciboDigital.setIdEstadoAfiliacion(Parametro.IdTipoEstadoAfiliacion_DESAFILIADO.getVal());
            tbSuministrosReciboDigital.setFechaDesafiliacion(fechaDesafiliacion);
            tbSuministrosReciboDigital.setHoraDesafiliacion(fechaDesafiliacion);
            s.update(tbSuministrosReciboDigital);
            s.flush();
            registrarComportamientoComercialReciboDigital(s,tbSuministrosReciboDigital,"DESAFILIO");
        }finally{
            Sesion.cerrarSession(s);
        }
    }
    
    public void registrarComportamientoComercialReciboDigital(Session s,TbSuministrosReciboDigital tbSuministrosReciboDigital,String valor){
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        String fechaTexto = formatter.format(Calendar.getInstance().getTime());
        String usuarioRegistro = "WEB 99999999";
        if(servicioUsuario.getDniUsuario() != null) {
            usuarioRegistro = servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado();
        }
        comportamientoComercial.setDescripcion("SE "+valor+" AL RECIBO DIGITAL CON FECHA "+fechaTexto+" Y CORREO "+tbSuministrosReciboDigital.getCorreoElectronico().toUpperCase()+" Y CELULAR N° "+tbSuministrosReciboDigital.getTelefonoCelular()+" POR USUARIO " + usuarioRegistro);
        comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
        comportamientoComercial.setIdTipoAnexo(valor.equals("AFILIÓ")?Parametro.IdAnexo_AFILIACION_RECIBO_DIGITAL.getVal():Parametro.IdAnexo_DESAFILIACION_RECIBO_DIGITAL.getVal());
        comportamientoComercial.setNumAnexo(tbSuministrosReciboDigital.getTbSuministro().getNumInscripcion().toString());
        comportamientoComercial.setTbSuministro(tbSuministrosReciboDigital.getTbSuministro());
        comportamientoComercial.setIdUsuarioRegistro(this.servicioUsuario.getDniUsuario() != null ? this.servicioUsuario.getDniUsuario() : Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
        s.save(comportamientoComercial);
        s.flush();
    }
    
    // =================== DESABASTECIMIENTOS 
    
    @Override
    public void verificarDesabastecimientos(int idPeriodoMes, int idPeriodoAnio, int idProvincia) throws Exception{
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial(); 
            transaction = s.beginTransaction();
            verificarPeriodoCerrado(s, idPeriodoMes, idPeriodoAnio);
            verificarExistenciaDesabastecimientosPorPeriodoProvincia(s, idPeriodoMes, idPeriodoAnio, idProvincia);            
            transaction.commit();        
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s); 
        } 
    }
    
    @Override
    public List<Desabastecimientos> verificarSuministrosParaDesabastecimientos(int idPeriodoMes, int idPeriodoAnio, int idProvincia, MultipartFile archivo) throws Exception{        
        List<Desabastecimientos> listaSuministrosObservados = null;
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();                        
            listaSuministrosObservados = encontrasObservacionesEnSuministrosParaDesabatecimientos(s, idPeriodoMes, idPeriodoAnio, idProvincia, archivo);
            System.out.println("listaSuministrosRepetidos.size(): " + listaSuministrosObservados.size());
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaSuministrosObservados;
    }
    
    @Override
    public List<Desabastecimientos> cargarDesabastecimientos(int idPeriodoMes, int idPeriodoAnio, int idProvincia, MultipartFile archivo) throws Exception{
        List<Desabastecimientos> desabastecimientos = null;
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            transaction.begin();
            verificarPeriodoCerrado(s, idPeriodoMes, idPeriodoAnio);
            verificarExistenciaDesabastecimientosPorPeriodoProvincia(s, idPeriodoMes, idPeriodoAnio, idProvincia);
            desabastecimientos = obtenerDesabastecimientosDesdeExcel(archivo);            
//            TbDescuentosDesabastecimientoPadron tbDescuentosDesabastecimientoPadron = new TbDescuentosDesabastecimientoPadron(Funciones.getSiguienteCorrelativoTabla(s, "TbDescuentosDesabastecimientoPadron", "idPadron"));
            TbDescuentosDesabastecimientoPadron tbDescuentosDesabastecimientoPadron = new TbDescuentosDesabastecimientoPadron();
            tbDescuentosDesabastecimientoPadron.setIdPeriodoMes(idPeriodoMes);
            tbDescuentosDesabastecimientoPadron.setIdPeriodoAnio(idPeriodoAnio);
            tbDescuentosDesabastecimientoPadron.setIdProvincia(idProvincia);
            tbDescuentosDesabastecimientoPadron.setFechaRegistro(Calendar.getInstance().getTime());
            tbDescuentosDesabastecimientoPadron.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            tbDescuentosDesabastecimientoPadron.setIdEstadoPadronDesabastecimientoT(Parametro.idEstadoPadronDesabastecimientoT_CARGADO.getInt());
            s.save(tbDescuentosDesabastecimientoPadron); 
//            s.flush();
            int c = 0;
            for (Desabastecimientos desabastecimiento : desabastecimientos) {                            
//                TbDescuentosDesabastecimientoPadronDetalle tbDescuentosDesabastecimientoPadronDetalle = new TbDescuentosDesabastecimientoPadronDetalle(Funciones.getSiguienteCorrelativoTabla(s, "TbDescuentosDesabastecimientoPadronDetalle", "idPadronDetalle"));
                TbDescuentosDesabastecimientoPadronDetalle tbDescuentosDesabastecimientoPadronDetalle = new TbDescuentosDesabastecimientoPadronDetalle();
                Long numInscripcion = desabastecimiento.getNumInscripcion();
                BigDecimal porcentajeDescuento = desabastecimiento.getPorcentajeDescuento();
                tbDescuentosDesabastecimientoPadronDetalle.setNumInscripcion(numInscripcion);
                tbDescuentosDesabastecimientoPadronDetalle.setPorcentajeDescuento(porcentajeDescuento);
                tbDescuentosDesabastecimientoPadronDetalle.setTbDescuentosDesabastecimientoPadron(tbDescuentosDesabastecimientoPadron);
                s.save(tbDescuentosDesabastecimientoPadronDetalle); 
//                s.flush();                  
                c++; 
                System.out.println("REGISTRANDO DESABASTECIMIENTOS: " + c);
            }
            tbDescuentosDesabastecimientoPadron.setTotalSuministros(c);        
            transaction.commit();
        
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s); 
        }
        return desabastecimientos;
    }
    
    @Override
    public Object[] cargarDesabastecimientos2(int idPeriodoMes, int idPeriodoAnio, int idProvincia, MultipartFile archivo) throws Exception{
        Integer codigo = 0; // 1: lista con onbservaciones, 2: lista sin observaciones
        List<Desabastecimientos> lista = null;
        List<Desabastecimientos> desabastecimientos = null;
        List<Desabastecimientos> listaSuministrosObservados = null;
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            transaction.begin();
            verificarPeriodoCerrado(s, idPeriodoMes, idPeriodoAnio);
            verificarExistenciaDesabastecimientosPorPeriodoProvincia(s, idPeriodoMes, idPeriodoAnio, idProvincia);
//            TbDescuentosDesabastecimientoPadron tbDescuentosDesabastecimientoPadron = new TbDescuentosDesabastecimientoPadron(Funciones.getSiguienteCorrelativoTabla(s, "TbDescuentosDesabastecimientoPadron", "idPadron"));
            TbDescuentosDesabastecimientoPadron tbDescuentosDesabastecimientoPadron = new TbDescuentosDesabastecimientoPadron();
            tbDescuentosDesabastecimientoPadron.setIdPeriodoMes(idPeriodoMes);
            tbDescuentosDesabastecimientoPadron.setIdPeriodoAnio(idPeriodoAnio);
            tbDescuentosDesabastecimientoPadron.setIdProvincia(idProvincia);
            tbDescuentosDesabastecimientoPadron.setFechaRegistro(Calendar.getInstance().getTime());
            tbDescuentosDesabastecimientoPadron.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            tbDescuentosDesabastecimientoPadron.setIdEstadoPadronDesabastecimientoT(Parametro.idEstadoPadronDesabastecimientoT_CARGADO.getInt());
            s.save(tbDescuentosDesabastecimientoPadron); 
//            s.flush();
            int c = 0; 
            // 
            desabastecimientos = new ArrayList<Desabastecimientos>();
            listaSuministrosObservados = new ArrayList<Desabastecimientos>();
            Set<Long> numInscripcionSet = new HashSet<Long>();
            InputStream inputStream = archivo.getInputStream();
            Workbook workbook = new XSSFWorkbook(inputStream);
            System.out.println("workbook.getNumberOfSheets(): " + workbook.getNumberOfSheets());
            for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                Sheet sheet = workbook.getSheetAt(i);
                System.out.println("sheet.getPhysicalNumberOfRows(): " + sheet.getPhysicalNumberOfRows());
                for (int j = 1; j < sheet.getPhysicalNumberOfRows(); j++) {                                        
                    Row row = sheet.getRow(j);     
                    Long numInscripcion = null; BigDecimal porcentajeDescuento = null;
                    for (int k = 0; k < row.getPhysicalNumberOfCells(); k++) {
                        Cell cell = row.getCell(k);                        
                        switch (k) {
                            case 0: numInscripcion = (long)((int) Math.round(cell.getNumericCellValue())); break; 
                            case 1: porcentajeDescuento = BigDecimal.valueOf(cell.getNumericCellValue()); break; 
                        }                    
                    }
                    if (numInscripcionSet.contains(numInscripcion))
                            listaSuministrosObservados.add(new Desabastecimientos(numInscripcion, porcentajeDescuento, "REPETIDO"));
                    else {
                        if(!verificarProvinciaDeSuministroEsIgualAProvinciaSeleccionada(s, numInscripcion, idProvincia))listaSuministrosObservados.add(new Desabastecimientos(numInscripcion, porcentajeDescuento, "PERTENECE A OTRA PROVINCIA"));                                    
                        else {
                            if(!verificarPorcentajeDescuentoEsValido(porcentajeDescuento)) listaSuministrosObservados.add(new Desabastecimientos(numInscripcion, porcentajeDescuento, "PORCENTAJE NO VALIDO"));                                                            
                            else  
                                if(verificarSuministroTieneReciboParaEsePeriodo(s, numInscripcion, idPeriodoMes, idPeriodoAnio))
                                    listaSuministrosObservados.add(new Desabastecimientos(numInscripcion, porcentajeDescuento, "TIENE RECIBO GENERADO"));                                    
                                else{                                    
                                    numInscripcionSet.add(numInscripcion);                                    
                                    desabastecimientos.add(new Desabastecimientos(numInscripcion, porcentajeDescuento));                                    
//                                    TbDescuentosDesabastecimientoPadronDetalle tbDescuentosDesabastecimientoPadronDetalle = new TbDescuentosDesabastecimientoPadronDetalle(Funciones.getSiguienteCorrelativoTabla(s, "TbDescuentosDesabastecimientoPadronDetalle", "idPadronDetalle"));                                    
                                    TbDescuentosDesabastecimientoPadronDetalle tbDescuentosDesabastecimientoPadronDetalle = new TbDescuentosDesabastecimientoPadronDetalle();
                                    tbDescuentosDesabastecimientoPadronDetalle.setNumInscripcion(numInscripcion);
                                    tbDescuentosDesabastecimientoPadronDetalle.setPorcentajeDescuento(porcentajeDescuento);
                                    tbDescuentosDesabastecimientoPadronDetalle.setTbDescuentosDesabastecimientoPadron(tbDescuentosDesabastecimientoPadron);
                                    s.save(tbDescuentosDesabastecimientoPadronDetalle);
//                                    s.flush();     
                                    c++;
                                    System.out.println("NUMERO DE DESABASTECIMIENTO: " + c); 
                                }                                
                        }
                    } 
                }
            }  
            System.out.println("TERMINO RECORRER EL EXCEL");
            if(!listaSuministrosObservados.isEmpty()){
                lista = listaSuministrosObservados;
                codigo = 1;
                transaction.rollback();
                System.out.println("listaSuministrosObservados");
            }else{
                if(!desabastecimientos.isEmpty()){
                    tbDescuentosDesabastecimientoPadron.setTotalSuministros(c);
                    lista = desabastecimientos;
                    codigo = 2;
                    transaction.commit();
                    System.out.println("tbDescuentosDesabastecimientoPadron"); 
                }else{
                    throw new ExceptionComercial("VALOR NO ESPERADO AL REGISTRAR DESABASTECIMIENTOS");
                }
            }                                
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s); 
        }
        return new Object[] {codigo, lista};
    }
    
    @Override
    public List<Desabastecimientos> cargarDesabastecimientos3(int idPeriodoMes, int idPeriodoAnio, int idProvincia, MultipartFile archivo) throws Exception{
        List<Desabastecimientos> desabastecimientos = null;
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            transaction.begin();
            verificarPeriodoCerrado(s, idPeriodoMes, idPeriodoAnio);
            verificarExistenciaDesabastecimientosPorPeriodoProvincia(s, idPeriodoMes, idPeriodoAnio, idProvincia);            
//            TbDescuentosDesabastecimientoPadron tbDescuentosDesabastecimientoPadron = new TbDescuentosDesabastecimientoPadron(Funciones.getSiguienteCorrelativoTabla(s, "TbDescuentosDesabastecimientoPadron", "idPadron"));
            TbDescuentosDesabastecimientoPadron tbDescuentosDesabastecimientoPadron = new TbDescuentosDesabastecimientoPadron();
            tbDescuentosDesabastecimientoPadron.setIdPeriodoMes(idPeriodoMes);
            tbDescuentosDesabastecimientoPadron.setIdPeriodoAnio(idPeriodoAnio);
            tbDescuentosDesabastecimientoPadron.setIdProvincia(idProvincia);
            tbDescuentosDesabastecimientoPadron.setFechaRegistro(Calendar.getInstance().getTime());
            tbDescuentosDesabastecimientoPadron.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            tbDescuentosDesabastecimientoPadron.setIdEstadoPadronDesabastecimientoT(Parametro.idEstadoPadronDesabastecimientoT_CARGADO.getInt());
            s.save(tbDescuentosDesabastecimientoPadron); 
//            s.flush(); 
            
            int c = 0;            
            desabastecimientos = new ArrayList<Desabastecimientos>();
            InputStream inputStream = archivo.getInputStream();
            Workbook workbook = new XSSFWorkbook(inputStream);
            System.out.println("workbook.getNumberOfSheets(): " + workbook.getNumberOfSheets());
            for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                Sheet sheet = workbook.getSheetAt(i);
                System.out.println("sheet.getPhysicalNumberOfRows(): " + sheet.getPhysicalNumberOfRows());
                for (int j = 1; j < sheet.getPhysicalNumberOfRows(); j++) {                                        
                    Row row = sheet.getRow(j);
//                    Desabastecimientos desabastecimiento = new Desabastecimientos("REGISTRADO CORRECTAMENTE");
                    Long numInscripcion = null; BigDecimal porcentajeDescuento = null;
                    for (int k = 0; k < row.getPhysicalNumberOfCells(); k++) {
                        Cell cell = row.getCell(k);                        
                        switch (k) {
                                case 0: numInscripcion = (long)((int) Math.round(cell.getNumericCellValue())); break; 
                                case 1: porcentajeDescuento = BigDecimal.valueOf(cell.getNumericCellValue()); break;
                                default:throw new Exception("NÚMERO DE CELDA NO ESPERADA");
                        }                        
                    }
                    desabastecimientos.add(new Desabastecimientos(numInscripcion, porcentajeDescuento)); 
                    
                    TbDescuentosDesabastecimientoPadronDetalle tbDescuentosDesabastecimientoPadronDetalle = new TbDescuentosDesabastecimientoPadronDetalle();
                    tbDescuentosDesabastecimientoPadronDetalle.setNumInscripcion(numInscripcion);
                    tbDescuentosDesabastecimientoPadronDetalle.setPorcentajeDescuento(porcentajeDescuento);
                    tbDescuentosDesabastecimientoPadronDetalle.setTbDescuentosDesabastecimientoPadron(tbDescuentosDesabastecimientoPadron);
                    s.save(tbDescuentosDesabastecimientoPadronDetalle); 
    //                s.flush();                  
                    c++; 
                    System.out.println("DESABASTECIMIENTOS 3: " + c);
                }
            } 
            tbDescuentosDesabastecimientoPadron.setTotalSuministros(c);        
            transaction.commit();
        
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s); 
        }
        return desabastecimientos;
    }
    
        
    @Override
    public List<Desabastecimientos> verificarSuministrosParaDesabastecimientos2(int idPeriodoMes, int idPeriodoAnio, int idProvincia, MultipartFile archivo) throws Exception{        
        List<Desabastecimientos> listaSuministrosObservados = null;
        Transaction transaction = null;  
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();                        
            
            System.out.println("VERIFICAR_PK_01");
            StringBuilder csvData = new StringBuilder();
            InputStream inputStream = archivo.getInputStream();
            Workbook workbook = new XSSFWorkbook(inputStream);            
            
            Sheet sheet = workbook.getSheetAt(0);
            System.out.println("sheet.getPhysicalNumberOfRows(): " + sheet.getPhysicalNumberOfRows());
            for (int j = 1; j < sheet.getPhysicalNumberOfRows(); j++) {                                        
                Row row = sheet.getRow(j);
                Long numInscripcion = 0L; BigDecimal porcentajeDescuento = BigDecimal.ZERO;
                for (int k = 0; k < row.getPhysicalNumberOfCells(); k++) {
                    Cell cell = row.getCell(k);                        
                    switch (k) {
                        case 0: numInscripcion = (long)((int) Math.round(cell.getNumericCellValue())); break; 
                        case 1: porcentajeDescuento = BigDecimal.valueOf(cell.getNumericCellValue()); break;
                        default:throw new Exception("NÚMERO DE CELDA NO ESPERADA");
                    }                        
                }
                csvData.append(numInscripcion.toString()).append(",").append(porcentajeDescuento.toString()).append(";");
            }            
            System.out.println("csvData: " + csvData);
            String resultado = (String) s.createSQLQuery("SELECT * FROM sp_verificar_suministros_para_desabastecimientos(?,?,?,?)").setInteger(0, idPeriodoMes).setInteger(1, idPeriodoAnio).setInteger(2, idProvincia).setString(3, csvData.substring(0, csvData.length() - 1)).uniqueResult();
            System.out.println("resultado: " + resultado);
            
            listaSuministrosObservados = new ArrayList<Desabastecimientos>();
            if (resultado.length()>0){
                String [] arraySuministrosObservados = resultado.split(";");
                for (String arraySuministroObservado : arraySuministrosObservados) {
                    String [] suministrosObservado = arraySuministroObservado.split(",");
                    listaSuministrosObservados.add(new Desabastecimientos(Long.parseLong(suministrosObservado[0]), BigDecimal.valueOf(Double.parseDouble(suministrosObservado[1])), suministrosObservado[2]));
                }
            }
            System.out.println("listaSuministrosRepetidos.size(): " + listaSuministrosObservados.size());
            
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaSuministrosObservados;
    }
    
        
    @Override
    public Object[] cargarDesabastecimientos4(int idPeriodoMes, int idPeriodoAnio, int idProvincia, MultipartFile archivo) throws Exception{                
        Integer codigo = 0; // 1: lista con onbservaciones, 2: lista sin observaciones
        List<Desabastecimientos> lista = null;
        Transaction transaction = null;  
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();                        
            
            System.out.println("VERIFICAR_PK_01");
            StringBuilder csvData = new StringBuilder();
            InputStream inputStream = archivo.getInputStream();
            Workbook workbook = new XSSFWorkbook(inputStream);            
            
            Sheet sheet = workbook.getSheetAt(0);
            System.out.println("sheet.getPhysicalNumberOfRows(): " + sheet.getPhysicalNumberOfRows());
            for (int j = 1; j < sheet.getPhysicalNumberOfRows(); j++) {                                        
                Row row = sheet.getRow(j);
                Long numInscripcion = 0L; BigDecimal porcentajeDescuento = BigDecimal.ZERO;
                for (int k = 0; k < row.getPhysicalNumberOfCells(); k++) {
                    Cell cell = row.getCell(k);                        
                    switch (k) {
                        case 0: numInscripcion = (long)((int) Math.round(cell.getNumericCellValue())); break; 
                        case 1: porcentajeDescuento = BigDecimal.valueOf(cell.getNumericCellValue()); break;
                        default:throw new Exception("NÚMERO DE CELDA NO ESPERADA");
                    }                        
                }
                csvData.append(numInscripcion.toString()).append(",").append(porcentajeDescuento.toString()).append(";");
            }
            String idUsuarioRegistro = servicioUsuario.getDniUsuario();
            String resultado = (String) s.createSQLQuery("SELECT * FROM sp_verificar_suministros_para_desabastecimientos_2(?,?,?,?,?)")
                    .setInteger(0, idPeriodoMes)
                    .setInteger(1, idPeriodoAnio)
                    .setInteger(2, idProvincia)
                    .setString(3, csvData.substring(0, csvData.length() - 1))
                    .setString(4,idUsuarioRegistro)
                    .uniqueResult();
            lista = new ArrayList<Desabastecimientos>();
            if (resultado.length()>0){
                String [] arrayListaConCodigo = resultado.split("\\|");                
                codigo = Integer.parseInt(arrayListaConCodigo[0]);                                
                
                if(codigo == 1){
                    System.out.println("LISTA_SUMINISTROS_OBSERVADOS");
                    String [] arraySuministrosObservados = arrayListaConCodigo[1].split(";");
                    for (String arraySuministroObservado : arraySuministrosObservados) {
                        String [] suministrosObservado = arraySuministroObservado.split(",");
                        lista.add(new Desabastecimientos(Long.parseLong(suministrosObservado[0]), BigDecimal.valueOf(Double.parseDouble(suministrosObservado[1])), suministrosObservado[2]));
                    }
                }   
                else if(codigo == 2){
                    System.out.println("LISTA_SUMINISTROS_REGISTRADOS");
                    String [] arraySuministrosRegistrados = arrayListaConCodigo[1].split(";");
                    for (String arraySuministroRegistrado : arraySuministrosRegistrados) {
                        String [] suministrosObservado = arraySuministroRegistrado.split(",");
                        lista.add(new Desabastecimientos(Long.parseLong(suministrosObservado[0]), BigDecimal.valueOf(Double.parseDouble(suministrosObservado[1]))));
                    }
                }                
            }
            System.out.println("lista.size(): " + lista.size());
            
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return new Object[] {codigo, lista};
    }
        
    public void verificarPeriodoCerrado(Session s, int idPeriodoMes, int idPeriodoAnio) throws Exception{
        TbPeriodo tbPeriodo = (TbPeriodo) s.getNamedQuery("TbPeriodo.findByMesAnioFlagCerrado")
            .setParameter("idPeriodoMes", idPeriodoMes)
            .setParameter("idPeriodoAnio", idPeriodoAnio)
            .setParameter("flagCerrado", Boolean.TRUE)            
            .uniqueResult();

        if(tbPeriodo != null) throw new ExceptionComercial("EL PERIODO SELECCIONADO YA SE ENCUENTRA CERRADO");                    
    }
    
    public void verificarExistenciaDesabastecimientosPorPeriodoProvincia(Session s, int idPeriodoMes, int idPeriodoAnio, int idProvincia) throws Exception{
        TbDescuentosDesabastecimientoPadron tbDescuentosDesabastecimientoPadron = (TbDescuentosDesabastecimientoPadron) s.getNamedQuery("TbDescuentosDesabastecimientoPadron.findByMesAnioProvinciaEstadoNoAnulado")
            .setParameter("idPeriodoMes", idPeriodoMes)
            .setParameter("idPeriodoAnio", idPeriodoAnio)
            .setParameter("idProvincia", idProvincia)
            .setParameter("idEstadoPadronDesabastecimientoT_CARGADO", Parametro.idEstadoPadronDesabastecimientoT_CARGADO.getInteger())
            .uniqueResult();
        
        List<TbPeriodoEstadoDistrito> tbPeriodoEstadoDistrito = s.getNamedQuery("TbPeriodoEstadoDistrito.findByMesAnioProvinciaIdEstadoFacturacion")
            .setParameter("idPeriodoMes", idPeriodoMes)
            .setParameter("idPeriodoAnio", idPeriodoAnio)
            .setParameter("idProvinciaCiclo", idProvincia)
            .setParameter("idEstadoFacturacion", Parametro.IdEstadoFacturacionPeriodoDistrito_FACTURACION_SIN_GENERAR.getInteger())
            .list();

        Boolean hayPeriodosPorFacturar = !tbPeriodoEstadoDistrito.isEmpty();
        System.out.println("hayPeriodosPorFacturar: " + hayPeriodosPorFacturar);
        if(tbDescuentosDesabastecimientoPadron != null) {
            if(tbDescuentosDesabastecimientoPadron.getIdEstadoPadronDesabastecimientoT() == Parametro.idEstadoPadronDesabastecimientoT_CARGADO.getInteger())
                throw new ExceptionComercial("YA SE CARGÓ DESABASTECIMIENTOS PARA ESE PERIODO Y PROVINCIA", Parametro.idEstadoPadronDesabastecimientoT_CARGADO.getVal());
            if(tbDescuentosDesabastecimientoPadron.getIdEstadoPadronDesabastecimientoT() == Parametro.idEstadoPadronDesabastecimientoT_PROCESADO.getInteger() && !hayPeriodosPorFacturar)
                throw new ExceptionComercial("YA EXISTEN DESABASTECIMIENTOS PARA ESE PERIODO Y PROVINCIA Y YA FUE PROCESADO", Parametro.idEstadoPadronDesabastecimientoT_PROCESADO.getVal());
        }else
            if(!hayPeriodosPorFacturar) throw new ExceptionComercial("YA SE GENERARON TODAS LAS FACTURACIONES PARA EL PERIODO Y PROVINCIA SELECCIONADA", Parametro.idEstadoPadronDesabastecimientoT_PROCESADO.getVal());
            
    }    
    
    public List<Desabastecimientos> encontrarSuministrosRepetidos(List<Desabastecimientos> desabastecimientos) {
        List<Desabastecimientos> numInscripcionRepetidos = new ArrayList<Desabastecimientos>();
        Set<Long> numInscripcionSet = new HashSet<Long>();
        for (Desabastecimientos desabastecimiento : desabastecimientos) {
            Long numInscripcion = desabastecimiento.getNumInscripcion();
            BigDecimal porcentajeDescuento = desabastecimiento.getPorcentajeDescuento();
            if (numInscripcionSet.contains(numInscripcion)) numInscripcionRepetidos.add(new Desabastecimientos(numInscripcion, porcentajeDescuento, "REPETIDO"));
            else numInscripcionSet.add(numInscripcion);            
        }
        return numInscripcionRepetidos;
    }
    
    public List<Desabastecimientos> encontrasObservacionesEnSuministrosParaDesabatecimientos(Session s, int idPeriodoMes, int idPeriodoAnio, int idProvincia, MultipartFile archivo) throws Exception{
        List<Desabastecimientos> listaSuministrosObservados = new ArrayList<Desabastecimientos>();
        Set<Long> numInscripcionSet = new HashSet<Long>();
        InputStream inputStream = archivo.getInputStream();
        Workbook workbook = new XSSFWorkbook(inputStream);
        System.out.println("workbook.getNumberOfSheets(): " + workbook.getNumberOfSheets());
        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            Sheet sheet = workbook.getSheetAt(i);
            System.out.println("sheet.getPhysicalNumberOfRows(): " + sheet.getPhysicalNumberOfRows());
            for (int j = 1; j < sheet.getPhysicalNumberOfRows(); j++) {                                        
                Row row = sheet.getRow(j);     
                Long numInscripcion = null; BigDecimal porcentajeDescuento = null;
                for (int k = 0; k < row.getPhysicalNumberOfCells(); k++) {
                    Cell cell = row.getCell(k);                        
                    switch (k) {
                        case 0: numInscripcion = (long)((int) Math.round(cell.getNumericCellValue())); break; 
                        case 1: porcentajeDescuento = BigDecimal.valueOf(cell.getNumericCellValue()); break; 
                    }                    
                }
                if (numInscripcionSet.contains(numInscripcion))
                        listaSuministrosObservados.add(new Desabastecimientos(numInscripcion, porcentajeDescuento, "REPETIDO"));
                else {
                    if(!verificarProvinciaDeSuministroEsIgualAProvinciaSeleccionada(s, numInscripcion, idProvincia))listaSuministrosObservados.add(new Desabastecimientos(numInscripcion, porcentajeDescuento, "PERTENECE A OTRA PROVINCIA"));                                    
                    else {
                        if(!verificarPorcentajeDescuentoEsValido(porcentajeDescuento)) listaSuministrosObservados.add(new Desabastecimientos(numInscripcion, porcentajeDescuento, "PORCENTAJE NO VALIDO"));                                                            
                        else
                            if(verificarSuministroTieneReciboParaEsePeriodo(s, numInscripcion, idPeriodoMes, idPeriodoAnio))
                                listaSuministrosObservados.add(new Desabastecimientos(numInscripcion, porcentajeDescuento, "TIENE RECIBO GENERADO"));                                    
                        else
                            numInscripcionSet.add(numInscripcion);
                    }
                } 
            }
        }
        return listaSuministrosObservados;  
    }
    
    public boolean verificarProvinciaDeSuministroEsIgualAProvinciaSeleccionada(Session s, Long numInscripcion, int idProvincia) throws Exception{
        TbSuministro tbSuministro = (TbSuministro) s.get(TbSuministro.class, numInscripcion); 
//        System.out.println("numInscripcion: " + numInscripcion + " | ifProvinciaSel: " + idProvincia + " | tbSuministro.getIdProvincia(): " + tbSuministro.getIdProvincia());
        return tbSuministro.getIdProvincia() == idProvincia; 
    }
    
    public boolean verificarPorcentajeDescuentoEsValido(BigDecimal porcentajeDescuento) throws Exception{
        return (porcentajeDescuento.doubleValue() > 0 & porcentajeDescuento.doubleValue() <= 1);
    }
    
    public boolean verificarSuministroTieneReciboParaEsePeriodo(Session s, Long numInscripcion, int idPeriodoMes, int idPeriodoAnio) throws Exception{
        TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) s.getNamedQuery("TbReciboFacturacion.findByNumInscripcionPeriodo")
                .setParameter("numInscripcion", numInscripcion)
                .setParameter("anioFacturacion", idPeriodoAnio)
                .setParameter("mesFacturacion", idPeriodoMes)
                .uniqueResult();
        return tbReciboFacturacion != null;
        
    }    
    public List<Desabastecimientos> obtenerDesabastecimientosDesdeExcel(MultipartFile archivo) throws Exception{
        List<Desabastecimientos> desabastecimientos = new ArrayList<Desabastecimientos>();
        InputStream inputStream = archivo.getInputStream();
        Workbook workbook = new XSSFWorkbook(inputStream);
        System.out.println("workbook.getNumberOfSheets(): " + workbook.getNumberOfSheets());
        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            Sheet sheet = workbook.getSheetAt(i);
            System.out.println("sheet.getPhysicalNumberOfRows(): " + sheet.getPhysicalNumberOfRows());
            for (int j = 1; j < sheet.getPhysicalNumberOfRows(); j++) {                                        
                Row row = sheet.getRow(j);
                Desabastecimientos desabastecimiento = new Desabastecimientos();
                for (int k = 0; k < row.getPhysicalNumberOfCells(); k++) {
                    Cell cell = row.getCell(k);                        
                    switch (k) {
                            case 0: desabastecimiento.setNumInscripcion((long)((int) Math.round(cell.getNumericCellValue()))); break;
                            case 1: desabastecimiento.setPorcentajeDescuento(BigDecimal.valueOf(cell.getNumericCellValue())); break;
                            default:throw new Exception("NÚMERO DE CELDA NO ESPERADA");
                    }                        
                }
                desabastecimientos.add(desabastecimiento); 
            }
        }
        return desabastecimientos;  
    }        
    
    @Override
    public void eliminarDesabastecimientos(int idPeriodoMes, int idPeriodoAnio, int idProvincia) throws Exception{
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial(); 
            transaction = s.beginTransaction();
//            verificarExistenciaDesabastecimientosPorPeriodoProvincia(s, idPeriodoMes, idPeriodoAnio, idProvincia);
            TbDescuentosDesabastecimientoPadron tbDescuentosDesabastecimientoPadron = (TbDescuentosDesabastecimientoPadron) s.getNamedQuery("TbDescuentosDesabastecimientoPadron.findByMesAnioProvinciaEstado")
                .setParameter("idPeriodoMes", idPeriodoMes)
                .setParameter("idPeriodoAnio", idPeriodoAnio)
                .setParameter("idProvincia", idProvincia)
                .setParameter("idEstadoPadronDesabastecimientoT_CARGADO", Parametro.idEstadoPadronDesabastecimientoT_CARGADO.getInteger())
            .uniqueResult();  
            if(tbDescuentosDesabastecimientoPadron == null) throw new ExceptionComercial("YA EXISTEN DESABASTECIMIENTOS PARA ANULAR");
            else {
                System.out.println("tbDescuentosDesabastecimientoPadron: " + tbDescuentosDesabastecimientoPadron.toString());
                tbDescuentosDesabastecimientoPadron.setIdEstadoPadronDesabastecimientoT(Parametro.idEstadoPadronDesabastecimientoT_ANULADO.getInteger());
                tbDescuentosDesabastecimientoPadron.setIdUsuarioAnulacion(servicioUsuario.getDniUsuario());
                tbDescuentosDesabastecimientoPadron.setFechaAnulacion(Calendar.getInstance().getTime());
                s.update(tbDescuentosDesabastecimientoPadron);    
            }
            transaction.commit();          
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s); 
        } 
    }
    
    @Override
    public TO_SuministroHeader buscarTbSuministroParaAfiliarReciboDigital(Long numInscripcion) throws Exception {
        Session s = null;
        TO_SuministroHeader suministroHeader = null;
        try{
            s = Sesion.getSesionConsultasComercial();
            TbSuministro tbSuministro = (TbSuministro)s.getNamedQuery("TbSuministro.findByNumInscripcion")
                    .setLong("numInscripcion", numInscripcion)
                    .uniqueResult();
            if(tbSuministro == null){
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }
            if(!tbSuministro.getHabilitado()){
                throw new ExceptionComercial("SUMINISTRO SE ENCUENTRA EN ESTADO ANULADO");
            }
            if(!tbSuministro.getFlagFacturacion()){
                throw new ExceptionComercial("SUMINISTRO SE ENCUENTRA CON LA FACTURACIÓN CORTADA");
            }
            TbSuministrosReciboDigital clienteAfiliadoReciboDigital = (TbSuministrosReciboDigital)s.getNamedQuery("TbSuministrosReciboDigital.findBySuministroAfiliado")
                    .setLong("numInscripcion", numInscripcion)
                    .setString("idEstadoAfiliacion", Parametro.IdTipoEstadoAfiliacion_AFILIADO.getVal())
                    .setMaxResults(1)
                    .uniqueResult();
            if(clienteAfiliadoReciboDigital != null){
                throw new ExceptionComercial("YA HAY UN CLIENTE AFILIADO AL RECIBO DIGITAL DEL SUMINISTRO N° "+numInscripcion);
            }
            suministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
        }finally{
            Sesion.cerrarSession(s);
        }
        return suministroHeader;
    }
    
    @Override
    public InfoSuministroReciboDigital buscarTbSuministroParaDesafiliarReciboDigital(Long numInscripcion) throws Exception {
        Session s = null;
        InfoSuministroReciboDigital infoSuministroReciboDigital = null;
        TbSuministrosReciboDigital clienteAfiliadoReciboDigital = null;
        try{
            s = Sesion.getSesionConsultasComercial();
            TbSuministro tbSuministro = (TbSuministro)s.getNamedQuery("TbSuministro.findByNumInscripcion")
                    .setLong("numInscripcion", numInscripcion)
                    .uniqueResult();
            if(tbSuministro == null){
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }
            clienteAfiliadoReciboDigital = (TbSuministrosReciboDigital)s.getNamedQuery("TbSuministrosReciboDigital.findBySuministroAfiliado")
                    .setLong("numInscripcion", numInscripcion)
                    .setString("idEstadoAfiliacion", Parametro.IdTipoEstadoAfiliacion_AFILIADO.getVal())
                    .setMaxResults(1)
                    .uniqueResult();
            if(clienteAfiliadoReciboDigital == null){
                throw new ExceptionComercial("NO HAY CLIENTE AFILIADO AL RECIBO DIGITAL DEL SUMINISTRO N° "+numInscripcion);
            }
            String tokenParaDesafiliacion = sisgeco.seguridad.helper.Funciones.generaTokenAleatorio();
            clienteAfiliadoReciboDigital.setTokenParaDesafiliacion(tokenParaDesafiliacion);
            infoSuministroReciboDigital = this.convertTbSuministrosReciboDigitalToInfoSuministroReciboDigital(clienteAfiliadoReciboDigital);
        }finally{
            Sesion.cerrarSession(s);
        }
        return infoSuministroReciboDigital;
    }
    
    private InfoSuministroReciboDigital convertTbSuministrosReciboDigitalToInfoSuministroReciboDigital(TbSuministrosReciboDigital tbSuministrosReciboDigital) {
        InfoSuministroReciboDigital infoSuministroReciboDigital = null;
        if(tbSuministrosReciboDigital != null) {
            infoSuministroReciboDigital = new InfoSuministroReciboDigital();
            infoSuministroReciboDigital.setIdSuministroReciboDigital(tbSuministrosReciboDigital.getIdSuministrosReciboDigital());
            infoSuministroReciboDigital.setNumSuministro(tbSuministrosReciboDigital.getTbSuministro().getNumInscripcion());
            infoSuministroReciboDigital.setNombreTitularSuministro(tbSuministrosReciboDigital.getTbSuministro().getNombreTitularSuministro());
            infoSuministroReciboDigital.setDireccionSuministro(tbSuministrosReciboDigital.getTbSuministro().getDireccionPredio());
            infoSuministroReciboDigital.setCorreoElectronico(tbSuministrosReciboDigital.getCorreoElectronico());
            Parametro param = Parametro.getTipoSolicitanteReciboDigital(tbSuministrosReciboDigital.getIdTipoSolicitante());
            if(param != null) {
                infoSuministroReciboDigital.setTipoSolicitante(param.getDescripcion());
                switch (param) {
                    case idTipoSolicitanteReciboDigital_OTROS:
                        infoSuministroReciboDigital.setDescripcionOtroSolicitante(tbSuministrosReciboDigital.getDescripcionOtroTipoSolicitante());
                        break;
                }
            }
            param = Parametro.getTipoDocumento(tbSuministrosReciboDigital.getIdTipoDocumentoT());
            if(param != null) {
                infoSuministroReciboDigital.setTipoDocumentoSolicitante(param.getDescripcion());
            }
            infoSuministroReciboDigital.setNumeroDocumentoSolicitante(tbSuministrosReciboDigital.getNumeroDocumento());
            infoSuministroReciboDigital.setSolicitante(tbSuministrosReciboDigital.getNombres() + " " + tbSuministrosReciboDigital.getApellidoPaterno() + " " + tbSuministrosReciboDigital.getApellidoMaterno());
            if(tbSuministrosReciboDigital.getFechaAfiliacion() != null) {
                infoSuministroReciboDigital.setFechaAfiliacion(new Fecha(tbSuministrosReciboDigital.getFechaAfiliacion(), Fecha.DATE_FORMAT_DEFAULT).getFecha());
            }
            if(tbSuministrosReciboDigital.getHoraAfiliacion() != null ) {
                infoSuministroReciboDigital.setHoraAfiliacion(new Fecha(tbSuministrosReciboDigital.getHoraAfiliacion(), Fecha.DATE_FORMAT_HOUR).getFecha());
            }
            
            infoSuministroReciboDigital.setTokenParaDesafiliacion(tbSuministrosReciboDigital.getTokenParaDesafiliacion());
        }
        return infoSuministroReciboDigital;
    }
    
    @Override
    public void desafiliarClienteAReciboDigital(Long idSuministroReciboDigital, String tokenParaDesafiliacion, String motivoDesafiliacion) throws Exception {
        Session s = null;
        try{
            s = Sesion.getSesionConsultasComercial();
            TbSuministrosReciboDigital tbSuministrosReciboDigital = (TbSuministrosReciboDigital)s.getNamedQuery("TbSuministrosReciboDigital.findByIdSuministrosReciboDigital")
                    .setLong("idSuministrosReciboDigital", idSuministroReciboDigital)
                    .uniqueResult();
            if(tbSuministrosReciboDigital == null){
                throw new ExceptionComercial("CLIENTE NO AFILIADO AL RECIBO DIGITAL");
            }
            Parametro parametroEstadoAfilicionActual = Parametro.getTipoEstadoAfiliacion(tbSuministrosReciboDigital.getIdEstadoAfiliacion());
            switch (parametroEstadoAfilicionActual) {
                case IdTipoEstadoAfiliacion_AFILIADO:                    
                    break;
                default:
                    throw new ExceptionComercial("NO PUEDE DESAFILIARSE. ESTADO ACTUAL DE AFILIACIÓN: "+parametroEstadoAfilicionActual.getDescripcion());
            }
            Date fechaDesafiliacion = Calendar.getInstance().getTime();
            tbSuministrosReciboDigital.setIdEstadoAfiliacion(Parametro.IdTipoEstadoAfiliacion_DESAFILIADO.getVal());
            tbSuministrosReciboDigital.setFechaDesafiliacion(fechaDesafiliacion);
            tbSuministrosReciboDigital.setHoraDesafiliacion(fechaDesafiliacion);
            tbSuministrosReciboDigital.setTokenParaDesafiliacion(tokenParaDesafiliacion);
            tbSuministrosReciboDigital.setDniUsuarioDesafiliacion(this.servicioUsuario.getDniUsuario() != null ? this.servicioUsuario.getDniUsuario() : Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
            tbSuministrosReciboDigital.setMotivoDesafiliacion(motivoDesafiliacion.toUpperCase());
            s.update(tbSuministrosReciboDigital);
            s.flush();
            registrarComportamientoComercialReciboDigital(s,tbSuministrosReciboDigital,"DESAFILIO");
        }finally{
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public void registrarAfiliacionSuministroReciboDigital(DatosSuministroReciboDigital datosSuministroReciboDigital) throws Exception {
        Session s = null;
        try{
            if(datosSuministroReciboDigital == null){
                throw new ExceptionComercial("NO HAY DATOS QUE PROCESAR");
            }
            s = Sesion.getSesionConsultasComercial();
            TbSuministro tbSuministro = (TbSuministro)s.getNamedQuery("TbSuministro.findByNumInscripcion")
                    .setLong("numInscripcion", datosSuministroReciboDigital.getNumInscripcion())
                    .uniqueResult();
            if(tbSuministro == null){
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }
            if(!tbSuministro.getHabilitado()){
                throw new ExceptionComercial("SUMINISTRO SE ENCUENTRA EN ESTADO ANULADO");
            }
            if(!tbSuministro.getFlagFacturacion()){
                throw new ExceptionComercial("SUMINISTRO SE ENCUENTRA CON LA FACTURACIÓN CORTADA");
            }
            this.validarTitularSuministroParaAfiliacion(s, datosSuministroReciboDigital);
            TbSuministrosReciboDigital clienteAfiliadoReciboDigital = (TbSuministrosReciboDigital)s.getNamedQuery("TbSuministrosReciboDigital.findBySuministroAfiliado")
                    .setLong("numInscripcion", datosSuministroReciboDigital.getNumInscripcion())
                    .setString("idEstadoAfiliacion", Parametro.IdTipoEstadoAfiliacion_AFILIADO.getVal())
                    .setMaxResults(1)
                    .uniqueResult();
            if(clienteAfiliadoReciboDigital != null){
                throw new ExceptionComercial("YA HAY UN CLIENTE AFILIADO AL RECIBO DIGITAL DEL SUMINISTRO N° "+datosSuministroReciboDigital.getNumInscripcion());
            }
            TbSuministrosReciboDigital tbSuministrosReciboDigital = this.conviertePojoATbSuministrosReciboDigital(datosSuministroReciboDigital);
            if(tbSuministrosReciboDigital != null){
                Date fechaRegistro = Calendar.getInstance().getTime();
                tbSuministrosReciboDigital.setTokenParaAfiliacion(sisgeco.seguridad.helper.Funciones.generaTokenAleatorio());
                tbSuministrosReciboDigital.setTbSuministro(tbSuministro);
                tbSuministrosReciboDigital.setFechaRegistro(fechaRegistro);
                tbSuministrosReciboDigital.setHoraRegistro(fechaRegistro);
                tbSuministrosReciboDigital.setDniUsuarioAfiliacion(this.servicioUsuario.getDniUsuario() != null ? this.servicioUsuario.getDniUsuario() : Parametro.idUsuarioSistema_USUARIO_WEB.getVal());
                tbSuministrosReciboDigital.setIdEstadoAfiliacion(Parametro.IdTipoEstadoAfiliacion_AFILIADO.getVal());
                tbSuministrosReciboDigital.setFechaAfiliacion(fechaRegistro);
                tbSuministrosReciboDigital.setHoraAfiliacion(fechaRegistro);
                s.save(tbSuministrosReciboDigital);
                s.flush();
                
            }
        }finally{
            Sesion.cerrarSession(s);
        }
    }
}
