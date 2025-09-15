package catastro.dao;

import comercial.entity.TbCiclo;
import comercial.entity.TbCicloMedicion;
import comercial.entity.TbCicloMedicionPK;
import comercial.entity.TbCicloPK;
import comercial.entity.TbCiiu;
import comercial.entity.TbCiiuPK;
import comercial.entity.TbCliente;
import comercial.entity.TbClienteDireccion;
import comercial.entity.TbClienteOficinaVirtual;
import comercial.entity.TbClientePK;
import comercial.entity.TbGrupo;
import comercial.entity.TbManzana;
import comercial.entity.TbManzanaPK;
import comercial.entity.TbPeriodoPK;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorAguaPK;
import comercial.entity.TbSectorCalidadAgua;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbSectorComercialPK;
import comercial.entity.TbSectorDesague;
import comercial.entity.TbSectorOperacional;
import comercial.entity.TbServicio;
import comercial.entity.TbSuministro;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import exceptions.ExceptionAdministrarTablas;
import java.util.List;
import org.hibernate.Session;
import pojo.Grupo;
import pojo.entity.ca_TableBeanBinding_ObjetoTipo;
import to.TO_Ciclos;
import to.TO_Consulta;

/**
 *
 * @author pablojesus
 */
public interface AdministrarTablasDAOLocal {
	
	public void guardarTbSectorAgua(Session s, TbSectorAgua tbSectorAgua) throws Exception;
	
	public boolean existeTbSectorAgua(Session s, TbSectorAguaPK tbSectorAguaPK);
	
	public boolean existeTbZona(Session s, TbZona tbZona);

    public String guardarCliente(Session sesion, TbCliente tbCliente, TbClienteDireccion tbClienteDireccion, TbSuministro tbSuministro) throws Exception;

    public TbClienteDireccion guardarClienteDireccion(Session s, TbClienteDireccion tbClienteDireccion) throws Exception;

    public TbClienteDireccion actualizaClienteDireccion(Session s, TbClienteDireccion tbClienteDireccion) throws Exception;

    public TbCliente buscarCliente(Session sesion, TbClientePK tbClientePK) throws RuntimeException;

    public void actualizarCliente(Session sesion, TbCliente tbCliente, TbClienteDireccion tbClienteDireccion, TbSuministro tbSuministro) throws Exception;

    public List<TbCliente> buscarClientes(Session sesion, String nombre_cliente, String id_tipo_documento_t, String id_cliente) throws Exception;

    public TbClienteDireccion buscarClienteDireccion(Session s, Long idDireccionCliente);

    public void guardarServicio(Session s, TbServicio tbServicio) throws Exception;

    public void actualizarServicio(Session s, TbServicio tbServicio) throws Exception;

    public TbServicio buscarServicio(Session s, int num_servicio);

    public void eliminarServicio(Session s, TbServicio tbServicio) throws Exception;

    public List<TbServicio> obtenerTodosServicios(Session s);

    public int buscarSiguienteIdCiclo(Session s, TbCicloPK tbCicloPK) throws Exception;

    public boolean guardarTbCiclo(Session s, TbCiclo tbCiclo) throws Exception;

    public boolean actualizarTbCiclo(Session s, TbCiclo tbCiclo) throws Exception;

    public boolean eliminarTbCiclo(Session s, TbCiclo tbCiclo) throws Exception;

    public boolean guardarTbCicloMedicion(Session s, TbCicloMedicion tbCicloMedicion) throws Exception;

    public boolean actualizarTbCicloMedicion(Session s, TbCicloMedicion tbCicloMedicion) throws Exception;

    public boolean eliminarTbCicloMedicion(Session s, TbCicloMedicion tbCicloMedicion) throws Exception;

    public List<TbCiclo> listarCiclos(Session s);

    public List<TbCiclo> listarCiclos(Session s, int provincia, int distrito) throws Exception;

    public List<TO_Ciclos> getCiclos(Session s, int provincia, int distrito) throws Exception;

    public List<TbCicloMedicion> listarCiclosMedicion(Session s);

    public TbCiclo buscarTbCiclo(Session s, TbCicloPK tbCicloPK);

    public TbCicloMedicion buscarTbCicloMedicion(Session s, TbCicloMedicionPK tbCicloMedicionPK);

    public List<TbGrupo> listarTbGrupos(Session s);

    public List<Grupo> listarGrupos(Session sesion) throws Exception;    

    public boolean guardarTbGrupo(Session s, TbGrupo tbGrupo) throws ExceptionAdministrarTablas;

    public TbGrupo buscarTbGrupo(Session s, int numGrupo);

    public boolean actualizarTbGrupo(Session s, TbGrupo tbGrupo) throws ExceptionAdministrarTablas;

    public boolean eliminarTbGrupo(Session s, TbGrupo tbGrupo) throws ExceptionAdministrarTablas;

    public String consultaDirectaSQL(Session sesion, String consulta, List<TO_Consulta> parametros) throws Exception;

    //Sector Comercial
    public List<TbSectorComercial> buscaSectoresComerciales(Session s, int idProv, int idDist) throws Exception;
    
    public List<TbSectorOperacional> buscaSectoresOperacionales(Session s, int idProv, int idDist) throws Exception;

