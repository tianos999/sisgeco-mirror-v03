package cas.dao;

import comercial.dao.entity.TbAccionFacadeLocal;
import comercial.entity.TbAccion;
import comercial.entity.TbAccionCliente;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbTipoClasificacionAccionArea;
import comercial.helper.Parametro;
import helper.Fecha;
import helper.PropiedadesSistema;
import java.util.Calendar;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionException;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;
import pojo.entity.TablaTemporal;
import seguridad.servicios.ServicioUsuario;
import sisgeco.seguridad.entity.TbSistema;

@Repository
public class RegistrarAccionesDAO implements RegistrarAccionesDAOLocal {

  private final TbAccionFacadeLocal tbAccionFacadeLocal;
  private final SessionFactory sesionFactorySeguridad;
  private final ServicioUsuario servicioUsuario;

  @Autowired
  public RegistrarAccionesDAO(TbAccionFacadeLocal tbAccionFacadeLocal,
      SessionFactory sesionFactorySeguridad,
      ServicioUsuario servicioUsuario) {
    this.tbAccionFacadeLocal = tbAccionFacadeLocal;
    this.sesionFactorySeguridad = sesionFactorySeguridad;
    this.servicioUsuario = servicioUsuario;
  }

  @Override
  public Boolean updateAccion(Session s, TbAccion tbAccion) throws Exception {
    this.tbAccionFacadeLocal.edit(s, tbAccion);
    return true;
  }

  @Override
  public TbAccion findAccion(Session s, Object id) {
    return this.tbAccionFacadeLocal.find(s, id);
  }

  @Override
  public Boolean registraAccionIndividual(Session s, TbAccion tbAccion,
      TbAccionCliente tbAccionCliente, TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea)
      throws Exception {
    Boolean bandera = null;
    Transaction transaccion = null;
    Boolean accionConCargo = null;
    try {

      transaccion = s.beginTransaction();
      transaccion.begin();

      tbAccion.setTbTipoClasificacionAccionArea(tbTipoClasificacionAccionArea);
      tbAccion.setFlagAnulada(Boolean.FALSE);
      tbAccion.setCantidad(1);
      accionConCargo = tbAccion.getFlagConCargo();
      
      String username = SecurityContextHolder.getContext().getAuthentication() != null
              ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication()
              .getPrincipal()).getUsername() : "TestPrueba";
      
      TablaTemporal tablaTemporal = s.createNamedQuery("TablaTemporal.CreaTablaTemp",
              TablaTemporal.class)
          .setParameter("username", username)
          .setParameter("ip", PropiedadesSistema.getIp())
          .setParameter("host", PropiedadesSistema.getHost())
          .uniqueResult();
      s.persist(tbAccion);
      s.flush();
      tbAccionCliente.setIdAccion(tbAccion.getIdAccion());
      tbAccionCliente.setTbAccion(tbAccion);
      s.persist(tbAccionCliente);
      s.flush();
      if (tbAccionCliente.getTbSuministro() != null) {
        registrarComportamientoComercialRegistrarOcurrencia(s, tbAccionCliente, accionConCargo);
      }
      transaccion.commit();
      bandera = true;

    } catch (Exception e) {
      if (transaccion != null) {
        transaccion.rollback();
      }
      throw e;
    }

