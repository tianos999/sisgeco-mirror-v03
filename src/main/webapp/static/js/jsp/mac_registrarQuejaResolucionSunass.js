var tieneFundado = 0;
var tieneInfundado_Nulidad = 0;
var tablaReFacRRQ_Mac = "#listDetalleRRQ_Mac";
var tablaNotasRRQ_Mac = "#listNotasRRQ_Mac";

var recibosNotaRQ_Mac = [];

function  inicializa_mac_registrarQuejaResolucionSunass() {
    crearComponentesCRQ_Mac();
    recibosNotaRQ_Mac = [];
    $("#btnBuscarMacResolQueja").button();
    $("#btnImprimirRQRS_Mac").button();
    estilizaBoton("#btnBuscarMacResolQueja", BTN.BUSCAR);
    estilizaBoton("#btnImprimirRQRS_Mac", BTN.IMPRIMIR);
    saltoSiguiente("#txtNumRecPro_mac", "#btnBuscarMacResolQueja");
    setMensaje("#mensajeRQRS_Mac", "INGRESE N&Uacute;MERO DE RECLAMO DE RESOLUCI&Oacute;N DE SUNASS", BTN.BUSCAR);
    $("#btnRegistrarRQRS_Mac").button();
    estilizaBoton("#btnAgregarAQ_Mac", BTN.AGREGAR);
    estilizaBoton("#btnRegistrarRQRS_Mac", BTN.GUARDAR);
    $("#btnRegistrarRQRS_Mac").click(function () {
        validarDatosQuejaResolucion();
    });

    jQuery("#tablaDescripcionRQ_Mac").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit: 'clientArray',
        height: 'auto',
        rownumbers: true,
        width: 650,
        rowNum: 5,
        rowList: [5, 10],
        caption: "LISTA DE DESCRIPCIONES",
        colNames: ['Numero', 'Articulo', 'Estado', 'Descripcion'],
        colModel: [
            {
                name: 'id',
                index: 'id',
                width: 2,
                sorttype: "int",
                align: 'center',
                hidden: true
            },
            {
                name: 'articulo',
                index: 'articulo',
                width: 30,
                align: 'left'
            },
            {
                name: 'estado',
                index: 'estado',
                width: 30,
                align: 'left'
            },
            {
                name: 'descripcion',
                index: 'descripcion',
                width: 20,
                align: 'left'
            }
        ],
        pager: "#ptablaDescripcionRQ_Mac",
        viewrecords: true
    });

    //listAllEstadoArticulos_CASQ_Mac();
    //cargarEstadosArticulo_CASQ_Mac();
    $("#txtNumRecPro_mac").focus();
    cargaDataAutoComp(listaSalasSunass, "#txtIdTipoSalaRQRS_Mac", "#txtDescTipoSalaRQRS_Mac", "#txtFechaEmisionRQRS_Mac", function () {
        $("#txtFechaEmisionRQRS_Mac").focus();
    }, 1, '9026');

}

