var seleccionadoParaEliminacionRDRD_Con = null;
var listaBancosEmpresaCtaCteRDRD_Con = null;
var pestanaSeleccionadaRDRD_Con = 0;

function inicializar_cob_registrarRDRD_Con(listaBancosEmpresa, listaBancosEmpresaCtaCteRDRD) {
    listaBancosEmpresaCtaCteRDRD_Con = JSON.parse(listaBancosEmpresaCtaCteRDRD);

    $("#tabsRegistrarRDRD_Con").tabs('select', 0);
    $("#tabsRegistrarRDRD_Con").tabs({enabled: [1, 2]});
    crearComponentesRegistrarRDRD_Con();
    asignarEventosRegistrarRDRD_Con();
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMontoRDRD_Con", null,
            function () {
                guardarMontoRedDigitalRDRD_Con();
            },
            null, "&#191; DESEA GUARDAR LOS DATOS INGRESADOS?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaEliminarMontoRDRD_Con", null,
            function () {
                eliminarMontoTarjetaRDRD_Con();
            },
            null, "&#191; DESEA ELIMINAR LOS DATOS GUARDADOS?");

    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMontoOtra_RDRD_Con", null,
            function () {
                guardarMontosTarjetaAdicionalRDRD_Con(7);
            },
            null, "&#191; DESEA GUARDAR LOS DATOS INGRESADOS?");

    cargaDataAutoComp(JSON.parse(listaBancosEmpresa), "#txtIdBancoRDRD_Con", "#txtDescBancoRDRD_Con", "#txtNumeroCuentaCorrienteRDRD_Con");

    cargaDataAutoComp(JSON.parse(listaBancosEmpresa), "#txtIdBancoRDRD_Con", "#txtDescBancoRDRD_Con", "#txtIdNumeroCuentaCorrienteRDRD_Con", function (idBanco) {
        cargarBancoCtaCtePorBancoRDRD_Con(idBanco);
        $("#txtIdNumeroCuentaCorrienteRDRD_Con").focus();
    }, 1, null, function () {
        getListaBancosEmpresa("#txtIdBancoRDRD_Con", "#txtDescBancoRDRD_Con", "#txtIdNumeroCuentaCorrienteRDRD_Con", function (idBanco) {
            cargarBancoCtaCtePorBancoRDRD_Con(idBanco);
        });
    });
}

var tablaRedDigitalRDRD_Con = [];
var tablaRedDigitalOtraRDRD_Con = [];
var tablaRecibosRedDigitalOtraDia_RDRD_Con = [];
var tablaRecibosRedDigitalOtraNoche_RDRD_Con = [];

//funcion que se ejecutar al dar clic en cada pesta�a
function cargarSeleccionPestanaRDRD_Con(idPestana) {
    $("#formularioEdicionMontosRDRD_Con").hide();
    $("#btnGuardarMontoRedDigitalRDRD_Con").hide();
    $("#btnGuardarMontoRedDigitalOtraRDRD_Con").hide();
    $("#btnCerrarMontoTarjetaRDRD_Con").hide();

    $("#txtIdTipoPagoRDRD_Con").hide();
    $("#txtDescTipoPagoRDRD_Con").hide();
    $("#txtDescTipoPagoAdicionalRDRD_Con").hide();


    if (pestanaSeleccionadaRDRD_Con == idPestana) {
        switch (idPestana) {
            case 1 ://RED DIGITAL
                $("#formularioEdicionMontosRDRD_Con").show();
                $("#btnGuardarMontoRedDigitalRDRD_Con").show();
                $("#btnCerrarMontoTarjetaRDRD_Con").show();
                $("#txtIdTipoPagoRDRD_Con").show();
                $("#txtDescTipoPagoRDRD_Con").show();
                break;
            case 2 ://RED DIGITAL OTROS
                $("#formularioEdicionMontosRDRD_Con").show();
                $("#btnGuardarMontoRedDigitalOtraRDRD_Con").show();
                $("#txtDescTipoPagoAdicionalRDRD_Con").show();
                break;
        }
    }
}

function cargarBancoCtaCtePorBancoRDRD_Con(idBanco) {
    asignarValorAC("#txtIdNumeroCuentaCorrienteRDRD_Con", "#txtNumeroCuentaCorrienteRDRD_Con", "");
    cargaDataAutoComp(convierteListaBancoCtaCteRDRD_Con(
            $.grep(listaBancosEmpresaCtaCteRDRD_Con, function (banco) {
                return banco.idBancoEmpresa.toString() === idBanco.toString();
            })
            ), "#txtIdNumeroCuentaCorrienteRDRD_Con", "#txtNumeroCuentaCorrienteRDRD_Con", "#txtCantidadOperacionesRDRD_Con");
}

function convierteListaBancoCtaCteRDRD_Con(listaBancoCtaCte) {
    var lista = [];
    for (var i in listaBancoCtaCte) {
        lista.push({
            id: listaBancoCtaCte[i].idBancoEmpresaCtaCte,
            descripcion: listaBancoCtaCte[i].numeroCtaCte,
            otroCampo: listaBancoCtaCte[i].idBancoEmpresa
        });
    }
    return lista;
}

