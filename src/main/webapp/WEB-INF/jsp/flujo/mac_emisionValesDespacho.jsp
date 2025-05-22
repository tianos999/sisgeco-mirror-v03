<%-- 
    Document   : mac_emision_vale_despacho
    Created on : 06/02/2013, 11:00:34 AM
    Author     : pjatoche
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreEVD_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">DESPACHO DE VALES DE AGUA</p>                    
            <div>
                N&Uacute;MERO CORR. VALE
                <input type="text" id="txtNumValeEVD_Mac" size="16" maxlength="12" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');">   
                &nbsp;
                <button type="button" id="btnBuscarValeEVD_Mac">BUSCAR</button>
            </div>
            <br/>
            <hr/> 
            <div id="mensajeEVD_Mac" class="mensaje">
                <span class="lbinfo">INGRESE EL NUMERO DEL VALE PARA SU DESPACHO</span>            
            </div>
            <hr/>    
            <br/>
            <div class="w100">
                <table class="w100" cellspacing="3">
                    <thead>
                        <tr>
                            <th style="width: 14%"></th>
                            <th class="w20"></th>
                            <th style="width: 13%"></th>
                            <th class="w20"></th> 
                            <th style="width: 13%"></th>
                            <th class="w20"></th> 
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>N&deg; DE VALE</td>
                            <td class="lblInfo" id="lblNumValeEVD_Mac"></td>
                            <td>VALE</td>                            
                            <td class="lblInfo" id="lblValeEVD_Mac"></td>
                            <td>N&deg; DE COMPRA</td>
                            <td class="lblInfo" id="lblNumCompraEVD_Mac"></td>
                        </tr>
                        <tr>
                            <td>ESTAC. DESPACHO</td>
                            <td class="lblInfo" id="lblPozoEVD_Mac"></td>                            
                            <td>CISTERNA PARTIC.</td>
                            <td class="lblInfo" id="lblCisternaParticularEVD_Mac"></td>
                            <td>CISTERNA EPS</td>
                            <td class="lblInfo" id="lblCisternaEPSEVD_Mac"></td>
                        </tr>
                        <tr>
                            <td>NOMBRE CLIENTE</td>
                            <td class="lblInfo" colspan="3" id="lblNombreClienteEVD_Mac"></td>
                            <td>M<sup>3</sup> A DESPACHAR</td>
                            <td class="lblInfo" id="lblVolumenEVD_Mac"></td>
                        </tr>
                        <tr>
                            <td>ZONAL</td>
                            <td class="lblInfo" id="lblInfoZonalEVD_Mac"></td>
                            <td>FECHA VENCIMIENTO</td>
                            <td class="lblInfo" id="lblInfoVencimientoEVD_Mac" colspan="3"></td>
                        </tr>
                        <tr>
                            <td>FECHA DESPACHO</td>
                            <td class="lblInfo" colspan="5">
                                <input type="text" id="txtFechaDespachoEVD_Mac" name="txtFechaDespachoEVD_Mac" size="10" maxlength="10" placeholder="dd/mm/yyyy" readonly/>
                            </td>
                        </tr>
                        <tr>
                            <td>C&Oacute;DIGO MEDIDOR</td>
                            <td class="lblInfo">
                                <input id="txtCodigoMedidorEVDMAC" name="txtCodigoMedidorEVDMAC" size="26" maxlength="20" class="tdCent textUpper" />
                            </td>
                            <td>LECTURA INICIAL</td>
                            <td class="lblInfo">
                                <input id="txtVolumenInicialEVDMAC" name="txtVolumenInicialEVDMAC" size="14" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                            </td>
                            <td>LECTURA FINAL</td>
                            <td class="lblInfo">
                                <input id="txtVolumenFinalEVDMAC" name="txtVolumenFinalEVDMAC" size="14" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                            </td>
                        </tr>
                        <tr>
                            <td>HORA INICIAL</td>
                            <td><input type="text" id="txtDespachoHI_Mac" name="txtDespachoHI_Mac" size="14" class="tdCent"/> </td>
                            <td>HORA FINAL</td>
                            <td><input type="text" id="txtDespachoHF_Mac" name="txtDespachoHF_Mac" size="14" class="tdCent"/></td>
                            <td>OBSERVACIONES</td>
                            <td rowspan="3"><textarea rows="4" cols="24" id="taObservaciones_Mac" name="taObservaciones_Mac" ></textarea></td>
                        </tr>
                        <tr>
                            <td>NOMB. CONDUCTOR</td>
                            <td><input type="text" id="txtNombreConductor_Mac" name="txtNombreConductor_Mac" size="26" class="textUpper"/> </td>
                            <td>DNI CONDUCTOR</td>
                            <td><input type="text" id="txtDniConductor_Mac" maxlength="8" name="txtDniConductor_Mac" size="14" onkeydown="return permiteOnkeyDown(event, 'num')"/> </td>
                            <td >&nbsp;</td>
                        </tr>
                        <tr><td colspan="5"></td></tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <br/>
            <button id="btnRecargarEVD_Mac">NUEVO</button>
            <button id="btnDespacharEVD_Mac">DESPACHAR VALE</button>            
            <button id="btnCerrarEVD_Mac">CERRAR</button>
            <input type="hidden" id="idFlujoEVD_Mac" value="${flowExecutionUrl}">
        </div>
        <div id="dialog-cierreEVD_Mac"></div>
        <div id="dialog-realizaDespachoEVD_Mac"></div>
    </div>   
</div>
<script type="text/javascript">
    var fechaActualEVD_Mac = '${fechaActual.getFecha()}';
    inicializar_mac_emisionValesDespacho();
    $(document).ready(function(){          
        /*var listas = {          
            listaMedidor :JSON.parse('')
        }        */
        after_ready_mac_emisionValesDespacho(${listaPozos});
    });
</script>