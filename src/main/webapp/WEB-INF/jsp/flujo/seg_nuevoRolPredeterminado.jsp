<%-- 
    Document   : nuevoRolPredeterminado
    Created on : 20/05/2013, 10:36:15 AM
    Author     : cristina
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:set var="esRolPreNuevo" value="${rolPredeterminado == null? true:false}"></c:set>
<!DOCTYPE html>
<div id="divNRP_SEG" style="text-transform: uppercase">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all" >
            <c:if test="${esRolPreNuevo}">
                <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DE ROL PREDETERMINADO</p>        
            </c:if>
            <c:if test="${ not esRolPreNuevo}">
                <p class="titulo1 ui-widget-header ui-corner-all">ACTUALIZACI&Oacute;N DE ROL PREDETERMINADO</p>        
            </c:if>
            <div  id="mensajeNRP_SEG" class="lbinfo mensaje"> 
                <c:if test="${esRolPreNuevo}">                                
                    <span class="lbinfo">INGRESE LOS DATOS PARA REGISTRAR ROL</span>
                </c:if>
                <c:if test="${not esRolPreNuevo}">                                
                    <span class="lbinfo">MODIFIQUE LOS DATOS PARA ACTUALIZAR ROL</span>
                </c:if>
            </div>

            <table id="listRolesdRolPre"class="w60">
                <thead>
                <th class="w20"></th>
                <th class="w40"></th>
                </thead>
                <tbody>
                    <tr>
                        <td>Nro Rol Predeterminado</td>
                        <td>

                            <c:if test="${esRolPreNuevo}">
                                <input type="text" id="idRolPreNRP_SEG" name="idRolPreNRP_SEG" maxlength="5" class="w10" readonly="" ></input>
                            </c:if>
                            <c:if test="${not esRolPreNuevo}">
                                <input type="text" id="idRolPreNRP_SEG" name="idRolPreNRP_SEG" maxlength="5" class="w10" readonly=""  value="${rolPredeterminado.rolPredeterminadoTO.numRolPredeterminado}"</input>                                               
                            </c:if>
                        </td>

                    </tr>
                    <tr>
                        <td>Descripcion</td>
                        <td>
                            <input type="text" id="desRolPreNRP_SEG" name="desRolPreNRP_SEG" maxlength="50" class="w100 textUpper" value="${rolPredeterminado.rolPredeterminadoTO.descripcion}"></input>
                        </td>
                    </tr>
                </tbody>
            </table>
            <div id ="agregaRolNRP_SEG">
                <br>
                <hr>
                <div id="mensajeNRP_Seg" class="mensaje">
                    <span class="lbinfo">Agregar Roles</span>                                
                </div>
                <hr>
                <table>
                    <tr id="escojeRolNRP_SEG" >
                        <td>Rol</td>
                        <td>
                            <input type="text" id="txtIdRolNRP_SEG" name="txtIdRolNRP_SEG" maxlength="50" class="w10 textUpper "  ></input>              
                            <input type="text" id="txtNomRolNRP_SEG" name="txtNomRolNRP_SEG" maxlength="50" class="w80 textUpper " readonly=""  ></input>                    
                        </td>
                        <td>
                        <td><button type="button" id="btnAddRolesNRP_SEG" name="btnAddRolesNRP_SEG"  >AGREGAR</button></td>
                        </td>
                    </tr>

                </table>
                <table id="tab_rolesNRP_SEG" class="w40">
                    <thead>
                        <tr>
                            <th>id</th>
                            <th>descripcionRol</th>
                            <th>btnEliminar</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${rolPredeterminado.rolPredeterminadoRoles}" var="roldePreRol">
                            <tr>
                                <td>${roldePreRol.numRol}</td>
                                <td>${roldePreRol.descripcionRol}</td>
                                <td>
                                    <button type="button" id="btnDel${roldePreRol.numRol}NRP_SEG" onclick="eliminarFilaNRPSEG(${roldePreRol.numRol})" ><img src="resources/resources/imagenes/delete_icon.png" width="16px" height="16px" /></button>                         
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>             
                </table>
                <div id="pListRolesdeRolPre"></div>
            </div>
            <br>
            <br>
            <div id ="botonesNRP_SEG">
                <button type="button" id="btnGuardaNRP_SEG" name="btnGuardaNRP_SEG">Guardar</button>&nbsp;&nbsp;&nbsp;
                <button type="button" id="btnRegresaNRP_SEG" name="btnRegresaNRP_SEG">Regresar</button>&nbsp;&nbsp;&nbsp;
            </div>
            
            <input type="hidden" id="idFlujoNRP_SEG" name="idFlujoNRP_SEG" value="${flowExecutionUrl}">  
            <div id="dialog-GuardarNRP_SEG"></div>
            <br>               

        </div>

    </div>
    <script>
        inicializaNvoRolPredeterminado();
        $(document).ready(function(){
            after_ready_nuevoRolPredeterminado('${esRolPreNuevo}');
        });
       
    </script>