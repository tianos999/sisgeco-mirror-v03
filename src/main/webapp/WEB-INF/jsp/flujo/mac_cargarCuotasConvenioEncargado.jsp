<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="crearTablas" value="${false}" ></c:set>
<c:set var="crearTablaRechazadas" value="${false}" ></c:set>
<div id="divCCCE_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">&Aacute;REA COMERCIAL.  - CARGAR CUOTAS CONVENIOS POR ENCARGATURA</p>
        
            <div align="center" class="w100" >
                <form:form modelAttribute="subirFicheroCuotasConvenioEncargado" method="post" enctype="multipart/form-data">                    
                    <div id="mensajeInfoCCCE_Mac"></div>
                    <div id="mensArchiSaveCCCE_Mac" class="mensaje"></div>
                    <table border="0" class="w70" cellspacing="5"  align="center">
                        <thead>
                            <tr>
                                <th class="w35"></th>
                                <th class="w65"></th>                                
                            </tr>
                        </thead>
                        <tbody>
                            <tr>                                
                                <td class="tdDer" >ID PROYECTO 

                                </td>
                                <td class="tdIzq">
                                    <form:input  id="id_proyecto_CCCE_Mac" path="id_proyecto_CCCE_Mac" type="text" size="4" class="tdCent" />

                                    <input  type="text" name="desc_proyecto_CCCE_Mac" id="desc_proyecto_CCCE_Mac" size="20" />
                                </td>
                            </tr>
                            <tr>                                
                                <td class="tdDer">SUBIR ARCHIVO
                                </td>
                                <td class="tdIzq">
                                    <form:input id="archivoSubirFicheroCuotasConvenio" path="archivoSubirFicheroCuotasConvenio" type="file" /> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                </td>
                            </tr>
                            <tr>
                                <td colspan="2" align="center">
                                    <button id="btnCargarCCCE_Mac" name="btnCargarCCCE_Mac" type="button" value="CARGAR" >CARGAR</button>
                                    <button id="btnDescargarFormatoCCCE_Mac" type="button" >DESCARGAR FORMATO</button>
                                </td>
                            </tr>
                        </tbody>
                    </table>                
                </form:form>
            </div>
            <div class="mensaje" id="mensArchiProcesadoCCCE_Mac">
                <c:if test="${isProcesoExitoso}"><span class="lbinfo2">${mensajeGuardado}</span></c:if>
                <c:if test="${!isProcesoExitoso}"><span class="lbFracaso">${mensajeGuardado}</span></c:if>
                
                
            </div>




            <c:if test="${!isSave and isNuevo==0  and( (fichero.listaParse.size()>0) or  (fichero.listaRepetidos.size()>0))}">
                <c:set var="crearTablas" value="${true}"/>
                <div class="mensaje">
                    <span class="lbFracaso">VERIFICAR LOS SIGUIENTES REGISTROS</span>                    
                </div>  
                <div class="w80">
                    <table class="w95 tdTop">
                        <thead>
                            <tr>
                                <th class="w60"></th>
                                <th class="w35"></th>                        
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td class="tdTop">
                                    <table id="tablaParseLCCCE_Mac" class="tdTop">
                                        <thead>
                                            <tr>
                                                <th>fil</th>
                                                <th>col</th>
                                                <th>con</th>
                                                <th>obs</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <c:forEach items="${fichero.listaParse}" var="row">
                                                <tr>
                                                    <td>${row.fila}</td>
                                                    <td>${row.columna}</td>
                                                    <td>${row.contenido}</td>
                                                    <td>${row.tipo}</td>
                                                </tr>
                                            </c:forEach>
                                        </tbody>
                                    </table>
                                    <div id="ptablaParseLCCCE_Mac"></div>
                                </td>
                                <td class="tdTop">
                                    <table id="tablaRepetidosLCCCE_Mac" class="tdTop">
                                        <thead>
                                            <tr>                                                
                                                <th>id</th>                                                
                                            </tr>
                                        </thead>
                                        <tbody>                                            
                                            <c:forEach items="${fichero.listaRepetidos}" var="row">
                                                <tr>
                                                    <td>${row.numInscripcion}</td>                       
                                                </tr>
                                            </c:forEach>
                                        </tbody>
                                    </table>
                                    <div id="ptablaRepetidosLCCCE_Mac"></div>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div> 
            </c:if>

            <c:if test="${isSave and isNuevo==0 and not isProcesoExitoso}">
                <c:set var="crearTablaRechazadas" value="${true}" ></c:set>
                <c:set var="mensajes" value="${fichero.cuotasConvenioEncargo.mapaMensajes}"/>
                <br>                                                  
                <div class="w100">   
                    <table id="tablaRechazadosLCCCE_Mac" class="tdTop">
                        <thead>
                            <tr>                                                
                                <th>id</th>
                                <th>ms</th>
                            </tr>
                        </thead>
                        <tbody>                                            
                            <c:forEach items="${fichero.cuotasConvenioEncargo.lecturasRechazadas}" var="lec">
                                <tr>
                                    <td>${lec.id}</td>
                                    <td>${lec.ms}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                    <div id="ptablaRechazadosLCCCE_Mac"></div>
                </div>
            </c:if>         
            <br/>                

            <div>
                <input type="button" id="btnCerrarCCCE_Mac" name="btnCerrarCCCE_Mac" value="Cerrar">
            </div> 
        </div>        
        <input type="hidden" id="flujoCCCE_Mac" value="${flowExecutionUrl}"/>
    </div>
</div>
<script type="text/javascript">         
    $(document).ready(function(){
        var isSave = '${isSave}';
        var isProcesado = '${isArchivoProcesado}';
        var mensajeGuardado= '${mensajeGuardado}';
        var mensajeArchivoProcesado= '${mensajeArchivoProcesado}';
        
        var crearTablas = ${crearTablas};
        var crearTablaRechazadas = ${crearTablaRechazadas};        
        inicializar_mac_cargarCuotasConvenioEncargado(crearTablas, crearTablaRechazadas,${listaConvenioEncargatura});        
        
    });
    
</script>