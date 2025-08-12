var seleccionadoParaEliminacionRDSB_Con = null;
var listaBancosEmpresaCtaCteRDSB_Con = null;
var pestanaSeleccionadaRDSB_Con = 0;

function inicializar_cob_registrarRDSB_Con(listaBancosEmpresa, listaBancosEmpresaCtaCteRDSB) {
    listaBancosEmpresaCtaCteRDSB_Con = JSON.parse(listaBancosEmpresaCtaCteRDSB);

    $("#tabsRegistrarRDSB_Con").tabs('select', 0);
    $("#tabsRegistrarRDSB_Con").tabs({enabled: [1, 2]});
    crearComponentesRegistrarRDSB_Con();
    asignarEventosRegistrarRDSB_Con();
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMontoRDSB_Con", null,
            function () {
                guardarMontoScotiabankRDSB_Con();
            },
            null, "&#191; DESEA GUARDAR LOS DATOS INGRESADOS?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaEliminarMontoRDSB_Con", null,
            function () {
                eliminarMontoTarjetaRDSB_Con();
            },
            null, "&#191; DESEA ELIMINAR LOS DATOS GUARDADOS?");

    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMontoOtra_RDSB_Con", null,
            function () {
                guardarMontosTarjetaAdicionalRDSB_Con(8);
            },
            null, "&#191; DESEA GUARDAR LOS DATOS INGRESADOS?");

    cargaDataAutoComp(JSON.parse(listaBancosEmpresa), "#txtIdBancoRDSB_Con", "#txtDescBancoRDSB_Con", "#txtNumeroCuentaCorrienteRDSB_Con");

    cargaDataAutoComp(JSON.parse(listaBancosEmpresa), "#txtIdBancoRDSB_Con", "#txtDescBancoRDSB_Con", "#txtIdNumeroCuentaCorrienteRDSB_Con", function (idBanco) {
        cargarBancoCtaCtePorBancoRDSB_Con(idBanco);
        $("#txtIdNumeroCuentaCorrienteRDSB_Con").focus();
    }, 1, null, function () {
        getListaBancosEmpresa("#txtIdBancoRDSB_Con", "#txtDescBancoRDSB_Con", "#txtIdNumeroCuentaCorrienteRDSB_Con", function (idBanco) {
            cargarBancoCtaCtePorBancoRDSB_Con(idBanco);
        });
    });
}

var tablaScotiabankRDSB_Con = [];
var tablaScotiabankOtraRDSB_Con = [];
var tablaRecibosScotiabankOtraDia_RDSB_Con = [];
var tablaRecibosScotiabankOtraNoche_RDSB_Con = [];

//funcion que se ejecutar al dar clic en cada pestana
function cargarSeleccionPestanaRDSB_Con(idPestana) {
    $("#formularioEdicionMontosRDSB_Con").hide();
    $("#btnGuardarMontoScotiabankRDSB_Con").hide();
    $("#btnGuardarMontoScotiabankOtraRDSB_Con").hide();
    $("#btnCerrarMontoTarjetaRDSB_Con").hide();

    $("#txtIdTipoPagoRDSB_Con").hide();
    $("#txtDescTipoPagoRDSB_Con").hide();
    $("#txtDescTipoPagoAdicionalRDSB_Con").hide();


    if (pestanaSeleccionadaRDSB_Con == idPestana) {
        switch (idPestana) {
            case 1 ://SCOTIABANK
                $("#formularioEdicionMontosRDSB_Con").show();
                $("#btnGuardarMontoScotiabankRDSB_Con").show();
                $("#btnCerrarMontoTarjetaRDSB_Con").show();
                $("#txtIdTipoPagoRDSB_Con").show();
                $("#txtDescTipoPagoRDSB_Con").show();
                break;
            case 2 ://SCOTIABANK OTROS
                $("#formularioEdicionMontosRDSB_Con").show();
                $("#btnGuardarMontoScotiabankOtraRDSB_Con").show();
                $("#txtDescTipoPagoAdicionalRDSB_Con").show();
                break;
        }
    }
}

function cargarBancoCtaCtePorBancoRDSB_Con(idBanco) {
    asignarValorAC("#txtIdNumeroCuentaCorrienteRDSB_Con", "#txtNumeroCuentaCorrienteRDSB_Con", "");
    cargaDataAutoComp(convierteListaBancoCtaCteRDSB_Con(
            $.grep(listaBancosEmpresaCtaCteRDSB_Con, function (banco) {
                return banco.idBancoEmpresa.toString() === idBanco.toString();
            })
            ), "#txtIdNumeroCuentaCorrienteRDSB_Con", "#txtNumeroCuentaCorrienteRDSB_Con", "#txtCantidadOperacionesRDSB_Con");
}

