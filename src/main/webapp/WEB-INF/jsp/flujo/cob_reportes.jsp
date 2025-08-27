<%-- 
    Document   : rec_reportes
    Created on : 13/08/2012, 09:59:54 AM
    Author     : pk
--%>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<div>
    <div class="toggler">
        <form action=""  name="formREP_COB" method="post" id="formREP_COB">
            <div  id="effect"  class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">Reportes de Cobranza</p>

                <div id="tabsREP_Cob" class="h380px w95" >
                    <ul>
                        <li><a id="tCobREP_COB" href="#tabsMacREP_COB">COBRANZA</a></li>
                        <li><a id="tSaneamientoREP_COB" href="#tabsSaneamientoREP_COB">SANEAMIENTO</a></li>
                    </ul>
                    <div id="tabsMacREP_COB" align="center">
                        <table id="listCobREP_COB" ></table>
                        <div id="plistCobREP_COB"></div>
                    </div>                    
                    <div id="tabsSaneamientoREP_COB">
                        <table id="listSaneaREP_COB"></table>
                        <div id="plistSaneaREP_COB"></div>
                    </div>                    
                </div>

                <br/>
                <!--
                <div align="center" >
                    <table id="list48REP_COB" ></table>
                    <div id="plist48REP_COB"></div>
                </div>
                -->
                <p class="titulo1 ui-widget-header ui-corner-all">Par&Aacute;metros del reporte</p>
                <div id="mensaje_COB_REP" class="mensaje tdCent"></div>
                <div align="center" id="div_Rep_COB_1">
                </div>
                <div id="divRepAcciones_Rep_Cob" class="divReporteCob  w75 tdCent">
                    <table class="w90" align="center">
                        <tr>
                            <td>
                                <label for="txtIdAccion_Rep_Cob">(*) ACCI&Oacute;N</label>
                                <input type="text" id="txtIdAccion_Rep_Cob" name="txtIdAccion_Rep_Cob" size="3" class="textUpper " autofocus />
                                <input type="text" id="txtDescAccion_Rep_Cob" name="txtDescAccion_Rep_Cob" size="35" class="textUpper " readonly />
                            </td>
                        </tr>
                    </table>
                </div>
                <div id="div_Rep_Cob_2" class="divReporteCob w100 tdCent" >
                    <table class="w90" align="center">
                        <tr>
                            <td>
                                <div id="divPDCob21"  class="divReporteCob inLine">(*)PROVINCIA&nbsp;&nbsp;
                                    <input type="text"  id="txtIdProvinciaRep_Cob" name="txtIdProvinciaRep_Cob" size="5" class="tdCent"/>
                                    <input type="hidden"  id="txtIdProvinciaRep_Cob_H" name="txtIdProvinciaRep_Cob_H"/>
                                    <input type="text"  id="txtDescProvinciaRep_Cob" name="txtDescProvinciaRep_Cob" size="15" readonly />
                                </div>   
                            </td>
                            <td >
                                <div id="divPDCob22"  class="divReporteCob inLine">(*)DISTRITO
                                    <input type="text"  id="txtIdDistritoRep_Cob" name="txtIdDistritoRep_Cob" size="5" class="tdCent"/>
                                    <input type="hidden"  id="txtIdDistritoRep_Cob_H" name="txtIdDistritoRep_Cob_H"/>
                                    <input type="text"  id="txtDescDistritoRep_Cob" name="txtDescDistritoRep_Cob" size="15"  readonly/>
                                </div>
                            </td>
                            <td>
                                <div id="divPDCob23"  class="divReporteCob inLine">(*)SECTOR
                                    <input type="text"  id="txtIdSectorRep_Cob" name="txtIdSectorRep_Cat" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescSectorRep_Cob" name="txtDescSectorRep_Cat" size="18"  readonly />
                                </div>
                            </td>
                            <td>
                                <div id="divPDCob24"  class="divReporteCob inLine">(*)CICLO
                                    <input type="text"  id="txtIdCicloRep_Cob" name="txtIdCicloRep_Cob" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescCicloRep_Cob" name="txtDescCicloRep_Cob" size="15"  readonly/>
                                </div>
                            </td>
                        </tr>
                    </table>
                </div>
                <br>
                <div id="div_Rep_Cob_7" class="divReporteCob w100 tdCent" >
