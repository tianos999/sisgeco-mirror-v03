<%-- 
    Document   : fac_mantenimientoAsientos
    Created on : 22/02/2013, 10:02:55 AM
    Author     : test
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<div id="divPadreMA_Fac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE ASIENTOS</p>
            <hr><div class="mensaje" id="mensajeMA_Fac"><span class="lbinfo">SELECCIONE EL CONCEPTO</span></div><hr>
            <div class="w88" id="divInputMA_Fac">
                <table class="w60">
                    <tr>
                        <td class="tdIzq">(*)CONCEPTO&nbsp;</td>
                        <td class="tdIzq">
                            <input type="text" id="txtIdConceptoMA_Fac" name="txtIdTipoDocCDC_Mac" class="w15 tdCent textUpper tdCent">
                            <input type="text" id="txtDescConceptoMA_Fac" name="txtDescConceptoMA_Fac"  style="width:80%" class="textUpper" readonly>
                        </td>
                    </tr>
                </table>
                <br/>
                <button type="button" id="btnBuscarMA_Fac" name="btnBuscarMA_Fac">BUSCAR</button>
                <br/><br/>
                <table class="">
                    <tr>
                        <td></td>
                        <td colspan="2" align="center"><strong>PRINCIPALES</strong></td>
                        <td colspan="2" align="center"><strong>RECLASIFICACION</strong></td>
                        <td></td>
                    </tr>
                    <tr>
                        <td></td>
                        <td align="center"><label>Debe</label></td>
                        <td align="center"><label>Haber</label></td>
                        <td align="center"><label>Debe</label></td>
                        <td align="center"><label>Haber</label></td>
                    </tr>
                    <tr>
                        <td><label for="">FACTURACION&nbsp;</label></td>
                        <td>
                            <input type="text" id="txtFacNroCueDebMA_Fac" name="txtFacNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtFacNroCueHabMA_Fac" name="txtFacNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtFacRecNroCueDebMA_Fac" name="txtFacRecNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtFacRecNroCueHabMA_Fac" name="txtFacRecNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="hidden" id="txtFacIdMomMA_Fac" name="txtFacIdMomMA_Fac">
                        </td>
                    </tr>                    
                    <tr>
                        <td><label for="">COBRANZA&nbsp;</label></td>
                        <td>
                            <input type="text" id="txtCobNroCueDebMA_Fac" name="txtCobNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtCobNroCueHabMA_Fac" name="txtCobNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtCobRecNroCueDebMA_Fac" name="txtCobRecNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtCobRecNroCueHabMA_Fac" name="txtCobRecNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="hidden" id="txtCobIdMomMA_Fac" name="txtCobIdMomMA_Fac">
                        </td>
                    </tr>
                    <tr>
                        <td><label for="">NOTA DEBITO&nbsp;</label></td>
                        <td>
                            <input type="text" id="txtNotDebNroCueDebMA_Fac" name="txtNotDebNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtNotDebNroCueHabMA_Fac" name="txtNotDebNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtNotDebRecNroCueDebMA_Fac" name="txtNotDebRecNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtNotDebRecNroCueHabMA_Fac" name="txtNotDebRecNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="hidden" id="txtNotDebIdMomMA_Fac" name="txtNotDebIdMomMA_Fac">
                        </td>
                    </tr>
                    <tr>
                        <td><label for="">NOTA CREDITO&nbsp;</label></td>
                        <td>
                            <input type="text" id="txtNotCreNroCueDebMA_Fac" name="txtNotCreNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtNotCreNroCueHabMA_Fac" name="txtNotCreNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                         <td>
                            <input type="text" id="txtNotCreRecNroCueDebMA_Fac" name="txtNotCreRecNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtNotCreRecNroCueHabMA_Fac" name="txtNotCreRecNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="hidden" id="txtNotCreIdMomMA_Fac" name="txtNotCreIdMomMA_Fac">
                        </td>
                    </tr>
                    <tr>
                        <td><label for="">COLATERAL&nbsp;</label></td>
                        <td>
                            <input type="text" id="txtColNroCueDebMA_Fac" name="txtColNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtColNroCueHabMA_Fac" name="txtColNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtColRecNroCueDebMA_Fac" name="txtColRecNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtColRecNroCueHabMA_Fac" name="txtColRecNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="hidden" id="txtColIdMomMA_Fac" name="txtColIdMomMA_Fac">
                        </td>
                    </tr>
                    <tr>
                        <td><label for="">CONVENIO&nbsp;</label></td>
                        <td>
                            <input type="text" id="txtConNroCueDebMA_Fac" name="txtConNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtConNroCueHabMA_Fac" name="txtConNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtConRecNroCueDebMA_Fac" name="txtConRecNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtConRecNroCueHabMA_Fac" name="txtConRecNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="hidden" id="txtConIdMomMA_Fac" name="txtConIdMomMA_Fac">
                        </td>
                    </tr>
                    <tr>
                        <td><label for="">ANTICIPO&nbsp;</label></td>
                        <td>
                            <input type="text" id="txtAntNroCueDebMA_Fac" name="txtAntNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtAntNroCueHabMA_Fac" name="txtAntNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtAntRecNroCueDebMA_Fac" name="txtAntRecNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtAntRecNroCueHabMA_Fac" name="txtAntRecNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="hidden" id="txtAntIdMomMA_Fac" name="txtAntIdMomMA_Fac">
                        </td>
                    </tr>
                    <tr>
                        <td><label for="">DEVOLUCION&nbsp;</label></td>
                        <td>
                            <input type="text" id="txtDevNroCueDebMA_Fac" name="txtDevNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtDevNroCueHabMA_Fac" name="txtDevNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtDevRecNroCueDebMA_Fac" name="txtDevRecNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtDevRecNroCueHabMA_Fac" name="txtDevRecNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="hidden" id="txtDevIdMomMA_Fac" name="txtDevIdMomMA_Fac">
                        </td>
                    </tr>                            
                    <tr>
                        <td><label for="">FACT. ELECT.</label></td>
                        <td>
                            <input type="text" id="txtFacElectronicaNroCueDebMA_Fac" name="txtFacElectronicaNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtFacElectronicaNroCueHabMA_Fac" name="txtFacElectronicaNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtFacElectronicaRecNroCueDebMA_Fac" name="txtFacElectronicaRecNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtFacElectronicaRecNroCueHabMA_Fac" name="txtFacElectronicaRecNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="hidden" id="txtFacElectronicaIdMomMA_Fac" name="txtFacElectronicaIdMomMA_Fac">
                        </td>
                    </tr>
                    <tr>
                        <td><label for="">NOTA DEBI. ELECT.</label></td>
                        <td>
                            <input type="text" id="txtNotDebElectronicaNroCueDebMA_Fac" name="txtNotDebElectronicaNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtNotDebElectronicaNroCueHabMA_Fac" name="txtNotDebElectronicaNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtNotDebElectronicaRecNroCueDebMA_Fac" name="txtNotDebElectronicaRecNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtNotDebElectronicaRecNroCueHabMA_Fac" name="txtNotDebElectronicaRecNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="hidden" id="txtNotDebElectronicaIdMomMA_Fac" name="txtNotDebElectronicaIdMomMA_Fac">
                        </td>
                    </tr>
                    <tr>
                        <td><label for="">NOTA CRED. ELECT.</label></td>
                        <td>
                            <input type="text" id="txtNotCreElectronicaNroCueDebMA_Fac" name="txtNotCreElectronicaNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtNotCreElectronicaNroCueHabMA_Fac" name="txtNotCreElectronicaNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtNotCreElectronicaRecNroCueDebMA_Fac" name="txtNotCreElectronicaRecNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtNotCreElectronicaRecNroCueHabMA_Fac" name="txtNotCreElectronicaRecNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="hidden" id="txtNotCreElectronicaIdMomMA_Fac" name="txtNotCreElectronicaIdMomMA_Fac">
                        </td>
                    </tr>
                    <tr>
                        <td><label for="">BOLE. VENTA ELECT.</label></td>
                        <td>
                            <input type="text" id="txtBVElectronicaNroCueDebMA_Fac" name="txtBVElectronicaNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtBVElectronicaNroCueHabMA_Fac" name="txtBVElectronicaNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtBVElectronicaRecNroCueDebMA_Fac" name="txtBVElectronicaRecNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtBVElectronicaRecNroCueHabMA_Fac" name="txtBVElectronicaRecNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="hidden" id="txtBVElectronicaIdMomMA_Fac" name="txtBVElectronicaIdMomMA_Fac">
                        </td>
                    </tr>
                    <tr>
                        <td><label for="">FACTURACION&nbsp; PER. ANT.</label></td>
                        <td>
                            <input type="text" id="txtFacPerAntNroCueDebMA_Fac" name="txtFacPerAntNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtFacPerAntNroCueHabMA_Fac" name="txtFacPerAntNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtFacPerAntRecNroCueDebMA_Fac" name="txtFacPerAntRecNroCueDebMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="text" id="txtFacPerAntRecNroCueHabMA_Fac" name="txtFacPerAntRecNroCueHabMA_Fac" class="tdCent" onkeypress="return permite(event, 'num');" maxlength="10">
                        </td>
                        <td>
                            <input type="hidden" id="txtFacPerAntIdMomMA_Fac" name="txtFacPerAntIdMomMA_Fac">
                        </td>
                    </tr>
                </table>
                <br/>
                <security:authorize access="hasAuthority('PERFIL_FAC_NUEVO_MANTASIEN')">
                    <button type="button" id="btnNuevoMA_Fac" name="btnNuevoMA_Fac">NUEVO</button>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_FAC_GUARDAR_MANTASIEN')">
                    <button type="button" id="btnRegistrarMA_Fac" name="btnRegistrarMA_Fac">REGISTRAR</button>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_FAC_EDITAR_MANTASIEN')">
                    <button type="button" id="btnEditarMA_Fac" name="btnEditarMA_Fac">EDITAR</button>
                </security:authorize>
                <button type="button" id="btnLimpiarMA_Fac" name="btnLimpiarMA_Fac"  class="tdCent">LIMPIAR</button>
            </div>
        </div>
    </div>
</div>
    <div id="dialog-registrarConceptoAsientos" ></div>
    <script type="text/javascript">
        inicializar_fac_mantenimientoAsiento(${listaConceptos});
    </script>