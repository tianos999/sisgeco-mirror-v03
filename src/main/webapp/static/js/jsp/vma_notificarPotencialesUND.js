var generalListaProvinciasNPU_VMA;
var generalUsuarioProvinciaNPU_VMA;
var generalUsuarioDistritoNPU_VMA;


function inicializar_vma_notificarPotencialesUND(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, listaCategorias, listaCIIU, listaEstadoUsuariosPotencialesUND) {
    crearComponentesNPU_VMA(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, listaCategorias, listaCIIU, listaEstadoUsuariosPotencialesUND);
    asignarEventosNPU_VMA();
    iniciarNPU_VMA();
}

function crearComponentesNPU_VMA(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, listaCategorias, listaCIIU, listaEstadoUsuariosPotencialesUND) {
    generalListaProvinciasNPU_VMA = listaProvinciasGenCarg;
    generalUsuarioProvinciaNPU_VMA = usuarioProvincia;
    generalUsuarioDistritoNPU_VMA = usuarioDistrito;

    $("#btn_BuscarGeneralNPU_VMA").button();
    $("#btn_BuscarPorSuministroNPU_VMA").button();
    $("#btnNotificarPotencialesNPU_VMA").button();
    $("#btnCancelarPotencialesNPU_VMA").button();
    estilizaBoton("#btn_BuscarGeneralNPU_VMA", BTN.BUSCAR);
    estilizaBoton("#btnNotificarPotencialesNPU_VMA", BTN.GUARDAR);
    estilizaBoton("#btnCancelarPotencialesNPU_VMA", BTN.CANCELAR);
    saltoSiguiente("#txtIdDistritoNPU_VMA", "#txtIdCategoriaNPU_VMA");
    saltoSiguiente("#txtIdCategoriaNPU_VMA", "#txtIdEstadoConDesNPU_VMA");
    saltoSiguiente("#txtIdEstadoConDesNPU_VMA", "#txtIdCIIUNPU_VMA");
    saltoSiguiente("#txtIdCIIUNPU_VMA", "#txtMinConsPromNPU_VMA");
    saltoSiguiente("#txtMinConsPromNPU_VMA", "#txtMaxConsPromNPU_VMA");
    saltoSiguiente("#txtMaxConsPromNPU_VMA", "#btn_BuscarGeneralNPU_VMA");
    saltoSiguiente("#txtNumInscripcionNPU_VMA", "#btn_BuscarPorSuministroNPU_VMA");
    carga_Prov_Dist_Sec_BuscaNPU_VMA();
    listaCategorias.push({
        id: "-1",
        descripcion: "TODAS"
    });
    listaCategorias.sort(sortById);
    cargaDataAutoComp(listaCategorias, "#txtIdCategoriaNPU_VMA", "#txtDescCategoriaNPU_VMA", "#txtIdEstadoConDesNPU_VMA", null, null, null, function () {
        obtenerCategorias("#txtIdCategoriaNPU_VMA", "#txtDescCategoriaNPU_VMA", "#txtIdEstadoConDesNPU_VMA", null, false);
    });
    listaCIIU.push({
        id: "-1",
        descripcion: "TODOS"
    });
    listaCIIU.sort(sortById);
    cargaDataAutoComp(listaCIIU, "#txtIdCIIUNPU_VMA", "#txtDescCIIUNPU_VMA", "#txtMinConsPromNPU_VMA", null, 3, null, function () {
        obtenerCIUU("#txtIdCIIUNPU_VMA", "#txtDescCIIUNPU_VMA", "#txtMinConsPromNPU_VMA");
    });
    listaEstadoUsuariosPotencialesUND.push({
        id: "-1",
        descripcion: "TODOS"
    });
    listaEstadoUsuariosPotencialesUND.sort(sortById);
    cargaDataAutoComp(listaEstadoUsuariosPotencialesUND, "#txtIdEstadoUsuarioPotecialNPU_VMA", "#txtdescEstadoUsuarioPotecialNPU_VMA", "#txtIdCIIUNPU_VMA", null, null, "9114");

    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarPotencialesUNDNPU_VMA", null, function () {
        notificarUsuarioPotenciaNPU_VMA();
    }, null, "SE GUARDARAN POTENCIALES UND");

    $("#rbtRadioParametrosNPU_VMA").click(function () {
        if ($("#rbtRadioParametrosNPU_VMA").is(":checked")) {
            $('#divTipoBusquedaGeneralNPU_VMA').fadeIn();
            $('#divTipoBusquedaSuministroNPU_VMA').hide();
            $('#txtIdProvinciaNPU_VMA').focus();
            $("#txtNumInscripcionNPU_VMA").val("");
            setMensaje("#mensajeNPU_VMA", "INGRESE PAR\xC1METROS DE B\xDASQUEDA", 1);

        }
    });
    $("#rbtRadioSuministroNPU_VMA").click(function () {
        if ($("#rbtRadioSuministroNPU_VMA").is(":checked")) {
            mdch('#chkIndependizacionISSF_mac', false);
            $('#divTipoBusquedaGeneralNPU_VMA').hide();
            $('#divTipoBusquedaSuministroNPU_VMA').fadeIn();
            $('#txtNumInscripcionNPU_VMA').focus();
            $(".txtBusquedadGeneral").val("");
            setMensaje("#mensajeNPU_VMA", "INGRESE N\xDAMERO DE INSCRIPCI\xD3N", 1);
        }
    });
    crearTablaUsuariosNotificarPotencialesNPU_VMA();
    $("#txtFechaNotificacionNPU_VMA").datepicker({
        firstDay: 1
    });
    crearDialogMensajeConfirmacion("#dialog-ConfirmaNotificarPotencialesNPU_VMA", null, function () {
        notificarUsuarioPotenciaNPU_VMA();
    }, null, "&#191;DESEA NOTIFICAR EL USUARIO?");
}

