<%-- 
    Document   : rec_reportes
    Created on : 16/08/2012, 09:59:54 AM
    Author     : pk
--%>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<div>
    <div class="toggler">
        <form action=""  name="formREP_REC" method="post" id="formREP_REC">
            <div  id="effect"  class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">Reportes de Recaudaci&oacute;n</p>                
                <br/>
                <div align="center" >
                    <table id="list48REP_REC" ></table>
                    <div id="plist48REP_REC"></div>
                </div>

                <p class="titulo1 ui-widget-header ui-corner-all">Par&Aacute;metros del reporte</p>
                <div id="mensaje_REC_REP" class="mensaje tdCent"></div>

                <input type="hidden" id="Dni_Usuario_Rec" name="Dni_Usuario" value="${usuarioLogueadoDNI}">
                <input type="hidden" id="Usuario_Logueado_Rec" name="Usuario_Logueado_Rec" value="${usuarioLogueado}">
                <input type="hidden" id="Usuario_Zonal_Rec" name="Usuario_Zonal_Rec" value="${usuarioZonal}">

                <div id="div_Rep_Rec_1" class="divReporteRec w100" >
                    <table class="tdCent w80">
                        <tr>
                            <td > 
                                <div  class=" inLine tdIzq"><span >&nbsp;&nbsp;(*)PROVINCIA </span><br/>
                                    <input type="text"  id="txtIdProvinciaRep_REC" name="txtIdProvinciaRep_REC" size="5" class="tdCent"/>
                                    <input type="hidden"  id="txtIdProvinciaRep_REC_H" name="txtIdProvinciaRep_REC_H"/>
                                    <input type="text"  id="txtDescProvinciaRep_REC" name="txtDescProvinciaRep_REC" size="15" readonly />
                                </div>
                            </td>
                            <td> 
                                <div class="inLine tdIzq"><span >&nbsp;&nbsp;(*)DISTRITO </span><br/>
                                    <input type="text"  id="txtIdDistritoRep_REC" name="txtIdDistritoRep_REC" size="5" class="tdCent"/>
                                    <input type="hidden"  id="txtIdDistritoRep_REC_H" name="txtIdDistritoRep_REC_H"/>
                                    <input type="text"  id="txtDescDistritoRep_REC" name="txtDescDistritoRep_Rec" size="15"  readonly/>
                                </div>  
                            </td>                       
                        </tr>

                    </table>
                </div>
                <div id="div_Rep_Rec_2" class="divReporteRec">
                    <table class="w80">
                        <tr>
                            <td>
                                <div id="divRR20" class="divReporteRec tdCent">
                                    <div class="inLineBlock tdIzq">
                                        (*)FECHA
                                        <input type="text" id="txt_fechaInicioRep_REC"  name="txt_fechaInicioRep_REC" class="tdCent"/>
                                    </div>   
                                </div> 
                            </td>
                            <td>                                
                                <div id="divRR21" class="divReporteRec tdCent">
                                    <div class="inLineBlock tdIzq" >
                                        (*)DNI RECAUDADOR
                                        <input type="text" id="txt_DNIRecauRep_REC"  name="txt_DNIRecauRep_REC" size="10" class="tdCent" /> 
                                        <input type="text" id="txt_NombresRecauRep_REC"  name="txt_NombresRecauRep_REC" size="35" readonly="" /> 
                                    </div>                                      
                                </div>
                                <div id="divRR23" class="divReporteRec tdCent">
                                    <div class="inLineBlock tdIzq" >
                                        (*)OFICINA
                                        <input type="text"  id="txt_IdOficinaRep_REC" name="txt_IdOficinaRep_REC" size="5" class="tdCent"/>
                                        <input type="text" id="txt_DesOficinaRep_REC"  name="txt_DesOficinaRep_REC" size="25" readonly=""/> 
                                    </div>                                    
                                </div>
                            </td>
                        </tr>
                    </table>
                    <br/>
                </div>           
                <div id="div_Rep_Rec_3" class="divReporteRec">
                    (*) FECHA PROCESO&nbsp;&nbsp;
                    <input type="text" id="txt_fechaProcesoRep_REC"  name="txt_fechaProcesoRep_REC" class="tdCent" size="25" readonly/>
                </div>
                <div id="div_Rep_Rec_4" class="divReporteRec w100" >
                    <table class="tdCent w80">
                        <tr>
                            <td > 
                                <div class="inLine tdIzq" id="divOficinaRep_Rec"><span >&nbsp;&nbsp;(*)OFICINA </span><br/>
                                    <input type="text"  id="txtIdOficinaRep_Rec" name="txtIdOficinaRep_Rec" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescOficinaRep_Rec" name="txtDescOficinaRep_Rec" size="20" readonly />
                                </div>
                            </td>
                            <td id="divComplementosRec"> 
                                <div class="inLine tdIzq divComplementoOficRep_Rec" id="divCarRep_Rec"><span >&nbsp;&nbsp;(*)CAR </span><br/>
                                    <input type="text"  id="txtIdCarRep_Rec" name="txtIdCarRep_Rec" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescCarRep_Rec" name="txtDescCarRep_Rec" size="20"  readonly/>
                                </div>  
                                <div class="inLine tdIzq divComplementoOficRep_Rec" id="divEstadoVoucherRep_Rec"><label for="txtIdEstVoucherRep_Rec">&nbsp;&nbsp;(*)ESTADO VOUCHER </label><br/>
                                    <input type="text"  id="txtIdEstVoucherRep_Rec" name="txtIdEstVoucherRep_Rec" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescEstVoucherRep_Rec" name="txtDescEstVoucherRep_Rec" size="20"  readonly/>
                                </div>  
                                <div class="inLine tdIzq divComplementoOficRep_Rec" id="divFechaRecaudacionRep_Rec"><label for="txtFechaRecaudacionRep_Rec">&nbsp;&nbsp;(*)FECHA RECAUDACI&Oacute;N </label><br/>
                                    <input type="text"  id="txtFechaRecaudacionRep_Rec" name="txtFechaRecaudacionRep_Rec" class="tdCent" maxlength="10" size="25" placeholder="dd/mm/yyyy"/>
                                </div>
                                <br/>
                            </td>
                        </tr>
                    </table>
                </div>
                <div id="div_Rep_Rec_5" class="divReporteRec w100" >
                    <table class="tdCent w80">
                        <tr>
                            <td > 
                                <div  class=" inLine tdIzq"><span >&nbsp;&nbsp;(*)MES </span><br/>
                                    <input type="text"  id="txtIdMesRep_Rec" name="txtIdMesRep_Rec" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescMesRep_Rec" name="txtDescMesRep_Rec" size="20" readonly />
                                </div>
                            </td>
                            <td> 
                                <div class="inLine tdIzq"><span >&nbsp;&nbsp;(*)A&Ntilde;O </span><br/>
                                    <input type="text"  id="txtIdAnioRep_Rec" name="txtIdAnioRep_Rec" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescAnioRep_Rec" name="txtDescAnioRep_Rec" size="20"  readonly/>
                                </div>  
                            </td>
                        </tr>

                    </table>                    
                </div>      
                <div id="div_Rep_Rec_7" class="divReporteRec w100" >
                    <table class="tdCent w80">
                        <tr>
                            <td > 
                                <div id="div_IdEntFinancieraRep_Rec" class=" inLine tdIzq divReporteRec"><label for="txtIdEntFinancieraRep_Rec">&nbsp;&nbsp;(*)ENTIDAD FINANCIERA </label><br/>
                                    <input type="text"  id="txtIdEntFinancieraRep_Rec" name="txtIdEntFinancieraRep_Rec" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescEntFinancieraRep_Rec" name="txtDescEntFinancieraRep_Rec" size="30" readonly />
                                </div>
                            </td>
                            <td> 
                                <div id="div_FechaPlanillaRep_Rec" class="inLine tdIzq divReporteRec"><label for="txtFechaPlanillaRep_Rec">&nbsp;&nbsp;(*)FECHA PLANILLA </label><br/>
                                    <input type="text"  id="txtFechaPlanillaRep_Rec" name="txtFechaPlanillaRep_Rec" class="tdCent" maxlength="10" size="25" placeholder="dd/mm/yyyy"/>
                                </div>  
                            </td>
                        </tr>

                    </table>                    
                </div>      
                <div id="div_Rep_Rec_8" class="divReporteRec w100" >
                    <table class="tdCent w80">
                        <tr>
                            <td> 
                                <div  class=" inLine tdIzq"><span >&nbsp;&nbsp;(*)MES </span><br/>
                                    <input type="text"  id="txtIdMesNuevoRep_Rec" name="txtIdMesNuevoRep_Rec" size="3" class="tdCent"/>
                                    <input type="text"  id="txtDescMesNuevoRep_Rec" name="txtDescMesNuevoRep_Rec" size="15" readonly />
                                </div>
                            </td>
                            <td> 
                                <div class="inLine tdIzq"><span >&nbsp;&nbsp;(*)A&Ntilde;O </span><br/>
                                    <input type="text"  id="txtIdAnioNuevoRep_Rec" name="txtIdAnioNuevoRep_Rec" size="3" class="tdCent"/>
                                    <input type="text"  id="txtDescAnioNuevoRep_Rec" name="txtDescAnioNuevoRep_Rec" size="7"  readonly/>
                                </div>  
                            </td>
                            <td> 
                                <div  class=" inLine tdIzq"><label for="txtIdEntFinancieraNuevoRep_Rec">&nbsp;&nbsp;(*)ENTIDAD FINANCIERA </label><br/>
                                    <input type="text"  id="txtIdEntFinancieraNuevoRep_Rec" name="txtIdEntFinancieraNuevoRep_Rec" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescEntFinancieraNuevoRep_Rec" name="txtDescEntFinancieraNuevoRep_Rec" size="25" readonly />
                                </div>
                            </td>
                        </tr>
                    </table>                    
                </div>      
                <div id="div_Rep_Rec_9" class="divReporteRec w100" >
                    <table class="tdCent w80">
                        <tr>
                            <td> 
                                <div  class=" inLine tdIzq"><span >&nbsp;&nbsp;(*)C&Oacute;DIGO GENERADO </span>
                                    <input type="text"  id="txtCodigoGeneradoRep_Rec" name="txtCodigoGeneradoRep_Rec" size="15" class="tdCent textUpper" onkeyup="verificarExpresionOnKeyUp('#txtCodigoGeneradoRep_Rec', '^((T|C)|(TR|CH)|(TR|CH)\\d{1,6})$');"/>
                                </div>
                            </td>
                        </tr>
                    </table>                    
                </div>      
                <br>
                <div id="div_Rep_Rec_OperacionFinaciera" class="divReporteRec  w75 tdCent">
                    <table width="95%" cellspacing="5">
                        <tr>
                            <td>
                                <label for="txtIdOperacionFinancieraRep_Rec">(*) OPERACI&Oacute;N</label>
                                <input type="text" id="txtIdOperacionFinancieraRep_Rec" name="txtIdOperacionFinancieraRep_Rec" size="3" class="textUpper tdCent" autofocus />
                                <input type="text" id="txtDescOperacionFinancieraRep_Rec" name="txtDescOperacionFinancieraRep_Rec" size="15" class="textUpper " readonly />
                            </td>
                            <td>
                                <label for="txtSuministroRep_Rec">(*) SUMINISTRO</label>
                                <input type="text" id="txtSuministroRep_Rec" name="txtSuministroRep_Rec" size="15" class="textUpper tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ. AVANZ. F3"/>
                            </td>
                        </tr>
                    </table>
                </div>
                <br>
                <div id="div_Rep_Rec_Accion" class="divReporteRec  w75 tdCent">
                    <table width="95%" cellspacing="5">
                        <tr>
                            <td>
                                <label for="txtIdAccionRep_Rec">(*) OPERACI&Oacute;N</label>
                                <input type="text" id="txtIdAccionRep_Rec" name="txtIdAccionRep_Rec" size="3" class="textUpper tdCent" autofocus />
                                <input type="text" id="txtDescAccionRep_Rec" name="txtDescAccionRep_Rec" size="15" class="textUpper " readonly />
                            </td>
                        </tr>
                    </table>
                </div>
                <br>
                <div id="div_Rep_Rec_Fechas" class="divReporteRec w100">
                    <table class="tdCent w80">
                        <tr>
                            <td> 
                                <div  class=" inLine tdIzq"><span >&nbsp;&nbsp;(*) DESDE  </span>
                                    <input type="text"  id="txtFechaInicioRep_Rec" name="txtFechaInicioRep_Rec" class="tdCent" maxlength="10" size="20" placeholder="dd/mm/yyyy"/>
                                </div>
                            </td>
                            <td> 
                                <div  class=" inLine tdIzq"><span >&nbsp;&nbsp;(*) HASTA </span>
                                    <input type="text"  id="txtFechaFinRep_Rec" name="txtFechaFinRep_Rec" class="tdCent" maxlength="10" size="20" placeholder="dd/mm/yyyy"/>
                                </div>
                            </td>
                        </tr>
                    </table>                    
                </div> 
                <div id="divChkMontoDisponibleRep_Rec"  class="divReporteRec tdIzq inLine"><input type="checkbox" id="chkSoloConMontoDisponibleRep_Rec" name="chkSoloConMontoDisponibleRep_Rec" value="1" class="tdMid"/><label for="chkSoloConMontoDisponibleRep_Rec" class="tdMid">VER SOLO CON MONTO DISPONIBLE</label></div><br />

                <br>
                <div id="div_Rep_Rec_TicketDeposito" class="divReporteRec w100" >
                    <table class="tdCent w80">
                        <tr>
                            <td> 
                                <div  class=" inLine tdIzq"><span >&nbsp;&nbsp;(*) TICKET DE DEP&Oacute;SITO</span>
                                    <input type="text"  id="txtTicketDepositoRep_Rec" name="txtTicketDepositoRep_Rec" size="15" class="tdCent textUpper"/>
                                </div>
                            </td>
                        </tr>
                    </table>                    
                </div>      
                <br>
                <div id="div_Rep_Rec_EstadoAfiliacion" class="divReporteRec w100" >
                    <table class="tdCent w80">
                        <tr>
                            <td> 
                                <div class="inLine tdIzq" id="divEstadoAfiliacionRep_Rec"><span >&nbsp;&nbsp;(*) ESTADO AFILIACI&Oacute;N </span><br/>
                                    <input type="text"  id="txtIdEstadoAfiliacionRep_Rec" name="txtIdEstadoAfiliacionRep_Rec" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescEstadoAfiliacionRep_Rec" name="txtDescEstadoAfiliacionRep_Rec" size="25" readonly />
                                </div>
                            </td>
                        </tr>
                    </table>                    
                </div> 
                <br>
                <div id="div_Rep_Rec_Excel" class="divPD_CheckExcel divReporteRec">
                    <input type="checkbox" id="chkExcelRep_Rec" name="chkExcelRep_Rec" value="0" class="tdMid" /><label for="chkExcelRep_Rec" class="tdMid">Exportar en excel</label>
                </div>
                <div class="tdDer w85">
                    <button type="button" id="btnGenerarREP_REC" name="btnGenerarREP_REC" onclick="return generarReporteREC();" disabled >GENERAR REPORTE</button>
                </div>
            </div>            
        </form>
    </div>
