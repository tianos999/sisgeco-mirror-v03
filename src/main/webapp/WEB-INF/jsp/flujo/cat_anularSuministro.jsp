<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div >
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ANULAR  SUMINISTRO</p>
            <div class="tdCent h30px">
                <label for="txtNumInscrip_AnularSumin">SUMINISTRO</label>
                <input type="text" id="txtNumInscrip_AnularSumin" name="txtNumInscrip_AnularSumin" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="8" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button type="button" id="btnBuscar_AnularSumin" name="btnBuscar_AnularSumin">Buscar</button>
            </div>
            <hr><div id="mensajeAnularSuminAS_Cat" class="mensaje "><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr>
            <div id="div_comp_anular">
                <table width="90%" align="center">
                    <thead>
                        <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td align="left">Suministro </td>
                            <td ><input type="text"  id="numInscrip_AnularSumim" class="txtLabel rstAnularSuministroAS_Cat" align="left" disabled /></td>
                            <td align="left">Cod. catastral </td>
                            <td><input type="text" id="codCatastral_AnularSumim" class="txtLabel rstAnularSuministroAS_Cat" align="left" disabled /></td>

                        </tr>
                        <tr><td >Tipo suministro </td>
                            <td colspan="3"><input type="text" id="txtDescTipoSuministroAnS_Cat" name="txtDescTipoSuministroAnS_Cat" style="font-weight: bold" disabled class="txtLabel rstAnularSuministroAS_Cat" align="left"  /></td>
                        </tr>
                        <tr>
                            <td width="80" align="left">Cliente </td>
                            <td colspan="3"><input type="text" id="nomClienteUlt_AnularSumin" align="left" class="txtLabel rstAnularSuministroAS_Cat" disabled /></td>
                        </tr>
                        <tr>
                            <td  align="left">Direcci&oacute;n del predio </td>
                            <td colspan="3"><input type="text" id="direccionUlt_AnularSumim" align="left" class="txtLabel rstAnularSuministroAS_Cat" disabled /></td>
                        </tr>
                        <tr><td><br></td></tr>
                        <tr>
                            <td class="tdIzq" colspan="1"><input type="checkbox" id="chkAnularPredioAS_Cat" name="chkAnularPredioAS_Cat" disabled class="rstAnularSuministroAS_Cat tdMid"/><label for="chkAnularPredioAS_Cat" class="tdMid"><strong>ANULAR PREDIO</strong></label>       </td>
                            <td class="tdIzq" colspan="3"><span id="msjPredioAS_Cat"></span></td>
                        </tr>
                        <tr id="trAnularSumHijoAS_Cat">
                            <td colspan="2" class="tdIzq"><input type="checkbox" id="chkAnularSuministrosHijosAS_Cat" name="chkAnularSuministrosHijosAS_Cat" disabled class="rstAnularSuministroAS_Cat"/><label for="chkAnularSuministrosHijosAS_Cat"><strong>ANULAR SUMINISTROS HIJOS</strong></label>       </td>
                        </tr>
                        <tr>
                            <td colspan="4">
                                <div class="tdCent w80">
                                    <div class="w40 tdIzq inLine tdTop"><label for="" class="lblBold">OBSERVACIONES:&ensp;&ensp;&ensp;</label></div>
                                    <div class="w60 tdDer inLine">
                                        <textarea id="txtObservacionesANS_Cat" name="txtObservacionesANS_Cat" class="textUpper" cols="55" rows="3" maxlength="200" title="INDIQUE EL MOTIVO DE ANULAR EL SUMINISTRO"></textarea>
                                    </div>
                                </div>  
                            </td>
                        </tr>
                        <tr>
                            <td colspan="4" class="tdCent"><button type="button" id="btnAnularSuministro" name="btnAnularSuministro">Anular Suministro</button></td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>

    </div>
</div>
<div id="dialog-AnularSuministro_Cat" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper' >
    <br />
    <b><span style='font-size:9px;'>&#191;EST&Aacute; SEGURO QUE  DESEA ANULAR EL SUMINISTRO&#63;</span>
        <div id="mensajeConfirmaAnularAS_Cat" ></div></b>
</div>

<script type="text/javascript">
    inicializar_cat_anularSuministro();
    $(document).ready(function () {
        after_ready_cat_anularSuministro();
    });

</script>

