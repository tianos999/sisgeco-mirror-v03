var seleccionadoParaEliminacionAMT_Con = null;
var listaBancosEmpresaCtaCte = null;
var pestanaSeleccionadaAMT_Con = 0;
var idGrupoRecaudador_VISANET = 3;

function inicializar_cob_registrarAMT_Con(listaBancosEmpresa, listaBancosEmpresaCtaCteAMT) {
    listaBancosEmpresaCtaCte = JSON.parse(listaBancosEmpresaCtaCteAMT);

    $("#tabsRegistrarAMT_Con").tabs('select', 0);
    /*
     $("#tabsRegistrarAMT_Con").tabs({
     //enabled: [1,2,3,4,5]
     // disabled: [1,2,3,4,5]
     });*/
    //$("#tabsRegistrarAMT_Con").tabs({disabled: [1]});
    $("#tabsRegistrarAMT_Con").tabs({enabled: [1, 2]});
    crearComponentesRegistrarAMT_Con();
    asignarEventosRegistrarAMT_Con();
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMontoAMT_Con", null,
            function () {
                guardarMontoTarjetaAMT_Con();
            },
            null, "&#191; DESEA GUARDAR LOS DATOS INGRESADOS?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaEliminarMontoAMT_Con", null,
            function () {
                eliminarMontoTarjetaAMT_Con();
            },
            null, "&#191; DESEA ELIMINAR LOS DATOS GUARDADOS?");

    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMontoAE_AMT_Con", null,
            function () {
                guardarMontosTarjetaAdicionalAMT_Con(14, 1);
            },
            null, "&#191; DESEA GUARDAR LOS DATOS INGRESADOS?");

    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMontoDC_AMT_Con", null,
            function () {
                guardarMontosTarjetaAdicionalAMT_Con(14, 2);
            },
            null, "&#191; DESEA GUARDAR LOS DATOS INGRESADOS?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMontoVN_AMT_Con", null,
            function () {
                guardarMontosTarjetaAdicionalAMT_Con(13, 5);
            },
            null, "&#191; DESEA GUARDAR LOS DATOS INGRESADOS?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMontoOtra_AMT_Con", null,
            function () {
                guardarMontosTarjetaAdicionalAMT_Con(14, 4);
            }, null, "&#191; DESEA GUARDAR LOS DATOS INGRESADOS?");

    cargaDataAutoComp(JSON.parse(listaBancosEmpresa), "#txtIdBancoAMT_Con", "#txtDescBancoAMT_Con", "#txtNumeroCuentaCorrienteAMT_Con");

    cargaDataAutoComp(JSON.parse(listaBancosEmpresa), "#txtIdBancoAMT_Con", "#txtDescBancoAMT_Con", "#txtIdNumeroCuentaCorrienteAMT_Con", function (idBanco) {
        cargarBancoCtaCtePorBancoATM_Con(idBanco);
        $("#txtIdNumeroCuentaCorrienteAMT_Con").focus();
        //maskInputNumOperacionRV_Rec(idBanco);
    }, 1, null, function () {
        getListaBancosEmpresa("#txtIdBancoAMT_Con", "#txtDescBancoAMT_Con", "#txtIdNumeroCuentaCorrienteAMT_Con", function (idBanco) {
            cargarBancoCtaCtePorBancoATM_Con(idBanco);
            //maskInputNumOperacionRV_Rec(idBanco);
        });
    });


}
var tablaVisaAMT_Con = [];//tabla 1
var tablaMastercardAMT_Con = [];//tabla 1
var tablaDinersClubAMT_Con = [];//tabla 1
var tablaAmericanExpressAMT_Con = [];//tabla 1
//Para visanet
var tablaVisaNetAMT_Con = []; //tabla 1
var tablaRecibosVisanetDia_AMT_Con = [];
var tablaRecibosVisanetNoche_AMT_Con = [];
//Para otra
var tablaOtraAMT_Con = [];

//funcion que se ejecutar al dar clic en cada pestana
function cargarSeleccionPestanaAMT_Con(idPestana) {
    $("#formularioEdicionMontosAMT_Con").hide();
    $("#btnGuardarMontoAmericanExpressAMT_Con").hide();
    $("#btnGuardarMontoDinersClubAMT_Con").hide();
    $("#btnGuardarMontoOtraAMT_Con").hide();
    $("#btnGuardarMontoTarjetaAMT_Con").hide();
    $("#btnGuardarMontoVisaNetNocheAMT_Con").hide();
    $("#btnCerrarMontoTarjetaAMT_Con").hide();

    $("#txtIdTipoPagoAMT_Con").hide();
    $("#txtDescTipoPagoAMT_Con").hide();
    $("#txtDescTipoPagoAdicionalAMT_Con").hide();


    if (pestanaSeleccionadaAMT_Con == idPestana) {
        switch (idPestana) {
            case 1 ://VISA
            case 2 ://MASTERCARD
                $("#formularioEdicionMontosAMT_Con").show();
                $("#btnGuardarMontoTarjetaAMT_Con").show();
                $("#btnCerrarMontoTarjetaAMT_Con").show();
                $("#txtIdTipoPagoAMT_Con").show();
                $("#txtDescTipoPagoAMT_Con").show();
                break;
            case 3 ://AMERICAN EXPRESS
                $("#formularioEdicionMontosAMT_Con").show();
                $("#btnGuardarMontoAmericanExpressAMT_Con").show();
                $("#txtDescTipoPagoAdicionalAMT_Con").show();
                break;
            case 4 ://DINERS CLUB    
                $("#formularioEdicionMontosAMT_Con").show();
                $("#btnGuardarMontoDinersClubAMT_Con").show();
                $("#txtDescTipoPagoAdicionalAMT_Con").show();
                break;
            case 5://VISANET (NOCHE)
                $("#formularioEdicionMontosAMT_Con").show();
                $("#btnGuardarMontoVisaNetNocheAMT_Con").show();
                $("#txtDescTipoPagoAdicionalAMT_Con").show();
                break;
            case 6 ://OTRA MASTERCARD
                $("#formularioEdicionMontosAMT_Con").show();
                $("#btnGuardarMontoOtraAMT_Con").show();
                $("#txtDescTipoPagoAdicionalAMT_Con").show();
                break;
        }
    }
}

function cargarBancoCtaCtePorBancoATM_Con(idBanco) {
    asignarValorAC("#txtIdNumeroCuentaCorrienteAMT_Con", "#txtNumeroCuentaCorrienteAMT_Con", "");
    cargaDataAutoComp(convierteListaBancoCtaCteATM_Con(
            $.grep(listaBancosEmpresaCtaCte, function (banco) {
                return banco.idBancoEmpresa.toString() === idBanco.toString();
            })
            ), "#txtIdNumeroCuentaCorrienteAMT_Con", "#txtNumeroCuentaCorrienteAMT_Con", "#txtCantidadOperacionesAMT_Con");
}

