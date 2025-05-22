<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<div id="div_Det_Tabla_Modelo">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">LISTA DE MODELO</p>
            <table width="60%" align="center" cellspacing="5">
                <input type="hidden" name="id_flujo_MMod" id="id_flujo_MMod" value="${flowExecutionUrl}" />
                <tr>
                    <td align="center">
                        SELECCIONE MARCA :
                        <form:select path="listaMarca" class="cmbNADM" id="cmbMarca_Mod" name="cmbMarca_Mod">
                            <form:option value="-1" label=""></form:option>
                            <c:forEach items="${listaMarca}" var="tbmarca">
                                <form:option value="${tbmarca.idMarca}" label="${tbmarca.idMarca}-${tbmarca.descripcion}"></form:option>
                            </c:forEach>
                        </form:select>
                    </td></tr>
                <tr>
                    <td align="center">
                        <div id="div_Tab_mod">
                            <table width="100%" id="tablaModelo" ></table>
                            <div style="width:100%;" id="ptablaModelo" align="left"></div>
                        </div>
                    </td>
                </tr>
                <tr><td align="center">
                        <button type="button" id="btnNuevaModeloMM" name="btnNuevaModeloMM" >NUEVO MODELO</button>
                    </td></tr>
            </table>
            <br/>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicia_cmed_mantenimientoModelo('${idMarca}');
</script>