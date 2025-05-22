<%-- 
    Document   : administrarUsuario
    Created on : 13/05/2013, 03:14:21 PM
    Author     : cristina
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<jsp:useBean scope="page" class="sisgeco.seguridad.pojo.UsuarioPojo" id="usuario"></jsp:useBean>
<!DOCTYPE html>
<div id="divAdmUsu_ADU">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Administrar Usuarios</p>  
            
            <br/>
            <hr/>
            <div id="mensaje" class="mensaje">
                <span class="lbinfo">SELECCIONE UN USUARIO PARA ACTUALIZAR O REGISTRE UN NUEVO USUARIO</span>                                
            </div>
            <hr/>
            <br/>
            <table id="listUsu_IUS" class="w100">
                <thead>
                    <tr>
                        <th>idUsuario</th>
                        <th>tipoUsuario</th>      
                        <th>nombres</th>
                        <th>apellidos</th>
                        <th>entidad</th>                                                    
                        <th>habilitado</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${listaUsuarios}" var="usuario">                           
                        <tr>
                            <td><input type="button" id="btnSig${usuario.idUsuario}_IUS" onclick="cargarDetalle_IUS('${usuario.idUsuario}')" class="btnTr" value="${usuario.idUsuario}"></td>
                            <td>${usuario.tipoUsuario.descripcion}</td>
                            <td>${usuario.nombres}</td>                                
                            <td>${usuario.apellidoPaterno} ${usuario.apellidoMaterno}</td>                            
                            <td>${usuario.entidad}</td>
                            <td>${usuario.habilitado == true? "SI":"NO"}</td>
                        </tr>  
                    </c:forEach>
                </tbody>
            </table>

            <div id="plistUsuario" ></div>

           
            <div>
                <input type="hidden" id="idFlujoADU" name="idFlujoADU" value="${flowExecutionUrl}">  
            </div>  
            <br><br>
            <div class="tdCent w100">  
                <button type="button" id="btnNuevo_ADU" name="btnNuevo_ADU">Nuevo</button>&nbsp;&nbsp;&nbsp;
                <button type="button" id="btnSalir_ADU" name="btnSalir_ADU">Salir</button>&nbsp;&nbsp;&nbsp;
            </div>

        </div>

    </div>

</div>

<script>

    inicia_administrarUsuarios();
   
</script>