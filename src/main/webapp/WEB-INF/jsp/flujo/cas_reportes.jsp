<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<div class="toggler">
    <form name="formREP_CAS" method="post" id="formREP_CAS">
        <div  id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Reportes del Sistema Control de Acciones</p>
            <div align="center" >
                <table id="list48REP_CAS" ></table>
                <div id="plist48REP_CAS"></div>
            </div>
            <p class="titulo1 ui-widget-header ui-corner-all">Par&aacute;metros del reporte</p> 
            <div id="msjREP_CAS" class="mensaje"></div> 
            <p></p>
            <div class="w100">
                <div id="div_REP_CAS_1"  class="divReporteCas tdIzq inLine w100">(*)SUMINISTRO: <input type="text" id="txt_numInscripcionREP_CAS"  name="txt_numInscripcionREP_CAS" onkeydown="return permiteOnkeyDown(event,'num');"  placeholder="B&Uacute;SQ. AVANZ. [F3]" class="tdCent" /></div>&ensp;&ensp;
                <div id="div_REP_CAS_17"  class="divReporteCas tdIzq inLine w50">
                    <label id="lblTipoAccion_REP_CAS">TIPO ACCI&Oacute;N: </label>
                    <input type="Text" id="txt_codTipoAccionREP_CAS"  name="txt_codTipoAccionREP_CAS" size="5" maxlength="5" class="textUpper tdCent"/>
                    <input type="text" name="txtDescTipoAccionREP_CAS" id="txtDescTipoAccionREP_CAS" value="" size="40" readonly="true"/>
                </div>
                <div id="div_REP_CAS_2"  class="divReporteCas tdDer inLine w100"><input type="checkbox" id="chkCriticada_REP_CAS"  name="chkCriticada_REP_CAS" value="0"  /><label for="chkCriticada_REP_CAS">VER LECTURAS CRITICADAS</label></div><p>
                <div id="div_REP_CAS_4"  class="divReporteCas tdIzq inLine"><label for="rblTodas_REP_CAS">TODAS LA LECTURAS</label><input type="radio" id="rbTodas_REP_CAS"  checked="true" name="rbREP_CAS" value="1" /></div>
                <div id="div_REP_CAS_3"  class="divReporteCas tdDer inLine"><label for="rblRango_REP_CAS">POR RANGO</label><input type="radio" id="rbRango_REP_CAS"   name="rbREP_CAS" value="0" /></div><p/>
                <input type="hidden" id="chkValor" name="chkValor" value=""/>
                <input type="hidden" id="rdbValor" name="rdbValor" value=""/><p>
                <div id="div_REP_CAS_5"  class="divReporteCas tdIzq inLine">FECHA INICIO: <input type="text" id="txt_fechaInicioMED_CAS" name="txt_fechaInicioMED_CAS" placeholder="dd/mm/yyyy" class="tdCent"/></div>&ensp;&ensp;
                <div id="div_REP_CAS_6"  class="divReporteCas tdDer inLine">FECHA FIN: <input type="text" id="txt_fechaFinMED_CAS" name="txt_fechaFinMED_CAS" placeholder="dd/mm/yyyy" class="tdCent"/></div><p/>
            </div>

            <div id="div_REP_CAS_7" class="divReporteCas w90 tdIzq" >
                <table align="center" cellspacing="4">
                    <tr >
                        <td><!-- cambio divPD11 -->
                            <div id="div_Provincia_CAS"  class="divReporteCas inLine">(*)PROVINCIA<br/>
                                <input type="text"  id="txtIdProvinciaREP_CAS" name="txtIdProvinciaREP_CAS" size="5" class="tdCent"/>
                                <input type="hidden"  id="txtIdProvinciaREP_CAS_H" name="txtIdProvinciaREP_CAS_H"/>
                                <input type="text"  id="txtDescProvinciaREP_CAS" name="txtDescProvinciaREP_CAS" size="15" readonly />
                            </div>   
                        </td>
                        <td ><!-- cambio divPD12 -->
                            <div id="div_Distrito_CAS"  class="divReporteCas inLine">(*)DISTRITO<br/>
                                <input type="text"  id="txtIdDistritoREP_CAS" name="txtIdDistritoREP_CAS" size="5" class="tdCent"/>
                                <input type="hidden"  id="txtIdDistritoREP_CAS_H" name="txtIdDistritoREP_CAS_H"/>
                                <input type="text"  id="txtDescDistritoREP_CAS" name="txtDescDistritoREP_CAS" size="15"  readonly/>
                            </div>
                        </td>                        
                        <td>
                            <!-- cambio divPD13 -->
                            <div id="div_Ciclo_CAS"  class="divReporteCas inLine">(*)CICLO<br/>
                                <input type="text"  id="txtIdCicloREP_CAS" name="txtIdCicloREP_CAS" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescCicloREP_CAS" name="txtDescCicloREP_CAS" size="15"  readonly/>
                            </div>
                        </td>
                        <td>
                            <!-- cambio divPD13 -->
                            <div id="div_Impedimentos_CAS"  class="divReporteCas inLine">IMPEDIMENTO<br/>
                                <input type="text" name="txtIdImpedimentoREP_CAS" value="" id="txtIdImpedimentoREP_CAS" size="5" maxlength="5" class="tdCent"/>
                                <input type="text" name="txtDescImpedimentoREP_CAS" value="" id="txtDescImpedimentoREP_CAS" class="w65 tdCent" readonly/>
                            </div>
                        </td>
                    </tr>
                </table>
            </div>
            <p></p><!-- cambio divPD21 -->

            <div id="div_HC_REP_CAS" class="divReporteCas  w90 tdIzq">
                <table width="95%">
                    <tr><td> <strong>PERIODO INFERIOR&nbsp;&nbsp;&nbsp;</strong>
                            (*)MES
                            <input id="txt_id_mesInic_CAS" name="txt_id_mesInic_CAS" size="5" class="textUpper " >
                            <input id="txt_desc_mesInic_CAS" name="txt_desc_mesInic_CAS" class="w20 textUpper " readonly>  
                            (*)AÑO
                            <input id="txt_id_anioInic_CAS" name="txt_id_anioInic_CAS" size="5"   class="textUpper " >
                            <input id="txt_desc_anioInic_CAS" name="txt_desc_anioInic_CAS" class="w20 textUpper " readonly>                                        
                        </td>
                    </tr>
                    <tr><td> <strong>PERIODO SUPERIOR&nbsp;&nbsp;</strong>
                            (*)MES
                            <input id="txt_id_mesFin_CAS" name="txt_id_mesFin_CAS" size="5"   class="textUpper " >
                            <input id="txt_desc_mesFin_CAS" name="txt_desc_mesFin_CAS" class="w20 textUpper " readonly>  
                            (*)AÑO
                            <input id="txt_id_anioFin_CAS" name="txt_id_anioFin_CAS" size="5"   class=" textUpper " >
                            <input id="txt_desc_anioFin_CAS" name="txt_desc_anioFin_CAS" class="w20 textUpper " readonly>                                        
                        </td>
                    </tr>                        
                </table>
            </div>
            <div id="div_Grupo_CAS" class="divReporteCas  w90 tdIzq">
                <table width="95%">
                    <tr><td>(*)GRUPO&nbsp;&nbsp;&nbsp;
                            <input id="txtIdGrupo_CAS" name="txtIdGrupo_CAS" size="5" class="textUpper " >
                            <input id="txtDescGrupo_CAS" name="txtDescGrupo_CAS" class="w20 textUpper " readonly>                                        
                        </td>
                    </tr>                                           
                </table>
            </div>
            <div id="div_Rep_Periodo_CAS" class="divReporteCas  w90 tdIzq">
                <table width="95%">
                    <tr>
                        <td class="w50"><input type="checkbox" id="chkRangoPeriodo_CAS" name="chkRangoPeriodo_CAS">
                            <label for="chkRangoPeriodo_CAS">POR PERIODO</label>                            
                        </td> 
                    </tr>
                    <tr>
                        <td class="w50"><input type="checkbox" id="chkRangoPeriodos_CAS" name="chkRangoPeriodos_CAS">
                            <label for="chkRangoPeriodos_CAS">POR RANGO DE PERIODO</label>                            
                        </td>
                    </tr>
                    <tr> <td>&nbsp;</td></tr>
                    <tr>
                        <td class="w50">
                            <div id="divPeriodoLectura_CAS" class="divReporteCas inLine">
                                <div class="ocul"><strong>INICIO</strong></div><br/>
                                (*)MES 
                                <input id="txt_id_mesPeriodoIni_CAS" name="txt_id_mesPeriodoIni_CAS"  size="5"  class="textUpper " >
                                <input id="txt_desc_mesPeriodoIni_CAS" name="txt_desc_mesPeriodoIni_CAS" class="w20 textUpper " readonly>  
                                (*)AÑO
                                <input id="txt_id_anioPeriodoIni_CAS" name="txt_id_anioPeriodoIni_CAS"  size="5"  class="textUpper " >
                                <input id="txt_desc_anioPeriodoIni_CAS" name="txt_desc_anioPeriodoIni_CAS" class="w20 textUpper " readonly>    
                            </div>
                        </td> 
                        <td class="w50">                           
                            <div id="divPeriodoRangoLectura_CAS" class="divReporteCas inLine">
                                <div class="ocul"><strong>FIN</strong></div><br/>
                                (*)MES
                                <input id="txt_id_mesPeriodoFin_CAS" name="txt_id_mesPeriodoFin_CAS"  size="5" class="textUpper " >
                                <input id="txt_desc_mesPeriodoFin_CAS" name="txt_desc_mesPeriodoFin_CAS" class="w20 textUpper " readonly>  
                                (*)AÑO
                                <input id="txt_id_anioPeriodoFin_CAS" name="txt_id_anioPeriodoFin_CAS"  size="5"  class="textUpper " >
                                <input id="txt_desc_anioPeriodoFin_CAS" name="txt_desc_anioPeriodoFin_CAS" class="w20 textUpper " readonly>  
                            </div>
                        </td>
                    </tr>

                </table>
            </div>
            <div id="div_Sector_Ruta_CAS_7" class="divReporteCas w90 tdIzq" >
                <table class="w70 tdCent" align="center">
                    <tr><td class="w45"><!-- cambio divPD14 -->
                            <div id="div_Sector_CAS"  class="divReporteCas inLine">(*)SECTOR
                                <input type="text"  id="txtIdSectorREP_CAS" name="txtIdSectorREP_CAS" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescSectorREP_CAS" name="txtDescSectorREP_CAS" class="w55 textUpper "  readonly/>
                            </div>
                        </td>
                        <td class="w40"><!-- cambio divPD15 -->
                            <div id="div_Ruta_CAS"  class="divReporteCas inLine">(*)RUTA
                                <input type="text"  id="txtIdRutaREP_CAS" name="txtIdRutaREP_CAS" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescRutaREP_CAS" name="txtDescRutaREP_CAS" class="w55 textUpper "  readonly/>
                            </div>
                        </td>
                    </tr>                        
                </table>
            </div>
            <div id="div_Mes_Ano" class="divReporteCas  w90 tdIzq">
                <table class="w70" align="center">
                    <tr>
                        <td class="w40">
                            (*)MES
                            <input id="txt_id_mesREP_CAS" name="txt_id_mesREP_CAS" size="5" class="textUpper tdCent" >
                            <input id="txt_desc_mesREP_CAS" name="txt_desc_mesREP_CAS"  class="w55 textUpper " readonly>  
                        </td>
                        <td class="w40">
                            (*)AÑO
                            <input id="txt_id_anioREP_CAS" name="txt_id_anioREP_CAS" size="5" class="textUpper tdCent" >
                            <input id="txt_desc_anioREP_CAS" name="txt_desc_anioREP_CAS" class="w55 textUpper " readonly>                                        
                        </td>
                    </tr>
                </table>
            </div>
            <br/>
            <div id="div_Rep_ExportarExcelREP_CAS" class="divReporteCas">
                <input type="checkbox" id="chkExcelREP_CAS" name="chkExcelREP_CAS" value="0" class="tdMid"/><label for="chkExcelREP_CAS" class="tdMid">Exportar en excel</label>
            </div>
            <br/>
            <div class="tdDer w85">
                <button type="button" id="btnGenerarREP_CAS" class="tdDer" name="btnGenerarREP_CAS"  >Generar Reporte</button>
            </div>
        </div>
    </form>
