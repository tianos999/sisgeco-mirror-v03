
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreAIO_Ope">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">AUTORIZAR EDICIÓN INFORME TÉCNICO OPERACIONAL</p>
            <div class="tdCent h30px">
                <br/><br/>
                N° INFORME T&Eacute;CNICO OPERACIONAL
                <input type="text" id="txtNumInformeTecAIO_Ope" name="txtNumInformeTecAIO_Ope" onkeydown="return permiteOnkeyDown(event, 'num')" size="25" class="tdCent" maxlength="15"/>
                &nbsp;
                <button type="button" id="btnBuscarAIO_Ope" name="btnBuscarAIO_Ope" >BUSCAR</button>
                <br/>
            </div>
            <br/><br/><br/>
            <hr/>
            <div id="mensajeAIO_Ope" class="mensaje">
                <span class="lbinfo">INGRESE N° DE INFORME TÉCNICO OPERACIONAL</span>
            </div>
            <hr/> 
            <div>
            <table class="w95" cellspacing="2" id="tablaDatosNegociacionAIO_Ope">
                <thead>
                    <tr>
                        <th class="w15"></th>
                        <th class="w10"></th>
                        <th class="w25"></th>
                        <th class="w10"></th>
                        <th class="w25"></th>
                        <th class="w10"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>                        
                        <td>N&uacute;mero informe:</td>
                        <td><label id="lblNumInformeAIO_Ope" class="txtLabel"></label></td>
                        <td>Fecha de informe:</td>
                        <td><label id="lblFechaInformeAIO_Ope" class="txtLabel"></label></td>
                        <td>N&uacute;mero de reclamo:</td>
                        <td><label id="lblNumReclamoAIO_Ope" class="txtLabel"></label></td>
                    </tr>
                    <tr>     
                        <td>Existe VPA en la zona:</td> 
                        <td><label id="lblFlagVpaZonaAIO_Ope" class="txtLabel"></label></td>
                        <td>El VPA se encuentra operativo:</td>
                        <td><label id="lblFlagVpaOperativoAIO_Ope" class="txtLabel"></label></td> 
                        <td>Se anexa plano de curvas de nivel:</td>
                        <td><label id="lblFlagVpaPlanoCurvoAIO_Ope" class="txtLabel"></label></td> 
                    </tr>
                    <tr>     
                        <td colspan="3">Se adjunta reporte de interrupciones en las fuentes de abastecimiento:</td>
                        <td><label id="lblFlagReporteInterrupcionesAIO_Ope" class="txtLabel"></label></td> 
                        <td>Hubo interrucciones en el abastecimiento:</td>
                        <td><label id="lblFlagInterrupcionAbastecimientoAIO_Ope" class="txtLabel"></label></td> 
                    </tr>
                    <tr style="display: none;">     
                        <td><label id="lblReportePresionAIO_Ope" class="txtLabel"></label></td> 
                        <td><label id="lblConclusionesAbastecimientoAIO_Ope" class="txtLabel"></label></td> 
                        <td><label id="lblObservacionesAIO_Ope" class="txtLabel"></label></td> 
                            <td><label id="lblIdUsuarioRegistroAIO_Ope" class="txtLabel"></label></td>  
                        <td><label id="lblNombreUsuarioRegistroAIO_Ope" class="txtLabel"></label></td>
                    </tr>
                    
                </tbody>
            </table>
            </div>
            <br/>
            <br/>
            <table>
                <tr><td><strong>(*) OBSERVACI&Oacute;N </strong></td></tr>
                <tr><td><textarea id="txtObservacionAIO_Ope" cols="60" rows="1" class="textUpper"></textarea></td></tr>
            </table>
            <br/>
            <div>
                <button id="btnNuevoAIO_Ope" name="btnNuevoAIO_Ope">NUEVO</button>           
                <button id="btnAutorizarAIO_Ope">AUTORIZAR</button>           
                <button id="btnCerrarAIO_Ope">CERRAR</button>           
            </div>
        </div>
        
    </div>   
    <input type="hidden" id="txtHFlujoAIO_Ope" value="${flowExecutionUrl}"/>
    <input type="hidden" id="txtHNumNegociacionAIO_Ope"/>
    <div id="dialog-confirmarAIO_Ope" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-cancelarAIO_Ope"></div>
</div>
<script type="text/javascript">
    $(document).ready(function(){            
        inicializar_ope_autorizarEdicionInformeTecnicoOperacional();
    });
</script>