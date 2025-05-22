<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jstl/core" prefix="c"  %>
<div id="divPadreLC_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ASIGNAR SECUENCIA DE REPARTO</p>
            <div class="h30px">
                SUMINISTRO &nbsp;
                <input type="text" id="txtSuminitroRRS_Cat" name="txtSuminitroRRS_Cat" maxlength="10" size="40"  class="tdCent" tabindex="1"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3" />
                <button type="button" id="btnBuscarRRS_Cat" name="btnBuscarRRS_Cat" title="BUSQUE SUMINISTRO " tabindex="2" >BUSCAR</button>
            </div>
            <hr /><div class="mensaje"><span id="mensajeRRS_Cat" class="lbinfo">INGRESE SUMINISTRO</span></div><hr />
            <table class="w90 tdCent" cellspacing="3">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></tr>
                </thead>
                <tr>
                    <td class="tdIzq">Suministro</td>
                    <td><input type="text" class="txtLabel" id="txtNumInscripRRS_Cat" name="txtNumInscripRRS_Cat" disabled /></td>
                    <td class="tdIzq">Cod. catastral</td>
                    <td><input type="text" class="txtLabel" id="txtCodCatRRS_Cat" name="txtCodCatRRS_Cat" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Cliente</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtNombreRRS_Cat" name="txtNombreRRS_Cat" disabled/></td>
                </tr>
                <tr>
                    <td class="tdIzq">Direcci&oacute;n Predio</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtDirRRS_Cat" name="txtDirRRS_Cat" disabled /></td>
                </tr>
            </table>
            <table class="w100">
                <thead>
                    <tr>
                        <th class="w70"></th>
                        <th class="w30"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td class="tdTop">
                            <form id="formRRS_Cat" action="#">
                                <table class="w80 der " cellspacing="5">   
                                    <thead>
                                        <tr>
                                            <th class="w40"></th>    
                                            <th class="w60"></th>                                                    
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td>SECTOR DE LA RUTA</td>
                                            <td>
                                                <input type="text" id="txtSectorComercialDeRutaRRS_Cat" name="txtSectorComercialDeRutaRRS_Cat" maxlength="5" size="6" class="tdCent datosRutaReparto_cat" readonly/>
                                            </td>
                                        </tr>
                                        <tr>               
                                            <td class="tdIzq">(*)RUTA DE REPARTO</td> 
                                            <td class="tdIzq">
                                                <input type="text" id="txtRutaRepartoRRS_Cat" name="txtRutaReparto_RRS_Cat" maxlength="10" size="5"  class="tdCent datosRutaReparto_cat" tabindex="3" readonly/>
                                                <input type="text" id="txtDescRutaRepartoRRS_Cat" name="txtDescRutaRepartoRRS_Cat" maxlength="10" size="16" readonly />
                                                <button type="button" id="btnVerSecuenciaRRS_Cat" class="datosRutaReparto_cat">&nbsp;</button>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">(*)SECUENCIA DE REPARTO</td> 
                                            <td class="tdIzq"><input type="text" id="txtNumSecuenciaRRS_Cat" name="txtNumSecuenciaRRS_Cat" maxlength="9" size="24"  class="tdCent datosRutaReparto_cat" tabindex="4" onkeydown="return permiteOnkeyDown(event, 'num')"/></td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq" >OBSERVACI&Oacute;N</td>
                                            <td class="tdIzq"><textarea id="txtObvRRSS_Cat" name="txtObvRRSS_Cat" class="textUpper tdIzq datosRutaReparto_cat" rows="4" maxlength="30" tabindex="5" cols="21"/></td>
                                        </tr>  
                                        <tr><td><p></p></td></tr>
                                        <tr>
                                            <td></td>
                                            <td class="centro">
                                                <button type="button" align="center" id="btnSecuenciarSuministroRRS_Cat" name="btnSecuenciarSuministroRRS_Cat"  tabindex="6"  class="datosRutaReparto_cat">SECUENCIAR SUMINISTRO</button>
                                            </td>
                                        </tr>
                                    </tbody>
                                </table>
                            </form>
                        </td>
                        <td class="tdTop">
                            <table id="listSecuenciasRRS_Med"></table>
                            <div id="plistSecuenciasRRS_Med"></div>
                        </td>
                    </tr>
                </tbody>
            </table>
        </div>
    </div>
    <!--<input type="hidden"  id="txtNumInscripRRS_Cat" name="txtNumInscripRRS_Cat" />-->
    <input type="hidden"  id="txtIdProvRRS_Cat" name="txtIdProvRRS_Cat" />
    <input type="hidden"  id="txtIdDistRRS_Cat" name="txtIdDistRRS_Cat" />
    <input type="hidden" id="txtSectorComercialSuministroRRS_Cat" name="txtSectorComercialSuministroRRS_Cat" value="" />
    <input type="hidden" id="txtIdProvinciaRRS_Cat" name="txtIdProvRRS_Cat" value="${usuarioProvincia}" />
    <input type="hidden" id="txtIdDistritoRRS_Cat" name="txtIdDistRRS_Cat" value="${usuarioDistrito}" />

    <div id="dialog-ConfirmaSecuenciarSuministroRRS_Cat"> </div>
</div>
<script type="text/javascript">
    inicializar_cat_rutaRepartoSuministros()
    $(document).ready(function() {
        after_ready_cat_rutaRepartoSuministros();
    });
</script>