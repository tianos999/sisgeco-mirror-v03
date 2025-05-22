<%-- 
    Document   : sis_visorNotaCobranza
    Created on : 15/02/2018, 06:27:29 PM
    Author     : jacostap
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div class="ui-corner-all">
    <div id="mensajeVNOTACOBRANZA_Sis" class="mensaje"></div>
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
                    <td class="tdIzq">Origen de Nota</td>
                    <td class="tdIzq" colspan="4">
                        <label id="txtOrigenNotaCobranzaVNOTACOBRANZA_Sis" class="txtLabel lblBold"></label>
                    </td>
                </tr>
                <tr>
                    <td  class="tdIzq">Observaci&oacute;n</td>
                    <td class="tdIzq" colspan="5">
                        <label id="txtObservacionVNOTACOBRANZA_Sis" class="txtLabel lblBold" ></label>                                
                    </td>
                </tr>
            </tbody>
        </table>
    </div>
    <div class="w100" align='center'>
        <table id="listDetalleVNOTACOBRANZA_Sis" class="w95 tdCent"></table>        
        <div id="plistDetalleVNOTACOBRANZA_Sis"></div>
    </div>
    <br/>
    <input id="txtHCorRecFacVNOTACOBRANZA_Sis" type="hidden">
    <input id="txtHCodRecFacVNOTACOBRANZA_Sis" type="hidden">
    <input id="txtHNumInscripcionVNOTACOBRANZA_Sis" type="hidden">
</div>        
<script type="text/javascript">
    $(document).ready(function () {
        inicializar_sis_visorNotaCobranza();
    });
</script>
