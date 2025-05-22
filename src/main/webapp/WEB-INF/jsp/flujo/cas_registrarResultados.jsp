<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:useBean id="accionesRechazo"  scope="request" class="pojo.LevantaResultadoAccionesRechazo" ></jsp:useBean>
<c:set var="hayConMalFormato" value="${accionesRechazo.parseExcelExceptions.size()>0}"></c:set>
<c:set var="hayConInconsistencias" value="${accionesRechazo.acciones.size()>0}"></c:set>
<div id="divRRA_CAS">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">PROCESAR RESULTADOS DE ACCIONES</p>
            <div align="center" class="w100" >
                <form:form modelAttribute="subirFicheroResultadoAcciones" method="post" enctype="multipart/form-data">                    
                    <div id="mensajeInfoRRA_CAS"></div>
                    <div id="mensArchiSaveRRA_CAS" class="mensaje"></div>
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
                                    <form:input id="archivoSubirFicheroResultadoAcciones" path="archivoSubirFicheroResultadoAcciones" type="file" />
                                    &nbsp;&nbsp;&nbsp;&nbsp;
                                </td>
                                <td class="tdDer">
                                    &nbsp;
                                    <button id="btnCargarRRA_CAS" name="btnCargarRRA_CAS" type="button" value="PROCESAR" >PROCESAR</button>
                                </td>
                            </tr>
                        </tbody>
                    </table>                
                </form:form>
            </div>
            <div class="mensaje" id="mensArchiProcesadoRRA_CAS"></div>
            <c:if test="${hayConMalFormato or hayConInconsistencias}">
                <div class="mensaje">
                    <span class="lbFracaso">VERIFICAR LAS SIGUIENTES ACCIONES</span>
                </div>
            </c:if>
            <c:if test="${hayConMalFormato}">
                <c:set var="accionesMalFormato" value="${accionesRechazo.parseExcelExceptions}" ></c:set>
                <c:set var="mensajes" value="${accionesRechazo.mapNombreColumnas}" ></c:set>
                <table id="tablaFormatoRRA_CAS">
                    <thead>
                        <tr>
                            <th>fila</th>
                            <th>columna</th>
                            <th>contenido</th>
                            <th>debeser</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${accionesMalFormato}" var="accion" >
                            <tr>
                                <td>${accion.fila}</td>
                                <td>${mensajes.get(accion.columna)}</td>
                                <td>${accion.contenido}</td>
                                <td>${accion.tipo}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                <div id="ptablaFormatoRRA_CAS"></div>
                <br/>
            </c:if>
                
            <c:if test="${hayConInconsistencias}">
                <c:set var="accionesRechazadas" value="${accionesRechazo.acciones}" ></c:set>
                <c:set var="mensajes" value="${accionesRechazo.mapaMensajes}" ></c:set>
                <table id="tablaInconsistenciasRRA_CAS">
                    <thead>
                        <tr>
                            <th>id</th>
                            <th>numInscripcion</th>
                            <th>codTipoAccion</th>
                            <th>error</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${accionesRechazadas}" var="accion" >
                            <tr>
                                <td>${accion.id}</td>
                                <td>${accion.numInscripcion}</td>
                                <td>${accion.codTipoAccion}</td>
                                <td>${mensajes.get(accion.error)}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                <div id="ptablaInconsistenciasRRA_CAS"></div>
                <br/>
            </c:if>
            <div>
                <button id="btnCerrarRRA_CAS" name="btnCerrarRRA_CAS" type="button">CERRAR</button>
            </div> 
        </div>        
        <input type="hidden" id="flujoRRA_CAS" value="${flowExecutionUrl}"/>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        var isSave = ${isSave};
        var isProcesado = ${isArchivoProcesado};
        var mensajeGuardado= '${mensajeGuardado}';
        var mensajeArchivoProcesado= '${mensajeArchivoProcesado}';
        inicializar_cas_registrarResultados(isSave,isProcesado,mensajeGuardado,mensajeArchivoProcesado);
        <c:if test="${hayConMalFormato or hayConInconsistencias}">
                $("#btnCerrarRRA_CAS").button();
                estilizaBoton("#btnCerrarRRA_CAS",BTN.CANCELAR);
                $("#btnCerrarRRA_CAS").click(function(){
                    cerrarPestania();
                });
                $("#btnCerrarRRA_CAS").show();           
        </c:if>
        <c:if test="${hayConMalFormato}">
                crearTablaFormatoRRA_CAS();         
        </c:if>
        <c:if test="${hayConInconsistencias}">
                crearTablaInconsistenciaRRA_CAS();  
        </c:if>
    });
</script>