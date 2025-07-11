/*  
 * @autor pk
 */
var arrayComponentes_Mac;
var arrayParameters_Mac;
var tabSelREP_Mac = 0;
var listaProblemasReportes = null;
function after_ready_mac_reportes(listaAnio, listaMes, fechaActual, listaTipoModalidadProblemaReclamo, listaArea, listaUsuarios, listaPozosAgua, listaTipoBusquedaTipoDocumento, listaEstadoPagoSolicitud, listaEstadoAtencionSolicitud, listaProblemas, listaServicios, myDataTablaMacREP_Mac, myDataTablaConvREP_Mac, myDataTablaProbREP_Mac, myDataTablaReclamoREP_Mac, myDataTablaDespachoAguaREP_Mac,myDataTablaOtrosREP_Mac, listaDocumentos, listaTipoProblema,listaZonales) {
    crearComponentesREP_Mac(listaMes, listaAnio, listaTipoModalidadProblemaReclamo, listaArea, listaUsuarios, listaPozosAgua, listaTipoBusquedaTipoDocumento, listaEstadoPagoSolicitud, listaEstadoAtencionSolicitud, listaProblemas, listaServicios, myDataTablaMacREP_Mac, myDataTablaConvREP_Mac, myDataTablaProbREP_Mac, myDataTablaReclamoREP_Mac, myDataTablaDespachoAguaREP_Mac,myDataTablaOtrosREP_Mac, listaDocumentos, listaTipoProblema,listaZonales);
    asignarEventosREP_Mac(fechaActual);
    iniciarREP_Mac();
    listaProblemasReportes = listaProblemas;
}

function crearComponentesREP_Mac(listaMes, listaAnio, listaModalidadProblema, listaTipoAreaSolicitud, listaUsuarios, listaPozosAgua, listaTipoBusquedaTipoDocumento, listaEstadoPagoSolicitud, listaEstadoAtencionSolicitud, listaProblemas, listaServicios,
        myDataTablaMacREP_Mac, myDataTablaConvREP_Mac, myDataTablaProbREP_Mac, myDataTablaReclamoREP_Mac, myDataTablaDespachoAguaREP_Mac,myDataTablaOtrosREP_Mac, listaDocumentos, listaTipoProblema,listaZonales) {
    var estadoProblema = [{
            id: "0",
            descripcion: "TODOS"
        }, {
            id: "1",
            descripcion: "PENDIENTES"
        }, {
            id: "2",
            descripcion: "CON CONFORMIDAD"
        }];
    listaModalidadProblema.push({
        id: "0",
        descripcion: "TODOS"
    });
    
    var estadoProcesoReclamo = [
        {id: "0", descripcion: "TODOS"},
        {id: "1", descripcion: "NO FINALIZADOS"},
        {id: "2", descripcion: "FINALIZADOS"}
    ];
    //    listaTipoAreaSolicitud.push({
    //        id:"-1",
    //        descripcion:"TODOS"
    //    });
    //    listaUsuarios.push({
    //        id:"0",
    //        descripcion:"TODOS"
    //    });
    listaModalidadProblema.sort(sortById);
    $("#btnGenerarREP_MAC").button();
    estilizaBoton("#btnGenerarREP_MAC", BTN.GENERAR);

    crearTablaMacREP_Mac(myDataTablaMacREP_Mac);
    crearTablaConvREP_Mac(myDataTablaConvREP_Mac);
    crearTablaProbREP_Mac(myDataTablaProbREP_Mac);
    crearTablaReclamoREP_Mac(myDataTablaReclamoREP_Mac);
    crearTablaDespachoAguaREP_Mac(myDataTablaDespachoAguaREP_Mac);
    crearTablaOtrosREP_Mac(myDataTablaOtrosREP_Mac);

    cargaDataAutoComp(listaMes, "#txt_id_mesRep_Mac", "#txt_desc_mesRep_Mac", "#txt_id_anioRep_Mac", null, null, "20002");
    cargaDataAutoComp(listaAnio, "#txt_id_anioRep_Mac", "#txt_desc_anioRep_Mac", "#btnGenerarREP_MAC", null, null, "20001");
    cargaDataAutoComp(listaAnio, "#txt_id_DA_anioRep_Mac", "#txt_desc_DA_anioRep_Mac", "#btnGenerarREP_MAC", null, null, "20001");
    cargaDataAutoComp(listaModalidadProblema, "#txtIdModalidadProbRep_Mac", "#txtDescModalidadProbRep_Mac", "#txt_fechaInicioRep_Mac", null, 1, "8012");
    cargaDataAutoComp(estadoProblema, "#txtIdEstadoAtencionProbRep_Mac", "#txtDescEstadoAtencionProbRep_Mac", "#txtIdModalidadProbRep_Mac", null, 1);
    cargaDataAutoComp(estadoProcesoReclamo, "#txtIdEstadoProcesoReclamoRep_Mac", "#txtDescEstadoProcesoReclamoRep_Mac", "#chkExcelRep_Mac", null, 1);
    cargaDataAutoComp(listaUsuarios, "#txt_id_usuarioRep_Mac", "#txt_desc_usuarioRep_Mac", "#txt_id_areaRep_Mac");
    cargaDataAutoComp(listaTipoAreaSolicitud, "#txt_id_areaRep_Mac", "#txt_desc_areaRep_Mac", "#txt_fechaInicioRep_Mac");
    cargaDataAutoComp(listaPozosAgua, "#txtIdPozoDespachoRep_Mac", "#txtDescPozoDespachoRep_Mac", "#txtFechaDespachoRep_Mac", null);
    cargaDataAutoComp(listaTipoBusquedaTipoDocumento, "#txtIdTipoDocumentoRep_Mac", "#txtDescTipoDocumentoRep_Mac", "#txtNumeroDocumentoRep_Mac");
    listaTipoProblema.push({
        id: "0",
        descripcion: "TODOS"
    });
    listaTipoProblema.sort(sortById);
    listaProblemas.push({
        id: "0",
        descripcion: "TODOS"
    });
    listaProblemas.sort(sortById);
    cargaDataAutoComp(listaProblemas, "#txtIdProblemaRep_Mac", "#txtDescProblemaRep_Mac", "#btnGenerarREP_MAC");
    cargaDataAutoComp(listaTipoProblema, "#txtIdTipoProblemaRep_Mac", "#txtDesTipoProblemaRep_Mac", "#txtIdProblemaRep_Mac",
        function(idTipoProblema) {
            if(idTipoProblema =="0"){
                asignarValorAC("#txtIdProblemaRep_Mac", "#txtDescProblemaRep_Mac","");
                cargaDataAutoComp(listaProblemas, "#txtIdProblemaRep_Mac", "#txtDescProblemaRep_Mac", "#btnGenerarREP_MAC");
                $("#txtIdProblemaRep_Mac").focus();
            }else{
                getListaReclamoProblemaPorTipo(RECLAMO_PROBLEMA.PROBLEMA, idTipoProblema, "#txtIdProblemaRep_Mac", "#txtDescProblemaRep_Mac", "#btnGenerarREP_MAC",
                null, null, null, true);
            }
        }, 1, '9010'
    );
    
    listaEstadoAtencionSolicitud.push({
        id: "-1",
        descripcion: "TODOS"
    });
    listaEstadoAtencionSolicitud.sort(sortById);
    cargaDataAutoComp(listaEstadoAtencionSolicitud, "#txtIdEstadoAtencionSolicitudRep_Mac", "#txtDescEstadoAtencionSolicitudRep_Mac", "#txtIdEstadoPagoSolicitudRep_Mac");
    listaEstadoPagoSolicitud.push({
        id: "-1",
        descripcion: "TODOS"
    });
    listaEstadoPagoSolicitud.sort(sortById);
    cargaDataAutoComp(listaEstadoPagoSolicitud, "#txtIdEstadoPagoSolicitudRep_Mac", "#txtDescEstadoPagoSolicitudRep_Mac", "#txtIdAreaSolicitudRep_Mac");
    var listaTipoAreaSolicitudTodos = listaTipoAreaSolicitud.slice(0);
    listaTipoAreaSolicitudTodos.push({
        id: "-1",
        descripcion: "TODAS"
    });
    listaTipoAreaSolicitudTodos.sort(sortById);
    cargaDataAutoComp(listaTipoAreaSolicitudTodos, "#txtIdAreaSolicitudRep_Mac", "#txtDescAreaSolicitudRep_Mac", "#txtNumeroDocumentoRep_Mac");
    listaServicios.push({
        id: "-1",
        descripcion: "TODOS"
    });
    listaServicios.sort(sortById);
    cargaDataAutoComp(listaServicios, "#txtIdServicioSolicitadoRep_Mac", "#txtDescServicioSolicitadoRep_Mac", "#btnGenerarREP_MAC");
    listaDocumentos.push({
        id: "-1",
        descripcion: "TODOS"
    });
    listaDocumentos.sort(sortById);
    cargaDataAutoComp(listaDocumentos, "#txtIdDocumentoRep_Mac", "#txtDescDocumentoRep_Mac", "#btnGenerarREP_MAC");
    asignarValorAC("#txtIdDocumentoRep_Mac", "#txtDescDocumentoRep_Mac", -1);   
    listaUsuarios.push({
        id: "-1",
        descripcion: "TODOS"
    });
    listaUsuarios.sort(sortById);
    cargaDataAutoComp(listaUsuarios, "#txtIdUsuarioRep_Mac", "#txtDescUsuarioRep_Mac", "#txtIdDocumentoRep_Mac");
    

    $("#tabsREP_Mac").tabs({
        select: function (a, ui) {
            tabSelREP_Mac = ui.index;
            switch (ui.index) {
                case 0:
                    $("#txtIdTablaREP_MAC").val("#listMacREP_MAC");
                    break;
                case 1:
                    $("#txtIdTablaREP_MAC").val("#listConvREP_MAC");
                    break;
                case 2:
                    $("#txtIdTablaREP_MAC").val("#listProbREP_MAC");
                    break;
                case 3:
                    $("#txtIdTablaREP_MAC").val("#listReclamoREP_MAC");
                    break;
                case 4:
                    $("#txtIdTablaREP_MAC").val("#listDespachoAguaREP_MAC");
                    break;
                case 5:
                    $("#txtIdTablaREP_MAC").val("#listOtrosREP_MAC");
                    break;    
            }
            ocultarybloquearREP_Mac();
        }
    });
    cargaDataAutoComp(listaZonales, "#txtIdCorrZonalRep_MAC", "#txtDescZonalRep_MAC", "#btnGenerarREP_MAC");

}

