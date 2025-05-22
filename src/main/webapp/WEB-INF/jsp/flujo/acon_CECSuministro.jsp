<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div>
    <table class="tdCent w90" >
        <thead>
            <tr>
                <th width="28%"></th>
                <th width="47%"></th>
                <th width="25%"></th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td>
                    (*)PERIODO
                    <input id="txtPeriodoSCEP_ACon" name="txtPeriodoSCEP_ACon" maxlength="6" class="w25" onkeydown="return permiteOnkeyDown(event, 'num');" />
                    (mm/AAAA)
                </td>                
                <td>
                    (*)SUMINISTRO
                    <input id="txtNumInscripcionSCEP_ACon" name="txtNumInscripcionSCEP_ACon" class="tdCent" maxlength="11" size="40" onkeydown="return permiteOnkeyDown(event, 'num');" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                </td>
                <td align="right">
                    <button type="button" id="btnConsultarSCEP_ACon" name="btnConsultarSCEP_ACon">CONSULTAR SUMINISTRO</button>
                </td>
            </tr>
        </tbody>
    </table>
    <br>
    <div id="divListSCEP_ACon" align="center" style="margin-bottom:5px ; margin-top: 5px;  width:100%;height:440px  ">
        <table id="listSCEP_ACon" align="center"></table>
        <div id="plistSCEP_ACon" align="center"></div>        
    </div>    
</div>