<%-- 
    Document   : fac_emitirRecibosParaBancos
    Created on : 17/04/2013, 11:40:16 AM
    Author     : jacosta
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div>
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">EMITIR RECIBOS PARA BANCOS</p>
            <hr>
            <div align="center" id="mensajeReporteERBancos_Fac" class="mensaje lbinfo">COMPLETAR DATOS OBLIGATORIOS</div>
            <hr>
            <form id="frmEmitirRecibosERBancos_Fac" >
                <table class="w70" align="right" >
                    <thead><tr><th class="w5"></th><th class="w30"></th><th class="w5"></th><th class="w30"></th></tr></thead>

                    <tbody>
                        <tr>
                            <td>(*)PERIODO</td>
                            <td>
                                MES
                                <input type="text" id="txtMesERBancos_Fac" name="txtMesERBancos_Fac"  value="" maxlength="3" size="3"  class="w20 tdCent"/>
                                A&Ntilde;O
                                <input type="text" id="txtAnioERBancos_Fac" name="txtAnioERBancos_Fac" value="" maxlength="4" size="4" class="w20 tdCent"/>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)PROVINCIA</td>
                            <td><input type="text" id="txtIdProvinciaERBancos_Fac" name="txtIdProvinciaERBancos_Fac" size="4" maxlength="1"  class="textUpper tdCent" tabindex="1"/>
                                <input type="text" id="txtDescProvinciaERBancos_Fac" name="txtDescProvinciaERBancos_Fac" readonly="" class="textUpper" />
                            </td>
                            </tr>
                            <tr>
                            <td>(*)DISTRITO</td>
                            <td>
                                <input type="text" id="txtIdDistritoERBancos_Fac" name="txtIdDistritoERBancos_Fac" size="4" maxlength="1"  class="textUpper tdCent" tabindex="2"/>
                                <input type="text" id="txtDescDistritoERBancos_Fac" name="txtDescDistritoERBancos_Fac" readonly=""  class="textUpper"/>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)CICLO</td>
                            <td>
                                <input type="text" id="txtIdCicloERBancos_Fac" name="txtIdCicloERBancos_Fac" size="4" class="tdCent" value="" tabindex="3"/>
                                <input type="text" id="txtDescCicloERBancos_Fac" name="txtDescCicloERBancos_Fac" value="" readonly />
                            </td>
                            <!--
                            <td>(*)SECTOR</td>
                            <td>
                                <input type="text" id="txtIdSectorERBancos_Fac" name="txtIdSectorERBancos_Fac" size="4" class="tdCent" value="" tabindex="3"/>
                                <input type="text" id="txtDescSectorERBancos_Fac" name="txtDescSectorERBancos_Fac" value="" style="width: 70%" readonly />
                            </td>   -->
                        </tr>                        
                    </tbody>
                </table>
            </form>
            <br/>
            <br/><br/></br><br/></br><br/></br>
            <p></p>
            <div align="center">
                <button type="button" id="btnEmitirRecibosERBancos_Fac" name="btnEmitirRecibosERBancos_Fac" >EMITIR RECIBOS</button>
                <input type="hidden" name="id_flujo_EmitirRecibosBancos" id="id_flujo_EmitirRecibosBancos" value="${flowExecutionUrl}" />
                <input type="hidden" id="txtHPeriodoERBancos_Fac" name="txtHPeriodoERBancos_Fac"/>
                <button type="button" id="btnSuminSinSecRepartoERBancos_Fac" name="btnSuminSinSecRepartoERBancos_Fac" value="Ver Suministros Sin Secuencia Reparto" >Ver Suministros Sin Secuencia</button>
            </div>
            <br />
        </div>
    </div>
</div>
<div  id="dialog-SuministroSinSecuenciaRepartoERBancos_Fac" title="LISTA DE SUMINISTROS SIN SECUENCIA DE REPARTO">
    <div id="id_Tabla_SuministrosSinSecuenciaRepartoERBancos_Fac" align='center'></div>
</div>
<div id="dialog-ConfirmaEmitirRecibosERBancos_Fac">
</div>
<script type="text/javascript">
    $(document).ready(function() {
        var objPeriodo = {
            periodo:{ 
                mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
            },
            listaMes : JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}')
        };  
        inicializar_fac_emitirRecibosParaBancos(${listaProvincias},${usuarioProvincia},${usuarioDistrito}, objPeriodo);    
    });
</script>