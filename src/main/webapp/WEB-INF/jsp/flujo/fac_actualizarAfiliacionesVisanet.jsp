<%-- 
    Document   : fac_actualizarAfiliacionesVisanet.jsp
    Created on : 29/05/2019, 11:21:05 AM
    Author     : LuisGabriel
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreAAVPP_Fac">
        <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">PAGO PROGRAMADO VISANET</p>

            <br/>
            <hr/>
            <div id="mensajeAAVPP_Fac" class="mensaje">
                <span class="lbinfo">FORMULARIO PAGO PROGRAMADO</span>
            </div>
            <hr/>
            <br />
            <br />
            <br />
            <!--<button id="btnAfiliarConTokenAAVPP_Fac">AFILIAR CON TOKEN</button>-->
            <br />
            <br />
            <!--<button id="btnActualizarAfiliacionesAAVPP_Fac">ACTUALIZAR AFILIACIONES</button>-->
            <br />
            <br />
            <!--<button id="btnCalcularEnviarCargosAAVPP_Fac">CALCULAR Y ENVIAR CARGOS</button>-->
            <br />
            <br />
            <button id="btnPagarSuministrosAAVPP_Fac">PAGAR SUMINISTROS</button>
            <input type="hidden" id="idFlujoAAVPP_Fac" value="${flowExecutionUrl}">
            <input type="hidden" id="hddIdAreaAAVPP_Fac" name="hddIdAreaAAVPP_Fac" value="${idArea}" />
            <input type="hidden" id="txtHIdCorrInformeAAVPP_Fac" name="txtHIdCorrInformeAAVPP_Fac" />
            <br />
            <br />
        </div>
    </div>    
</div>
<div id="dialog-actualizarAfiliacionesAAVPP_Fac">
</div>
<div id="dialog-calcularEnviarCargosAAVPP_Fac">
</div>
<div id="dialog-pagarSuministrosAAVPP_Fac">
</div>
<div id="dialog-afiliarConTokenAAVPP_Fac">
</div>
<script type="text/javascript">
    $(document).ready(function () {
        inicializar_fac_actualizarAfiliacionesVisanet();
    });
</script>
