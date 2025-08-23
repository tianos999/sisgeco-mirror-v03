package comercial.dao.entity;

import comercial.entity.TbCierreCajero;
import org.hibernate.Session;
import comercial.entity.TbReaperturaCajeroAutorizado;
import comercial.entity.TbRecaudacionDiaria;
import java.util.List;

/**
 *
 * @author jacos
 */
public interface TbReaperturaCajeroAutorizadoFacadeLocal {
    
    public void create(Session s, TbReaperturaCajeroAutorizado tbCierreCajeroAutorizado) throws RuntimeException;

    public void edit(Session s, TbReaperturaCajeroAutorizado tbCierreCajeroAutorizado) throws RuntimeException;

    public void remove(Session s, TbReaperturaCajeroAutorizado tbCierreCajeroAutorizado) throws RuntimeException;

    public TbReaperturaCajeroAutorizado find(Session s, Object id) throws RuntimeException;
    
    public List<TbReaperturaCajeroAutorizado> findAll(Session s) throws RuntimeException;

    public int count(Session s) throws Exception;
    
    public TbReaperturaCajeroAutorizado buscarTbReaperturaCajeroAutorizadoPendiente(Session s, String dniRecaudador) throws RuntimeException;
    
    public void reaperturarCajaARecaudador(Session s, TbCierreCajero tbCierreCajero, List<TbRecaudacionDiaria> lista, TbReaperturaCajeroAutorizado tbReaperturaCajeroAutorizado) throws RuntimeException;
}
