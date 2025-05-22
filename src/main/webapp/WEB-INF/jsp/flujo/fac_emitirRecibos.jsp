<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div>
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">EMITIR RECIBOS</p>
            <hr>
            <div align="center" id="mensajeReporteER_Fac" class="mensaje lbinfo">COMPLETAR DATOS OBLIGATORIOS</div>
            <hr>
            <form id="frmEmitirRecibosER_Fac" >
                <table class="w70" align="right" >
                    <thead><tr><th class="w5"></th><th class="w30"></th><th class="w5"></th><th class="w30"></th></tr></thead>

                    <tbody>
                        <tr>
                            <td>(*)PERIODO</td>
                            <td>
                                MES
                                <input type="text" id="txtMesER_Fac" name="txtMesER_Fac"  value="" maxlength="3" size="3"  class="w20 tdCent"/>
                                A&Ntilde;O
                                <input type="text" id="txtAnioER_Fac" name="txtAnioER_Fac" value="" maxlength="4" size="4" class="w20 tdCent"/>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)PROVINCIA</td>
                            <td><input type="text" id="txtIdProvinciaER_Fac" name="txtIdProvinciaER_Fac" size="4" maxlength="1"  class="textUpper tdCent" tabindex="1"/>
                                <input type="text" id="txtDescProvinciaER_Fac" name="txtDescProvinciaER_Fac" readonly="" class="textUpper" />
                            </td>
                        </tr>
                        <tr>
                            <td>(*)DISTRITO</td>
                            <td>
                                <input type="text" id="txtIdDistritoER_Fac" name="txtIdDistritoER_Fac" size="4" maxlength="1"  class="textUpper tdCent" tabindex="2"/>
                                <input type="text" id="txtDescDistritoER_Fac" name="txtDescDistritoER_Fac" readonly=""  class="textUpper"/>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)CICLO</td>
                            <td>
                                <input type="text" id="txtIdCicloER_Fac" name="txtIdCicloER_Fac" size="4" class="tdCent" value="" tabindex="3"/>
                                <input type="text" id="txtDescCicloER_Fac" name="txtDescCicloER_Fac" value="" readonly />
                            </td>
                        </tr>
                        <tr>
                            <td>(*)SECTOR</td>
                            <td>
                                <input type="text" id="txtIdSectorER_Fac" name="txtIdSectorER_Fac" size="4" class="tdCent" value="" tabindex="4"/>
                                <input type="text" id="txtDescSectorER_Fac" name="txtDescSectorER_Fac" value="" readonly />
                            </td>
                        </tr>
                    </tbody>
                </table>
            </form>
            <br/>
            <br/><br/></br><br/></br><br/></br>
            
            <table class="tdCent w70">
                <tr>
                    <td colspan="4">
                        <button type="button" id="btnEmitirRecibosER_Fac" name="btnEmitirRecibosER_Fac" >EMITIR RECIBOS</button>
                        <input type="hidden" name="id_flujo_EmitirRecibos" id="id_flujo_EmitirRecibos" value="${flowExecutionUrl}" />
                        <input type="hidden" id="txtHPeriodoER_Fac" name="txtHPeriodoER_Fac"/>
                        <button type="button" id="btnSuminSinSecRepartoER_Fac" name="btnSuminSinSecRepartoER_Fac" value="Ver Suministros Sin Secuencia Reparto" >Ver Suministros Sin Secuencia</button>
                    </td>
                </tr>
            </table>
            <br />
        </div>
    </div>
</div>
<div  id="dialog-SuministroSinSecuenciaRepartoER_Fac" title="LISTA DE SUMINISTROS SIN SECUENCIA DE REPARTO">
    <div id="id_Tabla_SuministrosSinSecuenciaRepartoER_Fac" align='center'></div>
</div>
<div id="dialog-ConfirmaEmitirRecibosER_Fac">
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
        inicializar_fac_emitirRecibos(${listaProvincias},${usuarioProvincia},${usuarioDistrito}, objPeriodo);    
    });
</script>