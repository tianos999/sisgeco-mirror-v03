<%-- 
    Document   : cat_asignaGrupo
    Created on : 18/10/2011, 03:25:46 PM
    Author     : pablojesus
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<div id="cat_asignaGrupoIndividual">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloPrincipalRS_Cat">ASIGNAR GRUPO INDIVIDUAL</p>
            <div  id="mensajeAGI_Cat" class="lbinfo mensaje"> COMPLETAR DATOS OBLIGATORIOS </div>
            <div>
                <table  cellspacing="5" class="w60">
                    <thead>
                        <tr><th class="w15"></th><th class="w5"></th><th class="w30"></th><th class="w15"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq">SUMINISTRO</td>
                            <td colspan="2" class="tdIzq"><input type="text" id="txtNumInscripcionAGI_Cat" name="txtNumInscripcionAGI_Cat" class="w100 tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3" /></td>
                            <td class="tdDer"><button type="button" id="btnBuscarAGI_Cat" name="btnBuscarAGI_Cat" class="w90">BUSCAR</button></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">GRUPO</td>
                            <td><input type="text" id="txtIdGrupoAGI_Cat" name="txtIdGrupoAGI_Cat" class="w100 tdCent" disabled></td>
                           <td><input type="text" id="txtDescGrupoAGI_Cat" name="txtDescGrupoAGI_Cat" class="w100" disabled></td>                          
                        </tr>
                        <tr id="trMotivoQuitarGrupoAGI_Cat">
                            <td class="tdIzq">(*) MOTIVO DE RETIRO</td>
                            <td colspan="2" class="tdCent"><textarea id="txtObservacionesQuitarAGI_Cat" cols="40" rows="1" maxlength="50" class="textUpper"></textarea></td>
                        </tr>
                        <tr>
                            <td></td>
                            <td colspan="2" class="tdCent"><button type="button" id="btnAsignarAGI_Cat" name="btnAsignarAGI_Cat" class="w55">GUARDAR</button></td>
                            <td><input type="checkbox" class="middle" id="chkQuitarGrupoAGI_Cat" name="chkQuitarGrupoAGI_Cat" /><label class="middle" for="chkQuitarGrupoAGI_Cat"> Retirar de Grupo</label></td>
                            <td><input type="checkbox" class="middle" id="chkGrupoImpresionRecibosAGI_Cat" name="chkGrupoImpresionRecibosAGI_Cat" /><label class="middle" for="chkGrupoImpresionRecibosAGI_Cat">Grupo para Impresi&oacute;n de recibos</label></td>
                        </tr>
                        
                    </tbody>
                </table>
            </div>
            <br/>
            
        </div>
    </div>
</div>
<div id="dialog-ConfirmaUpdateAGI_Cat"></div>
<script type="text/javascript">    
    $(document).ready(function(){
        var listaGrupos = ${listaGrupos};
        inicializar_cat_asignaGrupoIndividual();
        after_ready_cat_asignaGrupoIndividual(listaGrupos);
    });    
</script>