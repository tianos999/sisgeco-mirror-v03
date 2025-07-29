var listaRF_Cat;
var flagTemp=false;
var croquis_vacio;
var FACTOR_CAMA_APOYO; //0.1
var FACTOR_ELIM_DESMONTE; //0.2
var excavacion_refine;
var cama_apoyo;
var eliminacion_desmonte;

function inicializar_cat_registrarFactibilidad(){
    $("#rowEstablecimientoRF_Cat").hide();
    $("#btnBuscarRF_Cat").button();
    estilizaBoton("#btnBuscarRF_Cat", BTN.BUSCAR);
    $("#btnAgregarMat_RF_Cat").button();
    estilizaBoton("#btnAgregarMat_RF_Cat", BTN.AGREGAR);
    $("#btnAgregarUnidUsuRF_Cat").button();
    estilizaBoton("#btnAgregarUnidUsuRF_Cat", BTN.AGREGAR);
    $("#btnGuardarFactibilidadRF_Cat").button();
    estilizaBoton("#btnGuardarFactibilidadRF_Cat", BTN.GUARDAR);
    $("#btnNuevaFactibilidadRF_Cat").button();
    estilizaBoton("#btnNuevaFactibilidadRF_Cat", BTN.NUEVO);
    $("#btnAtenderSolicitudRF_Cat").button();
    estilizaBoton("#btnAtenderSolicitudRF_Cat", BTN.ATENDER_ENVIAR );
    $("#btnImprimirRF_Cat").button();
    estilizaBoton("#btnImprimirRF_Cat", BTN.IMPRIMIR);
    //$("#btn_confirmar_croquis").button(); //Para generar el croquis
    //estilizaBoton("#btn_confirmar_croquis", BTN.ACEPTAR);
    
    //saltoSiguiente("#txtDurTemUniUsoR_Cat", "#txtdescUsoRF_Cat");
    saltoSiguiente("#txtlongredDesagueRF_Cat", "#txtprofundidadDesagueRF_Cat",'num',2,function(){
        verificarLongitudConexionRF_Cat("#txtlongredDesagueRF_Cat");
    });
    //    saltoSiguiente("#txtlongDesaSolicRF_Cat", "#txtprofundidadDesagueRF_Cat",'num',2,function(){
    //        verificarLongitudesConexionRedRF_Cat("#txtlongredDesagueRF_Cat","#txtlongDesaSolicRF_Cat");
    //    });
    saltoSiguiente("#txtprofundidadDesagueRF_Cat", "#txtcontinuidadRF_Cat",'num',2);
    
    saltoSiguiente("#txtcontinuidadRF_Cat", "#txtpresionRF_Cat",'num',null, function(){
        var continuidad =parseInt( $("#txtcontinuidadRF_Cat").val());
        if(continuidad<=0 || continuidad>24 ){
            $("#mensaRF_Cat").html("<span class='lbFracaso'>NUM. DE HORAS DE LA CONTINUIDAD DE SERVICIO ES INVALIDO</span>");
            $("#txtcontinuidadRF_Cat").val("");
            gotoHead();
            return;
        }
    });
    saltoSiguiente("#txtpresionRF_Cat", "#txtrazonnegAguaRF_Cat",'num',2 , function(){
        if($("#txtrazonnegAguaRF_Cat").attr("disabled")) $("#txtobserRF_Cat").focus();
    });
    saltoSiguiente("#txtrazonnegAguaRF_Cat", "#txtobserRF_Cat");
    saltoSiguiente("#txtobserRF_Cat", "#btnGuardarFactibilidadRF_Cat");
    //saltoSiguiente("#btnGuardarFactibilidadRF_Cat", "#btnNuevaFactibilidadRF_Cat");
    //saltoSiguiente("#btnNuevaFactibilidadRF_Cat", "#txtUnidUsoRF_Cat");
    saltoSiguiente("#txtCantidadRF_Cat", "#btnAgregarMat_RF_Cat",'num');
    saltoSiguiente("#txtdescUsoRF_Cat", "#txtciiuRF_Cat");
    saltoSiguiente("#txtciiuRF_Cat", "#btnAgregarUnidUsuRF_Cat");
    saltoSiguiente("#txtlongredAguaRF_Cat", "#txtprofundidadAguaRF_Cat",'num',2,function(){
        verificarLongitudConexionRF_Cat("#txtlongredAguaRF_Cat");
    });
    //    saltoSiguiente("#txtlongAguaSolicRF_Cat", "#txtprofundidadAguaRF_Cat",'num',2,function(){
    //        verificarLongitudesConexionRedRF_Cat("#txtlongredAguaRF_Cat","#txtlongAguaSolicRF_Cat");
    //    });
    saltoSiguiente("#txtNumSolicitudRF_Cat", "#btnBuscarRF_Cat",'num');
    
    saltoSiguiente("#txtprofundidadAguaRF_Cat", "#chkResFactibilidadDesague", 'num', 2, function(){
        if($("#chkResFactibilidadDesague").is(":visible")){ 
            if($("#chkResFactibilidadDesague").attr("disabled")) $("#txtIdDiametroCodesaRF_Cat").focus();
        }
        else{
            $("#txtcontinuidadRF_Cat").focus();
        }
    });
    saltoSiguiente("#chkResFactibilidadDesague", "#txtIdEstadoConexCodesaRF_Cat", null,null, function(){
        if($("#txtIdEstadoConexCodesaRF_Cat").attr("disabled")) $("#txtIdDiametroCodesaRF_Cat").focus();
    });
    saltoSiguiente("#chkResFactibilidadAgua", "#txtIdEstadoConexCoaguaRF_Cat", null,null, function(){
        if($("#txtIdEstadoConexCoaguaRF_Cat").attr("disabled")) $("#txtIdDiametroCoaguaRF_Cat").focus();
    });
    
    buscaEscogeDocumento({
        input:"#txtNumSolicitudRF_Cat",
        btn:"#btnBuscarRF_Cat",
        tipo:TIPO_DOC_BED.SOLICITUD
    });
    //habilitar desabilitar componentes
    /*
    $(".amplitud_RF").hide(); 
    adco(".amplitud_RF",false);
    adco("#chkAmpliacionInfraestructura_RF_Cat",false);*/
    //
    ejecutarAccionChangeComponente("#chkResFactibilidadAgua", function(){
        if( $("#chkResFactibilidadAgua").is(':checked')){
            $(".txtDatosTecnicosAguaRF_Cat").show();
            ejecutarCheckFactRF_Cat(true, null);
        }
        else {
            $("#mensajeConfirmacionRF_Cat").html("<span class='textUpper tdCent'><b>&iquest;Est&aacute; seguro de establecer Factibilidad Negativa al Agua?</b></span>");
            $("#dialog-ConfirmaEliminarMaterialRF_Cat" ).dialog( "option", "buttons", {
                Aceptar: function() {
                    //                    limpiarComponentesFactAguaRF_Cat(true);
                    //                    limpiarComponentesAgua_RF_Cat(true);
                    //   mdch("#chkAmplitudAgua_RF_Cat",false);
                    //   $("#txtMetrosTendidoTuberiaAgua").val("");
                    //   adco(".amplitud_agua_RF",false);
//                    iniciarComponentesParaAmplitudRed();
                    ejecutarCheckFactRF_Cat(false, null);
                    $(this).dialog("close");
                },
                Cancelar: function(){
                    $("#chkResFactibilidadAgua").attr("checked",true);
                    ejecutarCheckAguaRF_Cat(true);
                    $(this).dialog("close");
                }
            } );
            $("#dialog-ConfirmaEliminarMaterialRF_Cat").dialog("open");
        }
    });
    ejecutarAccionChangeComponente("#chkResFactibilidadDesague", function(){
        if( $("#chkResFactibilidadDesague").is(':checked')) {
            $(".txtDatosTecnicosDesagueRF_Cat").show();
//            iniciarComponentesParaAmplitudRed();
            ejecutarCheckFactRF_Cat(null, true);
        }
        else {
            $("#mensajeConfirmacionRF_Cat").html("<span class='textUpper tdCent'><b>&iquest;Est&aacute; seguro de establecer factibilidad Negativa al desag&uuml;e?</b></span>");
            $("#dialog-ConfirmaEliminarMaterialRF_Cat" ).dialog( "option", "buttons", {
                Aceptar: function() {
                    //                    limpiarComponentesFactDesagueRF_Cat(true);
                    //                    limpiarComponentesDesague_RF_Cat(true);
//                    mdch("#chkAmplitudDesague_RF_Cat",false);
//                    $("#txtMetrosTendidoTuberiaDesague").val("");
//                    adco(".amplitud_desague_RF",false);
                    ejecutarCheckFactRF_Cat(null,false);
                    $(this).dialog("close");
                },
                Cancelar: function(){
                    $("#chkResFactibilidadDesague").attr("checked",true);
                    ejecutaCheckDesagueRF_Cat(true);
                    $(this).dialog("close");
                }
            } );
            $("#dialog-ConfirmaEliminarMaterialRF_Cat").dialog("open");
        }
    });
    
    ejecutarAccionChangeComponente("#chkNoSolicitadoAguaRF_Cat", function(){
        var val= $("#chkNoSolicitadoAguaRF_Cat").is(":checked");
        iniciarSolicitadoRF_Cat(val);
        ejecutarCheckAguaRF_Cat(val);
    });
    
    ejecutarAccionChangeComponente("#chkNoSolicitadoDesagueRF_Cat", function(){
        var val= $("#chkNoSolicitadoDesagueRF_Cat").is(":checked");
        iniciarSolicitadoRF_Cat(val);
        ejecutaCheckDesagueRF_Cat(val);
    });

    $("#btnBuscarRF_Cat").click(function (){
        isNotVacio($("#txtNumSolicitudRF_Cat").val())?buscarSolicitudRF_Cat():  $("#txtNumSolicitudRF_Cat").focus();
    });
    
    $("#btnAtenderSolicitudRF_Cat").click(function(){
        atenderSolicitudRF_Cat();
    });
    
    $("#btnImprimirRF_Cat").click(function(){
        imprimirFactibilidadRF_Cat();
    });
    
    $("#btnAgregarMat_RF_Cat").click(function (){
        agregarMaterialRF_Cat();
    });
    
    $("#btnAgregarUnidUsuRF_Cat").click(function (){
        agregarUnidUsoRF_Cat();
    });
    $("#chkResFactibilidadAgua").change(function(){
        // iniciarComponentesParaAmplitudRed();
//        if(($("#chkResFactibilidadAgua").is(":checked"))==false && ($("#chkResFactibilidadDesague").is(":checked"))==false){
//            iniciarComponentesParaAmplitudRed();
//        } 

        if($("#chkResFactibilidadAgua").is(":checked") || $("#chkResFactibilidadDesague").is(":checked"))adco("#chkAmpliacionInfraestructura_RF_Cat",true);
       // else adco("#chkAmpliacionInfraestructura_RF_Cat",false);
    });
    
    $("#chkResFactibilidadDesague").change(function(){
        // iniciarComponentesParaAmplitudRed();
         if($("#chkResFactibilidadAgua").is(":checked") || $("#chkResFactibilidadDesague").is(":checked"))adco("#chkAmpliacionInfraestructura_RF_Cat",true);
      //   else adco("#chkAmpliacionInfraestructura_RF_Cat",false);
    });/*
    $("#chkAmplitudAgua_RF_Cat").change(function(){
        //bloquear materiales si esta habilitado agua y desague
//        if(($("#chkAmplitudAgua_RF_Cat").is(":checked")) && ($("#chkAmplitudDesague_RF_Cat").is(":checked"))){
//               $("#tabs_Reg_Fact_Cat").tabs({
//                            disabled:[1,4]  
//               });
//        }  
//        
//        $("#txtMetrosTendidoTuberiaAgua").val("");
//        ($("#chkAmplitudAgua_RF_Cat").is(":checked"))?adco("#txtMetrosTendidoTuberiaAgua",true):adco("#txtMetrosTendidoTuberiaAgua",false);
//        
//        if($("#chkAmplitudAgua_RF_Cat").is(":checked")){
//                    if(($("#chkResFactibilidadDesague").is(":checked"))==false){
//                        $("#tabs_Reg_Fact_Cat").tabs({
//                            disabled:[1,4]  
//    });
//                       // $("#tabs_Materiales_Cat").tabs('select');
//                         $("#tabs_Materiales_Cat").tabs({
//                            disabled: [0]
//                      });
//                      console.log('en fi');
//                    }
//                    adco(".txtDatosTecnicosAguaRF_Cat",false);
//        }else{
//            $("#tabs_Reg_Fact_Cat").tabs({
//                            disabled:[]  
//                    });
//                       // $("#tabs_Materiales_Cat").tabs('select');
//            $("#tabs_Materiales_Cat").tabs({
//                            disabled: [0]
//             });
//        } 
    
    });*/
    /*
    $("#chkAmplitudDesague_RF_Cat").change(function(){
         $("#txtMetrosTendidoTuberiaDesague").val("");
        ($("#chkAmplitudDesague_RF_Cat").is(":checked"))?adco("#txtMetrosTendidoTuberiaDesague",true):adco("#txtMetrosTendidoTuberiaDesague",false);
        //bloquear campo desague    
    });*/
    /*
    $("#chkAmpliacionInfraestructura_RF_Cat").change(function(){
        $("#txtMetrosTendidoTuberiaDesague").val("");
        $("#txtMetrosTendidoTuberiaAgua").val("");
        ($("#chkAmpliacionInfraestructura_RF_Cat").is(":checked"))?$(".amplitud_RF").show():$(".amplitud_RF").hide();
        if($("#chkAmpliacionInfraestructura_RF_Cat").is(":checked")){
             if( $("#chkResFactibilidadAgua").is(":checked")){
            adco("#chkAmplitudAgua_RF_Cat",true);
            }else if( ($("#chkResFactibilidadAgua").is(":checked"))==false){
                 adco("#chkAmplitudAgua_RF_Cat",false);
            }
            if($("#chkResFactibilidadDesague").is(":checked")){
                adco("#chkAmplitudDesague_RF_Cat",true);
            }else if(($("#chkResFactibilidadDesague").is(":checked"))==false){
                 adco("#chkAmplitudDesague_RF_Cat",false);
            }
        }else{
            mdch("#chkAmplitudAgua_RF_Cat",false);
            mdch("#chkAmplitudDesague_RF_Cat",false);
        }
    });*/
    
    $("#btnGuardarFactibilidadRF_Cat").click(function(){
        verificarDatosFactibilidadRF_Cat();
    });
    $("#btnNuevaFactibilidadRF_Cat").click(function(){
        $("#dialog-ConfirmaNuevaFactibilidadRF_Cat").dialog("open");
    });

    $("#chkUnidUsoTemRF_Cat").change(function(){
        activaUnidadUsoTemporalRF();
    });
    
    $("#chkServTemp_RF_Cat").change(function(){
        if($("#chkServTemp_RF_Cat").is(":checked")){
            $("#txtServTempDesc_RF_Cat").attr("disabled",false);
        }else{
            $("#txtServTempDesc_RF_Cat").attr("disabled",true);
        }
    });
    /*
    $("#chkSupervisionObras_RF_Cat").change(function(){
        if(valch("#chkSupervisionObras_RF_Cat")){
             adco("#txtNumHorasSupervisionObrasRF_Cat",true);
        }else{
             adco("#txtNumHorasSupervisionObrasRF_Cat",false);
             $("#txtNumHorasSupervisionObrasRF_Cat").val("");
        }
    });*/
    /*
    $("#chkRevisionProyecto_RF_Cat").change(function(){
        if(valch("#chkRevisionProyecto_RF_Cat")){
             adco("#txtNumHorasRevisionProyectoRF_Cat",true);
        }else{
             adco("#txtNumHorasRevisionProyectoRF_Cat",false);
             $("#txtNumHorasRevisionProyectoRF_Cat").val("");
        }
    });
    */
    
    saltoSiguiente("#chkUnidUsoTemRF_Cat","#txtdescUsoRF_Cat");
    checkChangeAutoExcluyentes("#chkHabitado_RF_Cat","#chkDeshabitado_RF_Cat");
    checkChangeAutoExcluyentes("#chkDomestico_RF_Cat","#chkNoDomestico_RF_Cat");
    checkChangeAutoExcluyentes("#chkDomesticoCasEsp_RF_Cat","#chkNoDomesticoCasEsp_RF_Cat");
    checkChangeAutoExcluyentes("#chkPtoMuestreoExt_RF_Cat","#chkPtoMuestreoInt_RF_Cat");
    
    $("#rbtSiTraPunMuestreoRF_Cat").click(function(){
        if($("#rbtSiTraPunMuestreoRF_Cat").is(":checked")){
            $("#div_tienePtoMuestreo").show();
        }
        
    });
    
    $("#rbtNoTraPunMuestreoRF_Cat").click(function(){
        if($("#rbtNoTraPunMuestreoRF_Cat").is(":checked")){
            $("#div_tienePtoMuestreo").hide();
        }
        
    });
    
    $("#chkMaterialesAguaRegFac_cat").click(function(){
        habilitarComponentesMatAguaRF_Cat(valch(this));
    });
    
    $("#chkMaterialesDesagueRegFac_cat").click(function(){
        habilitarComponentesMatDesagueRF_Cat(valch(this));
    });
}/*
function iniciarComponentesParaAmplitudRed(){
    adco(".amplitud_RF",false);
    $(".amplitud_RF").hide();
    $("#txtMetrosTendidoTuberiaAgua").val("");
    $("#txtMetrosTendidoTuberiaDesague").val("");
    mdch("#chkAmplitudAgua_RF_Cat",false);
    mdch("#chkAmplitudDesague_RF_Cat",false);
    mdch("#chkAmpliacionInfraestructura_RF_Cat",false);
   // if($("#chkResFactibilidadAgua").is(":checked"))
}*/
function asignarEventosCajasTipoTerreno(){
    $(".tipoTerreno").each(function(){
        $(this).blur(function(){
            var nameComponent=$(this).attr('name');
            if(!hayCamposVaciosParaEseTipoTerreno(nameComponent)){
                if(nameComponent.indexOf('Agua')!=-1){
                    $("#txtExcavacionAguaRF_Cat").val(obtenerProductoMovimientoTierras(nameComponent,'EXCAVACION'));
                    $("#txtCamaApoyoAguaRF_Cat").val(obtenerProductoMovimientoTierras(nameComponent,'CAMA'));
//                    $("#txtEliDesmonteAguaRF_Cat").val(obtenerProductoMovimientoTierras(nameComponent,'ELIMINACION'));
                    
                }else{
                    if(nameComponent.indexOf('Desague')!=-1){
                        $("#txtExcavacionDesagueRF_Cat").val(obtenerProductoMovimientoTierras(nameComponent,'EXCAVACION'));
                        $("#txtCamaApoyoDesagueRF_Cat").val(obtenerProductoMovimientoTierras(nameComponent,'CAMA'));
//                        $("#txtEliDesmonteDesagueRF_Cat").val(obtenerProductoMovimientoTierras(nameComponent,'ELIMINACION'));
                    }
                }
            }
        });
    });
    
}
function hayCamposVaciosParaEseTipoTerreno(cajasTipoTerreno){
    var elem=document.getElementsByName(cajasTipoTerreno);
    for(i=0;i<elem.length; i++){
        if(elem.item(i).value.length==0){
            return true;
        }
    }
    return false;
}

function obtenerProductoMovimientoTierras(cajasTipoTerreno,tipoMovimientoTierras){
    var elem=document.getElementsByName(cajasTipoTerreno)
    var producto=1;
                
        if(tipoMovimientoTierras=='EXCAVACION'){
            for(i=0;i<elem.length; i++){
                producto=producto*elem.item(i).value;
            }
        }
        if(tipoMovimientoTierras=='CAMA'){
            for(i=0;i<elem.length; i++){
                var item=elem.item(i);
                if((item.id).indexOf('Lar')!=-1||(item.id).indexOf('Anc')!=-1)
                    producto=producto*item.value;
            }
            producto=producto*FACTOR_CAMA_APOYO;//0.1
        }
        if(tipoMovimientoTierras=='ELIMINACION'){
            for(i=0;i<elem.length; i++){
                producto=producto*elem.item(i).value;
            }
            producto=producto*FACTOR_ELIM_DESMONTE;//0.2
        }
        return producto.toFixed(2);
}

function activaUnidadUsoTemporalRF(){
    if($("#chkUnidUsoTemRF_Cat").is(":checked")){
        //$("#lblUniUsoRF_cat").show();
        $("#txtDurTemUniUsoR_Cat").attr('disabled',false);
        saltoSiguiente("#chkUnidUsoTemRF_Cat","#txtDurTemUniUsoR_Cat");
        saltoSiguiente("#txtDurTemUniUsoR_Cat","#txtdescUsoRF_Cat",'num');
        $("#txtDurTemUniUsoR_Cat").focus();
        
    }else{
        //$("#lblUniUsoRF_cat").hide();
        $("#txtDurTemUniUsoR_Cat").attr('disabled',true);
        saltoSiguiente("#chkUnidUsoTemRF_Cat","#txtdescUsoRF_Cat");
        $("#txtdescUsoRF_Cat").focus();
    }
}

