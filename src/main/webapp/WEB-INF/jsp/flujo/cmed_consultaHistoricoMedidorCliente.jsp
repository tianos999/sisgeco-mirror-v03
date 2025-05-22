<%-- 
    Document   : cmed_consultaHistoricoMedidorCliente
    Created on : 3/12/2013, 11:34:09 AM
    Author     : jacostap
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="div_AdminMedHist_CHMC">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">HIST&Oacute;RICO DE SUMINISTROS DEL MEDIDOR</p>
            <div class="tdCent h30px">
                Nº DE MEDIDOR 
                <input type="text" id="txtNroMedidorBuscar_CHMC" name="txtNroMedidorBuscar_CHMC" size="40"  maxlength="20" class="tdCent" title="INGRESE EL N° DE MEDIDOR" onkeydown="return permiteOnkeyDown(event,'num_car');" style="text-align: center" />
                <button  type="button" id="buscar_CHMC" name="buscar_CHMC" title="BUSCAR HIST&Oacute;RICO DE MEDIDORES" >BUSCAR</button>
            </div>
            <hr><div id="mensajes_CHMC" class="mensaje"><span class="lbinfo">Ingrese el N° DE MEDIDOR</span></div><hr>
            <table  class="w90 tdCent">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th><th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tbody>
                    <tr><td colspan="7"><div align="left"><b> SUMINISTRO ASIGNADO</b></div><hr><br></td></tr>
                    <tr>
                        <td class="tdIzq">SUMINISTRO</td>
                        <td><input type="text" class="txtLabel" id="txtNroIns_CHMC" name="txtNroIns_CHMC" disabled/></td>
                    </tr>
                    <tr class="etiquetasOcultar_CHMC">
                        <td class="tdIzq">CLIENTE</td>
                        <td colspan="3"><input type="text" class="txtLabel" id="txtNombre_CHMC" name="txtNombre_CHMC" disabled/></td>
                    </tr>
                    <tr class="etiquetasOcultar_CHMC">
                        <td class="tdIzq">DIRECCI&Oacute;N DEL PREDIO</td>
                        <td colspan="3"><input type="text" class="txtLabel" id="txtDir_CHMC" name="txtDir_CHMC"  disabled /></td>
                    </tr>
                </tbody>
            </table>
            <table class="w90 tdCent">
                <tr><td></br></td></tr>
                    <tr><td colspan="7"><div align="left"><b> DATOS DEL MEDIDOR</b></div><hr><br></td></tr>
                    <tr><td colspan="7" id="tdEsMedidorRobado_CHMC" class="tdIzq"><label class="lbFracaso"></label></td></tr>
                    <tr>
                        <td class="tdIzq">MARCA</td>
                        <td><input type="text"  class="txtLabel" id="txt_marca_CHMC" name="txt_marca_CHMC" disabled /></td>
                        <td></td>
                        <td class="tdIzq">A&Ntilde;O FABRICACI&Oacute;N</td>
                        <td><input type="text"  class="txtLabel" id="txt_anio_frab_CHMC" name="txt_anio_frab_CHMC" disabled  /></td>
                        <td class="tdIzq">CAPACIDAD</td>
                        <td><input type="text"  class="txtLabel" id="txt_capacidad_CHMC" name="txt_capacidad_CHMC" disabled /></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">MODELO</td>
                        <td><input type="text"  class="txtLabel" id="txt_modelo_CHMC" name="txt_modelo_CHMC" disabled /></td>
                        <td></td>
                        <td class="tdIzq">DI&Aacute;METRO</td>
                        <td><input type="text"  class="txtLabel" id="txt_diametro_CHMC" name="txt_diametro_CHMC" disabled /></td>
                        <td class="tdIzq">CONDICI&Oacute;N</td>
                        <td><input type="text"  class="txtLabel" id="txt_condicion_CHMC" name="txt_condicion_CHMC" disabled /></td>
                    </tr>
            </table>
            <p class="titulo1 ui-widget-header ui-corner-all">HIST&Oacute;RICO DE SUMINISTROS DEL medidor</p>
            <div id="listadoHistorico_CHMC">
                <table id="listadot_CHMC"></table><div id="listado_CHMCList"></div>
            </div>
            <br>
            <div class="lbinfo2" id="ppp"> ${id_medidor_ult}</div>
            <input type='hidden' id="numDetalle_CHMCC_Cmed" />
            <input type='hidden' id="idMedidor_CHMCC_Cmed" />
            <input type='hidden' id="idTipoMovT_CHMCC_Cmed" />
            <input type='hidden' id="idFlujo_CHMCC_Cmed" value="${flowExecutionUrl}"/>
            <input type='hidden' id="autobuscar_CHMCC_Cmed" value="${numInscripcionPreBuscar}"/>
        </div>
    </div>
</div>
<script type="text/javascript" >
    inicia_cmed_consultaHistoricoMedidorCliente();
    $(document).ready(function(){
            $("#txtNroMedidorBuscar_CHMC").focus();
        });
</script>