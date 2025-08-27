<%@ page session="false"%>
<%@page import="java.math.BigDecimal"%>
<%@page import="java.text.DecimalFormat"%>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="fun" uri="/tlds/funciones" %> <%@ page import="java.text.SimpleDateFormat" %> 
<%!
    String r0 = "          ";
    String r1 = "              ";
    String r2 = "                    ";
    String rper = "";
    String rimp = "";
    String rrec = "";
    BigDecimal rimpt = null;
    DecimalFormat df = new DecimalFormat("#0.##");
%> <%
    df.setMaximumFractionDigits(2);
    df.setMinimumFractionDigits(2);
    df.setGroupingUsed(false);
%>
<!DOCTYPE html>
<html>
<pre>
             TICKET DE PAGO
             EPS SEDACUSCO  S.A.
            RUC: 20102762925
${fn:replace(toTicket.toTicketCabecera.direccionZonal,"<br>","")}
          <fmt:formatDate value="${toTicket.toTicketCabecera.fechaTransaccion}" pattern="dd/MM/yyyy hh:mm:ss a"></fmt:formatDate>               
TRANSACCION:${toTicket.toTicketCabecera.idCorrTicket}
CAJERO: ${toTicket.toTicketCabecera.nombreRecaudador}
CLIENTE: ${toTicket.toTicketCabecera.nombreCompletoCliente}
DIRECCION: ${toTicket.toTicketCabecera.direccionCliente}
SUMINISTRO: ${toTicket.toTicketCabecera.numInscripcion}
TIPO PAGO: ${toTicket.toTicketCabecera.descTipoPagoRecibo}
     DOCUMENTO      PERIODO       IMPORTE
<c:forEach items="${toTicket.listRecibosPagados}" var="recibo">
<c:set var="rper" value="${recibo.periodoRecibo}" />
<c:set var="rimp" value="${recibo.importeRecibo}" />
<c:set var="rrec" value="${recibo.codigoRecibo}" />
<%	
	rper = (String)pageContext.getAttribute("rper");
	rimpt = (BigDecimal)pageContext.getAttribute("rimp");
        rrec = (String)pageContext.getAttribute("rrec");
	if(rimpt==null) rimpt= new BigDecimal("0");
	rimpt.setScale(2, BigDecimal.ROUND_UP);
	rimp = df.format(rimpt);
	rper = r0.substring(0,r0.length()-rper.length()-1)+rper+r0;
	rper = rper.substring(0,r0.length());
        if(rrec.length() > 15)rper = rper.substring(1);
	rimp = r1.substring(0,r1.length()-rimp.length())+rimp;
	rimp = rimp.substring(0,r1.length());
	pageContext.setAttribute("rper", rper);
	pageContext.setAttribute("rimp", rimp);
%>
${recibo.codigoRecibo}${rper}${rimp}
</c:forEach>
<c:choose> 
<c:when test="${not empty toTicket.toTicketCabecera.montoRecaudado}"> <c:set var="mr" value="${toTicket.toTicketCabecera.montoRecaudado}" /> </c:when> 
<c:when test="${empty toTicket.toTicketCabecera.montoRecaudado}"> <c:set var="mr" value='<%= new BigDecimal("0.00") %>' /> </c:when> 
</c:choose> 
<c:choose> 
<c:when test="${not empty toTicket.toTicketCabecera.montoEntregado}"> <c:set var="me" value="${toTicket.toTicketCabecera.montoEntregado}" /> </c:when> 
<c:when test="${empty toTicket.toTicketCabecera.montoEntregado}"> <c:set var="me" value='<%= new BigDecimal("0.00") %>'  /> </c:when> 
</c:choose> 
<c:choose> 
<c:when test="${not empty toTicket.toTicketCabecera.montoVuelto}"> <c:set var="vu" value="${toTicket.toTicketCabecera.montoVuelto}" /> </c:when> 
<c:when test="${empty toTicket.toTicketCabecera.montoVuelto}"> <c:set var="vu" value='<%= new BigDecimal("0.00") %>'  /> </c:when> 
</c:choose>
<%!
	String mr = null;
	String me = null;
	String vu = null;
%>
<%	
	mr = df.format((BigDecimal)pageContext.getAttribute("mr"));
	me = df.format((BigDecimal)pageContext.getAttribute("me"));
	vu = df.format((BigDecimal)pageContext.getAttribute("vu"));

	mr = r2.substring(0,r2.length()-mr.length())+mr;
	mr = mr.substring(0,r2.length());
	pageContext.setAttribute("mr", mr);
	
	me = r2.substring(0,r2.length()-me.length())+me;
	me = me.substring(0,r2.length());
	pageContext.setAttribute("me", me);
	
	vu = r2.substring(0,r2.length()-vu.length())+vu;
	vu = vu.substring(0,r2.length());
	pageContext.setAttribute("vu", vu);
%>
TOTAL          S/ ${mr}
IMP. RECIBIDO  S/ ${me}
VUELTO         S/ ${vu}
     <c:if test="${toTicket.toTicketCabecera.estaProgramaCortes}">  **CLIENTE ESTA EN PROGRAMA DE CORTES**</c:if>
     <c:if test="${duplicado}">** ESTE TICKET ES UN DUPLICADO</c:if>
</pre>
</html>
