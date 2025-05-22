/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSuministro;
import java.math.BigDecimal;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author Propietario
 */
public interface TbSuministroFacadeLocal {

    void create(Session s,TbSuministro tbSuministro) throws Exception;

    void edit(Session s,TbSuministro tbSuministro) throws Exception;

    void remove(Session s,TbSuministro tbSuministro) throws Exception;

    TbSuministro find(Session s,Object id) throws Exception;

    List<TbSuministro> findAll(Session s) throws Exception;

    List<TbSuministro> findAllByRegCod(Session s,String numInscripcion) throws Exception;

    int count(Session s) throws Exception;

    List<TbSuministro> findAllByNumPredio(Session s,Long numPredio) throws Exception;

    public String buscarMedidorAsignado(Session s,Long num_inscripcion) throws RuntimeException;
    
    public String f_getdescobjeto_idTabla(Session sesion,String idObjeto, String idTabla) throws RuntimeException;
    
    public BigDecimal getSaldoSuministroCtaCte(Session s, Long numInscripcion) throws Exception;
}
