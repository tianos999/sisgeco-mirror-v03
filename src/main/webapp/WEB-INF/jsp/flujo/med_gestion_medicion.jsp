<%-- 
    Document   : med_gestion_medicion
    Created on : 14/02/2017, 09:02:06 AM
    Author     : Roberto Carlos
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:useBean id="suministrosAceptados"  scope="request" class="pojo.SuministrosAceptados" ></jsp:useBean>
<jsp:useBean id="suministrosRechazados"  scope="request" class="pojo.SuministrosRechazados" ></jsp:useBean>
<c:set var="haySuministrosConMalFormato" value="${suministrosRechazados.listaSuministroRechazadoConMalFormato.size()>0}"></c:set>
<c:set var="haySuministrosConInconsistencias" value="${suministrosRechazados.listaSuministroRechazadoInconsistencia.size()>0}"></c:set>
<c:set var="haySuministrosAceptados" value="${suministrosAceptados.listaTOSuministroDatos.size()>0}"></c:set>

    <div id="divGM_Med">
        <div class="toggler">
            <div id="effect" class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">GESTION DE MEDICI&Oacute;N</p>
                <div>
                    <input type="radio" id="rdoFiltrosGM_Med" name="rdoGM_Med" <c:if test="${flagArchivoProcesado eq null}"> checked = "true"</c:if>/><label for="rdoFiltrosGM_Med" >POR FILTROS</label>
                    <!--<input type="radio" id="rdoArchivoGM_Med" name="rdoGM_Med" <c:if test="${flagArchivoProcesado ne null}"> checked = "true"</c:if>/><label for="rdoArchivoGM_Med" >POR ARCHIVO</label>-->                
                </div>
                <br/>
                <hr/>                
                
                <div  id="mensajeGM_Med" class="mensaje">                 
                <c:if test="${flagArchivoProcesado eq null}">                    
                    <span class="lbinfo">SELECCIONE FILTROS</span>
                </c:if>
                <c:if test="${flagArchivoProcesado ne null}">                    
                    <c:if test="${flagArchivoProcesado}">                        
                        <span class="lbinfo">${mensajeArchivoProcesado}</span>
                    </c:if>
                    <c:if test="${!flagArchivoProcesado}">                        
                        <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
                    </c:if>
                </c:if>                
                </div>

            <hr/>
            <br/>            
                <div id="div_filtrosGM_Med">
                    <div>
                        <table class="w100">
                            <thead>
                                <tr>
                                    <th class="w20"></th>
                                    <th class="w20"></th>
                                    <th class="w20"></th>
                                    <th class="w20"></th>
                                    <th class="w20"></th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdProvinciaGM_Med">(*) Provincia</label></td>
                                    <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdDistritoGM_Med">(*) Distrito</label></td>
                                    <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdSectorGM_Med">(*) Sector</label></td>
                                    <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdCicloGM_Med">(*) Ciclo</label></td>                            
                                    <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdFaseFacturacionTGM_Med">(*) Fase Facturacion</label></td>                                                                
                                </tr>
                                <tr>
                                    <td class="tdCent">
                                        <input type="text"  id="txtIdProvinciaGM_Med" name="txtIdProvinciaGM_Med" size="1" class="tdCent clTxtGM"/>                                    
                                        <input type="text"  id="txtDescProvinciaGM_Med" name="txtDescProvinciaGM_Med" size="12" readonly class="clTxtGM"/>
                                    </td>
                                    <td class="tdCent">
                                        <input type="text"  id="txtIdDistritoGM_Med" name="txtIdDistritoGM_Med" size="1" class="tdCent clTxtGM"/>                                
                                        <input type="text"  id="txtDescDistritoGM_Med" name="txtDescDistritoGM_Med" size="12"  readonly class="clTxtGM"/>
                                    </td>
                                    <td class="tdCent">
                                        <input type="text"  id="txtIdSectorGM_Med" name="txtIdSectorGM_Med" size="1" class="tdCent clTxtGM"/>
                                        <input type="text"  id="txtDescSectorGM_Med" name="txtDescSectorGM_Med" size="12"  readonly class="clTxtGM"/>
                                    </td>
                                    <td class="tdCent">
                                        <input type="text"  id="txtIdCicloGM_Med" name="txtIdCicloGM_Med" size="1" class="tdCent clTxtGM"/>
                                        <input type="text"  id="txtDescCicloGM_Med" name="txtDescCicloGM_Med" size="12"  readonly class="clTxtGM"/>
                                    </td>                                                        
                                    <td class="tdCent">
                                        <input type="text" id="txtIdFaseFacturacionTGM_Med" name="txtIdFaseFacturacionTGM_Med" size="1" class="tdCent clTxtGM"/>
                                        <input type="text" id="txtDescFaseFacturacionTGM_Med" name="txtDescFaseFacturacionTGM_Med" size="12" readonly class="clTxtGM"/>
                                    </td>
                                </tr>
                        </table>
                    </div>                                                            
                    
                    <br/>
                    <div>
                        <table class="w100">
                            <thead>
                                <tr>
                                    <th class="w17"></th>
                                    <th class="w16"></th>
                                    <th class="w16"></th>
                                    <th class="w16"></th>
                                    <th class="w16"></th>
                                    <th class="w16"></th>                                    
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <!--<td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdEstadoPredioGM_Med">(*) Estado Predio</label></td>-->
                                    <td>&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;<label for="txtNumZonaGM_Med">(*) Periodo</label></td>
                                    <td>&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;<label for="txtNumZonaGM_Med">(*) Periodo 1</label></td>
                                    <td>&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;<label for="txtIdSituacionConexionAguaGM_Med">(*) Periodo 2</label></td>
                                    <td>&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;<label for="txtIdClaseCategoriaGM_Med">(*) Periodo 3</label></td>
                                    <td>&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;<label for="txtIdModoConvenioGM_Med">(*) Periodo 4</label></td>                            
                                    <td>&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;<label for="txtIdModoConvenioGM_Med">(*) Periodo 5</label></td>
                                </tr>
                                <tr>
                                    <td class="tdCent">
                                        <!--MES--> <input type="text" id="txtMesGM_Med" name="txtMesGM_Med" maxlength="3" size="2" class="tdCent clTxtGM clPeriodosGM_Med"/>
                                        <!--A&Ntilde;O--> <input type="text" id="txtAnioGM_Med" name="txtAnioGM_Med" maxlength="4" size="4" class="tdCent clTxtGM clPeriodosGM_Med"/>
                                    </td>
                                    <td class="tdCent">                                        
                                        <input type="text" id="txtMes1GM_Med" name="txtMes1GM_Med" maxlength="3" size="2" class="clPeriodoGM_Med tdCent clPeriodosGM_Med" value="1"/>
                                        <input type="text" id="txtAnio1GM_Med" name="txtAnio1GM_Med" maxlength="4" size="4" class="clPeriodoGM_Med tdCent clPeriodosGM_Med" value="1"/>
                                    </td>
                                    <td class="tdCent">
                                        <input type="text" id="txtMes2GM_Med" name="txtMes2GM_Med" maxlength="3" size="2" class="clPeriodoGM_Med tdCent clPeriodosGM_Med" value="2"/>
                                        <input type="text" id="txtAnio2GM_Med" name="txtAnio2GM_Med" maxlength="4" size="4" class="clPeriodoGM_Med tdCent clPeriodosGM_Med" value="2"/>
                                    </td>
                                    <td class="tdCent">
                                        <input type="text" id="txtMes3GM_Med" name="txtMes3GM_Med" maxlength="3" size="2" class="clPeriodoGM_Med tdCent clPeriodosGM_Med" value="3"/>
                                        <input type="text" id="txtAnio3GM_Med" name="txtAnio3GM_Med" maxlength="4" size="4" class="clPeriodoGM_Med tdCent clPeriodosGM_Med" value="3"/>
                                    </td>
                                    <td class="tdCent">
                                        <input type="text" id="txtMes4GM_Med" name="txtMes4GM_Med" maxlength="3" size="2" class="clPeriodoGM_Med tdCent clPeriodosGM_Med" value="4"/>
                                        <input type="text" id="txtAnio4GM_Med" name="txtAnio4GM_Med" maxlength="4" size="4" class="clPeriodoGM_Med tdCent clPeriodosGM_Med" value="4"/>
                                    </td>                            
                                    <td class="tdCent">
                                        <input type="text" id="txtMes5GM_Med" name="txtMes5GM_Med" maxlength="3" size="2" class="clPeriodoGM_Med tdCent clPeriodosGM_Med" value="5"/>
                                        <input type="text" id="txtAnio5GM_Med" name="txtAnio5GM_Med" maxlength="4" size="4" class="clPeriodoGM_Med tdCent clPeriodosGM_Med" value="5"/>
                                    </td>                            
                                </tr>
                        </table>
                    </div>
                    <br/>
                    
                    <div>
                        <table class="w100">
                            <thead>
                                <tr>
                                    <th class="w20"></th>
                                    <th class="w20"></th>
                                    <!--<th class="w20"></th>-->
                                    <!--<th class="w20"></th>
                                    <th class="w20"></th>-->
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <!--<td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdEstadoPredioGM_Med">(*) Estado Predio</label></td>-->
                                    <!--<td>&ensp;&ensp;&ensp;&ensp;<label for="txtNumZonaGM_Med">(*) Zona</label></td>-->
                                    <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdSituacionConexionAguaGM_Med">(*) Situacion Conexión</label></td>
                                    <!--<td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdClaseCategoriaGM_Med">(*) Categoria</label></td>-->
                                    <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdCategoriaGM_Med">(*) Categoria</label></td>
                                    <!--<td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdModoConvenioGM_Med">(*) Modo convenio</label></td>-->
                                    <td></td>
                                </tr>
                                <tr><%--
                                    <td class="tdCent">
                                        <!--Sea agregaré campo zona.
                                        <input type="text" id="txtIdEstadoPredioGM_Med" name="txtIdEstadoPredioGM_Med" size="5" class="tdCent clTxtGM"/>
                                        <input type="text" id="txtDescEstadoPredioGM_Med" name="txtDescEstadoPredioGM_Med" size="15" readonly class="clTxtGM"/>-->
                                        <input type="text" id="txtNumZonaGM_Med" name="txtNumZonaGM_Med" size="5" class="tdCent clTxtGM"/>
                                        <input type="text" id="txtDesTipoZonaGM_Med" name="txtDesTipoZonaGM_Med" size="1" class="textUpper" readonly >
                                        <input type="text" id="txtDescZonaGM_Med" name="txtDescZonaGM_Med" size="10" readonly class="clTxtGM"/>
                                        <!--<input type="text" id="txtIdTipoZonaGM_Med" name="txtIdTipoZonaGM_Med" size="5" class="tdCent clTxtGM" hidden="true"/>-->

                                    </td>
                                    --%>
                                    <td class="tdCent">
                                        <input type="text" id="txtIdSituacionConexionAguaGM_Med" name="txtIdSituacionConexionAguaGM_Med" size="5" class="tdCent clTxtGM"/>
                                        <input type="text" id="txtDescSituacionConexionAguaGM_Med" name="txtDescSituacionConexionAguaGM_Med" size="15" readonly class="clTxtGM"/>
                                    </td>
                                    <td class="tdCent">
                                        <input type="text" id="txtIdCategoriaGM_Med" name="txtIdCategoriaGM_Med" size="5" class="tdCent clTxtGM"/>
                                        <input type="text" id="txtDesCategoriaGM_Med" name="txtDesCategoriaGM_Med" size="15" readonly class="clTxtGM"/>
                                    </td>
                                    <!--
                                    <td class="tdCent">
                                        <input type="text" id="txtIdClaseCategoriaGM_Med" name="txtIdClaseCategoriaGM_Med" size="5" class="tdCent clTxtGM"/>
                                        <input type="text" id="txtDesClaseCategoriaGM_Med" name="txtDesClaseCategoriaGM_Med" size="15" readonly class="clTxtGM"/>
                                    </td>-->
                                    <!--
                                    <td class="tdCent">
                                        <input type="text" id="txtIdModoConvenioGM_Med" name="txtIdModoConvenioGM_Med" size="5" class="tdCent clTxtGM"/>
                                        <input type="text" id="txtDesModoConvenioGM_Med" name="txtDesModoConvenioGM_Med" size="15" readonly class="clTxtGM"/> 
                                    </td>
                                    -->
                                </tr>
                        </table>
                    </div>
                    <br/>
                    <div>
                        Variación(%) <input type="text" id="txtVariacionGM_Med" name="txtVariacionGM_Med" size="10" class="tdCent clTxtGM" onkeydown="return permiteOnkeyDown(event, 'num')" value=""/>
                    </div>
                                    
                    <br/>
                    <button id="btnBuscarGM_Med" name="btnBuscarGM_Med">BUSCAR</button>
                </div>            
            
                <div id="div_archivoGM_Med">
                    
                    <form:form modelAttribute="subirFicheroSuministroGestionCobranza" method="post" enctype="multipart/form-data">
                        <table cellspacing="4" class="tdIzq">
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
                                        <%--<form:input id="ficheroSuministroGestionMedicion" path="ficheroSuministroGestionMedicion" type="file"/>--%>
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdCent" colspan="3">
                                        <button type="button" id="btnProcesarGM_Med" name="btnProcesarGM_Med">SUBIR</button>
                                    </td>
                                </tr>
                            <tbody>
                        </table>    
                    </form:form>
                    
                    <c:if test="${haySuministrosAceptados}">                            
                        <c:set var="listaTOSuministroDatos" value="${suministrosAceptados.listaTOSuministroDatos}" ></c:set>
                        <table id="tablaSuministrosAceptadosGM_Med">
                            <thead>
                                <tr>
                                    <th>id</th>
                                    <th>numInscripcion</th> 
                                    <th>codigoCatastral</th> 
                                    <th>nombreCliente</th> 
                                    <th>direccionPredio</th> 
                                    <th>btnEliminar</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${listaTOSuministroDatos}" var="suministroAceptado" >
                                    <tr>
                                        <td>${suministroAceptado.numInscripcion}</td>
                                        <td>${suministroAceptado.numInscripcion}</td>
                                        <td>${suministroAceptado.codigoCatastral}</td>
                                        <td>${suministroAceptado.nombreCliente}</td>
                                        <td>${suministroAceptado.direccionPredio}</td>                                        
                                        <td><button class='btnatend' type='button' id='btnDelGM_Med_${suministroAceptado.numInscripcion}' onclick='delSuministroGM_Med(${suministroAceptado.numInscripcion});'><img src='resources/imagenes/delete_icon.png' width='16px' height='16px' /></button></td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                        <div id="pTablaSuministrosAceptadosGM_Med"></div>
                        <br/>
                        <button type="button" id="btnAgregarSuministrosGM_Med" name="btnAgregarSuministrosGM_Med">AGREGAR</button>
                    </c:if>

                    <c:if test="${haySuministrosConMalFormato}">                    
                        <c:set var="suministrosMalFormato" value="${suministrosRechazados.listaSuministroRechazadoConMalFormato}" ></c:set>                                
                        <c:set var="mapaColumnaNombre" value="${suministrosRechazados.mapaColumnaNombre}" ></c:set>
                            <table id="tablaSuministrosMalFormatoGM_Med">
                                <thead>
                                    <tr>
                                        <th>fila</th>
                                        <th>columna</0th>
                                        <th>contenido</th>
                                        <th>debeser</th>
                                    </tr>
                                </thead>
                                <tbody>
                                <c:forEach items="${suministrosMalFormato}" var="miSuministroMalFormato" >
                                    <tr>
                                        <td>${miSuministroMalFormato.fila}</td>
                                        <td>${mapaColumnaNombre.get(miSuministroMalFormato.columna)}</td>
                                        <%--<td>${miSuministroMalFormato.columna}</td>--%>
                                        <td>${miSuministroMalFormato.contenido}</td>
                                        <td>${miSuministroMalFormato.tipo}</td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                        <div id="pTablaSuministrosMalFormatoGM_Med"></div>
                        <br/>                
                    </c:if>

                    <c:if test="${haySuministrosConInconsistencias}">                            
                        <c:set var="suministrosInconsistencia" value="${suministrosRechazados.listaSuministroRechazadoInconsistencia}" ></c:set>
                        <c:set var="listaMensajesErrorSuministroRechazado" value="${suministrosRechazados.listaMensajesErrorSuministroRechazado}" ></c:set> 
                            <table id="tablaSuministosInconsistentesGM_Med">
                                <thead>
                                    <tr>
                                        <th>numInscripcion</th>
                                        <th>inconsistencia</th>
                                    </tr>
                                </thead>
                                <tbody>
                                <c:forEach items="${suministrosInconsistencia}" var="miSuministrosInconsistencia" >
                                    <tr>
                                        <td>${miSuministrosInconsistencia.numInscripcion}</td>                                        
                                        <td>${listaMensajesErrorSuministroRechazado.get(miSuministrosInconsistencia.inconsistencia)}</td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                        <div id="pTablaSuministosInconsistentesGM_Med"></div>
                        <br/>                
                    </c:if>
                </div>                  
            <br/>
            <div id="tabsGM_Med" class="h380px">
                <ul>
                    <li><a id="tTotalGM_Med" href="#tabTotalGM_Med">TOTAL</a></li>
                    <li><a id="tDetalleGM_Med" href="#tabDetalleGM_Med">DETALLE</a></li>
                    <li><a id="tSeguimientoGM_Med" href="#tabSeguimientoGM_Med">SEGUIMIENTO</a></li>
                </ul>
                <div id="tabTotalGM_Med">
                    <br/>
                    <div>
                        <table id="tablaTotalesGM_Med">
                        </table>
                        <div id="pTablaTotalGM_Med"></div>
                    </div>
                    <br>
                    <button type="button" id="btnImprimirTotalGM_Med" name="btnImprimirTotalGM_Med">IMPRIMIR</button>            
                    <input type="checkbox" id="chkExcelTotalGM_Med" name="chkExcelTotalGM_Med" /><label for="chkExcelTotalGM_Med">Exportar en Excel</label>            
                    <br/><br/>
                </div>
                <!--<div id="dialog-detalleGM_Med" class="ui-corner-all" align="center">-->
                <div id="tabDetalleGM_Med">
                    <hr>
                    <div id="mensajeDetalleGM_Med" class="mensaje"></div>
                    <hr>
                    <table class='centro' style="width: 645px">
                        <thead>
                            <tr hidden="true">
                                <th class="w25"></th>
                                <th class="w25"></th>
                                <th class="w25"></th>
                                <th class="w25"></th>                                
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>
                                    <span class="lbinfo">Provincia: </span>
                                    <label class="lblBold clLblDetalle" id="lblProvinciaGM_Med"></label>
                                </td>
                                <td>
                                    <span class="lbinfo">Distrito: </span>
                                    <label class="lblBold clLblDetalle" id="lblDistritoGM_Med"></label>
                                </td>
                                <td>
                                    <span class="lbinfo">Sector: </span>
                                    <label class="lblBold clLblDetalle" id="lblSectorGM_Med"></label>
                                </td>
                                <td>
                                    <span class="lbinfo">Ciclo: </span>
                                    <label class="lblBold clLblDetalle" id="lblCicloGM_Med"></label>
                                </td>                                                            
                            </tr>
                            <tr>
                                <td colspan="4">

                                </td>
                            </tr>
                            <tr>
                                <td>
                                    <span class="lbinfo">Zona: </span>
                                    <label class="lblBold clLblDetalle" id="lblZonaGM_Med"></label>                                   
                                </td>
                                <td>
                                    <span class="lbinfo">Situacion Conexión: </span>
                                    <label class="lblBold clLblDetalle" id="lblSituacionConexionAguaGM_Med"></label>
                                </td>
                                <td>
                                    <span class="lbinfo">Clase Categoria: </span>
                                    <label class="lblBold clLblDetalle" id="lblClaseCategoriaGM_Med"></label>
                                </td>
                                <td>
                                    <span class="lbinfo">Modo convenio: </span>
                                    <label class="lblBold clLblDetalle" id="lblModoConvenioGM_Med"></label>
                                </td>                            
                                <td>                                    
                                </td>                            
                            </tr>
                            <tr>
                                <td colspan="4">

                                </td>
                            </tr>
                            <tr>
                                <td colspan="4" class="tdCent">
                                    <span class="lbinfo">Deuda mínima: </span>
                                    <label class="lblBold clLblDetalle" id="lblVariacionGM_Med"></label>
                                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                    <span class="lbinfo">Número de caso: </span>
                                    <label class="lblBold clLblDetalle" id="lblNumCasoGM_Med"></label>
                                </td>
                            </tr>
                            <tr>
                                <td colspan="4">

                                </td>
                            </tr>
                            <tr>
                                <td colspan="4">
                                    <div align="center">
                                        <table id="tablaDetalleGM_Med" align="left"></table>
                                        <div id="pTablaDetalleGM_Med" align="left"></div>
                                    </div>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                    <br/>                    
                    <div class="tdCent">
                        <button type="button" id="btnGuardarDetalleGM_Med" name="btnGuardarDetalleGM_Med">GUARDAR DETALLE</button>
                        <button type="button" id="btnImprimirDetalleGM_Med" name="btnImprimirDetalleGM_Med" disabled="true">IMPRIMIR</button>
                        <input type="checkbox" id="chkExcelDetalleGM_Med" name="chkExcelDetalleGM_Med"/><label for="chkExcelDetalleGM_Med">Exportar en Excel</label>
                    </div>
                </div>
                <div id="tabSeguimientoGM_Med">
                    <div>
                        ID GESTIÓN&nbsp;&nbsp;<input type="text" id="txtIdGestionGM_Med" name="txtIdGestionGM_Med" size="20" class="tdCent clTxtGM" onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ. AVANZ. F3"/>
                        &nbsp;
                        <button id="btnBuscarSeguimientoGM_Med" name="btnBuscarSeguimientoGM_Med">BUSCAR</button>
                    </div>
                    <br/>
                    <hr>
                    <div id="mensajeSeguimientoGM_Med" class="mensaje"></div>
                    <hr>
                    <table class='centro' style="width: 645px">
                        <thead>
                            <tr hidden="true">
                                <th class="w25"></th>
                                <th class="w25"></th>
                                <th class="w25"></th>
                                <th class="w25"></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>
                                    <span class="lbinfo">Provincia: </span>
                                    <label class="lblBold clLblSeguimiento" id="lblProvinciaDetalleSegGM_Med"></label>
                                </td>
                                <td>
                                    <span class="lbinfo">Distrito: </span>
                                    <label class="lblBold clLblSeguimiento" id="lblDistritoDetalleSegGM_Med"></label>
                                </td>                                
                                <td>
                                    <span class="lbinfo">Sector: </span>
                                    <label class="lblBold clLblSeguimiento" id="lblSectorDetalleSegGM_Med"></label>
                                </td>
                                <td>                                    
                                    <span class="lbinfo">Zona: </span>
                                    <label class="lblBold clLblSeguimiento" id="lblZonaSegGM_Med"></label>
                                </td>
                            </tr>
                            <tr>
                                <td colspan="4">

                                </td>
                            </tr>
                            <tr>
                                <td>
                                    <span class="lbinfo">Categoria: </span>
                                    <label class="lblBold clLblSeguimiento" id="lblCategoriaDetalleSegGM_Med"></label>
                                </td>

                                <td>                                    
                                    <span class="lbinfo">Variación: </span>
                                    <label class="lblBold clLblSeguimiento" id="lblVariacionDetalleSegGM_Med"></label>
                                </td>
                                <td>
                                    <span class="lbinfo">Caso: </span>
                                    <label class="lblBold clLblSeguimiento" id="lblDesCasoDetalleSegGM_Med"></label>
                                </td>
                                <td>
                                    <span class="lbinfo">Fecha registro: </span>
                                    <label class="lblBold clLblSeguimiento" id="lblFechaRegistroDetalleSegGM_Med"></label>
                                </td>                            
                            </tr>
                            <tr>
                                <td colspan="4" align="center">
                                    <span class="lbinfo">Archivo: </span>
                                    <label class="lblBold clLblSeguimiento" id="lblNombreArchivoSegGM_Med"></label>
                                </td>
                            </tr>
                            <!--                            <tr>
                                                            <td colspan="4" class="tdCent">
                                                                <span class="lbinfo">Deuda mínima: </span>
                                                                <label class="lblBold clLblDetalle" id="lblDeudaMinimaSegGM_Med"></label>
                                                                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                                                <span class="lbinfo">Número de caso: </span>
                                                                <label class="lblBold clLblDetalle" id="lblNumCasoSegGM_Med"></label>
                                                            </td>
                                                        </tr>-->
                            <tr>
                                <td colspan="4">

                                </td>
                            </tr>
                            <tr>
                                <td colspan="4">
                                    <div>
                                        <table id="tablaSeguimientoGM_Med"></table>
                                        <div id="pTablaSegumientoGM_Med"></div>
                                    </div>
                                </td>
                            </tr>
                            <tr>
                                <td colspan="4">

                                </td>
                            </tr>
                            <tr>
                                <td colspan="4" class="tdCent">
                                    <span class="lbinfo">Eficiencia Total ((saldo_inicial - saldo_actual) / saldo_inicial) : </span>
                                    <label class="lblBold clLblSeguimiento" id="lblEficienciaTotalSegGM_Med"></label>
                                </td>
                            </tr>
                        </tbody>
                    </table>                    
                    <br>                    
                    <button type="button" id="btnImprimirSeguimientoGM_Med" name="btnImprimirSeguimientoGM_Med">IMPRIMIR SEGUIMIENTO</button>            
                    <input type="checkbox" id="chkExcelSeguimientoGM_Med" name="chkExcelSeguimientoGM_Med" /><label for="chkExcelSeguimientoGM_Med">Exportar en Excel</label>            
                    <br/><br/>
                </div>
            </div>                        
        </div>
    </div>    
