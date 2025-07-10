/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.business;

import comercial.dao.entity.TbModeloMarcaFacadeLocal;
import comercial.entity.TbModeloMarca;
import comercial.helper.Sesion;
import java.util.List;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Propietario
 */
@Service
public class ModeloMarcaBusiness implements ModeloMarcaBusinessLocal {

    @Autowired
    private TbModeloMarcaFacadeLocal tbModeloMarcaFacadeLocal;

    @Override
    public List<TbModeloMarca> buscarModeloMarcaAll() throws Exception {
        Session s = null;
        List<TbModeloMarca> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbModeloMarcaFacadeLocal.findAll(s);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
}
