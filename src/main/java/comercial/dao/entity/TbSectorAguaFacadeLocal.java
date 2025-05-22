/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSectorAgua;
import java.util.List;
import org.hibernate.Session;

public interface TbSectorAguaFacadeLocal {

    void create(Session s, TbSectorAgua tbSectorAgua) throws RuntimeException;

    void edit(Session s, TbSectorAgua tbSectorAgua) throws RuntimeException;

    void remove(Session s, TbSectorAgua tbSectorAgua) throws RuntimeException;

    TbSectorAgua find(Session s, Object id);

    List<TbSectorAgua> findAll(Session s);

    List<TbSectorAgua> findRange(int[] range);

    int count(Session s);

    public TbSectorAgua buscarSectorAgua(Session s, int idProvincia, int idDistrito, int numSectorAgua) throws RuntimeException;

    public List<TbSectorAgua> buscarSectorAgua(Session s, int idProvincia, int idDistrito) throws RuntimeException;

    public List<TbSectorAgua> buscarSectorAgua(Session s, int idProvincia) throws RuntimeException;

    public List<TbSectorAgua> buscarSectorAgua(Session s) throws RuntimeException;
    
    public List<TbSectorAgua> buscarSectorAguaBySectorCalidad(Session s, int idSectorCalidadAgua) throws RuntimeException;

}
