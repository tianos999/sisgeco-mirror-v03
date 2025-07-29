/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var listaPruebasRRR_Mac = "#listaPruebasRRR_Mac";
var tablaRecibosRRR_Mac = "#listRecibosRRR_Mac";
var esExtemporaneo = false;
function inicializar_mac_registrarRecursoReconsideracion(listas) {
    crearComponentesRRR_Mac(listas);
    asignarEventosRRR_Mac();
    iniciarRRR_Mac();

    buscaEscogeDocumento({
        input: "#txtNumReclamoRRR_Mac",
        btn: "#btnBuscarReclamoRRR_Mac",
        tipo: TIPO_DOC_BED.RECLAMO
    });
}

function crearComponentesRRR_Mac(listas) {
    $("#tabsRRR_Mac").crearTabs({
        selects: [{
                index: 1,
                input: "#txtFundamentoRRR_Mac"
            }]
    });
    $("#btnBuscarClienteSoliRRR_Mac").button();
    $("#btnAgregarPrbRRR_Mac").button();
    $("#btnBuscarReclamoRRR_Mac").button();
    $("#btnRecargarRRR_Mac").button();
    $("#btnRegistrarRRR_Mac").button();
    $("#btnImprimirFormato8RRR_Mac").button();
    $("#btnResolucionExtemporaneoRRR_Mac").button();


    estilizaBoton("#btnBuscarClienteSoliRRR_Mac", BTN.BUSCAR);
    estilizaBoton("#btnBuscarReclamoRRR_Mac", BTN.BUSCAR);
    estilizaBoton("#btnAgregarPrbRRR_Mac", BTN.AGREGAR);
    estilizaBoton("#btnRecargarRRR_Mac", BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnRegistrarRRR_Mac", BTN.GUARDAR);
    estilizaBoton("#btnImprimirFormato8RRR_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnResolucionExtemporaneoRRR_Mac", BTN.IMPRIMIR);
    $("#btnResolucionExtemporaneoRRR_Mac").hide();

    saltoSiguiente("#txtNombresSoliRRR_Mac", "#txtApePatSoliRRR_Mac");
    saltoSiguiente("#txtApePatSoliRRR_Mac", "#txtApeMatSoliRRR_Mac");
    saltoSiguiente("#txtFundamentoRRR_Mac", "#rdSISolContrtRRR_Mac");
    saltoSiguiente("#rdSISolContrtRRR_Mac", "#rdNOSolContrtRRR_Mac");

    crearTablaPruebasRRR_Mac();
    crearTablaRecibosRRR_Mac();

    clickComponentesRRR_Mac(listas.listaTipoReclamoParticularComercialRF, listas.listaTipoReclamoParticularComercialNRF, listas.listaTipoReclamoParticularRelativoVMA);

    limitarCajaTexto("#txtPruebaRRR_Mac", 512);
    limitarCajaTexto("#txtFundamentoRRR_Mac", 2048);

    crearDialogMensajeConfirmacion("#dialog-registrarReconsideracionRRR_Mac", null, function () {
        registrarRRR_Mac();
        $("#dialog-registrarReconsideracionRRR_Mac").dialog("close");
    }, null, "&#191; DESEA REGISTRAR EL RECURSO DE RECONSIDERACION?");

    crearDialogMensajeConfirmacion("#dialog-nuevoReconsideracionRRR_Mac", null, function () {
        iniciarRRR_Mac();
        $("#txtNumReclamoRRR_Mac").focus();
        $("#dialog-nuevoReconsideracionRRR_Mac").dialog("close");
    }, null, "&#191; DESEA INGRESAR UN NUEVO RECURSO DE RECONSIDERACION?");

    var listaTipoDoc = listas.listaTipoDoc;
    //nuevo
    $(".trInstitucionSoliRRR_Mac").hide(); 
    cargaDataAutoComp([listaTipoDoc[0], listaTipoDoc[2]], "#txtIdTipoDocSoliRRR_Mac", "#txtDescTipoDocSoliRRR_Mac", "#btnBuscarClienteSoliRRR_Mac", null, 1, '9071');

    $("#btnBuscarClienteSoliRRR_Mac").click(function () {
        console.log('funcionando');
        var btn = document.getElementById("btnBuscarClienteSoliRRR_Mac").innerText;
        if (btn == "NUEVO") {
            console.log('entro nuevo');
            $("#txtIdTipoDocSoliRRR_Mac").attr("disabled", false);
            $("#txtDocSoliRRR_Mac").attr("disabled", false);
            $("#btnBuscarClienteSoliRRR_Mac").button({label: "BUSCAR"});
            $(".solicitante").val("");
        } else {
            console.log('false');
            $("#txtIdTipoDocSoliRRR_Mac").attr("disabled", true);
            $("#txtDocSoliRRR_Mac").attr("disabled", true);
            llamarUsuarioRRR_Mac($("#txtIdTipoDocSoliRRR_Mac").val(), $("#txtDocSoliRRR_Mac").val());
        }

    });


    /* YA NO SE LLENARA PROVINCIA DISTRITO PORQUE ES INNECESARIO
     
     verificarCambiosAC("#txtIdProvinciaRRR_Mac", ["#txtDescProvinciaRRR_Mac", "#txtIdDistritoRRR_Mac", "#txtDescDistritoRRR_Mac"]);
     var dataAutoSeleccionaProvinciaDistrito = {
     listaProvincias: listas.listaProvinciasGenCarg,
     usuarioProvincia: listas.usuarioProvincia,
     usuarioDistrito: listas.usuarioDistrito,
     idCompProvincia: "#txtIdProvinciaRRR_Mac",
     descCompProvincia: "#txtDescProvinciaRRR_Mac",
     idCompDistrito: "#txtIdDistritoRRR_Mac",
     descCompDistrito: "#txtDescDistritoRRR_Mac",
     idCompSiguiente: "#txtNumReclamoRRR_Mac",
     clickIguales: true
     };
     autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
     */
}

function llamarUsuarioRRR_Mac(tipoDoc, valor) {

    var data = new Object();
    data.idCliente = valor;
    data.tipoDocumento = tipoDoc;
    ajaxGeneral("buscarClientePK.htm", data, function () {
        setMensaje("#mensajeRRR_Mac", "BUSCANDO...", 1);
        $("#btnBuscarClienteCTS_Cat").button("option", "disabled", true);
        $("#btnBuscarClienteCTS_Cat").blur();
        $("#btnGuardarNuevoTitularCTS_Cat").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            var data = JSON.parse(data);
            $("#btnBuscarClienteSoliRRR_Mac").button({label: "NUEVO"});
            $("#txtDocSoliRRR_Mac").val(data.numDocSolicitante);
            console.log(data);
            llenarDatosSolicitanteRRR(data);
            //llenarDatosClienteRRR_Mac(cliente, tipoDoc);
            $("#mensajeRRR_Mac").html("<span class='lbinfo2'>CLIENTE ENCONTRADO</span>");
        }, function (msg) {
            $("#mensajeRRR_Mac").html(msg);
        }, function (msg) {
            $("#mensajeRRR_Mac").html(msg);
        });
    }, function (jqXHR, textStatus, errorThrown) {
        $("#mensajeRRR_Mac").html("<span class='lbFracaso'> " + textStatus + "</span>");
    }, function () {
    });
}

