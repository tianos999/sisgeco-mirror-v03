<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divPagosDobles">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SISTEMA DE RECAUDACI&Oacute;N - PAGOS DOBLES</p>
            <table class="tdCent" cellspacing="5">
                <tr>
                    <td>
                        <input type="radio" id="radTipoReciboColateralRec_PD" name="radTipoReciboRec_PD" value="2" disabled/><label for="radTipoReciboColateralRec_PD">RECIBO COLATERAL</label>&ensp;&ensp;&ensp;
                        <input type="radio" id="radTipoReciboFacturacionRec_PD" name="radTipoReciboRec_PD" checked value="1"/><label for="radTipoReciboFacturacionRec_PD">RECIBO FACTURACI&Oacute;N</label>&ensp;&ensp;&ensp;
                        <input type="radio" id="radTipoReciboNotaRec_PD" name="radTipoReciboRec_PD" value="3" disabled/><label for="radTipoReciboNotaRec_PD">NOTA</label>
                    </td>
                </tr>
            </table>
            <table align="center">
                <tr class="tdCent">
                    <td><b>Serie</b></td><td><b>N&uacute;mero Recibo</b></td><td><b>Verificaci&oacute;n</b></td><td></td>
                </tr>
                <tr>
                    <td class="tdCent"><input id="txtSerieReciboRec_PD" type="text" size="5" maxlength="4" class="tdCent textUpper cl_reciboRec_PD" onkeydown="return permiteOnkeyDown(event,'num_car');" placeholder="F3"/></td>
                    <td class="tdCent"><input id="txtNumeroReciboRec_PD" type="text" size="11" maxlength="8" class="tdCent cl_reciboRec_PD" onkeydown="return permiteOnkeyDown(event,'num');" placeholder="B&Uacute;SQUEDA" /></td>
                    <td class="tdCent"><input id="txtVerReciboRec_PD" type="text" size="7" maxlength="2" class="tdCent cl_reciboRec_PD"  onkeydown="return permiteOnkeyDown(event,'num');" placeholder="AVANZ."/></td>
                    <td class="tdCent"><button id="btnBuscarReciboRec_PD" type="button" >Buscar</button></td>
                </tr>                
            </table>
            <table>
                <tr>
                    <td><label for="txtIdTipoPagoRec_PD" ><b>Tipo de pago</b></label></td>
                    <td><input type="text" id="txtIdTipoPagoRec_PD" name="txtIdTipoPagoRec_PD"  maxlength="4"  class="textUpper tdCent" size="7" disabled/></td>    
                    <td><input type="text" id="txtDescTipoPagoRec_PD" name="txtDescTipoPagoRec_PD" maxlength="10" readonly  class="textUpper" disabled/></td>
                    <td id="tdComplementariosRec_PD">
                        <div id="divComplemChequeRec_PD" class="divComplementoTPRec_PD">
                            <label for="txtCodChequeRec_PD" ><b>Cod. Cheque</b></label>&ensp;
                            <input type="text" id="txtCodChequeRec_PD" maxlength="8" size="8" class="tdCent textUpper"  onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                        </div>
                        <div id="divComplemTransferenciaRec_PD" class="divComplementoTPRec_PD">
                            <label for="txtCodTransferenciaRec_PD" ><b>Cod. Transferencia</b></label>&ensp;
                            <input type="text" id="txtCodTransferenciaRec_PD" maxlength="8" size="8" class="tdCent textUpper"  onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                        </div>
                        <div id="divComplemTarjetaRec_PD" class="divComplementoTPRec_PD">
                            <label for="txtNumOperacionPosRec_PD" ><b>Num. Operaci&oacute;n</b></label>&ensp;
                            <input type="text" id="txtNumOperacionPosRec_PD" maxlength="8" size="8"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" />
                        </div>
                        <div id="divComplemPagoMixtoRec_PD" class="divComplementoTPRec_PD">
                            <button type="button" class="btnTr" id="btnVerDetallesPMRec_PD"><b>Ver Detalles</b></button>
                        </div>
                    </td>
                </tr>
            </table>
            <br/>
            <hr><div id="mensajeRec_PD" class="mensaje"><span class="lbinfo">INGRESE N&Uacute;MERO DE RECIBO FACTURACI&Oacute;N</span></div><hr>
            <table width="90%" align="center">
                <thead>
                    <tr><th class="w20"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tbody>
                    <tr>
                        <td><label for="lblNumReciboRec_PD">N&deg; Recibo Facturaci&oacute;n</label> </td><td> <input id="lblNumReciboRec_PD" class="lbinfo txtLabel" disabled /></td>
                        <td>Fecha Vencimiento</td><td> <input id="id_fechaVencimientoRec_PD" class="lbinfo txtLabel" disabled> </input></td>
                    </tr>
                    <tr>
                        <td>Suministro </td><td ><input id="lblNumSuministroRec_PD" class="txtLabel" colspan="3" disabled /></td>
                        <td>Fecha Cancelado</td><td> <input id="txtFechaCanceladoRec_PD" class="lbinfo txtLabel" disabled> </input></td>
                    </tr>
                    <tr>
                        <td>Cliente </td><td colspan="3"><input id="lblNumClienteRec_PD" class="txtLabel" colspan="3" disabled /></td>
                    </tr>
                    <tr>
                        <td><label for="lblNumDireccionRec_PD">Direcci&oacute;n Suministro</label></td><td colspan="3"><input id="lblNumDireccionRec_PD" class="txtLabel"  colspan="3" disabled/></td>
                    </tr>
                    <tr id="tdComplmementariosRec_PD">
                        <td>Establecimiento</td><td><input id="lblEstablecimientoRec_PD" class="txtLabel" disabled/></td>
                        <td>N&deg; Solicitud</td><td><input id="lblNumSolicitudRec_PD" class="txtLabel lbinfo" disabled/></td>
                    </tr>
                </tbody>
            </table>
            <table>
                <tr>
                    <td></td>
                </tr>
                <tr>                   
                    <td class="tdCent" colspan="3">
                        <table id="tbDetalleRec_PD"></table>
                        <div id="ptbDetalleRec_PD"></div>
                    </td>
                </tr>
                <tr>                    
                    <td class="tdDer" colspan="2">IMPORTE ENTREGADO</td>
                    <td class="tdDer w15" ><input id="txtImporteEntregadoRec_PD" type="text" size="11" maxlength="10L" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" /></td>

                </tr>
                <tr>
                    <td class="tdDer" colspan="2">VUELTO CALCULADO</td>
                    <td class="tdCent w10 txtLabel fontVueltoRecibo" id="lblVueltoCalculadoRec_PD"></td> 
                </tr>
                <security:authorize access="hasAuthority('PERFIL_REC_RECPAGDOBPAG')">
                <tr>
                    <td class="tdDer"  colspan="3">
                        <button id="btnPagarReciboRec_PD" type="button" >PAGAR</button>
                    </td>
                </tr>
                </security:authorize>
            </table>

        </div>
    </div>
</div>
<div id="dialog-ConfirmarReciboPagarRec_PD" ></div>  
<div id="dialog-PagoMixtoRec_PD">
    <center>
        <div id="mensajePMRec_PD" class="mensaje"><span class="lbinfo">INGRESE LOS MONTOS Y DETALLES DE CADA TIPO DE PAGO</span></div>
        <table id="tbListTiposPagosPMRec_PD"></table>
    </center>
</div>
<input type="hidden" id="txtHIdTipoDocumentoPagoRec_PD" name="txtHIdTipoDocumentoPagoRec_PD" value="1"/>
<input type="hidden" id="txtHTotalPagarRec_PD" name="txtHTotalPagarRec_PD" value="1"/>
<script type="text/javascript">
    var listasTO = {
        listaTipoPagoRecibo: ${listaTipoPagoRecibo}
    };
    inicia_rec_PagosDobles(${isCajeroCerrado},"${isUsuarioEsRecaudador}","${isCajaDiaAnteriorCerrada}");  
</script>