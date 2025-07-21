package catastro.dao;

import comercial.dao.entity.TbDistritoFacadeLocal;
import comercial.dao.entity.TbManzanaFacadeLocal;
import comercial.dao.entity.TbProvinciaFacadeLocal;
import comercial.dao.entity.TbViaFacadeLocal;
import comercial.dao.entity.TbZonaFacadeLocal;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbManzana;
import comercial.entity.TbPredio;
import comercial.entity.TbPredioDireccion;
import comercial.entity.TbPredioTitular;
import comercial.entity.TbProvincia;
import comercial.entity.TbProyectoConexiones;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.helper.Parametro;
import helper.Funciones;
import helper.Utiles_Convert_Entidad_TO;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Repository;
import pojo.ca_TableBeanBinding_ManzanasBySectorComercial;
import pojo.ca_TableBeanBinding_ViasByProvinciaDistrito;
import pojo.ca_TableBeanBinding_ZonasByProvinciaDistrito;
import servicio.ServicioListas;
import to.TO_BeneficiarioProyectoConexiones;
import to.TO_Direccion;
import to.TO_ProyectoConexiones;

@Repository
public class ConsultaTipoCatastroDAO implements ConsultaTipoCatastroDAOLocal {
	
	private final TbManzanaFacadeLocal tbManzanaFacadeLocal;
	
	private final TbZonaFacadeLocal tbZonaFacadeLocal;
	
	private final TbViaFacadeLocal tbViaFacadeLocal;
	
	private final TbProvinciaFacadeLocal tbProvinciaFacadeLocal;
	
	private final TbDistritoFacadeLocal tbDistritoFacadeLocal;
	
	private ServicioListas servicioListas;
	
	@Autowired
	public ConsultaTipoCatastroDAO(TbManzanaFacadeLocal tbManzanaFacadeLocal,
		TbZonaFacadeLocal tbZonaFacadeLocal, TbViaFacadeLocal tbViaFacadeLocal,
		TbProvinciaFacadeLocal tbProvinciaFacadeLocal, TbDistritoFacadeLocal tbDistritoFacadeLocal) {
		this.tbManzanaFacadeLocal = tbManzanaFacadeLocal;
		this.tbZonaFacadeLocal = tbZonaFacadeLocal;
		this.tbViaFacadeLocal = tbViaFacadeLocal;
		this.tbProvinciaFacadeLocal = tbProvinciaFacadeLocal;
		this.tbDistritoFacadeLocal = tbDistritoFacadeLocal;
	}
	
	@Autowired
	public void setServicioListas(@Lazy ServicioListas servicioListas) {
		this.servicioListas = servicioListas;
	}

  
  @Override
  public List<TbManzana> buscarManzanas(Session s) {
    List<TbManzana> lista;
    lista = tbManzanaFacadeLocal.findAll(s);
    return lista;
  }

  @Override
  public List<TbManzana> buscarManzanasbyProviDistriSector(Session s, int provincia, int distrito,
      int sector) throws Exception {
    List<TbManzana> lista;
    lista = tbManzanaFacadeLocal.findManzanabyProviDistSector(s, provincia, distrito, sector);
    return lista;
  }

  @Override
  public TbZona buscarZona(Session s, int numZona) throws Exception {
    return tbZonaFacadeLocal.find(s, numZona);
  }

  @Override
  public TbVia buscarVia(Session s, int numVia) throws Exception {
    return tbViaFacadeLocal.find(s, numVia);
  }

  @Override
  public List<ca_TableBeanBinding_ManzanasBySectorComercial> buscarManzanasBySectorComercial(
      Session s, int idProvincia, int idDistrito, int idSectorComercial) {

    String sql = "SELECT * FROM sp_cat_getmanzanasbysectorcomercial(:prov, :dist, :sec)";

    List<Object[]> rows = s.createNativeQuery(sql, Object[].class).setParameter("prov", idProvincia)
        .setParameter("dist", idDistrito).setParameter("sec", idSectorComercial).getResultList();

    List<ca_TableBeanBinding_ManzanasBySectorComercial> lista = new ArrayList<>(rows.size());
    for (Object[] row : rows) {
      ca_TableBeanBinding_ManzanasBySectorComercial dto = new ca_TableBeanBinding_ManzanasBySectorComercial();

      dto.setIdManzana(row[0] != null ? ((Number) row[0]).intValue() : null);
      dto.setIdSectorComercial(row[1] != null ? ((Number) row[1]).intValue() : null);
      dto.setIdProvincia(row[2] != null ? ((Number) row[2]).intValue() : null);
      dto.setDescProvincia((String) row[3]);
      dto.setIdDistrito(row[4] != null ? ((Number) row[4]).intValue() : null);
      dto.setDescDistrito((String) row[5]);
      dto.setDescManzana((String) row[6]);
      dto.setDescSectorComercial((String) row[7]);

      lista.add(dto);
    }

    Collections.sort(lista);
    return lista;
  }

