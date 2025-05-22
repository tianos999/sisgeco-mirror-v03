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
                        <table id="listServiciosGCS_Mac"></table>
                        <div id="pListServiciosGCS_Mac"></div>
                    </td>
                    <td>
                        <button id="btnFacturarServiciosGCS_Mac">FACTURAR</button>
                    </td>
                </tr>           
            </tbody>            
        </table>
        <br/>
        <table id="listGCS_Mac"></table>
        <div id="pListGCS_Mac"></div>
        <br/>
        <div class="tdDer lbinfo txtPeriodo" >
            Total:&nbsp;&nbsp;
            <label id="txtMontoAConvenirGCS_Mac" class="txtPeriodo">0.00</label>
        </div> 
    </div>
    <br/>
    <br/>
    <div id="mensajeParametrosGCS_Mac" class="mensaje"></div>
    <div  class="w100 tdCent" id="divParametrosGCS_Mac">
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
                                        <input id="txtIdCategoriaGCS_Mac" size="4"/>
                                        <input id="txtDescCategoriaGCS_Mac" size="12" disabled/>
                                    </td>
                                </tr>  
                                <tr>
                                    <td class="tdDer" >Cant. recibos:</td>
                                    <td class="tdDer" >
                                        <label id="lblCantRecibosGCS_Mac" class="lbinfo">0</label>  
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdDer" >Total:</td>
                                    <td class="tdDer" >
                                        <label id="lblMontoAConvenirTGCS_Mac" class="lbinfo">0.00</label>                                                
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdDer" >Tasa:</td>
                                    <td class="tdDer" >
                                        <label id="lblTasaGCS_Mac" class="lbinfo">POR GENERAR</label>      
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdDer" colspan="3">
                                        <button id="btnObtenerImportesGCS_Mac">Evaluar</button>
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
                                        <label id="lblMinInicialGCS_Mac" class="lbinfo">POR GENERAR</label>      
                                    </td>
                                </tr> 
                                <tr>
                                    <td class="tdDer">M&aacute;x. cuotas:</td>
                                    <td class="tdDer">
                                        <label id="lblMaxCuotasGCS_Mac" class="lbinfo">POR GENERAR</label>      
                                    </td>
                                </tr>  
                                <tr>
                                    <td class="tdDer" >Cuota inicial:</td>
                                    <td class="tdDer" >                                    
                                        <input type="text" id="txtMontoInicialGCS_Mac" class="w80 tdDer" maxlength="10" >
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdDer" >N&uacute;m cuotas:</td>
                                    <td class="tdDer" >                                    
                                        <input type="text" id="txtNumCuotasGCS_Mac" class="w80 tdDer"  maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num');">
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdDer" >Cuota Fija:</td>
                                    <td class="tdDer" >                                    
                                        <input type="text" id="txtCuotaFijaGCS_Mac" class="w80 tdDer"  maxlength="10" >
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
                                        <label id="lblMontoInicialGCS_Mac" class="lbinfo">POR GENERAR</label>      
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdDer">Saldo a plazo:</td>
                                    <td class="tdDer">
                                        <label id="lblSaldoGCS_Mac" class="lbinfo">POR GENERAR</label>      
                                    </td>
                                </tr> 
                                <tr>
                                    <td class="tdDer">N&uacute;m. cuotas:</td>
                                    <td class="tdDer">
                                        <label id="lblNumCuotasGCS_Mac" class="lbinfo">POR GENERAR</label>      
                                    </td>
                                </tr> 
                                <tr>
                                    <td class="tdDer">Monto cuota:</td>
                                    <td class="tdDer">
                                        <label id="lblMontoCuotaGCS_Mac" class="lbinfo">POR GENERAR</label>      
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
            <button id="btnCancelarMontos_GCS_Mac" class="lbinfo" style="display: none">CANCELAR</button>
        </div>
    </div>
</div>