function crearComponentesCRQ_Mac() {
    $("#tabsCRQ_Mac").crearTabs({
        selects: [{
                index: 1,
                input: "#txtNumeroASQ_Mac"
            }]
    });

    crearDialogMensajeConfirmacion("#dialog-detalleReciboQRS_Mac", function () {
        var idCorrRecFac = $("#txtHIdCorrRecFacQRS_Mac").val();
        var codigo = $("#txtHCodigoFacRQ_Mac").val();
        setMensaje("#mensajeReciboRQ_Mac", "BUSCANDO RECIBO " + codigo, 1);
        var flag = false;
        $.each(recibosNotaRQ_Mac, function () {
            if (this.idCorrRecFac == idCorrRecFac) {
                var conceptosTemp = [];
                for (var j in this.dataConceptos) {
                    conceptosTemp.push(this.dataConceptos[j]);
                }
                llenarTablaConceptosQRS_Mac(conceptosTemp);
                setMensaje("#mensajeReciboRQ_Mac", "RECIBO " + this.recibo + " ENCONTRADO", MSG.INFO2);
                flag = true;
                return;
            }
        });
        if (flag === false) {
            obtenerReciboQRS_Mac(idCorrRecFac, codigo);
        }
    }, function () {
        var dataConceptos = $("#listNotasRRQ_Mac").getGridParam('data');
        var conceptos = [];

        $.each(dataConceptos, function () {
            if (this.numServicio != P_TOT && this.numServicio != P_DIF) {
                conceptos.push(this);
            }
        });
        var tieneContenidoMixto = contenidoMixtoParaNota(conceptos);
        if (tieneContenidoMixto) {
            setMensaje("#mensajeReciboRQ_Mac", "LA NOTA NO PUEDE SER MIXTA. DEBE SER DE CR\xC9DITO O D\xC9BITO.", MSG.FRACASO);
            return;
        } else {
            setMensaje("#msjRQ_Mac", "", MSG.INFO2);
        }
        var recibo = {
            idCorrRecFac: $("#txtHIdCorrRecFacQRS_Mac").val(),
            recibo: $("#txtHCodigoFacRQ_Mac").val(),
            dataConceptos: conceptos,
            estado: $("#txtHResultadoNotaRQ_Mac").val(),
            total: $("#listNotasRRQ_Mac").getCell(P_TOT, 'nuevoMonto'),
            totalNota: $("#listNotasRRQ_Mac").getCell(P_DIF, 'nuevoMonto')
        };
        var flag = false;
        rec:
            for (var i in recibosNotaRQ_Mac) {
            if (recibosNotaRQ_Mac[i].idCorrRecFac == recibo.idCorrRecFac) {
                conc:
                        for (var j in recibosNotaRQ_Mac[i].dataConceptos) {
                    for (var k in recibo.dataConceptos) {
                        if (recibosNotaRQ_Mac[i].dataConceptos[j].idCorrRecFac == recibo.dataConceptos[k].idCorrRecFac) {
                            recibosNotaRQ_Mac[i].dataConceptos[j].nuevoMonto = recibo.dataConceptos[k].nuevoMonto;
                            continue conc;
                        }
                    }
                }
                recibosNotaRQ_Mac[i].estado = recibo.estado;
                flag = true;
                break rec;
            }
        }

        if (flag === false) {
            recibosNotaRQ_Mac.push(recibo);
        }
        $(tablaReFacRRQ_Mac).setCell(recibo.idCorrRecFac, 'nuevoMonto', recibo.total);
        $(tablaReFacRRQ_Mac).setCell(recibo.idCorrRecFac, 'montoNota', recibo.totalNota);
        var nuevoMonto = $.trim(recibo.total);
        var montoFacturado = $(tablaReFacRRQ_Mac).getCell(recibo.idCorrRecFac, 'montoTotal');
        if (Number(nuevoMonto) >= Number(montoFacturado))
            setMensaje("#msjRQ_Mac", "NO SE REBAJ\xd3 EL MONTO A PAGAR DEL RECIBO.", 3);
        else
            setMensaje("#msjRQ_Mac", "", 0);
        $("#dialog-detalleReciboQRS_Mac").dialog('close');
    }, function () {
        $("#dialog-detalleReciboQRS_Mac").dialog('close');
    }, "", 730, 400, null, null, false, "IMPORTES DEL RECIBO");
}

function after_mac_registrarQuejaResolucionSunass() {
    $("#btnBuscarMacResolQueja").click(function () {
        buscarQuejaResolucion();
    });
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarRQRS_mac", null, function () {
        registrarQuejaResolucionSunass();
    }, null, "&#191; DESEA GUARDAR QUEJA RESOLUCION DE SUNASS  ?");

    $("#txtFechaEmisionRQRS_Mac").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        onSelect: function (dateText, inst) {
        }
    });
    $("#txtFechaRecepcionRQRS_Mac").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        onSelect: function (dateText, inst) {
        }
    });

    $("#rdoReclamoRQRS_Mac").click(function () {
        setMensaje("#lblNumReclamoProblema", "N\xDAMERO RECLAMO", 0);
        setMensaje("#mensajeRQRS_Mac", "INGRESE N\xDAMERO RECLAMO", 1);
        setMensaje("#lblNumPro", "N&#176 de reclamo", 4);
        setMensaje("#lblfechaPR", "Fecha de reclamo", 4);
    });
    $("#rdoProblemaRQRS_Mac").click(function () {
        setMensaje("#etiquetaRP", "Datos problema", 0);
        setMensaje("#lblNumReclamoProblema", "N\xDAMERO PROBLEMA", 0);
        setMensaje("#mensajeRQRS_Mac", "INGRESE N\xDAMERO PROBLEMA", 1);
        setMensaje("#lblNumPro", "N&#176 de problema", 4);
        setMensaje("#lblfechaPR", "Fecha de problema", 4);
    });

    saltoSiguiente("#txtNumeroASQ_Mac", "#txtAnioASQ_Mac");
    saltoSiguiente("#txtAnioASQ_Mac", "#txtIdTipoSalaRQRS_Mac");
    saltoSiguiente("#txtIdTipoSalaRQRS_Mac", "#txtFechaEmisionRQRS_Mac");
    saltoSiguiente("#txtFechaEmisionRQRS_Mac", "#txtFechaRecepcionRQRS_Mac");
    saltoSiguiente("#txtFechaRecepcionRQRS_Mac", "#txtVistoRQRS_Mac");
    saltoSiguiente("#txtVistoRQRS_Mac", "#txtMateriaControvertidaRQRS_Mac");
    saltoSiguiente("#txtMateriaControvertidaRQRS_Mac", "#txtAnalisisRQRS_Mac");
    saltoSiguiente("#txtAnalisisRQRS_Mac", "#txtObservacionASQ_Mac");
    saltoSiguiente("#txtObservacionASQ_Mac", "#btnRegistrarRQRS_Mac");
    $("#btnImprimirRQRS_Mac").click(function () {
        var numQueja = $("#hidNumQuejaRQRS_Mac").val();
        $.download('imprimirQuejaResolucionSunass.htm', 'filename=reporte&format=pdf&idCorrQueja=' + numQueja, "btnImprimirRQRS_Mac", "mensajeRQRS_Mac", "DESCARGANDO RESOLUCI&Oacute;N DE SUNASS",
                "RESOLUCI&Oacute;N GENERADA CORRECTAMENTE", "OCURRI&Oacute; UN ERROR AL DESCARGAR QUEJA RESOLUCION DE SUNASS");
    });

}

