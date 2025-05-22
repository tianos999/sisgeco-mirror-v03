<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div>
    <div class="toggler" id="administrarMedidorPadre_Cons_busqava" style="display: none">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">B&uacute;squeda Avanzada</p>

            <div class="w100">
                <table class="w70 tdCent">
                    <tr>
                        <td align="center">C&Oacute;DIGO DEL MEDIDOR  :</td>
                        <td><input type="text" id="txtCodMedidorBAC" title="INGRESAR C&Oacute;DIGO DE MEDIDOR" onkeydown="return permiteOnkeyDown(event,'num_car_guion');" name="txtCodMedidorBAC" class="txtNADM" maxlength="20" size="40"/></td>
                        <td><button type="button" id="btnBuscarBAC" name="btnBuscarBAC"  title="BUSCAR MEDIDOR" >BUSCAR</button></td>
                        <td><button type="button" id="btnRegresarBAC" name="btnRegresarBAC"  title="REGRESAR A CONSULTAR MEDIDOR">REGRESAR</button></td>
                    </tr>
                </table>
            </div>
            <br />
             <div class="w100">
                <hr>
                    <div id="mensa1C" class="mensaje">                        
                    </div>                    
                <hr>
            </div>
            <table border="0"  align="center" width="90%">
                <tbody>
                    <tr>
                        <td>
                            <div id="busquedaAvanzadaC"></div>
                        </td>
                    </tr>
                </tbody>
            </table>
            <br />
        </div>
    </div>
</div>
<input type='hidden' id="idFlujoBAC_Cmed" value="${flowExecutionUrl}"/>
<script type="text/javascript">
    inicia_cmed_busquedaAvanzadaConsultar();
    $(document).ready(function(){
        $("#txtCodMedidorBAC").focus();
    });
</script>