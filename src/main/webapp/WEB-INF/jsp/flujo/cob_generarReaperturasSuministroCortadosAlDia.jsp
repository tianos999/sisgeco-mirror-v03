<%-- 
    Document   : cob_generarReaperturasSuministroCortadosAlDia
    Created on : 13/10/2017, 09:23:16 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="div_generarReaperturasSuministro_COB">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERAR REAPERTURAS A SUMINISTROS CORTADOS QUE EST&Aacute;N AL D&Iacute;A</p>
            <div align="center">
                <hr><div class="mensaje"><div align="center" id="mensa1GRS_COB" class="lbinfo"><span class="lbinfo">SELECCIONE PAR&Aacute;METROS</span></div></div><hr>
                <table class="tdCent" width="90%">
                    <thead>
                        <tr>
                            <th>(*)PROVINCIA :</th>
                            <th>(*)DISTRITO :</th>
                            <th>(*)FECHA :</th>
                            <th></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td><input type="text" id="txtIdProvinciaGRS_COB" name="txtIdProvinciaGRS_COB" size="2" maxlength="1"  class="textUpper tdCent paramBusquedaGRS_COB" tabindex="1"/>
                                <input type="text" id="txtDescProvinciaGRS_COB" name="txtDescProvinciaGRS_COB" size="10"  readonly class="textUpper" />
                            </td>
                            <td>
                                <input type="text" id="txtIdDistritoGRS_COB" name="txtIdDistritoGRS_COB" size="2" maxlength="1"  class="textUpper tdCent paramBusquedaGRS_COB" tabindex="2"/>
                                <input type="text" id="txtDescDistritoGRS_COB" name="txtDescDistritoGRS_COB" size="15"  readonly  class="textUpper"/>
                            </td>
                            <td>
                                <input type="text" id="txtFechaGRS_COB" name="txtFechaGRS_COB" class="paramBusquedaGRS_COB" size="10" maxlength="10" placeholder="dd/mm/yyyy"/>
                            </td>
                            <td>
                                <button type="button" id="btnGenerarPrevioGRS_COB" name="btnGenerarPrevioGRS_COB" value="Previo" >Previo</button>
                                <button type="button" id="btnReiniciarPrevioGRS_COB" name="btnReiniciarPrevioGRS_COB" value="Limpiar" >Limpiar</button>
                            </td>
                        </tr>
                    </tbody>
                </table>
                
                <br/>
                <br/>
                <div>
                    <div id="div_Tabla_PrevioReaperturasSuministros_GRS_COB"></div>
                    <p></p>
                    <table >
                        <tr>
                            <td class="tDTipoServiceGRS_COB"> <label for="txtIdTipoServiceGRS_COB">SERVICE</label></td>
                            <td class="tDTipoServiceGRS_COB"> 
                                <input type="text" name="txtIdTipoServiceGRS_COB" value="" id="txtIdTipoServiceGRS_COB" size="5" maxlength="5" class="textUpper"/>
                                <input type="text" name="txtDescTipoServiceGRS_COB" value="" id="txtDescTipoServiceGRS_COB" size="30" readonly="true"/>
                            </td>
                            <td>
                                <button type="button" id="btnGenerarGRS_COB" name="btnGenerarGRS_COB" value="Generar Reaperturas" >Generar Reaperturas</button>
                            </td>
                            <td>
                                <button type="button" id="btnCerrarGRS_COB" name="btnCerrarGRS_COB" value="Cerrar" onclick="cerrarPestania();">Cerrar</button>
                            </td>
                        </tr>
                    </table>
                </div>
                <p></p>
                <div>
                </div>
            </div>
            <br />
        </div>
        <input type="hidden" id="txtHPeriodoGRS_COB" name="txtHPeriodoGRS_COB"/>
        <input type="hidden" name="id_flujo_GeneraReaperturasSuministros_COB" id="id_flujo_GeneraReaperturasSuministros_COB" value="${flowExecutionUrl}" />
    </div>
</div>

<div id="dialog-generarReaperturasSuministros_COB">
</div>
<script type="text/javascript">
    var fechaActualReaperturasSuministros_COB = '${fechaActual.getFecha()}';
    $(document).ready(function() {
        var objPeriodo = {
            periodo:{ 
                mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
            },
            listaMes : JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}')
        };
        
        inicializar_generarReaperturasSuministro_COB(${listaProvinciasUsuario},${usuarioProvincia},${usuarioDistrito},objPeriodo,${listaTipoServiceCAS});
    });
</script>