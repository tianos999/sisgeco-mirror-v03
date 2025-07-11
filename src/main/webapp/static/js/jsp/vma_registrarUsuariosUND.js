var generalListaProvinciasRU_VMA;
var generalUsuarioProvinciaRU_VMA;
var generalUsuarioDistritoRU_VMA;


function inicializar_vma_RegistrarUsuarioUND(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, listaCIIU) {
    crearComponentesRU_VMA(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, listaCIIU);
    asignarEventosRU_VMA();
    iniciarRU_VMA();
}

function crearComponentesRU_VMA(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, listaCIIU) {
    generalListaProvinciasRU_VMA = listaProvinciasGenCarg;
    generalUsuarioProvinciaRU_VMA = usuarioProvincia;
    generalUsuarioDistritoRU_VMA = usuarioDistrito;

    $("#btn_BuscarGeneralRU_VMA").button();
    $("#btn_BuscarPorSuministroRU_VMA").button();
    $("#btnRegistrarUsuariosUndRU_VMA").button();
    $("#btnNuevoRU_VMA").button();
    estilizaBoton("#btn_BuscarGeneralRU_VMA", BTN.BUSCAR);
    estilizaBoton("#btnRegistrarUsuariosUndRU_VMA", BTN.GUARDAR);
    estilizaBoton("#btnNuevoRU_VMA", BTN.NUEVO);
    saltoSiguiente("#txtIdProvinciaRU_VMA", "#txtIdDistritoRU_VMA");
    saltoSiguiente("#txtIdDistritoRU_VMA", "#txtIdCIIURU_VMA");
    saltoSiguiente("#txtIdCIIURU_VMA", "#btn_BuscarGeneralRU_VMA");
    saltoSiguiente("#txtNumInscripcionRU_VMA", "#btn_BuscarGeneralRU_VMA");
    carga_Prov_Dist_Sec_BuscaRU_VMA();
    listaCIIU.push({
        id: "-1",
        descripcion: "TODOS"
    });
    listaCIIU.sort(sortById);
    cargaDataAutoComp(listaCIIU, "#txtIdCIIURU_VMA", "#txtDescCIIURU_VMA", "#txtMinConsPromRU_VMA", null, 3, null, function () {
        obtenerCIUU("#txtIdCIIURU_VMA", "#txtDescCIIURU_VMA", "#txtMinConsPromRU_VMA");
    });

    $("#rbtRadioParametrosRU_VMA").click(function () {
        if ($("#rbtRadioParametrosRU_VMA").is(":checked")) {
            $('#divTipoBusquedaGeneralRU_VMA').fadeIn();
            $('#divTipoBusquedaSuministroRU_VMA').hide();
            $('#txtIdProvinciaRU_VMA').focus();
            $("#txtNumInscripcionRU_VMA").val("");
            setMensaje("#mensajeRU_VMA", "INGRESE PAR\xC1METROS DE B\xDASQUEDA", 1);

        }
    });
    $("#rbtRadioSuministroRU_VMA").click(function () {
        if ($("#rbtRadioSuministroRU_VMA").is(":checked")) {
            mdch('#chkIndependizacionISSF_mac', false);
            $('#divTipoBusquedaGeneralRU_VMA').hide();
            $('#divTipoBusquedaSuministroRU_VMA').fadeIn();
            $('#txtNumInscripcionRU_VMA').focus();
            $(".txtBusquedadGeneral").val("");
            setMensaje("#mensajeRU_VMA", "INGRESE N\xDAMERO DE INSCRIPCI\xD3N", 1);
        }
    });
    $("#btnNuevoRU_VMA").click(function () {
        limpiarCamposRegistroUsuariosUnd();
    });
    crearTablaUsuariosRU_VMA();
    $("#txtFechaNotificacionRU_VMA").datepicker({
        firstDay: 1
    });
    crearDialogMensajeConfirmacion("#dialog-ConfirmarRegistrarUsuarioUndRU_VMA", null, function () {
        registrarUsuarioUndRU_VMA();
    }, null, "&#191;DESEA REGISTRAR LOS USUARIOS UND&#63;");
}

function iniciarRU_VMA() {
    adcoui("#btnNotificarPotencialesRU_VMA", false);
    $("#txtIdProvinciaRU_VMA").focus();
    $('#divTipoBusquedaSuministroRU_VMA').hide();
    $('#divTiponNotificarSuministroRU_VMA').hide();
}

