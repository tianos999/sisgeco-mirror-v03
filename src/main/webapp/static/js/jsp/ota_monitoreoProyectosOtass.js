
function  ready_ota_monitoreoProyectosOtass() {    
    crearComponentesMonPO_OTA();
    asignarEventosMonPO_OTA();
}
function crearComponentesMonPO_OTA() {
    $("#btnBuscarVisitasMonPO_OTA").button();
    $("#btnBuscarPagosSuministrosMonPO_OTA").button();
    $("#btnExportarPagosSuministrosMonPO_OTA").button();
    estilizaBoton("#btnBuscarVisitasMonPO_OTA", BTN.BUSCAR);  
    estilizaBoton("#btnBuscarPagosSuministrosMonPO_OTA", BTN.BUSCAR);  
    estilizaBoton("#btnExportarPagosSuministrosMonPO_OTA", BTN.DESCARGAR_ARCHIVO);  
    crearTablaPadronVisitaMonPO_OTA("#tbVisitasMonPO_OTA", "#pTbVisitasMonPO_OTA");
    
    $("#txtFechaInicioVisitaMonPO_OTA").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            $("#txtFechaFinVisitaMonPO_OTA").datepicker("option", "minDate", $("#txtFechaInicioVisitaMonPO_OTA").val());
        }
    });
    $("#txtFechaInicioVisitaMonPO_OTA").mask("99/99/9999");
    
    $("#txtFechaFinVisitaMonPO_OTA").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy'
    });
    $("#txtFechaFinVisitaMonPO_OTA").mask("99/99/9999");
    
    $("#txtFechaInicioPagosSuministrosMonPO_OTA").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            $("#txtFechaFinPagosSuministrosMonPO_OTA").datepicker("option", "minDate", $("#txtFechaInicioPagosSuministrosMonPO_OTA").val());
        }
    });
    $("#txtFechaInicioPagosSuministrosMonPO_OTA").mask("99/99/9999");
    
    $("#txtFechaFinPagosSuministrosMonPO_OTA").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy'
    });
    $("#txtFechaFinPagosSuministrosMonPO_OTA").mask("99/99/9999");
    
}
function asignarEventosMonPO_OTA() {    
    var idProvincia = $("#txtIdProvinciaMonPO_OTA").val();
    var idDistrito = $("#txtIdDistritoMonPO_OTA").val();    
    var idProyectoOtass = $("#txtIdProyectoOtassMonPO_OTA").val();
    if(idProvincia.trim() !== "" && idDistrito.trim() !== "" && idProyectoOtass.trim() !== "") buscarVisitasMonPO_OTA(idProvincia, idDistrito, idProyectoOtass);
    
    $("#btnBuscarVisitasMonPO_OTA").click(function () {verificarCamposBuscarMonPO_OTA();});    
    $("#btnExportarPagosSuministrosMonPO_OTA").click(function () {
        var campos = [ 
            {id: "#txtIdPadronMonPO_OTA", descripcion: "ID_PADRON"},
            {id: "#txtFechaInicioPagosSuministrosMonPO_OTA", descripcion: "FECHA_INICIO"},
            {id: "#txtFechaFinPagosSuministrosMonPO_OTA", descripcion: "FECHA_FIN"} 
        ];
        var mensaje = evaluarCamposVacios(campos);
        if ($.trim(mensaje).length !== 0) setMensaje("#mensajePagosSuministrosMonPO_OTA", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
        else exportarReportePagosSuministrosMonPO_OTA("xls");
    });    
    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listasMonPO_OTA.listaProvincias,
        usuarioProvincia: listasMonPO_OTA.usuarioProvincia,
        usuarioDistrito: listasMonPO_OTA.usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaMonPO_OTA",
        descCompProvincia: "#txtDescProvinciaMonPO_OTA",
        idCompDistrito: "#txtIdDistritoMonPO_OTA",
        descCompDistrito: "#txtDescDistritoMonPO_OTA",
        idCompSiguiente: "#txtIdProyectoOtassMonPO_OTA"
        ,booTodos: true
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);  
    
    cargaDataAutoComp(listasMonPO_OTA.listaProyectoOtass, "#txtIdProyectoOtassMonPO_OTA", "#txtDesProyectoOtassMonPO_OTA", "#txtIdActividadMonPO_OTA",
        function (idProyectoOtass) { buscarActividadesOtassParaAutoCom(idProyectoOtass, "#txtIdActividadMonPO_OTA", "#txtDesActividadOtassMonPO_OTA", "#txtFechaInicioVisitaMonPO_OTA"); });
    cargaDataAutoComp([], "#txtIdActividadMonPO_OTA", "#txtDesActividadOtassMonPO_OTA", "#txtFechaInicioVisitaMonPO_OTA");
    cargaDataAutoComp(listasMonPO_OTA.listaProyectoOtassPersonal, "#txtIdPersonaMonPO_OTA", "#txtDesPersonaMonPO_OTA", "#txtNumInscripcionMonPO_OTA");        
    saltoSiguiente("#txtFechaInicioVisitaMonPO_OTA", "#txtFechaFinVisitaMonPO_OTA");
    saltoSiguiente("#txtFechaFinVisitaMonPO_OTA", "#txtNumInscripcionMonPO_OTA");
    saltoSiguiente("#txtNumInscripcionMonPO_OTA", "#txtIdPersonaMonPO_OTA");
    saltoSiguiente("#txtIdPersonaMonPO_OTA", "#btnBuscarVisitasMonPO_OTA");

}
function verificarCamposBuscarMonPO_OTA() {
    var campos = [        
        {id: "#txtIdProyectoOtassMonPO_OTA", descripcion: "ID_PROYECTO"},
        {id: "#txtFechaInicioVisitaMonPO_OTA", descripcion: "FECHA_INICIO"},
        {id: "#txtFechaFinVisitaMonPO_OTA", descripcion: "FECHA_FIN"}
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length !== 0) setMensaje("#mensajeVisitasMonPO_OTA", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
    else {        
        var idProvincia = $("#txtIdProvinciaMonPO_OTA").val();
        var idDistrito = $("#txtIdDistritoMonPO_OTA").val();        
        var idProyectoOtass = $("#txtIdProyectoOtassMonPO_OTA").val();
        var idActividad = $("#txtIdActividadMonPO_OTA").val();
        var fechaInicio = $("#txtFechaInicioVisitaMonPO_OTA").val();
        var fechaFin = $("#txtFechaFinVisitaMonPO_OTA").val();
        var numInscripcion = $("#txtNumInscripcionMonPO_OTA").val();
        var idPersona = $("#txtIdPersonaMonPO_OTA").val();
        buscarVisitasMonPO_OTA(idProvincia, idDistrito, idProyectoOtass, idActividad, fechaInicio, fechaFin, numInscripcion, idPersona);
    }
}
function crearTablaPadronVisitaMonPO_OTA(tabla, pie) {
    $(tabla).jqGrid({
        datatype: "local",//Para que cargue datos                
        editurl:'clientArray', //al editar sale error si no se pone
        height: 'auto',
        width: '750',
        rowNum: 10,
        rowList: [10,20,50,100],
        colNames: ['ID', /*'SEL',*/ 'SUM.', 'PROV.', 'DIST.', 'TITULAR', 'DIRECCION', 'FECHA VISITA', 'ID', 'NOMBRE', 'ACTIVIDAD', 'ESTADO VISITA', 
            'SIT. CON. MV', 'NUM. MESES DEUDA MV', 'MONTO DEUDA MV', 'SALDO CTA CTE MV', 'NUM. NOT.', 'NUM. COMP. PAGO', 'NUM. PAPELETA', 'OBSERVACION', 'URL'],
        colModel: [
            { name: 'id', index:'id', width:1, align:'center', sortable:false, hidden:true},
            // { name: 'flagSeleccionado', index: 'flagSeleccionado', width: 1, hidden: true },                        
            { name: 'numInscripcion', index: 'numInscripcion', width: 50, align: 'center', search: true },
            { name: 'provincia', index: 'provincia', width: 50, align: 'center', search: true },
            { name: 'distrito', index: 'distrito', width: 50, align: 'center', search: true },
            { name: 'titular', index: 'titular', width: 120, align: 'center', search: true },
            { name: 'direccion', index: 'direccion', width: 120, align: 'center', search: true },
            { name: 'fechaVisita', index: 'fechaVisita', width: 50, align: 'center', search: true },
            { name: 'idPersona', index: 'idPersona', width: 50, search: true, align: 'center' },                        
            { name: 'nombreCompleto', index: 'nombreCompleto', width: 100, search: true, align: 'center' },            
            { name: 'actividad', index: 'actividad', width: 100, search: true, align: 'center' },
            { name: 'estadoVisita', index: 'estadoVisita', width: 150, search: true, align: 'center' },
            
            { name: 'desSituacionConaguaTMomentoVisita', index: 'desSituacionConaguaTMomentoVisita', width: 80, align: 'center', search: true },
            { name: 'numMesesDeudaMomentoVisita', index: 'numMesesDeudaMomentoVisita', width: 80, align: 'center', search: true },
            { name: 'montoDeudaMomentoVisita', index: 'montoDeudaMomentoVisita', width: 80, align: 'center', search: true },
            { name: 'saldoCtaCteMomentoVisita', index: 'saldoCtaCteMomentoVisita', width: 80, align: 'center', search: true },            
            { name: 'numNotificacion', index: 'numNotificacion', width: 50, search: true, align: 'center' },
            { name: 'numCompromisoPago', index: 'numCompromisoPago', width: 50, search: true, align: 'center' },
            { name: 'numPapeleta', index: 'numPapeleta', width: 50, search: true, align: 'center' },
            { name: 'observacion', index: 'observacion', width: 150, search: true, align: 'center' },            
            { name: 'url', index: 'url', width: 50, search: true, align: 'center' }
        ],
//        multiselect: true,
        pager: pie,
        viewrecords: true,        
        shrinkToFit: false,
        caption: "VISITAS"
    });    
    $.addFuncBuscar(tabla);
    jQuery(tabla).navGrid($(tabla).getGridParam('pager'), { edit: false, add: false, del: false, search: false, refresh: false });
    $.addBtnExportar(tabla,pie,'PDF', function(labelBoton){ exportarReporteVisitasMonPO_OTA(labelBoton); }); 
    $.addBtnExportar(tabla,pie,'XLS', function(labelBoton){ exportarReporteVisitasMonPO_OTA(labelBoton); }); 
}
function exportarReporteVisitasMonPO_OTA(extension){ 
    var idProvincia= $("#txtIdProvinciaMonPO_OTA").val();
    var idDistrito= $("#txtIdDistritoMonPO_OTA").val();
    var idProyectoOtass = $("#txtIdProyectoOtassMonPO_OTA").val();
    var idActividad = $("#txtIdActividadMonPO_OTA").val();
    var idPersona = $("#txtIdPersonaMonPO_OTA").val();
    var numInscripcion = $("#txtNumInscripcionMonPO_OTA").val();    
    var fechaInicio = $("#txtFechaInicioVisitaMonPO_OTA").val();
    var fechaFin = $("#txtFechaFinVisitaMonPO_OTA").val();    
    
    $.download('exportarReporteVisitas.htm','format='+extension+'&idProvincia='+idProvincia+'&idDistrito='+ idDistrito +'&idProyectoOtass='+idProyectoOtass+'&idActividad='+idActividad+'&fechaInicio='+fechaInicio+'&fechaFin='+fechaFin+'&numInscripcion='+numInscripcion+'&idPersona='+idPersona
    , null, "mensajeVisitasMonPO_OTA", "EXPORTANDO...", "SE EXPORTO CORRECTAMENTE", "OCURRIO UN ERROR AL INTENTAR EXPORTAR");
}
function exportarReportePagosSuministrosMonPO_OTA(extension){ 
    var idPadron = $("#txtIdPadronMonPO_OTA").val();    
    var fechaInicio = $("#txtFechaInicioPagosSuministrosMonPO_OTA").val();
    var fechaFin = $("#txtFechaFinPagosSuministrosMonPO_OTA").val();    
    
    $.download('exportarReportePagosSuministros.htm','format='+extension+'&idPadron='+idPadron+'&fechaInicio='+fechaInicio+'&fechaFin='+fechaFin, null, "mensajePagosSuministrosMonPO_OTA", "EXPORTANDO...", "SE EXPORTO CORRECTAMENTE", "OCURRIO UN ERROR AL INTENTAR EXPORTAR");
}
function buscarVisitasMonPO_OTA(idProvincia, idDistrito, idProyectoOtass, idActividad, fechaInicio, fechaFin, numInscripcion, idPersona){
    
    var data = {        
        idProvincia: idProvincia,        
        idDistrito: idDistrito,
        idProyectoOtass: idProyectoOtass,
        idActividad: idActividad,
        fechaInicio: fechaInicio,
        fechaFin: fechaFin,
        numInscripcion: numInscripcion,
        idPersona: idPersona
    }
    ajaxGeneralMejorado(["mensajeVisitasMonPO_OTA", "BUSCANDO..."], ".clsBtnMonPO_OTA", ["tbVisitasMonPO_OTA", 0], "buscarVisitas.htm", data, function(){}, 
    function(datar, lblMje){ ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){});});        
