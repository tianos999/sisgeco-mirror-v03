function inicializar_cob_reaperturas(listaProvincias,provinciaUsuario, distritoUsuario,objPeriodo){    
    crearComponentesRC_Cob(listaProvincias,provinciaUsuario, distritoUsuario,objPeriodo);
    asignarEventosRC_Cob();
    $("#btn_imprimirReaperturasRC_Cob").hide();
}
function crearComponentesRC_Cob(listaProvincias,provinciaUsuario, distritoUsuario,objPeriodo){
    $("#btn_imprimirReaperturasRC_Cob").button();
    $("#btnGenerarPrevioRC_Cob").button();
    $("#btnReiniciarPrevioRC_Cob").button();
    estilizaBoton("#btnGenerarPrevioRC_Cob",BTN.GENERAR);
    estilizaBoton("#btn_imprimirReaperturasRC_Cob",BTN.DESCARGAR_ARCHIVO);
    estilizaBoton("#btnReiniciarPrevioRC_Cob",BTN.ACTUALIZAR_RECARGAR);
    crearPeriodo( "#txtMesRC_Cob",  "#txtHPeriodoRC_Cob",  "#txtAnioRC_Cob",  "#txtAnioRC_Cob", objPeriodo, "#txt_idProvinciaRC_Cob");    
    cargaDataAutoProvinciaDistritosRC_Cob(listaProvincias,provinciaUsuario,distritoUsuario);    
}
function asignarEventosRC_Cob(){
    $("#btnGenerarPrevioRC_Cob").click(function(){
        validarParametrosRC_Cob();
    });
    $("#btn_imprimirReaperturasRC_Cob").click(function(){
        $.download('GenerarReporte_reaperturasConexion.htm','filename=reporte&format=pdf&idProvincia='+$("#txt_idProvinciaRC_Cob").val()+'&idDistrito='+$("#txt_idDistritoRC_Cob").val()+'&idCiclo='+$("#txtIdCicloRC_Cob").val(),'btn_imprimirReaperturasRC_Cob','mensajeReaperturaConexionRC_Cob');
    });
    $("#btnReiniciarPrevioRC_Cob").click(function(){
        cargaDinamicoComercial($("#id_flujo_ReaperturasRC_Cob").val(), "accionReiniciarReaperturas", $("#divReaperturasConexion"), {});
    });
}
function validarParametrosRC_Cob(){
    var prueba =[
            {
                id:"#txtMesRC_Cob",
                descripcion:"MES"
            },
            {
                id:"#txtAnioRC_Cob",
                descripcion:"A&Ntilde;O"
            },
            {
                id:"#txt_idProvinciaRC_Cob",
                descripcion:"PROVINCIA"
            },
            {
                id:"#txt_idDistritoRC_Cob",
                descripcion:"DISTRITO"
            },
            {
                id:"#txtIdCicloRC_Cob",
                descripcion:"CICLO"
            }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeReaperturaConexionRC_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");            
        }else{
            $("#mensajeReaperturaConexionRC_Cob").html("");
           buscarReaperturasConexion_RC();
        }
}
function buscarReaperturasConexion_RC(){
    var miData = new Object();
    miData.idProvincia=$("#txt_idProvinciaRC_Cob").val();
    miData.idDistrito=$("#txt_idDistritoRC_Cob").val();
    miData.idCiclo=$("#txtIdCicloRC_Cob").val();
    miData.anio=$("#txtAnioRC_Cob").val();
    miData.mes=$("#txtMesRC_Cob").val();    
    ajaxGeneral("verificarReaperturasConexion.htm", miData,
        function(){
            $("#btnGenerarPrevioRC_Cob").button('option','disabled',true);
            $("#btn_imprimirReaperturasRC_Cob").button('option','disabled',true);
            $("#btn_imprimirReaperturasRC_Cob").hide();
            $(".paramBusquedaRC_Cob").attr("disabled",true);
            $("#mensajeReaperturaConexionRC_Cob").html("<p class='lbinfo2'>BUSCANDO...</p>");
        }, function(dataRecibida){
            ejecutarSuccessDefault(dataRecibida, function(msg,data){
                var datat = JSON.parse(data);
                $("#mensajeReaperturaConexionRC_Cob").html(msg);                
                $("#btn_imprimirReaperturasRC_Cob").button('option','disabled',false);
                $("#btn_imprimirReaperturasRC_Cob").show();
                llenaTablaPrevioMuestreoRC_Cob(datat);
            }, function(msg){
                $("#mensajeReaperturaConexionRC_Cob").html(msg);
            }, function(msg){
                $("#mensajeReaperturaConexionRC_Cob").html(msg);
            });
        },function(){}, function(){
            $("#btnGenerarPrevioRC_Cob").button('option','disabled',false);
        });
}
function cargaDataAutoProvinciaDistritosRC_Cob(listaProvincias, usuarioProvincia, usuarioDistrito){
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,         
        idCompProvincia : "#txt_idProvinciaRC_Cob",
        descCompProvincia : "#txt_descProvinciaRC_Cob",
        idCompDistrito : "#txt_idDistritoRC_Cob",        
        descCompDistrito : "#txt_descDistritoRC_Cob",
        idCompSiguiente : "#txtIdCicloRC_Cob",
        funcionDistrito : funcionDistritoAutoCompRC_Cob
            
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionDistritoAutoCompRC_Cob(idProvincia){
    return function(idDistrito){        
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloRC_Cob", "#txtDescCicloRC_Cob", "#btnGenerarPrevioRC_Cob");
    }
}
function llenaTablaPrevioMuestreoRC_Cob(datar){
    var lastSel;
    $("#div_Tabla_PrevioReaperturas_RC_Cob").html("<table id='list_tabla_PrevioReaperturas_RC_Cob'></table><div id='plist_tabla_PrevioReaperturas_RC_Cob'></div>");
    jQuery("#list_tabla_PrevioReaperturas_RC_Cob").jqGrid({
        data: datar,
        datatype: "local",
        height: "auto", 
        url:"clientArray",
        width:'550',
        rowNum: 15,
        rowList: [15],
        colNames:['N\u00B0 Inscripci&oacute;n','Cod. Catastral','Cliente','Direcci&oacute;n'],
        cellsubmit:'clientArray',
        editurl:'clientArray', 
        colModel:[
        {
            name:'numInscripcion',
            index:'numInscripcion',
            width:20,
            align:'center',sorttype:"int",
            search:false,
            key:true
        },
        {
            name:'codCatastral',
            index:'codCatastral',
            width:30,
            align:'center',
            search:true
        },
        {
            name:'nombreCliente',
            index:'nombreCliente',
            width:50,
            align:'center'
        },
        {
            name:'direccion',
            index:'direccion',
            width:50,
            align:'center'
        }
        ],

        pager: "#plist_tabla_PrevioReaperturas_RC_Cob",
        viewrecords: true,
        caption: "Tabla Previo Reaperturas"
    }).navGrid('#plist_tabla_PrevioReaperturas_RC_Cob', {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addBtnImprimir("#list_tabla_PrevioReaperturas_RC_Cob");

}