function iniciarNPU_VMA() {
    adcoui("#btnNotificarPotencialesNPU_VMA", false);
    $("#txtIdProvinciaNPU_VMA").focus();
    $('#divTipoBusquedaSuministroNPU_VMA').hide();
    $('#divTiponNotificarSuministroNPU_VMA').hide();
}

function crearTablaUsuariosNotificarPotencialesNPU_VMA() {
    var lastSel;
    var data = [];
    var c = ['id', 'suministro', 'sumi', 'titular', 'direccion', 'ciuu', 'idEstadoUsuarioPotencial', 'estado', 'fecha notificado'];
    var cm = [
        {name: 'idCorrUsuarioPotencial', index: 'idCorrUsuarioPotencial', width: 1, align: 'center', sortable: false},
        {name: 'numInscripcion', index: 'numInscripcion', width: 1, align: 'center', sortable: false/*, classes: 'btnTr'*/},
        {name: 'sumi', index: 'sumi', width: 1, align: 'center', sortable: false, hidden: true/*, classes: 'btnTr'*/},
        {name: 'titularSuministro', index: 'titularSuministro', width: 2, align: 'center', sortable: false},
        {name: 'direccionTitularSuministro', index: 'direccionTitularSuministro', width: 2, align: 'left', sortable: false},
        {name: 'ciuu', index: 'ciuu', width: 2, align: 'left', sortable: false},
        {name: 'idEstadoUsuarioPotencial', index: 'idEstadoUsuarioPotencial', width: 1, align: 'left', sortable: false, hidden: true},
        {name: 'descEstadoUsuarioPotencial', index: 'descEstadoUsuarioPotencial', width: 1, align: 'center', sortable: false},
        {name: 'fechaNotificacion', index: 'fechaNotificacion', width: 1, align: 'center', sortable: false/*, classes: 'btnTr'*/}

    ];
    $('#tblUsuariosNotificarPotencialesNPU_VMA').jqGrid({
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
                //   $("#tblUsuariosNotificarPotencialesNPU_VMA").saveRow(lastSel, true, 'clientArray');
                //   $("#tblUsuariosNotificarPotencialesNPU_VMA").editRow(id, true);
            }

            lastSel = id;
        },
        pager: "#pTblUsuariosNotificarPotencialesNPU_VMA",
        viewrecords: true,
        hidegrid: false,
        caption: "USUARIOS POTENCIALES A NOTIFICAR",
        sortname: 'descEstadoUsuarioPotencial',
        sortorder: 'desc'
    });
    $.addBtnImprimir("#tblUsuariosNotificarPotencialesNPU_VMA");
}

function cargarDataGridNPU_VMA(data) {
    var con = 1;
    for (var i in data) {
        data[i].id = con++; // para que se gaurdar cambios hechos en celdas editadas debe haber un id diferente al del multiselect
        data[i].sumi = data[i].numInscripcion;
        data[i].numInscripcion = "<input type=\u0027button\u0027 id=\u0027btnNumSuministro" + i + "\u0027 class=\u0027btnTr\u0027 " + "onclick=\u0027obtenerDatosParaNotificar(" + data[i].numInscripcion + ")\u0027 " + "value=\u0027" + data[i].numInscripcion + "\u0027>";
    }
    $("#tblUsuariosNotificarPotencialesNPU_VMA").clearGridData();
    $("#tblUsuariosNotificarPotencialesNPU_VMA").setDataJQrid(data);
    $("#tblUsuariosNotificarPotencialesNPU_VMA").trigger('reloadGrid');
}

