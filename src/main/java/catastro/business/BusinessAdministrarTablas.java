/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.business;

import catastro.dao.AdministrarTablasDAOLocal;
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
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbGrupo;
import comercial.entity.TbManzana;
import comercial.entity.TbManzanaPK;
import comercial.entity.TbPeriodoPK;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorCalidadAgua;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbSectorComercialPK;
import comercial.entity.TbSectorDesague;
import comercial.entity.TbSectorOperacional;
import comercial.entity.TbServicio;
import comercial.entity.TbSuministro;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionAdministrarCliente;
import exceptions.ExceptionAdministrarTablas;
import exceptions.ExceptionComercial;
import helper.Utiles_Convert_Entidad_TO;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import medicion.business.AdministrarPadronLecturasBusinessLocal;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.BeanSectoresComerciales;
import pojo.ConexionesAgua;
import pojo.ca_TableBeanBinding_ObjetoTipo;
import seguridad.servicios.ServicioUsuario;
import to.TO_Ciclos;
import to.TO_Consulta;
import to.TO_SectorServicio;

/**
 *
 * @author pablojesus
 */
public class BusinessAdministrarTablas implements BusinessAdministrarTablasLocal {

    @Autowired
    private AdministrarPadronLecturasBusinessLocal administrarPadronLecturasBusinessLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    private AdministrarTablasDAOLocal administrarTablasDAOLocal;
    
    @Override
    public Boolean registrarCliente(TbCliente tbCliente, TbClienteDireccion tbClienteDireccion, TbSuministro tbSuministro) throws exceptions.ExceptionAdministrarCliente, Exception {
        //1 DNI 2 RUC 3 EXTRANJ 9 CORREO PRO.DIS
        System.out.println("========= registrarCliente");
        TbClientePK tbPk = tbCliente.getTbClientePK();
        Session s = null;

        if (tbPk.getIdTipoDocumentoT().trim().compareToIgnoreCase(Parametro.IdTipoDocumentoT_DNI.toString()) == 0) {
            if (tbPk.getIdCliente().length() != Parametro.cantidadDigitos_DNI.getInt()) throw new exceptions.ExceptionAdministrarCliente("EL DOCUMENTO DEL CLIENTE DEBE TENER "+Parametro.cantidadDigitos_DNI.getInt()+" CARACTERES");            
            if (tbCliente.getNombreCliente().length() == 0) throw new exceptions.ExceptionAdministrarCliente("EL NOMBRE DEL CLIENTE NO PUEDE SER VACIO");
            if (tbCliente.getApellidoPaterno().length() == 0) throw new exceptions.ExceptionAdministrarCliente("EL APELLIDO PATERNO DEL CLIENTE NO PUEDE SER VACIO");            
            if (tbCliente.getApellidoMaterno().length() == 0) throw new exceptions.ExceptionAdministrarCliente("EL APELLIDO MATERNO DEL CLIENTE NO PUEDE SER VACIO");            
        }

        if (tbPk.getIdTipoDocumentoT().trim().compareToIgnoreCase(Parametro.IdTipoDocumentoT_RUC.toString()) == 0) {
            if (tbPk.getIdCliente().length() != Parametro.cantidadDigitos_RUC.getInt()) {
                throw new exceptions.ExceptionAdministrarCliente("EL DOCUMENTO DEL CLIENTE DEBE TENER "+Parametro.cantidadDigitos_RUC.getInt()+" CARACTERES");
            }
            if (!helper.Funciones.isValidoRUC(tbPk.getIdCliente())) {
                throw new exceptions.ExceptionAdministrarCliente("EL N&Uacute;MERO DE RUC NO ES VALIDO");
            }
            if (tbCliente.getNombreCliente().length() == 0) {
                throw new exceptions.ExceptionAdministrarCliente("LA RAZON SOCIAL DEL CLIENTE NO PUEDE SER VACIO");
            }
            if (tbCliente.getApellidoPaterno() != null && tbCliente.getApellidoPaterno().trim().length() > 0) {
                throw new exceptions.ExceptionAdministrarCliente("EL APELLIDO PATERNO NO DEBE SER INGRESADO");
            }
            if (tbCliente.getApellidoMaterno() != null && tbCliente.getApellidoMaterno().trim().length() > 0) {
                throw new exceptions.ExceptionAdministrarCliente("EL APELLIDO MATERNO NO DEBE SER INGRESADO");
            }
        }
        //IMPLEMENTAR RESTRICCIONES PARA LOS DEMAS CASOS
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.guardarCliente(s, tbCliente, tbClienteDireccion, tbSuministro);
        } catch (Exception he) {
            throw new exceptions.ExceptionAdministrarCliente("CLIENTE NO GUARDADO:" + he.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }

        return true;

    }

