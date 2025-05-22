<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<c:set var="esNuevo"  value="${toCisterna == null? true:false}"></c:set>
<div id="divMCPD_Mac">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            
            <c:if test="${not esNuevo}">
                <p class="titulo1 ui-widget-header ui-corner-all">ACTUALIZAR CISTERNA</p>
            </c:if>
            <c:if test="${esNuevo}">
                <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DE CISTERNA</p>
            </c:if>
            <hr /><div class="mensaje" id="mensajeMCPD_Mac"><span class="lbinfo">INGRESE LOS DATOS PARA REGISTRAR LA CISTERNA</span></div><hr />
            <div class="w75 center" id="divFormularioRegCisternaMCPD_Mac">               
                <table>
                    <thead>
                        <tr><th class="w25"></th><th class="w25"></th><th class="w25"></th><th class="w25"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td><label for="idCisternaMCPD_Mac">(*)ID CISTERNA</label></td>
                            <td colspan="3">                              
                                <input type="text" class="txtLabel w100 tdIzq" disabled size="20" name="idCisternaMCPD_Mac" id="idCisternaMCPD_Mac" />
                            </td>
                        </tr>                                           
                        <tr>
                            <td><label for="txtIdMedioDespachoMCPD_Mac">(*)MEDIO DESPACHO</label></td>
                            <td colspan="3">
                                <input type="text" name="txtIdMedioDespachoMCPD_Mac" id="txtIdMedioDespachoMCPD_Mac" class="tdCent textUpper w10"/> 
                                <input type="text" name="txtDescMedioDespachoMCPD_Mac" id="txtDescMedioDespachoMCPD_Mac" class="textUpper w60" disabled readonly /> 
                            </td>
                        </tr>                       
                        <tr>
                            <td><label for="txtPlacaMCPD_Mac">(*)PLACA</label></td>
                            <td ><input type="text" name="txtPlacaMCPD_Mac" id="txtPlacaMCPD_Mac" class="w80 textUpper tdCent" maxlength="9"/> </td>
                            <td><label for="txtTarjetaPropiedadMCPD_Mac">(*)TARJETA PROPIEDAD</label></td>
                            <td ><input type="text" name="txtTarjetaPropiedadMCPD_Mac" id="txtTarjetaPropiedadMCPD_Mac" class="w85 textUpper tdCent" maxlength="15"/> </td>
                        </tr>                       
                        <tr>
                            <td ><label for="txtNumCertifDesinfeccionMCPD_Mac">(*)N&deg; CERT DESINFECCI&Oacute;N</label></td>
                            <td colspan="3"><input type="text" name="txtNumCertifDesinfeccionMCPD_Mac" id="txtNumCertifDesinfeccionMCPD_Mac" class="w50 textUpper tdCent" maxlength="15"/> </td>
                        </tr>                       
                        <tr>
                            <td><label for="txtFecEmisionCertifMCPD_Mac">(*)FEC. EMISI&Oacute;N CERT.</label></td>
                            <td ><input type="text" name="txtFecEmisionCertifMCPD_Mac" id="txtFecEmisionCertifMCPD_Mac" class="w80 tdCent" placeholder="dd/mm/yyyy"/> </td>
                            <td><label for="txtFecCaducidadCertifMCPD_Mac">(*)FEC. CADUCIDAD CERT.</label></td>
                            <td ><input type="text" name="txtFecCaducidadCertifMCPD_Mac" id="txtFecCaducidadCertifMCPD_Mac" class="w80 tdCent" placeholder="dd/mm/yyyy"/> </td>
                        </tr>
                        <tr>
                            <td ><label for="txtNumAutorizSanitariaMCPD_Mac">(*)N&deg; AUTORIZ. SANITARIA</label></td>
                            <td colspan="3"><input type="text" name="txtNumAutorizSanitariaMCPD_Mac" id="txtNumAutorizSanitariaMCPD_Mac" class="w50 textUpper tdCent" maxlength="15"/> </td>
                        </tr>
                    </tbody>
                </table>
                <br>
                <div>
                    <button type="button" class="tdCent" id="btnGuardarMCPD_Mac" name="btnGuardarMCPD_Mac" >GUARDAR</button>&nbsp;&nbsp;
                    <button type="button" class="tdCent" id="btnRegresarMCPD_Mac" name="btnRegresarMCPD_Mac" >REGRESAR</button>&nbsp;  &nbsp;                              
                    <button type="button" class="tdCent" id="btnCancelarMCPD_Mac" name="btnCancelarMCPD_Mac" >CERRAR</button>
                </div>
            </div>
        </div>
    </div>
</div>
<input type="hidden" name="idFlujoMCPD_Mac" id="idFlujoMCPD_Mac" value="${flowExecutionUrl}" />

<div id="dialog-ConfirmaGuardarMCPD_Mac">
</div>
<script type="text/javascript">    
    var esNuevaCisterna = ${esNuevo};
    var listasTOMCPD_Mac = {
        listaTipoMedioDespacho: ${listaTipoMedioDespacho}
    };
    var fechaActual = '${fechaActual.getFecha()}';
    var toCisterna = '${toCisterna}';
    $(document).ready(function(){
        inicializar_mac_mantenimientoCisternaPlacasDetalle();
    });    
</script>
