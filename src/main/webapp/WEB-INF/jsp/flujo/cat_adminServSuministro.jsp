<%-- 
    Document   : cat_adminServSuministro
    Created on : 2012, 08:38:30 AM
    Author     : pablojesus 
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreASS_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">AGREGAR SERVICIO A SUMINISTRO</p>                    
            <div class="tdCent h30px">
                N&deg; DE FACTIBILIDAD
                <input id="txtNumFactASS_Cat" name="txtNumFactASS_Cat" class="tdCent" size="40" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="10">
                <button type="button" id="btnBuscarASS_Cat" name="btnBuscarASS_Cat" title="BUSQUE SUMINISTRO POR N&Uacute;MERO DE FACTIBILIDAD">BUSCAR</button>
            </div>            
            <hr/>        
            <div id="mensajeASS_Cat" class="mensaje">
                <span class="lbinfo">INGRESE N&Uacute;MERO DE FACTIBILIDAD</span>
            </div>
            <hr/>
            <table class="w90 tdCent" >
                <thead>
                    <tr><th class="w15"></th><th class="w40"></th><th class="w15"></th><th class="w20"></th></tr>
                </thead>
                <tbody> 
                    <tr>
                        <input id="chkIndependizacionDASS_Cat" name="chkIndependizacionDASS_Cat" type="checkbox">
                        <td class="tdIzq">Suministro</td>
                        <td><input type="text" class="txtLabel rstAdminASS_Cat textUpper" id="txtNumInscripcionASS_Cat" name="txtNumInscripcionASS_Cat" disabled/></td>
                        <td class="tdIzq">Cod. catastral</td>
                        <td><input type="text" class="txtLabel rstAdminASS_Cat textUpper" id="txtCodCatASS_Cat" name="txtCodCatASS_Cat" disabled /></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">Cliente</td>
                        <td ><input type="text" class="txtLabel rstAdminASS_Cat textUpper" id="txtNombreASS_Cat" name="txtNombreASS_Cat" disabled/></td>
                        <td class="tdIzq">Serv. solicitado</td>
                        <td ><input type="text" class="txtLabel rstAdminASS_Cat textUpper" id="txtServSolASS_Cat" name="txtServSolASS_Cat" disabled /></td>
                    </tr>
                    <tr>                       
                        <td class="tdIzq">Direcci&oacute;n del predio</td>
                        <td colspan="3"><input type="text" class="txtLabel rstAdminASS_Cat textUpper" id="txtDirASS_Cat" name="txtDirASS_Cat" disabled /></td>
                    </tr>
                </tbody>
            </table>
            <br/>            
            <div id="divServSolASS_Cat" class="w90 tdCent"></div>                        
            <input type="hidden" id="txtHFlujoASS_Cat" name="txtHFlujoASS_Cat" value="<c:out value="${flowExecutionUrl}"></c:out>"/>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_cat_adminServSuministro();
    $(document).ready(function(){       
        after_ready_cat_adminServSuministro();
    });  
</script>