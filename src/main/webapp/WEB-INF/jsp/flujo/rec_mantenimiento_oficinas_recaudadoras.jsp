<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div id="divPadreMOR_Rec" >
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloDatSumRUF_Mac">LISTA DE OFICINAS DE RECAUDACI&Oacute;N</p>
            <br />
            <table id="listaOficinasMOR_Rec">

            </table>
            <div id="plistaOficinasMOR_Rec"></div>
            <br />
            <div class="tdDer w85">
                <button type="button" id="btnNuevaOficinaMOR_Rec" name="btnNuevaOficinaMOR_Rec" >NUEVO</button>               
            </div>
        </div>
        <input type="hidden" id="idFlujoMOR_Rec" name="idFlujoMOR_Rec" value="${flowExecutionUrl}" />    
    </div>
</div>
<div id="dialog-TablaRecaudadoresMOR_Rec">
    <hr><div id="mensajeMORT" class="mensaje"><span class="lbinfo"></span></div><hr>
    <table id="listaRecaudadoresMOR_Rec">

    </table>
    <div id="plistaRecaudadoresMOR_Rec"></div>
</div>
<div id="dialog-TablaSupervisoresMOR_Rec">
    <hr><div id="mensaje2MORT" class="mensaje"><span class="lbinfo"></span></div><hr>
    <table id="listaSupervisoresMOR_Rec">

    </table>
    <div id="plistaSupervisoresMOR_Rec"></div>
</div>
<script type="text/javascript"> 
    inicializar_rec_mantenimiento_oficinas_recaudadoras();
    $(document).ready(function() {
        after_ready_rec_mantenimiento_oficinas_recaudadoras(${usuarioProvincia},${usuarioDistrito});
    });
</script>