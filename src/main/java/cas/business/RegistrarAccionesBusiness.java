/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.business;

import cas.dao.ConsultaCASDAOLocal;
import cas.dao.RegistrarAccionesDAOLocal;
import cas.recurso.ObjetoAccionNoRegistrada;
import cas.recurso.ObjetoRegistrarAccion;
import comercial.dao.entity.TbPeriodoFacadeLocal;
import comercial.entity.TbAccion;
import comercial.entity.TbAccionCliente;
import comercial.entity.TbCargosSuministro;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbConexionDesague;
import comercial.entity.TbDetalleClienteMedidorHistorico;
import comercial.entity.TbIncidenciaOperacional;
import comercial.entity.TbMedidor;
import comercial.entity.TbPeriodo;
import comercial.entity.TbServicio;
import comercial.entity.TbSuministro;
import comercial.entity.TbTipoClasificacionAccionArea;
import comercial.entity.TbUsuarioPotencialUnd;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import controlmedidores.dao.AdministrarMedidorDAOLocal;
import exceptions.ExceptionRegistrarAccion;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pojo.TableBeanBinding_ImpedimentosPermanentesSuministro;
import seguridad.servicios.ServicioUsuario;
import sisgeco.seguridad.entity.TbSistema;
import to.TO_Accion;
import to.TO_ClienteAccion;
import to.TO_TipoClasificacionAccionArea;

/**
 *
 * @author JACOSTA
 */
@Service
public class RegistrarAccionesBusiness implements RegistrarAccionesBusinessLocal {

    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private TbPeriodoFacadeLocal tbPeriodoFacadeLocal;
    @Autowired
    private AdministrarMedidorDAOLocal administrarMedidorDAOLocal;

    @Override
    public List<ObjetoAccionNoRegistrada> registrarAccionByLote(List<ObjetoRegistrarAccion> objetoRegistrarSuministros) throws NullPointerException, IllegalArgumentException, Exception {
        List<ObjetoAccionNoRegistrada> lista = new ArrayList<>(1);
        for (ObjetoRegistrarAccion objRegAcc : objetoRegistrarSuministros) {
            try {
                if (!registraAccionIndividual(objRegAcc)) {
                    ObjetoAccionNoRegistrada temp = getObjetoAccionNoRegistrada(objRegAcc);
                    lista.add(temp);
                }
            } catch (Exception e) {
                ObjetoAccionNoRegistrada temp = getObjetoAccionNoRegistrada(objRegAcc);
                temp.setMensaje(e.getMessage());
                lista.add(temp);
            }
        }
        return lista;
    }

    private ObjetoAccionNoRegistrada getObjetoAccionNoRegistrada(ObjetoRegistrarAccion objRegAcc) {
        TO_ClienteAccion toClienteAccion;
        TO_Accion toaccion;
        TO_TipoClasificacionAccionArea toTipoClasificacionAccionArea;
        ObjetoAccionNoRegistrada temp = new ObjetoAccionNoRegistrada();
        if (objRegAcc != null) {
            toaccion = new TO_Accion();
            toaccion.setIdProvincia(objRegAcc.getTbAccion().getIdProvincia());
            toaccion.setIdDistrito(objRegAcc.getTbAccion().getIdProvincia());
            toaccion.setLogUser(objRegAcc.getTbAccion().getIdUsuario());
            toaccion.setObservacion(objRegAcc.getTbAccion().getObservacion());
            toClienteAccion = new TO_ClienteAccion();
            // toClienteAccion.setNumInscripcion(objRegAcc.getTbClienteAccion().getTbClienteAccionPK().getNumInscripcion());
            toClienteAccion.setNombreCliente(objRegAcc.getTbAccionCliente().getNombreCliente());
            toClienteAccion.setDireccionCliente(objRegAcc.getTbAccionCliente().getDireccion());;
            toTipoClasificacionAccionArea = new TO_TipoClasificacionAccionArea();
            toTipoClasificacionAccionArea.setIdAreaT(objRegAcc.getTbTipoClasificacionAccionArea().getTbTipoClasificacionAccionAreaPK().getIdAreaT());
            toTipoClasificacionAccionArea.setCodTipoAccion(objRegAcc.getTbTipoClasificacionAccionArea().getTbTipoClasificacionAccionAreaPK().getCodTipoAccion());
            toTipoClasificacionAccionArea.setIdClasificacionAccion(objRegAcc.getTbTipoClasificacionAccionArea().getTbTipoClasificacionAccionAreaPK().getIdClasificacionAccionT());
            toTipoClasificacionAccionArea.setDescTipoAccion(objRegAcc.getTbTipoClasificacionAccionArea().getTbTipoAccion().getDescripcionAccion());
            temp.setToAccion(toaccion);
            temp.setToClienteAccion(toClienteAccion);
            temp.setToTipoClasificacionAccionArea(toTipoClasificacionAccionArea);
        }
        return temp;
    }

