<%-- 
    Document   : cat_respuestaCambioTitular
    Created on : 2012, 11:45:39 AM
    Author     : pablojesus
--%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divpadreRCT_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">EVALUAR/EJECUTAR SOLICITUD - CAMBIO DE NOMBRE Y RAZON SOCIAL</p>                    
            <div>
                N&Uacute;MERO DE SOLICITUD
                <input type="text" id="txtNumSolicitudRCT_Cat" name="txtNumSolicitudRCT_Cat" size="40" maxlength="9"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                &nbsp;<button type="button" id="btnBuscarSolicitudRCT_Cat" name="btnBuscarSolicitudRCT_Cat" >BUSCAR</button>
            </div>
            <br/><hr/>
            <div id="mensajeRCT_Cat" class="mensaje">
                <span class="lbinfo"></span>
            </div>
            <hr/><br/>            
            <div >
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
                            <td><input type="text" class="txtLabel dsRCT_Cat" id="txtNumInscripRCT_Cat" name="txtNumInscripRCT_Cat" disabled/></td>
                            <td class="tdIzq">Cod. catastral</td>
                            <td><input type="text" class="txtLabel dsRCT_Cat" id="txtCodCatRCT_Cat" name="txtCodCatRCT_Cat" disabled /></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Cliente Actual</td>
                            <td colspan="3"><input type="text" class="txtLabel dsRCT_Cat" id="txtNombreRCT_Cat" name="txtNombreRCT_Cat" disabled/></td>
                        </tr>                    
                        <tr>
                            <td class="tdIzq">Direcci&oacute;n del predio</td>
                            <td colspan="3"><input type="text" class="txtLabel dsRCT_Cat" id="txtDirRCT_Cat" name="txtDirRCT_Cat" disabled /></td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div id="tabsSumiRCT_Cat">
                <div class="w80 tdIzq">
                    <strong> Datos de la Solicitud</strong>
                    <hr>
                </div>
                <table  class="w80 tdCent">
                    <thead>
                        <tr><th class="w15"><th class="w30"></th><th class="w15"></th><th class="w35"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq">Nro solicitud</td>
                            <td><input type="text" class="txtLabel dsRCT_Cat" id="txtNumSolRCT_Cat" name="txtNumSolRCT_Cat" disabled/></td>                        
                        </tr>
                        <tr>
                            <td class="tdIzq">Solicitante</td>
                            <td colspan="3"><input type="text" class="txtLabel dsRCT_Cat" id="txtSolicitanteRCT_Cat" name="txtSolicitanteRCT_Cat" disabled/></td>
                        </tr>    
                        <tr id="trHEstSoliRCT_Cat">
                            <td class="tdIzq">Establecimiento</td>
                            <td colspan="3"><input type="text" class="txtLabel dsRCT_Cat" id="txtEstablecimientoRCT_Cat" name="txtEstablecimientoRCT_Cat" disabled/></td>
                        </tr>    
                        <tr>
                            <td class="tdIzq">Nro Documento</td>
                            <td colspan="3"><input type="text" class="txtLabel dsRCT_Cat" id="txtNumDocRCT_Cat" name="txtNumDocRCT_Cat" disabled /></td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div id="divRdosRCT_Cat">
                <input type="radio" id="rdoAceptarSolicitudRCT_Cat" name="rdoRptaSolicitudRCT_Cat" disabled>
                <label for="rdoAceptarSolicitudRCT_Cat">ACEPTAR</label>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                <input type="radio" id="rdoDenegarSolicitudRCT_Cat" name="rdoRptaSolicitudRCT_Cat" disabled>
                <label for="rdoDenegarSolicitudRCT_Cat">DENEGAR</label>
                <br/><br/>
                RAZÓN (SE ANEXARÁ EN LA DERIVACIÓN AUTOMÁTICA)
                <br/>
                <textarea id="txtRazonRCT_Cat" cols="65" rows="4"></textarea>
            </div>
            <br/>
            <br/>
            <div class="tdCent w100">                 
                <button type="button" id="btnNuevoRCT_Cat" name="btnNuevoRCT_Cat">NUEVO</button>&nbsp;&nbsp;&nbsp;
                <button type="button" id="btnAceptarRCT_Cat" name="btnAceptarRCT_Cat">RESPONDER </button>
                <button type="button" id="btnCambiarRCT_Cat" name="btnCambiarRCT_Cat">CAMBIAR TITULAR </button>&nbsp;&nbsp;&nbsp;
                <security:authorize access="hasAuthority('PERFIL_CAT_ATESOL')">
                    <button type="button" id="btnAtenderSolicitudRCT_Cat" name="btnAtenderSolicitudRCT_Cat">DERIVAR SOLICITUD</button>&nbsp;&nbsp;&nbsp;
                </security:authorize> 
                <button type="button" id="btnSalirRCT_Cat" name="btnSalirRCT_Cat" >SALIR</button>
            </div>
            <input type="hidden" id="idFlujoRCT_Cat" name="idFlujoRCT_Cat" value="${flowExecutionUrl}"> 
            <input type="hidden" id="txtHNumSolicitudRCT_Cat" name="txtHNumSolicitudRCT_Cat" value="">             
        </div>
    </div>
    <div id="dialog-GuardarRCT_Cat"></div>
    <div id="dialog-GuardarCambioRCT_Cat"></div>
</div>
<script>    
    $(document).ready(function() {
        iniciar_cat_respuestaCambioTitular();        
    });
</script>