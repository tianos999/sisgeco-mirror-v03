var optionBusquedaSeleccionada = 1;
function inicializar_rec_ASFM(listaProvincias, isCajeroCerrado, isUsuarioEsRecaudador, isUsuarioEsSupervisor, isCajaDiaAnteriorCerrada) {
    crearComponentesASFM();
    asignarEventosASFM(listaProvincias);
    evaluarCierreCajeroASFM_Rec(isCajeroCerrado, isUsuarioEsRecaudador, isUsuarioEsSupervisor, isCajaDiaAnteriorCerrada);
    iniciarASFM_Rec();
}

function iniciarASFM_Rec() {
    $(".tdSuministro_ASFM").hide();
    $("#txtIdProvinciaASFM").focus();
    adcoui("#btnAplicarASFM", false);
}

function crearComponentesASFM() {
    $("#btnBuscarASFM").button();
    $("#btnAplicarASFM").button();
    estilizaBoton("#btnBuscarASFM", BTN.BUSCAR);
    estilizaBoton("#btnAplicarASFM", BTN.GENERAR);
    crearTablaSuministrosASFM();
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarASFMC", null,
            function () {
                aplicarSaldoAFavorMasivoASFM_Rec();
            },
            null, "&#191; DESEA CONTINUAR CON LA APLICACI\xD3N DE SALDO A FAVOR ?");
}

function asignarEventosASFM(listaProvincias) {
    $("#btnBuscarASFM").click(function () {
        var campos = [];
        switch(optionBusquedaSeleccionada){
            case 1:
                campos = [
                    {
                        id: "#txtIdProvinciaASFM",
                        descripcion: "PROVINCIA"
                    },
                    {
                        id: "#txtIdDistritoASFM",
                        descripcion: "DISTRITO"
                    }
                ];
                break;
            case 2:
                campos = [
                    {
                        id: "#txtNumSuministro_ASFM",
                        descripcion: "SUMINISTRO"
                    }
                ];
                break;
        }
        var mensaje = evaluarCamposVacios(campos);
        if ($.trim(mensaje).length !== 0) {
            $("#mensajeASFM").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            buscarSuministrosASFM_Rec();
        }
    });
    saltoSiguiente("#txtIdProvinciaASFM", "#txtIdDistritoASFM");
    saltoSiguiente("#txtIdDistritoASFM", "#btnBuscarASFM");
    saltoSiguiente("#txtNumSuministro_ASFM", "#btnBuscarASFM");
    cargaDataAutoComp(listaProvincias, "#txtIdProvinciaASFM", "#txtDescProvinciaASFM", "#txtIdDistritoASFM",
            function (idProvincia) {
                obtenerDistritos(idProvincia, 0, "#txtIdDistritoASFM", "#txtDescDistritoASFM", "#btnBuscarASFM", null, true);
            }
    );
    $("#btnAplicarASFM").click(function () {
        var lista = $("#tablaSuministrosASFM").getGridParam('data');
        if (lista.length > 0) {
            $("#dialog-ConfirmaGuardarASFMC").dialog("open");
        }
        else {
            setMensaje("#mensajeASFM", "NO EXISTEN SUMINISTROS CON SALDO A FAVOR EN PROVINCIA Y DISTRITO INDICADOS", MSG.FRACASO);
        }
    });
    
    $("#rdoProviDist_ASFM").click(function(){
        $("#mensaje_ASFM").html("<span class='lbinfo'>INGRESE PROVINCIA Y DISTRITO</span>");
        $(".tdSuministro_ASFM").hide();
        $(".tdProvinciaDistrito_ASFM").fadeIn();
        $("#txtIdProvinciaASFM").focus();
        $("#tablaSuministrosASFM").clearGridData();
        optionBusquedaSeleccionada = 1;
    });
    
    $("#rdoSuministro_ASFM").click(function(){
        $("#mensaje_ASFM").html("<span class='lbinfo'>INGRESE N\xDAMERO DE SUMINISTRO</span>");
        $(".tdProvinciaDistrito_ASFM").hide();
        $(".tdSuministro_ASFM").fadeIn();
        $("#txtNumSuministro_ASFM").focus();
        $("#tablaSuministrosASFM").clearGridData();
        optionBusquedaSeleccionada = 2;
    });
}

function buscarSuministrosASFM_Rec() {
    var exito = false;
    ajaxGeneral("obtenerSuministrosSaldoAFavor.htm", {
        idProv: $("#txtIdProvinciaASFM").val(),
        idDist: $("#txtIdDistritoASFM").val(),
        numSuministro: $("#txtNumSuministro_ASFM").val(),
        optionSearch: optionBusquedaSeleccionada
    }, function () {
        setMensaje("#mensajeASFM", "BUSCANDO SUMINISTROS ...", 1);
        adcoui("#btnBuscarASFM", false);
        adcoui("#btnAplicarASFM", false);
        $("#tablaSuministrosASFM").clearGridData();
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajeASFM").html(mensaje);
            var suministros = JSON.parse(datare);
            llenarTablaSuministrosSaldoFavorASFM_Rec(suministros);
            exito = true;
        }, function (mensaje) {
            $("#mensajeASFM").html(mensaje);
        }, function (mensaje) {
            $("#mensajeASFM").html(mensaje);
        });
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajeASFM").html(mensaje);
    }, function () {
        adcoui("#btnBuscarASFM", true);
        adcoui("#btnAplicarASFM", exito);
        if (exito) {
            $("#btnAplicarASFM").focus();
        } else {
            $("#txtIdProvinciaASFM").focus();
        }
    });
}