function crearTablaUsuariosRU_VMA() {
    var lastSel;
    var data = [];
    var c = ['idCorrUsuarioPotencial', 'idCorrUsuarioPotencialInspeccionado', 'suministro', 'titular', 'direccion', 'codCiiu', 'CIIU', 'Sel'];
    var cm = [
        {name: 'idCorrUsuarioPotencial', index: 'idCorrUsuarioPotencial', width: 1, align: 'center', key: true, hidden: true},
        {name: 'idCorrUsuarioPotencialInspeccionado', index: 'idCorrUsuarioPotencialInspeccionado', width: 1, align: 'center', sortable: false, hidden: true},
        {name: 'numInscripcion', index: 'numInscripcion', width: 1, align: 'center', sortable: false/*, classes: 'btnTr'*/},
        {name: 'titularSuministro', index: 'titularSuministro', width: 2, align: 'center', sortable: false},
        {name: 'direccionTitular', index: 'direccionTitular', width: 2, align: 'left', sortable: false},
        {name: 'codCiiu', index: 'codCiiu', width: 2, align: 'center', sortable: false, hidden: true},
        {name: 'descripcionCiiu', index: 'descripcionCiiu', width: 2, align: 'left', sortable: false},
        {name: 'sel', index: 'sel', width: 1, align: 'center', sortable: false, editable: true,
            edittype: "checkbox",
            editoptions: {
                value: "SI:NO",
                dataEvents: [
                    dataEventsChkJqgrid('#tblRegistrarUsuariosUndRU_VMA', {
                        'idCorrUsuarioPotencial': '0',
                        'idCorrUsuarioPotencialInspeccionado': '',
                        'numInscripcion': '',
                        'titularSuministro': '',
                        'direccionTitular': '',
                        'idDistrito': '',
                        'actividad': '',
                        'fechaInspeccion': '',
                        'sel': ''
                    }), function () {
                        console.log('...');
                    }
                ]
            }
        }
    ];
    $('#tblRegistrarUsuariosUndRU_VMA').jqGrid({
        data: data,
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        height: 'auto',
        width: 700,
        rowNum: 25,
        rowList: [25, 50, 100],
        colNames: c,
        colModel: cm,
        onSelectRow: function (id) {
            if (id && id !== lastSel) {
                $("#tblRegistrarUsuariosUndRU_VMA").saveRow(lastSel, true, 'clientArray');
                $("#tblRegistrarUsuariosUndRU_VMA").editRow(id, true);
            }
            lastSel = id;
        },
        pager: "#pTbRegistrarUsuariosUndRU_VMA",
        viewrecords: true,
        hidegrid: false,
        caption: "REGISTRO DE USUARIOS UND",
        sortname: 'titularSuministro'
    });
    $.addBtnImprimir("#tblRegistrarUsuariosUndRU_VMA");
}

function cargarDataGridRU_VMA(data) {
    for (var i in data) {
        // data[i].id=data[i].idCorrUsuarioPotencial;
        data[i].sel = "NO";
    }
    $("#tblRegistrarUsuariosUndRU_VMA").clearGridData();
    $("#tblRegistrarUsuariosUndRU_VMA").setDataJQrid(data);
    $("#tblRegistrarUsuariosUndRU_VMA").trigger('reloadGrid');
}

function asignarEventosRU_VMA() {
    $("#btn_BuscarGeneralRU_VMA").click(function () {
        /*if (!reiniciaBusquedaMRU_VMA) {*/
        var compBusquedaGeneralRU_VMA = [
            {
                id: "#txtIdProvinciaRU_VMA",
                descripcion: "ID_PROVINCIA"
            },
            {
                id: "#txtIdDistritoRU_VMA",
                descripcion: "ID_DISTRITO"
            },
            {
                id: "#txtIdCIIURU_VMA",
                descripcion: "COD_CIIU"
            }
        ];
        var mensaje = evaluarCamposVacios(compBusquedaGeneralRU_VMA);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeRU_VMA").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            busquedaGeneralRU_VMA();
        }
    });
    $("#btn_BuscarPorSuministroRU_VMA").click(function () {
        /*if (!reiniciaBusquedaMRU_VMA) {*/
        var compBusquedaBySuministroRU_VMA = [
            {
                id: "#txtNumInscripcionRU_VMA",
                descripcion: "NUM_INSCRIPCION"
            }
        ];
        var mensaje = evaluarCamposVacios(compBusquedaBySuministroRU_VMA);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeRU_VMA").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            busquedaGeneralRU_VMA();
        }
    });
    $("#btnCancelarPotencialesRU_VMA").click(function () {
        $("#mensajeRU_VMA").html("");
        $(".txtNotificar").val("");
        $('#divTiponNotificarSuministroRU_VMA').hide();
    });
    $("#btnRegistrarUsuariosUndRU_VMA").click(function () {
        var datos = $("#tblRegistrarUsuariosUndRU_VMA").getGridParam('data');
        var contador = 0;
        for (var i in datos) {
            if (datos[i].sel === "SI") {
                contador++;
            }
        }
        if (contador > 0) {
            $("#dialog-ConfirmarRegistrarUsuarioUndRU_VMA").dialog("open");
        } else {
            $("#mensajeRU_VMA").html("<span class='lbinfo'>Usted no ha seleccionado ningun usuario para registrar...</span>");
        }
    });
}

