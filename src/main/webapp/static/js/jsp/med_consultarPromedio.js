function inicializar_med_consultarPromedio() {
    crearComponentesCP_Med();
    asignarEventosCP_Med();
    iniciarCP_Med();
}

function crearComponentesCP_Med() {
    $("#btnBuscarCP_Med").button();
    $("#btnImpresoraNavegadorCP_Med").button();
    $("#btnCerrarCP_Med").button();
    estilizaBoton("#btnLimpiarCP_Med", BTN.NUEVO);
    estilizaBoton("#btnImpresoraNavegadorCP_Med", BTN.IMPRIMIR);
    estilizaBoton("#btnBuscarCP_Med", BTN.BUSCAR);
    estilizaBoton("#btnCerrarCP_Med", BTN.CANCELAR);
    crearTablaHistoricoConsumoCP_Med();
    crearTablaSuministrosDependientesCP_Med();
}

function asignarEventosCP_Med() {
    saltoSiguiente("#txtNumInscripcionCP_Med", "#btnBuscarCP_Med", 'num');
    buscaEscogeSuministro({
        input: '#txtNumInscripcionCP_Med',
        btn: '#btnBuscarCP_Med'
    });
    $("#btnBuscarCP_Med").click(function () {
        if (validaDatosCP_Med()) {
            buscarPromedioCP_Med();
        }
    });
    $("#btnImpresoraNavegadorCP_Med").click(function () {
        var numInscripcion = $("#lblNumInscripcionCP_Med").html();
        $.download('consultarReporteConsumosSuministro.htm', 'filename=reporte&format=pdf&numInscripcion=' + numInscripcion, "btnImpresoraNavegadorCP_Med", "mensajeCP_Med",
                "GENERANDO REPORTE", "REPORTE GENERADO CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL GENERAR EL REPORTE");
    });

    $("#btnCerrarCP_Med").click(function () {
        cerrarPestania();
    });
}

function iniciarCP_Med() {
    adcoui("#btnImpresoraNavegadorCP_Med", false);
    $("#txtNumInscripcionCP_Med").focus();
}

function limpiarDatosCP_Med() {
    $("#lblNumInscripcionCP_Med").html("");
    $("#lblNombreTitularCP_Med").html("");
    $("#lblTipoSuministroCP_Med").html("");
    $("#lblCategoriaSuministroCP_Med").html("");
    $("#lblPromedioVolumenCP_Med").html("&nbsp;");
}

function validaDatosCP_Med() {
    setMensaje("#mensajeCP_Med", "", 0);
    var numInscripcion = $("#txtNumInscripcionCP_Med").val();
    if ($.trim(numInscripcion).length == 0) {
        setMensaje("#mensajeCP_Med", "INGRESE N&Uacute;MERO DE INSCRIPCI&Oacute;N", 3);
        $("#txtNumInscripcionCP_Med").focus();
        return false;
    }
    if (!isNumeric(numInscripcion)) {
        setMensaje("#mensajeCP_Med", "CAMPO FALTANTE: N&Uacute;MERO DE INSCRIPCI&Oacute;N", 3);
        $("#txtNumInscripcionCP_Med").focus();
        return false;
    }
    return true;
}

function buscarPromedioCP_Med() {
    var exito = false;
    var dataToSend = {
        numInscripcion: $("#txtNumInscripcionCP_Med").val()
    };
    ajaxGeneral("buscarPromedioSuministro.htm", dataToSend
            , function () {
                setMensaje("#mensajeCP_Med", "BUSCANDO...", 1);
                adcoui("#btnBuscarCP_Med", false);
                adcoui("#btnImpresoraNavegadorCP_Med", false);
                limpiarDatosCP_Med();
                $("#listSuministrosDependientesCP_Med").clearGridData();
                $("#listHistoricoConsumoCP_Med").clearGridData();
            }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            setMensaje("#mensajeCP_Med", mensaje, 0);
            var dat = JSON.parse(datare);
            $("#lblNumInscripcionCP_Med").html(dat.numInscripcion);
            $("#lblNombreTitularCP_Med").html(dat.nombreCliente);
            $("#lblTipoSuministroCP_Med").html(dat.descTipoSuministro_t);
            $("#lblCategoriaSuministroCP_Med").html(dat.categoriaSuministro);
            $("#lblPromedioVolumenCP_Med").html(dat.volumenPromedio);

            llenarTablaSuministrosDependientes(dat);
            mostrarHistoricoConsumoSuministro(dat.numInscripcion);
            adcoui("#btnImpresoraNavegadorCP_Med", true);
            $("#txtNumInscripcionCP_Med").focus();
            exito = true;
        }, function (mensaje) {
            setMensaje("#mensajeCP_Med", mensaje, 0);
        }, function (mensaje) {
            setMensaje("#mensajeCP_Med", mensaje, 0);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeCP_Med", errorThrow, 0);
    }, function () {
        adcoui("#btnBuscarCP_Med", true);
        if (exito === false) {
            $("#txtNumInscripcionCP_Med").focus();
        }
    }, false);
}

