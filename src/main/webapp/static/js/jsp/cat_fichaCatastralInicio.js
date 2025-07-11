function inicializarFichaCatastralInicio() {
    crearComponentesFCI_Cat();
    asignarEventosFCI_Cat();
    iniciarFCI_Cat();
}

function crearComponentesFCI_Cat() {
    $("#btnBuscarFCI_Cat").button();
    estilizaBoton("#btnBuscarFCI_Cat", BTN.BUSCAR);
    $("#btnNuevoFCI_Cat").button();
    estilizaBoton("#btnNuevoFCI_Cat", BTN.NUEVO);
    $("#btnNuevoSinSuministroFCI_Cat").button();
    estilizaBoton("#btnNuevoSinSuministroFCI_Cat", BTN.NUEVO);
    crearTablaFichasCatastralesFCI_Cat();
}

function asignarEventosFCI_Cat() {
    saltoSiguiente("#txtNumInscripcionBusqFCI_Cat", "#btnBuscarFCI_Cat", 'num');
    buscaEscogeSuministro({
        input: '#txtNumInscripcionBusqFCI_Cat',
        btn: '#btnBuscarFCI_Cat'
    });
    $("#btnBuscarFCI_Cat").click(function () {
        buscarFichasCatastralesFCI_Cat();
    });
    $("#btnNuevoFCI_Cat").click(function () {
        cargarFormularioNuevaFichaFCI_Cat();
    });
    $("#btnNuevoSinSuministroFCI_Cat").click(function () {
        cargarFormularioNuevaFichaSinSuministroFCI_Cat();
    });
}

function iniciarFCI_Cat() {
    adcoui("#btnNuevoFCI_Cat", false);
    adcoui("#btnNuevoSinSuministroFCI_Cat", true);
    buscarFichasAutomaticamenteFCI_Cat();
    $("#txtNumInscripcionBusqFCI_Cat").focus();
}

function crearTablaFichasCatastralesFCI_Cat() {
    $("#tblFichasCatastralesFCI_Cat").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 700,
        rowNum: 10,
        rowList: [10, 20],
        colNames: ['Id Ficha', 'Fec. Encuesta', 'Encuestador', 'Supervisor', 'Registrada Por', 'Estado', 'Opci\xF3n'],
        colModel: [
            {name: 'idCorrFicha', index: 'idCorrFicha', width: 2, align: 'center', sortable: false, classes: 'btnTr'},
            {name: 'fechaEncuesta', index: 'fechaEncuesta', width: 3, align: 'center', sortable: false},
            {name: 'encuestador', index: 'encuestador', width: 4, align: 'left', sortable: false},
            {name: 'supervisor', index: 'supervisor', width: 4, align: 'left', sortable: false},
            {name: 'operador', index: 'operador', width: 4, align: 'left', sortable: false},
            {name: 'descEstado', index: 'descEstado', width: 2, align: 'center', sortable: false},
            {name: 'btnOpcion', index: 'btnOpcion', width: 2, align: 'center', sortable: false}
        ],
        onCellSelect: function (rowid, iCol, cellcontent, e) {
            //cargarDetalleGestionMedidoresGM_CMed(rowid, iCol, cellcontent);
        },
        pager: "#pTblFichasCatastralesFCI_Cat",
        viewrecords: true,
        hidegrid: false,
        caption: "FICHAS CATASTRALES",
        sortname: 'idCorrFicha',
        sortorder: 'desc'
    });
    $.addBtnImprimir("#tblFichasCatastralesFCI_Cat");
}

function cargarFormularioNuevaFichaFCI_Cat() {
    var numInscripcion = $("#txtNumInscripcionFCI_Cat").val();
    var idProvincia = $("#txtHIdPronvinciaFCI_Cat").val();
    var idDistrito = $("#txtHIdDistritoFCI_Cat").val();
    if (numInscripcion !== null && numInscripcion !== undefined && numInscripcion !== '') {
        cargaDinamicoComercial($("#txtHIdFlujoFCI_Cat").val(), "nuevoConSuministro", "#divFichaCatastralInicioFCI_Cat", {
            numInscripcion: numInscripcion,
            idProvincia: idProvincia,
            idDistrito: idDistrito
        });
    } else {
        setMensaje("#mensajeFCI_Cat", "PARA REGISTRAR UNA NUEVA FICHA CATASTRAL DEBE REALIZAR LA B\xDASQUEDA", MSG.FRACASO);
        $("#txtNumInscripcionBusqFCI_Cat").focus();
    }
}

function cargarFormularioNuevaFichaSinSuministroFCI_Cat() {
    cargaDinamicoComercial($("#txtHIdFlujoFCI_Cat").val(), "nuevoSinSuministro", "#divFichaCatastralInicioFCI_Cat", {
    });

}

