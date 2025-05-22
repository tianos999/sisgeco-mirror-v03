/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.dao;

import comercial.dao.entity.TbDistritoFacadeLocal;
import comercial.dao.entity.TbManzanaFacadeLocal;
import comercial.dao.entity.TbProvinciaFacadeLocal;
import comercial.dao.entity.TbViaFacadeLocal;
import comercial.dao.entity.TbZonaFacadeLocal;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbManzana;
import comercial.entity.TbPredio;
import comercial.entity.TbPredioDireccion;
import comercial.entity.TbPredioTitular;
import comercial.entity.TbProyectoConexiones;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.helper.Parametro;
import helper.Fecha;
import helper.Funciones;
import helper.Utiles_Convert_Entidad_TO;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.hibernate.FetchMode;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.ca_TableBeanBinding_ManzanasBySectorComercial;
import pojo.ca_TableBeanBinding_ViasByProvinciaDistrito;
import pojo.ca_TableBeanBinding_ZonasByProvinciaDistrito;
import servicio.ServicioListas;
import to.TO_BeneficiarioProyectoConexiones;
import to.TO_Cliente_Nombre_Direccion;
import to.TO_Direccion;
import to.TO_ProyectoConexiones;

/**
 *
 * @author Propietario
 */
public class ConsultaTipoCatastroDAO implements ConsultaTipoCatastroDAOLocal {

    @Override
    public List<TbManzana> buscarManzanas(Session s) {
        List<TbManzana> lista = new ArrayList<TbManzana>();
        lista = tbManzanaFacadeLocal.findAll(s);
        return lista;
    }

    @Override
    public List<TbManzana> buscarManzanasbyProviDistriSector(Session s, int provincia, int distrito, int sector) throws Exception {
        List<TbManzana> lista = new ArrayList<TbManzana>();
        lista = tbManzanaFacadeLocal.findManzanabyProviDistSector(s, provincia, distrito, sector);
        return lista;
    }

    @Override
    public TbZona buscarZona(Session s, int numZona) throws Exception {
        return tbZonaFacadeLocal.find(s, numZona);
    }

    @Override
    public TbVia buscarVia(Session s, int numVia) throws Exception {
        return tbViaFacadeLocal.find(s, numVia);
    }

    @Override
    public List<ca_TableBeanBinding_ManzanasBySectorComercial> buscarManzanasBySectorComercial(Session s, int idProvincia, int idDistrito, int idSectorComercial) throws Exception {
        List<ca_TableBeanBinding_ManzanasBySectorComercial> lista = new ArrayList<ca_TableBeanBinding_ManzanasBySectorComercial>();
        try {
            String sql;
            sql = "select * from sp_cat_getManzanasBySectorComercial(?,?,?)";
            Query q = s.createSQLQuery(sql).setInteger(0, idProvincia).setInteger(1, idDistrito).setInteger(2, idSectorComercial).setResultTransformer(Transformers.aliasToBean(ca_TableBeanBinding_ManzanasBySectorComercial.class));
            if (q.list() != null) {
                lista = q.list();
                Collections.sort(lista);
            }
        } catch (Exception e) {
            throw e;
        }
        return lista;
    }

    @Override
    public List<ca_TableBeanBinding_ZonasByProvinciaDistrito> buscarZonasByProvinciaDistrito(Session s, int idProvincia, int idDistrito) throws Exception {
        List<ca_TableBeanBinding_ZonasByProvinciaDistrito> lista = new ArrayList<ca_TableBeanBinding_ZonasByProvinciaDistrito>();
        try {
            String sql;
            sql = "select * from sp_cat_getZonasByProvinciaDistrito(?,?)";
            Query q = s.createSQLQuery(sql).setInteger(0, idProvincia).setInteger(1, idDistrito).setResultTransformer(Transformers.aliasToBean(ca_TableBeanBinding_ZonasByProvinciaDistrito.class));
            if (q.list() != null) {
                lista = q.list();
//                Collections.sort(lista);
            }

        } catch (Exception e) {
            throw e;
        }
        return lista;

    }

    @Override
    public List<ca_TableBeanBinding_ViasByProvinciaDistrito> buscarViasByProvinciaDistrito(Session s, int idProvincia, int idDistrito) throws Exception {
        List<ca_TableBeanBinding_ViasByProvinciaDistrito> lista = new ArrayList<ca_TableBeanBinding_ViasByProvinciaDistrito>();
        try {
            String sql;
            sql = "select * from sp_cat_getViasByProvinciaDistrito(?,?)";
            Query q = s.createSQLQuery(sql).setInteger(0, idProvincia).setInteger(1, idDistrito).setResultTransformer(Transformers.aliasToBean(ca_TableBeanBinding_ViasByProvinciaDistrito.class));
            if (q.list() != null) {
                lista = q.list();
                Collections.sort(lista);
            }
        } catch (Exception e) {
            throw e;
        }
        return lista;
    }
    
