<%-- 
    Document   : seg_nuevoMotivoBloqueo
    Created on : 31/05/2013, 02:52:56 PM
    Author     : cristina
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set var ="esNewMotivoBloqueo" value="${motivoBloqueo==null? true:false}"></c:set>
<!DOCTYPE html>
<div id="divPadreNMB_SEG">
    <div class="toggler">
        <div id="effect"  class="ui-widget-content ui-corner-all"> 
            <c:if test="${esNewMotivoBloqueo}">
                <p class="titulo1 ui-widget-header ui-corner-all" id="tituloNMB_SEG">NUEVO MOTIVO DE BLOQUEO</p>    
            </c:if>
            <c:if test="${not esNewMotivoBloqueo}">
                <p class="titulo1 ui-widget-header ui-corner-all" id="tituloNMB_SEG">ACTUALIZACI&Oacute;N DE MOTIVO DE BLOQUEO</p>    
            </c:if>
            <div  id="mensajeNMB_SEG" class="lbinfo mensaje"> 
                <c:if test="${esNewMotivoBloqueo}">
                    <span class="lbinfo" >INGRESE LOS DATOS PARA REGISTRAR NUEVO MOTIVO DE BLOQUEO</span>
                </c:if>
                <c:if test="${not esNewMotivoBloqueo}">
                    <span class="lbinfo" >MODIFIQUE LOS DATOS PARA ACTUALIZAR MOTIVO DE BLOQUEO</span>
                </c:if>    
            </div>

            <div class="w50">
                <table>
                    <thead>
                        <tr>
                            <th class="w40"></th>
                            <th class="w80"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr >
                            <td>N&uacute;mero</td>
                            <td >
                                <c:if test="${esNewMotivoBloqueo}">
                                    <input type="text" id="txtNroNMB_SEG" name="txtNroNMB_SEG" maxlength="3" class="w20 textUpper "   readOnly ="" ></input>
                                </c:if>
                                <c:if test="${not esNewMotivoBloqueo}">
                                    <input type="text" id="txtNroNMB_SEG" name="txtNroNMB_SEG" maxlength="3" class="w20 textUpper " readOnly ="" value="${motivoBloqueo.numMotivoBloqueo}" ></input>
                                </c:if>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                Descripci&oacute;n
                            </td>
                            <td>
                                <c:if test="${esNewMotivoBloqueo}">
                                    <input type="text" id="txtDescripcionNMB_SEG" name="txtDescripcionNMB_SEG" maxlength="50" class="w100 textUpper " ></input>
                                </c:if>
                                <c:if test="${not esNewMotivoBloqueo}">
                                    <input type="text" id="txtDescripcionNMB_SEG" name="txtDescripcionNMB_SEG" maxlength="50" class="w100 textUpper "  value="${motivoBloqueo.descripcion}" ></input>
                                </c:if>
                            </td>
                        </tr>
                    </tbody>

                </table>
                <div>
                    <button type="button" id="btnGuardaNMB_SEG" name="btnGuardaNMB_SEG">Guardar</button>&nbsp;&nbsp;&nbsp;
                    <button type="button" id="btnRegresarNMB_SEG" name="btnRegresarNMB_SEG">Regresar</button>&nbsp;&nbsp;&nbsp;
                </div>

                <div id="dialog-GuardarNMB_SEG"></div>
            </div>
        </div>
    </div>
    <input type="hidden" id="idFlujoNMB_SEG" value="${flowExecutionUrl}"/>  

</div>
<script>
      iniciaNMB_SEG(${esNewMotivoBloqueo});  
</script>