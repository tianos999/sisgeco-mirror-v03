<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divGenerarRemitoDepositoGRD_Rec" style="display: none;">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERAR REMITO DE DEP&Oacute;SITO</p>
            <hr/>
            <div id="mensajeGRD_Rec" class="mensaje">
                <span class="lbinfo">VERIFIQUE LA RECAUDACI&Oacute;N ASIGNADA QUE SER&Aacute; DEPOSITADA</span>
            </div>
            <hr/>
            <br/>
            <div >
                <table id="tbRecRemitoGRD_Rec">
                </table>
                <div id="pTbRecRemitoGRD_Rec"></div>
            </div>
            <br/>           
            <div>
                <button type="button" id="btnActualizarGRD_Rec" name="btnActualizarGRD_Rec">ACTUALIZAR</button>&ensp;&ensp;&ensp;
                <button type="button" id="btnGenerarRemitoGRD_Rec" name="btnGenerarRemitoGRD_Rec">GENERAR REMITO</button>&ensp;&ensp;&ensp;
                <button type="button" id="btnImprimirGRD_Rec" name="btnImprimirGRD_Rec">IMPRIMIR</button>
            </div>
        </div>
    </div>    
</div>
<div id="dialog-ConfirmaGenerarGRD_Rec" ></div> 
<div id="dialog-DetallesRemitoGRD_Rec" >
    <center><br/><div id="mensajeDetallesRemitoGRD_Rec"></div><br/>
    <table id="tbListaDetallesRemitoGRD_Rec" class="centro" align="center"></table>
    <div id="pTbListaDetallesRemitoGRD_Rec"></div></center>
</div> 
<input type="hidden" id="txtHIdCorrTicketGRD_Rec" name="txtHIdCorrTicketGRD_Rec"/>
<input type="hidden" id="txtHIdsTicketsGRD_Rec" name="txtHIdsTicketsGRD_Rec"/>
<script>
    var isUsuarioSupervisor = '${isUsuarioEsSupervisor}';
    var isUsuarioAdminCars = '${isUsuarioAdminCars}';
    var lRecRemito = ${lRecRemito};
    $(document).ready(function () {
        inicializar_rec_generarRemitoDeposito();        
    });
</script>