<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="divPadreAC_Fac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ANULAR CARGOS</p>
            <div class="h30px">
                SUMINISTRO &nbsp;
                <input type="text" id="txtNumInscripcionAC_Fac" name="txtNumInscripcionAC_Fac" maxlength="10" size="40"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3" />
                <button type="button" id="btnBuscarAC_Fac" name="btnBuscarAC_Fac" title="BUSQUE SUMINISTRO "  >BUSCAR</button>
            </div>
            <hr /><div class="mensaje">
                <span id="mensajeAC_Fac" class="lbinfo">INGRESE SUMINISTRO</span>   
            </div>
            <hr />
            <table class="w90 tdCent" cellspacing="3">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></tr>
                </thead>
                <tr>
                    <td class="tdIzq">Suministro</td>
                    <td><input type="text" class="txtLabel" id="txtNumInscripAC_Fac" name="txtNumInscripAC_Fac" disabled /></td>
                    <td class="tdIzq">Cod. catastral</td>
                    <td><input type="text" class="txtLabel" id="txtCodCatAC_Fac" name="txtCodCatAC_Fac" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Cliente</td>
                    <td><input type="text" class="txtLabel" id="txtNombreAC_Fac" name="txtNombreAC_Fac" disabled/></td>
                    <td class="tdIzq">Tipo de Suministro</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtTipoSuministroAC_Fac" name="txtTipoSuministroAC_Fac" disabled /></td>
                </tr>

                <tr>
                    <td class="tdIzq">Direcci&oacute;n Predio</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtDirAC_Fac" name="txtDirAC_Fac" disabled /></td>
                </tr>
                <tr>
                    <td colspan="4" class="tdCent">
                        <br/>
                        <div align="center">
                            <table id="listaCargosAC_Fac" align="left"></table>
                            <div id="plistaCargosAC_Fac" align="left"></div>
                        </div>
                    </td>
                </tr>
                <tr>
                    <td class="tdIzq">
                        OBSERVACI&Oacute;N
                    </td>
                    <td colspan="3" class="tdIzq">
                        <textarea type="text" cols="100" id="txtObservacionAC_Fac" name="txtObservacionAC_Fac" class="textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></textarea>
                    </td>
                </tr>

            </table>
            <div>
                <br>   
                <br>
                <button id="btnAnularCargoAC_Fac" >Anular</button>
                <button id="btnSalirAC_Fac" >Salir</button>
            </div>
        </div>
        <div id ="dialog-anularCargoAC_FAC">

        </div>
        <div>

        </div>
    </div>

</div>
<script type="text/javascript">
                    $(document).ready(function() {
                        after_ready_anular_cargos();
                    });

</script>