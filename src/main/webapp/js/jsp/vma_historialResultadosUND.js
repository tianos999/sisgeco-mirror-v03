function inicializar_vma_registro_resultado() {
    $("#btnBuscarHR_UND_Vma").button();
    $("#btnRegistrarHistorialUndHR_VMA").button();
    $("#btnNuevoHR_VMA").button();
    estilizaBoton("#btnBuscarHR_UND_Vma", BTN.BUSCAR);
    estilizaBoton("#btnRegistrarHistorialUndHR_VMA", BTN.GUARDAR);
    estilizaBoton("#btnNuevoHR_VMA", BTN.NUEVO);
    $("#btnRegistrarHistorialUndHR_VMA").click(function () {
        guardarHistorialResultadosUND();
    });

    $("#btnBuscarHR_UND_Vma").click(function () {
        var compBusquedaGeneralNPU_VMA = [
            {
                id: "#txtIdCorrUNDHR_VMA",
                descripcion: "NUM_UND"
            }
        ];
        var mensaje = evaluarCamposVacios(compBusquedaGeneralNPU_VMA);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeHRUND_Vma").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            buscarUsuarioPotencialHR_VMA(1);
            console.log('buscar');
        }
    });
    $("#btnNuevoHR_VMA").click(function () {
        limpiarCamposHistorialResultados();
    });

    crearTablaHistorialResultadosUnd_VMA();
}

function crearTablaHistorialResultadosUnd_VMA() {
    var lastSel;
    var data = [];
    var c = ['id', 'N&#186; Toma Muestra','', 'Fecha inspeccion', 'Laboratorio', 'Facturar de inmediato', 'Archivo', 'Ver archivo', 'idArchivo', 'estado', 'base64'];
    var cm = [
        {name: 'idCorrUsuarioPotencial', index: 'idCorrUsuarioPotencial', width: 1, align: 'center', sortable: false, hidden: true},
        {name: 'idInspeccionIndustrial', index: 'idInspeccionIndustrial', width: 1, align: 'center', sortable: false, hidden: false},
        {name: 'numInspeccionIndustrial', index: 'numInspeccionIndustrial', width: 1, align: 'center', sortable: false, hidden: false},
        {name: 'fechaInspeccion', index: 'fechaInspeccion', width: 1, align: 'center', sortable: false},
        {name: 'laboratorio', index: 'laboratorio', width: 1, align: 'center', sortable: false},
        {name: 'facturar', index: 'facturar', width: 1, align: 'center', sortable: false},
        {name: 'archivo', index: 'archivo', width: 2, align: 'center', sortable: false},
        {name: 'urlArchivo', index: 'urlArchivo', width: 1, align: 'center', sortable: false},
        {name: 'idArchivo', index: 'idArchivo', width: 1, align: 'center', sortable: false, hidden: true},
        {name: 'idEstadoInspeccion', index: 'idEstadoInspeccion', width: 1, align: 'center', sortable: false, hidden: true},
        {name: 'archivoBase64', index: 'archivoBase64', width: 1, align: 'center', sortable: false, hidden: true}
    ];
    $('#tblHistoricoResultadosHR_VMA').jqGrid({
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
                $("#tblHistoricoResultadosHR_VMA").saveRow(lastSel, true, 'clientArray');
                $("#tblHistoricoResultadosHR_VMA").editRow(id, true);

            }
            lastSel = id;
        },
        pager: "#ptblHistoricoResultadosHR_VMA",
        viewrecords: true,
        hidegrid: false,
        caption: "HISTORICO UND",
        sortname: 'fecha',
        sortorder: 'desc'
    });
    $.addBtnImprimir("#tblHistoricoResultadosHR_VMA");
}

