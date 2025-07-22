/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package contabilidad.business;

import comercial.entity.TbDepositosComercialesVouchersTarjetas;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import contabilidad.dao.ContabilidadDAO;
import helper.Fecha;
import java.util.Date;
import java.util.List;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import org.hibernate.Session;
import org.hibernate.transform.Transformers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import seguridad.servicios.ServicioUsuario;
import to.TO_DepositoComercialesVoucherTarjetas;
import to.TO_RecibosMastercardDepositosComerciales;
import to.TO_Respuesta;

/**
 *
 * @author Luis Gabriel
 */
@Repository
public class ContabilidadBusiness {

    @Autowired
    private ServicioUsuario servicioUsuario;

    public ContabilidadBusiness() {
    }

    //calcula la suma de la recaudacion_diaria y recaudaciondiaria_sustento en una fecha especifica, ordenando por localidad
    public TO_Respuesta buscarMontoTarjetas(String fecha) {
        Session s = null;
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            s = Sesion.getSesionComercial();
            List<TO_DepositoComercialesVoucherTarjetas> listaBD = s.createNativeQuery("SELECT * FROM sp_cob_montostarjetas(?)")
				.setParameter(0, new Fecha(fecha).getDate())
				.setResultTransformer(Transformers.aliasToBean(TO_DepositoComercialesVoucherTarjetas.class))
				.list();
            
            JSONArray array = new JSONArray();
            
            if (!listaBD.isEmpty()) {
                for (TO_DepositoComercialesVoucherTarjetas o : listaBD) {
                    JSONObject jsono = new JSONObject();

                    Fecha fecha_nueva = new Fecha(o.getFecha(), Fecha.DATE_FORMAT_DEFAULT);
                    jsono.put("fecha", fecha_nueva.getFecha());
                    jsono.put("idDescLocalidad", o.getIdLocalidad() + " - " + o.getLocalidad());
                    jsono.put("idLocalidad", o.getIdLocalidad());
                    jsono.put("localidad", o.getLocalidad());
                    jsono.put("idTipoPago", o.getIdTipoPagoRecibo());
                    jsono.put("tipoPago", o.getTarjeta());
                    jsono.put("monto", o.getMontoTarjetaSisgeco());
                    jsono.put("agregado", o.getAgregado());
                    jsono.put("idGrupo", o.getIdGrupo());
                    jsono.put("descGrupo", o.getDescGrupo());

                    array.add(jsono);
                }
                rpta.setData(array.toString());
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("Listado de montos de tarjetas");
            } else {
                rpta.setData("");
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("No se encontraron montos de tarjetas");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }
    
    public TO_Respuesta buscarMontosRedDigital(String fecha) {
        Session s = null;
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            s = Sesion.getSesionComercial();
            List<TO_DepositoComercialesVoucherTarjetas> listaBD = s.createNativeQuery("SELECT * FROM sp_cob_montos_reddigital(?)")
	            .setParameter(0, new Fecha(fecha).getDate())
	            .setResultTransformer(Transformers.aliasToBean(TO_DepositoComercialesVoucherTarjetas.class))
	            .list();
            
            JSONArray array = new JSONArray();
            if (!listaBD.isEmpty()) {
                for (TO_DepositoComercialesVoucherTarjetas o : listaBD) {
                    JSONObject jsono = new JSONObject();

                    Fecha fecha_nueva = new Fecha(o.getFecha(), Fecha.DATE_FORMAT_DEFAULT);
                    jsono.put("fecha", fecha_nueva.getFecha());
                    jsono.put("idDescLocalidad", o.getIdLocalidad() + " - " + o.getLocalidad());
                    jsono.put("idLocalidad", o.getIdLocalidad());
                    jsono.put("localidad", o.getLocalidad());
                    jsono.put("idTipoPago", o.getIdTipoPagoRecibo());
                    jsono.put("tipoPago", o.getTarjeta());
                    jsono.put("monto", o.getMontoTarjetaSisgeco());
                    jsono.put("agregado", o.getAgregado());
                    jsono.put("idGrupo", o.getIdGrupo());
                    jsono.put("descGrupo", o.getDescGrupo());
                    array.add(jsono);
                }
                rpta.setData(array.toString());
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("LISTADO DE MONTOS RED DIGITAL");
            } else {
                rpta.setData("");
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTRARON MONTOS DE RED DIGITAL");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }
    
    public TO_Respuesta buscarMontosScotiabank(String fecha) {
        Session s = null;
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            s = Sesion.getSesionComercial();
            List<TO_DepositoComercialesVoucherTarjetas> listaBD = s.createNativeQuery("SELECT * FROM sp_cob_montos_scotiabank(?)")
                    .setParameter(0, new Fecha(fecha).getDate())
                    .setResultTransformer(Transformers.aliasToBean(TO_DepositoComercialesVoucherTarjetas.class))
                    .list();
            JSONArray array = new JSONArray();
            if (!listaBD.isEmpty()) {
                for (TO_DepositoComercialesVoucherTarjetas o : listaBD) {
                    JSONObject jsono = new JSONObject();

                    Fecha fecha_nueva = new Fecha(o.getFecha(), Fecha.DATE_FORMAT_DEFAULT);
                    jsono.put("fecha", fecha_nueva.getFecha());
                    jsono.put("idDescLocalidad", o.getIdLocalidad() + " - " + o.getLocalidad());
                    jsono.put("idLocalidad", o.getIdLocalidad());
                    jsono.put("localidad", o.getLocalidad());
                    jsono.put("idTipoPago", o.getIdTipoPagoRecibo());
                    jsono.put("tipoPago", o.getTarjeta());
                    jsono.put("monto", o.getMontoTarjetaSisgeco());
                    jsono.put("agregado", o.getAgregado());
                    jsono.put("idGrupo", o.getIdGrupo());
                    jsono.put("descGrupo", o.getDescGrupo());
                    array.add(jsono);
                }
                rpta.setData(array.toString());
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("LISTADO DE MONTOS SCOTIABANK");
            } else {
                rpta.setData("");
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTRARON MONTOS DE SCOTIABANK");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    //guarda en tb_depositos_comerciales_vouchers_tarjetas para visa y mastercard
    public TO_Respuesta guardarMontoTarjetas(TbDepositosComercialesVouchersTarjetas tbDepositosComercialesVouchersTarjetas) {
        Session s = null;
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            s = Sesion.getSesionComercial();

            tbDepositosComercialesVouchersTarjetas.setFechaRegistro(new Fecha().getDate());
            tbDepositosComercialesVouchersTarjetas.setIdUsuarioRegistro(servicioUsuario.getUsuario().getIdUsuario());
            tbDepositosComercialesVouchersTarjetas.setNombresUsuarioRegistro(servicioUsuario.getUsuario().getNombreCalculado());

            s.persist(tbDepositosComercialesVouchersTarjetas);
            s.flush();
            Boolean existe = (Boolean) s.createNativeQuery("SELECT * FROM f_existe_depositotarjeta(?,?,?,?)")
                    .setParameter(0, tbDepositosComercialesVouchersTarjetas.getFecha())
                    .setParameter(1, tbDepositosComercialesVouchersTarjetas.getIdCorrLocalidad())
                    .setParameter(2, tbDepositosComercialesVouchersTarjetas.getIdCorrTipoPagoRecibo())
                    .setParameter(3, tbDepositosComercialesVouchersTarjetas.getIdGrupoRecaudadorT())
                    .uniqueResult();
            if (existe) {

                Integer actualizaRecaudacionDiario = actualizarIdCorrDepositoTarjetaRecaudacionDiario(s, tbDepositosComercialesVouchersTarjetas.getFecha(), tbDepositosComercialesVouchersTarjetas.getIdCorrLocalidad(), tbDepositosComercialesVouchersTarjetas.getIdCorrTipoPagoRecibo(), tbDepositosComercialesVouchersTarjetas.getIdCorrDepositosComercialesVoucherTarjetas(), tbDepositosComercialesVouchersTarjetas.getIdTarjetaAdicionalT(),tbDepositosComercialesVouchersTarjetas.getIdGrupoRecaudadorT());
                Integer actualizaRecaudacionDiarioSustento = actualizarIdCorrDepositoTarjetaRecaudacionDiarioSustento(s, tbDepositosComercialesVouchersTarjetas.getFecha(), tbDepositosComercialesVouchersTarjetas.getIdCorrLocalidad(), tbDepositosComercialesVouchersTarjetas.getIdCorrTipoPagoRecibo(), tbDepositosComercialesVouchersTarjetas.getIdCorrDepositosComercialesVoucherTarjetas(), tbDepositosComercialesVouchersTarjetas.getIdTarjetaAdicionalT(),tbDepositosComercialesVouchersTarjetas.getIdGrupoRecaudadorT());
                rpta.setData(existe.toString());
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("");
            } else {
                rpta.setData(existe.toString());
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("Error al momento de guardar");
            }

        } catch (Exception e) {
            /* if (tx != null) {
             tx.rollback();
             }
             //            System.out.println("*******???:"+e.getMessage());*/
            e.printStackTrace();
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    //eliminar de tb_depositos_comerciales_vaucher_tarjetas el elemento enviado
    public TO_Respuesta eliminarMontoTarjetas(TbDepositosComercialesVouchersTarjetas tbDepositosComercialesVouchersTarjetas, List<TbDepositosComercialesVouchersTarjetas> listaTarjetasAdicionales) {
        Session s = null;
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Date fecha = tbDepositosComercialesVouchersTarjetas.getFecha();
            Long idLocalidad = tbDepositosComercialesVouchersTarjetas.getIdCorrLocalidad();
            Long idTipoPago = tbDepositosComercialesVouchersTarjetas.getIdCorrTipoPagoRecibo();
            Integer idGrupo = tbDepositosComercialesVouchersTarjetas.getIdGrupoRecaudadorT();

            s = Sesion.getSesionComercial();
            s.delete(tbDepositosComercialesVouchersTarjetas);
            s.flush();
            
            for (TbDepositosComercialesVouchersTarjetas adicional : listaTarjetasAdicionales) {
                if (adicional != null) {
                    s.delete(adicional);
                    s.flush();
                }
            }

            Boolean existe = (Boolean) s.createNativeQuery("SELECT * FROM f_existe_depositotarjeta(?,?,?,?)")
                    .setParameter(0, fecha)
                    .setParameter(1, idLocalidad)
                    .setParameter(2, idTipoPago)
                    .setParameter(3, idGrupo)
                    .uniqueResult();
            if (!existe) {
                Integer actualizaRecaudacionDiario = actualizarIdCorrDepositoTarjetaRecaudacionDiario(s, fecha, idLocalidad, idTipoPago, new Long(0), "",idGrupo);
                Integer actualizaRecaudacionDiarioSustento = actualizarIdCorrDepositoTarjetaRecaudacionDiarioSustento(s, fecha, idLocalidad, idTipoPago, new Long(0), "", idGrupo);
                rpta.setData(existe.toString());
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("");
            } else {
                rpta.setData(existe.toString());
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("Error al momento de eliminar");
            }

        } catch (Exception e) {
            /* if (tx != null) {
             tx.rollback();
             }
             //            System.out.println("*******???:"+e.getMessage());*/
            e.printStackTrace();
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    //actualiza en tb_recaudacion_diaria idDepositoCVT  e idTarjetaadicional para fecha localidad y tipo pago especificados //visa y mastercard
    public Integer actualizarIdCorrDepositoTarjetaRecaudacionDiario(Session s, Date fecha, Long idLocalidad, Long idTipoPago, Long valor, String idTarjetaAdicional, Integer idGrupo) {

        Integer retorno = null;
        try {
            retorno = (Integer) s.createNativeQuery("SELECT * FROM sp_actualizar_id_deposito_tarjeta_recaudacion_diaria(?,?,?,?,?,?)")
                    .setParameter(0, fecha)
                    .setParameter(1, idLocalidad)
                    .setParameter(2, idTipoPago)
                    .setParameter(3, valor)
                    .setParameter(4, idTarjetaAdicional)
                    .setParameter(5, idGrupo)
                    .uniqueResult();
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
        }
        return retorno;
    }

    //actualiza individualmente en tb_recaudacion_diaria pasando id_recaudacion_diaria , asignando idCorrDepositoCVT e idTarjetaAdicional
    public Integer actualizarIdCorrDepositoTarjetaRecaudacionDiarioByIdRD(Session s, Long idRD, Long idDeposito, String idTarjetaAdicional) {

        Integer retorno = null;
        try {
            retorno = (Integer) s.createNativeQuery("SELECT * FROM sp_actualizar_id_deposito_tarjeta_recaudacion_diaria_idrd(?,?,?)")
                    .setParameter(0, idRD)
                    .setParameter(1, idDeposito)
                    .setParameter(2, idTarjetaAdicional)
                    .uniqueResult();
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
        }
        return retorno;
    }

    //actualiza en tb_recaudacion_diaria_sustento idDepositoCVT  e idTarjetaadicional para fecha localidad y tipo pago especificados //visa y mastercard
    public Integer actualizarIdCorrDepositoTarjetaRecaudacionDiarioSustento(Session s, Date fecha, Long idLocalidad, Long idTipoPago, Long valor, String idTarjetaAdicional, Integer idGrupo) {

        Integer retorno = null;
        try {
            retorno = (Integer) s.createNativeQuery("SELECT * FROM sp_actualizar_id_deposito_tarjeta_recaudacion_diaria_sustento(?,?,?,?,?,?)")
                    .setParameter(0, fecha)
                    .setParameter(1, idLocalidad)
                    .setParameter(2, idTipoPago)
                    .setParameter(3, valor)
                    .setParameter(4, idTarjetaAdicional)
                    .setParameter(5, idGrupo)
                    .uniqueResult();
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
        }
        return retorno;
    }

    //actualiza individualmente en tb_recaudacion_diaria_sustento pasando id_recaudacion_diaria_sustento , asignando idCorrDepositoCVT e idTarjetaAdicional
    public Integer actualizarIdCorrDepositoTarjetaRecaudacionDiarioSustentoByIdRDS(Session s, Long idRDS, Long idDeposito, String idTarjetaAdicional) {

        Integer retorno = null;

        try {
            retorno = (Integer) s.createNativeQuery("SELECT * FROM sp_actualizar_id_deposito_tarjeta_recaudacion_diaria_sustento_idrds(?,?,?)")
                    .setParameter(0, idRDS)
                    .setParameter(1, idDeposito)
                    .setParameter(2, idTarjetaAdicional)
                    .uniqueResult();
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
        }
        return retorno;
    }

    //busca los recibos de recaudacion diaria y recaudacion diaria sustento de determinada fecha y localidad que han sido registrados como mastercard y (opcional) tarjeta adicional
    public TO_Respuesta buscarRecibosTarjetaMastercard(String fecha, Integer idLocalidad, String idTarjetaAdicional, Integer idGrupo) {
        Session s = null;
        TO_Respuesta rpta = new TO_Respuesta();

        Parametro param = Parametro.getTarjetaAdicional(idTarjetaAdicional);
        try {
            s = Sesion.getSesionComercial();
            List<TO_RecibosMastercardDepositosComerciales> listaBD = s.createNativeQuery("SELECT * FROM sp_con_recibostarjetasmatercard(?,?,?,?)")
                .setParameter(0, new Fecha(fecha).getDate())
                .setParameter(1, idLocalidad)
                .setParameter(2, idTarjetaAdicional)
                .setParameter(3, idGrupo)
                .setResultTransformer(Transformers.aliasToBean(TO_RecibosMastercardDepositosComerciales.class))
                .list();
            
            JSONArray array = new JSONArray();
            if (!listaBD.isEmpty()) {
                for (TO_RecibosMastercardDepositosComerciales o : listaBD) {
                    JSONObject jsono = new JSONObject();

                    jsono.put("idRD", o.getId_recaudacion_diaria());
                    jsono.put("idRDS", o.getId_recaudacion_diaria_sustento());
                    jsono.put("suministro", o.getSuministro());
                    jsono.put("recibo", o.getRecibo());
                    jsono.put("monto", o.getMonto());

                    array.add(jsono);
                }
                rpta.setData(array.toString());
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("Listado de recibos de tarjetas");
            } else {
                rpta.setData("");
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("No se encontraron recibos de tarjeta " + param.getDescripcion());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    //guarda en tb_depositos_comerciales_vouchers_tarjetas para american express y diners club
    public TO_Respuesta guardarMontoTarjetaAdicional(TbDepositosComercialesVouchersTarjetas tbDepositosComercialesVouchersTarjetas, String arrayTarjeta, String arrayAdicional, Long idCorrDepositoPrincipal) {
        Session s = null;
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            s = Sesion.getSesionComercial();

            tbDepositosComercialesVouchersTarjetas.setFechaRegistro(new Fecha().getDate());
            tbDepositosComercialesVouchersTarjetas.setIdUsuarioRegistro(servicioUsuario.getUsuario().getIdUsuario());
            tbDepositosComercialesVouchersTarjetas.setNombresUsuarioRegistro(servicioUsuario.getUsuario().getNombreCalculado());

            s.saveOrUpdate(tbDepositosComercialesVouchersTarjetas);
            s.flush();
            if (tbDepositosComercialesVouchersTarjetas.getIdCorrDepositosComercialesVoucherTarjetas() != null) {//se agrego
                Long idDeposito = tbDepositosComercialesVouchersTarjetas.getIdCorrDepositosComercialesVoucherTarjetas();
                String idTipoTarjeta = tbDepositosComercialesVouchersTarjetas.getIdTarjetaAdicionalT();
                //primero los que pasan a nuevo tarjeta
                JSONArray jsonAdicional = JSONArray.fromObject(arrayAdicional);
                for (int i = 0; i < jsonAdicional.size(); i++) {
                    JSONObject jSONObject = jsonAdicional.getJSONObject(i);
                    Long idRD = jSONObject.getLong("idRD");
                    Long idRDS = ((jSONObject.get("idRDS") != null) ? jSONObject.getLong("idRDS") : (new Long(0)));
                    if (idRDS > 0) {
                        Integer actualizaRDS = actualizarIdCorrDepositoTarjetaRecaudacionDiarioSustentoByIdRDS(s, idRDS, idDeposito, idTipoTarjeta);
                    } else {
                        Integer actualizaRD = actualizarIdCorrDepositoTarjetaRecaudacionDiarioByIdRD(s, idRD, idDeposito, idTipoTarjeta);
                    }

                }
                //luego los que quedan como mastercard o visanet
                JSONArray jsonMS = JSONArray.fromObject(arrayTarjeta);
                for (int i = 0; i < jsonMS.size(); i++) {
                    JSONObject jSONObject = jsonMS.getJSONObject(i);
                    Long idRD = jSONObject.getLong("idRD");
                    Long idRDS = ((jSONObject.get("idRDS") != null) ? jSONObject.getLong("idRDS") : (new Long(0)));
                    if (idRDS > 0) {
                        Integer actualizaRDS = actualizarIdCorrDepositoTarjetaRecaudacionDiarioSustentoByIdRDS(s, idRDS, idCorrDepositoPrincipal, ((tbDepositosComercialesVouchersTarjetas.getIdCorrTipoPagoRecibo() == 13 || tbDepositosComercialesVouchersTarjetas.getIdCorrTipoPagoRecibo() == 17 || tbDepositosComercialesVouchersTarjetas.getIdCorrTipoPagoRecibo() == 18) ? "" : "3"));
                    } else {
                        Integer actualizaRD = actualizarIdCorrDepositoTarjetaRecaudacionDiarioByIdRD(s, idRD, idCorrDepositoPrincipal, ((tbDepositosComercialesVouchersTarjetas.getIdCorrTipoPagoRecibo() == 13 || tbDepositosComercialesVouchersTarjetas.getIdCorrTipoPagoRecibo() == 17 || tbDepositosComercialesVouchersTarjetas.getIdCorrTipoPagoRecibo() == 18) ? "" : "3"));
                    }
                }

                rpta.setData("true");
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("");
            } else {
                rpta.setData("false");
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("Error al momento de guardar");
            }

        } catch (Exception e) {
            /* if (tx != null) {
             tx.rollback();
             }
             //            System.out.println("*******???:"+e.getMessage());*/
            e.printStackTrace();
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    public TO_Respuesta buscarRecibosVisanet(String fecha, Integer idLocalidad) {
        Session s = null;
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            s = Sesion.getSesionComercial();
            List<TO_RecibosMastercardDepositosComerciales> listaBD = s.createNativeQuery("SELECT * FROM sp_con_recibostarjetavisanet(?,?)")
                    .setParameter(0, new Fecha(fecha).getDate())
                    .setParameter(1, idLocalidad)
                    .setResultTransformer(Transformers.aliasToBean(TO_RecibosMastercardDepositosComerciales.class))//Usamos la misma clase de recibos en mastercard
                    .list();
            JSONArray array = new JSONArray();
            if (!listaBD.isEmpty()) {
                for (TO_RecibosMastercardDepositosComerciales o : listaBD) {
                    JSONObject jsono = new JSONObject();

                    jsono.put("idRD", o.getId_recaudacion_diaria());
                    jsono.put("suministro", o.getSuministro());
                    jsono.put("recibo", o.getRecibo());
                    jsono.put("monto", o.getMonto());
                    jsono.put("hora", o.getHora());
                    jsono.put("id_tarjeta_adicional", o.getId_tarjeta_adicional());

                    array.add(jsono);
                }
                rpta.setData(array.toString());
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("Listado de recibos de visanet");
            } else {
                rpta.setData("");
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("No se encontraron recibos de tarjeta visanet" );
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }
    
    public TO_Respuesta buscarRecibosRedDigital(String fecha, Integer idLocalidad) {
        Session s = null;
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            s = Sesion.getSesionComercial();
            List<TO_RecibosMastercardDepositosComerciales> listaBD = s.createNativeQuery("SELECT * FROM sp_con_recibos_reddigital(?,?)")
                    .setParameter(0, new Fecha(fecha).getDate())
                    .setParameter(1, idLocalidad)
                    .setResultTransformer(Transformers.aliasToBean(TO_RecibosMastercardDepositosComerciales.class))//Usamos la misma clase de recibos en mastercard
                    .list();
            JSONArray array = new JSONArray();
            if (!listaBD.isEmpty()) {
                for (TO_RecibosMastercardDepositosComerciales o : listaBD) {
                    JSONObject jsono = new JSONObject();

                    jsono.put("idRD", o.getId_recaudacion_diaria());
                    jsono.put("suministro", o.getSuministro());
                    jsono.put("recibo", o.getRecibo());
                    jsono.put("monto", o.getMonto());
                    jsono.put("hora", o.getHora());
                    jsono.put("id_tarjeta_adicional", o.getId_tarjeta_adicional());

                    array.add(jsono);
                }
                rpta.setData(array.toString());
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("LISTADO DE RECIBOS RED DIGITAL");
            } else {
                rpta.setData("");
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTRARON RECIBOS RED DIGITAL" );
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }
    
    public TO_Respuesta buscarRecibosScotiabank(String fecha, Integer idLocalidad) {
        Session s = null;
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            s = Sesion.getSesionComercial();
            List<TO_RecibosMastercardDepositosComerciales> listaBD = s.createNativeQuery("SELECT * FROM sp_con_recibos_scotiabank(?,?)")
                    .setParameter(0, new Fecha(fecha).getDate())
                    .setParameter(1, idLocalidad)
                    .setResultTransformer(Transformers.aliasToBean(TO_RecibosMastercardDepositosComerciales.class))//Usamos la misma clase de recibos en mastercard
                    .list();
            JSONArray array = new JSONArray();
            if (!listaBD.isEmpty()) {
                for (TO_RecibosMastercardDepositosComerciales o : listaBD) {
                    JSONObject jsono = new JSONObject();

                    jsono.put("idRD", o.getId_recaudacion_diaria());
                    jsono.put("suministro", o.getSuministro());
                    jsono.put("recibo", o.getRecibo());
                    jsono.put("monto", o.getMonto());
                    jsono.put("hora", o.getHora());
                    jsono.put("id_tarjeta_adicional", o.getId_tarjeta_adicional());

                    array.add(jsono);
                }
                rpta.setData(array.toString());
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("LISTADO DE RECIBOS SCOTIABANK");
            } else {
                rpta.setData("");
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTRARON RECIBOS SCOTIABANK" );
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }
    
    private static Logger verlog = LoggerFactory.getLogger(ContabilidadBusiness.class);
}
