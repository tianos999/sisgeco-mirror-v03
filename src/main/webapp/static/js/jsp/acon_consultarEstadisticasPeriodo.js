function inicializar_acon_consultarEstadisticasPeriodo(listaProvincias,usuarioProvincia,usuarioDistrito,listaCategorias,listaTipoAnalisis, listaGrupos){
    $(function(){
        $('#tabs_CEP_ACon').crearTabs();
    });
    saltoSiguiente("#txtPeriodoSCEP_ACon", "#txtNumInscripcionSCEP_ACon");
    saltoSiguiente("#txtNumInscripcionSCEP_ACon", "#btnConsultarSCEP_ACon");
   
    saltoSiguiente("#txtVolPromCEP_ACon", "#txtFecInsCEP_ACon","num",  null,function(){
        if($.trim($("#txtVolPromCEP_ACon").val().length)==0){
            $("#txtVolPromCEP_ACon").val("0");
        }
    });    
    saltoSiguiente("#txtFecInsCEP_ACon", "#btnConsultarCEP_ACon");
    $("#txtVolPromCEP_ACon").blur(function(){
        if($.trim($("#txtVolPromCEP_ACon").val().length)==0){
            $("#txtVolPromCEP_ACon").val("0");
        }
    });
    $("#btnExportarCEP_ACon").button();
    $("#btnConsultarCEP_ACon").button();
    $("#btnConsultarSCEP_ACon").button();       
    estilizaBoton("#btnConsultarSCEP_ACon",BTN.BUSCAR);    
    estilizaBoton("#btnConsultarCEP_ACon",BTN.BUSCAR);
    estilizaBoton("#btnExportarCEP_ACon", BTN.DESCARGAR_ARCHIVO);        
    buscaEscogeSuministro({
        input:'#txtNumInscripcionSCEP_ACon',
        btn:'#btnConsultarSCEP_ACon'
    });
    verificarCambiosAC("#txtIdProvinciaCEP_ACon", ["#txtDescProvinciaCEP_ACon","#txtIdDistritoCEP_ACon","#txtDescDistritoCEP_ACon","#txtIdSectorCEP_ACon","#txtDescSectorCEP_ACon"
        ,"#txtIdZonaCEP_ACon","#txtDescTZonaCEP_ACon","#txtDescZonaCEP_ACon","#txtIdViaCEP_ACon","#txtDescTViaCEP_ACon","#txtDescViaCEP_ACon","#txtIdGrupoCEP_ACon","#txtDescGrupoCEP_ACon"]
        ,function (dep){
            for(var i in dep){
                $(dep[i]).autocomplete( "destroy" );
            }            
        }
        );
    verificarCambiosAC("#txtIdDistritoCEP_ACon", ["#txtDescDistritoCEP_ACon","#txtIdSectorCEP_ACon","#txtDescSectorCEP_ACon"
        ,"#txtIdZonaCEP_ACon","#txtDescTZonaCEP_ACon","#txtDescZonaCEP_ACon","#txtIdViaCEP_ACon","#txtDescTViaCEP_ACon","#txtDescViaCEP_ACon","#txtIdGrupoCEP_ACon","#txtDescGrupoCEP_ACon"]
        ,function (dep){
            for(var i in dep){
                $(dep[i]).autocomplete( "destroy" );
            }            
        }
        );
    $("#btnConsultarSCEP_ACon").click(        
        function(){           
            $("#divListSCEP_ACon").html("");
            $("#divListSCEP_ACon").append("<table id='listSCEP_ACon' align='center'></table>");
            $("#divListSCEP_ACon").append("<div id='plistSCEP_ACon'  align='center'></div>");
            $("#divListSCEP_ACon").append("<button id='btnAnalizarSCEP_ACon' name='btnAnalizarSCEP_ACon'>Analizar</button> ");
            $("#btnAnalizarSCEP_ACon").button();
            estilizaBoton("#btnAnalizarSCEP_ACon", BTN.GENERAR);
            $("#btnAnalizarSCEP_ACon").hide();
            $("#btnAnalizarSCEP_ACon").click(function(){
                prepararGraficoS();
            });
            if(verificarEntradasSCEP_ACon()) {
                consultarSCEP_ACon();
            }
        }
        );
    $("#txtPeriodoCEP_ACon").mask("Mm/YYYY");
    $("#txtPeriodoSCEP_ACon").mask("Mm/YYYY");    
    //    cargaDataAutoComp(listaProvincias, "#txtIdProvinciaCEP_ACon", "#txtDescProvinciaCEP_ACon", "#txtIdDistritoCEP_ACon", function(idProvincia){
    //        obtenerDistritosUsuario(idProvincia, "#txtIdDistritoCEP_ACon", "#txtDescDistritoCEP_ACon", "#txtIdSectorCEP_ACon",
    //            function(idDistrito){
    //                obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorCEP_ACon", "#txtDescSectorCEP_ACon", "#txtIdZonaCEP_ACon",null,true);
    //                obtenerZonas(idProvincia, idDistrito, "#txtIdZonaCEP_ACon","#txtDescTZonaCEP_ACon", "#txtDescZonaCEP_ACon", "#txtIdViaCEP_ACon");
    //                obtenerVias(idProvincia, idDistrito, "#txtIdViaCEP_ACon","#txtDescTViaCEP_ACon", "#txtDescViaCEP_ACon", "#txtIdCategoriaCEP_ACon");            
    //            });
    //    });    
    cargaDataAutoCompConFuncionCEP_ACon(listaProvincias,usuarioProvincia,usuarioDistrito);
    saltoSiguiente("#txtPeriodoCEP_ACon", "#txtIdProvinciaCEP_ACon","","",function(){
        /*var dataAutoSeleccionaProvinciaDistrito = {
            listaProvincias : listaProvincias,
            usuarioProvincia:usuarioProvincia,
            usuarioDistrito: usuarioDistrito,
            idCompProvincia : "#txtIdProvinciaCEP_ACon",
            descCompProvincia : "#txtDescProvinciaCEP_ACon",
            idCompDistrito : "#txtIdDistritoCEP_ACon",
            descCompDistrito : "#txtDescDistritoCEP_ACon",
            idCompSiguiente : "#txtIdSectorCEP_ACon",
            funcionDistrito : funcionDistritoAutoCompAcon_CEP
        }
        autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);*/
        if($("#txtIdProvinciaCEP_ACon").attr("disabled"))$('#txtIdSectorCEP_ACon').focus();
    });
    
    cargaDataAutoComp(listaCategorias, "#txtIdCategoriaCEP_ACon", "#txtDescCategoriaCEP_ACon", "#txtIdGrupoCEP_ACon", null, null, null, function(){
        obtenerCategorias("#txtIdCategoriaCEP_ACon", "#txtDescCategoriaCEP_ACon", "#txtIdGrupoCEP_ACon", null, true);
    });    
    cargaDataAutoComp(listaTipoAnalisis, "#txtIdProbSubCEP_ACon", "#txtDescProbSubCEP_ACon", "#txtVolPromCEP_ACon",null, null, "2001");     
    
    
    $("#formACCECP").submit(function(){
        if(verificarEntradasCEP_ACon()==true) return true;
        return false;
    });
    $("#btnConsultarCEP_ACon").click(function(){
        $("#divListCEP_ACon").html("");
        $("#divListCEP_ACon").append("<table id='listCEP_ACon' align='center'></table>");
        $("#divListCEP_ACon").append("<div id='plistCEP_ACon'  align='center'></div>");
        $("#divListCEP_ACon").append("<button id='btnAnalizarCEP_ACon' name='btnAnalizarCEP_ACon'>Analizar</button> ");
        $("#btnAnalizarCEP_ACon").button();
        estilizaBoton("#btnAnalizarCEP_ACon", BTN.GENERAR);
        $("#btnAnalizarCEP_ACon").hide();
        $("#btnAnalizarCEP_ACon").click(function(){
            prepararGrafico();
        });
        if(verificarEntradasCEP_ACon()) {
            consultarCEP_ACon();
        }
    }
    );
        
    $("#dialog:ui-dialog" ).dialog( "destroy" );
    $("#dialog-charACCEC" ).dialog({
        autoOpen: false,
        height: 500,
        width: 800,
        modal: true,
        buttons: {
            Cancel: function() {
                $( this ).dialog( "close" );
            }
        },
        close: function() {
            $("#dialog-charACCEC").html("");
        }
    });
    
    cargarGrupoCEP_Cat(listaGrupos);
}
function funcionDistritoAutoCompAcon_CEP(idProvincia){
    return function(idDistrito){
        obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorCEP_ACon", "#txtDescSectorCEP_ACon", "#txtIdZonaCEP_ACon",null,true);
        obtenerZonas(idProvincia, idDistrito, "#txtIdZonaCEP_ACon","#txtDescTZonaCEP_ACon", "#txtDescZonaCEP_ACon", "#txtIdViaCEP_ACon");
        obtenerVias(idProvincia, idDistrito, "#txtIdViaCEP_ACon","#txtDescTViaCEP_ACon", "#txtDescViaCEP_ACon", "#txtIdCategoriaCEP_ACon");            
    }
}

