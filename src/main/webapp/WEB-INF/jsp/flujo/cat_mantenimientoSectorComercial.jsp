<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div id="divPadreSectorMSC_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE SECTOR COMERCIAL</p>
            <hr />
            <div id="mensajeMSC_Cat" class="mensaje "><span class='lbinfo2'> SE OBTUVIERON 
                    <c:out default="0" value="${sectoresComerciales.size()}"></c:out>
                    SECTOR(ES)</span>
            </div>
            <hr />
            <br />
            <table border="0" id="listSectoreMSC_Cat">
                <thead>
                    <tr>
                        <th>id</th>
                        <th>acc</th>
                        <th>desc</th>
                        <th>prov</th>
                        <th>dist</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${sectoresComerciales}" var="sectorComercial">
                        <tr>
                            <td>${sectorComercial.tbSectorComercialPK.idSectorComercial}</td>
                            <td>
                                <input type='button' class='btnTr' onclick='editarSectorMSC_Cat(${sectorComercial.tbSectorComercialPK.idSectorComercial}, ${sectorComercial.tbSectorComercialPK.idProvincia},${sectorComercial.tbSectorComercialPK.idDistrito})' value='${sectorComercial.tbSectorComercialPK.idSectorComercial}'>
                            </td>
                            <td>${sectorComercial.descripcionSector}</td>
                            <td>${sectorComercial.tbDistrito.tbProvincia.descripcionProvincia}</td>
                            <td>${sectorComercial.tbDistrito.descripcionDistrito}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <div id="plistSectoreMSC_Cat"></div>            
            <br/>
            <div>
                <button type="button" class="tdCent" id="btnNuevoSectorMSC_Cat" name="btnNuevoSectorMSC_Cat" >NUEVO SECTOR COMERCIAL</button>
            </div>            
        </div>
        <input type="hidden" name="idFlujoMSC_Cat" id="idFlujoMSC_Cat" value="${flowExecutionUrl}" />
    </div>
</div>
<script type="text/javascript">    
    inicializar_cat_MantenimientoSectorComercial();
    $(document).ready(function() {
        crearTablaSectorMSC_Cat("#listSectoreMSC_Cat","#plistSectoreMSC_Cat");
    });
</script>