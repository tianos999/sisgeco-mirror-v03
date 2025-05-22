<%-- 
    Document   : fac_recibos_refacturados_a_generar_nota
    Created on : 22/05/2013, 04:04:11 PM
    Author     : jacosta
--%>
<!-- JSO SE CARGARÃ DIRECTAMENTE EN LA PÃGINA PRINCIPAL, NO SE USARÃ-->
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 
<div class="w100 listaRecibos_GeNotaReFacRe_fac">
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
                        <table id="listGeNotaReFacRe_fac"></table>
                        <div id="pListGeNotaReFacRe_fac"></div>                        
                    </div>
                </td>
            </tr>            
        </tbody>
    </table>
</div>
