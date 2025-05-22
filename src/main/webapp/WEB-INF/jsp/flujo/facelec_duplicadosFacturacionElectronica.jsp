<%-- 
    Document   : facelec_duplicadosFacturacionElectronica
    Created on : 26/06/2017, 11:52:52 AM
    Author     : jacostap
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div id="duplicadosFacturacionElectronicaPadre">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">DUPLICADOS FACTURACI&Oacute;N ELECTR&Oacute;NICA</p>    
            <hr />
            <div id="msjDUPLICADOS_FACELEC" class="tdCent tdBot h20px mensaje"></div>
            <hr />
            <form id="formDUPLICADOS_FACELEC">
                <table class="w100">
                            <thead>
                                <tr>
                                    <th class="w20"></th>
                                    <th class="w20"></th>
                                    <th class="w40"></th>
                                    <th class="w20"></th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td class="tdCent" colspan="4">
                                        <div class="margDer22">B&Uacute;SQUEDA AVANZADA F3</div>
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdDer"></td>
                                    <td class="tdDer">SERIE</td>
                                    <td class="tdIzq">
                                        <input type="text"  placeholder="Serie" id="txtSerieDUPLICADOS_FACELEC"  name="txtSerieDUPLICADOS_FACELEC" class="w40 textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car')" maxlength="4" >
                                    </td>
                                    <td class="tdIzq"></td>
                                </tr>
                                 <tr>
                                    <td class="tdDer"></td>
                                    <td class="tdDer">N&Uacute;MERO</td>
                                    <td class="tdIzq">
                                        <input type="text"  placeholder="N&Uacute;MERO" id="txtNumDUPLICADOS_FACELEC" name="txtNumDUPLICADOS_FACELEC" class="w40" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="8">
                                    </td>
                                    <td class="tdIzq"></td>
                                </tr>
                                <tr>
                                    <td class="tdIzq"></td>
                                    <td colspan="2" class="tdCent">
                                        <button class="margDer22" type="button" id="btnImpDupliDUPLICADOS_FACELEC" name="btnImpDupliDUPLICADOS_FACELEC" >IMPRIMIR DUPLICADO </button>
                                    </td>
                                    <td class="tdIzq"></td>
                                </tr>
                            </tbody>
                </table>
            </form>
        </div>
    </div>
</div>
<script type="text/javascript">    
    inicializar_facelec_duplicadosFacturacionElectronica();
</script>