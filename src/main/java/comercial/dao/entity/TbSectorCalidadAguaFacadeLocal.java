/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSectorCalidadAgua;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacostap
 */
public interface TbSectorCalidadAguaFacadeLocal {

    void create(Session s, TbSectorCalidadAgua tbSectorCalidadAgua) throws RuntimeException;

    void edit(Session s, TbSectorCalidadAgua tbSectorCalidadAgua) throws RuntimeException;

    void remove(Session s, TbSectorCalidadAgua tbSectorCalidadAgua) throws RuntimeException;

    TbSectorCalidadAgua find(Session s, Object id);

    List<TbSectorCalidadAgua> findAll(Session s);

    List<TbSectorCalidadAgua> findRange(int[] range);

    int count(Session s);

    public List<TbSectorCalidadAgua> buscarSectorCalidadAgua(Session s, int idProvincia, int idDistrito) throws RuntimeException;

    public List<TbSectorCalidadAgua> buscarSectorCalidadAgua(Session s, int idProvincia) throws RuntimeException;

    public List<TbSectorCalidadAgua> buscarSectorCalidadAgua(Session s) throws RuntimeException;

    public TbSectorCalidadAgua buscarSectorCalidadAguaByNumSector(Session s, int numSectorCalidadAgua) throws RuntimeException;
    
    public void guardarSectorCalidadAgua(Session s, TbSectorCalidadAgua tbSectorCalidadAgua) throws RuntimeException;

}