function eliminarMontoTarjetaRDRD_Con() {
    var data = new Object();
    data.fecha = seleccionadoParaEliminacionRDRD_Con.fecha;
    data.idLocalidad = seleccionadoParaEliminacionRDRD_Con.idLocalidad;
    data.localidad = seleccionadoParaEliminacionRDRD_Con.localidad;
    data.idTipoPago = seleccionadoParaEliminacionRDRD_Con.idTipoTarjeta;
    data.tarjeta = seleccionadoParaEliminacionRDRD_Con.tarjeta;
    data.idGrupo = seleccionadoParaEliminacionRDRD_Con.idGrupo;
    data.descGrupo = seleccionadoParaEliminacionRDRD_Con.descGrupo;

    ajaxGeneral("eliminarMontoTarjetas.htm", data,
            function () {
                $("#btnBuscarAsignarRDRD_Con").button('option', 'disabled', true);
                $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', true);
                $(".btnEditarMontoTarjetaRDRD_Con").button('option', 'disabled', true);
                $(".btnEliminarMontoTarjetaRDRD_Con").button('option', 'disabled', true);
                $("#mensajeRegistrarRDRD_Con").html("<span class='lbinfo'>ELIMINANDO MONTOS ...</span>");
                gotoHead();
                $(document.body).css({'cursor': 'wait'});
            }, function (dataRecibida) {
        ejecutarSuccessDefault(dataRecibida, function (msg, data) {
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            $("#btnBuscarAsignarRDRD_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', false);
            $(".btnEditarMontoTarjetaRDRD_Con").button('option', 'disabled', false);
            $(".btnEliminarMontoTarjetaRDRD_Con").button('option', 'disabled', false);

            $("#mensajeRegistrarRDRD_Con").html("<span class='lbinfo'>ACTUALIZANDO ...</span>");
            buscarMontosTarjetasRDRD_Con();
            setTimeout(function () {
                $("#mensajeRegistrarRDRD_Con").html(msg);
            }, 500);

        }, function (msg, dataFracaso) {
            $("#mensajeRegistrarRDRD_Con").html(msg);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            $("#btnBuscarAsignarRDRD_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', false);
            $(".btnEditarMontoTarjetaRDRD_Con").button('option', 'disabled', false);
            $(".btnEliminarMontoTarjetaRDRD_Con").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarRDRD_Con").html(msg);
            $("#btnBuscarAsignarRDRD_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', false);
            $(".btnEditarMontoTarjetaRDRD_Con").button('option', 'disabled', false);
            $(".btnEliminarMontoTarjetaRDRD_Con").button('option', 'disabled', false);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
        });
    }, function () {
    }, function () {
    }
    );
}

function cargarEliminarMontoTarjetaRDRD_Con(indice, idTipoTarjeta) {//Ok
    seleccionadoParaEliminacionRDRD_Con = new Object();
    $("#formularioEdicionMontosRDRD_Con").hide(500);
    $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', false);
    var tabla;
    switch (idTipoTarjeta) {
        case 17:
            tabla = tablaRedDigitalRDRD_Con;
            break;
    }
    seleccionadoParaEliminacionRDRD_Con.fecha = tabla[indice].fecha;
    seleccionadoParaEliminacionRDRD_Con.idLocalidad = tabla[indice].idLocalidad;
    seleccionadoParaEliminacionRDRD_Con.localidad = tabla[indice].localidad;
    seleccionadoParaEliminacionRDRD_Con.idTipoTarjeta = tabla[indice].idTipoPago;
    seleccionadoParaEliminacionRDRD_Con.tarjeta = tabla[indice].tipoPago;
    seleccionadoParaEliminacionRDRD_Con.idGrupo = tabla[indice].idGrupo;
    seleccionadoParaEliminacionRDRD_Con.descGrupo = tabla[indice].descGrupo;
    $("#dialog-ConfirmaEliminarMontoRDRD_Con").dialog("open");
}

function cargarMontosTablasRDRD_Con(datos) {//Ok

    var indiceRedDigital = 0;
    for (var i = 0; i < datos.length; i++) {
        var objeto = new Object();
        objeto.fecha = datos[i].fecha;
        objeto.idDescLocalidad = datos[i].idDescLocalidad;
        objeto.idLocalidad = datos[i].idLocalidad;
        objeto.localidad = datos[i].localidad;
        objeto.idTipoPago = datos[i].idTipoPago;
        objeto.tipoPago = datos[i].tipoPago;
        objeto.monto = datos[i].monto;
        objeto.agregado = datos[i].agregado;
        objeto.estado = (objeto.agregado ? 'GUARDADO' : 'SIN GUARDAR');
        objeto.idGrupo = datos[i].idGrupo;
        objeto.descGrupo = datos[i].descGrupo;

        switch (datos[i].idTipoPago) {
            case 17://RED DIGITAL
                objeto.indice = indiceRedDigital++;
                objeto.editar = (objeto.agregado ? '<button onclick="cargarEliminarMontoTarjetaRDRD_Con(' + objeto.indice + ',' + objeto.idTipoPago + ');" class="btnEliminarMontoTarjetaRDRD_Con" title="Eliminar datos guardados"><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /> </button><button onclick="imprimirMontoTarjetaRDRD_Con(\'' + objeto.fecha + '\',' + objeto.idLocalidad + ',' + objeto.idTipoPago + ',' + objeto.idGrupo + ');" class="btnImprimirMontoTarjetaRDRD_Con" title="Ver datos guardados" ><img src=\u0027imagenes/print_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>' : '<button onclick="editarMontoTarjetaRDRD_Con(' + objeto.indice + ',' + objeto.idTipoPago + ');" class="btnEditarMontoTarjetaRDRD_Con" title="Clic para ingresar datos" ><img src=\u0027imagenes/agregar.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>');
                tablaRedDigitalRDRD_Con.push(objeto);
                var objetoRDOtra = clonarObjeto(objeto);
                //Para RED DIGITAL OTRO
                objetoRDOtra.editar = (objetoRDOtra.agregado ? '<button onclick="cargarRecibosRedDigitalOtraRDRD_Con(' + objetoRDOtra.indice + ');" class="btnEditarMontoTarjetaRDRD_Con" title="Clic para cargar recibos" >Cargar Recibos</button>' : '');
                tablaRedDigitalOtraRDRD_Con.push(objetoRDOtra);
                break;
        }
    }
    $("#tbMontoRedDigitalRDRD_Con").clearGridData();
    $("#tbMontoRedDigitalRDRD_Con").setDataJQrid(tablaRedDigitalRDRD_Con);
    $("#tbMontoRedDigitalRDRD_Con").trigger('reloadGrid');

    $("#tbMontoRedDigitalOtraRDRD_Con").clearGridData();
    $("#tbMontoRedDigitalOtraRDRD_Con").setDataJQrid(tablaRedDigitalOtraRDRD_Con);
    $("#tbMontoRedDigitalOtraRDRD_Con").trigger('reloadGrid');

    $(".btnEditarMontoTarjetaRDRD_Con").button();
    $(".btnEliminarMontoTarjetaRDRD_Con").button();
    $(".btnImprimirMontoTarjetaRDRD_Con").button();
}


function limpiarCamposMontosRDRD_Con() {
    $("#txtIdLocalidadRDRD_Con").val("");
    $("#txtDescLocalidadRDRD_Con").val("");
    $("#txtFechaRDRD_Con").val("");
    $("#txtIdTipoPagoRDRD_Con").val("");
    $("#txtDescTipoPagoRDRD_Con").val("");
    $("#txtMontoTarjetaRDRD_Con").val("");
    $("#txtImporteBrutoRDRD_Con").val("");
    $("#txtNumeroOperacionRDRD_Con").val("");
    $("#txtImporteNetoRDRD_Con").val("");
    $("#txtFechaAbonoRDRD_Con").val("");
    $("#txtImporteComisionRDRD_Con").val("");
    $("#txtIdBancoRDRD_Con").val("");
    $("#txtDescBancoRDRD_Con").val("");
    $("#txtImporteIGVRDRD_Con").val("");
    $("#txtCantidadOperacionesRDRD_Con").val("");
    $("#txtIdNumeroCuentaCorrienteRDRD_Con").val("");
    $("#txtNumeroCuentaCorrienteRDRD_Con").val("");
    $("#txtImportePortesRDRD_Con").val("");
    $("#txtObservacionesRDRD_Con").val("");
    $("#txtIdGrupoRecaudadorRDRD_Con").val("");
    $("#txtDescGrupoRecaudadorRDRD_Con").val("");
}

//Para tabla primera pesta�a
function crearTablaRedDigitalRDRD_Con(idTabla) {
    $("#" + idTabla).jqGrid({
        datatype: 'local',
        height: 'auto',
        width: 690,
        rowNum: 100,
        rowList: [100],
        colNames: ['FECHA', 'ID DESC LOCALIDAD', 'ID LOC.', 'LOCALIDAD', 'TIPO PAGO', 'TARJETA', 'MONTO', 'Id Grupo', 'GRUPO', 'ESTADO', 'OPCI&Oacute;N'],
        colModel: [
            {
                name: 'fecha',
                index: 'fecha',
                width: 80,
                align: 'center'
            },
            {
                name: 'idDescLocalidad',
                index: 'idDescLocalidad',
                width: 1,
                align: 'center',
                hidden: true
            },
            {
                name: 'idLocalidad',
                index: 'idLocalidad',
                width: 40,
                align: 'center'
            },
            {
                name: 'localidad',
                index: 'localidad',
                width: 90,
                align: 'center'
            },
            {
                name: 'idTipoPago',
                index: 'idTipoPago',
                width: 1,
                align: 'center',
                hidden: true
            },
            {
                name: 'tipoPago',
                index: 'tipoPago',
                width: 90,
                align: 'center'
            },
            {
                name: 'monto',
                index: 'monto',
                width: 70,
                align: 'right'
            },
            {
                name: 'idGrupo',
                index: 'idGrupo',
                width: 1,
                hidden: true
            }, {
                name: 'descGrupo',
                index: 'descGrupo',
                width: 130,
                align: 'center'
            },
            {
                name: 'estado',
                index: 'estado',
                width: 90,
                align: 'center'
            },
            {
                name: 'editar',
                index: 'editar',
                width: 100,
                align: 'center'
            }
        ],
        pager: "#p_" + idTabla,
        viewrecords: true,
        caption: "MONTO DE TARJETA",
        sortname: "idLocalidad",
        sororder: "asc",
        grouping: true,
        gridComplete: function () {
            $(".btnEditarMontoTarjetaRDRD_Con").button();
            $(".btnEliminarMontoTarjetaRDRD_Con").button();
            $(".btnImprimirMontoTarjetaRDRD_Con").button();
        }
    });
}

// Para primera tabla segunda pesta�a
function crearTablaRedDigitalOtraRDRD_Con(idTabla) {
    $("#" + idTabla).jqGrid({
        datatype: 'local',
        height: 'auto',
        width: 600,
        rowNum: 10,
        rowList: [10, 20, 30],
        colNames: ['FECHA', 'ID DESC LOCALIDAD', 'ID LOC.', 'LOCALIDAD', 'TIPO PAGO', 'MONTO TOTAL MASTERCARD', 'idGrupo', 'GRUPO', 'ESTADO', 'OPCI&Oacute;N'],
        colModel: [
            {
                name: 'fecha',
                index: 'fecha',
                width: 80,
                align: 'center'
            },
            {
                name: 'idDescLocalidad',
                index: 'idDescLocalidad',
                width: 1,
                align: 'center',
                hidden: true
            },
            {
                name: 'idLocalidad',
                index: 'idLocalidad',
                width: 40,
                align: 'center'
            },
            {
                name: 'localidad',
                index: 'localidad',
                width: 90,
                align: 'center'
            },
            {
                name: 'idTipoPago',
                index: 'idTipoPago',
                width: 1,
                align: 'center',
                hidden: true
            },
            {
                name: 'monto',
                index: 'monto',
                width: 70,
                align: 'right'
            },
            {
                name: 'idGrupo',
                index: 'idGrupo',
                width: 1,
                hidden: true
            }, {
                name: 'descGrupo',
                index: 'descGrupo',
                width: 130,
                align: 'center'
            }, {
                name: 'estado',
                index: 'estado',
                width: 90,
                align: 'center'
            },
            {
                name: 'editar',
                index: 'editar',
                width: 100,
                align: 'center'
            }
        ],
        pager: "#p_" + idTabla,
        viewrecords: true,
        caption: "MONTO DE TARJETA",
        sortname: "id",
        sororder: "asc",
        grouping: true,
        gridComplete: function () {
            $(".btnEditarMontoTarjetaRDRD_Con").button();
            $(".btnEliminarMontoTarjetaRDRD_Con").button();
            $(".btnImprimirMontoTarjetaRDRD_Con").button();
        }
    });
}

//Para segunda tabla segunda pesta�a
function crearTablaRedDigitalOtra_DiaRDRD_Con(idTabla) {
    $("#" + idTabla).jqGrid({
        datatype: 'local',
        height: 'auto',
        width: 520,
        rowNum: 10,
        rowList: [10, 20, 30],
        colNames: ['ID', 'idRD', 'idRDS', 'SUMINISTRO', 'RECIBO', 'MONTO', 'HORA', 'OPCI&Oacute;N'],
        colModel: [
            {
                name: 'id',
                index: 'id',
                width: 1,
                align: 'center',
                hidden: true
            },
            {
                name: 'idRD',
                index: 'idRD',
                width: 1,
                align: 'center',
                hidden: true
            },
            {
                name: 'idRDS',
                index: 'idRDS',
                width: 1,
                align: 'center',
                hidden: true
            },
            {
                name: 'suministro',
                index: 'suministro',
                width: 100,
                align: 'center',
                search: true
            },
            {
                name: 'recibo',
                index: 'recibo',
                width: 100,
                align: 'center',
                search: true
            },
            {
                name: 'monto',
                index: 'monto',
                width: 100,
                align: 'center',
                search: true
            },
            {
                name: 'hora',
                index: 'hora',
                width: 100,
                align: 'center',
                search: true
            },
            {
                name: 'editar',
                index: 'editar',
                width: 120,
                align: 'center',
                search: false
            }
        ],
        pager: "#p_" + idTabla,
        viewrecords: true,
        caption: "PAGOS REGISTRADOS COMO RED DIGITAL",
        sortname: "idRD",
        sororder: "asc",
        grouping: true,
        gridComplete: function () {
            $(".btnEditarMontoTarjetaRDRD_Con").button();
            $(".btnEliminarMontoTarjetaRDRD_Con").button();
            $(".btnImprimirMontoTarjetaRDRD_Con").button();
        }
    });
    $.addFuncBuscar("#" + idTabla);
}

// Para tercera tabla segunda pesta�a
function crearTablaRedDigitalOtra_NocheRDRD_Con(idTabla) {
    $("#" + idTabla).jqGrid({
        datatype: 'local',
        height: 'auto',
        width: 520,
        rowNum: 10,
        rowList: [10, 20, 30],
        colNames: ['ID', 'idRD', 'idRDS', 'SUMINISTRO', 'RECIBO', 'MONTO', 'HORA', 'OPCI&Oacute;N'],
        colModel: [
            {
                name: 'id',
                index: 'id',
                width: 1,
                align: 'center',
                hidden: true
            },
            {
                name: 'idRD',
                index: 'idRD',
                width: 1,
                align: 'center',
                hidden: true
            },
            {
                name: 'idRDS',
                index: 'idRDS',
                width: 1,
                align: 'center',
                hidden: true
            },
            {
                name: 'suministro',
                index: 'suministro',
                width: 100,
                align: 'center',
                search: true
            },
            {
                name: 'recibo',
                index: 'recibo',
                width: 100,
                align: 'center',
                search: true
            },
            {
                name: 'monto',
                index: 'monto',
                width: 100,
                align: 'center',
                search: true
            },
            {
                name: 'hora',
                index: 'hora',
                width: 100,
                align: 'center',
                search: true
            },
            {
                name: 'editar',
                index: 'editar',
                width: 120,
                align: 'center',
                search: false
            }
        ],
        pager: "#p_" + idTabla,
        viewrecords: true,
        caption: "PAGOS REGISTRADOS COMO RED DIGITAL NOCHE",
        sortname: "id",
        sororder: "asc",
        grouping: true,
        gridComplete: function () {
            $(".btnEditarMontoTarjetaRDRD_Con").button();
            $(".btnEliminarMontoTarjetaRDRD_Con").button();
            $(".btnImprimirMontoTarjetaRDRD_Con").button();
        }
    });
    $.addFuncBuscar("#" + idTabla);
}

function crearComponentesRegistrarRDRD_Con() { //Ok
    $("#btnBuscarAsignarRDRD_Con").button();
    $("#btnGuardarMontoRedDigitalRDRD_Con").button();
    $("#btnGuardarMontoRedDigitalOtraRDRD_Con").button();
    $("#btnCerrarMontoTarjetaRDRD_Con").button();
    estilizaBoton("#btnBuscarAsignarRDRD_Con", BTN.BUSCAR);
    estilizaBoton("#btnGuardarMontoRedDigitalRDRD_Con", BTN.GUARDAR);
    estilizaBoton("#btnGuardarMontoRedDigitalOtraRDRD_Con", BTN.GUARDAR);
    estilizaBoton("#btnCerrarMontoTarjetaRDRD_Con", BTN.CANCELAR);
    crearTablaRedDigitalRDRD_Con("tbMontoRedDigitalRDRD_Con");
    crearTablaRedDigitalOtraRDRD_Con("tbMontoRedDigitalOtraRDRD_Con");

    crearTablaRedDigitalOtra_DiaRDRD_Con("tbMontoRedDigitalOtraDiaRDRD_Con");
    crearTablaRedDigitalOtra_NocheRDRD_Con("tbMontoRedDigitalOtraNocheRDRD_Con");
}

function asignarEventosRegistrarRDRD_Con() {//Ok
    $("#btnBuscarAsignarRDRD_Con").click(buscarMontosTarjetasRDRD_Con);
    $("#txtIdTipoPagoRDRD_Con").hide();
    $("#txtDescTipoPagoRDRD_Con").hide();
    $("#txtDescTipoPagoAdicionalRDRD_Con").hide();
    $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', false);

    $("#btnGuardarMontoRedDigitalRDRD_Con").click(function () {
        var campos = [
            {
                id: "#txtNumeroOperacionRDRD_Con",
                descripcion: "N&Uacute;MERO_OPERACI&Oacute;N"
            },
            {
                id: "#txtImporteBrutoRDRD_Con",
                descripcion: "IMPORTE_BRUTO"
            },
            {
                id: "#txtImporteNetoRDRD_Con",
                descripcion: "IMPORTE_NETO"
            },
            {
                id: "#txtFechaAbonoRDRD_Con",
                descripcion: "FECHA_DE_ABONO"
            },
            {
                id: "#txtImporteComisionRDRD_Con",
                descripcion: "IMPORTE_COMISI&Oacute;N"
            },
            {
                id: "#txtIdBancoRDRD_Con",
                descripcion: "BANCO"
            },
            {
                id: "#txtImporteIGVRDRD_Con",
                descripcion: "IMPORTE_IGV"
            },
            {
                id: "#txtCantidadOperacionesRDRD_Con",
                descripcion: "CANTIDAD_DE_OPERACIONES"
            },
            {
                id: "#txtNumeroCuentaCorrienteRDRD_Con",
                descripcion: "CUENTA_CORRIENTE"
            },
            {
                id: "#txtImportePortesRDRD_Con",
                descripcion: "IMPORTE_PORTES"
            },
            {
                id: "#txtObservacionesRDRD_Con",
                descripcion: "OBSERVACIONES"
            }
        ];
        var mensaje = evaluarCamposVacios(campos, null, true);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeRegistrarRDRD_Con").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
            gotoHead();
        } else {
            $("#dialog-ConfirmaGuardarMontoRDRD_Con").dialog("open");
        }
    });

    $("#btnCerrarMontoTarjetaRDRD_Con").click(function () {
        $("#formularioEdicionMontosRDRD_Con").hide(1000);
        limpiarCamposMontosRDRD_Con();
    });

    $("#txt_fechaParaAsignarRDRD_Con").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function () {
            $("#btnBuscarAsignarRDRD_Con").focus();
        }
    });

    $("#txtFechaAbonoRDRD_Con").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function () {
            $("#txtIdBancoRDRD_Con").focus();
        }
    });
    $("#formularioEdicionMontosRDRD_Con").hide();

    saltoSiguiente("#txtNumeroOperacionRDRD_Con", "#txtFechaAbonoRDRD_Con");
    saltoSiguiente("#txtFechaAbonoRDRD_Con", "#txtIdBancoRDRD_Con");
    saltoSiguiente("#txtIdBancoRDRD_Con", "#txtIdNumeroCuentaCorrienteRDRD_Con");
    saltoSiguiente("#txtIdNumeroCuentaCorrienteRDRD_Con", "#txtCantidadOperacionesRDRD_Con");
    saltoSiguiente("#txtCantidadOperacionesRDRD_Con", "#txtImporteBrutoRDRD_Con");
    saltoSiguiente("#txtImporteBrutoRDRD_Con", "#txtImporteNetoRDRD_Con");
    saltoSiguiente("#txtImporteNetoRDRD_Con", "#txtImporteComisionRDRD_Con");
    saltoSiguiente("#txtImporteComisionRDRD_Con", "#txtImporteIGVRDRD_Con");
    saltoSiguiente("#txtImporteIGVRDRD_Con", "#txtImportePortesRDRD_Con");
    saltoSiguiente("#txtImportePortesRDRD_Con", "#txtObservacionesRDRD_Con");
    saltoSiguiente("#txtObservacionesRDRD_Con", "#btnGuardarMontoRedDigitalRDRD_Con");

    $("#btnGuardarMontoRedDigitalOtraRDRD_Con").click(function () {
        if (!existenCamposVaciosTarjetaAdicicionalRDRD_Con()) {
            $("#dialog-ConfirmaGuardarMontoOtra_RDRD_Con").dialog("open");
        }
    });
}

