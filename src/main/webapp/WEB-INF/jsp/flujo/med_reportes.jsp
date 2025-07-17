<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<div class="toggler">
    <form name="formREP_MED" method="post" id="formREP_MED">
        <div  id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Reportes del Sistema de Medici&oacute;n</p>
            <div align="center" >
                <table id="list48REP_MED" ></table>
                <div id="plist48REP_MED"></div>
            </div>
            <p class="titulo1 ui-widget-header ui-corner-all">Par&aacute;metros del reporte</p> 
            <div id="msjREP_MED" class="mensaje"></div> 
            <p></p>
            <div class="w100">
                <div id="div_Rep_Med_1"  class="divReporteMed tdIzq inLine w100">SUMINISTRO  : <input type="Text" id="txt_numInscripcionREP_MED"  name="txt_numInscripcionREP_MED" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" value="" size="40"  placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/></div>
                <div id="div_Rep_Med_2"  class="divReporteMed tdDer inLine w100"><input type="checkbox" id="chkCriticada_REP_MEd"  name="chkCriticada_REP_MEd" value="0"  /><label for="chkCriticada_REP_MEd">VER LECTURAS CRITICADAS</label></div><p>
                <div id="div_Rep_Med_4"  class="divReporteMed tdIzq inLine"><input type="radio" id="rbTodas_REP_MEd"  checked="true" name="rbREP_MEd" value="1" /><label for="rbTodas_REP_MEd">TODAS LAS LECTURAS</label>&ensp;&ensp;&ensp;</div>
                <div id="div_Rep_Med_3"  class="divReporteMed tdDer inLine"><input type="radio" id="rbRango_REP_MEd"   name="rbREP_MEd" value="0" /><label for="rbRango_REP_MEd">POR RANGO</label></div><p/>
                <input type="hidden" id="chkValor" name="chkValor" value=""/>
                <input type="hidden" id="rdbValor" name="rdbValor" value=""/><p>
                <div id="div_Rep_Med_5"  class="divReporteMed tdIzq inLine">FECHA INICIO  :<input type="Text" id="txt_fechaInicioMED_MED"  name="txt_fechaInicioMED_MED" value=""  /></div>
                <div id="div_Rep_Med_6"  class="divReporteMed tdDer inLine">FECHA FIN  :<input type="Text" id="txt_fechaFinMED_MED"  name="txt_fechaFinMED_MED" value=""  /></div><p/>
            </div>

            <div id="div_Rep_Med_Informe" class="divReporteMed w90 tdIzq" >
                <table align="center">
                    <tr >
                        <td>
                            <div id="divTipoInformeMed_Rep"  class="divReporteMed inLine">(*)TIPO INFORME<br/>
                                <input type="text"  id="txtIdTipoInformeRep_Med" name="txtIdTipoInformeRep_Med" size="3" class="tdCent"/>
                                <input type="text"  id="txtDescTipoInformeRep_Med" name="txtDescTipoInformeRep_Med" size="15" readonly />
                            </div>   
                        </td>
                        <td >
                            <div id="divAreaMed_Rep"  class="divReporteMed inLine">(*)&Aacute;REA<br/>
                                <input type="text"  id="txtIdAreaRep_Med" name="txtIdAreaRep_Med" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescAreaRep_Med" name="txtDescAreaRep_Med" size="15"  readonly/>
                            </div>
                        </td>                        
                    </tr>
                </table>
            </div>
            <div id="div_Rep_Med_7" class="divReporteMed w90 tdIzq" >
                <table align="center" cellspacing="5">
                    <tr >
                        <td><!-- cambio divPD11 -->
                            <div id="div_Provincia"  class="divReporteMed inLine">(*)PROVINCIA<br/>
                                <input type="text"  id="txtIdProvinciaRep_Med" name="txtIdProvinciaRep_Med" size="5" class="tdCent"/>
                                <input type="hidden"  id="txtIdProvinciaRep_Med_H" name="txtIdProvinciaRep_Med_H"/>
                                <input type="text"  id="txtDescProvinciaRep_Med" name="txtDescProvinciaRep_Med" size="15" readonly />
                            </div>   
                        </td>
                        <td ><!-- cambio divPD12 -->
                            <div id="div_Distrito"  class="divReporteMed inLine">(*)DISTRITO<br/>
                                <input type="text"  id="txtIdDistritoRep_Med" name="txtIdDistritoRep_Med" size="5" class="tdCent"/>
                                <input type="hidden"  id="txtIdDistritoRep_Med_H" name="txtIdDistritoRep_Med_H"/>
                                <input type="text"  id="txtDescDistritoRep_Med" name="txtDescDistritoRep_Med" size="15"  readonly/>
                            </div>
                        </td>                        
                        <td>
                            <!-- cambio divPD13 -->
                            <div id="div_Ciclo"  class="divReporteMed inLine">(*)CICLO<br/>
                                <input type="text"  id="txtIdCicloRep_Med" name="txtIdCicloRep_Med" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescCicloRep_Med" name="txtDescCicloRep_Med" size="15"  readonly/>
                            </div>
                        </td>
                        <td>
                            <!-- cambio divPD13 -->
                            <div id="div_sector_med_rep"  class="divReporteMed inLine">(*)SECTOR<br/>
                                <input type="text"  id="txtIdSector2Rep_Med" name="txtIdSector2Rep_Med" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescSector2Rep_Med" name="txtDescSector2Rep_Med" size="15"  readonly/>
                            </div>
                        </td>
                    </tr>
                </table>
            </div>
            <p></p><!-- cambio divPD21 -->

            <div id="div_HC_Rep_MED" class="divReporteMed  w90 tdCent">
                <table width="95%">
                    <tr><td> <strong>PERIODO INFERIOR&nbsp;&nbsp;&nbsp;</strong>
                            (*)MES
                            <input id="txt_id_mesInic_MED" type="text" name="txt_id_mesInic_MED" size="5" class="textUpper " />
                            <input id="txt_desc_mesInic_MED" type="text" name="txt_desc_mesInic_MED" class="w20 textUpper " readonly />  
                            (*)AÑO
                            <input id="txt_id_anioInic_MED" type="text" name="txt_id_anioInic_MED" size="5"   class="textUpper " />
                            <input id="txt_desc_anioInic_MED" type="text" name="txt_desc_anioInic_MED" class="w20 textUpper " readonly />
                        </td>
                    </tr>
                    <tr><td> <strong>PERIODO SUPERIOR&nbsp;&nbsp;</strong>
                            (*)MES
                            <input id="txt_id_mesFin_MED" name="txt_id_mesFin_MED" size="5"   class="textUpper " />
                            <input id="txt_desc_mesFin_MED" name="txt_desc_mesFin_MED" class="w20 textUpper " readonly />   
                            (*)AÑO
                            <input id="txt_id_anioFin_MED" type="text" name="txt_id_anioFin_MED" size="5"   class=" textUpper " />
                            <input id="txt_desc_anioFin_MED" type="text" name="txt_desc_anioFin_MED" class="w20 textUpper " readonly />                                        
                        </td>
                    </tr>                        
                </table>
            </div>
            <div id="div_Grupo_MED" class="divReporteMed  w90 tdCent">
                <table width="95%">
                    <tr><td>(*)GRUPO&nbsp;&nbsp;&nbsp;
                            <input id="txtIdGrupo_MED" type="text" name="txtIdGrupo_MED" size="5" class="textUpper " />
                            <input id="txtDescGrupo_MED" type="text" name="txtDescGrupo_MED" class="w20 textUpper " readonly />
                        </td>
                    </tr>                                           
                </table>
            </div>
            <div id="div_Rep_Periodo_MED" class="divReporteMed  w90 tdIzq">
                <table width="85%" align="center">
                    <tr>
                        <td class="w30"><input type="checkbox" id="chkRangoPeriodo_Med" name="chkRangoPeriodo_Med">
                            <label for="chkRangoPeriodo_Med">POR PERIODO</label>                            
                        </td> 
                        <td class="w70 tdMid" rowspan="2">
                            <div id="divPeriodoLectura_Med" class="divReporteMed inLine">
                                <strong class="ocul">INICIO</strong>&ensp;&ensp;
                                (*)MES 
                                <input id="txt_id_mesPeriodoIni_MED" type="text" name="txt_id_mesPeriodoIni_MED"  size="5"  class="textUpper " />
                                <input id="txt_desc_mesPeriodoIni_MED" type="text" name="txt_desc_mesPeriodoIni_MED" class="w20 textUpper " readonly />  
                                (*)AÑO
                                <input id="txt_id_anioPeriodoIni_MED" type="text" name="txt_id_anioPeriodoIni_MED"  size="5"  class="textUpper " />
                                <input id="txt_desc_anioPeriodoIni_MED" type="text" name="txt_desc_anioPeriodoIni_MED" class="w20 textUpper " readonly />    
                            </div>
                            <p></p>
                            <div id="divPeriodoRangoLectura_Med" class="divReporteMed inLine">
                                <strong class="ocul">FIN</strong>&ensp;&ensp;&ensp;&ensp;&ensp;
                                (*)MES
                                <input id="txt_id_mesPeriodoFin_MED" type="text" name="txt_id_mesPeriodoFin_MED"  size="5" class="textUpper " >
                                <input id="txt_desc_mesPeriodoFin_MED" type="text" name="txt_desc_mesPeriodoFin_MED" class="w20 textUpper " readonly>  
                                (*)AÑO
                                <input id="txt_id_anioPeriodoFin_MED" type="text" name="txt_id_anioPeriodoFin_MED"  size="5"  class="textUpper " />
                                <input id="txt_desc_anioPeriodoFin_MED" type="text" name="txt_desc_anioPeriodoFin_MED" class="w20 textUpper " readonly />  
                            </div>
                        </td> 
                    </tr>
                    <tr>
                        <td class="w30"><input type="checkbox" id="chkRangoPeriodos_Med" name="chkRangoPeriodos_Med" />
                            <label for="chkRangoPeriodos_Med">POR RANGO DE PERIODO</label>                            
                        </td>
                    </tr>
                </table>
            </div>
            <div id="div_Sector_Ruta_Med_7" class="divReporteMed w90 tdIzq" >
                <table class="w80 tdCent" align="center">
                    <tr>
                        <td class="w50"><!-- cambio divPD14 -->
                            <div id="div_Sector"  class="divReporteMed inLine">(*)SECTOR
                                <input type="text"  id="txtIdSectorRep_Med" name="txtIdSectorRep_Med" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescSectorRep_Med" name="txtDescSectorRep_Med" class="w55 textUpper "  readonly/>
                            </div>
                        </td>
                        <td class="w50"><!-- cambio divPD15 -->
                            <div id="div_Ruta"  class="divReporteMed inLine">(*)RUTA
                                <input type="text"  id="txtIdRutaRep_Med" name="txtIdRutaRep_Med" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescRutaRep_Med" name="txtDescRutaRep_Med" class="w55 textUpper "  readonly/>
                            </div>
                        </td>
                    </tr>                        
                </table>
            </div>
            <div id="divFlagCualquierPeriodo" class="divReporteMed w90 tdCent"> <input type="checkbox" id="chkFlagCualquierPeriodo_med" name="chkFlagCualquierPeriodo_med" value="0" class="tdMid"/><label for="chkFlagCualquierPeriodo_med" class="tdMid">CORTADOS EN CUALQUIER PER&Iacute;ODO</label></div>
            <div id="divSuministroRep_Med" class="divReporteMed w90 tdCent">
                <table class="w80" align="center">
                    <tr>
                        <td>
                            (*)SUMINISTRO
                            <input id="txtNumInscripcionRep_Med" type="text" name="txtNumInscripcionRep_Med" class="w25 textUpper tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" />
                            <br />
                            <br />
                        </td>
                    </tr>
                </table>
            </div>
            <div id="div_Mes_Ano" class="divReporteMed  w90 tdIzq">
                <table class="w60" align="center">
                    <tr>
                        <td class="w30">
                            (*)MES
                            <input id="txt_id_mesREP_MED" type="text" name="txt_id_mesREP_MED" size="3" class="textUpper tdCent" />
                            <input id="txt_desc_mesREP_MED" type="text" name="txt_desc_mesREP_MED" class="w40 textUpper " readonly />  
                        </td>
                        <td class="w30">
                            (*)AÑO
                            <input id="txt_id_anioREP_MED" type="text" name="txt_id_anioREP_MED" size="5" class="textUpper tdCent" />
                            <input id="txt_desc_anioREP_MED" type="text" name="txt_desc_anioREP_MED" class="w30 textUpper " readonly />
                        </td>
                    </tr>
                </table>
            </div>
            <div id="div_Categoria" class="divReporteMed  w90 tdIzq">
                <table class="w70" align="center">
                    <tr>
                        <td>
                            (*)CATEGOR&Iacute;A
                            <input id="txt_id_CateREP_MED" type="text" name="txt_id_CateREP_MED" size="5" class="textUpper tdCent" />
                            <input id="txt_desc_CateREP_MED" type="text" name="txt_desc_CateREP_MED"  class="w55 textUpper " readonly />
                        </td>
                    </tr>
                </table>
            </div>
            <div id="div_Volumen" class="divReporteMed  w90 tdIzq">
                <table class="w70" align="center">
                    <tr>
                        <td>
                            (*)VOLUMEN INICIO
                            <input id="txt_id_VolumenIniREP_MED" type="text" name="txt_id_VolumenIniREP_MED" size="6" class="textUpper tdCent" maxlength="6"/>
                            &nbsp;&nbsp;&nbsp;&nbsp;(*)VOLUMEN FIN
                            <input id="txt_id_VolumenFinREP_MED" type="text" name="txt_id_VolumenFinREP_MED" size="6" class="textUpper tdCent" maxlength="6"/>
                        </td>
                    </tr>
                </table>
            </div>
            <div id="div_RangoFechas"  class="divReporteMed w90 tdCent">
                <table class="w90" align="center">
                    <tr>
                        <td class="w30">
                            <div class="w45 inLine">
                                <label for="txt_fechaInicioRep_Med">DESDE</label>    
                            </div>
                            <div class="w55 inLine">
                                <input type="Text" id="txt_fechaInicioRep_Med" size="23"  class="tdCent" name="txt_fechaInicioRep_Med" placeholder="dd/mm/yyyy" />  
                            </div>
                        </td>
                        <td class="w30">
                            <div class="w45 inLine">
                                <label for="txt_fechaFinRep_Med">HASTA</label>   
                            </div>
                            <div class="w55 inLine">
                                <input type="Text" id="txt_fechaFinRep_Med" size="23"   class="tdCent" name="txt_fechaFinRep_Med" placeholder="dd/mm/yyyy"/>
                            </div>
                        </td> 
                    </tr>
                </table>
            </div>
            <div id="div_Rep_Med_8" class="divPD_CheckExcel divReporteMed">
                <input type="checkbox" id="chkExcel_med" name="chkExcel_med" value="0" class="tdMid"/><label for="chkExcel_med" class="tdMid">Exportar en excel</label>
            </div>
            <div id="div_Rep_Med_Word" class="divPD_CheckWord divReporteMed">
                <input type="checkbox" id="chkWord_med" name="chkWord_med" value="0" class="tdMid"/><label for="chkWord_med" class="tdMid">Exportar en Word</label>
            </div>
            <div class="tdDer w85 marg5">
                <button type="button" id="btnGenerarREP_MED" class="tdDer" name="btnGenerarREP_MED"  >Generar Reporte</button>
            </div>
        </div>
    </form>