function convierteListaBancoCtaCteATM_Con(listaBancoCtaCte) {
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

function eliminarMontoTarjetaAMT_Con() {
    var data = new Object();
    data.fecha = seleccionadoParaEliminacionAMT_Con.fecha;
    data.idLocalidad = seleccionadoParaEliminacionAMT_Con.idLocalidad;
    data.localidad = seleccionadoParaEliminacionAMT_Con.localidad;
    data.idTipoPago = seleccionadoParaEliminacionAMT_Con.idTipoTarjeta;
    data.tarjeta = seleccionadoParaEliminacionAMT_Con.tarjeta;
    data.idGrupo = seleccionadoParaEliminacionAMT_Con.idGrupo;
    data.descGrupo = seleccionadoParaEliminacionAMT_Con.descGrupo;

    ajaxGeneral("eliminarMontoTarjetas.htm", data,
            function () {
                $("#btnBuscarAsignarAMT_Con").button('option', 'disabled', true);
                $("#btnGuardarMontoTarjetaAMT_Con").button('option', 'disabled', true);
                $(".btnEditarMontoTarjetaAMT_Con").button('option', 'disabled', true);
                $(".btnEliminarMontoTarjetaAMT_Con").button('option', 'disabled', true);
                $("#mensajeRegistrarAMT_Con").html("<span class='lbinfo'>ELIMINANDO MONTOS ...</span>");
                gotoHead();
                $(document.body).css({'cursor': 'wait'});
            }, function (dataRecibida) {
        ejecutarSuccessDefault(dataRecibida, function (msg, data) {
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            $("#btnBuscarAsignarAMT_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoTarjetaAMT_Con").button('option', 'disabled', false);
            $(".btnEditarMontoTarjetaAMT_Con").button('option', 'disabled', false);
            $(".btnEliminarMontoTarjetaAMT_Con").button('option', 'disabled', false);

            $("#mensajeRegistrarAMT_Con").html("<span class='lbinfo'>ACTUALIZANDO ...</span>");
            buscarMontosTarjetasAMT_Con();
            setTimeout(function () {
                $("#mensajeRegistrarAMT_Con").html(msg);
            }, 500);

        }, function (msg, dataFracaso) {
            $("#mensajeRegistrarAMT_Con").html(msg);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            $("#btnBuscarAsignarAMT_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoTarjetaAMT_Con").button('option', 'disabled', false);
            $(".btnEditarMontoTarjetaAMT_Con").button('option', 'disabled', false);
            $(".btnEliminarMontoTarjetaAMT_Con").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarAMT_Con").html(msg);
            $("#btnBuscarAsignarAMT_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoTarjetaAMT_Con").button('option', 'disabled', false);
            $(".btnEditarMontoTarjetaAMT_Con").button('option', 'disabled', false);
            $(".btnEliminarMontoTarjetaAMT_Con").button('option', 'disabled', false);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
        });
    }, function () {
    }, function () {
    }
    );
}

function cargarEliminarMontoTarjetaAMT_Con(indice, idTipoTarjeta) {
    seleccionadoParaEliminacionAMT_Con = new Object();
    $("#formularioEdicionMontosAMT_Con").hide(500);
    $("#btnGuardarMontoTarjetaAMT_Con").button('option', 'disabled', false);
    var tabla;
    switch (idTipoTarjeta) {
        case 13:
            tabla = tablaVisaAMT_Con;
            break;
        case 14:
            tabla = tablaMastercardAMT_Con;
            break;
    }
    seleccionadoParaEliminacionAMT_Con.fecha = tabla[indice].fecha;
    seleccionadoParaEliminacionAMT_Con.idLocalidad = tabla[indice].idLocalidad;
    seleccionadoParaEliminacionAMT_Con.localidad = tabla[indice].localidad;
    seleccionadoParaEliminacionAMT_Con.idTipoTarjeta = tabla[indice].idTipoPago;
    seleccionadoParaEliminacionAMT_Con.tarjeta = tabla[indice].tipoPago;
    seleccionadoParaEliminacionAMT_Con.idGrupo = tabla[indice].idGrupo;
    seleccionadoParaEliminacionAMT_Con.descGrupo = tabla[indice].descGrupo;
    $("#dialog-ConfirmaEliminarMontoAMT_Con").dialog("open");
}

function cargarMontosTablasAMT_Con(datos) {
    //tbMontoVisaAMT_Con
    //tbMontoMastercardAMT_Con
    tablaVisaAMT_Con = [];
    tablaMastercardAMT_Con = [];
    tablaDinersClubAMT_Con = [];
    tablaOtraAMT_Con = [];
    tablaAmericanExpressAMT_Con = [];
    tablaVisaNetAMT_Con = [];
    var indiceVisa = 0;
    var indiceMastercard = 0;
    var indiceVisaNet = 0;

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
            case 13:// VISA
                objeto.indice = indiceVisa++;
                objeto.editar = (objeto.agregado ? '<button onclick="cargarEliminarMontoTarjetaAMT_Con(' + objeto.indice + ',' + objeto.idTipoPago + ');" class="btnEliminarMontoTarjetaAMT_Con" title="Eliminar datos guardados"><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /> </button><button onclick="imprimirMontoTarjetaAMT_Con(\'' + objeto.fecha + '\',' + objeto.idLocalidad + ',' + objeto.idTipoPago + ',' + objeto.idGrupo + ');" class="btnImprimirMontoTarjetaAMT_Con" title="Ver datos guardados" ><img src=\u0027imagenes/print_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>' : '<button onclick="editarMontoTarjetaAMT_Con(' + objeto.indice + ',' + objeto.idTipoPago + ');" class="btnEditarMontoTarjetaAMT_Con" title="Clic para ingresar datos" ><img src=\u0027imagenes/agregar.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>');
                tablaVisaAMT_Con.push(objeto);
                if (idGrupoRecaudador_VISANET === objeto.idGrupo) {//Para Visanet
                    var objetoVisanet = clonarObjeto(objeto);
                    objetoVisanet.indice = indiceVisaNet++;
                    objetoVisanet.editar = (objetoVisanet.agregado ? '<button onclick="cargarRecibosTarjetaVisanet(' + objetoVisanet.indice + ');" class="btnEditarMontoTarjetaAMT_Con" title="Clic para cargar recibos" >Cargar Recibos</button> ': '');
                    tablaVisaNetAMT_Con.push(objetoVisanet);
                }
                break;
            case 14://MASTERCARD
                objeto.indice = indiceMastercard++;
                objeto.editar = (objeto.agregado ? '<button onclick="cargarEliminarMontoTarjetaAMT_Con(' + objeto.indice + ',' + objeto.idTipoPago + ');" class="btnEliminarMontoTarjetaAMT_Con" title="Eliminar datos guardados"><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /> </button><button onclick="imprimirMontoTarjetaAMT_Con(\'' + objeto.fecha + '\',' + objeto.idLocalidad + ',' + objeto.idTipoPago + ',' + objeto.idGrupo + ');" class="btnImprimirMontoTarjetaAMT_Con" title="Ver datos guardados" ><img src=\u0027imagenes/print_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>' : '<button onclick="editarMontoTarjetaAMT_Con(' + objeto.indice + ',' + objeto.idTipoPago + ');" class="btnEditarMontoTarjetaAMT_Con" title="Clic para ingresar datos" ><img src=\u0027imagenes/agregar.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>');
                tablaMastercardAMT_Con.push(objeto);

                var objetoDC = clonarObjeto(objeto);
                var objetoAE = clonarObjeto(objeto);
                var objetoOtra = clonarObjeto(objeto);
                //Para American Express
                objetoAE.editar = (objetoAE.agregado ? '<button onclick="cargarRecibosTarjetaMastercard(' + objetoAE.indice + ',1);" class="btnEditarMontoTarjetaAMT_Con" title="Clic para cargar recibos" >Cargar Recibos</button>' : '');
                tablaAmericanExpressAMT_Con.push(objetoAE);
                //Para Diners Club
                objetoDC.editar = (objetoDC.agregado ? '<button onclick="cargarRecibosTarjetaMastercard(' + objetoDC.indice + ',2);" class="btnEditarMontoTarjetaAMT_Con" title="Clic para cargar recibos" >Cargar Recibos</button>' : '');
                tablaDinersClubAMT_Con.push(objetoDC);
                //Para Otra MS
                objetoOtra.editar = (objetoOtra.agregado ? '<button onclick="cargarRecibosTarjetaMastercard(' + objetoOtra.indice + ',4);" class="btnEditarMontoTarjetaAMT_Con" title="Clic para cargar recibos" >Cargar Recibos</button>' : '');
                tablaOtraAMT_Con.push(objetoOtra);
                break;
        }

    }
    $("#tbMontoVisaAMT_Con").clearGridData();
    $("#tbMontoVisaAMT_Con").setDataJQrid(tablaVisaAMT_Con);
    $("#tbMontoVisaAMT_Con").trigger('reloadGrid');

    $("#tbMontoMastercardAMT_Con").clearGridData();
    $("#tbMontoMastercardAMT_Con").setDataJQrid(tablaMastercardAMT_Con);
    $("#tbMontoMastercardAMT_Con").trigger('reloadGrid');

    $("#tbMontoDinersClubAMT_Con").clearGridData();
    $("#tbMontoDinersClubAMT_Con").setDataJQrid(tablaDinersClubAMT_Con);
    $("#tbMontoDinersClubAMT_Con").trigger('reloadGrid');

    $("#tbMontoAmericanExpressAMT_Con").clearGridData();
    $("#tbMontoAmericanExpressAMT_Con").setDataJQrid(tablaAmericanExpressAMT_Con);
    $("#tbMontoAmericanExpressAMT_Con").trigger('reloadGrid');
    
    $("#tbMontoOtraAMT_Con").clearGridData();
    $("#tbMontoOtraAMT_Con").setDataJQrid(tablaOtraAMT_Con);
    $("#tbMontoOtraAMT_Con").trigger('reloadGrid');
    
    $("#tbMontoVisaNetAMT_Con").clearGridData();
    $("#tbMontoVisaNetAMT_Con").setDataJQrid(tablaVisaNetAMT_Con);
    $("#tbMontoVisaNetAMT_Con").trigger('reloadGrid');

    $(".btnEditarMontoTarjetaAMT_Con").button();
    $(".btnEliminarMontoTarjetaAMT_Con").button();
    $(".btnImprimirMontoTarjetaAMT_Con").button();
}

function editarMontoTarjetaAMT_Con(indice, idTipoTarjeta) {
    $("#formularioEdicionMontosAMT_Con").show(1000);
    $("#btnGuardarMontoTarjetaAMT_Con").button('option', 'disabled', false);

    $("#btnGuardarMontoTarjetaAMT_Con").show();
    $("#btnCerrarMontoTarjetaAMT_Con").show();
    $("#btnGuardarMontoAmericanExpressAMT_Con").hide();
    $("#btnGuardarMontoDinersClubAMT_Con").hide();
    $("#btnGuardarMontoOtraAMT_Con").hide();
    $("#btnGuardarMontoVisaNetNocheAMT_Con").hide();


    $("#txtIdTipoPagoAMT_Con").show();
    $("#txtDescTipoPagoAMT_Con").show();
    saltoSiguiente("#txtObservacionesAMT_Con", "#btnGuardarMontoTarjetaAMT_Con");
    var tabla;
    switch (idTipoTarjeta) {
        case 13:
            tabla = tablaVisaAMT_Con;
            pestanaSeleccionadaAMT_Con = 1;

            break;
        case 14:
            tabla = tablaMastercardAMT_Con;
            pestanaSeleccionadaAMT_Con = 2;

            break;
    }
    limpiarCamposMontosAMT_Con();
    $("#txtIdLocalidadAMT_Con").val(tabla[indice].idLocalidad);
    $("#txtDescLocalidadAMT_Con").val(tabla[indice].localidad);
    $("#txtFechaAMT_Con").val(tabla[indice].fecha);
    $("#txtIdTipoPagoAMT_Con").val(tabla[indice].idTipoPago);
    $("#txtDescTipoPagoAMT_Con").val(tabla[indice].tipoPago);
    $("#txtMontoTarjetaAMT_Con").val(tabla[indice].monto);
    $("#txtIdGrupoRecaudadorAMT_Con").val(tabla[indice].idGrupo);
    $("#txtDescGrupoRecaudadorAMT_Con").val(tabla[indice].descGrupo);
    setTimeout(function () {
        $("#txtNumeroOperacionAMT_Con").focus();
    }, 500);
}
function limpiarCamposMontosAMT_Con() {
    $("#txtIdLocalidadAMT_Con").val("");
    $("#txtDescLocalidadAMT_Con").val("");
    $("#txtFechaAMT_Con").val("");
    $("#txtIdTipoPagoAMT_Con").val("");
    $("#txtDescTipoPagoAMT_Con").val("");
    $("#txtMontoTarjetaAMT_Con").val("");
    $("#txtImporteBrutoAMT_Con").val("");
    $("#txtNumeroOperacionAMT_Con").val("");
    $("#txtImporteNetoAMT_Con").val("");
    $("#txtFechaAbonoAMT_Con").val("");
    $("#txtImporteComisionAMT_Con").val("");
    $("#txtIdBancoAMT_Con").val("");
    $("#txtDescBancoAMT_Con").val("");
    $("#txtImporteIGVAMT_Con").val("");
    $("#txtCantidadOperacionesAMT_Con").val("");
    $("#txtIdNumeroCuentaCorrienteAMT_Con").val("");
    $("#txtNumeroCuentaCorrienteAMT_Con").val("");
    $("#txtImportePortesAMT_Con").val("");
    $("#txtObservacionesAMT_Con").val("");
    $("#txtIdGrupoRecaudadorAMT_Con").val("");
    $("#txtDescGrupoRecaudadorAMT_Con").val("");
}

//Para mostrar montos de visa y mastercard
function crearTablaTarjetaAMT_Con(idTabla) {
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
            $(".btnEditarMontoTarjetaAMT_Con").button();
            $(".btnEliminarMontoTarjetaAMT_Con").button();
            $(".btnImprimirMontoTarjetaAMT_Con").button();
        }
    });
}

