/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package analisisconsumos.business;

import analisisconsumos.dao.ConsumosConsultaTipoDAOLocal;
import comercial.entity.TbGrupo;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPeriodoPK;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.helper.Sesion;
import helper.Fecha;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;

public class ConsumosConsultaTipo implements ConsumosConsultaTipoLocal {

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
    @Override
    public TbPeriodo buscarPeriodo(String periodo) throws Exception {
        Session s = null;
        TbPeriodo tbPeriodo = null;
        try {
            s = Sesion.getSesionComercial();
            tbPeriodo = consumosConsultaTipoDAOLocal.buscarPeriodo(s, periodo);
        } finally {
            Sesion.cerrarSession(s);
        }
            return tbPeriodo;
    }

    @Override
    public List<TbZona> getZonas(int regcod, int locacod) throws Exception {
        Session s = null;
        List<TbZona> lista = new ArrayList<TbZona>();
        try {
            s = Sesion.getSesionComercial();
            lista = consumosConsultaTipoDAOLocal.getZonas(s, regcod, locacod);
        } finally {
            Sesion.cerrarSession(s);
        }
            return lista;
    }

    @Override
    public List<TbVia> getVias(int regcod, int zoncod) throws Exception {
        Session s = null;
        List<TbVia> lista = new ArrayList<TbVia>();
        try {
            s = Sesion.getSesionComercial();
            lista = consumosConsultaTipoDAOLocal.getVias(s, regcod, zoncod);
        } finally {
            Sesion.cerrarSession(s);
        }
            return lista;
    }

    @Override
    public List<TbSectorComercial> getSectores(int regcod, int zoncod) throws Exception {
        Session s = null;
        List<TbSectorComercial> lista = new ArrayList<TbSectorComercial>();
        try {
            s = Sesion.getSesionComercial();
            lista = consumosConsultaTipoDAOLocal.getSectores(s, regcod, zoncod);
        } finally {
            Sesion.cerrarSession(s);
        }
            return lista;
    }

    @Override
    public List<TbGrupo> getGrupos(int regcod) throws Exception {
        Session s = null;
        List<TbGrupo> lista = new ArrayList<TbGrupo>();
        try {
            s = Sesion.getSesionComercial();
            lista = consumosConsultaTipoDAOLocal.getGrupos(s, regcod);
        } finally {
            Sesion.cerrarSession(s);
        }
            return lista;
    }

    @Override
    public List<TbObjetoTipo> getTipoAnalisis() throws Exception {
        Session s = null;
        List<TbObjetoTipo> lista = new ArrayList<TbObjetoTipo>();
        try {
            s = Sesion.getSesionComercial();
            lista = consumosConsultaTipoDAOLocal.getTipoAnalisis(s);
        }finally {
            Sesion.cerrarSession(s);
        }
            return lista;
    }

    public ConsumosConsultaTipoDAOLocal getConsumosConsultaTipoDAOLocal() {
        return consumosConsultaTipoDAOLocal;
    }

    public void setConsumosConsultaTipoDAOLocal(ConsumosConsultaTipoDAOLocal consumosConsultaTipoDAOLocal) {
        this.consumosConsultaTipoDAOLocal = consumosConsultaTipoDAOLocal;
    }
    
    @Override
    public TbPeriodo buscarPeriodoActual() throws Exception {
        Session s = null;
        TbPeriodo tbPeriodo = null;
        TbPeriodoPK tbPeriodoPK = null;
        try {
            s = Sesion.getSesionComercial();
            Date hoyDate = Calendar.getInstance().getTime();
            Fecha hoyFecha = new Fecha(hoyDate);
            tbPeriodoPK = new TbPeriodoPK(hoyFecha.getAnio(), (hoyFecha.getMes() + 1));
            System.out.println("tbPeriodoPK = " + tbPeriodoPK.toString());
            tbPeriodo = (TbPeriodo) s.createCriteria(TbPeriodo.class).add(Restrictions.eq("tbPeriodoPK", tbPeriodoPK))
                    .uniqueResult();
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbPeriodo;
    }
    
    ConsumosConsultaTipoDAOLocal consumosConsultaTipoDAOLocal;
}