function after_ready_cat_registrarFactibilidad(lista){
    this.listaRF_Cat=lista;
    mdch("#chkFactibilidadGis_RF_Cat", false);
    $('#tabs_Reg_Fact_Cat').crearTabs();
    crearVentanasRF_Cat();
    iniciarFactibilidadRF_Cat();
    carga_tabla_MaterialesRF_Cat();
    carga_tabla_UnidUsoRF_Cat();
    cargaEstadoConexionRF_Cat("#txtIdEstadoConexCoaguaRF_Cat", "#txtDescEstadoConexCoaguaRF_Cat", "#txtIdDiametroCoaguaRF_Cat",function(valor){
        limpiarComponentesFactAguaRF_Cat(valor);
    });
    cargaEstadoConexionRF_Cat("#txtIdEstadoConexCodesaRF_Cat", "#txtDescEstadoConexCodesaRF_Cat", "#txtIdDiametroCodesaRF_Cat",function(valor){
        limpiarComponentesFactDesagueRF_Cat(valor);
    });
    
    cargaDataAutoComp(listaRF_Cat.listaDiametroConagua , "#txtIdDiametroCoaguaRF_Cat", "#txtDescDiametroCoaguaRF_Cat", "#txtIdDiametroRedConaguaRF_Cat",function(idDiametro){
        asignarDiametroConexionAguaRF_Cat(idDiametro);
    },null,"3015");
    cargaDataAutoComp(listaRF_Cat.listaDiametroRedConagua , "#txtIdDiametroRedConaguaRF_Cat", "#txtDescDiametroResConaguaRF_Cat", "#txtIdOrigenConexionCoaguaRF_Cat",null,null,"3029");
    cargaDataAutoComp(listaRF_Cat.listaDiametroCondesa , "#txtIdDiametroCodesaRF_Cat", "#txtDescDiametroCodesaRF_Cat", "#txtIdDiametroRedCondesaRF_Cat",function(idDiametro){
        asignarDiametroConexionDesagueRF_Cat(idDiametro);
    },null,"3013");
    cargaDataAutoComp(listaRF_Cat.listaDiametroRedCondesa , "#txtIdDiametroRedCondesaRF_Cat", "#txtDescDiametroRedCondesaRF_Cat", "#txtIdTipoTerrenoCodesaRF_Cat",null,null,"3030");
    cargaDataAutoComp(listaRF_Cat.listaTipoMaterial , "#txttipo_materialRF_Cat", "#txttipo_materialRF_Cat2","#txtDiametroRF_Cat",null, null, "3035");
    cargaDataAutoComp(listaRF_Cat.listaTipoTerreno , "#txtIdTipoTerrenoCoaguaRF_Cat", "#txtDescTipoTerrenoCoaguaRF_Cat", "#txtlongredAguaRF_Cat",function(idTipoTerreno){
        //habilitarAguaTipoTerrenoRF_Cat(idTipoTerreno);
        habilitarAguaTipoTerreno(idTipoTerreno, ".txtDatosTecnicosAguaTipoTerrenoNormal", ".txtDatosTecnicosAguaTipoTerrenoRocoso", ".txtDatosTecnicosAguaTipoTerrenoSemiRocoso", ".txtAguaMovimientoTierraRF_Cat");
    }, null, "3036");
    cargaDataAutoComp(listaRF_Cat.listaTipoTerreno , "#txtIdTipoTerrenoCodesaRF_Cat", "#txtDescTipoTerrenoCodesaRF_Cat", "#txtIdOrigenConexionCodesaRF_Cat",function(idTipoTerreno){
        //habilitarDesagueTipoTerrenoRF_Cat(idTipoTerreno);
        habilitarDesagueTipoTerreno(idTipoTerreno, ".txtDatosTecnicosDesagueTipoTerrenoNormal", ".txtDatosTecnicosDesagueTipoTerrenoRocoso", ".txtDatosTecnicosDesagueTipoTerrenoSemiRocoso", ".txtDesagueMovimientoTierraRF_Cat");
    }, null, "3036");
    cargaDataAutoComp(listaRF_Cat.listaTipoDesagueDatComp , "#txtIdTipoDesagueCodesaRF_Cat", "#txtDescTipoDesagueCodesaRF_Cat", "#txtlongredDesagueRF_Cat",null, null, "3031");
    cargaDataAutoComp(listaRF_Cat.listaCIIUFact , "#txtciiuRF_Cat", "#txtciiuRF_Cat2", "#btnAgregarUnidUsuRF_Cat",null,3, null, function(){
        obtenerCIUU("#txtciiuRF_Cat", "#txtciiuRF_Cat2", "#btnAgregarUnidUsuRF_Cat");
    },null);
    cargaDataAutoCompConTipo(listaRF_Cat.listaMateriales , "#txtIdMaterialRF_Cat", "#txtDescMaterialRF_Cat", "#txtTipoMaterialRF_Cat","#txttipo_materialRF_Cat");
    cargaDataAutoComp(listaRF_Cat.listaCategorias , "#txtUnidUsoRF_Cat", "#txtUnidUsoRF_Cat2", "#chkUnidUsoTemRF_Cat",null,null

//     , function (idCategoria){
//        var lblCiiu ="CIIU"; 
//        if(idCategoria == "3" ||idCategoria == "4" || idCategoria == "5"|| idCategoria == "6") {
//            lblCiiu = "(*) "+lblCiiu ;
//        }
//        $("#lblCiiuRF_Cat ").text(lblCiiu );
//    }
    ,null,function(){
            obtenerCategorias("#txtUnidUsoRF_Cat", "#txtUnidUsoRF_Cat2", "#chkUnidUsoTemRF_Cat", null, false);
    });
    cargaDataAutoComp(listaRF_Cat.listaCIIUFact , "#txtIdCiiuCasEspRF_Cat", "#txtDesCiiuCasEspRF_Cat", "#rbtSiTraPunMuestreoRF_Cat",null,3, null, function(){
        obtenerCIUU("#txtIdCiiuCasEspRF_Cat", "#txtDesCiiuCasEspRF_Cat", "#rbtSiTraPunMuestreoRF_Cat");
    });
   
    
    $("#txtciiuRF_Cat2").addClass("txtciiuRF_Cat2A");
    //    $("#tabs-2_RF_Cat").hid   e();
    
    //TAB DATOS TECNICOS 
    crearTablaTipoPavimento("#tablaTipoPavimentoRF_Cat"); // metodo generalizado en funcionesSisgeco.js
    crearTablaTipoTerreno("#tablaTipoTerrenoRF_Cat"); // metodo generalizado en funcionesSisgeco.js
    crearTablaMovimientoTierras("#tablaMovimientoTierrasRF_Cat"); // metodo generalizado en funcionesSisgeco.js
    $(".classLongitudConexEncontrada").hide();
    
    //TAB MATERIALES DE CONEXION
    $('#tabs_Materiales_Cat').crearTabs();
    $("#tabs_Materiales_Cat").tabs('select',0);
    asignaIdMaterialesRF_Cat();
    crearTablaMateriales_Cat("#tablaMatAguaRegFac_Cat");
    crearTablaMateriales_Cat("#tablaMatDesagueRegFac_Cat");    
    cargaTipoMaterialesConexionAguaRF_Cat(listaRF_Cat.listaTipoMaterial);
    cargaTipoMaterialesConexionDesagueRF_Cat(listaRF_Cat.listaTipoMaterial);
    cargaDiametroMaterialesConexionAguaRF_Cat(listaRF_Cat.listaDiametroConagua);
    cargaDiametroMaterialesConexionDesagueRF_Cat(listaRF_Cat.listaDiametroCondesa);
    $(".hiddenMaterialesOcultar_RF_Cat").hide();
    $("#txtNumSolicitudRF_Cat").focus();
    $(".cls_casEsp_RF_Cat").attr("disabled", false);
    asignarEventosCajasTipoTerreno();
    asignarEventosCajasDatosTecnicosFR_Cat();
}
function asignarDiametroConexionAguaRF_Cat(idDiametro){
    asignarValorAC("#txtDiaTuberiaAgua_RF_Cat", "#txtDescDiaTuberiaAgua_RF_Cat", idDiametro);
    asignarValorAC("#txtDiaAbrazAgua_RF_Cat", "#txtDescDiaAbrazAgua_RF_Cat", idDiametro);
    asignarValorAC("#txtDiaLLavCorpAgua_RF_Cat", "#txtDescDiaLLavCorpAgua_RF_Cat", idDiametro);
    asignarValorAC("#txtDiaMedidorAgua_RF_Cat", "#txtDescDiaMedidorAgua_RF_Cat", idDiametro);
    asignarValorAC("#txtDiaMarTapAgua_RF_Cat", "#txtDescDiaMarTapAgua_RF_Cat", idDiametro);
    asignarValorAC("#txtDiaCajMedAgua_RF_Cat", "#txtDescDiaCajMedAgua_RF_Cat", idDiametro);
    asignarValorAC("#txtDiaRacorAgua_RF_Cat", "#txtDescDiaRacorAgua_RF_Cat", idDiametro);
    asignarValorAC("#txtDiaUPRAgua_RF_Cat", "#txtDescDiaUPRAgua_RF_Cat", idDiametro);
    asignarValorAC("#txtDiaUniMixtasAgua_RF_Cat", "#txtDescDiaUniMixtasAgua_RF_Cat", idDiametro);
    asignarValorAC("#txtDiaLLavPasoAgua_RF_Cat", "#txtDescDiaLLavPasoAgua_RF_Cat", idDiametro);
    asignarValorAC("#txtDiaCodoAgua_RF_Cat", "#txtDescDiaCodoAgua_RF_Cat", idDiametro);
}
function asignarDiametroConexionDesagueRF_Cat(idDiametro){
    asignarValorAC("#txtDiaTuberiaDes_RF_Cat", "#txtDescDiaTuberiaDes_RF_Cat", idDiametro);
    asignarValorAC("#txtDiaCachimbaDes_RF_Cat", "#txtDescDiaCachimbaDes_RF_Cat", idDiametro);
    asignarValorAC("#txtDiaAnillosDes_RF_Cat", "#txtDescDiaAnillosDes_RF_Cat", idDiametro);
    asignarValorAC("#txtDiaMarTapDes_RF_Cat", "#txtDescDiaMarTapDes_RF_Cat", idDiametro);
    asignarValorAC("#txtDiaCajRegDes_RF_Cat", "#txtDescDiaCajRegDes_RF_Cat", idDiametro);
    asignarValorAC("#txtDiaAlambreDes_RF_Cat", "#txtDescDiaAlambreDes_RF_Cat", idDiametro);
}
//METODOS GENERALIZADOS EN funcionesSisgeco.js
//function habilitarAguaTipoTerrenoRF_Cat(idTipoTerreno){
//    $(".txtDatosTecnicosAguaTipoTerrenoNormal").hide();
//    $(".txtDatosTecnicosAguaTipoTerrenoRocoso").hide();
//    $(".txtDatosTecnicosAguaTipoTerrenoSemiRocoso").hide();
//    $(".txtAguaMovimientoTierraRF_Cat").val("");
//    switch(idTipoTerreno){
//        case TIPO_TERRENO.TERRENO_NORMAL:
//            $(".txtDatosTecnicosAguaTipoTerrenoNormal").show();
//            $(".txtDatosTecnicosAguaTipoTerrenoRocoso").val("");
//            $(".txtDatosTecnicosAguaTipoTerrenoSemiRocoso").val("");
//            break;
//        case TIPO_TERRENO.TERRENO_SEMIROCOSO:
//            $(".txtDatosTecnicosAguaTipoTerrenoSemiRocoso").show();
//            $(".txtDatosTecnicosAguaTipoTerrenoNormal").val("");
//            $(".txtDatosTecnicosAguaTipoTerrenoRocoso").val("");
//            break;
//        case TIPO_TERRENO.TERRENO_ROCOSO:
//            $(".txtDatosTecnicosAguaTipoTerrenoRocoso").show();
//            $(".txtDatosTecnicosAguaTipoTerrenoNormal").val("");
//            $(".txtDatosTecnicosAguaTipoTerrenoSemiRocoso").val("");
//            break;
//    }
//}
//function habilitarDesagueTipoTerrenoRF_Cat(idTipoTerreno){
//    $(".txtDatosTecnicosDesagueTipoTerrenoNormal").hide();
//    $(".txtDatosTecnicosDesagueTipoTerrenoRocoso").hide();
//    $(".txtDatosTecnicosDesagueTipoTerrenoSemiRocoso").hide();
//    $(".txtDesagueMovimientoTierraRF_Cat").val("");
//    switch(idTipoTerreno){
//        case TIPO_TERRENO.TERRENO_NORMAL:
//            $(".txtDatosTecnicosDesagueTipoTerrenoNormal").show();
//            $(".txtDatosTecnicosDesagueTipoTerrenoRocoso").val("");
//            $(".txtDatosTecnicosDesagueTipoTerrenoSemiRocoso").val("");
//            break;
//        case TIPO_TERRENO.TERRENO_SEMIROCOSO:
//            $(".txtDatosTecnicosDesagueTipoTerrenoSemiRocoso").show();
//            $(".txtDatosTecnicosDesagueTipoTerrenoNormal").val("");
//            $(".txtDatosTecnicosDesagueTipoTerrenoRocoso").val("");
//            break;
//        case TIPO_TERRENO.TERRENO_ROCOSO:
//            $(".txtDatosTecnicosDesagueTipoTerrenoRocoso").show();
//            $(".txtDatosTecnicosDesagueTipoTerrenoNormal").val("");
//            $(".txtDatosTecnicosDesagueTipoTerrenoSemiRocoso").val("");
//            break;
//    }
//}

function asignaIdMaterialesRF_Cat(){
    //AGUA
    $("#txtIdTuberiaAgua_RF_Cat").html(MATERIALES_CONEXION.TUBERIA);
    $("#txtIdAbrazAgua_RF_Cat").html(MATERIALES_CONEXION.ABRAZADERA);
    $("#txtIdLLavCorpAgua_RF_Cat").html(MATERIALES_CONEXION.LLAVE_CORPORATION);
    $("#txtIdMedidorAgua_RF_Cat").html(MATERIALES_CONEXION.MEDIDOR);
    $("#txtIdMarTapAgua_RF_Cat").html(MATERIALES_CONEXION.MARCO_TAPA);
    $("#txtIdCajMedAgua_RF_Cat").html(MATERIALES_CONEXION.CAJA_MEDIDOR);
    $("#txtIdRacorAgua_RF_Cat").html(MATERIALES_CONEXION.RACOR);
    $("#txtIdUPRAgua_RF_Cat").html(MATERIALES_CONEXION.UPR);
    $("#txtIdUniMixtasAgua_RF_Cat").html(MATERIALES_CONEXION.UNIONES_MIXTAS);
    $("#txtIdLLavPasoAgua_RF_Cat").html(MATERIALES_CONEXION.LLAVE_PASO);
    $("#txtIdCinTeflonAgua_RF_Cat").html(MATERIALES_CONEXION.CINTA_TEFLON);
    $("#txtIdPegamentoAgua_RF_Cat").html(MATERIALES_CONEXION.PEGAMENTO);
    $("#txtIdCodoAgua_RF_Cat").html(MATERIALES_CONEXION.CODO_90);
    $("#txtIdCementoAgua_RF_Cat").html(MATERIALES_CONEXION.CEMENTO);
    $("#txtIdArenaGruesaAgua_RF_Cat").html(MATERIALES_CONEXION.ARENA_GRUESA);
    $("#txtIdPieChanAgua_RF_Cat").html(MATERIALES_CONEXION.PIEDRA_CHANCADA);
    ////DESAGUE
    $("#txtIdTuberiaDes_RF_Cat").html(MATERIALES_CONEXION.TUBERIA);
    $("#txtIdCachimbaDes_RF_Cat").html(MATERIALES_CONEXION.CACHIMBA);
    $("#txtIdAnillosDes_RF_Cat").html(MATERIALES_CONEXION.ANILLOS);
    $("#txtIdMarTapDes_RF_Cat").html(MATERIALES_CONEXION.MARCO_TAPA);
    $("#txtIdCajRegDes_RF_Cat").html(MATERIALES_CONEXION.CAJA_REGISTRO);
    $("#txtIdPegamentoDes_RF_Cat").html(MATERIALES_CONEXION.PEGAMENTO);
    $("#txtIdAlambreDes_RF_Cat").html(MATERIALES_CONEXION.ALAMBRE);
    $("#txtIdYesoDes_RF_Cat").html(MATERIALES_CONEXION.YESO);
    $("#txtIdCementoDes_RF_Cat").html(MATERIALES_CONEXION.CEMENTO);
    $("#txtIdArenaGruesaDes_RF_Cat").html(MATERIALES_CONEXION.ARENA_GRUESA);
    $("#txtIdPiedraChancadaDes_RF_Cat").html(MATERIALES_CONEXION.PIEDRA_CHANCADA);
}
function iniciarSolicitadoRF_Cat(val){
    (val)? $(".divNoSolicitadoRF_Cat").show() :  $(".divNoSolicitadoRF_Cat").hide(); 
    $(".divNoSolicitadoRF_Cat").find(":checkbox").attr("checked",val).attr("disabled",val);
}

function ejecutarCheckFactRF_Cat(chkAgua,chkDesague){
    switch($.trim($("#hddTipoConexionRF_Cat").val())){
        case "2":{
            if(!chkAgua){
                $("#chkNoSolicitadoDesagueRF_Cat").attr("checked", false);
                $("#chkNoSolicitadoDesagueRF_Cat").change();
            }
            $("#chkNoSolicitadoDesagueRF_Cat").attr("disabled", !chkAgua);
            break;
        }
        case "3":{
            if(!chkDesague){
                $("#chkNoSolicitadoAguaRF_Cat").attr("checked", false);
                $("#chkNoSolicitadoAguaRF_Cat").change();
            }
            $("#chkNoSolicitadoAguaRF_Cat").attr("disabled", !chkDesague);
            break;
        }
    }
    if(chkAgua!==null){
        ejecutarCheckAguaRF_Cat(chkAgua);
    }
    if(chkDesague!==null){
        ejecutaCheckDesagueRF_Cat(chkDesague);
    }
}
    
function ejecutarCheckAguaRF_Cat(chkAgua){
    $("#txtIdEstadoConexCoaguaRF_Cat").attr("disabled",chkAgua);
    $("#txtDescEstadoConexCoaguaRF_Cat").attr("disabled",chkAgua);
    var lblContinuidad = "CONTINUIDAD SERVICIO";
    var lblPresionAgua = "PRESI\xd3N DE AGUA";
    if(chkAgua){
        lblContinuidad = "(*)"+lblContinuidad;
        lblPresionAgua = "(*)"+lblPresionAgua;
        cargaDataAutoComp(listaRF_Cat.listaTipoEstadoConexionFact, "#txtIdEstadoConexCoaguaRF_Cat", "#txtDescEstadoConexCoaguaRF_Cat", "#txtIdTipoTerrenoCoaguaRF_Cat", null, null, "3034");
        asignarValorAC("#txtIdEstadoConexCoaguaRF_Cat", "#txtDescEstadoConexCoaguaRF_Cat", 1);
        $("#txtIdEstadoConexCoaguaRF_Cat").attr("disabled",true);
        $("#txtDescEstadoConexCoaguaRF_Cat").attr("disabled",true);
        limpiarComponentesFactAguaRF_Cat(false);
        verificarLongitudConexionRF_Cat("#txtlongredAguaRF_Cat");
        if($("#txtIdEstadoConexCoaguaRF_Cat").attr("disabled")) $("#txtIdDiametroCoaguaRF_Cat").focus();
        $("#chkCajaMedidorTapaAgua_RF_Cat").attr("disabled",false);
        //$(".txtDatosTecnicosAguaRF_Cat").attr("disabled",false);
        $(".txtDatosTecnicosAguaRF_Cat").show();
        $("#btn_tb_tagua").removeClass("btn_tb_desactivado");
        $("#btn_tb_tagua").attr("disabled", false);
        $("#txtrazonnegAguaRF_Cat").attr("disabled", true);
        asignarOrigenConexionMasivaRF_Cat(TIPOSERVICIO.AGUA, true);
    }else{
        eliminarTodosMaterialesConexionRF_Cat("2");
        cargaEstadoConexionRF_Cat("#txtIdEstadoConexCoaguaRF_Cat", "#txtDescEstadoConexCoaguaRF_Cat", "#txtIdDiametroCoaguaRF_Cat", function(valor){
            limpiarComponentesFactAguaRF_Cat(valor);
        }); 
        $("#txtIdEstadoConexCoaguaRF_Cat").focus();
        $("#chkCajaMedidorTapaAgua_RF_Cat").attr("disabled",true);
        //$(".txtDatosTecnicosAguaRF_Cat").attr("disabled",true);
        $(".txtDatosTecnicosAguaRF_Cat").hide();
        $("#btn_tb_tagua").addClass("btn_tb_desactivado");
        $("#btn_tb_tagua").attr("disabled", true);
        $("#txtrazonnegAguaRF_Cat").attr("disabled", false);
        asignarOrigenConexionMasivaRF_Cat(TIPOSERVICIO.AGUA, false);
    }
    $("#lblContinuidadRF_Cat").text(lblContinuidad);
    $("#lblPresionAguaRF_Cat").text(lblPresionAgua);
    ejecutarCheckDobleRF_Cat();
}

