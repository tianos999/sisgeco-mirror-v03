
package cas.dao;

import comercial.dao.entity.TbAccionFacadeLocal;
import comercial.entity.TbAccion;
import comercial.entity.TbAccionCliente;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbReclamo;
import comercial.entity.TbTipoClasificacionAccionArea;
import comercial.helper.Parametro;
import helper.Fecha;
import helper.PropiedadesSistema;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionException;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import pojo.TablaTemporal;
import seguridad.servicios.ServicioUsuario;
import sisgeco.seguridad.entity.TbSistema;


/**
 *
 * @author JACOSTA
 */
public class RegistrarAccionesDAO  implements RegistrarAccionesDAOLocal{
    
    private TbAccionFacadeLocal tbAccionFacadeLocal;
    private ConsultaCASDAOLocal consultaCASDAOLocal;
    private SessionFactory sesionFactorySeguridad;
    @Autowired
    private ServicioUsuario servicioUsuario;
    
    public TbAccionFacadeLocal getTbAccionFacadeLocal() {
        return tbAccionFacadeLocal;
    }

    public void setTbAccionFacadeLocal(TbAccionFacadeLocal tbAccionFacadeLocal) {
        this.tbAccionFacadeLocal = tbAccionFacadeLocal;
    }

    public ConsultaCASDAOLocal getConsultaCASDAOLocal() {
        return consultaCASDAOLocal;
    }

    public void setConsultaCASDAOLocal(ConsultaCASDAOLocal consultaCASDAOLocal) {
        this.consultaCASDAOLocal = consultaCASDAOLocal;
    }

    public SessionFactory getSesionFactorySeguridad() {
        return sesionFactorySeguridad;
    }

    public void setSesionFactorySeguridad(SessionFactory sesionFactorySeguridad) {
        this.sesionFactorySeguridad = sesionFactorySeguridad;
    }    
    
    @Override
    public Boolean updateAccion(Session s, TbAccion tbAccion) throws Exception{
        this.tbAccionFacadeLocal.edit(s, tbAccion);
        return true;
    }
    @Override
    public TbAccion findAccion(Session s,Object id) throws Exception{
        return this.tbAccionFacadeLocal.find(s,id);
    }
    
