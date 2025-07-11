var tablaSuministrosPC_Med = "#listSuministroPC_Med";
function inicializar_Med_RegPresionContinuidad(listaTipoZonaPresionContinuidad, listaMes, listaAnio, usuarioProvinciaSes, usuarioProvincia, usuarioDistrito) {
    crearComponentesPC_MED(listaTipoZonaPresionContinuidad, listaMes, listaAnio);
    asignarEventosPC_MED();

    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: usuarioProvinciaSes,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaPC_MED",
        descCompProvincia: "#txtDescProvinciaPC_MED",
        idCompDistrito: "#txtIdDistritoPC_MED",
        descCompDistrito: "#txtDescDistritoPC_MED",
        idCompSiguiente: "#btnSiguientePC_MED",
        clickIguales: true
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);

}

function crearComponentesPC_MED(listaTipoZonaPresionContinuidad, listaMes, listaAnio) {
    $("#btnBuscarPC_MED").button();
    $("#btnRegistrarPC_MED").button();
    $("#btnImprimirPC_MED").button();
    $("#btnNuevoPC_MED").button();
    estilizaBoton("#btnBuscarPC_MED", BTN.BUSCAR);
    estilizaBoton("#btnRegistrarPC_MED", BTN.GUARDAR);
    estilizaBoton("#btnImprimirPC_MED", BTN.IMPRIMIR);
    estilizaBoton("#btnNuevoPC_MED", BTN.NUEVO);
    saltoSiguiente("#txtIdDistritoPC_MED", "#txtNumTipoZonaPC_MED", 'num');
    saltoSiguiente("#txtNumTipoZonaPC_MED", "#btnBuscarPC_MED", 'num');
    crearDialogMensajeConfirmacion("#dialog-NuevoPC_MED", null,
            function () {
                limpiarCamposPC();
            },
            null, '\u00BFDESEA REALIZAR UN NUEVO REGISTRO DE PRESI&Oacute;N Y CONTINUIDAD?', 250, 150);
    crearDialogMensajeConfirmacion("#dialog-guardarPC_MED", null,
            function () {
                registrarPresionContinuidad();
            }, null, "&#191; DESEA GUARDAR EL REGISTRO DE PRESI&Oacute;N Y CONTINUIDAD?");
    $("#txtFechaLecturaPC_MED").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {

        }
    });
    $("#txtHoraLecturaPC_MED").mask("Hn:Nn xy");
    cargaDataAutoComp(listaTipoZonaPresionContinuidad, "#txtNumTipoZonaPC_MED", "#txtDescZonaPC_MED", "#txtNumTipoZonaPC_MED", null, null, "20001");
    crearTablaSuministrosPC_Med();
}


function crearTablaSuministrosPC_Med() {
    var c = ['suministro', 'titular', 'ubicacion del predio', 'categoria'];
    var cm = [
        {name: 'suministro', index: 'suministro', width: 100, align: 'center', sortable: false, key: true},
        {name: 'titular', index: 'titular', width: 150, align: 'center', sortable: false, key: true},
        {name: 'ubicacion_predio', index: 'ubicacion_predio', width: 150, align: 'center', sortable: false},
        {name: 'categoria', index: 'categoria', width: 100, align: 'center', sortable: false}
    ];
    var data = [];
    var lastSel;
    jQuery(tablaSuministrosPC_Med).jqGrid({
        data: data,
        datatype: "local",
        url: "clientArray",
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        height: '150px',
        width: 520,
        rowNum: 100000,
        //        rownumbers: true,
        colNames: c,
        scrollrows: true,
        colModel: cm,
        pager: "#pListSuministroPC_Med",
        viewrecords: true,
        sortname: 'periodoFact',
        sortorder: 'desc',
        caption: "LISTADO DE SUMINISTROS",
        onSelectRow: function (id) {
            console.log("..."+id);
            $("#txtNumSuministroPC_MED").val($(tablaSuministrosPC_Med).getCell(id,0));
            $("#txtUbicacionPredioPC_MED").val($(tablaSuministrosPC_Med).getCell(id,2));
            $("#txtCategoriaSuministroPC_MED").val($(tablaSuministrosPC_Med).getCell(id,3));
            $("#txtTitularSuministroPC_MED").val($(tablaSuministrosPC_Med).getCell(id,1));
            adcoui("#btnRegistrarPC_MED", true);
        },
        groupingView: {
            groupField: ['numAuto']
        },
        shrinkToFit: false,
        pgbuttons: false,
        forceFit: false,
        pgtext: null
    });
    $(tablaSuministrosPC_Med + " .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative",
        "margin": "0em",
        padding: "0",
        "overflow-x": "hidden",
        "overflow-y": "visible",
        "text-align": "left"
    });
    $(tablaSuministrosPC_Med).setSelection(9, false);
    $(tablaSuministrosPC_Med).resetSelection(9);
    $.addBtnImprimir(tablaSuministrosPC_Med);
    $("#gbox_listRR_Mac").addClass("centro");
}

