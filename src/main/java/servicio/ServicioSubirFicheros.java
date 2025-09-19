package servicio;

import alertas.dao.AdministrarAlertasDAO;
import cas.delegate.DelegateCAS;
import catastro.delegate.DelegateCatastro;
import cobranza.delegate.DelegateCobranza;
import comercial.entity.TbCronogramaFacturacion;
import comercial.entity.TbCronogramaFacturacionPK;
import comercial.entity.TbDistrito;
import comercial.entity.TbDocumentosEscaneados;
import comercial.entity.TbFileExcelPadronLecturas;
import comercial.entity.TbFileExcelPadronMuestreo;
import comercial.entity.TbMedicionCodigos;
import comercial.entity.TbPlanillaBancos;
import comercial.entity.TbResultados;
import comercial.entity.TbRutaAvanceMedicion;
import comercial.entity.TbRutaLectura;
import comercial.entity.TbSecuenciaLectura;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSuministro;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import comercial.sesion.upload.ArchivosAvanceLecturas;
import exceptions.ExceptionAdministrarPadronLecturas;
import exceptions.ExceptionSuministroProgramaCortesArchivo;
import exceptions.ExceptionSuministroRechazado;
import exceptions.ExceptionUpDownFile;
import exceptions.ExceptionUsuario;
import exceptions.ParseExcelException;
import exceptions.ParseExcelException.ParseTipo;
import facturacion.delegate.DelegateFacturacion;
import helper.Fecha;
import helper.Funciones;
import helper.ParseExcel;
import helper.Ses;
import helper.SubirFichero;
import helper.SubirFicheroAvanceLecturas;
import helper.SubirFicheroAvanceMuestreo;
import helper.SubirFicheroCriticas;
import helper.SubirFicheroCuotasConvenioEncargado;
import helper.SubirFicheroImagen;
import helper.SubirFicheroPadronLecturasMasivo;
import helper.SubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras;
import helper.SubirFicheroResultadoAcciones;
import helper.SubirFicheroSumCas;
import helper.SubirFicheroSuministroCargaTrabajoOperadorManual;
import helper.SubirFicheroSuministroGestionCobranza;
import helper.SubirFicheroSuministroProgramaCortesManual;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import jxl.Cell;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import mac.delegate.DelegateMAC;
import medicion.business.AdministrarPadronLecturasBusinessLocal;
import medicion.delegate.DelegateMedicion;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;
import pojo.CAS_TableBeanBindingFileExcelResultadoAcciones;
import pojo.LecturaSuministroError;
import pojo.LevantaLecturaRechazo;
import pojo.LevantaMuestreoRechazo;
import pojo.LevantaResultadoAccionesRechazo;
import pojo.MuestreoSuministroError;
import pojo.ResultadoAccionesError;
import pojo.SuministroProgramaCortesError;
import pojo.SuministroRechazadoInconsistencia;
import pojo.SuministrosAceptados;
import pojo.SuministrosAptosCargaTrabajoOperadorArchivo;
import pojo.SuministrosAptosProgramaCortesArchivo;
import pojo.SuministrosCargaTrabajoOperadorError;
import pojo.SuministrosCargaTrabajoOperadorRechazo;
import pojo.SuministrosProgramaCortesRechazo;
import pojo.SuministrosRechazados;
import pojo.TableBeanBindingFileExcelCuotasConvenioEncargo;
import pojo.me_TableBeanBindingFileExcelAvanceLecturas;
import pojo.me_TableBeanBindingFileExcelAvanceMuestreos;
import recaudacion.business.BusinessPagosLocal;
import recaudacion.bancos.MetodosImportacion;
import recaudacion.bancos.modelo.archivos.ArchivoInterpretado;
import recaudacion.bancos.modelo.registros.RegistroInterpretadoBanBif;
import recaudacion.bancos.modelo.registros.RegistroInterpretadoBcp;
import recaudacion.bancos.modelo.registros.RegistroInterpretadoCajaPaita;
import recaudacion.bancos.modelo.registros.RegistroInterpretadoCajaPiura;
import recaudacion.bancos.modelo.registros.RegistroInterpretadoCajaSullana;
import recaudacion.bancos.modelo.registros.RegistroInterpretadoContinental;
import recaudacion.bancos.modelo.registros.RegistroInterpretadoCrediBcp;
import recaudacion.bancos.modelo.registros.RegistroInterpretadoSagaFalabella;
import recaudacion.bancos.modelo.registros.RegistroInterpretadoTelefonica;
import seguridad.pojo.se_TableBeanBinding_UsuariosPorSistema;
import seguridad.servicios.ServicioUsuario;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import to.TO_CriticasLecturasMasivo;
import to.TO_CuotasConvenioEncargo;
import to.TO_ResultadoArchivoCobradoEntidadFinanciera;
import to.TO_SuministroDatos;
import to.TableBeanBindingFileExcelCriticas;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

/**
 *
 * @author cesar
 */
@Service("myServicioSubida")
public class ServicioSubirFicheros {
	
	private static Logger verlog = LoggerFactory.getLogger(ServicioSubirFicheros.class);

    @Value("${carpeta_tmp}")
    private String directorioLibroResultadoAcciones;

	private String directorioDestino;
	private String directorioImagenesImpedimentosCas;
	private String directorioFileSqlite;
	private String directorioFileBancos;
	
	private MetodosImportacion<RegistroInterpretadoBcp> metodosImportacionBCP;
	private MetodosImportacion<RegistroInterpretadoCajaPiura> metodosImportacionCajaPiura;
	private MetodosImportacion<RegistroInterpretadoCajaSullana> metodosImportacionCajaSullana;
	private MetodosImportacion<RegistroInterpretadoContinental> metodosImportacionContinental;
	private MetodosImportacion<RegistroInterpretadoSagaFalabella> metodosImportacionSagaFalabella;
	private MetodosImportacion<RegistroInterpretadoTelefonica> metodosImportacionTelefonica;
	
	@Autowired
	private DelegateCatastro myDelegateCatastro;
	@Autowired
	private DelegateMedicion myDelegateMedicion;
	@Autowired
	private DelegateFacturacion myDelegateFacturacion;
	@Autowired
	public DelegateMAC myDelegateMac;
	@Autowired
	private DelegateCAS myDelegateCAS;
	@Autowired
	private DelegateCobranza myDelegateCobranza;
	@Autowired
	private AdministrarAlertasDAO administrarAlertasDAO;
	@Autowired
	private ServicioUsuario servicioUsuario;
	@Autowired
	private ServicioListas servicioListas;
	@Autowired
	private AdministrarPadronLecturasBusinessLocal administrarPadronLecturasBusinessLocal;
	@Autowired
	SeguridadDelegate seguridadDelegate;
	@Autowired
	private BusinessPagosLocal businessPagosLocal;
	@Autowired
	private MetodosImportacion<RegistroInterpretadoCajaPaita> metodosImportacionCajaPaita;
	@Autowired
	private MetodosImportacion<RegistroInterpretadoCrediBcp> metodosImportacionCrediBcp;
	@Autowired
	private MetodosImportacion<RegistroInterpretadoBanBif> metodosImportacionBanBif;
	@Autowired
	ArchivosAvanceLecturas archivosAvanceLecturas;
	@Autowired
	private ResourceLoader resourceLoader;

    public String guardarFicheroCatastro(SubirFichero subirFichero) throws ExceptionUpDownFile {
    	
        String rpta = "";
        boolean confirmaaccion = false;
        
        if (subirFichero != null && subirFichero.getNumInscripcionSubirFicheroCastro() != null && subirFichero.getTipoDocSubirFicheroCastro() != null) {

            String nombreArchivo = subirFichero.getNombreSubida();
            String nombreArchivoSubida = nombreArchivo.substring(nombreArchivo.indexOf(".") + 1);
            verlog.debug("nombreArchivoSubida: " + nombreArchivoSubida);
            subirFichero.setNombreSubida(nombreArchivoSubida);

            TbDocumentosEscaneados tbDocumentosEscaneados = new TbDocumentosEscaneados();
            tbDocumentosEscaneados.setDireccionEscaneo(subirFichero.getNombreSubida());
            tbDocumentosEscaneados.setFechaSubida(Calendar.getInstance().getTime());
            tbDocumentosEscaneados.setIdTipoDocumentoT(subirFichero.getTipoDocSubirFicheroCastro());

            int opcion = Integer.parseInt(subirFichero.getOpcionSubirFicheroCastro());
            TbSuministro tbSuministro = null;
            TbSolicitudServicio tbSolicitudServicio = null;
            boolean permitirAnulados = false;
            
            try {
                if (opcion == 1) {
                    try {
                        tbSuministro = myDelegateCatastro.buscarSuministro(Long.parseLong(subirFichero.getNumInscripcionSubirFicheroCastro()), permitirAnulados);
                    } catch (Exception e) {
                        verlog.warn(" ServicioSubirFicheros" + opcion + " ----", e.getStackTrace());
                    }
                    if (tbSuministro != null) {
                        tbDocumentosEscaneados.setTbSuministro(tbSuministro);
                        confirmaaccion = true;
                    } else {
                        rpta = "ERROR****EL SUMINISTRO NO EXISTE";
                    }
                } else if (opcion == 2) {
                    try {
                        tbSolicitudServicio = myDelegateMac.buscarSolicitudServicio(Long.parseLong(subirFichero.getNumSolicitudSubirFicheroCastro()));
                    } catch (Exception e) {
                        verlog.warn(" ServicioSubirFicheros" + opcion + "----", e.getStackTrace());
                    }
                    if (tbSolicitudServicio != null) {
                        tbDocumentosEscaneados.setTbSolicitudServicio(new TbSolicitudServicio(tbSolicitudServicio.getNumSolicitud()));
                        confirmaaccion = true;
                    } else {
                        rpta = "ERROR****LA SOLICITUD NO EXISTE";
                    }
                } else if (opcion == 3) {
                    try {
                        tbSuministro = myDelegateCatastro.buscarSuministro(Long.parseLong(subirFichero.getNumInscripcionSubirFicheroCastro()), permitirAnulados);
                        tbSolicitudServicio = myDelegateMac.buscarSolicitudServicio(Integer.parseInt(subirFichero.getNumSolicitudSubirFicheroCastro()));
                    } catch (Exception e) {
                        verlog.warn(" ServicioSubirFicheros" + opcion + " ----", e.getStackTrace());
                    }
                    if (tbSuministro != null && tbSolicitudServicio != null && subirFichero.getNumSolicitudSubirFicheroCastro() != null) {
                        tbDocumentosEscaneados.setTbSuministro(tbSuministro);
                        tbDocumentosEscaneados.setTbSolicitudServicio(new TbSolicitudServicio(tbSolicitudServicio.getNumSolicitud()));
                        confirmaaccion = true;
                    } else {
                        rpta = "ERROR****EL SUMINISTRO O LA SOLICITUD NO EXISTEN";
                    }
                }
                if (confirmaaccion) {
                    tbDocumentosEscaneados.setIdOperador(subirFichero.getDniUsuario());
                    myDelegateCatastro.guardarDocumentoEscaneadoSuministro(tbDocumentosEscaneados);
                    try {
                        File f = new File(directorioDestino + subirFichero.getNombreSubida());
                        subirFichero.getFileItem().write(f);
                        subirFichero.setSubidaExitosa(true);
                        rpta = "SE CARG&Oacute; ARCHIVO SATISFACTORIAMENTE";
                    } catch (Exception e) {
                        subirFichero.setSubidaExitosa(false);
                        verlog.warn("ERROR SUBIR ARCHIVO", e);
                        rpta = "ERROR: NO SE PUDO CARGAR ARCHIVO. DIRECTORIO DESTINO NO ENCONTRADO" + e.toString();
                    }
                } else {
                    subirFichero.setSubidaExitosa(false);
                }
            } catch (Exception e) {
                verlog.warn(" ServicioSubirFicheros ----", e.toString());
                verlog.warn(e.toString(), e);
                rpta = "EXCEPCION:EL SUMINISTRO O LA SOLICITUD NO EXISTEN";
                subirFichero.setSubidaExitosa(false);
            }
        } else {
            rpta = "ERROR:EL SUMINISTRO O LA SOLICITUD NO EXISTEN";
            subirFichero.setSubidaExitosa(false);
        }
        subirFichero.setMensajeGuardado(rpta);
        return rpta;
    }

    public String guardarImagenesImpedimentoCas(SubirFicheroImagen subirFicheroImagen) throws ExceptionUpDownFile {
        String rpta = "";
        boolean confirmacion = Boolean.FALSE;
        
        if (subirFicheroImagen != null && subirFicheroImagen.getIdAccion() != null) {

            String nombreArchivo = subirFicheroImagen.getNombreSubida();
            String nombreArchivoSubida = nombreArchivo.substring(nombreArchivo.indexOf(".") + 1);
            subirFicheroImagen.setNombreSubida(nombreArchivoSubida);
            TbResultados tbResultados;
            
            try {
                tbResultados = this.myDelegateCAS.getTbResultados(subirFicheroImagen.getIdAccion());
                if (tbResultados != null) {
                    if (tbResultados.getTbTipoObservacion() != null) {
                        tbResultados.setDireccionEscaneo(subirFicheroImagen.getNombreSubida());
                        tbResultados.setDniUploaderImagen(subirFicheroImagen.getDniUsuario());
                        confirmacion = Boolean.TRUE;
                    } else {
                        subirFicheroImagen.setSubidaExitosa(false);
                        rpta = "ERROR: RESULTADO DE ACCIÓN NO PRESENTA IMPEDIMENTO";
                    }
                } else {
                    subirFicheroImagen.setSubidaExitosa(false);
                    rpta = "ERROR: ACCIÓN NO PRESENTA RESULTADO REGISTRADO";
                }
                
                if (confirmacion) {
                    this.myDelegateCAS.actualizarTbResultados(tbResultados);
                    try {
                        File f = new File(directorioImagenesImpedimentosCas + subirFicheroImagen.getNombreSubida());
                        subirFicheroImagen.getFileItem().write(f);
                        subirFicheroImagen.setSubidaExitosa(true);
                        rpta = "SE CARG&Oacute; IMAGEN SATISFACTORIAMENTE";
                    } catch (Exception e) {
                        subirFicheroImagen.setSubidaExitosa(false);
                        verlog.warn("ERROR AL SUBIR IMAGEN", e);
                        rpta = "ERROR: NO SE PUDO CARGAR IMAGEN. DIRECTORIO DESTINO NO ENCONTRADO" + e.toString();
                    }
                }
            } catch (Exception e) {
                verlog.warn("guardarImagenesImpedimentoCas ----", e.toString());
                verlog.warn(e.toString(), e);
                rpta = "" + e.getMessage();
                subirFicheroImagen.setSubidaExitosa(false);
            }
        } else {
            rpta = "ERROR:EL ID ACCIÓN NO EXISTE";
            subirFicheroImagen.setSubidaExitosa(false);
        }
        
        subirFicheroImagen.setMensajeGuardado(rpta);
        return rpta;
    }

    private boolean existeArchivoAvanceLecturas(SubirFicheroAvanceLecturas subirFicheroAvanceLecturas) {
        return subirFicheroAvanceLecturas != null && subirFicheroAvanceLecturas.getNombreNeoFile() != null;
    }

    private void eliminarArchivoAvanceLecturas(SubirFicheroAvanceLecturas subirFicheroAvanceLecturas) {
      
      // ELIMINAR ARCHIVO -- COMENTADO DURANTE TESTING :: 009977A
      /*
      String directorio = directorioDestino != null ? directorioDestino : "";
      String pathname = directorio + subirFicheroAvanceLecturas.getNombreNeoFile();
      
      File file = new File(pathname);
      file.delete();
      */
      subirFicheroAvanceLecturas.setMensaje("El EXCEL que acaba de ser subido, no es encontrado en el FOLDER del servidor.");
      subirFicheroAvanceLecturas.setSubidaExitosa(false);
    }

    private void asignarDatoAvanceLecturas(me_TableBeanBindingFileExcelAvanceLecturas temp, Cell celda) throws ParseExcelException {
        switch (celda.getColumn()) {
            case 24: // COLUMNA "Y": este valor viene desde el EXCEL cargado en la pantalla "PROCESAR AVANCE LECTURAS"
                temp.setIdHistoricoLecturas(ParseExcel.getContenidoLong(celda));
                break;
            case 1:
                temp.setNumInscripcion(ParseExcel.getContenidoLong(celda));
                break;
            case 2:
                temp.setCodCatastral(ParseExcel.getContenidoNoEmpty(celda));
                break;
            case 3:
                temp.setDireccion(ParseExcel.getContenidoNoEmpty(celda));
                break;
            case 4:
                temp.setNombre(ParseExcel.getContenidoNoEmpty(celda));
                break;
            case 6:
                temp.setIdMedidor(ParseExcel.getContenidoNoEmpty(celda));
                break;
            case 7:
                String trim = ParseExcel.getContenidoNoEmpty(celda);
                boolean esImpedimento = verificaCodigoLecturaImpedimento(ParseExcel.getContenidoInt(celda), celda);
                temp.setCodLectura("" + ParseExcel.getContenidoInt(celda));
                temp.setImpedimento(esImpedimento);
                break;
            case 8:
                String trim2 = celda.getContents().trim();
                if (trim2.isEmpty()) {
                    temp.setLectura(null);
                } else {
                    temp.setLectura(ParseExcel.getContenidoIntNoNegativeNoMayorDigitosLectura(celda));
                }
                break;
            case 9:
                String trim3 = celda.getContents().trim();
                if (trim3.isEmpty()) {
                    temp.setLecturaParalela(null);
                } else {
                    temp.setLecturaParalela(ParseExcel.getContenidoIntNoNegativeNoMayorDigitosLectura(celda));
                }
                break;
            case 10:
                temp.setFechaLectura(ParseExcel.getContenidoFecha(celda).getFecha());
                break;
            case 11:
                temp.setCodObservacion(ParseExcel.getContenido(celda));
                break;
            case 12:
                temp.setMedidorEncontrado(ParseExcel.getContenido(celda));
                break;
        }
    }

    private boolean verificaCodigoLecturaImpedimento(int celdaCodigoLectura, Cell celda) throws ParseExcelException{
        boolean esImpedimento = Boolean.TRUE;
        List<TbMedicionCodigos> buscarCodigosLectura = myDelegateMedicion.buscarCodigosLectura();
        
        for (TbMedicionCodigos tbMedicionCodigos : buscarCodigosLectura) {
            if (tbMedicionCodigos.getId() == celdaCodigoLectura) {
                if(!tbMedicionCodigos.getFlagHabilitado()){
                    int fila = celda.getRow() + 1;
                    int columna = celda.getColumn() + 1;
                    String contenido = celda.getContents().trim();
                    ParseTipo parseTipo = null;
                    if(tbMedicionCodigos.getNormal()){
                        parseTipo = ParseExcelException.ParseTipo.CODIGO_LECTURA_DESHABILITADO;
                    }
                    if(tbMedicionCodigos.getImpedimento()){
                        parseTipo = ParseExcelException.ParseTipo.CODIGO_IMPEDIMENTO_LECTURA_DESHABILITADO;
                    }
                    if(tbMedicionCodigos.getObservacion()){
                        parseTipo = ParseExcelException.ParseTipo.CODIGO_OBSERVACION_LECTURA_DESHABILITADO;
                    }
                    throw new ParseExcelException(fila, columna, contenido, parseTipo);
                }
                if (tbMedicionCodigos.getNormal()) {
                    esImpedimento = Boolean.FALSE;
                }
                break;
            }
        }
        
        return esImpedimento;
    }