</div>

<div id="dialog_guardarDetalleGM_Med"></div>

<!--PARAMETROS PARA REPORTE TOTALES-->
<input type="hidden" id="hddIdProvinciaTotGM_Med" name="hddIdProvinciaTotGM_Med"> 
<input type="hidden" id="hddIdDistritoTotGM_Med" name="hddIdDistritoTotGM_Med"> 
<input type="hidden" id="hddIdSectorTotGM_Med" name="hddIdSectorTotGM_Med"> 
<input type="hidden" id="hddIdCicloTotGM_Med" name="hddIdCicloTotGM_Med"> 
<!--<input type="hidden" id="hddIdEstadoPredioTotGM_Med" name="hddIdEstadoPredioTotGM_Med">--> 
<input type="hidden" id="hddNumZonaGM_Med" name="hddNumZonaGM_Med"> 
<!--<input type="hidden" id="hddIdTipoZonaGM_Med" name="hddIdTipoZonaGM_Med">--> 
<!--<input type="hidden" id="hddDesTipoZonaGM_Med" name="hddDesTipoZonaGM_Med">-->
<input type="hidden" id="hddIdSituacionConaguaTotGM_Med" name="hddIdSituacionConaguaTotGM_Med"> 
<input type="hidden" id="hddIdClaseCategoriaTotGM_Med" name="hddIdClaseCategoriaTotGM_Med"> 
<input type="hidden" id="hddIdModoConvenioTotGM_Med" name="hddIdModoConvenioTotGM_Med"> 
<input type="hidden" id="hddVariacionTotGM_Med" name="hddVariacionTotGM_Med"> 
<input type="hidden" id="hddParametrosTotGM_Med" name="hddParametrosTotGM_Med"> 