function crearTablaMacREP_Mac(myDataTablaMacREP_Mac) {
    crearTablaREP_Mac("#listMacREP_MAC", "#plistMacREP_MAC", myDataTablaMacREP_Mac);
}

function crearTablaConvREP_Mac(myDataTablaConvREP_Mac) {
    crearTablaREP_Mac("#listConvREP_MAC", "#plistConvREP_MAC", myDataTablaConvREP_Mac);
}

function crearTablaProbREP_Mac(myDataTablaProbREP_Mac) {
    crearTablaREP_Mac("#listProbREP_MAC", "#plistProbREP_MAC", myDataTablaProbREP_Mac);
}

function crearTablaReclamoREP_Mac(myDataTablaReclamoREP_Mac) {
    crearTablaREP_Mac("#listReclamoREP_MAC", "#plistReclamoREP_MAC", myDataTablaReclamoREP_Mac);
}

function crearTablaDespachoAguaREP_Mac(myDataTablaDespachoAguaREP_Mac) {
    crearTablaREP_Mac("#listDespachoAguaREP_MAC", "#listDespachoAguaREP_MAC", myDataTablaDespachoAguaREP_Mac);
}

function crearTablaOtrosREP_Mac(myDataTablaOtrosREP_Mac) {
    crearTablaREP_Mac("#listOtrosREP_MAC", "#plistOtrosREP_MAC", myDataTablaOtrosREP_Mac);
}

function crearTablaREP_Mac(tabla, pie, data) {
    jQuery(tabla).jqGrid({
        data: data,
        datatype: "local",
        height: 'auto',
        width: '680',
        rowList: [15],
        colNames: ['id', 'No', 'Tipo de Reporte', 'Reporte'],
        colModel: [
            {
                name: 'id',
                index: 'id',
                width: 25,
                sorttype: "int",
                align: 'center',
                hidden: true
            },
            {
                name: 'num',
                index: 'num',
                width: 30,
                sorttype: "int",
                align: 'center'
            },
            {
                name: 'invdate',
                index: 'invdate',
                width: 550,
                align: 'left',
                classes: 'textUpper'
            },
            {
                name: 'name',
                index: 'name',
                width: 100,
                align: 'center',
                editable: true
            }
        ],
        pager: pie,
        viewrecords: true,
        sortname: 'id',
        groupingView: {
            groupField: ['name']
        },
        onSelectRow: function (rowid, status, e) {
//            var idInput = $.trim($("#listDuplicados_Mac").getCell(rowid,'duplicado')).split('"')[1];
            var idRadio = $("#tabsREP_Mac input[value='" + rowid + "']").attr("id");
            if (status) {
                mdch("#" + idRadio, true);
                console.log("rowid: " + rowid);
                seleccionarReporteREP_Mac(rowid);
            }
        }
    });
    $.addBtnImprimir(tabla);
}

function asignarEventosREP_Mac(fechaActual) {
    /*var dates = $("#txt_fechaInicioRep_Mac, #txt_fechaFinRep_Mac").datepicker({
     changeMonth: true,
     changeYear: true,
     numberOfMonths: 1,
     dateFormat: 'dd/mm/yy',
     onSelect: function (selectedDate) {
     var option = this.id == "txt_fechaInicioRep_Mac" ? "minDate" : "maxDate",
     instance = $(this).data("datepicker");
     var date = $.datepicker.parseDate(
     instance.settings.dateFormat ||
     $.datepicker._defaults.dateFormat,
     selectedDate, instance.settings);
     dates.not(this).datepicker("option", option, date);
     if (this.id == "txt_fechaInicioRep_Mac") {
     var depart = $.datepicker.parseDate('dd/mm/yy', selectedDate);
     var sel = $('input[name=bMacREP_MAC]:checked').attr('value');
     
     if (sel == '3' || sel == '4')
     {
     depart.setDate(depart.getDate() + parseInt('35'));
     dates.not(this).datepicker("option", "maxDate", depart);
     }
     }
     },
     beforeShow: function () {
     //alert("before");
     }
     });*/
    $("#txt_fechaInicioRep_Mac").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActualRepMac,
        onSelect: function () {
            $("#txt_fechaFinRep_Mac").datepicker("option", "minDate", $("#txt_fechaInicioRep_Mac").val());
            if ($("#txt_fechaInicioRep_Mac").val() == fechaActualRepMac) {
                $("#txt_fechaFinRep_Mac").val(fechaActualRepMac);
            }
            setTimeout(function () {
                $("#txt_fechaFinRep_Mac").focus();
            }, 100);
        }
    });
    $("#txt_fechaInicioRep_Mac").mask("99/99/9999");
    $("#txt_fechaFinRep_Mac").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActualRepMac
    });
    $("#txt_fechaFinRep_Mac").mask("99/99/9999");
    /*
     $("#txt_fechaInicioRep_Mac").datepicker({
     changeMonth: true,
     changeYear: true,
     dateFormat: 'dd/mm/yy',
     maxDate: fechaActual
     });*/
    $("#txt_fechaFinRep_Mac").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txtFechaDespachoRep_Mac").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual
    });

    crearDialog({
        div: "#dialog-opcRepHistRecREP_MAC",
        escape: true,
        titulo: "SELECCIONE OPCI\xD3N PARA EL REPORTE",
        funcionOpen: null,
        ancho: 280,
        alto: 125,
        mostrarBotonClose: true
    });

    $("#txt_fechaInicioRep_Mac").click(function () {
        $("#txt_fechaInicioRep_Mac").val("");
        $("#txt_fechaFinRep_Mac").val("");
        $("#txt_fechaInicioRep_Mac").datepicker("refresh");
    });

    buscaEscogeDocumento({
        input: "#txtNumReclamoRep_Mac",
        btn: "#btnGenerarREP_MAC",
        tipo: TIPO_DOC_BED.RECLAMO
    });

    $("#chkRangoFechas_Rep_Mac").click(function () {
        if ($("#chkRangoFechas_Rep_Mac").is(":checked")) {
            $("#div_Rep_Mac_3").show();
            $("#txt_fechaInicioRep_Mac").focus();
            completaValores_Mac([6, 3, 4]);
            arrayParameters_Mac = arrayComponentes_Mac;
            agregaComponentesNoObligatoriosMac([0, 1]);
            saltoSiguiente("#txtnum_inscripcionRep_Mac", "#txt_fechaInicioRep_Mac");
            saltoSiguiente("#txt_fechaInicioRep_Mac", "#txt_fechaFinRep_Mac");
            saltoSiguiente("#txt_fechaFinRep_Mac", "#btnGenerarREP_MAC");
            buscaEscogeSuministro({
                input: "#txtnum_inscripcionRep_Mac",
                next: "#txt_fechaInicioRep_Mac",
                btn: ""
            });
        } else {
            $("#div_Rep_Mac_3").hide();
            $("#txtnum_inscripcionRep_Mac").focus();
            completaValores_Mac([6]);
            arrayParameters_Mac = arrayComponentes_Mac;
            saltoSiguiente("#txtnum_inscripcionRep_Mac", "#btnGenerarREP_MAC");
            buscaEscogeSuministro({
                input: "#txtnum_inscripcionRep_Mac",
                next: "",
                btn: "#btnGenerarREP_MAC"
            });
        }
    });

    $("input[name=bMacREP_MAC]").click(function () {
        $($("#txtIdTablaREP_MAC").val()).setSelection($(this).val());
    });
    
    $("#txtOficioRep_Mac").mask("9999-9999", {
        placeholder: "0"
    });
}