    @Override
    public List<TO_ProyectoConexiones> obtenerProyectoConexionesByProvinciaDistrito(Session s, int idProvincia, int idDistrito) throws Exception {
        List<TO_ProyectoConexiones> lista = new ArrayList<TO_ProyectoConexiones>();
        try {
            List<TbProyectoConexiones> listaProyectos ;
            listaProyectos = s.createCriteria(TbProyectoConexiones.class)
                    .add(Restrictions.eq("idProvincia", idProvincia))
                    .add(Restrictions.eq("idDistrito", idDistrito))
                    .addOrder(Order.asc("idCorrProyectoConexiones")).list();
            for(TbProyectoConexiones pc:listaProyectos){
                TO_ProyectoConexiones topc = new TO_ProyectoConexiones();
                topc.setIdCorrProyectoConexiones(pc.getIdCorrProyectoConexiones());
                topc.setNombreProyecto(pc.getNombreProyecto());
                topc.setDescServicio(Parametro.getTipoServicio(pc.getIdTipoServicioT()).getDescripcion());
//                topc.setFechaInicio(new Fecha(pc.getFechaInicio()).getFecha());
//                topc.setFechaFin(new Fecha(pc.getFechaFin()).getFecha());
                topc.setDescProvincia(tbProvinciaFacadeLocal.find(s, pc.getIdProvincia()).getDescripcionProvincia());
                topc.setDescDistrito(tbDistritoFacadeLocal.find(s, new TbDistritoPK(idProvincia, idDistrito)).getDescripcionDistrito());
                topc.setIdTipoServicioT(pc.getIdTipoServicioT());
                topc.setIdOrigenConexionFisicaT(pc.getIdOrigenConexionFisicaT());
                topc.setDescOrigenConexionFisicaT(Parametro.getOrigenConexionFisica(pc.getIdOrigenConexionFisicaT()).getDescripcion());               
                lista.add(topc);
            }
        } catch (HibernateException e) {
            throw e;
        }
        return lista;
    }
    
    @Override
    public TbProyectoConexiones obtenerProyectoConexionesById(Session s, Long idProyectoConexion) throws Exception {
        TbProyectoConexiones tbProyectoConexion = null;
        try {
            if(idProyectoConexion != null){
                tbProyectoConexion = (TbProyectoConexiones)s.createCriteria(TbProyectoConexiones.class)
                    .add(Restrictions.eq("idCorrProyectoConexiones", idProyectoConexion)).uniqueResult();
            }            
        } catch (HibernateException e) {
            throw e;
        }
        return tbProyectoConexion;
    }
        
    @Override
    public TO_BeneficiarioProyectoConexiones obtenerDatosBeneficiarioProyectoConexiones(Session s, Long numPredio) throws Exception{
        TO_BeneficiarioProyectoConexiones tobpc = null;
        try{
            TbPredio tbPredio;
            tbPredio = (TbPredio)s.createCriteria(TbPredio.class).add(Restrictions.eq("numPredio", numPredio)).uniqueResult();
            if(tbPredio != null){
                TbPredioTitular tbPredioTitular = tbPredio.getTbPredioTitular();
                if(tbPredioTitular != null){
                    TO_Direccion todir = null;
                    TbPredioDireccion tbPredioDireccion = tbPredio.getTbPredioDireccion();
                    if(tbPredioDireccion != null){
                        todir = new TO_Direccion();
                        TbZona tbZona = tbPredioDireccion.getTbZona();
                        TbVia tbVia = tbPredioDireccion.getTbVia();
                        todir.setIdProvincia(tbPredioDireccion.getIdProvincia());
                        todir.setDescProvincia(servicioListas.buscarProvincia(tbPredioDireccion.getIdProvincia()).getDescripcionProvincia());
                        todir.setIdDistrito(tbPredioDireccion.getIdDistrito());
                        todir.setDescDistrito(servicioListas.buscarDistrito(tbPredioDireccion.getIdProvincia(), tbPredioDireccion.getIdDistrito()).getDescripcionDistrito());
                        todir.setNumZona(tbZona.getNumZona());
                        todir.setTipoZona(ServicioListas.obtenerTbObjetoTipo(servicioListas.getListaTipoZonas(), tbZona.getIdTipoZonaT()).getAbreviatura());
                        todir.setDescZona(tbZona.getDescripcionZona());
                        todir.setNumVia(tbVia.getNumVia());
                        todir.setTipoVia(ServicioListas.obtenerTbObjetoTipo(servicioListas.getListaTipoVia(), tbVia.getIdTipoViaT()).getAbreviatura());
                        todir.setDescVia(tbVia.getDescripcionVia());
                        todir.setNumero(tbPredioDireccion.getNumero());
                        todir.setManzana(tbPredioDireccion.getManzana());
                        todir.setLote(tbPredioDireccion.getLote());
                        todir.setReferencia(tbPredioDireccion.getReferencia());
                        todir.setDireccionCompleta(tbPredio.getDireccionPredioConjunta());
                    }
                    tobpc = new TO_BeneficiarioProyectoConexiones();                
                    tobpc.setApellidoPaterno(tbPredioTitular.getApellidoPaterno());
                    tobpc.setApellidoMaterno(tbPredioTitular.getApellidoMaterno());
                    tobpc.setNombres(Parametro.IdTipoDocumentoT_RUC.compare(tbPredioTitular.getIdTipoDocumentoT())? Funciones.getNombreCompletoApellidosNombre(tbPredioTitular.getApellidoPaterno(), tbPredioTitular.getApellidoMaterno(), tbPredioTitular.getNombre()):tbPredioTitular.getNombre());
                    tobpc.setIdTipoDocumentoT(tbPredioTitular.getIdTipoDocumentoT());
                    tobpc.setNumDocumento(tbPredioTitular.getIdCliente());
                    tobpc.setToDireccion(todir);
                }                
            }            
        }catch(HibernateException e){
            throw e;            
        }
        return tobpc;
    }
    
