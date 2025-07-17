<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<div class="toggler">
    <form name="formREP_FAC" method="post" id="formREP_FAC">
        <div  id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Reportes del Sistema de Facturaci&oacute;n</p>
            <div align="center" >
                <table id="list48REP_FAC" ></table>
                <div id="plist48REP_FAC"></div>
            </div>
            <p class="titulo1 ui-widget-header ui-corner-all">Par&aacute;metros del reporte</p> 
            <div id="msjREP_FAC" class="mensaje"></div> 
            <p></p>
            <div class="w80">
                <div id="div_REP_FAC_1"  class="divReporteFac tdIzq inLine w100">SUMINISTRO  : <input type="Text" id="txt_numInscripcionREP_FAC"  name="txt_numInscripcionREP_FAC" size="40" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" value="" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/></div>
                <div id="div_REP_FAC_2"  class="divReporteFac tdDer inLine w100"><input type="checkbox" id="chkCriticada_REP_FAC"  name="chkCriticada_REP_FAC" value="0"  /><label for="chkCriticada_REP_FAC">VER LECTURAS CRITICADAS</label></div><p>
                <div id="div_REP_FAC_4"  class="divReporteFac tdIzq inLine">
                    <input type="radio" id="rbUserNormal_REP_FAC"  checked name="rbREP_FAC" value="false" /><label for="rbUserNormal_REP_FAC">USUARIOS NORMALES</label>
                </div>&ensp;&ensp;&ensp;
                <div id="div_REP_FAC_3"  class="divReporteFac tdDer inLine">
                    <input type="radio" id="rbUserMoroso_REP_FAC"   name="rbREP_FAC" value="true" /><label for="rbUserMoroso_REP_FAC">USUARIOS MOROSOS</label>
                </div><p/>
                <input type="hidden" id="chkValorREP_FAC" name="chkValorREP_FAC" value=""/>
                <input type="hidden" id="rdbValorREP_FAC" name="rdbValorREP_FAC" value=""/><p>
                <div id="div_REP_FAC_5"  class="divReporteFac tdIzq inLine">FECHA INICIO  :&nbsp;<input type="Text" id="txt_fechaInicioFac_FAC"  name="txt_fechaInicioFac_FAC" value=""  /></div>
                <div id="div_REP_FAC_6"  class="divReporteFac tdDer inLine">FECHA FIN  :&nbsp;<input type="Text" id="txt_fechaFinFac_FAC"  name="txt_fechaFinFac_FAC" value=""  /></div><p/>
            </div>
            
            <div id="div_REP_FAC_7" class="divReporteFac w90 tdIzq" >
                <table align="center" cellspacing="5">
                    <tr >
                        <td><!-- cambio divPD11 -->
                            <div id="div_Provincia_FAC"  class="divReporteFac inLine">(*)PROVINCIA<br/>
                                <input type="text"  id="txtIdProvinciaREP_FAC" name="txtIdProvinciaREP_FAC" size="5" class="tdCent"/>
                                <input type="hidden"  id="txtIdProvinciaREP_FAC_H" name="txtIdProvinciaREP_FAC_H"/>
                                <input type="text"  id="txtDescProvinciaREP_FAC" name="txtDescProvinciaREP_FAC" size="15" readonly />
                            </div>   
                        </td>
                        <td ><!-- cambio divPD12 -->
                            <div id="div_Distrito_FAC"  class="divReporteFac inLine">(*)DISTRITO<br/>
                                <input type="text"  id="txtIdDistritoREP_FAC" name="txtIdDistritoREP_FAC" size="5" class="tdCent"/>
                                <input type="hidden"  id="txtIdDistritoREP_FAC_H" name="txtIdDistritoREP_FAC_H"/>
                                <input type="text"  id="txtDescDistritoREP_FAC" name="txtDescDistritoREP_FAC" size="15"  readonly/>
                            </div>
                        </td>                        
                        <td>
                            <!-- cambio divPD13 -->
                            <div id="div_Ciclo_FAC"  class="divReporteFac inLine">(*)CICLO<br/>
                                <input type="text"  id="txtIdCicloREP_FAC" name="txtIdCicloREP_FAC" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescCicloREP_FAC" name="txtDescCicloREP_FAC" size="15"  readonly/>
                            </div>
                        </td>
                    </tr>
                </table>
            </div>
            <p></p><!-- cambio divPD21 -->
            <div class="w90">
                <div id="div_REP_FAC_fecha_inicial"  class="divReporteFac tdIzq inLine">(*) DESDE :&nbsp;&nbsp;<input type="text" id="txt_fechaInicioRep_Fac"  name="txt_fechaInicioRep_Fac" value=""  /></div>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                <div id="div_REP_FAC_fecha_final"  class="divReporteFac tdDer inLine">(*) HASTA :&nbsp;&nbsp;<input type="text" id="txt_fechaFinRep_Fac"  name="txt_fechaFinRep_Fac" value=""  /></div>
            </div>

            <div id="div_HC_REP_FAC" class="divReporteFac  w90 tdCent">
                <table width="95%">
                    <tr><td> <strong>PERIODO INFERIOR&nbsp;&nbsp;&nbsp;</strong>
                            (*)MES
                            <input id="txt_id_mesInic_FAC" type="text" name="txt_id_mesInic_FAC" size="5" class="textUpper " />
                            <input id="txt_desc_mesInic_FAC" type="text" name="txt_desc_mesInic_FAC" class="w20 textUpper " readonly/>  
                            (*)AÑO
                            <input id="txt_id_anioInic_FAC" type="text" name="txt_id_anioInic_FAC" size="5"   class="textUpper " />
                            <input id="txt_desc_anioInic_FAC" type="text" name="txt_desc_anioInic_FAC" class="w20 textUpper " readonly/>
                        </td>
                    </tr>
                    <tr><td> <strong>PERIODO SUPERIOR&nbsp;&nbsp;</strong>
                            (*)MES
                            <input id="txt_id_mesFin_FAC" type="text" name="txt_id_mesFin_FAC" size="5"   class="textUpper " />
                            <input id="txt_desc_mesFin_FAC" type="text" name="txt_desc_mesFin_FAC" class="w20 textUpper " readonly/>  
                            (*)AÑO
                            <input id="txt_id_anioFin_FAC" name="txt_id_anioFin_FAC" type="text" size="5"   class=" textUpper " />
                            <input id="txt_desc_anioFin_FAC" type="text" name="txt_desc_anioFin_FAC" class="w20 textUpper " readonly />                                        
                        </td>
                    </tr>                        
                </table>
            </div>
            <div id="div_Grupo_FAC" class="divReporteFac  w90 tdIzq">
                <table width="95%">
                    <tr><td>(*)GRUPO&nbsp;&nbsp;&nbsp;
                            <input id="txtIdGrupo_FAC" name="txtIdGrupo_FAC" size="5" class="textUpper " >
                            <input id="txtDescGrupo_FAC" name="txtDescGrupo_FAC" class="w20 textUpper " readonly>                                        
                        </td>
                    </tr>                                           
                </table>
            </div>
            <div id="div_Rep_Periodo_FAC" class="divReporteFac  w90 tdIzq">
                <table width="95%">
                    <tr>
                        <td class="w50"><input type="checkbox" id="chkRangoPeriodo_FAC" name="chkRangoPeriodo_FAC">
                            <label for="chkRangoPeriodo_FAC">POR PERIODO</label>                            
                        </td> 
                    </tr>
                    <tr>
                        <td class="w50"><input type="checkbox" id="chkRangoPeriodos_FAC" name="chkRangoPeriodos_FAC">
                            <label for="chkRangoPeriodos_FAC">POR RANGO DE PERIODO</label>                            
                        </td>
                    </tr>
                    <tr> <td>&nbsp;</td></tr>
                    <tr>
                        <td class="w50">
                            <div id="divPeriodoLectura_FAC" class="divReporteFac inLine">
                                <div class="ocul"><strong>INICIO</strong></div><br/>
                                (*)MES 
                                <input id="txt_id_mesPeriodoIni_FAC" name="txt_id_mesPeriodoIni_FAC"  size="5"  class="textUpper " >
                                <input id="txt_desc_mesPeriodoIni_FAC" name="txt_desc_mesPeriodoIni_FAC" class="w20 textUpper " readonly>  
                                (*)AÑO
                                <input id="txt_id_anioPeriodoIni_FAC" name="txt_id_anioPeriodoIni_FAC"  size="5"  class="textUpper " >
                                <input id="txt_desc_anioPeriodoIni_FAC" name="txt_desc_anioPeriodoIni_FAC" class="w20 textUpper " readonly>    
                            </div>
                        </td> 
                        <td class="w50">                           
                            <div id="divPeriodoRangoLectura_FAC" class="divReporteFac inLine">
                                <div class="ocul"><strong>FIN</strong></div><br/>
                                (*)MES
                                <input id="txt_id_mesPeriodoFin_FAC" name="txt_id_mesPeriodoFin_FAC"  size="5" class="textUpper " >
                                <input id="txt_desc_mesPeriodoFin_FAC" name="txt_desc_mesPeriodoFin_FAC" class="w20 textUpper " readonly>  
                                (*)AÑO
                                <input id="txt_id_anioPeriodoFin_FAC" name="txt_id_anioPeriodoFin_FAC"  size="5"  class="textUpper " >
                                <input id="txt_desc_anioPeriodoFin_FAC" name="txt_desc_anioPeriodoFin_FAC" class="w20 textUpper " readonly>  
                            </div>
                        </td>
                    </tr>

                </table>
            </div>
            <div id="div_Sector_Ruta_FAC_7" class="divReporteFac w90 tdIzq" >
                <table class="w70 tdCent" align="center">
                    <tr><td class="w40 tdDer"><!-- cambio divPD14 -->
                            <div id="div_Sector_FAC"  class="divReporteFac inLine">(*)SECTOR
                                <input type="text"  id="txtIdSectorREP_FAC" name="txtIdSectorREP_FAC" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescSectorREP_FAC" name="txtDescSectorREP_FAC" class="w50 textUpper "  readonly/>
                            </div>
                        </td>
                        <td class="w40 tdDer"><!-- cambio divPD15 -->
                            <div id="div_Ruta_FAC"  class="divReporteFac inLine">(*)RUTA
                                <input type="text"  id="txtIdRutaREP_FAC" name="txtIdRutaREP_FAC" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescRutaREP_FAC" name="txtDescRutaREP_FAC" class="w50 textUpper "  readonly/>
                            </div>
                        </td>
                    </tr>                        
                </table>
            </div>
            <div id="div_Mes_Ano_FAC" class="divReporteFac  w90 tdIzq">
                <table class="w70" align="center">
                    <tr>
                        <td class="w40 tdDer">
                                (*)MES
                                <input type="text" id="txt_id_mesREP_FAC" name="txt_id_mesREP_FAC" size="5" class="textUpper tdCent" />
                                <input type="text" id="txt_desc_mesREP_FAC" name="txt_desc_mesREP_FAC"  class="w50 textUpper " readonly/>  
                        </td>
                        <td class="w40 tdDer">
                            (*)AÑO
                            <input type="text" id="txt_id_anioREP_FAC" name="txt_id_anioREP_FAC" size="5" class="textUpper tdCent" />
                            <input type="text" id="txt_desc_anioREP_FAC" name="txt_desc_anioREP_FAC" class="w50 textUpper " readonly/>                                        
                        </td>
                    </tr>
                </table>
            </div>
            <p></p>
            <div  id="div_OtrosFiltrosREP_FAC"  class="divReporteFac w90 tdCent" >
                <div  class="inLine w90" ><div class="inLineBlock w90 tdIzq"><b>SUMINISTROS FILTRADOS POR :</b><br /><hr /></div>
                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                </div>
                <p></p>
                <div class="inLine">
                    <div class="inLineBlock tdIzq w20">(*)TIPO DE FACTURACI&Oacute;N</div>
                    <input type="text"  id="txtIdOrigenConsumoREP_FAC" name="txtIdOrigenConsumoREP_FAC" size="5" class="tdCent"/>
                    <input type="text"  id="txtDescOrigenConsumoREP_FAC" name="txtDescOrigenConsumoREP_FAC" readonly />
                </div>
            </div>
           <div id="div_Rep_NumReclamo_REP_FAC" class="divReporteFac">
                N° RECLAMO (*): <input type="text" id="txtNumReclamo_Rep_Fac" name="txtNumReclamo_Rep_Fac" size="15" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" />
            </div>
            <br/>
            <div id="div_Rep_ExportarExcel_REP_FAC" class="divReporteFac">
                <input type="checkbox" id="chkExcelRep_Fac" name="chkExcelRep_Fac" value="0" class="tdMid"/><label for="chkExcelRep_Fac" class="tdMid">Exportar en excel</label>
            </div>
            <br/>
            <div class="tdDer w85">
                <button type="button" id="btnGenerarREP_FAC" class="tdDer" name="btnGenerarREP_FAC"  >Generar Reporte</button>
            </div>
        </div>
    </form>
