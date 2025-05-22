<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div>
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Emitir Padr&oacute;n de Lecturas</p>
            <hr>
            <div class="mensaje">
                <div id="mensajeEPL_Med"class="h20px">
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
                        <th>(*)SECTOR</th>
                        <!--<th>(*)RUTA</th>-->
                    </tr>
                    <tr>
                        <td>
                            MES
                            <input type="text" id="txtMesEPL_Med" name="txtMesEPL_Med" maxlength="2" size="2" class="tdCent"/>
                            A&Ntilde;O
                            <input type="text" id="txtAnioEPL_Med" name="txtAnioEPL_Med" maxlength="4" size="4" class="tdCent"/>
                        </td>
                        <td><input type="text" id="txtIdProvinciaEPL_Med" name="txtIdProvinciaEPL_Med" size="3" maxlength="3"  class="textUpper tdCent" />
                            <input type="text" id="txtDescProvinciaEPL_Med" name="txtDescProvinciaEPL_Med" size="8" readonly class="textUpper" />
                        </td>
                        <td>
                            <input type="text" id="txtIdDistritoEPL_Med" name="txtIdDistritoEPL_Med" size="3" maxlength="3"  class="textUpper tdCent"  />
                            <input type="text" id="txtDescDistritoEPL_Med" name="txtDescDistritoEPL_Med" size="10"  readonly  class="textUpper"/>                            
                        </td>   
                        <td>
                            <input type="text" id="txtIdCicloEPL_Med" name="txtIdCicloEPL_Med" size="3" maxlength="3"  class="textUpper tdCent"  />
                            <input type="text" id="txtDescCicloEPL_Med" name="txtDescCicloEPL_Med" size="8"  readonly  class="textUpper"/>                            
                        </td>   
                        <td>
                            <input type="text" id="txtIdSectorEPL_Med" name="txtIdSectorEPL_Med" size="3" maxlength="3"  class="textUpper tdCent"  />
                            <input type="text" id="txtDescSectorEPL_Med" name="txtDescSectorEPL_Med" size="10" readonly  class="textUpper"/>                            
                        </td>   
                        <td id="ColumnaRutaLecturaEPL_Med">
                            <input type="text" id="txtIdRutaEPL_Med" name="txtIdRutaEPL_Med" size="3" maxlength="3"  class="textUpper tdCent" />
                            <input type="text" id="txtDescRutaEPL_Med" name="txtDescRutaEPL_Med" size="10"  readonly  class="textUpper"/>                            
                        </td>   
                    </tr>
                </table>                 
            </div>
            <br>
            <div >
                <button type="button" id="btnDescargarPadronEPL_Med" name="btnDescargarPadronEPL_Med"  >Descargar Padron de Lecturas</button>
            </div>
            <br />
        </div>
        <input type="hidden" id="txtHPeriodoEPL_Med" name="txtHPeriodoEPL_Med"/>                 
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
        inicializar_med_EmitirPadronLecturas(${listaProvinciasUsuario},${usuarioProvincia},${usuarioDistrito}, objPeriodo,eval("${isAbiertoPeriodoActual}") );        
    });
</script>
