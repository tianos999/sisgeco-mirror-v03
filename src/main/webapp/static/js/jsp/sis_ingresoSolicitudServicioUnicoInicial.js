function inicializar_mac_ingresoSolicitudServicioUnicoInicial(listaProvinciasGenCarg, sufijo) {
    $("#btnSiguiente" + sufijo).button();
    estilizaBoton("#btnSiguiente" + sufijo, BTN.SIGUIENTE);
    setMensaje("#msjError" + sufijo, "INGRESE PROVINCIA Y DISTRITO DONDE SER&Aacute; ATENDIDA LA SOLICITUD", MSG.INFO);

    $("#btnSiguiente" + sufijo).click(function() {
        var prueba = [{
                id: "#txtIdProvincia" + sufijo,
                descripcion: "PROVINCIA"
            }, {
                id: "#txtIdDistrito" + sufijo,
                descripcion: "DISTRITO"
            }];
        var mensaje = evaluarCamposVacios(prueba);
        if ($.trim(mensaje).length !== 0) {
            setMensaje("#msjError" + sufijo, "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
        } else {
            var data = new Object();
            data.id_provincia = $("#txtIdProvincia" + sufijo).val();
            data.id_distrito = $("#txtIdDistrito" + sufijo).val();
            data.provincia = $("#txtDescProvincia" + sufijo).val();
            data.distrito = $("#txtDescDistrito" + sufijo).val();
            cargaDinamicoComercial($("#txtHFlujo" + sufijo).val(), "accionIngresoSolicitudServicioUnico", $("#ingresarSolicitudServicioUnico" + sufijo), data);
        }
    });
    verificarCambiosAC("#txtIdProvincia" + sufijo, ["#txtDescProvincia" + sufijo, "#txtIdDistrito" + sufijo, "#txtDescDistrito" + sufijo]);
    
        cargaDataAutoComp(listaProvinciasGenCarg, "#txtIdProvincia" + sufijo, "#txtDescProvincia" + sufijo, "#txtIdDistrito" + sufijo,
                function(idProvincia) {
                    obtenerDistritos(idProvincia, 0, "#txtIdDistrito" + sufijo, "#txtDescDistrito" + sufijo, "#btnSiguiente" + sufijo, null);
                }, 1, null, null);

        $("#txtIdProvincia" + sufijo).focus();        
    }
