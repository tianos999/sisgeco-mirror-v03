<%-- 
    Document   : cob_gestion_cobranza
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

    <div id="divGC_Cob">
        <div class="toggler">
            <div id="effect" class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">GESTION DE COBRANZA</p>
                <div>
                    <input type="radio" id="rdoFiltrosGC_Cob" name="rdoGC_Cat" <c:if test="${flagArchivoProcesado eq null}"> checked = "true"</c:if>/><label for="rdoFiltrosGC_Cob" >POR FILTROS</label>
                <input type="radio" id="rdoArchivoGC_Cob" name="rdoGC_Cat" <c:if test="${flagArchivoProcesado ne null}"> checked = "true"</c:if>/><label for="rdoArchivoGC_Cob" >POR ARCHIVO</label>                
                </div>
                <br/>
                <hr/>                
                
                <div  id="mensajeGC_Cob" class="mensaje">                 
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
                <div id="div_filtrosGC_Cob">
                    <div>
                        <table class="w100">
                            <thead>
                                <tr>
                                    <th class="w25"></th>
                                    <th class="w25"></th>
                                    <th class="w25"></th>
                                    <th class="w25"></th>
                                    <!--<th class="w10"></th>-->
                                    <!--                            <th class="w10"></th>-->
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdProvinciaGC_Cob">(*) Provincia</label></td>
                                    <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdDistritoGC_Cob">(*) Distrito</label></td>
                                    <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdSectorGC_Cob">(*) Sector</label></td>
                                    <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdCicloGC_Cob">(*) Ciclo</label></td>                            
                                    <td></td>
                                </tr>
                                <tr>
                                    <td class="tdCent">
                                        <input type="text"  id="txtIdProvinciaGC_Cob" name="txtIdProvinciaGC_Cob" size="5" class="tdCent clTxtGC"/>                                    
                                        <input type="text"  id="txtDescProvinciaGC_Cob" name="txtDescProvinciaGC_Cob" size="15" readonly class="clTxtGC"/>
                                    </td>
                                    <td class="tdCent">
                                        <input type="text"  id="txtIdDistritoGC_Cob" name="txtIdDistritoGC_Cob" size="5" class="tdCent clTxtGC"/>                                
                                        <input type="text"  id="txtDescDistritoGC_Cob" name="txtDescDistritoGC_Cob" size="15"  readonly class="clTxtGC"/>
                                    </td>
                                    <td class="tdCent">
                                        <input type="text"  id="txtIdSectorGC_Cob" name="txtIdSectorGC_Cob" size="5" class="tdCent clTxtGC"/>
                                        <input type="text"  id="txtDescSectorGC_Cob" name="txtDescSectorGC_Cob" size="18"  readonly class="clTxtGC"/>
                                    </td>
                                    <td class="tdCent">
                                        <input type="text"  id="txtIdCicloGC_Cob" name="txtIdCicloGC_Cob" size="5" class="tdCent clTxtGC"/>
                                        <input type="text"  id="txtDescCicloGC_Cob" name="txtDescCicloGC_Cob" size="15"  readonly class="clTxtGC"/>
                                    </td>                                                        
                                </tr>
                        </table>
                    </div>
                    <br/>
                    <div>
                        <table class="w100">
                            <thead>
                                <tr>
                                    <th class="w25"></th>
                                    <th class="w25"></th>
                                    <th class="w25"></th>
                                    <th class="w25"></th>
                                    <!--<th class="w10"></th>-->
                                    <!--<th class="w10"></th>-->
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <!--<td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdEstadoPredioGC_Cob">(*) Estado Predio</label></td>-->
                                    <td>&ensp;&ensp;&ensp;&ensp;<label for="txtNumZonaGC_Cob">(*) Zona</label></td>
                                    <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdSituacionConexionAguaGC_Cob">(*) Situacion Conexión</label></td>
                                    <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdClaseCategoriaGC_Cob">(*) Clase Categoria</label></td>
                                    <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdModoConvenioGC_Cob">(*) Modo convenio</label></td>                            
                                    <td></td>
                                </tr>
                                <tr>
                                    <td class="tdCent">
                                        <!--Sea agregaré campo zona.
                                        <input type="text" id="txtIdEstadoPredioGC_Cob" name="txtIdEstadoPredioGC_Cob" size="5" class="tdCent clTxtGC"/>
                                        <input type="text" id="txtDescEstadoPredioGC_Cob" name="txtDescEstadoPredioGC_Cob" size="15" readonly class="clTxtGC"/>-->
                                        <input type="text" id="txtNumZonaGC_Cob" name="txtNumZonaGC_Cob" size="5" class="tdCent clTxtGC"/>
                                        <input type="text" id="txtDesTipoZonaGC_Cob" name="txtDesTipoZonaGC_Cob" size="1" class="textUpper" readonly >
                                        <input type="text" id="txtDescZonaGC_Cob" name="txtDescZonaGC_Cob" size="10" readonly class="clTxtGC"/>
                                        <!--<input type="text" id="txtIdTipoZonaGC_Cob" name="txtIdTipoZonaGC_Cob" size="5" class="tdCent clTxtGC" hidden="true"/>-->

                                    </td>
                                    <td class="tdCent">
                                        <input type="text"  id="txtIdSituacionConexionAguaGC_Cob" name="txtIdSituacionConexionAguaGC_Cob" size="5" class="tdCent clTxtGC"/>
                                        <input type="text"  id="txtDescSituacionConexionAguaGC_Cob" name="txtDescSituacionConexionAguaGC_Cob" size="15" readonly class="clTxtGC"/>
                                    </td>
                                    <td class="tdCent">
                                        <input type="text"  id="txtIdClaseCategoriaGC_Cob" name="txtIdClaseCategoriaGC_Cob" size="5" class="tdCent clTxtGC"/>
                                        <input type="text"  id="txtDesClaseCategoriaGC_Cob" name="txtDesClaseCategoriaGC_Cob" size="15" readonly class="clTxtGC"/>
                                    </td>
                                    <td class="tdCent">
                                        <input type="text"  id="txtIdModoConvenioGC_Cob" name="txtIdModoConvenioGC_Cob" size="5" class="tdCent clTxtGC"/>
                                        <input type="text"  id="txtDesModoConvenioGC_Cob" name="txtDesModoConvenioGC_Cob" size="15" readonly class="clTxtGC"/> 
                                    </td>                            
                                </tr>
                        </table>
                    </div>
                    <br/>
                    <div>
                        Deuda Mínima <input type="text" id="txtDeudaMinimaGC_Cob" name="txtDeudaMinimaGC_Cob" size="10" class="tdCent clTxtGC" onkeydown="return permiteOnkeyDown(event, 'num')" value="0.00"/>
                        <input type="checkbox" id="chkRecibosVencidosGC_Cob" name="chkRecibosVencidosGC_Cob" checked/><label for="chkRecibosVencidosGC_Cob">Solo Recibos Vencidos</label>
                    </div>
                    <br/>
                    <button id="btnBuscarGC_Cob" name="btnBuscarGC_Cob">BUSCAR</button>
                </div>            
            
                <div id="div_archivoGC_Cob">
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
                                        <form:input id="ficheroSuministroGestionCobranza" path="ficheroSuministroGestionCobranza" type="file"/>
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdCent" colspan="3">
                                        <button type="button" id="btnProcesarGC_Cob" name="btnProcesarGC_Cob">SUBIR</button>
                                    </td>
                                </tr>
                            <tbody>
                        </table>    
                    </form:form>
                    
                    <c:if test="${haySuministrosAceptados}">                            
                        <c:set var="listaTOSuministroDatos" value="${suministrosAceptados.listaTOSuministroDatos}" ></c:set>
                        <table id="tablaSuministrosAceptadosGC_Cob">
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
                                        <td><button class='btnatend' type='button' id='btnDelGC_Cob_${suministroAceptado.numInscripcion}' onclick='delSuministroGC_Cob(${suministroAceptado.numInscripcion});'><img src='resources/imagenes/delete_icon.png' width='16px' height='16px' /></button></td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                        <div id="pTablaSuministrosAceptadosGC_Cob"></div>
                        <br/>
                        <button type="button" id="btnAgregarSuministrosGC_Cob" name="btnAgregarSuministrosGC_Cob">AGREGAR</button>
                    </c:if>
                    
                    <%--
                    <c:if test="${haySuministrosConMalFormato or haySuministrosConInconsistencias}">
                        <div class="mensaje">
                            <span class="lbFracaso">VERIFICAR LOS SIGUIENTES SUMINISTROS</span>                    
                        </div>           
                    </c:if>
                    --%>
                    <c:if test="${haySuministrosConMalFormato}">                    
                        <c:set var="suministrosMalFormato" value="${suministrosRechazados.listaSuministroRechazadoConMalFormato}" ></c:set>                                
                        <c:set var="mapaColumnaNombre" value="${suministrosRechazados.mapaColumnaNombre}" ></c:set>
                            <table id="tablaSuministrosMalFormatoGC_Cob">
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
                        <div id="pTablaSuministrosMalFormatoGC_Cob"></div>
                        <br/>                
                    </c:if>

                    <c:if test="${haySuministrosConInconsistencias}">                            
                        <c:set var="suministrosInconsistencia" value="${suministrosRechazados.listaSuministroRechazadoInconsistencia}" ></c:set>
                        <c:set var="listaMensajesErrorSuministroRechazado" value="${suministrosRechazados.listaMensajesErrorSuministroRechazado}" ></c:set> 
                            <table id="tablaSuministosInconsistentesGC_Cob">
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
                        <div id="pTablaSuministosInconsistentesGC_Cob"></div>
                        <br/>                
                    </c:if>
                </div>                  
            <br/>
            <div id="tabsGC_Cob" class="h380px">
                <ul>
                    <li><a id="tTotalGC_Cob" href="#tabTotalGC_Cob">TOTAL</a></li>
                    <li><a id="tDetalleGC_Cob" href="#tabDetalleGC_Cob">DETALLE</a></li>
                    <li><a id="tSeguimientoGC_Cob" href="#tabSeguimientoGC_Cob">SEGUIMIENTO</a></li>
                </ul>
                <div id="tabTotalGC_Cob">
                    <br/>
                    <div>
                        <table id="tablaTotalesGC_Cob">
                        </table>
                        <div id="pTablaTotalGC_Cob"></div>
                    </div>
                    <br>
                    <button type="button" id="btnImprimirTotalGC_Cob" name="btnImprimirTotalGC_Cob">IMPRIMIR</button>            
                    <input type="checkbox" id="chkExcelTotalGC_Cob" name="chkExcelTotalGC_Cob" /><label for="chkExcelTotalGC_Cob">Exportar en Excel</label>
                    <br/><br/>
                </div>
                <!--<div id="dialog-detalleGC_Cob" class="ui-corner-all" align="center">-->
                <div id="tabDetalleGC_Cob">
                    <hr>
                    <div id="mensajeDetalleGC_Cob" class="mensaje"></div>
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
                                    <label class="lblBold clLblDetalle" id="lblProvinciaGC_Cob"></label>
                                </td>
                                <td>
                                    <span class="lbinfo">Distrito: </span>
                                    <label class="lblBold clLblDetalle" id="lblDistritoGC_Cob"></label>
                                </td>
                                <td>
                                    <span class="lbinfo">Sector: </span>
                                    <label class="lblBold clLblDetalle" id="lblSectorGC_Cob"></label>
                                </td>
                                <td>
                                    <span class="lbinfo">Ciclo: </span>
                                    <label class="lblBold clLblDetalle" id="lblCicloGC_Cob"></label>
                                </td>                            
                            </tr>
                            <tr>
                                <td colspan="4">

                                </td>
                            </tr>
                            <tr>
                                <td>
                                    <!--
                                    <span class="lbinfo">Estado Predio: </span>
                                    <label class="lblBold" id="lblZonaGC_Cob"></label>-->
                                    <span class="lbinfo">Zona: </span>
                                    <label class="lblBold clLblDetalle" id="lblZonaGC_Cob"></label>

                                </td>
                                <td>
                                    <span class="lbinfo">Situacion Conexión: </span>
                                    <label class="lblBold clLblDetalle" id="lblSituacionConexionAguaGC_Cob"></label>
                                </td>
                                <td>
                                    <span class="lbinfo">Clase Categoria: </span>
                                    <label class="lblBold clLblDetalle" id="lblClaseCategoriaGC_Cob"></label>
                                </td>
                                <td>
                                    <span class="lbinfo">Modo convenio: </span>
                                    <label class="lblBold clLblDetalle" id="lblModoConvenioGC_Cob"></label>
                                </td>                            
                            </tr>
                            <tr>
                                <td colspan="4">

                                </td>
                            </tr>
                            <tr>
                                <td colspan="4" class="tdCent">
                                    <span class="lbinfo">Deuda mínima: </span>
                                    <label class="lblBold clLblDetalle" id="lblDeudaMinimaGC_Cob"></label>
                                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                    <span class="lbinfo">Número de caso: </span>
                                    <label class="lblBold clLblDetalle" id="lblNumCasoGC_Cob"></label>
                                </td>
                            </tr>
                            <tr>
                                <td colspan="4">

                                </td>
                            </tr>
                            <tr>
                                <td colspan="4">
                                    <div align="center">
                                        <table id="tablaDetalleGC_Cob" align="left"></table>
                                        <div id="pTablaDetalleGC_Cob" align="left"></div>
                                    </div>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                    <br/>                    
                    <div class="tdCent">
                        <button type="button" id="btnGuardarDetalleGC_Cob" name="btnGuardarDetalleGC_Cob">GUARDAR DETALLE</button>
                        <button type="button" id="btnImprimirDetalleGC_Cob" name="btnImprimirDetalleGC_Cob" disabled="true">IMPRIMIR</button>
                        <input type="checkbox" id="chkExcelDetalleGC_Cob" name="chkExcelDetalleGC_Cob"/><label for="chkExcelDetalleGC_Cob">Exportar en Excel</label>
                    </div>
                </div>
                <div id="tabSeguimientoGC_Cob">
                    <div>
                        ID GESTIÓN&nbsp;&nbsp;<input type="text" id="txtIdGestionGC_Cob" name="txtIdGestionGC_Cob" size="20" class="tdCent clTxtGC" onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ. AVANZ. F3"/>
                        &nbsp;
                        <button id="btnBuscarSeguimientoGC_Cob" name="btnBuscarSeguimientoGC_Cob">BUSCAR</button>
                    </div>
                    <br/>
                    <hr>
                    <div id="mensajeSeguimientoGC_Cob" class="mensaje"></div>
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
                                    <label class="lblBold clLblSeguimiento" id="lblProvinciaDetalleSegGC_Cob"></label>
                                </td>
                                <td>
                                    <span class="lbinfo">Distrito: </span>
                                    <label class="lblBold clLblSeguimiento" id="lblDistritoDetalleSegGC_Cob"></label>
                                </td>                                
                                <td>
                                    <span class="lbinfo">Sector: </span>
                                    <label class="lblBold clLblSeguimiento" id="lblSectorDetalleSegGC_Cob"></label>
                                </td>
                                <td>                                    
                                    <span class="lbinfo">Zona: </span>
                                    <label class="lblBold clLblSeguimiento" id="lblZonaSegGC_Cob"></label>
                                </td>
                            </tr>
                            <tr>
                                <td colspan="4">

                                </td>
                            </tr>
                            <tr>
                                <td>
                                    <span class="lbinfo">Categoria: </span>
                                    <label class="lblBold clLblSeguimiento" id="lblCategoriaDetalleSegGC_Cob"></label>
                                </td>

                                <td>                                    
                                    <span class="lbinfo">Deuda mínima: </span>
                                    <label class="lblBold clLblSeguimiento" id="lblDeudaMinimaDetalleSegGC_Cob"></label>
                                </td>
                                <td>
                                    <span class="lbinfo">Caso: </span>
                                    <label class="lblBold clLblSeguimiento" id="lblDesCasoDetalleSegGC_Cob"></label>
                                </td>
                                <td>
                                    <span class="lbinfo">Fecha registro: </span>
                                    <label class="lblBold clLblSeguimiento" id="lblFechaRegistroDetalleSegGC_Cob"></label>
                                </td>                            
                            </tr>
                            <tr>
                                <td colspan="4" align="center">
                                    <span class="lbinfo">Archivo: </span>
                                    <label class="lblBold clLblSeguimiento" id="lblNombreArchivoSegGC_Cob"></label>
                                </td>
                            </tr>
                            <!--                            <tr>
                                                            <td colspan="4" class="tdCent">
                                                                <span class="lbinfo">Deuda mínima: </span>
                                                                <label class="lblBold clLblDetalle" id="lblDeudaMinimaSegGC_Cob"></label>
                                                                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                                                <span class="lbinfo">Número de caso: </span>
                                                                <label class="lblBold clLblDetalle" id="lblNumCasoSegGC_Cob"></label>
                                                            </td>
                                                        </tr>-->
                            <tr>
                                <td colspan="4">

                                </td>
                            </tr>
                            <tr>
                                <td colspan="4">
                                    <div>
                                        <table id="tablaSeguimientoGC_Cob"></table>
                                        <div id="pTablaSegumientoGC_Cob"></div>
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
                                    <label class="lblBold clLblSeguimiento" id="lblEficienciaTotalSegGC_Cob"></label>
                                </td>
                            </tr>
                        </tbody>
                    </table>                    
                    <br>                    
                    <button type="button" id="btnImprimirSeguimientoGC_Cob" name="btnImprimirSeguimientoGC_Cob">IMPRIMIR SEGUIMIENTO</button>            
                    <input type="checkbox" id="chkExcelSeguimientoGC_Cob" name="chkExcelSeguimientoGC_Cob" /><label for="chkExcelSeguimientoGC_Cob">Exportar en Excel</label>            
                    <br/><br/>
                </div>
            </div>                        
        </div>
    </div>    