    @Override
    public TbCliente buscarCliente(TbClientePK tbClientePK) throws Exception {
        Session s = null;
        TbCliente buscarCliente = null;
        try {
            s = Sesion.getSesionComercial();
            buscarCliente = administrarTablasDAOLocal.buscarCliente(s, tbClientePK);
        } finally {
            Sesion.cerrarSession(s);
        }
        return buscarCliente;
    }

    @Override
    public Boolean actualizarCliente(TbCliente tbCliente, TbClienteDireccion tbClienteDireccion, TbSuministro tbSuministro) throws exceptions.ExceptionAdministrarCliente, Exception {
        System.out.println("========= actualizarCliente");
        TbClientePK tbClientePK = tbCliente.getTbClientePK();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbCliente buscarCliente = administrarTablasDAOLocal.buscarCliente(s, tbClientePK);
            if (buscarCliente == null) {
                throw new ExceptionAdministrarCliente("NO EXISTE CLIENTE");
            }
            s.clear();
            administrarTablasDAOLocal.actualizarCliente(s, tbCliente, tbClienteDireccion, tbSuministro);
        } catch (Exception he) {
             throw new exceptions.ExceptionAdministrarCliente("CLIENTE NO GUARDADO:" + he.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        return true;
    }

    @Override
    public TbClienteDireccion actualizarClienteDireccion(TbClienteDireccion tbClienteDireccion) throws exceptions.ExceptionAdministrarCliente {
        Long idDireccionCliente = tbClienteDireccion.getIdDireccionCliente();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbClienteDireccion buscarClienteDireccion = administrarTablasDAOLocal.buscarClienteDireccion(s, idDireccionCliente);
            if (buscarClienteDireccion == null) {
                throw new exceptions.ExceptionAdministrarCliente("CLIENTE DIRECCI&Oacute;N NO EXISTE, IMPOSIBLE ACTUALIZAR");
            }
            administrarTablasDAOLocal.actualizaClienteDireccion(s, tbClienteDireccion);
        } catch (Exception e) {
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbClienteDireccion;
    }

    @Override
    public TbClienteDireccion registrarClienteDireccion(TbClienteDireccion tbClienteDireccion) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.guardarClienteDireccion(s, tbClienteDireccion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbClienteDireccion;
    }

    @Override
    public TbClienteDireccion buscarClienteDireccion(Long idDireccionCliente) {
        Session s = null;
        TbClienteDireccion buscarClienteDireccion = null;
        try {
            s = Sesion.getSesionComercial();
            buscarClienteDireccion = administrarTablasDAOLocal.buscarClienteDireccion(s, idDireccionCliente);
        } catch (Exception ex) {
        } finally {
            Sesion.cerrarSession(s);
        }
        return buscarClienteDireccion;
    }

    @Override
    public void guardarServicio(TbServicio tbServicio) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.guardarServicio(s, tbServicio);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void actualizarServicio(TbServicio tbServicio) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.actualizarServicio(s, tbServicio);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TbServicio buscarServicio(int num_servicio) {
        Session s = null;
        TbServicio tbServicio = null;
        try {
            s = Sesion.getSesionComercial();
            tbServicio = administrarTablasDAOLocal.buscarServicio(s, num_servicio);
        } finally {
            Sesion.cerrarSession(s);
        }
            return tbServicio;
    }

    @Override
    public void eliminarServicio(TbServicio tbServicio) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.eliminarServicio(s, tbServicio);;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public List<TbServicio> obtenerTodosServicios() {
        Session s = null;
        List<TbServicio> lista = new ArrayList<TbServicio>();
        try {
            s = Sesion.getSesionComercial();
            lista = administrarTablasDAOLocal.obtenerTodosServicios(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public boolean guardarTbCiclo(TbCiclo tbCiclo) throws Exception {
        Session s = null;
        boolean rpta = true;
        try {
            s = Sesion.getSesionComercial();
            TbCiclo buscarTbCiclo = administrarTablasDAOLocal.buscarTbCiclo(s, tbCiclo.getTbCicloPK());
            if (buscarTbCiclo == null) {
                rpta = this.administrarTablasDAOLocal.guardarTbCiclo(s, tbCiclo);
            } else {
                int idSiguiente = administrarTablasDAOLocal.buscarSiguienteIdCiclo(s, tbCiclo.getTbCicloPK());
                throw new ExceptionComercial("YA EXISTE UN CICLO CON ID " + tbCiclo.getTbCicloPK().getIdCiclo() + " INTENTE CON " + idSiguiente);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    @Override
    public boolean actualizarTbCiclo(TbCiclo tbCiclo) throws Exception {
        Session s = null;
        boolean rpta = true;
        try {
            s = Sesion.getSesionComercial();
            rpta = this.administrarTablasDAOLocal.actualizarTbCiclo(s, tbCiclo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    @Override
    public boolean eliminarTbCiclo(TbCiclo tbCiclo) throws Exception {
        Session s = null;
        boolean rpta = true;
        try {
            s = Sesion.getSesionComercial();
            rpta = this.administrarTablasDAOLocal.eliminarTbCiclo(s, tbCiclo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    @Override
    public boolean guardarTbCicloMedicion(TbCicloMedicion tbCicloMedicion) throws Exception {
        Session s = null;
        boolean rpta = true;
        try {
            s = Sesion.getSesionComercial();
            rpta = this.administrarTablasDAOLocal.guardarTbCicloMedicion(s, tbCicloMedicion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    @Override
    public boolean actualizarTbCicloMedicion(TbCicloMedicion tbCicloMedicion) throws Exception {
        Session s = null;
        boolean rpta = true;
        try {
            s = Sesion.getSesionComercial();
            rpta = this.administrarTablasDAOLocal.actualizarTbCicloMedicion(s, tbCicloMedicion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    @Override
    public boolean eliminarTbCicloMedicion(TbCicloMedicion tbCicloMedicion) throws Exception {
        Session s = null;
        boolean rpta = true;
        try {
            s = Sesion.getSesionComercial();
            rpta = this.administrarTablasDAOLocal.eliminarTbCicloMedicion(s, tbCicloMedicion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    @Override
    public List<TbCiclo> listarCiclos() {
        Session s = null;
        List<TbCiclo> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarTablasDAOLocal.listarCiclos(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbCicloMedicion> listarCiclosMedicion() {
        Session s = null;
        List<TbCicloMedicion> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarTablasDAOLocal.listarCiclosMedicion(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbCiclo buscarTbCiclo(TbCicloPK tbCicloPK) {
        Session s = null;
        TbCiclo lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarTablasDAOLocal.buscarTbCiclo(s, tbCicloPK);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbCicloMedicion buscarTbCicloMedicion(TbCicloMedicionPK tbCicloMedicionPK) {
        Session s = null;
        TbCicloMedicion lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarTablasDAOLocal.buscarTbCicloMedicion(s, tbCicloMedicionPK);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    //----------------------------------------------

    public void setadministrarTablasDAOLocal(AdministrarTablasDAOLocal administrarTablasDAOLocal) {
        this.administrarTablasDAOLocal = administrarTablasDAOLocal;
    }

    public AdministrarTablasDAOLocal getadministrarTablasDAOLocal() {
        return administrarTablasDAOLocal;
    }

    public AdministrarTablasDAOLocal getAdministrarTablasDAOLocal() {
        return administrarTablasDAOLocal;
    }

    public void setAdministrarTablasDAOLocal(AdministrarTablasDAOLocal administrarTablasDAOLocal) {
        this.administrarTablasDAOLocal = administrarTablasDAOLocal;
    }

    //**************/
    @Override
    public List<TbGrupo> listarGrupos() {
        Session s = null;
        List<TbGrupo> lista = new ArrayList<TbGrupo>();
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarTablasDAOLocal.listarTbGrupos(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbCiclo> listarCiclos(int provincia, int distrito) throws Exception {
        Session s = null;
        List<TbCiclo> lista = new ArrayList<TbCiclo>();
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarTablasDAOLocal.listarCiclos(s, provincia, distrito);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<TO_Ciclos> getCiclos(int provincia, int distrito) throws Exception {
        Session s = null;
        List<TO_Ciclos> lista = new ArrayList<TO_Ciclos>();
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarTablasDAOLocal.getCiclos(s, provincia, distrito);            
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }    

    @Override
    public boolean guardarTbGrupo(TbGrupo tbGrupo) throws ExceptionAdministrarTablas {
        Session s = null;
        boolean rpta = true;
        try {
            s = Sesion.getSesionComercial();
            rpta = administrarTablasDAOLocal.guardarTbGrupo(s, tbGrupo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    @Override
    public TbGrupo buscarTbGrupo(int numGrupo) {
        Session s = null;
        TbGrupo tbGrupo = null;
        try {
            s = Sesion.getSesionComercial();
            tbGrupo = administrarTablasDAOLocal.buscarTbGrupo(s, numGrupo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbGrupo;
    }

    @Override
    public boolean actualizarTbGrupo(TbGrupo tbGrupo) throws ExceptionAdministrarTablas {
        Session s = null;
        boolean rpta = true;
        try {
            s = Sesion.getSesionComercial();
            rpta = administrarTablasDAOLocal.actualizarTbGrupo(s, tbGrupo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    @Override
    public boolean eliminarTbGrupo(TbGrupo tbGrupo) throws ExceptionAdministrarTablas {
        Session s = null;
        boolean rpta = true;
        try {
            s = Sesion.getSesionComercial();
            rpta = administrarTablasDAOLocal.eliminarTbGrupo(s, tbGrupo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    @Override
    public String consultaDirectaSQL(String consulta, List<TO_Consulta> parametros) throws Exception {
        Session s = null;
        String consultaSQL = "";
        try {
            s = Sesion.getSesionComercial();
            consultaSQL = administrarTablasDAOLocal.consultaDirectaSQL(s, consulta, parametros);
        } finally {
            Sesion.cerrarSession(s);
        }
        return consultaSQL;
    }

    @Override
    public List<TbSectorComercial> buscaSectoresComerciales(int idProvincia, int idDistrito) throws Exception {
        Session s = null;
        List<TbSectorComercial> lista = new ArrayList<TbSectorComercial>();
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarTablasDAOLocal.buscaSectoresComerciales(s, idProvincia, idDistrito);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<TbSectorOperacional> buscaSectoresOperacionales(int idProvincia, int idDistrito) throws Exception {
        Session s = null;
        List<TbSectorOperacional> lista = new ArrayList<TbSectorOperacional>();
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarTablasDAOLocal.buscaSectoresOperacionales(s, idProvincia, idDistrito);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<ca_TableBeanBinding_ObjetoTipo> buscaSituacionConexion(String nombreColumna) throws Exception{
        Session s = null;
        List<ca_TableBeanBinding_ObjetoTipo> lista = new ArrayList<ca_TableBeanBinding_ObjetoTipo>();
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarTablasDAOLocal.buscaSituacionConexion(s, nombreColumna);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbSectorComercial buscaSectorComercial(TbSectorComercialPK tbSectorComercialPK) throws Exception {
        Session s = null;
        TbSectorComercial tbSectorComercial = null;
        try {
            s = Sesion.getSesionComercial();
            tbSectorComercial = this.administrarTablasDAOLocal.buscaSectorComercial(s, tbSectorComercialPK);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSectorComercial;
    }
    
    @Override
    public boolean guardaSectorComercial(TbSectorComercial tbSectorComercial) throws Exception {
        Session s = null;
        boolean rpta = true;
        try {
            s = Sesion.getSesionComercial();
            rpta = this.administrarTablasDAOLocal.guardaSectorComercial(s, tbSectorComercial);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    @Override
    public boolean eliminaSectorComercial(TbSectorComercialPK tbSectorComercialPK) throws Exception {
        Session s = null;
        boolean rpta = true;
        try {
            s = Sesion.getSesionComercial();
            rpta = this.administrarTablasDAOLocal.eliminaSectorComercial(s, tbSectorComercialPK);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    @Override
    public void guardarTbManzana(TbManzana tbManzana) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.guardarTbManzana(s, tbManzana);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void actualizarTbManzana(TbManzana tbManzana) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.actualizarTbManzana(s, tbManzana);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TbManzana buscarTbManzana(TbManzanaPK tbManzanaPK) {
        Session s = null;
        TbManzana tbManzana = null;
        try {
            s = Sesion.getSesionComercial();
            tbManzana = administrarTablasDAOLocal.buscarTbManzana(s, tbManzanaPK);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbManzana;
    }

    @Override
    public void guardarTbVia(TbVia tbVia) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.guardarTbVia(s, tbVia);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void actualizarTbVia(TbVia tbVia) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.actualizarTbVia(s, tbVia);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void guardarTbZona(TbZona tbZona) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.guardarTbZona(s, tbZona);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void actualizarTbZona(TbZona tbZona) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbDistritoPK distPk = tbZona.getTbDistrito().getTbDistritoPK();
            TbSectorComercial tbSectComerc = administrarTablasDAOLocal.buscaSectorComercial(s, new TbSectorComercialPK(tbZona.getGidSectorComercial().intValue(), distPk.getIdProvincia(), distPk.getIdDistrito()));
            tbZona.setGidSectorComercial(tbSectComerc.getGidSectorComercial());
            administrarTablasDAOLocal.actualizarTbZona(s, tbZona);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public List<TbCicloMedicion> buscarCiclosMedicionProvinciaDistrito(int id_provincia, int id_distrito, int idCiclo, TbPeriodoPK tbPeriodoPK) throws Exception {        
        Session s = null;
        List<TbCicloMedicion> lista = new ArrayList<TbCicloMedicion>();
        try {
            s = Sesion.getSesionComercial();
            lista = administrarTablasDAOLocal.buscarCiclosMedicionProvinciaDistrito(s, tbPeriodoPK, id_provincia, id_distrito, idCiclo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public int numeroCiclosPorProvinciaDistrito(int idProvincia, int idDistrito)throws Exception{
        Session s = null;
        int numCiclos = 0;
        try {
            s = Sesion.getSesionComercial();
            numCiclos = administrarTablasDAOLocal.numeroCiclosPorProvinciaDistrito(s, idProvincia, idDistrito);
        } finally {
            Sesion.cerrarSession(s);
        }
        return numCiclos;
    }
    
    @Override
    public TO_SectorServicio buscarSectorAgua(int idProvincia, int idDistrito, int numSectorAgua) throws RuntimeException {
        Session s = null;
        TO_SectorServicio tO_SectorServicio = null;
        try {
            s = Sesion.getSesionComercial();
            TbSectorAgua tbSectorAgua = administrarTablasDAOLocal.buscarSectorAgua(s, idProvincia, idDistrito, numSectorAgua);
            tO_SectorServicio = Utiles_Convert_Entidad_TO.convierteSectorAguaATO_SectorServicio(tbSectorAgua);
        } finally {
            Sesion.cerrarSession(s);
        }
            return tO_SectorServicio;
    }

    @Override
    public TO_SectorServicio buscarSectorDesague(int idProvincia, int idDistrito, int numSectorDesague) throws RuntimeException {
        Session s = null;
        TO_SectorServicio tO_SectorServicio = null;
        try {
            s = Sesion.getSesionComercial();
            TbSectorDesague tbSectorDesague = administrarTablasDAOLocal.buscarSectorDesague(s, idProvincia, idDistrito, numSectorDesague);
            tO_SectorServicio = Utiles_Convert_Entidad_TO.convierteSectorDesagueATO_SectorServicio(tbSectorDesague);
        } finally {
            Sesion.cerrarSession(s);
        }
            return tO_SectorServicio;
    }

    @Override
    public List<TO_SectorServicio> buscarTodosSectorAgua() throws RuntimeException {
        List<TbSectorAgua> lista = null;
        List<TO_SectorServicio> listaTO = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            int idProvincia = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
            int idDistrito = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
            if (idProvincia == 0) {
                lista = administrarTablasDAOLocal.buscarTodosSectorAgua(s);
            } else {
                if (idDistrito == 0) {
                    lista = administrarTablasDAOLocal.buscarTodosSectorAgua(s, idProvincia);
                } else {
                    lista = administrarTablasDAOLocal.buscarTodosSectorAgua(s, idProvincia, idDistrito);
                }
            }
            listaTO = Utiles_Convert_Entidad_TO.convierteListaSectorAguaATO_SectorServicio(lista);
            Collections.sort(listaTO);
        } finally {
            Sesion.cerrarSession(s);
        }
            return listaTO;
    }
    
    @Override
    public List<TO_SectorServicio> buscarTodosSectorCalidadAgua() throws RuntimeException {
        List<TbSectorCalidadAgua> lista = null;
        List<TO_SectorServicio> listaTO = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            int idProvincia = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
            int idDistrito = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
            if (idProvincia == 0) {
                lista = administrarTablasDAOLocal.buscarTodosSectorCalidadAgua(s);
            } else if (idDistrito == 0) {
                lista = administrarTablasDAOLocal.buscarTodosSectorCalidadAgua(s, idProvincia);
            } else {
                lista = administrarTablasDAOLocal.buscarTodosSectorCalidadAgua(s, idProvincia, idDistrito);
            }
            listaTO = Utiles_Convert_Entidad_TO.convierteListaSectorCalidadAguaATO_SectorServicio(lista);
            Collections.sort(listaTO);
        } catch(Exception e){
            e.printStackTrace();
        }finally {
            Sesion.cerrarSession(s);
        }
        return listaTO;
    }

    @Override
    public List<TO_SectorServicio> buscarTodosSectorDesague() throws RuntimeException {
        List<TbSectorDesague> lista = null;
        List<TO_SectorServicio> listaTO = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            int idProvincia = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
            int idDistrito = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
            if (idProvincia == 0) {
                lista = administrarTablasDAOLocal.buscarTodosSectorDesague(s);
            } else {
                if (idDistrito == 0) {
                    lista = administrarTablasDAOLocal.buscarTodosSectorDesague(s, idProvincia);
                } else {
                    lista = administrarTablasDAOLocal.buscarTodosSectorDesague(s, idProvincia, idDistrito);
                }
            }
            listaTO = Utiles_Convert_Entidad_TO.convierteListaSectorDesagueATO_SectorServicio(lista);
            Collections.sort(listaTO);
        } finally {
            Sesion.cerrarSession(s);
        }
            return listaTO;
    }

    @Override
    public void registrarSectorAgua(TbSectorAgua tbSectorAgua) throws RuntimeException {
        Session s = null;
        Integer idSectorAgua = null;
        try {
            s = Sesion.getSesionComercial();
            String sql = "select max(num_sector_agua) from tb_sector_agua"
                    + " where id_provincia=" + tbSectorAgua.getTbSectorAguaPK().getIdProvincia()
                    + " and id_distrito=" + tbSectorAgua.getTbSectorAguaPK().getIdDistrito();
            Query query = s.createSQLQuery(sql);            
            Object object = query.uniqueResult();
            if(object == null){
                idSectorAgua = 1;
            }else{
                idSectorAgua = Integer.parseInt(object.toString());
                idSectorAgua ++;
            }
            tbSectorAgua.getTbSectorAguaPK().setNumSectorAgua(idSectorAgua);
            tbSectorAgua.setHabilitado(true);
            administrarTablasDAOLocal.registrarSectorAgua(s, tbSectorAgua);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void actualizarSectorAgua(TbSectorAgua tbSectorAgua) throws RuntimeException {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.actualizarSectorAgua(s, tbSectorAgua);
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public void guardarSectorCalidadAgua(TbSectorCalidadAgua tbSectorSectorCalidadAgua) throws RuntimeException {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.guardarSectorCalidadAgua(s, tbSectorSectorCalidadAgua);
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public void registrarSectorDesague(TbSectorDesague tbSectorDesague) throws RuntimeException {
        Session s = null;
        Integer idSectorDesague = null;
        try {
            s = Sesion.getSesionComercial();
            String sql = "select max(num_sector_desague) from tb_sector_desague"
                    + " where id_provincia=" + tbSectorDesague.getTbSectorDesaguePK().getIdProvincia()
                    + " and id_distrito=" + tbSectorDesague.getTbSectorDesaguePK().getIdDistrito();
            Query query = s.createSQLQuery(sql);            
            Object object = query.uniqueResult();
            if(object == null){
                idSectorDesague = 1;
            }else{
                idSectorDesague = Integer.parseInt(object.toString());
                idSectorDesague ++;
            }
            tbSectorDesague.getTbSectorDesaguePK().setNumSectorDesague(idSectorDesague);
            administrarTablasDAOLocal.registrarSectorDesague(s, tbSectorDesague);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void actualizarSectorDesague(TbSectorDesague tbSectorDesague) throws RuntimeException {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.actualizarSectorDesague(s, tbSectorDesague);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void eliminarSectorAgua(TbSectorAgua tbSectorAgua) throws RuntimeException {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.eliminarSectorAgua(s, tbSectorAgua);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void eliminarSectorDesague(TbSectorDesague tbSectorDesague) throws RuntimeException {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.eliminarSectorDesague(s, tbSectorDesague);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public List<TbCiiu> listarTbCiius() throws RuntimeException {
        List<TbCiiu> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarTablasDAOLocal.listarTbCiius(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbCiiu buscarTbCiiu(TbCiiuPK tbCiiuPK) throws Exception {
        Session s = null;
        TbCiiu tbCiiu = null;
        try {
            s = Sesion.getSesionComercial();
            tbCiiu = administrarTablasDAOLocal.buscarTbCiiu(s, tbCiiuPK);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbCiiu;
    }

    @Override
    public void registrarTbCiiu(TbCiiu tbCiiu) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.registrarTbCiiu(s, tbCiiu);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void actualizarTbCiiu(TbCiiu tbCiiu) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.actualizarTbCiiu(s, tbCiiu);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void eliminarTbCiiu(TbCiiu tbCiiu) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarTablasDAOLocal.eliminarTbCiiu(s, tbCiiu);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void guardarRutaReparto(TbRutaReparto tbRutaReparto) throws Exception {
        Session s = null;
        List<TbRutaReparto> listaRutas = null;
        try {
            s = Sesion.getSesionComercial();
            listaRutas = s.getNamedQuery("TbRutaReparto.findByProvinciaDistritoSectorComercial")
                    .setInteger("idProvincia", tbRutaReparto.getTbDistrito().getTbDistritoPK().getIdProvincia())
                    .setInteger("idDistrito", tbRutaReparto.getTbDistrito().getTbDistritoPK().getIdDistrito())
                    .setInteger("idSectorComercial", tbRutaReparto.getIdSectorComercial()).list();
            if(listaRutas!=null && !listaRutas.isEmpty()){
                for(TbRutaReparto temp : listaRutas){
                    if(temp.getNumRutaReparto()==tbRutaReparto.getNumRutaReparto()){
                        throw new ExceptionComercial("EL ID DE RUTA: "+tbRutaReparto.getNumRutaReparto()+" YA LO TIENE ASIGNADO OTRA RUTA DEL MISMO SECTOR COMERCIAL. DEBE ASIGNARLE OTRO ID.","1");
                    }
                }
            }
            this.administrarTablasDAOLocal.guardarRutaReparto(s, tbRutaReparto);
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public void editarRutaReparto(TbRutaReparto tbRutaReparto) throws Exception {
        Session s = null;
        Session sesionConsulta = null;
        List<TbRutaReparto> listaRutas = null;
        try {
            s = Sesion.getSesionComercial();
            sesionConsulta = Sesion.getSesionConsultasComercial();
            listaRutas = sesionConsulta.getNamedQuery("TbRutaReparto.findByProvinciaDistritoSectorComercial")
                    .setInteger("idProvincia", tbRutaReparto.getTbDistrito().getTbDistritoPK().getIdProvincia())
                    .setInteger("idDistrito", tbRutaReparto.getTbDistrito().getTbDistritoPK().getIdDistrito())
                    .setInteger("idSectorComercial", tbRutaReparto.getIdSectorComercial()).list();
            if(listaRutas!=null && !listaRutas.isEmpty()){
                for(TbRutaReparto temp : listaRutas){                    
                    if(!(temp.getIdCorrRutaReparto().equals(tbRutaReparto.getIdCorrRutaReparto())) && (temp.getNumRutaReparto()==tbRutaReparto.getNumRutaReparto())){
                        throw new ExceptionComercial("EL ID DE RUTA: "+tbRutaReparto.getNumRutaReparto()+" YA LO TIENE ASIGNADO OTRA RUTA DEL MISMO SECTOR COMERCIAL. DEBE ASIGNARLE OTRO ID.","1");
                    }
                }
            }
            this.administrarTablasDAOLocal.editarRutaReparto(s, tbRutaReparto);
        } finally {
            Sesion.cerrarSession(sesionConsulta);
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public void eliminarRutaReparto(TbRutaReparto tbRutaReparto) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            this.administrarTablasDAOLocal.eliminarRutaReparto(s, tbRutaReparto);
        } finally {
            Sesion.cerrarSession(s);
        }

    }
    @Override
    public Integer cantSecuencia_RutaReparto(int numCorreRutaReparto) throws Exception{
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            return administrarTablasDAOLocal.cantSecuencia_RutaReparto(s, numCorreRutaReparto);
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
   public boolean veriProvDisSec( int id_provincia, int id_distrito, int id_sector_comercial) throws Exception {
       Session s = null;
         try {
            s = Sesion.getSesionComercial();
            return administrarTablasDAOLocal.veriProvDisSec(s, id_provincia, id_distrito, id_sector_comercial);
        } finally {
            Sesion.cerrarSession(s);
        }
   }
   
    
    @Override
    public boolean veriProvDisSecMzn( int id_provincia, int id_distrito,  int id_sector_comercial, int id_manzana) throws Exception{
       Session s = null;
         try {
            s = Sesion.getSesionComercial();
            return administrarTablasDAOLocal.veriProvDisSecMzn(s, id_provincia, id_distrito, id_sector_comercial, id_manzana);
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public List<TbSectorCalidadAgua> buscarSectorCalidadAgua(int idProvincia, int idDistrito) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            Map condiciones = new HashMap();
            condiciones.put("tbDistrito", new TbDistrito(idProvincia, idDistrito));
            List<TbSectorCalidadAgua> listaBD = s.createCriteria(TbSectorCalidadAgua.class).add(Restrictions.allEq(condiciones)).list();
            return listaBD;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public TO_SectorServicio buscarSectorCalidadAguaByNumSector(int numSectorCalidadAgua) throws RuntimeException {
        Session s = null;
        TO_SectorServicio tO_SectorServicio = null;
        try {
            s = Sesion.getSesionComercial();
            TbSectorCalidadAgua tbSectorCalidadAgua = administrarTablasDAOLocal.buscarSectorCalidadAguaByNumSector(s, numSectorCalidadAgua);
            tO_SectorServicio = Utiles_Convert_Entidad_TO.convierteSectorCalidadAguaATO_SectorServicio(tbSectorCalidadAgua);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_SectorServicio;
    }
    
    @Override
    public List<ConexionesAgua> buscarConexionesAgua() throws Exception {
        Session s = null;
        List<ConexionesAgua> lista = new ArrayList<ConexionesAgua>();
        try {
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("ConexionesAgua.getDatosConexionesAgua").setInteger(0, 2).list();
        } catch (Exception e) {
            System.out.println("EXCEPTION :::: " + e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<BeanSectoresComerciales> buscarSectoresComerciales(int idProvincia, int idDistrito, int idCiclo) throws Exception {
        List<BeanSectoresComerciales> listaBeanSectoresComerciales = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            listaBeanSectoresComerciales = s.getNamedQuery("BeanSectoresComerciales.getSectoresComercialesProvinciaDistritoCiclo")
                    .setInteger(0, idProvincia).setInteger(1, idDistrito).setInteger(2, idCiclo).list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaBeanSectoresComerciales;
    }        

    @Override
    public void registrarClienteOficinaVirtual(TbClienteOficinaVirtual tbClienteOficinaVirtual) throws ExceptionAdministrarCliente, Exception {
        System.out.println("========= registrarClienteOficinaVirtual");        
        Session s = null;        
        try {
            s = Sesion.getSesionComercial();            
            administrarTablasDAOLocal.registrarClienteOficinaVirtual(s, tbClienteOficinaVirtual);            
        } catch (Exception he) {
            throw new exceptions.ExceptionAdministrarCliente("CLIENTE NO GUARDADO:" + he.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
    }        
}
