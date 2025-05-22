<%-- 
    Document   : sis_visorReciboFacturacion
    Created on : 31/10/2014, 12:58:45 PM
    Author     : USUARIO
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div class="ui-corner-all">
    <div id="mensajeVRF_Sis" class="mensaje"></div>
    <div class="w100" align='center'>
        <table class="w90 tdCent">
            <thead>
                <tr>
                    <th class="w20"></th>
                    <th class="w15"></th>
                    <th class="w20"></th>
                    <th class="w15"></th>
                    <th class="w15"></th>
                    <th class="w15"></th>
                </tr>
            </thead>
            <tbody>
                <tr>
                    <td  class="tdIzq">Volumen Agua Facturado</td>
                    <td class="tdIzq">
                        <label id="txtVolumenAguaVRF_Sis" class="txtLabel lblBold" ></label>                                
                    </td>
                    <td class="tdIzq">Volumen Desag&uuml;e Facturado</td>
                    <td class="tdIzq">
                        <label id="txtVolumenDesagueVRF_Sis" class="txtLabel lblBold" ></label>
                    </td>
                    <td class="tdIzq">Origen de Consumo</td>
                    <td class="tdIzq">
                        <label id="txtOrigenConsumoVRF_Sis" class="txtLabel lblBold"></label>
                    </td>
                </tr>
                <tr>
                    <td class="tdIzq" >Periodo Recibo Facturaci&oacute;n</td>
                    <td class="tdIzq">
                        <label id="txtPeriodoReciboFacturacionVRF_Sis" class="txtLabel lblBold"></label>
                    </td>
                    <td class="tdIzq" >Fecha de Emisi&oacute;n</td>
                    <td class="tdIzq">
                        <label id="txtFechaEmisionVRF_Sis" class="txtLabel lblBold"></label>
                    </td>
                    <td class="tdIzq" >Fecha de Vencimiento</td>
                    <td class="tdIzq">
                        <label id="txtFechaVencimientoVRF_Sis" class="txtLabel lblBold"></label>
                    </td>
                </tr>
            </tbody>
        </table>
    </div>
    <div class="w100" align='center'>
        <table id="listDetalleVRF_Sis"></table>        
        <div id="plistDetalleVRF_Sis"></div>
    </div>
    <input id="txtHCorRecFacVRF_Sis" type="hidden">
    <input id="txtHCodRecFacVRF_Sis" type="hidden">
    <input id="txtHNumInscripcionVRF_Sis" type="hidden">
</div>        
<script type="text/javascript">
    $(document).ready(function () {
        inicializar_sis_visorReciboFacturacion();
    });
</script>