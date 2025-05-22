/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

var tablaDA_ISSCT_Mac = "#tablaDocAdjISSCT_Mac";
var pTablaDA_ISSCT_Mac = "#ptablaDocAdjISSCT_Mac";
function iniciar_mac_ingresoSolicitudServicioCambioTitular(fecha) {
    crearComponentesISSCT_Mac(fecha);
    asignarEventosISSCT_Mac();
    iniciarVistaISSCT_Mac();
    buscaEscogeOficioRespuesta({
        input: '#txtNumOficioISSCT_Mac',
        btn: '#btnBuscarOficioISSCT_Mac',
        idCorrZonal: "#txtIdCorrZonalISSCT_Mac",
        descZonal: "#txtDescZonalISSCT_Mac"
    });
}

function crearTablaDA_ISSCT_Mac(fecha) {
    var lastSel;
    var boo = false;
    var opciones = {
        datatype: "local",
        url: 'clientArray',
        editurl: 'clientArray',
        cellsubmit: 'clientArray',
        height: 'auto',
        width: '600',
        rowNum: 20,
        rowList: [20, 40],
        colNames: ['Id', 'Prioridad', 'DPrioridad', 'Descripci&oacute;n', '(*)N&uacute;mero', 'Lugar', 'Fecha'],
        colModel: [
            {
                name: 'idDato',
                index: 'idDato',
                width: 2,
                align: 'center',
                sorttype: "int",
                hidden: true,
                key: true
            }, {
                name: 'obligatorio',
                index: 'obligatorio',
                width: 2,
                sorttype: "int",
                hidden: true,
                align: 'center'
            }, {
                name: 'dobligatorio',
                index: 'dobligatorio',
                width: 1,
                editable: true
            }, {
                name: 'descripcionDato',
                index: 'descripcionDato',
                width: 16,
                sortable: false,
                align: 'justify'
            },
            {
                name: 'numero',
                index: 'numero',
                width: 4,
                align: 'left',
                sortable: false,
                editable: true,
                edittype: 'text',
                editoptions: {
                    size: 13,
                    maxlength: 50,
                    dataInit: function(elem) {
                        $(elem).addClass('textUpper')
                    }
                },
                classes: 'textUpper',
                hidden: true
            }
            , {
                name: 'lugar',
                index: 'lugar',
                width: 6,
                align: 'left',
                sortable: false,
                editable: true,
                edittype: 'text',
                editoptions: {
                    size: 20,
                    maxlength: 500,
                    dataInit: function(elem) {
                        $(elem).addClass('textUpper')
                    }
                },
                classes: 'textUpper',
                hidden: true
            }, {
                name: 'fecha',
                index: 'fecha',
                width: 3,
                align: 'center',
                sortable: false,
                editable: true,
                edittype: 'text',
                editoptions: {
                    size: 9,
                    readonly: '',
                    maxlength: 500,
                    dataInit: function(elem) {
                        $(elem).datepicker({
                            firstDay: 1,
                            maxDate: fecha
                        });
                    }
                },
                classes: 'textUpper',
                hidden: true
            }
        ],
        onSelectRow: function(id) {
            if ((id && id !== lastSel) || !boo) {
                jQuery("#tablaDocAdjISSCT_Mac").saveRow(lastSel, true, 'clientArray');
                jQuery("#tablaDocAdjISSCT_Mac").editRow(id, true);
                boo = false;
            }
            lastSel = id
        },
        multiselect: true,
        viewrecords: true,
        grouping: true,
        groupingView: {
            groupField: ['dobligatorio'],
            groupColumnShow: [false]
        },
        pager: "#ptablaDocAdjISSCT_Mac",
        sortname: 'obligatorio '
    };
    tableToGrid(tablaDA_ISSCT_Mac, opciones);
    $(tablaDA_ISSCT_Mac).trigger('reloadGrid');
}

function crearComponentesISSCT_Mac(fecha) {
    $('#tabsISSCT_Mac').crearTabs({
        selects: [{
                index: 5,
                input: "#xxx",
                event: function() {
                    $("#btnDocAdjISSCT_Mac").click();
                }
            }]
    });
    $("#tabsISSCT_Mac").tabs({
//        disabled: [1,2,3,4,5]
    });
    $("#tabsHSoliISSCT_Mac").hide();
    $("#tabsISSCT_Mac").tabs("option", "selected", 0);
    $("#btnBuscarSuministroISSCT_Mac").button();
    $("#btnBuscarClienteSoliISSCT_Mac").button();
    $("#btnAceptarDirSoliISSCT_Mac").button();
    $("#btnBuscarClienteReprISSCT_Mac").button();
    $("#btnAceptarDirReprISSCT_Mac").button();
    $("#btnNuevoISSCT_Mac").button();
    $("#btnAceptarISSCT_Mac").button();
    $("#btnImpSolISSCT_Mac").button();
    $("#btnSalirISSCT_Mac").button();
    $("#btnDocAdjISSCT_Mac").button();
    $("#btnBuscarOficioISSCT_Mac").button();

    adcoui("#btnAceptarISSCT_Mac", false);
    adcoui("#btnImpSolISSCT_Mac", false);

    estilizaBoton("#btnDocAdjISSCT_Mac", BTN.BUSCAR);
    estilizaBoton("#btnBuscarSuministroISSCT_Mac", BTN.BUSCAR);
    estilizaBoton("#btnImpSolISSCT_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnNuevoISSCT_Mac", BTN.NUEVO);
    estilizaBoton("#btnSalirISSCT_Mac", BTN.CANCELAR);
    estilizaBoton("#btnAceptarISSCT_Mac", BTN.GUARDAR);
    estilizaBoton("#btnBuscarClienteSoliISSCT_Mac", BTN.BUSCAR);
    estilizaBoton("#btnBuscarClienteReprISSCT_Mac", BTN.BUSCAR);
    estilizaBoton("#btnAceptarDirSoliISSCT_Mac", BTN.ACEPTAR);
    estilizaBoton("#btnBuscarOficioISSCT_Mac", BTN.BUSCAR);
    $("#txtNumOficioISSCT_Mac").mask("9999-9999", {
        placeholder: "0"
    });

    cargaDataAutoComp(getProvinciasISSCT_Mac(), "#txtIdProvinciaSoliISSCT_Mac", "#txtDescProvinciaSoliISSCT_Mac", "#txtIdDistritoSoliISSCT_Mac",
            function(idProvincia) {
                obtenerDistritos(idProvincia, "0", "#txtIdDistritoSoliISSCT_Mac", "#txtDescDistritoSoliISSCT_Mac", "#txtNumZonaSoliISSCT_Mac",
                        function(idDistrito) {
                            $(".clPDDepSoliISSCT_Mac").attr("disabled", false);
                            obtenerZonas(idProvincia, idDistrito, "#txtNumZonaSoliISSCT_Mac", "#txtTipoZonaSoliISSCT_Mac", "#txtDescZonaSoliISSCT_Mac", "#txtNumViaSoliISSCT_Mac");
                            obtenerVias(idProvincia, idDistrito, "#txtNumViaSoliISSCT_Mac", "#txtTipoViaSoliISSCT_Mac", "#txtDescViaSoliISSCT_Mac", "#txtMznSoliISSCT_Mac");
                        });
            });

    cargaDataAutoComp(getListaZonalesISSCT_Mac(), "#txtIdCorrZonalISSCT_Mac", "#txtDescZonalISSCT_Mac", "#btnBuscarOficioISSCT_Mac");

    verificarCambiosAC("#txtIdProvinciaReprISSCT_Mac", ["#txtDescProvinciaReprISSCT_Mac", "#txtIdDistritoReprISSCT_Mac", "#txtDescDistritoReprISSCT_Mac", ".clPDDepReprISSCT_Mac", "#txtDirReprISSCT_Mac"]);
    verificarCambiosAC("#txtIdDistritoReprISSCT_Mac", ["#txtDescDistritoReprISSCT_Mac", ".clPDDepReprISSCT_Mac", "#txtDirReprISSCT_Mac"]);
    verificarCambiosAC("#txtNumZonaReprISSCT_Mac", ["#txtTipoZonaReprISSCT_Mac", "#txtDescZonaReprISSCT_Mac", "#txtDirReprISSCT_Mac"]);
    verificarCambiosAC("#txtNumViaReprISSCT_Mac", ["#txtTipoViaReprISSCT_Mac", "#txtDescViaReprISSCT_Mac", "#txtDirReprISSCT_Mac"]);
    verificarCambiosAC("#txtMznReprISSCT_Mac", ["#txtDirReprISSCT_Mac"]);
    verificarCambiosAC("#txtLoteReprISSCT_Mac", ["#txtDirReprISSCT_Mac"]);
    verificarCambiosAC("#txtNumeroReprISSCT_Mac", ["#txtDirReprISSCT_Mac"]);
    cargaDataAutoComp(getProvinciasISSCT_Mac(), "#txtIdProvinciaReprISSCT_Mac", "#txtDescProvinciaReprISSCT_Mac", "#txtIdDistritoReprISSCT_Mac",
            function(idProvincia) {
                obtenerDistritos(idProvincia, "0", "#txtIdDistritoReprISSCT_Mac", "#txtDescDistritoReprISSCT_Mac", "#txtNumZonaReprISSCT_Mac",
                        function(idDistrito) {
                            $(".clPDDepReprISSCT_Mac").attr("disabled", false);
                            obtenerZonas(idProvincia, idDistrito, "#txtNumZonaReprISSCT_Mac", "#txtTipoZonaReprISSCT_Mac", "#txtDescZonaReprISSCT_Mac", "#txtNumViaReprISSCT_Mac");
                            obtenerVias(idProvincia, idDistrito, "#txtNumViaReprISSCT_Mac", "#txtTipoViaReprISSCT_Mac", "#txtDescViaReprISSCT_Mac", "#txtMznReprISSCT_Mac");
                        });
            });
    cargaDataListAuto(getListaManzanasMunicipalesISSCT_Mac(), "#datalistManzanasMuniISSCT_Mac", "#txtMznSoliISSCT_Mac", "#txtLoteSoliISSCT_Mac", "8054");
    cargaDataListAuto(getListaManzanasMunicipalesISSCT_Mac(), "#datalistManzanasMuniISSCT_Mac", "#txtMznReprISSCT_Mac", "#txtLoteReprISSCT_Mac", "8054");

    crearDialogMensajeConfirmacion("#dialog-GuardarISSCT_Mac", null,
            function() {
                guardarSolicitudServicioISSCT_Mac();
            },
            null, '\u00BFDESEA GUARDAR LA SOLICITUD DE SERVICIO?');
    crearDialogMensajeConfirmacion("#dialog-GuardarORISSCT_Mac", null,
            function() {
                guardarSolicitudServicioOficoRptaISSCT_Mac();
            },
            null, '\u00BFCONFIRMA QUE SE HA CELEBRADO EL NUEVO CONTRATO ENTRE LA EMPRESA Y EL SOLICITANTE?');

    crearTablaDA_ISSCT_Mac(fecha);
}