function obtenerDatosParaNotificar(numInscripcion) {
    $(".txtNotificar").val("");
    var datos = $("#tblUsuariosNotificarPotencialesNPU_VMA").getRowData();
    for (var i in datos) {
        if (datos[i].sumi == numInscripcion) {
            if (datos[i].idEstadoUsuarioPotencial == "1") {
                $("#txtSuministroNPU_VMA").text(numInscripcion);
                $("#txtTitularNPU_VMA").text(datos[i].titularSuministro);
                $("#txtIdCorrUsuarioPotencialNPU_VMA").val(datos[i].idCorrUsuarioPotencial);
                $('#divTiponNotificarSuministroNPU_VMA').show();
                setMensaje("#mensajeNPU_VMA", "", 1);
                setMensaje("#mensajeNotificadoNPU_VMA", "INGRESE DATOS A NOTIFICAR", 1);
                gotoElement("#txtNotificadoNPU_VMA");
                break;
            } else {
                $('#divTiponNotificarSuministroNPU_VMA').hide();
                $("#mensajeNPU_VMA").html("<span class='lbFracaso'>" + "EL SUMINISTRO " + datos[i].sumi + " YA HA SIDO " + datos[i].descEstadoUsuarioPotencial + "</span>");
                $('#divTiponNotificarSuministroNPU_VMA').hide();
            }
        }
    }
}
function asignarEventosNPU_VMA() {
    $("#btn_BuscarGeneralNPU_VMA").click(function () {
        /*if (!reiniciaBusquedaMNPU_VMA) {*/
        $('#divTiponNotificarSuministroNPU_VMA').hide();
        $("#tblUsuariosNotificarPotencialesNPU_VMA").clearGridData();
        var compBusquedaGeneralNPU_VMA = [
            {
                id: "#txtIdProvinciaNPU_VMA",
                descripcion: "ID_PROVINCIA"
            },
            {
                id: "#txtIdDistritoNPU_VMA",
                descripcion: "ID_DISTRITO"
            },
            {
                id: "#txtIdCIIUNPU_VMA",
                descripcion: "ID_CATEGOR\xCDA"
            },
            {
                id: "#txtIdCategoriaNPU_VMA",
                descripcion: "COD_CIIU"
            },
            {
                id: "#txtIdEstadoUsuarioPotecialNPU_VMA",
                descripcion: "ESTADO_USUARIO_POTENCIAL"
            }
        ];
        var mensaje = evaluarCamposVacios(compBusquedaGeneralNPU_VMA);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeNPU_VMA").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            busquedaGeneralNPU_VMA();
        }
    });

    $("#btn_BuscarPorSuministroNPU_VMA").click(function () {
        /*if (!reiniciaBusquedaMNPU_VMA) {*/
        var compBusquedaBySuministroNPU_VMA = [
            {
                id: "#txtNumInscripcionNPU_VMA",
                descripcion: "NUM_INSCRIPCION"
            }
        ];
        var mensaje = evaluarCamposVacios(compBusquedaBySuministroNPU_VMA);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeNPU_VMA").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            busquedaGeneralNPU_VMA();
        }
    });



    $("#btnCancelarPotencialesNPU_VMA").click(function () {
        $("#mensajeNPU_VMA").html("");
        $(".txtNotificar").val("");
        $('#divTiponNotificarSuministroNPU_VMA').hide();

    });
    $("#btnNotificarPotencialesNPU_VMA").click(function () {
        var compNotificarPotencialNPU_VMA = [
            {
                id: "#txtIdCorrUsuarioPotencialNPU_VMA",
                descripcion: "SELECCIONE SUMINISTRO"
            },
            {
                id: "#txtFechaNotificacionNPU_VMA",
                descripcion: "FECHA_NOTIFICADO"
            },
            {
                id: "#txtCartaNPU_VMA",
                descripcion: "CARTA"
            },
            {
                id: "#txtNotificadoNPU_VMA",
                descripcion: "NOTIFICADO_POR"
            }
        ];
        var mensaje = evaluarCamposVacios(compNotificarPotencialNPU_VMA);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeNotificadoNPU_VMA").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            $("#dialog-ConfirmaNotificarPotencialesNPU_VMA").dialog("open");
        }
    });

}

