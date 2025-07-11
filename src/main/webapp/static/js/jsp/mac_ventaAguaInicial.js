function inicializar_mac_ventaAguaInicial(listaProvinciasGenCarg) {
    $("#btnSiguienteVAI_Mac").button();
    estilizaBoton("#btnSiguienteVAI_Mac", BTN.SIGUIENTE);
    setMensaje("#msjErrorVAI_Mac", "INGRESE PROVINCIA Y DISTRITO DONDE SER&Aacute; ATENDIDA LA SOLICITUD", MSG.INFO);

    $("#btnSiguienteVAI_Mac").click(function () {
        var prueba = [{
                id: "#txtIdProvinciaVAI_Mac",
                descripcion: "PROVINCIA"
            }, {
                id: "#txtIdDistritoVAI_Mac",
                descripcion: "DISTRITO"
            }];
        var mensaje = evaluarCamposVacios(prueba);
        if ($.trim(mensaje).length !== 0) {
            setMensaje("#msjErrorVAI_Mac", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
        } else {
            var data = new Object();
            data.id_provincia = $("#txtIdProvinciaVAI_Mac").val();
            data.id_distrito = $("#txtIdDistritoVAI_Mac").val();
            data.provincia = $("#txtDescProvinciaVAI_Mac").val();
            data.distrito = $("#txtDescDistritoVAI_Mac").val();
            verificarPozosEnProvinciaDistritoVAI_Mac(data);
        }
    });
    verificarCambiosAC("#txtIdProvinciaVAI_Mac", ["#txtDescProvinciaVAI_Mac", "#txtIdDistritoVAI_Mac", "#txtDescDistritoVAI_Mac"]);

    cargaDataAutoComp(listaProvinciasGenCarg, "#txtIdProvinciaVAI_Mac", "#txtDescProvinciaVAI_Mac", "#txtIdDistritoVAI_Mac",
            function (idProvincia) {
                obtenerDistritos(idProvincia, 0, "#txtIdDistritoVAI_Mac", "#txtDescDistritoVAI_Mac", "#btnSiguienteVAI_Mac", null);
            }, 1, null, null);

    $("#txtIdProvinciaVAI_Mac").focus();
}

function verificarPozosEnProvinciaDistritoVAI_Mac(datos) {
    var url = "buscarPozosHabilitadosEnProvDist.htm";
    var exito = false;
    ajaxGeneral(url,
            datos
            , function () {
                adcoui("#btnSiguienteVAI_Mac", false);
                setMensaje("#msjErrorVAI_Mac", "BUSCANDO POZOS...", MSG.INFO);
            }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            var d = JSON.parse(data);
            cargaDinamicoComercial($("#txtHFlujoVAI_Mac").val(), "accionVentaAgua", $("#ventaAguaInicialPadre"), datos);
            setMensaje("#msjErrorVAI_Mac", mensaje, MSG.INFO2);
        }, function (error) {
            setMensaje("#msjErrorVAI_Mac", error, MSG.FRACASO);
        }, function (error) {
            setMensaje("#msjErrorVAI_Mac", error, MSG.EXCEPTION);
        });
    }, function (a, b, error) {
        setMensaje("#msjErrorVAI_Mac", error, MSG.EXCEPTION);
    }, function () {
        adcoui("#btnSiguienteVAI_Mac", !exito);
        if (!exito) {
            $("#txtIdProvinciaVAI_Mac").focus();
        }
    });
    return exito;
}