<!--PARAMETROS PARA REPORTE DETALLE-->
<input type="hidden" id="hddIdGestionCobranzaGM_Med" name="hddIdGestionCobranzaGM_Med">
<input type="hidden" id="hddIdProvinciaDetGM_Med" name="hddIdProvinciaDetGM_Med"> 
<input type="hidden" id="hddIdDistritoDetGM_Med" name="hddIdDistritoDetGM_Med"> 
<input type="hidden" id="hddIdCategoriaDetGM_Med" name="hddIdCategoriaDetGM_Med"> 
<input type="hidden" id="hddIdSectorDetGM_Med" name="hddIdSectorDetGM_Med"> 
<input type="hidden" id="hddNumCasoDetGM_Med" name="hddNumCasoDetGM_Med">
<input type="hidden" id="hddDesCasoDetGM_Med" name="hddDesCasoDetGM_Med">
<input type="hidden" id="hddFlagTotalizadoDetGM_Med" name="hddFlagTotalizadoDetGM_Med">
<input type="hidden" id="hddParametrosDetGM_Med" name="hddParametrosDetGM_Med">

<!--PARAMETROS PARA REPORTE SEGUIMIENTO-->
<input type="hidden" id="hddIdGestionCobranzaSegGM_Med" name="hddIdGestionCobranzaSegGM_Med">
<input type="hidden" id="hddDesProvinciaSegGM_Med" name="hddDesProvinciaSegGM_Med"> 
<input type="hidden" id="hddDesDistritoSegGM_Med" name="hddDesDistritoSegGM_Med"> 
<input type="hidden" id="hddDesCategoriaSegGM_Med" name="hddDesCategoriaSegGM_Med"> 
<input type="hidden" id="hddIdSectorSegGM_Med" name="hddIdSectorSegGM_Med"> 
<input type="hidden" id="hddDesZonaSegGM_Med" name="hddDesZonaSegGM_Med"> 
<input type="hidden" id="hddDeudaMinimaSegGM_Med" name="hddDeudaMinimaSegGM_Med"> 
<input type="hidden" id="hddDesCasoSegGM_Med" name="hddDesCasoSegGM_Med">
<input type="hidden" id="hddIdProvinciaSegGM_Med" name="hddIdProvinciaDetGM_Med"> 
<input type="hidden" id="hddIdDistritoSegGM_Med" name="hddIdDistritoDetGM_Med"> 
<input type="hidden" id="hddParametrosSegGM_Med" name="hddParametrosSegGM_Med">


