<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div>
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ENVIAR MENSAJE A USUARIO</p>
            <p></p>
            <hr><div class="mensaje"  id="mensaje_ALEENVMEN"><span class="lbinfo">ESCRIBA SU MENSAJE</span></div><hr>
            <p></p>
            <table id="tb_enviar_mensaje_usuario" class="w60">
                <tr><td>USUARIO DESTINO</td><td><input id="txtDNI_ALEENVMEN" type="text" size="10" maxlength="8">
                        <input id="txtHDNI_ALEENVMEN" name="txtHDNI_ALEENVMEN" type="text" size="39" readonly></td></tr>
                <tr><td>MENSAJE</td><td><textarea id="txtMEN_ALEENVMEN" cols="50" rows="4" maxlength="250"  onblur="maximalongitud2(this,250);" ></textarea></td></tr>
                <tr><td></td></tr>
                <tr>
                    <td class="tdCent" colspan="2">
                        <button id="enviar_ALEENVMEN" type="button" >ENVIAR</button>
                        <button id="cerrar_ALEENVMEN" type="button"  onclick="cerrarPestania();">CERRAR</button>
                    </td>
                </tr>    
            </table>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaEnviarMsj"></div>
<script type="text/javascript">
    inicializar_ale_enviarMensajeUsuario();    
</script>