//Para mostrar montos de dinersclub y american express (Segunda Tabla)
function crearTablaMontosMastercardAMT_Con(idTabla) {
    $("#" + idTabla).jqGrid({
        datatype: 'local',
        height: 'auto',
        width: 520,
        rowNum: 10,
        rowList: [10, 20, 30],
        colNames: ['ID', 'idRD', 'idRDS', 'SUMINISTRO', 'RECIBO', 'MONTO', 'OPCI&Oacute;N'],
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
                width: 150,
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
                name: 'editar',
                index: 'editar',
                width: 150,
                align: 'center',
                search: false
            }
        ],
        pager: "#p_" + idTabla,
        viewrecords: true,
        caption: "PAGOS REGISTRADOS COMO MASTERCARD",
        sortname: "idRD",
        sororder: "asc",
        grouping: true,
        gridComplete: function () {
            $(".btnEditarMontoTarjetaAMT_Con").button();
            $(".btnEliminarMontoTarjetaAMT_Con").button();
            $(".btnImprimirMontoTarjetaAMT_Con").button();
        }
    });
    $.addFuncBuscar("#" + idTabla);
}

// Para cargar lista de recibos que han sido registrados como mastercard en diners club y american express (Tercera Tabla)
function crearTablaMontosParaTarjetaAdicionalAMT_Con(idTabla) {
    $("#" + idTabla).jqGrid({
        datatype: 'local',
        height: 'auto',
        width: 520,
        rowNum: 10,
        rowList: [10, 20, 30],
        colNames: ['ID', 'idRD', 'idRDS', 'SUMINISTRO', 'RECIBO', 'MONTO', 'OPCI&Oacute;N'],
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
                width: 150,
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
                name: 'editar',
                index: 'editar',
                width: 150,
                align: 'center',
                search: false
            }
        ],
        pager: "#p_" + idTabla,
        viewrecords: true,
        caption: "PAGOS REGISTRADOS COMO OTRA TARJETA",
        sortname: "id",
        sororder: "asc",
        grouping: true,
        gridComplete: function () {
            $(".btnEditarMontoTarjetaAMT_Con").button();
            $(".btnEliminarMontoTarjetaAMT_Con").button();
            $(".btnImprimirMontoTarjetaAMT_Con").button();
        }
    });
    $.addFuncBuscar("#" + idTabla);
    //$(idTabla).trigger('reloadGrid');
}

// Para mostrar lista de recibos que se desean agregar como tarjeta adicional (Diners Club/American Express/Otras MC Peru) (Primera tabla)
function crearTablaTarjetaAdicionalAMT_Con(idTabla) {
    $("#" + idTabla).jqGrid({
        datatype: 'local',
        height: 'auto',
        width: 600,
        rowNum: 10,
        rowList: [10, 20, 30],
        colNames: ['FECHA', 'ID DESC LOCALIDAD', 'ID LOC.', 'LOCALIDAD', 'TIPO PAGO', 'MONTO TOTAL MASTERCARD', 'idGrupo','GRUPO','ESTADO', 'OPCI&Oacute;N'],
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
            $(".btnEditarMontoTarjetaAMT_Con").button();
            $(".btnEliminarMontoTarjetaAMT_Con").button();
            $(".btnImprimirMontoTarjetaAMT_Con").button();
        }
    });
}


//Para mostrar recibos de visanet (Segunda Tabla)
function crearTablaMontosVisanetAMT_Con(idTabla) {
    $("#" + idTabla).jqGrid({
        datatype: 'local',
        height: 'auto',
        width: 520,
        rowNum: 10,
        rowList: [10, 20, 30],
        colNames: ['ID', 'idRD','idRDS', 'SUMINISTRO', 'RECIBO', 'MONTO','HORA','OPCI&Oacute;N'],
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
        caption: "PAGOS REGISTRADOS COMO VISANET",
        sortname: "idRD",
        sororder: "asc",
        grouping: true,
        gridComplete: function () {
            $(".btnEditarMontoTarjetaAMT_Con").button();
            $(".btnEliminarMontoTarjetaAMT_Con").button();
            $(".btnImprimirMontoTarjetaAMT_Con").button();
        }
    });
    $.addFuncBuscar("#" + idTabla);
}

// Para cargar lista de recibos que han sido registrados como visanet noche(Tercera Tabla)
function crearTablaMontosVisanetNocheAMT_Con(idTabla) {
    $("#" + idTabla).jqGrid({
        datatype: 'local',
        height: 'auto',
        width: 520,
        rowNum: 10,
        rowList: [10, 20, 30],
        colNames: ['ID', 'idRD','idRDS', 'SUMINISTRO', 'RECIBO', 'MONTO','HORA', 'OPCI&Oacute;N'],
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
        caption: "PAGOS REGISTRADOS COMO VISANET NOCHE (DESPUES DE 21:30 HORAS)",
        sortname: "id",
        sororder: "asc",
        grouping: true,
        gridComplete: function () {
            $(".btnEditarMontoTarjetaAMT_Con").button();
            $(".btnEliminarMontoTarjetaAMT_Con").button();
            $(".btnImprimirMontoTarjetaAMT_Con").button();
        }
    });
    $.addFuncBuscar("#" + idTabla);
}

function crearComponentesRegistrarAMT_Con() {
    $("#btnBuscarAsignarAMT_Con").button();
    $("#btnGuardarMontoTarjetaAMT_Con").button();
    $("#btnCerrarMontoTarjetaAMT_Con").button();
    $("#btnGuardarMontoAmericanExpressAMT_Con").button();
    $("#btnGuardarMontoDinersClubAMT_Con").button();
    $("#btnGuardarMontoVisaNetNocheAMT_Con").button();
    $("#btnGuardarMontoOtraAMT_Con").button();
    estilizaBoton("#btnBuscarAsignarAMT_Con", BTN.BUSCAR);
    estilizaBoton("#btnGuardarMontoTarjetaAMT_Con", BTN.GUARDAR);
    estilizaBoton("#btnGuardarMontoAmericanExpressAMT_Con", BTN.GUARDAR);
    estilizaBoton("#btnGuardarMontoDinersClubAMT_Con", BTN.GUARDAR);
    estilizaBoton("#btnGuardarMontoOtraAMT_Con", BTN.GUARDAR);
    estilizaBoton("#btnGuardarMontoVisaNetNocheAMT_Con", BTN.GUARDAR);
    estilizaBoton("#btnCerrarMontoTarjetaAMT_Con", BTN.CANCELAR);
    crearTablaTarjetaAMT_Con("tbMontoVisaAMT_Con");
    crearTablaTarjetaAMT_Con("tbMontoMastercardAMT_Con");
    crearTablaTarjetaAdicionalAMT_Con("tbMontoDinersClubAMT_Con");
    crearTablaTarjetaAdicionalAMT_Con("tbMontoAmericanExpressAMT_Con");
    crearTablaTarjetaAdicionalAMT_Con("tbMontoOtraAMT_Con");
    
    crearTablaMontosMastercardAMT_Con("tbMontoMastercard_DinersClubAMT_Con");
    crearTablaMontosMastercardAMT_Con("tbMontoMastercard_AmericanExpressAMT_Con");
    crearTablaMontosMastercardAMT_Con("tbMontoMastercard_OtraAMT_Con");

    crearTablaMontosParaTarjetaAdicionalAMT_Con("tbMontoParaDinersClubAMT_Con");
    crearTablaMontosParaTarjetaAdicionalAMT_Con("tbMontoParaAmericanExpressAMT_Con");    
    crearTablaMontosParaTarjetaAdicionalAMT_Con("tbMontoParaOtraAMT_Con");    
    //Para Separar Visanet
    crearTablaTarjetaAdicionalAMT_Con("tbMontoVisaNetAMT_Con");
    crearTablaMontosVisanetAMT_Con("tbMontoVisaNet_DiaAMT_Con");
    crearTablaMontosVisanetNocheAMT_Con("tbMontoVisaNetNocheAMT_Con");
    
}

