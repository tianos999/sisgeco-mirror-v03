<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_Det_Tabla_Ciclo">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloMC_CAT">Mantenimiento de ciclos</p>
            <hr />
            <div id="mensaCicloMCiD_Cat" class="mensaje">
                <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
            </div>
            <hr /><br />
            <table class="w60">                
                <tr>
                    <td>(*)ID <input type="hidden" id="hddIdCicloMCiD_Cat" name="hddIdCicloMCiD_Cat" /></td>
                    <td><input type="text" id="txtIdCicloMCiD_Cat" class="tdCent"  name="txtIdCicloMCiD_Cat" style="width:20%" disabled class="textUpper" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="3"/></td>
                </tr>
                <tr>
                    <td><label for="txtIdProviMCiD_Cat">(*)PROVINCIA   </label></td>
                    <td>
                        <input type="text"  id="txtIdProviMCiD_Cat" name="txtIdProviMCiD_Cat"  maxlength="3" style="width:20% " class="tdCent" disabled onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                        <input type="text"  id="txtDescProviMCiD_Cat" name="txtDescProviMCiD_Cat"  style="width:50% " readonly />
                    </td>
                </tr>
                <tr>
                    <td><label for="txtIdDistriMCiD_Cat">(*)DISTRITO   </label></td>
                    <td>
                        <input type="text"  id="txtIdDistriMCiD_Cat" name="txtIdDistriMCiD_Cat"  maxlength="3" style="width:20% " class="tdCent" disabled onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                        <input type="text"  id="txtDescDistriMCiD_Cat" name="txtDescDistriMCiD_Cat"  style="width:50% " readonly />
                    </td>
                </tr>
                <tr>
                    <td>(*)DESCRIPCI&Oacute;N </td>
                    <td>
                        <input type="text" id="txtDescMCiD_Cat" name="txtDescMCiD_Cat" style="width: 72%" class="textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"   maxlength="100" />
                    </td>
                </tr>
                <tr>
                    <td>
                        <input type="checkbox" name="isVigenteMCiD_Cat" id="isVigenteMCiD_Cat" />
                        <label for="isVigenteMCiD_Cat">VIGENTE</label>                                
                    </td>
                </tr>
                <tr>
                    <td colspan="2" class="tdCent" >
                        <button  type="button" id="btnGuardaCicloMCiD_Cat" name="btnGuardaCicloMCiD_Cat" >GUARDAR</button>
                        <button type="button" id="btnCancelarCicloMCiD_Cat" name="btnCancelarCicloMCiD_Cat" >REGRESAR</button>
                        <input type="hidden" name="id_flujo_ACiclo" id="id_flujo_ACiclo" value="${flowExecutionUrl}" />
                    </td> 
                </tr>
            </table>
            <br/>
        </div>
    </div>
</div>
<div id="dialog-eliminarCicloMCiD_Cat">
</div>
<div id="dialog-guardarCicloMCiD_Cat">
</div>
<script type="text/javascript">
    inicializar_cat_mantenimientoCicloDetalle(${listaProvinciasMantCiclo},'${idDistrito}');
    $(document).ready(function() {
        after_ready_cat_mantenimientoCicloDetalle('${idProvincia}','${idDistrito}','${idCiclo}','${descriCiclo}','${vigente}');        
    });
</script>