  @Override
  public List<ca_TableBeanBinding_ZonasByProvinciaDistrito> buscarZonasByProvinciaDistrito(
      Session s, int idProvincia, int idDistrito) {
    String sql = "SELECT * FROM sp_cat_getzonasbyprovinciadistrito(:prov, :dist)";

    List<Object[]> rows = s.createNativeQuery(sql, Object[].class).setParameter("prov", idProvincia)
        .setParameter("dist", idDistrito).getResultList();

    List<ca_TableBeanBinding_ZonasByProvinciaDistrito> lista = new ArrayList<>(rows.size());

    for (Object[] row : rows) {
      ca_TableBeanBinding_ZonasByProvinciaDistrito dto = new ca_TableBeanBinding_ZonasByProvinciaDistrito();

      dto.setNumZona(row[0] != null ? ((Number) row[0]).intValue() : null);
      dto.setIdProvincia(row[1] != null ? ((Number) row[1]).intValue() : null);
      dto.setIdDistrito(row[2] != null ? ((Number) row[2]).intValue() : null);
      dto.setIdZona(row[3] != null ? ((Number) row[3]).intValue() : null);
      dto.setIdTipoZona((String) row[4]);
      dto.setDescTipoZona((String) row[5]);
      dto.setDescZona((String) row[6]);
      dto.setHorarioAtencion((String) row[7]);
      dto.setDescProvincia((String) row[8]);
      dto.setDescDistrito((String) row[9]);
      dto.setNumSectorAgua(row[10] != null ? ((Number) row[10]).intValue() : null);
      dto.setIdSectorComercial(row[11] != null ? ((Number) row[11]).intValue() : null);
      dto.setNumSectorCalidadAgua(row[12] != null ? ((Number) row[12]).intValue() : null);
      dto.setHorasAbastecimiento(row[13] != null ? (BigDecimal) row[13] : null);
      dto.setDiasAbastecimiento(row[14] != null ? (BigDecimal) row[14] : null);
      dto.setPresionPromedioMca(row[15] != null ? (BigDecimal) row[15] : null);
      dto.setHorarioAtencion2((String) row[16]);

      lista.add(dto);
    }
    Collections.sort(lista);
    return lista;
  }

  @Override
  public List<ca_TableBeanBinding_ViasByProvinciaDistrito> buscarViasByProvinciaDistrito(Session s,
      int idProvincia, int idDistrito) {
    String sql =
        "SELECT * FROM sp_cat_getviasbyprovinciadistrito(:prov, :dist)";

    List<Object[]> rows = s.createNativeQuery(sql, Object[].class)
        .setParameter("prov", idProvincia)
        .setParameter("dist", idDistrito)
        .getResultList();

    List<ca_TableBeanBinding_ViasByProvinciaDistrito> lista =
        new ArrayList<>(rows.size());

    for (Object[] row : rows) {
      ca_TableBeanBinding_ViasByProvinciaDistrito dto =
          new ca_TableBeanBinding_ViasByProvinciaDistrito();

      dto.setNumVia(row[0] != null ? ((Number) row[0]).intValue() : null);
      dto.setIdProvincia(row[1] != null ? ((Number) row[1]).intValue() : null);
      dto.setIdDistrito(row[2] != null ? ((Number) row[2]).intValue() : null);
      dto.setIdTipoVia((String) row[3]);
      dto.setDescVia((String) row[4]);
      dto.setIdVia(row[5] != null ? ((Number) row[5]).intValue() : null);
      dto.setDescProvincia((String) row[6]);
      dto.setDescDistrito((String) row[7]);

      lista.add(dto);
    }
    Collections.sort(lista);
    return lista;
  }