function asignarEventosRegistrarAMT_Con() {
    $("#btnBuscarAsignarAMT_Con").click(buscarMontosTarjetasAMT_Con);
    $("#txtIdTipoPagoAMT_Con").hide();
    $("#txtDescTipoPagoAMT_Con").hide();
    $("#txtDescTipoPagoAdicionalAMT_Con").hide();
    $("#btnGuardarMontoTarjetaAMT_Con").button('option', 'disabled', false);

    $("#btnGuardarMontoTarjetaAMT_Con").click(function () {
        var campos = [
            {
                id: "#txtNumeroOperacionAMT_Con",
                descripcion: "N&Uacute;MERO_OPERACI&Oacute;N"
            },
            {
                id: "#txtImporteBrutoAMT_Con",
                descripcion: "IMPORTE_BRUTO"
            },
            {
                id: "#txtImporteNetoAMT_Con",
                descripcion: "IMPORTE_NETO"
            },
            {
                id: "#txtFechaAbonoAMT_Con",
                descripcion: "FECHA_DE_ABONO"
            },
            {
                id: "#txtImporteComisionAMT_Con",
                descripcion: "IMPORTE_COMISI&Oacute;N"
            },
            {
                id: "#txtIdBancoAMT_Con",
                descripcion: "BANCO"
            },
            {
                id: "#txtImporteIGVAMT_Con",
                descripcion: "IMPORTE_IGV"
            },
            {
                id: "#txtCantidadOperacionesAMT_Con",
                descripcion: "CANTIDAD_DE_OPERACIONES"
            },
            {
                id: "#txtNumeroCuentaCorrienteAMT_Con",
                descripcion: "CUENTA_CORRIENTE"
            },
            {
                id: "#txtImportePortesAMT_Con",
                descripcion: "IMPORTE_PORTES"
            },
            {
                id: "#txtObservacionesAMT_Con",
                descripcion: "OBSERVACIONES"
            }
        ];
        var mensaje = evaluarCamposVacios(campos, null, true);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeRegistrarAMT_Con").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
            gotoHead();
        } else {
            $("#dialog-ConfirmaGuardarMontoAMT_Con").dialog("open");
        }
    });

    $("#btnCerrarMontoTarjetaAMT_Con").click(function () {
        $("#formularioEdicionMontosAMT_Con").hide(1000);
        limpiarCamposMontosAMT_Con();
    });

    $("#txt_fechaParaAsignarAMT_Con").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function () {
            $("#btnBuscarAsignarAMT_Con").focus();
        }
    });

    $("#txtFechaAbonoAMT_Con").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function () {
            $("#txtIdBancoAMT_Con").focus();
        }
    });
    $("#formularioEdicionMontosAMT_Con").hide();

    saltoSiguiente("#txtNumeroOperacionAMT_Con", "#txtFechaAbonoAMT_Con");
    saltoSiguiente("#txtFechaAbonoAMT_Con", "#txtIdBancoAMT_Con");
    saltoSiguiente("#txtIdBancoAMT_Con", "#txtIdNumeroCuentaCorrienteAMT_Con");
    saltoSiguiente("#txtIdNumeroCuentaCorrienteAMT_Con", "#txtCantidadOperacionesAMT_Con");
    saltoSiguiente("#txtCantidadOperacionesAMT_Con", "#txtImporteBrutoAMT_Con");
    saltoSiguiente("#txtImporteBrutoAMT_Con", "#txtImporteNetoAMT_Con");
    saltoSiguiente("#txtImporteNetoAMT_Con", "#txtImporteComisionAMT_Con");
    saltoSiguiente("#txtImporteComisionAMT_Con", "#txtImporteIGVAMT_Con");
    saltoSiguiente("#txtImporteIGVAMT_Con", "#txtImportePortesAMT_Con");
    saltoSiguiente("#txtImportePortesAMT_Con", "#txtObservacionesAMT_Con");
    saltoSiguiente("#txtObservacionesAMT_Con", "#btnGuardarMontoTarjetaAMT_Con");

    $("#btnGuardarMontoAmericanExpressAMT_Con").click(function () {
        if (!existenCamposVaciosTarjetaAdicicionalAMT_Con()) {
            $("#dialog-ConfirmaGuardarMontoAE_AMT_Con").dialog("open");
        }
    });

    $("#btnGuardarMontoDinersClubAMT_Con").click(function () {
        if (!existenCamposVaciosTarjetaAdicicionalAMT_Con()) {
            $("#dialog-ConfirmaGuardarMontoDC_AMT_Con").dialog("open");
        }
    });
    
    $("#btnGuardarMontoVisaNetNocheAMT_Con").click(function () {
        if (!existenCamposVaciosTarjetaAdicicionalAMT_Con()) {
            $("#dialog-ConfirmaGuardarMontoVN_AMT_Con").dialog("open");
        }
    });
    
    $("#btnGuardarMontoOtraAMT_Con").click(function () {
        if (!existenCamposVaciosTarjetaAdicicionalAMT_Con()) {
            $("#dialog-ConfirmaGuardarMontoOtra_AMT_Con").dialog("open");
        }
    });
}

function existenCamposVaciosTarjetaAdicicionalAMT_Con(){
    var camposVacios = true;
     var campos = [
            {
                id: "#txtNumeroOperacionAMT_Con",
                descripcion: "N&Uacute;MERO_OPERACI&Oacute;N"
            },
            {
                id: "#txtImporteBrutoAMT_Con",
                descripcion: "IMPORTE_BRUTO"
            },
            {
                id: "#txtImporteNetoAMT_Con",
                descripcion: "IMPORTE_NETO"
            },
            {
                id: "#txtFechaAbonoAMT_Con",
                descripcion: "FECHA_DE_ABONO"
            },
            {
                id: "#txtImporteComisionAMT_Con",
                descripcion: "IMPORTE_COMISI&Oacute;N"
            },
            {
                id: "#txtIdBancoAMT_Con",
                descripcion: "BANCO"
            },
            {
                id: "#txtImporteIGVAMT_Con",
                descripcion: "IMPORTE_IGV"
            },
            {
                id: "#txtCantidadOperacionesAMT_Con",
                descripcion: "CANTIDAD_DE_OPERACIONES"
            },
            {
                id: "#txtNumeroCuentaCorrienteAMT_Con",
                descripcion: "CUENTA_CORRIENTE"
            },
            {
                id: "#txtImportePortesAMT_Con",
                descripcion: "IMPORTE_PORTES"
            },
            {
                id: "#txtObservacionesAMT_Con",
                descripcion: "OBSERVACIONES"
            },
            {
                id: "#txtIdGrupoRecaudadorAMT_Con",
                descripcion: "GRUPO"
            }
        ];
        var mensaje = evaluarCamposVacios(campos, null, true);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeRegistrarAMT_Con").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
            gotoHead();
        } else {
           camposVacios = false;
        }
        return camposVacios;
}

function buscarMontosTarjetasAMT_Con() {
    tablaVisaAMT_Con = [];
    tablaMastercardAMT_Con = [];
    tablaVisaNetAMT_Con = [];

    tablaRecibosMastercard_AE_AMT_Con = [];
    tablaRecibosMastercard_DC_AMT_Con = [];
    tablaRecibosMastercard_Otra_AMT_Con = [];
    tablaRecibosVisanetDia_AMT_Con = [];

    tablaRecibosPara_AE_AMT_Con = [];
    tablaRecibosPara_DC_AMT_Con = [];
    tablaRecibosPara_Otra_AMT_Con = [];
    tablaRecibosVisanetNoche_AMT_Con = [];
    $("#tbMontoMastercard_AmericanExpressAMT_Con").clearGridData();
    $("#tbMontoParaAmericanExpressAMT_Con").clearGridData();
    $("#tbMontoMastercard_DinersClubAMT_Con").clearGridData();
    $("#tbMontoParaDinersClubAMT_Con").clearGridData();
    $("#tbMontoVisaNet_DiaAMT_Con").clearGridData();
    $("#tbMontoVisaNetNocheAMT_Con").clearGridData();
    $("#tbMontoMastercard_OtraAMT_Con").clearGridData();
    $("#tbMontoParaOtraAMT_Con").clearGridData();


    limpiarCamposMontosAMT_Con();
    var data = new Object();
    var fecha = esn($.trim($("#txt_fechaParaAsignarAMT_Con").val()));

    if (fecha != null) {
        data.fecha = fecha;
        ajaxGeneral("buscarMontoTarjetas.htm", data, function () {
            $("#mensajeRegistrarAMT_Con").html("<span class='lbinfo'>CARGANDO MONTOS DE TARJETAS...</span>");
            $("#btnBuscarAsignarAMT_Con").button('option', 'disabled', true);
            gotoHead();
            $(document.body).css({'cursor': 'wait'});
            $("#tbMontoVisaAMT_Con").clearGridData();
            $("#tbMontoMastercardAMT_Con").clearGridData();
            $("#tbMontoDinersClubAMT_Con").clearGridData();
            $("#tbMontoOtraAMT_Con").clearGridData();
            $("#tbMontoAmericanExpressAMT_Con").clearGridData();
            $("#tbMontoVisaNetAMT_Con").clearGridData();
        }, function (datar) {
            ejecutarSuccessDefault(datar, function (msg, data) {
                var datajson = JSON.parse(decodificaHtml(datar));
                var datos = JSON.parse(datajson.data);
                if (datos != "") {
                    cargarMontosTablasAMT_Con(datos);
                    $("#mensajeRegistrarAMT_Con").html("<span class='lbinfo2'>SE CARGARON MONTOS CORRECTAMENTE</span>");
                } else {
                    $("#txt_fechaParaAsignarAMT_Con").focus();
                    $("#mensajeRegistrarAMT_Con").html("<span class='lbFracaso'>" + datajson.mensaje + "</span>");
                    gotoHead();
                }
                $("#btnBuscarAsignarAMT_Con").button('option', 'disabled', false);

            }, function (msg) {
                $("#mensajeRegistrarAMT_Con").html(msg);
                $("#btnBuscarAsignarAMT_Con").button('option', 'disabled', false);

            }, function (msg) {
                $("#mensajeRegistrarAMT_Con").html(msg);
                $("#btnBuscarAsignarAMT_Con").button('option', 'disabled', false);
            });
        }, function () {

        }, function () {
            $(document.body).css({'cursor': 'default'});
        });
    } else {
        $("#mensajeRegistrarAMT_Con").html("<span class='lbFracaso'>DEBE INGRESAR FECHA</span>");
        $("#txt_fechaParaAsignarAMT_Con").focus();
    }

}

function guardarMontoTarjetaAMT_Con() {
    var data = new Object();
    data.fecha = esn($.trim($("#txtFechaAMT_Con").val()));
    data.idLocalidad = esn($.trim($("#txtIdLocalidadAMT_Con").val()));
    data.localidad = esn($.trim($("#txtDescLocalidadAMT_Con").val()));
    data.idTipoPago = esn($.trim($("#txtIdTipoPagoAMT_Con").val()));
    data.tarjeta = esn($.trim($("#txtDescTipoPagoAMT_Con").val()));
    data.monto = esn($.trim($("#txtMontoTarjetaAMT_Con").val()));
    data.importeBruto = esn($.trim($("#txtImporteBrutoAMT_Con").val()));
    data.numeroOperacion = esn($.trim($("#txtNumeroOperacionAMT_Con").val()));
    data.importeNeto = esn($.trim($("#txtImporteNetoAMT_Con").val()));
    data.fechaAbono = esn($.trim($("#txtFechaAbonoAMT_Con").val()));
    data.importeComision = esn($.trim($("#txtImporteComisionAMT_Con").val()));
    data.idBanco = esn($.trim($("#txtIdBancoAMT_Con").val()));
    data.importeIGV = esn($.trim($("#txtImporteIGVAMT_Con").val()));
    data.numeroCuentaCorriente = esn($.trim($("#txtNumeroCuentaCorrienteAMT_Con").val()));
    data.importePortes = esn($.trim($("#txtImportePortesAMT_Con").val()));
    data.observaciones = esn($.trim($("#txtObservacionesAMT_Con").val()));
    data.cantidadDeOperaciones = esn($.trim($("#txtCantidadOperacionesAMT_Con").val()));
    data.idGrupo = esn($.trim($("#txtIdGrupoRecaudadorAMT_Con").val()));
    data.descGrupo = esn($.trim($("#txtDescGrupoRecaudadorAMT_Con").val()));

    //desde aqui se envian datos
    ajaxGeneral("guardarMontoTarjetas.htm", data,
            function () {
                $("#btnGuardarMontoTarjetaAMT_Con").button('option', 'disabled', true);
                $("#btnCerrarMontoTarjetaAMT_Con").button('option', 'disabled', true);
                $("#btnBuscarAsignarAMT_Con").button('option', 'disabled', true);
                $("#mensajeRegistrarAMT_Con").html("<span class='lbinfo'>GUARDANDO MONTOS ...</span>");
                gotoHead();
                $(document.body).css({'cursor': 'wait'});
            }, function (dataRecibida) {
        ejecutarSuccessDefault(dataRecibida, function (msg, data) {

            $("#btnCerrarMontoTarjetaAMT_Con").button('option', 'disabled', false);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            $("#btnBuscarAsignarAMT_Con").button('option', 'disabled', false);

            $("#mensajeRegistrarAMT_Con").html("<span class='lbinfo'>ACTUALIZANDO ...</span>");
            buscarMontosTarjetasAMT_Con();

            setTimeout(function () {
                $("#mensajeRegistrarAMT_Con").html(msg);
            }, 500);

        }, function (msg, dataFracaso) {
            $("#mensajeRegistrarAMT_Con").html(msg);
            $("#btnGuardarMontoTarjetaAMT_Con").button('option', 'disabled', false);
            $("#btnCerrarMontoTarjetaAMT_Con").button('option', 'disabled', false);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            $("#btnBuscarAsignarAMT_Con").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarAMT_Con").html(msg);
            $("#btnGuardarMontoTarjetaAMT_Con").button('option', 'disabled', false);
            $("#btnCerrarMontoTarjetaAMT_Con").button('option', 'disabled', false);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            $("#btnBuscarAsignarAMT_Con").button('option', 'disabled', false);
        });
    }, function () {
    }, function () {
    }
    );
    //fin de envio de datos
}

