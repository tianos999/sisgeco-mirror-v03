
function ready_mac_solicitudImpugnacion() {    
    crearComponentesSI_Mac();
    asignarEventosSI_Mac();
}
function after_ready_mac_solicitudImpugnacion(){
    var idProvincia = $("#txtIdProvinciaSI_Mac").val();
    var idDistrito = $("#txtIdDistritoSI_Mac").val();
    if(idProvincia.trim() !== "" && idDistrito.trim() !== "") buscarSolicitudImpugnacionSI_Mac(idProvincia, idDistrito);
    $("#txtEmailOrigenSI_Mac").val($("#hddEmailZonalSI_Mac").val());
    $("#txtPasswordEmailOrigenSI_Mac").val($("#hddContrasenaEmailZonalSI_Mac").val());
    $("#txtPasswordEmailOrigenRepSI_Mac").val($("#hddContrasenaEmailZonalSI_Mac").val());
    generarTipologias();
}
function crearComponentesSI_Mac() {
    $("#btnBuscarSI_Mac").button();
    $("#btnGenerarImpugnacionDesdeSolicitudSI_Mac").button();
    $("#btnEnviarEmailSI_Mac").button();
    $("#btnAgregarObsAdiSI_Mac").button();
    $("#btnAtenderSolicitudSI_Mac").button();
    $("#btnAnularSI_Mac").button();
    estilizaBoton("#btnBuscarSI_Mac", BTN.BUSCAR);
    estilizaBoton("#btnGenerarImpugnacionDesdeSolicitudSI_Mac", BTN.GENERAR);
    estilizaBoton("#btnEnviarEmailSI_Mac", BTN.ATENDER_ENVIAR);
    estilizaBoton("#btnAgregarObsAdiSI_Mac", BTN.EDITAR);
    estilizaBoton("#btnAtenderSolicitudSI_Mac", BTN.GUARDAR);
    estilizaBoton("#btnAnularSI_Mac", BTN.ELIMINAR);
    cargaDataAutoComp(datosSI_Mac.listaProvincias, "#txtIdProvinciaSI_Mac", "#txtDescProvinciaSI_Mac", "#txtIdDistritoSI_Mac",
            function (idProvincia) {
                obtenerDistritos(idProvincia, datosSI_Mac.usuarioDistrito, "#txtIdDistritoSI_Mac", "#txtDescDistritoSI_Mac", "#txtIdEstadoAtencionSolicitudSI_Mac");
            });
    var dataAutoSeleccionaProvinciaDistrito = {
        usuarioProvincia: datosSI_Mac.usuarioProvincia,
        usuarioDistrito: datosSI_Mac.usuarioDistrito,
        usuarioZonal: datosSI_Mac.usuarioZonal,
        idCompProvincia: "#txtIdProvinciaSI_Mac",
        descCompProvincia: "#txtDescProvinciaSI_Mac",
        idCompDistrito: "#txtIdDistritoSI_Mac",
        descCompDistrito: "#txtDescDistritoSI_Mac",
        idCompSiguiente: "#txtIdEstadoAtencionSolicitudSI_Mac"
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);    
    var listaEstadoAtencionSolicitud = datosSI_Mac.listaEstadoAtencionSolicitud;
    listaEstadoAtencionSolicitud.push({
        id: "-1",
        descripcion: "TODOS"
    });
    listaEstadoAtencionSolicitud.sort(sortById);
    cargaDataAutoComp(listaEstadoAtencionSolicitud, "#txtIdEstadoAtencionSolicitudSI_Mac", "#txtDescEstadoAtencionSolicitudSI_Mac", "#btnBuscarSI_Mac");
    cargaDataAutoComp(datosSI_Mac.listaTipoAreaSolicitud,"#txtIdAreaSiguienteSI_Mac","#txtDescAreaSiguienteSI_Mac","#txtTareaAreaSiguienteDS_Mac");
    crearDialogMensajeConfirmacion( "#dialog_confirmarGenerarImpugnacionSI_Mac" ,null, function(){generarImpugnacionDesdeSolicitudSI_Mac($("#dialog_confirmarGenerarImpugnacionSI_Mac").data('solicitudes'));}, null, "&#191; DESEA GENERAR IMPUGNACIONES(S) ?");    
    crearDialogMensajeConfirmacion( "#dialog_confirmarEnviarEmailSI_Mac" ,null, function(){enviarEmailSI_Mac();}, null, "&#191; DESEA ENVIAR EMAIL ?");
    crearDialogMensajeConfirmacion( "#dialog_derivarSolicitudSI_Mac" ,null, function(){derivarSolicitudSI_Mac();}, null, "&#191; DESEA DERIVAR SOLICITUD ?");        
    crearDialogMensajeConfirmacion( "#dialog_anularSolicitudSI_Mac" ,null, function(){anularSolicitudSI_Mac();}, null, "&#191; DESEA ANULAR SOLICITUD ?");        
    $("#txtfechaTareaRealizadaSI_Mac").datepicker({
        firstDay: 1, 
        maxDate: datosSI_Mac.fechaActual,
        defaultDate: datosSI_Mac.fechaActual
    });
    crearTablaSolicitudImpugnacionSI_Mac();
    crearTablaRecibosSI_Mac();
    crearTablaDocumentosAdjuntosSI_Mac();
    crearTablaSeguimientoSI_Mac();
    crearTablaResultadoSI_Mac();
}
function asignarEventosSI_Mac() {
    $("#btnBuscarSI_Mac").click(function () {verificarCamposBuscarSI_Mac();});
    $("#btnAgregarObsAdiSI_Mac").click(function () {agregarObservacionAdicionalSI_Mac();});
    $("#btnGenerarImpugnacionDesdeSolicitudSI_Mac").click(function () {verificarAntesDeGenerarImpugnacionSI_Mac();});
    $("#btnEnviarEmailSI_Mac").click(function () {verificarAntesDeEnviarEmailSI_Mac();});
    $("#chkReqInsSelSI_Mac").click(function () {
        if ($("#chkReqInsSelSI_Mac").is(":checked")) $("#tbSolicitudImpugnacionSI_Mac").setCell($("#hddIdFilaSeleccionadaSI_Mac").val(), 'requiereInspeccion', "SI");
        else $("#tbSolicitudImpugnacionSI_Mac").setCell($("#hddIdFilaSeleccionadaSI_Mac").val(), 'requiereInspeccion', "NO");
    });
    $("#chkSolVerPosSR_Mac").click(function () {
        if ($("#chkSolVerPosSR_Mac").is(":checked")) $("#tbSolicitudReclamoSR_Mac").setCell($("#hddIdFilaSeleccionadaSR_Mac").val(), 'solicitaVerificacionPosterior', true);
        else $("#tbSolicitudReclamoSR_Mac").setCell($("#hddIdFilaSeleccionadaSR_Mac").val(), 'solicitaVerificacionPosterior', false);
    });
    $("#btnAtenderSolicitudSI_Mac").click(function () {verificarAntesDeDerivarSI_Mac();});
    $("#btnAnularSI_Mac").click(function () {verificarAntesDeAnularSI_Mac();});
    asignarValorAC("#txtIdEstadoAtencionSolicitudSI_Mac", "#txtDescEstadoAtencionSolicitudSI_Mac", '-1');
    asignarValorAC("#txtIdAreaSiguienteSI_Mac", "#txtDescAreaSiguienteSI_Mac", '0');
}