function llenarDatosSolicitanteRRR(data) {
    $("#txtIdTipoDocSoliRRR_Mac").val(data.idTipoDocSolicitante);
    $("#txtDescTipoDocSoliRRR_Mac").val(data.descTipoDocSolicitante);
    $("#txtDocSoliRRR_Mac").val(data.numDocSolicitante);
    $("#txtNombresSoliRRR_Mac").val(data.nombreCliente);
    $("#txtApePatSoliRRR_Mac").val(data.apellidoPaterno);
    $("#txtApeMatSoliRRR_Mac").val(data.apellidoMaterno);
    $("#txtTelefonoSoliRRR_Mac").val(data.telefonoCliente);
    $("#txtEmailSoliRRR_Mac").val(data.emailCliente);
}

function imprimirFormato8RRR_Mac(esExtemporaneo, boton) {
    var numRecurso = $("#lblRecReconRRR_Mac").html();
    //var datosPorExtemporaneo=getDatosPorExtemporaneo();
    if (numRecurso.length > 0) {
        setMensaje("#mensajeRRR_Mac", "GENERANDO FORMATOS...", 1);
        $.download('generarReporteFormato8Sunass.htm', 'filename=reporte&format=pdf&numRecurso=' + numRecurso + '&esExtemporaneo=' + esExtemporaneo, boton, "mensajeRRR_Mac", "GENERANDO FORMATOS...", "FORMATOS GENERADOS CORRECTAMENTE");
        setMensaje("#mensajeRRR_Mac", "FORMATOS GENERADOS CORRECTAMENTE", 2);
    } else {
        setMensaje("#mensajeRRR_Mac", "DEBE REGISTRAR UN RECURSO DE RECONSIDERACION", 3);
    }
}

function getDatosPorExtemporaneo() {

    return {
        v_id_reclamo: $("#lblNumReclamoRRR_Mac").html(),
        v_num_inscripcion: $("#lblNumInscripcionRRR_Mac").val(),
        v_dato_usuario: $.trim($("#txtNombresSoliRRR_Mac").val()) + " " + $.trim($("#txtNombresSoliRRR_Mac").val()) + " " + $.trim($("#txtApePatSoliRRR_Mac").val()),
        v_fecha_reclamo: $("#lblFechaNotificaRRR_Mac").val(),
        v_desc_provincia: $("#txtDescProvinciaRRR_Mac").val(),
        v_desc_distrito: $("#txtDescDistritoRRR_Mac").val(),
        v_desc_fecha_reso: $("#lblFechaMaxNotificaRRR_Mac").val(),
        v_anio_reso: $("#txtDocSoliRRR_Mac").val()
//        v_id_provincia: $("#txtIdProvinciaRRR_Mac").val(),
//        v_id_distrito: $("#txtIdDistritoRRR_Mac").val()
    };
}

