/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.dao;

import comercial.dao.entity.TbDiametroEjecutorFacadeLocal;
import comercial.entity.TbDiametroEjecutor;
import java.util.List;
import jakarta.ejb.Stateless;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import pojo.entity.ca_TableBeanBinding_DiametroEjecucion;

/**
 *
 * @author luico
 */
@Repository
public class AdministrarDiametroEjecucionDAO implements AdministrarDiametroEjecucionDAOLocal {

    @Override
    public void insertarDiametroEjecucion(Session s, TbDiametroEjecutor diametroEjecutor) throws Exception {
        tbDiametroEjecutorFacadeLocal.create(s, diametroEjecutor);
    }

    @Override
    public void actualizarDiametroEjecucion(Session s, TbDiametroEjecutor diametroEjecutor) throws Exception {
        tbDiametroEjecutorFacadeLocal.edit(s, diametroEjecutor);
    }

    @Override
    public List<TbDiametroEjecutor> buscarListaDiametroEjecutor(Session s) {
        return tbDiametroEjecutorFacadeLocal.findAll(s);
    }

    @Override
    public List<TbDiametroEjecutor> buscarListaDiametroEjecutor_ProvDist(Session s, int id_provincia, int id_distrito) throws Exception {
        return tbDiametroEjecutorFacadeLocal.getListaDiametroEjecutor_ProvDist(s, id_provincia, id_distrito);
    }

    @Override
    public TbDiametroEjecutor buscarDiametroEjecutor(Session s, long idDiametroEjecutor) {
        return tbDiametroEjecutorFacadeLocal.find(s, idDiametroEjecutor);
    }

    @Override
    public List<ca_TableBeanBinding_DiametroEjecucion> buscarListaTodosDiametroEjecutor(Session s, int id_provincia, int id_distrito, long id_diamEjec) throws Exception {
        return tbDiametroEjecutorFacadeLocal.getListaTodosDiametroEjecutor(s, id_provincia, id_distrito, id_diamEjec);
    }
    //   ------------------------------------------------------------------------------------------------------------------------
    TbDiametroEjecutorFacadeLocal tbDiametroEjecutorFacadeLocal;

    public TbDiametroEjecutorFacadeLocal getTbDiametroEjecutorFacadeLocal() {
        return tbDiametroEjecutorFacadeLocal;
    }

    public void setTbDiametroEjecutorFacadeLocal(TbDiametroEjecutorFacadeLocal tbDiametroEjecutorFacadeLocal) {
        this.tbDiametroEjecutorFacadeLocal = tbDiametroEjecutorFacadeLocal;
    }
}
