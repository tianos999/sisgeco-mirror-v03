<%-- 
    Document   : administrarRolesPreUsuario
    Created on : 30/05/2013, 11:47:50 AM
    Author     : cristina
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<div id="divRPU_SEG" style="text-transform: uppercase">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloRPU_SEG">ASIGNACI&Oacute;N DE ROLES PREDETERMINADOS</p>    
            <hr>
            <div  id="mensaje_RPU" class="lbinfo mensaje"> 
                <span class="lbinfo" >INGRESE ID DE USUARIO</span>
            </div>
            <hr>
            <div>
                <table>
                    <tr>
                        <td>Id Usuario</td>
                        <td>
                            <input type="text" id="txtIdUsuarioRPU_Seg" name="txtIdUsuarioRPU_Seg" maxlength="8" class="textUpper tdCent"></input>                            
                        </td>
                        <td>
                            <button type="button" id="btnBusUsuarioRPU_Seg" name="btnBusUsuarioRPU_Seg" >Buscar</button>
                        </td>
                    </tr>

                </table>
                <br>
                <hr>
                <br>    
                <table class="w70">
                    <thead>
                    <th class="w30"></th>
                    <th class="w70"></th>
                    </thead>
                    <tr>
                        <td>
                            Usuario    
                        </td>
                        <td>
                            <input type="text" id="txtNombreUsuarioRPU_Seg" name="txtNombreUsuarioRPU_Seg" maxlength="50" class="w90" readonly=""></input>
                        </td>
                    </tr>
                    <tr>
                        <td>Rol Predeterminado</td>
                        <td>
                            <input type="text" id="idRolPreRPU_Seg" name="idRolPreRPU_Seg" maxlength="4" class="w10"></input>
                            <input type="text" id="desRolPreRPU_Seg" name="desRolPreRPU_Seg" maxlength="4" class="w80"></input>
                        </td>
                    </tr>
                </table>
                <button type="button" id="btnAsignarUsuarioRPU_Seg" name="btnAsignarUsuarioRPU_Seg" >Asignar</button>
                <br>
                <!--<hr>-->
            </div>

        </div>
    </div>
</div>
<script>
    iniciaAsignaRolPredeterminado();
</script>