package facturacion.dao;

import comercial.dao.entity.TbAmbitoTarifarioCategoriaFacadeLocal;
import comercial.dao.entity.TbAmbitoTarifarioCategoriaVolumenMinimoFacadeLocal;
import comercial.dao.entity.TbAmbitoTarifarioFacadeLocal;
import comercial.dao.entity.TbCategoriaFacadeLocal;
import comercial.dao.entity.TbConceptosFacadeLocal;
import comercial.dao.entity.TbDistritoAmbitoTarifarioFacadeLocal;
import comercial.dao.entity.TbParametrosFacadeLocal;
import comercial.entity.TbAfiliadoPagoProgramadoVisanet;
import comercial.entity.TbAmbitoTarifario;
import comercial.entity.TbAmbitoTarifarioCategoria;
import comercial.entity.TbAmbitoTarifarioCategoriaVolumenMinimo;
import comercial.entity.TbAmbitoTarifarioCategoriaVolumenesAsignados;
import comercial.entity.TbAmbitoTarifarioTarifa;
import comercial.entity.TbAsientosInterface;
import comercial.entity.TbBanco;
import comercial.entity.TbBancoEmpresa;
import comercial.entity.TbBancoEmpresaCuentaCorriente;
import comercial.entity.TbCargosSuministro;
import comercial.entity.TbCargosSuministroAnulados;
import comercial.entity.TbCategoria;
import comercial.entity.TbConceptos;
import comercial.entity.TbCodigoQrVisanet;
import comercial.entity.TbDatosConexionPagoProgramado;
import comercial.entity.TbDatosConexionQr;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoAmbitoTarifario;
import comercial.entity.TbParametros;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPeriodoEstadoDistrito;
import comercial.entity.TbPeticionCodigoQr;
import comercial.helper.Parametro;
import exceptions.ExceptionAdministrarTablas;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.VisanetUtil;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import javax.sql.DataSource;
import net.sf.json.JSONObject;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.IOUtils;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.hibernate.transform.Transformers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Repository;
import pojo.AmbitoTarifarioCategoriaVolumenesAsignados_TO;
import pojo.ImporteGeneradosConsumoCategoria;
import pojo.ImporteGeneradosSuministro;
import pojo.QrReciboFacturacion;
import seguridad.servicios.ServicioUsuario;
import to.ResponseAfiliaciacionVisanet;
import to.ResponseQRVisa;
import to.TO_AfiliacionVisanet;
import to.TO_AmbitoTarifario;
import to.TO_AmbitoTarifarioCategoria;
import to.TO_AmbitoTarifarioCategoriaVolumenesAsignados;
import to.TO_AmbitoTarifarioTarifa;

@Repository("administrarTablasDAOFacturacion")
public class AdministrarTablasDAO implements AdministrarTablasDAOLocal {

    private static Logger verlog = LoggerFactory.getLogger(AdministrarTablasDAO.class);
    
    private String directorio_tmp;
    private Transaction transaccion;
    private DataSourceTransactionManager traComercial;
    private DataSource dsComercial;
    
    @Autowired
    private TbDistritoAmbitoTarifarioFacadeLocal tbDistritoAmbitoTarifarioFacadeLocal;
    @Autowired
    private TbParametrosFacadeLocal tbParametrosFacadeLocal;
    @Autowired
    private TbConceptosFacadeLocal tbConceptosFacadeLocal;
    @Autowired
    private TbAmbitoTarifarioCategoriaVolumenMinimoFacadeLocal tbAmbitoTarifarioCategoriaVolumenMinimoFacadeLocal;
    @Autowired
    private TbCategoriaFacadeLocal tbCategoriaFacadeLocal;
    @Autowired
    private TbAmbitoTarifarioFacadeLocal tbAmbitoTarifarioFacadeLocal;
    @Autowired
    private TbAmbitoTarifarioCategoriaFacadeLocal tbAmbitoTarifarioCategoriaFacadeLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;

    public void setDirectorio_tmp(String directorio_tmp) {
        this.directorio_tmp = directorio_tmp;
    }

    public TbParametrosFacadeLocal getTbParametrosFacadeLocal() {
        return tbParametrosFacadeLocal;
    }

    public void setTbConceptosFacadeLocal(TbConceptosFacadeLocal tbConceptosFacadeLocal) {
        this.tbConceptosFacadeLocal = tbConceptosFacadeLocal;
    }

    public TbConceptosFacadeLocal getTbConceptosFacadeLocal() {
        return tbConceptosFacadeLocal;
    }

    public void setTbParametrosFacadeLocal(TbParametrosFacadeLocal tbParametrosFacadeLocal) {
        this.tbParametrosFacadeLocal = tbParametrosFacadeLocal;
    }

    public void setTbDistritoAmbitoTarifarioFacadeLocal(TbDistritoAmbitoTarifarioFacadeLocal tbDistritoAmbitoTarifarioFacadeLocal) {
        this.tbDistritoAmbitoTarifarioFacadeLocal = tbDistritoAmbitoTarifarioFacadeLocal;
    }

    public TbDistritoAmbitoTarifarioFacadeLocal getTbDistritoAmbitoTarifarioFacadeLocal() {
        return tbDistritoAmbitoTarifarioFacadeLocal;
    }

    public TbAmbitoTarifarioCategoriaVolumenMinimoFacadeLocal getTbAmbitoTarifarioCategoriaVolumenMinimoFacadeLocal() {
        return tbAmbitoTarifarioCategoriaVolumenMinimoFacadeLocal;
    }

    public void setTbAmbitoTarifarioCategoriaVolumenMinimoFacadeLocal(TbAmbitoTarifarioCategoriaVolumenMinimoFacadeLocal tbAmbitoTarifarioCategoriaVolumenMinimoFacadeLocal) {
        this.tbAmbitoTarifarioCategoriaVolumenMinimoFacadeLocal = tbAmbitoTarifarioCategoriaVolumenMinimoFacadeLocal;
    }

    public DataSource getDsComercial() {
        return dsComercial;
    }

    public void setDsComercial(DataSource dsComercial) {
        this.dsComercial = dsComercial;
    }

    public DataSourceTransactionManager getTraComercial() {
        return traComercial;
    }

    public void setTraComercial(DataSourceTransactionManager traComercial) {
        this.traComercial = traComercial;
        dsComercial = traComercial.getDataSource();
    }

    public Transaction getTransaccion() {
        return transaccion;
    }

    public void setTransaccion(Transaction transaccion) {
        this.transaccion = transaccion;
    }

    public TbCategoriaFacadeLocal getTbCategoriaFacadeLocal() {
        return tbCategoriaFacadeLocal;
    }

    public void setTbCategoriaFacadeLocal(TbCategoriaFacadeLocal tbCategoriaFacadeLocal) {
        this.tbCategoriaFacadeLocal = tbCategoriaFacadeLocal;
    }

    public boolean existeVolAsigEnAmbitoCategoria(Session s, long idAmbitoTarifarioCategoria, int volumenAsignado) throws RuntimeException {
        boolean existe = false;
        TbAmbitoTarifarioCategoriaVolumenesAsignados tbAmbitoTarifarioCategoriaVolumenesAsignados;
        
        String hql = """
		    		from TbAmbitoTarifarioCategoriaVolumenesAsignados 
		    		where tbAmbitoTarifarioCategoria.idAmbitoTarifarioCategoria = :idAmbitoTarifarioCategoria and volumenAsignado = :volumenAsignado
				""";
        
        Query query = s.createQuery(hql)
        	.setParameter(0, idAmbitoTarifarioCategoria)
        	.setParameter(1, volumenAsignado);
        
        if (query != null) {
            if (!query.list().isEmpty()) {
                existe = true;
            }
        }
        return existe;
    }

    @Override
    public boolean eliminarCategoria(Session s, long idCategoria) throws Exception {
        boolean ban = false;
        return ban;
    }

    @Override
    public List<TbCategoria> obtenerTodasCategoria(Session s) {
        List<TbCategoria> listTbCategoria = null;
        
        String hql = """
				from TbCategoria 
				inner join fetch tbCategoria.tbCategoriaVolumenMinimo
				where habilitado = true
				order by idCorrCategoria
				""";
        
        listTbCategoria = s.createQuery(hql, TbCategoria.class).list();
        
        return listTbCategoria;
    }

    @Override
    public TbCategoria buscarTbCategoria(Session s, long categoria) throws RuntimeException {
        TbCategoria tbCategoria = null;
        String hql = """
    		from TbCategoria 
    		where idCorrCategoria = :idCorrCategoria 
    		and habilitado = true
		""";
        
        tbCategoria = (TbCategoria) s.createQuery(hql, TbCategoria.class)
    		.setParameter("idCorrCategoria", categoria)
    		.uniqueResult();
        
        return tbCategoria;
    }

    @Override
    public boolean buscarCategoriaPorDescripcion(Session s, String descripcion) throws Exception {
        return tbCategoriaFacadeLocal.buscarCategoriaPorDescripcion(s, descripcion);
    }

    @Override
    public TbAmbitoTarifario buscarAmbitoTarifario(Session s, long idAmbitoTarifario) throws RuntimeException {
        TbAmbitoTarifario tbAmbitoTarifario = null;
        
        String hql = """
        	from TbAmbitoTarifario	
    		where idAmbitoTarifario = :idAmbitoTarifario
			and habilitado = true
		""";

        tbAmbitoTarifario = (TbAmbitoTarifario) s.createQuery(hql, TbAmbitoTarifario.class)
    		.setParameter("idAmbitoTarifario", idAmbitoTarifario)
    		.uniqueResult();
        
        return tbAmbitoTarifario;
    }