<!--                    <table class="w100" align="center">
                        <tr>
                            <td class="w100">-->
                                <div  id="divPDCob70"  class="divReporteCob inLine w90" ><div class="inLineBlock w90 tdIzq"><b>SUMINISTROS FILTRADOS POR :</b><br /><hr /></div>
                                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                </div>
                                <br/>
                                <div id="divPDCob71"  class="divReporteCob inLine"><div class="inLineBlock tdIzq w20">(*)ESTADO DEL PREDIO </div>
                                    <input type="text"  id="txtIdEstadoPredioRep_Cob" name="txtIdEstadoPredioRep_Cob" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescEstadoPredioRep_Cob" name="txtDescEstadoPredioRep_Cob" readonly />
                                </div>                                
                                <div  id="divPDCob72"  class="divReporteCob inLine"><div class="inLineBlock tdIzq w20">(*)SIT. CONEXI&Oacute;N AGUA </div>
                                    <input type="text"  id="txtIdSitAguaRep_Cob" name="txtIdSitAguaRep_Cob" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescSitAguaRep_Cob" name="txtDescSitAguaRep_Cob" readonly />                        
                                </div>
                                <br/>
                                <div  id="divPDCob73"  class="divReporteCob inLine"><div class="inLineBlock tdIzq w20">(*)CLASE CATEGOR&iacuteA </div>
                                    <input type="text"  id="txtIdClaseCategoriaRep_Cob" name="txtIdClaseCategoriaRep_Cob" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDesClaseCategoriaRep_Cob" name="txtDesClaseCategoriaRep_Cob" readonly />                        
                                </div> 
                                <div  id="divPDCob74"  class="divReporteCob inLine"><div class="inLineBlock tdIzq w20">(*)CONVENIO </div>
                                    <input type="text"  id="txtIdModoConvenioRep_Cob" name="txtIdModoConvenioRep_Cob" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDesModoConvenioRep_Cob" name="txtDesModoConvenioRep_Cob" readonly />                        
                                </div> 
