<%-- 
    Document   : med_ingresarLecturaSuministro
    Created on : 23/03/2017, 01:18:42 PM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html>
<div id="divPadreILS_Med">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">INGRESAR LECTURA A SUMINISTRO QUE NO SALIÓ EN PADR&Oacute;N DE LECTURAS</p>

            <hr/>
            <div id="mensajeILS_Med" class="mensaje">
                <span class="lbinfo">INGRESE SUMINISTRO</span>
            </div>
            <hr/>
            <br/>
            <div class="tdIzq">
                <strong>OPCIONES DE CONSULTA</strong>                   
            </div>
            <hr/>
            <br/>
            <div class="center w100">                
                SUMINISTRO:
                <input type="text" id="txtNumInscripcionILS_Med" class="tdCent" name="txtNumInscripcionILS_Med" value="" size="22" maxlength="12" onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ. AVANZ. F3"/>  
                <button type="button" id="btnConsultarILS_Med" name="btnConsultarILS_Med">CONSULTAR</button>                                    
            </div>
            <br/>
            <div class="tdIzq w100">
                <strong>HIST&Oacute;RICO DE LECTURAS DEL SUMINISTRO EN PERIODO</strong>
                <hr/>
                <br/>
                <table class="w100" cellspacing="5" > 
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>SUMINISTRO</td>
                            <td><input type="text" id="txtNumInscripcionHCILS_Med" name="txtNumInscripcionHCILS_Med" disabled  class="txtLabel textUpper pdILS_Med"/></td>
                            <td align="center">COD. CATASTRAL</td>
                            <td><input type="text" id="txtCodCatastralHCILS_Med" name="txtCodCatastralHCILS_Med" disabled  class="txtLabel textUpper pdILS_Med"/></td>
                            <td align="center">COD. MEDIDOR</td>
                            <td><input type="text" id="txtNumMedidorHCILS_Med" name="txtNumMedidorHCILS_Med" disabled  class="txtLabel textUpper pdILS_Med"/></td>
                        </tr>
                        <tr>
                            <td>USUARIO</td>
                            <td colspan="4"><input type="text" id="txtTitularSuministroHCILS_Med" name="txtTitularSuministroHCILS_Med" disabled  class="txtLabel textUpper pdILS_Med"/></td>
                        </tr>
                        <tr>                            
                            <td>DIRECCI&Oacute;N</td>
                            <td colspan="4"><input type="text" id="txtDireccionSuministroHCILS_Med" name="txtDireccionSuministroHCILS_Med" disabled  class="txtLabel textUpper pdILS_Med"/></td>
                        </tr>
                        <tr>
                            <td>CATEGOR&Iacute;A</td>
                            <td><input type="text" id="txtCategoriaHCILS_Med" name="txtCategoriaHCILS_Med" disabled  class="txtLabel textUpper pdILS_Med"/></td>
                            <td align="center">LECTURA ANTERIOR</td>
                            <td><input type="text" id="txtLecturaAntHCILS_Med" name="txtLecturaAntHCILS_Med" disabled  class="txtLabel textUpper pdILS_Med"/></td>
                            <td align="center">RANGO MAX. AT&Iacute;PICA</td>
                            <td><input type="text" id="txtRangoMaxAtipicaHCILS_Med" name="txtRangoMaxAtipicaHCILS_Med" disabled  class="txtLabel textUpper pdILS_Med"/></td>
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
                        <td> <label for="txtFechaLecturaILS_Med">(*)FECHA DE LECTURA</label></td>
                        <td>
                            <input type="text" id="txtFechaLecturaILS_Med" name="txtFechaLecturaILS_Med"  readonly class="pdLILS_Med tdCent"/>
                        </td>
                        <td> <label for="txtLecturaILS_Med">(*)LECTURA</label></td>
                        <td>
                            <input type="text" id="txtLecturaILS_Med" name="txtLecturaILS_Med" class="pdLILS_Med tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="6"/>
                        </td>
                    </tr>
                    <tr>
                        <td> <label for="txtIdImpedimentoILS_Med">IMPEDIMENTO</label></td>
                        <td colspan="3"> 
                            <input type="text" name="txtIdImpedimentoILS_Med" value="" id="txtIdImpedimentoILS_Med" size="5" maxlength="5" class="textUpper pdLILS_Med"/>
                            <input type="text" name="txtDescripcionImpedimentoILS_Med" value="" id="txtDescripcionImpedimentoILS_Med" size="30" readonly="true" class="pdLILS_Med"/>
                        </td>
                    </tr>
                    <tr>
                        <td> <label for="txtIdObservacionILS_Med">OBSERVACI&Oacute;N</label></td>
                        <td colspan="3"> 
                            <input type="text" name="txtIdObservacionILS_Med" value="" id="txtIdObservacionILS_Med" size="5" maxlength="5" class="textUpper pdLILS_Med"/>
                            <input type="text" name="txtDescripcionObservacionILS_Med" value="" id="txtDescripcionObservacionILS_Med" size="30" readonly="true" class="pdLILS_Med"/>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="4" align="center">
                        </td>
                    </tr>
                    <tr>
                        <td colspan="4" align="center">
                            <button type="button" id="btnGuardarLecturaILS_Med" name="btnGuardarLecturaILS_Med" >GUARDAR LECTURA</button>
                        </td>
                    </tr>
                </tbody>
            </table>
        </div>
        <input type="hidden" name="idFlujoILS_Med" id="idFlujoILS_Med" value="${flowExecutionUrl}" />
        <input type="hidden" name="fechaActualILS_Med" id="fechaActualILS_Med" value="${fechaActual.getFecha()}" />
        <input type="hidden" id="txtHPeriodoILS_Med" name="txtHPeriodoILS_Med" class="pdLILS_Med tdCent"/>
        <input type="hidden" id="hiddenNombreTitularSuministroHCILS_Med" name="hiddenNombreTitularSuministroHCILS_Med" class="pdLILS_Med tdCent" />
        <input type="hidden" id="hiddenIdMedidorPeriodoActualILS_Med" class="pdLILS_Med tdCent"/>
        <input type="hidden" id="hiddenIdMedidorPeriodoAnteriorILS_Med" class="pdLILS_Med tdCent"/>
        <input type="hidden" id="hiddenLecturaPeriodoAnteriorILS_Med" class="pdLILS_Med tdCent"/>
        <input type="hidden" id="hiddenLimiteSuperiorCriticaAtipicaILS_Med" class="pdLILS_Med tdCent"/>
        <input type="hidden" id="hiddenLimiteInferiorCriticaArribaDebajoPromedioILS_Med" class="pdLILS_Med tdCent"/>
        <input type="hidden" id="hiddenLimiteSuperiorCriticaArribaDebajoPromedioILS_Med" class="pdLILS_Med tdCent"/>
        <input type="hidden" id="hiddenVolumenPromedioSuministroILS_Med" class="pdLILS_Med tdCent"/>
    </div>
</div>

<div id="dialog-ConfirmaIngresarLecturaILS_Med" title="MENSAJE DE CONFIRMACI&Oacute;N">
    <p align="center" id="msjConfirmaIngresarLecturaILS_Med"></p>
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
        inicializar_med_ingresarLecturaSuministro(objPeriodo,'${listaImpedimentosMedicion}','${listaObservacionesMedicion}');              
    });    
</script>