function imprimirMontoTarjetaAMT_Con(fecha, idLocalidad, idTipoPago, idGrupo) {

    $.download('imprimirDepositoComercialTarjetaVoucher.htm', 'filename=reporte&format=pdf&fecha=' + fecha + '&idLocalidad=' + idLocalidad + '&idTipoPago=' + idTipoPago + '&idGrupo=' + idGrupo, "btnImprimirMontoTarjetaAMT_Con", "mensajeRegistrarAMT_Con", "DESCARGANDO REPORTE...",
            "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL DESCARGAR REPORTE");
}
//Cargamos los recibos de Visanet
function cargarRecibosTarjetaVisanet(indice){
    var idTipoTarjeta = 13;
    var fecha = tablaVisaNetAMT_Con[indice].fecha;
    var idLocalidad = tablaVisaNetAMT_Con[indice].idLocalidad;
    var localidad = tablaVisaNetAMT_Con[indice].localidad;
    var idGrupo = tablaVisaNetAMT_Con[indice].idGrupo;
    var descGrupo = tablaVisaNetAMT_Con[indice].descGrupo;
    $("#txtDescTipoPagoAdicionalAMT_Con").show();
    
    tablaRecibosVisanetDia_AMT_Con = [];
    tablaRecibosVisanetNoche_AMT_Con = [];
    pestanaSeleccionadaAMT_Con = 5;
    $("#txtDescTipoPagoAdicionalAMT_Con").val("VISANET NOCHE");
    saltoSiguiente("#txtObservacionesAMT_Con", "#btnGuardarMontoVisaNetNocheAMT_Con");

    var data = new Object();
    data.fecha = fecha;
    data.idLocalidad = idLocalidad;

    ajaxGeneral("buscarRecibosVisanet.htm", data, function () {
        $("#mensajeRegistrarAMT_Con").html("<span class='lbinfo'>CARGANDO RECIBOS REGISTRADOS COMO VISANET...</span>");
        $(".btnEditarMontoTarjetaAMT_Con").button('option', 'disabled', true);
        gotoHead();
        $(document.body).css({'cursor': 'wait'});
        $("#tbMontoVisaNet_DiaAMT_Con").clearGridData();
        $("#tbMontoVisaNetNocheAMT_Con").clearGridData();
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            var datajson = JSON.parse(decodificaHtml(datar));
            var datos = JSON.parse(datajson.data);
            console.log(datos);
            if (datos != "") {
                cargarRecibosVisanetAMT_Con(datos);
                $("#mensajeRegistrarAMT_Con").html("<span class='lbinfo2'>SE CARGARON RECIBOS CORRECTAMENTE</span>");
            } else {
                $("#mensajeRegistrarAMT_Con").html("<span class='lbFracaso'>" + datajson.mensaje + "</span>");
                gotoHead();
            }
            buscarDepositoComercialVouchersTarjetaAdicionalAMT_Con(fecha, idLocalidad, localidad, idTipoTarjeta, 5, idGrupo, descGrupo);//agregado
            $(".btnEditarMontoTarjetaAMT_Con").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarAMT_Con").html(msg);
            $(".btnEditarMontoTarjetaAMT_Con").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarAMT_Con").html(msg);
            $(".btnEditarMontoTarjetaAMT_Con").button('option', 'disabled', false);
        });
    }, function () {
    }, function () {
        $(document.body).css({'cursor': 'default'});
    });
}
//Para tarjeta adicional
// Cargamos los recibos que han sido registrados como mastercard , menos los que ya tienen tarjeta adicional DC y AE
function cargarRecibosTarjetaMastercard(indice, idTarjetaAdicional) {
    var idTipoTarjeta = 14;
    var fecha = tablaMastercardAMT_Con[indice].fecha;
    var idLocalidad = tablaMastercardAMT_Con[indice].idLocalidad;
    var localidad = tablaMastercardAMT_Con[indice].localidad;
    var idGrupo = tablaMastercardAMT_Con[indice].idGrupo;
    var descGrupo = tablaMastercardAMT_Con[indice].descGrupo;
    var tabla2 = '';

    $("#txtDescTipoPagoAdicionalAMT_Con").show();
    switch (idTarjetaAdicional) {
        case 1://American Express
            tabla2 = 'tbMontoMastercard_AmericanExpressAMT_Con';
            tablaRecibosMastercard_AE_AMT_Con = [];
            pestanaSeleccionadaAMT_Con = 3;
            $("#txtDescTipoPagoAdicionalAMT_Con").val("AMERICAN EXPRESS");
            saltoSiguiente("#txtObservacionesAMT_Con", "#btnGuardarMontoAmericanExpressAMT_Con");
            break;
        case 2://Diners Club
            tabla2 = 'tbMontoMastercard_DinersClubAMT_Con';
            tablaRecibosMastercard_DC_AMT_Con = [];
            pestanaSeleccionadaAMT_Con = 4;
            $("#txtDescTipoPagoAdicionalAMT_Con").val("DINERS CLUB");
            saltoSiguiente("#txtObservacionesAMT_Con", "#btnGuardarMontoDinersClubAMT_Con");
            break;
        case 4://Diners Club
            tabla2 = 'tbMontoMastercard_OtraAMT_Con';
            tablaRecibosMastercard_Otra_AMT_Con = [];
            pestanaSeleccionadaAMT_Con = 6;
            $("#txtDescTipoPagoAdicionalAMT_Con").val("OTRAS MC PERU");
            saltoSiguiente("#txtObservacionesAMT_Con", "#btnGuardarMontoOtraAMT_Con");
            break;
    }

    var data = new Object();
    data.fecha = fecha;
    data.idLocalidad = idLocalidad;
    data.idTarjetaAdicional = "3";
    data.idGrupo = idGrupo;
    ajaxGeneral("buscarRecibosTarjetaMastercard.htm", data, function () {
        $("#mensajeRegistrarAMT_Con").html("<span class='lbinfo'>CARGANDO RECIBOS REGISTRADOS COMO MASTERCARD...</span>");
        $(".btnEditarMontoTarjetaAMT_Con").button('option', 'disabled', true);
        gotoHead();
        $(document.body).css({'cursor': 'wait'});
        $("#" + tabla2).clearGridData();
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            var datajson = JSON.parse(decodificaHtml(datar));
            var datos = JSON.parse(datajson.data);
            if (datos != "") {
                cargarRecibosTabla2AMT_Con(datos, idTarjetaAdicional);

                $("#mensajeRegistrarAMT_Con").html("<span class='lbinfo2'>SE CARGARON RECIBOS CORRECTAMENTE</span>");
            } else {
                $("#mensajeRegistrarAMT_Con").html("<span class='lbFracaso'>" + datajson.mensaje + "</span>");
                gotoHead();
            }
            cargarRecibosTarjetaAdicional(indice, idTarjetaAdicional, idGrupo);//agregado
            buscarDepositoComercialVouchersTarjetaAdicionalAMT_Con(fecha, idLocalidad, localidad,idTipoTarjeta, idTarjetaAdicional, idGrupo, descGrupo);//agregado
            $(".btnEditarMontoTarjetaAMT_Con").button('option', 'disabled', false);
        }, function (msg) {
            cargarRecibosTarjetaAdicional(indice, idTarjetaAdicional, idGrupo);//agregado
            buscarDepositoComercialVouchersTarjetaAdicionalAMT_Con(fecha, idLocalidad, localidad, idTipoTarjeta, idTarjetaAdicional, idGrupo, descGrupo);//agregado
            $("#mensajeRegistrarAMT_Con").html(msg);
            $(".btnEditarMontoTarjetaAMT_Con").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarAMT_Con").html(msg);
            $(".btnEditarMontoTarjetaAMT_Con").button('option', 'disabled', false);
        });
    }, function () {

    }, function () {
        $(document.body).css({'cursor': 'default'});
    });
}
//Cargamos los recibos de tarjeta adicional
function cargarRecibosTarjetaAdicional(indice, idTarjetaAdicional, idGrupo) {
    var fecha = tablaMastercardAMT_Con[indice].fecha;
    var idLocalidad = tablaMastercardAMT_Con[indice].idLocalidad;

    var tabla3 = '';
    switch (idTarjetaAdicional) {
        case 1://American Express
            tabla3 = 'tbMontoParaAmericanExpressAMT_Con';
            tablaRecibosPara_AE_AMT_Con = [];
            break;
        case 2://Diners Club
            tabla3 = 'tbMontoParaDinersClubAMT_Con';
            tablaRecibosPara_DC_AMT_Con = [];
            break;
        case 4://MS OTRA
            tabla3 = 'tbMontoParaOtraAMT_Con';
            tablaRecibosPara_Otra_AMT_Con = [];
            break;
    }

    var data = new Object();
    data.fecha = fecha;
    data.idLocalidad = idLocalidad;
    data.idTarjetaAdicional = idTarjetaAdicional;
    data.idGrupo = idGrupo;
    ajaxGeneral("buscarRecibosTarjetaMastercard.htm", data, function () {
        $("#mensajeRegistrarAMT_Con").html("<span class='lbinfo'>CARGANDO RECIBOS REGISTRADOS ...</span>");
        $(".btnEditarMontoTarjetaAMT_Con").button('option', 'disabled', true);
        gotoHead();
        $(document.body).css({'cursor': 'wait'});
        $("#" + tabla3).clearGridData();
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            var datajson = JSON.parse(decodificaHtml(datar));
            var datos = JSON.parse(datajson.data);
            if (datos != "") {
                cargarRecibosTabla3AMT_Con(datos, idTarjetaAdicional);
                $("#mensajeRegistrarAMT_Con").html("<span class='lbinfo2'>SE CARGARON RECIBOS CORRECTAMENTE</span>");
            } else {
                $("#mensajeRegistrarAMT_Con").html("<span class='lbFracaso'>" + datajson.mensaje + "</span>");
                gotoHead();
            }
            $(".btnEditarMontoTarjetaAMT_Con").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarAMT_Con").html(msg);
            $(".btnEditarMontoTarjetaAMT_Con").button('option', 'disabled', false);
        }, function (msg) {
            $("#mensajeRegistrarAMT_Con").html(msg);
            $(".btnEditarMontoTarjetaAMT_Con").button('option', 'disabled', false);
        });
    }, function () {

    }, function () {
        $(document.body).css({'cursor': 'default'});
    });
}
var tablaRecibosMastercard_AE_AMT_Con = [];
var tablaRecibosMastercard_DC_AMT_Con = [];
var tablaRecibosMastercard_Otra_AMT_Con = [];