<!--                            </td>                            
                        </tr>
                    </table>-->
                    <br/>
                </div>
                <div id="div_Rep_Cob_1" class="divReporteCob w100 tdCent" >
                    <table class="w100" align="center">
                        <tr>
                            <td class="w100">
                                <div id="divPDCob11"  class="divReporteCob inLine">                                                                        
                                    (*)MES
                                    <input id="txt_id_mes_REP_COB" type="text" name="txt_id_mes_REP_COB" class="w5 textUpper tdCent" />
                                    <input id="txt_desc_mes_REP_COB" type="text" name="txt_desc_mes_REP_COB" class="textUpper " readonly/> 
                                    &nbsp;&nbsp;
                                    (*)AÑO
                                    <input id="txt_id_anio_REP_COB" type="text" name="txt_id_anio_REP_COB" class="w5 textUpper tdCent" />
                                    <input id="txt_desc_anio_REP_COB" type="text" name="txt_desc_anio_REP_COB" class="textUpper " readonly/>
                                    &nbsp;&nbsp;
                                    <div id="divPDCob12"  class="divReporteCob inLine">
                                        (*)TIPO DE PAGO
                                        <input type="text" id="txtIdTipoPago_REP_COB" name="txtIdTipoPago_REP_COB"  maxlength="4"  class="textUpper tdCent" size="5" />  
                                        <input type="text" id="txtDescTipoPago_REP_COB" name="txtDescTipoPago_REP_COB" maxlength="10" readonly=""  class="textUpper" disabled/>
                                    </div>
                                    &nbsp;&nbsp;
                                    <div id="divPDCob13"  class="divReporteCob inLine">
                                        (*)GRUPO
                                        <input type="text" id="txtIdGrupo_REP_COB" name="txtIdGrupo_REP_COB"  maxlength="4"  class="textUpper tdCent" size="5" />  
                                        <input type="text" id="txtDescGrupo_REP_COB" name="txtDescGrupo_REP_COB" maxlength="10" readonly=""  class="textUpper"/>
                                    </div>
                                </div>                                
                            </td>                            
                        </tr>
                    </table>
                    <br/>
                </div>
                
                <div id="div_RepCobTipoDocumento"  class="divReporteCob w90 tdCent">
                    <table class="w90" align="center">
                        <tr>
                            <td class="w30">
                                <div class="inLineBlock  tdCent">(*)TIPO DOCUMENTO : </div> 
                                <input type="text" id="txtIdTipoDocumento_REP_COB" name="txtIdTipoDocumento_REP_COB"  maxlength="4"  class="textUpper tdCent" size="4" />  
                                <input type="text" id="txtDescTipoDocumento_REP_COB" name="txtDescTipoDocumento_REP_COB" maxlength="10" readonly="" size="18" class="textUpper"/>
                            </td>
                            <td class="w30">
                                <div class="inLineBlock  tdCent">(*)N&Uacute;MERO DOCUMENTO : </div>  <input type="Text" id="txt_numeroDocumentoRep_Cob" size="15" maxlength="15"  class="tdCent" name="txt_numeroDocumentoRep_Cob"/><br>                    
                            </td> 
                        </tr>
                    </table>
                </div> 
                <div id="div_Rep_Cob_3"  class="divReporteCob w90 tdCent">
                    <table class="w90" align="center">
                        <tr>
                            <td class="w30">
                                <div class="inLineBlock  tdCent">(*)DESDE : </div>  <input type="Text" id="txt_fechaInicioRep_Cob" size="23"  class="tdCent" name="txt_fechaInicioRep_Cob" readonly />
                            </td>
                            <td class="w30">
                                <div class="inLineBlock  tdCent">(*)HASTA : </div>  <input type="Text" id="txt_fechaFinRep_Cob" size="23"   class="tdCent" name="txt_fechaFinRep_Cob" readonly/><br>                    
                            </td> 
                        </tr>
                    </table>
                </div>                             
                <div id="div_Rep_Cob_4"  class="divReporteCob tdIzq inLine w100">(*)SUMINISTRO  : <input type="Text" id="txt_numInscripcionRep_Cob"  name="txt_numInscripcionRep_Cob" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" value="" size="40"  placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/></div>
                <div id="div_Rep_Cob_5"  class="divReporteCob tdIzq inLine w100">(*)PROGRAMA CORTES  : <input type="Text" id="txt_numProgCorteRep_Cob"  name="txt_numProgCorteRep_Cob" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" value="" size="15"  /></div>
                <div id="div_Rep_Cob_8"  class="divReporteCob tdIzq inLine w100">(*)NUM RECLAMO  : <input type="Text" id="txt_numReclamoRep_Cob"  name="txt_numReclamoRep_Cob" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" value="" size="15"  /></div>
                <div id="div_Rep_Cob_20"  class="divReporteCob tdIzq inLine w100">(*)NUM CONVENIO  : <input type="Text" id="txt_numConvenioRep_Cob"  name="txt_numConvenioRep_Cob" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" value="" size="15"  /></div>
                <div id="div_Rep_Cob_FacturacionSeisMeses" class="divReporteCob">
                    <input type="checkbox" id="chkFactSeisMeses_cob" name="chkFactSeisMeses_cob" value="0" class="tdMid" /><label for="chkFactSeisMeses_cob" class="tdMid">Ver Importes facturados últimos seis meses</label>
                </div>
                <div id="divRepImpedimentos_Rep_Cob" class="divReporteCob  w75 tdCent">
                    <table class="w90" align="center">
                        <tr>
                            <td>
                                <label for="txtIdTipoImpedimento_Rep_Cob"> IMPEDIMENTO</label>
                                <input type="text" id="txtIdTipoImpedimento_Rep_Cob" name="txtIdTipoImpedimento_Rep_Cob" size="3" class="textUpper " autofocus />
                                <input type="text" id="txtDescTipoImpedimento_Rep_Cob" name="txtDescTipoImpedimento_Rep_Cob" size="35" class="textUpper " readonly />
                            </td>
                        </tr>
                    </table>
                </div>
                <div id="div_Rep_Cob_6" class="divPD_CheckExcelCob divReporteCob">
                    <input type="checkbox" id="chkExcel_cob" name="chkExcel_cob" value="0" class="tdMid" /><label for="chkExcel_cob" class="tdMid">Exportar en excel</label>
                </div>
                <div id="div_Rep_Cob_Word" class="divPD_CheckWordCob divReporteCob">
                <input type="checkbox" id="chkWord_cob" name="chkWord_cob" value="0" class="tdMid"/><label for="chkWord_cob" class="tdMid">Exportar en Word</label>
                </div>
                <br/>
                <div class="tdDer w85">
                    <button type="button" id="btnGenerarREP_COB" class="tdCent" name="btnGenerarREP_COB" onclick="return generarReporte_COB();" >GENERAR REPORTE</button>
                    <input style="display: none" type="radio" id="txtHHHCobRep_Cob" name="bMacREP_COB"/>
                </div>
            </div>            
        </form>
        <input type="hidden"  id="txtIdTablaREP_COB" name="txtIdTablaREP_COB"/>
    </div>
