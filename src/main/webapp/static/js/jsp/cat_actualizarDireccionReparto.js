var objPredioADR_Cat;
function inicializar_cat_administrarClienteRucEstablecimiento_ADR_Cat() {
    $("#btn_buscarSuministroADR_Cat").click(function () {
        setMensaje("#mensajeADR_Cat", "", "");

        if ($("#txt_suministroADR_Cat").val().length == 0) {
            setMensaje("#mensajeADR_Cat", "INGRESE N\xDAMERO DE SUMINISTRO", 3);
            $("#txt_suministroADR_Cat").focus();
            return;
        } else {
            var data = {
                numSuministro: $.trim($("#txt_suministroADR_Cat").val())
            };
            ajaxGeneral("buscarSuministro.htm", data, function () {
                $("#btn_buscarSuministroADR_Cat").blur();
                $("#mensajeADR_Cat").html("<span class='lbinfo'>BUSCANDO DATOS...</span>");
                $("#btn_buscarSuministroADR_Cat").button("option", "disabled", true);
                limpiarCamposADR_Cat();
                $("#btnGuardarDirRepADR_Cat").button("option", "disabled", true);
                adco("#chkMismaDePredioADR_Cat", false);
                habilitarCamposADR_Cat(false);
                mdch("#chkMismaDePredioADR_Cat", false);
            }, function (datar) {
                ejecutarSuccessDefault(datar, function (msg, datat) {
                    $("#mensajeADR_Cat").html(msg);
                    var datap = JSON.parse(datat);
                    $("#txtSuministroADR_Cat").val($("#txt_suministroADR_Cat").val());
                    $("#btnGuardarDirRepADR_Cat").button("option", "disabled", false);
                    $("#txtNombreClienteADR_Cat").val(datap.nombre);
                    $("#txtDireccionPredioADR_Cat").val(datap.direccion);
                    $("#txtDireccionRepartoADR_Cat").val(datap.direccionReparto);
                    $("#txtCategoriaADR_Cat").val(getDescripcionCategoriasFromListTO(datap.listaCategorias));
                    $("#txtCodCatastralADR_Cat").val(datap.codCatastral);
                    $("#txtHabilitadoADR_Cat").val(datap.habilitado ? "HABILITADO" : "DESHABILITADO");
                    $("#txtIdZonaDirRepADR_Cat").focus();
                    $("#txtIdProvinciaDirRepADR_Cat").val(datap.idProvincia);
                    $("#txtDescProvinciaDirRepADR_Cat").val(datap.descProvincia);
                    $("#txtIdDistritoDirRepADR_Cat").val(datap.idDistrito);
                    $("#txtDescDistritoDirRepADR_Cat").val(datap.descDistrito);
                    objPredioADR_Cat = new Object();
                    objPredioADR_Cat.numZona = datap.numZona;
                    objPredioADR_Cat.numVia = datap.numVia;
                    objPredioADR_Cat.manzana = datap.manzana;
                    objPredioADR_Cat.lote = datap.lote;
                    objPredioADR_Cat.numero = datap.numero;
                    objPredioADR_Cat.piso = datap.piso;
                    objPredioADR_Cat.departamento = datap.departamento;
                    objPredioADR_Cat.referencia = decodificaHtml(datap.referencia);
                    obtenerZonas(datap.idProvincia, datap.idDistrito, "#txtIdZonaDirRepADR_Cat", "#txtTipoZonaDirRepADR_Cat", "#txtDescZonaDirRepADR_Cat", "#txtIdViaDirRepADR_Cat", false);
                    obtenerVias(datap.idProvincia, datap.idDistrito, "#txtIdViaDirRepADR_Cat", "#txtTipoViaDirRepADR_Cat", "#txtDescripDescTipoViaDirRepADR_Cat", "#txtMznDirRepADR_Cat", false);
                    adco("#chkMismaDePredioADR_Cat", true);
                    habilitarCamposADR_Cat(true);
                    $("#txtIdZonaDirRepADR_Cat").focus();
                }, function (msg) {
                    $("#mensajeADR_Cat").html(msg);
                    $("#txt_suministroADR_Cat").focus();
                }, function (msg) {
                    $("#mensajeADR_Cat").html(msg);
                });
            }, function () {
            }, function () {
                $("#btn_buscarSuministroADR_Cat").button("option", "disabled", false);
            }, false);
        }
    });

    $("#btnGuardarDirRepADR_Cat").click(function () {
        setMensaje("#mensajeADR_Cat", "", 1);

        if ($("#txtDirConjRepADR_Cat").val().length == 0) {
            setMensaje("#mensajeADR_Cat", "INGRESE DIRECCI&Oacute;N DE REPARTO", 3);
            $("#txtIdZonaDirRepADR_Cat").focus();
            return;
        } else {
            if ($.trim($("#txtDirConjRepADR_Cat").val().toUpperCase()) == $.trim($("#txtDireccionRepartoADR_Cat").val().toUpperCase())) {
                setMensaje("#mensajeADR_Cat", "NO SE ENCONTR&Oacute; DIFERENCIA EN DIRECCI&Oacute;N DE REPARTO", 3);
                return;
            } else {
                $("#dialog-confirmarGuardarADR_Cat").dialog("open");
            }   
        }
    });

    $("#btnAceptarDirRepADR_Cat").click(function () {
        $("#txtDirConjRepADR_Cat").val("");
        $("#mensajeADR_Cat").html("");
        var rptaDir = getDireccionRepartoADR_Cat();
        if (rptaDir.error !== null) {
            $("#mensajeADR_Cat").html("<span class='lbFracaso'>" + rptaDir.error + "</span>");
            if (rptaDir.error.indexOf("ZONA") !== -1) {
                $("#txtIdZonaDirRepADR_Cat").focus();
            } else if (rptaDir.error.indexOf("VIA") !== -1) {
                $("#txtIdViaDirRepADR_Cat").focus();
            } else {
                $("#txtMznDirRepADR_Cat").focus();
            }
            gotoHead();
        } else if (rptaDir.dir != null) {
            $("#txtDirConjRepADR_Cat").val(rptaDir.dir);
            $("#btnGuardarDirRepADR_Cat").focus();
        }
    });

    $("#chkMismaDePredioADR_Cat").click(function () {
        if (valch($(this))) {
            habilitarCamposADR_Cat(false);
            //copiamos la informacion
            asignarValorACConTipo("#txtIdZonaDirRepADR_Cat", "#txtDescZonaDirRepADR_Cat", "#txtTipoZonaDirRepADR_Cat", objPredioADR_Cat.numZona);
            asignarValorACConTipo("#txtIdViaDirRepADR_Cat", "#txtDescripDescTipoViaDirRepADR_Cat", "#txtTipoViaDirRepADR_Cat", objPredioADR_Cat.numVia);
//            $("#txtRefDirRepADR_Cat").val(objPredioADR_Cat.referencia);
            $("#txtLoteDirRepADR_Cat").val(objPredioADR_Cat.lote);
            $("#txtNumDirRepADR_Cat").val(objPredioADR_Cat.numero);
            $("#txtMznDirRepADR_Cat").val(objPredioADR_Cat.manzana);
            $("#txtPisoDirRepADR_Cat").val(objPredioADR_Cat.piso);
            $("#txtDepartamentoDirRepADR_Cat").val(objPredioADR_Cat.departamento);
            $("#txtDirConjRepADR_Cat").val($("#txtDireccionPredioADR_Cat").val());
        } else {
            habilitarCamposADR_Cat(true);
            //limpiamos la informacion
            $("#txtIdZonaDirRepADR_Cat").val("");
            $("#txtDescZonaDirRepADR_Cat").val("");
            $("#txtTipoZonaDirRepADR_Cat").val("");
            $("#txtIdViaDirRepADR_Cat").val("");
            $("#txtDescripDescTipoViaDirRepADR_Cat").val("");
            $("#txtTipoViaDirRepADR_Cat").val("");
            $("#txtLoteDirRepADR_Cat").val("");
            $("#txtNumDirRepADR_Cat").val("");
            $("#txtMznDirRepADR_Cat").val("");
            $("#txtPisoDirRepADR_Cat").val("");
            $("#txtDepartamentoDirRepADR_Cat").val("");
            $("#txtDirConjRepADR_Cat").val("");
//            $("#txtRefDirRepADR_Cat").val("");
            $("#txtIdZonaDirRepADR_Cat").focus();
        }
    });
}
function habilitarCamposADR_Cat(valor) {
    adco("#txtIdZonaDirRepADR_Cat", valor);
    adco("#txtIdViaDirRepADR_Cat", valor);
    adco("#txtMznDirRepADR_Cat", valor);
    adco("#txtLoteDirRepADR_Cat", valor);
    adco("#txtNumDirRepADR_Cat", valor);
    adco("#txtPisoDirRepADR_Cat", valor);
    adco("#txtDepartamentoDirRepADR_Cat", valor);
//    adco("#txtRefDirRepADR_Cat", valor);
    adcoui("#btnAceptarDirRepADR_Cat", valor);
}
function getDireccionRepartoADR_Cat() {
    var tzona = $("#txtTipoZonaDirRepADR_Cat").val();
    var zona = $("#txtDescZonaDirRepADR_Cat").val();
    var tvia = $("#txtTipoViaDirRepADR_Cat").val();
    var via = $("#txtDescripDescTipoViaDirRepADR_Cat").val();
    var mzn = $("#txtMznDirRepADR_Cat").val();
    var lote = $("#txtLoteDirRepADR_Cat").val();
    var numero = $("#txtNumDirRepADR_Cat").val();
    var departamento = $("#txtDepartamentoDirRepADR_Cat").val();
    var piso = $("#txtPisoDirRepADR_Cat").val();
    var rptaDir = evaluaDireccion(tzona, zona, tvia, via, mzn, lote, numero, departamento, piso);
    return rptaDir;
}

