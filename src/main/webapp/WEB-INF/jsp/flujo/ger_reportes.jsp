<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>   
<div>
    <div class="toggler">        
        <form  name="formGerReportes" method="post" id="formGerReportes">
            <div id="effect"  class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">REPORTES GERENCIAL</p>
                <div align="center" >
                    <table id="list48GerReportes" ></table>
                    <div id="plist48GerReportes"></div>
                </div>
                <p class="titulo1 ui-widget-header ui-corner-all">Par&aacute;metros del REPORTE</p>
                <div  class="mensaje" id="msjGerReportes"> <span class="lbFracaso"></span> </div>
                <div  id="divGerReportesTipoNota"  class="divGerReportes inLine tdCent" >
                    <!--<div class="inLine">-->
                    <div class="inLineBlock tdDer w15">(*)TIPO NOTA</div>
                    <input type="text"  id="txtIdTipoNotaGerReportes" name="txtIdTipoNotaGerReportes" size="5" class="tdCent"/>
                    <input type="text"  id="txtDescTipoNotaGerReporte" name="txtDescTipoNotaGerReporte" readonly />
                    <!--</div>-->
                </div>
                <div  id="divGerReportesTipoBusquedaEmpresarial"  class="divGerReportes inLine tdCent" >
                    <!--<div class="inLine">-->
                    <div class="inLineBlock tdDer w15">(*)TIPO B&Uacute;SQUEDA</div>
                    <input type="text"  id="txtIdTipoBusquedaEmpresarialGerReportes" name="txtIdTipoBusquedaEmpresarialGerReportes" size="5" class="tdCent"/>
                    <input type="text"  id="txtDescTipoBusquedaEmpresarialGerReporte" name="txtDescTipoBusquedaEmpresarialGerReporte" readonly />
                    <!--</div>-->
                </div>
                <div  id="divGerReportesZonal"  class="divGerReportes w90 tdCent" >
                    <div class="inLine">
                        <div class="inLineBlock tdDer w20">(*)ZONAL</div>
                        <input type="text"  id="txtIdZonalGerReportes" name="txtIdZonalGerReportes" size="5" class="tdCent"/>
                        <input type="text"  id="txtDescZonalGerReporte" name="txtDescZonalGerReporte" readonly />
                    </div>
                </div>
                <div  id="divGerReportesLocalidad"  class="divGerReportes w90 tdCent" >
                    <div class="inLine">
                        <div class="inLineBlock tdDer w20">(*)LOCALIDAD</div>
                        <input type="text"  id="txtIdLocalidadGerReportes" name="txtIdLocalidadGerReportes" size="5" class="tdCent"/>
                        <input type="text"  id="txtDescLocalidadGerReporte" name="txtDescLocalidadGerReporte" readonly />
                    </div>
                </div>
                <div id="divGerReportesProvinciaDistrito" class="divGerReportes w90 tdCent" >
                    <table align="center" cellspacing="8">
                        <tr>
                            <td> 
                                <div id="divPD11_GerReportes"  class="divGerReportes inLine"><span align="center">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)PROVINCIA </span><br/>
                                    <input type="text"  id="txtIdProvinciaGerReportes" name="txtIdProvinciaGerReportes" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescProvinciaGerReportes" name="txtDescProvinciaGerReportes" size="15" readonly />
                                </div>
                            </td>
                            <td> 
                                <div id="divPD12_GerReportes"  class="divGerReportes inLine"><span align="center">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)DISTRITO </span><br/>
                                    <input type="text"  id="txtIdDistritoGerReportes" name="txtIdDistritoGerReportes" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescDistritoGerReportes" name="txtDescDistritoGerReportes" size="15"  readonly/>
                                </div>  
                            </td>
                            <td>
                                <div  id="divGerReportesSectOper_SE"  class="divGerReportes inLine" >
                                    <span align="center">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)SECTOR OPERACIONAL </span><br/>
                                    <input type="text"  id="txtIdSectOperGerReportes_SE" name="txtIdSectOperGerReportes_SE" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescSectOperGerReportes_SE" name="txtDescSectOperGerReportes_SE" readonly />
                                </div>
                            </td>
                        </tr>
                    </table>
                </div>
                <div id="divGerReportesAnioMes" class="divGerReportes  w90 tdCent">
                    <table width="95%">
                        <tr><td>
                                (*)MES
                                <input id="txtIdMesGerReportes" type="text" name="txtIdMesGerReportes" class="w5 textUpper " >
                                <input id="txtDescMesGerReportes" type="text" name="txtDescMesGerReportes" class="w15 textUpper " readonly>  
                                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)AÑO
                                <input id="txtIdAnioGerReportes" type="text" name="txtIdAnioGerReportes" class="w5 textUpper " >
                                <input id="txtDescAnioGerReportes" type="text" name="txtDescAnioGerReportes" class="w15 textUpper " readonly>                                        
                            </td>
                        </tr>                       
                    </table>
                </div>
                <div id="divGerReportesAnioMesRango" class="divGerReportes  w75 tdCent">
                    <table width="95%">
                        <tr><td> <strong>PERIODO INFERIOR&nbsp;&nbsp;</strong>
                                (*)MES
                                <input id="txtIdMesInicialGerReportes" type="text" name="txtIdMesInicialGerReportes" class="w5 textUpper " />
                                <input id="txtDescMesInicialGerReportes" type="text" name="txtDescMesInicialGerReportes" class="w20 textUpper " readonly />  
                                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)AÑO
                                <input id="txtIdAnioInicialGerReportes" type="text" name="txtIdAnioInicialGerReportes" class="w5 textUpper " />
                                <input id="txtDescAnioInicialGerReportes" type="text" name="txtDescAnioInicialGerReportes" class="w20 textUpper " readonly />                                        
                            </td>
                        </tr>
                        <tr><td> <strong>PERIODO SUPERIOR&nbsp;&nbsp;</strong>
                                (*)MES
                                <input id="txtIdMesFinalGerReportes" type="text" name="txtIdMesFinalGerReportes" class="w5 textUpper " />
                                <input id="txtDescMesFinalGerReportes" type="text" name="txtDescMesFinalGerReportes" class="w20 textUpper " readonly />  
                                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)AÑO
                                <input id="txtIdAnioFinalGerReportes" type="text" name="txtIdAnioFinalGerReportes" class="w5 textUpper " />
                                <input id="txtDescAnioFinalGerReportes" type="text" name="txtDescAnioFinalGerReportes" class="w20 textUpper " readonly /> 
                            </td>
                        </tr>                        
                    </table>
                </div> 
                <div id="divGerReportesFechaSola" class="divGerReportes  w90 tdCent">
                    <table width="95%">
                        <tr><td>
                                (*)FECHA
                                <input id="txtfechaSolaGerReportes" type="text" name="txtfechaSolaGerReportes" size="15" >
                            </td>
                        </tr>                       
                    </table>
                </div>
                <div id="divGerReportesFechas" class="divGerReportes  w90 tdCent">
                    <table width="90%" cellspacing="8">
                        <tr><td>
                                (*)FECHA INICIO&nbsp;
                                <input id="txtfechaInicioGerReportes" type="text" name="txtfechaInicioGerReportes" size="15" class="tdCent" >
                                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                (*)FECHA FIN&nbsp;
                                <input id="txtfechaFinGerReportes" type="text" name="txtfechaFinGerReportes" size="15" class="tdCent" >
                            </td>
                        </tr>                       
                    </table>
                </div>
                <div id="divGerReportesTipoServ" class="divGerReportes">
                    <label for="txtIdTipoServicioGerRep">(*) TIPO CONEXI&Oacute;N</label>
                    <input type="text" id="txtIdTipoServicioGerRep" name="txtIdTipoServicioGerRep" size="3" class="textUpper tdCent" autofocus />
                    <input type="text" id="txtDescTipoServicioGerRep" name="txtDescTipoServicioGerRep" size="18" class="textUpper " readonly />
                    <br>
                    <br>
                </div>
                <div id="divGerReportesSinFonavi" class="divGerReportes">
                    <input type="checkbox" id="chkSinFonaviRep_Ger" name="chkSinFonaviRep_Ger" value="0" /><label for="chkSinFonaviRep_Ger">SIN FONAVI</label>
                </div>
                <div id="divGerReportesExcel" class="divGerReportes">
                    <input type="checkbox" id="chkExcelRep_Ger" name="chkExcelRep_Ger" value="0" /><label for="chkExcelRep_Ger">Exportar en excel</label>
                </div>
                <div align="center">
                    <table width="85%" >
                        <tr>
                            <td align="right" >
                                <button type="button" id="btnGenerarGerReportes" align="right" name="btnGenerarGerReportes"  disabled onclick="return generarGerReportes();" > GENERAR REPORTE</button>
                            </td>
                        </tr>
                    </table>
                </div>
            </div>
        </form>
    </div>
