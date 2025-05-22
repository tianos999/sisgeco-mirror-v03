<%-- 
    Document   : cont_registrarDepositosScotiabank
    Created on : 06/07/2020, 12:53:34 PM
    Author     : Luis Gabriel 
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divRegistrarRDSB_Con">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">DEP&Oacute;SITOS SCOTIABANK</p>
            <hr/>
            <div id="mensajeRegistrarRDSB_Con" class="mensaje">
                <span class="lbinfo">SELECCIONE FECHA</span>
            </div>
            <hr/>
            <div>
                <table class="w97">
                    <tr>
                        <td class="tdCent">
                            FECHA :
                            <input id="txt_fechaParaAsignarRDSB_Con" class="w25 tdCent" type="text" tabindex="2"  name="txt_fechaParaAsignarRDSB_Con">
                        </td>
                        <td>
                            <button id="btnBuscarAsignarRDSB_Con">BUSCAR</button>
                        </td>
                    </tr>
                </table>
            </div>
            <hr/>
            <br/>
            <div id="tabsRegistrarRDSB_Con">
                <ul>
                    <li><a onclick="cargarSeleccionPestanaRDSB_Con(1);" id="liMontosScotiabankRDSB_Con" href="#tabMontosScotiabankRDSB_Con">SCOTIABANK</a></li>
                    <li><a onclick="cargarSeleccionPestanaRDSB_Con(2);" id="liMontosScotiabankOtrosRDSB_Con" href="#tabMontosScotiabankOtrosRDSB_Con">SCOTIABANK OTROS</a></li>
                </ul>
                <div id="tabMontosScotiabankRDSB_Con" class="w90 tdIzq">
                    <!--inicio-->
                    <table id="tbMontoScotiabankRDSB_Con"></table>
                    <div id="p_tbMontoScotiabankRDSB_Con"></div>
                    <!--fin-->
                </div>
                <div id="tabMontosScotiabankOtrosRDSB_Con" class="w80 tdIzq">
                    <!--inicio-->
                    <table id="tbMontoScotiabankOtraRDSB_Con">
                    </table>
                    <div id="p_tbMontoScotiabankOtraRDSB_Con"></div>
                    <!--fin-->
                    <br>
                    <table id="tbMontoScotiabankOtraDiaRDSB_Con">
                    </table>
                    <div id="p_tbMontoScotiabankOtraDiaRDSB_Con"></div>
                    <!--fin-->
                    <br>
                    <!--inicio-->
                    <table id="tbMontoScotiabankOtraNocheRDSB_Con">
                    </table>
                    <div id="p_tbMontoScotiabankOtraNocheRDSB_Con"></div>
                    <!--fin-->
                    <br>

                </div>

            </div>
            <br/>
            <!--botones de fin-->
            <!--<button id="btnActualizarRDSB_Con" class="w15">ACTUALIZAR</button>-->
            <!--<button id="btnRegistrarRDSB_Con" class="w25">GUARDAR</button>-->
            <!--botones de fin-->
            <div id="formularioEdicionMontosRDSB_Con">
                <table>
                    <tr>
                        <td>
                            Localidad
                        </td>    
                        <td>
                            <input type="text" id="txtIdLocalidadRDSB_Con" size="3" readonly class="tdCent">
                            <input type="text" id="txtDescLocalidadRDSB_Con" size="15" readonly>
                        </td>  
                        <td></td>
                        <td>
                            Fecha
                        </td>
                        <td>
                            <input type="text" id="txtFechaRDSB_Con" readonly size="17" class="tdCent">
                        </td>
                    </tr>
                    <tr>
                        <td>
                            Tipo Pago
                        </td>    
                        <td>
                            <input type="text" id="txtIdTipoPagoRDSB_Con" size="3" readonly class="tdCent">
                            <input type="text" id="txtDescTipoPagoRDSB_Con" size="15" readonly>
                            <input type="text" id="txtDescTipoPagoAdicionalRDSB_Con" size="25" readonly>
                        </td>  
                        <td></td>
                        <td>
                            Grupo Recaudador
                        </td>    
                        <td>
                            <input type="text" id="txtIdGrupoRecaudadorRDSB_Con" size="3" readonly class="tdCent">
                            <input type="text" id="txtDescGrupoRecaudadorRDSB_Con" size="25" readonly>
                            <!--<input type="text" id="txtDescTipoPagoAdicionalRDSB_Con" size="25" readonly>-->
                        </td>
                    </tr>
                    <tr>
                        <td colspan="2"></td>    
                        <td></td>
                        <td>
                            Monto Tarjeta
                        </td>    
                        <td>
                            <input type="text" id="txtMontoTarjetaRDSB_Con" readonly onkeydown="return permiteOnkeyDown(event, 'num')" size="17" >
                        </td> 
                    </tr>
                    <tr>
                        <td>
                            Número Operación
                        </td>    
                        <td>
                            <input type="text" id="txtNumeroOperacionRDSB_Con" maxlength="16">
                        </td>  
                        <td></td>
                        <td>
                            Importe Bruto
                        </td>
                        <td>
                            <input type="text" id="txtImporteBrutoRDSB_Con" onkeydown="return permiteOnkeyDown(event, 'num')" size="20">
                        </td>
                    </tr>
                    <tr>
                        <td>
                            Fecha Abono
                        </td>    
                        <td>
                            <input type="text" id="txtFechaAbonoRDSB_Con">
                        </td>  
                        <td></td>
                        <td>
                            Importe Neto
                        </td>
                        <td>
                            <input type="text" id="txtImporteNetoRDSB_Con" onkeydown="return permiteOnkeyDown(event, 'num')" >
                        </td>
                    </tr>
                    <tr>
                        <td>
                            Banco
                        </td>    
                        <td>
                            <input type="text" id="txtIdBancoRDSB_Con" size="3" class="tdCent">
                            <input type="text" id="txtDescBancoRDSB_Con" size="15" readonly>
                        </td> 
                        <td></td>
                        <td>
                            Importe Comisión
                        </td>
                        <td>
                            <input type="text" id="txtImporteComisionRDSB_Con" onkeydown="return permiteOnkeyDown(event, 'num')" >
                        </td>
                    </tr>
                    <tr>
                        <td>
                            Número Cuenta Corriente
                        </td>    
                        <td>
                            <input type="text" id="txtIdNumeroCuentaCorrienteRDSB_Con" size="3" class="tdCent">
                            <!--<input type="text" id="txtDescBancoRDSB_Con" size="15" readonly>-->
                            <input type="text" id="txtNumeroCuentaCorrienteRDSB_Con" size="15" readonly>
                        </td> 
                        <td></td>
                        <td>
                            Importe IGV
                        </td>
                        <td>
                            <input type="text" id="txtImporteIGVRDSB_Con" onkeydown="return permiteOnkeyDown(event, 'num')">
                        </td>
                    </tr>
                    <tr>
                        <td>
                            Cantidad de Operaciones
                        </td>    
                        <td>
                            <input type="text" id="txtCantidadOperacionesRDSB_Con" onkeydown="return permiteOnkeyDown(event, 'num')" >
                        </td> 
                        <td></td>
                        <td>
                            Importe Portes
                        </td>
                        <td>
                            <input type="text" id="txtImportePortesRDSB_Con" onkeydown="return permiteOnkeyDown(event, 'num')" >
                        </td>
                    </tr>
                    <tr>
                        <td>Observaciones</td>
                        <td colspan="4">
                            <textarea id="txtObservacionesRDSB_Con" cols="80" rows="2" class="textUpper"></textarea>
                        </td>
                    </tr>
                    <tr>
                        <td class="tdCent" colspan="5">
                            <button id="btnGuardarMontoScotiabankOtraRDSB_Con">Guardar Otra</button>
                            <button id="btnGuardarMontoScotiabankRDSB_Con">Guardar</button>
                            <button id="btnCerrarMontoTarjetaRDSB_Con">Cerrar</button>
                        </td>
                    </tr>

                </table>
            </div>
        </div>
    </div>    
</div>
<div id="dialog-ConfirmaGuardarMontoRDSB_Con" ></div> 
<div id="dialog-ConfirmaEliminarMontoRDSB_Con" ></div> 
<div id="dialog-ConfirmaGuardarMontoOtra_RDSB_Con" ></div> 

<script type="text/javascript">
    var fechaActual = '${fechaActual.getFecha()}';
    var listaBancosEmpresaRDSB_Con = '${listaBancosEmpresa}';
    var listaBancosEmpresaCtaCteRDSB_Con = '${listaBancosCtaCte}';
    $(document).ready(function () {
        inicializar_cob_registrarRDSB_Con(listaBancosEmpresaRDSB_Con, listaBancosEmpresaCtaCteRDSB_Con);
    });

</script>