<input type="hidden" id="hddMensajeDetalleGM_Med" name="hddMensajeDetalleGM_Med"> 
<input type="hidden" id="hddNombreArchivoGM_Med" name="hddNombreArchivoGM_Med"> 
<input type="hidden" id="hddSelectionAllGM_Med" name="hddSelectionAllGM_Med"> 
<input type="hidden" id="txtHPeriodoGM_Med" name="txtHPeriodoGM_Med" />
<input type="hidden" id="flujoGM_Med" value="${flowExecutionUrl}">

<script type="text/javascript">
    var listaProvincias = ${listaProvincias};
    var usuarioProvincia = ${usuarioProvincia};
    var usuarioDistrito = ${usuarioDistrito};         
    $(document).ready(function () {
        
        var objPeriodo = {
            periodo:{ 
                mes : '1',
                anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
            },
            listaMes : JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}')            
        };
    
        <%--after_ready_cob_gestion_medicion(${listaEstadoPredio}, ${listaSituacionAgua}, ${listaClaseCategoria}, ${listaModoConvenio}, ${listaFaseFacturacion}, objPeriodo);--%>
        after_ready_cob_gestion_medicion(${listaSituacionAgua}, ${listaCategoria}, ${listaFaseFacturacion}, objPeriodo);        
        
        <c:if test="${flagArchivoProcesado ne null}">
            <c:if test="${!flagArchivoProcesado}">
                <c:if test="${haySuministrosConMalFormato or haySuministrosConInconsistencias}">                
                    clickCheckFiltrosGM_Med('<c:out value="${mensajeArchivoProcesado}"/>', COLOR_MENSAJE.ROJO);
                </c:if>
            </c:if>
            <c:if test="${flagArchivoProcesado}">
                clickCheckFiltrosGM_Med('<c:out value="${mensajeArchivoProcesado}"/>', COLOR_MENSAJE.VERDE);
            </c:if>
        </c:if>    
        
        <c:if test="${haySuministrosConMalFormato}">            
                  crearTablaSuministrosConMalFormato("#tablaSuministrosMalFormatoGM_Med", "#pTablaSuministrosMalFormatoGM_Med");                  
        </c:if>
        <c:if test="${haySuministrosConInconsistencias}">                    
                  crearTablaSuministrosInconsistentes("#tablaSuministosInconsistentesGM_Med","#pTablaSuministosInconsistentesGM_Med");                  
        </c:if>
        <c:if test="${haySuministrosAceptados}">            
                  crearTablaSuministrosAceptados("#tablaSuministrosAceptadosGM_Med", "#pTablaSuministrosAceptadosGM_Med");                  
                  $("#hddNombreArchivoGM_Med").val("${nombreArchivo}");
        </c:if>
        
    });
</script>
