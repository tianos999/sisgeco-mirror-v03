<%-- 
    Document   : fac_afiliarReciboDigital.jsp
    Created on : 26/08/2024, 11:09:40 AM
    Author     : jacos
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreAfiliarReciDigital_FAC">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">AFILIAR AL RECIBO DIGITAL</p>
            <div class="tdCent h30px">
                SUMINISTRO
                <input id="txtNumInscripcionAfiliarReciDigital_FAC" name="txtNumInscripcionAfiliarReciDigital_FAC" title="INGRESE SUMINISTRO" size="40" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="9" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>                        
                <button type="button" id="btnBuscarAfiliarReciDigital_FAC" name="btnBuscarAfiliarReciDigital_FAC" title="BUSQUE SUMINISTRO">BUSCAR</button>
                <button type="button" id="btnBuscarAvanzadaAfiliarReciDigital_FAC" name="btnBuscarAvanzadaAfiliarReciDigital_FAC" title="BUSQ. AVANZ.">BUSQ. AVANZ.</button>
            </div>
            <hr>
            <div id="mensajeAfiliarReciDigital_FAC" class="mensaje ">
                <span class="lbinfo">INGRESE SUMINISTRO</span>
            </div>
            <hr>
            <br/>
            <br/>
            <div id="divDatosAfiliarReciDigital_FAC">
                <table width="90%" align="center">
                    <thead>
                        <tr>
                            <th class="w15"></th><th class="w20"></th>
                            <th class="w15"></th><th class="w15"></th>
                            <th class="w15"></th><th class="w25"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td >Cliente </td>
                            <td colspan="3">
                                <label id="lblClienteAfiliarReciDigital_FAC" class="txtLabel clAfiliacionReciboDigital_FAC" />
                            </td>
                            <td>Suministro </td><td> <label id="lblNumInscripcionAfiliarReciDigital_FAC" class="txtLabel clAfiliacionReciboDigital_FAC"/></td>                            
                        </tr>
                        <tr>
                            <td>Direcci&oacute;n cliente</td>
                            <td colspan="3">
                                <label  id="lblDireccionAfiliarReciDigital_FAC" class="txtLabel clAfiliacionReciboDigital_FAC" />
                            </td>
                        </tr>
                        <tr>
                            <td >Estado Suministro</td>
                            <td>
                                <label id="lblEstadoSuministroAfiliarReciDigital_FAC" class="txtLabel clAfiliacionReciboDigital_FAC" />
                            </td>
                            <td >Categor&iacute;a</td>
                            <td>
                                <label id="lblCategoriaSuministroAfiliarReciDigital_FAC" class="txtLabel clAfiliacionReciboDigital_FAC" />
                            </td>
                            <td>C&oacute;digo Catastral </td>
                            <td>
                                <label id="lblCodigoCatastralAfiliarReciDigital_FAC" class="txtLabel clAfiliacionReciboDigital_FAC"/>
                            </td>                            
                        </tr>
                    </tbody>
                </table>
                <br/>
                <br/>
                <table class="w80">
                    <thead>
                        <tr>
                            <th class="w10"></th>
                            <th class="w10"></th>
                            <th class="w10"></th>
                            <th class="w10"></th>
                            <th class="w10"></th>
                        </tr>	 
                    </thead>
                    <tbody>
                        <tr>
                            <td class="etiqueta" colspan="5">
                                <b>SOLICITANTE</b><br/><hr><p></p>                                            
                            </td>
                        </tr>
                        <tr>
                            <td>(*)TIPO DE SOLICITANTE</td>
                            <td class="tdParentesoTitular_AfiliarReciDigital_FAC">(*)PARENTESCO CON EL TITULAR</td>
                        </tr>
                        <tr>
                            <td>
                                <input type="text" id="txtIdTipoSolicitanteAfiliarReciDigital_FAC" name="txtIdTipoSolicitanteAfiliarReciDigital_FAC" size="5" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent clFormularioDatos_AfiliacionReciboDigital_FAC">
                                <input type="text" id="txtDesTipoSolicitanteAfiliarReciDigital_FAC" name="txtDesTipoSolicitanteAfiliarReciDigital_FAC"  class="textUpper clDescripcionObjetoTipo_AfiliarReciDigital_FAC" size = "23"  disabled>                                            
                            </td>
                            <td class="tdParentesoTitular_AfiliarReciDigital_FAC">
                                <input type="text" id="txParentescoTitularAfiliarReciDigital_FAC" name="txParentescoTitularAfiliarReciDigital_FAC" size="20" maxlength="25" onkeydown="return permiteOnkeyDown(event, 'car')" class="textUpper tdCent clFormularioDatos_AfiliacionReciboDigital_FAC">                                            
                            </td>
                        </tr>
                        <tr>
                            <td>(*)TIPO DE DOCUMENTO</td>
                            <td>(*)N° DOCUMENTO</td>                                        
                        </tr>
                        <tr>
                            <td>
                                <input type="text" id="txtIdTipoDocumentoAfiliarReciDigital_FAC" name="txtIdTipoDocumentoAfiliarReciDigital_FAC" size="5" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent clFormularioDatos_AfiliacionReciboDigital_FAC clDocCli_AfiliacionReciboDigital_FAC">
                                <input type="text" id="txtDesDocumentoAfiliarReciDigital_FAC" name="txtDesDocumentoAfiliarReciDigital_FAC"  class="textUpper  clDescripcionObjetoTipo_AfiliarReciDigital_FAC" size = "23"  disabled>                                            
                            </td>
                            <td>
                                <input type="text" id="txtNumDocumentoAfiliarReciDigital_FAC" name="txtNumDocumentoAfiliarReciDigital_FAC" size="23" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent clFormularioDatos_AfiliacionReciboDigital_FAC clDocCli_AfiliacionReciboDigital_FAC">                                            
                            </td>
                            <td>
                                <button type="button" id="btnBuscarClienteAfiliarReciDigital_FAC" name="btnBuscarClienteAfiliarReciDigital_FAC" >BUSCAR</button>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)NOMBRE</td>
                            <td>(*)APELLIDO PATERNO</td>
                            <td colspan="3">(*)APELLIDO MATERNO</td>                                        
                        </tr>
                        <tr>
                            <td><input class="textUpper clFormularioDatos_AfiliacionReciboDigital_FAC clDatosSolicitante_AfiliacionReciboDigital_FAC" type="text" id="txtNombresAfiliarReciDigital_FAC" name="txtNombresAfiliarReciDigital_FAC" size="35" maxlength="50" onkeypress="return permiteOnkeyPress(event, 'car')"></td>
                            <td><input type="text" class="textUpper clFormularioDatos_AfiliacionReciboDigital_FAC clDatosSolicitante_AfiliacionReciboDigital_FAC" id="txtApePaternoAfiliarReciDigital_FAC" name="txtApePaternoAfiliarReciDigital_FAC" size="35" maxlength="30" onkeypress="return permiteOnkeyPress(event, 'car')"></td>
                            <td colspan="3"><input type="text" class="textUpper clFormularioDatos_AfiliacionReciboDigital_FAC clDatosSolicitante_AfiliacionReciboDigital_FAC" id="txtApeMaternoAfiliarReciDigital_FAC" name="txtApeMaternoAfiliarReciDigital_FAC" size="35" maxlength="30" onkeypress="return permiteOnkeyPress(event, 'car')"></td>
                        </tr>
                        <tr>
                            <td>TEL&Eacute;FONO FIJO</td>
                            <td>TEL&Eacute;FONO CELULAR</td>
                            <td colspan="4">(*)CORREO ELECTR&Oacute;NICO</td>
                        </tr>  
                        <tr>
                            <td><input type="text" id="txtTelefonoFijoAfiliarReciDigital_FAC" name="txtTelefonoFijoAfiliarReciDigital_FAC" size="30" maxlength="9" onkeydown="return permiteOnkeyDown(event, 'num')" class="clFormularioDatos_AfiliacionReciboDigital_FAC clDatosSolicitanteModificar_AfiliacionReciboDigital_FAC"></td>
                            <td><input type="text" id="txtTelefonoCelularAfiliarReciDigital_FAC" name="txtTelefonoCelularAfiliarReciDigital_FAC" size="30" maxlength="9" onkeydown="return permiteOnkeyDown(event, 'num')" class="clFormularioDatos_AfiliacionReciboDigital_FAC clDatosSolicitanteModificar_AfiliacionReciboDigital_FAC"></td>
                            <td colspan="3"><input type="text" id="txtEmailAfiliarReciDigital_FAC" name="txtEmailAfiliarReciDigital_FAC" size="65" maxlength="100" class="clTxt_SAP clFormularioDatos_AfiliacionReciboDigital_FAC clDatosSolicitanteModificar_AfiliacionReciboDigital_FAC"></td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <br/>
            <div>
                <table class="w100"> 
                    <tr>
                        <td class="tdMid">
                            <div class="tdCent w100">
                                <button type="button" id="btnRecargarAfiliarReciDigital_FAC" name="btnRecargarAfiliarReciDigital_FAC">NUEVO</button>&nbsp;&nbsp;&nbsp;
                                <button type="button" id="btnRegistrarAfiliarReciDigital_FAC" name="btnRegistrarAfiliarReciDigital_FAC">AFILIAR</button>&nbsp;&nbsp;&nbsp;
                                <button type="button" id="btnCerrarAfiliarReciDigital_FAC" name="btnCerrarAfiliarReciDigital_FAC" >CERRAR</button>
                            </div>
                        </td> 
                    </tr>
                </table>
            </div>
            <input type="hidden" id="idFlujoAfiliarReciDigital_FAC" value="${flowExecutionUrl}">
        </div>
    </div>
    <div id="dialog-registrarAfiliarReciDigital_FAC"></div>
    <div id="dialog-cerrarAfiliarReciDigital_FAC"></div>
</div>
<script type="text/javascript">
    $(document).ready(function() {
        inicializar_fac_afiliarReciboDigital(${listaTipoDocumentoReciboDigital}, ${listaTipoSolicitanteReciboDigital});
    });
</script>