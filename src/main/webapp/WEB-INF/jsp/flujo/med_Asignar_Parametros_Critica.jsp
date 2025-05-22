<div class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">PARAMETROS PARA CRITICAR LECTURAS</p>
        <div align="center" >
            <hr />
            <div id="mensajeAPC_Med" class="mensaje"  style="height: auto">
                <p class="lbinfo">ASIGNACION DE PARAMETROS PARA CRITICAS</p>
            </div>
            <hr/>
            <br/>            
            <div>
                <div class="tdIzq">
                    <strong>OPCIONES DE CONSULTA</strong>                   
                </div>
                <hr/>
                <br/>
                <table class="w100 tdCent">
                    <thead>
                        <tr>
                            <th class="tdCent">(*)PERIODO :</th>
                            <th class="tdCent">(*)PROVINCIA :</th>
                            <th class="tdCent">(*)DISTRITO :</th>                                    
                            <th class="tdCent">(*)CICLO :</th>
                            <th class="tdCent"></th>
                        </tr>
                    </thead><tbody>                                                          
                        <tr>
                            <td>
                                MES
                                <input type="text" id="txtMesAPC_Med" name="txtMesAPC_Med" maxlength="3" size="3" class="tdCent" />
                                A&Ntilde;O
                                <input type="text" id="txtAnioAPC_Med" name="txtAnioAPC_Med" maxlength="4" size="4" class="tdCent"/>
                            </td>
                            <td>
                                <input type="text" name="txtIdProvinciaAPC_Med" id="txtIdProvinciaAPC_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="1" />
                                <input type="text" name="txtDescProvinciaAPC_Med" id="txtDescProvinciaAPC_Med" maxlength="15" size="12" class="textUpper" readonly />

                            </td>
                            <td>
                                <input type="text" name="txtIdDistritoAPC_Med" id="txtIdDistritoAPC_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="2"/>
                                <input type="text" name="txtDescDistritoAPC_Med" id="txtDescDistritoAPC_Med" maxlength="15" size="12" class="textUpper" readonly/>
                            </td>
                            <td>
                                <input type="text" name="txtIdCicloAPC_Med" id="txtIdCicloAPC_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"  tabindex="3"/>
                                <input type="text" name="txtDescCicloAPC_Med" id="txtDescCicloAPC_Med"  class="tdCent" size="12"  readonly />                                        
                            </td>
                            <td>
                                <button type="button" name="btnBuscarAPC_Med" id="btnBuscarAPC_Med" align="right"  tabindex="5">BUSCAR PARAMETROS</button>  
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/><br/>
            <div align="left"><b>PORCENTAJES PARA LAS CRITICAS:</b></div>
            <hr>
            <br>
            <div class="w70 tdIzq">
                <strong>ARRIBA Y DEBAJO DEL PROMEDIO</strong><br>
                <table class="w40" align="center">
                    <thead>
                        <tr>
                            <th class="w55"></th>
                            <th class="w35"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>DOMESTICA I</td>
                            <td><input type="text" name="txt_id_Porc_ArrAbaj_D1APC_Med" id="txt_id_Porc_ArrAbaj_D1APC_Med" class="tdCent w65" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')"  />%</td>
                        </tr>
                        <tr>
                            <td>DOMESTICA II</td>
                            <td><input type="text" name="txt_id_Porc_ArrAbaj_D2APC_Med" id="txt_id_Porc_ArrAbaj_D2APC_Med" class="tdCent w65"   maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')"  />%</td>
                        </tr>
                        <tr>
                            <td>COMERCIAL</td>
                            <td><input type="text" name="txt_id_Porc_ArrAbaj_CAPC_Med" id="txt_id_Porc_ArrAbaj_CAPC_Med" class="tdCent w65"  maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')"   />%</td>
                        </tr>
                        <tr>
                            <td>INDUSTRIAL</td>
                            <td><input type="text" name="txt_id_Porc_ArrAbaj_IAPC_Med" id="txt_id_Porc_ArrAbaj_IAPC_Med"  class="tdCent w65"  maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')"   />%</td>
                        </tr>
                        <tr>
                            <td>ESTATAL</td>
                            <td><input type="text" name="txt_id_Porc_ArrAbaj_EAPC_Med" id="txt_id_Porc_ArrAbaj_EAPC_Med"  class="tdCent w65"  maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')"   />%</td>
                        </tr>
                        <tr>
                            <td>SOCIAL</td>
                            <td><input type="text" name="txt_id_Porc_ArrAbaj_SAPC_Med" id="txt_id_Porc_ArrAbaj_SAPC_Med"  class="tdCent w65" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')"   />%</td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br>
            <div>
                <button type="button" id="btnGuardarParametrosAPC_Med" name="btnGuardarParametrosAPC_Med"  >GUARDAR PARAMETROS</button>
            </div>
        </div>
        <input type="hidden" id="txtHPeriodoAPC_Med" name="txtHPeriodoAPC_Med"/>
    </div>
</div>
<div id="dialog-guardarParametrosAPC_Med">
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
        inicializar_med_Asignar_Parametros_Critica_APC(${listaProvinciasUsuario},${usuarioProvincia},${usuarioDistrito},objPeriodo );
    });
</script>