/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ecoeficiencia.business;

import comercial.entity.TbFichaEcoeficiencia;
import comercial.entity.TbFichaEcoeficienciaDetalle;
import comercial.entity.TbFichaEcoeficienciaEdicionAutorizada;
import comercial.entity.TbFichaEcoeficienciaPeriodo;
import comercial.entity.TbUsuarioEcoeficiencia;
import comercial.helper.Sesion;
import ecoeficiencia.dao.AdministrarFichaEcoeficienciaLocal;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.Ses;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import seguridad.servicios.ServicioUsuario;
import servicio.AmazonClienteServicioImpl;
import to.TO_DetalleFichaEcoeficiencia;
import to.TO_FichaEcoeficiencia;
import to.TO_FichaEcoeficienciaDetalle;

/**
 *
 * @author jacos
 */
@Service
public class BusinessEcoeficiencia implements BusinessEcoeficienciaLocal {

    private AdministrarFichaEcoeficienciaLocal administrarFichaEcoeficienciaLocal;
    
    private ServicioUsuario servicioUsuario;
    
    private AmazonClienteServicioImpl amazonClienteServicioImpl;

    public AdministrarFichaEcoeficienciaLocal getAdministrarFichaEcoeficienciaLocal() {
        return administrarFichaEcoeficienciaLocal;
    }

    public void setAdministrarFichaEcoeficienciaLocal(AdministrarFichaEcoeficienciaLocal administrarFichaEcoeficienciaLocal) {
        this.administrarFichaEcoeficienciaLocal = administrarFichaEcoeficienciaLocal;
    }