function buscarUsuarioPotencialHR_VMA(opcion) {
    var txtIdCorrUNDHR_VMA = "", mensajeInformativo = "";
    if (opcion == 1) { //la busqueda se hace de la caja de texto txtIdCorrUNDHR_VMA y de dar resultado se setea en blanco 
        txtIdCorrUNDHR_VMA = $("#txtIdCorrUNDHR_VMA").val();
        mensajeInformativo = "BUSCANDO...";
    } else if (opcion == 2) { //como se encontro la primera vez y se hizo el guardar se vuelve a solicitar cargar los datos guardados
        txtIdCorrUNDHR_VMA = $("#txtIdCorrUsuarioPotencialUndHR_VMA").val();
        mensajeInformativo = "SE ACTUALIZO EL HISTORIAL DEL UND NUM. " + txtIdCorrUNDHR_VMA;
    }
    ajaxGeneral("obtenerHistoricoInspeccionesDesagueIndustrial.htm", {
        idCorrUsuarioPotencial: $("#txtIdCorrUNDHR_VMA").val(),
        idEstadoUsuarioPotencial: 5
    },
            function () {
                $("#btnBuscarHR_UND_Vma").blur();
                $("#btnBuscarHR_UND_Vma").button('option', 'disabled', true);
                setMensaje("#mensajeHRUND_Vma", mensajeInformativo, 1);
            }, function (datare) {
        ejecutarSuccessDefault(datare,
                function (mensaje, datare) {
                    var data = JSON.parse(datare);
                    if (data.idEstadoUsuarioVma == ESTADO_USUARIO_POTENCIAL_VMA.MONITOREADO) {
                        if (opcion == 1) {
                            $("#mensajeHRUND_Vma").html(mensaje);
                            $("#btnRegistrarHistorialUndHR_VMA").button('option', 'disabled', false);
                        } else {
                            setMensaje("#mensajeHRUND_Vma", mensajeInformativo, 2);
                        }
                        llenarCabeceraDatosUND(data);
                        llenarHistoricoUND(data.listaTODesagueIndustrialInspeccion);
                        adco("#btnBuscarHR_UND_Vma", true);
                    } else {
                        var valor= $("#txtIdCorrUNDHR_VMA").val();
                        limpiarCamposHistorialResultados();
                        setMensaje("#mensajeHRUND_Vma", "AUN NO SE REGISTRAN RESULTADOS DEL UND NUMERO " + valor + " PORQUE SU ESTADO ES: " + data.descEstadoUsuarioVma, 3);
                    }
                }, function (mensaje) {

            $("#mensajeHRUND_Vma").html(mensaje);
        }, function (mensaje) {
            limpiarCamposHistorialResultados();
            $("#mensajeHRUND_Vma").html(mensaje);

        });
    },
            function (jqXHR, textStatus, mensaje) {
                limpiarCamposHistorialResultados();
                $("#mensajeHRUND_Vma").html(mensaje);
            },
            function () {
                $("#btnBuscarHR_UND_Vma").button("option", "disabled", false);
            });
}

function llenarCabeceraDatosUND(datos) {
    $("#txtIdCorrUsuarioPotencialUndHR_VMA").val(datos.idCorrUsuarioPotencialVMA);
    $("#lblSuministroHR_VMA").val(datos.numInscripcion);
    $("#lblCategoriaHR_VMA").val(datos.descCategoria);
    $("#lblTitularHR_VMA").val(datos.titular);
    $("#lblDireccionHR_VMA").val(datos.direccion);
    $("#lblCiiuHR_VMA").val(datos.codCiiu + "-" + datos.descCiiu);
}

