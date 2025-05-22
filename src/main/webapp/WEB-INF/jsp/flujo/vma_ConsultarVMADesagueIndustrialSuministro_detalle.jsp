<%-- 
    Document   : vma_ConsultarVMADesagueIndustrialSuministro_detalle
    Created on : 05/04/2019, 02:46:07 PM
    Author     : jacostap
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divAdminSumin_CONSULTARDISD_VMA">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR VMA DE DESAG&Uuml;E INDUSTRIAL</p>

            <hr><div id="mensajeCONSULTARDISD_VMA" class="mensaje "><span class="lbinfo"></span></div><hr>            
            <br/>
            <div id="divDatosCONSULTARDISD_VMA">
                <table class="w80 tdCent">
                    <thead>
                        <tr> <th class="w15"></th><th class="w15"></th><th class="w15"></th><th class="w20"></th> <th class="w15"></th><th class="w15"></th> </tr>
                    </thead>
                    <tbody> 
                        <tr>
                            <td class="tdIzq">Suministro</td>
                            <td colspan="5"><input type="text" class="txtLabel" id="txtnum_inscripcionCONSULTARDISD_VMA" name="txtnum_inscripcionCONSULTARDISD_VMA" value="${num_inscripcion}" disabled/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Cliente</td>
                            <td colspan="5"><input type="text" class="txtLabel" id="txtNombreCONSULTARDISD_VMA" name="txtNombreCONSULTARDISD_VMA" value="${nombre}" disabled/></td>
                        </tr>
                        </tr>
                    </tbody> 
                </table>
            </div>
            <br/>
            <br/>
            <div id="tabsConsultarADI_Mac" class="h380px w95" >
                <ul>
                    <li><a id="tDatosGenerales_CONSULTARDISD_VMA" href="#tabsDatosGenerales_CONSULTARDISD_VMA">Datos Generales</a></li>
                    <li><a id="tDatosAnexo_CONSULTARDISD_VMA" href="#tabsDatosAnexo_CONSULTARDISD_VMA">Datos Anexos</a></li>                                                
                </ul>
                <div id="tabsDatosGenerales_CONSULTARDISD_VMA" align="center" >
                    <form id="formCONSULTARDISD_VMA" action="#">
                        <table class="w60">
                            <thead>
                                <tr> <th class="w50"></th><th class="w50"></th></tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td>(*)ID INSPECCION</td> 
                                    <td>
                                        <input type="text"  id="txtidInspeccionCONSULTARDISD_VMA"  name="txtidInspeccionCONSULTARDISD_VMA" class="txtLabel" disabled value="${id}" /> 
                                    </td>                                
                                </tr>
                                <tr>
                                    <td>(*)FACTOR AJUSTE</td> 
                                    <td>
                                        <input type="text"  id="txtFactorAjusteCONSULTARDISD_VMA"  name="txtFactorAjusteCONSULTARDISD_VMA" class="txtLabel" disabled value="${factorAjuste}" /> 
                                    </td>                                
                                </tr>
                                <tr id="filaEstadoInspeccion_CONSULTARDISD_VMA">
                                    <td>(*)EST. DE INSPECCION</td> 
                                    <td>
                                        <input type="text"  id="txtidEstadoInspeccionCONSULTARDISD_VMA"  name="txtidEstadoInspeccionCONSULTARDISD_VMA" readonly="" class="tdCent textUpper "/> 
                                        <input type="text" id="txtDescEstadoInspeccionCONSULTARDISD_VMA"  name="txtDescEstadoInspeccionCONSULTARDISD_VMA" readonly="" />
                                    </td>
                                </tr>
                                <tr >
                                    <td class="w20">(*)FECHA DE TOMA DE MUESTRA</td> 
                                    <td>
                                        <input type="text"  id="txtFechaTomaResultadosCONSULTARDISD_VMA"  name="txtFechaTomaResultadosCONSULTARDISD_VMA" class="tdCent textUpper"/> 
                                    </td>
                                </tr>
                                <tr >
                                    <td class="w20">(*)HORA INSPECCI&Oacute;N</td> 
                                    <td>
                                        <input type="text"  id="txtHoraInspeccionCONSULTARDISD_VMA"  name="txtHoraInspeccionCONSULTARDISD_VMA" class="tdCent textUpper"/> &nbsp;HH:MM AM/PM
                                        <div align="left" class="lbFracaso " id="txtFormatoCONSULTARDISD_VMA"></div>
                                    </td>
                                </tr>
                                <tr >
                                    <td>(*)OPERADOR</td> 
                                    <td>
                                        <input type="hidden" id="txt_dni_operador_CONSULTARDISD_VMA" name="txt_dni_operador_CONSULTARDISD_VMA" value="${dniOperador}" />
                                        <input type="text"  id="txt_nombres_apellidos_operador_CONSULTARDISD_VMA"  name="txt_nombres_apellidos_operador_CONSULTARDISD_VMA" disabled="disabled" value="${nombreOperador}"   size="39" class="autocomp" onkeydown="return permiteOnkeyDown(event, 'num');"/> 
                                    </td>
                                </tr>
                                <tr>                        
                                </tr>
                                <tr>
                                    <td>(*)CONEXI&Oacute;N </td>
                                    <td>
                                        <input type="text"  id="txtConexDesagueCONSULTARDISD_VMA"  name="txtConexDesagueCONSULTARDISD_VMA" size="5" class="tdCent textUpper" onkeydown="return permiteOnkeyDown(event, 'num');" value="${conexion}" />
                                        <input type="text"  id="txtConexDesagueDescCONSULTARDISD_VMA"  name="txtConexDesagueDescCONSULTARDISD_VMA" class="tdIzq textUpper" disabled="disabled"/>
                                    </td>                                
                                </tr>
                                <tr>
                                    <td>(*)MARCO TAPA</td>
                                    <td>
                                        <input type="text"  id="txt_marco_tapa_desague_CONSULTARDISD_VMA"  name="txt_marco_tapa_desague_CONSULTARDISD_VMA"  size="5"  class="tdCent" value="${marcoTapa}" />
                                        <input type="text"  id="txt_marco_tapa_desague_desc_CONSULTARDISD_VMA"  name="txt_marco_tapa_desague_desc_CONSULTARDISD_VMA" disabled="disabled"  />
                                    </td>                                
                                </tr>
                                <tr>
                                    <td>(*)MATERIAL DE LA CAJA</td>
                                    <td>
                                        <input type="text"  id="txt_material_desague_CONSULTARDISD_VMA"  name="txt_material_desague_CONSULTARDISD_VMA"  size="5"  class="tdCent" value="${material}" />
                                        <input type="text"  id="txt_material_desc_CONSULTARDISD_VMA"  name="txt_material_desague_desc_SD_VMA" disabled="disabled" />
                                    </td>                                
                                </tr>
                                <tr>
                                    <td>(*)UBICACI&Oacute;N DE LA CAJA</td>
                                    <td>
                                        <input type="text"  id="txt_ubicacion_desague_CONSULTARDISD_VMA"  name="txt_ubicacion_desague_CONSULTARDISD_VMA" size="5" class="tdCent textUpper" value="${ubicacion}" />
                                        <input type="text"  id="txt_ubicacion_desc_CONSULTARDISD_VMA"  name="txt_ubicacion_desague_desc_SD_VMA" disabled="disabled" />
                                    </td>                                
                                </tr>
                                <tr>
                                    <td>(*)ESTADO DE LA CAJA</td>
                                    <td>
                                        <input type="text"  id="txtEstadoCajaDesagueCONSULTARDISD_VMA"  name="txtEstadoCajaDesagueCONSULTARDISD_VMA" size="5" class="tdCent textUpper" value="${estadoCaja}"/> 
                                        <input type="text"  id="txtEstadoCajaDesagueDescCONSULTARDISD_VMA"  name="txtEstadoCajaDesagueDescCONSULTARDISD_VMA" disabled="disabled" /> 
                                    </td>                                
                                </tr>
                                <tr>
                                    <td>(*)TIPO DE CAJA</td>
                                    <td>
                                        <input type="text"  id="txt_tipo_caja_desague_CONSULTARDISD_VMA"  name="txt_tipo_caja_desague_CONSULTARDISD_VMA" size="5"  class="tdCent textUpper" value="${tipoCaja}" />
                                        <input type="text"  id="txt_tipo_caja_desc_desague_CONSULTARDISD_VMA"  name="txt_tipo_caja_desague_CONSULTARDISD_VMA" disabled="disabled"  />
                                    </td>
                                </tr>
                                <tr>
                                    <td>(*)TIPO DE TOMA DE MUESTRA</td>
                                    <td>
                                        <input type="text"  id="txt_tipo_toma_muestra_CONSULTARDISD_VMA"  name="txt_tipo_toma_muestra_CONSULTARDISD_VMA" size="5"  class="tdCent textUpper" value="${tipoTomaMuestra}" />
                                        <input type="text"  id="txt_tipo_toma_muestra_desc_desague_CONSULTARDISD_VMA"  name="txt_tipo_toma_muestra_desc_desague_CONSULTARDISD_VMA" disabled="disabled"  />
                                    </td>
                                </tr>
                                <tr>
                                    <td>(*)COSTO INS. INOPINADA</td>
                                    <td>                                    
                                        <input type="text" id="txtCostoInsInopinadaCONSULTARDISD_VMA"  name="txtCostoInsInopinadaCONSULTARDISD_VMA" class="tdCent textUpper" onkeydown="return permiteOnkeyDown(event, 'num');" />
                                    </td>
                                </tr>
                                <tr>
                                    <td class="w20">(*)FECHA DE COMUNICACIÓN RESULTADOS</td> 
                                    <td>
                                        <input type="text"  id="txtFechaComunicacionResultadoCONSULTARDISD_VMA"  name="txtFechaComunicacionResultadoCONSULTARDISD_VMA" class="tdCent textUpper"/> 
                                    </td>
                                </tr>
                                <tr>
                                    <td colspan="2">
                                        <c:choose>
                                            <c:when test="${flagTrampaGrasa}">
                                                <input type="checkbox" id="chkTrampaGrasa_CONSULTARDISD_VMA" name="chkTrampaGrasa_CONSULTARDISD_VMA" checked="checked" /><label for="chkTrampaGrasa_CONSULTARDISD_VMA">POSEE TRAMPA GRASA</label>
                                            </c:when>
                                            <c:otherwise>
                                                <input type="checkbox" id="chkTrampaGrasa_CONSULTARDISD_VMA" name="chkTrampaGrasa_CONSULTARDISD_VMA"/><label for="chkTrampaGrasa_CONSULTARDISD_VMA">POSEE TRAMPA GRASA</label>
                                            </c:otherwise>                                
                                        </c:choose>
                                        <c:choose>
                                            <c:when test="${existePuntoMuestreo}">
                                                <input type="checkbox" id="chkPuntoMuestreoGrasa_CONSULTARDISD_VMA" name="chkPuntoMuestreoGrasa_CONSULTARDISD_VMA" checked="checked" /><label for="chkPuntoMuestreoGrasa_CONSULTARDISD_VMA">PUNTO DE MUESTREO</label>
                                            </c:when>
                                            <c:otherwise>
                                                <input type="checkbox" id="chkPuntoMuestreoGrasa_CONSULTARDISD_VMA" name="chkPuntoMuestreoGrasa_CONSULTARDISD_VMA"/><label for="chkPuntoMuestreoGrasa_CONSULTARDISD_VMA">PUNTO DE MUESTREO</label>
                                            </c:otherwise>                                
                                        </c:choose>
                                                <c:choose>
                                            <c:when test="${flagCandidatoCorte}">
                                                <input type="checkbox" id="chkCandidatoCorte_CONSULTARDISD_VMA" name="chkCandidatoCorte_CONSULTARDISD_VMA" checked="checked" /><label for="chkCandidatoCorte_CONSULTARDISD_VMA">CANDIDATO CORTE</label>
                                            </c:when>
                                            <c:otherwise>
                                                <input type="checkbox" id="chkCandidatoCorte_CONSULTARDISD_VMA" name="chkCandidatoCorte_CONSULTARDISD_VMA"/><label for="chkCandidatoCorte_CONSULTARDISD_VMA">CANDIDATO CORTE</label>
                                            </c:otherwise>                                
                                        </c:choose>
                                    </td>                        
                                </tr>
                            </tbody>
                        </table>
                    </form>
                </div>
                <div id="tabsDatosAnexo_CONSULTARDISD_VMA" align="center" >
                    <table class="w100">
                        <tr>
                            <td width="100%" colspan="7" align="left"><b>ANEXO 01</b><br/><hr /></td>
                        </tr> 
                    </table>
                    <table class="w30">
                        <tr width="50%">                        
                            <td class="w20 tdIzq">(*)AYG</td>
                            <td class="w20">
                                <input type="text"  id="txt_ayg_CONSULTARDISD_VMA"  name="txt_ayg_CONSULTARDISD_VMA" size="10"  maxlength="12" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/> 
                            </td>
                            <td class="w20 tdIzq">(*)DBO</td>
                            <td class="w20" >
                                <input type="text"  id="txt_dbo_CONSULTARDISD_VMA"  name="txt_dbo_CONSULTARDISD_VMA" size="10"   maxlength="12" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/> 
                            </td>
                            <td class="w20 tdIzq">(*)DQO</td>
                            <td class="w20">
                                <input type="text"  id="txt_dqo_CONSULTARDISD_VMA"  name="txt_dqo_CONSULTARDISD_VMA"  size="10"  maxlength="12" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/> 
                            </td>
                            <td class="w20 tdIzq">(*)SST</td>
                            <td class="w20">
                                <input type="text"  id="txt_sst_CONSULTARDISD_VMA"  name="txt_sst_CONSULTARDISD_VMA" size="10"   maxlength="12" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/> 
                            </td>
                        </tr>
                    </table>
                    <table class="w100">
                        <tr>
                            <td width="100%" colspan="7" align="left"><b>ANEXO 02</b><br/><hr /></td>
                        </tr>
                    </table>
                    <table class="w75" >
                        <thead>
                            <tr> <th width="25%"></th><th width="25%"></th><th width="25%"></th><th width="25%"></th></tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>(*)ALUMINIO</td> 
                                <td><input type="text"  id="txtAluminioCONSULTARDISD_VMA"  name="txtAluminioCONSULTARDISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                                <td>(*)ARSÉNICO</td> 
                                <td><input type="text"  id="txtArsenicoCONSULTARDISD_VMA"  name="txtArsenicoCONSULTARDISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                            </tr>
                            <tr>
                                <td>(*)BORO</td> 
                                <td><input type="text"  id="txtBoroCONSULTARDISD_VMA"  name="txtBoroCONSULTARDISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                                <td>(*)CADMIO</td> 
                                <td><input type="text"  id="txtCadmioCONSULTARDISD_VMA"  name="txtCadmioCONSULTARDISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                            </tr>
                            <tr>
                                <td>(*)CIANURO</td> 
                                <td><input type="text"  id="txtCianuroCONSULTARDISD_VMA"  name="txtCianuroCONSULTARDISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                                <td>(*)COBRE</td> 
                                <td><input type="text"  id="txtCobreCONSULTARDISD_VMA"  name="txtCobreCONSULTARDISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                            </tr>
                            <tr>
                                <td>(*)CROMO EXAVALENTE</td> 
                                <td><input type="text"  id="txtCromoExaCONSULTARDISD_VMA"  name="txtCromoExaCONSULTARDISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                                <td>(*)CROMO TOTAL</td> 
                                <td><input type="text"  id="txtCromoTotCONSULTARDISD_VMA"  name="txtCromoTotCONSULTARDISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                            </tr>
                            <tr>
                                <td>(*)MANGANESO</td> 
                                <td><input type="text"  id="txtManganesoCONSULTARDISD_VMA"  name="txtManganesoCONSULTARDISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                                <td>(*)MERCURIO</td> 
                                <td><input type="text"  id="txtMercurioCONSULTARDISD_VMA"  name="txtMercurioCONSULTARDISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                            </tr>
                            <tr>
                                <td>(*)NIQUEL</td> 
                                <td><input type="text"  id="txtNiquelCONSULTARDISD_VMA"  name="txtNiquelCONSULTARDISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                                <td>(*)PLOMO</td> 
                                <td><input type="text"  id="txtPlomoCONSULTARDISD_VMA"  name="txtPlomoCONSULTARDISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                            </tr>
                            <tr>
                                <td>(*)SULFATOS</td> 
                                <td><input type="text"  id="txtSulfatosCONSULTARDISD_VMA"  name="txtSulfatosCONSULTARDISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                                <td>(*)SULFUROS</td> 
                                <td><input type="text"  id="txtSulfurosCONSULTARDISD_VMA"  name="txtSulfurosCONSULTARDISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                            </tr>
                            <tr>
                                <td>(*)ZINC</td> 
                                <td><input type="text"  id="txtZincCONSULTARDISD_VMA"  name="txtZincCONSULTARDISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                                <td>(*)NITROGENO AMONIACAL</td> 
                                <td><input type="text"  id="txtNitrogenoAmoCONSULTARDISD_VMA"  name="txtNitrogenoAmoCONSULTARDISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                            </tr>
                            <tr>
                                <td>(*)PH</td> 
                                <td><input type="text"  id="txtPhCONSULTARDISD_VMA"  name="txtPhCONSULTARDISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                                <td>(*)SÓLIDOS SEDIMENTABLES</td> 
                                <td><input type="text"  id="txtSolidosSedCONSULTARDISD_VMA"  name="txtSolidosSedCONSULTARDISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                            </tr>
                            <tr>
                                <td>(*)TEMPERATURA</td> 
                                <td><input type="text"  id="txtTempCONSULTARDISD_VMA"  name="txtTempCONSULTARDISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>                            
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>
            <br/>
            <div >
                <button type="button" id="btnRegresarCONSULTARDISD_VMA" name="btnRegresarCONSULTARDISD_VMA" title="REGRESAR">REGRESAR</button>
                <input type="hidden" id="txtIdInspeccionCONSULTARDISD_VMA" name="txtIdInspeccionCONSULTARDISD_VMA"/>
                <input type="hidden"  id="idFlujo_CONSULTARDISD_VMA" name="idFlujo_CONSULTARDISD_VMA" value="${flowExecutionUrl}"  />
            </div>
            <br>

        </div>
    </div>
</div>
<script type="text/javascript">
    inicia_adminDesagueIndustrialSuministro_CONSULTARDISD_VMA(${listaDesagueIndustrial},${listaEstadoInspeccionDesagueIndustrial}, '${fechaActual.getFecha()}', ${listaSituacionAguaDatComp},${listaMarcoTapaAguaDatComp},${listaMaterialDesagueDatComp},${listaUbicacionCajaDesagueDatComp},${listaEstado},${listaTipoCaja},${estadoInspeccion},${listaTipoTomaMuestra});
    $(document).ready(function() {
        cargarValoresAutoComplete_CONSULTARDISD_VMA();
    });
</script>