function convierteListaBancoCtaCteRDSB_Con(listaBancoCtaCte) {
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

function eliminarMontoTarjetaRDSB_Con() {
    var data = new Object();
    data.fecha = seleccionadoParaEliminacionRDSB_Con.fecha;
    data.idLocalidad = seleccionadoParaEliminacionRDSB_Con.idLocalidad;
    data.localidad = seleccionadoParaEliminacionRDSB_Con.localidad;
    data.idTipoPago = seleccionadoParaEliminacionRDSB_Con.idTipoTarjeta;
    data.tarjeta = seleccionadoParaEliminacionRDSB_Con.tarjeta;
    data.idGrupo = seleccionadoParaEliminacionRDSB_Con.idGrupo;
    data.descGrupo = seleccionadoParaEliminacionRDSB_Con.descGrupo;

    ajaxGeneral("eliminarMontoTarjetas.htm", data,
            function () {
                $("#btnBuscarAsignarRDSB_Con").button('option', 'disabled', true);
                $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', true);
                $(".btnEditarMontoTarjetaRDSB_Con").button('option', 'disabled', true);
                $(".btnEliminarMontoTarjetaRDSB_Con").button('option', 'disabled', true);
                $("#mensajeRegistrarRDSB_Con").html("<span class='lbinfo'>ELIMINANDO MONTOS ...</span>");
                gotoHead();
                $(document.body).css({'cursor': 'wait'});
            }, function (dataRecibida) {
        ejecutarSuccessDefault(dataRecibida, function (msg, data) {
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            $("#btnBuscarAsignarRDSB_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', false);
            $(".btnEditarMontoTarjetaRDSB_Con").button('option', 'disabled', false);
            $(".btnEliminarMontoTarjetaRDSB_Con").button('option', 'disabled', false);

            $("#mensajeRegistrarRDSB_Con").html("<span class='lbinfo'>ACTUALIZANDO ...</span>");
            buscarMontosTarjetasRDSB_Con();
            setTimeout(function () {
                $("#mensajeRegistrarRDSB_Con").html(msg);
            }, 500);

        }, function (msg, dataFracaso) {
            $("#mensajeRegistrarRDSB_Con").html(msg);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            $("#btnBuscarAsignarRDSB_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', false);
            $(".btnEditarMontoTarjetaRDSB_Con").button('option', 'disabled', false);
            $(".btnEliminarMontoTarjetaRDSB_Con").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarRDSB_Con").html(msg);
            $("#btnBuscarAsignarRDSB_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', false);
            $(".btnEditarMontoTarjetaRDSB_Con").button('option', 'disabled', false);
            $(".btnEliminarMontoTarjetaRDSB_Con").button('option', 'disabled', false);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
        });
    }, function () {
    }, function () {
    }
    );
}

function cargarEliminarMontoTarjetaRDSB_Con(indice, idTipoTarjeta) {//Ok
    seleccionadoParaEliminacionRDSB_Con = new Object();
    $("#formularioEdicionMontosRDSB_Con").hide(500);
    $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', false);
    var tabla;
    switch (idTipoTarjeta) {
        case 18:
            tabla = tablaScotiabankRDSB_Con;
            break;
    }
    seleccionadoParaEliminacionRDSB_Con.fecha = tabla[indice].fecha;
    seleccionadoParaEliminacionRDSB_Con.idLocalidad = tabla[indice].idLocalidad;
    seleccionadoParaEliminacionRDSB_Con.localidad = tabla[indice].localidad;
    seleccionadoParaEliminacionRDSB_Con.idTipoTarjeta = tabla[indice].idTipoPago;
    seleccionadoParaEliminacionRDSB_Con.tarjeta = tabla[indice].tipoPago;
    seleccionadoParaEliminacionRDSB_Con.idGrupo = tabla[indice].idGrupo;
    seleccionadoParaEliminacionRDSB_Con.descGrupo = tabla[indice].descGrupo;
    $("#dialog-ConfirmaEliminarMontoRDSB_Con").dialog("open");
}

function cargarMontosTablasRDSB_Con(datos) {//Ok

    var indiceScotiabank = 0;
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
            case 18://SCOTIABANK
                objeto.indice = indiceScotiabank++;
                objeto.editar = (objeto.agregado ? '<button onclick="cargarEliminarMontoTarjetaRDSB_Con(' + objeto.indice + ',' + objeto.idTipoPago + ');" class="btnEliminarMontoTarjetaRDSB_Con" title="Eliminar datos guardados"><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /> </button><button onclick="imprimirMontoTarjetaRDSB_Con(\'' + objeto.fecha + '\',' + objeto.idLocalidad + ',' + objeto.idTipoPago + ',' + objeto.idGrupo + ');" class="btnImprimirMontoTarjetaRDSB_Con" title="Ver datos guardados" ><img src=\u0027imagenes/print_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>' : '<button onclick="editarMontoTarjetaRDSB_Con(' + objeto.indice + ',' + objeto.idTipoPago + ');" class="btnEditarMontoTarjetaRDSB_Con" title="Clic para ingresar datos" ><img src=\u0027imagenes/agregar.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>');
                tablaScotiabankRDSB_Con.push(objeto);
                var objetoRDOtra = clonarObjeto(objeto);
                //Para SCOTIABANK OTRO
                objetoRDOtra.editar = (objetoRDOtra.agregado ? '<button onclick="cargarRecibosScotiabankOtraRDSB_Con(' + objetoRDOtra.indice + ');" class="btnEditarMontoTarjetaRDSB_Con" title="Clic para cargar recibos" >Cargar Recibos</button>' : '');
                tablaScotiabankOtraRDSB_Con.push(objetoRDOtra);
                break;
        }
    }
    $("#tbMontoScotiabankRDSB_Con").clearGridData();
    $("#tbMontoScotiabankRDSB_Con").setDataJQrid(tablaScotiabankRDSB_Con);
    $("#tbMontoScotiabankRDSB_Con").trigger('reloadGrid');

    $("#tbMontoScotiabankOtraRDSB_Con").clearGridData();
    $("#tbMontoScotiabankOtraRDSB_Con").setDataJQrid(tablaScotiabankOtraRDSB_Con);
    $("#tbMontoScotiabankOtraRDSB_Con").trigger('reloadGrid');

    $(".btnEditarMontoTarjetaRDSB_Con").button();
    $(".btnEliminarMontoTarjetaRDSB_Con").button();
    $(".btnImprimirMontoTarjetaRDSB_Con").button();
}


function limpiarCamposMontosRDSB_Con() {
    $("#txtIdLocalidadRDSB_Con").val("");
    $("#txtDescLocalidadRDSB_Con").val("");
    $("#txtFechaRDSB_Con").val("");
    $("#txtIdTipoPagoRDSB_Con").val("");
    $("#txtDescTipoPagoRDSB_Con").val("");
    $("#txtMontoTarjetaRDSB_Con").val("");
    $("#txtImporteBrutoRDSB_Con").val("");
    $("#txtNumeroOperacionRDSB_Con").val("");
    $("#txtImporteNetoRDSB_Con").val("");
    $("#txtFechaAbonoRDSB_Con").val("");
    $("#txtImporteComisionRDSB_Con").val("");
    $("#txtIdBancoRDSB_Con").val("");
    $("#txtDescBancoRDSB_Con").val("");
    $("#txtImporteIGVRDSB_Con").val("");
    $("#txtCantidadOperacionesRDSB_Con").val("");
    $("#txtIdNumeroCuentaCorrienteRDSB_Con").val("");
    $("#txtNumeroCuentaCorrienteRDSB_Con").val("");
    $("#txtImportePortesRDSB_Con").val("");
    $("#txtObservacionesRDSB_Con").val("");
    $("#txtIdGrupoRecaudadorRDSB_Con").val("");
    $("#txtDescGrupoRecaudadorRDSB_Con").val("");
}

//Para tabla primera pestana
function crearTablaScotiabankRDSB_Con(idTabla) {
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
            $(".btnEditarMontoTarjetaRDSB_Con").button();
            $(".btnEliminarMontoTarjetaRDSB_Con").button();
            $(".btnImprimirMontoTarjetaRDSB_Con").button();
        }
    });
}

