/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSuministroSubsidiado;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author EYLER CRUZ
 */
public interface TbSuministroSubsidiadoFacadeLocal {

    public void create(Session s, TbSuministroSubsidiado tbSuministroSubsidiado) throws RuntimeException;

    public void edit(Session s, TbSuministroSubsidiado tbSuministroSubsidiado) throws RuntimeException;

    public void remove(Session s, TbSuministroSubsidiado tbSuministroSubsidiado) throws RuntimeException;

    public TbSuministroSubsidiado find(Session s, Object id) throws RuntimeException;

    public TbSuministroSubsidiado buscar(Session s, Long idCorrSuministroSubsidiado) throws RuntimeException;

    public List<TbSuministroSubsidiado> findAll(Session s) throws RuntimeException;

    public int count(Session s) throws Exception;

}
