<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div id="divPadreMTRP_Mac" >
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloDatSumRUF_Mac">LISTA DE TIPOS DE RECLAMOS PROBLEMAS</p>
            <br />
            <table id="listaTiposMTRP_Mac">

            </table>
            <div id="plistaTiposMTRP_Mac"></div>
            <br />
            <div class="tdCent w85">
                <button type="button" id="btnNuevoTipoMTRP_Mac" name="btnNuevoTipoMTRP_Mac" >NUEVO</button>                
            </div>
        </div>
        <input type="hidden" id="idFlujoMTRP_Mac" name="idFlujoMTRP_Mac" value="${flowExecutionUrl}" />    
    </div>
</div>
<script type="text/javascript">
    inicializar_mac_mantenimientoTipoReclamoProblema();
    $(document).ready(function() {
        after_ready_mac_mantenimientoTipoReclamoProblema();
    });
</script>