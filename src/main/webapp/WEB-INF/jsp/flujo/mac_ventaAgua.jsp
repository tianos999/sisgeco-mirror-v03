<%-- 
    Document   : mac_ventaAgua
    Created on : 2013, 09:56:34 AM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divPadreVA_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">VENTA DE AGUA PARA ${provincia} - ${distrito}</p>                    
            <div>
                CONCEPTO DE VENTA &nbsp;&nbsp;&nbsp;&nbsp;
                <input type="text" id="txtIdConceptoVentaVA_Mac" size="10" class="tdCent">                
                <input type="text" id="txtDescConceptoVentaVA_Mac" size="55" disabled readonly>
                &nbsp;
                <button type="button" id="btnAceptarVA_Mac">ACEPTAR</button>
            </div>
            <br/>
            <hr/>        
            <div id="mensajeVA_Mac" class="mensaje">
                <span class="lbinfo">SELECCIONE EL OBJETO DE VENTA</span>
            </div>
            <hr/>        
            <br/>
            <div class="tdIzq w95">
                <input type="radio" id="rdoClienteSiVA_Mac" name="rdoClienteVA_Mac"/>
                <label for="rdoClienteSiVA_Mac">Cliente</label>                
                &nbsp;&nbsp;
                <input type="radio" id="rdoClienteNoVA_Mac" name="rdoClienteVA_Mac"/>
                <label for="rdoClienteNoVA_Mac">No Cliente</label>                
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                SUMINISTRO&nbsp;&nbsp;
                <input type="text" id="txtNumInscripcionVA_Mac" size="12" onkeydown="return permiteOnkeyDown(event, 'num');" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                &nbsp;
                <button type="button" id="btnBuscarInfoSuministroVA_Mac">BUSCAR</button>
            </div>      
            <br/>
            <div id="tabsVA_Mac" class="h380px w95" >
                <ul>                    
                    <li><a id="tSolicitanteVA_Mac" href="#tabsdivSoliVA_Mac">Solicitante</a></li>
                    <li><a id="tDatAdicVA_Mac" href="#tabsdivDAVA_Mac">Caracter&iacute;sticas</a></li>
                    <li><a id="tComplementariosVA_Mac" href="#tabsdivComplVA_Mac">Complementarios</a></li>
                </ul>                
                <div id="tabsdivSoliVA_Mac" class="w95 tdIzq">
                    <c:import url="mac_ventaAguaSolicitante.jsp"/>
                </div>
                <div id="tabsdivDAVA_Mac" class="w95 tdIzq" >                    
                    <table cellspacing="5">
                        <thead>
                            <tr>
                                <th class="w15"></th>
                                <th class="w30"></th>
                                <th class="w15"></th>
                                <th class="w35"></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>(*)AGUA</td>
                                <td colspan="3" class="tdIzq w90" >
                                    <input type="radio" id="rdoTipoAguaPotVA_Mac" value="1" name="rdoTipoAguaVA_Mac"/>
                                    <label for="rdoTipoAguaPotVA_Mac">POTABLE</label>
                                    &nbsp;&nbsp;                    
                                    <!--                                    <input type="radio" id="rdoTipoAguaDecVA_Mac" value="2" name="rdoTipoAguaVA_Mac" />-->
                                    <!--                                    <label for="rdoTipoAguaDecVA_Mac">DECANTADA</label>-->
