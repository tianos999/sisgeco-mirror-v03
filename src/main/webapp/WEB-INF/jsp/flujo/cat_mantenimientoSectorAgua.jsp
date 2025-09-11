
<%-- 
    Document   : cat_mantenimientoSectorAgua
    Created on : 2012, 08:45:41 AM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@taglib uri="/tlds/funciones" prefix="fun"%>
<div id="divPadreSectorMSA_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE SECTOR DE AGUA</p>        
            <hr/>        
            <div id="mensajeMSA_Cat" class="mensaje">
                <span class="lbinfo">SELECCIONE UN SECTOR PARA ACTUALIZAR O REGISTRE UNO NUEVO</span>
            </div>
            <hr/>
            <br/>
            <table border="0" id="listSectorMSA_Cat">
                <thead>
                    <tr>
                        <th>id</th>
                        <th>acc</th>                        
                        <th>provincia</th>
                        <th>idProvincia</th>
                        <th>distrito</th>
                        <th>idDistrito</th>
                        <th>desc</th>
                        <th>habilitado</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${listaSectorAgua}" var="sector">
                        <tr>
                            <td>${sector.numSector}</td>
                            <td>
                                <c:set value="${fun:parse(sector.numSector,10)}" var="order"></c:set>                                
                                <input type='button' class='btnTr' id="btnDetalleMSA_Cat_${order}" onclick='editarSectorMSA_Cat(${sector.idProvincia},${sector.idDistrito},${sector.numSector});' value='${sector.numSector}'>
                            </td>                            
                            <td>${sector.descripcionProvincia}</td>
                            <td>${sector.idProvincia}</td>
                            <td>${sector.descripcionDistrito}</td>                        
                            <td>${sector.idDistrito}</td>
                            <td>${sector.descripcionSector}</td>
                            <td><c:if test="${sector.habilitado}">SI</c:if> <c:if test="${not sector.habilitado}">NO</c:if></td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <div id="plistSectorMSA_Cat"></div>          
            <br/>
            <div>
                <button type="button" class="tdCent" id="btnNuevoSectorMSA_Cat" name="btnNuevoSectorMSA_Cat" >NUEVO SECTOR AGUA</button>
            </div>
            <div>
                <button type="button" class="tdCent" id="btnImportarSectorMSA_Cat" name="btnImportarSectorMSA_Cat">IMPORTAR</button>
            </div>                
        </div>
        <input type="hidden" name="idFlujoMSA_Cat" id="idFlujoMSA_Cat" value="${flowExecutionUrl}" />
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function() {
        inicia_cat_mantenimientoSectorAgua();
    });
</script>