function existenCamposVaciosTarjetaAdicicionalRDRD_Con() {//Ok
    var camposVacios = true;
    var campos = [
        {
            id: "#txtNumeroOperacionRDRD_Con",
            descripcion: "N&Uacute;MERO_OPERACI&Oacute;N"
        },
        {
            id: "#txtImporteBrutoRDRD_Con",
            descripcion: "IMPORTE_BRUTO"
        },
        {
            id: "#txtImporteNetoRDRD_Con",
            descripcion: "IMPORTE_NETO"
        },
        {
            id: "#txtFechaAbonoRDRD_Con",
            descripcion: "FECHA_DE_ABONO"
        },
        {
            id: "#txtImporteComisionRDRD_Con",
            descripcion: "IMPORTE_COMISI&Oacute;N"
        },
        {
            id: "#txtIdBancoRDRD_Con",
            descripcion: "BANCO"
        },
        {
            id: "#txtImporteIGVRDRD_Con",
            descripcion: "IMPORTE_IGV"
        },
        {
            id: "#txtCantidadOperacionesRDRD_Con",
            descripcion: "CANTIDAD_DE_OPERACIONES"
        },
        {
            id: "#txtNumeroCuentaCorrienteRDRD_Con",
            descripcion: "CUENTA_CORRIENTE"
        },
        {
            id: "#txtImportePortesRDRD_Con",
            descripcion: "IMPORTE_PORTES"
        },
        {
            id: "#txtObservacionesRDRD_Con",
            descripcion: "OBSERVACIONES"
        },
        {
            id: "#txtIdGrupoRecaudadorRDRD_Con",
            descripcion: "GRUPO"
        }
    ];
    var mensaje = evaluarCamposVacios(campos, null, true);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeRegistrarRDRD_Con").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        gotoHead();
    } else {
        camposVacios = false;
    }
    return camposVacios;
}

