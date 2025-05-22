<%-- 
    Document   : seg_mantenimientoNotificacionesSisgeco
    Created on : 12/06/2017, 04:02:35 PM
    Author     : Luis Gabriel 
--%>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="utf-8"%>
<div id="divMantTablaMantenimientoNotificacionesSisgeco_Seg">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE NOTIFICACIONES SISGECO</p>

            <br />
            <table id="listaNotificaciones_Seg">
                <thead>
                    <tr>
                        <th>id</th>
                        <th>id_btn</th>
                        <th>titulo</th>
                        <th>descripcion</th>
                        <th>fecha_inicio</th>
                        <th>fecha_fin</th>
                        <th>sistemas</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${notificacionesSisgeco}" var="notificacion">
                        <tr>
                            <td>${notificacion.idNotificacionSisgeco}</td> 
                            <td>
                                <input type='button' class='btnTr' onclick="CargarAdministrarNotificacion_Seg('${notificacion.idNotificacionSisgeco}', '${notificacion.titulo}', '${notificacion.descripcion}', '${notificacion.fechaInicio}', '${notificacion.fechaFin}', '${notificacion.sistemas}', '${notificacion.observacion}')" value='${notificacion.idNotificacionSisgeco}'>
                            </td>
                            <td>${notificacion.titulo}</td>
                            <td>${notificacion.descripcion}</td>                            
                            <td>${notificacion.fechaInicio}</td>                            
                            <td>${notificacion.fechaFin}</td>                            
                            <td>${notificacion.sistemas}</td>                            
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <div id="plistaNotificaciones_Seg"></div>            
            <br/>
            <div>
                <button type="button" class="tdCent" id="btnNuevoNotificacionesSisgeco_Seg" name="btnNuevoNotificacionesSisgeco_Seg" >NUEVA NOTIFICACI&Oacute;N</button>
            </div>            
        </div>
        <input type="hidden" name="idFlujoMantenimientoNotificacionesSisgeco_Seg" id="idFlujoMantenimientoNotificacionesSisgeco_Seg" value="${flowExecutionUrl}" />
    </div>
</div>
<script type="text/javascript">
    inicializar_mantenimientoNotificacionesSisgeco_Seg();
    $(document).ready(function () {
        crearTablaNotificaciones_Seg("#listaNotificaciones_Seg", "#plistaNotificaciones_Seg");
        modificarFormatoNotificaciones_Seg();

    });
</script>
