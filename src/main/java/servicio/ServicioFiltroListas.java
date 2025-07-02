/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package servicio;

import cas.delegate.DelegateCAS;
import catastro.delegate.DelegateCatastro;
import comercial.entity.TbAmbitoTarifario;
import comercial.entity.TbCategoria;
import comercial.entity.TbCiclo;
import comercial.entity.TbDistrito;
import comercial.entity.TbFactibilidad;
import comercial.entity.TbLocalidad;
import comercial.entity.TbMedicionCodigos;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbRutaLectura;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorCalidadAgua;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbSectorDesague;
import comercial.entity.TbServicio;
import comercial.entity.TbTipoClasificacionAccionArea;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.helper.Parametro;
import controlmedidores.delegate.GestionDelegate;
import facturacion.delegate.DelegateFacturacion;
import helperWeb.HelperCadenas;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import mac.delegate.DelegateMAC;
import medicion.delegate.DelegateMedicion;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import org.springframework.stereotype.Service;
import sisgeco.seguridad.entity.TbSistema;
import to.TO_Grupo;
import to.TO_ServiciosFactibilidad;

/**
 *
 * @author pablojesus
 */
@Service
public class ServicioFiltroListas {

    private GestionDelegate delegateCM;
    private DelegateMedicion delegateMedicion;
    private DelegateCAS delegateCAS;
    private DelegateMAC delegateMAC;
    private DelegateCatastro delegateCAT;
    private DelegateFacturacion delegateFacturacion;
    private ServicioListas servicioListas;
    public DelegateMAC getDelegateMAC() {
        return delegateMAC;
    }

    public void setDelegateMAC(DelegateMAC delegateMAC) {
        this.delegateMAC = delegateMAC;
    }

    public GestionDelegate getDelegateCM() {
        return delegateCM;
    }

    public void setDelegateCM(GestionDelegate delegateCM) {
        this.delegateCM = delegateCM;
    }

    public void setDelegateMedicion(DelegateMedicion delegateMedicion) {
        this.delegateMedicion = delegateMedicion;
    }

    public DelegateMedicion getDelegateMedicion() {
        return delegateMedicion;
    }

    public DelegateCAS getDelegateCAS() {
        return delegateCAS;
    }

    public void setDelegateCAS(DelegateCAS delegateCAS) {
        this.delegateCAS = delegateCAS;
    }

    public DelegateCatastro getDelegateCAT() {
        return delegateCAT;
    }

    public void setDelegateCAT(DelegateCatastro delegateCAT) {
        this.delegateCAT = delegateCAT;
    }

    public DelegateFacturacion getDelegateFacturacion() {
        return delegateFacturacion;
    }

    public void setDelegateFacturacion(DelegateFacturacion delegateFacturacion) {
        this.delegateFacturacion = delegateFacturacion;
    }

    public ServicioListas getServicioListas() {
        return servicioListas;
    }

    public void setServicioListas(ServicioListas servicioListas) {
        this.servicioListas = servicioListas;
    }
    
    public String getVacio() {
        return new JSONArray().toString();
    }
    //lista de vias

    public String getVias(List<TbVia> tbds, Integer provincia, Integer distrito) {
        JSONArray array = new JSONArray();
        if (!tbds.isEmpty()) {
            List<TbObjetoTipo> listTipoVia = servicioListas.getListaTipoVia();
            Collections.sort(listTipoVia, new Comparator<TbObjetoTipo>(){
                @Override
                public int compare(TbObjetoTipo o1, TbObjetoTipo o2){
                    return Integer.parseInt(o1.getTbObjetoTipoPK().getIdObjetoTipo())-Integer.parseInt(o2.getTbObjetoTipoPK().getIdObjetoTipo());
                }
            });
            for (TbVia tbd : tbds) {
                if ((tbd.getTbDistrito().getTbDistritoPK().getIdProvincia() == provincia || provincia == 0)) {
                    if (tbd.getTbDistrito().getTbDistritoPK().getIdDistrito() == distrito || distrito == 0) {
                        JSONObject object = new JSONObject();
                        object.put("id", tbd.getNumVia());
                        object.put("descripcion", tbd.getDescripcionVia());
                        TbObjetoTipo tTipoVia = ServicioListas.obtenerTbObjetoTipo(listTipoVia, tbd.getIdTipoViaT());
                        object.put("tipo", tTipoVia!=null?tTipoVia.getAbreviatura():"SIN ABREV.");
                        array.add(object);
                    }
                }
            }
        }
        return array.toString();
    }