</div>
<script type="text/javascript">
    var listaProvincias = ${listaProvincias};
    var usuarioProvincia = ${usuarioProvincia};
    var usuarioDistrito = ${usuarioDistrito};
    var listaAccionesCR_Rep_Cob = ${listaAcciones};//1 Cortes - 2 Reaperturas
    var listaTipoDocumentoCR_Rep_Cob = ${listaTipoDocumento};
    var listaImpedimentosTemporales_Rep_Cob = ${listaImpedimentosTemporales};//1 Cortes - 2 Reaperturas
    $(document).ready(function () {
        var mydataReportesCobranza = [
            <security:authorize access="hasAuthority('PERFIL_COB_REPORTE_01')">
            {
                id: "1",
                num: "1",
                invdate: "Recibos de Facturaci&oacute;n por tipo de pago",
                name: "<input  type=radio id=b1REP_COB name=bREP_COB value='1' onclick='habilitar_COB()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_REPORTE_02')">
            {
                id: "2",
                num: "2",
                invdate: "Facturaci&oacute;n a cargo de la EPS SEDACUSCO",
                name: "<input  type=radio id=b2REP_COB name=bREP_COB value='2' onclick='habilitar_COB()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_REPORTE_03')">
            {
                id: "3",
                num: "3",
                invdate: "Facturaci&oacute;n por grupos",
                name: "<input  type=radio id=b3REP_COB name=bREP_COB value='3' onclick='habilitar_COB()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_REPORTE_04')">
            {
                id: "4",
                num: "4",
                invdate: "Suministros con Facturaci&oacute;n Cortada",
                name: "<input  type=radio id=b4REP_COB name=bREP_COB value='4' onclick='habilitar_COB()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_REPORTE_05')">
            {
                id: "5",
                num: "5",
                invdate: "Hist&oacute;rico Cortes/Reaperturas Por Suministro",
                name: "<input  type=radio id=b5REP_COB name=bREP_COB value='5' onclick='habilitar_COB()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_REPORTE_06')">
            {
                id: "6",
                num: "6",
                invdate: "Control de Programa de Cortes Por Periodo",
                name: "<input  type=radio id=b6REP_COB name=bREP_COB value='6' onclick='habilitar_COB()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_REPORTE_07')">
            {
                id: "7",
                num: "7",
                invdate: "Control de Programa de Cortes Por N\xB0 Programa",
                name: "<input  type=radio id=b7REP_COB name=bREP_COB value='7' onclick='habilitar_COB()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_REPORTE_08')">
            {
                id: "8",
                num: "8",
                invdate: "Control de Programa de Cortes Por Fechas",
                name: "<input  type=radio id=b8REP_COB name=bREP_COB value='8' onclick='habilitar_COB()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_REPORTE_09')">
            {
                id: "9",
                num: "9",
                invdate: "Datos de suministros para INFOCORP",
                name: "<input  type=radio id=b9REP_COB name=bREP_COB value='9' onclick='habilitar_COB()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_REPORTE_10')">
            {
                id: "10",
                num: "10",
                invdate: "PROGRAMA DE CORTES POR LOCALIDAD - PERIODO",
                name: "<input  type=radio id=b10REP_COB name=bREP_COB value='10' onclick='habilitar_COB()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_REPORTE_11')">
            {
                id: "11",
                num: "11",
                invdate: "RESUMEN DE PROGRAMA DE CORTES POR LOCALIDAD - PERIODO",
                name: "<input  type=radio id=b11REP_COB name=bREP_COB value='11' onclick='habilitar_COB()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_REPORTE_12')">
            {
                id: "12",
                num: "12",
                invdate: "HISTORIAL DE PROGRAMAS DE CORTE POR SUMINISTRO",
                name: "<input  type=radio id=b12REP_COB name=bREP_COB value='12' onclick='habilitar_COB()'/>"        
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_REPORTE_13')">
            {
                id: "13",
                num: "13",
                invdate: "REPORTE DE CORTES/REAPERTURAS POR PER\xCDODO",
                name: "<input  type=radio id=b13REP_COB name=bREP_COB value='13' onclick='habilitar_COB()'/>"        
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_REPORTE_14')">
            {
                id: "14",
                num: "14",
                invdate: "SUMINISTROS CON IMPEDIMENTO TEMPORAL",
                name: "<input  type=radio id=b14REP_COB name=bREP_COB value='14' onclick='habilitar_COB()'/>"        
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_REPORTE_15')">
            {
                id: "15",
                num: "15",
                invdate: "SUMINISTROS QUE HAN CAMBIADO SITUACI\xD3N DE CONEXI\xD3N Y/O ESTADO FACTURACI\xD3N (SIN PROGRAMA DE CORTES)",
                name: "<input  type=radio id=b15REP_COB name=bREP_COB value='15' onclick='habilitar_COB()'/>"        
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_REPORTE_16')">
            {
                id: "16",
                num: "16",
                invdate: "INFORME DE LAS INCIDENCIAS DE FACTURACI\xD3N",
                name: "<input  type=radio id=b16REP_COB name=bREP_COB value='16' onclick='habilitar_COB()'/>"        
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_REPORTE_17')">
            {
                id: "17",
                num: "17",
                invdate: "HIST\xD3RICO DE COBRANZA EN TIEMPO REAL",
                name: "<input  type=radio id=b17REP_COB name=bREP_COB value='17' onclick='habilitar_COB()'/>"        
            },
            </security:authorize>    
            <security:authorize access="hasAuthority('PERFIL_COB_REPORTE_18')">
            {
                id: "18",
                num: "18",
                invdate: "INFORME DE INCIDENCIAS DE FACTURACI\xD3N",
                name: "<input  type=radio id=b18REP_COB name=bREP_COB value='18' onclick='habilitar_COB()'/>"        
            },
            </security:authorize>    
            <security:authorize access="hasAuthority('PERFIL_COB_REPORTE_19')">
            {
                id: "19",
                num: "19",
                invdate: "DOCUMENTOS EMITIDOS POR TIPO DOCUMENTO SOLICITANTE",
                name: "<input  type=radio id=b19REP_COB name=bREP_COB value='19' onclick='habilitar_COB()'/>"        
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_REPORTE_20')">
            {
                id: "20",
                num: "20",
                invdate: "RESUMEN DE FACTURACI\xD3N Y PAGO DE CUOTAS DE CONVENIO",
                name: "<input  type=radio id=b20REP_COB name=bREP_COB value='20' onclick='habilitar_COB()'/>"        
            }
            </security:authorize>
        ];
        after_ready_cob_reportes(${listaTipoPagoRecibo},${listaAnio},${listaMes}, '${fechaActual.getFecha()}', ${listaGrupos}, ${listaEstadoPredio}, ${listaSituacionAgua}, ${listaClaseCategoria}, ${listaModoConvenio},mydataReportesCobranza);
    });
</script>



