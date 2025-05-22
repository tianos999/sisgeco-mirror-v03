<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jstl/core" prefix="c"  %>
<div id="divPadreLC_Med">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ASIGNAR SECUENCIA DE LECTURA A SUMINISTRO</p>
            <div class="h30px">
                SUMINISTRO &nbsp;
                <input type="text" id="txtSuminitroSS_Med" name="txtSuminitro_SS_Mes" maxlength="10" size="40"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button type="button" id="btnBuscarSS_Med" name="btnBuscarSS_Med" title="BUSQUE SUMINISTRO "  >BUSCAR</button>
            </div>
            <hr /><div class="mensaje"><span id="mensajeSS_Med" class="lbinfo">INGRESE SUMINISTRO</span></div><hr />
            <table class="w90 tdCent" cellspacing="3">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></tr>
                </thead>
                <tr>
                    <td class="tdIzq">Suministro</td>
                    <td><input type="text" class="txtLabel" id="txtNumInscripSS_Med" name="txtNumInscripSS_Med" disabled /></td>
                    <td class="tdIzq">Cod. catastral</td>
                    <td><input type="text" class="txtLabel" id="txtCodCatSS_Med" name="txtCodCatSS_Med" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Cliente</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtNombreSS_Med" name="txtNombreSS_Med" disabled/></td>
                </tr>
                <tr>
                    <td class="tdIzq">Direcci&oacute;n predio</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtDirSS_Med" name="txtDirSS_Med" disabled /></td>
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
                            <form id="formSS_Med" action="#" class="">
                                <table class="w80 der">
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
                                                <input type="text" id="txtSectorComercialDeRutaSS_Med" name="txtSectorComercialDeRutaSS_Med" maxlength="5" size="6" class="tdCent datosRutaRLectura_cat" readonly/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>(*)RUTA DE LECTURA</td>
                                            <td>
                                                <input type="text" id="txtRutaLecturaSS_Med" name="txtRutaLectura_SS_Med" maxlength="10" size="5"  class="tdCent datosRutaRLectura_cat"  />
                                                <input type="text" id="txtDescRutaLecturaSS_Med" name="txtNumSecuenciaSS_Med" maxlength="10" size="16" readonly/>
                                                <button type="button" id="btnVerSecuenciaSS_Med" class="datosRutaRLectura_cat">&nbsp;</button>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td >(*)SECUENCIA DE LECTURA</td>
                                            <td >
                                                <input type="text" id="txtNumSecuenciaSS_Med" name="txtNumSecuenciaSS_Med" maxlength="9" size="24"  class="tdCent datosRutaRLectura_cat"  onkeydown="return permiteOnkeyDown(event, 'num')"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td >OBSERVACI&Oacute;N</td>
                                            <td ><textarea id="txtObvsSS_Med" name="txtObvsSS_Med" class="textUpper tdIzq datosRutaRLectura_cat" rows="1" maxlength="30"  cols="21"/></td>
                                        </tr>
                                        <tr>
                                            <td></td>
                                            <td class="centro">
                                                <br/>
                                                <button type="button" align="center" id="btnSecuenciarSS_Med" name="btnSecuenciarSS_Med"   >SECUENCIAR SUMINISTRO</button>
                                            </td>
                                        </tr>
                                    </tbody>
                                </table>
                            </form>
                        </td>
                        <td class="tdTop">
                            <table id="listSecuenciasSS_Med"></table>
                            <div id="plistSecuenciasSS_Med"></div>
                        </td>
                    </tr>
                </tbody>
            </table>
        </div>
    </div>
    <input type="hidden"  id="txtIdProvSS_Med" name="txtIdProvSS_Med" />
    <input type="hidden"  id="txtIdDistSS_Med" name="txtIdDistSS_Med" />
    <input type="hidden" id="txtNumCorrRutaLecturaSS_Med" name="txtNumCorrRutaLecturaSS_Med" value="" />
    <input type="hidden" id="txtSectorComercialSuministroSS_Med" name="txtSectorComercialSuministroSS_Med" value="" />
    <input type="hidden" id="txtIdProvinciaSS_Med" name="txtIdProvSS_Med" value="${usuarioProvincia}" />
    <input type="hidden" id="txtIdDistritoSS_Med" name="txtIdDistSS_Med" value="${usuarioDistrito}" />
    <div id="dialog-ConfirmaSecuenciarSuministroSS_Med"> </div>
</div>
<script type="text/javascript">
    $(document).ready(function() {
        inicializar_cat_secuenciarSuministros();
    });
</script>