<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_Mant_Tabla_Ciclo">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">LISTA DE CICLOS</p>
            <table class="w100" align="center" >
                <tr>
                    <td align="center">
                        <input type="hidden" name="id_flujo_Mant_Ciclo" id="id_flujo_Mant_Ciclo" value="${flowExecutionUrl}" />
                        <table class="w100 tdCent" id="tablaCicloMCi_Cat" >
                            <thead>
                                <tr>
                                    <th>id</th>
                                    <th>idCiclo</th>
                                    <th>descripcion</th>
                                    <th>lugar</th>
                                </tr>
                            </thead>
                            <tbody>
                            <c:forEach items="${listadoCiclo}" var="ciclo">
                                <tr>                        
                                    <td>
                                        ${ciclo.idCicloCompleto}
                                    </td>
                                    <td>
                                        <input type="button" id="btn_MCi_Cat_${ciclo.idCicloCompleto}" class="btnTr" value="${ciclo.idCicloCompleto}" onclick="cargarVentAdminCiclo(${ciclo.idCiclo},'${ciclo.descripcion}',${ciclo.idProvincia},${ciclo.idDistrito},${ciclo.vigente})" >
                                    </td>
                                    <td>${ciclo.descripcion}</td>
                                    <td>${ciclo.lugar}</td> 
                                </tr>
                            </c:forEach>
                            </tbody>
                        </table>
                        <div class="w100 tdIzq" id="ptablaCicloMCi_Cat"></div>
                    </td>
                </tr>
                <tr>
                    <td  class="w80 tdCent">
                        <button type="button" class="tdCent" id="btnNuevoCicloMCi_Cat" name="btnNuevoCicloMCi_Cat" >NUEVO CICLO </button>
                    </td>
                </tr>
            </table>
            <br/>
        </div>
    </div>
</div>

<script type="text/javascript">
    inicializar_cat_mantenimiento_ciclos(${usuarioProvincia},${usuarioDistrito});
    $(document).ready(function() {
        after_ready_cat_mantenimiento_ciclos();
    });
</script>