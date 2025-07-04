/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cobranza.bussiness;

import cas.dao.ConsultaCASDAOLocal;
import catastro.dao.AdministrarSuministroDAOLocal;
import cobranza.dao.AdministrarProgramaCortesDAO;
import cobranza.dao.AdministrarProgramaCortesDAOLocal;
import comercial.dao.entity.TbCategoriaTasasConvenioFacadeLocal;
import comercial.entity.TbCargaTrabajo;
import comercial.entity.TbCategoriaTasasConvenio;
import comercial.entity.TbCategoriaTasasConvenioPK;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbConexionDesague;
import comercial.entity.TbNota;
import comercial.entity.TbProcesoJudicial;
import comercial.entity.TbProcesoJudicialRecibos;
import comercial.entity.TbProcesoJudicialSeguimiento;
import comercial.entity.TbProgramaCorte;
import comercial.entity.TbProgramaLevantamiento;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbSuministro;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionComercial;
import exceptions.ExceptionSuministroCargaTrabajoOperador;
import exceptions.ExceptionSuministroCargaTrabajoOperador.ErrorAvanceSuministroCargaTrabajoOperador;
import exceptions.ExceptionSuministroProgramaCortesArchivo;
import exceptions.ExceptionSuministroProgramaCortesArchivo.ErrorAvanceSuministroProgramaCortesArchivo;
import exceptions.ExceptionUsuario;
import helper.Fecha;
import helper.Utiles_Convert_Entidad_TO;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.ProgramaCorteDetalle;
import pojo.SuministroProgramaCortesError;
import pojo.SuministrosAptosCargaTrabajoOperadorArchivo;
import pojo.SuministrosAptosProgramaCortesArchivo;
import pojo.SuministrosCargaTrabajoOperadorError;
import pojo.SuministrosCargaTrabajoOperadorRechazo;
import pojo.SuministrosProgramaCortesRechazo;
import pojo.TableBeanBinding_ImpedimentosPermanentesSuministro;
import pojo.TableBeanBinding_PrevioProgramaCortes;
import pojo.ca_TableBeanBinding_Suministros_Hijos;
import pojo.cob_TableBeanBinding_ConsultarProcesoJudicial;
import pojo.cob_TableBeanBinding_ConsultarRecibosDelProcesoJudicial;
import pojo.cob_TableBeanBinding_ConsultarRecibosProcesoJudicial;
import pojo.me_TableBeanBinding_Previo_Reaperturas;
import seguridad.servicios.ServicioUsuario;
import to.TO_SuministroActivarDesactivarFacturacion;
import to.TO_SuministroCortarActivarTomaLectura;
import to.TO_SuministroGrupo;
import to.TO_SuministroHeader;

/**
 *
 * @author jacosta
 */
public class AdministrarProgramaCortesBusiness implements AdministrarProgramaCortesBusinessLocal {

