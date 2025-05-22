function inicia_cas_impedimentoPermanenteDetalle(idCorrClienteImpedimento,numSuministroConImpedimento) {
    $("#btnGuardarIPD_Cas").button();
    $("#btnCancelarIPD_Cas").button();

    estilizaBoton("#btnGuardarIPD_Cas", BTN.GUARDAR);
    estilizaBoton("#btnCancelarIPD_Cas", BTN.ATRAS_REGRESAR);

    saltoSiguiente("#txtFechaLevantamientoIPD_Cas", "#txtObservacionLevantamientoIPD_Cas");
    cambiarComillaSimple("#txtObservacionLevantamientoIPD_Cas");
    saltoSiguiente("#txtObservacionLevantamientoIPD_Cas", "#btnGuardarIPD_Cas");

    limitarCajaTexto("#txtObservacionLevantamientoIPD_Cas", 100);
    $("#idCorrClienteImpedimentoIPD_Cas").val(idCorrClienteImpedimento);
    $("#numSuministroConImpedimentoIPD_Cas").val(numSuministroConImpedimento);
    crearDialogMensajeConfirmacion("#dialog-guardarIPD_Cas", null,
            function () {
                levantarImpedimentoPermanenteSuministroTIPD_Cas();
            },
            null, "\u00BF SEGURO QUE DESEA LEVANTAR IMPEDIMENTO PERMANENTE ?");

    $("#btnCancelarIPD_Cas").click(function () {
        regresarIPD_Cas();
    });
    
    $("#btnGuardarIPD_Cas").click(function () {
        var prueba = [
            {
                id: "#txtFechaLevantamientoIPD_Cas",
                descripcion: "FECHA_DE_LEVANTAMIENTO_IMPEDIMENTO"
            },
            {
                id: "#txtObservacionLevantamientoIPD_Cas",
                descripcion: "OBSERVACI\xD3N_DE_IMPEDIMENTO_PERMANENTE"
            }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if ($.trim(mensaje).length != 0) {
            setMensaje("#mensajeIPD_Cas", "CAMPOS FALTANTES: " + mensaje, 3);
        }
        else {
            $("#dialog-guardarIPD_Cas").dialog("open");
        }
    });
    $("#txtFechaLevantamientoIPD_Cas").datepicker({
        showWeek: false,
        firstDay: 1, 
        dateFormat: 'dd/mm/yy', 
        maxDate:$("#fechaActualIPD_Cas").val(), 
        onSelect: function(date) {
            $("#txtFechaLevantamientoIPD_Cas").focus();
        }
    });
}

function regresarIPD_Cas() {
    cargaDinamicoComercial($("#idFlujoIPD_Cas").val(), "regresar", $("#div_DetIPD_Cas"), {
        numInscri:$("#numSuministroConImpedimentoIPD_Cas").val()
    });
}

function levantarImpedimentoPermanenteSuministroTIPD_Cas() {
    var data = new Object();
    data.idCorrClienteImpedimento = $("#idCorrClienteImpedimentoIPD_Cas").val();
    data.fechaLevantamiento = $("#txtFechaLevantamientoIPD_Cas").val();
    data.observacionLevantamiento = $("#txtObservacionLevantamientoIPD_Cas").val().toUpperCase();
    var exito = false;
    ajaxGeneral("levantarImpedimentoPermanenteSuministro.htm", data,
            function () {
                adcoui("#btnGuardarIPD_Cas", false);
                adcoui("#btnCancelarIPD_Cas", false);
                setMensaje("#mensajeIPD_Cas", "GUARDANDO...", 1);
            }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            exito = true;
            setMensaje("#mensajeIPD_Cas", mensaje + " REDIRECCIONANDO...", 2);
            setTimeout(function () {
                regresarIPD_Cas();
            }, T_NORMAL);
        }, function (mensaje) {
            setMensaje("#mensajeIPD_Cas", mensaje, 0);
        }, function (mensaje) {
            setMensaje("#mensajeIPD_Cas", mensaje, 0);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeIPD_Cas", errorThrow, 0);
    }, function () {
        adcoui("#btnCancelarIPD_Cas", !exito);
        adcoui("#btnGuardarIPD_Cas", !exito);
    }
    );
}