function asignarEventosISSCT_Mac() {
    saltoSiguiente("#txtNumInscripcionISSCT_Mac", "#btnBuscarSuministroISSCT_Mac", 'num');
    saltoSiguiente("#txtNumOficioISSCT_Mac", "#txtIdCorrZonalISSCT_Mac");

    saltoSiguiente("#txtNombresSoliISSCT_Mac", "#txtApePatSoliISSCT_Mac", 'car');
    saltoSiguiente("#txtApePatSoliISSCT_Mac", "#txtApeMatSoliISSCT_Mac", 'car');
    saltoSiguiente("#txtApeMatSoliISSCT_Mac", "#txtTelCellSoliISSCT_Mac", 'car');
    saltoSiguiente("#txtRazSocialSoliISSCT_Mac", "#txtTelCellSoliISSCT_Mac", 'car');
    saltoSiguiente("#txtTelCellSoliISSCT_Mac", "#txtTelFijoSoliISSCT_Mac", 'car');
    saltoSiguiente("#txtTelFijoSoliISSCT_Mac", "#txtIdProvinciaSoliISSCT_Mac", 'car');
    saltoSiguiente("#txtMznSoliISSCT_Mac", "#txtLoteSoliISSCT_Mac", 'car');
    saltoSiguiente("#txtLoteSoliISSCT_Mac", "#txtNumeroSoliISSCT_Mac", 'car',null,function(){
        var texto = $('#txtLoteSoliISSCT_Mac').val();
        if (texto.length == 1) {
            if (!isNaN(texto)) {
                if (texto > 0)
                    $('#txtLoteSoliISSCT_Mac').val('0' + texto);
                else
                    $('#txtLoteSoliISSCT_Mac').val('');
            }
        }
    });
    saltoSiguiente("#txtNumeroSoliISSCT_Mac", "#txtRefDirSoliISSCT_Mac", 'num');
    saltoSiguiente("#txtRefDirSoliISSCT_Mac", "#btnAceptarDirSoliISSCT_Mac", 'car');
    saltoSiguiente("#txtNombresReprISSCT_Mac", "#txtApePatReprISSCT_Mac", 'car');
    saltoSiguiente("#txtApePatReprISSCT_Mac", "#txtApeMatReprISSCT_Mac", 'car');
    saltoSiguiente("#txtApeMatReprISSCT_Mac", "#txtTelCellReprISSCT_Mac", 'car');
    saltoSiguiente("#txtTelCellReprISSCT_Mac", "#txtTelFijoReprISSCT_Mac", 'car');
    saltoSiguiente("#txtTelFijoReprISSCT_Mac", "#txtIdProvinciaReprISSCT_Mac", 'car');
    saltoSiguiente("#txtMznReprISSCT_Mac", "#txtLoteReprISSCT_Mac", 'car');
    saltoSiguiente("#txtLoteReprISSCT_Mac", "#txtNumeroReprISSCT_Mac", 'num');
    saltoSiguiente("#txtNumeroReprISSCT_Mac", "#txtRefDirReprISSCT_Mac", 'num');
    saltoSiguiente("#txtRefDirReprISSCT_Mac", "#btnAceptarDirReprISSCT_Mac", 'car');

    buscaEscogeSuministro({
        input: "#txtNumInscripcionISSCT_Mac",
        btn: "#btnBuscarSuministroISSCT_Mac"
    });

    $("#btnDocAdjISSCT_Mac").click(function() {
        var docadj = getDocAdjObligatoriosFactISSCT_Mac();
        setObligatorioDA_Mac(tablaDA_ISSCT_Mac, false, null);
        setObligatorioDA_Mac(tablaDA_ISSCT_Mac, true, docadj);
    });

    $("#btnBuscarSuministroISSCT_Mac").click(function() {
        if ($("#txtNumInscripcionISSCT_Mac").val().length === 0 || !isNumeric($("#txtNumInscripcionISSCT_Mac").val())) {
            $("#txtNumInscripcionISSCT_Mac").focus();
            setMensaje("#mensajeISSCT_Mac", "SOLO N&Uacute;MEROS EN EL CAMPO N&Uacute;MERO DE INSCRIPCI&Oacute;N", 3);
            return;
        }
        buscarSuministroISSCT_Mac();
    });

    $("#rdoPredioFormalISSCT_Mac").click(function() {
        if (valch("#rdoPredioFormalISSCT_Mac") === true) {
            $("#rdoPredioFormalSiRPISSCT_Mac").show();
            $("#rdoPredioFormalNoRPISSCT_Mac").show();
            $("#lblPredioFormalISSCT_Mac").show();
            $("#lblPredioFormalSiRPISSCT_Mac").show();
            $("#lblPredioFormalNoRPISSCT_Mac").show();
            mdch("#rdoPredioFormalSiRPISSCT_Mac", false);
            mdch("#rdoPredioFormalNoRPISSCT_Mac", false);
        }
    });
    $("#rdoPredioInformalISSCT_Mac").click(function() {
        if (valch("#rdoPredioInformalISSCT_Mac") === true) {
            $("#rdoPredioFormalSiRPISSCT_Mac").hide();
            $("#rdoPredioFormalNoRPISSCT_Mac").hide();
            $("#lblPredioFormalISSCT_Mac").hide();
            $("#lblPredioFormalSiRPISSCT_Mac").hide();
            $("#lblPredioFormalNoRPISSCT_Mac").hide();
            mdch("#rdoPredioFormalSiRPISSCT_Mac", false);
            mdch("#rdoPredioFormalNoRPISSCT_Mac", false);
        }
    });

    $("#btnImpSolISSCT_Mac").click(function() {
        var numSolicitud = $("#txtHNumSolicitudISSCT_Mac").val();
        if (numSolicitud.length == 0) {
            $("#msjISSCT_Mac").html("<span class='lbinfo2'> NO HAY SOLICITUD POR IMPRIMIR</span>");
            return;
        }
        var tipo = 2;
        $.download('GenerarRep_Mac_Solitud_Servicios_Jasper.htm','filename=SolicitudServicio&tipo='+tipo+'&format=pdf&duplicado=false&nro_solicitud=' + numSolicitud,"btnImpSolISSCT_Mac","msjISSCT_Mac", "GENERANDO SOLICITUD","SOLICITUD GENERADA CORRECTAMENTE","OCURRIO UN ERROR EL GENERAR RECIBO");
//        $.downloadReporte("solicitudAccesoServicios.htm", {
//            numSolicitud: numSolicitud,
//            tipo: 2,
//            duplicado: false
//        });
    });

    $("#chkUInidadInmoliariaSoliISSCT_Mac").click(function() {
        var inm = valch("#chkUInidadInmoliariaSoliISSCT_Mac");
        var tipoSol = valch("#chkTipoSoliISSCT_Mac");

        if (inm === true) {
            if (tipoSol == false) {
                $("#chkTipoSoliISSCT_Mac").click();
                adco("#chkTipoSoliISSCT_Mac", false);
            }
        } else {
            if (tipoSol == true) {
                adco("#chkTipoSoliISSCT_Mac", true);
                $("#chkTipoSoliISSCT_Mac").click();
            }
        }

        if (inm === true) {
            $("#tdJPISSCT_Mac").show();

        } else {
            $("#tdJPISSCT_Mac").hide();
            mdch("#rdoJuntaPropSiISSCT_Mac", false);
            mdch("#rdoJuntaPropNoISSCT_Mac", false);
        }
    });

    $("#btnBuscarOficioISSCT_Mac").click(function() {
        var NumOficio = $("#txtNumOficioISSCT_Mac").val();
        var oficio_numero = Number(NumOficio.split("-")[0]);
        var oficio_annio = Number(NumOficio.split("-")[1]);
        if (!isNaN(oficio_numero) && !isNaN(oficio_annio) && oficio_numero > 0 && oficio_annio > 0) {
            if ($.trim($("#txtIdCorrZonalISSCT_Mac").val()).length == 0) {
                setMensaje("#mensajeISSCT_Mac", "FALTA SELECCIONAR ZONAL", 3);
                $("#txtIdCorrZonalISSCT_Mac").focus();
            } else
                buscarOficioISSCT_Mac();
        } else {
            setMensaje("#mensajeISSCT_Mac", "N&Uacute;MERO DE OFICIO INCORRECTO", 3);
            $("#txtNumOficioISSCT_Mac").focus();
        }
    });

    $("#btnNuevoISSCT_Mac").click(function() {
        cargaDinamicoComercial($("#idFlujoISSCT_Mac").val(), "recargar", "#divpadreISSCT_Mac", {});
    });

    $("#btnSalirISSCT_Mac").click(function() {
        cerrarPestania();
    });

    $("#chkTipoSoliISSCT_Mac").change(function() {
        var b = valch("#chkTipoSoliISSCT_Mac");
        if (b === true) {
            $("#tabsISSCT_Mac").tabs({
                disabled: false
            });
        } else {
            $("#tabsISSCT_Mac").tabs({
                disabled: [2]
            });
        }
    });



    $("#btnAceptarISSCT_Mac").click(function() {
        var tipoDoc2 = $("#txtDocumentoSoli2ISSCT_Mac").val();
        var evaluar = "";
        if (tipoDoc2.length > 0) {
            var existeRepresentante = ($("#txtHTipoDocSoli2ISSCT_Mac").val() == "2");
            if (existeRepresentante) {
                evaluar = evaluarRepresentanteISSCT_Mac();
            }
            if (evaluar.length !== 0) {
                setMensaje("#mensajeISSCT_Mac", evaluar, 3);
                return;
            } else {
                setMensaje("#mensajeISSCT_Mac", "", 0);
                $("#dialog-GuardarORISSCT_Mac").dialog('open');
            }
        } else {
            evaluar = evaluarPaginaISSCT_Mac();
            if (evaluar.length !== 0) {
                setMensaje("#mensajeISSCT_Mac", evaluar, 3);
                return;
            } else {
                setMensaje("#mensajeISSCT_Mac", "", 0);
                $("#dialog-GuardarISSCT_Mac").dialog('open');
            }
        }
    });

    $("#btnAceptarDirSoliISSCT_Mac").click(function() {
        var comp = [{
                id: "#txtIdProvinciaSoliISSCT_Mac",
                descripcion: "PROVINCIA"
            }, {
                id: "#txtIdDistritoSoliISSCT_Mac",
                descripcion: "DISTRITO"
            }, {
                id: "#txtNumZonaSoliISSCT_Mac",
                descripcion: "ZONA"
            }, {
                id: "#txtNumViaSoliISSCT_Mac",
                descripcion: "V&Iacute;A"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeISSCT_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN SOLICITANTE: " + mensaje + "</span>");
        }
        else
        {
            var rptaDir = evaluaDireccion($("#txtTipoZonaSoliISSCT_Mac").val(), $("#txtDescZonaSoliISSCT_Mac").val(), $("#txtTipoViaSoliISSCT_Mac").val(),
                    $("#txtDescViaSoliISSCT_Mac").val(), $("#txtMznSoliISSCT_Mac").val(), $("#txtLoteSoliISSCT_Mac").val(), $("#txtNumeroSoliISSCT_Mac").val());
            if (rptaDir.error != null) {
                $("#mensajeISSCT_Mac").html("<span class='lbFracaso'>EN SOLICITANTE,  " + rptaDir.error + "</span>");
                $("#txtDirSoliISSCT_Mac").val("");
                gotoHead();
            }
            else {
                if (rptaDir.dir != null) {
                    $("#mensajeISS_Mac").html("");
                    $("#txtDirSoliISSCT_Mac").val(rptaDir.dir);
                    $("#chkUInidadInmoliariaSoliISSCT_Mac").focus();
                }
            }
        }
    });

    $("#btnAceptarDirReprISSCT_Mac").click(function() {
        var comp = [{
                id: "#txtIdProvinciaReprISSCT_Mac",
                descripcion: "PROVINCIA"
            }, {
                id: "#txtIdDistritoReprISSCT_Mac",
                descripcion: "DISTRITO"
            }, {
                id: "#txtNumZonaReprISSCT_Mac",
                descripcion: "ZONA"
            }, {
                id: "#txtNumViaReprISSCT_Mac",
                descripcion: "V&Iacute;A"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeISSCT_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN REPRESENTANTE: " + mensaje + "</span>");
        }
        else {
            var rptaDir = evaluaDireccion($("#txtTipoZonaReprISSCT_Mac").val(), $("#txtDescZonaReprISSCT_Mac").val(), $("#txtTipoViaReprISSCT_Mac").val(),
                    $("#txtDescViaReprISSCT_Mac").val(), $("#txtMznReprISSCT_Mac").val(), $("#txtLoteReprISSCT_Mac").val(), $("#txtNumeroReprISSCT_Mac").val());
            if (rptaDir.error != null) {
                $("#mensajeISSCT_Mac").html("<span class='lbFracaso'>EN REPRESENTANTE,  " + rptaDir.error + "</span>");
                $("#txtDirReprISSCT_Mac").val("");
                gotoHead();
            }
            else {
                if (rptaDir.dir != null) {
                    $("#mensajeISS_Mac").html("");
                    $("#txtDirReprISSCT_Mac").val(rptaDir.dir);
                }
            }
        }
    });


    cargaDatosCliente(getListaTipoDocISSCT_Mac(), "#txtIdTipoDocSoliISSCT_Mac", "#txtDescTipoDocSoliISSCT_Mac", "#txtDocSoliISSCT_Mac", "#btnBuscarClienteSoliISSCT_Mac", "#mensajeISSCT_Mac", ".clDocCliSoliISSCT", ".clDatCliSoliISSCT",
            function() {
                $("#btnAceptarDirSoliISSCT_Mac").button("option", "disabled", true);
                $("#txtIdDistritoSoliISSCT_Mac").autocomplete("destroy");
                $("#txtEstablecimientoSoliISSCT_Mac").attr("disabled", true);
            },
            function(cliente, tipoDoc) {
                var dir = cliente.to_ClienteDireccion;
                $("#txtTelCellSoliISSCT_Mac").val(cliente.celularCliente);
                $("#txtTelFijoSoliISSCT_Mac").val(cliente.telefonoCliente);
                $("#txtIdProvinciaSoliISSCT_Mac").val(dir.idProvincia);
                $("#txtDescProvinciaSoliISSCT_Mac").val(dir.descProvincia);
                $("#txtIdDistritoSoliISSCT_Mac").val(dir.idDistrito);
                $("#txtDescDistritoSoliISSCT_Mac").val(dir.descDistrito);
                $("#txtNumZonaSoliISSCT_Mac").val(dir.numZona);
                $("#txtTipoZonaSoliISSCT_Mac").val(dir.tipoZona);
                $("#txtDescZonaSoliISSCT_Mac").val(dir.descZona);
                $("#txtNumViaSoliISSCT_Mac").val(dir.numVia);
                $("#txtTipoViaSoliISSCT_Mac").val(dir.tipoVia);
                $("#txtDescViaSoliISSCT_Mac").val(dir.descVia);
                $("#txtMznSoliISSCT_Mac").val(dir.manzana);
                $("#txtLoteSoliISSCT_Mac").val(dir.lote == "0" ? "" : dir.lote);
                $("#txtNumeroSoliISSCT_Mac").val(dir.numero == "0" ? "" : dir.numero);
                $("#txtRefDirSoliISSCT_Mac").val(dir.referencia);
                $("#txtDirSoliISSCT_Mac").val(dir.direccionCompleta);
                if (tipoDoc == 2) {
                    $("#txtRazSocialSoliISSCT_Mac").val(cliente.nombreCliente);
                    $("#txtEstablecimientoSoliISSCT_Mac").removeAttr("disabled");
                    $("#txtEstablecimientoSoliISSCT_Mac").removeAttr("readonly");
                    saltoSiguiente("#txtEstablecimientoSoliISSCT_Mac", "#chkUInidadInmoliariaSoliISSCT_Mac");
                    $("#txtEstablecimientoSoliISSCT_Mac").focus();
                }
                else {
                    $("#txtNombresSoliISSCT_Mac").val(cliente.nombreCliente);
                    $("#txtApePatSoliISSCT_Mac").val(cliente.apellidoPaterno);
                    $("#txtApeMatSoliISSCT_Mac").val(cliente.apellidoMaterno);
                    $("#chkUInidadInmoliariaSoliISSCT_Mac").focus();
                }
            },
            function(tipoDoc) {
                $("#btnAceptarDirSoliISSCT_Mac").button("option", "disabled", false);
                var estado = tipoDoc == 2;
                $("#txtNombresSoliISSCT_Mac").attr("disabled", estado);
                $("#txtApePatSoliISSCT_Mac").attr("disabled", estado);
                $("#txtApeMatSoliISSCT_Mac").attr("disabled", estado);
                $("#txtRazSocialSoliISSCT_Mac").attr("disabled", !estado);
                $("#txtEstablecimientoSoliISSCT_Mac").attr("disabled", true);
                if (estado) {
                    saltoSiguiente("#txtEstablecimientoSoliISSCT_Mac", "#txtTelCellSoliISSCT_Mac");
                    $("#txtRazSocialSoliISSCT_Mac").focus();
                } else {
                    $("#txtNombresSoliISSCT_Mac").focus();
                }
            }, ".trPersonaSoliISSCT_Mac", ".trInstitucionSoliISSCT_Mac");

    var arrListaTipoDocRepr = getListaTipoDocISSCT_Mac();
    arrListaTipoDocRepr.splice(1, 1);

    cargaDatosCliente(arrListaTipoDocRepr, "#txtIdTipoDocReprISSCT_Mac", "#txtDescTipoDocReprISSCT_Mac", "#txtDocReprISSCT_Mac", "#btnBuscarClienteReprISSCT_Mac", "#mensajeISSCT_Mac", ".clDocCliReprISSCT", ".clDatCliReprISSCT",
            function() {
                $("#btnAceptarDirReprISSCT_Mac").button("option", "disabled", true);
                estilizaBoton("#btnAceptarDirReprISSCT_Mac", 14);
                $("#chkMismaProvDistReprISSCT_Mac").attr("checked", false);
                $("#txtIdDistritoReprISSCT_Mac").autocomplete("destroy");
            },
            function(cliente, tipoDoc) {
                var dir = cliente.to_ClienteDireccion;
                $("#txtTelCellReprISSCT_Mac").val(cliente.celularCliente);
                $("#txtTelFijoReprISSCT_Mac").val(cliente.telefonoCliente);
                $("#txtIdProvinciaReprISSCT_Mac").val(dir.idProvincia);
                $("#txtDescProvinciaReprISSCT_Mac").val(dir.descProvincia);
                $("#txtIdDistritoReprISSCT_Mac").val(dir.idDistrito);
                $("#txtDescDistritoReprISSCT_Mac").val(dir.descDistrito);
                $("#txtNumZonaReprISSCT_Mac").val(dir.numZona);
                $("#txtTipoZonaReprISSCT_Mac").val(dir.tipoZona);
                $("#txtDescZonaReprISSCT_Mac").val(dir.descZona);
                $("#txtNumViaReprISSCT_Mac").val(dir.numVia);
                $("#txtTipoViaReprISSCT_Mac").val(dir.tipoVia);
                $("#txtDescViaReprISSCT_Mac").val(dir.descVia);
                $("#txtMznReprISSCT_Mac").val(dir.manzana);
                $("#txtLoteReprISSCT_Mac").val(dir.lote == "0" ? "" : dir.lote);
                $("#txtNumeroReprISSCT_Mac").val(dir.numero == "0" ? "" : dir.numero);
                $("#txtRefDirReprISSCT_Mac").val(dir.referencia);
                $("#txtDirReprISSCT_Mac").val(dir.direccionCompleta);
                if (tipoDoc == 2) {
                    $("#txtRazSocialReprISSCT_Mac").val(cliente.nombreCliente);
                } else {
                    $("#txtNombresReprISSCT_Mac").val(cliente.nombreCliente);
                    $("#txtApePatReprISSCT_Mac").val(cliente.apellidoPaterno);
                    $("#txtApeMatReprISSCT_Mac").val(cliente.apellidoMaterno);
                }
            },
            function(tipoDoc) {
                $("#btnAceptarDirReprISSCT_Mac").button("option", "disabled", false);
                var estado = tipoDoc == 2;
                $("#txtNombresReprISSCT_Mac").attr("disabled", estado);
                $("#txtApePatReprISSCT_Mac").attr("disabled", estado);
                $("#txtApeMatReprISSCT_Mac").attr("disabled", estado);
                $("#txtRazSocialReprISSCT_Mac").attr("disabled", !estado);
                if (estado) {
                    $("#txtRazSocialReprISSCT_Mac").focus();
                } else {
                    $("#txtNombresReprISSCT_Mac").focus();
                }
            }
    );
    
    $("#txtRazSocialSoliISSCT_Mac").keyup(function(){
        $("#txtEstablecimientoSoliISSCT_Mac").val($("#txtRazSocialSoliISSCT_Mac").val());
    });
    
    limitarCajaTexto("#txtObsISSCT_Mac", 100);
    limitarCajaTexto("#txtRefDirSoliISSCT_Mac", 100);
    limitarCajaTexto("#txtRefDirReprISSCT_Mac", 100);

    depCompDir("#txtDirSoliISSCT_Mac", [".clDirSoliISSCT_Cat"]);
    depCompDir("#txtDirReprISSCT_Mac", [".clDirReprISSCT_Cat"]);
}

function getDocAdjObligatoriosFactISSCT_Mac() {
    var docadj = [];
    var tipoDocSol = $("#txtIdTipoDocSoliISSCT_Mac").val();
    var unidadInmobiliaria = valch("#chkUInidadInmoliariaSoliISSCT_Mac");
    var representante = valch("#chkTipoSoliISSCT_Mac");
    var juntaPropietariosSi = valch("#rdoJuntaPropSiISSCT_Mac");
    var juntaPropietariosNo = valch("#rdoJuntaPropNoISSCT_Mac");
    var predioFormal = valch("#rdoPredioFormalISSCT_Mac");
    var predioSiInscrito = valch("#rdoPredioFormalSiRPISSCT_Mac");
    var predioNoInscrito = valch("#rdoPredioFormalNoRPISSCT_Mac");
    var predioInformal = valch("#rdoPredioInformalISSCT_Mac");

    var dni = "1";
    var ruc = "2";
    switch (tipoDocSol) {
        case dni:
            if (unidadInmobiliaria == false) {
                docadj.push(DA_Mac.DNI);
                if (representante === true) {
                    docadj.push(DA_Mac.PODER_FIRMA_LEGAL);
                }
            } else {
                docadj.push(DA_Mac.DNI);
                if (juntaPropietariosSi === true) {
                    docadj.push(DA_Mac.PART_REG_PRESID_JP);
                } else if (juntaPropietariosNo === true) {
                    docadj.push(DA_Mac.ACTA_ELECC_REPR_50);
                }
            }
            break;
        case ruc:
            if (unidadInmobiliaria == false) {
                docadj.push(DA_Mac.CERT_VIGEN_RP);
            } else {
                docadj.push(DA_Mac.CERT_VIGEN_RP);
                if (juntaPropietariosSi === true) {
                    docadj.push(DA_Mac.PART_REG_PRESID_JP);
                } else if (juntaPropietariosNo === true) {
                    docadj.push(DA_Mac.ACTA_ELECC_REPR_50);
                }
            }
            break;
    }

    if (predioFormal === true) {
        if (predioSiInscrito === true) {
            docadj.push(DA_Mac.PART_REG_INSC_PROPD);
        } else if (predioNoInscrito === true) {
            docadj.push(DA_Mac.CERT_BUSQ_CATAST_RP);
            docadj.push(DA_Mac.COP_ESC_PUB_CONT_CV);
        }
    } else if (predioInformal === true) {
        docadj.push(DA_Mac.COP_CERT_CONS_MUNIC);
    }

    docadj.push(DA_Mac.SOLICITUD_A_EPS);

    return docadj;
}


function evaluarPaginaISSCT_Mac() {

    //EN SOLICITANTE

    var compSoli = [];
    compSoli.push({
        id: "#txtDocSoliISSCT_Mac",
        descripcion: "NUM_DOC"
    });
    if ($("#txtIdTipoDocSoliISSCT_Mac").val() != "2") {
        compSoli.push({
            id: "#txtNombresSoliISSCT_Mac",
            descripcion: "NOMBRES"
        }, {
            id: "#txtApePatSoliISSCT_Mac",
            descripcion: "APELLIDO_PATERNO"
        }, {
            id: "#txtApeMatSoliISSCT_Mac",
            descripcion: "APELLIDO_MATERNO"
        });
    } else {
        compSoli.push({
            id: "#txtRazSocialSoliISSCT_Mac",
            descripcion: "RAZON_SOCIAL"
        });
        if ($("#txtEstablecimientoSoliISSCT_Mac").is(":disabled") !== true) {
            compSoli.push({
                id: "#txtEstablecimientoSoliISSCT_Mac",
                descripcion: "ESTABLECIMIENTO"
            });
        }
    }
    compSoli.push({
        id: "#txtDirSoliISSCT_Mac",
        descripcion: "DIRECCI&Oacute;N"
    });

    if ($.trim(evaluarCamposVacios([{
            id: "#txtDirSoliISSCT_Mac",
            descripcion: "DIRECCION"
        }])).length !== 0) {
        $("#tabsISSCT_Mac").tabs("option", "selected", 1);
        return "CAMPOS FALTANTES EN SOLICITANTE: DIRECCI&Oacute;N, LLENE LOS CAMPOS NECESARIOS Y ACEPTE DIRECCI&Oacute;N";
    }

    var isUnidadInmo = valch("#chkUInidadInmoliariaSoliISSCT_Mac");
    if (isUnidadInmo === true) {
        var siJunta = valch("#rdoJuntaPropSiISSCT_Mac");
        var noJunta = valch("#rdoJuntaPropNoISSCT_Mac");
        if (siJunta === false && noJunta === false) {
            return "SOLICITANTE: ESPECIFICAR SI EXISTE JUNTA DE PROPIETARIOS DE LA UNIDAD INMOBILIARIA";
        }
    }

    var mensajeSoli = evaluarCamposVacios(compSoli);
    if ($.trim(mensajeSoli).length !== 0) {
        $("#tabsISSCT_Mac").tabs("option", "selected", 1);
        return "CAMPOS FALTANTES EN SOLICITANTE: " + mensajeSoli;
    }

    if ($("#txtIdTipoDocSoliISSCT_Mac").val() == "2") {
        if (!$("#chkTipoSoliISSCT_Mac").is(":checked")) {
            $("#tabsISSCT_Mac").tabs("option", "selected", 1);
            return "SOLICITANTE: EL SOLICITANTE NO ES PERSONA NATURAL, NECESITA INGRESAR EL REPRESENTANTE";
        }
    }

    if ($("#chkTipoSoliISSCT_Mac").is(":checked")) {
        var compRepr = datosRepresentanteISSCT_Mac();
        var mensajeRepr = evaluarCamposVacios(compRepr);
        if ($.trim(mensajeRepr).length !== 0) {
            $("#tabsISSCT_Mac").tabs("option", "selected", 2);
            return "CAMPOS FALTANTES EN REPRESENTANTE: " + mensajeRepr;
        }
        if ($.trim(evaluarCamposVacios([{
                id: "#txtDirReprISSCT_Mac",
                descripcion: "DIRECCION"
            }])).length !== 0) {
            $("#tabsISSCT_Mac").tabs("option", "selected", 2);
            return "CAMPOS FALTANTES EN REPRESENTANTE: DIRECCI&Oacute;N, LLENE LOS CAMPOS NECESARIOS Y ACEPTE DIRECCI&Oacute;N";
        }
    }
    // en predio

    var predioFormal = valch("#rdoPredioFormalISSCT_Mac");
    var predioInformal = valch("#rdoPredioInformalISSCT_Mac");
    if (predioFormal === false && predioInformal === false) {
        $("#tabsISSCT_Mac").tabs("option", "selected", 3);
        return "CAMPOS FALTANTES EN PREDIO: SELECCIONAR SI EL PREDIO ES FORMAL O INFORMAL";
    }
    if (predioFormal === true) {
        var predioSiInscrito = valch("#rdoPredioFormalSiRPISSCT_Mac");
        var predioNoInscrito = valch("#rdoPredioFormalNoRPISSCT_Mac");
        if (predioSiInscrito === false && predioNoInscrito === false) {
            $("#tabsISSCT_Mac").tabs("option", "selected", 3);
            return "SI EL PREDIO ES FORMAL DEBE SELECCIONAR SI SE ENCUENTRA INSCRITO EN REGISTROS P&Uacute;BLICOS";
        }
    }

    //EN DOCUMENTOS ADJUNTOS
    var docsObligatorios = getDocAdjObligatoriosFactISSCT_Mac();
    var ot = estanDAObligatoriosEnTablaDA_Mac(tablaDA_ISSCT_Mac, docsObligatorios);
    var docsFaltante = getSelDocAdjFaltantesSSCT_Mac(tablaDA_ISSCT_Mac, docsObligatorios);
    if (docsFaltante.length > 0) {
        $("#btnDocAdjISSCT_Mac").click();
        $("#tabsISSCT_Mac").tabs("option", "selected", 5);
        return "REVISE LOS DATOS ADJUNTOS, FALTA RECEPCIONAR " + docsFaltante.length + " DOCUMENTOS OBLIGATORIOS";
    }

    return "";
}

function evaluarRepresentanteISSCT_Mac() {
    var compRepr = datosRepresentanteISSCT_Mac();
    var mensajeRepr = evaluarCamposVacios(compRepr);
    if ($.trim(mensajeRepr).length !== 0) {
        $("#tabsISSCT_Mac").tabs("option", "selected", 2);
        return "CAMPOS FALTANTES EN REPRESENTANTE: " + mensajeRepr;
    }
    if ($.trim(evaluarCamposVacios([{
            id: "#txtDirReprISSCT_Mac",
            descripcion: "DIRECCION"
        }])).length !== 0) {
        return "CAMPOS FALTANTES EN REPRESENTANTE: DIRECCI&Oacute;N, LLENE LOS CAMPOS NECESARIOS Y ACEPTE DIRECCI&Oacute;N";
    }
    return "";
}

function datosRepresentanteISSCT_Mac() {
    //EN REPRESENTANTE        
    var compRepr = [
        {
            id: "#txtIdTipoDocReprISSCT_Mac",
            descripcion: "TIPO_DOCUMENTO"
        },
        {
            id: "#txtDocReprISSCT_Mac",
            descripcion: "NUM_DOC"
        },
        {
            id: "#txtNombresReprISSCT_Mac",
            descripcion: "NOMBRES"
        },
        {
            id: "#txtApePatReprISSCT_Mac",
            descripcion: "APELLIDO_PATERNO"
        },
        {
            id: "#txtApeMatReprISSCT_Mac",
            descripcion: "APELLIDO_MATERNO"
        },
        {
            id: "#txtDirReprISSCT_Mac",
            descripcion: "DIRECCI&Oacute;N"
        }
    ];
}

function iniciarVistaISSCT_Mac() {
    $("#rdoPredioFormalSiRPISSCT_Mac").hide();
    $("#rdoPredioFormalNoRPISSCT_Mac").hide();
    $("#lblPredioFormalISSCT_Mac").hide();
    $("#lblPredioFormalSiRPISSCT_Mac").hide();
    $("#lblPredioFormalNoRPISSCT_Mac").hide();
    $("#tdJPISSCT_Mac").hide();
    mdch("#rdoPredioFormalSiRPISSCT_Mac", false);
    mdch("#rdoPredioFormalNoRPISSCT_Mac", false);
    mdch("#chkUInidadInmoliariaSoliISSCT_Mac", false);
    $("#txtNumInscripcionISSCT_Mac").focus();
}

function buscarSuministroISSCT_Mac() {
    var exito = false;
    ajaxGeneral("buscarInfoSuministro.htm", {
        numInscripcion: $("#txtNumInscripcionISSCT_Mac").val()
    },
    function() {
        adcoui("#btnBuscarSuministroISSCT_Mac", false);
        adcoui("#btnBuscarOficioISSCT_Mac", false);
        setMensaje("#mensajeISSCT_Mac", "BUSCANDO SUMINISTRO...", 1);
        $("#txtDocumentoSoli2ISSCT_Mac").val("");
    },
            function(datare) {
                ejecutarSuccessDefault(datare,
                        function(mensaje, datar) {
                            var datat = JSON.parse(datar);
                            $("#txtNombreISSCT_Mac").val(datat.descTipoDocumentoT + "-" + datat.numeroDocumento + " " + datat.nombreCliente);
                            $("#txtDirISSCT_Mac").val(decodificaHtml(datat.direccionPredio));                            
                            $("#txtDirPredISSCT_Mac").val(decodificaHtml(datat.direccionPredio));
                            $("#txtCodCatISSCT_Mac").val(datat.codCatastral);
                            $("#txtNumInscripISSCT_Mac").val(datat.numInscripcion);
                            $("#txtHIdProvinciaISSCT_Mac").val(datat.provincia);
                            $("#txtHIdDistritoISSCT_Mac").val(datat.distrito);
                            llenarCamposDireccionPredioISSCT_Mac(datat.toDireccionPredio);
                            setMensaje("#mensajeISSCT_Mac", mensaje, 0);
                            adcoui("#btnAceptarISSCT_Mac", true);
                            $("#tabsISSCT_Mac").tabs({
                                disabled: [2]
                            });
                            $("#tabsISSCT_Mac").tabs("option", "selected", 0);
                            exito = true;
                        },
                        function(mensaje) {
                            setMensaje("#mensajeISSCT_Mac", mensaje, 0);
                        },
                        function(mensaje) {
                            setMensaje("#mensajeISSCT_Mac", mensaje, 0);
                        });
            },
            function(a, b, errorThrow) {
                setMensaje("#mensajeISSCT_Mac", errorThrow, 0);
            },
            function() {
                adcoui("#btnBuscarSuministroISSCT_Mac", !exito);
                adcoui("#btnBuscarOficioISSCT_Mac", !exito);
                $("#txtNumInscripcionISSCT_Mac").attr("disabled", exito);
                $("#txtNumOficioISSCT_Mac").attr("disabled", exito);
                $("#txtIdCorrZonalISSCT_Mac").attr("disabled", exito);
                $("#txtNumInscripcionISSCT_Mac").focus();
            }
    );
}

function buscarOficioISSCT_Mac() {
    var exito = false;
    var NumOficio = $("#txtNumOficioISSCT_Mac").val();
    ajaxGeneral("buscarInfoOficioRptaCambioTitular.htm", {
        oficio_numero: Number(NumOficio.split("-")[0]),
        oficio_anio: Number(NumOficio.split("-")[1]),
        idCorrZonal: $("#txtIdCorrZonalISSCT_Mac").val()
    },
    function() {
        adcoui("#btnBuscarSuministroISSCT_Mac", false);
        adcoui("#btnBuscarOficioISSCT_Mac", false);
        setMensaje("#mensajeISSCT_Mac", "BUSCANDO SUMINISTRO...", 1);
        $("#txtDocumentoSoli2ISSCT_Mac").val("");
    },
            function(datare) {
                ejecutarSuccessDefault(datare,
                        function(mensaje, datar) {
                            var datat = JSON.parse(datar);
                            $("#tabsSoliISSCT_Mac").html($("#tabsHSoliISSCT_Mac").html());
                            $("#txtNombreISSCT_Mac").val(datat.nombreCliente);
                            $("#txtDirISSCT_Mac").val(decodificaHtml(datat.direccionPredio));
                            $("#txtDirPredISSCT_Mac").val(decodificaHtml(datat.direccionPredio));
                            $("#txtCodCatISSCT_Mac").val(datat.codigoCatastral);
                            $("#txtNumInscripISSCT_Mac").val(datat.numInscripcion);
                            $("#txtDocumentoSoli2ISSCT_Mac").val(datat.tipoDocumentoSolicitante + " - " + datat.documentoSolicitante);
                            $("#txtHTipoDocSoli2ISSCT_Mac").val(datat.idTipoDocumentoSolicitante);
                            $("#txtNombreSoli2ISSCT_Mac").val(datat.nombreSolicitante);
                            $("#txtEstablemientoSoli2ISSCT_Mac").val(datat.establecimiento);
                            $("#txtHNumOficioISSCT_Mac").val(datat.oficioNumero);
                            if ($.trim(datat.establecimiento).length === 0) {
                                $("#trHEstSoli2ISSCT_Mac").hide();
                            }
                            $("#txtDirSoli2ISSCT_Mac").val(decodificaHtml(datat.direccionSolicitante));
                            if (datat.idTipoDocumentoSolicitante == "2") {
                                $("#tabsISSCT_Mac").tabs({
                                    disabled: [5]
                                });
                            } else {
                                $("#tabsISSCT_Mac").tabs({
                                    disabled: [2, 3, 5]
                                });
                            }
                            setMensaje("#mensajeISSCT_Mac", mensaje, 0);
                            adcoui("#btnAceptarISSCT_Mac", true);

                            $("#tabsISSCT_Mac").tabs("option", "selected", 0);
                            exito = true;
                        },
                        function(mensaje) {
                            setMensaje("#mensajeISSCT_Mac", mensaje, 0);
                        },
                        function(mensaje) {
                            setMensaje("#mensajeISSCT_Mac", mensaje, 0);
                        });
            },
            function(a, b, errorThrow) {
                setMensaje("#mensajeISSCT_Mac", errorThrow, 0);
            },
            function() {
                adcoui("#btnBuscarSuministroISSCT_Mac", !exito);
                adcoui("#btnBuscarOficioISSCT_Mac", !exito);
                $("#txtNumInscripcionISSCT_Mac").attr("disabled", exito);
                $("#txtNumOficioISSCT_Mac").attr("disabled", exito);
                $("#txtIdCorrZonalISSCT_Mac").attr("disabled", exito);
                $("#txtNumOficioISSCT_Mac").focus();
            }
    );
}

function getDataParaEnvioISSCT_Mac() {
    var data = {};
    var objDatSoli = getDataFromSoliISSCT_Mac();
    var objDatRepr = getDataFromReprISSCT_Mac();
    var objDatPred = getDataFromPredISSCT_Mac();
    var docsObligatorios = getDocAdjObligatoriosFactISSCT_Mac();
    var arrayDocumentos = getDataToSendSSCT_Mac(tablaDA_ISSCT_Mac, docsObligatorios);
    data.idProvincia = $("#txtHIdProvinciaISSCT_Mac").val();
    data.idDistrito = $("#txtHIdDistritoISSCT_Mac").val();
    data.observacion = $("#txtObsISSCT_Mac").val();
    data.numInscripcion = $("#txtNumInscripISSCT_Mac").val();
    data.areaDerivar = $("#txtIdAreaResISSCT_Mac").val();
    data.listaDocumentosAdjuntos = arrayDocumentos;
    data.documentosCompletos = getDocumentosCompletosISSCT_Mac(docsObligatorios);
    data.datosComplementariosSolicitante = objDatSoli;
    if ($("#chkTipoSoliISSCT_Mac").is(":checked")) {
        data.datosComplementariosRepresentante = objDatRepr;
    }
    data.datosComplementariosPredio = objDatPred;
    return data;
}

function getDocumentosCompletosISSCT_Mac(docsObligatorios) {
    var documentosCompletos = false;
    var docsFaltante = getSelDocAdjFaltantesSSCT_Mac(tablaDA_ISSCT_Mac, docsObligatorios);
    if (docsFaltante.length === 0) {
        documentosCompletos = true;
    }
    return documentosCompletos;
}

function guardarSolicitudServicioISSCT_Mac() {
    var data = getDataParaEnvioISSCT_Mac();
    var exito = false;
    ajaxGeneral("registrarSolicitudServicioCambioTitular.htm", {
        datos: JSON.stringify(data)
    }, function() {
        setMensaje("#mensajeISSCT_Mac", "GUARDANDO...", 1);
        adcoui("#btnAceptarISSCT_Mac", false);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    exito = true;
                    adcoui("#btnImpSolISSCT_Mac", true);
                    $("#txtHNumSolicitudISSCT_Mac").val(data);
                    setMensaje("#mensajeISSCT_Mac", mensaje, 0);
                }, function(mensaje) {
            setMensaje("#mensajeISSCT_Mac", mensaje, 0);
        }, function(mensaje) {
            setMensaje("#mensajeISSCT_Mac", mensaje, 0);
        });
    },
            function(a, b, errorThrow) {
                setMensaje("#mensajeISSCT_Mac", errorThrow, 0);
            },
            function() {
                adcoui("#btnAceptarISSCT_Mac", !exito);
            }
    );
}