function crearTablaHistoricoConsumoCP_Med() {
    $("#divTablaHistoricoConsumoCP_Med").html("<table id='listHistoricoConsumoCP_Med' class='w100'></table><div id='plistHistoricoConsumoCP_Med' class='w100'></div>");
    jQuery("#listHistoricoConsumoCP_Med").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 670,
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 10,
        rowList: [10, 20, 30],
        //rownumbers: true,
        colNames: ['Periodo', 'Medidor', 'Lect. Act.', 'Lect. Ant.', 'Cons.Agua', 'Cons.Desague', 'Orig. Consumo', 'Tipo Lectura', 'Impedimento', 'Observaci\xF3n', 'Foto'],
        editurl: 'clientArray',
        colModel: [
            {
                name: 'periodo',
                index: 'periodo',
                width: 7,
                align: 'left',
                sortable: false
            },
            {
                name: 'idMedidor',
                index: 'idMedidor',
                width: 7,
                align: 'center',
                sortable: false
            },
            {
                name: 'lectura_actual',
                index: 'lectura_actual',
                width: 3,
                align: 'center',
                sortable: false
            },
            {
                name: 'lectura_anterior',
                index: 'lectura_anterior',
                width: 3,
                editable: false,
                align: 'center',
                sortable: false
            },
            {
                name: 'consumo_agua',
                index: 'consumo_agua',
                width: 3,
                align: 'center',
                sortable: false
            },
            {
                name: 'consumo_desague',
                index: 'consumo_desague',
                width: 3,
                align: 'center',
                sortable: false
            },
            {
                name: 'origen_consumo',
                index: 'origen_consumo',
                width: 5,
                editable: false,
                align: 'center',
                sortable: false
            },
            {
                name: 'descLectura',
                index: 'descLectura',
                width: 6,
                editable: false,
                align: 'center',
                sortable: false
            },
            {
                name: 'descImpedimento',
                index: 'descImpedimento',
                width: 6,
                editable: false,
                align: 'center',
                sortable: false
            },
            {
                name: 'descObservacion',
                index: 'descObservacion',
                width: 6,
                editable: false,
                align: 'center',
                sortable: false
            },
            {
                name: 'foto_url',
                index: 'foto_url',
                width: 3,
                align: 'center',
                sortable: false
            }

        ],
        pager: "#plistHistoricoConsumoCP_Med",
        viewrecords: true,
        loadtext: "Buscando...",
        caption: "CONSUMOS DEL SUMINISTRO"
    });
    $.addBtnImprimir("#listHistoricoConsumoCP_Med");
}

