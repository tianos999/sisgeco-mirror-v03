<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div>
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ANULAR FRACCIONAMIENTO</p>
            <div width="60%" align="center">
                <label>N° FRACCIONAMIENTO</label>                   

                <input type="text"  id="txtnum_fraccionamiento_AFMac" name="txtnum_fraccionamiento_AFMac" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" />

                <button type="button" id="buscar_AFMac" name="buscar_AFMac" >BUSCAR</button>
            </div>
            <p></p>
            <hr><div class="mensaje"  id="mensaje_AFMac"><span class="lbinfo">ESCRIBA SU MENSAJE</span></div><hr>
            <p></p>
            <table width="80%" align="center">
                <thead>
                    <tr><th class="w20"></th><th class="w20"><th class="w25"></th> <th class="w40"></th></th></tr> 
                </thead>
                <tbody>
                    <tr>
                        <td align="left">N° Fraccionamiento:</td>
                        <td> <input type="text"  id="txtnumFracAFMac" class="txtLabel txtLabeAFMac " align="left" disabled /></td>
                        <td align="left">Estado Fraccionamiento:</td>
                        <td> <input type="text"  id="txtestFracAFMac" class="txtLabel txtLabeAFMac" align="left" disabled/></td>
                    </tr>
                    <tr>
                        <td align="left">N° Cuotas:</td>
                        <td> <input type="text"  id="txtnumCuotasFracAFMac" class="txtLabel txtLabeAFMac " align="left" disabled /></td>
                        <td align="left">Fecha Fraccionamiento:</td>
                        <td> <input type="text"  id="txtFechaFracAFMac" class="txtLabel txtLabeAFMac" align="left" disabled/></td>
                    </tr>
                    <tr>
                        <td align="left">Suministro:</td>
                        <td > <input type="text"  id="txtSuministroAFMac" class="txtLabel txtLabeAFMac" align="left" disabled /></td>
                        <td align="left">Titular suministro:</td>
                        <td > <input type="text"  id="txtTitularAFMac" class="txtLabel txtLabeAFMac" align="left" disabled /></td>
                    </tr>
                    <tr>
                        <td align="left">Ubicación del predio:</td>
                        <td colspan="3"> <input type="text"  id="txtUbicacionPredioAFMac" class="txtLabel txtLabeAFMac" align="left" disabled /></td>
                    </tr>



                </tbody>   

            </table>
            <div>
                <table width="60%" align="center">
                    <thead>
                        <tr><th class="w20"></th><th class="w20"></tr> 
                    </thead>
                    <tbody>

                        <tr><td><p></p></td></tr>
                        <tr><td>Usuario anulación</td><td><input id="txtDNI_AFMac" type="text" size="10" maxlength="8" class="txtLabeAFMac">
                                <input id="txtHDNI_AFMac" name="txtHDNI_AFMac" type="text" size="39" class="txtLabeAFMac" readonly></td></tr>
                        <tr><td>Motivo anulación</td><td><textarea id="txtMEN_AFMac" cols="50" rows="4" maxlength="250" class="txtLabeAFMac" onblur="maximalongitud2(this, 250);" ></textarea></td></tr>
                        <tr><td></td></tr>
                        <tr>
                            <td class="tdCent" colspan="2">
                                <button id="anular_AFMac" type="button" >ANULAR</button>
                                <button id="cerrar_AFMac" type="button"  onclick="cerrarPestania();">CERRAR</button>
                            </td>
                        </tr> 
                    </tbody>
                </table>   
            </div>
        </div>
    </div>
</div>
<div id="dialog-AnularFraccionamiento"></div>
<script type="text/javascript">
    inicializar_anular_fraccionamiento();
</script>