function buscarQuejaResolucion() {
    var valor = $("#txtNumRecPro_mac").val();
    var eval = evaluarCamposVacios([
        {
            id: "#txtNumRecPro_mac",
            descripcion: "NUMERO_RECLAMO_PROBLEMA"
        }
    ]);

    if (eval.length != 0) {
        setMensaje("#mensajeRQRS_Mac", "FALTAN CAMPOS: " + eval, 3);
        $("#txtNumRecPro_mac").focus();
        return;
    }
    ($("#rdoReclamoRQRS_Mac").is(":checked")) ? buscarDatosQuejaResolucion('R', valor) : buscarDatosQuejaResolucion('P', valor);
    $("#btnImprimirRQRS_Mac").button("option", "disabled", true);
}

function buscarDatosQuejaResolucion(tipo, valor) {
    var dataPost = {
        idProblemaReclamo: valor,
        tipoProblemaReclamo: tipo
    };
    var exito = false;
    ajaxGeneral("buscarDatosRegistroResolucionSunass.htm", dataPost, function () {
        limpiarDatosRARS_Mac();
        habilitarInputsRQA(false);
        $("#btnRegistrarRQRS_Mac").button("option", "disabled", true);
        setMensaje("#mensajeRQRS_Mac", "BUSCANDO RESOLUCION DE QUEJA...", 1);        
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            exito = true;
            setMensaje("#mensajeRQRS_Mac", mensaje, 2);
            var dat = JSON.parse(data);
            console.log(dat);
            $("#hidNumQuejaRQRS_Mac").val(dat.idCorrQueja);
            $("#lblNumQuejaRQRS_Mac").text(dat.idCorrQueja);
            $("#lblFechaQuejaRQRS_Mac").text(dat.fechaQueja);
            (dat.suministro == null ? "" : $("#lblSuministroRQRS_Mac").text(dat.suministro));
            $("#lblNumeroReclamoProblemaRQRS_Mac").text(dat.idCorrProblemaReclamo);
            $("#lblFechaReclamoProblemaRQRS_Mac").text(dat.fechaProblemaReclamo);
            $("#lblClienteRQRS_Mac").text(dat.solicitante);
            $("#lblDniClienteRQRS_Mac").text(dat.dniSolicitante);
            $("#lblEmailClienteRQRS_Mac").text(dat.email);
            $("#hidTipoDocumentoQuejaRQRS_Mac").val(dat.tipoDocumentoQueja);
            habilitarInputsRQA(true);
            $(".input_text_RRQRS_MAC").attr("disabled", false);
            $("#btnAgregarAQ_Mac").button("option", "disabled", !exito);
            $("#btnRegistrarRQRS_Mac").button("option", "disabled", !exito);

            var arrayRecibos = new Array();
            var listaRecibos = dat.listaReciboDeReclamo;
            for (var i in listaRecibos) {
                var objectRecibos = new Object();
                objectRecibos.id = listaRecibos[i].idCorrRecFac;
                objectRecibos.tipoDocumentoPago = listaRecibos[i].tipoDocumentoPago;
                objectRecibos.corrRecibo = listaRecibos[i].idCorrRecFac;
                objectRecibos.codigoRecibo = listaRecibos[i].codigoRecibo;
                objectRecibos.descEstadoReciboT = listaRecibos[i].descEstadoReciboT;
                objectRecibos.periodoFact = listaRecibos[i].mesFacturacion + " - " + listaRecibos[i].anioFacturacion;
                objectRecibos.anioFacturacion = listaRecibos[i].anioFacturacion;
                objectRecibos.mesFacturacion = listaRecibos[i].mesFacturacion;
                objectRecibos.montoTotal = Number(listaRecibos[i].montoTotal).toFixed(2);
                objectRecibos.volumenRefacturado = listaRecibos[i].volumenRefacturado;
                objectRecibos.sel = "NO";
                objectRecibos.selModo = "<select id=\"cmbSelModoRQ_Mac" + listaRecibos[i].idCorrRecFac + "\" onclick=\"addVIRQ_Mac(" + listaRecibos[i].idCorrRecFac + ",this.value)\" disabled=\"disabled\"><option value=\"0\">Selecc.</option><option value=\"1\">Volumen</option><option value=\"2\">Importes</option></select>";
                objectRecibos.nuevoMonto = "";
                objectRecibos.importes = "<button id=\"btnImportesRQ_Mac" + listaRecibos[i].idCorrRecFac + "\" disabled type=\"button\" onclick=\"abrirDialogReciboQRS_Mac('" + listaRecibos[i].idCorrRecFac + "','" + listaRecibos[i].idCorrRecFac + "');\" class=\"btnTr\">Importes</button>";
                objectRecibos.nuevoVolumen = "<input id=\"txtNVRQ_Mac" + listaRecibos[i].idCorrRecFac + "\" value=\"\" name=\"txtNVRQ_Mac" + listaRecibos[i].idCorrRecFac + "\" disabled onclick=\"return entrarTxtNVRQ_Mac(" + listaRecibos[i].idCorrRecFac + ");\" class=\"tdDer\" size=\"6\" maxlength=\"6\" type=\"text\" onkeydown=\"return permiteOnkeyDown(event, \'num\') && enterTxtNVRQ_Mac(" + listaRecibos[i].idCorrRecFac + ",event)\" onblur=\"return salirTxtNVRQ_Mac(" + listaRecibos[i].idCorrRecFac + ");\" />";
                objectRecibos.estadoOriginal = (listaRecibos[i].descEstadoOriginalReciboT.split(" "))[0];
                objectRecibos.volumenFacturado = (listaRecibos[i].volumenFacturado);
                arrayRecibos.push(objectRecibos);
            }
            $(tablaReFacRRQ_Mac).setDataJQrid(arrayRecibos);
        }, function (mensaje) {
            setMensaje("#mensajeRQRS_Mac", mensaje, 3);
            $("#txtNumRecPro_mac").focus();
        }, function (mensaje) {
            setMensaje("#mensajeRQRS_Mac", mensaje, 4);
            $("#txtNumRecPro_mac").focus();
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeRQRS_Mac", errorThrow, 4);
    }, function () {
        adcoui("#btnBuscarMacResolQueja", true);
    });

}

