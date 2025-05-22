<%-- 
    Document   : mac_refinanciamientoConvenioRecibos
    Created on : 11/01/2017, 09:00:48 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 
<div class="w100">
    <div class="tdCent">
        <table class="w100" cellspacing="0" >
            <thead>
                <tr>
                    <th class="w75"></th>
                    <th class="w25"></th>
                </tr>
            </thead>
            <tbody>
                <tr>
                    <td>
                        <table id="listServiciosRCS_Mac"></table>
                    </td>
                    <td>
                        <button id="btnFacturarServiciosRCS_Mac">FACTURAR</button>
                    </td>
                </tr>           
            </tbody>            
        </table>
        <br/>
        <table id="listaConvenioRCS_Mac"></table>
        <div id="plistaConvenioRCS_Mac"></div>
        <br/>
        <table id="listRCS_Mac"></table>
        <div id="pListRCS_Mac"></div>
        <br/>
        <div class="tdDer lbinfo txtPeriodo" >
            Total:&nbsp;&nbsp;
            <label id="txtMontoAConvenirRCS_Mac" class="txtPeriodo">0.00</label>
        </div> 
    </div>
    <div  class="w25 tdCent" id="divInteresMoratorioRCS_Mac">
        <table class="w100">
            <thead>
                <tr>
                    <th class="w50 tdIzq"></th>
                    <th class="w50 tdIzq"></th>
                </tr>
            </thead>
            <tbody>
                <tr>
                    <td class="tdIzq">Mora calculada:</td>
                    <td class="tdIzq">
                        <label id="lblMoraCalculadaRCS_Mac" class="lbinfo"></label>      
                    </td>
                </tr>
                <tr>
                    <td class="tdIzq">Mora incluida</td>
                    <td class="tdIzq">
                        <label id="lblMoraIncluidaRCS_Mac" class="lbinfo"></label>      
                    </td>
                </tr>
            </tbody>
        </table>
    </div>
    <div id="mensajeParametrosRCS_Mac" class="mensaje"></div>
    <div  class="w100 tdCent" id="divParametrosRCS_Mac">
        <table class="w100">
            <thead>
                <tr>                                  
                    <th class="w35"></th>                
                    <th class="w25"></th>                
                    <th class="w30"></th>
                    <th class="w5"></th>
                </tr>
            </thead>            
            <tbody>            
                <tr>                    
                    <td class="tdTop">                    
                        <table class="w100">
                            <thead>
                                <tr>
                                    <th class="w40 tdDer"></th>
                                    <th class="w60 tdIzq"></th>
                                </tr>
                            </thead>
                            <tbody>                                        
                                <tr>
                                    <td class="tdDer" >Categor&iacute;a:</td>
                                    <td class="tdDer" >
                                        <input id="txtIdCategoriaRCS_Mac" size="4"/>
                                        <input id="txtDescCategoriaRCS_Mac" size="12" disabled/>
                                    </td>
                                </tr>  
                                <tr>
                                    <td class="tdDer" >Cant. recibos:</td>
                                    <td class="tdDer" >
                                        <label id="lblCantRecibosRCS_Mac" class="lbinfo">0</label>  
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdDer" >Total:</td>
                                    <td class="tdDer" >
                                        <label id="lblMontoAConvenirTRCS_Mac" class="lbinfo">0.00</label>                                                
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdDer" >Tasa:</td>
                                    <td class="tdDer" >
                                        <label id="lblTasaRCS_Mac" class="lbinfo">POR GENERAR</label>      
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdDer" colspan="3">
                                        <button id="btnObtenerImportesRCS_Mac">Evaluar</button>
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </td>                
                    <td class="tdTop">
                        <table class="w100">
                            <thead>
                                <tr>
                                    <th class="w50 tdDer"></th>
                                    <th class="w50 tdIzq"></th>
                                </tr>
                            </thead>
                            <tbody>                            
                                <tr>
                                    <td class="tdDer">M&iacute;n. inicial:</td>
                                    <td class="tdDer">
                                        <label id="lblMinInicialRCS_Mac" class="lbinfo">POR GENERAR</label>      
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdDer">M&aacute;x. cuotas:</td>
                                    <td class="tdDer">
                                        <label id="lblMaxCuotasRCS_Mac" class="lbinfo">POR GENERAR</label>      
                                    </td>
                                </tr>  
                                <tr>
                                    <td class="tdDer" >Cuota inicial:</td>
                                    <td class="tdDer" >                                    
                                        <input type="text" id="txtMontoInicialRCS_Mac" class="w80 tdDer" maxlength="10" >
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdDer" >N&uacute;m cuotas:</td>
                                    <td class="tdDer" >                                    
                                        <input type="text" id="txtNumCuotasRCS_Mac" class="w80 tdDer"  maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num');">
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdDer" >Cuota Fija:</td>
                                    <td class="tdDer" >                                    
                                        <input type="text" id="txtCuotaFijaRCS_Mac" class="w80 tdDer"  maxlength="10" >
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </td>
                    <td class="tdTop">
                        <table class="w100">
                            <thead>
                                <tr>
                                    <th class="w50 tdDer"></th>
                                    <th class="w50 tdIzq"></th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td class="tdDer" >Cuota incial:</td>
                                    <td class="tdDer" >
                                        <label id="lblMontoInicialRCS_Mac" class="lbinfo">POR GENERAR</label>      
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdDer">Saldo a plazo:</td>
                                    <td class="tdDer">
                                        <label id="lblSaldoRCS_Mac" class="lbinfo">POR GENERAR</label>      
                                    </td>
                                </tr> 
                                <tr>
                                    <td class="tdDer">N&uacute;m. cuotas:</td>
                                    <td class="tdDer">
                                        <label id="lblNumCuotasRCS_Mac" class="lbinfo">POR GENERAR</label>      
                                    </td>
                                </tr> 
                                <tr>
                                    <td class="tdDer">Monto cuota:</td>
                                    <td class="tdDer">
                                        <label id="lblMontoCuotaRCS_Mac" class="lbinfo">POR GENERAR</label>      
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </td>
                    <td></td>    
                </tr>
            </tbody>
        </table>
        <div class="tdDer">
            <button id="btnCancelarMontos_RCS_Mac" class="lbinfo" style="display: none">CANCELAR</button>
        </div>
    </div>
</div>