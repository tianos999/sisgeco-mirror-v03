<%@page contentType="text/html" pageEncoding="utf-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div class="toggler" >
    <div id="effect" class="ui-widget-content ui-corner-all">        
        <p class="titulo1 ui-widget-header ui-corner-all">RECORRIDO DEL ${recorridoReclamo.tipoDocReclamo.descripcion}</p>    

        <div class="w95 tdIzq">
            N&Uacute;MERO DE ${recorridoReclamo.tipoDocReclamo.descripcion}&emsp;&emsp;${recorridoReclamo.numDocReclamo}
        </div>        
        
        <br/>
        <table id="listRRRRA_Mac">
            <thead>
                <tr>
                    <th>fecSeg</th>
                    <th>areaAct</th>
                    <th>tarAct</th>
                    <th>fecTar</th>
                    <th>areaSig</th>
                    <th>tarSig</th>
                </tr>
            </thead>           
            <tbody>
                <c:forEach items="${recorridoReclamo.lista}" var="seguimiento">
                    <tr>
                        <td>${seguimiento.fechaSeguimiento}</td>
                        <td>${seguimiento.idAreaActualTDesc}</td>
                        <td>${seguimiento.tareaAreaActual}</td>
                        <td>${seguimiento.fechaTareaRealizada}</td>
                        <td>${seguimiento.idAreaSiguienteTDesc}</td>
                        <td>${seguimiento.tareaAreaSiguiente}</td>                        
                    </tr>
                </c:forEach>
            </tbody>
        </table>        
        <div id="plistRRRRA_Mac"></div>
        <br/>
        <div>
            <button type="button" id="btnRegresarRRRRA_Mac">REGRESAR</button>
        </div>
        <input type="hidden" id="txtHTipDocRRRRA_Mac" name="txtHTipDocRRRRA_Mac" value="${idTipoDoc}"/>
        <input type="hidden" id="txtHNumDocRRRRA_Mac" name="txtHNumDocRRRRA_Mac" value="${recorridoReclamo.numDocReclamo}"/>
        <input type="hidden" id="txtHFlujoRRRRA_Mac" name="txtHFlujoRRRRA_Mac" value="${flowExecutionUrl}"/>
      
        <input type="hidden" id="txtHIdProvinciaRRRRA_Mac" name="txtHIdProvinciaRRRRA_Mac" value="${idProvincia}"/>
        <input type="hidden" id="txtHdescProvinciaRRRRA_Mac" name="txtHdescProvinciaRRRRA_Mac" value="${descProvincia}"/>
        <input type="hidden" id="txtHIdDistritoRRRRA_Mac" name="txtHIdDistritoRRRRA_Mac" value="${idDistrito}"/>
        <input type="hidden" id="txtHdescDistritoRRRRA_Mac" name="txtHdescDistritoRRRRA_Mac" value="${descDistrito}"/>
        <input type="hidden" id="txtHfechaInicialRRRRA_Mac" name="txtHfechaInicialRRRRA_Mac" value="${fechaInicial}"/>
        <input type="hidden" id="txtHfechaFinalRRRRA_Mac" name="txtHfechaFinalRRRRA_Mac" value="${fechaFinal}"/>
    </div>
</div>
<script type="text/javascript">
    inicializar_mac_recorridoReclamoRecursoRA(${idArea},${todos});
    $(document).ready(function(){
        after_ready_mac_recorridoReclamoRecursoRA();
    });               
</script>