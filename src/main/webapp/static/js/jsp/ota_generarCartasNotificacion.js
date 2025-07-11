function ready_ota_generarCartasNotificacion() {
    crearComponentesGCN_OTA();
    asignarEventosGCN_OTA();
}
function crearComponentesGCN_OTA() {
    $("#btnCargarArchivoExcelGCN_OTA").button();
    $("#btnGenerarCartaNotificacionGCN_OTA").button();
    $("#btnBuscarGCN_OTA").button();
    
    estilizaBoton("#btnCargarArchivoExcelGCN_OTA", BTN.SUBIR_ARCHIVO);    
    estilizaBoton("#btnGenerarCartaNotificacionGCN_OTA", BTN.IMPRIMIR);
    estilizaBoton("#btnBuscarGCN_OTA", BTN.BUSCAR);
    
    crearTablaSuministrosGCN_OTA();
    $("#tabs_GCN_OTA").crearTabs();
    estilizaFileInput($("#archivoGCN_OTA"));
}
function asignarEventosGCN_OTA() {
    $("#btnCargarArchivoExcelGCN_OTA").click(function () { verificarCamposCargarArchivoGCN_OTA(); });
    $("#btnGenerarCartaNotificacionGCN_OTA").click(function(){ verificarCamposGenerarCartasNotificacionGCN_OTA(); });
    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listasGCN_OTA.listaProvincias,
        usuarioProvincia: listasGCN_OTA.usuarioProvincia,
        usuarioDistrito: listasGCN_OTA.usuarioDistrito,
        idCompProvincia: "#txtIdProvinciaGCN_OTA",
        descCompProvincia: "#txtDescProvinciaGCN_OTA",
        idCompDistrito: "#txtIdDistritoGCN_OTA",
        descCompDistrito: "#txtDescDistritoGCN_OTA",
        idCompSiguiente: "#txtIdProyectoOtassGCN_OTA"
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    
    cargaDataAutoComp(listasGCN_OTA.listaProyectoOtass, "#txtIdProyectoOtassGCN_OTA", "#txtDesProyectoOtassGCN_OTA", "#txtIdActividadGCN_OTA",
        function (idProyectoOtass) { buscarActividadesOtassParaAutoCom(idProyectoOtass, "#txtIdActividadGCN_OTA", "#txtDesActividadOtassGCN_OTA", "#txtFechaInicioGCN_OTA",
            function (idActividad, descripcion) {
                $("#lblAsuntoCartaGCN_OTA").html(descripcion);
            }); });
        
}
function verificarCamposCargarArchivoGCN_OTA() {
    /*
    var campos = [ {id: "#archivoGCN_OTA", descripcion: "ARCHIVO"}];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length !== 0)
        setMensaje("#mensajeTabSumGCN_OTA", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
    else cargarArchivoExcelGCN_OTA();    
    */
    cargarArchivoExcelGCN_OTA();    
}
function cargarArchivoExcelGCN_OTA() {
//     cargarSoloArchivoConFormData("archivoGCN_OTA", "mensajeTabSumGCN_OTA", "cargarArchivoExcelParaCartaNotificacion.htm", ["tbSuministrosGCN_OTA", 0],
//        function(){},
//        function(){},
//        function(){}
//    );
    cargarSoloArchivoConFormData("mensajeTabSumGCN_OTA", null, ["tbSuministrosGCN_OTA", 0], "cargarArchivoExcelParaCartaNotificacion.htm", "archivoGCN_OTA");    
}
function verificarCamposGenerarCartasNotificacionGCN_OTA() {
    var campos = [
        {id: "#txtIdActividadGCN_OTA", descripcion: "ASUNTO"}
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length !== 0)
        setMensaje("#mensajeTabCartaGCN_OTA", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
    else generarCartaNotificacionGCN_OTA();    
}
function generarCartaNotificacionGCN_OTA(){
    console.log("generarCartaNotificacionGCN_OTA");
    var dataReport = {
        filename: "reporte",
        format: 'pdf',        
        asuntoCarta: $("#lblAsuntoCartaGCN_OTA").html(),
        referenciaCarta: $("#txtReferenciaCartaGCN_OTA").val(),
        cuerpoCarta: encodeURIComponent($("#divCuerpoCartaGCN_OTA").html()),        
        idActividad: $("#txtIdActividadGCN_OTA").val(),        
        desActividad: $("#txtDesActividadOtassGCN_OTA").val(),        
        parametros: JSON.stringify($("#tbSuministrosGCN_OTA").getGridParam('data'))
    };
    console.log("dataReport: " + dataReport.parametros);
//    console.log("dataReport: " + dataReport.cuerpoCarta);
    $.download('generarReporteCartasNotificacion.htm',$.param(dataReport),'btnImprimirCartaGCN_OTA',"mensajeTabSumGCN_OTA","GENERANDO CARTAS...(ESPERE POR FAVOR)","CARTA GENERADA CORRECTAMENTE","ERROR AL GENERAR CARTA");
    
//    var numInscripcion = $("#txtSuministrosGCN_OTA").val();
//    var cuerpoCarta = $("#divCuerpoCartaGCN_OTA").html();    
//    $.download('generarReporteCartasNotificacionTest.htm','filename=reporte&format=pdf&numInscripcion='+numInscripcion+'&cuerpoCarta='+cuerpoCarta,'btnImprimirCartaGCN_OTA',"mensajeTabSumGCN_OTA","GENERANDO CARTA...(ESPERE POR FAVOR)","CARTA GENERADA CORRECTAMENTE","ERROR AL GENERAR CARTA");

}
function crearTablaSuministrosGCN_OTA() {
    $("#tbSuministrosGCN_OTA").jqGrid({
        datatype: "local",
        editurl:'clientArray',
        height: 'auto',
        width: '600',
        rowNum: 50,        
        rowList: [50,100,200],
        colNames: ['numInscripcion', 'nombreTitular', 'direccionPredio'],
        colModel: [            
            { name: 'numInscripcion', index: 'numInscripcion', width: 30, align: 'center', key:true },
            { name: 'nombreTitular', index: 'nombreTitular', width: 50, align: 'center' },
            { name: 'direccionPredio', index: 'direccionPredio', width: 60, align: 'center' }
        ],
        pager: "#pTbSuministrosGCN_OTA",
        viewrecords: true,
        caption: "SUMINISTROS"
    });
    $.addBtnImprimir("#tbSuministrosGCN_OTA");
    $.addFuncBuscar("#tbSuministrosGCN_OTA");
    var pager = $("#tbSuministrosGCN_OTA").getGridParam('pager');
}
function buscarPadronVisitasGCN_OTA(x){
    var data = {
        Suministros: x
    };
    ajaxGeneralMejorado(["mensajeTabSumGCN_OTA", "REGISTRANDO..."], ".clsBtnGCN_OTA", null, ".htm", data, function(){},
        function(datar, lblMje){
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){
                consultarPersonalOtass();
        });});
}