<%@page contentType="text/html" pageEncoding="utf-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div class="toggler" >
    <div id="effect" class="ui-widget-content ui-corner-all">        
        <p class="titulo1 ui-widget-header ui-corner-all">RECORRIDO DE LA SOLICITUD</p>    
        
        <br/>
        <table id="listRS_Com">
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
                <c:forEach items="${recorridoSolicitud.listSeguimientoSolicitud}" var="seguimiento">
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
        <div id="plistRS_Com"></div>
        <br/>
        <div>
            <button type="button" id="btnRegresarRS_Com">REGRESAR</button>
        </div>
        <input type="hidden" id="txtHFlujoRS_Com" name="txtHFlujoRS_Com" value="${flowExecutionUrl}">
        <input type="hidden" id="txtHnumSolRS_Com" name="txtHnumSolRS_Com" value="${numSol}">
        
        <input type="hidden" id="txtHIdProvinciaRS_Com" name="txtHIdProvinciaRS_Com" value="${idProvincia}"/>
        <input type="hidden" id="txtHdescProvinciaRS_Com" name="txtHdescProvinciaRS_Com" value="${descProvincia}"/>
        <input type="hidden" id="txtHIdDistritoRS_Com" name="txtHIdDistritoRS_Com" value="${idDistrito}"/>
        <input type="hidden" id="txtHdescDistritoRS_Com" name="txtHdescDistritoRS_Com" value="${descDistrito}"/>
        <input type="hidden" id="txtHfechaInicialRS_Com" name="txtHfechaInicialRS_Com" value="${fechaInicial}"/>
        <input type="hidden" id="txtHfechaFinalRS_Com" name="txtHfechaFinalRS_Com" value="${fechaFinal}"/>
    </div>
</div>
<script type="text/javascript">
    inicializar_cat_recorridoSolicitud(${idArea});
    $(document).ready(function(){
        after_ready_cat_recorridoSolicitud();
    });               
</script>