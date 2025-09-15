package catastro.business;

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
import pojo.entity.BeanSectoresComerciales;
import pojo.entity.ConexionesAgua;
import pojo.entity.ca_TableBeanBinding_ObjetoTipo;
import to.TO_Ciclos;
import to.TO_Consulta;
import to.TO_SectorServicio;

/**
 *
 * @author pablojesus
 */
public interface BusinessAdministrarTablasLocal {
	
	public void guardarTbSectorAgua(TbSectorAgua tbSectorAgua) throws Exception;
	
	public boolean existeTbSectorAguaPK(TbSectorAguaPK tbSectorAguaPK);
	
	public boolean existeTbZona(TbZona tbZona);

    public Boolean registrarCliente(TbCliente tbCliente, TbClienteDireccion tbClienteDireccion, TbSuministro tbSuministro) throws exceptions.ExceptionAdministrarCliente, Exception;

    public TbCliente buscarCliente(TbClientePK tbClientePK) throws Exception;

    public Boolean actualizarCliente(TbCliente tbCliente, TbClienteDireccion tbClienteDireccion, TbSuministro tbSuministro) throws exceptions.ExceptionAdministrarCliente, Exception;

    public TbClienteDireccion actualizarClienteDireccion(TbClienteDireccion tbClienteDireccion) throws exceptions.ExceptionAdministrarCliente;

    public TbClienteDireccion registrarClienteDireccion(TbClienteDireccion tbClienteDireccion) throws Exception;

    public TbClienteDireccion buscarClienteDireccion(Long idDireccionCliente);

    public void guardarServicio(TbServicio tbServicio) throws Exception;

    public void actualizarServicio(TbServicio tbServicio) throws Exception;

    public TbServicio buscarServicio(int num_servicio);

    public void eliminarServicio(TbServicio tbServicio) throws Exception;

    public List<TbServicio> obtenerTodosServicios();

    public boolean guardarTbCiclo(TbCiclo tbCiclo) throws Exception;

    public boolean actualizarTbCiclo(TbCiclo tbCiclo) throws Exception;

    public boolean eliminarTbCiclo(TbCiclo tbCiclo) throws Exception;

    public boolean guardarTbCicloMedicion(TbCicloMedicion tbCicloMedicion) throws Exception;

    public boolean actualizarTbCicloMedicion(TbCicloMedicion tbCicloMedicion) throws Exception;

    public boolean eliminarTbCicloMedicion(TbCicloMedicion tbCicloMedicion) throws Exception;   

    public TbCiclo buscarTbCiclo(TbCicloPK tbCicloPK);

    public TbCicloMedicion buscarTbCicloMedicion(TbCicloMedicionPK tbCicloMedicionPK);

    public List<TbGrupo> listarGrupos();

    public boolean guardarTbGrupo(TbGrupo tbGrupo) throws ExceptionAdministrarTablas;

    public TbGrupo buscarTbGrupo(int numGrupo);

    public boolean actualizarTbGrupo(TbGrupo tbGrupo) throws ExceptionAdministrarTablas;

    public boolean eliminarTbGrupo(TbGrupo tbGrupo) throws ExceptionAdministrarTablas;

    public String consultaDirectaSQL(String consulta, List<TO_Consulta> parametros) throws Exception;

    public List<TbSectorComercial> buscaSectoresComerciales(int idProvincia, int idDistrito) throws Exception;
    
    public List<TbSectorOperacional> buscaSectoresOperacionales(int idProvincia, int idDistrito) throws Exception;

    public List<ca_TableBeanBinding_ObjetoTipo> buscaSituacionConexion(String nombreColumna) throws Exception;

    public boolean guardaSectorComercial(TbSectorComercial tbSectorComercial) throws Exception;

    public TbSectorComercial buscaSectorComercial(TbSectorComercialPK tbSectorComercialPK) throws Exception;
    
    public boolean eliminaSectorComercial(TbSectorComercialPK tbSectorComercialPK) throws Exception;

    public void guardarTbManzana(TbManzana tbManzana) throws Exception;

    public void actualizarTbManzana(TbManzana tbManzana) throws Exception;

