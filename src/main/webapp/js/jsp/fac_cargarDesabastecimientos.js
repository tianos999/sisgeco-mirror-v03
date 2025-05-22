
function inicializar_fac_cargar_desabastecimientos(listaProvincias,usuarioProvincia,usuarioDistrito,objPeriodo){
    crearComponentesCD_FAC(listaProvincias,usuarioProvincia,usuarioDistrito,objPeriodo);
    asignarEventosCD_FAC();
}
function crearComponentesCD_FAC(listaProvincias,usuarioProvincia,usuarioDistrito,objPeriodo){    
    $("#btnCargarDesabastecimientosCD_FAC").button();
    estilizaBoton("#btnCargarDesabastecimientosCD_FAC", BTN.SUBIR_ARCHIVO);
    $("#btnEliminarDesabastecimientosCD_FAC").button();
    estilizaBoton("#btnEliminarDesabastecimientosCD_FAC", BTN.ELIMINAR);
    crearPeriodo("#txtMesCD_FAC","#hdd_mesDesabastecimientosCD_FAC","#txtAnioCD_FAC", "#hdd_anioDesabastecimientosCD_FAC",objPeriodo, null, true,
        function(){
//                asignarValorAC("#txtIdProvinciaCD_FAC", "#txtDescProvinciaCD_FAC", "");
                $("#btnCargarDesabastecimientosCD_FAC").button("option","disabled",true);
                $("#btnEliminarDesabastecimientosCD_FAC").button("option","disabled",true);
                setMensaje("#mensajeCD_FAC", "SELECCION LA PROVINCIA", 1);
                var componentes = [
                    { id:"#txtMesCD_FAC", descripcion:"MES" },
                    { id:"#txtAnioCD_FAC", descripcion:"A&Ntile;O" },
                    { id:"#txtIdProvinciaCD_FAC", descripcion:"PROVINCIA" }
                ];
                var mensaje = evaluarCamposVacios(componentes);
                if($.trim(mensaje).length == 0 && $("#txtIdProvinciaCD_FAC").is(":disabled")){
                    verificarDesabastecimientosCD_FAC();
                }
        }
    ); 
    $("#btnCargarDesabastecimientosCD_FAC").button("option","disabled",true);
    $("#btnEliminarDesabastecimientosCD_FAC").button("option","disabled",true);
    estilizaFileInput($("#archivoCD_FAC"));
    crearTablaSuministrosCD_FAC("#tbSuministrosCD_FAC", "#pTbSuministrosCD_FAC");
    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaCD_FAC",
        descCompProvincia : "#txtDescProvinciaCD_FAC",
        idCompDistrito : "#txtIdDistritoCD_FAC",
        descCompDistrito : "#txtDescDistritoCD_FAC",
        idCompSiguiente : "#txtIdCicloCD_FAC",
        funcionProvincia : funcionProvinciaAutoCompCD_FAC,
        funcionDistrito : funcionDistritoAutoCompCD_FAC
    };    
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    $("#txtMesCD_FAC").focus();
    
    crearDialogMensajeConfirmacion("#dialog-cargar-desabastecimientos_CD_FAC", null,
    function(){
        $("#dialog-cargar-desabastecimientos_CD_FAC").dialog("close");
        cargarDesabastecimientosCD_FAC();
    }, null, "&#191; EST&Aacute; SEGURO DE CARGAR DESABASTECIMIENTOS?");
    crearDialogMensajeConfirmacion("#dialog-eliminar-desabastecimientos_CD_FAC", null,
        function(){
            $("#dialog-eliminar-desabastecimientos_CD_FACc").dialog("close");
            eliminarDesabastecimientosCD_FAC();            
        }, null, "&#191; EST&Aacute; SEGURO DE ELIMINAR DESABASTECIMIENTOS?");
    
}
function crearTablaSuministrosCD_FAC(tabla, pie) {
    $(tabla).jqGrid({
        datatype: "local",
        editurl:'clientArray',
        height: 'auto',
        width: '420',
        rowNum: 20,        
        rowList: [20,50,100,200],
        rownumbers: true,
        colNames: ['Suministro', '% Descuento', 'Observacion'],
        colModel: [            
            { name: 'numInscripcion', index: 'numInscripcion', width: 30, align: 'center', key:true },
            { name: 'porcentajeDescuento', index: 'porcentajeDescuento', width: 25, align: 'center' },
            { name: 'observacion', index: 'observacion', width: 80, align: 'center' }            
        ],
        pager: pie,
        viewrecords: true,
        caption: "SUMINISTROS"
    });        
    $.addBtnImprimir(tabla, 'PDF');
    $.addBtnExportarExcelBasico(tabla, pie, 'XLS', 'suministros');
    $.addFuncBuscar(tabla);    
}
function funcionProvinciaAutoCompCD_FAC(){
    verificarCamposCargarDesabastecimientosCD_FAC( function() { verificarDesabastecimientosCD_FAC() }); 
}
function funcionDistritoAutoCompCD_FAC(idProvincia){
    return  function(idDistrito){
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloCD_FAC", "#txtDescCicloCD_FAC", "#txtFechaInicioTLCD_FAC");
    };
}
function funcionDistritoAutoCompCD_FAC(idProvincia){
    return  function(idDistrito){
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloCD_FAC", "#txtDescCicloCD_FAC", "#txtFechaInicioTLCD_FAC");
    };
}
function asignarEventosCD_FAC(){
    $("#btnCargarDesabastecimientosCD_FAC").click(function () { 
        verificarCamposCargarDesabastecimientosCD_FAC( function() { $("#dialog-cargar-desabastecimientos_CD_FAC").dialog("open"); }); 
    });
    $("#btnEliminarDesabastecimientosCD_FAC").click(function(){ 
        verificarCamposCargarDesabastecimientosCD_FAC( function() { $("#dialog-eliminar-desabastecimientos_CD_FAC").dialog("open"); });
    });
}
function verificarCamposCargarDesabastecimientosCD_FAC(funcion) {
    var componentes = [
        { id:"#txtMesCD_FAC", descripcion:"MES" },
        { id:"#txtAnioCD_FAC", descripcion:"A&Ntile;O" },
        { id:"#txtIdProvinciaCD_FAC", descripcion:"PROVINCIA" }
    ];
    var mensaje = evaluarCamposVacios(componentes);
    if($.trim(mensaje).length!=0) $("#mensajeCD_FAC").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");        
    else funcion();    
}
function verificarDesabastecimientosCD_FAC() {
    var data = {               
        idPeriodoMes: $("#txtMesCD_FAC").val(),
        idPeriodoAnio: $("#txtAnioCD_FAC").val(),
        idProvincia: $("#txtIdProvinciaCD_FAC").val()
    };
    ajaxGeneralMejorado(["mensajeCD_FAC", "BUSCANDO..."], ".clsBtnCD_FAC", null, "verificarDesabastecimientos.htm", data,
        function(){ 
            $("#btnCargarDesabastecimientosCD_FAC").button("option","disabled",true);
            $("#divTbsuministrosCD_FAC").hide();
        },
        function(datar, lblMje){ ejecutarSuccessDefaultMejorado(lblMje, datar, 
                function(mensaje, data){ // EXITO NO HAY DESABASTECIMEITNO Y SE PUEDE CARGAR
                    $("#btnCargarDesabastecimientosCD_FAC").button("option","disabled",false); 
                    $("#btnEliminarDesabastecimientosCD_FAC").button("option","disabled",true); 
                },
                function(mensaje, data){ // FRACASO SI HAY DESABASTECIMEITNO PERO SE PUEDE ELIMINAR
                    $("#btnCargarDesabastecimientosCD_FAC").button("option","disabled",true); 
                    $("#btnEliminarDesabastecimientosCD_FAC").button("option","disabled",false);
                    console.log("data: " + data);
                    if(ESTADO_PADRON_DESABASTECIMIENTOS.CARGADO === data) $("#btnEliminarDesabastecimientosCD_FAC").button("option","disabled",false);            
                    if(ESTADO_PADRON_DESABASTECIMIENTOS.PROCESADO === data) $("#btnEliminarDesabastecimientosCD_FAC").button("option","disabled",true);                
                }
        );});   
}
function cargarDesabastecimientosCD_FAC() {
//    cargarSoloArchivoConFormData("mensajeCD_FAC", null, null, "cargarDesabastecimientos.htm", "archivoCD_FAC");
    var data = {               
        idPeriodoMes: $("#txtMesCD_FAC").val(),
        idPeriodoAnio: $("#txtAnioCD_FAC").val(),
        idProvincia: $("#txtIdProvinciaCD_FAC").val(),        
    };
    cargarSoloArchivoYCamposConFormData("mensajeCD_FAC", null, ["tbSuministrosCD_FAC", 0], "cargarDesabastecimientos.htm", "archivoCD_FAC", data, 
        function(){ 
            $("#btnCargarDesabastecimientosCD_FAC").button("option","disabled",true);
            $("#divTbsuministrosCD_FAC").hide();
        }
    , 
        function(){
            $("#divTbsuministrosCD_FAC").show();
            $("#btnCargarDesabastecimientosCD_FAC").button("option","disabled",true);
            $("#btnEliminarDesabastecimientosCD_FAC").button("option","disabled",false);
        }
    ,
        function(mensaje, data){
            if(mensaje.indexOf("SUMINISTROS OBSERVADOS" !== -1)){
                $("#divTbsuministrosCD_FAC").show();
                $("#tbSuministrosCD_FAC").clearGridData();
                $("#tbSuministrosCD_FAC").jqGrid('setGridParam', { data: JSON.parse(data) });   
                $("#tbSuministrosCD_FAC").trigger('reloadGrid');
            }            
            if(ESTADO_PADRON_DESABASTECIMIENTOS.CARGADO === data) $("#btnEliminarDesabastecimientosCD_FAC").button("option","disabled",false);            
            if(ESTADO_PADRON_DESABASTECIMIENTOS.PROCESADO === data) $("#btnEliminarDesabastecimientosCD_FAC").button("option","disabled",true);                
            $("#btnCargarDesabastecimientosCD_FAC").button("option","disabled",false);
        }
    ,
        function(){
            $("#btnCargarDesabastecimientosCD_FAC").button("option","disabled",false);            
        }
    );
}
function eliminarDesabastecimientosCD_FAC() {
    var data = {               
        idPeriodoMes: $("#txtMesCD_FAC").val(),
        idPeriodoAnio: $("#txtAnioCD_FAC").val(),
        idProvincia: $("#txtIdProvinciaCD_FAC").val()
    };
    ajaxGeneralMejorado(["mensajeCD_FAC", "ELIMINANDO..."], ".clsBtnCD_FAC", null, "eliminarDesabastecimientos.htm", data, 
        function(){
            $("#divTbsuministrosCD_FAC").hide(); 
            $("#btnEliminarDesabastecimientosCD_FAC").button("option","disabled",true); 
        }, 
        function(datar, lblMje){ ejecutarSuccessDefaultMejorado(lblMje, datar, 
            function(mensaje, data){ 
                $("#btnCargarDesabastecimientosCD_FAC").button("option","disabled",false); 
                $("#btnEliminarDesabastecimientosCD_FAC").button("option","disabled",true); 
            }
        );});   
}
