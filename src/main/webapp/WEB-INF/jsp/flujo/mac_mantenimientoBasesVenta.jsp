<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div id="divPadreBaseMBV_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE BASES EN VENTA</p>
            <hr />
            <div id="mensajeMBV_Mac" class="mensaje "><span class='lbinfo2'> SE OBTUVIERON 
                    <c:out default="0" value="${listadoBases.size()}"></c:out>
                    BASE(S)</span>
            </div>
            <hr />
            <br />
            <table id="listaBasesMBV_Mac">
                <thead>
                    <tr>
                        <th>id</th>
                        <th>id_btn</th>
                        <th>descripcion</th>
                        <th>precio</th>
                        <th>flag_habilitado</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${listadoBases}" var="base">
                        <tr>
                            <td>${base.idCorrTbBasesEnVenta}</td> 
                            <td>
                                <input type='button' class='btnTr' onclick='editarBaseMBV_Mac(${base.idCorrTbBasesEnVenta})' value='${base.idCorrTbBasesEnVenta}'>
                            </td>
                            <td>${base.descripcion}</td>
                            <td>${base.precioSinIgv}</td>                            
                            <td><c:if test="${base.flagHabilitado eq true}">SI</c:if><c:if test="${base.flagHabilitado ne true}">NO</c:if></td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <div id="plistaBasesMBV_Mac"></div>            
            <br/>
            <div>
                <button type="button" class="tdCent" id="btnNuevaBaseMBV_Mac" name="btnNuevaBaseMBV_Mac" >NUEVA BASE EN VENTA</button>
            </div>            
        </div>
        <input type="hidden" name="idFlujoMBV_Mac" id="idFlujoMBV_Mac" value="${flowExecutionUrl}" />
    </div>
</div>
<script type="text/javascript">    
    inicializar_mac_mantenimientoBaseVenta();
    $(document).ready(function() {
        crearTablaBaseMBV_Mac("#listaBasesMBV_Mac","#plistaBasesMBV_Mac");
    });
</script>