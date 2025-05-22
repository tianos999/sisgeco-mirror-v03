<%-- 
    Document   : cat_conexionesAgua
    Created on : 13/04/2018 09:51 AM
    Author     : Luis Gabriel 
--%>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="utf-8"%>
<div id="divMantTablaControlCalidadParametros_Cal">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONEXIONES DE AGUA</p>

            <br />
            <table id="listaConexionesAguaCA_Cat">
                <thead>
                    <tr>
                        <th>id</th>
                        <th>idDescProvincia</th>
                        <th>idProvincia</th>
                        <th>idDistrito</th>
                        <th>descProvincia</th>
                        <th>descDistrito</th>
                        <th>activas</th>
                        <th>inactivas</th>
                        <th>total</th>
                        <th>porcActivas</th>
                        <th>porcInactivas</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${listaConexionesAgua}" var="conAgua">
                        <tr>
                            <td>${conAgua.id}</td> 
                            <td><b>${conAgua.idProvincia} - ${conAgua.descProvincia}</b></td>
                            <td>${conAgua.idProvincia}</td>
                            <td>${conAgua.idDistrito}</td>                            
                            <td>${conAgua.descProvincia}</td>                            
                            <td>${conAgua.descDistrito}</td>                            
                            <td>${conAgua.activas}</td>                            
                            <td>${conAgua.inactivas}</td>   
                            <td>${conAgua.total}</td>   
                            <td>${conAgua.porcActivas}</td>   
                            <td>${conAgua.porcInactivas}</td>   
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <div id="plistaConexionesAguaCA_Cat"></div>            
            <br/>
            <div>
                <button type="button" class="tdCent" id="btnActualizarCA_Cat" name="btnActualizarCA_Cat" >Actualizar</button>
            </div>            
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_cat_conexionesAguaCA_Cat();
    $(document).ready(function () {
        crearTablaConexionesAguaCA_Cat("#listaConexionesAguaCA_Cat", "#plistaConexionesAguaCA_Cat");
        ponerValorPorcentaje();
    });

</script>
