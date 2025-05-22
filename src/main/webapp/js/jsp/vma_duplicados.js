var componentesDUP_Rec = [];
function inicializar_vma_duplicados() {
    $("#btnImprimirDUP_Vma").button();
    $("#txtNumInspeccionDUP_Vma").focus();
    saltoSiguiente("#txtNumInspeccionDUP_Vma", "#btnImprimirDUP_Vma", "num");
    estilizaBoton("#btnImprimirDUP_Vma", BTN.IMPRIMIR);
    ocultarDiv();
    $("#radDuplicados_Vma").val(1);
}

function after_ready_vma_duplicados(fechaActual) {
    $("#btnImprimirDUP_Vma").click(function () {
        // imprimirDuplicado_DUP_Vma(1);
        console.log('en imprimir');
        buscarDuplicados_Vma();
    });
    crearTablaDuplicados_Vma("#listDuplicados_vma");
    $("input[name=radDuplicados_Vma]").click(function () {
        if ($("#hddOpcionDUP_Vma").val() != $(this).val())
            $("#listDuplicados_vma").setSelection($(this).val());
    });
}

function buscarDuplicados_Vma() {
    var mensaje = "", numDuplicado = "";
    var opcionDuplicado = $("#hddOpcionDUP_Vma").val();
    switch (opcionDuplicado) {
        case '1':
            componentesDUP_Rec = [{
                    id: "#txtNumInspeccionDUP_Vma",
                    descripcion: "NUMERO_INSPECCION_VMA"
                }];
            break;
        case '2':
            componentesDUP_Rec = [{
                    id: "#txtIdCorrDesagueIndustrialInspeccionDUP_Vma",
                    descripcion: "NUMERO_TOMA_MUESTRA_VMA"
                }];
            break;
        case '3':
            componentesDUP_Rec = [{
                    id: "#txtIdAsignacionPlazoDUP_Vma",
                    descripcion: "NUMERO_ASIGNACION_PLAZO"
                }];
            break;
    }
    ;
    mensaje = mensaje == "" ? evaluarCamposVacios(componentesDUP_Rec) : mensaje;
    if ($.trim(mensaje).length != 0) {
        setMensaje("#msjDuplicados_Vma", "CAMPOS FALTANTES: " + mensaje, 3, true);
        return;
    }
    if (numDuplicado == "") {
        for (var i in componentesDUP_Rec) {
            numDuplicado += $.trim($(componentesDUP_Rec[i].id).val()) + "-";
        }
        numDuplicado = numDuplicado.substr(0, numDuplicado.length - 1);

    }
    ;
    ajaxGeneral("buscarDuplicadoVMA.htm", {
        numDuplicado: numDuplicado,
        opcionDuplicado: opcionDuplicado
    },
            function () {
                $("#txtNumInspeccionDUP_Vma").blur();
                setMensaje("#msjDuplicados_Vma", "BUSCANDO...", 1);
            }, function (datare) {
        ejecutarSuccessDefault(datare, function (mensaje, datar) {
            $("#msjDuplicados_Vma").html(mensaje);
            $("#hddNumDup_Rec").val(datar);
            imprimirDuplicado_DUP_Vma(datar);
        }, function (mensaje) {
            $("#msjDuplicados_Vma").html(mensaje);
            $(componentesDUP_Rec[0].id).focus();
        }, function (mensaje) {
            $("#msjDuplicados_Vma").html(mensaje);
            $(componentesDUP_Rec[0].id).focus();
        });
    }, function () {
        $(componentesDUP_Rec[0].id).focus();
    }, function () {
        $(componentesDUP_Rec[0].id).focus();
    });
}

function crearTablaDuplicados_Vma(tabla) {

    var c = ['id', 'Duplicados'];
    var cm = [
        {
            name: 'id',
            index: 'id',
            key: true,
            hidden: true,
            align: 'center',
            sortable: false
        }, {
            name: 'duplicado',
            index: 'duplicado',
            width: 300,
            align: 'left',
            sortable: false

        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 300,
        caption: 'Duplicados',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 16,
        rowList: [16],
        viewrecords: true,
        viewGrid: true,
        hidegrid: false,
        align: 'center',
        cmTemplate: {
            title: false
        },
        onSelectRow: function (rowid, status, e) {
            var idInput = $("#listDuplicados_vma input[value='" + rowid + "']").attr("id");
            if (status && $("#hddOpcionDUP_Vma").val() != rowid.toString()) {
                mdch("#" + idInput, true);
                seleccionarReporteDUP_Vma(rowid);
            }
        }
    });
    var grid = tabla.split("#", tabla.length)[1];
    $("#gview_" + grid + " > .ui-jqgrid-titlebar").hide();
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
}

function seleccionarReporteDUP_Vma(numDuplicado) {
    var msje = "";
    $(".divReporteRecDuplicados").each(function () {
        $(this).hide();
    });
    $("#hddOpcionDUP_Vma").val(numDuplicado);
    $(".divReporteRecDuplicados").find("input[type=text]").val(""); 
    ocultarDiv();
    switch (Number(numDuplicado)) {
        case 1:
            $("#divInspeccion").show();
            $("#txtNumInspeccionDUP_Vma").focus();
            msje = "INGRESE N&Uacute;MERO DE ACTA DE INSPECCI&Oacute;N UND(ANEXO 3)";
            break;
        case 2:
            $("#divTomaMuestra").show();
            $("#txtIdCorrDesagueIndustrialInspeccionDUP_Vma").focus();
            msje = "INGRESE N&Uacute;MERO DE TOMA MUESTRA UND";
            break;
        case 3:
            $("#divAsignacion").show();
            $("#txtIdAsignacionPlazoDUP_Vma").focus();
            msje = "INGRESE N&Uacute;MERO DE ASIGNACION DE PLAZO";
            break;
    }
    setMensaje("#msjDuplicados_Vma", msje, MSG.INFO, true);
}

function ocultarDiv(){
     $("#divInspeccion").hide();
     $("#divTomaMuestra").hide();
     $("#divAsiganacion").show();
}

function imprimirDuplicado_DUP_Vma(datar) {
    var numDup = datar;
    switch ($("#hddOpcionDUP_Vma").val()) {
        case '1':
            $.download('imprimirInspeccionUnd.htm', 'filename=reporte&format=pdf&numInspeccionUnd=' + $("#txtNumInspeccionDUP_Vma").val(), "btnImprimirDUP_Vma", "msjDuplicados_Vma", "GENERANDO INSPECCION", "INSPECCION GENERADA CORRECTAMENTE", "INSPECCION");
            break;
        case '2':
            $.download('imprimirRegistroResultadosTomaMuestraUnd.htm', 'filename=reporte&format=pdf&id_corr_desague_industrial_inspeccion=' + $("#txtIdCorrDesagueIndustrialInspeccionDUP_Vma").val(), "btnImprimirDUP_Vma", "msjDuplicados_Vma", "GENERANDO TOMA DE MUESTRA", "TOMA DE MUESTRA GENERADA CORRECTAMENTE", "TOMA DE MUESTRA");
            break;
        case '3':
            $.download('imprimirAsignacionPlazoUnd.htm', 'filename=reporte&format=pdf&id_corr_asignacion_plazo=' + $("#txtIdAsignacionPlazoDUP_Vma").val(),  "btnImprimirDUP_Vma", "msjDuplicados_Vma", "GENERANDO IMPRESION", "ASIGNACION IMPRESA CORRECTAMENTE", "ECOEFICIENCIA");

    }
    ;
}