    @Override
    public List<TbAmbitoTarifario> obtenerTodosAmbitosTarifarios(Session s) throws RuntimeException {
        List<TbAmbitoTarifario> listTbAmbitoTarifario = null;
        
        String hql = """
    		from TbAmbitoTarifario 
    		where habilitado = :habilitado 
    		Order by idAmbitoTarifario ASC	
		""";
        
        listTbAmbitoTarifario = s.createQuery(hql, TbAmbitoTarifario.class)
    		.setParameter("habilitado", true)
    		.list();
        
        return listTbAmbitoTarifario;
    }

    @Override
    public List<TbAmbitoTarifarioCategoria> buscarAmbTarifarioCatPorAmbTarifario(Session s, long idAmbitoTarifario) throws Exception {
        List<TbAmbitoTarifarioCategoria> listTbAmbitoTarifarioCategoria = null;
        try {
        	
        	String hql = """
				from TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria
				inner join fetch tbAmbitoTarifarioCategoria.tbCategoria
				where tbAmbitoTarifarioCategoria.tbAmbitoTarifario.idAmbitoTarifario = :tbAmbitoTarifario.idAmbitoTarifario
				and tbAmbitoTarifarioCategoria.habilitado = true
				order by tbAmbitoTarifarioCategoria.ambitoTarifarioCategoria ASC
			""";
        	
            listTbAmbitoTarifarioCategoria = s.createQuery(hql, TbAmbitoTarifarioCategoria.class)
        		.setParameter("tbAmbitoTarifario.idAmbitoTarifario", idAmbitoTarifario)
        		.list();
            
        } catch (Exception ex) {
            throw ex;
        }

        return listTbAmbitoTarifarioCategoria;
    }

    @Override
    public TbAmbitoTarifarioCategoria buscarAmbitoTarifarioCategoria(Session s, long idAmbitoTarifarioCategoria) throws RuntimeException {
        TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria = null;
        tbAmbitoTarifarioCategoria = (TbAmbitoTarifarioCategoria) tbAmbitoTarifarioCategoriaFacadeLocal.find(s, idAmbitoTarifarioCategoria);
        return tbAmbitoTarifarioCategoria;
    }

    @Override
    public TbAmbitoTarifarioTarifa buscarAmbTarifarioTarifa(Session s, long idAmbitoTarifarioTarifa) throws RuntimeException {
        TbAmbitoTarifarioTarifa tbAmbitoTarifarioTarifa = null;
        
        String hql = """
			from TbAmbitoTarifarioTarifa tbAmbitoTarifarioTarifa
			inner join fetch tbAmbitoTarifarioTarifa.tbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria
			where tbAmbitoTarifarioTarifa.idCorrAmbitoTarifarioTarifa = :idCorrAmbitoTarifarioTarifa
			and tbAmbitoTarifarioTarifa.tbAmbitoTarifarioCategoria.habilitado = true
			Order by tbAmbitoTarifarioTarifa.idCorrAmbitoTarifarioTarifa ASC
		""";
        
        tbAmbitoTarifarioTarifa = (TbAmbitoTarifarioTarifa) s.createQuery(hql, TbAmbitoTarifarioTarifa.class)
    		.setParameter("idCorrAmbitoTarifarioTarifa", idAmbitoTarifarioTarifa)
    		.uniqueResult();
        
        return tbAmbitoTarifarioTarifa;
    }

    @Override
    public List<TbAmbitoTarifarioTarifa> buscarAmbTarifarioTarifPorAmbTarifarioCat(Session s, long idAmbitoTarifarioCat) throws Exception {
        List<TbAmbitoTarifarioTarifa> listTbAmbitoTarifarioTarifa = null;
        
        String hql = """
        	from TbAmbitoTarifarioTarifa tbAmbitoTarifarioTarifa 
			inner join fetch tbAmbitoTarifarioTarifa.tbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria
			where tbAmbitoTarifarioTarifa.tbAmbitoTarifarioCategoria.ambitoTarifarioCategoria = :tbAmbitoTarifarioCategoria.ambitoTarifarioCategoria
			and tbAmbitoTarifarioTarifa.tbAmbitoTarifarioCategoria.habilitado = true
			and tbAmbitoTarifarioTarifa.habilitado = true
			order by tbAmbitoTarifarioTarifa.idCorrAmbitoTarifarioTarifa ASC
			""";
        
        listTbAmbitoTarifarioTarifa = s.createQuery(hql, TbAmbitoTarifarioTarifa.class)
    		.setParameter("tbAmbitoTarifarioCategoria.ambitoTarifarioCategoria", idAmbitoTarifarioCat)
    		.list();
        
        return listTbAmbitoTarifarioTarifa;
    }

    @Override
    public boolean guardarActualizarAmbitoTarifario(Session s, TO_AmbitoTarifario to_AmbitoTarifario, boolean isNuevo) throws Exception {
        boolean ban = false;
        try {

            transaccion = s.beginTransaction();
            transaccion.begin();
            if (!isNuevo) {
                TbAmbitoTarifario tbAmbitoTarifario = (TbAmbitoTarifario) s.get(TbAmbitoTarifario.class, (Serializable) to_AmbitoTarifario.getIdAmbitoTarifario());
                if (tbAmbitoTarifario == null) {
                    throw new ExceptionAdministrarTablas("&Aacute;MBITO TARIFARIO NO ENCONTRADO");
                }
                if (tbAmbitoTarifario.getHabilitado()) {
                    throw new ExceptionAdministrarTablas("&Aacute;MBITO TARIFARIO SE ENCUENTRA DESHABILITADO");
                }
                tbAmbitoTarifario.setHabilitado(true);
                tbAmbitoTarifario.setCargoFijo(new BigDecimal(to_AmbitoTarifario.getCargoFijo()));
                s.merge(tbAmbitoTarifario);
                s.flush();
                ban = true;
            } else {
                TbAmbitoTarifario tbAmbitoTarifario = new TbAmbitoTarifario();
                tbAmbitoTarifario.setDescripcion("SIN ASIGNAR");
                tbAmbitoTarifario.setHabilitado(true);
                tbAmbitoTarifario.setCargoFijo(new BigDecimal(to_AmbitoTarifario.getCargoFijo()));
                s.persist(tbAmbitoTarifario);
                s.flush();
                ban = true;
                to_AmbitoTarifario.setIdAmbitoTarifario(tbAmbitoTarifario.getIdAmbitoTarifario());
            }
            transaccion.commit();
            s.clear();
        } catch (Exception ex) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw ex;
        }