function clickComponentesRRR_Mac(listaTipoReclamoParticularComercialRF, listaTipoReclamoParticularComercialNRF, listaTipoReclamoParticularRelativoVMA) {
    //NUNCA SE GENERARAN ESTOS EVENTOS.
    $("#rdoRelativoFactuRRR_Mac").click(function () {
        cargaDataAutoComp(listaTipoReclamoParticularComercialRF, "#txtIdTipoReclamoProblemaRRR_Mac", "#txtDescTipoReclamoProblemaRRR_Mac_Mac", "#txtFundamentoRRR_Mac");
        $("#txtIdTipoReclamoProblemaRRR_Mac").val("");
        $("#txtDescTipoReclamoProblemaRRR_Mac_Mac").val("");
        $("#txtIdTipoReclamoProblemaRRR_Mac").focus();
    });
    $("#rdoNoRelativoFactuRRR_Mac").click(function () {
        cargaDataAutoComp(listaTipoReclamoParticularComercialNRF, "#txtIdTipoReclamoProblemaRRR_Mac", "#txtDescTipoReclamoProblemaRRR_Mac_Mac", "#txtFundamentoRRR_Mac");
        $("#txtIdTipoReclamoProblemaRRR_Mac").val("");
        $("#txtDescTipoReclamoProblemaRRR_Mac_Mac").val("");
        $("#txtIdTipoReclamoProblemaRRR_Mac").focus();
    });
    $("#rdoRelativoVMARRR_Mac").click(function () {
        cargaDataAutoComp(listaTipoReclamoParticularRelativoVMA, "#txtIdTipoReclamoProblemaRRR_Mac", "#txtDescTipoReclamoProblemaRRR_Mac_Mac", "#txtFundamentoRRR_Mac");
        $("#txtIdTipoReclamoProblemaRRR_Mac").val("");
        $("#txtDescTipoReclamoProblemaRRR_Mac_Mac").val("");
        $("#txtIdTipoReclamoProblemaRRR_Mac").focus();
    });
    $("#rdoOtraTipologiaRRR_Mac").click(function () { //Por problema        
        getListaReclamoProblemaPorTipo(RECLAMO_PROBLEMA.PROBLEMA, $("#hidIdTipoProblemaRRR_Mac").val(), "#txtIdTipoReclamoProblemaRRR_Mac", "#txtDescTipoReclamoProblemaRRR_Mac_Mac", "#txtFundamentoRRR_Mac", null);
        $("#txtIdTipoReclamoProblemaRRR_Mac").val("");
        $("#txtDescTipoReclamoProblemaRRR_Mac_Mac").val("");
        $("#txtIdTipoReclamoProblemaRRR_Mac").attr("disabled", true);
    });
}

function llenarDatosClienteRRR_Mac(cliente, tipoDoc) {
    $("#txtTelCellSoliRRR_Mac").val(cliente.celularCliente);
    $("#txtTelFijoSoliRRR_Mac").val(cliente.telefonoCliente);
    if (tipoDoc === TIPO_DOCUMENTO.RUC) {
        $("#txtRazSocialSoliRRR_Mac").val(cliente.nombreCliente);
        $("#txtRazSocialSoliRRR_Mac").focus();
    } else {
        $("#txtNombresSoliRRR_Mac").val(cliente.nombreCliente);
        $("#txtApePatSoliRRR_Mac").val(cliente.apellidoPaterno);
        $("#txtApeMatSoliRRR_Mac").val(cliente.apellidoMaterno);
        $("#txtIdCompRegRRR_Mac").focus();
    }
}