function ejecutaCheckDesagueRF_Cat(chkDesague){
    $("#txtIdEstadoConexCodesaRF_Cat").attr("disabled",chkDesague);
    $("#txtDescEstadoConexCodesaRF_Cat").attr("disabled",chkDesague);
    if(chkDesague){
        cargaDataAutoComp(listaRF_Cat.listaTipoEstadoConexionFact, "#txtIdEstadoConexCodesaRF_Cat", "#txtDescEstadoConexCodesaRF_Cat", "#txtIdTipoTerrenoCodesaRF_Cat",null,null,"3034");
        asignarValorAC("#txtIdEstadoConexCodesaRF_Cat", "#txtDescEstadoConexCodesaRF_Cat", 1);
        limpiarComponentesFactDesagueRF_Cat(false);
        verificarLongitudConexionRF_Cat("#txtlongredDesagueRF_Cat");
        if($("#hddNumInscripcionRF_Cat").val() !== "0" ){
            $("#tabs_Reg_Fact_Cat").tabs({
                disabled: [2]
            });
        }
        $("#chkCajaMedidorTapaDesague_RF_Cat").attr("disabled",false);
        $(".txtDatosTecnicosDesagueRF_Cat").show();
        $("#btn_tb_tdesa").removeClass("btn_tb_desactivado");
        $("#btn_tb_tdesa").attr("disabled", false);
        $("#txtrazonnegDesagueRF_Cat").attr("disabled", true);
        asignarOrigenConexionMasivaRF_Cat(TIPOSERVICIO.DESAGUE, true);
    }else{
        eliminarTodosMaterialesConexionRF_Cat("3");
        cargaEstadoConexionRF_Cat( "#txtIdEstadoConexCodesaRF_Cat", "#txtDescEstadoConexCodesaRF_Cat", "#txtIdDiametroCodesaRF_Cat", function(valor){
            limpiarComponentesFactDesagueRF_Cat(valor);
        });
        $("#txtIdEstadoConexCodesaRF_Cat").focus();
        $("#chkCajaMedidorTapaDesague_RF_Cat").attr("disabled",true);
        $(".txtDatosTecnicosDesagueRF_Cat").hide();
        $("#btn_tb_tdesa").addClass("btn_tb_desactivado");
        $("#btn_tb_tdesa").attr("disabled", true);
        $("#txtrazonnegDesagueRF_Cat").attr("disabled", false);
        asignarOrigenConexionMasivaRF_Cat(TIPOSERVICIO.DESAGUE, false);
    }
    ejecutarCheckDobleRF_Cat();
     if($("#txtIdEstadoConexCodesaRF_Cat").attr("disabled")) {$("#txtIdDiametroCodesaRF_Cat").focus();}
}

function ejecutarCheckDobleRF_Cat(){
    var chkFactAgua=$("#chkResFactibilidadAgua").is(':checked');
    var chkFactDesague= $("#chkResFactibilidadDesague").is(':checked');
    //var lblRazonFactNeg ="RAZ\xd3N FACT. NEGATIVA AGUA";
    var ver_razon_negaAguaRF_cat=true;
    var ver_razon_negaDesaRF_cat=true;
    $("#tabs_Reg_Fact_Cat").tabs({
        disabled : [1,2,3,4,5]
    });
    $("#txtIdTipoConexionRF_Cat").autocomplete( "destroy" ); 
    //$("#lblRazonFactNegAguaRF_Cat").text(lblRazonFactNeg);
    $("#hddTipoServFactRF_Cat").val("0");
    var dataTipoServicio= [];
    var listaServicio = listaRF_Cat.listaTipoServicio;
    if(chkFactAgua){
        $("#hddTipoServFactRF_Cat").val( (chkFactDesague) ?TIPOSERVICIO.AGUA_DESAGUE : TIPOSERVICIO.AGUA);
        if($("#hddTipoFactibilidad").val()!=="0"){
            $("#tabs_Reg_Fact_Cat").tabs({
                disabled: []
            });
                
            var tipoServMaterial =getItemFromLisObjtWithID(listaServicio,"2");
            if(tipoServMaterial!== null){
                dataTipoServicio.push({
                    "id":tipoServMaterial.id, 
                    "descripcion":tipoServMaterial.descripcion
                });
            }
        }
    }
    if(chkFactDesague){
        $("#hddTipoServFactRF_Cat").val( (chkFactAgua) ?TIPOSERVICIO.AGUA_DESAGUE : TIPOSERVICIO.DESAGUE);
        if($("#hddTipoFactibilidad").val()!=="0"){
            $("#tabs_Reg_Fact_Cat").tabs({
                disabled: []
            });
            var tipoServMaterial = getItemFromLisObjtWithID(listaServicio,"3");
            if(tipoServMaterial!== null){
                dataTipoServicio.push({
                    "id":tipoServMaterial.id, 
                    "descripcion":tipoServMaterial.descripcion
                });
            }
        }
    }
    
    switch($("#hddTipoServFactRF_Cat").val()){
        case TIPOSERVICIO.AGUA_DESAGUE:{
             $("#tabs_Materiales_Cat").tabs( "select" , 0 );
             $("#tabs_Materiales_Cat").tabs({
                disabled: []
            });
            requiereMaterialesAguaRF_Cat();
            requiereMaterialesDesagueRF_Cat();
            break;
        }
        case TIPOSERVICIO.AGUA:{
            $("#tabs_Materiales_Cat").tabs( "select" , 0 );
            setTimeout(function(){$("#tabs_Materiales_Cat").tabs({
                disabled: [1]
            })},T_SMALL);
            requiereMaterialesAguaRF_Cat();
            break;
        }
        case TIPOSERVICIO.DESAGUE:{
            $("#tabs_Materiales_Cat").tabs( "select" , 1 );
            setTimeout(function(){$("#tabs_Materiales_Cat").tabs({
                disabled: [0]
            })},T_SMALL);
            requiereMaterialesDesagueRF_Cat();
            break
        }
    }
    switch($.trim($("#hddTipoConexionRF_Cat").val())){
        case "1":{
            ver_razon_negaAguaRF_cat=!chkFactAgua;
            ver_razon_negaDesaRF_cat=!chkFactDesague;
            break;
        }
        case "2":{
            ver_razon_negaAguaRF_cat=!chkFactAgua;
            ver_razon_negaDesaRF_cat=false;
            break;
        }
        case "3":{
            ver_razon_negaAguaRF_cat=false;
            ver_razon_negaDesaRF_cat=!chkFactDesague;
            break;
        }
    }
    if(!ver_razon_negaAguaRF_cat) {
        $("#txtrazonnegAguaRF_Cat").attr("disabled", true);
        $("#txtrazonnegAguaRF_Cat").val("");
    }
    else {
        //lblRazonFactNeg = "(*)"+ lblRazonFactNeg ;
        $("#txtrazonnegAguaRF_Cat").attr("disabled", false);
    }
    if(!ver_razon_negaDesaRF_cat) {
        $("#txtrazonnegDesagueRF_Cat").attr("disabled", true);
        $("#txtrazonnegDesagueRF_Cat").val("");
    }
    else{
        $("#txtrazonnegDesagueRF_Cat").attr("disabled", false);
    }
        
    cargaDataAutoComp(dataTipoServicio, "#txtIdTipoConexionRF_Cat", "#txtDescTipoConexionRF_Cat", "#txtIdMaterialRF_Cat", 
        function (idTipoServicio) {
            var listaDiametroConagua = obtenerDataAC("#txtIdDiametroCoaguaRF_Cat");
            var listaDiametroCondesa = obtenerDataAC("#txtIdDiametroCodesaRF_Cat");
            if(idTipoServicio ===2){
                cargaDiametroMaterialesRF_Cat(listaDiametroConagua);
            };
            if(idTipoServicio ===3){
                cargaDiametroMaterialesRF_Cat(listaDiametroCondesa);
            };
        });
}

function imprimirFactibilidadRF_Cat(){
    var numFac =$("#hhdNumFactRS_Cat").val();
    if(numFac.length===0){
        setMensaje("#mensaRF_Cat", "NO HAY FACTIBILIDAD POR IMPRIMIR", 2);
        return;
    }
    $("#mensaRF_Cat").html("");
    $.download('GenerarRep_Cat_Factibilidad.htm','filename=reporte&format=pdf&numFactibilidad=' + numFac,"btnImprimirRF_Cat","mensajeReporteRF_Cat", "GENERANDO FACTIBILIDAD","FACTIBILIDAD GENERADA CORRECTAMENTE","OCURRIO UN ERROR AL GENERAR LA FACTIBILIDAD");
//   $.downloadReporte("factibilidadServicios.htm",{
//        numFactibilidad:numFac,
//        duplicado:false
//    });
}
    
function atenderSolicitudRF_Cat(){
    var numsol = $("#hhdNumSolicitudRS_Cat").val();
    globalSolicitudAtender=numsol;
    if(!crearTabNuevo('accionDerivarSolicitudes','DERIVAR SOLICITUDES',AREA.COORDINACION_REDES)){
        var arr= $("a:contains('DERIVAR SOLICITUDES')");
        if(arr!==undefined && arr!==null && arr.length!==0){
            $("#txtNumBuscarSolicitud_AS").val(numsol);
            setTimeout(function(){
                $("#btnBuscarSolicitud_AS").click();
            },T_SMALL);
            $(arr[0]).click();
        }
    }
}
   
function crearVentanasRF_Cat(){
    $( "#dialog-ConfirmaGuardarRF_Cat" ).dialog({
        closeOnEscape : false,
        autoOpen: false, 
        height: 200, 
        width: 400, 
        resizable: false, 
        modal: true,
        open : function (){
            mostrarDatosResultadoFactibilidadRF_Cat();
        },
        buttons: {
            Guardar: function(){
                guardarFactibilidadRF_Cat();
                $(this).dialog("close");
            },
            Cancelar: function() {
                $(this).dialog( "close" );
            }
        }
    });
    $( "#dialog-ConfirmaEliminarMaterialRF_Cat" ).dialog({
        closeOnEscape : false,
        autoOpen: false, 
        height: 150, 
        width: 320, 
        resizable: false, 
        modal: true,
        buttons: {
            Aceptar: function(){}, 
            Cancelar: function() {}
        }
    });
    crearDialogMensajeConfirmacion( "#dialog-ConfirmaNuevaFactibilidadRF_Cat" , null, function(){
        cargaDinamicoComercial($("#txtIdFlujoRF_Cat").val(),"nuevaFactibilidad","#divRegistrarFactibilidadRF_Cat");
    }, 
    null, "&#191; DESEA RECARGAR PARA INGRESAR NUEVA FACTIBILIDAD ?");
}
        
function verificarLongitudConexionRF_Cat(txtLongConexion) {
    var idEstadoConexion = $("#txtIdEstadoConexCoaguaRF_Cat").val();
    if (idEstadoConexion === "1") {
        var diametroseleccionado = Number($("#txtIdDiametroCoaguaRF_Cat").val());
        if (diametroseleccionado == 1 || diametroseleccionado == 2 || diametroseleccionado == 3 || diametroseleccionado == 4 || diametroseleccionado == 5) {
            $("#mensaRF_Cat").html("");
        } else {
            if (parseInt($(txtLongConexion).val()) > 50) {
                $(txtLongConexion).focus();
                $("#mensaRF_Cat").html("<span class='lbFracaso'>La longitud no puede exceder los 50 mts. con diametros mayores a 2 pulg.</span>");
                //            $(txtLongConexion).focus();
                gotoHead();
                //            $(txtLongConexion).val('');
            }
            else {
                $("#mensaRF_Cat").html("");
            }
        }
    }
}
function verificarLongitudesConexionRedRF_Cat(txtLongRed, txtLongConexionEncontrada){
    //var longCon =()    
    if(parseInt($(txtLongConexionEncontrada).val())> parseInt($(txtLongRed).val())){
        $("#mensaRF_Cat").html("<span class='lbFracaso'>La longitud de conexi&oacute;n no puede ser mayor a la conexi&oacute;n de red</span>");
        $(txtLongConexionEncontrada).focus();
        gotoHead();
        return true;
    }
    else {
        $("#mensaRF_Cat").html("");
        return false;
    }
}
 
function limpiarComponentesFactAguaRF_Cat(val){
    $(".rstFactAguaRF_Cat").not(".rstEstConexARF_Cat").each(function(){
        $(this).attr("disabled", val);  
    });
    
    $(".rstFactAguaRF_Cat").not(".rstEstConexARF_Cat").each(function(){
        $(this).val("");
    });
}
   
function limpiarComponentesFactDesagueRF_Cat(val){
    $(".rstFactDesagueRF_Cat").not(".rstEstConexDRF_Cat").each(function(){
        $(this).attr("disabled", val);
    //        if(val===false){
    //            $(this).val("");
    //        }
    });
    
    $(".rstFactDesagueRF_Cat").not(".rstEstConexDRF_Cat").each(function(){
        $(this).val("");
    });
}
        
function limpiarComponentesRF_Cat(){
    $(".rstFactibilidadRF_Cat").each(function (){
        $(this).val("");
    });
    limpiarCroquis();
}
    
function retornaCompAguaRF_Cat(){
    var comp = [
    {
        id:"#txtIdDiametroCoaguaRF_Cat",
        descripcion:"DI&Aacute;METRO_AGUA"
    },
    {
        id:"#txtIdDiametroRedConaguaRF_Cat",
        descripcion:"DI&Aacute;METRO_RED_AGUA"
    },
    {
        id:"#txtIdTipoTerrenoCoaguaRF_Cat",
        descripcion:"TIPO_TERRENO_AGUA"
    },

    {
        id:"#txtlongredAguaRF_Cat",
        descripcion:"LONG.AGUA"
    }, 
    //    {
    //        id:"#txtlongAguaSolicRF_Cat",
    //        descripcion:"LONG.AGUA_ENCONTRADA"
    //    },

    {
        id:"#txtprofundidadAguaRF_Cat",
        descripcion:"PROFUNDIDAD_AGUA"
    }, {
        id:"#txtcontinuidadRF_Cat",
        descripcion:"CONTINUIDAD_SERVICIO"
    },

    {
        id:"#txtpresionRF_Cat",
        descripcion:"PRESI&Oacute;N_AGUA"
    },

    {
        id:"#txtIdOrigenConexionCoaguaRF_Cat",
        descripcion:"ORIGEN_CONEXI&Oacute;N_AGUA"
    }
    ];
    return  comp;
}

function retornaCompDesagueRF_Cat(){
    var comp= [ 
    {
        id:"#txtIdDiametroCodesaRF_Cat",
        descripcion:"DI&Aacute;METRO_DESAG&Uacute;E"
    },
    {
        id:"#txtIdDiametroRedCondesaRF_Cat",
        descripcion:"DI&Aacute;METRO_RED_AGUA"
    },
    {
        id:"#txtIdTipoTerrenoCodesaRF_Cat",
        descripcion:"TIPO_TERRENO_DESAGUE"
    },

    {
        id:"#txtlongredDesagueRF_Cat",
        descripcion:"LONG.DESAG&Uuml;E"
    }, 
    //    {
    //        id:"#txtlongDesaSolicRF_Cat",
    //        descripcion:"LONG.DESAG&Uuml;E_ENCONTRADA"
    //    },
    {
        id:"#txtprofundidadDesagueRF_Cat",
        descripcion:"PROFUNDIDAD_DESAGUE"
    },
    {
        id:"#txtIdOrigenConexionCodesaRF_Cat",
        descripcion:"ORIGEN_CONEXI&Oacute;N_DESAG&Uuml;E"
    },
    {
        id:"#txtIdTipoDesagueCodesaRF_Cat",
        descripcion:"TIPO_DESAG&Uuml;E"
    }
    ];
    return comp;
}

function retornaCheckTipoPredioRF_Cat(){
    var comp = [
    {
        id:"#chkHabitado_RF_Cat",
        descripcion:"HABITADO"
    },
    {
        id:"#chkDeshabitado_RF_Cat",
        descripcion:"DESHABITADO"
    },
    {
        id:"#chkTerrenoAConstruir_RF_Cat",
        descripcion:"TERRENO_A_CONSTRUIR"
    },
    {
        id:"#chkConstruccionParalizada_RF_Cat",
        descripcion:"CONSTRUCCION_PARALIZADA"
    }, {
        id:"#chkAConstruir2Nivel_RF_Cat",
        descripcion:"A_CONSTRUIR_HASTA_SEGUNDO_NIVEL"
    },
    {
        id:"#chkCajaMedidorTapaAgua",
        descripcion:"CON_CAJA_MEDIDOR_Y_TAPA(AGUA)"
    }, {
        id:"#chkConPuntoAguaInterno_RF_Cat",
        descripcion:"CON_PUNTO_DE_AGUA_INTERNO"
    },
    {
        id:"#chkCajaMedidorTapaDesague_RF_Cat",
        descripcion:"CON_CAJA_MEDIDOR_Y_TAPA(DESAGUE)"
    }
    ];
    return  comp;
}

