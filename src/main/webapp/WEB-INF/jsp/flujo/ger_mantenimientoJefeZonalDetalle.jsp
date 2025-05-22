<%-- 
    Document   : ger_mantenimientoJefeZonalDetalle
    Created on : 09/09/2013, 10:32:56 AM
    Author     : test
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<div id="div_Mant_Tabla_JefeZonal_Detalle">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloManJZD_Ger">MANTENIMIENTO JEFE ZONAL</p>
            <hr/>
            <div id="mensajeManJZD_Ger" class="mensaje">
                <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
            </div>
            <hr/><br/>
            <table class="w50" >
                <tbody >
                    <tr>
                        <td class="tdIzq">ID JEFE ZONAL</td>
                        <td width="0.5"><input type="text" id="txtIdJefeZonalManJZD_Ger" name="txtIdJefeZonalManJZD_Ger" class="textUpper tdIzq txtLabel" size="36"/></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">(*)ID ZONAL</td>                        
                        <td>
                            <input type="text" id="txtIdZonal_ManJZD_Ger" name="txtIdZonal_ManJZD_Ger" class="textUpper tdCent" size="5">                        
                            <input type="text" id="txtDesZonal_ManJZD_Ger" name="txtDesZonal_ManJZD_Ger"  size="28" readonly >
                        </td>
                    </tr>
                    <tr>
                        <td class="tdIzq">(*)DNI</td>                        
                        <td>
                            <input type="text" id="txtIdUsuario_ManJZD_Ger"  class="tdCent" name="txtIdUsuario_ManJZD_Ger" maxlength="8" onkeypress="return permiteOnkeyPress(event, 'num')"  size="22">
                            <button  type="button" id="btnBuscarUsuario_ManJZD_Ger" name="btnBuscarUsuario_ManJZD_Ger">BUSCAR</button>
                        </td>
                    </tr>
                    <tr>
                        <td class="tdIzq">(*)APELLIDO PATERNO</td>
                        <td>
                            <input type="text" id="txtApePaterno_ManJZD_Ger"  name="txtApePaterno_ManJZD_Ger" maxlength="30" class="textUpper " onkeypress="return permiteOnkeyPress(event, 'car')" size="36" readonly="true" >               
                        </td>
                    </tr>
                    <tr>                
                        <td class="tdIzq">(*)APELLIDO MATERNO</td>
                        <td>
                            <input type="text" id="txtApeMaterno_ManJZD_Ger" name="txtApeMaterno_ManJZD_Ger" maxlength="30" class="textUpper " onkeypress="return permiteOnkeyPress(event, 'car')" size="36" readonly="true" >                   
                        </td> 
                    </tr>
                    <tr>
                        <td class="tdIzq">(*)NOMBRES</td>
                        <td>
                            <input type="text" id="txtNombres_ManJZD_Ger" name="txtNombres_ManJZD_Ger" maxlength="50" class="textUpper " onkeypress="return permiteOnkeyPress(event, 'car')" size="36" readonly="true">
                        </td>                
                    </tr>
                    <tr>
                        <td class="tdIzq">(*)FIRMA DIGITAL</td>
                        <td style="border: 1px solid black;width:200px; height:100px">
                            <img id="firmai_ManJZD_Ger" width="200" height="100" src="" /> <br/> 
                            <input name="firma_ManJZD_Ger" id="firma_ManJZD_Ger" type="file" />
                        </td>                
                    </tr>
                    <tr>
                        <td class="tdIzq">ACTIVADO</td>
                        <td>
                            <input type="checkbox" id="chkActivado_ManJZD_Ger" name="chkActivado_ManJZD_Ger"/>
                        </td>
                    </tr>
                    <tr><td><br/></td></tr>
                    <tr><td colspan="2" class="tdCent">
                            <button  type="button" id="btnGuardarJefeZonal" name="btnGuardarJefeZonal"  >GUARDAR</button>
                            <!--<button  type="button" id="btnEliminarJefeZonal" name="btnEliminarJefeZonal"   >ELIMINAR</button>-->
                            <button type="button" id="btnCancelarJefeZonal" name="btnCancelarJefeZonal" >REGRESAR</button>
                        </td>
                    </tr>
                </tbody>
            </table>
            <input type="hidden" name="id_flujo_Mant_Jefe_Zonal_Detalle" id="id_flujo_Mant_Jefe_Zonal_Detalle" value="${flowExecutionUrl}" />
            <input type="hidden" name="txtHidIdJefeZonalManJZD_Ger" id="txtHidIdJefeZonalManJZD_Ger"/>
        </div>
    </div>
</div>
<div id="dialog-eliminarJefeZonal">
</div>
<div id="dialog-guardarJefeZonal">
</div>
<script type="text/javascript">
    inicializar_ger_mantenimiento_jefeZonalDetalle(${listaZonales});
    $(document).ready(function() {
        var objTbZonalJefe={};
        if(${idCorrTbZonalJefe}!==null){
            objTbZonalJefe={
                idCorrTbZonalJefe:${idCorrTbZonalJefe},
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
            objTbZonalJefe=null;
        }
        after_ready_ger_mantenimiento_jefeZonalDetalle(objTbZonalJefe);
    });
</script>