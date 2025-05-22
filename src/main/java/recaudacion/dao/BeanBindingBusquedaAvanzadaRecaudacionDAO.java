/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.dao;

import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pojo.rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada;
import pojo.rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada;
import pojo.rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada;

/**
 *
 * @author test
 */
public class BeanBindingBusquedaAvanzadaRecaudacionDAO implements BeanBindingBusquedaAvanzadaRecaudacionDAOLocal{

    private static Logger verlog = LoggerFactory.getLogger(BeanBindingBusquedaAvanzadaRecaudacionDAO.class);
    
    @Override
    public List<rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada> buscarReciboFacturacion_x_numInscripcion(Session s, long num_inscripcion, Boolean anulados, Boolean soloRecibosPendientes) throws Exception {
        List<rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada> lista = null;
        try {
            Query consulta = s.getNamedQuery("rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada.getRecibosFacturacion_x_numInscripcion").
                    setLong(0, num_inscripcion).setBoolean(1, anulados).setBoolean(2, soloRecibosPendientes);
            lista = consulta.list();
        } catch (Exception e) {
            verlog.warn("buscarReciboFacturacion_x_numInscripcion-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }
    
    @Override
    public List<rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada> buscarReciboColateralBusquedaAvanzada(Session s, int opcion,long numSolicitud, long numInscripcion, String idTipoDoc, String numDoc, String nombre, String direccion, Boolean anulados) throws Exception{
        List<rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada> lista = null;
        try {
            Query consulta = s.getNamedQuery("rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada.getRecibosColaterales").
                    setInteger(0, opcion).setLong(1, numSolicitud).setLong(2, numInscripcion).setString(3, idTipoDoc).setString(4, numDoc).setString(5, nombre).setString(6, direccion).setBoolean(7, anulados);
            lista = consulta.list();
        } catch (Exception e) {
            verlog.warn("buscarReciboColateralBusquedaAvanzada-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }
    
    @Override
    public List<rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada> buscarNotaPagoBusquedaAvanzada(Session s, int opcion,long numSolicitud, long numInscripcion, String idTipoDoc, String numDoc, String nombre, String direccion, Boolean anulados) throws Exception{
        List<rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada> lista = null;
        try {
            Query consulta = s.getNamedQuery("rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada.getNotasPago").
                    setInteger(0, opcion).setLong(1, numSolicitud).setLong(2, numInscripcion).setString(3, idTipoDoc).setString(4, numDoc).setString(5, nombre).setString(6, direccion).setBoolean(7, anulados);
            lista = consulta.list();
        } catch (Exception e) {
            verlog.warn("buscarNotaPagoBusquedaAvanzada-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }

    @Override
    public List<rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada> buscarReciboFacturacion_x_codCatasral(Session sesion, int id_provincia_o, int id_distrito_o, int id_sector_o, int id_manzana_o, int lote_o, int sublote_o, int lote_f, int sublote_f, boolean islimitado, int idPeriodoAnio, int idPeriodMes, int idCiclo) throws Exception {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public List<rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada> buscarReciboFacturacion_x_nombreDireccion(Session sesion, String nombreDireccion) throws Exception {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
