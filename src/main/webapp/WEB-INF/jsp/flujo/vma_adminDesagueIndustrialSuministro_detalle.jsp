<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divAdminSumin_ADISD_VMA">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR VMA DE DESAG&Uuml;E INDUSTRIAL</p>

            <hr><div id="mensajeADISD_VMA" class="mensaje "><span class="lbinfo"></span></div><hr>            
            <br/>
            <div id="divDatosADISD_VMA">
                <table class="w80 tdCent">
                    <thead>
                        <tr> <th class="w15"></th><th class="w15"></th><th class="w15"></th><th class="w20"></th> <th class="w15"></th><th class="w15"></th> </tr>
                    </thead>
                    <tbody> 
                        <tr>
                            <td class="tdIzq">Suministro</td>
                            <td colspan="5"><input type="text" class="txtLabel" id="txtnum_inscripcionADISD_VMA" name="txtnum_inscripcionADISD_VMA" value="${num_inscripcion}" disabled/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Cliente</td>
                            <td colspan="5"><input type="text" class="txtLabel" id="txtNombreADISD_VMA" name="txtNombreADISD_VMA" value="${nombre}" disabled/></td>
                        </tr>                                
                        <!--<input type="hidden"  id="txtNumInscripADISD_VMA" name="txtNumInscripADISD_VMA" />
                        <input type="hidden"  id="txtIdProvADISD_VMA" name="txtIdProvADISD_VMA" />
                        <input type="hidden"  id="txtIdDistADISD_VMA" name="txtIdDistADISD_VMA" />-->                            
                        </tr>
                    </tbody> 
                </table>
            </div>
            <br/>
            <br/>
            <div id="tabsADI_Mac" class="h380px w95" >
                <ul>
                    <li><a id="tDatosGeneralesADI_Mac" href="#tabsDatosGeneralesADI_Mac">Datos Generales</a></li>
                    <li><a id="tDatosAnexoADI_Mac" href="#tabsDatosAnexoADI_Mac">Datos Anexos</a></li>                                                
                </ul>
                <div id="tabsDatosGeneralesADI_Mac" align="center" >
                    <form id="formADISD_VMA" action="#">
                        <table class="w60">
                            <thead>
                                <tr> <th class="w50"></th><th class="w50"></th></tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td>(*)ID INSPECCION</td> 
                                    <td>
                                        <input type="text"  id="txtidInspeccionADISD_VMA"  name="txtidInspeccionADISD_VMA" class="txtLabel" disabled value="${id}" /> 
                                    </td>                                
                                </tr>
                                <tr>
                                    <td>(*)FACTOR AJUSTE</td> 
                                    <td>
                                        <input type="text"  id="txtFactorAjusteADISD_VMA"  name="txtFactorAjusteADISD_VMA" class="txtLabel" disabled value="${factorAjuste}" /> 
                                    </td>                                
                                </tr>
                                <tr id="filaEstadoInspeccion">
                                    <td>(*)EST. DE INSPECCION</td> 
                                    <td>
                                        <input type="text"  id="txtidEstadoInspeccionADISD_VMA"  name="txtidEstadoInspeccionADISD_VMA" readonly="" class="tdCent textUpper "/> 
                                        <input type="text" id="txtDescEstadoInspeccionADISD_VMA"  name="txtDescEstadoInspeccionADISD_VMA" readonly="" />
                                    </td>
                                </tr>
                                <tr >
                                    <td class="w20">(*)FECHA DE TOMA DE MUESTRA</td> 
                                    <td>
                                        <input type="text"  id="txtFechaTomaResultadosADISD_VMA"  name="txtFechaTomaResultadosADISD_VMA" class="tdCent textUpper" readonly /> 
                                    </td>
                                </tr>
                                <tr >
                                    <td class="w20">(*)HORA INSPECCI&Oacute;N</td> 
                                    <td>
                                        <input type="text"  id="txtHoraInspeccionADISD_VMA"  name="txtHoraInspeccionADISD_VMA" class="tdCent textUpper"/> &nbsp;HH:MM AM/PM
                                        <div align="left" class="lbFracaso " id="txtFormatoADISD_VMA"></div>
                                    </td>
                                </tr>
                                <tr >
                                    <td>(*)OPERADOR</td> 
                                    <td>
                                        <input type="hidden" id="txt_dni_operador_ADISD_VMA" name="txt_dni_operador_ADISD_VMA" value="${usuarioLogueadoDNI}" />
                                        <input type="text"  id="txt_nombres_apellidos_operador_ADISD_VMA"  name="txt_nombres_apellidos_operador_ADISD_VMA" disabled="disabled" value="${usuarioLogueado}"   size="39" class="autocomp" onkeydown="return permiteOnkeyDown(event, 'num');"/> 
                                    </td>
                                </tr>
                                <tr>                        
                                </tr>
                                <tr>
                                    <td>(*)CONEXI&Oacute;N </td>
                                    <td>
                                        <input type="text"  id="txtConexDesagueADISD_VMA"  name="txtConexDesagueADISD_VMA" size="5" class="tdCent textUpper" onkeydown="return permiteOnkeyDown(event, 'num');" value="${conexion}" />
                                        <input type="text"  id="txtConexDesagueDescADISD_VMA"  name="txtConexDesagueDescADISD_VMA" class="tdIzq textUpper" disabled="disabled"/>
                                    </td>                                
                                </tr>
                                <tr>
                                    <td>(*)MARCO TAPA</td>
                                    <td>
                                        <input type="text"  id="txt_marco_tapa_desague_SD_VMA"  name="txt_marco_tapa_desague_SD_VMA"  size="5"  class="tdCent" value="${marcoTapa}" />
                                        <input type="text"  id="txt_marco_tapa_desague_desc_SD_VMA"  name="txt_marco_tapa_desague_desc_SD_VMA" disabled="disabled"  />
                                    </td>                                
                                </tr>
                                <tr>
                                    <td>(*)MATERIAL DE LA CAJA</td>
                                    <td>
                                        <input type="text"  id="txt_material_desague_SD_VMA"  name="txt_material_desague_SD_VMA"  size="5"  class="tdCent" value="${material}" />
                                        <input type="text"  id="txt_material_desc_SD_VMA"  name="txt_material_desague_desc_SD_VMA" disabled="disabled" />
                                    </td>                                
                                </tr>
                                <tr>
                                    <td>(*)UBICACI&Oacute;N DE LA CAJA</td>
                                    <td>
                                        <input type="text"  id="txt_ubicacion_desague_SD_VMA"  name="txt_ubicacion_desague_SD_VMA" size="5" class="tdCent textUpper" value="${ubicacion}" />
                                        <input type="text"  id="txt_ubicacion_desc_SD_VMA"  name="txt_ubicacion_desague_desc_SD_VMA" disabled="disabled" />
                                    </td>                                
                                </tr>
                                <tr>
                                    <td>(*)ESTADO DE LA CAJA</td>
                                    <td>
                                        <input type="text"  id="txtEstadoCajaDesagueADISD_VMA"  name="txtEstadoCajaDesagueADISD_VMA" size="5" class="tdCent textUpper" value="${estadoCaja}"/> 
                                        <input type="text"  id="txtEstadoCajaDesagueDescADISD_VMA"  name="txtEstadoCajaDesagueDescADISD_VMA" disabled="disabled" /> 
                                    </td>                                
                                </tr>
                                <tr>
                                    <td>(*)TIPO DE CAJA</td>
                                    <td>
                                        <input type="text"  id="txt_tipo_caja_desague_SD_VMA"  name="txt_tipo_caja_desague_SD_VMA" size="5"  class="tdCent textUpper" value="${tipoCaja}" />
                                        <input type="text"  id="txt_tipo_caja_desc_desague_SD_VMA"  name="txt_tipo_caja_desague_SD_VMA" disabled="disabled"  />
                                    </td>
                                </tr>
                                <tr>
                                    <td>(*)TIPO DE TOMA DE MUESTRA</td>
                                    <td>
                                        <input type="text"  id="txt_tipo_toma_muestra_SD_VMA"  name="txt_tipo_toma_muestra_SD_VMA" size="5"  class="tdCent textUpper" value="${tipoTomaMuestra}" />
                                        <input type="text"  id="txt_tipo_toma_muestra_desc_desague_SD_VMA"  name="txt_tipo_toma_muestra_desc_desague_SD_VMA" disabled="disabled"  />
                                    </td>
                                </tr>
                                <tr>
                                    <td>(*)COSTO INS. INOPINADA</td>
                                    <td>                                    
                                        <input type="text" id="txtCostoInsInopinadaADISD_VMA"  name="txtCostoInsInopinadaADISD_VMA" class="tdCent textUpper" onkeydown="return permiteOnkeyDown(event, 'num');" />
                                    </td>
                                </tr>
                                <tr>
                                    <td class="w20">(*)FECHA DE COMUNICACIÓN RESULTADOS</td> 
                                    <td>
                                        <input type="text"  id="txtFechaComunicacionResultadoADISD_VMA"  name="txtFechaComunicacionResultadoADISD_VMA" class="tdCent textUpper" readonly /> 
                                    </td>
                                </tr>
                                <tr>
                                    <td colspan="2">
                                        <c:choose>
                                            <c:when test="${flagTrampaGrasa}">
                                                <input type="checkbox" id="chkTrampaGrasa_VMA" name="chkTrampaGrasa_VMA" checked="checked" /><label for="chkTrampaGrasa_VMA">POSEE TRAMPA GRASA</label>
                                            </c:when>
                                            <c:otherwise>
                                                <input type="checkbox" id="chkTrampaGrasa_VMA" name="chkTrampaGrasa_VMA"/><label for="chkTrampaGrasa_VMA">POSEE TRAMPA GRASA</label>
                                            </c:otherwise>                                
                                        </c:choose>
                                        <c:choose>
                                            <c:when test="${existePuntoMuestreo}">
                                                <input type="checkbox" id="chkPuntoMuestreoGrasa_VMA" name="chkPuntoMuestreoGrasa_VMA" checked="checked" /><label for="chkPuntoMuestreoGrasa_VMA">PUNTO DE MUESTREO</label>
                                            </c:when>
                                            <c:otherwise>
                                                <input type="checkbox" id="chkPuntoMuestreoGrasa_VMA" name="chkPuntoMuestreoGrasa_VMA"/><label for="chkPuntoMuestreoGrasa_VMA">PUNTO DE MUESTREO</label>
                                            </c:otherwise>                                
                                        </c:choose>
                                                <c:choose>
                                            <c:when test="${flagCandidatoCorte}">
                                                <input type="checkbox" id="chkCandidatoCorte_VMA" name="chkCandidatoCorte_VMA" checked="checked" /><label for="chkCandidatoCorte_VMA">CANDIDATO CORTE</label>
                                            </c:when>
                                            <c:otherwise>
                                                <input type="checkbox" id="chkCandidatoCorte_VMA" name="chkCandidatoCorte_VMA"/><label for="chkCandidatoCorte_VMA">CANDIDATO CORTE</label>
                                            </c:otherwise>                                
                                        </c:choose>
                                    </td>                        
                                </tr>
                            </tbody>
                        </table>
                    </form>
                </div>
                <div id="tabsDatosAnexoADI_Mac" align="center" >
                    <table class="w100">
                        <tr>
                            <td width="100%" colspan="7" align="left"><b>ANEXO 01</b><br/><hr /></td>
                        </tr> 
                    </table>
                    <table class="w30">
                        <tr width="50%">                        
                            <td class="w20 tdIzq">(*)AYG</td>
                            <td class="w20">
                                <input type="text"  id="txt_ayg_ADISD_VMA"  name="txt_ayg_ADISD_VMA" size="10"  maxlength="12" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/> 
                            </td>
                            <td class="w20 tdIzq">(*)DBO</td>
                            <td class="w20" >
                                <input type="text"  id="txt_dbo_ADISD_VMA"  name="txt_dbo_ADISD_VMA" size="10"   maxlength="12" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/> 
                            </td>
                            <td class="w20 tdIzq">(*)DQO</td>
                            <td class="w20">
                                <input type="text"  id="txt_dqo_ADISD_VMA"  name="txt_dqo_ADISD_VMA"  size="10"  maxlength="12" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/> 
                            </td>
                            <td class="w20 tdIzq">(*)SST</td>
                            <td class="w20">
                                <input type="text"  id="txt_sst_ADISD_VMA"  name="txt_sst_ADISD_VMA" size="10"   maxlength="12" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/> 
                            </td>
                        </tr>
                        <!--<tr>
                            <td class="w20 tdIzq">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)DBO</td> 
                            <td class="w20" >
                                <input type="text"  id="txt_dbo_ADISD_VMA"  name="txt_dbo_ADISD_VMA" size="10"   maxlength="12" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/> 
                            </td>
                        </tr>
                        <tr>
                            <td class="w20 tdIzq">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)DQO</td> 
                            <td class="w20">
                                <input type="text"  id="txt_dqo_ADISD_VMA"  name="txt_dqo_ADISD_VMA"  size="10"  maxlength="12" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/> 
                            </td>
                        </tr>
                        <tr>
                            <td class="w20 tdIzq">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)SST</td> 
                            <td class="w20">
                                <input type="text"  id="txt_sst_ADISD_VMA"  name="txt_sst_ADISD_VMA" size="10"   maxlength="12" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/> 
                            </td>
                        </tr>
                        -->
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
                                <td><input type="text"  id="txtAluminioADISD_VMA"  name="txtAluminioADISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                                <td>(*)ARSÉNICO</td> 
                                <td><input type="text"  id="txtArsenicoADISD_VMA"  name="txtArsenicoADISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                            </tr>
                            <tr>
                                <td>(*)BORO</td> 
                                <td><input type="text"  id="txtBoroADISD_VMA"  name="txtBoroADISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                                <td>(*)CADMIO</td> 
                                <td><input type="text"  id="txtCadmioADISD_VMA"  name="txtCadmioADISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                            </tr>
                            <tr>
                                <td>(*)CIANURO</td> 
                                <td><input type="text"  id="txtCianuroADISD_VMA"  name="txtCianuroADISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                                <td>(*)COBRE</td> 
                                <td><input type="text"  id="txtCobreADISD_VMA"  name="txtCobreADISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                            </tr>
                            <tr>
                                <td>(*)CROMO EXAVALENTE</td> 
                                <td><input type="text"  id="txtCromoExaADISD_VMA"  name="txtCromoExaADISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                                <td>(*)CROMO TOTAL</td> 
                                <td><input type="text"  id="txtCromoTotADISD_VMA"  name="txtCromoTotADISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                            </tr>
                            <tr>
                                <td>(*)MANGANESO</td> 
                                <td><input type="text"  id="txtManganesoADISD_VMA"  name="txtManganesoADISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                                <td>(*)MERCURIO</td> 
                                <td><input type="text"  id="txtMercurioADISD_VMA"  name="txtMercurioADISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                            </tr>
                            <tr>
                                <td>(*)NIQUEL</td> 
                                <td><input type="text"  id="txtNiquelADISD_VMA"  name="txtNiquelADISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                                <td>(*)PLOMO</td> 
                                <td><input type="text"  id="txtPlomoADISD_VMA"  name="txtPlomoADISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                            </tr>
                            <tr>
                                <td>(*)SULFATOS</td> 
                                <td><input type="text"  id="txtSulfatosADISD_VMA"  name="txtSulfatosADISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                                <td>(*)SULFUROS</td> 
                                <td><input type="text"  id="txtSulfurosADISD_VMA"  name="txtSulfurosADISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                            </tr>
                            <tr>
                                <td>(*)ZINC</td> 
                                <td><input type="text"  id="txtZincADISD_VMA"  name="txtZincADISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                                <td>(*)NITROGENO AMONIACAL</td> 
                                <td><input type="text"  id="txtNitrogenoAmoADISD_VMA"  name="txtNitrogenoAmoADISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                            </tr>
                            <tr>
                                <td>(*)PH</td> 
                                <td><input type="text"  id="txtPhADISD_VMA"  name="txtPhADISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                                <td>(*)SÓLIDOS SEDIMENTABLES</td> 
                                <td><input type="text"  id="txtSolidosSedADISD_VMA"  name="txtSolidosSedADISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>
                            </tr>
                            <tr>
                                <td>(*)TEMPERATURA</td> 
                                <td><input type="text"  id="txtTempADISD_VMA"  name="txtTempADISD_VMA" class="tdCent clCajasAne02" onkeydown="return permiteOnkeyDown(event, 'num');"/> </td>                            
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>
            <br/>
            <div >
                <button type="button" id="btnGuardarADISD_VMA" name="btnGuardarADISD_VMA" title="GUARDAR">GUARDAR</button>
                <button type="button" id="btnRegresarADISD_VMA" name="btnRegresarADISD_VMA" title="REGRESAR">REGRESAR</button>
                <!--<input type="hidden" id="idServicio" name="idServicio">
                <input type="hidden" id="txtIdFlujoADISD_VMA" name="txtIdFlujoADISD_VMA" value="${flowExecutionUrl}"/>-->
                <input type="hidden" id="txtIdInspeccionADISD_VMA" name="txtIdInspeccionADISD_VMA"/>
                <input type="hidden"  id="idFlujo_ADISD_VMA" name="idFlujo_ADISD_VMA" value="${flowExecutionUrl}"  />
            </div>
            <br>

        </div>
    </div>
</div>
<div id="dialog-ConfirmaGuardarADISD_VMA" ></div>
<div id="dialog-ConfirmaNuevoADISD_VMA" ></div>
<script type="text/javascript">
    inicia_adminDesagueIndustrialSuministro_ADISD_VMA(${listaDesagueIndustrial},${listaEstadoInspeccionDesagueIndustrial}, '${fechaActual.getFecha()}', ${listaSituacionAguaDatComp},${listaMarcoTapaAguaDatComp},${listaMaterialDesagueDatComp},${listaUbicacionCajaDesagueDatComp},${listaEstado},${listaTipoCaja},${estadoInspeccion},${listaTipoTomaMuestra});
    $(document).ready(function() {
        cargarValoresAutoComplete_ADISD();
    });
</script>
