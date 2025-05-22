<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div id="divPadreMED_CL" class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">Criticar Lecturas</p>
        <hr />
        <div id="mensajeCL_Med" class="mensaje">
            <span class="lbinfo">Proceso de Cr&iacute;tica de Lecturas</span>
        </div>
        <hr>
        <br>
        <div class="tdIzq">
            <strong>
                OPCIONES DE CONSULTA
            </strong>
        </div>
        <hr>
        <div>
            <table width="100%" align="center">
                <thead>
                    <tr>
                        <th>(*)PERIODO</th>
                        <th>(*)PROVINCIA</th>
                        <th>(*)DISTRITO</th>
                        <th>(*)CICLO</th>
                        <th>(*)SECTOR</th>
                        <th></th>
                    </tr>
                </thead>
                <tbody>                                                          
                    <tr>
                        <td>
                            MES
                            <input type="text" id="txtMesCL_Med" name="txtMesCL_Med" maxlength="2" size="2" class="tdCent"/>
                            A&Ntilde;O
                            <input type="text" id="txtAnioCL_Med" name="txtAnioCL_Med" maxlength="4" size="3" class="tdCent"/>
                        </td>
                        <td>
                            <input type="text" name="txtIdProvinciaCL_Med" id="txtIdProvinciaCL_Med" maxlength="2" size="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="1" />
                            <input type="text" name="txtDescProvinciaCL_Med" id="txtDescProvinciaCL_Med" maxlength="15" size="10" class="textUpper" readonly />
                        </td>
                        <td>
                            <input type="text" name="txtIdDistritoCL_Med" id="txtIdDistritoCL_Med" maxlength="2" size="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="2"/>
                            <input type="text" name="txtDescDistritoCL_Med" id="txtDescDistritoCL_Med" maxlength="15" size="10" class="textUpper" readonly/>
                        </td>
                        <td>
                            <input type="text" name="txtIdCicloCL_Med" id="txtIdCicloCL_Med" maxlength="2" size="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"  tabindex="3"/>
                            <input type="text" name="txtDescCicloCL_Med" id="txtDescCicloCL_Med"  class="tdCent" size="10"  readonly />                                        
                        </td>
                        <td>
                            <input type="text" name="txtIdSectorCL_Med" id="txtIdSectorCL_Med" maxlength="2" size="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="4" />
                            <input type="text" name="txtDescSectorCL_Med" id="txtDescSectorCL_Med" maxlength="15" size="10" class="textUpper" readonly/>
                        </td>

                        <td>
                            <button type="button" name="btn_BuscarCL_Med" id="btn_BuscarCL_Med" align="right"  tabindex="5">BUSCAR RUTAS</button>  
                        </td>
                    </tr>
                </tbody>
            </table>    
        </div>
        <br>           
        <table class="w100">
            <thead>
            <th class="w80"></th>
            <th class="w20"></th>
            </thead>
            <tbody> 
                <tr>
                    <td>
                        <div id="div_tabla_rutasCL_Med" class="w100" align="left" >
                        </div>
                    </td>
                    <td class="tdTop tdIzq">                        
                        <strong>SELECCIONE</strong>
                        <br>
                        RUTA INICIO&nbsp;:
                        <input type="text" id="txt_num_ruta_inicioCL_Med" name="txt_num_ruta_inicioCL_Med" size="3" maxlength="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')"  />
                        <br/><br/>
                        RUTA FIN&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;:
                        <input type="text" id="txt_num_ruta_finCL_Med" name="txt_num_ruta_finCL_Med" size="3" maxlength="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')"  />
                        <br>&nbsp;
                        <br>
                        <button type="button" name="btn_seleccionar_rangoCL_Med" id="btn_seleccionar_rangoCL_Med" >SELECCIONAR RANGO</button>                        
                        <br><br>
                        <button type="button" name="btn_chekear_todosCL_Med"  id="btn_chekear_todosCL_Med">SELECCIONAR TODOS</button>
                    </td>
                </tr>                
            </tbody>
        </table>
        <div align="left"><strong>CR&Iacute;TICAS POR:</strong></div>
        <hr>
        <div class="w95 tdIzq">
            <input type="checkbox" id="chk_atipicasCL_Med" name="chk_atipicasCL_Med" checked disabled />
            <strong>AT&Iacute;PICAS</strong>    
        </div>                        
        <br>
        <div class="w95 tdIzq">
            <strong>ARRIBA Y DEBAJO DEL PROMEDIO</strong><br>
            <table class="w100 tdIzq">
                <thead>
                    <tr>
                        <th class="w30"></th>
                        <th class="w30"></th>
                        <th class="w40"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>
                            <table class="w100 tdIzq">
                                <thead>
                                    <tr>
                                        <th class="w10"></th>
                                        <th class="w55"></th>
                                        <th class="w35"></th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr>
                                        <td></td>
                                        <td><input type="checkbox" id="chk_arriba_abajo_D1CL_Med" name="chk_arriba_abajo_D1CL_Med" checked/><label for="chk_arriba_abajo_D1CL_Med"> DOMESTICA I </label></td>
                                        <td><input type="text" name="txtIdPorc_ArrAbaj_D1CL_Med" id="txtIdPorc_ArrAbaj_D1CL_Med" class="tdCent w65 autocomp ui-autocomplete-input" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num_car')" disabled />%</td>
                                    </tr>
                                    <tr>
                                        <td></td>
                                        <td><input type="checkbox" id="chk_arriba_abajo_D2CL_Med" name="chk_arriba_abajo_D2CL_Med" checked/> <label for="chk_arriba_abajo_D2CL_Med">DOMESTICA II </label></td>
                                        <td><input type="text" name="txtIdPorc_ArrAbaj_D2CL_Med" id="txtIdPorc_ArrAbaj_D2CL_Med" class="tdCent w65 autocomp ui-autocomplete-input"   maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num_car')" disabled />%</td>
                                    </tr>
                                    <tr>
                                        <td></td>
                                        <td><input type="checkbox" id="chk_arriba_abajo_CCL_Med" name="chk_arriba_abajo_CCL_Med" checked /><label for="chk_arriba_abajo_CCL_Med"> COMERCIAL</label> </td>
                                        <td><input type="text" name="txtIdPorc_ArrAbaj_CCL_Med" id="txtIdPorc_ArrAbaj_CCL_Med" class="tdCent w65 autocomp ui-autocomplete-input"  maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num_car')" disabled  />%</td>
                                    </tr>
                                    <tr>
                                        <td></td>
                                        <td><input type="checkbox" id="chk_arriba_abajo_ICL_Med" name="chk_arriba_abajo_ICL_Med"  checked/><label for="chk_arriba_abajo_ICL_Med"> INDUSTRIAL </label></td>
                                        <td><input type="text" name="txtIdPorc_ArrAbaj_ICL_Med" id="txtIdPorc_ArrAbaj_ICL_Med"  class="tdCent w65 autocomp ui-autocomplete-input"  maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num_car')" disabled  />%</td>
                                    </tr>
                                    <tr>
                                        <td></td>
                                        <td><input type="checkbox" id="chk_arriba_abajo_ECL_Med" name="chk_arriba_abajo_ECL_Med" checked /><label for="chk_arriba_abajo_ECL_Med"> ESTATAL </label></td>
                                        <td><input type="text" name="txtIdPorc_ArrAbaj_ECL_Med" id="txtIdPorc_ArrAbaj_ECL_Med"  class="tdCent w65 autocomp ui-autocomplete-input"  maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num_car')" disabled  />%</td>
                                    </tr>
                                    <tr>
                                        <td></td>
                                        <td><input type="checkbox" id="chk_arriba_abajo_SCL_Med" name="chk_arriba_abajo_SCL_Med" checked /><label for="chk_arriba_abajo_SCL_Med"> SOCIAL </label></td>
                                        <td><input type="text" name="txtIdPorc_ArrAbaj_SCL_Med" id="txtIdPorc_ArrAbaj_SCL_Med"  class="tdCent w65 autocomp ui-autocomplete-input" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num_car')" disabled  />%</td>
                                    </tr>
                                </tbody>
                            </table>
                        </td>
                        <td>
                            <table class="w100 tdIzq">
                                <thead>
                                    <tr>
                                        <th class="w65"></th>
                                        <th class="w35"></th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr rowspan="6">
                                        <td><strong>&Delta;x CONSUMO RESPECTO AL PROMEDIO >=</strong></td>
                                        <td><input type="text" name="txtDiferenciaConsumo_CL_Med" id="txtDiferenciaConsumo_CL_Med"  class="tdCent w65 autocomp ui-autocomplete-input" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num')" /></td>
                                    </tr>
                                </tbody>
                            </table>
                        </td>
                        <td></td>
                    </tr>
                </tbody>
            </table>
        </div>
        <div class="w95 tdIzq">
            <input type="checkbox" id="chk_igual_cero_CL_Med" name="chk_igual_cero_CL_Med" checked />
            <strong>CONSUMO IGUAL A CERO </strong>    
        </div>  
        <div class="w95 tdIzq">
            <input type="checkbox" id="chk_menor_cero_CL_Med" name="chk_menor_cero_CL_Med" checked/>
            <strong>CONSUMO NEGATIVO</strong>    
        </div>
        <div class="w95 tdIzq" id="id_divImpedimentosCL_Med">
            <input type="checkbox" id="chk_ImpedimentosCL_Med"  name="chk_ImpedimentosCL_Med"  />
            <strong>IMPEDIMENTOS</strong>
        </div>
        <div id="div_tabla_ObservacionesCL_Med"  >
        </div>
        <br/>
        <div>
            <button type="button" id="btn_GenerarCriticaCL_Med" name="btn_GenerarCriticaCL_Med"  >GENERAR CR&Iacute;TICA</button>
            <button type="button" id="btn_GenerarCritica_PDFCL_Med" name="btn_GenerarCritica_PDFCL_Med"  >VER DETALLES DE CR&Iacute;TICAS</button>
            <button type="button" id="btn_GenerarCritica_XLSCL_Med" name="btn_GenerarCritica_XLSCL_Med"  >GENERAR EXCEL DE CR&Iacute;TICAS</button>            
        </div>
    </div>
    <input type="hidden" id="txtHFlujoCL_Med" name="txtHFlujoCL_Med" value="<c:out value="${flowExecutionUrl}"></c:out>"/>
    <input type="hidden" id="txtHPeriodoCL_Med" name="txtHPeriodoCL_Med"/>
</div>

<div id="dialog-ConfirmaGenerarCriticasCL_Med">
</div>

<script type="text/javascript">     
    $(document).ready(function(){  
       
        if(eval("${isAbiertoPeriodoActual}")){
            var objPeriodo = {
                periodo:{ 
                    mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                    anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
                },
                listaMes : JSON.parse('${listaMes}'),
                listaAnio: JSON.parse('${listaAnio}')
            };
        }else {
            var objPeriodo = {
                periodo:{ 
                    mes : 1,
                    anio : 1900
                },
                listaMes : JSON.parse('${listaMes}'),
                listaAnio: JSON.parse('${listaAnio}')
            };
        }
        inicializar_med_CriticarLecturas(${listaProvinciasUsuario},${usuarioProvincia}, ${usuarioDistrito}, objPeriodo,eval("${isAbiertoPeriodoActual}"));        
    });
</script>
