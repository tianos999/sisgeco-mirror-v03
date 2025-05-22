<%-- 
    Document   : impresionTicket
    Created on : 30/01/2024, 05:20:18 PM
    Author     : pk
--%>

<%@page import="javax.print.DocPrintJob"%>
<%@page import="javax.print.attribute.AttributeSet"%>
<%@page import="javax.print.PrintServiceLookup"%>
<%@page import="javax.print.attribute.standard.JobName"%>
<%@page import="javax.print.attribute.PrintRequestAttributeSet"%>
<%@page import="java.util.Locale"%>
<%@page import="javax.print.attribute.HashPrintRequestAttributeSet"%>
<%@page import="java.util.concurrent.atomic.AtomicReference"%>
<%@page import="javax.print.attribute.DocAttributeSet"%>
<%@page import="javax.print.DocFlavor"%>
<%@page import="javax.print.PrintService"%>
<%@page import="javax.print.SimpleDoc"%>
<%@page session="false"%>
<%@page import="java.math.BigDecimal"%>
<%@page import="java.text.DecimalFormat"%>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="fun" uri="/tlds/funciones" %> <%@ page import="java.text.SimpleDateFormat" %> 
<c:set var="cadena" value="${cadena}" />
<c:set var="impresoras" value="" />
<c:set var="test" value="" />

<%!
    String rpta;
    SimpleDoc doc;
    PrintService ps = null;
    String ticket = "";
    String impresoras = "";

%>

<%
    ticket = (String)pageContext.getAttribute("cadena");
    AtomicReference<DocFlavor> docFlavor = new AtomicReference(DocFlavor.BYTE_ARRAY.AUTOSENSE);
    AtomicReference<DocAttributeSet> docAttr = new AtomicReference((Object)null);
    AtomicReference<PrintRequestAttributeSet> reqAttr = new AtomicReference(new HashPrintRequestAttributeSet());
    AtomicReference<String> jobName = new AtomicReference("ticket");            
    doc = new SimpleDoc(ticket.getBytes(), (DocFlavor)docFlavor.get(), (DocAttributeSet)docAttr.get());
    ((PrintRequestAttributeSet)reqAttr.get()).add(new JobName((String)jobName.get(), Locale.getDefault()));        
    PrintService[] arrayPrinters = PrintServiceLookup.lookupPrintServices((DocFlavor)null, (AttributeSet)null);           
    for(int i = 0; i < arrayPrinters.length; ++i) {
       PrintService printService = arrayPrinters[i];
       impresoras = impresoras + printService.getName().trim().toLowerCase() + ", ";       
       if ("sisgecoimp".equals(printService.getName().trim().toLowerCase())) {
          ps = printService;
          break;
       }
    }    
    if (ps == null) pageContext.setAttribute("impresoras", "NO HAY IMPRESORA SISGECOIMP. IMPRESORAS " + impresoras);
    else pageContext.setAttribute("impresoras", impresoras);
    impresoras = "";
    DocPrintJob pj = ps.createPrintJob();
    pj.print(doc, (PrintRequestAttributeSet)reqAttr.get());
%>

<%= new java.util.Date() %>
<br>
TICKET:
<br>
<br>
${cadena}
<br>
<br>
IMPRESORAS:
<br>
${impresoras}

<script type="text/javascript">
    console.log("impresionTicket.jsp 5");    
    console.log("impresoras: " + '${impresoras}');
</script>

