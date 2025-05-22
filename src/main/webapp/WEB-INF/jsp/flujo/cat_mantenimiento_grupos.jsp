<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_Mant_Tabla_Grupo">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">LISTA DE GRUPOS</p>
            <table width="100%" align="center">
                <tr>
                    <td align="center">
                        <input type="hidden" name="id_flujo_Mant_Grupo" id="id_flujo_Mant_Grupo" value="${flowExecutionUrl}" />
                        <div id="tablaGrupoMT_Cat" class="w100">
                            <table width="100%" id="listGrupoMT_Cat" >
                                <thead>
                                    <tr>
                                        <th>id</th>
                                        <th>idGrupo</th>
                                        <th>descripcion</th>
                                        <th>flagHabilitado</th>
                                    </tr>
                                </thead>
                                <tbody>
                                <c:forEach items="${listadoGrupo}" var="grupo">
                                    <tr>                        
                                        <td>
                                            ${grupo.numGrupo}
                                        </td>
                                        <td>
                                            <input type="button" id="btn_AC_Cat_${grupo.numGrupo}" class="btnTr" value="${grupo.numGrupo}" onclick="cargarVentAdminGrupo(${grupo.numGrupo},'${grupo.descripcion}','','',${grupo.flagHabilitado})" >
                                        </td>
                                        <td>${grupo.descripcion}</td>
                                        <td>${grupo.flagHabilitado==true?"SI":"NO"}</td>
                                    </tr>
                                </c:forEach>
                                </tbody>
                            </table>
                            <div id='plistGrupoMT_Cat'></div>
                        </div>                        
                    </td>
                </tr>
                <tr>
                    <td width="80%" align="center">
                        <button type="button" align="center" id="btnNuevoGrupo" name="btnNuevoGrupo">NUEVO GRUPO</button></td>
                </tr>
            </table>
            <br/>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_cat_mantenimiento_grupos();
    $(document).ready(function() {
        after_ready_cat_mantenimiento_grupos();
    });
</script>