function cargarRecibosTabla2AMT_Con(datos, idTarjetaAdicional) {
    var indice = 0;
    var tabla = null;
    switch (idTarjetaAdicional) {
        case 1://American Express
            tabla = 'tbMontoMastercard_AmericanExpressAMT_Con';
            tablaRecibosMastercard_AE_AMT_Con = [];
            break;
        case 2://Diners Club
            tabla = 'tbMontoMastercard_DinersClubAMT_Con';
            tablaRecibosMastercard_DC_AMT_Con = [];
            break;
        case 4://Otra MC
            tabla = 'tbMontoMastercard_OtraAMT_Con';
            tablaRecibosMastercard_Otra_AMT_Con = [];
            break;
    }

    for (var i = 0; i < datos.length; i++) {
        var objeto = new Object();

        objeto.id = indice++;
        objeto.idRD = datos[i].idRD;
        objeto.idRDS = datos[i].idRDS;
        objeto.suministro = datos[i].suministro;
        objeto.recibo = datos[i].recibo;
        objeto.monto = datos[i].monto;

        switch (idTarjetaAdicional) {
            case 1:// AE
                objeto.editar = ('<button onclick="agregarEnTablaRecibosAMT_Con(' + objeto.id + ',' + idTarjetaAdicional + ');" class="btnEditarMontoTarjetaAMT_Con" title="Clic para ingresar datos" >Pasar a AE</button>');
                tablaRecibosMastercard_AE_AMT_Con.push(objeto);
                break;

            case 2://DC
                objeto.editar = ('<button onclick="agregarEnTablaRecibosAMT_Con(' + objeto.id + ',' + idTarjetaAdicional + ');" class="btnEditarMontoTarjetaAMT_Con" title="Clic para ingresar datos" >Pasar a DC</button>');
                tablaRecibosMastercard_DC_AMT_Con.push(objeto);
                break;
            case 4://Otra
                objeto.editar = ('<button onclick="agregarEnTablaRecibosAMT_Con(' + objeto.id + ',' + idTarjetaAdicional + ');" class="btnEditarMontoTarjetaAMT_Con" title="Clic para ingresar datos" >Pasar a OTRAS MC</button>');
                tablaRecibosMastercard_Otra_AMT_Con.push(objeto);
                break;
        }
    }

    switch (idTarjetaAdicional) {
        case 1://American Express
            $("#tbMontoMastercard_AmericanExpressAMT_Con").clearGridData();
            $("#tbMontoMastercard_AmericanExpressAMT_Con").setDataJQrid(tablaRecibosMastercard_AE_AMT_Con);
            $("#tbMontoMastercard_AmericanExpressAMT_Con").trigger('reloadGrid');
            break;
        case 2://Diners Club
            $("#tbMontoMastercard_DinersClubAMT_Con").clearGridData();
            $("#tbMontoMastercard_DinersClubAMT_Con").setDataJQrid(tablaRecibosMastercard_DC_AMT_Con);
            $("#tbMontoMastercard_DinersClubAMT_Con").trigger('reloadGrid');
            break;
        case 4://Otra
            $("#tbMontoMastercard_OtraAMT_Con").clearGridData();
            $("#tbMontoMastercard_OtraAMT_Con").setDataJQrid(tablaRecibosMastercard_Otra_AMT_Con);
            $("#tbMontoMastercard_OtraAMT_Con").trigger('reloadGrid');
            break;
    }
}

function cargarRecibosVisanetAMT_Con(datos) {
    var indiceDia = 0;
    var indiceNoche = 0;
    for (var i = 0; i < datos.length; i++) {
        var objeto = new Object();
        objeto.idRD = datos[i].idRD;
        objeto.suministro = datos[i].suministro;
        objeto.recibo = datos[i].recibo;
        objeto.monto = datos[i].monto;
        objeto.hora = datos[i].hora;
        if (datos[i].id_tarjeta_adicional == '5') {//NOCHE
            objeto.id = indiceNoche++;
            objeto.editar = ('<button onclick="quitarDeTablaRecibosVisanetNocheAMT_Con(' + objeto.id + ');" class="btnEditarMontoTarjetaAMT_Con" title="Clic para ingresar datos" >Pasar a DIA</button>');
            tablaRecibosVisanetNoche_AMT_Con.push(objeto);
        } else {//DIA
            objeto.id = indiceDia++;
            objeto.editar = ('<button onclick="agregarEnTablaRecibosVisanetNocheAMT_Con(' + objeto.id + ');" class="btnEditarMontoTarjetaAMT_Con" title="Clic para ingresar datos" >Pasar a NOCHE</button>');
            tablaRecibosVisanetDia_AMT_Con.push(objeto);
        }
    }
    $("#tbMontoVisaNet_DiaAMT_Con").clearGridData();
    $("#tbMontoVisaNet_DiaAMT_Con").setDataJQrid(tablaRecibosVisanetDia_AMT_Con);
    $("#tbMontoVisaNet_DiaAMT_Con").trigger('reloadGrid');

    $("#tbMontoVisaNetNocheAMT_Con").clearGridData();
    $("#tbMontoVisaNetNocheAMT_Con").setDataJQrid(tablaRecibosVisanetNoche_AMT_Con);
    $("#tbMontoVisaNetNocheAMT_Con").trigger('reloadGrid');

}

function cargarRecibosTabla3AMT_Con(datos, idTarjetaAdicional) {
    var indice = 0;
    var tabla = null;
    var tarjetaAdicional = "";
    var tarjetaAdicionalSiglas = "";
    switch (idTarjetaAdicional) {
        case 1://American Express
            tabla = 'tbMontoParaAmericanExpressAMT_Con';
            tablaRecibosPara_AE_AMT_Con = [];
            tarjetaAdicional = "American Express";
            tarjetaAdicionalSiglas = "AE";
            break;
        case 2://Diners Club
            tabla = 'tbMontoParaDinersClubAMT_Con';
            tablaRecibosPara_DC_AMT_Con = [];
            tarjetaAdicional = "Diners Club";
            tarjetaAdicionalSiglas = "DC";
            break;
        case 4://Otra
            tabla = 'tbMontoParaOtraAMT_Con';
            tablaRecibosPara_otra_AMT_Con = [];
            tarjetaAdicional = "OTRAS MC";
            tarjetaAdicionalSiglas = "OTRAS MC";
            break;
    }

    for (var i = 0; i < datos.length; i++) {
        var objeto = new Object();

        objeto.id = indice++;
        objeto.idRD = datos[i].idRD;
        objeto.idRDS = datos[i].idRDS;
        objeto.suministro = datos[i].suministro;
        objeto.recibo = datos[i].recibo;
        objeto.monto = datos[i].monto;
        objeto.editar = ('<button onclick="quitarDeTablaRecibosAMT_Con(' + objeto.id + ',' + idTarjetaAdicional + ');" class="btnEditarMontoTarjetaAMT_Con" title="Clic para quitar de' + (tarjetaAdicional) + '" >Quitar de ' + (tarjetaAdicionalSiglas) + '</button>');
        switch (idTarjetaAdicional) {
            case 1:// AE
                tablaRecibosPara_AE_AMT_Con.push(objeto);
                break;
            case 2://DC
                tablaRecibosPara_DC_AMT_Con.push(objeto);
                break;
            case 4://Otra
                tablaRecibosPara_Otra_AMT_Con.push(objeto);
                break;
        }
    }

    switch (idTarjetaAdicional) {
        case 1://American Express
            $("#tbMontoParaAmericanExpressAMT_Con").clearGridData();
            $("#tbMontoParaAmericanExpressAMT_Con").setDataJQrid(tablaRecibosPara_AE_AMT_Con);
            $("#tbMontoParaAmericanExpressAMT_Con").trigger('reloadGrid');
            break;
        case 2://Diners Club
            $("#tbMontoParaDinersClubAMT_Con").clearGridData();
            $("#tbMontoParaDinersClubAMT_Con").setDataJQrid(tablaRecibosPara_DC_AMT_Con);
            $("#tbMontoParaDinersClubAMT_Con").trigger('reloadGrid');
            break;
        case 4://Otra MS
            $("#tbMontoParaOtraAMT_Con").clearGridData();
            $("#tbMontoParaOtraAMT_Con").setDataJQrid(tablaRecibosPara_Otra_AMT_Con);
            $("#tbMontoParaOtraAMT_Con").trigger('reloadGrid');
            break;
    }
}

var tablaRecibosPara_AE_AMT_Con = [];
var tablaRecibosPara_DC_AMT_Con = [];
var tablaRecibosPara_Otra_AMT_Con = [];