function guardarDireccionReparto_ADR_Cat() {
    var data = {
        numInscripcion: $.trim($("#txtSuministroADR_Cat").val()),
        direccionReparto: $.trim($("#txtDirConjRepADR_Cat").val().toUpperCase())
    };
    ajaxGeneral("guardarDireccionReparto.htm", data, function () {
        $("#btnGuardarDirRepADR_Cat").blur();
        $("#mensajeADR_Cat").html("<span class='lbinfo'>GUARDANDO...</span>");
        $("#btnGuardarDirRepADR_Cat").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, datat) {
            $("#mensajeADR_Cat").html(msg);
//            var datap = JSON.parse(datat);
        }, function (msg) {
            $("#mensajeADR_Cat").html(msg);
        }, function (msg) {
            $("#mensajeADR_Cat").html(msg);
        });
    }, function () {
    }, function () {
    }, false);
}
function limpiarCamposADR_Cat() {
    $("#txtSuministroADR_Cat").val("");
    $("#txtDireccionRepartoADR_Cat").val("");
    $("#txtNombreClienteADR_Cat").val("");
    $("#txtDireccionPredioADR_Cat").val("");
    $("#txtCategoriaADR_Cat").val("");
    $("#txtCodCatastralADR_Cat").val("");
    $("#txtHabilitadoADR_Cat").val("");
    mdch("#chkMismaDePredioADR_Cat", false);
    $("#tbDireccionRepartoReciboADR_Cat").find("input[type=text]").val("");
//    $("#txtRefDirRepADR_Cat").val("");
}

