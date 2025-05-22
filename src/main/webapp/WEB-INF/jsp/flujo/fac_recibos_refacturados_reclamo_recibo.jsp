<%-- 
    Document   : fac_recibos_refacturados_reclamo_recibo
    Created on : 17/05/2013, 09:15:09 AM
    Author     : jacosta
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 
<div class="w100 listaRecibos_ReFacRe_fac">
    <table class="w100">
        <thead>
            <tr>
                <th class="w100"></th>                
            </tr>
        </thead>
        <tbody>
            <tr>
                <td>
                    <div >
                        <table id="listReFacRe_fac"></table>
                        <div id="pListReFacRe_fac"></div>                        
                    </div>
                </td>
            </tr>            
        </tbody>
    </table>
</div>