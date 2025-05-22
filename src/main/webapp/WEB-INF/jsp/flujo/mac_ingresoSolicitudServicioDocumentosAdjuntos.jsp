<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%--<jsp:useBean id="ot" scope="page" class="to.TO_ObjetoTipo"/>--%>
<div class="w100">
    <br/>
    <table class="w100" id="tablaDocAdjISS_Mac">
        <thead>   
            <tr>
                <th>idDato</th> 
                <th>obligatorio</th>
                <th>dobligatorio</th>
                <th>descripcionDato</th>
                <th>numero</th>
                <th>lugar</th>
                <th>fecha</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="ot" items="${listaDocumentosAdjuntos}">
                <tr>
                    <td>${ot.id}</td>
                    <td>1</td>                    
                    <td><strong>DOCUMENTOS OPCIONALES</strong></td>                    
                    <td>${ot.descripcion}</td>
                    <td></td>
                    <td></td>
                    <td></td>
                </tr>
            </c:forEach>
        </tbody>        
    </table>
    <div id="ptablaDocAdjISS_Mac"></div>
    <br/>
    <div class="w100 tdCent"><button type="button" id="btnDocAdjISS_Mac" name="btnDocAdjISS_Mac">ESTABLECER DOCUMENTOS OBLIGATORIOS</button></div>
</div>