<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divGenerarArchivoBancoGAB_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERAR ARCHIVO DE COBRANZA PARA BANCO</p>
            <hr/>
            <div id="mensajeGAB_Rec" class="mensaje">
                <span class="lbinfo">SELECCIONE LA(S) ENTIDAD(ES) BANCARIA(S) QUE DESEA GENERAR ARCHIVO DE COBRANZA</span>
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
                            <td class="tdCent" colspan="2">
                                <table id="listBancosGAB_Rec"></table>
                            </td>
                        </tr>
                        <tr>
                            <td class="tdIzq tdTop">
                                <input type="checkbox" id="chkGenerarTodosGAB_Rec" checked/>
                                <label for="chkGenerarTodosGAB_Rec">Generar Todos</label>
                            </td>
                            <td class="tdDer">
                                <button type="button" id="btnGenerarGAB_Rec" class="btnGenerarGAB_Rec" title="CLICK PARA GENERAR ARCHIVO DE COBRANZA">GENERAR</button>
                            </td>
                        </tr>
                    </tbody>                    
                </table>                
            </div>
        </div>
    </div>    
</div>
<div id="dialog-ConfirmaGenerarGAB_Rec" ></div> 
<script>
    var listasTOGAB_Rec = {
        bancos: ${listaBancos}
    };
    $(document).ready(function () {
        inicializar_rec_generarArchivoBanco();        
    });
</script>