function traerSuministrosPorZonaCmr() {
    ajaxGeneral("buscarSuministroPresionContinuidad.htm",
            {
                idProvincia: $("#txtIdProvinciaPC_MED").val(),
                idDistrito: $("#txtIdDistritoPC_MED").val(),
                idZonaCmr: $("#txtNumTipoZonaPC_MED").val()
            }, function () {
        //  limpiarCamposPC();
        setMensaje("#mensaPC_MED", "BUSCANDO SUMINISTROS...", MSG.INFO);
        adcoui("#btnBuscarPC_MED", false);
        adcoui("#btnNuevoPC_MED", false);
        // adcoui("#btnRegistrarPC_MED",false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            var datos = JSON.parse(data);
                 adcoui("#btnNuevoPC_MED", true);
                 adcoui("#btnImprimirPC_MED", false);
                 adco("#txtNumTipoZonaPC_MED", false);
                 $(tablaSuministrosPC_Med).setDataJQrid(datos);
            setMensaje("#mensaPC_MED", msg, MSG.INFO2);
        }, function (msg) {
            console.log('1');
            setMensaje("#mensaPC_MED", msg, MSG.FRACASO);
            adcoui("#btnBuscarPC_MED", true);
            adcoui("#btnNuevoPC_MED", true);
            adcoui("#btnRegistrarPC_MED", false);
        }, function (msg) {
            console.log('2');
            setMensaje("#mensaPC_MED", msg, MSG.EXCEPTION);
            adcoui("#btnRegistrarPC_MED", false);
        });
    }, function () {
    }, function () {
        adcoui("#btnNuevoPC_MED", true);
    });

}


function registrarPresionContinuidad() {
    ajaxGeneral("registrarPresionContinuidad.htm", {
        numInscripcion: $("#txtNumSuministroPC_MED").val(),
        numTipoZonaPC: $('#txtNumTipoZonaPC_MED').val(),
        continuidad: $('#txtContinuidadPC_MED').val(),
        presion: $('#txtPresionMcaPC_MED').val(),
        horaLectura: $("#txtHoraLecturaPC_MED").val(),
        fechaLectura: $("#txtFechaLecturaPC_MED").val()
    }, function () {
        adcoui("#btnRegistrarPC_MED", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (msg, datat) {
                    $("#txtHidIdInformeOpe").val(datat);
                    $("#mensaPC_MED").html(msg);
                }, function (msg) {
            $("#mensaPC_MED").html(msg);
            adcoui("#btnRegistrarPC_MED", true);
        }, function (msg) {
            $("#mensaPC_MED").html(msg);
            adcoui("#btnRegistrarPC_MED", true);
        });
    }, function () {
        adcoui("#btnRegistrarPC_MED", true);
    }, function () {}, false);
}

