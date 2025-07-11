
function inicializar_cas_impedimentoSuministroMasivo(listaProvincias,usuarioProvincia,usuarioDistrito,objPeriodo){    
    crearComponentesISM_Cas(listaProvincias,usuarioProvincia,usuarioDistrito,objPeriodo);
    asignarEventosISM_Cas();
}
function crearComponentesISM_Cas(listaProvincias,usuarioProvincia,usuarioDistrito,objPeriodo){    
    $("#btnLevantarImpedimentosISM_Cas").button();
    estilizaBoton("#btnLevantarImpedimentosISM_Cas", BTN.SUBIR_ARCHIVO);       
    estilizaFileInput($("#archivoISM_Cas"));
    crearTablaSuministrosISM_Cas("#tbSuministrosISM_Cas", "#pTbSuministrosISM_Cas");
    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaISM_Cas",
        descCompProvincia : "#txtDescProvinciaISM_Cas",
        idCompDistrito : "#txtIdDistritoISM_Cas",
        descCompDistrito : "#txtDescDistritoISM_Cas"          
    };    
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    $("#txtIdProvinciaISM_Cas").focus();
    
    crearDialogMensajeConfirmacion("#dialog-levantar-impedimentos_ISM_Cas", null,
    function(){
        $("#dialog-levantar-impedimentos_ISM_Cas").dialog("close");
        levantarImpedimentosISM_Cas();
    }, null, "&#191; EST&Aacute; SEGURO DE LEVANTAR LOS IMPEDIMENTOS?");
    
}
function crearTablaSuministrosISM_Cas(tabla, pie) {
    $(tabla).jqGrid({
        datatype: "local",
        editurl:'clientArray',
        height: 'auto',
        width: '700',
        rowNum: 20,        
        rowList: [20,50,100,200],
        rownumbers: true,
        colNames: ['Suministro', 'Fecha subsanacion', 'Observacion subsanacion', 'Observacion'],
        colModel: [            
            { name: 'numInscripcion', index: 'numInscripcion', width: 30, align: 'center', key:true },
            { name: 'fechaSubsanacion', index: 'fechaSubsanacion', width: 35, align: 'center' },
            { name: 'observacionSubsanacion', index: 'observacionSubsanacion', width: 120, align: 'center' }, 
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
function asignarEventosISM_Cas(){
    $("#btnLevantarImpedimentosISM_Cas").click(function () { 
        verificarCampoLevantarImpedimendosISM_Cas( function() { $("#dialog-levantar-impedimentos_ISM_Cas").dialog("open"); }); 
    });
}
function verificarCampoLevantarImpedimendosISM_Cas(funcion) {
    var componentes = [        
        { id:"#txtIdProvinciaISM_Cas", descripcion:"PROVINCIA" }
    ];
    var mensaje = evaluarCamposVacios(componentes);
    if($.trim(mensaje).length!=0) $("#mensajeISM_Cas").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");        
    else funcion();    
}
function levantarImpedimentosISM_Cas() {
    var data = {                       
        idProvincia: $("#txtIdProvinciaISM_Cas").val(),        
    };
    cargarSoloArchivoYCamposConFormData("mensajeISM_Cas", ".clsBtnISM_Cas", ["tbSuministrosISM_Cas", 0], "levantarImpedimentosMasivo.htm", "archivoISM_Cas", data, 
        function(){ 
            $("#btnLevantarImpedimentosISM_Cas").button("option","disabled",true);
            $("#divTbsuministrosISM_Cas").hide();
        }
    , 
        function(){
            $("#divTbsuministrosISM_Cas").show();
            $("#btnLevantarImpedimentosISM_Cas").button("option","disabled",true);            
        }
    ,
        function(mensaje, data){
            if(mensaje.indexOf("SUMINISTROS OBSERVADOS" !== -1)){
                $("#divTbsuministrosISM_Cas").show();
                $("#tbSuministrosISM_Cas").clearGridData();
                $("#tbSuministrosISM_Cas").jqGrid('setGridParam', { data: JSON.parse(data) });   
                $("#tbSuministrosISM_Cas").trigger('reloadGrid');
            }                        
            $("#btnLevantarImpedimentosISM_Cas").button("option","disabled",false);
        }
    ,
        function(){
            $("#btnLevantarImpedimentosISM_Cas").button("option","disabled",false);            
        }
    );
}

