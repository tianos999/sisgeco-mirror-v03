<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div >
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REACTIVAR  SUMINISTRO ANULADO</p>
            <div class="tdCent h30px">
                <label for="txtNumInscripActivarSumin_CAT">SUMINISTRO</label>
                <input type="text" id="txtNumInscripActivarSumin_CAT" name="txtNumInscripActivarSumin_CAT" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="8" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button type="button" id="btnBuscarActivarSumin_CAT" name="btnBuscarActivarSumin_CAT">Buscar</button>
            </div>
            <hr><div id="mensajeactivarSumin_CAT" class="mensaje "><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr>
            <div id="div_comp_anular">
                <table width="90%" align="center">
                    <thead>
                        <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td align="left">Suministro </td>
                            <td ><input type="text"  id="numInscripActivarSumin_CAT" class="txtLabel rstSuministroActivarSumi_Cat" align="left" disabled /></td>
                            <td align="left">Cod. catastral </td>
                            <td><input type="text" id="codCatastralActivarSumin_CAT" class="txtLabel rstSuministroActivarSumi_Cat" align="left" disabled /></td>

                        </tr>
                        <tr>
                            <td >Tipo suministro </td>
                            <td><input type="text" id="txtDescTipoSuministroActivarSumin_CAT" style="font-weight: bold" disabled class="txtLabel rstSuministroActivarSumi_Cat" align="left"  /></td>
                            <td  align="left">Estado de predio </td>
                            <td colspan="3"><input type="text" id="descTipoPredioActivarSumin_CAT" align="left" class="txtLabel rstSuministroActivarSumi_Cat" disabled /></td>
                        </tr>
                        <tr>
                            <td width="80" align="left">Cliente </td>
                            <td colspan="3"><input type="text" id="nomClienteUltActivarSumin_CAT" align="left" class="txtLabel rstSuministroActivarSumi_Cat" disabled /></td>
                        </tr>
                        <tr>
                            <td  align="left">Direcci&oacute;n del predio </td>
                            <td colspan="3"><input type="text" id="direccionUltActivarSumin_CAT" align="left" class="txtLabel rstSuministroActivarSumi_Cat" disabled /></td>
                        </tr>
                        <tr><td><br></td></tr>
                        <tr>
                            <td colspan="4">
                    <center>
                        <div class="w60 tdIzq" id="divOpcionesRSA_Cat">
                            <div id="trActivarPredioSum_Cat"><input type="checkbox" id="chkActivarSuministrosPredio_Cat" class="rstSuministroActivarSumi_Cat" checked disabled/><label for="chkActivarSuministrosPredio_Cat"><strong>ACTIVAR PREDIO</strong></label><br/></div>
                            <div id="trActivarSumHijo_Cat"><input type="checkbox" id="chkActivarSuministrosHijos_Cat" class="rstSuministroActivarSumi_Cat"/><label for="chkActivarSuministrosHijos_Cat"><strong>ACTIVAR SUMINISTROS HIJOS</strong></label><br/></div>
                            <input type="checkbox" id="chkTitularActivarSumin_Cat" class="rstSuministroActivarSumi_Cat"/><label for="chkTitularActivarSumin_Cat"><strong>SUMINISTRO SEGUIR&Aacute; CON EL MISMO TITULAR</strong></label><br/>
                            <div id="divActivarFacturacionRSA_Cat"><input type="checkbox" id="chkActivarFacturacionSumin_Cat" class="rstSuministroActivarSumi_Cat"/><label for="chkActivarFacturacionSumin_Cat"><strong>ACTIVAR FACTURACI&Oacute;N</strong></label><br/></div>
                        </div>                                
                    </center>
                    </td>
                    </tr>
                    <tr>
                        <td colspan="4">
                            <div class="tdCent w80">
                                <div class="w40 tdIzq inLine tdTop"><label for="" class="lblBold">OBSERVACIONES:&ensp;&ensp;&ensp;</label></div>
                                <div class="w60 tdDer inLine">
                                    <textarea id="txtObservacionesAS_Cat" name="txtObservacionesAS_Cat" class="textUpper" cols="55" rows="3" maxlength="200" title="INDIQUE EL MOTIVO DE ACTIVAR EL SUMINISTRO"></textarea>
                                </div>
                            </div>  
                        </td>
                    </tr>
                    <tr><td><br></td></tr>               
                    <tr>
                        <td colspan="4" class="tdCent"><button type="button" id="btnActivarSuministro_CAT" name="btnActivarSuministro_CAT">Activar Suministro</button></td>
                    </tr>
                    </tbody>
                </table>
            </div>
        </div>
        <input type="hidden" id="tipoPredioActivarSumim_CAT" align="left" class="txtLabel rstSuministroActivarSumi_Cat" disabled />
    </div>
</div>
<div id="dialog-btnActivarSuministro_CAT" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper' >
    <br />
    <b><span style='font-size:9px;'>&#191;EST&Aacute; SEGURO QUE  DESEA ACTIVAR EL SUMINISTRO&#63;</span>
        <div id="mensajeConfirmarActivarSumin_CAT" ></div></b>
</div>
<script type="text/javascript">
    iniciar_activarSuministro_CAT();
</script>




