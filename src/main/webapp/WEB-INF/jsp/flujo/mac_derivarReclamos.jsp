<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<!DOCTYPE html>
<div id="divPadreAR_Fac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">DERIVAR RECLAMOS - ${area.descripcion}</p>
            <div class="tdCent h30px">
                <label for="txtNumReclamoBuscarAR_Mac"> N&Uacute;MERO DE RECLAMO &nbsp;</label>
                <input type="text" id="txtNumReclamoBuscarAR_Mac" name="txtNumReclamoBuscarAR_Mac" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="8" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button type="button" tabindex="2" id="btnBuscarReclamoAR_Mac" name="btnBuscarReclamoAR_Mac">Buscar</button>                    
            </div>
            <hr><div id="mensajeAR_Mac" class="mensaje "><span class="lbinfo">INGRESE N&Uacute;MERO DE RECLAMO</span></div><hr>
            <table class="w90" align="center" id="divDataAR_Mac">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></tr>
                </thead>
                <tbody>
                    <tr><td align="left">N&ordm; reclamo </td>
                        <td><input tabindex="1" type="text" id="txtNumReclamoAR_Mac" name="txtNumReclamoAR_Mac"  style="font-weight: bold" class="txtLabel"  /></td>  
                        <td align="left"> Cod. catastral </td>
                        <td ><input type="text"  id="codCatastralAR_Mac" name="codCatastralAR_Mac"  class="txtLabel" /></td>                            
                    </tr>
                    <tr>
                        <td align="left">Descripcion del reclamo </td>
                        <td colspan="3"><input type="text" id="desReclamoAR_Mac" name="desReclamoAR_Mac" class="txtLabel"  /></td>
                    </tr>
                    <tr>
                        <td align="left">Cliente </td>
                        <td colspan="3"><input type="text" id="nomClienteAR_Mac" name="nomClienteAR_Mac" align="left" class="txtLabel"  /></td>
                    </tr>
                    <tr>
                        <td align="left">Direcci&oacute;n del predio </td>
                        <td colspan="3"><input type="text" id="direccionAR_Mac" name="direccionAR_Mac" align="left" class="txtLabel"  /></td>
                    </tr>
                    <tr id="rowEstablecimientoAR_Mac">
                        <td align="left">Establecimiento </td>
                        <td colspan="3"><input type="text" id="establecimientoAR_Mac" name="establecimientoAR_Mac" align="left" class="txtLabel"  /></td>
                    </tr>
                </tbody>
            </table>
            <table width="70%" align="center" style="padding-top: 20px">

                <thead>
                    <tr>
                        <th width="40%"></th>
                        <th width="10%"></th>
                        <th width="30%"></th>
                    </tr>	 
                </thead>
                <tbody> 
                    <tr>
                        <td  align="left" class="tdMid" >(*)TAREA REALIZADA: </td>
                        <td colspan="2"><textarea tabindex="3" id="txtTareaAreaActualAR_Mac" rows="3" cols="35" name="txtTareaAreaActualAR_Mac" class="textUpper" onkeypress="return permite(event,'num_car');" ></textarea>
                        </td>
                    </tr>
                    <tr><td align="left" >(*)FECHA DE TAREA REALIZADA: </td>
                        <td colspan="2"><input tabindex="4" type="text" id="txtfechaTareaRealizadaAR_Mac" style="width:98%" name="txtfechaTareaRealizadaAR_Mac" style="font-weight: bold" readonly  /></td>  
                    </tr>                    
                    <tr>
                        <td>(*)DERIVAR A: </td>
                        <td align="left"><input tabindex="5" type="text" id="txtIdAreaSiguienteAR_Mac" name="txtIdAreaSiguienteAR_Mac" class="w90 tdCent" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num_car');" /></td>
                        <td><input type="text" id="txtDescAreaSiguienteAR_Mac" name="txtDescAreaSiguienteAR_Mac"  style="width: 98%;"  maxlength="" readonly/></td>
                    </tr>

                    <tr>
                        <td  align="left" class="tdMid" >(*)TAREA A REALIZAR: </td>
                        <td colspan="2"><textarea tabindex="6"  id="txtTareaAreaSiguienteAR_Mac" rows="3" name="txtTareaAreaSiguienteAR_Mac" cols="35"  class="textUpper" onkeypress="return permite(event,'num_car');"  ></textarea></td>
                    </tr>
                    <tr>
                        <td ><input id="txtmsg1CartaAR_Mac" name="txtmsg1CartaAR_Mac" type="hidden" /></td>
                        <td ><input id="txtmsg2CartaAR_Mac" name="txtmsg2CartaAR_Mac" type="hidden" /></td>
                    </tr>

                    <tr><td><p></p></td></tr>
                    <tr>
                        <td align="center" colspan="3">
                            <button type="button" id="btnNuevoReclamoAR_Mac" name="btnNuevoReclamoAR_Mac" tabindex="8">NUEVO</button>
                            <button type="button" id="btnDerivarReclamoAR_Mac" name="btnDerivarReclamoAR_Mac" tabindex="7">Derivar Reclamo</button></td>
                        <td align="center" colspan="3">
                            <input type="hidden" id="hddIdAreaAR_Mac" name="hddIdAreaAR_Mac" value="${idArea}" />
                            <input type="hidden" id="idFlujoAR_Mac" name="idFlujoAR_Mac" value="${flowExecutionUrl}" />      
                        </td>
                    </tr>
                </tbody>
            </table>
        </div>
    </div>
    <div id="dialog-ImprimirCartaAR_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
    <div id="dialog-DerivarReclamoAR_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
    <div id="dialog-NuevoReclamoAR_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>   
</div>
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_Mac_derivarReclamos(${listaTipoAreaSolicitud},'${fechaActual.getFecha()}');  
    });
</script>