    @Override
    public Boolean registraAccionIndividual( Session s,TbAccion tbAccion, TbAccionCliente tbAccionCliente, TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea) throws Exception{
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
            
            TablaTemporal tablaTemporal=(TablaTemporal)s.getNamedQuery("TablaTemporal.CreaTablaTemp")
                    .setString(0, SecurityContextHolder.getContext().getAuthentication()!=null?((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername():"TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
            
            s.persist(tbAccion);
            s.flush();
            tbAccionCliente.setIdAccion(tbAccion.getIdAccion());
            tbAccionCliente.setTbAccion(tbAccion);
            s.persist(tbAccionCliente);
            s.flush();            
            if(tbAccionCliente.getTbSuministro()!=null) registrarComportamientoComercialRegistrarOcurrencia(s, tbAccionCliente, accionConCargo);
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
    public Boolean registrarAccionMasivaOrGrupal(Session s,TbAccion tbAccion, List<TbAccionCliente> listaAccionClientes, TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea) throws Exception{
        Boolean bandera = null;
        Transaction transaccion = null;
        try {            
            transaccion = s.beginTransaction();
            transaccion.begin();
            TablaTemporal tablaTemporal=(TablaTemporal)s.getNamedQuery("TablaTemporal.CreaTablaTemp")
                    .setString(0, SecurityContextHolder.getContext().getAuthentication()!=null?((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername():"TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
            if(tbTipoClasificacionAccionArea.getTbTipoClasificacionAccionAreaPK().getIdClasificacionAccionT().compareTo("GR")==0){
                //Date dfecha  = Calendar.getInstance().getTime();
                Fecha fecha = new Fecha();
                String idObjetoTipo = fecha.getAnio()+""+fecha.getMes();
                String codGrupo;
                TbObjetoTipo tbObjetoTipo = getObjetoTipo(s,"9003",idObjetoTipo);                
                if(tbObjetoTipo==null){
                    tbObjetoTipo = new TbObjetoTipo(idObjetoTipo, "9003");
                    codGrupo = idObjetoTipo;
                    s.persist(tbObjetoTipo);
                    s.flush();
                }else{
                    codGrupo = tbObjetoTipo.getTbObjetoTipoPK().getIdObjetoTipo();
                }
                for(TbAccionCliente tbAccionCliente : listaAccionClientes){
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
            }else if(tbTipoClasificacionAccionArea.getTbTipoClasificacionAccionAreaPK().getIdClasificacionAccionT().compareTo("M")==0){
                tbAccion.setCantidad(listaAccionClientes.size());
                tbAccion.setTbTipoClasificacionAccionArea(tbTipoClasificacionAccionArea);            
                tbAccion.setFlagAnulada(Boolean.FALSE);
                s.persist(tbAccion);
                s.flush();
                for(TbAccionCliente tbClienteAccion : listaAccionClientes){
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
    public List<TbSistema> getListaSistemas() throws Exception{
        List<TbSistema> lista = null;
        Session miSesion = null;
        try{
            miSesion = sesionFactorySeguridad.openSession();
            lista = miSesion.createQuery("from TbSistema where numSistemaPadre=1 and numSistema in(4,5,7,8,9) order by numSistema").list();           
        }catch( Exception e ){
                throw e;        
        }finally{
            try {
                miSesion.close();
            } catch (SessionException se) {
                throw se;
            }
        }
        return lista;
    }
    public TbObjetoTipo getObjetoTipo(Session s,String idTabla,String idObjeto) {
        TbObjetoTipo tbObjetoTipo = null;
        try{            
            tbObjetoTipo = (TbObjetoTipo)s.createQuery("from TbObjetoTipo where tbObjetoTipoPK.idTablaTipo=? and tbObjetoTipoPK.idObjetoTipo=?").setString(0, idTabla).setString(1, idObjeto).uniqueResult();           
        }catch( Exception e ){
            
        }
        return tbObjetoTipo;
    }
    private void registrarComportamientoComercialRegistrarOcurrencia(Session s, TbAccionCliente tbAccionCliente, Boolean accionConCargo) {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        String sinCargo=" (SIN CARGO)";
        if(accionConCargo != null && accionConCargo){
            sinCargo="";
        }
        comportamientoComercial.setDescripcion("SE REGISTRÓ OCURRENCIA DEL LA ACCIÓN N° " + tbAccionCliente.getTbAccion().getTbTipoClasificacionAccionArea().getTbTipoAccion().getCodTipoAccion()+" - "+tbAccionCliente.getTbAccion().getTbTipoClasificacionAccionArea().getTbTipoAccion().getDescripcionAccion()+sinCargo+ " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
        comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_REGISTRAR_OCURRENCIA.getVal());
        comportamientoComercial.setNumAnexo(tbAccionCliente.getIdAccion().toString());
        comportamientoComercial.setTbSuministro(tbAccionCliente.getTbSuministro());
        s.save(comportamientoComercial);
    }
    
    @Override
    public void anularTbAccion(Session s, TbAccion tbAccion, String motivo, String usuarioAnulacion)throws Exception {
        tbAccion.setFlagAnulada(true);
        tbAccion.setMotivoAnulacion(motivo);
        tbAccion.setIdUsuarioAnulacion(usuarioAnulacion);
        s.update(tbAccion);
    }
    
    @Override
    public TbAccion buscarAccionDeSolicitud(Session s, Long numSolicitud) throws Exception{
        TbAccionCliente ac = (TbAccionCliente)s.createCriteria(TbAccionCliente.class).add(Restrictions.eq("numSolicitud", numSolicitud))
                .uniqueResult();
        return (ac!=null)?ac.getTbAccion():null;
    }
}