function abrirDialogReciboQRS_Mac(idCorrRecFac, codigoFac) {
    reiniciarDialogRecibosQRS_Mac();
    $("#txtHIdCorrRecFacQRS_Mac").val(idCorrRecFac);
    $("#txtHCodigoFacRQ_Mac").val(codigoFac);
    $("#dialog-detalleReciboQRS_Mac").dialog("open");
}

function reiniciarDialogRecibosQRS_Mac(){
    $("#listNotasRRQ_Mac").clearGridData(); //listDetalleRRQ_Mac  listNotasRRQ_Mac
    $("#listNotasRRQ_Mac").trigger('reloadGrid');
    $("#lblResultadoQRS_Mac").html("SE GENERAR&Aacute; UNA");
    $("#lblResultadoNotaQRS_Mac").html("");
    $("#txtHIdCorrRecFacQRS_Mac").val("");
    $("#txtHCodigoFacQRS_Mac").val("");
}

function enterTxtNVRQ_Mac(id, event){
    if ( event.which == 13 ) {        
        salirTxtNVRQ_Mac(id);
    }    
}
function entrarTxtNVRQ_Mac(idCorrRecFac){
    radco("#txtNVRQ_Mac"+idCorrRecFac, false);
    $("#txtNVRQ_Mac"+idCorrRecFac).focus();    
}

function salirTxtNVRQ_Mac(idCorrRecFac){
    var nueVol = $.trim($("#txtNVRQ_Mac"+idCorrRecFac).val());
    console.log("nueVol==>"+nueVol);
    if(nueVol%1 != 0 ){
        setMensaje("#msjRQ_Mac", "VOLUMEN NUEVO NO PUEDE SER DECIMAL",3);
        $("#txtNVRQ_Mac"+idCorrRecFac).focus();
    }else
    {
    var volumenFacturado = $(tablaReFacRRQ_Mac).getCell(idCorrRecFac, 'volumenFacturado');   
        if(Number(nueVol) >= Number(volumenFacturado)){    
            setMensaje("#msjRQ_Mac", "VOLUMEN NUEVO "+ nueVol +" DEBE SER MENOR AL VOLUMEN FACTURADO "+volumenFacturado,3);
            $("#txtNVRQ_Mac"+idCorrRecFac).focus();
        }
        else{
            radco("#txtNVRQ_Mac"+idCorrRecFac, true);
            $("#txtNVRQ_Mac"+idCorrRecFac).attr('value',$("#txtNVRQ_Mac"+idCorrRecFac).val());    
            $(tablaReFacRRQ_Mac).setCell(idCorrRecFac, 'nuevoVolumen',$("#txtNVRQ_Mac"+idCorrRecFac).prop("outerHTML"));            
            setMensaje("#msjRQ_Mac", "",0);
        }
    }
}

