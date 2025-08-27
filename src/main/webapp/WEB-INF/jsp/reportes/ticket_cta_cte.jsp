<%-- 
    Document   : ticket_cta_cte
    Created on : 03/07/2015, 11:22:19 AM
    Author     : cmop
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<jsp:useBean id="now"  scope="page" class="java.util.Date"/>
<pre>
        CUENTA CORRIENTE CLIENTE
             EPS SEDACUSCO  S.A.
            RUC: 20102762925
<fmt:formatDate value="${now}" pattern="dd/MM/yyyy"></fmt:formatDate> <fmt:formatDate value="${now}" pattern="hh:mm:ss a"></fmt:formatDate>
=======================================
===========Datos del Cliente===========
N° Inscripcion : ${p_numero_inscripcion}
Codigo Cliente: ${p_id_cliente}
Nombre Cliente: ${p_nombre_cliente}
Cod Catastral: ${p_codigo_catastral}
=======================================
=============Detalle Deuda=============
PENSIONES  : ${p_n_pensiones}
NOTAS      : ${p_n_notas}
CUOTAS FAC : ${p_n_cuotas_facturadas}
PENSIONES  : ${p_n_notas_cobranza}
=======================================
============Detalle Convenios==========
CONEX NUEVA: ${p_c_conexion}
DEUDA      : ${p_c_deuda}
=======================================
============Cargos Pendientes==========
CARGOS PEND: ${p_cargos_facturar}
=======================================
============Detalle Especiales=========
RECLAMO    : ${p_nn_reclamo}
JUDICIALES : ${p_nn_judiciales}
=======================================
===========Detalle Saneamiento=========
SANEAMIENTO: ${p_s_saneamiento}
=======================================
</pre>
