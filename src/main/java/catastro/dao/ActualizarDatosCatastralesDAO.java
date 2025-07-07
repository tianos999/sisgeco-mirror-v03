/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.dao;

import comercial.dao.entity.TbSuministroFacadeLocal;
import comercial.entity.TbClienteMedidorHistorico;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbManzana;
import comercial.entity.TbPredio;
import comercial.entity.TbPredioDireccion;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroTitular;
import comercial.entity.TbSustentoCambio;
import comercial.entity.TbUnidadUso;
import comercial.helper.Parametro;
import helper.Fecha;
import helper.PropiedadesSistema;
import java.io.Serializable;
import java.util.Calendar;
import java.util.List;
import jakarta.persistence.Parameter;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import pojo.TablaTemporal;
import pojo.ca_TableBeanBinding_CambioCodCat;
import pojo.ca_TableBeanBinding_Suministros_x_CodCastastral;
import seguridad.servicios.ServicioUsuario;

/**
 *
 * @author USUARIO
 */
public class ActualizarDatosCatastralesDAO implements ActualizarDatosCatastralesDAOLocal {

    TbSuministroFacadeLocal tbSuministroFacadeLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    private static Logger verlog = LoggerFactory.getLogger(ActualizarDatosCatastralesDAO.class);
    //==========================================================================================================
    public TbSuministroFacadeLocal getTbSuministroFacadeLocal() {
        return tbSuministroFacadeLocal;
    }

    public void setTbSuministroFacadeLocal(TbSuministroFacadeLocal tbSuministroFacadeLocal) {
        this.tbSuministroFacadeLocal = tbSuministroFacadeLocal;
    }    
    //==========================================================================================================      

