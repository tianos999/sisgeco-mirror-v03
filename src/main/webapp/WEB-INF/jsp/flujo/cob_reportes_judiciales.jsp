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
        <form action=""  name="formREP_JUD_COB" method="post" id="formREP_JUD_COB">
            <div  id="effect"  class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">REPORTES DE PROCESOS JUDICIALES</p>
                <hr/>
                <div id="mensaje_COB_REP" class="mensaje tdCent">
                    <span class="lbinfo">Seleccione el reporte</span>
                </div>
                <hr/>
                <br/>
                <div align="center" >
                    <table id="list48REP_JUD_COB" ></table>
                    <div id="plist48REP_JUD_COB"></div>
                </div>

                <p class="titulo1 ui-widget-header ui-corner-all">Par&Aacute;metros del reporte</p>
                <label id="msjReporteCOB"></label>
                <div align="center" id="div_REP_JUD_COB_1">
                </div>
                <div id="div_REP_JUD_COB_1" class=" w100 tdCent" >
                    <table class="w80" align="center" cellspacing="5">
                        <thead>
                        <th class="w20"></th>
                        <th class="w30"></th>
                        <th class="w20"></th>
                        <th class="w30"></th>
                        </thead>
                        <tr>
                            <td class="w90" colspan="4">
                                <div id="divPD_Jud_Cob11"  class="divReporteCobJud inLine">                                                                        
                                    (*)PROVINCIA
                                    <input id="txt_id_provincia_REP_COB" name="txt_id_provincia_REP_COB" class="w5 textUpper tdCent" >
                                    <input type="hidden"  id="txt_id_provincia_REP_COB_H" name="txt_id_provincia_REP_COB_H"/>
                                    <input id="txt_desc_provincia_REP_COB" name="txt_desc_provincia_REP_COB" class="textUpper " readonly>
                                    (*)DISTRITO
                                    <input id="txt_id_distrito_REP_COB" name="txt_id_distrito_REP_COB" class="w5 textUpper tdCent" >
                                    <input type="hidden"  id="txt_id_distrito_REP_COB_H" name="txt_id_distrito_REP_COB_H"/>
                                    <input id="txt_desc_distrito_REP_COB" name="txt_desc_distrito_REP_COB" class="textUpper " readonly>  
                                </div>
                             
                            </td>
                            
                        </tr>
                        <tr>
                            
                            <td colspan="4">
                            <div id="divPD_Jud_Cob21"  class="divReporteCobJud inLine">                                                                        
                                    (*)FECHA INICIAL
                            
                                    <input id="txt_fec_inicial_REP_JUD_COB" name="txt_fec_inicial_REP_JUD_COB" class="w25 textUpper tdCent" >
                            
                                    (*)FECHA FINAL
                           
                                    <input id="txt_fec_final_REP_JUD_COB" name="txt_fec_final_REP_JUD_COB" class="w25 textUpper tdCent" >
                            </div>
                            </td>
                            
                        </tr>
                        <tr>
                            <td colspan="4" >
                                <div id="divPD_Jud_Cob31"  class="divReporteCobJud inLine">
                                    (*)ESTADO PROCESO
                                    <input id="txt_id_proceso_REP_COB" name="txt_id_proceso_REP_COB" class="w10 textUpper tdCent" />
                                    <input id="txt_desc_proceso_REP_COB" name="txt_desc_proceso_REP_COB" class="w40 textUpper " readonly/>
                                 </div>
                            </td>
                        </tr>
                        
                    </table>
                    <br/>
                </div>
                
                <div align="right">
                    <button type="button" id="btnGenerarREP_JUD_COB" align="right" name="btnGenerarREP_JUD_COB" onclick="return generarReporteCOB();" >GENERAR REPORTE</button>
                </div>
            </div>            
        </form>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function() {
        //after_ready_mac_reportes(${listaProvincias},${usuarioProvincia},${usuarioDistrito},${listaAnio},${listaMes},'${fechaActual.getFecha()}');
        after_ready_cob_reportes_judiciales(${listaProceso},${usuarioProvincia},${usuarioDistrito},${listaProvincias});
         
    });
</script>



