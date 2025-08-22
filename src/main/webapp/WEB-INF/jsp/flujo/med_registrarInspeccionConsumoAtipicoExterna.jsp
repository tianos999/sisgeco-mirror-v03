<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 
<div>
    <table class="w100 tdIzq">
        <thead class="w95">
        <th class="w10"</th>
        <th class="w10"></th>
        <th class="w10"></th>
        <th class="w10"></th>
        <th class="w10"></th>
        <th class="w12"></th>
        <th class="w20"></th>
        </thead>
        <tbody>
            <tr class="tdIzq">
                <td colspan="6" class="w80"><input type="checkbox" id="chkFlagInsExtRICAI_Med" name="chkFlagInsExtRICAI_Med" checked="true"/><label for="chkFlagInsExtRICAI_Med">SE REALIZÓ INSPECCIÓN EXTERNA.</label></td>
            </tr> 
            <tr></tr>
            <tr>
                <td>FECHA</td>
                <td><input type="text" id="txtFechaInsExtRICAI_Med" readonly class="tdCent w80" /></td>
                <td>HORA INICIO</td>
                <td><input type="text" id="txtHoraInicioInsExtRICAI_Med" class="tdCent w80" /></td>
                <td>HORA FINAL</td>
                <td><input type="text" id="txtHoraFinalInsExtRICAI_Med" class="tdCent w80" /></td>
                <td>
                <input type="checkbox" id="chkMismaHoraInspInstRICAI_Med" name="chkMismaHoraInspInstRICAI_Med" class="tdMid" /><label for="chkMismaHoraInspInstRICAI_Med" class="tdMid" > MISMA FECHA/HORA INSP. INTERNA</label>
                </td>
            </tr>
            <tr>
                <td>N&deg; ACTA</td>
                <td><input type="text" id="txtActaInspExtRICAI_Med" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" /></td>
            </tr>
            <tr>
                <td colspan="7" class="inspeccionTipo1RIIECA_Med">
                <input type="checkbox" id="chkFugaEnCajaRICAI_Med" name="chkFugaEnCajaRICAI_Med" class="tdMid" /><label for="chkFugaEnCajaRICAI_Med" class="tdMid"> SE DETECT&Oacute; FUGA EN CAJA</label> 
                <input type="radio" name="miRadioLugarFugaCajaInsExtRICAI_Med" id="rbtRadioFugaAntesRICAI_Med" class="tdMid fugaCajaExtRICAI_Med" />
                <label id="lblAntesRICAI_Med" for="rbtRadioFugaAntesRICAI_Med" class="tdMid fugaCajaExtRICAI_Med"> ANTES DE MEDIDOR</label>
                <input type="radio" name="miRadioLugarFugaCajaInsExtRICAI_Med" id="rbtRadioFugaDespuesRICAI_Med" class="tdMid fugaCajaExtRICAI_Med" /> 
                <label id="lblDespuesRICAI_Med" for="rbtRadioFugaDespuesRICAI_Med" class="tdMid fugaCajaExtRICAI_Med" > DESPU&Eacute;S DE MEDIDOR</label>
                <br />
            </td>
        </tr>
        </tbody>
    </table>
    <br />
    <table>
        
        <tr>
        <div id="divCausaNoInspeccionExternaRICAI_Med" style="float: left;width: 100%;padding: 3px;" class="tdIzq">
            <input type="radio" name="miRadioCausaNoInspeccionExterna" id="rbtRadioCausaExternaTitularRICAI_Med" class="tdMid" />
            <label id="lblCausa1ExternaRICAI_Med" for="rbtRadioCausaExternaTitularRICAI_Med" class="tdMid"> CAUSA ATRIBUIBLE AL TITULAR</label>
            <input type="radio" name="miRadioCausaNoInspeccionExterna" id="rbtRadioCausaExternaEPSGrauRICAI_Med" class="tdMid" /> 
            <label id="lblCausa2ExternaRICAI_Med" for="rbtRadioCausaExternaEPSGrauRICAI_Med" class="tdMid" > CAUSA ATRIBUIBLE A EPS SEDACUSCO S.A.</label>
        </div>
        </tr>
        <tr align="left">
            <td><strong>OBSERVACIONES EN INSPECCI&Oacute;N EXTERNA</strong></td>
        </tr>    
        <tr>
            <td><textarea cols="128" rows="1" id="txtObservacionesExternaRICAI_Med" class="textUpper" ></textarea></td>
        </tr>
    </table> 
</div>