function seleccionarReporteREP_Mac(sel) {
    adcoui("#btnGenerarREP_MAC", true);
//    var sel=$('input[name=bMacREP_MAC]:checked').attr('value');
//    $("#listMacREP_MAC").setSelection(sel);
    $(".divReporteMac").each(function () {
        $(this).hide();
    });
    $(".divReporteMac").find("input[type=text]").val("");
    $("#mensaje_MAC_REP").html("");
    switch (sel) {
        case '1': // Detalle del Medidor 
            $("#div_Rep_Mac_1").hide();
            $("#div_Rep_Mac_2").show();
            $("#divPDMac21").show();
            completaValores_Mac([2]);
            arrayParameters_Mac = arrayComponentes_Mac;
            $("#txtIdMedidorRep_Mac").focus();
            saltoSiguiente("#txtIdMedidorRep_Mac", "#btnGenerarREP_MAC");
            break;
            /*case '2':
             $("#div_Rep_Mac_1").show();
             $("#divPDMac11").show();
             $("#divPDMac12").show();
             completaValores_Mac([0, 1]);
             arrayParameters_Mac = arrayComponentes_Mac;
             autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#btnGenerarREP_MAC", true);
             break;*/
        case '2'://REPORTE DE SOLICITUDES
            $("#div_Rep_Mac_1").show();
            $("#divPDMac11").show();
            $("#divPDMac12").show();
            $("#div_Rep_Mac_3").show();
            $("#div_Rep_Mac_12").show();
            $("#div_Rep_Mac_11").show();
            completaValores_Mac([0, 1, 20, 21, 22, 25]);
            arrayParameters_Mac = arrayComponentes_Mac;
            agregaComponentesNoObligatoriosMac([0, 1, 9, 10, 11]);
            saltoSiguiente("#txt_fechaInicioRep_Mac", "#txt_fechaFinRep_Mac");
            saltoSiguiente("#txt_fechaFinRep_Mac", "#txtIdEstadoAtencionSolicitudRep_Mac");
            saltoSiguiente("#txtIdEstadoAtencionSolicitudRep_Mac", "#txtIdEstadoPagoSolicitudRep_Mac");
            saltoSiguiente("#txtIdEstadoPagoSolicitudRep_Mac", "#txtIdAreaSolicitudRep_Mac");
            saltoSiguiente("#txtIdAreaSolicitudRep_Mac", "#txtIdServicioSolicitadoRep_Mac");
            saltoSiguiente("#txtIdServicioSolicitadoRep_Mac", "#btnGenerarREP_MAC");
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_fechaInicioRep_Mac", true);
            asignarValorAC("#txtIdEstadoAtencionSolicitudRep_Mac", "#txtDescEstadoAtencionSolicitudRep_Mac", '-1');
            asignarValorAC("#txtIdEstadoPagoSolicitudRep_Mac", "#txtDescEstadoPagoSolicitudRep_Mac", '-1');
            asignarValorAC("#txtIdAreaSolicitudRep_Mac", "#txtDescAreaSolicitudRep_Mac", '-1');
            asignarValorAC("#txtIdServicioSolicitadoRep_Mac", "#txtDescServicioSolicitadoRep_Mac", '-1');
            break;/*
             case '4':
             $("#div_Rep_Mac_1").show();
             $("#divPDMac11").show();
             $("#divPDMac12").show();
             $("#div_Rep_Mac_3").show();
             completaValores_Mac([0, 1, 3, 4]);
             arrayParameters_Mac = arrayComponentes_Mac;
             saltoSiguiente("#txt_fechaInicioRep_Mac", "#txt_fechaFinRep_Mac");
             saltoSiguiente("#txt_fechaFinRep_Mac", "#btnGenerarREP_MAC");
             autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_fechaInicioRep_Mac");
             break;
             case '5':
             $("#div_Rep_Mac_1").show();
             $("#divPDMac11").show();
             $("#divPDMac12").show();
             completaValores_Mac([0, 1]);
             arrayParameters_Mac = arrayComponentes_Mac;
             $("#div_Rep_Mac_4").show();
             autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#btnGenerarREP_MAC");
             break;*/
        case '3':
            $("#div_Rep_Mac_1").hide();
            $("#div_Rep_Mac_5").show();
            $("#divPDMac51").show();
            $("#div_Rep_Mac_3").show();
            completaValores_Mac([6]);
            arrayParameters_Mac = arrayComponentes_Mac;
            agregaComponentesNoObligatoriosMac([0, 1]);
            $("#txtnum_inscripcionRep_Mac").focus();
            $("#txt_fechaInicioRep_Mac").val("");
            $("#txt_fechaFinRep_Mac").val("");
            saltoSiguiente("#txtnum_inscripcionRep_Mac", "#txt_fechaFinRep_Mac");
            saltoSiguiente("#txt_fechaFinRep_Mac", "#btnGenerarREP_MAC");
            saltoSiguiente("#txtnum_inscripcionRep_Mac", "#txt_fechaInicioRep_Mac");
            buscaEscogeSuministro({
                input: "#txtnum_inscripcionRep_Mac",
                btn: "",
                next: "#txt_fechaInicioRep_Mac"
            });
            break;
        case '4':
            $("#div_Rep_Mac_1").show();
            $("#divPDMac11").show();
            $("#divPDMac12").show();
            $("#div_Rep_Mac_6").show();
            completaValores_Mac([0, 1, 7]);
            arrayParameters_Mac = arrayComponentes_Mac;
            saltoSiguiente("#txt_id_mesRep_Mac", "#txt_id_anioRep_Mac");
            saltoSiguiente("#txt_id_anioRep_Mac", "#btnGenerarREP_MAC");
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_id_mesRep_Mac", true);
            break;
        case '5':
            $("#div_Rep_Mac_1").show();
            $("#divPDMac11").show();
            $("#divPDMac12").show();
            $("#div_Rep_Mac_6").show();
            completaValores_Mac([0, 1, 7]);
            arrayParameters_Mac = arrayComponentes_Mac;
            saltoSiguiente("#txt_id_mesRep_Mac", "#txt_id_anioRep_Mac");
            saltoSiguiente("#txt_id_anioRep_Mac", "#btnGenerarREP_MAC");
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_id_mesRep_Mac", true);
            break;
        case '6':
            $("#div_Rep_Mac_1").show();
            $("#divPDMac11").show();
            $("#divPDMac12").show();
            $("#div_Rep_Mac_3").show();
            $("#div_Rep_Mac_11").show();
            completaValores_Mac([0, 1]);
            arrayParameters_Mac = arrayComponentes_Mac;
            agregaComponentesNoObligatoriosMac([0, 1, 2]);
            saltoSiguiente("#txt_fechaInicioRep_Mac", "#txt_fechaFinRep_Mac");
            saltoSiguiente("#txt_fechaFinRep_Mac", "#btnGenerarREP_MAC");
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_fechaInicioRep_Mac", true);
            break;
        case '7':
            $("#div_Rep_Mac_1").show();
            $("#divPDMac11").show();
            $("#divPDMac12").show();
            completaValores_Mac([0, 1]);
            arrayParameters_Mac = arrayComponentes_Mac;
            agregaComponentesNoObligatoriosMac([2]);
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#btnGenerarREP_MAC", true);
            break;
        case '8':
            $("#div_Rep_Mac_6").show();
            $("#divChkDetallado").show();
            completaValores_Mac([7]);
            arrayParameters_Mac = arrayComponentes_Mac;
            agregaComponentesNoObligatoriosMac([5, 8]);
            saltoSiguiente("#txt_id_mesRep_Mac", "#txt_id_anioRep_Mac");
            saltoSiguiente("#txt_id_anioRep_Mac", "#chkDetallado_REP_MEd");
            saltoSiguiente("#chkDetallado_REP_MEd", "#btnGenerarREP_MAC");
            $("#txt_id_mesRep_Mac").focus();
            break;
        case '9':
            //$("#div_Rep_Mac_1").hide();
            $("#divTipoDocumentoRep_Mac").show();
            $("#divNumeroDocumentoRep_Mac").show();
            completaValores_Mac([16, 17]);
            arrayParameters_Mac = arrayComponentes_Mac;
            $("#txtIdTipoDocumentoRep_Mac").focus();
            saltoSiguiente("#txtNumeroDocumentoRep_Mac", "#btnGenerarREP_MAC");
            break;
        case '10':
        case '11':
            $("#div_Rep_Mac_1").show();
            $("#divPDMac11").show();
            $("#divPDMac12").show();
            $("#div_Rep_Mac_3").show();
            $("#div_Rep_Mac_11").show();
            completaValores_Mac([0, 1, 18]);
            arrayParameters_Mac = arrayComponentes_Mac;
            agregaComponentesNoObligatoriosMac([0, 1, 2]);
            saltoSiguiente("#txt_fechaInicioRep_Mac", "#txt_fechaFinRep_Mac");
            saltoSiguiente("#txt_fechaFinRep_Mac", "#btnGenerarREP_MAC");
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_fechaInicioRep_Mac", true);
            break;
        case '12':
            $("#div_Rep_Mac_3").show();
            $("#div_Rep_Mac_DocUsuario").show();
            $("#div_Rep_Mac_11").show();
            $("#div_Rep_Mac_1").show();
            $("#divPDMac11").show();
            $("#divPDMac12").show();
            saltoSiguiente("#txt_fechaInicioRep_Mac", "#txt_fechaFinRep_Mac");
            saltoSiguiente("#txt_fechaFinRep_Mac", "#txtIdUsuarioRep_Mac");
            saltoSiguiente("#txtIdUsuarioRep_Mac", "#txtIdDocumentoRep_Mac");
            saltoSiguiente("#txtIdDistritoRep_Mac", "#txt_fechaInicioRep_Mac");
            saltoSiguiente("#txtIdDocumentoRep_Mac", "#btnGenerarREP_MAC");
            if (usuarioLogueagoRepMac == "")
            {
                completaValores_Mac([0, 1, 3, 4, 26, 27]);
                arrayParameters_Mac = arrayComponentes_Mac;
                agregaComponentesNoObligatoriosMac([17, 18]);
            } else {
                $("#div_Rep_Mac_1").hide();
                $("#divPDMac11").hide();
                $("#divPDMac12").hide();
                saltoSiguiente("#txt_fechaFinRep_Mac", "#txtIdDocumentoRep_Mac");
                completaValores_Mac([3, 4, 27]);
                arrayParameters_Mac = arrayComponentes_Mac;
                agregaComponentesNoObligatoriosMac([18]);
            }

            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_fechaInicioRep_Mac", true, cargarUsuarioProvinciaDistrito);
            $("#txtIdProvinciaRep_Mac").focus();
            break;
        case '101':
            $("#div_Rep_Mac_1").hide();
            $("#div_Rep_Mac_5").show();
            $("#divPDMac51").show();
            completaValores_Mac([6]);
            arrayParameters_Mac = arrayComponentes_Mac;
            $("#txtnum_inscripcionRep_Mac").focus();
            saltoSiguiente("#txtnum_inscripcionRep_Mac", "#btnGenerarREP_MAC");
            buscaEscogeSuministro({
                input: "#txtnum_inscripcionRep_Mac",
                btn: "#btnGenerarREP_MAC",
                next: ""
            });
            break;
        case '102':
            $("#div_Rep_Mac_1").show();
            $("#divPDMac11").show();
            $("#divPDMac12").show();
            $("#div_Rep_Mac_3").show();
            $("#div_Rep_Mac_11").show();
            completaValores_Mac([0, 1, 18]);
            arrayParameters_Mac = arrayComponentes_Mac;
            agregaComponentesNoObligatoriosMac([0, 1, 2]);
            saltoSiguiente("#txt_fechaInicioRep_Mac", "#txt_fechaFinRep_Mac");
            saltoSiguiente("#txt_fechaFinRep_Mac", "#btnGenerarREP_MAC");
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_fechaInicioRep_Mac", true);
            break;
        case '201':
            $("#div_Rep_Mac_1").show();
            $("#divPDMac11").show();
            $("#divPDMac12").show();
            $("#div_Rep_Mac_3").show();
            $("#div_Rep_Mac_10").show();
            $("#div_Rep_Mac_11").show();
            $("#div_Rep_Mac_Problemas").show();
            completaValores_Mac([0, 1, 9, 18, 24, 28]);
            arrayParameters_Mac = arrayComponentes_Mac;
            agregaComponentesNoObligatoriosMac([0, 1, 2, 3]);
            saltoSiguiente("#txtIdEstadoAtencionProbRep_Mac", "#txtIdModalidadProbRep_Mac");
            saltoSiguiente("#txtIdModalidadProbRep_Mac", "#txt_fechaInicioRep_Mac");
            saltoSiguiente("#txt_fechaInicioRep_Mac", "#txt_fechaFinRep_Mac");
            saltoSiguiente("#txt_fechaFinRep_Mac", "#txtIdTipoProblemaRep_Mac");
            saltoSiguiente("#txtIdTipoProblemaRep_Mac", "#txtIdProblemaRep_Mac");
            saltoSiguiente("#txtIdProblemaRep_Mac", "#btnGenerarREP_MAC");
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txtIdEstadoAtencionProbRep_Mac", true);
            asignarValorAC("#txtIdEstadoAtencionProbRep_Mac", "#txtDescEstadoAtencionProbRep_Mac", 0);
            asignarValorAC("#txtIdModalidadProbRep_Mac", "#txtDescModalidadProbRep_Mac", 0);
            asignarValorAC("#txtIdTipoProblemaRep_Mac", "#txtDesTipoProblemaRep_Mac", 0);
            asignarValorAC("#txtIdProblemaRep_Mac", "#txtDescProblemaRep_Mac", 0);
            break;
        case '202':
            $("#div_Rep_Mac_1").show();
            $("#divPDMac11").show();
            $("#divPDMac12").show();
            $("#div_Rep_Mac_8").show();
            $("#div_Rep_Mac_3").show();
            $("#divChkDetallado").show();
            $("#div_Rep_Mac_11").show();
            completaValores_Mac([0, 1, 18]);
            arrayParameters_Mac = arrayComponentes_Mac;
            agregaComponentesNoObligatoriosMac([0, 1, 2, 4, 5]);
            saltoSiguiente("#txt_id_usuarioRep_Mac", "#txt_id_areaRep_Mac");
            saltoSiguiente("#txt_id_areaRep_Mac", "#txt_fechaInicioRep_Mac");
            saltoSiguiente("#txt_fechaInicioRep_Mac", "#txt_fechaFinRep_Mac");
            saltoSiguiente("#txt_fechaFinRep_Mac", "#chkDetallado_REP_MEd");
            saltoSiguiente("#chkDetallado_REP_MEd", "#btnGenerarREP_MAC");
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_id_usuarioRep_Mac", true);
            break;
        case '301':
            $("#div_Rep_Mac_7").show();
            $("#txtNumReclamoRep_Mac").focus();
            saltoSiguiente("#txtNumReclamoRep_Mac", "#btnGenerarREP_MAC");
            completaValores_Mac([10]);
            arrayParameters_Mac = arrayComponentes_Mac;
            break;
        case '302':
        case '303':
            $("#div_Rep_Mac_1").show();
            $("#divPDMac11").show();
            $("#divPDMac12").show();
            $("#div_Rep_Mac_8").show();
            $("#div_Rep_Mac_3").show();
            $("#divChkDetallado").show();
            completaValores_Mac([0, 1]);
            arrayParameters_Mac = arrayComponentes_Mac;
            agregaComponentesNoObligatoriosMac([0, 1, 2, 4, 5]);
            saltoSiguiente("#txt_id_usuarioRep_Mac", "#txt_id_areaRep_Mac");
            saltoSiguiente("#txt_id_areaRep_Mac", "#txt_fechaInicioRep_Mac");
            saltoSiguiente("#txt_fechaInicioRep_Mac", "#txt_fechaFinRep_Mac");
            saltoSiguiente("#txt_fechaFinRep_Mac", "#chkDetallado_REP_MEd");
            saltoSiguiente("#chkDetallado_REP_MEd", "#btnGenerarREP_MAC");
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_id_usuarioRep_Mac", true);
            break;
        case '304':
            $("#div_Rep_Mac_5").show();
            $("#divPDMac51").show();
            $("#div_ChkRangoFechas_Rep_Mac").show();
            $("#txtnum_inscripcionRep_Mac").focus();
            $("#chkRangoFechas_Rep_Mac").attr("checked", false);
            saltoSiguiente("#txtnum_inscripcionRep_Mac", "#btnGenerarREP_MAC");
            completaValores_Mac([6]);
            arrayParameters_Mac = arrayComponentes_Mac;
            buscaEscogeSuministro({
                input: "#txtnum_inscripcionRep_Mac",
                btn: "#btnGenerarREP_MAC",
                next: ""
            });
            break;
        case '305':
            $("#div_Rep_Mac_1").show();
            $("#divPDMac11").show();
            $("#divPDMac12").show();
            $("#div_Rep_Mac_3").show();
            completaValores_Mac([0, 1]);
            arrayParameters_Mac = arrayComponentes_Mac;
            agregaComponentesNoObligatoriosMac([0, 1, 2]);
            console.log(arrayParameters_Mac);
            saltoSiguiente("#txt_fechaInicioRep_Mac", "#txt_fechaFinRep_Mac");
            saltoSiguiente("#txt_fechaFinRep_Mac", "#btnGenerarREP_MAC");
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_fechaInicioRep_Mac", true);
            break;
        case '306':
            $("#div_Rep_Mac_1").show();
            $("#divPDMac11").show();
            $("#divPDMac12").show();
            $("#div_Rep_Mac_3").show();
            $("#div_Rep_Mac_11").show();
            $("#divBtnGroupTipoFechaNegociacion").show();
            $("#rbDA_Fecha_Reclamo").prop("checked", true);
            completaValores_Mac([0, 1, 18]);
            arrayParameters_Mac = arrayComponentes_Mac;
            agregaComponentesNoObligatoriosMac([0, 1]);
            console.log(arrayParameters_Mac);
            saltoSiguiente("#txt_fechaInicioRep_Mac", "#txt_fechaFinRep_Mac");
            saltoSiguiente("#txt_fechaFinRep_Mac", "#btnGenerarREP_MAC");
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_fechaInicioRep_Mac", true);
            break;
        case '307':
            asignarValorAC("#txtIdEstadoProcesoReclamoRep_Mac", "#txtDescEstadoProcesoReclamoRep_Mac", 0);
            $("#div_Rep_Mac_11").show();
            $("#div_Rep_Mac_OpcionesTipoBusqueda").show();
            $("#item01_TipoBusqueda_Rep_Mac").show();
            $("#item02_TipoBusqueda_Rep_Mac").show();
            $("#item03_TipoBusqueda_Rep_Mac").show();
            $("#item04_TipoBusqueda_Rep_Mac").show();
            $("#item05_TipoBusqueda_Rep_Mac").show();
            $("#item06_TipoBusqueda_Rep_Mac").show();
            $("#item07_TipoBusqueda_Rep_Mac").show();
            $("#item08_TipoBusqueda_Rep_Mac").show();
            $("#item09_TipoBusqueda_Rep_Mac").show();
            cargar_div_tipoBusqueda_Mac('1');
            mdch("#rbtRadioLugarFechaReclamo_Rep_Mac", true);            
            completaValores_Mac([23,30]);
            arrayParameters_Mac = arrayComponentes_Mac;
            agregaComponentesNoObligatoriosMac([0, 1, 13, 14, 15, 16]);            
            saltoSiguiente("#txtIdDistritoRep_Mac", "#btnGenerarREP_MAC");
            saltoSiguiente("#txt_fechaInicioRep_Mac", "#txt_fechaFinRep_Mac");
            saltoSiguiente("#txt_fechaFinRep_Mac", "#txtIdEstadoProcesoReclamoRep_Mac");            
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_fechaInicioRep_Mac", true);
            break;
        case '308':
            $("#div_Rep_Mac_1").show();
            $("#divPDMac11").show();
            $("#divPDMac12").show();
            $("#div_Rep_Mac_3").show();
            $("#div_Rep_Mac_11").show();
            completaValores_Mac([0,1,3,4]);
            $("#divBtnGroupTipoFechaRefacturacion").show();
            $("#rbDA_Fecha_Reclamo_rbTipoFechaRefacturacion").prop("checked", true);
            arrayParameters_Mac = arrayComponentes_Mac;
            agregaComponentesNoObligatoriosMac([0, 1, 12]);
            //console.log(arrayParameters_Mac);
            saltoSiguiente("#txt_fechaInicioRep_Mac", "#txt_fechaFinRep_Mac");
            saltoSiguiente("#txt_fechaFinRep_Mac", "#btnGenerarREP_MAC");
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_fechaInicioRep_Mac", true);
            break;
        case '309':
            $("#div_Rep_Mac_11").show();
            $("#div_Rep_Mac_OpcionesTipoBusqueda").show();
            $("#item01_TipoBusqueda_Rep_Mac").show();
            $("#item02_TipoBusqueda_Rep_Mac").show();
            $("#item03_TipoBusqueda_Rep_Mac").show();
            $("#item04_TipoBusqueda_Rep_Mac").show();
            cargar_div_tipoBusqueda_Mac('1');
            $("#div_Rep_Mac_RecFin").hide();
            mdch("#rbtRadioLugarFechaReclamo_Rep_Mac", true);
            completaValores_Mac([23]);
            arrayParameters_Mac = arrayComponentes_Mac;
            agregaComponentesNoObligatoriosMac([0, 1, 13, 14, 15, 16]);
            //console.log(arrayParameters_Mac);
            saltoSiguiente("#txt_fechaInicioRep_Mac", "#txt_fechaFinRep_Mac");
            saltoSiguiente("#txt_fechaFinRep_Mac", "#btnGenerarREP_MAC");
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_fechaInicioRep_Mac", true);
            break;
            break;
        case '310':
            $("#div_Rep_Mac_11").show();
            $("#div_Rep_Mac_OpcionesTipoBusqueda").show();
            $("#item01_TipoBusqueda_Rep_Mac").show();
            $("#item03_TipoBusqueda_Rep_Mac").show();
            cargar_div_tipoBusqueda_Mac('1');
            $("#div_Rep_Mac_RecFin").hide();
            mdch("#rbtRadioLugarFechaReclamo_Rep_Mac", true);
            completaValores_Mac([23]);
            arrayParameters_Mac = arrayComponentes_Mac;
            agregaComponentesNoObligatoriosMac([0, 1, 13, 14, 15, 16]);
            console.log(arrayParameters_Mac);
            saltoSiguiente("#txt_fechaInicioRep_Mac", "#txt_fechaFinRep_Mac");
            saltoSiguiente("#txt_fechaFinRep_Mac", "#btnGenerarREP_MAC");
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_fechaInicioRep_Mac", true);
            break;
        case '311':            
            $("#div_Rep_Mac_OpcionesTipoBusqueda").show();
            $("#item01_TipoBusqueda_Rep_Mac").show();
            cargar_div_tipoBusqueda_Mac('1');
            $("#div_Rep_Mac_RecFin").hide();
            $("#div_Rep_Mac_11").hide();
            mdch("#rbtRadioLugarFechaReclamo_Rep_Mac", true);
            completaValores_Mac([0, 1, 3, 4]);
            arrayParameters_Mac = arrayComponentes_Mac;
            console.log(arrayParameters_Mac);
            saltoSiguiente("#txt_fechaInicioRep_Mac", "#txt_fechaFinRep_Mac");
            saltoSiguiente("#txt_fechaFinRep_Mac", "#btnGenerarREP_MAC");
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_fechaInicioRep_Mac", true);
            break;
        case '312':            
            $("#div_Rep_Mac_OpcionesTipoBusqueda").show();
            $("#item01_TipoBusqueda_Rep_Mac").show();
            $("#item05_TipoBusqueda_Rep_Mac").show();
            $("#item07_TipoBusqueda_Rep_Mac").show();
            $("#item08_TipoBusqueda_Rep_Mac").show();
            cargar_div_tipoBusqueda_Mac('1');
            $("#div_Rep_Mac_RecFin").hide();d
            $("#div_Rep_Mac_11").hide();
            mdch("#rbtRadioLugarFechaReclamo_Rep_Mac", true);
            completaValores_Mac([0, 1, 3, 4]);
            arrayParameters_Mac = arrayComponentes_Mac;
            console.log(arrayParameters_Mac);
            saltoSiguiente("#txt_fechaInicioRep_Mac", "#txt_fechaFinRep_Mac");
            saltoSiguiente("#txt_fechaFinRep_Mac", "#btnGenerarREP_MAC");
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_fechaInicioRep_Mac", true);
        break;  
        case '401':
        case '405':    
            $("#divBtnGroupDespachoAgua").show();
            $("#div_Rep_Mac_1").show();
            $("#divPDMac11").show();
            $("#divPDMac12").show();
            $("#div_Rep_Mac_11").show();
            $("#div_Rep_Mac_6").show();
            $("#txt_id_mesRep_Mac").focus();
            completaValores_Mac([0,1,7, 13]);
            arrayParameters_Mac = arrayComponentes_Mac;
            agregaComponentesNoObligatoriosMac([0, 1]);
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_id_mesRep_Mac", true);
            break;
        case '402':
            $("#div_AnioRep_Mac").show();
            $("#txt_id_DA_anioRep_Mac").focus();
            $("#rbDA_Mes_Anio").attr("checked", true);
            completaValores_Mac([14]);
            arrayParameters_Mac = arrayComponentes_Mac;
            break;
        case '403':
            $("#div_Rep_Mac_1").show();
            $("#divPDMac11").show();
            $("#divPDMac12").show();
            $("#div_AnioRep_Mac").show();
            completaValores_Mac([0, 1, 14]);
            arrayParameters_Mac = arrayComponentes_Mac;
            agregaComponentesNoObligatoriosMac([2]);
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_id_DA_anioRep_Mac", true);
            break;
        case '404':
            $("#divRepLiquidacionDespachoAguaRep_Mac").show();
            $("#txtIdPozoDespachoRep_Mac").focus();
            saltoSiguiente("#txtFechaDespachoRep_Mac", "#btnGenerarREP_MAC");
            completaValores_Mac([15]);
            arrayParameters_Mac = arrayComponentes_Mac;
            break;
        case '501':
            $("#div_Rep_Mac_11").show();
            $("#div_Rep_Mac_1").show();
            $("#divPDMac11").show();
            $("#divPDMac12").show();
            $("#div_Rep_Mac_3").show();
            completaValores_Mac([0, 1]);
            arrayParameters_Mac = arrayComponentes_Mac;
            agregaComponentesNoObligatoriosMac([0, 1, 2]);
            saltoSiguiente("#txt_fechaInicioRep_Mac", "#txt_fechaFinRep_Mac");
            saltoSiguiente("#txt_fechaFinRep_Mac", "#btnGenerarREP_MAC");
            autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, "#txt_fechaInicioRep_Mac", true);
            break;
        case '502':           
            $("#div_Rep_Mac_NumOficio").show();
            completaValores_Mac([29]);
            arrayParameters_Mac = arrayComponentes_Mac;
            break;
    }
}

