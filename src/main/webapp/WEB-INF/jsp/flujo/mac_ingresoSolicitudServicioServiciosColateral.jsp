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
                <input id="txtIdServicioISSC_Mac" name="txtIdServicioISSC_Mac" size="10" class="textUpper clServISSC_Mac"/>
                <input id="txtDescServicioISSC_Mac" name="txtDescServicioISSC_Mac" size="48" class="textUpper clServISSC_Mac" readonly/>
                &nbsp;&nbsp;
                CANTIDAD
                &nbsp;
                <input id="txtCantServicioISSC_Mac" name="txtCantServicioISSC_Mac" size="3" class="textUpper clServISSC_Mac tdCent" value="1" readonly=""/>
                &nbsp;
                <button type="button" id="btnAddServicioISSC_Mac" name="btnAddServicioISSC_Mac">AGREGAR</button>                
            </td>
        </tr>
        <tr>
            <td><br /></td>
        </tr>
        <tr>
            <td colspan="2">
                <table id='listServiciosISSC_Mac' class='w100'></table>
                <div id='plistServiciosISSC_Mac' class='w100'></div>
            </td>
        </tr>
        <tr>
            <td><br /></td>
        </tr>
        <tr>
            <td class="tdTop">
                <table id='listActividadesISSC_Mac' class='w100'></table>
                <div id='plistActividadesISSC_Mac' class='w100'></div>
            </td>            
            <td class="tdTop" style="padding-left: 15px">
                <table class="w100" align="right">
                    <thead>
                        <tr><th class="w45"></th><th class="w55"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>IMPORTE (S/)</td>
                            <td class="tdCent"><input  type="text" id="txtImporteISSC_Mac" name="txtImporteISSC_Mac" class="w70 tdDer" readonly value="0.00"></td>
                        </tr>
                        <tr>
                            <td>IGV (${igv})(S/)</td>
                            <td class="tdCent"><input  type="text" id="txtIGVISSC_Mac" name="txtIGVISSC_Mac" class="w70 tdDer" readonly value="0.00"></td>
                        </tr>
                        <tr>
                            <td>REDONDEO (S/)</td>
                            <td class="tdCent">(&nbsp;<input  type="text" id="txtRedondeoISSC_Mac" name="txtRedondeoISSC_Mac" class="w70 tdDer" readonly value="0.00">&nbsp;)</td>
                        </tr>
                        <tr>
                            <td>TOTAL (S/)</td>
                            <td class="tdCent"><input  type="text" id="txtTotalISSC_Mac" name="txtTotalISSC_Mac" class="w70 tdDer" readonly value="0.00"></td>
                        </tr>
                    </tbody>
                </table>
            </td>
        </tr>
    </tbody>
</table>