  @Override
  public List<TO_ProyectoConexiones> obtenerProyectoConexionesByProvinciaDistrito(Session s,
      int idProvincia, int idDistrito) throws Exception {
    String hql = """
        from TbProyectoConexiones pc
        where pc.idProvincia = :prov and pc.idDistrito = :dist
        order by pc.idCorrProyectoConexiones
        """;
    List<TbProyectoConexiones> listaProyectos = s.createQuery(hql, TbProyectoConexiones.class)
        .setParameter("prov", idProvincia)
        .setParameter("dist", idDistrito)
        .getResultList();
    List<TO_ProyectoConexiones> lista = new ArrayList<>(listaProyectos.size());
    for (TbProyectoConexiones pc : listaProyectos) {
      TO_ProyectoConexiones topc = new TO_ProyectoConexiones();

      topc.setIdCorrProyectoConexiones(pc.getIdCorrProyectoConexiones());
      topc.setNombreProyecto(pc.getNombreProyecto());
      topc.setDescServicio(
          Parametro.getTipoServicio(pc.getIdTipoServicioT())
              .getDescripcion()
      );

      TbProvincia prov = tbProvinciaFacadeLocal.find(s, pc.getIdProvincia());
      topc.setDescProvincia(
          prov != null ? prov.getDescripcionProvincia() : null
      );
      TbDistritoPK distPk = new TbDistritoPK(pc.getIdProvincia(), pc.getIdDistrito());
      TbDistrito dist = tbDistritoFacadeLocal.find(s, distPk);
      topc.setDescDistrito(
          dist != null ? dist.getDescripcionDistrito() : null
      );
      topc.setIdTipoServicioT(pc.getIdTipoServicioT());
      topc.setIdOrigenConexionFisicaT(pc.getIdOrigenConexionFisicaT());
      topc.setDescOrigenConexionFisicaT(
          Parametro.getOrigenConexionFisica(pc.getIdOrigenConexionFisicaT())
              .getDescripcion()
      );
      lista.add(topc);
    }
    return lista;
  }

  @Override
  public TbProyectoConexiones obtenerProyectoConexionesById(Session s, Long idProyectoConexion)
      throws Exception {

    if (idProyectoConexion == null) {
      return null;
    }

    List<TbProyectoConexiones> resultados = s.createQuery(
            "from TbProyectoConexiones pc " +
                "where pc.idCorrProyectoConexiones = :id",
            TbProyectoConexiones.class)
        .setParameter("id", idProyectoConexion)
        .getResultList();

    return resultados.isEmpty()
        ? null
        : resultados.getFirst();
  }

