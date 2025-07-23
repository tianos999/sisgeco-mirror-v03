<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<a name="inicio"></a>
<div id="div1PC">
    <form id="f1PC" action="ReporteContrast.htm" name="f1PC" method="post">
        <div class="toggler">
            <div id="effect" class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">ADMINISTRAR PRUEBA DE CONTRASTACI&Oacute;N</p>     
                <div >  
                    <hr><div id="id_msg_PC" class=" mensaje" ><span class="lbinfo">Los campos con asterisco(*) son obligatorios</span></div><hr>
                    <table width="100%" align="center" cellspacing="3">
                        <thead>
                            <tr><td class="w2"><td style="width: 18%"></td><td class="w35"></td><td class="w15"></td><td class="w30"></td></tr>
                        </thead>
                        <tbody>                        
                        <tr><td colspan="5" align="center">
                                <table  align="center" width="70%">
                                    <tr>
                                        <td width="100">Cod medidor</td>
                                        <td ><input type="text" id="idMePC"  class="txtLabel" name="idMePC" value="${idMe}" disabled /></td>
                                        <td></td>
                                        <td width="100">Suministro</td>
                                        <td><input  type="text" id="numInscripPC"  class="txtLabel " name="numInscripPC" value="${numInscri}" disabled /> </td>
                                    </tr>
                                    <tr>
                                        <td>Cliente</td>
                                        <td colspan="4"><input type="text" id="nomClientePC"  class="txtLabel " name="nomClientePC" value="${clMe}" disabled /> </td>
                                    </tr>
                                    <tr>

                                    </tr>
                                </table>
                            </td></tr>
                        <tr><td colspan="5" align="rigth">&nbsp;</td></tr>
                        <tr><td colspan="5" align="rigth"><b>DATOS DE LA PRUEBA DE CONTRASTACI&Oacute;N</b><hr></td></tr>
                        <tr><td colspan="5" align="rigth"><br /></td></tr>
                        <tr>
                            <td></td>
                            <td>NUM. MOVI</td>
                            <td  class="titulo1"><input type="text" id="numMovPC"  class="txtLabel" name="numMovPC" value="${idMedMov}" disabled /></td>

                            <td>NUM. PRUEBA</td>
                            <td><input type="text" id="numPrueba" class="txtLabel textUpper" name="numPrueba" value="${numPrueba}" disabled />
                                <input type="hidden" id="numPruebaC" name="numPruebaC" value="${numPrueba}" />
                            </td>
                        </tr>
                        <tr >
                            <td></td>
                            <td >(*)TIPO CONTRASTACI&Oacute;N</td>
                            <td class="textUpper">
                                <input type="text" id="txtIdTipoContPC" name="txtIdTipoContPC" size="5" class="tdCent" maxlength="3"  />
                                <input type="text" id="txtDescTipoContPC" name="txtDescTipoContPC" size="28"  readonly>
                            </td>
                            <td>(*)FECHA</td>
                            <td><input type="text" onkeypress="return false;"  id="txtFechaPC" name="txtFechaPC" value="${fecha}" readonly/><label id="lblfortxtfechapc" for="txtFechaPC"/></td>
                        </tr>
                        <tr >
                            <td></td>
                            <td>(*)OPERADOR</td>
                            <td class="textUpper">
                                <input type="text" id="txtIdOperadorPC" name="txtIdOperadorPC" size="5" class="tdCent" maxlength="10"  />
                                <input type="text" id="txtDescOperadorPC" name="txtDescOperadorPC" size="28"  readonly>
                            </td>
                            <td valign="top">(*)HORA INICIO</td>
                            <td><input  type="text" id="txtHoraInicioPC" name="txtHoraInicioPC" class="textUpper" value="${hora_inic}" >&nbsp;HH:MM AM/PM
                                <div align="left" class="lbFracaso " id="txtFormatoHI"></div>
                            </td>
                        </tr>
                        <tr >
                            <td></td>
                            <td>(*)VOLUMEN INICIO </td>
                            <td><input type="text" onkeypress="return permite(event, 'num');" size="6" id="txtVolInicioPC" name="txtVolInicioPC" value="${vol_inic}" maxlength="6" />&nbsp;m<sup>3</sup></td>
                            <td  valign="top">(*) HORA FIN</td>
                            <td><input  type="text" id="txtHoraFinPC" name="txtHoraFinPC" class="textUpper" value="${hora_fin}" >&nbsp;HH:MM AM/PM
                            </td>
                        </tr>
                        <tr>
                            <td></td>
                            <td>(*)VOLUMEN FIN </td>
                            <td><input type="text" id="txtVolFinPC" name="txtVolFinPC" value="${vol_fin}"  size="6"  onkeypress="return permite(event, 'num');" maxlength="6" />&nbsp;m<sup>3</sup></td>
                            <td colspan="2">
                                <div align="left" class="lbFracaso" id="txtFormatoHF" ></div>
                            </td>

                        </tr>
                        <tr>
                            <td colspan="6">&nbsp;&nbsp;&nbsp;&nbsp;<input class="titulo2"  type="checkbox" id="chkSegundaPrueba" name="chkSegundaPrueba"  disabled/><label  for="chkSegundaPrueba"><b>ES 2da PRUEBA DE  CONTRASTACI&Oacute;N</b></label>
                            </td>
                        </tr>
                        <tr>
                            <td></td>
                            <td>NORMA</td>
                            <td class="textUpper">
                                <input type="text" id="txtIdNormaCaudalContrastacionPC" name="txtIdNormaCaudalContrastacionPC" size="5" class="tdCent" maxlength="10"  />
                                <input type="text" id="txtDescNormaCaudalContrastacionPC" name="txtDescNormaCaudalContrastacionPC" size="28"  readonly>
                            </td>
                        </tr>
                        </tbody>
                    </table>
                    <br/>
                    <br/>
                    <table width="98%" align="center">
                        <tr><td colspan="10">  <div align="left"><b>RESULTADO DE LA PRUEBA DE CONTRASTACI&Oacute;N</b><hr /></div></td></tr>
                    </table>
                    <br/>
                    <table width="98%" align="center" class="textUpper">
                        <thead>
                            <tr class="titulo2">
                                <th>Caudal de ensayo(Q) </th>
                                <th>Valor del caudal (L/H)</th>
                                <th>Presión (bar)</th>
                                <th>Temp (C°)</th>
                                <th>Volumen patr&oacute;n(L) (1)</th>
                                <th>Lectura inicial (2)</th>
                                <th>Lectura final (3)</th>
                                <th>Diferencia (4)=(3)-(2)</th>
                                <th>Error relativo(5)</th>
                                <th>(+-)Error permisible</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td align="center"><label class="titulo2">Q<sub>permanente</sub></label></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtP1" name="txtP1" size="6" maxlength="7" value="${txtP1}"></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtP2" name="txtP2" size="6" maxlength="7" value="${txtP2}"></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtP3" name="txtP3" size="6" maxlength="4" value="${txtP3}"></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtP4" name="txtP4" size="6" maxlength="7" value="${txtP4}"></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtP5" name="txtP5" size="6" maxlength="7" value="${txtP5}"></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtP6" name="txtP6" size="6" maxlength="7" value="${txtP6}" disabled></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtP7" name="txtP7" size="6" maxlength="7" value="${txtP7}" disabled></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtP8" name="txtP8" size="6" maxlength="7" value="${txtP8}" disabled></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtP9" name="txtP9" size="6" maxlength="7" value="${txtP9}" disabled></td>
                            </tr>
                            <tr>
                                <td align="center"><label class="titulo2">Q<sub>transici&oacute;n</sub></label></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtT1" name="txtT1" size="6" maxlength="7" value="${txtT1}"></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtT2" name="txtT2" size="6" maxlength="7" value="${txtT2}"></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtT3" name="txtT3" size="6" maxlength="4" value="${txtT3}"></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtT4" name="txtT4" size="6" maxlength="7" value="${txtT4}"></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtT5" name="txtT5" size="6" maxlength="7" value="${txtT5}"></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtT6" name="txtT6" size="6" maxlength="7" value="${txtT6}" disabled></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtT7" name="txtT7" size="6" maxlength="7" value="${txtT7}" disabled></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtT8" name="txtT8" size="6" maxlength="7" value="${txtT8}" disabled></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtT9" name="txtT9" size="6" maxlength="7" value="${txtT9}" disabled></td>
                            </tr>
                            <tr>
                                <td align="center"><label class="titulo2">Q<sub>m&iacute;nimo</sub></label></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtM1" name="txtM1" size="6" maxlength="7" value=""></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtM2" name="txtM2" size="6" maxlength="7" value=""></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtM3" name="txtM3" size="6" maxlength="4" value=""></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtM4" name="txtM4" size="6" maxlength="7" value=""></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtM5" name="txtM5" size="6" maxlength="7" value=""></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtM6" name="txtM6" size="6" maxlength="7" value="${txtM6}"></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtM7" name="txtM7" size="6" maxlength="7" value="${txtM7}" disabled></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtM8" name="txtM8" size="6" maxlength="7" value="${txtM8}" disabled></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtM9" name="txtM9" size="6" maxlength="7" value="${txtM9}" disabled></td>
                            </tr>
                            <tr><!--<td colspan="4">Todos los campos son obligatorios</td>-->
                                <td colspan="10" align="right"><label class="lbinfo" id="msjCalcResPC"></label> <button type="button" id="btnCalcResPC" name="btnCalcResPC" title="CalCular Resultados de la Prueba" >CALCULAR RESULTADOS</button></td></tr>
                        </tbody>
                    </table>
                    <br/>
                    <table width="98%" align="center" border="0">
                        <tbody>
                            <tr><td colspan="5"><div align="left"><b>CONCLUSI&Oacute;N DE LA PRUEBA</b><hr /></div></td></tr>
                            <tr><td width="10"></td><td width="100"></td><td width="120"></td><td width="80"></td><td width="130"></td></tr>
                            <tr >
                                <td></td>
                                <td>RESULTADO </td>
                                <td>
                                    <input type="text" id="txtIdResultadoPC" name="txtIdResultadoPC" size="5" class="tdCent" maxlength="5"  />
                                    <input type="text" id="txtDescResultadoPC" name="txtDescResultadoPC" size="25"  readonly>
                                </td>
                                <td>MACRO </td>
                                <td>
                                    <input type="text" id="txtIdMacroPC" name="txtIdMacroPC" size="5" class="tdCent" maxlength="5"  />
                                    <input type="text" id="txtDescMacroPC" name="txtDescMacroPC" size="25"  readonly>
                                </td>
                            </tr>
                            <tr >
                                <td></td>
                                <td >(*)LUGAR DE CONTRASTACI&Oacute;N </td>
                                <td>
                                    <input type="text" id="txtIdLugarCtratcPC" name="txtIdLugarCtratcPC" size="5" class="tdCent" maxlength="5"  />
                                    <input type="text" id="txtDescLugarCtratcPC" name="txtDescLugarCtratcPC" size="25"  readonly> 
                                </td>

                                <td >OBSERVACIONES </td>
                                <td rowspan="4" valign="top"><textarea id="txtObs" name="txtObs" cols="40"  style="width: 90%;text-transform:uppercase" >${txtObs}</textarea></td>
                            </tr>
                            <tr>
                                <td></td>
                                <td>MAPRE </td>
                                <td>
                                    <input type="text" id="txtIdMaprePC" name="txtIdMaprePC" size="5" class="tdCent" maxlength="5"  />
                                    <input type="text" id="txtDescMaprePC" name="txtDescMaprePC" size="25"  readonly> 
                                </td>
                                <td colspan="2"></td>
                            </tr>
                            <tr>
                                <td></td>
                                <td colspan="4" align="left">
                                    <input class="titulo2"  type="checkbox" id="chkManipulado" name="chkManipulado" <c:if test="${flag_manipulado=='true'}">checked</c:if> /><label  for="chkManipulado"><b>MANIPULADO</b></label>
                                    </td>
                                </tr>                
                                <tr>
                                    <td align="right" colspan="5"></td>
                                </tr>
                            </tbody>
                        </table>
                        <br/>
                        <label id="msjReporteActaContrastacion"></label>
                        <br/>
                        <table border="0" align="center" width="100%">
                            <tbody>
                                <tr >
                                    <td class="tdCent">
                                    <security:authorize access="hasAnyAuthority('PERFIL_CM_REGPRUCON')">
                                        <button type="button" id="btnGuardarPC" name="btnGuardarPC" title="Guardar Prueba de Contrastación" >GUARDAR</button>
                                        <button type="button" id="btnEliminarPC" name="btnEliminarPC"  title="Eliminar Prueba de Contrastación" >ELIMINAR</button>
                                    </security:authorize>
                                    <button type="button" id="btnImprimirPC" name="btnImprimirPC"  title="Imprimir Acta de Contrastación" onclick="return generarActaContrastacionReporte();">IMPRIMIR</button>
                                    <button type="button" id="btnIrHistoricoCLienteMedidorPC" name="btnIrHistoricoCLienteMedidorPC"  title="Actualizaci&oacute;n Hist&oacute;rica de Medidores" >ADM. HIST. CLIENTE-MEDIDOR</button>
                                    <button type="button" id="btnCancelarPC" name="btnCancelarPC"  title="Regresar a Administrar Medidor" >REGRESAR</button>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>

    </form>
