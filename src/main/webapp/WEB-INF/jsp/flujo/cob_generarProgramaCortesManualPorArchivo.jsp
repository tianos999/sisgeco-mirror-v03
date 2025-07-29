<%-- 
    Document   : cob_generarProgramaCortesManualPorArchivo
    Created on : 23/08/2017, 04:33:30 PM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<jsp:useBean id="suministroRechazo"  scope="request" class="pojo.SuministrosProgramaCortesRechazo" ></jsp:useBean>
<jsp:useBean id="suministrosAptosCorte"  scope="request" class="pojo.SuministrosAptosProgramaCortesArchivo" ></jsp:useBean>
<c:set var="hayConMalFormato" value="${suministroRechazo.parseExcelExceptions.size()>0}"></c:set>
<c:set var="hayConInconsistencias" value="${suministroRechazo.suministros.size()>0}"></c:set>
<c:set var="haySuministrosAptosCorte" value="${suministrosAptosCorte.suministrosAptosCorte.size()>0}"></c:set>
<div id="cob_generarProgramaCortesManualPorArchivo">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloPrincipalRS_Cat">GENERAR PROGRAMA DE CORTES MANUAL ARCHIVO EXCEL</p>
            <div  id="mensajeGPCMARCHIVO_Cob" class="mensaje"> 
                <c:if test="${isProcesoExitoso}">
                    <span class="lbinfo">${mensajeGuardado}</span>
                </c:if>
                <c:if test="${!isProcesoExitoso}">
                    <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
                </c:if>
            </div>
            <br/>
            <div class="mensaje" id="mensajeOpGPCMARCHIVO_Cob">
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
                                <form:form modelAttribute="subirFicheroSuministroProgramaCortesManual" method="post" enctype="multipart/form-data">
                                    <table cellspacing="4" class="tdIzq w95" >
                                        <thead>
                                            <tr>
                                                <th class="w25"></th>
                                                <th class="w15"></th>
                                                <th class="w45"></th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <tr>
                                                <td class="tdIzq">(*)ARCHIVO</td>
                                                <td colspan="2">
                                                    <form:input id="archivoSubirFicheroProgramaCortesManual" path="archivoSubirFicheroProgramaCortesManual" type="file"/>
                                                </td>
                                            </tr>
                                            <tr>
                                                <td class="tdCent" colspan="3">
                                                    <button type="button" id="btnProcesarGPCMARCHIVO_Cob" name="btnProcesarGPCMARCHIVO_Cob">SUBIR</button>
                                                </td>
                                            </tr>
                                            <tr>
                                                <td class="tdIzq">(*)SERVICE</td>
                                                <td>
                                                    <input type="text" id="txtIdTipoServiceGPCMARCHIVO_Cob" name="txtIdTipoServiceGPCMARCHIVO_Cob" class="textUpper w100 tdCent" >
                                                </td>
                                                <td>
                                                    <input type="text" id="txtDescTipoServiceGPCMARCHIVO_Cob" name="txtDescTipoServiceGPCMARCHIVO_Cob" class="textUpper w100" readonly>
                                                </td>
                                            </tr>
                                            <tr>
                                                <td class="tdIzq">(*)CORTE</td>
                                                <td>
                                                    <input type="text" id="txtIdTipoCorteGPCMARCHIVO_Cob" name="txtIdTipoCorteGPCMARCHIVO_Cob" class="textUpper w100 tdCent" >
                                                </td>
                                                <td>
                                                    <input type="text" id="txtDescTipoCorteGPCMARCHIVO_Cob" name="txtDescTipoCorteGPCMARCHIVO_Cob" class="textUpper w100" readonly>
                                                </td>
                                            </tr>
                                            <tr id="trCasoAplicacionCierreGPCMARCHIVO_Cob">
                                                <td class="tdIzq">CASO DE APLICACI&Oacute;N DE CIERRE SIMPLE</td>
                                                <td>
                                                    <input type="text" id="txtIdCasoCorteGPCMARCHIVO_Cob" name="txtIdCasoCorteGPCMARCHIVO_Cob" class="textUpper w100 tdCent" >
                                                </td>
                                                <td>
                                                    <input type="text" id="txtDescCasoCorteGPCMARCHIVO_Cob" name="txtDescCasoCorteGPCMARCHIVO_Cob" class="textUpper w100" readonly>
                                                    <input type="text" id="txtOtroCasoCierreSimpleGPCMARCHIVO_Cob" name="txtOtroCasoCierreSimpleGPCMARCHIVO_Cob" placeholder="Especifique otro caso..." class="textUpper w65 tdCent" >
                                                </td>
                                            </tr>
                                        </tbody>
                                    </table>
                                </form:form>
                            </td>
                            <td class="tdTop">
                                <c:if test="${haySuministrosAptosCorte}">                            
                                    <c:set var="suministrosAptosParaCorte" value="${suministrosAptosCorte.suministrosAptosCorte}" ></c:set>
                                    <table id="tablaGPCMARCHIVO_Cob">
                                        <thead>
                                            <tr>
                                                <th>id</th>
                                                <th>numInscripcion</th>
                                                <th>nombre</th>
                                                <th>btnEliminar</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <c:forEach items="${suministrosAptosParaCorte}" var="suministroApto" >
                                                <tr>
                                                    <td>${suministroApto.numInscripcion}</td>
                                                    <td>${suministroApto.numInscripcion}</td>
                                                    <td>${suministroApto.nombre}</td>
                                                    <td><button class='btnatend' type='button' id='btnDelGPCMARCHIVO_Cob_${suministroApto.numInscripcion}' onclick='delSuministroGPCMARCHIVO_Cob(${suministroApto.numInscripcion});'><img src='resources/imagenes/delete_icon.png' width='16px' height='16px' /></button></td>
                                                </tr>
                                            </c:forEach>
                                        </tbody>
                                    </table>
                                    <div id="ptablaGPCMARCHIVO_Cob"></div>
                                </c:if>
                                <!-- <div id="tablaGPCMARCHIVO_Cob" class="w95"></div> -->
                                <br/>
                                <button type="button" id="btnGenerarGPCMARCHIVO_Cob" name="btnGenerarGPCMARCHIVO_Cob">GENERAR PROGRAMA</button>
                                <button type="button" id="btnImprimirGPCMARCHIVO_Cob" name="btnImprimirGPCMARCHIVO_Cob"  tabindex="7">IMPRIMIR PROGRAMA</button>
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
                <table id="tablaFormatoGPCMARCHIVO_Cob">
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
                <div id="ptablaFormatoGPCMARCHIVO_Cob"></div>
                <br/>                
            </c:if>
                
            <c:if test="${hayConInconsistencias}">                            
                <c:set var="suministrosRechazados" value="${suministroRechazo.suministros}" ></c:set>
                <c:set var="mensajes" value="${suministroRechazo.mapaMensajes}" ></c:set> 
                <table id="tablaInconsistenciasGPCMARCHIVO_Cob">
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
                <div id="ptablaInconsistenciasGPCMARCHIVO_Cob"></div>
                <br/>                
            </c:if>
            <div  id="mensaje2GPCMARCHIVO_Cob" class="lbFracaso mensaje"></div>
            <input type="hidden" id="txtNumProgramaCortesGPCMARCHIVO_Cob" name="txtNumProgramaCortesGPCMARCHIVO_Cob"/>
            <div><input type="hidden" id="flujoGPCMARCHIVO_Cob" value="${flowExecutionUrl}" /></div>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaGenerarProgramaCortesAguaManualGPCMARCHIVO_Cob"></div>
<script type="text/javascript">
    inicializar_cob_generarProgramaCortesManualPorArchivo(${listaTipoServiceCAS},${listaTipoAccionCorte},${listaCasoAplicacionCorte});
    $(document).ready(function(){
        var haySuministrosAptosCorte= ${haySuministrosAptosCorte};
        after_ready_cob_generarProgramaCortesManualPorArchivo(haySuministrosAptosCorte);
        <c:if test="${hayConMalFormato}">
                crearTablaFormatoGPCMARCHIVO_Cob();
        </c:if>
        <c:if test="${hayConInconsistencias}">
                crearTablaInconsistenciaGPCMARCHIVO_Cob();
        </c:if>
    }); 
</script>