<%-- 
    Document   : cmed_pruebaContrastacionMasivo
    Created on : Dec 11, 2013, 8:53:59 AM
    Author     : christian
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<a name="inicio"></a>
<div id="divPadrePCM_CM">
    <form id="f1PCM_CM" name="f1PCM_CM">
        <div class="toggler">
            <div id="effect" class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR PRUEBAS DE CONTRASTACI&Oacute;N MASIVO</p>     
                <div>
                    <table class="w100" cellspacing="3">
                        <tr>
                            <td class="tdCent">C&Oacute;DIGO DEL MEDIDOR &nbsp;
                                <input type="text" id="txtCodMedidorPCM_CM" title="INGRESAR C&Oacute:DIGO DE MEDIDOR" name="txtCodMedidorPCM_CM" onkeydown="return permiteOnkeyDown(event,'num_car_guion');" maxlength="20" size="40" class="tdCent"/>
                                <button type="button" id="btnBuscarPCM_CM" name="btnBuscarPCM_CM"  title="BUSCAR MEDIDOR" >BUSCAR</button>
<!--                                <button type="button" id="btnBusqAvanzadaPCM_CM"  name="btnBusqAvanzadaPCM_CM" title="IR A BUSQUEDA AVANZADA">B&Uacute;SQUEDA AVANZADA</button></td>-->
                        </tr>
                    </table>
                </div>
                <div >  
                    <hr/><div id="id_msg_PCM_CM" class=" mensaje" ><span class="lbinfo">INGRESE C&Oacute;DIGO MEDIDOR. LA CANTIDAD M&Iacute;NIMA DE D&Iacute;GITOS DEL C&Oacute;DIGO DEL MEDIDOR ES 4</span></div><hr/>
                    <table  align="center" class="w85">
                        <thead>
                            <tr><td class="w20"></td><td class="w20"></td><td class="w20"></td><td class="w40"></td></tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td >CODIGO MEDIDOR</td>
                                <td ><input type="text" id="idMePCM_CM"  class="txtLabel" name="idMePCM_CM" disabled /></td>
                                <td >SUMINISTRO / TITULAR</td>
                                <td><input  type="text" id="numInscripPCM_CM"  class="txtLabel " name="numInscripPCM_CM" disabled /> </td>
                            </tr>
                            <tr>
                                <td>ESTADO DEL MEDIDOR</td>
                                <td><input  type="text" id="estadoMedidorPCM_CM"  class="txtLabel " name="estadoMedidorPCM_CM" disabled /> </td>
                                <td>DIRECCI&Oacute;N</td>
                                <td ><input type="text" id="direccionMedidorPCM_CM"  class="txtLabel " name="direccionMedidorPCM_CM" disabled /> </td>
                            </tr>
                            <tr>
                                <td>N&deg; MOVIMIENTOS</td>
                                <td><input  type="text" id="numMovimientosPCM_CM"  class="txtLabel " name="numMovimientosPCM_CM" disabled /> </td>
                                <td>N&deg; PRUEBAS</td>
                                <td><input  type="text" id="numPruebasPCM_CM"  class="txtLabel " name="numPruebasPCM_CM" disabled /> </td>
                            </tr>
                        </tbody>                        
                    </table>
                    <table width="100%" align="center" cellspacing="3">
                        <thead>
                            <tr><td class="w2"><td style="width: 18%"></td><td class="w35"></td><td class="w15"></td><td class="w30"></td></tr>
                        </thead>
                        <tbody>                        
                        <tr><td colspan="5" align="rigth">&nbsp;</td></tr>
                        <tr><td colspan="5" align="rigth"><b>DATOS DEL &Uacute;LTIMO MOVIMIENTO</b><hr></td></tr>
                        <tr>
                            <td></td>
                            <td>NUM. MOVIMIENTO</td>
                            <td  class="titulo1"><input type="text" id="numUltMovPCM_CM"  class="txtLabel" name="numUltMovPCM_CM" disabled /></td>
                            <td>MOTIVO</td>
                            <td  class="titulo1"><input type="text" id="motivoUltMovPCM_CM"  class="txtLabel" name="motivoUltMovPCM_CM" disabled /></td>
                        </tr>
                        <tr>
                            <td></td>
                            <td>TIPO MOVIMIENTO</td>
                            <td  class="titulo1"><input type="text" id="tipoUltMovPCM_CM"  class="txtLabel" name="tipoUltMovPCM_CM" disabled /></td>
                            <td>PROYECTO</td>
                            <td  class="titulo1"><input type="text" id="proyectoUltMovPCM_CM"  class="txtLabel" name="proyectoUltMovPCM_CM" disabled /></td>
                        </tr>
                        <tr>
                            <td></td>
                            <td>FECHA MOVIMIENTO</td>
                            <td  class="titulo1"><input type="text" id="fecUltMovPCM_CM"  class="txtLabel" name="fecUltMovPCM_CM" disabled /></td>
                            <td>DESCARTADO</td>
                            <td  class="titulo1"><input type="checkbox" id="descartadoUltMovPCM_CM"  name="descartadoUltMovPCM_CM" disabled /></td>
                        </tr>
                        <tr><td colspan="5" align="rigth">&nbsp;</td></tr>
                        <tr><td colspan="5" align="rigth"><b>DATOS DE LA PRUEBA DE CONTRASTACI&Oacute;N</b><hr></td></tr>
                        <tr>
                            <td></td>
                            <td>NUM. MOVIMIENTO</td>
                            <td  class="titulo1"><input type="text" id="numMovPCM_CM"  class="txtLabel" name="numMovPCM_CM" disabled /></td>
                            <td>NUM. PRUEBA</td>
                            <td><input type="text" id="numPruebaPCM_CM" class="txtLabel textUpper" name="numPruebaPCM_CM" disabled />
                            </td>
                        </tr>
                        <tr >
                            <td></td>
                            <td >(*)TIPO CONTRASTACI&Oacute;N</td>
                            <td class="textUpper">
                                <input type="text" id="txtIdTipoContPCM_CM" name="txtIdTipoContPCM_CM" size="5" class="tdCent" maxlength="3"  />
                                <input type="text" id="txtDescTipoContPCM_CM" name="txtDescTipoContPCM_CM" size="28"  readonly />
                            </td>
                            <td>(*)FECHA</td>
                            <td><input type="text" onkeypress="return false;"  id="txtFechaPCM_CM" name="txtFechaPCM_CM" value="${fecha}" readonly/><label id="lblfortxtfechaPCM_CM" for="txtFechaPCM_CM"/></td>
                        </tr>
                        <tr >
                            <td></td>
                            <td>(*)OPERADOR</td>
                            <td class="textUpper">
                                <input type="text" id="txtIdOperadorPCM_CM" name="txtIdOperadorPCM_CM" size="5" class="tdCent" maxlength="10"  />
                                <input type="text" id="txtDescOperadorPCM_CM" name="txtDescOperadorPCM_CM" size="28"  readonly />
                            </td>
                            <td valign="top">(*)HORA INICIO</td>
                            <td><input  type="text" id="txtHoraInicioPCM_CM" name="txtHoraInicioPCM_CM" class="textUpper" value="${hora_inic}" >&nbsp;HH:MM AM/PM
                                <div align="left" class="lbFracaso " id="txtFormatoHI"></div>
                            </td>
                        </tr>
                        <tr >
                            <td></td>
                            <td>(*)VOLUMEN INICIO </td>
                            <td><input type="text" onkeypress="return permite(event, 'num');" size="6" id="txtVolInicioPCM_CM" name="txtVolInicioPCM_CM" value="${vol_inic}" maxlength="6" />&nbsp;m<sup>3</sup></td>
                            <td  valign="top">(*) HORA FIN</td>
                            <td><input  type="text" id="txtHoraFinPCM_CM" name="txtHoraFinPCM_CM" class="textUpper" value="${hora_fin}" />&nbsp;HH:MM AM/PM
                            </td>
                        </tr>
                        <tr>
                            <td></td>
                            <td>(*)VOLUMEN FIN </td>
                            <td><input type="text" id="txtVolFinPCM_CM" name="txtVolFinPCM_CM" value="${vol_fin}"  size="6"  onkeypress="return permite(event, 'num');" maxlength="6" />&nbsp;m<sup>3</sup></td>
                            <td colspan="2">
                                <div align="left" class="lbFracaso" id="txtFormatoHF" ></div>
                            </td>

                        </tr>
                        <tr>
                            <td colspan="6">&nbsp;&nbsp;&nbsp;&nbsp;<input class="titulo2"  type="checkbox" id="chkSegundaPruebaPCM_CM" name="chkSegundaPruebaPCM_CM"  disabled/><label  for="chkSegundaPruebaPCM_CM"><b>ES 2da PRUEBA DE  CONTRASTACI&Oacute;N</b></label>
                            </td>
                        </tr>
                        <tr>
                            <td></td>
                            <td>NORMA</td>
                            <td class="textUpper">
                                <input type="text" id="txtIdNormaCaudalContrastacionPCM_CM" name="txtIdNormaCaudalContrastacionPCM_CM" size="5" class="tdCent" maxlength="10"  />
                                <input type="text" id="txtDescNormaCaudalContrastacionPCM_CM" name="txtDescNormaCaudalContrastacionPCM_CM" size="28"  readonly>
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
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtP1PCM_CM" name="txtP1PCM_CM" size="6" maxlength="7" /></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtP2PCM_CM" name="txtP2PCM_CM" size="6" maxlength="7" /></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtP3PCM_CM" name="txtP3PCM_CM" size="6" maxlength="4" /></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtP4PCM_CM" name="txtP4PCM_CM" size="6" maxlength="7" /></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtP5PCM_CM" name="txtP5PCM_CM" size="6" maxlength="7" /></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtP6PCM_CM" name="txtP6PCM_CM" size="6" maxlength="7"  disabled/></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtP7PCM_CM" name="txtP7PCM_CM" size="6" maxlength="7"  disabled/></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtP8PCM_CM" name="txtP8PCM_CM" size="6" maxlength="7"  disabled/></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtP9PCM_CM" name="txtP9PCM_CM" size="6" maxlength="7"  disabled/></td>
                            </tr>
                            <tr>
                                <td align="center"><label class="titulo2">Q<sub>transici&oacute;n</sub></label></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtT1PCM_CM" name="txtT1PCM_CM" size="6" maxlength="7" /></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtT2PCM_CM" name="txtT2PCM_CM" size="6" maxlength="7" /></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtT3PCM_CM" name="txtT3PCM_CM" size="6" maxlength="4" /></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtT4PCM_CM" name="txtT4PCM_CM" size="6" maxlength="7" /></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtT5PCM_CM" name="txtT5PCM_CM" size="6" maxlength="7" /></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtT6PCM_CM" name="txtT6PCM_CM" size="6" maxlength="7" disabled/></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtT7PCM_CM" name="txtT7PCM_CM" size="6" maxlength="7" disabled/></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtT8PCM_CM" name="txtT8PCM_CM" size="6" maxlength="7" disabled/></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtT9PCM_CM" name="txtT9PCM_CM" size="6" maxlength="7" disabled /></td>
                            </tr>
                            <tr>
                                <td align="center"><label class="titulo2">Q<sub>m&iacute;nimo</sub></label></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtM1PCM_CM" name="txtM1PCM_CM" size="6" maxlength="7"  /></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtM2PCM_CM" name="txtM2PCM_CM" size="6" maxlength="7" /></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtM3PCM_CM" name="txtM3PCM_CM" size="6" maxlength="4" /></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtM4PCM_CM" name="txtM4PCM_CM" size="6" maxlength="7" /></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtM5PCM_CM" name="txtM5PCM_CM" size="6" maxlength="7" /></td>
                                <td><input type="text" class="txt12 txtpcob" onkeypress="return permite(event, 'num');"  id="txtM6PCM_CM" name="txtM6PCM_CM" size="6" maxlength="7" /></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtM7PCM_CM" name="txtM7PCM_CM" size="6" maxlength="7" disabled /></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtM8PCM_CM" name="txtM8PCM_CM" size="6" maxlength="7" disabled /></td>
                                <td><input type="text" class="txt12 txtpcobd" onkeypress="return permite(event, 'num');"  id="txtM9PCM_CM" name="txtM9PCM_CM" size="6" maxlength="7" disabled /></td>
                            </tr>
                            <tr><!--<td colspan="4">Todos los campos son obligatorios</td>-->
                                <td colspan="10" align="right"><label class="lbinfo" id="msjCalcResPCM_CM"></label> <button type="button" id="btnCalcResPCM_CM" name="btnCalcResPCM_CM" title="CalCular Resultados de la Prueba" >CALCULAR RESULTADOS</button></td></tr>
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
                                    <input type="text" id="txtIdResultadoPCM_CM" name="txtIdResultadoPCM_CM" size="5" class="tdCent" maxlength="5"  />
                                    <input type="text" id="txtDescResultadoPCM_CM" name="txtDescResultadoPCM_CM" size="25"  readonly />
                                </td>
                                <td>MACRO </td>
                                <td>
                                    <input type="text" id="txtIdMacroPCM_CM" name="txtIdMacroPCM_CM" size="5" class="tdCent" maxlength="5"  />
                                    <input type="text" id="txtDescMacroPCM_CM" name="txtDescMacroPCM_CM" size="25"  readonly />
                                </td>
                            </tr>
                            <tr >
                                <td></td>
                                <td >(*)LUGAR DE CONTRASTACI&Oacute;N </td>
                                <td>
                                    <input type="text" id="txtIdLugarCtratcPCM_CM" name="txtIdLugarCtratcPCM_CM" size="5" class="tdCent" maxlength="5"  />
                                    <input type="text" id="txtDescLugarCtratcPCM_CM" name="txtDescLugarCtratcPCM_CM" size="25"  readonly /> 
                                </td>

                                <td >OBSERVACIONES </td>
                                <td rowspan="4" valign="top"><textarea id="txtObsPCM_CM" name="txtObsPCM_CM" cols="40"  style="width: 90%;text-transform:uppercase" ></textarea></td>
                            </tr>
                            <tr>
                                <td></td>
                                <td>MAPRE </td>
                                <td>
                                    <input type="text" id="txtIdMaprePCM_CM" name="txtIdMaprePCM_CM" size="5" class="tdCent" maxlength="5"  />
                                    <input type="text" id="txtDescMaprePCM_CM" name="txtDescMaprePCM_CM" size="25"  readonly> 
                                </td>
                                <td colspan="2"></td>
                            </tr>
                            <tr>
                                <td></td>
                                <td colspan="4" align="left">
                                    <input class="titulo2"  type="checkbox" id="chkManipuladoPCM_CM" name="chkManipulado" <c:if test="${flag_manipulado=='true'}">checked</c:if> /><label  for="chkManipuladoPCM_CM"><b>MANIPULADO</b></label>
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
                                        <button type="button" id="btnGuardarPCM_CM" name="btnGuardarPCM_CM" title="Guardar Prueba de Contrastaci&oacute;n" >GUARDAR</button>
                                        <button type="button" id="btnImprimirPCM_CM" name="btnImprimirPCM_CM"  title="Imprimir Acta de Contrastaci&oacute;n" >IMPRIMIR</button>
                                        <button type="button" id="btnCancelarPCM_CM" name="btnCancelarPCM_CM"  title="Cerrar Prueba Contrastaci&oacute;n Masivo" >CERRAR</button>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>

    </form>
</div>
<input type="hidden" name="id_flujo_PCM_CM" id="id_flujo_PCM_CM" value="${flowExecutionUrl}" /><!--
<input type="hidden" name="id_tipoMovi_PCM_CM" id="id_tipoMovi_PCM_CM" value="${tipMoviMeMov}"/>
--><input id='idDiametroMedMov_PCM_CM' type="hidden" />
<div  id="dialog-GnrPruebaContr_GPCM_CM" title="Guardar Prueba de Contrastacón"></div>
<div id="dialog-cerrar_GPCM_CM"></div>
<script type="text/javascript">
    inicia_cmed_pruebaContrastacionMasivo('${fechaActual.getFecha()}');
    $(document).ready(function(){
        bloqueaContenedor($("#div1PCM_CM"));
        cargaListasVistaPruebaContrastacionMasiva(${listaTipoContrastacion},${listaLugarContrastacion},${listaOperador},${listaResultado},${listaMapre},${listaMacro},${listaNormaCaudalContrastacion});
//        ejecutarAccionChangeComponente("#txtFechaPCM_CM", function(){$("#txtHoraInicioPCM_CM").focus();});
        $("#txtCodMedidorPCM_CM").focus();
    });
</script>