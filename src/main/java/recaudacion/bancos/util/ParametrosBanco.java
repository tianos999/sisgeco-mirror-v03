/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.bancos.util;

public enum ParametrosBanco {

    TipoRegistroCabecera_Bcp("CC"),
    TipoRegistroDetalle_Bcp("DD"),
    CodigoSucursal_Bcp("475"),
    CodigoMoneda_Bcp("0"),
    CuentaEPS_Bcp("1062786"),
    TipoValidacionCompleta_Bcp("C"),
    NombreEPS_Bcp("EPSGRAU S.A."),
    NombreArchivo_BCP("CREP"),
    
    IdentificadorCabeceraCPiura("0"),
    IdentificadorDetalleCPiura("3"),
    CodigoEmpresaCPiura("00066"),
    IdentificadorConservadorCPiura("1"),
    AgrupacionDetalleCPiura("0101"),
    PlanillaGeneralCPiura("1"),
    PlanillaEspecificaCPiura("1"),
    NumeroCreditoCPiura("0"),
    NumeroCuotaCPiura("000"),
    
    TipoRegistroCabecera_CSullana("00"),
    TipoRegistroDetalle_CSullana("01"),
    CuentaEPS_CSullana("1000215"),//101001211003898327
    NombreEPS_CSullana("EPS GRAU SA"),
    TipoCuentaEPS_CSullana("PENSIONES"),
    TipoCobranzaNueva_CSullana("N"),
    DescripcionPago_CSullana("PENSION AGUA"),
    NroItem_CSullana("01"),
    NoCobraMora_CSullana("N"),
    TipoDetalleCobNuevo_CSullana(" "),
    NombreArchivo_CSullana("COBRANZA"),
    
    TipoRegistroCabecera_Continental("01"),
    TipoRegistroDetalle_Continental("02"),
    TipoRegistroTotal_Continental("03"),
    CodigoIdentificador_Continental("890"),
    CodigoMoneda_Continental("PEN"),
    CodigoRefresco_Continental("000"),
    NombreArchivo_Continental("RC890"),
    
    TipoRegistroCabecera_Telefonica("99999999"),
    CodigoEPS_Telefonica("13"),
    TipoServicio_Telefonica("SC"),
    CodigoSeccion_Telefonica("00"),
    MonedaSoles_Telefonica("1"),
    CentralEPS_Telefonica("000"),
    TipoDocumento_Telefonica("R"),
    NombreArchivo_Telefonica("SCB13"),
    
    TipoRegistroCabecera_CPaita("01"),
    TipoRegistroDetalle_CPaita("02"),
    CodigoMoneda_CPaita("PEN"),
    ProcesoTotal_CPaita("T"),
    TipoServicio_CPaita("0012"),
    NombreArchivo_CPaita("PAG"),
    
    NombreArchivo_Falabella("DEUDAS-A1"),
    TipoRegistroCabecera_Falabella("DA"),
    TipoRegistroDetalle_Falabella("DD"),
    TipoRegistroPie_Falabella("DZ"),
    CodigoServicio_Falabella("A1"),
    MonedaSoles_Falabella("604"),
    ModoPagoTotal_Falabella("1"),
    
    NombreArchivo_BanBif("REC_"),
    CodigoMoneda_BanBif("SOL"),
    
    NombreTablaArchivoBanco("tb_registros_banco"),
    maximoRegistrosPermitidos("50000"),
    RUC_EPS("20102762925"),
    
    /*RESULTADOS BANCO*/
    SimboloExtorno_BCP("E"),
    SimboloPagoAceptado_CrediBcp("A");

    private final String idParametro;

    private ParametrosBanco(String idParametro) {
        this.idParametro = idParametro;
    }

    public String getId() {
        return idParametro;
    }
    
    public Long getLong() {
        return Long.valueOf(idParametro);
    }

    public boolean compare(String string) {
        return idParametro.trim().compareToIgnoreCase(string.trim()) == 0;
    }

    @Override
    public String toString() {
        return this.idParametro;
    }

}
