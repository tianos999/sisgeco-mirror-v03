
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="ofin_duplicados_rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CARTAS VMA</p>                        
            <hr><div id="msjCartas_Vma" class="mensaje "><span class="lbinfo">INGRESE N° DE SUMINISTRO</span></div><hr>
            <br/>               
            <div class="w100 tdCent">
                <table class="w100 tdCent" >
                    <thead>
                    <th class="w50"></th>
                    <th class="w50"></th>
                    </thead>
                    <tbody>
                        <tr>
                            <td align="center" style="vertical-align: top;">
                                <table id="listCartas_vma">
                                    <thead>
                                        <tr>
                                            <th>id</th>
                                            <th>duplicado</th>                                            
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr><td>1</td>                                            
                                            <td>
                                                <input type='radio' id='radActaInspeccionCARTAS1_VMA' name='radCartas_Vma' value="1" checked /><label class="w95">ACTUALIZACIÓN REGISTRO UND EXCESO VMA ANEXO N° 01 Y N° 02</label>
                                            </td>                                            
                                        </tr>
                                        <tr><td>2</td>                                            
                                            <td>
                                                <input type='radio' id='radActaInspeccionCARTAS2_VMA' name='radCartas_Vma' value="2" /><label class="w95">CARTA ACTUALIZACIÓN REGISTRO UND</label>
                                            </td>                                            
                                        </tr>
                                        <tr><td>3</td>                                            
                                            <td>
                                                <input type='radio' id='radActaInspeccionCARTAS3_VMA' name='radCartas_Vma' value="3" /><label class="w95">CIERRE DE LOS SERVICIOS POR MANTENER EXCESO VMA ANEXO Nº02</label>
                                            </td>                                            
                                        </tr>
                                        <tr><td>4</td>                                            
                                            <td>
                                                <input type='radio' id='radActaInspeccionCARTAS4_VMA' name='radCartas_Vma' value="4" /><label class="w95">CARTA INSCRIPCIÓN REGISTRO</label>
                                            </td>                                            
                                        </tr>
                                        <tr><td>5</td>                                            
                                            <td>
                                                <input type='radio' id='radActaInspeccionCARTAS5_VMA' name='radCartas_Vma' value="5" /><label class="w95">CARTA OTORGAMIENTO PLAZO DE AMPLIACIÓN ADECUACIÓN</label>
                                            </td>                                            
                                        </tr>
                                        <tr><td>6</td>                                            
                                            <td>
                                                <input type='radio' id='radActaInspeccionCARTAS6_VMA' name='radCartas_Vma' value="6" /><label class="w95">CARTA RECORDATORIO ADECUACIÓN VMA-UND ANEXO Nº02</label>
                                            </td>                                            
                                        </tr>
                                         <tr><td>7</td>                                            
                                            <td>
                                                <input type='radio' id='radActaInspeccionCARTAS7_VMA' name='radCartas_Vma' value="7" /><label class="w95">CARTA RESULTADOS MONITOREO VMA-UND EXCEDE ANEXO Nº01 Y Nº02</label>
                                            </td>                                            
                                        </tr>
                                    </tbody>
                                </table>
                            </td>
                            <td class="tdTop">
                                <div id="divSuministro" class="divReporteRecDuplicados tdCent"> 
                                    <strong> N&Uacute;MERO DE SUMINISTRO</strong> &nbsp;
                                    <input type="text" id="txtNumInscripcionCARTAS_VMA" name="txtNumInscripcionCARTAS_VMA" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent"  maxlength="15"/>
                                </div>
                                <br>
                                <div class="tdCent">
                                    <button type="button" id="btnImprimirCARTAS_VMA" name="btnImprimirCARTAS_VMA" >IMPRIMIR DUPLICADO</button> 
                                    <input type="hidden" id="hddOpcionCARTAS_VMA" name="hddOpcionCARTAS_VMA" />
                                </div>
                            </td>    
                        </tr>                    
                    </tbody>
                </table>

            </div>
            </br>                
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_vma_cartas();
    $(document).ready(function () {
        after_ready_vma_cartas('${fechaActual.getFecha()}');
    });

</script>