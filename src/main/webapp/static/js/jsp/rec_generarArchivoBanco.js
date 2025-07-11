function inicializar_rec_generarArchivoBanco() {
    crearComponentesGAB_Rec();
    asignarEventosGAB_Rec();
    iniciarGAB_Rec();
}

function crearComponentesGAB_Rec() {
    crearTablaBancosGAB_Rec();
    $("#btnGenerarGAB_Rec").button();
    estilizaBoton("#btnGenerarGAB_Rec", BTN.GENERAR);
}

function iniciarGAB_Rec() {
    llenarTablaBancosGAB_Rec();
}

function asignarEventosGAB_Rec() {
    $("#chkGenerarTodosGAB_Rec").click(function () {
        marcarTodosBancosGAB_Rec($(this).is(":checked"));
    });
    $("#btnGenerarGAB_Rec").click(function () {
        if (hayBancosSeleccionadosGAB_Rec()) {
            generarArchivoCobranzaBancoGAB_Rec();
        } else {
            setMensaje("#mensajeGAB_Rec", "NO HAY BANCOS SELECCIONADOS PARA GENERAR ARCHIVO DE COBRANZA", MSG.FRACASO);
        }
    });
}

function crearTablaBancosGAB_Rec() {
    var lastSel;
    $("#listBancosGAB_Rec").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 400,
        rowNum: 1000,
        colNames: ['Id', 'Banco', '\xBFGenerar\x3F'],
        colModel: [
            {name: 'id', index: 'id', width: 2, align: 'center', key: true, sortable: false},
            {name: 'descripcion', index: 'descripcion', width: 5, align: 'left', sortable: false},
            {name: 'flagGenerar', index: 'flagGenerar', width: 2, align: 'center', editable: true, edittype: "checkbox", sortable: false,
                editoptions: {
                    value: "SI:NO",
                    dataEvents: [
                        {
                            type: 'click',
                            fn: function (e) {
                                $("#listBancosGAB_Rec").saveRow(lastSel, true, 'clientArray');
                                if (!$(e.target).is(':checked')) {
                                    mdchChkMarcarTodosBancosGAB_Rec(false);
                                } else {
                                    if (esUltimoBancoGAB_Rec())
                                        mdchChkMarcarTodosBancosGAB_Rec(true);
                                }
                            }
                        },
                        {
                            type: 'blur',
                            fn: function (e) {
                                $("#listBancosGAB_Rec").saveRow(lastSel, true, 'clientArray');
                            }
                        }]
                },
                search: false
            }
        ],
        viewrecords: true,
        hidegrid: false,
        sortable: false,
        onSelectRow: function (rowid, status, e) {
            $("#listBancosGAB_Rec").saveRow(lastSel, true, 'clientArray');
            if (status) {
                $("#listBancosGAB_Rec").editRow(rowid, true);
            }
            lastSel = rowid;
        },
        caption: "LISTA DE BANCOS"
    });
}

function esUltimoBancoGAB_Rec() {
    var lista = $("#listBancosGAB_Rec").getGridParam('data');
    var cantSeleccionados = 0;
    for (var i in lista) {
        if (lista[i].flagGenerar.toString() === 'SI')
            cantSeleccionados++;
    }
    return cantSeleccionados === lista.length;
}

function mdchChkMarcarTodosBancosGAB_Rec(op) {
    mdch("#chkGenerarTodosGAB_Rec", op);
}

function llenarTablaBancosGAB_Rec() {
    var lista = listasTOGAB_Rec.bancos;
    if (lista !== null && lista !== undefined && lista.length > 0) {
        setListaBancosGAB_Rec(lista);
        $("#listBancosGAB_Rec").jqGrid('setGridParam', {
            data: lista
        });
        $("#listBancosGAB_Rec").trigger('reloadGrid');
    }
}

function setListaBancosGAB_Rec(lista) {
    for (var i in lista) {
        lista[i].flagGenerar = 'SI';
    }
}

function marcarTodosBancosGAB_Rec(modo) {
    var lista = $("#listBancosGAB_Rec").getGridParam('data');
    if (modo) {
        for (var i in lista) {
            lista[i].flagGenerar = 'SI';
        }
    } else {
        for (var j in lista) {
            lista[j].flagGenerar = 'NO';
        }
    }
    $("#listBancosGAB_Rec").trigger('reloadGrid');
}

function hayBancosSeleccionadosGAB_Rec() {
    var lista = $("#listBancosGAB_Rec").getGridParam('data');
    for (var i in lista) {
        if (lista[i].flagGenerar === 'SI')
            return true;
    }
    return false;
}

function generarArchivoCobranzaBancoGAB_Rec(){
    var datos = {
        listBancos: getBancosSeleccionadosGAB_Rec()
    };
    $.download('generarArchivoBanco.htm','filename=reporte&format=xls&'+$.param(datos),"btnGenerarGAB_Rec", "mensajeGAB_Rec");
}

function getBancosSeleccionadosGAB_Rec(){
    var lista = $("#listBancosGAB_Rec").getGridParam('data');
    var lBancos = [];
    for (var i in lista) {
        if (lista[i].flagGenerar === 'SI')
            lBancos.push(lista[i].id);
    }
    return JSON.stringify(lBancos);
}