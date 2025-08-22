<%@ page session="false"%>
<%-- 
    Document   : ticket_print
    Created on : 29/08/2014, 04:00:18 PM
    Author     : cpulachev
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="fun" uri="/tlds/funciones" %>
<%@page import="java.text.SimpleDateFormat"%>
<jsp:useBean id="now" class="java.util.Date"/>
<pre>
EPS SEDACUSCO S.A.       RUC: 20102762925
      ${fn:replace(tbRecaudacionDiariaTicket.direccionZonal,"<br>","")}
      TICKET DE COBRANZA
      
Transaccion: ${tbRecaudacionDiariaTicket.idCorrTicket}
Cajero     : ${tbRecaudacionDiariaTicket.nombreRecaudador}
<fmt:formatDate value="${now}" pattern="dd/MM/yyyy"></fmt:formatDate>     <fmt:formatDate value="${now}" pattern="hh:mm:ss a"></fmt:formatDate>

Cliente    : ${tbRecaudacionDiariaTicket.nombreCompletoCliente}
Direccion  : ${tbRecaudacionDiariaTicket.direccionCliente}
Suministro : ${tbRecaudacionDiariaTicket.numInscripcion}

Documento      Periodo     Importe
${tbRecaudacionDiariaTicket.documentoSerie}-${tbRecaudacionDiariaTicket.documentoCodigo}-${tbRecaudacionDiariaTicket.documentoVerificacion}  ${tbRecaudacionDiariaTicket.periodoRecibo}  S/ ${tbRecaudacionDiariaTicket.montoRecaudado}
               Total   S/ ${tbRecaudacionDiariaTicket.montoRecaudado}
</pre>