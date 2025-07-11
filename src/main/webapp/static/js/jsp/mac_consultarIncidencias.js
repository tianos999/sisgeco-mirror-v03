function inicializar_mac_consultarIncidencias() {
    crearComponentesCI_Mac();
    asignarEventosCI_Mac();
    iniciarCI_Mac();
}

function iniciarCI_Mac() {
    cargarDataGridIncidenciasCI_Mac();
}

function asignarEventosCI_Mac() {
    $("#btnConsultarCI_Mac").click(function () {
        buscarIncidenciasRangoFechasCI_Mac();
    });
}

function crearComponentesCI_Mac() {

    $("#btnConsultarCI_Mac").button();

    estilizaBoton("#btnConsultarCI_Mac", BTN.BUSCAR);

    $("#txt_FechaInicioCI_Mac").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            $("#txt_FechaFinCI_Mac").datepicker("option", "minDate", $("#txt_FechaInicioCI_Mac").val());
            setTimeout(function () {
                $("#txt_FechaFinCI_Mac").focus();
            }, 100);
        }
    });
    $("#txt_FechaFinCI_Mac").datepicker({
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            setTimeout(function () {
                $("#btnConsultarCI_Mac").focus();
            }, 100);
        }
    });

    crearGridIncidenciasCI_Mac();
}

function crearGridIncidenciasCI_Mac() {
    $("#tbIncidenciasCI_Mac").jqGrid({
        datatype: "local",
        height: "auto",
        width: 730,
        rowNum: 10,
        rowList: [10, 20, 30],
        pager: "#pTbIncidenciasCI_Mac",
        colNames: ['ID', 'PROVINCIA', 'DISTRITO', 'DIRECCION', 'DESCRIPCION', 'FECHA', 'ESTADO'],
        colModel: [
            {
                name: 'numIncidencia',
                width: 10,
                hidden: true
            },
            {
                name: 'provincia',
                index: 'provincia',
                sortable: false,
                align: 'center',
                width: 30
            },
            {
                name: 'distrito',
                index: 'distrito',
                sortable: false,
                align: 'center',
                width: 30
            },
            {
                name: 'direccion',
                index: 'direccion',
                sortable: false,
                align: 'center',
                width: 100
            },
            {
                name: 'desIncidencia',
                index: 'desIncidencia',
                sortable: false,
                align: 'center',
                width: 100
            },
            {
                name: 'fecha',
                index: 'fecha',
                sortable: false,
                align: 'center',
                width: 30
            }, {
                name: 'estado',
                index: 'estado',
                width: 30,
                align: 'center',
                sortable: false
            }
        ],
        viewrecords: true,
        hidegrid: false
    });

    var pager = $("#tbIncidenciasCI_Mac").getGridParam('pager');
    $("#tbIncidenciasCI_Mac").navGrid(pager, {
        edit: false,
        add: false,
        del: false,
        search: false,
        refresh: false
    }).navButtonAdd(pager, {
        caption: "Acciones",
        buttonicon: "ui-icon-document",
        onClickButton: function () {
            verAccionesIncidenciaCI_Mac();
        },
        position: "last"
    });
}

function cargarDataGridIncidenciasCI_Mac(data) {
    $("#tbIncidenciasCI_Mac").clearGridData();
    $("#tbIncidenciasCI_Mac").setDataJQrid(data);
    $("#tbIncidenciasCI_Mac").trigger('reloadGrid');
}

function esBusquedaValidaCI_Mac() {
    if ($("#txt_FechaInicioCI_Mac").val() == "" || $("#txt_FechaFinCI_Mac").val() == "") {
        $("#msjErrorCI_Mac").html("<span class='lbFracaso'>DEBE COMPLETAR TODOS LO CAMPOS</span>");
        return false;
    }
    return true;
}

