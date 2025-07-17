<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>   
<div>  
    <div class="toggler">
        <form action="GenerarReporteECO.htm"  name="formREP_ECO" method="post" id="formREP_ECO">
            <div id="effect"  class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">Reportes del sistema de ECO</p>
                <div align="center" >
                    <table id="list48REP_ECO" ></table>
                    <div id="plist48REP_ECO"></div>
                </div>
                <p class="titulo1 ui-widget-header ui-corner-all">Par&aacute;metros del reporte</p>
                <p></p>
                <div  class="mensaje" id="msjReporte_ECO"> <span class="lbFracaso"></span> </div>
                <div id="divRepAnio_ECO" class="divReporteECO  w75 tdCent">
                    <table width="95%">
                        <tr><td>  (*)AÑO
                                <input type="text" id="txt_id_anioRep_ECO" name="txt_id_anioRep_ECO" class="w5 textUpper " />
                                <input type="text" id="txt_desc_anioRep_ECO" name="txt_desc_anioRep_ECO" class="w20 textUpper " readonly />
                            </td>
                        </tr>                     
                    </table>
                </div>
                 <div id="divRepAnioMes_ECO" class="divReporteECO cssConexNuevasInst  w75 tdCent">
                    <table width="95%">
                        <tr><td>(*)MES
                                <input type="text" id="txt_id_mesRep_ECO" name="txt_id_mesRep_ECO" class="w5 textUpper " />
                                <input type="text" id="txt_desc_mesRep_ECO" name="txt_desc_mesRep_ECO" class="w20 textUpper " readonly />  
                                (*)AÑO
                                <input type="text" id="txt_id_aniosRep_ECO" name="txt_id_aniosRep_ECO" class="w5 textUpper " />
                                <input type="text" id="txt_desc_aniosRep_ECO" name="txt_desc_aniosRep_ECO" class="w20 textUpper " readonly />
                            </td>
                        </tr>                     
                    </table>
                </div>
                <div id="div_Rep_Excel" class="divPD_CheckExcel divReporteECO">
                    <input type="checkbox" id="chkExcel_ECO" name="chkExcel_ECO" value="0" /><label for="chkExcel_ECO">Exportar en excel</label>
                </div>
                <br/>
                <div align="center">
                    <table width="85%" >
                        <tr>
                            <td align="right" >
                                <button type="button" id="btnGenerarREP_ECO" name="btnGenerarREP_ECO"  disabled onclick="return generarReporteECO();" > GENERAR REPORTE</button>
                            </td>
                        </tr>
                    </table>
                </div>
            </div>
        </form>
    </div>
</div>
<script type="text/javascript">
    var fechaActualRepVma = '${fechaActual.getFecha()}';
    $(document).ready(function () {
        var mydataReportesECO = [
    <security:authorize access="hasAuthority('PERFIL_ECO_REPORTE_01')">
        {
        num: "1",
                id: "1",
                invdate: "INDICADORES ECOEFICIENCIA",
                name: "<input type=radio id=b1REP_ECO name=bREP_ECO value='1'  onclick='habilitar_ECO()'/>"
        },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_ECO_REPORTE_02')">
        {
        num: "2",
                id: "2",
                invdate: "FICHAS ECOEFICIENCIA",
                name: "<input type=radio id=b2REP_ECO name=bREP_ECO value='2'  onclick='habilitar_ECO()'/>"
        }

    </security:authorize>
        ];
        after_ready_eco_reportes(${listaAnio},${listaMes}, mydataReportesECO);
        inicializar_eco_reportes();
    });
</script>
