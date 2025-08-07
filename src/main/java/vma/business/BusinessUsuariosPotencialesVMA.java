/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vma.business;

import cas.business.RegistrarAccionesBusinessLocal;
import cas.recurso.ObjetoRegistrarAccion;
import catastro.dao.AdministrarConexionDAOLocal;
import comercial.dao.entity.TbUsuarioPotencialNotificadoFacadeLocal;
import comercial.dao.entity.TbUsuarioPotencialUndFacadeLocal;
import comercial.entity.TbAccion;
import comercial.entity.TbDesagueIndustrial;
import comercial.entity.TbDesagueIndustrialInspeccion;
import comercial.entity.TbDesagueIndustrialInspeccionAnexo02;
import comercial.entity.TbDesagueIndustrialRangos;
import comercial.entity.TbResultados;
import comercial.entity.TbSuministro;
import comercial.entity.TbUsuarioPotencialAsignacionPlazos;
import comercial.entity.TbUsuarioPotencialInspeccionado;
import comercial.entity.TbUsuarioPotencialNotificado;
import comercial.entity.TbUsuarioPotencialRegistrado;
import comercial.entity.TbUsuarioPotencialUnd;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import helper.Fecha;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.transform.Transformers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import pojo.entity.TableBeanBinding_UndCorteReaperturaVMA;
import pojo.entity.TableBeanBinding_UsuariosPotencialesVMA;
import pojo.entity.TableBeanBinding_UsuariosPotencialesVMAInspeccionadosParaRegistroUnd;
import pojo.entity.TableBeanBinding_datosUsuarioSuministroUND;
import seguridad.servicios.ServicioUsuario;
import servicio.AmazonClienteServicio;
import servicio.HuaweiClienteServicio;
import to.TO_Anexos_VMA;
import to.TO_Desague_Industrial;
import to.TO_Desague_Industrial_Inspeccion;
import to.TO_Desague_Industrial_Rangos;
import to.TO_Factor_ajuste;
import to.TO_HistoricoInspeccionesUnd;
import to.TO_Incidencia;
import to.TO_InspeccionUnd;
import to.TO_TransferDesagueIndustrial;
import to.TO_UsuarioPotencialVMA;
import to.TO_UsuarioPotencialVerificacionVMA;
import to.TO_Usuario_Potencial_Asignacion_Plazos;
import to.To_UsuarioPotencialCorteReapertura;

/**
 *
 * @author jacos
 */
@Service
public class BusinessUsuariosPotencialesVMA implements BusinessUsuariosPotencialesVMALocal {

    private TbUsuarioPotencialUndFacadeLocal tbUsuarioPotencialUndFacadeLocal;
    private TbUsuarioPotencialNotificadoFacadeLocal tbUsuarioPotencialNotificadoFacadeLocal;
    private AdministrarConexionDAOLocal administrarConexionDAOLocal;
    private RegistrarAccionesBusinessLocal registrarAccionesBusinessLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private AmazonClienteServicio amazonClienteServicio;
    @Autowired
    private HuaweiClienteServicio huaweiClienteServicio;

    public TbUsuarioPotencialUndFacadeLocal getTbUsuarioPotencialUndFacadeLocal() {
        return tbUsuarioPotencialUndFacadeLocal;
    }

    public void setTbUsuarioPotencialUndFacadeLocal(TbUsuarioPotencialUndFacadeLocal tbUsuarioPotencialUndFacadeLocal) {
        this.tbUsuarioPotencialUndFacadeLocal = tbUsuarioPotencialUndFacadeLocal;
    }

    public TbUsuarioPotencialNotificadoFacadeLocal getTbUsuarioPotencialNotificadoFacadeLocal() {
        return tbUsuarioPotencialNotificadoFacadeLocal;
    }

    public void setTbUsuarioPotencialNotificadoFacadeLocal(TbUsuarioPotencialNotificadoFacadeLocal tbUsuarioPotencialNotificadoFacadeLocal) {
        this.tbUsuarioPotencialNotificadoFacadeLocal = tbUsuarioPotencialNotificadoFacadeLocal;
    }

    public AdministrarConexionDAOLocal getAdministrarConexionDAOLocal() {
        return administrarConexionDAOLocal;
    }

    public void setAdministrarConexionDAOLocal(AdministrarConexionDAOLocal administrarConexionDAOLocal) {
        this.administrarConexionDAOLocal = administrarConexionDAOLocal;
    }

    public RegistrarAccionesBusinessLocal getRegistrarAccionesBusinessLocal() {
        return registrarAccionesBusinessLocal;
    }

    public void setRegistrarAccionesBusinessLocal(RegistrarAccionesBusinessLocal registrarAccionesBusinessLocal) {
        this.registrarAccionesBusinessLocal = registrarAccionesBusinessLocal;
    }

    @Override
    public List<TableBeanBinding_UsuariosPotencialesVMA> obtenerUsuariosPotencialesVMAParaNotificar(Integer tipoBusqueda, Integer idProvincia, Integer idDistrito, Integer idCategoria, String idCiuu, Long numSuministro, Integer idEstadoUsuarioPotencial) throws Exception {
        List<TableBeanBinding_UsuariosPotencialesVMA> listaUsuariosPotencialesVMA = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            idProvincia = ((idProvincia != null) ? idProvincia : -1);
            idDistrito = ((idDistrito != null) ? idDistrito : -1);
            idCategoria = ((idCategoria != null) ? idCategoria : -1);
            idCiuu = ((idCiuu != null) ? idCiuu : "-1");
            numSuministro = ((numSuministro != null) ? numSuministro : -1);
            idEstadoUsuarioPotencial = ((idEstadoUsuarioPotencial != null) ? idEstadoUsuarioPotencial : -1);
            listaUsuariosPotencialesVMA = s.createNamedQuery(
                "TableBeanBinding_UsuariosPotencialesVMA.spUsuariosPotencialesVMAParaNotificar",
                TableBeanBinding_UsuariosPotencialesVMA.class)
                    .setParameter("tipoBusqueda", tipoBusqueda)
                    .setParameter("idProvincia", idProvincia)
                    .setParameter("idDistrito", idDistrito)
                    .setParameter("idCategoria", idCategoria)
                    .setParameter("idCiuu", idCiuu)
                    .setParameter("idEstadoUsuarioPotencial", idEstadoUsuarioPotencial)
                    .setParameter("numSuministro", numSuministro)
                    .list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaUsuariosPotencialesVMA;
    }

