/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.dao;

import org.springframework.stereotype.Repository;

@Repository
public class MantenimientoParametrosDAO implements MantenimientoParametrosDAOLocal {

    @Override
    public int getContadorArchivoSICI() throws RuntimeException {
        return 0;
    }
}