</div>

<div id="dialog_guardarDetalleGC_Cob"></div>

<!--PARAMETROS PARA REPORTE TOTALES-->
<input type="hidden" id="hddIdProvinciaTotGC_Cob" name="hddIdProvinciaTotGC_Cob"> 
<input type="hidden" id="hddIdDistritoTotGC_Cob" name="hddIdDistritoTotGC_Cob"> 
<input type="hidden" id="hddIdSectorTotGC_Cob" name="hddIdSectorTotGC_Cob"> 
<input type="hidden" id="hddIdCicloTotGC_Cob" name="hddIdCicloTotGC_Cob"> 
<!--<input type="hidden" id="hddIdEstadoPredioTotGC_Cob" name="hddIdEstadoPredioTotGC_Cob">--> 
<input type="hidden" id="hddNumZonaGC_Cob" name="hddNumZonaGC_Cob"> 
<!--<input type="hidden" id="hddIdTipoZonaGC_Cob" name="hddIdTipoZonaGC_Cob">--> 
<!--<input type="hidden" id="hddDesTipoZonaGC_Cob" name="hddDesTipoZonaGC_Cob">-->
<input type="hidden" id="hddIdSituacionConaguaTotGC_Cob" name="hddIdSituacionConaguaTotGC_Cob"> 
<input type="hidden" id="hddIdClaseCategoriaTotGC_Cob" name="hddIdClaseCategoriaTotGC_Cob"> 
<input type="hidden" id="hddIdModoConvenioTotGC_Cob" name="hddIdModoConvenioTotGC_Cob"> 
<input type="hidden" id="hddDeudaMinimaTotGC_Cob" name="hddDeudaMinimaTotGC_Cob"> 
<input type="hidden" id="hddParametrosTotGC_Cob" name="hddParametrosTotGC_Cob"> 