    @Override
    public void notificarUsuarioPotencialVMA(TO_UsuarioPotencialVMA tO_UsuarioPotencialVMA) throws Exception {
        Session s = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            TbUsuarioPotencialUnd tbUsuarioPotencialUnd = (TbUsuarioPotencialUnd) s.createNamedQuery("TbUsuarioPotencialUnd.findByIdCorrUsuarioPotencialUnd").setParameter("idCorrUsuarioPotencialUnd", tO_UsuarioPotencialVMA.getIdCorrUsuarioPotencialVMA()).uniqueResult();
            if (tbUsuarioPotencialUnd == null) {
                throw new ExceptionComercial("USUARIO POTENCIAL VMA NO ENCONTRADO");
            }
            TbSuministro tbSuministro = (TbSuministro) s.createNamedQuery("TbSuministro.findByNumInscripcion").setParameter("numInscripcion", tO_UsuarioPotencialVMA.getNumInscripcion()).uniqueResult();
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }
            TbUsuarioPotencialNotificado tbUsuarioPotencialNotificadoExistente = (TbUsuarioPotencialNotificado) s.createNamedQuery("TbUsuarioPotencialNotificado.findByIdCorrUsuarioPotencialUnd").setParameter("idCorrUsuarioPotencialUnd", tbUsuarioPotencialUnd.getIdCorrUsuarioPotencialUnd()).uniqueResult();
            if (tbUsuarioPotencialNotificadoExistente != null) {
                throw new ExceptionComercial("USUARIO POTENCIAL VMA YA HA SIDO NOTIFICADO");
            }
            tx = s.beginTransaction();
            tx.begin();
            TbUsuarioPotencialNotificado tbUsuarioPotencialNotificado = new TbUsuarioPotencialNotificado();
            tbUsuarioPotencialNotificado.setTbUsuarioPotencialUnd(tbUsuarioPotencialUnd);
            tbUsuarioPotencialNotificado.setTbSuministro(tbSuministro);
            tbUsuarioPotencialNotificado.setCartaNpuVma(tO_UsuarioPotencialVMA.getCartaNPU_VMA().toUpperCase());
            tbUsuarioPotencialNotificado.setNotificador(tO_UsuarioPotencialVMA.getNotificador());
            tbUsuarioPotencialNotificado.setFechaNotificacion(new Fecha(tO_UsuarioPotencialVMA.getFechaNotificacion()).getDate());
            tbUsuarioPotencialNotificado.setFechaRegistro(new Fecha().getDate());
            tbUsuarioPotencialNotificado.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            s.persist(tbUsuarioPotencialNotificado);
            tbUsuarioPotencialUnd.setIdEstadoUsuaPotencialT(Parametro.idEstadoUsuaPotencialT_NOTIFICADO.getInt());
            s.merge(tbUsuarioPotencialUnd);
            s.flush();
            tx.commit();
        } catch (Exception re) {
            if (tx != null) {
                tx.rollback();
            }
            throw re;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TO_UsuarioPotencialVerificacionVMA verificarUsuarioPotencialVMA(Long idCorrUsuarioPotencial) throws Exception {
        Session s = null;
        Transaction tx = null;
        TbUsuarioPotencialUnd tbUsuarioPotencialUnd = null;
        TO_UsuarioPotencialVerificacionVMA tosuariUND = null;
        try {
            s = Sesion.getSesionComercial();
            tosuariUND = new TO_UsuarioPotencialVerificacionVMA();
            tbUsuarioPotencialUnd = tbUsuarioPotencialUndFacadeLocal.find(s, idCorrUsuarioPotencial);
            if (tbUsuarioPotencialUnd == null) {
                throw new ExceptionComercial("USUARIO POTENCIAL VMA NO ENCONTRADO");
            }
            TbSuministro tbSuministro = (TbSuministro) s.createNamedQuery("TbSuministro.findByNumInscripcion").setParameter("numInscripcion", Long.parseLong(tbUsuarioPotencialUnd.getNumInscripcion().toString())).uniqueResult();
            if (tbSuministro == null) {
                throw new ExceptionComercial("ERROR SUMINISTRO NO ENCONTRADO");
            }
            TbUsuarioPotencialNotificado tbUsuarioPotencialNotificado = (TbUsuarioPotencialNotificado) s.createNamedQuery("TbUsuarioPotencialNotificado.findByIdCorrUsuarioPotencialUnd").setParameter("idCorrUsuarioPotencialUnd", tbUsuarioPotencialUnd.getIdCorrUsuarioPotencialUnd()).uniqueResult();
            if (tbUsuarioPotencialNotificado == null) {
                throw new ExceptionComercial("USUARIO POTENCIAL VMA NO HA SIDO NOTIFICADO");
            }
            tosuariUND.setIdCorrUsuarioPotencialVMA(idCorrUsuarioPotencial);
            tosuariUND.setNumInscripcion(tbUsuarioPotencialUnd.getNumInscripcion());
            tosuariUND.setTitular(tbSuministro.getNombreTitularSuministro());
            tosuariUND.setDireccion(tbSuministro.getDireccionTitularSuministro());
            tosuariUND.setNombreComercial(tbUsuarioPotencialUnd.getNombreComercial());
            tosuariUND.setIdEstadoUsuarioVma(tbUsuarioPotencialUnd.getIdEstadoUsuaPotencialT());
            tosuariUND.setIdCategoria(tbSuministro.getIdCorrCategoria());
            tosuariUND.setDescCategoria(tbSuministro.getDescCategoria());
            tosuariUND.setCodCiiu(tbUsuarioPotencialUnd.getCodCiiu());
            tosuariUND.setDescCiiu(tbUsuarioPotencialUnd.getDescripcionCiiu());
            tosuariUND.setFechaNotificado(new Fecha(tbUsuarioPotencialNotificado.getFechaNotificacion()).getDate());
            switch (tbUsuarioPotencialUnd.getIdEstadoUsuaPotencialT()) {
                case 1:
                    tosuariUND.setDescEstadoUsuarioVma(Parametro.idEstadoUsuaPotencialT_INGRESADO.getDescripcion());
                    break;
                case 2:
                    tosuariUND.setDescEstadoUsuarioVma(Parametro.idEstadoUsuaPotencialT_NOTIFICADO.getDescripcion());
                    break;
                case 3:
                    tosuariUND.setDescEstadoUsuarioVma(Parametro.idEstadoUsuaPotencialT_INSPECCIONADO.getDescripcion());
                    break;
                case 4:
                    tosuariUND.setDescEstadoUsuarioVma(Parametro.idEstadoUsuaPotencialT_UND_REGISTRADO.getDescripcion());
                    break;
                case 5:
                    tosuariUND.setDescEstadoUsuarioVma(Parametro.idEstadoUsuaPotencialT_MONITOREADO.getDescripcion());
                    break;
            }

            // System.out.println(tbSuministro.ge);
        } catch (Exception re) {
            if (tx != null) {
                tx.rollback();
            }
            throw re;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tosuariUND;
    }

    @Override
    public Long registrarUsuarioPotencialIspeccionadoVMA(TO_UsuarioPotencialVMA tO_UsuarioPotencialVMA) throws Exception {
        Session s = null;
        Transaction tx = null;
        Long idCorrUsuarioPotencialInspeccionado = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = (TbSuministro) s.createNamedQuery("TbSuministro.findByNumInscripcion").setParameter("numInscripcion", tO_UsuarioPotencialVMA.getNumInscripcion()).uniqueResult();
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }

            TbUsuarioPotencialUnd tbUsuarioPotencialUnd = (TbUsuarioPotencialUnd) s.createNamedQuery("TbUsuarioPotencialUnd.findByIdCorrUsuarioPotencialUnd").setParameter("idCorrUsuarioPotencialUnd", tO_UsuarioPotencialVMA.getIdCorrUsuarioPotencialVMA()).uniqueResult();
            if (tbUsuarioPotencialUnd == null) {
                throw new ExceptionComercial("USUARIO POTENCIAL VMA NO ENCONTRADO");
            }

            TbUsuarioPotencialNotificado tbUsuarioPotencialNotificado = (TbUsuarioPotencialNotificado) s.createNamedQuery("TbUsuarioPotencialNotificado.findByIdCorrUsuarioPotencialUnd").setParameter("idCorrUsuarioPotencialUnd", tbUsuarioPotencialUnd.getIdCorrUsuarioPotencialUnd()).uniqueResult();
            if (tbUsuarioPotencialNotificado == null) {
                throw new ExceptionComercial("USUARIO POTENCIAL VMA NO HA SIDO NOTIFICADO");
            }
            TbUsuarioPotencialInspeccionado tbUsuarioPotencialInspeccionadoExistente = (TbUsuarioPotencialInspeccionado) s.createNamedQuery("TbUsuarioPotencialInspeccionado.findByIdCorrUsuarioPotencialUnd").setParameter("idCorrUsuarioPotencialUnd", tbUsuarioPotencialUnd.getIdCorrUsuarioPotencialUnd()).uniqueResult();
            if (tbUsuarioPotencialInspeccionadoExistente != null && !tO_UsuarioPotencialVMA.getFlagSinNotificar()) {
                throw new ExceptionComercial("USUARIO POTENCIAL VMA YA HA SIDO INSPECCIONADO");
            }
            tx = s.beginTransaction();
            tx.begin();
            TbUsuarioPotencialInspeccionado tbUsuarioPotencialInspeccionado = new TbUsuarioPotencialInspeccionado();
            tbUsuarioPotencialInspeccionado.setTbUsuarioPotencialUnd(tbUsuarioPotencialUnd);
            tbUsuarioPotencialInspeccionado.setTbUsuarioPotencialNotificado(tbUsuarioPotencialNotificado);
            tbUsuarioPotencialInspeccionado.setTbSuministro(tbSuministro);
            tbUsuarioPotencialInspeccionado.setInspector(tO_UsuarioPotencialVMA.getInspector());
            tbUsuarioPotencialInspeccionado.setRecepcionadoPor(tO_UsuarioPotencialVMA.getRecepcionadoPor());
            tbUsuarioPotencialInspeccionado.setFechaInspeccion(new Fecha(tO_UsuarioPotencialVMA.getFechaInspeccion()).getDate());
            tbUsuarioPotencialInspeccionado.setHoraInspeccion(tO_UsuarioPotencialVMA.getHoraInspeccion());
            tbUsuarioPotencialInspeccionado.setNombreComercial(tO_UsuarioPotencialVMA.getNombreComercial());
            tbUsuarioPotencialInspeccionado.setRucCliente(tO_UsuarioPotencialVMA.getRucCliente());
            tbUsuarioPotencialInspeccionado.setEmail(tO_UsuarioPotencialVMA.getEmail());
            tbUsuarioPotencialInspeccionado.setCodCiiu(tO_UsuarioPotencialVMA.getCodCiiu());
            tbUsuarioPotencialInspeccionado.setDescripcionCiiu(tO_UsuarioPotencialVMA.getDescripcionCiiu());
            tbUsuarioPotencialInspeccionado.setCcPunto1(tO_UsuarioPotencialVMA.getCcPunto1());
            tbUsuarioPotencialInspeccionado.setCcPunto2(tO_UsuarioPotencialVMA.getCcPunto2());
            tbUsuarioPotencialInspeccionado.setCcPunto3(tO_UsuarioPotencialVMA.getCcPunto3());
            tbUsuarioPotencialInspeccionado.setCcPunto4(tO_UsuarioPotencialVMA.getCcPunto4());
            tbUsuarioPotencialInspeccionado.setIdEstadoPuntoMuestraT(tO_UsuarioPotencialVMA.getIdEstadoPuntoMuestra());
            tbUsuarioPotencialInspeccionado.setCbrDescarga(tO_UsuarioPotencialVMA.getCbrDescarga());
            tbUsuarioPotencialInspeccionado.setPtarDescarga(tO_UsuarioPotencialVMA.getPtarDescarga());
            tbUsuarioPotencialInspeccionado.setObservacion(tO_UsuarioPotencialVMA.getObservacion());
            if (tO_UsuarioPotencialVMA.getMultiPartFileAdjunto() != null) {
                String urlArchivo = huaweiClienteServicio.uploadFileTos3bucketVMA(tO_UsuarioPotencialVMA.getMultiPartFileAdjunto());
                tbUsuarioPotencialInspeccionado.setUrlArchivo(urlArchivo);
            }

            tbUsuarioPotencialInspeccionado.setFlagSinNotificar(tO_UsuarioPotencialVMA.getFlagSinNotificar());
            tbUsuarioPotencialInspeccionado.setFechaRegistro(new Fecha().getDate());
            tbUsuarioPotencialInspeccionado.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            s.persist(tbUsuarioPotencialInspeccionado);
            if (!tO_UsuarioPotencialVMA.getFlagSinNotificar()) {
                tbUsuarioPotencialUnd.setIdEstadoUsuaPotencialT(Parametro.idEstadoUsuaPotencialT_INSPECCIONADO.getInt());
                s.merge(tbUsuarioPotencialUnd);
            }
            s.flush();
            tx.commit();
            idCorrUsuarioPotencialInspeccionado = tbUsuarioPotencialInspeccionado.getIdCorrUsuarioPotencialInspeccionado();
        } catch (Exception re) {
            if (tx != null) {
                tx.rollback();
            }
            throw re;
        } finally {
            Sesion.cerrarSession(s);
        }
        return idCorrUsuarioPotencialInspeccionado;
    }

    @Override
    public List<TableBeanBinding_UsuariosPotencialesVMAInspeccionadosParaRegistroUnd> obtenerUsuariosPotencialesVMAInspeccionadosParaRegistroUnd(Integer tipoBusqueda, Integer idProvincia, Integer idDistrito, String idCiuu, Long numSuministro) throws Exception {
        List<TableBeanBinding_UsuariosPotencialesVMAInspeccionadosParaRegistroUnd> listaUsuariosPotencialesVMAInspeccionadosParaRegistroUnd = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            idProvincia = ((idProvincia != null) ? idProvincia : -1);
            idDistrito = ((idDistrito != null) ? idDistrito : -1);
            idCiuu = ((idCiuu != null) ? idCiuu : "-1");
            numSuministro = ((numSuministro != null) ? numSuministro : -1);
            listaUsuariosPotencialesVMAInspeccionadosParaRegistroUnd = s.createNamedQuery("TableBeanBinding_UsuariosPotencialesVMAInspeccionadosParaRegistroUnd.spUsuariosPotencialesVMAInspeccionadosParaRegistroUnd", TableBeanBinding_UsuariosPotencialesVMAInspeccionadosParaRegistroUnd.class)
                    .setParameter("tipoBusqueda", tipoBusqueda)
                    .setParameter("idProvincia", idProvincia)
                    .setParameter("idDistrito", idDistrito)
                    .setParameter("idCiuu", idCiuu)
                    .setParameter("numSuministro", numSuministro)
                    .list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaUsuariosPotencialesVMAInspeccionadosParaRegistroUnd;
    }

    @Override
    public int registrarUsuarioPotencialVMA(List<TO_UsuarioPotencialVMA> listaTO_UsuarioPotencialVMA) throws Exception {
        Session s = null;
        Transaction tx = null;
        int cantidadRegistrados = 0;
        try {
            s = Sesion.getSesionComercial();
            if (listaTO_UsuarioPotencialVMA != null && !listaTO_UsuarioPotencialVMA.isEmpty()) {
                tx = s.beginTransaction();
                tx.begin();
                for (TO_UsuarioPotencialVMA tO_UsuarioPotencialVMA : listaTO_UsuarioPotencialVMA) {
                    TbSuministro tbSuministro = s.createNamedQuery("TbSuministro.findByNumInscripcion", TbSuministro.class)
                        .setParameter("numInscripcion", tO_UsuarioPotencialVMA.getNumInscripcion()).uniqueResult();
                    if (tbSuministro == null) {
                        throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
                    }

                    TbUsuarioPotencialUnd tbUsuarioPotencialUnd = s.createNamedQuery("TbUsuarioPotencialUnd.findByIdCorrUsuarioPotencialUnd", TbUsuarioPotencialUnd.class)
                        .setParameter("idCorrUsuarioPotencialUnd", tO_UsuarioPotencialVMA.getIdCorrUsuarioPotencialVMA()).uniqueResult();
                    
                    if (tbUsuarioPotencialUnd == null) {
                        throw new ExceptionComercial("USUARIO POTENCIAL VMA NO ENCONTRADO");
                    }

                    TbUsuarioPotencialNotificado tbUsuarioPotencialNotificado = (TbUsuarioPotencialNotificado) s.createNamedQuery("TbUsuarioPotencialNotificado.findByIdCorrUsuarioPotencialUnd").setParameter("idCorrUsuarioPotencialUnd", tbUsuarioPotencialUnd.getIdCorrUsuarioPotencialUnd()).uniqueResult();
                    if (tbUsuarioPotencialNotificado == null) {
                        throw new ExceptionComercial("USUARIO POTENCIAL VMA NO HA SIDO NOTIFICADO");
                    }
                    TbUsuarioPotencialInspeccionado tbUsuarioPotencialInspeccionado = (TbUsuarioPotencialInspeccionado) s.createNamedQuery("TbUsuarioPotencialInspeccionado.findByIdCorrUsuarioPotencialInspeccionado").setParameter("idCorrUsuarioPotencialInspeccionado", tO_UsuarioPotencialVMA.getIdCorrUsuarioPotencialInspeccionado()).uniqueResult();
                    if (tbUsuarioPotencialInspeccionado == null) {
                        throw new ExceptionComercial("USUARIO POTENCIAL VMA NO HA SIDO INSPECCIONADO");
                    }

                    TbUsuarioPotencialRegistrado tbUsuarioPotencialRegistrado = new TbUsuarioPotencialRegistrado();
                    tbUsuarioPotencialRegistrado.setTbUsuarioPotencialUnd(tbUsuarioPotencialUnd);
                    tbUsuarioPotencialRegistrado.setTbUsuarioPotencialInspeccionado(tbUsuarioPotencialInspeccionado);
                    tbUsuarioPotencialRegistrado.setTbSuministro(tbSuministro);
                    tbUsuarioPotencialRegistrado.setNombreTitularSuministro(tO_UsuarioPotencialVMA.getNombreTitularSuministro());
                    tbUsuarioPotencialRegistrado.setDireccionPredio(tO_UsuarioPotencialVMA.getDireccionPredio());
                    tbUsuarioPotencialRegistrado.setCodCiiu(tO_UsuarioPotencialVMA.getCodCiiu());
                    tbUsuarioPotencialRegistrado.setDescripcionCiiu(tO_UsuarioPotencialVMA.getDescripcionCiiu());
                    tbUsuarioPotencialRegistrado.setFechaRegistro(new Fecha().getDate());
                    tbUsuarioPotencialRegistrado.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                    s.persist(tbUsuarioPotencialRegistrado);
                    tbUsuarioPotencialUnd.setIdEstadoUsuaPotencialT(Parametro.idEstadoUsuaPotencialT_UND_REGISTRADO.getInt());
                    s.merge(tbUsuarioPotencialUnd);
                    s.flush();
                    cantidadRegistrados++;
                }
                tx.commit();
            }
        } catch (Exception re) {
            if (tx != null) {
                tx.rollback();
            }
            throw re;
        } finally {
            Sesion.cerrarSession(s);
        }
        return cantidadRegistrados;
    }

    @Override
    public TbUsuarioPotencialInspeccionado buscarTbUsuarioPotencialInspeccionado(Long iddCorrUsuarioPotencialInspeccionado) throws Exception {
        TbUsuarioPotencialInspeccionado tbUsuarioPotencialInspeccionado = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbUsuarioPotencialInspeccionado = s.createNamedQuery("TbUsuarioPotencialInspeccionado.findByIdCorrUsuarioPotencialInspeccionado", TbUsuarioPotencialInspeccionado.class)
                .setParameter("idCorrUsuarioPotencialInspeccionado", iddCorrUsuarioPotencialInspeccionado).uniqueResult();
            
            if (tbUsuarioPotencialInspeccionado == null) {
                throw new ExceptionComercial("USUARIO VMA POTENCIAL INSPECCIONADO NO ENCONTRADO");
            }
        } catch (ExceptionComercial e) {
            throw e;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

        return tbUsuarioPotencialInspeccionado;
    }

    @Override
    public TO_Anexos_VMA obtenerAnexosDesagueIndustrialVMA() throws Exception {
        TO_Anexos_VMA tO_Anexos_VMA = new TO_Anexos_VMA();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            List<TbDesagueIndustrial> listaTbDesagueIndustrial = s.createNamedQuery("TbDesagueIndustrial.findAll", TbDesagueIndustrial.class)
                    .list();
            
            if (listaTbDesagueIndustrial == null || listaTbDesagueIndustrial.isEmpty()) {
                throw new ExceptionComercial("ANEXOS NO ENCONTRADOS");
            }
            tO_Anexos_VMA = obteniendoAnexosVMA(listaTbDesagueIndustrial);
            List<TbDesagueIndustrialRangos> listaTbDesagueIndustrialRangos = s.createNamedQuery("TbDesagueIndustrialRangos.findAll", TbDesagueIndustrialRangos.class)
                    .list();
            
            if (listaTbDesagueIndustrialRangos == null || listaTbDesagueIndustrialRangos.isEmpty()) {
                throw new ExceptionComercial("RANGOS NO ENCONTRADOS");
            }
            tO_Anexos_VMA.setListaRangos(this.obteniendoListaTO_DesagueIndustrialRangos(listaTbDesagueIndustrialRangos));
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_Anexos_VMA;
    }

    private TO_Anexos_VMA obteniendoAnexosVMA(List<TbDesagueIndustrial> listaTbDesagueIndustrial) {
        TO_Anexos_VMA tO_Anexos_VMA = new TO_Anexos_VMA();
        if (listaTbDesagueIndustrial != null) {
            List<TO_Desague_Industrial> listaAnexo1 = new ArrayList<TO_Desague_Industrial>();
            List<TO_Desague_Industrial> listaAnexo2 = new ArrayList<TO_Desague_Industrial>();
            for (TbDesagueIndustrial tbDesagueIndustrial : listaTbDesagueIndustrial) {
                Parametro param = Parametro.getTipoAnexoVMA(tbDesagueIndustrial.getIdTipoAnexoT());
                if (param != null) {
                    TO_Desague_Industrial tO_Desague_Industrial = new TO_Desague_Industrial();
                    tO_Desague_Industrial.setIdCorrDesagueIndustrial(tbDesagueIndustrial.getIdCorrDesagueIndustrial());
                    tO_Desague_Industrial.setAbreviatura(tbDesagueIndustrial.getAbreviatura());
                    tO_Desague_Industrial.setDescripcion(tbDesagueIndustrial.getDescripcion());
                    tO_Desague_Industrial.setValorMaximoTolerable(tbDesagueIndustrial.getVma());
                    tO_Desague_Industrial.setNameColumn(tbDesagueIndustrial.getNameColumn());
                    switch (param) {
                        case idTipoAnexoT_ANEXO_1:
                            listaAnexo1.add(tO_Desague_Industrial);
                            break;
                        case idTipoAnexoT_ANEXO_2:
                            listaAnexo2.add(tO_Desague_Industrial);
                            break;
                    }
                }
            }
            tO_Anexos_VMA.setListaAnexo1(listaAnexo1);
            tO_Anexos_VMA.setListaAnexo2(listaAnexo2);
        }
        return tO_Anexos_VMA;
    }

    private List<TO_Desague_Industrial_Rangos> obteniendoListaTO_DesagueIndustrialRangos(List<TbDesagueIndustrialRangos> listaTbDesagueIndustrialRangos) {
        List<TO_Desague_Industrial_Rangos> listaTO_Desague_Industrial_Rangos = new ArrayList<TO_Desague_Industrial_Rangos>();
        if (listaTbDesagueIndustrialRangos != null && !listaTbDesagueIndustrialRangos.isEmpty()) {
            for (TbDesagueIndustrialRangos tbDesagueIndustrialRangos : listaTbDesagueIndustrialRangos) {
                TO_Desague_Industrial_Rangos tO_Desague_Industrial_Rangos = new TO_Desague_Industrial_Rangos();
                tO_Desague_Industrial_Rangos.setIdCorrDesagueIndustrialRangos(tbDesagueIndustrialRangos.getIdCorrDesagueIndustrialRangos());
                tO_Desague_Industrial_Rangos.setIdCorrDesagueIndustrial(tbDesagueIndustrialRangos.getTbDesagueIndustrial().getIdCorrDesagueIndustrial());
                tO_Desague_Industrial_Rangos.setRangoMinimo(tbDesagueIndustrialRangos.getRangoMin());
                tO_Desague_Industrial_Rangos.setRangoMaximo(tbDesagueIndustrialRangos.getRangoMax());
                tO_Desague_Industrial_Rangos.setFactorAjuste(tbDesagueIndustrialRangos.getFactorAjuste());
                tO_Desague_Industrial_Rangos.setNombreRango(tbDesagueIndustrialRangos.getNombreRango());
                listaTO_Desague_Industrial_Rangos.add(tO_Desague_Industrial_Rangos);
            }
        }
        return listaTO_Desague_Industrial_Rangos;
    }

    @Override
    public Map<Long, Map> guardarInspeccionDesagueIndustrialNeo(TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion, TbDesagueIndustrialInspeccionAnexo02 tbDesagueIndustrialInspeccionAnexo02, Long idCorrUsuarioPotencialUnd, boolean facturarInmediato, boolean excedeAnexo1, boolean excedeAnexo2) throws Exception {
        Session session = null;
        Map<Long, Map> mapa = new HashMap<Long, Map>();
        Map<TO_Factor_ajuste, String> mapaFactor = new HashMap<TO_Factor_ajuste, String>();
        String mensaje = "";
        Transaction tx = null;
        try {
            session = Sesion.getSesionComercial();
            tx = session.beginTransaction();
            tx.begin();
            TO_Factor_ajuste tO_Factor_ajuste = this.calcularFactorAjuste(session, tbDesagueIndustrialInspeccion);
            BigDecimal factorAjusteTotal = tO_Factor_ajuste.getFactorAjusteTotal();
            BigDecimal factorAjusteDbo = tO_Factor_ajuste.getFactorAjusteDbo();
            BigDecimal factorAjusteDqo = tO_Factor_ajuste.getFactorAjusteDqo();
            BigDecimal factorAjusteSst = tO_Factor_ajuste.getFactorAjusteSst();
            BigDecimal factorAjusteAyg = tO_Factor_ajuste.getFactorAjusteAyg();
            tbDesagueIndustrialInspeccion.setFactorAjusteInspeccion(factorAjusteTotal);
            tbDesagueIndustrialInspeccion.setFactorAjusteDbo(factorAjusteDbo);
            tbDesagueIndustrialInspeccion.setFactorAjusteDqo(factorAjusteDqo);
            tbDesagueIndustrialInspeccion.setFactorAjusteSst(factorAjusteSst);
            tbDesagueIndustrialInspeccion.setFactorAjusteAyg(factorAjusteAyg);
            tbDesagueIndustrialInspeccion.setExcedeAnexo1(excedeAnexo1);

            TbUsuarioPotencialUnd tbUsuarioPotencialUnd = (TbUsuarioPotencialUnd) session.createNamedQuery("TbUsuarioPotencialUnd.findByIdCorrUsuarioPotencialUnd")
                    .setParameter("idCorrUsuarioPotencialUnd", idCorrUsuarioPotencialUnd)
                    .uniqueResult();
            if (tbUsuarioPotencialUnd == null) {
                throw new ExceptionComercial("USUARIO POTENCIAL VMA NO ENCONTRADO");
            }
            tbUsuarioPotencialUnd.setIdEstadoUsuaPotencialT(Parametro.idEstadoUsuaPotencialT_MONITOREADO.getInt());
            tbDesagueIndustrialInspeccion.setTbUsuarioPotencialUnd(tbUsuarioPotencialUnd);
            if (factorAjusteTotal.compareTo(new BigDecimal("0.00")) > 0) {
                if (facturarInmediato) {
                    tbDesagueIndustrialInspeccion.setIdEstadoDesagueIndustrialInspeccionT(Parametro.IdEstadoDesagueIndustrialInspeccionT_PENDIENTE.getVal());
                    mensaje = "PARA LA PROXIMA FACTURACION SE COBRARA DESAGUE INDUSTRIAL";
                } else {
                    tbDesagueIndustrialInspeccion.setIdEstadoDesagueIndustrialInspeccionT(Parametro.IdEstadoDesagueIndustrialInspeccionT_STANDBY.getVal());
                    mensaje = "EL DESAGUE INDUSTRIAL QUEDA EN MODO STAND BY";
                }

            } else {
                tbDesagueIndustrialInspeccion.setIdEstadoDesagueIndustrialInspeccionT(Parametro.IdEstadoDesagueIndustrialInspeccionT_NOAFECTOAFACTURACION.getVal());
            }
            if (tbDesagueIndustrialInspeccion.getIdCorrDesagueIndustrialInspeccion() == null) {//null es nuevo registro
                this.terminandoInspeccionesDesagueIndustrialSuministro(session, tbDesagueIndustrialInspeccion.getNumInscripcion(), facturarInmediato, null);
            }
            session.update(tbUsuarioPotencialUnd);
            session.flush();
            session.saveOrUpdate(tbDesagueIndustrialInspeccion);
            session.flush();
            tbDesagueIndustrialInspeccionAnexo02.setIdCorrDesagueIndustrialInspeccion(tbDesagueIndustrialInspeccion.getIdCorrDesagueIndustrialInspeccion());
            tbDesagueIndustrialInspeccionAnexo02.setExcedeAnexo2(excedeAnexo2);
            session.saveOrUpdate(tbDesagueIndustrialInspeccionAnexo02);
            session.flush();
            mapaFactor.put(tO_Factor_ajuste, mensaje);
            mapa.put(tbDesagueIndustrialInspeccion.getIdCorrDesagueIndustrialInspeccion(), mapaFactor);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
        return mapa;
    }

    private TO_Factor_ajuste calcularFactorAjuste(Session s, TbDesagueIndustrialInspeccion desagueIndustrialInspeccion) throws Exception {
        List<TbDesagueIndustrialRangos> listaRangosDesagueIndustrial = null;
        Boolean isDbo, isDqo, isSst, isAyg;
        BigDecimal suma_factor = new BigDecimal("0.00");
        BigDecimal factorAjusteDbo = new BigDecimal("0.00");
        BigDecimal factorAjusteDqo = new BigDecimal("0.00");
        BigDecimal factorAjusteSst = new BigDecimal("0.00");
        BigDecimal factorAjusteAyg = new BigDecimal("0.00");
        listaRangosDesagueIndustrial = s.createNamedQuery("TbDesagueIndustrialRangos.findAll").list();
        TO_Factor_ajuste tO_Factor_ajuste = new TO_Factor_ajuste();
        if (listaRangosDesagueIndustrial != null && !listaRangosDesagueIndustrial.isEmpty()) {
            for (TbDesagueIndustrialRangos temp : listaRangosDesagueIndustrial) {
                isDbo = Boolean.FALSE;
                isDqo = Boolean.FALSE;
                isSst = Boolean.FALSE;
                isAyg = Boolean.FALSE;
                BigDecimal cantidad = new BigDecimal("0.00");
                Long idCorrDesagueIndustrial = temp.getTbDesagueIndustrial().getIdCorrDesagueIndustrial();
                switch (idCorrDesagueIndustrial.intValue()) {
                    case 1:
                        cantidad = desagueIndustrialInspeccion.getDbo();
                        isDbo = Boolean.TRUE;
                        break;
                    case 2:
                        cantidad = desagueIndustrialInspeccion.getDqo();
                        isDqo = Boolean.TRUE;
                        break;
                    case 3:
                        cantidad = desagueIndustrialInspeccion.getSst();
                        isSst = Boolean.TRUE;
                        break;
                    case 4:
                        cantidad = desagueIndustrialInspeccion.getAyg();
                        isAyg = Boolean.TRUE;
                        break;
                }
                if (cantidad.compareTo(temp.getRangoMin()) >= 0 && cantidad.compareTo(temp.getRangoMax()) <= 0) {
                    suma_factor = suma_factor.add(temp.getFactorAjuste());
                    if (isDbo) {
                        factorAjusteDbo = factorAjusteDbo.add(temp.getFactorAjuste());
                    }
                    if (isDqo) {
                        factorAjusteDqo = factorAjusteDqo.add(temp.getFactorAjuste());
                    }
                    if (isSst) {
                        factorAjusteSst = factorAjusteSst.add(temp.getFactorAjuste());
                    }
                    if (isAyg) {
                        factorAjusteAyg = factorAjusteAyg.add(temp.getFactorAjuste());
                    }
                }
            }
        }
        tO_Factor_ajuste.setFactorAjusteDbo(factorAjusteDbo);
        tO_Factor_ajuste.setFactorAjusteDqo(factorAjusteDqo);
        tO_Factor_ajuste.setFactorAjusteSst(factorAjusteSst);
        tO_Factor_ajuste.setFactorAjusteAyg(factorAjusteAyg);
        tO_Factor_ajuste.setFactorAjusteTotal(suma_factor);
        return tO_Factor_ajuste;
    }

    @Override
    public List<TO_Desague_Industrial_Inspeccion> buscarInspeccionesDesagueIndustrialxSuministro(Long num_inscripcion) throws Exception {
        Session s = null;
        List<TbDesagueIndustrialInspeccion> listaTbDesagueIndustrialInspeccion = null;
        List<TO_Desague_Industrial_Inspeccion> listaTODesagueIndustrialInspeccion = null;
        try {
            s = Sesion.getSesionComercial();
            listaTbDesagueIndustrialInspeccion = administrarConexionDAOLocal.obtenerTbDesagueIndustrialXNumInscripcion(s, num_inscripcion);
            listaTODesagueIndustrialInspeccion = this.convierteListaTbDesagueIndustrialInspeccionTO(listaTbDesagueIndustrialInspeccion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaTODesagueIndustrialInspeccion;
    }

    private List<TO_Desague_Industrial_Inspeccion> convierteListaTbDesagueIndustrialInspeccionTO(List<TbDesagueIndustrialInspeccion> listaTbDesagueIndustrialInspeccion) {
        List<TO_Desague_Industrial_Inspeccion> listaTODesagueIndustrialInspeccion = new ArrayList<TO_Desague_Industrial_Inspeccion>();
        if (listaTbDesagueIndustrialInspeccion != null && !listaTbDesagueIndustrialInspeccion.isEmpty()) {
            for (TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion : listaTbDesagueIndustrialInspeccion) {
                listaTODesagueIndustrialInspeccion.add(this.convierteTODesagueIndustrialInspeccion(tbDesagueIndustrialInspeccion));
            }
        }
        return listaTODesagueIndustrialInspeccion;
    }

    private TO_Desague_Industrial_Inspeccion convierteTODesagueIndustrialInspeccion(TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion) {
        TO_Desague_Industrial_Inspeccion todii = new TO_Desague_Industrial_Inspeccion();
        if (tbDesagueIndustrialInspeccion != null) {
            todii.setIdCorrDesagueIndustrialInspeccion(tbDesagueIndustrialInspeccion.getIdCorrDesagueIndustrialInspeccion());
            todii.setFechaInspeccion(new Fecha(tbDesagueIndustrialInspeccion.getFechaInspeccion()).getFecha());
            todii.setFechaComunicacionResultados(new Fecha(tbDesagueIndustrialInspeccion.getFecha_comunicacion_resultados()).getFecha());
            Fecha hora = new Fecha(tbDesagueIndustrialInspeccion.getHoraInspeccion());
            hora.setDateFormat(Fecha.HORA_FORMAT_BD);
            todii.setHoraInspeccion(hora.getFecha());
            todii.setDbo(tbDesagueIndustrialInspeccion.getDbo());
            todii.setDqo(tbDesagueIndustrialInspeccion.getDqo());
            todii.setAyg(tbDesagueIndustrialInspeccion.getAyg());
            todii.setSst(tbDesagueIndustrialInspeccion.getSst());
            todii.setFactorAjusteInspeccion(tbDesagueIndustrialInspeccion.getFactorAjusteInspeccion());
            Parametro param = Parametro.getDesagueIndustrialInspeccion(tbDesagueIndustrialInspeccion.getIdEstadoDesagueIndustrialInspeccionT());
            todii.setIdEstadoDesagueIndustrial(tbDesagueIndustrialInspeccion.getIdEstadoDesagueIndustrialInspeccionT());
            todii.setDescripcionEstadoDesagueIndustrial(param.getDescripcion());
            todii.setFechaRegistro(new Fecha(tbDesagueIndustrialInspeccion.getFechaRegistro()).getFecha());
            todii.setIdTipoTomaMuestra(tbDesagueIndustrialInspeccion.getIdTipoTomaMuestraT());
            todii.setFactorAjusteInspeccionDbo(tbDesagueIndustrialInspeccion.getFactorAjusteDbo());
            todii.setFactorAjusteInspeccionDqo(tbDesagueIndustrialInspeccion.getFactorAjusteDbo());
            todii.setFactorAjusteInspeccionSst(tbDesagueIndustrialInspeccion.getFactorAjusteSst());
            todii.setFactorAjusteInspeccionAyg(tbDesagueIndustrialInspeccion.getFactorAjusteAyg());
            todii.setDniOperador(tbDesagueIndustrialInspeccion.getDniOperador());
            todii.setNombreOperador(tbDesagueIndustrialInspeccion.getNombresApellidosOperador());
            if (tbDesagueIndustrialInspeccion.getTbUsuarioPotencialUnd() != null) {
                todii.setIdCorrUsuarioPotencialUnd(tbDesagueIndustrialInspeccion.getTbUsuarioPotencialUnd().getIdCorrUsuarioPotencialUnd());
            }
            todii.setLaboratorioAcreditado(tbDesagueIndustrialInspeccion.getLaboratorioAcreditado());
            todii.setNumInformeEnsayo(tbDesagueIndustrialInspeccion.getNumInformeEnsayo());
            todii.setUrlArchivo(tbDesagueIndustrialInspeccion.getUrlArchivo());
        }
        return todii;
    }

    @Override
    public TO_Desague_Industrial_Inspeccion buscarUltimoInspeccionesDesagueIndustrialxSuministro(Long num_inscripcion) throws Exception {
        Session s = null;
        TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion = null;
        TO_Desague_Industrial_Inspeccion tO_Desague_Industrial_Inspeccion = null;
        try {
            s = Sesion.getSesionComercial();
            
            String hql = """
            		FROM TbDesagueIndustrialInspeccion as o 
            		WHERE o.numInscripcion = :numInscripcion 
            		ORDER BY o.idCorrDesagueIndustrialInspeccion DESC
            		""";
            
            tbDesagueIndustrialInspeccion = (TbDesagueIndustrialInspeccion) s.createQuery(" ")
                    .setParameter("numInscripcion", num_inscripcion)
                    .setMaxResults(1)
                    .uniqueResult();
            tO_Desague_Industrial_Inspeccion = this.convierteTODesagueIndustrialInspeccion(tbDesagueIndustrialInspeccion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_Desague_Industrial_Inspeccion;
    }

    @Override
    public TbDesagueIndustrialInspeccion buscarInspeccionesDesagueIndustrial(Long idCorrInspeccionDesagueIndustrial) throws Exception {
        Session s = null;
        TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion = null;
        try {
            s = Sesion.getSesionComercial();
            
            String hql = """
            		FROM TbDesagueIndustrialInspeccion t 
            		WHERE t.idCorrDesagueIndustrialInspeccion = :idCorrInspeccionDesagueIndustrial
            		""";
            
            tbDesagueIndustrialInspeccion = (TbDesagueIndustrialInspeccion) s.createQuery(hql)
                    .setParameter("idCorrInspeccionDesagueIndustrial", idCorrInspeccionDesagueIndustrial)
                    .setMaxResults(1)
                    .uniqueResult();
            if (tbDesagueIndustrialInspeccion == null) {
                throw new ExceptionComercial("TOMA DE MUESTRA UND NO ENCONTRADO");
            }
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbDesagueIndustrialInspeccion;
    }

    @Override
    public String actualizarEstadoSubirArchivosInspeccionesDesagueIndustrial(List<TO_TransferDesagueIndustrial> listaTO_TransferDesagueIndustrial) throws Exception {
        Session session = null;
        String mensaje = "";
        Transaction tx = null;
        try {
            if (listaTO_TransferDesagueIndustrial != null && !listaTO_TransferDesagueIndustrial.isEmpty()) {
                session = Sesion.getSesionComercial();
                tx = session.beginTransaction();
                tx.begin();
                for (TO_TransferDesagueIndustrial tO_TransferDesagueIndustrial : listaTO_TransferDesagueIndustrial) {
                    boolean actualizarRegistro = Boolean.FALSE;
                    TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion = (TbDesagueIndustrialInspeccion) session.createNamedQuery("TbDesagueIndustrialInspeccion.findByIdCorrDesagueIndustrialInspeccion")
                            .setParameter("idCorrDesagueIndustrialInspeccion", tO_TransferDesagueIndustrial.getIdCorrDesagueIndustrialInspeccion())
                            .uniqueResult();
                    if (tbDesagueIndustrialInspeccion == null) {
                        throw new ExceptionComercial("INSPECCIÓN DE DESAGÚE INDUSTRIAL NO ENCONTRADA");
                    }
                    if (tO_TransferDesagueIndustrial.isFacturar() && tbDesagueIndustrialInspeccion.getIdEstadoDesagueIndustrialInspeccionT().equals(Parametro.IdEstadoDesagueIndustrialInspeccionT_STANDBY.getVal())) {
                        tbDesagueIndustrialInspeccion.setIdEstadoDesagueIndustrialInspeccionT(Parametro.IdEstadoDesagueIndustrialInspeccionT_PENDIENTE.getVal());
                        this.terminandoInspeccionesDesagueIndustrialSuministro(session, tbDesagueIndustrialInspeccion.getNumInscripcion(), tO_TransferDesagueIndustrial.isFacturar(), tbDesagueIndustrialInspeccion.getIdCorrDesagueIndustrialInspeccion());
                        actualizarRegistro = Boolean.TRUE;
                    }
                    if (tO_TransferDesagueIndustrial.getMultiPartFile() != null) {
                        String urlArchivo = huaweiClienteServicio.uploadFileTos3bucketVMA(tO_TransferDesagueIndustrial.getMultiPartFile());
                        tbDesagueIndustrialInspeccion.setUrlArchivo(urlArchivo);
                        actualizarRegistro = Boolean.TRUE;
                    }
                    if (actualizarRegistro) {
                        session.update(tbDesagueIndustrialInspeccion);
                        session.flush();
                    }
                }
            }
            tx.commit();
            mensaje = "ACTUALIZACIÓN SATISFACTORIA DE LA INSPECCIÓN DE DESAGÚE INDUSTRIAL";
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
        return mensaje;
    }

    private void terminandoInspeccionesDesagueIndustrialSuministro(Session session, Long numInscripcion, boolean facturarInmediato, Long idDesagueIndustrialInspeccionAExcluir) {
        List<TbDesagueIndustrialInspeccion> lTbDesIndInsp = administrarConexionDAOLocal.obtenerTbDesagueIndustrialXNumInscripcion(session, numInscripcion);
        if (lTbDesIndInsp != null) {
            for (TbDesagueIndustrialInspeccion tbDesaIndInsp : lTbDesIndInsp) {
                if (idDesagueIndustrialInspeccionAExcluir == null || tbDesaIndInsp.getIdCorrDesagueIndustrialInspeccion() != idDesagueIndustrialInspeccionAExcluir) {
                    if (!tbDesaIndInsp.getIdEstadoDesagueIndustrialInspeccionT().equals(Parametro.IdEstadoDesagueIndustrialInspeccionT_TERMINADA.getVal())) {
                        if (facturarInmediato) {
                            tbDesaIndInsp.setIdEstadoDesagueIndustrialInspeccionT(Parametro.IdEstadoDesagueIndustrialInspeccionT_TERMINADA.getVal());
                            session.update(tbDesaIndInsp);
                            session.flush();
                        } else if (tbDesaIndInsp.getIdEstadoDesagueIndustrialInspeccionT().equals(Parametro.IdEstadoDesagueIndustrialInspeccionT_STANDBY.getVal())) {
                            tbDesaIndInsp.setIdEstadoDesagueIndustrialInspeccionT(Parametro.IdEstadoDesagueIndustrialInspeccionT_TERMINADA.getVal());
                            session.update(tbDesaIndInsp);
                            session.flush();
                        }
                    }
                }
            }
        }
    }

    @Override
    public TO_HistoricoInspeccionesUnd buscarInspeccionesUNDxSuministro(Long num_inscripcion) throws Exception {
        Session s = null;
        TO_HistoricoInspeccionesUnd historicoInspeccionesUnd = new TO_HistoricoInspeccionesUnd();
        List<TbUsuarioPotencialInspeccionado> tbUsuarioPotencialInspeccionado = null;
        List<TO_InspeccionUnd> listaTOInspeccionUnd = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = (TbSuministro) s.createNamedQuery("TbSuministro.findByNumInscripcion").setParameter("numInscripcion", num_inscripcion).uniqueResult();
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }
            tbUsuarioPotencialInspeccionado = s.createQuery("FROM TbUsuarioPotencialInspeccionado t WHERE t.tbSuministro = :numInscripcion")
                    .setParameter("numInscripcion", num_inscripcion)
                    .list();
            if (tbUsuarioPotencialInspeccionado == null) {
                throw new ExceptionComercial("TOMA DE MUESTRA UND NO ENCONTRADO");
            }
            listaTOInspeccionUnd = this.convierteListaInspeccionUndTO(tbUsuarioPotencialInspeccionado);
            historicoInspeccionesUnd.setNumInscripcion(tbSuministro.getNumInscripcion());
            historicoInspeccionesUnd.setNombreTitularSuministro(tbSuministro.getNombreTitularSuministro());
            historicoInspeccionesUnd.setDireccionPredio(tbSuministro.getDireccionPredio());
            historicoInspeccionesUnd.setCategoria(tbSuministro.getDescCategoria());
            historicoInspeccionesUnd.setListaTOInspeccionUnd(listaTOInspeccionUnd);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return historicoInspeccionesUnd;

    }

    private List<TO_InspeccionUnd> convierteListaInspeccionUndTO(List<TbUsuarioPotencialInspeccionado> listaTbUsuarioPotencialInspeccionado) {
        List<TO_InspeccionUnd> TO_InspeccionUnd = new ArrayList<TO_InspeccionUnd>();
        if (listaTbUsuarioPotencialInspeccionado != null && !listaTbUsuarioPotencialInspeccionado.isEmpty()) {
            for (TbUsuarioPotencialInspeccionado tbUsuarioPotencialInspeccionado : listaTbUsuarioPotencialInspeccionado) {
                TO_InspeccionUnd.add(this.convierteTOIncidencia(tbUsuarioPotencialInspeccionado));
            }
        }
        return TO_InspeccionUnd;
    }

    private TO_InspeccionUnd convierteTOIncidencia(TbUsuarioPotencialInspeccionado tbUsuarioPotencialInspeccionado) {
        TO_InspeccionUnd incidencia = new TO_InspeccionUnd();
        if (tbUsuarioPotencialInspeccionado != null) {
            incidencia.setIdCorrUsuarioPotenciaUnd(tbUsuarioPotencialInspeccionado.getTbUsuarioPotencialUnd().getIdCorrUsuarioPotencialUnd());
            incidencia.setIdCorrUsuarioPotencialInspeccionado(tbUsuarioPotencialInspeccionado.getIdCorrUsuarioPotencialInspeccionado());
            incidencia.setNombreComercial(tbUsuarioPotencialInspeccionado.getNombreComercial());
            incidencia.setCiiu(tbUsuarioPotencialInspeccionado.getCodCiiu() + "-" + tbUsuarioPotencialInspeccionado.getDescripcionCiiu());
            incidencia.setFechaInspeccion(new Fecha(tbUsuarioPotencialInspeccionado.getFechaInspeccion()).getFecha());
            incidencia.setFechaRegistro(new Fecha(tbUsuarioPotencialInspeccionado.getFechaRegistro()).getFecha());
        }
        return incidencia;
    }

    @Override
    public Long registrarAsignacionPlazoUnd(TO_Usuario_Potencial_Asignacion_Plazos ap) throws Exception {
        Session s = null;
        Transaction tx = null;
        Long numAsignacion;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            TbUsuarioPotencialAsignacionPlazos tbUsuarioPotencialAmpliacionPlazos = new TbUsuarioPotencialAsignacionPlazos();
            tbUsuarioPotencialAmpliacionPlazos.setIdTipoControlT(ap.getIdTipoControlT());
            tbUsuarioPotencialAmpliacionPlazos.setIdCorrUsuarioPotencialUnd(ap.getIdCorrUsuarioPotencialVMA());
            tbUsuarioPotencialAmpliacionPlazos.setNumCarta(ap.getNumCarta());
            String urlArchivoCarta = huaweiClienteServicio.uploadFileTos3bucketVMA(ap.getMultiPartFileCarta());
            tbUsuarioPotencialAmpliacionPlazos.setArchivoCarta(urlArchivoCarta);
            tbUsuarioPotencialAmpliacionPlazos.setFechaNotificacion(ap.getFechaNotificacion());
            tbUsuarioPotencialAmpliacionPlazos.setFechaPlazoMaximoNotificacion(ap.getFechaPlazoMaximoNotificacion());
            tbUsuarioPotencialAmpliacionPlazos.setFlagEntregoDocumentos(ap.getFlagEntregoDocumentos());
            tbUsuarioPotencialAmpliacionPlazos.setObservacion(ap.getObservacion().toUpperCase());
            if (ap.getFlagEntregoDocumentos()) {
                String urlArchivoAdjunto = huaweiClienteServicio.uploadFileTos3bucketVMA(ap.getMultiPartFileAdjunto());
                tbUsuarioPotencialAmpliacionPlazos.setDocumentoAdjunto(urlArchivoAdjunto);
            }
            if (Parametro.idTipoControlObstaculizacion.getVal().equals(ap.getIdTipoControlT())) {
                String urlArchivoAdjunto = huaweiClienteServicio.uploadFileTos3bucketVMA(ap.getMultiPartFileActa());
                tbUsuarioPotencialAmpliacionPlazos.setActaDocumentoAdjunto(urlArchivoAdjunto);
            }
            tbUsuarioPotencialAmpliacionPlazos.setFlagAmpliacionPlazo(Boolean.FALSE);
            tbUsuarioPotencialAmpliacionPlazos.setIdEstadoSituacionalT(ap.getIdEstadoSituacional());
            tbUsuarioPotencialAmpliacionPlazos.setFechaRegistro(new Fecha().getDate());
            tbUsuarioPotencialAmpliacionPlazos.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            s.persist(tbUsuarioPotencialAmpliacionPlazos);
            s.flush();
            tx.commit();
            numAsignacion = tbUsuarioPotencialAmpliacionPlazos.getIdCorrUsuarioPotencialAsignacionPlazos();
        } catch (Exception re) {
            if (tx != null) {
                tx.rollback();
            }
            throw re;
        } finally {
            Sesion.cerrarSession(s);
        }
        return numAsignacion;
    }

    @Override
    public Date obtenerFechaDiasHabiles(Date fechaInicio, Integer cantidadDias) throws Exception {
        Session s = null;
        Transaction tx = null;
        Date fecha;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            fecha = (Date) s.createQuery("select * from acosta_obtener_fecha_solo_dias_habiles(:fechaInicio,:cantidadDias)")
                    .setParameter("fechaInicio", fechaInicio)
                    .setParameter("cantidadDias", cantidadDias)
                    .uniqueResult();
            if (fecha == null) {
                throw new ExceptionComercial("ERROR LA FECHA NO SE ENCUENTRA REGISTRADA EN NUESTRO CALENDARIO");
            }
        } catch (Exception re) {
            if (tx != null) {
                tx.rollback();
            }
            throw re;
        } finally {
            Sesion.cerrarSession(s);
        }
        return fecha;
    }

    @Override
    public TO_UsuarioPotencialVerificacionVMA obtenerUndAPControlDocumentacion(Long idCorrUsuarioPotencia) throws Exception {
        Session s = null;
        Transaction tx = null;
        TO_UsuarioPotencialVerificacionVMA toUPV;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            TbUsuarioPotencialUnd tbUsuarioPotencialUnd = (TbUsuarioPotencialUnd) s.createNamedQuery("TbUsuarioPotencialUnd.findByIdCorrUsuarioPotencialUnd").setParameter("idCorrUsuarioPotencialUnd", idCorrUsuarioPotencia).uniqueResult();
            if (tbUsuarioPotencialUnd == null) {
                throw new ExceptionComercial("USUARIO POTENCIAL VMA NO ENCONTRADO");
            }
            TbSuministro tbSuministro = (TbSuministro) s.createNamedQuery("TbSuministro.findByNumInscripcion").setParameter("numInscripcion", tbUsuarioPotencialUnd.getNumInscripcion()).uniqueResult();
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }
            toUPV = new TO_UsuarioPotencialVerificacionVMA();
            TbDesagueIndustrialInspeccion tbdii = (TbDesagueIndustrialInspeccion) s.createNamedQuery("TbDesagueIndustrialInspeccion.findByPrueba").setParameter("tbUsuarioPotencialUnd", idCorrUsuarioPotencia).setMaxResults(1).uniqueResult();
            if (tbdii == null) {
                throw new ExceptionComercial("AUN NO SE HAN REGISTRADO LOS RESULTADOS");
            }

            TbDesagueIndustrialInspeccionAnexo02 tbdii2 = (TbDesagueIndustrialInspeccionAnexo02) s.createNamedQuery("TbDesagueIndustrialInspeccionAnexo02.findByIdCorrDesagueIndustrialInspeccion").setParameter("idCorrDesagueIndustrialInspeccion", tbdii.getIdCorrDesagueIndustrialInspeccion()).uniqueResult();

            toUPV.setNumInscripcion(tbUsuarioPotencialUnd.getNumInscripcion());
            toUPV.setDescCategoria(tbUsuarioPotencialUnd.getDescripcionCategoria());
            toUPV.setIdCorrUsuarioPotencialVMA(idCorrUsuarioPotencia);
            toUPV.setCodCiiu(tbUsuarioPotencialUnd.getCodCiiu());
            toUPV.setDescCiiu(tbUsuarioPotencialUnd.getDescripcionCiiu());
            toUPV.setExcedeAnexo1(tbdii.getExcedeAnexo1());
            toUPV.setTitular(tbSuministro.getNombreTitularSuministro());
            toUPV.setDireccion(tbSuministro.getDireccionPredio());
            Parametro param = Parametro.getTipoEstadoUsuarioPotencialVMA(String.valueOf(tbUsuarioPotencialUnd.getIdEstadoUsuaPotencialT()));
            toUPV.setDescEstadoUsuarioVma(param.getDescripcion());
            //          

            if (!tbdii2.getExcedeAnexo2()) {
                throw new ExceptionComercial("UND NO EXCEDE EL ANEXO 2");
            }

            if (tbdii2 != null) {
                toUPV.setExcedeAnexo2(tbdii2.getExcedeAnexo2());
            }
            if (toUPV == null) {
                throw new ExceptionComercial("ERROR NO SE ENCUENTRA USUARIO POTENCIAL");
            }
        } catch (Exception re) {
            if (tx != null) {
                tx.rollback();
            }
            throw re;
        } finally {
            Sesion.cerrarSession(s);
        }
        return toUPV;
    }

    @Override
    public TO_Usuario_Potencial_Asignacion_Plazos buscarAsignacionPlazoUnd(Long numAsignacionPlazo) throws Exception {
        Session s = null;
        Transaction tx = null;
        TbUsuarioPotencialAsignacionPlazos tbupap;
        TO_Usuario_Potencial_Asignacion_Plazos undAsignacion;
        System.out.println("........................" + numAsignacionPlazo);
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            tbupap = (TbUsuarioPotencialAsignacionPlazos) s.createNamedQuery("TbUsuarioPotencialAsignacionPlazos.findByIdCorrUsuarioPotencialAsignacionPlazos").setParameter("idCorrUsuarioPotencialAsignacionPlazos", numAsignacionPlazo).uniqueResult();
            if (tbupap == null) {
                throw new ExceptionComercial("EL NUMERO DE ASIGNACION DE PLAZO UND NO EXISTE");
            }
            if ((tbupap.getIdTipoControlT().trim()).equals(Parametro.idTipoControlObstaculizacion.getInt() + "")) {
                throw new ExceptionComercial("LA ASIGNACIÓN DE PLAZO Nro " + numAsignacionPlazo + " NO LE CORRESPONDE AMPLIACION POR SER OBSTACILIZACIÓN");
            }

            if (tbupap.getFlagAmpliacionPlazo()) {
                throw new ExceptionComercial("EL USUARIO YA TUVO UNA AMPLIACION DE PLAZO CON FECHA " + tbupap.getFechaAmpliacion());
            }
            Integer dias = Fecha.numeroDeDiasEntreFechas(tbupap.getFechaPlazoMaximoNotificacion(), (new Date()));
            System.out.println("===>" + dias);
            if (dias <= 0) {
                throw new ExceptionComercial("EL USUARIO AUN ESTA DENTRO DEL PLAZO MAXIMO DE NOTIFICACIÓN FECHA:" + tbupap.getFechaPlazoMaximoNotificacion());
            }
            undAsignacion = new TO_Usuario_Potencial_Asignacion_Plazos();
            undAsignacion.setIdCorrUsuarioPotencialVMA(tbupap.getIdCorrUsuarioPotencialUnd());
            undAsignacion.setFechaNotificacion(new Fecha(tbupap.getFechaNotificacion()).getDate());
            undAsignacion.setFechaPlazoMaximoNotificacion(new Fecha(tbupap.getFechaPlazoMaximoNotificacion()).getDate());
            undAsignacion.setIdCorrUsuarioPotencialAmpliacionPlazos(numAsignacionPlazo);
            undAsignacion.setNumCarta(tbupap.getNumCarta());
            undAsignacion.setIdEstadoSituacional(tbupap.getIdEstadoSituacionalT() + "");
        } catch (Exception re) {
            if (tx != null) {
                tx.rollback();
            }
            throw re;
        } finally {
            Sesion.cerrarSession(s);
        }
        return undAsignacion;
    }

    @Override
    public String ampliarPlazoUnd(Long numAsignacionPlazo, Date fecha_ampliacion, String observacion_autorizacion) throws Exception {
        Session s = null;
        Transaction tx = null;
        String mensaje = "";
        TbUsuarioPotencialAsignacionPlazos tbupap;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            System.out.println(numAsignacionPlazo + "--------eeee--------" + fecha_ampliacion + "-----------" + observacion_autorizacion);
            tbupap = (TbUsuarioPotencialAsignacionPlazos) s.createNamedQuery("TbUsuarioPotencialAsignacionPlazos.findByIdCorrUsuarioPotencialAsignacionPlazos").setParameter("idCorrUsuarioPotencialAsignacionPlazos", numAsignacionPlazo).uniqueResult();
            if (tbupap == null) {
                throw new ExceptionComercial("EL NUMERO DE ASIGNACION DE PLAZO UND NO EXISTE");
            }
            if (tbupap.getFlagAmpliacionPlazo()) {
                throw new ExceptionComercial("EL USUARIO YA TUVO UNA AMPLIACION DE PLAZO CON FECHA " + tbupap.getFechaAmpliacion());
            }
            tbupap.setFechaAmpliacion(fecha_ampliacion);
            tbupap.setFlagAmpliacionPlazo(Boolean.TRUE);
            tbupap.setObservacionAmpliacion(observacion_autorizacion);
            tbupap.setFechaRegistroAmpliacion(new Fecha().getDate());
            tbupap.setIdUsuarioRegistroAmpliacion(servicioUsuario.getDniUsuario());
            s.merge(tbupap);
            s.flush();
            tx.commit();
            mensaje = "SE AMPLIÁ CORRECTAMENTE LA FECHA DE LA ASIGNACIÓN DE PLAZOS Nro" + numAsignacionPlazo;
        } catch (Exception re) {
            if (tx != null) {
                tx.rollback();
                mensaje = re.getMessage();
            }
            throw re;
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }

    @Override
    public Boolean verificarCartaUsuarioUnd(Long numInscripcion, Integer numCarta) throws Exception {
        TableBeanBinding_datosUsuarioSuministroUND tableBeanBinding_datosUserUND = null;
        Session s = null;
        Transaction tx = null;
        String mensaje = "";
        boolean sigue = false;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            TbSuministro tbSuministro = s.createNamedQuery("TbSuministro.findByNumInscripcion", TbSuministro.class)
                .setParameter("numInscripcion", numInscripcion)
                .uniqueResult();
            
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }
            // parametrizado para luego poder traer listas
            tableBeanBinding_datosUserUND = s.createNamedQuery("TableBeanBinding_UsuarioUND.buscar_cliente_vma", TableBeanBinding_datosUsuarioSuministroUND.class)
        		.setParameter("numInscripcion", numInscripcion)
        		.uniqueResult();
            
            if (tableBeanBinding_datosUserUND == null) {
                throw new ExceptionComercial("SUMINISTRO NO ES UN USUARIO POTENCIAL");
            }
            switch (numCarta) {
                case 1:
                case 3:
                case 5:
                case 6:
                case 7:
                    if (tableBeanBinding_datosUserUND.getParametros_anexo1() == null || tableBeanBinding_datosUserUND.getParametros_anexo2() == null) {
                        sigue = false;
                        throw new ExceptionComercial("SUMINISTRO NO EXCEDE LOS ANEXOS 1 Y 2");
                    } else {
                        sigue = true;
                    }
                    break;
                case 2:
                case 4:
                    sigue = true;
                    break;
            }
            System.out.println(tableBeanBinding_datosUserUND.getParametros_anexo1() + "---------------------" + tableBeanBinding_datosUserUND.getParametros_anexo2() + "--------------" + numCarta);
        } catch (Exception re) {
            if (tx != null) {
                tx.rollback();
                mensaje = re.getMessage();
            }
            throw re;
        } finally {
            Sesion.cerrarSession(s);
        }
        return sigue;
    }

    @Override
    public TableBeanBinding_UndCorteReaperturaVMA verificarUsuarierificaroUndCorteReapertura(Long idCorrUsuarioPotencial, String tipoAccion) throws Exception {
        Session s = null;
        Transaction tx = null;
        TableBeanBinding_UndCorteReaperturaVMA tbupap;
        TbUsuarioPotencialAsignacionPlazos asignacionPlazo;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            TbUsuarioPotencialUnd tbUsuarioPotencialUnd = (TbUsuarioPotencialUnd) s.createNamedQuery("TbUsuarioPotencialUnd.findByIdCorrUsuarioPotencialUnd").setParameter("idCorrUsuarioPotencialUnd", idCorrUsuarioPotencial).uniqueResult();
            if (tbUsuarioPotencialUnd == null) {
                throw new ExceptionComercial("USUARIO POTENCIAL VMA NO ENCONTRADO");
            }
            if (tbUsuarioPotencialUnd.getIdEstadoUsuaPotencialT() < Parametro.idEstadoUsuaPotencialT_MONITOREADO.getInt()) {
                throw new ExceptionComercial("USUARIO POTENCIAL VMA AUN NO HA SIDO MONITOREADO");
            }
            //validando que haya tenido asignacion de plazo
            System.out.println("tipoAccion================>"+tipoAccion);
            asignacionPlazo = (TbUsuarioPotencialAsignacionPlazos) s.createNamedQuery("TbUsuarioPotencialAsignacionPlazos.findByIdUndTipoControl").setParameter("idCorrUsuarioPotencialUnd", idCorrUsuarioPotencial).setParameter("idTipoControlT", tipoAccion).setMaxResults(1).uniqueResult();
            if (asignacionPlazo == null) {
                throw new ExceptionComercial("AUN NO SE HA REALIZADO NINGUN TIPO DE CONTROL SELECCIONADO AL UND Nro " + idCorrUsuarioPotencial);
            }
            TbAccion tbAccion=(TbAccion) s.createNamedQuery("TbAccion.findByUndTipoControl").setParameter("tbUsuarioPotencialUnd", idCorrUsuarioPotencial).setParameter("tipoControl", tipoAccion).setMaxResults(1).uniqueResult();
            if(tbAccion!=null){
                TbResultados tbResultados=(TbResultados) s.createNamedQuery("TbResultados.findByIdAccion").setParameter("idAccion", tbAccion.getIdAccion()).uniqueResult();
                if(tbResultados!=null){
                    if(Boolean.FALSE.equals(tbResultados.getFlagEjecutada())){
                        throw new ExceptionComercial("EL USUARIO POTENCIAL YA TIENE UNA ACCION REALIZADA CON IMPEDIMENTO");
                    }
                }else{
                    throw new ExceptionComercial("EL USUARIO POTENCIAL YA TIENE ACCIONES GENERADAS PARA EL TIPO DE CONTROL SELECCIONADO");
                }
            }
            //validando si ya ya se le ha registrado el corte
            tbupap = s.createNamedQuery("TableBeanBinding_UndCorteReaperturaVMA.spObtenerUsuarioCorteReapertura", TableBeanBinding_UndCorteReaperturaVMA.class)
                    .setParameter("idCorrUsuarioPotencial", idCorrUsuarioPotencial)
                    .uniqueResult();
            
            if (tbupap == null) {
                throw new ExceptionComercial("EL UND NO CUMPLE LOS REQUERISITOS");
            }

        } catch (Exception re) {
            if (tx != null) {
                tx.rollback();
            }
            throw re;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbupap;
    }

    @Override
    public boolean registraCierreReaperturaDeServiciosVMA(List<ObjetoRegistrarAccion> listaObjetoRegistrarAccion, Long idCorrUsuarioPotencialUnd) throws Exception {
        boolean registroSatisfactorio = Boolean.FALSE;
        Session sesion = null;
        Transaction tx = null;
        try {
            System.out.println("----------------------------------");
            sesion = Sesion.getSesionComercial();
            tx = sesion.beginTransaction();
            tx.begin();
            TbUsuarioPotencialUnd tbUsuarioPotencialUnd = (TbUsuarioPotencialUnd) sesion.createNamedQuery("TbUsuarioPotencialUnd.findByIdCorrUsuarioPotencialUnd")
                    .setParameter("idCorrUsuarioPotencialUnd", idCorrUsuarioPotencialUnd)
                    .uniqueResult();
            if (tbUsuarioPotencialUnd == null) {
                throw new ExceptionComercial("USUARIO POTENCIAL VMA NO ENCONTRADO");
            }
            
            registroSatisfactorio = this.registrarAccionesBusinessLocal.registraAccionesIndividuales(sesion, listaObjetoRegistrarAccion, tbUsuarioPotencialUnd);
            tx.commit();
        } catch (Exception re) {
            if (tx != null) {
                tx.rollback();
            }
            throw re;
        } finally {
            Sesion.cerrarSession(sesion);
        }

        return registroSatisfactorio;
    }
}