// Para primera tabla segunda pestana
function crearTablaScotiabankOtraRDSB_Con(idTabla) {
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
            $(".btnEditarMontoTarjetaRDSB_Con").button();
            $(".btnEliminarMontoTarjetaRDSB_Con").button();
            $(".btnImprimirMontoTarjetaRDSB_Con").button();
        }
    });
}

//Para segunda tabla segunda pestana
function crearTablaScotiabankOtra_DiaRDSB_Con(idTabla) {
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
        caption: "PAGOS REGISTRADOS COMO SCOTIABANK",
        sortname: "idRD",
        sororder: "asc",
        grouping: true,
        gridComplete: function () {
            $(".btnEditarMontoTarjetaRDSB_Con").button();
            $(".btnEliminarMontoTarjetaRDSB_Con").button();
            $(".btnImprimirMontoTarjetaRDSB_Con").button();
        }
    });
    $.addFuncBuscar("#" + idTabla);
}

// Para tercera tabla segunda pestana
function crearTablaScotiabankOtra_NocheRDSB_Con(idTabla) {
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
        caption: "PAGOS REGISTRADOS COMO SCOTIABANK NOCHE (DESPUES DE 21:00 HORAS)",
        sortname: "id",
        sororder: "asc",
        grouping: true,
        gridComplete: function () {
            $(".btnEditarMontoTarjetaRDSB_Con").button();
            $(".btnEliminarMontoTarjetaRDSB_Con").button();
            $(".btnImprimirMontoTarjetaRDSB_Con").button();
        }
    });
    $.addFuncBuscar("#" + idTabla);
}

function crearComponentesRegistrarRDSB_Con() { //Ok
    $("#btnBuscarAsignarRDSB_Con").button();
    $("#btnGuardarMontoScotiabankRDSB_Con").button();
    $("#btnGuardarMontoScotiabankOtraRDSB_Con").button();
    $("#btnCerrarMontoTarjetaRDSB_Con").button();
    estilizaBoton("#btnBuscarAsignarRDSB_Con", BTN.BUSCAR);
    estilizaBoton("#btnGuardarMontoScotiabankRDSB_Con", BTN.GUARDAR);
    estilizaBoton("#btnGuardarMontoScotiabankOtraRDSB_Con", BTN.GUARDAR);
    estilizaBoton("#btnCerrarMontoTarjetaRDSB_Con", BTN.CANCELAR);
    crearTablaScotiabankRDSB_Con("tbMontoScotiabankRDSB_Con");
    crearTablaScotiabankOtraRDSB_Con("tbMontoScotiabankOtraRDSB_Con");

    crearTablaScotiabankOtra_DiaRDSB_Con("tbMontoScotiabankOtraDiaRDSB_Con");
    crearTablaScotiabankOtra_NocheRDSB_Con("tbMontoScotiabankOtraNocheRDSB_Con");
}