</div>
<script type="text/javascript">
    var listaProvincias = ${listaProvincias};
    var usuarioProvincia = ${usuarioProvincia};
    var usuarioDistrito = ${usuarioDistrito};
    var listaOficinas = ${listaOficinasRecaudacion};
    var listaAnio = ${listaAnio};
    var listaMes = ${listaMes};
    var listaEstVouchers = ${listaEstadosVouchers};
    var listaBancos = ${listaBancos};
    var fechaActualReportesREC = '${fechaActual.getFecha()}';
    var listaOperacionFinanciera = ${listaOperacionFinanciera};
    var listaEstadoAfiliacionVisanet = ${listaEstadoAfiliacionVisanet};
    var listaRecaudadores = ${listaRecaudadores};
    $(document).ready(function () {
    var mydataReportesRecaudacion = [
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_01')">
    {
    id: "1",
            invdate: "Resumen de recaudaci&oacute;n parcial por cajero",
            name: "<input  type=radio id=b1REP_REC name=bREP_REC value='1' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_02')">
    {
    id: "2",
            invdate: "Resumen de recaudaci&oacute;n parcial por oficina",
            name: "<input  type=radio id=b2REP_REC name=bREP_REC value='2' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_03')">
    {
    id: "3",
            invdate: "Resumen de recaudaci&oacute;n por Entidades Financieras",
            name: "<input  type=radio id=b3REP_REC name=bREP_REC value='3' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_04')">
    {
    id: "4",
            invdate: "Tickets recaudados por CAR",
            name: "<input  type=radio id=b4REP_REC name=bREP_REC value='4' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_05')">
    {
    id: "5",
            invdate: "Vouchers Bancarios de Dep\xF3sitos Comerciales Por Estado",
            name: "<input type=radio id=b5REP_REC name=bREP_REC value='5' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_06')">
    {
    id: "6",
            invdate: "Resumen de Cobranza y Dep\xF3sitos Comerciales Por Oficina",
            name: "<input type=radio id=b6REP_REC name=bREP_REC value='6' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_07')">
    {
    id: "7",
            invdate: "Planilla de Pagos reportada por Bancos",
            name: "<input type=radio id=b7REP_REC name=bREP_REC value='7' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_08')">
    {
    id: "8",
            invdate: "CONTROL DE PLANILLAS DE BANCOS POR MES",
            name: "<input type=radio id=b8REP_REC name=bREP_REC value='8' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_09')">
    {
    id: "9",
            invdate: "REPORTE DE CIERRE DE CAJEROS POR FECHA",
            name: "<input type=radio id=b9REP_REC name=bREP_REC value='9' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_10')">
    {
    id: "10",
            invdate: "REPORTE DE PAGOS POR CHEQUE/TRANSFERENCIA",
            name: "<input type=radio id=b10REP_REC name=bREP_REC value='10' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_11')">
    {
    id: "11",
            invdate: "CHEQUES/TRANSFERENCIAS POR FECHA DE REGISTRO",
            name: "<input type=radio id=b11REP_REC name=bREP_REC value='11' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_12')">
    {
    id: "12",
            invdate: "PAGOS/FACTURACIONES DE SUMINISTRO",
            name: "<input type=radio id=b12REP_REC name=bREP_REC value='12' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_13')">
    {
    id: "13",
            invdate: "PLANILLA DE PAGOS REPORTADA POR BANCOS RANGO DE FECHAS",
            name: "<input type=radio id=b13REP_REC name=bREP_REC value='13' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_14')">
    {
    id: "14",
            invdate: "REPORTE DE PAGOS POR TICKET DE DEP\xD3SITO",
            name: "<input type=radio id=b14REP_REC name=bREP_REC value='14' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_15')">
    {
    id: "15",
            invdate: "USUARIOS PAGO PROGRAMADO VISANET(D\xC9BITO AUTOM\xC1TICO)",
            name: "<input type=radio id=b15REP_REC name=bREP_REC value='15' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_16')">
    {
    id: "16",
            invdate: "TICKETS DE PAGO POR RECAUDADOR",
            name: "<input type=radio id=b16REP_REC name=bREP_REC value='16' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_17')">
    {
    id: "17",
            invdate: "FACTURACI\xD3N/RECAUDACI\xD3N DE DOCUMENTOS CON CONCEPTO VMA",
            name: "<input type=radio id=b17REP_REC name=bREP_REC value='17' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_18')">
    {
    id: "18",
            invdate: "NOTAS DE COBRANZA POR ANTICIPOS",
            name: "<input type=radio id=b18REP_REC name=bREP_REC value='18' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_19')">
    {
    id: "19",
            invdate: "DIFERENCIAS, TRANSFERENCIAS NO USADAS COMPLETAMENTE",
            name: "<input type=radio id=b19REP_REC name=bREP_REC value='19' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_20')">
    {
    id: "20",
            invdate: "PAGOS DE SUMINISTROS ESPECIALES POR PERIODO",
            name: "<input type=radio id=b20REP_REC name=bREP_REC value='20' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_21')">
    {
    id: "21",
            invdate: "CIERRE DE OFICINAS DE RECAUDACIÓN",
            name: "<input type=radio id=b21REP_REC name=bREP_REC value='21' onclick='habilitar_REC()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REPORTE_22')">
    {
    id: "22",
            invdate: "COBRANZA DE RECAUDADORES ELECTRONICOS",
            name: "<input type=radio id=b22REP_REC name=bREP_REC value='22' onclick='habilitar_REC()' />"
    }
    </security:authorize>
    ];
    after_ready_rec_reportes(fechaActualReportesREC, mydataReportesRecaudacion);
    });
</script>