//    ajaxGeneral("buscarVisitas.htm",{        
//        idProvincia: idProvincia,        
//        idDistrito: idDistrito,
//        idProyectoOtass: idProyectoOtass,
//        idActividad: idActividad,
//        fechaInicio: fechaInicio,
//        fechaFin: fechaFin,
//        numInscripcion: numInscripcion,
//        idPersona: idPersona
//    }, function(){     
//        ponerMensajeMonPO_OTA("");
//        limpiarTodasTablasMonPO_OTA();
//        setMensaje("#mensajeVisitasMonPO_OTA", "BUSCANDO...", MSG.INFO);
//    }, function(datar){
//        ejecutarSuccessDefault(datar, function(msg,data){
//            var datat = JSON.parse(data);
//            setMensaje("#mensajeVisitasMonPO_OTA", msg, MSG.INFO2);
//            adcoui("#btnGenerarReclamoDesdeSolicitudMonPO_OTA", true);
//            llenarTablaPadronVisitaMonPO_OTA(datat);
//        }, function(msg){            
//            setMensaje("#mensajeVisitasMonPO_OTA", msg, MSG.FRACASO);
//        }, function(msg){            
//            setMensaje("#mensajeVisitasMonPO_OTA", msg, MSG.EXCEPTION);
//        });
//    }, function(){}, function(){
//        adcoui("#btnBuscarVisitasMonPO_OTA", true);
//    });
}
/*
function llenarTablaPadronVisitaMonPO_OTA(data){        
//    var urlReporte = (window.location.origin.startsWith("http://localhost") ? window.location.origin+"/SistemaComercialEPS/": window.location.origin+"/SISGECO/") + "seguridadComercial/GenerarRep_Mac_Solitud_Servicios_Jasper.htm?filename=DuplicadoSolicitud&tipo=2&format=pdf&duplicado=true&visorpdf&nro_solicitud=";
//    var urlCuentaCorriente = (window.location.origin.startsWith("http://localhost") ? window.location.origin+"/SistemaComercialEPS/": window.location.origin+"/SISGECO/") + "seguridadComercial/ImprimirCuentaCorriente.htm?filename=reporte&format=pdf&visorpdf&numInscripcion=";
    var con = 1;
    for(var i in data) {        
        data[i].id = con++; // para que se gaurdar cambios hechos en celdas editadas debe haber un id diferente al del multiselect
        data[i].url = "<a id=\u0027btnVerDocAdjSR"+i+"\u0027 class=\u0027btnTr\u0027 style=\u0027color:blue\u0027 href=\u0027"+data[i].url+"\u0027 target=\u0027_blank\u0027 >VER</a>";
    }
    $("#tbVisitasMonPO_OTA").jqGrid('setGridParam', { data: data });
    $("#tbVisitasMonPO_OTA").trigger('reloadGrid');
}*/
//================SECCON BUSCAR DETALLE SOLICITUD Y GENERAR RECLAMO
function limpiarTodasTablasMonPO_OTA(){   
    $("#tbVisitasMonPO_OTA").clearGridData();
//    limpiarTodasTablasMenosPrincipalMonPO_OTA();
}
function ponerMensajeMonPO_OTA(mensaje){
    setMensaje("#mensajeVisitasMonPO_OTA", mensaje, MSG.INFO2);
}
function subirArchivoMonPO_OTA(){     
    
    // SUBIR ARCHIVO EN MODO BASE64 A AWS, FUNCIONA
    /*
    var archivos = document.getElementById('archivoMonPO_OTA').files;
    if (!archivos.length) { alert('Seleccione Archivo!'); return; }
    var archivo = archivos[0];
    var reader = new FileReader();
    reader.onload = function(event){
        var archivoBase64 = event.target.result;
        var nombreArchivo = archivo.name;
        var extension = nombreArchivo.split('.').pop();
        var contentType = archivo.type; 
        $.ajax({
            type: 'POST',
            url: 'seguridadComercial/subirArchivo.htm',
            data: 
            {
                archivoBase64 : archivoBase64,
                nombreArchivo : nombreArchivo,
                extension : extension,
                contentType: contentType
            },
            success: function(response) { console.log("EXITO: " + response); },
            error: function(error) { console.error("ERROR: " + error); }
        });
    };
    reader.readAsDataURL(archivo);
    */
   
    // METODO CON EL CODIGO ANTERIO PARA ENVIAR BASE 64. 
    /*
    cargarArchivoConBase64('archivoMonPO_OTA', 'mensajeVisitasMonPO_OTA', 'subirArchivo.htm', 
        function(data, mensaje){ console.log("mensaje: " + mensaje); },
        function(error){ console.log("error: " + error); });  
    */
   
    //subiendo archivo usando formData, funciona
    /*
    var arcvhivos = document.getElementById('archivoMonPO_OTA').files;
    if (!arcvhivos.length) { setMensaje('#mensajeVisitasMonPO_OTA', 'SUBA ARCHIVO...', MSG.FRACASO); return; }
    var arcvhivo = arcvhivos[0];
    var formData = new FormData();
    formData.append('archivo', arcvhivo);
    
    ajaxGeneralMejorado(["mensajeVisitasMonPO_OTA", "ENVIANDO..."], null, null, "subirArchivoFormData.htm", formData, function(){}, 
    function(datar, lblMje){ ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){});});  
    */
}