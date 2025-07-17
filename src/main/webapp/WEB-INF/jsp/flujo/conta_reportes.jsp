<%-- 
    Document   : conta_reportes
    Created on : 18/09/2014, 08:31:51 AM
    Author     : jacostap
--%>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<div class="toggler">
    <form name="formREP_CONTA" method="post" id="formREP_CONTA">
        <div  id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Reportes Contabilidad</p>
            <div align="center" >
                <table id="list48REP_CONTA" ></table>
                <div id="plist48REP_CONTA"></div>
            </div>
            <p class="titulo1 ui-widget-header ui-corner-all">Par&aacute;metros del reporte</p> 
            <div id="msjREP_CONTA" class="mensaje"></div> 
            <p></p>
            <div class="w80">
                <div id="div_REP_CONTA_1"  class="divReporteConta tdIzq inLine w100">SUMINISTRO  : <input type="Text" id="txt_numInscripcionREP_CONTA"  name="txt_numInscripcionREP_CONTA" size="40" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" value="" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/></div>
                <div id="div_REP_CONTA_2"  class="divReporteConta tdDer inLine w100"><input type="checkbox" id="chkCriticada_REP_CONTA"  name="chkCriticada_REP_CONTA" value="0"  /><label for="chkCriticada_REP_CONTA">VER LECTURAS CRITICADAS</label></div><p>
                <div id="div_REP_CONTA_4"  class="divReporteConta tdIzq inLine">
                    <input type="radio" id="rbUserNormal_REP_CONTA"  checked name="rbREP_CONTA" value="false" /><label for="rbUserNormal_REP_CONTA">USUARIOS NORMALES</label>
                </div>&ensp;&ensp;&ensp;
                <div id="div_REP_CONTA_3"  class="divReporteConta tdDer inLine">
                    <input type="radio" id="rbUserMoroso_REP_CONTA"   name="rbREP_CONTA" value="true" /><label for="rbUserMoroso_REP_CONTA">USUARIOS MOROSOS</label>
                </div><p/>
                <input type="hidden" id="chkValorREP_CONTA" name="chkValorREP_CONTA" value=""/>
                <input type="hidden" id="rdbValorREP_CONTA" name="rdbValorREP_CONTA" value=""/><p>
                <div id="div_REP_CONTA_5"  class="divReporteConta tdIzq inLine">FECHA INICIO  :<input type="Text" id="txt_fechaInicioFac_CONTA"  name="txt_fechaInicioFac_CONTA" value=""  /></div>
                <div id="div_REP_CONTA_6"  class="divReporteConta tdDer inLine">FECHA FIN  :<input type="Text" id="txt_fechaFinFac_CONTA"  name="txt_fechaFinFac_CONTA" value=""  /></div><p/>
            </div>

            <div id="div_REP_CONTA_7" class="divReporteConta w90 tdIzq" >
                <table align="center" cellspacing="5">
                    <tr >
                        <td><!-- cambio divPD11 -->
                            <div id="div_Provincia_CONTA"  class="divReporteConta inLine">(*)PROVINCIA<br/>
                                <input type="text"  id="txtIdProvinciaREP_CONTA" name="txtIdProvinciaREP_CONTA" size="5" class="tdCent"/>
                                <input type="hidden"  id="txtIdProvinciaREP_CONTA_H" name="txtIdProvinciaREP_CONTA_H"/>
                                <input type="text"  id="txtDescProvinciaREP_CONTA" name="txtDescProvinciaREP_CONTA" size="15" readonly />
                            </div>   
                        </td>
                        <td ><!-- cambio divPD12 -->
                            <div id="div_Distrito_CONTA"  class="divReporteConta inLine">(*)DISTRITO<br/>
                                <input type="text"  id="txtIdDistritoREP_CONTA" name="txtIdDistritoREP_CONTA" size="5" class="tdCent"/>
                                <input type="hidden"  id="txtIdDistritoREP_CONTA_H" name="txtIdDistritoREP_CONTA_H"/>
                                <input type="text"  id="txtDescDistritoREP_CONTA" name="txtDescDistritoREP_CONTA" size="15"  readonly/>
                            </div>
                        </td>                        
                        <td>
                            <!-- cambio divPD13 -->
                            <div id="div_Ciclo_CONTA"  class="divReporteConta inLine">(*)CICLO<br/>
                                <input type="text"  id="txtIdCicloREP_CONTA" name="txtIdCicloREP_CONTA" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescCicloREP_CONTA" name="txtDescCicloREP_CONTA" size="15"  readonly/>
                            </div>
                        </td>
                    </tr>
                </table>
            </div>
            <p></p><!-- cambio divPD21 -->

            <div id="div_HC_REP_CONTA" class="divReporteConta  w90 tdCent">
                <table width="95%">
                    <tr><td> <strong>PERIODO INFERIOR&nbsp;&nbsp;&nbsp;</strong>
                            (*)MES
                            <input id="txt_id_mesInic_CONTA" type="text" name="txt_id_mesInic_CONTA" size="5" class="textUpper " />
                            <input id="txt_desc_mesInic_CONTA" type="text" name="txt_desc_mesInic_CONTA" class="w20 textUpper " readonly/>  
                            (*)AÑO
                            <input id="txt_id_anioInic_CONTA" type="text" name="txt_id_anioInic_CONTA" size="5"   class="textUpper " />
                            <input id="txt_desc_anioInic_CONTA" type="text" name="txt_desc_anioInic_CONTA" class="w20 textUpper " readonly/>
                        </td>
                    </tr>
                    <tr><td> <strong>PERIODO SUPERIOR&nbsp;&nbsp;</strong>
                            (*)MES
                            <input id="txt_id_mesFin_CONTA" type="text" name="txt_id_mesFin_CONTA" size="5"   class="textUpper " />
                            <input id="txt_desc_mesFin_CONTA" type="text" name="txt_desc_mesFin_CONTA" class="w20 textUpper " readonly/>  
                            (*)AÑO
                            <input id="txt_id_anioFin_CONTA" name="txt_id_anioFin_CONTA" type="text" size="5"   class=" textUpper " />
                            <input id="txt_desc_anioFin_CONTA" type="text" name="txt_desc_anioFin_CONTA" class="w20 textUpper " readonly />                                        
                        </td>
                    </tr>                        
                </table>
            </div>
            <div id="div_Grupo_CONTA" class="divReporteConta  w90 tdIzq">
                <table width="95%">
                    <tr><td>(*)GRUPO&nbsp;&nbsp;&nbsp;
                            <input id="txtIdGrupo_CONTA" name="txtIdGrupo_CONTA" size="5" class="textUpper " >
                            <input id="txtDescGrupo_CONTA" name="txtDescGrupo_CONTA" class="w20 textUpper " readonly>                                        
                        </td>
                    </tr>                                           
                </table>
            </div>
            <div id="div_Rep_Periodo_CONTA" class="divReporteConta  w90 tdIzq">
                <table width="95%">
                    <tr>
                        <td class="w50"><input type="checkbox" id="chkRangoPeriodo_CONTA" name="chkRangoPeriodo_CONTA">
                            <label for="chkRangoPeriodo_CONTA">POR PERIODO</label>                            
                        </td> 
                    </tr>
                    <tr>
                        <td class="w50"><input type="checkbox" id="chkRangoPeriodos_CONTA" name="chkRangoPeriodos_CONTA">
                            <label for="chkRangoPeriodos_CONTA">POR RANGO DE PERIODO</label>                            
                        </td>
                    </tr>
                    <tr> <td>&nbsp;</td></tr>
                    <tr>
                        <td class="w50">
                            <div id="divPeriodoLectura_CONTA" class="divReporteConta inLine">
                                <div class="ocul"><strong>INICIO</strong></div><br/>
                                (*)MES 
                                <input id="txt_id_mesPeriodoIni_CONTA" name="txt_id_mesPeriodoIni_CONTA"  size="5"  class="textUpper " >
                                <input id="txt_desc_mesPeriodoIni_CONTA" name="txt_desc_mesPeriodoIni_CONTA" class="w20 textUpper " readonly>  
                                (*)AÑO
                                <input id="txt_id_anioPeriodoIni_CONTA" name="txt_id_anioPeriodoIni_CONTA"  size="5"  class="textUpper " >
                                <input id="txt_desc_anioPeriodoIni_CONTA" name="txt_desc_anioPeriodoIni_CONTA" class="w20 textUpper " readonly>    
                            </div>
                        </td> 
                        <td class="w50">                           
                            <div id="divPeriodoRangoLectura_CONTA" class="divReporteConta inLine">
                                <div class="ocul"><strong>FIN</strong></div><br/>
                                (*)MES
                                <input id="txt_id_mesPeriodoFin_CONTA" name="txt_id_mesPeriodoFin_CONTA"  size="5" class="textUpper " >
                                <input id="txt_desc_mesPeriodoFin_CONTA" name="txt_desc_mesPeriodoFin_CONTA" class="w20 textUpper " readonly>  
                                (*)AÑO
                                <input id="txt_id_anioPeriodoFin_CONTA" name="txt_id_anioPeriodoFin_CONTA"  size="5"  class="textUpper " >
                                <input id="txt_desc_anioPeriodoFin_CONTA" name="txt_desc_anioPeriodoFin_CONTA" class="w20 textUpper " readonly>  
                            </div>
                        </td>
                    </tr>

                </table>
            </div>
            <div id="div_Sector_Ruta_CONTA_7" class="divReporteConta w90 tdIzq" >
                <table class="w70 tdCent" align="center">
                    <tr><td class="w40 tdDer"><!-- cambio divPD14 -->
                            <div id="div_Sector_CONTA"  class="divReporteConta inLine">(*)SECTOR
                                <input type="text"  id="txtIdSectorREP_CONTA" name="txtIdSectorREP_CONTA" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescSectorREP_CONTA" name="txtDescSectorREP_CONTA" class="w55 textUpper "  readonly/>
                            </div>
                        </td>
                        <td class="w40 tdDer"><!-- cambio divPD15 -->
                            <div id="div_Ruta_CONTA"  class="divReporteConta inLine">(*)RUTA
                                <input type="text"  id="txtIdRutaREP_CONTA" name="txtIdRutaREP_CONTA" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescRutaREP_CONTA" name="txtDescRutaREP_CONTA" class="w55 textUpper "  readonly/>
                            </div>
                        </td>
                    </tr>                        
                </table>
            </div>
            <div id="div_Mes_Ano_CONTA" class="divReporteConta  w90 tdIzq">
                <table class="w70" align="center">
                    <tr>
                        <td class="w40 tdDer">
                                (*)MES
                                <input type="text" id="txt_id_mesREP_CONTA" name="txt_id_mesREP_CONTA" size="5" class="textUpper tdCent" />
                                <input type="text" id="txt_desc_mesREP_CONTA" name="txt_desc_mesREP_CONTA"  class="w55 textUpper " readonly/>  
                        </td>
                        <td class="w40 tdDer">
                            (*)AÑO
                            <input type="text" id="txt_id_anioREP_CONTA" name="txt_id_anioREP_CONTA" size="5" class="textUpper tdCent" />
                            <input type="text" id="txt_desc_anioREP_CONTA" name="txt_desc_anioREP_CONTA" class="w55 textUpper " readonly/>                                        
                        </td>
                    </tr>
                </table>
            </div>
            <p></p>
            <div  id="div_OtrosFiltrosREP_CONTA"  class="divReporteConta w90 tdCent" >
                <div  class="inLine w90" ><div class="inLineBlock w90 tdIzq"><b>SUMINISTROS FILTRADOS POR :</b><br /><hr /></div>
                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                </div>
                <p></p>
                <div class="inLine">
                    <div class="inLineBlock tdIzq w20">(*)TIPO DE FACTURACI&Oacute;N</div>
                    <input type="text"  id="txtIdOrigenConsumoREP_CONTA" name="txtIdOrigenConsumoREP_CONTA" size="5" class="tdCent"/>
                    <input type="text"  id="txtDescOrigenConsumoREP_CONTA" name="txtDescOrigenConsumoREP_CONTA" readonly />
                </div>
            </div>
            <div  id="div_TipoDocumentoPagoREP_CONTA"  class="divReporteConta w90 tdCent" >
                <div class="inLine">
                    <div class="inLineBlock tdIzq w20">(*)TIPO DOCUMENTO</div>
                    <input type="text"  id="txtIdDocumentoPagoREP_CONTA" name="txtIdDocumentoPagoREP_CONTA" size="5" class="tdCent"/>
                    <input type="text"  id="txtDescDocumentoPagoREP_CONTA" name="txtDescDocumentoPagoREP_CONTA" readonly />
                </div>
                <p></p>
            </div>
            
            <div  id="div_DocumentoBuscarREP_CONTA"  class="divReporteConta w90 tdCent" >
                <div class="inLine">
                    <div class="inLineBlock tdIzq w20">(*)RECIBO</div>
                    <input id="txtSerieReciboREP_CONTA" name="txtSerieReciboREP_CONTA" type="text" size="5" maxlength="4" class="tdCent textUpper cl_recibREP_CONTA" onkeydown="return permiteOnkeyDown(event,'num_car');" placeholder="Serie"/>
                    <input id="txtNumeroReciboREP_CONTA" name="txtNumeroReciboREP_CONTA" type="text" size="11" maxlength="8" class="tdCent cl_reciboREP_CONTA" onkeydown="return permiteOnkeyDown(event,'num');" placeholder="N&uacute;mero Recibo"/>
                    <input id="txtVerReciboREP_CONTA" name="txtVerReciboREP_CONTA" type="text" size="7" maxlength="2" class="tdCent cl_reciboREP_CONTA"  onkeydown="return permiteOnkeyDown(event,'num');" placeholder="Verificaci&oacute;n"/>
                </div>
                <p></p>
            </div>
            
            <div  id="div_TipoMomentoAsientosContablesREP_CONTA"  class="divReporteConta w90 tdCent" >
                <div class="inLine">
                    <div class="inLineBlock tdIzq w20">(*)MOMENTO</div>
                    <input type="text"  id="txtIdMomentoAsientoContableREP_CONTA" name="txtIdMomentoAsientoContableREP_CONTA" size="5" class="tdCent"/>
                    <input type="text"  id="txtDescMomentoAsientoContableREP_CONTA" name="txtDescMomentoAsientoContableREP_CONTA" readonly />
                </div>
                <p></p>
            </div>
            
            <div  id="div_TipoMovimientoAsientosContablesREP_CONTA"  class="divReporteConta w90 tdCent" >
                <div class="inLine">
                    <div class="inLineBlock tdIzq w20">(*)MOVIMIENTO</div>
                    <input type="text"  id="txtIdMovimientoAsientoContableREP_CONTA" name="txtIdMovimientoAsientoContableREP_CONTA" size="5" class="tdCent"/>
                    <input type="text"  id="txtDescMovimientoAsientoContableREP_CONTA" name="txtDescMovimientoAsientoContableREP_CONTA" readonly />
                </div>
            </div>
            <div id="divLocalidadRepConta" class="divReporteConta w90 tdCent">
                <table class="w90" align="center">
                    <tr>
                        <td class="w90">
                            <div class="w45 inLine" >
                                <label>LOCALIDAD</label>
                            </div>
                            <div class="w55 inLine">
                                <input type="text"  id="txtIdLocalidadRepConta" name="txtIdLocalidadRepConta" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescLocalidadRepConta" name="txtDescLocalidadRepConta" readonly />
                            </div>
                        </td>
                    </tr>    
                </table>
            </div>
            <br />
            <div id="div_Fechas_Rep_Conta"  class="divReporteConta w90 tdCent">
                    <table class="w90" align="center">
                        <tr>
                            <td class="w30">
                                <div class="w45 inLine">
                                    <label for="txt_fechaInicioRep_Conta">DESDE</label>    
                                </div>
                                <div class="w55 inLine">
                                    <input type="Text" id="txt_fechaInicioRep_Conta" size="23"  class="tdCent" name="txt_fechaInicioRep_Conta" readonly placeholder="dd/mm/yyyy" />  
                                </div>
                            </td>
                            <td class="w30">
                                <div class="w45 inLine">
                                    <label for="txt_fechaFinRep_Conta">HASTA</label>   
                                </div>
                                <div class="w55 inLine">
                                    <input type="Text" id="txt_fechaFinRep_Conta" size="23"   class="tdCent" name="txt_fechaFinRep_Conta" readonly placeholder="dd/mm/yyyy"/>
                                </div>
                            </td> 
                        </tr>
                    </table>
                </div>
            <br/>
            <div id="div_Rep_ExportarExcel_REP_CONTA" class="divReporteConta">
                <input type="checkbox" id="chkExcelRep_CONTA" name="chkExcelRep_CONTA" value="0" class="tdMid"/><label for="chkExcelRep_CONTA" class="tdMid">Exportar en Excel</label>
            </div>
            <div id="div_Rep_SoloConSuministro_REP_CONTA" class="divReporteConta">
                <input type="checkbox" id="chkSuministroRep_CONTA" name="chkSuministroRep_CONTA" value="0" class="tdMid"/><label for="chkSuministroRep_CONTA" class="tdMid">Solo usuarios con Suministro</label>
                <input type="hidden" id="chkConSuministroREP_CONTA" name="chkConSuministroREP_CONTA" value="false"/>
            </div>
            <div id="div_Rep_ExportarCSV_REP_CONTA" class="divReporteConta">
                <input type="checkbox" id="chkCSVRep_CONTA" name="chkCSVRep_CONTA" value="0" class="tdMid"/><label for="chkCSVRep_CONTA" class="tdMid">Exportar en CSV(Comprimido)</label>
            </div>
            <br/>
            <div class="tdDer w85">
                <button type="button" id="btnGenerarREP_CONTA" class="tdDer" name="btnGenerarREP_CONTA"  >Generar Reporte</button>
            </div>
        </div>
    </form>
