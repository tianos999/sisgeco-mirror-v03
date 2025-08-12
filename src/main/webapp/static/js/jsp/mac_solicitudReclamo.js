
function ready_mac_solicitudReclamo() {    
    crearComponentesSR_Mac();
    asignarEventosSR_Mac();
}
function after_ready_mac_solicitudReclamo(){
    var idProvincia = $("#txtIdProvinciaSR_Mac").val();
    var idDistrito = $("#txtIdDistritoSR_Mac").val();
    if(idProvincia.trim() !== "" && idDistrito.trim() !== "") buscarSolicitudReclamoSR_Mac(idProvincia, idDistrito);
    $("#txtEmailOrigenSR_Mac").val($("#hddEmailZonalSR_Mac").val());
    $("#txtPasswordEmailOrigenSR_Mac").val($("#hddContrasenaEmailZonalSR_Mac").val());
    $("#txtPasswordEmailOrigenRepSR_Mac").val($("#hddContrasenaEmailZonalSR_Mac").val());
    generarTipologiasSR_Mac();
}
function crearComponentesSR_Mac() {
    $("#btnBuscarSR_Mac").button();
    $("#btnGenerarReclamoDesdeSolicitudSR_Mac").button();
    $("#btnEnviarEmailSR_Mac").button();
    $("#btnAgregarObsAdiSR_Mac").button();
    $("#btnAtenderSolicitudSR_Mac").button();
    $("#btnAnularSR_Mac").button();
    estilizaBoton("#btnBuscarSR_Mac", BTN.BUSCAR);
    estilizaBoton("#btnGenerarReclamoDesdeSolicitudSR_Mac", BTN.GENERAR);
    estilizaBoton("#btnEnviarEmailSR_Mac", BTN.ATENDER_ENVIAR);
    estilizaBoton("#btnAgregarObsAdiSR_Mac", BTN.EDITAR);
    estilizaBoton("#btnAtenderSolicitudSR_Mac", BTN.GUARDAR);
    estilizaBoton("#btnAnularSR_Mac", BTN.ELIMINAR);
    cargaDataAutoComp(datosSR_Mac.listaProvincias, "#txtIdProvinciaSR_Mac", "#txtDescProvinciaSR_Mac", "#txtIdDistritoSR_Mac",
            function (idProvincia) {
                obtenerDistritos(idProvincia, datosSR_Mac.usuarioDistrito, "#txtIdDistritoSR_Mac", "#txtDescDistritoSR_Mac", "#txtIdEstadoAtencionSolicitudSR_Mac");
            });
    var dataAutoSeleccionaProvinciaDistrito = {
        usuarioProvincia: datosSR_Mac.usuarioProvincia,
        usuarioDistrito: datosSR_Mac.usuarioDistrito,
        usuarioZonal: datosSR_Mac.usuarioZonal,
        idCompProvincia: "#txtIdProvinciaSR_Mac",
        descCompProvincia: "#txtDescProvinciaSR_Mac",
        idCompDistrito: "#txtIdDistritoSR_Mac",
        descCompDistrito: "#txtDescDistritoSR_Mac",
        idCompSiguiente: "#txtIdEstadoAtencionSolicitudSR_Mac"
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);    
    var listaEstadoAtencionSolicitud = datosSR_Mac.listaEstadoAtencionSolicitud;
    listaEstadoAtencionSolicitud.push({
        id: "-1",
        descripcion: "TODOS"
    });
    listaEstadoAtencionSolicitud.sort(sortById);
    cargaDataAutoComp(listaEstadoAtencionSolicitud, "#txtIdEstadoAtencionSolicitudSR_Mac", "#txtDescEstadoAtencionSolicitudSR_Mac", "#btnBuscarSR_Mac");
    cargaDataAutoComp(datosSR_Mac.listaTipoAreaSolicitud,"#txtIdAreaSiguienteSR_Mac","#txtDescAreaSiguienteSR_Mac","#txtTareaAreaSiguienteDS_Mac");
    crearDialogMensajeConfirmacion( "#dialog_confirmarGenerarReclamoSR_Mac" ,null, function(){generarReclamoDesdeSolicitudSR_Mac($("#dialog_confirmarGenerarReclamoSR_Mac").data('solicitudes'));}, null, "&#191; DESEA GENERAR RECLAMO(S) ?");    
    crearDialogMensajeConfirmacion( "#dialog_confirmarEnviarEmailSR_Mac" ,null, function(){enviarEmailSR_Mac();}, null, "&#191; DESEA ENVIAR EMAIL ?");
    crearDialogMensajeConfirmacion( "#dialog_derivarSolicitudSR_Mac" ,null, function(){derivarSolicitudSR_Mac();}, null, "&#191; DESEA DERIVAR SOLICITUD ?");        
    crearDialogMensajeConfirmacion( "#dialog_anularSolicitudSR_Mac" ,null, function(){anularSolicitudSR_Mac();}, null, "&#191; DESEA ANULAR SOLICITUD ?");        
    $("#txtfechaTareaRealizadaSR_Mac").datepicker({
        firstDay: 1, 
        maxDate: datosSR_Mac.fechaActual,
        defaultDate: datosSR_Mac.fechaActual
    });
    crearTablaSolicitudReclamoSR_Mac();
    crearTablaRecibosSR_Mac();
    crearTablaDocumentosAdjuntosSR_Mac();
    crearTablaSeguimientoSR_Mac();
    crearTablaResultadoSR_Mac();
}
function asignarEventosSR_Mac() {
    $("#btnBuscarSR_Mac").click(function () {verificarCamposBuscarSR_Mac();});
    $("#btnAgregarObsAdiSR_Mac").click(function () {agregarObservacionAdicionalSR_Mac();});
    $("#btnGenerarReclamoDesdeSolicitudSR_Mac").click(function () {verificarAntesDeGenerarReclamoSR_Mac();});
    $("#btnEnviarEmailSR_Mac").click(function () {verificarAntesDeEnviarEmailSR_Mac();});
    $("#chkReqInsSelSR_Mac").click(function () {
        if ($("#chkReqInsSelSR_Mac").is(":checked")) $("#tbSolicitudReclamoSR_Mac").setCell($("#hddIdFilaSeleccionadaSR_Mac").val(), 'requiereInspeccion', "SI");
        else $("#tbSolicitudReclamoSR_Mac").setCell($("#hddIdFilaSeleccionadaSR_Mac").val(), 'requiereInspeccion', "NO");
    });
    $("#chkSolVerPosSR_Mac").click(function () {
        if ($("#chkSolVerPosSR_Mac").is(":checked")) $("#tbSolicitudReclamoSR_Mac").setCell($("#hddIdFilaSeleccionadaSR_Mac").val(), 'solicitaVerificacionPosterior', true);
        else $("#tbSolicitudReclamoSR_Mac").setCell($("#hddIdFilaSeleccionadaSR_Mac").val(), 'solicitaVerificacionPosterior', false);
    });
    $("#btnAtenderSolicitudSR_Mac").click(function () {verificarAntesDeDerivarSR_Mac();});
    $("#btnAnularSR_Mac").click(function () {verificarAntesDeAnularSR_Mac();});
    asignarValorAC("#txtIdEstadoAtencionSolicitudSR_Mac", "#txtDescEstadoAtencionSolicitudSR_Mac", '-1');
    asignarValorAC("#txtIdAreaSiguienteSR_Mac", "#txtDescAreaSiguienteSR_Mac", '0');
}
function verificarCamposBuscarSR_Mac() {
    var prueba = [
        {id: "#txtIdProvinciaSR_Mac", descripcion: "PROVINCIA"},
        {id: "#txtIdDistritoSR_Mac", descripcion: "DISTRITO"},
        {id: "#txtIdEstadoAtencionSolicitudSR_Mac", descripcion: "ESTADO_ATENCION"}
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if ($.trim(mensaje).length !== 0)
        setMensaje("#divMensajeSR_Mac", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
    else {
        var idProvincia = $("#txtIdProvinciaSR_Mac").val();
        var idDistrito = $("#txtIdDistritoSR_Mac").val();
        var idEstadoAtencion = $("#txtIdEstadoAtencionSolicitudSR_Mac").val();
        buscarSolicitudReclamoSR_Mac(idProvincia, idDistrito, idEstadoAtencion);
    }
}

function crearTablaSolicitudReclamoSR_Mac() {
    var lastSel;
    $("#tbSolicitudReclamoSR_Mac").jqGrid({
        datatype: "local",//Para que cargue datos                
        editurl:'clientArray', //al editar sale error si no se pone
        height: 'auto',
        width: '750',
        rowNum: 10,
        rowList: [10],
        colNames: ['ID', 'SEL', 'N\xB0 SOLICITUD RECLAMO', 'N\xB0 SOLICITUD.', 'N\xB0 SOL', 'FECHA', 'SUM.', 'SUM.', 'TIPO', 'INS', 'ESTADO', 'SOLICITANTE', 'TEL\xC9FONO', 'EMAIL', 'HABILITADO', 'OBS. ADICIONAL', 'SOL VER POS', 'ID TIPO RECLAMO'],
        colModel: [
            { name: 'id', index:'id', width:1, align:'center', sortable:false, hidden:true},
            { name: 'flagSeleccionado', index: 'flagSeleccionado', width: 1, hidden: true },
            { name: 'numSolicitudReclamo', index: 'numSolicitudReclamo', width: 1, align: 'center', search: true, hidden: true },
            { name: 'numSolicitud', index: 'numSolicitud', width: 1, align: 'center', search: true, hidden: true },
            { name: 'numSolicitudAux', index: 'numSolicitudAux', width: 2, search: true, align: 'center' },                        
            { name: 'fecha', index: 'fecha', width: 2, align: 'center', search: true },
            { name: 'numInscripcion', index: 'numInscripcion', width: 3, align: 'center', search: true, hidden: true },
            { name: 'numInscripcionAux', index: 'numInscripcionAux', width: 1, align: 'center', search: true },
            { name: 'idCorrTipoReclamoProblema', index: 'idCorrTipoReclamoProblema', width: 1, align: 'center', search: true, editable: true, edittype: "text", editoptions:{ dataInit: function(elem){value: tipologiasSR_Mac(elem);}} },
            { name: 'requiereInspeccion', index: 'requiereInspeccion', width: 1, align: 'center'},
            { name: 'estadoSolicitud', index: 'estadoSolicitud', width: 2, align: 'center', search: true },            
            { name: 'nombreCompleto', index: 'nombreCompleto', width: 7, align: 'center', search: true },            
            { name: 'telefonoCelular', index: 'telefonoCelular', width: 2, align: 'center', search: true },
            { name: 'email', index: 'email', width: 2, align: 'center', search: true },
            { name: 'flagHabilitado', index: 'flagHabilitado', width: 1, align: 'center', hidden: true },
            { name: 'observacionAdicional', index: 'observacionAdicional', width: 1, align: 'center', hidden: true },           
            { name: 'solicitaVerificacionPosterior', index: 'solicitaVerificacionPosterior', width: 1, align: 'center', hidden: true },
            { name: 'idTipoReclamoT', index: 'idTipoReclamoT', width: 1, align: 'center', hidden: true }           
            
        ],
        multiselect: true,
        pager: "#pTbSolicitudReclamoSR_Mac",
        viewrecords: true,        
        sortname: 'numSolicitud',
        caption: "SOLICITUD DE RECLAMOS",
        loadComplete: function(){
            //USAMOS UN ID ESPECIFICO Y NO EL QUE VIENE POR DEFECTO CON EL MULTISELEC PARA PODER OBETENR UNA EDICION AL HACER GETGRIDPARAM
            //AL USAR UN ID ESPECIFICO SE VA A CAMBIAR LA FORMA DE SELECCIONAR POR POR PAGINAS
            $("#cb_"+($("#tbSolicitudReclamoSR_Mac")[0].id)).attr('checked', $("#hddSelectionAllSR_Mac").val() === "true");
            var listaDetalle = $("#tbSolicitudReclamoSR_Mac").jqGrid("getGridParam","data"); //TODOS LOS DATAOS QUE SE CARGARON EN LA TABLA            
            //POR ESTE METODO SE RECORREN TODAS LAS FILAS PARA SETEAR SI LA FILA ESTA SELCCIONADA Y HABILITADA (PERO AL USAR BUSCAR POR COLUMNA LAS FILAS DESHABILITADAS SE ACTIVAN)
//            var filas = $("#tbSolicitudReclamoSR_Mac").jqGrid("getGridParam","records"); // NUMERO DE FILAS TOTALES POR TABLA            
//            for (var i=0; i < filas; i++) { if(listaDetalle[i].flagSeleccionado) $("#tbSolicitudReclamoSR_Mac").jqGrid('setSelection',i+1, true); if(!listaDetalle[i].flagHabilitado) $("#jqg_tbSolicitudReclamoSR_Mac_"+(i+1)).attr('disabled', true); }
            //MEJORADO: POR ESTE METODO SOLO SE RECORRE LAS FILAS DE LA PAGINA ACTUAL PARA SETEAR SI LA FILA ESTA SELCCIONADA Y HABILITADA (AL USAR BUSCAR POR COLUMNA LAS FILAS DESHABILITADAS NO SE ACTIVAN)
            var ids = $("#tbSolicitudReclamoSR_Mac").jqGrid('getDataIDs'); // OBTIENE LOS ID DE LAS FILAS DE LA TABLA (ID ASIGANDO POR JQUER, Y COINCIDE CON EL ID QUE SE ASIGNRO EN data[i].id)                        
            for (var i=0; i < ids.length; i++) {                
                //console.log("i: " + i + "| ids["+i+"]: " + ids[i] + "| listaDetalle[" + Number(ids[i]-1) + "].flagSeleccionado: " + listaDetalle[ids[i]-1].flagSeleccionado + "| listaDetalle[" + Number(ids[i]-1) + "].flagHabilitado: " + listaDetalle[ids[i]-1].flagHabilitado);                
                // INDICE EN listaDetalle[] PARA UNA FILA SERA IGUAL AL ID EN ID[] - 1.
                if(listaDetalle[ids[i]-1].flagSeleccionado) $("#tbSolicitudReclamoSR_Mac").jqGrid('setSelection',ids[i], true);
                if(!listaDetalle[ids[i]-1].flagHabilitado) $("#jqg_tbSolicitudReclamoSR_Mac_"+(ids[i])).attr('disabled', true);                
            }
        },
        onSelectRow: function (id, status) {            
            //console.log("onSelectRow: " + " - id: " + id + " - status: " + status + " - lastSel: " + lastSel);
            jQuery("#tbSolicitudReclamoSR_Mac").editRow(id, true);// CADA VEZ QUE SELECCIONEMOS LA FILA SE HARA EDITABLE
            if (id && id !== lastSel) jQuery("#tbSolicitudReclamoSR_Mac").saveRow(lastSel, true, 'clientArray');                
            lastSel = id;
            seleccionaDeseleccionaFilaTablaSR_Mac(id, status);
            //cargarEmailSR_Mac($("#tbSolicitudReclamoSR_Mac").getCell(id, 'numSolicitud'), $("#tbSolicitudReclamoSR_Mac").getCell(id, 'email')); // SE cargara cuando se seleccione la solicitud
        },
        onSelectAll: function(rowid, status){            
            $("#hddSelectionAllSR_Mac").val(status);
            seleccionaDeseleccionaTodoTablaSR_Mac(status);            
            var checksInhabilitados = $("tr.jqgrow > td > input.cbox:disabled", $("#tbSolicitudReclamoSR_Mac")[0]); // checkbox que estna disabilitados
            checksInhabilitados.removeAttr("checked"); // se quitan el check            
            var rowsConChecksInhabilitados = $("#tbSolicitudReclamoSR_Mac").find("tr.jqgrow:has(td > input.cbox:unchecked)"); //El selectAll muestra la fila con un estilo como si estuviera activado. Quitamos el estilo
            rowsConChecksInhabilitados.removeClass("ui-state-highlight");
        },
        ondblClickRow:function(id, iRow, iCol, e){
            //console.log("DOBLECLICL: rowid: " + id + "/ iRow: " + iRow + " / iCol: " + iCol);
            //cargarEmailSR_Mac($("#tbSolicitudReclamoSR_Mac").getCell(id, 'numSolicitud'), $("#tbSolicitudReclamoSR_Mac").getCell(id, 'email'));
        },
        beforeSelectRow: function(rowid, e) {
            //console.log("beforeSelectRow: " + rowid);
            $("#hddIdFilaSeleccionadaSR_Mac").val(rowid);
            return !$("#jqg_tbSolicitudReclamoSR_Mac_"+(rowid)).is(':disabled'); //Para no permitir seleccion de los desactivados. Deshabilita el onSelectRow
        }
    });    
    $.addBtnImprimir("#tbSolicitudReclamoSR_Mac");
    $.addFuncBuscar("#tbSolicitudReclamoSR_Mac");
}
function crearTablaRecibosSR_Mac() {    
    $("#tbRecibosSR_Mac").jqGrid({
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
        pager: "#pTbRecibosSR_Mac",
        viewrecords: true,
        sortname: 'fecha',
        caption: "RECIBOS"
    });
    $.addBtnImprimir("#tbRecibosSR_Mac");
    $.addFuncBuscar("#tbRecibosSR_Mac");
}
function crearTablaDocumentosAdjuntosSR_Mac() {    
    $("#tbDocumentosAdjuntosSR_Mac").jqGrid({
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
        pager: "#pTbDocumentosAdjuntosSR_Mac",
        viewrecords: true,
        sortname: 'numSolicitud',
        caption: "DOCUMENTOS ADJUNTOS"
    });
    $.addBtnImprimir("#tbDocumentosAdjuntosSR_Mac");
    $.addFuncBuscar("#tbDocumentosAdjuntosSR_Mac");
}
function crearTablaSeguimientoSR_Mac() {    
    $("#tbSeguimientoSolicitudSR_Mac").jqGrid({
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
        pager: "#pTbSeguimientoSolicitudSR_Mac",
        gridComplete: function () {
            cambiarTitle($("#tbSeguimientoSolicitudSR_Mac").jqGrid('getGridParam', 'data'), 'tbSeguimientoSolicitudSR_Mac', 'numSeguimiento', 'idUsuario', 'desUsuario');
        }

    }).navGrid("#tbSeguimientoSolicitudSR_Mac", {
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
    $.addBtnImprimir("#tbSeguimientoSolicitudSR_Mac");
}
function crearTablaResultadoSR_Mac() {    
    $("#tbResultadosSR_Mac").jqGrid({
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
        pager: "#pTbResultadosSR_Mac",
        viewrecords: true,
        sortname: 'numeroSolicitud',
        caption: "RESULTADOS"
    });
    $.addBtnImprimir("#tbResultadosSR_Mac");
    $.addFuncBuscar("#tbResultadosSR_Mac");
}
function seleccionaDeseleccionaFilaTablaSR_Mac(numeroFila, check){    
    var listaDetalle = $("#tbSolicitudReclamoSR_Mac").jqGrid("getGridParam","data");                
    listaDetalle[numeroFila-1].flagSeleccionado = check;
}
function seleccionaDeseleccionaTodoTablaSR_Mac(check){
    var listaDetalle = $("#tbSolicitudReclamoSR_Mac").jqGrid("getGridParam","data");
    for(var i in listaDetalle) if(!$("#jqg_tbSolicitudReclamoSR_Mac_"+(i+1)).is(':disabled')) listaDetalle[i].flagSeleccionado = check;    
}//================SECCON BUSCAR SOLICITUD
function buscarSolicitudReclamoSR_Mac(idProvincia, idDistrito, idEstadoAtencion){
    ajaxGeneral("buscarSolicitudesReclamos.htm",{        
        idProvincia: idProvincia,        
        idDistrito: idDistrito,
        idEstadoAtencion: idEstadoAtencion
    }, function(){
        $("#btnBuscarSR_Mac").blur();
        $("#chkReqInsSelSR_Mac").hide();
        $("#chkReqInsSelSR_Mac").attr("checked" , false);
        $("#chkDenSolRecSR_Mac").attr("checked" , false);        
        ponerMensajeSR_Mac("");
        limpiarTodasTablasSR_Mac();
        limpiarTextoSR_Mac();
        setMensaje("#divMensajeSR_Mac", "BUSCANDO...", MSG.INFO);
        adcoui("#btnBuscarSR_Mac", false);
        adcoui("#btnGenerarReclamoDesdeSolicitudSR_Mac", false);        
        $("#hddSelectionAllSR_Mac").val("false");        
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);
            setMensaje("#divMensajeSR_Mac", msg, MSG.INFO2);
            adcoui("#btnGenerarReclamoDesdeSolicitudSR_Mac", true);
            llenarTablaSolicitudReclamoSR_Mac(datat);
        }, function(msg){            
            setMensaje("#divMensajeSR_Mac", msg, MSG.FRACASO);
        }, function(msg){            
            setMensaje("#divMensajeSR_Mac", msg, MSG.EXCEPTION);
        });
    }, function(){}, function(){
        adcoui("#btnBuscarSR_Mac", true);
        adcoui("#btnGenerarReclamoDesdeSolicitudSR_Mac", true);
    });
}
function llenarTablaSolicitudReclamoSR_Mac(data){        
    var urlReporte = (window.location.origin.startsWith("http://localhost") ? window.location.origin+"/SistemaComercialEPS/": window.location.origin+"/SISGECO/") + "seguridadComercial/GenerarRep_Mac_Solitud_Servicios_Jasper.htm?filename=DuplicadoSolicitud&tipo=2&format=pdf&duplicado=true&visorpdf&nro_solicitud=";
    var urlCuentaCorriente = (window.location.origin.startsWith("http://localhost") ? window.location.origin+"/SistemaComercialEPS/": window.location.origin+"/SISGECO/") + "seguridadComercial/ImprimirCuentaCorriente.htm?filename=reporte&format=pdf&visorpdf&numInscripcion=";
    var con = 1;
    for(var i in data) {        
        data[i].id = con++; // para que se gaurdar cambios hechos en celdas editadas debe haber un id diferente al del multiselect
        data[i].numSolicitudAux = "<input type=\u0027button\u0027 id=\u0027btnNumSolicitudSR"+i+"\u0027 class=\u0027btnTr\u0027 "+"onclick=\u0027buscarDetalleSolicitudReclamo("+data[i].numSolicitud+")\u0027 "+ "value=\u0027"+data[i].numSolicitud+"\u0027>";
        data[i].fecha = "<a id=\u0027btnVerSolicitudSR"+i+"\u0027 class=\u0027btnTr\u0027 style=\u0027color:blue\u0027 href=\u0027"+urlReporte + data[i].numSolicitud+"\u0027 target=\u0027_blank\u0027 >"+data[i].fecha+"</a>";
        data[i].numInscripcionAux = "<a id=\u0027btnVerSolicitudSR"+i+"\u0027 class=\u0027btnTr\u0027 style=\u0027color:blue\u0027 href=\u0027"+urlCuentaCorriente + data[i].numInscripcion+"\u0027 target=\u0027_blank\u0027 >"+data[i].numInscripcion+"</a>";        
        data[i].requiereInspeccion = requiereInspeccionSR_Mac(data[i].idCorrTipoReclamoProblema.toString());
        //console.log(data[i].id + " - " + data[i].numSolicitud);
    }
    $("#tbSolicitudReclamoSR_Mac").jqGrid('setGridParam', { data: data });
    $("#tbSolicitudReclamoSR_Mac").trigger('reloadGrid');
}//================SECCON BUSCAR DETALLE SOLICITUD Y GENERAR RECLAMO
function buscarDetalleSolicitudReclamo(numSolicitud){          
    ajaxGeneral("buscarDetalleSolicitudReclamo.htm",{        
        numSolicitud: numSolicitud
    }, function(){
        $("#btnBuscarSR_Mac").blur();
        ponerMensajeSR_Mac("");
        setMensaje("#divMensajeSR_Mac", "BUSCANDO DETALLE...", MSG.INFO);        
        $("#chkReqInsSelSR_Mac").hide();
        $("#chkReqInsSelSR_Mac").attr("checked" , false);
        $("#chkSolVerPosSR_Mac").hide();
        $("#chkSolVerPosSR_Mac").attr("checked" , false);
        $("#chkDenSolRecSR_Mac").attr("checked" , false);
        $("#tbSolicitudReclamoSR_Mac").setCell($("#hddIdFilaSeleccionadaSR_Mac").val(), 'idCorrTipoReclamoProblema', " ");
        $("#tbSolicitudReclamoSR_Mac").setCell($("#hddIdFilaSeleccionadaSR_Mac").val(), 'requiereInspeccion', " ");        
        limpiarTodasTablasMenosPrincipalSR_Mac();
        limpiarTextoSR_Mac();        
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);
            setMensaje("#divMensajeSR_Mac", msg, MSG.INFO2);
            ponerMensajeSR_Mac(msg);
            llenarDetalleSolicitudReclamoSR_Mac(datat);            
        }, function(msg){
            setMensaje("#divMensajeSR_Mac", msg, MSG.FRACASO);
        }, function(msg){
            setMensaje("#divMensajeSR_Mac", msg, MSG.EXCEPTION);
        });
    }, function(){}, function(){});
}
function llenarDetalleSolicitudReclamoSR_Mac(data){    
    //DETALLE    
    var solicitudServicioReclamo = data.solicitudServicioReclamo;
    $("#lblSolSR_Mac").html(solicitudServicioReclamo.numSolicitud);
    $("#hddNumSolicitudSR_Mac").val(solicitudServicioReclamo.numSolicitud);
    $("#lblFecSolSR_Mac").html(solicitudServicioReclamo.fecha);
    $("#lblTitSR_Mac").html(solicitudServicioReclamo.nombreCompletoTitular);
    $("#lblTipSolSR_Mac").html(solicitudServicioReclamo.desTipoSolicitanteReclamo);
    $("#lblSumSR_Mac").html(solicitudServicioReclamo.numInscripcion);
    $("#lblDirPreSR_Mac").html(solicitudServicioReclamo.direccionPredio);
    $("#lblTipRecProSelSR_Mac").html(solicitudServicioReclamo.tipoReclamoProblema.toUpperCase());
    $("#lblFunRecSR_Mac").html(solicitudServicioReclamo.fundamentoReclamo);
    $("#lblRecGenSR_Mac").html(solicitudServicioReclamo.idCorrReclamoGenerado);
    $("#lblFecRecGenSR_Mac").html(solicitudServicioReclamo.fechaReclamoGenerado);
    $("#lblTipFinSR_Mac").html(solicitudServicioReclamo.idCorrTipoReclamoProblemaFinal === "" ? "" : solicitudServicioReclamo.idCorrTipoReclamoProblemaFinal + " - " + descripcionTipologiaSR_Mac(solicitudServicioReclamo.idCorrTipoReclamoProblemaFinal.toString()));    
    $("#lblReqInsFinSR_Mac").html(solicitudServicioReclamo.requiereInspeccionFinal);    
    var requiereInspeccion = $.trim($("#tbSolicitudReclamoSR_Mac").getCell($("#hddIdFilaSeleccionadaSR_Mac").val(), 'idCorrTipoReclamoProblema')).length > 0 ? requiereInspeccionSR_Mac($("#tbSolicitudReclamoSR_Mac").getCell($("#hddIdFilaSeleccionadaSR_Mac").val(), 'idCorrTipoReclamoProblema')) : "";
    (requiereInspeccion === 'OP' && $("#tbSolicitudReclamoSR_Mac").getCell($("#hddIdFilaSeleccionadaSR_Mac").val(), 'flagHabilitado') === "true") ? $("#chkReqInsSelSR_Mac").show() : $("#chkReqInsSelSR_Mac").hide();
    $("#lblReqInsSelSR_Mac").html(requiereInspeccion);
    
    //DOCUMENTOS
    var urlReporte = (window.location.origin.startsWith("http://localhost") ? window.location.origin+"/SistemaComercialEPS/": window.location.origin+"/SISGECO/") + "seguridadComercial/duplicadoReciboFacturacionBySuministroPeriodo.htm?filename=DuplicadoReciboFacturacion&format=pdf&visorpdf&numSuministro=";
    var numInscripcion = solicitudServicioReclamo.numInscripcion;//$("#tbSolicitudReclamoSR_Mac").getCell($("#hddIdFilaSeleccionadaSR_Mac").val(), 'numInscripcion');
    
    for(var i in data.listaRecibos) data.listaRecibos[i].periodo = "<a id=\u0027btnVerSR"+i+"\u0027 class=\u0027btnTr\u0027 style=\u0027color:blue\u0027 href=\u0027"+urlReporte+numInscripcion+"&idPeriodoMes="+data.listaRecibos[i].periodo.split("/")[0]+"&idPeriodoAnio="+data.listaRecibos[i].periodo.split("/")[1]+"\u0027 target=\u0027_blank\u0027 >"+data.listaRecibos[i].periodo+"</a>";
    $("#tbRecibosSR_Mac").jqGrid('setGridParam', { data: data.listaRecibos });
    $("#tbRecibosSR_Mac").trigger('reloadGrid');    
    for(var i in data.listaDocumentosAdjuntos) data.listaDocumentosAdjuntos[i].url = "<a id=\u0027btnVerDocAdjSR"+i+"\u0027 class=\u0027btnTr\u0027 style=\u0027color:blue\u0027 href=\u0027"+data.listaDocumentosAdjuntos[i].url+"\u0027 target=\u0027_blank\u0027 >VER</a>";
    $("#tbDocumentosAdjuntosSR_Mac").jqGrid('setGridParam', { data: data.listaDocumentosAdjuntos });
    $("#tbDocumentosAdjuntosSR_Mac").trigger('reloadGrid');
    //SEGUIMIENTO
    $("#tbSeguimientoSolicitudSR_Mac").jqGrid('setGridParam', { data: data.listaSeguimientoSolicitud });
    $("#tbSeguimientoSolicitudSR_Mac").trigger('reloadGrid');
    //EMAIL            
    $("#txtEmailDestinoSR_Mac").val($("#tbSolicitudReclamoSR_Mac").getCell($("#hddIdFilaSeleccionadaSR_Mac").val(), 'email'));
    $("#chkDenSolRecSR_Mac").attr("checked",false);
    $("#chkDenSolRecSR_Mac").attr("disabled", $("#tbSolicitudReclamoSR_Mac").getCell($("#hddIdFilaSeleccionadaSR_Mac").val(), 'flagHabilitado') === "false");
}
function agregarObservacionAdicionalSR_Mac(){        
    if($("#jqg_tbSolicitudReclamoSR_Mac_"+($("#hddIdFilaSeleccionadaSR_Mac").val().trim())).is(':disabled')) {
        setMensaje("#mensajeDetalleSR_Mac", "NO SE PUEDE AGREGAR OBSERVACION A UNA SOLICITUD DESHABILITADA", MSG.FRACASO);
        return false;
    }
    if($("#hddIdFilaSeleccionadaSR_Mac").val().trim().length === 0) {
        setMensaje("#mensajeDetalleSR_Mac", "NO HA SELECCIONADO SOLICITUD", MSG.FRACASO);
        return false;
    }
    if($("#txtObsAdiSR_Mac").val().trim().length === 0) {
        setMensaje("#mensajeDetalleSR_Mac", "CAMPO OBSERVACI\xD3N VAC\xEDO", MSG.FRACASO);
        return false;
    }                                    
    $("#tbSolicitudReclamoSR_Mac").setCell($("#hddIdFilaSeleccionadaSR_Mac").val(), 'observacionAdicional', $("#txtObsAdiSR_Mac").val().toUpperCase());
    $("#lblObsSR_Mac").html($("#txtObsAdiSR_Mac").val().toUpperCase());
    setMensaje("#mensajeDetalleSR_Mac", "CAMPO OBSERVACI\xD3N AGREGADO", MSG.INFO2);
}
//function eventCambiaTextoObservacionSR_Mac(){    
//    setMensaje("#mensajeDetalleSR_Mac", "", MSG.INFO2);
//}
function generarReclamoDesdeSolicitudSR_Mac(solicitudes){             
    ajaxGeneral("generarReclamoDesdeSolicitud.htm",{  
        arraySolicitudes: JSON.stringify(solicitudes)
    }, function(){
        $("#btnBuscarSR_Mac").blur();
        setMensaje("#divMensajeSR_Mac", "REGISTRANDO...", MSG.INFO);
        adcoui("#btnBuscarSR_Mac", false);
        adcoui("#btnGenerarReclamoDesdeSolicitudSR_Mac", false);        
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            var resultados = JSON.parse(data);
            llenarTablaResultadosSR_Mac(resultados);
            setMensaje("#divMensajeSR_Mac", msg, MSG.INFO2);
            adcoui("#btnGenerarReclamoDesdeSolicitudSR_Mac", true);            
        }, function(msg){
            setMensaje("#divMensajeSR_Mac", msg, MSG.FRACASO);
        }, function(msg){
            setMensaje("#divMensajeSR_Mac", msg, MSG.EXCEPTION);
        });
    }, function(){}, function(){
        adcoui("#btnBuscarSR_Mac", true);
        adcoui("#btnGenerarReclamoDesdeSolicitudSR_Mac", true);
    });
}
function verificarAntesDeGenerarReclamoSR_Mac(){    
    var solicitudes = obtenerSolicitudesSeleccionadasSR_Mac();
    if(solicitudes !== undefined)
        if(solicitudes.length === 0) setMensaje("#divMensajeSR_Mac", "NO HA SELECCIONADO NINGUNA SOLICITUD", MSG.FRACASO);
        else {
            setMensaje("#divMensajeSR_Mac", "", MSG.INFO);
            $("#dialog_confirmarGenerarReclamoSR_Mac").data('solicitudes',solicitudes).dialog("open");
         }
}
function obtenerSolicitudesSeleccionadasSR_Mac(){
    var solicitudes=[];
    var listaSolicitudes = $("#tbSolicitudReclamoSR_Mac").jqGrid("getGridParam","data");
    for(var i in listaSolicitudes)         
        if(listaSolicitudes[i].flagSeleccionado){            
            if(listaSolicitudes[i].idCorrTipoReclamoProblema.trim().length !==0)                
                solicitudes.push({numSolicitud : listaSolicitudes[i].numSolicitud, idCorrTipoReclamoProblema : listaSolicitudes[i].idCorrTipoReclamoProblema, flagRequiereInspeccion : (listaSolicitudes[i].requiereInspeccion === 'OP' || listaSolicitudes[i].requiereInspeccion === 'NO' ? false : true), observacionAdicional : listaSolicitudes[i].observacionAdicional, solicitaVerificacionPosterior : (listaSolicitudes[i].solicitaVerificacionPosterior !== undefined ? listaSolicitudes[i].solicitaVerificacionPosterior : false), idTipoReclamoT : listaSolicitudes[i].idTipoReclamoT});
            else {
                setMensaje("#divMensajeSR_Mac", "NO SE HA SELECCIONADO LA TIPOLOGIA DE LA SOLICITUD " + listaSolicitudes[i].numSolicitud, MSG.FRACASO);
                return;
            }
        }
    return solicitudes;  
}
function llenarTablaResultadosSR_Mac(resultados){    
    var urlReporte = (window.location.origin.startsWith("http://localhost") ? window.location.origin+"/SistemaComercialEPS/": window.location.origin+"/SISGECO/") + "seguridadComercial/GenerarRepMacReclamo.htm?filename=DuplicadoReclamo&format=pdf&duplicado=true&visorpdf&idCorrReclamo=";
    for(var i in resultados) resultados[i].numeroReclamo = resultados[i].numeroReclamo===undefined ? "OTRO GENER\xD3 EL RECLAMO": "<a id=\u0027btnVerReclamoSR"+i+"\u0027 class=\u0027btnTr\u0027 style=\u0027color:blue\u0027 href=\u0027"+urlReporte+resultados[i].numeroReclamo+"\u0027 target=\u0027_blank\u0027 >"+resultados[i].numeroReclamo+"</a>";    
    $("#tbResultadosSR_Mac").jqGrid('setGridParam', { data: resultados });
    $("#tbResultadosSR_Mac").trigger('reloadGrid');
    var filasSeleccionadas = $("#tbSolicitudReclamoSR_Mac").jqGrid("getGridParam","selarrrow");    
    for(var i in filasSeleccionadas) deshabilitarSolicitudSR_Mac(filasSeleccionadas[i], "ATENDIDO");            
}//================SECCON ENVIAR EMAIL
function enviarEmailSR_Mac(){
    ajaxGeneral("enviarEmailSolicitanteSolictudReclamo.htm",{        
        emailOrigen: $("#txtEmailOrigenSR_Mac").val().trim().toUpperCase(),
        passwordEmailOrigen: $("#txtPasswordEmailOrigenSR_Mac").val(),
        emailDestino: $("#txtEmailDestinoSR_Mac").val().toUpperCase(),
        asunto: $("#txtAsuntoSR_Mac").val(),
        mensaje: $("#txtMensajeSR_Mac").val(),
        numSolicitud: $("#lblSolSR_Mac").html(),
        flagDenegarSolicitud: $("#chkDenSolRecSR_Mac").is(":checked")
        
    }, function(){
        $("#btnEnviarEmailSR_Mac").blur();
        adcoui("#btnEnviarEmailSR_Mac", false);
        setMensaje("#mensajeEnviarEmailSR_Mac", "ENVIANDO EMAIL...", MSG.INFO);
    }, function(datar){            
            ejecutarSuccessDefault(datar, function(msg,data){
            if($("#chkDenSolRecSR_Mac").is(":checked")) deshabilitarSolicitudSR_Mac($("#hddIdFilaSeleccionadaSR_Mac").val(), "ATENDIDO");
            setMensaje("#mensajeEnviarEmailSR_Mac", msg, MSG.INFO2);                        
        }, function(msg){
            setMensaje("#mensajeEnviarEmailSR_Mac", msg, MSG.FRACASO);
        }, function(msg){
            setMensaje("#mensajeEnviarEmailSR_Mac", msg, MSG.EXCEPTION);
        });
    }, function(){}, function(){
        adcoui("#btnEnviarEmailSR_Mac", true);
    });
}
function verificarAntesDeEnviarEmailSR_Mac(){    
    var componentesObligatorios = [
    { id:"#txtEmailOrigenSR_Mac", descripcion:"EMAIL_ORIGEN" },
    { id:"#txtPasswordEmailOrigenSR_Mac", descripcion:"CONTRASE\xD1A" },
    { id:"#txtEmailDestinoSR_Mac", descripcion:"EMAIL_DESTINO" },
    { id:"#txtAsuntoSR_Mac", descripcion:"ASUNTO" },
    { id:"#txtMensajeSR_Mac", descripcion:"MENSAJE" }
    ];
    var camposFaltantes = evaluarCamposVacios(componentesObligatorios);
    if($.trim(camposFaltantes).length!==0) setMensaje("#mensajeEnviarEmailSR_Mac", "CAMPOS FALTANTES " + camposFaltantes, MSG.FRACASO, true);
    else
        if($("#txtPasswordEmailOrigenSR_Mac").val().trim() !== $("#txtPasswordEmailOrigenRepSR_Mac").val().trim())
            setMensaje("#mensajeEnviarEmailSR_Mac", "CONTRASE\xD1AS NO COINCIDEN", MSG.FRACASO, true);        
        else
            if($("#txtEmailOrigenSR_Mac").val().trim().toUpperCase().indexOf("@EPSGRAU.COM.PE") === -1)
                setMensaje("#mensajeEnviarEmailSR_Mac", "CORREO ELECTR\xD3NICO ORIGEN NO ES UN CORREO INSTITUCIONAL", MSG.FRACASO, true);
            else 
                if($("#chkDenSolRecSR_Mac").is(":checked") && $("#tbSolicitudReclamoSR_Mac").getCell($("#hddIdFilaSeleccionadaSR_Mac").val(), 'flagHabilitado') === "false")
                    setMensaje("#mensajeEnviarEmailSR_Mac", "NO SE PUEDE DENEGAR UNA SOLICITUD QUE YA ESTA ATENDIDA", MSG.FRACASO, true);
                else $("#dialog_confirmarEnviarEmailSR_Mac").dialog("open");
}
function cargarEmailSR_Mac(numSolicitud, email){
    setMensaje("#mensajeEnviarEmailSR_Mac", "SE CARG\xD3 EMAIL DEL SOLICITANTE DEL LA SOLICITUD N\xB0 " + numSolicitud, MSG.INFO2);
    $("#txtEmailDestinoSR_Mac").val(email);
}
function deshabilitarSolicitudSR_Mac(id, estado){
    $("#jqg_tbSolicitudReclamoSR_Mac_"+(id)).attr('disabled', true);
    $("#jqg_tbSolicitudReclamoSR_Mac_"+(id)).attr('checked', false);
    //$("#tbSolicitudReclamoSR_Mac").jqGrid("getGridParam","data")[id-1].flagHabilitado = false; // SI SE SETEA DIRECTO A LA TABLA SIN SETCELL NO SE PODRIA TOMAR VALOR CON GETCELL    
    $("#tbSolicitudReclamoSR_Mac").setCell(id, 'flagHabilitado', false);
    $("#tbSolicitudReclamoSR_Mac").setCell(id, 'flagSeleccionado', false);
    $("#tbSolicitudReclamoSR_Mac").setCell(id, 'estadoSolicitud', estado);
}//================SECCON DERIVAR SOLICITUD
function derivarSolicitudSR_Mac(){
    ajaxGeneral("derivarSolicitud.htm",{  
        numSolicitud: $("#lblSolSR_Mac").html(),
        fechaTareaRealizada: $("#txtfechaTareaRealizadaSR_Mac").val(),
        idAreaActual: $("#hddIdAreaSR_Mac").val().toUpperCase(),
        tareaAreaActual: $("#txtTareaAreaActualSR_Mac").val(),
        idAreaSiguiente: $("#txtIdAreaSiguienteSR_Mac").val(),
        tareaAreaSiguiente: $("#txtTareaAreaSiguienteSR_Mac").val()        
    }, function(){
        adcoui("#btnAtenderSolicitudSR_Mac",false);        
        setMensaje("#mensajeDerivarSR_Mac", "DERIVANDO SOLICITUD...",1);    
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeDerivarSR_Mac").html(msg);
            deshabilitarSolicitudSR_Mac($("#hddIdFilaSeleccionadaSR_Mac").val(), "ATENDIDO");
            setMensaje("#mensajeDerivarSR_Mac", msg, MSG.INFO2);                        
        }, function(msg){
            setMensaje("#mensajeDerivarSR_Mac", msg, MSG.FRACASO, true);
        }, function(msg){
            setMensaje("#mensajeDerivarSR_Mac", msg, MSG.EXCEPTION, true);
        });
    }, function(){}, function(){
        adcoui("#btnAtenderSolicitudSR_Mac", true);
    });        
}
function verificarAntesDeDerivarSR_Mac(){    
    var componentesObligatorios = [    
    {   id:"#hddNumSolicitudSR_Mac", descripcion:"NUMERO_SOLICITUD" },
    {   id:"#txtTareaAreaActualSR_Mac", descripcion:"TAREA_REALIZADA" },
    {   id:"#txtfechaTareaRealizadaSR_Mac", descripcion:"FECHA_DE_TAREA_REALIZADA" },
    {   id:"#txtIdAreaSiguienteSR_Mac", descripcion:"&Aacute;REA_DERIVACI&Oacute;N" },
    {   id:"#txtTareaAreaSiguienteSR_Mac", descripcion:"TAREA_A_REALIZAR" }
    ];
    var mensaje = evaluarCamposVacios(componentesObligatorios, null, true, null);           
    if($.trim(mensaje).length!=0) $("#mensajeDerivarSR_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+" </span>");
    else{
        var areaDestino=$.trim($("#txtIdAreaSiguienteSR_Mac").val());                
        if(areaDestino==$.trim( $("#hddIdAreaSR_Mac").val())){
            $("#mensajeDerivarSR_Mac").html("<span class='lbFracaso'>NO PUEDE DERIVAR A LA MISMA &Aacute;REA. ELEGIR OTRA &Aacute;REA </span>");
            $("txtIdAreaSiguienteSR_Mac").focus();
        }else{
            $("#mensajeDerivarSR_Mac").html("");
            $("#dialog_derivarSolicitudSR_Mac" ).dialog("open");            
        }             
    }
}//================SECCON ANULAR SOLICITUD
function anularSolicitudSR_Mac(){
    ajaxGeneral("anularSolicitudServicio.htm",{  
        numSolicitud: $("#lblSolSR_Mac").html(),
        motivo: $("#txtObservacionAnularSR_Mac").val()        
    }, function(){
        adcoui("#btnAnularSR_Mac",false);        
        setMensaje("#mensajeAnularSR_Mac", "ANULANDO SOLICITUD...",1);    
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeAnularSR_Mac").html(msg);
            deshabilitarSolicitudSR_Mac($("#hddIdFilaSeleccionadaSR_Mac").val(), "ANULADO");
            setMensaje("#mensajeAnularSR_Mac", msg, MSG.INFO2);                        
        }, function(msg){
            setMensaje("#mensajeAnularSR_Mac", msg, MSG.FRACASO, true);
        }, function(msg){
            setMensaje("#mensajeAnularSR_Mac", msg, MSG.EXCEPTION, true);
        });
    }, function(){}, function(){
        adcoui("#btnAnularSR_Mac", true);
    });        
}
function verificarAntesDeAnularSR_Mac(){    
    var componentesObligatorios = [
    {   id:"#hddNumSolicitudSR_Mac", descripcion:"NUMERO_SOLICITUD" },
    {   id:"#txtObservacionAnularSR_Mac", descripcion:"OBSERVACION" }
    ];
    var mensaje = evaluarCamposVacios(componentesObligatorios, null, true, null);           
    if($.trim(mensaje).length!=0) $("#mensajeAnularSR_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+" </span>");
    else{
        $("#mensajeAnularSR_Mac").html("");
        $("#dialog_anularSolicitudSR_Mac" ).dialog("open");                     
    }
}//================FUNCION CUANDO SE SELECCIONA DEL COMBO BOX
function tipologiasSR_Mac(elem){        
    var dat = generarTipologiasSR_Mac();
    $(elem).autocomplete({ 
        source : dat,
        selectFirst: true,
        select: function (event, ui) {            
            var idTipologia = $.trim((ui.item.label).split(' | ')[0]);            
            $("#tbSolicitudReclamoSR_Mac").setCell(elem.id.split('_')[0], 'requiereInspeccion', requiereInspeccionSR_Mac(idTipologia));
            $("#tbSolicitudReclamoSR_Mac").setCell(elem.id.split('_')[0], 'idTipoReclamoT', obtenerTipoReclamoSR_Mac(idTipologia));
        }        
    });    
    $(elem).keydown(
        function(event, ui){            
            if(event.which === 13){                
                var id = (elem.id).split('_')[0];
                var numSolicitud = $("#tbSolicitudReclamoSR_Mac").getCell(id, 'numSolicitud');
                var requiereInspeccion = $("#tbSolicitudReclamoSR_Mac").getCell(id, 'requiereInspeccion');                                                
                var idCorrTipoReclamoProblema = elem.value;
                if($("#lblSolSR_Mac").html() === numSolicitud.toString()){
                    (requiereInspeccion === "OP") ? (($("#chkReqInsSelSR_Mac").show(),$("#lblReqInsSelSR_Mac").html(requiereInspeccion)), $("#chkReqInsSelSR_Mac").attr("checked" , false)) : (($("#chkReqInsSelSR_Mac").hide(), $("#lblReqInsSelSR_Mac").html("")), $("#chkReqInsSelSR_Mac").attr("checked" , false));
                    (idCorrTipoReclamoProblema == 26) ? ($("#chkSolVerPosSR_Mac").show(), $("#chkSolVerPosSR_Mac").attr("checked" , false)) : ($("#chkSolVerPosSR_Mac").hide(), $("#chkSolVerPosSR_Mac").attr("checked" , false));
                }
            }
        }        
    );
}
function generarTipologiasSR_Mac(){
    var dat = [];
    var data = datosSR_Mac.listaTipoReclamoParticularComercialRF_Y_RVMA;
    var tipologias = "";
    for (var i in data) {
        var ob = {};
        var id = $.trim(data[i].id);
        var descripcion = $.trim(data[i].descripcion);
        ob.value = id;
        ob.label = id + " | " + decodificaHtml(descripcion);        
        dat[i] = ob;        
        tipologias += id+""+(data[i].flagRequiereInspeccionOpcional === true ? "OP" : (data[i].flagRequiereInspeccion === true ? "SI":"NO"))+ data[i].idTipoReclamoT + descripcion +",";
    }
    $("#hddTipologiasSR_Mac").val(tipologias);
    return dat;
}
function limpiarTodasTablasSR_Mac(){   
    $("#tbSolicitudReclamoSR_Mac").clearGridData();
    limpiarTodasTablasMenosPrincipalSR_Mac();
}
function limpiarTodasTablasMenosPrincipalSR_Mac(){       
    $("#tbRecibosSR_Mac").clearGridData();
    $("#tbDocumentosAdjuntosSR_Mac").clearGridData();
    $("#tbSeguimientoSolicitudSR_Mac").clearGridData();    
}
function limpiarTextoSR_Mac(){
    $(".clDetalleSR_Mac").html("");
    $(".clDetalleSR_Mac").val("");
    $(".clEmailSR_Mac").val("");    
    $(".clDerivarSR_Mac").val("");
    $(".clAnularSR_Mac").val("");
    $("#hddIdFilaSeleccionadaSR_Mac").val("");
    $("#hddNumSolicitudSR_Mac").val("");
}
function ponerMensajeSR_Mac(mensaje){
    setMensaje("#divMensajeSR_Mac", mensaje, MSG.INFO2);
    setMensaje("#mensajeDetalleSR_Mac", mensaje, MSG.INFO2);
    setMensaje("#mensajeDocumentosCargadosSR_Mac", mensaje, MSG.INFO2);
    setMensaje("#mensajeSeguimientoSR_Mac", mensaje, MSG.INFO2);
    setMensaje("#mensajeEnviarEmailSR_Mac", mensaje, MSG.INFO2);
    setMensaje("#mensajeDerivarSR_Mac", mensaje, MSG.INFO2);
    setMensaje("#mensajeAnularSR_Mac", mensaje, MSG.INFO2);
}
function requiereInspeccionSR_Mac(idCorrTipoReclamoProblema){    
    var tipologias = $("#hddTipologiasSR_Mac").val();
    var indiceUbicacion = tipologias.indexOf(idCorrTipoReclamoProblema);
    var numeroDigitosTipologias = idCorrTipoReclamoProblema.length;    
    var requiereInspeccion = numeroDigitosTipologias > 0 ? tipologias.substring(indiceUbicacion+numeroDigitosTipologias, indiceUbicacion+numeroDigitosTipologias+2) : "";
    return requiereInspeccion;
}
//DESCRIPCION DE LA TIPOLOGIA
function descripcionTipologiaSR_Mac(idCorrTipoReclamoProblema){    
    var tipologias = $("#hddTipologiasSR_Mac").val();
    var indiceUbicacion = tipologias.indexOf(idCorrTipoReclamoProblema);
    var numeroDigitosTipologias = idCorrTipoReclamoProblema.length;
    var numeroDigitosTipoReclamo = 1;
    var tipologia = tipologias.substring(indiceUbicacion+numeroDigitosTipologias + 2 + numeroDigitosTipoReclamo, tipologias.indexOf(',',indiceUbicacion));
    return tipologia.toUpperCase();
}
//VER QUE TIPO DE RECLAMO PRONLEMA ES
function obtenerTipoReclamoSR_Mac(idCorrTipoReclamoProblema){    
    var tipologias = $("#hddTipologiasSR_Mac").val();
    var indiceUbicacion = tipologias.indexOf(idCorrTipoReclamoProblema);
    var numeroDigitosTipologias = idCorrTipoReclamoProblema.length;
    var numeroDigitosTipoReclamo = 1;
    var idTipoReclamoT = numeroDigitosTipologias > 0 ? tipologias.substring(indiceUbicacion+numeroDigitosTipologias+2, indiceUbicacion+numeroDigitosTipologias+2+numeroDigitosTipoReclamo) : "";    
    return idTipoReclamoT;
}