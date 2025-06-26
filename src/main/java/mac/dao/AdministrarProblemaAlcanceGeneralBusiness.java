/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.dao;

import java.text.SimpleDateFormat;

import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;

import comercial.dao.entity.TbProblemaFacadeLocal;
import comercial.entity.TbDistrito;
import comercial.entity.TbProblema;
import comercial.entity.TbProvincia;
import comercial.entity.TbZonal;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import gerencial.dao.AdministrarTablasDAOLocal;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import servicio.ServicioListas;

/**
 *
 * @author Luis Gabriel
 */
public class AdministrarProblemaAlcanceGeneralBusiness {

    @Autowired
    private TbProblemaFacadeLocal tbProblemaFacadeLocal;
    @Autowired
    private ServicioListas servicioListas;
    @Autowired
    private AdministrarTablasDAOLocal administrarTablasDAOLocal; 

    public String buscarDatosProblemaParaInspeccion(Long numProblema) throws Exception {

        Session s = null;
        String data = "";
        JSONArray listado = new JSONArray();
        TbProblema tbProblema = null;
        try {
            s = Sesion.getSesionComercial();
            JSONObject jsono = new JSONObject();
            tbProblema = tbProblemaFacadeLocal.find(s, numProblema);
            if (tbProblema == null) {
                jsono.put("id_mensaje", "0");
                jsono.put("mensajeProblema", "PROBLEMA NO EXISTE");
            } else if (!tbProblema.getTbTipoReclamoProblema().getIdTipoProblemaT().equals(Parametro.IdTipoProblema_GENERAL_OPERACIONAL.getInt() + "")) {
                jsono.put("id_mensaje", "2");
                jsono.put("mensajeProblema", "EL PROBLEMA NÚMERO " + numProblema + " NO ES PROBLEMA OPERACIONAL DE ALCANCE GENERAL");
            } else {
                jsono.put("id_mensaje", "1");
                jsono.put("mensajeProblema", "PROBLEMA OPERACIONAL DE ALCANCE GENERAL ENCONTRADO");
                jsono.put("idProblema", tbProblema.getIdCorrTbProblemas());
                jsono.put("numInscripcion", tbProblema.getTbSuministro().getNumInscripcion());
                jsono.put("fechaProblema", new SimpleDateFormat("dd/MM/yyyy").format(tbProblema.getFecha()) + "   " + new SimpleDateFormat("hh:mm aa").format(tbProblema.getHora()));
//                jsono.put("horaProblemas", tbProblema.getHora().toString());
                jsono.put("solicitante", tbProblema.getTbProblemaSolicitante().getDocumentoIdentidad() + " - " + tbProblema.getTbProblemaSolicitante().getApPaterno() + " " + tbProblema.getTbProblemaSolicitante().getApMaterno() + ", " + tbProblema.getTbProblemaSolicitante().getNombres());
                jsono.put("direccion", tbProblema.getTbSuministro().getDireccionTitularSuministro());
                jsono.put("titular", tbProblema.getTbSuministro().getNombreTitularSuministro());
                jsono.put("tipoProblema", tbProblema.getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema() + " - " + tbProblema.getTbTipoReclamoProblema().getAbreviaturaSunass() + " - " + tbProblema.getTbTipoReclamoProblema().getDescripcion());
                TbProvincia tbProvincia = servicioListas.buscarProvincia(tbProblema.getTbSuministro().getIdProvincia());
                TbDistrito tbDistrito = servicioListas.buscarDistrito(tbProblema.getTbSuministro().getIdProvincia(), tbProblema.getTbSuministro().getIdDistrito());
                TbZonal tbZonal = administrarTablasDAOLocal.buscarTbZonal(s, tbDistrito.getIdCorrZonal());
                jsono.put("zonal", tbZonal.getDescripcionZonal());
                jsono.put("provincia", tbProvincia.getDescripcionProvincia());
                jsono.put("distrito", tbDistrito.getDescripcionDistrito());
                jsono.put("descripcionProblema", tbProblema.getDescripcionProblema());
            }

            listado.add(jsono);
            //evaluarSiProblemaGeneraReclamo(s, tbProblema);
            //dataSuministroProblema = generarDatosProblemaParaRegistrarReclamo(s, tbProblema);
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

        return JSONSerializer.toJSON(listado).toString();
    }
}
