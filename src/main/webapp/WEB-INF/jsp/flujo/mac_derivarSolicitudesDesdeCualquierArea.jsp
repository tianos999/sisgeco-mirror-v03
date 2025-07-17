<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<div id="divDerivarSolicitudDesdeCualquierArea">    
    <div class="toggler">
            <div id="effect" class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all" id="tituloCabeceraDSDCA_Mac">DERIVAR SOLICITUD DESDE CUALQUIER &Aacute;REA</p>
                <div class="tdCent h30px">
                    <label for="txtNumBuscarSolicitudDSDCA_Mac"> N&deg; SOLICITUD &nbsp;</label>
                    <input type="text" id="txtNumBuscarSolicitudDSDCA_Mac" name="txtNumBuscarSolicitudDSDCA_Mac" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="8" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                    <button type="button" tabindex="2" id="btnBuscarSolicitudDSDCA_Mac" name="btnBuscarSolicitudDSDCA_Mac">Buscar</button>                    
                </div>                
                <hr/><div id="mensajeDSDCA_Mac" class="mensaje "><span class="lbinfo">INGRESE N&Uacute;MERO DE SOLICITUD</span></div><hr/>
                <table class="w90 tdCent" >
                    <thead>
                        <tr><th class="w15"></th><th class="w20"></th> <th class="w15"></th><th class="w20"> <th class="w15"></th><th class="w15"></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq">N&ordm; solicitud </td>
                            <td><input tabindex="1" type="text" id="txtNumSolicitudDSDCA_Mac" name="txtNumSolicitudDSDCA_Mac"  style="font-weight: bold" class="txtLabel"  /></td>  
                            <td class="tdIzq"> Estado Solicitud </td>
                            <td ><input type="text"  id="estadoSolDSDCA_Mac" name="estadoSolDSDCA_Mac"  class="txtLabel" /></td>                            
                            <td class="tdIzq"> Cod. catastral </td>
                            <td ><input type="text"  id="codCatastralDSDCA_Mac" name="codCatastralDSDCA_Mac"  class="txtLabel" /></td>                            
                        </tr>                    
                        <tr>
                            <td class="tdIzq">Cliente </td>
                            <td colspan="5"><input type="text" id="nomClienteDSDCA_Mac" name="nomClienteDSDCA_Mac" class="txtLabel tdIzq"  /></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Direcci&oacute;n del predio </td>
                            <td colspan="5"><input type="text" id="direccionDSDCA_Mac" name="direccionDSDCA_Mac" class="txtLabel tdIzq"  /></td>
                        </tr>
                        <tr>
                            <td class="tdIzq tdTop">Servicio solicitado </td>
                            <td colspan="5"><div id="servSolicitadoDSDCA_Mac" class="textUpper txtLabel tdIzq" ></div></td>
                        </tr>    
                        <tr id="rowEstablecimientoDSDCA_Mac">
                            <td class="tdIzq">Establecimiento </td>
                            <td colspan="5"><input type="text" id="establecimientoDSDCA_Mac" name="establecimientoDSDCA_Mac" class="txtLabel tdIzq"  /></td>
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
                            <td class="tdIzq">(*)&Aacute;REA ACTUAL: </td>
                            <td class="tdIzq"><input tabindex="5" type="text" id="txtIdAreaActualDSDCA_Mac" name="txtIdAreaActualDSDCA_Mac" class="w90 tdCent" maxlength="3" disabled="true"/></td>
                            <td><input type="text" id="txtDescAreaActualDSDCA_Mac" name="txtDescAreaActualDSDCA_Mac"  style="width: 98%;"  readonly/></td>
                            <td></td>
                        </tr>
                        <tr>
                            <td class="tdIzq tdMid" >(*)TAREA REALIZADA: </td>
                            <td colspan="2" class="tdIzq"><textarea tabindex="3" id="txtTareaAreaActualDSDCA_Mac" rows="5" cols="50" name="txtTareaAreaActualDSDCA_Mac" class="textUpper" onkeypress="return permite(event,'num_car');" ></textarea>
                            </td>
                            <td></td>
                        </tr>
                        <tr><td class="tdIzq" >(*)FECHA DE TAREA REALIZADA: </td>
                            <td colspan="2" class="tdIzq"><input tabindex="4" type="text" id="txtfechaTareaRealizadaDSDCA_Mac" style="width:98%; font-weight: bold" name="txtfechaTareaRealizadaDSDCA_Mac" readonly  /></td>  
                            <td></td>
                        </tr>                    
                        <tr>
                            <td class="tdIzq">(*)DERIVAR A: </td>
                            <td class="tdIzq"><input tabindex="5" type="text" id="txtIdAreaSiguienteDSDCA_Mac" name="txtIdAreaSiguienteDSDCA_Mac" class="w90 tdCent" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num_car');" /></td>
                            <td><input type="text" id="txtDescAreaSiguienteDSDCA_Mac" name="txtDescAreaSiguienteDSDCA_Mac"  style="width: 98%;"  readonly/></td>
                            <td></td>
                        </tr>
                        <tr>
                            <td  class="tdIzq tdMid" >(*)TAREA A REALIZAR: </td>
                            <td colspan="2" class="tdIzq"><textarea tabindex="6"  id="txtTareaAreaSiguienteDSDCA_Mac" rows="5" name="txtTareaAreaSiguienteDSDCA_Mac" cols="50"  class="textUpper" onkeypress="return permite(event,'num_car');"  ></textarea></td>
                            <td></td>
                        </tr>                        
                        <tr><td colspan="4"><p></p></td></tr>
                        <tr>
                            <td class="tdCent" colspan="4">
                                <button type="button" id="btnNuevoSolicitudDSDCA_Mac" name="btnNuevoSolicitudDSDCA_Mac" tabindex="8">NUEVO</button>
                                <button type="button" id="btnAtenderSolicitudDSDCA_Mac" name="btnAtenderSolicitudDSDCA_Mac" tabindex="7">Derivar Solicitud</button>
                            </td>                            
                        </tr>
                        <tr>
                            <td class="tdCent" colspan="4">
                                <input type="hidden" id="hddIdAreaDSDCA_Mac" name="hddIdAreaDSDCA_Mac" value="${idArea}" />
                                <input type="hidden" id="idFlujoDSDCA_Mac" name="idFlujoDSDCA_Mac" value="${flowExecutionUrl}" />      
                                <input type="hidden" id="derivarDesdeOtrasAreasDSDCA_Mac" name="derivarDesdeOtrasAreasDSDCA_Mac" value=""/>
                                <input type="hidden" id="derivarDesdeClienteDSDCA_Mac" name="derivarDesdeClienteDSDCA_Mac" value="" />
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
</div>
<div id="dialog-DerivarSolicitudDesdeCliente" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
<div id="dialog-NuevoSolicitudDesdeCliente" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
<script type="text/javascript">
    <security:authorize access="hasAuthority('PERFIL_MAC_DERSOLDESCLI')"> 
        $("#derivarDesdeClienteDSDCA_Mac").val("true");
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_DERSOLDESOTRARE')"> 
        $("#derivarDesdeOtrasAreasDSDCA_Mac").val("true");
    </security:authorize>
    $(document).ready(function(){
        inicializar_mac_derivarSolicitudesDesdeCualquierArea(${listaTipoAreaSolicitud},'${fechaActual.getFecha()}');  
    });
      
</script>
