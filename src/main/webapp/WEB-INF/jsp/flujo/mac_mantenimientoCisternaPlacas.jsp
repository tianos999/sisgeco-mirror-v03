<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div id="divPadreMCP_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE CISTERNAS</p>
            <hr />
            <div id="mensajeMCP_Mac" class="mensaje"></div>
            <hr />
            <br />
            <table id="listaCisternasMCP_Mac">
            </table>
            <div id="plistaCisternasMCP_Mac"></div>            
            <br/>
            <div>
                <button type="button" class="tdCent" id="btnNuevoMCP_Mac" name="btnNuevoMCP_Mac" >NUEVA CISTERNA</button>
            </div>            
        </div>
        <input type="hidden" name="idFlujoMCP_Mac" id="idFlujoMCP_Mac" value="${flowExecutionUrl}" />
    </div>
</div>
<script type="text/javascript">
    var listasTOMCP_Mac = {
        listaCisternas: ${listaCisternasEPS}
    };
    $(document).ready(function() {
        inicializar_mac_mantenimientoCisternaPlacas("#listaCisternasMCP_Mac","#plistaCisternasMCP_Mac");
    });
</script>