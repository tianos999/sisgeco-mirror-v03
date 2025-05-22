<%-- 
    Document   : seg_mantenimiento_motivoBloqueo
    Created on : 31/05/2013, 11:13:44 AM
    Author     : cristina
--%>


<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<div id="divPadreMMB_SEG" >
    <div class="toggler" >
        <div id="effect"  class="ui-widget-content ui-corner-all"> 
            <p class="titulo1 ui-widget-header ui-corner-all">Administrar Motivo de Bloqueos</p>
            <br>
            <hr>
            <div id="mensajeMMB_SEG" class="mensaje">
                <span class ="lbinfo">SELECCIONE UN MOTIVO PARA ACTUALIZAR O REGISTRE UNO NUEVO</span>
            </div>
            <hr>
            <br>
            <table id="tablaMMB_SEG" class="w50">
                <thead>
                <th>idMotivoBloqueoH</th>
                <th>idMotivoBloqueo</th>
                <th>desMotivoBloqueo</th>
                </thead>
                <tbody>
                    <c:forEach items="${listaMotivoBloqueos}" var="motivoBloqueo">
                        <tr>
                            <td>${motivoBloqueo.numMotivoBloqueo}</td>
                            <td><input type="button" id="btnSig${motivoBloqueo.numMotivoBloqueo}MMB_SEG"  class="btnTr" value="${motivoBloqueo.numMotivoBloqueo}"  onclick="cargarDetallemotivoBloqueo_SEG('${motivoBloqueo.numMotivoBloqueo}')"></td>
                            <td>${motivoBloqueo.descripcion}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <div id="pLstaMMB_SEG"></div>

            <br><br>
            <div class="tdCent w100">  
                <button type="button" id="btnNuevoMMB_SEG" name="btnNuevoMMB_SEG">Nuevo</button>&nbsp;&nbsp;&nbsp;
                <button type="button" id="btnSalirMMB_SEG" name="btnSalirMMB_SEG">Salir</button>&nbsp;&nbsp;&nbsp;
            </div>

        </div>
    </div>
    <div>
        <input type="hidden" id="idFlujoMMB_SEG" name="idFlujoMMB_SEG" value="${flowExecutionUrl}">  
    </div>
</div>
<script>
    iniciaMMB_SEG();
    
</script>