function asignarEventosPC_MED() {
    $("#btnNuevoPC_MED").click(function () {
        $("#dialog-NuevoPC_MED").dialog('open');
    });
    $("#btnBuscarPC_MED").click(function () {
        //verificarCamposBuscarPC_MED();
        traerSuministrosPorZonaCmr();
    });
    $("#btnRegistrarPC_MED").click(function () {
        var prueba = [
            {
                id: "#txtNumTipoZonaPC_MED",
                descripcion: "TIPO_ZONA"
            },
            {
                id: "#txtContinuidadPC_MED",
                descripcion: "CONTINUIDAD"
            }, {
                id: "#txtPresionMcaPC_MED",
                descripcion: "PRESION_MCA"
            }, {
                id: "#txtHoraLecturaPC_MED",
                descripcion: "HORA_LECTURA"
            }, {
                id: "#txtFechaLecturaPC_MED",
                descripcion: "FECHA_LECTURA"
            }
        ];
        var mensaje = evaluarCamposVacios(prueba)
        if ($.trim(mensaje).length != 0) {
            $("#mensaPC_MED").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            $("#dialog-guardarPC_MED").dialog("open");
        }
    });

}

function verificarCamposBuscarPC_MED() {
    var prueba = [
        {
            id: "#txtNumInscripcionPC_MED",
            descripcion: "N&uacute;mero_de_inscripcion"
        }
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if ($.trim(mensaje).length !== 0) {
        setMensaje("#mensaPC_MED", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
    } else {
        var numInscripcion = $("#txtNumInscripcionPC_MED").val();
        buscarDatosSuministroPresionContinuidad(numInscripcion);
    }
}

function buscarDatosSuministroPresionContinuidad(numInscripcion) {
    ajaxGeneral("buscarSuministroPresionContinuidad.htm",
            {
                numInscripcion: numInscripcion
            }, function () {
        //  limpiarCamposPC();
        setMensaje("#mensaPC_MED", "BUSCANDO SUMINISTRO...", MSG.INFO);
        adcoui("#btnBuscarPC_MED", false);
        adcoui("#btnNuevoPC_MED", false);
        // adcoui("#btnRegistrarPC_MED",false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            var datos = JSON.parse(data);
            console.log(datos.numInscripcion);
            $("#txtNumSuministroPC_MED").val(datos.numInscripcion);
            $("#txtUbicacionPredioPC_MED").val(datos.direccionSuministro);
            $("#txtCategoriaSuministroPC_MED").val(datos.categoriaSuministro);
            $("#txtTitularSuministroPC_MED").val(datos.titular);
            setMensaje("#mensaPC_MED", msg, MSG.INFO2);
            adcoui("#btnRegistrarPC_MED", true);
            adcoui("#btnNuevoPC_MED", true);
            adcoui("#btnImprimirPC_MED", false);
        }, function (msg) {
            setMensaje("#mensaPC_MED", msg, MSG.FRACASO);
            adcoui("#btnBuscarPC_MED", true);
            adcoui("#btnNuevoPC_MED", true);
            adcoui("#btnRegistrarPC_MED", false);
        }, function (msg) {
            setMensaje("#mensaPC_MED", msg, MSG.EXCEPTION);
            adcoui("#btnImprimirPC_MED", true);
            adcoui("#btnRegistrarPC_MED", false);
        });
    }, function () {
    }, function () {
        adcoui("#btnNuevoPC_MED", true);
    });
}

function limpiarCamposPC() {
    $(".txtLabelPC_MED").val("");   
    adcoui("#btnRegistrarPC_MED", false);
    adcoui("#btnBuscarPC_MED", true);
    adco("#txtNumTipoZonaPC_MED", true);
    $("#mensaPC_MED").html("<span class='lbinfo'> SELECCIONE PROVINCIA, DISTRITO Y ZONA </span>");
    $(tablaSuministrosPC_Med).clearGridData();
    $(tablaSuministrosPC_Med).trigger('reloadGrid');
}

