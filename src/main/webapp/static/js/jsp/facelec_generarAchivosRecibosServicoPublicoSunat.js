var rutaArchivosGenerados;

function inicializar_facelec_generarAchivosRecibosServicioPublicoSunat() {
    crearComponentesGARSPSUNAT_FACELEC();
    asignarEventosGARSPSUNAT_FACELEC();
    iniciarGARSPSUNAT_FACELEC();
    seleccionar_TipoComprobanteGARSPSUNAT_FACELEC();
}

function iniciarGARSPSUNAT_FACELEC() {
    cambiarEstadoBotonGARSPSUNAT_FACELEC("#btnDescargarGARSPSUNAT_FACELEC", true);
    rutaArchivosGenerados = "";
}

function after_ready_facelec_generarAchivosRecibosServicioPublicoSunat(listaAnio, listaMes) {
    cargaDataAutoComp(listaMes, "#txt_id_mes_GARSPSUNAT_FACELEC", "#txt_desc_mes_GARSPSUNAT_FACELEC", "#txt_id_anio_GARSPSUNAT_FACELEC", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txt_id_anio_GARSPSUNAT_FACELEC", "#txt_desc_anio_GARSPSUNAT_FACELEC", "#btnGenerarGARSPSUNAT_FACELEC", null, null, "20001");
}

function seleccionar_TipoComprobanteGARSPSUNAT_FACELEC() {
    var id_tipo_comprobante = $("#select_TipoComprobanteGARSPSUNAT_FACELEC").val();
    $(".filtrosFechaGARSPSUNAT_FACELEC").hide();
    $(".filtrosTipoBusquedaGARSPSUNAT_FACELEC").hide();
    $(".filtrosFechaEmisionGARSPSUNAT_FACELEC").hide();
    $(".filtrosPeriodoGARSPSUNAT_FACELEC").hide();
    if (id_tipo_comprobante == 1) {
        $(".filtrosTipoBusquedaGARSPSUNAT_FACELEC").show();
        seleccionar_TipoBusquedaGARSPSUNAT_FACELEC();
    } else {
        $(".filtrosFechaGARSPSUNAT_FACELEC").show();
    }
}

function seleccionar_TipoBusquedaGARSPSUNAT_FACELEC() {
    var id_tipo_busqueda = $("#select_TipoBusquedaGARSPSUNAT_FACELEC").val();
    $(".filtrosFechaGARSPSUNAT_FACELEC").hide();
    $(".filtrosPeriodoGARSPSUNAT_FACELEC").hide();
    $(".filtrosFechaEmisionGARSPSUNAT_FACELEC").hide();
    if (id_tipo_busqueda == 1) {
        $(".filtrosPeriodoGARSPSUNAT_FACELEC").show();
    } else {
        $(".filtrosFechaEmisionGARSPSUNAT_FACELEC").show();
    }
}
function cambiarEstadoBotonGARSPSUNAT_FACELEC(idBoton, estado) {
    $(idBoton).button("option", "disabled", estado);
}

function asignarEventosGARSPSUNAT_FACELEC() {
    $("#btnGenerarGARSPSUNAT_FACELEC").click(function () {
        generarArchivosSunatGARSPSUNAT_FACELEC();
    });

    $("#btnDescargarGARSPSUNAT_FACELEC").click(function () {
        descargarArchivosSunatGARSPSUNAT_FACELEC();
    });
}

function crearComponentesGARSPSUNAT_FACELEC() {
    $("#btnDescargarGARSPSUNAT_FACELEC").button();
    $("#btnGenerarGARSPSUNAT_FACELEC").button();

    estilizaBoton("#btnDescargarGARSPSUNAT_FACELEC", BTN.DESCARGAR_ARCHIVO);
    estilizaBoton("#btnGenerarGARSPSUNAT_FACELEC", BTN.GENERAR);

    $("#txt_FechaInicioGARSPSUNAT_FACELEC").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'yy-mm-dd',
        onSelect: function () {
//            $("#txt_FechaFinGARSPSUNAT_FACELEC").datepicker("option", "minDate", $("#txt_FechaInicioGARSPSUNAT_FACELEC").val());
//            setTimeout(function () {
//                $("#txt_FechaFinGARSPSUNAT_FACELEC").focus();
//            }, 100);
        }
    });

    $("#txt_FechaEmisionGARSPSUNAT_FACELEC").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: false,
        dateFormat: 'yy-mm-dd',
        minDate: '-15D',
        maxDate: new Date()
    });
