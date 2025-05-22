<div class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">AVISO DE CONSUMOS ELEVADOS</p>
        <div align="center" >
            <hr />
            <div id="mensajeCACE_Med" class="mensaje"  style="height: auto">
                <span class="lbinfo">COMPLETE LA INFORMACI&Oacute;N CON (*)</span>
            </div>
            <hr />
            <br />
            <div>
                <div class="tdIzq">
                    <strong>OPCIONES DE CONSULTA</strong>                   
                </div>
                <hr/>
                <br/>
                <table class="w100 center"width="100%" align="center">
                    <thead> 
                        <tr>
                            <th>(*)PERIODO</th>
                            <th>(*)PROVINCIA</th>
                            <th>(*)DISTRITO</th>
                            <th>(*)CICLO</th>
                            <th>(*)SECTOR</th>
                            <th>(*)MANZANA</th>
                        </tr>
                    </thead>
                    <tbody>                        
                        <tr>
                            <td>
                                MES
                                <input id="txtMesCACE_Med" name="txtMesCACE_Med" maxlength="3" size="3" class="tdCent" >
                                A&Ntilde;O
                                <input id="txtAnioCACE_Med" name="txtAnioCACE_Med" maxlength="4" size="4" class="tdCent">
                            </td>

                            <td>
                                <input type="text" name="txtIdProvinciaCACE_Med" id="txtIdProvinciaCACE_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="1"/>
                                <input type="text" name="txtDescProvinciaCACE_Med" id="txtDescProvinciaCACE_Med" size="10" class="textUpper" readonly />
                            </td>

                            <td>
                                <input type="text" name="txtIdDistritoCACE_Med" id="txtIdDistritoCACE_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="2"/>
                                <input type="text" name="txtDescDistritoCACE_Med" id="txtDescDistritoCACE_Med" size="10" class="textUpper" readonly/>
                            </td>
                            <td>
                                <input type="text" name="txtIdCicloCACE_Med" id="txtIdCicloCACE_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="3"/>
                                <input type="text" name="txtDescCicloCACE_Med" id="txtDescCicloCACE_Med" maxlength="15" size="10" class="textUpper" readonly/>                                    
                            </td>
                            <td>
                                <input type="text" name="txtIdSectorCACE_Med" id="txtIdSectorCACE_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="4"/>
                                <input type="text" name="txtDescSectorCACE_Med" id="txtDescSectorCACE_Med" size="10" class="textUpper" readonly/>
                            </td>
                            <td>
                                <input type="text" name="txtIdManzanaCACE_Med" id="txtIdManzanaCACE_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="4"/>
                                <input type="text" name="txtDescManzanaCACE_Med" id="txtDescManzanaCACE_Med" size="10" class="textUpper" readonly/>
                            </td>                            
                        </tr>
                        <tr>
                            <td colspan="6" class="tdDer">
                                <button type="button" align="right" name="btnBuscarCACE_Med" id="btnBuscarCACE_Med" align="right"  tabindex="5">Buscar</button>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
        <br />
        <div id="div_tabla_rutasCACE_Med"  >
        </div>
        <br />
        <div class="tdDer">
            <button type="button" id="btnGenerarCACE_Med" class="tdDer" name="btnGenerarCACE_Med" >Generar Reporte</button>
        </div>
    </div>
    <input type="hidden" id="txtHPeriodoCACE_Med" name="txtHPeriodoCACE_Med">
</div>
<div  id="dialog-ConsumosSuministroCACE_Med" title="Lista de Suministros-Consumos">
    <div id="id_div_Tabla_SuministrosCC_Med" align='center'></div>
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
        inicializar_med_Consulta_Aviso_Consumos_Elevados(${listaProvinciasGenCarg},${usuarioProvincia},${usuarioDistrito}, objPeriodo);
    });    
</script>


