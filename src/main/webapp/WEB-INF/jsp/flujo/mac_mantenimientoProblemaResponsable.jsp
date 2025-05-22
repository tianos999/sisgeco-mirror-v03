<%-- 
    Document   : mac_mantenimientoProblemaResponsable
    Created on : 2020, 12:29:19 PM
    Author     : papu
--%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<div id="divPadreMRP_Mac" >
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloDatSumRUF_Mac">ADMINISTRAR RESPONSABLES</p>
            <br />
            <table id="listaMantResponsableMRP_Mac">
                <thead>
                    <tr>
                        <th>idCorrResponsable</th>
                        <th>descProvincia</th>
                        <th>descDistrito</th>
                        <th>nombres</th>
                        <th>descripcionProblema</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${listaProblemaResponsable}" var="Responsable" >
                        <tr>
                            <td><input type="button" id="btnSig${Responsable.idCorrProblemaResponsable}MantResponsable_Mac" onclick="cargarDetalleMantResponsable_Mac('${Responsable.idCorrProblemaResponsable}')" class="btnTr" value="${Responsable.idCorrProblemaResponsable}"></td>
                            <td>${Responsable.descProvincia}</td>
                            <td>${Responsable.descDistrito}</td>
                            <td>${Responsable.nombreResponsable}</td>
                            <td>${Responsable.descripcionProblema}</td>   
                        </tr> 
                    </c:forEach>
                </tbody>
            </table>
            <div id="plistaMantResponsableMRP_Mac"></div>
            <br />
            <div class="tdCent w85">
                <button type="button" id="btnNuevoResponsableMRP_Mac" name="btnNuevoResponsableMRP_Mac" >NUEVO</button>                
            </div>
        </div>
        <input type="hidden" id="idFlujoMRP_Mac" name="idFlujoMRP_Mac" value="${flowExecutionUrl}" />    
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function () {
        inicializarMacMantenimientoProblemaResponsable();
    });


</script>