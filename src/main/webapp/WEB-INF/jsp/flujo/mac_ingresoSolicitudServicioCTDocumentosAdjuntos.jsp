<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div class="w100">
    <table class="w100" id="tablaDocAdjISSCT_Mac">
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
    <br/>
    <div id="ptablaDocAdjISSCT_Mac" ></div>
    <div class="w100 tdDer"><button type="button" id="btnDocAdjISSCT_Mac" name="btnDocAdjISSCT_Mac">ESTABLECER DOCUMENTOS OBLIGATORIOS</button></div>
</div>