function verificarDatosFactibilidadRF_Cat(){
    //    fn_ver_png(false);//colocar despues de confirmar
    
    $("#mensaRF_Cat").html("");
    var idTipoServicio =  $("#hddTipoConexionRF_Cat").val();
    var idTipoServFact = $("#hddTipoServFactRF_Cat").val();
    var idEstadoConexionAgua =$.trim($("#txtIdEstadoConexCoaguaRF_Cat").val());
    var idEstadoConexionDesague =$.trim($("#txtIdEstadoConexCodesaRF_Cat").val());
    var compFact =[];
    switch(idTipoServicio){
        case "1": {
            compFact=compFact.concat([{
                id:"#txtIdEstadoConexCoaguaRF_Cat",
                descripcion:"ESTADO_CONEX.AGUA"
            } ]);
            if( idEstadoConexionAgua !== "2"){
                compFact=compFact.concat(retornaCompAguaRF_Cat());
            }
            compFact=compFact.concat([{
                id:"#txtIdEstadoConexCodesaRF_Cat",
                descripcion:"ESTADO_CONEX.DESAG&Uuml;E"
            }]);
            if( idEstadoConexionDesague !== "2"){
                compFact=compFact.concat(retornaCompDesagueRF_Cat());
            }
            break;
        }
        case "2": {
            compFact=compFact.concat([{
                id:"#txtIdEstadoConexCoaguaRF_Cat",
                descripcion:"ESTADO_CONEX.AGUA"
            } ]);
            if(idTipoServFact==="1" ||idTipoServFact==="2" || idEstadoConexionAgua !== "2" ){
                compFact=compFact.concat( retornaCompAguaRF_Cat());
            }    
            if(idTipoServFact==="1" ){
                compFact=compFact.concat([{
                    id:"#txtIdEstadoConexCodesaRF_Cat",
                    descripcion:"ESTADO_CONEX.DESAG&Uuml;E"
                }]);
                compFact=compFact.concat(retornaCompDesagueRF_Cat());
            }
            break;
        }
        case "3": {
            compFact=compFact.concat([{
                id:"#txtIdEstadoConexCodesaRF_Cat",
                descripcion:"ESTADO_CONEX.DESAG&Uuml;E"
            }]);
            if(idTipoServFact==="1" ||idTipoServFact==="3" || idEstadoConexionDesague !== "2" ){
                compFact=compFact.concat(retornaCompDesagueRF_Cat());
            }
            if(idTipoServFact==="1"){
                compFact=compFact.concat([{
                    id:"#txtIdEstadoConexCoaguaRF_Cat",
                    descripcion:"ESTADO_CONEX.AGUA"
                } ]);
                compFact=compFact.concat( retornaCompAguaRF_Cat());
            }
            break;
        }
    }
    if($("#hddTipoConexionRF_Cat").val()==="1"){
        if(!$("#chkResFactibilidadAgua").is(":checked")){
            compFact.push({
                id:"#txtrazonnegAguaRF_Cat",
                descripcion:"RAZ&Oacute;N_DE_NEGATIVIDAD_AGUA"
            });
        }
        if(!$("#chkResFactibilidadDesague").is(":checked")){
            compFact.push({
                id:"#txtrazonnegDesagueRF_Cat",
                descripcion:"RAZ&Oacute;N_DE_NEGATIVIDAD_DESAGUE"
            });
        }
    }else{
        if($("#hddTipoConexionRF_Cat").val()==="2"){
            if(!$("#chkResFactibilidadAgua").is(":checked")){
                compFact.push({
                    id:"#txtrazonnegAguaRF_Cat",
                    descripcion:"RAZ&Oacute;N_DE_NEGATIVIDAD_AGUA"
                });
            }
        }else{
            if($("#hddTipoConexionRF_Cat").val()==="3"){
                if(!$("#chkResFactibilidadDesague").is(":checked")){
                    compFact.push({
                        id:"#txtrazonnegDesagueRF_Cat",
                        descripcion:"RAZ&Oacute;N_DE_NEGATIVIDAD_DESAGUE"
                    });
                }
            }
        }
    }
    /*
    if($("#chkSupervisionObras_RF_Cat").is(":checked")){
         compFact.push({
                        id:"#txtNumHorasSupervisionObrasRF_Cat",
                        descripcion:"HORAS_SUPERVISI&Oacute;N"
                    });
    }*//*
    if($("#chkRevisionProyecto_RF_Cat").is(":checked")){
         compFact.push({
                        id:"#txtNumHorasRevisionProyectoRF_Cat",
                        descripcion:"HORAS_REVISI&Oacute;N_PROYECTO"
                    });
    }
    if($("#chkAmplitudAgua_RF_Cat").is(":checked")){
         compFact.push({
                        id:"#txtMetrosTendidoTuberiaAgua",
                        descripcion:"MONTO_AMPLIACI&Oacute;N_AGUA"
                    });
    }
    if($("#chkAmplitudDesague_RF_Cat").is(":checked")){
         compFact.push({
                        id:"#txtMetrosTendidoTuberiaDesague",
                        descripcion:"MONTO_AMPLIACI&Oacute;N_DESAGUE"
                    });
    }*/
    var mensaje = evaluarCamposVacios(compFact);
    if($.trim(mensaje).length!==0 ){
        if($.trim(mensaje).length!==0){
            $("#mensaRF_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES GENERALES: "+mensaje+"</span>");
            gotoHead();
        }
    }
    else{        
        var listMaterialesAgua = getListTabla("#tablaMatAguaRegFac_Cat");
        var listMaterialesDesague = getListTabla("#tablaMatDesagueRegFac_Cat");
        if( $("#hddTipoFactibilidad").val()!=="0") {
            var idTipoServFact=$("#hddTipoServFactRF_Cat").val();
            if(idTipoServFact === TIPOSERVICIO.AGUA_DESAGUE || idTipoServFact=== TIPOSERVICIO.AGUA ) {
                if(valch("#chkMaterialesAguaRegFac_cat")){
                    if(faltaIngresarMaterialesAguaRF_Cat(listMaterialesAgua) /*&& ($("#chkAmplitudAgua_RF_Cat").is(":checked"))==false*/){
                        $("#mensaRF_Cat").html("<span class='lbFracaso'>MATERIALES DE CONEXI\xd3N: FALTA AGREGAR MATERIALES PARA CONEXI&Oacute;N DE AGUA</span>");
                        gotoHead();
                        return;
                    }
                }
            }
            if(idTipoServFact === TIPOSERVICIO.AGUA_DESAGUE || idTipoServFact=== TIPOSERVICIO.DESAGUE ){
                if(valch("#chkMaterialesDesagueRegFac_cat")){
                    if(faltaIngresarMaterialesDesagueRF_Cat(listMaterialesDesague)/* && ($("#chkAmplitudDesague_RF_Cat").is(":checked"))==false*/){
                        $("#mensaRF_Cat").html("<span class='lbFracaso'>MATERIALES DE CONEXI\xd3N: FALTA AGREGAR MATERIALES PARA CONEXI&Oacute;N DE DESAGUE</span>");
                        gotoHead();
                        return;
                    }
                }
            }
        }
           
        var listUnidadUso =getListTabla("#listUnidUsoRF_Cat");
        if($("#hddTipoFactibilidad").val()!=="0"){
            if(listUnidadUso.length === 0 || listUnidadUso === ""){
                if($("#chkResFactibilidadAgua").is(":checked")||$("#chkResFactibilidadDesague").is(":checked"))
                {
                    $("#mensaRF_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES UNIDADES DE USO: Lista unidades de uso</span>");
                    gotoHead();
                    return;
                }
            }
        }
        var compCheckTipoPredio=[];
        var banCheckTipoPredio=false;
        if($("#hddTipoFactibilidad").val()!=="0"){
            if($("#chkResFactibilidadAgua").is(":checked")||$("#chkResFactibilidadDesague").is(":checked")){
                compCheckTipoPredio=compCheckTipoPredio.concat(retornaCheckTipoPredioRF_Cat());
                for(var i in compCheckTipoPredio)
                    if($(compCheckTipoPredio[i].id).is(":checked")) banCheckTipoPredio=true;
                if(banCheckTipoPredio===false){
                    $("#mensaRF_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES DATOS DE CAMPO: Tipo de predio</span>");
                    gotoHead();
                    return;
                }
        
                if($("#rbtSiTraPunMuestreoRF_Cat").is(":checked")){
                    if(!$("#chkPtoMuestreoExt_RF_Cat").is(":checked") && !$("#chkPtoMuestreoInt_RF_Cat").is(":checked")){
                        $("#mensaRF_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES DATOS DE CAMPO: Tratamiento y punto de muestreo</span>");
                        gotoHead();
                        return;
                    }
                }
            }
        }
        
        //        if($("#hddTipoFactibilidad").val()!="0"){
        //            if($("#chkResFactibilidadAgua").is(":checked")||$("#chkResFactibilidadDesague").is(":checked")){
        //                
        //            }
        //        }
                
        //        validar datos tecnicos
        //Validamos los diametros v�lidos
        mensaje='';
        if (($("#chkResFactibilidadAgua").is(":checked")) || ($("#chkResFactibilidadDesague").is(":checked"))) {
            if ($("#chkResFactibilidadAgua").is(":checked")) {
                if (!($("#txtIdDiametroCoaguaRF_Cat").val() == "1" || $("#txtIdDiametroCoaguaRF_Cat").val() == "2" || $("#txtIdDiametroCoaguaRF_Cat").val() == "3" || $("#txtIdDiametroCoaguaRF_Cat").val() == "4" || $("#txtIdDiametroCoaguaRF_Cat").val() == "5")) {
                    $("#tabs_Reg_Fact_Cat").tabs('select', 0);
                    mensaje = 'DIAMETRO DE CONEXION DE AGUA NO VALIDO';
                    $("#txtIdDiametroCoaguaRF_Cat").focus();
                }
                if (!($("#txtIdDiametroRedConaguaRF_Cat").val() == "1" || $("#txtIdDiametroRedConaguaRF_Cat").val() == "2" || $("#txtIdDiametroRedConaguaRF_Cat").val() == "3" || $("#txtIdDiametroRedConaguaRF_Cat").val() == "4")) {
                    $("#tabs_Reg_Fact_Cat").tabs('select', 0);
                    mensaje = 'DIAMETRO DE RED DE AGUA NO VALIDO';
                    $("#txtIdDiametroRedConaguaRF_Cat").focus();
                }
                //Verificamos el tipo de terreno (Ancho) NORMAL
                if ($("#txtNormalAncAguaRF_Cat").val() != "") {
                    if (!(Number($("#txtNormalAncAguaRF_Cat").val()) == "0.6" || Number($("#txtNormalAncAguaRF_Cat").val()) == "0.8")) {
                        $("#tabs_Reg_Fact_Cat").tabs('select', 4);
                        $("#txtNormalAncAguaRF_Cat").focus();
                        mensaje = 'AGUA - TIPO TERRENO NORMAL - ANCHO NO PERMITIDO, DEBE SER 0.60 | 0.80';
                    }
                }
                //Verificamos el tipo de terreno (Alto) NORMAL
                if ($("#txtNormalAltAguaRF_Cat").val() != "") {
                    if (!(Number($("#txtNormalAltAguaRF_Cat").val()) == "1" || Number($("#txtNormalAltAguaRF_Cat").val()) == "1.5" || Number($("#txtNormalAltAguaRF_Cat").val()) == "2" || Number($("#txtNormalAltAguaRF_Cat").val()) == "2.5")) {
                        $("#tabs_Reg_Fact_Cat").tabs('select', 4);
                        $("#txtNormalAltAguaRF_Cat").focus();
                        mensaje = 'AGUA - TIPO TERRENO NORMAL - ALTO NO PERMITIDO, DEBE SER 1.00 | 1.50 | 2.00 | 2.50';
                    }
                }
                //Verificamos el tipo de terreno (Ancho) ROCOSO
                if ($("#txtRocosoAncAguaRF_Cat").val() != "") {
                    if (!(Number($("#txtRocosoAncAguaRF_Cat").val()) == "0.6" || Number($("#txtRocosoAncAguaRF_Cat").val()) == "0.8")) {
                        $("#tabs_Reg_Fact_Cat").tabs('select', 4);
                        $("#txtRocosoAncAguaRF_Cat").focus();
                        mensaje = 'AGUA - TIPO TERRENO ROCOSO - ANCHO NO PERMITIDO, DEBE SER 0.60 | 0.80';
                    }
                }
                //Verificamos el tipo de terreno (Alto) ROCOSO
                if ($("#txtRocosoAltAguaRF_Cat").val() != "") {
                    if (!(Number($("#txtRocosoAltAguaRF_Cat").val()) == "1" || Number($("#txtRocosoAltAguaRF_Cat").val()) == "1.5" || Number($("#txtRocosoAltAguaRF_Cat").val()) == "2" || Number($("#txtRocosoAltAguaRF_Cat").val()) == "2.5")) {
                        $("#tabs_Reg_Fact_Cat").tabs('select', 4);
                        $("#txtRocosoAltAguaRF_Cat").focus();
                        mensaje = 'AGUA - TIPO TERRENO ROCOSO - ALTO NO PERMITIDO, DEBE SER 1.00 | 1.50 | 2.00 | 2.50';
                    }
                }
                //Verificamos el tipo de terreno (Ancho) SEMIROCOSO
                if ($("#txtSemiRocosoAncAguaRF_Cat").val() != "") {
                    if (!(Number($("#txtSemiRocosoAncAguaRF_Cat").val()) == "0.6" || Number($("#txtSemiRocosoAncAguaRF_Cat").val()) == "0.8")) {
                        $("#tabs_Reg_Fact_Cat").tabs('select', 4);
                        $("#txtSemiRocosoAncAguaRF_Cat").focus();
                        mensaje = 'AGUA - TIPO TERRENO SEMI ROCOSO- ANCHO NO PERMITIDO, DEBE SER 0.60 | 0.80';
                    }
                }
                //Verificamos el tipo de terreno (Alto) SEMIROCOSO
                if ($("#txtSemiRocosoAltAguaRF_Cat").val() != "") {
                    if (!(Number($("#txtSemiRocosoAltAguaRF_Cat").val()) == "1" || Number($("#txtSemiRocosoAltAguaRF_Cat").val()) == "1.5" || Number($("#txtSemiRocosoAltAguaRF_Cat").val()) == "2" || Number($("#txtSemiRocosoAltAguaRF_Cat").val()) == "2.5")) {
                        $("#tabs_Reg_Fact_Cat").tabs('select', 4);
                        $("#txtSemiRocosoAltAguaRF_Cat").focus();
                        mensaje = 'AGUA - TIPO TERRENO SEMIROCOSO - ALTO NO PERMITIDO, DEBE SER 1.00 | 1.50 | 2.00 | 2.50';
                    }
                }
                if ($("#txtNormalAncAguaRF_Cat").val() != "" || $("#txtRocosoAncAguaRF_Cat").val() != "" || $("#txtSemiRocosoAncAguaRF_Cat").val() != "") {
                    if (!$("#txtEliDesmonteAguaRF_Cat").val() != "") {
                        mensaje = 'DEBE ESPECIFICAR M3 DE ELIMINACION DE DESMONTE PARA CONEXION DE AGUA';
                        $("#txtEliDesmonteAguaRF_Cat").focus();
                    }
                }
            }
            if ($("#chkResFactibilidadDesague").is(":checked")) {
                if (!($("#txtIdDiametroCodesaRF_Cat").val() == "2" || $("#txtIdDiametroCodesaRF_Cat").val() == "3")) {
                    mensaje = 'DIAMETRO DE CONEXION DE DESAGUE NO VALIDO';
                    $("#tabs_Reg_Fact_Cat").tabs('select', 0);
                    $("#txtIdDiametroCodesaRF_Cat").focus();
                }
                if (!($("#txtIdDiametroRedCondesaRF_Cat").val() == "1" || $("#txtIdDiametroRedCondesaRF_Cat").val() == "2")) {
                    mensaje = 'DIAMETRO DE RED DE DESAGUE NO VALIDO';
                    $("#tabs_Reg_Fact_Cat").tabs('select', 0);
                    $("#txtIdDiametroRedCondesaRF_Cat").focus();
                }
                //Verificamos el tipo de terreno (Ancho) NORMAL
                if ($("#txtNormalAncDesagueRF_Cat").val() != "") {
                    if (!(Number($("#txtNormalAncDesagueRF_Cat").val()) == "0.6" || Number($("#txtNormalAncDesagueRF_Cat").val()) == "0.8")) {
                        $("#tabs_Reg_Fact_Cat").tabs('select', 4);
                        $("#txtNormalAncDesagueRF_Cat").focus();
                        mensaje = 'DESAGUE - TIPO TERRENO NORMAL - ANCHO NO PERMITIDO, DEBE SER 0.60 | 0.80';
                    }
                }
                //Verificamos el tipo de terreno (Alto) NORMAL
                if ($("#txtNormalAltDesagueRF_Cat").val() != "") {
                    if (!(Number($("#txtNormalAltDesagueRF_Cat").val()) == "1" || Number($("#txtNormalAltDesagueRF_Cat").val()) == "1.5" || Number($("#txtNormalAltDesagueRF_Cat").val()) == "2" || Number($("#txtNormalAltDesagueRF_Cat").val()) == "2.5")) {
                        $("#tabs_Reg_Fact_Cat").tabs('select', 4);
                        $("#txtNormalAltDesagueRF_Cat").focus();
                        mensaje = 'DESAGUE - TIPO TERRENO NORMAL - ALTO NO PERMITIDO, DEBE SER 1.00 | 1.50 | 2.00 | 2.50';
                    }
                }
                //Verificamos el tipo de terreno (Ancho) ROCOSO
                if ($("#txtRocosoAncDesagueRF_Cat").val() != "") {
                    if (!(Number($("#txtRocosoAncDesagueRF_Cat").val()) == "0.6" || Number($("#txtRocosoAncDesagueRF_Cat").val()) == "0.8")) {
                        $("#tabs_Reg_Fact_Cat").tabs('select', 4);
                        $("#txtRocosoAncDesagueRF_Cat").focus();
                        mensaje = 'DESAGUE - TIPO TERRENO ROCOSO - ANCHO NO PERMITIDO, DEBE SER 0.60 | 0.80';
                    }
                }
                //Verificamos el tipo de terreno (Alto) ROCOSO
                if ($("#txtRocosoAltDesagueRF_Cat").val() != "") {
                    if (!(Number($("#txtRocosoAltDesagueRF_Cat").val()) == "1" || Number($("#txtRocosoAltDesagueRF_Cat").val()) == "1.5" || Number($("#txtRocosoAltDesagueRF_Cat").val()) == "2" || Number($("#txtRocosoAltDesagueRF_Cat").val()) == "2.5")) {
                        $("#tabs_Reg_Fact_Cat").tabs('select', 4);
                        $("#txtRocosoAltDesagueRF_Cat").focus();
                        mensaje = 'DESAGUE - TIPO TERRENO ROCOSO - ALTO NO PERMITIDO, DEBE SER 1.00 | 1.50 | 2.00 | 2.50';
                    }
                }
                //Verificamos el tipo de terreno (Ancho) SEMIROCOSO
                if ($("#txtSemiRocosoAncDesagueRF_Cat").val() != "") {
                    if (!(Number($("#txtSemiRocosoAncDesagueRF_Cat").val()) == "0.6" || Number($("#txtSemiRocosoAncDesagueRF_Cat").val()) == "0.8")) {
                        $("#tabs_Reg_Fact_Cat").tabs('select', 4);
                        $("#txtSemiRocosoAncDesagueRF_Cat").focus();
                        mensaje = 'DESAGUE - TIPO TERRENO SEMI ROCOSO - ANCHO NO PERMITIDO, DEBE SER 0.60 | 0.80';
                    }
                }
                //Verificamos el tipo de terreno (Alto) SEMIROCOSO
                if ($("#txtSemiRocosoAltDesagueRF_Cat").val() != "") {
                    if (!(Number($("#txtSemiRocosoAltDesagueRF_Cat").val()) == "1" || Number($("#txtSemiRocosoAltDesagueRF_Cat").val()) == "1.5" || Number($("#txtSemiRocosoAltDesagueRF_Cat").val()) == "2" || Number($("#txtSemiRocosoAltDesagueRF_Cat").val()) == "2.5")) {
                        $("#tabs_Reg_Fact_Cat").tabs('select', 4);
                        $("#txtSemiRocosoAltDesagueRF_Cat").focus();
                        mensaje = 'DESAGUE - TIPO TERRENO SEMI ROCOSO - ALTO NO PERMITIDO, DEBE SER 1.00 | 1.50 | 2.00 | 2.50';
                    }
                }

                if ($("#txtNormalAncDesagueRF_Cat").val() != "" || $("#txtRocosoAncDesagueRF_Cat").val() != "" || $("#txtSemiRocosoAncDesagueRF_Cat").val() != "") {
                    if (!$("#txtEliDesmonteDesagueRF_Cat").val() != "") {
                        mensaje = 'DEBE ESPECIFICAR M3 DE ELIMINACION DE DESMONTE PARA CONEXION DE DESAGUE';
                        $("#txtEliDesmonteDesagueRF_Cat").focus();
                    }
                }
            }

            if (mensaje.length > 0) {

                $("#mensaRF_Cat").html("<span class='lbFracaso'>ERROR: " + mensaje + "</span>");
                gotoHead();
                return;
            }
        }
                                     
        
        mensaje='';
        if($("#hddTipoFactibilidad").val()!=="0"){
            if(($("#chkResFactibilidadAgua").is(":checked")||$("#chkResFactibilidadDesague").is(":checked")) && !esConexionMasiva){
                //validar que tipo de pavimento de agua y/o desague sea autoexcluyente
//                 
//                SE QUIT� ESTA VALIDACI�N PORQUE SI DEBE PERMITIR INGRESAR MAS DE UN TIPO DE PAVIMENTO
//                var contAgua=0,contDesague=0;
//                $('#tablaTipoPavimentoRF_Cat tbody tr').each(function(index){
//                    var textoAgua=$(this).find('td').eq(1).find('input').val();
//                    var textoDesague=$(this).find('td').eq(3).find('input').val();
//                    if(index>0){
//                        if(textoAgua!==''){
//                            contAgua++;
//                        }
//                        if(textoDesague!==''){
//                            contDesague++;
//                        }
//                    }
//                });
                           
                //         validar el tipo de terreno de agua y desague
                var contTTAgua=0;
                var contTTDesague=0;
                var contNormalAgua=0,contNormalDesague=0;
                var contRocosoAgua=0,contRocosoDesague=0;
                var contSemirocosoAgua=0,contSemirocosoDesague=0;
                $('#tablaTipoTerrenoRF_Cat tbody tr').each(function(index){
                    switch(index){
                        case 1:
                            $(this).find('td').each(function(ind){
                                if(ind>=1 && ind<=3){
                                    if($(this).find('input').val()!==''){
                                        contNormalAgua++;
                                    }
                                }
                                if(ind>=5 && ind<=7){
                                    if($(this).find('input').val()!==''){
                                        contNormalDesague++;
                                    }
                                }
                            });
                            if(contNormalAgua>0){
                                contTTAgua++;
                            }
                            if(contNormalDesague>0){
                                contTTDesague++;
                            }
                            break;
                        case 2:
                            $(this).find('td').each(function(ind){
                                if(ind>=1 && ind<=3){
                                    if($(this).find('input').val()!==''){
                                        contRocosoAgua++;
                                    }
                                }
                                if(ind>=5 && ind<=7){
                                    if($(this).find('input').val()!==''){
                                        contRocosoDesague++;
                                    }
                                }
                            });
                            if(contRocosoAgua>0){
                                contTTAgua++;
                            }
                            if(contRocosoDesague>0){
                                contTTDesague++;
                            }
                            break;
                        case 3:
                            $(this).find('td').each(function(ind){
                                if(ind>=1 && ind<=3){
                                    if($(this).find('input').val()!==''){
                                        contSemirocosoAgua++;
                                    }
                                }
                                if(ind>=5 && ind<=7){
                                    if($(this).find('input').val()!==''){
                                        contSemirocosoDesague++;
                                    }
                                }
                            });
                            if(contSemirocosoAgua>0){
                                contTTAgua++;
                            }
                            if(contSemirocosoDesague>0){
                                contTTDesague++;
                            }
                            break;
                    }                
                });

//                if(contAgua+contDesague+contTTAgua+contTTDesague===0){
                if(contTTAgua+contTTDesague===0){
//                    mensaje+='Tipo de Pavimento y Tipo de Terreno,';
                    /*if(($("#chkAmplitudAgua_RF_Cat").is(":checked")==false) || ($("#chkAmplitudDesague_RF_Cat").is(":checked")==false)){
                       //  mensaje+='Tipo de Terreno,';  //ojito
                    }*/
                }else{
                    if($("#chkResFactibilidadAgua").is(":checked")/*&& ($("#chkAmplitudAgua_RF_Cat").is(":checked")==false)*/){
//                        if(contAgua===0){
//                            mensaje+='Debe Escribir al menos un Tipo de Pavimento Agua,';
//                        }else 
//                       if(contAgua>1){
//                            mensaje+='Debe Escribir s&oacute;lo un Tipo de Pavimento Agua,';
//                        }                   

                        if(contTTAgua===0){
                            mensaje+='Debe Escribir al Menos un Tipo de Terreno Agua,';
                        }else if(contTTAgua>1){
                            mensaje+='Debe Escribir s&oacute;lo un Tipo de Terreno Agua,';
                        }else if(contTTAgua===1){
                            if(contNormalAgua>0 && contNormalAgua<3){
                                mensaje+='Tipo de Terreno Normal Agua,';
                            }
                            if(contRocosoAgua>0 && contRocosoAgua<3){
                                mensaje+='Tipo de Terreno Rocoso Agua,';
                            }
                            if(contSemirocosoAgua>0 && contSemirocosoAgua<3){
                                mensaje+='Tipo de Terreno Semirocoso Agua,';
                            }
                        }
                    }
                    if(($("#chkResFactibilidadDesague").is(":checked"))/* && ($("#chkAmplitudDesague_RF_Cat").is(":checked")==false)*/){
//                        if(contDesague===0){
//                            mensaje+='Debe Escribir al menos un Tipo de Pavimento Desague,';
//                        }else
//                        if(contDesague>1){
//                            mensaje+='Debe Escribir s&oacute;lo un Tipo de Pavimento Desague,';
//                        }

                        if(contTTDesague===0){
                            mensaje+='Debe Escribir al menos un Tipo de Terreno Desague,';
                        }else if(contTTDesague>1){
                            mensaje+='Debe Escribir s&oacute;lo un Tipo de Terreno Desague,';
                        }else if(contTTDesague===1){                            
                            if(contNormalDesague>0 && contNormalDesague<3){
                                mensaje+='Tipo de Terreno Normal Desague,';
                            }
                            if(contRocosoDesague>0 && contRocosoDesague<3){
                                mensaje+='Tipo de Terreno Rocoso Desague,';
                            }
                            if(contSemirocosoDesague>0 && contSemirocosoDesague<3){
                                mensaje+='Tipo de Terreno Semirocoso Desague,';
                            }
                        }
                    }
                }
            }
            if(mensaje.length>0){
                mensaje=mensaje.substring(0, mensaje.length-1);
                $("#mensaRF_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES DATOS TECNICOS: "+mensaje+"</span>");
                gotoHead();
                return;
            }
        }
       
        //Validar croquis
        if($("#hddTipoFactibilidad").val()!=="0"){
            if($("#chkResFactibilidadAgua").is(":checked")||$("#chkResFactibilidadDesague").is(":checked")){
                mensaje=''
                if($("#div_croquis .predio").length==0){
                    mensaje+="PREDIO, ";
                }
                if($("#chkResFactibilidadAgua").is(":checked")){
                    if($("#div_croquis .tagua").length==0){
                        mensaje+="TUBERIA DE AGUA, ";
                    }
                }
                if($("#chkResFactibilidadDesague").is(":checked")){
                    if($("#div_croquis .tdesa").length==0){
                        mensaje+="TUBERIA DE DESAGUE, ";
                    }
                }

                if(!($("#div_croquis .distancia").length==$("#div_croquis .tdesa").length+$("#div_croquis .tagua").length)){
                    mensaje+="DISTANCIA, "
                }

                if(mensaje.length>0){
                    mensaje=mensaje.substring(0, mensaje.length-2);
                    $("#mensaRF_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES CROQUIS: "+mensaje+"</span>");
                    gotoHead();
                    return;//ko
                }
            }
            if($("#chkResFactibilidadAgua").is(":checked")||$("#chkResFactibilidadDesague").is(":checked")){
                $("#tabs_Reg_Fact_Cat").tabs( "select" , 5 );
                fn_ver_png("div_croquis","div_salida_to_bd_base64","hddURLD",false);
            }else{
                $("#hddURLD").val(croquis_vacio);
            }
        }else{
            $("#hddURLD").val(croquis_vacio);
        }
        $("#dialog-ConfirmaGuardarRF_Cat").dialog("open");
    }
}

