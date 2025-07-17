<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set var="accesoAnular" value="false"></c:set>
<div id="divConsDepositosPendCDP_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ADMINISTRACI&Oacute;N DE TICKETES DE DEP&Oacute;SITOS</p>
            <hr/>
            <div id="mensajeCDP_Rec" class="mensaje">
                <span class="lbinfo">PARA GENERAR UN TICKET DE DEP&Oacute;SITO DAR CLICK EN GENERAR C&Oacute;DIGO</span>
            </div>
            <hr/>
            <br/>
            <div >
                <table id="tbDepositosCDP_Rec"></table>
                <div id="pTbDepositosCDP_Rec"></div>
            </div>
            <br/>            
            <div class="w95 inLineBlock floatleft">
                <button id="btnGenerarCDP_Rec" type="button" name="btnGenerarCDP_Rec">GENERAR C&Oacute;DIGO</button>                
                <security:authorize access="hasAuthority('PERFIL_REC_ANUCODDEP')">
                    <div class="w20 floatright inLineBlock tdDer">
                        <button id="btnAnularCDP_Rec" type="button" name="btnAnularCDP_Rec">ANULAR</button>
                    </div>
                    <c:set var="accesoAnular" value="true"></c:set>
                </security:authorize>
            </div>
            <input type="hidden" id="idFlujoCDP_Rec" value="${flowExecutionUrl}">
        </div>
    </div>    
</div>
<div id="dialog-ConfirmarAnularCDP_Rec" ></div>  
<script>
    var isUsuarioSupervisor = '${isUsuarioEsSupervisor}';
    var fechaActual = '${fechaActual.getFecha()}';
    var lTicketGenerados = ${lTicketGenerados};
    var accesoAnular = ${accesoAnular};
    $().ready(function () {
        inicializar_rec_consultarDepositosPendientes();        
    });
</script>