var generalListaProvinciasEPL_Med  ;
var generalUsuarioProvinciaEPL_Med;
var generalUsuarioDistritoEPL_Med ;
function inicializar_med_EmitirPadronLecturas(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo,isAbiertoPeriodoActual){
    crearComponentesEPL_Med(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo,isAbiertoPeriodoActual);
    asignarEventosEPL_Med();
    iniciarEPL_Med();
}

function crearComponentesEPL_Med(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo,isAbiertoPeriodoActual){
    saltoSiguiente("#txtIdDistritoEPL_Med","#txtIdCicloEPL_Med" );
    saltoSiguiente("#txtIdCicloEPL_Med","#txtIdSectorEPL_Med" );
//    saltoSiguiente("#txtIdSectorEPL_Med","#txtIdRutaEPL_Med" );
    saltoSiguiente("#txtIdSectorEPL_Med","#btnDescargarPadronEPL_Med" );
//    saltoSiguiente("#txtIdRutaEPL_Med","#btnDescargarPadronEPL_Med" );
    $("#btnDescargarPadronEPL_Med").button();
    estilizaBoton("#btnDescargarPadronEPL_Med", BTN.DESCARGAR_ARCHIVO);  
    
    var idSiguientePeriodo = usuarioProvincia==0?"#txtIdProvinciaEPL_Med":usuarioDistrito==0?"#txtIdDistritoEPL_Med":"#txtIdCicloEPL_Med";
    if(isAbiertoPeriodoActual){
        crearPeriodo("#txtMesEPL_Med", "#txtHPeriodoEPL_Med", "#txtAnioEPL_Med", "#txtHPeriodoEPL_Med", objPeriodo, idSiguientePeriodo);    
    }else {
        $("#btnDescargarPadronEPL_Med").button('option','disabled',true);
        setMensaje("#mensajeEPL_Med", "NO SE HA ENCONTRADO UN PERIODO ABIERTO",3);
    }
    generalListaProvinciasEPL_Med = listaProvinciasGenCarg;
    generalUsuarioProvinciaEPL_Med = usuarioProvincia;
    generalUsuarioDistritoEPL_Med = usuarioDistrito;
    carga_Prov_Dist_Sec_EPL_Med();
}
function carga_Prov_Dist_Sec_EPL_Med() {
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : generalListaProvinciasEPL_Med,
        usuarioProvincia:generalUsuarioProvinciaEPL_Med,
        usuarioDistrito: generalUsuarioDistritoEPL_Med,
        idCompProvincia : "#txtIdProvinciaEPL_Med",
        descCompProvincia : "#txtDescProvinciaEPL_Med",
        idCompDistrito : "#txtIdDistritoEPL_Med",
        descCompDistrito : "#txtDescDistritoEPL_Med",
        idCompSiguiente : "#txtIdCicloEPL_Med",
        funcionDistrito: funcionAutoCompDistritoEPL_Med
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function asignarEventosEPL_Med(){
    $("#btnDescargarPadronEPL_Med").click(function(){
        var campos = [
        {
            id:"#txtMesEPL_Med",
            descripcion:"MES"
        },
        {
            id:"#txtAnioEPL_Med",
            descripcion:"A&Ntilde;O"
        },
        {
            id:"#txtIdProvinciaEPL_Med",
            descripcion:"PROVINCIA"
        },
        {
            id:"#txtIdDistritoEPL_Med",
            descripcion:"DISTRITO"
        },

        {
            id:"#txtIdCicloEPL_Med",
            descripcion:"CICLO"
        },
        {
            id:"#txtIdSectorEPL_Med",
            descripcion:"SECTOR"
        }
//        ,

//        {
//            id:"#txtIdRutaEPL_Med",
//            descripcion:"RUTA"
//        }
        ];
        var mensaje = evaluarCamposVacios(campos);
        if($.trim(mensaje).length!=0){ 
            setMensaje("#mensajeEPL_Med", "CAMPOS FALTANTES: "+mensaje, 3);
        }
        else
        {
            emitirPadronEPL_Med();               
        }      
    });
}

function emitirPadronEPL_Med(){
    var exito = false;
    var data={
        mes : $("#txtMesEPL_Med").val(),
        anio : $("#txtAnioEPL_Med").val(),
        idProvincia:$("#txtIdProvinciaEPL_Med").val(),
        idDistrito:$("#txtIdDistritoEPL_Med").val(),
        idCiclo:$("#txtIdCicloEPL_Med").val(),
        idSector:$("#txtIdSectorEPL_Med").val(),
        numRuta:0 //$("#txtIdRutaEPL_Med").val()
    };
    ajaxGeneral("verificarEmisionPadronLecturas.htm",data, 
        function(){
            setMensaje("#mensajeEPL_Med", "OBTENIENDO REPORTE ...(ESPERE POR FAVOR)", 1);
            adcoui("#btnDescargarPadronEPL_Med", false);
        },
        function(datar){
            ejecutarSuccessDefault(datar,
                function(msg,datat){
                    setMensaje("#mensajeEPL_Med", msg, 1);                    
                    exito = true;
                    var d = $.param(data);
                    $.download('emitirPadronLecturasNeo.htm','filename=reporte&format=xls&'+d,"btnDescargarPadronEPL_Med","mensajeEPL_Med");                      
                },
                function(msg){
                    setMensaje("#mensajeEPL_Med", msg, 0);   
                    adcoui("#btnDescargarPadronEPL_Med", true);
                },
                function(msg){
                    setMensaje("#mensajeEPL_Med", msg, 0);     
                    adcoui("#btnDescargarPadronEPL_Med", true);
                });
        },function(a,b,msg){
            setMensaje("#mensajeEPL_Med", msg, 0);   
            adcoui("#btnDescargarPadronEPL_Med", true);
        },function(){
            adcoui("#btnDescargarPadronEPL_Med", !exito);
        },false);
}

function bloqueoTxt(boo){
    $("#txtIdProvinciaEPL_Med").attr("disabled",boo);
    $("#txtIdDistritoEPL_Med").attr("disabled",boo);
    $("#txtIdCicloEPL_Med").attr("disabled",boo);
}

function iniciarEPL_Med(){
    $("#btnGenerarEPL_Med").button("option","disabled",true);
    $("#ColumnaRutaLecturaEPL_Med").hide();
    $("#txtMesEPL_Med").focus();
}

function funcionAutoCompDistritoEPL_Med(idProvincia){
    return  function(idDistrito){
        obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorEPL_Med", "#txtDescSectorEPL_Med", "#txtIdRutaEPL_Med", 
            function(idSectorComercial){
                if(idSectorComercial!==undefined && idSectorComercial != null){
                    obtenerRutasLectura(idProvincia, idDistrito, idSectorComercial, "#txtIdRutaEPL_Med", "#txtDescRutaEPL_Med", "#btnDescargarPadronEPL_Med",null,true,false);
                }                            
            },true,false);
        
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloEPL_Med", "#txtDescCicloEPL_Med", "#txtIdSectorEPL_Med",null,false,false);       
        $("#txtIdRutaEPL_Med").autocomplete( "destroy" );
        $("#txtIdRutaEPL_Med").val("");
        $("#txtDescRutaEPL_Med").val("");
    };
}