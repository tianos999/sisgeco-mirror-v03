function inicializar_vma_historico_inspecciones() {
    $("#btnBuscarHI_UND_Vma").button();
    $("#btnRegistrarHistorialUndHI_VMA").button();
    $("#btnNuevoHI_VMA").button();
    estilizaBoton("#btnBuscarHI_UND_Vma", BTN.BUSCAR);
    estilizaBoton("#btnNuevoHI_VMA", BTN.NUEVO);

    $("#btnBuscarHI_UND_Vma").click(function () {
        var compBusquedaGeneralNPU_VMA = [
            {
                id: "#txtNumInscripcionHI_VMA",
                descripcion: "NUM_INSCRIPCION"
            }
        ];
        var mensaje = evaluarCamposVacios(compBusquedaGeneralNPU_VMA);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeHI_UND_Vma").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            buscarUsuarioPotencialHI_VMA();
        }
    });
    $("#btnNuevoHI_VMA").click(function () {
        limpiarCamposInspecciones();
    });

    crearTablaIspeccionesUnd_VMA();
}

function crearTablaIspeccionesUnd_VMA() {
    var lastSel;
    var data = [];
    var c = ['N&#176; Inspeccion', 'N&#176; UND', 'Nombre Comercial', 'CIIU', 'Fecha Inspeccion', 'Fecha Registro'];
    var cm = [
        {name: 'idCorrUsuarioPotencialInspeccionado', index: 'idCorrUsuarioPotencial', width: 1, align: 'center', sortable: false},
        {name: 'idCorrUsuarioPotenciaUnd', index: 'idInspeccionIndustrial', width: 1, align: 'center', sortable: false},
        {name: 'nombreComercial', index: 'nombreComercial', width: 2, align: 'center', sortable: false},
        {name: 'ciiu', index: 'ciiu', width: 3, align: 'center', sortable: false},
        {name: 'fechaInspeccion', index: 'fechaInspeccion', width: 1, align: 'center', sortable: false},
        {name: 'fechaRegistro', index: 'fechaRegistro', width: 1, align: 'center', sortable: false},
    ];
    $('#tblHistoricoInspeccionesHI_VMA').jqGrid({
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
                $("#tblHistoricoInspeccionesHI_VMA").saveRow(lastSel, true, 'clientArray');
                $("#tblHistoricoInspeccionesHI_VMA").editRow(id, true);

            }
            lastSel = id;
        },
        pager: "#ptblHistoricoInspeccionesHI_VMA",
        viewrecords: true,
        hidegrid: false,
        caption: "HISTORICO INSPECCIONES UND",
        sortname: 'fecha',
        sortorder: 'desc'
    });
    $.addBtnImprimir("#tblHistoricoInspeccionesHI_VMA");
}

function buscarUsuarioPotencialHI_VMA() {

    ajaxGeneral("obtenerHistoricoInspeccionesUnd.htm", {
        numInscripcion: $("#txtNumInscripcionHI_VMA").val()
    },
            function () {
                $("#btnBuscarHI_UND_Vma").blur();
                $("#btnBuscarHI_UND_Vma").button('option', 'disabled', true);
                setMensaje("#mensajeHI_UND_Vma", "buscando.....", 1);
            }, function (datare) {
        ejecutarSuccessDefault(datare,
                function (mensaje, datare) {
                    var data = JSON.parse(datare);
                    llenarCabeceraDatosHistoricosUND(data);
                    llenarListaInspeccionesUND(data.listaTOInspeccionUnd);
                    $("#mensajeHI_UND_Vma").html(mensaje);
                }, function (mensaje) {

            $("#mensajeHI_UND_Vma").html(mensaje);
        }, function (mensaje) {
            limpiarCamposInspecciones();
            $("#mensajeHI_UND_Vma").html(mensaje);

        });
    },
            function (jqXHR, textStatus, mensaje) {
                limpiarCamposInspecciones();
                $("#mensajeHI_UND_Vma").html(mensaje);
            },
            function () {
                $("#btnBuscarHI_UND_Vma").button("option", "disabled", false);
            });
}

function llenarCabeceraDatosHistoricosUND(datos) {
    $("#txtIdCorrUsuarioPotencialUndHI_VMA").val(datos.idCorrUsuarioPotencialVMA);
    $("#lblSuministroHI_VMA").val(datos.numInscripcion);
    $("#lblCategoriaHI_VMA").val(datos.categoria);
    $("#lblTitularHI_VMA").val(datos.nombreTitularSuministro);
    $("#lblDireccionHI_VMA").val(datos.direccionPredio);
}

function llenarListaInspeccionesUND(historico) {
    for (var i in historico) {
        historico[i].idCorrUsuarioPotencialInspeccionado = "<input type=\u0027button\u0027 id=\u0027ckFacturar" + i + "\u0027 class=\u0027btnTr\u0027 " + "onclick=\u0027imprimirAnexo3(" + historico[i].idCorrUsuarioPotencialInspeccionado + ")\u0027 " + "value=\u0027" + historico[i].idCorrUsuarioPotencialInspeccionado + "\u0027>";
    }
    $("#tblHistoricoInspeccionesHI_VMA").clearGridData();
    $("#tblHistoricoInspeccionesHI_VMA").setDataJQrid(historico);
    $("#tblHistoricoInspeccionesHI_VMA").trigger('reloadGrid');
}

function imprimirAnexo3(numIspeccion) {
    $.download('imprimirInspeccionUnd.htm', 'filename=reporte&format=pdf&numInspeccionUnd=' + numIspeccion, "btnImprimirRI_VMA", "mensajeHI_UND_Vma", "GENERANDO IMPRESION", "FORMATO ANEXO 3 IMPRESO CORRECTAMENTE", "INSPECCION");
}

function limpiarCamposInspecciones() {
    $(".txtHR").val("");
    $("#txtNumInscripcionHI_VMA").val("");
    $("#tblHistoricoInspeccionesHI_VMA").clearGridData();
    $("#btnRegistrarHistorialUndHI_VMA").button("option", "disabled", true);
    $("#mensajeHI_UND_Vma").html("<span class='lbinfo'>INGRESE EL NUMERO DE UND A CONSULTAR</span>");

}