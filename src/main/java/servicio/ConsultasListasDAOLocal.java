/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package servicio;

import comercial.entity.TbAmbitoTarifario;
import comercial.entity.TbAvanceCicloConsumoImporte;
import comercial.entity.TbCategoria;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPozo;
import comercial.entity.TbRecaudador;
import comercial.entity.TbReclamoMedioProbatorio;
import comercial.entity.TbResponsableReclamosProblemas;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbServicio;
import comercial.entity.TbSuministroSubsidiado;
import comercial.entity.TbZonal;
import comercial.entity.TbZonalCoordinadorComercial;
import comercial.entity.TbZonalJefe;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
public interface ConsultasListasDAOLocal {

    public TbPeriodo obtenerPeriodoActual(Session s) throws Exception;

    public List<TbCategoria> obtenerListaCategorias_E(Session s) throws Exception;

    public List<TbServicio> obtenerListaServicioMantenimiento(Session s) throws Exception;

    public List<TbSectorComercial> obtenerSectoresComerciales(Session s, int idProvincia, int idDistrito) throws Exception;

    public List<TbAmbitoTarifario> obtenerListaAmbitosTarifarios(Session s) throws Exception;

    public List<TbAvanceCicloConsumoImporte> obtenerListaAvanceCicloConsumoImportes(Session s, int idProvincia, int idDistrito, TbPeriodo tbPeriodo) throws Exception;

    public List<TbPozo> obtenerPozosAgua(Session s, int idProvincia, int idDistrito) throws Exception;
    
    public List<TbPozo> obtenerPozosAguaNoLiquidadosPorDespachador(Session s, String dniDespachador,int idProvincia,int idDistrito,String fechaDespacho) throws Exception;
    
    public List<TbZonalJefe> obtenerListaJefesZonales(Session s) throws Exception;
    
    public List<TbZonal> obtenerListaZonales(Session s) throws Exception;
    
    public List<TbZonalCoordinadorComercial> obtenerCoordinadoresComercialesZonales(Session s) throws Exception;    
    
    public List<TbReclamoMedioProbatorio> obtenerListaMediosProbatorios(Session s) throws Exception;
    
    public List<TbResponsableReclamosProblemas> obtenerListasResponsablesReclamosProblemas(Session s) throws Exception;
    
    public List<TbRecaudador> obtenerRecaudadores(Session s) throws Exception;
    
    public List<TbSuministroSubsidiado> obtenerSuministrosSubsidiados(Session s) throws Exception;
    
}
