var listaAnioREP_ECO;
var listaMesREP_ECO;
var arrayComponentes_ECO;
var arrayParameters_ECO;
var arrayChecks_ECO;
var msjarrayChecks_ECO;


function inicializar_eco_reportes() {
    $("input[name=bREP_ECO]").click(function () {
        $("#list48REP_ECO").setSelection($(this).val());
    });
    $("#btnGenerarREP_ECO").button();
    estilizaBoton("#btnGenerarREP_ECO", BTN.GENERAR);
    $("#divRepAnio_ECO").hide();
    $("#div_Rep_Excel").hide();
}

function after_ready_eco_reportes(parListaAnio, parListaMes, mydataReportesECO) {
    listaAnioREP_ECO = parListaAnio;
    listaMesREP_ECO = parListaMes;
    console.log(parListaAnio);
    cargaDataAutoComp(getAniosRep_ECO(), "#txt_id_anioRep_ECO", "#txt_desc_anioRep_ECO", "#btnGenerarREP_ECO", null, null, "20001");
    cargaDataAutoComp(getAniosRep_ECO(), "#txt_id_aniosRep_ECO", "#txt_desc_aniosRep_ECO", "#btnGenerarREP_ECO", null, null, "20001");
    cargaDataAutoComp(getMesesRep_ECO(), "#txt_id_mesRep_ECO", "#txt_desc_mesRep_ECO", "#txt_id_aniosRep_ECO", null, null, "20001");

    jQuery("#list48REP_ECO").jqGrid({
        data: mydataReportesECO,
        datatype: "local",
        height: 'auto',
        rowNum: 32,
        width: 'auto',
        rowList: [32],
        colNames: ['No', 'Id', 'Tipo de Reporte', 'Reporte'],
        colModel: [
            {
                name: 'num',
                index: 'num',
                width: 25,
                sorttype: "int",
                align: 'center'
            },
            {
                name: 'id',
                index: 'id',
                width: 25,
                sorttype: "int",
                align: 'center',
                hidden: true
            },
            {
                name: 'invdate',
                index: 'invdate',
                width: 400,
                align: 'left',
                classes: 'textUpper'
            },
            {
                name: 'name',
                index: 'name',
                width: 200,
                align: 'center',
                editable: true
            }
        ],
        viewrecords: true,
        sortname: 'num',
        groupingView: {
            groupField: ['name']
        },
        onSelectRow: function (rowid, status, e) {
            var idRadio = $("#list48REP_ECO input[value='" + rowid + "']").attr("id");
            if (status) {
                mdch("#" + idRadio, true);
                seleccionarReporteREP_ECO(rowid);
            }
        }
    });
    $.addBtnImprimir("#list48REP_ECO");


    $("#btnGenerarREP_ECO").button();
    estilizaBoton("#btnGenerarREP_ECO", BTN.GENERAR);
    $(".divReporteECO").each(function () {
        $(this).hide();
    });


    setMensaje("#msjReporte_ECO", "", 1);
//    $("#chkSoloUsuariosHabilitadosRep_ECO").on("change", function () {
//        obtenerUsuariosSistemaFlagHabilitados("#txtIdUsuarioRegistroRep_ECO", "#txtDescUsuarioRegistroRep_ECO", "#btnGenerarREP_ECO", "#msjReporte_ECO",valch("#chkSoloUsuariosHabilitadosRep_ECO"));
//    });
}
function getMesesRep_ECO() {
    var meses = listaMesREP_ECO;
    return meses;
}

function getAniosRep_ECO() {
    var anios = listaAnioREP_ECO;
    return anios;
}

function generarReporteECO() {
    $("#msjReporte_ECO").text("");
    var mensaje = evaluarCamposVacios(arrayComponentes_ECO, null, false);
    mensaje += evaluarChecksMarcados(arrayChecks_ECO, mensaje, msjarrayChecks_ECO);

    if ($.trim(mensaje).length !== 0)
    {
        $("#msjReporte_ECO").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else
    {
        if (!$("#txt_id_anioREP_ECO").is(":hidden") && $("#txt_id_anioREP_ECO").val() === -1 & $("#txt_id_mesREP_ECO").val() !== -1 & $('input[name=bREP_ECO]:checked').attr('value') === 4)
            $("#msjReporte_ECO").html("<span class='lbFracaso'>ES NECESARIO QUE INGRESE EL A&Ntilde;O DE REGISTRO, PARA BUSCAR POR MES DE REGISTRO</span>");
        else {
            var formatoExceloPDF_ECO_REPORTES = false;
            switch ($('input[name=bREP_ECO]:checked').attr('value')) {
                case '1':
                    formatoExceloPDF_ECO_REPORTES = true;
                    break;
            }
            var numero_reporte = $('input[name=bREP_ECO]:checked').attr('value');
            var dataReport = {
                filename: "reporte",
                format: ((formatoExceloPDF_ECO_REPORTES) ? ($("#chkExcel_ECO").is(":checked") ? "xls" : "pdf") : "pdf"),
                nro_rep: numero_reporte,
                parametros: serializeParametrosRequest(arrayParameters_ECO)
            };
            $.download('GenerarReporteEcoeficiencia.htm', $.param(dataReport), "btnGenerarREP_ECO", "msjReporte_ECO", "GENERANDO REPORTE...",
                    "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
        }


    }

}

function seleccionarReporteREP_ECO(sel) {
    $("#msjReporte_ECO").text("");
//    var sel=$('input[name=bREP_ECO]:checked').attr('value');
    $(".divReporteECO").find("input[type=text]").val("");
    adcoui("#btnGenerarREP_ECO", true);
    $(".divReporteECO").each(function () {
        $(this).hide();
    });
    var componentes = {};
    switch (sel) {
        case '1':
            $("#divRepAnio_ECO").show();
            $("#div_Rep_Excel").show();
            completaValores_ECO([1]);
            arrayParameters_ECO = arrayComponentes_ECO;
            break;
        case '2':
            $("#divRepAnioMes_ECO").show();
            completaValores_ECO([2,3]);
            arrayParameters_ECO = arrayComponentes_ECO;
            break;
    }
}


//Se agrego los valores tipoDato y key para fines de serializar los parametros
function completaValores_ECO(arrComponentes) {
    arrayComponentes_ECO = [];
    arrayChecks_ECO = [];
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 1:
                arrayComponentes_ECO = arrayComponentes_ECO.concat([
                    {
                        "id": "#txt_id_anioRep_ECO",
                        "descripcion": "A\xd1O",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "anio"
                    }]);
                break;
            case 2:
                arrayComponentes_ECO = arrayComponentes_ECO.concat([
                    {
                        "id": "#txt_id_mesRep_ECO",
                        "descripcion": "Mes",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "mes"
                    }]);
                break;
            case 3:
                arrayComponentes_ECO = arrayComponentes_ECO.concat([
                    {
                        "id": "#txt_id_aniosRep_ECO",
                        "descripcion": "A\xd1O",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "anio"
                    }]);
                break;
        }
    }
}

function limpia_espacios(id) {
    return $.trim(id);
}
function habilitar_ECO() {
    $("#msjReporte_ECO").text("");
    $("#btnGenerarREP_ECO").button("option", "disabled", false);
}


function limpiaDatDoc() {
    $("#txtNroDoc_ECO").val("");
    $("#txtIdTipoDocRep_ECO").val("");
    $("#txtDescTipoDocRep_ECO").val("");
}

function getAniosRep_ECO() {
    var anios = listaAnioREP_ECO;
    return anios;
}



