<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<div class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">SOLICITUDES PENDIENTES</p>    
        <hr>
        <div id="mensajeSP_Mac" style="vertical-align: middle;height: auto;display:inline-table"></div>
        <hr>
        <br>
        <div id="tablaSP_Mac" class="w100"></div>
        <br/>
        <div><button type="button" id="btnConsultarSP_Mac" name="btnConsultarSP_Mac">CONSULTAR</button>&nbsp;&nbsp;&nbsp;
            <button type="button" id="btnCerrarSP_Mac" name="btnCerrarSP_Mac" >CERRAR</button></div>
<!--            style="line-height: 30px;"-->
    </div>
</div>
<div id="dialog-CancelarSP_Mac"></div>
<script type="text/javascript"> 
    inicializar_mac_solicitudesPendientes(${usuarioProvincia},${usuarioDistrito},${idArea});    
    $(document).ready(function(){
        after_ready_mac_solicitudesPendientes();
        
    });    
</script>