function cargar_div_tipoBusqueda_Mac(sel) {
    $("#mensaje_MAC_REP").html("");
    $(".div_Rep_Mac_TipoBusqueda").each(function () {
        $(this).hide();
    });
    switch (sel) {
        case '1':            
            $("#div_Rep_Mac_1").show();
            $("#divPDMac11").show();
            $("#divPDMac12").show();
            $("#div_Rep_Mac_3").show();            
            $("#div_Rep_Mac_RecFin").show();
            completaValores_Mac([0,1,3,4,30]);
            break;
        case '2':
        case '5':
        case '6':
        case '7':
        case '8':
        case '9':            
            $("#div_Rep_Mac_1").show();
            $("#divPDMac11").show();
            $("#divPDMac12").show();
            $("#div_Rep_Mac_3").show();            
            completaValores_Mac([0,1,3,4]);
            break;
        case '3':
        case '4':            
            $("#div_numeroDocumento_Rep_Mac").show();
            $("#txt_numeroDocumentoREP_MAC").focus();
            $("#txt_numeroDocumentoREP_MAC").select();
            completaValores_Mac([31]);
            break;
    }
    $("#txtTipoBusqueda_Rep_Mac").val(sel);
}
function iniciarREP_Mac() {
    ocultarybloquearREP_Mac();
    $("#rbDA_Mes_Anio").click(function () {
        $("#div_Rep_Mac_3").hide();
        $("#div_Rep_Mac_6").show();
        $("#txt_id_mesRep_Mac").focus();
        if (getReporteSelREP_Mac() == '401') {
            completaValores_Mac([0, 1, 7, 13]);
        } else {
            completaValores_Mac([7, 13]);
        }
        arrayParameters_Mac = arrayComponentes_Mac;
        agregaComponentesNoObligatoriosMac([0, 1]);
        $("#txt_fechaInicioRep_Mac").val("");
        $("#txt_fechaFinRep_Mac").val("");

    });

    $("#rbDA_Rango_Fechas").click(function () {
        $("#div_Rep_Mac_6").hide();
        $("#div_Rep_Mac_3").show();
        $("#txt_fechaInicioRep_Mac").focus();
        if (getReporteSelREP_Mac() == '401') {
            completaValores_Mac([0, 1, 3, 4, 13]);
        } else {
            completaValores_Mac([3, 4, 13]);
        }
        arrayParameters_Mac = arrayComponentes_Mac;
        agregaComponentesNoObligatoriosMac([6]);
        $("#txt_id_mesRep_Mac").val("");
        $("#txt_desc_mesRep_Mac").val("");
        $("#txt_id_anioRep_Mac").val("");
        $("#txt_desc_anioRep_Mac").val("");
    });

    $("#txtIdTablaREP_MAC").val("#listMacREP_MAC");

    $("#dialog-opcRepHistRecREP_MAC input[type=checkbox]").click(function () {
        $("#txtOpcionRepHistRecREP_MAC").val(this.value);
        arrayParameters_Mac.push({key: "v_opcion", id: "#txtOpcionRepHistRecREP_MAC", tipoDato: TIPO_DATO.INTEGER});
        visualizarReporteMac("304");//Para el reporte 304 se presenta este caso especial
        $("#dialog-opcRepHistRecREP_MAC").dialog('close');
    });
}