function asignarEventosRegistrarRDSB_Con() {//Ok
    $("#btnBuscarAsignarRDSB_Con").click(buscarMontosTarjetasRDSB_Con);
    $("#txtIdTipoPagoRDSB_Con").hide();
    $("#txtDescTipoPagoRDSB_Con").hide();
    $("#txtDescTipoPagoAdicionalRDSB_Con").hide();
    $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', false);

    $("#btnGuardarMontoScotiabankRDSB_Con").click(function () {
        var campos = [
            {
                id: "#txtNumeroOperacionRDSB_Con",
                descripcion: "N&Uacute;MERO_OPERACI&Oacute;N"
            },
            {
                id: "#txtImporteBrutoRDSB_Con",
                descripcion: "IMPORTE_BRUTO"
            },
            {
                id: "#txtImporteNetoRDSB_Con",
                descripcion: "IMPORTE_NETO"
            },
            {
                id: "#txtFechaAbonoRDSB_Con",
                descripcion: "FECHA_DE_ABONO"
            },
            {
                id: "#txtImporteComisionRDSB_Con",
                descripcion: "IMPORTE_COMISI&Oacute;N"
            },
            {
                id: "#txtIdBancoRDSB_Con",
                descripcion: "BANCO"
            },
            {
                id: "#txtImporteIGVRDSB_Con",
                descripcion: "IMPORTE_IGV"
            },
            {
                id: "#txtCantidadOperacionesRDSB_Con",
                descripcion: "CANTIDAD_DE_OPERACIONES"
            },
            {
                id: "#txtNumeroCuentaCorrienteRDSB_Con",
                descripcion: "CUENTA_CORRIENTE"
            },
            {
                id: "#txtImportePortesRDSB_Con",
                descripcion: "IMPORTE_PORTES"
            },
            {
                id: "#txtObservacionesRDSB_Con",
                descripcion: "OBSERVACIONES"
            }
        ];
        var mensaje = evaluarCamposVacios(campos, null, true);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeRegistrarRDSB_Con").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
            gotoHead();
        } else {
            $("#dialog-ConfirmaGuardarMontoRDSB_Con").dialog("open");
        }
    });

    $("#btnCerrarMontoTarjetaRDSB_Con").click(function () {
        $("#formularioEdicionMontosRDSB_Con").hide(1000);
        limpiarCamposMontosRDSB_Con();
    });

    $("#txt_fechaParaAsignarRDSB_Con").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function () {
            $("#btnBuscarAsignarRDSB_Con").focus();
        }
    });

    $("#txtFechaAbonoRDSB_Con").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function () {
            $("#txtIdBancoRDSB_Con").focus();
        }
    });
    $("#formularioEdicionMontosRDSB_Con").hide();

    saltoSiguiente("#txtNumeroOperacionRDSB_Con", "#txtFechaAbonoRDSB_Con");
    saltoSiguiente("#txtFechaAbonoRDSB_Con", "#txtIdBancoRDSB_Con");
    saltoSiguiente("#txtIdBancoRDSB_Con", "#txtIdNumeroCuentaCorrienteRDSB_Con");
    saltoSiguiente("#txtIdNumeroCuentaCorrienteRDSB_Con", "#txtCantidadOperacionesRDSB_Con");
    saltoSiguiente("#txtCantidadOperacionesRDSB_Con", "#txtImporteBrutoRDSB_Con");
    saltoSiguiente("#txtImporteBrutoRDSB_Con", "#txtImporteNetoRDSB_Con");
    saltoSiguiente("#txtImporteNetoRDSB_Con", "#txtImporteComisionRDSB_Con");
    saltoSiguiente("#txtImporteComisionRDSB_Con", "#txtImporteIGVRDSB_Con");
    saltoSiguiente("#txtImporteIGVRDSB_Con", "#txtImportePortesRDSB_Con");
    saltoSiguiente("#txtImportePortesRDSB_Con", "#txtObservacionesRDSB_Con");
    saltoSiguiente("#txtObservacionesRDSB_Con", "#btnGuardarMontoScotiabankRDSB_Con");

    $("#btnGuardarMontoScotiabankOtraRDSB_Con").click(function () {
        if (!existenCamposVaciosTarjetaAdicicionalRDSB_Con()) {
            $("#dialog-ConfirmaGuardarMontoOtra_RDSB_Con").dialog("open");
        }
    });
}

function existenCamposVaciosTarjetaAdicicionalRDSB_Con() {//Ok
    var camposVacios = true;
    var campos = [
        {
            id: "#txtNumeroOperacionRDSB_Con",
            descripcion: "N&Uacute;MERO_OPERACI&Oacute;N"
        },
        {
            id: "#txtImporteBrutoRDSB_Con",
            descripcion: "IMPORTE_BRUTO"
        },
        {
            id: "#txtImporteNetoRDSB_Con",
            descripcion: "IMPORTE_NETO"
        },
        {
            id: "#txtFechaAbonoRDSB_Con",
            descripcion: "FECHA_DE_ABONO"
        },
        {
            id: "#txtImporteComisionRDSB_Con",
            descripcion: "IMPORTE_COMISI&Oacute;N"
        },
        {
            id: "#txtIdBancoRDSB_Con",
            descripcion: "BANCO"
        },
        {
            id: "#txtImporteIGVRDSB_Con",
            descripcion: "IMPORTE_IGV"
        },
        {
            id: "#txtCantidadOperacionesRDSB_Con",
            descripcion: "CANTIDAD_DE_OPERACIONES"
        },
        {
            id: "#txtNumeroCuentaCorrienteRDSB_Con",
            descripcion: "CUENTA_CORRIENTE"
        },
        {
            id: "#txtImportePortesRDSB_Con",
            descripcion: "IMPORTE_PORTES"
        },
        {
            id: "#txtObservacionesRDSB_Con",
            descripcion: "OBSERVACIONES"
        },
        {
            id: "#txtIdGrupoRecaudadorRDSB_Con",
            descripcion: "GRUPO"
        }
    ];
    var mensaje = evaluarCamposVacios(campos, null, true);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeRegistrarRDSB_Con").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        gotoHead();
    } else {
        camposVacios = false;
    }
    return camposVacios;
}

function buscarMontosTarjetasRDSB_Con() { //Ok
    tablaScotiabankRDSB_Con = [];
    tablaScotiabankOtraRDSB_Con = [];

    tablaRecibosScotiabankOtraDia_RDSB_Con = [];
    tablaRecibosScotiabankOtraNoche_RDSB_Con = [];
    $("#tbMontoScotiabankRDSB_Con").clearGridData();
    $("#tbMontoScotiabankOtraRDSB_Con").clearGridData();
    $("#tbMontoScotiabankOtraDiaRDSB_Con").clearGridData();
    $("#tbMontoScotiabankOtraNocheRDSB_Con").clearGridData();

    limpiarCamposMontosRDSB_Con();
    var data = new Object();
    var fecha = esn($.trim($("#txt_fechaParaAsignarRDSB_Con").val()));

    if (fecha != null) {
        data.fecha = fecha;
        ajaxGeneral("buscarMontosScotiabank.htm", data, function () {
            $("#mensajeRegistrarRDSB_Con").html("<span class='lbinfo'>CARGANDO MONTOS DE SCOTIABANK...</span>");
            $("#btnBuscarAsignarRDSB_Con").button('option', 'disabled', true);
            gotoHead();
            $(document.body).css({'cursor': 'wait'});
        }, function (datar) {
            ejecutarSuccessDefault(datar, function (msg, data) {
                var datajson = JSON.parse(decodificaHtml(datar));
                var datos = JSON.parse(datajson.data);
                if (datos != "") {
                    cargarMontosTablasRDSB_Con(datos);
                    $("#mensajeRegistrarRDSB_Con").html("<span class='lbinfo2'>SE CARGARON MONTOS DE SCOTIABANK CORRECTAMENTE</span>");
                } else {
                    $("#txt_fechaParaAsignarRDSB_Con").focus();
                    $("#mensajeRegistrarRDSB_Con").html("<span class='lbFracaso'>" + datajson.mensaje + "</span>");
                    gotoHead();
                }
                $("#btnBuscarAsignarRDSB_Con").button('option', 'disabled', false);

            }, function (msg) {
                $("#mensajeRegistrarRDSB_Con").html(msg);
                $("#btnBuscarAsignarRDSB_Con").button('option', 'disabled', false);

            }, function (msg) {
                $("#mensajeRegistrarRDSB_Con").html(msg);
                $("#btnBuscarAsignarRDSB_Con").button('option', 'disabled', false);
            });
        }, function () {

        }, function () {
            $(document.body).css({'cursor': 'default'});
        });
    } else {
        $("#mensajeRegistrarRDSB_Con").html("<span class='lbFracaso'>DEBE INGRESAR FECHA</span>");
        $("#txt_fechaParaAsignarRDSB_Con").focus();
    }

}

