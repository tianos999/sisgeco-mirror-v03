<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<!DOCTYPE html>
<div id="divPadreAR_Fac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">DERIVAR APELACI&Oacute;N - ${area.descripcion}</p>
            <div class="tdCent h30px">
                <label for="txtNumApelacionBuscarARA_Mac"> N&Uacute;MERO DE APELACI&Oacute;N &nbsp;</label>
                <input type="text" id="txtNumApelacionBuscarARA_Mac" name="txtNumApelacionBuscarARA_Mac" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="8" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button type="button" tabindex="2" id="btnBuscarApelacionARA_Mac" name="btnBuscarApelacionARA_Mac">Buscar</button>                    
            </div>
            <hr><div id="mensajeARA_Mac" class="mensaje "><span class="lbinfo">INGRESE N&Uacute;MERO DE APELACI&Oacute;N</span></div><hr>
            <table class="w90" align="center"  id="divDataARA_Mac">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></tr>
                </thead>
                <tbody>
                    <tr><td align="left">N&ordm; apelaci&oacute;n </td>
                        <td><input tabindex="1" type="text" id="txtNumApelacionARA_Mac" name="txtNumApelacionARA_Mac"  style="font-weight: bold" class="txtLabel"  /></td>  
                        <td align="left"> Cod. catastral </td>
                        <td ><input type="text"  id="codCatastralARA_Mac" name="codCatastralARA_Mac"  class="txtLabel" /></td>                            
                    </tr>
                    <tr>
                        <td align="left">Descripcion del reclamo </td>
                        <td colspan="3"><input type="text" id="desApelacionARA_Mac" name="desApelacionARA_Mac" class="txtLabel"  /></td>
                    </tr>
                    <tr>
                        <td align="left">Cliente </td>
                        <td colspan="3"><input type="text" id="nomClienteARA_Mac" name="nomClienteARA_Mac" align="left" class="txtLabel"  /></td>
                    </tr>
                    <tr>
                        <td align="left">Direcci&oacute;n del predio </td>
                        <td colspan="3"><input type="text" id="direccionARA_Mac" name="direccionARA_Mac" align="left" class="txtLabel"  /></td>
                    </tr>
                    <tr id="rowEstablecimientoARA_Mac">
                        <td align="left">Establecimiento </td>
                        <td colspan="3"><input type="text" id="establecimientoARA_Mac" name="establecimientoARA_Mac" align="left" class="txtLabel"  /></td>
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
                        <td colspan="2"><textarea tabindex="3" id="txtTareaAreaActualARA_Mac" rows="3" cols="35" name="txtTareaAreaActualARA_Mac" class="textUpper" onkeypress="return permite(event,'num_car');" ></textarea>
                        </td>
                    </tr>
                    <tr><td align="left" >(*)FECHA DE TAREA REALIZADA: </td>
                        <td colspan="2"><input tabindex="4" type="text" id="txtfechaTareaRealizadaARA_Mac" name="txtfechaTareaRealizadaARA_Mac" style="width:98%;font-weight: bold" readonly  /></td>  
                    </tr>                    
                    <tr>
                        <td>(*)DERIVAR A: </td>
                        <td align="left"><input tabindex="5" type="text" id="txtIdAreaSiguienteARA_Mac" name="txtIdAreaSiguienteARA_Mac" class="w90 tdCent" maxlength="3" /></td>
                        <td><input type="text" id="txtDescAreaSiguienteARA_Mac" name="txtDescAreaSiguienteARA_Mac"  style="width: 98%;"  maxlength="" readonly/></td>
                    </tr>

                    <tr>
                        <td  align="left" class="tdMid" >(*)TAREA A REALIZAR: </td>
                        <td colspan="2"><textarea tabindex="6"  id="txtTareaAreaSiguienteARA_Mac" rows="3" name="txtTareaAreaSiguienteARA_Mac" cols="35"  class="textUpper" onkeypress="return permite(event,'num_car');"  ></textarea></td>
                    </tr>
                    <tr>
                        <td ><input id="txtmsg1CartaARA_Mac" name="txtmsg1CartaARA_Mac" type="hidden" /></td>
                        <td ><input id="txtmsg2CartaARA_Mac" name="txtmsg2CartaARA_Mac" type="hidden" /></td>
                    </tr>

                    <tr><td><p></p></td></tr>
                    <tr>
                        <td align="center" colspan="3">
                            <button type="button" id="btnNuevoApelacionARA_Mac" name="btnNuevoApelacionARA_Mac" tabindex="8">NUEVO</button>
                            <button type="button" id="btnAtenderApelacionARA_Mac" name="btnAtenderApelacionARA_Mac" tabindex="7">Derivar Apelacion</button></td>
                        <td align="center" colspan="3">
                            <input type="hidden" id="hddIdAreaARA_Mac" name="hddIdAreaARA_Mac" value="${idArea}" />
                            <input type="hidden" id="idFlujoARA_Mac" name="idFlujoARA_Mac" value="${flowExecutionUrl}" />      
                        </td>
                    </tr>
                </tbody>
            </table>
        </div>
    </div>
    <div id="dialog-ImprimirCartaARA_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
    <div id="dialog-AtenderApelacionARA_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
    <div id="dialog-NuevoApelacionARA_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>   
</div>
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_Sis_derivarRecursoApelacion(${listaTipoAreaSolicitud},'${fechaActual.getFecha()}');  
    });
</script>
