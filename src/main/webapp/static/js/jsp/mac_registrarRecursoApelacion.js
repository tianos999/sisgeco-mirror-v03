
var listaPruebasRRA_Mac = "#listaPruebasRRA_Mac";
var tablaRecibosRRA_Mac = "#listRecibosRRA_Mac";
var esExtemporaneo = false;
function inicializar_mac_registrarRecursoApelacion(listas) {
    crearComponentesRRA_Mac(listas);
    asignarEventosRRA_Mac();
    iniciarRRA_Mac();

    buscaEscogeDocumento({
        input: "#txtNumReclamoRRA_Mac",
        btn: "#btnBuscarReclamoRRA_Mac",
        tipo: TIPO_DOC_BED.RECLAMO
    });
}

function crearComponentesRRA_Mac(listas) {
    $("#tabsRRA_Mac").crearTabs({
        selects: [{
                index: 1,
                input: "#txtFundamentoRRA_Mac"
            }]
    });
    $("#btnBuscarClienteSoliRRA_Mac").button();
    $("#btnAgregarPrbRRA_Mac").button();
    $("#btnBuscarReclamoRRA_Mac").button();
    $("#btnRecargarRRA_Mac").button();
    $("#btnRegistrarRRA_Mac").button();
    $("#btnImprimirFormato9RRA_Mac").button();
    $("#btnRegistrarActaExtRRA_Mac").button();
    $("#btnResolucionExtemporaneoRRA_Mac").button();


    estilizaBoton("#btnBuscarClienteSoliRRA_Mac", BTN.BUSCAR);
    estilizaBoton("#btnBuscarReclamoRRA_Mac", BTN.BUSCAR);
    estilizaBoton("#btnAgregarPrbRRA_Mac", BTN.AGREGAR);
    estilizaBoton("#btnRecargarRRA_Mac", BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnRegistrarRRA_Mac", BTN.GUARDAR);
    estilizaBoton("#btnImprimirFormato9RRA_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnRegistrarActaExtRRA_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnResolucionExtemporaneoRRA_Mac", BTN.IMPRIMIR);
    $("#btnResolucionExtemporaneoRRA_Mac").hide();
    //$("#btnRegistrarActaExtRRA_Mac").hide();

    saltoSiguiente("#txtNombresSoliRRA_Mac", "#txtApePatSoliRRA_Mac");
    saltoSiguiente("#txtApePatSoliRRA_Mac", "#txtApeMatSoliRRA_Mac");


    crearTablaPruebasRRA_Mac();
    crearTablaRecibosRRA_Mac();

    clickComponentesRRA_Mac(listas.listaTipoReclamoParticularComercialRF, listas.listaTipoReclamoParticularComercialNRF, listas.listaTipoReclamoParticularRelativoVMA);

    limitarCajaTexto("#txtPruebaRRA_Mac", 512);
    limitarCajaTexto("#txtFundamentoRRA_Mac", 2048);

    crearDialogMensajeConfirmacion("#dialog-registrarRRA_Mac", null, function() {
        registrarRRA_Mac();
        $("#dialog-registrarRRA_Mac").dialog("close");
    }, null, "&#191; DESEA REGISTRAR EL RECURSO DE APELACION?");

    crearDialogMensajeConfirmacion("#dialog-nuevoRRA_Mac", null, function() {
        iniciarRRA_Mac();
        $("#txtNumReclamoRRA_Mac").focus();
        $("#dialog-nuevoRRA_Mac").dialog("close");
    }, null, "&#191; DESEA INGRESAR UN NUEVO RECURSO DE APELACION?");

    var listaTipoDoc = listas.listaTipoDoc;
    cargaDatosCliente([listaTipoDoc[0], listaTipoDoc[2]], "#txtIdTipoDocSoliRRA_Mac", "#txtDescTipoDocSoliRRA_Mac", "#txtDocSoliRRA_Mac", "#btnBuscarClienteSoliRRA_Mac", "#mensajeRRA_Mac", ".clDocCliSoliRRA_Mac", ".clDatCliSoliRRA_Mac",
            function() {
            },
            function(cliente, tipoDoc) {
                llenarDatosClienteRRA_Mac(cliente, tipoDoc);
            },
            function(tipoDoc) {
                var estado = tipoDoc === TIPO_DOCUMENTO.RUC;
                $("#txtNombresSoliRRA_Mac").attr("disabled", estado);
                $("#txtApePatSoliRRA_Mac").attr("disabled", estado);
                $("#txtApeMatSoliRRA_Mac").attr("disabled", estado);
                $("#txtRazSocialSoliRRA_Mac").attr("disabled", !estado);
                if (estado) {
                    $("#txtRazSocialSoliRRA_Mac").focus();
                } else {
                    $("#txtNombresSoliRRA_Mac").focus();
                }
            }, ".trPersonaSoliRRA_Mac", ".trInstitucionSoliRRA_Mac");

//    verificarCambiosAC("#txtIdProvinciaRRA_Mac", ["#txtDescProvinciaRRA_Mac", "#txtIdDistritoRRA_Mac", "#txtDescDistritoRRA_Mac"]);
//    var dataAutoSeleccionaProvinciaDistrito = {
//        listaProvincias: listas.listaProvinciasGenCarg,
//        usuarioProvincia: listas.usuarioProvincia,
//        usuarioDistrito: listas.usuarioDistrito,
//        idCompProvincia: "#txtIdProvinciaRRA_Mac",
//        descCompProvincia: "#txtDescProvinciaRRA_Mac",
//        idCompDistrito: "#txtIdDistritoRRA_Mac",
//        descCompDistrito: "#txtDescDistritoRRA_Mac",
//        idCompSiguiente: "#txtNumReclamoRRA_Mac",
//        clickIguales: true
//    };
//    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}

function llenarTablaRRA_Mac(recibos) {
    for (var i in recibos) {
        recibos[i].id = recibos[i].idCorrRecFac;
        recibos[i].montoTotal = Number(recibos[i].montoTotal).toFixed(2);
        recibos[i].reciboFact = recibos[i].codigoRecibo;
        recibos[i].estado = recibos[i].descEstadoReciboT;
        recibos[i].periodoFact = recibos[i].anioFacturacion + "-" + (recibos[i].mesFacturacion < 10 ? "0" + recibos[i].mesFacturacion : recibos[i].mesFacturacion);
        recibos[i].estadoOriginal = recibos[i].descEstadoOriginalReciboT;        
        //VolumenFacturado se agrega autom�ticamente por tener mismo nombre atributo y columna
    };
    var cant = recibos.length - 1;
    $(tablaRecibosRRA_Mac).setDataJQrid(recibos);
    $(tablaRecibosRRA_Mac).setSelection(cant, true);
}

function imprimirFormato9RRA_Mac(esExtemporaneo, boton) {
    var numRecurso = $("#lblRecApelacionRRA_Mac").html();
    if (numRecurso.length > 0) {
        $.download('generarReporteFormato9Sunass.htm', 'filename=reporte&format=pdf&numRecurso=' + numRecurso + '&esExtemporaneo=' + esExtemporaneo, boton, "mensajeRRA_Mac", "GENERANDO FORMATOS...(ESPERE POR FAVOR)", "FORMATOS GENERADOS CORRECTAMENTE");
    } else {
        setMensaje("#mensajeRRA_Mac", "DEBE REGISTRAR UN RECURSO DE APELACION", 3);
    }

}

function clickComponentesRRA_Mac(listaTipoReclamoParticularComercialRF, listaTipoReclamoParticularComercialNRF, listaTipoReclamoParticularRelativoVMA) {
    $("#rdoRelativoFactuRRA_Mac").click(function() {
        cargaDataAutoComp(listaTipoReclamoParticularComercialRF, "#txtIdTipoReclamoProblemaRRA_Mac", "#txtDescTipoReclamoProblemaRRA_Mac", "#txtFundamentoRRA_Mac");
        $("#txtIdTipoReclamoProblemaRRA_Mac").val("");
        $("#txtDescTipoReclamoProblemaRRA_Mac").val("");
        $("#txtIdTipoReclamoProblemaRRA_Mac").focus();
    });
    $("#rdoNoRelativoFactuRRA_Mac").click(function() {
        cargaDataAutoComp(listaTipoReclamoParticularComercialNRF, "#txtIdTipoReclamoProblemaRRA_Mac", "#txtDescTipoReclamoProblemaRRA_Mac", "#txtFundamentoRRA_Mac");
        $("#txtIdTipoReclamoProblemaRRA_Mac").val("");
        $("#txtDescTipoReclamoProblemaRRA_Mac").val("");
        $("#txtIdTipoReclamoProblemaRRA_Mac").focus();
    });
    $("#rdoRelativoVMARRA_Mac").click(function() {
        cargaDataAutoComp(listaTipoReclamoParticularRelativoVMA, "#txtIdTipoReclamoProblemaRRA_Mac", "#txtDescTipoReclamoProblemaRRA_Mac", "#txtFundamentoRRA_Mac");
        $("#txtIdTipoReclamoProblemaRRA_Mac").val("");
        $("#txtDescTipoReclamoProblemaRRA_Mac").val("");
        $("#txtIdTipoReclamoProblemaRRA_Mac").focus();
    });
    $("#rdoOtraTipologiaRRA_Mac").click(function() { //Por problema
        getListaReclamoProblemaPorTipo(RECLAMO_PROBLEMA.PROBLEMA, $("#hidIdTipoProblemaRRA_Mac").val(), "#txtIdTipoReclamoProblemaRRA_Mac", "#txtDescTipoReclamoProblemaRRA_Mac", "#txtFundamentoRRA_Mac", null);
        $("#txtIdTipoReclamoProblemaRRA_Mac").val("");
        $("#txtDescTipoReclamoProblemaRRA_Mac").val("");
        $("#txtIdTipoReclamoProblemaRRA_Mac").attr("disabled", true);
    });
}

function llenarDatosClienteRRA_Mac(cliente, tipoDoc) {
    $("#txtTelCellSoliRRA_Mac").val(cliente.celularCliente);
    $("#txtTelFijoSoliRRA_Mac").val(cliente.telefonoCliente);
    if (tipoDoc === TIPO_DOCUMENTO.RUC) {
        $("#txtRazSocialSoliRRA_Mac").val(cliente.nombreCliente);
        $("#txtRazSocialSoliRRA_Mac").focus();
    }
    else {
        $("#txtNombresSoliRRA_Mac").val(cliente.nombreCliente);
        $("#txtApePatSoliRRA_Mac").val(cliente.apellidoPaterno);
        $("#txtApeMatSoliRRA_Mac").val(cliente.apellidoMaterno);
        $("#txtIdCompRegRRA_Mac").focus();
    }
}

function asignarEventosRRA_Mac() {

    saltoSiguiente("#txtNumReclamoRRA_Mac", "#btnBuscarReclamoRRA_Mac", 'num');
    saltoSiguiente("#txtPruebaRRA_Mac", "#btnAgregarPrbRRA_Mac");

    $("#btnRecargarRRA_Mac").click(function() {
        $("#dialog-nuevoRRA_Mac").dialog("open");
    });
    $("#btnRegistrarRRA_Mac").click(function() {
        if (!esExtemporaneo)
            verificarDatosRRA_Mac();
        else {
            if (!validarFichaSolicitanteRRA_Mac())
                return;
            // if (!validarOficioRemision())
            //    return;
            $("#dialog-registrarRRA_Mac").dialog("open");
        }
        //verificarDatosRRA_Mac();
    });
    $("#btnAgregarPrbRRA_Mac").click(function() {
        agregarPruebaRRA_Mac();
    });

    $("#btnImprimirFormato9RRA_Mac").click(function() {
        imprimirFormato9RRA_Mac(esExtemporaneo, 'btnImprimirFormato9RRA_Mac');
    });

    $("#btnResolucionExtemporaneoRRA_Mac").click(function() {
        imprimirFormato9RRA_Mac(esExtemporaneo, "btnResolucionExtemporaneoRRA_Mac");
    });

    $("#btnRegistrarActaExtRRA_Mac").click(function() {
        var numRec = $("#lblNumReclamoRRA_Mac").html();
        globalReclamo=numRec;
        var pestania = "REGISTRAR ACTA EXTRAJUDICIAL";        
        if(!crearTabNuevo('accionRegistrarActaExtrajudicial', pestania, AREA.MAC)){
            var arr= $("a:contains('"+pestania+"')");            
            if(arr!==undefined && arr!==null && arr.length!==0){
                $("#txtNroReclamoRAE_Mac").val(numRec);
                setTimeout(function(){
                    $("#btnBuscarRAE_Mac").click();
                },T_SMALL);
                $(arr[0]).click();
            }
        };       
    });

    $("#btnBuscarReclamoRRA_Mac").click(function() {
        var numReclamo = $("#txtNumReclamoRRA_Mac").val();
        if (numReclamo.length === 0) {
            setMensaje("#mensajeRRA_Mac", "CAMPO FALTANTE: NUMERO DE RECLAMO", 2);
            $("#txtNumReclamoRRA_Mac").focus();
            return;
        }
        buscarReclamoRRA_Mac();
    });

    $("#chkSolAPuroDerRRA_Mac").change(function() {
        if ($("#chkSolAPuroDerRRA_Mac").is(":checked")) {
            $("#txtPruebaRRA_Mac").attr("disabled", true);
            $("#btnAgregarPrbRRA_Mac").button('option', 'disabled', true);
        } else
        {
            $("#txtPruebaRRA_Mac").attr("disabled", false);
            $("#btnAgregarPrbRRA_Mac").button('option', 'disabled', false);
        }
    });
    
}

function agregarPruebaRRA_Mac() {
    var prueba = $("#txtPruebaRRA_Mac").val();
    if (prueba.length === 0) {
        setMensaje("#mensajeRRA_Mac", "INGRESE PRUEBA", 3);
        $("#txtPruebaRRA_Mac").focus();
        return;
    }

    var data = $(listaPruebasRRA_Mac).getGridParam('data');
    var nextIndex = 1 + data.length;
    var btnEliminar = "<button class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick='delPruebaRRA_Mac(" + nextIndex + ")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    var obj = {
        id: nextIndex,
        descripcion: prueba.toUpperCase(),
        eliminar: btnEliminar,
        reclamo: false
    };
    data.push(obj);
    $(listaPruebasRRA_Mac).setDataJQrid(data);
    $("#txtPruebaRRA_Mac").val("");
    $("#txtPruebaRRA_Mac").focus();
}

function delPruebaRRA_Mac(id) {
    $(listaPruebasRRA_Mac).delRowData(id);
    $(listaPruebasRRA_Mac).trigger('reloadGrid');
    $("#txtPruebaRRA_Mac").focus();
}



function activarComponentesRRA_Mac() {
    $('#tabsRRA_Mac').tabs({
        disabled: [4]
    });
    adcoui("#btnRegistrarRRA_Mac", false);
    adcoui("#btnBuscarClienteSoliRRA_Mac", false);
    adco("#txtIdTipoDocSoliRRA_Mac", true);
    adco("#txtDescTipoDocSoliRRA_Mac", false);
    adco(".clDatCliSoliRRA_Mac", false);
    adco("#txtDocSoliRRA_Mac", true);
    radco("#txtDocSoliRRA_Mac", false);
}

function buscarReclamoRRA_Mac() {
    var url = "buscarDatosReclamoParaApelacion.htm";
    var numReclamo = $("#txtNumReclamoRRA_Mac").val();
    var exito = false;
    ajaxGeneral(url, {
        numReclamo: numReclamo,
        idTipoPlataformaT: TIPO_PLATAFORMA.SISGECO
    }, function() {
        adcoui("#btnBuscarReclamoRRA_Mac", !exito);
        setMensaje("#mensajeRRA_Mac", "BUSCANDO RECLAMO...", 1);
    }, function(datar) {
        ejecutarSuccessDefault(datar, function(mensaje, data) {
            var dataJSON = JSON.parse(data);
            exito = true;
            activarComponentesRRA_Mac();
            asignarDatosRRA_Mac(dataJSON);
            llenarTablaRRA_Mac(dataJSON.listaReciboDeReclamo);
            //SOLO SE MOSTRARAN LAS PRUEBAS ANTERIORES
            //llenarTablaPruebasRRA_Mac(dataJSON.listaPruebasReclamo, dataJSON.listaPruebasReconsideracion) Se quit� esta opci�n por observacion 9 de Acta 30, Num 328
            llenarParametrosOficioRemision(dataJSON.toOficioRemisionParametros);
            $("#hidFechaHoraInicioAtencionRRA_Mac").val(dataJSON.fechaHoraInicioAtencion);
            setMensaje("#mensajeRRA_Mac", mensaje, 2);
        }, function(mensaje) {
            setMensaje("#mensajeRRA_Mac", mensaje, 3);
        }, function(mensaje) {
            setMensaje("#mensajeRRA_Mac", mensaje, 4);
        });
    }, function(a, b, errorThrow) {
        setMensaje("#mensajeRRA_Mac", errorThrow, 4);
    }, function() {
        adcoui("#btnBuscarReclamoRRA_Mac", !exito);
        adcoui("#btnRegistrarRRA_Mac", exito);
        adcoui("#btnBuscarClienteSoliRRA_Mac", exito);
        if (exito !== true) {
            $("#txtNumReclamoRRA_Mac").focus();
        } else {
            $("#txtIdTipoDocSoliRRA_Mac").focus();
        }
    });
}

function getDataPostRRA_Mac() {
    var dataListCompleta = $(listaPruebasRRA_Mac).getGridParam('data');
    var dataList = [];
    if (!$("#chkSolAPuroDerRRA_Mac").is(":checked"))
        for (var i in dataListCompleta) {
            if (dataListCompleta[i].reclamo === false) {
                dataList.push(dataListCompleta[i].descripcion);
            }
        }
    return {
        idTipoPlataformaT: TIPO_PLATAFORMA.SISGECO,
//        idProvincia: $("#txtIdProvinciaRRA_Mac").val(),
//        idDistrito: $("#txtIdDistritoRRA_Mac").val(),
        numReclamo: $("#lblNumReclamoRRA_Mac").html(),
        numDoc: $("#txtDocSoliRRA_Mac").val(),
        nombres: $("#txtNombresSoliRRA_Mac").val(),
        apellidoPaterno: $("#txtApePatSoliRRA_Mac").val(),
        apellidoMaterno: $("#txtApeMatSoliRRA_Mac").val(),
        idTipoDoc: $("#txtIdTipoDocSoliRRA_Mac").val(),
        razSocial: $("#txtRazSocialSoliRRA_Mac").val(),
        pruebas: JSON.stringify(dataList),
        fechaNotifica: $("#lblFechaNotificaRRA_Mac").html(),
        fechaMaxNotifica: $("#lblFechaMaxNotificaRRA_Mac").html(),
        fundamento: $("#txtFundamentoRRA_Mac").val(),
        idTipoReclamoProblema: $("#txtIdTipoReclamoProblemaRRA_Mac").val(),
        resImpug: $("#lblResImpugRRA_Mac").html(),
        flagSolicituDePuroDerecho: (esExtemporaneo) ? 'null' : $("#chkSolAPuroDerRRA_Mac").is(":checked"),
        esExtemporaneo: esExtemporaneo,
        numDiasExtemporaneo: (esExtemporaneo) ? $("#hidNumDiasExtemporaneoRRA_Mac").val() : '0',
//        cuerpoOficio: $.trim($("#txtCuerpoOficioRRA_Mac").text()).replace(/\t/g, "").replace(/\n/g, "|")
        cuerpoOficio: $.trim($("#txtCuerpoOficioRRA_Mac").html()).replace(/<div.*">/g, "").replace("</div>",""),
        fechaHoraInicioAtencion: $("#hidFechaHoraIniScioAtencionRRA_Mac").val()
    };

}

function verificarDatosRRA_Mac() {

    if (!validarFichaSolicitanteRRA_Mac())
        return;
    
    campos = [];
    campos.push({
        id: "#txtIdTipoReclamoProblemaRRA_Mac",
        descripcion: "TIPO_RECLAMO"
    }, {
        id: "#txtFundamentoRRA_Mac",
        descripcion: "FUNDAMENTO"
    });

    mensaje = evaluarCamposVacios(campos);
    if (mensaje.length > 0) {
        setMensaje("#mensajeRRA_Mac", "CAMPOS FALTANTES EN RECURSO: " + mensaje, 3);
        $("#tabsRRA_Mac").tabs({
            selected: 1
        });
        return;
    }

    if (!$("#chkSolAPuroDerRRA_Mac").is(":checked")) {
        var dataListCompleta = $(listaPruebasRRA_Mac).getGridParam('data');
        var dataList = [];
        for (var i in dataListCompleta) {
            if (dataListCompleta[i].reclamo === false) {
                dataList.push(dataListCompleta[i].descripcion);
            }
        }
        if (dataList.length === 0) {
            setMensaje("#mensajeRRA_Mac", "DEBE INGRESAR AL MENOS UNA PRUEBA", 3);
            $("#tabsRRA_Mac").tabs({
                selected: 2
            });
            return;
        }
    }

    //if (!validarOficioRemision()) return; NO SERA OBLIGATORIO LLENAR EL OFICIO

    $("#dialog-registrarRRA_Mac").dialog("open");
}

function validarFichaSolicitanteRRA_Mac() {
    var campos = [];
    var idTipoDoc = $("#txtIdTipoDocSoliRRA_Mac").val();
    campos.push({
        id: "#txtIdTipoDocSoliRRA_Mac",
        descripcion: "TIPO_DOCUMENTO"
    }, {
        id: "#txtDocSoliRRA_Mac",
        descripcion: "NUMERO_DOCUMENTO"
    });
    if (idTipoDoc === TIPO_DOCUMENTO.RUC) {
        campos.push({
            id: "#txtRazSocialSoliRRA_Mac",
            descripcion: "RAZON_SOCIAL"
        });
    } else {
        campos.push({
            id: "#txtNombresSoliRRA_Mac",
            descripcion: "NOMBRES"
        }, {
            id: "#txtApePatSoliRRA_Mac",
            descripcion: "APELLIDO_PATERNO"
        }, {
            id: "#txtApeMatSoliRRA_Mac",
            descripcion: "APELLIDO_MATERNO"
        });
    }

    mensaje = evaluarCamposVacios(campos);
    if (mensaje.length > 0) {
        setMensaje("#mensajeRRA_Mac", "CAMPOS FALTANTES EN SOLICITANTE: " + mensaje, 3);
        $("#tabsRRA_Mac").tabs({
            selected: 0
        });
        return false;
    }
    return true
}

function validarOficioRemision() {
    var cuerpoOficio = $("#txtCuerpoOficioRRA_Mac").text();
    if ($.trim(cuerpoOficio).length == 0 || $("#txtDescipcionOficRemiRRA_Mac").html().toUpperCase().indexOf("INGRESE DESCRIPCI\xD3N SOBRE LA APELACI\xD3N") > -1) {
        setMensaje("#mensajeRRA_Mac", "DEBE EDITAR EL CUERPO DEL OFICIO EN OFICIO REMISI\xD3N", 3);
        $("#tabsRRA_Mac").tabs({
            selected: 4
        });
        return false;
    }
    return true;
}

function registrarRRA_Mac() {
    var dataPost = getDataPostRRA_Mac();
    var url = "registrarRecursoApelacion.htm";
    var exito = false;
    ajaxGeneral(url, dataPost, function() {
        adcoui("#btnRegistrarRRA_Mac", false);
        setMensaje("#mensajeRRA_Mac", "REGISTRANDO RECURSO DE APELACION...", 1);
    }, function(datar) {
        ejecutarSuccessDefault(datar, function(mensaje, data) {
            exito = true;
            setMensaje("#mensajeRRA_Mac", mensaje, 2);
            $("#lblRecApelacionRRA_Mac").html(data);
            if (esExtemporaneo) {
                $("#btnResolucionExtemporaneoRRA_Mac").button('option', 'disabled', false);
                adcoui("#btnImprimirFormato9RRA_Mac", true);
                //$("#btnRegistrarActaExtRRA_Mac").hide(); //Definir
            } else {
                $("#btnResolucionExtemporaneoRRA_Mac").button('option', 'disabled', true);
                adcoui("#btnImprimirFormato9RRA_Mac", true);
                //$("#btnRegistrarActaExtRRA_Mac").show();
                //adcoui("#btnRegistrarActaExtRRA_Mac", true);  
            }
        }, function(mensaje) {
            setMensaje("#mensajeRRA_Mac", mensaje, 3);
        }, function(mensaje) {
            setMensaje("#mensajeRRA_Mac", mensaje, 4);
        });
    }, function(a, b, errorThrow) {
        setMensaje("#mensajeRRA_Mac", errorThrow, 4);
    }, function() {
        adcoui("#btnRegistrarRRA_Mac", !exito);
        adcoui("#btnRegistrarActaExtRRA_Mac", exito);
    });
}


function llenarTablaPruebasRRA_Mac(listaPruebasReclamo, listaPruebasReconsideracion) {
    var newLista = [];
    var x = 0;
    for (var i in listaPruebasReclamo) {
        var obj = {
            id: x++,
            descripcion: listaPruebasReclamo[i],
            eliminar: "RECLAMO",
            reclamo: true
        };
        newLista.push(obj);
    }
    for (var ii in listaPruebasReconsideracion) {
        var objTmp = {
            id: x++,
            descripcion: listaPruebasReconsideracion[ii],
            eliminar: "RECONSID",
            reclamo: true
        };
        newLista.push(objTmp);
    }
    $(listaPruebasRRA_Mac).setDataJQrid(newLista);
}

function asignarDatosRRA_Mac(data) {

    $("#lblRecApelacionRRA_Mac").html("");
    $("#lblNumInscripcionRRA_Mac").html(data.numInscripcion);
    $("#lblFechaNotificaRRA_Mac").html(data.fechaNotifica);
    $("#lblNumReclamoRRA_Mac").html(data.numReclamo);
    $("#lblResImpugRRA_Mac").html(data.numResolucionInpugnacion);
    $("#lblFechaMaxNotificaRRA_Mac").html(data.fechaMaxNotificaResol);
    $("#lblSolicitanteRRA_Mac").html(data.numDocSolicitante + " - " + data.nombreSolicitante);
    $("#lblEstadoReclamoRRA_Mac").html(data.descEstadoReclamo);
    $("#lblTipoProblemaRRA_Mac").html(data.idTipoReclamoProblema + " - " + data.descTipoReclamoProblema);
    $("#hidNumDiasExtemporaneoRRA_Mac").val(data.numDiasExtemporaneo);
    esExtemporaneo = data.esExtemporaneo;
    $("#hidIdTipoProblemaRRA_Mac").val(data.idTipoProblemaT);
    var numDiasExtemporaneo = data.numDiasExtemporaneo;
    //var diasExtemp=data.numDiasTranscToApelacion-(NUMERODIASMAXIMOPARANOTIFICARRESOLUCION+NUMERODIASMAXIMOPARAPRESENTARAPELACION);
    if (numDiasExtemporaneo > 0) {
        $("#txtFundamentoRRA_Mac").val("LA PRESENTACI\xd3N DEL RECURSO DEVIENE EN EXTEMPORANEO POR HABERSE EXCEDIDO EL PLAZO DESDE LA FECHA DE NOTIFICACI\xd3N DE LA RESOLUCI\xd3N IMPUGNADA HASTA LA FECHA DE PRESENTACI\xd3N DEL RECURSO HAN TRANSCURRIDO " + numDiasExtemporaneo + " D\xcdA(S)");
        $(".tdOculto").show();
        $("#lblNumDiasTranscToApelacionRRA_Mac").html(data.numDiasTranscToApelacion + " D\xcdA(S)");
        $("#lblNumDiasExtemporaneidadRRA_Mac").html(numDiasExtemporaneo + " D\xcdA(S)");
    } else $(".tdOculto").hide();    
    if (data.idTipoReclamoT == TIPO_RECLAMO.PARTICULAR_RELATIVO_VMA) {
        $("#rdoRelativoVMARRA_Mac").click();
        $("#rdoRelativoVMARRA_Mac").attr("checked", true);
    } else {        
        if(data.idTipoReclamoT === TIPO_RECLAMO.PARTICULAR_COMERCIAL_RF){
            $("#rdoRelativoFactuRRA_Mac").click();
            $("#rdoRelativoFactuRRA_Mac").attr("checked", true);
        }else{//PARA CUANDO SON RECLAMOS POR PROBLEMA
            $("#rdoOtraTipologiaRRA_Mac").click();
            $("#rdoOtraTipologiaRRA_Mac").attr("checked", true);
        }          
    }
    asignarValorAC("#txtIdTipoReclamoProblemaRRA_Mac", "#txtDescTipoReclamoProblemaRRA_Mac", data.idTipoReclamoProblema)

    if (esExtemporaneo) {
        $('#tabsRRA_Mac').tabs({
            disabled: [1, 2, 3, 4]
        });
        //$(".clDocCliSoliRRA_Mac").attr("disabled",true);
        $("#btnBuscarClienteSoliRRA_Mac").attr("disabled", true);
        $("#btnResolucionExtemporaneoRRA_Mac").show();
        $("#btnResolucionExtemporaneoRRA_Mac").button('option', 'disabled', true);
        $("#btnImprimirFormato9RRA_Mac").hide();
    } else {
        $('#tabsRRA_Mac').tabs({
            disabled: [4]
        });
        $(".clDocCliSoliRRA_Mac").attr("disabled", false);
        $("#btnBuscarClienteSoliRRA_Mac").attr("disabled", false);
        $("#btnResolucionExtemporaneoRRA_Mac").hide();
        $("#btnImprimirFormato9RRA_Mac").show();
    }
    //console.log("fechaHora "+ data.fechaHoraReclamo);console.log(new Date(data.fechaHoraReclamo.split(" ",1)));console.log(convierteFormatoFecha(new Date(data.fechaHoraReclamo.split(" ",1)),"dd/mm/yyyy"));
    $("#lblFechaReclamoRRA_Mac").html(data.fechaReclamo);
    $("#lblRecReconsideracionRRA_Mac").html(data.numRecursoReconsideracion==0?"NO TIENE":data.numRecursoReconsideracion);
    $("#lblNumNegociacionRRA_Mac").html(data.numNegociacion);
}


function iniciarRRA_Mac() {
    esExtemporaneo = false;
    if ($("#chkSolAPuroDerRRA_Mac").is(":checked")) {
        $("#chkSolAPuroDerRRA_Mac").attr("checked", false);
        $("#txtPruebaRRA_Mac").attr("disabled", false);
        $("#btnAgregarPrbRRA_Mac").button('option', 'disabled', false);
    }
    adcoui("#btnRegistrarRRA_Mac", false);
    adcoui("#btnImprimirFormato9RRA_Mac", false);
    adcoui("#btnBuscarClienteSoliRRA_Mac", false);
    adcoui("#btnBuscarReclamoRRA_Mac", true);
    adcoui("#btnImprimirFormato9RRA_Mac", false);
    adcoui("#btnRegistrarActaExtRRA_Mac", false);
    $('#tabsRRA_Mac').tabs("option", "selected", 0);
    $('#tabsRRA_Mac').tabs({
        disabled: [0, 1, 2, 3, 4]
    });
    $("#hidIdTipoProblemaRRA_Mac").val("");
    $("#tablaDatosRRA_Mac label").html("");
    $("#tabsRRA_Mac").find(":input").each(function() {
        $(this).val($(this).defaultValue);
    });
    $(".tdOculto").hide();
    $(listaPruebasRRA_Mac).clearGridData();
    adco("#txtIdTipoDocSoliRRA_Mac", false);
    adco("#txtDescTipoDocSoliRRA_Mac", false);
    adco("#txtDocSoliRRA_Mac", false);
    adco(".clDatCliSoliRRA_Mac", false);
    setMensaje("#mensajeRRA_Mac", "INGRESE DATOS DE SOLICITANTE, RECURSO Y PRUEBAS PARA REGISTRAR APELACION", 1);
    $("#rdoRelativoFactuRRA_Mac").click();
    $("#btnImprimirFormato9RRA_Mac").show();
    $("#btnResolucionExtemporaneoRRA_Mac").hide();
}

function crearTablaPruebasRRA_Mac() {
    jQuery(listaPruebasRRA_Mac).jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit: 'clientArray',
        height: 'auto',
        rownumbers: true,
        width: 650,
        rowNum: 5,
        rowList: [5, 10],
        caption: "LISTA DE PRUEBAS",
        colNames: ['Numero', 'Descripcion', 'Eliminar', 'reclamo'],
        colModel: [
            {
                name: 'id',
                index: 'id',
                width: 2,
                align: 'center',
                hidden: true
            },
            {
                name: 'descripcion',
                index: 'descripcion',
                width: 25,
                align: 'left',
                sortable: false
            },
            {
                name: 'eliminar',
                index: 'eliminar',
                width: 3,
                align: 'center',
                sortable: false
            },
            {
                name: 'reclamo',
                index: 'reclamo',
                width: 2,
                align: 'center',
                hidden: true
            }
        ],
        pager: "#plistaPruebasRRA_Mac",
        viewrecords: true
    });
}


