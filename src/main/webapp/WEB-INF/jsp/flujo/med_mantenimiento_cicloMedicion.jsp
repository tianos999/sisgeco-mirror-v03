<%-- 
    Document   : med_mantenimiento_cicloMedicion
    Created on : 02/09/2011, 04:31:08 PM
    Author     : jacosta
--%>

<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_Mant_Tabla_CicloMedi">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Lista de CICLO Medici&oacute;n</p>
            <table width="100%" align="center">
                <tr>
                    <td align="center">
                        <input type="hidden" name="id_flujo_Mant_CicloMedi" id="id_flujo_Mant_CicloMedi" value="${flowExecutionUrl}" />
                        <table width="100%" id="tablaCicloMedi" >
                            <thead>
                                <tr>
                                    <th>id</th>
                                    <th>idCicloMedi</th>
                                    <th>period</th>
                                    <th>descrip</th>
                                    <th>lugar</th>
                                    <th>numCrit</th>
                                    <th>numCriticasLeva</th>
                                    <th>numAtip</th>
                                    <th>numAtipicasLeva</th>
                                    <th>flagCie</th>
                                </tr>
                            </thead>
                            <tbody>
                            <c:forEach items="${listadoCicloMedi}" var="cicloMedicion">
                                <tr>                        
                                    <td>
                                        ${cicloMedicion.idCicloMediCompleto}
                                    </td>
                                    <td>
                                        <input type="button" id="btn_AC_Cat_${cicloMedicion.idCiclo}" class="btnTr" value="${cicloMedicion.idCicloMediCompleto}"  >
                                    </td>
                                    <td>${cicloMedicion.periodo}</td>
                                    <td>${cicloMedicion.descripcion}</td>
                                    <td>${cicloMedicion.lugar}</td> 
                                    <td>${cicloMedicion.numCriticas}</td> 
                                    <td>${cicloMedicion.numCriticasLevantadas}</td> 
                                    <td>${cicloMedicion.numAtipicas}</td> 
                                    <td>${cicloMedicion.numAtipicasLevantadas}</td> 
                                    <td>                                        
                                        <c:if test="${cicloMedicion.flagCierre}" >SI</c:if><c:if test="${not cicloMedicion.flagCierre}">NO</c:if>
                                    </td> 
                                </tr>
                            </c:forEach>
                            </tbody>
                        </table>
                        <div style="width:100%;" id="ptablaCicloMedi" align="left"></div>
                        <!--<table width="100%" id="tablaCicloMedi" ></table>
                        <div style="width:100%;" id="ptablaCicloMedi" align="left"></div>
                        -->
                    </td>

                </tr>                
            </table>
            <br/>
        </div>
    </div>
</div>

<script type="text/javascript">
    $(document).ready(function() {        
        after_ready_med_mantenimiento_cicloMedicion("#tablaCicloMedi","#ptablaCicloMedi");
    });
    
</script>