function llenarHistoricoUND(historico) {
    for (var i in historico) {
        historico[i].idCorrUsuarioPotencial = $("#txtIdCorrUsuarioPotencialUndHR_VMA").val();
        historico[i].numInspeccionIndustrial = historico[i].idCorrDesagueIndustrialInspeccion; 
     //   historico[i].idInspeccionIndustrial = historico[i].idCorrDesagueIndustrialInspeccion;
        historico[i].idInspeccionIndustrial ="<input type=\u0027button\u0027 id=\u0027inspeccion" + i + "\u0027 class=\u0027btnTr\u0027 " + "onclick=\u0027imprimirResultadoHRVMA(" + historico[i].idCorrDesagueIndustrialInspeccion + ")\u0027 " + "value=\u0027" + historico[i].idCorrDesagueIndustrialInspeccion + "\u0027>";
        historico[i].fechaInspeccion = historico[i].fechaInspeccion;
        historico[i].laboratorio = historico[i].laboratorioAcreditado;
        if (historico[i].idEstadoDesagueIndustrial != ESTADO_DESAGUE_INDUSTRIAL_VMA.TERMINADO && (historico[i].urlArchivo).trim() == "") {
            var boton = "#archivoInspeccion_VMA" + i;
            $(boton).button();
            estilizaBoton(boton, BTN.BUSCAR);
            historico[i].archivo = "<input type=\u0027file\u0027 id=\u0027archivoInspeccion_VMA" + i + "\u0027 accept=\u0027.pdf,.jpg\u0027 onchange=\u0027transformFileToBase64(" + i + ")\u0027>";
            historico[i].idArchivo = i;
            historico[i].archivoBase64 = "<input type=\u0027text\u0027 id=\u0027archivoInspeccionTxt_VMA" + i + "\u0027 disabled=\u0027true\u0027/>";
        }
        if (historico[i].idEstadoDesagueIndustrial == ESTADO_DESAGUE_INDUSTRIAL_VMA.STAND_BY) {
            historico[i].facturar = "<input type=\u0027checkbox\u0027 id=\u0027ckFacturar" + i + "\u0027 class=\u0027btnTr\u0027 " + "onclick=\u0027obtenerDatos(" + historico[i].idCorrDesagueIndustrialInspeccion + ")\u0027 " + "value=\u0027" + historico[i].idCorrDesagueIndustrialInspeccion + "\u0027>";
            //"<input type=\u0027checkbox\u0027 id=\u0027btnNumSuministro" + i + "\u0027 class=\u0027btnTr\u0027 " + "onclick=\u0027obtenerDatos(" + historico[i].idCorrDesagueIndustrialInspeccion + ")\u0027 " + "value=\u0027" + historico[i].idCorrDesagueIndustrialInspeccion + "\u0027>";
        } else {
            historico[i].facturar = historico[i].descripcionEstadoDesagueIndustrial;
        }
        if ((historico[i].urlArchivo).trim() != "") {
            historico[i].urlArchivo = "<a href=" + historico[i].urlArchivo + " target=\u0027_blank\u0027><img src=" + "./imagenes/factura_16x16.png" + "></img></a> ";
        }
        historico[i].idEstadoInspeccion = historico[i].idEstadoDesagueIndustrial;
    }
    $("#tblHistoricoResultadosHR_VMA").clearGridData();
    $("#tblHistoricoResultadosHR_VMA").setDataJQrid(historico);
    $("#tblHistoricoResultadosHR_VMA").trigger('reloadGrid');
}

function imprimirResultadoHRVMA(numIspeccion) {
    console.log('en imprimir ');
    $.download('imprimirRegistroResultadosTomaMuestraUnd.htm', 'filename=reporte&format=pdf&id_corr_desague_industrial_inspeccion=' + numIspeccion, "", "mensajeHRUND_Vma", "GENERANDO TOMA DE MUESTRA", "TOMA DE MUESTRA GENERADA CORRECTAMENTE", "TOMA DE MUESTRA");
}

function obtenerDatos(dato) {
    console.log(dato + "====");
}

