<%-- 
    Document   : med_levantarCriticas
    Created on : 08/09/2011, 05:38:21 PM
    Author     : pablojesus
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jstl/core" prefix="c"  %>
<!DOCTYPE html>
<div id="divPadreLC_Med">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">LEVANTAR CR&Iacute;TICA INDIVIDUAL</p>

            <hr/>
            <div id="mensajeLC_Med" class="mensaje">
                <span class="lbinfo">INGRESE SUMINISTRO</span>
            </div>
            <hr/>
            <br/>
            <div class="tdIzq">
                <strong>OPCIONES DE CONSULTA</strong>                   
            </div>
            <hr/>
            <div>
                <table class="w100" align="center">
                    <thead>
                        <tr>
                            <th></th>                            
                        </tr>
                    </thead><tbody>                                                          
                        <tr>
                            <td align='center'>
                                (*)PERIODO:&nbsp;&nbsp;
                                MES
                                <input type="text" id="txtMesLC_Med" name="txtMesLC_Med" maxlength="3" size="3" />
                                A&Ntilde;O
                                <input type="text" id="txtAnioLC_Med" name="txtAnioLC_Med" maxlength="4" size="4"/>
                            </td>                            
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div class="center w100">                
                SUMINISTRO:
                <input type="text" id="txtNumInscripcionLC_Med" class="tdCent" name="txtNumInscripcionLC_Med" value="" size="22" maxlength="12" onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ. AVANZ. F3"/>  
                <button type="button" id="btnConsultarLC_Med" name="btnConsultarLC_Med">CONSULTAR</button>                                    
            </div>
            <br/>
            <div class="tdIzq w100">
                <strong>HIST&Oacute;RICO DE LECTURAS DEL SUMINISTRO EN PERIODO</strong>
                <hr/>
                <br/>
                <table class="w100" cellspacing="5" > 
                    <thead>
                        <tr>
                            <th class="w20"></th>
                            <th class="w15"></th>
                            <th class="w20"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>SUMINISTRO</td>
                            <td><input type="text" id="txtNumInscripcionHCLC_Med" name="txtNumInscripcionHCLC_Med" disabled  class="txtLabel textUpper pdLC_Med"/></td>
                            <td>LECTURA</td>
                            <td><input type="text" id="txtLecturaHCLC_Med" name="txtLecturaHCLC_Med" disabled  class="txtLabel textUpper pdLC_Med"/></td>
                            <td>LECTURA CRITICADA</td>
                            <td><input type="text" id="txtEsLecturaCriticadaHCLC_Med" name="txtEsLecturaCriticadaHCLC_Med" disabled size="4"  class=" lbinfo txtLabel textUpper pdLC_Med " /></td>                            
                        </tr>
                        <tr>
                            <td>PERIODO ACTUAL</td>
                            <td><input type="text" id="txtPeriodoHCLC_Med" name="txtPeriodoHCLC_Med" disabled  class="txtLabel textUpper pdLC_Med"/></td>
                            <td>FECHA DE LECTURA</td>
                            <td><input type="text" id="txtFechaLecturaHCLC_Med" name="txtFechaLecturaHCLC_Med" disabled  class="txtLabel textUpper pdLC_Med"/></td>
                            <td>LECTURA FINAL</td>
                            <td><input type="text" id="txtEsLecturaFinalHCLC_Med" name="txtEsLecturaFinalHCLC_Med" disabled size="4"  class=" lbinfo txtLabel textUpper pdLC_Med "/></td>                            
                        </tr>
                        <tr>
                            <td>N&Uacute;MERO DE MEDIDOR</td>
                            <td><input type="text" id="txtNumMedidorHCLC_Med" name="txtNumMedidorHCLC_Med" disabled  class="txtLabel textUpper pdLC_Med"/></td>
                            <td>T. DE CR&Iacute;TICA DE LECT.</td>
                            <td><input type="text" id="txtTipoCriticaHCLC_Med" name="txtTipoCriticaHCLC_Med" disabled  class="txtLabel textUpper pdLC_Med"/></td>
                            <td>LEVAN. CR&Iacute;TICA</td>
                            <td><input type="text" id="txtLevantadaCriticaHCLC_Med" name="txEstaLevantadaCriticaHCLC_Med" disabled size="4"  class="txtLabel textUpper pdLC_Med"/></td>
                        </tr>
                        <tr>
                            <td>TIPO DE OBSERVACI&Oacute;N</td>
                            <td colspan="3">                            
                                <input type="text" id="txtObservacionHCLC_Med" name="txtObservacionHCLC_Med" disabled  class="txtLabel textUpper pdLC_Med"/></td>                            
                            <td>APL. GRADUALIDAD</td>
                            <td><input type="text" id="txtAplicaGradualidadHCLC_Med" name="txtAplicaGradualidadHCLC_Med" disabled size="4" class="txtLabel textUpper pdLC_Med"/></td>
                        </tr>                                                  
                    </tbody>
                </table>
            </div>  
            <br/>
            <div>
                
                
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                
                
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                
            </div>
            <table border="0" width="75%" align="left">
                <thead>
                    <tr>
                        <th width="20%"></th>
                        <th width="30%"></th>
                        <th width="20%"></th>
                        <th width="30%"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td> <label for="txtFechaLevantarLC_Med">(*)FECHA DE NUEVA LECTURA</label></td>
                        <td>
                            <input type="text" id="txtFechaLevantarLC_Med" name="txtFechaLevantarLC_Med"  readonly class="pdLCNL_Med tdCent"/>
                        </td>
                        <td> <label for="txtNuevaLecturaLC_Med">(*)NUEVA LECTURA</label></td>
                        <td>
                            <input type="text" id="txtNuevaLecturaLC_Med" name="txtNuevaLecturaLC_Med" class="pdLCNL_Med tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="7"/>
                        </td>
                    </tr>
                    <tr>
                        <td> <label for="txtIdImpedimentoLC_Med">IMPEDIMENTO</label></td>
                        <td colspan="3"> 
                            <input type="text" name="txtIdImpedimentoLC_Med" value="" id="txtIdImpedimentoLC_Med" size="5" maxlength="5" class="textUpper pdLCNL_Med"/>
                            <input type="text" name="txtDescripcionImpedimentoLC_Med" value="" id="txtDescripcionImpedimentoLC_Med" size="30" readonly="true" class="pdLCNL_Med"/>
                        </td>
                    </tr>
                    <tr>
                        <td> <label for="txtIdObservacionLC_Med">OBSERVACI&Oacute;N</label></td>
                        <td colspan="3"> 
                            <input type="text" name="txtIdObservacionLC_Med" value="" id="txtIdObservacionLC_Med" size="5" maxlength="5" class="textUpper pdLCNL_Med"/>
                            <input type="text" name="txtDescripcionObservacionLC_Med" value="" id="txtDescripcionObservacionLC_Med" size="30" readonly="true" class="pdLCNL_Med"/>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="4" align="center">
                        </td>
                    </tr>
                    <tr>
                        <td colspan="4" align="center">
                            <button type="button" id="btnLevantarLC_Med" name="btnLevantarLC_Med" >LEVANTAR CR&Iacute;TICA</button>
                        </td>
                    </tr>
                </tbody>
            </table>
        </div>
        <input type="hidden" name="idFlujoLC_Med" id="idFlujoLC_Med" value="${flowExecutionUrl}" />
        <input type="hidden" name="fechaActualLC_Med" id="fechaActualLC_Med" value="${fechaActual.getFecha()}" />            
        <input type="hidden" id="txtHNumHistoricoMedidorLC_Med" name="txtHNumHistoricoMedidorLC_Med" class="pdLC_Med"/>
        <input type="hidden" id="txtHPeriodoLC_Med" name="txtHPeriodoLC_Med" />
    </div>
</div>

<div id="dialog-ConfirmaCancelarLevantarCriticas" title="MENSAJE DE CONFIRMACI&Oacute;N">
    <p align="center" id="msjConfirmaCancelarLevantarCriticas"></p>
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
        inicializar_med_levantarCriticas(objPeriodo,'${listaImpedimentosMedicion}','${listaObservacionesMedicion}');              
    });    
</script>
