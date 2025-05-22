<%-- 
    Document   : rec_mantenimientoCars
    Created on : 19/02/2016, 01:06:11 PM
    Author     : Matrix
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>


<div id="divPadreMantCars_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE CARS</p>        
            <hr/>        
            <div id="mensajeMantCars_Rec" class="mensaje">
                <span class="lbinfo">SELECCIONE UN CARS PARA ACTUALIZAR O REGISTRE UN NUEVO CARS</span>                                
            </div>
            <hr/>                    
            <br/>
            <div >
                <table id="listCarsMC_Rec" class="w100"></table>
                <div id="pListCarsMC_Rec"></div>
                <br/>
                <div class="tdCent">
                    <button id="btnNuevoMC_Rec" >NUEVO CARS</button>
                </div>
            </div>
            
            <input type="hidden" id="idFlujoMC_Rec" value="${flowExecutionUrl}">
        </div>
    </div>
</div>
<script type="text/javascript">
    var listasTO = {
        cars: ${listaCars}
    };
    $().ready(function(){
        inicializar_rec_mantenimientoCars();            
    });
</script>