<!--PARAMETROS PARA REPORTE DETALLE-->
<input type="hidden" id="hddIdGestionCobranzaGC_Cob" name="hddIdGestionCobranzaGC_Cob">
<input type="hidden" id="hddIdProvinciaDetGC_Cob" name="hddIdProvinciaDetGC_Cob"> 
<input type="hidden" id="hddIdDistritoDetGC_Cob" name="hddIdDistritoDetGC_Cob"> 
<input type="hidden" id="hddIdCategoriaDetGC_Cob" name="hddIdCategoriaDetGC_Cob"> 
<input type="hidden" id="hddIdSectorDetGC_Cob" name="hddIdSectorDetGC_Cob"> 
<input type="hidden" id="hddNumCasoDetGC_Cob" name="hddNumCasoDetGC_Cob">
<input type="hidden" id="hddDesCasoDetGC_Cob" name="hddDesCasoDetGC_Cob">
<input type="hidden" id="hddFlagTotalizadoDetGC_Cob" name="hddFlagTotalizadoDetGC_Cob">
<input type="hidden" id="hddParametrosDetGC_Cob" name="hddParametrosDetGC_Cob">

<!--PARAMETROS PARA REPORTE SEGUIMIENTO-->
<input type="hidden" id="hddIdGestionCobranzaSegGC_Cob" name="hddIdGestionCobranzaSegGC_Cob">
<input type="hidden" id="hddDesProvinciaSegGC_Cob" name="hddDesProvinciaSegGC_Cob"> 
<input type="hidden" id="hddDesDistritoSegGC_Cob" name="hddDesDistritoSegGC_Cob"> 
<input type="hidden" id="hddDesCategoriaSegGC_Cob" name="hddDesCategoriaSegGC_Cob"> 
<input type="hidden" id="hddIdSectorSegGC_Cob" name="hddIdSectorSegGC_Cob"> 
<input type="hidden" id="hddDesZonaSegGC_Cob" name="hddDesZonaSegGC_Cob"> 
<input type="hidden" id="hddDeudaMinimaSegGC_Cob" name="hddDeudaMinimaSegGC_Cob"> 
<input type="hidden" id="hddDesCasoSegGC_Cob" name="hddDesCasoSegGC_Cob">
<input type="hidden" id="hddIdProvinciaSegGC_Cob" name="hddIdProvinciaDetGC_Cob"> 
<input type="hidden" id="hddIdDistritoSegGC_Cob" name="hddIdDistritoDetGC_Cob"> 
<input type="hidden" id="hddParametrosSegGC_Cob" name="hddParametrosSegGC_Cob">


