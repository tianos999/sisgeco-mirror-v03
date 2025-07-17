<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<style>
    #div_Rep_Cal_Parametros{
        width: 700px;
    }
    #div_Rep_Cal_Parametros table{
        width: 700px;
    }
</style>
<div id="div_cal_reportes" class="toggler">
    <form name="formREP_CAL" method="post" id="formREP_CAL">
        <div  id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Reportes del Sistema de CALIDAD</p>
            <div align="center" >
                <table id="list48REP_CAL" ></table>
                <div id="plist48REP_CAL"></div>
            </div>
            <p class="titulo1 ui-widget-header ui-corner-all">Par&aacute;metros del reporte</p> 
            <div id="msjREP_CAL" class="mensaje"></div> 
            <!--            <p></p>-->

            <div id="div_Rep_Cal_9" class="divReporteCal w90 tdIzq" >
                <table align="center" cellspacing="5">
                    <tr >
                    <div id="div_Opciones_Lugar_Cal" style="float: left;width: 100%;padding: 3px;text-align: center;" class="tdCent">
                        <input type="radio" name="miRadioTipoLugar_Cal" id="rbtRadioProvinciaDistrito_Cal" checked onclick="cargar_div_lugar_Cal('1');"/>
                        <label for="rbtRadioProvinciaDistrito_Cal" onclick="cargar_div_lugar_Cal('1');"> PROVINCIA Y DISTRITO</label>
                        <input type="radio" name="miRadioTipoLugar_Cal" id="rbtRadioZonalLocalidad_Cal"onclick="cargar_div_lugar_Cal('2');" /> 
                        <label for="rbtRadioZonalLocalidad_Cal" onclick="cargar_div_lugar_Cal('2');"> ZONAL</label>
                    </div>
                    </tr>
                </table>
                <input type="text" class="hidden" id="txtTipoLugar_Cal" name="txtTipoLugar_Cal" hidden>
            </div>

            <div id="div_Rep_Cal_1" class="divReporteCal w90 tdIzq divTipoLugar_Cal" >
                <table align="center" cellspacing="5">
                    <tr >
                        <td>
                            <div id="div_Provincia_Cal"  class="divReporteCal inLine">(*)PROVINCIA<br/>
                                <input type="text"  id="txtIdProvinciaRep_Cal" name="txtIdProvinciaRep_Cal" size="5" class="tdCent"/>
                                <input type="hidden"  id="txtIdProvinciaRep_Cal_H" name="txtIdProvinciaRep_Cal_H"/>
                                <input type="text"  id="txtDescProvinciaRep_Cal" name="txtDescProvinciaRep_Cal" size="15" readonly />
                            </div>   
                        </td>
                        <td >
                            <div id="div_Distrito_Cal"  class="divReporteCal inLine">(*)DISTRITO<br/>
                                <input type="text"  id="txtIdDistritoRep_Cal" name="txtIdDistritoRep_Cal" size="5" class="tdCent"/>
                                <input type="hidden"  id="txtIdDistritoRep_Cal_H" name="txtIdDistritoRep_Cal_H"/>
                                <input type="text"  id="txtDescDistritoRep_Cal" name="txtDescDistritoRep_Cal" size="15"  readonly/>
                            </div>
                        </td>                        

                    </tr>
                </table>
            </div>
            <div id="div_Rep_Cal_10" class="divReporteCal w90 tdIzq divTipoLugar_Cal" >
                <table align="center" cellspacing="5">
                    <tr >
                        <td>
                            <div id="div_Zonal_Cal"  class="divReporteCal inLine">(*)ZONAL<br/>
                                <input type="text"  id="txtIdZonalRep_Cal" name="txtIdZonalRep_Cal" size="5" class="tdCent"/>
                                <input type="hidden"  id="txtIdZonalRep_Cal_H" name="txtIdZonalRep_Cal_H"/>
                                <input type="text"  id="txtDescZonalRep_Cal" name="txtDescZonalRep_Cal" size="15" readonly />
                            </div>   
                        </td>
                    </tr>
                </table>
            </div>
            <div id="div_Rep_Cal_2" class="divReporteCal w90 tdIzq" >
                <table align="center" cellspacing="5">
                    <tr >
                        <td>
                            <div id="div_Fecha_Cal" class="divReporteCal tdIzq inLine">(*)FECHA PROG. :<br/>
                                <input type="text" id="txt_fechaCAL_CAL"  name="txt_fechaCAL_CAL" value=""  /></div>   
                        </td>
                        <td >
                            <div id="div_SectorComercial_Cal"  class="divReporteCal inLine">SECTOR COMERCIAL:<br/>
                                <input type="text"  id="txtIdSectorComercialRep_Cal" name="txtIdSectorComercialRep_Cal" size="5" class="tdCent"/>
                                <input type="hidden"  id="txtIdSectorComercialRep_Cal_H" name="txtIdSectorComercialRep_Cal_H"/>
                                <input type="text"  id="txtDescSectorComercialRep_Cal" name="txtDescSectorComercialRep_Cal" size="15"  readonly/>
                            </div>
                        </td>                        

                    </tr>
                </table>
            </div>
            <div id="div_Rep_Cal_11" class="divReporteCal w90 tdIzq" >
                <table align="center" cellspacing="5">
                    <tr >
                    <div id="div_Opciones_Punto_Cal" style="float: left;width: 100%;padding: 3px;text-align: center;" class="tdCent">
                        <input type="radio" name="miRadioTipoPunto_Cal" id="rbtRadioPuntoFijo_Cal" checked onclick="cargar_div_puntos_Cal('1');" />
                        <label for="rbtRadioPuntoFijo_Cal" onclick="cargar_div_puntos_Cal('1');"> PUNTO FIJO</label>
                        <input type="radio" name="miRadioTipoPunto_Cal" id="rbtRadioPuntoAleatorio_Cal" onclick="cargar_div_puntos_Cal('2');"/> 
                        <label for="rbtRadioPuntoAleatorio_Cal" onclick="cargar_div_puntos_Cal('2');"> PUNTO ALEATORIO</label>

                    </div>
                    </tr>
                </table>
                <input type="text" class="hidden" id="txtTipoPunto_Cal" name="txtTipoPunto_Cal" hidden>
            </div>
            <div id="div_Rep_Cal_4" class="divReporteCal w90 tdIzq divTipoPunto_Cal" >
                <table align="center" cellspacing="5">
                    <tr >
                        <td >
                            <div id="div_Punto_Cal"  class="divReporteCal inLine">(*)PUNTO :&nbsp; 
                                <input type="text"  id="txtIdPuntoRep_Cal" name="txtIdPuntoRep_Cal" size="15" class="tdCent"/>
                                <input type="hidden"  id="txtIdPuntoRep_Cal_H" name="txtIdPuntoRep_Cal_H"/>
                                <input type="text"  id="txtDescPuntoRep_Cal" name="txtDescPuntoRep_Cal" size="30"  readonly/>
                            </div>
                        </td>                       

                    </tr>
                </table>
            </div>
            <div id="div_Rep_Cal_12" class="divReporteCal w90 tdIzq divTipoPunto_Cal" >
                <table align="center" cellspacing="5">
                    <tr >
                        <td >
                            <div id="div_PuntoAleatorio_Cal"  class="divReporteCal inLine">(*)N&Uacute;MERO INSCRIPCI&Oacute;N:&nbsp; 
                                <input type="text" onkeypress="return permite(event, 'num')" id="txtIdPuntoAleatorioRep_Cal" name="txtIdPuntoAleatorioRep_Cal" size="15" class="tdCent"/>

                            </div>
                        </td>                       

                    </tr>
                </table>
            </div>

            <div id="div_Rep_Cal_6" class="divReporteCal w90 tdIzq" >
                <table align="center" cellspacing="5">
                    <tr >
                        <td>
                            <div id="div_FechaProgramada_Cal" class="divReporteCal tdIzq inLine">(*)FECHA PROGRAMADA :
                                <input type="text" id="txt_fechaProgramadaCAL_CAL"  name="txt_fechaProgramadaCAL_CAL" value=""  /></div>   
                        </td>
                    </tr>
                </table>
            </div>
            <div id="div_Rep_Cal_7" class="divReporteCal w90 tdIzq" >
                <table align="center" cellspacing="5">
                    <tr >
                    <div id="div_Opciones_Fecha_Cal" style="float: left;width: 100%;padding: 3px;text-align: center;" class="tdCent">
                        <input type="radio" name="miRadioTipoFecha_Cal" id="rbtRadioRangoFechas_Cal" checked onclick="cargar_div_fechas_Cal('1');" />
                        <label for="rbtRadioRangoFechas_Cal" onclick="cargar_div_fechas_Cal('1');"> RANGO DE FECHAS</label>
                        <input type="radio" name="miRadioTipoFecha_Cal" id="rbtRadioPorMes_Cal" onclick="cargar_div_fechas_Cal('2');"/> 
                        <label for="rbtRadioPorMes_Cal" onclick="cargar_div_fechas_Cal('2');"> POR MES</label>
                        <input type="radio" name="miRadioTipoFecha_Cal"   id="rbtRadioPorTrimestre_Cal" onclick="cargar_div_fechas_Cal('3');" /> 
                        <label for="rbtRadioPorTrimestre_Cal" onclick="cargar_div_fechas_Cal('3');"> POR TRIMESTRE</label>
                        <input type="radio" name="miRadioTipoFecha_Cal"   id="rbtRadioPorSemestre_Cal" onclick="cargar_div_fechas_Cal('4');" /> 
                        <label for="rbtRadioPorSemestre_Cal" onclick="cargar_div_fechas_Cal('4');"> POR SEMESTRE</label>
                        <input type="radio" name="miRadioTipoFecha_Cal"   id="rbtRadioPorAnio_Cal" onclick="cargar_div_fechas_Cal('5');" /> 
                        <label for="rbtRadioPorAnio_Cal" onclick="cargar_div_fechas_Cal('5');"> ANUAL</label>
                    </div>
                    </tr>
                </table>
                <input type="text" class="hidden" id="txtTipoFecha_Cal" name="txtTipoFecha_Cal" hidden>
            </div>
            <div id="div_Rep_Cal_5" class="divReporteCal divTipoFecha_Cal w90 tdIzq" >
                <table align="center" cellspacing="5">
                    <tr >
                        <td>
                            <div id="div_FechaInicial_Cal" class="divReporteCal tdIzq inLine"><label id="lbl_fecha_inicial_REP_CAL">(*)FECHA INICIAL :&nbsp;</label>
                                <input type="text" id="txt_fechaInicialCAL_CAL"  name="txt_fechaInicialCAL_CAL" value=""  />
                            </div>   
                        </td>
                        <td >
                            <div id="div_FechaFinal_Cal" class="divReporteCal tdIzq inLine"><label id="lbl_fecha_final_REP_CAL">(*)FECHA FINAL :&nbsp;</label>
                                <input type="text" id="txt_fechaFinalCAL_CAL"  name="txt_fechaFinalCAL_CAL" value=""  />
                            </div>
                        </td>                        

                    </tr>
                </table>
            </div>
            <p></p>
            <div id="div_Rep_Cal_Parametros" class="divReporteCal" >
                <table align="center" cellspacing="5">
                    <tr>
                        <td><input type="checkbox" id="chkExcel_cal_todos" name="chkExcel_cal_todos" value="0" /><label for="chkExcel_cal_todos"> TODOS</label></td>
                    </tr>
                    <c:set var="cont" value="1" />
                    <c:forEach items="${listaParametrosDescripcionCC}" var="parametro">
                        <c:if test="${cont==1}">
                            <tr>
                            </c:if>
                            <td><input type="checkbox" class="chkParametro_Cal" id="chkExcel_cal_parametro_'${parametro.codigoParametro}'" name="chkExcel_cal_parametro_'${parametro.codigoParametro}'" value="${parametro.codigoParametro}" /><label for="chkExcel_cal_parametro_'${parametro.codigoParametro}'">${parametro.descripcion}</label></td>
                                <c:if test="${cont==5}">
                            </tr>
                        </c:if>
                        <c:set var="cont" value="${cont+1}" />
                        <c:if test="${cont==6}">
                            <c:set var="cont" value="1" />
                        </c:if>
                    </c:forEach>
                    
                </table>
                <input type="text" id="txtParametrosConcatenados_Cal" name="txtParametrosConcatenados_Cal" class="divReporteCal" value="" />
            </div>
            <p></p>
            <!-- inicio para mes año de fechas-->
            <div id="div_Rep_Cal_8" class="divReporteCal divTipoFecha_Cal w90 tdIzq" >
                <table align="center" cellspacing="5">
                    <tr>
                        <td class="w30 tdCent tdTipoFecha_Cal" id="tdMes_Cal"> 
                            &nbsp;&nbsp;&nbsp;(*)MES
                            <input id="txt_id_mesRep_Cal" name="txt_id_mesRep_Cal" class="w10 textUpper tdCent" />
                            <input id="txt_desc_mesRep_Cal" name="txt_desc_mesRep_Cal" class="w35 textUpper " readonly />  
                        </td>
                        <td class="w30 tdCent tdTipoFecha_Cal" id="tdTrimestre_Cal"> 
                            &nbsp;&nbsp;&nbsp;(*)TRIMESTRE
                            <input id="txt_id_trimestreRep_Cal" name="txt_id_trimestreRep_Cal" class="w10 textUpper tdCent" />
                            <input id="txt_desc_trimestreRep_Cal" name="txt_desc_trimestreRep_Cal" class="w35 textUpper " readonly />  
                        </td>
                        <td class="w30 tdCent tdTipoFecha_Cal" id="tdSemestre_Cal"> 
                            &nbsp;&nbsp;&nbsp;(*)SEMESTRE
                            <input id="txt_id_semestreRep_Cal" name="txt_id_semestreRep_Cal" class="w10 textUpper tdCent" />
                            <input id="txt_desc_semestreRep_Cal" name="txt_desc_semestreRep_Cal" class="w35 textUpper " readonly />  
                        </td>
                        <td class="w30 tdCent tdTipoFecha_Cal" id="tdAnio_Cal">
                            <!--div id="txtAnioRep_Cal"-->
                            &nbsp;&nbsp;&nbsp;(*)A&Ntilde;O
                            <input id="txt_id_anioRep_Cal" name="txt_id_anioRep_Cal" class="w10 textUpper tdCent" />
                            <input id="txt_desc_anioRep_Cal" name="txt_desc_anioRep_Cal" class="w35 textUpper " readonly /> 
                            <!--/div-->
                        </td> 
                    </tr>
                </table>
            </div>


            <div id="div_Rep_Cal_10" class="divReporteCal w90 tdIzq divTipoLugar_Cal" >
                <table align="center" cellspacing="5">
                    <tr >
                        <td>
                            <div id="div_Zonal_Cal"  class="divReporteCal inLine">(*)ZONAL<br/>
                                <input type="text"  id="txtIdZonalRep_Cal" name="txtIdZonalRep_Cal" size="5" class="tdCent"/>
                                <input type="hidden"  id="txtIdZonalRep_Cal_H" name="txtIdZonalRep_Cal_H"/>
                                <input type="text"  id="txtDescZonalRep_Cal" name="txtDescZonalRep_Cal" size="15" readonly />
                            </div>   
                        </td>
                    </tr>
                </table>
            </div>
            <!--finnnnnn-->
            <p></p>
            <div id="div_Rep_Cal_13" class="divReporteCal w90 tdIzq" >
                <table align="center" cellspacing="5">
                    <tr >
                        <td>
                            <div id="div_tipoInfraestructura_Cal"  class="divReporteCal inLine">(*)TIPO DE INFRAESTRUCTURA<br/>
                                <input type="text"  id="txtIdTipoInfraestructuraRep_Cal" name="txtIdTipoInfraestructuraRep_Cal" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescTipoInfraestructuraRep_Cal" name="txtDescTipoInfraestructuraRep_Cal" size="20" readonly />
                            </div>   
                        </td>
                        <td >
                            <div id="div_infraestructura_Cal"  class="divReporteCal inLine">INFRAESTRUCTURA<br/>
                                <input type="text"  id="txtIdInfraestructuraRep_Cal" name="txtIdInfraestructuraRep_Cal" size="6" class="tdCent"/>
                                <input type="text"  id="txtDescInfraestructuraRep_Cal" name="txtDescInfraestructuraRep_Cal" size="25"  readonly/>
                            </div>
                        </td>                        

                    </tr>
                </table>
            </div>
            <!-- fin para mes año de fechas-->
            <div id="div_Rep_Cal_3" class="divPD_CheckExcel divReporteCal">
                <input type="checkbox" id="chkExcel_Cal" name="chkExcel_Cal" value="0" /><label for="chkExcel_Cal">Exportar en excel</label>
            </div>
            <div class="tdDer w85 marg5">
                <button type="button" id="btnGenerarREP_CAL" class="tdDer" name="btnGenerarREP_CAL"  >Generar Reporte</button>
            </div>
        </div>
    </form>
