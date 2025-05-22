
function ready_mac_administrarIncidencia() {    
    crearComponentesAI_Mac();
    asignarEventosAI_Mac();
}
function after_ready_mac_administrarIncidencia(){
    var idProvincia = $("#txtIdProvinciaAI_Mac").val();
    var idDistrito = $("#txtIdDistritoAI_Mac").val();
    if(idProvincia.trim() !== "" && idDistrito.trim() !== "") buscarIncidenciaAI_Mac(idProvincia, idDistrito);
    $("#txtEmailOrigenAI_Mac").val($("#hddEmailZonalAI_Mac").val());
    $("#txtPasswordEmailOrigenAI_Mac").val($("#hddContrasenaEmailZonalAI_Mac").val());
    $("#txtPasswordEmailOrigenRepAI_Mac").val($("#hddContrasenaEmailZonalAI_Mac").val());
}
function crearComponentesAI_Mac() {
    $("#btnBuscarAI_Mac").button();
    $("#btnGenerarReporteAI_Mac").button();
    $("#btnEnviarEmailAI_Mac").button();
    $("#btnAtenderSolicitudAI_Mac").button();
    $("#btnAnularAI_Mac").button();
    estilizaBoton("#btnBuscarAI_Mac", BTN.BUSCAR);
    estilizaBoton("#btnGenerarReporteAI_Mac", BTN.GENERAR);
    estilizaBoton("#btnEnviarEmailAI_Mac", BTN.ATENDER_ENVIAR);
    estilizaBoton("#btnAtenderSolicitudAI_Mac", BTN.GUARDAR);
    estilizaBoton("#btnAnularAI_Mac", BTN.ELIMINAR);
    cargaDataAutoComp(datosAI_Mac.listaProvincias, "#txtIdProvinciaAI_Mac", "#txtDescProvinciaAI_Mac", "#txtIdDistritoAI_Mac",
            function (idProvincia) {
                obtenerDistritos(idProvincia, datosAI_Mac.usuarioDistrito, "#txtIdDistritoAI_Mac", "#txtDescDistritoAI_Mac", "#txtIdEstadoIncidenciaAI_Mac");
            });
    var dataAutoSeleccionaProvinciaDistrito = {
        usuarioProvincia: datosAI_Mac.usuarioProvincia,
        usuarioDistrito: datosAI_Mac.usuarioDistrito,
        usuarioZonal: datosAI_Mac.usuarioZonal,
        idCompProvincia: "#txtIdProvinciaAI_Mac",
        descCompProvincia: "#txtDescProvinciaAI_Mac",
        idCompDistrito: "#txtIdDistritoAI_Mac",
        descCompDistrito: "#txtDescDistritoAI_Mac",
        idCompSiguiente: "#txtIdEstadoIncidenciaAI_Mac"
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);    
    var listaEstadoIncidencia = datosAI_Mac.listaEstadoIncidencia;
    listaEstadoIncidencia.push({
        id: "-1",
        descripcion: "TODOS"
    });
    listaEstadoIncidencia.sort(sortById);
    cargaDataAutoComp(listaEstadoIncidencia, "#txtIdEstadoIncidenciaAI_Mac", "#txtDescEstadoIncidenciaAI_Mac", "#btnBuscarAI_Mac");
    cargaDataAutoComp(datosAI_Mac.listaTipoAreaSolicitud,"#txtIdAreaSiguienteAI_Mac","#txtDescAreaSiguienteAI_Mac","#txtTareaAreaSiguienteDS_Mac");
    crearDialogMensajeConfirmacion( "#dialog_confirmarEnviarEmailAI_Mac" ,null, function(){enviarEmailAI_Mac();}, null, "&#191; DESEA ENVIAR EMAIL ?");
    crearDialogMensajeConfirmacion( "#dialog_derivarSolicitudAI_Mac" ,null, function(){derivarSolicitudAI_Mac();}, null, "&#191; DESEA DERIVAR SOLICITUD ?");        
    crearDialogMensajeConfirmacion( "#dialog_anularSolicitudAI_Mac" ,null, function(){anularSolicitudAI_Mac();}, null, "&#191; DESEA ANULAR SOLICITUD ?");        
    $("#txtfechaTareaRealizadaAI_Mac").datepicker({
        firstDay: 1, 
        maxDate: datosAI_Mac.fechaActual,
        defaultDate: datosAI_Mac.fechaActual
    });
    crearTablaIncidenciaAI_Mac();
    crearTablaRecibosAI_Mac();
    crearTablaDocumentosAdjuntosAI_Mac();
    crearTablaSeguimientoAI_Mac();
    crearTablaResultadoAI_Mac();
}
function asignarEventosAI_Mac() {
    $("#btnBuscarAI_Mac").click(function () {verificarCamposBuscarAI_Mac();});
    $("#btnGenerarReporteAI_Mac").click(function () {});
    $("#btnEnviarEmailAI_Mac").click(function () {verificarAntesDeEnviarEmailAI_Mac();});
    $("#chkReqInsSelAI_Mac").click(function () {
        if ($("#chkReqInsSelAI_Mac").is(":checked")) $("#tbIncidenciaAI_Mac").setCell($("#hddIdFilaSeleccionadaAI_Mac").val(), 'requiereInspeccion', "SI");
        else $("#tbIncidenciaAI_Mac").setCell($("#hddIdFilaSeleccionadaAI_Mac").val(), 'requiereInspeccion', "NO");
    });
    $("#chkSolVerPosAI_Mac").click(function () {
        if ($("#chkSolVerPosAI_Mac").is(":checked")) $("#tbIncidenciaAI_Mac").setCell($("#hddIdFilaSeleccionadaAI_Mac").val(), 'solicitaVerificacionPosterior', true);
        else $("#tbIncidenciaAI_Mac").setCell($("#hddIdFilaSeleccionadaAI_Mac").val(), 'solicitaVerificacionPosterior', false);
    });
    $("#btnAtenderSolicitudAI_Mac").click(function () {verificarAntesDeDerivarAI_Mac();});
    $("#btnAnularAI_Mac").click(function () {verificarAntesDeAnularAI_Mac();});
    asignarValorAC("#txtIdEstadoIncidenciaAI_Mac", "#txtDescEstadoIncidenciaAI_Mac", '-1');
//    asignarValorAC("#txtIdAreaSiguienteAI_Mac", "#txtDescAreaSiguienteAI_Mac", '0');
}
function verificarCamposBuscarAI_Mac() {
    var prueba = [
        {id: "#txtIdProvinciaAI_Mac", descripcion: "PROVINCIA"},
        {id: "#txtIdDistritoAI_Mac", descripcion: "DISTRITO"},
        {id: "#txtIdEstadoIncidenciaAI_Mac", descripcion: "ESTADO_ATENCION"}
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if ($.trim(mensaje).length !== 0)
        setMensaje("#divMensajeAI_Mac", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
    else {
        var idProvincia = $("#txtIdProvinciaAI_Mac").val();
        var idDistrito = $("#txtIdDistritoAI_Mac").val();
        var idEstadoAtencion = $("#txtIdEstadoIncidenciaAI_Mac").val();
        buscarIncidenciaAI_Mac(idProvincia, idDistrito, idEstadoAtencion);
    }
}

function crearTablaIncidenciaAI_Mac() {
    var lastSel;
    $("#tbIncidenciaAI_Mac").jqGrid({
        datatype: "local",//Para que cargue datos                
        editurl:'clientArray', //al editar sale error si no se pone
        height: 'auto',
        width: '750',
        rowNum: 10,
        rowList: [10],
        colNames: ['N\xB0 INCIDENCIA', 'DESCRIPCION', 'FECHA', 'FOTO', 'MAPA'/*'SUM.', 'SUM.', 'TIPO', 'ESTADO', 'SOLICITANTE', 'TEL\xC9FONO'*/],
        colModel: [            
            { name: 'numIncidencia', index: 'numIncidencia', width: 1, align: 'center', search: true },
            { name: 'descripcion', index: 'descripcion', width: 2, align: 'center', search: true },
            { name: 'fecha', index: 'fecha', width: 2, align: 'center', search: true },
            { name: 'foto', index: 'foto', width: 2, align: 'center', search: true },
            { name: 'mapa', index: 'mapa', width: 2, align: 'center', search: true }
//            { name: 'numInscripcion', index: 'numInscripcion', width: 3, align: 'center', search: true, hidden: true },
//            { name: 'numInscripcionAux', index: 'numInscripcionAux', width: 1, align: 'center', search: true },
//            { name: 'idCorrTipoIncidencia', index: 'idCorrTipoIncidencia', width: 1, align: 'center', search: true},
//            { name: 'estadoSolicitud', index: 'estadoSolicitud', width: 2, align: 'center', search: true },            
//            { name: 'nombreCompleto', index: 'nombreCompleto', width: 7, align: 'center', search: true },            
//            { name: 'telefonoCelular', index: 'telefonoCelular', width: 2, align: 'center', search: true },
//            { name: 'email', index: 'email', width: 2, align: 'center', search: true }                                 
        ],
//        multiselect: true,
        pager: "#pTbIncidenciaAI_Mac",
        viewrecords: true,        
        sortname: 'numIncidencia',
        caption: "INCIDENCIAS",
        loadComplete: function(){
        },
        onSelectRow: function (id, status) {                        
        },
        onSelectAll: function(rowid, status){                        
        },
        ondblClickRow:function(id, iRow, iCol, e){            
        },
        beforeSelectRow: function(rowid, e) {            
        }
    });    
    $.addBtnImprimir("#tbIncidenciaAI_Mac");
    $.addFuncBuscar("#tbIncidenciaAI_Mac");
}
function crearTablaRecibosAI_Mac() {    
    $("#tbRecibosAI_Mac").jqGrid({
        datatype: "local",
        height: 'auto',
        width: '300',
        rowNum: 10,
        rowList: [10],
        colNames: [ 'RECIBO', 'ESTADO ING.', 'ESTADO ACT.', 'PERIODO', 'MONTO'],
        colModel: [            
            { name: 'codigoRecibo', index: 'codigoRecibo', width: 4, align: 'center', search: true },
            { name: 'estadoReciboRegistro', index: 'estadoReciboRegistro', width: 4, align: 'center', search: true },
            { name: 'estadoReciboActual', index: 'estadoReciboActual', width: 4, align: 'center', search: true },
            { name: 'periodo', index: 'periodo', width: 3, align: 'center', search: true },
            { name: 'monto', index: 'monto', width: 2, align: 'center', search: true }            
        ],        
        pager: "#pTbRecibosAI_Mac",
        viewrecords: true,
        sortname: 'fecha',
        caption: "RECIBOS"
    });
    $.addBtnImprimir("#tbRecibosAI_Mac");
    $.addFuncBuscar("#tbRecibosAI_Mac");
}
function crearTablaDocumentosAdjuntosAI_Mac() {    
    $("#tbDocumentosAdjuntosAI_Mac").jqGrid({
        datatype: "local",
        height: 'auto',
        width: '400',
        rowNum: 10,
        rowList: [10],
        colNames: [ 'TIPO DOCUMENTO', 'NOMBRE', 'URL'],
        colModel: [            
            { name: 'desTipoDocumentoAdjuntoT', index: 'desTipoDocumentoAdjuntoT', width: 4, align: 'center', search: true },
            { name: 'nombreArchivo', index: 'nombreArchivo', width: 4, align: 'center', search: true },
            { name: 'url', index: 'url', width: 1, align: 'center', search: true }            
        ],        
        pager: "#pTbDocumentosAdjuntosAI_Mac",
        viewrecords: true,
        sortname: 'numSolicitud',
        caption: "DOCUMENTOS ADJUNTOS"
    });
    $.addBtnImprimir("#tbDocumentosAdjuntosAI_Mac");
    $.addFuncBuscar("#tbDocumentosAdjuntosAI_Mac");
}
function crearTablaSeguimientoAI_Mac() {    
    $("#tbSeguimientoSolicitudAI_Mac").jqGrid({
        datatype: "local",
        caption: 'Recorrido de Solicitud',
        height: 'auto',
        width: 750,
        rowNum: 10,
        rowList: [10, 20, 30],
        viewrecords: true,
        view: true,
        colNames: ['numSeguimiento','Fecha Seg.', 'Area Anterior', 'Tarea Actual', 'Fecha Ate.', 'Area Actual', 'Tarea Siguiente', 'Usuario'],
        colModel: [
                { name: 'numSeguimiento', index: 'numSeguimiento', key: true, hidden: true },
		{ name: 'fechaSeguimiento', index: 'fechaSeguimiento', width: 60, align: 'center' },
		{ name: 'idAreaActualTDesc', index: 'idAreaActualTDesc', width: 80, align: 'center' },
		{ name: 'tareaAreaActual', index: 'tareaAreaActual', width: 200, align: 'left' },
		{ name: 'fechaTareaRealizada', index: 'fechaTareaRealizada', width: 60, align: 'center' },
		{ name: 'idAreaSiguienteTDesc', index: 'idAreaSiguienteTDesc', width: 80, align: 'center' },
		{ name: 'tareaAreaSiguiente', index: 'tareaAreaSiguiente', width: 200, align: 'left' },
		{ name: 'idUsuario', index: 'idUsuario', width: 50, align: 'left' }
                ],
        pager: "#pTbSeguimientoSolicitudAI_Mac",
        gridComplete: function () {
            cambiarTitle($("#tbSeguimientoSolicitudAI_Mac").jqGrid('getGridParam', 'data'), 'tbSeguimientoSolicitudAI_Mac', 'numSeguimiento', 'idUsuario', 'desUsuario');
        }

    }).navGrid("#tbSeguimientoSolicitudAI_Mac", {
        view: true,
        edit: false,
        add: false,
        search: false,
        del: false,
        refresh: false
    }, {}, {}, {}, {}, {
        jqModal: false,
        width: 600,
        overlay: false
    });
    $.addBtnImprimir("#tbSeguimientoSolicitudAI_Mac");
}
function crearTablaResultadoAI_Mac() {    
    $("#tbResultadosAI_Mac").jqGrid({
        datatype: "local",
        height: 'auto',
        width: '300',
        rowNum: 10,
        rowList: [10],
        colNames: [ 'N\xB0 SOLICITUD', 'N\xB0 RECLAMO'],
        colModel: [            
            { name: 'numeroSolicitud', index: 'numeroSolicitud', width: 4, align: 'center', search: true },
            { name: 'numeroReclamo', index: 'numeroReclamo', width: 4, align: 'center', search: true }            
        ],        
        pager: "#pTbResultadosAI_Mac",
        viewrecords: true,
        sortname: 'numeroSolicitud',
        caption: "RESULTADOS"
    });
    $.addBtnImprimir("#tbResultadosAI_Mac");
    $.addFuncBuscar("#tbResultadosAI_Mac");
}
//================SECCON BUSCAR SOLICITUD
function buscarIncidenciaAI_Mac(idProvincia, idDistrito, idEstadoAtencion){
    ajaxGeneral("buscarIncidencia.htm",{        
        idProvincia: idProvincia,        
        idDistrito: idDistrito,
        idEstadoAtencion: idEstadoAtencion
    }, function(){
        $("#btnBuscarAI_Mac").blur();
        $("#chkReqInsSelAI_Mac").hide();
        $("#chkReqInsSelAI_Mac").attr("checked" , false);
        $("#chkDenSolRecAI_Mac").attr("checked" , false);        
        ponerMensajeAI_Mac("");
        limpiarTodasTablasAI_Mac();
        limpiarTextoAI_Mac();
        setMensaje("#divMensajeAI_Mac", "BUSCANDO...", MSG.INFO);
        adcoui("#btnBuscarAI_Mac", false);
        adcoui("#btnGenerarReporteAI_Mac", false);        
        $("#hddSelectionAllAI_Mac").val("false");        
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);
            setMensaje("#divMensajeAI_Mac", msg, MSG.INFO2);
            adcoui("#btnGenerarReporteAI_Mac", true);
            llenarTablaIncidenciaAI_Mac(datat);
        }, function(msg){            
            setMensaje("#divMensajeAI_Mac", msg, MSG.FRACASO);
        }, function(msg){            
            setMensaje("#divMensajeAI_Mac", msg, MSG.EXCEPTION);
        });
    }, function(){}, function(){
        adcoui("#btnBuscarAI_Mac", true);
        adcoui("#btnGenerarReporteAI_Mac", true);
    });
}
function llenarTablaIncidenciaAI_Mac(data){            
//    var urlCuentaCorriente = (window.location.origin.startsWith("http://localhost") ? window.location.origin+"/SistemaComercialEPS/": window.location.origin+"/SISGECO/") + "seguridadComercial/ImprimirCuentaCorriente.htm?filename=reporte&format=pdf&visorpdf&numInscripcion=";    
    for(var i in data) {                                
        data[i].foto = "<a id=\u0027linkFotoAI"+i+"\u0027 class=\u0027btnTr\u0027 style=\u0027color:blue\u0027 href=\u0027"+data[i].foto+"\u0027 target=\u0027_blank\u0027 >Foto</a>"
        data[i].mapa = "<a id=\u0027linkMapaAI"+i+"\u0027 class=\u0027btnTr\u0027 style=\u0027color:blue\u0027 href=\u0027"+data[i].mapa+"\u0027 target=\u0027_blank\u0027 >Mapa</a>"
//        data[i].numInscripcionAux = "<a id=\u0027btnVerSolicitudSR"+i+"\u0027 class=\u0027btnTr\u0027 style=\u0027color:blue\u0027 href=\u0027"+urlCuentaCorriente + data[i].numInscripcion+"\u0027 target=\u0027_blank\u0027 >"+data[i].numInscripcion+"</a>";                        
    }
    $("#tbIncidenciaAI_Mac").jqGrid('setGridParam', { data: data });
    $("#tbIncidenciaAI_Mac").trigger('reloadGrid');
}//================SECCON BUSCAR DETALLE SOLICITUD Y GENERAR RECLAMO
function buscarDetalleIncidencia(numSolicitud){          
    ajaxGeneral("buscarDetalleIncidencia.htm",{        
        numSolicitud: numSolicitud
    }, function(){
        $("#btnBuscarAI_Mac").blur();
        ponerMensajeAI_Mac("");
        setMensaje("#divMensajeAI_Mac", "BUSCANDO DETALLE...", MSG.INFO);        
        $("#chkReqInsSelAI_Mac").hide();
        $("#chkReqInsSelAI_Mac").attr("checked" , false);
        $("#chkSolVerPosAI_Mac").hide();
        $("#chkSolVerPosAI_Mac").attr("checked" , false);
        $("#chkDenSolRecAI_Mac").attr("checked" , false);
        $("#tbIncidenciaAI_Mac").setCell($("#hddIdFilaSeleccionadaAI_Mac").val(), 'idCorrTipoReclamoProblema', " ");
        $("#tbIncidenciaAI_Mac").setCell($("#hddIdFilaSeleccionadaAI_Mac").val(), 'requiereInspeccion', " ");        
        limpiarTodasTablasMenosPrincipalAI_Mac();
        limpiarTextoAI_Mac();        
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);
            setMensaje("#divMensajeAI_Mac", msg, MSG.INFO2);
            ponerMensajeAI_Mac(msg);
            llenarDetalleIncidenciaAI_Mac(datat);            
        }, function(msg){
            setMensaje("#divMensajeAI_Mac", msg, MSG.FRACASO);
        }, function(msg){
            setMensaje("#divMensajeAI_Mac", msg, MSG.EXCEPTION);
        });
    }, function(){}, function(){});
}
function llenarDetalleIncidenciaAI_Mac(data){    
    //DETALLE    
    var solicitudServicioReclamo = data.solicitudServicioReclamo;
    $("#lblSolAI_Mac").html(solicitudServicioReclamo.numSolicitud);
    $("#hddNumSolicitudAI_Mac").val(solicitudServicioReclamo.numSolicitud);
    $("#lblFecSolAI_Mac").html(solicitudServicioReclamo.fecha);
    $("#lblTitAI_Mac").html(solicitudServicioReclamo.nombreCompletoTitular);
    $("#lblTipSolAI_Mac").html(solicitudServicioReclamo.desTipoSolicitanteReclamo);
    $("#lblSumAI_Mac").html(solicitudServicioReclamo.numInscripcion);
    $("#lblDirPreAI_Mac").html(solicitudServicioReclamo.direccionPredio);
    $("#lblTipRecProSelAI_Mac").html(solicitudServicioReclamo.tipoReclamoProblema.toUpperCase());
    $("#lblFunRecAI_Mac").html(solicitudServicioReclamo.fundamentoReclamo);
    $("#lblRecGenAI_Mac").html(solicitudServicioReclamo.idCorrReclamoGenerado);
    $("#lblFecRecGenAI_Mac").html(solicitudServicioReclamo.fechaReclamoGenerado);
    $("#lblTipFinAI_Mac").html(solicitudServicioReclamo.idCorrTipoReclamoProblemaFinal === "" ? "" : solicitudServicioReclamo.idCorrTipoReclamoProblemaFinal + " - " + descripcionTipologiaAI_Mac(solicitudServicioReclamo.idCorrTipoReclamoProblemaFinal.toString()));    
    $("#lblReqInsFinAI_Mac").html(solicitudServicioReclamo.requiereInspeccionFinal);    
    var requiereInspeccion = $.trim($("#tbIncidenciaAI_Mac").getCell($("#hddIdFilaSeleccionadaAI_Mac").val(), 'idCorrTipoReclamoProblema')).length > 0 ? requiereInspeccionAI_Mac($("#tbIncidenciaAI_Mac").getCell($("#hddIdFilaSeleccionadaAI_Mac").val(), 'idCorrTipoReclamoProblema')) : "";
    (requiereInspeccion === 'OP' && $("#tbIncidenciaAI_Mac").getCell($("#hddIdFilaSeleccionadaAI_Mac").val(), 'flagHabilitado') === "true") ? $("#chkReqInsSelAI_Mac").show() : $("#chkReqInsSelAI_Mac").hide();
    $("#lblReqInsSelAI_Mac").html(requiereInspeccion);
    
    //DOCUMENTOS
    var urlReporte = (window.location.origin.startsWith("http://localhost") ? window.location.origin+"/SistemaComercialEPS/": window.location.origin+"/SISGECO/") + "seguridadComercial/duplicadoReciboFacturacionBySuministroPeriodo.htm?filename=DuplicadoReciboFacturacion&format=pdf&visorpdf&numSuministro=";
    var numInscripcion = solicitudServicioReclamo.numInscripcion;//$("#tbIncidenciaAI_Mac").getCell($("#hddIdFilaSeleccionadaAI_Mac").val(), 'numInscripcion');
    
    for(var i in data.listaRecibos) data.listaRecibos[i].periodo = "<a id=\u0027btnVerSR"+i+"\u0027 class=\u0027btnTr\u0027 style=\u0027color:blue\u0027 href=\u0027"+urlReporte+numInscripcion+"&idPeriodoMes="+data.listaRecibos[i].periodo.split("/")[0]+"&idPeriodoAnio="+data.listaRecibos[i].periodo.split("/")[1]+"\u0027 target=\u0027_blank\u0027 >"+data.listaRecibos[i].periodo+"</a>";
    $("#tbRecibosAI_Mac").jqGrid('setGridParam', { data: data.listaRecibos });
    $("#tbRecibosAI_Mac").trigger('reloadGrid');    
    for(var i in data.listaDocumentosAdjuntos) data.listaDocumentosAdjuntos[i].url = "<a id=\u0027btnVerDocAdjSR"+i+"\u0027 class=\u0027btnTr\u0027 style=\u0027color:blue\u0027 href=\u0027"+data.listaDocumentosAdjuntos[i].url+"\u0027 target=\u0027_blank\u0027 >VER</a>";
    $("#tbDocumentosAdjuntosAI_Mac").jqGrid('setGridParam', { data: data.listaDocumentosAdjuntos });
    $("#tbDocumentosAdjuntosAI_Mac").trigger('reloadGrid');
    //SEGUIMIENTO
    $("#tbSeguimientoSolicitudAI_Mac").jqGrid('setGridParam', { data: data.listaSeguimientoSolicitud });
    $("#tbSeguimientoSolicitudAI_Mac").trigger('reloadGrid');
    //EMAIL            
    $("#txtEmailDestinoAI_Mac").val($("#tbIncidenciaAI_Mac").getCell($("#hddIdFilaSeleccionadaAI_Mac").val(), 'email'));
    $("#chkDenSolRecAI_Mac").attr("checked",false);
    $("#chkDenSolRecAI_Mac").attr("disabled", $("#tbIncidenciaAI_Mac").getCell($("#hddIdFilaSeleccionadaAI_Mac").val(), 'flagHabilitado') === "false");
}
//function eventCambiaTextoObservacionAI_Mac(){    
//    setMensaje("#mensajeDetalleAI_Mac", "", MSG.INFO2);
//}
function llenarTablaResultadosAI_Mac(resultados){    
    var urlReporte = (window.location.origin.startsWith("http://localhost") ? window.location.origin+"/SistemaComercialEPS/": window.location.origin+"/SISGECO/") + "seguridadComercial/GenerarRepMacReclamo.htm?filename=DuplicadoReclamo&format=pdf&duplicado=true&visorpdf&idCorrReclamo=";
    for(var i in resultados) resultados[i].numeroReclamo = resultados[i].numeroReclamo===undefined ? "OTRO GENER\xD3 EL RECLAMO": "<a id=\u0027btnVerReclamoSR"+i+"\u0027 class=\u0027btnTr\u0027 style=\u0027color:blue\u0027 href=\u0027"+urlReporte+resultados[i].numeroReclamo+"\u0027 target=\u0027_blank\u0027 >"+resultados[i].numeroReclamo+"</a>";    
    $("#tbResultadosAI_Mac").jqGrid('setGridParam', { data: resultados });
    $("#tbResultadosAI_Mac").trigger('reloadGrid');
    var filasSeleccionadas = $("#tbIncidenciaAI_Mac").jqGrid("getGridParam","selarrrow");    
    for(var i in filasSeleccionadas) deshabilitarSolicitudAI_Mac(filasSeleccionadas[i], "ATENDIDO");            
}//================SECCON ENVIAR EMAIL
function enviarEmailAI_Mac(){
    ajaxGeneral("enviarEmailSolicitanteSolictudReclamo.htm",{        
        emailOrigen: $("#txtEmailOrigenAI_Mac").val().trim().toUpperCase(),
        passwordEmailOrigen: $("#txtPasswordEmailOrigenAI_Mac").val(),
        emailDestino: $("#txtEmailDestinoAI_Mac").val().toUpperCase(),
        asunto: $("#txtAsuntoAI_Mac").val(),
        mensaje: $("#txtMensajeAI_Mac").val(),
        numSolicitud: $("#lblSolAI_Mac").html(),
        flagDenegarSolicitud: $("#chkDenSolRecAI_Mac").is(":checked")
        
    }, function(){
        $("#btnEnviarEmailAI_Mac").blur();
        adcoui("#btnEnviarEmailAI_Mac", false);
        setMensaje("#mensajeEnviarEmailAI_Mac", "ENVIANDO EMAIL...", MSG.INFO);
    }, function(datar){            
            ejecutarSuccessDefault(datar, function(msg,data){
            if($("#chkDenSolRecAI_Mac").is(":checked")) deshabilitarSolicitudAI_Mac($("#hddIdFilaSeleccionadaAI_Mac").val(), "ATENDIDO");
            setMensaje("#mensajeEnviarEmailAI_Mac", msg, MSG.INFO2);                        
        }, function(msg){
            setMensaje("#mensajeEnviarEmailAI_Mac", msg, MSG.FRACASO);
        }, function(msg){
            setMensaje("#mensajeEnviarEmailAI_Mac", msg, MSG.EXCEPTION);
        });
    }, function(){}, function(){
        adcoui("#btnEnviarEmailAI_Mac", true);
    });
}
function verificarAntesDeEnviarEmailAI_Mac(){    
    var componentesObligatorios = [
    { id:"#txtEmailOrigenAI_Mac", descripcion:"EMAIL_ORIGEN" },
    { id:"#txtPasswordEmailOrigenAI_Mac", descripcion:"CONTRASE\xD1A" },
    { id:"#txtEmailDestinoAI_Mac", descripcion:"EMAIL_DESTINO" },
    { id:"#txtAsuntoAI_Mac", descripcion:"ASUNTO" },
    { id:"#txtMensajeAI_Mac", descripcion:"MENSAJE" }
    ];
    var camposFaltantes = evaluarCamposVacios(componentesObligatorios);
    if($.trim(camposFaltantes).length!==0) setMensaje("#mensajeEnviarEmailAI_Mac", "CAMPOS FALTANTES " + camposFaltantes, MSG.FRACASO, true);
    else
        if($("#txtPasswordEmailOrigenAI_Mac").val().trim() !== $("#txtPasswordEmailOrigenRepAI_Mac").val().trim())
            setMensaje("#mensajeEnviarEmailAI_Mac", "CONTRASE\xD1AS NO COINCIDEN", MSG.FRACASO, true);        
        else
            if($("#txtEmailOrigenAI_Mac").val().trim().toUpperCase().indexOf("@EPSGRAU.COM.PE") === -1)
                setMensaje("#mensajeEnviarEmailAI_Mac", "CORREO ELECTR\xD3NICO ORIGEN NO ES UN CORREO INSTITUCIONAL", MSG.FRACASO, true);
            else 
                if($("#chkDenSolRecAI_Mac").is(":checked") && $("#tbIncidenciaAI_Mac").getCell($("#hddIdFilaSeleccionadaAI_Mac").val(), 'flagHabilitado') === "false")
                    setMensaje("#mensajeEnviarEmailAI_Mac", "NO SE PUEDE DENEGAR UNA SOLICITUD QUE YA ESTA ATENDIDA", MSG.FRACASO, true);
                else $("#dialog_confirmarEnviarEmailAI_Mac").dialog("open");
}
function cargarEmailAI_Mac(numSolicitud, email){
    setMensaje("#mensajeEnviarEmailAI_Mac", "SE CARG\xD3 EMAIL DEL SOLICITANTE DEL LA SOLICITUD N\xB0 " + numSolicitud, MSG.INFO2);
    $("#txtEmailDestinoAI_Mac").val(email);
}
function deshabilitarSolicitudAI_Mac(id, estado){
    $("#jqg_tbIncidenciaAI_Mac_"+(id)).attr('disabled', true);
    $("#jqg_tbIncidenciaAI_Mac_"+(id)).attr('checked', false);
    //$("#tbIncidenciaAI_Mac").jqGrid("getGridParam","data")[id-1].flagHabilitado = false; // SI SE SETEA DIRECTO A LA TABLA SIN SETCELL NO SE PODRIA TOMAR VALOR CON GETCELL    
    $("#tbIncidenciaAI_Mac").setCell(id, 'flagHabilitado', false);
    $("#tbIncidenciaAI_Mac").setCell(id, 'flagSeleccionado', false);
    $("#tbIncidenciaAI_Mac").setCell(id, 'estadoSolicitud', estado);
}//================SECCON DERIVAR SOLICITUD
function derivarSolicitudAI_Mac(){
    ajaxGeneral("derivarSolicitud.htm",{  
        numSolicitud: $("#lblSolAI_Mac").html(),
        fechaTareaRealizada: $("#txtfechaTareaRealizadaAI_Mac").val(),
        idAreaActual: $("#hddIdAreaAI_Mac").val().toUpperCase(),
        tareaAreaActual: $("#txtTareaAreaActualAI_Mac").val(),
        idAreaSiguiente: $("#txtIdAreaSiguienteAI_Mac").val(),
        tareaAreaSiguiente: $("#txtTareaAreaSiguienteAI_Mac").val()        
    }, function(){
        adcoui("#btnAtenderSolicitudAI_Mac",false);        
        setMensaje("#mensajeDerivarAI_Mac", "DERIVANDO SOLICITUD...",1);    
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeDerivarAI_Mac").html(msg);
            deshabilitarSolicitudAI_Mac($("#hddIdFilaSeleccionadaAI_Mac").val(), "ATENDIDO");
            setMensaje("#mensajeDerivarAI_Mac", msg, MSG.INFO2);                        
        }, function(msg){
            setMensaje("#mensajeDerivarAI_Mac", msg, MSG.FRACASO, true);
        }, function(msg){
            setMensaje("#mensajeDerivarAI_Mac", msg, MSG.EXCEPTION, true);
        });
    }, function(){}, function(){
        adcoui("#btnAtenderSolicitudAI_Mac", true);
    });        
}
function verificarAntesDeDerivarAI_Mac(){    
    var componentesObligatorios = [    
    {   id:"#hddNumSolicitudAI_Mac", descripcion:"NUMERO_SOLICITUD" },
    {   id:"#txtTareaAreaActualAI_Mac", descripcion:"TAREA_REALIZADA" },
    {   id:"#txtfechaTareaRealizadaAI_Mac", descripcion:"FECHA_DE_TAREA_REALIZADA" },
    {   id:"#txtIdAreaSiguienteAI_Mac", descripcion:"&Aacute;REA_DERIVACI&Oacute;N" },
    {   id:"#txtTareaAreaSiguienteAI_Mac", descripcion:"TAREA_A_REALIZAR" }
    ];
    var mensaje = evaluarCamposVacios(componentesObligatorios, null, true, null);           
    if($.trim(mensaje).length!=0) $("#mensajeDerivarAI_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+" </span>");
    else{
        var areaDestino=$.trim($("#txtIdAreaSiguienteAI_Mac").val());                
        if(areaDestino==$.trim( $("#hddIdAreaAI_Mac").val())){
            $("#mensajeDerivarAI_Mac").html("<span class='lbFracaso'>NO PUEDE DERIVAR A LA MISMA &Aacute;REA. ELEGIR OTRA &Aacute;REA </span>");
            $("txtIdAreaSiguienteAI_Mac").focus();
        }else{
            $("#mensajeDerivarAI_Mac").html("");
            $("#dialog_derivarSolicitudAI_Mac" ).dialog("open");            
        }             
    }
}//================SECCON ANULAR SOLICITUD
function anularSolicitudAI_Mac(){
    ajaxGeneral("anularSolicitudServicio.htm",{  
        numSolicitud: $("#lblSolAI_Mac").html(),
        motivo: $("#txtObservacionAnularAI_Mac").val()        
    }, function(){
        adcoui("#btnAnularAI_Mac",false);        
        setMensaje("#mensajeAnularAI_Mac", "ANULANDO SOLICITUD...",1);    
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeAnularAI_Mac").html(msg);
            deshabilitarSolicitudAI_Mac($("#hddIdFilaSeleccionadaAI_Mac").val(), "ANULADO");
            setMensaje("#mensajeAnularAI_Mac", msg, MSG.INFO2);                        
        }, function(msg){
            setMensaje("#mensajeAnularAI_Mac", msg, MSG.FRACASO, true);
        }, function(msg){
            setMensaje("#mensajeAnularAI_Mac", msg, MSG.EXCEPTION, true);
        });
    }, function(){}, function(){
        adcoui("#btnAnularAI_Mac", true);
    });        
}
function verificarAntesDeAnularAI_Mac(){    
    var componentesObligatorios = [
    {   id:"#hddNumSolicitudAI_Mac", descripcion:"NUMERO_SOLICITUD" },
    {   id:"#txtObservacionAnularAI_Mac", descripcion:"OBSERVACION" }
    ];
    var mensaje = evaluarCamposVacios(componentesObligatorios, null, true, null);           
    if($.trim(mensaje).length!=0) $("#mensajeAnularAI_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+" </span>");
    else{
        $("#mensajeAnularAI_Mac").html("");
        $("#dialog_anularSolicitudAI_Mac" ).dialog("open");                     
    }
}

function limpiarTodasTablasAI_Mac(){   
    $("#tbIncidenciaAI_Mac").clearGridData();
    limpiarTodasTablasMenosPrincipalAI_Mac();
}
function limpiarTodasTablasMenosPrincipalAI_Mac(){       
    $("#tbRecibosAI_Mac").clearGridData();
    $("#tbDocumentosAdjuntosAI_Mac").clearGridData();
    $("#tbSeguimientoSolicitudAI_Mac").clearGridData();    
}
function limpiarTextoAI_Mac(){
    $(".clDetalleAI_Mac").html("");
    $(".clDetalleAI_Mac").val("");
    $(".clEmailAI_Mac").val("");    
    $(".clDerivarAI_Mac").val("");
    $(".clAnularAI_Mac").val("");
    $("#hddIdFilaSeleccionadaAI_Mac").val("");
    $("#hddNumSolicitudAI_Mac").val("");
}
function ponerMensajeAI_Mac(mensaje){
    setMensaje("#divMensajeAI_Mac", mensaje, MSG.INFO2);
    setMensaje("#mensajeDetalleAI_Mac", mensaje, MSG.INFO2);
    setMensaje("#mensajeDocumentosCargadosAI_Mac", mensaje, MSG.INFO2);
    setMensaje("#mensajeSeguimientoAI_Mac", mensaje, MSG.INFO2);
    setMensaje("#mensajeEnviarEmailAI_Mac", mensaje, MSG.INFO2);
    setMensaje("#mensajeDerivarAI_Mac", mensaje, MSG.INFO2);
    setMensaje("#mensajeAnularAI_Mac", mensaje, MSG.INFO2);
}