function crearTablaSuministrosDependientesCP_Med() {
    $("#divTablaSuministrosDependientesCP_Med").html("<table id='listSuministrosDependientesCP_Med' class='w100'></table><div id='plistSuministrosDependientesCP_Med' class='w100'></div>");
    jQuery("#listSuministrosDependientesCP_Med").jqGrid({
        datatype: "local",
        height: 'auto',
        width: '670',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 5,
        rowList: [5, 10],
        //rownumbers: true,
        colNames: ['Num Suministro', 'Suministro', 'Cod.Catastral', 'Titular', 'Direccion', 'Tipo Suministro', 'Categor\xEDa'],
        colModel: [
            {name: 'num_inscrip', index: 'num_inscrip', key: true, hidden: true},
            {name: 'num_inscripcion', index: 'num_inscripcion', width: 20, align: 'center'},
            {name: 'cod_catastral', index: 'cod_catastral', width: 25, align: 'center'},
            {name: 'nombre_cli', index: 'nombre_cli', width: 35},
            {name: 'direccion', index: 'direccion', width: 40},
            {name: 'desc_tipo_suministro', index: 'desc_tipo_suministro', width: 30},
            {name: 'categoria_suministro', index: 'categoria_suministro', width: 30}
        ],
        pager: "#plistSuministrosDependientesCP_Med",
        viewrecords: true,
        caption: "SUMINISTROS DEPENDIENTES",
        onCellSelect: function (rowid, iCol, cellcontent, e) {
            $("#listSuministrosDependientesCP_Med").setSelection($("#lblNumInscripcionCP_Med").html());
        }
    });
    $.addBtnImprimir("#listSuministrosDependientesCP_Med");
}

function reiniciarCP_Med() {
    limpiarDatosCP_Med();
    adcoui("#btnLimpiarCP_Med", false);
    $("#txtNumInscripcionCP_Med").val("");
    setMensaje("#mensajeCP_Med", "Ingrese n&uacute;mero de inscripci&oacute;n", 1);
    $("#txtNumInscripcionCP_Med").focus();
}
function llenarTablaSuministrosDependientes(dat) {
    var lSuministrosDependientes = dat.listSuministrosDependientes;
    for (var i in lSuministrosDependientes) {
        lSuministrosDependientes[i].num_inscripcion = "<input type=\u0027button\u0027 id=\u0027btn_tbm_" + i + "\u0027 class=\u0027btnTr\u0027 onclick=\u0027mostrarHistoricoConsumoSuministro(" + lSuministrosDependientes[i].num_inscrip + ")\u0027 value=\u0027" + lSuministrosDependientes[i].num_inscrip + "\u0027>";
    }
    if (lSuministrosDependientes.length === 1) {
        $("#listSuministrosDependientesCP_Med").setCaption("DETALLES DEL SUMINISTRO " + dat.numInscripcion);
    } else {
        $("#listSuministrosDependientesCP_Med").setCaption("SUMINISTROS DEPENDIENTES DE  " + dat.numInscripcion);
    }
    $("#listSuministrosDependientesCP_Med").setGridParam({data: lSuministrosDependientes});
    $("#listSuministrosDependientesCP_Med").trigger("reloadGrid");
    $("#listSuministrosDependientesCP_Med").setSelection(dat.numInscripcion, true);
}
function mostrarHistoricoConsumoSuministro(numInscripcion) {
    var exito = false;
    var dataToSend = {
        numInscripcion: numInscripcion
    };
    ajaxGeneral("obtenerHistoricoConsumoPorSuministro.htm", dataToSend
            , function () {
                setMensaje("#mensajeCP_Med", "BUSCANDO CONSUMOS...", 1, true);
                adcoui("#btnBuscarCP_Med", false);
                $("#listHistoricoConsumoCP_Med").clearGridData();
            }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            setMensaje("#mensajeCP_Med", mensaje, 0, true);
            var dat = JSON.parse(datare);
            //Llenar tabla de consumos del suministro   
            for (var i in dat) {
                if ((dat[i].foto_url).length>0) {
                    dat[i].foto_url = "<a href=" + dat[i].foto_url + " target='_blank' >Ver</a>";
                }
            }
            $("#listHistoricoConsumoCP_Med").setCaption("CONSUMOS DEL SUMINISTRO " + numInscripcion);
            $("#listHistoricoConsumoCP_Med").setGridParam({data: dat});
            $("#listHistoricoConsumoCP_Med").trigger("reloadGrid");
            exito = true;
        }, function (mensaje) {
            setMensaje("#mensajeCP_Med", mensaje, 0, true);
        }, function (mensaje) {
            setMensaje("#mensajeCP_Med", mensaje, 0, true);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeCP_Med", errorThrow, 0, true);
    }, function () {
        adcoui("#btnBuscarCP_Med", true);
        if (exito === false) {
            $("#txtNumInscripcionCP_Med").focus();
        }
    }, false);
}
