var generalListaProvinciasSPU_VMA;
var generalUsuarioProvinciaSPU_VMA;
var generalUsuarioDistritoSPU_VMA;


function inicializar_vma_seleccionPotencialesUND(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, listaCategorias, listaCIIU, listaSituacionDesague) {
    crearComponentesSPU_VMA(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, listaCategorias, listaCIIU, listaSituacionDesague);
    asignarEventosSPU_VMA();
    iniciarSPU_VMA();
}

function crearComponentesSPU_VMA(listaProvinciasGenCarg, usuarioProvincia, usuarioDistrito, listaCategorias, listaCIIU, listaSituacionDesague) {
    generalListaProvinciasSPU_VMA = listaProvinciasGenCarg;
    generalUsuarioProvinciaSPU_VMA = usuarioProvincia;
    generalUsuarioDistritoSPU_VMA = usuarioDistrito;

    $("#btn_BuscarGeneralSPU_VMA").button();
    $("#btn_BuscarPorSuministroSPU_VMA").button();
    $("#btnImprimirPDFPotencialesUNDSPU_VMA").button();
    $("#btnExportarExcelPotencialesUNDSPU_VMA").button();
    $("#btnGuardarPotencialesUNDSPU_VMA").button();
    estilizaBoton("#btn_BuscarGeneralSPU_VMA", BTN.BUSCAR);
    estilizaBoton("#btn_BuscarPorSuministroSPU_VMA", BTN.BUSCAR);
    estilizaBoton("#btnImprimirPDFPotencialesUNDSPU_VMA", BTN.DESCARGAR_ARCHIVO);
    estilizaBoton("#btnExportarExcelPotencialesUNDSPU_VMA", BTN.DESCARGAR_ARCHIVO);
    estilizaBoton("#btnGuardarPotencialesUNDSPU_VMA", BTN.GENERAR);
    saltoSiguiente("#txtIdDistritoSPU_VMA", "#txtIdCategoriaSPU_VMA");
    saltoSiguiente("#txtIdCategoriaSPU_VMA", "#txtIdEstadoConDesSPU_VMA");
    saltoSiguiente("#txtIdEstadoConDesSPU_VMA", "#txtIdCIIUSPU_VMA");
    saltoSiguiente("#txtIdCIIUSPU_VMA", "#txtMinConsPromSPU_VMA");
    saltoSiguiente("#txtMinConsPromSPU_VMA", "#txtMaxConsPromSPU_VMA");
    saltoSiguiente("#txtMaxConsPromSPU_VMA", "#btn_BuscarGeneralSPU_VMA");
    saltoSiguiente("#txtNumInscripcionSPU_VMA", "#btn_BuscarPorSuministroSPU_VMA");
    carga_Prov_Dist_Sec_BuscaSPU_VMA();
    listaCategorias.push({
        id: "-1",
        descripcion: "TODAS"
    });
    listaCategorias.sort(sortById);
    cargaDataAutoComp(listaCategorias, "#txtIdCategoriaSPU_VMA", "#txtDescCategoriaSPU_VMA", "#txtIdEstadoConDesSPU_VMA", null, null, null, function () {
        obtenerCategorias("#txtIdCategoriaSPU_VMA", "#txtDescCategoriaSPU_VMA", "#txtIdEstadoConDesSPU_VMA", null, false);
    });
    listaCIIU.push({
        id: "-1",
        descripcion: "TODOS"
    });
    listaCIIU.sort(sortById);
    cargaDataAutoComp(listaCIIU, "#txtIdCIIUSPU_VMA", "#txtDescCIIUSPU_VMA", "#txtMinConsPromSPU_VMA", null, 3, null, function () {
        obtenerCIUU("#txtIdCIIUSPU_VMA", "#txtDescCIIUSPU_VMA", "#txtMinConsPromSPU_VMA");
    });
    listaSituacionDesague.push({
        id: "-1",
        descripcion: "TODOS"
    });
    listaSituacionDesague.sort(sortById);
    cargaDataAutoComp(listaSituacionDesague, "#txtIdEstadoConDesSPU_VMA", "#txtDesEstadoConDesSPU_VMA", "#txtIdCIIUSPU_VMA", null, null, "3003");

    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarPotencialesUNDSPU_VMA", null, function () {
        guardarPotencialesUNDSPU_VMA();
    }, null, "SE GUARDARAN POTENCIALES UND");

    $("#rbtRadioParametrosSPU_VMA").click(function () {
        if ($("#rbtRadioParametrosSPU_VMA").is(":checked")) {
            $('#divTipoBusquedaGeneralSPU_VMA').fadeIn();
            $('#divTipoBusquedaSuministroSPU_VMA').hide();
            $('#txtIdProvinciaSPU_VMA').focus();
            setMensaje("#mensajeSPU_VMA", "INGRESE PAR\xC1METROS DE B\xDASQUEDA", 1);
        }
    });
    $("#rbtRadioSuministroSPU_VMA").click(function () {
        if ($("#rbtRadioSuministroSPU_VMA").is(":checked")) {
            mdch('#chkIndependizacionISSF_mac', false)
            $('#divTipoBusquedaGeneralSPU_VMA').hide();
            $('#divTipoBusquedaSuministroSPU_VMA').fadeIn();
            $('#txtNumInscripcionSPU_VMA').focus();
            setMensaje("#mensajeSPU_VMA", "INGRESE N\xDAMERO DE INSCRIPCI\xD3N", 1);
        }
    });
    crearTablaUsuariosSeleccionPotencialesSPU_VMA();
}

