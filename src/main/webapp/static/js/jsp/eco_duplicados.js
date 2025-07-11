var componentesDUP_Rec = [];
function inicializar_ecoeficiencia_duplicados() {
    $("#btnImprimirDUP_ECO").button();
    $("#txtNumFichaDUP_ECO").focus();
    saltoSiguiente("#txtNumFichaDUP_ECO", "#btnImprimirDUP_ECO", "num");
    estilizaBoton("#btnImprimirDUP_ECO", BTN.IMPRIMIR);
    $("#btnImprimirDUP_ECO").click(function () {
        buscarDuplicados_ECO();
    });
    crearTablaDuplicados_ECO("#listDuplicados_ECO");
    $("input[name=radDuplicados_ECO]").click(function () {
        if ($("#hddOpcionDUP_ECO").val() != $(this).val())
            $("#listDuplicados_ECO").setSelection($(this).val());
    });

}

function buscarDuplicados_ECO() {
    var mensaje = "", numDuplicado = "";
    var opcionDuplicado = $("#hddOpcionDUP_ECO").val();
    if (opcionDuplicado == "") {
        setMensaje("#msjDuplicados_ECO", "DEBE SELECCIONAR UN DUPLICADO", 2, true);
        return;
    }
    switch (opcionDuplicado) {
        case '1':
            componentesDUP_Rec = [{
                    id: "#txtNumFichaDUP_ECO",
                    descripcion: "NUMERO_FICHA_ECOEFICIENCIA"
                }];
            break;
    }
    mensaje = mensaje == "" ? evaluarCamposVacios(componentesDUP_Rec) : mensaje;
    if ($.trim(mensaje).length != 0) {
        setMensaje("#msjDuplicados_ECO", "CAMPOS FALTANTES: " + mensaje, 3, true);
        return;
    }

    if (numDuplicado == "") {
        for (var i in componentesDUP_Rec) {
            numDuplicado += $.trim($(componentesDUP_Rec[i].id).val()) + "-";
        }
        numDuplicado = numDuplicado.substr(0, numDuplicado.length - 1);
    }
    ajaxGeneral("buscarDuplicadoEcoeficiencia.htm", {
        numDuplicado: numDuplicado,
        opcionDuplicado: opcionDuplicado
    },
            function () {
                $("#txtNumFichaDUP_ECO").blur();
                setMensaje("#msjDuplicados_ECO", "BUSCANDO...", 1);
            }, function (datare) {
        ejecutarSuccessDefault(datare, function (mensaje, datar) {
            $("#msjDuplicados_ECO").html(mensaje);
            $("#hddNumDup_Rec").val(datar);
            imprimirDuplicado_DUP_ECO();
        }, function (mensaje) {
            $("#msjDuplicados_ECO").html(mensaje);
            $(componentesDUP_Rec[0].id).focus();
        }, function (mensaje) {
            $("#msjDuplicados_ECO").html(mensaje);
            $(componentesDUP_Rec[0].id).focus();
        });
    }, function () {
        $(componentesDUP_Rec[0].id).focus();
    }, function () {
        $(componentesDUP_Rec[0].id).focus();
    });
}

function crearTablaDuplicados_ECO(tabla) {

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
            var idInput = $("#listDuplicados_ECO input[value='" + rowid + "']").attr("id");
            if (status && $("#hddOpcionDUP_ECO").val() != rowid.toString()) {
                mdch("#" + idInput, true);
                $("#hddOpcionDUP_ECO").val(rowid);
            }
        }
    });
    var grid = tabla.split("#", tabla.length)[1];
    $("#gview_" + grid + " > .ui-jqgrid-titlebar").hide();
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
}


function imprimirDuplicado_DUP_ECO() {
    switch ($("#hddOpcionDUP_ECO").val()) {
        case '1':
            $.download('imprimirFichaEcoeficiencia.htm', 'filename=reporte&format=pdf&idCorrFichaEcoeficiencia=' + $("#txtNumFichaDUP_ECO").val(), "btnImprimirDUP_ECO", "msjDuplicados_ECO", "GENERANDO INSPECCION", "INSPECCION GENERADA CORRECTAMENTE", "INSPECCION");
            break;
    }
    ;
}