  @Override
  public TO_BeneficiarioProyectoConexiones obtenerDatosBeneficiarioProyectoConexiones(Session s,
      Long numPredio) throws Exception {
    TO_BeneficiarioProyectoConexiones tobpc = null;
    TbPredio tbPredio = s.createQuery(
            "from TbPredio p where p.numPredio = :numPredio", TbPredio.class)
        .setParameter("numPredio", numPredio)
        .uniqueResult();
    if (tbPredio != null) {
      TbPredioTitular tbPredioTitular = tbPredio.getTbPredioTitular();
      if (tbPredioTitular != null) {
        TO_Direccion todir = null;
        TbPredioDireccion tbPredioDireccion = tbPredio.getTbPredioDireccion();
        if (tbPredioDireccion != null) {
          todir = new TO_Direccion();
          TbZona tbZona = tbPredioDireccion.getTbZona();
          TbVia tbVia = tbPredioDireccion.getTbVia();
          todir.setIdProvincia(tbPredioDireccion.getIdProvincia());
          todir.setDescProvincia(
              servicioListas.buscarProvincia(tbPredioDireccion.getIdProvincia())
                  .getDescripcionProvincia());
          todir.setIdDistrito(tbPredioDireccion.getIdDistrito());
          todir.setDescDistrito(servicioListas.buscarDistrito(tbPredioDireccion.getIdProvincia(),
              tbPredioDireccion.getIdDistrito()).getDescripcionDistrito());
          todir.setNumZona(tbZona.getNumZona());
          todir.setTipoZona(ServicioListas.obtenerTbObjetoTipo(servicioListas.getListaTipoZonas(),
              tbZona.getIdTipoZonaT()).getAbreviatura());
          todir.setDescZona(tbZona.getDescripcionZona());
          todir.setNumVia(tbVia.getNumVia());
          todir.setTipoVia(ServicioListas.obtenerTbObjetoTipo(servicioListas.getListaTipoVia(),
              tbVia.getIdTipoViaT()).getAbreviatura());
          todir.setDescVia(tbVia.getDescripcionVia());
          todir.setNumero(tbPredioDireccion.getNumero());
          todir.setManzana(tbPredioDireccion.getManzana());
          todir.setLote(tbPredioDireccion.getLote());
          todir.setReferencia(tbPredioDireccion.getReferencia());
          todir.setDireccionCompleta(tbPredio.getDireccionPredioConjunta());
        }
        tobpc = new TO_BeneficiarioProyectoConexiones();
        tobpc.setApellidoPaterno(tbPredioTitular.getApellidoPaterno());
        tobpc.setApellidoMaterno(tbPredioTitular.getApellidoMaterno());
        tobpc.setNombres(
            Parametro.IdTipoDocumentoT_RUC.compare(tbPredioTitular.getIdTipoDocumentoT())
                ? Funciones.getNombreCompletoApellidosNombre(tbPredioTitular.getApellidoPaterno(),
                tbPredioTitular.getApellidoMaterno(), tbPredioTitular.getNombre())
                : tbPredioTitular.getNombre());
        tobpc.setIdTipoDocumentoT(tbPredioTitular.getIdTipoDocumentoT());
        tobpc.setNumDocumento(tbPredioTitular.getIdCliente());
        tobpc.setToDireccion(todir);
      }
    }
    return tobpc;
  }

  @Override
  public List<TO_ProyectoConexiones> obtenerProyectoConexionesDeBeneficiario(Session s,
      String idTipoDocumentoT, String numDocumento, Integer idProvincia, Integer idDistrito)
      throws Exception {
    List<TO_ProyectoConexiones> listaProyectos = new ArrayList<>();
    String hql = "FROM TbPredioTitular t WHERE t.idTipoDocumentoT = :idTipo AND t.idCliente = :numDoc";
    List<TbPredioTitular> listTbPredioTitular = s.createQuery(hql, TbPredioTitular.class)
        .setParameter("idTipo", idTipoDocumentoT)
        .setParameter("numDoc", numDocumento)
        .getResultList();
    if (listTbPredioTitular != null && !listTbPredioTitular.isEmpty()) {
      for (TbPredioTitular tbPredioTitular : listTbPredioTitular) {
        if (tbPredioTitular != null) {
          TbPredio tbPredio = tbPredioTitular.getTbPredio();
          if (tbPredio != null) {
            TbProyectoConexiones tbProyectoCoagua = tbPredio.getTbProyectoConexionesAgua();
            TbProyectoConexiones tbProyectoCodesa = tbPredio.getTbProyectoConexionesDesague();
            boolean agregarSoloUno = false;
            if (tbProyectoCoagua != null && tbProyectoCodesa != null) {
              if (tbProyectoCoagua.equals(tbProyectoCodesa)) {
                agregarSoloUno = true;
              }
            }
            if (tbProyectoCoagua != null && tbProyectoCoagua.getIdProvincia().equals(idProvincia)
                && tbProyectoCoagua.getIdDistrito().equals(idDistrito)) {
              TO_ProyectoConexiones topc = Utiles_Convert_Entidad_TO.convierteTbProyectoConexionesATO(
                  tbProyectoCoagua);
              topc.setNumPredio(tbPredio.getNumPredio());
              listaProyectos.add(topc);
            }
            if (!agregarSoloUno) {
              if (tbProyectoCodesa != null && tbProyectoCodesa.getIdProvincia()
                  .equals(idProvincia) && tbProyectoCodesa.getIdDistrito().equals(idDistrito)) {
                TO_ProyectoConexiones topc = Utiles_Convert_Entidad_TO.convierteTbProyectoConexionesATO(
                    tbProyectoCodesa);
                topc.setNumPredio(tbPredio.getNumPredio());
                listaProyectos.add(topc);
              }
            }
          }
        }
      }
    }
    return listaProyectos;
  }
}
