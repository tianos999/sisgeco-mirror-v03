/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

import comercial.entity.TbCiclo;
import comercial.entity.TbCicloMedicion;
import comercial.entity.TbGrupo;
import comercial.entity.TbMarca;
import comercial.entity.TbModeloMarca;
import comercial.entity.TbPruebaContrastacion;
import helperWeb.HelperCadenas;
import helperWeb.Utiles_Hora_Cliente;
import java.util.ArrayList;
import java.util.List;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import to.TO_CicloMedicion;

/**
 *
 * @author USUARIO
 */
public class SeudoTO {

    public SeudoTO() {
    }

    public static JSONObject pruebaContrSTO(TbPruebaContrastacion tbPruebaContrastacion) {
        JSONObject obj = new JSONObject();
        try {
            obj.element("nro_prueba", tbPruebaContrastacion.getNumPrueba());
            obj.element("cliente", tbPruebaContrastacion.getNombre());
            obj.element("numMovPC", tbPruebaContrastacion.getTbMovimientoMedidor() == null ? " " : tbPruebaContrastacion.getTbMovimientoMedidor().getNumMovimiento());
            
            obj.element("fecha", tbPruebaContrastacion.getFecha() == null ? " " : new Fecha(tbPruebaContrastacion.getFecha()).getFecha());
            obj.element("hora_inic", Utiles_Hora_Cliente.parseToCliente(tbPruebaContrastacion.getHoraInicio()));
            obj.element("hora_fin", Utiles_Hora_Cliente.parseToCliente(tbPruebaContrastacion.getHoraFin()));
            obj.element("vol_inic", tbPruebaContrastacion.getVolumenInicio());
            obj.element("vol_fin", tbPruebaContrastacion.getVolumenFinal());
            obj.element("operador", tbPruebaContrastacion.getIdOperador());
            obj.element("chk_segunda_prueba", tbPruebaContrastacion.isFlagSegundaPrueba());

            obj.element("txtP1", tbPruebaContrastacion.getValorCaudalPer());
            obj.element("txtT1", tbPruebaContrastacion.getValorCaudalTran());
            obj.element("txtM1", tbPruebaContrastacion.getValorCaudalMin());

            obj.element("txtP2", tbPruebaContrastacion.getPresionPer());
            obj.element("txtT2", tbPruebaContrastacion.getPresionTran());
            obj.element("txtM2", tbPruebaContrastacion.getPresionMin());

            obj.element("txtP3", tbPruebaContrastacion.getTemperaturaPer());
            obj.element("txtT3", tbPruebaContrastacion.getTemperaturaTran());
            obj.element("txtM3", tbPruebaContrastacion.getTemperaturaMin());

            obj.element("txtP4", tbPruebaContrastacion.getVolumenPatronPer());
            obj.element("txtT4", tbPruebaContrastacion.getVolumenPatronTran());
            obj.element("txtM4", tbPruebaContrastacion.getVolumenPatronMin());

            obj.element("txtP5", tbPruebaContrastacion.getLecInicialPer());
            obj.element("txtT5", tbPruebaContrastacion.getLecInicialTran());
            obj.element("txtM5", tbPruebaContrastacion.getLecInicialMin());

            obj.element("txtP6", tbPruebaContrastacion.getLecFinalPer());
            obj.element("txtT6", tbPruebaContrastacion.getLecFinalTran());
            obj.element("txtM6", tbPruebaContrastacion.getLecFinalMin());

            obj.element("txtP7", tbPruebaContrastacion.getDiferenciaPer());
            obj.element("txtT7", tbPruebaContrastacion.getDiferenciaTran());
            obj.element("txtM7", tbPruebaContrastacion.getDiferenciaMin());

            obj.element("txtP8", tbPruebaContrastacion.getErrorRelativoPer());
            obj.element("txtT8", tbPruebaContrastacion.getErrorRelativoTran());
            obj.element("txtM8", tbPruebaContrastacion.getErrorRelativoMin());

            obj.element("txtP9", tbPruebaContrastacion.getErrorPermisiblePer());
            obj.element("txtT9", tbPruebaContrastacion.getErrorPermisibleTran());
            obj.element("txtM9", tbPruebaContrastacion.getErrorPermisibleMin());

            obj.element("txtObs", tbPruebaContrastacion.getObservacion());
            obj.element("cmbResultado", tbPruebaContrastacion.getIdResultadoT());
            obj.element("cmbResultadoEnabled", "disabled");
            obj.element("cmbMapre", tbPruebaContrastacion.getIdMapreT());

            obj.element("cmbLugarCtratc", tbPruebaContrastacion.getTbLugarContrastacion() == null ? " " : tbPruebaContrastacion.getTbLugarContrastacion().getIdLugarContras());
            obj.element("cmbMacro", tbPruebaContrastacion.getIdMacoT());
            obj.element("flag_manipulado", tbPruebaContrastacion.getFlagManipulado());
            obj.element("fec_movimiento", tbPruebaContrastacion.getTbMovimientoMedidor().getFecha() == null ? " " : new Fecha(tbPruebaContrastacion.getTbMovimientoMedidor().getFecha()).getFecha());
        } catch (Exception e) {
            
        }
        
        return obj;
    }