function guardarMontoScotiabankRDSB_Con() {
    var data = new Object();
    data.fecha = esn($.trim($("#txtFechaRDSB_Con").val()));
    data.idLocalidad = esn($.trim($("#txtIdLocalidadRDSB_Con").val()));
    data.localidad = esn($.trim($("#txtDescLocalidadRDSB_Con").val()));
    data.idTipoPago = esn($.trim($("#txtIdTipoPagoRDSB_Con").val()));
    data.tarjeta = esn($.trim($("#txtDescTipoPagoRDSB_Con").val()));
    data.monto = esn($.trim($("#txtMontoTarjetaRDSB_Con").val()));
    data.importeBruto = esn($.trim($("#txtImporteBrutoRDSB_Con").val()));
    data.numeroOperacion = esn($.trim($("#txtNumeroOperacionRDSB_Con").val()));
    data.importeNeto = esn($.trim($("#txtImporteNetoRDSB_Con").val()));
    data.fechaAbono = esn($.trim($("#txtFechaAbonoRDSB_Con").val()));
    data.importeComision = esn($.trim($("#txtImporteComisionRDSB_Con").val()));
    data.idBanco = esn($.trim($("#txtIdBancoRDSB_Con").val()));
    data.importeIGV = esn($.trim($("#txtImporteIGVRDSB_Con").val()));
    data.numeroCuentaCorriente = esn($.trim($("#txtNumeroCuentaCorrienteRDSB_Con").val()));
    data.importePortes = esn($.trim($("#txtImportePortesRDSB_Con").val()));
    data.observaciones = esn($.trim($("#txtObservacionesRDSB_Con").val()));
    data.cantidadDeOperaciones = esn($.trim($("#txtCantidadOperacionesRDSB_Con").val()));
    data.idGrupo = esn($.trim($("#txtIdGrupoRecaudadorRDSB_Con").val()));
    data.descGrupo = esn($.trim($("#txtDescGrupoRecaudadorRDSB_Con").val()));

    //desde aqui se envian datos
    ajaxGeneral("guardarMontoTarjetas.htm", data,
            function () {
                $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', true);
                $("#btnCerrarMontoTarjetaRDSB_Con").button('option', 'disabled', true);
                $("#btnBuscarAsignarRDSB_Con").button('option', 'disabled', true);
                $("#mensajeRegistrarRDSB_Con").html("<span class='lbinfo'>GUARDANDO MONTOS ...</span>");
                gotoHead();
                $(document.body).css({'cursor': 'wait'});
            }, function (dataRecibida) {
        ejecutarSuccessDefault(dataRecibida, function (msg, data) {

            $("#btnCerrarMontoTarjetaRDSB_Con").button('option', 'disabled', false);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            $("#btnBuscarAsignarRDSB_Con").button('option', 'disabled', false);

            $("#mensajeRegistrarRDSB_Con").html("<span class='lbinfo'>ACTUALIZANDO ...</span>");
            buscarMontosTarjetasRDSB_Con();

            setTimeout(function () {
                $("#mensajeRegistrarRDSB_Con").html(msg);
            }, 500);

        }, function (msg, dataFracaso) {
            $("#mensajeRegistrarRDSB_Con").html(msg);
            $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', false);
            $("#btnCerrarMontoTarjetaRDSB_Con").button('option', 'disabled', false);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            $("#btnBuscarAsignarRDSB_Con").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarRDSB_Con").html(msg);
            $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', false);
            $("#btnCerrarMontoTarjetaRDSB_Con").button('option', 'disabled', false);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            $("#btnBuscarAsignarRDSB_Con").button('option', 'disabled', false);
        });
    }, function () {
    }, function () {
    }
    );
    //fin de envio de datos
}