function validarCroquis(){
    var mensaje='';
    if($("#chkResFactibilidadAgua").is(":checked")||$("#chkResFactibilidadDesague").is(":checked")){
        mensaje='';
        if($("#div_croquis .predio").length==0){
            mensaje+="PREDIO, ";
        }
        if($("#chkResFactibilidadAgua").is(":checked")){
            if($("#div_croquis .tagua").length==0){
                mensaje+="TUBERIA DE AGUA, ";
            }
        }
        if($("#chkResFactibilidadDesague").is(":checked")){
            if($("#div_croquis .tdesa").length==0){
                mensaje+="TUBERIA DE DESAGUE, ";
            }
        }
        
        if(!($("#div_croquis .distancia").length==$("#div_croquis .tdesa").length+$("#div_croquis .tagua").length)){
            mensaje+="DISTANCIA, ";
        }
        
        if(mensaje.length>0){
            mensaje=mensaje.substring(0, mensaje.length-2);
            $("#mensaRF_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES CROQUIS: "+mensaje+"</span>");
            gotoHead();
            return 2;//ko
        }else
            return 1;//ok
    }
    return 3;
}

function mostrarDatosResultadoFactibilidadRF_Cat(){
    var idTipoServ= $("#hddTipoConexionRF_Cat").val();
    var idTipoServFact= $("#hddTipoServFactRF_Cat").val();
    var mensajeAgua =(idTipoServFact==="2" || idTipoServFact==="1")?'CONEXI&Oacute;N AGUA : FACTIBLE' : ( (idTipoServ === "1" || idTipoServ==="2")? "CONEXI&Oacute;N AGUA :  NO FACTIBLE" : "");
    var mensajeDesague = (idTipoServFact==="3" || idTipoServFact==="1")?' CONEXI&Oacute;N DESAG&Uuml;E : FACTIBLE': ( (idTipoServ === "1" || idTipoServ==="3")? " CONEXI&Oacute;N DESAG&Uuml;E : NO FACTIBLE":"");
    $("#datosConfirmaChkRF_Cat").html( "<span class='lbinfo2'>"+mensajeAgua +"<br>"+mensajeDesague+"</span>");
}
    
function cargaEstadoConexionRF_Cat(idEstConex, descEstConex, sig, funcion){
    if($(idEstConex).length ===0 || $.trim($(idEstConex).val())==='1'){
        $(idEstConex).val("");
        $(descEstConex).val("");
    }
    var dataEstadoConexion = [];
    var tipoEstadoConexion = listaRF_Cat.listaTipoEstadoConexionFact;
    for(var  i in tipoEstadoConexion){
        if(tipoEstadoConexion[i].id === "2" || tipoEstadoConexion[i].id === "3"){
            dataEstadoConexion.push({
                "id": tipoEstadoConexion[i].id, 
                "descripcion": tipoEstadoConexion[i].descripcion
            });
        }
    }

    cargaDataAutoComp(dataEstadoConexion, idEstConex, descEstConex ,sig , function(idEstadoConexion){
        if($.trim(idEstadoConexion) === "2"){
            funcion(true);//potencial
            $("#lblContinuidadRF_Cat").text("CONTINUIDAD SERVICIO");
            $("#lblPresionAguaRF_Cat").text("PRESI\xd3N DE AGUA");
        }
        else {
            funcion(false);
        }
        if($.trim(idEstadoConexion) === "3"){
            $("#lblContinuidadRF_Cat").text("(*)CONTINUIDAD SERVICIO");
            $("#lblPresionAguaRF_Cat").text("(*)PRESI\xd3N DE AGUA");
        }
    });
}
    
function eliminarTodosMaterialesConexionRF_Cat(tipoServ){
    var data =getListTabla("#listMaterialesRF_Cat");
    for (var i in data){
        if(data[i].idTipoServicio === tipoServ){
            eliminarRegistroTablaRF_Cat(data[i].id,"listMaterialesRF_Cat");
        }
    }
    $("#txtIdTipoConexionRF_Cat").val("");
    $("#txtDescTipoConexionRF_Cat").val("");
}

function guardarFactibilidadRF_Cat(){
    var dataPost={
        numSolicitud: $("#lblNumSolicitudRF_Cat").val(),
        razonFactibilidadNegAgua:esn($("#txtrazonnegAguaRF_Cat").val()),
        razonFactibilidadNegDesague:esn($("#txtrazonnegDesagueRF_Cat").val()),
        presionAguaCoagua: $("#txtpresionRF_Cat").val(),
        observaciones:esn($("#txtobserRF_Cat").val()),
        continuidadServ:$("#txtcontinuidadRF_Cat").val(),
        listUnidUso: JSON.stringify(retornarDatosUnidUso()),
        listMaterialesAgua: JSON.stringify(retornarDatosMaterialesAgua()),
        listMaterialesDesague: JSON.stringify(retornarDatosMaterialesDesague()),
        usandoGis: valch("#chkFactibilidadGis_RF_Cat"),
        servidumbre:valch("#chkServidumbre_RF_Cat"),
//        ampliacionInfraestructura:valch("#chkAmpliacionInfraestructura_RF_Cat"),
//        ampliacionAgua:valch("#chkAmplitudAgua_RF_Cat"),
//        montoAmpliacionAgua:$("#txtMetrosTendidoTuberiaAgua").val(),    
//        ampliacionDesague:valch("#chkAmplitudDesague_RF_Cat"),
//        montoAmpliacionDesague:$("#txtMetrosTendidoTuberiaDesague").val(),
        /*supervisionObra:valch("#chkSupervisionObras_RF_Cat"),
        horasSupervisionObra:$("#txtNumHorasSupervisionObrasRF_Cat").val(),
        revisionProyecto:valch("#chkRevisionProyecto_RF_Cat"),
        horasRevisionProyecto:$("#txtNumHorasRevisionProyectoRF_Cat").val()*/
    };
    
    dataPost.diametroCoagua=$("#txtIdDiametroCoaguaRF_Cat").val()!==''?$("#txtIdDiametroCoaguaRF_Cat").val():'0';
    dataPost.diametroRedConagua=$("#txtIdDiametroRedConaguaRF_Cat").val()!==''?$("#txtIdDiametroRedConaguaRF_Cat").val():'0';
    dataPost.longitudCoagua= $("#txtlongredAguaRF_Cat").val()!==''?$("#txtlongredAguaRF_Cat").val():'0';
    //dataPost.longitudSolicitanteCoagua=$("#txtlongAguaSolicRF_Cat").val()!=''?$("#txtlongAguaSolicRF_Cat").val():'0';
    dataPost.profundidadCoagua=$("#txtprofundidadAguaRF_Cat").val()!==''?$("#txtprofundidadAguaRF_Cat").val():'0';
    dataPost.resultadoFactibilidadCoagua= $("#chkResFactibilidadAgua").is(':checked')? true : false;
    dataPost.tipoTerrenoCoagua= $("#txtIdTipoTerrenoCoaguaRF_Cat").val();
    dataPost.estadoCoagua= $("#txtIdEstadoConexCoaguaRF_Cat").val();
    dataPost.origenCoagua = $("#txtIdOrigenConexionCoaguaRF_Cat").val();
    dataPost.diametroCodesa= $("#txtIdDiametroCodesaRF_Cat").val();
    dataPost.diametroRedCondesa= $("#txtIdDiametroRedCondesaRF_Cat").val();
    dataPost.longitudCodesa= $("#txtlongredDesagueRF_Cat").val()!==''?$("#txtlongredDesagueRF_Cat").val():'0';
    //dataPost.longitudSolicitanteCodesa=$("#txtlongDesaSolicRF_Cat").val()!=''?$("#txtlongDesaSolicRF_Cat").val():'0';
    dataPost.profundidadCodesa=$("#txtprofundidadDesagueRF_Cat").val()!==''?$("#txtprofundidadDesagueRF_Cat").val():'0';
    dataPost.tipoTerrenoCodesa=$("#txtIdTipoTerrenoCodesaRF_Cat").val();
    dataPost.origenCodesa = $("#txtIdOrigenConexionCodesaRF_Cat").val();
    dataPost.tipoCodesa = $("#txtIdTipoDesagueCodesaRF_Cat").val();
    dataPost.resultadoFactibilidadCodesa=$("#chkResFactibilidadDesague").is(':checked')? true : false;
    dataPost.estadoCodesa=$("#txtIdEstadoConexCodesaRF_Cat").val();
    obtenerDatosDeCampoRF_Cat(dataPost);
    //croquis
    dataPost.imagen_croquis=$("#hddURLD").val();//(($("#hddURLD").val()==""||$("#hddURLD").val()=="data:,")?CROQUIS_VACIO:$("#hddURLD").val());
    obtenerDatosTecnicosRF_Cat(dataPost);

    if($("#hddTipoConexionRF_Cat").val()==="2"){
        dataPost.chkNoSolicitado =$("#chkNoSolicitadoDesagueRF_Cat").is(":checked");
    }
    else{
        if($("#hddTipoConexionRF_Cat").val()==="3"){
            dataPost.chkNoSolicitado =$("#chkNoSolicitadoAguaRF_Cat").is(":checked");
        }
    }
    //dataPost.imagenCroquis = $("#div_salida_to_bd_base64").html();
    ajaxGeneral("guardarFactibilidad.htm", dataPost,
        function(){
            setMensaje("#mensaRF_Cat", "GUARDANDO ...", 1);
            adcoui("#btnGuardarFactibilidadRF_Cat", false);
            adcoui("#btnNuevaFactibilidadRF", false);
            adcoui("#btnBuscarRF_Cat", false);
            
        }, function(datar){
            ejecutarSuccessDefault(datar,
                function(mensaje, datar){
                    $("#mensaRF_Cat").html(mensaje); 
                    $("#btnAtenderSolicitudRF_Cat").button("option","disabled",false);
                    $("#btnImprimirRF_Cat").button("option","disabled",false);
                    $("#hhdNumSolicitudRS_Cat").val($("#lblNumSolicitudRF_Cat").val());
                    $("#txtNumSolicitudRF_Cat").attr("disabled", true);
                    $("#btnBuscarRF_Cat").button("option","disabled", true);
                    $("#hhdNumFactRS_Cat").val(datar);
                },
                function(mensaje){
                    $("#mensaRF_Cat").html(mensaje);
                    adcoui("#btnGuardarFactibilidadRF_Cat", true);
                },
                function(mensaje){
                    $("#mensaRF_Cat").html(mensaje);
                    adcoui("#btnGuardarFactibilidadRF_Cat", true);
                    adcoui("#btnNuevaFactibilidadRF_Cat", true);
                });
        //adcoui("#btnNuevaFactibilidadRF", true);
        }, function(jqXHR, textStatus, mensaje){
            $("#mensaRF_Cat").html(mensaje);
        }, 
        function(){
            adcoui("#btnNuevaFactibilidadRF", true);
            //adcoui("#btnBuscarRF_Cat", true)
        }
        );
}

function obtenerDatosDeCampoRF_Cat(dataPost){
    //TIPO DE PREDIO
    dataPost.chkHabitado=$("#chkHabitado_RF_Cat").is(":checked");
    dataPost.chkDeshabitado=$("#chkDeshabitado_RF_Cat").is(":checked");
    dataPost.chkTerrenoAConstruir=$("#chkTerrenoAConstruir_RF_Cat").is(":checked");
    dataPost.chkConstruccionParalizada=$("#chkConstruccionParalizada_RF_Cat").is(":checked");
    dataPost.chkAConstruir2Nivel=$("#chkAConstruir2Nivel_RF_Cat").is(":checked");
    dataPost.chkCajaMedidorTapaAgua=($("#hddTipoConexionRF_Cat").val()==="3")? false:$("#chkCajaMedidorTapaAgua_RF_Cat").is(":checked");
    dataPost.chkConPuntoAguaInterno=$("#chkConPuntoAguaInterno_RF_Cat").is(":checked");
    dataPost.chkCajaMedidorTapaDesague=($("#hddTipoConexionRF_Cat").val()==="2")? false:$("#chkCajaMedidorTapaDesague_RF_Cat").is(":checked");
    //CASOS ESPECIALES
    dataPost.chkNoDomestico=$("#chkNoDomestico_RF_Cat").is(":checked");//ahora potencialUsuarioNoDomestico
    dataPost.chkDomestico=$("#chkDomestico_RF_Cat").is(":checked");//ahora conjuntoHabitacional
    dataPost.chkEdiProHor=$("#chkEdiProHor_RF_Cat").is(":checked");//Ahora edificioMultifamiliar
    dataPost.chkIndep=$("#chkIndep_RF_Cat").is(":checked");
    dataPost.chkSubDivPropiedad=$("#chkSubDivPropiedad_RF_Cat").is(":checked");
    dataPost.chkAcumulacionPredios=$("#chkAcumulacionPredios_RF_Cat").is(":checked");
    dataPost.chkSolicita2ConexAMAs=$("#chkSolicita2ConexAMAs_RF_Cat").is(":checked");//ahora conexionesAdicionalesALasExistentes
    dataPost.chkAmpliacionDiaCon=$("#chkAmpliacionDiaCon_RF_Cat").is(":checked");
    dataPost.chkReubicacionConex=$("#chkReubicacionConex_RF_Cat").is(":checked");
    dataPost.chkNuevasHabUrb=$("#chkNuevasHabUrb_RF_Cat").is(":checked");//ahora habilitacionUrbana
    dataPost.chkPiletasPublicas=$("#chkPiletasPublicas_RF_Cat").is(":checked");//
    dataPost.chkServicioTemporal=$("#chkServicioTemporal_RF_Cat").is(":checked");//
    //POTENCIAL USUARIO NO DOMESTICO
    //dataPost.chkDomesticoCasEsp=$("#chkDomesticoCasEsp_RF_Cat").is(":checked"); solo chkNoDomesticoCasEsp
    dataPost.chkNoDomesticoCasEsp=$("#chkNoDomesticoCasEsp_RF_Cat").is(":checked");
    dataPost.txtIdCiiuCasEsp=$("#txtIdCiiuCasEspRF_Cat").val();
    //NUEVOS CAMPOS.
    //dataPost.rbtSiTraPunMuestreo=$("#rbtSiTraPunMuestreoRF_Cat").is(":checked");
    //dataPost.rbtNoTraPunMuestreo=$("#rbtNoTraPunMuestreoRF_Cat").is(":checked");
    //dataPost.chkPtoMuestreoExt=$("#chkPtoMuestreoExt_RF_Cat").is(":checked");
    //dataPost.chkPtoMuestreoInt=$("#chkPtoMuestreoInt_RF_Cat").is(":checked");
    dataPost.rbtSiAIRNDIndARAPYD=$("#rbtSiAIRNDIndARAPYD_RF_Cat").is(":checked");
    dataPost.rbtNoAIRNDIndARAPYD=$("#rbtNoAIRNDIndARAPYD_RF_Cat").is(":checked");
    dataPost.rbtSiCCDIARND=$("#rbtSiCCDIARND_RF_Cat").is(":checked");
    dataPost.rbtNoCCDIARND=$("#rbtNoCCDIARND_RF_Cat").is(":checked");
    dataPost.rbtSiCCDIARAPDF=$("#rbtSiCCDIARAPDF_RF_Cat").is(":checked");
    dataPost.rbtNoCCDIARAPDF=$("#rbtNoCCDIARAPDF_RF_Cat").is(":checked");
}

