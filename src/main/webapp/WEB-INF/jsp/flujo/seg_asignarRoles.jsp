<%-- 
    Document   : seg_asignarRoles
    Created on : 03/06/2013, 09:23:30 AM
    Author     : cristina
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="json" uri="http://www.atg.com/taglibs/json" %>
<!DOCTYPE html>
<div id ="divPadreAR_SEG" style="display: none" style="text-transform: uppercase">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ASIGNAR PERMISOS</p>  
            <div  id="mensajeAR_SEG" class="lbinfo mensaje"> INGRESAR ID DE USUARIO </div>
            <div class="w95">
                <table>
                    <tr>
                        <td class="w50">
                            ID USUARIO
                        </td>
                        <td class="w50">
                            INCLUIR ROLES PREDETERMINADOS
                        </td>                        
<!--                                    <td>
                            <button type="button" id="btnBusUsuarioAR_Seg" name="btnBusUsuarioAR_Seg" >BUSCAR</button>
                        </td>-->
                    </tr>
                    <tr>
                        <td class="w50">
                            <input type="text" id="txtIdUsuarioAR_SEG"  name="txtIdUsuarioAR_SEG" size="11" maxlength="8"/>
                            <input type="text" id="txtNombreUsuarioAR_SEG"  name="txtNombreUsuarioAR_SEG" size="38" readonly/>
                        </td>
                        <td class="w50">
                            <input type="text" id="txtidRolPreAR_SEG"  name="txtidRolPreAR_SEG" class="w10"/>
                            <input type="text" id="txtdesRolPreAR_SEG"  name="txtdesRolPreAR_SEG" disabled class="w50" />
                            <button type="button" id="btnAgreRolPreAR_Seg" name="btnAgreRolPreAR_Seg" >INCLUIR</button>
                        </td>
                    </tr>
                </table>
            </div>
            <br>
            <hr> 
            <div  class="lbinfo mensaje"><span>&Aacute;RBOL DE ROLES</span></div>
            <hr>
            <br><br>
            <div id="arbolAR_SEG" class="w50" style="height: 400px; overflow: scroll;width: 90%" >
            </div>
            <br><br>
            <button type="button" id="btnGuardarAR_Seg" name="btnGuardarAR_Seg" >GUARDAR</button>
            <button type="button" id="btnSalirAR_Seg" name="btnSalirAR_Seg" >SALIR</button>
            <br><br>
        </div>
        <div id="dialog-GuardarAR_SEG" ></div>
    </div>
    <div class="fgoculto" id="clickDerechoRoles">
        <ul>
            <li id="menuMDRoles_M" class="w100p">Marcar Todos Abajo</li>
            <li id="menuMDRoles_D" class="w100p">Desmarcar Todos Abajo</li>
        </ul>
    </div>
    <div id="div_dataArbolRoles" class="fgoculto">
        <json:array var="item" items="${dataArbolRoles}">
            <json:object>
                <json:property name="id" value="${item.numRol}"></json:property>
                <json:property name="nombre" value="${item.descripcionRol}"></json:property>
                <json:property name="padre" value="${item.numRolPadre}"></json:property>
            </json:object>
        </json:array>
    </div>
    <div id="div_dataRolesPred" class="fgoculto">
        <json:array var="item2" items="${dataRolesPred}">
            <json:object>
                <json:property name="id" value="${item2.numRolPredeterminado}"></json:property>
                <json:property name="descripcion" value="${item2.descripcion}"></json:property>
            </json:object>
        </json:array>
    </div>
</div>
<script>
    function getUsuariosAR_SEG(){return ${listaUsuarios};}
    inicializaAR_SEG();
    $(document).ready(function(){
        after_ready_asignaRoles_SEG();
    });
</script>