
function ready_med_gestionarPadronSuministrosTomaLectura() {
    crearComponentesGPSTL_MED();
    asignarEventosGPSTL_MED();
}
function crearComponentesGPSTL_MED() {
//    $("#btnSubirArchivoGPSTL_MED").button();
//    estilizaBoton("#btnSubirArchivoGPSTL_MED", BTN.BUSCAR);
    $("#btnNuevoGPSTL_MED").button();
    $("#btnRegistrarGPSTL_MED").button();
    $("#btnEliminarGPSTL_MED").button();
    $("#btnLimpiarGPSTL_MED").button();
    $("#btnCerrarGPSTL_MED").button();
    $("#btnBuscarGPSTL_MED").button();
    $("#btnCargarArchivoExcelGPSTL_MED").button();
    
    estilizaBoton("#btnNuevoGPSTL_MED", BTN.NUEVO);
    estilizaBoton("#btnRegistrarGPSTL_MED", BTN.GUARDAR);
    estilizaBoton("#btnEliminarGPSTL_MED", BTN.ELIMINAR);
    estilizaBoton("#btnLimpiarGPSTL_MED", BTN.NUEVO);    
    estilizaBoton("#btnCerrarGPSTL_MED", BTN.CANCELAR);  
    estilizaBoton("#btnBuscarGPSTL_MED", BTN.BUSCAR);
    estilizaBoton("#btnCargarArchivoExcelGPSTL_MED", BTN.SUBIR_ARCHIVO);    
        
    crearTablaPadronGPSTL_MED("#tbPadronesGPSTL_MED", "#pTbPadronesGPSTL_MED");
    crearTablaPadronDetalleGPSTL_MED("#tbPadronDetalleGPSTL_MED", "#pTbPadronDetalleGPSTL_MED");
    crearTablaSuministrosGPSTL_MED("#tbSuministrosGPSTL_MED", "#pTbSuministrosGPSTL_MED");
    
    $("#tabs_GPSTL_MED").crearTabs();
    estilizaFileInput($("#archivoGPSTL_MED"));
}
function asignarEventosGPSTL_MED() {    
    var idProvincia = $("#txtIdProvinciaGPSTL_MED").val();
    var idDistrito = $("#txtIdDistritoGPSTL_MED").val();       
    if(idProvincia.trim() !== "" && idDistrito.trim() !== "") buscarPadronVisitasGPSTL_MED(idProvincia, idDistrito);
    
    $("#btnNuevoGPSTL_MED").click(function(){ nuevoGPSTL_MED(); });    
    $("#btnCargarArchivoExcelGPSTL_MED").click(function () { cargarArchivoExcelGPSTL_MED(); });    
    $("#btnRegistrarGPSTL_MED").click(function (){ verificarDatosGPSTL_MED(); });
    $("#btnEliminarGPSTL_MED").click(function (){ confirmarEliminarGPSTL_MED(); });
    $("#btnLimpiarGPSTL_MED").click(function (){ nuevoGPSTL_MED(); });
    $("#btnCerrarGPSTL_MED").click(function (){ cerrarDetalleGPSTL_MED(); });         
    $("#btnBuscarGPSTL_MED").click(function () {verificarCamposBuscarGPSTL_MED();});        
    
    crearDialogMensajeConfirmacion("#dialog-registrarGPSTL_MED", null,function(){ registrarGPSTL_MED(); $("#dialog-registrarGPSTL_MED").dialog("close");},null, "&#191; SEGURO QUE DESEA GUARDAR?");            
        
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listasGPSTL_MED.listaProvinciasTodos,
        usuarioProvincia: listasGPSTL_MED.usuarioProvincia,
        usuarioDistrito: listasGPSTL_MED.usuarioDistrito,        
        idCompProvincia: "#txtIdProvinciaGPSTL_MED",
        descCompProvincia: "#txtDescProvinciaGPSTL_MED",
        idCompDistrito: "#txtIdDistritoGPSTL_MED",
        descCompDistrito: "#txtDescDistritoGPSTL_MED",
        idCompSiguiente: "#btnBuscarGPSTL_MED",
        booTodos: true
    };    
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);  
    
    var dataAutoSeleccionaProvinciaDistrito2 = {
        listaProvincias: listasGPSTL_MED.listaProvincias,
        usuarioProvincia: listasGPSTL_MED.usuarioProvincia,
        usuarioDistrito: listasGPSTL_MED.usuarioDistrito,        
        usuarioZonal: listasGPSTL_MED.usuarioZonal,
        idCompProvincia: "#txtIdProvincia2GPSTL_MED",
        descCompProvincia: "#txtDescProvincia2GPSTL_MED",
        idCompDistrito: "#txtIdDistrito2GPSTL_MED",
        descCompDistrito: "#txtDescDistrito2GPSTL_MED",
        idCompSiguiente: "#txtIdPersonaAsignadaGPSTL_MED",
        booTodos: true
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito2);    
        
    cargaDataAutoComp(listasGPSTL_MED.listaProyectoOtassPersonal, "#txtIdPersonaAsignadaGPSTL_MED", "#txtDesPersonaAsignadaGPSTL_MED", "#btnRegistrarGPSTL_MED");
    cargaDataAutoComp(listasGPSTL_MED.listaUsuarios, "#txtIdPersonaAsignadaGPSTL_MED", "#txtDesPersonaAsignadaGPSTL_MED", "#txtNombrePadronGPSTL_MED");
    
    //NO ELIMINAR
    $("#btnEliminarGPSTL_MED").hide();
}
function crearTablaPadronGPSTL_MED(tabla, pie) {
    $(tabla).jqGrid({
        datatype: "local",
        editurl:'clientArray',
        height: 'auto',
        width: '750',
        rowNum: 10,
        rowList: [10,20,50],
        colNames: ['ID', 'ID PADRON', 'PROVINCIA', 'DISTRITO', 'NOMBRE PADRON', 'PERSONA ASIGNADA', 'FECHA', 'TOTAL SUM'],
        colModel: [
            { name: 'idPadron', index:'idPadron', width:30, key:true, hidden:true },
            { name: 'idPadronAux', index:'idPadronAux', width:30, align: 'center' },            
            { name: 'provincia', index: 'provincia', width: 30, align: 'center' },           
            { name: 'distrito', index: 'distrito', width: 30, align: 'center' }, 
            { name: 'nombrePadron', index: 'nombrePadron', width: 70, align: 'center' },            
            { name: 'personaAsignada', index: 'personaAsignada', width: 90, align: 'center' },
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
function crearTablaPadronDetalleGPSTL_MED(tabla, pie){
    $(tabla).jqGrid({
        datatype: "local",
        editurl:'clientArray',
        height: 'auto',
        width: '750',
        rownumbers: true,
        rowNum: 20,
        rowList: [20,50,100],
        colNames: ['ID PADRON DETALLE', 'SUMNISTRO', 'TITULAR', 'DIRECCION', 'PROVINCIA', 'DISTRITO', 'PERSONA ASIGNADA'],
        colModel: [
            { name: 'idPadronDetalle', index:'idPadronDetalle', width:10, key:true},
            { name: 'numInscripcion', index: 'numInscripcion', width:20, align:'center' },            
            { name: 'nombreTitular', index: 'nombreTitular', width:50, align:'center' },         
            { name: 'direccionPredio', index: 'direccionPredio', width:70 },
            { name: 'provincia', index: 'provincia', width: 20, align: 'center' },
            { name: 'distrito', index: 'distrito', width: 20, align: 'center' },
            { name: 'personaAsignada', index: 'personaAsignada', width: 30, align: 'center' }
        ],
        pager: pie,
        viewrecords: true,
        caption: "PADRON DETALLE"
    });    
    $.addBtnImprimir(tabla, 'pdf');
    $.addBtnExportarExcelBasico(tabla, pie, 'xls', 'PADRON DETALLE');    
    $.addFuncBuscar(tabla);
}
function crearTablaSuministrosGPSTL_MED(tabla, pie) {
    $(tabla).jqGrid({
        datatype: "local",
        editurl:'clientArray',
        height: 'auto',
        width: '750',
        rowNum: 20,        
        rowList: [20,50,100,200],
        colNames: ['numInscripcion', 'nombreTitular', 'direccionPredio', 'Provincia', 'Distrito', 'Id Persona Asignada', 'Nombre Persona Asignada', 'Observacion'],
        colModel: [            
            { name: 'numInscripcion', index: 'numInscripcion', width: 20, align: 'center', key:true },
            { name: 'nombreTitular', index: 'nombreTitular', width: 50, align: 'center' },
            { name: 'direccionPredio', index: 'direccionPredio', width: 70, align: 'center' },
            { name: 'provincia', index: 'provincia', width: 20, align: 'center' },
            { name: 'distrito', index: 'distrito', width: 20, align: 'center' },
            { name: 'idPersonaAsignada', index: 'idPersonaAsignada', width: 20, align: 'center' },
            { name: 'nombrePersonaAsignada', index: 'nombrePersonaAsignada', width: 70, align: 'center' },
            { name: 'observacion', index: 'observacion', width: 50, align: 'center' }
        ],
        pager: pie,
        viewrecords: true,
        caption: "SUMINISTROS"
    });        
    $.addBtnImprimir(tabla, 'pdf');
    $.addBtnExportarExcelBasico(tabla, pie, 'xls', 'SUMINISTROS CARGADOS DE EXCEL');    
    $.addFuncBuscar(tabla);    
}
function exportarExcelBasicoGPSTL_MED(tabla){
    var wb = XLSX.utils.table_to_book(document.getElementById(tabla));
    XLSX.writeFile(wb, "SheetJSTable.xlsx");
}
function nuevoGPSTL_MED(){
    mostrarFormularioDetalleGPSTL_MED(["btnRegistrarGPSTL_MED","REGISTRAR"]);
}
function mostrarFormularioDetalleGPSTL_MED(btn){
    $("#btnNuevoGPSTL_MED").hide();
    bajarPantallaParaDetalle("#tbPadronDetalleGPSTL_MED"); 
    $("#divRPSTLD_MED").show();    
    limpiarFormulatioConClase("clsTxtGPSTL_MED", "archivoGPSTL_MED", null, ["mensajeDetalleGPSTL_MED", "INGRESE DATOS"], btn);
    $("#tbSuministrosGPSTL_MED").clearGridData();
}
function cargarArchivoExcelGPSTL_MED() {        
    cargarSoloArchivoConFormData("mensajeDetalleGPSTL_MED", null, ["tbSuministrosGPSTL_MED", 0], "cargarArchivoExcelParaGenerarPadronSuministrosTomaLectura.htm", "archivoGPSTL_MED", 
    function(){ $("#tbSuministrosGPSTL_MED").clearGridData(); },
    function(){ $(".clsTxtGPSTL2_MED").attr("readonly", false); $("#txtIdProvincia2GPSTL_MED").focus(); }, 
    function(){ $(".clsTxtGPSTL2_MED").attr("readonly", true); });
}
function verificarDatosGPSTL_MED(){
    var campos = [];            
    campos.push({ id:"#txtIdProvincia2GPSTL_MED", descripcion:"PROVINCIA"});
    campos.push({ id:"#txtIdDistrito2GPSTL_MED", descripcion:"DISTRITO"});
//    campos.push({ id:"#txtIdPersonaAsignadaGPSTL_MED", descripcion:"PERSONA_ASIGNADA"});
    campos.push({ id:"#txtNombrePadronGPSTL_MED", descripcion:"NOMBRE_PADRON"});
    
    var salida = evaluarCamposVacios(campos);
    if($.trim(salida).length!=0){
        setMensaje("#mensajeDetalleGPSTL_MED", "CAMPOS FALTANTES: "+salida, MSG.FRACASO);
        return;
    }
    if($("#tbSuministrosGPSTL_MED").getGridParam("reccount")<=0){
        setMensaje("#mensajeDetalleGPSTL_MED", "NO HAY SUMINISTROS PARA REGISTRAR PADRON", MSG.FRACASO);
        return;
    }    
    setMensaje("#mensajeDetalleGPSTL_MED", "", 1);
    $("#dialog-registrarGPSTL_MED").dialog("open");
}
function registrarGPSTL_MED(){
    console.log("registrarGPSTL_MED");
    var suministros = obtenerSuministosParaPadronGPSTL_MED("#tbSuministrosGPSTL_MED");
    var data = {        
        registrarActualizar: ($("#btnRegistrarGPSTL_MED").attr("value") == "REGISTRAR")? 1 : 2, //1: REGISTRAR : ACTUALIZAR        
        idPadron: $("#txtIdPadronGPSTL_MED").html(),  
        idProvincia: $("#txtIdProvincia2GPSTL_MED").val(),
        idDistrito: $("#txtIdDistrito2GPSTL_MED").val(),
        idPersonaAsignada: $("#txtIdPersonaAsignadaGPSTL_MED").val(),
        nombrePadron: $("#txtNombrePadronGPSTL_MED").val(),
        arraySuministros: JSON.stringify(suministros)
    };    
    ajaxGeneralMejorado(["mensajeDetalleGPSTL_MED", "REGISTRANDO..."], ".clsBtnGPSTL_MED", ["tbPadronesGPSTL_MED", data.registrarActualizar, data.idPadron], "registrarActualizarPadronSuministrosTomaLectura.htm", data, function(){}, 
        function(datar, lblMje){ 
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){ $("#txtIdPadronGPSTL_MED").html(JSON.parse(data).idPadron); /* ponerTextBoton("btnRegistrarGPSTL_MED", "ACTUALIZAR"); */ /*AHORA NO SE PUEDE ACTUALIZAR*/; });});        
}
function obtenerSuministosParaPadronGPSTL_MED(tabla){
    var suministros=[];
    var listaSuministros = $(tabla).jqGrid("getGridParam","data");
    for(var i in listaSuministros) suministros.push({
        numInscripcion : listaSuministros[i].numInscripcion, 
//        idCorrCategoria : listaSuministros[i].idCorrCategoria, 
//        descCategoria : listaSuministros[i].descCategoria,
//        idSituacionConaguaT : listaSuministros[i].idSituacionConaguaT, 
//        desSituacionConaguaT : listaSuministros[i].desSituacionConaguaT,
//        numMesesDeuda : listaSuministros[i].numMesesDeuda,
//        montoMesesDeuda : listaSuministros[i].montoMesesDeuda,
//        saldoCtaCte : listaSuministros[i].saldoCtaCte,
        idPersonaAsignada : listaSuministros[i].idPersonaAsignada
    });        
    console.log(suministros);
    return suministros;  
}
function verificarCamposBuscarGPSTL_MED() {
    var campos = [
        {id: "#txtIdProvinciaGPSTL_MED", descripcion: "PROVINCIA"},
        {id: "#txtIdDistritoGPSTL_MED", descripcion: "DISTRITO"}        
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length !== 0) setMensaje("#mensajeGPSTL_MED", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
    else {        
        var idProvincia = $("#txtIdProvinciaGPSTL_MED").val();
        var idDistrito = $("#txtIdDistritoGPSTL_MED").val();                
        //buscarPadronesBaseGPSTL_MED(idProvincia, idDistrito, idProyectoOtass);
        buscarPadronesGPSTL_MED(idProvincia, idDistrito);
    }
}
function buscarPadronesGPSTL_MED(idProvincia, idDistrito){
    var data = {        
        idProvincia: idProvincia,        
        idDistrito: idDistrito
    };
    ajaxGeneralMejorado(["mensajeGPSTL_MED", "BUSCANDO PADRONES..."], ".clsBtnGPSTL_MED", ["tbPadronesGPSTL_MED", 0], "buscarPadronesSuministrosTomaLectura.htm", data, function(){}, 
        function(datar, lblMje){ ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){});});        
}
function buscarPadronDetallesGPSTL_MED(idPadron){
    console.log("idPadron: " + idPadron);
    ajaxGeneralMejorado(["mensajeGPSTL_MED", "BUSCANDO DETALLE DE PADR\xD3N..."], ".clsBtnGPSTL_MED", ["tbPadronDetalleGPSTL_MED", 0], "buscarPadronDetalleSuministrosTomaLectura.htm", {idPadron: idPadron}, function(){ $("#btnCerrarGPSTL_MED").click(); }, 
        function(datar, lblMje){ ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){});});        
}
// USADO PARA MOSTRAR DETALLE EN FORMULARIO, ahora usar: buscarPadronDetallesGPSTL_MED
function cargaDetalleGPSTL_MED(idProyectoOtass){    
    ajaxGeneralMejorado(["mensajeDetalleGPSTL_MED", "CONSULTANDO..."], ".clsBtnGPSTL_MED", null, "buscarProyectoOtass.htm", {idProyectoOtass:idProyectoOtass}, 
        function(){ mostrarFormularioDetalleGPSTL_MED(["btnRegistrarGPSTL_MED","ACTUALIZAR"]);}, 
        function(datar, lblMje){ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){
                dataJson = JSON.parse(data);                 
//                $("#txtIdProOtaGPSTL_MED").html(dataJson.idProyectoOtass);
//                $("#txtNomProOtaGPSTL_MED").val(dataJson.nombreProyectoOtass);
//                $("#txtAbrGPSTL_MED").val(dataJson.abreviatura);
//                $("#txtDesGPSTL_MED").val(dataJson.descripcion);
//                $("#txtDesCorGPSTL_MED").val(dataJson.descripcionCorta);
                ponerTextBoton("btnRegistrarGPSTL_MED", "ACTUALIZAR");
                cerrarDetalleGPSTL_MED();
        });});
}
function confirmarEliminarGPSTL_MED(){
    $("#dialog-eliminarGPSTL_MED").dialog("open");
}
function eliminarGPSTL_MED(){             
    ajaxGeneralMejorado(["mensajeDetalleGPSTL_MED", "ELIMINANDO..."], ".clsBtnGPSTL_MED", ["tbProyectoOtassGPSTL_MED", 3], "eliminarProyectoOtass.htm",  {idProyectoOtass: $("#txtIdProOtaGPSTL_MED").html()}, function(){}, 
        function(datar, lblMje){ 
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){ ponerTextBoton("btnRegistrarGPSTL_MED", "REGISTRAR"); });});      
}
function cerrarDetalleGPSTL_MED(){
    $("#divRPSTLD_MED").hide();
    $("#btnNuevoGPSTL_MED").show();
}