function obtenerDatosTecnicosRF_Cat(dataPost){
    dataPost.txtAsfaltoAgua=$("#txtAsfaltoAguaRF_Cat").val();
    dataPost.txtConcretoAgua=$("#txtConcretoAguaRF_Cat").val();
    dataPost.txtAsfaltoCalAgua=$("#txtAsfaltoCalAguaRF_Cat").val();
    dataPost.txtVeredasAgua=$("#txtVeredasAguaRF_Cat").val();
    dataPost.txtSardinelAgua=$("#txtSardinelAguaRF_Cat").val();
    dataPost.txtBloquetasAgua=$("#txtBloquetasAguaRF_Cat").val();
    dataPost.txtNormalLAgua=$("#txtNormalLarAguaRF_Cat").val();
    dataPost.txtNormalAAgua=$("#txtNormalAncAguaRF_Cat").val();
    dataPost.txtNormalHAgua=$("#txtNormalAltAguaRF_Cat").val();
    dataPost.txtRocosoLAgua=$("#txtRocosoLarAguaRF_Cat").val();
    dataPost.txtRocosoAAgua=$("#txtRocosoAncAguaRF_Cat").val();
    dataPost.txtRocosoHAgua=$("#txtRocosoAltAguaRF_Cat").val();
    dataPost.txtSemiRocosoLAgua=$("#txtSemiRocosoLarAguaRF_Cat").val();
    dataPost.txtSemiRocosoAAgua=$("#txtSemiRocosoAncAguaRF_Cat").val();
    dataPost.txtSemiRocosoHAgua=$("#txtSemiRocosoAltAguaRF_Cat").val();
    dataPost.txtExcavacionAgua=$("#txtExcavacionAguaRF_Cat").val();
    dataPost.txtCamaApoyoAgua=$("#txtCamaApoyoAguaRF_Cat").val();
    dataPost.txtEliDesmonteAgua=$("#txtEliDesmonteAguaRF_Cat").val();
    
    dataPost.txtAsfaltoDesague=$("#txtAsfaltoDesagueRF_Cat").val();
    dataPost.txtConcretoDesague=$("#txtConcretoDesagueRF_Cat").val();
    dataPost.txtAsfaltoCalDesague=$("#txtAsfaltoCalDesagueRF_Cat").val();
    dataPost.txtVeredasDesague=$("#txtVeredasDesagueRF_Cat").val();
    dataPost.txtSardinelDesague=$("#txtSardinelDesagueRF_Cat").val();
    dataPost.txtBloquetasDesague=$("#txtBloquetasDesagueRF_Cat").val();
    dataPost.txtNormalLDesague=$("#txtNormalLarDesagueRF_Cat").val();
    dataPost.txtNormalADesague=$("#txtNormalAncDesagueRF_Cat").val();
    dataPost.txtNormalHDesague=$("#txtNormalAltDesagueRF_Cat").val();
    dataPost.txtRocosoLDesague=$("#txtRocosoLarDesagueRF_Cat").val();
    dataPost.txtRocosoADesague=$("#txtRocosoAncDesagueRF_Cat").val();
    dataPost.txtRocosoHDesague=$("#txtRocosoAltDesagueRF_Cat").val();
    dataPost.txtSemiRocosoLDesague=$("#txtSemiRocosoLarDesagueRF_Cat").val();
    dataPost.txtSemiRocosoADesague=$("#txtSemiRocosoAncDesagueRF_Cat").val();
    dataPost.txtSemiRocosoHDesague=$("#txtSemiRocosoAltDesagueRF_Cat").val();
    dataPost.txtExcavacionDesague=$("#txtExcavacionDesagueRF_Cat").val();
    dataPost.txtCamaApoyoDesague=$("#txtCamaApoyoDesagueRF_Cat").val();
    dataPost.txtEliDesmonteDesague=$("#txtEliDesmonteDesagueRF_Cat").val();

}
function faltaIngresarMaterialesAguaRF_Cat(tablaMateriales){
    var flag = true;
    for(var i in tablaMateriales){
        var cantidad = $(".txtCantidadAgua_RF_Cat").get(i).value;
        if(cantidad !=="" && cantidad!=="0"){
            flag = false;
            break;
        }
    }
    return flag;
}
function faltaIngresarMaterialesDesagueRF_Cat(tablaMateriales){
    var flag = true;
    for(var i in tablaMateriales){
        var cantidad = $(".txtCantidadDes_RF_Cat").get(i).value;
        if(cantidad !=="" && cantidad!=="0"){
            flag = false;
            break;
        }
    }
    return flag;
}
function retornarDatosMaterialesAgua(){
    var objMateriales=[];
    var obj=getListTabla("#tablaMatAguaRegFac_Cat");
    for(var i in obj){
        var cantidad = $(".txtCantidadAgua_RF_Cat").get(i).value;
        var idTipMate = $(".txtTipoMatAgua_RF_Cat").get(i).value;
        var idDiame = $(".txtDiametroMatAgua_RF_Cat").get(i).value;
        if(cantidad!==""){
            objMateriales.push({
                idMaterial : obj[i].idMaterial,
                idDiametro : idDiame,
                idTipoMaterial : idTipMate,
                cantidad : cantidad,
                idTipoServicio :"A"
            });
        }
    }
    return objMateriales;
}
function retornarDatosMaterialesDesague(){
    var objMateriales=[];
    var obj=getListTabla("#tablaMatDesagueRegFac_Cat");
    for(var i in obj){
        var cantidad = $(".txtCantidadDes_RF_Cat").get(i).value;
        var idTipMate = $(".txtTipoMatDes_RF_Cat").get(i).value;
        var idDiame = $(".txtDiametroMatDes_RF_Cat").get(i).value;
        if(cantidad!==""){
            objMateriales.push({
                idMaterial : obj[i].idMaterial,
                idDiametro : idDiame,
                idTipoMaterial : idTipMate,
                cantidad : cantidad,
                idTipoServicio :"D"
            });
        }
    }
    return objMateriales;
}   
function retornarDatosUnidUso(){
    var objUnidUso=[];
    var obj=getListTabla("#listUnidUsoRF_Cat");
    for(var i in obj){
        objUnidUso[i]={};
        objUnidUso[i].descripcion=obj[i].descripcion;
        objUnidUso[i].idCategoria=obj[i].idCategoria;
        objUnidUso[i].idciiu=obj[i].idciiu;
        objUnidUso[i].flagTemporal=obj[i].flagTemporal;
        objUnidUso[i].duracion=obj[i].flagTemporal?obj[i].duracion:-1;
    }
    return objUnidUso;
}
    
function getListTabla(listTabla){
    return jQuery(listTabla).getGridParam('data');
}
    
function agregarUnidUsoRF_Cat(){
    
    var checado=($("#chkUnidUsoTemRF_Cat").is(":checked")?true:false);
    $("#mensaRF_Cat").html("");
    var compUnidUsoRF_Cat = [ {
        id:"#txtUnidUsoRF_Cat",
        descripcion:"CATEGOR&Iacute;A"
    }, {
        id:"#txtdescUsoRF_Cat",
        descripcion:"DESCRIPCI&Oacute;N"
    }];
//    var idCategoria=$("#txtUnidUsoRF_Cat").val();
//    if(idCategoria == "3" || idCategoria == "4" || idCategoria == "5"|| idCategoria == "6"){
//        compUnidUsoRF_Cat.push({
//            id:"#txtciiuRF_Cat",
//            descripcion:"CIIU"
//        });
//    }
    if(checado){
        compUnidUsoRF_Cat.push({
            id:"#txtDurTemUniUsoR_Cat",
            descripcion:"DURACI&Oacute;N"
        });
    }
    var mensaje = evaluarCamposVacios(compUnidUsoRF_Cat);
    if($.trim(mensaje).length!==0){
        $("#mensaRF_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES UNIDAD DE USO: "+mensaje+"</span>");
    }
    else{
        var listUnidadUso=jQuery("#listUnidUsoRF_Cat").getGridParam('data');
        var filas=$("#listUnidUsoRF_Cat").jqGrid('getGridParam','reccount');
        if(flagTemp && filas>0||(checado && !flagTemp && filas>0)){
            if(checado && flagTemp)$("#mensaRF_Cat").html("<span class='lbFracaso'>SOLO PUEDE HABER UNA UNIDAD DE USO TEMPORAL."+mensaje+"</span>");
            else
            if(flagTemp)$("#mensaRF_Cat").html("<span class='lbFracaso'>NO PUEDE A&Ntilde;ADIR UNA UNIDAD DE USO, PORQUE EXISTE UNA TEMPORAL."+mensaje+"</span>");
            else $("#mensaRF_Cat").html("<span class='lbFracaso'>NO PUEDE A&Ntilde;ADIR UNA UNIDAD DE USO TEMPORAL CON UNA NO TEMPORAL."+mensaje+"</span>");
            gotoHead();
        }else{
            var arrayUnidUso ={};
            arrayUnidUso.id=getListTabla("#listUnidUsoRF_Cat").length;
            arrayUnidUso.descCategoria= $("#txtUnidUsoRF_Cat2").val();
            arrayUnidUso.idCategoria=$("#txtUnidUsoRF_Cat").val();
            arrayUnidUso.descripcion= $("#txtdescUsoRF_Cat").val().toUpperCase();
            arrayUnidUso.idciiu=$("#txtciiuRF_Cat").val();
            arrayUnidUso.ciiudescripcion= $("#txtciiuRF_Cat2").val().toUpperCase();
            arrayUnidUso.temporal="<input type='checkbox' "+ (checado?"checked='checked'":"") +" onClick='this.checked= !this.checked'>";
            arrayUnidUso.flagTemporal=(checado?true:false);
            arrayUnidUso.duracion=(checado? $("#txtDurTemUniUsoR_Cat").val():"--");
            arrayUnidUso.btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 id='btn_tbm_'"+arrayUnidUso.id+" class='btnTr'onclick='eliminarRegistroTablaRF_Cat(\u0022"+arrayUnidUso.id+"\u0022,\u0022listUnidUsoRF_Cat\u0022)' ><img src=\u0027resources/imagenes/delete_icon.png\u0027/></button>";
            $("#listUnidUsoRF_Cat").addRowData( arrayUnidUso.id,arrayUnidUso,"last");        
            $("#listUnidUsoRF_Cat").trigger('reloadGrid');
            flagTemp=(checado)?true:false;
            $("#txtUnidUsoRF_Cat").val("");
            $("#txtUnidUsoRF_Cat2").val("");
            $("#txtdescUsoRF_Cat").val("");
            $("#txtciiuRF_Cat").val("");
            $("#txtciiuRF_Cat2").val("");
            $("#txtDurTemUniUsoR_Cat").val("");
            //$("#lblUniUsoRF_cat").hide();
            //$("#txtDurTemUniUsoR_Cat").hide();
            $("#txtDurTemUniUsoR_Cat").attr('disabled',true);
            $("#chkUnidUsoTemRF_Cat").attr('checked',false);
            //$("#txtdescUsoRF_Cat").focus();
            $("#txtUnidUsoRF_Cat").focus();
        //}
        }
    }
}

function agregarMaterialRF_Cat(){
    $("#mensaRF_Cat").html("");
    var compMaterialesRF_Cat = [
    {
        id:"#txtIdTipoConexionRF_Cat",
        descripcion:"TIPO_SERVICIO"
    },
    {
        id:"#txtIdMaterialRF_Cat",
        descripcion:"MATERIAL"
    },
    {
        id:"#txtCantidadRF_Cat",
        descripcion:"CANTIDAD"
    }];
    var mensaje = evaluarCamposVacios(compMaterialesRF_Cat);
    if($.trim(mensaje).length!==0) {
        $("#txtIdMaterialRF_Cat").focus();
        $("#mensaRF_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES MATERIALES: "+mensaje+"</span>");
    }
    else{
        var select = ($.trim($("#txtIdMaterialRF_Cat").val())).concat("-"+$.trim($("#txtIdTipoConexionRF_Cat").val()));
        var tbMaterialesRep = getItemFromJQGRID("#listMaterialesRF_Cat", select);
        if(tbMaterialesRep!==null){
            $("#mensaRF_Cat").html("<span class='lbFracaso'>YA EXISTE UN MATERIAL '"+ tbMaterialesRep.descMaterial+ "' AGREGADO A LA TABLA</span>");
            return;
        } //si encontro
        var arrayMateriales ={};
        arrayMateriales.idMaterial=$.trim($("#txtIdMaterialRF_Cat").val());
        arrayMateriales.descMaterial= $("#txtDescMaterialRF_Cat").val();
        arrayMateriales.cantidad= $("#txtCantidadRF_Cat").val();
        arrayMateriales.descDiametro= $("#txtDiametroRF_Cat2").val();
        arrayMateriales.unidMedida= $("#txtTipoMaterialRF_Cat").val();
        arrayMateriales.idDiametro= $("#txtDiametroRF_Cat").val();
        arrayMateriales.idTipoServicio= $.trim($("#txtIdTipoConexionRF_Cat").val());
        arrayMateriales.descTipoServicio= $("#txtDescTipoConexionRF_Cat").val();
        arrayMateriales.idTipoMaterial= $("#txttipo_materialRF_Cat").val();
        arrayMateriales.descTipoMaterial= $("#txttipo_materialRF_Cat2").val();
        arrayMateriales.id= select;
        arrayMateriales.btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 id='btn_tbm_'"+arrayMateriales.id+" class='btnTr'onclick='eliminarRegistroTablaRF_Cat(\u0022"+arrayMateriales.id+"\u0022,\u0022listMaterialesRF_Cat\u0022)' ><img src=\u0027resources/imagenes/delete_icon.png\u0027/></button>";
        $("#listMaterialesRF_Cat").addRowData( arrayMateriales.id,arrayMateriales);
        $("#listMaterialesRF_Cat").trigger('reloadGrid');
        $(".rstMaterialesRF_Cat").not(".rstTipoConexRF_Cat").each(function (){
            $(this).val("");
        });
        $("#txtIdMaterialRF_Cat").focus();
    }
}

function eliminarRegistroTablaRF_Cat(id, listTabla){
    jQuery("#"+listTabla).delRowData(id);
    $("#"+listTabla).trigger('reloadGrid');
}
                
function iniciarFactibilidadRF_Cat(){
    limpiarComponentesRF_Cat();
    $(".rstFactAguaRF_Cat").each(function(){
        $(this).val("");
        $(this).attr("disabled", false);
    });
    $(".rstFactDesagueRF_Cat").each(function(){
        $(this).val("");
        $(this).attr("disabled", false);
    });
    $(".rstMaterialesRF_Cat").each(function (){
        $(this).val("");
    });
    $(".txtDatosTecnicosAguaRF_Cat").val("");
    $(".txtDatosTecnicosAguaRF_Cat").hide();
    $(".txtDatosTecnicosDesagueRF_Cat").val("");
    $(".txtDatosTecnicosDesagueRF_Cat").hide();
    
    $("#tabs_Reg_Fact_Cat").tabs( "select" , 0 );
    $("#tabs_Reg_Fact_Cat").tabs({
        disabled: [0,1,2,3,4,5]
    });
    $("#tabs_Materiales_Cat").tabs({
        disabled: []
    });
    $("#chkResFactibilidadAgua").attr("checked", false).attr("disabled", true);
    $("#chkResFactibilidadDesague").attr("checked", false).attr("disabled", true);
    $("#btnGuardarFactibilidadRF_Cat").button("option","disabled",true);
    $("#btnNuevaFactibilidadRF_Cat").button("option","disabled",true);
    $("#btnAtenderSolicitudRF_Cat").button("option","disabled",true);
    $("#btnImprimirRF_Cat").button("option","disabled",true);     
    $("#chkNoSolicitadoAguaRF_Cat").attr("checked",false);
    $("#chkNoSolicitadoDesagueRF_Cat").attr("checked",false);
    $("#divMensajeNoSolicitadoAguaRF_Cat").hide();
    $("#divMensajeNoSolicitadoDesagueRF_Cat").hide();
    $("#listMaterialesRF_Cat").clearGridData();
    $("#listMaterialesRF_Cat").trigger('reloadGrid');
    $("#listUnidUsoRF_Cat").clearGridData();
    $("#listUnidUsoRF_Cat").trigger('reloadGrid');
}

function buscarSolicitudRF_Cat(){
    iniciarFactibilidadRF_Cat();
    ajaxGeneral("buscarSolicitud_Fact.htm",  {
        numSolicitud:$("#txtNumSolicitudRF_Cat").val(),
        idAreaConsulta:AREA.COORDINACION_REDES
    },
    function(){
        $("#btnBuscarRF_Cat").button('option','disabled',true);
        $("#btnGuardarFactibilidadRF_Cat").button('option','disabled',true);
        $("#mensa2RF_Cat").text("");
        $("#rowEstablecimientoRF_Cat").hide();
        setMensaje("#mensaRF_Cat","BUSCANDO...",1);
        esConexionMasiva = false;
    }, function(datare){
        ejecutarSuccessDefault(datare, 
            function(mensaje, datare){
                var data=JSON.parse(datare);
                var datar=data.suministroHeader;
                croquis_vacio=data.croquisVacio;
                $("#mensaRF_Cat").html(mensaje);
                $("#lblNumSolicitudRF_Cat").val(datar.numSolicitud);
                $("#lblTipoUso_RF_Cat").val(datar.descTipoUsoT);
                $("#txtTipoEdi_RF_Cat").val(datar.descTipoEdificacionT);
                $("#lblTipoServicio").val(datar.descTipoServicio);
                $("#lblNombreCLienteRF_Cat").val(datar.nombreCliente);
                $("#lblDireccion_PredioRF_Cat").val(datar.direccionPredio);
                $("#hddNumInscripcionRF_Cat").val(datar.numInscripcion);
                $("#txtNumInscripcionRF_Cat").val((datar.numInscripcion !== 0)?datar.numInscripcion:'NO TIENE SUMINISTRO');
                $("#txtServExistRF_Cat").val(datar.descTipoServExist);
                $("#hddTipoFactibilidad").val(datar.tipoFactibilidad);
                $("#hddTipoServFactRF_Cat").val("0");
                $("#hddTipoConexionRF_Cat").val(datar.idTipoServicio);
                $("#txtHIdOrigenConexionFisicaAguaRF_Cat").val(datar.idOrigenConexionAguaT);
                $("#txtHIdOrigenConexionFisicaDesagueRF_Cat").val(datar.idOrigenConexionDesagueT);
                activarDesactivarCajasRazonFactibilidad(datar.idTipoServicio);
                activaCheckTabDatosCampo(datar.idTipoUsoT, datar.idTipoEdificacionT,datar.idConexionEspecialT);                
                if(datar.descripcionEstablecimiento!==null && $.trim(datar.descripcionEstablecimiento).length>0){
                    $("#lblEstablecimientoRF_Cat").val(datar.descripcionEstablecimiento);
                    $("#rowEstablecimientoRF_Cat").show();
                }
                $("#btnGuardarFactibilidadRF_Cat").button("option","disabled",false);
                $("#btnNuevaFactibilidadRF_Cat").button("option","disabled",false);
                $("#chkResFactibilidadAgua").attr("disabled",false);
                $("#chkResFactibilidadDesague").attr("disabled", false);
                esConexionMasiva = requiereMatAgua = requiereMatDes = datar.esConexionMasiva;
                switch(datar.idTipoServicio){
                    case "1":
                        $("#divConAguaRF_Cat").attr('class', "divSolicitadoRF_Cat");
                        $("#divConDesRF_Cat").attr('class', "divSolicitadoRF_Cat");
                        $("#chkResFactibilidadAgua").focus();
                        break;
                    case "2":
                        $("#divConAguaRF_Cat").attr('class',"divSolicitadoRF_Cat");
                        $("#divConDesRF_Cat").attr('class',"divNoSolicitadoRF_Cat");
                        if(datar.numInscripcion ===0 && datar.tipoFactibilidad!==0 && !esConexionMasiva){
                            $("#divMensajeNoSolicitadoDesagueRF_Cat").show();
                            $("#chkNoSolicitadoDesagueRF_Cat").attr("disabled", true);
                        }
                        $("#chkResFactibilidadAgua").focus();
                        break;
                    case "3":
                        $("#divConDesRF_Cat").attr('class',"divSolicitadoRF_Cat");
                        $("#divConAguaRF_Cat").attr('class',"divNoSolicitadoRF_Cat");
                        if(datar.numInscripcion ===0 && datar.tipoFactibilidad!==0 && !esConexionMasiva){
                            $("#divMensajeNoSolicitadoAguaRF_Cat").show();
                            $("#chkNoSolicitadoAguaRF_Cat").attr("disabled", true);
                        }
                        $("#cchkResFactibilidadDesague").focus();
                        break;
                    default:
                        $("#divConDesRF_Cat").attr('class',"divNoSolicitadoRF_Cat");
                        $("#divConAguaRF_Cat").attr('class',"divNoSolicitadoRF_Cat");
                }
                $(".divSolicitadoRF_Cat").show();
                $(".divNoSolicitadoRF_Cat").hide();
                FACTOR_CAMA_APOYO= data.factorCamaApoyoRelleno;
                FACTOR_ELIM_DESMONTE= data.factorEliminacionDesmonte;
            }, function(mensaje){
                $("#txtNumSolicitudRF_Cat").focus();
                $("#mensaRF_Cat").html(mensaje);
            }, function(mensaje){
                $("#txtNumSolicitudRF_Cat").focus();
                $("#mensaRF_Cat").html(mensaje);
            });
    }, 
    function(jqXHR, textStatus, mensaje){
        $("#mensaRF_Cat").html(mensaje);
    }, 
    function(){
        $("#btnBuscarRF_Cat").button("option","disabled",false); 
    });
}

function activarDesactivarCajasRazonFactibilidad(idTipoServicio){
    if(idTipoServicio=="1"){
        $("#txtrazonnegAguaRF_Cat").attr("disabled",false);
        $("#txtrazonnegDesagueRF_Cat").attr("disabled",false);
    }
    if(idTipoServicio=="2")$("#txtrazonnegAguaRF_Cat").attr("disabled",false);
    if(idTipoServicio=="3")$("#txtrazonnegDesagueRF_Cat").attr("disabled",false);
}

