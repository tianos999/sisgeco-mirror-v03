/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.business;

import controlmedidores.dao.MantenimientoParametrosDAOLocal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MantenimientoParametrosBusiness implements MantenimientoParametrosBusinessLocal {

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
    @Autowired
    private MantenimientoParametrosDAOLocal mantenimientoParametrosDAOLocal;

    @Override
    public int getContadorArchivoSICI() throws Exception {
        //return mantenimientoParametrosDAOLocal.getContadorArchivoSICI();
        return 0;
    }
}