function limpiarDatosRARS_Mac() {
    $(".label_RQRS_Mac").text("");
    $(".input_text_RQA").val("");
    $("#tablaDescripcionRQ_Mac").clearGridData();
    mdch("#chkRetornoReclamoASQ_Mac", false);
}
function habilitarInputsRQA(accion) {
    $(".input_text_RQRS_Mac").attr("disabled", !accion);
    $("#txtDescTipoSalaRQRS_Mac").attr("disabled", true);
}
function getDatosTablaArticulo(listTabla) {
    var listaArticulos = $("#" + listTabla).getGridParam('data');
    var arrayArticulos = new Array();
    var i = 0;
    for (var i in listaArticulos) {
        arrayArticulos[i] = new Object();
        arrayArticulos[i].articulo = listaArticulos[i].articulo;
        arrayArticulos[i].estado = listaArticulos[i].estado;
        arrayArticulos[i].descripcion = listaArticulos[i].descripcion;
    }
    return arrayArticulos;
}

function validarDatosQuejaResolucion() {

    var numArticulos = $("#tablaDescripcionRQ_Mac").jqGrid('getGridParam', 'reccount');
    $("#hidNumArtRQRS_Mac").val(numArticulos == 0 ? "" : numArticulos);

    var compCRS_Mac = [
        {
            id: "#txtNumeroRQRS_Mac",
            descripcion: "N&Uacute;MERO"
        },
        {
            id: "#txtAnioRQRS_Mac",
            descripcion: "A&Ntilde;O"
        },
        {
            id: "#txtIdTipoSalaRQRS_Mac",
            descripcion: "TIPO_SALA"
        },
        {
            id: "#txtFechaEmisionRQRS_Mac",
            descripcion: "FECHA EMISION"
        },
        {
            id: "#txtFechaRecepcionRQRS_Mac",
            descripcion: "FECHA_RECEPCI&Oacute;N"
        },
        {
            id: "#hidNumArtRQRS_Mac",
            descripcion: "ARTICULOS"
        },
        {
            id: "#txtVistoRQRS_Mac",
            descripcion: "VISTO"
        },
        {
            id: "#txtMateriaControvertidaRQRS_Mac",
            descripcion: "MATERIA_CONTROVERTIDA"
        },
        {
            id: "#txtAnalisisRQRS_Mac",
            descripcion: "AN&Aacute;LISIS"
        }
    ];



    var mensaje = evaluarCamposVacios(compCRS_Mac);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeRQRS_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
    } else {
        $("#mensajeRQRS_Mac").html("");
        $("#dialog-ConfirmaGuardarRQRS_mac").dialog('open');
    }
}

function registrarQuejaResolucionSunass() {
    var listaArticulos = JSON.stringify(getDatosTablaArticulo("tablaDescripcionRQ_Mac"));
    var numQueja = $("#hidNumQuejaRQRS_Mac").val();
    var numReclamoProblema = $("#txtNumRecPro_mac").val();
    var numero = $("#txtNumeroRQRS_Mac").val();
    var anio = $("#txtAnioRQRS_Mac").val();
    var idTipoSala = $("#txtIdTipoSalaRQRS_Mac").val();
    var fechaEmision = $("#txtFechaEmisionRQRS_Mac").val();
    var fechaRecepcion = $("#txtFechaRecepcionRQRS_Mac").val();
    var visto = $("#txtVistoRQRS_Mac").val();
    var materiaControvertida = $("#txtMateriaControvertidaRQRS_Mac").val();
    var analisis = $("#txtAnalisisRQRS_Mac").val();
    var observacion = $("#txtObservacionASQ_Mac").val();
    var tipoDocumentoQueja=$("#hidTipoDocumentoQuejaRQRS_Mac").val();
    var recibosSelecc = [];
    var listaRecibosFactu = $("#listDetalleRRQ_Mac").getGridParam('data');
    for (var i in listaRecibosFactu) {
        if (listaRecibosFactu[i].sel == "SI") {
            var miObjetoRecibo = {};
            miObjetoRecibo.id = listaRecibosFactu[i].id;
            miObjetoRecibo.nuevoMonto = $.trim(listaRecibosFactu[i].nuevoMonto);
            miObjetoRecibo.nuevoVolumen = $("#txtNVRQ_Mac" + miObjetoRecibo.id).val();
            miObjetoRecibo.anioFacturacion = $.trim(listaRecibosFactu[i].anioFacturacion);
            miObjetoRecibo.mesFacturacion = $.trim(listaRecibosFactu[i].mesFacturacion);
            miObjetoRecibo.tipoDocumentoPago = $.trim(listaRecibosFactu[i].tipoDocumentoPago);
            miObjetoRecibo.corrRecibo = $.trim(listaRecibosFactu[i].corrRecibo);
            //Ahora se envian mas
            miObjetoRecibo.modo = $("#cmbSelModoRQ_Mac" + miObjetoRecibo.id).val();
            miObjetoRecibo.montoNota = $.trim(listaRecibosFactu[i].montoNota);
            if (miObjetoRecibo.modo == "2") miObjetoRecibo.servconcs = JSON.stringify(getDataDetalleReciboQRS_Mac(miObjetoRecibo.id));
            miObjetoRecibo.tipoNotaGenerada = getTipoNotaGeneradaRQ_Mac(listaRecibosFactu[i]);
            recibosSelecc.push(miObjetoRecibo);
        }
    }

    var data = {
        numQueja: numQueja,
        numReclamoProblema: numReclamoProblema,
        numero: numero,
        anio: anio,
        idTipoSala: idTipoSala,
        fechaEmision: fechaEmision,
        fechaRecepcion: fechaRecepcion,
        visto: visto,
        materiaControvertida: materiaControvertida,
        analisis: analisis,
        observacion: observacion,
        tipoDocumentoQueja:tipoDocumentoQueja,
        listaArticulos: listaArticulos,
        listaRecibos: JSON.stringify(recibosSelecc)
    };
    //(url, dataPost, funcionAntes, funcionSuccess, funcionError, funcionComplete, async, noghexception)    
    ajaxGeneral("registrarQuejaResolucionSunass.htm", data, function () {
        setMensaje("#mensajeRQRS_Mac", "REGISTRANDO QUEJA RESOLUCION SUNASS...", 1);
        $("#btnRegistrarRQRS_Mac").button("option", "disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            exito = true;
            setMensaje("#mensajeRQRS_Mac", mensaje, 2);
            $("#txtArticuloASQ_Mac").focus();
            $("#btnImprimirRQRS_Mac").button("option", "disabled", false);
        }, function (mensaje) {
            setMensaje("#mensajeRQRS_Mac", mensaje, 3);
            $("#btnRegistrarRQRS_Mac").button("option", "disabled", false);
        }, function (mensaje) {
            setMensaje("#mensajeRQRS_Mac", mensaje, 4);
            $("#btnRegistrarRQRS_Mac").button("option", "disabled", false);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeRQRS_Mac", errorThrow, 4);
    }, function (a, b, errorThrow) {
    }, true);
}
function listAllEstadoArticulos_CASQ_Mac() {
    ajaxGeneral("obtenerEstadosArticulo.htm", {}, function () {
        setMensaje("#mensajeISS_Mac", "Cargando Estados ...", 1);
        $("#tabsISS_MacDatosIniciales").block({message: "<span class=\"lbinfo\">Cargando Listas Necesarias</span>", css: {backgroundColor: '#B0C4DE', opacity: 0.4}});
    }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, data) {
                    getListaEstadoArticulo = function () {
                        return eval(data);
                    };
                },
                function (mensaje) {
                    setMensaje("#mensajeISS_Mac", mensaje, 3);
                }, function (mensaje) {
        });
    }, function () {
    }, function () {
    }, true);
}

