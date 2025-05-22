<%-- 
    Document   : mac_registrarNegociacion
    Created on : 06/02/2013, 12:23:48 PM
    Author     : jacosta
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreNego_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO / EDICIÓN DE NEGOCIACI&Oacute;N</p>        
            <div>
                
                <div hidden="">
                PROVINCIA
                <input type="text" id="txtIdProvinciaNego_Mac" size="5" maxlength="4"  class="textUpper tdCent" tabindex="1"/> <input type="text" id="txtDescProvinciaNego_Mac" size="12" maxlength="8" readonly class="textUpper" />
                &nbsp;
                DISTRITO
                <input type="text" id="txtIdDistritoNego_Mac" size="5" maxlength="4"  class="textUpper tdCent" tabindex="1"/> <input type="text" id="txtDescDistritoNego_Mac" size="12" maxlength="8" readonly class="textUpper " />                
                </div>
                &nbsp;
                <input type="radio" id="rdRegistroNegociacion_Mac" checked="" name="rdTipoOperacionNego_Mac" />                
                <label for="rdRegistroNegociacion_Mac"> REGISTRO</label>                            
                &nbsp;
                <input type="radio" id="rdEdicionNegociacion_Mac" name="rdTipoOperacionNego_Mac" />
                <label for="rdEdicionNegociacion_Mac">EDICIÓN</label>
                <br/><br/>
                &nbsp;
                <input type="radio" id="rdBusquedaXNumReclamoNego_Mac" checked="" name="rdTipoBusquedaNego_Mac" />                
                <label for="rdBusquedaXNumReclamoNego_Mac"> RECLAMO</label>                            
                &nbsp;
                <input type="radio" id="rdBusquedaXNumReconsideracionNego_Mac" name="rdTipoBusquedaNego_Mac" />
                <label for="rdBusquedaXNumReconsideracionNego_Mac">RECONSIDERACI&Oacute;N</label>
                &nbsp;<br><br>
                <input type="text" id="txtNumReclamoNego_Mac" class="tdCent" size="16" maxlength="12" onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ.AVANZ.F3"/>                
                &nbsp;<br/><br/><button id="btnBuscarReclamoNego_Mac">BUSCAR</button>
            </div>
            <br/>
            <hr/>        
            <div id="mensajeNego_Mac" class="mensaje">
                <!--<span class="lbinfo">INGRESE DATOS DE SOLICITANTE, RECURSO Y PRUEBAS PARA REGISTRAR NEGOCIACI&Oacute;N</span>-->
            </div>
            <hr/>        
            <br/>            
            <table class="w95" cellspacing="3" id="tablaDatosNego_Mac">
                <thead>
                    <tr>
                        <th class="w15"></th>
                        <th class="w15"></th>
                        <th class="w15"></th>
                        <th class="w20"></th>
                        <th class="w15"></th>
                        <th class="w15"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>                        
                        <td>N&uacute;mero reclamo</td>
                        <td><label id="lblNumReclamoNego_Mac" class="txtLabel"></label></td>
                        <td>Suministro</td>
                        <td><label id="lblNumInscripcionNego_Mac" class="txtLabel"></label></td>
                        <td>Negociaci&oacute;n</td>
                        <td><label id="lblNumNegociacionNego_Mac" class="txtLabel"></label></td>
                    </tr>
                    <tr>
                        <td>Estado reclamo</td>
                        <td><label id="lblEstadoReclamoNego_Mac" class="txtLabel"></label></td>
                        <td>Fecha reclamo</td>
                        <td>
                            <label id="lblFechaReclamoNego_Mac" class="txtLabel"></label>&nbsp;
                            <label id="lblHoraReclamo_Mac" class="txtLabel"></label>
                        </td>                        
                        <td>Hora negociaci&oacute;n</td>
                        <td><label id="lblHoraNegociacionInicialNego_Mac" class="txtLabel"></label></td>
                    </tr>

                    <tr>
                        <td>Tipo reclamo</td>
                        <td colspan="3">
                            <label id="lblTipoProblemaNego_Mac" class="txtLabel  textUpper"></label>
                        </td>
                        <td class="tdOculto">N&deg; Reconsideraci&oacute;n</td>
                        <td colspan="3" class="tdOculto">
                            <label id="lblNumReconsideracionNego_Mac" class="txtLabel  textUpper"></label>
                        </td>
                    </tr>
                    <tr>
                        <td>Fundamento reclamo</td>
                        <td colspan="5">
                            <label id="lblFundamentoReclamoNego_Mac" class="txtLabel textUpper"></label>
                        </td>
                    </tr>
                </tbody>
            </table>
            <br/>
            <div id="tabsNego_Mac" class="h380px w95" >
                <ul>
                    <li><a id="tSolNego_Mac" href="#tabsSolNego_Mac">Solicitante</a></li>
                    <li><a id="tRecNego_Mac" href="#tabsRecNego_Mac">Negociaci&oacute;n</a></li>
                    <li><a id="tPruNego_Mac" href="#tabsPruNego_Mac">Recibos</a></li>
                    <li><a id="tResNego_Mac" href="#tabsRes_Mac">Resoluci&oacute;n</a></li>
                </ul>
                <div id="tabsSolNego_Mac" align="center" >
                    <c:import url="mac_registrarNegociacionSolicitante.jsp"/>
                </div>                    
                <div id="tabsRecNego_Mac">
                    <c:import url="mac_registrarNegociacionAcuerdos.jsp"/>
                </div>
                <div id="tabsPruNego_Mac">
                    <c:import url="mac_registrarNegociacionRecibos.jsp"/>
                </div>
                <div id="tabsRes_Mac">
                    <c:import url="mac_registrarNegociacionResolucion.jsp"/>
                </div>
            </div>
            <br/>
            <button id="btnRecargarNego_Mac">NUEVO</button>
            <button id="btnRegistrarNego_Mac">REGISTRAR NEGOCIACI&Oacute;N</button>
            <button id="btnImprimirFormato8Nego_Mac">IMPRIMIR FORMATO</button>
            <br>
            <!--            <button id="btnRecargarRNego_Mac" >RECARGAR</button>-->
            <input type="hidden" id="idFlujoNego_Mac" value="${flowExecutionUrl}">
            <input type="hidden" id="txtHHidTipoReclamoProblemaNego_Mac" value="">
            <input type="hidden" id="txtHHNumNegociacionNego_Mac" value="">
            <input type="hidden" id="txtHHFlagEdicionResolucionNego_Mac" value="">
            <input type="hidden" id="txtHHFlagEdicionActaNego_Mac" value="">
            <input type="hidden" id="txtHHFlagEdicionReciboNego_Mac" value="">
            
            <input type="hidden" id="txtHHVistoNego_Mac" value="">
            <input type="hidden" id="txtHHConsideracionNego_Mac" value="">
            <input type="hidden" id="txtHHAnalisisNego_Mac" value="">
            <input type="hidden" id="txtHHResuelveNego_Mac" value="">
            
            <input type="hidden" id="txtHHVistoAntNego_Mac" value="">
            <input type="hidden" id="txtHHConsideracionAntNego_Mac" value="">
            <input type="hidden" id="txtHHAnalisisAntNego_Mac" value="">
            <input type="hidden" id="txtHHResuelveAntNego_Mac" value="">
        </div>
        
    </div>
</div>
<div id="dialog-registrarNegociacionNego_Mac">
</div>
<div id="dialog-nuevoNegociacionNego_Mac">
</div>
<div id="dialog_liberarRecibos" ></div>        
<script type="text/javascript">
    $(document).ready(function(){
        $("#btnRecargarRNego_Mac").click(function(){
            cargaDinamicoComercial($("#idFlujoNego_Mac").val(),"recargar","#divPadreNego_Mac"); 
        }); 
        
        var listas = {
            //            tipoReclamoComercialRF : JSON.parse('${listaTipoReclamoComercialRelativoFacturacion}'),
            listaTipoDoc : ${listaTipoDocSolicitante},
            //            tipoReclamoComercialNRF:JSON.parse('${listaTipoReclamoComercialNoRelativoFacturacion}'),
            listaProvinciasGenCarg:${listaProvinciasGenCarg},
            usuarioProvincia:  ${usuarioProvincia},
            usuarioDistrito:${usuarioDistrito}
        }
        inicializar_mac_registrarNegociacion(listas);
    });
</script>
