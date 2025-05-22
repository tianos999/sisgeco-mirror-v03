/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cobranza.dao;

import comercial.dao.entity.TbConceptoPrioridadPagoXCuotaConvenioFacadeLocal;
import comercial.entity.TbConceptoPrioridadPagoXCuotaConvenio;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;
import org.hibernate.Query;
import org.hibernate.Session;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

/**
 *
 * @author cesar
 */
public class AdministrarTbConceptoPrioridadPagoXCuotaConvenioDAO implements AdministrarTbConceptoPrioridadPagoXCuotaConvenioDAOLocal {

    public TbConceptoPrioridadPagoXCuotaConvenioFacadeLocal getTbConceptoPrioridadPagoXCuotaConvenioFacadeLocal() {
        return tbConceptoPrioridadPagoXCuotaConvenioFacadeLocal;
    }

    public void setTbConceptoPrioridadPagoXCuotaConvenioFacadeLocal(TbConceptoPrioridadPagoXCuotaConvenioFacadeLocal tbConceptoPrioridadPagoXCuotaConvenioFacadeLocal) {
        this.tbConceptoPrioridadPagoXCuotaConvenioFacadeLocal = tbConceptoPrioridadPagoXCuotaConvenioFacadeLocal;
    }

    @Override
    public List<TbConceptoPrioridadPagoXCuotaConvenio> buscarConceptoPrioridad(Session s) throws Exception {
        List<TbConceptoPrioridadPagoXCuotaConvenio> list = new ArrayList<TbConceptoPrioridadPagoXCuotaConvenio>();
        try {
            Query createQuery = s.createQuery("FROM TbConceptoPrioridadPagoXCuotaConvenio as o ORDER BY o.prioridad ASC");
            list = createQuery.list();
        } catch (Exception ex) {
            throw ex;
        }
        return list;
    }

    @Override
    public TbConceptoPrioridadPagoXCuotaConvenio buscarConceptoPorPrioridad(Session s,Integer  prioridad) throws Exception {
        TbConceptoPrioridadPagoXCuotaConvenio tbcp = null;
        tbcp = (TbConceptoPrioridadPagoXCuotaConvenio) s.getNamedQuery("TbConceptoPrioridadPagoXCuotaConvenio.findByPrioridad").setInteger("prioridad", prioridad).uniqueResult();
        
        return tbcp;  
     }
    
    @Override
    public boolean guardaConceptoPrioridad(Long id_concepto, Integer prioridad) throws Exception {

        boolean ban = false;
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call f_prioridad_concepto(?, ?)}");
            cs.setLong(1, id_concepto);
            cs.setInt(2, prioridad);
            cs.execute();
            ban = true;
            cs.close();
        } catch (Exception ex) {
            throw ex;
        } finally {
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        }

        return ban;

    }

    public void setDsComercial(DataSource dsComercial) {
        this.dsComercial = dsComercial;
    }

    public void setTraComercial(DataSourceTransactionManager traComercial) {
        this.traComercial = traComercial;
        dsComercial = traComercial.getDataSource();
    }

    public DataSource getDsComercial() {
        return dsComercial;
    }

    public DataSourceTransactionManager getTraComercial() {
        return traComercial;
    }
    private DataSource dsComercial;
    private DataSourceTransactionManager traComercial;
    private TbConceptoPrioridadPagoXCuotaConvenioFacadeLocal tbConceptoPrioridadPagoXCuotaConvenioFacadeLocal;
}