function notificarUsuarioPotenciaNPU_VMA() {
    var data = {
        idCorrUsuarioPotencialVMA: $("#txtIdCorrUsuarioPotencialNPU_VMA").val(),
        numInscripcion: $("#txtSuministroNPU_VMA").html(),
        fechaNotificacion: $("#txtFechaNotificacionNPU_VMA").val(),
        cartaNPU_VMA: $("#txtCartaNPU_VMA").val(),
        notificador: $("#txtNotificadoNPU_VMA").val()
    };
    ajaxGeneral("notificarUsuarioPotencialVMA.htm", data, function () {
        $("#mensajeNPU_VMA").html("<span class='lbinfo'>NOTIFICANDO USUARIO ESPERE POR FAVOR...</span>");
        $("#btnNotificarPotencialesNPU_VMA").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#mensajeNotificadoNPU_VMA").html("<span class='lbFracaso'>" + msg + "</span>");
            $("#mensajeNPU_VMA").html("<span class='lbFracaso'>SE ACTUALIZO LA DATA CORRECTAMENTE</span>");
            $("#btnNotificarPotencialesNPU_VMA").button("option", "disabled", true);
            gotoHead();
            cambiarEstadosTabla($("#txtSuministroNPU_VMA").html());
        }, function (msg) {
            $("#mensajeNotificadoNPU_VMA").html(msg);
            console.log('aqui');
            $("#btnNotificarPotencialesNPU_VMA").button("option", "disabled", false);
            // gotoHead();
        }, function (msg) {
            $("#mensajeNotificadoNPU_VMA").html(msg);
            //gotoHead()
        });
    }, function () {}, function () {});
}

function cambiarEstadosTabla(numInscripcion) {
    var datos = $("#tblUsuariosNotificarPotencialesNPU_VMA").getRowData();
    for (var i in datos) {
        if (datos[i].sumi == numInscripcion) {
            datos[i].idEstadoUsuarioPotencial = "2";
            datos[i].descEstadoUsuarioPotencial = "NOTIFICADO";
            datos[i].fechaNotificacion = $("#txtFechaNotificacionNPU_VMA").val();
        }
    }
    $("#tblUsuariosNotificarPotencialesNPU_VMA").clearGridData();
    $("#tblUsuariosNotificarPotencialesNPU_VMA").setDataJQrid(datos);
    $("#tblUsuariosNotificarPotencialesNPU_VMA").trigger('reloadGrid');
}
function carga_Prov_Dist_Sec_BuscaNPU_VMA() {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: generalListaProvinciasNPU_VMA,
        usuarioProvincia: generalUsuarioProvinciaNPU_VMA,
        usuarioDistrito: generalUsuarioDistritoNPU_VMA,
        idCompProvincia: "#txtIdProvinciaNPU_VMA",
        descCompProvincia: "#txtDescProvinciaNPU_VMA",
        idCompDistrito: "#txtIdDistritoNPU_VMA",
        descCompDistrito: "#txtDescDistritoNPU_VMA",
        idCompSiguiente: "#txtIdCategoriaNPU_VMA",
        booTodos: true,
        funcionDistrito: funcionDistritoAutoCompMed_DCA
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionDistritoAutoCompMed_DCA(idProvincia) {
    /*return function (idDistrito) {
     obtenerSectorComercial(idProvincia, idDistrito, "#txtIdCIIUNPU_VMA", "#txtDescCIIUNPU_VMA", "#btn_BuscarNPU_VMA", null, false, false);
     obtenerCiclos(idProvincia, idDistrito, "#txtIdCategoriaNPU_VMA", "#txtDescCategoriaNPU_VMA", "#txtIdCIIUNPU_VMA", null, false, false);
     };*/
}

function busquedaGeneralNPU_VMA() {
    var exito = false;
    var data = {
        tipoBusqueda: $("input:radio[name=miRadioTipoBusquedaNPU_VMA]:checked").val(),
        numInscripcion: $("#txtNumInscripcionNPU_VMA").val(),
        idProvincia: $("#txtIdProvinciaNPU_VMA").val(),
        idDistrito: $("#txtIdDistritoNPU_VMA").val(),
        idEstadoUsuarioPotencial: $("#txtIdEstadoUsuarioPotecialNPU_VMA").val(),
        idCategoria: $("#txtIdCategoriaNPU_VMA").val(),
        codCiiu: $("#txtIdCIIUNPU_VMA").val()
    };
    ajaxGeneral("buscarUsuariosPotencialesVMAParaNotificar.htm", data, function () {
        $("#btn_BuscarGeneralNPU_VMA").button('option', 'disabled', true);
        $("#btn_BuscarPorSuministroNPU_VMA").button('option', 'disabled', true);
        setMensaje("#mensajeNPU_VMA", "BUSCANDO USUARIOS UND A NOTIFICAR, ESPERE POR FAVOR...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            exito = true;
            cargarDataGridNPU_VMA(JSON.parse(data));
            $("#mensajeNPU_VMA").html(msg);
        }, function (msg, data) {
            $("#mensajeNPU_VMA").html(msg);
        }, function (msg) {
            $("#mensajeNPU_VMA").html(msg);
        });
    }, null, function () {
        $("#btn_BuscarGeneralNPU_VMA").button('option', 'disabled', false);
        $("#btn_BuscarPorSuministroNPU_VMA").button('option', 'disabled', false);
        adcoui("#btnNotificarPotencialesNPU_VMA", exito);
    });
}

