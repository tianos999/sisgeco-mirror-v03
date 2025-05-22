<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<div id="divsubirFicherosCatastro">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">&Aacute;REA DE CATASTRO - ADJUNTAR DOCUMENTOS</p>
            <br />
            <div>
                <input type="radio" id="opt1" name="opt" /><label for="opt1">N&deg; SUMINISTRO</label>
                <input type="radio" id="opt2" name="opt"><label for="opt2">N&deg; SOLICITUD</label>
                <input type="radio" id="opt3" name="opt"><label for="opt3">AMBOS</label></input>
            </div>
            <br/>
            <form:form modelAttribute="subirFichero" method="post" enctype="multipart/form-data">
                <hr/><div id="td_mensaje_subido_esc" class="mensaje">
                    <c:choose>
                        <c:when test="${esGuardado == false and mensajeGuardado ne null and mensajeGuardado ne ''}">
                            <span class='lbFracaso'>${mensajeGuardado}</span>
                        </c:when>
                        <c:when test="${esGuardado == true}">
                            <span class='lbinfo2'>${mensajeGuardado}</span>
                        </c:when>
                        <c:otherwise>
                            <span class='lbinfo'>SELECCIONE UNA OPCI&Oacute;N</span>
                        </c:otherwise>
                    </c:choose>                          
                </div><hr/>
                <br/>
                <table class="w60" align="center" cellspacing="5">                    
                    <tr>
                        <td>N&Uacute;MERO SUMINISTRO</td>
                        <td>
                            <form:input id="txtnumInscripcionSubirFicheroCastro" path="numInscripcionSubirFicheroCastro" maxlength="11" size="40" onkeydown="return permiteOnkeyDown(event,'num');" placeholder="BUSQUEDA AVANZADA PRESIONANDO F3"/>
                        </td>
                    </tr>
                    <tr>
                        <td>N&Uacute;MERO SOLICITUD</td>
                        <td>
                            <form:input id="txtnumSolicitudSubirFicheroCastro" path="numSolicitudSubirFicheroCastro" maxlength="11" size="40" onkeydown="return permiteOnkeyDown(event,'num');" placeholder="BUSQUEDA AVANZADA PRESIONANDO F3"/>
                        </td>
                    </tr>
                    <tr>
                        <td>TIPO DOCUMENTO</td>
                        <td>
                            <input type="text" id="txtIdTipoDocAdjuntoAD_Cat" name="txtIdTipoDocAdjuntoAD_Cat" size="8" class="tdCent">
                            <input type="text" id="txtDescTipoDocAdjuntoAD_Cat" name="txtDescTipoDocAdjuntoAD_Cat" size="29">
                        </td>
                    </tr>
                    <tr>
                        <td>SUBIR ARCHIVO</td>
                        <td><form:input id="archivoSubirFicheroCastro" path="archivoSubirFicheroCastro" size="40" type="file"/></td>
                    </tr>
                    <tr>
                        <td colspan="4" class="tdCent">
                            <button id="btn_esc_sube" type="button">Subir Archivo</button>
                        </td>
                    </tr>  

                </table>
            </form:form>
            <div><input type="hidden" id="opcionSubirFicheroCastro" /></div>
            <div><input type="hidden" id="flujoSubirFicheroCastro" value="${flowExecutionUrl}" /></div>
        </div>
    </div>
</div>
<div id="dialog-ConfirmSubirArchivoAD_Cat"></div>
<script  type="text/javascript">    
    $(document).ready(function() {
        inicializar_cat_adjuntardocumentos();
        estilizaFileInput($("#archivoSubirFicheroCastro"));
        $("#btn_esc_doc_sol").button();
        crearDialogMensajeConfirmacion("#dialog-ConfirmSubirArchivoAD_Cat", null, function(){subidmeFicheroCatastro();}, null, "&#191;SEGURO QUE DESEA SUBIR ARCHIVO?");
        $("#opt1").click();
        cargaDataAutoComp( ${listadoTipoDocAdjunto}, "#txtIdTipoDocAdjuntoAD_Cat", "#txtDescTipoDocAdjuntoAD_Cat", "#archivoSubirFicheroCastro", null, null, "3033" );        
    });    
</script>