function iniciarSPU_VMA() {
    adcoui("#btnGuardarPotencialesUNDSPU_VMA", false);
    adcoui("#btnImprimirPDFPotencialesUNDSPU_VMA", false);
    adcoui("#btnExportarExcelPotencialesUNDSPU_VMA", false);
    $("#txtIdProvinciaSPU_VMA").focus();
    $('#divTipoBusquedaSuministroSPU_VMA').hide();

}

function crearTablaUsuariosSeleccionPotencialesSPU_VMA() {
    var lastSel;
    var data = [];
    var c = ['Id', 'Zonal', 'Localidad', 'idProvincia', 'idDistrito', 'Provincia', 'Distrito', 'Suministro', 'Titular', 'Direccion Predio', 'Num. Unidad Uso', 'Prorrateo', 'id Categoria', 'Categoria', 'C\xF3d. CIIU', 'CIIU', 'Sit. Agua', 'Sit. Desague', 'Nombre Comercial', 'Tipo Negocio', 'Vol. Prom.', 'Sel'];
    var cm = [
        {name: 'id', index: 'id', width: 1, align: 'center', key: true, hidden: true},
        {name: 'zonal', index: 'zonal', width: 2, align: 'center', sortable: false/*, classes: 'btnTr'*/},
        {name: 'localidad', index: 'localidad', width: 2, align: 'center', sortable: false},
        {name: 'idProvincia', index: 'idProvincia', width: 1, align: 'left', sortable: false, hidden: true},
        {name: 'idDistrito', index: 'idDistrito', width: 1, align: 'left', sortable: false, hidden: true},
        {name: 'provincia', index: 'provincia', width: 2, align: 'left', sortable: false, hidden: true},
        {name: 'distrito', index: 'distrito', width: 2, align: 'center', sortable: false},
        {name: 'numInscripcion', index: 'numInscripcion', width: 2, align: 'center', sortable: false},
        {name: 'titular', index: 'titular', width: 2, align: 'left', sortable: false},
        {name: 'direccionPredio', index: 'direccionPredio', width: 2, align: 'left', sortable: false},
        {name: 'unidadUso', index: 'unidadUso', width: 1, align: 'center', sortable: false,hidden: true},
        {name: 'prorrateo', index: 'prorrateo', width: 1, align: 'left', sortable: false,hidden: true},
        {name: 'idCategoria', index: 'idCategoria', width: 1, align: 'left', sortable: false, hidden: true},
        {name: 'descripcionCategoria', index: 'descripcionCategoria', width: 2, align: 'left', sortable: false},
        {name: 'codCiiu', index: 'codCiiu', width: 1, align: 'left', sortable: false},
        {name: 'descripcionCiiu', index: 'descripcionCiiu', width: 4, align: 'center', sortable: false},
        {name: 'situacionAgua', index: 'situacionAgua', width: 2, align: 'center', sortable: false},
        {name: 'situacionDesague', index: 'situacionDesague', width: 2, align: 'center', sortable: false},
        {name: 'nombreComercial', index: 'nombreComercial', width: 3, align: 'left', sortable: false},
        {name: 'tipoNegocio', index: 'tipoNegocio', width: 2, align: 'left', sortable: false,hidden: true},
        {name: 'volumenPromedio', index: 'volumenPromedio', width: 2, align: 'right', sortable: false},
        {name: 'sel', index: 'sel', width: 1, align: 'center', sortable: false, editable: true,
            edittype: "checkbox",
            editoptions: {
                value: "SI:NO",
                dataEvents: [
                    dataEventsChkJqgrid('#tblUsuariosSeleccionPotencialesSPU_VMA', {
                        'id': '0',
                        'zonal': '',
                        'localidad': '',
                        'idProvincia': '',
                        'idDistrito': '',
                        'provincia': '',
                        'distrito': '',
                        'numInscripcion': '',
                        'titular':'',
                        'direccionPredio':'',
                        'unidadUso': '',
                        'prorrateo': '',
                        'idCategoria': '',
                        'descripcionCategoria': '',
                        'codCiiu': '',
                        'descripcionCiiu': '',
                        'situacionAgua': '',
                        'situacionDesague': '',
                        'nombreComercial': '',
                        'tipoNegocio': '',
                        'volumenPromedio': '',
                        'sel': ''
                    }), function () {
                        console.log('...');
                    }
                ]
            }
        }
    ];
    $('#tblUsuariosSeleccionPotencialesSPU_VMA').jqGrid({
        data: data,
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        height: 'auto',
        width: 1000,
        rowNum: 25,
        rowList: [25, 50, 100],
        colNames: c,
        colModel: cm,
        onSelectRow: function (id) {
            if (id && id !== lastSel) {
                $("#tblUsuariosSeleccionPotencialesSPU_VMA").saveRow(lastSel, true, 'clientArray');
                $("#tblUsuariosSeleccionPotencialesSPU_VMA").editRow(id, true);
            }
            lastSel = id;
        },
        pager: "#pTblUsuariosSeleccionPotencialesSPU_VMA",
        viewrecords: true,
        hidegrid: false,
        caption: "SELECCIÓN DE USUARIOS POTENCIALES UND",
        sortname: 'volumenPromedio',
        sortorder: 'desc'
    });
    // $("#tblUsuariosSeleccionPotencialesSPU_VMA").trigger('reloadGrid');

    $.addBtnImprimir("#tblUsuariosSeleccionPotencialesSPU_VMA");
}