    public String getZonas(List<TbZona> tbds, Integer provincia, Integer distrito) {
        JSONArray array = new JSONArray();
        if (!tbds.isEmpty()) {
            List<TbObjetoTipo> listTiposZonas = servicioListas.getListaTipoZonas();
            Collections.sort(listTiposZonas, new Comparator<TbObjetoTipo>(){
                @Override
                public int compare(TbObjetoTipo o1, TbObjetoTipo o2){
                    return Integer.parseInt(o1.getTbObjetoTipoPK().getIdObjetoTipo())-Integer.parseInt(o2.getTbObjetoTipoPK().getIdObjetoTipo());
                }
            });
            for (TbZona tbd : tbds) {
                if ((tbd.getTbDistrito().getTbDistritoPK().getIdProvincia() == provincia || provincia == 0)) {
                    if (tbd.getTbDistrito().getTbDistritoPK().getIdDistrito() == distrito || distrito == 0) {
                        JSONObject object = new JSONObject();
                        object.put("id", tbd.getNumZona());
                        object.put("descripcion", tbd.getDescripcionZona());                        
                        TbObjetoTipo tTipoZona = ServicioListas.obtenerTbObjetoTipo(listTiposZonas, tbd.getIdTipoZonaT());
                        object.put("idTipo", tTipoZona!=null? tbd.getIdTipoZonaT(): null);
                        object.put("tipo", tTipoZona!=null?tTipoZona.getAbreviatura():"SIN ABREV.");
                        array.add(object);
                    }
                }
            }
        }
        return array.toString();
    }

    public String getLocalidades(List<TbDistrito> tbds, Integer provincia, Integer distrito) throws Exception {
        JSONArray array = new JSONArray();
        if (!tbds.isEmpty()) {
            for (TbDistrito tbd : tbds) {
                if ((tbd.getTbDistritoPK().getIdProvincia() == provincia || provincia == 0)) {
                    if (tbd.getTbDistritoPK().getIdDistrito() == distrito || distrito == 0) {
                        JSONObject object = new JSONObject();
                        TbLocalidad tbLocalidad = delegateCM.buscarLocalidad(tbd.getIdCorrLocalidad());
                        object.put("id", tbLocalidad.getIdCorrLocalidad());
                        object.put("descripcion", tbLocalidad.getDescripcionLocalidad());
                        array.add(object);
                    }
                }
            }
        }
        return array.toString();
    }

    public String getTipoZonas(List<TbObjetoTipo> tbds) {
        JSONArray array = new JSONArray();
        for (TbObjetoTipo tbd : tbds) {
            JSONObject object = new JSONObject();
            object.put("id", tbd.getAbreviatura());
            object.put("descripcion", tbd.getDescripcion());
            array.add(object);
        }
        return array.toString();
    }

    public String getSector(List<TbSectorComercial> tbds, Integer provincia, Integer distrito) {
        JSONArray array = new JSONArray();
        for (TbSectorComercial tbd : tbds) {
            if (tbd.getTbDistrito().getTbDistritoPK().getIdProvincia() == provincia && tbd.getTbDistrito().getTbDistritoPK().getIdDistrito() == distrito) {
                JSONObject object = new JSONObject();
                object.put("id", tbd.getTbSectorComercialPK().getIdSectorComercial());
                object.put("descripcion", tbd.getDescripcionSector());
                array.add(object);
            }
        }
        return array.toString();
    }

