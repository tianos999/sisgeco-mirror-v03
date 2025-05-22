<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div id="divPadreFS_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all">B&Uacute;SQUEDA DE SOLICITUDES</p>
            <hr><div class=" mensaje" id="mensajeFS_Mac"><span class="lbinfo">COMPLETE TODOS LOS CAMPOS O BUSQUE POR FECHAS O N&Uacute;MEROS</span></div><hr>
            <div class="w60" id="divInputsFS_Mac">  
                <table border="0">
                    <thead>
                        <tr>
                            <th class="w25"></th>
                            <th class="w35"></th>
                            <th class="w15"></th>
                            <th class="w30"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq" colspan="4"><input type="radio"  id="chkDocSF_Mac" name="chkOptionSF_Mac"/><label for="chkDocSF_Mac"><strong>POR DOCUMENTO</strong></label></td>                            
                        </tr>
                        <tr>
                            <td class="tdIzq">TIPO DOC.</td>
                            <td>
                                <input type="text" id="txtIdTipoDocFS_Mac" name="txtIdTipoDocFS_Mac" class="w25 tdCent clDocSF_Mac" tabindex="1" disabled/>
                                <input type="text" id="txtDescTipoDocFS_Mac" name="txtDescTipoDocFS_Mac"  class="w55 textUpper clDocSF_Mac" readonly tabindex="2" disabled/>
                            </td>
                            <td class="tdIzq">NUM. DOC.</td>
                            <td ><input type="text" id="txtDocFS_Mac" name="txtDocFS_Mac" class="w85 tdCent clDocSF_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" tabindex="3" disabled/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq" colspan="4"><input type="radio" id="chkSolSF_Mac" name="chkOptionSF_Mac"/><label for="chkSolSF_Mac"><strong>POR SOLICITANTE</strong></label></td>                            
                        </tr>
                        <tr>
                            <td class="tdIzq">APELLIDOS - NOMBRE</td>
                            <td colspan="3">
                                <input type="text" id="txtSolicitanteFS_Mac" name="txtSolicitanteFS_Mac" class="w100 w100 textUpper clSolFS_Mac" tabindex="1" disabled/>                                
                            </td>

                        </tr>
                        <tr>
                            <td class="tdIzq" colspan="4"></td>                            
                        </tr>
                        <tr>
                            <td class="tdIzq" colspan="4"><input type="radio" id="chkFechasSF_Mac" name="chkOptionSF_Mac"/><label for="chkFechasSF_Mac"><strong>POR FECHAS</strong></label></td>                            
                        </tr>
                        <tr>
                            <td>FECHA INICIO</td>
                            <td><input id="txtFechaInicioFS_Mac" name="txtFechaInicioFS_Mac" class="w85 tdCent clFechasSF_Mac" readonly /></td>
                            <td>FECHA FIN</td>
                            <td><input id="txtFechaFinFS_Mac" name="txtFechaFinFS_Mac" class="w85 tdCent clFechasSF_Mac" readonly /> </td>
                        </tr>
                    </tbody>
                </table>
                <br>
                <button id="btnBuscarFS_Mac" name="btnBuscarFS_Mac" type="button" class="tdCent" disabled="">BUSCAR</button>
                <button id="btnRefrescarFS_Mac" name="btnRefrescarFS_Mac" type="button" class="tdCent" disabled="">LIMPIAR</button>
                <br><br>                
            </div>
            <div class="w90">
                <div id="tablaFS_Mac" >
                </div>
            </div>
        </div>
        <input type="hidden" id="txtHFlujoFS_Mac" name="txtHFlujoFS_Mac" value="${flowExecutionUrl}"/>
    </div>
</div>

<script type="text/javascript">
    inicializar_mac_filtroSolicitudes(${listaTipoDocSolicitante});
    $(document).ready(function(){
        after_ready_mac_filtroSolicitudes(${fechaActual.getFecha()});
    });
</script>
