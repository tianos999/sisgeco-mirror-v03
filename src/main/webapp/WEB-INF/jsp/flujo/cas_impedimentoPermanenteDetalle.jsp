<%-- 
    Document   : cas_impedimentoPermanenteDetalle
    Created on : 29/04/2016, 11:43:54 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="div_DetIPD_Cas">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">LEVANTAMIENTO IMPEDIMENTO PERMANENTE</p>
            <hr />
            <div id="mensajeIPD_Cas" class="mensaje">
                <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
            </div>
            <hr/>
            <br/>
            <div>
                <table  cellspacing="5">
                        <tr>
                        <td>(*)FECHA DE LEVANTAMIENTO</td>
                        <td><input type="text" id="txtFechaLevantamientoIPD_Cas" name="txtFechaLevantamientoIPD_Cas" /></td>
                        </tr>
                        <tr>
                            <td>(*)OBSERVACIÓN DE LEVANTAMIENTO</td>
                                <td><textarea id="txtObservacionLevantamientoIPD_Cas" rows="3" class="textUpper" maxlength="120"></textarea>
                            </td>
                        </tr>
                    </table>
                </div>
                <br/>
                <div>
                    <button  id="btnGuardarIPD_Cas" name="btnGuardarIPD_Cas" type="button">GUARDAR</button>
                    <button  id="btnCancelarIPD_Cas" name="btnCancelarIPD_Cas" type="button">REGRESAR</button>
                </div>
            </div>
            <input type="hidden" name="idCorrClienteImpedimentoIPD_Cas" id="idCorrClienteImpedimentoIPD_Cas"/>
            <input type="hidden" name="numSuministroConImpedimentoIPD_Cas" id="numSuministroConImpedimentoIPD_Cas"/>
            <input type="hidden" name="fechaActualIPD_Cas" id="fechaActualIPD_Cas" value="${fechaActual.getFecha()}" />
            <input  id="idFlujoIPD_Cas" name="idFlujoIPD_Cas" type="hidden" value="${flowExecutionUrl}" />
    </div>
</div>
<div id="dialog-guardarIPD_Cas">
</div>
<script type="text/javascript">      
    $(document).ready(function(){
        inicia_cas_impedimentoPermanenteDetalle(${idCorrClienteImpedimento},${numSuministroConImpedimento});
    }); 
</script>