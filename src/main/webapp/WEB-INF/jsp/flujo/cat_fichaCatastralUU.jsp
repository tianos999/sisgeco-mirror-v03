<%-- 
    Document   : cat_fichaCatastralUU
    Created on : 24/11/2017, 11:07:28 AM
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="listaUnidadesUso" value="${datosFicha.toSuministro.listUnidadesUso}"/>
<!DOCTYPE html>
<form >
    <div align="left"><strong>UNIDADES DE USO DEL SUMINISTRO</strong></div><hr/><br/>
    <table id="tblListUnidadesUsoRFCUU_Cat" class="w100" cellspacing="5">
        <thead>
            <tr>
                <th >numUnidadUso</th>
                <th >idCategoria</th>
                <th >categoria</th>
                <th >numHabitantes</th>
                <th >tipoUso</th>
                <th >piso</th>
                <th >puntosAgua</th>
                <th >complemento</th>
                <th >opcion</th>
                <th >nueva</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${listaUnidadesUso}" var="uu">
                <tr>
                    <td>${uu.numUnidadUso}</td>
                    <td>${uu.idCategoria}</td>
                    <td>${uu.descCategoria}</td>
                    <td>${uu.numHabitantes}</td>
                    <td></td>
                    <td></td>
                    <td></td>
                    <td></td>
                    <td><button onclick="quitarUnidadUsoRFCUU_Cat(${uu.numUnidadUso});return false;" class="btnEliminarUU_RFCUU_Cat"><img src="resources/resources/imagenes/delete_icon.png" width="16px" height="16px" /></button></td>
                    <td>false</td>
                </tr>
            </c:forEach>            
        </tbody>
    </table>
    <div id="pTblListUnidadesUsoRFCUU_Cat"></div><br/>
    <div class="w90" align="rigth" ><button type="button" id="btnAgregarNuevaUU_RFCUU_Cat" name="btnAgregarNuevaUU_RFCUU_Cat">AGREGAR UNIDAD USO</button></div>

    <div class="tdIzq"><span class="lbinfo">(*) Datos Obligatorios</span></div>        
</form>    