function agregarEnTablaRecibosAMT_Con(id, idTarjetaAdicional) {
    var objeto = new Object();
    switch (idTarjetaAdicional) {
        case 1: //AE
            objeto = clonarObjeto(tablaRecibosMastercard_AE_AMT_Con[id]);
            tablaRecibosPara_AE_AMT_Con.push(objeto);
            //Eliminamos de la tabla anterior
            tablaRecibosMastercard_AE_AMT_Con.splice(id, 1);
            actualizarIndexadoArrayTabla2_AMT_Con(tablaRecibosMastercard_AE_AMT_Con, 'tbMontoMastercard_AmericanExpressAMT_Con', 1);
            actualizarIndexadoArrayTabla3_AMT_Con(tablaRecibosPara_AE_AMT_Con, 'tbMontoParaAmericanExpressAMT_Con', 1);
            break;

        case 2: //DC
            objeto = clonarObjeto(tablaRecibosMastercard_DC_AMT_Con[id]);
            tablaRecibosPara_DC_AMT_Con.push(objeto);
            //Eliminamos de la tabla anterior
            tablaRecibosMastercard_DC_AMT_Con.splice(id, 1);
            actualizarIndexadoArrayTabla2_AMT_Con(tablaRecibosMastercard_DC_AMT_Con, 'tbMontoMastercard_DinersClubAMT_Con', 2);
            actualizarIndexadoArrayTabla3_AMT_Con(tablaRecibosPara_DC_AMT_Con, 'tbMontoParaDinersClubAMT_Con', 2);
            break;
        
        case 4: //Otra
            objeto = clonarObjeto(tablaRecibosMastercard_Otra_AMT_Con[id]);
            tablaRecibosPara_Otra_AMT_Con.push(objeto);
            //Eliminamos de la tabla anterior
            tablaRecibosMastercard_Otra_AMT_Con.splice(id, 1);
            actualizarIndexadoArrayTabla2_AMT_Con(tablaRecibosMastercard_Otra_AMT_Con, 'tbMontoMastercard_OtraAMT_Con', 4);
            actualizarIndexadoArrayTabla3_AMT_Con(tablaRecibosPara_Otra_AMT_Con, 'tbMontoParaOtraAMT_Con', 4);
            break;
    }
}

function agregarEnTablaRecibosVisanetNocheAMT_Con(id) {
    var objeto = clonarObjeto(tablaRecibosVisanetDia_AMT_Con[id]);
    tablaRecibosVisanetNoche_AMT_Con.push(objeto);
    tablaRecibosVisanetDia_AMT_Con.splice(id, 1);
    actualizarIndexadoRecibosVisanetAMT_Con();
}

function quitarDeTablaRecibosVisanetNocheAMT_Con(id){
    var objeto = clonarObjeto(tablaRecibosVisanetNoche_AMT_Con[id]);
    tablaRecibosVisanetDia_AMT_Con.push(objeto);
    tablaRecibosVisanetNoche_AMT_Con.splice(id, 1);
    actualizarIndexadoRecibosVisanetAMT_Con();
}

function actualizarIndexadoRecibosVisanetAMT_Con() {
//Actualizamos dia 
    var indiceDia = 0;
    for (var i in tablaRecibosVisanetDia_AMT_Con) {
        tablaRecibosVisanetDia_AMT_Con[i].id = indiceDia++;
        tablaRecibosVisanetDia_AMT_Con[i].editar = '<button onclick="agregarEnTablaRecibosVisanetNocheAMT_Con(' + tablaRecibosVisanetDia_AMT_Con[i].id + ');" class="btnEditarMontoTarjetaAMT_Con" title="Clic para ingresar datos" >Pasar a NOCHE</button>';
    }
    $("#tbMontoVisaNet_DiaAMT_Con").clearGridData();
    $("#tbMontoVisaNet_DiaAMT_Con").setDataJQrid(tablaRecibosVisanetDia_AMT_Con);
    $("#tbMontoVisaNet_DiaAMT_Con").trigger('reloadGrid');
//Actualizamos noche
    var indiceNoche = 0;
    var sumaMontos = 0;
    for (var i in tablaRecibosVisanetNoche_AMT_Con) {
        tablaRecibosVisanetNoche_AMT_Con[i].id = indiceNoche++;
        tablaRecibosVisanetNoche_AMT_Con[i].editar = '<button onclick="quitarDeTablaRecibosVisanetNocheAMT_Con(' + tablaRecibosVisanetNoche_AMT_Con[i].id + ');" class="btnEditarMontoTarjetaAMT_Con" title="Clic para ingresar datos" >Pasar a DIA</button>';
        sumaMontos = sumaMontos + tablaRecibosVisanetNoche_AMT_Con[i].monto;
    }
    $("#txtMontoTarjetaAMT_Con").val(sumaMontos.toFixed(2));
    $("#tbMontoVisaNetNocheAMT_Con").clearGridData();
    $("#tbMontoVisaNetNocheAMT_Con").setDataJQrid(tablaRecibosVisanetNoche_AMT_Con);
    $("#tbMontoVisaNetNocheAMT_Con").trigger('reloadGrid');
}

function quitarDeTablaRecibosAMT_Con(id, idTarjetaAdicional) {
    var objeto = new Object();
    switch (idTarjetaAdicional) {
        case 1: //AE
            objeto = clonarObjeto(tablaRecibosPara_AE_AMT_Con[id]);
            tablaRecibosMastercard_AE_AMT_Con.push(objeto);
            //Eliminamos de la tabla anterior
            tablaRecibosPara_AE_AMT_Con.splice(id, 1);
            actualizarIndexadoArrayTabla2_AMT_Con(tablaRecibosMastercard_AE_AMT_Con, 'tbMontoMastercard_AmericanExpressAMT_Con', 1);
            actualizarIndexadoArrayTabla3_AMT_Con(tablaRecibosPara_AE_AMT_Con, 'tbMontoParaAmericanExpressAMT_Con', 1);
            break;

        case 2: //DC
            objeto = clonarObjeto(tablaRecibosPara_DC_AMT_Con[id]);
            tablaRecibosMastercard_DC_AMT_Con.push(objeto);
            //Eliminamos de la tabla anterior
            tablaRecibosPara_DC_AMT_Con.splice(id, 1);
            actualizarIndexadoArrayTabla2_AMT_Con(tablaRecibosMastercard_DC_AMT_Con, 'tbMontoMastercard_DinersClubAMT_Con', 2);
            actualizarIndexadoArrayTabla3_AMT_Con(tablaRecibosPara_DC_AMT_Con, 'tbMontoParaDinersClubAMT_Con', 2);
            break;
        
        case 4: //OTRA MC
            objeto = clonarObjeto(tablaRecibosPara_Otra_AMT_Con[id]);
            tablaRecibosMastercard_Otra_AMT_Con.push(objeto);
            //Eliminamos de la tabla anterior
            tablaRecibosPara_Otra_AMT_Con.splice(id, 1);
            actualizarIndexadoArrayTabla2_AMT_Con(tablaRecibosMastercard_Otra_AMT_Con, 'tbMontoMastercard_OtraAMT_Con', 4);
            actualizarIndexadoArrayTabla3_AMT_Con(tablaRecibosPara_Otra_AMT_Con, 'tbMontoParaOtraAMT_Con', 4);
            break;
    }
}

function actualizarIndexadoArrayTabla2_AMT_Con(array, idTabla, idTarjetaAdicional) {

    var data_de_grid = [];

    for (var i = 0; i < array.length; i++) {
        var objeto_row = new Object();
        objeto_row.id = i;
        objeto_row.idRD = array[i].idRD;
        objeto_row.idRDS = array[i].idRDS;
        objeto_row.suministro = array[i].suministro;
        objeto_row.recibo = array[i].recibo;
        objeto_row.monto = array[i].monto;
        objeto_row.editar = '<button onclick="agregarEnTablaRecibosAMT_Con(' + objeto_row.id + ',' + idTarjetaAdicional + ');" class="btnEditarMontoTarjetaAMT_Con" title="Clic para pasar a ' + (idTarjetaAdicional == 1 ? 'American Express' : (idTarjetaAdicional == 2 ? 'Diners Club' : 'OTRA MC')) + '" >Pasar a ' + (idTarjetaAdicional == 1 ? 'AE' :(idTarjetaAdicional == 2 ? 'DC':'OTRAS MC') ) + '</button>';
        data_de_grid.push(objeto_row);
    }

    $("#" + idTabla).clearGridData();
    $("#" + idTabla).setDataJQrid(data_de_grid);
    $("#" + idTabla).trigger('reloadGrid');
    switch (idTarjetaAdicional) {
        case 1:
            tablaRecibosMastercard_AE_AMT_Con = data_de_grid;
            break;
        case 2:
            tablaRecibosMastercard_DC_AMT_Con = data_de_grid;
            break;
        case 4:
            tablaRecibosMastercard_Otra_AMT_Con = data_de_grid;
            break;
    }
    //array = data_de_grid.slice(0);

}

function actualizarIndexadoArrayTabla3_AMT_Con(array, idTabla, idTarjetaAdicional) {

    var data_de_grid = [];
    var sumaMontos = 0;
    for (var i = 0; i < array.length; i++) {
        var objeto_row = new Object();
        objeto_row.id = i;
        objeto_row.idRD = array[i].idRD;
        objeto_row.idRDS = array[i].idRDS;
        objeto_row.suministro = array[i].suministro;
        objeto_row.recibo = array[i].recibo;
        objeto_row.monto = array[i].monto;
        objeto_row.editar = '<button onclick="quitarDeTablaRecibosAMT_Con(' + objeto_row.id + ',' + idTarjetaAdicional + ');" class="btnEditarMontoTarjetaAMT_Con" title="Clic para quitar de' + (idTarjetaAdicional == 1 ? 'American Express' : (idTarjetaAdicional == 2 ? 'Diners Club' : 'OTRAS MC')) + '" >Quitar de ' + (idTarjetaAdicional == 1 ? 'AE' : (idTarjetaAdicional == 2 ? 'DC' : 'Otras MC')) + '</button>';
        sumaMontos = sumaMontos + objeto_row.monto;
        data_de_grid.push(objeto_row);
    }
    $("#txtMontoTarjetaAMT_Con").val(sumaMontos.toFixed(2));
    $("#" + idTabla).clearGridData();
    $("#" + idTabla).setDataJQrid(data_de_grid);
    $("#" + idTabla).trigger('reloadGrid');
    switch (idTarjetaAdicional) {
        case 1:
            tablaRecibosPara_AE_AMT_Con = data_de_grid;
            break;
        case 2:
            tablaRecibosPara_DC_AMT_Con = data_de_grid;
            break;
        case 4:
            tablaRecibosPara_Otra_AMT_Con = data_de_grid;
            break;
    }
    //array = data_de_grid.slice(0);
}

