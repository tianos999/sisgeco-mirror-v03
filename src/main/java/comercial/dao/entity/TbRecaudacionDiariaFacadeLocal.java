/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbRecaudacionDiaria;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import pojo.RecaudacionDiaria;

/**
 *
 * @author pablojesus
 */
public interface TbRecaudacionDiariaFacadeLocal {
    
    public void create(Session s, TbRecaudacionDiaria tbRecaudacionDiaria) throws RuntimeException;
    
    public void edit(Session s, TbRecaudacionDiaria tbRecaudacionDiaria) throws RuntimeException;
    
    public void remove(Session s, TbRecaudacionDiaria tbRecaudacionDiaria) throws RuntimeException;
    
    public TbRecaudacionDiaria find(Session s, Object id) throws RuntimeException;
    
    public List<TbRecaudacionDiaria> findAll(Session s) throws RuntimeException;
    
    public List<TbRecaudacionDiaria> buscarPorRecaudadorFecha(Session s, String dniRecaudador, Date dia) throws RuntimeException;
            
    public int count(Session s) throws Exception;

    public List<TbRecaudacionDiaria> buscarRecaudacionPorOficinaFecha(Session s, long idCorrOficinaRecaudacion, Date dia);    

    public List<String> buscarDnisRecaudadoresConOperacion(Session s, Date time, long idCorrOficinaRecaudacion)throws RuntimeException;

    public TbRecaudacionDiaria buscarUltimaRecaudacionRecaudadorADia(Session s, String dniRecaudador, Date dia);
    
    public TbRecaudacionDiaria buscarUltimaRecaudacionOficinaADia(Session s, long idOficina, Date dia);
    
    public Long buscarTbRecaudacionDiariaPorTicket(Session s, Long numTicket) throws RuntimeException;
    
    public RecaudacionDiaria obtenerDatosArchivoBcoProcesado(Session s, String planillaEntFin, Integer idEntFin) throws Exception;
    
    public TbRecaudacionDiaria buscarTbRecaudacionDiariaPorCodigoRecibo(Session s, Integer idTipoDoc, String serie, String codigo, String verificacion) throws RuntimeException;    
    
    public TbRecaudacionDiaria buscarPorTicket(Session s, Long idCorrTicket) throws RuntimeException;
    
    public TbRecaudacionDiaria buscarPorDocumento(Session s, String serie, String codigo, String verificacion) throws RuntimeException;
    
    public List<TbRecaudacionDiaria> obtenerRecibosPorTicket(Session s, Long idCorrTicket)throws Exception;
    
    public List<TbRecaudacionDiaria> obtenerRecaudacionPorDepositoYRecaudador(Session s, Long idCorrDeposito, String dniRecaudador)throws Exception;
    
    public List<TbRecaudacionDiaria> buscarRecaudacionPorOficinaFechaRecaudadoresNoElectronicos(Session s, long idCorrOficinaRecaudacion, Date dia);
}
