<%-- 
    Document   : rec_PagarReciboFacturacionCheque
    Created on : 20/07/2012, 11:45:12 AM
    Author     : PK
--%>

<!--PK-->
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divcancelarReciboPRFC">
    <div class="toggler">   
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SISTEMA DE RECAUDACI&Oacute;N - PAGO DE RECIBO DE FACTURACI&Oacute;N CON CHEQUE</p>            
            <table align="center">
                <tr>
                    <td>
                        <input type="radio" name="miRadioRecFac" value="0"  checked id="rbtNumInscrip_PRFC" ><label for="rbtNumInscrip_PRFC">SUMINISTRO</label>                        
                    </td>
                    <td>
                        <input type="Text" id="txt_numInscripcion_PRFC" class="tdCent" name="txt_numInscripcionREP_CAT" value="" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="9" placeholder="B&Uacute;SQ. AVANZ. F3"/>
                    </td>
                    <!--                    <td style="height: px; border-right: 2px ridge black;">
                                        </td>//linea vertical--> 
                    <td>
                        &nbsp;&nbsp;&nbsp; 
                    </td>
                    <td>
                        <input type="radio" name="miRadioRecFac" value="1"  id="rbtGrupo_PRFC" ><label for="rbtGrupo_PRFC">GRUPO</label>                        
                    </td>
                    <td>
                        <input type="text" id="txtIdGrupo_PRFC" name="txtIdGrupo_REC" class="textUpper w15 tdCent" disabled>           
                        <input type="text" id="txtDescGrupo_PRFC" name="txtDescGrupo_REC" class="textUpper w75" readonly>
                    </td>
                    <td><button id="btn_buscarRecibo_PRFC" type="button" onclick="buscarReciboFacturacion()">Agregar</button></td>                    
                </tr>                
            </table>
            <table align="center">
                <tr>
                    <td><label>N&deg; DE CHEQUE</label></td>
                    <td> <input  type="text" id="txtNumCheque_PRFC" name="txtNumCheque_PRFC" maxlength="50" class="textUpper tdCent" onkeydown="return permiteOnkeyDown(event,'num')" disabled></td>
                    <td><label>MONTO</label></td>
                    <td> <input  type="text" id="txtMontoCheque_PRFC" name="txtMontoCheque_PRFC" maxlength="10" class="textUpper tdCent" onkeydown="return permiteOnkeyDown(event,'num')"disabled></td>
                    <td><label>BANCO</label></td>
                    <td><input type="text" id="txtIdBanco_PRFC" name="txtIdBanco_PRFC" class="textUpper w15 tdCent" disabled>
                        <input type="text" id="txtDescBanco_PRFC" name="txtDescBanco_PRFC" class="textUpper w50" readonly></td>

                </tr>
            </table>            
            <br/>
            <hr><div id="mensaPRFC" class="mensaje "><span class="lbinfo">INGRESE SUMINISTRO O SELECCIONE GRUPO</span></div><hr>
            <table width="90%" align="center">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tbody>
                    <tr>
                        <td>N&deg; Recibo </td><td> <input id="id_recan_PRFC" class="lbinfo txtLabel" disabled> </input></td>
                        <td>N&deg; Solicitud </td><td> <input id="id_solicitud_PRFC" class="txtLabel" disabled> </input></td>
                    </tr>
                    <tr>
                        <td >Cliente </td><td id="lbl_clientePRFC" class="txtLabel" colspan="3"></td>
                    </tr>
                    <tr>
                        <td >Direcci&oacute;n cliente</td><td id="lbl_direccionPRFC" class="txtLabel" colspan="3"></td>
                    </tr>
                    <tr>
                        <td id="trEstablecimientoPRFC">Establecimiento</td><td id="lbl_establecimientoPRFC" class="txtLabel" colspan="3"></td>
                    </tr>
                </tbody>
            </table>
            <table>
                <tr>
                    <td></br></td>
                </tr>
                <tr>
                    <td class="tdCent" colspan="3">
                        <table id="tbRecFac_PRFC"></table>
                        <div id="ptbRecFac_PRFC"></div>
                    </td>
                </tr>
                <tr>
                    <td align="right" colspan="3" >
                        <label for="txtTotal_PRFC"><b>TOTAL (S/)</b></label>
                        <input  type="text" id="txtTotal_PRFC" name="txtTotal_PRFC" class="tdDer rstGOR_Mac" size="8" readonly>
                    </td>
                </tr>
<!--                <tr>
                    <td align="right" colspan="3" >
                        <label for="txtImporteEntregado_PRFC">IMPORTE ENTREGADO</label>
                        <input  type="text" id="txtImporteEntregado_PRFC" name="txtImporteEntregado_PRFC" class="tdDer rstGOR_Mac" size="8" onkeydown="return permiteOnkeyDown(event,'num');" >
                    </td>
                </tr>-->
<!--                <tr>                               
                    <td align="right" colspan="2" >
                        <label for="lblVueltoCalculado_PRFC">VUELTO CALCULADO</label></td>
                    <td class="tdCent w10 txtLabel fontVueltoRecibo" id="lblVueltoCalculado_PRFC">&nbsp;</td> 
                </tr>-->
                <security:authorize access="hasAuthority('PERFIL_REC_RECFACCHEPAG')">
                    <tr>
                        <td class="tdDer"  colspan="3">
                            <button id="btn_cancelarrecibo_PRFC" type="button" >PAGAR</button>
                        </td>
                    </tr>
                </security:authorize>
            </table>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaPagarPRFC_REC" ></div>  
<script type="text/javascript">
    inicia_rec_PagarReciboFacturacionCheque(${isCajeroCerrado},"${isUsuarioEsRecaudador}","${isCajaDiaAnteriorCerrada}",${listaBancos});  
</script> 