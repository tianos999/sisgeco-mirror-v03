
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="ofin_duplicados_rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">DOCUMENTOS VMA DUPLICADOS</p>                        
            <hr><div id="msjDuplicados_Vma" class="mensaje "><span class="lbinfo">SELECCIONE EL DOCUMENTO A DUPLICAR</span></div><hr>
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
                                <table id="listDuplicados_vma">
                                    <thead>
                                        <tr>
                                            <th>id</th>
                                            <th>duplicado</th>                                            
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr><td>1</td>                                            
                                            <td>
                                                <input type='radio' id='radActaInspeccionDUP_Vma' name='radDuplicados_Vma' value="1" checked /><label class="w95">ACTA DE INSPECCIÓN A USUARIO NO DOMÉSTICO</label>
                                            </td>                                            
                                        </tr>
                                        <tr><td>2</td>                                            
                                            <td>
                                                <input type='radio' id='radTomaMuestraDUP_Vma' name='radDuplicados_Vma' value="2" /><label class="w95">TOMA DE MUESTRA UND</label>
                                            </td>                                            
                                        </tr>
                                        <tr><td>3</td>                                            
                                            <td>
                                                <input type='radio' id='radAsignacionPlazoDUP_Vma' name='radDuplicados_Vma' value="3" /><label class="w95">ASIGNACIÓN DE PLAZOS</label>
                                            </td>                                            
                                        </tr>
                                    </tbody>
                                </table>
                            </td>
                            <td class="tdTop">
                                <div id="divInspeccion" class="divReporteRecDuplicados tdCent"> 
                                    <strong> N&Uacute;MERO DE INSPECCI&Oacute;N UND</strong> &nbsp;
                                    <input type="text" id="txtNumInspeccionDUP_Vma" name="txtNumInspeccionDUP_Vma" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent"  maxlength="15"/>
                                </div>
                                <div id="divTomaMuestra" class="divReporteRecDuplicados tdCent"> 
                                    <strong> N&Uacute;MERO DE TOMA DE MUESTRA UND</strong> &nbsp;
                                    <input type="text" id="txtIdCorrDesagueIndustrialInspeccionDUP_Vma" name="txtIdCorrDesagueIndustrialInspeccionDUP_Vma" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent" maxlength="15"/>
                                </div>
                                <div id="divAsignacion" class="divReporteRecDuplicados tdCent"> 
                                    <strong> N&Uacute;MERO DE ASIGNACI&Oacute;N DE PLAZO</strong> &nbsp;
                                    <input type="text" id="txtIdAsignacionPlazoDUP_Vma" name="txtIdAsignacionPlazoDUP_Vma" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent" maxlength="15"/>
                                </div>
                                <br>
                                <div class="tdCent">
                                    <button type="button" id="btnImprimirDUP_Vma" name="btnImprimirDUP_Vma" >IMPRIMIR DUPLICADO</button> 
                                    <input type="hidden" id="hddOpcionDUP_Vma" name="hddOpcionDUP_Vma" />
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
    inicializar_vma_duplicados();
    $(document).ready(function () {
        after_ready_vma_duplicados('${fechaActual.getFecha()}');
    });

</script>