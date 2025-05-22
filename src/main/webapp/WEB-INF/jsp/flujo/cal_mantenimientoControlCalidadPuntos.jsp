<%-- 
    Document   : cal_mantenimientoControlCalidadPuntos
    Created on : 03/06/2016, 04:37:05 PM
    Author     : Luis Gabriel 
--%>

<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="utf-8"%>
<div id="divMantTablaControlCalidadPuntos_Cal">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE PUNTOS DE CONTROL DE CALIDAD</p>

            <br />
            <table id="listaPuntosCC_Cal">
                <thead>
                    <tr>
                        <th>id</th>
                        <th>id_btn</th>
                        <th>id_categoria_punto_t</th>
                        <th>id_provincia</th>
                        <th>id_distrito</th>
                        <th>num_sector_comercial</th>
                        <th>num_sector_agua</th>
                        <th>num_inscripcion</th>
                        <th>descripcion</th>
                        <th>direccion</th>
                        <th>codigo_siccal</th>
                        <th>codigo_sunass</th>

                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${listaPuntosCC}" var="punto">
                        <tr>
                            <td>${punto.idCodigoPunto}</td> 
                            <td>
                                <input type='button' class='btnTr' onclick="CargarAdministrarPuntoCC_Cal('${punto.idCodigoPunto}', '${punto.idCategoriaPuntoT}', '${punto.idProvincia}', '${punto.descProvincia}', '${punto.idDistrito}', '${punto.descDistrito}', '${punto.numSectorComercial}', '${punto.numSectorAgua}', '${punto.numInscripcion}', '${punto.descripcion}', '${punto.direccion}', '${punto.codigoSiccal}', '${punto.codigoSunass}')" value='${punto.idCodigoPunto}'>
                            </td>
                            <td>${punto.idCategoriaPuntoT}</td>
                            <td>${punto.descProvincia}</td>                            
                            <td>${punto.descDistrito}</td>                            
                            <td>${punto.numSectorComercial}</td>                            
                            <td>${punto.numSectorAgua}</td>                            
                            <td>${punto.numInscripcion}</td>                            
                            <td>${punto.descripcion}</td>                            
                            <td>${punto.direccion}</td>                            
                            <td>${punto.codigoSiccal}</td>                            
                            <td>${punto.codigoSunass}</td>                            

                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <div id="plistaPuntosCC_Cal"></div>            
            <br/>
            <div>
                <button type="button" class="tdCent" id="btnNuevoPuntoControlCalidad_Cal" name="btnNuevoPuntoControlCalidad_Cal" >NUEVO PUNTO</button>
            </div>            
        </div>
        <input type="hidden" name="idFlujoMantenimientoPuntoControlCalidad_Cal" id="idFlujoMantenimientoPuntoControlCalidad_Cal" value="${flowExecutionUrl}" />
    </div>
</div>
<script type="text/javascript">

    inicializar_cal_mantenimientoPuntoControlCalidad();
    $(document).ready(function () {
        crearTablaPuntosCC_Cal("#listaPuntosCC_Cal", "#plistaPuntosCC_Cal");
    });

</script>