</div>

<script type="text/javascript">    
    var listaProvincias = ${listaProvincias};
    var usuarioProvincia = ${usuarioProvincia};
    var usuarioDistrito = ${usuarioDistrito};
    var listaImpedimentosPermanentes = ${listaImpedimentosPermanentes};
    var fechaActual = '${fechaActual.getFecha()}';
    var listaAccionesREP_CAS ='${listaAccionesOcurrenciasCAS}';
    $(document).ready(function() {
        var mydataReportesCAS = [
            <security:authorize access="hasAuthority('PERFIL_CAS_REPORTE_01')">
            {
                id:"1",
                invdate:"RESUMEN DE RESULTADOS POR TIPO ACCI&Oacute;N",
                name:"<input  type=radio id=b1REP_CAS name=bREP_CAS value='1' onclick='habilitarRep_CAS()' />"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAS_REPORTE_02')">
            {
                id:"2",
                invdate:"HISTORIAL DE ACCIONES GENERADAS POR SUMINISTRO",
                name:"<input  type=radio id=b2REP_CAS name=bREP_CAS value='2' onclick='habilitarRep_CAS()' />"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAS_REPORTE_03')">
            {
                id:"3",
                invdate:"CLIENTES CON IMPEDIMENTO PERMANENTE",
                name:"<input  type=radio id=b3REP_CAS name=bREP_CAS value='3' onclick='habilitarRep_CAS()' />"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAS_REPORTE_04')">
            {
                id:"4",
                invdate:"DETALLE DE RESULTADOS POR TIPO ACCI&Oacute;N",
                name:"<input  type=radio id=b4REP_CAS name=bREP_CAS value='4' onclick='habilitarRep_CAS()' />"
            },
            </security:authorize>
                 <security:authorize access="hasAuthority('PERFIL_CAS_REPORTE_05')">
            {
                id:"5",
                invdate:"INCIDENCIAS OPERACIONALES",
                name:"<input  type=radio id=b5REP_CAS name=bREP_CAS value='5' onclick='habilitarRep_CAS()' />"
            }
            </security:authorize>
        ];
        after_ready_cas_reportes(${listaAnio},${listaMes},mydataReportesCAS);        
    });
    inicializar_cas_reportes();
</script>