    @Override
    public String registrarFichaEcoeficiencia(int anio, int mes, String idUsuarioEcoeficiencia, String dniResponsable, String nombreResponsable, List<TO_DetalleFichaEcoeficiencia> listaTO_DetalleFichaEcoeficiencia) throws Exception {
        Session s = null;
        String mensaje = "";
        Transaction tx = null;
        try {
            if (listaTO_DetalleFichaEcoeficiencia != null && !listaTO_DetalleFichaEcoeficiencia.isEmpty()) {
                s = Sesion.getSesionComercial();
                tx = Ses.beginTransaction(s);
                
                TbUsuarioEcoeficiencia tbUsuarioEcoeficiencia = (TbUsuarioEcoeficiencia) s.createNamedQuery("TbUsuarioEcoeficiencia.findByIdUsuarioEcoeficiencia")
                        .setParameter("idUsuarioEcoeficiencia", Short.parseShort(idUsuarioEcoeficiencia))
                        .uniqueResult();
                if (tbUsuarioEcoeficiencia == null) {
                    throw new ExceptionComercial("USUARIO DE ECOEFICIENCIA NO ENCONTRADO");
                }
                TbFichaEcoeficienciaPeriodo tbFichaEcoefienciaPeriodo = (TbFichaEcoeficienciaPeriodo) s.createNamedQuery("TbFichaEcoeficienciaPeriodo.findByAnioMes")
                        .setParameter("idPeriodoAnio", anio)
                        .setParameter("idPeriodoMes", mes)
                        .uniqueResult();
                if (tbFichaEcoefienciaPeriodo == null) {
                    throw new ExceptionComercial("PERIODO DE ECOEFICIENCIA NO ENCONTRADO");
                }
                if (tbFichaEcoefienciaPeriodo.getFlagCerrado()) {
                    throw new ExceptionComercial("PERIODO DE ECOEFICIENCIA SE ENCUENTRA CERRADO");
                }
                TbFichaEcoeficiencia tbFichaEcoeficienciaExistente = (TbFichaEcoeficiencia) s.createNamedQuery("TbFichaEcoeficiencia.findByAnioMesUsuarioEcoeficiencia")
                        .setParameter("anio", (short) anio)
                        .setParameter("mes", (short) mes)
                        .setParameter("idUsuarioEcoeficiencia", Short.parseShort(idUsuarioEcoeficiencia))
                        .uniqueResult();
                if (tbFichaEcoeficienciaExistente != null) {
                    throw new ExceptionComercial("YA HA REGISTRADO UNA FICHA DE ECOEFICIENCIA PARA EL PERIODO Y USUARIO SELECCIONADO");
                }
                TbFichaEcoeficiencia tbFichaEcoeficiencia = new TbFichaEcoeficiencia();
                tbFichaEcoeficiencia.setAnio((short) anio);
                tbFichaEcoeficiencia.setMes((short) mes);
                tbFichaEcoeficiencia.setDniResponsable(dniResponsable);
                tbFichaEcoeficiencia.setNombreResponsable(nombreResponsable);
                tbFichaEcoeficiencia.setUsuarioRegistro(this.servicioUsuario.getDniUsuario());
                tbFichaEcoeficiencia.setFechaRegistro(new Fecha().getDate());
                tbFichaEcoeficiencia.setTbUsuarioEcoeficiencia(tbUsuarioEcoeficiencia);
                s.save(tbFichaEcoeficiencia);
                s.flush();
                
                for (TO_DetalleFichaEcoeficiencia tO_DetalleFichaEcoeficiencia : listaTO_DetalleFichaEcoeficiencia) {
                    TbFichaEcoeficienciaDetalle tbFichaEcoeficienciaDetalle = new TbFichaEcoeficienciaDetalle();
                    tbFichaEcoeficienciaDetalle.setIdIndicador(tO_DetalleFichaEcoeficiencia.getIdIndicadorT());
                    tbFichaEcoeficienciaDetalle.setConsumoTotal(tO_DetalleFichaEcoeficiencia.getCostoTotal());
                    tbFichaEcoeficienciaDetalle.setCosto(tO_DetalleFichaEcoeficiencia.getCosto());
                    tbFichaEcoeficienciaDetalle.setIdFlujoEcoefienciaT(tO_DetalleFichaEcoeficiencia.getFlujoEcoeficiencia());
                    tbFichaEcoeficienciaDetalle.setCumplimientoEcoeficiencia(tO_DetalleFichaEcoeficiencia.getCumplimiento());
                    if (tbFichaEcoeficienciaDetalle.getCumplimientoEcoeficiencia() != null && tbFichaEcoeficienciaDetalle.getCumplimientoEcoeficiencia()) {
                        if (tO_DetalleFichaEcoeficiencia.getMultiPartFile() != null) {
                            String urlArchivo = amazonClienteServicioImpl.uploadFileTos3bucketEcoeficiencia(tO_DetalleFichaEcoeficiencia.getMultiPartFile());
                            tbFichaEcoeficienciaDetalle.setUrlArchivo(urlArchivo);
                        }
                    }

                    tbFichaEcoeficienciaDetalle.setTbFichaEcoeficiencia(tbFichaEcoeficiencia);
                    s.save(tbFichaEcoeficienciaDetalle);
                }
                
                s.flush();
                tx.commit();
                mensaje = "SE REGISTRÓ SATISFACTORIAMENTE LA FICHA DE ECOEFICIENCIA Nro " + tbFichaEcoeficiencia.getIdCorrFichaEcoeficiencia();
            }

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }

    @Override
    public String actualizarFichaEcoeficiencia(int anio, int mes, String idUsuarioEcoeficiencia, String dniResponsable, String nombreResponsable, List<TO_DetalleFichaEcoeficiencia> listaTO_DetalleFichaEcoeficiencia) throws Exception {
        Session s = null;
        String mensaje = "";
        Transaction tx = null;
        try {
            if (listaTO_DetalleFichaEcoeficiencia != null && !listaTO_DetalleFichaEcoeficiencia.isEmpty()) {
                s = Sesion.getSesionComercial();
                tx = Ses.beginTransaction(s);
                
                TbUsuarioEcoeficiencia tbUsuarioEcoeficiencia = (TbUsuarioEcoeficiencia) s.createNamedQuery("TbUsuarioEcoeficiencia.findByIdUsuarioEcoeficiencia")
                        .setParameter("idUsuarioEcoeficiencia", Short.parseShort(idUsuarioEcoeficiencia))
                        .uniqueResult();
                if (tbUsuarioEcoeficiencia == null) {
                    throw new ExceptionComercial("USUARIO DE ECOEFICIENCIA NO ENCONTRADO");
                }
                TbFichaEcoeficienciaPeriodo tbFichaEcoefienciaPeriodo = (TbFichaEcoeficienciaPeriodo) s.createNamedQuery("TbFichaEcoeficienciaPeriodo.findByAnioMes")
                        .setParameter("idPeriodoAnio", anio)
                        .setParameter("idPeriodoMes", mes)
                        .uniqueResult();
                if (tbFichaEcoefienciaPeriodo == null) {
                    throw new ExceptionComercial("PERIODO DE ECOEFICIENCIA NO ENCONTRADO");
                }
                if (tbFichaEcoefienciaPeriodo.getFlagCerrado()) {
                    throw new ExceptionComercial("PERIODO DE ECOEFICIENCIA SE ENCUENTRA CERRADO");
                }
                TbFichaEcoeficiencia tbFichaEcoeficiencia = (TbFichaEcoeficiencia) s.createNamedQuery("TbFichaEcoeficiencia.findByAnioMesUsuarioEcoeficiencia")
                        .setParameter("anio", (short) anio)
                        .setParameter("mes", (short) mes)
                        .setParameter("idUsuarioEcoeficiencia", Short.parseShort(idUsuarioEcoeficiencia))
                        .uniqueResult();
                if (tbFichaEcoeficiencia == null) {
                    throw new ExceptionComercial("ERROR LA FICHA NO SE PUDO ACTUALIZAR");
                }
                tbFichaEcoeficiencia.setAnio((short) anio);
                tbFichaEcoeficiencia.setMes((short) mes);
                tbFichaEcoeficiencia.setDniResponsable(dniResponsable);
                tbFichaEcoeficiencia.setNombreResponsable(nombreResponsable);
                tbFichaEcoeficiencia.setUsuarioRegistro(this.servicioUsuario.getDniUsuario());
                tbFichaEcoeficiencia.setModificacionPendiente(Boolean.FALSE);
                tbFichaEcoeficiencia.setTbUsuarioEcoeficiencia(tbUsuarioEcoeficiencia);
                s.update(tbFichaEcoeficiencia);
                s.flush();
                
                for (TO_DetalleFichaEcoeficiencia tO_DetalleFichaEcoeficiencia : listaTO_DetalleFichaEcoeficiencia) {

                    TbFichaEcoeficienciaDetalle tbFichaEcoeficienciaDetalle = (TbFichaEcoeficienciaDetalle) s.createNamedQuery("TbFichaEcoeficienciaDetalle.findByIdCorrFichaEcoeficienciaDetalle")
                            .setParameter("idCorrFichaEcoeficienciaDetalle", tO_DetalleFichaEcoeficiencia.getIdCorrFichaEcoeficienciaDetalle())
                            .uniqueResult();
                    if (tbFichaEcoeficienciaDetalle == null) {
                        throw new ExceptionComercial("ERROR LA FICHA NO SE PUDO ACTUALIZAR");
                    }
                    tbFichaEcoeficienciaDetalle.setIdIndicador(tO_DetalleFichaEcoeficiencia.getIdIndicadorT());
                    tbFichaEcoeficienciaDetalle.setConsumoTotal(tO_DetalleFichaEcoeficiencia.getCostoTotal());
                    tbFichaEcoeficienciaDetalle.setCosto(tO_DetalleFichaEcoeficiencia.getCosto());
                    tbFichaEcoeficienciaDetalle.setIdFlujoEcoefienciaT(tO_DetalleFichaEcoeficiencia.getFlujoEcoeficiencia());
                    tbFichaEcoeficienciaDetalle.setCumplimientoEcoeficiencia(tO_DetalleFichaEcoeficiencia.getCumplimiento());
                    if (tbFichaEcoeficienciaDetalle.getCumplimientoEcoeficiencia() != null && tbFichaEcoeficienciaDetalle.getCumplimientoEcoeficiencia()) {
                        System.out.println(tO_DetalleFichaEcoeficiencia.getMultiPartFile());
                        if (tO_DetalleFichaEcoeficiencia.getMultiPartFile() != null) {
                            if (tO_DetalleFichaEcoeficiencia.getFlagModificoArchivo() && tO_DetalleFichaEcoeficiencia.getRutaArchivo() != null && !tO_DetalleFichaEcoeficiencia.getRutaArchivo().isEmpty()) {
                             //   String urlAnteriorDelete = tO_DetalleFichaEcoeficiencia.getRutaArchivo();
                            //    amazonClienteServicioImpl.deleteFileFromS3Bucket(urlAnteriorDelete, this.amazonClienteServicioImpl.getBucketNameEcoeficiencia());
                                String urlArchivo = amazonClienteServicioImpl.uploadFileTos3bucketEcoeficiencia(tO_DetalleFichaEcoeficiencia.getMultiPartFile());
                                tbFichaEcoeficienciaDetalle.setUrlArchivo(urlArchivo);
                            } else {
                                String urlArchivo = amazonClienteServicioImpl.uploadFileTos3bucketEcoeficiencia(tO_DetalleFichaEcoeficiencia.getMultiPartFile());
                                tbFichaEcoeficienciaDetalle.setUrlArchivo(urlArchivo);
                            }
                        }
                    } else {
                        tbFichaEcoeficienciaDetalle.setUrlArchivo(null);
                    }
                    tbFichaEcoeficienciaDetalle.setIdCorrFichaEcoeficienciaDetalle(tO_DetalleFichaEcoeficiencia.getIdCorrFichaEcoeficienciaDetalle());
                    tbFichaEcoeficienciaDetalle.setTbFichaEcoeficiencia(tbFichaEcoeficiencia);
                    s.update(tbFichaEcoeficienciaDetalle);
                }
                s.flush();
                TbFichaEcoeficienciaEdicionAutorizada tbFichaEcoeficienciaEdicionAutorizada = (TbFichaEcoeficienciaEdicionAutorizada) s.createNamedQuery("TbFichaEcoeficienciaEdicionAutorizada.findByIdCorrFichaEcoEdicionAutorizadaFlagAutorizacionUsada")
                        .setParameter("idCorrFichaEcoeficiencia", tbFichaEcoeficiencia.getIdCorrFichaEcoeficiencia())
                        .setParameter("flagAutorizacionUsada", Boolean.FALSE)
                        .uniqueResult();
                if (tbFichaEcoefienciaPeriodo == null) {
                    throw new ExceptionComercial("NO SE HA ENCONTRADO NINGUNA AUTORIZACION DE EDICION PENDIENTE PARA LOS PARAMETROS INGRESADOS");
                }
                tbFichaEcoeficienciaEdicionAutorizada.setFechaEdicion(new Fecha().getDate());
                tbFichaEcoeficienciaEdicionAutorizada.setFlagAutorizacionUsada(Boolean.TRUE);
                s.update(tbFichaEcoeficienciaEdicionAutorizada);
                tx.commit();
                mensaje = "SE ACTUALIZÓ SATISFACTORIAMENTE LA FICHA DE ECOEFICIENCIA Nro " + tbFichaEcoeficiencia.getIdCorrFichaEcoeficiencia();
            }

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }

    @Override
    public TO_FichaEcoeficiencia buscarFichaEcoeficienciaParaRegistroOEdicion(int anio, int mes, String idUsuarioEcoeficiencia, boolean isEdicionFicha) throws Exception {
        Session session = null;
        TO_FichaEcoeficiencia to_FichaEcoeficiencia = null;
        try {
            session = Sesion.getSesionComercial();
            TbUsuarioEcoeficiencia tbUsuarioEcoeficiencia = (TbUsuarioEcoeficiencia) session.createNamedQuery("TbUsuarioEcoeficiencia.findByIdUsuarioEcoeficiencia")
                    .setParameter("idUsuarioEcoeficiencia", Short.parseShort(idUsuarioEcoeficiencia))
                    .uniqueResult();
            if (tbUsuarioEcoeficiencia == null) {
                throw new ExceptionComercial("USUARIO DE ECOEFICIENCIA NO ENCONTRADO");
            }
            TbFichaEcoeficienciaPeriodo tbFichaEcoefienciaPeriodo = (TbFichaEcoeficienciaPeriodo) session.createNamedQuery("TbFichaEcoeficienciaPeriodo.findByAnioMes")
                    .setParameter("idPeriodoAnio", anio)
                    .setParameter("idPeriodoMes", mes)
                    .uniqueResult();
            if (tbFichaEcoefienciaPeriodo == null) {
                throw new ExceptionComercial("PERIODO DE ECOEFICIENCIA NO ENCONTRADO");
            }
            if (tbFichaEcoefienciaPeriodo.getFlagCerrado()) {
                throw new ExceptionComercial("PERIODO DE ECOEFICIENCIA SE ENCUENTRA CERRADO");
            }
            TbFichaEcoeficiencia tbFichaEcoeficienciaExistente = (TbFichaEcoeficiencia) session.createNamedQuery("TbFichaEcoeficiencia.findByAnioMesUsuarioEcoeficiencia")
                    .setParameter("anio", (short) anio)
                    .setParameter("mes", (short) mes)
                    .setParameter("idUsuarioEcoeficiencia", Short.parseShort(idUsuarioEcoeficiencia))
                    .uniqueResult();
            if (tbFichaEcoeficienciaExistente != null) {
                if (!isEdicionFicha) {
                    throw new ExceptionComercial("YA HA REGISTRADO UNA FICHA DE ECOEFICIENCIA PARA EL PERIODO Y USUARIO SELECCIONADO");
                }
                to_FichaEcoeficiencia = this.convertFichaEcoeficienciaATO(tbFichaEcoeficienciaExistente, true);

            } else if (isEdicionFicha) {
                throw new ExceptionComercial("FICHA DE ECOEFICIENCIA NO ENCONTRADA PARA SU EDICIÓN");
            }
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
        return to_FichaEcoeficiencia;
    }

    @Override
    public TO_FichaEcoeficiencia buscarFichaEcoeficienciaTO(Long idCorrFichaEcoeficiencia) throws Exception {
        Session session = null;
        TO_FichaEcoeficiencia to_FichaEcoeficiencia = null;
        try {
            session = Sesion.getSesionComercial();
            TbFichaEcoeficiencia tbFichaEcoeficiencia = (TbFichaEcoeficiencia) session.createNamedQuery("TbFichaEcoeficiencia.findByIdCorrFichaEcoeficiencia")
                    .setParameter("idCorrFichaEcoeficiencia", idCorrFichaEcoeficiencia)
                    .uniqueResult();
            if (tbFichaEcoeficiencia == null) {
                throw new ExceptionComercial("FICHA DE ECOEFICIENCIA NO ENCONTRADA");
            }
            to_FichaEcoeficiencia = this.convertFichaEcoeficienciaATO(tbFichaEcoeficiencia, false);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
        return to_FichaEcoeficiencia;
    }

    private TO_FichaEcoeficiencia convertFichaEcoeficienciaATO(TbFichaEcoeficiencia tbFichaEcoeficiencia, boolean conDetalleFicha) {
        TO_FichaEcoeficiencia to_FichaEcoeficiencia = null;
        if (tbFichaEcoeficiencia != null) {
            to_FichaEcoeficiencia = new TO_FichaEcoeficiencia();
            to_FichaEcoeficiencia.setIdCorrFichaEcoeficiencia(tbFichaEcoeficiencia.getIdCorrFichaEcoeficiencia());
            to_FichaEcoeficiencia.setAnio(Integer.valueOf(tbFichaEcoeficiencia.getAnio()));
            to_FichaEcoeficiencia.setMes(Integer.valueOf(tbFichaEcoeficiencia.getMes()));
            to_FichaEcoeficiencia.setIdUsuarioEcoeficiencia(tbFichaEcoeficiencia.getTbUsuarioEcoeficiencia().getIdUsuarioEcoeficiencia().intValue());
            to_FichaEcoeficiencia.setDniResponsable(tbFichaEcoeficiencia.getDniResponsable());
            to_FichaEcoeficiencia.setNombreResponsable(tbFichaEcoeficiencia.getNombreResponsable());
            to_FichaEcoeficiencia.setFechaRegistro(tbFichaEcoeficiencia.getFechaRegistro().toString());
            to_FichaEcoeficiencia.setFichaModificada(tbFichaEcoeficiencia.isModificacionPendiente());
            if (conDetalleFicha) {
                Collection<TbFichaEcoeficienciaDetalle> collectionTbFichaEcoeficienciaDetalle = tbFichaEcoeficiencia.getTbFichaEcoeficienciaDetalleCollection();
                if (collectionTbFichaEcoeficienciaDetalle != null) {
                    List<TO_FichaEcoeficienciaDetalle> listaFichaEcoeficienciaDetalle = new ArrayList<TO_FichaEcoeficienciaDetalle>();
                    for (TbFichaEcoeficienciaDetalle tbFichaEcoeficienciaDetalle : collectionTbFichaEcoeficienciaDetalle) {
                        TO_FichaEcoeficienciaDetalle tO_FichaEcoeficienciaDetalle = new TO_FichaEcoeficienciaDetalle();
                        tO_FichaEcoeficienciaDetalle.setIdCorrFichaEcoeficienciaDetalle(tbFichaEcoeficienciaDetalle.getIdCorrFichaEcoeficienciaDetalle());
                        tO_FichaEcoeficienciaDetalle.setIdIndicador(tbFichaEcoeficienciaDetalle.getIdIndicador());
                        tO_FichaEcoeficienciaDetalle.setConsumoTotal(tbFichaEcoeficienciaDetalle.getConsumoTotal());
                        tO_FichaEcoeficienciaDetalle.setIdFlujoEcoefiencia(tbFichaEcoeficienciaDetalle.getIdFlujoEcoefienciaT());
                        tO_FichaEcoeficienciaDetalle.setCosto(tbFichaEcoeficienciaDetalle.getCosto());
                        tO_FichaEcoeficienciaDetalle.setCumplimientoEcoeficiencia(tbFichaEcoeficienciaDetalle.getCumplimientoEcoeficiencia());
                        tO_FichaEcoeficienciaDetalle.setUrlArchivo(tbFichaEcoeficienciaDetalle.getUrlArchivo());
                        listaFichaEcoeficienciaDetalle.add(tO_FichaEcoeficienciaDetalle);
                    }
                    to_FichaEcoeficiencia.setListaFichaEcoeficienciaDetalle(listaFichaEcoeficienciaDetalle);
                }
            }
        }
        return to_FichaEcoeficiencia;
    }

    @Override
    public TO_FichaEcoeficiencia buscarAutorizacionFichaEcoeficencia(Long idCorrFichaEcoeficiencia) throws Exception {
        Session session = null;
        TO_FichaEcoeficiencia to_FichaEcoeficiencia = null;
        try {
            session = Sesion.getSesionComercial();
            System.out.println("--------------" + idCorrFichaEcoeficiencia);
            TbFichaEcoeficiencia tbFichaEcoeficiencia = (TbFichaEcoeficiencia) session.createNamedQuery("TbFichaEcoeficiencia.findByIdCorrFichaEcoeficiencia")
                    .setParameter("idCorrFichaEcoeficiencia", idCorrFichaEcoeficiencia)
                    .uniqueResult();
            if (tbFichaEcoeficiencia == null) {
                throw new ExceptionComercial("FICHA DE ECOEFICIENCIA NO ENCONTRADA");
            }
            TbFichaEcoeficienciaPeriodo tbFichaEcoefienciaPeriodo = (TbFichaEcoeficienciaPeriodo) session.createNamedQuery("TbFichaEcoeficienciaPeriodo.findByAnioMes")
                    .setParameter("idPeriodoAnio", tbFichaEcoeficiencia.getAnio())
                    .setParameter("idPeriodoMes", tbFichaEcoeficiencia.getMes())
                    .uniqueResult();
            if (tbFichaEcoefienciaPeriodo == null) {
                throw new ExceptionComercial("PERIODO DE ECOEFICIENCIA NO ENCONTRADO");
            }
            if (tbFichaEcoefienciaPeriodo.getFlagCerrado()) {
                throw new ExceptionComercial("PERIODO DE ECOEFICIENCIA SE ENCUENTRA CERRADO");
            }
            TbFichaEcoeficienciaEdicionAutorizada tbFichaEcoeficienciaEdicionAutorizada = (TbFichaEcoeficienciaEdicionAutorizada) session.createNamedQuery("TbFichaEcoeficienciaEdicionAutorizada.findByIdCorrFichaEcoEdicionAutorizadaFlagAutorizacionUsada")
                    .setParameter("idCorrFichaEcoeficiencia", tbFichaEcoeficiencia.getIdCorrFichaEcoeficiencia())
                    .setParameter("flagAutorizacionUsada", Boolean.FALSE)
                    .uniqueResult();
            if (tbFichaEcoeficienciaEdicionAutorizada == null) {
                to_FichaEcoeficiencia = this.convertFichaEcoeficienciaATO(tbFichaEcoeficiencia, false);
            } else if (!tbFichaEcoeficienciaEdicionAutorizada.getFlagAutorizacionUsada()) {
                throw new ExceptionComercial("YA EXISTE UNA AUTORIZACION PENDIENTE");
            }

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
        return to_FichaEcoeficiencia;
    }

    @Override
    public void autorizarEdicionFichaEcoeficiencia(Integer idCorrFichaEcoefiencia, String observacionAutorizacion) throws Exception {
        Session s = null;
        String mensaje = "";
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            tx = Ses.beginTransaction(s);
            
            TbFichaEcoeficiencia tbFichaEcoeficiencia = (TbFichaEcoeficiencia) s.createNamedQuery("TbFichaEcoeficiencia.findByIdCorrFichaEcoeficiencia")
                    .setParameter("idCorrFichaEcoeficiencia", idCorrFichaEcoefiencia)
                    .uniqueResult();
            if (tbFichaEcoeficiencia == null) {
                throw new ExceptionComercial("FICHA DE ECOEFICIENCIA NO ENCONTRADO");
            }
            if (tbFichaEcoeficiencia.isModificacionPendiente()) {
                throw new ExceptionComercial("FICHA YA TIENE UNA MODIFICACION PENDIENTE");
            }
            TbFichaEcoeficienciaEdicionAutorizada tbFichaEcoeficienciaEdicionAutorizada = new TbFichaEcoeficienciaEdicionAutorizada();
            tbFichaEcoeficienciaEdicionAutorizada.setIdCorrFichaEcoeficiencia(idCorrFichaEcoefiencia);
            tbFichaEcoeficienciaEdicionAutorizada.setObservacion(observacionAutorizacion.toUpperCase());
            tbFichaEcoeficienciaEdicionAutorizada.setDniUsuarioAutorizacion(this.servicioUsuario.getDniUsuario());
            tbFichaEcoeficienciaEdicionAutorizada.setNombreUsuarioAutorizacion(this.servicioUsuario.getNombreCompleto());
            tbFichaEcoeficienciaEdicionAutorizada.setFechaRegistro(new Fecha().getDate());
            tbFichaEcoeficienciaEdicionAutorizada.setFlagAutorizacionUsada(Boolean.FALSE);
            s.save(tbFichaEcoeficienciaEdicionAutorizada);
            s.flush();
            //actualizando el estado de ficha
            tbFichaEcoeficiencia.setModificacionPendiente(true);
            s.update(tbFichaEcoeficiencia);
            s.flush();
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public List<TbFichaEcoeficienciaPeriodo> obtenerPeriodosEcoeficiencia() throws Exception {
        Session s = null;
        String mensaje = "";
        Transaction tx = null;
        List<TbFichaEcoeficienciaPeriodo> tbFichaEcoeficiencia = null;
        try {
            s = Sesion.getSesionComercial();
            tx = Ses.beginTransaction(s);
            
            tbFichaEcoeficiencia = s.createNamedQuery("TbFichaEcoeficienciaPeriodo.findAll").list();
            if (tbFichaEcoeficiencia == null) {
                throw new ExceptionComercial("ERROR AL CARGAR LOS PERIODOS");
            }
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbFichaEcoeficiencia;
    }

    @Override
    public String registrarCierrePeriodoEcoeficiencia(Integer idCorrPeriodoEcoefiencia) throws Exception {
        Session s = null;
        String mensaje = "";
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            tx = Ses.beginTransaction(s);
            
            TbFichaEcoeficienciaPeriodo tbFichaEcoefienciaPeriodo = (TbFichaEcoeficienciaPeriodo) s.createNamedQuery("TbFichaEcoeficienciaPeriodo.findByIdCorrPeriodoEcoeficiencia")
                    .setParameter("idCorrPeriodoEcoeficiencia", idCorrPeriodoEcoefiencia)
                    .uniqueResult();
            if (tbFichaEcoefienciaPeriodo == null) {
                throw new ExceptionComercial("PERIODO DE ECOEFICIENCIA NO ENCONTRADO");
            }
            if (tbFichaEcoefienciaPeriodo.getFlagCerrado()) {
                throw new ExceptionComercial("EL PERIODO YA SE ENCUENTRA CERRADO");
            }
            tbFichaEcoefienciaPeriodo.setFlagCerrado(Boolean.TRUE);
            tbFichaEcoefienciaPeriodo.setUsuarioRegistroCierre(this.servicioUsuario.getDniUsuario());
            tbFichaEcoefienciaPeriodo.setFechaRegistroCierre(new Fecha().getDate());
            s.update(tbFichaEcoefienciaPeriodo);
            s.flush();
            tx.commit();
            mensaje = "SE CERRO CORRECTAMENTE EL PERIODO " + tbFichaEcoefienciaPeriodo.getIdPeriodoMes() + "/" + tbFichaEcoefienciaPeriodo.getIdPeriodoAnio();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }

    @Override
    public Boolean verificarEdicionFichaEcoeficiencia(Integer anio, Integer mes, String idUsuarioEcoeficiencia) throws Exception {
        Session s = null;
        Boolean estado = false;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            tx = Ses.beginTransaction(s);
            
            TbFichaEcoeficienciaPeriodo tbFichaEcoefienciaPeriodo = (TbFichaEcoeficienciaPeriodo) s.createNamedQuery("TbFichaEcoeficienciaPeriodo.findByAnioMes")
                    .setParameter("idPeriodoAnio", anio)
                    .setParameter("idPeriodoMes", mes)
                    .uniqueResult();
            if (tbFichaEcoefienciaPeriodo == null) {
                throw new ExceptionComercial("PERIODO DE ECOEFICIENCIA NO ENCONTRADO");
            }
            if (tbFichaEcoefienciaPeriodo.getFlagCerrado()) {
                throw new ExceptionComercial("PERIODO DE ECOEFICIENCIA SE ENCUENTRA CERRADO");
            }
            TbFichaEcoeficiencia tbFichaEcoeficiencia = (TbFichaEcoeficiencia) s.createNamedQuery("TbFichaEcoeficiencia.findByAnioMesUsuarioEcoeficiencia")
                    .setParameter("anio", anio)
                    .setParameter("mes", mes)
                    .setParameter("idUsuarioEcoeficiencia", Short.parseShort(idUsuarioEcoeficiencia))
                    .uniqueResult();
            if (tbFichaEcoeficiencia == null) {
                throw new ExceptionComercial("AUN NO SE REGISTRO NINGUNA FICHA CON LOS PARAMETROS INGRESADOS");
            }

            TbFichaEcoeficienciaEdicionAutorizada tbFichaEcoeficienciaEdicionAutorizada = (TbFichaEcoeficienciaEdicionAutorizada) s.createNamedQuery("TbFichaEcoeficienciaEdicionAutorizada.findByIdCorrFichaEcoEdicionAutorizadaFlagAutorizacionUsada")
                    .setParameter("idCorrFichaEcoeficiencia", tbFichaEcoeficiencia.getIdCorrFichaEcoeficiencia())
                    .setParameter("flagAutorizacionUsada", Boolean.FALSE)
                    .uniqueResult();
            if (tbFichaEcoeficienciaEdicionAutorizada == null) {
                throw new ExceptionComercial("NO SE HA ENCONTRADO NINGUNA AUTORIZACION DE EDICION PENDIENTE PARA LOS PARAMETROS INGRESADOS");
            } else if (tbFichaEcoeficienciaEdicionAutorizada.getFlagAutorizacionUsada()) {
                throw new ExceptionComercial("LA FICHA YA FUE ACTUALIZADA EL DIA " + tbFichaEcoeficienciaEdicionAutorizada.getFechaEdicion());
            }
            estado = tbFichaEcoeficienciaEdicionAutorizada.getFlagAutorizacionUsada();

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return estado;
    }
}
