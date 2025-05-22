<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8" %>

<div id="divMC_FAC">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">LISTA DE CATEGOR&Iacute;AS</p>            
            <hr />            
            <div class="mensaje" id="mensajeMC_Fac"><span class="lbinfo">ELIJA CATEGOR&Iacute;A O INGRESE UNA NUEVA CATEGOR&Iacute;A</span></div>
            <hr />
            <br>
            <div>
                <table id="listCategoriasMC_Fac">
                    <thead>
                        <tr>
                            <th>id</th>
                            <th>acc</th>
                            <th>desc</th>
                            <th>descClase</th>
                            <th>abrev</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${listaCategorias}" var="categoria">
                            <tr>                        
                                <td>
                                    ${categoria.id}<!--idCategoria por id-->
                                </td>
                                <td>
                                    <input type="button" id="btn_MC_FAC_${categoria.id}" class="btnTr" value="${categoria.id}" onclick="editarCategoriaMC_Fac(${categoria.id})">
                                </td>
                                <td>${categoria.descripcion}</td>
                                <td>${categoria.descClaseUnidUso}</td>
                                <td>${categoria.abreviatura}</td> 
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                <div id="plistCategoriasMC_Fac"></div>
                <br>
            </div>
            <div>
                <button type="button" align="center" id="btnNuevaCategoriaMC_Fac" name="btnNuevaCategoriaMC_Fac">NUEVA CATEGOR&Iacute;A</button>
            </div>
            <input type="hidden" name="idFlujoMC_Fac" id="idFlujoMC_Fac" value="${flowExecutionUrl}" />                                     
        </div>
    </div>
</div>

<script type="text/javascript">    
    $(document).ready(function() {
        inicia_fac_mantenimientoCategoria();
    });
</script>