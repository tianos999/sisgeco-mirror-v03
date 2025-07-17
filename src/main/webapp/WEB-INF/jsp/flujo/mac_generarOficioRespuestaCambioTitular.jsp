<%-- 
    Document   : mac_generarOficioRespuestaCambioTitular
    Created on : 2012, 04:58:47 PM
    Author     : pablojesus
--%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<div id="divpadreGORCT_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERAR OFICIO DE RESPUESTA PARA CAMBIO DE TITULAR</p>                                
            <div>
                N&Uacute;MERO DE SOLICITUD
                <input type="text" id="txtNumSolicitudGORCT_Mac" name="txtNumSolicitudGORCT_Mac" size="40" maxlength="9"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                &nbsp;<button type="button" id="btnBuscarSolicitudGORCT_Mac" name="btnBuscarSolicitudGORCT_Mac" >BUSCAR</button>
            </div>
            <br/>
            <hr/>
            <div id="mensajeGORCT_Mac" class="mensaje">
                <span class="lbinfo"></span>
            </div>
            <hr/>
            <br/>
            <div id="tabsSumiGORCT_Mac">
                <div class="w80 tdIzq">
                    <strong> Datos del Suministro</strong>
                    <hr>
                </div>
                <table  class="w80 tdCent">
                    <thead>
                        <tr><th class="w15"><th class="w30"></th><th class="w15"></th><th class="w35"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq">Suministro</td>
                            <td><input type="text" class="txtLabel dsGORCT_Mac" id="txtNumInscripGORCT_Mac" name="txtNumInscripGORCT_Mac" disabled/></td>
                            <td class="tdIzq">Cod. catastral</td>
                            <td><input type="text" class="txtLabel dsGORCT_Mac" id="txtCodCatGORCT_Mac" name="txtCodCatGORCT_Mac" disabled /></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Cliente Actual</td>
                            <td colspan="3"><input type="text" class="txtLabel dsGORCT_Mac" id="txtNombreGORCT_Mac" name="txtNombreGORCT_Mac" disabled/></td>
                        </tr>                    
                        <tr>
                            <td class="tdIzq">Direcci&oacute;n del predio</td>
                            <td colspan="3"><input type="text" class="txtLabel dsGORCT_Mac" id="txtDirGORCT_Mac" name="txtDirGORCT_Mac" disabled /></td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div id="tabsSumiGORCT_Mac">
                <div class="w80 tdIzq">
                    <strong> Datos de la solicitud</strong>
                    <hr>
                </div>
                <table  class="w80 tdCent">
                    <thead>
                        <tr><th class="w15"><th class="w30"></th><th class="w15"></th><th class="w35"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq">Nro solicitud</td>
                            <td><input type="text" class="txtLabel dsGORCT_Mac" id="txtNumSolGORCT_Mac" name="txtNumSolGORCT_Mac" disabled/></td>                        
                        </tr>
                        <tr>
                            <td class="tdIzq">Solicitante</td>
                            <td colspan="3"><input type="text" class="txtLabel dsGORCT_Mac" id="txtSolicitanteGORCT_Mac" name="txtSolicitanteGORCT_Mac" disabled/></td>
                        </tr>                    
                        <tr>
                            <td class="tdIzq">Establecimiento</td>
                            <td colspan="3"><input type="text" class="txtLabel dsGORCT_Mac" id="txtEstablecimientoGORCT_Mac" name="txtEstablecimientoGORCT_Mac" disabled/></td>
                        </tr>                    
                        <tr>
                            <td class="tdIzq">Nro Documento</td>
                            <td colspan="3"><input type="text" class="txtLabel dsGORCT_Mac" id="txtNumDocGORCT_Mac" name="txtNumDocGORCT_Mac" disabled /></td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div>
                <div class="w80 tdIzq">
                    <strong>Respuesta</strong>
                    <hr>
                </div>
                <table  class="w80">
                    <thead>
                        <tr><th class="w100"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq">
                                <label id="lblRespuestaGORCT_Mac" class="mensaje"></label>                        
                            </td>
                        </tr> 
                        <tr>
                            <td class="tdIzq">
                                Observaciones: 
                                <br>
                                <textarea id="txtObservacionesGORCT_Mac" cols="100" rows="2" class="textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car');" disabled></textarea>
                            </td>
                        </tr> 
                    </tbody>
                </table>
            </div>
            <br/>
            <br/>
            <div class="tdCent w100">                 
                <button type="button" id="btnNuevoGORCT_Mac" name="btnNuevoGORCT_Mac">NUEVO</button>&nbsp;&nbsp;&nbsp;
                <button type="button" id="btnAceptarGORCT_Mac" name="btnAceptarGORCT_Mac"> GENERAR </button>&nbsp;&nbsp;&nbsp;
                <security:authorize access="hasAuthority('PERFIL_MAC_ATESOL')">
                    <button type="button" id="btnAtenderSolicitudGORCT_Mac" name="btnAtenderSolicitudGORCT_Mac">DERIVAR SOLICITUD</button>&nbsp;&nbsp;&nbsp;
                </security:authorize> 
                <button type="button" id="btnImprimirGORCT_Mac" name="btnImprimirGORCT_Mac" >IMPRIMIR OFICIO</button>&nbsp;&nbsp;&nbsp;
                <button type="button" id="btnSalirGORCT_Mac" name="btnSalirGORCT_Mac" >SALIR</button>
            </div>                    
        </div>
        <div>
            <input type="hidden" id="idFlujoGORCT_Mac" name="idFlujoGORCT_Mac" value="${flowExecutionUrl}"> 
            <input type="hidden" id="txtHNumSolicitudGORCT_Mac" name="txtHNumSolicitudGORCT_Mac">             
            <input type="hidden" id="txtHOficioAnioGORCT_Mac" name="txtHOficioAnioGORCT_Mac" >             
            <input type="hidden" id="txtHOficioNumeroGORCT_Mac" name="txtHOficioNumeroGORCT_Mac">     
        </div>
    </div>
    <div id="dialog-GuardarGORCT_Mac"></div>
</div>
<script>    
    $(document).ready(function() {
        iniciar_mac_generarOficioRespuestaCambioTitular();
    });
</script>