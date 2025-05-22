<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<div id="divDerivarSolicitudes">    
        <div class="toggler">
            <div id="effect" class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all" id="tituloCabeceraDS_Mac">DERIVAR SOLICITUDES ${area.descripcion}</p>
                <div class="tdCent h30px">
                    <label for="txtNumBuscarSolicitudDS_Mac"> N&deg; SOLICITUD &nbsp;</label>
                    <input type="text" id="txtNumBuscarSolicitudDS_Mac" name="txtNumBuscarSolicitudDS_Mac" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="8" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                    <button type="button" tabindex="2" id="btnBuscarSolicitudDS_Mac" name="btnBuscarSolicitudDS_Mac">Buscar</button>                    
                </div>
                <hr><div id="mensajeBuscarDS_Mac" class="mensaje "><span class="lbinfo">INGRESE N&Uacute;MERO DE SOLICITUD</span></div><hr>
                <table class="w90 tdCent" >
                    <thead>
                        <tr><th class="w15"></th><th class="w20"></th> <th class="w15"></th><th class="w20"> <th class="w15"></th><th class="w15"></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq">N&ordm; solicitud </td>
                            <td><input tabindex="1" type="text" id="txtNumSolicitudDS_Mac" name="txtNumSolicitudDS_Mac"  style="font-weight: bold" class="txtLabel"  /></td>  
                            <td class="tdIzq"> Estado Solicitud </td>
                            <td ><input type="text"  id="estadoSolDS_Mac" name="estadoSolDS_Mac"  class="txtLabel" /></td>                            
                            <td class="tdIzq"> Cod. catastral </td>
                            <td ><input type="text"  id="codCatastralDS_Mac" name="codCatastralDS_Mac"  class="txtLabel" /></td>                            
                        </tr>                    
                        <tr>
                            <td class="tdIzq">Cliente </td>
                            <td colspan="5"><input type="text" id="nomClienteDS_Mac" name="nomClienteDS_Mac" class="txtLabel tdIzq"/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Direcci&oacute;n del predio </td>
                            <td colspan="5"><input type="text" id="direccionDS_Mac" name="direccionDS_Mac" class="txtLabel tdIzq"/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq tdTop">Servicio solicitado </td>
                            <td colspan="5"><div type="text" id="servSolicitadoDS_Mac" name="servSolicitadoDS_Mac" class="tdIzq textUpper txtLabel"  /></td>
                        </tr>    
                        <tr id="rowEstablecimientoDS_Mac">
                            <td class="tdIzq">Establecimiento </td>
                            <td colspan="5"><input type="text" id="establecimientoDS_Mac" name="establecimientoDS_Mac" class="txtLabel tdIzq"/></td>
                        </tr>
                    </tbody>
                </table>
                <table class="w75 tdCent" style="padding-top: 20px">
                    <thead>
                        <tr>
                            <th class="w40"></th><th class="w10"></th><th class="w30"></th><th class="w20"></th>
                        </tr>	 
                    </thead>
                    <tbody> 
                        <tr>
                            <td  class="tdIzq tdMid" >(*)TAREA REALIZADA: </td>
                            <td colspan="2"><textarea tabindex="3" id="txtTareaAreaActualDS_Mac" rows="5" cols="50" name="txtTareaAreaActualDS_Mac" class="textUpper" onkeydown="return permiteOnkeyDown(event,'all');" ></textarea>
                            </td>
                        </tr>
                        <tr><td class="tdIzq" >(*)FECHA DE TAREA REALIZADA: </td>
                            <td colspan="2"><input tabindex="4" type="text" id="txtfechaTareaRealizadaDS_Mac" style="width:98%; font-weight: bold" name="txtfechaTareaRealizadaDS_Mac" readonly  /></td>  
                        </tr>                    
                        <tr>
                            <td class="tdIzq">(*)DERIVAR A: </td>
                            <td class="tdIzq"><input tabindex="5" type="text" id="txtIdAreaSiguienteDS_Mac" name="txtIdAreaSiguienteDS_Mac" class="w90 tdCent" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num_car');" /></td>
                            <td><input type="text" id="txtDescAreaSiguienteDS_Mac" name="txtDescAreaSiguienteDS_Mac"  style="width: 98%;"  maxlength="" readonly/></td>
                        </tr>

                        <tr>
                            <td  class="tdIzq tdMid">(*)TAREA A REALIZAR: </td>
                            <td colspan="2"><textarea tabindex="6"  id="txtTareaAreaSiguienteDS_Mac" rows="5" name="txtTareaAreaSiguienteDS_Mac" cols="50"  class="textUpper" onkeydown="return permiteOnkeyDown(event,'all');"  ></textarea></td>
                        </tr>
                        <tr>
                            <td ><input id="txtmsg1CartaAS" name="txtmsg1CartaAS" type="hidden" /></td>
                            <td ><input id="txtmsg2CartaAS" name="txtmsg2CartaAS" type="hidden" /></td>
                        </tr>

                        <tr><td colspan="4"><p></p></td></tr>
                        <tr>
                            <td align="center" colspan="4">                                
                                <button type="button" id="btnNuevoSolicitudDS_Mac" name="btnNuevoSolicitudDS_Mac" tabindex="8">NUEVO</button>
                                <button type="button" id="btnAtenderSolicitudDS_Mac" name="btnAtenderSolicitudDS_Mac" tabindex="7">Derivar Solicitud</button>                                                          
                            </td>
                        <tr>
                            <td class="tdCent" colspan="4">
                                <input type="hidden" id="hddIdAreaDS_Mac" name="hddIdAreaDS_Mac" value="${idArea}" />
                                <input type="hidden" id="idFlujoDS_Mac" name="idFlujoDS_Mac" value="${flowExecutionUrl}" />      
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>    
</div>
<div id="dialog-ImprimirCartaAS" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
<div id="dialog-HacerCartAS" title="MENSAJE DE CONFIRMACI&Oacute;N">
<table width="100%">
        <tr><td>A traves de la presente...</td></tr>
        <tr><td><textarea  maxlength="500" id="txt_hacercartaAS_1" name="txt_hacercartaAS_1" cols="40" rows="3" style="width: 90%;text-transform:uppercase" ></textarea></td></tr>
        <tr><td>Por lo tanto ...</td></tr>
        <tr><td><textarea  maxlength="500" id="txt_hacercartaAS_2" name="txt_hacercartaAS_2" cols="40" rows="3"   style="width: 90%;text-transform:uppercase"></textarea></td></tr>
</table>
</div>
<div id="dialog-DerivarSolicitud" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
<div id="dialog-NuevoSolicitud" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
<script type="text/javascript">    
    $(document).ready(function(){
        inicializar_cat_derivarSolicitudes(${listaTipoAreaSolicitud},'${fechaActual.getFecha()}');  
    });
      
</script>
