/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.business;

import comercial.dao.entity.TbFileExcelPadronMuestreoFacadeLocal;
import comercial.entity.TbFileExcelPadronMuestreo;
import comercial.entity.TbMuestreo;
import comercial.entity.TbMuestreoDetalle;
import comercial.entity.TbSuministro;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionAdministrarPadronMuestreo;
import exceptions.ExceptionAdministrarPadronMuestreo.ErrorAvanceMuestreo;
import exceptions.ExceptionComercial;
import helper.Funciones;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import pojo.LevantaMuestreoRechazo;
import pojo.MuestreoSuministroError;
import pojo.me_TableBeanBindingFileExcelAvanceMuestreos;
import pojo.me_TableBeanBinding_EmitirMuestreo;
import pojo.me_TableBeanBinding_Previo_Muestreo;

/**
 *
 * @author jacostap
 */
public class MuestreoCASBusiness implements MuestreoCASBusinessLocal {
    @Override
    public Long generarMuestreo(int idPeriodoAnio, int idPeriodoMes,int idProvincia,int idDistrito,int idCiclo, HashMap<Long, String> suministrosParaMuestreo,String tipoMuestreo) throws ExceptionComercial, Exception {
        Session s = null;
        Long numMuestreoGenerado = null;
        TbMuestreo tbMuestreo = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            
            Set<Entry<Long, String>> entrySet = suministrosParaMuestreo.entrySet();
            int numeroMuestra = entrySet.size();
            if(numeroMuestra == 0){
                throw new ExceptionComercial("NO HAY MUESTRA QUE PROCESAR");
            }
            tx = s.beginTransaction();
            tx.begin();
            tbMuestreo = new TbMuestreo();
            tbMuestreo.setIdPeriodoAnio(idPeriodoAnio);
            tbMuestreo.setIdPeriodoMes(idPeriodoMes);
            tbMuestreo.setIdProvincia(idProvincia);
            tbMuestreo.setIdDistrito(idDistrito);
            tbMuestreo.setIdCiclo(idCiclo);
            tbMuestreo.setIdTipoMuestreoT(tipoMuestreo);
            tbMuestreo.setTamanioMuestra(numeroMuestra);
            tbMuestreo.setFechaGeneracion(Calendar.getInstance().getTime());
            s.save(tbMuestreo);
            for (Entry<Long, String> suministros : entrySet) {
                Long numInscripcion = suministros.getKey();
                String medidor = suministros.getValue();
                TbMuestreoDetalle tbMuestreoDetalle = new TbMuestreoDetalle();
                if(medidor!= null && !medidor.isEmpty()){
                    tbMuestreoDetalle.setIdMedidor(medidor);
                }
                tbMuestreoDetalle.setNumInscripcion(numInscripcion);
                tbMuestreoDetalle.setIdMuestreoResultadoMuestraT(Parametro.idMuestreoResultadoMuestraT_SIN_PROCESAR.getVal());
                tbMuestreoDetalle.setTbMuestreo(tbMuestreo);
                s.save(tbMuestreoDetalle);
            }
            tx.commit();
            numMuestreoGenerado = tbMuestreo.getIdMuestreo();
        }catch(Exception e){
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        
        return numMuestreoGenerado;
    }
    
