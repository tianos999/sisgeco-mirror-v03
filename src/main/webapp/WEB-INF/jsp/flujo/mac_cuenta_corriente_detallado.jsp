<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:if test="${not empty detalle}">
    <div>
        <table style="width: 100%;" cellspacing="3">
            <thead>
                <tr>
                    <th class="w10"></th><th class="w15"></th><th class="w15"></th>
                    <th class="w15"></th><th class="w15"></th>
                    <th class="w15"></th><th class="w15"></th>
                </tr>
            </thead>
<!--            <tr style="font-weight: bold;text-transform: uppercase;text-align: center;">
                <td width="10%">Ticket</td>
                <td width="10%">Fecha</td>
                <td width="20%">Oficina</td>
                <td width="30%">Recaudador</td>
                <td width="15%">T Pago</td>
                <td width="15%">Banco</td>                
            </tr>-->
            <tbody>
                <tr><td colspan="7"><hr/></td></tr>
                <c:forEach items="${detalle}" var="d" >
                    <tr>
                        <td rowspan="4" class="lblBold tdCent bordeTabla">TICKET ${d.ticket}</td><td>Fecha</td><td class="lblBold">${d.fecha}</td><td>Monto Ticket</td><td class="lblBold">${d.montoticket}</td><td>Ticket Dep&oacute;sito</td><td class="lblBold">${d.ticketdeposito}</td>
                    </tr>                                    
                    <tr>
                        <td>Recaudador</td><td colspan="3" class="lblBold">${d.codigorecaudador} - ${d.nombrerecaudador}</td><td>Medio Pago</td><td colspan="2" class="lblBold">${d.mediopago}</td>
                    </tr>
                    <tr>
                        <td>Oficina</td><td colspan="3" class="lblBold">${d.oficinarecauda}</td><td>Tipo Pago</td><td colspan="2" class="lblBold">${d.tipopago}</td>
                    </tr>                    
                    <tr>
                        <c:if test="${d.idtipopago eq 2}">
                            <td>Cheque</td><td class="lblBold">${d.codigocheque}</td>
                            <td>Banco</td><td class="lblBold" colspan="5">${d.banco}</td>
                        </c:if>                        
                        <c:if test="${d.idtipopago eq 4}">
                            <td>Cod. Transf.</td><td class="lblBold">${d.codigocheque}</td>
                            <td>Banco</td><td class="lblBold">${d.banco}</td>
                            <td>N&deg; Operación</td><td class="lblBold">${d.numoperacion}</td>
                        </c:if>                        
                        <c:if test="${d.idtipopago eq 13 or d.idtipopago eq 14}">
                            <td>N&deg; Operac POS</td><td class="lblBold" colspan="5">${d.numoperacionpos}</td>
                        </c:if>                        
                    </tr>
                    <tr><td colspan="7"><hr/></td></tr>
                    <tr><td colspan="7"></td></tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</c:if>
<c:if test="${empty detalle}">
    <div style="text-align: center;">
        <b>NO EXISTEN PAGOS REGISTRADOS EN EL SISTEMA " SISGECO "</b>
    </div>
</c:if>