function buscarMontosTarjetasRDRD_Con() { //Ok
    tablaRedDigitalRDRD_Con = [];
    tablaRedDigitalOtraRDRD_Con = [];

    tablaRecibosRedDigitalOtraDia_RDRD_Con = [];
    tablaRecibosRedDigitalOtraNoche_RDRD_Con = [];
    $("#tbMontoRedDigitalRDRD_Con").clearGridData();
    $("#tbMontoRedDigitalOtraRDRD_Con").clearGridData();
    $("#tbMontoRedDigitalOtraDiaRDRD_Con").clearGridData();
    $("#tbMontoRedDigitalOtraNocheRDRD_Con").clearGridData();

    limpiarCamposMontosRDRD_Con();
    var data = new Object();
    var fecha = esn($.trim($("#txt_fechaParaAsignarRDRD_Con").val()));

    if (fecha != null) {
        data.fecha = fecha;
        ajaxGeneral("buscarMontosRedDigital.htm", data, function () {
            $("#mensajeRegistrarRDRD_Con").html("<span class='lbinfo'>CARGANDO MONTOS DE RED DIGITAL...</span>");
            $("#btnBuscarAsignarRDRD_Con").button('option', 'disabled', true);
            gotoHead();
            $(document.body).css({'cursor': 'wait'});
        }, function (datar) {
            ejecutarSuccessDefault(datar, function (msg, data) {
                var datajson = JSON.parse(decodificaHtml(datar));
                var datos = JSON.parse(datajson.data);
                if (datos != "") {
                    cargarMontosTablasRDRD_Con(datos);
                    $("#mensajeRegistrarRDRD_Con").html("<span class='lbinfo2'>SE CARGARON MONTOS DE RED DIGITAL CORRECTAMENTE</span>");
                } else {
                    $("#txt_fechaParaAsignarRDRD_Con").focus();
                    $("#mensajeRegistrarRDRD_Con").html("<span class='lbFracaso'>" + datajson.mensaje + "</span>");
                    gotoHead();
                }
                $("#btnBuscarAsignarRDRD_Con").button('option', 'disabled', false);

            }, function (msg) {
                $("#mensajeRegistrarRDRD_Con").html(msg);
                $("#btnBuscarAsignarRDRD_Con").button('option', 'disabled', false);

            }, function (msg) {
                $("#mensajeRegistrarRDRD_Con").html(msg);
                $("#btnBuscarAsignarRDRD_Con").button('option', 'disabled', false);
            });
        }, function () {

        }, function () {
            $(document.body).css({'cursor': 'default'});
        });
    } else {
        $("#mensajeRegistrarRDRD_Con").html("<span class='lbFracaso'>DEBE INGRESAR FECHA</span>");
        $("#txt_fechaParaAsignarRDRD_Con").focus();
    }

}