function after_ready_ADR_Cat() {
    saltoSiguiente("#txt_suministroADR_Cat", "#btn_buscarSuministroADR_Cat");
    saltoSiguiente("#txtRazonSocialADR_Cat", "#btnGuardarDirRepADR_Cat");
    $("#btn_buscarSuministroADR_Cat").button();
    estilizaBoton("#btn_buscarSuministroADR_Cat", BTN.BUSCAR);
    $("#btnGuardarDirRepADR_Cat").button();
    estilizaBoton("#btnGuardarDirRepADR_Cat", BTN.GUARDAR);
    $("#btnAceptarDirRepADR_Cat").button();
    estilizaBoton("#btnAceptarDirRepADR_Cat", BTN.ACEPTAR);
    $("#btnGuardarDirRepADR_Cat").button("option", "disabled", true);
    buscaEscogeSuministro({
        input: "#txt_suministroADR_Cat",
        btn: "#btn_buscarSuministroADR_Cat"
    });
    $("#txt_suministroADR_Cat").focus();

    crearDialogMensajeConfirmacion("#dialog-confirmarGuardarADR_Cat", null,
            function () {
                guardarDireccionReparto_ADR_Cat();
            },
            null, "&#191; DESEA GUARDAR DIRECCI&Oacute;N REPARTO ?");

//    limitarCajaTexto("#txtRefDirRepADR_Cat", 100);
    verificarCambiosAC("#txtIdZonaDirRepADR_Cat", ["#txtTipoZonaDirRepADR_Cat", "#txtDescZonaDirRepADR_Cat", "#txtDirConjRepADR_Cat"]);
    verificarCambiosAC("#txtIdViaDirRepADR_Cat", ["#txtTipoViaDirRepADR_Cat", "#txtDescripDescTipoViaDirRepADR_Cat", "#txtDirConjRepADR_Cat"]);
    verificarCambiosAC("#txtMznDirRepADR_Cat", ["#txtDirConjRepADR_Cat"]);
    verificarCambiosAC("#txtLoteDirRepADR_Cat", ["#txtDirConjRepADR_Cat"]);
    verificarCambiosAC("#txtPisoDirRepADR_Cat", ["#txtDirConjRepADR_Cat"]);

    saltoSiguiente("#txtMznDirRepADR_Cat", "#txtLoteDirRepADR_Cat");
    saltoSiguiente("#txtLoteDirRepADR_Cat", "#txtNumDirRepADR_Cat");
    saltoSiguiente("#txtNumDirRepADR_Cat", "#txtPisoDirRepADR_Cat");
    saltoSiguiente("#txtPisoDirRepADR_Cat", "#txtDepartamentoDirRepADR_Cat");
    saltoSiguiente("#txtDepartamentoDirRepADR_Cat", "#btnAceptarDirRepADR_Cat");
//    saltoSiguiente("#txtRefDirRepADR_Cat", "#btnAceptarDirRepADR_Cat");
//    saltoSiguiente("#btnAceptarDirRepADR_Cat", "#btnGuardarDirRepADR_Cat");

    adco("#chkMismaDePredioADR_Cat", false);
    habilitarCamposADR_Cat(false);
    cargaDataListAuto(getListaManzanasMunicipalesADR_Cat(), "#datalistManzanasMuniADR_Cat", "#txtMznDirRepADR_Cat", "#txtLoteDirRepADR_Cat", "8054");

}
