package avalon.delegate;

import comercial.helper.Sesion;

import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import pojo.*;

import java.util.List;

@Repository
public class DelegateAvalon {

    public List<AsientosContablesCobranzaCabeceraDTO> obtenerAsientosContablesCobranzaCabecera(String periodo) throws Exception {
        Session s = null;
        List<AsientosContablesCobranzaCabeceraDTO> listaAsientosContablesCobranzaCabecera = null;

        try {
            s = Sesion.getSesionComercial();

            String hql = """
                    SELECT * FROM sp_listar_asientos_contables_cobranza_cabecera_TEC(:periodo)""";
            listaAsientosContablesCobranzaCabecera = s.createNativeQuery(hql, AsientosContablesCobranzaCabeceraDTO.class)
                    .setParameter("periodo", periodo)
                    .list();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaAsientosContablesCobranzaCabecera;
    }

    public List<AsientosContablesCobranzaDetalleDTO> obtenerAsientosContablesCobranzaDetalle(String periodo) throws Exception {
        Session s = null;
        List<AsientosContablesCobranzaDetalleDTO> listaAsientosContablesCobranzaDetalle = null;

        try {
            s = Sesion.getSesionComercial();

            String hql = """
                    SELECT * FROM sp_listar_asientos_contables_cobranza_detalle_TEL(:periodo)""";
            listaAsientosContablesCobranzaDetalle = s.createNativeQuery(hql, AsientosContablesCobranzaDetalleDTO.class)
                    .setParameter("periodo", periodo)
                    .list();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaAsientosContablesCobranzaDetalle;
    }

    public List<AsientosContablesFacturacionCabeceraDTO> obtenerAsientosContablesFacturacionCabecera(Integer anio, Integer mes) throws Exception {
        Session s = null;
        List<AsientosContablesFacturacionCabeceraDTO> listaAsientosContablesFacturacionDetalle = null;

        try {
            s = Sesion.getSesionComercial();

            String hql = """
                    SELECT * FROM sp_listar_asientos_contables_facturacion_cabecera_twc(:mes, :anio)""";
            listaAsientosContablesFacturacionDetalle = s.createNativeQuery(hql, AsientosContablesFacturacionCabeceraDTO.class)
                    .setParameter("mes", mes).setParameter("anio", anio)
                    .list();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaAsientosContablesFacturacionDetalle;
    }

    public List<AsientosContablesFacturacionDetalleDTO> obtenerAsientosContablesFacturacionDetalle(Integer anio, Integer mes) throws Exception {
        Session s = null;
        List<AsientosContablesFacturacionDetalleDTO> listaAsientosContablesCobranzaDetalle = null;

        try {
            s = Sesion.getSesionComercial();

            String hql = """
                    SELECT * FROM sp_listar_asientos_contables_facturacion_detalle_TWL(:anio, :mes)""";
            listaAsientosContablesCobranzaDetalle = s.createNativeQuery(hql, AsientosContablesFacturacionDetalleDTO.class)
                    .setParameter("mes", mes).setParameter("anio", anio)
                    .list();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaAsientosContablesCobranzaDetalle;
    }
}