function guardarMontoRedDigitalRDRD_Con() {
    var data = new Object();
    data.fecha = esn($.trim($("#txtFechaRDRD_Con").val()));
    data.idLocalidad = esn($.trim($("#txtIdLocalidadRDRD_Con").val()));
    data.localidad = esn($.trim($("#txtDescLocalidadRDRD_Con").val()));
    data.idTipoPago = esn($.trim($("#txtIdTipoPagoRDRD_Con").val()));
    data.tarjeta = esn($.trim($("#txtDescTipoPagoRDRD_Con").val()));
    data.monto = esn($.trim($("#txtMontoTarjetaRDRD_Con").val()));
    data.importeBruto = esn($.trim($("#txtImporteBrutoRDRD_Con").val()));
    data.numeroOperacion = esn($.trim($("#txtNumeroOperacionRDRD_Con").val()));
    data.importeNeto = esn($.trim($("#txtImporteNetoRDRD_Con").val()));
    data.fechaAbono = esn($.trim($("#txtFechaAbonoRDRD_Con").val()));
    data.importeComision = esn($.trim($("#txtImporteComisionRDRD_Con").val()));
    data.idBanco = esn($.trim($("#txtIdBancoRDRD_Con").val()));
    data.importeIGV = esn($.trim($("#txtImporteIGVRDRD_Con").val()));
    data.numeroCuentaCorriente = esn($.trim($("#txtNumeroCuentaCorrienteRDRD_Con").val()));
    data.importePortes = esn($.trim($("#txtImportePortesRDRD_Con").val()));
    data.observaciones = esn($.trim($("#txtObservacionesRDRD_Con").val()));
    data.cantidadDeOperaciones = esn($.trim($("#txtCantidadOperacionesRDRD_Con").val()));
    data.idGrupo = esn($.trim($("#txtIdGrupoRecaudadorRDRD_Con").val()));
    data.descGrupo = esn($.trim($("#txtDescGrupoRecaudadorRDRD_Con").val()));

    //desde aqui se envian datos
    ajaxGeneral("guardarMontoTarjetas.htm", data,
            function () {
                $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', true);
                $("#btnCerrarMontoTarjetaRDRD_Con").button('option', 'disabled', true);
                $("#btnBuscarAsignarRDRD_Con").button('option', 'disabled', true);
                $("#mensajeRegistrarRDRD_Con").html("<span class='lbinfo'>GUARDANDO MONTOS ...</span>");
                gotoHead();
                $(document.body).css({'cursor': 'wait'});
            }, function (dataRecibida) {
        ejecutarSuccessDefault(dataRecibida, function (msg, data) {

            $("#btnCerrarMontoTarjetaRDRD_Con").button('option', 'disabled', false);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            $("#btnBuscarAsignarRDRD_Con").button('option', 'disabled', false);

            $("#mensajeRegistrarRDRD_Con").html("<span class='lbinfo'>ACTUALIZANDO ...</span>");
            buscarMontosTarjetasRDRD_Con();

            setTimeout(function () {
                $("#mensajeRegistrarRDRD_Con").html(msg);
            }, 500);

        }, function (msg, dataFracaso) {
            $("#mensajeRegistrarRDRD_Con").html(msg);
            $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', false);
            $("#btnCerrarMontoTarjetaRDRD_Con").button('option', 'disabled', false);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            $("#btnBuscarAsignarRDRD_Con").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarRDRD_Con").html(msg);
            $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', false);
            $("#btnCerrarMontoTarjetaRDRD_Con").button('option', 'disabled', false);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            $("#btnBuscarAsignarRDRD_Con").button('option', 'disabled', false);
        });
    }, function () {
    }, function () {
    }
    );
    //fin de envio de datos
}

