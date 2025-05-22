<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divGenerarCodDepositoGCD_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERAR C&Oacute;DIGO DEP&Oacute;SITO PARA RECAUDACI&Oacute;N</p>
            <hr/>
            <div id="mensajeGCD_Rec" class="mensaje">
                <span class="lbinfo">INDIQUE LOS DATOS PARA GENERAR LOS C&Oacute;DIGOS DE DEP&Oacute;SITOS DE ESTA OFICINA</span>
            </div>
            <hr/>
            <div>
                <table class="w50" cellspacing="7">
                    <thead>
                        <tr>
                            <td class="w70"></td><td class="w30"></td>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq">
                                <label for="txtFechaRecaudacionGCD_Rec">(*)Fecha Recaudaci&oacute;n</label>&ensp;
                                <input type="text" id="txtFechaRecaudacionGCD_Rec" name="txtFechaRecaudacionGCD_Rec" title="Fecha de Recaudaci&oacute;n que ser&aacute; asignada al Ticket" class="tdCent" placeholder="dd/mm/yyyy"/>
                            </td>
                            <td class="tdDer">
                                <input type="checkbox" id="chkGenerarTodosGCD_Rec" checked/>
                                <label for="chkGenerarTodosGCD_Rec">Generar Todos</label>
                            </td>
                        </tr>
                        <tr>
                            <td colspan="2">
                                <label>Seleccione la Oficina o CARS e Indique la Cantidad de Tickets a Generar</label>
                            </td>
                        </tr>
                        <tr>
                            <td colspan="2">
                                <table id="listOficinasCarsGCD_Rec"></table>
                            </td>
                        </tr>
                    </tbody>                    
                </table>                
            </div>
            <br/>
            <div >
                <button type="button" id="btnGuardarGCD_Rec" class="btnGuardarGCD_Rec">GENERAR</button>&ensp;&ensp;
                <button id="btnRegresarGCD_Rec" type="button" name="btnRegresarGCD_Rec">REGRESAR</button>
            </div>
            <input type="hidden" id="idFlujoGCD_Rec" value="${flowExecutionUrl}">
        </div>
    </div>    
</div>
<div id="dialog-ConfirmaGenerarGCD_Rec" ></div> 
<script>
    var fechaActual = '${fechaActual.getFecha()}';
    var listasTO = {
        oficinasCars: ${lOficinasCars}
    };
    $(document).ready(function () {
        inicializar_rec_generarCodigoDeposito();        
    });
</script>