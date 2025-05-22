<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<div id="divsubirPadronLectura">
<div class="ui-widget-content ui-corner-all">
    <form:form modelAttribute="subirFicheroPadron" method="post" enctype="multipart/form-data">
        <table width="600" cellspacing="3">
            <tr>
                <td colspan="4" class="tdCent ui-widget-header ui-corner-all">&Aacute;REA DE MEDICI&Oacute;N - ADJUNTAR PADR&Oacute;N LECTURA MASIVO</td>
            </tr>
            <tr>
                <td colspan="4" id="td_mensaje_reg_pad_lec_mas" class="mensaje">
                    <c:if test="${esGuardado == true}"><span class="lbinfo">Archivo subido correctamente</span></c:if>                 
                </td>
            </tr>
            <tr>
                <td colspan="4" id="td_mensaje_subido_err_pad" class="mensaje">
                    <c:if test="${esGuardado == false}"><span class="lbFracaso">${mensajeGuardado}</span></c:if>
                </td>
            </tr>
            <tr>
                <td colspan="4" id="td_mensaje_subido_err_pad" class="mensaje">
                    <span class="lbinfo">Seleccione el fichero</span>
                </td>
            </tr>            
            <tr><td class="tdCent">SUBIR PADR&Oacute;N <form:input id="archivoSubirFicheroPadron" path="archivoSubirFicheroPadron" type="file"/></td></tr>
            
            <tr><td colspan="4" class="tdCent"><input id="btn_esc_sube_pad" type="button" onclick="subidmeFicheroPadronLectura();" value="Subir Archivo"/></td></tr>
            <tr><td colspan="4" style="height: 400px"></td></tr>
        </table>
    </form:form>
    <div><input type="hidden" id="flujoreg_pad_lec_mas" value="${flowExecutionUrl}" /></div>
</div>
</div>
<script>
    $(document).ready(function(){
        $("#btn_esc_sube_pad").button();
        estilizaFileInput($("#archivoSubirFicheroPadron"));
    });    
</script>