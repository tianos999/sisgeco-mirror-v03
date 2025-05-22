<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div>
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Emitir Padr&oacute;n de Lecturas PARA DISPOSITIVOS RF</p>
            <hr>
            <div class="mensaje">
                <div id="mensajeEPLDispositivosRF_Med"class="h20px">
                    <span class="lbinfo">LLENE LOS CAMPOS PARA EMITIR EL PADR&Oacute;N DE LECTURAS</span>
                </div>
            </div>
            <hr>
            <br>
            <div align="center">
                <table class="w100 tdCent">
                    <tr>
                        <th>(*)PERIODO</th>
                        <th>(*)PROVINCIA</th>
                        <th>(*)DISTRITO</th>
                        <th>(*)CICLO</th>
                    </tr>
                    <tr>
                        <td>
                            MES
                            <input type="text" id="txtMesEPLDispositivosRF_Med" name="txtMesEPLDispositivosRF_Med" maxlength="2" size="2" class="tdCent"/>
                            A&Ntilde;O
                            <input type="text" id="txtAnioEPLDispositivosRF_Med" name="txtAnioEPLDispositivosRF_Med" maxlength="4" size="4" class="tdCent"/>
                        </td>
                        <td><input type="text" id="txtIdProvinciaEPLDispositivosRF_Med" name="txtIdProvinciaEPLDispositivosRF_Med" size="3" maxlength="3"  class="textUpper tdCent" />
                            <input type="text" id="txtDescProvinciaEPLDispositivosRF_Med" name="txtDescProvinciaEPLDispositivosRF_Med" size="8" readonly class="textUpper" />
                        </td>
                        <td>
                            <input type="text" id="txtIdDistritoEPLDispositivosRF_Med" name="txtIdDistritoEPLDispositivosRF_Med" size="3" maxlength="3"  class="textUpper tdCent"  />
                            <input type="text" id="txtDescDistritoEPLDispositivosRF_Med" name="txtDescDistritoEPLDispositivosRF_Med" size="10"  readonly  class="textUpper"/>                            
                        </td>   
                        <td>
                            <input type="text" id="txtIdCicloEPLDispositivosRF_Med" name="txtIdCicloEPLDispositivosRF_Med" size="3" maxlength="3"  class="textUpper tdCent"  />
                            <input type="text" id="txtDescCicloEPLDispositivosRF_Med" name="txtDescCicloEPLDispositivosRF_Med" size="8"  readonly  class="textUpper"/>                            
                        </td>   
                    </tr>
                </table>                 
            </div>
            <br>
            <div >
                <button type="button" id="btnDescargarPadronEPLDispositivosRF_Med" name="btnDescargarPadronEPLDispositivosRF_Med"  >Descargar Padron de Lecturas Disp. RF</button>
            </div>
            <br />
        </div>
        <input type="hidden" id="txtHPeriodoEPLDispositivosRF_Med" name="txtHPeriodoEPLDispositivosRF_Med"/>                 
    </div>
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
        inicializar_med_EmitirPadronLecturasDispRF(${listaProvinciasUsuario},${usuarioProvincia},${usuarioDistrito}, objPeriodo,eval("${isAbiertoPeriodoActual}") );        
    });
</script>