    private void cargarAvanceLectura(EvaluacionAvanceLecturas evaluacionAvanceLecturas, 
        SubirFicheroAvanceLecturas subirFicheroAvanceLecturas, 
        TbFileExcelPadronLecturas tbFileExcelPadronLecturas, 
        int idProvinciaPadronLecturas, int idDistritoPadronLecturas) throws Exception {
      
        ArrayList<me_TableBeanBindingFileExcelAvanceLecturas> lecturasCorrectas = evaluacionAvanceLecturas.getLecturasCorrectas();

        try {
            tbFileExcelPadronLecturas.setFlagProcesado(true);
            myDelegateMedicion.cargarAvanceLecturaPorPadron(lecturasCorrectas, tbFileExcelPadronLecturas);
            List<se_TableBeanBinding_UsuariosPorSistema> lista = seguridadDelegate.listaUsuariosPorSistema(Parametro.IdArea_MEDICION.getInt());
            subirFicheroAvanceLecturas.setArchivoProcesado(true);
            TbDistrito tbDistrito = servicioListas.buscarDistrito(tbFileExcelPadronLecturas.getIdProvincia(), tbFileExcelPadronLecturas.getIdDistrito());
            
            String msg = String.format("PADR&Oacute;N DE LECTURAS DE %s - %s, CICLO %s, SECTOR %s; SE HA CARGADO CORRECTAMENTE, LISTA PARA CRITICAR", 
                tbDistrito.getTbProvincia().getDescripcionProvincia(),
                tbDistrito.getDescripcionDistrito(),
                tbFileExcelPadronLecturas.getIdCiclo(),
                tbFileExcelPadronLecturas.getIdSector()
            );
            
            subirFicheroAvanceLecturas.setMensajeArchivoProcesado(msg);
            
            for (se_TableBeanBinding_UsuariosPorSistema usu : lista) {
                int idProvinciaUsuario = usu.getProvincia();
                int idDistritoUsuario = usu.getDistrito();
                if (idProvinciaUsuario == 0 || (idProvinciaUsuario == idProvinciaPadronLecturas && (idDistritoUsuario == 0 || idDistritoUsuario == idDistritoPadronLecturas))) {
                    administrarAlertasDAO.guardarNotificacion(
                      servicioUsuario.getDniUsuario(), 
                      usu.getId_usuario(), 
                      subirFicheroAvanceLecturas.getMensajeArchivoProcesado()
                    );
                }
            }
        } catch (Exception re) {
            subirFicheroAvanceLecturas.setArchivoProcesado(false);
            subirFicheroAvanceLecturas.setMensajeArchivoProcesado(re.getMessage());
            throw re;
        }
    }

    private class EvaluacionAvanceLecturas {

        private ArrayList<me_TableBeanBindingFileExcelAvanceLecturas> lecturasCorrectas = null;
        private ArrayList<ParseExcelException> lecturasConMalFormato = null;
        private HashMap<String, String> mapNombreColumnas = null;

        public EvaluacionAvanceLecturas() {
        }

        public ArrayList<ParseExcelException> getLecturasConMalFormato() {
            return lecturasConMalFormato;
        }

        public void setLecturasConMalFormato(ArrayList<ParseExcelException> lecturasConMalFormato) {
            this.lecturasConMalFormato = lecturasConMalFormato;
        }

        public ArrayList<me_TableBeanBindingFileExcelAvanceLecturas> getLecturasCorrectas() {
            return lecturasCorrectas;
        }

        public void setLecturasCorrectas(ArrayList<me_TableBeanBindingFileExcelAvanceLecturas> lecturasCorrectas) {
            this.lecturasCorrectas = lecturasCorrectas;
        }

        public HashMap<String, String> getMapNombreColumnas() {
            return mapNombreColumnas;
        }

        public void setMapNombreColumnas(HashMap<String, String> mapNombreColumnas) {
            this.mapNombreColumnas = mapNombreColumnas;
        }
    }

    private class EvaluacionAvanceMuestreos {

        private ArrayList<me_TableBeanBindingFileExcelAvanceMuestreos> muestreosCorrectos = null;
        private ArrayList<ParseExcelException> muestreosConMalFormato = null;
        private HashMap<Character, String> mapNombreColumnas = null;

        public EvaluacionAvanceMuestreos() {
        }

        public ArrayList<ParseExcelException> getMuestreosConMalFormato() {
            return muestreosConMalFormato;
        }

        public void setMuestreosConMalFormato(ArrayList<ParseExcelException> muestreosConMalFormato) {
            this.muestreosConMalFormato = muestreosConMalFormato;
        }

        public ArrayList<me_TableBeanBindingFileExcelAvanceMuestreos> getMuestreosCorrectos() {
            return muestreosCorrectos;
        }

        public void setMuestreosCorrectos(ArrayList<me_TableBeanBindingFileExcelAvanceMuestreos> muestreosCorrectos) {
            this.muestreosCorrectos = muestreosCorrectos;
        }

        public HashMap<Character, String> getMapNombreColumnas() {
            return mapNombreColumnas;
        }

        public void setMapNombreColumnas(HashMap<Character, String> mapNombreColumnas) {
            this.mapNombreColumnas = mapNombreColumnas;
        }
    }

    private class EvaluacionResultadoAcciones {

        private ArrayList<CAS_TableBeanBindingFileExcelResultadoAcciones> accionesCorrectas = null;
        private ArrayList<ParseExcelException> accionesConMalFormato = null;
        private HashMap<Character, String> mapNombreColumnas = null;

        public EvaluacionResultadoAcciones() {
        }

        public ArrayList<ParseExcelException> getAccionesConMalFormato() {
            return accionesConMalFormato;
        }

        public void setAccionesConMalFormato(ArrayList<ParseExcelException> accionesConMalFormato) {
            this.accionesConMalFormato = accionesConMalFormato;
        }

        public ArrayList<CAS_TableBeanBindingFileExcelResultadoAcciones> getAccionesCorrectas() {
            return accionesCorrectas;
        }

        public void setAccionesCorrectas(ArrayList<CAS_TableBeanBindingFileExcelResultadoAcciones> accionesCorrectas) {
            this.accionesCorrectas = accionesCorrectas;
        }

        public HashMap<Character, String> getMapNombreColumnas() {
            return mapNombreColumnas;
        }

        public void setMapNombreColumnas(HashMap<Character, String> mapNombreColumnas) {
            this.mapNombreColumnas = mapNombreColumnas;
        }
    }

    private class EvaluacionSuministrosProgramaCortes {

        private ArrayList<Long> suministrosCorrectos = null;
        private ArrayList<ParseExcelException> suministrosConMalFormato = null;
        private HashMap<String, String> mapNombreColumnas = null;

        public EvaluacionSuministrosProgramaCortes() {
        }

        public ArrayList<ParseExcelException> getSuministrosConMalFormato() {
            return suministrosConMalFormato;
        }

        public void setSuministrosConMalFormato(ArrayList<ParseExcelException> suministrosConMalFormato) {
            this.suministrosConMalFormato = suministrosConMalFormato;
        }

        public ArrayList<Long> getSuministrosCorrectos() {
            return suministrosCorrectos;
        }

        public void setSuministrosCorrectos(ArrayList<Long> suministrosCorrectos) {
            this.suministrosCorrectos = suministrosCorrectos;
        }

        public HashMap<String, String> getMapNombreColumnas() {
            return mapNombreColumnas;
        }

        public void setMapNombreColumnas(HashMap<String, String> mapNombreColumnas) {
            this.mapNombreColumnas = mapNombreColumnas;
        }
    }
    
    private class EvaluacionSuministrosCargaTrabajoOperador {

        private ArrayList<Long> suministrosCorrectos = null;
        private ArrayList<ParseExcelException> suministrosConMalFormato = null;
        private HashMap<String, String> mapNombreColumnas = null;

        public EvaluacionSuministrosCargaTrabajoOperador() {
        }

        public ArrayList<ParseExcelException> getSuministrosConMalFormato() {
            return suministrosConMalFormato;
        }

        public void setSuministrosConMalFormato(ArrayList<ParseExcelException> suministrosConMalFormato) {
            this.suministrosConMalFormato = suministrosConMalFormato;
        }

        public ArrayList<Long> getSuministrosCorrectos() {
            return suministrosCorrectos;
        }

        public void setSuministrosCorrectos(ArrayList<Long> suministrosCorrectos) {
            this.suministrosCorrectos = suministrosCorrectos;
        }

        public HashMap<String, String> getMapNombreColumnas() {
            return mapNombreColumnas;
        }

        public void setMapNombreColumnas(HashMap<String, String> mapNombreColumnas) {
            this.mapNombreColumnas = mapNombreColumnas;
        }
    }
    
    private Workbook obtenerLibroAvanceLecturas(SubirFicheroAvanceLecturas subirFicheroAvanceLecturas) throws FileNotFoundException, Exception {
        Workbook libro = null;
        FileItem fileItem = subirFicheroAvanceLecturas.getFileItem();
        String nombreArchivo = directorioDestino + subirFicheroAvanceLecturas.getNombreNeoFile();
        File f = new File(nombreArchivo);
        fileItem.write(f);
        InputStream in = new FileInputStream(nombreArchivo);
        libro = Workbook.getWorkbook(in);
        subirFicheroAvanceLecturas.setSubidaExitosa(true);
        subirFicheroAvanceLecturas.setMensaje("SE CARG&Oacute; ARCHIVO");
        return libro;
    }

    private CabeceraFicheroAvanceLecturas obtenerCabeceraFicheroAvanceLecturas(Sheet hoja) throws RuntimeException {
        Integer idProvinciaPadronLecturas = null;
        Integer idDistritoPadronLecturas = null;
        Integer idSectorPadronLecturas = null;
        Integer idRutaPadronLecturas = null;
        Integer idCicloPadronLecturas = null;
        Integer idAnioPeriodo = null;
        Integer idMesPeriodo = null;
        Long idArchivo = null;
        CabeceraFicheroAvanceLecturas cfal = null;
        String contenido = null;
        Cell celda = null;
        Cell celdaProvincia = null;
        Cell celdaDistrito = null;
        Cell celdaSector = null;
        Cell celdaCiclo = null;
        Cell celdaPeriodo = null;
        
        try {
            celda = hoja.getCell(5, 2);
            celdaProvincia = hoja.getCell(1, 1);
            celdaDistrito = hoja.getCell(1, 2);
            celdaSector = hoja.getCell(1, 3);
            celdaCiclo = hoja.getCell(1, 4);
            celdaPeriodo = hoja.getCell(3, 1);
        } catch (ArrayIndexOutOfBoundsException aioobe) {
            int columns = hoja.getColumns();
            int rows = hoja.getRows();
            if (columns == 0 || rows == 0) {
                throw new RuntimeException("ARCHIVO VACIO, NO ES UN ARCHIVO DE PADRON DE LECTURAS");
            }
            throw new RuntimeException("NO SE PUEDEN LEER DATOS DEL ARCHIVO, NO ES UN ARCHIVO DE PADRON DE LECTURAS");
        }
        
        if (celda == null) {
            throw new RuntimeException("NO ES UN ARCHIVO DE PADRON DE LECTURAS");
        }
        contenido = celda.getContents().trim();
        try {
            idArchivo = Long.parseLong(contenido);
        } catch (NumberFormatException nfe) {
            throw new RuntimeException("NO ES UN ARCHIVO DE PADRON DE LECTURAS");
        }
        if (celdaProvincia == null) {
            throw new RuntimeException("NO SE PUEDE LEER LA PROVINCIA DEL PADRON DE LECTURAS");
        }
        contenido = celdaProvincia.getContents().trim();
        try {
            idProvinciaPadronLecturas = Integer.parseInt(contenido);
        } catch (NumberFormatException nfe) {
            throw new RuntimeException("NO SE PUEDE LEER LA PROVINCIA DEL PADRON DE LECTURAS");
        }
        if (celdaDistrito == null) {
            throw new RuntimeException("NO SE PUEDE LEER EL DISTRITO DEL PADRON DE LECTURAS");
        }
        contenido = celdaDistrito.getContents().trim();
        try {
            idDistritoPadronLecturas = Integer.parseInt(contenido);
        } catch (NumberFormatException nfe) {
            throw new RuntimeException("NO SE PUEDE LEER EL DISTRITO DEL PADRON DE LECTURAS");
        }
        if (celdaSector == null) {
            throw new RuntimeException("NO SE PUEDE LEER EL SECTOR DEL PADRON DE LECTURAS");
        }
        contenido = celdaSector.getContents().trim();
        try {
            idSectorPadronLecturas = Integer.parseInt(contenido);
        } catch (NumberFormatException nfe) {
            throw new RuntimeException("NO SE PUEDE LEER EL SECTOR DEL PADRON DE LECTURAS");
        }
        if (celdaCiclo == null) {
            throw new RuntimeException("NO SE PUEDE LEER EL CICLO DEL PADRON DE LECTURAS");
        }
        contenido = celdaCiclo.getContents().trim();
        try {
            idCicloPadronLecturas = Integer.parseInt(contenido);
        } catch (NumberFormatException nfe) {
            throw new RuntimeException("NO SE PUEDE LEER EL CICLO DEL PADRON DE LECTURAS");
        }
        if (celdaPeriodo == null) {
            throw new RuntimeException("NO SE PUEDE LEER EL PERIODO DEL PADRON DE LECTURAS");
        }
        contenido = celdaPeriodo.getContents().trim();
        
        try {
            String periodo = contenido.split(":")[1].trim();
            idMesPeriodo = Integer.parseInt(periodo.split("-")[0]);
            idAnioPeriodo = Integer.parseInt(periodo.split("-")[1]);
            verlog.info("idMesPeriodo/idAnioPeriodo::" + idMesPeriodo + "/" + idAnioPeriodo);
        } catch (RuntimeException ea) {
            throw new RuntimeException("NO SE PUEDE LEER EL PERIODO DEL PADRON DE LECTURAS: " + ea.getMessage());
        }

        cfal = new CabeceraFicheroAvanceLecturas();
        cfal.setIdArchivo(idArchivo);
        cfal.setIdDistritoPadronLecturas(idDistritoPadronLecturas);
        cfal.setIdProvinciaPadronLecturas(idProvinciaPadronLecturas);
        cfal.setIdSectorPadronLecturas(idSectorPadronLecturas);
        cfal.setIdCicloPadronLecturas(idCicloPadronLecturas);
        cfal.setAnioPeriodo(idAnioPeriodo);
        cfal.setMesPeriodo(idMesPeriodo);
        return cfal;
    }

    private class CabeceraFicheroAvanceLecturas {

        private Long idArchivo = null;
        private int idProvinciaPadronLecturas = 0;
        private int idDistritoPadronLecturas = 0;
        private int idSectorPadronLecturas = 0;
        private int idRutaPadronLecturas = 0;
        private int idCicloPadronLecturas = 0;
        private int anioPeriodo = 0;
        private int mesPeriodo = 0;

        public CabeceraFicheroAvanceLecturas() {
        }

        public Long getIdArchivo() {
            return idArchivo;
        }

        public void setIdArchivo(Long idArchivo) {
            this.idArchivo = idArchivo;
        }

        public int getIdDistritoPadronLecturas() {
            return idDistritoPadronLecturas;
        }

        public void setIdDistritoPadronLecturas(int idDistritoPadronLecturas) {
            this.idDistritoPadronLecturas = idDistritoPadronLecturas;
        }

        public int getIdProvinciaPadronLecturas() {
            return idProvinciaPadronLecturas;
        }

        public void setIdProvinciaPadronLecturas(int idProvinciaPadronLecturas) {
            this.idProvinciaPadronLecturas = idProvinciaPadronLecturas;
        }

        public int getIdCicloPadronLecturas() {
            return idCicloPadronLecturas;
        }

        public void setIdCicloPadronLecturas(int idCicloPadronLecturas) {
            this.idCicloPadronLecturas = idCicloPadronLecturas;
        }

        public int getIdRutaPadronLecturas() {
            return idRutaPadronLecturas;
        }

        public void setIdRutaPadronLecturas(int idRutaPadronLecturas) {
            this.idRutaPadronLecturas = idRutaPadronLecturas;
        }

        public int getIdSectorPadronLecturas() {
            return idSectorPadronLecturas;
        }

        public void setIdSectorPadronLecturas(int idSectorPadronLecturas) {
            this.idSectorPadronLecturas = idSectorPadronLecturas;
        }

        public int getAnioPeriodo() {
            return anioPeriodo;
        }

        public void setAnioPeriodo(int anioPeriodo) {
            this.anioPeriodo = anioPeriodo;
        }

        public int getMesPeriodo() {
            return mesPeriodo;
        }

        public void setMesPeriodo(int mesPeriodo) {
            this.mesPeriodo = mesPeriodo;
        }
    }