    public static JSONArray getListaMarcas(List<TbMarca> lista) {
        JSONArray cuerpo = new JSONArray();
        for (int i = 0; i < lista.size(); i++) {
            JSONObject o = new JSONObject();
            o.element("idMarca", lista.get(i).getIdMarca());
            o.element("id", lista.get(i).getIdMarca());
            o.element("descripcion", lista.get(i).getDescripcion());
            cuerpo.add(o);
        }
        return cuerpo;
    }

    public static JSONArray getListaModelos(List<TbModeloMarca> lista) {
        JSONArray cuerpo = new JSONArray();
        for (int i = 0; i < lista.size(); i++) {
            JSONObject o = new JSONObject();
            o.element("idModelo", lista.get(i).getTbModeloMarcaPK().getIdModelo());
            o.element("id", lista.get(i).getTbModeloMarcaPK().getIdModelo());
            o.element("descripcion", lista.get(i).getDescripcion() != null ? lista.get(i).getDescripcion().replaceAll("\"", "\\\"") : "");
            cuerpo.add(o);
        }

        return cuerpo;

    }

    public static JSONArray getListaCiclos(List<TbCiclo> lista) {
        JSONObject obj = null;
        JSONArray cuerpo = new JSONArray();
        for (int i = 0; i < lista.size(); i++) {
            JSONObject o = new JSONObject();
            o.element("idCiclo", lista.get(i).getTbCicloPK().getIdCiclo());
            o.element("idProvincia", lista.get(i).getTbCicloPK().getIdProvinciaCiclo());
            o.element("idDistrito", lista.get(i).getTbCicloPK().getIdDistritoCiclo());
            o.element("Lugar", lista.get(i).getTbDistrito().getTbProvincia().getDescripcionProvincia() + "-" + lista.get(i).getTbDistrito().getDescripcionDistrito());
            o.element("descripcion", lista.get(i).getDescripcion());
            cuerpo.add(o);
        }

        return cuerpo;

    }

    public static List<TO_CicloMedicion> getListaCiclosMedicion(List<TbCicloMedicion> lista,int id_provincia_user,int id_distrito_user) {
        List<TO_CicloMedicion> listaSend = new ArrayList(1);
        for (TbCicloMedicion temp: lista) {
            TO_CicloMedicion o = new TO_CicloMedicion();
            o.setIdCiclo(temp.getTbCicloMedicionPK().getIdCiclo());
            o.setIdProvincia(temp.getTbCicloMedicionPK().getIdProvinciaCiclo());
            o.setIdDistrito(temp.getTbCicloMedicionPK().getIdDistritoCiclo());
            o.setMes(temp.getTbCicloMedicionPK().getIdPeriodoMes());
            o.setAnio(temp.getTbCicloMedicionPK().getIdDistritoCiclo());
            o.setDescripcion(temp.getTbCiclo().getDescripcion());
            o.setPeriodo(String.valueOf(temp.getTbCicloMedicionPK().getIdPeriodoMes()).length() == 1 ? "0" + String.valueOf(temp.getTbCicloMedicionPK().getIdPeriodoMes()) + "/" + temp.getTbCicloMedicionPK().getIdPeriodoAnio() : String.valueOf(temp.getTbCicloMedicionPK().getIdPeriodoMes()) + "/" + temp.getTbCicloMedicionPK().getIdPeriodoAnio());
            o.setLugar(temp.getTbCiclo().getTbDistrito().getTbProvincia().getDescripcionProvincia() + "-" + temp.getTbCiclo().getTbDistrito().getDescripcionDistrito());
            o.setFechaApertura(temp.getFecApertura() != null ? new Fecha(temp.getFecApertura()).getFecha() : "");
            o.setFechaCierre(temp.getFecCierre() != null ? new Fecha(temp.getFecCierre()).getFecha() : "");
            o.setNumCriticas(temp.getNroCriticas() != null ? temp.getNroCriticas() : 0);
            o.setNumAtipicas(temp.getNroAtipicas() != null ? temp.getNroAtipicas() : 0);
            o.setNumCriticasLevantadas(temp.getNroCritLevantadas() != null ? temp.getNroCritLevantadas() : 0);
            o.setNumAtipicasLevantadas(temp.getNroAtipLevantadas() != null ? temp.getNroAtipLevantadas() : 0);
            o.setFlagCierre(temp.getFlagCierre() != null ? temp.getFlagCierre() : false);
            o.setIdCicloMediCompleto(o.getIdProvincia()+"-"+o.getIdDistrito()+"-"+o.getIdCiclo());
            if(id_provincia_user==0){                
                listaSend.add(o);
            }else{
                if(id_distrito_user==0){
                    if(id_provincia_user==o.getIdProvincia()){
                        listaSend.add(o);
                    }                        
                }
                else if(id_provincia_user==o.getIdProvincia()&&id_distrito_user==o.getIdDistrito()){
                        listaSend.add(o);                    
                }
            }            
        }
        return listaSend;
    }

    public static JSONArray getListaGrupos(List<TbGrupo> lista) {
        JSONObject obj = null;
        JSONArray cuerpo = new JSONArray();
        for (int i = 0; i < lista.size(); i++) {
            JSONObject o = new JSONObject();
            o.element("numGrupo", lista.get(i).getNumGrupo());
            o.element("id", lista.get(i).getNumGrupo());
            o.element("descripcion", HelperCadenas.convierteComillasQuotHtml(lista.get(i).getDescripcionGrupo()));
            o.element("idGrupoAntes", lista.get(i).getNumGrupoAntes());       
            cuerpo.add(o);
        }
        return cuerpo;
    }
    
}