function guardarHistorialResultadosUND() {
    var data = new Object();
    data.dataInspecciones = JSON.stringify(obtenerDatosParaGuardar());
    console.log(data.dataInspecciones);
    ajaxGeneral("actualizarEstadoSubirArchivosInspeccionesDesagueIndustrial.htm", data, function () {
        $("#mensajeHRUND_Vma").html("<span class='lbinfo'>REGISTRANDO ESPERE POR FAVOR...</span>");
        $("#btnRegistrarHistorialUndHR_VMA").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#mensajeHRUND_Vma").html(msg);
            buscarUsuarioPotencialHR_VMA(2);
            $("#btnRegistrarHistorialUndHR_VMA").button("option", "disabled", true);
            gotoHead();
        }, function (msg) {
            $("#mensajeHRUND_Vma").html(msg);
            $("#btnRegistrarHistorialUndHR_VMA").button("option", "disabled", false);
            // gotoHead();
        }, function (msg) {
            $("#mensajeHRUND_Vma ").html(msg);
            //gotoHead()
        });
    }, function () {}, function () {});
}

function obtenerDatosParaGuardar() {
    var datos = $("#tblHistoricoResultadosHR_VMA").getRowData();
    var dataInspecciones = [];
    for (var i in datos) {
        var miObjetoInspeccionUnd = {};
        if (datos[i].idEstadoInspeccion != ESTADO_DESAGUE_INDUSTRIAL_VMA.TERMINADO) {
            console.log(datos[i].idInspeccionIndustrial.value);
            miObjetoInspeccionUnd.idCorrDesagueIndustrialInspeccion = datos[i].numInspeccionIndustrial;
            if ((datos[i].urlArchivo).trim() == "") {
                var objectArchivoBase64 = objectFileBase64("archivoInspeccion_VMA" + datos[i].idArchivo, 'mensajeHRUND_Vma', "archivoInspeccionTxt_VMA" + datos[i].idArchivo);
                if (objectArchivoBase64 == undefined || objectArchivoBase64 == null) {
                    miObjetoInspeccionUnd.archivo = "";
                } else {
                    miObjetoInspeccionUnd.archivo = objectArchivoBase64;
                }
            } else {
                miObjetoInspeccionUnd.archivo = "";
            }
            if (datos[i].idEstadoInspeccion == ESTADO_DESAGUE_INDUSTRIAL_VMA.STAND_BY) {
                miObjetoInspeccionUnd.facturar = valch("#ckFacturar" + datos[i].idArchivo);
            } else {
                miObjetoInspeccionUnd.facturar = false;
            }

            dataInspecciones.push(miObjetoInspeccionUnd);
        }
    }
    return dataInspecciones;
}

function transformFileToBase64(fila) {
    var archivos = document.getElementById("archivoInspeccion_VMA" + fila).files;
    var archivo = archivos[0];
    var reader = new FileReader();
    var data = $("#tblHistoricoResultadosHR_VMA").getRowData(fila + 1);
    console.log("data.idInspeccionIndustrial: " + data.idInspeccionIndustrial);
    reader.onload = function (event) {
        document.getElementById("archivoInspeccionTxt_VMA" + fila).value = reader.result;
    };
    reader.readAsDataURL(archivo);
}

function objectFileBase64(idFile, lblMsj, cajaTextoBase64) {
    var archivos = document.getElementById(idFile).files;
    if (!archivos.length) {
        setMensaje('#' + lblMsj, 'CARGUE ARCHIVO', MSG.FRACASO);
        return;
    }
    var archivo = archivos[0];
    var fileTransformToBase64 = {};
    var valorCajaTexto = document.getElementById(cajaTextoBase64).value;
    console.log("valorCajaTexto: " + valorCajaTexto);
    fileTransformToBase64.archivoBase64 = valorCajaTexto;
    fileTransformToBase64.nombreArchivo = archivo.name;
    fileTransformToBase64.extension = archivo.name.split('.').pop();
    fileTransformToBase64.contentType = archivo.type;
    return fileTransformToBase64;
}

function limpiarCamposHistorialResultados() {
    $(".txtHR").val("");
    $("#txtIdCorrUNDHR_VMA").val("");
    $("#tblHistoricoResultadosHR_VMA").clearGridData();
    $("#btnRegistrarHistorialUndHR_VMA").button("option", "disabled", true);
    $("#mensajeHRUND_Vma").html("<span class='lbinfo'>INGRESE EL NUMERO DE UND A CONSULTAR</span>");

}