<div id="divSeguimientoProgramaCortes">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SEGUIMIENTO PROGRAMA DE CORTES</p>
            <hr><div id="mensajeSeguimientoProgramaCortesSPC_Cob" class="mensaje"><span class="lbinfo">INGRESE N&Uacute;MERO DE PROGRAMA DE CORTES</span></div> <hr>
            <table width="100%" align="center"  id="tablaSeguiProgCortes_Cob">
                    <thead>
                        <tr>
                            <th>(*)PERIODO</th>
                            <th>(*)PROVINCIA</th>
                            <th>(*)DISTRITO</th>
                            <th>(*)CICLO</th>
                            <th>(*)N&#176 DE PROGRAMA</th>
                        </tr>
                    </thead>
                    <tbody>                                    
                        <tr>
                            <td>
                                MES
                                <input type="text" id="txtMesSPC_Cob" name="txtMesSPC_Cob" maxlength="2" size="2" />
                                A&Ntilde;O
                                <input type="text" id="txtAnioSPC_Cob" name="txtAnioSPC_Cob" maxlength="4" size="4"/>
                            </td>
                            <td>
                                <input type="text" id="txt_idProvinciaSPC_Cob" name="txt_idProvinciaSPC_Cob" size="3" maxlength="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="1"/> 
                                <input type="text" id="txt_descProvinciaSPC_Cob" name="txt_descProvinciaSPC_Cob"  maxlength="15" size="10" class="textUpper" readonly/>
                            </td>
                            <td>
                                <input type="text" id="txt_idDistritoSPC_Cob" name="txt_idDistritoSPC_Cob" size="2" maxlength="3" onkeypress="return (event, 'num_car')" class="tdCent" tabindex="2"/>  
                                <input type="text" id="txt_descDistritoSPC_Cob" name="txt_descDistritoSPC_Cob" maxlength="15" size="10" readonly  class="textUpper"/>
                            </td>
                            <td>
                                <input type="text" name="txtIdCicloSPC_Cob" id="txtIdCicloSPC_Cob" maxlength="2" size="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"  tabindex="3"/>
                                <input type="text" name="txtDescCicloSPC_Cob" id="txtDescCicloSPC_Cob"  class="textUpper" size="10"  readonly />                                        
                            </td>
                            <td>
                                <input type="text" name="txt_numProgramaCortesBuscarSPC_Cob" id="txt_numProgramaCortesBuscarSPC_Cob" maxlength="10" size="10" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')"  tabindex="4"/>
                            </td>
                            </tr>
                    </tbody>
                </table>
                <br/>
                <div>                    
                    <button type="button" id="btn_imprimirProgCortesSPC_Cob" name="btn_imprimirProgCortesSPC_Cob"  tabindex="7">IMPRIMIR PROGRAMA</button>
                </div>
        </div>
    </div>
    <input type="hidden" id="txtHPeriodoSPC_Cob" name="txtHPeriodoSPC_Cob"/>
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
        inicializar_cob_seguimientoProgramaCortes(${listaProvinciasUsuario},${usuarioProvincia}, ${usuarioDistrito}, objPeriodo);
    });
</script>