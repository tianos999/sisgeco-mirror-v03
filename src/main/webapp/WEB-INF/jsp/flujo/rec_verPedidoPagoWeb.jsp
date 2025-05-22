<%-- 
    Document   : rec_verPedidoPagoWeb
    Created on : 24/09/2020, 11:30:45 AM
    Author     : LuisGabriel
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divVerPedidoPagoWebVPPW_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">VER PEDIDO DE PAGO POR WEB</p>
            <div class="tdCent w80">
                <label for="txtPedidoVPPW_Rec">N&deg; PEDIDO</label>&ensp;&ensp;
                <input type="text" id="txtPedidoVPPW_Rec" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num');" class="tdCent w25" name="txtPedidoVPPW_Rec" />&ensp;&ensp;
                <button type="button" id="btnBuscarPedidoVPPW_Rec" name="btnBuscarPedidoVPPW_Rec" title="BUSCAR PEDIDO DE PAGO POR WEB">BUSCAR</button>
            </div>
            <br/>
            <hr/>
            <div id="mensajeVPPW_Rec" class="mensaje">
                <span class="lbinfo">INGRESE EL N&deg; DE PEDIDO</span>
            </div>
            <hr/>
            <br/>
            <div id="divDatosPedidoVPPW_Rec">
                <table class="w80" cellspacing="2">
                    <thead>
                        <tr>
                            <th class="w25"></th>
                            <th class="w25"></th>
                            <th class="w25"></th>
                            <th class="w25"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td><label for="txtNumPedidoVPPW_Rec">N&deg; PEDIDO</label></td>
                            <td><input type="text" id="txtNumPedidoVPPW_Rec" class="txtLabel datosPedidoVPPW_Rec" name="txtNumPedidoVPPW_Rec" disabled/></td>
                            <td colspan="2"></td>
                        </tr>
                        <tr>
                            <td><label for="txtNumInscripcionVPPW_Rec">N&deg; SUMINISTRO</label></td>
                            <td><input style="width: 70px;" type="text" id="txtNumInscripcionVPPW_Rec" class="txtLabel lblBold datosPedidoVPPW_Rec" name="txtNumInscripcionVPPW_Rec" readonly/></td>
                            <td><label for="txtDeudaVPPW_Rec">MONTO</label></td>
                            <td><input type="text" id="txtDeudaVPPW_Rec" class="txtLabel lblBold datosPedidoVPPW_Rec" name="txtDeudaVPPW_Rec" disabled onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="2"/></td>
                        </tr>
                        <tr>
                            <td><label for="txtFechaInicioSesionVPPW_Rec">FECHA INICIO SESI&Oacute;N</label></td>
                            <td><input type="text" id="txtFechaInicioSesionVPPW_Rec" class="txtLabel datosPedidoVPPW_Rec" name="txtFechaInicioSesionVPPW_Rec" disabled/></td>
                            <td><label for="txtSesionFinalizadaVPPW_Rec">SESI&Oacute;N FINALIZADA</label></td>
                            <td><input type="text" id="txtSesionFinalizadaVPPW_Rec" class="txtLabel lblBold datosPedidoVPPW_Rec" name="txtSesionFinalizadaVPPW_Rec" disabled onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="6"/></td>
                        </tr>                     
                        <tr>
                            <td><label for="txtPagoRealizadoVPPW_Rec">¿PAGO REALIZADO?</label></td>
                            <td><input type="text" id="txtPagoRealizadoVPPW_Rec" class="txtLabel datosPedidoVPPW_Rec" name="txtPagoRealizadoVPPW_Rec" disabled/></td>                            
                            <td><label for="txtFechaPagoRealizadoVPPW_Rec">FECHA PAGO</label></td>
                            <td colspan="3"><input type="text" id="txtFechaPagoRealizadoVPPW_Rec" class="txtLabel datosPedidoVPPW_Rec" name="txtFechaPagoRealizadoVPPW_Rec" disabled/></td>
                        </tr>
                    </tbody>
                </table>
            </div>           
            <br/>
            <div>
                <button id="btnCerrarVPPW_Rec">CERRAR</button>           
            </div>
        </div>
    </div>
    <input type="hidden" id="txtHFlujoVPPW_Rec" value="${flowExecutionUrl}"/>
    <div id="dialog-cancelarVPPW_Rec"></div>
</div>

<script>
    $(document).ready(function () {
        iniciar_rec_verpedidoPagoWeb();
    });
</script>