function cargarDataGridSPU_VMA(data) {
    for (var i in data) {
        data[i].sel = "NO";
    }
    $("#tblUsuariosSeleccionPotencialesSPU_VMA").clearGridData();
    $("#tblUsuariosSeleccionPotencialesSPU_VMA").setDataJQrid(data);
    $("#tblUsuariosSeleccionPotencialesSPU_VMA").trigger('reloadGrid');
}

function asignarEventosSPU_VMA() {
    $("#btn_BuscarGeneralSPU_VMA").click(function () {
        /*if (!reiniciaBusquedaMSPU_VMA) {*/
        var compBusquedaGeneralSPU_VMA = [
            {
                id: "#txtIdProvinciaSPU_VMA",
                descripcion: "ID_PROVINCIA"
            },
            {
                id: "#txtIdDistritoSPU_VMA",
                descripcion: "ID_DISTRITO"
            },
            {
                id: "#txtIdCIIUSPU_VMA",
                descripcion: "ID_CATEGOR\xCDA"
            },
            {
                id: "#txtIdCategoriaSPU_VMA",
                descripcion: "COD_CIIU"
            },
            {
                id: "#txtIdEstadoConDesSPU_VMA",
                descripcion: "ESTADO_CONEXI\xD3N_AGUA"
            }
        ];
        var mensaje = evaluarCamposVacios(compBusquedaGeneralSPU_VMA);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeSPU_VMA").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            busquedaGeneralSPU_VMA();
        }
        /*} else {
         //            bloquearParametrosCriticaSPU_VMA(false);
         $("#btnGuardarPotencialesUNDSPU_VMA").button('option', 'disabled', true);
         $("#btnImprimirPDFPotencialesUNDSPU_VMA").button('option', 'disabled', true);
         $("#btnExportarExcelPotencialesUNDSPU_VMA").button('option', 'disabled', true);
         $("#txtIdProvinciaSPU_VMA").focus();
         $("#mensajeSPU_VMA").html("");
         }*/
    });

    $("#btn_BuscarPorSuministroSPU_VMA").click(function () {
        /*if (!reiniciaBusquedaMSPU_VMA) {*/
        var compBusquedaBySuministroSPU_VMA = [
            {
                id: "#txtNumInscripcionSPU_VMA",
                descripcion: "NUM_INSCRIPCION"
            }
        ];
        var mensaje = evaluarCamposVacios(compBusquedaBySuministroSPU_VMA);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeSPU_VMA").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            busquedaGeneralSPU_VMA();
        }
    });



    $("#btnImprimirPDFPotencialesUNDSPU_VMA").click(function () {
        $("#mensajeSPU_VMA").text("");
        $.download('GenerarUsuariosUnd.htm', 'filename=reporte&format=pdf&fecha=' + fechaActual, "btnImprimirRF_Cat", "mensajeSPU_VMA", "GENERANDO POTENCIALES VMA", "POTENCIALES VMA GENERADO CORRECTAMENTE", "SELECCIÓN DE POTENCIALES UND");

    });
    $("#btnExportarExcelPotencialesUNDSPU_VMA").click(function () {
        $("#mensajeSPU_VMA").text("");
        $.download('GenerarUsuariosUnd.htm', 'filename=reporte&format=xls&fecha=' + fechaActual, "btnImprimirRF_Cat", "mensajeSPU_VMA", "GENERANDO POTENCIALES VMA", "POTENCIALES VMA GENERADO CORRECTAMENTE", "SELECCIÓN DE POTENCIALES UND");
    });
    $("#btnGuardarPotencialesUNDSPU_VMA").click(function () {
        $("#dialog-ConfirmaGuardarPotencialesUNDSPU_VMA").dialog("open");
    });

}