<input type="hidden" id="hddMensajeDetalleGC_Cob" name="hddMensajeDetalleGC_Cob"> 
<input type="hidden" id="hddNombreArchivoGC_Cob" name="hddNombreArchivoGC_Cob"> 
<input type="hidden" id="hddSelectionAllGC_Cob" name="hddSelectionAllGC_Cob"> 
<input type="hidden" id="flujoGC_Cob" value="${flowExecutionUrl}">

<script type="text/javascript">
    var listaProvincias = ${listaProvincias};
    var usuarioProvincia = ${usuarioProvincia};
    var usuarioDistrito = ${usuarioDistrito};         
    $(document).ready(function () {        
        try{
        	after_ready_cob_gestion_cobranza(${listaEstadoPredio}, ${listaSituacionAgua}, ${listaClaseCategoria}, ${listaModoConvenio}, ${haySuministrosAceptados});        
            
		}catch(e){
			console.log(e);
		}
        <c:if test="${flagArchivoProcesado ne null}">
            <c:if test="${!flagArchivoProcesado}">
                <c:if test="${haySuministrosConMalFormato or haySuministrosConInconsistencias}">                
                    clickCheckFiltrosGC_Cob('<c:out value="${mensajeArchivoProcesado}"/>', COLOR_MENSAJE.ROJO);
                </c:if>
            </c:if>
            <c:if test="${flagArchivoProcesado}">
                clickCheckFiltrosGC_Cob('<c:out value="${mensajeArchivoProcesado}"/>', COLOR_MENSAJE.VERDE);
            </c:if>
        </c:if>    
        
        <c:if test="${haySuministrosConMalFormato}">            
                  crearTablaSuministrosConMalFormato("#tablaSuministrosMalFormatoGC_Cob", "#pTablaSuministrosMalFormatoGC_Cob");                  
        </c:if>
        <c:if test="${haySuministrosConInconsistencias}">                    
                  crearTablaSuministrosInconsistentes("#tablaSuministosInconsistentesGC_Cob","#pTablaSuministosInconsistentesGC_Cob");                  
        </c:if>
        <c:if test="${haySuministrosAceptados}">            
                  crearTablaSuministrosAceptados("#tablaSuministrosAceptadosGC_Cob", "#pTablaSuministrosAceptadosGC_Cob");                  
                  $("#hddNombreArchivoGC_Cob").val("${nombreArchivo}");
        </c:if>
        
    });
</script>