<!--                                </td>
                                <td colspan="2">-->
                                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                    (*)CANTIDAD&nbsp;(m<sup>3</sup>)&nbsp;
                                    <input type="text" id="txtCantidadVA_Mac" size="6" class="tdDer" maxlength="6" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                    <label style="display: inline-block; width: 65px;" id="lblRangoVolAutoVA_Mac" class="tdIzq lbinfo"></label>
                                    PRECIO<sup>*</sup>&nbsp;(S/ x m<sup>3</sup>)&nbsp;
                                    <input type="text" id="txtPrecioVA_Mac" size="8" class="tdDer" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num');">   
                                </td>
                            </tr>                            
                            <tr>
                                <td id="trMotivoVentaVA_Mac">(*)MOTIVO COMPRA</td>
                                <td colspan="3">
                                    <input type="text" id="txtIdMotivoVentaVA_Mac" size="6" maxlength="6"/>
                                    <input type="text" id="txtDescMotivoVentaVA_Mac" size="78" maxlength="78" readonly/>
                                </td> 
                            </tr>
                            <tr>
                                <td id="trCategoriaVA_Mac">
                                    (*)CATEGOR&Iacute;A&nbsp;&nbsp;
                                </td>
                                <td colspan="3">
                                    <input type="text" id="txtIdCategoriaVA_Mac" size="6" maxlength="6"/>
                                    <input type="text" id="txtDescCategoriaVA_Mac" size="20" maxlength="20" readonly/>
                                    <button id="btnGetPrecioMotCatVA_Mac">&nbsp;</button>