</div>

<script type="text/javascript">
    var listaProvincias = ${listaProvincias};
    var usuarioProvincia = ${usuarioProvincia};
    var listaAreasInformeAtipico = [{id:AREA.CATASTRO, descripcion:'CATASTRO'}, {id:AREA.MEDICION, descripcion:'MEDICI\xD3N'}, {id:AREA.FACTURACION, descripcion:'FACTURACI\xD3N'}];
    var usuarioDistrito = ${usuarioDistrito};
    $(document).ready(function() {
    var mydataReportesMedicion = [
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_01')">
    {
    id: "1",
            invdate: "Hist&Oacute;rico de Lecturas por suministro",
            name: "<input  type=radio id=b1REP_MED name=bREP_MED value='1' onclick='habilitarREP_MED()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_02')">
    {
    id: "2",
            invdate: "P&Eacute;rdida de Masa de Agua por Aplicaci&Oacute;n de Gradualidad",
            name: "<input  type=radio id=b2REP_MED name=bREP_MED value='2' onclick='habilitarREP_MED()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_03')">
    {
    id: "3",
            invdate: "HIST&Oacute;RICO DE CONSUMOS POR UNIDAD DE USO DEL SUMINISTRO",
            name: "<input  type=radio id=b3REP_MED name=bREP_MED value='3' onclick='habilitarREP_MED()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_04')">
    {
    id: "4",
            invdate: "ocurrencia de lecturas",
            name: "<input  type=radio id=b4REP_MED name=bREP_MED value='4' onclick='habilitarREP_MED()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_05')">
    {
    id: "5",
            invdate: "Detalle Suministro por Cod.Lectura",
            name: "<input  type=radio id=b5REP_MED name=bREP_MED value='5' onclick='habilitarREP_MED()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_06')">
    {
    id: "6",
            invdate: "Estad&iacute;stico de Registro de Suministros e Instalaci&Oacute;n de Medidores",
            name: "<input  type=radio id=b6REP_MED name=bREP_MED value='6' onclick='habilitarREP_MED()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_07')">
    {
    id: "7",
            invdate: "Estad&iacute;stico de Consumos por Categor&iacute;a",
            name: "<input  type=radio id=b7REP_MED name=bREP_MED value='7' onclick='habilitarREP_MED()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_08')">
    {
    id: "8",
            invdate: "Listado de medidores por rutas",
            name: "<input  type=radio id=b8REP_MED name=bREP_MED value='8' onclick='habilitarREP_MED()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_09')">
    {
    id: "9",
            invdate: "Listado de conexiones por grupo",
            name: "<input  type=radio id=b9REP_MED name=bREP_MED value='9' onclick='habilitarREP_MED()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_10')">
    {
    id: "10",
            invdate: "Suministro por Ruta de Lecturas",
            name: "<input type=radio id=b10REP_MED name=bREP_MED value='10'  onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_11')">
    {
    id: "11",
            invdate: "Secuencia de Lecturas por Ruta de Lectura",
            name: "<input type=radio id=b11REP_MED name=bREP_MED value='11'  onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_12')">
    {
    id: "12",
            invdate: "AVANCE DE LAS RUTAS DE MEDICION",
            name: "<input type=radio id=b12REP_MED name=bREP_MED value='12'  onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_13')">
    {
    id: "13",
            invdate: "Suministros con periodo mayor a 8 meses con volumen por promedio historico ",
            name: "<input type=radio id=b13REP_MED name=bREP_MED value='13'  onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_14')">
    {
    id: "14",
            invdate: "EFICIENCIA DE LECTURAS REALIZADAS ",
            name: "<input type=radio id=b14REP_MED name=bREP_MED value='14'  onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_15')">
    {
    id: "15",
            invdate: "SUMINISTROS CLASE NO RESIDENCIAL SIN MEDIDOR ",
            name: "<input type=radio id=b15REP_MED name=bREP_MED value='15'  onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_16')">
    {
    id: "16",
            invdate: "REPORTE DE CONSUMOS GENERADOS POR CATEGORIA Y VOLUMEN",
            name: "<input type=radio id=b16REP_MED name=bREP_MED value='16'  onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_17')">
    {
    id: "17",
            invdate: "CONSUMOS GENERADOS POR LOCALIDAD PERIODO FORMATO EXCEL",
            name: "<input type=radio id=b17REP_MED name=bREP_MED value='17'  onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_18')">
    {
    id: "18",
            invdate: "CONSUMOS REFACTURADOS POR LOCALIDAD PERIODO FORMATO EXCEL",
            name: "<input type=radio id=b18REP_MED name=bREP_MED value='18'  onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_19')">
    {
    id: "19",
            invdate: "REPORTE DE SUMINISTROS QUE NO HAN SUBIDO LECTURAS",
            name: "<input type=radio id=b19REP_MED name=bREP_MED value='19'  onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_20')">
    {
    id: "20",
            invdate: "REPORTE IMPEDIMENTO DE LECTURA",
            name: "<input type=radio id=b20REP_MED name=bREP_MED value='20'  onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_21')">
    {
    id: "21",
            invdate: "PRECONSUMOS GENERADOS POR LOCALIDAD PERIODO FORMATO EXCEL",
            name: "<input type=radio id=b21REP_MED name=bREP_MED value='21'  onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_22')">
    {
    id: "22",
            invdate: "REPORTE SUMINISTROS CON CONSUMO ASIGNADO MAS DE 10 MESES",
            name: "<input type=radio id=b22REP_MED name=bREP_MED value='22'  onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_23')">
    {
    id: "23",
            invdate: "LECTURAS CON IMPEDIMENTO - FORMATO EXCEL",
            name: "<input type=radio id=b23REP_MED name=bREP_MED value='23'  onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_24')">
    {
    id: "24",
            invdate: "SUMINISTROS CON TOMA DE LECTURA CORTADA HASTA LA ACTUALIDAD",
            name: "<input type=radio id=b24REP_MED name=bREP_MED value='24'  onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_25')">
    {
    id: "25",
            invdate: "CONSUMOS DE CLIENTES ESPECIALES",
            name: "<input type=radio id=b25REP_MED name=bREP_MED value='25'  onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_26')">
    {
    id: "26",
            invdate: "ESTAD\xCDSTICA POR RANGOS DE USUARIOS FACTURADOS",
            name: "<input type=radio id=b26REP_MED name=bREP_MED value='26'  onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_27')">
    {
    id: "27",
            invdate: "INDICADOR DE LECTURAS AT&Iacute;PICAS",
            name: "<input type=radio id=b27REP_MED name=bREP_MED value='27' onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_28')">
    {
    id: "28",
            invdate: "DETALLE DE LECTURAS AT&Iacute;PICAS",
            name: "<input type=radio id=b28REP_MED name=bREP_MED value='28' onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_29')">
    {
    id: "29",
            invdate: "PROMEDIO DE SUMINISTRO",
            name: "<input type=radio id=b29REP_MED name=bREP_MED value='29' onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_30')">
    {
    id: "30",
            invdate: "INFORME OPERACIONAL DE CONSUMO AT\xCDPICO",
            name: "<input type=radio id=b30REP_MED name=bREP_MED value='30' onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_31')">
    {
    id: "31",
            invdate: "LECTURAS AT\xCDPICAS VERIFICADAS LUEGO DE LEVANTAMIENTO DE CR\xCDTICAS",
            name: "<input type=radio id=b31REP_MED name=bREP_MED value='31' onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_32')">
    {
    id: "32",
            invdate: "INFORME DE SUSTENTACION DEL REGIMEN DE FACTURACION POR USUARIO",
            name: "<input type=radio id=b32REP_MED name=bREP_MED value='32' onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_33')">
    {
    id: "33",
            invdate: "SUMINISTROS QUE SU PROMEDIO ASIGNADO VA A VENCER",
            name: "<input type=radio id=b33REP_MED name=bREP_MED value='33' onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_34')">
    {
    id: "34",
            invdate: "LECTURAS ACTUALIZADAS",
            name: "<input type=radio id=b34REP_MED name=bREP_MED value='34' onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_35')">
    {
    id: "35",
            invdate: "PRESION Y CONTINUIDAD",
            name: "<input type=radio id=b35REP_MED name=bREP_MED value='35' onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_36')">
    {
    id: "36",
            invdate: "INFORME DE SUSTENTACION DE APLICACION DE PRORRATEO DE CONSUMOS",
            name: "<input type=radio id=b36REP_MED name=bREP_MED value='36' onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_37')">
    {
    id: "37",
            invdate: "NOTIFICACION DETALLE DEUDA",
            name: "<input type=radio id=b37REP_MED name=bREP_MED value='37' onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_38')">
    {
    id: "38",
            invdate: "CONSUMOS NEGATIVOS QUE SE LES FACTURÓ PROMEDIO O ASIGNADO",
            name: "<input type=radio id=b38REP_MED name=bREP_MED value='38' onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_39')">
    {
    id: "39",
            invdate: "DIFERENCIA DE LECTURAS NEGATIVAS",
            name: "<input type=radio id=b39REP_MED name=bREP_MED value='39' onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_40')">
    {
    id: "40",
            invdate: "TOMA DE LECTURAS",
            name: "<input type=radio id=b40REP_MED name=bREP_MED value='40' onclick='habilitarREP_MED()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REPORTE_41')">
    {
    id: "41",
            invdate: "ULTIMO PROMEDIO HISTORICO DE CONSUMOS",
            name: "<input type=radio id=b41REP_MED name=bREP_MED value='41' onclick='habilitarREP_MED()'/>"
    }
    </security:authorize>
    ];
    after_ready_med_reportes(${listaAnio},${listaMes},${fechaActual.getFecha()}, ${listaCategorias}, ${listaTipoInforme}, listaAreasInformeAtipico, mydataReportesMedicion);
    });
    inicializar_med_reportes();
</script>
