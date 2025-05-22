<%@page contentType="text/html" pageEncoding="UTF-8"%>
<jsp:useBean id="tbServicio" scope="request" class="comercial.entity.TbServicio"></jsp:useBean>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="/tlds/funciones" prefix="fun"%>
<!DOCTYPE html> 
<table class="w100 tdCent">
    <thead>
        <tr>
            <th class="w65"></th>
            <th class="w35"></th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <td colspan="2">
                SERVICIO&nbsp;
                <input id="txtIdServicio${sufijo}" name="txtIdServicio${sufijo}" size="10" class="textUpper" disabled="" readonly="" value="${tbServicio.numServicio}"/>
                <input id="txtDescServicio${sufijo}" name="txtDescServicio${sufijo}" size="48" class="textUpper"  disabled="" readonly="" value="${tbServicio.descripcion}"/>
                &nbsp;&nbsp;
                CANTIDAD
                &nbsp;
                <input id="txtCantServicio${sufijo}" name="txtCantServicio${sufijo}" size="3" class="textUpper tdCent" value="1" disabled="" readonly=""/>
                &nbsp;
            </td>
        </tr>
        <tr>
            <td><br /></td>
        </tr>
        <tr>
            <td colspan="2">
                <table id='listServicios${sufijo}' class='w100'>
                    <thead>
                        <tr>
                            <th>id</th>
                            <th>descripcion</th>
                            <th>descTipoCliente</th>
                            <th>tiempo</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>                        
                            <td>${tbServicio.numServicio}</td>
                            <td>${tbServicio.descripcion}</td>
                            <td>${fun:getTipoCliente(tbServicio.idTipoClienteT).descripcion}</td>
                            <td>${tbServicio.tiempoAtencion}</td>
                        </tr>
                    </tbody>
                </table>                
            </td>
        </tr>
        <tr>
            <td><br /></td>
        </tr>        
        <tr>
            <td class="tdTop">
                <table id='listActividades${sufijo}' class='w100'>
                    <thead>
                        <tr>
                            <th>id</th>
                            <th>descripcion</th>
                            <th>precio</th>
                            <th>cantidad</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${listaActividades}" var="actividad">
                            <tr>                        
                                <td>${actividad.numServicio}</td>
                                <td>${actividad.descripcion}</td>
                                <td>${actividad.precio}</td>
                                <td>
                                    <c:set var="max" value="1"></c:set>
                                    <c:set var="cantidad" value="${actividad.flagPago and actividad.flagEspecificarCantidad}"></c:set>
                                    <c:if test="${cantidad}">                                        
                                        <c:set var="max" value="9999"></c:set>
                                    </c:if>
                                    <input type="number" max="${max}" min="0" id="txtCantCol${sufijo}${actividad.numServicio}" class="tdCent" maxlength="4"  value="0" style="width: 40px" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                    <c:if test="${cantidad}">                                        
                                        <spam class="lbinfo">&#9650;</spam>
                                    </c:if>
                                </td>                                
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </td>            
            <td class="tdTop" style="padding-left: 15px">
                <table class="w100" align="right">
                    <thead>
                        <tr><th class="w45"></th><th class="w55"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>IMPORTE (S/)</td>
                            <td class="tdCent"><input  type="text" id="txtImporte${sufijo}" name="txtImporte${sufijo}" class="w70 tdDer" disabled="" readonly value="0.00"></td>
                        </tr>
                        <tr>
                            <td>IGV (${igv})(S/)</td>
                            <td class="tdCent"><input  type="text" id="txtIGV${sufijo}" name="txtIGV${sufijo}" class="w70 tdDer" disabled="" readonly value="0.00"></td>
                        </tr>
                        <tr>
                            <td>REDONDEO (S/)</td>
                            <td class="tdCent">(&nbsp;<input  type="text" id="txtRedondeo${sufijo}" name="txtRedondeo${sufijo}" class="w70 tdDer" disabled="" readonly value="0.00">&nbsp;)</td>
                        </tr>
                        <tr>
                            <td>TOTAL (S/)</td>
                            <td class="tdCent"><input  type="text" id="txtTotal${sufijo}" name="txtTotal${sufijo}" class="w70 tdDer" disabled="" readonly value="0.00"></td>
                        </tr>
                    </tbody>
                </table>
            </td>
        </tr>
    </tbody>
</table>