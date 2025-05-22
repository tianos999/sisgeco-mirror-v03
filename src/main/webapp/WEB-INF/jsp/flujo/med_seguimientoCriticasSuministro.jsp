<%-- 
    Document   : med_seguimientoCriticasSuministro
    Created on : 11/06/2014, 08:30:45 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="miDiv_SCS_Med">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SEGUIMIENTO CR&Iacute;TICAS DE LECTURAS</p>
            <br/>
            <div class="tdCent h30px">
                <table class="w100" align="center">
                    <thead>
                        <tr>
                            <th></th>                            
                        </tr>
                    </thead><tbody>                                                          
                        <tr>
                            <td align='center'>
                                (*)PERIODO:&nbsp;&nbsp;
                                MES
                                <input type="text" id="txtMesSCS_Med" name="txtMesSCS_Med" maxlength="3" size="3" />
                                A&Ntilde;O
                                <input type="text" id="txtAnioSCS_Med" name="txtAnioSCS_Med" maxlength="4" size="4"/>
                            </td>                            
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div id="div_4_SCS_Med" class="tdCent h30px">
                N&deg; DE SUMINISTRO &nbsp;
                <input id="txt_suministroSCS_Med" name="txt_suministroSCS_Med" title="Ingrese Suministro" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num_car');" maxlength="9" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button type="button" id="btn_buscarHistoricoLecturasCriticas_SCS_Med" name="btn_buscarHistoricoLecturasCriticas_SCS_Med">BUSCAR</button>
            </div>
            <hr/><div id="mensajeSCS_Med" class="mensaje"><span class="lbinfo">INGRESE N&Uacute;MERO DE SUMINISTRO</span></div> <hr/>
            <div align="center">
                <input type="hidden" id="hdd_id_Provincia_SCS_Med" name="hdd_id_Provincia_SCS_Med" />
                <input type="hidden" id="hdd_id_Distrito_SCS_Med" name="hdd_id_Distrito_SCS_Med" />
                <input type="hidden"  id="idFlujo_SCS_Med" name="idFlujo_SCS_Med" value="${flowExecutionUrl}"  />
                <input type="hidden" id="txtHPeriodoSCS_Med" name="txtHPeriodoSCS_Med" />
            </div>
           <table  class="w90 tdCent">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th><th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tr>
                    <td class="tdIzq">Suministro</td>
                    <td><input type="text" class="txtLabel label_SCS_Med" id="txtNro_SCS_Med" name="txtNro_SCS_Med" disabled/></td>
                    <td class="tdIzq">Cod catastral</td>
                    <td><input type="text" class="txtLabel label_SCS_Med" id="txtCodCat_SCS_Med" name="txtCodCat_SCS_Med" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Cliente</td>
                    <td colspan="3"><input type="text" class="txtLabel label_SCS_Med" id="txtNombre_SCS_Med" name="txtNombre_SCS_Med" disabled/></td>
                </tr>
                <tr>
                    <td class="tdIzq">Direcci&oacute;n del predio</td>
                    <td colspan="3"><input type="text" class="txtLabel label_SCS_Med" id="txtDir_SCS_Med" name="txtDir_SCS_Med"  disabled /></td>
                </tr>
            </table>
            <p class="titulo1 ui-widget-header ui-corner-all">SEGUIMIENTO CR&Iacute;TICAS DE LECTURAS</p>
            <div id="id_DivTabla_HistoricoLecturasCriticas_SCS_Med" >

            </div>
            <br/>
        <br/>
        <div>
            <button type="button" id="btn_GenerarReporteSCS_Med" name="btn_GenerarReporteSCS_Med"  >GENERAR REPORTE</button>
        </div>
        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        var objPeriodoSCS_Med = {
            periodo:{ 
                mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
            },
            listaMes : JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}')
        };
        inicializar_med_seguimientoCriticasSuministro(objPeriodoSCS_Med);
        after_ready_med_seguimientoCriticasSuministro();
    });
</script>