function imprimirMontoTarjetaRDSB_Con(fecha, idLocalidad, idTipoPago, idGrupo) {

    $.download('imprimirDepositoComercialTarjetaVoucher.htm', 'filename=reporte&format=pdf&fecha=' + fecha + '&idLocalidad=' + idLocalidad + '&idTipoPago=' + idTipoPago + '&idGrupo=' + idGrupo, "btnImprimirMontoTarjetaRDSB_Con", "mensajeRegistrarRDSB_Con", "DESCARGANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL DESCARGAR REPORTE");
}
//Cargamos los recibos de Scotiabank
function cargarRecibosScotiabankOtraRDSB_Con(indice) {
    var idTipoTarjeta = 18;
    var fecha = tablaScotiabankOtraRDSB_Con[indice].fecha;
    var idLocalidad = tablaScotiabankOtraRDSB_Con[indice].idLocalidad;
    var localidad = tablaScotiabankOtraRDSB_Con[indice].localidad;
    var idGrupo = tablaScotiabankOtraRDSB_Con[indice].idGrupo;
    var descGrupo = tablaScotiabankOtraRDSB_Con[indice].descGrupo;
    $("#txtDescTipoPagoAdicionalRDSB_Con").show();
    tablaRecibosScotiabankOtraDia_RDSB_Con = [];
    tablaRecibosScotiabankOtraNoche_RDSB_Con = [];
    pestanaSeleccionadaRDSB_Con = 2;
    $("#txtDescTipoPagoAdicionalRDSB_Con").val("SCOTIABANK NOCHE");
    saltoSiguiente("#txtObservacionesRDSB_Con", "#btnGuardarMontoScotiabankOtraRDSB_Con");

    var data = new Object();
    data.fecha = fecha;
    data.idLocalidad = idLocalidad;

    ajaxGeneral("buscarRecibosScotiabank.htm", data, function () {
        $("#mensajeRegistrarRDSB_Con").html("<span class='lbinfo'>CARGANDO RECIBOS REGISTRADOS COMO SCOTIABANK...</span>");
        $(".btnEditarMontoTarjetaRDSB_Con").button('option', 'disabled', true);
        gotoHead();
        $(document.body).css({'cursor': 'wait'});
        $("#tbMontoScotiabankOtraDiaRDSB_Con").clearGridData();
        $("#tbMontoScotiabankOtraNocheRDSB_Con").clearGridData();
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            var datajson = JSON.parse(decodificaHtml(datar));
            var datos = JSON.parse(datajson.data);
            console.log(datos);
            if (datos != "") {
                cargarRecibosScotiabankRDSB_Con(datos);
                $("#mensajeRegistrarRDSB_Con").html("<span class='lbinfo2'>SE CARGARON RECIBOS CORRECTAMENTE</span>");
            } else {
                $("#mensajeRegistrarRDSB_Con").html("<span class='lbFracaso'>" + datajson.mensaje + "</span>");
                gotoHead();
            }
            buscarDepositoComercialVouchersTarjetaAdicionalRDSB_Con(fecha, idLocalidad, localidad, idTipoTarjeta, 8, idGrupo, descGrupo);//agregado
            $(".btnEditarMontoTarjetaRDSB_Con").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarRDSB_Con").html(msg);
            $(".btnEditarMontoTarjetaRDSB_Con").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarRDSB_Con").html(msg);
            $(".btnEditarMontoTarjetaRDSB_Con").button('option', 'disabled', false);
        });
    }, function () {
    }, function () {
        $(document.body).css({'cursor': 'default'});
    });
}

function cargarRecibosScotiabankRDSB_Con(datos) {//Ok
    var indiceDia = 0;
    var indiceNoche = 0;
    for (var i = 0; i < datos.length; i++) {
        var objeto = new Object();
        objeto.idRD = datos[i].idRD;
        objeto.suministro = datos[i].suministro;
        objeto.recibo = datos[i].recibo;
        objeto.monto = datos[i].monto;
        objeto.hora = datos[i].hora;
        if (datos[i].id_tarjeta_adicional == '8') {//OTRA
            objeto.id = indiceNoche++;
            objeto.editar = ('<button onclick="quitarDeTablaRecibosScotiabankNocheRDSB_Con(' + objeto.id + ');" class="btnEditarMontoTarjetaRDSB_Con" title="Clic para ingresar datos" >Pasar a DIA</button>');
            tablaRecibosScotiabankOtraNoche_RDSB_Con.push(objeto);
        } else {//DIA
            objeto.id = indiceDia++;
            objeto.editar = ('<button onclick="agregarEnTablaRecibosScotiabankNocheRDSB_Con(' + objeto.id + ');" class="btnEditarMontoTarjetaRDSB_Con" title="Clic para ingresar datos" >Pasar a NOCHE</button>');
            tablaRecibosScotiabankOtraDia_RDSB_Con.push(objeto);
        }
    }
    $("#tbMontoScotiabankOtraDiaRDSB_Con").clearGridData();
    $("#tbMontoScotiabankOtraDiaRDSB_Con").setDataJQrid(tablaRecibosScotiabankOtraDia_RDSB_Con);
    $("#tbMontoScotiabankOtraDiaRDSB_Con").trigger('reloadGrid');

    $("#tbMontoScotiabankOtraNocheRDSB_Con").clearGridData();
    $("#tbMontoScotiabankOtraNocheRDSB_Con").setDataJQrid(tablaRecibosScotiabankOtraNoche_RDSB_Con);
    $("#tbMontoScotiabankOtraNocheRDSB_Con").trigger('reloadGrid');

}

function agregarEnTablaRecibosScotiabankNocheRDSB_Con(id) {
    var objeto = clonarObjeto(tablaRecibosScotiabankOtraDia_RDSB_Con[id]);
    tablaRecibosScotiabankOtraNoche_RDSB_Con.push(objeto);
    tablaRecibosScotiabankOtraDia_RDSB_Con.splice(id, 1);
    actualizarIndexadoRecibosVisanetRDSB_Con();
}

function quitarDeTablaRecibosScotiabankNocheRDSB_Con(id) {
    var objeto = clonarObjeto(tablaRecibosScotiabankOtraNoche_RDSB_Con[id]);
    tablaRecibosScotiabankOtraDia_RDSB_Con.push(objeto);
    tablaRecibosScotiabankOtraNoche_RDSB_Con.splice(id, 1);
    actualizarIndexadoRecibosVisanetRDSB_Con();
}