function verificarCamposBuscarSI_Mac() {
    var prueba = [
        {id: "#txtIdProvinciaSI_Mac", descripcion: "PROVINCIA"},
        {id: "#txtIdDistritoSI_Mac", descripcion: "DISTRITO"},
        {id: "#txtIdEstadoAtencionSolicitudSI_Mac", descripcion: "ESTADO_ATENCION"}
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if ($.trim(mensaje).length !== 0)
        setMensaje("#divMensajeSI_Mac", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
    else {
        var idProvincia = $("#txtIdProvinciaSI_Mac").val();
        var idDistrito = $("#txtIdDistritoSI_Mac").val();
        var idEstadoAtencion = $("#txtIdEstadoAtencionSolicitudSI_Mac").val();
        buscarSolicitudImpugnacionSI_Mac(idProvincia, idDistrito, idEstadoAtencion);
    }
}
function crearTablaSolicitudImpugnacionSI_Mac() {
    var lastSel;
    $("#tbSolicitudImpugnacionSI_Mac").jqGrid({
        datatype: "local",//Para que cargue datos                
        editurl:'clientArray', //al editar sale error si no se pone
        height: 'auto',
        width: '750',
        rowNum: 10,
        rowList: [10],
        colNames: ['ID', 'SEL', 'N\xB0 SOLICITUD IMPUGNACION', 'N\xB0 SOLICITUD.', 'N\xB0 SOL', 'FECHA', 'SUM.', 'SUM.', 'TIPO', 'INS', 'ESTADO', 'SOLICITANTE', 'TEL\xC9FONO', 'EMAIL', 'HABILITADO', 'OBS. ADICIONAL', 'SOL VER POS', 'ID TIPO RECLAMO'],
        colModel: [
            { name: 'id', index:'id', width:1, align:'center', sortable:false, hidden:true},
            { name: 'flagSeleccionado', index: 'flagSeleccionado', width: 1, hidden: true },
            { name: 'numSolicitudImpugnacion', index: 'numSolicitudImpugnacion', width: 1, align: 'center', search: true, hidden: true },
            { name: 'numSolicitud', index: 'numSolicitud', width: 1, align: 'center', search: true, hidden: true },
            { name: 'numSolicitudAux', index: 'numSolicitudAux', width: 2, search: true, align: 'center' },                        
            { name: 'fecha', index: 'fecha', width: 2, align: 'center', search: true },
            { name: 'numInscripcion', index: 'numInscripcion', width: 3, align: 'center', search: true, hidden: true },
            { name: 'numInscripcionAux', index: 'numInscripcionAux', width: 1, align: 'center', search: true },
            { name: 'idCorrTipoReclamoProblema', index: 'idCorrTipoReclamoProblema', width: 1, align: 'center', search: true, editable: true, edittype: "text", editoptions:{ dataInit: function(elem){value: tipologiasSI_Mac(elem);}} },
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
        pager: "#pTbSolicitudImpugnacionSI_Mac",
        viewrecords: true,        
        sortname: 'numSolicitud',
        caption: "SOLICITUD DE IMPUGNACIONS",
        loadComplete: function(){
            //USAMOS UN ID ESPECIFICO Y NO EL QUE VIENE POR DEFECTO CON EL MULTISELEC PARA PODER OBETENR UNA EDICIÓN AL HACER GETGRIDPARAM
            //AL USAR UN ID ESPECIFICO SE VA A CAMBIAR LA FORMA DE SELECCIONAR POR POR PAGINAS
            $("#cb_"+($("#tbSolicitudImpugnacionSI_Mac")[0].id)).attr('checked', $("#hddSelectionAllSI_Mac").val() === "true");
            var listaDetalle = $("#tbSolicitudImpugnacionSI_Mac").jqGrid("getGridParam","data"); //TODOS LOS DATAOS QUE SE CARGARON EN LA TABLA            
            //POR ESTE MÉTODO SE RECORREN TODAS LAS FILAS PARA SETEAR SI LA FILA ESTA SELCCIONADA Y HABILITADA (PERO AL USAR BUSCAR POR COLUMNA LAS FILAS DESHABILITADAS SE ACTIVAN)
//            var filas = $("#tbSolicitudImpugnacionSI_Mac").jqGrid("getGridParam","records"); // NUMERO DE FILAS TOTALES POR TABLA            
//            for (var i=0; i < filas; i++) { if(listaDetalle[i].flagSeleccionado) $("#tbSolicitudImpugnacionSI_Mac").jqGrid('setSelection',i+1, true); if(!listaDetalle[i].flagHabilitado) $("#jqg_tbSolicitudImpugnacionSI_Mac_"+(i+1)).attr('disabled', true); }
            //MEJORADO: POR ESTE MÉTODO SOLO SE RECORRE LAS FILAS DE LA PAGINA ACTUAL PARA SETEAR SI LA FILA ESTA SELCCIONADA Y HABILITADA (AL USAR BUSCAR POR COLUMNA LAS FILAS DESHABILITADAS NO SE ACTIVAN)
            var ids = $("#tbSolicitudImpugnacionSI_Mac").jqGrid('getDataIDs'); // OBTIENE LOS ID DE LAS FILAS DE LA TABLA (ID ASIGANDO POR JQUER, Y COINCIDE CON EL ID QUE SE ASIGNÓ EN data[i].id)                        
            for (var i=0; i < ids.length; i++) {                
                //console.log("i: " + i + "| ids["+i+"]: " + ids[i] + "| listaDetalle[" + Number(ids[i]-1) + "].flagSeleccionado: " + listaDetalle[ids[i]-1].flagSeleccionado + "| listaDetalle[" + Number(ids[i]-1) + "].flagHabilitado: " + listaDetalle[ids[i]-1].flagHabilitado);                
                // INDICE EN listaDetalle[] PARA UNA FILA SERA IGUAL AL ID EN ID[] - 1.
                if(listaDetalle[ids[i]-1].flagSeleccionado) $("#tbSolicitudImpugnacionSI_Mac").jqGrid('setSelection',ids[i], true);
                if(!listaDetalle[ids[i]-1].flagHabilitado) $("#jqg_tbSolicitudImpugnacionSI_Mac_"+(ids[i])).attr('disabled', true);                
            }
        },
        onSelectRow: function (id, status) {            
            //console.log("onSelectRow: " + " - id: " + id + " - status: " + status + " - lastSel: " + lastSel);
            jQuery("#tbSolicitudImpugnacionSI_Mac").editRow(id, true);// CADA VEZ QUE SELECCIONEMOS LA FILA SE HARÁ EDITABLE
            if (id && id !== lastSel) jQuery("#tbSolicitudImpugnacionSI_Mac").saveRow(lastSel, true, 'clientArray');                
            lastSel = id;
            seleccionaDeseleccionaFilaTablaSI_Mac(id, status);
            //cargarEmailSI_Mac($("#tbSolicitudImpugnacionSI_Mac").getCell(id, 'numSolicitud'), $("#tbSolicitudImpugnacionSI_Mac").getCell(id, 'email')); // SE cargara cuando se seleccione la solicitud
        },
        onSelectAll: function(rowid, status){            
            $("#hddSelectionAllSI_Mac").val(status);
            seleccionaDeseleccionaTodoTablaSI_Mac(status);            
            var checksInhabilitados = $("tr.jqgrow > td > input.cbox:disabled", $("#tbSolicitudImpugnacionSI_Mac")[0]); // checkbox que estna disabilitados
            checksInhabilitados.removeAttr("checked"); // se quitan el check            
            var rowsConChecksInhabilitados = $("#tbSolicitudImpugnacionSI_Mac").find("tr.jqgrow:has(td > input.cbox:unchecked)"); //El selectAll muestra la fila con un estilo como si estuviera activado. Quitamos el estilo
            rowsConChecksInhabilitados.removeClass("ui-state-highlight");
        },
        ondblClickRow:function(id, iRow, iCol, e){
            //console.log("DOBLECLICL: rowid: " + id + "/ iRow: " + iRow + " / iCol: " + iCol);
            //cargarEmailSI_Mac($("#tbSolicitudImpugnacionSI_Mac").getCell(id, 'numSolicitud'), $("#tbSolicitudImpugnacionSI_Mac").getCell(id, 'email'));
        },
        beforeSelectRow: function(rowid, e) {
            //console.log("beforeSelectRow: " + rowid);
            $("#hddIdFilaSeleccionadaSI_Mac").val(rowid);
            return !$("#jqg_tbSolicitudImpugnacionSI_Mac_"+(rowid)).is(':disabled'); //Para no permitir seleccion de los desactivados. Deshabilita el onSelectRow
        }
    });    
    $.addBtnImprimir("#tbSolicitudImpugnacionSI_Mac");
    $.addFuncBuscar("#tbSolicitudImpugnacionSI_Mac");
}
function crearTablaRecibosSI_Mac() {    
    $("#tbRecibosSI_Mac").jqGrid({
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
        pager: "#pTbRecibosSI_Mac",
        viewrecords: true,
        sortname: 'fecha',
        caption: "RECIBOS"
    });
    $.addBtnImprimir("#tbRecibosSI_Mac");
    $.addFuncBuscar("#tbRecibosSI_Mac");
}
function crearTablaDocumentosAdjuntosSI_Mac() {    
    $("#tbDocumentosAdjuntosSI_Mac").jqGrid({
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
        pager: "#pTbDocumentosAdjuntosSI_Mac",
        viewrecords: true,
        sortname: 'numSolicitud',
        caption: "DOCUMENTOS ADJUNTOS"
    });
    $.addBtnImprimir("#tbDocumentosAdjuntosSI_Mac");
    $.addFuncBuscar("#tbDocumentosAdjuntosSI_Mac");
}
function crearTablaSeguimientoSI_Mac() {    
    $("#tbSeguimientoSolicitudSI_Mac").jqGrid({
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
        pager: "#pTbSeguimientoSolicitudSI_Mac",
        gridComplete: function () {
            cambiarTitle($("#tbSeguimientoSolicitudSI_Mac").jqGrid('getGridParam', 'data'), 'tbSeguimientoSolicitudSI_Mac', 'numSeguimiento', 'idUsuario', 'desUsuario');
        }

    }).navGrid("#tbSeguimientoSolicitudSI_Mac", {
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
    $.addBtnImprimir("#tbSeguimientoSolicitudSI_Mac");
}
function crearTablaResultadoSI_Mac() {    
    $("#tbResultadosSI_Mac").jqGrid({
        datatype: "local",
        height: 'auto',
        width: '300',
        rowNum: 10,
        rowList: [10],
        colNames: [ 'N\xB0 SOLICITUD', 'N\xB0 IMPUGNACION'],
        colModel: [            
            { name: 'numeroSolicitud', index: 'numeroSolicitud', width: 4, align: 'center', search: true },
            { name: 'numeroImpugnacion', index: 'numeroImpugnacion', width: 4, align: 'center', search: true }            
        ],        
        pager: "#pTbResultadosSI_Mac",
        viewrecords: true,
        sortname: 'numeroSolicitud',
        caption: "RESULTADOS"
    });
    $.addBtnImprimir("#tbResultadosSI_Mac");
    $.addFuncBuscar("#tbResultadosSI_Mac");
}
function seleccionaDeseleccionaFilaTablaSI_Mac(numeroFila, check){    
    var listaDetalle = $("#tbSolicitudImpugnacionSI_Mac").jqGrid("getGridParam","data");                
    listaDetalle[numeroFila-1].flagSeleccionado = check;
}
function seleccionaDeseleccionaTodoTablaSI_Mac(check){
    var listaDetalle = $("#tbSolicitudImpugnacionSI_Mac").jqGrid("getGridParam","data");
    for(var i in listaDetalle) if(!$("#jqg_tbSolicitudImpugnacionSI_Mac_"+(i+1)).is(':disabled')) listaDetalle[i].flagSeleccionado = check;    
}//================SECCON BUSCAR SOLICITUD
function buscarSolicitudImpugnacionSI_Mac(idProvincia, idDistrito, idEstadoAtencion){
    ajaxGeneral("buscarSolicitudImpugnacion.htm",{        
        idProvincia: idProvincia,        
        idDistrito: idDistrito,
        idEstadoAtencion: idEstadoAtencion
    }, function(){
        $("#btnBuscarSI_Mac").blur();
        $("#chkReqInsSelSI_Mac").hide();
        $("#chkReqInsSelSI_Mac").attr("checked" , false);
        $("#chkDenSolRecSI_Mac").attr("checked" , false);        
        ponerMensajeSI_Mac("");
        limpiarTodasTablasSI_Mac();
        limpiarTextoSI_Mac();
        setMensaje("#divMensajeSI_Mac", "BUSCANDO...", MSG.INFO);
        adcoui("#btnBuscarSI_Mac", false);
        adcoui("#btnGenerarImpugnacionDesdeSolicitudSI_Mac", false);        
        $("#hddSelectionAllSI_Mac").val("false");        
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);
            setMensaje("#divMensajeSI_Mac", msg, MSG.INFO2);
            adcoui("#btnGenerarImpugnacionDesdeSolicitudSI_Mac", true);
            llenarTablaSolicitudImpugnacionSI_Mac(datat);
        }, function(msg){            
            setMensaje("#divMensajeSI_Mac", msg, MSG.FRACASO);
        }, function(msg){            
            setMensaje("#divMensajeSI_Mac", msg, MSG.EXCEPTION);
        });
    }, function(){}, function(){
        adcoui("#btnBuscarSI_Mac", true);
        adcoui("#btnGenerarImpugnacionDesdeSolicitudSI_Mac", true);
    });
}
function llenarTablaSolicitudImpugnacionSI_Mac(data){        
    var urlReporte = (window.location.origin.startsWith("http://localhost") ? window.location.origin+"/SistemaComercialEPS/": window.location.origin+"/SISGECO/") + "seguridadComercial/GenerarRep_Mac_Solitud_Servicios_Jasper.htm?filename=DuplicadoSolicitud&tipo=2&format=pdf&duplicado=true&visorpdf&nro_solicitud=";
    var urlCuentaCorriente = (window.location.origin.startsWith("http://localhost") ? window.location.origin+"/SistemaComercialEPS/": window.location.origin+"/SISGECO/") + "seguridadComercial/ImprimirCuentaCorriente.htm?filename=reporte&format=pdf&visorpdf&numInscripcion=";
    var con = 1;
    for(var i in data) {        
        data[i].id = con++; // para que se gaurdar cambios hechos en celdas editadas debe haber un id diferente al del multiselect
        data[i].numSolicitudAux = "<input type=\u0027button\u0027 id=\u0027btnNumSolicitudSR"+i+"\u0027 class=\u0027btnTr\u0027 "+"onclick=\u0027buscarDetalleSolicitudImpugnacion("+data[i].numSolicitud+")\u0027 "+ "value=\u0027"+data[i].numSolicitud+"\u0027>";
        data[i].fecha = "<a id=\u0027btnVerSolicitudSR"+i+"\u0027 class=\u0027btnTr\u0027 style=\u0027color:blue\u0027 href=\u0027"+urlReporte + data[i].numSolicitud+"\u0027 target=\u0027_blank\u0027 >"+data[i].fecha+"</a>";
        data[i].numInscripcionAux = "<a id=\u0027btnVerSolicitudSR"+i+"\u0027 class=\u0027btnTr\u0027 style=\u0027color:blue\u0027 href=\u0027"+urlCuentaCorriente + data[i].numInscripcion+"\u0027 target=\u0027_blank\u0027 >"+data[i].numInscripcion+"</a>";        
        data[i].requiereInspeccion = requiereInspeccionSI_Mac(data[i].idCorrTipoReclamoProblema.toString());
        //console.log(data[i].id + " - " + data[i].numSolicitud);
    }
    $("#tbSolicitudImpugnacionSI_Mac").jqGrid('setGridParam', { data: data });
    $("#tbSolicitudImpugnacionSI_Mac").trigger('reloadGrid');
}//================SECCON BUSCAR DETALLE SOLICITUD
function buscarDetalleSolicitudImpugnacion(numSolicitud){          
    ajaxGeneral("buscarDetalleSolicitudImpugnacion.htm",{        
        numSolicitud: numSolicitud
    }, function(){
        $("#btnBuscarSI_Mac").blur();
        ponerMensajeSI_Mac("");
        setMensaje("#divMensajeSI_Mac", "BUSCANDO DETALLE...", MSG.INFO);        
        $("#chkReqInsSelSI_Mac").hide();
        $("#chkReqInsSelSI_Mac").attr("checked" , false);
        $("#chkSolVerPosSI_Mac").hide();
        $("#chkSolVerPosSI_Mac").attr("checked" , false);
        $("#chkDenSolRecSI_Mac").attr("checked" , false);
        $("#tbSolicitudReclamoSI_Mac").setCell($("#hddIdFilaSeleccionadaSI_Mac").val(), 'idCorrTipoReclamoProblema', " ");
        $("#tbSolicitudReclamoSI_Mac").setCell($("#hddIdFilaSeleccionadaSI_Mac").val(), 'requiereInspeccion', " ");        
        limpiarTodasTablasMenosPrincipalSI_Mac();
        limpiarTextoSI_Mac();        
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);
            setMensaje("#divMensajeSI_Mac", msg, MSG.INFO2);
            ponerMensajeSI_Mac(msg);
            llenarDetalleSolicitudImpugnacionSI_Mac(datat);            
        }, function(msg){
            setMensaje("#divMensajeSI_Mac", msg, MSG.FRACASO);
        }, function(msg){
            setMensaje("#divMensajeSI_Mac", msg, MSG.EXCEPTION);
        });
    }, function(){}, function(){});
}
function llenarDetalleSolicitudImpugnacionSI_Mac(data){    
    //DETALLE    
    var solicitudServicioImpugnacion = data.solicitudServicioImpugnacion;
    $("#lblSolSI_Mac").html(solicitudServicioImpugnacion.numSolicitud);
    $("#hddNumSolicitudSI_Mac").val(solicitudServicioImpugnacion.numSolicitud);
    $("#lblFecSolSI_Mac").html(solicitudServicioImpugnacion.fecha);
    $("#lblTitSI_Mac").html(solicitudServicioImpugnacion.nombreCompletoTitular);
    $("#lblTipSolSI_Mac").html(solicitudServicioImpugnacion.desTipoSolicitanteImpugnacion);
    $("#lblSumSI_Mac").html(solicitudServicioImpugnacion.numInscripcion);
    $("#lblDirPreSI_Mac").html(solicitudServicioImpugnacion.direccionPredio);
    $("#lblTipRecProSelSI_Mac").html(solicitudServicioImpugnacion.tipoReclamoProblema.toUpperCase());
    $("#lblFunRecSI_Mac").html(solicitudServicioImpugnacion.fundamentoImpugnacion);
    $("#lblRecGenSI_Mac").html(solicitudServicioImpugnacion.idCorrImpugnacionGenerado);
    $("#lblFecRecGenSI_Mac").html(solicitudServicioImpugnacion.fechaImpugnacionGenerado);
    $("#lblTipFinSI_Mac").html(solicitudServicioImpugnacion.idCorrTipoReclamoProblemaFinal === "" ? "" : solicitudServicioImpugnacion.idCorrTipoReclamoProblemaFinal + " - " + descripcionTipologiaSI_Mac(solicitudServicioImpugnacion.idCorrTipoReclamoProblemaFinal.toString()));
    $("#lblReqInsFinSI_Mac").html(solicitudServicioImpugnacion.requiereInspeccionFinal);    
    var requiereInspeccion = $.trim($("#tbSolicitudReclamoSR_Mac").getCell($("#hddIdFilaSeleccionadaSR_Mac").val(), 'idCorrTipoReclamoProblema')).length > 0 ? requiereInspeccionSI_Mac($("#tbSolicitudImpugnacionSI_Mac").getCell($("#hddIdFilaSeleccionadaSI_Mac").val(), 'idCorrTipoReclamoProblema')) : "";
    (requiereInspeccion === 'OP' && $("#tbSolicitudImpugnacionSI_Mac").getCell($("#hddIdFilaSeleccionadaSI_Mac").val(), 'flagHabilitado') === "true") ? $("#chkReqInsSelSI_Mac").show() : $("#chkReqInsSelSI_Mac").hide();
    $("#lblReqInsSelSI_Mac").html(requiereInspeccion);
    
    //DOCUMENTOS
    var urlReporte = (window.location.origin.startsWith("http://localhost") ? window.location.origin+"/SistemaComercialEPS/": window.location.origin+"/SISGECO/") + "seguridadComercial/duplicadoReciboFacturacionBySuministroPeriodo.htm?filename=DuplicadoReciboFacturacion&format=pdf&visorpdf&numSuministro=";
    var numInscripcion = solicitudServicioImpugnacion.numInscripcion;//$("#tbSolicitudImpugnacionSI_Mac").getCell($("#hddIdFilaSeleccionadaSI_Mac").val(), 'numInscripcion');
    
    for(var i in data.listaRecibos) data.listaRecibos[i].periodo = "<a id=\u0027btnVerSR"+i+"\u0027 class=\u0027btnTr\u0027 style=\u0027color:blue\u0027 href=\u0027"+urlReporte+numInscripcion+"&idPeriodoMes="+data.listaRecibos[i].periodo.split("/")[0]+"&idPeriodoAnio="+data.listaRecibos[i].periodo.split("/")[1]+"\u0027 target=\u0027_blank\u0027 >"+data.listaRecibos[i].periodo+"</a>";
    $("#tbRecibosSI_Mac").jqGrid('setGridParam', { data: data.listaRecibos });
    $("#tbRecibosSI_Mac").trigger('reloadGrid');    
    for(var i in data.listaDocumentosAdjuntos) data.listaDocumentosAdjuntos[i].url = "<a id=\u0027btnVerDocAdjSR"+i+"\u0027 class=\u0027btnTr\u0027 style=\u0027color:blue\u0027 href=\u0027"+data.listaDocumentosAdjuntos[i].url+"\u0027 target=\u0027_blank\u0027 >VER</a>";
    $("#tbDocumentosAdjuntosSI_Mac").jqGrid('setGridParam', { data: data.listaDocumentosAdjuntos });
    $("#tbDocumentosAdjuntosSI_Mac").trigger('reloadGrid');
    //SEGUIMIENTO
    $("#tbSeguimientoSolicitudSI_Mac").jqGrid('setGridParam', { data: data.listaSeguimientoSolicitud });
    $("#tbSeguimientoSolicitudSI_Mac").trigger('reloadGrid');
    //EMAIL            
    $("#txtEmailDestinoSI_Mac").val($("#tbSolicitudImpugnacionSI_Mac").getCell($("#hddIdFilaSeleccionadaSI_Mac").val(), 'email'));
    $("#chkDenSolRecSI_Mac").attr("checked",false);
    $("#chkDenSolRecSI_Mac").attr("disabled", $("#tbSolicitudImpugnacionSI_Mac").getCell($("#hddIdFilaSeleccionadaSI_Mac").val(), 'flagHabilitado') === "false");
}
function agregarObservacionAdicionalSI_Mac(){        
    if($("#jqg_tbSolicitudImpugnacionSI_Mac_"+($("#hddIdFilaSeleccionadaSI_Mac").val().trim())).is(':disabled')) {
        setMensaje("#mensajeDetalleSI_Mac", "NO SE PUEDE AGREGAR OBSERVACION A UNA SOLICITUD DESHABILITADA", MSG.FRACASO);
        return false;
    }
    if($("#hddIdFilaSeleccionadaSI_Mac").val().trim().length === 0) {
        setMensaje("#mensajeDetalleSI_Mac", "NO HA SELECCIONADO SOLICITUD", MSG.FRACASO);
        return false;
    }
    if($("#txtObsAdiSI_Mac").val().trim().length === 0) {
        setMensaje("#mensajeDetalleSI_Mac", "CAMPO OBSERVACI\xD3N VAC\xEDO", MSG.FRACASO);
        return false;
    }                                    
    $("#tbSolicitudImpugnacionSI_Mac").setCell($("#hddIdFilaSeleccionadaSI_Mac").val(), 'observacionAdicional', $("#txtObsAdiSI_Mac").val().toUpperCase());
    $("#lblObsSI_Mac").html($("#txtObsAdiSI_Mac").val().toUpperCase());
    setMensaje("#mensajeDetalleSI_Mac", "CAMPO OBSERVACI\xD3N AGREGADO", MSG.INFO2);
}
//function eventCambiaTextoObservacion(){    
//    setMensaje("#mensajeDetalleSI_Mac", "", MSG.INFO2);
//}
function generarImpugnacionDesdeSolicitudSI_Mac(solicitudes){             
    ajaxGeneral("generarImpugnacionDesdeSolicitud.htm",{  
        arraySolicitudes: JSON.stringify(solicitudes)
    }, function(){
        $("#btnBuscarSI_Mac").blur();
        setMensaje("#divMensajeSI_Mac", "REGISTRANDO...", MSG.INFO);
        adcoui("#btnBuscarSI_Mac", false);
        adcoui("#btnGenerarImpugnacionDesdeSolicitudSI_Mac", false);        
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            var resultados = JSON.parse(data);
            llenarTablaResultadosSI_Mac(resultados);
            setMensaje("#divMensajeSI_Mac", msg, MSG.INFO2);
            adcoui("#btnGenerarImpugnacionDesdeSolicitudSI_Mac", true);            
        }, function(msg){
            setMensaje("#divMensajeSI_Mac", msg, MSG.FRACASO);
        }, function(msg){
            setMensaje("#divMensajeSI_Mac", msg, MSG.EXCEPTION);
        });
    }, function(){}, function(){
        adcoui("#btnBuscarSI_Mac", true);
        adcoui("#btnGenerarImpugnacionDesdeSolicitudSI_Mac", true);
    });
}
function verificarAntesDeGenerarImpugnacionSI_Mac(){    
    var solicitudes = obtenerSolicitudesSeleccionadasSI_Mac();
    if(solicitudes !== undefined)
        if(solicitudes.length === 0) setMensaje("#divMensajeSI_Mac", "NO HA SELECCIONADO NINGUNA SOLICITUD", MSG.FRACASO);
        else {           
            setMensaje("#divMensajeSI_Mac", "", MSG.INFO);
            $("#dialog_confirmarGenerarImpugnacionSI_Mac").data('solicitudes',solicitudes).dialog("open");
         }
}
function obtenerSolicitudesSeleccionadasSI_Mac(){
    var solicitudes=[];
    var listaSolicitudes = $("#tbSolicitudImpugnacionSI_Mac").jqGrid("getGridParam","data");
    for(var i in listaSolicitudes)         
        if(listaSolicitudes[i].flagSeleccionado){            
            if(listaSolicitudes[i].idCorrTipoReclamoProblema.trim().length !==0)
                solicitudes.push({numSolicitud : listaSolicitudes[i].numSolicitud, idCorrTipoReclamoProblema : listaSolicitudes[i].idCorrTipoReclamoProblema, flagRequiereInspeccion : (listaSolicitudes[i].requiereInspeccion === 'OP' || listaSolicitudes[i].requiereInspeccion === 'NO' ? false : true), observacionAdicional : listaSolicitudes[i].observacionAdicional, solicitaVerificacionPosterior : (listaSolicitudes[i].solicitaVerificacionPosterior !== undefined ? listaSolicitudes[i].solicitaVerificacionPosterior : false), idTipoReclamoT : listaSolicitudes[i].idTipoReclamoT});
            else {
                setMensaje("#divMensajeSI_Mac", "NO SE HA SELECCIONADO LA TIPOLOGIA DE LA SOLICITUD " + listaSolicitudes[i].numSolicitud, MSG.FRACASO);
                return;
            }
        }
    return solicitudes;  
}
function llenarTablaResultadosSI_Mac(resultados){    
    var urlReporte = (window.location.origin.startsWith("http://localhost") ? window.location.origin+"/SistemaComercialEPS/": window.location.origin+"/SISGECO/") + "seguridadComercial/GenerarRepMacImpugnacion.htm?filename=DuplicadoImpugnacion&format=pdf&duplicado=true&visorpdf&idCorrImpugnacion=";
    for(var i in resultados) resultados[i].numeroImpugnacion = resultados[i].numeroImpugnacion===undefined ? "OTRO GENER\xD3 LA IMPUGNACION": "<a id=\u0027btnVerImpugnacionSI"+i+"\u0027 class=\u0027btnTr\u0027 style=\u0027color:blue\u0027 href=\u0027"+urlReporte+resultados[i].numeroImpugnacion+"\u0027 target=\u0027_blank\u0027 >"+resultados[i].numeroImpugnacion+"</a>";    
    $("#tbResultadosSI_Mac").jqGrid('setGridParam', { data: resultados });
    $("#tbResultadosSI_Mac").trigger('reloadGrid');
    var filasSeleccionadas = $("#tbSolicitudImpugnacionSI_Mac").jqGrid("getGridParam","selarrrow");    
    for(var i in filasSeleccionadas) deshabilitarSolicitudSI_Mac(filasSeleccionadas[i], "ATENDIDO");            
}//================SECCON ENVIAR EMAIL
function enviarEmailSI_Mac(){
    ajaxGeneral("enviarEmailSolicitanteSolictudImpugnacion.htm",{        
        emailOrigen: $("#txtEmailOrigenSI_Mac").val().trim().toUpperCase(),
        passwordEmailOrigen: $("#txtPasswordEmailOrigenSI_Mac").val(),
        emailDestino: $("#txtEmailDestinoSI_Mac").val().toUpperCase(),
        asunto: $("#txtAsuntoSI_Mac").val(),
        mensaje: $("#txtMensajeSI_Mac").val(),
        numSolicitud: $("#lblSolSI_Mac").html(),
        flagDenegarSolicitud: $("#chkDenSolRecSI_Mac").is(":checked")
        
    }, function(){
        $("#btnEnviarEmailSI_Mac").blur();
        adcoui("#btnEnviarEmailSI_Mac", false);
        setMensaje("#mensajeEnviarEmailSI_Mac", "ENVIANDO EMAIL...", MSG.INFO);
    }, function(datar){            
            ejecutarSuccessDefault(datar, function(msg,data){
            if($("#chkDenSolRecSI_Mac").is(":checked")) deshabilitarSolicitudSI_Mac($("#hddIdFilaSeleccionadaSI_Mac").val(), "ATENDIDO");
            setMensaje("#mensajeEnviarEmailSI_Mac", msg, MSG.INFO2);                        
        }, function(msg){
            setMensaje("#mensajeEnviarEmailSI_Mac", msg, MSG.FRACASO);
        }, function(msg){
            setMensaje("#mensajeEnviarEmailSI_Mac", msg, MSG.EXCEPTION);
        });
    }, function(){}, function(){
        adcoui("#btnEnviarEmailSI_Mac", true);
    });
}
function verificarAntesDeEnviarEmailSI_Mac(){    
    var componentesObligatorios = [
    { id:"#txtEmailOrigenSI_Mac", descripcion:"EMAIL_ORIGEN" },
    { id:"#txtPasswordEmailOrigenSI_Mac", descripcion:"CONTRASE\xD1A" },
    { id:"#txtEmailDestinoSI_Mac", descripcion:"EMAIL_DESTINO" },
    { id:"#txtAsuntoSI_Mac", descripcion:"ASUNTO" },
    { id:"#txtMensajeSI_Mac", descripcion:"MENSAJE" }
    ];
    var camposFaltantes = evaluarCamposVacios(componentesObligatorios);
    if($.trim(camposFaltantes).length!==0) setMensaje("#mensajeEnviarEmailSI_Mac", "CAMPOS FALTANTES " + camposFaltantes, MSG.FRACASO, true);
    else
        if($("#txtPasswordEmailOrigenSI_Mac").val().trim() !== $("#txtPasswordEmailOrigenRepSI_Mac").val().trim())
            setMensaje("#mensajeEnviarEmailSI_Mac", "CONTRASE\xD1AS NO COINCIDEN", MSG.FRACASO, true);        
        else
            if($("#txtEmailOrigenSI_Mac").val().trim().toUpperCase().indexOf("@EPSGRAU.COM.PE") === -1)
                setMensaje("#mensajeEnviarEmailSI_Mac", "CORREO ELECTR\xD3NICO ORIGEN NO ES UN CORREO INSTITUCIONAL", MSG.FRACASO, true);
            else 
                if($("#chkDenSolRecSI_Mac").is(":checked") && $("#tbSolicitudImpugnacionSI_Mac").getCell($("#hddIdFilaSeleccionadaSI_Mac").val(), 'flagHabilitado') === "false")
                    setMensaje("#mensajeEnviarEmailSI_Mac", "NO SE PUEDE DENEGAR UNA SOLICITUD QUE YA ESTA ATENDIDA", MSG.FRACASO, true);
                else $("#dialog_confirmarEnviarEmailSI_Mac").dialog("open");
}
function cargarEmailSI_Mac(numSolicitud, email){
    setMensaje("#mensajeEnviarEmailSI_Mac", "SE CARG\xD3 EMAIL DEL SOLICITANTE DEL LA SOLICITUD N\xB0 " + numSolicitud, MSG.INFO2);
    $("#txtEmailDestinoSI_Mac").val(email);
}
function deshabilitarSolicitudSI_Mac(id, estado){
    $("#jqg_tbSolicitudImpugnacionSI_Mac_"+(id)).attr('disabled', true);
    $("#jqg_tbSolicitudImpugnacionSI_Mac_"+(id)).attr('checked', false);
    //$("#tbSolicitudImpugnacionSI_Mac").jqGrid("getGridParam","data")[id-1].flagHabilitado = false; // SI SE SETEA DIRECTO A LA TABLA SIN SETCELL NO SE PODRIA TOMAR VALOR CON GETCELL    
    $("#tbSolicitudImpugnacionSI_Mac").setCell(id, 'flagHabilitado', false);
    $("#tbSolicitudImpugnacionSI_Mac").setCell(id, 'flagSeleccionado', false);
    $("#tbSolicitudImpugnacionSI_Mac").setCell(id, 'estadoSolicitud', estado);
}//================SECCON DERIVAR SOLICITUD
function derivarSolicitudSI_Mac(){
    ajaxGeneral("derivarSolicitud.htm",{  
        numSolicitud: $("#lblSolSI_Mac").html(),
        fechaTareaRealizada: $("#txtfechaTareaRealizadaSI_Mac").val(),
        idAreaActual: $("#hddIdAreaSI_Mac").val().toUpperCase(),
        tareaAreaActual: $("#txtTareaAreaActualSI_Mac").val(),
        idAreaSiguiente: $("#txtIdAreaSiguienteSI_Mac").val(),
        tareaAreaSiguiente: $("#txtTareaAreaSiguienteSI_Mac").val()        
    }, function(){
        adcoui("#btnAtenderSolicitudSI_Mac",false);        
        setMensaje("#mensajeDerivarSI_Mac", "DERIVANDO SOLICITUD...",1);    
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeDerivarSI_Mac").html(msg);
            deshabilitarSolicitudSI_Mac($("#hddIdFilaSeleccionadaSI_Mac").val(), "ATENDIDO");
            setMensaje("#mensajeDerivarSI_Mac", msg, MSG.INFO2);                        
        }, function(msg){
            setMensaje("#mensajeDerivarSI_Mac", msg, MSG.FRACASO, true);
        }, function(msg){
            setMensaje("#mensajeDerivarSI_Mac", msg, MSG.EXCEPTION, true);
        });
    }, function(){}, function(){
        adcoui("#btnAtenderSolicitudSI_Mac", true);
    });        
}
function verificarAntesDeDerivarSI_Mac(){    
    var componentesObligatorios = [    
    {   id:"#hddNumSolicitudSI_Mac", descripcion:"NUMERO_SOLICITUD" },
    {   id:"#txtTareaAreaActualSI_Mac", descripcion:"TAREA_REALIZADA" },
    {   id:"#txtfechaTareaRealizadaSI_Mac", descripcion:"FECHA_DE_TAREA_REALIZADA" },
    {   id:"#txtIdAreaSiguienteSI_Mac", descripcion:"&Aacute;REA_DERIVACI&Oacute;N" },
    {   id:"#txtTareaAreaSiguienteSI_Mac", descripcion:"TAREA_A_REALIZAR" }
    ];
    var mensaje = evaluarCamposVacios(componentesObligatorios, null, true, null);           
    if($.trim(mensaje).length!=0) $("#mensajeDerivarSI_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+" </span>");
    else{
        var areaDestino=$.trim($("#txtIdAreaSiguienteSI_Mac").val());                
        if(areaDestino==$.trim( $("#hddIdAreaSI_Mac").val())){
            $("#mensajeDerivarSI_Mac").html("<span class='lbFracaso'>NO PUEDE DERIVAR A LA MISMA &Aacute;REA. ELEGIR OTRA &Aacute;REA </span>");
            $("txtIdAreaSiguienteSI_Mac").focus();
        }else{
            $("#mensajeDerivarSI_Mac").html("");
            $("#dialog_derivarSolicitudSI_Mac" ).dialog("open");            
        }             
    }
}//================SECCON ANULAR SOLICITUD
function anularSolicitudSI_Mac(){
    ajaxGeneral("anularSolicitudServicio.htm",{  
        numSolicitud: $("#lblSolSI_Mac").html(),
        motivo: $("#txtObservacionAnularSI_Mac").val()        
    }, function(){
        adcoui("#btnAnularSI_Mac",false);        
        setMensaje("#mensajeAnularSI_Mac", "ANULANDO SOLICITUD...",1);    
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeAnularSI_Mac").html(msg);
            deshabilitarSolicitudSI_Mac($("#hddIdFilaSeleccionadaSI_Mac").val(), "ANULADO");
            setMensaje("#mensajeAnularSI_Mac", msg, MSG.INFO2);                        
        }, function(msg){
            setMensaje("#mensajeAnularSI_Mac", msg, MSG.FRACASO, true);
        }, function(msg){
            setMensaje("#mensajeAnularSI_Mac", msg, MSG.EXCEPTION, true);
        });
    }, function(){}, function(){
        adcoui("#btnAnularSI_Mac", true);
    });        
}
function verificarAntesDeAnularSI_Mac(){    
    var componentesObligatorios = [
    {   id:"#hddNumSolicitudSI_Mac", descripcion:"NUMERO_SOLICITUD" },
    {   id:"#txtObservacionAnularSI_Mac", descripcion:"OBSERVACION" }
    ];
    var mensaje = evaluarCamposVacios(componentesObligatorios, null, true, null);           
    if($.trim(mensaje).length!=0) $("#mensajeAnularSI_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+" </span>");
    else{
        $("#mensajeAnularSI_Mac").html("");
        $("#dialog_anularSolicitudSI_Mac" ).dialog("open");                     
    }
}//================FUNCION CUANDO SE SELECCIONA DEL COMBO BOX
function tipologiasSI_Mac(elem){        
    var dat = generarTipologias();
    $(elem).autocomplete({ 
        source : dat,
        selectFirst: true,
        select: function (event, ui) {            
            var idTipologia = $.trim((ui.item.label).split(' | ')[0]);            
            $("#tbSolicitudImpugnacionSI_Mac").setCell(elem.id.split('_')[0], 'requiereInspeccion', requiereInspeccionSI_Mac(idTipologia));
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
function generarTipologias(){
    var dat = [];
    var data = datosSI_Mac.listaTipoReclamoParticularComercialRF_Y_RVMA;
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
    $("#hddTipologiasSI_Mac").val(tipologias);
    return dat;
}
function limpiarTodasTablasSI_Mac(){   
    $("#tbSolicitudImpugnacionSI_Mac").clearGridData();
    limpiarTodasTablasMenosPrincipalSI_Mac();
}
function limpiarTodasTablasMenosPrincipalSI_Mac(){       
    $("#tbRecibosSI_Mac").clearGridData();
    $("#tbDocumentosAdjuntosSI_Mac").clearGridData();
    $("#tbSeguimientoSolicitudSI_Mac").clearGridData();    
}
function limpiarTextoSI_Mac(){
    $(".clDetalleSI_Mac").html("");
    $(".clDetalleSI_Mac").val("");
    $(".clEmailSI_Mac").val("");    
    $(".clDerivarSI_Mac").val("");
    $(".clAnularSI_Mac").val("");
    $("#hddIdFilaSeleccionadaSI_Mac").val("");
    $("#hddNumSolicitudSI_Mac").val("");
}
function ponerMensajeSI_Mac(mensaje){
    setMensaje("#divMensajeSI_Mac", mensaje, MSG.INFO2);
    setMensaje("#mensajeDetalleSI_Mac", mensaje, MSG.INFO2);
    setMensaje("#mensajeDocumentosCargadosSI_Mac", mensaje, MSG.INFO2);
    setMensaje("#mensajeSeguimientoSI_Mac", mensaje, MSG.INFO2);
    setMensaje("#mensajeEnviarEmailSI_Mac", mensaje, MSG.INFO2);
    setMensaje("#mensajeDerivarSI_Mac", mensaje, MSG.INFO2);
    setMensaje("#mensajeAnularSI_Mac", mensaje, MSG.INFO2);
}
function requiereInspeccionSI_Mac(idCorrTipoReclamoProblema){    
    var tipologias = $("#hddTipologiasSI_Mac").val();
    var indiceUbicacion = tipologias.indexOf(idCorrTipoReclamoProblema);
    var numeroDigitosTipologias = idCorrTipoReclamoProblema.length;    
    var requiereInspeccion = numeroDigitosTipologias > 0 ? tipologias.substring(indiceUbicacion+numeroDigitosTipologias, indiceUbicacion+numeroDigitosTipologias+2) : "";
    return requiereInspeccion;
}
//DESCRIPCION DE LA TIPOLOGIA
function descripcionTipologiaSI_Mac(idCorrTipoReclamoProblema){    
    var tipologias = $("#hddTipologiasSI_Mac").val();
    var indiceUbicacion = tipologias.indexOf(idCorrTipoReclamoProblema);
    var numeroDigitosTipologias = idCorrTipoReclamoProblema.length;
    var numeroDigitosTipoReclamo = 1;
    var tipologia = tipologias.substring(indiceUbicacion+numeroDigitosTipologias + 2 + numeroDigitosTipoReclamo, tipologias.indexOf(',',indiceUbicacion));
    return tipologia.toUpperCase();
}
//VER QUE TIPO DE RECLAMO PRONLEMA ES
function obtenerTipoReclamoSI_Mac(idCorrTipoReclamoProblema){    
    var tipologias = $("#hddTipologiasSI_Mac").val();
    var indiceUbicacion = tipologias.indexOf(idCorrTipoReclamoProblema);
    var numeroDigitosTipologias = idCorrTipoReclamoProblema.length;
    var numeroDigitosTipoReclamo = 1;
    var idTipoReclamoT = numeroDigitosTipologias > 0 ? tipologias.substring(indiceUbicacion+numeroDigitosTipologias+2, indiceUbicacion+numeroDigitosTipologias+2+numeroDigitosTipoReclamo) : "";    
    return idTipoReclamoT;
}