<%-- 
    Document   : cat_fichaCatastralDireccion
    Created on : 23/11/2017, 04:04:37 PM
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="toDireccion" value="${datosFicha.toPredio.toPredioDireccion}"/>
<!DOCTYPE html>
<div align="center" >
    <div align="left"><strong>DIRECCI&Oacute;N DEL PREDIO</strong></div><hr/>
    <table class="w100" cellspacing="3"> 
        <thead>
            <tr>
                <th width="10%"></th><th width="35%"></th><th width="10%"></th><th width="10%"></th><th width="12%"></th><th width="23%"></th>
            </tr>
        </thead>

        <tbody>
            <tr>
                <td><label for="txtNumZonaDirRFCD_Cat">(*)ZONA</label></td>
                <td>
                    <input type="text" id="txtNumZonaDirRFCD_Cat" name="txtNumZonaDirRFCD_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="clDirRPCP_Cat tdCent w15 textUpper blockRP_Cat" value="${toDireccion.numZona}"/>
                    <input type="text" id="txtTipoZonaDirRFCD_Cat" name="txtTipoZonaDirRFCD_Cat" readonly class="clDirRPCP_Cat w10 textUpper blockRP_Cat"/>
                    <input type="text" id="txtDescZonaDirRFCD_Cat" name="txtDescZonaDirRFCD_Cat" readonly class="w60 textUpper blockRP_Cat"/>
                </td>
                <td><label for="txtNumeroDirRFCD_Cat">(*)No MUNICIPAL</label></td>
                <td>
                    <input type="text" id="txtNumeroDirRFCD_Cat" name="txtNumeroDirRFCD_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" maxlength="6"  class="clDirRPCP_Cat textUpper w80 blockRP_Cat" value="${toDireccion.numero}"/>
                </td>                            
                <td valign="middle">
                    <label for="txtRefDirRFCD_Cat">REFERENCIA</label>
                </td>
                <td rowspan="2" valign="top">
                    <textarea cols="0" rows="2" id="txtRefDirRFCD_Cat" name="txtRefDirRFCD_Cat" class="clDirRPCP_Cat" onkeypress="return permite(event, 'num_car')" class="w90 textUpper blockRP_Cat" value="${toDireccion.referencia}"></textarea>
                </td>
            </tr>
            <tr>
                <td><label for="txtNumViaDirRFCD_Cat">(*)V&Iacute;A</label></td>
                <td>
                    <input type="text" id="txtNumViaDirRFCD_Cat" name="txtNumViaDirRFCD_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="clDirRPCP_Cat w15 tdCent textUpper blockRP_Cat" value="${toDireccion.numVia}"/>
                    <input type="text" id="txtTipoViaDirRFCD_Cat" name="txtTipoViaDirRFCD_Cat" readonly class="w10 textUpper blockRP_Cat"/>
                    <input type="text" id="txtDescViaDirRFCD_Cat" name="txtDescViaDirRFCD_Cat" readonly class="w60 textUpper blockRP_Cat"/>                              
                </td>
                <td><label for="txtBlockRFCD_Cat">BLOCK</label></td>
                <td>
                    <input type="text" id="txtBlockRFCD_Cat" name="txtBlockRFCD_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" maxlength="6"  class="clDirRPCP_Cat textUpper w80 blockRP_Cat" value=""/>
                </td>                            

            </tr>
            <tr>
                <td><label for="txtMznDirRFCD_Cat">(*)MANZANA</label></td>
                <td>
                    <input type="text" id="txtMznDirRFCD_Cat" list ="datalistManzanasMuniRFCD_Cat" name="txtMznDirRFCD_Cat" maxlength="8" onkeypress="return permite(event, 'num_car');" class="clDirRPCP_Cat w30 textUpper blockRP_Cat" value="${toDireccion.manzana}"/>
                </td>
                <td><label for="txtPisoDirRFCD_Cat">PISO</label></td>
                <td>
                    <input type="text" id="txtPisoDirRFCD_Cat" name="txtPisoDirRFCD_Cat" onkeypress="return permite(event, 'num');"  class="clDirRPCP_Cat w80 blockRP_Cat" value="${toDireccion.piso}"/>
                </td>                                
            </tr>
            <tr>
                <td><label for="txtLoteDirRFCD_Cat">(*)LOTE</label></td>
                <td>
                    <input type="text" id="txtLoteDirRFCD_Cat" name="txtLoteDirRFCD_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" maxlength="6" class="clDirRPCP_Cat w30 textUpper blockRP_Cat" value="${toDireccion.lote}"/>
                </td>
                <td><label for="txtNumeroRFCD_Cat">N&Uacute;MERO</label></td>
                <td>
                    <input type="text" id="txtNumeroRFCD_Cat" name="txtNumeroRFCD_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" maxlength="6" class="clDirRPCP_Cat w80 textUpper blockRP_Cat" value=""/>
                </td>
            </tr>
            <tr>
                <td class="tdIzq">(*)DIRECCI&Oacute;N </td> 
                <td colspan="4"> <input type="text" id="txtDireccionRFCD_Cat" class="clDirRPCP_Cat" name="txtDireccionRFCD_Cat" maxlength="100" style="width: 100%" readonly value="${toDireccion.direccionCompleta}"/></td>
                <td><button type="button" id="btnAceptarDireccionRFCD_Cat" name="btnAceptarDireccionRFCD_Cat" class="blockRP_Cat">ACEPTAR DIRECCI&Oacute;N</button></td>
            </tr>
        </tbody>
    </table>
</div>
<datalist id="datalistManzanasMuniRFCD_Cat"></datalist>