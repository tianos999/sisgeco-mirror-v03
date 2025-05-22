<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="divPadreEN_Fac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">EMITIR NOTA POR IMPORTES</p>
            <div>
                N° SOLICITUD&nbsp;
                <input type="text" id="txtNumSolicitudEN_Fac" name="txtNumSolicitudEN_Fac" onkeydown="return permiteOnkeyDown(event, 'num')" size="25" class="tdCent" maxlength="15" />
                &nbsp;
                <input type="button" id="btnBuscarSolicitudEN_Fac" name="btnBuscarSolicitudEN_Fac" value="BUSCAR" />
                <br/>
                <input type="hidden" id="numInscripcionEN_Fac" />
            </div>
            <br/>
            <div>
                Recibo:&nbsp;&nbsp;&nbsp;&nbsp; 
                <input type="radio" id="chkFacturacionEN_Fac" name="chkReciboEN_Fac" checked/><label for="chkFacturacionEN_Fac"> Facturaci&oacute;n</label>
                &nbsp;&nbsp;&nbsp;&nbsp; <input type="radio" id="chkColateralEN_Fac" name="chkReciboEN_Fac" /><label for="chkColateralEN_Fac"> Colateral</label>
            </div>
            <br/>            
            <div>
                <table align="center" class="w40">    
                    <thead>
                        <tr>
                            <th class="w20">Serie</th><th class="w30">N&uacute;mero Recibo</th><th class="w25">Verificaci&oacute;n</th><th class="w20"></th> 
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdCent"><input id="txtSerieEN_Fac" type="text" size="5" maxlength="4" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num_car');" /></td>
                            <td class="tdCent"><input id="txtNumRecEN_Fac" type="text" size="10" maxlength="8" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" /></td>
                            <td class="tdCent"><input id="txtCodVerEN_Fac" type="text" size="4" maxlength="2" class="tdCent"  onkeydown="return permiteOnkeyDown(event,'num');" /></td>
                            <td class="tdCent"><button id="btnBuscarReciboEN_Fac" type="button">Buscar</button></td>
                        </tr>
                    </tbody>
                </table>                
            </div>            
            <hr><div id="mensajeEN_Fac" class="mensaje "><span class="lbinfo">INGRESE N&Uacute;MERO DE RECIBO</span></div><hr>
            <div id="divDatosEN_Fac">
                <table width="90%" align="center">
                    <thead>
                        <tr><th class="w15"></th><th class="w20"></th>
                            <th class="w15"></th><th class="w15"></th>
                            <th class="w15"></th><th class="w25"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>N&deg; Recibo </td><td> <label id="txtReciboEN_Fac" class="txtLabel" /></td>
                            <td>Suministro </td><td> <label id="txtNumInscripcionEN_Fac" class="txtLabel"/></td>
                            <td>Periodo </td><td class="tdIzq"> <label id="txtPeriodoEN_Fac" class="txtLabel lblBold"/></td>
                        </tr>
                        <tr>
                            <td >Cliente </td>
                            <td colspan="3">
                                <label id="txtClienteEN_Fac" class="txtLabel" />
                            </td>
                            <td>Fecha Cancelado: </td><td> <label id="txtFechaCanceladoEN_Fac" class="txtLabel"/></td>                            
                        </tr>
                        <tr>
                            <td>Direcci&oacute;n cliente</td>
                            <td colspan="3">
                                <label  id="txtDireccionEN_Fac" class="txtLabel" />
                            </td>
                            <td>N&deg; Solicitud </td><td> <label id="txtNumSolicitudEN_Fac" class="txtLabel"/></td>
                        </tr>
                        <tr>
                            <td>Servicio solicitado</td>
                            <td colspan="3">
                                <label  id="txtServicioSolicitadoEN_Fac" class="txtLabel" />
                            </td>                            
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <table>                
                <tr>
                    <td class="tdCent" colspan="3">
                        <table id="listDetalleEN_Fac"></table>                        
                    </td>
                </tr>
                <tr>
                    <td class="tdDer"  colspan="3">
                        <label class="lbinfo" id="lblResultadoEN_Fac">
                            SE GENERAR&Aacute; UNA                            
                        </label>
                        <label class="w50 lbinfo" id="lblResultadoNotaEN_Fac"></label>
                        &nbsp;
                        <button id="btnEmitirNotaEN_Fac" type="button" >Emitir</button>
                        <button type="button" id="btnImprimirReciboNotaEN_Fac" name="btnImprimirReciboNotaEN_Fac">IMPRIMIR NOTA</button>
                    </td>
                </tr>
            </table>
        </div>
        <input type="hidden" id="txtHResultadoNotaEN_Fac"/>
        <input type="hidden" id="hddIdCorrNota" name="hddIdCorrNota" />
        <input type="hidden" id="hddIdCorrNotaDevolucion" name="hddIdCorrNotaDevolucion" />
        <input type="hidden" id="hddFlagSolicitudDevolucionPago" name="hddFlagSolicitudDevolucionPago" />
    </div>
</div>
<div id="dialog-ConfirmaEmitirEN_Fac" ></div>  
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_fac_emitirNota();
    });    
</script>