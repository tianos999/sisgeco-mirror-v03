<%-- 
    Document   : ger_mantenimientoCoordinadorComercialZonalDetalle
    Created on : 09/09/2013, 10:32:56 AM
    Author     : test
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<div id="div_Mant_Tabla_CoordinadorComercialZonal_Detalle">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all" id="titulo_MCCZD_Ger">MANTENIMIENTO COORDINADOR COMERCIAL</p>
            <hr/>
            <div id="mensaje_MCCZD_Ger" class="mensaje">
                <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
            </div>
            <hr/><br/>
            <table class="w50" >
                <tbody >
                    <tr>
                        <td class="tdIzq">ID C.C.</td>
                        <td width="0.5"><input type="text" id="txtIdCooCom_MCCZD_Ger" name="txtIdCooCom_MCCZD_Ger" class="textUpper tdIzq txtLabel" size="36"/></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">(*)ID ZONAL</td>                        
                        <td>
                            <input type="text" id="txtIdZonal_MCCZD_Ger" name="txtIdZonal_MCCZD_Ger" class="textUpper tdCent" size="5">                        
                            <input type="text" id="txtDesZonal_MCCZD_Ger" name="txtDesZonal_MCCZD_Ger"  size="28" readonly >
                        </td>
                    </tr>
                    <tr>
                        <td class="tdIzq">(*)DNI</td>                        
                        <td>
                            <input type="text" id="txtIdUsuario_MCCZD_Ger"  class="tdCent" name="txtIdUsuario_MCCZD_Ger" maxlength="8" onkeypress="return permiteOnkeyPress(event, 'num_car')"  size="22">
                            <button  type="button" id="btnBuscarUsuario_MCCZD_Ger" name="btnBuscarUsuario_MCCZD_Ger">BUSCAR</button>
                        </td>
                    </tr>
                    <tr>
                        <td class="tdIzq">(*)APELLIDO PATERNO</td>
                        <td>
                            <input type="text" id="txtApePaterno_MCCZD_Ger"  name="txtApePaterno_MCCZD_Ger" maxlength="30" class="textUpper " onkeypress="return permiteOnkeyPress(event, 'car')" size="36" readonly="true" >               
                        </td>
                    </tr>
                    <tr>                
                        <td class="tdIzq">(*)APELLIDO MATERNO</td>
                        <td>
                            <input type="text" id="txtApeMaterno_MCCZD_Ger" name="txtApeMaterno_MCCZD_Ger" maxlength="30" class="textUpper " onkeypress="return permiteOnkeyPress(event, 'car')" size="36" readonly="true" >                   
                        </td> 
                    </tr>
                    <tr>
                        <td class="tdIzq">(*)NOMBRES</td>
                        <td>
                            <input type="text" id="txtNombres_MCCZD_Ger" name="txtNombres_MCCZD_Ger" maxlength="50" class="textUpper " onkeypress="return permiteOnkeyPress(event, 'car')" size="36" readonly="true">
                        </td>                
                    </tr>
                    <tr>
                        <td class="tdIzq">(*)FIRMA DIGITAL</td>
                        <td style="border: 1px solid black;width:200px; height:100px">
                            <img id="firmai_MCCZD_Ger" width="200" height="100" src="" /> <br/> 
                            <input name="firma_MCCZD_Ger" id="firma_MCCZD_Ger" type="file" />
                        </td>                
                    </tr>
                    <tr>
                        <td class="tdIzq">ACTIVADO</td>
                        <td>
                            <input type="checkbox" id="chkActivado_MCCZD_Ger" name="chkActivado_MCCZD_Ger"/>
                        </td>
                    </tr>
                    <tr><td><br/></td></tr>
                    <tr><td colspan="2" class="tdCent">
                            <button  type="button" id="btnGuardar_MCCZD_Ger" name="btnGuardar_MCCZD_Ger"  >GUARDAR</button>
                            <!--<button  type="button" id="btneliminarCoordinadorComercialZonal" name="btneliminarCoordinadorComercialZonal"   >ELIMINAR</button>-->
                            <button type="button" id="btnCancelar_MCCZD_Ger" name="btnCancelar_MCCZD_Ger" >REGRESAR</button>
                        </td>
                    </tr>
                </tbody>
            </table>
            <input type="hidden" name="id_flujo_MCCZD" id="id_flujo_MCCZD" value="${flowExecutionUrl}" />
            <input type="hidden" name="txtHidId_MCCZD_Ger" id="txtHidId_MCCZD_Ger"/>
        </div>
    </div>
</div>
<div id="dialog-eliminarCoordinadorComercialZonal">
</div>
<div id="dialog-guardarCoordinadorComercialZonal">
</div>
<script type="text/javascript">
    inicializar_ger_mantenimiento_coordinadorComercialZonalDetalle(${listaZonales});
    $(document).ready(function() {
        var objTbZonalCoordinadorComercial={};
        if(${idCorrTbZonalCoordinadorComercial}!==null){
            objTbZonalCoordinadorComercial={
                idCorrTbZonalCoordinadorComercial:${idCorrTbZonalCoordinadorComercial},
                idCorrZonal:'${idCorrZonal}',
                descripcionZonal:'${descripcionZonal}',
                usuarioDni:'${usuarioDni}',
                usuarioApellidoPaterno:'${usuarioApellidoPaterno}',
                usuarioApellidoMaterno:'${usuarioApellidoMaterno}',
                usuarioNombres:'${usuarioNombres}',
                fechaRegistro:'${fechaRegistro}',
                flagActivo:'${flagActivo}',
                firmaDigital: '${firmaDigital}'
            };
        }else{
            objTbZonalCoordinadorComercial=null;
        }
        after_ready_ger_mantenimiento_coordinadorComercialZonalDetalle(objTbZonalCoordinadorComercial);
    });
</script>