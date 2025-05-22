
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreAEFE_ECO">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">AUTORIZAR EDICIÓN FICHA ECOEFICIENCIA</p>
            <div class="tdCent h30px">
                N° FICHA ECOEFICIENCIA
                <input type="text" id="txtNumFichaAEFE_ECO" name="txtNumFichaAEFE_ECO" onkeydown="return permiteOnkeyDown(event, 'num')" size="25" class="tdCent" maxlength="15"/>
                &nbsp;
                <button type="button" id="btnBuscarAEFE_ECO" name="btnBuscarAEFE_ECO" >BUSCAR</button>
            </div>
            <hr/>
            <div id="mensajeAEFE_ECO" class="mensaje">
                <span class="lbinfo">INGRESE N° DE FECHA ECOEFICIENCIA</span>
            </div>
            <hr/> 
            <div>
            <table class="w70" cellspacing="2" id="tablaDatosEcoeficienciaAEFE_ECO">
                <thead>
                    <tr>
                        <th class="w15"></th>
                        <th class="w20"></th>
                        <th class="w15"></th>
                        <th class="w25"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>                        
                        <td>Num Ficha :</td>
                        <td><label id="lblNumFichaAEFE_ECO" class="txtLabel"></label></td>
                        <td>Mes - A&ntilde;o :</td>
                        <td><label id="lblMesAnioAEFE_ECO" class="txtLabel"></label></td>
                    </tr>
                     <tr>                        
                        <td>Responsable:</td>
                        <td><label id="lblResponsableAEFE_ECO" class="txtLabel"></label></td>
                        <td>Fecha registro:</td>
                        <td><label id="lblFechaRegistroAEFE_ECO" class="txtLabel"></label></td>
                    </tr>
                    
                </tbody>
            </table>
            </div>
            <br/>
            <br/>
            <table>
                <tr><td><strong>(*) OBSERVACI&Oacute;N </strong></td></tr>
                <tr><td><textarea id="txtObservacionAEFE_ECO" cols="60" rows="1" class="textUpper"></textarea></td></tr>
            </table>
            <br/>
            <div>
                <button id="btnNuevoAEFE_ECO" name="btnNuevoAEFE_ECO">NUEVO</button>           
                <button id="btnAutorizarAEFE_ECO">AUTORIZAR</button>           
                <button id="btnCerrarAEFE_ECO">CERRAR</button>           
            </div>
        </div>
        
    </div>   
    <input type="hidden" id="txtHFlujoAEFE_ECO" value="${flowExecutionUrl}"/>
    <input type="hidden" id="txtHNumNegociacionAEFE_ECO"/>
    <div id="dialog-confirmarAEFE_ECO" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-cancelarAEFE_ECO"></div>
</div>
<script type="text/javascript">
    $(document).ready(function(){            
        inicializar_ope_autorizarEdicionFichaEcoeficiencia();
    });
</script>