function buscarIncidenciasRangoFechasCI_Mac() {
    if (esBusquedaValidaCI_Mac()) {
        ajaxGeneral("obtenerIncidenciasRangoFechas.htm", {
            inicio: $("#txt_FechaInicioCI_Mac").val(),
            fin: $("#txt_FechaFinCI_Mac").val()
        },
                function () {
                    setMensaje("#msjErrorCI_Mac", "BUSCANDO INCIDENCIAS...", 1);
                    iniciarCI_Mac();
                },
                function (datare) {
                    ejecutarSuccessDefault(datare,
                            function (mensaje, datar) {
                                cargarDataGridIncidenciasCI_Mac(JSON.parse(datar));
                                setMensaje("#msjErrorCI_Mac", "", 1);
                            },
                            function (mensaje) {
                                setMensaje("#msjErrorCI_Mac", mensaje, 0);
                                $("#btnConsultarCI_Mac").focus();
                            },
                            function (mensaje) {
                                setMensaje("#msjErrorCI_Mac", mensaje, 0);
                                $("#btnConsultarCI_Mac").focus();
                            });
                },
                function (a, b, errorThrow) {
                    setMensaje("#msjErrorCI_Mac", errorThrow, 0);
                    $("#btnConsultarCI_Mac").focus();
                },
                function () {

                }
        );
    }
}

function verAccionesIncidenciaCI_Mac() {
    $("#dialog-accionesIncidenciaCI_Mac").dialog("destroy");
    $("#dialog-accionesIncidenciaCI_Mac").html("<table id='tbAccionesIncidenciaCI_Mac'></table><div id='pTbAccionesIncidenciaCI_Mac'></div>");
    crearDialog({
        div: "#dialog-accionesIncidenciaCI_Mac",
        escape: true,
        autoOpen: false,
        alto: 370,
        ancho: 700,
        titulo: "ACCIONES REALIZADAS",
        funcionOpen: function () {
        },
        botones: [
            {
                text: "Aceptar",
                click: function () {
                    $("#dialog-accionesIncidenciaCI_Mac").dialog("close");
                }
            }]
    });

    $("#tbAccionesIncidenciaCI_Mac").jqGrid({
        datatype: "local",
        height: "auto",
        width: 678,
        rowNum: 10,
        rowList: [10, 20, 30],
        pager: "#pTbAccionesIncidenciaCI_Mac",
        colNames: ['ID', 'FECHA', 'ACCION'],
        colModel: [
            {
                name: 'numSeguimientoIncidencia',
                width: 10,
                hidden: true
            },
            {
                name: 'fecha',
                index: 'fecha',
                sortable: false,
                align: 'center',
                width: 30
            },
            {
                name: 'accion',
                index: 'accion',
                sortable: false,
                align: 'center',
                width: 180
            }
        ],
        viewrecords: true,
        hidegrid: false
    });
    var rowId = $("#tbIncidenciasCI_Mac").getGridParam('selrow');
    if (rowId !== null) {
        setMensaje("#msjErrorCI_Mac", "", MSG.INFO);
        var row = $("#tbIncidenciasCI_Mac").getRowData(rowId);
        cargarDataAccionesPorIncidenciaCI_Mac(row.numIncidencia);
    } else {
        setMensaje("#msjErrorCI_Mac", "SELECCIONE UNA FILA DE LA TABLA", MSG.FRACASO);
    }
}

function cargarDataAccionesPorIncidenciaCI_Mac(numIncidencia) {
    ajaxGeneral("listaRecorridoIncidenciaOld.htm", {
        numIncidencia: numIncidencia
    },
            function () {
                setMensaje("#msjErrorCI_Mac", "BUSCANDO ACCIONES...", 1);
            },
            function (datare) {
                ejecutarSuccessDefault(datare,
                        function (mensaje, datar) {
                            $("#tbAccionesIncidenciaCI_Mac").clearGridData();
                            $("#tbAccionesIncidenciaCI_Mac").setDataJQrid(JSON.parse(datar));
                            $("#tbAccionesIncidenciaCI_Mac").trigger('reloadGrid');
                            $("#dialog-accionesIncidenciaCI_Mac").dialog("open");
                            setMensaje("#msjErrorCI_Mac", "", 1);
                        },
                        function (mensaje) {
                            setMensaje("#msjErrorCI_Mac", mensaje, 0);
                            $("#btnConsultarCI_Mac").focus();
                        },
                        function (mensaje) {
                            setMensaje("#msjErrorCI_Mac", mensaje, 0);
                            $("#btnConsultarCI_Mac").focus();
                        });
            },
            function (a, b, errorThrow) {
                setMensaje("#msjErrorCI_Mac", errorThrow, 0);
                $("#btnConsultarCI_Mac").focus();
            },
            function () {

            }
    );
}