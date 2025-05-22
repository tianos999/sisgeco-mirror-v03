<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div>
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Liberar recibos de prorrateo para poder reclamar</p>
            <p></p>
            <hr><div class="mensaje"  id="mensaje_LRP_FAC"><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr>
            <p></p>
            <div class="tdCent h30px">
                <tr><td>SUMINISTRO</td><td><input id="txtNumInscripcionLRP_FAC" value="71033031" type="text" onkeydown="return permiteOnkeyDown(event, 'num');">
                    
                        <button type="button" id="btnBuscarLRP_Fac" name="btnBuscarLRP_Fac" title="BUSQUE SUMINISTRO" class="ui-button ui-widget ui-state-default ui-corner-all ui-button-text-icon-primary" role="button" aria-disabled="false"><span class="ui-button-icon-primary ui-icon ui-icon-search"></span><span class="ui-button-text">BUSCAR</span></button>
                    </td>
                </tr>        
            </div>
            <table>
                <tr><td><span class="lbinfo">(*) SOLO SE MUESTRAN RECIBOS QUE CONTENGA NOTA.</span></td></tr>
                <tr>
                    <td><table id="listRecibosRR_Fac"></table><div id="pListRecibosRR_Fac"></div></td>
                </tr>
                <tr>
                    <td> 
                        Total:&nbsp;<label id="txtMontoAReclamarRR_Fac" class="txtPeriodo">0.00</label>&nbsp;&nbsp;&nbsp;                
                        Cant. recibos seleccionados:&nbsp;<label id="txtCantRecibosRR_Fac" class="txtPeriodo">0</label>&nbsp;&nbsp;&nbsp;
                    </td>
                </tr> 
                <tr>
                    <td class="tdCent" colspan="2">
                        <button id="liberar_LRP_FAC" type="button" >Liberar</button>
                        <button id="cerrar_LRP_FAC" type="button"  onclick="cerrarPestania();">CERRAR</button>
                    </td>
                </tr>   
            </table>  

        </div>
    </div>
</div>
<div id="dialog-ConfirmaLiberarRecibo"></div>
<script type="text/javascript">
    inicializar_fac_liberarReciboProrrateo();
</script>