function asignarEventosRRR_Mac() {

    saltoSiguiente("#txtNumReclamoRRR_Mac", "#btnBuscarReclamoRRR_Mac", 'num');
    saltoSiguiente("#txtPruebaRRR_Mac", "#btnAgregarPrbRRR_Mac");

    $("#btnRecargarRRR_Mac").click(function () {
        $("#dialog-nuevoReconsideracionRRR_Mac").dialog("open");
    });
    $("#btnRegistrarRRR_Mac").click(function () {
        if (!esExtemporaneo)
            verificarDatosRRR_Mac();
        else {
            if (!validarFichaSolicitanteRRR_Mac())
                return;
            $("#dialog-registrarReconsideracionRRR_Mac").dialog("open");
        }
    });
    $("#btnAgregarPrbRRR_Mac").click(function () {
        agregarPruebaRRR_Mac();
    });

    $("#btnImprimirFormato8RRR_Mac").click(function () {
        imprimirFormato8RRR_Mac(esExtemporaneo, "btnImprimirFormato8RRR_Mac");
    });

    $("#btnResolucionExtemporaneoRRR_Mac").click(function () {
        imprimirFormato8RRR_Mac(esExtemporaneo, "btnResolucionExtemporaneoRRR_Mac");
    });
    $("#btnBuscarReclamoRRR_Mac").click(function () {
        var numReclamo = $("#txtNumReclamoRRR_Mac").val();
        if (numReclamo.length == 0) {
            setMensaje("#mensajeRRR_Mac", "CAMPO FALTANTE: NUMERO DE RECLAMO", 2);
            $("#txtNumReclamoRRR_Mac").focus();
            return;
        }
        buscarReclamoRRR_Mac();
    });

    $("#chkSolAPuroDerRRR_Mac").change(function () {
        if ($("#chkSolAPuroDerRRR_Mac").is(":checked")) {
            $("#txtPruebaRRR_Mac").attr("disabled", true);
            $("#btnAgregarPrbRRR_Mac").button('option', 'disabled', true);
        } else
        {
            $("#txtPruebaRRR_Mac").attr("disabled", false);
            $("#btnAgregarPrbRRR_Mac").button('option', 'disabled', false);
        }
    });
}

function agregarPruebaRRR_Mac() {
    var prueba = $("#txtPruebaRRR_Mac").val();
    if (prueba.length == 0) {
        setMensaje("#mensajeRRR_Mac", "INGRESE PRUEBA", 3);
        $("#txtPruebaRRR_Mac").focus();
        return;
    }

    var data = $(listaPruebasRRR_Mac).getGridParam('data');
    var nextIndex = 1 + data.length;
    var btnEliminar = "<button class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick='delPruebaRRR_Mac(" + nextIndex + ")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    var obj = {
        id: nextIndex,
        descripcion: prueba.toUpperCase(),
        eliminar: btnEliminar,
        reclamo: false
    };
    data.push(obj);
    $(listaPruebasRRR_Mac).setDataJQrid(data);
    $("#txtPruebaRRR_Mac").val("");
    $("#txtPruebaRRR_Mac").focus();
}

function delPruebaRRR_Mac(id) {
    $(listaPruebasRRR_Mac).delRowData(id);
    $(listaPruebasRRR_Mac).trigger('reloadGrid');
    $("#txtPruebaRRR_Mac").focus();
}



function activarComponentesRRR_Mac(puedeRequerirInspeccion) {
    $('#tabsRRR_Mac').tabs({
        disabled: []
    });    
    adcoui("#btnRegistrarRRR_Mac", false);
    adcoui("#btnBuscarClienteSoliRRR_Mac", false);
    // adco("#txtIdTipoDocSoliRRR_Mac", true);
    adco("#txtDescTipoDocSoliRRR_Mac", false);
    adco(".clDatCliSoliRRR_Mac", false);
    // adco("#txtDocSoliRRR_Mac", true);
    radco("#txtDocSoliRRR_Mac", false);
    mdch("#rdSISolInspRRR_Mac", false);
    mdch("#rdNOSolInspRRR_Mac", false);
    if (puedeRequerirInspeccion == true) {
        //$("#trSolInspIntExtRRR_Mac").show();       
        $("#trSolInspIntExtRRR_Mac").hide();
        $("#hSolInsRRR_Mac").val(true);
    } else {
        $("#trSolInspIntExtRRR_Mac").hide();
        $("#hSolInsRRR_Mac").val(false);
    }
}