function crearTablaRecibosRRA_Mac() {
    var c = ['id', 'Recibo Fact.', 'Estado', 'Estado Original', 'Periodo', 'Monto', 'Volumen'];
    var cm = [
        {
            name: 'id',
            index: 'id',
            width: 100,
            align: 'center',
            sortable: false,
            hidden: true,
            key: true
        }, {
            name: 'reciboFact',
            index: 'reciboFact',
            width: 150,
            align: 'center',
            sortable: false
        },
        {
            name: 'estado',
            index: 'estado',
            width: 150, //90
            align: 'center',
            sortable: false
        },
        {
            name: 'estadoOriginal',
            index: 'estadoOriginal',
            width: 150,
            align: 'center',
            sortable: false
        },
        {
            name: 'periodoFact',
            index: 'periodoFact',
            width: 60, //60
            align: 'center',
            sortable: false
        },
        {
            name: 'montoTotal',
            index: 'montoTotal',
            width: 70,
            align: 'right',
            sortable: false
        },
        {
            name: 'volumenFacturado',
            index: 'volumenFacturado',
            width: 70,
            align: 'right',
            sortable: false
        }
    ];
    var data = [];
    jQuery(tablaRecibosRRA_Mac).jqGrid({
        data: data,
        datatype: "local",
        url: "clientArray",
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        height: '140px',
        width: 685,
        rowNum: 100000,
        colNames: c,
        scrollrows: true,
        colModel: cm,
        pager: "#pListRecibosRRA_Mac",
        viewrecords: true,
        sortname: 'periodoFact',
        sortorder: 'desc',
        caption: "LISTADO DE RECIBOS EN RECLAMO",
        groupingView: {
            groupField: ['numAuto']
        },
        shrinkToFit: false,
        pgbuttons: false,
        forceFit: false,
        pgtext: null
    });
    $(tablaRecibosRRA_Mac + " .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative",
        "margin": "0em",
        padding: "0",
        "overflow-x": "hidden",
        "overflow-y": "visible",
        "text-align": "left"
    });
    $(tablaRecibosRRA_Mac).setSelection(9, false);
    $(tablaRecibosRRA_Mac).resetSelection(9);
    $.addBtnImprimir(tablaRecibosRRA_Mac);
    $("#gbox_listRecibosRRA_Mac").addClass("centro");
}

