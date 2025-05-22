<%-- 
    Document   : ger_mantenimientoPeriodoDetalle
    Created on : 8/09/2014, 11:09:26 AM
    Author     : jacostap
--%>

<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_Det_Tabla_Periodos">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloMPD_GER">MANTENIMIENTO DE PERIODO</p>
            <hr />
            <div id="mensaParameMantDetaPeriodos" class="mensaje">
                <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
            </div>
            <hr /><br />
            <table class="w60">                
                <tr>
                    <td class="w30">(*)MES</td>
                    <td class="w70"><input type="text" id="txtMesMPD_GER" name="txtMesMPD_GER" maxlength="2" size="6" /></td>
                </tr>
                <tr>
                    <td class="w30">(*)A&Ntilde;O</td>
                    <td class="w70"><input type="text" id="txtAnioMPD_GER" name="txtAnioMPD_GER" maxlength="4" size="6"/></td>
                </tr>
                <tr>
                    <td class="w30">(*)TASA DE INTER&Eacute;S </td>
                    <td class="w70"><input type="text" id="txtTasaInteresMantDetaPeriodos" name="txtTasaInteresMantDetaPeriodos" class="textUpper"   maxlength="6" size="6"/></td>
                </tr>
                <tr><td class="w30">
                        <input type='checkbox' id="chk_PeriodoCerrado" name="chk_PeriodoCerrado"  ><label for="chk_PeriodoCerrado"> CERRADO</label>
                    </td>                    
                </tr>
                <tr></tr>
                <tr></tr>
                <tr></tr>
                <tr></tr>
                <tr>
                    <td colspan="2" class="tdCent">
                        <button  type="button" id="btnNuevoPeriodos" name="btnNuevoPeriodos" >NUEVO</button>
                        <button  type="button" id="btnGuardaPeriodos" name="btnGuardaPeriodos" >GUARDAR</button>
                        <button type="button" id="btnCancelarPeriodos" name="btnCancelarPeriodos" >REGRESAR</button>
                        <input type="hidden" name="id_flujo_AdmPeriodos" id="id_flujo_AdmPeriodos" value="${flowExecutionUrl}" />
                        <input type="hidden" name="id_area_ofinmantenimientoParaDetalle" id="id_area_ofinmantenimientoParaDetalle" value="${idArea}" />
                        <input type="hidden" id="txtHPeriodoMPD_GER" name="txtHPeriodoMPD_GER"/>
                    </td>
                </tr>
            </table>
            <br/>
        </div>
    </div>
</div>
<div id="dialog-eliminarPeriodos">
</div>
<div id="dialog-guardarPeriodos">
</div>
<div id="dialog-ConfirmaNuevoPeriodo" >
    <p class="tdCent" id="msjConfirmaNuevoPeriodo"></p>
</div>
<script type="text/javascript">
    inicializar_ger_mantenimientoPeriodoDetalle();
    $(document).ready(function() {
        var objPeriodo = {
            listaMes : JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}')
        };
          after_ready_ger_mantenimientoPeriodoDetalle('${anio}','${mes}','${tasa}','${cerrado}',objPeriodo);
    });
</script>
