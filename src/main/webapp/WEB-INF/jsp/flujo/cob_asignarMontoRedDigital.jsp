<%-- 
    Document   : cont_registrarDepositosRedDigital
    Created on : 15/12/2016, 04:37:30 PM
    Author     : Luis Gabriel 
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divRegistrarRDRD_Con">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">DEP&Oacute;SITOS RED DIGITAL</p>
            <hr/>
            <div id="mensajeRegistrarRDRD_Con" class="mensaje">
                <span class="lbinfo">SELECCIONE FECHA</span>
            </div>
            <hr/>
            <div>
                <table class="w97">
                    <tr>
                        <td class="tdCent">
                            FECHA :
                            <input id="txt_fechaParaAsignarRDRD_Con" class="w25 tdCent" type="text" tabindex="2"  name="txt_fechaParaAsignarRDRD_Con">
                        </td>
                        <td>
                            <button id="btnBuscarAsignarRDRD_Con">BUSCAR</button>
                        </td>
                    </tr>
                </table>
            </div>
            <hr/>
            <br/>
            <div id="tabsRegistrarRDRD_Con">
                <ul>
                    <li><a onclick="cargarSeleccionPestanaRDRD_Con(1);" id="liMontosRedDigitalRDRD_Con" href="#tabMontosRedDigitalRDRD_Con">RED DIGITAL</a></li>
                    <li><a onclick="cargarSeleccionPestanaRDRD_Con(2);" id="liMontosRedDigitalOtrosRDRD_Con" href="#tabMontosRedDigitalOtrosRDRD_Con">RED DIGITAL OTROS</a></li>
                </ul>
                <div id="tabMontosRedDigitalRDRD_Con" class="w90 tdIzq">
                    <!--inicio-->
                    <table id="tbMontoRedDigitalRDRD_Con"></table>
                    <div id="p_tbMontoRedDigitalRDRD_Con"></div>
                    <!--fin-->
                </div>
                <div id="tabMontosRedDigitalOtrosRDRD_Con" class="w80 tdIzq">
                    <!--inicio-->
                    <table id="tbMontoRedDigitalOtraRDRD_Con">
                    </table>
                    <div id="p_tbMontoRedDigitalOtraRDRD_Con"></div>
                    <!--fin-->
                    <br>
                    <table id="tbMontoRedDigitalOtraDiaRDRD_Con">
                    </table>
                    <div id="p_tbMontoRedDigitalOtraDiaRDRD_Con"></div>
                    <!--fin-->
                    <br>
                    <!--inicio-->
                    <table id="tbMontoRedDigitalOtraNocheRDRD_Con">
                    </table>
                    <div id="p_tbMontoRedDigitalOtraNocheRDRD_Con"></div>
                    <!--fin-->
                    <br>

                </div>

            </div>
            <br/>
            <!--botones de fin-->
            <!--<button id="btnActualizarRDRD_Con" class="w15">ACTUALIZAR</button>-->
            <!--<button id="btnRegistrarRDRD_Con" class="w25">GUARDAR</button>-->
            <!--botones de fin-->
            <div id="formularioEdicionMontosRDRD_Con">
                <table>
                    <tr>
                        <td>
                            Localidad
                        </td>    
                        <td>
                            <input type="text" id="txtIdLocalidadRDRD_Con" size="3" readonly class="tdCent">
                            <input type="text" id="txtDescLocalidadRDRD_Con" size="15" readonly>
                        </td>  
                        <td></td>
                        <td>
                            Fecha
                        </td>
                        <td>
                            <input type="text" id="txtFechaRDRD_Con" readonly size="17" class="tdCent">
                        </td>
                    </tr>
                    <tr>
                        <td>
                            Tipo Pago
                        </td>    
                        <td>
                            <input type="text" id="txtIdTipoPagoRDRD_Con" size="3" readonly class="tdCent">
                            <input type="text" id="txtDescTipoPagoRDRD_Con" size="15" readonly>
                            <input type="text" id="txtDescTipoPagoAdicionalRDRD_Con" size="25" readonly>
                        </td>  
                        <td></td>
                        <td>
                            Grupo Recaudador
                        </td>    
                        <td>
                            <input type="text" id="txtIdGrupoRecaudadorRDRD_Con" size="3" readonly class="tdCent">
                            <input type="text" id="txtDescGrupoRecaudadorRDRD_Con" size="25" readonly>
                            <!--<input type="text" id="txtDescTipoPagoAdicionalRDRD_Con" size="25" readonly>-->
                        </td>
                    </tr>
                    <tr>
                        <td colspan="2"></td>    
                        <td></td>
                        <td>
                            Monto Tarjeta
                        </td>    
                        <td>
                            <input type="text" id="txtMontoTarjetaRDRD_Con" readonly onkeydown="return permiteOnkeyDown(event, 'num')" size="17" >
                        </td> 
                    </tr>
                    <tr>
                        <td>
                            Número Operación
                        </td>    
                        <td>
                            <input type="text" id="txtNumeroOperacionRDRD_Con" maxlength="16">
                        </td>  
                        <td></td>
                        <td>
                            Importe Bruto
                        </td>
                        <td>
                            <input type="text" id="txtImporteBrutoRDRD_Con" onkeydown="return permiteOnkeyDown(event, 'num')" size="20">
                        </td>
                    </tr>
                    <tr>
                        <td>
                            Fecha Abono
                        </td>    
                        <td>
                            <input type="text" id="txtFechaAbonoRDRD_Con">
                        </td>  
                        <td></td>
                        <td>
                            Importe Neto
                        </td>
                        <td>
                            <input type="text" id="txtImporteNetoRDRD_Con" onkeydown="return permiteOnkeyDown(event, 'num')" >
                        </td>
                    </tr>
                    <tr>
                        <td>
                            Banco
                        </td>    
                        <td>
                            <input type="text" id="txtIdBancoRDRD_Con" size="3" class="tdCent">
                            <input type="text" id="txtDescBancoRDRD_Con" size="15" readonly>
                        </td> 
                        <td></td>
                        <td>
                            Importe Comisión
                        </td>
                        <td>
                            <input type="text" id="txtImporteComisionRDRD_Con" onkeydown="return permiteOnkeyDown(event, 'num')" >
                        </td>
                    </tr>
                    <tr>
                        <td>
                            Número Cuenta Corriente
                        </td>    
                        <td>
                            <input type="text" id="txtIdNumeroCuentaCorrienteRDRD_Con" size="3" class="tdCent">
                            <!--<input type="text" id="txtDescBancoRDRD_Con" size="15" readonly>-->
                            <input type="text" id="txtNumeroCuentaCorrienteRDRD_Con" size="15" readonly>
                        </td> 
                        <td></td>
                        <td>
                            Importe IGV
                        </td>
                        <td>
                            <input type="text" id="txtImporteIGVRDRD_Con" onkeydown="return permiteOnkeyDown(event, 'num')">
                        </td>
                    </tr>
                    <tr>
                        <td>
                            Cantidad de Operaciones
                        </td>    
                        <td>
                            <input type="text" id="txtCantidadOperacionesRDRD_Con" onkeydown="return permiteOnkeyDown(event, 'num')" >
                        </td> 
                        <td></td>
                        <td>
                            Importe Portes
                        </td>
                        <td>
                            <input type="text" id="txtImportePortesRDRD_Con" onkeydown="return permiteOnkeyDown(event, 'num')" >
                        </td>
                    </tr>
                    <tr>
                        <td>Observaciones</td>
                        <td colspan="4">
                            <textarea id="txtObservacionesRDRD_Con" cols="80" rows="2" class="textUpper"></textarea>
                        </td>
                    </tr>
                    <tr>
                        <td class="tdCent" colspan="5">
                            <button id="btnGuardarMontoRedDigitalOtraRDRD_Con">Guardar Otra</button>
                            <button id="btnGuardarMontoRedDigitalRDRD_Con">Guardar</button>
                            <button id="btnCerrarMontoTarjetaRDRD_Con">Cerrar</button>
                        </td>
                    </tr>

                </table>
            </div>
        </div>
    </div>    
</div>
<div id="dialog-ConfirmaGuardarMontoRDRD_Con" ></div> 
<div id="dialog-ConfirmaEliminarMontoRDRD_Con" ></div> 
<div id="dialog-ConfirmaGuardarMontoOtra_RDRD_Con" ></div> 

<script type="text/javascript">
    var fechaActual = '${fechaActual.getFecha()}';
    var listaBancosEmpresaRDRD_Con = '${listaBancosEmpresa}';
    var listaBancosEmpresaCtaCteRDRD_Con = '${listaBancosCtaCte}';
    $(document).ready(function () {
        inicializar_cob_registrarRDRD_Con(listaBancosEmpresaRDRD_Con, listaBancosEmpresaCtaCteRDRD_Con);
    });

</script>