/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.business;

import cas.dao.ConsultaCASDAOLocal;
import comercial.entity.TbClienteImpedimento;
import comercial.entity.TbResultados;
import comercial.entity.TbSuministro;
import comercial.entity.TbTipoAccion;
import comercial.entity.TbTipoClasificacionAccionArea;
import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import java.io.InputStream;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import pojo.LevantarImpedimentos;
import pojo.TableBeanBinding_ImpedimentosPermanentesSuministro;
import to.TO_ImpedimentosSuministro;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import org.springframework.beans.factory.annotation.Autowired;
import seguridad.servicios.ServicioUsuario;
import java.util.ArrayList;
import org.apache.poi.ss.usermodel.CellValue;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.FormulaEvaluator;

/**
 *
 * @author JACOSTA
 */
@Service
public class ConsultaCASBusiness implements ConsultaCASBusinessLocal {

    
    private ConsultaCASDAOLocal consultaCASDAOLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    
    public ConsultaCASDAOLocal getConsultaCASDAOLocal() {
        return consultaCASDAOLocal;
    }

    public void setConsultaCASDAOLocal(ConsultaCASDAOLocal consultaCASDAOLocal) {
        this.consultaCASDAOLocal = consultaCASDAOLocal;
    }
    
    @Override
    public boolean verificarExisteAccion(Long numInscri, int cod_tipo_accion) throws Exception {
        Session s = null;
        Boolean existeAccion = Boolean.FALSE;
        try{
            s = Sesion.getSesionComercial();
            existeAccion = this.consultaCASDAOLocal.verificarExisteAccion(s, numInscri, cod_tipo_accion);
        }finally{
            Sesion.cerrarSession(s);
        }
        return existeAccion;
    }

