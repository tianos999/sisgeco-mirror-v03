<%-- 
    Document   : eco_cierrePeriodoEcoeficiencia
    Created on : 14/02/2024, 12:47:09 PM
    Author     : EPS SEDACUSCO
--%>


<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_Mant_Periodo">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">LISTA DE PERIODOS ECOEFICIENCIA</p>
            <div id="mensajeCPE_ECO" class="mensaje">
                <span class="lbinfo">SELECCIONE PERIODO A CERRAR</span>
            </div>
            <table class="w50 tdCent">
                <tr>
                    <td  align="center">
                        <table id="tablaPeriodoEcoeficiencia" align="center" width="60%">
                        </table>
                        <div class="w100 tdIzq" id="ptablaPeriodoEcoeficiencia"></div>

                    </td>
                </tr>
            </table>
            <br/>
        </div>
    </div>
</div>

<div id="dialog-ConfirmarCerrarPeriodoCPE_ECO">
</div>

<script type="text/javascript">
    inicializar_eco_mantenimientoPeriodoEcoeficiencia();
</script>