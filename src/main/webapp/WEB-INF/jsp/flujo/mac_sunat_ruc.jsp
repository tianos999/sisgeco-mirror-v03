<%@page contentType="text/html" pageEncoding="utf-8"%>

<div id="divConsultarRuc">
    <ul>
        <li><a id="tServRCP_FACELECT" href="#tabConsultaNormal">CONSULTA SUNAT</a></li>                    
        <li><a id="tSoliRCP_FACELECT" href="#tabConsultaNueva">CONSULTA NUEVA</a></li>
    </ul>
    <div id="tabConsultaNormal">
        <table summary="" width="750" height="555" align="center">
            <tr>
                <td>
                    <iframe align="middle" src="http://www.sunat.gob.pe/cl-ti-itmrconsruc/jcrS00Alias" width="750" height="554" scrolling="No" frameborder="0"></iframe>
                </td>
            </tr>
        </table>
    </div>
    <div id="tabConsultaNueva">
        <div>
            <table class="w90">
                <tr>
                    <td>
                        <br />
                    </td>
                </tr>
                <tr class="tdCent">
                    <td colspan="4">N° RUC <input type="text" id="txtNumRucMSR_Mac" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="11" /> <button id="btnBuscarRucMSR_Mac">BUSCAR</button></td>
                </tr>
            </table>

            <hr /><div align="center" class="tdCent tdBot h20px mensaje" id="mensajeMSR_Mac"></div><hr /> 
            <table class="w90">
                <tr>
                    <td>
                        <br />
                    </td>
                </tr>
                <tr>
                    <td colspan="1" class="w20">RUC </td>
                    <td colspan="3" class="w80"><input id="txtRucEncuentradosMSR_Mac" readonly class="w80" /></td>
                </tr>
                <tr >
                    <td colspan="1">RAZ&Oacute;N SOCIAL&nbsp;&nbsp;</td>
                    <td colspan="3"><input id="txtRazonSocialMSR_Mac" readonly class="w80" /></td>
                </tr>
                <tr>
                    <td colspan="1">DIRECCI&Oacute;N </td>
                    <td colspan="3"><input id="txtDirecionMSR_Mac" readonly class="w80" /></td>
                </tr>
                <tr></tr>
                <tr></tr>
            </table>
            <br />
            <br />
            <br />
            <br />
            <br />
            <br />
            <br />
            <br />
            <br />
            <br />
        </div>
    </div>
</div>

<script type="text/javascript">

    $('#divConsultarRuc').crearTabs({
        selects: []
    });
    setMensaje("#mensajeMSR_Mac", "INGRESE N\xDAMERO DE RUC Y HAGA CLIC EN BUSCAR.", 1);
    $("#btnBuscarRucMSR_Mac").button();
    estilizaBoton("#btnBuscarRucMSR_Mac", BTN.BUSCAR);
    saltoSiguiente("#txtNumRucMSR_Mac", "#btnBuscarRucMSR_Mac");

    $("#txtNumRucMSR_Mac").focus(function () {
        $("#txtNumRucMSR_Mac").select();
    });

    $("#btnBuscarRucMSR_Mac").click(function () {
        if ($.trim($("#txtNumRucMSR_Mac").val()).length == 11) {
            var RUCValido = validaRUC($.trim($("#txtNumRucMSR_Mac").val()));
            if (!RUCValido) {
                $("#mensajeMSR_Mac").html("<span class='lbFracaso'>RUC INV&Aacute;LIDO</span>");
                $("#txtNumRucMSR_Mac").select();
                $("#txtNumRucMSR_Mac").focus();
            } else {
                buscarClientePorRucMSR_Mac();
            }
        } else {
            setMensaje("#mensajeMSR_Mac", "DEBE INGRESAR UN N\xDAMERO DE 11 D\xCDGITOS", 3);
            $("#txtNumRucMSR_Mac").select();
            $("#txtNumRucMSR_Mac").focus();
        }
    });

    function limpiarCamposMSR_Mac() {
        $("#txtRazonSocialMSR_Mac").val("");
        $("#txtRucEncuentradosMSR_Mac").val("");
        $("#txtDirecionMSR_Mac").val("");
    }

    function buscarClientePorRucMSR_Mac() {
        ajaxGeneral("obtenerDatosClientePorRuc.htm", {
            ruc: $("#txtNumRucMSR_Mac").val()
        },
                function () {
                    adcoui("#btnBuscarRucMSR_Mac", false);
                    setMensaje("#mensajeMSR_Mac", "BUSCANDO RAZ\xD3N SOCIAL...", 1);
                    limpiarCamposMSR_Mac();
                },
                function (datare) {
                    ejecutarSuccessDefault(datare,
                            function (mensaje, datar) {
                                var data = JSON.parse(datar);
                                $("#txtRazonSocialMSR_Mac").val(data.razonSocial);
                                $("#txtRucEncuentradosMSR_Mac").val(data.ruc);
                                $("#txtDirecionMSR_Mac").val(data.direccion);
                                setMensaje("#mensajeMSR_Mac", "DATOS ENCONTRADOS", 2);
                            },
                            function (mensaje) {
                                setMensaje("#mensajeMSR_Mac", mensaje, 0);
                                limpiarCamposMSR_Mac();
                            },
                            function (mensaje) {
                                setMensaje("#mensajeMSR_Mac", mensaje, 0);
                                limpiarCamposMSR_Mac();
                            });
                },
                function (a, b, errorThrow) {
                    setMensaje("#mensajeMSR_Mac", errorThrow, 0);
                    limpiarCamposMSR_Mac();
                },
                function () {
                    adcoui("#btnBuscarRucMSR_Mac", true);
                }
        );
    }
</script>
