package analisisconsumos.business;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;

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
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class ConsumosConsultaTipo implements ConsumosConsultaTipoLocal {

  private ConsumosConsultaTipoDAOLocal consumosConsultaTipoDAOLocal;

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
    List<TbZona> lista = new ArrayList<>();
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
    List<TbVia> lista = new ArrayList<>();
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
    List<TbSectorComercial> lista = new ArrayList<>();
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
    List<TbGrupo> lista;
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
    List<TbObjetoTipo> lista;
    try {
      s = Sesion.getSesionComercial();
      lista = consumosConsultaTipoDAOLocal.getTipoAnalisis(s);
    } finally {
      Sesion.cerrarSession(s);
    }
    return lista;
  }

  public ConsumosConsultaTipoDAOLocal getConsumosConsultaTipoDAOLocal() {
    return consumosConsultaTipoDAOLocal;
  }

  public void setConsumosConsultaTipoDAOLocal(
      ConsumosConsultaTipoDAOLocal consumosConsultaTipoDAOLocal) {
    this.consumosConsultaTipoDAOLocal = consumosConsultaTipoDAOLocal;
  }

  @Override
  public TbPeriodo buscarPeriodoActual() throws Exception {
    Session s = null;
    TbPeriodo tbPeriodo = null;
    TbPeriodoPK tbPeriodoPK;
    try {
      s = Sesion.getSesionComercial();
      Date hoyDate = Calendar.getInstance().getTime();
      Fecha hoyFecha = new Fecha(hoyDate);
      tbPeriodoPK = new TbPeriodoPK(hoyFecha.getAnio(), (hoyFecha.getMes() + 1));
      System.out.println("tbPeriodoPK = " + tbPeriodoPK);

      // Modificación Criteria con Hibernate 6.5.2 y Jakarta
      CriteriaBuilder cb = s.getCriteriaBuilder();
      CriteriaQuery<TbPeriodo> cq = cb.createQuery(TbPeriodo.class);
      Root<TbPeriodo> root = cq.from(TbPeriodo.class);
      cq.select(root).where(cb.equal(root.get("tbPeriodoPK"), tbPeriodoPK));

      tbPeriodo = s.createQuery(cq).uniqueResult();

    } finally {
      Sesion.cerrarSession(s);
    }
    return tbPeriodo;
  }
}