    public String getSectorDesague(Integer provincia, Integer distrito) {
        JSONArray jsona = new JSONArray();
        try {
            List<TbSectorDesague> sectorDesague = delegateCM.buscarTodosSectorDesague_ProvDis(provincia, distrito);
            for (TbSectorDesague tbSectorDesague : sectorDesague) {
                JSONObject jsono = new JSONObject();
                jsono.put("id", tbSectorDesague.getTbSectorDesaguePK().getNumSectorDesague());
                jsono.put("descripcion", tbSectorDesague.getDescripcion());
                jsona.add(jsono);
            }
        } catch (Exception e) {
        }

        return JSONSerializer.toJSON(jsona).toString();
    }

    public String getSectorAgua(Integer provincia, Integer distrito) {
        JSONArray jsona = new JSONArray();
        try {
            List<TbSectorAgua> sectorAgua = delegateCM.buscarTodosSectorAgua_ProvDis(provincia, distrito);
            java.util.Collections.sort(sectorAgua, new Comparator() {
                @Override
                public int compare(Object o1, Object o2) {
                    TbSectorAgua c1 = (TbSectorAgua) o1;
                    TbSectorAgua c2 = (TbSectorAgua) o2;
                    return c1.getTbSectorAguaPK().getNumSectorAgua() - c2.getTbSectorAguaPK().getNumSectorAgua();
                }
            });
            for (TbSectorAgua tbSectorAgua : sectorAgua) {
                JSONObject jsono = new JSONObject();
                jsono.put("id", tbSectorAgua.getTbSectorAguaPK().getNumSectorAgua());
                jsono.put("descripcion", tbSectorAgua.getDescripcion());
                jsona.add(jsono);
            }            
        } catch (Exception e) {
        }
        return JSONSerializer.toJSON(jsona).toString();
    }
    
    public String getSectorCalidadAgua(Integer idProvincia, Integer idDistrito) {
        JSONArray jsona = new JSONArray();
        try {
            List<TbSectorCalidadAgua> sectorCalidadAgua = delegateCAT.buscarSectorCalidadAgua(idProvincia, idDistrito);
            java.util.Collections.sort(sectorCalidadAgua, new Comparator() {
                @Override
                public int compare(Object o1, Object o2) {
                    TbSectorCalidadAgua c1 = (TbSectorCalidadAgua) o1;
                    TbSectorCalidadAgua c2 = (TbSectorCalidadAgua) o2;
                    return c1.getIdCorrSectorCalidadAgua() - c2.getIdCorrSectorCalidadAgua();
                }
            });
            for (TbSectorCalidadAgua tbSectorCalidadAgua : sectorCalidadAgua) {
                JSONObject jsono = new JSONObject();
                jsono.put("id", tbSectorCalidadAgua.getIdCorrSectorCalidadAgua());
                jsono.put("descripcion", tbSectorCalidadAgua.getDescripcion());
                jsona.add(jsono);
            }
        } catch (Exception e) {
        }
        return JSONSerializer.toJSON(jsona).toString();
    }

    public String getCiclo(List<TbCiclo> listaCiclo, Integer provincia, Integer distrito) {
        JSONArray jsona = new JSONArray();
        for (TbCiclo tbCiclo : listaCiclo) {
            if (tbCiclo.getTbCicloPK().getIdProvinciaCiclo() == provincia && tbCiclo.getTbCicloPK().getIdDistritoCiclo() == distrito) {
                JSONObject jsono = new JSONObject();
                jsono.put("id", tbCiclo.getTbCicloPK().getIdCiclo());
                jsono.put("descripcion", tbCiclo.getDescripcion());
                jsona.add(jsono);
            }
        }
        return jsona.toString();
    }

