function inicializar_facelec_duplicadosFacturacionElectronica(){
    crearComponentesDUPLICADOS_FACELEC();
    asignarEventosDUPLICADOS_FACELEC();
}

function crearComponentesDUPLICADOS_FACELEC() {
    $("#btnImpDupliDUPLICADOS_FACELEC").button();
    estilizaBoton("#btnImpDupliDUPLICADOS_FACELEC", BTN.IMPRIMIR);
}

function asignarEventosDUPLICADOS_FACELEC() {
    saltoSiguiente("#txtSerieDUPLICADOS_FACELEC", "#txtNumDUPLICADOS_FACELEC");
    saltoSiguiente("#txtNumDUPLICADOS_FACELEC", "#btnImpDupliDUPLICADOS_FACELEC");
    buscaEscogeComprobantePago({
        inputSerie: "#txtSerieDUPLICADOS_FACELEC",
        inputNumero: "#txtNumDUPLICADOS_FACELEC",
        btn: "#btnImpDupliDUPLICADOS_FACELEC",
        tiposDoc : '01|03|07|08'
    });
    
    $("#btnImpDupliDUPLICADOS_FACELEC").click(function () {
        evaluarBusquedaDUPLICADOS_FACELEC();
    });
}

function evaluarBusquedaDUPLICADOS_FACELEC() {
    var compSoli = [{
            id: "#txtSerieDUPLICADOS_FACELEC",
            descripcion: "SERIE"
        },
        {
            id: "#txtNumDUPLICADOS_FACELEC",
            descripcion: "NUMERO"
        }];

    var mensajeSoli = evaluarCamposVacios(compSoli);
    if ($.trim(mensajeSoli).length !== 0) {
        setMensaje("#msjDUPLICADOS_FACELEC", "CAMPOS FALTANTES EN SOLICITANTE: " + mensajeSoli, 3);
        return;
    }
    buscarDocumentoDUPLICADOS_FACELEC();
}

function imprimirDuplicadoDUPLICADOS_FACELEC(id,idTipoComp,serie,numero){
        if (idTipoComp == "" || idTipoComp == null || id == "" || id == null) {
            setMensaje("#msjDUPLICADOS_FACELEC", "NO HAY COMPROBANTE POR IMPRIMIR", MSG.INFO2);
            return;
        }
        setMensaje("#msjDUPLICADOS_FACELEC", "", MSG.INFO2);
        $.download('GenerarRep_Comprobante_Pago.htm', 'filename=reporte&format=pdf&tipo_comprobante=' + idTipoComp + '&id_comprobante=' + id + '&nombre_comprobante=' + 
                obtenerNombreReporteComprobantePagoElect(idTipoComp,serie,numero), "btnImpDupliDUPLICADOS_FACELEC", "msjDUPLICADOS_FACELEC", "GENERANDO COMPROBANTE", "COMPROBANTE GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR COMPROBANTE");
    
}

function buscarDocumentoDUPLICADOS_FACELEC() {
    ajaxGeneral("obtenerDatosComprobantePagoElect.htm", {
        serie: $("#txtSerieDUPLICADOS_FACELEC").val().toUpperCase(),
        numero: parseId($("#txtNumDUPLICADOS_FACELEC").val(), 8),
        incluirServicios: false,
        tiposDocumento: '01|03|07|08'
    },
            function () {
                setMensaje("#msjDUPLICADOS_FACELEC", "BUSCANDO DOCUMENTO...", 1);
            },
            function (datare) {
                ejecutarSuccessDefault(datare,
                        function (mensaje, datar) {
                            var data = JSON.parse(datar);
                            imprimirDuplicadoDUPLICADOS_FACELEC(data.id,data.idTipoComprobante,data.serie,data.numero);
                            setMensaje("#msjDUPLICADOS_FACELEC", mensaje, 0);
                        },
                        function (mensaje) {
                            setMensaje("#msjDUPLICADOS_FACELEC", mensaje, 0);
                            $("#txtSerieDUPLICADOS_FACELEC").focus();
                        },
                        function (mensaje) {
                            setMensaje("#msjDUPLICADOS_FACELEC", mensaje, 0);
                            $("#txtSerieDUPLICADOS_FACELEC").focus();
                        });
            },
            function (a, b, errorThrow) {
                setMensaje("#msjDUPLICADOS_FACELEC", errorThrow, 0);
                $("#txtSerieDUPLICADOS_FACELEC").focus();
            },
            function () {

            }
    );
}