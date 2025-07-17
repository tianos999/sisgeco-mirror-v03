<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<c:set var="esNuevo" value="${unidadUso.unidadUso eq null}"></c:set>

    <div id="miDivUnidadUso">
        <div class="toggler">
            <div id="effect" class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">ADMINISTRAR UNIDADES DE USO</p>
                <div class="w95">
                    <hr>
                    <div id="mensajeAUUD_Cat" class="mensaje" >
                        <span class="lbinfo">UNIDAD DE USO CARGADA</span>
                    </div>
                    <hr>
                    <br/>
                    <div class="tdCent"> 
                        N&ordm; UNIDAD DE USO &nbsp;&nbsp;&nbsp;&nbsp;
                        <input type="text" class="txtLabel w10" id="lblnumUnidAUUD" name="lblnumUnidAUUD" value="<c:out default="POR GENERAR" value="${numUnidad}"></c:out>" disabled/>                    

                        SUMINISTRO&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                        <input type="text" class="txtLabel w10" id="lblnumSumiAUUD" name="lblnumSumiAUUD" value="${numInscripcion}" disabled/><br/>
                </div>

                <c:if test="${not esNuevo and unidadUso.listaUnidadesUsoSuministro.size() > 1}">
                    <br/>
                    <div>                    
                        <input type="radio" id="chkOpGuardarAUUD_Cat" name="chkOpAUUD_Cat" checked/>
                        <label for="chkOpGuardarAUUD_Cat">Guardar</label>
                        <input type="radio" id="chkOpDarBajaAUUD_Cat" name="chkOpAUUD_Cat" />
                        <label for="chkOpDarBajaAUUD_Cat">Dar de Baja</label>
                    </div>
                </c:if>

                <br/>
                <div>
                    <div class="tdIzq"><b>DATOS DE LA UNIDAD DE USO</b></div>
                    <hr>
                    <table>
                        <thead>
                            <tr>
                                <th class="w95"></th>
                                <th class="w5"></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr >
                                <td class="tdTop" id="tdDatosAUUD_Cat">
                                    <table class="w100" cellspacing="5">
                                        <thead>
                                            <tr>
                                                <th class="w25"></th>
                                                <th class="w75"></th>                                
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <tr>
                                                <td>(*)CONSUMO </td>
                                                <td>
                                                    <input type="text"  id="txtIdConsumoAUUD_Cat" name="txtIdConsumoAUUD_Cat"  maxlength="3"  class="rstUniUsoRUF_Cat w15 tdCent" value="${unidadUso.unidadUso.idTipoConsumoT}" onkeydown="return permiteOnkeyDown(event, 'num_car');" />
                                                    <input type="text"  id="txtDescConsumoAUUD_Cat" name="txtDescConsumoAUUD_Cat"  class="rstUniUsoRUF_Cat w55" value="${unidadUso.unidadUso.descTipoConsumoT}" readonly />
                                                </td>
                                            </tr>
                                            <tr>
                                                <td>(*)CATEGOR&Iacute;A </td>
                                                <td>
                                                    <input type="text"   id="txtIdCategoriaAUUD_Cat" name="txtIdCategoriaAUUD_Cat"  class="rstUniUsoRUF_Cat tdCent w15" value="${unidadUso.unidadUso.idCategoria}" maxlength="3"  onkeydown="return permiteOnkeyDown(event, 'num_car');" />
                                                    <input type="text"  id="txtDescCategoriaAUUD_Cat" name="txtDescCategoriaAUUD_Cat" class="rstUniUsoRUF_Cat w55" value="${unidadUso.unidadUso.descCategoria}" readonly />
                                                </td>
                                            </tr>                        
                                            <tr>
                                                <td>(*)N&deg; HABITANTES </td>
                                                <td>
                                                    <input type="text" id="txtNumHabitantesAUUD_Cat" name="txtNumHabitantesAUUD_Cat" maxlength="4" size="5" value="${unidadUso.unidadUso.numHabitantes}"  onkeydown="return permiteOnkeyDown(event, 'num');" class="rstUniUsoRUF_Cat w15 tdCent"  />
                                                </td>
                                            </tr>
                                            <tr>
                                                <td>(*)PRORRATEO </td>
                                                <td>
                                                    <input type="text" id="txtProrrateoAUUD_Cat" name="txtProrrateoAUUD_Cat" maxlength="6" size="5" value="${unidadUso.nuevoProrrateo}" onkeydown="return permiteOnkeyDown(event, 'num');" class="rstUniUsoRUF_Cat w15 tdCent" />&nbsp; %                                    
                                                </td>
                                            </tr>
                                            <tr>
                                                <td class="tdTop" id="tdCIUUAUUD_Cat">TIPO DE CIIU</td>
                                                <td class="tdTop">
                                                    <input type="text" id="txtIdCiiuAUUD_Cat" name="txtIdCiiuAUUD_Cat" value="${unidadUso.unidadUso.idCiiuT}"  maxlength="8" class="rstUniUsoRUF_Cat tdCent w15" onkeydown="return permiteOnkeyDown(event, 'num_car');" />
                                                    <textarea cols="40" rows="2" id="txtDescCiiuAUUD_Cat" name="txtDescCiiuAUUD_Cat" class="txtciiuRF_Cat2A" readonly>${unidadUso.unidadUso.descCiiuT}</textarea>
                                                </td>
                                            </tr>
