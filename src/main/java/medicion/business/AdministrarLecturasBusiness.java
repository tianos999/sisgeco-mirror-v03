/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package medicion.business;

import comercial.entity.TbCicloMedicion;
import comercial.entity.TbCicloMedicionPK;
import comercial.entity.TbHistoricoLecturas;
import comercial.entity.TbPeriodoPK;
import comercial.entity.TbRutaAvanceMedicion;
import comercial.entity.TbRutaAvanceMedicionPK;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import medicion.dao.AdministrarLecturasDAOLocal;
import medicion.dao.AdministrarPadronLecturasDAOLocal;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.EstadoLectura;
import pojo.TableBeanBinding_SecuenciaLectura;
import pojo.TableBeanBinding_SuministroNoHanSubidoLectura;
import pojo.me_TableBeanBinding_DataLecturaAnteriorParaCriticar;
import pojo.me_TableBeanBinding_DataPadronLecturasWS;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioListas;
import to.TO_HistoricoLecturasSuministro;

/**
 *
 * @author kelly
 */
public class AdministrarLecturasBusiness implements AdministrarLecturasBusinessLocal {
    
    private AdministrarLecturasDAOLocal administrarLecturasDAOLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private ServicioListas servicioListas;
    @Autowired
    private BeanBindingMedicionLocal beanBindingMedicionLocal;
    @Autowired
    private AdministrarPadronLecturasBusinessLocal administrarPadronLecturasBusinessLocal;
    @Autowired
    private AdministrarPadronLecturasDAOLocal administrarPadronLecturasDAOLocal;
    
    public ServicioListas getServicioListas() {
        return servicioListas;
    }
    
    public void setServicioListas(ServicioListas servicioListas) {
        this.servicioListas = servicioListas;
    }
    
    public AdministrarLecturasDAOLocal getAdministrarLecturasDAOLocal() {
        return administrarLecturasDAOLocal;
    }
    
    public void setAdministrarLecturasDAOLocal(AdministrarLecturasDAOLocal administrarLecturasDAOLocal) {
        this.administrarLecturasDAOLocal = administrarLecturasDAOLocal;
    }
    
