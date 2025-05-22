<!DOCTYPE html> 
<table class="w100 tdCent">
    <thead>
        <tr>
            <th class="w65"></th>
            <th class="w35"></th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <td colspan="2">
                SERVICIO&nbsp;
                <input id="txtIdServicioISSF_Mac" name="txtIdServicioISSF_Mac" size="10" class="textUpper clServISSF_Mac"/>
                <input id="txtDescServicioISSF_Mac" name="txtDescServicioISSF_Mac" size="48" class="textUpper clServISSF_Mac" readonly/>
                &nbsp;&nbsp;
                CANTIDAD
                &nbsp;
                <input id="txtCantServicioISSF_Mac" name="txtCantServicioISSF_Mac" size="3" class="textUpper clServISSF_Mac tdCent" value="1" readonly=""/>
                &nbsp;
                <button type="button" id="btnAddServicioISSF_Mac" name="btnAddServicioISSF_Mac">AGREGAR</button>                
            </td>
        </tr>
        <tr>
            <td><br /></td>
        </tr>
        <tr>
            <td colspan="2">
                <table id='listServiciosISSF_Mac' class='w100'></table>
                <div id='plistServiciosISSF_Mac' class='w100'></div>
            </td>
        </tr>
        <tr>
            <td><br /></td>
        </tr>
        <tr>
            <td class="tdTop">
                <table id='listActividadesISSF_Mac' class='w100'></table>
                <div id='plistActividadesISSF_Mac' class='w100'></div>
            </td>            
            <td class="tdTop" style="padding-left: 15px">
                <table class="w100" align="right">
                    <thead>
                        <tr><th class="w45"></th><th class="w55"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>IMPORTE (S/)</td>
                            <td class="tdCent"><input  type="text" id="txtImporteISSF_Mac" name="txtImporteISSF_Mac" class="w70 tdDer" readonly value="0.00"></td>
                        </tr>
                        <tr>
                            <td>IGV (${igv})(S/)</td>
                            <td class="tdCent"><input  type="text" id="txtIGVISSF_Mac" name="txtIGVISSF_Mac" class="w70 tdDer" readonly value="0.00"></td>
                        </tr>
                        <tr>
                            <td>REDONDEO (S/)</td>
                            <td class="tdCent">(&nbsp;<input  type="text" id="txtRedondeoISSF_Mac" name="txtRedondeoISSF_Mac" class="w70 tdDer" readonly value="0.00">&nbsp;)</td>
                        </tr>
                        <tr>
                            <td>TOTAL (S/)</td>
                            <td class="tdCent"><input  type="text" id="txtTotalISSF_Mac" name="txtTotalISSF_Mac" class="w70 tdDer" readonly value="0.00"></td>
                        </tr>
                    </tbody>
                </table>
            </td>
        </tr>
    </tbody>
</table>