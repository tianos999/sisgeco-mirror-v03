<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<div id="divCatAsignaGrupoMasivo">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloPrincipalRS_Cat">ASIGNAR GRUPO MASIVO</p>
            <div  id="mensajeAGM_Cat" class="lbinfo mensaje"> COMPLETAR DATOS OBLIGATORIOS </div>
            <br/>
            <div class="tdCent w100">
                <table >
                    <thead>
                        <tr><th class="w35"></th><th class="w65"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdTop">
                                <table cellspacing="4" class="tdIzq w95" >
                                    <thead>
                                        <tr>
                                            <th class="w25"></th>
                                            <th class="w15"></th>
                                            <th class="w45"></th>
                                        </tr>
                                    </thead>
                                    <tbody>                                        
                                        <tr>
                                            <td class="tdIzq">GRUPO</td>
                                            <td>
                                                <input type="text" id="txtIdGrupoAGM_Cat" name="txtIdGrupoAGM_Cat" class="textUpper w100 tdCent" >
                                            </td>
                                            <td>
                                                <input type="text" id="txtDescGrupoAGM_Cat" name="txtDescGrupoAGM_Cat" class="textUpper w100" readonly>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq" >SUMINISTRO</td>
                                            <td colspan="2">
                                                <input type="text" id="txtNumInscripcionAGM_Cat" name="txtNumInscripcionAGM_Cat" class="w100" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num');" placeholder="B&Uacute;SQUEDA AVANZADA CON F3"/>
                                            </td>                            
                                        </tr>
                                        <tr>
                                            <td class="tdCent" colspan="3">
                                                <button type="button" id="btnAgregarAGM_Cat" name="btnAgregarAGM_Cat">AGREGAR</button>
                                            </td>                                                     
                                        </tr>
                                    </tbody>
                                </table> 
                            </td>
                            <td class="tdTop">                                
                                <div id="tablaAGM_Cat" class="w95"></div>
                                <br/>
                                <button type="button" id="btnAsignarAGM_Cat" name="btnAsignarAGM_Cat">GUARDAR</button>
                                <input type="checkbox" class="middle" id="chkGrupoImpresionRecibosAGM_Cat" name="chkGrupoImpresionRecibosAGM_Cat" /><label class="middle" for="chkGrupoImpresionRecibosAGM_Cat">Grupo para Impresi&oacute;n de recibos</label>
                            </td>
                        </tr>
                    </tbody>
                </table>                               
            </div>
            <br/>
            <div  id="mensaje2AGI_Cat" class="lbFracaso mensaje"></div>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaAsignaAGM_Cat"></div>
<script type="text/javascript">
    inicializar_cat_asignaGrupoMasivo(${listaGrupos});
    $(document).ready(function(){
        after_ready_cat_asignaGrupoMasivo();        
    }); 
</script>