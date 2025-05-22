<%-- 
    Document   : administrarRolesPredeterminados
    Created on : 20/05/2013, 08:56:23 AM
    Author     : cristina
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<jsp:useBean scope="page" class="sisgeco.seguridad.entity.TbRolesPredeterminados" id="rolPre"></jsp:useBean>
<div id="admRol_Seg">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Administrar Roles Prederminados</p>  
            <br>
            <hr>
            <div id="mensajeADP_Seg" class="mensaje">
                <span class="lbinfo">SELECCIONE UN ROL PREDETERMINADO PARA ACTUALIZAR O REGISTRE UN NUEVO ROL</span>                                
            </div>
            <hr>
            <br>
            <table id="tab_rolP_Seg" class="w40">
                <thead>
                    <tr>
                        <th>idRolHide</th>
                        <th>idRolPre</th>
                        <th>descripcionRolPre</th>
                    </tr>
                </thead>
                <tbody>

                    <c:forEach items="${listaRolesPredeterminados}" var="rolPre">
                        <tr>
                            <td>${rolPre.numRolPredeterminado}</td>
                            <td><input type="button" id="btnSig${rolPre.numRolPredeterminado}_ARP"  class="btnTr" value="${rolPre.numRolPredeterminado}"  onclick="cargarDetalleRolPredeteminado('${rolPre.numRolPredeterminado}')"></td>
                            <td>${rolPre.descripcion}</td>

                        </tr>
                    </c:forEach>

                </tbody>             
            </table>
            <div id="pListRolesPre"></div>
            <div>
                <input type="hidden" id="idFlujo_ARP" name="idFlujo_ARP" value="${flowExecutionUrl}"/>
            </div>
            <br><br>
            <div class="tdCent w100">  
                <button type="button" id="btnNuevo_ARP" name="btnNuevo_ARP">Nuevo</button>&nbsp;&nbsp;&nbsp;
                <button type="button" id="btnSalir_ARP" name="btnSalir_ARP">Salir</button>&nbsp;&nbsp;&nbsp;
            </div>
        </div>

    </div>
</div>
<script>
    inicializaRolPre();
</script>