    public String getClaseUnidUso(List<TbObjetoTipo> lista, String idClaseUnidUso) {
        JSONObject jsono = new JSONObject();
        for (TbObjetoTipo tbObjTipo : lista) {
            if (tbObjTipo.getTbObjetoTipoPK().getIdObjetoTipo().equals(idClaseUnidUso)) {
                jsono.put("id", tbObjTipo.getTbObjetoTipoPK().getIdObjetoTipo());
                jsono.put("descripcion", tbObjTipo.getDescripcion());
            }
        }
        return jsono.toString();
    }

    public String getListaConsumoUU(List<TbObjetoTipo> lista) {
        JSONArray jsona = null;
        jsona = new JSONArray();
        for (TbObjetoTipo tbObjTipo : lista) {
            //Solo tipo de Consumo Medido y Asignado
            String idObjetoTipo = tbObjTipo.getTbObjetoTipoPK().getIdObjetoTipo();
            if (idObjetoTipo.equals(Parametro.IdTipoConsumo_MEDIDO.getVal()) || idObjetoTipo.equals(Parametro.IdTipoConsumo_ASIGNADO.getVal())) {
                JSONObject jsono = new JSONObject();
                jsono.put("id", idObjetoTipo);
                jsono.put("descripcion", tbObjTipo.getDescripcion());
                jsona.add(jsono);
            }
        }
        return JSONSerializer.toJSON(jsona).toString();
    }

