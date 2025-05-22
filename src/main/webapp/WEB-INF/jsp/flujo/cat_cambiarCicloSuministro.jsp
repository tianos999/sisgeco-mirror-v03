<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<div id="cat_cambiarCicloSuministro">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloPrincipalRS_Cat">ASIGNAR CICLO A SUMINISTRO</p>
            <div  id="mensajeCCS_Cat" class="lbinfo mensaje"> COMPLETAR DATOS OBLIGATORIOS </div>
            <div>
                <table  cellspacing="5" class="w55">
                    <thead>
                        <tr><th class="w30"></th><th class="w10"></th><th class="w30"></th><th class="w25"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq">SUMINISTRO</td>
                            <td colspan="2"><input type="text" id="txtNumInscripcionCCS_Cat" name="txtNumInscripcionCCS_Cat" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/></td>
                            <td class="tdDer"><button type="button" id="btnBuscarCCS_Cat" name="btnBuscarCCS_Cat">BUSCAR</button></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">CICLO</td>
                            <td><input type="text" id="txtIdCicloCCS_Cat" name="txtIdCicloCCS_Cat" class="w90 tdCent" disabled></td>
                            <td><input type="text" id="txtDescCicloCCS_Cat" name="txtDescCicloCCS_Cat" class="w95" disabled></td>                          
                        </tr>
                        <tr>
                            <td></td>
                            <td colspan="2" class="tdCent"><button type="button" id="btnAsignarCCS_Cat" name="btnAsignarCCS_Cat" class="w65">ASIGNAR CICLO</button></td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaUpdateCCS_Cat"></div>
<script type="text/javascript">        
    $(document).ready(function(){
        inicializar_cat_cambiarCicloSuministro();        
    });
</script>