function buscarFichasCatastralesFCI_Cat() {
    var numInscripcion = $("#txtNumInscripcionBusqFCI_Cat").val();
    if (isNotVacio(numInscripcion)) {
        buscarFichasCatastralesSuministroFCI_Cat(numInscripcion);
    } else {
        setMensaje("#mensajeFCI_Cat", "POR FAVOR INGRESE EL SUMINISTRO PARA REALIZAR LA B\xDASQUEDA", MSG.FRACASO);
        $("#txtNumInscripcionBusqFCI_Cat").focus();
    }
}

function llenarDatosSuministroFCI_Cat(datos) {
    var toSuministro = datos.toSuministro;
    $("#txtNumInscripcionFCI_Cat").val(toSuministro.numInscripcion);
    $("#txtCodCatFCI_Cat").val(toSuministro.codCatastral);
    $("#txtNombreFCI_Cat").val(toSuministro.nombreCliente);
    $("#txtDirFCI_Cat").val(toSuministro.direccionPredio);
    $("#txtHIdPronvinciaFCI_Cat").val(toSuministro.provincia);
    $("#txtHIdDistritoFCI_Cat").val(toSuministro.distrito);
    llenarTablaFichasCatastralesFCI_Cat(datos.listFichas);
}

function buscarFichasAutomaticamenteFCI_Cat() {
    var numInscripcion = $("#txtHNumInscripcionFCI_Cat").val();
    if (isNotVacio(numInscripcion)) {
        $("#txtNumInscripcionBusqFCI_Cat").val($("#txtHNumInscripcionFCI_Cat").val());
        buscarFichasCatastralesSuministroFCI_Cat(numInscripcion);
    }
}

function buscarFichasCatastralesSuministroFCI_Cat(numInscripcion) {
    var exito = false;
    ajaxGeneral("buscarFichasCatastralesSuministro.htm", {
        numInscripcion: numInscripcion
    }, function () {
        setMensaje("#mensajeFCI_Cat", "BUSCANDO FICHAS CATASTRALES. ESPERE POR FAVOR...", MSG.INFO);
        adcoui("#btnBuscarFCI_Cat", false);
        adcoui("#btnNuevoFCI_Cat", false);
        limpiarCamposFCI_Cat();
    }, function (data) {
        ejecutarSuccessDefault(data, function (mensaje, datar) {
            var data = JSON.parse(datar);
            llenarDatosSuministroFCI_Cat(data);
            setMensaje("#mensajeFCI_Cat", mensaje, MSG.INFO2);
            exito = true;
            $("#btnNuevoFCI_Cat").html('<span class="ui-button-icon-primary ui-icon ui-icon-document"></span><span class="ui-button-text">AGREGAR FICHA A SUMINISTRO ' + numInscripcion + '</span>');
        }, function (mensaje) {
            setMensaje("#mensajeFCI_Cat", mensaje, MSG.FRACASO);
        }, function (mensaje) {
            setMensaje("#mensajeFCI_Cat", mensaje, MSG.EXCEPTION);
        });
    }, null, function () {
        adcoui("#btnBuscarFCI_Cat", true);
        adcoui("#btnNuevoFCI_Cat", exito);
        adcoui("#btnNuevoSinSuministroFCI_Cat", !exito);
        if (exito) {
            $("#btnNuevoFCI_Cat").focus();
        } else {
            $("#txtNumInscripcionBusqFCI_Cat").focus();
        }
    });
}

function limpiarCamposFCI_Cat() {
    $(".rstAdminFCI_Cat").val("");
    $("#tblFichasCatastralesFCI_Cat").clearGridData();
}

function llenarTablaFichasCatastralesFCI_Cat(fichas) {
    for (var i in fichas) {
        fichas[i].btnOpcion = '<button id=\x27btnprintconvenio' + i + '\x27 class=\u0027btnprint\u0027 type=\u0027button\u0027 title=\u0027Imprimir Ficha Catastral\u0027  onclick="imprimirFichaCatastralFCI_Cat(\'' +
                fichas[i].idCorrFicha + '\',\'btnprintconvenio' + i + '\');"><span class=\x27ui-icon ui-icon-print\x27></span></button>';
        if ($("#hddAnularFicha_FCI_Cat").val() === 'true') {
            if (fichas[i].descEstado === 'ACTIVA') {
                fichas[i].btnOpcion = fichas[i].btnOpcion + ' <button id=\x27btnAnularFicha' + i + '\x27 class=\u0027btnprint\u0027 type=\u0027button\u0027 title=\u0027Anular Ficha Catastral\u0027  onclick="cargarAnularFichaCatastralFCI_Cat(\'' +
                        fichas[i].idCorrFicha + '\');"><span class=\x27ui-icon ui-icon-trash\x27></span></button>';
            }
        }
    }
    $("#tblFichasCatastralesFCI_Cat").jqGrid('setGridParam', {
        data: fichas
    });
    $("#tblFichasCatastralesFCI_Cat").trigger('reloadGrid');
}