function activaCheckTabDatosCampo(idTipoUsoT,idTipoEdificacionT,idConexionEspecialT){
    mdch(".cls_casEsp_RF_Cat",false);
    switch(idConexionEspecialT){ //para casos especiales
        case "1":
            mdch("#chkNoDomestico_RF_Cat",true);
            break;
        case "2":
            mdch("#chkEdiProHor_RF_Cat",true);
            break;
        case "3":
            mdch("#chkIndep_RF_Cat",true);
            break;
        case "4":
            mdch("#chkSubDivPropiedad_RF_Cat",true);
            break;  
        case "5":
            mdch("#chkSolicita2ConexAMAs_RF_Cat",true);
            break;
        case "6":
            mdch("#chkAcumulacionPredios_RF_Cat",true);
            break;
        case "7":
            mdch("#chkAmpliacionDiaCon_RF_Cat",true);
            break;
        case "8":
            mdch("#chkReubicacionConex_RF_Cat",true);
            break;
        case "9":
            mdch("#chkPiletasPublicas_RF_Cat",true);
            break;
        case "10":
            mdch("#chkServicioTemporal_RF_Cat",true);
            break;
        case "11":
            mdch("#chkNuevasHabUrb_RF_Cat",true);
            break;
    }
//    if(idTipoUsoT!="1"){
//        $("#chkNoDomestico_RF_Cat").attr("checked",true);
//    } 
    switch(idTipoEdificacionT){
        case "1":
            $(".cls_casEsp_RF_Cat").attr("disabled", true);
            break;
        case "4":
            $("#chkIndep_RF_Cat").attr("checked",true);
            break;
        case "5":
            $("#chkSubDivPropiedad_RF_Cat").attr("checked",true);
            break;
        case "6":
            $("#chkAcumulacionPredios_RF_Cat").attr("checked",true);
            break;
        case "7":
            $("#chkSolicita2ConexAMAs_RF_Cat").attr("checked",true);
            break;
        case "8":
            $("#chkAmpliacionDiaCon_RF_Cat").attr("checked",true);
            break;        
 }

}
      
function cargaDiametroMaterialesRF_Cat(data){
    cargaDataAutoComp(data, "#txtDiametroRF_Cat", "#txtDiametroRF_Cat2", "#txtCantidadRF_Cat");
}
function cargaTipoMaterialesConexionAguaRF_Cat(data){    
    
    saltoSiguiente("#txtCanTuberiaAgua_RF_Cat", "#txtTipoMatTuberiaAgua_RF_Cat");
    saltoSiguiente("#txtCanAbrazAgua_RF_Cat", "#txtTipoMatAbrazAgua_RF_Cat");
    saltoSiguiente("#txtCanLLavCorpAgua_RF_Cat", "#txtTipoMatLLavCorpAgua_RF_Cat");
    saltoSiguiente("#txtCanMedidorAgua_RF_Cat", "#txtTipoMatMedidorAgua_RF_Cat");
    saltoSiguiente("#txtCanMarTapAgua_RF_Cat", "#txtTipoMatMarTapAgua_RF_Cat");
    saltoSiguiente("#txtCanCajMedAgua_RF_Cat", "#txtTipoMatCajMedAgua_RF_Cat");
    saltoSiguiente("#txtCanRacorAgua_RF_Cat", "#txtTipoMatRacorAgua_RF_Cat");
    saltoSiguiente("#txtCanUPRAgua_RF_Cat", "#txtTipoMatUPRAgua_RF_Cat");
    saltoSiguiente("#txtCanUniMixtasAgua_RF_Cat", "#txtTipoMatUniMixtasAgua_RF_Cat");
    saltoSiguiente("#txtCanLLavPasoAgua_RF_Cat", "#txtTipoMatLLavPasoAgua_RF_Cat");
    saltoSiguiente("#txtCanCinTeflonAgua_RF_Cat", "#txtCanPegamentoAgua_RF_Cat");
    saltoSiguiente("#txtCanPegamentoAgua_RF_Cat", "#txtCanCodoAgua_RF_Cat");    
    saltoSiguiente("#txtCanCodoAgua_RF_Cat", "#txtTipoMatCodoAgua_RF_Cat");
    saltoSiguiente("#txtCanCementoAgua_RF_Cat", "#txtCanArenaGruesaAgua_RF_Cat");
    saltoSiguiente("#txtCanArenaGruesaAgua_RF_Cat", "#txtCanPieChanAgua_RF_Cat");
    saltoSiguiente("#txtCanPieChanAgua_RF_Cat", "#txtCanPieChanAgua_RF_Cat");    
    
    cargaDataAutoComp(data, "#txtTipoMatTuberiaAgua_RF_Cat", "#txtDescTipoMatTuberiaAgua_RF_Cat", "#txtDiaTuberiaAgua_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatAbrazAgua_RF_Cat", "#txtDescTipoMatAbrazAgua_RF_Cat", "#txtDiaAbrazAgua_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatLLavCorpAgua_RF_Cat", "#txtDescTipoMatLLavCorpAgua_RF_Cat", "#txtDiaLLavCorpAgua_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatMedidorAgua_RF_Cat", "#txtDescTipoMatMedidorAgua_RF_Cat", "#txtDiaMedidorAgua_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatMarTapAgua_RF_Cat", "#txtDescTipoMatMarTapAgua_RF_Cat", "#txtDiaMarTapAgua_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatCajMedAgua_RF_Cat", "#txtDescTipoMatCajMedAgua_RF_Cat", "#txtDiaCajMedAgua_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatRacorAgua_RF_Cat", "#txtDescTipoMatRacorAgua_RF_Cat", "#txtDiaRacorAgua_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatUPRAgua_RF_Cat", "#txtDescTipoMatUPRAgua_RF_Cat", "#txtDiaUPRAgua_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatUniMixtasAgua_RF_Cat", "#txtDescTipoMatUniMixtasAgua_RF_Cat", "#txtDiaUniMixtasAgua_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatLLavPasoAgua_RF_Cat", "#txtDescTipoMatLLavPasoAgua_RF_Cat", "#txtDiaLLavPasoAgua_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatCinTeflonAgua_RF_Cat", "#txtDescTipoMatCinTeflonAgua_RF_Cat", "#txtDiaCinTeflonAgua_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatPegamentoAgua_RF_Cat", "#txtDescTipoMatPegamentoAgua_RF_Cat", "#txtDiaPegamentoAgua_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatCodoAgua_RF_Cat", "#txtDescTipoMatCodoAgua_RF_Cat", "#txtDiaCodoAgua_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatCementoAgua_RF_Cat", "#txtDescTipoMatCementoAgua_RF_Cat", "#txtDiaCementoAgua_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatArenaGruesaAgua_RF_Cat", "#txtDescTipoMatArenaGruesaAgua_RF_Cat", "#txtDiaArenaGruesaAgua_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatPieChanAgua_RF_Cat", "#txtDescTipoMatPieChanAgua_RF_Cat","#txtDiaPieChanAgua_RF_Cat",null,null,"3035");
}
function cargaTipoMaterialesConexionDesagueRF_Cat(data){
    
    saltoSiguiente("#txtCanTuberiaDes_RF_Cat", "#txtTipoMatTuberiaDes_RF_Cat");
    saltoSiguiente("#txtCanCachimbaDes_RF_Cat", "#txtTipoMatCachimbaDes_RF_Cat");
    saltoSiguiente("#txtCanAnillosDes_RF_Cat", "#txtTipoMatAnillosDes_RF_Cat");
    saltoSiguiente("#txtCanMarTapDes_RF_Cat", "#txtTipoMatMarTapDes_RF_Cat");
    saltoSiguiente("#txtCanCajRegDes_RF_Cat", "#txtTipoMatCajRegDes_RF_Cat");
    saltoSiguiente("#txtCanPegamentoDes_RF_Cat", "#txtCanAlambreDes_RF_Cat");    
    saltoSiguiente("#txtCanAlambreDes_RF_Cat", "#txtTipoMatAlambreDes_RF_Cat");
    saltoSiguiente("#txtCanYesoDes_RF_Cat", "#txtCanCementoDes_RF_Cat");
    saltoSiguiente("#txtCanCementoDes_RF_Cat", "#txtCanArenaGruesaDes_RF_Cat");
    saltoSiguiente("#txtCanArenaGruesaDes_RF_Cat", "#txtCanPiedraChancadaDes_RF_Cat");
    saltoSiguiente("#txtCanPiedraChancadaDes_RF_Cat", "#txtCanPiedraChancadaDes_RF_Cat");
    
    cargaDataAutoComp(data, "#txtTipoMatTuberiaDes_RF_Cat", "#txtDescTipoMatTuberiaDes_RF_Cat", "#txtDiaTuberiaDes_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatCachimbaDes_RF_Cat", "#txtDescTipoMatCachimbaDes_RF_Cat", "#txtDiaCachimbaDes_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatAnillosDes_RF_Cat", "#txtDescTipoMatAnillosDes_RF_Cat", "#txtDiaAnillosDes_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatMarTapDes_RF_Cat", "#txtDescTipoMatMarTapDes_RF_Cat", "#txtDiaMarTapDes_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatCajRegDes_RF_Cat", "#txtDescTipoMatCajRegDes_RF_Cat", "#txtDiaCajRegDes_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatPegamentoDes_RF_Cat", "#txtDescTipoMatPegamentoDes_RF_Cat", "#txtDiaPegamentoDes_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatAlambreDes_RF_Cat", "#txtDescTipoMatAlambreDes_RF_Cat", "#txtDiaAlambreDes_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatYesoDes_RF_Cat", "#txtDescTipoMatYesoDes_RF_Cat", "#txtDiaYesoDes_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatCementoDes_RF_Cat", "#txtDescTipoMatCementoDes_RF_Cat", "#txtDiaCementoDes_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatArenaGruesaDes_RF_Cat", "#txtDescTipoMatArenaGruesaDes_RF_Cat", "#txtDiaArenaGruesaDes_RF_Cat",null,null,"3035");
    cargaDataAutoComp(data, "#txtTipoMatPiedraChancadaDes_RF_Cat", "#txtDescTipoMatPiedraChancadaDes_RF_Cat","#txtDiaPiedraChancadaDes_RF_Cat",null,null,"3035");
}
function cargaDiametroMaterialesConexionAguaRF_Cat(data){
    cargaDataAutoComp(data, "#txtDiaTuberiaAgua_RF_Cat", "#txtDescDiaTuberiaAgua_RF_Cat", "#txtCanAbrazAgua_RF_Cat",null,null,"3015");
    cargaDataAutoComp(data, "#txtDiaAbrazAgua_RF_Cat", "#txtDescDiaAbrazAgua_RF_Cat", "#txtCanLLavCorpAgua_RF_Cat",null,null,"3015");
    cargaDataAutoComp(data, "#txtDiaLLavCorpAgua_RF_Cat", "#txtDescDiaLLavCorpAgua_RF_Cat", "#txtCanMedidorAgua_RF_Cat",null,null,"3015");
    cargaDataAutoComp(data, "#txtDiaMedidorAgua_RF_Cat", "#txtDescDiaMedidorAgua_RF_Cat", "#txtCanMarTapAgua_RF_Cat",null,null,"3015");
    cargaDataAutoComp(data, "#txtDiaMarTapAgua_RF_Cat", "#txtDescDiaMarTapAgua_RF_Cat", "#txtCanCajMedAgua_RF_Cat",null,null,"3015");
    cargaDataAutoComp(data, "#txtDiaCajMedAgua_RF_Cat", "#txtDescDiaCajMedAgua_RF_Cat", "#txtCanRacorAgua_RF_Cat",null,null,"3015");
    cargaDataAutoComp(data, "#txtDiaRacorAgua_RF_Cat", "#txtDescDiaRacorAgua_RF_Cat", "#txtCanUPRAgua_RF_Cat",null,null,"3015");
    cargaDataAutoComp(data, "#txtDiaUPRAgua_RF_Cat", "#txtDescDiaUPRAgua_RF_Cat", "#txtCanUniMixtasAgua_RF_Cat",null,null,"3015");
    cargaDataAutoComp(data, "#txtDiaUniMixtasAgua_RF_Cat", "#txtDescDiaUniMixtasAgua_RF_Cat", "#txtCanLLavPasoAgua_RF_Cat",null,null,"3015");
    cargaDataAutoComp(data, "#txtDiaLLavPasoAgua_RF_Cat", "#txtDescDiaLLavPasoAgua_RF_Cat", "#txtCanCinTeflonAgua_RF_Cat",null,null,"3015");
    cargaDataAutoComp(data, "#txtDiaCinTeflonAgua_RF_Cat", "#txtDescDiaCinTeflonAgua_RF_Cat", "#txtCanPegamentoAgua_RF_Cat",null,null,"3015");
    cargaDataAutoComp(data, "#txtDiaPegamentoAgua_RF_Cat", "#txtDescDiaPegamentoAgua_RF_Cat", "#txtCanCodoAgua_RF_Cat",null,null,"3015");
    cargaDataAutoComp(data, "#txtDiaCodoAgua_RF_Cat", "#txtDescDiaCodoAgua_RF_Cat", "#txtCanCementoAgua_RF_Cat",null,null,"3015");
    cargaDataAutoComp(data, "#txtDiaCementoAgua_RF_Cat", "#txtDescDiaCementoAgua_RF_Cat", "#txtCanArenaGruesaAgua_RF_Cat",null,null,"3015");
    cargaDataAutoComp(data, "#txtDiaArenaGruesaAgua_RF_Cat", "#txtDescDiaArenaGruesaAgua_RF_Cat", "#txtCanPieChanAgua_RF_Cat",null,null,"3015");
    cargaDataAutoComp(data, "#txtDiaPieChanAgua_RF_Cat", "#txtDescDiaPieChanAgua_RF_Cat",null,null,"3015");
}
function cargaDiametroMaterialesConexionDesagueRF_Cat(data){
    cargaDataAutoComp(data, "#txtDiaTuberiaDes_RF_Cat", "#txtDescDiaTuberiaDes_RF_Cat", "#txtCanCachimbaDes_RF_Cat",null,null,"3013");
    cargaDataAutoComp(data, "#txtDiaCachimbaDes_RF_Cat", "#txtDescDiaCachimbaDes_RF_Cat", "#txtCanAnillosDes_RF_Cat",null,null,"3013");
    cargaDataAutoComp(data, "#txtDiaAnillosDes_RF_Cat", "#txtDescDiaAnillosDes_RF_Cat", "#txtCanMarTapDes_RF_Cat",null,null,"3013");
    cargaDataAutoComp(data, "#txtDiaMarTapDes_RF_Cat", "#txtDescDiaMarTapDes_RF_Cat", "#txtCanCajRegDes_RF_Cat",null,null,"3013");
    cargaDataAutoComp(data, "#txtDiaCajRegDes_RF_Cat", "#txtDescDiaCajRegDes_RF_Cat", "#txtCanPegamentoDes_RF_Cat",null,null,"3013");
    cargaDataAutoComp(data, "#txtDiaPegamentoDes_RF_Cat", "#txtDescDiaPegamentoDes_RF_Cat", "#txtCanAlambreDes_RF_Cat",null,null,"3013");
    cargaDataAutoComp(data, "#txtDiaAlambreDes_RF_Cat", "#txtDescDiaAlambreDes_RF_Cat", "#txtCanYesoDes_RF_Cat",null,null,"3013");
    cargaDataAutoComp(data, "#txtDiaYesoDes_RF_Cat", "#txtDescDiaYesoDes_RF_Cat", "#txtCanCementoDes_RF_Cat",null,null,"3013");
    cargaDataAutoComp(data, "#txtDiaCementoDes_RF_Cat", "#txtDescDiaCementoDes_RF_Cat", "#txtCanArenaGruesaDes_RF_Cat",null,null,"3013");
    cargaDataAutoComp(data, "#txtDiaArenaGruesaDes_RF_Cat", "#txtDescDiaArenaGruesaDes_RF_Cat", "#txtCanPiedraChancadaDes_RF_Cat",null,null,"3013");
    cargaDataAutoComp(data, "#txtDiaPiedraChancadaDes_RF_Cat", "#txtDescDiaPiedraChancadaDes_RF_Cat",null,null,"3013");
}
    
function carga_tabla_MaterialesRF_Cat(){
    $("#divTablaMaterialesRF_Cat").html("<table id='listMaterialesRF_Cat' ></table><div id='plistMaterialesRF_Cat'></div>");
    jQuery("#listMaterialesRF_Cat").jqGrid({
        url:"clientArray",
        datatype: "local",
        height: 'auto',
        rowNum: 10,
        rownumbers : true, 
        width: 650, 
        rowList: [5,10],
        colNames:['id','IdMaterial','Cant.','Unid','Descripcion Material','idTipoMaterial','Tipo Material','idDiametro','Di&aacute;metro','idTipoServ','Servicio',"<img src=\u0027resources/imagenes/delete_icon.png\u0027/>"],
        colModel:[
        {
            name:'id', 
            index:'id',
            width:8, 
            align:'center' ,
            key:true,
            hidden:true
        },

        {
            name:'idMaterial', 
            index:'idMaterial',
            width:8, 
            align:'center', 
            hidden:true
        },

        {
            name:'cantidad', 
            index:'cantidad',
            align:'center',
            sorttype:"int",
            width:10
        },

        {
            name:'unidMedida', 
            index:'unidMedida',
            align:'center',
            width:10
        },

        {
            name:'descMaterial', 
            index:'descMaterial', 
            align:'center',
            width:45
        },

        {
            name:'idTipoMaterial', 
            index:'idTipoMaterial', 
            align:'center',
            width:50 ,
            hidden:true
        },

        {
            name:'descTipoMaterial',
            index:'descTipoMaterial', 
            width:20,
            align:'center'
        },

        {
            name:'idDiametro', 
            index:'idDiametro', 
            align:'center',
            width:50 ,
            hidden:true
        },

        {
            name:'descDiametro',
            index:'descDiametro', 
            width:15,
            align:'center'
        },

        {
            name:'idTipoServicio', 
            index:'idTipoServicio',
            width:20, 
            align:'center' ,
            hidden:true
        },

        {
            name:'descTipoServicio', 
            index:'descTipoServicio',
            width:30, 
            align:'center'
        },

        {
            name:'btnEliminar', 
            index:'btnEliminar', 
            width:10,
            align:'center'
        }],
        pager: "#plistMaterialesRF_Cat",
        viewrecords: true,
        sortname: 'descTipoServicio',
        caption:  "Tabla de Materiales"
    });
    $.addBtnImprimir("#listMaterialesRF_Cat");
} 
    
function carga_tabla_UnidUsoRF_Cat(){
    $("#divTablaUnidUsoRF_Cat").html("<table id='listUnidUsoRF_Cat' ></table><div id='plistUnidUsoRF_Cat'></div>");
    jQuery("#listUnidUsoRF_Cat").jqGrid({
        datatype: "local",
        height: 'auto',
        rowNum: 10,
        width: 700,
        rownumbers : true, 
        rowList: [5,10],
        colNames:['Id','IdCategoria','Categor\xcda','Descripci\xf3n Unid.Uso','IdCIIU','Descripci\xf3n CIIU','Temporal','flagTemporal','Duracion','<img src=\u0027resources/imagenes/delete_icon.png\u0027/>'],
        colModel:[
        {
            name:'id',
            index:'id', 
            align:'center', 
            width:10, 
            key:true, 
            hidden:true
        },

        {
            name:'idCategoria',
            index:'idCategoria',
            hidden:true,
            align:'center',
            width:10
        },

        {
            name:'descCategoria',
            index:'descCategoria',
            align:'center', 
            width:15
        },

        {
            name:'descripcion',
            index:'descripcion',
            align:'center',
            width:30
        },

        {
            name:'idciiu',
            index:'idciiu',
            align:'center', 
            width:30, 
            hidden:true
        },

        {
            name:'ciiudescripcion',
            index:'ciiu',
            align:'center',
            width:60
        },
        
        {
            name:'temporal',
            index:'temporal',
            align:'center',
            width:10
            
        },
        
        {
            name:'flagTemporal',
            index:'flagTemporal',
            width:10,
            hidden:true
        },
        
        {
            name:'duracion',
            index:'duracion',
            align:'center',
            width:10
            
        },

        {
            name:'btnEliminar',
            index:'btnEliminar',
            width:5,
            align:'center'
        }
        ],
        pager: "#plistUnidUsoRF_Cat",
        viewrecords: true,
        sortname: 'CATEGORIA',
        caption:  "Tabla de Unidades de Uso"
    });  
    $.addBtnImprimir("#listUnidUsoRF_Cat");
}

