<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:choose>
    <c:when test="${SERV_RECCONAGUA eq tbServicio.numServicio}">
        <c:import url="sis_ingresoSolicitudServicioUnicoCompRecupero.jsp"></c:import>
    </c:when>
    <c:when test="${SERV_CONSAGUANOFACT eq tbServicio.numServicio}">
        <c:import url="sis_ingresoSolicitudServicioUnicoCompAguaNoFact.jsp"></c:import>
    </c:when>
</c:choose>     