function getDataDetalleReciboQRS_Mac(idCorrRecFac) {
    var detalleRecibo = [];
    for (var i in recibosNotaRQ_Mac) {
        if (recibosNotaRQ_Mac[i].idCorrRecFac == idCorrRecFac) {
            for (var j in recibosNotaRQ_Mac[i].dataConceptos) {
                detalleRecibo.push({
                    idCorrRecFac: recibosNotaRQ_Mac[i].dataConceptos[j].idCorrRecFac,
                    serv: recibosNotaRQ_Mac[i].dataConceptos[j].idConcepto,
                    monto: recibosNotaRQ_Mac[i].dataConceptos[j].nuevoMonto
                });
            }
            break;
        }
    }
    return detalleRecibo;
}

function getTipoNotaGeneradaRQ_Mac(reciboRefacturado) {
    var tipoNotaGenerada = 0;
    if ($.trim(reciboRefacturado.fechaCancelacion) === "") {
        //MODO VOLUMEN
        if ($("#cmbSelModoRQ_Mac" + reciboRefacturado.idCorrRecFac).val() === "1") {
            var nuevoVolumen = $.trim($("#txtNVRQ_Mac" + reciboRefacturado.idCorrRecFac).val());
            var volumenFacturado = reciboRefacturado.volumenFacturado;
            if (Number(nuevoVolumen) < Number(volumenFacturado))
                tipoNotaGenerada = TIPO_NOTA_GENERADA.CREDITO;
            else
                tipoNotaGenerada = TIPO_NOTA_GENERADA.DEBITO;
        }
        //MODO IMPORTES
        else {
            var nuevoMonto = $.trim(reciboRefacturado.nuevoMonto);
            var montoFacturado = $.trim(reciboRefacturado.montoTotal);
            if (Number(nuevoMonto) < Number(montoFacturado))
                tipoNotaGenerada = TIPO_NOTA_GENERADA.CREDITO;
            else
                tipoNotaGenerada = TIPO_NOTA_GENERADA.DEBITO;
        }
    }
    return tipoNotaGenerada;
}