    @Override
    public List<TO_HistoricoLecturasSuministro> buscarHistoricoLectSuministro(Integer provincia, Integer distrito, Integer ciclo, Integer anioI, Integer mesI, Integer anioF, Integer mesF, int opcion) throws Exception {
        List<TO_HistoricoLecturasSuministro> ListTO_HistoricoLecturas = null;
        List<TbHistoricoLecturas> ListTbHistoricoLecturas = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            switch (opcion) {
                case 1:
                    ListTO_HistoricoLecturas = administrarLecturasDAOLocal.buscarHistoricoLectPorProvDist(s, provincia, distrito, ciclo, anioI, mesI);
                    break;
                case 2:
                    ListTbHistoricoLecturas = administrarLecturasDAOLocal.buscarHistoricoLectPorPeriodo(s, anioI, mesI);
                    bindingTOHistoricoLecturasSuministro(ListTbHistoricoLecturas);
                    break;
                case 3:
                    ListTbHistoricoLecturas = administrarLecturasDAOLocal.buscarHistoricoLectPorRangoPeriodo(s, anioI, mesI, anioF, mesF);
                    bindingTOHistoricoLecturasSuministro(ListTbHistoricoLecturas);
                    break;
            }
            
        } finally {
            Sesion.cerrarSession(s);
        }
        return ListTO_HistoricoLecturas;
    }
    
    private List<TO_HistoricoLecturasSuministro> bindingTOHistoricoLecturasSuministro(List<TbHistoricoLecturas> ListTbHistoricoLecturas) {
        List<TO_HistoricoLecturasSuministro> ListTO_HistoricoLecturas = null;
        if (ListTbHistoricoLecturas != null && !ListTbHistoricoLecturas.isEmpty()) {
            ListTO_HistoricoLecturas = new ArrayList();
            for (TbHistoricoLecturas tbHistLect : ListTbHistoricoLecturas) {
                TO_HistoricoLecturasSuministro tO_HistoricoLecturas = new TO_HistoricoLecturasSuministro();
                tO_HistoricoLecturas.setIdProvincia(tbHistLect.getTbSuministro().getIdProvincia());
                tO_HistoricoLecturas.setIdDistrito(tbHistLect.getTbSuministro().getIdDistrito());
                tO_HistoricoLecturas.setDescProvincia(servicioListas.buscarProvincia(tO_HistoricoLecturas.getIdProvincia()).getDescripcionProvincia());
                tO_HistoricoLecturas.setDescDistrito(servicioListas.buscarDistrito(tO_HistoricoLecturas.getIdProvincia(), tO_HistoricoLecturas.getIdDistrito()).getDescripcionDistrito());
                tO_HistoricoLecturas.setNumInscripcion(new BigInteger(tbHistLect.getTbSuministro().getNumInscripcion().toString()));
                tO_HistoricoLecturas.setPeriodoAnio(tbHistLect.getTbPeriodo().getTbPeriodoPK().getIdPeriodoAnio());
                tO_HistoricoLecturas.setPeriodoMes(tbHistLect.getTbPeriodo().getTbPeriodoPK().getIdPeriodoMes());
                ListTO_HistoricoLecturas.add(tO_HistoricoLecturas);
            }
        }
        return ListTO_HistoricoLecturas;
    }
    
    @Override
    public Map<Integer, String> cerrarRutasLectura(int idProvincia, int idDistrito, HashMap<Integer, Integer> rutas, TbPeriodoPK tbPeriodoPK) throws ExceptionComercial, Exception {
        Session s = null;
        Map<Integer, String> mapa = null;
        try {
            s = Sesion.getSesionComercial();
            Set<Entry<Integer, Integer>> entrySet = rutas.entrySet();
            List<TbRutaAvanceMedicion> listaTbRutaAvanceMedicions = new ArrayList<TbRutaAvanceMedicion>();
            mapa = new HashMap<Integer, String>();
            TbRutaAvanceMedicion tbRutaAvanceMedicion = null;
            TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK = null;
            Integer idCiclo = -1;
            for (Entry<Integer, Integer> ruta : entrySet) {
                tbRutaAvanceMedicionPK = new TbRutaAvanceMedicionPK();
                tbRutaAvanceMedicionPK.setIdCiclo(ruta.getValue());
                idCiclo = ruta.getValue();
                tbRutaAvanceMedicionPK.setIdDistritoCiclo(idDistrito);
                tbRutaAvanceMedicionPK.setIdPeriodoAnio(tbPeriodoPK.getIdPeriodoAnio());
                tbRutaAvanceMedicionPK.setIdPeriodoMes(tbPeriodoPK.getIdPeriodoMes());
                tbRutaAvanceMedicionPK.setIdProvinciaCiclo(idProvincia);
                tbRutaAvanceMedicionPK.setNumCorrRutaLectura(ruta.getKey());
                
                tbRutaAvanceMedicion = administrarPadronLecturasBusinessLocal.buscarTbRutaAvanceMedicion(s, tbRutaAvanceMedicionPK);
                if (tbRutaAvanceMedicion == null) {
                    mapa.put(ruta.getKey(), "NO EXITE RUTA DE AVANCE MEDICI&Oacute;N");
                    continue;
                }
                if (tbRutaAvanceMedicion.getFlagCerrada()) {
                    mapa.put(ruta.getKey(), "RUTA DE AVANCE MEDICI&Oacute;N CERRADA");
                    continue;
                }
                if (tbRutaAvanceMedicion.getNroSuministrosRegistrados()==0) {
                    mapa.put(ruta.getKey(), "RUTA DE AVANCE SIN LECTURA");
                    continue;
                }
                listaTbRutaAvanceMedicions.add(tbRutaAvanceMedicion);
            }
            List<TableBeanBinding_SuministroNoHanSubidoLectura> lista = administrarLecturasDAOLocal.obtenerSuministroQueNoHanSubidoLectura(s, tbPeriodoPK.getIdPeriodoAnio(), tbPeriodoPK.getIdPeriodoMes(), idProvincia, idDistrito, idCiclo);
            if(lista != null && !lista.isEmpty()){
                throw new ExceptionComercial("SE ENCONTRÓ " +lista.size()+" SUMINISTRO(S) QUE NO LE HAN SUBIDO LA(S) LECTURA(S)");
            }
            rutas:
            for (TbRutaAvanceMedicion tbRutaAvanceMedicion1 : listaTbRutaAvanceMedicions) {
                List<EstadoLectura> estadoLecturas = administrarLecturasDAOLocal.buscarHistoricoLectPorPeriodoRuta(s, tbPeriodoPK.getIdPeriodoAnio(), tbPeriodoPK.getIdPeriodoMes(), tbRutaAvanceMedicion1.getTbRutaAvanceMedicionPK().getNumCorrRutaLectura(),tbRutaAvanceMedicion1.getTbRutaAvanceMedicionPK().getIdProvinciaCiclo(),tbRutaAvanceMedicion1.getTbRutaAvanceMedicionPK().getIdDistritoCiclo(),tbRutaAvanceMedicion1.getTbRutaAvanceMedicionPK().getIdCiclo());

                /*--LAS RUTAS SE PUEDEN CERRAR SIN QUE TODAS LAS CRÍTICAS DE LECTURAS ESTEN LEVANTADAS EXCEPTO LAS KE TIENE LECTURAS QUE GENERAN CONSUMOS NEGATIVOS
                 * 
                 * lecturas:*/
                for (EstadoLectura estadoLectura : estadoLecturas) {
                    if (estadoLectura.isLecturaFlagCriticada()) {//tipo =5
                        if(estadoLectura.getTipoCritica().equals(Parametro.IdTipoLecturaCriticaT_DIFERENCIA_NEGATIVA.getVal())){
                            mapa.put(tbRutaAvanceMedicion1.getTbRutaLectura().getIdRutaLectura(), "CONTIENE SUMINISTROS CON LECTURAS NEGATIVAS");
                        }else{
                            mapa.put(tbRutaAvanceMedicion1.getTbRutaLectura().getIdRutaLectura(), "CONTIENE SUMINISTROS CON LECTURAS CRITICADAS NO LEVANTADAS");
                        }
                        continue rutas;
                    }
                }
                try {
                    administrarPadronLecturasDAOLocal.cerrarRuta(s, tbRutaAvanceMedicion1);
                    
                } catch (RuntimeException re) {
                    mapa.put(tbRutaAvanceMedicion1.getTbRutaAvanceMedicionPK().getNumCorrRutaLectura(), re.getMessage());
                }
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        
        return mapa;
    }
    
    @Override
    public Map<Integer, String> cerrarCiclosMedicion(int idProvincia, int idDistrito, ArrayList<Integer> ciclos, TbPeriodoPK tbPeriodoPK) throws ExceptionComercial, Exception {
        
        List<TbCicloMedicion> listaTbCicloMedicion = new ArrayList<TbCicloMedicion>();
        Map<Integer, String> mapa = new HashMap<Integer, String>();
        TbCicloMedicion cicloMedicion = null;
        TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK = null;
        for (Integer ciclo : ciclos) {
            TbCicloMedicionPK tbCicloMedicionPK = new TbCicloMedicionPK(tbPeriodoPK.getIdPeriodoAnio(), tbPeriodoPK.getIdPeriodoMes(), idProvincia, idDistrito, ciclo);
            cicloMedicion = beanBindingMedicionLocal.buscarCicloMedicion(tbCicloMedicionPK);
            if (cicloMedicion == null) {
                mapa.put(ciclo, "NO EXITE CICLO DE MEDICI&Oacute;N");
                continue;
            }
            
            if (cicloMedicion.getFlagCierre()) {
                mapa.put(ciclo, "CICLO DE MEDICI&Oacute;N CERRADA");
                continue;
            }
            listaTbCicloMedicion.add(cicloMedicion);
        }
        ciclos:
        for (TbCicloMedicion tbCicloMedicion : listaTbCicloMedicion) {
            tbRutaAvanceMedicionPK = new TbRutaAvanceMedicionPK();
            tbRutaAvanceMedicionPK.setIdCiclo(tbCicloMedicion.getTbCicloMedicionPK().getIdCiclo());
            tbRutaAvanceMedicionPK.setIdDistritoCiclo(tbCicloMedicion.getTbCicloMedicionPK().getIdDistritoCiclo());
            tbRutaAvanceMedicionPK.setIdPeriodoAnio(tbCicloMedicion.getTbCicloMedicionPK().getIdPeriodoAnio());
            tbRutaAvanceMedicionPK.setIdPeriodoMes(tbCicloMedicion.getTbCicloMedicionPK().getIdPeriodoMes());
            tbRutaAvanceMedicionPK.setIdProvinciaCiclo(tbCicloMedicion.getTbCicloMedicionPK().getIdProvinciaCiclo());
            List<TbRutaAvanceMedicion> tbRutaAvanceMedicions = administrarPadronLecturasBusinessLocal.buscarTbRutasAvanceMedicion(tbRutaAvanceMedicionPK);
            rutas:
            for (TbRutaAvanceMedicion tbRutaAvanceMedicion : tbRutaAvanceMedicions) {
                if (!tbRutaAvanceMedicion.getFlagCerrada()) {
                    mapa.put(tbCicloMedicion.getTbCicloMedicionPK().getIdCiclo(), "CONTIENE RUTAS QUE NO ESTAN CERRADAS");
                    continue ciclos;
                }
            }
            try {
                administrarPadronLecturasBusinessLocal.cerrarCicloAvanceMedicion(tbCicloMedicion.getTbCicloMedicionPK());
            } catch (RuntimeException re) {
                mapa.put(tbCicloMedicion.getTbCicloMedicionPK().getIdCiclo(), re.getMessage());
            }
        }
        return mapa;
    }
    
    @Override
    public List<TableBeanBinding_SecuenciaLectura> buscarTBBSecuenciasRutaLectura(int numCorrRuta) {
        Session s = null;
        List<TableBeanBinding_SecuenciaLectura> tbbsl = null;
        try {
            s = Sesion.getSesionComercial();
            tbbsl = administrarLecturasDAOLocal.buscarTBBSecuenciasRutaLectura(s, numCorrRuta);
            filtrarHabilitadosSecuenciaRutaLectura(tbbsl);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbbsl;
    }
    
    @Override
    public List<TableBeanBinding_SuministroNoHanSubidoLectura> obtenerSuministroQueNoHanSubidoLectura(int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo) throws Exception{
        Session s = null;
        List<TableBeanBinding_SuministroNoHanSubidoLectura> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarLecturasDAOLocal.obtenerSuministroQueNoHanSubidoLectura(s, v_periodo_anio, v_periodo_mes, v_provincia, v_distrito, v_ciclo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<TableBeanBinding_SuministroNoHanSubidoLectura> obtenerSuministroQueNoHanSubidoLecturaBySector(int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo, int v_idSector) throws Exception{
        Session s = null;
        List<TableBeanBinding_SuministroNoHanSubidoLectura> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarLecturasDAOLocal.obtenerSuministroQueNoHanSubidoLecturaBySector(s, v_periodo_anio, v_periodo_mes, v_provincia, v_distrito, v_ciclo, v_idSector);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public Boolean verificarHayCriticasSinLevantar(int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo) throws Exception{
        Session s = null;
        Boolean  hayCriticasSinLevantar = Boolean.FALSE;
        try {
            s = Sesion.getSesionComercial();
            hayCriticasSinLevantar = this.administrarLecturasDAOLocal.verificarHayCriticasSinLevantar(s, v_periodo_anio, v_periodo_mes, v_provincia, v_distrito, v_ciclo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return hayCriticasSinLevantar;
    }
    private void filtrarHabilitadosSecuenciaRutaLectura(List<TableBeanBinding_SecuenciaLectura> tbbsl) {
        List<TableBeanBinding_SecuenciaLectura> listaSecuenciaDeshabilitada = new ArrayList<TableBeanBinding_SecuenciaLectura>(1);
        if (tbbsl != null && !tbbsl.isEmpty()) {
            for (TableBeanBinding_SecuenciaLectura secuenciaLectura : tbbsl) {
                if (!secuenciaLectura.isHabilitado()) {
                    listaSecuenciaDeshabilitada.add(secuenciaLectura);                    
                }
            }
            if (!listaSecuenciaDeshabilitada.isEmpty()) {
                tbbsl.removeAll(listaSecuenciaDeshabilitada);
            }            
        }
    }
    
    @Override
    public List<me_TableBeanBinding_DataPadronLecturasWS> obtenerDataPadronLecturasWS(int anio, int mes, int idProvincia, int idDistrito, int idCiclo, int numRuta) throws Exception{
        Session s = null;
        List<me_TableBeanBinding_DataPadronLecturasWS> listaDataPadronLecturasWS = null;
        try {
            s = Sesion.getSesionComercial();
            listaDataPadronLecturasWS = this.administrarPadronLecturasDAOLocal.obtenerDataPadronLecturasWS(s, anio, mes, idProvincia, idDistrito, idCiclo, numRuta);
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaDataPadronLecturasWS;
    }
    
    @Override
    public Boolean verificarHayCriticasSinLevantarCicloSector(int idPeriodoAnio, int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo, int idSector) throws Exception {
        Session s = null;
        Boolean hayCriticasSinLevantar = Boolean.FALSE;
        try {
            s = Sesion.getSesionComercial();
            hayCriticasSinLevantar = this.administrarLecturasDAOLocal.verificarHayCriticasSinLevantarCicloSector(s, idPeriodoAnio, idPeriodoMes, idProvincia, idDistrito, idCiclo, idSector);
        } finally {
            Sesion.cerrarSession(s);
        }
        return hayCriticasSinLevantar;
    }
    
    @Override
    public Boolean verificarHayAtipicosRegistradosPeriodoProvDistCicloSector(int idPeriodoAnio, int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo, int idSector) throws Exception {
        Session s = null;
        Boolean hayCriticasSinLevantar = Boolean.FALSE;
        try {
            s = Sesion.getSesionComercial();
            hayCriticasSinLevantar = this.administrarLecturasDAOLocal.verificarHayAtipicosRegistradosPeriodoProvDistCicloSector(s, idPeriodoAnio, idPeriodoMes, idProvincia, idDistrito, idCiclo, idSector);
        } finally {
            Sesion.cerrarSession(s);
        }
        return hayCriticasSinLevantar;
    }
    
    @Override
    public Integer guardarListaConsumosAtipicos(int idPeriodoAnio, int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo, int idSector) throws Exception {
        Session s = null;
        Integer cantidadGuardados = 0;
        String idUsuario;
        try {
            s = Sesion.getSesionComercial();
            idUsuario = servicioUsuario.getDniUsuario();
            cantidadGuardados = this.administrarLecturasDAOLocal.guardarListaConsumosAtipicos(s, idPeriodoAnio, idPeriodoMes, idProvincia, idDistrito, idCiclo, idSector, idUsuario);
        } finally {
            Sesion.cerrarSession(s);
        }
        return cantidadGuardados;
    }
    
    @Override
    public me_TableBeanBinding_DataLecturaAnteriorParaCriticar obtenerDataLecturaAnteriorParaCriticar(int anio, int mes, Long numInscripcion) throws Exception{
        Session s = null;
        me_TableBeanBinding_DataLecturaAnteriorParaCriticar meAnteriorParaCriticar = null;
        try {
            s = Sesion.getSesionComercial();
            meAnteriorParaCriticar = this.administrarPadronLecturasDAOLocal.obtenerDataLecturaAnteriorParaCriticar(s, anio, mes, numInscripcion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return meAnteriorParaCriticar;
    }
    
    @Override
    public me_TableBeanBinding_DataPadronLecturasWS obtenerInfoSuministrosParaSubirLecturasWS(int anio, int mes, int idProvincia, int idDistrito, int idCiclo, int numRuta) throws Exception {
        Session s = null;
        me_TableBeanBinding_DataPadronLecturasWS infoSuministrosParaSubirLecturasWS = null;
        try {
            s = Sesion.getSesionComercial();
            infoSuministrosParaSubirLecturasWS = this.administrarPadronLecturasDAOLocal.obtenerInfoSuministrosParaSubirLecturasWS(s, anio, mes, idProvincia, idDistrito, idCiclo, numRuta);
        } finally {
            Sesion.cerrarSession(s);
        }
        return infoSuministrosParaSubirLecturasWS;
    }
    
    @Override
    public me_TableBeanBinding_DataPadronLecturasWS obtenerInfoSuministroParaSubirLecturaWS(Long numSuministro, int anio, int mes) throws Exception {
        Session s = null;
        me_TableBeanBinding_DataPadronLecturasWS infoSuministroParaSubirLecturaWS = null;
        try {
            s = Sesion.getSesionComercial();
            infoSuministroParaSubirLecturaWS = this.administrarPadronLecturasDAOLocal.obtenerInfoSuministroParaSubirLecturaWS(s, numSuministro, anio, mes);
        } finally {
            Sesion.cerrarSession(s);
        }
        return infoSuministroParaSubirLecturaWS;
    }
}