//busca los montos de tarjeta adicional agregados
function buscarDepositoComercialVouchersTarjetaAdicionalAMT_Con(fecha, idLocalidad, localidad, idTipoTarjeta, idTarjetaAdicional, idGrupo, descGrupo) {
    limpiarCamposMontosAMT_Con();
    $("#txtIdLocalidadAMT_Con").val(idLocalidad);
    $("#txtDescLocalidadAMT_Con").val(localidad);
    $("#txtFechaAMT_Con").val(fecha);
    $("#txtIdTipoPagoAMT_Con").val(idTipoTarjeta);
    $("#txtDescTipoPagoAMT_Con").val(idTipoTarjeta === 13 ? "VISA" : "MASTERCARD");
    $("#txtMontoTarjetaAMT_Con").val(0);
    $("#txtIdGrupoRecaudadorAMT_Con").val(idGrupo);
    $("#txtDescGrupoRecaudadorAMT_Con").val(descGrupo);
    $("#formularioEdicionMontosAMT_Con").show();
    $("#btnGuardarMontoTarjetaAMT_Con").hide();
    $("#btnCerrarMontoTarjetaAMT_Con").hide();
    
    $("#btnGuardarMontoDinersClubAMT_Con").hide();
    $("#btnGuardarMontoAmericanExpressAMT_Con").hide();
    $("#btnGuardarMontoVisaNetNocheAMT_Con").hide();
    $("#btnGuardarMontoOtraAMT_Con").hide();
    switch (idTarjetaAdicional) {
        case 1:
            $("#btnGuardarMontoAmericanExpressAMT_Con").show();
            break;
        case 2:
            $("#btnGuardarMontoDinersClubAMT_Con").show();
            break;
        case 4:
            $("#btnGuardarMontoOtraAMT_Con").show();
            break;
        case 5:
            $("#btnGuardarMontoVisaNetNocheAMT_Con").show();
            break;
    }

    var data = new Object();
    data.fecha = fecha;
    data.idLocalidad = idLocalidad;
    data.idTipoTarjeta = idTipoTarjeta;//13 o 14
    data.idTarjetaAdicional = idTarjetaAdicional;
    data.idGrupo = idGrupo;

    ajaxGeneral("buscarDepositoComercialVouchersTarjetaAdicional.htm", data, function () {
        $("#mensajeRegistrarAMT_Con").html("<span class='lbinfo'>CARGANDO MONTOS GUARDADOS...</span>");
        gotoHead();
        $(document.body).css({'cursor': 'wait'});
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            var datajson = JSON.parse(decodificaHtml(datar));
            var datos = JSON.parse(datajson.data);
            if (datos != "") {
                cargarMontosTarjetaAdicionalAMT_Con(datos);

                $("#mensajeRegistrarAMT_Con").html("<span class='lbinfo2'>SE CARGARON RECIBOS CORRECTAMENTE</span>");
            } else {
                $("#txt_fechaParaAsignarAMT_Con").focus();
                $("#mensajeRegistrarAMT_Con").html("<span class='lbFracaso'>" + datajson.mensaje + "</span>");
                gotoHead();
            }
            $("#btnBuscarAsignarAMT_Con").button('option', 'disabled', false);

        }, function (msg) {
            $("#mensajeRegistrarAMT_Con").html(msg);
            $("#btnBuscarAsignarAMT_Con").button('option', 'disabled', false);

        }, function (msg) {
            $("#mensajeRegistrarAMT_Con").html(msg);
            $("#btnBuscarAsignarAMT_Con").button('option', 'disabled', false);
        });
    }, function () {

    }, function () {
        $(document.body).css({'cursor': 'default'});
    });
}

function cargarMontosTarjetaAdicionalAMT_Con(datos) {

    $("#txtMontoTarjetaAMT_Con").val(datos.monto);
    $("#txtImporteBrutoAMT_Con").val(datos.importeBruto);
    $("#txtNumeroOperacionAMT_Con").val(datos.numeroOperacion);
    $("#txtImporteNetoAMT_Con").val(datos.importeNeto);
    $("#txtFechaAbonoAMT_Con").val(datos.fechaAbono);
    $("#txtImporteComisionAMT_Con").val(datos.importeComision);
    asignarValorAC("#txtIdBancoAMT_Con", "#txtDescBancoAMT_Con", datos.idEmpresa);
    cargarBancoCtaCtePorBancoATM_Con(datos.idEmpresa);
//    $("#txtIdBancoAMT_Con").val(datos.idEmpresa);
//    $("#txtDescBancoAMT_Con").val(datos.);
    $("#txtImporteIGVAMT_Con").val(datos.importeIGV);
    $("#txtCantidadOperacionesAMT_Con").val(datos.cantidadOperaciones);
//    $("#txtIdNumeroCuentaCorrienteAMT_Con").val(datos.cuentaCorriente);
    $("#txtNumeroCuentaCorrienteAMT_Con").val(datos.cuentaCorriente);
    $("#txtImportePortesAMT_Con").val(datos.importePortes);
    $("#txtObservacionesAMT_Con").val(datos.observaciones);
}

function guardarMontosTarjetaAdicionalAMT_Con(idTipoPago,idTarjetaAdicional) {
    var data = new Object();
    data.fecha = esn($.trim($("#txtFechaAMT_Con").val()));
    data.idLocalidad = esn($.trim($("#txtIdLocalidadAMT_Con").val()));
    data.localidad = esn($.trim($("#txtDescLocalidadAMT_Con").val()));
    data.idTipoPago = esn($.trim($("#txtIdTipoPagoAMT_Con").val()));
    data.tarjeta = esn($.trim($("#txtDescTipoPagoAMT_Con").val()));
    data.monto = esn($.trim($("#txtMontoTarjetaAMT_Con").val()));
    data.importeBruto = esn($.trim($("#txtImporteBrutoAMT_Con").val()));
    data.numeroOperacion = esn($.trim($("#txtNumeroOperacionAMT_Con").val()));
    data.importeNeto = esn($.trim($("#txtImporteNetoAMT_Con").val()));
    data.fechaAbono = esn($.trim($("#txtFechaAbonoAMT_Con").val()));
    data.importeComision = esn($.trim($("#txtImporteComisionAMT_Con").val()));
    data.idBanco = esn($.trim($("#txtIdBancoAMT_Con").val()));
    data.importeIGV = esn($.trim($("#txtImporteIGVAMT_Con").val()));
    data.numeroCuentaCorriente = esn($.trim($("#txtNumeroCuentaCorrienteAMT_Con").val()));
    data.importePortes = esn($.trim($("#txtImportePortesAMT_Con").val()));
    data.observaciones = esn($.trim($("#txtObservacionesAMT_Con").val()));
    data.cantidadDeOperaciones = esn($.trim($("#txtCantidadOperacionesAMT_Con").val()));
    data.idTarjetaAdicional = idTarjetaAdicional;
    data.parametrosTarjeta = (idTipoPago == 13 ? JSON.stringify(tablaRecibosVisanetDia_AMT_Con) : (idTarjetaAdicional == 1 ? JSON.stringify(tablaRecibosMastercard_AE_AMT_Con) : (idTarjetaAdicional == 2 ? JSON.stringify(tablaRecibosMastercard_DC_AMT_Con) : JSON.stringify(tablaRecibosMastercard_Otra_AMT_Con))));
    data.parametrosAdicional = (idTipoPago == 13 ? JSON.stringify(tablaRecibosVisanetNoche_AMT_Con) : (idTarjetaAdicional == 1 ? JSON.stringify(tablaRecibosPara_AE_AMT_Con) : (idTarjetaAdicional == 2 ? JSON.stringify(tablaRecibosPara_DC_AMT_Con) : JSON.stringify(tablaRecibosPara_Otra_AMT_Con))));
    data.idGrupo = $("#txtIdGrupoRecaudadorAMT_Con").val();
    //desde aqui se envian datos
    ajaxGeneral("guardarMontoTarjetaAdicional.htm", data,
            function () {
                $("#btnGuardarMontoAmericanExpressAMT_Con").button('option', 'disabled', true);
                $("#btnGuardarMontoDinersClubAMT_Con").button('option', 'disabled', true);
                $("#btnGuardarMontoTarjetaAMT_Con").button('option', 'disabled', true);
                $("#btnGuardarMontoVisaNetNocheAMT_Con").button('option', 'disabled', true);
                $("#btnCerrarMontoTarjetaAMT_Con").button('option', 'disabled', true);
                $("#btnBuscarAsignarAMT_Con").button('option', 'disabled', true);
                $("#mensajeRegistrarAMT_Con").html("<span class='lbinfo'>GUARDANDO MONTOS ...</span>");
                gotoHead();
                $(document.body).css({'cursor': 'wait'});
            }, function (dataRecibida) {
        ejecutarSuccessDefault(dataRecibida, function (msg, data) {
            gotoHead();
            $(document.body).css({'cursor': 'default'});
            $("#btnGuardarMontoAmericanExpressAMT_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoDinersClubAMT_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoTarjetaAMT_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoVisaNetNocheAMT_Con").button('option', 'disabled', false);
            $("#btnCerrarMontoTarjetaAMT_Con").button('option', 'disabled', false);
            $("#btnBuscarAsignarAMT_Con").button('option', 'disabled', false);

            $("#mensajeRegistrarAMT_Con").html("<span class='lbinfo'>ACTUALIZANDO ...</span>");
            // buscarMontosTarjetasAMT_Con();

            setTimeout(function () {
                $("#mensajeRegistrarAMT_Con").html(msg);
            }, 500);
        }, function (msg, dataFracaso) {
            $("#mensajeRegistrarAMT_Con").html(msg);
            $("#btnGuardarMontoAmericanExpressAMT_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoDinersClubAMT_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoTarjetaAMT_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoVisaNetNocheAMT_Con").button('option', 'disabled', false);
            $("#btnCerrarMontoTarjetaAMT_Con").button('option', 'disabled', false);
            $("#btnBuscarAsignarAMT_Con").button('option', 'disabled', false);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
        }, function (msg) {
            $("#mensajeRegistrarAMT_Con").html(msg);
            $("#btnGuardarMontoAmericanExpressAMT_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoDinersClubAMT_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoTarjetaAMT_Con").button('option', 'disabled', false);
            $("#btnGuardarMontoVisaNetNocheAMT_Con").button('option', 'disabled', false);
            $("#btnCerrarMontoTarjetaAMT_Con").button('option', 'disabled', false);
            $("#btnBuscarAsignarAMT_Con").button('option', 'disabled', false);
            gotoHead();
            $(document.body).css({'cursor': 'default'});
        });
    }, function () {
    }, function () {
    }
    );
}