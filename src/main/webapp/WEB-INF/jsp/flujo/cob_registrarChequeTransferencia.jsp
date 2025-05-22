<%-- 
    Document   : cob_registrarChequeTransferencia
    Created on : 4/09/2015, 12:19:20 PM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreRCHTR_Cob">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR CHEQUE Y TRANSFERENCIA</p>
            <div id="divFormRegistroRCHTR_Cob">
                <table id="tbFormRegistroRCHTR_Cob">
                    <thead>
                        <tr>
                            <th></th><th></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdCent">
                    <center>
                        <div id="divCompChequeRCHTR_Cob" class="divComponentesRCHTR_Cob">
                            <table cellspacing="2" class="w100">
                                <tr>
                                    <th></th><th></th>
                                </tr>
                                <tr>
                                    <td>
                                        <label for="txtIdBancoChequeRCHTR_Cob">BANCO</label>&ensp;
                                        <input type="text" name="txtIdBancoChequeRCHTR_Cob" id="txtIdBancoChequeRCHTR_Cob" size="3" maxlength="5" class="tdCent"/>
                                        <input type="text" name="txtDescBancoChequeRCHTR_Cob" id="txtDescBancoChequeRCHTR_Cob" size="20" readonly="true"/>
                                    </td>
                                    <td>
                                        <label for="txtNumeroChequeRCHTR_Cob">CHEQUE</label>&ensp;
                                        <input type="text" id="txtNumeroChequeRCHTR_Cob" maxlength="50" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" class="tdCent textUpper" name="txtNumeroChequeRCHTR_Cob" />
                                    </td>
                                </tr>
                            </table>
                        </div>
                        <div id="divCompTransferenciaRCHTR_Cob" class="divComponentesRCHTR_Cob">
                            <table align="center" cellspacing="5">
                                <tr>
                                <input type="hidden" id="hddTipoRegimenRCHTR_Cob" value="0" />
                                <td id="item01_TipoTransferencia_RCHTR_Cob">
                                    <input class="rbtLblTipoRegimenRCHTR_Cob" type="radio" name="miRadioTipoTransferenciaRCHTR_Cob" id="rbtRadioTipoTransf_Normal_RCHTR_Cob" checked onclick="cargar_div_tipoTransferencia_RCHTR_Cob('0');"/>
                                    <label class="rbtLblTipoRegimenRCHTR_Cob" for="rbtRadioTipoTransf_Normal_RCHTR_Cob" > TRANSFERENCIA</label>
                                </td>
                                <td id="item02_TipoTransferencia_RCHTR_Cob">
                                    <input class="rbtLblTipoRegimenRCHTR_Cob" type="radio" name="miRadioTipoTransferenciaRCHTR_Cob" id="rbtRadioTipoTransf_Detraccion_RCHTR_Cob" onclick="cargar_div_tipoTransferencia_RCHTR_Cob('1');"/>
                                    <label class="rbtLblTipoRegimenRCHTR_Cob" for="rbtRadioTipoTransf_Detraccion_RCHTR_Cob" > DETRACCI&Oacute;N</label>
                                </td>
                                <td id="item03_TipoTransferencia_RCHTR_Cob">
                                    <input class="rbtLblTipoRegimenRCHTR_Cob" type="radio" name="miRadioTipoTransferenciaRCHTR_Cob" id="rbtRadioTipoTransf_Retencion_RCHTR_Cob" onclick="cargar_div_tipoTransferencia_RCHTR_Cob('2');" /> 
                                    <label class="rbtLblTipoRegimenRCHTR_Cob" for="rbtRadioTipoTransf_Retencion_RCHTR_Cob" > RETENCI&Oacute;N</label>
                                </td>
                                </tr>
                            </table>
                            <table class="w100">
                                <tr>
                                    <th></th><th></th><th></th>
                                </tr>
                                <tr>
                                    <td>
                                        <label for="txtIdBancoTransfRCHTR_Cob">BANCO</label>                                         
                                    </td>
                                    <td>
                                        <label for="txtNumOperacionRCHTR_Cob" id="lblNumOperacionRCHTR_Cob">N&deg; OPERACI&Oacute;N</label>
                                    </td>
                                    <td>
                                        <label for="txtFechaOperacRCHTR_Cob">FECHA OPERACI&Oacute;N</label>
                                    </td>
                                </tr>
                                <tr>
                                    <td>
                                        <input type="text" name="txtIdBancoTransfRCHTR_Cob" id="txtIdBancoTransfRCHTR_Cob" size="3" maxlength="5" class="tdCent"/>
                                        <input type="text" name="txtDescBancoTransfRCHTR_Cob" id="txtDescBancoTransfRCHTR_Cob" size="20" readonly="true"/>
                                    </td>
                                    <td>
                                        <input type="text" id="txtNumOperacionRCHTR_Cob" maxlength="16" class="tdCent textUpper" name="txtNumOperacionRCHTR_Cob" />
                                    </td>
                                    <td>
                                        <input type="text" id="txtFechaOperacRCHTR_Cob" name="txtFechaOperacRCHTR_Cob" maxlength="10" class="tdCent" placeholder="dd/mm/yyyy"/> 
                                    </td>
                                </tr>
                            </table>
                        </div>
                    </center>
                    </td>
                    <td class="tdBot tdIzq">
                        <button type="button" id="btnBuscarRCHTR_Cob" name="btnBuscarRCHTR_Cob" title="BUSCAR CHEQUE">BUSCAR</button>
                    </td>
                    </tr>
                    </tbody>
                </table>
                <br/>
                <hr/>
                <div class="mensaje"><span id="mensajeRCHTR_Cob" class="lbinfo">SELECCIONE PAR&Aacute;METROS</span></div>
                <hr/>
                <br/>
                <div id="tabsRCHTR_Cob" align="center" class="h380px w85">
                    <ul>
                        <li><a href="#tabs-1_RCHTR_Cob">Datos Generales</a></li>
                    </ul>
                    <div id="tabs-1_RCHTR_Cob">
                        <table width="w95" align="center" id="tablaDatosGeneralesRCHTR_Cob" cellspacing="5">
                            <thead>
                                <tr>
                                    <th class="w20"></th><th class="w25"></th><th class="w20"></th><th class="w35"></th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr class="regimenRCHTR_Cob">
                                    <td class="retencionRCHTR_Cob"><label for="txtNumeroDocRCHTR_Cob">(*) N° DOCUMENTO</label></td>
                                    <td class="retencionRCHTR_Cob">
                                        <input id="txtNumeroDocRCHTR_Cob" class="tdCent" type="text"  name="txtNumeroDocRCHTR_Cob" size="25" maxlength="15" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');"/>
                                    </td>
                                    <td class="tdCent retencionRCHTR_Cob">
                                        <input type="checkbox" id="chkEsJudicialRCHTR_Cob" name="chkEsJudicialRCHTR_Cob" value="0" class="tdMid"/><label for="chkEsJudicialRCHTR_Cob" class="tdMid">ES JUDICIAL</label>                                        
                                    </td>
                                    <td><label for="txtNumeroExpedienteRCHTR_Cob" class="judicialRCHTR_Cob">(*) N° EXPEDIENTE</label>
                                        <input id="txtNumeroExpedienteRCHTR_Cob" class="tdCent judicialRCHTR_Cob" type="text"  name="txtNumeroExpedienteRCHTR_Cob" size="20" maxlength="15" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                    </td>
                                </tr>
                                <tr>
                                    <td ><label for="txtMontoRCHTR_Cob">(*) MONTO</label></td>
                                    <td>
                                        <input id="txtMontoRCHTR_Cob" class="tdDer" type="text"  name="txtMontoRCHTR_Cob" size="17" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                    </td>
                                    <td class="tdDer">
                                        <label for="txtFechaEmisionRCHTR_Cob" class="compChequeRCHTR_Cob compRegistroRCHTR_Cob">(*)FECHA EMISI&Oacute;N</label>
                                        <label for="txtIdBancoEmpresaCtaCteRCHTR_Cob" class="compTrasferenciaRCHTR_Cob compRegistroRCHTR_Cob">(*)CUENTA</label>
                                    </td>
                                    <td>
                                        <input id="txtFechaEmisionRCHTR_Cob" class="tdCent compChequeRCHTR_Cob compRegistroRCHTR_Cob" type="text" name="txtFechaEmisionRCHTR_Cob" size="17" placeholder="dd/mm/yyyy">
                                        <input type="text" name="txtIdBancoEmpresaCtaCteRCHTR_Cob" id="txtIdBancoEmpresaCtaCteRCHTR_Cob" size="3" maxlength="5" class="tdCent compRegistroRCHTR_Cob compTrasferenciaRCHTR_Cob"/>
                                        <input type="text" name="txtDescBancoEmpresaCtaCteRCHTR_Cob" id="txtDescBancoEmpresaCtaCteRCHTR_Cob" size="20" readonly="true" class="compTrasferenciaRCHTR_Cob compRegistroRCHTR_Cob"/>
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdTop"><label for="txtObservacionesRCHTR_Cob">OBSERVACIONES</label> </td>
                                    <td colspan="3">
                                        <textarea id="txtObservacionesRCHTR_Cob" name="txtObservacionesRCHTR_Cob" rows="2" cols="75" class="textUpper"></textarea>
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </div>
                <br/>
                <div>
                    <button type="button" id="btnRecargarRCHTR_Cob">NUEVO</button>&ensp;
                    <button type="button" id="btnRegistrarChequeTransferenciaRCHTR_Cob" name="btnRegistrarChequeTransferenciaRCHTR_Cob" title="REGISTRAR">REGISTRAR</button>&ensp;
                    <button type="button" id="btnRegresarRCHTR_Cob" name="btnRegresarRCHTR_Cob">REGRESAR</button>&ensp;
                    <input type="hidden" id="txtHIdCorrChequeTransferenciaRCHTR_Cob" name="txtHIdCorrChequeTransferenciaRCHTR_Cob" />
                    <input type="hidden" id="idFlujoRCHTR_Cob" value="${flowExecutionUrl}">
                    <input type="hidden" name="txtHIdTipoChequeRCHTR_Cob" id="txtHIdTipoChequeRCHTR_Cob" value="${idTipoChtT}"/>
                </div>
            </div>
        </div>
    </div>
</div>
<div id="dialog-nuevoRCHTR_Cob">
</div>
<div id="dialog-registrarChequeTransferenciaRCHTR_Cob">
</div>
<script type="text/javascript">
    var listasTORCHTR_Cob = {
        listaBancosEmpresa: ${listaBancosEmpresa},
        listaTipoChequeTransferencia: ${listaTipoChequeTransferencia},
        listaBancosEmpresaCtaCte: ${listaBancosEmpresaCtaCte}
    };
    var fechaActual = '${fechaActual.getFecha()}';
    inicializar_cob_registrarChequeTransferencia();
    $().ready(function () {
        after_ready_cob_registrarChequeTransferencia();
    });
</script>