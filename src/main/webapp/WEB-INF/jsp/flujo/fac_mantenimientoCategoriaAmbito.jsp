<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="div_Mant_Tabla_DetalleA">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MODIFICAR &Aacute;MBITO</p>
            <hr />
            <div class="h20px" id="mensajeMCA_Cat" >
                <span class="lbinfo">
                    LOS CAMPOS CON (*) SON OBLIGATORIOS
                </span>
            </div>
            <hr />
            <table width="60%" align="center">  
                <tr>
                    <td width="30%" align="left"> CATEGOR&Iacute;A </td>
                    <td width="50%" align="left"><input type="text" name="txtDescMCA_Cat" id="txtDescMCA_Cat" disabled="true"/></td>
                </tr>
                <tr>
                    <td width="30%" align="left"> &Aacute;MBITO </td>
                    <td width="50%" align="left"><input type="text" id="txtDescAmbitoMCA_Cat" name="txtDescAmbitoMCA_Cat" disabled="true" value="${descAmbito}" /></td>
                </tr>                
                <tr>
                    <td width="30%" align="left"> (*)INGRESAR CARGO FIJO </td>
                    <td width="50%" align="left"><input type="text" id="txtCargoFijoMCA_Cat" name="txtCargoFlujoMCA_Cat" /></td>
                </tr>
                <tr>
                    <td colspan="2" width="80%" align="center">
                        <input type="button" align="center" id="btnGuardarAmbitoMCA_Cat" name="btnGuardarCategoriaMCA_Cat" value="MODIFICAR"/>
                        <input type="button" align="center" id="btnCancelarAmbitoMCA_Cat" name="btnCancelarCategoriaMCA_Cat" value="Cancelar"/>
                        <input type="hidden" name="idFlujoMCA_Cat" id="idFlujoMCA_Cat" value="${flowExecutionUrl}" />
                    </td>
                </tr>
            </table>
                    <input type="hidden" name="txtIDDescMCA_Cat" id="txtIDDescMCA_Cat" disabled="true" value="${categoria}" />
                        <input type="hidden" id="txtIDAmbitoMCA_Cat" name="txtDescAmbitoMCA_Cat" disabled="true" value="${ambito}" />
            <div id="dialog-ConfirmaGuardarAmbitoMCA_Cat">
            </div>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_fac_mantenimientoCategoriaAmbito();
    $(document).ready(function() {
        after_ready_fac_mantenimientoCategoriaAmbito();
    });
</script>
