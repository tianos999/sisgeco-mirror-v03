<%-- 
    Document   : cat_mantenimientoSectorDesague
    Created on : 02/04/2012, 09:06:16 AM
    Author     : jacosta
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@taglib uri="/tlds/funciones" prefix="fun"%>
<div id="divPadreSectorMSD_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE SECTOR DE DESAG&Uuml;E</p>        
            <hr/>        
            <div id="mensajeMSD_Cat" class="mensaje">
                <span class="lbinfo">SELECCIONE UN SECTOR PARA ACTUALIZAR O REGISTRE UNO NUEVO</span>
            </div>
            <hr/>
            <br/>
            <table border="0" id="listSectorMSD_Cat">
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
                    <c:forEach items="${listaSectorDesague}" var="sector">
                        <tr>
                            <td>${sector.numSector}</td>
                            <td>
                                <c:set value="${fun:parse(sector.numSector,10)}" var="order"></c:set>                                
                                <input type='button' class='btnTr' id="btnDetalleMSD_Cat_${order}" onclick='editarSectorMSD_Cat(${sector.idProvincia},${sector.idDistrito},${sector.numSector});' value='${sector.numSector}'>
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
            <div id="plistSectorMSD_Cat"></div>          
            <br/>
            <div>
                <button type="button" class="tdCent" id="btnNuevoSectorMSD_Cat" name="btnNuevoSectorMSD_Cat" >NUEVO SECTOR DESAG&Uuml;E</button>
            </div>            
        </div>
        <input type="hidden" name="idFlujoMSD_Cat" id="idFlujoMSD_Cat" value="${flowExecutionUrl}" />
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function() {
        inicia_cat_mantenimientoSectorDesague();
    });
</script>
