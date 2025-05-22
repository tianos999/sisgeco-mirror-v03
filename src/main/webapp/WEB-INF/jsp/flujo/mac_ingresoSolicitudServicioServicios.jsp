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
                <input id="txtIdServicioISS_Mac" name="txtIdServicioISS_Mac" size="10" class="textUpper clServISS_Mac"/>
                <input id="txtDescServicioISS_Mac" name="txtDescServicioISS_Mac" size="48" class="textUpper clServISS_Mac" readonly/>
                &nbsp;&nbsp;
                CANTIDAD
                &nbsp;
                <input id="txtCantServicioISS_Mac" name="txtCantServicioISS_Mac" size="3" class="textUpper clServISS_Mac tdCent" value="1" readonly=""/>
                &nbsp;
                <button type="button" id="btnAddServicioISS_Mac" name="btnAddServicioISS_Mac">AGREGAR</button>                
            </td>
        </tr>
        <tr>
            <td><br /></td>
        </tr>
        <tr>
            <td colspan="2">
                <table id='listServiciosISS_Mac' class='w100'></table>
                <div id='plistServiciosISS_Mac' class='w100'></div>
            </td>
        </tr>
        <tr>
            <td><br /></td>
        </tr>
        <tr>
            <td class="tdTop">
                <table id='listActividadesISS_Mac' class='w100'></table>
                <div id='plistActividadesISS_Mac' class='w100'></div>
            </td>            
            <td class="tdTop" style="padding-left: 15px">
                <table class="w100" align="right">
                    <thead>
                        <tr><th class="w45"></th><th class="w55"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>IMPORTE (S/)</td>
                            <td class="tdCent"><input  type="text" id="txtImporteISS_Mac" name="txtImporteISS_Mac" class="w70 tdDer" readonly value="0.00"></td>
                        </tr>
                        <tr>
                            <td>IGV (${igv})(S/)</td>
                            <td class="tdCent"><input  type="text" id="txtIGVISS_Mac" name="txtIGVISS_Mac" class="w70 tdDer" readonly value="0.00"></td>
                        </tr>
                        <tr>
                            <td>REDONDEO (S/)</td>
                            <td class="tdCent">(&nbsp;<input  type="text" id="txtRedondeoISS_Mac" name="txtRedondeoISS_Mac" class="w70 tdDer" readonly value="0.00">&nbsp;)</td>
                        </tr>
                        <tr>
                            <td>TOTAL (S/)</td>
                            <td class="tdCent"><input  type="text" id="txtTotalISS_Mac" name="txtTotalISS_Mac" class="w70 tdDer" readonly value="0.00"></td>
                        </tr>
                    </tbody>
                </table>
            </td>
        </tr>
    </tbody>
</table>