</div>
<input type="hidden" name="id_flujo_PC" id="id_flujo_PC" value="${flowExecutionUrl}" />
<input type="hidden" name="id_tipoMovi_PC" id="id_tipoMovi_PC" value="${tipMoviMeMov}"/>
<input id='idDiametroMedMov_PC' type="hidden" value="${idDiametroMedidor}" />
<div  id="dialog-GnrPruebaContr_GPC" title="Guardar Prueba de Contrastacón"></div>
<div  id="dialog-GnrPruebaContr_EPC" title="Eliminar Prueba de Contrastacón"></div>
<script type="text/javascript">
    inicia_cmed_pruebaContrastracion("${fecMovi}",'${fechaActual.getFecha()}');
    $(document).ready(function(){
        bloqueaContenedor($("#div1PC"));
        cargaListasVistaPruebaContrastacion(${listaTipoContrastacion},${listaLugarContrastacion},${listaOperador},${listaResultado},${listaMapre},${listaMacro},${listaNormaCaudalContrastacion});
        consultaErrorMedidorPruebaContrastacion_PC();
        ejecutarAccionChangeComponente("#txtFechaPC", function(){$("#txtHoraInicioPC").focus();});
        cargar_data_Prueba_Constrastacion(${MiPrueba});
        desbloqueaContenedor($("#div1PC"));
    });
</script>