<!--                                    &nbsp;&nbsp;&nbsp;
                                    (*)FECHA VENCIMIENTO COLATERAL&nbsp;&nbsp;
                                    <input id="txtFechaVencimientoVA_Mac" readonly value="" size="16" class="tdCent"/>-->
                                </td>
                            </tr>
                            <tr>
                                <td id="trTipoPagoVA_Mac">(*)TIPO DE PAGO</td>
                                <td>
                                    <input type="text" id="txtIdTipoPagoVA_Mac" size="6" maxlength="6"/>
                                    <input type="text" id="txtDescTipoPagoVA_Mac" size="20" maxlength="20" readonly/>
                                </td>
                                <td class="csAutorizadoPorVA_Mac">(*)AUTORIZA</td>
                                <td class="csAutorizadoPorVA_Mac">
                                    <input type="text" id="txtAutorizadoPorVA_Mac" class="textUpper" size="35" maxlength="110" onkeydown="return permiteOnkeyDown(event, 'car')"/>                                    
                                </td>  
                            </tr>
                            <tr class="trDestinoAguaVA_Mac">
                                <td>(*)DESTINO</td>
                                <td class="tdIzq" colspan="3">
                                    <label for="txtNumZonaDesVA_Mac">ZONA</label>
                                    <input type="text"  id="txtNumZonaDesVA_Mac" name="txtNumZonaDesVA_Mac" class="w8 tdCent textUpper"  >
                                    <input type="text"  id="txtTipoZonaDesVA_Mac" name="txtTipoZonaDesVA_Mac" class=" w5 textUpper" readonly >
                                    <input type="text"  id="txtDescZonaDesVA_Mac" name="txtDescZonaDesVA_Mac" class="w25 textUpper" readonly >
                                    <input type="hidden" id="txtIdZonaDesVA_Mac" name="txtIdZonaDesVA_Mac" >
                                    <label for="txtNumViaDesVA_Mac">V&Iacute;A</label>
                                    <input type="text" id="txtNumViaDesVA_Mac" name="txtNumViaDesVA_Mac" class="w8  tdCent textUpper" >
                                    <input type="text" id="txtTipoViaDesVA_Mac" name="txtTipoViaDesVA_Mac" class="w5" readonly >
                                    <input type="text" id="txtDescViaDesVA_Mac" name="txtDescViaDesVA_Mac" class="w25" readonly >
                                    <input type="hidden" id="txtIdViaDesVA_Mac" name="txtIdViaDesVA_Mac">
                                </td>
                            </tr>
                            <tr class="trDestinoAguaVA_Mac">
                                <td></td>
                                <td colspan="3"><label for="txtReferenciaDestinoVA_Mac">REFERENCIA</label>
                                    <input type="text" id="txtReferenciaDestinoVA_Mac" clasname="txtReferenciaDestinoVA_Mac" size="77" class="textUpper" maxlength="100"/>
                                </td>
                            </tr>                         
                        </tbody>
                    </table>    
                    <span id="motivoVA_Mac"></span>
                </div>
                <div id="tabsdivComplVA_Mac" class="t95 tdIzq">    
                    <br/>
                    <table cellspacing="5" class="w100">
                        <caption> <div align="left"><b> DATOS DE LA CISTERNA</b></div><hr></caption>
                        <thead>
                            <tr>
                                <th class="w40"></th>
                                <th class="w30"></th>
                                <th class="w30"></th>
                            </tr>                                
                        </thead>
                        <tbody>
                            <tr>
                                <td colspan="6">
                                    <label for="txtPlacaCisternaVA_Mac">PLACA CISTERNA</label>
                                    &ensp;<input id="txtPlacaCisternaVA_Mac" type="text" name="txtPlacaCisternaVA_Mac" class="tdCent textUpper" maxlength="9" size="20"/>
                                    &ensp;<button type="button" id="btnBuscarCisternaVA_Mac" name="btnBuscarCisternaVA_Mac">BUSCAR</button>
                                </td>
                            </tr>
                            <tr>
                                <td>
                                    <label for="txtIdMedioDespachoVA_Mac">(*)MED DESPACHO</label>
                                    <input type="text" name="txtIdMedioDespachoVA_Mac" id="txtIdMedioDespachoVA_Mac" class="tdCent textUpper" size="2"/> 
                                    <input type="text" name="txtDescMedioDespachoVA_Mac" id="txtDescMedioDespachoVA_Mac" class="textUpper" size="17" disabled readonly />
                                </td>
                                <td>
                                    <label for="txtTarProVA_Mac">(*)TAR. PROP.</label>
                                    <input type="text" id="txtTarProVA_Mac" class="textUpper tdCent" name="txtTarProVA_Mac" maxlength="15" size="20"/>
                                </td>
                                <td>
                                    <label for="txtAutSanVA_Mac">(*)AUT SANIT.</label>
                                    <input type="text" id="txtAutSanVA_Mac" class="textUpper tdCent" name="txtAutSanVA_Mac" maxlength="15" size="20"/>
                                </td>
                            </tr>
                            <tr>
                                <td>
                                    <label for="txtNumCerDesinfeccionVA_Mac">(*)N&deg; CERT DESINF.</label>
                                    <input type="text" id="txtNumCerDesinfeccionVA_Mac" maxlength="15" size="20" class="tdCent"/>
                                </td>
                                <td>
                                    <label for="txtFechaEmisionVA_Mac">(*)FEC EMISI&Oacute;N</label>
                                    <input type="text" id="txtFechaEmisionVA_Mac" class="tdCent" size="11" placeholder="dd/mm/yyyy"/>
                                </td>
                                <td>
                                    <label for="txtFechaCaducidadVA_Mac">(*)FEC CADUCIDAD</label>
                                    <input type="text" id="txtFechaCaducidadVA_Mac" class="tdCent" size="11" placeholder="dd/mm/yyyy"/>
                                </td>
                            </tr>
                            <tr>
                                <td colspan="3" class="tdIzq" id="tdRegistrarCisternaVA_Mac">
                                    <security:authorize access="hasAuthority('PERFIL_MAC_MANTCISTE')">
                                        <input type="checkbox" id="chkRegistrarCisternaVA_Mac" name="chkRegistrarCisternaVA_Mac"/>
                                        <label for="chkRegistrarCisternaVA_Mac" class="lbinfo">Registrar datos de la cisterna no encontrada (Ingrese los datos para continuar)</label>
                                    </security:authorize>                                    
                                </td>
                            </tr>
                        </tbody>
                    </table>
                    <br/>
                    <table cellspacing="5" class="w100">
                        <caption> <div align="left"><b> DATOS DEL CHOFER</b></div><hr></caption>
                        <thead>                            
                            <th class="w15"></th>
                            <th class="w30"></th>
                            <th class="w15"></th>
                            <th class="w30"></th>
                            <th class="w10"></th>
                        </thead>
                        <tbody>   
                            <tr>
                                <td>
                                    <label for="txtIdTipoDocChoferVA_Mac">(*)TIPO DOC.</label>
                                </td>
                                <td>
                                    <input type="text" id="txtIdTipoDocChoferVA_Mac" name="txtIdTipoDocChoferVA_Mac" class="tdCent textUpper" size="5"/>
                                    <input type="text" id="txtDescTipoDocChoferVA_Mac" name="txtDescTipoDocChoferVA_Mac"  class="textUpper" readonly size="20"/>
                                <td><label for="txtDocChoferVA_Mac">(*)N&deg; DOCUMENTO</label></td>
                                <td colspan="2">
                                    <input type="text" id="txtDocChoferVA_Mac" name="txtDocChoferVA_Mac" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" />                                    
                                    &ensp;&ensp;<button type="button" id="btnBuscarChoferVA_Mac" name="btnBuscarChoferVA_Mac" >BUSCAR</button>
                                </td>
                            </tr>
                            <tr>
                                <td>
                                    <label for="txtNomChoVA_Mac">(*)NOMBRES</label>
                                </td>
                                <td colspan="3">                                    
                                    <input type="text" id="txtNomChoVA_Mac" class="w100 textUpper" name="txtNomChoVA_Mac" maxlength="50" onkeypress="return permiteOnkeyPress(event, 'car')" placeholder="NOMBRE DEL CHOFER" />
                                </td>
                            </tr>
                            <tr>
                                <td><label for="txtApePatChoVA_Mac">(*)AP. PATERNO</label></td>
                                <td>                                    
                                    <input type="text" id="txtApePatChoVA_Mac" class="w100 textUpper" name="txtApePatChoVA_Mac" maxlength="30" onkeypress="return permiteOnkeyPress(event, 'car')" placeholder="APELLIDO PATERNO DEL CHOFER"/>
                                </td>
                                <td><label for="txtApeMatChoVA_Mac">&nbsp;(*)AP. MATERNO</label></td>
                                <td>
                                    <input type="text" id="txtApeMatChoVA_Mac" class="w100 textUpper" name="txtApeMatChoVA_Mac" maxlength="30" onkeypress="return permiteOnkeyPress(event, 'car')" placeholder="APELLIDO MATERNO DEL CHOFER"/>
                                </td>
                            </tr>
                            <tr>
                                <td><label for="txtDirChoVA_Mac">DIRECCI&Oacute;N</label></td>
                                <td colspan="3">
                                    <input type="text" id="txtDirChoVA_Mac" name="txtDirChoVA_Mac" class="w100 textUpper" maxlength="100" placeholder="DIRECCION DEL CHOFER"/>
                                </td>                                    
                            </tr>
                            <tr>
                                <td><label for="txtLicChoVA_Mac">(*)LICENCIA</label></td>
                                <td>
                                    <input type="text" id="txtLicChoVA_Mac" name="txtLicChoVA_Mac" class="tdCent textUpper" maxlength="10" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" size="25"/>
                                </td>
                                <td><label for="txtTelChoVA_Mac">&nbsp;TEL&Eacute;FONO</label></td>
                                <td>
                                    <input type="text" id="txtTelChoVA_Mac" name="txtTelChoVA_Mac" class="tdCent" maxlength="10" onkeydown="return permiteOnkeyDown(event, 'num')" size="25"/>
                                </td>
                            </tr>
                            <tr>
                                <td colspan="5" class="tdIzq" id="tdRegistrarChoferVA_Mac">
                                    <security:authorize access="hasAuthority('PERFIL_MAC_MANTCHOF')">
                                        <input type="checkbox" id="chkRegistrarChoferVA_Mac" name="chkRegistrarChoferVA_Mac"/>
                                        <label for="chkRegistrarChoferVA_Mac" class="lbinfo">Registrar datos del chofer no encontrado (Ingrese los datos para continuar)</label>
                                    </security:authorize>                                    
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>      
            <br/>
            <div class="w95 tdCent" >
                <table class="w100">
                    <thead>
                        <tr>
                            <th class="w70"></th>
                            <th class="w30"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>                                                                                     
                            </td>
                            <td>
                                <table class="w100">
                                    <thead>
                                        <tr>
                                            <th class="w45"></th>
                                            <th class="w55"></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td class="tdIzq">SUBTOTAL&nbsp;(S/)</td>
                                            <td class="tdCent"><input type="text" id="txtSubTotalVA_Mac" readonly disabled class="w80 tdDer" value="0.00"></td>
                                        </tr>
                                        <tr>
                                            <td  class="tdIzq">IGV (${igv})(S/)</td>
                                            <td class="tdCent"><input  type="text" id="txtIGVVA_Mac" name="txtIGVVA_Mac" readonly disabled  class="w80 tdDer" value="0.00"></td>
                                        </tr>
                                        <tr>
                                            <td  class="tdIzq">REDONDEO (S/)</td>
                                            <td class="tdCent">(&nbsp;<input  type="text" id="txtRedondeoVA_Mac" name="txtRedondeoVA_Mac"  readonly disabled class="w80 tdDer" value="0.00">&nbsp;)</td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">TOTAL&nbsp; (S/)</td>
                                            <td class="tdCent"><input type="text" id="txtTotalVA_Mac"  readonly disabled  class="w80 tdDer" value="0.00"></td>
                                        </tr>
                                    </tbody>
                                </table>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>            
            <br/>
            <br/>
            <div>
                <button id="btnRecargarVA_Mac" >NUEVO</button>    
                <button id="btnRealizaVentaVA_Mac" >REALIZAR VENTA</button>                    
                <button id="btnImpSolicitudVA_Mac" >IMPRIMIR SOLICITUD</button>
                <button id="btnImpReciboVA_Mac" >IMPRIMIR RECIBO</button>                    
                <button id="btnRegresarVA_Mac" name="btnRegresarVA_Mac" >REGRESAR</button>
                <button id="btnCerrarVA_Mac" >CERRAR</button>
            </div>
            <input type="hidden" id="idFlujoVA_Mac" value="${flowExecutionUrl}">
            <input type="hidden" id="igvHVA_Mac" value="${igv}">
            <input type="hidden" id="txtHNumSolicitudVA_Mac" >
            <input type="hidden" id="txtHIdProvinciaVA_Mac" value="${idProvincia}" >
            <input type="hidden" id="txtHIdDistritoVA_Mac" value="${idDistrito}">
            <input type="hidden" id="txtHDescProvinciaVA_Mac" value="${provincia}">
            <input type="hidden" id="txtHDescDistritoVA_Mac" value="${distrito}">            
            <label style="display: none; width: 40px;" id="lblHRangoVolAutoVA_Mac" class="tdCent lbinfo"></label>
        </div>
    </div>
    <div id="dialog-cierreVentaAgua"></div>
    <div id="dialog-realizaVentaAgua"></div>
    <div id="dialog-regresarVA_Mac"></div>
    <div id="dialog-registrarCisternaVA_Mac"></div>
    <div id="dialog-registrarChoferVA_Mac"></div>
</div>
<script type="text/javascript">
    var listas = {
        listaTipoVentaAgua :JSON.parse('${listaConceptoVentaAgua}'),
        listaMotivoVentaAgua :JSON.parse('${listaMotivoVentaAgua}'),
        listaTipoPagoVentaAgua: JSON.parse('${listaTipoPagoVentaAgua}'),  
        listaTipoDocs: JSON.parse('${listaTipoDocSolicitante}'),
        listaProvincias : ${listaProvinciaSF},
        listaCategorias :${listaCategorias},
        listaMedioDespacho: ${listaTipoMedioDespacho}
    };
    inicializar_mac_ventaAgua(listas, '${fechaActual.getFecha()}');
    $(document).ready(function(){                     
        after_mac_ventaAgua(${idProvincia},${idDistrito});
    });
</script>