</div>
<script type="text/javascript">
    var listaProvincias = ${listaProvinciasGenCarg};
    var usuarioProvincia = ${usuarioProvincia};
    var usuarioDistrito = ${usuarioDistrito};
    var fechaActualGerReportes = '${fechaActual.getFecha()}';
    $(document).ready(function() {
    var mydataReportesGerencial = [
    <security:authorize access="hasAuthority('PERFIL_GER_REPORTE_01')">
    {
    id:"1",
            invdate:"INGRESOS DIARIOS A NIVEL DE LOCALIDADES",
            name:"<input  type=radio id=b1GERREPORTES name=bGERREPORTES value='1' onclick='habilitarGerReportes()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_GER_REPORTE_02')">
    {
    id:"2",
            invdate:"INGRESOS DIARIOS A NIVEL EN LOCALIDADES",
            name:"<input  type=radio id=b2GERREPORTES name=bGERREPORTES value='2' onclick='habilitarGerReportes()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_GER_REPORTE_03')">
    {
    id:"3",
            invdate:"DETALLE VENTAS DE COLATERALES",
            name:"<input  type=radio id=b3GERREPORTES name=bGERREPORTES value='3' onclick='habilitarGerReportes()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_GER_REPORTE_04')">
    {
    id:"4",
            invdate:"TICKETS DE RECAUDACI\xd3N DE LOS CARS",
            name:"<input  type=radio id=b4GERREPORTES name=bGERREPORTES value='4' onclick='habilitarGerReportes()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_GER_REPORTE_05')">
    {
    id:"5",
            invdate:"INGRESO DIARIOS POR ZONALES - METAS COMERCIALES",
            name:"<input  type=radio id=b5GERREPORTES name=bGERREPORTES value='5' onclick='habilitarGerReportes()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_GER_REPORTE_06')">
    {
    id:"6",
            invdate:"DETALLE COBRANZA DIARIA POR ZONALES",
            name:"<input  type=radio id=b6GERREPORTES name=bGERREPORTES value='6' onclick='habilitarGerReportes()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_GER_REPORTE_07')">
    {
    id:"7",
            invdate:"AN\xc1LISIS DE RECAUDACI\xd3N SOBRE FACTURACI\xd3N",
            name:"<input  type=radio id=b7GERREPORTES name=bGERREPORTES value='7' onclick='habilitarGerReportes()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_GER_REPORTE_09')">
    {
    id:"9",
            invdate:"REPORTE PARA CONSISTENCIA DE SALDOS",
            name:"<input  type=radio id=b9GERREPORTES name=bGERREPORTES value='9' onclick='habilitarGerReportes()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_GER_REPORTE_10')">
    {
    id:"10",
            invdate:"FACTURACI\xD3N / COBRANZA POR CONCEPTOS DE FONAVI",
            name:"<input type=radio id=b10GERREPORTES name=bGERREPORTES value='10' onclick='habilitarGerReportes()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_GER_REPORTE_11')">
    {
    id:"11",
            invdate:"CONSUMOS EXTRAS POR PERIODO",
            name:"<input type=radio id=b11GERREPORTES name=bGERREPORTES value='11' onclick='habilitarGerReportes()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_GER_REPORTE_12')">
    {
    id:"12",
            invdate:"CONSULTAR CONEXIONES AGUA/DESAG\xDCE",
            name:"<input type=radio id=b12GERREPORTES name=bGERREPORTES value='12' onclick='habilitarGerReportes()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_GER_REPORTE_13')">
    {
    id:"13",
            invdate:"COMPARATIVO CONEXIONES AGUA ENTRE ESTAD\xCDSTICO Y PER\xCDODO ACTUAL",
            name:"<input type=radio id=b13GERREPORTES name=bGERREPORTES value='13' onclick='habilitarGerReportes()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_GER_REPORTE_14')">
    {
    id:"14",
            invdate:"COMPARATIVO RECAUDACI\xD3N DIARIA POR MESES",
            name:"<input type=radio id=b14GERREPORTES name=bGERREPORTES value='14' onclick='habilitarGerReportes()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_GER_REPORTE_15')">
    {
    id:"15",
            invdate:"PROMEDIO DE CONSUMO Y FACTURACI\xD3N",
            name:"<input type=radio id=b15GERREPORTES name=bGERREPORTES value='15' onclick='habilitarGerReportes()' />"
    },
    </security:authorize>    
    <security:authorize access="hasAuthority('PERFIL_GER_REPORTE_16')">
    {
    id:"16",
            invdate:"RECAUDACI\xD3N AGRUPADA POR PROVINCIA/DISTRITO DE CLIENTE Y RECAUDADOR/CAR/BANCO/OFICINA",
            name:"<input type=radio id=b16GERREPORTES name=bGERREPORTES value='16' onclick='habilitarGerReportes()' />"
    },
    </security:authorize>    
    <security:authorize access="hasAuthority('PERFIL_GER_REPORTE_17')">
    {
    id:"17",
            invdate:"RECAUDACI\xD3N AGRUPADA USANDO ESTRUCTURA DE FLUJO DE CAJA",
            name:"<input type=radio id=b17GERREPORTES name=bGERREPORTES value='17' onclick='habilitarGerReportes()' />"
    },
    </security:authorize>    
    <security:authorize access="hasAuthority('PERFIL_GER_REPORTE_18')">
    {
    id:"18",
            invdate:"CORTES DE AGUA POR PERIODO",
            name:"<input type=radio id=b18GERREPORTES name=bGERREPORTES value='18' onclick='habilitarGerReportes()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_GER_REPORTE_19')">
    {
    id:"19",
            invdate:"FLUJO DE CAJA DETALLADO",
            name:"<input type=radio id=b19GERREPORTES name=bGERREPORTES value='19' onclick='habilitarGerReportes()' />"
    },
    </security:authorize>  
    <security:authorize access="hasAuthority('PERFIL_GER_REPORTE_19')">
    {
    id:"20",
            invdate:"NOTAS EXTORNADAS",
            name:"<input type=radio id=b20GERREPORTES name=bGERREPORTES value='20' onclick='habilitarGerReportes()' />"
    }
    </security:authorize>  
    ];
    after_ready_gerreportes(${listaAnio},${listaMes}, '${usuarioZonal}',${listaTipoBusquedaEmpresarial},${listaTipoNotaCreditoDebito},${listaZonales},${listaLocalidad}, mydataReportesGerencial,${listaServicios});
    });

</script>
