/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package analisisconsumos.business;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;

import analisisconsumos.dao.ConsumosConsultaTipoDAOLocal;
import analisisconsumos.dao.GenerarEstadisticaConsumoDAOLocal;
import comercial.entity.TbDistrito;
import comercial.entity.TbProvincia;
import comercial.helper.Sesion;
import pojo.CategoriaBean;

public class GenerarEstadisticaConsumo implements GenerarEstadisticaConsumoLocal {

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
    @Override
    public void procesarDatosConsumoAnio(String anio) {
        estadisticaConsumoDAOLocal.procesarDatosConsumoAnio(anio);
    }

    @Override
    public void procesarDatosCaidaConsumoPeriodo(int region, int zona, int categoria, String periodo_ini, String periodo_fin) throws Exception{
        estadisticaConsumoDAOLocal.procesarDatosCaidaConsumoPeriodo(region, zona, categoria, periodo_ini, periodo_fin);
    }

    @Override
    public List<TbDistrito> getDistritos(int regcod) throws Exception {
        Session s = null;
        List<TbDistrito> tbDistritos = new ArrayList<TbDistrito>();
        try {
            s = Sesion.getSesionComercial();
            tbDistritos = consumosConsultaTipoDAOLocal.getDistritos(s, regcod);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbDistritos;
    }

    @Override
    public List<TbProvincia> getProvincias() throws Exception {
        Session s = null;
        List<TbProvincia> tbProvincias = new ArrayList<TbProvincia>();
        try {
            s = Sesion.getSesionComercial();
            tbProvincias = consumosConsultaTipoDAOLocal.getProvincias(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbProvincias;
    }

    @Override
    public List<CategoriaBean> getCategorias() throws Exception {
        return consumosConsultaTipoDAOLocal.getCategorias();
    }

    @Override
    public void procesarDatosCaidaConsumoPeriodo(int region, int zona, int categoria,
            String periodo) throws Exception {
        estadisticaConsumoDAOLocal.procesarDatosCaidaConsumoPeriodo(region, zona, categoria, periodo);
    }

    @Override
    public int verificarDatosCaidaConsumoPeriodo(int region, int zona, int categoria,
            String periodo) throws Exception{
        return estadisticaConsumoDAOLocal.verificarDatosCaidaConsumoPeriodo(region, zona, categoria, periodo);
    }

    public GenerarEstadisticaConsumoDAOLocal getEstadisticaConsumoDAOLocal() {
        return estadisticaConsumoDAOLocal;
    }

    public void setEstadisticaConsumoDAOLocal(GenerarEstadisticaConsumoDAOLocal estadisticaConsumoDAOLocal) {
        this.estadisticaConsumoDAOLocal = estadisticaConsumoDAOLocal;
    }

    public ConsumosConsultaTipoDAOLocal getConsumosConsultaTipoDAOLocal() {
        return consumosConsultaTipoDAOLocal;
    }

    public void setConsumosConsultaTipoDAOLocal(ConsumosConsultaTipoDAOLocal consumosConsultaTipoDAOLocal) {
        this.consumosConsultaTipoDAOLocal = consumosConsultaTipoDAOLocal;
    }
    GenerarEstadisticaConsumoDAOLocal estadisticaConsumoDAOLocal;
    ConsumosConsultaTipoDAOLocal consumosConsultaTipoDAOLocal;
}