function buscarReclamoRRR_Mac() {
    var url = "buscarDatosReclamoParaReconsideracion.htm";
    var numReclamo = $("#txtNumReclamoRRR_Mac").val();
    var exito = false;
    ajaxGeneral(url, {
        numReclamo: numReclamo,
        idTipoPlataformaT: TIPO_PLATAFORMA.SISGECO
    }, function () {
        adcoui("#btnBuscarReclamoRRR_Mac", !exito);
        setMensaje("#mensajeRRR_Mac", "BUSCANDO RECLAMO...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            var dataJSON = JSON.parse(data);
            exito = true;
            activarComponentesRRR_Mac(dataJSON.puedeRequerirInspeccion);
            asignarDatosRRR_Mac(dataJSON);
            llenarTablaPruebasRRR_Mac(dataJSON.listaPruebasReclamo);
            llenarTablaRRR_Mac(dataJSON.listaReciboDeReclamo);
            $("#txtHHFechaHoraInicioAtencionRRR_Mac").val(dataJSON.fechaHoraInicioAtencion);
            adco("#txtIdTipoDocSoliRRR_Mac", false);
            adco("#txtDocSoliRRR_Mac", false);
            setMensaje("#mensajeRRR_Mac", mensaje, 2);
        }, function (mensaje) {
            setMensaje("#mensajeRRR_Mac", mensaje, 3);
        }, function (mensaje) {
            setMensaje("#mensajeRRR_Mac", mensaje, 4);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeRRR_Mac", errorThrow, 4);
    }, function () {
        adcoui("#btnBuscarReclamoRRR_Mac", !exito);
        adcoui("#btnRegistrarRRR_Mac", exito);
        adcoui("#btnBuscarClienteSoliRRR_Mac", exito);
        if (exito !== true) {
            $("#txtNumReclamoRRR_Mac").focus();
        } else {
            $("#txtIdTipoDocSoliRRR_Mac").focus();
        }
    });
}

function getDataPostRRR_Mac() {

    var dataListCompleta = $(listaPruebasRRR_Mac).getGridParam('data');
    var dataList = [];
    if (!$("#chkSolAPuroDerRRR_Mac").is(":checked"))
        for (var i in dataListCompleta) {
            if (dataListCompleta[i].reclamo === false) {
                dataList.push(dataListCompleta[i].descripcion);
            }
        }
    return {
//        idProvincia: $("#txtIdProvinciaRRR_Mac").val(),
//        idDistrito: $("#txtIdDistritoRRR_Mac").val(),
        idTipoPlataformaT: TIPO_PLATAFORMA.SISGECO,
        numReclamo: $("#lblNumReclamoRRR_Mac").html(),
        numDoc: $("#txtDocSoliRRR_Mac").val(),
        nombres: $("#txtNombresSoliRRR_Mac").val(),
        apellidoPaterno: $("#txtApePatSoliRRR_Mac").val(),
        apellidoMaterno: $("#txtApeMatSoliRRR_Mac").val(),
        idTipoDoc: $("#txtIdTipoDocSoliRRR_Mac").val(),
        razSocial: $("#txtRazSocialSoliRRR_Mac").val(),
        telefono:$("#txtTelefonoSoliRRR_Mac").val(),
        email:$("#txtEmailSoliRRR_Mac").val(),
        pruebas: JSON.stringify(dataList),
        fechaNotifica: $("#lblFechaNotificaRRR_Mac").html(),
        fechaMaxNotifica: $("#lblFechaMaxNotificaRRR_Mac").html(),
        fundamento: $("#txtFundamentoRRR_Mac").val(),
        idTipoReclamoProblema: $("#txtIdTipoReclamoProblemaRRR_Mac").val(),
        resImpug: $("#lblResImpugRRR_Mac").html(),
        solContrst: (esExtemporaneo) ? 'null' : valch("#rdSISolContrtRRR_Mac"), //siempre false
        solInspeccion: $("#hSolInsRRR_Mac").val() === "true" ? valch("#rdSISolInspRRR_Mac") : null,
        flagSolicituDePuroDerecho: (esExtemporaneo) ? 'null' : $("#chkSolAPuroDerRRR_Mac").is(":checked"),
        esExtemporaneo: esExtemporaneo,
        numDiasExtemporaneo: (esExtemporaneo) ? $("#hidNumDiasExtemporaneoRRR_Mac").val() : '0',
        fechaHoraInicioAtencion: $("#txtHHFechaHoraInicioAtencionRRR_Mac").val()
    };
}
//O que otros programas quisieran ver en ese horario. Opinen gente...
function verificarDatosRRR_Mac() {

    if (!validarFichaSolicitanteRRR_Mac())
        return;
    /* La validacion de la ficha SOLICITANTE en validarFichaSolicitanteRRR_Mac()
     campos =[];
     var idTipoDoc = $("#txtIdTipoDocSoliRRR_Mac").val();
     campos.push({
     id:"#txtIdTipoDocSoliRRR_Mac",
     descripcion:"TIPO_DOCUMENTO"
     },{
     id:"#txtDocSoliRRR_Mac",
     descripcion:"NUMERO_DOCUMENTO"
     });
     if(idTipoDoc == "2"){
     campos.push({
     id:"#txtRazSocialSoliRRR_Mac",
     descripcion:"RAZON_SOCIAL"
     });
     }else{
     campos.push({
     id:"#txtNombresSoliRRR_Mac",
     descripcion:"NOMBRES"
     },{
     id:"#txtApePatSoliRRR_Mac",
     descripcion:"APELLIDO_PATERNO"
     },{
     id:"#txtApeMatSoliRRR_Mac",
     descripcion:"APELLIDO_MATERNO"
     });
     }
     
     mensaje = evaluarCamposVacios(campos);
     if(mensaje.length >0){
     setMensaje("#mensajeRRR_Mac", "CAMPOS FALTANTES EN SOLICITANTE: "+ mensaje, 3);
     $("#tabsRRR_Mac").tabs({
     selected: 0
     });    
     return;
     }
     */
    campos = [];
    campos.push({
        id: "#txtIdTipoReclamoProblemaRRR_Mac",
        descripcion: "TIPO_RECLAMO"
    }, {
        id: "#txtFundamentoRRR_Mac",
        descripcion: "FUNDAMENTO"
    });

    mensaje = evaluarCamposVacios(campos);
    if (mensaje.length > 0) {
        setMensaje("#mensajeRRR_Mac", "CAMPOS FALTANTES EN RECURSO: " + mensaje, 3);
        $("#tabsRRR_Mac").tabs({
            selected: 1
        });
        return;
    }
    var siSolContrt = valch("#rdSISolContrtRRR_Mac");
    var noSolContrt = valch("#rdNOSolContrtRRR_Mac");
    if (siSolContrt === false && noSolContrt === false) {
        setMensaje("#mensajeRRR_Mac", "DEBE ELEGIR OPCION SI EL RECLAMANTE SOLICITA CONTRASTACION O NO", 3);
        $("#tabsRRR_Mac").tabs({
            selected: 1
        });
        return;
    }

    /*var puedeSolicitarInspeccion = $("#hSolInsRRR_Mac").val();
     if(puedeSolicitarInspeccion=="true"){
     var siSolInsp= valch("#rdSISolInspRRR_Mac");
     var noSolInsp= valch("#rdNOSolInspRRR_Mac");
     if(siSolInsp === false && noSolInsp===false){        
     setMensaje("#mensajeRRR_Mac", "DEBE ELEGIR OPCION SI EL RECLAMANTE SOLICITA INSPECCION O NO", 3);
     $("#tabsRRR_Mac").tabs({
     selected: 1
     });    
     return;
     }
     }*/
    if (!$("#chkSolAPuroDerRRR_Mac").is(":checked")) {
        var dataListCompleta = $(listaPruebasRRR_Mac).getGridParam('data');
        var dataList = [];
        for (var i in dataListCompleta) {
            if (dataListCompleta[i].reclamo === false) {
                dataList.push(dataListCompleta[i].descripcion);
            }
        }
        if (dataList.length === 0) {
            setMensaje("#mensajeRRR_Mac", "DEBE INGRESAR AL MENOS UNA PRUEBA", 3);
            $("#tabsRRR_Mac").tabs({
                selected: 2
            });
            return;
        }
    }

    $("#dialog-registrarReconsideracionRRR_Mac").dialog("open");
}
function validarFichaSolicitanteRRR_Mac() {
    var campos = [];
    var idTipoDoc = $("#txtIdTipoDocSoliRRR_Mac").val();

    //    NO SERA NECESARIO SELECCIONAR PORINCIA DISTRITO

//    campos.push({
//        id: "#txtIdProvinciaRRR_Mac",
//        descripcion: "PROVINCIA"
//    }, {
//        id: "#txtIdDistritoRRR_Mac",
//        descripcion: "DISTRITO"
//    });

    var mensaje = evaluarCamposVacios(campos);
    if (mensaje.length > 0) {
        setMensaje("#mensajeRRR_Mac", "CAMPOS FALTANTES: " + mensaje, 3);
        $("#tabsRRR_Mac").tabs({
            selected: 0
        });
        return;
    }

    campos.push({
        id: "#txtIdTipoDocSoliRRR_Mac",
        descripcion: "TIPO_DOCUMENTO"
    }, {
        id: "#txtDocSoliRRR_Mac",
        descripcion: "NUMERO_DOCUMENTO"
    });
    if (idTipoDoc === TIPO_DOCUMENTO.RUC) {
        campos.push({
            id: "#txtRazSocialSoliRRR_Mac",
            descripcion: "RAZON_SOCIAL"
        });
    } else {
        campos.push({
            id: "#txtNombresSoliRRR_Mac",
            descripcion: "NOMBRES"
        }, {
            id: "#txtApePatSoliRRR_Mac",
            descripcion: "APELLIDO_PATERNO"
        }, {
            id: "#txtApeMatSoliRRR_Mac",
            descripcion: "APELLIDO_MATERNO"
        });
    }

    mensaje = evaluarCamposVacios(campos);
    if (mensaje.length > 0) {
        setMensaje("#mensajeRRR_Mac", "CAMPOS FALTANTES EN SOLICITANTE: " + mensaje, 3);
        $("#tabsRRR_Mac").tabs({
            selected: 0
        });
        return false;
    }
    return true;
}
function registrarRRR_Mac() {
    var dataPost = getDataPostRRR_Mac();
    var url = "registrarRecursoReconsideracion.htm";
    var exito = false;
    ajaxGeneral(url, dataPost, function () {
        adcoui("#btnRegistrarRRR_Mac", false);
        setMensaje("#mensajeRRR_Mac", "REGISTRANDO RECURSO DE RECONSIDERACION...", 1);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            exito = true;
            setMensaje("#mensajeRRR_Mac", mensaje, 2);
            $("#lblRecReconRRR_Mac").html(data);
            if (esExtemporaneo) {
                $("#btnResolucionExtemporaneoRRR_Mac").button('option', 'disabled', false);
                adcoui("#btnImprimirFormato8RRR_Mac", false);
            } else {
                $("#btnResolucionExtemporaneoRRR_Mac").button('option', 'disabled', true);
                adcoui("#btnImprimirFormato8RRR_Mac", true);
            }

        }, function (mensaje) {
            setMensaje("#mensajeRRR_Mac", mensaje, 3);
        }, function (mensaje) {
            setMensaje("#mensajeRRR_Mac", mensaje, 4);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeRRR_Mac", errorThrow, 4);
    }, function () {
        adcoui("#btnRegistrarRRR_Mac", !exito);
    });
}

function llenarTablaPruebasRRR_Mac(listaPruebasReclamo) {
    var newLista = [];
    for (var i in listaPruebasReclamo) {
        var obj = {
            id: i,
            descripcion: listaPruebasReclamo[i],
            eliminar: "RECLAMO",
            reclamo: true
        };
        newLista.push(obj);
    }

    $(listaPruebasRRR_Mac).setDataJQrid(newLista);
}

function asignarDatosRRR_Mac(data) {

    $("#lblRecReconRRR_Mac").html("");
    $("#lblNumInscripcionRRR_Mac").html(data.numInscripcion);
    $("#lblFechaNotificaRRR_Mac").html(data.fechaNotifica);
    $("#lblNumReclamoRRR_Mac").html(data.numReclamo);
    $("#lblResImpugRRR_Mac").html(data.numResolucionInpugnacion);
    $("#lblFechaMaxNotificaRRR_Mac").html(data.fechaMaxNotificaResol);
    $("#lblSolicitanteRRR_Mac").html(data.numDocSolicitante + " - " + data.nombreSolicitante);
    $("#lblEstadoReclamoRRR_Mac").html(data.descEstadoReclamo);
    $("#lblTipoProblemaRRR_Mac").html(data.idTipoReclamoProblema + " - " + data.descTipoReclamoProblema);
    $("#lblNumNegociacionRRR_Mac").html(data.numNegociacion);
    $("#lblDNINegociadorRRR_Mac").html(data.dniNegociador);
    $("#lblFechaResolucionRRR_Mac").html(data.fechaProceso);
    $("#hidNumDiasExtemporaneoRRR_Mac").val(data.numDiasExtemporaneo);
    $("#hidIdTipoProblemaRRR_Mac").val(data.idTipoProblemaT);
    //nuevos cambios reconsideraciones
    llenarDatosSolicitanteRRR(data);

    $("#btnBuscarClienteSoliRRR_Mac").button({label: "NUEVO"});
    //
    esExtemporaneo = data.esExtemporaneo;
    var numDiasExtemporaneo = data.numDiasExtemporaneo;
    //var diasExtemp=data.numDiasTranscToReconsideracion-(NUMERODIASMAXIMOPARANOTIFICARRESOLUCION+NUMERODIASMAXIMOPARAPRESENTARRECONSIDERACION);
    if (numDiasExtemporaneo > 0) {
        $("#txtFundamentoRRR_Mac").val("LA PRESENTACI\xd3N DEL RECURSO DEVIENE EN EXTEMPORANEO POR HABERSE EXCEDIDO EL PLAZO DESDE LA FECHA DE NOTIFICACI\xd3N DE LA RESOLUCI\xd3N IMPUGNADA HASTA LA FECHA DE PRESENTACI\xd3N DEL RECURSO HAN TRANSCURRIDO " + numDiasExtemporaneo + " D\xcdA(S)");
        $(".tdOculto").show();
        $("#lblNumDiasTranscToReconsideracionRRR_Mac").html(data.numDiasTranscToReconsideracion + " D\xcdA(S)");
        $("#lblNumDiasExtemporaneidadRRR_Mac").html(numDiasExtemporaneo + " D\xcdA(S)");
    } else
        $(".tdOculto").hide();

    if (data.idTipoReclamoT === TIPO_RECLAMO.PARTICULAR_RELATIVO_VMA) {//
        $("#rdoRelativoVMARRR_Mac").click();
        $("#rdoRelativoVMARRR_Mac").attr("checked", true);

    } else {
        if (data.idTipoReclamoT === TIPO_RECLAMO.PARTICULAR_COMERCIAL_RF) {
            $("#rdoRelativoFactuRRR_Mac").click();
            $("#rdoRelativoFactuRRR_Mac").attr("checked", true);
        } else {//PARA CUANDO SON RECLAMOS POR PROBLEMA
            $("#rdoOtraTipologiaRRR_Mac").click();
            $("#rdoOtraTipologiaRRR_Mac").attr("checked", true);
        }
    }
    asignarValorAC("#txtIdTipoReclamoProblemaRRR_Mac", "#txtDescTipoReclamoProblemaRRR_Mac_Mac", data.idTipoReclamoProblema);

    if (esExtemporaneo) {
        $('#tabsRRR_Mac').tabs({
            disabled: [1, 2, 3]
        });
        //$(".clDocCliSoliRRR_Mac").attr("disabled",true);
        $("#btnBuscarClienteSoliRRR_Mac").attr("disabled", true);
        $("#btnResolucionExtemporaneoRRR_Mac").show();
        $("#btnResolucionExtemporaneoRRR_Mac").button('option', 'disabled', true);
        $("#btnImprimirFormato8RRR_Mac").hide();
    } else {
        $('#tabsRRR_Mac').tabs({
            disabled: []
        });
        $(".clDocCliSoliRRR_Mac").attr("disabled", false);
        $("#btnBuscarClienteSoliRRR_Mac").attr("disabled", false);
        $("#btnResolucionExtemporaneoRRR_Mac").hide();
        $("#btnImprimirFormato8RRR_Mac").show();
    }
}

function iniciarRRR_Mac() {
    esExtemporaneo = false;
    if ($("#chkSolAPuroDerRRR_Mac").is(":checked")) {
        $("#chkSolAPuroDerRRR_Mac").attr("checked", false);
        $("#txtPruebaRRR_Mac").attr("disabled", false);
        $("#btnAgregarPrbRRR_Mac").button('option', 'disabled', false);
    }
    adcoui("#btnRegistrarRRR_Mac", false);
    adcoui("#btnImprimirFormato8RRR_Mac", false);
    adcoui("#btnBuscarClienteSoliRRR_Mac", false);
    adcoui("#btnBuscarReclamoRRR_Mac", true);
    $('#tabsRRR_Mac').tabs("option", "selected", 0);
    $('#tabsRRR_Mac').tabs({
        disabled: [0, 1, 2, 3]
    });
    $("#hidIdTipoProblemaRRR_Mac").val("");
    $("#tablaDatosRRR_Mac label").html("");
    $("#tabsRRR_Mac").find(":input").each(function () {
        $(this).val($(this).defaultValue);
    });
    $("#rdSISolContrtRRR_Mac").removeAttr("checked");
    $("#rdNOSolContrtRRR_Mac").removeAttr("checked");

    adco("#txtIdTipoDocSoliRRR_Mac", false);
    adco("#txtDescTipoDocSoliRRR_Mac", false);
    adco("#txtDocSoliRRR_Mac", false);
    adco(".clDatCliSoliRRR_Mac", false);

    $(".tdOculto").hide();
    $(listaPruebasRRR_Mac).clearGridData();
    setMensaje("#mensajeRRR_Mac", "INGRESE DATOS DE SOLICITANTE, RECURSO Y PRUEBAS PARA REGISTRAR RECONSIDERACIONs", 1);
    //$("#rdoRelativoFactuRRR_Mac").click();--ahora tambien se consideras reclamos por VMA
}

function llenarTablaRRR_Mac(recibos) {
    for (var i in recibos) {
        recibos[i].id = recibos[i].idCorrRecFac;
        recibos[i].montoTotal = Number(recibos[i].montoTotal).toFixed(2);
        recibos[i].reciboFact = recibos[i].codigoRecibo;
        recibos[i].estado = recibos[i].descEstadoReciboT;
        recibos[i].periodoFact = recibos[i].anioFacturacion + "-" + (recibos[i].mesFacturacion < 10 ? "0" + recibos[i].mesFacturacion : recibos[i].mesFacturacion);
        recibos[i].estadoOriginal = recibos[i].descEstadoOriginalReciboT;
        //VolumenFacturado se agrega autom�ticamente por tener mismo nombre atributo y columna
    }
    var cant = recibos.length - 1;
    $(tablaRecibosRRR_Mac).setDataJQrid(recibos);
    $(tablaRecibosRRR_Mac).setSelection(cant, true);
}

function crearTablaPruebasRRR_Mac() {
    jQuery(listaPruebasRRR_Mac).jqGrid({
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
        pager: "#plistaPruebasRRR_Mac",
        viewrecords: true
    });
}

function crearTablaRecibosRRR_Mac() {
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
            width: 150, //90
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
        }];
    var data = [];
    jQuery(tablaRecibosRRR_Mac).jqGrid({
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
        pager: "#pListRecibosRRR_Mac",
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
    $(tablaRecibosRRR_Mac + " .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative",
        "margin": "0em",
        padding: "0",
        "overflow-x": "hidden",
        "overflow-y": "visible",
        "text-align": "left"
    });
    $(tablaRecibosRRR_Mac).setSelection(9, false);
    $(tablaRecibosRRR_Mac).resetSelection(9);
    $.addBtnImprimir(tablaRecibosRRR_Mac);
    $("#gbox_listRecibosRRR_Mac").addClass("centro");
}