//    $("#txt_FechaFinGARSPSUNAT_FACELEC").datepicker({
//        firstDay: 1,
//        changeMonth: true,
//        changeYear: true,
//        dateFormat: 'yy-mm-dd',
//        onSelect: function () {
//            setTimeout(function () {
//                $("#btnGenerarGARSPSUNAT_FACELEC").focus();
//            }, 100);
//        }
//    });
}

function esGeneracionArchivosValidaGARSPSUNAT_FACELEC() {
    var id_tipo_comprobante = $("#select_TipoComprobanteGARSPSUNAT_FACELEC").val();
    if (id_tipo_comprobante == 1) {
        var id_tipo_busqueda = $("#select_TipoBusquedaGARSPSUNAT_FACELEC").val();
        if (id_tipo_busqueda == 1 && ($("#txt_id_mes_GARSPSUNAT_FACELEC").val() == "" || $("#txt_id_anio_GARSPSUNAT_FACELEC").val() == "")) {
            $("#msjErrorGARSPSUNAT_FACELEC").html("<span class='lbFracaso'>DEBE COMPLETAR TODOS LO CAMPOS</span>");
            return false;
        } else if ($("#txt_FechaEmisionGARSPSUNAT_FACELEC").val() == "") {
            $("#msjErrorGARSPSUNAT_FACELEC").html("<span class='lbFracaso'>DEBE COMPLETAR TODOS LO CAMPOS</span>");
            return false;
        }
    }
    if (id_tipo_comprobante != 1 && $("#txt_FechaInicioGARSPSUNAT_FACELEC").val() == "") {
        $("#msjErrorGARSPSUNAT_FACELEC").html("<span class='lbFracaso'>DEBE COMPLETAR TODOS LO CAMPOS</span>");
        return false;
    }
    return true;
}

function generarArchivosSunatGARSPSUNAT_FACELEC() {
    if (esGeneracionArchivosValidaGARSPSUNAT_FACELEC()) {
        var url = "generarArchivosRecibosServicioPublicoSunat.htm";
        ajaxGeneral(url, {
            idTipoEnvio: $("#select_TipoEnvioGARSPSUNAT_FACELEC").val(),
            idTipoComprobante: $("#select_TipoComprobanteGARSPSUNAT_FACELEC").val(),
            fechaInicio: $("#txt_FechaInicioGARSPSUNAT_FACELEC").val(),
            fechaEmision: $("#txt_FechaEmisionGARSPSUNAT_FACELEC").val(),
            mes: $("#txt_id_mes_GARSPSUNAT_FACELEC").val(),
            anio: $("#txt_id_anio_GARSPSUNAT_FACELEC").val()
        }, function () {
            setMensaje("#msjErrorGARSPSUNAT_FACELEC", "GENERANDO ARCHIVOS DE RECIBOS DE SERVICIO P&UacuteBLICO PARA SUNAT...", 1);
        }, function (datar) {
            ejecutarSuccessDefault(datar,
                    function (mensaje, data) {
                        rutaArchivosGenerados = data;
                        $("#msjErrorGARSPSUNAT_FACELEC").html(mensaje);
                        cambiarEstadoBotonGARSPSUNAT_FACELEC("#btnDescargarGARSPSUNAT_FACELEC", false);
                        descargarArchivosSunatGARSPSUNAT_FACELEC();
                    }, function (mensaje) {
                $("#msjErrorGARSPSUNAT_FACELEC").html(mensaje);
            }, function (mensaje) {
                $("#msjErrorGARSPSUNAT_FACELEC").html(mensaje);
            });
        },
                function (a, b, errorThrow) {
                    $("#msjErrorGARSPSUNAT_FACELEC").html(errorThrow);
                }
        );
    }
}

function descargarArchivosSunatGARSPSUNAT_FACELEC() {
    var data = {
        rutaDir: rutaArchivosGenerados
    };
    $.download("descargarArchivosRecibosServicioPublicoSunat.htm", 'filename=reporte&format=xls&' + $.param(data), "btnDescargarGARSPSUNAT_FACELEC", "msjErrorGARSPSUNAT_FACELEC");
}