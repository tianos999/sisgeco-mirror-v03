/* 
 * @autor EYLER CRUZ
 */
var esNuevoMantMSSD_Cat, data, suministro;

function inicializar_mac_mantenimientoSuministroSubsidiadoDetalle(esNuevo) {
    $("#btnNuevoMSSD_Cat").button();
    $("#btnBuscarMSSD_Cat").button();
    $("#btnGuardarMSSD_Cat").button();
    esNuevoMantMSSD_Cat = esNuevo;
    evaluarSiEsRegistroNuevo(esNuevo);

    estilizaBoton("#btnNuevoMSSD_Cat", BTN.NUEVO);
    estilizaBoton("#btnBuscarMSSD_Cat", BTN.BUSCAR);
    estilizaBoton("#btnGuardarMSSD_Cat", BTN.GUARDAR);

    $("#txtFechaVigenciaMSSD_Cat").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {

        }
    });


    $("#btnBuscarMSSD_Cat").click(function () {
        var numInscripcion = trim($("#txtSuministroMSSD_Cat").val());
        obtenerInformacionSuministro(numInscripcion);
    });
    $("#btnNuevoMSSD_Cat").click(function () {
        limpiarCamposMSSD(true);
        $("#txtSuministroMSSD_Cat").val("");
    });

    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarSuministroSubsudioMSSD_Cat", null,
            function () {
                registrarSuministroSubsidiado();
            }, null, "&#191; DESEA GUARDAR EL SUMINISTRO SUBSIDIADO?");

    crearDialogMensajeConfirmacion("#dialog-ConfirmaActualizarSuministroSubsudioMSSD_Cat", null,
            function () {
                llenaDatosSubsidio(data);
            }, null, "&#191; DESEA ACTUALIZAR LA FECHA DE VIGENCIA DEL SUMINISTRO SUBSIDIADO?");

    $("#btnGuardarMSSD_Cat").click(function () {
        var campos = [
            {
                id: "#txtSuministroMSSD_Cat",
                descripcion: "SUMINISTRO"
            }, {
                id: "#txtTitularMSSD_Cat",
                descripcion: "TITULAR"
            }, {
                id: "#txtFechaVigenciaMSSD_Cat",
                descripcion: "FECHA_VIGENCIA"
            }
        ];
        var mensaje = evaluarCamposVacios(campos);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeMSSD_Cat").html("<span class='lbinfo2'> CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            $("#dialog-ConfirmaGuardarSuministroSubsudioMSSD_Cat").dialog("open");
        }
    });
}

function evaluarSiEsRegistroNuevo(estado) {
    adco("#txtSuministroMSSD_Cat", estado);
    adcoui("#btnBuscarMSSD_Cat", estado);
    mdch("#chkSubsidioVigenteMSSD_Cat", !estado);
    $("#txtFechaVigenciaMSSD_Cat").datepicker("option", "minDate", $("#txtFechaVigenciaMSSD_Cat").val());

}

function limpiarCamposMSSD(opcion) {
    $("#txtTitularMSSD_Cat").val("");
    $("#txtDireccionMSSD_Cat").val("");
    $("#txtFechaVigenciaMSSD_Cat").val("");
    $("#txtNumSubsidioMSSD_Cat").val("");
    mdch($("#chkSubsidioVigenteMSSD_Cat"), !opcion);
    adco("#txtSuministroMSSD_Cat", opcion);
    adcoui("#btnBuscarMSSD_Cat", opcion);
    adco("#chkSubsidioVigenteMSSD_Cat", opcion);
    adcoui("#btnGuardarMSSD_Cat", opcion);
    setMensaje("#mensajeMSSD_Cat", "INGRESE SUMINISTRO", 1);
    $("#txtNumSubsidioMSSD_Cat").val("0");
}

function llenaDatosSubsidio(data) {
    $("#txtTitularMSSD_Cat").val(data.titular);
    $("#txtDireccionMSSD_Cat").val(data.direccionPredio);
    $("#txtFechaVigenciaMSSD_Cat").val(data.fechaVigencia);
    $("#txtNumSubsidioMSSD_Cat").val(data.idCorrSuministroSubsidiado);
    mdch($("#chkSubsidioVigenteMSSD_Cat"), true);
    adco("#chkSubsidioVigenteMSSD_Cat", false);
    adcoui("#btnBuscarMSSD_Cat", false);
    adco("#txtSuministroMSSD_Cat", false);
    esNuevoMantMSSD_Cat = false;
    console.log('ayui');
}

function obtenerInformacionSuministro(numInscripcion) {
    ajaxGeneral("buscarSuministroSubsidiado.htm", {
        numInscripcion: numInscripcion
    },
            function () {
                setMensaje("#mensajeMSSD_Cat", "BUSCANDO SUMINISTRO...", 1);
                adcoui("#btnBuscarMSSD_Cat", false);
            },
            function (datare) {
                ejecutarSuccessDefault(datare,
                        function (mensaje, dat) {
                            var datar = JSON.parse(dat);
                            data = datar;
                            limpiarCamposMSSD(true);
                            if (datar.subsidioVigente) {
                                $("#dialog-ConfirmaActualizarSuministroSubsudioMSSD_Cat").dialog("open");
                            } else {
                                $("#txtTitularMSSD_Cat").val(datar.titular);
                                $("#txtDireccionMSSD_Cat").val(datar.direccionPredio);
                                adco("#txtSuministroMSSD_Cat", false);
                                mdch($("#chkSubsidioVigenteMSSD_Cat"), true);
                                adco("#chkSubsidioVigenteMSSD_Cat", false);
                                esNuevoMantMSSD_Cat = true;
                            }
                            setMensaje("#mensajeMSSD_Cat", mensaje, 2);
                        },
                        function (msg) {
                            $("#mensajeMSSD_Cat").html(msg);
                            limpiarCamposMSSD(false);
                        }, function (msg) {
                    $("#mensajeMSSD_Cat").html(msg);
                });
            },
            function (a, b, erroThrow) {
                setMensaje("#mensajeMSSD_Cat", erroThrow, 0);
            },
            function () {
                adcoui("#btnBuscarMSSD_Cat", true);
            });
}

function registrarSuministroSubsidiado() {
    ajaxGeneral("registrarSuministroSubsidiado.htm", {
        idCorrSuministroSubsidiado: $("#txtNumSubsidioMSSD_Cat").val(),
        numInscripcion: $("#txtSuministroMSSD_Cat").val(),
        fechaVigencia: $("#txtFechaVigenciaMSSD_Cat").val(),
        subsidioVigente: $("#chkSubsidioVigenteMSSD_Cat").is(":checked"),
        isUpdate: !esNuevoMantMSSD_Cat
    }, function () {
        adcoui("#btnGuardarMSSD_Cat", false);
    }
    , function (datar) {
        ejecutarSuccessDefault(datar,
                function (msg, datat) {
                    $("#txtNumSubsidioMSSD_Cat").val(datat);
                    $("#mensajeMSSD_Cat").html(msg);
                    adcoui("#btnGuardarMSSD_Cat", false);

                }, function (msg) {
            $("#mensajeMSSD_Cat").html(msg);
            adcoui("#btnGuardarMSSD_Cat", true);
        }, function (msg) {
            $("#mensajeMSSD_Cat").html(msg);
            adcoui("#btnGuardarMSSD_Cat", true);

        });
    }, function () {}, function () {

    }, false);
}