    @Override
    public String generarProgramaCortesByStoredProcedure(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int id_sector, int num_zona, String dniUsuario, String cadenaIdZonas, String cadenaIdCategorias, Long canCortes, Boolean flagPorRangoDeuda, Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses) throws Exception {
        Session s = null;
        String mensaje = "";
        try {
            s = Sesion.getSesionComercial();
            mensaje = administrarProgramaCortesDAOLocal.generarProgramaCortesByStoredProcedure(s, anio, mes, id_provincia, id_distrito, id_ciclo, id_sector, num_zona, dniUsuario, cadenaIdZonas, cadenaIdCategorias,  canCortes, flagPorRangoDeuda, rangoInferior, rangoSuperior, opcionNumMeses, numMeses);
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }
    
    @Override
    public String generarProgramaCortesSimpleByStoredProcedureNeo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT) throws Exception{
        Session s = null;
        String mensaje = "";
        try {
            s = Sesion.getSesionComercial();
            mensaje = administrarProgramaCortesDAOLocal.generarProgramaCortesSimpleByStoredProcedureNeo(s, anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros, idTipoServiceT);
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }
    @Override
    public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaCortesSimple(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector, String cadenaIdZonas, String cadenaIdCategorias, Boolean flagPorRangoDeuda, Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses, int cantidadCortes, boolean soloSuministrosConConvenio) throws Exception{
        Session s = null;
        List<TableBeanBinding_PrevioProgramaCortes> lista;
        List<TableBeanBinding_PrevioProgramaCortes> listaLimitada = null;
        try{
            s = Sesion.getSesionComercial();
            lista = administrarProgramaCortesDAOLocal.obtenerPrevioProgramaCortesSimple(s, anio, mes, id_provincia, id_distrito, id_ciclo, id_sector, cadenaIdZonas, cadenaIdCategorias, flagPorRangoDeuda, rangoInferior, rangoSuperior, opcionNumMeses, numMeses,cantidadCortes, soloSuministrosConConvenio);
            if (lista != null && !lista.isEmpty()){
                listaLimitada = new ArrayList<TableBeanBinding_PrevioProgramaCortes>(1);
                for(TableBeanBinding_PrevioProgramaCortes temp :lista){
                    Parametro param =Parametro.getCategoria(temp.getIdCategoria().toString());
                    temp.setDescCategoria(param.getDescripcion());
                    listaLimitada.add(temp);
                }
            }
        }finally{
            Sesion.cerrarSession(s);
        }
        return listaLimitada;
    }
    @Override
    public TbProgramaCorte buscarProgramaCortes(long numPrograma) throws Exception {
        Session s = null;
        TbProgramaCorte tbProgramaCorte = null;
        try {
            s = Sesion.getSesionComercial();
            tbProgramaCorte = administrarProgramaCortesDAOLocal.buscarProgramaCortes(s, numPrograma);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbProgramaCorte;
    }
    
    @Override
    public TbProgramaLevantamiento buscarProgramaLevantamientos(long numPrograma) throws Exception {
        Session s = null;
        TbProgramaLevantamiento tbProgramaLevantamiento = null;
        try {
            s = Sesion.getSesionComercial();
            tbProgramaLevantamiento = administrarProgramaCortesDAOLocal.buscarProgramaLevantamientos(s, numPrograma);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbProgramaLevantamiento;
    }

    @Override
    public boolean existeProgramaCortes(long numPrograma, int idProvincia, int idDistrito, int idCiclo) throws ExceptionComercial, Exception {
        boolean flag = false;
        Session s = null;
        TbProgramaCorte tbProgramaCorte = null;
        try {
            s = Sesion.getSesionComercial();
            tbProgramaCorte = administrarProgramaCortesDAOLocal.buscarProgramaCortes(s, numPrograma);
            if (tbProgramaCorte == null) {
                throw new ExceptionComercial("PROGRAMA DE CORTES NO ENCONTRADO");
            }
            if (tbProgramaCorte.getIdProvincia() != idProvincia) {
                throw new ExceptionComercial("PROGRAMA DE CORTES NO CORRESPONDE A PROVINCIA SELECCIONADA");
            }
            if (tbProgramaCorte.getIdDistrito() != idDistrito) {
                throw new ExceptionComercial("PROGRAMA DE CORTES NO CORRESPONDE A DISTRITO SELECCIONADO");
            }
            if (tbProgramaCorte.getIdCiclo() != idCiclo) {
                throw new ExceptionComercial("PROGRAMA DE CORTES NO CORRESPONDE A CICLO SELECCIONADO");
            }
            flag = true;
        } catch (ExceptionComercial ec) {
            throw ec;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    @Override
    public long hayReaperturasPendientes(int idProvincia, int idDistrito, int idCiclo, boolean flag_inserta_accion, String dniUsuario) throws ExceptionComercial, Exception {
        long cantidad = 0;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            Query q1 = s.createSQLQuery("select cast(count(*)as int) from sp_cob_obtener_reaperturas_pendientes(?,?,?,?,?)").setInteger(0, idProvincia).setInteger(1, idDistrito).setInteger(2, idCiclo).setBoolean(3, flag_inserta_accion).setString(4, dniUsuario);
            cantidad = ((Integer) q1.uniqueResult()).intValue();
            if (cantidad == 0) {
                throw new ExceptionComercial("NO HAY REAPERTURAS PENDIENTES");
            }
        } catch (ExceptionComercial ec) {
            throw ec;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return cantidad;
    }

    @Override
    public TbCategoriaTasasConvenio buscarCategoriaTasasConvenio(long idCorrCategoria, String idTipoConvenioT) throws Exception {
        TbCategoriaTasasConvenio categoriaTasasConvenio;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbCategoriaTasasConvenioPK pk = new TbCategoriaTasasConvenioPK(idCorrCategoria, idTipoConvenioT);
            categoriaTasasConvenio = tbCategoriaTasasConvenioFacadeLocal.buscar(s, pk);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return categoriaTasasConvenio;
    }

    @Override
    public void guardarCategoriaTasasConvenio(TbCategoriaTasasConvenio categoriaTasasConvenio) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.saveOrUpdate(categoriaTasasConvenio);
            s.flush();

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public List<cob_TableBeanBinding_ConsultarProcesoJudicial> buscar_ProcesosJudiciales(Long num_inscripcion) throws Exception {
        Session s = null;
        List<cob_TableBeanBinding_ConsultarProcesoJudicial> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("cob_TableBeanBinding_ConsultarProcesoJudicial.getConsultaProcesosJudiciales").setLong(0, num_inscripcion).list();

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;

    }

    @Override
    public List<cob_TableBeanBinding_ConsultarRecibosProcesoJudicial> buscar_recibosProcesosJudiciales(Long num_inscripcion) throws Exception {
        Session s = null;
        List<cob_TableBeanBinding_ConsultarRecibosProcesoJudicial> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("cob_TableBeanBinding_ConsultarRecibosProcesoJudicial.getConsultaProcesosJudiciales").setLong(0, num_inscripcion).list();

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;

    }

    @Override
    public List<TbProcesoJudicialSeguimiento> buscar_seguimientoProcesosJudiciales(Long num_proceso) throws Exception {
        Session s = null;
        List<TbProcesoJudicialSeguimiento> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.createQuery("from TbProcesoJudicialSeguimiento as o where o.tbProcesoJudicial.seCorrProcesoJudicial=? order by o.seCorrProcesoJudicialSeguimiento desc ").setLong(0, num_proceso).list();

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;

    }

    @Override
    public TbProcesoJudicial buscar_ProcesoJudicial(Long idProcesoJudicial) throws Exception {
        Session s = null;
        TbProcesoJudicial procesoJudicial = null;
        try {
            s = Sesion.getSesionComercial();
            procesoJudicial = (TbProcesoJudicial) s.get(TbProcesoJudicial.class, idProcesoJudicial);


        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return procesoJudicial;
    }

    @Override
    public void actualizarEstadoProcesoJudicial(TbProcesoJudicial procesoJudicial, TbProcesoJudicialSeguimiento seguimiento) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.update(procesoJudicial);
            s.save(seguimiento);
            if (seguimiento.getIdEstadoProcesoJudicialT().equals(Parametro.IdEstadoProcesoJudicial_BAJA.getVal())) {
                List<TbProcesoJudicialRecibos> lista = s.createQuery("from TbProcesoJudicialRecibos as o where o.tbProcesoJudicial.seCorrProcesoJudicial=? ").setLong(0, procesoJudicial.getSeCorrProcesoJudicial()).list();
                for (TbProcesoJudicialRecibos recibo : lista) {
                    TbReciboFacturacion reciboFacturacion = (TbReciboFacturacion) s.createQuery("from TbReciboFacturacion as o where o.reccolSerie=? and o.reccolCodigo=? and o.reccolVerificacion=?").setString(0, recibo.getReccolSerie()).setString(1, recibo.getReccolCodigo()).setString(2, recibo.getReccolVerificacion()).uniqueResult();
                    reciboFacturacion.setFlagJudicial(false);
                    s.update(reciboFacturacion);
                    if (reciboFacturacion.getFlagAfectadoNota() == true) {
                        TbNota nota = (TbNota) s.createQuery("from TbNota as n where n.notaSerie=? and n.notaCodigo=? and n.notaVerificacion=?").setString(0, recibo.getNotaSerie()).setString(1, recibo.getNotaCodigo()).setString(2, recibo.getNotaVerificacion()).uniqueResult();
                        nota.setFlagJudicial(false);
                        s.update(nota);
                    }
                }
            }
            s.flush();

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public void guardarProcesoJudicial(TbProcesoJudicial procesoJudicial, TbProcesoJudicialSeguimiento seguimiento, List<TbReciboFacturacion> lista_recibos) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            procesoJudicial.setMonto(BigDecimal.ZERO);
            s.save(procesoJudicial);
            s.save(seguimiento);
            BigDecimal monto_total = new BigDecimal(BigInteger.ZERO);

            for (TbReciboFacturacion reciboFacturacion : lista_recibos) {
                TbProcesoJudicialRecibos judicialRecibos = new TbProcesoJudicialRecibos();
                judicialRecibos.setReccolSerie(reciboFacturacion.getReccolSerie());
                judicialRecibos.setReccolCodigo(reciboFacturacion.getReccolCodigo());
                judicialRecibos.setReccolVerificacion(reciboFacturacion.getReccolVerificacion());
                judicialRecibos.setReciboAnio(reciboFacturacion.getAnioFacturacion());
                judicialRecibos.setReciboMes(reciboFacturacion.getMesFacturacion());
                reciboFacturacion.setFlagJudicial(true);
                s.saveOrUpdate(reciboFacturacion);
                monto_total = monto_total.add(reciboFacturacion.getTotalPendiente());
                
                if (reciboFacturacion.getFlagAfectadoNota()) {
                    TbNota nota = (TbNota) s.get(TbNota.class, reciboFacturacion.getTbNota().getIdCorrTbNota());
                    nota.setFlagJudicial(true);
                    s.saveOrUpdate(nota);
                    judicialRecibos.setNotaVerificacion(nota.getNotaVerificacion());
                    judicialRecibos.setNotaCodigo(nota.getNotaCodigo());
                    judicialRecibos.setNotaSerie(nota.getNotaSerie());
                    judicialRecibos.setFlagRefacturado(Boolean.TRUE);
                    monto_total = monto_total.add((nota.getIdTipoNota() == 1 ? nota.getTotalPagoUsuario().multiply(new BigDecimal(-1)) : nota.getTotalPagoUsuario()));
                } 
                judicialRecibos.setTbProcesoJudicial(procesoJudicial);
                s.save(judicialRecibos);
            }
            procesoJudicial.setMonto(monto_total);
            s.update(procesoJudicial);
            s.flush();

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public List<cob_TableBeanBinding_ConsultarRecibosDelProcesoJudicial> consultarRecibosRelacionadosProcesoJudicial(Long num_proceso) throws Exception {
        Session s = null;
        List<cob_TableBeanBinding_ConsultarRecibosDelProcesoJudicial> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("cob_TableBeanBinding_ConsultarRecibosDelProcesoJudicial.getConsultaRedibosDelProcesosJudiciales").setLong(0, num_proceso).list();

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;

    }

    @Override
    public TO_SuministroActivarDesactivarFacturacion buscarSuministroNumInscripcionActivarDesactivarFacturacion(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        TO_SuministroActivarDesactivarFacturacion activarDesactivarFacturacion = null;
        Session s = null;
        TO_SuministroHeader suministroHeader;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = this.administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcion);
            verificarSuministro(tbSuministro);
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            validarSuministroPrincipalActCorFact(tbSuministro);
            if(tbSuministro.getFlagFacturacion()){ //TIENE LA FACTURACION ACTIVA
                verificarConexionesSuministro(s, tbSuministro.getNumInscripcion());
            }
            suministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
            activarDesactivarFacturacion = new TO_SuministroActivarDesactivarFacturacion();
            activarDesactivarFacturacion.setToSuministroHeader(suministroHeader);
            activarDesactivarFacturacion.setFlagFacturacion(tbSuministro.getFlagFacturacion());

        } catch (ExceptionAdministrarSuministro ea) {
            verlog.warn(ea.getMessage(), ea);
            throw ea;
        } catch (Exception e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return activarDesactivarFacturacion;
    }
    
    private void validarSuministroPrincipalActCorFact(TbSuministro tbSuministro){
        if(Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.compare(tbSuministro.getIdTipoSuministroT())){
            throw new ExceptionAdministrarSuministro("NO SE PERMITE CORTAR/ACTIVAR FACTURACI&Oacute;N DE UN SUMINISTRO MULTIFAMILIAR PRINCIPAL");
        }
    }
    
    @Override
    public TO_SuministroCortarActivarTomaLectura buscarSuministroNumInscripcionCortarActivarTomaLectura(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        TO_SuministroCortarActivarTomaLectura cortarActivarTomaLectura = null;
        Session s = null;
        TO_SuministroHeader suministroHeader = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = this.administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcion);
            verificarSuministro(tbSuministro);
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            suministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
            cortarActivarTomaLectura = new TO_SuministroCortarActivarTomaLectura();
            cortarActivarTomaLectura.setToSuministroHeader(suministroHeader);
            cortarActivarTomaLectura.setFlagTomaLectura(tbSuministro.isFlagImpedimentoTomaLecturas());

        } catch (ExceptionAdministrarSuministro ea) {
            verlog.warn(ea.getMessage(), ea);
            throw ea;
        } catch (Exception e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return cortarActivarTomaLectura;
    }

    @Override
    public boolean modificaSuministroFlagFacturacion(Long numInscripcion, boolean flagFacturacionActual, String observaciones) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        boolean activarDesactivarFacturacion = false;
        Session s = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = this.administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcion);
            verificarSuministro(tbSuministro);
            validarSuministroPrincipalActCorFact(tbSuministro);
            tx = s.beginTransaction();
            tx.begin();            
            tbSuministro.setFlagFacturacion(!flagFacturacionActual);
            s.update(tbSuministro);
            s.flush();
            activarDesactivarFacturacion = true;
            registrarComportamientoComercialActivarCortarFacturacion(s, tbSuministro, !flagFacturacionActual, observaciones);
            activarCortarFacturacionSuministroPadre(s, tbSuministro, !flagFacturacionActual);
            tx.commit();
        }catch(Exception ex){
            if (tx != null) {
                tx.rollback();
            }
            activarDesactivarFacturacion = false;
            throw ex;
        }finally {
            Sesion.cerrarSession(s);
        }
        return activarDesactivarFacturacion;
    }
    
    @Override
    public void activarCortarFacturacionSuministroPadre(Session s, TbSuministro tbSuministro, boolean flagFacturacion)throws Exception{
        if(Parametro.IdTipoSuministroT_MULTIFAMILIAR_SECUNDARIA.compare(tbSuministro.getIdTipoSuministroT())){
            TbSuministro suministroPadre;
            String observaciones;
            suministroPadre = administrarSuministroDAOLocal.buscarSuministro_L(s, tbSuministro.getNumInscripcionPadre());            
            verificarSuministro(suministroPadre);
            if(flagFacturacion && !suministroPadre.getFlagFacturacion()){ 
                suministroPadre.setFlagFacturacion(flagFacturacion);
                s.update(suministroPadre);
                observaciones = " POR ACTIVAR FACTURACIÓN A SUMINISTRO HIJO "+tbSuministro.getNumInscripcion();
                registrarComportamientoComercialActivarCortarFacturacion(s, suministroPadre, flagFacturacion, observaciones);
            }else if(!flagFacturacion && suministroPadre.getFlagFacturacion()){
                List<ca_TableBeanBinding_Suministros_Hijos> suminHijos = administrarSuministroDAOLocal.buscarSuministrosHijos(s, tbSuministro.getNumInscripcionPadre());
                TbSuministro sHijo;
                boolean hijosCortados = true;
                for(ca_TableBeanBinding_Suministros_Hijos hijo:suminHijos){
                    sHijo = administrarSuministroDAOLocal.buscarSuministro_L(s, hijo.getNum_inscrip());
                    if(Parametro.IdTipoSuministroT_MULTIFAMILIAR_SECUNDARIA.compare(sHijo.getIdTipoSuministroT())){
                        if(sHijo.getFlagFacturacion()){
                            hijosCortados = false;
                            break;
                        }
                    }                    
                }
                if(hijosCortados){
                    suministroPadre.setFlagFacturacion(flagFacturacion);
                    s.update(suministroPadre);
                    observaciones = " POR TENER TODOS SUS SUMINISTROS SECUNDARIOS CON FACTURACIÓN CORTADA";
                    registrarComportamientoComercialActivarCortarFacturacion(s, suministroPadre, flagFacturacion, observaciones);
                }
            }
        }
    }
    
    @Override
    public void registrarComportamientoComercialActivarCortarFacturacion(Session s,TbSuministro tbSuministro,boolean flagFacturacion, String observaciones){
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        String motivo = flagFacturacion?"ACTIVÓ":"CORTÓ";
        String idTipoAnexo = flagFacturacion?Parametro.IdAnexo_ACTIVAR_FACTURACION.getVal():Parametro.IdAnexo_CORTAR_FACTURACION.getVal();
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("SE " + motivo + " FACTURACIÓN POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado() + ". MOTIVO: " + observaciones);
        comportamientoComercial.setFechaProceso(new Fecha().getDate());
        comportamientoComercial.setIdTipoAnexo(idTipoAnexo);
        comportamientoComercial.setNumAnexo("" + servicioUsuario.getDniUsuario());
        comportamientoComercial.setTbSuministro(tbSuministro);            
        s.save(comportamientoComercial);
        s.flush();
    }
    @Override
    public boolean modificaSuministroFlagTomaLectura(Long numInscripcion, boolean flagTomaLectura, String motivo) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        boolean activarDesactivarTomaLectura = false;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = this.administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcion);
            verificarSuministro(tbSuministro);
            if (tbSuministro.getIdTipoSuministroT().compareTo(Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.getVal()) == 0) {
                List<ca_TableBeanBinding_Suministros_Hijos> buscarSuministrosHijos = this.administrarSuministroDAOLocal.buscarSuministrosHijos(s, numInscripcion);
                for (ca_TableBeanBinding_Suministros_Hijos suministroHijo : buscarSuministrosHijos) {
                    TbSuministro tbSuministroHijo = this.administrarSuministroDAOLocal.buscarSuministro_L(s, suministroHijo.getNum_inscrip());
                    tbSuministroHijo.setFlagImpedimentoTomaLecturas(flagTomaLectura);
                    verificarSuministro(tbSuministroHijo);
                    this.administrarSuministroDAOLocal.actualizaSuministro(s, tbSuministroHijo);
                    registrarComportamientoComercialActivarCortarTomaLectura(s, tbSuministroHijo, flagTomaLectura,motivo);
                }
            }
            tbSuministro.setFlagImpedimentoTomaLecturas(flagTomaLectura);
            activarDesactivarTomaLectura = this.administrarSuministroDAOLocal.actualizaSuministro(s, tbSuministro);
            registrarComportamientoComercialActivarCortarTomaLectura(s, tbSuministro, flagTomaLectura,motivo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return activarDesactivarTomaLectura;
    }
    
    private void registrarComportamientoComercialActivarCortarTomaLectura(Session s, TbSuministro tbSuministro, boolean flagTomaLectura, String motivo) {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        String accion = flagTomaLectura ? "CORTÓ" : "ACTIVÓ";
        String idTipoAnexo = flagTomaLectura ? Parametro.IdAnexo_CORTAR_TOMA_LECTURA.getVal() : Parametro.IdAnexo_ACTIVAR_TOMA_LECTURA.getVal();
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("SE " + accion + " TOMA DE LECTURA POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado() + ". MOTIVO: " + motivo);
        comportamientoComercial.setFechaProceso(new Fecha().getDate());
        comportamientoComercial.setIdTipoAnexo(idTipoAnexo);
        comportamientoComercial.setNumAnexo("" + servicioUsuario.getDniUsuario());
        comportamientoComercial.setTbSuministro(tbSuministro);
        s.save(comportamientoComercial);
        s.flush();
    }
    
    @Override
    public TO_SuministroHeader buscarSuministroNumInscripcion(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        Session s = null;
        TO_SuministroHeader suministroHeader = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = this.administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcion);
            verificarSuministro(tbSuministro);
            suministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);

        } catch (ExceptionAdministrarSuministro ea) {
            throw ea;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return suministroHeader;
    }

