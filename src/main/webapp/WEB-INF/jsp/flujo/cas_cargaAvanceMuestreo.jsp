<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:useBean id="muestreoRechazo"  scope="request" class="pojo.LevantaMuestreoRechazo" ></jsp:useBean>
<c:set var="hayConMalFormato" value="${muestreoRechazo.parseExcelExceptions.size()>0}"></c:set>
<c:set var="hayConInconsistencias" value="${muestreoRechazo.muestreos.size()>0}"></c:set>
<div id="divCAM_CAS">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">PROCESAR AVANCE DE MUESTREO</p>
            <div align="center" class="w100" >
                <form:form modelAttribute="subirFicheroAvanceMuestreo" method="post" enctype="multipart/form-data">                    
                    <div id="mensajeInfoCAM_CAS"></div>
                    <div id="mensArchiSaveCAM_CAS" class="mensaje"></div>
                    <table border="0" class="w70" cellspacing="5"  align="center">
                        <thead>
                            <tr>
                                <th class="w50"></th>
                                <th class="w50"></th>                                
                            </tr>
                        </thead>
                        <tbody>                                                 
                            <tr>                                
                                <td class="tdDer">SUBIR ARCHIVO&nbsp;&nbsp;
                                    <form:input id="archivoSubirFicheroAvanceMuestreo" path="archivoSubirFicheroAvanceMuestreo" type="file" />
                                    &nbsp;&nbsp;&nbsp;&nbsp;
                                </td>
                                <td class="tdDer">
                                    &nbsp;
                                    <button id="btnCargarCAM_CAS" name="btnCargarCAM_CAS" type="button" value="PROCESAR" >PROCESAR</button>
                                </td>
                            </tr>
                        </tbody>
                    </table>                
                </form:form>
            </div>
            <div class="mensaje" id="mensArchiProcesadoCAM_CAS"></div>
            <c:if test="${hayConMalFormato or hayConInconsistencias}">
                <div class="mensaje">
                    <span class="lbFracaso">VERIFICAR LOS SIGUIENTES MUESTREOS</span>                    
                </div>           
            </c:if>
            <c:if test="${hayConMalFormato}">                    
                <c:set var="muestreoMalFormato" value="${muestreoRechazo.parseExcelExceptions}" ></c:set>                                
                <c:set var="mensajes" value="${muestreoRechazo.mapNombreColumnas}" ></c:set>                
                <table id="tablaFormatoCAM_CAS">
                    <thead>
                        <tr>
                            <th>fila</th>
                            <th>columna</th>
                            <th>contenido</th>
                            <th>debeser</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${muestreoMalFormato}" var="muestreo" >
                            <tr>
                                <td>${muestreo.fila}</td>
                                <td>${mensajes.get(muestreo.columna)}</td>
                                <td>${muestreo.contenido}</td>
                                <td>${muestreo.tipo}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                <div id="ptablaFormatoCAM_CAS"></div>
                <br/>                
            </c:if>
                
            <c:if test="${hayConInconsistencias}">                            
                <c:set var="muestreosRechazados" value="${muestreoRechazo.muestreos}" ></c:set>
                <c:set var="mensajes" value="${muestreoRechazo.mapaMensajes}" ></c:set> 
                <table id="tablaInconsistenciasCAM_CAS">
                    <thead>
                        <tr>
                            <th>id</th>
                            <th>numInscripcion</th>
                            <th>error</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${muestreosRechazados}" var="muestreo" >
                            <tr>
                                <td>${muestreo.id}</td>
                                <td>${muestreo.numInscripcion}</td>
                                <td>${mensajes.get(muestreo.error)}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                <div id="ptablaInconsistenciasCAM_CAS"></div>
                <br/>                
            </c:if>    
            <div>
                <button id="btnCerrarCAM_CAS" name="btnCerrarCAM_CAS" type="button">CERRAR</button>
            </div> 
        </div>        
        <input type="hidden" id="flujoCAM_CAS" value="${flowExecutionUrl}"/>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        var isSave = ${isSave};
        var isProcesado = ${isArchivoProcesado};
        var mensajeGuardado= '${mensajeGuardado}';
        var mensajeArchivoProcesado= '${mensajeArchivoProcesado}';
        inicializar_cas_cargarAvanceMuestreo(isSave,isProcesado,mensajeGuardado,mensajeArchivoProcesado);
        <c:if test="${hayConMalFormato or hayConInconsistencias}">
                $("#btnCerrarCAM_CAS").button();
                estilizaBoton("#btnCerrarCAM_CAS",BTN.CANCELAR);
                $("#btnCerrarCAM_CAS").click(function(){
                    cerrarPestania();
                });
                $("#btnCerrarCAM_CAS").show();           
        </c:if>
        <c:if test="${hayConMalFormato}">
                crearTablaFormatoCAM_CAS();         
        </c:if>
        <c:if test="${hayConInconsistencias}">
                crearTablaInconsistenciaCAM_CAS();  
        </c:if>
    });
</script>