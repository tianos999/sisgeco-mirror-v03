<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="div_AdminHistMed">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ACTUALIZACI&Oacute;N HIST&Oacute;RICA DE MEDIDORES</p>
            <div class="tdCent h30px">
                Nº DE INCRIPCI&Oacute;N 
                <input type="text" id="txtNroInsBuscarHM" name="txtNroInsBuscarHM" size="40"  maxlength="9" class="tdCent" title="INGRESE SUMINISTRO" onkeydown="return permiteOnkeyDown(event,'num');" style="text-align: center" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button  type="button" id="buscarHM" name="buscarHM" title="BUSCAR HIST&Oacute;RICO DE MEDIDORES" >BUSCAR</button>
            </div>
            <hr><div id="mensajesHM" class="mensaje"><span class="lbinfo">Ingrese Suministro</span></div><hr>
            <table  class="w90 tdCent">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th><th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tr>
                    <td class="tdIzq">Suministro</td>
                    <td><input type="text" class="txtLabel" id="txtNroInsHM" name="txtNroInsHM" disabled/></td>
                    <td class="tdIzq">Cod catastral</td>
                    <td><input type="text" class="txtLabel" id="txtCodCatHM" name="txtCodCatHM" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Cliente</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtNombreHM" name="txtNombreHM" disabled/></td>
                </tr>
                <tr>
                    <td class="tdIzq">Direcci&oacute;n del predio</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtDirHM" name="txtDirHM"  disabled /></td>
                </tr>
            </table>
            <p class="titulo1 ui-widget-header ui-corner-all">Hist&oacute;rico de medidores</p>
            <div id="listadoHistoricoHM">
                <table id="listadotHM"></table><div id="listadoHMList"></div>
            </div>
            <br>
            <div align="right">
                <security:authorize access="hasAuthority('PERFIL_CM_REGHISCLIMED')">
                    <button type="button" id="btn_NuevoHM" name="btn_NuevoHM"  onclick='cargaAdminNuevoHistMedidor()' >NUEVO</button>
                </security:authorize>
            </div>
            <div class="lbinfo2" id="ppp"> ${id_medidor_ult}</div>
            <input type='hidden' id="numDetalleHMC_Cmed" />
            <input type='hidden' id="idMedidorHMC_Cmed" />
            <input type='hidden' id="idTipoMovTHMC_Cmed" />
            <input type='hidden' id="idFlujoHMC_Cmed" value="${flowExecutionUrl}"/>
            <input type='hidden' id="autobuscarHMC_Cmed" value="${numInscripcionPreBuscar}"/>
        </div>
    </div>
</div>
<script type="text/javascript" >
    inicia_cmed_historicoMedidorCliente();
    $(document).ready(function(){
            $("#txtNroInsBuscarHM").focus();
        });
</script>