function buscarUsuariosSeleccionadosUND() {
    var lista = $("#tblUsuariosSeleccionPotencialesSPU_VMA").getGridParam('data');
    var dataTmp = [];
    console.log("INICIO buscarUsuariosSeleccionadosUND()");
    for (var i in lista) {
        if (lista[i].sel == "SI") {
            dataTmp.push(lista[i]);
        }
    }
}

function guardarPotencialesUNDSPU_VMA() {
    var usuariosSeleccionados = [];
    var data = new Object();
    var datos = $("#tblUsuariosSeleccionPotencialesSPU_VMA").getGridParam('data');
    for (var i in datos) {
        if (datos[i].sel === "SI") {
            var miObjetoRecibo = {};
            miObjetoRecibo.zonal = datos[i].zonal;
            miObjetoRecibo.localidad = datos[i].localidad;
            miObjetoRecibo.idProvincia = datos[i].idProvincia;
            miObjetoRecibo.idDistrito = datos[i].idDistrito;
            miObjetoRecibo.provincia = datos[i].provincia;
            miObjetoRecibo.distrito = datos[i].distrito;
            miObjetoRecibo.numInscripcion = datos[i].numInscripcion;
            miObjetoRecibo.unidadUso = datos[i].unidadUso;
            miObjetoRecibo.prorrateo = datos[i].prorrateo;
            miObjetoRecibo.idCategoria = datos[i].idCategoria;
            miObjetoRecibo.descripcionCategoria = datos[i].descripcionCategoria;
            miObjetoRecibo.codCiiu = datos[i].codCiiu;
            miObjetoRecibo.descripcionCiiu = datos[i].descripcionCiiu;
            miObjetoRecibo.situacionAgua = datos[i].situacionAgua;
            miObjetoRecibo.situacionDesague = datos[i].situacionDesague;
            miObjetoRecibo.nombreComercial = datos[i].nombreComercial;
            miObjetoRecibo.tipoNegocio = datos[i].tipoNegocio;
            miObjetoRecibo.volumenPromedio = datos[i].volumenPromedio;
            usuariosSeleccionados.push(miObjetoRecibo);
        }
    }
    data.usuariosSeleccionados = JSON.stringify(usuariosSeleccionados);
    ajaxGeneral("guardarUsuariosPotencialesUnd.htm", data, function () {
        $("#mensajeSPU_VMA").html("<span class='lbinfo'>GUARDANDO USUARIOS POTENCIALES UND. ESPERE POR FAVOR...</span>");
        $("#btn_BuscarPorSuministroSPU_VMA").button("option", "disabled", true);
        $("#btn_BuscarGeneralSPU_VMA").button("option", "disabled", true);
        $("#btnGuardarPotencialesUNDSPU_VMA").button("option", "disabled", true);
        $("#btnImprimirPDFPotencialesUNDSPU_VMA").button("option", "disabled", true);
        $("#btnExportarExcelPotencialesUNDSPU_VMA").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            $("#mensajeSPU_VMA").html("<span class='lbFracaso'>" + msg + "</span>");
            $("#btn_BuscarPorSuministroSPU_VMA").button("option", "disabled", false);
            $("#btn_BuscarGeneralSPU_VMA").button("option", "disabled", false);
            $("#btnImprimirPDFPotencialesUNDSPU_VMA").button("option", "disabled", false);
            $("#btnExportarExcelPotencialesUNDSPU_VMA").button("option", "disabled", false);
        }, function (msg) {
            $("#mensajeSPU_VMA").html(msg);
            $("#btn_BuscarPorSuministroSPU_VMA").button("option", "disabled", false);
            $("#btn_BuscarGeneralSPU_VMA").button("option", "disabled", false);
            $("#btnGuardarPotencialesUNDSPU_VMA").button("option", "disabled", false);
            $("#btnImprimirPDFPotencialesUNDSPU_VMA").button("option", "disabled", true);
            $("#btnExportarExcelPotencialesUNDSPU_VMA").button("option", "disabled", true);
            gotoHead();
        }, function (msg) {
            $("#mensajeSPU_VMA").html(msg);
            //gotoHead()
        });
    }, function () {}, function () {});
}
/*
 function bloquearParametrosCriticaSPU_VMA(boo) {
 $("#txtIdProvinciaSPU_VMA").attr("disabled", boo);
 $("#txtIdDistritoSPU_VMA").attr("disabled", boo);
 $("#txtIdCIIUSPU_VMA").attr("disabled", boo);
 $("#txtIdCategoriaSPU_VMA").attr("disabled", boo);
 $("#txtDescProvinciaSPU_VMA").attr("disabled", boo);
 $("#txtDescDistritoSPU_VMA").attr("disabled", boo);
 $("#txtDescCIIUSPU_VMA").attr("disabled", boo);
 $("#txtDescCategoriaSPU_VMA").attr("disabled", boo);
 if (boo == false) {
 $("#txtIdProvinciaSPU_VMA").val('');
 $("#txtDescProvinciaSPU_VMA").val('');
 $("#txtIdDistritoSPU_VMA").val('');
 $("#txtDescDistritoSPU_VMA").val('');
 $("#txtIdCIIUSPU_VMA").val('');
 $("#txtDescCIIUSPU_VMA").val('');
 $("#txtIdCategoriaSPU_VMA").val('');
 $("#txtDescCategoriaSPU_VMA").val('');
 carga_Prov_Dist_Sec_BuscaSPU_VMA();
 }
 }*/