function guardarSolicitudServicioOficoRptaISSCT_Mac() {
    var data = {};
    var objDatRepr = getDataFromReprISSCT_Mac();
    var NumOficio = $("#txtNumOficioISSCT_Mac").val();
    data.oficioNumero = Number($("#txtHNumOficioISSCT_Mac").val());
    data.oficioAnio = Number(NumOficio.split("-")[1]);
    data.objDatRepr = JSON.stringify(objDatRepr);
    data.observacion = $("#txtObsISSCT_Mac").val();
    data.existeRepresentante = ($("#txtHTipoDocSoli2ISSCT_Mac").val() == "2");
    var exito = false;
    ajaxGeneral("registrarSolicitudConfirmacionCambioTitular.htm", data, function() {
        setMensaje("#mensajeISSCT_Mac", "GUARDANDO...", 1);
        adcoui("#btnAceptarISSCT_Mac", false);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    exito = true;
                    adcoui("#btnImpSolISSCT_Mac", true);
                    $("#txtHNumSolicitudISSCT_Mac").val(data);
                    setMensaje("#mensajeISSCT_Mac", mensaje, 0);
                }, function(mensaje) {
            setMensaje("#mensajeISSCT_Mac", mensaje, 0);
        }, function(mensaje) {
            setMensaje("#mensajeISSCT_Mac", mensaje, 0);
        });
    },
            function(a, b, errorThrow) {
                setMensaje("#mensajeISSCT_Mac", errorThrow, 0);
            },
            function() {
                adcoui("#btnAceptarISSCT_Mac", !exito);
            }
    );
}

