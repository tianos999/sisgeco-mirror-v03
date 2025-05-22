<div class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR CONSUMOS</p>
        <div align="center" >
            <hr />
            <div id="mensaje_CC_Med" class="mensaje"  style="height: auto">
                <span class="lbinfo">INGRESE PROVINCIA, DISTRITO, CICLO Y SECTOR</span>
            </div>
            <hr>
            <br>
            <div>
                <div class="tdIzq">
                    <strong>OPCIONES DE CONSULTA</strong>                   
                </div>
                <hr/>
                <br/>
                <table class="w100 center" width="100%" align="center">
                    <thead> 
                        <tr>
                            <th>(*)PERIODO</th>
                            <th>(*)PROVINCIA</th>
                            <th>(*)DISTRITO</th>
                            <th>(*)CICLO</th>
                            <th>(*)SECTOR</th>                            
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>
                                MES
                                <input type="text" id="txtMesCC_MED" name="txtMesCC_MED" maxlength="3" size="3" class="tdCent" />
                                A&Ntilde;O
                                <input type="text" id="txtAnioCC_MED" name="txtAnioCC_MED" maxlength="4" size="4" class="tdCent"/>
                            </td>
                            <td>
                                <input type="text" name="txtIdProvinciaCC_Med" id="txtIdProvinciaCC_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="1"/>
                                <input type="text" name="txtDescProvinciaCC_Med" id="txtDescProvinciaCC_Med" maxlength="15" size="10" class="textUpper" readonly />
                            </td>

                            <td>
                                <input type="text" name="txtIdDistritoCC_Med" id="txtIdDistritoCC_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="2"/>
                                <input type="text" name="txtDescDistritoCC_Med" id="txtDescDistritoCC_Med" maxlength="15" size="10" class="textUpper" readonly/>
                            </td>
                            <td>
                                <input type="text" name="txtIdCiclo_CC_Med" id="txtIdCiclo_CC_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="4"/>
                                <input type="text" name="txtDescCiclo_CC_Med" id="txtDescCiclo_CC_Med" maxlength="15" size="10" class="textUpper" readonly/>                                    
                            </td>
                            <td>
                                <input type="text" name="txtIdSectorCC_Med" id="txtIdSectorCC_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="3"/>
                                <input type="text" name="txtDescSectorCC_Med" id="txtDescSectorCC_Med" maxlength="15" size="10" class="textUpper" readonly/>
                            </td>                            
                            <td>
                                <button type="button" align="right" name="btn_Buscar_CC_Med" id="btn_Buscar_CC_Med" tabindex="5">CONSULTAR</button>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br>
            <div id="div_tabla_rutas_CC_Med"  >
            </div>
        </div>
        <input type="hidden" id="txtHPeriodoCC_Med" name="txtHPeriodoCC_Med">
    </div>
</div>
<div  id="dialog-ConsumosSuministro_CC_Med" title="Lista de Suministros-Consumos">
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
        inicializar_med_Consulta_Consumos(${listaProvinciasUsuario},${usuarioProvincia},${usuarioDistrito}, objPeriodo);        
    });
</script>


