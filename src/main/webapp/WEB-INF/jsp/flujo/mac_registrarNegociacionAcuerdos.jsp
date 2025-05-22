<%-- 
    Document   : mac_registrarNegociacionAcuerdos
    Created on : 07/02/2013, 03:27:54 PM
    Author     : jacosta
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 

<table class="w100" cellspacing="5">
    <thead>
        <tr>
            <th class="w15"></th>
            <th class="w85"></th>
        </tr>
    </thead>
    <tbody>       
        <tr>
            <td class="tdTop">(*)PROPUESTA DE LA EPS</td>
            <td>
                <textarea id="txtPropuestaEPSNego_Mac" style="width: 99%" class="cls_cajas_regisNegoAcuerdos" rows="3" onkeydown="return permiteOnkeyDown(event, 'all')"></textarea>
            </td>
        </tr>
        <tr>
            <td class="tdTop">(*)PROPUESTA DEL RECLAMANTE</td>
            <td>
                <textarea id="txtPropuestaReclamanteNego_Mac" style="width: 99%" class="cls_cajas_regisNegoAcuerdos" rows="3" onkeydown="return permiteOnkeyDown(event, 'all')"></textarea>
            </td>
        </tr>
        <tr>
            <td class="tdTop">(*)PUNTOS DE ACUERDO</td>
            <td>
                <textarea id="txtPuntosDeAcuerdoNego_Mac" style="width: 99%" class="cls_cajas_regisNegoAcuerdos" rows="3" onkeydown="return permiteOnkeyDown(event, 'all')"></textarea>
            </td>
        </tr>
        <tr>
            <td class="tdTop">(*)PUNTOS DE DESACUERDO</td>
            <td>
                <textarea id="txtPuntosDesacuerdoNego_Mac" style="width: 99%" class="cls_cajas_regisNegoAcuerdos" rows="3" onkeydown="return permiteOnkeyDown(event, 'all')"></textarea>
            </td>
        </tr>
        <tr>
            <td class="tdTop">(*)OBSERVACIONES</td>
            <td>
                <textarea id="txtObservacionesNego_Mac" style="width: 99%" class="cls_cajas_regisNegoAcuerdos" rows="3" onkeydown="return permiteOnkeyDown(event, 'all')"></textarea>
            </td>
        </tr>        
    </tbody>
</table>
<table>
    <thead>
        
    </thead>
    <tbody>
        <tr>            
            <td class="etiqueta tdIzq">
                <input type="checkbox" id="chkClienteNoPresenteNego_Mac" class="checks_tabNego_Mac check_activo" name="chkClienteNoPresenteNego_Mac"  /><label for="chkClienteNoPresenteNego_Mac">CLIENTE NO PRESENTE</label>
            </td>
            <td class="etiqueta tdIzq">
                <input type="checkbox" id="chkClienteAcuerdoNego_Mac" class="checks_tabNego_Mac check_activo" name="chkClienteAcuerdoNego_Mac"  /><label for="chkClienteAcuerdoNego_Mac">CLIENTE ACUERDO</label>
                <!--<input type="checkbox" id="chkClienteDesacuerdoTotalNego_Mac" class="checks_tabNego_Mac check_activo" name="chkClienteDesacuerdoTotalNego_Mac"  /><label for="chkClienteDesacuerdoTotalNego_Mac">CLIENTE DESACUERDO TOTAL</label>-->
            </td>
            <td class="etiqueta tdIzq">
                <input type="checkbox" id="chkClienteDesacuerdoNego_Mac" class="checks_tabNego_Mac check_activo" name="chkClienteDesacuerdoNego_Mac"  /><label for="chkClienteDesacuerdoNego_Mac">CLIENTE DESACUERDO</label>
                <!--<input type="checkbox" id="chkClienteDesacuerdoParcialNego_Mac" class="checks_tabNego_Mac check_activo" name="chkClienteDesacuerdoParcialNego_Mac"  /><label for="chkClienteDesacuerdoParcialNego_Mac">CLIENTE DESACUERDO PARCIAL</label>-->
            </td>
            <td class="etiqueta tdIzq" hidden="true">
                <input type="checkbox" id="chkNegociacionFavorEpsNego_Mac" class="checks_tabNego_Mac" name="chkNegociacionFavorEpsNego_Mac"  /><label for="chkNegociacionFavorEpsNego_Mac">NEGOCIACI&Oacute;N  A FAVOR DE EPS</label>
            </td>            
        </tr>
        <tr>            
            <td class="etiqueta tdIzq">
                <!--<input type="checkbox" id="chkReclamoInfundadoNego_Mac" class="checks_tabNego_Mac check_desactivo" name="chkReclamoInfundadoNego_Mac" disabled="true"/><label for="chkReclamoInfundadoNego_Mac">RECLAMO INFUNDADO</label>-->
                <input type="checkbox" id="chkFundadoNego_Mac" class="checks_tabNego_Mac check_activo" name="chkFundadoNego_Mac" disabled="true"/><label for="chkFundadoNego_Mac">FUNDADO</label>
            </td>
            <td class="etiqueta tdIzq">
                <input type="checkbox" id="chkInfundadoNego_Mac" class="checks_tabNego_Mac check_activo" name="chkInfundadoNego_Mac" disabled="true"/><label for="chkInfundadoNego_Mac">INFUNDADO</label>
                <!--<input type="checkbox" id="chkReclamoImprocedenteNego_Mac" class="checks_tabNego_Mac check_desactivo" name="chkReclamoImprocedenteNego_Mac" disabled="true" hidden="true"/><label for="chkReclamoImprocedenteNego_Mac" hidden="true">RECLAMO IMPROCEDENTE</label>-->
            </td>
            <td class="etiqueta tdIzq">
                <input type="checkbox" id="chkSubsisteReclamoNego_Mac" class="checks_tabNego_Mac" name="chkSubsisteReclamoNego_Mac" disabled="true"/> <label for="chkSubsisteReclamoNego_Mac">SUBSISTE EL RECLAMO</label>
            </td>
<!--            <td colspan="2" class="tdCent tdOculto"></td>-->
        </tr>
    </tbody>
</table>
