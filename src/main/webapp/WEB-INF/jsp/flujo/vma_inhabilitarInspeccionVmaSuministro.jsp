<%-- 
    Document   : vma_inhabilitacionSuministroVma
    Created on : 26/05/2021, 12:46:28 PM
    Author     : EYLER CRUZ
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divInhabilitacionSuministroVma">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">INHABILITAR INSPECCI&Oacute;N VMA A SUMINISTRO</p>
            <div>
                <div class="tdCent h30px">SUMINISTRO &nbsp;
                    <input type="text" id="txtNumInscripcIIVS_Cat" name="txtNumInscripcIIVS_Cat" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="10" size="40" class="tdCent" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                    <button type="button" id="btnBuscarIIVS_Cat" name="btnBuscarIIVS_Cat">BUSCAR</button>
                </div>
                <hr/><div id="mensajeIIVS_Cat" class="mensaje "><span class="lbinfo">Ingrese Suministro</span></div><hr/>
                <table class="w90 tdCent" cellspacing="3">
                    <thead>
                        <tr><th class="w15"></th><th class="w45"></th> <th class="w15"></th><th class="w15"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq">SUMINISTRO</td>
                            <td> <input type="text"  id="txtNumInscripcionIIVS_Cat" name="txtNumInscripcionIIVS_Cat" class="txtLabel textInhabilitarInspeccionVMASuministro" align="left" disabled /></td>
                            <td class="tdIzq">TIPO SUMINISTRO</td>
                            <td > <input type="text"  id="txtTipoSuministroIIVS_Cat" name="txtTipoSuministroIIVS_Cat" class="txtLabel textInhabilitarInspeccionVMASuministro" align="left" disabled /></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">TITULAR</td>
                            <td > <input type="text"  id="txtNombreTitularIIVS_Cat" name="txtNombreTitularIIVS_Cat" class="txtLabel textInhabilitarInspeccionVMASuministro" align="left" disabled /></td>
                            <td class="tdIzq">TIPO SERVICIO</td>
                            <td > <input type="text"  id="txtTipoServicioIIVS_Cat" name="txtTipoServicioIIVS_Cat" class="txtLabel textInhabilitarInspeccionVMASuministro" align="left" disabled /></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">DIRECCI&Oacute;N</td>
                            <td colspan="3"> <input type="text"  id="txtNDireccionIIVS_Cat" name="txtNDireccionIIVS_Cat" class="txtLabel textInhabilitarInspeccionVMASuministro" align="left" disabled /></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">ESTADO &Uacute;LTIMA INSPECCI&Oacute;N</td>
                            <td > <input type="text"  id="txtEstadoInspeccionIIVS_Cat" name="txtEstadoInspeccionIIVS_Cat" class="txtLabel textInhabilitarInspeccionVMASuministro" align="left" disabled /></td>
                            <td class="tdIzq">FECHA &Uacute;LTIMA INSPECCI&Oacute;N</td>
                            <input type="text" id="txtIdCorrDesagueIndustrialIIVS_Cat" hidden="true" name="txtIdCorrDesagueIndustrialIIVS_Cat" class="txtLabel textInhabilitarInspeccionVMASuministro" align="left" disabled />
                            <td > <input type="text"  id="txtfechaInspeccionIIVS_Cat" name="txtfechaInspeccionIIVS_Cat" class="txtLabel textInhabilitarInspeccionVMASuministro" align="left" disabled /></td>
                    </tr>    
                    </tbody>
                </table>
                <table  class="w70 tdCent">
                    <thead> <tr><th class="w25"></th><th class="w25"></th><th class="w25"></th><th class="w25"></th></th></tr></thead>
                    <tbody>
                        <tr >
                            <td class="tdIzq">MOTIVO EXCLUSI&Oacute;N</td>                        
                            <td colspan="3">
                                <input type="text" id="txtidMotivoExclusionIIVS_Cat" name="txtidMotivoExclusionIIVS_Cat" maxlength="4" size="6" class="textUpper w10 tdIzq textInhabilitarInspeccionVMASuministro" tabindex="1"/>    
                                <input type="text" id="txtDescMotivoExclusionIIVS_Cat" name="txtDescMotivoExclusionIIVS_Cat"  maxlength="10" readonly class="textUpper w85 textInhabilitarInspeccionVMASuministro" />
                            </td> 
                        </tr> 
                        <tr>
                            <td class="tdIzq">OBSERVACI&Oacute;N EXCLUSI&Oacute;N</td>  
                            <td colspan="3">
                                <textarea type="text" id="txtdescObservacionExclusionIIVS_Cat" name="txtdescObservacionExclusionIIVS_Cat" cols="70" rows="4" maxlength="300" class="textUpper w100 textInhabilitarInspeccionVMASuministro"></textarea>
                            </td>    
                        </tr>
                    </tbody>     
                </table>
                <div><p></p>
                    <button type="button" id="btnGuardarIIVS_Cat" name="btnGuardarIIVS_Cat">Guardar </button>
                    <button type="button" id="btnCancelarIIVS_Cat" name="btnCancelarIIVS_Cat">Cancelar </button>
                    <p></p>
                </div>
            </div>
        </div>
    </div>
    <div id="dialog-ConfirmarInhabilitarInspeccionVma"></div>
</div>

<script type="text/javascript">
    function getlistaTipoMotivoExclusionVMA() {
        return ${listaTipoMotivoExclusion};
    }
    $().ready(function () {
        inicializar_inhabilitacionSuministroVMA(${listaTipoMotivoExclusion});
    });
</script>