function actualizarIndexadoRecibosVisanetRDSB_Con() {
//Actualizamos dia 
    var indiceDia = 0;
    for (var i in tablaRecibosScotiabankOtraDia_RDSB_Con) {
        tablaRecibosScotiabankOtraDia_RDSB_Con[i].id = indiceDia++;
        tablaRecibosScotiabankOtraDia_RDSB_Con[i].editar = '<button onclick="agregarEnTablaRecibosScotiabankNocheRDSB_Con(' + tablaRecibosScotiabankOtraDia_RDSB_Con[i].id + ');" class="btnEditarMontoTarjetaRDSB_Con" title="Clic para ingresar datos" >Pasar a NOCHE</button>';
    }
    $("#tbMontoScotiabankOtraDiaRDSB_Con").clearGridData();
    $("#tbMontoScotiabankOtraDiaRDSB_Con").setDataJQrid(tablaRecibosScotiabankOtraDia_RDSB_Con);
    $("#tbMontoScotiabankOtraDiaRDSB_Con").trigger('reloadGrid');
//Actualizamos noche
    var indiceNoche = 0;
    var sumaMontos = 0;
    for (var i in tablaRecibosScotiabankOtraNoche_RDSB_Con) {
        tablaRecibosScotiabankOtraNoche_RDSB_Con[i].id = indiceNoche++;
        tablaRecibosScotiabankOtraNoche_RDSB_Con[i].editar = '<button onclick="quitarDeTablaRecibosScotiabankNocheRDSB_Con(' + tablaRecibosScotiabankOtraNoche_RDSB_Con[i].id + ');" class="btnEditarMontoTarjetaRDSB_Con" title="Clic para ingresar datos" >Pasar a DIA</button>';
        sumaMontos = sumaMontos + tablaRecibosScotiabankOtraNoche_RDSB_Con[i].monto;
    }
    $("#txtMontoTarjetaRDSB_Con").val(sumaMontos.toFixed(2));
    $("#tbMontoScotiabankOtraNocheRDSB_Con").clearGridData();
    $("#tbMontoScotiabankOtraNocheRDSB_Con").setDataJQrid(tablaRecibosScotiabankOtraNoche_RDSB_Con);
    $("#tbMontoScotiabankOtraNocheRDSB_Con").trigger('reloadGrid');
}

//busca los montos de tarjeta adicional agregados
function buscarDepositoComercialVouchersTarjetaAdicionalRDSB_Con(fecha, idLocalidad, localidad, idTipoTarjeta, idTarjetaAdicional, idGrupo, descGrupo) {
    limpiarCamposMontosRDSB_Con();
    $("#txtIdLocalidadRDSB_Con").val(idLocalidad);
    $("#txtDescLocalidadRDSB_Con").val(localidad);
    $("#txtFechaRDSB_Con").val(fecha);
    $("#txtIdTipoPagoRDSB_Con").val(idTipoTarjeta);
    $("#txtDescTipoPagoRDSB_Con").val("SCOTIABANK");
    $("#txtMontoTarjetaRDSB_Con").val(0);
    $("#txtIdGrupoRecaudadorRDSB_Con").val(idGrupo);
    $("#txtDescGrupoRecaudadorRDSB_Con").val(descGrupo);
    $("#formularioEdicionMontosRDSB_Con").show();
    $("#btnCerrarMontoTarjetaRDSB_Con").hide();

    $("#btnGuardarMontoScotiabankRDSB_Con").hide();
    $("#btnGuardarMontoScotiabankOtraRDSB_Con").hide();
    switch (idTarjetaAdicional) {
        case 8:
            $("#btnGuardarMontoScotiabankOtraRDSB_Con").show();
            break;
    }
    var data = new Object();
    data.fecha = fecha;
    data.idLocalidad = idLocalidad;
    data.idTipoTarjeta = idTipoTarjeta;
    data.idTarjetaAdicional = idTarjetaAdicional;
    data.idGrupo = idGrupo;

    ajaxGeneral("buscarDepositoComercialVouchersTarjetaAdicional.htm", data, function () {
        $("#mensajeRegistrarRDSB_Con").html("<span class='lbinfo'>CARGANDO MONTOS GUARDADOS...</span>");
        gotoHead();
        $(document.body).css({'cursor': 'wait'});
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            var datajson = JSON.parse(decodificaHtml(datar));
            var datos = JSON.parse(datajson.data);
            if (datos != "") {
                cargarMontosTarjetaAdicionalRDSB_Con(datos);
                $("#mensajeRegistrarRDSB_Con").html("<span class='lbinfo2'>SE CARGARON RECIBOS CORRECTAMENTE</span>");
            } else {
                $("#txt_fechaParaAsignarRDSB_Con").focus();
                $("#mensajeRegistrarRDSB_Con").html("<span class='lbFracaso'>" + datajson.mensaje + "</span>");
                gotoHead();
            }
            $("#btnBuscarAsignarRDSB_Con").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarRDSB_Con").html(msg);
            $("#btnBuscarAsignarRDSB_Con").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarRDSB_Con").html(msg);
            $("#btnBuscarAsignarRDSB_Con").button('option', 'disabled', false);
        });
    }, function () {
    }, function () {
        $(document.body).css({'cursor': 'default'});
    });
}

function editarMontoTarjetaRDSB_Con(indice, idTipoTarjeta) {
    $("#formularioEdicionMontosRDSB_Con").show(1000);
    $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', false);

    $("#btnGuardarMontoScotiabankRDSB_Con").show();
    $("#btnCerrarMontoTarjetaRDSB_Con").show();
    $("#btnGuardarMontoScotiabankOtraRDSB_Con").hide();

    $("#txtIdTipoPagoRDSB_Con").show();
    $("#txtDescTipoPagoRDSB_Con").show();
    saltoSiguiente("#txtObservacionesRDSB_Con", "#btnGuardarMontoScotiabankRDSB_Con");
    var tabla;
    switch (idTipoTarjeta) {
        case 18:
            tabla = tablaScotiabankRDSB_Con;
            pestanaSeleccionadaRDSB_Con = 1;
            break;
    }
    limpiarCamposMontosRDSB_Con();
    $("#txtIdLocalidadRDSB_Con").val(tabla[indice].idLocalidad);
    $("#txtDescLocalidadRDSB_Con").val(tabla[indice].localidad);
    $("#txtFechaRDSB_Con").val(tabla[indice].fecha);
    $("#txtIdTipoPagoRDSB_Con").val(tabla[indice].idTipoPago);
    $("#txtDescTipoPagoRDSB_Con").val(tabla[indice].tipoPago);
    $("#txtMontoTarjetaRDSB_Con").val(tabla[indice].monto);
    $("#txtIdGrupoRecaudadorRDSB_Con").val(tabla[indice].idGrupo);
    $("#txtDescGrupoRecaudadorRDSB_Con").val(tabla[indice].descGrupo);
    setTimeout(function () {
        $("#txtNumeroOperacionRDSB_Con").focus();
    }, 500);
}

