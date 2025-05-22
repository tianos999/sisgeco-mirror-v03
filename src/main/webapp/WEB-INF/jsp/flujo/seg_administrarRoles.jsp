<%-- 
    Document   : administrarRoles
    Created on : 08/05/2013, 09:07:54 AM
    Author     : cristina
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<jsp:useBean scope="page" class="sisgeco.seguridad.pojo.Rol" id="rol"></jsp:useBean>

<div id="divAdmRol_ADR" style="text-transform: uppercase">
    <div class="toggler">

        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Administrar Roles</p>  
            <br>
            <hr>
            <div id="mensajeADR_Seg" class="mensaje">
                <span class="lbinfo">SELECCIONE UN ROL PARA ACTUALIZAR O REGISTRE UN NUEVO ROL</span>                                
            </div>
            <hr>
            <br>
            <table id="tablaRoles_ADR" class="w100">
                <thead>
                    <tr>
                        <th>numRol</th>
                        <th>desRol</th>
                        <th>desRolPadre</th>
                        <th>desSistema</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${listaRoles}" var="rol">
                        <tr>                           
                            <td><button onclick="cargarDetalleRol_ADR('${rol.numRol}')" class="btnTr" >${rol.numRol}</button></td>
                            <td>${rol.descripcionRol}</td>
                            <td>${rol.descripcionRolPadre}</td>        
                            <td>${rol.descripcionSistema}</td>    
                        </tr>
                    </c:forEach>    
                </tbody>

            </table>
            <div id="plistRoles_ADR" ></div>
            <div>
                <input type="hidden" id="idFlujoADR" name="idFlujoAdr" value="${flowExecutionUrl}">  
            </div>  
            <div class="tdCent w100">  
                <br>
                <button type="button" id="btnNuevo_ADR" name="btnNuevo_ADR">Nuevo</button>&nbsp;&nbsp;&nbsp;
                <button type="button" id="btnSalir_ADR" name="btnSalir_ADR"> Salir </button>&nbsp;&nbsp;&nbsp;
            </div>
        </div>
        <input type="hidden" id="idFlujo_Rol" value="${flowExecutionUrl}"/>   
    </div>
</div>
<script>
    inicia_administrarRoles();
</script>