/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.dao;

import comercial.dao.entity.TbAccionFacadeLocal;
import comercial.dao.entity.TbResultadoFacadeLocal;
import comercial.dao.entity.TbTipoObservacionFacadeLocal;
import comercial.entity.TbAccion;
import comercial.entity.TbResultados;
import comercial.entity.TbTipoObservacion;
import helper.PropiedadesSistema;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;
import pojo.TablaTemporal;
import pojo.TbResultadoErrores;
import pojo.TbResultadoS;

/**
 *
 * @author jacosta
 */
@Repository
public class ResultadosCASDAO   implements ResultadosCASDAOLocal{
        
    @Override
    public void registrarResultadoAccionesMasivo(Session s, List<TbResultadoS> resultados, String id_usuario ) throws Exception{
        TbAccion accion;
        Boolean isEjecutada;
        TbTipoObservacion tipoObservacion;
        List<TbResultadoErrores> errores= new ArrayList<TbResultadoErrores>();
        boolean guardar = true;
        TbResultadoErrores error = null;
        TbResultados tbResultado = null;
        Transaction tx = null;
        for( TbResultadoS obj : resultados ){
            accion = null;
            isEjecutada = null;
            tipoObservacion = null;
            tbResultado = null;            

            accion = tbAccionFacadeLocal.find(s, obj.getIdAccion());
            isEjecutada = obj.getFlagEjecutada();
            tipoObservacion = tbTipoObservacionFacadeLocal.find(s, obj.getIdTipoObservacion());

            if( accion == null ){
                throw new Exception( "No se encontró el código de acción asociado al resultado" + obj.getIdAccion() );
            }

            if( isEjecutada == null){
                throw new Exception( "No se encontró el código de Tipo de Ejecucion asociado al resultado" + obj.getIdAccion() );
            }

            if( tipoObservacion == null ){
                throw new Exception( "No se encontró el código de Tipo de Observacion asociado al resultado" + obj.getIdAccion() );
            }
        }
        
        try {
            
            tx = s.beginTransaction();
            TablaTemporal tablaTemporal = s.createNamedQuery("TablaTemporal.CreaTablaTemp",
                    TablaTemporal.class)
                    .setParameter(0, SecurityContextHolder.getContext().getAuthentication()!=null?((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername():"TestPrueba").setParameter(1, PropiedadesSistema.getIp()).setParameter(2, PropiedadesSistema.getHost()).uniqueResult();
            Integer codigo = null;
            TbAccion accionBus = null;
            for (TbResultadoS obj : resultados) {
                
                //Actualizar Accion
//                if (accionBus != null) {
//                    //accionBus.setFecha(obj.getFechaEjecucion());
//                    tbAccionFacadeLocal.edit(accionBus);
//                }
               //Verificar si el resultado tiene datos de ejecucion                        
               if(obj.getFechaEjecucion()!= null && obj.getFlagEjecutada() != null)
                {
                        /*error = new TbResultadoErrores(obj.getIdAccion().intValue(),
                            accionBus.getTbClienteAccion().getTbClienteAccionPK().getNumInscripcion(),
                            accionBus.getFechaRegistro(),
                            accionBus.getTbTipoClasificacionAccionArea().getTbTipoClasificacionAccionAreaPK().getIdClasificacionAccionT(),
                            ""+accionBus.getTbTipoClasificacionAccionArea().getTbTipoClasificacionAccionAreaPK().getCodTipoAccion(),
                            "La accion no tiene datos de ejecucion", id_usuario);*/
                }else{
                    if(obj.getIdAccion() != null && obj.getIdAccion()!= 0){                        
                        //Id Accion no vacia
                        accionBus = tbAccionFacadeLocal.find(s, obj.getIdAccion());
                        //El codigo de la accion no es nula 
                        //Verificar si la accion se encuentra en la base de datos, si es valida
                        if (accionBus != null) {
                            //Accion generada en la empresa
                            //Verificar si no existe resultado para la accion
                            if(tbResultadoFacadeLocal.findAllByAccion(s,accionBus.getIdAccion()).size()>0){
                            /*   error = new TbResultadoErrores(obj.getIdAccion().intValue(),
                                    accionBus.getTbClienteAccion().getTbClienteAccionPK().getNumInscripcion(),
                                    accionBus.getFechaRegistro(),
                                    accionBus.getTbTipoClasificacionAccionArea().getTbTipoClasificacionAccionAreaPK().getIdClasificacionAccionT(),
                                    ""+accionBus.getTbTipoClasificacionAccionArea().getTbTipoClasificacionAccionAreaPK().getCodTipoAccion(),
                                    "Accion ya tienen resultado registrado", id_usuario);*/
                            }else{
                                //La accion no tiene resultado
				//Verificamos si existen impedimentos
                                if( obj.getIdTipoObservacion()!= null && obj.getIdTipoObservacion().equals("")){
                                    //Hay impedimentos
                                    //Verificar si el codigo de la observacion es invalida
                                    if( tbTipoObservacionFacadeLocal.find(s, obj.getIdTipoObservacion())!= null ){
                                        //Codigo de observacion valida
                                        //Registrar Resultado
                                        registrarResultado(s, obj);
                                        //Insertar en tabla tb_cliente_impedimentos
                                        
                                        
                                    }
                                    
                                }else{
                                    //No existen impedimentos
                                   registrarResultado(s, obj);
                                }                                
                            }                            
                        }else{
                            //Codigo de la Accion invalida
                          /*   error = new TbResultadoErrores(obj.getIdAccion().intValue(),
                                        accionBus.getTbClienteAccion().getTbClienteAccionPK().getNumInscripcion(),
                                        accionBus.getFechaRegistro(),
                                        accionBus.getTbTipoClasificacionAccionArea().getTbTipoClasificacionAccionAreaPK().getIdClasificacionAccionT(),
                                        ""+accionBus.getTbTipoClasificacionAccionArea().getTbTipoClasificacionAccionAreaPK().getCodTipoAccion(),
                                        "Codigo de la Accion invalida", id_usuario);
*/
                        }
                    }else{
                            //Accion generada por la service
                    }
               }
                s.persist(obj);
            }
            s.flush();
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            
        }finally{
            
        }
    }
    
    void registrarResultado(Session s, TbResultadoS obj){
        TbResultados tbResultado = new TbResultados();
        tbResultado.setDniOpe1(obj.getDniOpe1());
        tbResultado.setDniOpe2(obj.getDniOpe2());
        tbResultado.setDniSupervisor(obj.getDniSupervisor());
        tbResultado.setFechaRegistro(Calendar.getInstance().getTime());
        tbResultado.setFechaEjecucion(obj.getFechaEjecucion());
        tbResultado.setIdAccion(obj.getIdAccion());
        tbResultado.setIdUsuario(obj.getIdUsuario());
        try {
            tbResultadoFacadeLocal.create(s, tbResultado);
        } catch (Exception e) {
            
        }
        
        
    }

    @Override
    public void registrarResultadoAccionesIndividual(Session s,TbResultados resultado, String usuario) throws Exception {
        tbResultadoFacadeLocal.create(s,resultado);
    }    
    //**************************************************************************
    
    TbAccionFacadeLocal tbAccionFacadeLocal;
    TbTipoObservacionFacadeLocal tbTipoObservacionFacadeLocal;
    TbResultadoFacadeLocal tbResultadoFacadeLocal;
}