function registrarUsuarioUndRU_VMA() {
    var usuariosSeleccionados = [];
    var data = new Object();
    var datos = $("#tblRegistrarUsuariosUndRU_VMA").getGridParam('data');
    for (var i in datos) {
        if (datos[i].sel === "SI") {
            var miObjetoRecibo = {};
            miObjetoRecibo.idCorrUsuarioPotencial = datos[i].idCorrUsuarioPotencial;
            miObjetoRecibo.idCorrUsuarioPotencialInspeccionado = datos[i].idCorrUsuarioPotencialInspeccionado;
            miObjetoRecibo.numInscripcion = datos[i].numInscripcion;
            miObjetoRecibo.titularSuministro = datos[i].titularSuministro;
            miObjetoRecibo.direccionPredio = datos[i].direccionTitular;
            miObjetoRecibo.idCorrUsuarioPotencialInspeccionado = datos[i].idCorrUsuarioPotencialInspeccionado;
            miObjetoRecibo.codCiiu = datos[i].codCiiu;
            miObjetoRecibo.descripcionCiiu = datos[i].descripcionCiiu;
            usuariosSeleccionados.push(miObjetoRecibo);
        }
    }
    data.usuariosSeleccionados = JSON.stringify(usuariosSeleccionados);
    ajaxGeneral("registrarUsuarioPotencialRegistradoVMA.htm", data, function () {
        $("#mensajeRU_VMA").html("<span class='lbinfo'>REGISTRAR USUARIOS UND...</span>");
        $("#btnNotificarPotencialesRU_VMA").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#mensajeRU_VMA").html(msg);
            $("#btnRegistrarUsuariosUndRU_VMA").button("option", "disabled", true);
            gotoHead();
        }, function (msg) {
            $("#mensajeRU_VMA").html(msg);
            $("#mensajeRU_VMA").button("option", "disabled", false);
            $("#btnRegistrarUsuariosUndRU_VMA").button("option", "disabled", false);
            // gotoHead();
        }, function (msg) {
            $("#mensajeRU_VMA").html(msg);
            //gotoHead()
        });
    }, function () {}, function () {});
}

function carga_Prov_Dist_Sec_BuscaRU_VMA() {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: generalListaProvinciasRU_VMA,
        usuarioProvincia: generalUsuarioProvinciaRU_VMA,
        usuarioDistrito: generalUsuarioDistritoRU_VMA,
        idCompProvincia: "#txtIdProvinciaRU_VMA",
        descCompProvincia: "#txtDescProvinciaRU_VMA",
        idCompDistrito: "#txtIdDistritoRU_VMA",
        descCompDistrito: "#txtDescDistritoRU_VMA",
        idCompSiguiente: "#txtIdCategoriaRU_VMA",
        booTodos: true,
        funcionDistrito: funcionDistritoAutoCompMed_DCA
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionDistritoAutoCompMed_DCA(idProvincia) {
    /*return function (idDistrito) {
     obtenerSectorComercial(idProvincia, idDistrito, "#txtIdCIIURU_VMA", "#txtDescCIIURU_VMA", "#btn_BuscarRU_VMA", null, false, false);
     obtenerCiclos(idProvincia, idDistrito, "#txtIdCategoriaRU_VMA", "#txtDescCategoriaRU_VMA", "#txtIdCIIURU_VMA", null, false, false);
     };*/
}

function busquedaGeneralRU_VMA() {
    var exito = false;
    var data = {
        tipoBusqueda: $("input:radio[name=miRadioTipoBusquedaRU_VMA]:checked").val(),
        numInscripcion: $("#txtNumInscripcionRU_VMA").val(),
        idProvincia: $("#txtIdProvinciaRU_VMA").val(),
        idDistrito: $("#txtIdDistritoRU_VMA").val(),
        idEstadoUsuarioPotencial: $("#txtIdEstadoUsuarioPotecialRU_VMA").val(),
        idCategoria: $("#txtIdCategoriaRU_VMA").val(),
        codCiiu: $("#txtIdCIIURU_VMA").val()
    };
    ajaxGeneral("buscarUsuariosPotencialesVMAInspeccionadosParaRegistroUnd.htm", data, function () {
        $("#btn_BuscarGeneralRU_VMA").button('option', 'disabled', true);
        $("#btn_BuscarPorSuministroRU_VMA").button('option', 'disabled', true);
        setMensaje("#mensajeRU_VMA", "BUSCANDO USUARIOS POTENCIALES UND, ESPERE POR FAVOR...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            exito = true;
            cargarDataGridRU_VMA(JSON.parse(data));
            console.log(JSON.parse(data));
            $("#mensajeRU_VMA").html(msg);
        }, function (msg, data) {
            $("#mensajeRU_VMA").html(msg);
        }, function (msg) {
            $("#mensajeRU_VMA").html(msg);
        });
    }, null, function () {
        $("#btn_BuscarGeneralRU_VMA").button('option', 'disabled', false);
        $("#btn_BuscarPorSuministroRU_VMA").button('option', 'disabled', false);
        adcoui("#btnNotificarPotencialesRU_VMA", exito);
    });
}

function limpiarCamposRegistroUsuariosUnd() {
    $("#tblRegistrarUsuariosUndRU_VMA").clearGridData();
    $("#txtIdProvinciaRU_VMA").val("");
    $("#txtDescProvinciaRU_VMA").val("");
    $("#txtIdDistritoRU_VMA").val("");
    $("#txtDescDistritoRU_VMA").val("");
    $("#txtIdCIIURU_VMA").val("");
    $("#txtDescCIIURU_VMA").val("");
    $("#mensajeRU_VMA").html("");
}