function llenarParametrosOficioRemision(parametros) {
    $("#lblCabeceraOficRemiRRA_Mac").html(parametros.cabeceraOficio);
    $("#lblAsuntoOficioRRA_Mac").html(parametros.asuntoOficio);
    $("#lblReferenciaOficioRRA_Mac").html(parametros.referenciaOficio);
    $("#txtNomPdteTrassOficRemiRRA_Mac").val(parametros.nombrePdteTrass);
    $("#txtProfPdteTrassOficRemiRRA_Mac").val(parametros.profesionPdteTrass);
    $("#txtEsEncPdteTrassOficRemiRRA_Mac").val("Presidente del Tribunal Administrativo - SUNASS" + (parametros.esEncargadoPdteTrass ? " (e)" : ""));
    $("#txtDireccionSunassOficRemiRRA_Mac").val(parametros.direccionSunass);
    $("#txtDireccionSunassOficRemiRRA_Mac").val(parametros.direccionSunass);
//    $("#txtCuerpoOficioRRA_Mac").val(parametros.cuerpoOficio);
    $("#txtCuerpoOficioRRA_Mac").html(parametros.cuerpoOficio);
    $.placeholderEnDiv("#txtDescipcionOficRemiRRA_Mac", $("#txtDescipcionOficRemiRRA_Mac").html());
}

//SIMULAR PLACEHOLDER EN DIV EDITABLE
jQuery.placeholderEnDiv = function(div,defaultValue){
       
        $(div).focusin(function(){
            if($(div).html() == defaultValue ){
                $(div).text('');
            }                      
        });
        
        $(div).focusout(function(){
            if($.trim($(div).text()) == ''){
                $(div).html(defaultValue);
            }
        });        
};