    return bandera;
  }

  @Override
  public Boolean registrarAccionMasivaOrGrupal(Session s, TbAccion tbAccion,
      List<TbAccionCliente> listaAccionClientes,
      TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea) throws Exception {
    Boolean bandera = null;
    Transaction transaccion = null;
    try {
      transaccion = s.beginTransaction();
      transaccion.begin();
      
      String username = SecurityContextHolder.getContext().getAuthentication() != null
              ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication()
              .getPrincipal()).getUsername() : "TestPrueba";
      
      TablaTemporal tablaTemporal = (TablaTemporal) s.createNamedQuery(
		  "TablaTemporal.CreaTablaTemp")
		  .setParameter("username", username)
		  .setParameter("ip", PropiedadesSistema.getIp())
		  .setParameter("host", PropiedadesSistema.getHost())
		  .uniqueResult();
      
      if (tbTipoClasificacionAccionArea.getTbTipoClasificacionAccionAreaPK()
          .getIdClasificacionAccionT().compareTo("GR") == 0) {
        //Date dfecha  = Calendar.getInstance().getTime();
        Fecha fecha = new Fecha();
        String idObjetoTipo = fecha.getAnio() + "" + fecha.getMes();
        String codGrupo;
        TbObjetoTipo tbObjetoTipo = getObjetoTipo(s, "9003", idObjetoTipo);
        if (tbObjetoTipo == null) {
          tbObjetoTipo = new TbObjetoTipo(idObjetoTipo, "9003");
          codGrupo = idObjetoTipo;
          s.persist(tbObjetoTipo);
          s.flush();
        } else {
          codGrupo = tbObjetoTipo.getTbObjetoTipoPK().getIdObjetoTipo();
        }
        for (TbAccionCliente tbAccionCliente : listaAccionClientes) {
          TbAccion miAccion = new TbAccion();
          miAccion.setFechaRegistro(tbAccion.getFechaRegistro());
          miAccion.setCantidad(1);
          miAccion.setObservacion(tbAccion.getObservacion());
          miAccion.setIdUsuario(tbAccion.getIdUsuario());
          miAccion.setIdGrupoAccionT(codGrupo);
          miAccion.setIdProvincia(tbAccion.getIdProvincia());
          miAccion.setIdDistrito(tbAccion.getIdDistrito());
          miAccion.setFlagPorOcurrencia(Boolean.FALSE);
          s.persist(miAccion);
          s.flush();
          tbAccionCliente.setTbAccion(miAccion);
          s.persist(tbAccionCliente);
        }
        s.flush();
      } else if (tbTipoClasificacionAccionArea.getTbTipoClasificacionAccionAreaPK()
          .getIdClasificacionAccionT().compareTo("M") == 0) {
        tbAccion.setCantidad(listaAccionClientes.size());
        tbAccion.setTbTipoClasificacionAccionArea(tbTipoClasificacionAccionArea);
        tbAccion.setFlagAnulada(Boolean.FALSE);
        s.persist(tbAccion);
        s.flush();
        for (TbAccionCliente tbClienteAccion : listaAccionClientes) {
          boolean existe;
          //     existe = this.consultaCASDAOLocal.verificarExisteAccion(tbClienteAccion.getTbClienteAccionPK().getNumInscripcion(), tbTipoClasificacionAccionArea.getTbTipoClasificacionAccionAreaPK().getCodTipoAccion());
          //   if(!existe){
          //  tbClienteAccion.getTbClienteAccionPK().setIdAccion(tbAccion.getIdAccion());
          // tbClienteAccion.setTbAccion(tbAccion);
          //   sesion.persist(tbClienteAccion);
          // }
        }
        s.flush();
      }
      transaccion.commit();
      bandera = true;

    } catch (Exception e) {
      if (transaccion != null) {
        transaccion.rollback();
      }
      throw e;
    }

    return bandera;
  }

  @Override
  public List<TbSistema> getListaSistemas() throws Exception {
    List<TbSistema> lista = null;
    Session miSesion = null;
    try {
      miSesion = sesionFactorySeguridad.openSession();
      lista = miSesion.createQuery(
              "from TbSistema where numSistemaPadre=1 and numSistema in(4,5,7,8,9) order by numSistema")
          .list();
    } catch (Exception e) {
      throw e;
    } finally {
      try {
        miSesion.close();
      } catch (SessionException se) {
        throw se;
      }
    }
    return lista;
  }

  public TbObjetoTipo getObjetoTipo(Session s, String idTabla, String idObjeto) {
    TbObjetoTipo tbObjetoTipo = null;
    try {
      tbObjetoTipo = (TbObjetoTipo) s.createQuery(
			  "from TbObjetoTipo where tbObjetoTipoPK.idTablaTipo = :idTabla and tbObjetoTipoPK.idObjetoTipo = :idObjeto")
			  .setParameter("idTabla", idTabla)
			  .setParameter("idObjeto", idObjeto)
			  .uniqueResult();
    } catch (Exception e) {

    }
    return tbObjetoTipo;
  }

  private void registrarComportamientoComercialRegistrarOcurrencia(Session s,
      TbAccionCliente tbAccionCliente, Boolean accionConCargo) {
    // REGISTRANDO COMPORTAMIENTO COMERCIAL
    TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
    String sinCargo = " (SIN CARGO)";
    if (accionConCargo != null && accionConCargo) {
      sinCargo = "";
    }
    comportamientoComercial.setDescripcion(
        "SE REGISTRÓ OCURRENCIA DEL LA ACCIÓN No " + tbAccionCliente.getTbAccion()
            .getTbTipoClasificacionAccionArea().getTbTipoAccion().getCodTipoAccion() + " - "
            + tbAccionCliente.getTbAccion().getTbTipoClasificacionAccionArea().getTbTipoAccion()
            .getDescripcionAccion() + sinCargo + " POR USUARIO " + servicioUsuario.getDniUsuario()
            + " - " + servicioUsuario.getUsuarioLogueado());
    comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
    comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_REGISTRAR_OCURRENCIA.getVal());
    comportamientoComercial.setNumAnexo(tbAccionCliente.getIdAccion().toString());
    comportamientoComercial.setTbSuministro(tbAccionCliente.getTbSuministro());
    s.persist(comportamientoComercial);
  }

  @Override
  public void anularTbAccion(Session s, TbAccion tbAccion, String motivo, String usuarioAnulacion)
      throws Exception {
    tbAccion.setFlagAnulada(true);
    tbAccion.setMotivoAnulacion(motivo);
    tbAccion.setIdUsuarioAnulacion(usuarioAnulacion);
    s.merge(tbAccion);
  }

  @Override
  public TbAccion buscarAccionDeSolicitud(Session s, Long numSolicitud) {
    String hql = "from TbAccionCliente ac where ac.numSolicitud = :numSolicitud";
    TbAccionCliente ac = s.createQuery(hql, TbAccionCliente.class)
        .setParameter("numSolicitud", numSolicitud)
        .uniqueResult();
    return (ac != null) ? ac.getTbAccion() : null;
  }
}
