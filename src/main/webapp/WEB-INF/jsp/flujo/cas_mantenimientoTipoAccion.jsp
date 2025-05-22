<%-- 
    Document   : cas_mantenimientoTipoAccion
    Created on : 26/05/2014, 08:46:03 AM
    Author     : jacostap
--%>

<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_Mant_Tabla_TipoAccion">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">LISTA TIPO ACCI&Oacute;N</p>
            <table width="100%" align="center">
                <tr>
                    <td align="center">
                        <input type="hidden" name="id_flujo_Mant_TipoAccion" id="id_flujo_Mant_TipoAccion" value="${flowExecutionUrl}" />
                        <table width="100%" id="tablaCicloTipoAccion_Cas" >
                            <thead>
                                <tr>
                                    <th>id</th>
                                    <th>idTipoAccion</th>
                                    <th>descAccion</th>
                                    <th>costoTipoAccion</th>
                                    <th>descCategoriaAccion</th>
                                    <th>reqSuministro</th>
                                    <th>flagVigente</th>
                                </tr>
                            </thead>
                            <tbody>
                            <c:forEach items="${listadoTipoAccion}" var="tipoAccion">
                                <tr>                        
                                    <td>
                                        ${tipoAccion.idTipoAccion}
                                    </td>
                                    <td>
                                        <input type="button" id="btn_AC_Cat_${tipoAccion.idTipoAccion}" class="btnTr" value="${tipoAccion.idTipoAccion}"  >
                                    </td>
                                    <td>${tipoAccion.descAccion}</td>
                                    <td>${tipoAccion.costoTipoAccion}</td>
                                    <td>${tipoAccion.descCategoriaAccion}</td>
                                    <td>                                        
                                        <c:if test="${tipoAccion.reqSuministro}" >SI</c:if><c:if test="${not tipoAccion.reqSuministro}">NO</c:if>
                                    </td>
                                    <td>                                        
                                        <c:if test="${tipoAccion.flagVigente}" >SI</c:if><c:if test="${not tipoAccion.flagVigente}">NO</c:if>
                                    </td>
                                </tr>
                            </c:forEach>
                            </tbody>
                        </table>
                        <div style="width:100%;" id="ptablaCicloTipoAccion_Cas" align="left"></div>
                        <br/>   
                        <div align="center" width="80%" >
                            <button type="button" id="btnNuevoMTA_Cas" name="btnNuevoMTA_Cas" title="NUEVO" >NUEVO</button>                
                        </div>
                    </td>

                </tr>                
            </table>
            <br/>
        </div>
    </div>
</div>

<script type="text/javascript">
    inicializar_cas_mantenimientoTipoAccion();
    $(document).ready(function() {        
        after_ready_cas_mantenimientoTipoAccion("#tablaCicloTipoAccion_Cas","#ptablaCicloTipoAccion_Cas");
    });
    
</script>