function cargarGrupoCEP_Cat(listaGrupos){
    var miListaGrupoAutoComp = [];
    for(var i in listaGrupos){
        var miGrupoAutoComp = {};
        miGrupoAutoComp.id=listaGrupos[i].numGrupo;
        miGrupoAutoComp.descripcion=listaGrupos[i].descripcion;
        miListaGrupoAutoComp.push(miGrupoAutoComp);
    }
    cargaDataAutoComp(miListaGrupoAutoComp, "#txtIdGrupoCEP_ACon", "#txtDescGrupoCEP_ACon", "#txtIdProbSubCEP_ACon",null, 1, null, function(){
        obtenerGrupos( "#txtIdGrupoCEP_ACon", "#txtDescGrupoCEP_ACon", "#txtIdProbSubCEP_ACon", false);
    });
}

function after_ready_acon_consultarEstadisticasPeriodo(fechaActual){
    $("#txtFecInsCEP_ACon").datepicker({
        changeMonth: true, 
        changeYear:true, 
        firstDay: 1, 
        maxDate:fechaActual
    });    
    $("#txtPeriodoCEP_ACon").focus();
}
function cargaDataAutoCompConFuncionCEP_ACon(listaProvincias, usuarioProvincia,usuarioDistrito){    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,   
        idCompProvincia : "#txtIdProvinciaCEP_ACon",
        descCompProvincia : "#txtDescProvinciaCEP_ACon",
        idCompDistrito : "#txtIdDistritoCEP_ACon",
        descCompDistrito : "#txtDescDistritoCEP_ACon",            
        idCompSiguiente : "#txtIdSectorCEP_ACon",
//        funcionDistrito : functionDataAutoCompDistritoCEP_ACon(usuarioProvincia)
        funcionDistrito : funcionDistritoAutoCompAcon_CEP
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}

function functionDataAutoCompDistritoCEP_ACon(idProvincia){
    return  function(idDistrito){        
        obtenerGrupos(idProvincia, idDistrito, "#txtIdGrupoCEP_ACon",  "#txtDescGrupoCEP_ACon", "#txtIdProbSubCEP_ACon",null,true);
        obtenerVias(idProvincia, idDistrito, "#txtIdViaCEP_ACon","#txtDescTViaCEP_ACon", "#txtDescViaCEP_ACon", "#txtIdCategoriaCEP_ACon");
        obtenerZonas(idProvincia, idDistrito, "#txtIdZonaCEP_ACon","#txtDescTZonaCEP_ACon", "#txtDescZonaCEP_ACon", "#txtIdViaCEP_ACon");
        obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorCEP_ACon", "#txtDescSectorCEP_ACon", "#txtIdZonaCEP_ACon",null,true);
    }
} 
