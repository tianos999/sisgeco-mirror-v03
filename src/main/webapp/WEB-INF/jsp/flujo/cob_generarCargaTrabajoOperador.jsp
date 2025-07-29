<%-- 
    Document   : cob_generarCargaTrabajoOperador
    Created on : 09/08/2019, 04:51:09 PM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<jsp:useBean id="suministroRechazo"  scope="request" class="pojo.SuministrosCargaTrabajoOperadorRechazo" ></jsp:useBean>
<jsp:useBean id="suministrosAptos"  scope="request" class="pojo.SuministrosAptosCargaTrabajoOperadorArchivo" ></jsp:useBean>
<c:set var="hayConMalFormato" value="${suministroRechazo.parseExcelExceptions.size()>0}"></c:set>
<c:set var="hayConInconsistencias" value="${suministroRechazo.suministros.size()>0}"></c:set>
<c:set var="haySuministrosAptosCargaTrabajo" value="${suministrosAptos.suministrosAptosCargaTrabajoOperador.size()>0}"></c:set>
<div id="div_cob_generarCargaTrabajoOperador">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloPrincipalRS_Cat">GENERAR CARGA DE TRABAJO DE OPERADOR</p>
            <div  id="mensajeGCTOPE_ARCHIVO_Cob" class="mensaje"> 
                <c:if test="${isProcesoExitoso}">
                    <span class="lbinfo">${mensajeGuardado}</span>
                </c:if>
                <c:if test="${!isProcesoExitoso}">
                    <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
                </c:if>
            </div>
            <br/>
            <div class="mensaje" id="mensajeOpGCTOPE_ARCHIVO_Cob">
                <c:if test="${isProcesoExitoso}">
                    <span class="lbinfo2">${mensajeArchivoProcesado}</span>
                </c:if>                            
                <c:if test="${!isProcesoExitoso}">
                    <span class="lbFracaso">${mensajeArchivoProcesado}</span>
                </c:if>     
            </div>
            <br/>
            <div class="tdCent w100">
                <table >
                    <thead>
                        <tr><th class="w40"></th><th class="w60"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdTop">
                                <form:form modelAttribute="subirFicheroSuministroCargaTrabajoOperadorManual" method="post" enctype="multipart/form-data">
                                    <table cellspacing="4" class="tdIzq w95" >
                                        <thead>
                                            <tr>
                                                <th class="w25"></th>
                                                <th class="w25"></th>
                                                <th class="w45"></th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <tr>
                                                <td class="tdIzq">(*)ARCHIVO</td>
                                                <td colspan="2">
                                                    <form:input id="archivoSubirFicheroSuministroCargaTrabajoOperadorManual" path="archivoSubirFicheroSuministroCargaTrabajoOperadorManual" type="file"/>
                                                </td>
                                            </tr>
                                            <tr>
                                                <td class="tdCent" colspan="3">
                                                    <button type="button" id="btnProcesarGCTOPE_ARCHIVO_Cob" name="btnProcesarGCTOPE_ARCHIVO_Cob">SUBIR</button>
                                                </td>
                                            </tr>
                                            <tr>
                                                <td class="tdIzq">(*)MOTIVO</td>
                                                <td>
                                                    <input type="text" id="txtIdTipoMotivoCargaTrabajoGCTOPE_ARCHIVO_Cob" name="txtIdTipoMotivoCargaTrabajoGCTOPE_ARCHIVO_Cob" class="textUpper w100 tdCent" >
                                                </td>
                                                <td>
                                                    <input type="text" id="txtDescTipoMotivoCargaTrabajoGCTOPE_ARCHIVO_Cob" name="txtDescTipoMotivoCargaTrabajoGCTOPE_ARCHIVO_Cob" class="textUpper w100" readonly>
                                                </td>
                                            </tr>
                                            <tr>
                                                <td class="tdIzq">(*)DNI DE TRABAJADOR</td>
                                                <td>
                                                    <input type="text" id="txtNumeroDocumentoTrabajadorGCTOPE_ARCHIVO_Cob" name="txtNumeroDocumentoTrabajadorGCTOPE_ARCHIVO_Cob" class="textUpper w100 tdCent" >                                                    
                                                </td>
                                                <td class="tdCent">
                                                    <button type="button" id="btnBuscarTrabajadorGCTOPE_ARCHIVO_Cob" name="btnBuscarTrabajadorGCTOPE_ARCHIVO_Cob">BUSCAR</button>
                                                </td>
                                            </tr>
                                            <tr>
                                                <td colspan="3">
                                                    <input type="text" id="txtNombreTrabajadorGCTOPE_ARCHIVO_Cob" name="txtNombreTrabajadorGCTOPE_ARCHIVO_Cob" class="textUpper w100" readonly>
                                                </td>
                                            </tr>
                                        </tbody>
                                    </table>
                                </form:form>
                            </td>
                            <td class="tdTop">
                                <c:if test="${haySuministrosAptosCargaTrabajo}">                            
                                    <c:set var="suministrosAptosCargaTrabajo" value="${suministrosAptos.suministrosAptosCargaTrabajoOperador}" ></c:set>
                                    <table id="tablaGCTOPE_ARCHIVO_Cob">
                                        <thead>
                                            <tr>
                                                <th>id</th>
                                                <th>numInscripcion</th>
                                                <th>nombre</th>
                                                <th>btnEliminar</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <c:forEach items="${suministrosAptosCargaTrabajo}" var="suministroApto" >
                                                <tr>
                                                    <td>${suministroApto.numInscripcion}</td>
                                                    <td>${suministroApto.numInscripcion}</td>
                                                    <td>${suministroApto.nombre}</td>
                                                    <td><button class='btnatend' type='button' id='btnDelGCTOPE_ARCHIVO_Cob_${suministroApto.numInscripcion}' onclick='delSuministroGCTOPE_ARCHIVO_Cob(${suministroApto.numInscripcion});'><img src='resources/imagenes/delete_icon.png' width='16px' height='16px' /></button></td>
                                                </tr>
                                            </c:forEach>
                                        </tbody>
                                    </table>
                                    <div id="ptablaGCTOPE_ARCHIVO_Cob"></div>
                                </c:if>
                                <!-- <div id="tablaGCTOPE_ARCHIVO_Cob" class="w95"></div> -->
                                <br/>
                                <button type="button" id="btnGenerarGCTOPE_ARCHIVO_Cob" name="btnGenerarGCTOPE_ARCHIVO_Cob">GENERAR CARGA</button>
                                <button type="button" id="btnImprimirGCTOPE_ARCHIVO_Cob" name="btnImprimirGCTOPE_ARCHIVO_Cob"  tabindex="7">IMPRIMIR CARGA</button>
                            </td>
                        </tr>
                    </tbody>
                </table>                               
            </div>
            <br/>
            <c:if test="${hayConMalFormato or hayConInconsistencias}">
                <div class="mensaje">
                    <span class="lbFracaso">VERIFICAR LOS SIGUIENTES SUMINISTROS</span>                    
                </div>           
            </c:if>
            <c:if test="${hayConMalFormato}">                    
                <c:set var="suministroMalFormato" value="${suministroRechazo.parseExcelExceptions}" ></c:set>                                
                <c:set var="mensajeNombreColumnas" value="${suministroRechazo.mapNombreColumnas}" ></c:set>                
                <table id="tablaFormatoGCTOPE_ARCHIVO_Cob">
                    <thead>
                        <tr>
                            <th>fila</th>
                            <th>columna</th>
                            <th>contenido</th>
                            <th>debeser</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${suministroMalFormato}" var="miSuministroMF" >
                            <tr>
                                <td>${miSuministroMF.fila}</td>
                                <td>${mensajeNombreColumnas.get(miSuministroMF.columna)}</td>
                                <td>${miSuministroMF.contenido}</td>
                                <td>${miSuministroMF.tipo}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                <div id="ptablaFormatoGCTOPE_ARCHIVO_Cob"></div>
                <br/>                
            </c:if>
                
            <c:if test="${hayConInconsistencias}">                            
                <c:set var="suministrosRechazados" value="${suministroRechazo.suministros}" ></c:set>
                <c:set var="mensajes" value="${suministroRechazo.mapaMensajes}" ></c:set> 
                <table id="tablaInconsistenciasGCTOPE_ARCHIVO_Cob">
                    <thead>
                        <tr>
                            <th>numInscripcion</th>
                            <th>inconsistencia</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${suministrosRechazados}" var="suministro" >
                            <tr>
                                <td>${suministro.numInscripcion}</td>
                                <td>${mensajes.get(suministro.error)}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                <div id="ptablaInconsistenciasGCTOPE_ARCHIVO_Cob"></div>
                <br/>                
            </c:if>
            <div  id="mensaje2GCTOPE_ARCHIVO_Cob" class="lbFracaso mensaje"></div>
            <input type="hidden" id="txtNumCargaTrabajoOperadorGCTOPE_ARCHIVO_Cob" name="txtNumCargaTrabajoOperadorGCTOPE_ARCHIVO_Cob"/>
            <div><input type="hidden" id="flujoGCTOPE_ARCHIVO_Cob" value="${flowExecutionUrl}" /></div>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaGenerarCargaTrabajoManualGCTOPE_ARCHIVO_Cob"></div>
<script type="text/javascript">
    inicializar_cob_generarCargaTrabajoOperador(${listaTipoMotivoCargaTrabajo});
    $(document).ready(function(){
        var haySuministrosAptosCargaTrabajo= ${haySuministrosAptosCargaTrabajo};
        after_ready_cob_generarCargaTrabajoOperador(haySuministrosAptosCargaTrabajo);
        <c:if test="${hayConMalFormato}">
                crearTablaFormatoGCTOPE_ARCHIVO_Cob();
        </c:if>
        <c:if test="${hayConInconsistencias}">
                crearTablaInconsistenciaGCTOPE_ARCHIVO_Cob();
        </c:if>
    }); 
</script>