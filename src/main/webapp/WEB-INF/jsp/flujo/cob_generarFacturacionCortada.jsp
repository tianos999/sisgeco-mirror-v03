<div id="divPadreGFC_Cob">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERAR FACTURACI&Oacute;N CORTADA</p>
            <table>
                <tbody>
                    <tr>
                        <td> <label for="txtIdServiceGFC_Cob">SERVICE</label></td>
                        <td> 
                            <input type="text" name="txtIdServiceGFC_Cob" value="" id="txtIdServiceGFC_Cob" size="5" maxlength="5" class="textUpper"/>
                            <input type="text" name="txtDescServiceGFC_Cob" value="" id="txtDescServiceGFC_Cob" size="30" readonly="true"/>
                        </td>
                        <td class=" w5">N&Uacute;MERO CONTRATO</td>
                        <td class=" w10"><input type="text" id="txtNumeroContratoGFC_Cob" maxlength="50" onkeydown="return permiteOnkeyDown(event,'num_car_guion');" class="tdIzq w70 textUpper" name="txtNumeroContratoGFC_Cob" /></td>
                    </tr>
                    <tr>
                        <td class=" w5">FECHA CONTRATO</td>
                        <td class=" w10"><input type="text" id="txtFechaCelebracionContratoGFC_Cob" maxlength="50" class="tdIzq w70 textUpper" name="txtFechaCelebracionContratoGFC_Cob" readonly /></td>                    
                    </tr>
                    <tr>
                        <td class="tdCent" colspan="4">
                            <table width='100%' id='listaGFC_Cob' ></table>
                            <div style='width:100%;' id='plistaGFC_Cob' align='left'></div>                        
                        </td>
                    </tr>
                </tbody>
            </table>
            <hr /><div class="mensaje"><span id="mensajeGFC_Cob" class="lbinfo">SELECCIONE PAR&Aacute;METROS</span></div><hr />
            <br />
            <table class="w40 tdCent" cellspacing="3" class="tdDer">
                <tr>
                    <td colspan="4">
                        <button type="button" id="btnGenerarFacturacionCortadaGFC_Cob" name="btnGenerarFacturacionCortadaGFC_Cob" title="GENERAR"  >GENERAR</button>
                        <button type="button" id="btnDescargarGFC_Cob" name="btnDescargarGFC_Cob">DESCARGAR</button>
                        <button type="button" id="btnCerrarGFC_Cob" name="btnCerrarGFC_Cob" >CERRAR</button>
                        <input type="hidden" id="txtHIdCorrContratoServiceGFC_Cob" name="txtHIdCorrContratoServiceGFC_Cob" />
                    </td>
                </tr>
            </table>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaGenerarFacturacionCortadaGFC_Cob">
</div>
<div id="dialog-CerrarPestaniaFacturacionCortadaGFC_Cob">
</div>
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_cob_generarFacturacionCortada(${listaService},'${fechaActual.getFecha()}');
    });
    
</script>