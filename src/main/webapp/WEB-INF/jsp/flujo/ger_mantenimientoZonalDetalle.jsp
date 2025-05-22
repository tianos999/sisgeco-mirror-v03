
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<div id="div_Mant_Tabla_Zonal_Detalle">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloManZD_Ger">MANTENIMIENTO ZONAL</p>
            <hr/>
            <div id="mensajeManZD_Ger" class="mensaje">
                <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
            </div>
            <hr/><br/>
            <table class="w45" >
                <tbody >
                    <tr>
                        <td class="tdIzq">(*)ID ZONAL</td>
                        <td width="1"><input type="text" id="txtIdZonalManZD_Ger" name="txtIdZonalManZD_Ger" class="tdIzq textUpper tdCent txtLabel" size="33"/></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">(*)DESCRIPCION</td>                        
                        <td>
                            <input type="text" id="txtDesZonalManZD_Ger"  name="txtDesZonalManZD_Ger" maxlength="8"  size="33"></input>
                        </td>
                    </tr>
                    <tr>
                        <td class="tdIzq">(*)ABREVIATURA</td>
                        <td>
                            <input type="text" id="txtAbreviaturaManZD_Ger"  name="txtAbreviaturaManZD_Ger" maxlength="4" class="textUpper " onkeypress="return permiteOnkeyPress(event, 'car')" size="33"></input>                    
                        </td>
                    </tr> 
                    <tr><td><br/></td></tr>    
                    <tr><td colspan="2" class="tdCent">
                            <button  type="button" id="btnGuardarZonal" name="btnGuardarZonal">GUARDAR</button>
                            <button  type="button" id="btnEliminarZonal" name="btnEliminarZonal">ELIMINAR</button>
                            <button type="button" id="btnCancelarZonal" name="btnCancelarZonal">REGRESAR</button>
                        </td>
                    </tr>
                </tbody>
            </table>
            <input type="hidden" name="id_flujo_Mant_Zonal_Detalle" id="id_flujo_Mant_Zonal_Detalle" value="${flowExecutionUrl}" />
            <input type="hidden" name="txtHidIdZonalManZD_Ger" id="txtHidIdZonalManZD_Ger"/>
        </div>
    </div>
</div>
<div id="dialog-eliminarZonal">
</div>
<div id="dialog-guardarZonal">
</div>
<script type="text/javascript">
    inicializar_ger_mantenimiento_zonalDetalle();
    $(document).ready(function() {
        var objTbZonal={};
        if(${idCorrTbZonal}!==null){
            objTbZonal={
                idCorrTbZonal:'${idCorrTbZonal}',
                descripcionZonal:'${descripcionZonal}',
                abreviatura:'${abreviatura}'
            };
        }else{
            objTbZonal=null;
        }
        after_ready_ger_mantenimiento_zonalDetalle(objTbZonal);
    });
</script>