</div>

<script type="text/javascript">    
    var listaProvincias = ${listaProvincias};
    var usuarioProvincia = ${usuarioProvincia};
    var usuarioDistrito = ${usuarioDistrito};
    $(document).ready(function() {
        var mydataReportesCONTA = [
            <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_REPORTE_01')">
            {
                id:"1",
                invdate:"Resumen Asientos Contables por Periodo - Momento",
                name:"<input type=radio id=b1REP_CONTA name=bREP_CONTA value='1'  onclick='habilitarREP_CONTA()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_REPORTE_02')">
            {
                id:"2",
                invdate:"Asiento Contable por Tipo Documento",
                name:"<input type=radio id=b2REP_CONTA name=bREP_CONTA value='2'  onclick='habilitarREP_CONTA()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_REPORTE_03')">
            {
                id:"3",
                invdate:"Resumen de Facturaci\xF3n Pensiones Empresa por periodo",
                name:"<input type=radio id=b3REP_CONTA name=bREP_CONTA value='3'  onclick='habilitarREP_CONTA()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_REPORTE_04')">
            {
                id:"4",
                invdate:"TICKETS DE DEP&Oacute;SITO QUE TIENEN M&Aacute;S DE UN VOUCHER",
                name:"<input type=radio id=b4REP_CONTA name=bREP_CONTA value='4'  onclick='habilitarREP_CONTA()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_REPORTE_05')">
            {
                id:"5",
                invdate:"RECAUDACI&Oacute;N DIARIA EN FORMATO CSV (COMPRIMIDO)",
                name:"<input type=radio id=b5REP_CONTA name=bREP_CONTA value='5'  onclick='habilitarREP_CONTA()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_REPORTE_06')">
            {
                id:"6",
                invdate:"TRANSFERENCIAS DETRACCIONES Y/O RETENCIONES",
                name:"<input type=radio id=b6REP_CONTA name=bREP_CONTA value='6'  onclick='habilitarREP_CONTA()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_REPORTE_07')">
            {
                id:"7",
                invdate:"COMPROBANTES DE PAGO ELECTR&Oacute;NICOS POR PAGAR",
                name:"<input type=radio id=b7REP_CONTA name=bREP_CONTA value='7'  onclick='habilitarREP_CONTA()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_REPORTE_08')">
            {
                id:"8",
                invdate:"DEP\xD3SITOS COMERCIALES VOUCHERS TARJETAS (VISA/MASTERCARD/OTROS)",
                name:"<input type=radio id=b8REP_CONTA name=bREP_CONTA value='8'  onclick='habilitarREP_CONTA()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_REPORTE_08')">
            {
                id:"9",
                invdate:"MOVIMIENTOS DE CONCEPTOS DEL MES",
                name:"<input type=radio id=b9REP_CONTA name=bREP_CONTA value='9'  onclick='habilitarREP_CONTA()'/>"
            }
            </security:authorize>
        ];
        after_ready_conta_reportes(${listaAnio},${listaMes},${fechaActual.getFecha()},${listaTipoConsumo},${listaTipoMomentoAsientosContables},${listaTipoDocumentoPago},${listaTipoMovimientoAsientoContable},mydataReportesCONTA,${listaLocalidad});
    });
    inicializar_conta_reportes();
</script>