function getDataFromSoliISSCT_Mac() {
    var objDatComp = {};
    if ($("#txtIdTipoDocSoliISSCT_Mac").val() === TIPO_DOCUMENTO.RUC) {
        objDatComp.nombre = $("#txtRazSocialSoliISSCT_Mac").val();
        objDatComp.establecimiento = $("#txtEstablecimientoSoliISSCT_Mac").val();
        objDatComp.apeMat = "";
        objDatComp.apePat = "";
    } else {
        objDatComp.nombre = $("#txtNombresSoliISSCT_Mac").val();
        objDatComp.establecimiento = "";
        objDatComp.apeMat = $("#txtApeMatSoliISSCT_Mac").val();
        objDatComp.apePat = $("#txtApePatSoliISSCT_Mac").val();
    }
    objDatComp.tipoComp = TIPO_COMPLEMENTO_SOLICITUD.SOLICITANTE;
    objDatComp.codigo = $("#txtDocSoliISSCT_Mac").val();
    objDatComp.dir = $("#txtDirSoliISSCT_Mac").val();
    objDatComp.dist = $("#txtIdDistritoSoliISSCT_Mac").val();
    objDatComp.prov = $("#txtIdProvinciaSoliISSCT_Mac").val();
    objDatComp.tipoDoc = $("#txtIdTipoDocSoliISSCT_Mac").val();
    objDatComp.lote = $("#txtLoteSoliISSCT_Mac").val();
    objDatComp.mzn = $("#txtMznSoliISSCT_Mac").val();
    objDatComp.numMun = $("#txtNumeroSoliISSCT_Mac").val();
    objDatComp.numVia = $("#txtNumViaSoliISSCT_Mac").val();
    objDatComp.numZona = $("#txtNumZonaSoliISSCT_Mac").val();
    objDatComp.telcel = $("#txtTelCellSoliISSCT_Mac").val();
    objDatComp.telfijo = $("#txtTelCellSoliISSCT_Mac").val();
    objDatComp.ref = $("#txtRefDirSoliISSCT_Mac").val();

    objDatComp.tipoUso = "";
    objDatComp.unidadInmobiliaria = $("#chkUInidadInmoliariaSoliISSCT_Mac").is(":checked");
    objDatComp.juntaPropietarios = $("#rdoJuntaPropSiISSCT_Mac").is(":checked");
    objDatComp.predioFormal = false;
    objDatComp.inscritoSunarp = false;
    objDatComp.unidadGranConsumo = false;
    objDatComp.propiedadHorizontal = false;
    objDatComp.edif = "";

    return objDatComp;
}

