/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbCuentaCorrienteDetalle;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbRecaudacionDiaria;
import contabilidad.entity.TbAsientosContables;
import java.util.List;
import java.util.Map;
import org.hibernate.Session;
import pojo.CuentaCorrienteDetalle;
import pojo.NotaCobranza;
import pojo.RecaudacionDiaria;

/**
 *
 * @author jacostap
 */
public interface TbNotaCobranzaFacadeLocal {
    void create(Session s,TbNotaCobranza tbNotaCobranza) throws Exception;

    void edit(Session s,TbNotaCobranza tbNotaCobranza) throws Exception;

    void remove(Session s,TbNotaCobranza tbNotaCobranza) throws Exception;

    TbNotaCobranza find(Session s,Object id);

    List<TbNotaCobranza> findAll(Session s);

    List<TbNotaCobranza> findRange(int[] range);

    int count(Session s);
    
    Map<String, Object> registrarNotaCobranza(Session s, NotaCobranza notaCobranza, CuentaCorrienteDetalle cuentaCorrienteDetalle);
    
    TbNotaCobranza getTbNotaCobranza(Session s, NotaCobranza notaCobranza);
    
    String getSiguienteCodNotaCobranza(Session s);
    
    TbCuentaCorrienteDetalle getTbCuentaCorrienteDetalle(Session s, CuentaCorrienteDetalle cuentaCorrienteDetalle);
    
    TbRecaudacionDiaria getTbRecaudacionDiaria(Session s, RecaudacionDiaria recaudacionDiaria);
    
    TbAsientosContables getTbAsientosContables(Session s);
    
    public TbNotaCobranza buscarNotaCobranza(Session s, String serie, String codigo, String verificacion) throws RuntimeException;    
}
