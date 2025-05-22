<%-- 
    Document   : administrarRolesPreUsuario
    Created on : 04/08/2016, 11:47:50 AM
    Author     : Luis Gabriel
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<div id="divNPCU_SEG" style="text-transform: uppercase">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloNPCU_SEG">ASIGNACI&Oacute;N DE NOTIFICACIONES POR CORREO</p>    
            <hr>
            <div  id="mensaje_NPCU" class="lbinfo mensaje"> 
                <span class="lbinfo" >INGRESE ID DE USUARIO</span>
            </div>
            <hr>
            <div>
                <table>
                    <tr>
                        <td>Id Usuario</td>
                        <td>
                            <input type="text" id="txtIdUsuarioNPCU_Seg" name="txtIdUsuarioNPCU_Seg" maxlength="8" class="textUpper tdCent"></input>                            
                        </td>
                        <td>
                            <button type="button" id="btnBusUsuarioNPCU_Seg" name="btnBusUsuarioNPCU_Seg" >Buscar</button>
                        </td>
                    </tr>

                </table>
                <br>
                <hr>
                <br>    
                <table class="w80">
                    <thead>
                    <th class="w20"></th>
                    <th class="w75"></th>
                    </thead>
                    <tr>
                        <td>
                            Usuario    
                        </td>
                        <td>
                            <input type="text" id="txtNombreUsuarioNPCU_Seg" name="txtNombreUsuarioNPCU_Seg" maxlength="50" class="w90" readonly=""></input>
                        </td>
                    </tr>
                    <tr>
                        <td>TIPO NOTIFICACI&Oacute;N</td>
                        <td>
                            <input type="text" id="idTipoNotificacionNPCU_Seg" name="idTipoNotificacionNPCU_Seg" maxlength="4" class="w10"></input>
                            <input type="text" id="descTipoNotificacionNPCU_Seg" name="descTipoNotificacionNPCU_Seg" maxlength="4" class="w85"></input>
                        </td>
                    </tr>
                    <tr>
                        <td>OBSERVACI&Oacute;N</td>
                        <td>
                            <textarea id="observacionNPCU_Seg"name="observacionNPCU_Seg" class="textUpper" rows="3" cols="30"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car');" style="width: 450px;height: 40px;"></textarea>
                        </td>
                    </tr>
                </table>
                <button type="button" id="btnAsignarUsuarioNPCU_Seg" name="btnAsignarUsuarioNPCU_Seg" >AGREGAR A LISTA DE NOTIFICACIONES</button>
                <br><br>
                <hr>
                <br>
                <table id='tablaNPCU_Seg'></table><div id='pTablaNPCU_Seg'></div>
                <br>
                <button type="button" id="btnGuardarNotificacionesNPCU_Seg" name="btnGuardarNotificacionesNPCU_Seg" >GUARDAR</button>
            </div>

        </div>
    </div>
</div>
<div id="dialog-ConfirmaGuardarNotificaciones_NPCU_Seg"></div>
<script>
    var listaTipoNotificaciones =${listaTipoNotificaciones};
    iniciaNotificacionesDeCorreo();
</script>