function imprimirFichaCatastralFCI_Cat(idCorrFicha, boton) {
    setMensaje("#mensajeFCI_Cat", "", MSG.INFO2);
    if (idCorrFicha.length === 0) {
        setMensaje("#mensajeFCI_Cat", "NO SE PUEDE IMPRIMIR FICHA CATASTRAL", MSG.FRACASO);
        return;
    }
    $.download('imprimirFichaCatastral.htm', 'filename=reporte&format=pdf&idCorrFicha=' + idCorrFicha, boton,
            "mensajeFCI_Cat", "IMPRIMIENDO FICHA CATASTRAL", "FICHA CATASTRAL IMPRESO CORRECTAMENTE", "OCURRIO UN ERROR AL IMPRIMIR FICHA CATASTRAL");
}

function cargarAnularFichaCatastralFCI_Cat(idCorrFicha) {
    $("#hddIdCorrAnularFicha_FCI_Cat").val(idCorrFicha);
    $("#dialog-ConfirmaAnularFichaFCI_Cat").dialog('destroy');
    crearDialogMensajeConfirmacion("#dialog-ConfirmaAnularFichaFCI_Cat", function () {
        $("#dialog-ConfirmaAnularFichaFCI_Cat").html("<p align='center'><strong><span class='textUpper' style='font-size:10px'>\xBFEST\xC1 SEGURO DE ANULAR LA FICHA N\xB0 " + $("#hddIdCorrAnularFicha_FCI_Cat").val() + " \x3F</span></strong>"
                + "<hr><div id='mensajeAnularFCI_Cat' class='w100 mensaje'><span class='lbinfo'>INGRESE MOTIVO DE ANULACI&Oacute;N</span></div><hr>"
                + "<br/><textarea class='w98 textUpper' cols='40' rows='1' id='txtMotivoAnulacionFichaFCI_Cat'></textarea></p>");
        $("#txtMotivoAnulacionFichaFCI_Cat").select();
        $("#txtMotivoAnulacionFichaFCI_Cat").focus();
        saltoSiguiente("#txtMotivoAnulacionFichaFCI_Cat", "#btnConfirmaAnularFichaFCI_Cat_aceptar");
    }, function () {
        anularFichaCatastralFCI_Cat();
    }, function () {
        $("#dialog-ConfirmaAnularFichaFCI_Cat").dialog('close');
    }, "", 300, 190, "ANULAR FICHA", "CANCELAR", false);
    $("#dialog-ConfirmaAnularFichaFCI_Cat").dialog('open');
}

function anularFichaCatastralFCI_Cat() {
    var motivoAnulacion = $.trim($("#txtMotivoAnulacionFichaFCI_Cat").val());
    if (motivoAnulacion.length == 0) {
        setMensaje("#mensajeAnularFCI_Cat", "CAMPO FALTANTE: MOTIVO DE ANULACI\xD3N", MSG.FRACASO);
        $("#txtMotivoAnulacionFichaFCI_Cat").focus();
    } else {
        $("#dialog-ConfirmaAnularFichaFCI_Cat").dialog('close');
        setMensaje("#mensajeAnularFCI_Cat", "", MSG.INFO);

        var exito = false;
        ajaxGeneral("anularFichaCatastral.htm", {
            idCorrFichaCatastral: $("#hddIdCorrAnularFicha_FCI_Cat").val(),
            motivoAnulacion: motivoAnulacion.toUpperCase()
        }, function () {
            setMensaje("#mensajeFCI_Cat", "ELIMINANDO FICHA CATASTRAL. ESPERE POR FAVOR...", MSG.INFO);
            adcoui("#btnBuscarFCI_Cat", false);
            adcoui("#btnNuevoFCI_Cat", false);
        }, function (data) {
            ejecutarSuccessDefault(data, function (mensaje, datar) {
                var data = JSON.parse(datar);
                setMensaje("#mensajeFCI_Cat", mensaje + " SE RECARGAR\xC1 LA B\xDASQUEDA", MSG.INFO2);
                adcoui("#btnBuscarFCI_Cat", true);
                setTimeout(function () {
                    $("#btnBuscarFCI_Cat").click();
                }, 2000);
                exito = true;
            }, function (mensaje) {
                setMensaje("#mensajeFCI_Cat", mensaje, MSG.FRACASO);
            }, function (mensaje) {
                setMensaje("#mensajeFCI_Cat", mensaje, MSG.EXCEPTION);
            });
        }, null, function () {
            adcoui("#btnBuscarFCI_Cat", true);
            adcoui("#btnNuevoFCI_Cat", exito);
            adcoui("#btnNuevoSinSuministroFCI_Cat", !exito);
            if (exito) {
                $("#btnNuevoFCI_Cat").focus();
            } else {
                $("#txtNumInscripcionBusqFCI_Cat").focus();
            }
        });
    }
}