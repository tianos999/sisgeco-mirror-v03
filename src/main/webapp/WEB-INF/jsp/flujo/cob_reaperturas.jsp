<div id="divReaperturasConexion">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REAPERTURAS DE CONEXI&Oacute;N</p>
            <hr><div id="mensajeReaperturaConexionRC_Cob" class="mensaje"><span class="lbinfo">SELECCIONE PAR&Aacute;METROS</span></div> <hr>
            <table width="100%" align="center"  id="tablaReaperturaConexionRC_Cob">
                    <thead>
                        <tr>
                            <th>(*)PERIODO</th>
                            <th>(*)PROVINCIA</th>
                            <th>(*)DISTRITO</th>
                            <th>(*)CICLO</th>
                            <th class="tdCent"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>
                                MES
                                <input type="text" id="txtMesRC_Cob" name="txtMesRC_Cob" class="paramBusquedaRC_Cob" maxlength="2" size="2" />
                                A&Ntilde;O
                                <input type="text" id="txtAnioRC_Cob" name="txtAnioRC_Cob" class="paramBusquedaRC_Cob" maxlength="4" size="4"/>
                            </td>
                            <td>
                                <input type="text" id="txt_idProvinciaRC_Cob" name="txt_idProvinciaRC_Cob" size="3" maxlength="3" class="tdCent paramBusquedaRC_Cob" onkeydown="return permiteOnkeyDown(event, 'num_car');" tabindex="1"/> 
                                <input type="text" id="txt_descProvinciaRC_Cob" name="txt_descProvinciaRC_Cob"  maxlength="15" size="10" class="textUpper" readonly/>
                            </td>
                            <td>
                                <input type="text" id="txt_idDistritoRC_Cob" name="txt_idDistritoRC_Cob" size="2" maxlength="3" onkeypress="return (event, 'num_car');" class="tdCent paramBusquedaRC_Cob" tabindex="2"/>
                                <input type="text" id="txt_descDistritoRC_Cob" name="txt_descDistritoRC_Cob" maxlength="15" size="10" readonly  class="textUpper"/>
                            </td>
                            <td>
                                <input type="text" name="txtIdCicloRC_Cob" id="txtIdCicloRC_Cob" maxlength="2" size="3" class="tdCent paramBusquedaRC_Cob" onkeydown="return permiteOnkeyDown(event, 'num_car');"  tabindex="3"/>
                                <input type="text" name="txtDescCicloRC_Cob" id="txtDescCicloRC_Cob"  class="textUpper" size="10"  readonly />
                            </td> 
                            <td>
                                <button type="button" id="btnGenerarPrevioRC_Cob" name="btnGenerarPrevioRC_Cob" value="Previo" >Previo</button>
                                <button type="button" id="btnReiniciarPrevioRC_Cob" name="btnReiniciarPrevioRC_Cob" value="Limpiar" >Limpiar</button>
                            </td>
                            </tr>
                    </tbody>
                </table>
                <br/>
                <br/>
                <div>
                    <div id="div_Tabla_PrevioReaperturas_RC_Cob"></div>
                </div>
                <p></p>
                <div>
                    <button type="button" id="btn_imprimirReaperturasRC_Cob" name="btn_imprimirReaperturasRC_Cob"  tabindex="7">IMPRIMIR/DERIVAR</button>
                </div>
        </div>
    </div>
    <input type="hidden" id="txtHPeriodoRC_Cob" name="txtHPeriodoRC_Cob"/>
    <input type="hidden" name="id_flujo_ReaperturasRC_Cob" id="id_flujo_ReaperturasRC_Cob" value="${flowExecutionUrl}" />
</div>
<script type="text/javascript">
    $(document).ready(function(){
        var objPeriodo = {
            periodo:{ 
                mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
            },
            listaMes : JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}')
        };     
        inicializar_cob_reaperturas(${listaProvinciasUsuario},${usuarioProvincia}, ${usuarioDistrito}, objPeriodo);
    });
</script>