<%-- 
    Document   : administrarSistema
    Created on : 03/05/2013, 08:06:45 AM
    Author     : cristina
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>



<div id="divPadreVA_ISI"  style="text-transform: uppercase">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Administrar Sistema</p>  
            <div  id="mensaje_IST" class="lbinfo mensaje"> COMPLETAR DATOS OBLIGATORIOS </div>
            <table >
                <thead>
                    <tr>
                        <th class="w30"></th>
                        <th class="w70"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr >
                        <td>Código</td>
                        <td >
                            <input type="text" id="txtNroSistema_IST" name="txtNroSistema_IST" maxlength="11" class="w20 textUpper "   onkeydown="return permiteOnkeyDown(event, 'num')"  tabindex="5"/>
                            <label > (presione enter para verificar si existe el Sistema)</label>
                        </td>                

                    </tr>
                    <tr>
                        <td>(*)Nombre</td>
                        <td>
                            <input type="text" id="txtNomSistema_IST" name="txtNomSistema_IST" maxlength="100" class="w90 textUpper " onkeypress="return permiteOnkeyPress(event, 'car')" ></input>                    
                        </td>
                    </tr>

                    <tr>
                        <td >
                            <input type="checkbox" id="chkSubsistema" >
                            <label id="idHabilitadoMRD_Rec" for="chkHabilitadoMRD_Rec">SubSistema de:</label>

                        </td>
                        <td >
                            <input type="text" id="txtIdSistemaPadre_IST" name="txtIdSistemaPadre_IUS" maxlength="50" class="w20 textUpper "  ></input>                                           
                            <input type="text" id="txtNomSistemaPadre_IST" name="txtNomSistemaPadre_IUS" maxlength="50" class="w70 textUpper " readonly="" ></input>                    
                        </td>
                    </tr>

                </tbody>
            </table>

            <div>
                <table class="w100"> 
                    <tr>
                        <td class="tdMid">
                            <div class="tdCent w100">  
                                <button type="button" id="btnGuardar_IST" name="btnGuardar_IST" >Guardar</button>&nbsp;&nbsp;&nbsp;
                                <button type="button" id="btnActualizar_IST" name="btnActualizar_IST"> Actualizar </button>&nbsp;&nbsp;&nbsp;
                                <button type="button" id="btnSalir_IST" name="btnSalir_IST"> Salir </button>&nbsp;&nbsp;&nbsp;
                            </div>
                        </td> 
                    </tr>
                </table>
            </div>
            <div id="dialog-Guardar_IST"></div>
            <div id="dialog-Actualiza_IST"></div>
            <div>
                <input type="hidden" id="idFlujoIst" name="idFlujoIst" value="${flowExecutionUrl}">  
            </div>

        </div>
    </div>

</div>

<script>
   
    inicia_adm_administrarSistemas();
    $(document).ready(function(){
        after_ready_adm_administrarSistemas();
    })
    
</script>