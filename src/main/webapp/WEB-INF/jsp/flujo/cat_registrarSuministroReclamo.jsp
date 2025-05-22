<%-- 
    Document   : cat_registrarSuministroReclamo.jsp
    Created on : 19/05/2016, 09:38:11 AM
    Author     : Nilson Pk
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreRSR_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR SUMINISTRO POR PROCESO DE RECLAMO</p>
            <table class="w90">
                <tr>
                    <td class="tdCent" colspan="5">
                        <input type="radio" id="rdBuscarNumeroReclamoRSR_Cat" checked="" name="rdBuscarDocumentoRSR_Cat" />
                        <label for="rdBuscarNumeroReclamoRSR_Cat">N&deg; DE RECLAMO&nbsp;</label>
                        &nbsp;&nbsp;&nbsp;&nbsp;                        
                        <input type="radio" id="rdBuscarNumeroRecursoReconsideracionRSR_Cat" name="rdBuscarDocumentoRSR_Cat" />
                        <label for="rdBuscarNumeroRecursoReconsideracionRSR_Cat">N&deg; DE RECURSO DE RECONSIDERACI&Oacute;N&nbsp;</label>
                        &nbsp;&nbsp;&nbsp;&nbsp;                        
                        <input type="radio" id="rdBuscarNumeroSolicitudAplicacionRSR_Cat" name="rdBuscarDocumentoRSR_Cat" />
                        <label for="rdBuscarNumeroSolicitudAplicacionRSR_Cat">N&deg; DE SOLICITUD DE APLICACI&Oacute;N&nbsp;</label>                                                
                    </td>
                </tr>
                <tr>
                    <td class="tdCent">
                        <input type="text" id="txtNumReclamoRSR_Cat" class="tdCent" size="20" maxlength="12" onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ. AVANZ. F3"/>
                        &nbsp;&nbsp;&nbsp;&nbsp;
                        <button id="btnBuscarReclamoRSR_Cat">CONSULTAR</button>
                    </td>
                </tr>                
            </table>  
            <br/>
            <hr/>
            <div id="mensajeRSR_Cat" class="mensaje">
                <span class="lbinfo">INGRESE N&Uacute;MERO DE DOCUMENTO A CONSULTAR</span>
            </div>
            <hr/>
            <br/>            
            <table class="w95" cellspacing="3" id="tablaDatosRSR_Cat">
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
                        <td><label id="lblNumReclamoRSR_Cat" class="txtLabel lblRSR_Cat"></label></td>
                        <td>N&uacute;mero suministro</td>
                        <td><label id="lblNumInscripcionRSR_Cat" class="txtLabel lblRSR_Cat"></label></td>
                        <td>Negociaci&oacute;n</td>
                        <td><label id="lblNumNegociacionRSR_Cat" class="txtLabel lblRSR_Cat"></label></td>
                    </tr>
                    <tr>
                        <td>Estado reclamo</td>
                        <td><label id="lblEstadoReclamoRSR_Cat" class="txtLabel lblRSR_Cat"></label></td>
                        <td>Fecha reclamo</td>
                        <td>
                            <label id="lblFechaReclamoRSR_Cat" class="txtLabel lblRSR_Cat"></label>&nbsp;
                            <label id="lblHoraReclamo_Mac" class="txtLabel lblRSR_Cat"></label>
                        </td>
                        <td>Fecha negociaci&oacute;n</td>
                        <td>
                            <label id="lblFechaNegociacionRSR_Cat" class="txtLabel lblRSR_Cat"></label>&nbsp;
                            <label id="lblHoraNegociacionInicialRSR_Cat" class="txtLabel lblRSR_Cat"></label>
                        </td>
                    </tr>
                    <tr>
                        <td>Reclamante</td>
                        <td colspan="5">
                            <label id="lblReclamanteRSR_Cat" class="txtLabel  textUpper lblRSR_Cat"></label>
                        </td>
                    </tr>
                    <tr>
                        <td>Tipo problema</td>
                        <td colspan="5">
                            <label id="lblTipoProblemaRSR_Cat" class="txtLabel  textUpper lblRSR_Cat"></label>
                        </td>
                    </tr>
                    <tr>
                        <td>Fundamento reclamo</td>
                        <td colspan="5">
                            <label id="lblFundamentoReclamoRSR_Cat" class="txtLabel textUpper lblRSR_Cat"></label>
                        </td>
                    </tr>
                </tbody>
            </table>
            <br/>
            <div id="tabsRSR_Cat" class="h380px w95" >
                <ul>
                    <li><a id="tClienteRSR_Cat" href="#tabsClienteRSR_Cat">Cliente</a></li>
                    <li><a id="tSuministroRSR_Cat" href="#tabsSuministroRSR_Cat">Suministro</a></li>
                </ul>
                <div id="tabsClienteRSR_Cat">                                        
                        <c:import url="cat_registrarSuministroReclamoTitular.jsp"/>                    
                </div>
                <div id="tabsSuministroRSR_Cat">                    
                        <c:import url="cat_registrarSuministroReclamoSuministro.jsp"/>                    
                </div>
            </div>
            <br/>
            <table border="0" width="95%" cellspacing="5">
                <thead>
                    <tr><th width="30%"><th width="50%"></th><th width="20%"></th></tr>
                </thead>
                <tbody>
                    <tr>
                        <td colspan="3" class="tdCent">
                            <button type="button" id="btnNuevoRSR_Cat" name="btnNuevoRSR_Cat" tabindex="8">NUEVO</button>
                            <button  type="button" id="registrarSuministroRSR_Cat" name="registrarSuministroRSR_Cat" title="REGISTRAR NUEVO SUMINISTRO">REGISTRAR NUEVO SUMINISTRO</button>
                            <button type="button" id="btnImprimirContratoRSR_Cat" name="btnImprimirContratoRSR_Cat">IMPRIMIR CONTRATO</button>
                        </td>

                    </tr>
                </tbody>
            </table>
            <input type="hidden" name="txtHNumDocumentoRSR_Cat" id="txtHNumDocumentoRSR_Cat"/>
            <input type="hidden" name="txtHTipoDocumentoRSR_Cat" id="txtHTipoDocumentoRSR_Cat"/>
            <input type="hidden" name="txtHClienteEncontradoRSR_Cat" id="txtHClienteEncontradoRSR_Cat"/>
            <input type="hidden" name="txtHNumInscripcionRSR_Cat" id="txtHNumInscripcionRSR_Cat"/>
            <input type="hidden" name="txtHNumInscripcionGeneradoRSR_Cat" id="txtHNumInscripcionGeneradoRSR_Cat"/>
            <input type="hidden" name="txtHNumContratoRSR_Cat" id="txtHNumContratoRSR_Cat"/>
            <input type="hidden" id="idFlujoRSR_Cat" value="${flowExecutionUrl}">
        </div>
    </div>
</div>
<div id="dialog-registrarSuministroReclamoRSR_Cat">
</div>
<div id="dialog-NuevoSolicitudRSR_Cat" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_cat_registrarSuministroReclamo('${listaTipoDocSolicitante}');
    });
</script>