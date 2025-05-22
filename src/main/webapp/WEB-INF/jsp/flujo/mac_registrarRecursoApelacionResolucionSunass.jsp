<%-- 
    Document   : mac_registrarRecursoApelacionResolucionSunass
    Created on : 25/11/2013, 03:12:48 PM
    Author     : edwinrogger
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div>
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO RESOLUCI&Oacute;N SUNASS</p>        
            <div id="divContainerRegistrarRecursoApelacionResolucionSunass">
                <div>
                    <table>
                        <tr><td>N&Uacute;MERO RECLAMO</td>
                            <td class="tdCent"><input type="text" name="txtMacNumReclamoRARS_mac" id="txtMacNumReclamoRARS_mac" size="10" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                            <td><button id="btnBuscarMacResolApelada" name="btnBuscarMacResolApelada" type="button">BUSCAR</button> </td>
                        </tr>
                    </table>
                    <hr/>
                    <div id="mensajeRARS_Mac" class="mensaje">
                        <span class="lbinfo">INGRESE RESOLUCI&Oacute;N APELADA</span>
                    </div>
                    <hr/>
                    <br/>
                    <div class="w100" align="right">
                        <table class="w75 tdCent">
                            <tr>
                                <td class="tdIzq">Suministro</td>
                                <td class="tdIzq">
                                    <label id="lblSuministroSAS_Mac" class="txtLabel label_RRARS_MAC"></label>
                                </td>
                            </tr>
                            <tr>
                                <td class="tdIzq">Parte Accionante</td>
                                <td class="tdIzq">
                                    <label id="lblParteAccionanteSAS_Mac" class="txtLabel label_RRARS_MAC"></label>
                                </td>
                            </tr>
                            <tr>
                                <td class="tdIzq">Empresa Prestadora</td>
                                <td class="tdIzq">
                                    <label id="lblEmpPrestadoraSAS_Mac" class="txtLabel label_RRARS_MAC"></label>
                                </td>
                            </tr>
                            <tr>
                                <td class="tdIzq">N&uacute;mero de Reclamo</td>
                                <td class="tdIzq"><label id="lblNumeroReclamoSAS_Mac" class="txtLabel label_RRARS_MAC"></label></td>
                            </tr>
                            <tr>
                                <td class="tdIzq">Fecha Reclamo</td>
                                <td class="tdIzq"><label id="lblFechaReclamoSAS_Mac" class="txtLabel label_RRARS_MAC"></label></td>
                            </tr>
                            <tr>
                                <td class="tdIzq">N&uacute;mero de Apelaci&oacute;n</td>
                                <td class="tdIzq"><label id="lblNumeroApelacionSAS_Mac" class="txtLabel label_RRARS_MAC"></label></td>
                            </tr>
                            <tr>
                                <td class="tdIzq">Fecha Apelaci&oacute;n</td>
                                <td class="tdIzq"><label id="lblFechaRecursoApelacionSAS_Mac" class="txtLabel label_RRARS_MAC"></label></td>
                            </tr>
                            <tr>
                                <td class="tdIzq">Res. Apelada</td>
                                <td class="tdIzq"><label id="lblResolucionApeladaSAS_Mac" class="txtLabel label_RRARS_MAC"></label></td>
                            </tr>                            
                            <tr>
                                <td class="tdIzq">Ubicaci&oacute;n Predio</td>
                                <td class="tdIzq">
                                    <label id="lblUbicacionConexionSAS_Mac" class="txtLabel label_RRARS_MAC"></label>
                                </td>                        
                            </tr>                            
                            <tr>
                                <td class="tdIzq">Direcci&oacute;n Notificar</td>
                                <td class="tdIzq">
                                    <label id="lblDireccionSAS_Mac" class="txtLabel label_RRARS_MAC"></label>
                                </td>
                            </tr>
                        </table>
                    </div>
                    <br/>
                    <div id="tabsCSA_Mac" class="h380px w95" >
                        <ul>
                            <li><a id="tSolDatosBasicosSAS_Mac" href="#tabsDatosBasicosSolAS_Mac">Datos B&aacute;sicos</a></li>
                            <li><a id="tSolArticulosSAS_Mac" href="#tabsArticulosSolAS_Mac">Art&iacute;culos</a></li>                    
                        </ul>
                        <div id="tabsDatosBasicosSolAS_Mac" >
                            <%--<c:import url="mac_registrarDatosBasicosSolicitudApelacion.jsp"/>--%>
                            <div>
                                <table cellpadding="2" class="center">
                                    <tr>
                                        <td class="tdCent tdIzq" width="70px">(*)&nbsp;N&uacute;mero</td>
                                        <td class="tdCent tdIzq"><input type="text" id="txtNumeroSAS_Mac" name="txtNumeroSAS_Mac" class="tdCent input_text_RRARS_MAC" size="10" disabled="disabled" onkeydown="return permiteOnkeyDown(event, 'num')" /> </td>
                                        <td class="tdCent tdIzq" width="70px">(*) A&ntilde;o</td>
                                        <td class="tdCent tdIzq"><input type="text" id="txtAnioSAS_Mac" class="tdCent input_text_RRARS_MAC" name="txtAnioSAS_Mac" size="10" disabled="disabled" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="4"/> </td>            
                                        <td class="tdCent tdIzq">(*) Sala </td>
                                        <td class="tdCent tdIzq" width="127px"><input type="text" id="txtIdTipoSalaRAS_Mac" class="tdCent input_text_RRARS_MAC" name="txtIdTipoSalaRAS_Mac" align="center" size="2" disabled="disabled"/> <input type="text" id="txtDescTipoSalaRAS_Mac" class="tdCent input_text_RRARS_MAC" name="txtDescTipoSalaRAS_Mac" disabled="disabled" align="center" size="12"/></td>            
                                    
                                        
                                    </tr>
                                    <tr>
                                        
                                        <td class="tdCent tdIzq" width="70px">(*) Fecha Emisi&oacute;n:</td>
                                        <td class="tdCent tdIzq"><input type="text" id="txtFechaEmisionRAS_Mac" class="tdCent input_text_RRARS_MAC" name="txtFechaEmisionRAS_Mac" disabled="disabled" align="center" size="10"/></td>            
                                    
                                        <td class="tdCent tdIzq" width="70px">(*) Fecha Recepci&oacute;n:</td>
                                        <td class="tdCent tdIzq"><input type="text" id="txtFechaRecepcionRAS_Mac" class="tdCent input_text_RRARS_MAC" name="txtFechaRecepcionRAS_Mac" disabled="disabled" align="center" size="10"/></td>            
                                        <td></td>
                                        <td></td>
                                    </tr>
                                    <tr>
                                        <td class="tdTop tdIzq">(*) Visto</td>
                                        <td class="tdTop tdIzq" colspan="5"><textarea rows="1" class="input_text_RRARS_MAC" cols="97" id="txtVistoRAS_Mac" name="txtVistoRAS_Mac" disabled="disabled"></textarea></td>
                                    </tr>
                                    <tr>
                                    <tr>
                                        <td class="tdTop tdIzq">(*) Materia Controvertida</td>
                                        <td class="tdTop tdIzq" colspan="5"><textarea rows="1" class="input_text_RRARS_MAC" cols="97" id="txtMateriaControvertidaRAS_Mac" name="txtMateriaControvertidaRAS_Mac" disabled="disabled"></textarea></td>
                                    </tr>
                                    <tr>
                                    <tr>
                                        <td class="tdTop tdIzq">(*) An&aacute;lisis</td>
                                        <td class="tdTop tdIzq" colspan="5"><textarea rows="7" class="input_text_RRARS_MAC" cols="97" id="txtAnalisisRAS_Mac" name="txtAnalisisRAS_Mac" disabled="disabled"></textarea></td>
                                    </tr>
                                    <tr>
                                        <td><br></td>
                                    </tr>
                                    <tr>
                                        <td class="tdTop tdIzq" >Observaci&oacute;n</td>
                                        <td class="tdTop tdIzq" colspan="5"><textarea rows="5" class="input_text_RRARS_MAC" cols="97" id="txtObservacionSAS_Mac" name="txtObservacionSAS_Mac" disabled="disabled"></textarea></td>
                                    </tr>
                                </table>
                            </div>
                        </div>
                        <div id="tabsArticulosSolAS_Mac" align="center" >
                            <c:import url="mac_registrarArticulosSolicitudApelacion.jsp"/>
                        </div
                    </div>
                </div>
            </div>

            <br/>
            <table>
                <tr>
                    <td colspan="2"><button id="btnRegistrarRARS_mac" name="btnRegistrarRARS_mac" type="button" disabled="disabled">GUARDAR</button></td>
                    <td colspan="2"><button id="btnImprimirRARS_mac" name="btnImprimirRARS_mac" type="button" disabled="disabled">IMPRIMIR</button></td>
                </tr>
            </table>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaGuardarSAS_mac"></div>
<input type="hidden" id="hidNumArtSAS_Mac" />
<input type="hidden" id="hidResolucionApelada"/>
<input type="hidden" id="hidFechaHoraInicioAtencionRARS_mac">
<script type="text/javascript">
    var listaSalasSunass =${listaSalasSunass};
    inicializa_mac_registrarRecursoApelacionResolucionSunass();
    $(document).ready(function () {
        after_mac_registrarRecursoApelacionResolucionSunass();
    });
</script>