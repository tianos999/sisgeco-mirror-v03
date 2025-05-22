<%-- 
    Document   : cob_registrarMuestreoCloroResidualRedesDistribución
    Created on : 15/12/2016, 04:37:30 PM
    Author     : Luis Gabriel 
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divRegistrarAMT_Con">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">DEP&Oacute;SITOS TARJETAS ELECTR&Oacute;NICAS</p>
            <hr/>
            <div id="mensajeRegistrarAMT_Con" class="mensaje">
                <span class="lbinfo">SELECCIONE FECHA</span>
            </div>
            <hr/>
            <div>
                <table class="w97">
                    <tr>
                        <td class="tdCent">
                            FECHA :
                            <input id="txt_fechaParaAsignarAMT_Con" class="w25 tdCent" type="text" tabindex="2"  name="txt_fechaParaAsignarAMT_Con">
                        </td>
                        <td>
                            <button id="btnBuscarAsignarAMT_Con">BUSCAR</button>
                        </td>
                    </tr>
                </table>
            </div>
            <hr/>
            <br/>
            <div id="tabsRegistrarAMT_Con">
                <ul>
                    <li><a onclick="cargarSeleccionPestanaAMT_Con(1);" id="liMontosVisaAMT_Con" href="#tabMontosVisaAMT_Con">VISA</a></li>
                    <li><a onclick="cargarSeleccionPestanaAMT_Con(2);" id="liMontosMastercardAMT_Con" href="#tabMontosMastercardAMT_Con">MASTERCARD</a></li>
                    <li><a onclick="cargarSeleccionPestanaAMT_Con(3);" id="liMontosAmericanExpressAMT_Con" href="#tabMontosAmericanExpressAMT_Con">AMERICAN EXPRESS</a></li>
                    <li><a onclick="cargarSeleccionPestanaAMT_Con(4);" id="liMontosDinersClubAMT_Con" href="#tabMontosDinersClubAMT_Con">DINERS CLUB</a></li>
                    <li><a onclick="cargarSeleccionPestanaAMT_Con(6);" id="liMontosOtraAMT_Con" href="#tabMontosOtraAMT_Con">OTROS MC PER&Uacute;</a></li>
                    <li><a onclick="cargarSeleccionPestanaAMT_Con(5);" id="liMontosVisaNetAMT_Con" href="#tabMontosVisaNetAMT_Con">VISANET POST 21:30 HRS</a></li>
                </ul>
                <div id="tabMontosVisaAMT_Con" class="w90 tdIzq">
                    <!--inicio-->
                    <table id="tbMontoVisaAMT_Con"></table>
                    <div id="p_tbMontoVisaAMT_Con"></div>
                    <!--fin-->
                </div>
                <div id="tabMontosMastercardAMT_Con" class="w90 tdIzq">
                    <!--inicio-->
                    <table id="tbMontoMastercardAMT_Con">
                    </table>
                    <div id="p_tbMontoMastercardAMT_Con"></div>
                    <!--fin-->
                </div>
                <div id="tabMontosAmericanExpressAMT_Con" class="w80 tdIzq">
                    <!--inicio-->
                    <table id="tbMontoAmericanExpressAMT_Con">
                    </table>
                    <div id="p_tbMontoAmericanExpressAMT_Con"></div>
                    <!--fin-->
                    <br>
                    <table id="tbMontoMastercard_AmericanExpressAMT_Con">
                    </table>
                    <div id="p_tbMontoMastercard_AmericanExpressAMT_Con"></div>
                    <!--fin-->
                    <br>
                    <!--inicio-->
                    <table id="tbMontoParaAmericanExpressAMT_Con">
                    </table>
                    <div id="p_tbMontoParaAmericanExpressAMT_Con"></div>
                    <!--fin-->
                    <br>

                </div>
                <div id="tabMontosDinersClubAMT_Con" class="w80 tdIzq">
                    <!--inicio-->
                    <table id="tbMontoDinersClubAMT_Con">
                    </table>
                    <div id="p_tbMontoDinersClubAMT_Con"></div>
                    <!--fin-->
                    <br>
                    <!--inicio-->
                    <table id="tbMontoMastercard_DinersClubAMT_Con">
                    </table>
                    <div id="p_tbMontoMastercard_DinersClubAMT_Con"></div>
                    <!--fin-->
                    <br>

                    <!--inicio-->
                    <table id="tbMontoParaDinersClubAMT_Con">
                    </table>
                    <div id="p_tbMontoParaDinersClubAMT_Con"></div>
                    <!--fin-->
                    <br>

                </div>
                <div id="tabMontosOtraAMT_Con" class="w80 tdIzq">
                    <table id="tbMontoOtraAMT_Con">
                    </table>
                    <div id="p_tbMontoOtraAMT_Con"></div>
                    <br>
                    <table id="tbMontoMastercard_OtraAMT_Con">
                    </table>
                    <div id="p_tbMontoMastercard_OtraAMT_Con"></div>
                    <br>
                    <table id="tbMontoParaOtraAMT_Con">
                    </table>
                    <div id="p_tbMontoParaOtraAMT_Con"></div>
                    <br>
                </div>
                
                <div id="tabMontosVisaNetAMT_Con" class="w80 tdIzq">
                    <table id="tbMontoVisaNetAMT_Con">
                    </table>
                    <div id="p_tbMontoVisaNetAMT_Con"></div>
                    <br>
                    <table id="tbMontoVisaNet_DiaAMT_Con">
                    </table>
                    <div id="p_tbMontoVisaNet_DiaAMT_Con"></div>
                    <br>
                    <table id="tbMontoVisaNetNocheAMT_Con">
                    </table>
                    <div id="p_tbMontoVisaNetNocheAMT_Con"></div>
                    <br>
                </div>
            </div>
            <br/>
            <!--botones de fin-->
            <!--<button id="btnActualizarAMT_Con" class="w15">ACTUALIZAR</button>-->
            <!--<button id="btnRegistrarAMT_Con" class="w25">GUARDAR</button>-->
            <!--botones de fin-->
            <div id="formularioEdicionMontosAMT_Con">
                <table>
                    <tr>
                        <td>
                            Localidad
                        </td>    
                        <td>
                            <input type="text" id="txtIdLocalidadAMT_Con" size="3" readonly class="tdCent">
                            <input type="text" id="txtDescLocalidadAMT_Con" size="15" readonly>
                        </td>  
                        <td></td>
                        <td>
                            Fecha
                        </td>
                        <td>
                            <input type="text" id="txtFechaAMT_Con" readonly size="17" class="tdCent">
                        </td>
                    </tr>
                    <tr>
                        <td>
                            Tipo Pago
                        </td>    
                        <td>
                            <input type="text" id="txtIdTipoPagoAMT_Con" size="3" readonly class="tdCent">
                            <input type="text" id="txtDescTipoPagoAMT_Con" size="15" readonly>
                            <input type="text" id="txtDescTipoPagoAdicionalAMT_Con" size="25" readonly>
                        </td>  
                        <td></td>
                        <td>
                            Grupo Recaudador
                        </td>    
                        <td>
                            <input type="text" id="txtIdGrupoRecaudadorAMT_Con" size="3" readonly class="tdCent">
                            <input type="text" id="txtDescGrupoRecaudadorAMT_Con" size="25" readonly>
                            <!--<input type="text" id="txtDescTipoPagoAdicionalAMT_Con" size="25" readonly>-->
                        </td>
                    </tr>
                    <tr>
                        <td colspan="2"></td>    
                        <td></td>
                        <td>
                            Monto Tarjeta
                        </td>    
                        <td>
                            <input type="text" id="txtMontoTarjetaAMT_Con" readonly onkeydown="return permiteOnkeyDown(event, 'num')" size="17" >
                        </td> 
                    </tr>
                    <tr>
                        <td>
                            Número Operación
                        </td>    
                        <td>
                            <input type="text" id="txtNumeroOperacionAMT_Con" maxlength="16">
                        </td>  
                        <td></td>
                        <td>
                            Importe Bruto
                        </td>
                        <td>
                            <input type="text" id="txtImporteBrutoAMT_Con" onkeydown="return permiteOnkeyDown(event, 'num')" size="20">
                        </td>
                    </tr>
                    <tr>
                        <td>
                            Fecha Abono
                        </td>    
                        <td>
                            <input type="text" id="txtFechaAbonoAMT_Con">
                        </td>  
                        <td></td>
                        <td>
                            Importe Neto
                        </td>
                        <td>
                            <input type="text" id="txtImporteNetoAMT_Con" onkeydown="return permiteOnkeyDown(event, 'num')" >
                        </td>
                    </tr>
                    <tr>
                        <td>
                            Banco
                        </td>    
                        <td>
                            <input type="text" id="txtIdBancoAMT_Con" size="3" class="tdCent">
                            <input type="text" id="txtDescBancoAMT_Con" size="15" readonly>
                        </td> 
                        <td></td>
                        <td>
                            Importe Comisión
                        </td>
                        <td>
                            <input type="text" id="txtImporteComisionAMT_Con" onkeydown="return permiteOnkeyDown(event, 'num')" >
                        </td>
                    </tr>
                    <tr>
                        <td>
                            Número Cuenta Corriente
                        </td>    
                        <td>
                            <input type="text" id="txtIdNumeroCuentaCorrienteAMT_Con" size="3" class="tdCent">
                            <!--<input type="text" id="txtDescBancoAMT_Con" size="15" readonly>-->
                            <input type="text" id="txtNumeroCuentaCorrienteAMT_Con" size="15" readonly>
                        </td> 
                        <td></td>
                        <td>
                            Importe IGV
                        </td>
                        <td>
                            <input type="text" id="txtImporteIGVAMT_Con" onkeydown="return permiteOnkeyDown(event, 'num')">
                        </td>
                    </tr>
                    <tr>
                        <td>
                            Cantidad de Operaciones
                        </td>    
                        <td>
                            <input type="text" id="txtCantidadOperacionesAMT_Con" onkeydown="return permiteOnkeyDown(event, 'num')" >
                        </td> 
                        <td></td>
                        <td>
                            Importe Portes
                        </td>
                        <td>
                            <input type="text" id="txtImportePortesAMT_Con" onkeydown="return permiteOnkeyDown(event, 'num')" >
                        </td>
                    </tr>
                    <tr>
                        <td>Observaciones</td>
                        <td colspan="4">
                            <textarea id="txtObservacionesAMT_Con" cols="80" rows="2" class="textUpper"></textarea>
                        </td>
                    </tr>
                    <tr>
                        <td class="tdCent" colspan="5">
                            <button id="btnGuardarMontoAmericanExpressAMT_Con">Guardar Montos American Express</button>
                            <button id="btnGuardarMontoDinersClubAMT_Con">Guardar Montos Diners Club</button>
                            <button id="btnGuardarMontoOtraAMT_Con">Guardar Montos Otros MC PER&Uacute;</button>
                            <button id="btnGuardarMontoVisaNetNocheAMT_Con">Guardar Montos Visanet post 21:30 hrs</button>
                            <button id="btnGuardarMontoTarjetaAMT_Con">Guardar</button>
                            <button id="btnCerrarMontoTarjetaAMT_Con">Cerrar</button>
                        </td>
                    </tr>

                </table>
            </div>
        </div>
    </div>    
</div>
<div id="dialog-ConfirmaGuardarMontoAMT_Con" ></div> 
<div id="dialog-ConfirmaEliminarMontoAMT_Con" ></div> 
<div id="dialog-ConfirmaGuardarMontoAE_AMT_Con" ></div> 
<div id="dialog-ConfirmaGuardarMontoDC_AMT_Con" ></div> 
<div id="dialog-ConfirmaGuardarMontoOtra_AMT_Con" ></div> 
<div id="dialog-ConfirmaGuardarMontoVN_AMT_Con" ></div> 

<script type="text/javascript">
    var fechaActual = '${fechaActual.getFecha()}';
    var listaBancosEmpresaAMT_Con = '${listaBancosEmpresa}';
    var listaBancosEmpresaCtaCteAMT_Con = '${listaBancosCtaCte}';
    // var listaProvincias =${listaProvincias};
    $(document).ready(function () {
        inicializar_cob_registrarAMT_Con(listaBancosEmpresaAMT_Con, listaBancosEmpresaCtaCteAMT_Con);
    });
    
</script>