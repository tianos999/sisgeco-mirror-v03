package catastro.business;

import catastro.dao.AdministrarPredioDAOLocal;
import catastro.dao.ConsultaTipoCatastroDAO;
import catastro.dao.ConsultaTipoCatastroDAOLocal;
import catastro.recurso.ObjetoRegistrarPredio;
import comercial.entity.TbManzana;
import comercial.entity.TbManzanaPK;
import comercial.entity.TbPredio;
import comercial.entity.TbPredioComplementario;
import comercial.entity.TbPredioDireccion;
import comercial.entity.TbPredioTitular;
import comercial.entity.TbProyectoConexiones;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionAdministrarPredio;
import exceptions.ExceptionComercial;
import helper.Fecha;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pojo.entity.TableBeanBinding_Predio;
import pojo.entity.TableBeanBinding_PredioComplementario;
import pojo.entity.TableBeanBinding_PredioDireccion;
import pojo.entity.TableBeanBinding_PredioTitular;
import pojo.entity.ca_FactibilidadToPredio;
import pojo.ca_TableBeanBinding_ManzanasBySectorComercial;
import pojo.entity.ca_TableBeanBinding_PredioPorSuministro;
import pojo.entity.ca_TableBeanBinding_Predio_lote;
import pojo.entity.ca_TableBeanBinding_Predios_x_ViaZona;
import pojo.ca_TableBeanBinding_ViasByProvinciaDistrito;
import pojo.ca_TableBeanBinding_ZonasByProvinciaDistrito;
import seguridad.servicios.ServicioUsuario;
import to.TO_BeneficiarioProyectoConexiones;
import to.TO_Distrito;
import to.TO_PredioBeanBinding;
import to.TO_Provincia;
import to.TO_ProyectoConexiones;

/**
 *
 * @author cesar
 */
@Service
public class BussinessPredio implements BussinessPredioLocal {

    private AdministrarPredioDAOLocal administrarPredioDAOLocal;
    private ConsultaTipoCatastroDAO consultaTipoCatastroDAO;
    @Autowired
    private ConsultaTipoCatastroDAOLocal consultaTipoCatastroDAOLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;

    /******************************************************************/
    public AdministrarPredioDAOLocal getAdministrarPredioDAOLocal() {
        return administrarPredioDAOLocal;
    }

    public void setAdministrarPredioDAOLocal(AdministrarPredioDAOLocal administrarPredioDAOLocal) {
        this.administrarPredioDAOLocal = administrarPredioDAOLocal;
    }

    public ConsultaTipoCatastroDAO getConsultaTipoCatastroDAO() {
        return consultaTipoCatastroDAO;
    }

    public void setConsultaTipoCatastroDAO(ConsultaTipoCatastroDAO consultaTipoCatastroDAO) {
        this.consultaTipoCatastroDAO = consultaTipoCatastroDAO;
    }

