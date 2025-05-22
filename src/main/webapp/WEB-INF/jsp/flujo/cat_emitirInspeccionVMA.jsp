<%-- 
    Document   : cat_emitirInspeccionVMA
    Created on : Jan 31, 2014, 11:07:52 AM
    Author     : christian
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divEmitirInspeccionEIVMA_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">EMITIR FORMATO DE INSPECCI&Oacute;N VMA</p>
            <div>
                <div class="tdCent h30px">SUMINISTRO &nbsp;
                    <input type="text" id="txtNumInscripcEIVMA_Cat" name="txtNumInscripcEIVMA_Cat" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="10" size="40" class="tdCent" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                    <button type="button" id="btnBuscarEIVMA_Cat" name="btnBuscarEIVMA_Cat">BUSCAR</button>
                </div>
                <hr/><div id="mensajeEIVMA_Cat" class="mensaje "><span class="lbinfo">Ingrese Suministro</span></div><hr/>
                <table width="90%" align="center">
                    <thead>
                        <tr><th class="w15"></th><th class="w45"></th> <th class="w15"></th><th class="w15"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td align="left">SUMINISTRO</td>
                            <td colspan="3"> <input type="text"  id="txtNumInscripcionEIVMA_Cat" name="txtNumInscripcionEIVMA_Cat" class="txtLabel" align="left" disabled /></td>
                        </tr>
                        <tr>
                            <td align="left">TITULAR</td>
                            <td > <input type="text"  id="txtNombreTitularEIVMA_Cat" name="txtNombreTitularEIVMA_Cat" class="txtLabel" align="left" disabled /></td>
                            <td align="left">TIPO SUMINISTRO</td>
                            <td > <input type="text"  id="txtTipoSuministroEIVMA_Cat" name="txtTipoSuministroEIVMA_Cat" class="txtLabel" align="left" disabled /></td>
                        </tr>
                        <tr>
                            <td align="left">DIRECCI&Oacute;N</td>
                            <td > <input type="text"  id="txtNDireccionEIVMA_Cat" name="txtNDireccionEIVMA_Cat" class="txtLabel" align="left" disabled /></td>
                            <td align="left">TIPO SERVICIO</td>
                            <td > <input type="text"  id="txtTipoServicioEIVMA_Cat" name="txtTipoServicioEIVMA_Cat" class="txtLabel" align="left" disabled /></td>
                        </tr>
                    </tbody>
                </table>
                <div><p></p>
                    <button type="button" id="btnImprimirEIVMA_Cat" name="btnImprimirEIVMA_Cat">IMPRIMIR</button>
                    <p></p>
                </div>
            </div>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_cat_emitirInspeccionVMA();    
    $().ready(function(){
        $("#txtNumInscripcEIVMA_Cat").focus();
        adcoui("#btnImprimirEIVMA_Cat", false);
    });
</script>