</div>

<script type="text/javascript">    
    var listaProvincias = ${listaProvincias};
    var usuarioProvincia = ${usuarioProvincia};
    var usuarioDistrito = ${usuarioDistrito};
    $(document).ready(function() {
        var mydataReportesFacturacion = [
            <security:authorize access="hasAuthority('PERFIL_FAC_REPORTE_01')">
            {
                id:"1",
                invdate:"HIST&Oacute;RICO DE CONSUMOS POR UNIDAD DE USO DEL SUMINISTRO ",
                name:"<input  type=radio id=b1REP_FAC name=bREP_FAC value='1' onclick='habilitarREP_FAC()' />"
            },            
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_REPORTE_02')">
            {
                id:"2",
                invdate:"Suministro por Ruta de Reparto",
                name:"<input type=radio id=b2REP_FAC name=bREP_FAC value='2'  onclick='habilitarREP_FAC()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_REPORTE_03')">
            {
                id:"3",
                invdate:"Secuencia de Reparto por Ruta de Reparto",
                name:"<input type=radio id=b3REP_FAC name=bREP_FAC value='3'  onclick='habilitarREP_FAC()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_REPORTE_04')">
            {
                id:"4",
                invdate:"Suministros que no se les gener&Oacute; hist&Oacute;rico de facturaci&Oacute;n (Ocurrencias de Facturaci&Oacute;n)",
                name:"<input type=radio id=b4REP_FAC name=bREP_FAC value='4'  onclick='habilitarREP_FAC()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_REPORTE_05')">
            {
                id:"5",
                invdate:"Recibos de Facturaci&Oacute;n Generados Ruta Reparto",
                name:"<input type=radio id=b5REP_FAC name=bREP_FAC value='5'  onclick='habilitarREP_FAC()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_REPORTE_06')">
            {
                id:"6",
                invdate:"Recibos de Facturaci&Oacute;n Generados Cargo Service",
                name:"<input type=radio id=b6REP_FAC name=bREP_FAC value='6'  onclick='habilitarREP_FAC()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_REPORTE_07')">
            {
                id:"7",
                invdate:"Resumen Suministros por Tipo Facturaci&oacute;n",
                name:"<input type=radio id=b7REP_FAC name=bREP_FAC value='7'  onclick='habilitarREP_FAC()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_REPORTE_08')">
            {
                id:"8",
                invdate:"Detalle Suministros por Tipo Facturaci&oacute;n",
                name:"<input type=radio id=b8REP_FAC name=bREP_FAC value='8'  onclick='habilitarREP_FAC()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_REPORTE_09')">
            {
                id:"9",
                invdate:"Resumen Asientos Contables por Facturaci&oacute;n",
                name:"<input type=radio id=b9REP_FAC name=bREP_FAC value='9'  onclick='habilitarREP_FAC()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_REPORTE_10')">
            {
                id:"10",
                invdate:"REPORTE DE REFACTURACIONES",
                name:"<input type=radio id=b10REP_FAC name=bREP_FAC value='10'  onclick='habilitarREP_FAC()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_REPORTE_11')">
            {
                id:"11",
                invdate:"REPORTE COMPARATIVO DE USUARIOS FACTURADOS",
                name:"<input type=radio id=b11REP_FAC name=bREP_FAC value='11'  onclick='habilitarREP_FAC()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_REPORTE_12')">
            {
                id:"12",
                invdate:"REPORTE DETALLE DE RECIBOS POR CICLO",
                name:"<input type=radio id=b12REP_FAC name=bREP_FAC value='12'  onclick='habilitarREP_FAC()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_REPORTE_13')">
            {
                id:"13",
                invdate:"COMPARATIVO REFACTURACIONES PER\xCDODO SELECCIONADO VS A\xD1O ANTERIOR",
                name:"<input type=radio id=b13REP_FAC name=bREP_FAC value='13'  onclick='habilitarREP_FAC()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_REPORTE_14')">
            {
                id:"14",
                invdate:"USUARIOS CON PROMEDIO HISTORICO DEL MES",
                name:"<input type=radio id=b14REP_FAC name=bREP_FAC value='14'  onclick='habilitarREP_FAC()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_REPORTE_15')">
            {
                id:"15",
                invdate:"INTERES MORATORIO DE SUMINISTRO",
                name:"<input type=radio id=b15REP_FAC name=bREP_FAC value='15'  onclick='habilitarREP_FAC()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_REPORTE_16')">
            {
                id:"16",
                invdate:"DESCUENTOS POR DESABASTECIMIENTO DEL SERVICIO DE AGUA",
                name:"<input type=radio id=b16REP_FAC name=bREP_FAC value='16'  onclick='habilitarREP_FAC()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_REPORTE_17')">
            {
                id:"17",
                invdate:"DESCUENTOS POR DESABASTECIMIENTO DEL SERVICIO DE AGUA(FORMATO GERENCIA COMERCIAL)",
                name:"<input type=radio id=b17REP_FAC name=bREP_FAC value='17'  onclick='habilitarREP_FAC()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_REPORTE_18')">
            {
                id:"18",
                invdate:"SUMINISTROS AFILIADOS AL RECIBO DIGITAL",
                name:"<input type=radio id=b18REP_FAC name=bREP_FAC value='18'  onclick='habilitarREP_FAC()'/>"
            }
            </security:authorize>
        ];

        after_ready_fac_reportes(${listaAnio},${listaMes},${fechaActual.getFecha()},${listaTipoConsumo},mydataReportesFacturacion);        
    });
    inicializar_fac_reportes();
</script>
