
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<!-- 
<link rel="stylesheet" href="js/jqwidgets/jqx.base.css" type="text/css" />
<script type="text/javascript" src="resources/js/jqwidgets/jqx-all.js"></script>  -->

<!--<script type="text/javascript" src="resources/js/jqwidgets/jquery-1.10.2.min.js"></script>            
<script type="text/javascript" src="resources/js/jqwidgets/jqxcore.js"></script>
<script type="text/javascript" src="resources/js/jqwidgets/jqxdata.js"></script>
<script type="text/javascript" src="resources/js/jqwidgets/jqxbuttons.js"></script>
<script type="text/javascript" src="resources/js/jqwidgets/jqxscrollbar.js"></script>
<script type="text/javascript" src="resources/js/jqwidgets/jqxdatatable.js"></script>
<script type="text/javascript" src="resources/js/jqwidgets/jqxcheckbox.js"></script>
<script type="text/javascript" src="resources/js/jqwidgets/jqxlistbox.js"></script>
<script type="text/javascript" src="resources/js/jqwidgets/jqxtreegrid.js"></script>
<script type="text/javascript" src="resources/js/jqwidgets/jqxdropdownlist.js"></script>-->
<!--    <script type="text/javascript" src="../../scripts/demos.js"></script>-->        
<div class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR COBRANZA ACTUAL</p>                        
        <hr><div id="mensajeConsultarCobranzaActual" class="mensaje "><span class="lbinfo">ACTUALIZANDO RECAUDACION...</span></div><hr>
        <br/>               
        <div id="treeGrid_GER_CONCOBRACT">
        </div>
        </br>
        <button type="button" align="center" id="btnActualizar_ger" name="btnActualizar_ger" hidden="true" >ACTUALIZAR</button>        
    </div>
</div>
<script type="text/javascript">
    inicializar_ger_consultarCobranzaActual();            
    $(document).ready(function () {                
        after_ready_ger_consultarCobranzaActual();
    });
</script>