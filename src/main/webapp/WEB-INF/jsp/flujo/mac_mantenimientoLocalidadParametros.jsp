<%-- 
    Document   : mac_mantenimientoLocalidadParametros
    Created on : 18/02/2013, 08:01:38 AM
    Author     : test
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<scrpt  src="js/jquery.clockpick.1.2.9.min.js" type="text/javascript"></script>
<link rel="stylesheet" href="resources/css/clockpick.css" type="text/css">

<div id="divPadreMLP_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE LOCALIDAD PARAMETROS</p>
            <hr />
            <div id="mensajeMLP_Mac" class="mensaje "><span class='lbinfo2'>SELECCIONE UN PARAMETRO PARA ACTUALIZAR O REGISTRE UNO NUEVO</span>
            </div>
            <hr />
            <br />
           
            <table border="0" id="listaLocalidadParametrosMLP_Mac">
                <thead>
                    <tr>
                        <th>idCorrLocalidadParametro</th>
                        <th>idCorrLocalidad</th>
                        <th>descLocalidad</th>
                        <th>horarioNegociacion01Inicio</th>
                        <th>horarioNegociacion01Fin</th>
                        <th>horarioNegociacion02Inicio</th>
                        <th>horarioNegociacion02Fin</th>
                        <th>horarioInspeccion01Inicio</th>
                        <th>horarioInspeccion01Fin</th>
                        <th>horarioInspeccion02Inicio</th>
                        <th>horarioInspeccion02Fin</th>
                        <th>intervaloNegociaciones</th>
                        <th>intervaloInspecciones</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${listaLocalidadParametros}" var="localidadParametros">
                        <tr>
                            <td>${localidadParametros.idCorrLocalidadParametro}</td>
                            <td>${localidadParametros.tbLocalidad.idCorrLocalidad}</td>
                            <td>
                                <input type='button' class='btnTr' value='${localidadParametros.tbLocalidad.descripcionLocalidad}' onclick="editarLocalidadParametrosMLP_Mac(${localidadParametros.idCorrLocalidadParametro})"/>
                     
                            </td>
                            <td><fmt:formatDate type="time" value="${localidadParametros.horarioNegociacion01Inicio}" pattern="hh:mm a"></fmt:formatDate></td>
                            <td><fmt:formatDate type="time" value="${localidadParametros.horarioNegociacion01Fin}" pattern="hh:mm a"></fmt:formatDate></td>
                            <td><fmt:formatDate type="time" value="${localidadParametros.horarioNegociacion02Inicio}" pattern="hh:mm a"></fmt:formatDate></td>
                            <td><fmt:formatDate type="time" value="${localidadParametros.horarioNegociacion02Fin}" pattern="hh:mm a"></fmt:formatDate></td>
                            <td><fmt:formatDate type="time" value="${localidadParametros.horarioInspeccion01Inicio}" pattern="hh:mm a"></fmt:formatDate></td>
                            <td><fmt:formatDate type="time" value="${localidadParametros.horarioInspeccion01Fin}" pattern="hh:mm a"></fmt:formatDate></td>
                            <td><fmt:formatDate type="time" value="${localidadParametros.horarioInspeccion02Inicio}" pattern="hh:mm a"></fmt:formatDate></td>
                            <td><fmt:formatDate type="time" value="${localidadParametros.horarioInspeccion02Fin}" pattern="hh:mm a"></fmt:formatDate></td>                          
                            <td>${localidadParametros.intervaloNegociaciones}</td>
                            <td>${localidadParametros.intervaloInspecciones}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            
            <div id="plistaLocalidadParametrosMLP_Mac"></div>            
            <br/>
            <div>
                <button type="button" class="tdCent" id="btnNuevoMLP_Mac" name="btnNuevoMLP_Mac" >NUEVA LOCALIDAD PARAMETRO</button>
            </div>            
        </div>
        <input type="hidden" name="idFlujoMLP_Mac" id="idFlujoMLP_Mac" value="${flowExecutionUrl}" />
    </div>
</div>
<script type="text/javascript">        
    $(document).ready(function() {
        inicio_mac_mantenimientoLocalidadParametros(${listaLocalidad});
    });
</script>