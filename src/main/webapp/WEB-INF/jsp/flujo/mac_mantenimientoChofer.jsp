<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<div id="divPadreMantChofer_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE CHOFERES</p>
            <hr/>        
            <div id="mensajeMantChofer_Mac" class="mensaje">
                <span class="lbinfo">SELECCIONE UN CHOFER PARA ACTUALIZAR O REGISTRE UN NUEVO CHOFER</span>                                
            </div>
            <hr/>                    
            <br/>
            <div >
                <table id="listChofersMCh_Mac" class="w100"></table>
                <div id="pListChofersMCh_Mac"></div>
                <br/>
                <div class="tdCent">
                    <button id="btnNuevoMCh_Mac" >NUEVO CHOFER</button>
                </div>
            </div>
            
            <input type="hidden" id="idFlujoMCh_Mac" value="${flowExecutionUrl}">
        </div>
    </div>
</div>
<script type="text/javascript">
    var listasTOMCh_Mac = {
        listaChoferes: ${listaChoferes}
    };
    $().ready(function(){
        inicializar_mac_mantenimientoChoferes();            
    });
</script>