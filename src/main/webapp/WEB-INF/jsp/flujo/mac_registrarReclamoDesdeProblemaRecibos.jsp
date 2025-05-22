<%-- 
    Document   : mac_registrarProblemaDesdeReclamoRecibos
    Created on : 05/06/2013, 12:10:36 AM
    Author     : pk
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 
<div id="listaRecibos_RRDP_Mac" class="w100">
    <div >
        <table id="listaRecibosRRDP_Mac"></table>
        <div id="pListaRecibosRRDP_Mac"></div>
        <br/>
        <div class="tdDer lbinfo txtPeriodo" >
            Total:&nbsp;&nbsp;&nbsp;
            <label id="txtMontoAReclamarRRDP_Mac" class="txtPeriodo">0.00</label>
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        </div>
    </div>
    <br/>
    <table class="w100">
        <thead>
            <tr>
                <th class="w10"></th>
                <th class="w10"></th>
                <th class="w80"></th>
            </tr>
        </thead>
        <tbody>                                        
            <tr>
                <td></td>
                <td>Categor&iacute;a:</td>
                <td>
                    <label id="txtDescCategoriaRRDP_Mac" class="lbinfo">DOM</label>
                </td>
            </tr>
            <tr>
                <td></td>
                <td>Cant. recibos:</td>
                <td>
                    <label id="txtCantRecibosRRDP_Mac" class="lbinfo">0</label>
                </td>                                
            </tr>                            
        </tbody>
    </table>
</div>
