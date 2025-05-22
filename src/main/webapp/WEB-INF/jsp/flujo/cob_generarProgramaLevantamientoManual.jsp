<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<div id="cob_generarProgramaLevantamientoManual">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloPrincipalRS_Cat">GENERAR PROGRAMA DE LEVANTAMIENTOS MANUAL</p>
            <div  id="mensajeGPLM_Cob" class="lbinfo mensaje"> COMPLETAR DATOS OBLIGATORIOS </div>
            <br/>
            <div class="tdCent w100">
                <table >
                    <thead>
                        <tr><th class="w35"></th><th class="w65"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdTop">
                                <table cellspacing="4" class="tdIzq w95" >
                                    <thead>
                                        <tr>
                                            <th class="w25"></th>
                                            <th class="w15"></th>
                                            <th class="w45"></th>
                                        </tr>
                                    </thead>
                                    <tbody>                                        
                                        <tr>
                                            <td class="tdIzq">SERVICE</td>
                                            <td>
                                                <input type="text" id="txtIdTipoServiceGPLM_Cob" name="txtIdTipoServiceGPLM_Cob" class="textUpper w100 tdCent" >
                                            </td>
                                            <td>
                                                <input type="text" id="txtDescTipoServiceGPLM_Cob" name="txtDescTipoServiceGPLM_Cob" class="textUpper w100" readonly>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">LEVANTAMIENTO</td>
                                            <td>
                                                <input type="text" id="txtIdTipoCorteGPLM_Cob" name="txtIdTipoCorteGPLM_Cob" class="textUpper w100 tdCent" >
                                            </td>
                                            <td>
                                                <input type="text" id="txtDescTipoCorteGPLM_Cob" name="txtDescTipoCorteGPLM_Cob" class="textUpper w100" readonly>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq" >SUMINISTRO</td>
                                            <td colspan="2">
                                                <input type="text" id="txtNumInscripcionGPLM_Cob" name="txtNumInscripcionGPLM_Cob" class="w100" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num');" placeholder="B&Uacute;SQUEDA AVANZADA CON F3"/>
                                            </td>                            
                                        </tr>
                                        <tr>
                                            <td class="tdCent" colspan="3">
                                                <button type="button" id="btnAgregarGPLM_Cob" name="btnAgregarGPLM_Cob">AGREGAR</button>
                                            </td>                                                     
                                        </tr>
                                    </tbody>
                                </table> 
                            </td>
                            <td class="tdTop">                                
                                <div id="tablaGPLM_Cob" class="w95"></div>
                                <br/>
                                <button type="button" id="btnGenerarGPLM_Cob" name="btnGenerarGPLM_Cob">GENERAR PROGRAMA</button>
                                <button type="button" id="btnImprimirGPLM_Cob" name="btnImprimirGPLM_Cob"  tabindex="7">IMPRIMIR PROGRAMA</button>
                            </td>
                        </tr>
                    </tbody>
                </table>                               
            </div>
            <br/>
            <div  id="mensaje2GPLM_Cob" class="lbFracaso mensaje"></div>
            <input type="hidden" id="txtNumProgramaLevantamientosGPLM_Cob" name="txtNumProgramaLevantamientosGPLM_Cob"/>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaGenerarProgramaLevantamientoManualGPLM_Cob"></div>
<script type="text/javascript">
    inicializar_cob_generarProgramaLevantamientoManual(${listaTipoServiceCAS},${listaTipoAccionLevantamiento});
    $(document).ready(function(){
        after_ready_cob_generarProgramaLevantamientoManual();        
    }); 
</script>