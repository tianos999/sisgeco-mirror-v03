/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;

/**
 *
 * @author pjatoche
 */
public class ImporteIGVMontoTotal {

    private BigDecimal IGV;
    private BigDecimal montoIGV;
    private BigDecimal montoBruto;
    private BigDecimal montoTotal;
    private BigDecimal montoTotalPago;
    private BigDecimal redondeo;

    private ImporteIGVMontoTotal(BigDecimal IGV) {
        this.IGV = IGV;
        this.montoIGV = this.montoBruto = this.montoTotal = this.montoTotalPago = this.redondeo = BigDecimal.ZERO;
    }
    
    /**
     * calcula Montos para la vta de agua
     * @param importeDetalle
     * @param IGV
     * @return 
     */
    public static ImporteIGVMontoTotal calcularMontos(ImporteDetalle importeDetalle, BigDecimal IGV) {
        if (importeDetalle == null) {
            throw new NullPointerException("IMPORTE DETALLE NULO, NO SE PUEDEN CALCULAR MONTOS");
        }
        if (IGV == null) {
            throw new NullPointerException("IGV NULO, NO SE PUEDEN CALCULAR MONTOS");
        }
        ImporteIGVMontoTotal iigvmt = new ImporteIGVMontoTotal(IGV);

        BigDecimal importeImponible = BigDecimal.ZERO;
        BigDecimal importeNoImponible = BigDecimal.ZERO;

        if (importeDetalle.isImponible()) {
            importeImponible = importeImponible.add(importeDetalle.getPrecioUnitario().multiply(BigDecimal.valueOf(importeDetalle.getCantidad())));
        } else {
            importeNoImponible = importeNoImponible.add(importeDetalle.getPrecioUnitario().multiply(BigDecimal.valueOf(importeDetalle.getCantidad())));
        }

//        System.out.println("Importe imponible "+importeImponible);
//        System.out.println("IGV "+iigvmt.IGV);
        iigvmt.montoBruto = importeImponible;
        iigvmt.montoIGV = helper.Funciones.productoIGV(importeImponible, iigvmt.IGV);
//        System.out.println("monto igv " + iigvmt.montoIGV);
        //iigvmt.montoTotal = iigvmt.montoBruto.multiply(iigvmt.IGV.add(BigDecimal.ONE)).setScale(2, RoundingMode.HALF_EVEN);        
        iigvmt.montoBruto = iigvmt.montoBruto.add(importeNoImponible);
//        System.out.println("monto bruto " + iigvmt.montoBruto);
        iigvmt.montoTotal = iigvmt.montoBruto.add(iigvmt.montoIGV);
//        System.out.println("monto total " + iigvmt.montoTotal);
        iigvmt.montoTotalPago = helper.Funciones.redondeaMonto(iigvmt.montoTotal);
//        System.out.println("monto total pago " + iigvmt.montoTotalPago);
        iigvmt.redondeo = iigvmt.montoTotalPago.subtract(iigvmt.montoTotal);
//        System.out.println("redondeo " + iigvmt.redondeo);
        return iigvmt;
    }
    
    /**
     * calcula montos para cualquier colateral excepto vta de H2O
     * @param listaImporteDetalles
     * @param IGV
     * @return 
     */
    public static ImporteIGVMontoTotal calcularMontos(ArrayList<ImporteDetalle> listaImporteDetalles, BigDecimal IGV) {
        if (listaImporteDetalles == null || listaImporteDetalles.isEmpty()) throw new NullPointerException("LISTA IMPORTE DETALLE NULO O VACIO, NO SE PUEDEN CALCULAR MONTOS");        
        if (IGV == null) throw new NullPointerException("IGV NULO, NO SE PUEDEN CALCULAR MONTOS");        
        ImporteIGVMontoTotal iigvmt = new ImporteIGVMontoTotal(IGV);
        BigDecimal importeImponible = BigDecimal.ZERO;
        BigDecimal importeNoImponible = BigDecimal.ZERO;

        for (ImporteDetalle importeDetalle : listaImporteDetalles) {
            if (importeDetalle.isImponible()) {
                BigDecimal multiply = importeDetalle.getPrecioUnitario().multiply(BigDecimal.valueOf(importeDetalle.getCantidad())).setScale(2, RoundingMode.HALF_EVEN);
                importeImponible = importeImponible.add(multiply);
            } else {
                BigDecimal multiply = importeDetalle.getPrecioUnitario().multiply(BigDecimal.valueOf(importeDetalle.getCantidad())).setScale(2, RoundingMode.HALF_EVEN);
                importeNoImponible = importeNoImponible.add(multiply); 
            }
        }
        iigvmt.montoBruto = importeImponible;
        iigvmt.montoIGV = helper.Funciones.productoIGV(importeImponible, iigvmt.IGV);
        iigvmt.montoBruto = iigvmt.montoBruto.add(importeNoImponible);
        iigvmt.montoTotal = iigvmt.montoBruto.add(iigvmt.montoIGV);//     
        iigvmt.montoTotalPago = helper.Funciones.redondeaMonto(iigvmt.montoTotal);
        iigvmt.redondeo = iigvmt.montoTotalPago.subtract(iigvmt.montoTotal);
        
        return iigvmt;
    }

    public BigDecimal getIGV() {
        return IGV;
    }

    public BigDecimal getMontoBruto() {
        return montoBruto;
    }

    public BigDecimal getMontoTotal() {
        return montoTotal;
    }

    public BigDecimal getRedondeo() {
        return redondeo;
    }

    public BigDecimal getMontoIGV() {
        return montoIGV;
    }

    public BigDecimal getMontoTotalPago() {
        return montoTotalPago;
    }
}