    @Override
    public boolean registraAccionIndividual(ObjetoRegistrarAccion objetoRegistrarAccion) throws NullPointerException, IllegalArgumentException, Exception {
        boolean bandera = Boolean.FALSE;
        Boolean existe = Boolean.FALSE;
        evaluarAccion(objetoRegistrarAccion);
        Session s = null;
        try {
            if (objetoRegistrarAccion.getTbAccionCliente().getTbAccion() != null) {
                Long numSuministro = null;
                Boolean accionConCargo = null;
                String codMedidor = null;
                s = Sesion.getSesionComercial();
                if (objetoRegistrarAccion.getTbAccionCliente().getTbSuministro() != null) {
                    numSuministro = objetoRegistrarAccion.getTbAccionCliente().getTbSuministro().getNumInscripcion();
                    accionConCargo = objetoRegistrarAccion.getTbAccion().getFlagConCargo();
                    Integer codTipoAccion = objetoRegistrarAccion.getTbTipoClasificacionAccionArea().getTbTipoAccion().getCodTipoAccion();
                    codMedidor = objetoRegistrarAccion.getTbAccionCliente().getIdMedidor();
                    validarTipoAccionCorte(s, codTipoAccion, numSuministro, accionConCargo);
                    validarMovimientoMedidorASuministro(s, codTipoAccion, numSuministro, codMedidor);
                    List<TableBeanBinding_ImpedimentosPermanentesSuministro> lista = consultaCASDAOLocal.getListaImpedimentosPermanentesSuministro(s, numSuministro);
                    if (lista != null && !lista.isEmpty()) {
                        String relacionImpedimento = "";
                        for (TableBeanBinding_ImpedimentosPermanentesSuministro temp : lista) {
                            relacionImpedimento += temp.getImpedimento() + ", ";
                        }
                        throw new ExceptionRegistrarAccion("EL SUMINISTRO TIENE IMPEDIMENTO(S) PERMANENTE(S): \"" + relacionImpedimento.substring(0, relacionImpedimento.lastIndexOf(", ")) + "\"");
                    }
                }

                existe = consultaCASDAOLocal.verificarExisteAccion(s, numSuministro, objetoRegistrarAccion.getTbTipoClasificacionAccionArea().getTbTipoAccion().getCodTipoAccion());
                if (!existe) {
                    Boolean inserto = registrarAccionesDAOLocal.registraAccionIndividual(s, objetoRegistrarAccion.getTbAccion(), objetoRegistrarAccion.getTbAccionCliente(), objetoRegistrarAccion.getTbTipoClasificacionAccionArea());
                    if (inserto != null) {
                        bandera = true;
                    }
                } else {
                    throw new ExceptionRegistrarAccion("SUMINISTRO YA CUENTA CON TIPO DE ACCIÓN: \"" + objetoRegistrarAccion.getTbTipoClasificacionAccionArea().getTbTipoAccion().getDescripcionAccion() + "\" REGISTRADA.");
                }
            }
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

        return bandera;
    }

    @Override
    public List<ObjetoRegistrarAccion> registrarAccionMasivaOrGrupal(List<ObjetoRegistrarAccion> objetoRegistrarSuministros) throws Exception {
        List<ObjetoRegistrarAccion> temp = new ArrayList();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            for (ObjetoRegistrarAccion objRegAcc : objetoRegistrarSuministros) {
                try {
                    if (!this.registrarAccionesDAOLocal.registrarAccionMasivaOrGrupal(s, objRegAcc.getTbAccion(), objRegAcc.getListaAccionCliente(), objRegAcc.getTbTipoClasificacionAccionArea())) {
                        temp.add(objRegAcc);
                    }
                } catch (Exception e) {
                    temp.add(objRegAcc);
                }
            }
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

        return temp;
    }

    @Override
    public List<TbSistema> getListaSistemas() throws Exception {
        return this.registrarAccionesDAOLocal.getListaSistemas();
    }

    public void evaluarAccion(ObjetoRegistrarAccion objetoRegistrarAccion) throws NullPointerException, IllegalArgumentException {
        if (objetoRegistrarAccion == null) {
            throw new NullPointerException("EXCEPCI&Oacute;N: OBJETO REGISTRAR SUMINISTRO ES NULO -");
        }
        if (objetoRegistrarAccion.getTbAccion() == null) {
            throw new NullPointerException("EXCEPCI&Oacute;N: LA ACCI&Oacute;N ES NULA -");
        }
        if (objetoRegistrarAccion.getTbAccionCliente() == null) {
            throw new NullPointerException("EXCEPCI&Oacute;N: EL CLIENTE ES NULO -");
        }
        if (objetoRegistrarAccion.getTbTipoClasificacionAccionArea() == null) {
            throw new NullPointerException("EXCEPCI&Oacute;N: TIPO CLASIFICACI&Oacute;N ACCI&Oacute;N &Aacute;REA ES NULO -");
        }

    }

    @Override
    public Boolean updateAccion(TbAccion tbAccion) throws Exception {
        boolean b = false;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            b = this.registrarAccionesDAOLocal.updateAccion(s, tbAccion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return b;
    }

    @Override
    public TbAccion findAccion(Object id) throws Exception {
        Session s = null;
        TbAccion accion = null;
        try {
            s = Sesion.getSesionComercial();
            accion = this.registrarAccionesDAOLocal.findAccion(s, id);
        } finally {
            Sesion.cerrarSession(s);
        }
        return accion;
    }

    @Override
    public Boolean AnularAccion(List<Long> listaIdAcciones, String motivoAnulacion, String dniUsuarioAnulacion) throws Exception {
        Session s = null;
        Transaction tx = null;
        Boolean flag = null;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            for (Long idAccion : listaIdAcciones) {
                TbAccion tbAccion = s.createNamedQuery("TbAccion.findByIdAccion", TbAccion.class)
                    .setParameter("idAccion", idAccion).uniqueResult();
                registrarAccionesDAOLocal.anularTbAccion(s, tbAccion, motivoAnulacion, dniUsuarioAnulacion);
            }
            s.flush();
            tx.commit();
            flag = true;
        } catch (Exception re) {
            if (tx != null) {
                tx.rollback();
            }
            throw re;
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    @Override
    public int actualizandoFechaEnvioAcciones(List<Long> acciones) throws Exception {
        int cant = 0;
        Session s = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            for (Long idAccion : acciones) {
                TbAccion tbAccion = s.createNamedQuery("TbAccion.findByIdAccion", TbAccion.class)
                    .setParameter("idAccion", idAccion).uniqueResult();
                if (tbAccion.getFechaEnvio() == null) {
                    Calendar calendar = Calendar.getInstance();
                    tbAccion.setFechaEnvio(calendar.getTime());
                    tbAccion.setIdUsuarioEnvio(servicioUsuario.getDniUsuario());
                    s.merge(tbAccion);
                    cant++;
                }
            }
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
        return cant;
    }

    @Override
    public boolean registraAccionReaperturasSuministros(List<Long> listaSuministros, String idTipoService) throws Exception {
        boolean bandera = Boolean.FALSE;
        Boolean existe = Boolean.FALSE;
        Session s = null;
        Transaction tx = null;
        try {
            if (listaSuministros != null && !listaSuministros.isEmpty()) {
                s = Sesion.getSesionComercial();
                tx = s.beginTransaction();
                tx.begin();
                TbPeriodo tbPeriodo = this.tbPeriodoFacadeLocal.buscarPeriodoActual(s);
                int periodoAnioActual = tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio();
                int periodoMesActual = tbPeriodo.getTbPeriodoPK().getIdPeriodoMes();
                Integer codSistema = Parametro.IdAreaCas_Cobranza.getInt();
                for (Long numSuministro : listaSuministros) {
                    TbSuministro tbSuministro = s.createNamedQuery(
                            "TbSuministro.findByNumInscripcion", TbSuministro.class)
                            .setParameter("numInscripcion", numSuministro).uniqueResult();
                    if (tbSuministro == null) {
                        throw new ExceptionRegistrarAccion("SUMINISTRO NO ENCONTRADO");
                    }
                    String dniUsuarioRegistro = this.servicioUsuario.getDniUsuario();
                    //***************BUSCANDO QUE TIPO DE CORTE SE LE HIZO.
                    Integer codTipoAccionReaperturaGenerar = null;
                    TbServicio tbServicio = null;
                    
                    String hql = """
                		FROM TbAccion t 
                		WHERE t.tbAccionCliente.tbSuministro.numInscripcion = :numInscripcion
                		and t.tbTipoClasificacionAccionArea.tbTipoClasificacionAccionAreaPK.codTipoAccion in(:param01, :param02, :param03) 
                		order by t.idAccion desc
                		""";
                    
                    TbAccion tbAccionCorteAnteriorReapertura = s.createQuery(hql, TbAccion.class)
                            .setParameter("numInscripcion", tbSuministro.getNumInscripcion())
                            .setParameter("param01", Parametro.IdTipoAccion_CierreSimpleActivos.getInt())
                            .setParameter("param02", Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt())
                            .setParameter("param03", Parametro.IdTipoAccion_CierreAguaPotableConElementoDeObturacion.getInt())
                            .setMaxResults(1)
                            .uniqueResult();
                    
                    if (tbAccionCorteAnteriorReapertura != null) {
                        String codTipoAccionCorte = String.valueOf(tbAccionCorteAnteriorReapertura.getTbTipoClasificacionAccionArea().getTbTipoClasificacionAccionAreaPK().getCodTipoAccion());
                        Parametro miParametroCorte = Parametro.getTipoAccionCorte(codTipoAccionCorte);
                        if (miParametroCorte != null) {
                            switch (miParametroCorte) {
                                case IdTipoAccion_CierreSimpleActivos:
                                    codTipoAccionReaperturaGenerar = Parametro.IdTipoAccion_ReaperturaSimpleActivos.getInt();
                                    tbServicio = s.createNamedQuery(
                                            "TbServicio.findByNumServicio", TbServicio.class)
                                        .setParameter("numServicio", Parametro.SERVICIO_ReaperturaConexionDomiciliariaAguaPotable.getInt()).uniqueResult();
                                    break;
                                case IdTipoAccion_CierreMedioMetroTuberia:
                                    codTipoAccionReaperturaGenerar = Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt();
                                    tbServicio = s.createNamedQuery("TbServicio.findByNumServicio",
                                        TbServicio.class).setParameter("numServicio", Parametro.SERVICIO_ReaperturaReposicionMedioMetroTuberiaAguaPotable.getInt()).uniqueResult();
                                    break;
                                case IdTipoAccion_CierreAguaPotableConElementoDeObturacion:
                                    codTipoAccionReaperturaGenerar = Parametro.IdTipoAccion_ReaperturaAguaPotableConElementoDeObturacion.getInt();
                                    tbServicio = s.createNamedQuery("TbServicio.findByNumServicio", TbServicio.class).setParameter("numServicio", Parametro.SERVICIO_ReaperturaCortesEspeciales.getInt()).uniqueResult();
                                    break;
                            }
                        }
                    } else {
                        codTipoAccionReaperturaGenerar = Parametro.IdTipoAccion_ReaperturaSimpleActivos.getInt();
                        tbServicio = s.createNamedQuery("TbServicio.findByNumServicio", TbServicio.class)
                            .setParameter("numServicio", Parametro.SERVICIO_ReaperturaConexionDomiciliariaAguaPotable.getInt()).uniqueResult();
                    }

                    TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea = this.consultaCASDAOLocal.getTipoAccionBySistemaIndividuales(s, codSistema, codTipoAccionReaperturaGenerar);
                    if (tbTipoClasificacionAccionArea == null) {
                        throw new ExceptionRegistrarAccion("TIPO CLASIFICACI&Oacute;N ACCI&Oacute;N &Aacute;REA NO ENCONTRADA");
                    }
                    existe = consultaCASDAOLocal.verificarExisteAccion(s, numSuministro, tbTipoClasificacionAccionArea.getTbTipoAccion().getCodTipoAccion());
                    if (!existe) {
                        TbAccion tbAccion = new TbAccion();
                        tbAccion.setFechaRegistro(Calendar.getInstance().getTime());
                        tbAccion.setIdProvincia(tbSuministro.getIdProvincia());
                        tbAccion.setIdDistrito(tbSuministro.getIdDistrito());
                        tbAccion.setIdCiclo(tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo());
                        tbAccion.setIdUsuario(dniUsuarioRegistro);
                        tbAccion.setObservacion("REAPERTURA GENERADA A USUARIO QUE NO TIENE RECIBOS PENDIENTES Y TIENE LA CONEXIÓN DE AGUA CORTADA");
                        tbAccion.setIdPeriodoAnio(periodoAnioActual);
                        tbAccion.setIdPeriodoMes(periodoMesActual);
                        tbAccion.setFlagPorOcurrencia(Boolean.FALSE);
                        tbAccion.setIdTipoServiceT(idTipoService);
                        tbAccion.setTbTipoClasificacionAccionArea(tbTipoClasificacionAccionArea);
                        tbAccion.setCantidad(1);
                        s.persist(tbAccion);
                        s.flush();
                        TbAccionCliente tbAccionCliente = new TbAccionCliente();
                        tbAccionCliente.setTbSuministro(tbSuministro);
                        tbAccionCliente.setDireccion(tbSuministro.getDireccionPredio());
                        tbAccionCliente.setNombreCliente(tbSuministro.getNombreTitularSuministro());
                        String codMedidor = administrarMedidorDAOLocal.obtenerMedidorAsignadoSuministro(s, numSuministro);
                        if (codMedidor != null) {
                            tbAccionCliente.setIdMedidor(codMedidor);
                        }
                        tbAccionCliente.setIdAccion(tbAccion.getIdAccion());
                        tbAccionCliente.setTbAccion(tbAccion);
                        s.persist(tbAccionCliente);
                        s.flush();
                        registrarCargoSuministro(s, periodoAnioActual, periodoMesActual, tbServicio, tbSuministro);
                    } else {
                        throw new ExceptionRegistrarAccion("SUMINISTRO YA CUENTA CON TIPO DE ACCIÓN: \"" + tbTipoClasificacionAccionArea.getTbTipoAccion().getDescripcionAccion() + "\" REGISTRADA.");
                    }
                }
                tx.commit();
                bandera = Boolean.TRUE;
            }
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

        return bandera;
    }

    private void validarTipoAccionCorte(Session s, int codTipoAccion, Long numSuministro, Boolean accionConCargo) throws ExceptionRegistrarAccion {
        Parametro parametro = Parametro.getTipoAccionCorteReaperturaLevantamiento(String.valueOf(codTipoAccion));
        String situacionConexion = "";
        boolean esAccionCorte = Boolean.FALSE;
        String mensajeSituacionConexion = "";
        boolean situacionActiva = Boolean.FALSE;
        TbConexionAgua tbConexionAgua = null;
        TbConexionDesague tbConexionDesague = null;
        boolean esAccionPorVMA = Boolean.FALSE;
        if (parametro != null) {
            switch (parametro) {
                case IdTipoAccion_CierreSimpleActivos:
                case IdTipoAccion_CierreMedioMetroTuberia:
                case IdTipoAccion_CierreAguaPotableConElementoDeObturacion:
                case IdTipoAccion_CierreAguaPotableConElementoDeObturacionInactivos:
                case IdTipoAccion_CortePorAutoReapertura:
                    tbConexionAgua = s.createNamedQuery(
                            "TbConexionAgua.findByNumInscripcion", TbConexionAgua.class)
                            .setParameter("numInscripcion", numSuministro)
                            .uniqueResult();
                    if (tbConexionAgua == null) {
                        throw new ExceptionRegistrarAccion("SUMINISTRO NO TIENE CONEXIÓN DE AGUA");
                    }
                    situacionConexion = tbConexionAgua.getIdSituacionConaguaT();
                    mensajeSituacionConexion = "EL SUMINISTRO NO PUEDE SER CONSIDERADO PARA CORTE PORQUE LA SITUACIÓN DE LA CONEXIÓN DE AGUA ES ";
                    esAccionCorte = Boolean.TRUE;
                    break;
                case IdTipoAccion_CierreSimpleAguaPorExcesoVMA:
                case IdTipoAccion_CierreMedioMetroPorExcesoVMA:
                case IdTipoAccion_CierreSimpleAguaPorOposicionMuestroInopinadoVMA:
                case IdTipoAccion_CierreMedioMetroPorOposicionMuestroInopinadoVMA:
                case IdTipoAccion_CierreSimpleAguaPorControlDocumentacionVMA:
                case IdTipoAccion_CierreMedioMetroPorControlDocumentacionVMA:
                    tbConexionAgua = s.createNamedQuery(
                            "TbConexionAgua.findByNumInscripcion", TbConexionAgua.class)
                            .setParameter("numInscripcion", numSuministro)
                            .uniqueResult();
                    if (tbConexionAgua == null) {
                        throw new ExceptionRegistrarAccion("SUMINISTRO NO TIENE CONEXIÓN DE AGUA");
                    }
                    situacionConexion = tbConexionAgua.getIdSituacionConaguaT();
                    mensajeSituacionConexion = "EL SUMINISTRO NO PUEDE SER CONSIDERADO PARA CORTE PORQUE LA SITUACIÓN DE LA CONEXIÓN DE AGUA ES ";
                    esAccionCorte = Boolean.TRUE;
                    esAccionPorVMA = Boolean.TRUE;
                    break;
                case IdTipoAccion_SeEncontroServicioAguaCortado:
                    tbConexionAgua = s.createNamedQuery(
                            "TbConexionAgua.findByNumInscripcion", TbConexionAgua.class)
                            .setParameter("numInscripcion", numSuministro)
                            .uniqueResult();
                    if (tbConexionAgua == null) {
                        throw new ExceptionRegistrarAccion("SUMINISTRO NO TIENE CONEXIÓN DE AGUA");
                    }
                    situacionConexion = tbConexionAgua.getIdSituacionConaguaT();
                    mensajeSituacionConexion = "EL SUMINISTRO NO PUEDE SER CONSIDERADO PARA CORTE PORQUE LA SITUACIÓN DE LA CONEXIÓN DE AGUA ES ";
                    break;
                case IdTipoAccion_CierreDesague:
                    tbConexionDesague = s.createNamedQuery(
                            "TbConexionDesague.findByNumInscripcion", TbConexionDesague.class)
                            .setParameter("numInscripcion", numSuministro)
                            .uniqueResult();
                    if (tbConexionDesague == null) {
                        throw new ExceptionRegistrarAccion("SUMINISTRO NO TIENE CONEXIÓN DE DESAGÚE");
                    }
                    situacionConexion = tbConexionDesague.getIdSituacionCodesaT();
                    mensajeSituacionConexion = "EL SUMINISTRO NO PUEDE SER CONSIDERADO PARA CORTE PORQUE LA SITUACIÓN DE LA CONEXIÓN DE DESAGÚE ES ";
                    esAccionCorte = Boolean.TRUE;
                    break;
                case IdTipoAccion_SeEncontroServicioDesagueCortado:
                    tbConexionDesague = s.createNamedQuery("TbConexionDesague.findByNumInscripcion", TbConexionDesague.class)
                            .setParameter("numInscripcion", numSuministro)
                            .uniqueResult();
                    if (tbConexionDesague == null) {
                        throw new ExceptionRegistrarAccion("SUMINISTRO NO TIENE CONEXIÓN DE DESAGÚE");
                    }
                    situacionConexion = tbConexionDesague.getIdSituacionCodesaT();
                    mensajeSituacionConexion = "EL SUMINISTRO NO PUEDE SER CONSIDERADO PARA CORTE PORQUE LA SITUACIÓN DE LA CONEXIÓN DE DESAGÚE ES ";
                    break;
                case IdTipoAccion_CierreServicioAlcantarilladoExcesoVMA:
                case IdTipoAccion_CierreServicioAlcantarilladoOposicionMuestreoInopinadoVMA:
                case IdTipoAccion_CierreServicioAlcantarilladoPorControlDocumentacionVMA:
                    tbConexionDesague = s.createNamedQuery("TbConexionDesague.findByNumInscripcion", TbConexionDesague.class)
                            .setParameter("numInscripcion", numSuministro)
                            .uniqueResult();
                    if (tbConexionDesague == null) {
                        throw new ExceptionRegistrarAccion("SUMINISTRO NO TIENE CONEXIÓN DE DESAGÚE");
                    }
                    situacionConexion = tbConexionDesague.getIdSituacionCodesaT();
                    mensajeSituacionConexion = "EL SUMINISTRO NO PUEDE SER CONSIDERADO PARA CORTE PORQUE LA SITUACIÓN DE LA CONEXIÓN DE DESAGÚE ES ";
                    esAccionCorte = Boolean.TRUE;
                    esAccionPorVMA = Boolean.TRUE;
                    break;
                case IdTipoAccion_LevantamientoConexionAgua:
                case IdTipoAccion_LevantamientoConexionAguaVMA:
                    tbConexionAgua = s.createNamedQuery("TbConexionAgua.findByNumInscripcion", TbConexionAgua.class)
                            .setParameter("numInscripcion", numSuministro)
                            .uniqueResult();
                    if (tbConexionAgua == null) {
                        throw new ExceptionRegistrarAccion("SUMINISTRO NO TIENE CONEXIÓN DE AGUA");
                    }
                    break;
                case IdTipoAccion_LevantamientoConexionDesague:
                case IdTipoAccion_LevantamientoConexionDesagueVMA:
                    tbConexionDesague = s.createNamedQuery("TbConexionDesague.findByNumInscripcion", TbConexionDesague.class)
                            .setParameter("numInscripcion", numSuministro)
                            .uniqueResult();
                    if (tbConexionDesague == null) {
                        throw new ExceptionRegistrarAccion("SUMINISTRO NO TIENE CONEXIÓN DE DESAGÚE");
                    }
                    break;
                case IdTipoAccion_LevantamientoConexionAguaDesague:
                    tbConexionAgua = s.createNamedQuery("TbConexionAgua.findByNumInscripcion",TbConexionAgua.class)
                            .setParameter("numInscripcion", numSuministro)
                            .uniqueResult();
                    if (tbConexionAgua == null) {
                        throw new ExceptionRegistrarAccion("SUMINISTRO NO TIENE CONEXIÓN DE AGUA");
                    }
                    tbConexionDesague = s.createNamedQuery("TbConexionDesague.findByNumInscripcion", TbConexionDesague.class)
                            .setParameter("numInscripcion", numSuministro)
                            .uniqueResult();
                    if (tbConexionDesague == null) {
                        throw new ExceptionRegistrarAccion("SUMINISTRO NO TIENE CONEXIÓN DE DESAGÚE");
                    }
                    break;
                case IdTipoAccion_ReaperturaSimpleActivos:
                case IdTipoAccion_ReaperturaSimpleInacActivos:
                case IdTipoAccion_ReaperturaMedioMetroTuberia:
                case IdTipoAccion_ReaperturaAguaPotableConElementoDeObturacion:
                case IdTipoAccion_ReaperturaAguaPotableConElementoDeObturacionInactivos:
                    tbConexionAgua = s.createNamedQuery("TbConexionAgua.findByNumInscripcion", TbConexionAgua.class)
                            .setParameter("numInscripcion", numSuministro)
                            .uniqueResult();
                    if (tbConexionAgua == null) {
                        throw new ExceptionRegistrarAccion("SUMINISTRO NO TIENE CONEXIÓN DE AGUA");
                    }
                    break;
                case IdTipoAccion_ReaperturaSimpleAguaPorAdecuacionVMA:
                case IdTipoAccion_ReaperturaMedioMetroPorAdecuacionVMA:
                case IdTipoAccion_ReaperturaSimpleAguaPorConfirmacionMuestroInopinadoVMA:
                case IdTipoAccion_ReaperturaMedioMetroPorConfirmacionMuestroInopinadoVMA:
                case IdTipoAccion_ReaperturaSimpleAguaPorControlDocumentacionVMA:
                case IdTipoAccion_ReaperturaMedioMetroPorControlDocumentacionVMA:
                    tbConexionAgua = s.createNamedQuery("TbConexionAgua.findByNumInscripcion", TbConexionAgua.class)
                            .setParameter("numInscripcion", numSuministro)
                            .uniqueResult();
                    if (tbConexionAgua == null) {
                        throw new ExceptionRegistrarAccion("SUMINISTRO NO TIENE CONEXIÓN DE AGUA");
                    }
                    esAccionPorVMA = Boolean.TRUE;
                    break;
                case IdTipoAccion_ReaperturaDesague:
                case IdTipoAccion_ReaperturaDesagueInacActivos:
                    tbConexionDesague = s.createNamedQuery("TbConexionDesague.findByNumInscripcion", TbConexionDesague.class)
                            .setParameter("numInscripcion", numSuministro)
                            .uniqueResult();
                    if (tbConexionDesague == null) {
                        throw new ExceptionRegistrarAccion("SUMINISTRO NO TIENE CONEXIÓN DE DESAGÚE");
                    }
                    break;
                case IdTipoAccion_ReaperturaServicioAlcantarilladoAdecuacionVMA:
                case IdTipoAccion_ReaperturaServicioAlcantarilladoConfirmacionMuestreoInopinadoVMA:
                case IdTipoAccion_ReaperturaServicioAlcantarilladoPorControlDocumentacionVMA:
                    tbConexionDesague = s.createNamedQuery("TbConexionDesague.findByNumInscripcion", TbConexionDesague.class)
                            .setParameter("numInscripcion", numSuministro)
                            .uniqueResult();
                    if (tbConexionDesague == null) {
                        throw new ExceptionRegistrarAccion("SUMINISTRO NO TIENE CONEXIÓN DE DESAGÚE");
                    }
                    esAccionPorVMA = Boolean.TRUE;
                    break;
                case IdTipoAccion_CorteTemporalServicioDeAguaAPeticion:
                    throw new ExceptionRegistrarAccion("LA ACCIÓN \"" + parametro.getVal() + "-" + parametro.getDescripcion() + "\" NO SE GENERA EN LA OPCIÓN \"REGISTRAR OCURRENCIA\". DEBE HACERLO MEDIANTE SOLICITUD DE SERVICIOS");
            }
            if (esAccionCorte) {
                Parametro param = Parametro.getSituacionConexion(situacionConexion);
                switch (param) {
                    case IdSituacionConexion_ACTIVA:
                        situacionActiva = Boolean.TRUE;
                        break;
                    case IdSituacionConexion_CORTADA:
                        break;
                    default:
                        throw new ExceptionRegistrarAccion(mensajeSituacionConexion + param.getDescripcion());
                }
                if (situacionActiva) {
                    if (accionConCargo != null && accionConCargo && !esAccionPorVMA) {//SOLO CORTES CON CARGO SE LES HACE ESTAS VALIDACIONES
                        Long numMesesAtrasado = Long.parseLong(
                    		s.createNativeQuery("select * from f_meses_deuda_suministro_para_corte(:numSuministro)", Long.class)
                    		.setParameter("numSuministro", numSuministro)
                    		.uniqueResult()
                    		.toString()
                    		);
                        
                        if (numMesesAtrasado == 0) {
                            throw new ExceptionRegistrarAccion("EL SUMINISTRO NO PUEDE SER CONSIDERADO PARA CORTE PORQUE NO TIENE RECIBOS DEUDORES");
                        }
                        if (numMesesAtrasado == 1) {
                            Boolean suministroTieneConvenioActivo = Boolean.parseBoolean(
                        		s.createNativeQuery("select * from f_suministro_tiene_convenio_activo_ignorar_encargatura(:numSuministro);", Boolean.class)
                        			.setParameter("numSuministro", numSuministro)
                        			.uniqueResult()
                        			.toString()
                    			);
                            
                            if (!suministroTieneConvenioActivo) {
                                throw new ExceptionRegistrarAccion("EL SUMINISTRO NO PUEDE SER CONSIDERADO PARA CORTE PORQUE SÓLO TIENE UN RECIBO DEUDOR");
                            }
                        }
                    }
                }
            }
        }

    }

    private void validarMovimientoMedidorASuministro(Session s, int codTipoAccion, Long numSuministro, String codMedidor) throws ExceptionRegistrarAccion {
        TbDetalleClienteMedidorHistorico tbDetalleClienteMedidorHistorico = null;
        long suministroEncontradoEnTbDetalleClienteMedidorHistorico = 0L;
        String medidorEncontradoEnTbDetalleClienteMedidorHistorico = null;
        String ultimoIdTipoMovimientEncontradoEnTbDetalleClienteMedidorHistorico = null;
        if (codMedidor != null && !codMedidor.isEmpty()) {
            Parametro parametroTipoAccion = Parametro.getTipoAccionMovimientoMedidor(String.valueOf(codTipoAccion));
            Parametro parametroTipoMovimientoMedidor = null;
            if (parametroTipoAccion != null) {
                TbMedidor medidor = s.createNamedQuery("TbMedidor.findByIdMedidor", TbMedidor.class)
                        .setParameter("idMedidor", codMedidor)
                        .uniqueResult();
                if (medidor == null) {
                    throw new ExceptionRegistrarAccion("MEDIDOR NO SE ENCUENTRA REGISTRADO EN EL SISTEMA");
                }
                switch (parametroTipoAccion) {
                    case IdTipoAccion_InstalacionMedidorParaAfericion:
                        //OLTIMO MOVIMIENTO DEL MEDIDOR(EL MEDIDOR NO DEBE ESTAR ASIGNADO A OTRO SUMINISTRO).
                      tbDetalleClienteMedidorHistorico = s.createQuery("FROM TbDetalleClienteMedidorHistorico where idMedidor = :codMedidor order by numDetalle desc", TbDetalleClienteMedidorHistorico.class)
                                .setParameter("codMedidor", codMedidor)
                                .setMaxResults(1)
                                .uniqueResult();
                      
                        if (tbDetalleClienteMedidorHistorico != null) {
                            ultimoIdTipoMovimientEncontradoEnTbDetalleClienteMedidorHistorico = tbDetalleClienteMedidorHistorico.getIdTipoMovT();
                            suministroEncontradoEnTbDetalleClienteMedidorHistorico = tbDetalleClienteMedidorHistorico.getNumInscripcion();
                            parametroTipoMovimientoMedidor = Parametro.getTipoMovimientoDetalleClienteMedidor(ultimoIdTipoMovimientEncontradoEnTbDetalleClienteMedidorHistorico);
                            switch (parametroTipoMovimientoMedidor) {
                                case IdTipoMovimientoT_RETIRO_TEMPORAL:
                                    if (suministroEncontradoEnTbDetalleClienteMedidorHistorico != numSuministro) {
                                        throw new ExceptionRegistrarAccion("EL ÚLTIMO MOVIMIENTO DEL MEDIDOR ES DE RETIRO TEMPORAL Y EL SUMINISTRO ES DIFERENTE AL SUMINISTRO QUE SE LE VA A INSTALAR EL MEDIDOR.");
                                    }
                                    break;
                                case IdTipoMovimientoT_RETIRO_DEFINITIVO:
                                    break;
                                default:
                                    throw new ExceptionRegistrarAccion("EL ÚLTIMO MOVIMIENTO DEL MEDIDOR ES DE " + parametroTipoMovimientoMedidor.getDescripcion());
                            }
                        }
                        //ULTIMO MOVIMIENTO DEL SUMINISTRO(EL SUMINISTRO NO DEBE ESTAR MEDIDOR ASIGNADO).
                      tbDetalleClienteMedidorHistorico = s.createQuery("FROM TbDetalleClienteMedidorHistorico where numInscripcion = :numSuministro order by numDetalle desc", TbDetalleClienteMedidorHistorico.class)
                                .setParameter("numSuministro", numSuministro)
                                .setMaxResults(1)
                                .uniqueResult();
                      
                        if (tbDetalleClienteMedidorHistorico != null) {
                            ultimoIdTipoMovimientEncontradoEnTbDetalleClienteMedidorHistorico = tbDetalleClienteMedidorHistorico.getIdTipoMovT();
                            medidorEncontradoEnTbDetalleClienteMedidorHistorico = tbDetalleClienteMedidorHistorico.getIdMedidor();
                            parametroTipoMovimientoMedidor = Parametro.getTipoMovimientoDetalleClienteMedidor(ultimoIdTipoMovimientEncontradoEnTbDetalleClienteMedidorHistorico);
                            switch (parametroTipoMovimientoMedidor) {
                                case IdTipoMovimientoT_RETIRO_TEMPORAL:
                                    if (medidorEncontradoEnTbDetalleClienteMedidorHistorico.compareTo(codMedidor) != 0) {
                                        throw new ExceptionRegistrarAccion("EL MEDIDOR QUE SE HA RETIRADO TEMPORALMENTE AL SUMINISTRO ES DIFERENTE AL MEDIDOR QUE SE LE VA A INSTALAR.");
                                    }
                                    break;
                                case IdTipoMovimientoT_RETIRO_DEFINITIVO:
                                    break;
                                default:
                                    throw new ExceptionRegistrarAccion("EL ÚLTIMO MOVIMIENTO DEL SUMINISTRO ES DE " + parametroTipoMovimientoMedidor.getDescripcion());
                            }
                        }
                        break;
                    case IdTipoAccion_RetiroMedidorParaAfericion:
                        //ULTIMO MOVIMIENTO DEL MEDIDOR(EL MEDIDOR DEBE ESTAR ASIGNADO AL SUMINISTRO QUE SE LE VA A RETIRAR).
                      tbDetalleClienteMedidorHistorico = s.createQuery("FROM TbDetalleClienteMedidorHistorico where idMedidor = :codMedidor order by numDetalle desc", TbDetalleClienteMedidorHistorico.class)
                                .setParameter("codMedidor", codMedidor)
                                .setMaxResults(1)
                                .uniqueResult();
                      
                        if (tbDetalleClienteMedidorHistorico == null) {
                            throw new ExceptionRegistrarAccion("MEDIDOR NO ESTÁ ASIGNADO A NINGÚN SUMINISTRO.");
                        } else {
                            ultimoIdTipoMovimientEncontradoEnTbDetalleClienteMedidorHistorico = tbDetalleClienteMedidorHistorico.getIdTipoMovT();
                            suministroEncontradoEnTbDetalleClienteMedidorHistorico = tbDetalleClienteMedidorHistorico.getNumInscripcion();
                            parametroTipoMovimientoMedidor = Parametro.getTipoMovimientoDetalleClienteMedidor(ultimoIdTipoMovimientEncontradoEnTbDetalleClienteMedidorHistorico);
                            switch (parametroTipoMovimientoMedidor) {
                                case IdTipoMovimientoT_INSTALACION:
                                case IdTipoMovimientoT_REINSTALACION:
                                case IdTipoMovimientoT_RETIRO_TEMPORAL:
                                    if (suministroEncontradoEnTbDetalleClienteMedidorHistorico != numSuministro) {
                                        throw new ExceptionRegistrarAccion("EL SUMINISTRO QUE ESTÁ ASIGNADO AL MEDIDOR ES DIFERENTE AL SUMINISTRO QUE SE LE VA A RETIRAR EL MEDIDOR.");
                                    }
                                    break;
                                case IdTipoMovimientoT_RETIRO_DEFINITIVO:
                                    if (suministroEncontradoEnTbDetalleClienteMedidorHistorico == numSuministro) {
                                        throw new ExceptionRegistrarAccion("EL ÚLTIMO MOVIMIENTO DEL MEDIDOR ES DE RETIRO DEFINITIVO CON EL MISMO SUMINISTRO QUE SE LE QUIERE RETIRAR EL MEDIDOR.");
                                    }
                                    break;
                            }
                        }
                        //ULTIMO MOVIMIENTO DEL SUMINISTRO(EL SUMINISTRO DEBE TENER EL MEDIDOR A RETIRAR).
                      tbDetalleClienteMedidorHistorico = s.createQuery("FROM TbDetalleClienteMedidorHistorico where numInscripcion = :numSuministro order by numDetalle desc", TbDetalleClienteMedidorHistorico.class)
                                .setParameter("numSuministro", numSuministro)
                                .setMaxResults(1)
                                .uniqueResult();
                      
                        if (tbDetalleClienteMedidorHistorico == null) {
                            throw new ExceptionRegistrarAccion("SUMINISTRO NO TIENE ASIGNADO NINGÚN MEDIDOR");
                        } else {
                            ultimoIdTipoMovimientEncontradoEnTbDetalleClienteMedidorHistorico = tbDetalleClienteMedidorHistorico.getIdTipoMovT();
                            medidorEncontradoEnTbDetalleClienteMedidorHistorico = tbDetalleClienteMedidorHistorico.getIdMedidor();
                            parametroTipoMovimientoMedidor = Parametro.getTipoMovimientoDetalleClienteMedidor(ultimoIdTipoMovimientEncontradoEnTbDetalleClienteMedidorHistorico);
                            switch (parametroTipoMovimientoMedidor) {
                                case IdTipoMovimientoT_INSTALACION:
                                case IdTipoMovimientoT_REINSTALACION:
                                case IdTipoMovimientoT_RETIRO_TEMPORAL:
                                    if (medidorEncontradoEnTbDetalleClienteMedidorHistorico.compareTo(codMedidor) != 0) {
                                        throw new ExceptionRegistrarAccion("EL MEDIDOR QUE ESTÁ ASIGNADO AL SUMINISTRO ES DIFERENTE AL MEDIDOR QUE SE LE VA A RETIRAR.");
                                    }
                                    break;
                                case IdTipoMovimientoT_RETIRO_DEFINITIVO:
                                    if (medidorEncontradoEnTbDetalleClienteMedidorHistorico.compareTo(codMedidor) == 0) {
                                        throw new ExceptionRegistrarAccion("EL ÚLTIMO MOVIMIENTO DEL SUMINISTRO ES DE RETIRO DEFINITIVO CON EL MISMO MEDIDOR QUE SE LE QUIERE RETIRAR.");
                                    }
                                    break;
                            }
                        }
                        break;
                }
            }
        }
    }

    private void registrarCargoSuministro(Session s, int idPeriodoAnioAsignar, int idPeriodoMesAsignar, TbServicio tbServicio, TbSuministro tbSuministro) {
        Date now = Calendar.getInstance().getTime();
        TbCargosSuministro tbCargosSuministro = new TbCargosSuministro();
        tbCargosSuministro.setFechaRegistro(now);
        tbCargosSuministro.setIdPeriodoAnio(idPeriodoAnioAsignar);
        tbCargosSuministro.setIdPeriodoMes(idPeriodoMesAsignar);
        tbCargosSuministro.setIdUsuarioRegistro(this.servicioUsuario.getDniUsuario());
        tbCargosSuministro.setMonto(tbServicio.getPrecio());
        tbCargosSuministro.setTbConceptos(tbServicio.getTbConceptos());
        tbCargosSuministro.setTbSuministro(tbSuministro);
        tbCargosSuministro.setIdEstadoCargoT(Parametro.IdEstadoCargoSuministro_POR_FACTURAR.getVal());
        tbCargosSuministro.setNumServicio(tbServicio.getNumServicio());
        s.persist(tbCargosSuministro);
        s.flush();
    }

    @Override
    public void guardarIncidenciaOperacional(TbIncidenciaOperacional tbIncidenciaOperacional) throws Exception {

        Session s = null;
        Integer idCorrIncidenciaOpe = null;
        try {
            s = Sesion.getSesionComercial();
            if (tbIncidenciaOperacional != null) {
                tbIncidenciaOperacional.setIdUsuario(servicioUsuario.getDniUsuario());
                tbIncidenciaOperacional.setNombreUsuario(servicioUsuario.getUsuario().getNombreCalculado());
                System.out.println("------------" + servicioUsuario.getUsuario().getNombreCalculado());
                tbIncidenciaOperacional.setFechaRegistro(new Date());
                s.persist(tbIncidenciaOperacional);
                s.flush();
            }
            System.out.println("------------cantidad de usuarios = " + tbIncidenciaOperacional.getIdCorrIncidenciaOperacional());
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public boolean registraAccionesIndividuales(Session sesion, List<ObjetoRegistrarAccion> listaObjetoRegistrarAccion, TbUsuarioPotencialUnd tbUsuarioPotencialUnd) throws NullPointerException, IllegalArgumentException, Exception {
        boolean bandera = Boolean.FALSE;
        Boolean existe = Boolean.FALSE;
        Session ss = null;
        try {
            if (sesion == null) {
                ss = Sesion.getSesionComercial();
            } else {
                ss = sesion;
            }
            
            for (ObjetoRegistrarAccion objetoRegistrarAccion : listaObjetoRegistrarAccion) {
                evaluarAccion(objetoRegistrarAccion);
                if (objetoRegistrarAccion.getTbAccionCliente().getTbAccion() != null) {
                    Long numSuministro = null;
                    Boolean accionConCargo = null;
                    String codMedidor = null;
                    if (objetoRegistrarAccion.getTbAccionCliente().getTbSuministro() != null) {
                        numSuministro = objetoRegistrarAccion.getTbAccionCliente().getTbSuministro().getNumInscripcion();
                        accionConCargo = objetoRegistrarAccion.getTbAccion().getFlagConCargo();
                        Integer codTipoAccion = objetoRegistrarAccion.getTbTipoClasificacionAccionArea().getTbTipoAccion().getCodTipoAccion();
                        codMedidor = objetoRegistrarAccion.getTbAccionCliente().getIdMedidor();
                        validarTipoAccionCorte(ss, codTipoAccion, numSuministro, accionConCargo);
                        validarMovimientoMedidorASuministro(ss, codTipoAccion, numSuministro, codMedidor);
                        List<TableBeanBinding_ImpedimentosPermanentesSuministro> lista = consultaCASDAOLocal.getListaImpedimentosPermanentesSuministro(ss, numSuministro);
                        if (lista != null && !lista.isEmpty()) {
                            String relacionImpedimento = "";
                            for (TableBeanBinding_ImpedimentosPermanentesSuministro temp : lista) {
                                relacionImpedimento += temp.getImpedimento() + ", ";
                            }
                            throw new ExceptionRegistrarAccion("EL SUMINISTRO TIENE IMPEDIMENTO(S) PERMANENTE(S): \"" + relacionImpedimento.substring(0, relacionImpedimento.lastIndexOf(", ")) + "\"");
                        }
                    }

                    existe = consultaCASDAOLocal.verificarExisteAccion(ss, numSuministro, objetoRegistrarAccion.getTbTipoClasificacionAccionArea().getTbTipoAccion().getCodTipoAccion());
                    if (!existe) {
                        if(tbUsuarioPotencialUnd != null) {
                            objetoRegistrarAccion.getTbAccion().setTbUsuarioPotencialUnd(tbUsuarioPotencialUnd);
                            System.out.println("----------------------" + objetoRegistrarAccion.getTbAccion().getTipoControl());
                        }
                        Boolean inserto = this.registrarAccionIndividual(ss, objetoRegistrarAccion.getTbAccion(), objetoRegistrarAccion.getTbAccionCliente(), objetoRegistrarAccion.getTbTipoClasificacionAccionArea());
                        if (inserto != null) {
                            bandera = true;
                        }
                    } else {
                        throw new ExceptionRegistrarAccion("SUMINISTRO YA CUENTA CON TIPO DE ACCIÓN: \"" + objetoRegistrarAccion.getTbTipoClasificacionAccionArea().getTbTipoAccion().getDescripcionAccion() + "\" REGISTRADA.");
                    }
                }
            }
        } catch (Exception e) {
            throw e;
        } finally {
            if (ss != sesion) {
                Sesion.cerrarSession(sesion);
            }
        }

        return bandera;
    }

    private Boolean registrarAccionIndividual(Session sesion, TbAccion tbAccion, TbAccionCliente tbAccionCliente, TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea) throws Exception {
        Boolean bandera = Boolean.FALSE;
        Boolean accionConCargo = null;
        tbAccion.setTbTipoClasificacionAccionArea(tbTipoClasificacionAccionArea);
        tbAccion.setFlagAnulada(Boolean.FALSE);
        tbAccion.setCantidad(1);
        accionConCargo = tbAccion.getFlagConCargo();
        sesion.persist(tbAccion);
        sesion.flush();
        tbAccionCliente.setIdAccion(tbAccion.getIdAccion());
        tbAccionCliente.setTbAccion(tbAccion);
        sesion.persist(tbAccionCliente);
        sesion.flush();
        if (tbAccionCliente.getTbSuministro() != null) {
            registrarComportamientoComercialRegistrarOcurrencia(sesion, tbAccionCliente, accionConCargo);
        }
        bandera = true;

        return bandera;
    }

    private void registrarComportamientoComercialRegistrarOcurrencia(Session sesion, TbAccionCliente tbAccionCliente, Boolean accionConCargo) {
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        String sinCargo = " (SIN CARGO)";
        if (accionConCargo != null && accionConCargo) {
            sinCargo = "";
        }
        comportamientoComercial.setDescripcion("SE REGISTRÓ OCURRENCIA DEL LA ACCIÓN No " + tbAccionCliente.getTbAccion().getTbTipoClasificacionAccionArea().getTbTipoAccion().getCodTipoAccion() + " - " + tbAccionCliente.getTbAccion().getTbTipoClasificacionAccionArea().getTbTipoAccion().getDescripcionAccion() + sinCargo + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
        comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_REGISTRAR_OCURRENCIA.getVal());
        comportamientoComercial.setNumAnexo(tbAccionCliente.getIdAccion().toString());
        comportamientoComercial.setTbSuministro(tbAccionCliente.getTbSuministro());
        sesion.persist(comportamientoComercial);
        sesion.flush();
    }
    //**************************************************************************

    public RegistrarAccionesDAOLocal getRegistrarAccionesDAOLocal() {
        return registrarAccionesDAOLocal;
    }

    public void setRegistrarAccionesDAOLocal(RegistrarAccionesDAOLocal registrarAccionesDAOLocal) {
        this.registrarAccionesDAOLocal = registrarAccionesDAOLocal;
    }

    public ConsultaCASDAOLocal getConsultaCASDAOLocal() {
        return consultaCASDAOLocal;
    }

    public void setConsultaCASDAOLocal(ConsultaCASDAOLocal consultaCASDAOLocal) {
        this.consultaCASDAOLocal = consultaCASDAOLocal;
    }
    private RegistrarAccionesDAOLocal registrarAccionesDAOLocal;
    private ConsultaCASDAOLocal consultaCASDAOLocal;

}
