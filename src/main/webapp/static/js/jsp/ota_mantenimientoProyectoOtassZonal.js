function inicializar_ota_mantenimientoProyectoOtassZonal(){
    crearComponentesMPOZ_OTA();
    asignatEventosMPOZ_OTA();     
}
function crearComponentesMPOZ_OTA(){
    $("#btnNuevoMPOZ_OTA").button();
    $("#btnRegistrarMPOZ_OTA").button();
    $("#btnEliminarMPOZ_OTA").button();
    $("#btnLimpiarMPOZ_OTA").button();
    $("#btnCerrarMPOZ_OTA").button();         
    
    estilizaBoton("#btnNuevoMPOZ_OTA", BTN.NUEVO);
    estilizaBoton("#btnRegistrarMPOZ_OTA", BTN.GUARDAR);
    estilizaBoton("#btnEliminarMPOZ_OTA", BTN.ELIMINAR);
    estilizaBoton("#btnLimpiarMPOZ_OTA", BTN.NUEVO);
    estilizaBoton("#btnCerrarMPOZ_OTA", BTN.CANCELAR);       
    
    crearTablaMPOZ_OTA("#listaProyectosOtassMPOZ_OTA","#plistaProyectosOtassMPOZ_OTA");  
}
function asignatEventosMPOZ_OTA(){    
    $("#btnNuevoMPOZ_OTA").click(function(){ nuevoMPOZ_OTA(); });
    $("#btnRegistrarMPOZ_OTA").click(function (){ verificarDatosMPOZ_OTA(); });
    $("#btnEliminarMPOZ_OTA").click(function (){ confirmarEliminarMPOZ_OTA(); });
    $("#btnLimpiarMPOZ_OTA").click(function (){ nuevoMPO_OTA(); });
    $("#btnCerrarMPOZ_OTA").click(function (){ cerrarDetalleMPOZ_OTA(); });
        
    crearDialogMensajeConfirmacion("#dialog-registrarMPOZ_OTA", null,function(){ registrarMPOZ_OTA(); $("#dialog-registrarMPOZ_OTA").dialog("close"); },null, "&#191; SEGURO QUE DESEA GUARDAR?");    
    crearDialogMensajeConfirmacion("#dialog-eliminarMPOZ_OTA", null,function(){ eliminarMPOZ_OTA(); $("#dialog-eliminarMPOZ_OTA").dialog("close"); },null, "&#191; SEGURO QUE DESEA ELIMINAR?");    
    cargaDataAutoComp(listasMPOZ_OTA.listaProyectoOtass, "#txtIdProyectoOtassMPOZ_OTA", "#txtDesProyectoOtassMPOZ_OTA", "#txtIdProvinciaMPOZ_OTA");        
    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listasMPOZ_OTA.listaProvincias,
        usuarioProvincia: listasMPOZ_OTA.usuarioProvincia,
        usuarioDistrito: listasMPOZ_OTA.usuarioDistrito,
        usuarioZonal: listasMPOZ_OTA.usuarioZonal,
        idCompProvincia: "#txtIdProvinciaMPOZ_OTA",
        descCompProvincia: "#txtDesProvinciaMPOZ_OTA",
        idCompDistrito: "#txtIdDistritoMPOZ_OTA",
        descCompDistrito: "#txtDesDistritoMPOZ_OTA",
        idCompSiguiente: "#txtIdProyectoOtassMPOZ_OTA"
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito); 
}
function crearTablaMPOZ_OTA(tabla, pie){    
    var c = ['ID','ID PROYECTO ZONAL','PROVINCIA','DISTRITO','PROYECTO OTASS'];
    var cm = [
        {name:'idProyectoOtassZonal',index:'idProyectoOtassZonal',width:2,align:'center',hidden:true,key:true,},
        {name:'idProyectoOtassZonalAux',index:'idProyectoOtassZonalAux',width:1,align:'center'},
        {name:'desProvincia',index:'desProvincia',width:1,align:'center'},
        {name:'desDistrito',index:'desDistrito',width:1,align:'center'},     
        {name:'descripcionCorta',index:'descripcionCorta',width:2,align:'center'}
    ];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:700,
        caption: 'Proyectos Zonal Otass',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,30,50], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        pager: pie
    });
    $(tabla).trigger('reloadGrid');        
    $.addBtnImprimir(tabla);
    $.addFuncBuscar(tabla);
}
function nuevoMPOZ_OTA(){
    mostrarFormularioDetalleMPOZ_OTA(["btnRegistrarMPOZ_OTA","REGISTRAR"]);
}
function mostrarFormularioDetalleMPOZ_OTA(btn){
    $("#btnNuevoMPOZ_OTA").hide();
    bajarPantallaParaDetalle("#listaProyectoOtassPersonalMPOZ_OTA"); 
    $("#divMPOZD_OTA").show();    
    limpiarFormulatioConClase("clsTxtMPOZ_OTA", "txtIdProvinciaMPOZ_OTA", null, ["mensajeDetalleMPOZ_OTA", "INGRESE DATOS"], btn);
}
function verificarDatosMPOZ_OTA(){
    var campos = [];        
    campos.push({ id:"#txtIdProyectoOtassMPOZ_OTA", descripcion:"PROYECTO_OTASS"});
    campos.push({ id:"#txtIdProvinciaMPOZ_OTA", descripcion:"PROVINCIA"});
    campos.push({ id:"#txtIdDistritoMPOZ_OTA", descripcion:"DISTRITO"});    
    
    var salida = evaluarCamposVacios(campos);
    if($.trim(salida).length!=0){
        setMensaje("#mensajeDetalleMPOZ_OTA", "CAMPOS FALTANTES: "+salida, MSG.FRACASO);
        return;
    }
    setMensaje("#mensajeDetalleMPOZ_OTA", "", MSG.INFO);
    $("#dialog-registrarMPOZ_OTA").dialog("open");
}
function registrarMPOZ_OTA(){
    var data = {        
        registrarActualizar: ($("#btnRegistrarMPOZ_OTA").attr("value") == "REGISTRAR")? 1 : 2, //1: REGISTRAR : ACTUALIZAR        
        idProyectoOtassZonal: $("#txtIdProyectoOtassZonalMPOZ_OTA").html(),
        idProyectoOtass: $("#txtIdProyectoOtassMPOZ_OTA").val(),
        idProvincia: $("#txtIdProvinciaMPOZ_OTA").val(),
        idDistrito: $("#txtIdDistritoMPOZ_OTA").val()
        
    };    
    ajaxGeneralMejorado(["mensajeDetalleMPOZ_OTA", "REGISTRANDO..."], ".clsBtnMPOZ_OTA", ["listaProyectosOtassMPOZ_OTA", data.registrarActualizar, data.idProyectoOtassZonal], "registrarActualizarProyectoOtassZonal.htm", data, function(){}, 
        function(datar, lblMje){ 
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){ $("#txtIdProyectoOtassZonalMPOZ_OTA").html(JSON.parse(data).idProyectoOtassZonal); ponerTextBoton("btnRegistrarMPOZ_OTA", "ACTUALIZAR"); });});       
}
function cargaDetalleMPOZ_OTA(idProyectoOtassZonal){    
    ajaxGeneralMejorado(["mensajeDetalleMPOZ_OTA", "CONSULTANDO..."], ".clsBtnMPOZ_OTA", null, "buscarProyectoOtassZonal.htm", {idProyectoOtassZonal:idProyectoOtassZonal}, 
        function(){ mostrarFormularioDetalleMPOZ_OTA(["btnRegistrarMPOZ_OTA","ACTUALIZAR"]);}, 
        function(datar, lblMje){ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){
                dataJson = JSON.parse(data);                                                
                $("#txtIdProyectoOtassZonalMPOZ_OTA").html(dataJson.idProyectoOtassZonal);
                asignarValorAC("#txtIdProyectoOtassMPOZ_OTA","#txtDesProyectoOtassMPOZ_OTA", dataJson.idProyectoOtass);
                asignarValorAC("#txtIdProvinciaMPOZ_OTA","#txtDesProvinciaMPOZ_OTA", dataJson.idProvincia);
                $("#txtIdDistritoMPOZ_OTA").val(dataJson.idDistrito);
                $("#txtDesDistritoMPOZ_OTA").val(dataJson.desDistrito);
                ponerTextBoton("btnRegistrarMPOZ_OTA", "ACTUALIZAR");
        });});
}
function confirmarEliminarMPOZ_OTA(){
    $("#dialog-eliminarMPOZ_OTA").dialog("open");
}
function eliminarMPOZ_OTA(){             
    ajaxGeneralMejorado(["mensajeDetalleMPOZ_OTA", "ELIMINANDO..."], ".clsBtnMPOZ_OTA", ["listaProyectosOtassMPOZ_OTA", 3], "eliminarProyectoOtassZonal.htm",  {idProyectoOtassZonal: $("#txtIdProyectoOtassZonalMPOZ_OTA").html()}, function(){}, 
        function(datar, lblMje){ 
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){ ponerTextBoton("btnRegistrarMPOZ_OTA", "REGISTRAR"); });});      
}
function cerrarDetalleMPOZ_OTA(){
    $("#divMPOZD_OTA").hide();
    $("#btnNuevoMPOZ_OTA").show();
}
