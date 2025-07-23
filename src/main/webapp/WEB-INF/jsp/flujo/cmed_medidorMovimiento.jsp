<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="MoviMedidorPadre">
    <form action="" id="frmMeMov">
        <div>
            <div class="toggler">
                <div class="ui-widget-content ui-corner-all">
                    <p class="titulo1 ui-widget-header ui-corner-all">ADMINISTRAR MOVIMIENTOS DEL MEDIDOR</p>
                    <p><input id='idMedMov' type="hidden" value="${idMedMov}" /></p>
                    <p><input id='idDiametroMedMov' type="hidden" value="${idDiametroMedidor}" /></p>
                    <p><input id='estMedidor' type="hidden" value="${estMed}" /></p>
                    <p><input id='idFlujoMM_Cmed' type="hidden" value="${flowExecutionUrl}" /></p>
                    <p><input type="hidden" name="id_CambioMovSeleccionadoMM_Cmed" id="id_CambioMovSeleccionadoMM_Cmed" /></p>
                    <p><input type="hidden" name="id_tipoMovAntMM_Cmed" id="id_tipoMovAntMM_Cmed" value=""/></p>
                    <hr><div id="mensa_MeMov" class="mensaje "  ><span class="lbinfo">Los campos con asterisco(*) son obligatorios</span></div><hr>
                    <table id="tbMovimientosMeMov" align="center" width="70%" cellspacing="3">
                        <tr>
                            <td width="100">Cod medidor<input type="hidden" id="txt_TipoPlanPrev_SinEjecutar" name="txt_TipoPlanPrev_SinEjecutar" value="${Plan_SinEjecutar.idTipoPlanT}"></td>
                            <td width="200"><input class="txtLabel" id='lblCodMediMeMov' type="text" value="${idMe}" size="60" disabled /></td>
                            <td align="right" rowspan="3" valign="top"><button type="button" id="btnRegresarMeMov" name="btnRegresarMeMov"  title="REGRESAR">REGRESAR</button></td>
                        </tr>
                        <tr>
                            <td>Cliente</td>
                            <td colspan="2"><input class="txtLabel" id="nombreClienteMeMov" type="text" value="${clMe}" size="60" disabled></td>
                        </tr>
                        <tr>
                            <td>Direcci&oacute;n</td><td colspan="3"><input class="txtLabel" id="direccionClienteMeMov" name="direccionClienteMeMov" type="text" value="${diMe}" size="60" disabled></td>
                        </tr>
                        <tr>
                            <td>Suministro</td><td colspan="2"><input class="txtLabel" id="num_inscClienteMeMov" name="num_inscClienteMeMov" type="text" value="${numInscri}" size="60" disabled></td>
                        </tr>
                    </table>
                    <table class="w95">
                        <thead><tr><th class="w18" ></th><th class="w35"></th><th class="w2" ></th><th class="w15" ></th><th class="w30"></th>
                        </thead>
                        <tr><td><p></p></td> </tr>
                        <tr><td colspan="6"><div align="left"><b> DATOS DEL MOVIMIENTO</b></div><hr><br></td></tr>
                        <tr id="trNumMoviMeMov">
                            <c:if test="${idMedMov !='null' && idMedMov !='-1' }" >
                                <c:out value='<td>(*)MOVIMIENTO</td><td><input id="numMoviMeMov" name="numMoviMeMov" class="txtLabel" type="text" size="30" value="${idMedMov}" disabled ></td>' escapeXml="false" />
                            </c:if>
                        </tr>
                        <tr>
                            <td>(*)TIPO MOVIMIENTO </td>
                            <td>
                                <input type="text" id="txtIdTipoMeMov" name="txtIdTipoMeMov" size="5" class="tdCent" maxlength="3" <c:if test="${estMed =='02'}"> disabled </c:if> />
                                <input type="text" id="txtDescTipoMeMov" name="txtDescTipoMeMov" size="26"  readonly>
                            </td>
                            <td></td>
                            <c:if test="${idMedMov !='null' && idMedMov !='-1' }" >
                                <td>(*)MOTIVO</td>
                                <td>
                                    <input type="text" id="txtIdMotivoMeMovRe" name="txtIdMotivoMeMovRe" size="5" class="tdCent" <c:if test="${estMed =='02'}"> disabled </c:if> maxlength="3">
                                    <input type="text" id="txtDescMotivoMeMovRe" name="txtDescMotivoMeMovRe" size="23"  readonly>
                                </td>
                            </c:if>
                        </tr>
                        <tr>
                            <td>(*)FECHA</td>
                            <td>
                                <input type="text" id="txtFechaMeMov" name="txtFechaMeMov" <c:if test="${estMed =='02'}">  disabled  </c:if> onkeypress="return permite(event, 'num');" style="width:80%" /><label for="txtFechaMeMov" class="lbFracaso"/>
                            </td>
                            <td></td>
                            <c:if test="${idMedMov !='null' && idMedMov !='-1' }" >
                                <td>(*)FECHA</td>
                                <c:choose>
                                    <c:when test="${estMed == '01'}">
                                        <td><input type="text" id="txtFechaMeMovRet" name="txtFechaMeMovRet" onkeypress="return permite(event, 'num');"  style="width:97%"><label for="txtFechaMeMovRet"/></td>
                                        </c:when>
                                        <c:when test="${estMed == '02'}">
                                            <c:if test="${medidorInoperativo !=null}">
                                                <fmt:formatDate var="dfo" pattern="dd/MM/yyyy" value="${medidorInoperativo.fecha}" />
                                            <td><input type="text" id="txtFechaMeMovRet" name="txtFechaMeMovRet" onkeypress="return permite(event, 'num');" value="<c:out value="${dfo}"/>"  style="width:97%" disabled><label for="txtFechaMeMovRet"/></td>
                                            </c:if>
                                        </c:when>
                                    </c:choose>
                                </c:if>
                        </tr>
                        <tr>
                            <td>(*)MOTIVO</td>
                            <td>
                                <input type="text" id="txtIdMotivoMeMov" name="txtIdMotivoMeMov" size="5" class="tdCent"  <c:if test="${estMed == '02'}"> disabled </c:if> maxlength="3">
                                <input type="text" id="txtDescMotivoMeMov" name="txtDescMotivoMeMov" size="26"  readonly>
                            </td>
                            <td></td>
                            <c:if test="${idMedMov !='null' && idMedMov !='-1' }" >
                                <td>OBSERVACIONES</td>
                                <td rowspan="3" valign="top">
                                    <textarea cols="2" rows="2"  id="obsMeMovRet" name="obsMeMovRet" <c:if test="${estMed == '02'}">disabled </c:if> style="text-transform:uppercase;width:95%"><c:if test="${estMed == '02'}"><c:if test="${medidorInoperativo !=null}">${medidorInoperativo.observacion}</c:if></c:if></textarea>
                                    <c:if test="${estMed == '02'}"><c:if test="${medidorInoperativo !=null}"> <input id="medInopIdMotMeMov" type="hidden" value="${medidorInoperativo.idMotivoT}" > </c:if></c:if>
                                </td>
                            </c:if>
                        </tr>
                        <tr>
                            <td>PROYECTO</td>
                            <td><textarea cols="2" rows="1" id="txtProyectoMeMov" name="txtProyecto" <c:if test="${estMed =='02'}"> disabled </c:if> maxlength="50" value="${proyecto}" style="text-transform: uppercase;width: 85%"></textarea></td>
                        </tr>
                        <tr>
                            <td>DOC.REFERENCIA</td>
                            <td>
                                <input type="text" style="text-transform: uppercase;width: 85%" id="txtDocRefMeMov" name="txtDocRef"  maxlength="50" value="${docRefe}" <c:if test="${estMed =='02'}"> disabled</c:if> />
                            </td>
                        </tr>
                        <tr><td><p></p></td></tr>
                        <tr>
                            <td colspan="2" align="center">
                                <security:authorize access="hasAuthority('PERFIL_CM_MODMED')">
                                <button type="button" id="btnGuardarMeMov" name="btnGuardar" title="GUARDAR MOVIMIENTO"  <c:if test="${estMed =='02'}">disabled</c:if>  ><c:choose><c:when test="${idMedMov =='-1'}"><c:out value="Guardar" escapeXml="false"/></c:when><c:when test="${idMedMov !='null' && idMedMov !='-1' }"><c:out value="Actualizar" escapeXml="false"  /></c:when></c:choose></button>
                                <div id="divBtnE">
                                    <c:if test="${idMedMov !='null' && idMedMov !='-1' }" >
                                        <button type="button" id="btnEliminarMeMov" name="btnEliminarMeMov" title="ELIMINAR MOVIMIENTO">ELIMINAR</button>
                                    </c:if>
                                </div>                                    
                                </security:authorize>
                            </td>
                            <td></td>
                            <td colspan="2" class="tdCent">
                                <security:authorize access="hasAuthority('PERFIL_CM_DECINO')">
                                    <div id="divBtnDI">
                                        <c:if test="${idMedMov !='null' && idMedMov !='-1' }">
                                            <c:choose>
                                                <c:when test="${estMed == '01'}">
                                                    <button type="button" id="btnDecInopMeMov" name="btnDecInopMeMov" title="DECLARAR EL MEDIDOR INOPERATIVO" >DECLARAR DESCARTADO</button>
                                                </c:when>
                                                <c:when test="${estMed == '02'}">
                                                    <button type="button" id="btnDecOpMeMov" name="btnDecOpMeMov"  tile="DECLARAR EL MEDIDOR OPERATIVO" >DECLARAR OPERATIVO</button>
                                                </c:when>
                                            </c:choose>
                                        </c:if>
                                    </div>
                                </security:authorize>
                            </td>
                        </tr>
                        <tr><td><p></p></td></tr>
                    </table>
                    <table width="98%">
                        <tr><td colspan="4"><div align="left"><b>PRUEBAS DE CONTRASTACI&Oacute;N</b></div><hr><br></td></tr>
                        <tr>
                            <td colspan="4" class="tdCent" align="center">
                                <div id="listaPruebasContrastacion" align="center">
                                    <table id='listPrbContrt' align="center"></table>
                                    <div id='plistPrbContrt' align="center"></div>
                                </div>
                                <p></p>
                                <security:authorize access="hasAnyAuthority('PERFIL_CM_REGPRUCON')">
                                    <c:if test="${idMedMov !='null' && idMedMov !='-1' }">                                        
                                        <c:choose>
                                            <c:when test="${estMed =='01'}">
                                                <div id="idBtnAgregar">
                                                    <button type='button' id='btnNuevaPruebaC' name='btnNuevaPruebaC'  title ="AGREGAR PRUEBA DE CONTRASTACION">AGREGAR</button>
                                                </div>
                                            </c:when>
                                            <c:when test="${estMed =='02'}">
                                                <div id="idBtnAgregar">
                                                    <button type='button' id='btnNuevaPruebaC' name='btnNuevaPruebaC' disabled title ="AGREGAR PRUEBA DE CONTRASTACI&Oacute;N">AGREGAR</button>
                                                </div>
                                            </c:when>
                                        </c:choose>
                                    </c:if>
                                </security:authorize>
                            </td>
                        </tr>
                        
                        <tr><td colspan="4"><div align="left"><b> MANTENIMIENTOS</b></div><hr><br></td></tr>

                        <tr>
                            <td colspan="4" align="center">
                                <div id="listaMantenimiento" align="center">
                                    <table id='listMantenimiento' align="center"></table>
                                    <div id='plistMantenimiento' align="center"></div>
                                </div>
                                <p></p>
                                <security:authorize access="hasAnyAuthority('PERFIL_CM_MODMED')">
                                    <c:if test="${idMedMov !='null' && idMedMov !='-1' }">
                                        <c:choose>
                                            <c:when test="${estMed =='01'}">
                                                <div id="idBtnAgregarMante">
                                                    <button type='button' id='btnNuevoMante' name='btnNuevoMante' title ="AGREGAR MATENIMIENTO">AGREGAR</button>
                                                </div>
                                            </c:when>
                                            <c:when test="${estMed =='02'}">
                                                <div id="idBtnAgregarMante">
                                                    <button type='button' id='btnNuevoMante' name='btnNuevoMante'  disabled title ="AGREGAR MANTENIMIENTO">AGREGAR</button>
                                                </div>
                                            </c:when>
                                        </c:choose>
                                    </c:if>
                                </security:authorize>
                            </td>
                        </tr>
                        <tr><td></td></tr>
                    </table>
                </div>
            </div>
        </div>
    </form>
</div>
<div id="dialog-elimMov"></div>
<div id="dialog-declararInoperativoMM_Cmed" ></div>
<div id="dialog-guardarMovimientoMM_Cmed" ></div>
<div id="dialog-declararOperativoMM_Cmed" ></div>
<script type="text/javascript">
    <c:choose>
        <c:when test="${medidorInoperativo !=null}">
            inicia_cmed_medidorMovimiento('${MiMovimiento}',"${medidorInoperativo.idMotivoT}",${listaPruebas},${listaMantenimientos},${listaTipMovi},${listaMotivoDescarte},${listaMotivo},"${idMedMov}",'${fechaActual.getFecha()}');
        </c:when>
        <c:otherwise>
            inicia_cmed_medidorMovimiento('${MiMovimiento}',null,${listaPruebas},${listaMantenimientos},${listaTipMovi},${listaMotivoDescarte},${listaMotivo},"${idMedMov}",'${fechaActual.getFecha()}');
        </c:otherwise>
    </c:choose>
        $(document).ready(function() {
            $("#txtIdTipoMeMov").focus();
        });    
</script>
