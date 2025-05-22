<%@taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<div id="div_Det_Tabla_Grupo">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloMG_Cat">NUEVO GRUPO</p>
            <hr />
            <div id="mensaGrupoMG_Cat" class="mensaje">
                <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
            </div>
            <hr /><br />
            <table class="w60">
                <tr>
                    <td class="tdIzq" > N&Uacute;MERO GRUPO <input type="hidden" id="hddIdGrupoMG_Cat" name="hddIdGrupoMG_Cat" /></td>
                    <td class="tdIzq"><input type="text" id="txtIdGrupoMG_Cat" name="txtIdGrupoMG_Cat" class="textUpper w20 tdCent"  onkeydown="return permiteOnkeyDown(event,'num');" maxlength="5"/></td>
                </tr>                
                <tr>
                    <td class="tdIzq" >(*)DESCRIPCI&Oacute;N </td>
                    <td class="tdIzq"><input type="text" id="txtDescMG_Cat" name="txtDescMG_Cat" style="width: 72%"class="textUpper"   maxlength="200"/></td> <!--onkeydown="return permiteOnkeyDown(event, 'num_car')"-->
                </tr>
                <tr>
                    <td class="tdIzq" >HABILITADO </td>
                    <td class="tdIzq"><input type="checkbox" id="chkHabilitadoMG_Cat" name="chkHabilitadoMG_Cat" class="tdMid" onclick="evaluarCHKHabilitadoMG_Cat();"/><label id="lblGrupohabilitadoMG_Cat" for="chkHabilitadoMG_Cat" class="tdMid"></label></td>
                </tr>
                <tr>
                    <td class="tdCent" colspan="2">
                        <button  type="button" id="btnGuardaGrupo" name="btnGuardaGrupo"  >GUARDAR</button>
                        <button type="button" id="btnCancelarGrupo" name="btnCancelarGrupo" >REGRESAR</button>
                    </td>
                </tr>
            </table>
            <input type="hidden" name="id_flujo_AGrupo" id="id_flujo_AGrupo" value="${flowExecutionUrl}" />
        </div>
    </div>
</div>
<div id="dialog-guardarGrupo"></div>
<script type="text/javascript">
    inicializar_cat_mantenimiento_grupo();
    $(document).ready(function() {
        after_ready_cat_mantenimiento_grupo('${numGrupo}','${descripcion}','${flagHabilitado}');
        
    });
</script>