function cargarMontosTarjetaAdicionalRDSB_Con(datos) {

    $("#txtMontoTarjetaRDSB_Con").val(datos.monto);
    $("#txtImporteBrutoRDSB_Con").val(datos.importeBruto);
    $("#txtNumeroOperacionRDSB_Con").val(datos.numeroOperacion);
    $("#txtImporteNetoRDSB_Con").val(datos.importeNeto);
    $("#txtFechaAbonoRDSB_Con").val(datos.fechaAbono);
    $("#txtImporteComisionRDSB_Con").val(datos.importeComision);
    asignarValorAC("#txtIdBancoRDSB_Con", "#txtDescBancoRDSB_Con", datos.idEmpresa);
    cargarBancoCtaCtePorBancoRDSB_Con(datos.idEmpresa);
//    $("#txtIdBancoRDSB_Con").val(datos.idEmpresa);
//    $("#txtDescBancoRDSB_Con").val(datos.);
    $("#txtImporteIGVRDSB_Con").val(datos.importeIGV);
    $("#txtCantidadOperacionesRDSB_Con").val(datos.cantidadOperaciones);
//    $("#txtIdNumeroCuentaCorrienteRDSB_Con").val(datos.cuentaCorriente);
    $("#txtNumeroCuentaCorrienteRDSB_Con").val(datos.cuentaCorriente);
    $("#txtImportePortesRDSB_Con").val(datos.importePortes);
    $("#txtObservacionesRDSB_Con").val(datos.observaciones);
}

function guardarMontosTarjetaAdicionalRDSB_Con(idTarjetaAdicional) {
    var data = new Object();
    data.fecha = esn($.trim($("#txtFechaRDSB_Con").val()));
    data.idLocalidad = esn($.trim($("#txtIdLocalidadRDSB_Con").val()));
    data.localidad = esn($.trim($("#txtDescLocalidadRDSB_Con").val()));
    data.idTipoPago = esn($.trim($("#txtIdTipoPagoRDSB_Con").val()));
    data.tarjeta = esn($.trim($("#txtDescTipoPagoRDSB_Con").val()));
    data.monto = esn($.trim($("#txtMontoTarjetaRDSB_Con").val()));
    data.importeBruto = esn($.trim($("#txtImporteBrutoRDSB_Con").val()));
    data.numeroOperacion = esn($.trim($("#txtNumeroOperacionRDSB_Con").val()));
    data.importeNeto = esn($.trim($("#txtImporteNetoRDSB_Con").val()));
    data.fechaAbono = esn($.trim($("#txtFechaAbonoRDSB_Con").val()));
    data.importeComision = esn($.trim($("#txtImporteComisionRDSB_Con").val()));
    data.idBanco = esn($.trim($("#txtIdBancoRDSB_Con").val()));
    data.importeIGV = esn($.trim($("#txtImporteIGVRDSB_Con").val()));
    data.numeroCuentaCorriente = esn($.trim($("#txtNumeroCuentaCorrienteRDSB_Con").val()));
    data.importePortes = esn($.trim($("#txtImportePortesRDSB_Con").val()));
    data.observaciones = esn($.trim($("#txtObservacionesRDSB_Con").val()));
    data.cantidadDeOperaciones = esn($.trim($("#txtCantidadOperacionesRDSB_Con").val()));
    data.idTarjetaAdicional = idTarjetaAdicional;
    data.parametrosTarjeta = (JSON.stringify(tablaRecibosScotiabankOtraDia_RDSB_Con));
    data.parametrosAdicional = (JSON.stringify(tablaRecibosScotiabankOtraNoche_RDSB_Con));
    data.idGrupo = $("#txtIdGrupoRecaudadorRDSB_Con").val();
    //desde aqui se envian datos
    ajaxGeneral("guardarMontoTarjetaAdicional.htm", data,
            function () {
                $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', true);
                $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', true);
                $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', true);
                $("#btnGuardarMontoVisaNetNocheRDSB_Con").button('option', 'disabled', true);
                $("#btnCerrarMontoTarjetaRDSB_Con").button('option', 'disabled', true);
                $("#btnBuscarAsignarRDSB_Con").button('option', 'disabled', true);
                $("#mensajeRegistrarRDSB_Con").html("<span class='lbinfo'>GUARDANDO MONTOS ...</span>");
                gotoHead();
                $(document.body).css({'cursor': 'wait'});
            }, function (dataRecibida) {
        ejecutarSuccessDefault(dataRecibida, function (msg, data) {
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoVisaNetNocheRDSB_Con").button('option', 'disabled', false);
            $("#btnCerrarMontoTarjetaRDSB_Con").button('option', 'disabled', false);
            $("#btnBuscarAsignarRDSB_Con").button('option', 'disabled', false);

            $("#mensajeRegistrarRDSB_Con").html("<span class='lbinfo'>ACTUALIZANDO ...</span>");
            // buscarMontosTarjetasRDSB_Con();

            setTimeout(function () {
                $("#mensajeRegistrarRDSB_Con").html(msg);
            }, 500);
        }, function (msg, dataFracaso) {
            $("#mensajeRegistrarRDSB_Con").html(msg);
            $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoVisaNetNocheRDSB_Con").button('option', 'disabled', false);
            $("#btnCerrarMontoTarjetaRDSB_Con").button('option', 'disabled', false);
            $("#btnBuscarAsignarRDSB_Con").button('option', 'disabled', false);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
        }, function (msg) {
            $("#mensajeRegistrarRDSB_Con").html(msg);
            $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoScotiabankRDSB_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoVisaNetNocheRDSB_Con").button('option', 'disabled', false);
            $("#btnCerrarMontoTarjetaRDSB_Con").button('option', 'disabled', false);
            $("#btnBuscarAsignarRDSB_Con").button('option', 'disabled', false);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
        });
    }, function () {
    }, function () {
    }
    );
}