        return ban;
    }

    @Override
    public void actualizarAmbitoTarifarioCategoria(Session s, TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria, List<TO_AmbitoTarifarioTarifa> listTO_AmbitoTarifarioTarifa, List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> listVolumenAsignados, int volumenMinimo) throws RuntimeException {
        try {
            transaccion = s.beginTransaction();
            transaccion.begin();
            s.merge(tbAmbitoTarifarioCategoria);
            TbAmbitoTarifarioCategoriaVolumenMinimo tbAmbitoTarifarioCategoriaVolumenMinimo = tbAmbitoTarifarioCategoria.getTbAmbitoTarifarioCategoriaVolumenMinimo();
            if (tbAmbitoTarifarioCategoriaVolumenMinimo == null) {
                tbAmbitoTarifarioCategoriaVolumenMinimo = new TbAmbitoTarifarioCategoriaVolumenMinimo();
                tbAmbitoTarifarioCategoriaVolumenMinimo.setTbAmbitoTarifarioCategoria(tbAmbitoTarifarioCategoria);
                tbAmbitoTarifarioCategoriaVolumenMinimo.setIdAmbitoTarifarioCategoria(tbAmbitoTarifarioCategoria.getIdAmbitoTarifarioCategoria());
                s.persist(tbAmbitoTarifarioCategoriaVolumenMinimo);
            } else {
                tbAmbitoTarifarioCategoriaVolumenMinimo.setVolumenMinimo(volumenMinimo);
                s.merge(tbAmbitoTarifarioCategoriaVolumenMinimo);
            }
            tbAmbitoTarifarioCategoria.setTbAmbitoTarifarioCategoriaVolumenMinimo(tbAmbitoTarifarioCategoriaVolumenMinimo);
            s.merge(tbAmbitoTarifarioCategoria);
            s.flush();
            ejecutarOperacionesCatVolAsig(s, tbAmbitoTarifarioCategoria, listVolumenAsignados);
            ejecutarOperacionesAmbitoTarifarioTarifa(s, tbAmbitoTarifarioCategoria, listTO_AmbitoTarifarioTarifa);
            transaccion.commit();
            s.clear();
        } catch (RuntimeException ex) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw ex;
        }
    }

    @Override
    public void guardarAmbitoTarifarioCategoria(Session s, TO_AmbitoTarifarioCategoria to_AmbitoTarifarioCategoria, List<TO_AmbitoTarifarioTarifa> listTO_AmbitoTarifarioTarifa, List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> listVolumenAsignados, int volumenMinimo) throws RuntimeException {
        try {
            transaccion = s.beginTransaction();
            transaccion.begin();
            TbAmbitoTarifario tbAmbitoTarifario = (TbAmbitoTarifario) s.get(TbAmbitoTarifario.class, (Serializable) to_AmbitoTarifarioCategoria.getIdAmbitoTarifario());
            if (tbAmbitoTarifario == null) {
                throw new ExceptionAdministrarTablas("&Aacute;MBITO TARIFARIO  NO ENCONTRADO");
            }
            TbCategoria tbCategoria = (TbCategoria) s.get(TbCategoria.class, (Serializable) to_AmbitoTarifarioCategoria.getIdCategoria());
            if (tbCategoria == null) {
                throw new ExceptionAdministrarTablas("CATEGOR&Iacute;A NO ENCONTRADA");
            }

            if (exiteCatEnAmbitoTarifario(s, tbAmbitoTarifario.getIdAmbitoTarifario(), tbCategoria.getIdCorrCategoria())) {
                throw new ExceptionAdministrarTablas("LA CATEGOR&Iacute;A YA SE ENCUENTRA ASIGNADA AL AMBITO TARIFARIO");
            }
            TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria = new TbAmbitoTarifarioCategoria();
            tbAmbitoTarifarioCategoria.setHabilitado(true);
            tbAmbitoTarifarioCategoria.setTbAmbitoTarifario(tbAmbitoTarifario);
            tbAmbitoTarifarioCategoria.setTbCategoria(tbCategoria);
            s.persist(tbAmbitoTarifarioCategoria);
            s.flush();
            TbAmbitoTarifarioCategoriaVolumenMinimo tbAmbitoTarifarioCategoriaVolumenMinimo = new TbAmbitoTarifarioCategoriaVolumenMinimo();
            tbAmbitoTarifarioCategoriaVolumenMinimo.setTbAmbitoTarifarioCategoria(tbAmbitoTarifarioCategoria);
            tbAmbitoTarifarioCategoriaVolumenMinimo.setIdAmbitoTarifarioCategoria(tbAmbitoTarifarioCategoria.getIdAmbitoTarifarioCategoria());
            tbAmbitoTarifarioCategoriaVolumenMinimo.setVolumenMinimo(volumenMinimo);
            s.persist(tbAmbitoTarifarioCategoriaVolumenMinimo);
            s.flush();
            tbAmbitoTarifarioCategoria.setTbAmbitoTarifarioCategoriaVolumenMinimo(tbAmbitoTarifarioCategoriaVolumenMinimo);
            s.merge(tbAmbitoTarifarioCategoria);
            s.flush();
            ejecutarOperacionesAmbitoTarifarioTarifa(s, tbAmbitoTarifarioCategoria, listTO_AmbitoTarifarioTarifa);
            ejecutarOperacionesCatVolAsig(s, tbAmbitoTarifarioCategoria, listVolumenAsignados);
            to_AmbitoTarifarioCategoria.setAmbitoTarifarioCategoria(tbAmbitoTarifarioCategoria.getIdAmbitoTarifarioCategoria());
            transaccion.commit();
            s.clear();
        } catch (RuntimeException ex) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw ex;
        }
    }

    private boolean existeAmbitoTarifarioTarifa(Long idCorrAmbitoTarifarioTarifa, List<TO_AmbitoTarifarioTarifa> listTO_AmbitoTarifarioTarifa) {
        boolean existe = false;
        for (TO_AmbitoTarifarioTarifa nueva : listTO_AmbitoTarifarioTarifa) {
            if (idCorrAmbitoTarifarioTarifa == nueva.getIdAmbitoTarifarioTarifa()) {
                existe = true;
                break;
            }
        }
        return existe;
    }

    private boolean esNuevoAmbitoTarifarioTarifa(TO_AmbitoTarifarioTarifa ambitoTarifarioTarifa) {
        if (ambitoTarifarioTarifa.getIdAmbitoTarifarioTarifa() > 1000000) {
            return true;
        }
        return false;
    }

    private boolean esModificadaAmbitoTarifarioTarifa(Session s, TO_AmbitoTarifarioTarifa ambitoTarifarioTarifa, TbAmbitoTarifarioTarifa original) {
        boolean banderaModificado = false;
        if (!ambitoTarifarioTarifa.getIdTipoServicio().equals(original.getIdTipoServicioT()) || ambitoTarifarioTarifa.getRangoMax() != original.getRangoMax() || ambitoTarifarioTarifa.getRangoMin() != original.getRangoMin() || ambitoTarifarioTarifa.getTarifa() != original.getTarifa().doubleValue()) {
            banderaModificado = true;
        }
        return banderaModificado;
    }

    private void ejecutarOperacionesAmbitoTarifarioTarifa(Session s, TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria, List<TO_AmbitoTarifarioTarifa> listTO_AmbitoTarifarioTarifa) throws RuntimeException {
        List<TbAmbitoTarifarioTarifa> nuevos = new ArrayList<TbAmbitoTarifarioTarifa>(1);
        List<TbAmbitoTarifarioTarifa> modificados = new ArrayList<TbAmbitoTarifarioTarifa>(1);
        List<TbAmbitoTarifarioTarifa> eliminados = new ArrayList<TbAmbitoTarifarioTarifa>(1);

        Collection<TbAmbitoTarifarioTarifa> originales = tbAmbitoTarifarioCategoria.getTbAmbitoTarifarioTarifaCollection();
        if (originales != null) {
            for (TbAmbitoTarifarioTarifa original : originales) {
                if (!existeAmbitoTarifarioTarifa(original.getIdCorrAmbitoTarifarioTarifa(), listTO_AmbitoTarifarioTarifa)) {
                    eliminados.add(original);
                    continue;
                }
            }
        }
        for (TO_AmbitoTarifarioTarifa ambitoTarifarioTarifa : listTO_AmbitoTarifarioTarifa) {
            if (esNuevoAmbitoTarifarioTarifa(ambitoTarifarioTarifa)) {
                TbAmbitoTarifarioTarifa nuevo = new TbAmbitoTarifarioTarifa();
                nuevo.setIdCorrAmbitoTarifarioTarifa(null);
                nuevo.setIdTipoServicioT(ambitoTarifarioTarifa.getIdTipoServicio());
                nuevo.setRangoMax(ambitoTarifarioTarifa.getRangoMax());
                nuevo.setRangoMin(ambitoTarifarioTarifa.getRangoMin());
                nuevo.setTbAmbitoTarifarioCategoria(tbAmbitoTarifarioCategoria);
                nuevo.setTarifa(BigDecimal.valueOf(ambitoTarifarioTarifa.getTarifa()));
                nuevos.add(nuevo);
                continue;
            }
            if (originales != null) {
                for (TbAmbitoTarifarioTarifa original : originales) {
                    if (original.getIdCorrAmbitoTarifarioTarifa() == ambitoTarifarioTarifa.getIdAmbitoTarifarioTarifa()) {
                        if (esModificadaAmbitoTarifarioTarifa(s, ambitoTarifarioTarifa, original)) {
                            original.setIdTipoServicioT(ambitoTarifarioTarifa.getIdTipoServicio());
                            original.setRangoMax(ambitoTarifarioTarifa.getRangoMax());
                            original.setRangoMin(ambitoTarifarioTarifa.getRangoMin());
                            original.setTarifa(BigDecimal.valueOf(ambitoTarifarioTarifa.getTarifa()));
                            modificados.add(original);
                        }
                        continue;
                    }
                }
            }
        }

        int o = (originales != null) ? originales.size() : 0;

        if (listTO_AmbitoTarifarioTarifa.size() != (o + nuevos.size() - eliminados.size())) {
            throw new ExceptionAdministrarTablas("VERIFICAR TARIFAS, SE RECOMIENDA DESHACER SUS CAMBIOS");
        }

        for (TbAmbitoTarifarioTarifa ambitoTarifarioTarifa : eliminados) {
            s.remove(ambitoTarifarioTarifa);
            originales.remove(ambitoTarifarioTarifa);
            s.flush();
        }

        for (TbAmbitoTarifarioTarifa ambitoTarifarioTarifa : modificados) {
            s.merge(ambitoTarifarioTarifa);
            s.flush();
        }

        for (TbAmbitoTarifarioTarifa ambitoTarifarioTarifa : nuevos) {
            s.persist(ambitoTarifarioTarifa);
            s.flush();
        }

    }

    private boolean existeAmbitoTarifarioCategoriaVolumenesAsignados(long idCatVolAsig, final List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> listaNueva) {
        boolean existe = false;
        for (TO_AmbitoTarifarioCategoriaVolumenesAsignados nueva : listaNueva) {
            if (idCatVolAsig == nueva.getIdCorrCategoriaVolumenAsignado()) {
                existe = true;
                break;
            }
        }
        return existe;
    }

    private boolean esNuevoAmbitoTarifarioCategoriaVolumenesAsignados(TO_AmbitoTarifarioCategoriaVolumenesAsignados tO_AmbitoTarifarioCategoriaVolumenesAsignados) {
        if (tO_AmbitoTarifarioCategoriaVolumenesAsignados.getIdCorrCategoriaVolumenAsignado() > 1000000) {
            return true;
        }
        return false;
    }

    private boolean esModificadaAmbitoTarifarioCategoriaVolumenesAsignados(Session s, TO_AmbitoTarifarioCategoriaVolumenesAsignados asignado, TbAmbitoTarifarioCategoriaVolumenesAsignados original) throws RuntimeException {
        boolean banderaModificado = false;
        if (original.getIdCorrCategoriaVolumenAsignado() == asignado.getIdCorrCategoriaVolumenAsignado()) {
            if ((original.getVolumenAsignado() != asignado.getVolumenAsignado()) || (original.isPmo() != asignado.isPmo())) {
                banderaModificado = true;
            }
        }
        return banderaModificado;
    }

    public void ejecutarOperacionesCatVolAsig(Session s, TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria, List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> listTO_CategoriaVolAsig) throws RuntimeException {
        List<TbAmbitoTarifarioCategoriaVolumenesAsignados> nuevos = new ArrayList<TbAmbitoTarifarioCategoriaVolumenesAsignados>(1);
        List<TbAmbitoTarifarioCategoriaVolumenesAsignados> modificados = new ArrayList<TbAmbitoTarifarioCategoriaVolumenesAsignados>(1);
        List<TbAmbitoTarifarioCategoriaVolumenesAsignados> eliminados = new ArrayList<TbAmbitoTarifarioCategoriaVolumenesAsignados>(1);

        Collection<TbAmbitoTarifarioCategoriaVolumenesAsignados> originales = tbAmbitoTarifarioCategoria.getTbAmbitoTarifarioCategoriaVolumenesAsignadosCollection();
        if (originales != null) {
            List<TbAmbitoTarifarioCategoriaVolumenesAsignados> rmv = new ArrayList<TbAmbitoTarifarioCategoriaVolumenesAsignados>(1);
            for (TbAmbitoTarifarioCategoriaVolumenesAsignados tbAmbitoTarifarioCategoriaVolumenesAsignados : originales) {
                if (!tbAmbitoTarifarioCategoriaVolumenesAsignados.isHabilitado()) {
                    rmv.add(tbAmbitoTarifarioCategoriaVolumenesAsignados);
                }
            }
            originales.removeAll(rmv);
            for (TbAmbitoTarifarioCategoriaVolumenesAsignados original : originales) {
                if (!existeAmbitoTarifarioCategoriaVolumenesAsignados(original.getIdCorrCategoriaVolumenAsignado(), listTO_CategoriaVolAsig)) {
                    eliminados.add(original);
                    continue;
                }
            }
        }
        for (TO_AmbitoTarifarioCategoriaVolumenesAsignados asignado : listTO_CategoriaVolAsig) {
            if (esNuevoAmbitoTarifarioCategoriaVolumenesAsignados(asignado)) {
                TbAmbitoTarifarioCategoriaVolumenesAsignados nuevo = new TbAmbitoTarifarioCategoriaVolumenesAsignados();
                nuevo.setIdCorrCategoriaVolumenAsignado(null);
                nuevo.setPmo(asignado.isPmo());
                nuevo.setTbAmbitoTarifarioCategoria(tbAmbitoTarifarioCategoria);
                nuevo.setVolumenAsignado(asignado.getVolumenAsignado());
                nuevo.setHabilitado(true);
                nuevos.add(nuevo);
                continue;
            }
            if (originales != null) {
                for (TbAmbitoTarifarioCategoriaVolumenesAsignados original : originales) {
                    if (original.getIdCorrCategoriaVolumenAsignado() == asignado.getIdCorrCategoriaVolumenAsignado()) {
                        if (esModificadaAmbitoTarifarioCategoriaVolumenesAsignados(s, asignado, original)) {
                            original.setVolumenAsignado(asignado.getVolumenAsignado());
                            original.setPmo(asignado.isPmo());
                            modificados.add(original);
                        }
                        continue;
                    }
                }
            }
        }
        int o = (originales != null) ? originales.size() : 0;

        if (listTO_CategoriaVolAsig.size() != (o + nuevos.size() - eliminados.size())) {
            throw new ExceptionAdministrarTablas("VERIFICAR VOLUMENES ASIGNADOS, SE RECOMIENDA DESHACER SUS CAMBIOS");
        }

        for (TbAmbitoTarifarioCategoriaVolumenesAsignados volumenesAsignados : eliminados) {
            volumenesAsignados.setHabilitado(false);
            s.merge(volumenesAsignados);
            s.flush();
        }

        for (TbAmbitoTarifarioCategoriaVolumenesAsignados volumenesAsignados : modificados) {
            s.merge(volumenesAsignados);
            s.flush();
        }

        for (TbAmbitoTarifarioCategoriaVolumenesAsignados volumenesAsignados : nuevos) {
            s.persist(volumenesAsignados);
            s.flush();
        }
    }

    public boolean exiteCatEnAmbitoTarifario(Session s, long idAmbitoTarifario, long idCategoria) throws RuntimeException {
        boolean existe = false;
        Query query = s.createQuery("from TbAmbitoTarifarioCategoria where tbAmbitoTarifario.idAmbitoTarifario=:idAmbitoTarifario and tbCategoria.idCorrCategoria =:idCategoria")
        	.setParameter("idAmbitoTarifario", idAmbitoTarifario)
        	.setParameter("idCategoria", idCategoria);
        
        if (query != null) {
            if (!query.list().isEmpty()) {
                existe = true;
            }
        }
        return existe;
    }

    @Override
    public boolean eliminarAmbitoTarifarioCategoria(Session s, long idAmbitoTarifarioCategoria) throws Exception {
        boolean ban = false;
        try {
            transaccion = s.beginTransaction();
            transaccion.begin();
            TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria = (TbAmbitoTarifarioCategoria) s.get(TbAmbitoTarifarioCategoria.class, (Serializable) idAmbitoTarifarioCategoria);
            
            if (tbAmbitoTarifarioCategoria == null) {
                throw new ExceptionAdministrarTablas("CATEGOR&Iacute;A DE &Aacute;MBITO TARIFARIO NO ENCONTRADO");
            }
            
            String hql = """
            	from TbAmbitoTarifarioTarifa tbAmbitoTarifarioTarifa 
            	where tbAmbitoTarifarioTarifa.tbAmbitoTarifarioCategoria.ambitoTarifarioCategoria = :tbAmbitoTarifarioCategoria.ambitoTarifarioCategoria
            	order by tbAmbitoTarifarioTarifa.idCorrAmbitoTarifarioTarifa ASC
            	""";
            
            List<TbAmbitoTarifarioTarifa> listTbAmbitoTarifarioTarifa = s.createQuery(hql, TbAmbitoTarifarioTarifa.class)
        		.setParameter("tbAmbitoTarifarioCategoria.ambitoTarifarioCategoria", idAmbitoTarifarioCategoria)
        		.list();
            
            if (listTbAmbitoTarifarioTarifa != null) {
                for (TbAmbitoTarifarioTarifa tbAmbitoTarifarioTarifa : listTbAmbitoTarifarioTarifa) {
                    s.remove(tbAmbitoTarifarioTarifa);
                }
            }
            
            s.remove(tbAmbitoTarifarioCategoria);
            ban = true;
            transaccion.commit();
            s.clear();
        } catch (Exception ex) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw ex;
        }

        return ban;
    }

    @Override
    public boolean guardaDistritoAmbitoTarifario(Session s, TbDistritoAmbitoTarifario tbDistritoAmbitoTarifario, long idAmbitoTarifario, String descripcion) throws Exception {
        boolean ban = false;
        try {
            TbAmbitoTarifario tbAmbitoTarifario = (TbAmbitoTarifario) s.get(TbAmbitoTarifario.class, (Serializable) idAmbitoTarifario);
            if (tbAmbitoTarifario == null) {
                throw new ExceptionAdministrarTablas("&Aacute;MBITO TARIFARIO NO ENCONTRADO");
            }
            transaccion = s.beginTransaction();
            transaccion.begin();
            tbDistritoAmbitoTarifario.setIdAmbitoTarifario(tbAmbitoTarifario);
            tbDistritoAmbitoTarifario.setTbDistrito(new TbDistrito(tbDistritoAmbitoTarifario.getTbDistritoAmbitoTarifarioPK()));
            s.persist(tbDistritoAmbitoTarifario);
            s.flush();
            if (tbAmbitoTarifario.getDescripcion().equalsIgnoreCase("SIN ASIGNAR")) {
                tbAmbitoTarifario.setDescripcion(descripcion);
            } else {
                tbAmbitoTarifario.setDescripcion(tbAmbitoTarifario.getDescripcion().concat("," + descripcion));
            }
            s.merge(tbAmbitoTarifario);
            s.flush();
            transaccion.commit();
            s.clear();
            ban = true;
        } catch (Exception ex) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw ex;
        }

        return ban;
    }

    @Override
    public TbAmbitoTarifario buscaDistritoAmbitoTarifario(Session s, int idProvincia, int idDistrito) throws Exception {
        TbAmbitoTarifario tbAmbitoTarifario = null;
        try {

            Query query = s.createQuery("FROM TbDistritoAmbitoTarifario t WHERE t.tbDistritoAmbitoTarifarioPK.idProvincia = ? AND t.tbDistritoAmbitoTarifarioPK.idDistrito= ?")
        		.setParameter(0, idProvincia)
        		.setParameter(1, idDistrito);
            
            if (query.uniqueResult() != null) {
                TbDistritoAmbitoTarifario tbDistritoAmbitoTarifario = (TbDistritoAmbitoTarifario) query.uniqueResult();
                tbAmbitoTarifario = (TbAmbitoTarifario) s.get(TbAmbitoTarifario.class, (Serializable) tbDistritoAmbitoTarifario.getIdAmbitoTarifario().getIdAmbitoTarifario());
                if (tbAmbitoTarifario == null) {
                    throw new ExceptionAdministrarTablas("&Aacute;MBITO TARIFARIO NO ENCONTRADO");
                }
            }
        } catch (Exception ex) {

            throw ex;
        }

        return tbAmbitoTarifario;
    }

    @Override
    public boolean modificaDistritoAmbitoTarifario(Session s, int idProvincia, int idDistrito, long nuevoidAmbitoTarifario, long idAmbitoTarifario, String descripcion) throws Exception {
        boolean ban = false;
        try {
            transaccion = s.beginTransaction();
            transaccion.begin();
            
			String hql = """
				from TbDistritoAmbitoTarifario tbDistritoAmbitoTarifario 
				inner join fetch tbDistritoAmbitoTarifario.idAmbitoTarifario
				where tbDistritoAmbitoTarifario.tbDistritoAmbitoTarifarioPK.idProvincia = :tbDistritoAmbitoTarifarioPK.idProvincia
				and tbDistritoAmbitoTarifario.tbDistritoAmbitoTarifarioPK.idDistrito = :tbDistritoAmbitoTarifarioPK.idDistrito
				""";
            
            TbDistritoAmbitoTarifario tbDistritoAmbitoTarifario = (TbDistritoAmbitoTarifario) s.createQuery(hql, TbDistritoAmbitoTarifario.class)
        		.setParameter("tbDistritoAmbitoTarifarioPK.idProvincia", idProvincia)
        		.setParameter("tbDistritoAmbitoTarifarioPK.idDistrito", idDistrito)
        		.uniqueResult();
            
            if (tbDistritoAmbitoTarifario != null) {
                TbAmbitoTarifario tbAmbitoBuscado = (TbAmbitoTarifario) s.get(TbAmbitoTarifario.class, (Serializable) nuevoidAmbitoTarifario);
                tbDistritoAmbitoTarifario.setIdAmbitoTarifario(tbAmbitoBuscado);
                tbDistritoAmbitoTarifario.setFechaAsociacion(new Fecha().getDate());
                s.merge(tbDistritoAmbitoTarifario);
                TbAmbitoTarifario tbAmbitoTarifario = (TbAmbitoTarifario) s.get(TbAmbitoTarifario.class, (Serializable) idAmbitoTarifario);
                if (tbAmbitoTarifario == null) {
                    throw new ExceptionAdministrarTablas("&Aacute;MBITO TARIFARIO NO ENCONTRADO");
                }
                if (tbAmbitoTarifario.getDescripcion().indexOf("," + descripcion) != -1) {
                    tbAmbitoTarifario.setDescripcion(tbAmbitoTarifario.getDescripcion().replace("," + descripcion, ""));
                } else if (tbAmbitoTarifario.getDescripcion().indexOf(descripcion + ",") != -1) {
                    tbAmbitoTarifario.setDescripcion(tbAmbitoTarifario.getDescripcion().replace(descripcion + ",", ""));
                } else if (tbAmbitoTarifario.getDescripcion().equals(descripcion)) {
                    tbAmbitoTarifario.setDescripcion("SIN ASIGNAR");
                }
                s.merge(tbAmbitoTarifario);
                TbAmbitoTarifario tbAmbitoTarifario2 = tbAmbitoBuscado;
                if (tbAmbitoTarifario2 == null) {
                    throw new ExceptionAdministrarTablas("&Aacute;MBITO TARIFARIO NO ENCONTRADO");
                }
                if (tbAmbitoTarifario2.getDescripcion().equalsIgnoreCase("SIN ASIGNAR")) {
                    tbAmbitoTarifario2.setDescripcion(descripcion);
                } else {
                    tbAmbitoTarifario2.setDescripcion(tbAmbitoTarifario2.getDescripcion().concat("," + descripcion));
                }
                s.merge(tbAmbitoTarifario2);
                ban = true;
                transaccion.commit();
                s.clear();
            }
        } catch (Exception ex) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw ex;
        }

        return ban;
    }

    @Override
    public List<TbConceptos> buscarTodosTbConceptos(Session session) throws RuntimeException {
        List<TbConceptos> lista = null;
        // Using HQL to fetch all TbConceptos ordered by idConcepto
        
        String hql = """
			from TbConceptos tbConceptos
			order by tbConceptos.idConcepto ASC
		""";
        
        lista = session.createQuery(hql, TbConceptos.class)
    		.list();
        return lista;
    }

    @Override
    public TbConceptos buscarTbConceptos(Session session, Long idConcepto) throws RuntimeException {
        TbConceptos tbConceptos = null;
        tbConceptos = tbConceptosFacadeLocal.find(session, idConcepto);
        return tbConceptos;
    }

    @Override
    public void actualizarTbConceptos(Session s, TbConceptos tbConceptos) throws RuntimeException {
        tbConceptosFacadeLocal.edit(s, tbConceptos);
    }

    @Override
    public void registrarTbConceptos(Session s, TbConceptos tbConceptos) throws RuntimeException {
        tbConceptosFacadeLocal.create(s, tbConceptos);
    }

    @Override
    public void eliminarTbConceptos(Session s, TbConceptos tbConceptos) throws RuntimeException {
        tbConceptosFacadeLocal.remove(s, tbConceptos);
    }

    @Override
    public void guardarParametro(Session s, TbParametros tbParametros) throws Exception {
        tbParametrosFacadeLocal.create(s, tbParametros);
    }

    @Override
    public void actualizarParametro(Session s, TbParametros tbParametros) throws Exception {
        tbParametrosFacadeLocal.edit(s, tbParametros);
    }

    @Override
    public void eliminarParametro(Session s, TbParametros tbParametros) throws Exception {
        tbParametrosFacadeLocal.remove(s, tbParametros);
    }

    @Override
    public TbParametros obtenerParametro(Session s, String id) {
        return tbParametrosFacadeLocal.find(s, id);
    }

    @Override
    public List<TbParametros> obtenerListaParametros(Session s) {
        return tbParametrosFacadeLocal.findAll(s);
    }

    @Override
    public TbPeriodoEstadoDistrito buscarPeriodoEstado(Session s, int id_provincia, int id_distrito, int id_ciclo, int anio, int mes) throws Exception {
        TbPeriodoEstadoDistrito periodo = (TbPeriodoEstadoDistrito) s.createQuery("from TbPeriodoEstadoDistrito as o where o.tbPeriodoEstadoDistritoPK.idPeriodoAnio=? and o.tbPeriodoEstadoDistritoPK.idPeriodoMes=? and o.tbPeriodoEstadoDistritoPK.idProvinciaCiclo=? and o.tbPeriodoEstadoDistritoPK.idDistritoCiclo=? and o.tbPeriodoEstadoDistritoPK.idCiclo=? ")
	        .setParameter(0, anio)
	        .setParameter(1, mes)
	        .setParameter(2, id_provincia)
	        .setParameter(3, id_distrito)
	        .setParameter(4, id_ciclo)
	        .uniqueResult();

        return periodo;
    }

    @Override
    public List<AmbitoTarifarioCategoriaVolumenesAsignados_TO> buscarAmbitoTarifarioCategoriaVolumenesAsignadosPorProvinciaDistritoCategoria(Session s, int id_provincia, int id_distrito, int id_corr_categoria) throws RuntimeException {
        List<AmbitoTarifarioCategoriaVolumenesAsignados_TO> listaAmbitoTarifarioCategoriaVolumenesAsignados = null;
        listaAmbitoTarifarioCategoriaVolumenesAsignados = s.createNativeQuery("select * from sp_fac_buscar_ambito_tarifario_cate_vol_asignado(?,?,?)")
    		.setParameter(0, id_provincia)
    		.setParameter(1, id_distrito)
    		.setParameter(2, id_corr_categoria)
    		.setResultTransformer(Transformers.aliasToBean(AmbitoTarifarioCategoriaVolumenesAsignados_TO.class))
    		.list();
        return listaAmbitoTarifarioCategoriaVolumenesAsignados;
    }

    @Override
    public void registrarCategoria(Session s, TbCategoria tbCategoria) throws RuntimeException {
        tbCategoriaFacadeLocal.create(s, tbCategoria);
    }

    @Override
    public void actualizarCategoria(Session s, TbCategoria tbCategoria) throws RuntimeException {
        TbCategoria tbCategoriaUp = tbCategoriaFacadeLocal.find(s, tbCategoria.getIdCorrCategoria());
        tbCategoriaUp.setAbreviatura(tbCategoria.getAbreviatura());
        tbCategoriaUp.setDescripcionCategoria(tbCategoria.getDescripcionCategoria());
        tbCategoriaUp.setIdClaseUnidadUsoT(tbCategoria.getIdClaseUnidadUsoT());
        tbCategoriaFacadeLocal.edit(s, tbCategoriaUp);
    }

    @Override
    public void registrarAmbitoTarifario(Session s, TbAmbitoTarifario tbAmbitoTarifario) throws RuntimeException {
        tbAmbitoTarifarioFacadeLocal.create(s, tbAmbitoTarifario);
    }

    @Override
    public void actualizarAmbitoTarifario(Session s, TbAmbitoTarifario tbAmbitoTarifario) throws RuntimeException {
        tbAmbitoTarifarioFacadeLocal.edit(s, tbAmbitoTarifario);
    }

    @Override
    public void actualizarAmbitoTarifarioCategoria(Session s, TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria) throws RuntimeException {
        tbAmbitoTarifarioCategoriaFacadeLocal.edit(s, tbAmbitoTarifarioCategoria);
    }

    @Override
    public TbAmbitoTarifarioCategoriaVolumenesAsignados buscarAmbitoTarifarioCategoriaVolumenesAsignados(Session s, long idCorrCategoriaVolumenAsignado) throws RuntimeException {
        TbAmbitoTarifarioCategoriaVolumenesAsignados tbAmbitoTarifarioCategoriaVolumenesAsignados = (TbAmbitoTarifarioCategoriaVolumenesAsignados) s.get(TbAmbitoTarifarioCategoriaVolumenesAsignados.class, (Serializable) idCorrCategoriaVolumenAsignado);
        return tbAmbitoTarifarioCategoriaVolumenesAsignados;
    }

    @Override
    public List<TbBanco> buscarTodosTbBanco(Session s) {
        List<TbBanco> lista = null;
        
        String hql = """
    		from TbBanco tbBanco order by tbBanco.idBanco ASC""";
        lista = s.createQuery(hql, TbBanco.class).list();
        
        return lista;
    }

    @Override
    public List<TbBancoEmpresa> buscarTodosTbBancoEmpresa(Session s) {
        List<TbBancoEmpresa> lista = null;
        
        String hql = """
        	from TbBancoEmpresa tbBancoEmpresa order by tbBancoEmpresa.idCorrBancoEmpresa ASC""";
        lista = s.createQuery(hql, TbBancoEmpresa.class).list();
        
        return lista;
    }

    @Override
    public List<TbAsientosInterface> buscarConceptosAsientos(Session s, long idConcepto) throws Exception {
        List<TbAsientosInterface> listaTbAsientosInterface = null;
        try {
            
			String hql = """
				from TbAsientosInterface tbAsientosInterface 
				where tbAsientosInterface.tbAsientosInterfacePK.idConcepto = :tbAsientosInterfacePK.idConcepto
				order by tbAsientosInterface.tbAsientosInterfacePK.idMomento ASC
				""";
        	
        	listaTbAsientosInterface = s.createQuery(hql, TbAsientosInterface.class)
        		.setParameter("tbAsientosInterfacePK.idConcepto", idConcepto)
        		.list();
        } catch (Exception ex) {
            throw ex;
        }

        return listaTbAsientosInterface;
    }

    @Override
    public void guardarConceptosAsientos(Session s, List<TbAsientosInterface> listaTbAsientosInterface) throws Exception {
        try {
            for (TbAsientosInterface tbAsientosInterface : listaTbAsientosInterface) {
                s.saveOrUpdate(tbAsientosInterface);
                s.flush();
            }
        } catch (Exception ex) {
            throw ex;
        } finally {
            if (s != null && s.isOpen()) {
                s.close();
            }
        }
    }

    @Override
    public List<TbCargosSuministro> buscarTbCargosSuministro(Session s, Long numInscripcion) throws Exception {
        List<TbCargosSuministro> listaCargosSuministro = null;
        try {
            
			String hql = """
				from TbCargosSuministro tbCargosSuministro
				where tbCargosSuministro.idEstadoCargoT = :idEstadoCargoT
				and tbCargosSuministro.tbSuministro.numInscripcion = :tbSuministro.numInscripcion
				and tbCargosSuministro.tbHistoricoFacturacion.idCorrHistoricoFacturacion = :tbHistoricoFacturacion.idCorrHistoricoFacturacion
				order by tbCargosSuministro.idCorrCargosSuministro ASC
				""";
        	
        	listaCargosSuministro = s.createQuery(hql, TbCargosSuministro.class)
	            .setParameter("idEstadoCargoT", Parametro.IdEstadoCargoSuministro_POR_FACTURAR.getVal())
	            .setParameter("tbSuministro.numInscripcion", numInscripcion)
	            .setParameter("tbHistoricoFacturacion.idCorrHistoricoFacturacion", null)
	            .list();
        } catch (Exception ex) {
            throw ex;
        }

        return listaCargosSuministro;
    }

    @Override
    public TbCargosSuministro buscarTbCargo(Session s, Long idCargo) throws Exception {
        TbCargosSuministro tbCargo = null;
        try {
            tbCargo = (TbCargosSuministro) s.getNamedQuery("TbCargosSuministro.findByIdCorrCargosSuministro")
        		.setParameter("idCorrCargosSuministro", idCargo)
        		.uniqueResult();
        } catch (Exception e) {
            verlog.warn("Error en ADMINISTRARTABLASDAO buscarTbCargo" + e.getMessage(), e);
        }
        return tbCargo;
    }

    @Override
    public void eliminarCargo(Session s, Long idCargo, String observacion) throws Exception {
        TbCargosSuministro tbCargoSuministro;
        try {
            tbCargoSuministro = (TbCargosSuministro) s.getNamedQuery("TbCargosSuministro.findByIdCorrCargosSuministro")
        		.setParameter("idCorrCargosSuministro", idCargo)
        		.uniqueResult();
            
            if (tbCargoSuministro == null) {
                throw new ExceptionComercial("CARGO DE SUMINISTRO NO ENCONTRADO");
            }
            TbCargosSuministroAnulados tbCargosSuministroAnulados = new TbCargosSuministroAnulados();
            tbCargosSuministroAnulados.setIdCorrCargosSuministroAnulados(tbCargoSuministro.getIdCorrCargosSuministro());
            tbCargosSuministroAnulados.setNumInscripcion(tbCargoSuministro.getTbSuministro().getNumInscripcion());
            tbCargosSuministroAnulados.setIdConcepto(tbCargoSuministro.getTbConceptos().getIdConcepto());
            tbCargosSuministroAnulados.setMonto(tbCargoSuministro.getMonto());
            tbCargosSuministroAnulados.setObservacion(observacion);

            if (tbCargoSuministro.getTbHistoricoFacturacion() != null) {
                tbCargosSuministroAnulados.setIdCorrHistoricoFacturacion(tbCargoSuministro.getTbHistoricoFacturacion().getIdCorrHistoricoFacturacion());
            }

            tbCargosSuministroAnulados.setIdPeriodoAnio(tbCargoSuministro.getIdPeriodoAnio());
            tbCargosSuministroAnulados.setIdPeriodoMes(tbCargoSuministro.getIdPeriodoMes());
            tbCargosSuministroAnulados.setFechaRegistro(tbCargoSuministro.getFechaRegistro());
            tbCargosSuministroAnulados.setIdUsuarioRegistro(tbCargoSuministro.getIdUsuarioRegistro());

            if (tbCargoSuministro.getTbCompraVales() != null) {
                tbCargosSuministroAnulados.setIdCorrCompraVales(tbCargoSuministro.getTbCompraVales().getIdCorrCompraVales());
            }

            Date fechaAnulacion = Calendar.getInstance().getTime();
            tbCargosSuministroAnulados.setFechaAnulacion(fechaAnulacion);
            tbCargosSuministroAnulados.setIdUsuarioAnulacion(servicioUsuario.getDniUsuario());
            s.persist(tbCargosSuministroAnulados);
            s.remove(tbCargoSuministro);
            s.flush();
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    @Override
    public ImporteGeneradosConsumoCategoria calcularImporteConsumoByProvinciaDistritoCategoria(int consumo, int idProvincia, int idDistrito, int idCategoria) throws Exception {
        Connection cn = null;
        CallableStatement cs = null;
        ImporteGeneradosConsumoCategoria importeGeneradosConsumoCategoria = null;
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call sp_fa_simular_calculo_importe_by_ambito_tarifario_categoria(?,?,?,?) }");
            cs.setInt(1, consumo);
            cs.setInt(2, idProvincia);
            cs.setInt(3, idDistrito);
            cs.setInt(4, idCategoria);
            cs.execute();
            ResultSet rs = cs.getResultSet();
            if (rs != null) {
                importeGeneradosConsumoCategoria = new ImporteGeneradosConsumoCategoria();
                while (rs.next()) {
                    importeGeneradosConsumoCategoria.setConsumo(rs.getInt(1));
                    importeGeneradosConsumoCategoria.setCategoria(rs.getString(2));
                    importeGeneradosConsumoCategoria.setImporteAguaFacturado(rs.getBigDecimal(3));
                    importeGeneradosConsumoCategoria.setImporteDesagueFacturado(rs.getBigDecimal(4));
                }
                rs.close();
            }
            cs.close();
        } catch (Exception ex) {
            throw ex;
        } finally {
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        }
        return importeGeneradosConsumoCategoria;
    }

    @Override
    public List<ImporteGeneradosSuministro> calcularImporteConsumoSuministro(int consumo, long num_inscripcion) throws Exception {
        Connection cn = null;
        CallableStatement cs = null;
        List<ImporteGeneradosSuministro> lista = null;
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call sp_fa_simular_calculo_importe_by_suministro(?,?) }");
            cs.setInt(1, consumo);
            cs.setLong(2, num_inscripcion);
            cs.execute();
            ResultSet rs = cs.getResultSet();
            if (rs != null) {
                lista = new ArrayList<ImporteGeneradosSuministro>(1);
                while (rs.next()) {
                    ImporteGeneradosSuministro importeGeneradosSuministro = new ImporteGeneradosSuministro();
                    importeGeneradosSuministro.setNumUnidadUso(rs.getLong(1));
                    importeGeneradosSuministro.setCategoria(rs.getString(2));
                    importeGeneradosSuministro.setConsumoProrrateado(rs.getInt(3));
                    importeGeneradosSuministro.setImporteAguaFacturado(rs.getBigDecimal(4));
                    importeGeneradosSuministro.setImporteDesagueFacturado(rs.getBigDecimal(5));
                    importeGeneradosSuministro.setCargoFijo(rs.getBigDecimal(6));
                    lista.add(importeGeneradosSuministro);
                }
                rs.close();
            }
            cs.close();
        } catch (Exception ex) {
            throw ex;
        } finally {
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        }
        return lista;
    }

    @Override
    public TbPeriodo obtenerPeriodo(Session s, int anio, int mes) throws Exception {
        TbPeriodo tbPeriodo = null;
        tbPeriodo = (TbPeriodo) s.getNamedQuery("TbPeriodo.findByIdPeriodoAnioMes")
            .setParameter("idPeriodoAnio", anio)
            .setParameter("idPeriodoMes", mes)
            .uniqueResult();
        return tbPeriodo;
    }

    @Override
    public List<TbBancoEmpresaCuentaCorriente> buscarTodosTbBancoEmpresaCuentaCorriente(Session s) {
        List<TbBancoEmpresaCuentaCorriente> lista = null;
        
        String hql = """
    		from TbBancoEmpresaCuentaCorriente tbBancoEmpresaCuentaCorriente
			order by tbBancoEmpresaCuentaCorriente.idCorrBancoEmpresaCuentaCorriente ASC""";

        lista = s.createQuery(hql, TbBancoEmpresaCuentaCorriente.class)
    		.list();
        return lista;
    }

    @Override
    public String enviarPeticionQR(Session s, Integer mes, Integer anio, String fechaEmision, Integer cantidad) throws Exception {
        TbPeticionCodigoQr tbPeticionCodigoQr = null;
        
        File fileQrs;
        BufferedWriter bw;
        List<QrReciboFacturacion> lista;
        String idProceso;
        try {
        	
        	String hql = """
				from TbDatosConexionQr tbDatosConexionQr
				where tbDatosConexionQr.flagHabilitado = :flagHabilitado
			""";
        	
            TbDatosConexionQr tbDatosConexionQr = (TbDatosConexionQr) s.createQuery(hql, TbDatosConexionQr.class)
        		.setParameter("flagHabilitado", Boolean.TRUE)
        		.uniqueResult();
            
            if (tbDatosConexionQr == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ DATOS DE CONEXIÓN");
            }
            
            String tokenSeguridad = VisanetUtil.crearTokenSeguridad(tbDatosConexionQr.getSecurityApi(), tbDatosConexionQr.getAccessKey(), tbDatosConexionQr.getSecretKey());
            System.out.println(" tokenSeguridad = |" + tokenSeguridad + "|");

            Map condiciones = new HashMap();
            condiciones.put("mesFacturacion", mes);
            condiciones.put("anioFacturacion", anio);
            Integer resultado = (Integer) s.createNativeQuery("SELECT * FROM sp_insertar_recibos_sin_qr(?,?,?)")
                .setParameter(0, mes)
                .setParameter(1, anio)
                .setParameter(2, servicioUsuario.getDniUsuario())
                .uniqueResult();

            Date now = Calendar.getInstance().getTime();
            String diaHora = Fecha.getFechaVisanetDiaHora(now);
            String nombreArchivo = "INBOUND_" + diaHora;
            String ruta = directorio_tmp + nombreArchivo + ".txt";
            fileQrs = new File(ruta);
            bw = new BufferedWriter(new FileWriter(fileQrs));

            lista = s.getNamedQuery("QrReciboFacturacion.getQrReciboFacturacion")
	            .setParameter(0, (new Fecha(fechaEmision)).getDate())
	            .setParameter(1, Parametro.idEstadoImagenCodigoQR_NO_GENERADA.getVal())
	            .list();

            long offset, cantRegistrosPaginado, cantRegistros;
            int limit, cantidadTotalRegistros;
            cantRegistros = lista.size();
            System.out.println("cantRegistros Total Registros = " + cantRegistros);
            offset = 0;
            cantidadTotalRegistros = 0;
            tbPeticionCodigoQr = new TbPeticionCodigoQr();
            
            if (cantidad > 0) {//Se envio cantidad
                limit = cantidad;
                lista = s.getNamedQuery("QrReciboFacturacion.getQrReciboFacturacionPaginado")
                        .setParameter(0, (new Fecha(fechaEmision)).getDate())
                        .setParameter(1, Parametro.idEstadoImagenCodigoQR_NO_GENERADA.getVal())
                        .setParameter(2, offset)
                        .setParameter(3, limit)
                        .list();
                cantidadTotalRegistros += lista.size();
                
                for (QrReciboFacturacion recibo : lista) {
                    String fila = "DYNAMIC|" + recibo.getIdCorrRecfac() + "|604|" + (recibo.getTotalPendiente().add(recibo.getSaldoReciboAnteriores())).setScale(2, BigDecimal.ROUND_HALF_UP) + "|" + Fecha.getFechaVisanet(new Fecha(recibo.getFechaVencimiento(), Fecha.DATE_FORMAT_SIMPLE).getDate()) + "|num_inscripcion:" + recibo.getNumInscripcion() + "#recibo:" + recibo.getRecibo() + "\n";
                    bw.write(fila);
                    bw.flush();
                }
            } else {
                if (cantRegistros >= 1200) {//Paginamos si es >= 1200
                    double maximoPartes = 6.0;
                    cantRegistrosPaginado = Math.round(cantRegistros / maximoPartes);
                    limit = (int) cantRegistrosPaginado;
                    while (offset < cantRegistros) {
                        System.out.println("offset = " + offset);
                        lista = s.getNamedQuery("QrReciboFacturacion.getQrReciboFacturacionPaginado")
	                        .setParameter(0, (new Fecha(fechaEmision)).getDate())
	                        .setParameter(1, Parametro.idEstadoImagenCodigoQR_NO_GENERADA.getVal())
	                        .setParameter(2, offset)
	                        .setParameter(3, limit)
	                        .list();
                        
                        System.out.println("lista.size() = " + lista.size());
                        cantidadTotalRegistros += lista.size();
                        for (QrReciboFacturacion recibo : lista) {
                            String fila = "DYNAMIC|" + recibo.getIdCorrRecfac() + "|604|" + (recibo.getTotalPendiente().add(recibo.getSaldoReciboAnteriores())).setScale(2, BigDecimal.ROUND_HALF_UP) + "|" + Fecha.getFechaVisanet(new Fecha(recibo.getFechaVencimiento(), Fecha.DATE_FORMAT_SIMPLE).getDate()) + "|num_inscripcion:" + recibo.getNumInscripcion() + "#recibo:" + recibo.getRecibo() + "\n";
                            bw.write(fila);
                            bw.flush();
                        }
                        offset += limit;
                        lista.clear();
                    }
                } else {
                    //System.out.println("CANTIDAD < 1200, NO PAGINADO");
                    limit = (int) cantRegistros;
                    lista = s.getNamedQuery("QrReciboFacturacion.getQrReciboFacturacionPaginado")
                        .setParameter(0, (new Fecha(fechaEmision)).getDate())
                        .setParameter(1, Parametro.idEstadoImagenCodigoQR_NO_GENERADA.getVal())
                        .setParameter(2, offset)
                        .setParameter(3, limit)
                        .list();
                    
                    System.out.println("lista.size() = " + lista.size());
                    cantidadTotalRegistros += lista.size();
                    System.out.println("cantidadTotalRegistros = " + cantidadTotalRegistros);
                    for (QrReciboFacturacion recibo : lista) {
                        String fila = "DYNAMIC|" + recibo.getIdCorrRecfac() + "|604|" + (recibo.getTotalPendiente().add(recibo.getSaldoReciboAnteriores())).setScale(2, BigDecimal.ROUND_HALF_UP) + "|" + Fecha.getFechaVisanet(new Fecha(recibo.getFechaVencimiento(), Fecha.DATE_FORMAT_SIMPLE).getDate()) + "|num_inscripcion:" + recibo.getNumInscripcion() + "#recibo:" + recibo.getRecibo() + "\n";
                        bw.write(fila);
                        bw.flush();
                    }
                }
                System.out.println("cantidadTotalRegistros = " + cantidadTotalRegistros);
            }
            bw.close();
            if (cantidadTotalRegistros == 0) {
                throw new ExceptionComercial("NO SE ENVIÓ PETICIÓN, CANTIDAD DE RECIBOS ENCONTRADOS ES 0(CERO)");
            }
            System.out.println("Fin Creacion Archivo Txt");
            ZipOutputStream zous = new ZipOutputStream(new FileOutputStream(directorio_tmp + nombreArchivo + ".zip"));
            ZipEntry entrada = new ZipEntry(fileQrs.getName());
            zous.putNextEntry(entrada);
            System.out.println("Comprimiendo en ZIP.....");
            //obtiene el archivo para irlo comprimiendo
            String fileEncodeBase64String;
            FileInputStream fis = new FileInputStream(ruta);
            int leer;
            byte[] buffer = new byte[1024];
            while (0 < (leer = fis.read(buffer))) {
                zous.write(buffer, 0, leer);
            }
            fis.close();
            zous.closeEntry();
            zous.close();
            File originalFile = new File(directorio_tmp + nombreArchivo + ".zip");
            fis = new FileInputStream(originalFile);
            byte[] bytes = IOUtils.toByteArray(fis);
            fileEncodeBase64String = Base64.encodeBase64String(bytes);
            IOUtils.closeQuietly(fis);
            System.out.println("Fin Compresion");
            ResponseQRVisa responseQRVisa;
            tbPeticionCodigoQr.setOriginEnvio(tbDatosConexionQr.getOrigin().toString());
            tbPeticionCodigoQr.setMerchantEnvio(tbDatosConexionQr.getMerchant());
            tbPeticionCodigoQr.setRowsEnvio(cantidadTotalRegistros);
            tbPeticionCodigoQr.setNameFileProcessEnvio(nombreArchivo);
            responseQRVisa = VisanetUtil.crearQrsPorArchivo(tbDatosConexionQr.getRequestqrApi(), fileEncodeBase64String, tbDatosConexionQr.getOrigin().toString(), tbDatosConexionQr.getMerchant(), "" + cantidadTotalRegistros, tokenSeguridad, nombreArchivo);
            tbPeticionCodigoQr.setStatusCodeEnvio(responseQRVisa.getStatusCode());
            tbPeticionCodigoQr.setIdProcessEnvio(responseQRVisa.getIdProcess());
            tbPeticionCodigoQr.setDescriptionEnvio(responseQRVisa.getDescription());
            tbPeticionCodigoQr.setFechaEnvio(now);
            tbPeticionCodigoQr.setIdUsuarioEnvio(servicioUsuario.getDniUsuario());
            s.persist(tbPeticionCodigoQr);
            s.flush();
            idProceso = responseQRVisa.getIdProcess();
            File archivoTxt = new File(directorio_tmp + nombreArchivo + ".txt");
            if (archivoTxt.exists()) {
                System.out.println("SE ELIMIN&Oacute; ARCHIVO TEXT TEMPORAL: " + archivoTxt.delete());
            }
            File archivoZip = new File(directorio_tmp + nombreArchivo + ".zip");
            if (archivoZip.exists()) {
                System.out.println("SE ELIMIN&Oacute; ARCHIVO ZIP TEMPORAL: " + archivoZip.delete());
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return idProceso;
    }
    
    @Override
    public String procesarRespuestaQR(Session s, String idProceso) throws Exception {
        TbCodigoQrVisanet tbCodigoQrVisanet = null;
        TbPeticionCodigoQr tbPeticionCodigoQr = null;

        String respuesta;
        try {
        	
        	String hql1 = """
				from TbDatosConexionQr tbDatosConexionQr
				where tbDatosConexionQr.flagHabilitado = true
			""";
        	
        	TbDatosConexionQr tbDatosConexionQr = (TbDatosConexionQr) s.createQuery(hql1, TbDatosConexionQr.class)
        		.uniqueResultOptional()
        		.orElse(null);
            
            String tokenSeguridad = VisanetUtil.crearTokenSeguridad(tbDatosConexionQr.getSecurityApi(), tbDatosConexionQr.getAccessKey(), tbDatosConexionQr.getSecretKey());
            System.out.println("id Proceso = |" + idProceso + "|");
            ResponseQRVisa responseQRVisa;
            //Leyendo archivo
        
            responseQRVisa = VisanetUtil.obtenerRespuestaQR(tbDatosConexionQr.getResponseqrApi(), idProceso, tokenSeguridad);
            System.out.println("statusCode = " + responseQRVisa.getStatusCode());
            System.out.println("idProcess = " + responseQRVisa.getIdProcess());
            System.out.println("descripcion = " + responseQRVisa.getDescription());
            System.out.println("Status = " + responseQRVisa.getStatus());
            
            String hql2 = """
        		from TbPeticionCodigoQr tbPeticionCodigoQr
				where tbPeticionCodigoQr.idProcessEnvio = :idProcessEnvio
				""";
            
            tbPeticionCodigoQr = (TbPeticionCodigoQr) s.createQuery(hql2, TbPeticionCodigoQr.class)
            	.setParameter("idProcessEnvio", idProceso)
                .uniqueResult();
            
            if (tbPeticionCodigoQr == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ PETICIÓN CON ID PROCESO = " + idProceso);
            }
            if (tbPeticionCodigoQr.getStatusRespuesta() != null && tbPeticionCodigoQr.getStatusRespuesta().equals("DONE")) {
                respuesta = "YA SE HAN REGISTRADO LOS QRS DEL PROCESO " + idProceso;
            } else {
                tbPeticionCodigoQr.setStatusCodeRespuesta(responseQRVisa.getStatusCode());
                tbPeticionCodigoQr.setDescriptionRespuesta(responseQRVisa.getDescription());
                tbPeticionCodigoQr.setStatusRespuesta(responseQRVisa.getStatus());

                if (responseQRVisa.getStatus().equals("DONE")) {
                    byte[] bytes = Base64.decodeBase64(responseQRVisa.getFileResponse());
                    FileOutputStream fos = new FileOutputStream(directorio_tmp + tbPeticionCodigoQr.getNameFileProcessEnvio() + ".zip");
                    fos.write(bytes);
                    fos.close();
                    ZipInputStream zis = new ZipInputStream(new FileInputStream(directorio_tmp + tbPeticionCodigoQr.getNameFileProcessEnvio() + ".zip"));
                    System.out.println("Archivo ZIP Decodificado");
                    ZipEntry salida = zis.getNextEntry();
                    FileOutputStream archivoTxt = new FileOutputStream(directorio_tmp + salida.getName());
                    int leer;
                    byte[] buffer = new byte[1024];
                    while (0 < (leer = zis.read(buffer))) {
                        archivoTxt.write(buffer, 0, leer);
                    }
                    archivoTxt.close();
                    zis.closeEntry();
                    System.out.println("Fin Extracción de Archivo del ZIP : " + salida.getName());
                    String cadena;
                    FileReader f = new FileReader(directorio_tmp + salida.getName());
                    BufferedReader b = new BufferedReader(f);
                    while ((cadena = b.readLine()) != null) {
                        String valores[] = cadena.split("\\|");
                        
                        String hql3 = """
							from TbCodigoQrVisanet tbCodigoQrVisanet
							where tbCodigoQrVisanet.idCorrRecfac = :idCorrRecfac""";
                        
                        tbCodigoQrVisanet = (TbCodigoQrVisanet) s.createQuery(hql3, TbCodigoQrVisanet.class)
                    		.setParameter("idCorrRecfac", new Long(valores[0]))
                            .uniqueResult();
                        
                        if (tbCodigoQrVisanet != null) {
                            if (tbCodigoQrVisanet.getImagen() == null) {
                                tbCodigoQrVisanet.setImagen(valores[1]);
                                tbCodigoQrVisanet.setIdEstadoImagenCodigoQrT(Parametro.idEstadoImagenCodigoQR_GENERADA.getVal());
                                s.merge(tbCodigoQrVisanet);
                                s.flush();
                            }
                        }
                    }
                    b.close();
                    respuesta = responseQRVisa.getStatus();
                    tbPeticionCodigoQr.setFechaRespuesta(Calendar.getInstance().getTime());
                    tbPeticionCodigoQr.setIdUsuarioEnvio(servicioUsuario.getDniUsuario());
                    s.merge(tbPeticionCodigoQr);
                    s.flush();
                    File archivoTxtE = new File(directorio_tmp + salida.getName() + ".txt");
                    if (archivoTxtE.exists()) {
                        System.out.println("SE ELIMIN&Oacute; ARCHIVO TEXT TEMPORAL: " + archivoTxtE.delete());
                    }
                    File archivoZip = new File(directorio_tmp + salida.getName() + ".zip");
                    if (archivoZip.exists()) {
                        System.out.println("SE ELIMIN&Oacute; ARCHIVO ZIP TEMPORAL: " + archivoZip.delete());
                    }
                } else {
                    respuesta = "STATUS DE PROCESO : " + responseQRVisa.getStatus();
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return respuesta;
    }
    
    @Override
    public Boolean actualizarAfiliacionesPagoProgramado(Session s) throws Exception {
        List<TO_AfiliacionVisanet> lista;
        Boolean resp = false;
        return resp;
    }
    
    @Override
    public Boolean creacionCargosPagoProgramado(Session s) throws Exception {
        List<TbAfiliadoPagoProgramadoVisanet> lista;
        Boolean resp = false;
        return resp;
    }

    @Override
    public ResponseAfiliaciacionVisanet afiliarConTokenPagoProgramado(Session s) throws Exception {

        List<TO_AfiliacionVisanet> lista;
        ResponseAfiliaciacionVisanet afiliacion = null;
        TbAfiliadoPagoProgramadoVisanet tbAfiliadoPagoProgramadoVisanet;
        Boolean flagDesafiliados = false;
        try {
            lista = new ArrayList<TO_AfiliacionVisanet>();
            afiliacion = new ResponseAfiliaciacionVisanet();
            
            String hql = """
        		from TbDatosConexionPagoProgramado tbDatosConexionPagoProgramado
        		where tbDatosConexionPagoProgramado.flagHabilitado = :flagHabilitado
        		""";
            
            TbDatosConexionPagoProgramado tbDatosConexionPagoProgramado = (TbDatosConexionPagoProgramado) s.createQuery(hql, TbDatosConexionPagoProgramado.class)
        		.setParameter("flagHabilitado", Boolean.TRUE)
        		.uniqueResult();
            
            if (tbDatosConexionPagoProgramado == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ DATOS DE CONEXIÓN PAGO PROGRAMADO");
            }
            
            String tokenSeguridad = VisanetUtil.crearTokenSeguridad(tbDatosConexionPagoProgramado.getUrlSecurity(), tbDatosConexionPagoProgramado.getAccessKey(), tbDatosConexionPagoProgramado.getSecretKey());
            System.out.println(" tokenSeguridad = |" + tokenSeguridad + "|");
            System.out.println("*********************************************");
            
            String sesionVisa = VisanetUtil.crearSesionVisa(tbDatosConexionPagoProgramado.getUrlSesion() + tbDatosConexionPagoProgramado.getMerchant(), tokenSeguridad);
            System.out.println(" sesionVisa = |" + sesionVisa + "|");
            JSONObject jsonObject = JSONObject.fromObject(sesionVisa);
            String sessionKey = jsonObject.getString("sessionKey");
            Long expirationTime = jsonObject.getLong("expirationTime");
            System.out.println("sessionKey = " + sessionKey);
            System.out.println("expirationTime = " + expirationTime);
            
            Object correlativo = s.createNativeQuery("SELECT nextval('tb_afiliado_pago_programado_v_id_corr_afiliado_pago_program_seq')")
        		.uniqueResult();
            
            long idPedido = ((Long) correlativo).longValue();
            System.out.println("idPedido = " + idPedido);
            
            afiliacion.setIdPedido("" + idPedido);
            afiliacion.setMerchantId(tbDatosConexionPagoProgramado.getMerchant());
            afiliacion.setSessionKey(sessionKey);
            afiliacion.setUserToken("TOKEN" + idPedido);
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return afiliacion;
    }
    
    @Override
    public String obtenerLibreriaJSVisa(Session s) throws Exception {

        String libreria = "";
        try {
        	
        	String hql = """
				from TbDatosConexionPagoProgramado tbDatosConexionPagoProgramado
				where tbDatosConexionPagoProgramado.flagHabilitado = :flagHabilitado
				""";
        	
        	TbDatosConexionPagoProgramado tbDatosConexionPagoProgramado = (TbDatosConexionPagoProgramado) s.createQuery(hql, TbDatosConexionPagoProgramado.class)
    			.setParameter("flagHabilitado", Boolean.TRUE)
    			.uniqueResult();
            
            if (tbDatosConexionPagoProgramado == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ DATOS DE CONEXIÓN PAGO PROGRAMADO");
            }
            
            libreria = tbDatosConexionPagoProgramado.getUrlLibreriaJS();
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return libreria;
    }
    
    private void updateEstadoImagenQR(Session s, Long idCorrCodigoQr, String idEstadoImagenQr) throws Exception {
        if(s != null) {
            TbCodigoQrVisanet tbCodigoQrVisanet = (TbCodigoQrVisanet) s.createNamedQuery("TbCodigoQrVisanet.findByIdCorrCodigoQr")
                .setParameter("idCorrCodigoQr", idCorrCodigoQr)
                .uniqueResult();
            if(tbCodigoQrVisanet == null){
                throw new ExceptionComercial("");
            }
            tbCodigoQrVisanet.setIdEstadoImagenCodigoQrT(idEstadoImagenQr);
            s.merge(tbCodigoQrVisanet);
            s.flush();
        }
    }
}
