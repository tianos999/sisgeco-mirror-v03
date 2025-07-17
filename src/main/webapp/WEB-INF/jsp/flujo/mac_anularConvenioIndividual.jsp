<%-- 
    Document   : mac_consultarConvenio
    Created on : 2012, 03:57:58 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divPadreACI_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">     
                ANULAR CONVENIO INDIVIDUAL
            </p>        
            <div class="tdCent h30px">
                N&deg; CONVENIO
                <input id="txtNumConvenioACI_Mac" name="txtNumConvenioACI_Mac" title="N&ordm; CONVENIO" size="20" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="9" />

                <button type="button" id="btnBuscarACI_Mac" name="btnBuscarACI_Mac"  title="BUSQUE CONVENIO POR N&Uacute;MERO DE CONVENIO">CONSULTAR CONVENIO</button>
            </div>
            <hr/>        
            <div id="mensajeACI_Mac" class="mensaje">
                <span class="lbinfo">INGRESE N&Uacute;MERO DE CONVENIO </span>
            </div>            
            <hr/> 
            <div id="divDatosACI_Mac">
                <c:import url="mac_cabeceraConvenio.jsp">
                    <c:param name="sufijo" value="ACI_Mac"/>
                </c:import> 
            </div>
            <br/>            
            <div>
                <table id="listACI_Mac"></table>
                <div id="pListACI_Mac"></div>
            </div>
            <br>
            <div>
                <table  class="w60">
                    <thead>
                        <tr>
                            <th class="w50"></th>
                            <th class="w50"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="lbinfo">
                                <strong>
                                    TOTAL&nbsp;:&nbsp;&nbsp;&nbsp;S/
                                </strong>
                                <input type="text" id="txtTotalACI_Mac" value="" class="tdDer" size="12" readonly>
                            </td>
                            <td class="lbinfo">
                                <strong>
                                    SALDO PENDIENTE&nbsp;:&nbsp;&nbsp;&nbsp;S/
                                </strong>
                                <input type="text" id="txtSaldoPendienteACI_Mac" value="" class="tdDer" size="12" readonly>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>            
            <button id="btnRecargarACI_Mac" >NUEVA CONSULTA</button>
            &nbsp;&nbsp;&nbsp;&nbsp;
            <button id="btnCerrarACI_Mac" >CERRAR</button>
            <input type="hidden" id="idFlujoACI_Mac" value="${flowExecutionUrl}">
            <br>             
                <security:authorize access="hasAuthority('PERFIL_MAC_ANUCONIND')">
                    <div align="left" style=" margin-left:50px" >
                        <button id="btnAnularACI_Mac" >ANULAR</button>         
                    </div>                                        
                </security:authorize> 
     

        </div>
    </div>
</div>
<div id="dialog-AnularACI_Mac" class="tdCent"></div>
<div id="dialog-CerrarACI_Mac" ></div>
<script type="text/javascript">
    inicializar_mac_anularConvenioIndividual();        
   
</script>