    public void verificarSuministro(TbSuministro tbSuministro) throws ExceptionAdministrarSuministro {
        if (tbSuministro == null) {
            throw new ExceptionAdministrarSuministro("SUMINISTRO NO EXISTE");
        }
        if (!tbSuministro.getHabilitado()) {
            throw new ExceptionAdministrarSuministro("EL SUMINISTRO CON N&Uacute;MERO DE INSCRIPCI&Oacute;N: " + tbSuministro.getNumInscripcion() + " SE ENCUENTRA ANULADO");
        }
    }
    private void verificarConexionesSuministro(Session s, Long numSuministro)throws ExceptionAdministrarSuministro{
        TbConexionAgua tbConexionAgua = null;
        TbConexionDesague tbConexionDesague = null;
        tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion")
                .setLong("numInscripcion", numSuministro).uniqueResult();
        if(tbConexionAgua != null){
            String situacionConexionAgua = tbConexionAgua.getIdSituacionConaguaT();
            if(situacionConexionAgua.equals(Parametro.IdSituacionConexion_ACTIVA.getVal())){
                throw new ExceptionAdministrarSuministro("SUMINISTRO TIENE LA CONEXIÓN DE AGUA ACTIVA. NO PUEDE CORTAR FACTURACIÓN");
            }
            
        }
        tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion")
                .setLong("numInscripcion", numSuministro).uniqueResult();
        if(tbConexionDesague != null){
            String situacionConexionDesague = tbConexionDesague.getIdSituacionCodesaT();
            if(situacionConexionDesague.equals(Parametro.IdSituacionConexion_ACTIVA.getVal())){
                throw new ExceptionAdministrarSuministro("SUMINISTRO TIENE LA CONEXIÓN DE ALCANTARILLADO ACTIVA. NO PUEDE CORTAR FACTURACIÓN");
            }
        }
    }
    @Override
    public List<me_TableBeanBinding_Previo_Reaperturas> ObtenerPrevioReaperturasPendientes(int idProvincia, int idDistrito, int idCiclo, boolean flag_inserta_accion, String dniUsuario) throws ExceptionComercial, Exception {
        List<me_TableBeanBinding_Previo_Reaperturas> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            Query q1 = s.getNamedQuery("me_TableBeanBinding_Previo_Reaperturas.getPrevioReaperturas")
                    .setInteger(0, idProvincia)
                    .setInteger(1, idDistrito)
                    .setInteger(2, idCiclo)
                    .setBoolean(3, flag_inserta_accion)
                    .setString(4, dniUsuario);
            
            lista = q1.list();
            if (lista == null || lista.isEmpty()) {
                throw new ExceptionComercial("NO HAY REAPERTURAS PENDIENTES");
            }
        } catch (ExceptionComercial ec) {
            throw ec;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    @Override
    public List<ProgramaCorteDetalle> buscarProgramaCorteDetalleVigenteXSuministro(long numSuministro) throws Exception{
        Session s = null;
        List<ProgramaCorteDetalle> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarProgramaCortesDAOLocal.buscarProgramaCorteDetalleVigenteXSuministro(s, numSuministro);
        }finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaCortesDrastico(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector, String cadenaIdZonas, String cadenaIdCategorias, Boolean flagPorRangoDeuda, Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses, int cantidadCortes) throws Exception{
        Session s = null;
        List<TableBeanBinding_PrevioProgramaCortes> lista = null;
        List<TableBeanBinding_PrevioProgramaCortes> listaLimitada = null;
        try{
            s = Sesion.getSesionComercial();
            lista = administrarProgramaCortesDAOLocal.obtenerPrevioProgramaCortesDrastico(s, anio, mes, id_provincia, id_distrito, id_ciclo, id_sector, cadenaIdZonas, cadenaIdCategorias, flagPorRangoDeuda, rangoInferior, rangoSuperior, opcionNumMeses, numMeses,cantidadCortes);
            if (lista != null && !lista.isEmpty()){
                listaLimitada = new ArrayList<TableBeanBinding_PrevioProgramaCortes>(1);
                for(TableBeanBinding_PrevioProgramaCortes temp :lista){
                    Parametro param =Parametro.getCategoria(temp.getIdCategoria().toString());
                    temp.setDescCategoria(param.getDescripcion());
                    listaLimitada.add(temp);
                }
            }
        }finally{
            Sesion.cerrarSession(s);
        }
        return listaLimitada;
    }
    
    @Override
    public String generarProgramaCortesDrasticoByStoredProcedureNeo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT) throws Exception{
        Session s = null;
        String mensaje = "";
        try {
            s = Sesion.getSesionComercial();
            mensaje = administrarProgramaCortesDAOLocal.generarProgramaCortesDrasticoByStoredProcedureNeo(s, anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros, idTipoServiceT);
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }
    
    @Override
    public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaCortesDesague(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector, String cadenaIdZonas, String cadenaIdCategorias, Boolean flagPorRangoDeuda, Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses, int cantidadCortes) throws Exception{
        Session s = null;
        List<TableBeanBinding_PrevioProgramaCortes> lista = null;
        List<TableBeanBinding_PrevioProgramaCortes> listaLimitada = null;
        try{
            s = Sesion.getSesionComercial();
            lista = administrarProgramaCortesDAOLocal.obtenerPrevioProgramaCortesDesague(s, anio, mes, id_provincia, id_distrito, id_ciclo, id_sector, cadenaIdZonas, cadenaIdCategorias, flagPorRangoDeuda, rangoInferior, rangoSuperior, opcionNumMeses, numMeses,cantidadCortes);
            if (lista != null && !lista.isEmpty()){
                listaLimitada = new ArrayList<TableBeanBinding_PrevioProgramaCortes>(1);
                for(TableBeanBinding_PrevioProgramaCortes temp :lista){
                    Parametro param =Parametro.getCategoria(temp.getIdCategoria().toString());
                    temp.setDescCategoria(param.getDescripcion());
                    listaLimitada.add(temp);
                }
            }
        }finally{
            Sesion.cerrarSession(s);
        }
        return listaLimitada;
    }
    
    @Override
    public String generarProgramaCortesDesagueByStoredProcedureNeo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT) throws Exception{
        Session s = null;
        String mensaje = "";
        try {
            s = Sesion.getSesionComercial();
            mensaje = administrarProgramaCortesDAOLocal.generarProgramaCortesDesagueByStoredProcedureNeo(s, anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros, idTipoServiceT);
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }
    
    @Override
    public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaLevantamientoAgua(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector, String cadenaIdZonas, String cadenaIdCategorias, Integer opcionCasoLevantamiento, int cantidadLevantamientos) throws Exception{
        Session s = null;
        List<TableBeanBinding_PrevioProgramaCortes> lista = null;
        List<TableBeanBinding_PrevioProgramaCortes> listaLimitada = null;
        try{
            s = Sesion.getSesionComercial();
            lista = administrarProgramaCortesDAOLocal.obtenerPrevioProgramaLevantamientoAgua(s, anio, mes, id_provincia, id_distrito, id_ciclo, id_sector, cadenaIdZonas, cadenaIdCategorias, opcionCasoLevantamiento, cantidadLevantamientos);
            if (lista != null && !lista.isEmpty()){
                listaLimitada = new ArrayList<TableBeanBinding_PrevioProgramaCortes>(1);
                for(TableBeanBinding_PrevioProgramaCortes temp :lista){
                    Parametro param =Parametro.getCategoria(temp.getIdCategoria().toString());
                    temp.setDescCategoria(param.getDescripcion());
                    listaLimitada.add(temp);
                }
            }
        }finally{
            Sesion.cerrarSession(s);
        }
        return listaLimitada;
    }
    
    @Override
    public String generarProgramaLevantamientoAguaByStoredProcedureNeo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT, String idCasoAplicacionLevantamientoT) throws Exception{
        Session s = null;
        String mensaje = "";
        try {
            s = Sesion.getSesionComercial();
            mensaje = administrarProgramaCortesDAOLocal.generarProgramaLevantamientoAguaByStoredProcedureNeo(s, anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros, idTipoServiceT, idCasoAplicacionLevantamientoT);
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }
    //Actualizacion programa cortes manual
    @Override
    public String generarProgramaCortesAguaManualByStoredProcedureNeo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT, int codTipoAccion, String idTipoServiceCortar, String idCasoAplicacionCorteT, String otroCasoCierreSimple) throws Exception{
        Session s = null;
        String mensaje = "";
        try {
            s = Sesion.getSesionComercial();
            mensaje = administrarProgramaCortesDAOLocal.generarProgramaCortesAguaManualByStoredProcedureNeo(s, anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros, idTipoServiceT, codTipoAccion, idTipoServiceCortar, idCasoAplicacionCorteT, otroCasoCierreSimple);
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }
    //Programa manual de levantamiento
    @Override
    public String generarProgramaLevantamientoManualByStoredProcedureNeo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT, int codTipoAccion, String idTipoServiceCortar) throws Exception{
        Session s = null;
        String mensaje = "";
        try {
            s = Sesion.getSesionComercial();
            mensaje = administrarProgramaCortesDAOLocal.generarProgramaLevantamientoManualByStoredProcedureNeo(s, anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros, idTipoServiceT, codTipoAccion, idTipoServiceCortar);
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }
    
    @Override
    public SuministrosProgramaCortesRechazo obtenerAvanceProgramaCortesRechazados(List<Long> suministrosCorrectos) throws Exception {
        SuministrosProgramaCortesRechazo suministrosProgramaCortesRechazo = new SuministrosProgramaCortesRechazo();
        Session s = null;
        ArrayList<SuministroProgramaCortesError> suministrosRechazados = new ArrayList<SuministroProgramaCortesError>();
        try {
            s = Sesion.getSesionComercial();
            for (Long numSuministro : suministrosCorrectos) {
                try {
                    evaluarSuministroProgramaCortesArchivo(numSuministro, s);
                } catch (ExceptionSuministroProgramaCortesArchivo eapl) {
                    SuministroProgramaCortesError suministroProgramaCortesError = new SuministroProgramaCortesError(numSuministro, eapl.getErrorAvanceSuministroProgramaCortesArchivo().ordinal());
                    suministrosRechazados.add(suministroProgramaCortesError);
//                    System.out.println(numSuministro + " - " + eapl.getMessage());
                }
            }
            suministrosProgramaCortesRechazo.setSuministros(suministrosRechazados);
            if (!suministrosRechazados.isEmpty()) {
                ErrorAvanceSuministroProgramaCortesArchivo[] values = ExceptionSuministroProgramaCortesArchivo.ErrorAvanceSuministroProgramaCortesArchivo.values();
                ArrayList<String> mensajes = new ArrayList<String>();
                for (ErrorAvanceSuministroProgramaCortesArchivo error : values) {
                    mensajes.add(error.toString());
                }
                suministrosProgramaCortesRechazo.setMapaMensajes(mensajes);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return suministrosProgramaCortesRechazo;
    }
    
    private void evaluarSuministroProgramaCortesArchivo(Long numSuministro, Session s) throws ExceptionSuministroProgramaCortesArchivo,Exception {
        TbSuministro suministro = administrarSuministroDAOLocal.buscarSuministroL(s, numSuministro);
        boolean situacionActiva = Boolean.FALSE;
        if (suministro == null) {
            throw new ExceptionSuministroProgramaCortesArchivo(ErrorAvanceSuministroProgramaCortesArchivo.SUMINISTRO_NO_ENCONTRADO);
        }
        if (!suministro.getHabilitado()) {
            throw new ExceptionSuministroProgramaCortesArchivo(ErrorAvanceSuministroProgramaCortesArchivo.SUMINISTRO_ANULADO);
        }
        
        try{
            servicioUsuario.verificarUsuarioProvDist(suministro.getIdProvincia(), suministro.getIdDistrito());
        }catch (ExceptionUsuario eu){
            throw new ExceptionSuministroProgramaCortesArchivo(ErrorAvanceSuministroProgramaCortesArchivo.OPERADOR_NO_TIENE_ALCANCE_SUMINISTRO);
        }
        
        TbConexionAgua tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion")
                .setLong("numInscripcion", suministro.getNumInscripcion())
                .uniqueResult();
        if(tbConexionAgua == null){
            throw new ExceptionSuministroProgramaCortesArchivo(ErrorAvanceSuministroProgramaCortesArchivo.SUMINISTRO_NO_TIENE_CONEXION_AGUA);
        }
        Parametro param = Parametro.getSituacionConexion(tbConexionAgua.getIdSituacionConaguaT());
        ExceptionSuministroProgramaCortesArchivo exceptionPorSituacionConexion = null;
        if(param != null){
            switch (param) {
                case IdSituacionConexion_ACTIVA:
                    situacionActiva = Boolean.TRUE;
                    break;
                case IdSituacionConexion_CORTADA:
                    break;
                case IdSituacionConexion_CLAUSURADA:
                    exceptionPorSituacionConexion = new ExceptionSuministroProgramaCortesArchivo(ErrorAvanceSuministroProgramaCortesArchivo.SUMINISTRO_CONEXION_AGUA_CLAUSURADA);
                    break;
                case IdSituacionConexion_LEVANTADA:
                    exceptionPorSituacionConexion = new ExceptionSuministroProgramaCortesArchivo(ErrorAvanceSuministroProgramaCortesArchivo.SUMINISTRO_CONEXION_AGUA_LEVANTADA);
                    break;
                case IdSituacionConexion_SIN_CONEXION:
                    exceptionPorSituacionConexion = new ExceptionSuministroProgramaCortesArchivo(ErrorAvanceSuministroProgramaCortesArchivo.SUMINISTRO_CONEXION_AGUA_SIN_CONEXION);
                    break;
                default:
                    throw new ExceptionSuministroProgramaCortesArchivo(ErrorAvanceSuministroProgramaCortesArchivo.SUMINISTRO_CONEXION_AGUA_NN);
            }
        }else{
            exceptionPorSituacionConexion = new ExceptionSuministroProgramaCortesArchivo(ErrorAvanceSuministroProgramaCortesArchivo.SUMINISTRO_CONEXION_AGUA_NN);
        }
        
        if(exceptionPorSituacionConexion != null){
            throw exceptionPorSituacionConexion;
        }
        if(situacionActiva){
            Long numMesesAtrasado = Long.parseLong(s.createSQLQuery("select * from f_meses_deuda_suministro_para_corte(?);")
                .setLong(0, suministro.getNumInscripcion())
                .uniqueResult()
                .toString());
            if (numMesesAtrasado == 0) {
                throw new ExceptionSuministroProgramaCortesArchivo(ErrorAvanceSuministroProgramaCortesArchivo.SUMINISTRO_NO_TIENE_RECIBOS_DEUDORES);
            }
            if (numMesesAtrasado == 1) {
                Boolean suministroTieneConvenioActivo = Boolean.parseBoolean(s.createSQLQuery("select * from f_suministro_tiene_convenio_activo_ignorar_encargatura(?);")
                    .setLong(0, suministro.getNumInscripcion())
                    .uniqueResult()
                    .toString());
                if(!suministroTieneConvenioActivo){
                    throw new ExceptionSuministroProgramaCortesArchivo(ErrorAvanceSuministroProgramaCortesArchivo.SUMINISTRO_TIENE_UN_RECIBOS_DEUDORES);
                }
            }
        }
        List<TableBeanBinding_ImpedimentosPermanentesSuministro> lista = consultaCASDAOLocal.getListaImpedimentosPermanentesSuministro(s,suministro.getNumInscripcion());
        if(lista != null && !lista.isEmpty()){
            throw new ExceptionSuministroProgramaCortesArchivo(ErrorAvanceSuministroProgramaCortesArchivo.SUMINISTRO_TIENE_IMPEDIMENTO_PERMANENTE);
        }
        boolean existeCierreSimple = consultaCASDAOLocal.verificarExisteAccion(s,suministro.getNumInscripcion(), Parametro.IdTipoAccion_CierreSimpleActivos.getInt());
        if (existeCierreSimple) {
            throw new ExceptionSuministroProgramaCortesArchivo(ErrorAvanceSuministroProgramaCortesArchivo.SUMINISTRO_CUENTA_CORTE_SIMPLE);
        }
        boolean existeCierreDrastico = consultaCASDAOLocal.verificarExisteAccion(s,suministro.getNumInscripcion(), Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt());
        if (existeCierreDrastico) {
            throw new ExceptionSuministroProgramaCortesArchivo(ErrorAvanceSuministroProgramaCortesArchivo.SUMINISTRO_CUENTA_CORTE_DRASTICO);
        }
    }
    
    @Override
    public SuministrosAptosProgramaCortesArchivo cargarSuministrosAptosProgramaCortesArchivo(List<Long> suministrosCorrectos) {
        SuministrosAptosProgramaCortesArchivo suministrosAptosProgramaCortesArchivo = new SuministrosAptosProgramaCortesArchivo();
        ArrayList<TO_SuministroGrupo> listaSuministrosAptosProgramaCortes= new ArrayList<TO_SuministroGrupo>(1);
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            for(Long numInscripcion : suministrosCorrectos){
                TbSuministro suministro = administrarSuministroDAOLocal.buscarSuministroL(s, numInscripcion);
                if(suministro!=null){
                    TO_SuministroGrupo suministroGrupo = new TO_SuministroGrupo();
                    suministroGrupo.setNumInscripcion(numInscripcion);
                    suministroGrupo.setNombre(suministro.getNombreTitularSuministro());
                    listaSuministrosAptosProgramaCortes.add(suministroGrupo);
                }
            }
            
        }finally{
            Sesion.cerrarSession(s);
        }
        suministrosAptosProgramaCortesArchivo.setSuministrosAptosCorte(listaSuministrosAptosProgramaCortes);
        return suministrosAptosProgramaCortesArchivo;
    }
    
    @Override
    public SuministrosCargaTrabajoOperadorRechazo obtenerAvanceCargaTrabajoOperadorRechazados(List<Long> suministrosCorrectos) throws Exception {
        SuministrosCargaTrabajoOperadorRechazo suministrosCargaTrabajoOperadorRechazo = new SuministrosCargaTrabajoOperadorRechazo();
        Session s = null;
        ArrayList<SuministrosCargaTrabajoOperadorError> suministrosRechazados = new ArrayList<SuministrosCargaTrabajoOperadorError>();
        try {
            s = Sesion.getSesionComercial();
            for (Long numSuministro : suministrosCorrectos) {
                try {
                    evaluarSuministroCargaTrabajoOperadorArchivo(numSuministro, s);
                } catch (ExceptionSuministroCargaTrabajoOperador eapl) {
                    SuministrosCargaTrabajoOperadorError suministroCargaTrabajoOperadorError = new SuministrosCargaTrabajoOperadorError(numSuministro, eapl.getErrorAvanceSuministroCargaTrabajoOperador().ordinal());
                    suministrosRechazados.add(suministroCargaTrabajoOperadorError);
                }
            }
            suministrosCargaTrabajoOperadorRechazo.setSuministros(suministrosRechazados);
            if (!suministrosRechazados.isEmpty()) {
                ErrorAvanceSuministroCargaTrabajoOperador[] values = ExceptionSuministroCargaTrabajoOperador.ErrorAvanceSuministroCargaTrabajoOperador.values();
                ArrayList<String> mensajes = new ArrayList<String>();
                for (ErrorAvanceSuministroCargaTrabajoOperador error : values) {
                    mensajes.add(error.toString());
                }
                suministrosCargaTrabajoOperadorRechazo.setMapaMensajes(mensajes);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return suministrosCargaTrabajoOperadorRechazo;
    }
    
    private void evaluarSuministroCargaTrabajoOperadorArchivo(Long numSuministro, Session s) throws ExceptionSuministroCargaTrabajoOperador,Exception {
        TbSuministro suministro = administrarSuministroDAOLocal.buscarSuministroL(s, numSuministro);
        if (suministro == null) {
            throw new ExceptionSuministroCargaTrabajoOperador(ErrorAvanceSuministroCargaTrabajoOperador.SUMINISTRO_NO_ENCONTRADO);
        }
        if (!suministro.getHabilitado()) {
            throw new ExceptionSuministroCargaTrabajoOperador(ErrorAvanceSuministroCargaTrabajoOperador.SUMINISTRO_ANULADO);
        }
        
        try{
            servicioUsuario.verificarUsuarioProvDist(suministro.getIdProvincia(), suministro.getIdDistrito());
        }catch (ExceptionUsuario eu){
            throw new ExceptionSuministroCargaTrabajoOperador(ErrorAvanceSuministroCargaTrabajoOperador.OPERADOR_NO_TIENE_ALCANCE_SUMINISTRO);
        }
    }
    
    @Override
    public SuministrosAptosCargaTrabajoOperadorArchivo cargarSuministrosAptosCargaTrabajoOperadorArchivo(List<Long> suministrosCorrectos) {
        SuministrosAptosCargaTrabajoOperadorArchivo suministrosAptosCargaTrabajoOperadorArchivo = new SuministrosAptosCargaTrabajoOperadorArchivo();
        ArrayList<TO_SuministroGrupo> listaSuministrosAptosCargaTrabajoOperador= new ArrayList<TO_SuministroGrupo>(1);
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            for(Long numInscripcion : suministrosCorrectos){
                TbSuministro suministro = administrarSuministroDAOLocal.buscarSuministroL(s, numInscripcion);
                if(suministro!=null){
                    TO_SuministroGrupo suministroGrupo = new TO_SuministroGrupo();
                    suministroGrupo.setNumInscripcion(numInscripcion);
                    suministroGrupo.setNombre(suministro.getNombreTitularSuministro());
                    listaSuministrosAptosCargaTrabajoOperador.add(suministroGrupo);
                }
            }
            
        }finally{
            Sesion.cerrarSession(s);
        }
        suministrosAptosCargaTrabajoOperadorArchivo.setSuministrosAptosCargaTrabajoOperador(listaSuministrosAptosCargaTrabajoOperador);
        return suministrosAptosCargaTrabajoOperadorArchivo;
    }
    
    @Override
    public String generarCargaTrabajoOperadorManual(int anio, int mes, String idTipoMotivoCargaTrabajo, String dniTrabajador, String nombreTrabajador, String idUsuarioGeneracion, String cadenaSuministros) throws Exception{
        Session s = null;
        String mensaje = "";
        try {
            s = Sesion.getSesionComercial();
            mensaje = administrarProgramaCortesDAOLocal.generarCargaTrabajoOperadorManual(s, anio, mes, idTipoMotivoCargaTrabajo, dniTrabajador, nombreTrabajador, idUsuarioGeneracion, cadenaSuministros);
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }
    
    @Override
    public TbCargaTrabajo buscarTbCargaTrabajo(Long numCargaTrabajo) throws Exception {
        TbCargaTrabajo tbCargaTrabajo;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbCargaTrabajo = (TbCargaTrabajo)s.getNamedQuery("TbCargaTrabajo.findByNumCargaTrabajo")
                    .setLong("numCargaTrabajo", numCargaTrabajo)
                    .uniqueResult();
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbCargaTrabajo;
    }
//********************************************************************************************
    public AdministrarProgramaCortesDAOLocal getAdministrarProgramaCortesDAOLocal() {
        return administrarProgramaCortesDAOLocal;
    }

    public void setAdministrarProgramaCortesDAOLocal(AdministrarProgramaCortesDAOLocal administrarProgramaCortesDAOLocal) {
        this.administrarProgramaCortesDAOLocal = administrarProgramaCortesDAOLocal;
    }

    public AdministrarSuministroDAOLocal getAdministrarSuministroDAOLocal() {
        return administrarSuministroDAOLocal;
    }

    public void setAdministrarSuministroDAOLocal(AdministrarSuministroDAOLocal administrarSuministroDAOLocal) {
        this.administrarSuministroDAOLocal = administrarSuministroDAOLocal;
    }
    private static Logger verlog = LoggerFactory.getLogger(AdministrarProgramaCortesDAO.class);
    @Autowired
    private TbCategoriaTasasConvenioFacadeLocal tbCategoriaTasasConvenioFacadeLocal;
    private AdministrarProgramaCortesDAOLocal administrarProgramaCortesDAOLocal;
    private AdministrarSuministroDAOLocal administrarSuministroDAOLocal;
    @Autowired
    private ConsultaCASDAOLocal consultaCASDAOLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
}