// METODOS GENERALIZADOS EN funcionesSisgeco.js
//                                                                                                
// function crearTablaTipoPavimentoRF_Cat(){
//    var c = ['Tipo de pavimento','M2','Tipo de pavimento', 'M2'];
//    var cm = [{
//        name:'tipoPavimentoAgua',
//        index:'tipoPavimentoAgua',
//        width:6,
//        sortable:false,
//        align:'center'      
//    },{
//        name:'m2agua',
//        index:'m2agua',
//        width:1,
//        sortable:false,
//        align:'center'
//    },{
//        name:'tipoPavimentoDesague',
//        index:'tipoPavimentoDesague',
//        width:6,
//        sortable:false,
//        align:'center'
//    },{
//        name:'m2desague',
//        index:'m2desague',
//        sortable:false,
//        width:1,
//        align:'center'
//    }];
//    tableToGrid("#tablaTipoPavimentoRF_Cat", {
//        colNames:c, 
//        colModel:cm, 
//        width:500,
//        //caption: 'Tipo de Pavimento',
//        height: 'auto', 
//        datatype: 'local', 
//        url: 'clientArray',
//        cellsubmit:'clientArray', 
//        rowNum: 10, 
//        //rowList: [10,15,20], 
//        viewrecords: true, 
//        viewGrid:true,        
//        hidegrid: false
//    //pager: pie
//    });
//    
//    insertarColumnaGrupoHeader("#tablaTipoPavimentoRF_Cat", creaArrayGroupHeader(["tipoPavimentoAgua", 2, "AGUA POTABLE"]));    
//    insertarColumnaGrupoHeader("#tablaTipoPavimentoRF_Cat", creaArrayGroupHeader(["tipoPavimentoDesague", 2, "ALCANTARILLADO"]));    
//}
//
//function crearTablaTipoTerrenoRF_Cat(){
//    var c = ['Tipo de Terreno','l(m)','a(m)','h(m)','Tipo de Terreno','l(m)','a(m)','h(m)'];
//    var cm = [{
//        name:'tipoTerrenoAgua',
//        index:'tipoTerrenoAgua',
//        width:3,
//        sortable:false,
//        align:'center'      
//    },{
//        name:'l(m)agua',
//        index:'l(m)agua',
//        width:1,    
//        sortable:false,
//        align:'center'
//    },{
//        name:'a(m)agua',
//        index:'a(m)agua',
//        width:1,
//        sortable:false,
//        align:'center'
//    },{
//        name:'h(m)agua',
//        index:'h(m)agua',
//        width:1,
//        sortable:false,
//        align:'center'
//    },{
//        name:'tipoTerrenoDesague',
//        index:'tipoTerrenoAgua',
//        width:3,
//        sortable:false,
//        align:'center'      
//    },{
//        name:'l(m)desague',
//        index:'l(m)desague',
//        width:1,
//        sortable:false,
//        align:'center'
//    },{
//        name:'a(m)desague',
//        index:'a(m)desague',
//        width:1,
//        sortable:false,
//        align:'center'
//    },{
//        name:'h(m)desague',
//        index:'h(m)desague',
//        width:1,
//        sortable:false,
//        align:'center'
//    }];
//    tableToGrid("#tablaTipoTerrenoRF_Cat", {
//        colNames:c, 
//        colModel:cm, 
//        width:500,
//        //caption: 'Tipo de Pavimento',
//        height: 'auto', 
//        datatype: 'local', 
//        url: 'clientArray',
//        cellsubmit:'clientArray', 
//        rowNum: 10, 
//        viewrecords: true, 
//        viewGrid:true,        
//        hidegrid: false
//    });
//}
//
//function crearTablaMovimientoTierrasRF_Cat(){
//    var c = ['Movimiento de Tierras','M3','Movimiento de Tierras', 'M3'];
//    var cm = [{
//        name:'movimientoTierraAgua',
//        index:'movimientoTierraAgua',
//        width:6,
//        sortable:false,
//        align:'center'      
//    },{
//        name:'m2agua',
//        index:'m2agua',
//        width:1,
//        sortable:false,
//        align:'center'
//    },{
//        name:'movimientoTierraDesague',
//        index:'movimientoTierraDesague',
//        width:6,
//        sortable:false,
//        align:'center'
//    },{
//        name:'m2desague',
//        index:'m2desague',
//        width:1,
//        sortable:false,
//        align:'center'
//    }];
//    tableToGrid("#tablaMovimientoTierrasRF_Cat", {
//        colNames:c, 
//        colModel:cm, 
//        width:500,
//        height: 'auto', 
//        datatype: 'local', 
//        url: 'clientArray',
//        cellsubmit:'clientArray', 
//        rowNum: 10, 
//        viewrecords: true, 
//        viewGrid:true,        
//        hidegrid: false
//    });
//}

 function crearTablaTipoPavimentoRF_Cat(){
    var c = ['Tipo de pavimento','M2','Tipo de pavimento', 'M2'];
    var cm = [{
        name:'tipoPavimentoAgua',
        index:'tipoPavimentoAgua',
        width:6,
        sortable:false,
        align:'center'      
    },{
        name:'m2agua',
        index:'m2agua',
        width:1,
        sortable:false,
        align:'center'
    },{
        name:'tipoPavimentoDesague',
        index:'tipoPavimentoDesague',
        width:6,
        sortable:false,
        align:'center'
    },{
        name:'m2desague',
        index:'m2desague',
        sortable:false,
        width:1,
        align:'center'
    }];
    tableToGrid("#tablaTipoPavimentoRF_Cat", {
        colNames:c, 
        colModel:cm, 
        width:500,
        //caption: 'Tipo de Pavimento',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        //rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,        
        hidegrid: false
    //pager: pie
    });
    
    insertarColumnaGrupoHeader("#tablaTipoPavimentoRF_Cat", creaArrayGroupHeader(["tipoPavimentoAgua", 2, "AGUA POTABLE"]));    
    insertarColumnaGrupoHeader("#tablaTipoPavimentoRF_Cat", creaArrayGroupHeader(["tipoPavimentoDesague", 2, "ALCANTARILLADO"]));    
}

function crearTablaTipoTerrenoRF_Cat(){
    var c = ['Tipo de Terreno','l(m)','a(m)','h(m)','Tipo de Terreno','l(m)','a(m)','h(m)'];
    var cm = [{
        name:'tipoTerrenoAgua',
        index:'tipoTerrenoAgua',
        width:3,
        sortable:false,
        align:'center'      
    },{
        name:'l(m)agua',
        index:'l(m)agua',
        width:1,    
        sortable:false,
        align:'center'
    },{
        name:'a(m)agua',
        index:'a(m)agua',
        width:1,
        sortable:false,
        align:'center'
    },{
        name:'h(m)agua',
        index:'h(m)agua',
        width:1,
        sortable:false,
        align:'center'
    },{
        name:'tipoTerrenoDesague',
        index:'tipoTerrenoAgua',
        width:3,
        sortable:false,
        align:'center'      
    },{
        name:'l(m)desague',
        index:'l(m)desague',
        width:1,
        sortable:false,
        align:'center'
    },{
        name:'a(m)desague',
        index:'a(m)desague',
        width:1,
        sortable:false,
        align:'center'
    },{
        name:'h(m)desague',
        index:'h(m)desague',
        width:1,
        sortable:false,
        align:'center'
    }];
    tableToGrid("#tablaTipoTerrenoRF_Cat", {
        colNames:c, 
        colModel:cm, 
        width:500,
        //caption: 'Tipo de Pavimento',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        viewrecords: true, 
        viewGrid:true,        
        hidegrid: false
    });
}

function crearTablaMovimientoTierrasRF_Cat(){
    var c = ['Movimiento de Tierras','M3','Movimiento de Tierras', 'M3'];
    var cm = [{
        name:'movimientoTierraAgua',
        index:'movimientoTierraAgua',
        width:6,
        sortable:false,
        align:'center'      
    },{
        name:'m2agua',
        index:'m2agua',
        width:1,
        sortable:false,
        align:'center'
    },{
        name:'movimientoTierraDesague',
        index:'movimientoTierraDesague',
        width:6,
        sortable:false,
        align:'center'
    },{
        name:'m2desague',
        index:'m2desague',
        width:1,
        sortable:false,
        align:'center'
    }];
    tableToGrid("#tablaMovimientoTierrasRF_Cat", {
        colNames:c, 
        colModel:cm, 
        width:500,
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        viewrecords: true, 
        viewGrid:true,        
        hidegrid: false
    });
}
//----------------------papu
function asignarEventosCajasDatosTecnicosFR_Cat(){
    saltoSiguiente("#txtAsfaltoAguaRF_Cat","#txtConcretoAguaRF_Cat");
    saltoSiguiente("#txtConcretoAguaRF_Cat","#txtAsfaltoCalAguaRF_Cat");
    saltoSiguiente("#txtAsfaltoCalAguaRF_Cat","#txtVeredasAguaRF_Cat");
    saltoSiguiente("#txtVeredasAguaRF_Cat","#txtSardinelAguaRF_Cat");
    saltoSiguiente("#txtSardinelAguaRF_Cat","#txtBloquetasAguaRF_Cat");
    saltoSiguiente("#txtBloquetasAguaRF_Cat","#txtAsfaltoDesagueRF_Cat",null,null,function(){
        if(valch("#chkResFactibilidadDesague")){
            $("#txtAsfaltoDesagueRF_Cat").focus();
        }else{
            var tipoTerrAgua = $("#txtIdTipoTerrenoCoaguaRF_Cat").val();
            switch(tipoTerrAgua){
                case TIPO_TERRENO.TERRENO_ROCOSO:
                    $("#txtRocosoLarAguaRF_Cat").focus();
                    break;
                case TIPO_TERRENO.TERRENO_SEMIROCOSO:
                    $("#txtSemiRocosoLarAguaRF_Cat").focus();
                    break;
                default:
                    $("#txtNormalLarAguaRF_Cat").focus();
            }
        }
    });
    
    saltoSiguiente("#txtAsfaltoDesagueRF_Cat","#txtConcretoDesagueRF_Cat");
    saltoSiguiente("#txtConcretoDesagueRF_Cat","#txtAsfaltoCalDesagueRF_Cat");
    saltoSiguiente("#txtAsfaltoCalDesagueRF_Cat","#txtVeredasDesagueRF_Cat");
    saltoSiguiente("#txtVeredasDesagueRF_Cat","#txtSardinelDesagueRF_Cat");
    saltoSiguiente("#txtSardinelDesagueRF_Cat","#txtBloquetasDesagueRF_Cat");    
    saltoSiguiente("#txtBloquetasDesagueRF_Cat","#txtNormalLarAguaRF_Cat",null,null,function(){
        if(valch("#chkResFactibilidadAgua")){
            var tipoTerrAgua = $("#txtIdTipoTerrenoCoaguaRF_Cat").val();
            switch(tipoTerrAgua){
                case TIPO_TERRENO.TERRENO_ROCOSO:
                    $("#txtRocosoLarAguaRF_Cat").focus();
                    break;
                case TIPO_TERRENO.TERRENO_SEMIROCOSO:
                    $("#txtSemiRocosoLarAguaRF_Cat").focus();
                    break;
                default:
                    $("#txtNormalLarAguaRF_Cat").focus();
            }
        }else{
            if(valch("#chkResFactibilidadDesague")){
                saltarSiguienteFactDesague();
            }
        }
    });
    
    saltoSiguiente("#txtNormalLarAguaRF_Cat","#txtNormalAncAguaRF_Cat");
    saltoSiguiente("#txtNormalAncAguaRF_Cat","#txtNormalAltAguaRF_Cat");
    saltoSiguiente("#txtNormalAltAguaRF_Cat","#txtNormalLarDesagueRF_Cat", null, null, function(){
        if(valch("#chkResFactibilidadDesague")){
            saltarSiguienteFactDesague();
        }else{
            $("#txtExcavacionAguaRF_Cat").focus();
        }
    });
    
    saltoSiguiente("#txtRocosoLarAguaRF_Cat","#txtRocosoAncAguaRF_Cat");
    saltoSiguiente("#txtRocosoAncAguaRF_Cat","#txtRocosoAltAguaRF_Cat");
    saltoSiguiente("#txtRocosoAltAguaRF_Cat","#txtNormalLarDesagueRF_Cat", null, null, function(){
        if(valch("#chkResFactibilidadDesague")){
            saltarSiguienteFactDesague();
        }else{
            $("#txtExcavacionAguaRF_Cat").focus();
        }
    });
    
    saltoSiguiente("#txtSemiRocosoLarAguaRF_Cat","#txtSemiRocosoAncAguaRF_Cat");
    saltoSiguiente("#txtSemiRocosoAncAguaRF_Cat","#txtSemiRocosoAltAguaRF_Cat");
    saltoSiguiente("#txtSemiRocosoAltAguaRF_Cat","#txtNormalLarDesagueRF_Cat", null, null, function(){
        if(valch("#chkResFactibilidadDesague")){
            saltarSiguienteFactDesague();
        }else{
            $("#txtExcavacionAguaRF_Cat").focus();
        }
    });
    
    saltoSiguiente("#txtNormalLarDesagueRF_Cat","#txtNormalAncDesagueRF_Cat");
    saltoSiguiente("#txtNormalAncDesagueRF_Cat","#txtNormalAltDesagueRF_Cat");
    saltoSiguiente("#txtNormalAltDesagueRF_Cat","#txtExcavacionDesagueRF_Cat");
    
    saltoSiguiente("#txtRocosoLarDesagueRF_Cat","#txtRocosoAncDesagueRF_Cat");
    saltoSiguiente("#txtRocosoAncDesagueRF_Cat","#txtRocosoAltDesagueRF_Cat");
    saltoSiguiente("#txtRocosoAltDesagueRF_Cat","#txtExcavacionDesagueRF_Cat");
    
    saltoSiguiente("#txtSemiRocosoLarDesagueRF_Cat","#txtSemiRocosoAncDesagueRF_Cat");
    saltoSiguiente("#txtSemiRocosoAncDesagueRF_Cat","#txtSemiRocosoAltDesagueRF_Cat");
    saltoSiguiente("#txtSemiRocosoAltDesagueRF_Cat","#txtExcavacionDesagueRF_Cat");
    
    saltoSiguiente("#txtExcavacionAguaRF_Cat","#txtCamaApoyoAguaRF_Cat");
    saltoSiguiente("#txtCamaApoyoAguaRF_Cat","#txtEliDesmonteAguaRF_Cat");
    saltoSiguiente("#txtEliDesmonteAguaRF_Cat","#txtExcavacionDesagueRF_Cat");
    
    saltoSiguiente("#txtExcavacionDesagueRF_Cat","#txtCamaApoyoDesagueRF_Cat");
    saltoSiguiente("#txtCamaApoyoDesagueRF_Cat","#txtEliDesmonteDesagueRF_Cat");
}

function saltarSiguienteFactDesague(){
    var tipoTerrDesague = $("#txtIdTipoTerrenoCodesaRF_Cat").val();
    switch(tipoTerrDesague){
        case TIPO_TERRENO.TERRENO_ROCOSO:
            $("#txtNormalLarDesagueRF_Cat").focus();
            break;
        case TIPO_TERRENO.TERRENO_SEMIROCOSO:
            $("#txtSemiRocosoLarDesagueRF_Cat").focus();
            break;
        default:
            $("#txtNormalLarDesagueRF_Cat").focus();
    }
}

function crearTablaMateriales_Cat(tabla){
    var c = ['IDMATERIAL','CANT.','UNID. MEDIDA','DESCRIPCI\xd3N', 'TIPO MATERIAL', "DI\xc1METRO"];
    var cm = [{
        name:'idMaterial',
        index:'idMaterial',
        width:1,
        hidden:true,
        align:'center'
    },{
        name:'cantidad',
        index:'cantidad',
        width:2,
        sortable:false,
        align:'center'
    },{
        name:'unidadDeMedida',
        index:'unidadDeMedida',
        width:2,
        sortable:false,
        align:'left'
    },{
        name:'descripcion',
        index:'descripcion',
        width:4,
        sortable:false,
        align:'left'
    },{
        name:'tipoMaterial',
        index:'tipoMaterial',
        width:5,
        sortable:false,
        align:'center'
    },{
        name:'diametro',
        index:'diametro',
        width:5,
        sortable:false,
        align:'center'
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:600,
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false
    });
}

function limpiarCroquis(){
    $("#div_croquis .objetocroquis").remove();
}
//function setEnableBusquedaSolicitudRF_Cat(b){
//    $("#txtNumSolicitudRF_Cat").attr('disabled',b);
//    adcoui("#btnBuscarRF_Cat", !b);    
//    $("#chkResFactibilidadAgua").attr("checked",b);
//    $("#chkResFactibilidadAgua").attr("disabled",!b);
//    if(b){
//        $("#tabs_Reg_Fact_Cat").tabs({
//                disabled : []
//            });
//        asignarValorAC("#txtIdEstadoConexCoaguaRF_Cat", "#txtDescEstadoConexCoaguaRF_Cat", 1);        
//    }else{
//        $("#tabs_Reg_Fact_Cat").tabs( "select" , 0 );
//        $("#tabs_Reg_Fact_Cat").tabs({
//                disabled : [0,1,2,3,4,5]
//            });
//        asignarValorAC("#txtIdEstadoConexCoaguaRF_Cat", "#txtDescEstadoConexCoaguaRF_Cat", 0);
//    }                
//} 
function requiereMaterialesAguaRF_Cat(){
    adco("#chkMaterialesAguaRegFac_cat", requiereMatAgua);
    mdch("#chkMaterialesAguaRegFac_cat", !requiereMatAgua);
    habilitarComponentesMatAguaRF_Cat(!requiereMatAgua);
}

function requiereMaterialesDesagueRF_Cat(){
    adco("#chkMaterialesDesagueRegFac_cat", requiereMatDes);
    mdch("#chkMaterialesDesagueRegFac_cat", !requiereMatDes);
    habilitarComponentesMatDesagueRF_Cat(!requiereMatDes);
}

function habilitarComponentesMatAguaRF_Cat(modo){
    adco(".txtCantidadAgua_RF_Cat", modo);
    adco(".txtTipoMatAgua_RF_Cat", modo);
    adco(".txtDiametroMatAgua_RF_Cat", modo);
}

function habilitarComponentesMatDesagueRF_Cat(modo){
    adco(".txtCantidadDes_RF_Cat", modo);
    adco(".txtTipoMatDes_RF_Cat", modo);
    adco(".txtDiametroMatDes_RF_Cat", modo);
}

function asignarOrigenConexionMasivaRF_Cat(idServicio, modo){
    if(esConexionMasiva){
        if(idServicio.toString() === TIPOSERVICIO.AGUA.toString()){
            cargaDataAutoComp(listaRF_Cat.listaOrigenConexionFisicaDatComp, "#txtIdOrigenConexionCoaguaRF_Cat", "#txtDescOrigenConexionCoaguaRF_Cat", "#txtIdTipoTerrenoCoaguaRF_Cat", function (idOrigen) {
                requiereMatAgua = idOrigen.toString() === ORIGEN_CONEXION_FISICA.VEGETATIVA_SERVICIO_DE_TERCEROS.toString();
                requiereMaterialesAguaRF_Cat(requiereMatAgua);
            });    
            asignarValorAC("#txtIdOrigenConexionCoaguaRF_Cat", "#txtDescOrigenConexionCoaguaRF_Cat", modo?$("#txtHIdOrigenConexionFisicaAguaRF_Cat").val():"");
            adco("#txtIdOrigenConexionCoaguaRF_Cat", !modo);
        }else if(idServicio.toString() === TIPOSERVICIO.DESAGUE.toString()){
            cargaDataAutoComp(listaRF_Cat.listaOrigenConexionFisicaDatComp , "#txtIdOrigenConexionCodesaRF_Cat", "#txtDescOrigenConexionCodesaRF_Cat", "#txtIdTipoDesagueCodesaRF_Cat", function(idOrigen){
                requiereMatDes = idOrigen.toString() === ORIGEN_CONEXION_FISICA.VEGETATIVA_SERVICIO_DE_TERCEROS.toString();
                requiereMaterialesDesagueRF_Cat(requiereMatDes);
            });
            asignarValorAC("#txtIdOrigenConexionCodesaRF_Cat", "#txtDescOrigenConexionCodesaRF_Cat", modo?$("#txtHIdOrigenConexionFisicaDesagueRF_Cat").val():"");
            adco("#txtIdOrigenConexionCodesaRF_Cat", !modo);
        }
    }else{
        cargaDataAutoComp($.grep(listaRF_Cat.listaOrigenConexionFisicaDatComp, function(origenConexion){
            return origenConexion.id.toString() === ORIGEN_CONEXION_FISICA.VEGETATIVA_SOLICITUD_DE_USUARIO.toString() || origenConexion.id.toString() === ORIGEN_CONEXION_FISICA.VEGETATIVA_SERVICIO_DE_TERCEROS.toString();
        }), "#txtIdOrigenConexionCoaguaRF_Cat", "#txtDescOrigenConexionCoaguaRF_Cat", "#txtIdTipoTerrenoCoaguaRF_Cat",function(idOrigen){
            requiereMatAgua = idOrigen.toString()===ORIGEN_CONEXION_FISICA.VEGETATIVA_SERVICIO_DE_TERCEROS.toString();
            requiereMaterialesAguaRF_Cat(requiereMatAgua);
        });
        cargaDataAutoComp($.grep(listaRF_Cat.listaOrigenConexionFisicaDatComp, function(origenConexion){
            return origenConexion.id.toString() === ORIGEN_CONEXION_FISICA.VEGETATIVA_SOLICITUD_DE_USUARIO.toString() || origenConexion.id.toString() === ORIGEN_CONEXION_FISICA.VEGETATIVA_SERVICIO_DE_TERCEROS.toString();
        }), "#txtIdOrigenConexionCodesaRF_Cat", "#txtDescOrigenConexionCodesaRF_Cat", "#txtIdTipoDesagueCodesaRF_Cat", function(idOrigen){
            requiereMatDes = idOrigen.toString()===ORIGEN_CONEXION_FISICA.VEGETATIVA_SERVICIO_DE_TERCEROS.toString(); 
            requiereMaterialesDesagueRF_Cat(requiereMatDes);
        });
    }
}