</div>

<script type="text/javascript">
    var listaProvincias = ${listaProvincias};
    var listaTodasProvincias = ${listaTodasProvincias};
    var usuarioProvincia = ${usuarioProvincia};
    var usuarioDistrito = ${usuarioDistrito};
    var listaMes =${listaMes};
    var listaAnio =${listaAnio};
    var listaTrimestres =${listaTrimestres};
    var listaSemestres =${listaSemestres};
    var listaZonales =${listaZonales};
    var listaTipoFuentes = quitarElementosDeListaById(${listaTipoFuente}, [3]) ;
    //var listaParametrosCC =${listaParametrosCC};
    $(document).ready(function () {
        var mydataReportesCalidad = [
            <security:authorize access="hasAuthority('PERFIL_CALIDAD_REPORTE_01')">
            {
                id: "1",
                invdate: "FICHA DE PROGRAMACI&Oacute;N DE INSPECCI&Oacute;N DE PUNTOS FIJOS",
                name: "<input  type=radio id=b1REP_CAL name=bREP_CAL value='1' onclick='habilitarREP_CAL()' />"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CALIDAD_REPORTE_02')">
            {
                id: "2",
                invdate: "REPORTE DE INSPECCIONES REALIZADAS EN PUNTOS FIJOS",
                name: "<input  type=radio id=b2REP_CAL name=bREP_CAL value='2' onclick='habilitarREP_CAL()' />"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CALIDAD_REPORTE_03')">
            {
                id: "3",
                invdate: "INSPECCIONES DE PUNTOS FIJOS POR MES",
                name: "<input  type=radio id=b3REP_CAL name=bREP_CAL value='3' onclick='habilitarREP_CAL()' />"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CALIDAD_REPORTE_04')">
            {
                id: "4",
                invdate: "REPORTE DE INSPECCIONES REALIZADAS EN PUNTO FIJO POR FECHA",
                name: "<input  type=radio id=b4REP_CAL name=bREP_CAL value='4' onclick='habilitarREP_CAL()' />"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CALIDAD_REPORTE_05')">
            {
                id: "5",
                invdate: "FICHA INSPECCIONES PROGRAMA EN REDES DE DISTRIBUCI&Oacute;N",
                name: "<input  type=radio id=b5REP_CAL name=bREP_CAL value='5' onclick='habilitarREP_CAL()' />"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CALIDAD_REPORTE_06')">
            {
                id: "6",
                invdate: "REPORTE DE INSPECCIONES PROGRAMA EN REDES DE DISTRIBUCI&Oacute;N",
                name: "<input  type=radio id=b6REP_CAL name=bREP_CAL value='6' onclick='habilitarREP_CAL()' />"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CALIDAD_REPORTE_07')">
            {
                id: "7",
                invdate: "REPORTE DE CUMPLIMIENTO DE PROGRAMA",
                name: "<input  type=radio id=b7REP_CAL name=bREP_CAL value='7' onclick='habilitarREP_CAL()' />"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CALIDAD_REPORTE_08')">
            {
                id: "8",
                invdate: "REPORTE DE MUESTRAS POR PUNTO",
                name: "<input  type=radio id=b8REP_CAL name=bREP_CAL value='8' onclick='habilitarREP_CAL()' />"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CALIDAD_REPORTE_09')">
            {
                id: "9",
                invdate: "GR&Aacute;FICA DE VALORES DE PAR&Aacute;METRO OBTENIDOS EN INSPECCI&Oacute;N DE PUNTO",
                name: "<input  type=radio id=b9REP_CAL name=bREP_CAL value='9' onclick='habilitarREP_CAL()' />"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CALIDAD_REPORTE_10')">
            {
                id: "10",
                invdate: "AN&Aacute;LISIS DE RESULTADOS",
                name: "<input  type=radio id=b10REP_CAL name=bREP_CAL value='10' onclick='habilitarREP_CAL()' />"
            }
            </security:authorize>
        ];
        after_ready_cal_reportes(${listaProvincias},mydataReportesCalidad);
    });
    inicializar_cal_reportes(${listaTodosPuntosCC}, '${fechaActual.getFecha()}');
    
</script>