function ocultarybloquearREP_Mac() {
    $(".divReporteMac").each(function () {
        $(this).hide();
    });
    adcoui("#btnGenerarREP_MAC", false);
    $("#txtHHHMacRep_Mac").prop('checked', true);
    $($("#txtIdTablaREP_MAC").val()).resetSelection();
    $("#msjReporte").html("");
}


function completaValores_Mac(arrComponentes) {
    arrayComponentes_Mac = [];
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 0:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txtIdProvinciaRep_Mac",
                        "descripcion": "PROVINCIA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_provincia"
                    }]);
                break;
            case 1:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txtIdDistritoRep_Mac",
                        "descripcion": "DISTRITO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_distrito"
                    }]);
                break;
            case 2:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txtIdMedidorRep_Mac",
                        "descripcion": "CODIGO_DE_MEDIDOR",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "id_medidor"
                    }]);
                break;
            case 3:
                $("label[for=txt_fechaInicioRep_Mac]").html("(*)DESDE");
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txt_fechaInicioRep_Mac",
                        "descripcion": "FECHA_INICIO",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_inicio"
                    }]);
                break;
            case 4:
                $("label[for=txt_fechaFinRep_Mac]").html("(*)HASTA");
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txt_fechaFinRep_Mac",
                        "descripcion": "FECHA_FIN",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_fin"
                    }]);
                break;
            case 5:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txt_estadoPagoRep_Mac",
                        "descripcion": "ESTADO_A_PAGAR"
                    }]);
                break;
            case 6:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txtnum_inscripcionRep_Mac",
                        "descripcion": "NUMERO_DE_INSCRIPCION",
                        "tipoDato": TIPO_DATO.LONG,
                        "key": "num_inscripcion"
                    }]);
                break;
            case 7:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txt_id_mesRep_Mac",
                        "descripcion": "MES",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "mes"
                    }, {
                        "id": "#txt_id_anioRep_Mac",
                        "descripcion": "A&NtildeO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "anio"
                    }]);
                break;
            case 9:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txtIdModalidadProbRep_Mac",
                        "descripcion": "MODALIDAD",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "modalidad"
                    }, {
                        "id": "#txtIdEstadoAtencionProbRep_Mac",
                        "descripcion": "ESTADO_ATENCION",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "pendiente"
                    }]);
                break;
            case 10:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txtNumReclamoRep_Mac",
                        "descripcion": "NUMERO_DE_RECLAMO",
                        "tipoDato": TIPO_DATO.LONG,
                        "key": "idCorrReclamo"
                    }]);
                break;
            case 11:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txt_id_usuarioRep_Mac",
                        "descripcion": "ID_USUARIO"
                    }]);
                break;
            case 12:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txt_id_areaRep_Mac",
                        "descripcion": "ID_AREA"
                    }]);
                break;
            case 13:
                var id;
                var descripcion;
                if ($("#rbDA_Mes_Anio").is(":checked")) {
                    id = "#rbDA_Mes_Anio";
                    descripcion = "MES";
                } else if ($("#rbDA_Rango_Fechas").is(":checked")) {
                    id = "#rbDA_Rango_Fechas";
                    descripcion = "RANGO FECHAS";
                }
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": id,
                        "descripcion": descripcion,
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "v_opcion"
                    }]);
                break;
            case 14:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txt_id_DA_anioRep_Mac",
                        "descripcion": "A&Nacute;O",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "anio"
                    }]);
                break;
            case 15:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txtIdPozoDespachoRep_Mac",
                        "descripcion": "ID_POZO_AGUA",
                        "tipoDato": TIPO_DATO.LONG,
                        "key": "v_idCorrPozo"
                    }, {
                        "id": "#txtDescPozoDespachoRep_Mac",
                        "descripcion": "DESCRIPCI\xD3N_POZO_AGUA",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "v_descPozo"
                    }, {
                        "id": "#txtFechaDespachoRep_Mac",
                        "descripcion": "FECHA_DESPACHO",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "v_diaDespacho"
                    }]);
                break;
            case 16:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txtIdTipoDocumentoRep_Mac",
                        "descripcion": "TIPO_DOCUMENTO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_tipo_documento"
                    }]);
                break;
            case 17:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txtNumeroDocumentoRep_Mac",
                        "descripcion": "N\xDAMERO_DOCUMENTO",
                        "tipoDato": TIPO_DATO.LONG,
                        "key": "num_documento"
                    }]);
                break;
            case 18:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#chkExcelRep_Mac",
                        "descripcion": "EXPORTAR_A_EXCEL",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "exportar"
                    }]);
                break;
            case 19:
                var id;
                var descripcion;
                if ($("#rbDA_Fecha_Reclamo").is(":checked")) {
                    id = "#rbDA_Fecha_Reclamo";
                    descripcion = "FECHA RECLAMO";
                } else if ($("#rbDA_Fecha_Negociacion_Programada").is(":checked")) {
                    id = "#rbDA_Fecha_Negociacion_Programada";
                    descripcion = "FECHA NEGOCIACION PROGRAMADA";
                } else if ($("#rbDA_Fecha_Negociacion_Realizada").is(":checked")) {
                    id = "#rbDA_Fecha_Negociacion_Realizada";
                    descripcion = "FECHA NEGOCIACION REALIZADA";
                }
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": id,
                        "descripcion": descripcion,
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "v_tipo_fecha"
                    }]);
                break;
            case 20:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txtIdEstadoAtencionSolicitudRep_Mac",
                        "descripcion": "ESTADO_ATENCION",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_estado_atencion"
                    }]);
                break;
            case 21:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txtIdEstadoPagoSolicitudRep_Mac",
                        "descripcion": "ESTADO_PAGO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_estado_pago"
                    }]);
                break;
            case 22:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txtIdAreaSolicitudRep_Mac",
                        "descripcion": "AREA_DE_SOLICITUD",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_area_solcitud"
                    }]);
                break;

            case 23:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txtTipoBusqueda_Rep_Mac",
                        "descripcion": "TIPO_BUSQUEDA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "tipo_busqueda"
                    }]);
                break;
            case 24:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txtIdProblemaRep_Mac",
                        "descripcion": "PROBLEMA",
                        "tipoDato": TIPO_DATO.LONG,
                        "key": "id_tipo_reclamo_problema"
                    }]);
                break;
            case 25:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txtIdServicioSolicitadoRep_Mac",
                        "descripcion": "SERVICIO_SOLICITADO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_servicio_solicitado"
                    }]);
                break;
            case 26:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txtIdUsuarioRep_Mac",
                        "descripcion": "USUARIO",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "id_usuario"
                    }]);
                break;
            case 27:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txtIdDocumentoRep_Mac",
                        "descripcion": "DOCUMENTO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_documento"
                    }]);
                break;
            case 28:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txtIdTipoProblemaRep_Mac",
                        "descripcion": "TIPO_PROBLEMA",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "id_tipo_problema"
                    }]);
                break;
            case 29: 
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txtOficioRep_Mac",
                        "descripcion": "NUM_OFICIO",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "num_oficio"
                    }]);
                break;    
            case 30: 
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txtIdEstadoProcesoReclamoRep_Mac",
                        "descripcion": "ESTADO_PROCESO_RECLAMO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_estado_proceso_reclamo"
                    }]);
                break;
            case 31:
                arrayComponentes_Mac = arrayComponentes_Mac.concat([{
                        "id": "#txt_numeroDocumentoREP_MAC",
                        "descripcion": "NUMERO_DOCUMENTO",
                        "tipoDato": TIPO_DATO.LONG,
                        "key": "numero_documento"
                    }]);
                break;
        }
    }
}

