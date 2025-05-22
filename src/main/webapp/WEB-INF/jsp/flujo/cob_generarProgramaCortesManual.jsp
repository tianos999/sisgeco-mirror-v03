<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<div id="cob_generarProgramaCortesManual">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloPrincipalRS_Cat">GENERAR PROGRAMA DE CORTES MANUAL</p>
            <div  id="mensajeGPCM_Cob" class="lbinfo mensaje"> COMPLETAR DATOS OBLIGATORIOS </div>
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
                                                <input type="text" id="txtIdTipoServiceGPCM_Cob" name="txtIdTipoServiceGPCM_Cob" class="textUpper w100 tdCent" >
                                            </td>
                                            <td>
                                                <input type="text" id="txtDescTipoServiceGPCM_Cob" name="txtDescTipoServiceGPCM_Cob" class="textUpper w100" readonly>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">CORTE</td>
                                            <td>
                                                <input type="text" id="txtIdTipoCorteGPCM_Cob" name="txtIdTipoCorteGPCM_Cob" class="textUpper w100 tdCent" >
                                            </td>
                                            <td>
                                                <input type="text" id="txtDescTipoCorteGPCM_Cob" name="txtDescTipoCorteGPCM_Cob" class="textUpper w100" readonly>
                                            </td>
                                        </tr>
                                        <tr id="trCasoAplicacionCierre">
                                            <td class="tdIzq">CASO DE APLICACI&Oacute;N DE CIERRE SIMPLE</td>
                                            <td>
                                                <input type="text" id="txtIdCasoCorteGPCM_Cob" name="txtIdCasoCorteGPCM_Cob" class="textUpper w100 tdCent" >
                                            </td>
                                            <td>
                                                <input type="text" id="txtDescCasoCorteGPCM_Cob" name="txtDescCasoCorteGPCM_Cob" class="textUpper w100" readonly>
                                                <input type="text" id="txtOtroCasoCierreSimpleGPCM_Cob" name="txtOtroCasoCierreSimpleGPCM_Cob" placeholder="Especifique otro caso..." class="textUpper w65 tdCent" >
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq" >SUMINISTRO</td>
                                            <td colspan="2">
                                                <input type="text" id="txtNumInscripcionGPCM_Cob" name="txtNumInscripcionGPCM_Cob" class="w100" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num');" placeholder="B&Uacute;SQUEDA AVANZADA CON F3"/>
                                            </td>                            
                                        </tr>
                                        <tr>
                                            <td class="tdCent" colspan="3">
                                                <button type="button" id="btnAgregarGPCM_Cob" name="btnAgregarGPCM_Cob">AGREGAR</button>
                                            </td>                                                     
                                        </tr>
                                    </tbody>
                                </table> 
                            </td>
                            <td class="tdTop">                                
                                <div id="tablaGPCM_Cob" class="w95"></div>
                                <br/>
                                <button type="button" id="btnGenerarGPCM_Cob" name="btnGenerarGPCM_Cob">GENERAR PROGRAMA</button>
                                <button type="button" id="btnImprimirGPCM_Cob" name="btnImprimirGPCM_Cob"  tabindex="7">IMPRIMIR PROGRAMA</button>
                            </td>
                        </tr>
                    </tbody>
                </table>                               
            </div>
            <br/>
            <div  id="mensaje2GPCM_Cob" class="lbFracaso mensaje"></div>
            <input type="hidden" id="txtNumProgramaCortesGPCM_Cob" name="txtNumProgramaCortesGPCM_Cob"/>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaGenerarProgramaCortesAguaManualGPCM_Cob"></div>
<script type="text/javascript">
    inicializar_cob_generarProgramaCortesManual(${listaTipoServiceCAS},${listaTipoAccionCorte},${listaCasoAplicacionCorte});
    $(document).ready(function(){
        after_ready_cob_generarProgramaCortesManual();        
    }); 
</script>