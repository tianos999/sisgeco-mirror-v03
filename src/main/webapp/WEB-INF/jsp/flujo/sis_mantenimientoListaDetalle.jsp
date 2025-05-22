<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_Det_Tabla">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Lista de Detalles de la Tabla</p>
            <div id="mensajeMLD_Sis" class="mensaje"></div>
            <div>
                <table id="listMLD_Sis">
                    <thead>
                        <tr>
                            <th>id</th>
                            <th>acc</th>
                            <th>descCampo</th>
                            <th>idTabla</th>
                            <th>abrev</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${listadoDetalleTabla}" var="detalle">
                            <tr>                        
                                <td>${detalle.idObjeto}</td>
                                <td><input type="button" id="btn_MLD_Sis_${detalle.idObjeto}" class="btnTr" value="${detalle.idObjeto}" onclick="actualizarDetalleMLD_Sis('${detalle.idObjeto}')"></td>
                                <td>${detalle.descCampo}</td>
                                <td>${detalle.idTabla}</td>
                                <td>${detalle.abrev}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                <div id="plistMLD_Sis"></div>
            </div>
            <br/>
            <div>                
                <button type="button" id="btnNuevoMLD_Sis" name="btnNuevoMLD_Sis">NUEVO DETALLE</button>                
                <button type="button" id="btnCancelarMLD_Sis" name="btnCancelarMLD_Sis">REGRESAR</button>
            </div>
            <div class="w100" id="divPrint"></div>
        </div>        
        <input type="hidden" id="idFlujoMLD_Sis" value="${flowExecutionUrl}"/>                   
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){inicia_sis_mantenimientoListaDetalle('${descTabla}');}); 
    
</script>