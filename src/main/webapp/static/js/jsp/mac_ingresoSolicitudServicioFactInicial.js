function inicializar_mac_ingresoSolicitudServicioFactInicial(d, a, c) {
    $("#btnSiguienteISSF_Mac").button();
    estilizaBoton("#btnSiguienteISSF_Mac", BTN.SIGUIENTE);
    setMensaje("#msjErrorISSF_Mac", "INGRESE PROVINCIA Y DISTRITO DONDE SER&Aacute; ATENDIDA LA SOLICITUD", MSG.INFO);
    $("#btnSiguienteISSF_Mac").click(function() {
        var f = [{
            id: "#txtIdProvinciaISSF_Mac",
            descripcion: "PROVINCIA"
        }, {
            id: "#txtIdDistritoISSF_Mac",
            descripcion: "DISTRITO"
        }];
        var e = evaluarCamposVacios(f);
        if ($.trim(e).length != 0) {
            setMensaje("#msjErrorISSF_Mac", "CAMPOS FALTANTES: " + e, MSG.FRACASO)
        } else {
            ajaxGeneral("validandoCierreOficinaDeRecaudacion.htm", {
                idProvincia: $("#txtIdProvinciaISSF_Mac").val(),
                idDistrito: $("#txtIdDistritoISSF_Mac").val()
            }, function() {
                $("#msjErrorISSF_Mac").html("<span class='lbinfo'>VALIDANDO...</span>");
                $("#btnSiguienteISSF_Mac").button("option", "disabled", true)
            }, function(g) {
                ejecutarSuccessDefault(g, function(h, i) {
                    exito = true;
                    $("#btnSiguienteISSF_Mac").button("option", "disabled", false);
                    $("#msjErrorISSF_Mac").html(h);
                    var i = new Object();
                    i.id_provincia = $("#txtIdProvinciaISSF_Mac").val();
                    i.id_distrito = $("#txtIdDistritoISSF_Mac").val();
                    i.provincia = $("#txtDescProvinciaISSF_Mac").val();
                    i.distrito = $("#txtDescDistritoISSF_Mac").val();
                    cargaDinamicoComercial($("#txtHFlujoISSSCI_Mac").val(), "accionIngresarSolicitudServicioFact", "#ingresarSolicitudServicioFactPadre", i)
                }, function(h) {
                    $("#msjErrorISSF_Mac").html(h);
                    $("#btnSiguienteISSF_Mac").button("option", "disabled", false);
                    $("#btnSiguienteISSF_Mac").focus()
                }, function(h) {
                    $("#msjErrorISSF_Mac").html(h);
                    $("#btnSiguienteISSF_Mac").button("option", "disabled", false);
                    $("#btnSiguienteISSF_Mac").focus()
                })
            }, function(i, g, h) {
                $("#msjErrorISSF_Mac").html(h)
            })
        }
    });
    verificarCambiosAC("#txtIdProvinciaISSF_Mac", ["#txtDescProvinciaISSF_Mac", "#txtIdDistritoISSF_Mac", "#txtDescDistritoISSF_Mac"]);
    var b = {
        listaProvincias: d,
        usuarioProvincia: a,
        usuarioDistrito: c,
        idCompProvincia: "#txtIdProvinciaISSF_Mac",
        descCompProvincia: "#txtDescProvinciaISSF_Mac",
        idCompDistrito: "#txtIdDistritoISSF_Mac",
        descCompDistrito: "#txtDescDistritoISSF_Mac",
        idCompSiguiente: "#btnSiguienteISSF_Mac",
        clickIguales: true
    };
    autoSeleccionaProvinciaDistrito(b)
};