<%-- 
    Document   : med_generarInformeAtipicoMedicion.jsp
    Created on : 13/02/2019, 03:12:05 PM
    Author     : LuisGabriel
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreGIOCA_Med">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR IDENTIFICACI&Oacute;N E INVESTIGACI&Oacute;N DE CONSUMO AT&Iacute;PICO</p>
            <div>
                SUMINISTRO
                <input type="text" id="txtNumInscripcionGIOCA_Med" name="txtNumInscripcionGIOCA_Med" size="15" maxlength="12" onkeydown=" return permiteOnkeyDown(event, 'num')" class="tdCent" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                &nbsp;&nbsp;&nbsp;
                PER&Iacute;ODO 
                <input type="text" id="txtIdMesGIOCA_Med" name="txtIdMesGIOCA_Med" size="3" maxlength="5" class="tdCent" />
                <input type="hidden" id="hddDescMesGIOCA_Med" name="hddDescMesGIOCA_Med" size="3" maxlength="5" class="tdCent" />
                <input type="text" id="txtIdAnioGIOCA_Med" name="txtIdAnioGIOCA_Med" size="8" class="tdCent" />
                <input type="hidden" id="hddDescAnioGIOCA_Med" name="hddDescAnioGIOCA_Med" size="8" class="tdCent" />
                &nbsp;&nbsp;&nbsp;
                <button id="btnConsultarGIOCA_Med">BUSCAR</button>
            </div>
            <br/>
            <hr/>
            <div id="mensajeGIOCA_Med" class="mensaje">
                <span class="lbinfo">INGRESE SUMINISTRO Y PER&Iacute;ODO</span>
            </div>
            <hr/>
            <br/>
            <br/>
            <div id="tabsIdentificacionConsumoGIOCA_Med" class="h380px w95" >
                <ul>
                    <li><a id="tMesFacturadoGIOCA_Med" href="#tabsdivMesFacturadoGIOCA_Med">MES AT&Iacute;PICO</a></li>
                    <li><a id="tHistoricoConsumosGIOCA_Med" href="#tabsdivHitoricoConsumosGIOCA_Med">HIST. CONSUMOS</a></li>
                    <li><a id="tMasInformacionGIOCA_Med" href="#tabsdivMasInformacionGIOCA_Med">MAS INFORMACI&Oacute;N</a></li>
                </ul>
                <div id="tabsdivMesFacturadoGIOCA_Med" class="w95 tdIzq">
                    <c:import url="med_generarInformeAtipicoMedicionMesFacturado.jsp"/>
                </div>
                <div id="tabsdivHitoricoConsumosGIOCA_Med" class="w95 tdIzq">
                    <c:import url="med_generarInformeAtipicoMedicionHistConsumos.jsp"/>
                </div>
                <div id="tabsdivMasInformacionGIOCA_Med" class="w95 tdIzq">
                    <c:import url="med_generarInformeAtipicoMedicionMasInformacion.jsp"/>
                </div>
                <hr class="w95"/>
                <br />
                <table>
                    <tr align="left">
                        <td><strong>OBSERVACIONES EN LA IDENTIFICACI&Oacute;N DE CONSUMO</strong></td>
                    </tr>    
                    <tr>
                        <td><textarea cols="128" rows="1" id="txtObservacionesGIAM_Med" class="textUpper" ></textarea></td>
                    </tr>
                </table> 
            </div>
            <br />
            <div class="tdIzq w92 ui-widget-content ui-corner-all" style="padding: 15px;">
                <table>
                    <caption style="width: 98%;"><div align="left" id="lblTituloIGIAMMF_Med"> <b>INVESTIGACI&Oacute;N</b></div><hr></caption>
                    <thead class="w95">
                    <th class="w30"></th>
                    <th class="w15"></th>
                    <th class="w40"></th>
                    </thead>
                    <tbody>
                        <tr>
                            <td>FECHA DETERMINACI&Oacute;N CONSUMO AT&Iacute;PICO</td>
                            <td><input type="text" class="w60" id="txtFechaDeterminacionCA_GIAM_Med" class="tdCent" readonly /></td>
                            <td>LECTURA (m3)&nbsp;&nbsp;&nbsp;<input type="text" class="w50 txtLabel" id="lblLecturaInicialCriticadaGIAM_Med" /></td>
                        </tr>
                        <tr>
                            <td>FECHA VERIFICACI&Oacute;N CONSUMO AT&Iacute;PICO</td>
                            <td><input type="text" class="w60" id="txtFechaVerificacionCA_GIAM_Med" class="tdCent" /></td>
                            <td>LECTURA (m3)&nbsp;&nbsp;&nbsp;<input type="text" id="txtLecturaFinalLevantadaModificadaGIAM_Med" onkeydown=" return permiteOnkeyDown(event, 'num')"/>
                                <input type="hidden" id="txtFechaVerificacionCAMostrada_GIAM_Med"/>
                                <input type="hidden" id="txtLecturaFinalLevantadaGIAM_Med"/>
                            </td>
                        </tr>
                        <tr>
                            <td>CONCLUSI&Oacute;N</td>
                            <td colspan="2">
                                <input type="text" size="3" id="txtIdTipoConclusionCA_GIAM_Med" class="tdCent"/> <input type="text" id="txtDescTipoConclusionCA_GIAM_Med" size="50" readonly />
                                <input type="hidden" id="hddFlagAtipicaCA_GIAM_Med"/>
                            </td>
                        </tr>
<!--                        <tr>
                            <td></td>
                            <td colspan="2" ><input type="text" class="txtLabel lblBold" id="lblMensajeConsumoAtipicoGIAM_Med" disabled /></td>
                        </tr>-->
                        <tr>
                            <td>¿CONSUMO AT&Iacute;PICO?</td>
                            <td colspan="2">
                                 <input type="checkbox" id="chkHabilitadoGIAM_Med" onclick="evaluarCHKHabilitadoGIAM_Med()" >
                                <label id="idHabilitadoGIAM_Med" for="chkHabilitadoGIAM_Med"></label>
                            </td>
                        </tr>
                    </tbody>
                </table>
                <br />
            </div>
            <br/>
            <button id="btnRecargarGIOCA_Med">NUEVO</button>
            <button id="btnRegistrarGIOCA_Med">GUARDAR</button>
            <button id="btnImprimirGIOCA_Med">IMPRIMIR</button>
            <input type="hidden" id="idFlujoGIOCA_Med" value="${flowExecutionUrl}">
            <input type="hidden" id="hddIdAreaGIOCA_Med" name="hddIdAreaGIOCA_Med" value="${idArea}" />
            <input type="hidden" id="txtHIdCorrInformeGIOCA_Med" name="txtHIdCorrInformeGIOCA_Med" />
            <input type="hidden" id="txtHflagTuvoMesProcedimientoValidoGIOCA_Med" name="txtHflagTuvoMesProcedimientoValidoGIOCA_Med" />
            <input type="hidden" id="txtHmesProcedimientoValidoGIOCA_Med" name="txtHmesProcedimientoValidoGIOCA_Med" />

        </div>
    </div>
</div>
<div id="dialog-registrarGIOCA_Med">
</div>
<div id="dialog-nuevoGIOCA_Med">
</div>
<script type="text/javascript">
    var fechaActualGIAM_Med;
    $(document).ready(function () {
        fechaActualGIAM_Med = '${fechaActual.getFecha()}';
        var listas = {
            listaMes: JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}'),
            listaTipoConclusion: ${listaTipoConclusion}

        };
        inicializar_med_informeAtipicoMedicion(listas);
    });
</script>
