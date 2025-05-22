<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divMarcarAsignarRecDepMARD_Rec" style="display: none;">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MARCAR Y ASIGNAR RECAUDACI&Oacute;N PARA DEP&Oacute;SITO</p>            
            <div>
                <input type="checkbox" id="chkSoloEfectivoMARD_Rec" name="chkSoloEfectivoMARD_Rec"/>
                <label for="chkSoloEfectivoMARD_Rec" class="lblBold">S&Oacute;LO EFECTIVO (ENTREGA PARCIAL)</label>&ensp;
                <button type="button" id="btnContinuarMARD_Rec" name="btnContinuarMARD_Rec" title="OBTENER LA RECAUDACI&Oacute;N PARA DEPOSITAR">CONTINUAR</button>
            </div><br/>
            <hr/>
            <div id="mensajeMARD_Rec" class="mensaje">
                <span class="lbinfo">INDIQUE QUE TIPO DE ENTREGA VA A REALIZAR, LUEGO CLICK EN CONTINUAR.</span>
            </div>
            <hr/>
            <br/>
            <div id="divTablasRecPendientesDepMARD_Rec" style="width: 97%;overflow: hidden"></div>
            <div>
                <button type="button" id="btnMarcarRecaudacionMARD_Rec" name="btnMarcarRecaudacionMARD_Rec" title="MARCAR Y ASIGNAR RECAUDACI&Oacute;N PARA DEP&Oacute;SITO">MARCAR RECAUDACI&Oacute;N</button>&ensp;&ensp;
                <button type="button" id="btnImprimirMARD_Rec" name="btnImprimirMARD_Rec" title="IMPRIMIR REPORTE DETALLADO DE RECAUDACI&Oacute;N PARA DEP&Oacute;SITO">IMPRIMIR</button>
            </div>
            <br/>
        </div>
    </div>    
</div>
<div id="dialog-ConfirmaMarcarMARD_Rec" ></div> 
<div id="dialog-ChequesMARD_Rec">
    <center><br/><div id="mensajeChequeMARD_Rec"></div><br/>
    <table id="tbListaChequesMARD_Rec" class="centro" align="center"></table>
    <div id="pTbListaChequesMARD_Rec"></div></center>
</div> 
<div id="dialog-TarjetasElectronicasMARD_Rec">
    <center><br/><div id="mensajeTarjetaMARD_Rec"></div><br/>
    <table id="tbListaTarjetasMARD_Rec" class="centro" align="center"></table>
    <div id="pTbListaTarjetasMARD_Rec"></div></center>
</div> 
<div id="dialog-TransferenciasMARD_Rec" ></div> 
<input type="hidden" id="txtHIdsTicketsMARD_Rec" name="txtHIdsTicketsMARD_Rec"/>
<input type="hidden" id="txtHFechaRecaudacionMARD_Rec" name="txtHFechaRecaudacionMARD_Rec"/>
<input type="hidden" id="txtHIdTarjetaMARD_Rec" name="txtHIdTarjetaMARD_Rec"/>
<input type="checkbox" id="chkHSoloEfectivoMARD_Rec" name="chkHSoloEfectivoMARD_Rec"/>
<script>
    var isUsuarioRecaudador = '${isUsuarioEsRecaudador}';
    var lRecPendiente = null;
    $(document).ready(function () {
        inicializar_rec_marcarAsignarRecDep();        
    });
</script>