function imprimirMontoTarjetaRDRD_Con(fecha, idLocalidad, idTipoPago, idGrupo) {

    $.download('imprimirDepositoComercialTarjetaVoucher.htm', 'filename=reporte&format=pdf&fecha=' + fecha + '&idLocalidad=' + idLocalidad + '&idTipoPago=' + idTipoPago + '&idGrupo=' + idGrupo, "btnImprimirMontoTarjetaRDRD_Con", "mensajeRegistrarRDRD_Con", "DESCARGANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL DESCARGAR REPORTE");
}
//Cargamos los recibos de Red Digital
function cargarRecibosRedDigitalOtraRDRD_Con(indice) {
    var idTipoTarjeta = 17;
    var fecha = tablaRedDigitalOtraRDRD_Con[indice].fecha;
    var idLocalidad = tablaRedDigitalOtraRDRD_Con[indice].idLocalidad;
    var localidad = tablaRedDigitalOtraRDRD_Con[indice].localidad;
    var idGrupo = tablaRedDigitalOtraRDRD_Con[indice].idGrupo;
    var descGrupo = tablaRedDigitalOtraRDRD_Con[indice].descGrupo;
    $("#txtDescTipoPagoAdicionalRDRD_Con").show();
    tablaRecibosRedDigitalOtraDia_RDRD_Con = [];
    tablaRecibosRedDigitalOtraNoche_RDRD_Con = [];
    pestanaSeleccionadaRDRD_Con = 2;
    $("#txtDescTipoPagoAdicionalRDRD_Con").val("RED DIGITAL OTRA");
    saltoSiguiente("#txtObservacionesRDRD_Con", "#btnGuardarMontoRedDigitalOtraRDRD_Con");

    var data = new Object();
    data.fecha = fecha;
    data.idLocalidad = idLocalidad;

    ajaxGeneral("buscarRecibosRedDigital.htm", data, function () {
        $("#mensajeRegistrarRDRD_Con").html("<span class='lbinfo'>CARGANDO RECIBOS REGISTRADOS COMO RED DIGITAL...</span>");
        $(".btnEditarMontoTarjetaRDRD_Con").button('option', 'disabled', true);
        gotoHead();
        $(document.body).css({'cursor': 'wait'});
        $("#tbMontoRedDigitalOtraDiaRDRD_Con").clearGridData();
        $("#tbMontoRedDigitalOtraNocheRDRD_Con").clearGridData();
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            var datajson = JSON.parse(decodificaHtml(datar));
            var datos = JSON.parse(datajson.data);
            console.log(datos);
            if (datos != "") {
                cargarRecibosRedDigitalRDRD_Con(datos);
                $("#mensajeRegistrarRDRD_Con").html("<span class='lbinfo2'>SE CARGARON RECIBOS CORRECTAMENTE</span>");
            } else {
                $("#mensajeRegistrarRDRD_Con").html("<span class='lbFracaso'>" + datajson.mensaje + "</span>");
                gotoHead();
            }
            buscarDepositoComercialVouchersTarjetaAdicionalRDRD_Con(fecha, idLocalidad, localidad, idTipoTarjeta, 7, idGrupo, descGrupo);//agregado
            $(".btnEditarMontoTarjetaRDRD_Con").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarRDRD_Con").html(msg);
            $(".btnEditarMontoTarjetaRDRD_Con").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarRDRD_Con").html(msg);
            $(".btnEditarMontoTarjetaRDRD_Con").button('option', 'disabled', false);
        });
    }, function () {
    }, function () {
        $(document.body).css({'cursor': 'default'});
    });
}

function cargarRecibosRedDigitalRDRD_Con(datos) {//Ok
    var indiceDia = 0;
    var indiceNoche = 0;
    for (var i = 0; i < datos.length; i++) {
        var objeto = new Object();
        objeto.idRD = datos[i].idRD;
        objeto.suministro = datos[i].suministro;
        objeto.recibo = datos[i].recibo;
        objeto.monto = datos[i].monto;
        objeto.hora = datos[i].hora;
        if (datos[i].id_tarjeta_adicional == '7') {//OTRA
            objeto.id = indiceNoche++;
            objeto.editar = ('<button onclick="quitarDeTablaRecibosRedDigitalNocheRDRD_Con(' + objeto.id + ');" class="btnEditarMontoTarjetaRDRD_Con" title="Clic para ingresar datos" >Pasar a DIA</button>');
            tablaRecibosRedDigitalOtraNoche_RDRD_Con.push(objeto);
        } else {//DIA
            objeto.id = indiceDia++;
            objeto.editar = ('<button onclick="agregarEnTablaRecibosRedDigitalNocheRDRD_Con(' + objeto.id + ');" class="btnEditarMontoTarjetaRDRD_Con" title="Clic para ingresar datos" >Pasar a NOCHE</button>');
            tablaRecibosRedDigitalOtraDia_RDRD_Con.push(objeto);
        }
    }
    $("#tbMontoRedDigitalOtraDiaRDRD_Con").clearGridData();
    $("#tbMontoRedDigitalOtraDiaRDRD_Con").setDataJQrid(tablaRecibosRedDigitalOtraDia_RDRD_Con);
    $("#tbMontoRedDigitalOtraDiaRDRD_Con").trigger('reloadGrid');

    $("#tbMontoRedDigitalOtraNocheRDRD_Con").clearGridData();
    $("#tbMontoRedDigitalOtraNocheRDRD_Con").setDataJQrid(tablaRecibosRedDigitalOtraNoche_RDRD_Con);
    $("#tbMontoRedDigitalOtraNocheRDRD_Con").trigger('reloadGrid');

}

