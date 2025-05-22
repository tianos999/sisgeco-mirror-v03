<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div id="registrarSuministroPadre">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR SUMINISTRO</p>
            <hr><div id="mensajeRSI_Cat" class="mensaje "><span class="lbinfo">Seleccione el tipo de suministro a registrar</span></div><hr>
            <br/>
            <input type="radio" checked="true" id="rdoUFRSI_Cat" name="grpChkRSI_Cat" />
            <label for="rdoUFRSI_Cat" class="pcRG_Cat">UNIFAMILIAR</label>
            <input type="radio" id="rdoMFPRSI_Cat" name="grpChkRSI_Cat" />
            <label for="rdoMFPRSI_Cat" class="pcRG_Cat">MULTIFAMILIAR PRINCIPAL</label>
            <input type="radio" id="rdoMFSRSI_Cat" name="grpChkRSI_Cat"/>
            <label for="rdoMFSRSI_Cat" class="pcRG_Cat">MULTIFAMILIAR SECUNDARIO</label>
            <input type="radio" id="rdoMFACRSI_Cat" name="grpChkRSI_Cat" disabled/>                    
            <label for="rdoMFACRSI_Cat">MULTIFAMILIAR AREA COM&Uacute;N</label>
            <br/>
            <br/>
            <div id="divContratoRSI_Cat" class="w95">
                <div align="left">
                    <strong>B&Uacute;SQUEDA POR N&Uacute;MERO DE CONTRATO</strong><hr/>
                </div>                
                <br/>
                <div>
                    N&deg; CONTRATO
                    <input  type="text" id="txtNumContratoBuscarRSI_Cat" name="txtNumContratoBuscarRSI_Cat" onkeydown="return permiteOnkeyDown(event, 'num')"  size="40" class="tdCent" maxlength="8" title="N&Uacute;MERO DEL CONTRATO CELEBRADO ENTRE LA EMPRESA Y EL CLIENTE"/>
                    <button  type="button" id="btnBuscarContratoRSI_Cat" name="btnBuscarContratoRSI_Cat" >BUSCAR</button>   
                </div>
                <br/>
                <table width="95%" align="center">
                    <thead>
                        <tr>
                        <tr><th class="w20"></th><th class="w20"></th> <th class="w15"></th><th class="w15"><th class="w15"></th><th class="w15"></th></tr>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td  align="left">N&ordm; Contrato </td>
                            <td><input type="text"  id="txtNumContratoRSI_Cat" name="txtNumContratoRSI_Cat" class="txtLabel rstRSI_Cat w95" align="left" disabled /></td>
                            <td align="left">N&ordm; Solicitud inicial</td>
                            <td ><input type="text" id="txtNumSolicitudRSI_Cat" class="txtLabel rstRSI_Cat w95" align="left" disabled /></td>
                            <td align="left">N&ordm; Factibilidad </td>
                            <td ><input type="text"  id="txtNumFactibilidadRSI_Cat" class="txtLabel rstRSI_Cat w95" align="left" disabled /></td>
                        </tr>
                        <tr>
                            <td align="left">Servicio solicitado </td>
                            <td  colspan="5"><input type="text" id="txtTipoServicioRSI_Cat" name="txtTipoServicioRSI_Cat" class="w95 txtLabel rstRSI_Cat" align="left" disabled /></td>  
                        </tr>
                        <tr>
                            <td  align="left">Servicio contrato </td>
                            <td colspan="5"><input type="text" id="txtTipoServicioContratoRSI_Cat" name="txtTipoServicioContratoRSI_Cat" class="w95 txtLabel rstRSI_Cat" disabled /></td>
                        </tr>
                        <tr><td align="left">Solicitante </td>
                            <td colspan="5"><input type="text" id="txtNombreClienteRSI_Cat" align="left" class="txtLabel rstRSI_Cat w100" disabled /></td>
                        </tr>
                        <tr>
                            <td  align="left">Direcci&oacute;n del predio </td>
                            <td colspan="5"><input type="text" id="txtDireccionPredioRSI_Cat" align="left" class="txtLabel rstRSI_Cat w100" disabled /></td>
                        </tr>                                          
                    </tbody>
                </table>                
            </div>
            <div id="divSPRSI_Cat">
                <br/>
                SUMINISTRO N M.F. PRINCIPAL: 
                <input type="text" id="txtNumInsPadreSRSI_Cat" name="txtNumInsPadreSRSI_Cat" maxlength="10" title="SUMINISTRO DEL MULTIFAMILIAR PRINCIPAL" disabled onkeydown="return permiteOnkeyDown(event, 'num')"/>
            </div>
            <br/>
            <div>
                <button type="button" id="btnSiguienteRSI_Cat" name="btnSiguienteRSI_Cat" >SIGUIENTE </button>
            </div>
        </div>        
    </div>
    <input type="hidden" id="idFlujoRSI_Cat" name="idFlujoRSI_Cat" value="${flowExecutionUrl}"/>
</div>
<script type="text/javascript">
    $(document).ready(function() {            
        inicia_cat_registrarSuministroInicial();        
    });
</script>