function habilitarREP_Mac() {
    $("#msjReporte").text("");
    $("#btnGenerarREP_MAC").button("option", "disabled", false);
}

function limpia_espacios(id) {
    return $.trim(id);
}

function generarReporteMAC() {    
    $("#mensaje_MAC_REP").val("");
    $("#txtIdProvinciaRep_Mac_H").val($("#txtIdProvinciaRep_Mac").val());
    $("#txtIdDistritoRep_Mac_H").val($("#txtIdDistritoRep_Mac").val());
    //console.log("arrayComponentes_Mac: " + arrayComponentes_Mac.toSource());
    var mensaje = evaluarCamposVacios(arrayComponentes_Mac, null, true);
    if ($.trim(mensaje).length != 0) $("#mensaje_MAC_REP").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    else descargarReporteMAC();
}

function descargarReporteMAC() {
    var dataPost = getDataPostREP_Mac();
    console.log(dataPost);
    ajaxGeneral("verificarReportesMac.htm", dataPost,
            function () {
                $("#btnGenerarREP_MAC").button("option", "disabled", true);
                setMensaje("#mensaje_MAC_REP", "VERIFICANDO USUARIO...", 1, true);
            },
            function (datar) {
                ejecutarSuccessDefault(datar, function (msg, datat) {
                    $("#mensaje_MAC_REP").html(msg);
                    var nro_reporte = getReporteSelREP_Mac();
                    if (nro_reporte == '101') {
                        var data = JSON.parse(datat);
                        $("#txtIdCorrConvenioREP_MAC").val(data);
                        arrayParameters_Mac = [];
                        agregaComponentesNoObligatoriosMac([7]);
                    }
                    if (nro_reporte == '304') $("#dialog-opcRepHistRecREP_MAC").dialog('open');                    
                    if (nro_reporte == '306') {
                        var id;
                        var descripcion;
                        if ($("#rbDA_Fecha_Reclamo").is(":checked")) {
                            id = "#rbDA_Fecha_Reclamo";
                            descripcion = "FECHA RECLAMO";
                        } else if ($("#rbDA_Fecha_Negociacion_Programada").is(":checked")) {
                            id = "#rbDA_Fecha_Negociacion_Programada";
                            descripcion = "FECHA NEGOCIACION PROGRAMADA";
                        } else if ($("#rbDA_Fecha_Negociacion_Realizada").is(":checked")) {
                            id = "#rbDA_Fecha_Negociacion_Realizada";
                            descripcion = "FECHA NEGOCIACION REALIZADA";
                        }
                        arrayParameters_Mac = arrayParameters_Mac.concat([{
                                "id": id,
                                "descripcion": descripcion,
                                "tipoDato": TIPO_DATO.INTEGER,
                                "key": "v_tipo_fecha"
                            }]);
                        visualizarReporteMac(nro_reporte);
                    }
                    if (nro_reporte == '308') {
                        var id;
                        var descripcion;
                        var texto;
                        if ($("#rbDA_Fecha_Reclamo_rbTipoFechaRefacturacion").is(":checked")) {
                            id = "#rbDA_Fecha_Reclamo_rbTipoFechaRefacturacion";
                            descripcion = "FECHA_RECLAMO";
                            texto = "FECHA RECLAMO";
                        } else if ($("#rbDA_Fecha_Refacturacion_rbTipoFechaRefacturacion").is(":checked")) {
                            id = "#rbDA_Fecha_Refacturacion_rbTipoFechaRefacturacion";
                            descripcion = "FECHA_REBAJA";
                            texto = "FECHA REBAJA";
                        }
                        arrayParameters_Mac = arrayParameters_Mac.concat([{
                                "id": id,
                                "descripcion": descripcion,
                                "tipoDato": TIPO_DATO.INTEGER,
                                "key": "tipo_fecha_refacturacion"
                            }]);
                        $("#txt_rbTipoFechaRefacturacion").val(texto);

                        visualizarReporteMac(nro_reporte);
                    }if(nro_reporte == '502'){
                        $("#txtNumeroOficio").val(JSON.parse(datat));
                        var id="#txtNumeroOficio";//JSON.parse(datat);
                        var descripcion="NUMERO OFICIO";
                        arrayParameters_Mac = arrayParameters_Mac.concat([{
                                "id": id,
                                "descripcion": descripcion,
                                "tipoDato": TIPO_DATO.LONG,
                                "key": "numero_oficio"
                            }]);
                        visualizarReporteMac(nro_reporte);
                    }else {
                        visualizarReporteMac(nro_reporte);
                    }
                }, function (msg) {
                    $("#mensaje_MAC_REP").html(msg);
                }, function (msg) {
                    $("#mensaje_MAC_REP").html(msg);
                }, null, null, null, false);
            }, function () {
    }, function () {
//        $("#btnGenerarREP_MAC").button("option", "disabled", false);
    }, true);
}