function llenarTablaSuministrosSaldoFavorASFM_Rec(suministros) {

    for (var i in suministros) {
        suministros[i].tPendiente = suministros[i].tPendiente.toFixed(2);
        suministros[i].tRebajas = suministros[i].tRebajas.toFixed(2);
        suministros[i].saldoFavor = suministros[i].saldoFavor.toFixed(2);
    }
    $("#tablaSuministrosASFM").setDataJQrid(suministros);
    $("#tablaSuministrosASFM").trigger('reloadGrid');
}

function crearTablaSuministrosASFM() {
    var c = ['id','idProvincia', 'Provincia','idDistrito','Distrito','Suministro', 'Nombre Titular', 'T. Pendiente', 'T. Rebajas', 'Saldo a favor'];
    var cn = [
        
        {
            name: 'id',
            index: 'id',
            width: 1,
            align: 'center',
            sortable: false,
            hidden: true
        },
        {
            name: 'idProvincia',
            index: 'idProvincia',
            width: 1,
            align: 'center',
            sortable: false,
            hidden: true
        },
        {
            name: 'descProvincia',
            index: 'descProvincia',
            width: 80,
            align: 'left',
            sortable: true
        },
        {
            name: 'idDistrito',
            index: 'idDistrito',
            width: 1,
            align: 'center',
            sortable: false,
            hidden: true
        },
        {
            name: 'descDistrito',
            index: 'descDistrito',
            width: 80,
            align: 'left',
            sortable: true
        },
        {
            name: 'numInscripcion',
            index: 'numInscripcion',
            width: 80,
            align: 'center',
            sortable: true
        },
        {
            name: 'nombreTitular',
            index: 'nombreTitular',
            width: 380,
            align: 'left',
            sortable: false
        },
        {
            name: 'tPendiente',
            index: 'tPendiente',
            width: 80,
            align: 'right'
        },
        {
            name: 'tRebajas',
            index: 'tRebajas',
            width: 80,
            align: 'right'
        },
        {
            name: 'saldoFavor',
            index: 'saldoFavor',
            width: 80,
            align: 'right'
        }];

    jQuery("#tablaSuministrosASFM").jqGrid({
        colNames: c,
        colModel: cn,
        width: 600,
        caption: 'SUMINISTROS CON SALDO A FAVOR',
        height: 'auto',
        sortname: 'id',
        sortorder: "asc",
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 15, 20],
        viewrecords: true,
        viewGrid: true,
        pager: $("#ptablaSuministrosASFM")
    });
    $("#tablaSuministrosASFM").trigger('reloadGrid');
    $.addBtnImprimir("#tablaSuministrosASFM");
}

function evaluarCierreCajeroASFM_Rec(isCajeroCerrado, isUsuarioEsRecaudador, isUsuarioEsSupervisor, isCajaDiaAnteriorCerrada) {
    var modo = false;
    if (eval(isCajeroCerrado)) {
        $("#mensajeASFM").html("<span class='lbFracaso'>YA SE EFECTU&Oacute; CIERRE DE CAJA</span>");
    } else if (isUsuarioEsRecaudador != "true") {
        $("#mensajeASFM").html("<span class='lbFracaso'>" + isUsuarioEsRecaudador + "</span>");
    } else if (isCajaDiaAnteriorCerrada != "true") {
        $("#mensajeASFM").html("<span class='lbFracaso'>" + isCajaDiaAnteriorCerrada + "</span>");
    } else if (isUsuarioEsSupervisor != "true") {
        $("#mensajeASFM").html("<span class='lbFracaso'>" + isUsuarioEsSupervisor + "</span>");
    } else {
        $("#mensajeASFM").html("<span class='lbinfo'>INGRESE PROVINCIA Y DISTRITO PARA BUSCAR</span>");
        modo = true;
    }
    adcoui("#btnBuscarASFM", modo);
    adco("#txtIdProvinciaASFM", modo);
    adco("#txtIdDistritoASFM", modo);
}

function aplicarSaldoAFavorMasivoASFM_Rec() {
    var exito = false;
    ajaxGeneral("aplicarSaldoAFavorMasivo.htm", {
        listSuministros: JSON.stringify(getSuministrosAplicarSaldoAFavorASFM_Rec())
    },
    function () {
        $("#btnAplicarASFM").blur();
        setMensaje("#mensajeASFM", "REALIZANDO APLICACI\xD3N DE SALDO A FAVOR. ESPERE POR FAVOR...", MSG.INFO);
        adcoui("#btnAplicarASFM", false);
        adcoui("#btnBuscarASFM", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    setMensaje("#mensajeASFM", mensaje, MSG.INFO2);
                    exito = true;
                }, function (mensaje) {
            setMensaje("#mensajeASFM", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajeASFM", mensaje, MSG.EXCEPTION);
        });
    }, function () {
    }, function () {
        adcoui("#btnBuscarASFM", true);
        adcoui("#btnAplicarASFM", !exito);
    });
}

function getSuministrosAplicarSaldoAFavorASFM_Rec() {
    var suministros = $("#tablaSuministrosASFM").getGridParam('data');
    var lista = [];
    for (var i in suministros) {
        lista.push(suministros[i].numInscripcion);
    }
    return lista;
}