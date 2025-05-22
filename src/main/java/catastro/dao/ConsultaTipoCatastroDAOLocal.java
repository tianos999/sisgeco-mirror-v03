/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.dao;

import comercial.entity.TbManzana;
import comercial.entity.TbProyectoConexiones;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import java.util.List;
import org.hibernate.Session;
import pojo.ca_TableBeanBinding_ManzanasBySectorComercial;
import pojo.ca_TableBeanBinding_ViasByProvinciaDistrito;
import pojo.ca_TableBeanBinding_ZonasByProvinciaDistrito;
import to.TO_BeneficiarioProyectoConexiones;
import to.TO_ProyectoConexiones;

/**
 *
 * @author Propietario
 */
public interface ConsultaTipoCatastroDAOLocal {

    public List<TbManzana> buscarManzanas(Session s);

    public List<TbManzana> buscarManzanasbyProviDistriSector(Session s, int provincia, int distrito, int sector) throws Exception;

    public TbZona buscarZona(Session s, int numZona) throws Exception;

    public TbVia buscarVia(Session s, int numVia) throws Exception;

    public List<ca_TableBeanBinding_ManzanasBySectorComercial> buscarManzanasBySectorComercial(Session s, int idProvincia, int idDistrito, int idSectorComercial) throws Exception;

    public List<ca_TableBeanBinding_ZonasByProvinciaDistrito> buscarZonasByProvinciaDistrito(Session s, int idProvincia, int idDistrito) throws Exception;

    public List<ca_TableBeanBinding_ViasByProvinciaDistrito> buscarViasByProvinciaDistrito(Session s, int idProvincia, int idDistrito) throws Exception;
    
    public List<TO_ProyectoConexiones> obtenerProyectoConexionesByProvinciaDistrito(Session s, int idProvincia, int idDistrito) throws Exception;
    
    public TbProyectoConexiones obtenerProyectoConexionesById(Session s, Long idProyectoConexion) throws Exception;
        
    public TO_BeneficiarioProyectoConexiones obtenerDatosBeneficiarioProyectoConexiones(Session s, Long numPredio) throws Exception;    
    
    public List<TO_ProyectoConexiones> obtenerProyectoConexionesDeBeneficiario(Session s, String idTipoDocumentoT, String numDocumento, Integer idProvincia, Integer idDistrito) throws Exception;    
    
}
