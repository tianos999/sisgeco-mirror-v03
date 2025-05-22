<%-- 
    Document   : mac_aplazarConvenio
    Created on : 06.04.2017 04:19:42 PM
    Author     : Luis Gabriel
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreACS_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SUSPENDER CONVENIO</p> 
            <div>
                SUMINISTRO
                <input type="text" id="txtNumInscripcionACS_Mac" class="claseCajasConsultaACS_Mac tdCent" name="txtNumInscripcionACS_Mac" size="15" maxlength="12" onkeydown=" return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                &nbsp;&nbsp;&nbsp;
                SOLICITANTE 
                <input type="text" id="txtIdTipoSolicitanteACS_Mac" name="txtIdTipoSolicitanteACS_Mac" size="3" class="tdCent claseCajasConsultaACS_Mac" maxlength="5">                
                <input type="text" id="txtDescTipoSolicitanteACS_Mac" name="txtDescTipoSolicitanteACS_Mac" class="claseCajasConsultaACS_Mac" size="20" readonly>
                &nbsp;&nbsp;&nbsp;
                <button id="btnConsultarACS_Mac">CONSULTAR</button>
            </div>
            <br/>
            <hr/>        
            <div id="mensajeACS_Mac" class="mensaje">
                <span class="lbinfo">INGRESE SUMINISTRO Y SOLICITANTE</span>
            </div>
            <hr/>        
            <br/>
            <div class="w100">
                <table class="w95 tdCent" >
                    <thead>
                        <tr>
                            <th class="w15"></th><th class="w10"></th>
                            <th class="w15"></th><th class="w10"></th>                                
                            <th class="w10"></th><th class="w15"></th>
                            <th class="w10"></th><th class="w15"></th>
                        </tr>
                    </thead>
                    <tbody> 
                        <tr>
                            <td class="tdIzq">Suministro</td>
                            <td class="tdIzq">: <label id="txtHNumInscripcionACS_Mac" class="txtLabel clDatCamposSuspenderConvenioCab_ACS_Mac"/></td>
                            <!--                            <td class="tdIzq">Solicitante</td>
                                                        <td class="tdIzq"><label id="txtHDescTipoSolicitanteACS_Mac" class="txtLabel clDatCamposSuspenderConvenioCab_ACS_Mac" /></td>-->
                            <td class="tdDer">Estado Suministro : </td>
                            <td class="tdIzq"><label id="txtHEstadoSuministroACS_Mac" class="txtLabel clDatCamposSuspenderConvenioCab_ACS_Mac" /></td>
                            <td class="tdDer">Servicios : </td>
                            <td class="tdIzq"><label id="txtHServiciosACS_Mac" class="txtLabel clDatCamposSuspenderConvenioCab_ACS_Mac" /></td>
                            <!--<td></td>-->
                            <!--<td></td>-->
                        </tr>
                        <tr>
                            <td class="tdIzq">Titular Suministro</td>
                            <td class="tdIzq" colspan="7">: <label  id="txtHNombreACS_Mac" class="txtLabel clDatCamposSuspenderConvenioCab_ACS_Mac"/></td>  
                        </tr>
                        <tr>                       
                            <td class="tdIzq">Direcci&oacute;n. predio</td>
                            <td colspan="7" class="tdIzq">: <label  id="txtHDirACS_Mac" class="txtLabel clDatCamposSuspenderConvenioCab_ACS_Mac"/></td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div id="tabsSuspenderConveACS_Mac" class="h380px w95" >
                <ul>                    
                    <li><a id="tSolicitanteACS_Mac" href="#tabsdivSoliInquilinoACS_Mac">Solicitante</a></li>
                    <li><a id="tSolicitanteACS_Mac" href="#tabsdivConveniosACS_Mac">Convenios</a></li>
                    <!-- <li><a id="tDatosExtrasSolicitanteACS_Mac" href="#tabsdivDatosExtrasSolicitanteACS_Mac">Datos Adicionales</a></li> -->
                </ul>                
                <div id="tabsdivSoliInquilinoACS_Mac" class="w95 tdIzq">
                    <!--INICIA -->
                    <table cellspacing="5">
                        <thead>
                            <tr><th class="w15"></th><th class="w25"></th><th class="w15"></th><th class="w25"></th><th class="w15"></th></th></tr>               
                        </thead>
                        <tbody>
                            <tr>
                                <td class="tdIzq">(*)TIPO DOC.</td>
                                <td class="tdIzq">
                                    <input type="text" id="txtIdTipoDocSoliACS_Mac" name="txtIdTipoDocSoliACS_Mac" class="w25 tdCent textUpper clDatCamposSuspenderConvenioSoli_ACS_Mac  tdCent" >
                                    <input type="text" id="txtDescTipoDocSoliACS_Mac" name="txtDescTipoDocSoliACS_Mac"  class="w65 textUpper clDatCamposSuspenderConvenioSoli_ACS_Mac" readonly >
                                </td>
                                <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                                <td ><input type="text" id="txtDocSoliACS_Mac" name="txtDocSoliACS_Mac" class="w100 tdCent clDatCamposSuspenderConvenioSoli_ACS_Mac " onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15"  ></td>
                                <td class="tdCent "><button type="button" id="btnBuscarClienteSoliACS_Mac" name="btnBuscarClienteSoliACS_Mac" >BUSCAR</button></td>
                            </tr>
                            <tr class="trPersonaSoliACS_Mac">
                                <td class="tdIzq">(*)NOMBRES</td>
                                <td class="tdIzq" colspan="3"><input type="text" id="txtNombresSoliACS_Mac" name="txtNombresSoliACS_Mac" maxlength="50" class="w100 textUpper clDatCamposSuspenderConvenioSoli_ACS_Mac clCamposClienteACS_Mac" onkeypress="return permite(event, 'car')" ></td>                
                                <td></td>
                            </tr>
                            <tr class="trPersonaSoliACS_Mac">
                                <td class="tdIzq">(*)AP. PATERNO</td>
                                <td class="tdIzq"><input type="text" id="txtApePatSoliACS_Mac" name="txtApePatSoliACS_Mac" maxlength="20" class="w95 textUpper clDatCamposSuspenderConvenioSoli_ACS_Mac clCamposClienteACS_Mac" onkeypress="return permite(event, 'car')" ></td>
                                <td class="tdIzq">(*)AP. MATERNO</td>
                                <td class="tdIzq"><input type="text" id="txtApeMatSoliACS_Mac" name="txtApeMatSoliACS_Mac" maxlength="20" class="w95 textUpper clDatCamposSuspenderConvenioSoli_ACS_Mac clCamposClienteACS_Mac" onkeypress="return permite(event, 'car')" ></td>
                                <td></td>
                            </tr>
                            <tr class="trInstitucionSoliACS_Mac">
                                <td class="tdIzq">(*)RAZ&Oacute;N SOCIAL</td>
                                <td colspan="3" class="tdIzq"><input  type="text" id="txtRazSocialSoliACS_Mac" name="txtRazSocialSoliACS_Mac" maxlength="50" class="w100 textUpper clDatCamposSuspenderConvenioSoli_ACS_Mac clCamposClienteACS_Mac" onkeypress="return permite(event, 'num_car')" ></td>
                                <td></td>
                            </tr>
                            <tr>
                                <td class="tdIzq">EMAIL</td>
                                <td class="tdIzq"><input type="text" id="txtEmailSoliACS_Mac" name="txtEmailSoliACS_Mac" maxlength="40" class="w95 clDatCamposSuspenderConvenioSoli_ACS_Mac clCamposClienteACS_Mac"  ></td>
                                <td class="tdIzq">TEL&Eacute;FONO</td>
                                    <td class="tdIzq"><input type="text" id="txtTelFijoSoliACS_Mac" name="txtTelFijoSoliACS_Mac" maxlength="10" class="w100 clDatCamposSuspenderConvenioSoli_ACS_Mac clCamposClienteACS_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" ></td>
                            </tr>
                            <tr class="trParaDecJur01ACS_Mac">
                                <td class="tdIzq">(*)TIPO FILIACI&Oacute;N.</td>
                                <td class="tdIzq">
                                    <input type="text" id="txtIdTipoFiliacionSoliACS_Mac" name="txtIdTipoFiliacionSoliACS_Mac" class="w25 tdCent textUpper clDatCamposSuspenderConvenioSoli_ACS_Mac clCamposClienteACS_Mac" >
                                    <input type="text" id="txtDescTipoFiliacionSoliACS_Mac" name="txtDescTipoFiliacionSoliACS_Mac"  class="w65 textUpper clCamposClienteACS_Mac" readonly >
                                </td>
                                <td class="tdIzq tdEspecifique">(*)ESPECIFIQUE</td>
                                <td class="tdIzq tdEspecifique">
                                    <input type="text" id="txtOtroTipoFiliacionSoliACS_Mac" name="txtOtroTipoFiliacionSoliACS_Mac" maxlength="20" class="w100 tdCent textUpper clDatCamposSuspenderConvenioSoli_ACS_Mac clCamposClienteACS_Mac" onkeydown="return permiteOnkeyDown(event, 'car')">
                                </td>
                            </tr>
                            <tr class="trParaDecJur01ACS_Mac">
                                <td class="tdIzq">(*)MOTIVO.</td>
                                <td class="tdIzq" colspan="4">
                                    <textarea  id="txtMotivoACS_Mac" name="txtMotivoACS_Mac"  rows="2" cols="50" maxlength ="100" class="textUpper clDatCamposSuspenderConvenioSoli_ACS_Mac clCamposClienteACS_Mac" onkeydown="return permiteOnkeyDown(event, 'num_car');" tabindex="17" ></textarea>
                                </td>
                            </tr>
                        </tbody>
                    </table>

                    <!--FIN -->
                </div>
                <div id="tabsdivConveniosACS_Mac" class="w95 tdCent">
                    <!--INICIA -->

                    <table class="tdCent" id="listaConvenioParaSuspenderACS_Mac"></table>
                    <div id="plistaConvenioParaSuspenderACS_Mac"></div>
                    <!--FIN -->

                    <div id="divElementosSuspensionACS_Mac" class="tdCent w95">
                        <table class="tdCent w95">
                            <tbody>
                                <tr>
                            <br>
                                    <td>OBSERVACI&Oacute;N : </td>
                                </tr>
                                <tr>
                                    <td><textarea id="txtObservacionACS_Mac" cols="70" rows="2" class="clDatCamposSuspenderConvenioSoli_ACS_Mac textUpper" ></textarea></td>
                                </tr>
                            </tbody> 
                        </table>
                    </div>
                </div>

            </div>

            <br/>  
            <div class="w95">

            </div>                
            <br>
            <!-- <button id="btnRecargarACS_Mac">NUEVO</button> -->
            <button id="btnRegistrarACS_Mac">GUARDAR SUSPENSIÓN DE CONVENIO</button>
            <!--            <button id="btnDescargarACS_Mac">IMPRIMIR CONVENIO</button>-->
            <!--<button id="btnImprimirNotaACS_Mac">IMPRIMIR NOTA</button>-->
            <input type="hidden" id="idFlujoACS_Mac" value="${flowExecutionUrl}">
            <input type="hidden" id="txtHIdTipoConvenioACS_Mac" value="" />
            <input type="hidden" id="txtHIdTipoSolicitanteACS_Mac" value="" />
            <input type="hidden" id="txtHHNumConvenioACS_Mac" value="" />            
            <input type="hidden" id="txtHHNumCorrNotaACS_Mac" value="" />
            <input type="hidden" id="txtHHFlagAutorizaCuotaInicialACS_Mac" value="" />
            <input type="hidden" id="txtHHFlagAutorizaNumeroCuotasACS_Mac" value="" />
            <input type="hidden" id="txtHHFlagPermiteUnReciboACS_Mac" value="" />
        </div>
    </div>
</div>
<div id="dialog-registrarSuspensionConvenioACS_Mac"></div>

<script type="text/javascript">
    var listaMeses;
    $(document).ready(function () {
        var listas = {
            tipoSolicitante: JSON.parse('${listaTipoSolicitanteConvenio}'),
            tipoFiliacion: JSON.parse('${listaTipoFiliacion}'),
            listaTipoDoc: JSON.parse('${listaTipoDocSolicitante}')
        };
        listaMeses =  JSON.parse('${listaMes}');
        inicializar_mac_suspenderConvenio(listas, '${numInscripcion}', '${tipoSolicitante}');
    });
</script>