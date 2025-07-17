<%-- 
    Document   : mac_mantenimientoNotificadores
    Created on : 2017, 12:29:19 PM
    Author     : luisgabriel
--%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<div id="divPadreMantNot_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE NOTIFICADORES</p>        
            <hr/>        
            <div id="mensaje" class="mensaje">
                <span class="lbinfo">SELECCIONE UN NOTIFICADOR PARA ACTUALIZAR O REGISTRE UN NUEVO NOTIFICADOR</span>                                
            </div>
            <hr/>                    
            <br/>
            <div >
                <table id="listMantNot_Mac" class="w100">
                    <thead>
                        <tr>
                            <th>id</th>
                            <th>idNotificador</th>      
                            <th>nombreNotificador</th>                                                                     
                            <th>descProvincia</th>                                                                     
                            <th>descDistrito</th>                                                                     
                            <th>flagHabilitado</th>
                            <th>fechaAlta</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${listaNotificadores}" var="Notificador">
                            <c:set value="${Notificador.idNotificador}" var="idNotificador"></c:set>
                            <tr>
                                <td>${Notificador.idNotificador}</td>
                                <td><input type="button" id="btnSig${Notificador.idNotificador}MantNot_Mac" onclick="cargarDetalleMantNot_Mac('${Notificador.idNotificador}')" class="btnTr" value="${Notificador.idNotificador}"></td>
                                <td>${Notificador.nombreNotificador}</td>
                                <td>${Notificador.descProvincia}</td>
                                <td>${Notificador.descDistrito}</td>
                                <td>${Notificador.flagHabilitado == true? "SI":"NO"}</td>
                                <td>${Notificador.fechaAlta}</td>
                            </tr>                    
                        </c:forEach>
                    </tbody>
                </table>
                <div id="plistMantNot_Mac"></div>
                <br/>
                <div class="tdCent">
                    <security:authorize access="hasAuthority('PERFIL_MAC_MANTNOTIFICADOR_AGREGAR_EDITAR')">
                         <button id="btnNuevoMantNot_Mac" >NUEVO NOTIFICADOR</button>
                    </security:authorize>
                </div>
            </div>
            
            <input type="hidden" id="idFlujoMantNot_Mac" value="${flowExecutionUrl}">
        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_mac_mantenimientoNotificadores();            
    });
</script>