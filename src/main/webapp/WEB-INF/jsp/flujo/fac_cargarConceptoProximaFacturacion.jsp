<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="divPadreCCPF_Fac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CARGAR CONCEPTOS PR&Oacute;XIMA FACTURACI&Oacute;N</p>
            <div class="h30px">
                SUMINISTRO &nbsp;
                <input type="text" id="txtNumInscripcionCCPF_Fac" name="txtNumInscripcionCCPF_Fac" maxlength="10" size="40"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3" />
                <button type="button" id="btnBuscarCCPF_Fac" name="btnBuscarCCPF_Fac" title="BUSQUE SUMINISTRO "  >BUSCAR</button>
            </div>
            <hr /><div class="mensaje">
                <span id="mensajeCCPF_Fac" class="lbinfo">INGRESE SUMINISTRO</span>   
            </div>
            <hr />
            <table class="w90 tdCent" cellspacing="3">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></tr>
                </thead>
                <tr>
                    <td class="tdIzq">Suministro</td>
                    <td><input type="text" class="txtLabel" id="txtNumInscripCCPF_Fac" name="txtNumInscripCCPF_Fac" disabled /></td>
                    <td class="tdIzq">Cod. catastral</td>
                    <td><input type="text" class="txtLabel" id="txtCodCatCCPF_Fac" name="txtCodCatCCPF_Fac" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Cliente</td>
                    <td><input type="text" class="txtLabel" id="txtNombreCCPF_Fac" name="txtNombreCCPF_Fac" disabled/></td>
                    <td class="tdIzq">Tipo de Suministro</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtTipoSuministroCCPF_Fac" name="txtTipoSuministroCCPF_Fac" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Direcci&oacute;n Predio</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtDirCCPF_Fac" name="txtDirCCPF_Fac" disabled /></td>
                </tr>
                <tr>
                    <td colspan="6">
                        <br>
                        <hr /><div class="mensaje" style="margin: 0 auto;">
                            <span id="mensajeServicioCargoCCPF_Fac" class="lbinfo" >SELECCIONE SERVICIO</span>   
                        </div>
                        <hr />
                        <table class="w80 tdIzq" style="margin: 0 auto;border: 1px #404040;" >
                            <tr>
                                <td>(*) Servicio</td>
                                <td><input type="text" id="txtIdServicioCCPF_Fac" name="txtIdServicioCCPF_Fac" size="6" /> <input type="text" id="txtDescServicioCCPF_Fac" name="txtDescServicioCCPF_Fac" readonly size="56" /></td>
                            </tr>
                            <tr>
                                <td>(*) Monto(Sin IGV)</td>
                                <td><input type="text" id="txtMontoServicioCCPF_Fac" name="txtMontoServicioCCPF_Fac" size="6" onkeydown="return permiteOnkeyDown(event, 'num')"/></td>
                            </tr>
                            <tr>
                                <td>(*) Observaci&oacute;n/Sustento</td>
                                <td><textarea id="txtObservacionCCPF_Fac" cols="80" rows="2" class="textUpper"></textarea></td>
                            </tr>
                            <tr>
                                <td></td>
                                <td>
                                    <button id="btnAgregarCargoSuministro">AGREGAR</button>
                                </td>
                            </tr>
                        </table>
                    </td>
                </tr>
                <tr>
                    <td colspan="3" class="tdCent">
                        <br/>
                        <div align="center">
                            <table id="listaCargosNuevosCCPF_Fac" align="left"></table>
                            <div id="plistaCargosNuevosCCPF_Fac" align="left"></div>
                        </div>
                    </td>
                    <td colspan="3" class="tdCent">
                        <br/>
                        <div align="center">
                            <table id="listaCargosAnteriorCCPF_Fac" align="left"></table>
                            <div id="plistaCargosAnteriorCCPF_Fac" align="left"></div>
                        </div>
                    </td>
                </tr>
            </table>
            <div>
                <br>   
                <br>
                <button id="btnGuardarCargosCCPF_Fac" >Guardar Cargos</button>
                <button id="btnSalirCCPF_Fac" >Salir</button>
            </div>
        </div>
        <div id ="dialog-guardarCargosCCPF_FAC">
        </div>
        <div>
        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function () {
        after_ready_cargar_cargos_proxima_facturacion(${listaServicios});
    });
</script>