function addVIRQ_Mac(idCorrRecFac, valComb) {
    if (valComb == "1") {
        adco("#txtNVRQ_Mac" + idCorrRecFac, true);
        radco("#txtNVRQ_Mac" + idCorrRecFac, false);
        adco("#btnImportesRQ_Mac" + idCorrRecFac, false);
        eliminarRecibosNotaRQ_Mac(idCorrRecFac);
        $("#txtNVRQ_Mac" + idCorrRecFac).attr('value', '');
    } else if (valComb == "2") {
        $("#txtNVRQ_Mac" + idCorrRecFac).attr('value', '');
        adco("#txtNVRQ_Mac" + idCorrRecFac, false);
        adco("#btnImportesRQ_Mac" + idCorrRecFac, true);
        $(tablaReFacRRQ_Mac).setCell(idCorrRecFac, "nuevoMonto", ' ');
    } else {
        $("#txtNVRQ_Mac" + idCorrRecFac).attr('value', '');
        eliminarRecibosNotaRQ_Mac(idCorrRecFac);
        adco("#txtNVRQ_Mac" + idCorrRecFac, false);
        adco("#btnImportesRQ_Mac" + idCorrRecFac, false);
    }
    console.log('idCorrRecFac==>'+idCorrRecFac);
    $(tablaReFacRRQ_Mac).setCell(idCorrRecFac, 'importes', $("#btnImportesRQ_Mac" + idCorrRecFac).prop("outerHTML"));
    $(tablaReFacRRQ_Mac).setCell(idCorrRecFac, 'nuevoVolumen', $("#txtNVRQ_Mac" + idCorrRecFac).prop("outerHTML"));
}

function eliminarRecibosNotaRQ_Mac(idCorrRecFac) {
    $(tablaReFacRRQ_Mac).setCell(idCorrRecFac, 'nuevoMonto', ' ');
    for (var j in recibosNotaRQ_Mac) {
        if (recibosNotaRQ_Mac[j].idCorrRecFac == idCorrRecFac) {
            recibosNotaRQ_Mac.splice(j, 1);
            break;
        }
    }
}

function getListaEstadoArticulo() {
    return "";
}

function cargarEstadosArticulo_CASQ_Mac() {
    cargaDataAutoComp(getListaEstadoArticulo(), "#txtEstadoArticuloASQ_Mac", "#txtDescEstadoArticuloASQ_Mac", null, function (id) {
        //var tbServicio ={};
        getItemFromLisObjtWithID(getListaEstadoArticulo(), id);
        saltoSiguiente("#txtEstadoArticuloASQ_Mac", "#txtDescEstadoArticuloASQ_Mac");

    }, 2, null, function () {
    });
}

function obtenerReciboQRS_Mac(idCorrRecFac, codigo) {
    var url = "detalleReciboFacturacionNegociacion.htm";
    ajaxGeneral(url, {
        idCorrRecFac: idCorrRecFac
    },
            function () {
                setMensaje("#mensajeReciboRQ_Mac", "BUSCANDO RECIBO... " + codigo, 1);
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, datar) {
                    var dataRecibo = JSON.parse(datar);
                    var dataConceptos = dataRecibo.detalleServConcs;
                    llenarTablaConceptosQRS_Mac(dataConceptos, true);
                    setMensaje("#mensajeReciboRQ_Mac", mensaje, 2);
                }, function (mensaje) {
            setMensaje("#msjRQ_Mac", mensaje, 0);
        }, function (mensaje) {
            setMensaje("#msjRQ_Mac", mensaje, 0);
        }, true);
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeReciboRQ_Mac", errorThrow, 0);
    }, function () {

    });
}


function llenarTablaConceptosQRS_Mac(dataConceptos, totEq) {

    if (dataConceptos.length !== 0) {
        jQuery.each(dataConceptos, function () {
            var total = this.monto * this.cantidad;
            this.monto = total;
            this.order = this.numServicio;
            if (this.nuevoMonto === undefined) {
                this.nuevoMonto = total;
            }
        });
        dataConceptos.push({
            nuevoMonto: 0,
            monto: 0,
            imponible: false,
            descripcionServicio: "<strong>TOTAL</strong>",
            numServicio: P_TOT,
            order: '',
            idCorrRecFac: '0'
        });
        dataConceptos.push({
            nuevoMonto: 0,
            monto: 0,
            imponible: false,
            descripcionServicio: "<strong>TOTAL DE LA NOTA(NUEVO MONTO - MONTO ORIGINAL)</strong>",
            numServicio: P_DIF,
            order: '',
            idCorrRecFac: '0'
        });
    }
    $("#listNotasRRQ_Mac").jqGrid('setGridParam', {
        data: dataConceptos
    });
    $("#listNotasRRQ_Mac").trigger('reloadGrid');
    ordenarDataQRS_Mac();
    actualizarMontosQRS_Mac(totEq);
}

function ordenarDataQRS_Mac() {
    console.log('ordenarDataQRS_Mac');
    var tabla = "#listNotasRRQ_Mac";
    var conceptos = $(tabla).getGridParam("data");
    conceptos.sort(compareDetalleRecibo_Fac);
    $(tabla).jqGrid('setGridParam', {
        data: conceptos
    });
    $(tabla).trigger('reloadGrid');
}

