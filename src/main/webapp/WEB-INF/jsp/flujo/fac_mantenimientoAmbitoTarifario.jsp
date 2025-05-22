
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="divMAT_Fac">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">LISTA DE &Aacute;MBITOS TARIFARIOS</p>            
            <hr />            
            <div id="mensajeMAT_Fac" class="mensaje "><span class='lbinfo2'> SE OBTUVIERON 
                    <c:out default="0" value="${ambitosTarifarios.size()}"></c:out>
                    &Aacute;MBITO(S) TARIFARIO(S)</span>
            </div>                
            <hr />
            <br>
            <table id="listAmbitoTarifaMAT_Fac">
                <thead>
                    <tr>
                        <th>id</th>
                        <th>acc</th>
                        <th>carfijo</th>
                        <th>desc</th>                        
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${ambitosTarifarios}" var="ambitoTarifario">
                        <tr>
                            <td>${ambitoTarifario.idAmbitoTarifario}</td>
                            <td>
                                <input type='button' class='btnTr' id='btnIdATMAT_Fac_${ambitoTarifario.idAmbitoTarifario}' onclick='cargaAmbitoTarifarioMAT_Fac(${ambitoTarifario.idAmbitoTarifario})' value='${ambitoTarifario.idAmbitoTarifario}'>                            
                            </td>
                            <td>${ambitoTarifario.cargoFijo}</td>
                            <td>${ambitoTarifario.descripcion}</td>                        
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <div id="plistAmbitoTarifaMAT_Fac"></div>          
            <br>
            <div>
                <button type="button" id="btnNuevoMAT_Fac" name="btnNuevoMAT_Fac">NUEVO &Aacute;MBITO TARIFARIO</button>
            </div>
            <input type="hidden" name="idFlujoMAT_Fac" id="idFlujoMAT_Fac" value="${flowExecutionUrl}" />                                     
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_fac_mantenimientoAmbitoTarifario();
    $(document).ready(function(){
        after_ready_fac_mantenimientoAmbitoTarifario();
    });    
</script>

