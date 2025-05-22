<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="div_generarPadronLect">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERAR PREVIO DEL PADR&Oacute;N DE LECTURAS</p>
            <div align="center">
                <table class="tdCent" width="98%">
                    <tr>
                        <th class="tdCent">(*)PERIODO :</th>
                        <th class="tdCent">(*)PROVINCIA :</th>
                        <th class="tdCent">(*)DISTRITO :</th>                                    
                        <th class="tdCent">(*)CICLO :</th>
                        <th class="tdCent"></th>
                    </tr>
                    <tr>
                        <td width="140">
                            MES
                            <input type="text" id="txtMesGPL_Med" name="txtMesGPL_Med" maxlength="3" size="1" />
                            A&Ntilde;O
                            <input type="text" id="txtAnioGPL_Med" name="txtAnioGPL_Med" maxlength="4" size="4"/>
                        </td>
                        <td width="120"><input type="text" id="txtIdProvinciaGPL_Med" name="txtIdProvinciaGPL_Med" size="2" maxlength="1"  class="textUpper tdCent" tabindex="1"/>
                            <input type="text" id="txtDescProvinciaGPL_Med" name="txtDescProvinciaGPL_Med" size="10"  readonly class="textUpper" />
                        </td>
                        <td width="130">
                            <input type="text" id="txtIdDistritoGPL_Med" name="txtIdDistritoGPL_Med" size="2" maxlength="1"  class="textUpper tdCent" tabindex="2"/>
                            <input type="text" id="txtDescDistritoGPL_Med" name="txtDescDistritoGPL_Med" size="12"  readonly  class="textUpper"/>
                        </td>
                        <td width="130" align="center">
                            <input type="text" id="txtIdCicloGPL_Med" name="txtIdCicloGPL_Med" size="2" class="tdCent" value="" tabindex="3"/>
                            <input type="text" id="txtDescCicloGPL_Med" name="txtDescCicloGPL_Med" value="" size="12"  readonly />
                        </td>
                        <td>
                            <button type="button" id="btnGenerarPrevioGPL_Med" name="btnGenerarPrevioGPL_Med" value="Previo" >Previo</button>
                            <button type="button" id="btnReiniciarPrevioGPL_Med" name="btnReiniciarPrevioGPL_Med" value="Limpiar" >Limpiar</button>                            
                        </td>                                                
                    </tr>
                </table>
                <hr><div class="mensaje"><div align="center" id="mensa1GPL_Med" class="lbinfo"></div> <div align="center" id="mensaGPL_Med" class="lbinfo2"></div></div><hr>
                <br>
                <div>
                    <div id="mensaje_tabla_PrevioRutas_GPL_Med" style="width:100%;"> </div>
                    <div id="div_Tabla_PrevioRutas_GPL_Med"></div>
                </div>
                <p></p>
                <div>
                    <button type="button" id="btnSuminSinSecGPL_Med" name="btnSuminSinSecGPL_Med" value="Ver Suministros Sin Secuencia " >Ver Suministros Sin Secuencia</button>
                    <button type="button" id="btnGenerarGPL_Med" name="btnGenerarGPL_Med" value="Generar Padron de Lecturas " >Generar Padron de Lecturas </button>
                    <button type="button" id="btnCerrarGPL_Med" name="btnCerrarGPL_Med" value="Cerrar" onclick="cerrarPestania();">Cerrar</button>
                </div>
            </div>
            <br />
        </div>
        <input type="hidden" id="txtHPeriodoGPL_Med" name="txtHPeriodoGPL_Med"/>
        <input type="hidden" name="id_flujo_GenerarPadronLecturas" id="id_flujo_GenerarPadronLecturas" value="${flowExecutionUrl}" />
    </div>
</div>
<div  id="dialog-PrevioSuministroGPL">
    <div class="mensaje lbinfo" id="lblRutaGPL">RUTA: </div>
    <div id="id_Tabla_SuministrosGPL" align='center'></div>
</div>
<div  id="dialog-SuministroSinSecuenciaGPL" >
    <div id="id_Tabla_SuministrosSinSecuenciaGPL" align='center'></div>
</div>
<div id="dialog-generarPadronLect">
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
        inicializar_med_GenerarPadronLecturas(${listaProvinciasUsuario},${usuarioProvincia},${usuarioDistrito},objPeriodo,eval("${isAbiertoPeriodoActual}") );
    });
</script>