function actualizarMontosQRS_Mac(totalesIguales) {
    var tabla = "#listNotasRRQ_Mac";
    var servicios = $(tabla).getGridParam("data");

    var montoImponibleOrg = Number(0);
    var montoNoImponibleOrg = Number(0);
    var montoIGVOrg = Number(0);
    var redondeoOrg = Number(0);
    var totalFullOrg = Number(0);
    var totalOrg = Number(0);

    var montoImponible = Number(0);
    var montoNoImponible = Number(0);
    var montoIGV = Number(0);
    var redondeo = Number(0);
    var totalFull = Number(0);
    var total = Number(0);

    var igvUtilizado = Number(0);

    for (var i in servicios) {
        if (servicios[i].numServicio === P_TOT || servicios[i].imponible === false) {
            if (servicios[i].numServicio === P_IGV) {
                montoIGVOrg = Number(servicios[i].monto);
                continue;
            }
            if (servicios[i].numServicio === P_RED) {
                redondeoOrg = Number(servicios[i].monto);
                continue;
            }
            continue;
        }
        montoImponibleOrg += Number(servicios[i].monto);
    }
    igvUtilizado = Number((montoIGVOrg / montoImponibleOrg) * 100).toFixed(0);

    for (var i in servicios) {
        if (servicios[i].numServicio === P_TOT || servicios[i].imponible === false) {
            if (servicios[i].numServicio !== P_DIF && servicios[i].numServicio !== P_IGV && servicios[i].numServicio !== P_RED && servicios[i].numServicio !== P_TOT) {
                montoNoImponible += Number(servicios[i].nuevoMonto);
                montoNoImponibleOrg += Number(servicios[i].monto);
                continue;
            }
            continue;
        }
        montoImponible += Number(servicios[i].nuevoMonto);
    }
    montoImponible = montoImponible.toFixed(2);
    montoNoImponible = montoNoImponible.toFixed(2);
    montoIGV = Number(montoImponible * igvUtilizado / 100).toFixed(2);

    montoImponibleOrg = montoImponibleOrg.toFixed(2);
    montoNoImponibleOrg = montoNoImponibleOrg.toFixed(2);
    montoIGVOrg = Number(montoIGVOrg).toFixed(2);

    totalFullOrg = parseFloat(montoNoImponibleOrg.valueOf()) + parseFloat(montoImponibleOrg.valueOf()) + parseFloat(montoIGVOrg.valueOf());
    totalOrg = totalFullOrg - Math.abs(redondeoOrg);//redondeaMonto(totalFullOrg);    
    redondeoOrg = Number(redondeoOrg).toFixed(2);
    totalOrg = Number(totalOrg).toFixed(2);
    console.log("totalOrg: " + totalOrg+"     total: "+total);
    var montoTotalFueRedondeadoConCircularAnterior = esMontoTotalConRedondeoAnterior(totalOrg);
    totalFull = parseFloat(montoNoImponible.valueOf()) + parseFloat(montoImponible.valueOf()) + parseFloat(montoIGV.valueOf());
    if (montoTotalFueRedondeadoConCircularAnterior) {
        total = redondeaMontoCircularAnterior(totalFull);
    } else {
        total = redondeaMonto(totalFull);
    }
    redondeo = Number(totalFull - total).toFixed(2);

    $(tabla).setCell(P_IGV, 'nuevoMonto', montoIGV);
    $(tabla).setCell(P_RED, 'nuevoMonto', redondeo);
    $(tabla).setCell(P_TOT, 'nuevoMonto', total);
    $(tabla).setCell(P_TOT, 'monto', totalOrg);
    if (totalesIguales !== undefined && totalesIguales === true) {
        $(tabla).setCell(P_TOT, 'monto', totalOrg);
        $(tabla).setCell(P_RED, 'monto', Math.abs(redondeoOrg));
        $(tabla).setCell(P_DIF, 'nuevoMonto', 0);
        $(tabla).setCell(P_DIF, 'monto', null, 0);
    }
    var totalOriginal = $(tabla).getCell(P_TOT, 'monto');
    var dif = Number(total - totalOriginal).toFixed(2);
    console.log('dif==>'+dif);
    $("#lblResultadoRQ_Mac").html("SE GENERAR&Aacute; UNA ");
    if (dif > 0) {
        $("#lblResultadoRQ_Mac").show();
        $("#lblResultadoNotaRQ_Mac").html("NOTA DE DEBITO");
        $("#txtHResultadoNotaRQ_Mac").val("2");
        $(tabla).setCell(P_DIF, 'nuevoMonto', dif);
    } else if (dif < 0) {
        $("#lblResultadoRQ_Mac").show();
        $("#lblResultadoNotaRQ_Mac").html("NOTA DE CREDITO");
        $("#txtHResultadoNotaRQ_Mac").val("1");
        $(tabla).setCell(P_DIF, 'nuevoMonto', dif);
    } else {
        $("#lblResultadoRQ_Mac").show();
        $("#txtHResultadoNotaRQ_Mac").val("0");
        $("#lblResultadoNotaRQ_Mac").html("---");
        $(tabla).setCell(P_DIF, 'nuevoMonto', 0);
    }
    $(tabla).trigger("reloadGrid");
}


