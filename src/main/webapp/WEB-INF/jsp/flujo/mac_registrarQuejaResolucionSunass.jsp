<%-- 
    Document   : mac_registrarQuejaResolucionSunass
    Created on : 25/11/2013, 03:12:48 PM
    Author     : eyler cruz
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div>
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO RESOLUCION SUNASS DE QUEJA</p>        
            <div id="divContainerRegistrarQuejaResolucionSunass">
                <div>
                    <input type="radio"  id="rdoReclamoRQRS_Mac"  name="rdoQuejaComercialRQRS_Mac" checked value="1" class="clReclamoInformacionRQRS_Mac" /><label  class="etiqueta">RECLAMO</label>                        
                    <input type="radio"  id="rdoProblemaRQRS_Mac"  name="rdoQuejaComercialRQRS_Mac"  value="3" class="clReclamoInformacionRQRS_Mac" /><label  class="etiqueta">PROBLEMA</label>
                </div>
                <div>
                    <table>
                        <tr><td><label id="lblNumReclamoProblema">N&Uacute;MERO RECLAMO</label></td>
                            <td class="tdCent"><input type="text" name="txtNumRecPro_mac" id="txtNumRecPro_mac" size="10" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                            <td><button id="btnBuscarMacResolQueja" name="btnBuscarMacResolQueja" type="button">BUSCAR</button> </td>
                        </tr>
                    </table>
                    <hr/>
                    <div id="mensajeRQRS_Mac" class="mensaje">
                        <span class="lbinfo">INGRESE NUMERO DE RECLAMO O PROBLEMA</span>
                    </div>
                    <hr/>
                    <br/>
                    <div class="w100" align="right">
                        <table class="w75 tdCent">
                            <tr>
                                <td class="tdIzq">N° queja</td>
                                <td class="tdIzq">
                                    <label id="lblNumQuejaRQRS_Mac" class="txtLabel label_RQRS_Mac"></label>
                                </td>
                            </tr>
                            <tr>
                                <td class="tdIzq">Fecha queja</td>
                                <td class="tdIzq">
                                    <label id="lblFechaQuejaRQRS_Mac" class="txtLabel label_RQRS_Mac"></label>
                                </td>
                            </tr>
                            <tr>
                                <td class="tdIzq">Suministro</td>
                                <td class="tdIzq">
                                    <label id="lblSuministroRQRS_Mac" class="txtLabel label_RQRS_Mac"></label>
                                </td>
                            </tr>
                            <tr>
                                <td class="tdIzq" ><label id="lblNumPro">N&uacute;mero de Reclamo</label></td>
                                <td class="tdIzq"><label id="lblNumeroReclamoProblemaRQRS_Mac" class="txtLabel label_RQRS_Mac"></label></td>
                            </tr>
                            <tr>
                                <td class="tdIzq" id="lblfechaPR">Fecha Reclamo</td>
                                <td class="tdIzq"><label id="lblFechaReclamoProblemaRQRS_Mac" class="txtLabel label_RQRS_Mac"></label></td>
                            </tr>
                            <tr>
                                <td class="tdIzq">Cliente</td>
                                <td class="tdIzq"><label id="lblClienteRQRS_Mac" class="txtLabel label_RQRS_Mac"></label></td>
                            </tr>
                            <tr>
                                <td class="tdIzq">Dni</td>
                                <td class="tdIzq"><label id="lblDniClienteRQRS_Mac" class="txtLabel label_RQRS_Mac"></label></td>
                            </tr>
                            <tr>
                                <td class="tdIzq">Email</td>
                                <td class="tdIzq"><label id="lblEmailClienteRQRS_Mac" class="txtLabel label_RQRS_Mac"></label></td>
                            </tr>                            
                        </table>
                    </div>
                    <br/>
                    <div id="tabsCRQ_Mac" class="h380px w95" >
                        <ul>
                            <li><a id="tSolDatosBasicosRQRS_Mac" href="#tabsDatosBasicosRQRS_Mac">Datos B&aacute;sicos</a></li>
                            <li><a id="tSolArticulosRQRS_Mac" href="#tabsArticulosRQRS_Mac">Art&iacute;culos</a></li>
                            <li><a id="tSolRefacturacionRQRS_Mac" href="#tabsRefacturacionRQRS_Mac">Refacturar</a></li>                    
                        </ul>
                        <div id="tabsDatosBasicosRQRS_Mac" >
                            <%--<c:import url="mac_registrarDatosBasicosSolicitudApelacion.jsp"/>--%>
                            <div>
                                <table cellpadding="2" class="center">
                                    <tr>
                                        <td class="tdCent tdIzq" width="70px">(*)&nbsp;N&uacute;mero</td>
                                        <td class="tdCent tdIzq"><input type="text" id="txtNumeroRQRS_Mac" name="txtNumeroRQRS_Mac" class="tdCent input_text_RQRS_Mac" size="10" disabled="disabled" onkeydown="return permiteOnkeyDown(event, 'num')" /> </td>
                                        <td class="tdCent tdIzq" width="70px">(*) A&ntilde;o</td>
                                        <td class="tdCent tdIzq"><input type="text" id="txtAnioRQRS_Mac" class="tdCent input_text_RQRS_Mac" name="txtAnioRQRS_Mac" size="10" disabled="disabled" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="4"/> </td>            
                                        <td class="tdCent tdIzq">(*) Sala </td>
                                        <td class="tdCent tdIzq" width="127px"><input type="text" id="txtIdTipoSalaRQRS_Mac" class="tdCent input_text_RQRS_Mac" name="txtIdTipoSalaRQRS_Mac" align="center" size="2" disabled="disabled"/> <input type="text" id="txtDescTipoSalaRQRS_Mac" class="tdCent" name="txtDescTipoSalaRQRS_Mac" disabled="disabled" align="center" size="12"/></td>            


                                    </tr>
                                    <tr>

                                        <td class="tdCent tdIzq" width="70px">(*) Fecha Emisi&oacute;n:</td>
                                        <td class="tdCent tdIzq"><input type="text" id="txtFechaEmisionRQRS_Mac" class="tdCent input_text_RQRS_Mac" name="txtFechaEmisionRQRS_Mac" disabled="disabled" align="center" size="10"/></td>            

                                        <td class="tdCent tdIzq" width="70px">(*) Fecha Recepci&oacute;n:</td>
                                        <td class="tdCent tdIzq"><input type="text" id="txtFechaRecepcionRQRS_Mac" class="tdCent input_text_RQRS_Mac" name="txtFechaRecepcionRQRS_Mac" disabled="disabled" align="center" size="10"/></td>            
                                        <td></td>
                                        <td></td>
                                    </tr>
                                    <tr>
                                        <td class="tdTop tdIzq">(*) Visto</td>
                                        <td class="tdTop tdIzq" colspan="5"><textarea rows="1" class="input_text_RQRS_Mac" cols="97" id="txtVistoRQRS_Mac" name="txtVistoRQRS_Mac" disabled="disabled"></textarea></td>
                                    </tr>
                                    <tr>
                                    <tr>
                                        <td class="tdTop tdIzq">(*) Materia Controvertida</td>
                                        <td class="tdTop tdIzq" colspan="5"><textarea rows="1" class="input_text_RQRS_Mac" cols="97" id="txtMateriaControvertidaRQRS_Mac" name="txtMateriaControvertidaRQRS_Mac" disabled="disabled"></textarea></td>
                                    </tr>
                                    <tr>
                                    <tr>
                                        <td class="tdTop tdIzq">(*) An&aacute;lisis</td>
                                        <td class="tdTop tdIzq" colspan="5"><textarea rows="7" class="input_text_RQRS_Mac" cols="97" id="txtAnalisisRQRS_Mac" name="txtAnalisisRQRS_Mac" disabled="disabled"></textarea></td>
                                    </tr>
                                    <tr>
                                        <td><br></td>
                                    </tr>
                                    <tr>
                                        <td class="tdTop tdIzq" >Observaci&oacute;n</td>
                                        <td class="tdTop tdIzq" colspan="5"><textarea rows="5" class="input_text_RQRS_Mac" cols="97" id="txtObservacionRQRS_Mac" name="txtObservacionRQRS_Mac" disabled="disabled"></textarea></td>
                                    </tr>
                                </table>
                            </div>
                        </div>
                        <div id="tabsArticulosRQRS_Mac" align="center" >
                                <c:import url="mac_registrarArticulosSolicitudQueja.jsp"/>
                        </div>
                        <div id="tabsRefacturacionRQRS_Mac" align="center" >
                                <c:import url="mac_registrarRefacturacionesQueja.jsp"/>
                        </div>
                    </div>
                </div>
            </div>

            <br/>
            <table>
                <tr>
                    <td colspan="2"><button id="btnRegistrarRQRS_Mac" name="btnRegistrarRQRS_Mac" type="button" disabled="disabled">GUARDAR</button></td>
                    <td colspan="2"><button id="btnImprimirRQRS_Mac" name="btnImprimirRQRS_Mac" type="button" disabled="disabled">IMPRIMIR</button></td>
                </tr>
            </table>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaGuardarRQRS_mac"></div>
<input type="hidden" id="hidNumArtRQRS_Mac" />
<input type="hidden" id="hidNumQuejaRQRS_Mac" />
<input type="hidden" id="hidTipoDocumentoQuejaRQRS_Mac" />
<script type="text/javascript">
    var listaSalasSunass =${listaSalasSunass};
    inicializa_mac_registrarQuejaResolucionSunass();
    $(document).ready(function () {
        after_mac_registrarQuejaResolucionSunass();
    });
</script>