
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreAPER_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">AUTORIZAR PAGO ESPECIAL RECIBOS</p>
            <div class="tdCent h30px">
                <label for="txtNumInscripcionAPER_Rec">SUMINISTRO</label>
                <input type="text" id="txtNumInscripcionAPER_Rec" name="txtNumInscripcionAPER_Rec" onkeydown="return permiteOnkeyDown(event, 'num')" size="25" class="tdCent" maxlength="15" placeholder="B&Uacute;S. AVANZADA F3"/>                
                <button type="button" id="btnBuscarAPER_Rec" name="btnBuscarAPER_Rec" >BUSCAR</button>                
            </div>
            <br/><br/>
            <hr/>
            <div id="mensajeAPER_Rec" class="mensaje">
                <span class="lbinfo">INGRESE N° DE SUMINISTRO</span>
            </div>
            <hr/> 
            <div>
            <table class="w95" cellspacing="3" id="tablaDatosNegociacionAPER_Rec">
                <thead>
                    <tr>
                        <th class="w15"></th>
                        <th class="w15"></th>
                        <th class="w15"></th>
                        <th class="w15"></th>
                        <th class="w20"></th>
                        <th class="w15"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>                                                
                        <td>Suministro</td>
                        <td><label id="lblNumInscripcionAPER_Rec" class="txtLabel"></label></td>
                        <td>Código Catastral</td>
                        <td><label id="lblCodigoCatastralAPER_Rec" class="txtLabel"></label></td>
                        <td>Estado Suministro</td>
                        <td><label id="lblEstadoSuministroAPER_Rec" class="txtLabel"></label></td>
                    </tr>
                    <tr>                       
                        <td>Nombre Cliente</td>
                        <td colspan="3"><label id="lblNombreClienteAPER_Rec" class="txtLabel"></label></td>
                        <td>Volumen promedio</td>
                        <td><label id="lblVolumenPromedioAPER_Rec" class="txtLabel"></label></td>                        
                    </tr>

                    <tr>
                        <td>Direccion Predio</td>
                        <td colspan="3"><label id="lblDireccionPredioAPER_Rec" class="txtLabel textUpper"></label></td>
                        <td>Estado Facturacion</td>
                        <td><label id="lblEstadoFacturacionAPER_Rec" class="txtLabel textUpper"></label></td>
                    </tr>
                    <tr>
                        <td>Estado Predio</td>
                        <td><label id="lblEstadoPredioAPER_Rec" class="txtLabel textUpper"></label></td> 
                        <td>Estado Conex. Agua</td>
                        <td><label id="lblEstadoConexionAguaAPER_Rec" class="txtLabel textUpper"></label></td>
                        <td>Estado Conex. Desague</td>
                        <td><label id="lblEstadoConexionDesagueAPER_Rec" class="txtLabel textUpper"></label></td>
                    </tr>
                </tbody>
            </table>
            </div>
            <br/>
            <div class="tdCent" hidden="true">
                <input type="checkbox" id="chkPagarCualquierReciboAPER_Rec" class="clChkPagarCualquierReciboAPER_Rec" />
                <label for="chkPagarCualquierReciboAPER_Rec" class="clChkResolucionAPER_Rec">PAGAR CUALQUIER RECIBO</label>                
            </div>
            <br/>
            <table>
                <tr><td><strong>(*) OBSERVACI&Oacute;N </strong></td></tr>
                <tr><td><textarea id="txtObservacionAPER_Rec" cols="60" rows="5" class="textUpper" maxlength="200"></textarea></td></tr>
            </table>
            <br/>
            <div>
                <button id="btnNuevoAPER_Rec">NUEVO</button>           
                <button id="btnAutorizarAPER_Rec">AUTORIZAR</button>           
                <button id="btnCerrarAPER_Rec">CERRAR</button>           
            </div>
        </div>
        
    </div>   
    <input type="hidden" id="txtHFlujoAPER_Rec" value="${flowExecutionUrl}"/>
    <input type="hidden" id="txtHNumInscripcionAPER_Rec"/>
    <div id="dialog-confirmarAPER_Rec" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-cancelarAPER_Rec"></div>
</div>
<script type="text/javascript">    
    $(document).ready(function(){            
        inicializar_rec_autorizarPagoEspecialRecibos();
    });
</script>