<!--                                            <h1>${unidadUso.unidadUso.flagTemporal}</hi>-->
                                            <c:if test="${flagTemporal=='true'}">
                                                <tr>
                                                    <td>
                                                        <input type="checkbox" id="chkUnidUsoTemAUUD_Cat" name="chkUnidUsoTemAUUD_Cat" checked/>
                                                        <label for="chkUnidUsoTemUURS_Cat" style="font-size: 9px ; text-align: justify">TEMPORAL</label>&nbsp;&nbsp;
                                                    </td>
                                                    <td>
                                                        <label id="lblUniUsoAUUD_Cat">DURACION</label>&nbsp;&nbsp;
                                                        <input type="text" id="txtDurTemUniUsoAUUD_Cat" name="txtDurTemUniUsoAUUD_Cat" value="${duracion}"size="6" class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                        &nbsp;Meses.
                                                    </td>
                                                </tr>
                                            </c:if>
                                        </tbody>
                                    </table>
                                </td>
                                <td class="tdTop" id="tdTablaAUUD_Cat">
                                    <div id="divTablaAUUD_Cat">                                        
                                        <table id="tabla_prorrateoAUUD_Cat" align="center">
                                            <thead>
                                                <tr>
                                                    <th>numUnidadUso</th>
                                                    <th>numUnidadUsoC</th>
                                                    <th>descCategoria</th>
                                                    <th>prorrateo</th>
                                                </tr>
                                            </thead>
                                            <tbody>
                                                <c:if test="${esNuevo}">                                                                
                                                    <tr>
                                                        <td>000</td>
                                                        <td>Por Generar</td>
                                                        <td>Por Generar</td>
                                                        <td>0</td>
                                                    </tr>
                                                </c:if> 
                                                <c:forEach items="${unidadUso.listaUnidadesUsoSuministro}" var="uu">            
                                                    <tr>                                                                               
                                                        <td>${uu.numUnidadUso}</td>
                                                        <td>${uu.numUnidadUso}</td>
                                                        <td>${uu.descCategoria}</td>
                                                        <td>${uu.prorrateo}</td>
                                                    </tr>                                                            
                                                </c:forEach>                                                
                                            </tbody>
                                        </table>
                                    </div>
                                    <div id="ptabla_prorrateoAUUD_Cat"></div>
                                    <div class="tdDer">
                                        <input type="checkbox" id="chkAutomaticoAUUD_Cat"/> 
                                        <label for="chkAutomaticoAUUD_Cat">Autom&aacute;tico</label>
                                        &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                        Suma de Prorrateos:
                                        <label id="lblSumaProrrateosAUUD_Cat" style="font-weight: bold;">100</label>&nbsp;%
                                    </div> 
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>
                <br/>
                <div id="divDatosResponsableAUUD_Cat">
                    <div class="tdIzq"><b>DATOS DEL RESPONSABLE</b></div>
                    <hr>
                    <table class="100" align="center" cellspacing="5">
                        <thead>
                            <tr><th class="w20"></th><th class="w25"></th><th class="w10"></th><th class="w25"></th><th class="w20"></th></tr>               
                        </thead>
                        <tr>
                            <td>(*)TIPO DOC.</td>
                            <td>
                                <input type="text"  id="txtIdTipoDocumAUUD_Cat" name="txtIdTipoDocumAUUD_Cat"  <c:if test="${(unidadUso.unidadUso != null)}"> value="${unidadUso.unidadUso.tbClientePK.idTipoDocumentoT}" disabled </c:if> maxlength="3" class="rstUniUsoRUF_Cat w25 tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car');" />
                                <input type="text"  id="txtDescTipoDocumAUUD_Cat" name="txtDescTipoDocumAUUD_Cat" value="${unidadUso.unidadUso.descTipoDocumentoT}"  readonly  class="rstUniUsoRUF_Cat w65"/>
                            </td>
                            <td>(*)NUM.DOC.</td>
                            <td>
                                <input type="text"  id="txtIdClienteAUUD_Cat" name="txtIdClienteAUUD_Cat" <c:if test="${(unidadUso.unidadUso != null)}"> value="${unidadUso.unidadUso.tbClientePK.idCliente}" disabled </c:if>  maxlength="12" class="rstUniUsoRUF_Cat w95 tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" placeholder="B&Uacute;SQ. AVANZ. CON F3"/>
                                </td>
                                <td>
                                    <button type="button" id="btn_NuevoCliente_AUUD_Cat" name="btn_NuevoCliente_AUUD_Cat"  >NUEVO CLIENTE</button>
                                    <button type="button" id="btn_buscarCliente_AUUD_Cat" name="btn_buscarCliente_AUUD_Cat" >BUSCAR CLIENTE</button>
                                </td>
                            </tr>
                            <tr>
                                <td>(*)NOMBRE COMPLETO</td>
                                <td colspan="4">
                                    <input type="text"  id="txtNombreClienteAUUD_Cat" name="txtNombreClienteAUUD_Cat"  value="${unidadUso.unidadUso.nombreCompletoCliente}" disabled  class="rstUniUsoRUF_Cat w95"/>
                            </td>
                        </tr> 
                    </table>
                </div>
                <br>
                <div id="divDatosNegocioAUUD_Cat">
                    <div class="tdIzq"><b>DATOS DEL NEGOCIO</b></div>
                    <hr>
                    <table class="100" align="center" cellspacing="5">
                        <thead>
                            <tr><th class="w20"></th><th class="w25"></th><th class="w10"></th><th class="w25"></th><th class="w20"></th></tr>       
                        </thead>
                        <tr>
                            <td>(*)NOMBRE COMERCIAL</td>
                            <td colspan="4">
                                <input type="text" id="txtNombreComercialAUUD_Cat" name="txtNombreComercialAUUD_Cat"  value="${unidadUso.unidadUso.nombreComercial}" class="textUpper rstUniUsoRUF_Cat w95"/>
                            </td>
                        </tr> 
                        <tr>
                            <td>(*)TIPO NEGOCIO</td>
                            <td>
                                <input type="text"  id="txtIdTipoNegocioAUUD_Cat" name="txtIdTipoNegocioAUUD_Cat" value="${unidadUso.unidadUso.idTipoNegocioT}" maxlength="3" class="rstUniUsoRUF_Cat w25 tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car');" />
                                <input type="text"  id="txtDescTipoNegocioAUUD_Cat" name="txtDescTipoNegocioAUUD_Cat" value="${unidadUso.unidadUso.descTipoNegocioT}"  readonly  class="rstUniUsoRUF_Cat w65"/>
                            </td>
                            <td>RUC</td>
                            <td>
                                <input type="text"  id="txtRucAUUD_Cat" maxlength="11" name="txtRucAUUD_Cat"  value="${unidadUso.unidadUso.rucNegocio}" class="rstUniUsoRUF_Cat w95" onkeydown="return permiteOnkeyDown(event, 'num');" />
                            </td>
                        </tr>

                    </table>
                </div>
                <br/>
                <div align="center"> 
                    <security:authorize access="hasAuthority('PERFIL_CAT_REGUNI')">
                        <br/><button type="button" id="btn_Guardar_AUUD_Cat" name="btn_Guardar_AUUD_Cat" >GUARDAR</button>
                        <c:if test="${not esNuevo and unidadUso.listaUnidadesUsoSuministro.size() > 1}">
                            <button type="button" id="btn_DarBaja_AUUD_Cat" name="btn_DarBaja_AUUD_Cat"  >DAR DE BAJA</button>
                        </c:if>
                    </security:authorize>
                    <button type="button" id="btn_Regresar_AUUD_Cat" name="btn_Regresar_AUUD_Cat" >REGRESAR</button>
                </div>
            </div>
        </div>
        <input type="hidden"  id="idFlujo_AUUD_Cat" name="idFlujo_AUUD_Cat" value="${flowExecutionUrl}"  />     
        <input  type="hidden" id="hdn_num_inscripcion_AUUD_Cat" name="hdn_num_inscripcion_AUUD_Cat" value="${numInscripcion}" />
        <input  type="hidden" id="hdn_num_unidad_AUUD_Cat" name="hdn_num_unidad_AUUD_Cat" value="${num_unidad}" />
        <input  type="hidden" id="hdn_id_provincia_AUUD_Cat" name="hdn_id_provincia_AUUD_Cat" value="${idProvincia}" />
        <input  type="hidden" id="hdn_id_distrito_AUUD_Cat" name="hdn_id_distrito_AUUD_Cat" value="${idDistrito}" />
        <input  type="hidden" id="hdn_isManual_AUUD_Cat" name="hdn_isManual_AUUD_Cat" value="${isManual}" />
        <input  type="hidden" id="hdn_cantidadUnidadUso_AUUD_Cat" name="hdn_cantidadUnidadUso_AUUD_Cat" value="${cantidadUnidadUso}" />
    </div>
</div>
<div id="dialog-ConfirmaGuardarUnidadU_AUUD_Cat">
</div>
<div id="dialog-ConfirmaDarBajaUnidadU_AUUD_Cat">    
</div>
<div id="dialog-ConfirmaCambioTipoConsumoUnidadU_AUUD_Cat">    
</div>

<script type="text/javascript">
    $(document).ready(function () {
        var esNuevo = ${esNuevo};
        var tipoConsumoT = (esNuevo === true) ? '${tipoConsumoT}' : "";
        iniciar_cat_adminUnidadUsoDetalle(esNuevo, ${listaTipoConsumo}, ${listaTipoDocumento}, ${listaCategorias}, ${tipoSuministroT},${listaTipoNegocio},${listaTipoConsumoUU}, tipoConsumoT);
    });
</script>

