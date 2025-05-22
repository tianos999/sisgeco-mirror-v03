<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@taglib uri="/tlds/funciones" prefix="fun"%>
<div id="divPadreSectorMSCA_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE SECTOR DE CALIDAD DE AGUA</p>        
            <hr/>        
            <div id="mensajeMSCA_Cat" class="mensaje">
                <span class="lbinfo">SELECCIONE UN SECTOR PARA ACTUALIZAR O REGISTRE UNO NUEVO</span>
            </div>
            <hr/>
            <br/>
            <table border="0" id="listSectorMSCA_Cat">
                <thead>
                    <tr>
                        <th>id</th>
                        <th>acc</th>                        
                        <th>numeroSunass</th>                        
                        <th>provincia</th>
                        <th>idProvincia</th>
                        <th>distrito</th>
                        <th>idDistrito</th>
                        <th>desc</th>
                        <th>habilitado</th>
                        <th>habilitadoSunass</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${listaSectorCalidadAgua}" var="sector">
                        <tr>
                            <td>${sector.numSector}</td>
                            <td>
                                <c:set value="${fun:parse(sector.numSector,10)}" var="order"></c:set>                                
                                <input type='button' class='btnTr' id="btnDetalleMSCA_Cat_${order}" onclick='editarSectorMSCA_Cat(${sector.numSector});' value='${sector.numSector}'>
                            </td>                            
                            <td>${sector.numeroSunass}</td>
                            <td>${sector.descripcionProvincia}</td>
                            <td>${sector.idProvincia}</td>
                            <td>${sector.descripcionDistrito}</td>                        
                            <td>${sector.idDistrito}</td>
                            <td>${sector.descripcionSector}</td>
                            <td><c:if test="${sector.habilitado}">SI</c:if> <c:if test="${not sector.habilitado}">NO</c:if></td>
                            <td><c:if test="${sector.habilitadoSunass}">SI</c:if> <c:if test="${not sector.habilitadoSunass}">NO</c:if></td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <div id="plistSectorMSCA_Cat"></div>          
            <br/>
            <div>
                <button type="button" class="tdCent" id="btnNuevoSectorMSCA_Cat" name="btnNuevoSectorMSCA_Cat" >NUEVO SECTOR CALIDAD AGUA</button>
            </div>            
        </div>
        <input type="hidden" name="idFlujoMSCA_Cat" id="idFlujoMSCA_Cat" value="${flowExecutionUrl}" />
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function() {
        inicia_cat_mantenimientoSectorCalidadAgua();
    });
</script>