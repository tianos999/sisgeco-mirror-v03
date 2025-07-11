var componentesDUP_Rec = [];
function inicializar_vma_cartas() {
    $("#btnImprimirCARTAS_VMA").button();
    $("#txtNumInscripcionCARTAS_VMA").focus();
    saltoSiguiente("#txtNumInspeccionCARTAS_VMA", "#btnImprimirCARTAS_VMA", "num");
    estilizaBoton("#btnImprimirCARTAS_VMA", BTN.IMPRIMIR);
  //  $("#radCartas_Vma").val(1);
    $("#hddOpcionCARTAS_VMA").val(1);
}

function after_ready_vma_cartas(fechaActual) {
    $("#btnImprimirCARTAS_VMA").click(function () {
        verificarCartaUsuarioUnd();
    });
    crearTablaDuplicadosCartas_Vma("#listCartas_vma");
    $("input[name=radCartas_Vma]").click(function () {
        if ($("#hddOpcionCARTAS_VMA").val() != $(this).val())
            $("#listCartas_vma").setSelection($(this).val());
    });
}

function crearTablaDuplicadosCartas_Vma(tabla) {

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
            var idInput = $("#listCartas_vma input[value='" + rowid + "']").attr("id");
            if (status && $("#hddOpcionCARTAS_VMA").val() != rowid.toString()) {
                mdch("#" + idInput, true);
                seleccionarReporteCARTAS_VMA(rowid);
            }
        }
    });
    var grid = tabla.split("#", tabla.length)[1];
    $("#gview_" + grid + " > .ui-jqgrid-titlebar").hide();
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
}

function seleccionarReporteCARTAS_VMA(numDuplicado) {
    var msje = "";
    $(".divReporteRecDuplicados").each(function () {
        $(this).hide();
    });
    $("#hddOpcionCARTAS_VMA").val(numDuplicado);
    $(".divReporteRecDuplicados").find("input[type=text]").val("");
    switch (Number(numDuplicado)) {
        case 1:
        case 2:    
        case 3:   
        case 4:
        case 5:
        case 6: 
        case 7:    
            $("#divSuministro").show();
            $("#txtNumInspeccionCARTAS_VMA").focus();
            msje = "INGRESE N&Uacute;MERO DE SUMINISTRO";
            break;
            
    }
    setMensaje("#msjCartas_Vma", msje, MSG.INFO, true);
}

function verificarCartaUsuarioUnd() {
    var exito = false;
    ajaxGeneral("verificarCartaUsuarioUnd.htm", {
        opcion: $("#hddOpcionCARTAS_VMA").val(),
        numInscripcion: $("#txtNumInscripcionCARTAS_VMA").val()
    }, function () {
        setMensaje("#msjCartas_Vma", "BUSCANDO CARTA...", 1);
        // adcoui("#btnBuscarAMP_VMA", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#msjCartas_Vma").html(mensaje);
            var objeto = JSON.parse(datare);
            if(objeto){
                  imprimirDuplicado_CARTAS_VMA();
            }
        }, function (mensaje) {
            $("#msjCartas_Vma").html(mensaje);
            $("#btnAutorizarAMP_VMA").button("option", "disabled", true);
            adcoui("#btnBuscarAMP_VMA", true);
        }, function (mensaje) {
            $("#msjCartas_Vma").html(mensaje);
            $("#btnAutorizarAMP_VMA").button("option", "disabled", true);
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#msjCartas_Vma").html(mensaje);
        $("#btnAutorizarAMP_VMA").button("option", "disabled", true);
    }, function () {
        //adcoui("#btnBuscarAMP_VMA", false);
    });
}


function imprimirDuplicado_CARTAS_VMA() {
    $.download('imprimirCartasVma.htm', 'filename=reporte&format=pdf&opcion=' + $("#hddOpcionCARTAS_VMA").val() + '&numInscripcion=' + $("#txtNumInscripcionCARTAS_VMA").val(), "btnImprimirCARTAS_VMA", "msjCartas_Vma", "GENERANDO CARTA", "CARTA GENERADA CORRECTAMENTE", "CARTA");

}