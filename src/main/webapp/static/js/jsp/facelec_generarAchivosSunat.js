var rutaArchivosGenerados;

function inicializar_facelec_generarAchivosSunat() {
    crearComponentesGASUNAT_FACELEC();
    asignarEventosGASUNAT_FACELEC();
    iniciarGASUNAT_FACELEC();
}

function iniciarGASUNAT_FACELEC() {
    cambiarEstadoBotonGASUNAT_FACELEC("#btnGenerarGASUNAT_FACELEC", true);
    cambiarEstadoBotonGASUNAT_FACELEC("#btnDescargarGASUNAT_FACELEC", true);
    rutaArchivosGenerados = "";
    cargarDataGridComprobantesGASUNAT_FACELEC();
}


function cambiarEstadoBotonGASUNAT_FACELEC(idBoton, estado) {
    $(idBoton).button("option", "disabled", estado);
}

function asignarEventosGASUNAT_FACELEC() {
    $("#btnConsultarGASUNAT_FACELEC").click(function () {
        buscarComprobantesRangoFechasGASUNAT_FACELEC();
    });
    $("#btnGenerarGASUNAT_FACELEC").click(function () {
        generarArchivosSunatGASUNAT_FACELEC();
    });

    $("#btnDescargarGASUNAT_FACELEC").click(function () {
        descargarArchivosSunatGASUNAT_FACELEC();
    });
}

function crearComponentesGASUNAT_FACELEC() {

    $("#btnConsultarGASUNAT_FACELEC").button();
    $("#btnDescargarGASUNAT_FACELEC").button();
    $("#btnGenerarGASUNAT_FACELEC").button();

    estilizaBoton("#btnConsultarGASUNAT_FACELEC", BTN.BUSCAR);
    estilizaBoton("#btnDescargarGASUNAT_FACELEC", BTN.DESCARGAR_ARCHIVO);
    estilizaBoton("#btnGenerarGASUNAT_FACELEC", BTN.GENERAR);

    $("#txt_FechaInicioGASUNAT_FACELEC").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            $("#txt_FechaFinGASUNAT_FACELEC").datepicker("option", "minDate", $("#txt_FechaInicioGASUNAT_FACELEC").val());
            setTimeout(function () {
                $("#txt_FechaFinGASUNAT_FACELEC").focus();
            }, 100);
        }
    });
    $("#txt_FechaFinGASUNAT_FACELEC").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            setTimeout(function () {
                $("#btnConsultarGASUNAT_FACELEC").focus();
            }, 100);
        }
    });

    crearGridComprobantesGASUNAT_FACELEC();
}

function crearGridComprobantesGASUNAT_FACELEC() {
    $("#tbComprobantesGASUNAT_FACELEC").jqGrid({
        datatype: "local",
        height: "auto",
        width: 730,
        rowNum: 10,
        rowList: [10, 20, 30],
        pager: "#pTbComprobantesGASUNAT_FACELEC",
        colNames: ['ID', 'SERIE', 'NUMERO', 'CLIENTE', 'TIPO COMPROBANTE', 'ESTADO'],
        colModel: [
            {
                name: 'id',
                width: 10,
                hidden: true
            },
            {
                name: 'serie',
                index: 'serie',
                sortable: false,
                align: 'center',
                width: 20
            },
            {
                name: 'numero',
                index: 'numero',
                sortable: false,
                align: 'center',
                width: 50
            },
            {
                name: 'idCliente',
                index: 'idCliente',
                sortable: false,
                align: 'center',
                width: 80
            },
            {
                name: 'idTipoComprobante',
                index: 'idTipoComprobante',
                sortable: false,
                align: 'center',
                width: 100,
                formatter: formatTipoComprobanteGASUNAT_FACELEC
            }, {
                name: 'idEstado',
                index: 'idEstado',
                width: 100,
                align: 'center',
                sortable: false,
                formatter: formatEstadoGASUNAT_FACELEC
            }
        ],
        viewrecords: true,
        hidegrid: false
    });
}

function formatEstadoGASUNAT_FACELEC(cellValue, options, rowObject) {
    var estado;
    switch (cellValue) {
        case 1:
            estado = "Pendiente de cancelacion";
            break;
        case 2 :
            estado = "Cancelado";
            break;
        case 3 :
            estado = "Anulado";
            break;
        case 5 :
            estado = "En nota de credito";
            break;
        case 6 :
            estado = "En nota de bedito";
            break;
        default :
            estado = "Desconocido";
            break;
    }
    return estado;
}

function formatTipoComprobanteGASUNAT_FACELEC(cellValue, options, rowObject) {
    var tipoComprobante;
    switch (cellValue) {
        case "01":
            tipoComprobante = "FACTURA";
            break;
        case "03":
            tipoComprobante = "BOLETA DE VENTA";
            break;
        case "07" :
            tipoComprobante = "NOTA DE CREDITO";
            break;
        case "08" :
            tipoComprobante = "NOTA DE DEBITO";
            break;
        default :
            tipoComprobante = "Desconocido";
            break;
    }
    return tipoComprobante;
}

