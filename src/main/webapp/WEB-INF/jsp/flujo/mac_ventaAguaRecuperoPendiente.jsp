<%-- 
    Document   : mac_ventaAguaRecuperoPendiente
    Created on : 03/06/2013, 04:32:13 PM
    Author     : pjatoche
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreVARP_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">APLICAR RECUPERO PENDIENTE</p>                    
            <div>
                <input type="radio" id="rdoCodigoVARP_Mac" name="rdoOptVARP_Mac" checked />
                <label for="rdoCodigoVARP_Mac">C&Oacute;DIGO DE VENTA</label>
                <input type="radio" id="rdoSolicitudVARP_Mac" name="rdoOptVARP_Mac" />
                <label for="rdoSolicitudVARP_Mac">NUM. SOLICITUD</label>
                <input type="radio" id="rdoSuministroVARP_Mac" name="rdoOptVARP_Mac"/>
                <label for="rdoSuministroVARP_Mac">SUMINISTRO</label>
                &emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;
                DOCUMENTO
                <input type="text" id="txtNumDocumentoVARP_Mac" size="20" maxlength="12" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" />
                <button id="btnBuscarVARP_Mac" >BUSCAR</button>
            </div>
            <br/>
            <hr/>
            <div id="mensajeVARP_Mac" class="mensaje">
                <span class="lbinfo">SELECCIONE UN TIPO DE DOCUMENTO E INGRESE SU N&Uacute;MERO PARA BUSCAR</span>
            </div>
            <hr/>  
            <br/>
            <div id="divTablaRecuperosVARP_Mac">
                <table id="tablaRecuperosVARP_Mac"></table>
                <div id="ptablaRecuperosVARP_Mac"></div>                
            </div>
            <div class="w100" id="divDatosRecuperoVARP_Mac">
                <table class="w100">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w20"></th>
                            <th class="w10"></th>
                            <th class="w20"></th>
                            <th class="w15"></th>
                            <th class="w20"></th>
<!--                            <th class="w10"></th>
                            <th class="w15"></th>-->
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>
                                C&oacute;digo venta
                            </td>
                            <td>
                                <label class="txtLabel" id="lblCodigoVentaVARP_Mac"></label> 
                            </td>
                            <td>
                                Solicitud
                            </td>
                            <td>
                                <label class="txtLabel" id="lblNumSolicitudVARP_Mac"></label> 
                            </td>
                            <td>
                                Fecha Solicitud
                            </td>
                            <td>
                                <label class="txtLabel" id="lblFechaSolicitudVARP_Mac"></label> 
                            </td>
<!--                            <td>
                                Suministro
                            </td>
                            <td>
                                <label class="txtLabel" id="lblNumInscripcionVARP_Mac"></label>
                            </td>
                            <td>Categor&iacute;a</td>
                            <td>
                                <label class="txtLabel" id="lblCategoriaVARP_Mac"></label>
                            </td>-->
                        </tr>                       
                        <tr>
                            <td>
                                Suministro
                            </td>
                            <td>
                                <label class="txtLabel" id="lblNumInscripcionVARP_Mac"></label>
                            </td>
                            <td>Categor&iacute;a</td>
                            <td>
                                <label class="txtLabel" id="lblCategoriaVARP_Mac"></label>
                            </td>
                            <td>Tipo Pago</td>
                            <td>
                                <label class="txtLabel" id="lblTipoPagoVARP_Mac"></label>
                            </td>
                        </tr>
                        <tr>
<!--                            <td>Tipo Pago</td>
                            <td>
                                <label class="txtLabel" id="lblTipoPagoVARP_Mac"></label>
                            </td>-->
                            <td>Cantidad(m<sup>3</sup>)</td>
                            <td>
                                <label class="txtLabel" id="lblCantidadVARP_Mac"></label>
                            </td>
                            <td>Precio x m<sup>3</sup></td>
                            <td>
                                <label class="txtLabel" id="lblPrecioVARP_Mac"></label>
                            </td>
                            <td>Monto</td>
                            <td>
                                <label class="txtLabel" id="lblMontoVARP_Mac"></label>
                            </td>
                        </tr>                        
                        <tr>
                            <td>Cliente</td>
                            <td colspan="3">
                                <label class="txtLabel" id="lblClienteVARP_Mac"></label>
                            </td>
                            <td>Motivo</td>
                            <td >
                                <label class="txtLabel" id="lblMotivoVARP_Mac"></label>
                            </td>
                        </tr>
                        <tr>                            
                            <td>Concepto</td>
                            <td colspan="5">
                                <label class="txtLabel" id="lblConceptoVentaVARP_Mac"></label>
                            </td>                            
                        </tr>
                        <tr>
                            <td>Decisi&oacute;n</td>
                            <td colspan="5">
                                <label class="txtLabel" id="lblDecisionVARP_Mac"></label>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <br/>
            <br/>
            <div>
                <button id="btnNuevoVARP_Mac">NUEVO</button>
                <button id="btnEjecutarVARP_Mac">EJECUTAR RECUPERO</button>
                <button id="btnCerrarVARP_Mac">CERRAR</button>
            </div>

        </div>

    </div>   
    <input type="hidden" id="txtHFlujoVARP_Mac" value="${flowExecutionUrl}"/>
    <div id="dialog-ConfirmaRecuperoVARP_Mac"></div>
    <div id="dialog-ConfirmaNuevoVARP_Mac"></div>
    <div id="dialog-ConfirmaSalirVARP_Mac"></div>
</div>
<script type="text/javascript">
    
    $(document).ready(function(){          
        var listas = {          
        }        
        inicializar_mac_ventaAguaRecuperoPendiente();
    });
</script>