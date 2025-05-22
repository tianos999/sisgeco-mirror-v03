<%-- 
    Document   : mac_consultarConvenio
    Created on : 2012, 03:57:58 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divPadreCCS_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">
               
                    consultar Convenio                    
                
            </p>        
            <div class="tdCent h30px">
                N&deg; CONVENIO
                <input id="txtNumConvenioCCS_Mac" name="txtNumConvenioCCS_Mac" title="N&ordm; CONVENIO" size="40" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>

                <button type="button" id="btnBuscarCCS_Mac" name="btnBuscarCCS_Mac"  title="BUSQUE CONVENIO POR N&Uacute;MERO DE CONVENIO">CONSULTAR CONVENIO</button>
            </div>
            <hr/>        
            <div id="mensajeCCS_Mac" class="mensaje">
                <span class="lbinfo">INGRESE N&Uacute;MERO DE CONVENIO </span>
            </div>            
            <hr/> 
            <div id="divDatosCCS_Mac">
                <c:import url="mac_cabeceraConvenio.jsp">
                    <c:param name="sufijo" value="CCS_Mac"/>
                </c:import>                           
            </div>
            <div>
                <table  class="w80">
                    <thead>
                        <tr>
                            <th class="w40"></th>
                            <th class="w60"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="lbinfo tdDer">
                                <strong>
                                    TOTAL&nbsp;:&nbsp;&nbsp;&nbsp;S/
                                </strong>
                                <input type="text" id="txtTotalCCS_Mac" value="" class="tdDer" size="12" readonly>&nbsp;&nbsp;&nbsp;
                            </td>
                            <td class="lbinfo tdIzq">
                                <strong>
                                    SALDO PENDIENTE&nbsp;:&nbsp;&nbsp;&nbsp;S/
                                </strong>
                                <input type="text" id="txtSaldoPendienteCCS_Mac" value="" class="tdDer" size="12" readonly>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div>
                <table id="listCCS_Mac"></table>
                <div id="pListCCS_Mac"></div>
            </div>
            <br/>
            <div id="divListaRecibosCCS_Mac">
                <table id="listRecibosCCS_Mac"></table>
                <div id="pListRecibosCCS_Mac"></div>
                <br/>
            </div>
            <button id="btnRecargarCCS_Mac" >NUEVA CONSULTA</button>
            &nbsp;&nbsp;&nbsp;&nbsp;
            <button id="btnCerrarCCS_Mac" >CERRAR</button>
            <input type="hidden" id="idFlujoCCS_Mac" value="${flowExecutionUrl}">
        </div>
    </div>
</div>

<div id="dialog-CerrarCCS_Mac" ></div>
<script type="text/javascript">
    inicializar_mac_consultarConvenio();        
   
</script>