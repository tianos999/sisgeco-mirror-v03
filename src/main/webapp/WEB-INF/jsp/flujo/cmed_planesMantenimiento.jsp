<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="div_Plan_Mant">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">PLANES DE MANTENIMIENTO</p>
            <table width="75%" align="center" >
                <input type="hidden" name="id_flujo_CMPM" id="id_flujo_CMPM" value="${flowExecutionUrl}" />
                <tbody>
                    <tr>
                        <td align="center">(*)PLAN</td>
                        <td >
                            <input type="text" id="txtIdTipoPlanManCMPM" name="txtIdTipoPlanManCMPM" class="tdCent" size="5" maxlength="3">
                            <input type="text" id="txtDescTipoPlanManCMPM" name="txtDescTipoPlanManCMPM" size="35" readonly>
                        </td>
                        <td align="left"><button type="button" id="btnGenPlanCMPM" name="btnGenPlanCMPM"  >GENERAR PLAN DE MANTENIMIENTO</button></td>
                    </tr>
                    <tr><td ><p></p></td> </tr>
                    <tr><td ><p></p></td> </tr>
            </table>
            <hr> <div class="mensaje w100" id="msjPlanMan"><span class="lbinfo">Seleccione los campos obligatorios(*)</span></div>   <hr>
            <table class="w60">
                <tr><td height="25px" colspan="4" align="center"></td></tr>
                <tr>
<!--                    <td>(*)PROVINCIA</td>
                    <td>
                        <input type="text" id="txtIdProvinciaCMPM" name="txtIdProvinciaCMPM" class="tdCent" size="5" maxlength="3">
                        <input type="text" id="txtDescProvinciaCMPM" name="txtDescProvinciaCMPM"  class="w50 textUpper " readonly>
                    </td>    -->
                    <td>(*)A&Ntilde;O</td>
                    <td>
                        <input id="txt_id_anio_CMPM" name="txt_id_anio_CMPM"  size="5"  class="textUpper tdCent" >
                        <input id="txt_desc_anio_CMPM" name="txt_desc_anio_CMPM" class="w50 textUpper " readonly>  
                    </td>
                    <td>(*)MES</td>
                    <td><input id="txt_id_mes_CMPM" name="txt_id_mes_CMPM"  size="5" class="textUpper tdCent" >
                        <input id="txt_desc_mes_CMPM" name="txt_desc_mes_CMPM" class="w50 textUpper " readonly> 
                    </td>
                </tr>
<!--                <tr>-->
<!--                    <td>(*)DISTRITO</td>
                    <td>
                        <input type="text" id="txtIdDistritoCMPM" name="txtIdDistritoCMPM" size="5" class="tdCent" maxlength="3">
                        <input type="text" id="txtDescDistritoCMPM" name="txtDescDistritoCMPM"  class="w50 textUpper" readonly>
                    </td>-->                   
<!--                </tr>-->
                <tr> <td colspan="4" align="right" >
                        <button type="button" id="btnMostrarCMPM" name="btnMostrarCMPM" >Mostrar</button>
                    </td>
                </tr>
                </tbody>
            </table>
            <br>
            <div id="refreshgridCMPM">
                <table id="gridPlanMantto" align="center"></table>
                <div id="pgridPlanMantto" align="center"></div>
            </div>
            <br/>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicia_cmed_planesMantenimiento();
    $(document).ready(function(){
        cargarListas_cmed_planesMantenimiento(${listaTipoMantenimiento},${listaMes},${listaAnio},'${usuarioProvincia}','${usuarioDistrito}','${usuarioZonal}');
    });
</script>