    @Override
    public TbTipoClasificacionAccionArea getTipoAccionBySistemaIndividuales(int codSistema, int codTipoAccion) throws Exception {
        Session s = null;
        TbTipoClasificacionAccionArea clasificacionAccionArea = null;
        try {
            s = Sesion.getSesionComercial();
            clasificacionAccionArea = this.consultaCASDAOLocal.getTipoAccionBySistemaIndividuales(s, codSistema, codTipoAccion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return clasificacionAccionArea;
    }

    @Override
    public List<TbTipoClasificacionAccionArea> getTipoAccionBySistemaIndividuales(int codSistema) throws Exception {
        Session s = null;
        List<TbTipoClasificacionAccionArea> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.consultaCASDAOLocal.getTipoAccionBySistemaIndividuales(s, codSistema);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbTipoClasificacionAccionArea> getTipoAccionNotificacionesBySistema(int codSistema) throws Exception {
        Session s = null;
        List<TbTipoClasificacionAccionArea> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.consultaCASDAOLocal.getTipoAccionNotificacionesBySistema(s, codSistema);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public Integer getNumRegistrosAccionesBySistemaFechaRegistro(int codSistema, String fechaRegistro) throws Exception {
        return this.consultaCASDAOLocal.getNumRegistrosAccionesBySistemaFechaRegistro(codSistema, fechaRegistro);
    }

    @Override
    public List<String> getTiposClasificacionAccion() throws Exception {
        Session s = null;
        List<String> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.consultaCASDAOLocal.getTiposClasificacionAccion(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbTipoClasificacionAccionArea> getTipoAccionBySistema(int codSistema) throws Exception {
        List<TbTipoClasificacionAccionArea> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.consultaCASDAOLocal.getTipoAccionBySistema(s, codSistema);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    @Override
    public List<TbTipoAccion> getListaTipoAccion() throws Exception{
        List<TbTipoAccion> lista = null;
        Session s = null;
        try{
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("TbTipoAccion.findAll").list();
        }finally{
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public TbResultados getTbResultados(Long idAccion) throws Exception {
        TbResultados tbResultados = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbResultados = s.createNamedQuery("TbResultados.findByIdAccion", TbResultados.class)
                .setParameter("idAccion", idAccion).uniqueResult();
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbResultados;
    }
    
    @Override
    public List<TableBeanBinding_ImpedimentosPermanentesSuministro> getListaImpedimentosPermanentesSuministro(Long numInscripcion) throws Exception {
        Session s = null;
        List<TableBeanBinding_ImpedimentosPermanentesSuministro> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaCASDAOLocal.getListaImpedimentosPermanentesSuministro(s, numInscripcion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public TO_ImpedimentosSuministro obtenerImpedimentosSuministroTO(Long numInscripcion) throws Exception{
        TO_ImpedimentosSuministro tO_ImpedimentosSuministro= null;
        Session s = null;
        List<TableBeanBinding_ImpedimentosPermanentesSuministro> listaImpedimentosPermanentes = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = s.createNamedQuery(
                "TbSuministro.findByNumInscripcion", TbSuministro.class).setParameter("numInscripcion", numInscripcion).uniqueResult();
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO EXISTE");
            }
            listaImpedimentosPermanentes = consultaCASDAOLocal.getListaImpedimentosPermanentesSuministro(s, numInscripcion);
            tO_ImpedimentosSuministro = generarObjetoImpedimentosSuministroTO(tbSuministro, listaImpedimentosPermanentes);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_ImpedimentosSuministro;
    }
    
    @Override
    public void levantarImpedimentoPermanenteSuministro(Long idCorrClienteImpedimento, Date fechaLevantamiento, String observacionLevantamiento, String dniUsuario)throws Exception{
        Session s = null;
        TbClienteImpedimento tbClienteImpedimento = null;
        try {
            s = Sesion.getSesionComercial();
            tbClienteImpedimento = s.createNamedQuery(
                    "TbClienteImpedimento.findByIdCorrClienteImpedimento", TbClienteImpedimento.class)
                .setParameter("idCorrClienteImpedimento", idCorrClienteImpedimento).uniqueResult();
            if (tbClienteImpedimento == null) throw new ExceptionComercial("IMPEDIMENTO PERMANENTE NO ENCONTRADO");            
            Date now = Calendar.getInstance().getTime();
            tbClienteImpedimento.setObservacionSubsanacion(observacionLevantamiento);
            tbClienteImpedimento.setFechaSubsanacion(fechaLevantamiento);
            tbClienteImpedimento.setSubsanado(Boolean.TRUE);
            tbClienteImpedimento.setDniUsuarioSubsanacion(dniUsuario);
            tbClienteImpedimento.setFechaActualizacionImpedimento(now);
            s.merge(tbClienteImpedimento);
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    private TO_ImpedimentosSuministro generarObjetoImpedimentosSuministroTO(TbSuministro tbSuministro,List<TableBeanBinding_ImpedimentosPermanentesSuministro> listaImpedimentosPermanentes){
        TO_ImpedimentosSuministro tO_ImpedimentosSuministro= new TO_ImpedimentosSuministro();
        tO_ImpedimentosSuministro.setDireccionPredio(tbSuministro.getDireccionPredio());
        tO_ImpedimentosSuministro.setNombreCliente(tbSuministro.getNombreTitularSuministro());
        tO_ImpedimentosSuministro.setNumInscripcion(tbSuministro.getNumInscripcion());
        tO_ImpedimentosSuministro.setHabilitado(tbSuministro.getHabilitado());
        tO_ImpedimentosSuministro.setListaImpedimentosPermanentes(listaImpedimentosPermanentes);
        return tO_ImpedimentosSuministro;
    }
    
    @Override
    public Object[] levantarImpedimentosMasivo(int idProvincia, MultipartFile archivo) throws Exception{                
        Integer codigo = 0; // 1: lista con onbservaciones, 2: lista sin observaciones
        List<LevantarImpedimentos> lista = null;
        Transaction transaction = null;  
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();                        
                                   
            StringBuilder csvData = new StringBuilder();
            InputStream inputStream = archivo.getInputStream();
            Workbook workbook = new XSSFWorkbook(inputStream);            
            
            Sheet sheet = workbook.getSheetAt(0);
            System.out.println("sheet.getPhysicalNumberOfRows(): " + sheet.getPhysicalNumberOfRows());
            for (int j = 1; j < sheet.getPhysicalNumberOfRows(); j++) {                                        
                Row row = sheet.getRow(j);                
                Long numInscripcion = 0L; String fechaSubsanacion = "", observacion = "";
                System.out.println("row.getPhysicalNumberOfCells(): " + row.getPhysicalNumberOfCells());
                for (int k = 0; k < row.getPhysicalNumberOfCells(); k++) {
                    System.out.println("k: " + k);
                    Cell cell = row.getCell(k);                        
                    switch (k) {
                        case 0: 
                            numInscripcion = (long)((int) Math.round(cell.getNumericCellValue())); 
                            break; 
                        case 1:                             
                            fechaSubsanacion = getCellValueAsString(cell);
                            break;
                        case 2: 
                            observacion = cell.getStringCellValue(); 
                            break;
                        default:throw new Exception("NÚMERO DE CELDA NO ESPERADA");
                    }                        
                }
                csvData.append(numInscripcion.toString()).append(",").append(fechaSubsanacion).append(",").append(observacion).append(";");
            }
            String idUsuarioRegistro = servicioUsuario.getDniUsuario();
            System.out.println("csvData: " + csvData); 
            String resultado = s.createNativeQuery("SELECT * FROM sp_levantar_impedimentos_masivo(?,?,?)", String.class)
                    .setParameter(0, idProvincia)
                    .setParameter(1, csvData.substring(0, csvData.length() - 1))
                    .setParameter(2,idUsuarioRegistro)
                    .uniqueResult();
            lista = new ArrayList<>();
            if (!resultado.isEmpty()){
                String [] arrayListaConCodigo = resultado.split("\\|");                
                codigo = Integer.parseInt(arrayListaConCodigo[0]);                                
                
                if(codigo == 1){
                    System.out.println("LISTA_SUMINISTROS_OBSERVADOS");
                    System.out.println("arrayListaConCodigo: " + arrayListaConCodigo);
                    String [] arraySuministrosObservados = arrayListaConCodigo[1].split(";");                    
                    for (String arraySuministroObservado : arraySuministrosObservados) {
                        String [] suministrosObservado = arraySuministroObservado.split(",");
                        lista.add(new LevantarImpedimentos(Long.parseLong(suministrosObservado[0]), suministrosObservado[1], suministrosObservado[2], suministrosObservado[3])); 
                    }
                }   
                else if(codigo == 2){
                    System.out.println("LISTA_SUMINISTROS_REGISTRADOS");
                    String [] arraySuministrosRegistrados = arrayListaConCodigo[1].split(";");
                    for (String arraySuministroRegistrado : arraySuministrosRegistrados) {
                        String [] suministrosObservado = arraySuministroRegistrado.split(",");
                        lista.add(new LevantarImpedimentos(Long.parseLong(suministrosObservado[0]), suministrosObservado[1], suministrosObservado[2]));
                    } 
                }                
            }
            System.out.println("lista.size(): " + lista.size());
            
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return new Object[] {codigo, lista};
    }
    
    private static String getCellValueAsString(Cell cell) {
        switch (cell.getCellType()) {
            case Cell.CELL_TYPE_STRING:
                System.out.println("CELL_TYPE_STRING");
                return cell.getStringCellValue();
            case Cell.CELL_TYPE_NUMERIC:
                System.out.println("CELL_TYPE_NUMERIC");
                if (DateUtil.isCellDateFormatted(cell)) {
                    // Si la celda es una fecha, convierte a String en el formato deseado
                    return cell.getDateCellValue().toString();
                } else {
                    // Si es numerico, convierte a String sin notacion cientifica
                    return String.valueOf((long) cell.getNumericCellValue());
                }
            case Cell.CELL_TYPE_BOOLEAN:
                System.out.println("CELL_TYPE_BOOLEAN");
                return String.valueOf(cell.getBooleanCellValue());
            case Cell.CELL_TYPE_FORMULA:
                System.out.println("CELL_TYPE_FORMULA");
                // Evaluar la formula y obtener el valor como texto
                FormulaEvaluator evaluator = cell.getSheet().getWorkbook().getCreationHelper().createFormulaEvaluator();
                CellValue cellValue = evaluator.evaluate(cell);
                switch (cellValue.getCellType()) {
                    case Cell.CELL_TYPE_STRING:
                        return cellValue.getStringValue();
                    case Cell.CELL_TYPE_NUMERIC:
                        return String.valueOf((long) cellValue.getNumberValue());
                    case Cell.CELL_TYPE_BOOLEAN:
                        return String.valueOf(cellValue.getBooleanValue());
                    default:
                        return "";
                }
            case Cell.CELL_TYPE_BLANK:
                return "";
            default:
                return "";
        }
    }
        

}
