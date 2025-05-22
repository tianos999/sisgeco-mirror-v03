<%-- 
    Document   : cob_sanearCliente
    Created on : 22/01/2013, 12:12:47 PM
    Author     : cesar
--%>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<div id="divPadreLC_Cob">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SANEAR CLIENTE</p>
            <div class="h30px">
                SUMINISTRO
                <input type="text" id="txtNumInscripcionSC_Cob" name="txtNumInscripcionSC_Cob" maxlength="10" size="40"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button type="button" id="btnBuscarSC_Cob" name="btnBuscarSC_Cob" title="BUSQUE SUMINISTRO "  >BUSCAR</button>
            </div>
            <hr /><div class="mensaje"><span id="mensajeSC_Cob" class="lbinfo">INGRESE SUMINISTRO</span></div><hr />
            <table class="w90 tdCent" cellspacing="3">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></tr>
                </thead>
                <tr>
                    <td class="tdIzq">Suministro</td>
                    <td><input type="text" class="txtLabel" id="txtNumInscripSC_Cob" name="txtNumInscripSC_Cob" disabled /></td>
                    <td class="tdIzq">Cod. catastral</td>
                    <td><input type="text" class="txtLabel" id="txtCodCatSC_Cob" name="txtCodCatSC_Cob" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Cliente</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtNombreSC_Cob" name="txtNombreSC_Cob" disabled/></td>
                </tr>
                <tr>
                    <td class="tdIzq">Direcci&oacute;n predio</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtDirSC_Cob" name="txtDirSC_Cob" disabled /></td>
                </tr>
            </table>

            <br />
            <table class="w40 tdCent" cellspacing="3" class="tdDer">

                <tr>
                    <td class=" w5">N&uacute;mero Resoluci&oacute;n</td>
                    <td class=" w10"><input type="text" id="txtNumeroResolucionSC_Cob" maxlength="50" onkeydown="return permiteOnkeyDown(event,'num_car_guion');" class="tdIzq w70 textUpper" name="txtNumeroResolucionSC_Cob" /></td>                    
                    <td class=" w5">Fecha Resoluci&oacute;n</td>
                    <td class=" w10"><input type="text" id="txtFechaResolucionSC_Cob" maxlength="50" onkeydown="return permiteOnkeyDown(event,'num_car_guion');" class="tdIzq w70 textUpper" name="txtFechaResolucionSC_Cob" readonly /></td>                    
                </tr>

                <tr>
                    <td class="tdCent" colspan="4">
                        <table width='100%' id='listaSC_Cob' ></table>
                        <div style='width:100%;' id='plistaSC_Cob' align='left'></div>                        
                    </td>
                </tr>
                <tr>
                    <td class="tdDer w35" colspan="3">Total a Sanear</td>
                    <td class="tdDer w5"><input type="text" id="txtTotalSanearSC_Cob" class="tdDer w70 " name="txtTotalSanearSC_Cob" readonly /></td>                    
                </tr>                
                <tr>
                    <td colspan="4">
                        <button type="button" id="btnSanearSC_Cob" name="btnSanearSC_Cob" title="SANEAR CLIENTE"  >SANEAR CLIENTE</button>
                        <button type="button" id="btnImprimirNotasSC_Cob" name="btnImprimirNotasSC_Cob" title="IMPRIMIR NOTAS"  >IMPRIMIR NOTAS</button>
                    </td>
                </tr>
            </table>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaGuardarSC_COB">
</div>
<script type="text/javascript">
    $(document).ready(function(){
        after_ready_sanear_cliente('${fechaActual.getFecha()}');
    });
    
</script>