    public TbManzana buscarTbManzana(TbManzanaPK tbManzanaPK);

    public void guardarTbVia(TbVia tbVia) throws Exception;

    public void actualizarTbVia(TbVia tbVia) throws Exception;

    public void guardarTbZona(TbZona tbZona) throws Exception;

    public void actualizarTbZona(TbZona tbZona) throws Exception;    
    
    //ciclos
    
    public List<TbCiclo> listarCiclos();

    public List<TbCicloMedicion> listarCiclosMedicion();

    public List<TbCiclo> listarCiclos(int provincia, int distrito) throws Exception;
    
    public List<TO_Ciclos> getCiclos(int provincia, int distrito) throws Exception;

    public List<TbCicloMedicion> buscarCiclosMedicionProvinciaDistrito(int id_provincia, int id_distrito, int idCiclo, TbPeriodoPK tbPeriodoPK) throws Exception;
    
    public int numeroCiclosPorProvinciaDistrito(int idProvincia, int idDistrito)throws Exception;
    
    //===================
    
    public TO_SectorServicio buscarSectorAgua(int idProvincia, int idDistrito, int numSectorAgua) throws RuntimeException;

    public TO_SectorServicio buscarSectorDesague(int idProvincia, int idDistrito, int numSectorDesague) throws RuntimeException;

    
    public List<TO_SectorServicio> buscarTodosSectorAgua() throws RuntimeException;

    public List<TO_SectorServicio> buscarTodosSectorDesague() throws RuntimeException;

    public void registrarSectorAgua(TbSectorAgua tbSectorAgua) throws RuntimeException;

    public void actualizarSectorAgua(TbSectorAgua tbSectorAgua) throws RuntimeException;

    public void guardarSectorCalidadAgua(TbSectorCalidadAgua tbSectorCalidadAgua) throws RuntimeException;

    public void registrarSectorDesague(TbSectorDesague tbSectorDesague) throws RuntimeException;

    public void actualizarSectorDesague(TbSectorDesague tbSectorDesague) throws RuntimeException;

    public void eliminarSectorAgua(TbSectorAgua tbSectorAgua) throws RuntimeException;

    public void eliminarSectorDesague(TbSectorDesague tbSectorDesague) throws RuntimeException;

    public List<TbCiiu> listarTbCiius() throws RuntimeException;

    public TbCiiu buscarTbCiiu(TbCiiuPK tbCiiuPK) throws Exception;

    public void registrarTbCiiu(TbCiiu tbCiiu) throws Exception;

    public void actualizarTbCiiu(TbCiiu tbCiiu) throws Exception;

    public void eliminarTbCiiu(TbCiiu tbCiiu) throws Exception;

    public void guardarRutaReparto(TbRutaReparto tbRutaReparto) throws Exception;

    public void editarRutaReparto(TbRutaReparto tbRutaReparto) throws Exception ;

    public void eliminarRutaReparto(TbRutaReparto tbRutaReparto) throws Exception;
    
    public Integer cantSecuencia_RutaReparto(int numCorreRutaReparto) throws Exception;
    
    public boolean veriProvDisSecMzn( int id_provincia, int id_distrito,  int id_sector_comercial, int id_manzana) throws Exception;
    
    public boolean veriProvDisSec( int id_provincia, int id_distrito, int id_sector_comercial) throws Exception ;
    
    public List<TbSectorCalidadAgua> buscarSectorCalidadAgua(int idProvincia, int idDistrito) throws Exception;
    
    public List<TO_SectorServicio> buscarTodosSectorCalidadAgua() throws RuntimeException;
    
    public TO_SectorServicio buscarSectorCalidadAguaByNumSector(int numSectorCalidadAgua) throws RuntimeException;
    
    public List<ConexionesAgua> buscarConexionesAgua() throws Exception;
    
    public List<BeanSectoresComerciales> buscarSectoresComerciales(int idProvincia, int idDistrito, int idCiclo) throws Exception;
    
    public void registrarClienteOficinaVirtual(TbClienteOficinaVirtual tbClienteOficinaVirtual) throws exceptions.ExceptionAdministrarCliente, Exception;
    
}
