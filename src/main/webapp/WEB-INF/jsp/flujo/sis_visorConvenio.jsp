<%-- 
    Document   : sis_visorConvenio
    Created on : 22/02/2018, 09:44:53 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<div class="ui-corner-all">
    <div id="mensajeVCONVENIO_SIS" class="mensaje"></div>
    <div id="divDatosVCONVENIO_SIS">
        <c:import url="mac_cabeceraConvenio.jsp">
            <c:param name="sufijo" value="VCONVENIO_SIS"/>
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
                        <input type="text" id="txtTotalVCONVENIO_SIS" value="" class="tdDer" size="12" readonly>&nbsp;&nbsp;&nbsp;
                    </td>
                    <td class="lbinfo tdIzq">
                        <strong>
                            SALDO PENDIENTE&nbsp;:&nbsp;&nbsp;&nbsp;S/
                        </strong>
                        <input type="text" id="txtSaldoPendienteVCONVENIO_SIS" value="" class="tdDer" size="12" readonly>
                    </td>
                </tr>
            </tbody>
        </table>
    </div>
    <br/>
    <div>
        <table id="listVCONVENIO_SIS"></table>
        <div id="pListVCONVENIO_SIS"></div>
    </div>
    <br/>
    <div id="divListaRecibosVCONVENIO_SIS">
        <table id="listRecibosVCONVENIO_SIS"></table>
        <div id="pListRecibosVCONVENIO_SIS"></div>
        <br/>
    </div>
    <input id="txtHNumConvenioVCONVENIO_SIS" type="hidden">
    <input id="txtHIdAnexoVCONVENIO_SIS" type="hidden">
    <input id="txtHNumInscripcionVCONVENIO_SIS" type="hidden">
</div>
<script type="text/javascript">
    inicializar_sis_visorConvenio();        
   
</script>