function cargarDataGridComprobantesGASUNAT_FACELEC(data) {
    $("#tbComprobantesGASUNAT_FACELEC").clearGridData();
    $("#tbComprobantesGASUNAT_FACELEC").setDataJQrid(data);
    $("#tbComprobantesGASUNAT_FACELEC").trigger('reloadGrid');
}

function obtenerDataGridComprobantesGASUNAT_FACELEC() {
    return $("#tbComprobantesGASUNAT_FACELEC").getGridParam('data');
}

function esBusquedaValidaGASUNAT_FACELEC() {
    if ($("#txt_FechaInicioGASUNAT_FACELEC").val() == "" || $("#txt_FechaFinGASUNAT_FACELEC").val() == "") {
        $("#msjErrorGASUNAT_FACELEC").html("<span class='lbFracaso'>DEBE COMPLETAR TODOS LO CAMPOS</span>");
        return false;
    }
    return true;
}

function buscarComprobantesRangoFechasGASUNAT_FACELEC() {
    if (esBusquedaValidaGASUNAT_FACELEC()) {
        var exito = false;
        ajaxGeneral("obtenerComprobanteRangoFechas.htm", {
            inicio: $("#txt_FechaInicioGASUNAT_FACELEC").val(),
            fin: $("#txt_FechaFinGASUNAT_FACELEC").val()
        },
                function () {
                    setMensaje("#msjErrorGASUNAT_FACELEC", "BUSCANDO COMPROBANTES...", 1);
                    iniciarGASUNAT_FACELEC();
                },
                function (datare) {
                    ejecutarSuccessDefault(datare,
                            function (mensaje, datar) {
                                cambiarEstadoBotonGASUNAT_FACELEC("#btnGenerarGASUNAT_FACELEC", false);
                                var test = JSON.parse(datar);
                                cargarDataGridComprobantesGASUNAT_FACELEC(JSON.parse(datar));
                                setMensaje("#msjErrorGASUNAT_FACELEC", "", 1);
                                exito = true;
                            },
                            function (mensaje) {
                                setMensaje("#msjErrorGASUNAT_FACELEC", mensaje, 0);
                                $("#btnConsultarGASUNAT_FACELEC").focus();
                                cambiarEstadoBotonGASUNAT_FACELEC("#btnGenerarGASUNAT_FACELEC", true);

                            },
                            function (mensaje) {
                                setMensaje("#msjErrorGASUNAT_FACELEC", mensaje, 0);
                                $("#btnConsultarGASUNAT_FACELEC").focus();
                                cambiarEstadoBotonGASUNAT_FACELEC("#btnGenerarGASUNAT_FACELEC", true);
                            });
                },
                function (a, b, errorThrow) {
                    setMensaje("#msjErrorGASUNAT_FACELEC", errorThrow, 0);
                    $("#btnConsultarGASUNAT_FACELEC").focus();
                    cambiarEstadoBotonGASUNAT_FACELEC("#btnGenerarGASUNAT_FACELEC", true);
                },
                function () {

                }
        );
    }
}

function esGeneracionArchivosValidaGASUNAT_FACELEC(data) {
    if (data.length == 0) {
        $("#msjErrorGASUNAT_FACELEC").html("<span class='lbFracaso'>NO HAY DOCUMENTOS PARA GENERAR</span>");
        return false;
    }
    return true;
}

function generarArchivosSunatGASUNAT_FACELEC() {
    var data = obtenerDataGridComprobantesGASUNAT_FACELEC();
    if (esGeneracionArchivosValidaGASUNAT_FACELEC(data)) {
        var exito = false;
        var url = "generarArchivosSunat.htm";
        ajaxGeneral(url, {
            datos: JSON.stringify(data)
        }, function () {
            setMensaje("#msjErrorGASUNAT_FACELEC", "GENERANDO ARCHIVOS PARA SUNAT...", 1);
        }, function (datar) {
            ejecutarSuccessDefault(datar,
                    function (mensaje, data) {
                        exito = true;
                        rutaArchivosGenerados = data;
                        $("#msjErrorGASUNAT_FACELEC").html(mensaje);
                        cambiarEstadoBotonGASUNAT_FACELEC("#btnGenerarGASUNAT_FACELEC", true);
                        cambiarEstadoBotonGASUNAT_FACELEC("#btnDescargarGASUNAT_FACELEC", false);
                        descargarArchivosSunatGASUNAT_FACELEC();
                    }, function (mensaje) {
                $("#msjErrorGASUNAT_FACELEC").html(mensaje);
            }, function (mensaje) {
                $("#msjErrorGASUNAT_FACELEC").html(mensaje);
            });
        },
                function (a, b, errorThrow) {
                    $("#msjErrorGASUNAT_FACELEC").html(errorThrow);
                }
        );
    }
}

function descargarArchivosSunatGASUNAT_FACELEC() {
    var data = {
        rutaDir: rutaArchivosGenerados
    };
    $.download("descargarArchivosSunat.htm", 'filename=reporte&format=xls&' + $.param(data), "btnDescargarGASUNAT_FACELEC", "msjErrorGASUNAT_FACELEC");
}