function getDataFromPredISSCT_Mac() {
    var objDatComp = {};
    objDatComp.nombre = "";
    objDatComp.establecimiento = "";
    objDatComp.apeMat = "";
    objDatComp.apePat = "";
    objDatComp.tipoComp = TIPO_COMPLEMENTO_SOLICITUD.PREDIO;
    objDatComp.codigo = "";
    objDatComp.dir = $("#txtDirPredISSCT_Mac").val();
    objDatComp.dist = $("#txtHIdDistritoISSCT_Mac").val();
    objDatComp.prov = $("#txtHIdProvinciaISSCT_Mac").val();
    objDatComp.tipoDoc = "";
    objDatComp.lote = $("#txtHLoteSSCT_Mac").val();
    objDatComp.mzn = $("#txtHManzanaSSCT_Mac").val();
    objDatComp.numMun = $("#txtHNumeroSSCT_Mac").val();
    objDatComp.numVia = $("#txtHNumViaSSCT_Mac").val();
    objDatComp.numZona = $("#txtHNumZonaSSCT_Mac").val();
    objDatComp.telcel = "";
    objDatComp.telfijo = "";
    objDatComp.ref = $("#txtHReferenciaSSCT_Mac").val();
    objDatComp.tipoUso = "";
    objDatComp.unidadInmobiliaria = false;
    objDatComp.juntaPropietarios = false;
    objDatComp.predioFormal = false;
    objDatComp.inscritoSunarp = false;
    objDatComp.unidadGranConsumo = false;
    objDatComp.propiedadHorizontal = false;
    objDatComp.edif = "";

    return objDatComp;
}