function carga_Prov_Dist_Sec_BuscaSPU_VMA() {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: generalListaProvinciasSPU_VMA,
        usuarioProvincia: generalUsuarioProvinciaSPU_VMA,
        usuarioDistrito: generalUsuarioDistritoSPU_VMA,
        idCompProvincia: "#txtIdProvinciaSPU_VMA",
        descCompProvincia: "#txtDescProvinciaSPU_VMA",
        idCompDistrito: "#txtIdDistritoSPU_VMA",
        descCompDistrito: "#txtDescDistritoSPU_VMA",
        idCompSiguiente: "#txtIdCategoriaSPU_VMA",
        booTodos: true,
        funcionDistrito: funcionDistritoAutoCompMed_DCA
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionDistritoAutoCompMed_DCA(idProvincia) {
    /*return function (idDistrito) {
     obtenerSectorComercial(idProvincia, idDistrito, "#txtIdCIIUSPU_VMA", "#txtDescCIIUSPU_VMA", "#btn_BuscarSPU_VMA", null, false, false);
     obtenerCiclos(idProvincia, idDistrito, "#txtIdCategoriaSPU_VMA", "#txtDescCategoriaSPU_VMA", "#txtIdCIIUSPU_VMA", null, false, false);
     };*/
}

function busquedaGeneralSPU_VMA() {
    var exito = false;
    var data = {
        tipoBusqueda: $("input:radio[name=miRadioTipoBusquedaSPU_VMA]:checked").val(),
        numInscripcion: $("#txtNumInscripcionSPU_VMA").val(),
        idProvincia: $("#txtIdProvinciaSPU_VMA").val(),
        idDistrito: $("#txtIdDistritoSPU_VMA").val(),
        idCategoria: $("#txtIdCategoriaSPU_VMA").val(),
        idEstadoDesague: $("#txtIdEstadoConDesSPU_VMA").val(),
        codCiiu: $("#txtIdCIIUSPU_VMA").val(),
        consumoMin: $("#txtMinConsPromSPU_VMA").val(),
        consumoMax: $("#txtMaxConsPromSPU_VMA").val(),
        direccion:$("#txtDireccionSPU_VMA").val()
    };
    ajaxGeneral("buscarUsuariosPotencialesUND.htm", data, function () {
        $("#btn_BuscarGeneralSPU_VMA").button('option', 'disabled', true);
        $("#btn_BuscarPorSuministroSPU_VMA").button('option', 'disabled', true);
        $("#btnImprimirPDFPotencialesUNDSPU_VMA").button("option", "disabled", true);
        $("#btnExportarExcelPotencialesUNDSPU_VMA").button("option", "disabled", true);
        setMensaje("#mensajeSPU_VMA", "BUSCANDO USUARIOS POTENCIALES UND, ESPERE POR FAVOR...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            exito = true;
            cargarDataGridSPU_VMA(JSON.parse(data));
//            bloquearParametrosCriticaSPU_VMA(true);
            $("#mensajeSPU_VMA").html(msg);
        }, function (msg, data) {
            if (data === 'imprimir') {
                $("#btnImprimirPDFPotencialesUNDSPU_VMA").button("option", "disabled", false);
                $("#btnExportarExcelPotencialesUNDSPU_VMA").button("option", "disabled", false);
            }
            $("#mensajeSPU_VMA").html(msg);
        }, function (msg) {
            $("#mensajeSPU_VMA").html(msg);
        });
    }, null, function () {
        $("#btn_BuscarGeneralSPU_VMA").button('option', 'disabled', false);
        $("#btn_BuscarPorSuministroSPU_VMA").button('option', 'disabled', false);
        adcoui("#btnGuardarPotencialesUNDSPU_VMA", exito);
    });
}

