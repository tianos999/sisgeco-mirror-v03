function inicializar_ota_mantenimientoProyectoOtass(){
    crearComponentesMPO_OTA();
    asignatEventosMPO_OTA();
}
function crearComponentesMPO_OTA(){
    $("#btnNuevoMPO_OTA").button();
    $("#btnRegistrarMPO_OTA").button();
    $("#btnEliminarMPO_OTA").button();
    $("#btnLimpiarMPO_OTA").button();
    $("#btnCerrarMPO_OTA").button();
    
    estilizaBoton("#btnNuevoMPO_OTA", BTN.NUEVO);
    estilizaBoton("#btnRegistrarMPO_OTA", BTN.GUARDAR);
    estilizaBoton("#btnEliminarMPO_OTA", BTN.ELIMINAR);
    estilizaBoton("#btnLimpiarMPO_OTA", BTN.NUEVO);    
    estilizaBoton("#btnCerrarMPO_OTA", BTN.CANCELAR);            
    
    crearTablaMPO_OTA("#tbProyectoOtassMPO_OTA","#pTbProyectoOtassMPO_OTA");
}
function asignatEventosMPO_OTA(){    
    $("#btnNuevoMPO_OTA").click(function(){ nuevoMPO_OTA(); });
    $("#btnRegistrarMPO_OTA").click(function (){ verificarDatosMPO_OTA(); });
    $("#btnEliminarMPO_OTA").click(function (){ confirmarEliminarMPO_OTA(); });
    $("#btnLimpiarMPO_OTA").click(function (){ nuevoMPO_OTA(); });
    $("#btnCerrarMPO_OTA").click(function (){ cerrarDetalleMPO_OTA(); });
        
    crearDialogMensajeConfirmacion("#dialog-registrarMPO_OTA", null,function(){ registrarMPO_OTA(); $("#dialog-registrarMPO_OTA").dialog("close");},null, "&#191; SEGURO QUE DESEA GUARDAR?");            
    crearDialogMensajeConfirmacion("#dialog-eliminarMPO_OTA", null,function(){ eliminarMPO_OTA(); $("#dialog-eliminarMPO_OTA").dialog("close");},null, "&#191; SEGURO QUE DESEA ELIMINAR?");            
    
    saltoSiguiente("#txtNomProOtaMPO_OTA", "#txtAbrMPO_OTA");
    saltoSiguiente("#txtAbrMPO_OTA", "#txtDesMPO_OTA");
    saltoSiguiente("#txtDesMPO_OTA", "#txtDesCorMPO_OTA");
    saltoSiguiente("#txtDesCorMPO_OTA", "#btnRegistrarMPO_OTA");  
}
function crearTablaMPO_OTA(tabla, pie){    
    var c = ['ID','ID PROYECTO','NOMBRE','ABREVIATURA','DESCRIPCION','DES. CORTA', 'TOTAL FIN. PROGRAMADO', 'TOTAL FIN. TRANSFERIDO'];
    var cm = [
        {name:'idProyectoOtass',index:'idProyectoOtass',width:1,align:'center',hidden:true,key:true},
        {name:'idProyectoOtassAux',index:'idProyectoOtassAux',width:1,align:'center'},
        {name:'nombreProyectoOtass',index:'nombreProyectoOtass',width:2,align:'center'},
        {name:'abreviatura',index:'abreviatura',width:2,align:'center'},
        {name:'descripcion',index:'descripcion',width:7,align:'center'},
        {name:'descripcionCorta',index:'descripcionCorta',width:4,align:'center'},
        {name:'totalFinancieroProgramado',index:'totalFinancieroProgramado',width:3,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}},
        {name:'totalFinancieroTransferido',index:'totalFinancieroTransferido',width:3,align:'center',formatter:'number',formatoptions:{decimalSeparator: '.',thousandsSeparator: ', ',decimalPlaces: 2,defaultValue: '0.00'}}
    ];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:700,
        caption: 'Proyectos Otass',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        pager: pie
    });
    $(tabla).trigger('reloadGrid');        
    $.addBtnImprimir(tabla);
    $.addFuncBuscar(tabla);
}
function nuevoMPO_OTA(){
    mostrarFormularioDetalleMPO_OTA(["btnRegistrarMPO_OTA","REGISTRAR"]);
}
function mostrarFormularioDetalleMPO_OTA(btn){
    $("#btnNuevoMPO_OTA").hide();
    bajarPantallaParaDetalle("#tbProyectoOtassMPO_OTA"); 
    $("#divMPOD_OTA").show();    
    limpiarFormulatioConClase("clsTxtMPO_OTA", "txtNomProOtaMPO_OTA", null, ["mensajeDetalleMPO_OTA", "INGRESE DATOS"], btn);
}
function verificarDatosMPO_OTA(){
    var campos = [];        
    campos.push({ id:"#txtNomProOtaMPO_OTA", descripcion:"NOMBRE_PROYECTO"});
    campos.push({ id:"#txtAbrMPO_OTA", descripcion:"ABREVIATURA"});
    campos.push({ id:"#txtDesMPO_OTA", descripcion:"DESCRIPCION"});
    campos.push({ id:"#txtDesCorMPO_OTA", descripcion:"DESCRIPCION_CORTA"});
    
    var salida = evaluarCamposVacios(campos);
    if($.trim(salida).length!=0){
        setMensaje("#mensajeDetalleMPO_OTA", "CAMPOS FALTANTES: "+salida, MSG.FRACASO);
        return;
    }
    setMensaje("#mensajeDetalleMPO_OTA", "", 1);
    $("#dialog-registrarMPO_OTA").dialog("open");
}
function registrarMPO_OTA(){
    var data = {        
        registrarActualizar: ($("#btnRegistrarMPO_OTA").attr("value") == "REGISTRAR")? 1 : 2, //1: REGISTRAR : ACTUALIZAR        
        idProyectoOtass: $("#txtIdProOtaMPO_OTA").html(),
        nombreProyectoOtass:   $("#txtNomProOtaMPO_OTA").val().toUpperCase(),
        abreviatura: $("#txtAbrMPO_OTA").val().toUpperCase(),        
        descripcion: $("#txtDesMPO_OTA").val().toUpperCase(),
        descripcionCorta: $("#txtDesCorMPO_OTA").val().toUpperCase()
    };    
    ajaxGeneralMejorado(["mensajeDetalleMPO_OTA", "REGISTRANDO..."], ".clsBtnMPO_OTA", ["tbProyectoOtassMPO_OTA", data.registrarActualizar, data.idProyectoOtass], "registrarActualizarProyectoOtass.htm", data, function(){}, 
        function(datar, lblMje){ 
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){ $("#txtIdProOtaMPO_OTA").html(JSON.parse(data).idProyectoOtass); ponerTextBoton("btnRegistrarMPO_OTA", "ACTUALIZAR"); });});       
}
function cargaDetalleMPO_OTA(idProyectoOtass){    
    ajaxGeneralMejorado(["mensajeDetalleMPO_OTA", "CONSULTANDO..."], ".clsBtnMPO_OTA", null, "buscarProyectoOtass.htm", {idProyectoOtass:idProyectoOtass}, 
        function(){ mostrarFormularioDetalleMPO_OTA(["btnRegistrarMPO_OTA","ACTUALIZAR"]);}, 
        function(datar, lblMje){ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){
                dataJson = JSON.parse(data);                                                
                $("#txtIdProOtaMPO_OTA").html(dataJson.idProyectoOtass);
                $("#txtNomProOtaMPO_OTA").val(dataJson.nombreProyectoOtass);
                $("#txtAbrMPO_OTA").val(dataJson.abreviatura);
                $("#txtDesMPO_OTA").val(dataJson.descripcion);
                $("#txtDesCorMPO_OTA").val(dataJson.descripcionCorta);
                ponerTextBoton("btnRegistrarMPO_OTA", "ACTUALIZAR");
        });});
}
function confirmarEliminarMPO_OTA(){
    $("#dialog-eliminarMPO_OTA").dialog("open");
}
function eliminarMPO_OTA(){             
    ajaxGeneralMejorado(["mensajeDetalleMPO_OTA", "ELIMINANDO..."], ".clsBtnMPO_OTA", ["tbProyectoOtassMPO_OTA", 3], "eliminarProyectoOtass.htm",  {idProyectoOtass: $("#txtIdProOtaMPO_OTA").html()}, function(){}, 
        function(datar, lblMje){ 
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){ ponerTextBoton("btnRegistrarMPO_OTA", "REGISTRAR"); });});      
}
function cerrarDetalleMPO_OTA(){
    $("#divMPOD_OTA").hide();
    $("#btnNuevoMPO_OTA").show();
}