function agregarEnTablaRecibosRedDigitalNocheRDRD_Con(id) {
    var objeto = clonarObjeto(tablaRecibosRedDigitalOtraDia_RDRD_Con[id]);
    tablaRecibosRedDigitalOtraNoche_RDRD_Con.push(objeto);
    tablaRecibosRedDigitalOtraDia_RDRD_Con.splice(id, 1);
    actualizarIndexadoRecibosVisanetRDRD_Con();
}

function quitarDeTablaRecibosRedDigitalNocheRDRD_Con(id) {
    var objeto = clonarObjeto(tablaRecibosRedDigitalOtraNoche_RDRD_Con[id]);
    tablaRecibosRedDigitalOtraDia_RDRD_Con.push(objeto);
    tablaRecibosRedDigitalOtraNoche_RDRD_Con.splice(id, 1);
    actualizarIndexadoRecibosVisanetRDRD_Con();
}

function actualizarIndexadoRecibosVisanetRDRD_Con() {
//Actualizamos dia 
    var indiceDia = 0;
    for (var i in tablaRecibosRedDigitalOtraDia_RDRD_Con) {
        tablaRecibosRedDigitalOtraDia_RDRD_Con[i].id = indiceDia++;
        tablaRecibosRedDigitalOtraDia_RDRD_Con[i].editar = '<button onclick="agregarEnTablaRecibosRedDigitalNocheRDRD_Con(' + tablaRecibosRedDigitalOtraDia_RDRD_Con[i].id + ');" class="btnEditarMontoTarjetaRDRD_Con" title="Clic para ingresar datos" >Pasar a NOCHE</button>';
    }
    $("#tbMontoRedDigitalOtraDiaRDRD_Con").clearGridData();
    $("#tbMontoRedDigitalOtraDiaRDRD_Con").setDataJQrid(tablaRecibosRedDigitalOtraDia_RDRD_Con);
    $("#tbMontoRedDigitalOtraDiaRDRD_Con").trigger('reloadGrid');
//Actualizamos noche
    var indiceNoche = 0;
    var sumaMontos = 0;
    for (var i in tablaRecibosRedDigitalOtraNoche_RDRD_Con) {
        tablaRecibosRedDigitalOtraNoche_RDRD_Con[i].id = indiceNoche++;
        tablaRecibosRedDigitalOtraNoche_RDRD_Con[i].editar = '<button onclick="quitarDeTablaRecibosRedDigitalNocheRDRD_Con(' + tablaRecibosRedDigitalOtraNoche_RDRD_Con[i].id + ');" class="btnEditarMontoTarjetaRDRD_Con" title="Clic para ingresar datos" >Pasar a DIA</button>';
        sumaMontos = sumaMontos + tablaRecibosRedDigitalOtraNoche_RDRD_Con[i].monto;
    }
    $("#txtMontoTarjetaRDRD_Con").val(sumaMontos.toFixed(2));
    $("#tbMontoRedDigitalOtraNocheRDRD_Con").clearGridData();
    $("#tbMontoRedDigitalOtraNocheRDRD_Con").setDataJQrid(tablaRecibosRedDigitalOtraNoche_RDRD_Con);
    $("#tbMontoRedDigitalOtraNocheRDRD_Con").trigger('reloadGrid');
}

//busca los montos de tarjeta adicional agregados
function buscarDepositoComercialVouchersTarjetaAdicionalRDRD_Con(fecha, idLocalidad, localidad, idTipoTarjeta, idTarjetaAdicional, idGrupo, descGrupo) {
    limpiarCamposMontosRDRD_Con();
    $("#txtIdLocalidadRDRD_Con").val(idLocalidad);
    $("#txtDescLocalidadRDRD_Con").val(localidad);
    $("#txtFechaRDRD_Con").val(fecha);
    $("#txtIdTipoPagoRDRD_Con").val(idTipoTarjeta);
    $("#txtDescTipoPagoRDRD_Con").val("RED DIGITAL");
    $("#txtMontoTarjetaRDRD_Con").val(0);
    $("#txtIdGrupoRecaudadorRDRD_Con").val(idGrupo);
    $("#txtDescGrupoRecaudadorRDRD_Con").val(descGrupo);
    $("#formularioEdicionMontosRDRD_Con").show();
    $("#btnCerrarMontoTarjetaRDRD_Con").hide();

    $("#btnGuardarMontoRedDigitalRDRD_Con").hide();
    $("#btnGuardarMontoRedDigitalOtraRDRD_Con").hide();
    switch (idTarjetaAdicional) {
        case 7:
            $("#btnGuardarMontoRedDigitalOtraRDRD_Con").show();
            break;
    }
    var data = new Object();
    data.fecha = fecha;
    data.idLocalidad = idLocalidad;
    data.idTipoTarjeta = idTipoTarjeta;
    data.idTarjetaAdicional = idTarjetaAdicional;
    data.idGrupo = idGrupo;

    ajaxGeneral("buscarDepositoComercialVouchersTarjetaAdicional.htm", data, function () {
        $("#mensajeRegistrarRDRD_Con").html("<span class='lbinfo'>CARGANDO MONTOS GUARDADOS...</span>");
        gotoHead();
        $(document.body).css({'cursor': 'wait'});
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            var datajson = JSON.parse(decodificaHtml(datar));
            var datos = JSON.parse(datajson.data);
            if (datos != "") {
                cargarMontosTarjetaAdicionalRDRD_Con(datos);
                $("#mensajeRegistrarRDRD_Con").html("<span class='lbinfo2'>SE CARGARON RECIBOS CORRECTAMENTE</span>");
            } else {
                $("#txt_fechaParaAsignarRDRD_Con").focus();
                $("#mensajeRegistrarRDRD_Con").html("<span class='lbFracaso'>" + datajson.mensaje + "</span>");
                gotoHead();
            }
            $("#btnBuscarAsignarRDRD_Con").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarRDRD_Con").html(msg);
            $("#btnBuscarAsignarRDRD_Con").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarRDRD_Con").html(msg);
            $("#btnBuscarAsignarRDRD_Con").button('option', 'disabled', false);
        });
    }, function () {
    }, function () {
        $(document.body).css({'cursor': 'default'});
    });
}

