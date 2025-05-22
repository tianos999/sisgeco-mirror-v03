<%-- 
    Document   : mac_ventaAgua
    Created on : 2013, 09:56:34 AM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreEV_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">EMISI&Oacute;N DE VALES</p>                    
            <div>
                N&Uacute;MERO DE SOLICITUD&nbsp;&nbsp;&nbsp;                
                <input type="text" id="txtNumSolicitudEV_Mac" size="40" maxlength="12" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>   
                &nbsp;
                <button type="button" id="btnBuscarSolicitudEV_Mac">BUSCAR</button>
            </div>
            <br/>
            <hr/>        
            <div id="mensajeEV_Mac" class="mensaje">
                <span class="lbinfo">INGRESE EL N&Uacute;MERO DE SOLICITUD DE VENTA DE AGUA</span>
            </div>
            <hr/>    
            <br/>            
            <div class="w100">
                <table class="w100" cellspacing="5">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w20"></th>
                            <th class="w10"></th>
                            <th class="w10"></th>
                            <th class="w10"></th>
                            <th class="w15"></th>
                            <th class="w10"></th>
                            <th class="w10"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>N&uacute;m. Solicitud</td>
                            <td colspan="3" class="lblInfo" id="lblNumSolicitudEV_Mac"></td>
                            <td>Categor&iacute;a</td>
                            <td class="lblInfo"  id="lblCategoriaEV_Mac"></td>     
                            <td>Fecha Solic.</td>
                            <td class="lblInfo" id="lblFechaSolEV_Mac"></td>     
                        </tr>                        
                        <tr>
                            <td>Cliente</td>
                            <td class="lblInfo" colspan="3" id="lblClienteEV_Mac"></td>
                            <td>Suministro</td>
                            <td class="lblInfo" id="lblNumInscripcionEV_Mac"></td>
                        </tr>
                        <tr>
                            <td>Concepto Venta</td>
                            <td class="lblInfo" colspan="3" id="lblConceptoVentaEV_Mac"></td>
                            <td>Motivo</td>
                            <td class="lblInfo" colspan="3" id="lblMotivoVentaEV_Mac"></td>                            
                        </tr>
                        <tr>
                            <td>Tipo Pago</td>
                            <td class="lblInfo" id="lblTipoPagoEV_Mac"></td>
                            <td>Total (S/)</td>
                            <td class="lblInfo" id="lblTotalEV_Mac"></td>
                            <td>(m<sup>3</sup>) Compra</td>
                            <td class="lblInfo" id="lblCompraM3EV_Mac"></td>
                            <td>(m<sup>3</sup>) Saldo</td>
                            <td class="lblInfo" id="lblSaldoM3EV_Mac"></td>                            
                        </tr>
                    </tbody>
                </table>
            </div> 
            <br/>
            <br/>
            <div class="w80" id="divDatosEV_Mac">
                <div class="tdIzq">
                    <label>DATOS DEL VALE</label>
                </div>
                <hr/>                   
                <table class="w100" cellspacing="5">
                    <thead>
                        <tr>
                            <th class="w25"></th>
                            <th class="w20"></th>
                            <th class="w20"></th>
                            <th class="w35"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>                                
                                <label for="chkValesIgualesEV_Mac">(*)Vales Iguales</label>
                            </td>
                            <td>
                                <input type="checkbox" id="chkValesIgualesEV_Mac" name="chkValesIgualesEV_Mac" value="ON" />
                            </td>
                        </tr>
                        <tr>
                            <td>(*)Cantidad (Vales)</td>
                            <td>                                
                                <input type="text" id="txtCantidadValesEV_Mac" readonly value="1"  onkeydown="return permiteOnkeyDown(event, 'num')" size="10" maxlength="10">
                            </td>
                            <td>(*)Pozo</td>
                            <td>
                                <input type="text" id="txtIdPozoEV_Mac" class="w20" maxlength="5">
                                <input type="text" id="txtDescPozoEV_Mac" class="w70" maxlength="18">
                            </td>
                        </tr>
                        <tr>
                            <td>(*)Cantidad(m<sup>3</sup>)</td>
                            <td>
                                <input type="text" id="txtCantidadM3EV_Mac"  onkeydown="return permiteOnkeyDown(event, 'num')" size="10" maxlength="10" /> 
                            </td>
                            <td>(*)Medio Despacho</td>
                            <td>
                                <input type="text" id="txtIdMedioDespachoEV_Mac" class="w20" maxlength="5">
                                <input type="text" id="txtDescMedioDespachoEV_Mac" class="w70 " maxlength="18">
                            </td>
                        </tr>
                        <tr>
                            <td>&nbsp;&nbsp;&nbsp;Importe (S/ x m<sup>3</sup>)</td>
                            <td class="lblInfo">
                                <input  id="txtImportexM3EV_Mac" class="w75 tdDer" value="0.00"  disabled readonly/>
                            </td>
                            <td id="lblPlacaCisterna">&nbsp;&nbsp;&nbsp;Placa Cisterna</td>
                            <td>                                
                                <input style="display: none" type="text" id="txtIdCisternaEV_Mac" class="w20" maxlength="5">
                                <input type="text" id="txtDescCisternaEV_Mac" class="w70 textUpper" maxlength="12">
                            </td>
                        </tr>    
                        <tr>
                            <td>&nbsp;&nbsp;&nbsp;Importe Total(S/x)</td>
                            <td class="lblInfo">
                                <input  id="txtTotalValeEV_Mac" class="w75 tdDer" value="0.00" disabled readonly/>
                            </td>
                            <td>&nbsp;&nbsp;&nbsp;Fecha Caducidad</td>
                            <td>
                                <input type="text" id="txtFechaCaducidadEV_Mac" class="w70" disabled readonly />
                            </td>
                        </tr>
                    </tbody>
                </table>                
            </div>  
            <br/>
            <div class="w80" id="divDatosDestinoEV_Mac">
                <div class="tdIzq">
                    <label>DATOS DEL DESTINO DEL AGUA</label>
                </div>
                <hr/>                   
                <table class="w100" cellspacing="5">
                    <thead>
                        <tr>
                            <th class="w10"></th>
                            <th class="w40"></th>
                            <th class="w10"></th>
                            <th class="w40"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td colspan="4">                                
                                (*)Destino
                            </td>                            
                        </tr>
                        <tr>
                            <td class="tdCent">
                                <input type="radio" id="chkZonasDestinoEV_Mac" name="chkViasDestinoEV_Mac"/>
                                <label for="chkZonasDestinoEV_Mac">Zona</label>
                            </td>
                            <td>                                
                                <input type="text" id="txtNumZonaDestinoEV_Mac"  class="w15 tdCent textUpper" disabled >
                                <input type="text" id="txtTipoZonaDestinoEV_Mac" class="w15 textUpper" readonly disabled>
                                <input type="text" id="txtDescZonaDestinoEV_Mac" class="w55 textUpper" readonly disabled>
                            </td>
                            <td>
                                <input type="radio" id="chkViasDestinoEV_Mac" name="chkViasDestinoEV_Mac"/>
                                <label for="chkViasDestinoEV_Mac">Via</label>
                            </td>
                            <td>                                
                                <input type="text" id="txtNumViaDestinoEV_Mac"  class="w15 tdCent textUpper" disabled>
                                <input type="text" id="txtTipoViaDestinoEV_Mac" class="w15 textUpper" readonly disabled>
                                <input type="text" id="txtDescViaDestinoEV_Mac" class="w55 textUpper" readonly disabled>
                            </td>
                        </tr>                        
                    </tbody>
                </table>                
            </div>
            <div class="tdCent w90">
                <p></p><button id="btnAddValeEV_Mac">Add Vale</button><p></p>
                <div id="tablaValesDesigualesEV_Mac" class="w100"></div>
            </div>            
            <br/>
            <button id="btnRecargarEV_Mac">NUEVO</button>
            <button id="btnRegistrarEV_Mac">REGISTRAR VALE</button>
            <button id="btnImprimirEV_Mac">IMPRIMIR</button>
            <button id="btnCerrarEV_Mac">CERRAR</button>
            <input type="hidden" id="idFlujoEV_Mac" value="${flowExecutionUrl}">
        </div>
        <div id="dialog-realizaEmisionVale"></div>
        <div id="dialog-cierreEmisionVale"></div>
        <input type="hidden" id="txtHNumCompraValeEV_Mac">
        <input type="hidden" id="txtHIdValesGenEV_Mac">
    </div>   
</div>
<script type="text/javascript">    
    $(document).ready(function(){         
        var listas = { 
            listaCisternasEPS : ${listaCisternasEPS},
            listaTipoMedioDespacho : ${listaTipoMedioDespacho}
        }        
        inicializar_mac_emisionVales(listas);
    });
</script>