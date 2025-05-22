<%-- 
    Document   : med_corregirLecturasOrigenPadron
    Created on : 15/02/2016, 08:18:58 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jstl/core" prefix="c"  %>
<!DOCTYPE html>
<div id="divPadreCLOP_Med">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CORREGIR LECTURA ORIGEN PADR&Oacute;N DE LECTURAS</p>

            <hr/>
            <div id="mensajeCLOP_Med" class="mensaje">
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
                                <input type="text" id="txtMesCLOP_Med" name="txtMesCLOP_Med" maxlength="3" size="3" />
                                A&Ntilde;O
                                <input type="text" id="txtAnioCLOP_Med" name="txtAnioCLOP_Med" maxlength="4" size="4"/>
                            </td>                            
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div class="center w100">                
                SUMINISTRO:
                <input type="text" id="txtNumInscripcionCLOP_Med" class="tdCent" name="txtNumInscripcionCLOP_Med" value="" size="22" maxlength="12" onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ. AVANZ. F3"/>  
                <button type="button" id="btnConsultarCLOP_Med" name="btnConsultarCLOP_Med">CONSULTAR</button>                                    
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
                            <td><input type="text" id="txtNumInscripcionHCCLOP_Med" name="txtNumInscripcionHCCLOP_Med" disabled  class="txtLabel textUpper pdCLOP_Med"/></td>
                            <td>LECTURA</td>
                            <td><input type="text" id="txtLecturaHCCLOP_Med" name="txtLecturaHCCLOP_Med" disabled  class="txtLabel textUpper pdCLOP_Med"/></td>
                            <td>LECTURA CRITICADA</td>
                            <td><input type="text" id="txtEsLecturaCriticadaHCCLOP_Med" name="txtEsLecturaCriticadaHCCLOP_Med" disabled size="4"  class=" lbinfo txtLabel textUpper pdCLOP_Med " /></td>                            
                        </tr>
                        <tr>
                            <td>PERIODO ACTUAL</td>
                            <td><input type="text" id="txtPeriodoHCCLOP_Med" name="txtPeriodoHCCLOP_Med" disabled  class="txtLabel textUpper pdCLOP_Med"/></td>
                            <td>FECHA DE LECTURA</td>
                            <td><input type="text" id="txtFechaLecturaHCCLOP_Med" name="txtFechaLecturaHCCLOP_Med" disabled  class="txtLabel textUpper pdCLOP_Med"/></td>
                            <td>LECTURA FINAL</td>
                            <td><input type="text" id="txtEsLecturaFinalHCCLOP_Med" name="txtEsLecturaFinalHCCLOP_Med" disabled size="4"  class=" lbinfo txtLabel textUpper pdCLOP_Med "/></td>                            
                        </tr>
                        <tr>
                            <td>N&Uacute;MERO DE MEDIDOR</td>
                            <td><input type="text" id="txtNumMedidorHCCLOP_Med" name="txtNumMedidorHCCLOP_Med" disabled  class="txtLabel textUpper pdCLOP_Med"/></td>
                            <td>T. DE CR&Iacute;TICA DE LECT.</td>
                            <td><input type="text" id="txtTipoCriticaHCCLOP_Med" name="txtTipoCriticaHCCLOP_Med" disabled  class="txtLabel textUpper pdCLOP_Med"/></td>
                            <td>LEVAN. CR&Iacute;TICA</td>
                            <td><input type="text" id="txtLevantadaCriticaHCCLOP_Med" name="txEstaLevantadaCriticaHCCLOP_Med" disabled size="4"  class="txtLabel textUpper pdCLOP_Med"/></td>
                        </tr>
                        <tr>
                            <td>TIPO DE OBSERVACI&Oacute;N</td>
                            <td colspan="3">                            
                                <input type="text" id="txtObservacionHCCLOP_Med" name="txtObservacionHCCLOP_Med" disabled  class="txtLabel textUpper pdCLOP_Med"/></td>                            
                            <td>APL. GRADUALIDAD</td>
                            <td><input type="text" id="txtAplicaGradualidadHCCLOP_Med" name="txtAplicaGradualidadHCCLOP_Med" disabled size="4" class="txtLabel textUpper pdCLOP_Med"/></td>
                        </tr>
                        <tr>
                            <td>CATEGOR&Iacute;A</td>
                            <td><input type="text" id="txtCategoriaHCCLOP_Med" name="txtCategoriaHCCLOP_Med" disabled  class="txtLabel textUpper pdCLOP_Med"/></td>
                            <td align="center">LECTURA ANTERIOR</td>
                            <td><input type="text" id="txtLecturaAntHCCLOP_Med" name="txtLecturaAntHCCLOP_Med" disabled  class="txtLabel textUpper pdCLOP_Med"/></td>
                            <td align="center">RANGO MAX. AT&Iacute;PICA</td>
                            <td><input type="text" id="txtRangoMaxAtipicaHCCLOP_Med" name="txtRangoMaxAtipicaHCCLOP_Med" disabled  class="txtLabel textUpper pdCLOP_Med"/></td>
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
                        <td> <label for="txtFechaLevantarCLOP_Med">(*)FECHA DE NUEVA LECTURA</label></td>
                        <td>
                            <input type="text" id="txtFechaLevantarCLOP_Med" name="txtFechaLevantarCLOP_Med"  readonly class="pdLCLOP_Med tdCent"/>
                        </td>
                        <td> <label for="txtNuevaLecturaCLOP_Med">(*)NUEVA LECTURA</label></td>
                        <td>
                            <input type="text" id="txtNuevaLecturaCLOP_Med" name="txtNuevaLecturaCLOP_Med" class="pdLCLOP_Med tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="7"/>
                        </td>
                    </tr>
                    <tr>
                        <td> <label for="txtIdImpedimentoCLOP_Med">IMPEDIMENTO</label></td>
                        <td colspan="3"> 
                            <input type="text" name="txtIdImpedimentoCLOP_Med" value="" id="txtIdImpedimentoCLOP_Med" size="5" maxlength="5" class="textUpper pdLCLOP_Med"/>
                            <input type="text" name="txtDescripcionImpedimentoCLOP_Med" value="" id="txtDescripcionImpedimentoCLOP_Med" size="30" readonly="true" class="pdLCLOP_Med"/>
                        </td>
                    </tr>
                    <tr>
                        <td> <label for="txtIdObservacionCLOP_Med">OBSERVACI&Oacute;N</label></td>
                        <td colspan="3"> 
                            <input type="text" name="txtIdObservacionCLOP_Med" value="" id="txtIdObservacionCLOP_Med" size="5" maxlength="5" class="textUpper pdLCLOP_Med"/>
                            <input type="text" name="txtDescripcionObservacionCLOP_Med" value="" id="txtDescripcionObservacionCLOP_Med" size="30" readonly="true" class="pdLCLOP_Med"/>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="4" align="center">
                        </td>
                    </tr>
                    <tr>
                        <td colspan="4" align="center">
                            <button type="button" id="btnLevantarCLOP_Med" name="btnLevantarCLOP_Med" >CORREGIR LECTURA</button>
                        </td>
                    </tr>
                </tbody>
            </table>
        </div>
        <input type="hidden" name="idFlujoCLOP_Med" id="idFlujoCLOP_Med" value="${flowExecutionUrl}" />
        <input type="hidden" name="fechaActualCLOP_Med" id="fechaActualCLOP_Med" value="${fechaActual.getFecha()}" />            
        <input type="hidden" id="txtHNumHistoricoMedidorCLOP_Med" name="txtHNumHistoricoMedidorCLOP_Med" class="pdCLOP_Med"/>
        <input type="hidden" id="txtHPeriodoCLOP_Med" name="txtHPeriodoCLOP_Med" />
        <input type="hidden" id="hiddenNombreTitularSuministroHCCLOP_Med" name="hiddenNombreTitularSuministroHCCLOP_Med" class="pdLCLOP_Med tdCent" />
        <input type="hidden" id="hiddenIdMedidorPeriodoActualCLOP_Med" class="pdLCLOP_Med tdCent"/>
        <input type="hidden" id="hiddenIdMedidorPeriodoAnteriorCLOP_Med" class="pdLCLOP_Med tdCent"/>
        <input type="hidden" id="hiddenLecturaPeriodoAnteriorCLOP_Med" class="pdLCLOP_Med tdCent"/>
        <input type="hidden" id="hiddenLimiteSuperiorCriticaAtipicaCLOP_Med" class="pdLCLOP_Med tdCent"/>
        <input type="hidden" id="hiddenLimiteInferiorCriticaArribaDebajoPromedioCLOP_Med" class="pdLCLOP_Med tdCent"/>
        <input type="hidden" id="hiddenLimiteSuperiorCriticaArribaDebajoPromedioCLOP_Med" class="pdLCLOP_Med tdCent"/>
        <input type="hidden" id="hiddenVolumenPromedioSuministroCLOP_Med" class="pdLCLOP_Med tdCent"/>
    </div>
</div>

<div id="dialog-ConfirmaCorregirLecturaCLOP_Med" title="MENSAJE DE CONFIRMACI&Oacute;N">
    <p align="center" id="msjConfirmaCorregirLecturaCLOP_Med"></p>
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
        inicializar_med_corregirLecturasOrigenPadron(objPeriodo,'${listaImpedimentosMedicion}','${listaObservacionesMedicion}');              
    });    
</script>