    @Override
    public List<TO_ProyectoConexiones> obtenerProyectoConexionesDeBeneficiario(Session s, String idTipoDocumentoT, String numDocumento, Integer idProvincia, Integer idDistrito) throws Exception{
        List<TO_ProyectoConexiones> listaProyectos = new ArrayList<TO_ProyectoConexiones>();
        try{
            List<TbPredioTitular> listTbPredioTitular;
            listTbPredioTitular = s.createCriteria(TbPredioTitular.class).add(Restrictions.eq("idTipoDocumentoT", idTipoDocumentoT)).add(Restrictions.eq("idCliente", numDocumento)).list();
            if(listTbPredioTitular != null && !listTbPredioTitular.isEmpty()){
                for(TbPredioTitular tbPredioTitular:listTbPredioTitular){
                    if(tbPredioTitular != null){
                        TbPredio tbPredio = tbPredioTitular.getTbPredio();
                        if(tbPredio != null){
                            TbProyectoConexiones tbProyectoCoagua = tbPredio.getTbProyectoConexionesAgua();
                            TbProyectoConexiones tbProyectoCodesa = tbPredio.getTbProyectoConexionesDesague();
                            boolean agregarSoloUno = false;
                            if(tbProyectoCoagua != null && tbProyectoCodesa != null){
                                if(tbProyectoCoagua.equals(tbProyectoCodesa)) agregarSoloUno = true;                                
                            }
                            if(tbProyectoCoagua != null && tbProyectoCoagua.getIdProvincia().equals(idProvincia) && tbProyectoCoagua.getIdDistrito().equals(idDistrito)){
                                TO_ProyectoConexiones topc = Utiles_Convert_Entidad_TO.convierteTbProyectoConexionesATO(tbProyectoCoagua);
                                topc.setNumPredio(tbPredio.getNumPredio());
                                listaProyectos.add(topc);
                            }
                            if(!agregarSoloUno){
                                if(tbProyectoCodesa != null && tbProyectoCodesa.getIdProvincia().equals(idProvincia) && tbProyectoCodesa.getIdDistrito().equals(idDistrito)){
                                    TO_ProyectoConexiones topc = Utiles_Convert_Entidad_TO.convierteTbProyectoConexionesATO(tbProyectoCodesa);
                                    topc.setNumPredio(tbPredio.getNumPredio());
                                    listaProyectos.add(topc);
                                }
                            }                            
                        }                
                    }
                }
            }            
        }catch(HibernateException e){
            throw e;            
        }
        return listaProyectos;
    }
    
//    private List<TbPredioTitular> obtenerTbPredioTitularPor
    //**************************************************************************

    public TbManzanaFacadeLocal getTbManzanaFacadeLocal() {
        return tbManzanaFacadeLocal;
    }

    public void setTbManzanaFacadeLocal(TbManzanaFacadeLocal tbManzanaFacadeLocal) {
        this.tbManzanaFacadeLocal = tbManzanaFacadeLocal;
    }

    public TbViaFacadeLocal getTbViaFacadeLocal() {
        return tbViaFacadeLocal;
    }

    public void setTbViaFacadeLocal(TbViaFacadeLocal tbViaFacadeLocal) {
        this.tbViaFacadeLocal = tbViaFacadeLocal;
    }

    public TbZonaFacadeLocal getTbZonaFacadeLocal() {
        return tbZonaFacadeLocal;
    }

    public void setTbZonaFacadeLocal(TbZonaFacadeLocal tbZonaFacadeLocal) {
        this.tbZonaFacadeLocal = tbZonaFacadeLocal;
    }
    TbManzanaFacadeLocal tbManzanaFacadeLocal;
    TbZonaFacadeLocal tbZonaFacadeLocal;
    TbViaFacadeLocal tbViaFacadeLocal;
    @Autowired
    private TbProvinciaFacadeLocal tbProvinciaFacadeLocal;
    @Autowired
    private TbDistritoFacadeLocal tbDistritoFacadeLocal;
    @Autowired
    private ServicioListas servicioListas;
            
}