    @Override
    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministros_CodCastTodos(Session s,
            int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws Exception {

        List<ca_TableBeanBinding_Suministros_x_CodCastastral> lista = null;
        try {
            Query consulta = s.getNamedQuery("ca_TableBeanBinding_Suministros_x_CodCastastral.getSuministros_CodCatTODOS").
                    setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, id_sector).setInteger(3, id_manzana).setInteger(4, id_lote).setInteger(5, id_subLote).setInteger(6, -1).
                    setString(7, "-1").setLong(8, -1).setString(9, "-1").setString(10, "-1");
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
//            verlog.warn("ActualizarDatosCatastrales-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }

    @Override
    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministros_especifico(Session s, long num_inscripcion) throws Exception {
        List<ca_TableBeanBinding_Suministros_x_CodCastastral> lista = null;
        try {
            Query consulta = s.getNamedQuery("ca_TableBeanBinding_Suministros_x_CodCastastral.getSuministro").setLong(0, num_inscripcion);
            lista = consulta.list();
        } catch (Exception e) {
//            verlog.warn("ActualizarDatosCatastrales-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }
    
     @Override
    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministros_CodCast(Session s,
            int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws Exception {

        List<ca_TableBeanBinding_Suministros_x_CodCastastral> lista = null;
        try {
            Query consulta = s.getNamedQuery("ca_TableBeanBinding_Suministros_x_CodCastastral.getSuministros_CodCat").setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, id_sector).setInteger(3, id_manzana).setInteger(4, id_lote).setInteger(5, id_subLote);
            if (consulta.list() != null) {
                lista = consulta.list();
            }
            verlog.debug("PARAMETROS:" + id_provincia + "/" + id_distrito + "/" + id_sector + "/" + id_manzana + "/" + id_lote + "/" + id_subLote);
            verlog.debug("REGISTROS DE BUSQUEDA 1");
            for (int k = 0; k < lista.size(); k++) {
                ca_TableBeanBinding_Suministros_x_CodCastastral aux = (ca_TableBeanBinding_Suministros_x_CodCastastral) lista.get(k);
                verlog.debug(aux.getNum_inscripcion() + "/" + aux.getDireccion() + "/" + aux.getNom_completo());
            }
        } catch (Exception e) {
//            verlog.warn("ActualizarDatosCatastrales-------->" + e.getMessage());
            throw e;
        }
        return lista;

    }
     
    @Override
    public String actualizar_codCatastral_individual(Session s, long num_inscripcion, int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote, TbSustentoCambio tbSustentoCambio) throws Exception {

        String msg = "&Eacute;XITO: Se actualizaron correctamente los datos";
        TbSuministro suministro = null;
        Transaction tx1 = s.beginTransaction();
        try {
            suministro = (TbSuministro) s.get(TbSuministro.class, (Serializable) num_inscripcion);

        } catch (Exception e) {
            msg = "ERROR:No fue Encontrado el Suministro" + e.getMessage();
//            verlog.warn("ActualizarDatosCatastrales-------->" + e.getMessage());
            throw e;
        }
        //suministro=new TbSuministro(num_inscripcion);
        if (id_distrito > 0) {
            suministro.setIdDistrito(id_distrito);
        }
        if (id_provincia > 0) {
            suministro.setIdProvincia(id_provincia);
        }
        if (id_sector > 0) {
            suministro.setIdSector(id_sector);
        }
        if (id_manzana > 0) {
            suministro.setIdManzana(id_manzana);
        }
        if (id_lote > 0) {
            suministro.setLote(id_lote);
        }
        if (id_subLote > 0) {
            suministro.setSublote(id_subLote);
        }
//        TbConexionAgua tbca = suministro.getTbConexionAgua();
//        tbca.setTbSectorAgua(new TbSectorAgua(id_sector, id_provincia, id_distrito));
//        suministro.setTbConexionAgua(tbca);
//        TbConexionDesague tbcd = suministro.getTbConexionDesague();
//        tbcd.setTbSectorDesague(new TbSectorDesague(id_sector, id_provincia, id_distrito));
//        suministro.setTbConexionDesague(tbcd);
        try {

            //-------------------Unidad Uso
            List<TbUnidadUso> lista = (List<TbUnidadUso>) suministro.getTbUnidadUsoCollection();
            for (int i = 0; i < lista.size(); i++) {
                if (id_provincia > 0) {
                    lista.get(i).setIdProvincia(id_provincia);
                }
                if (id_distrito > 0) {
                    lista.get(i).setIdDistrito(id_distrito);
                }
            }
            suministro.setTbUnidadUsoCollection(lista);
            //--------------------CLiente Medidor
            List<TbClienteMedidorHistorico> lista2 = (List<TbClienteMedidorHistorico>) suministro.getTbClienteMedidorHistoricoCollection();
            for (int i = 0; i < lista2.size(); i++) {
                if (id_provincia > 0) {
                    lista2.get(i).getTbDetalleClienteMedidorHistorico().setIdProvincia(id_provincia);
                }
                if (id_distrito > 0) {
                    lista2.get(i).getTbDetalleClienteMedidorHistorico().setIdDistrito(id_distrito);
                }
            }
            suministro.setTbClienteMedidorHistoricoCollection(lista2);
            //--------------------TbPredio Direccion
            TbPredioDireccion tbd = suministro.getTbPredio().getTbPredioDireccion();
            if (tbd != null) {
                if (id_provincia > 0) {
                    tbd.setIdProvincia(id_provincia);
                }
                if (id_distrito > 0) {
                    tbd.setIdDistrito(id_distrito);
                }
//                if (id_lote > 0) {
//                    tbd.setLote(id_lote);
//                }
                suministro.getTbPredio().setTbPredioDireccion(tbd);
            }
            //--------------------- Predio Complementario
            //--antes contenia Provincia-Distrito
            //-----------------------PREDIO
            TbPredio tbp = suministro.getTbPredio();
            String ant_cod_cat = tbp.getTbManzana().getTbManzanaPK().getIdProvincia() + "."
                    + tbp.getTbManzana().getTbManzanaPK().getIdDistrito() + "."
                    + tbp.getTbManzana().getTbManzanaPK().getIdSectorComercial() + "."
                    + tbp.getTbManzana().getTbManzanaPK().getIdManzana() + "."
                    + tbp.getLote() + "." + tbp.getSublote();

            TbManzana mzn = tbp.getTbManzana();
            if (id_manzana < 1) {//si no se ha cambia este campo ke tenga su antigue valor
                id_manzana = mzn.getTbManzanaPK().getIdManzana();
            }
            if (id_sector < 1) {
                id_sector = mzn.getTbManzanaPK().getIdSectorComercial();
            }
            if (id_provincia < 1) {
                id_provincia = mzn.getTbManzanaPK().getIdProvincia();
            }
            if (id_distrito < 1) {
                id_distrito = mzn.getTbManzanaPK().getIdDistrito();
            }
            tbp.setTbManzana(new TbManzana(id_manzana, id_sector, id_provincia, id_distrito));
            if (id_lote > 0) {
                tbp.setLote(id_lote);
            }
            if (id_subLote > 0) {
                tbp.setSublote(id_subLote);
            }
            s.update(tbp);
            String nue_cod_cat = tbp.getTbManzana().getTbManzanaPK().getIdProvincia() + "."
                    + tbp.getTbManzana().getTbManzanaPK().getIdDistrito() + "."
                    + tbp.getTbManzana().getTbManzanaPK().getIdSectorComercial() + "."
                    + tbp.getTbManzana().getTbManzanaPK().getIdManzana() + "."
                    + tbp.getLote() + "." + tbp.getSublote();
            suministro.setTbPredio(tbp);
            //------------Suministro Titular 
            List<TbSuministroTitular> listaTitular = (List<TbSuministroTitular>) suministro.getTbSuministroTitularCollection();
            for (int i = 0; i < listaTitular.size(); i++) {
                if (id_provincia > 0) {
                    listaTitular.get(i).setIdProvincia(id_provincia);
                }
                if (id_distrito > 0) {
                    listaTitular.get(i).setIdDistrito(id_distrito);
                }

            }
            suministro.setTbSuministroTitularCollection(listaTitular);
            s.update(suministro);

            tbSustentoCambio.setSubSistema(3);
            tbSustentoCambio.setFecha(new Fecha().getDate());
            tbSustentoCambio.setAntiguoValor(ant_cod_cat);
            tbSustentoCambio.setNuevoValor(nue_cod_cat);
            tbSustentoCambio.setCampoIdentificador("num_inscripcion");
            tbSustentoCambio.setIdentificador("" + suministro.getNumInscripcion());
//          tbSustentoCambio.setTipoCambioT("1");

            tbSustentoCambio.setCampoAfectado("Codigo_Catastral");
            tbSustentoCambio.setTablasAfectadas("TbSuministro-TbPredio-TbUnidadUso-TbPredioComplementario-TbDetalleClienteMedidor");
            s.save(tbSustentoCambio);
            
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("SE CAMBIÓ CÓDIGO CATASTRAL DE " + tbSustentoCambio.getAntiguoValor() + " A " + tbSustentoCambio.getNuevoValor() + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_CAMBIO_CODIGO_CATASTRAL.getVal());
            comportamientoComercial.setNumAnexo("" +tbSustentoCambio.getNroDocumento());
            comportamientoComercial.setTbSuministro(new TbSuministro(num_inscripcion));
            s.save(comportamientoComercial);
            
            s.flush();
            //Aqui actualizamos en GIS
            Integer resultado = (Integer) s.createSQLQuery("SELECT * FROM sp_gis_actualizar_codigo_catastral(?,?,?,?,?,?,?)")
                    .setLong(0, num_inscripcion)
                    .setInteger(1, tbp.getTbManzana().getTbManzanaPK().getIdProvincia())
                    .setInteger(2, tbp.getTbManzana().getTbManzanaPK().getIdDistrito())
                    .setInteger(3, tbp.getTbManzana().getTbManzanaPK().getIdSectorComercial())
                    .setInteger(4, tbp.getTbManzana().getTbManzanaPK().getIdManzana())
                    .setInteger(5, tbp.getLote())
                    .setInteger(6, tbp.getSublote())
                    .uniqueResult();
//            System.out.println("ACTUALIZADO EN GIS : " + (resultado != null ? "SI" : "NO"));
            tx1.commit();


            //sc.se

        } catch (Exception e) {
            verlog.warn("Exception", e);
            if (tx1 != null) {
                tx1.rollback();
            }
            msg = "No fue actualizado c&oacute;digo catastral del suministro " + e.getMessage();

            //Logger.getLogger(ActualizarDatosCatastralesDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw new Exception("ERROR" + e.getMessage(), e);
        }
        return msg;
    }

    @Override
    public List<ca_TableBeanBinding_CambioCodCat> getRepCambioCodCatastral(Session s, String nro_documento) throws Exception {
        List<ca_TableBeanBinding_CambioCodCat> lista = null;
        try {
            Query consulta = s.getNamedQuery("ca_TableBeanBinding_CambioCodCat.getCambCodCat").setString(0, nro_documento);
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
//            verlog.warn("ActualizarDatosCatastrales-------->" + e.getMessage());
            throw e;
        }
        return lista;

    }
}