function getReporteSelREP_Mac() {
    var repSel = 0;
    repSel = $('input[name=bMacREP_MAC]:checked').attr('value');
    return repSel;
}

function getDataPostREP_Mac() {
    return {
        nro_reporte: getReporteSelREP_Mac(),
        id_medidor: $("#txtIdMedidorRep_Mac").val(),
        fecha_inicio: $("#txt_fechaInicioRep_Mac").val(),
        fecha_fin: $("#txt_fechaFinRep_Mac").val(),
        id_provincia: $("#txtIdProvinciaRep_Mac_H").val(),
        id_distrito: $("#txtIdDistritoRep_Mac_H").val(),
        num_inscripcion: $("#txtnum_inscripcionRep_Mac").val(),
        numReclamo: $("#txtNumReclamoRep_Mac").val(),
        mes: $("#txt_id_mesRep_Mac").val(),
        anio: $("#txt_id_anioRep_Mac").val(),
        estadoAtencion: $("#").val(),
        modalidadAtencion: $("#").val(),
        num_oficio:$("#txtOficioRep_Mac").val(),
        id_corr_zonal:$("#txtIdCorrZonalRep_MAC").val()
    };
}


function limpia_espacios(id) {
    return $.trim(id);
}

function habilitarREP_Mac() {
    $("#mensaje_MAC_REP").text("");
    $("#btnGenerarREP_MAC").button("option", "disabled", false);
}
function autoSeleccionaProvinciaDistrito_MacReportes(listaProvincias, usuarioProvincia, usuarioDistrito, idCompSiguiente, booTodos, funcionDistrito) {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaRep_Mac",
        descCompProvincia: "#txtDescProvinciaRep_Mac",
        idCompDistrito: "#txtIdDistritoRep_Mac",
        descCompDistrito: "#txtDescDistritoRep_Mac",
        idCompSiguiente: idCompSiguiente,
        booTodos: booTodos,
        funcionDistrito: funcionDistrito
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function cargarUsuarioProvinciaDistrito(idProvincia) {
    return  function (idDistrito) {
        obtenerUsuariosSistemaByProvinciaDistrito("#txtIdUsuarioRep_Mac", "#txtDescUsuarioRep_Mac", "#txtIdDocumentoRep_Mac", idProvincia, idDistrito, "#mensaje_MAC_REP", true);
    };

}
function agregaComponentesNoObligatoriosMac(arrComponentes) {
    for (var i in arrComponentes) {
        switch (arrComponentes[i]) {
            case 0:
                $("label[for=txt_fechaInicioRep_Mac]").html("DESDE");
                arrayParameters_Mac = arrayParameters_Mac.concat([{
                        "id": "#txt_fechaInicioRep_Mac",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_inicio"
                    }]);
                break;
            case 1:
                $("label[for=txt_fechaFinRep_Mac]").html("HASTA");
                arrayParameters_Mac = arrayParameters_Mac.concat([{
                        "id": "#txt_fechaFinRep_Mac",
                        "tipoDato": TIPO_DATO.DATE,
                        "key": "fecha_fin"
                    }]);
                break;
            case 2:
                arrayParameters_Mac = arrayParameters_Mac.concat([{
                        "id": "#txtDescProvinciaRep_Mac",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_provincia"
                    }, {
                        "id": "#txtDescDistritoRep_Mac",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_distrito"
                    }]);
                break;
            case 3:
                arrayParameters_Mac = arrayParameters_Mac.concat([{
                        "id": "#txtDescModalidadProbRep_Mac",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "sModalidad"
                    }, {
                        "id": "#txtDescEstadoAtencionProbRep_Mac",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "sPendiente"
                    }]);
                break;
            case 4:
                arrayParameters_Mac = arrayParameters_Mac.concat([
                    {
                        "id": "#txt_id_usuarioRep_Mac",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "id_usuario"
                    }, {
                        "id": "#txt_desc_usuarioRep_Mac",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_usuario"
                    },
                    {
                        "id": "#txt_id_areaRep_Mac",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "id_area"
                    }, {
                        "id": "#txt_desc_areaRep_Mac",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_area"
                    }
                ]);
                break;
            case 5:
                arrayParameters_Mac = arrayParameters_Mac.concat([{
                        "id": "#chkDetallado_REP_MEd",
                        "tipoDato": TIPO_DATO.BOOLEAN,
                        "key": "detallado",
                        "tipoComp": "checkbox"
                    }]);
                break;
            case 6:
                arrayParameters_Mac = arrayParameters_Mac.concat([{
                        "id": "#txt_id_mesRep_Mac",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "mes"
                    }, {
                        "id": "#txt_id_anioRep_Mac",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "anio"
                    }]);
                break;
            case 7:
                arrayParameters_Mac = arrayParameters_Mac.concat([{
                        "id": "#txtIdCorrConvenioREP_MAC",
                        "tipoDato": TIPO_DATO.LONG,
                        "key": "id_corr_convenio"
                    }]);
                break;
            case 8:
                arrayParameters_Mac = arrayParameters_Mac.concat([{
                        "id": "#txt_desc_mesRep_Mac",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "v_desc_mes"
                    }]);
                break;
            case 9:
                arrayParameters_Mac = arrayParameters_Mac.concat([{
                        "id": "#txtDescEstadoAtencionSolicitudRep_Mac",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "estado_atencion"
                    }]);
                break;
            case 10:
                arrayParameters_Mac = arrayParameters_Mac.concat([{
                        "id": "#txtDescEstadoPagoSolicitudRep_Mac",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "estado_pago"
                    }]);
                break;
            case 11:
                arrayParameters_Mac = arrayParameters_Mac.concat([{
                        "id": "#txtDescAreaSolicitudRep_Mac",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "area_actual"
                    }]);
                break;
            case 12:
                arrayParameters_Mac = arrayParameters_Mac.concat([{
                        "id": "#txt_rbTipoFechaRefacturacion",
                        "descripcion": "FECHA",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_fecha"
                    }]);
                break;
            case 13:
                arrayParameters_Mac = arrayParameters_Mac.concat([{
                        "id": "#txtIdProvinciaRep_Mac",
                        "descripcion": "PROVINCIA",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_provincia"
                    }]);
                break;
            case 14:
                arrayParameters_Mac = arrayParameters_Mac.concat([{
                        "id": "#txtIdDistritoRep_Mac",
                        "descripcion": "DISTRITO",
                        "tipoDato": TIPO_DATO.INTEGER,
                        "key": "id_distrito"
                    }]);
                break;
            case 15:
                arrayParameters_Mac = arrayParameters_Mac.concat([{
                        "id": "#txt_numeroDocumentoREP_MAC",
                        "descripcion": "NUMERO_DOCUMENTO",
                        "tipoDato": TIPO_DATO.LONG,
                        "key": "numero_documento"
                    }]);
                break;
            case 16:
                arrayParameters_Mac = arrayParameters_Mac.concat([{
                        "id": "#chkFinalizadoAutomaticoRep_Mac",
                        "tipoDato": TIPO_DATO.BOOLEAN,
                        "key": "v_fin_automatico",
                        "tipoComp": "checkbox"
                    }]);
                break;
            case 17:
                arrayParameters_Mac = arrayParameters_Mac.concat([{
                        "id": "#txtDescUsuarioRep_Mac",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "nombre_usuario"
                    }]);
                break;
            case 18:
                arrayParameters_Mac = arrayParameters_Mac.concat([{
                        "id": "#txtDescDocumentoRep_Mac",
                        "tipoDato": TIPO_DATO.STRING,
                        "key": "desc_documento"
                    }]);
                break;
        }
    }
}
function visualizarReporteMac(nro_reporte) {
    /*
     arrayParameters_Mac.push({
     "id": "#txt_num_servicio_areaRep_Mac",
     "tipoDato": TIPO_DATO.INTEGER,
     "key": "num_servicio"
     });
     arrayParameters_Mac.push({
     "id": "#txt_desc_servicio_areaRep_Mac",
     "tipoDato": TIPO_DATO.STRING,
     "key": "desc_servicio"
     });
     */
    var formatoExceloPDF_MAC_REPORTES = false;
    switch (nro_reporte) {
        case '2':
        case '6':
        case '10':
        case '11':
        case '12':
        case '102':
        case '201':
        case '202':
        case '306':
        case '307':
        case '308':
        case '309':
        case '310':
        case '311':
        case '401':
        case '405': 
        case '501':   
            formatoExceloPDF_MAC_REPORTES = true;
            break;
    }
    var dataReport = {
        filename: "reporte",
        format: (formatoExceloPDF_MAC_REPORTES ? ($("#chkExcelRep_Mac").is(":checked") ? "xls" : "pdf"): (nro_reporte == 502) ? ("xls") : "pdf"),
        nro_reporte: nro_reporte,
        parametros: serializeParametrosRequest(arrayParameters_Mac)
    };

    $.download('GenerarReporteMAC.htm', $.param(dataReport), "btnGenerarREP_MAC", "mensaje_MAC_REP", "GENERANDO REPORTE...", "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR REPORTE"); 
}
