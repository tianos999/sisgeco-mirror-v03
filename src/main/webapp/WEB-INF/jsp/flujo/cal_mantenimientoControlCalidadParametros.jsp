<%-- 
    Document   : cal_mantenimientoControlCalidadParametros
    Created on : 03/06/2016, 04:47:35 PM
    Author     : Luis Gabriel 
--%>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="utf-8"%>
<div id="divMantTablaControlCalidadParametros_Cal">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE PAR&Aacute;METROS DE CONTROL DE CALIDAD</p>

            <br />
            <table id="listaParametrosCC_Cal">
                <thead>
                    <tr>
                        <th>id</th>
                        <th>id_btn</th>
                        <th>descripcion</th>
                        <th>unidad</th>
                        <th>id_analisis</th>
                        <th>tipo_analisis</th>
                        <th>lmp</th>
                        <th>cod_sunass</th>
                        <th>cod_minsa</th>
                        <th>frec_defecto</th>
                        <th>desc_frec_defecto</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${listaParametrosCC}" var="parametro">
                        <tr>
                            <td>${parametro.codigoParametro}</td> 
                            <td>
                                <input type='button' class='btnTr' onclick="CargarAdministrarParametroCC_Cal('${parametro.codigoParametro}', '${parametro.descripcion}', '${parametro.unidad}', '${parametro.idAnalisis}', '${parametro.lmp}','${parametro.ecaA1}','${parametro.ecaA2}', '${parametro.codigoSunass}', '${parametro.codigoMinsa}','${parametro.frecuenciaDefecto}')" value='${parametro.codigoParametro}'>
                            </td>
                            <td>${parametro.descripcion}</td>
                            <td>${parametro.unidad}</td>                            
                            <td>${parametro.idAnalisis}</td>                            
                            <td>${parametro.idAnalisis}</td>                            
                            <td>${parametro.lmp}</td>                            
                            <td>${parametro.codigoSunass}</td>   
                            <td>${parametro.codigoMinsa}</td>   
                            <td>${parametro.frecuenciaDefecto}</td>                            
                            <td>${parametro.frecuenciaDefecto}</td>                            

                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <div id="plistaParametrosCC_Cal"></div>            
            <br/>
            <div>
                <button type="button" class="tdCent" id="btnNuevoParametroControlCalidad_Cal" name="btnNuevoParametroControlCalidad_Cal" >NUEVO PAR&Aacute;METRO</button>
            </div>            
        </div>
        <input type="hidden" name="idFlujoMantenimientoParametroControlCalidad_Cal" id="idFlujoMantenimientoParametroControlCalidad_Cal" value="${flowExecutionUrl}" />
    </div>
</div>
<script type="text/javascript">
    var listaTipoAnalisis = ${listaTipoAnalisis};
    var listaFrecuenciaDias = ${listaFrecuenciaDias};
    inicializar_cal_mantenimientoParametroControlCalidad();
    $(document).ready(function () {
//        $("#divMantTablaControlCalidadParametros_Cal").hide();
//        $("#divMantTablaControlCalidadParametros_Cal").show("scale", "slow");
        crearTablaParametrosCC_Cal("#listaParametrosCC_Cal", "#plistaParametrosCC_Cal");
        cargarTipoAnalisisFrecuenciasPCC_Cal();
    });

</script>