function editarMontoTarjetaRDRD_Con(indice, idTipoTarjeta) {
    $("#formularioEdicionMontosRDRD_Con").show(1000);
    $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', false);

    $("#btnGuardarMontoRedDigitalRDRD_Con").show();
    $("#btnCerrarMontoTarjetaRDRD_Con").show();
    $("#btnGuardarMontoRedDigitalOtraRDRD_Con").hide();

    $("#txtIdTipoPagoRDRD_Con").show();
    $("#txtDescTipoPagoRDRD_Con").show();
    saltoSiguiente("#txtObservacionesRDRD_Con", "#btnGuardarMontoRedDigitalRDRD_Con");
    var tabla;
    switch (idTipoTarjeta) {
        case 17:
            tabla = tablaRedDigitalRDRD_Con;
            pestanaSeleccionadaRDRD_Con = 1;
            break;
    }
    limpiarCamposMontosRDRD_Con();
    $("#txtIdLocalidadRDRD_Con").val(tabla[indice].idLocalidad);
    $("#txtDescLocalidadRDRD_Con").val(tabla[indice].localidad);
    $("#txtFechaRDRD_Con").val(tabla[indice].fecha);
    $("#txtIdTipoPagoRDRD_Con").val(tabla[indice].idTipoPago);
    $("#txtDescTipoPagoRDRD_Con").val(tabla[indice].tipoPago);
    $("#txtMontoTarjetaRDRD_Con").val(tabla[indice].monto);
    $("#txtIdGrupoRecaudadorRDRD_Con").val(tabla[indice].idGrupo);
    $("#txtDescGrupoRecaudadorRDRD_Con").val(tabla[indice].descGrupo);
    setTimeout(function () {
        $("#txtNumeroOperacionRDRD_Con").focus();
    }, 500);
}

function cargarMontosTarjetaAdicionalRDRD_Con(datos) {

    $("#txtMontoTarjetaRDRD_Con").val(datos.monto);
    $("#txtImporteBrutoRDRD_Con").val(datos.importeBruto);
    $("#txtNumeroOperacionRDRD_Con").val(datos.numeroOperacion);
    $("#txtImporteNetoRDRD_Con").val(datos.importeNeto);
    $("#txtFechaAbonoRDRD_Con").val(datos.fechaAbono);
    $("#txtImporteComisionRDRD_Con").val(datos.importeComision);
    asignarValorAC("#txtIdBancoRDRD_Con", "#txtDescBancoRDRD_Con", datos.idEmpresa);
    cargarBancoCtaCtePorBancoRDRD_Con(datos.idEmpresa);
//    $("#txtIdBancoRDRD_Con").val(datos.idEmpresa);
//    $("#txtDescBancoRDRD_Con").val(datos.);
    $("#txtImporteIGVRDRD_Con").val(datos.importeIGV);
    $("#txtCantidadOperacionesRDRD_Con").val(datos.cantidadOperaciones);
//    $("#txtIdNumeroCuentaCorrienteRDRD_Con").val(datos.cuentaCorriente);
    $("#txtNumeroCuentaCorrienteRDRD_Con").val(datos.cuentaCorriente);
    $("#txtImportePortesRDRD_Con").val(datos.importePortes);
    $("#txtObservacionesRDRD_Con").val(datos.observaciones);
}

function guardarMontosTarjetaAdicionalRDRD_Con(idTarjetaAdicional) {
    var data = new Object();
    data.fecha = esn($.trim($("#txtFechaRDRD_Con").val()));
    data.idLocalidad = esn($.trim($("#txtIdLocalidadRDRD_Con").val()));
    data.localidad = esn($.trim($("#txtDescLocalidadRDRD_Con").val()));
    data.idTipoPago = esn($.trim($("#txtIdTipoPagoRDRD_Con").val()));
    data.tarjeta = esn($.trim($("#txtDescTipoPagoRDRD_Con").val()));
    data.monto = esn($.trim($("#txtMontoTarjetaRDRD_Con").val()));
    data.importeBruto = esn($.trim($("#txtImporteBrutoRDRD_Con").val()));
    data.numeroOperacion = esn($.trim($("#txtNumeroOperacionRDRD_Con").val()));
    data.importeNeto = esn($.trim($("#txtImporteNetoRDRD_Con").val()));
    data.fechaAbono = esn($.trim($("#txtFechaAbonoRDRD_Con").val()));
    data.importeComision = esn($.trim($("#txtImporteComisionRDRD_Con").val()));
    data.idBanco = esn($.trim($("#txtIdBancoRDRD_Con").val()));
    data.importeIGV = esn($.trim($("#txtImporteIGVRDRD_Con").val()));
    data.numeroCuentaCorriente = esn($.trim($("#txtNumeroCuentaCorrienteRDRD_Con").val()));
    data.importePortes = esn($.trim($("#txtImportePortesRDRD_Con").val()));
    data.observaciones = esn($.trim($("#txtObservacionesRDRD_Con").val()));
    data.cantidadDeOperaciones = esn($.trim($("#txtCantidadOperacionesRDRD_Con").val()));
    data.idTarjetaAdicional = idTarjetaAdicional;
    data.parametrosTarjeta = (JSON.stringify(tablaRecibosRedDigitalOtraDia_RDRD_Con));
    data.parametrosAdicional = (JSON.stringify(tablaRecibosRedDigitalOtraNoche_RDRD_Con));
    data.idGrupo = $("#txtIdGrupoRecaudadorRDRD_Con").val();
    //desde aqui se envian datos
    ajaxGeneral("guardarMontoTarjetaAdicional.htm", data,
            function () {
                $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', true);
                $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', true);
                $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', true);
                $("#btnGuardarMontoVisaNetNocheRDRD_Con").button('option', 'disabled', true);
                $("#btnCerrarMontoTarjetaRDRD_Con").button('option', 'disabled', true);
                $("#btnBuscarAsignarRDRD_Con").button('option', 'disabled', true);
                $("#mensajeRegistrarRDRD_Con").html("<span class='lbinfo'>GUARDANDO MONTOS ...</span>");
                gotoHead();
                $(document.body).css({'cursor': 'wait'});
            }, function (dataRecibida) {
        ejecutarSuccessDefault(dataRecibida, function (msg, data) {
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoVisaNetNocheRDRD_Con").button('option', 'disabled', false);
            $("#btnCerrarMontoTarjetaRDRD_Con").button('option', 'disabled', false);
            $("#btnBuscarAsignarRDRD_Con").button('option', 'disabled', false);

            $("#mensajeRegistrarRDRD_Con").html("<span class='lbinfo'>ACTUALIZANDO ...</span>");
            // buscarMontosTarjetasRDRD_Con();

            setTimeout(function () {
                $("#mensajeRegistrarRDRD_Con").html(msg);
            }, 500);
        }, function (msg, dataFracaso) {
            $("#mensajeRegistrarRDRD_Con").html(msg);
            $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoVisaNetNocheRDRD_Con").button('option', 'disabled', false);
            $("#btnCerrarMontoTarjetaRDRD_Con").button('option', 'disabled', false);
            $("#btnBuscarAsignarRDRD_Con").button('option', 'disabled', false);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
        }, function (msg) {
            $("#mensajeRegistrarRDRD_Con").html(msg);
            $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoRedDigitalRDRD_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoVisaNetNocheRDRD_Con").button('option', 'disabled', false);
            $("#btnCerrarMontoTarjetaRDRD_Con").button('option', 'disabled', false);
            $("#btnBuscarAsignarRDRD_Con").button('option', 'disabled', false);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
        });
    }, function () {
    }, function () {
    }
    );
}