    /*********************************************************************/
    /*Metodo que registra un Predio
     * Recibe una clase ObjetoRegistrarPredio que contiene Objetos de
     * TbPredio,TbPredioComplementario, TbDireccion
     * Retorna true si se registro el Predio Correctamente
     */
    @Override
    public synchronized boolean registrarPredio(ObjetoRegistrarPredio objetoRegistrarPredio) throws ExceptionAdministrarPredio, Exception {
        boolean registrarPredio = false;
        evaluarRegistroPredio(objetoRegistrarPredio);
        TbPredio tbPredio = objetoRegistrarPredio.getTbPredio();
        TbManzanaPK tbManzanaPK = tbPredio.getTbManzana().getTbManzanaPK();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            if (tbPredio.getTbFactibilidad() != null) {
                boolean verificarPrediosConNumFactibilidad = administrarPredioDAOLocal.verificarPrediosConNumFactibilidad(s, tbPredio.getTbFactibilidad().getNumFactibilidad());
                if (!verificarPrediosConNumFactibilidad) {
                    throw new ExceptionAdministrarPredio("YA EXISTE UN PREDIO ASOCIADO AL N&Uacute;MERO DE FACTIBILIDAD QUE REGISTRA");
                }
            }
            TbVia tbVia = objetoRegistrarPredio.getTbPredioDireccion().getTbVia();
            TbZona tbZona = objetoRegistrarPredio.getTbPredioDireccion().getTbZona();
            tbVia = administrarPredioDAOLocal.buscarTbVia(s, tbVia.getNumVia());
            tbZona = administrarPredioDAOLocal.buscarTbZona(s, tbZona.getNumZona());
            if (tbVia == null) {
                throw new ExceptionAdministrarPredio("LA V&Iacute;A INDICADA NO EXISTE");
            }
            if (tbZona == null) {
                throw new ExceptionAdministrarPredio("LA ZONA INDICADA NO EXISTE");
            }
            /*VALIDACIONES DE DATOS COMPLEMENTARIOS DEL PREDIO*/
            TbProyectoConexiones tbProyectoCoagua = null;
            if(tbPredio.getTbProyectoConexionesAgua() != null){
                tbProyectoCoagua = consultaTipoCatastroDAOLocal.obtenerProyectoConexionesById(s, tbPredio.getTbProyectoConexionesAgua().getIdCorrProyectoConexiones());
                if(tbProyectoCoagua == null){
                    throw new ExceptionAdministrarPredio("EL PROYECTO DE CONEXION DE AGUA INDICADO NO EXISTE");
                }else if(Parametro.IdTipoServicioT_DESAGUE.compare(tbProyectoCoagua.getIdTipoServicioT())){
                    throw new ExceptionAdministrarPredio("EL PROYECTO DE CONEXION INDICADO NO OTORGA EL SERVICIO DE AGUA");
                }
            }
            TbProyectoConexiones tbProyectoCodesa = null;
            if(tbPredio.getTbProyectoConexionesDesague() != null){
                tbProyectoCodesa = consultaTipoCatastroDAOLocal.obtenerProyectoConexionesById(s, tbPredio.getTbProyectoConexionesDesague().getIdCorrProyectoConexiones());
                if(tbProyectoCodesa == null){
                    throw new ExceptionAdministrarPredio("EL PROYECTO DE CONEXION DE DESAGUE INDICADO NO EXISTE");
                }else if(Parametro.IdTipoServicioT_AGUA.compare(tbProyectoCodesa.getIdTipoServicioT())){
                    throw new ExceptionAdministrarPredio("EL PROYECTO DE CONEXION INDICADO NO OTORGA EL SERVICIO DE DESAGUE");
                }
            }            

            objetoRegistrarPredio.getTbPredioDireccion().setIdVia(tbVia.getIdVia());
            objetoRegistrarPredio.getTbPredioDireccion().setIdZona(tbZona.getIdZona());
            objetoRegistrarPredio.getTbPredioDireccion().setTbZona(tbZona);
            objetoRegistrarPredio.getTbPredioDireccion().setTbVia(tbVia);
            objetoRegistrarPredio.getTbPredio().setTbProyectoConexionesAgua(tbProyectoCoagua);
            objetoRegistrarPredio.getTbPredio().setTbProyectoConexionesDesague(tbProyectoCodesa);
            boolean verificarPredio_Disponible = verificarPredioDisponible(s, tbManzanaPK.getIdProvincia(), tbManzanaPK.getIdDistrito(), tbManzanaPK.getIdSectorComercial(), tbManzanaPK.getIdManzana(), tbPredio.getLote(), tbPredio.getSublote());
            if (verificarPredio_Disponible) {
                registrarPredio = administrarPredioDAOLocal.registrarPredio(s, objetoRegistrarPredio.getTbPredio(), objetoRegistrarPredio.getTbPredioComplementario(), objetoRegistrarPredio.getTbPredioDireccion(), objetoRegistrarPredio.getTbPredioTitular());
            } else {
                throw new ExceptionAdministrarPredio("ERROR AL GUARDAR YA EXISTE PREDIO CON EL C&Oacute;DIGO CATASTRAL INGRESADO");
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return registrarPredio;
    }

    @Override
    public Long registrarPredioSinComplementario(ObjetoRegistrarPredio objetoRegistrarPredio) throws ExceptionAdministrarPredio, Exception {
        Long numPredio = null;
        TbPredio tbPredio = objetoRegistrarPredio.getTbPredio();
        TbManzanaPK tbManzanaPK = tbPredio.getTbManzana().getTbManzanaPK();
        TbVia tbVia = objetoRegistrarPredio.getTbPredioDireccion().getTbVia();
        TbZona tbZona = objetoRegistrarPredio.getTbPredioDireccion().getTbZona();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            boolean existeVia = administrarPredioDAOLocal.existeVia(s, tbVia.getNumVia());
            boolean existeZona = administrarPredioDAOLocal.existeZona(s, tbZona.getNumZona());
            if (!existeVia) {
                throw new ExceptionAdministrarPredio("LA V&Iacute;A INDICADA NO EXISTE");
            }
            if (!existeZona) {
                throw new ExceptionAdministrarPredio("LA ZONA INDICADA NO EXISTE");
            }
            boolean verificarPredio_Disponible = administrarPredioDAOLocal.verificarPredio_Disponible(s, tbManzanaPK.getIdProvincia(), tbManzanaPK.getIdDistrito(), tbManzanaPK.getIdSectorComercial(), tbManzanaPK.getIdManzana(), tbPredio.getLote(), tbPredio.getSublote());
            if (verificarPredio_Disponible) {
                numPredio = administrarPredioDAOLocal.registrarPredioSinComplementario(s, objetoRegistrarPredio.getTbPredio(), objetoRegistrarPredio.getTbPredioDireccion(), objetoRegistrarPredio.getTbPredioTitular());
            } else {
                throw new ExceptionAdministrarPredio("PREDIO NO SE GUARD&Oacute; POR QUE EL C&Oacute;DIGO CATASTRAL ELEGIDO YA EXISTE");
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return numPredio;
    }

    /*Metodo que registra Predios Masivamente
     * Recibe una Lista de la clase ObjetoRegistrarPredio que contiene Objetos de
     * TbPredio,TbPredioComplementario, TbDireccion
     * Retorna true si todo se registro el Predio Correctamente
     */
    @Override
    public List<ObjetoRegistrarPredio> registrarPredioMasivo(List<ObjetoRegistrarPredio> objetoRegistrarPredios) throws Exception {
        List<ObjetoRegistrarPredio> rpta = new ArrayList();
        evaluarRegistroPredioMasivo(objetoRegistrarPredios);
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            for (ObjetoRegistrarPredio objetoRegistrarPredio : objetoRegistrarPredios) {
                try {
                    if (evaluarRegistroPredio(objetoRegistrarPredio)) {
                        administrarPredioDAOLocal.registrarPredio(s, objetoRegistrarPredio.getTbPredio(), objetoRegistrarPredio.getTbPredioComplementario(), objetoRegistrarPredio.getTbPredioDireccion(), objetoRegistrarPredio.getTbPredioTitular());
                    } else {
                        rpta.add(objetoRegistrarPredio);
                    }
                } catch (Exception e) {
                    rpta.add(objetoRegistrarPredio);
                }
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    /*Metodo que Evalua un Predio
     * Recibe una clase ObjetoRegistrarPredio que contiene Objetos de
     * TbPredio,TbPredioComplementario, TbDireccion
     * Aqui se aplican las restricciones para considerar al Objeto Apto para
     * el guardado
     * Retorna true si se registro el Predio Correctamente
     */
    @Override
    public boolean evaluarRegistroPredio(ObjetoRegistrarPredio objetoRegistrarPredio) throws NullPointerException, Exception {
        if (objetoRegistrarPredio == null) {
            throw new NullPointerException("EXCEPCI&Oacute;N AL REGISTRAR PREDIO: OBJETO REGISTRAR PREDIO ES NULO");
        }
        if (objetoRegistrarPredio.getTbPredio() == null) {
            throw new NullPointerException("EXCEPCI&Oacute;N AL REGISTRAR PREDIO: OBJETO TB_PREDIO ES NULO");
        }
        if (objetoRegistrarPredio.getTbPredioComplementario() == null) {
            throw new NullPointerException("EXCEPCI&Oacute;N AL REGISTRAR PREDIO: OBJETO TB_PREDIOCOMPLEMENTARIO ES NULO");
        }
        if (objetoRegistrarPredio.getTbPredioDireccion() == null) {
            throw new NullPointerException("EXCEPCI&Oacute;N AL REGISTRAR PREDIO: OBJETO TB_PREDIODIRECCION ES NULO");
        }
        return true;
    }

    @Override
    public TO_Provincia buscarProvincia(int idProvincia) throws Exception {
        Session s = null;
        TO_Provincia tO_Provincia = null;
        try {
            s = Sesion.getSesionComercial();
            tO_Provincia = this.administrarPredioDAOLocal.buscarProvincia(s, idProvincia);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_Provincia;
    }

    @Override
    public TO_Distrito buscarDistrito(int idProvincia, int idDistrito) throws Exception {
        TO_Distrito tO_Distrito = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tO_Distrito = this.administrarPredioDAOLocal.buscarDistrito(s, idProvincia, idDistrito);

        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_Distrito;
    }
    /*Metodo que Evalua una Lista de  Predios
     * Recibe una Lista clase ObjetoRegistrarPredio que contiene Objetos de
     * TbPredio,TbPredioComplementario, TbDireccion
     * Aqui se aplican las restricciones para considerar al Objeto Apto para
     * el guardado
     * Retorna true si todo se registro Correctamente
     */

    @Override
    public boolean evaluarRegistroPredioMasivo(List<ObjetoRegistrarPredio> objetoRegistrarPredios) throws NullPointerException, Exception {
        if (objetoRegistrarPredios == null) {
            throw new NullPointerException("EXCEPCI&Oacute;N AL REGISTRAR PREDIOS MASVIVAMENTE: LISTA DE PREDIOS ES NULA");
        }
        return true;
    }

    @Override
    public boolean actualizarPredio(TbPredio tbPredio) throws NullPointerException, Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarPredioDAOLocal.actualizarPredio(s, tbPredio);
        } finally {
            Sesion.cerrarSession(s);
        }
        return true;
    }

    @Override
    public boolean actualizarPredioComplementario(TbPredioComplementario tbPredioComplementario) throws NullPointerException, Exception {
        boolean actualizado = false;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarPredioDAOLocal.actualizarPredioComplementario(s, tbPredioComplementario);
        } finally {
            Sesion.cerrarSession(s);
        }
        return true;
    }

    @Override
    public boolean actualizarDireccion(TbPredioDireccion tbDireccion) throws NullPointerException, Exception {
        boolean actualizado = false;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarPredioDAOLocal.actualizarDireccion(s, tbDireccion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return true;
    }

    @Override
    public List<ca_TableBeanBinding_Predios_x_ViaZona> getPrediosxViaZona(int id_provincia, int id_distrito, int num_via, int num_zona, String id_manzana, int id_lote, int id_subLote) throws Exception {
        List<ca_TableBeanBinding_Predios_x_ViaZona> lista = new ArrayList<ca_TableBeanBinding_Predios_x_ViaZona>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPredioDAOLocal.getPrediosxViaZona(s, id_provincia, id_distrito, num_via, num_zona, id_manzana, id_lote, id_subLote);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<ca_TableBeanBinding_Predios_x_ViaZona> getTodosPredios_Direccion(int id_provincia, int id_distrito, int num_via, int num_zona, String id_manzana, int id_lote, int id_subLote) throws Exception {
        List<ca_TableBeanBinding_Predios_x_ViaZona> lista = new ArrayList<ca_TableBeanBinding_Predios_x_ViaZona>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPredioDAOLocal.getTodosPredios_Direccion(s, id_provincia, id_distrito, num_via, num_zona, id_manzana, id_lote, id_subLote);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbPredio buscarPredio(long idPredio) throws Exception {
        TbPredio tbPredio = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbPredio = administrarPredioDAOLocal.buscarPredio_E(s, idPredio);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbPredio;
    }

    @Override
    public TbPredio buscarPredioxNumFactibilidad(long numFactibilidad) throws Exception {
        TbPredio tbPredio = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbPredio = administrarPredioDAOLocal.buscarPredioxNumFactibilidad(s, numFactibilidad);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbPredio;
    }

    @Override
    public boolean verificarPredio_Disponible(int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws HibernateException, Exception {
        boolean verifica = false;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            verifica = verificarPredioDisponible(s, id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote);
        } finally {
            Sesion.cerrarSession(s);
        }
        return verifica;
    }

    private boolean verificarPredioDisponible(Session session, int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws HibernateException, Exception {
            return administrarPredioDAOLocal.verificarPredio_Disponible(session, id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote);
    }

    @Override
    public List<TbManzana> getmanzanasbyProviDistriSector(int provincia, int distrito, int sector) throws Exception {
        List<TbManzana> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.consultaTipoCatastroDAO.buscarManzanasbyProviDistriSector(s, provincia, distrito, sector);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbPredio buscarPredio(int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) {
        TbPredio tbPredio = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbPredio = administrarPredioDAOLocal.buscarPredio(s, id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbPredio;
    }

    @Override
    public List<TbPredio> buscarPredioCodiCatastral(int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws Exception {
        List<TbPredio> lista = new ArrayList<TbPredio>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarPredioDAOLocal.buscarPredioCodiCatastral(s, id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbPredio> buscarPrediobyDireccion(String direccion) throws Exception {
        List<TbPredio> lista = new ArrayList<TbPredio>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarPredioDAOLocal.buscarPrediobyDireccion(s, direccion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbPredioComplementario buscarPredioComplementario(long numPredio) throws Exception {
        TbPredioComplementario tbPredioComplementario = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbPredioComplementario = this.administrarPredioDAOLocal.buscarPredioComplementario(s, numPredio);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbPredioComplementario;
    }

    @Override
    public TbPredioDireccion buscarDireccion(long numPredio) throws Exception {
        TbPredioDireccion tbPredioDireccion = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbPredioDireccion = this.administrarPredioDAOLocal.buscarDireccion(s, numPredio);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbPredioDireccion;
    }

    @Override
    public TbPredioTitular buscarPredioTitular(long numPredio) throws Exception {
        TbPredioTitular tbPredioTitular = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbPredioTitular = this.administrarPredioDAOLocal.buscarPredioTitular(s, numPredio);

        } finally {
            Sesion.cerrarSession(s);
        }
        return tbPredioTitular;
    }

    @Override
    public boolean actualizarPredioAll(ObjetoRegistrarPredio objetoRegistrarPredio) throws NullPointerException, Exception {
        boolean rpta = true;
        evaluarRegistroPredio(objetoRegistrarPredio);
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarPredioDAOLocal.actualizarPredioAll(s, objetoRegistrarPredio.getTbPredio(), objetoRegistrarPredio.getTbPredioComplementario(), objetoRegistrarPredio.getTbPredioDireccion());
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    @Override
    public List<ca_TableBeanBinding_Predio_lote> getPrediosxLote(int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote) throws Exception {
        List<ca_TableBeanBinding_Predio_lote> lista = new ArrayList<ca_TableBeanBinding_Predio_lote>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPredioDAOLocal.getPrediosxLote(s, id_provincia, id_distrito, id_sector, id_manzana, id_lote);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public ca_FactibilidadToPredio getPredioFromFactibilidad(Long numFactibilidad) throws Exception {
        ca_FactibilidadToPredio caFactibilidadToPredio = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            caFactibilidadToPredio = administrarPredioDAOLocal.getPredioFromFactibilidad(s, numFactibilidad);
        } finally {
            Sesion.cerrarSession(s);
        }
        return caFactibilidadToPredio;
    }

    @Override
    public boolean buscarNumInscripcion_x_NumFactibilidad(Long numFactibilidad) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            return administrarPredioDAOLocal.buscarNumInscripcion_x_NumFactibilidad(s, numFactibilidad);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public List<ca_TableBeanBinding_PredioPorSuministro> buscarDireccionbyDireccion(int idProvincia, int idDistrito, Integer numZona, Integer numVia, String manzana, String lote, String numero) throws Exception {
        List<ca_TableBeanBinding_PredioPorSuministro> lista = new ArrayList<ca_TableBeanBinding_PredioPorSuministro>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPredioDAOLocal.buscarDireccionbyDireccion(s, idProvincia, idDistrito, numZona, numVia, manzana, lote, numero);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TableBeanBinding_Predio getTableBeanBinding_Predio(Long numPredio) throws Exception {
        TableBeanBinding_Predio tableBeanBinding_Predio = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tableBeanBinding_Predio = administrarPredioDAOLocal.getTableBeanBinding_Predio(s, numPredio);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tableBeanBinding_Predio;
    }

    @Override
    public TableBeanBinding_PredioComplementario getTableBeanBinding_PredioComplementario(Long numPredio) throws Exception {
        TableBeanBinding_PredioComplementario tableBeanBinding_PredioComplementario = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tableBeanBinding_PredioComplementario = administrarPredioDAOLocal.getTableBeanBinding_PredioComplementario(s, numPredio);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tableBeanBinding_PredioComplementario;
    }

    @Override
    public TableBeanBinding_PredioTitular getTableBeanBinding_PredioTitular(Long numPredio) throws Exception {
        TableBeanBinding_PredioTitular tableBeanBinding_PredioTitular = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tableBeanBinding_PredioTitular = administrarPredioDAOLocal.getTableBeanBinding_PredioTitular(s, numPredio);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tableBeanBinding_PredioTitular;
    }

    @Override
    public TableBeanBinding_PredioDireccion getTableBeanBinding_PredioDireccion(Long numPredio) throws Exception {
        TableBeanBinding_PredioDireccion tableBeanBinding_PredioDireccion = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tableBeanBinding_PredioDireccion = administrarPredioDAOLocal.getTableBeanBinding_PredioDireccion(s, numPredio);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tableBeanBinding_PredioDireccion;
    }

    @Override
    public TO_PredioBeanBinding getTO_PredioBeanBinding(Long numPredio) throws Exception {
        Session s = null;
        TableBeanBinding_PredioDireccion tableBeanBinding_PredioDireccion = null;
        TableBeanBinding_PredioComplementario tableBeanBinding_PredioComplementario = null;
        TableBeanBinding_Predio tableBeanBinding_Predio = null;
        TableBeanBinding_PredioTitular tableBeanBinding_PredioTitular = null;
        try {
            s = Sesion.getSesionComercial();
            tableBeanBinding_PredioDireccion = administrarPredioDAOLocal.getTableBeanBinding_PredioDireccion(s, numPredio);
            tableBeanBinding_PredioComplementario = administrarPredioDAOLocal.getTableBeanBinding_PredioComplementario(s, numPredio);
            tableBeanBinding_Predio = administrarPredioDAOLocal.getTableBeanBinding_Predio(s, numPredio);
            tableBeanBinding_PredioTitular = administrarPredioDAOLocal.getTableBeanBinding_PredioTitular(s, numPredio);

        } finally {
            Sesion.cerrarSession(s);
        }
        return new TO_PredioBeanBinding(tableBeanBinding_Predio, tableBeanBinding_PredioComplementario, tableBeanBinding_PredioDireccion, tableBeanBinding_PredioTitular);
    }

    @Override
    public List<TbPredio> buscarPredios_AP_Cat(Long numPredio, TbManzana manzana, int lote, int sublote, String direccion, int provincia, int distrito,Long numInscripcion) throws Exception {
        List<TbPredio> lista = new ArrayList<TbPredio>(1);
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPredioDAOLocal.buscarPredios_AP_Cat(s, numPredio, manzana, lote, sublote, direccion, provincia, distrito,numInscripcion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<ca_TableBeanBinding_ManzanasBySectorComercial> getManzanasBySectorComercial(int idProvincia, int idDistrito, int idSectorComercial) throws Exception {
        List<ca_TableBeanBinding_ManzanasBySectorComercial> lista = new ArrayList<ca_TableBeanBinding_ManzanasBySectorComercial>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.consultaTipoCatastroDAO.buscarManzanasBySectorComercial(s, idProvincia, idDistrito, idSectorComercial);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public String actualizarPredio(TbPredio predio, TbPredioComplementario predioComplementario, TbPredioDireccion predioDireccion, TbPredioTitular predioTitular) throws Exception {
        String rpta = "";
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            rpta = administrarPredioDAOLocal.actualizarPredio(s, predio, predioComplementario, predioDireccion, predioTitular);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    @Override
    public List<ca_TableBeanBinding_ZonasByProvinciaDistrito> getZonasByProvinciaDistrito(int idProvincia, int idDistrito) throws Exception {
        List<ca_TableBeanBinding_ZonasByProvinciaDistrito> lista = new ArrayList<ca_TableBeanBinding_ZonasByProvinciaDistrito>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.consultaTipoCatastroDAO.buscarZonasByProvinciaDistrito(s, idProvincia, idDistrito);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<ca_TableBeanBinding_ViasByProvinciaDistrito> getViasByProvinciaDistrito(int idProvincia, int idDistrito) throws Exception {
        List<ca_TableBeanBinding_ViasByProvinciaDistrito> lista = new ArrayList<ca_TableBeanBinding_ViasByProvinciaDistrito>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.consultaTipoCatastroDAO.buscarViasByProvinciaDistrito(s, idProvincia, idDistrito);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<TO_ProyectoConexiones> obtenerProyectoConexionesByProvinciaDistrito(int idProvincia, int idDistrito) throws Exception {
        List<TO_ProyectoConexiones> lista = new ArrayList<TO_ProyectoConexiones>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.consultaTipoCatastroDAOLocal.obtenerProyectoConexionesByProvinciaDistrito(s, idProvincia, idDistrito);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public TbProyectoConexiones obtenerProyectoConexionesById(Long idProyectoConexion) throws Exception{
        TbProyectoConexiones tbProyectoConexion;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbProyectoConexion = this.consultaTipoCatastroDAOLocal.obtenerProyectoConexionesById(s, idProyectoConexion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbProyectoConexion;
    }
    
    @Override
    public void guardarProyectoConexiones(TO_ProyectoConexiones toProyectoConexiones) throws Exception {
        Session s = null;
        Transaction tx = null;
        TbProyectoConexiones tbProyectoConexiones;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            if(toProyectoConexiones.getIdCorrProyectoConexiones() > -1L){
                tbProyectoConexiones = consultaTipoCatastroDAOLocal.obtenerProyectoConexionesById(s, toProyectoConexiones.getIdCorrProyectoConexiones());
                if(tbProyectoConexiones == null) new ExceptionComercial("NO EXISTE PROYECTO DE CONEXION CON ID "+toProyectoConexiones.getIdCorrProyectoConexiones());
                validarActualizacionProyectoConexion(tbProyectoConexiones);
            }else{
                tbProyectoConexiones = new TbProyectoConexiones();
                tbProyectoConexiones.setIdUsuario(servicioUsuario.getDniUsuario());
                tbProyectoConexiones.setFechaRegistro(new Fecha().getDate());
            }
            tbProyectoConexiones.setNombreProyecto(toProyectoConexiones.getNombreProyecto());
            tbProyectoConexiones.setIdProvincia(toProyectoConexiones.getIdProvincia());
            tbProyectoConexiones.setIdDistrito(toProyectoConexiones.getIdDistrito());
            tbProyectoConexiones.setFechaInicio(new Fecha(toProyectoConexiones.getFechaInicio()).getDate());
            tbProyectoConexiones.setFechaFin(new Fecha(toProyectoConexiones.getFechaFin()).getDate());
            tbProyectoConexiones.setIdTipoServicioT(toProyectoConexiones.getIdTipoServicioT());
            tbProyectoConexiones.setIdOrigenConexionFisicaT(toProyectoConexiones.getIdOrigenConexionFisicaT());
            tbProyectoConexiones.setCostoConexionAgua(toProyectoConexiones.getCostoConexionAgua());
            tbProyectoConexiones.setCostoConexionDesague(toProyectoConexiones.getCostoConexionDesague());
            tx.begin();
            s.saveOrUpdate(tbProyectoConexiones);
            tx.commit();                    
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public TO_BeneficiarioProyectoConexiones obtenerDatosBeneficiarioProyectoConexiones(Long numPredio) throws Exception{
        Session s = null;
        TO_BeneficiarioProyectoConexiones tobpc = null;
        try {
            s = Sesion.getSesionComercial();
            tobpc = consultaTipoCatastroDAOLocal.obtenerDatosBeneficiarioProyectoConexiones(s, numPredio);
            if(tobpc == null)throw new ExceptionComercial("EL BENEFICIARIO ENCONTRADO LE FALTAN DATOS POR INGRESAR");
        } catch (Exception e) {
            throw e;
        }finally {
            Sesion.cerrarSession(s);
        }
        return tobpc;
    }
    
    @Override
    public List<TO_ProyectoConexiones> obtenerProyectoConexionesDeBeneficiario(String idTipoDocumentoT, String numDocumento, Integer idProvincia, Integer idDistrito) throws Exception{
        Session s = null;
        List<TO_ProyectoConexiones> listaTOProyectos;
        try {
            s = Sesion.getSesionComercial();
            listaTOProyectos = consultaTipoCatastroDAOLocal.obtenerProyectoConexionesDeBeneficiario(s, idTipoDocumentoT, numDocumento, idProvincia, idDistrito);
            if(listaTOProyectos == null || listaTOProyectos.isEmpty()){
                throw new ExceptionComercial("EL SOLICITANTE CON DOCUMENTO NUM. "+numDocumento+" NO ES BENEFICIARIO"
                                + " DE NING&Uacute;N PROYECTO DE CONEXI&Oacute;N MASIVA EN ESTE DISTRITO");
            }
        } catch (Exception e) {
            throw e;
        }finally {
            Sesion.cerrarSession(s);
        }
        return listaTOProyectos;
    }
    
    private void validarActualizacionProyectoConexion(TbProyectoConexiones proyConexion)throws Exception{
        Parametro servicioT = Parametro.getTipoServicio(proyConexion.getIdTipoServicioT());
        List<TbPredio> usuariosAgua = new ArrayList<TbPredio>(proyConexion.getTbPredioCollectionAgua());
        List<TbPredio> usuariosDesague = new ArrayList<TbPredio>(proyConexion.getTbPredioCollectionDesague());
        switch(servicioT){
            case IdTipoServicioT_AGUA:
                if(!usuariosAgua.isEmpty())throw new ExceptionComercial("PROYECTO DE CONEXI&Oacute;N CON ID "
                        +proyConexion.getIdCorrProyectoConexiones()+" NO PUEDE SER ACTUALIZADO PORQUE TIENE "+usuariosAgua.size()+" BENEFICIARIO(S) REGISTRADO(S)");
                break;
            case IdTipoServicioT_DESAGUE:
                if(!usuariosDesague.isEmpty())throw new ExceptionComercial("PROYECTO DE CONEXI&Oacute;N CON ID "
                        +proyConexion.getIdCorrProyectoConexiones()+" NO PUEDE SER ACTUALIZADO PORQUE TIENE "+usuariosAgua.size()+" BENEFICIARIO(S) REGISTRADO(S)");
                break;
            case IdTipoServicioT_AGUA_Y_DESAGUE:
                if(!usuariosAgua.isEmpty() || !usuariosDesague.isEmpty())throw new ExceptionComercial("PROYECTO DE CONEXI&Oacute;N CON ID "
                        +proyConexion.getIdCorrProyectoConexiones()+" NO PUEDE SER ACTUALIZADO PORQUE TIENE "+usuariosAgua.size()+" BENEFICIARIO(S) REGISTRADO(S)");
                break;
            default: throw new ExceptionComercial("PROYECTO DE CONEXI&Oacute;N CON ID "+proyConexion.getIdCorrProyectoConexiones()+" NO OTORGA SERVICIOS V&Aacute;LIDOS");
        }        
    }

    @Override
    public String buscarSuministro_Predio_AP_Cat(Long numPredio) throws Exception {
        String rpta = "";
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            rpta = administrarPredioDAOLocal.buscarSuministro_Predio_AP_Cat(s, numPredio);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    @Override
    public Long buscarNumPredioPorNumContrato(long numContrato) throws Exception {
        long rpta = 0L;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            rpta = administrarPredioDAOLocal.buscarNumPredioPorNumContrato(s, numContrato);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }
}
