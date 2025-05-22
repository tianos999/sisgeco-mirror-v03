<%-- 
    Document   : cas_adjuntarImagenesImpedimentosCAS
    Created on : 17/06/2014, 12:15:52 PM
    Author     : jacostap
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<div id="divSubirImagenImpedimento_AII_CAS">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ADJUNTAR IMAGEN DE IMPEDIMENTOS DE ACCI&Oacute;N</p>
            <br />
            <form:form modelAttribute="subirFicheroImagen" method="post" enctype="multipart/form-data">
                <hr/><div id="tdMensajeSubido_AII_CAS" class="mensaje">
                    <c:choose>
                        <c:when test="${esGuardado == false and mensajeGuardado ne null and mensajeGuardado ne ''}">
                            <span class='lbFracaso'>${mensajeGuardado}</span>
                        </c:when>
                        <c:when test="${esGuardado == true}">
                            <span class='lbinfo2'>${mensajeGuardado}</span>
                        </c:when>
                        <c:otherwise>
                            <span class='lbinfo'>INGRESE ID DE ACCI&Oacute;N</span>
                        </c:otherwise>
                    </c:choose>                          
                </div><hr/>
                <br/>
                <table class="w60" align="center" cellspacing="5">                    
                    <tr>
                        <td>ID ACCI&Oacute;N</td>
                        <td>
                            <form:input id="txtIdAccion" class="tdCent" path="idAccion" maxlength="10" size="40" onkeydown="return permiteOnkeyDown(event,'num');" placeholder="BUSQUEDA AVANZADA PRESIONANDO F3"/>
                        </td>
                    </tr>
                    <tr>
                        <td>SUBIR ARCHIVO</td>
                        <td><form:input id="archivoSubirFicheroImagen" path="archivoSubirFicheroImagen" size="40" type="file"/></td>
                    </tr>
                    <tr>
                        <td colspan="4" class="tdCent">
                            <button id="btnSubirImagen_AII_CAS" type="button">Subir Archivo</button>
                        </td>
                    </tr>  

                </table>
            </form:form>
            <div><input type="hidden" id="flujoSubirImagenImpedimento_AII_CAS" value="${flowExecutionUrl}" /></div>
        </div>
    </div>
</div>
<div id="dialog-ConfirmSubirImagenImpedimento_AII_CAS"></div>
<script  type="text/javascript">    
    $(document).ready(function() {
        inicializar_cas_adjuntarImagenesImpedimentosCAS();
        estilizaFileInput($("#archivoSubirFicheroImagen"));
        crearDialogMensajeConfirmacion("#dialog-ConfirmSubirImagenImpedimento_AII_CAS", null, function(){uploadImagen_AII_CAS();}, null, "&#191;SEGURO QUE DESEA SUBIR IMAGEN?");
    });    
</script>
