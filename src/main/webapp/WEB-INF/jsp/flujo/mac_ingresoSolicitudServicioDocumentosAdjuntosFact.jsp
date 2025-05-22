<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%--<jsp:useBean id="ot" scope="page" class="to.TO_ObjetoTipo"/>--%>
<div class="w100">
    <br/>
    <div>
        <label class="tdIzq">Los documentos con Id 1,3,4,50 acreditan la propiedad del predio y solo basta con seleccionar uno para el registro de factibilidad</label>
        <br/>
    </div>
    <table class="w100" id="tablaDocAdjISSF_Mac">
        <thead>   
            <tr>
                <th>flagSeleccionado</th>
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
                    
                    <td>0</td>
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
    <div id="ptablaDocAdjISSF_Mac"></div>
    <br/>
    <div class="w100 tdCent"><button type="button" id="btnDocAdjISSF_Mac" name="btnDocAdjISSF_Mac">ESTABLECER DOCUMENTOS OBLIGATORIOS</button></div>
</div>