    public List<ca_TableBeanBinding_ObjetoTipo> buscaSituacionConexion(Session s, String nombreColumna) throws Exception;

    public TbSectorComercial buscaSectorComercial(Session s, TbSectorComercialPK tbSectorComercialPK) throws Exception;
    
    public boolean guardaSectorComercial(Session s, TbSectorComercial tbSectorComercial) throws Exception;

    public boolean eliminaSectorComercial(Session s, TbSectorComercialPK tbSectorComercialPK) throws Exception;

    public void guardarTbManzana(Session s, TbManzana tbManzana) throws Exception;

    public void actualizarTbManzana(Session s, TbManzana tbManzana) throws Exception;

    public TbManzana buscarTbManzana(Session s, TbManzanaPK tbManzanaPK);

    public void actualizarTbVia(Session s, TbVia tbVia) throws Exception;

    public void guardarTbVia(Session s, TbVia tbVia) throws Exception;

    public void guardarTbZona(Session s, TbZona tbZona) throws Exception;

    public void actualizarTbZona(Session s, TbZona tbZona) throws Exception;

    public List<TbCicloMedicion> buscarCiclosMedicionProvinciaDistrito(Session sesion, TbPeriodoPK tbPeriodoPK, int id_provincia, int id_distrito, int idCiclo) throws Exception;

    public TbSectorAgua buscarSectorAgua(Session session, int id_provincia, int id_distrito, int numSectorAgua) throws RuntimeException;

    public List<TbSectorAgua> buscarTodosSectorAgua(Session session) throws RuntimeException;

    public List<TbSectorAgua> buscarTodosSectorAgua(Session session, int idProvincia) throws RuntimeException;

    public List<TbSectorAgua> buscarTodosSectorAgua(Session session, int id_provincia, int id_distrito) throws RuntimeException;

    public TbSectorDesague buscarSectorDesague(Session session, int id_provincia, int id_distrito, int numSectorDesague) throws RuntimeException;

    public List<TbSectorDesague> buscarTodosSectorDesague(Session session) throws RuntimeException;

    public List<TbSectorDesague> buscarTodosSectorDesague(Session session, int idProvincia) throws RuntimeException;

    public List<TbSectorDesague> buscarTodosSectorDesague(Session session, int id_provincia, int id_distrito) throws RuntimeException;

    public void registrarSectorDesague(Session session, TbSectorDesague tbSectorDesague) throws RuntimeException;

    public void actualizarSectorDesague(Session session, TbSectorDesague tbSectorDesague) throws RuntimeException;

    public void eliminarSectorDesague(Session session, TbSectorDesague tbSectorDesague) throws RuntimeException;

    public void registrarSectorAgua(Session s, TbSectorAgua tbSectorAgua) throws RuntimeException;

    public void actualizarSectorAgua(Session s, TbSectorAgua tbSectorAgua) throws RuntimeException;

    public void guardarSectorCalidadAgua(Session session, TbSectorCalidadAgua tbSectorCalidadAgua) throws RuntimeException;
    
    public void eliminarSectorAgua(Session s, TbSectorAgua tbSectorAgua) throws RuntimeException;
    
    public List<TbCiiu> listarTbCiius(Session s) throws RuntimeException;
    
    public TbCiiu buscarTbCiiu(Session s,TbCiiuPK tbCiiuPK) throws Exception;
    
    public void registrarTbCiiu(Session session, TbCiiu tbCiiu) throws Exception;
    
    public void actualizarTbCiiu(Session session, TbCiiu tbCiiu) throws Exception;
    
    public void eliminarTbCiiu(Session session, TbCiiu tbCiiu) throws Exception;
    
     public void guardarRutaReparto(Session s, TbRutaReparto tbRutaReparto) throws Exception;

    public void editarRutaReparto(Session s, TbRutaReparto tbRutaReparto) throws Exception;

    public void eliminarRutaReparto(Session s, TbRutaReparto tbRutaReparto) throws Exception;
    
    public Integer cantSecuencia_RutaReparto(Session s, int numCorreRutaReparto) throws Exception;
        
    public boolean veriProvDisSec(Session s, int id_provincia, int id_distrito, int id_sector_comercial) throws Exception;
    
    public boolean veriProvDisSecMzn(Session s, int id_provincia, int id_distrito,  int id_sector_comercial, int id_manzana) throws Exception;
    
    public int numeroCiclosPorProvinciaDistrito(Session s, int idProvincia, int idDistrito) throws Exception;
    
    public List<TbSectorAgua> buscarSectorAguaBySectorCalidad(Session s, int idSectorCalidadAgua) throws RuntimeException;
    
    public List<TbSectorCalidadAgua> buscarTodosSectorCalidadAgua(Session session) throws RuntimeException;

    public List<TbSectorCalidadAgua> buscarTodosSectorCalidadAgua(Session session, int idProvincia) throws RuntimeException;

    public List<TbSectorCalidadAgua> buscarTodosSectorCalidadAgua(Session session, int id_provincia, int id_distrito) throws RuntimeException;
    
    public TbSectorCalidadAgua buscarSectorCalidadAguaByNumSector(Session session, int numSectorCalidadAgua) throws RuntimeException;

    public void registrarClienteOficinaVirtual(Session sesion, TbClienteOficinaVirtual tbClienteOficinaVirtual) throws Exception;
}
