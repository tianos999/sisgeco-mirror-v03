function inicializar_cob_seguimientoProgramaCortes(listaProvincias,provinciaUsuario, distritoUsuario,objPeriodo){    
    crearComponentesSPC_Cob(listaProvincias,provinciaUsuario, distritoUsuario,objPeriodo);
    asignarEventosSPC_Cob();
}
function crearComponentesSPC_Cob(listaProvincias,provinciaUsuario, distritoUsuario,objPeriodo){
    $("#btn_imprimirProgCortesSPC_Cob").button();    
    estilizaBoton("#btn_imprimirProgCortesSPC_Cob",BTN.DESCARGAR_ARCHIVO);
    crearPeriodo( "#txtMesSPC_Cob",  "#txtHPeriodoSPC_Cob",  "#txtAnioSPC_Cob",  "#txtAnioSPC_Cob", objPeriodo, "#txt_idProvinciaSPC_Cob");    
    cargaDataAutoProvinciaDistritosSPC_Cob(listaProvincias,provinciaUsuario,distritoUsuario);    
}
function asignarEventosSPC_Cob(){
    saltoSiguiente("#txt_numProgramaCortesBuscarSPC_Cob", "#btn_imprimirProgCortesSPC_Cob",'num');    
        
    $("#btn_imprimirProgCortesSPC_Cob").click(function(){
        var prueba =[
            {
                id:"#txtMesSPC_Cob",
                descripcion:"MES"
            },
            {
                id:"#txtAnioSPC_Cob",
                descripcion:"A&Ntilde;O"
            },
            {
                id:"#txt_idProvinciaSPC_Cob",
                descripcion:"PROVINCIA"
            },
            {
                id:"#txt_idDistritoSPC_Cob",
                descripcion:"DISTRITO"
            },
            {
                id:"#txtIdCicloSPC_Cob",
                descripcion:"CICLO"
            },
            {
                id:"#txt_numProgramaCortesBuscarSPC_Cob",
                descripcion:"N&#176;_DE_PROGRAMA"
            }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeSeguimientoProgramaCortesSPC_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");            
        }else{
            $("#mensajeSeguimientoProgramaCortesSPC_Cob").html("");
           buscarProgramaCortes_SPC();
        }
    });    
}
function buscarProgramaCortes_SPC(){
    var miData = new Object();
    miData.idProvincia=$("#txt_idProvinciaSPC_Cob").val();
    miData.idDistrito=$("#txt_idDistritoSPC_Cob").val();
    miData.idCiclo=$("#txtIdCicloSPC_Cob").val();
    miData.anio=$("#txtAnioSPC_Cob").val();
    miData.mes=$("#txtMesSPC_Cob").val();
    miData.numPrograma=$("#txt_numProgramaCortesBuscarSPC_Cob").val();
    ajaxGeneral("verificarProgramaCortes.htm", miData,
        function(){
            $("#btn_imprimirProgCortesSPC_Cob").button('option','disabled',true);
            $("#mensajeSeguimientoProgramaCortesSPC_Cob").html("<p class='lbinfo2'>BUSCANDO...</p>");
        }, function(dataRecibida){
            ejecutarSuccessDefault(dataRecibida, function(msg,data){
                $("#mensajeSeguimientoProgramaCortesSPC_Cob").html(msg);
                $.download('GenerarReporte_CortesPendientesProgramaCortes.htm','filename=reporte&format=pdf&numPrograma='+$("#txt_numProgramaCortesBuscarSPC_Cob").val(),'btn_imprimirProgCortesSPC_Cob','mensajeSeguimientoProgramaCortesSPC_Cob');
            }, function(msg){
                $("#mensajeSeguimientoProgramaCortesSPC_Cob").html(msg);
            }, function(msg){
                $("#mensajeSeguimientoProgramaCortesSPC_Cob").html(msg);
            });
        },function(){}, function(){
            $("#btn_imprimirProgCortesSPC_Cob").button('option','disabled',false);
        });
}
function cargaDataAutoProvinciaDistritosSPC_Cob(listaProvincias, usuarioProvincia, usuarioDistrito){
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,         
        idCompProvincia : "#txt_idProvinciaSPC_Cob",
        descCompProvincia : "#txt_descProvinciaSPC_Cob",
        idCompDistrito : "#txt_idDistritoSPC_Cob",        
        descCompDistrito : "#txt_descDistritoSPC_Cob",
        idCompSiguiente : "#txtIdCicloSPC_Cob",
        funcionDistrito : funcionDistritoAutoCompSPC_Cob
            
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionDistritoAutoCompSPC_Cob(idProvincia){
    return function(idDistrito){        
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloSPC_Cob", "#txtDescCicloSPC_Cob", "#txt_numProgramaCortesBuscarSPC_Cob");
    }
}