function getDataFromReprISSCT_Mac() {
    var objDatComp = {};
    objDatComp.nombre = $("#txtNombresReprISSCT_Mac").val().toUpperCase();
    objDatComp.apeMat = $("#txtApeMatReprISSCT_Mac").val().toUpperCase();
    objDatComp.apePat = $("#txtApePatReprISSCT_Mac").val().toUpperCase();
    objDatComp.codigo = $("#txtDocReprISSCT_Mac").val();
    objDatComp.dir = $("#txtDirReprISSCT_Mac").val().toUpperCase();
    objDatComp.dist = $("#txtIdDistritoReprISSCT_Mac").val();
    objDatComp.prov = $("#txtIdProvinciaReprISSCT_Mac").val();
    objDatComp.tipoDoc = $("#txtIdTipoDocReprISSCT_Mac").val();
    objDatComp.lote = $("#txtLoteReprISSCT_Mac").val();
    objDatComp.mzn = $("#txtMznReprISSCT_Mac").val().toUpperCase();
    objDatComp.numMun = $("#txtNumeroReprISSCT_Mac").val();
    objDatComp.numVia = $("#txtNumViaReprISSCT_Mac").val();
    objDatComp.numZona = $("#txtNumZonaReprISSCT_Mac").val();
    objDatComp.telcel = $("#txtTelCellReprISSCT_Mac").val();
    objDatComp.telfijo = $("#txtTelCellReprISSCT_Mac").val();
    objDatComp.ref = $("#txtRefDirReprISSCT_Mac").val().toUpperCase();
    objDatComp.tipoComp = TIPO_COMPLEMENTO_SOLICITUD.REPRESENTANTE;
    objDatComp.tipoUso = "";
    objDatComp.establecimiento = "";
    objDatComp.unidadInmobiliaria = false;
    objDatComp.juntaPropietarios = false;
    objDatComp.predioFormal = false;
    objDatComp.inscritoSunarp = false;
    objDatComp.unidadGranConsumo = false;
    objDatComp.propiedadHorizontal = false;
    objDatComp.edif = "";

    return objDatComp;
}

function llenarCamposDireccionPredioISSCT_Mac(toPredioDireccion){
    if (toPredioDireccion !== null && toPredioDireccion !== undefined && toPredioDireccion !== ''){
        $("#txtHNumZonaSSCT_Mac").val(toPredioDireccion.numZona);
        $("#txtHNumViaSSCT_Mac").val(toPredioDireccion.numVia);
        $("#txtHManzanaSSCT_Mac").val(toPredioDireccion.manzana);
        $("#txtHLoteSSCT_Mac").val(toPredioDireccion.lote);
        $("#txtHNumeroSSCT_Mac").val(toPredioDireccion.numero);
        $("#txtHReferenciaSSCT_Mac").val(toPredioDireccion.referencia);
    }
}
