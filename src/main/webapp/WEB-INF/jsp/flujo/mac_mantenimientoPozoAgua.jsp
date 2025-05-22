<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div id="divPadreSectorMMPA_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE POZOS</p>
            <hr />
            <div id="mensajeMMPA_Mac" class="mensaje "><span class='lbinfo2'> SE OBTUVIERON 
                    <c:out default="0" value="${listaPozosAgua.size()}"></c:out>
                    POZO(S)</span>
            </div>
            <hr />
            <br />
            <table border="0" id="listaPozosMMPA_Mac">
                <thead>
                    <tr>
                        <th>id</th>
                        <th>id_btn</th>
                        <th>prov</th>
                        <th>dist</th>
                        <th>desc</th>
                        <th>estad</th> 
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${listaPozosAgua}" var="pozoAgua">
                        <tr>
                            <td>${pozoAgua.idCorrPozo}</td> 
                            <td>
                                <input type='button' class='btnTr' onclick='editarPozoMMPA_Mac(${pozoAgua.idProvincia}, ${pozoAgua.idDistrito},${pozoAgua.idCorrPozo})' value='${pozoAgua.idCorrPozo}'>
                            </td>
                            <td>${pozoAgua.descProvincia}</td>
                            <td>${pozoAgua.descDistrito}</td>
                            <td>${pozoAgua.descripcion}</td>
                            <td>${pozoAgua.estado}</td>
                            
                            
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <div id="plistaPozosMMPA_Mac"></div>            
            <br/>
            <div>
                <button type="button" class="tdCent" id="btnNuevoSectorMMPA_Mac" name="btnNuevoSectorMMPA_Mac" >NUEVO POZO </button>
            </div>            
        </div>
        <input type="hidden" name="idFlujoMMPA_Mac" id="idFlujoMMPA_Mac" value="${flowExecutionUrl}" />
    </div>
</div>
<script type="text/javascript">    
    inicializar_mac_mantenimientoPozoAgua();
    $(document).ready(function() {
        crearTablaPozoMMPA_Mac("#listaPozosMMPA_Mac","#plistaPozosMMPA_Mac");
    });
</script>