    private void evaluarTbFileExcelPadronLecturas(TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws RuntimeException {
        if (tbFileExcelPadronLecturas == null) {
            throw new RuntimeException("ARCHIVO DE PADRON DE LECTURAS NO ENCONTRADO");
        }
        if (tbFileExcelPadronLecturas.getFlagProcesado()) {
            String msg = String.format("PADRON DE LECTURAS YA HA SIDO PROCESADO, ID: %s", tbFileExcelPadronLecturas.getIdArchivo());
            throw new RuntimeException(msg);
        }
    }

    private EvaluacionAvanceLecturas obtenerEvaluacionAvanceLecturas(Sheet hoja) {
        ArrayList<me_TableBeanBindingFileExcelAvanceLecturas> lecturasCorrectas = new ArrayList<me_TableBeanBindingFileExcelAvanceLecturas>(1);
        ArrayList<ParseExcelException> lecturasConMalFormato = new ArrayList<ParseExcelException>(1);
        HashMap<String, String> mapNombreColumnas = new HashMap<String, String>();
        int inicioNombreColumnas = 6;
        int inicioFilaLectura = 7;
        int inicioColumnaLectura = 0;
        
        for (int i = inicioFilaLectura; i < hoja.getRows(); i++) {
            me_TableBeanBindingFileExcelAvanceLecturas temp = new me_TableBeanBindingFileExcelAvanceLecturas();
            Cell celdaVerificacion = hoja.getCell(0, i);
            
            if (!celdaVerificacion.getContents().trim().equalsIgnoreCase("Id. Lect")) {
                try {
                    for (int j = inicioColumnaLectura; j < hoja.getColumns(); j++) {
                        Cell celda = hoja.getCell(j, i);
                        asignarDatoAvanceLecturas(temp, celda);
                    }
                    lecturasCorrectas.add(temp);
                } catch (ParseExcelException pe) {
                    lecturasConMalFormato.add(pe);
                    verlog.debug(pe.getMessage());
                }
            }
        }
        
        for (int i = 0; i < hoja.getColumns(); i++) {
            Cell celdaNombreCol = hoja.getCell(i, inicioNombreColumnas);
            String contents = celdaNombreCol.getContents();
            
            if (contents == null || contents.isEmpty()) {
                continue;
            }
            
            int columna = celdaNombreCol.getColumn();
            String caracter = String.valueOf((char) (64 + columna + 1));
            mapNombreColumnas.put(caracter, contents);
        }
        
        EvaluacionAvanceLecturas evaluacionLevantarLecturas = new EvaluacionAvanceLecturas();
        evaluacionLevantarLecturas.setLecturasConMalFormato(lecturasConMalFormato);
        evaluacionLevantarLecturas.setLecturasCorrectas(lecturasCorrectas);
        evaluacionLevantarLecturas.setMapNombreColumnas(mapNombreColumnas);
        return evaluacionLevantarLecturas;
    }

    private void evaluarInconsistenciasRegistrosAvanceLecturas(EvaluacionAvanceLecturas evaluacionAvanceLecturas, SubirFicheroAvanceLecturas subirFicheroAvanceLecturas, long idArchivo) throws RuntimeException {
        ArrayList<ParseExcelException> lecturasConMalFormato = evaluacionAvanceLecturas.getLecturasConMalFormato();
        ArrayList<me_TableBeanBindingFileExcelAvanceLecturas> lecturasCorrectas = evaluacionAvanceLecturas.getLecturasCorrectas();
        HashMap<String, String> mapNombreColumnas = evaluacionAvanceLecturas.getMapNombreColumnas();

        if (lecturasConMalFormato.isEmpty() && lecturasCorrectas.isEmpty()) {
            throw new RuntimeException("NO EXISTEN REGISTROS A GUARDAR");
        }
        
        LevantaLecturaRechazo lecturaRechazo = myDelegateMedicion.obtenerAvanceLecturaRechazados(lecturasCorrectas);
        lecturaRechazo.setParseExcelExceptions(lecturasConMalFormato);
        ArrayList<LecturaSuministroError> lecturasInconsistentes = lecturaRechazo.getLecturas();
        lecturaRechazo.setParseExcelExceptions(lecturasConMalFormato);
        lecturaRechazo.setMapNombreColumnas(mapNombreColumnas);

        if (!lecturasConMalFormato.isEmpty() || !lecturasInconsistentes.isEmpty()) {
            subirFicheroAvanceLecturas.setLevantaLecturaRechazo(lecturaRechazo);
            String mensaje = "NO SE HA PROCESADO EL PADRON Nro " + idArchivo + " DEBIDO A ";
            String inconsistencias = lecturasInconsistentes.size() + " REGISTRO(S) INCONSISTENTE(S)";
            String malFormato = lecturasConMalFormato.size() + " REGISTRO(S) CON MAL FORMATO";
            if (!lecturasInconsistentes.isEmpty()) {
                mensaje += inconsistencias;
                if (!lecturasConMalFormato.isEmpty()) {
                    mensaje += " Y " + malFormato;
                }
            } else {
                mensaje += malFormato;
            }
            throw new RuntimeException(mensaje);
        }
    }

    public String guardaryReadFicheroAvanceLecturas(SubirFicheroAvanceLecturas subirFicheroAvanceLecturas) {
        Workbook libro = null;
        
        if (existeArchivoAvanceLecturas(subirFicheroAvanceLecturas)) {
        	
            try {
                libro = obtenerLibroAvanceLecturas(subirFicheroAvanceLecturas);
                Sheet hoja = libro.getSheet(0);
                CabeceraFicheroAvanceLecturas cfal = obtenerCabeceraFicheroAvanceLecturas(hoja);
                Long idArchivo = cfal.getIdArchivo();
                Integer idProvinciaPadronLecturas = cfal.getIdProvinciaPadronLecturas();
                Integer idDistritoPadronLecturas = cfal.getIdDistritoPadronLecturas();
                int idCicloPadronLecturas = cfal.getIdCicloPadronLecturas();
                int idAnioPeriodoPadronLecturas = cfal.getAnioPeriodo();
                int idMesPeriodoPadronLecturas = cfal.getMesPeriodo();
                verlog.info("verifica si las rutas de lecturas esta cerrada");
                verificaRutasLecturasCerradas(idProvinciaPadronLecturas, idDistritoPadronLecturas);
                
                try {
                    TbCronogramaFacturacion cronogramaFacturacion = myDelegateFacturacion.obtenerCronograma(new TbCronogramaFacturacionPK(idAnioPeriodoPadronLecturas, idMesPeriodoPadronLecturas, idProvinciaPadronLecturas, idDistritoPadronLecturas, idCicloPadronLecturas));
                    if (cronogramaFacturacion != null) {
                        Fecha ahora = new Fecha();
                        int diaInicioTomaLecturas = new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getDiaAnio();
                        int diaFinTomaLecturas = new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getDiaAnio();
                        int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                        if (dia_actual >= diaInicioTomaLecturas && dia_actual <= diaFinTomaLecturas) {
                            verlog.info("buscar");
                            TbFileExcelPadronLecturas tbFileExcelPadronLecturas = this.myDelegateMedicion.buscarTbFileExcelPadronLecturas(idArchivo);
                            verlog.info("evaluar archivo excel");
                            evaluarTbFileExcelPadronLecturas(tbFileExcelPadronLecturas);
                            verlog.info("evaluar registros del excel");
                            EvaluacionAvanceLecturas evaluacionAvanceLecturas = obtenerEvaluacionAvanceLecturas(hoja);
                            verlog.info("evaluar inconsistencias");
                            evaluarInconsistenciasRegistrosAvanceLecturas(evaluacionAvanceLecturas, subirFicheroAvanceLecturas, tbFileExcelPadronLecturas.getIdArchivo());
                            verlog.info("cargar avance ce lecturas");
                            cargarAvanceLectura(evaluacionAvanceLecturas, subirFicheroAvanceLecturas, tbFileExcelPadronLecturas, idProvinciaPadronLecturas, idDistritoPadronLecturas);
                            verlog.info("fin");
                        } else {
                            if (dia_actual < diaInicioTomaLecturas) {
                            throw new RuntimeException("NO PUEDE CARGAR AVANCE DE PADR&Oacute;N DE LECTURAS PARA ESTE PERIODO-DISTRITO-CICLO. DEBE CARGARSE DESDE FECHA DE INICIO DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getFecha());
                            } else if (dia_actual > diaFinTomaLecturas) {
                            throw new RuntimeException("NO PUEDE CARGAR AVANCE DE PADR&Oacute;N DE LECTURAS PARA ESTE PERIODO-DISTRITO-CICLO. DEBE CARGARSE ANTES DE FECHA DE FIN DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getFecha());
                            }
                        }
                    } else {
                        throw new RuntimeException("EL CRONOGRAMA PARA ESTE CICLO NO HA SIDO ESTABLECIDO");
                    }

                } catch (RuntimeException ex) {
                    subirFicheroAvanceLecturas.setArchivoProcesado(false);
                    subirFicheroAvanceLecturas.setMensajeArchivoProcesado(ex.getMessage());
                    ex.printStackTrace();
                }
            } catch (Exception ex) {
                subirFicheroAvanceLecturas.setMensaje("ERROR: " + ex.getMessage());
                subirFicheroAvanceLecturas.setArchivoProcesado(false);
                subirFicheroAvanceLecturas.setSubidaExitosa(false);
                verlog.debug("ERROR: " + ex.getMessage());
                ex.printStackTrace();
            } finally {
                if (libro != null) {
                    libro.close();
                }
            }
        } else {
            eliminarArchivoAvanceLecturas(subirFicheroAvanceLecturas);
        }
        return "";
    }

    private void verificaRutasLecturasCerradas(Integer idProvincia, Integer idDistrito) throws Exception {
        List<TbRutaLectura> rutasLectura = this.myDelegateMedicion.buscaRutaLectura(idProvincia, idDistrito);
        
        for (TbRutaLectura tbRutaLectura : rutasLectura) {
            if (tbRutaLectura.getFlagRutaCerrada()) {
                String msg = String.format(
            		"LA SIGUIENTE RUTA SE ENCUENTRA CERRADA. <ul><li style='text-align: left;'>ID: '%s'</li><li style='text-align: left;'>DESCRIPCION: '%s'</li></ul>", 
            		tbRutaLectura.getNumCorrRutaLectura(),
            		tbRutaLectura.getDescripcion()
        		);
            	throw new Exception(msg);
            }
        }
    }

    public String guardaryReadFicheroCuotasConvenios(SubirFicheroAvanceLecturas subirFicheroAvanceLecturas) {
        Workbook libro = null;
        if (existeArchivoAvanceLecturas(subirFicheroAvanceLecturas)) {
            try {
                libro = obtenerLibroAvanceLecturas(subirFicheroAvanceLecturas);
                Sheet hoja = libro.getSheet(0);
                CabeceraFicheroAvanceLecturas cfal = obtenerCabeceraFicheroAvanceLecturas(hoja);
                Long idArchivo = cfal.getIdArchivo();
                Integer idProvinciaPadronLecturas = cfal.getIdProvinciaPadronLecturas();
                Integer idDistritoPadronLecturas = cfal.getIdDistritoPadronLecturas();

                try {
                    verlog.debug("buscar");
                    TbFileExcelPadronLecturas tbFileExcelPadronLecturas = this.myDelegateMedicion.buscarTbFileExcelPadronLecturas(idArchivo);
                    verlog.debug("evaluar archivo excel");
                    evaluarTbFileExcelPadronLecturas(tbFileExcelPadronLecturas);
                    verlog.debug("evaluar registros del excel");
                    EvaluacionAvanceLecturas evaluacionAvanceLecturas = obtenerEvaluacionAvanceLecturas(hoja);
                    verlog.debug("evaluar inconsistencias");
                    evaluarInconsistenciasRegistrosAvanceLecturas(evaluacionAvanceLecturas, subirFicheroAvanceLecturas, tbFileExcelPadronLecturas.getIdArchivo());
                    verlog.debug("cargar avance ce lecturas");
                    cargarAvanceLectura(evaluacionAvanceLecturas, subirFicheroAvanceLecturas, tbFileExcelPadronLecturas, idProvinciaPadronLecturas, idDistritoPadronLecturas);
                    verlog.debug("fin");
                } catch (RuntimeException ex) {
                    subirFicheroAvanceLecturas.setArchivoProcesado(false);
                    subirFicheroAvanceLecturas.setMensajeArchivoProcesado(ex.getMessage());
                }
            } catch (Exception ex) {
                subirFicheroAvanceLecturas.setMensaje("ERROR: " + ex.getMessage());
                subirFicheroAvanceLecturas.setSubidaExitosa(false);
                verlog.debug("ERROR: " + ex.getMessage());
            } finally {
                if (libro != null) {
                    libro.close();
                }
            }
        } else {
            eliminarArchivoAvanceLecturas(subirFicheroAvanceLecturas);
        }
        return "";
    }

    private void leerCriticasyAsignarListasVerificacion(String nombreNeoFile, List<TableBeanBindingFileExcelCriticas> listaCriticas, HashSet<TableBeanBindingFileExcelCriticas> listaRepetidos, List<ParseExcelException> listaParse, HashMap<String, String> mapaMensajesParse) throws FileNotFoundException, IOException, BiffException {
        InputStream in = new FileInputStream(directorioDestino + nombreNeoFile);
        Workbook libro = Workbook.getWorkbook(in);
        Sheet hoja = libro.getSheet(0);
        HashSet<TableBeanBindingFileExcelCriticas> hs = new HashSet<TableBeanBindingFileExcelCriticas>();
        int inicioNombreColumnas = 0;
        
        for (int i = 1; i < hoja.getRows(); i++) {
            TableBeanBindingFileExcelCriticas temp = new TableBeanBindingFileExcelCriticas();
            Cell celdaVerificacion = hoja.getCell(0, i);
            if (!celdaVerificacion.getContents().trim().equalsIgnoreCase("Id. Lect")) {
                for (int j = 0; j < hoja.getColumns(); j++) {
                    Cell celda = hoja.getCell(j, i);
                    try {
                        asignarDatoCriticas(temp, celda);
                    } catch (ParseExcelException pee) {
                        listaParse.add(pee);
                    }
                }
                listaCriticas.add(temp);
                boolean add = hs.add(temp);
                if (!add) {
                    listaRepetidos.add(temp);
                }
            }
        }
        for (int i = 0; i < hoja.getColumns(); i++) {
            Cell celdaNombreCol = hoja.getCell(i, inicioNombreColumnas);
            String contents = celdaNombreCol.getContents();
            if (contents == null || contents.isEmpty()) {
                continue;
            }
            int columna = celdaNombreCol.getColumn();
            String caracter = String.valueOf((char) (64 + columna + 1));
            mapaMensajesParse.put(caracter, contents);
        }
    }

    private void leerGuardaryAsignarListasVerificacionCuotasConveniosEncargados(Long idProyecto, String nombreNeoFile, List<TableBeanBindingFileExcelCuotasConvenioEncargo> listaCuotasConvenioEncargado, HashSet<TableBeanBindingFileExcelCuotasConvenioEncargo> listaRepetidos, List<ParseExcelException> listaParse) throws FileNotFoundException, IOException, BiffException {
        InputStream in = new FileInputStream(directorioDestino + nombreNeoFile);
        verlog.debug(directorioDestino + nombreNeoFile + "<<<>>>" + in.toString());
        Workbook libro = Workbook.getWorkbook(in);
        Sheet hoja = libro.getSheet(0);
        HashSet<TableBeanBindingFileExcelCuotasConvenioEncargo> hs = new HashSet<TableBeanBindingFileExcelCuotasConvenioEncargo>();

        for (int i = 1; i < hoja.getRows(); i++) {
            TableBeanBindingFileExcelCuotasConvenioEncargo temp = new TableBeanBindingFileExcelCuotasConvenioEncargo();
            Cell celdaVerificacion = hoja.getCell(0, i);
            if (!celdaVerificacion.getContents().trim().equalsIgnoreCase("Id")) {
                for (int j = 0; j < hoja.getColumns(); j++) {
                    Cell celda = hoja.getCell(j, i);
                    try {
                        asignarDatoCuotasConvenioEncargado(temp, celda);
                        temp.setIdProyecto(idProyecto);
                    } catch (ParseExcelException pee) {
                        listaParse.add(pee);
                    }
                }
                listaCuotasConvenioEncargado.add(temp);
                boolean add = hs.add(temp);
                if (!add) {
                    listaRepetidos.add(temp);
                }
            }
        }
    }

    private void eliminarArchivoCriticas(SubirFicheroCriticas subirFicheroCriticas) {
        File file = new File(directorioDestino + subirFicheroCriticas.getNombreNeoFile());
        file.delete();
        subirFicheroCriticas.setMensaje("ARCHIVO NULO (code D01)");
        subirFicheroCriticas.setSubidaExitosa(false);
    }

    private void eliminarArchivoCuotasConvenioEncargado(SubirFicheroCuotasConvenioEncargado subirFicheroCuotasConvenioEncargado) {
        File file = new File(directorioDestino + subirFicheroCuotasConvenioEncargado.getNombreNeoFile());
        file.delete();
        subirFicheroCuotasConvenioEncargado.setMensaje("ARCHIVO NULO (code D02)");
        subirFicheroCuotasConvenioEncargado.setSubidaExitosa(false);
    }

    private void notificarInconsistenciasEnArchivoCritica(SubirFicheroCriticas subirFicheroCriticas, HashSet<TableBeanBindingFileExcelCriticas> listaRepetidos, List<ParseExcelException> listaParse, HashMap<String, String> mapaMensajesParse) {
        subirFicheroCriticas.vaciarListas();
        subirFicheroCriticas.setSubidaExitosa(false);
        subirFicheroCriticas.setMensaje("EL PROCESO DE VERIFICACI&Oacute;N ARROJ&Oacute; LO SIGUIENTE");
        subirFicheroCriticas.setListaParse(listaParse);
        subirFicheroCriticas.setMapaMensajesParse(mapaMensajesParse);
        List<TableBeanBindingFileExcelCriticas> arrayList = new ArrayList<TableBeanBindingFileExcelCriticas>(listaRepetidos);
        
        Collections.sort(arrayList, new Comparator<TableBeanBindingFileExcelCriticas>() {
            @Override
            public int compare(TableBeanBindingFileExcelCriticas o1, TableBeanBindingFileExcelCriticas o2) {
                return (int) (o1.getNumInscripcion() - o2.getNumInscripcion());
            }
        });
        subirFicheroCriticas.setListaRepetidos(arrayList);
    }

    private void notificarInconsistenciasEnArchivoCoutasConvenioEncargo(SubirFicheroCuotasConvenioEncargado subirFicheroCuotasConvenioEncargado, HashSet<TableBeanBindingFileExcelCuotasConvenioEncargo> listaRepetidos, List<ParseExcelException> listaParse) {
        subirFicheroCuotasConvenioEncargado.vaciarListas();
        subirFicheroCuotasConvenioEncargado.setSubidaExitosa(false);
        subirFicheroCuotasConvenioEncargado.setMensaje("EL PROCESO DE VERIFICACI&Oacute;N ARROJ&Oacute; LO SIGUIENTE");
        subirFicheroCuotasConvenioEncargado.setListaParse(listaParse);
        List<TableBeanBindingFileExcelCuotasConvenioEncargo> arrayList = new ArrayList<TableBeanBindingFileExcelCuotasConvenioEncargo>(listaRepetidos);
        
        Collections.sort(arrayList, new Comparator<TableBeanBindingFileExcelCuotasConvenioEncargo>() {
            @Override
            public int compare(TableBeanBindingFileExcelCuotasConvenioEncargo o1, TableBeanBindingFileExcelCuotasConvenioEncargo o2) {
                return (int) (o1.getNumInscripcion() - o2.getNumInscripcion());
            }
        });
        subirFicheroCuotasConvenioEncargado.setListaRepetidos(arrayList);
    }

    private boolean verificarRutaAbiertaArchivoCritica(SubirFicheroCriticas subirFicheroCriticas, List<TableBeanBindingFileExcelCriticas> listaCriticas) throws Exception {
        Long num_inscripcion_aux;
        num_inscripcion_aux = listaCriticas.get(0).getNumInscripcion();
        TbSecuenciaLectura secuenciaLectura = myDelegateMedicion.buscar_TbSecuenciaLectura(num_inscripcion_aux);
        if (secuenciaLectura == null) {
            throw new ExceptionAdministrarPadronLecturas("NO EXISTE SECUENCIA DE LECTURA PARA EL SUMINISTRO " + num_inscripcion_aux);
        }
        TbRutaAvanceMedicion avanceMedicion = myDelegateMedicion.buscarRutaAvanceMedicionByNumInscripcion(num_inscripcion_aux);
        if (avanceMedicion == null) {
            subirFicheroCriticas.vaciarListas();
            subirFicheroCriticas.setSubidaExitosa(Boolean.FALSE);
            subirFicheroCriticas.setProcesoExitoso(Boolean.FALSE);
            subirFicheroCriticas.setMensaje("LA RUTA DE MEDICIÓN SE ENCUENTRA CERRADA, LAS LECTURAS NO PUEDEN SER CARGADAS");
            return false;
        }
        return true;
    }

    private void notificarExitoEnProcesoArchivoCritica(SubirFicheroCriticas subirFicheroCriticas, List<TableBeanBindingFileExcelCriticas> listaCriticas, TO_CriticasLecturasMasivo criticasLecturasMasivo) throws Exception {
        subirFicheroCriticas.setMensaje("SE PROCES&Oacute; ARCHIVO, REGISTROS OBVIADOS: " + criticasLecturasMasivo.getLecturasObviadas().size() + " REGISTROS PROCESADOS: " + (listaCriticas.size() - criticasLecturasMasivo.getLecturasObviadas().size()));
        subirFicheroCriticas.setSubidaExitosa(Boolean.TRUE);
        subirFicheroCriticas.setProcesoExitoso(Boolean.TRUE);
        subirFicheroCriticas.setListaCriticasLeidas(listaCriticas);
    }

    private void notificarExitoEnProcesoArchivoCuotaConvenioEncargo(SubirFicheroCuotasConvenioEncargado subirFicheroCuotasConvenioEncargado, List<TableBeanBindingFileExcelCuotasConvenioEncargo> listaCuotaConvenioEncargo, TO_CuotasConvenioEncargo cuotasConvenioEncargo) throws Exception {
        subirFicheroCuotasConvenioEncargado.setMensaje("SE PROCES&Oacute; ARCHIVO, REGISTROS PROCESADOS: " + (listaCuotaConvenioEncargo.size()));// - cuotasConvenioEncargo.getLecturasObviadas().size()));
        subirFicheroCuotasConvenioEncargado.setSubidaExitosa(Boolean.TRUE);
        subirFicheroCuotasConvenioEncargado.setProcesoExitoso(Boolean.TRUE);
        subirFicheroCuotasConvenioEncargado.setListaCuotasConvenioLeidas(listaCuotaConvenioEncargo);
    }

    private void notificarExitoSubidaArchivoCritica(SubirFicheroCriticas subirFicheroCriticas, TO_CriticasLecturasMasivo criticasLecturasMasivo) {
        subirFicheroCriticas.setMensaje("EL ARCHIVO CUENTA CON " + criticasLecturasMasivo.getLecturasRechazadas().size() + " REGISTRO(S) OBSERVADO(S) ");
        subirFicheroCriticas.setSubidaExitosa(true);
        subirFicheroCriticas.setProcesoExitoso(false);
        subirFicheroCriticas.setCriticasLecturasMasivo(criticasLecturasMasivo);
    }

    private void notificarExitoSubidaArchivoCuotaConvenioEncargo(SubirFicheroCuotasConvenioEncargado subirFicheroCuotasConvenioEncargado, TO_CuotasConvenioEncargo cuotasConvenioEncargo) {
        subirFicheroCuotasConvenioEncargado.setMensaje("EL ARCHIVO CUENTA CON " + cuotasConvenioEncargo.getLecturasRechazadas().size() + " REGISTRO(S) OBSERVADO(S) ");
        subirFicheroCuotasConvenioEncargado.setSubidaExitosa(true);
        subirFicheroCuotasConvenioEncargado.setProcesoExitoso(false);
        subirFicheroCuotasConvenioEncargado.setCuotasConvenioEncargo(cuotasConvenioEncargo);
    }

    private void verificarProcesarFicheroCriticas(SubirFicheroCriticas subirFicheroCriticas) {
        File f = null;
        
        try {
            f = new File(directorioDestino + subirFicheroCriticas.getNombreNeoFile());
            subirFicheroCriticas.getFileItem().write(f);
            String nombreNeoFile = subirFicheroCriticas.getNombreNeoFile();
            List<TableBeanBindingFileExcelCriticas> listaCriticas = new ArrayList<TableBeanBindingFileExcelCriticas>(1);
            HashSet<TableBeanBindingFileExcelCriticas> listaRepetidos = new HashSet<TableBeanBindingFileExcelCriticas>(1);
            List<ParseExcelException> listaParse = new ArrayList<ParseExcelException>(1);
            HashMap<String, String> mapaMensajesParse = new HashMap<String, String>(1);
            verlog.debug("antes de leer archivo de criticas");
            leerCriticasyAsignarListasVerificacion(nombreNeoFile, listaCriticas, listaRepetidos, listaParse, mapaMensajesParse);
            verlog.debug("lista criticas:" + listaCriticas.toString());
            verlog.debug("lista repetidos:" + listaRepetidos.toString());
            verlog.debug("lista parse:" + listaParse.toString());
            if (!listaRepetidos.isEmpty() || !listaParse.isEmpty()) {
                verlog.debug("existen inconsistencias en archivo");
                notificarInconsistenciasEnArchivoCritica(subirFicheroCriticas, listaRepetidos, listaParse, mapaMensajesParse);
            } else {
                boolean rutaAbierta = verificarRutaAbiertaArchivoCritica(subirFicheroCriticas, listaCriticas);
                if (rutaAbierta) {
                    verlog.debug("éxito al subir y evaluar archivo");
                    TO_CriticasLecturasMasivo criticasLecturasMasivo = administrarPadronLecturasBusinessLocal.procesarCriticasLecturasMasivo(listaCriticas);
                    if (criticasLecturasMasivo.getLecturasRechazadas().isEmpty()) {
                        notificarExitoEnProcesoArchivoCritica(subirFicheroCriticas, listaCriticas, criticasLecturasMasivo);
                    } else {
                        notificarExitoSubidaArchivoCritica(subirFicheroCriticas, criticasLecturasMasivo);
                    }
                } else {
                    verlog.info("*********************ruta cerrada");
                }
            }
        } catch (Exception ex) {
            verlog.warn("guardaryReadFicheroCriticas-------->" + ex.getMessage(), ex);
            subirFicheroCriticas.setMensaje("EXCEPCION:" + ex.getMessage());
            subirFicheroCriticas.setSubidaExitosa(Boolean.FALSE);
        } finally {
            if (f != null && f.exists()) {
                f.delete();
            }
        }
    }

    private void verificarProcesarFicheroCuotasConvenio(SubirFicheroCuotasConvenioEncargado subirFicheroCuotasConvenioEncargado) {
        File f = null;
        try {
            verlog.debug(subirFicheroCuotasConvenioEncargado.getNombreNeoFile());
            f = new File(directorioDestino + subirFicheroCuotasConvenioEncargado.getNombreNeoFile());
            subirFicheroCuotasConvenioEncargado.getFileItem().write(f);
            String nombreNeoFile = subirFicheroCuotasConvenioEncargado.getNombreNeoFile();

            List<TableBeanBindingFileExcelCuotasConvenioEncargo> lista_cuotasConvenio = new ArrayList<TableBeanBindingFileExcelCuotasConvenioEncargo>(1);
            HashSet<TableBeanBindingFileExcelCuotasConvenioEncargo> listaRepetidos = new HashSet<TableBeanBindingFileExcelCuotasConvenioEncargo>(1);
            List<ParseExcelException> listaParse = new ArrayList<ParseExcelException>(1);

            verlog.debug("DONDE SE GUARDARA >>>" + f.getAbsolutePath());
            Long idProyecto = Long.parseLong(subirFicheroCuotasConvenioEncargado.getId_proyecto_CCCE_Mac());
            leerGuardaryAsignarListasVerificacionCuotasConveniosEncargados(idProyecto, nombreNeoFile, lista_cuotasConvenio, listaRepetidos, listaParse);
            verlog.debug("lista coutas encargo:" + lista_cuotasConvenio.toString());
            verlog.debug("lista repetidas coutas encargo:" + listaRepetidos.toString());
            verlog.debug("lista parse:" + listaParse.toString());
            if (!listaRepetidos.isEmpty() || !listaParse.isEmpty()) {
                verlog.debug("existen inconsistencias en archivo");
                notificarInconsistenciasEnArchivoCoutasConvenioEncargo(subirFicheroCuotasConvenioEncargado, listaRepetidos, listaParse);
            } else {

                verlog.debug("éxito al subir y evaluar archivo");
                TO_CuotasConvenioEncargo cuotasConvenioEncargo = administrarPadronLecturasBusinessLocal.procesarCuotasConvenioEncargo(lista_cuotasConvenio);
                if (cuotasConvenioEncargo.getLecturasRechazadas().isEmpty()) {
                    notificarExitoEnProcesoArchivoCuotaConvenioEncargo(subirFicheroCuotasConvenioEncargado, lista_cuotasConvenio, cuotasConvenioEncargo);
                } else {
                    notificarExitoSubidaArchivoCuotaConvenioEncargo(subirFicheroCuotasConvenioEncargado, cuotasConvenioEncargo);
                }

            }
        } catch (Exception ex) {
            verlog.warn("verificarProcesarFicheroCuotasConvenio-------->" + ex.getMessage(), ex);
            subirFicheroCuotasConvenioEncargado.setMensaje("EXCEPCION:" + ex.getMessage());
            subirFicheroCuotasConvenioEncargado.setSubidaExitosa(false);
        } finally {
            if (f != null && f.exists()) {
                f.delete();
            }
        }
    }

    public synchronized void guardaryReadFicheroCriticas(SubirFicheroCriticas subirFicheroCriticas) {
        verlog.debug("guardaryReadFicheroCriticas");
        if (subirFicheroCriticas == null || subirFicheroCriticas.getNombreNeoFile() == null) {
            eliminarArchivoCriticas(subirFicheroCriticas);
            return;
        }
        verificarProcesarFicheroCriticas(subirFicheroCriticas);
    }

    public synchronized void guardaryReadFicheroCuotasConvenioEncargado(SubirFicheroCuotasConvenioEncargado subirFicheroCuotasConvenioEncargado) {
        verlog.debug("guardaryReadFicheroCuotas");
        if (subirFicheroCuotasConvenioEncargado == null || subirFicheroCuotasConvenioEncargado.getNombreNeoFile() == null) {
            eliminarArchivoCuotasConvenioEncargado(subirFicheroCuotasConvenioEncargado);
            return;
        }
        verificarProcesarFicheroCuotasConvenio(subirFicheroCuotasConvenioEncargado);
    }

    public String subirFicheroPadronLecturasMasivo(SubirFicheroPadronLecturasMasivo subirFichero) {
        String rpta = "";
        boolean confirmaaccion = true;
        
        if (subirFichero != null) {
            try {
                if (confirmaaccion) {
                    File f = new File(directorioDestino + subirFichero.getNombreSubida());
                    subirFichero.getFileItem().write(f);
                    subirFichero.setSubidaExitosa(true);
                } else {
                    subirFichero.setSubidaExitosa(false);
                }
            } catch (Exception ex) {
                verlog.warn(" ServicioSubirFicheros ----", ex.getStackTrace());
                rpta = "EXCEPCION****Padron" + ex.getMessage();

                subirFichero.setSubidaExitosa(false);
            }
        } else {
            rpta = "ERROR****";
            subirFichero.setSubidaExitosa(false);
        }
        subirFichero.setMensajeGuardado(rpta);
        return rpta;
    }

    public String subirFicheroMasivoSumNotificaciones(SubirFicheroSumCas subirFichero) {
        String rpta = "";
        if (subirFichero != null) {
            try {
                File f = new File(directorioDestino + subirFichero.getNombreSubida());
                subirFichero.getFileItem().write(f);
                subirFichero.setSubidaExitosa(true);
            } catch (Exception ex) {
                verlog.warn(" ServicioSubirFicheros ----", ex.getStackTrace());
                rpta = "EXCEPCION****";
                subirFichero.setSubidaExitosa(false);
            }
        } else {
            rpta = "ERROR****";
            subirFichero.setSubidaExitosa(false);
        }
        subirFichero.setMensajeGuardado(rpta);
        return rpta;
    }

    private void asignarDatoCriticas(TableBeanBindingFileExcelCriticas temp, Cell celda) throws ParseExcelException {
        switch (celda.getColumn()) {
            case 0:
                temp.setNumHisto(ParseExcel.getContenidoLong(celda));
                break;
            case 1:
                temp.setRuta(ParseExcel.getContenidoInt(celda));
                break;
            case 2:
                temp.setSector(ParseExcel.getContenidoInt(celda));
                break;
            case 3:
                temp.setNumInscripcion(ParseExcel.getContenidoLong(celda));
                break;
            case 4:
                temp.setCodCatastral(ParseExcel.getContenidoNoEmpty(celda));
                break;
            case 5:
                temp.setCodMedidor(ParseExcel.getContenidoNoEmpty(celda));
                break;
            case 6:
                temp.setNombre(ParseExcel.getContenidoNoEmpty(celda));
            case 7:
                temp.setDireccion(ParseExcel.getContenidoNoEmpty(celda));
                break;
            case 8:
                temp.setCodCritica(ParseExcel.getContenidoNoEmpty(celda));
                break;
            case 9:
                temp.setCodObservacion(ParseExcel.getContenido(celda));
                break;
            case 10:
                temp.setLecturaCritica(ParseExcel.getContenidoNoEmpty(celda));
                break;
            case 11:
                String lectura = ParseExcel.getContenido(celda);
                if (lectura != null) {
                    lectura =ParseExcel.getContenidoIntNoNegativeNoMayorDigitosLectura(celda).toString();
                }
                temp.setLecturaNeo(lectura);
                break;
            case 12:
                temp.setFechaLectura(ParseExcel.getContenidoFecha(celda).getFecha());
                break;
        }
    }

    private void asignarDatoCuotasConvenioEncargado(TableBeanBindingFileExcelCuotasConvenioEncargo temp, Cell celda) throws ParseExcelException {
        switch (celda.getColumn()) {
            case 0:
                temp.setNumInscripcion(ParseExcel.getContenidoLong(celda));
                break;
            case 1:
                temp.setNum_coutas(ParseExcel.getContenidoNoNegative(celda).intValue());
                break;
            case 2:
                temp.setMonto(ParseExcel.getContenidoDoubleNoNegative(celda));
                break;
            case 3:
                temp.setComision(ParseExcel.getContenidoDoubleNoNegative(celda));
                break;
            case 4:
                temp.setMesInicio(ParseExcel.getContenidoMeses(celda).intValue());
                break;
            case 5:
                temp.setAnioInicio(ParseExcel.getContenidoNoNegative(celda).intValue());
                break;

        }
    }

    public SubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras guardaryLeerArchivoEnviadoPorEntidadFinanciera(String archivoLectura, String idEntFin, String planilla) {
        SubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras ficEntFin = new SubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras();
        Session s = null;
        Transaction tx = null;
        ArchivoInterpretado archivoInterpretado = null;
        TbPlanillaBancos planillaBanco;
        String idUsuario;
        TO_ResultadoArchivoCobradoEntidadFinanciera toResultadoArchivoCobradoEntidadFinanciera;
        Parametro entidadFinanciera;
        
        try{
            verlog.info("Iniciando proceso de archivo de bancos...");
            s = Sesion.getSesionComercial();
            entidadFinanciera = Parametro.getEntidadFinanciera(idEntFin);
            planillaBanco = obtenerPlanillaBcoProcesado(s, planilla, idEntFin);
            if (planillaBanco == null){
                File archivo = new File(archivoLectura);
                if (archivo.exists()) {
                    idUsuario = servicioUsuario.getDniUsuario();
                    switch (entidadFinanciera) {
                        case idEntidadFinanciera_BCP:
                            verlog.debug("Importando archivos del BCP ...");
                            archivoInterpretado = (ArchivoInterpretado<RegistroInterpretadoBcp>) metodosImportacionBCP.ImportarArchivo(archivoLectura);
                            planillaBanco = metodosImportacionBCP.obtenerTbPlanillaBanco(entidadFinanciera, planilla, archivoInterpretado, idUsuario);
                            break;
                        case idEntidadFinanciera_CMAC_PIURA:
                            verlog.debug("Importando archivos CAJA PIURA ...");
                            archivoInterpretado = (ArchivoInterpretado<RegistroInterpretadoCajaPiura>) metodosImportacionCajaPiura.ImportarArchivo(archivoLectura);
                            planillaBanco = metodosImportacionCajaPiura.obtenerTbPlanillaBanco(entidadFinanciera, planilla, archivoInterpretado, idUsuario);
                            break;
                        case idEntidadFinanciera_CMAC_SULLANA:
                            verlog.debug("Importando archivos CAJA SULLANA ...");
                            archivoInterpretado = (ArchivoInterpretado<RegistroInterpretadoCajaSullana>) metodosImportacionCajaSullana.ImportarArchivo(archivoLectura);
                            planillaBanco = metodosImportacionCajaSullana.obtenerTbPlanillaBanco(entidadFinanciera, planilla, archivoInterpretado, idUsuario);
                            break;
                        case idEntidadFinanciera_CONTINENTAL:
                            verlog.debug("Importando archivos CONTINENTAL ...");
                            archivoInterpretado = (ArchivoInterpretado<RegistroInterpretadoContinental>) metodosImportacionContinental.ImportarArchivo(archivoLectura);
                            planillaBanco = metodosImportacionContinental.obtenerTbPlanillaBanco(entidadFinanciera, planilla, archivoInterpretado, idUsuario);
                            break;
                        case idEntidadFinanciera_SAGA_FALABELLA:
                            verlog.debug("Importando archivos SAGA FALABELLA ...");
                            archivoInterpretado = (ArchivoInterpretado<RegistroInterpretadoSagaFalabella>) metodosImportacionSagaFalabella.ImportarArchivo(archivoLectura);
                            planillaBanco = metodosImportacionSagaFalabella.obtenerTbPlanillaBanco(entidadFinanciera, planilla, archivoInterpretado, idUsuario);
                            break;
                        case idEntidadFinanciera_MULTIBANCO:
                            verlog.info("Importando archivos MULTIBANCO ...");
                            archivoInterpretado = (ArchivoInterpretado<RegistroInterpretadoTelefonica>) metodosImportacionTelefonica.ImportarArchivo(archivoLectura);
                            planillaBanco = metodosImportacionTelefonica.obtenerTbPlanillaBanco(entidadFinanciera, planilla, archivoInterpretado, idUsuario);
                            break;
                        case idEntidadFinanciera_GLOBOKAS:
                            verlog.info("Importando archivos GLOBOKAS ...");
                            archivoInterpretado = (ArchivoInterpretado<RegistroInterpretadoTelefonica>) metodosImportacionTelefonica.ImportarArchivo(archivoLectura);
                            planillaBanco = metodosImportacionTelefonica.obtenerTbPlanillaBanco(entidadFinanciera, planilla, archivoInterpretado, idUsuario);
                            break;
                        case idEntidadFinanciera_CMAC_PAITA:
                            verlog.info("Importando archivos CAJA PAITA ...");
                            archivoInterpretado = (ArchivoInterpretado<RegistroInterpretadoCajaPaita>) metodosImportacionCajaPaita.ImportarArchivo(archivoLectura);
                            planillaBanco = metodosImportacionCajaPaita.obtenerTbPlanillaBanco(entidadFinanciera, planilla, archivoInterpretado, idUsuario);
                            break;
                        case idEntidadFinanciera_CREDICARGO_BCP:
                            verlog.info("Importando archivos CREDICARGO ...");
                            archivoInterpretado = (ArchivoInterpretado<RegistroInterpretadoCrediBcp>) metodosImportacionCrediBcp.ImportarArchivo(archivoLectura);
                            planillaBanco = metodosImportacionCrediBcp.obtenerTbPlanillaBanco(entidadFinanciera, planilla, archivoInterpretado, idUsuario);
                            break;
                        case idEntidadFinanciera_BANBIF:
                            verlog.info("Importando archivos BANBIF...");
                            archivoInterpretado = (ArchivoInterpretado<RegistroInterpretadoCrediBcp>) metodosImportacionBanBif.ImportarArchivo(archivoLectura);
                            planillaBanco = metodosImportacionBanBif.obtenerTbPlanillaBanco(entidadFinanciera, planilla, archivoInterpretado, idUsuario);
                            break;
                    }
                    
                    if(archivoInterpretado != null && !archivoInterpretado.isEmpty()){
                        tx = Ses.beginTransaction(s);
                        s.persist(planillaBanco);
                        tx.commit();
                    }
                } else {
                    eliminarArchivoRecibosFacturacionCobradosPorEntidadesFinancieras(ficEntFin);
                }
            }
            if (planillaBanco != null) {
                if(!planillaBanco.getTbPlanillaBancosDetalleCollection().isEmpty()){
                    toResultadoArchivoCobradoEntidadFinanciera = businessPagosLocal.procesarArchivoEntidadFinanciera(s, entidadFinanciera, planillaBanco);
                    if (toResultadoArchivoCobradoEntidadFinanciera != null) {
                        ficEntFin.setSubidaExitosa(true);
                        ficEntFin.setArchivoProcesado(true);
                        ficEntFin.setToResultadoArchivoCobradoEntidadFinanciera(toResultadoArchivoCobradoEntidadFinanciera);
                        ficEntFin.setMensajeArchivoProcesado("SE EVALU&Oacute; ARCHIVO SATISFACTORIAMENTE. PROCEDA A REALIZAR LOS PAGOS.");
                        ficEntFin.setFechaPlanilla(new Fecha(planillaBanco.getFechaPlanilla()).getFecha());
                    } else {
                        ficEntFin.setMensajeArchivoProcesado("ERROR AL EVALUAR ARCHIVO");
                        ficEntFin.setArchivoProcesado(false);
                    }
                }else{
                    ficEntFin.setMensajeArchivoProcesado("ERROR AL EVALUAR ARCHIVO: NO SE ENCONTRARON PAGOS EN LA PLANILLA. INTENTE OTRA VEZ.");
                    ficEntFin.setArchivoProcesado(false);
                }
            } else {
                ficEntFin.setMensaje("NO SE ENCONTR&Oacute; RECIBOS QUE PROCESAR EN EL ARCHIVO");
                ficEntFin.setArchivoProcesado(false);
            }
        } catch (Exception ex) {
            if (tx != null) {
                tx.rollback();
            }
            ficEntFin.setMensaje(ex.getMessage());
            ficEntFin.setSubidaExitosa(false);
            ex.printStackTrace();
            verlog.warn("ERROR: ", ex.getMessage());
        }finally {
            Sesion.cerrarSession(s);
        }
        return ficEntFin;
    }

    private void eliminarArchivoRecibosFacturacionCobradosPorEntidadesFinancieras(SubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras subirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras) {
        File file = new File(directorioFileBancos + subirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras.getNombreNeoFile());
        file.delete();
        subirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras.setMensaje("ARCHIVO NULO (code D03)");
        subirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras.setSubidaExitosa(false);
    }

    public String guardaryReadFicheroAvanceMuestreo(SubirFicheroAvanceMuestreo subirFicheroAvanceMuestreo) {
        Workbook libro = null;
        if (existeArchivoAvanceMuestreo(subirFicheroAvanceMuestreo)) {
            try {
                libro = obtenerLibroAvanceMuestreo(subirFicheroAvanceMuestreo);
                Sheet hoja = libro.getSheet(0);
                Long idArchivo = obtenerIdArchivoFicheroAvanceMuestreo(hoja);
                try {
                    verlog.debug("buscar");
                    TbFileExcelPadronMuestreo tbFileExcelPadronMuestreo = this.myDelegateCAS.buscarTbFileExcelPadronMuestreo(idArchivo);
                    verlog.debug("evaluar archivo excel");
                    evaluarTbFileExcelPadronMuestreo(tbFileExcelPadronMuestreo);
                    verlog.debug("evaluar registros del excel");
                    EvaluacionAvanceMuestreos evaluacionAvanceMuestreos = obtenerEvaluacionAvanceMuestreos(hoja);
                    verlog.debug("evaluar inconsistencias");
                    evaluarInconsistenciasRegistrosAvanceMuestreo(evaluacionAvanceMuestreos, subirFicheroAvanceMuestreo, tbFileExcelPadronMuestreo.getIdArchivo());
                    verlog.debug("cargar avance de muestreos");
                    cargarAvanceMuestreos(evaluacionAvanceMuestreos, subirFicheroAvanceMuestreo, tbFileExcelPadronMuestreo);
                    verlog.debug("fin");

                } catch (RuntimeException ex) {
                    subirFicheroAvanceMuestreo.setArchivoProcesado(false);
                    subirFicheroAvanceMuestreo.setMensajeArchivoProcesado(ex.getMessage());
                    verlog.debug("ERRORRUNTIME: " + ex.getMessage());
                }
            } catch (Exception ex) {
                subirFicheroAvanceMuestreo.setMensaje("ERROR: " + ex.getMessage());
                subirFicheroAvanceMuestreo.setSubidaExitosa(false);
                verlog.warn("ERROR: ", ex);
                verlog.debug("ERROR: " + ex.getMessage());
            } finally {
                if (libro != null) {
                    libro.close();
                }
            }
        } else {
            eliminarArchivoAvanceMuestreo(subirFicheroAvanceMuestreo);
        }
        return "";
    }

    private Workbook obtenerLibroAvanceMuestreo(SubirFicheroAvanceMuestreo subirFicheroAvanceMuestreo) throws FileNotFoundException, Exception {
        Workbook libro = null;
        FileItem fileItem = subirFicheroAvanceMuestreo.getFileItem();
        String nombreArchivo = directorioDestino + subirFicheroAvanceMuestreo.getNombreNeoFile();
        File f = new File(nombreArchivo);
        fileItem.write(f);
        InputStream in = new FileInputStream(nombreArchivo);
        libro = Workbook.getWorkbook(in);
        subirFicheroAvanceMuestreo.setSubidaExitosa(true);
        subirFicheroAvanceMuestreo.setMensaje("SE CARG&Oacute; ARCHIVO");
        return libro;
    }

    private Long obtenerIdArchivoFicheroAvanceMuestreo(Sheet hoja) throws RuntimeException {
        Long idArchivo = null;
        CabeceraFicheroAvanceLecturas cfal = null;
        String contenido = null;
        Cell celda = null;
        try {
            celda = hoja.getCell(5, 2);
        } catch (ArrayIndexOutOfBoundsException aioobe) {
            int columns = hoja.getColumns();
            int rows = hoja.getRows();
            if (columns == 0 || rows == 0) {
                throw new RuntimeException("ARCHIVO VACIO, NO ES UN ARCHIVO DE PADRON DE MUESTREO");
            }
            throw new RuntimeException("NO SE PUEDEN LEER DATOS DEL ARCHIVO, NO ES UN ARCHIVO DE PADRON DE MUESTREO");
        }
        if (celda == null) {
            throw new RuntimeException("NO ES UN ARCHIVO DE PADRON DE MUESTREO");
        }
        contenido = celda.getContents().trim();
        try {
            idArchivo = Long.parseLong(contenido);
        } catch (NumberFormatException nfe) {
            throw new RuntimeException("NO ES UN ARCHIVO DE PADRON DE MUESTREO");
        }
        return idArchivo;
    }

    private boolean existeArchivoAvanceMuestreo(SubirFicheroAvanceMuestreo subirFicheroAvanceMuestreo) {
        return subirFicheroAvanceMuestreo != null && subirFicheroAvanceMuestreo.getNombreNeoFile() != null;
    }

    private void eliminarArchivoAvanceMuestreo(SubirFicheroAvanceMuestreo subirFicheroAvanceMuestreo) {
        File file = new File(directorioDestino + subirFicheroAvanceMuestreo.getNombreNeoFile());
        file.delete();
        subirFicheroAvanceMuestreo.setMensaje("ARCHIVO NULO (code D04)");
        subirFicheroAvanceMuestreo.setSubidaExitosa(false);
    }

    private void evaluarTbFileExcelPadronMuestreo(TbFileExcelPadronMuestreo tbFileExcelPadronMuestreo) throws RuntimeException {
        if (tbFileExcelPadronMuestreo == null) {
            throw new RuntimeException("ARCHIVO DE PADRON DE MUESTREO NO ENCONTRADO");
        }
        if (tbFileExcelPadronMuestreo.getFlagProcesado()) {
            throw new RuntimeException("ARCHIVO DE PADRON DE MUESTREO YA HA SIDO PROCESADO");
        }
    }

    private EvaluacionAvanceMuestreos obtenerEvaluacionAvanceMuestreos(Sheet hoja) {
        ArrayList<me_TableBeanBindingFileExcelAvanceMuestreos> muestreosCorrectos = new ArrayList<me_TableBeanBindingFileExcelAvanceMuestreos>();
        ArrayList<ParseExcelException> muestreosConMalFormato = new ArrayList<ParseExcelException>();
        HashMap<Character, String> mapNombreColumnas = new HashMap<Character, String>();
        int inicioNombreColumnas = 6;
        int inicioFilaMuestreo = 7;
        int inicioColumnaMuestreo = 0;
        for (int i = inicioFilaMuestreo; i < hoja.getRows(); i++) {
            me_TableBeanBindingFileExcelAvanceMuestreos temp = new me_TableBeanBindingFileExcelAvanceMuestreos();
            Cell celdaVerificacion = hoja.getCell(0, i);
            if (!celdaVerificacion.getContents().trim().equalsIgnoreCase("Id. Lect")) {
                try {
                    for (int j = inicioColumnaMuestreo; j < hoja.getColumns(); j++) {
                        Cell celda = hoja.getCell(j, i);
                        asignarDatoAvanceMuestreo(temp, celda);
                    }
                    muestreosCorrectos.add(temp);
                } catch (ParseExcelException pe) {
                    muestreosConMalFormato.add(pe);
                    verlog.debug(pe.getMessage());
                }
            }
        }
        for (int i = 0; i < hoja.getColumns(); i++) {
            Cell celdaNombreCol = hoja.getCell(i, inicioNombreColumnas);
            String contents = celdaNombreCol.getContents();
            if (contents == null || contents.isEmpty()) {
                continue;
            }
            int columna = celdaNombreCol.getColumn();
            Character caracter = (char) (64 + columna + 1);
            mapNombreColumnas.put(caracter, contents);
        }
        EvaluacionAvanceMuestreos evaluacionAvanceMuestreos = new EvaluacionAvanceMuestreos();
        evaluacionAvanceMuestreos.setMuestreosConMalFormato(muestreosConMalFormato);
        evaluacionAvanceMuestreos.setMuestreosCorrectos(muestreosCorrectos);
        evaluacionAvanceMuestreos.setMapNombreColumnas(mapNombreColumnas);
        return evaluacionAvanceMuestreos;
    }

    private void asignarDatoAvanceMuestreo(me_TableBeanBindingFileExcelAvanceMuestreos temp, Cell celda) throws ParseExcelException {
        switch (celda.getColumn()) {
            case 24:
                temp.setIdCorrTbMuestreoMuestra(ParseExcel.getContenidoLong(celda));
                break;
            case 0:
                temp.setNumInscripcion(ParseExcel.getContenidoLong(celda));
                break;
            case 5:
                temp.setIdMuestreoResultadoMuestraT(ParseExcel.getContenido(celda));
                break;
        }
    }

    private void evaluarInconsistenciasRegistrosAvanceMuestreo(EvaluacionAvanceMuestreos evaluacionAvanceMuestreos, SubirFicheroAvanceMuestreo subirFicheroAvanceMuestreo, long idArchivo) throws RuntimeException {
        ArrayList<ParseExcelException> muestreosConMalFormato = evaluacionAvanceMuestreos.getMuestreosConMalFormato();
        ArrayList<me_TableBeanBindingFileExcelAvanceMuestreos> muestreosCorrectos = evaluacionAvanceMuestreos.getMuestreosCorrectos();
        HashMap<Character, String> mapNombreColumnas = evaluacionAvanceMuestreos.getMapNombreColumnas();
        verlog.debug("CORRECTAS");
        for (me_TableBeanBindingFileExcelAvanceMuestreos temp : muestreosCorrectos) {
            verlog.debug("" + temp.getNumInscripcion());
        }
        verlog.debug("MAL FORMATO");
        for (ParseExcelException parseExcelException : muestreosConMalFormato) {
            verlog.debug("" + parseExcelException.getMessage());
        }

        if (muestreosConMalFormato.isEmpty() && muestreosCorrectos.isEmpty()) {
            throw new RuntimeException("NO EXISTEN REGISTROS A GUARDAR");
        }
        LevantaMuestreoRechazo muestreoRechazo = myDelegateCAS.obtenerAvanceMuestreoRechazados(muestreosCorrectos);
        muestreoRechazo.setParseExcelExceptions(muestreosConMalFormato);
        ArrayList<MuestreoSuministroError> muestreosInconsistentes = muestreoRechazo.getMuestreos();
        muestreoRechazo.setParseExcelExceptions(muestreosConMalFormato);
        muestreoRechazo.setMapNombreColumnas(mapNombreColumnas);

        if (!muestreosConMalFormato.isEmpty() || !muestreosInconsistentes.isEmpty()) {
            subirFicheroAvanceMuestreo.setLevantaMuestreoRechazo(muestreoRechazo);
            String mensaje = "NO SE HA PROCESADO EL PADRON Nro " + idArchivo + " DEBIDO A ";
            String inconsistencias = muestreosInconsistentes.size() + " REGISTRO(S) INCONSISTENTE(S)";
            String malFormato = muestreosConMalFormato.size() + " REGISTRO(S) CON MAL FORMATO";
            if (!muestreosInconsistentes.isEmpty()) {
                mensaje += inconsistencias;
                if (!muestreosConMalFormato.isEmpty()) {
                    mensaje += " Y " + malFormato;
                }
            } else {
                mensaje += malFormato;
            }
            throw new RuntimeException(mensaje);
        }
    }

    private void cargarAvanceMuestreos(EvaluacionAvanceMuestreos evaluacionAvanceMuestreos, SubirFicheroAvanceMuestreo subirFicheroAvanceMuestreo, TbFileExcelPadronMuestreo tbFileExcelPadronMuestreo) throws Exception {
        ArrayList<me_TableBeanBindingFileExcelAvanceMuestreos> muestreosCorrectos = evaluacionAvanceMuestreos.getMuestreosCorrectos();

        try {
            myDelegateCAS.cargarAvanceMuestreoPorArchivoExcel(muestreosCorrectos, tbFileExcelPadronMuestreo);
            subirFicheroAvanceMuestreo.setArchivoProcesado(true);

            subirFicheroAvanceMuestreo.setMensajeArchivoProcesado("PADR&Oacute;N DE MUESTREO SE HA CARGADO CORRECTAMENTE");

        } catch (Exception re) {
            subirFicheroAvanceMuestreo.setArchivoProcesado(false);
            subirFicheroAvanceMuestreo.setMensajeArchivoProcesado(re.getMessage());
            throw re;
        }
    }

    public String guardaryReadFicheroResultadoAcciones(SubirFicheroResultadoAcciones subirFicheroResultadoAcciones) {
        Workbook libro = null;
        verlog.debug("inicio guardaryReadFicheroResultadoAcciones");
        verlog.info("inicio guardaryReadFicheroResultadoAcciones");
        if (existeArchivoResultadoAcciones(subirFicheroResultadoAcciones)) {
            try {
                libro = obtenerLibroResultadoAcciones(subirFicheroResultadoAcciones);
                Sheet hoja = libro.getSheet(0);
                verificarFicheroResultadoAcciones(hoja);
                try {
                    verlog.info("buscar");
                    EvaluacionResultadoAcciones evaluacionResultadoAcciones = obtenerEvaluacionResultadoAcciones(hoja);
                    verlog.info("evaluar inconsistencias resultado de acciones");
                    evaluarInconsistenciasRegistrosResultadoAcciones(evaluacionResultadoAcciones, subirFicheroResultadoAcciones);
                    verlog.info("cargar resultado de acciones");
                    cargarAvanceResultadoAcciones(evaluacionResultadoAcciones, subirFicheroResultadoAcciones);
                    verlog.info("fin");

                } catch (RuntimeException ex) {                    
                    subirFicheroResultadoAcciones.setArchivoProcesado(false);
                    subirFicheroResultadoAcciones.setMensajeArchivoProcesado(ex.getMessage());
                    subirFicheroResultadoAcciones.setSubidaExitosa(false);
                    subirFicheroResultadoAcciones.setMensaje(ex.toString());                    
                    verlog.error("RuntimeException guardaryReadFicheroResultadoAcciones", ex);
                }
            } catch (Exception ex) {
                subirFicheroResultadoAcciones.setMensaje(ex.toString());
                subirFicheroResultadoAcciones.setSubidaExitosa(false);
                verlog.error("Exception guardaryReadFicheroResultadoAcciones: " + ex);
            } finally {
                if (libro != null) libro.close();                
            }
        } else  eliminarArchivoResultadoAcciones(subirFicheroResultadoAcciones);        
        return "";
    }

    private boolean existeArchivoResultadoAcciones(SubirFicheroResultadoAcciones subirFicheroResultadoAcciones) {
        return subirFicheroResultadoAcciones != null && subirFicheroResultadoAcciones.getNombreNeoFile() != null;
    }

    private void eliminarArchivoResultadoAcciones(SubirFicheroResultadoAcciones bean) {
        String nombreArchivo = bean.getNombreNeoFile();

        Path rutaPrincipal = Optional.ofNullable(directorioLibroResultadoAcciones)
                .map(dir -> Path.of(dir, nombreArchivo))
                .orElse(null);

        boolean rutaValida = rutaPrincipal != null && Files.exists(rutaPrincipal) && Files.isWritable(rutaPrincipal);
        Path rutaFinal = rutaValida ? rutaPrincipal : Path.of(System.getProperty("java.io.tmpdir"), nombreArchivo);

        try {
            boolean eliminado = Files.deleteIfExists(rutaFinal);
            verlog.info("Intento de eliminación: {} → {}", rutaFinal.toAbsolutePath(), eliminado ? "OK" : "NO EXISTÍA o bloqueado");
        } catch (IOException e) {
            verlog.warn("No se pudo eliminar archivo: {} → {}", rutaFinal.toAbsolutePath(), e.getMessage());
        }

        bean.setMensaje("ARCHIVO NULO (code D05)");
        bean.setSubidaExitosa(false);
    }

    private Workbook obtenerLibroResultadoAcciones(SubirFicheroResultadoAcciones bean) throws Exception {
        return Optional.ofNullable(bean.getArchivoSubirFicheroResultadoAcciones())
                .filter(file -> !file.isEmpty())
                .map(file -> {

                    String nombreArchivo = bean.getNombreNeoFile();
                    Path rutaPrincipal = Path.of(directorioLibroResultadoAcciones, nombreArchivo);

                    Path rutaFinal = Optional.ofNullable(rutaPrincipal.getParent())
                            .filter(Files::exists)
                            .filter(Files::isWritable)
                            .map(parent -> rutaPrincipal)
                            .orElse(Path.of(System.getProperty("java.io.tmpdir"), nombreArchivo));

                    try {
                        Files.createDirectories(rutaFinal.getParent());
                        file.transferTo(rutaFinal.toFile());
                        try (InputStream in = Files.newInputStream(rutaFinal)) {
                            Workbook libro = Workbook.getWorkbook(in);
                            bean.setSubidaExitosa(true);
                            bean.setMensaje("SE CARGÓ ARCHIVO SATISFACTORIAMENTE");
                            return libro;
                        }
                    } catch (Exception e) {
                        bean.setSubidaExitosa(false);
                        bean.setMensaje("ERROR AL LEER ARCHIVO: " + e.getMessage());
                        throw new RuntimeException(e);
                    }

                })
                .orElseThrow(() -> new IllegalArgumentException("Archivo no proporcionado o vacío"));
    }

    private EvaluacionResultadoAcciones obtenerEvaluacionResultadoAcciones(Sheet hoja) {
        ArrayList<CAS_TableBeanBindingFileExcelResultadoAcciones> accionesCorrectas = new ArrayList<CAS_TableBeanBindingFileExcelResultadoAcciones>();
        ArrayList<ParseExcelException> accionesConMalFormato = new ArrayList<ParseExcelException>();
        HashMap<Character, String> mapNombreColumnas = new HashMap<Character, String>();
        int inicioNombreColumnas = 6;
        int inicioFilaMuestreo = 7;
        int inicioColumnaMuestreo = 0;
        for (int i = inicioFilaMuestreo; i < hoja.getRows(); i++) {
            CAS_TableBeanBindingFileExcelResultadoAcciones temp = new CAS_TableBeanBindingFileExcelResultadoAcciones();
            Cell celdaVerificacion = hoja.getCell(0, i);
            if (!celdaVerificacion.getContents().trim().equalsIgnoreCase("Id. Lect")) {
                try {
                    for (int j = inicioColumnaMuestreo; j < hoja.getColumns(); j++) {
                        Cell celda = hoja.getCell(j, i);
                        asignarDatoResultadoAccion(temp, celda);
                    }
                    accionesCorrectas.add(temp);
                } catch (ParseExcelException pe) {
                    accionesConMalFormato.add(pe);
                    verlog.debug(pe.getMessage());
                }
            }
        }
        for (int i = 0; i < hoja.getColumns(); i++) {
            Cell celdaNombreCol = hoja.getCell(i, inicioNombreColumnas);
            String contents = celdaNombreCol.getContents();
            if (contents == null || contents.isEmpty()) {
                continue;
            }
            int columna = celdaNombreCol.getColumn();
            Character caracter = (char) (64 + columna + 1);
            mapNombreColumnas.put(caracter, contents);
        }
        EvaluacionResultadoAcciones evaluacionResultadoAcciones = new EvaluacionResultadoAcciones();
        evaluacionResultadoAcciones.setAccionesConMalFormato(accionesConMalFormato);
        evaluacionResultadoAcciones.setAccionesCorrectas(accionesCorrectas);
        evaluacionResultadoAcciones.setMapNombreColumnas(mapNombreColumnas);
        return evaluacionResultadoAcciones;
    }

    private void asignarDatoResultadoAccion(CAS_TableBeanBindingFileExcelResultadoAcciones temp, Cell celda) throws ParseExcelException {
        switch (celda.getColumn()) {  
            case 0:
                temp.setNumSuministro(ParseExcel.getContenidoLong(celda));
                break;
            case 3:
                temp.setCodMedidor(ParseExcel.getContenido(celda));
                break;
            case 4:
                temp.setCodAccion(ParseExcel.getContenidoInt(celda));
                break;
            case 8:
                String fechaEjecucion = ParseExcel.getContenido(celda);
                if (fechaEjecucion != null && !fechaEjecucion.isEmpty()) {
                    temp.setFechaEjecucion(ParseExcel.getContenidoFecha(celda).getDate());
                }

                break;
            case 9:
                temp.setCodEjecucion(ParseExcel.getContenido(celda));
                break;
            case 10:
                temp.setCodTipoObservacion(ParseExcel.getContenido(celda));
                break;
            case 11:
                temp.setObservacionEjecucion(ParseExcel.getContenido(celda));
                break;
            case 13:
                temp.setCodMedidorEncontrado(ParseExcel.getContenido(celda));
                break;
            case 14:
                String cadenaLecturaMedidor = celda.getContents().trim();
                if (cadenaLecturaMedidor.isEmpty()) {
                    temp.setLecturaMedidor(null);
                } else {
                    temp.setLecturaMedidor(ParseExcel.getContenidoIntNoNegativeNoMayorDigitosLectura(celda));
                }
                break;
            case 15:
                String cadenaCodImpedimentoMedidor = celda.getContents().trim();
                if(cadenaCodImpedimentoMedidor.isEmpty()){
                    temp.setCodImpedimentoLectura(null);
                }else{
                    temp.setCodImpedimentoLectura(ParseExcel.getContenidoInt(celda));
                }
                break;
            case 16://Num Papeleta
                String cadenaNumPapeleta = celda.getContents().trim();
                if(cadenaNumPapeleta.isEmpty()){
                    temp.setNumPapeleta(null);
                }else{
                    temp.setNumPapeleta(ParseExcel.getContenido(celda));
                }
                break;
            case 17:
                if (temp.getCodAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                    String cadena = celda.getContents().trim();
                    if (cadena.isEmpty()) {
                        temp.setFlagAdicionales(null);
                    } else if (cadena.equalsIgnoreCase("SI")) {
                        temp.setFlagAdicionales(Boolean.TRUE);
                    } else if (cadena.equalsIgnoreCase("NO")) {
                        temp.setFlagAdicionales(Boolean.FALSE);
                    } else {
                        temp.setFlagAdicionales(null);
                    }
                }
                break;
            case 18:
                if (temp.getCodAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                    String cadena = celda.getContents().trim();
                    if (cadena.isEmpty()) {
                        temp.setTipoPavimentoAsfalticoM2(null);
                    } else {
                        temp.setTipoPavimentoAsfalticoM2(ParseExcel.getContenidoDouble(celda));
                    }
                }
                break;
            case 19:
                if (temp.getCodAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                    String cadena = celda.getContents().trim();
                    if (cadena.isEmpty()) {
                        temp.setTipoPavimentoConcretoM2(null);
                    } else {
                        temp.setTipoPavimentoConcretoM2(ParseExcel.getContenidoDouble(celda));
                    }
                }
                break;
            case 20:
                if (temp.getCodAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                    String cadena = celda.getContents().trim();
                    if (cadena.isEmpty()) {
                        temp.setTipoPavimentoMixtoM2(null);
                    } else {
                        temp.setTipoPavimentoMixtoM2(ParseExcel.getContenidoDouble(celda));
                    }
                }
                break;
            case 21:
                if (temp.getCodAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                    String cadena = celda.getContents().trim();
                    if (cadena.isEmpty()) {
                        temp.setTipoPavimentoVeredaConcretoM2(null);
                    } else {
                        temp.setTipoPavimentoVeredaConcretoM2(ParseExcel.getContenidoDouble(celda));
                    }
                }
                break;
            case 22:
                if (temp.getCodAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                    String cadena = celda.getContents().trim();
                    if (cadena.isEmpty()) {
                        temp.setTipoPavimentoSardinelM2(null);
                    } else {
                        temp.setTipoPavimentoSardinelM2(ParseExcel.getContenidoDouble(celda));
                    }
                }
                break;
            case 23:
                if (temp.getCodAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                    String cadena = celda.getContents().trim();
                    if (cadena.isEmpty()) {
                        temp.setTipoTerrenoNormalLongitudM(null);
                    } else {
                        temp.setTipoTerrenoNormalLongitudM(ParseExcel.getContenidoDouble(celda));
                    }
                }
                break;
            case 24:
                if (temp.getCodAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                    String cadena = celda.getContents().trim();
                    if (cadena.isEmpty()) {
                        temp.setTipoTerrenoNormalAnchoM(null);
                    } else {
                        temp.setTipoTerrenoNormalAnchoM(ParseExcel.getContenidoDouble(celda));
                    }
                }
                break;
            case 25:
                if (temp.getCodAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                    String cadena = celda.getContents().trim();
                    if (cadena.isEmpty()) {
                        temp.setTipoTerrenoNormalAlturaM(null);
                    } else {
                        temp.setTipoTerrenoNormalAlturaM(ParseExcel.getContenidoDouble(celda));
                    }
                }
                break;
            case 26:
                if (temp.getCodAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                    String cadena = celda.getContents().trim();
                    if (cadena.isEmpty()) {
                        temp.setTipoTerrenoRocosoLongitudM(null);
                    } else {
                        temp.setTipoTerrenoRocosoLongitudM(ParseExcel.getContenidoDouble(celda));
                    }
                }
                break;
            case 27:
                if (temp.getCodAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                    String cadena = celda.getContents().trim();
                    if (cadena.isEmpty()) {
                        temp.setTipoTerrenoRocosoAnchoM(null);
                    } else {
                        temp.setTipoTerrenoRocosoAnchoM(ParseExcel.getContenidoDouble(celda));
                    }
                }
                break;
            case 28:
                if (temp.getCodAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                    String cadena = celda.getContents().trim();
                    if (cadena.isEmpty()) {
                        temp.setTipoTerrenoRocosoAlturaM(null);
                    } else {
                        temp.setTipoTerrenoRocosoAlturaM(ParseExcel.getContenidoDouble(celda));
                    }
                }
                break;
            case 29:
                if (temp.getCodAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                    String cadena = celda.getContents().trim();
                    if (cadena.isEmpty()) {
                        temp.setTipoTerrenoSemirocosoLongitudM(null);
                    } else {
                        temp.setTipoTerrenoSemirocosoLongitudM(ParseExcel.getContenidoDouble(celda));
                    }
                }
                break;
            case 30:
                if (temp.getCodAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                    String cadena = celda.getContents().trim();
                    if (cadena.isEmpty()) {
                        temp.setTipoTerrenoSemirocosoAnchoM(null);
                    } else {
                        temp.setTipoTerrenoSemirocosoAnchoM(ParseExcel.getContenidoDouble(celda));
                    }
                }
                break;
            case 31:
                if (temp.getCodAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                    String cadena = celda.getContents().trim();
                    if (cadena.isEmpty()) {
                        temp.setTipoTerrenoSemirocosoAlturaM(null);
                    } else {
                        temp.setTipoTerrenoSemirocosoAlturaM(ParseExcel.getContenidoDouble(celda));
                    }
                }
                break;
            case 32:
                if (temp.getCodAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                    String cadena = celda.getContents().trim();
                    if (cadena.isEmpty()) {
                        temp.setEliminacionExcedenteLimpiezaM3(null);
                    } else {
                        temp.setEliminacionExcedenteLimpiezaM3(ParseExcel.getContenidoDouble(celda));
                    }
                }
                break;
            case 33:
                if (temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || temp.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt()) {
                    String cadena = celda.getContents().trim();
                    if (cadena.isEmpty()) {
                        temp.setFlagRetiroCaja(null);
                    } else if (cadena.equalsIgnoreCase("SI")) {
                        temp.setFlagRetiroCaja(Boolean.TRUE);
                    } else if (cadena.equalsIgnoreCase("NO")) {
                        temp.setFlagRetiroCaja(Boolean.FALSE);
                    } else {
                        temp.setFlagRetiroCaja(null);
                    }
                }
                break;
            case 40:
                temp.setIdAccion(ParseExcel.getContenidoLong(celda));
                break;
        }                
    }

    private void evaluarInconsistenciasRegistrosResultadoAcciones(EvaluacionResultadoAcciones evaluacionResultadoAcciones, SubirFicheroResultadoAcciones subirFicheroResultadoAcciones) throws RuntimeException {
        ArrayList<ParseExcelException> accionesConMalFormato = evaluacionResultadoAcciones.getAccionesConMalFormato();
        ArrayList<CAS_TableBeanBindingFileExcelResultadoAcciones> accionesCorrectas = evaluacionResultadoAcciones.getAccionesCorrectas();
        HashMap<Character, String> mapNombreColumnas = evaluacionResultadoAcciones.getMapNombreColumnas();
        verlog.debug("CORRECTAS");
        for (CAS_TableBeanBindingFileExcelResultadoAcciones temp : accionesCorrectas) {
            verlog.debug("" + temp.getNumSuministro());
        }
        verlog.debug("MAL FORMATO");
        for (ParseExcelException parseExcelException : accionesConMalFormato) {
            verlog.debug("" + parseExcelException.getMessage());
        }

        if (accionesConMalFormato.isEmpty() && accionesCorrectas.isEmpty()) {
            throw new RuntimeException("NO EXISTEN REGISTROS A GUARDAR");
        }
        LevantaResultadoAccionesRechazo resultadoAccionesRechazo = myDelegateCAS.obtenerAvanceResultadoAccionesRechazadas(accionesCorrectas);
        resultadoAccionesRechazo.setParseExcelExceptions(accionesConMalFormato);
        ArrayList<ResultadoAccionesError> accionesInconsistentes = resultadoAccionesRechazo.getAcciones();
        resultadoAccionesRechazo.setParseExcelExceptions(accionesConMalFormato);
        resultadoAccionesRechazo.setMapNombreColumnas(mapNombreColumnas);

        if (!accionesConMalFormato.isEmpty() || !accionesInconsistentes.isEmpty()) {
            subirFicheroResultadoAcciones.setLevantaResultadoAccionesRechazo(resultadoAccionesRechazo);
            String mensaje = "NO SE HA PROCESADO ARCHIVO DE CARGA DE TRABAJO DEBIDO A ";
            String inconsistencias = accionesInconsistentes.size() + " REGISTRO(S) INCONSISTENTE(S)";
            String malFormato = accionesConMalFormato.size() + " REGISTRO(S) CON MAL FORMATO";
            if (!accionesInconsistentes.isEmpty()) {
                mensaje += inconsistencias;
                if (!accionesConMalFormato.isEmpty()) {
                    mensaje += " Y " + malFormato;
                }
            } else {
                mensaje += malFormato;
            }
            throw new RuntimeException(mensaje);
        }
    }

    private void cargarAvanceResultadoAcciones(EvaluacionResultadoAcciones evaluacionResultadoAcciones, SubirFicheroResultadoAcciones subirFicheroResultadoAcciones) throws Exception {
        ArrayList<CAS_TableBeanBindingFileExcelResultadoAcciones> accionesCorrectas = evaluacionResultadoAcciones.getAccionesCorrectas();
        try {
            myDelegateCAS.cargarAvanceResultadoAccionesPorArchivoExcel(accionesCorrectas);
            subirFicheroResultadoAcciones.setArchivoProcesado(Boolean.TRUE);
            subirFicheroResultadoAcciones.setMensajeArchivoProcesado("ARCHIVO DE RESULTADO DE ACCIONES SE HA CARGADO CORRECTAMENTE");
        } catch (Exception re) {
            subirFicheroResultadoAcciones.setArchivoProcesado(Boolean.FALSE);
            subirFicheroResultadoAcciones.setMensajeArchivoProcesado("NO SE PUDO PROCESAR ARCHIVO: " + re.getMessage());
            throw re;
        }
    }

    private void verificarFicheroResultadoAcciones(Sheet hoja) throws RuntimeException {
        Long idAccionVerificacion = null;
        String contenido = null;
        String contenidoTitu = null;
        Cell celdaTitu = null;
        Cell celdaVeri = null;
        try {
            celdaTitu = hoja.getCell(0, 0);
            celdaVeri = hoja.getCell(40, 7);
        } catch (ArrayIndexOutOfBoundsException aioobe) {
            int columns = hoja.getColumns();
            int rows = hoja.getRows();
            if (columns == 0 || rows == 0) {
                throw new RuntimeException("ARCHIVO VACIO, NO ES UN ARCHIVO DE CARGA DE TRABAJO");
            }
            throw new RuntimeException("NO SE PUEDEN LEER DATOS DEL ARCHIVO, NO ES UN ARCHIVO DE CARGA DE TRABAJO");
        }
        if (celdaTitu == null) {
            throw new RuntimeException("NO ES UN ARCHIVO DE CARGA DE TRABAJO");
        }
        contenidoTitu = celdaTitu.getContents().trim();
        if (contenidoTitu.compareToIgnoreCase(Parametro.idVerificarTituloArchivoCargaTrabajo.getDescripcion()) != 0) {
            throw new RuntimeException("NO ES UN ARCHIVO DE CARGA DE TRABAJO");
        }
        contenido = celdaVeri.getContents().trim();
        try {
            idAccionVerificacion = Long.parseLong(contenido);
        } catch (NumberFormatException nfe) {
            throw new RuntimeException("NO ES UN ARCHIVO DE CARGA DE TRABAJO");
        }
    }

    private TbPlanillaBancos obtenerPlanillaBcoProcesado(Session s, String planillaEntFin, String idEntFin)throws Exception{
        return businessPagosLocal.obtenerPlanillaBcoProcesado(s, planillaEntFin, idEntFin);
    }
    
    public AdministrarAlertasDAO getAdministrarAlertasDAO() {
        return administrarAlertasDAO;
    }

    public void setAdministrarAlertasDAO(AdministrarAlertasDAO administrarAlertasDAO) {
        this.administrarAlertasDAO = administrarAlertasDAO;
    }

    public void setMyDelegateCatastro(DelegateCatastro myDelegateCatastro) {
        this.myDelegateCatastro = myDelegateCatastro;
    }

    public DelegateCatastro getMyDelegateCatastro() {
        return myDelegateCatastro;
    }

    public void setDirectorioDestino(String directorioDestino) {
        this.directorioDestino = directorioDestino;
    }

    public String getDirectorioDestino() {
        return directorioDestino;
    }

    public String getDirectorioImagenesImpedimentosCas() {
        return directorioImagenesImpedimentosCas;
    }

    public void setDirectorioImagenesImpedimentosCas(String directorioImagenesImpedimentosCas) {
        this.directorioImagenesImpedimentosCas = directorioImagenesImpedimentosCas;
    }

    public void setMyDelegateCAS(DelegateCAS myDelegateCAS) {
        this.myDelegateCAS = myDelegateCAS;
    }

    public void setMyDelegateCobranza(DelegateCobranza myDelegateCobranza) {
        this.myDelegateCobranza = myDelegateCobranza;
    }

    public void setMyDelegateMedicion(DelegateMedicion myDelegateMedicion) {
        this.myDelegateMedicion = myDelegateMedicion;
    }

    public DelegateMedicion getMyDelegateMedicion() {
        return myDelegateMedicion;
    }

    public DelegateMAC getMyDelegateMac() {
        return myDelegateMac;
    }

    public void setMyDelegateMac(DelegateMAC myDelegateMac) {
        this.myDelegateMac = myDelegateMac;
    }

    public DelegateFacturacion getMyDelegateFacturacion() {
        return myDelegateFacturacion;
    }

    public void setMyDelegateFacturacion(DelegateFacturacion myDelegateFacturacion) {
        this.myDelegateFacturacion = myDelegateFacturacion;
    }

    public String getDirectorioFileSqlite() {
        return directorioFileSqlite;
    }

    public void setDirectorioFileSqlite(String directorioFileSqlite) {
        this.directorioFileSqlite = directorioFileSqlite;
    }

    public String getDirectorioFileBancos() {
        return directorioFileBancos;
    }

    public void setDirectorioFileBancos(String directorioFileBancos) {
        this.directorioFileBancos = directorioFileBancos;
    }

    public void setMetodosImportacionBCP(MetodosImportacion<RegistroInterpretadoBcp> metodosImportacionBCP) {
        this.metodosImportacionBCP = metodosImportacionBCP;
    }

    public void setMetodosImportacionCajaPiura(MetodosImportacion<RegistroInterpretadoCajaPiura> metodosImportacionCajaPiura) {
        this.metodosImportacionCajaPiura = metodosImportacionCajaPiura;
    }

    public void setMetodosImportacionCajaSullana(MetodosImportacion<RegistroInterpretadoCajaSullana> metodosImportacionCajaSullana) {
        this.metodosImportacionCajaSullana = metodosImportacionCajaSullana;
    }

    public void setMetodosImportacionContinental(MetodosImportacion<RegistroInterpretadoContinental> metodosImportacionContinental) {
        this.metodosImportacionContinental = metodosImportacionContinental;
    }

    public void setMetodosImportacionSagaFalabella(MetodosImportacion<RegistroInterpretadoSagaFalabella> metodosImportacionSagaFalabella) {
        this.metodosImportacionSagaFalabella = metodosImportacionSagaFalabella;
    }

    public void setMetodosImportacionTelefonica(MetodosImportacion<RegistroInterpretadoTelefonica> metodosImportacionTelefonica) {
        this.metodosImportacionTelefonica = metodosImportacionTelefonica;
    }
    
    // Esta opcion no funcionaba: File archivo = new File(folderPath, fileName);
    private File findFileFromFolder(String folderPath, String fileName02) throws IOException {
      
      Resource folderResource = resourceLoader.getResource(folderPath);

      if (folderResource.exists() && folderResource.getFile().isDirectory()) {
        File[] files = folderResource.getFile().listFiles(File::isFile);

        for (File file : files) {
          if (!Ses.isXlsFile(file)) {
            continue;
          }

          String fileName01 = file.getName();

          if (StringUtils.equalsIgnoreCase(fileName01, fileName02)) {
            return file;
          }
        }
      }

      return null;
    }

    /*Cambiando la forma de subir las lecturas*/
    public SubirFicheroAvanceLecturas procesarArchivoAvanceLecturas(String folderPath, String fileName) {
        Workbook libro = null;
        SubirFicheroAvanceLecturas subirFicheroAvanceLecturas = new SubirFicheroAvanceLecturas();
        
        try {
          File archivo = findFileFromFolder(folderPath, fileName);
          
          if (archivo == null || !archivo.exists()) {
              eliminarArchivoAvanceLecturas(subirFicheroAvanceLecturas);
              return subirFicheroAvanceLecturas;
          }
          
          InputStream in = new FileInputStream(archivo);
          libro = Workbook.getWorkbook(in);
          Sheet hoja = libro.getSheet(0);
          CabeceraFicheroAvanceLecturas cfal = obtenerCabeceraFicheroAvanceLecturas(hoja);
          Long idArchivo = cfal.getIdArchivo();
          
          // COLUMNA "F" : FILE "3": este valor viene desde el EXCEL cargado en la pantalla "PROCESAR AVANCE LECTURAS"
          if (idArchivo <= 0) {
            throw new RuntimeException("METODO 'procesarArchivoAvanceLecturas': el valor de 'ID Archivo' viene del EXCEL cargado, en la columna 'F' : fila '3' (oculto).");
          }
          
          Integer idProvinciaPadronLecturas = cfal.getIdProvinciaPadronLecturas();
          Integer idDistritoPadronLecturas = cfal.getIdDistritoPadronLecturas();
          int idCicloPadronLecturas = cfal.getIdCicloPadronLecturas();
          int idAnioPeriodoPadronLecturas = cfal.getAnioPeriodo();
          int idMesPeriodoPadronLecturas = cfal.getMesPeriodo();
          verlog.info("verifica si las rutas de lecturas esta cerrada");
          
          // RUTA CERRADA -- COMENTADO DURANTE TESTING :: 009977A
          verificaRutasLecturasCerradas(idProvinciaPadronLecturas, idDistritoPadronLecturas);
          
          try {
              TbCronogramaFacturacion cronogramaFacturacion = myDelegateFacturacion.obtenerCronograma(
                new TbCronogramaFacturacionPK(
                  idAnioPeriodoPadronLecturas, 
                  idMesPeriodoPadronLecturas, 
                  idProvinciaPadronLecturas, 
                  idDistritoPadronLecturas, 
                  idCicloPadronLecturas)
              );
              
              if (cronogramaFacturacion != null) {
                  Fecha ahora = new Fecha();
                  int diaInicioTomaLecturas = new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getDiaAnio();
                  int diaFinTomaLecturas = new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getAnio() * 365 + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getDiaAnio();
                  int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                  
                  if (dia_actual >= diaInicioTomaLecturas && dia_actual <= diaFinTomaLecturas) {
                      TbFileExcelPadronLecturas tbFileExcelPadronLecturas = this.myDelegateMedicion.buscarTbFileExcelPadronLecturas(idArchivo);
                      
                      if (tbFileExcelPadronLecturas == null) {
                        String msg = String.format("TbFileExcelPadronLecturas: no se encontraron registros buscando con ID Archivo %s. "
                          + ">> El valor de 'ID Archivo' viene del EXCEL cargado, en la columna 'F' : fila '3' (oculto).", idArchivo);
                        throw new RuntimeException(msg);
                      }
                      
                      // EXISTE EXCEL PADRON? -- COMENTADO DURANTE TESTING :: 009977A
                      //evaluarTbFileExcelPadronLecturas(tbFileExcelPadronLecturas);
                      
                      verlog.info("evaluar registros del excel");
                      EvaluacionAvanceLecturas evaluacionAvanceLecturas = obtenerEvaluacionAvanceLecturas(hoja);
                      verlog.info("evaluar inconsistencias");
                      evaluarInconsistenciasRegistrosAvanceLecturas(evaluacionAvanceLecturas, subirFicheroAvanceLecturas, tbFileExcelPadronLecturas.getIdArchivo());
                      verlog.info("cargar avance de lecturas");
                      cargarAvanceLectura(evaluacionAvanceLecturas, subirFicheroAvanceLecturas, tbFileExcelPadronLecturas, idProvinciaPadronLecturas, idDistritoPadronLecturas);
                      verlog.info("fin");
                  } else {
                      if (dia_actual < diaInicioTomaLecturas) {
                          throw new RuntimeException("NO PUEDE CARGAR AVANCE DE PADR&Oacute;N DE LECTURAS PARA ESTE PERIODO-DISTRITO-CICLO. DEBE CARGARSE DESDE FECHA DE INICIO DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getFecha());
                      } else if (dia_actual > diaFinTomaLecturas) {
                          throw new RuntimeException("NO PUEDE CARGAR AVANCE DE PADR&Oacute;N DE LECTURAS PARA ESTE PERIODO-DISTRITO-CICLO. DEBE CARGARSE ANTES DE FECHA DE FIN DE TOMA DE LECTURAS: " + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getFecha());
                      }
                  }
              } else {
                  throw new RuntimeException("EL CRONOGRAMA PARA ESTE CICLO NO HA SIDO ESTABLECIDO");
              }
          } catch (RuntimeException ex) {
              subirFicheroAvanceLecturas.setArchivoProcesado(Boolean.FALSE);
              subirFicheroAvanceLecturas.setMensajeArchivoProcesado(ex.getMessage());
              archivosAvanceLecturas.liberarMemoriaArchivo(fileName);
          }
      } catch (Exception ex) {
          subirFicheroAvanceLecturas.setMensaje("ERROR: " + ex.getMessage());
          subirFicheroAvanceLecturas.setArchivoProcesado(Boolean.FALSE);
          subirFicheroAvanceLecturas.setSubidaExitosa(Boolean.FALSE);
          archivosAvanceLecturas.liberarMemoriaArchivo(fileName);
      } finally {
          if (libro != null) {
              libro.close();
          }
      }
        
      return subirFicheroAvanceLecturas;
    }
    
    /*FIN Cambiando la forma de subir las lecturas*/
    public synchronized void guardaryReadFicheroSuministroProgramaCortesManual(SubirFicheroSuministroProgramaCortesManual subirFicheroSuministroProgramaCortesManual) {
        verlog.info("guardaryReadFicheroSuministroProgramaCortesManual1");
        if (subirFicheroSuministroProgramaCortesManual == null || subirFicheroSuministroProgramaCortesManual.getNombreNeoFile() == null) {
            verlog.info("guardaryReadFicheroSuministroProgramaCortesManual2");
            eliminarArchivoSuministroProgramaCortesManual(subirFicheroSuministroProgramaCortesManual);            
            return;
        }        
        verificarProcesarFicheroSuministroProgramaCortesManual(subirFicheroSuministroProgramaCortesManual);
    }

    private void eliminarArchivoSuministroProgramaCortesManual(SubirFicheroSuministroProgramaCortesManual subirFicheroSuministroProgramaCortesManual) {
        File file = new File(directorioDestino + subirFicheroSuministroProgramaCortesManual.getNombreNeoFile());
        file.delete();
        subirFicheroSuministroProgramaCortesManual.setMensajeArchivoSubido("ARCHIVO NULO (code D06)");
        subirFicheroSuministroProgramaCortesManual.setSubidaExitosa(Boolean.FALSE);
    }

    private void verificarProcesarFicheroSuministroProgramaCortesManual(SubirFicheroSuministroProgramaCortesManual subirFicheroSuministroProgramaCortesManual) {
        File f = null;
        try {
            f = new File(directorioDestino + subirFicheroSuministroProgramaCortesManual.getNombreNeoFile());
            verlog.info("subirFicheroSuministroProgramaCortesManual.toString() : " + subirFicheroSuministroProgramaCortesManual.toString());
            subirFicheroSuministroProgramaCortesManual.getFileItem().write(f);
            String nombreNeoFile = subirFicheroSuministroProgramaCortesManual.getNombreNeoFile();
            verlog.debug("leerSuministrosArchivoExcelProgramaCortesManual");
            EvaluacionSuministrosProgramaCortes evaluacionSuministrosProgramaCortes = leerSuministrosArchivoExcelProgramaCortesManual(nombreNeoFile);
            verlog.debug("evaluarInconsistenciasSuministrosArchivoExcelProgramaCortesManual");
            evaluarInconsistenciasSuministrosArchivoExcelProgramaCortesManual(evaluacionSuministrosProgramaCortes, subirFicheroSuministroProgramaCortesManual);            
            verlog.debug("cargarAvanceSuministrosArchivoExcelProgramaCortesManual");
            cargarAvanceSuministrosArchivoExcelProgramaCortesManual(evaluacionSuministrosProgramaCortes, subirFicheroSuministroProgramaCortesManual);
        } catch (Exception ex) {
            verlog.warn("verificarProcesarFicheroSuministroProgramaCortesManual-------->" + ex.getMessage(), ex);
            subirFicheroSuministroProgramaCortesManual.setMensajeArchivoSubido("EXCEPCION:" + ex.getMessage());
            subirFicheroSuministroProgramaCortesManual.setSubidaExitosa(Boolean.FALSE);
        } finally {
            if (f != null && f.exists()) {
                f.delete();
            }
        }
    }

    private EvaluacionSuministrosProgramaCortes leerSuministrosArchivoExcelProgramaCortesManual(String nombreNeoFile) throws FileNotFoundException, IOException, BiffException {
        InputStream in = new FileInputStream(directorioDestino + nombreNeoFile);
        Workbook libro = Workbook.getWorkbook(in);
        Sheet hoja = libro.getSheet(0);
        HashSet<Long> hs = new HashSet<Long>();
        ArrayList<Long> suministrosCorrectos = new ArrayList<Long>(1);
        ArrayList<ParseExcelException> suministrosConMalFormato = new ArrayList<ParseExcelException>(1);
        HashMap<String, String> mapNombreColumnas = new HashMap<String, String>();
        int inicioNombreColumnas = 0;
        
        for (int i = 1; i < hoja.getRows(); i++) {
            Long temp = null;
            Cell celdaVerificacion = hoja.getCell(0, i);
            if (!celdaVerificacion.getContents().trim().equalsIgnoreCase("Id. Lect")) {
                for (int j = 0; j < hoja.getColumns(); j++) {
                    Cell celda = hoja.getCell(j, i);
                    try {
                        temp = asignarDatoArchivoSuministrosProgramaCortesManual(celda);
                    } catch (ParseExcelException pee) {
                        suministrosConMalFormato.add(pee);
                    }
                }
                verlog.info("**************SUMINISTRO: "+temp);
                if(temp != null){
                    boolean add = hs.add(temp);
                    if (!add) {
                        int filaDuplicada = celdaVerificacion.getRow() + 1;
                        int columnaDuplicada = celdaVerificacion.getColumn() + 1;
                        String contenidoDuplicado = celdaVerificacion.getContents().trim();
                        ParseExcelException MiParcelException = new ParseExcelException(filaDuplicada, columnaDuplicada, contenidoDuplicado, ParseExcelException.ParseTipo.DUPLICADO);
                        suministrosConMalFormato.add(MiParcelException);
                }   else{
                        suministrosCorrectos.add(temp);
                    }
                }
            }
        }
        for (int i = 0; i < hoja.getColumns(); i++) {
            Cell celdaNombreCol = hoja.getCell(i, inicioNombreColumnas);
            String contents = celdaNombreCol.getContents();
            int columna = celdaNombreCol.getColumn();
            Character caracter = (char) (64 + columna + 1);
            
            if (contents == null || contents.isEmpty()) {
                continue;
            }            
            mapNombreColumnas.put(caracter.toString(), contents);
        }
        EvaluacionSuministrosProgramaCortes evaluacionSuministrosProgramaCortes = new EvaluacionSuministrosProgramaCortes();
        evaluacionSuministrosProgramaCortes.setSuministrosConMalFormato(suministrosConMalFormato);
        evaluacionSuministrosProgramaCortes.setSuministrosCorrectos(suministrosCorrectos);
        evaluacionSuministrosProgramaCortes.setMapNombreColumnas(mapNombreColumnas);
        return evaluacionSuministrosProgramaCortes;
    }

    private void evaluarInconsistenciasSuministrosArchivoExcelProgramaCortesManual(EvaluacionSuministrosProgramaCortes evaluacionSuministrosProgramaCortes, SubirFicheroSuministroProgramaCortesManual subirFicheroSuministroProgramaCortesManual) throws RuntimeException, Exception {
        ArrayList<ParseExcelException> suministrosConMalFormato = evaluacionSuministrosProgramaCortes.getSuministrosConMalFormato();
        ArrayList<Long> suministrosCorrectos = evaluacionSuministrosProgramaCortes.getSuministrosCorrectos();
        HashMap<String, String> mapNombreColumnas = evaluacionSuministrosProgramaCortes.getMapNombreColumnas();
        
        String cadenaSuministrosCorrectos = "";        
        String suministrosMalFormato = "";
                
        for (Long temp : suministrosCorrectos) cadenaSuministrosCorrectos  += temp + ", ";
        verlog.info("SUMINISTROS BUEN FORMATO: " + cadenaSuministrosCorrectos);
                        
        for (ParseExcelException parseExcelException : suministrosConMalFormato) {
            suministrosMalFormato += parseExcelException.getMessage() + ", ";
        }                    
        verlog.info("SUMINISTROS MAL FORMATO: " + suministrosMalFormato);

        if (suministrosConMalFormato.isEmpty() && suministrosCorrectos.isEmpty()) {
            throw new RuntimeException("NO EXISTEN REGISTROS A GUARDAR");
        }
        SuministrosProgramaCortesRechazo suministrosProgramaCortesRechazo = myDelegateCobranza.obtenerAvanceProgramaCortesRechazados(suministrosCorrectos);
        suministrosProgramaCortesRechazo.setParseExcelExceptions(suministrosConMalFormato);
        ArrayList<SuministroProgramaCortesError> suministrosInconsistentes = suministrosProgramaCortesRechazo.getSuministros();
        suministrosProgramaCortesRechazo.setMapaMensajes(suministrosProgramaCortesRechazo.getMapaMensajes());
        suministrosProgramaCortesRechazo.setMapNombreColumnas(mapNombreColumnas);

        if (!suministrosConMalFormato.isEmpty() || !suministrosInconsistentes.isEmpty()) {
            subirFicheroSuministroProgramaCortesManual.setSuministrosProgramaCortesRechazo(suministrosProgramaCortesRechazo);
            String mensaje = "NO SE HA PROCESADO EL ARCHIVO DEBIDO A ";
            String inconsistencias = suministrosInconsistentes.size() + " REGISTRO(S) INCONSISTENTE(S)";
            String malFormato = suministrosConMalFormato.size() + " REGISTRO(S) CON MAL FORMATO";
            if (!suministrosInconsistentes.isEmpty()) {
                mensaje += inconsistencias;
                if (!suministrosConMalFormato.isEmpty()) {
                    mensaje += " Y " + malFormato;
                }
            } else {
                mensaje += malFormato;
            }                        
            throw new RuntimeException(mensaje);
        }
    }
    private void cargarAvanceSuministrosArchivoExcelProgramaCortesManual(EvaluacionSuministrosProgramaCortes evaluacionSuministrosProgramaCortes, SubirFicheroSuministroProgramaCortesManual subirFicheroSuministroProgramaCortesManual) throws Exception {
        ArrayList<Long> suministrosCorrectos = evaluacionSuministrosProgramaCortes.getSuministrosCorrectos();

        try {
            SuministrosAptosProgramaCortesArchivo suministrosAptosProgramaCortesArchivo = myDelegateCobranza.cargarSuministrosAptosProgramaCortesArchivo(suministrosCorrectos);
            if(suministrosAptosProgramaCortesArchivo != null){
                subirFicheroSuministroProgramaCortesManual.setSuministrosAptosProgramaCortesArchivo(suministrosAptosProgramaCortesArchivo);
                subirFicheroSuministroProgramaCortesManual.setArchivoProcesado(Boolean.TRUE);
                subirFicheroSuministroProgramaCortesManual.setMensajeArchivoProcesado("SE PROCES&Oacute; ARCHIVO SATISFACTORIAMENTE");
            }else{
                subirFicheroSuministroProgramaCortesManual.setArchivoProcesado(Boolean.TRUE);
                subirFicheroSuministroProgramaCortesManual.setMensajeArchivoProcesado("NO HAY SUMINISTROS APTOS PARA GENERAR PROGRAMA DE CORTE");
            }

        } catch (Exception re) {
            subirFicheroSuministroProgramaCortesManual.setArchivoProcesado(Boolean.FALSE);
            subirFicheroSuministroProgramaCortesManual.setMensajeArchivoProcesado(re.getMessage());
            throw re;
        }
    }
    private Long asignarDatoArchivoSuministrosProgramaCortesManual(Cell celda) throws ParseExcelException {
        Long numSuministro = null;
        switch (celda.getColumn()) {
            case 0:
                numSuministro = ParseExcel.getContenidoLong(celda);
                break;
        }
        return numSuministro;
    }
    // INICIO SUBIR FICHERO GESTION COBRANZA
    public synchronized void procesarSubidaFicheroSuministroGestionCobranza(SubirFicheroSuministroGestionCobranza subirFicheroSuministroGestionCobranza) {        
        if (subirFicheroSuministroGestionCobranza == null || subirFicheroSuministroGestionCobranza.getNombreNeoFile() == null) {
            eliminaricheroSuministroGestionCobranza(subirFicheroSuministroGestionCobranza);
            return;
        }        
        procesarFicheroSuministroGestionCobranza(subirFicheroSuministroGestionCobranza);
    }

    private void eliminaricheroSuministroGestionCobranza(SubirFicheroSuministroGestionCobranza subirFicheroSuministroGestionCobranza) {
        File file = new File(directorioDestino + subirFicheroSuministroGestionCobranza.getNombreNeoFile());
        file.delete();
        subirFicheroSuministroGestionCobranza.setMensajeArchivoSubido("ARCHIVO NULO (code D07)");
        subirFicheroSuministroGestionCobranza.setFlagSubidaExitosa(Boolean.FALSE);
    }

    private void procesarFicheroSuministroGestionCobranza(SubirFicheroSuministroGestionCobranza subirFicheroSuministroGestionCobranza) {
        File f = null;
        try {
            f = new File(directorioDestino + subirFicheroSuministroGestionCobranza.getNombreNeoFile());
            verlog.info("subirFicheroSuministroGestionCobranza.toString_inicio: " + subirFicheroSuministroGestionCobranza.toString());
            subirFicheroSuministroGestionCobranza.getFileItem().write(f);
            String nombreNeoFile = subirFicheroSuministroGestionCobranza.getNombreNeoFile();
            verlog.debug("leerSuministrosArchivoExcelProgramaCortesManual");
            EvaluacionFicheroSuministroGestionCobranza evaluacionFicheroSuministroGestionCobranza = leerFicheroSuministroGestionCobranza(nombreNeoFile);
            verlog.debug("evaluarInconsistenciasSuministrosArchivoExcelProgramaCortesManual");
            evaluarInconsistenciasFicheroSuministroGestionCobranza(evaluacionFicheroSuministroGestionCobranza, subirFicheroSuministroGestionCobranza);
            verlog.debug("cargarAvanceSuministrosArchivoExcelProgramaCortesManual");
            cargarAvanceFicheroSuministroGestionCobranza(evaluacionFicheroSuministroGestionCobranza, subirFicheroSuministroGestionCobranza);
        } catch (Exception ex) {
            verlog.warn("procesarFicheroSuministroGestionCobranza-------->" + ex.getMessage(), ex);
            //subirFicheroSuministroGestionCobranza.setMensajeArchivoSubido(ex.getMessage());
            subirFicheroSuministroGestionCobranza.setMensajeArchivoProcesado(ex.getMessage());
            subirFicheroSuministroGestionCobranza.setFlagSubidaExitosa(Boolean.FALSE);
            subirFicheroSuministroGestionCobranza.setFlagArchivoProcesado(Boolean.FALSE);
        } finally {
            if (f != null && f.exists()) {
                f.delete();
            }
        }
    }

    private class EvaluacionFicheroSuministroGestionCobranza {

        private ArrayList<Long> suministrosConBuenFormato = null;
        private ArrayList<ParseExcelException> suministrosConMalFormato = null;
        private HashMap<String, String> mapaColumnaNombre = null;

        public EvaluacionFicheroSuministroGestionCobranza() {
        }

        public ArrayList<ParseExcelException> getSuministrosConMalFormato() {
            return suministrosConMalFormato;
        }

        public void setSuministrosConMalFormato(ArrayList<ParseExcelException> suministrosConMalFormato) {
            this.suministrosConMalFormato = suministrosConMalFormato;
        }

        public ArrayList<Long> getSuministrosConBuenFormato() {
            return suministrosConBuenFormato;
        }

        public void setSuministrosConBuenFormato(ArrayList<Long> suministrosCorrectos) {
            this.suministrosConBuenFormato = suministrosCorrectos;
        }

        public HashMap<String, String> getMapaColumnaNombre() {
            return mapaColumnaNombre;
        }

        public void setMapaColumnaNombre(HashMap<String, String> mapaColumnaNombre) {
            this.mapaColumnaNombre = mapaColumnaNombre;
        }
        
    }

    private EvaluacionFicheroSuministroGestionCobranza leerFicheroSuministroGestionCobranza(String nombreNeoFile) throws FileNotFoundException, IOException, BiffException {
        InputStream in = new FileInputStream(directorioDestino + nombreNeoFile);
        Workbook libro = Workbook.getWorkbook(in);
        Sheet hoja = libro.getSheet(0);
        HashSet<Long> hs = new HashSet<Long>();
        ArrayList<Long> suministrosConBuenFormato = new ArrayList<Long>(1);
        ArrayList<ParseExcelException> suministrosConMalFormato = new ArrayList<ParseExcelException>(1);
        HashMap<String, String> mapaColumnaNombre = new HashMap<String, String>();
        int inicioNombreColumnas = 0;        
        for (int i = 1; i < hoja.getRows(); i++) {
            Long temp = null;
            Cell celdaVerificacion = hoja.getCell(0, i);
            
            for (int j = 0; j < hoja.getColumns(); j++) {
                Cell celda = hoja.getCell(j, i);
                try {
                    temp = getNumInscripcionFicheroSuministroGestionCobranza(celda);
                } catch (ParseExcelException pee) {
                    suministrosConMalFormato.add(pee);
                }
            }
            
            if(temp != null){
                boolean add = hs.add(temp);
                if (!add) {
                    int filaDuplicada = celdaVerificacion.getRow() + 1;
                    int columnaDuplicada = celdaVerificacion.getColumn() + 1;
                    String contenidoDuplicado = celdaVerificacion.getContents().trim();
                    ParseExcelException parseExcelException = new ParseExcelException(filaDuplicada, columnaDuplicada, contenidoDuplicado, ParseExcelException.ParseTipo.DUPLICADO);
                    suministrosConMalFormato.add(parseExcelException);
                } else {
                    suministrosConBuenFormato.add(temp);
                }
            }
        }
        //Obtenemos el nombre de las columnas
        for (int i = 0; i < hoja.getColumns(); i++) {            
            Cell celdaCol = hoja.getCell(i, inicioNombreColumnas);
            String contents = celdaCol.getContents();
            if (contents == null || contents.isEmpty()) {
                continue;
            }
            int columna = celdaCol.getColumn();
            Character caracter = (char) (64 + columna + 1);
            mapaColumnaNombre.put(caracter.toString(), contents);
        }
        EvaluacionFicheroSuministroGestionCobranza evaluacionFicheroSuministroGestionCobranza = new EvaluacionFicheroSuministroGestionCobranza();
        evaluacionFicheroSuministroGestionCobranza.setSuministrosConMalFormato(suministrosConMalFormato);
        evaluacionFicheroSuministroGestionCobranza.setSuministrosConBuenFormato(suministrosConBuenFormato);
        evaluacionFicheroSuministroGestionCobranza.setMapaColumnaNombre(mapaColumnaNombre);
        return evaluacionFicheroSuministroGestionCobranza;
    }

    private void evaluarInconsistenciasFicheroSuministroGestionCobranza(EvaluacionFicheroSuministroGestionCobranza evaluacionFicheroSuministroGestionCobranza, SubirFicheroSuministroGestionCobranza subirFicheroSuministroGestionCobranza) throws RuntimeException, Exception {
        ArrayList<ParseExcelException> suministrosConMalFormato = evaluacionFicheroSuministroGestionCobranza.getSuministrosConMalFormato();
        ArrayList<Long> suministrosConBuenFormato = evaluacionFicheroSuministroGestionCobranza.getSuministrosConBuenFormato();
        HashMap<String, String> mapaColumnaNombre = evaluacionFicheroSuministroGestionCobranza.getMapaColumnaNombre();        
        String cadenaSuministrosBuenFormato = "";        
        String cadenaSuministrosMalFormato = "";
        for (Long temp : suministrosConBuenFormato) cadenaSuministrosBuenFormato  += temp + ", ";        
        verlog.info("SUMINISTROS BUEN FORMATO: " + cadenaSuministrosBuenFormato);        
        for (ParseExcelException parseExcelException : suministrosConMalFormato) cadenaSuministrosMalFormato += parseExcelException.getMessage() + ", ";
        verlog.info("SUMINISTROS MAL FORMATO: " + cadenaSuministrosMalFormato);
        if (suministrosConMalFormato.isEmpty() && suministrosConBuenFormato.isEmpty()) throw new RuntimeException("NO EXISTEN REGISTROS A GUARDAR");
               
        //Verificar suministros correctos
        SuministrosRechazados suministrosRechazados = obtenerSuministrosRechazados(suministrosConBuenFormato);
        suministrosRechazados.setListaSuministroRechazadoConMalFormato(suministrosConMalFormato);
        ArrayList<SuministroRechazadoInconsistencia> suministroRechazadoInconsistencia = suministrosRechazados.getListaSuministroRechazadoInconsistencia();               
        suministrosRechazados.setMapaColumnaNombre(mapaColumnaNombre);
        
        for (Map.Entry<String, String> entry : mapaColumnaNombre.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
        }        
        
        if (!suministrosConMalFormato.isEmpty() || !suministroRechazadoInconsistencia.isEmpty()) {
            subirFicheroSuministroGestionCobranza.setSuministrosRechazados(suministrosRechazados);
            String mensaje = "NO SE HA PROCESADO EL ARCHIVO DEBIDO A ";
            String inconsistencias = suministroRechazadoInconsistencia.size() + " REGISTRO(S) INCONSISTENTE(S)";
            String malFormato = suministrosConMalFormato.size() + " REGISTRO(S) CON MAL FORMATO";
            if (!suministrosConMalFormato.isEmpty()) {
                mensaje += malFormato;
                if (!suministroRechazadoInconsistencia.isEmpty()) mensaje += " Y " + inconsistencias;                
            } else {
                mensaje += inconsistencias;
            }
            verlog.info("subirFicheroSuministroGestionCobranza.toString_medio: " + subirFicheroSuministroGestionCobranza.toString());
            throw new RuntimeException(mensaje);
        }
    }

    private void cargarAvanceFicheroSuministroGestionCobranza(EvaluacionFicheroSuministroGestionCobranza evaluacionSuministroGestionCobranza, SubirFicheroSuministroGestionCobranza subirFicheroSuministroGestionCobranza) throws Exception {
        
        ArrayList<Long> suministrosCorrectos = evaluacionSuministroGestionCobranza.getSuministrosConBuenFormato();

        try {
            SuministrosAceptados suministrosAceptados = cargarSuministrosAceptados(suministrosCorrectos);
            if (suministrosAceptados != null) {
                subirFicheroSuministroGestionCobranza.setSuministrosAceptados(suministrosAceptados);                
                subirFicheroSuministroGestionCobranza.setMensajeArchivoProcesado("SE PROCES&Oacute; ARCHIVO SATISFACTORIAMENTE");
            } else subirFicheroSuministroGestionCobranza.setMensajeArchivoProcesado("NO HAY SUMINISTROS APTOS PARA GENERAR PROGRAMA DE CORTE");            
            
            subirFicheroSuministroGestionCobranza.setFlagArchivoProcesado(Boolean.TRUE);

        } catch (Exception re) {
            subirFicheroSuministroGestionCobranza.setFlagArchivoProcesado(Boolean.FALSE);
            subirFicheroSuministroGestionCobranza.setMensajeArchivoProcesado(re.getMessage());
            throw re;
        }
    }

    private Long getNumInscripcionFicheroSuministroGestionCobranza(Cell celda) throws ParseExcelException {
        Long numInscripcion = null;
        switch (celda.getColumn()) {
            case 0:
                numInscripcion = ParseExcel.getContenidoLong(celda);
                break;
        }
        return numInscripcion;
    }
        
    public SuministrosRechazados obtenerSuministrosRechazados(List<Long> suministrosConBuenFormato) throws Exception {
        Session s = null;
        SuministrosRechazados suministrosRechazados = new SuministrosRechazados();        
        ArrayList<SuministroRechazadoInconsistencia> listaSuministroRechazadoInconsistencia = new ArrayList<SuministroRechazadoInconsistencia>();
        try {
            s = Sesion.getSesionComercial();
            for (Long numSuministro : suministrosConBuenFormato) {
                try {
                    evaluarSuministrosConBuenFormato(numSuministro, s);
                } catch (ExceptionSuministroRechazado esr) {
                    SuministroRechazadoInconsistencia suministroRechazadoInconsistencia = new SuministroRechazadoInconsistencia(numSuministro, esr.getErrorSuministro().ordinal());
                    listaSuministroRechazadoInconsistencia.add(suministroRechazadoInconsistencia);
                }
            }
            suministrosRechazados.setListaSuministroRechazadoInconsistencia(listaSuministroRechazadoInconsistencia);
            
            if (!listaSuministroRechazadoInconsistencia.isEmpty()) {
                ExceptionSuministroRechazado.ErrorSuministro[] values = ExceptionSuministroRechazado.ErrorSuministro.values();
                ArrayList<String> mensajesErrorSuministroRechazado = new ArrayList<String>();
                
                for (ExceptionSuministroRechazado.ErrorSuministro error : values) {
                    mensajesErrorSuministroRechazado.add(error.getDescripcion());
                }
                suministrosRechazados.setListaMensajesErrorSuministroRechazado(mensajesErrorSuministroRechazado);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return suministrosRechazados;
    }
    
    private void evaluarSuministrosConBuenFormato(Long numSuministro, Session s) throws ExceptionSuministroProgramaCortesArchivo,Exception {
        TbSuministro tbSuministro = (TbSuministro) s.get(TbSuministro.class, numSuministro);        
        if (tbSuministro == null) throw new ExceptionSuministroRechazado(ExceptionSuministroRechazado.ErrorSuministro.SUMINISTRO_NO_ENCONTRADO);        
        if (!tbSuministro.getHabilitado()) throw new ExceptionSuministroRechazado(ExceptionSuministroRechazado.ErrorSuministro.SUMINISTRO_ANULADO);       
        try{
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
        }catch (ExceptionUsuario eu){
            throw new ExceptionSuministroRechazado(ExceptionSuministroRechazado.ErrorSuministro.USUARIO_NO_TIENE_ALCANCE_SUMINISTRO);
        }                
    }
        
    public SuministrosAceptados cargarSuministrosAceptados(List<Long> suministrosCorrectos) {
        
        SuministrosAceptados suministrosAceptados = new SuministrosAceptados();
        ArrayList<TO_SuministroDatos> listaTOSuministroDatos= new ArrayList<TO_SuministroDatos>(1);
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            for(Long numInscripcion : suministrosCorrectos){
                TbSuministro tbSuministro = (TbSuministro) s.get(TbSuministro.class, numInscripcion);
                if(tbSuministro!=null) {
                    TO_SuministroDatos to_SuministroDatos = new TO_SuministroDatos();
                    to_SuministroDatos.setNumInscripcion(numInscripcion);
                    String codCat = Funciones.generarCodigoCatastral(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getIdSector(), tbSuministro.getIdManzana(), tbSuministro.getLote(), tbSuministro.getSublote());
                    to_SuministroDatos.setCodigoCatastral(codCat);
                    to_SuministroDatos.setNombreCliente(tbSuministro.getNombreTitularSuministro());
                    to_SuministroDatos.setDireccionPredio(tbSuministro.getDireccionPredio());
                    listaTOSuministroDatos.add(to_SuministroDatos);
                }                
            }
            
        }finally{
            Sesion.cerrarSession(s);
        }
        suministrosAceptados.setListaTOSuministroDatos(listaTOSuministroDatos);
        
        return suministrosAceptados;
    }
    
    // FIN SUBIR FICHERO GESTION COBRANZA
    public synchronized void guardaryReadFicheroSuministroCargaTrabajoOperadorManual(SubirFicheroSuministroCargaTrabajoOperadorManual subirFicheroSuministroCargaTrabajoOperadorManual) {
        verlog.info("guardaryReadFicheroSuministroCargaTrabajoOperadorManual");
        if (subirFicheroSuministroCargaTrabajoOperadorManual == null || subirFicheroSuministroCargaTrabajoOperadorManual.getNombreNeoFile() == null) {
            verlog.info("guardaryReadFicheroSuministroCargaTrabajoOperadorManual2");
            eliminarArchivoSuministroCargaTrabajoOperadorManual(subirFicheroSuministroCargaTrabajoOperadorManual);            
            return;
        }        
        verificarProcesarFicheroSuministroCargaTrabajoOperadorManual(subirFicheroSuministroCargaTrabajoOperadorManual);
    }
    
    private void eliminarArchivoSuministroCargaTrabajoOperadorManual(SubirFicheroSuministroCargaTrabajoOperadorManual subirFicheroSuministroCargaTrabajoOperadorManual) {
        File file = new File(directorioDestino + subirFicheroSuministroCargaTrabajoOperadorManual.getNombreNeoFile());
        file.delete();
        subirFicheroSuministroCargaTrabajoOperadorManual.setMensajeArchivoSubido("ARCHIVO NULO (code D08)");
        subirFicheroSuministroCargaTrabajoOperadorManual.setSubidaExitosa(Boolean.FALSE);
    }
    
    private void verificarProcesarFicheroSuministroCargaTrabajoOperadorManual(SubirFicheroSuministroCargaTrabajoOperadorManual subirFicheroSuministroCargaTrabajoOperadorManual) {
        File f = null;
        try {
            f = new File(directorioDestino + subirFicheroSuministroCargaTrabajoOperadorManual.getNombreNeoFile());
            verlog.info("subirFicheroSuministroCargaTrabajoOperadorManual.toString() : " + subirFicheroSuministroCargaTrabajoOperadorManual.toString());
            subirFicheroSuministroCargaTrabajoOperadorManual.getFileItem().write(f);
            String nombreNeoFile = subirFicheroSuministroCargaTrabajoOperadorManual.getNombreNeoFile();
            verlog.debug("leerSuministrosArchivoExcelProgramaCortesManual");
            EvaluacionSuministrosCargaTrabajoOperador evaluacionSuministrosCargaTrabajoOperador = leerSuministrosArchivoExcelCargaTrabajoOperadorManual(nombreNeoFile);
            verlog.debug("evaluarInconsistenciasSuministrosArchivoExcelProgramaCortesManual");
            evaluarInconsistenciasSuministrosArchivoExcelCargaTrabajoOperadorManual(evaluacionSuministrosCargaTrabajoOperador, subirFicheroSuministroCargaTrabajoOperadorManual);            
            verlog.debug("cargarAvanceSuministrosArchivoExcelProgramaCortesManual");
            cargarAvanceSuministrosArchivoExcelCargaTrabajoOperadorManual(evaluacionSuministrosCargaTrabajoOperador, subirFicheroSuministroCargaTrabajoOperadorManual);
        } catch (Exception ex) {
            verlog.warn("verificarProcesarFicheroSuministroCargaTrabajoOperadorManual-------->" + ex.getMessage(), ex);
            subirFicheroSuministroCargaTrabajoOperadorManual.setMensajeArchivoSubido("EXCEPCION:" + ex.getMessage());
            subirFicheroSuministroCargaTrabajoOperadorManual.setSubidaExitosa(Boolean.FALSE);
        } finally {
            if (f != null && f.exists()) {
                f.delete();
            }
        }
    }
    
    private EvaluacionSuministrosCargaTrabajoOperador leerSuministrosArchivoExcelCargaTrabajoOperadorManual(String nombreNeoFile) throws FileNotFoundException, IOException, BiffException {
        InputStream in = new FileInputStream(directorioDestino + nombreNeoFile);
        Workbook libro = Workbook.getWorkbook(in);
        Sheet hoja = libro.getSheet(0);
        HashSet<Long> hs = new HashSet<Long>();
        ArrayList<Long> suministrosCorrectos = new ArrayList<Long>(1);
        ArrayList<ParseExcelException> suministrosConMalFormato = new ArrayList<ParseExcelException>(1);
        HashMap<String, String> mapNombreColumnas = new HashMap<String, String>();
        int inicioNombreColumnas = 0;
        
        for (int i = 1; i < hoja.getRows(); i++) {
            Long temp = null;
            Cell celdaVerificacion = hoja.getCell(0, i);
            if (!celdaVerificacion.getContents().trim().equalsIgnoreCase("Id. Lect")) {
                for (int j = 0; j < hoja.getColumns(); j++) {
                    Cell celda = hoja.getCell(j, i);
                    try {
                        temp = asignarDatoArchivoSuministrosCargaTrabajoOperador(celda);
                    } catch (ParseExcelException pee) {
                        suministrosConMalFormato.add(pee);
                    }
                }
                verlog.info("**************SUMINISTRO: "+temp);
                if(temp != null){
                    boolean add = hs.add(temp);
                    if (!add) {
                        int filaDuplicada = celdaVerificacion.getRow() + 1;
                        int columnaDuplicada = celdaVerificacion.getColumn() + 1;
                        String contenidoDuplicado = celdaVerificacion.getContents().trim();
                        ParseExcelException MiParcelException = new ParseExcelException(filaDuplicada, columnaDuplicada, contenidoDuplicado, ParseExcelException.ParseTipo.DUPLICADO);
                        suministrosConMalFormato.add(MiParcelException);
                }   else{
                        suministrosCorrectos.add(temp);
                    }
                }
            }
        }
        
        for (int i = 0; i < hoja.getColumns(); i++) {
            Cell celdaNombreCol = hoja.getCell(i, inicioNombreColumnas);
            String contents = celdaNombreCol.getContents();
            int columna = celdaNombreCol.getColumn();
            Character caracter = (char) (64 + columna + 1);
            
            if (contents == null || contents.isEmpty()) {
                continue;
            }            
            mapNombreColumnas.put(caracter.toString(), contents);
        }
        
        EvaluacionSuministrosCargaTrabajoOperador evaluacionSuministrosCargaTrabajoOperador = new EvaluacionSuministrosCargaTrabajoOperador();
        evaluacionSuministrosCargaTrabajoOperador.setSuministrosConMalFormato(suministrosConMalFormato);
        evaluacionSuministrosCargaTrabajoOperador.setSuministrosCorrectos(suministrosCorrectos);
        evaluacionSuministrosCargaTrabajoOperador.setMapNombreColumnas(mapNombreColumnas);
        return evaluacionSuministrosCargaTrabajoOperador;
    }
    
    private Long asignarDatoArchivoSuministrosCargaTrabajoOperador(Cell celda) throws ParseExcelException {
        Long numSuministro = null;
        switch (celda.getColumn()) {
            case 0:
                numSuministro = ParseExcel.getContenidoLong(celda);
                break;
        }
        return numSuministro;
    }
    
    private void evaluarInconsistenciasSuministrosArchivoExcelCargaTrabajoOperadorManual(EvaluacionSuministrosCargaTrabajoOperador evaluacionSuministrosCargaTrabajoOperador, SubirFicheroSuministroCargaTrabajoOperadorManual subirFicheroSuministroCargaTrabajoOperadorManual) throws RuntimeException, Exception {
        ArrayList<ParseExcelException> suministrosConMalFormato = evaluacionSuministrosCargaTrabajoOperador.getSuministrosConMalFormato();
        ArrayList<Long> suministrosCorrectos = evaluacionSuministrosCargaTrabajoOperador.getSuministrosCorrectos();
        HashMap<String, String> mapNombreColumnas = evaluacionSuministrosCargaTrabajoOperador.getMapNombreColumnas();
        
        String cadenaSuministrosCorrectos = "";        
        String suministrosMalFormato = "";
                
        for (Long temp : suministrosCorrectos) cadenaSuministrosCorrectos  += temp + ", ";
        verlog.info("SUMINISTROS BUEN FORMATO: " + cadenaSuministrosCorrectos);
                        
        for (ParseExcelException parseExcelException : suministrosConMalFormato) {
            suministrosMalFormato += parseExcelException.getMessage() + ", ";
        }                    
        verlog.info("SUMINISTROS MAL FORMATO: " + suministrosMalFormato);

        if (suministrosConMalFormato.isEmpty() && suministrosCorrectos.isEmpty()) {
            throw new RuntimeException("NO EXISTEN REGISTROS A GUARDAR");
        }
        SuministrosCargaTrabajoOperadorRechazo suministrosCargaTrabajoOperadorRechazo = myDelegateCobranza.obtenerAvanceCargaTrabajoOperadorRechazados(suministrosCorrectos);
        suministrosCargaTrabajoOperadorRechazo.setParseExcelExceptions(suministrosConMalFormato);
        ArrayList<SuministrosCargaTrabajoOperadorError> suministrosInconsistentes = suministrosCargaTrabajoOperadorRechazo.getSuministros();
        suministrosCargaTrabajoOperadorRechazo.setMapaMensajes(suministrosCargaTrabajoOperadorRechazo.getMapaMensajes());
        suministrosCargaTrabajoOperadorRechazo.setMapNombreColumnas(mapNombreColumnas);

        if (!suministrosConMalFormato.isEmpty() || !suministrosInconsistentes.isEmpty()) {
            subirFicheroSuministroCargaTrabajoOperadorManual.setSuministrosCargaTrabajoOperadorRechazo(suministrosCargaTrabajoOperadorRechazo);
            String mensaje = "NO SE HA PROCESADO EL ARCHIVO DEBIDO A ";
            String inconsistencias = suministrosInconsistentes.size() + " REGISTRO(S) INCONSISTENTE(S)";
            String malFormato = suministrosConMalFormato.size() + " REGISTRO(S) CON MAL FORMATO";
            if (!suministrosInconsistentes.isEmpty()) {
                mensaje += inconsistencias;
                if (!suministrosConMalFormato.isEmpty()) {
                    mensaje += " Y " + malFormato;
                }
            } else {
                mensaje += malFormato;
            }                        
            throw new RuntimeException(mensaje);
        }
    }
    
    private void cargarAvanceSuministrosArchivoExcelCargaTrabajoOperadorManual(EvaluacionSuministrosCargaTrabajoOperador evaluacionSuministrosCargaTrabajoOperador, SubirFicheroSuministroCargaTrabajoOperadorManual subirFicheroSuministroCargaTrabajoOperadorManual) throws Exception {
        ArrayList<Long> suministrosCorrectos = evaluacionSuministrosCargaTrabajoOperador.getSuministrosCorrectos();

        try {
            SuministrosAptosCargaTrabajoOperadorArchivo suministrosAptosCargaTrabajoOperadorArchivo = myDelegateCobranza.cargarSuministrosAptosCargaTrabajoOperadorArchivo(suministrosCorrectos);
            if(suministrosAptosCargaTrabajoOperadorArchivo != null){
                subirFicheroSuministroCargaTrabajoOperadorManual.setSuministrosAptosCargaTrabajoOperadorArchivo(suministrosAptosCargaTrabajoOperadorArchivo);
                subirFicheroSuministroCargaTrabajoOperadorManual.setArchivoProcesado(Boolean.TRUE);
                subirFicheroSuministroCargaTrabajoOperadorManual.setMensajeArchivoProcesado("SE PROCES&Oacute; ARCHIVO SATISFACTORIAMENTE");
            }else{
                subirFicheroSuministroCargaTrabajoOperadorManual.setArchivoProcesado(Boolean.TRUE);
                subirFicheroSuministroCargaTrabajoOperadorManual.setMensajeArchivoProcesado("NO HAY SUMINISTROS APTOS PARA GENERAR PROGRAMA DE CORTE");
            }
        } catch (Exception re) {
            subirFicheroSuministroCargaTrabajoOperadorManual.setArchivoProcesado(Boolean.FALSE);
            subirFicheroSuministroCargaTrabajoOperadorManual.setMensajeArchivoProcesado(re.getMessage());
            throw re;
        }
    }
}