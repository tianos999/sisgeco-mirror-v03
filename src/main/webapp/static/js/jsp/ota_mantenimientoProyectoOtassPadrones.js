function subirArchivoMPOPa_OTA(){
    cargarArchivoConBase64('archivoMPOPa_OTA', 'mensajeMPOPa_OTA', 'subirArchivo.htm', 
        function(data, mensaje){ console.log("mensaje: " + mensaje); },
        function(error){ console.log("error: " + error); }); 
}
function subirArchivoPadronesMPOPa_OTA(){
    var archivos = document.getElementById('archivoMPOPa_OTA').files;
    if (!archivos.length) { setMensaje('#mensajeMPOPa_OTA', 'SUBA ARCHIVO', 3); return; }
    var archivo = archivos[0];
    var formData = new FormData();
    formData.append('archivo', archivo);
    
    ajaxGeneralMejorado(["mensajeMPOPa_OTA", "ENVIANDO..."], null, null, "subirArchivoPadrones.htm", formData, function(){}, 
        function(datar, lblMje){ ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){});});  
}

function ready_ota_mantenimientoProyectoOtassPadrones() {
    crearComponentesMPOPa_OTA();
    asignarEventosMPOPa_OTA();
}
function crearComponentesMPOPa_OTA() {
//    $("#btnSubirArchivoMPOPa_OTA").button();
//    estilizaBoton("#btnSubirArchivoMPOPa_OTA", BTN.BUSCAR);
    $("#btnNuevoMPOPa_OTA").button();
    $("#btnRegistrarMPOPa_OTA").button();
    $("#btnEliminarMPOPa_OTA").button();
    $("#btnLimpiarMPOPa_OTA").button();
    $("#btnCerrarMPOPa_OTA").button();
    $("#btnBuscarMPOPa_OTA").button();
    $("#btnCargarArchivoExcelMPOPa_OTA").button();
    
    estilizaBoton("#btnNuevoMPOPa_OTA", BTN.NUEVO);
    estilizaBoton("#btnRegistrarMPOPa_OTA", BTN.GUARDAR);
    estilizaBoton("#btnEliminarMPOPa_OTA", BTN.ELIMINAR);
    estilizaBoton("#btnLimpiarMPOPa_OTA", BTN.NUEVO);    
    estilizaBoton("#btnCerrarMPOPa_OTA", BTN.CANCELAR);  
    estilizaBoton("#btnBuscarMPOPa_OTA", BTN.BUSCAR);
    estilizaBoton("#btnCargarArchivoExcelMPOPa_OTA", BTN.SUBIR_ARCHIVO);    
    
    crearTablaPadronBaseMPOPa_OTA("#tbPadronesBaseMPOPa_OTA", "#pTbPadronesBaseMPOPa_OTA");
    crearTablaPadronBaseDetalleMPOPa_OTA("#tbPadronBaseDetalleMPOPa_OTA", "#pTbPadronBaseDetalleMPOPa_OTA");
    crearTablaPadronMPOPa_OTA("#tbPadronesMPOPa_OTA", "#pTbPadronesMPOPa_OTA");
    crearTablaPadronDetalleMPOPa_OTA("#tbPadronDetalleMPOPa_OTA", "#pTbPadronDetalleMPOPa_OTA");
    crearTablaSuministrosMPOPa_OTA("#tbSuministrosMPOPa_OTA", "#pTbSuministrosMPOPa_OTA");
    
    $("#tabs_MPOPa_OTA").crearTabs();
    estilizaFileInput($("#archivoMPOPa_OTA"));
}
function asignarEventosMPOPa_OTA() {    
    var idProvincia = $("#txtIdProvinciaMPOPa_OTA").val();
    var idDistrito = $("#txtIdDistritoMPOPa_OTA").val();    
    var idProyectoOtass = $("#txtIdProyectoOtassMPOPa_OTA").val();
    if(idProvincia.trim() !== "" && idDistrito.trim() !== "" && idProyectoOtass.trim() !== "") buscarPadronVisitasMPOPa_OTA(idProvincia, idDistrito, idProyectoOtass);
    
    $("#btnNuevoMPOPa_OTA").click(function(){ nuevoMPOPa_OTA(); });    
    $("#btnCargarArchivoExcelMPOPa_OTA").click(function () {cargarArchivoExcelMPOPa_OTA();});    
    $("#btnRegistrarMPOPa_OTA").click(function (){ verificarDatosMPOPa_OTA(); });
    $("#btnEliminarMPOPa_OTA").click(function (){ confirmarEliminarMPOPa_OTA(); });
    $("#btnLimpiarMPOPa_OTA").click(function (){ nuevoMPOPa_OTA(); });
    $("#btnCerrarMPOPa_OTA").click(function (){ cerrarDetalleMPOPa_OTA(); });         
    $("#btnBuscarMPOPa_OTA").click(function () {verificarCamposBuscarMPOPa_OTA();});        
    
    crearDialogMensajeConfirmacion("#dialog-registrarMPOPa_OTA", null,function(){ registrarMPOPa_OTA(); $("#dialog-registrarMPOPa_OTA").dialog("close");},null, "&#191; SEGURO QUE DESEA GUARDAR?");            
        
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listasMPOPa_OTA.listaProvincias,
        usuarioProvincia: listasMPOPa_OTA.usuarioProvincia,
        usuarioDistrito: listasMPOPa_OTA.usuarioDistrito,        
        idCompProvincia: "#txtIdProvinciaMPOPa_OTA",
        descCompProvincia: "#txtDescProvinciaMPOPa_OTA",
        idCompDistrito: "#txtIdDistritoMPOPa_OTA",
        descCompDistrito: "#txtDescDistritoMPOPa_OTA",
        idCompSiguiente: "#txtIdProyectoOtassMPOPa_OTA",
        booTodos: true
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);  
    
    cargaDataAutoComp(listasMPOPa_OTA.listaProyectoOtass, "#txtIdProyectoOtassMPOPa_OTA", "#txtDesProyectoOtassMPOPa_OTA", "#txtIdProyectoOtassZonalMPOPa_OTA");
    cargaDataAutoComp(listasMPOPa_OTA.listaProyectoOtassZonal, "#txtIdProyectoOtassZonalMPOPa_OTA", "#txtDesProyectoOtassZonalMPOPa_OTA", "#txtNombrePadronMPOPa_OTA");
    cargaDataAutoComp(listasMPOPa_OTA.listaProyectoOtassPersonal, "#txtIdPersonaAsignadaMPOPa_OTA", "#txtDesPersonaAsignadaMPOPa_OTA", "#btnRegistrarMPOPa_OTA");
    
    //NO ELIMINAR
    $("#btnEliminarMPOPa_OTA").hide();
}
function crearTablaPadronBaseMPOPa_OTA(tabla, pie) {
    $(tabla).jqGrid({
        datatype: "local",
        editurl:'clientArray',
        height: 'auto',
        width: '750',
        rowNum: 10,
        rowList: [10,20,50],
        colNames: ['ID', 'ID PADRON BASE', 'PROYECTO OTASS', 'PROYECTO OTASS ZONAL', 'NOMBRE PADRON', 'PERSONA ASIGNADA', 'FECHA', 'TOTAL SUM.'],
        colModel: [
            { name: 'idPadronBase', index:'idPadronBase', width:30, key:true, hidden:true },
            { name: 'idPadronBaseAux', index:'idPadronBaseAux', width:30, align: 'center' },            
            { name: 'proyectoOtass', index: 'proyectoOtass', width: 60, align: 'center' },           
            { name: 'proyectoOtassZonal', index: 'proyectoOtassZonal', width: 90, align: 'center' }, 
            { name: 'nombrePadronBase', index: 'nombrePadronBase', width: 90, align: 'center' },            
            { name: 'personaAsignada', index: 'personaAsignada', width: 50, align: 'center' },
            { name: 'fechaRegistro', index: 'fechaRegistro', width: 30, align: 'center' },            
            { name: 'totalSuministros', index: 'totalSuministros', width: 30, align: 'center' }            
        ], 
        pager: pie,
        viewrecords: true,
        caption: "PADRONES BASE"
    });    
    $.addBtnImprimir(tabla, 'pdf');
    $.addFuncBuscar(tabla);    
}
function crearTablaPadronBaseDetalleMPOPa_OTA(tabla, pie) {
    $(tabla).jqGrid({
        datatype: "local",
        editurl:'clientArray',
        height: 'auto',
        width: '750',
        rownumbers: true,
        rowNum: 20,
        rowList: [20,50,100],
        colNames: ['ID PADRON DETALLE', 'SUMNISTRO', 'TITULAR', 'DIRECCION', 'PROVINCIA', 'DISTRITO', 'CATEGORIA', 'SIT. CONEX.', 'NUM. MESES DEUDA', 'MONTO DEUDA', 'SALDO CTA. CTE.'],
        colModel: [
            { name: 'idPadronBaseDetalle', index:'idPadronBaseDetalle', width:10, key:true},
            { name: 'numInscripcion', index: 'numInscripcion', width:30, align:'center' },                        
            { name: 'nombreTitular', index: 'nombreTitular', width:50, align:'center' },         
            { name: 'direccion', index: 'direccion', width:70 },
            { name: 'provincia', index: 'provincia', width: 30, align: 'center' },
            { name: 'distrito', index: 'distrito', width: 30, align: 'center' },
            { name: 'descCategoria', index: 'descCategoria', width: 50, align: 'center' },
            { name: 'desSituacionConaguaT', index: 'desSituacionConaguaT', width: 50, align: 'center' },
            { name: 'numMesesDeuda', index: 'numMesesDeuda', width: 30, align: 'center' },
            { name: 'montoDeuda', index: 'montoDeuda', width: 30, align: 'center' },
            { name: 'saldoCtaCte', index: 'saldoCtaCte', width: 30, align: 'center' }
        ],
        pager: pie,
        viewrecords: true,
        caption: "PADRON BASE DETALLE"
    });
    $.addBtnImprimir(tabla, 'pdf');    
    $.addBtnExportarExcelBasico(tabla, pie, 'xls', 'PADRON BASE DETALLE');    
    $.addFuncBuscar(tabla);
}
function crearTablaPadronMPOPa_OTA(tabla, pie) {
    $(tabla).jqGrid({
        datatype: "local",
        editurl:'clientArray',
        height: 'auto',
        width: '750',
        rowNum: 10,
        rowList: [10,20,50],
        colNames: ['ID', 'ID PADRON', 'PROYECTO OTASS', 'PROYECTO OTASS ZONAL', 'NOMBRE PADRON', 'PERSONA ASIGNADA', 'FECHA', 'TOTAL SUM'],
        colModel: [
            { name: 'idPadron', index:'idPadron', width:30, key:true, hidden:true },
            { name: 'idPadronAux', index:'idPadronAux', width:30, align: 'center' },            
            { name: 'proyectoOtass', index: 'proyectoOtass', width: 60, align: 'center' },           
            { name: 'proyectoOtassZonal', index: 'proyectoOtassZonal', width: 90, align: 'center' }, 
            { name: 'nombrePadron', index: 'nombrePadron', width: 90, align: 'center' },            
            { name: 'personaAsignada', index: 'personaAsignada', width: 50, align: 'center' },
            { name: 'fechaRegistro', index: 'fechaRegistro', width: 30, align: 'center' },
            { name: 'totalSuministros', index: 'totalSuministros', width: 30, align: 'center' }
        ], 
        pager: pie,
        viewrecords: true,
        caption: "PADRONES"
    });
    $.addBtnImprimir(tabla, 'pdf');
    $.addFuncBuscar(tabla);
}
function crearTablaPadronDetalleMPOPa_OTA(tabla, pie){
    $(tabla).jqGrid({
        datatype: "local",
        editurl:'clientArray',
        height: 'auto',
        width: '750',
        rownumbers: true,
        rowNum: 20,
        rowList: [20,50,100],
        colNames: ['ID PADRON DETALLE', 'SUMNISTRO', 'TITULAR', 'DIRECCION', 'PROVINCIA', 'DISTRITO', 'CATEGORIA', 'SIT. CONEX.','NUM. MESES DEUDA', 'MONTO DEUDA', 'SALDO CTA. CTE.'],
        colModel: [
            { name: 'idPadronDetalle', index:'idPadronDetalle', width:10, key:true},
            { name: 'numInscripcion', index: 'numInscripcion', width:30, align:'center' },            
            { name: 'nombreTitular', index: 'nombreTitular', width:50, align:'center' },         
            { name: 'direccionPredio', index: 'direccionPredio', width:70 },
            { name: 'provincia', index: 'provincia', width: 30, align: 'center' },
            { name: 'distrito', index: 'distrito', width: 30, align: 'center' },
            { name: 'descCategoria', index: 'descCategoria', width: 50, align: 'center' },
            { name: 'desSituacionConaguaT', index: 'desSituacionConaguaT', width: 50, align: 'center' },
            { name: 'numMesesDeuda', index: 'numMesesDeuda', width: 30, align: 'center' },
            { name: 'montoMesesDeuda', index: 'montoMesesDeuda', width: 30, align: 'center' },
            { name: 'saldoCtaCte', index: 'saldoCtaCte', width: 30, align: 'center' }
        ],
        pager: pie,
        viewrecords: true,
        caption: "PADRON DETALLE"
    });    
    $.addBtnImprimir(tabla, 'pdf');
    $.addBtnExportarExcelBasico(tabla, pie, 'xls', 'PADRON DETALLE');    
    $.addFuncBuscar(tabla);
}
function crearTablaSuministrosMPOPa_OTA(tabla, pie) {
    $(tabla).jqGrid({
        datatype: "local",
        editurl:'clientArray',
        height: 'auto',
        width: '750',
        rowNum: 20,        
        rowList: [20,50,100,200],
        colNames: ['numInscripcion', 'nombreTitular', 'direccionPredio', 'Provincia', 'Distrito', 'idCorrCategoria', 'DesCategoria', 'idSituacionConaguaT', 'desSituacionConaguaT', 'numMesesDeuda', 'montoMesesDeuda', 'saldoCtaCte'],
        colModel: [            
            { name: 'numInscripcion', index: 'numInscripcion', width: 30, align: 'center', key:true },
            { name: 'nombreTitular', index: 'nombreTitular', width: 90, align: 'center' },
            { name: 'direccionPredio', index: 'direccionPredio', width: 90, align: 'center' },
            { name: 'provincia', index: 'provincia', width: 30, align: 'center' },
            { name: 'distrito', index: 'distrito', width: 30, align: 'center' },
            { name: 'idCorrCategoria', index: 'idCorrCategoria', width: 50, align: 'center', hidden:true },
            { name: 'descCategoria', index: 'descCategoria', width: 50, align: 'center' },
            { name: 'idSituacionConaguaT', index: 'idSituacionConaguaT', width: 50, align: 'center', hidden:true },
            { name: 'desSituacionConaguaT', index: 'desSituacionConaguaT', width: 50, align: 'center' },
            { name: 'numMesesDeuda', index: 'numMesesDeuda', width: 30, align: 'center' },
            { name: 'montoMesesDeuda', index: 'montoMesesDeuda', width: 30, align: 'center' },
            { name: 'saldoCtaCte', index: 'saldoCtaCte', width: 30, align: 'center' }
        ],
        pager: pie,
        viewrecords: true,
        caption: "SUMINISTROS"
    });        
    $.addBtnImprimir(tabla, 'pdf');
    $.addBtnExportarExcelBasico(tabla, pie, 'xls', 'SUMINISTROS CARGADOS DE EXCEL');    
    $.addFuncBuscar(tabla);    
}
function exportarExcelBasicoMPOPa_OTA(tabla){
    var wb = XLSX.utils.table_to_book(document.getElementById(tabla));
    XLSX.writeFile(wb, "SheetJSTable.xlsx");
}
function nuevoMPOPa_OTA(){
    mostrarFormularioDetalleMPOPa_OTA(["btnRegistrarMPOPa_OTA","REGISTRAR"]);
}
function mostrarFormularioDetalleMPOPa_OTA(btn){
    $("#btnNuevoMPOPa_OTA").hide();
    bajarPantallaParaDetalle("#tbPadronDetalleMPOPa_OTA"); 
    $("#divMPOPaD_OTA").show();    
    limpiarFormulatioConClase("clsTxtMPOPa_OTA", "archivoMPOPa_OTA", null, ["mensajeDetalleMPOPa_OTA", "INGRESE DATOS"], btn);
    $("#tbSuministrosMPOPa_OTA").clearGridData();
}
function cargarArchivoExcelMPOPa_OTA() {        
    cargarSoloArchivoConFormData("mensajeDetalleMPOPa_OTA", null, ["tbSuministrosMPOPa_OTA", 0], "cargarArchivoExcelParaGenerarPatron.htm", "archivoMPOPa_OTA", 
    function(){ $("#tbSuministrosMPOPa_OTA").clearGridData(); },
    function(){ $(".clsTxtMPOPa2_OTA").attr("readonly", false); $("#txtIdProyectoOtassZonalMPOPa_OTA").focus(); }, 
    function(){ $(".clsTxtMPOPa2_OTA").attr("readonly", true); });
}
function verificarDatosMPOPa_OTA(){
    var campos = [];        
    campos.push({ id:"#txtIdProyectoOtassZonalMPOPa_OTA", descripcion:"PROYECTO_ZONAL"});
    campos.push({ id:"#txtIdPersonaAsignadaMPOPa_OTA", descripcion:"PERSONA_ASIGNADA"});
    campos.push({ id:"#txtNombrePadronMPOPa_OTA", descripcion:"NOMBRE_PADRON"});
    
    var salida = evaluarCamposVacios(campos);
    if($.trim(salida).length!=0){
        setMensaje("#mensajeDetalleMPOPa_OTA", "CAMPOS FALTANTES: "+salida, MSG.FRACASO);
        return;
    }
    if($("#tbSuministrosMPOPa_OTA").getGridParam("reccount")<=0){
        setMensaje("#mensajeDetalleMPOPa_OTA", "NO HAY SUMINISTROS PARA REGISTRAR PADRON", MSG.FRACASO);
        return;
    }    
    setMensaje("#mensajeDetalleMPOPa_OTA", "", 1);
    $("#dialog-registrarMPOPa_OTA").dialog("open");
}
function registrarMPOPa_OTA(){
    console.log("registrarMPOPa_OTA");
    var suministros = obtenerSuministosParaPadronMPOPa_OTA("#tbSuministrosMPOPa_OTA");
    var data = {        
        registrarActualizar: ($("#btnRegistrarMPOPa_OTA").attr("value") == "REGISTRAR")? 1 : 2, //1: REGISTRAR : ACTUALIZAR        
        idPadron: $("#txtIdPadronMPOPa_OTA").html(),
        idProyectoOtassZonal: $("#txtIdProyectoOtassZonalMPOPa_OTA").val(),
        idPersonaAsignada: $("#txtIdPersonaAsignadaMPOPa_OTA").val(),
        nombrePadron: $("#txtNombrePadronMPOPa_OTA").val(),
        arraySuministros: JSON.stringify(suministros)
    };    
    ajaxGeneralMejorado(["mensajeDetalleMPOPa_OTA", "REGISTRANDO..."], ".clsBtnMPOPa_OTA", ["tbPadronesMPOPa_OTA", data.registrarActualizar, data.idPadron], "registrarActualizarPadron.htm", data, function(){}, 
        function(datar, lblMje){ 
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){ $("#txtIdPadronMPOPa_OTA").html(JSON.parse(data).idPadron); /* ponerTextBoton("btnRegistrarMPOPa_OTA", "ACTUALIZAR"); */ /*AHORA NO SE PUEDE ACTUALIZAR*/; });});        
}
function obtenerSuministosParaPadronMPOPa_OTA(tabla){
    var suministros=[];
    var listaSuministros = $(tabla).jqGrid("getGridParam","data");
    for(var i in listaSuministros) suministros.push({
        numInscripcion : listaSuministros[i].numInscripcion, 
        idCorrCategoria : listaSuministros[i].idCorrCategoria, 
        descCategoria : listaSuministros[i].descCategoria,
        idSituacionConaguaT : listaSuministros[i].idSituacionConaguaT, 
        desSituacionConaguaT : listaSuministros[i].desSituacionConaguaT,
        numMesesDeuda : listaSuministros[i].numMesesDeuda,
        montoMesesDeuda : listaSuministros[i].montoMesesDeuda,
        saldoCtaCte : listaSuministros[i].saldoCtaCte
    });        
    console.log(suministros);
    return suministros;  
}
function verificarCamposBuscarMPOPa_OTA() {
    var campos = [
        {id: "#txtIdProvinciaMPOPa_OTA", descripcion: "PROVINCIA"},
        {id: "#txtIdDistritoMPOPa_OTA", descripcion: "DISTRITO"},
        {id: "#txtIdProyectoOtassMPOPa_OTA", descripcion: "PROYECTO_OTASS"}
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length !== 0) setMensaje("#mensajeMPOPa_OTA", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
    else {        
        var idProvincia = $("#txtIdProvinciaMPOPa_OTA").val();
        var idDistrito = $("#txtIdDistritoMPOPa_OTA").val();        
        var idProyectoOtass = $("#txtIdProyectoOtassMPOPa_OTA").val();        
        //buscarPadronesBaseMPOPa_OTA(idProvincia, idDistrito, idProyectoOtass);
        buscarPadronesMPOPa_OTA(idProvincia, idDistrito, idProyectoOtass);
    }
}
function buscarPadronesBaseMPOPa_OTA(idProvincia, idDistrito, idProyectoOtass){
    var data = {        
        idProvincia: idProvincia,        
        idDistrito: idDistrito,
        idProyectoOtass: idProyectoOtass
    };
    ajaxGeneralMejorado(["mensajeMPOPa_OTA", "BUSCANDO PADRONES BASE..."], ".clsBtnMPOPa_OTA", ["tbPadronesBaseMPOPa_OTA", 0], "buscarPadronesBase.htm", data, function(){}, 
        function(datar, lblMje){ ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){});});        
}
function buscarPadronBaseDetallesMPOPa_OTA(idPadronBase){
    ajaxGeneralMejorado(["mensajeMPOPa_OTA", "BUSCANDO DETALLE DE PADR\xD3N BASE..."], ".clsBtnMPOPa_OTA", ["tbPadronBaseDetalleMPOPa_OTA", 0], "buscarPadronBaseDetalles.htm", {idPadronBase: idPadronBase}, function(){}, 
        function(datar, lblMje){ ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){});});        
}
function buscarPadronesMPOPa_OTA(idProvincia, idDistrito, idProyectoOtass){
    var data = {        
        idProvincia: idProvincia,        
        idDistrito: idDistrito,
        idProyectoOtass: idProyectoOtass
    };
    ajaxGeneralMejorado(["mensajeMPOPa_OTA", "BUSCANDO PADRONES..."], ".clsBtnMPOPa_OTA", ["tbPadronesMPOPa_OTA", 0], "buscarPadrones.htm", data, function(){}, 
        function(datar, lblMje){ ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){});});        
}
function buscarPadronDetallesMPOPa_OTA(idPadron){
    console.log("idPadron: " + idPadron);
    ajaxGeneralMejorado(["mensajeMPOPa_OTA", "BUSCANDO DETALLE DE PADR\xD3N..."], ".clsBtnMPOPa_OTA", ["tbPadronDetalleMPOPa_OTA", 0], "buscarPadronDetalles.htm", {idPadron: idPadron}, function(){ $("#btnCerrarMPOPa_OTA").click(); }, 
        function(datar, lblMje){ ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){});});        
}
///USADO PARA MOSTRAR DETALLE EN FORMULARIO, ahora usar: buscarPadronDetallesMPOPa_OTA
function cargaDetalleMPOPa_OTA(idProyectoOtass){    
    ajaxGeneralMejorado(["mensajeDetalleMPOPa_OTA", "CONSULTANDO..."], ".clsBtnMPOPa_OTA", null, "buscarProyectoOtass.htm", {idProyectoOtass:idProyectoOtass}, 
        function(){ mostrarFormularioDetalleMPOPa_OTA(["btnRegistrarMPOPa_OTA","ACTUALIZAR"]);}, 
        function(datar, lblMje){ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){
                dataJson = JSON.parse(data);                 
//                $("#txtIdProOtaMPOPa_OTA").html(dataJson.idProyectoOtass);
//                $("#txtNomProOtaMPOPa_OTA").val(dataJson.nombreProyectoOtass);
//                $("#txtAbrMPOPa_OTA").val(dataJson.abreviatura);
//                $("#txtDesMPOPa_OTA").val(dataJson.descripcion);
//                $("#txtDesCorMPOPa_OTA").val(dataJson.descripcionCorta);
                ponerTextBoton("btnRegistrarMPOPa_OTA", "ACTUALIZAR");
                cerrarDetalleMPOPa_OTA();
        });});
}
function confirmarEliminarMPOPa_OTA(){
    $("#dialog-eliminarMPOPa_OTA").dialog("open");
}
function eliminarMPOPa_OTA(){             
    ajaxGeneralMejorado(["mensajeDetalleMPOPa_OTA", "ELIMINANDO..."], ".clsBtnMPOPa_OTA", ["tbProyectoOtassMPOPa_OTA", 3], "eliminarProyectoOtass.htm",  {idProyectoOtass: $("#txtIdProOtaMPOPa_OTA").html()}, function(){}, 
        function(datar, lblMje){ 
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){ ponerTextBoton("btnRegistrarMPOPa_OTA", "REGISTRAR"); });});      
}
function cerrarDetalleMPOPa_OTA(){
    $("#divMPOPaD_OTA").hide();
    $("#btnNuevoMPOPa_OTA").show();
}