    @Override
    public Long buscarIdMuestreoByIdPeriodoAnioMesIdTipoMuestreoT(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String idTipoMuestreoT) throws ExceptionComercial, Exception {
        Session s = null;
        Long idMuestreo = null;
        try {
            s = Sesion.getSesionComercial();
            TbMuestreo tbMuestreo = (TbMuestreo) s.getNamedQuery("TbMuestreo.findByIdPeriodoAnioMesIdTipoMuestreoT")
                    .setInteger("idPeriodoAnio", anio)
                    .setInteger("idPeriodoMes", mes)
                    .setInteger("idProvincia", id_provincia)
                    .setInteger("idDistrito", id_distrito)
                    .setInteger("idCiclo", id_ciclo)
                    .setString("idTipoMuestreoT", idTipoMuestreoT).uniqueResult();
            if (tbMuestreo != null) {
                idMuestreo = tbMuestreo.getIdMuestreo();
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return idMuestreo;
    }
    
    @Override
    public List<me_TableBeanBinding_Previo_Muestreo> generarPrevioMuestraRepartoRecibosMuestreo(int anio, int mes,int id_provincia, int id_distrito, int id_ciclo) throws ExceptionComercial, Exception {
        Session s = null;
        List<me_TableBeanBinding_Previo_Muestreo> lista = null;
        int poblacion = -1;
        try {
            s = Sesion.getSesionComercial();            
            System.out.println("generarPrevioMuestraRepartoRecibosMuestreo...");
            System.out.println("anio = " + anio + " mes = " + mes + " id_provincia = " + id_provincia + " id_distrito = " + id_distrito + " id_ciclo = " + id_ciclo);
            TbMuestreo tbMuestreo = (TbMuestreo)s.getNamedQuery("TbMuestreo.findByIdPeriodoAnioMesIdTipoMuestreoT")
                    .setInteger("idPeriodoAnio", anio)
                    .setInteger("idPeriodoMes",mes)
                    .setInteger("idProvincia", id_provincia)
                    .setInteger("idDistrito",id_distrito)
                    .setInteger("idCiclo",id_ciclo)
                    .setString("idTipoMuestreoT", Parametro.idTipoMuestreoT_REPARTO_RECIBOS.getVal()).uniqueResult();
            if(tbMuestreo != null){
                Collection<TbMuestreoDetalle> miMuestreoDetalle = tbMuestreo.getTbMuestreoDetalleCollection();
                boolean muestreoGenerado = false;
                if(miMuestreoDetalle != null && !miMuestreoDetalle.isEmpty()){
                    muestreoGenerado = true;
                }
                if(muestreoGenerado){
                    throw new ExceptionComercial("YA SE HA GENERADO MUESTREO DE "+Parametro.idTipoMuestreoT_REPARTO_RECIBOS.getDescripcion()+" PARA LOS PARÁMETROS SELECCIONADOS");
                }
                
            }
            poblacion = obtenerNumeroMuestraParaMuestreoRepartoRecibos(s, anio, mes, id_provincia, id_distrito, id_ciclo);
            Query consulta = s.getNamedQuery("me_TableBeanBinding_Previo_Muestreo.getPrevioMuestraRepartoRecibosMuestreo")
                    .setInteger(0, anio)
                    .setInteger(1, mes)
                    .setInteger(2, id_provincia)
                    .setInteger(3, id_distrito)
                    .setInteger(4, id_ciclo)
                    .setInteger(5, poblacion);
            lista = consulta.list();
        } finally {
            Sesion.cerrarSession(s);
        }

        return lista;
    }
    @Override
    public List<me_TableBeanBinding_Previo_Muestreo> generarPrevioMuestraPadronLecturasMuestreo(int anio, int mes,int id_provincia, int id_distrito, int id_ciclo) throws ExceptionComercial, Exception {
        Session s = null;
        List<me_TableBeanBinding_Previo_Muestreo> lista = null;
        int poblacion = -1;
        try {
            s = Sesion.getSesionComercial();            
            poblacion = obtenerNumeroMuestraParaMuestreoPadronLecturas(s, anio, mes, id_provincia, id_distrito, id_ciclo);
            
            TbMuestreo tbMuestreo = (TbMuestreo)s.getNamedQuery("TbMuestreo.findByIdPeriodoAnioMesIdTipoMuestreoT")
                    .setInteger("idPeriodoAnio", anio)
                    .setInteger("idPeriodoMes",mes)
                    .setInteger("idProvincia", id_provincia)
                    .setInteger("idDistrito",id_distrito)
                    .setInteger("idCiclo",id_ciclo)
                    .setString("idTipoMuestreoT", Parametro.idTipoMuestreoT_TOMA_LECTURAS.getVal()).uniqueResult();
            if(tbMuestreo != null){
                Collection<TbMuestreoDetalle> miMuestreoDetalle = tbMuestreo.getTbMuestreoDetalleCollection();
                boolean muestreoGenerado = false;
                if(miMuestreoDetalle != null && !miMuestreoDetalle.isEmpty()){
                    muestreoGenerado = true;
                }
                if(muestreoGenerado){
                    throw new ExceptionComercial("YA SE HA GENERADO MUESTREO DE " + Parametro.idTipoMuestreoT_TOMA_LECTURAS.getDescripcion() + " PARA LOS PARÁMETROS SELECCIONADOS (Nro " + tbMuestreo.getIdMuestreo() + ")");
                }
                
            }
            Query consulta = s.getNamedQuery("me_TableBeanBinding_Previo_Muestreo.getPrevioMuestraPadronLecturasMuestreo")
                    .setInteger(0, anio)
                    .setInteger(1, mes)
                    .setInteger(2, id_provincia)
                    .setInteger(3, id_distrito)
                    .setInteger(4, id_ciclo)
                    .setInteger(5, poblacion);
            lista = consulta.list();
        } finally {
            Sesion.cerrarSession(s);
        }

        return lista;
    }
    
    @Override
    public List<me_TableBeanBinding_EmitirMuestreo> emitirMuestreo(Long idMuestreo) throws ExceptionComercial, Exception {
        Session s = null;
        List<me_TableBeanBinding_EmitirMuestreo> lista = null;
        try {
            s = Sesion.getSesionComercial();
            Query consulta = s.getNamedQuery("me_TableBeanBinding_EmitirMuestreo.getEmitirMuestreo")
                    .setLong(0, idMuestreo);
            lista = consulta.list();
        } finally {
            Sesion.cerrarSession(s);
        }

        return lista;
    }
    
    @Override
    public boolean guardarTbFileExcelPadronMuestreo(TbFileExcelPadronMuestreo tbFileExcelPadronMuestreo)throws Exception{
        boolean bandera = false;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            this.tbFileExcelPadronMuestreoFacadeLocal.create(s, tbFileExcelPadronMuestreo);
            bandera = true;
        } catch (Exception e) {
            bandera = false;
            throw e;
        }finally{
            Sesion.cerrarSession(s);
        }
        return bandera;
    }
    
    @Override
    public TbFileExcelPadronMuestreo buscarTbFileExcelPadronMuestreo(Long idArchivo) throws Exception {
        TbFileExcelPadronMuestreo tbFileExcelPadronMuestreo = null;
        Session s = null;
        try{
            s = Sesion.getSesionComercial();
            tbFileExcelPadronMuestreo = this.tbFileExcelPadronMuestreoFacadeLocal.find(s, idArchivo);
        }finally{
            Sesion.cerrarSession(s);
        }
        
        return tbFileExcelPadronMuestreo;
    }
    
    private int obtenerNumeroMuestraParaMuestreoRepartoRecibos(Session s,int anio, int mes,int id_provincia, int id_distrito, int id_ciclo) throws ExceptionComercial, Exception{
        int poblacion = -1;
        int numeroMuestra = -1;
        Query q = s.createSQLQuery("select * from sp_cas_obtener_poblacion_reparto_recibos(?,?,?,?,?)")
                .setInteger(0, anio)
                .setInteger(1, mes)
                .setInteger(2, id_provincia)
                .setInteger(3, id_distrito)
                .setInteger(4, id_ciclo);
        Object resultado = q.uniqueResult();
        if(resultado!= null){
            poblacion = Integer.parseInt(resultado.toString());
            if (poblacion == 0){
                throw new ExceptionComercial("NO SE ENCONTRARON RESULTADOS SEGÚN PARÁMETROS DE BÚSQUEDA"); 
            }
            numeroMuestra = Funciones.obtenerTamanioMuestra(poblacion);
        }
        return numeroMuestra;
    }
    private int obtenerNumeroMuestraParaMuestreoPadronLecturas(Session s,int anio, int mes,int id_provincia, int id_distrito, int id_ciclo) throws ExceptionComercial, Exception{
        int poblacion = -1;
        int numeroMuestra = -1;
        Query q = s.createSQLQuery("select * from sp_cas_obtener_poblacion_padron_lecturas(?,?,?,?,?)")
                .setInteger(0, anio)
                .setInteger(1, mes)
                .setInteger(2, id_provincia)
                .setInteger(3, id_distrito)
                .setInteger(4, id_ciclo);
        Object resultado = q.uniqueResult();
        if(resultado!= null){
            poblacion = Integer.parseInt(resultado.toString());
            if (poblacion == 0){
                throw new ExceptionComercial("NO SE ENCONTRARON RESULTADOS SEGÚN PARÁMETROS DE BÚSQUEDA"); 
            }
            numeroMuestra = Funciones.obtenerTamanioMuestra(poblacion);
        }
        return numeroMuestra;
    }
    @Override
    public LevantaMuestreoRechazo obtenerAvanceMuestreoRechazados(List<me_TableBeanBindingFileExcelAvanceMuestreos> avanceMuestreos) throws ExceptionAdministrarPadronMuestreo {
        LevantaMuestreoRechazo muestreoRechazo = new LevantaMuestreoRechazo();
        Session s = null;
        ArrayList<MuestreoSuministroError> muestreosRechazados = new ArrayList<MuestreoSuministroError>();
        try {
            s = Sesion.getSesionComercial();
            for (me_TableBeanBindingFileExcelAvanceMuestreos muestreo : avanceMuestreos) {
                try {
                    evaluarMuestreo(muestreo);
                } catch (ExceptionAdministrarPadronMuestreo eapl) {
                    MuestreoSuministroError muestreoSuministroError = new MuestreoSuministroError(muestreo.getIdCorrTbMuestreoMuestra(), muestreo.getNumInscripcion(), eapl.getErrorAvanceMuestreo().ordinal());
                    muestreosRechazados.add(muestreoSuministroError);
                    System.out.println(muestreo.getNumInscripcion() + " - " + eapl.getMessage());
                }
            }
            muestreoRechazo.setMuestreos(muestreosRechazados);
            if (!muestreosRechazados.isEmpty()) {
                ErrorAvanceMuestreo[] values = ExceptionAdministrarPadronMuestreo.ErrorAvanceMuestreo.values();
                ArrayList<String> mensajes = new ArrayList<String>();
                for (ErrorAvanceMuestreo error : values) {
                    mensajes.add(error.toString());
                }
                muestreoRechazo.setMapaMensajes(mensajes);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return muestreoRechazo;
    }
    
    @Override
    public void cargarAvanceMuestreoPorArchivoExcel(List<me_TableBeanBindingFileExcelAvanceMuestreos> muestreos, TbFileExcelPadronMuestreo tbFileExcelPadronMuestreo) throws Exception {
        Session s = null;
        Transaction tx = null;
        try {
            if(muestreos != null && !muestreos.isEmpty()){
                s = Sesion.getSesionComercial();
                tx = s.beginTransaction();
                tx.begin();
                DecimalFormat df = new DecimalFormat("#.##");
                int cantidadProcesados = 0;
                int cantidadAprobados = 0;
                int cantidadDesaprobados = 0;
                TbMuestreoDetalle tbMuestreoDetalleBuscar = (TbMuestreoDetalle)s.get(TbMuestreoDetalle.class,  muestreos.get(0).getIdCorrTbMuestreoMuestra());
                TbMuestreo tbMuestreo = tbMuestreoDetalleBuscar.getTbMuestreo();
                int tamanioMuestra = tbMuestreo.getTamanioMuestra();
                for (me_TableBeanBindingFileExcelAvanceMuestreos muestreo : muestreos) {
                    TbMuestreoDetalle tbMuestreoDetalle = (TbMuestreoDetalle)s.get(TbMuestreoDetalle.class, muestreo.getIdCorrTbMuestreoMuestra());
                    if(muestreo.getIdMuestreoResultadoMuestraT().equals(Parametro.idMuestreoResultadoMuestraT_OK.getVal()) || muestreo.getIdMuestreoResultadoMuestraT().equals(Parametro.idMuestreoResultadoMuestraT_FALLO.getVal())){
                        if(muestreo.getIdMuestreoResultadoMuestraT().equals(Parametro.idMuestreoResultadoMuestraT_OK.getVal())){
                            cantidadAprobados++;
                        }
                        if(muestreo.getIdMuestreoResultadoMuestraT().equals(Parametro.idMuestreoResultadoMuestraT_FALLO.getVal())){
                            cantidadDesaprobados++;
                        }
                        tbMuestreoDetalle.setIdMuestreoResultadoMuestraT(muestreo.getIdMuestreoResultadoMuestraT());
                        s.update(tbMuestreoDetalle);
                        cantidadProcesados++;
                    }
                }
                double porcentajeAprobados = cantidadAprobados*100/(double)tamanioMuestra;
                double porcentajeDesaprobados = cantidadDesaprobados*100/(double)tamanioMuestra;
                if(cantidadProcesados == tamanioMuestra){
                    tbFileExcelPadronMuestreo.setFlagProcesado(Boolean.TRUE);
                    s.update(tbFileExcelPadronMuestreo);
                }
                
                tbMuestreo.setPorcAprobados(Double.parseDouble(df.format(porcentajeAprobados)));
                tbMuestreo.setPorcDesaprobados(Double.parseDouble(df.format(porcentajeDesaprobados)));
                s.update(tbMuestreo);
                tx.commit();
            }
            
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    private void evaluarMuestreo(me_TableBeanBindingFileExcelAvanceMuestreos muestreo) throws ExceptionAdministrarPadronMuestreo {

        String codResultado = muestreo.getIdMuestreoResultadoMuestraT();
        codResultado = codResultado == null || codResultado.isEmpty() ? null : codResultado;
        
        if (codResultado == null) {
            throw new ExceptionAdministrarPadronMuestreo(ErrorAvanceMuestreo.VACIO_TIPO_RESULTADO_MUESTRA);
        }
        Parametro param = Parametro.getResultadoMuestraMuestreo(codResultado);
        if(param == null){
            throw new ExceptionAdministrarPadronMuestreo(ErrorAvanceMuestreo.NO_TIPO_RESULTADO_MUESTRA);
        }
    }
    //**************************************************************************
    public void setTbFileExcelPadronMuestreoFacadeLocal(TbFileExcelPadronMuestreoFacadeLocal tbFileExcelPadronMuestreoFacadeLocal) {
        this.tbFileExcelPadronMuestreoFacadeLocal = tbFileExcelPadronMuestreoFacadeLocal;
    }
    
    private TbFileExcelPadronMuestreoFacadeLocal tbFileExcelPadronMuestreoFacadeLocal;
}
