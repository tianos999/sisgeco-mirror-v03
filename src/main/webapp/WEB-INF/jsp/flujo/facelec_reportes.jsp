<%-- 
    Document   : facelec_reportes
    Created on : 6/09/2017, 08:36:00 AM
    Author     : jacostap
--%>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<div class="toggler">
    <form name="form_FACELEC" method="post" id="form_FACELEC">
        <div  id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Reportes del Sistema de Facturaci&oacute;n Electr&oacute;nica</p>
            <div align="center" >
                <table id="list48_FACELEC" ></table>
                <div id="plist48_FACELEC"></div>
            </div>
            <p class="titulo1 ui-widget-header ui-corner-all">Par&aacute;metros del reporte</p> 
            <div id="msj_FACELEC" class="mensaje"></div> 
            <p></p>
            <div id="div_Mes_Ano_FACELEC" class="divReporteFacelec  w90 tdIzq">
                <table class="w70" align="center">
                    <tr>
                        <td class="w40 tdDer">
                                (*)MES
                                <input type="text" id="txt_id_mes_FACELEC" name="txt_id_mes_FACELEC" size="5" class="textUpper tdCent" />
                                <input type="text" id="txt_desc_mes_FACELEC" name="txt_desc_mes_FACELEC"  class="w50 textUpper " readonly/>  
                        </td>
                        <td class="w40 tdDer">
                            (*)AÑO
                            <input type="text" id="txt_id_anio_FACELEC" name="txt_id_anio_FACELEC" size="5" class="textUpper tdCent" />
                            <input type="text" id="txt_desc_anio_FACELEC" name="txt_desc_anio_FACELEC" class="w50 textUpper " readonly/>                                        
                        </td>
                    </tr>
                </table>
            </div>
            <p></p>
            <div id="div_Rango_Fechas_FACELEC"  class="w90 tdCent divReporteFacelec">
                <table class="w90" align="center">
                    <tr>
                        <td class="w30">
                            <div class="inLineBlock  tdCent">(*) DESDE&nbsp;&nbsp;</div>  <input type="Text" id="txt_fechaInicio_FACELEC" size="23" class="tdCent" name="txt_fechaInicio_FACELEC" />
                        </td>
                        <td class="w30">
                            <div class="inLineBlock  tdCent">(*) HASTA&nbsp;&nbsp;</div>  <input type="Text" id="txt_fechaFin_FACELEC" size="23"   class="tdCent" name="txt_fechaFin_FACELEC" /><br>                    
                        </td> 
                    </tr>
                </table>
            </div>
            <p></p>
            <br/>
            <div id="div_Rep_ExportarExcel_FACELEC" class="divReporteFacelec">
                <input type="checkbox" id="chkExcel_FACELEC" name="chkExcel_FACELEC" value="0" class="tdMid"/><label for="chkExcel_FACELEC" class="tdMid">Exportar en excel</label>
            </div>
            <br/>
            <div class="tdDer w85">
                <button type="button" id="btnGenerar_FACELEC" class="tdDer" name="btnGenerar_FACELEC"  >Generar Reporte</button>
            </div>
        </div>
        <input type="hidden"  id="txtIdProvincia_FACELEC_H" value="${usuarioProvincia}" name="txtIdProvincia_FACELEC_H"/>
        <input type="hidden"  id="txtIdDistrito_FACELEC_H" value="${usuarioDistrito}" name="txtIdDistrito_FACELEC_H"/>
    </form>
</div>

<script type="text/javascript">    
     $(document).ready(function() {
        var mydataReportesFACELEC = [
            <security:authorize access="hasAuthority('PERFIL_FACELEC_REPORTE_01')">
            {
                id:"1",
                invdate:"COMPROBANTES ELECTR&Oacute;NICOS EMITIDOS POR PERIODO",
                name:"<input  type=radio id=b1_FACELEC name=bREP_FACELEC value='1' onclick='habilitar_FACELEC()' />"
            },            
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FACELEC_REPORTE_02')">
            {
                id:"2",
                invdate:"COMPROBANTES ELECTR&Oacute;NICOS EMITIDOS POR RANGO DE FECHAS",
                name:"<input type=radio id=b2_FACELEC name=bREP_FACELEC value='2'  onclick='habilitar_FACELEC()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FACELEC_REPORTE_03')">
            {
                id:"3",
                invdate:"COMPROBANTES ELECTR&Oacute;NICOS PENDIENTES",
                name:"<input type=radio id=b3_FACELEC name=bREP_FACELEC value='3'  onclick='habilitar_FACELEC()'/>"
            },
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FACELEC_REPORTE_04')">
            {
                id:"4",
                invdate:"COMPROBANTE DE PAGO ELECTRONICO",
                name:"<input type=radio id=b4_FACELEC name=bREP_FACELEC value='4'  onclick='habilitar_FACELEC()'/>"
            }
            </security:authorize>
        ];

        after_ready_facelec_reportes(${listaAnio},${listaMes},mydataReportesFACELEC);        
    });
    inicializar_facelec_reportes();
</script>
