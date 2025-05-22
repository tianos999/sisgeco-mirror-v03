/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.bancos;

import comercial.entity.TbPlanillaBancos;
import comercial.helper.Parametro;
import recaudacion.bancos.modelo.archivos.ArchivoInterpretado;

/**
 *
 * @author Cmop
 */
public interface MetodosImportacion<T> {

    /**
     * Metodo para importar el archivo dada un ruta
     *
     * @param archivo Ruta al archivo
     * @throws Exception
     * @return Un objeto con toda la informacion del archivo de origen
     */
    public Object ImportarArchivo(String archivo) throws Exception;

    /**
     * Metodo para extraer los datos de una linea
     *
     * @param linea
     * @return
     * @throws Exception
     */
    public Object leerLinea(String linea) throws Exception;

    /**
     * Metodo para leer la primera Linea que contiene la cuenta de la EPS
     *
     * @param linea
     * @return
     * @throws Exception
     */
    public Object leerPrimeraLinea(String linea) throws Exception;
    
    /**
     * Metodo para leer el archivo subido y determinar recibos por pagar, recibos pagos doble, recibos observados
     *
     * @param entidadFinanciera
     * @param planilla
     * @param archivoInterpretado
     * @param idUsuario
     * @return TbPlanillaBancos
     * @throws Exception
     */
    public TbPlanillaBancos obtenerTbPlanillaBanco(Parametro entidadFinanciera, String planilla, ArchivoInterpretado<T> archivoInterpretado, String idUsuario) throws Exception;    
}
