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
                SOLICITUD&nbsp;&nbsp;&nbsp;                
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
                            <td>Solicitud</td>
                            <td colspan="3" class="lblInfo" id="lblNumSolicitudEV_Mac"></td>
                            <td>Suministro</td>
                            <td class="lblInfo" id="lblNumInscripcionEV_Mac"></td>     
                            <td>Fecha Solic.</td>
                            <td class="lblInfo" id="lblFechaSolEV_Mac"></td>     
                        </tr>                        
                        <tr>
                            <td>Cliente</td>
                            <td class="lblInfo" colspan="5" id="lblClienteEV_Mac" class="textUpper"></td>
                            <td>Categor&iacute;a</td>
                            <td class="lblInfo"  id="lblCategoriaEV_Mac"></td>                            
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
            
            <div id="tabsRegistrarEmisionVale_Mac" class="h380px w95" >
                <ul>
                    <li><a id="tDatosVale_Mac" href="#tabsdivInfoDatosVale_Mac">Datos del Vale</a></li>
                    <li><a id="tGuiaRemision_Mac" href="#tabsdivGuiaRemision_Mac">Gu&iacute;a de Remisi&oacute;n</a></li>
                </ul>                   
                <div id="tabsdivInfoDatosVale_Mac" class="w95 tdIzq">
                    <c:import url="mac_datos_vale.jsp"/>   
                    
                    <div class="w95 tdIzq" id="divDatosDestinoEV_Mac">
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
                                    <td class="tdCent">
                                        <!--<input type="radio" id="chkZonasDestinoEV_Mac" name="chkViasDestinoEV_Mac"/>-->
                                        <label for="txtNumZonaDestinoEV_Mac">Zona</label>
                                    </td>
                                    <td>                                
                                        <input type="text" id="txtNumZonaDestinoEV_Mac"  class="w15 tdCent textUpper" >
                                        <input type="text" id="txtTipoZonaDestinoEV_Mac" class="w15 tdCent textUpper" readonly disabled>
                                        <input type="text" id="txtDescZonaDestinoEV_Mac" class="w55 textUpper" readonly disabled>
                                    </td>
                                    <td class="tdCent">
                                        <!--<input type="radio" id="chkViasDestinoEV_Mac" name="chkViasDestinoEV_Mac"/>-->
                                        <label for="txtNumViaDestinoEV_Mac">Via</label>
                                    </td>
                                    <td>                                
                                        <input type="text" id="txtNumViaDestinoEV_Mac"  class="w15 tdCent textUpper">
                                        <input type="text" id="txtTipoViaDestinoEV_Mac" class="w15 tdCent textUpper" readonly disabled>
                                        <input type="text" id="txtDescViaDestinoEV_Mac" class="w55 textUpper" readonly disabled>
                                    </td>
                                </tr>
                                <tr>
                                    <td colspan="4" class="tdCent">
                                        <label for="txtReferenciaDestinoEV_Mac">Referencia</label>&ensp;&ensp;
                                        <input type="text" id="txtReferenciaDestinoEV_Mac" name="txtReferenciaDestinoEV_Mac" class="w55 textUpper" maxlength="100"/>
                                    </td>
                                </tr>
                            </tbody>
                        </table>                
                    </div> 
                    
                </div>
                <div id="tabsdivGuiaRemision_Mac" class="w95 tdIzq">
                    <c:import url="mac_guia_remision.jsp"/>
                </div>
            </div>
            <br/>
            <div><button id="btnAddValeEV_Mac">Agregar Vale</button></div>
            <br/>
            <div class="tdCent w90">                
                <div id="tablaValesDesigualesEV_Mac" class="w100"></div>
            </div>  
            <br/>
        </div>
        
                  
        <br/>
        <center>
            <button id="btnRecargarEV_Mac">NUEVO</button>
            <button id="btnRegistrarEV_Mac">REGISTRAR VALE</button>
            <button id="btnImprimirEV_Mac">IMPRIMIR</button>
            <button id="btnCerrarEV_Mac">CERRAR</button>
            <input type="hidden" id="idFlujoEV_Mac" value="${flowExecutionUrl}">
        </center>

        <div id="dialog-realizaEmisionVale"></div>
        <div id="dialog-cierreEmisionVale"></div>
        <input type="hidden" id="txtHNumCompraValeEV_Mac">
        <input type="hidden" id="txtHIdValesGenEV_Mac">
    </div>   
</div>
<script type="text/javascript">    
    function getFechaActualEV_Mac(){
        return '${fechaActual.getFecha()}';
    } 
    $(document).ready(function(){         
        var listas = { 
            listaCisternasEPS : ${listaCisternasEPS},
            listaTipoMedioDespacho : ${listaTipoMedioDespacho},
            listaMotivoTraslado : ${listaMotivoTraslado},
            nroRegGuiaEmision : ${nroRegGuiaEmision}
        };        
        inicializar_mac_emisionVales(listas);
        
    });
</script>