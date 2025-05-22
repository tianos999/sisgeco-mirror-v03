<%-- 
    Document   : sis_visorNota
    Created on : 13/01/2016, 08:37:54 AM
    Author     : jacostap
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div class="ui-corner-all">
    <div id="mensajeVNOTA_Sis" class="mensaje"></div>
    <div class="w100" align='center'>
        <table class="w95 tdCent">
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
                        <label id="txtVolumenAguaVNOTA_Sis" class="txtLabel lblBold"></label>                                
                    </td>
                    <td class="tdIzq">Volumen Desa. Facturado</td>
                    <td class="tdIzq">
                        <label id="txtVolumenDesagueVNOTA_Sis" class="txtLabel lblBold"></label>
                    </td>
                    <td class="tdIzq">Origen de Consumo</td>
                    <td class="tdIzq">
                        <label id="txtOrigenConsumoVNOTA_Sis" class="txtLabel lblBold"></label>
                    </td>
                </tr>
                <tr>
                    <td  class="tdIzq">Volumen Agua Nota</td>
                    <td class="tdIzq">
                        <label id="txtVolumenRebajadoAguaVNOTA_Sis" class="txtLabel lblBold" ></label>                                
                    </td>
                    <td class="tdIzq">Volumen Desa. Nota</td>
                    <td class="tdIzq">
                        <label id="txtVolumenRebajadoDesagueVNOTA_Sis" class="txtLabel lblBold" ></label>
                    </td>
                </tr>
                <tr>
                    <td  class="tdIzq">N&deg; Recibo Facturaci&oacute;n</td>
                    <td class="tdIzq">
                        <label id="txtNumReciboFacturacionVNOTA_Sis" class="txtLabel lblBold"></label>                                
                    </td>
                    <td class="tdIzq" >Periodo Recibo Facturaci&oacute;n</td>
                    <td class="tdIzq">
                        <label id="txtPeriodoReciboFacturacionVNOTA_Sis" class="txtLabel lblBold"></label>
                    </td>
                </tr>
            </tbody>
        </table>
    </div>
    <div class="w100" align='center'>
        <table id="listDetalleVNOTA_Sis" class="w95 tdCent"></table>        
        <div id="plistDetalleVNOTA_Sis"></div>
    </div>
    <br/>
    <button type="button" id="btnVerDuplicadoNotaVNOTA_Sis" style="margin-bottom: 0.8em">DUPLICADO</button>
    <input id="txtHCorRecFacVNOTA_Sis" type="hidden">
    <input id="txtHCodRecFacVNOTA_Sis" type="hidden">
    <input id="txtHNumInscripcionVNOTA_Sis" type="hidden">
</div>        
<script type="text/javascript">
    $(document).ready(function () {
        inicializar_sis_visorNota();
    });
</script>
