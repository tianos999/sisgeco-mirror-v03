/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.bancos;

import java.math.BigDecimal;
import pojo.RegistroBanco;

/**
 *
 * @author cpulachev8
 */
public interface ExportadorBancos {
    
    public String getNombreArchivo();
    
    public String generarCabeceraArchivo(long cantRegistros, BigDecimal totalEnvio);
    
    public String generarDetalleArchivo(RegistroBanco regBco);
    
    public String generarPieArchivo(long cantRegistros, BigDecimal totalEnvio);
}
