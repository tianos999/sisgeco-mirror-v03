<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div>
    <div class="toggler" id="administrarMedidorPadre_busqavan" style="display: none">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Búsqueda Avanzada</p>
            <div class="w100">
                <table class="w70 tdCent">
                    <tr>
                        <td>C&Oacute;DIGO DEL MEDIDOR</td>
                        <td><input type="text" id="txtCodMedidorBA" name="txtCodMedidorBA" onkeydown="return permiteOnkeyDown(event,'num_car_guion');" class="txtNADM" maxlength="20" size="40"/></td>
                        <td><button type="button" id="btnBuscarBA" name="btnBuscarBA"  title="BUSCAR LOS MEDIDORES QUE COINCIDEN CON EL C&Oacute;DIGO INGRESADO">BUSCAR</button></td>
                        <td><button type="button" id="btnRegresarBA" name="btnRegresarBA"  title="REGRESAR AL PROCESO DE ADMINISTRAR MEDIDORES">REGRESAR</button></td>
                    </tr>                        
                </table>
            </div>
            <br>
            <div class="w100">
                <hr>
                    <div id="mensaBA_CMED" class="mensaje">                        
                    </div>                    
                <hr>
            </div>
            <br>
            <div id="tablaBusquedaAvanzada"></div>
            <br />
        </div>
    </div>
</div>
<input type='hidden' id="idFlujoBA_Cmed" value="${flowExecutionUrl}"/>
<script type="text/javascript">
    inicia_cmed_busquedaAvanzada();
    $(document).ready(function(){        
        $("#txtCodMedidorBA").focus();
    });
</script>