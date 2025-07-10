/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package controlmedidores.dao;

import comercial.dao.entity.TbModeloMarcaFacadeLocal;
import comercial.entity.TbModeloMarca;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Propietario
 */
@Repository
public class ModeloMarcaDAO implements ModeloMarcaDAOLocal{
    @Override
    public List<TbModeloMarca> buscarModeloMarcaAll(Session s)throws Exception {        
        return tbModeloMarcaFacadeLocal.findAll(s);
    }

    public TbModeloMarcaFacadeLocal getTbModeloMarcaFacadeLocal() {
        return tbModeloMarcaFacadeLocal;
    }

    public void setTbModeloMarcaFacadeLocal(TbModeloMarcaFacadeLocal tbModeloMarcaFacadeLocal) {
        this.tbModeloMarcaFacadeLocal = tbModeloMarcaFacadeLocal;
    }

    TbModeloMarcaFacadeLocal tbModeloMarcaFacadeLocal;

}
