<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_Det_Tabla_Marca">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DEL DETALLE</p>
            <hr><div id="mensaMarca" class="mensaje" ><span class="lbinfo"></span></div><hr>
            <p></p>
            <table width="100%" align="center">
                <tr><td  align="center" >
                        <table  align="center" cellspacing="5">
                            <tr>
                                <td >(*)ID <input type="hidden" id="H_IdMarca" name="H_IdMarca" /></td>
                                <td ><input type="text" id="txtIdMarca" name="txtIdMarca" disabled class="textUpper"   maxlength="5"/></td>
                            </tr>
                            <tr>
                                <td  >(*)DESCRIPCI&Oacute;N </td>
                                <td ><input type="text" id="txtDescMarca" name="txtDescMarca" class="textUpper"   maxlength="100" /></td>
                            </tr>
                            <tr><td><p></p></td></tr>
                            <tr>
                                <td colspan="2" align="center">
                                    <button  type="button" id="btnGuardaMarca" name="btnGuardaMarca" >GUARDAR</button>
                                    <button  id="btnEliminarMarca" name="btnEliminarMarca" type="button" >ELIMINAR</button>
                                    <button type="button" value="Cancelar" id="btnCancelarMarca"  >REGRESAR</button>
                                    <input type="hidden" name="id_flujo_AMarc" id="id_flujo_AMarc" value="${flowExecutionUrl}" />
                                </td>
                            </tr>
                        </table>
                    </td></tr>
            </table>
            <br/>
        </div>
    </div>
</div>
<div id="dialog-eliminarObjMarca">
</div>
<div id="dialog-guardarObjMarca">
</div>
<script type="text/javascript">
    iniciar_cmed_mantenimientoAdminMarca('${idMarca}','${desc}');
</script>