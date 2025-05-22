<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div id="divPadreMSS_Cat" >
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloDatSumRUF_Cat">ADMINISTRAR SUMINISTRO SUBSIDIADO</p>
            <br />    
            
            <table id="listaSuministroSubsidiados">
                <thead>
                    <tr>
                        <th>idCorrSuministroSubsidiado</th>
                        <th>numInscripcion</th>
                        <th>nombreTitularSuministro</th>
                        <th>direccionTitularSuministro</th>
                        <th>fechaVigencia</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${suministrosSubsidiados}" var="ss" >
                        <tr>
                            <td><input type="button" id="btnSig${ss.idCorrSuministroSubsidiado}cargarDetalle_MSS" onclick="actualizar_MSS('${ss.idCorrSuministroSubsidiado}')" class="btnTr" value="${ss.idCorrSuministroSubsidiado}"></td>
                            <td>${ss.tbSuministro.numInscripcion}</td>
                            <td>${ss.tbSuministro.nombreTitularSuministro}</td> 
                            <td>${ss.tbSuministro.direccionTitularSuministro}</td>
                            <td>${ss.fechaVigencia}</td>   
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
                <div id="plistaSuministroSubsidiados"></div>
            <br />
            <div class="tdCent w85">
                <button type="button" id="btnNuevoMSS_Cat" name="btnNuevoMSS_Cat" >NUEVO</button>                
            </div>
        </div>
        <input type="hidden" id="idFlujoMSS_Cat" name="idFlujoMSS_Cat" value="${flowExecutionUrl}" />    
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function () {
        inicializar_cat_mantenimientoSuministroSubsidiado();
    });
</script>