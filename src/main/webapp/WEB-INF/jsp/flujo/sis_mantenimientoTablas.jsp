<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_Det_Tabla">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloCabeceraMT_Cmed">Lista de Tablas - ${area.descripcion}</p>
            <div id="mensajeMT_Sis" class="mensaje"></div>
            <div>
                <table id="listMT_Sis" style="width:100%">
                    <thead>
                        <tr>
                            <th>id</th>
                            <th>acc</th>
                            <th>desc</th>
                            <th>descCampo</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${listadoTablasMantenimiento}" var="tabla">
                            <tr>                        
                                <td>${tabla.idTablaTipo}</td>
                                <td><input type="button" id="btn_MT_Sis_${tabla.idTablaTipo}" class="btnTr" value="${tabla.idTablaTipo}" onclick="cargarDetalleTablaTipoMT_Sis(${tabla.idTablaTipo},'${tabla.descripcion}')"></td>
                                <td>${tabla.descripcion}</td>
                                <td>${tabla.descCampo}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                <div id="plistMT_Sis"></div>                
            </div>
            <br/>
            <input type="hidden" id="idFlujoMT_Sis" value="${flowExecutionUrl}"/>
        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){inicia_sis_mantenimientoTablas('${area.descripcion}');});     
</script>