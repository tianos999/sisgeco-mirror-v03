<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_Det_Tabla_Modelo">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DEL DETALLE</p>
            <hr><div id="mensaModelo" class="mensaje" align="center"><span class="lbinfo"></span></div><hr>
            <p></p>
            <table width="100%" align="center">
                <tr>
                    <td align="center">
                        <table  align="center" cellspacing="5" >
                            <tr ><td >(*)ID MARCA</td>
                                <td><input type="text" id="txtIdMarcaMod" name="txtIdMarcaMod" disabled></td>
                            </tr>
                            <tr ><td >(*)ID MODELO</td>
                                <td><input type="text" id="txtIdModelo" name="txtIdModelo" maxlength="5" disabled class="textUpper"  /></td>
                            </tr>
                            <tr >
                                <td >(*)DESCRIPCI&Oacute;N </td>
                                <td><input type="text" maxlength="100" id="txtDescModelo" name="txtDescModelo"  class="textUpper" /></td>
                            </tr>

                            <tr><input type="hidden" id="isNuevoMod" name="isNuevoMod" value="${idModelo}"/>

                            <tr><td colspan="2">
                                    <button type="button" id="btnGuardaModelo" name="btnGuardaModelo" >GUARDAR</button>
                                    <button  id="btnEliminarModelo" name="btnEliminarModelo" type="button">ELIMINAR</button>
                                    <button type="button" id="btnCancelarModelo" name="btnCancelarModelo" >REGRESAR</button>
                                    <input type="hidden" name="id_flujo_AMod" id="id_flujo_AMod" value="${flowExecutionUrl}" />
                                </td>
                            </tr>
                        </table>
                    </td>
                </tr>
            </table>
            <br/>
        </div>
    </div>
</div>
<div id="dialog-eliminarObjModelo">
</div>
<div id="dialog-guardarObjModelo">
</div>
<script type="text/javascript">  
    inicia_cmed_mantenimientoAdminModelo('${idMarca}', '${idModelo}', '${desc}');
</script>