    public String getGrupos(Integer idProvincia, Integer idDistrito) {
        List<TO_Grupo> grupos = null;
        JSONArray jsona = null;
        try {
            grupos = delegateMedicion.listarTbGrupoByProvinciaDistrito(idProvincia, idDistrito);
            jsona = new JSONArray();
            for (TO_Grupo grupo : grupos) {
                JSONObject jsono = new JSONObject();
                jsono.put("id", grupo.getNumgrupo());
                jsono.put("descripcion", grupo.getDescripciongrupo());
                jsona.add(jsono);
            }
            return JSONSerializer.toJSON(jsona).toString();
        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
    }

    public String getListaSistemasCAS() {
        try {
            List<TbSistema> listaSistemas = delegateCAS.getListaSistemas();
            JSONArray jsona = null;
            if (listaSistemas != null) {
                jsona = new JSONArray();
                for (TbSistema tbSistema : listaSistemas) {
                    JSONObject jsono = new JSONObject();
                    jsono.put("id", tbSistema.getNumSistema());
                    jsono.put("descripcion", tbSistema.getNombreSistema());
                    jsona.add(jsono);
                }
                return JSONSerializer.toJSON(jsona).toString();
            } else {
                return "ERROR: null";
            }
        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
    }

    public String getListaAccionesOcurrenciaCAS(int codSistema) {
        try {
            List<TbTipoClasificacionAccionArea> tipoAccionBySistemaIndividuales = delegateCAS.getTipoAccionBySistemaIndividuales(codSistema);
            JSONArray jsona = null;
            if (tipoAccionBySistemaIndividuales != null) {
                jsona = new JSONArray();
                for (TbTipoClasificacionAccionArea accionArea : tipoAccionBySistemaIndividuales) {
                    JSONObject jsono = new JSONObject();
                    jsono.put("id", accionArea.getTbTipoClasificacionAccionAreaPK().getCodTipoAccion());
                    jsono.put("idSis", accionArea.getTbTipoClasificacionAccionAreaPK().getIdAreaT());
                    jsono.put("idClas", accionArea.getTbTipoClasificacionAccionAreaPK().getIdClasificacionAccionT());
                    jsono.put("descripcion", HelperCadenas.convierteComillasQuotHtml(accionArea.getTbTipoAccion().getDescripcionAccion()));
                    jsono.put("req_sumi", accionArea.getTbTipoAccion().getFlagRequiereSuministro());
                    jsona.add(jsono);
                }
                return JSONSerializer.toJSON(jsona).toString();
            } else {
                return "ERROR: null";
            }
        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
    }
    
    public String buscarObservacionesLecturaMedicion() {
        try {
            List<TbMedicionCodigos> lista = this.delegateMedicion.buscarObservacionesLecturaMedicion();
            JSONArray jsona = null;
            if (lista != null) {
                jsona = new JSONArray();
                for (TbMedicionCodigos tbMedicionCodigos : lista) {
                    JSONObject jsono = new JSONObject();
                    jsono.put("id", tbMedicionCodigos.getId());
                    jsono.put("descripcion", tbMedicionCodigos.getDescripcion());
                    jsona.add(jsono);
                }
                return JSONSerializer.toJSON(jsona).toString();
            } else {
                return "ERROR: null";
            }
        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
    }
    
    public String buscarImpedimentosLecturaMedicion() {
        try {
            List<TbMedicionCodigos> lista = this.delegateMedicion.buscarImpedimentosLecturaMedicion();
            JSONArray jsona = null;
            if (lista != null) {
                jsona = new JSONArray();
                for (TbMedicionCodigos tbMedicionCodigos : lista) {
                    JSONObject jsono = new JSONObject();
                    jsono.put("id", tbMedicionCodigos.getId());
                    jsono.put("descripcion", tbMedicionCodigos.getDescripcion());
                    jsona.add(jsono);
                }
                return JSONSerializer.toJSON(jsona).toString();
            } else {
                return "ERROR: null";
            }
        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
    }

    public String getServicios() {
        List<TbServicio> servicios = null;
        JSONArray jsona = null;
        try {
            servicios = delegateMAC.buscarServicios();
            jsona = new JSONArray();
            for (TbServicio tbServicio : servicios) {
                JSONObject jsono = new JSONObject();
                jsono.put("id", tbServicio.getNumServicio());
                jsono.put("descripcion", tbServicio.getDescripcion());
                jsono.put("pago", tbServicio.getFlagPago());
                jsono.put("precio", tbServicio.getPrecio());
                jsono.put("area", tbServicio.getIdAreaReponsableT());
                jsono.put("tserv", tbServicio.getIdTipoServicioT());
                jsono.put("cliente", tbServicio.getIdTipoClienteT());
                jsono.put("tiempo", tbServicio.getTiempoAtencion());
                jsono.put("grupo", tbServicio.getGrupoCompatible());
                jsono.put("fact", tbServicio.getGeneraFactibilidad());
                jsona.add(jsono);
            }
            return JSONSerializer.toJSON(jsona).toString();
        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
    }

    public String getServicios_filtradoFactibilidad(TbFactibilidad factibilidad) throws Exception {
//        List<TbServicio> servicios = null;
        JSONObject json = new JSONObject();
        try {
            //            servicios = delegateMAC.buscarServicios_filtroFactibilidad(factibilidad);
            TO_ServiciosFactibilidad tosf = delegateMAC.buscarServiciosFactibilidad(factibilidad);
            List<TbServicio> listaServiciosAgua = tosf.getListaServiciosAgua();
            List<TbServicio> listaServiciosDesague = tosf.getListaServiciosDesague();
            JSONArray jsona = new JSONArray();
            for (TbServicio tbServicio : listaServiciosAgua) {
                JSONObject jsono = convertirTbServicioAJSON(tbServicio);
                jsona.add(jsono);
            }
            JSONArray jsond = new JSONArray();
            for (TbServicio tbServicio : listaServiciosDesague) {
                JSONObject jsono = convertirTbServicioAJSON(tbServicio);
                jsond.add(jsono);
            }
            json.put("listaServicioAgua", jsona);
            json.put("listaServicioDesague", jsond);
        } catch (Exception e) {

            throw e;

        }
        return JSONSerializer.toJSON(json).toString();
    }

    private JSONObject convertirTbServicioAJSON(TbServicio tbServicio) {
        JSONObject jsono = new JSONObject();
        jsono.put("id", tbServicio.getNumServicio());
        jsono.put("descripcion", tbServicio.getDescripcion());
        jsono.put("pago", tbServicio.getFlagPago());
        jsono.put("precio", tbServicio.getPrecio());
        jsono.put("area", tbServicio.getIdAreaReponsableT());
        jsono.put("tserv", tbServicio.getIdTipoServicioT());
        jsono.put("cliente", tbServicio.getIdTipoClienteT());
        jsono.put("tiempo", tbServicio.getTiempoAtencion());
        jsono.put("grupo", tbServicio.getGrupoCompatible());
        jsono.put("fact", tbServicio.getGeneraFactibilidad());
        jsono.put("unidad", Parametro.getUnidadMedida(tbServicio.getIdUnidadMedidaT()).getAbreviatura());
        jsono.put("idUnidad", tbServicio.getIdUnidadMedidaT());
        jsono.put("idClasAct", tbServicio.getIdClaseActividadT());
        return jsono;
    }

    public String getRutasLecturas(int idProvincia, int idDistrito) {
        List<TbRutaLectura> lista = new ArrayList<TbRutaLectura>();
        JSONArray jsona = null;
        try {
            lista = delegateCAT.buscaRutaLectura(idProvincia, idDistrito);
            jsona = new JSONArray();
            for (TbRutaLectura rutaLectura : lista) {
                JSONObject jsono = new JSONObject();
                jsono.put("id", rutaLectura.getNumCorrRutaLectura());
                jsono.put("descripcion", rutaLectura.getDescripcion());
                jsona.add(jsono);
            }
            return JSONSerializer.toJSON(jsona).toString();
        } catch (Exception ex) {
            return "ERROR: " + ex.getMessage();
        }
    }

    public String getAmbitosTarifarios() throws RuntimeException {
        List<TbAmbitoTarifario> list = null;
        JSONArray jsona = null;
        list = delegateFacturacion.obtenerTodosAmbitosTarifarios();
        jsona = new JSONArray();
        for (TbAmbitoTarifario tbAmbitoTarifario : list) {
            JSONObject jsono = new JSONObject();
            jsono.put("id", tbAmbitoTarifario.getIdAmbitoTarifario());
            jsono.put("descripcion", tbAmbitoTarifario.getDescripcion());
            jsona.add(jsono);
        }
        return JSONSerializer.toJSON(jsona).toString();
    }

    public String getCategoriasDisponiblesParaTarifas(Long idAmbitoTarifario) throws RuntimeException {
        List<TbCategoria> list = null;
        JSONArray jsona = null;
        list = delegateFacturacion.obtenerCategoriasDisponiblesParaTarifas(idAmbitoTarifario);
        if (list == null) {
            return null;
        }
        jsona = new JSONArray();
        for (TbCategoria tbCategoria : list) {
            JSONObject jsono = new JSONObject();
            jsono.put("id", tbCategoria.getIdCorrCategoria());
            jsono.put("descripcion", tbCategoria.getDescripcionCategoria());
            jsona.add(jsono);
        }
        return JSONSerializer.toJSON(jsona).toString();
    }
    public void asignarAbreviaturaTipoZona(List<TbZona> listaZonas,List<TbObjetoTipo> listaTipoZona){
        if(listaZonas != null && !listaZonas.isEmpty()){
            for(TbZona tbZona : listaZonas){
                for(TbObjetoTipo tipoZona : listaTipoZona){
                    if(tbZona.getIdTipoZonaT().compareTo(tipoZona.getTbObjetoTipoPK().getIdObjetoTipo())== 0){
                        tbZona.setAbreviaturaTipoZona(tipoZona.getAbreviatura());
                        break;
                    }
                }
            }
        }
    }
    public void asignarAbreviaturaTipoVia(List<TbVia> listaVias, List<TbObjetoTipo> listaTipoVia){
        if(listaVias != null && !listaVias.isEmpty()){
            for(TbVia tbVia : listaVias){
                for(TbObjetoTipo tipoVia : listaTipoVia){
                    if(tbVia.getIdTipoViaT().compareTo(tipoVia.getTbObjetoTipoPK().getIdObjetoTipo())== 0){
                        tbVia.setAbreviaturaTipoVia(tipoVia.getAbreviatura());
                        break;
                    }
                }
            }
        }
    }
}
