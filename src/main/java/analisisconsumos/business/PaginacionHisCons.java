/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package analisisconsumos.business;

import java.io.File;
import java.sql.SQLException;
import java.util.List;

import org.hibernate.Session;

import analisisconsumos.dao.PaginacionHisConsDAOLocal;
import comercial.helper.Sesion;
import pojo.TableBeanBinding_EstadisticosConsumos;
import pojo.TotfacBean;

public class PaginacionHisCons implements PaginacionHisConsLocal {

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
    @Override
    public List getDatos(int pag_actual, int pag_tamanio, String fecIni, String fecFin, int region, int zona, int categoria) {
        Session s = null;
        List lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = paginacionHisConsDAOLocal.getDatos(s, pag_actual, pag_tamanio, fecIni, fecFin, region, zona, categoria);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public int getNumeroRegistros(String fecIni, String fecFin, int region, int zona, int categoria) {
        Session s = null;
        int a = 0;
        try {
            s = Sesion.getSesionComercial();
            a = paginacionHisConsDAOLocal.getNumeroRegistros(s, fecIni, fecFin, region, zona, categoria);
        } finally {
            Sesion.cerrarSession(s);
        }
        return a;
    }

    @Override
    public List getDatosCD(int pag_actual, int pag_tamanio, String periodo, int region, int zona, int categoria) {
        Session s = null;
        List lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = paginacionHisConsDAOLocal.getDatosCD(s, pag_actual, pag_tamanio, periodo, region, zona, categoria);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public java.util.List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalle(int pag_actual,
            int pag_tamanio, String parametro_orden, String orden, int provincia, int distrito, int sector, int zona, int via,
            int subgrupo, int categoria, double volumen, java.lang.String fec_instalacion, java.lang.String periodo, java.lang.String prob_sub) {
        Session s = null;
        List<TableBeanBinding_EstadisticosConsumos> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = paginacionHisConsDAOLocal.getEstadisticosDetalle(s, pag_actual, pag_tamanio, parametro_orden, orden, provincia, distrito, sector, zona, via, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public java.util.List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalle(int pag_actual,
            int pag_tamanio, int provincia, int distrito, int sector, int zona, int via,
            int subgrupo, int categoria, double volumen, java.lang.String fec_instalacion, java.lang.String periodo, java.lang.String prob_sub) {
        Session s = null;
        List<TableBeanBinding_EstadisticosConsumos> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = paginacionHisConsDAOLocal.getEstadisticosDetalle(s, pag_actual, pag_tamanio, provincia, distrito, sector, zona, via, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public int getEstadisticosCantidad(int region, int zona,
            int sector, int urba, int calle, int subgrupo, int categoria, double volumen, String fec_instalacion,
            String periodo, String prob_sub) throws Exception{
        Session s = null;
        int a = 0;
        try {
            s = Sesion.getSesionComercial();
            a = paginacionHisConsDAOLocal.getEstadisticosCantidad(s, region, zona, sector, urba, calle, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub);
        } finally {
            Sesion.cerrarSession(s);
        }
        return a;
    }

    @Override
    public List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalleUsuario(
            java.lang.String periodo, java.lang.String nroinscrip, int provincia) {
        Session s = null;
        List<TableBeanBinding_EstadisticosConsumos> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = paginacionHisConsDAOLocal.getEstadisticosDetalleUsuario(s, periodo, nroinscrip, provincia);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public File getEstadisticosDetalleExportar(int region, int zona,
            int sector, int urba, int calle, int subgrupo, int categoria, double volumen,
            String fec_instalacion, String periodo, String prob_sub, String ruta) throws Exception {
        Session s = null;
        File f = null;
        try {
            s = Sesion.getSesionComercial();
            f = paginacionHisConsDAOLocal.getEstadisticosDetalleExportar(s, region, zona, sector, urba, calle, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub, ruta);
        } finally {
            Sesion.cerrarSession(s);
        }
        return f;
    }

    @Override
    public List getEstadisticosDetalleExportarList(int region, int zona,
            int sector, int urba, int calle, int subgrupo, int categoria, double volumen,
            String fec_instalacion, String periodo, String prob_sub, String ruta) throws Exception {
        Session s = null;
        List lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = paginacionHisConsDAOLocal.getEstadisticosDetalleExportarList(s, region, zona, sector, urba, calle, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub, ruta);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public int getTotfacCantidad() throws SQLException, Exception {
        Session s = null;
        int a = 0;
        try {
            s = Sesion.getSesionComercial();
            a = paginacionHisConsDAOLocal.getTotfacCantidad(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return a;
    }

    @Override
    public List<TotfacBean> getTotfacDetalle(int pag_actual, int pag_tamanio) {
        Session s = null;
        List<TotfacBean> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = paginacionHisConsDAOLocal.getTotfacDetalle(s, pag_actual, pag_tamanio);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    public PaginacionHisConsDAOLocal getPaginacionHisConsDAOLocal() {
        return paginacionHisConsDAOLocal;
    }

    public void setPaginacionHisConsDAOLocal(PaginacionHisConsDAOLocal paginacionHisConsDAOLocal) {
        this.paginacionHisConsDAOLocal = paginacionHisConsDAOLocal;
    }

    @Override
    public int getCantidadEstadisticosDetalleUsuario(String periodo, String nroinscrip, int provincia) {
        Session s = null;
        int a = 0;
        try {
            s = Sesion.getSesionComercial();
            a = paginacionHisConsDAOLocal.getCantidadEstadisticosDetalleUsuario(s, periodo, nroinscrip, provincia);

        } finally {
            Sesion.cerrarSession(s);
        }
        return a;
    }

    @Override
    public int getCantidadEstadisticosDetalle(int provincia, int distrito, int sector, int urba, int calle, int subgrupo, int categoria, double volumen, String fec_instalacion,
            String periodo, String prob_sub) {
        Session s = null;
        int a = 0;
        try {
            s = Sesion.getSesionComercial();
            a = paginacionHisConsDAOLocal.getCantidadEstadisticosDetalle(s, provincia, distrito, sector, urba, calle, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub);

        } finally {
            Sesion.cerrarSession(s);
        }
        return a;
    }
    PaginacionHisConsDAOLocal paginacionHisConsDAOLocal;
}
