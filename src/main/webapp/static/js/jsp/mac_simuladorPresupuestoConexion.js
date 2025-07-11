var listaSP_Mac;

function after_ready_mac_simuladorPresupuesto(lista) {
    crearComponentesSP_Mac();
    asignarEventosSP_Mac();
    iniciarSP_Mac(lista);    
}

function crearComponentesSP_Mac(){
    $("#btnGenerarSP_Mac").button();
    estilizaBoton("#btnGenerarSP_Mac", BTN.GENERAR);
    crearTablaTipoPavimento("#tablaTipoPavimentoSP_Mac"); // metodo generalizado en funcionesSisgeco.js
    crearTablaTipoTerreno("#tablaTipoTerrenoSP_Mac"); // metodo generalizado en funcionesSisgeco.js
    crearTablaMovimientoTierras("#tablaMovimientoTierrasSP_Mac"); // metodo generalizado en funcionesSisgeco.js
}

function asignarEventosSP_Mac(){
    $("#chkServicioAguaSP_Mac").click(function(){
       if($("#chkServicioAguaSP_Mac").is(':checked')){
           $(".txtDatosTecnicosAguaSP_Mac").val("");
           $(".txtDatosTecnicosAguaSP_Mac").attr("disabled", false);
       }else
           $(".txtDatosTecnicosAguaSP_Mac").attr("disabled", true);
    });
    $("#chkServicioDesagueSP_Mac").click(function(){
       if($("#chkServicioDesagueSP_Mac").is(':checked')){
           $(".txtDatosTecnicosDesagueSP_Mac").val("");
           $(".txtDatosTecnicosDesagueSP_Mac").attr("disabled", false);
       }else
           $(".txtDatosTecnicosDesagueSP_Mac").attr("disabled", true);
    });
    
    saltoSiguiente("#txtlongredAguaSP_Mac", "#txtIdOrigenConexionCodesaSP_Mac");
    $("#btnGenerarSP_Mac").click(function(){        
        verificarDatosSP_Mac();
    });
}

function iniciarSP_Mac(lista){
    this.listaSP_Mac=lista;
    //cargaDataAutoComp(lista.listaTipoServicio, "#txtIdTipoServicioSP_Mac", "#txtDescTipoServicioSP_Mac", "#btnGenerarSP_Mac", null, null, "3006");
    var listaOrigenConexionFisicaFiltro = lista.listaOrigenConexionFisica.slice(0,3);
    cargaDataAutoComp(listaOrigenConexionFisicaFiltro, "#txtIdOrigenConexionCoaguaSP_Mac", "#txtDescOrigenConexionCoaguaSP_Mac", "#txtIdDiametroCoaguaSP_Mac", null);
    cargaDataAutoComp(listaOrigenConexionFisicaFiltro, "#txtIdOrigenConexionCodesaSP_Mac", "#txtDescOrigenConexionCodesaSP_Mac", "#txtIdDiametroCodesaSP_Mac", null);
    cargaDataAutoComp(lista.listaDiametroConagua , "#txtIdDiametroCoaguaSP_Mac", "#txtDescDiametroCoaguaSP_Mac", "#txtIdDiametroRedConaguaSP_Mac", null, null, "3015");    
    cargaDataAutoComp(lista.listaDiametroCondesa , "#txtIdDiametroCodesaSP_Mac", "#txtDescDiametroCodesaSP_Mac", "#txtIdDiametroRedCondesaSP_Mac", null, null,"3013");    
    cargaDataAutoComp(lista.listaDiametroRedConagua , "#txtIdDiametroRedConaguaSP_Mac", "#txtDescDiametroResConaguaSP_Mac", "#txtIdTipoTerrenoCoaguaSP_Mac",null,null,"3029");        
    cargaDataAutoComp(lista.listaDiametroRedCondesa , "#txtIdDiametroRedCondesaSP_Mac", "#txtDescDiametroRedCondesaSP_Mac", "#txtIdTipoTerrenoCodesaSP_Mac",null,null,"3030");    
    cargaDataAutoComp(listaSP_Mac.listaTipoTerreno , "#txtIdTipoTerrenoCoaguaSP_Mac", "#txtDescTipoTerrenoCodesaSP_Mac", "#txtlongredAguaSP_Mac",function(idTipoTerreno){
        habilitarAguaTipoTerreno(idTipoTerreno, ".txtDatosTecnicosAguaTipoTerrenoNormalSP_Mac", ".txtDatosTecnicosAguaTipoTerrenoRocosoSP_Mac", ".txtDatosTecnicosAguaTipoTerrenoSemiRocosoSP_Mac", ".txtAguaMovimientoTierraSP_Mac");
    }, null, "3036");
    cargaDataAutoComp(listaSP_Mac.listaTipoTerreno , "#txtIdTipoTerrenoCodesaSP_Mac", "#txtDescTipoTerrenoCodesaSP_Mac", "#txtlongredDesagueSP_Mac",function(idTipoTerreno){
        habilitarDesagueTipoTerreno(idTipoTerreno, ".txtDatosTecnicosDesagueTipoTerrenoNormalSP_Mac", ".txtDatosTecnicosDesagueTipoTerrenoRocosoSP_Mac", ".txtDatosTecnicosDesagueTipoTerrenoSemiRocosoSP_Mac", ".txtDesagueMovimientoTierraSP_Mac");
    }, null, "3036");
    
    $(".txtDatosTecnicosAguaSP_Mac").val("");
    $(".txtDatosTecnicosAguaSP_Mac").attr("disabled", true);
    
    $(".txtDatosTecnicosDesagueSP_Mac").val("");
    $(".txtDatosTecnicosDesagueSP_Mac").attr("disabled", true);
}

function verificarDatosSP_Mac(){             
    
    $("#mensajeSP_Mac").html("");
    var idTipoServicio =  ($("#chkServicioAguaSP_Mac").is(":checked") && $("#chkServicioDesagueSP_Mac").is(":checked")) ? "3" : ($("#chkServicioAguaSP_Mac").is(":checked") ? "1" : "2");
    var idTipoServFact = $("#hddTipoServFactRF_Cat").val();       
    var idEstadoConexionAgua =$.trim($("#txtIdEstadoConexCoaguaRF_Cat").val());
    var idEstadoConexionDesague =$.trim($("#txtIdEstadoConexCodesaRF_Cat").val());
    var compFact =[];
    
    switch(idTipoServicio){
        case "1": {
            compFact=compFact.concat(retornaCompAguaRF_Cat());
            compFact=compFact.concat(retornaCompDesagueRF_Cat());
            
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
    
    var mensaje = evaluarCamposVacios(compFact);
    if($.trim(mensaje).length!==0 ){ // || verificarLongitudesConexionRedRF_Cat("#txtlongredAguaSP_Mac","#txtlongAguaSolicRF_Cat")||verificarLongitudesConexionRedRF_Cat("#txtlongredDesagueRF_Cat","#txtlongDesaSolicRF_Cat")){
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
                    if(faltaIngresarMaterialesAguaRF_Cat(listMaterialesAgua)){
                        $("#mensaRF_Cat").html("<span class='lbFracaso'>MATERIALES DE CONEXI\xd3N: FALTA AGREGAR MATERIALES PARA CONEXI&Oacute;N DE AGUA</span>");
                        gotoHead();
                        return;
                    }
                }
            }
            if(idTipoServFact === TIPOSERVICIO.AGUA_DESAGUE || idTipoServFact=== TIPOSERVICIO.DESAGUE ){
                if(valch("#chkMaterialesDesagueRegFac_cat")){
                    if(faltaIngresarMaterialesDesagueRF_Cat(listMaterialesDesague)){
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
        mensaje='';
        if($("#hddTipoFactibilidad").val()!=="0"){
            if(($("#chkResFactibilidadAgua").is(":checked")||$("#chkResFactibilidadDesague").is(":checked")) && !esConexionMasiva){
                //validar que tipo de pavimento de agua y/o desague sea autoexcluyente
                /* SE QUITÓ ESTA VALIDACIÓN PORQUE SI DEBE PERMITIR INGRESAR MAS DE UN TIPO DE PAVIMENTO
                var contAgua=0,contDesague=0;
                $('#tablaTipoPavimentoRF_Cat tbody tr').each(function(index){
                    var textoAgua=$(this).find('td').eq(1).find('input').val();
                    var textoDesague=$(this).find('td').eq(3).find('input').val();
                    if(index>0){
                        if(textoAgua!==''){
                            contAgua++;
                        }
                        if(textoDesague!==''){
                            contDesague++;
                        }
                    }
                });
                */            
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
                    mensaje+='Tipo de Terreno,';
                }else{
                    if($("#chkResFactibilidadAgua").is(":checked")){
//                        if(contAgua===0){
//                            mensaje+='Debe Escribir al menos un Tipo de Pavimento Agua,';
//                        }else 
                        /*if(contAgua>1){
                            mensaje+='Debe Escribir s&oacute;lo un Tipo de Pavimento Agua,';
                        }*/                    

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
                    if($("#chkResFactibilidadDesague").is(":checked")){
//                        if(contDesague===0){
//                            mensaje+='Debe Escribir al menos un Tipo de Pavimento Desague,';
//                        }else
                        /*if(contDesague>1){
                            mensaje+='Debe Escribir s&oacute;lo un Tipo de Pavimento Desague,';
                        }*/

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
       
        $("#dialog-ConfirmaGuardarRF_Cat").dialog("open"); 
    }
}

function retornaCompAguaSP_Mac(){
    var comp = [
    {
        id:"#txtIdOrigenConexionCoaguaSP_Mac",
        descripcion:"ORIGEN_CONEXI&Oacute;N_AGUA"
    },
    {
        id:"#txtIdDiametroCoaguaSP_Mac",
        descripcion:"DI&Aacute;METRO_CONEXI&Oacute;N_AGUA"
    },
    {
        id:"#txtIdDiametroRedConaguaSP_Mac",
        descripcion:"DI&Aacute;METRO_RED_AGUA"
    },
    {
        id:"#txtIdTipoTerrenoCoaguaSP_Mac",
        descripcion:"TIPO_TERRENO_AGUA"
    },
    {
        id:"#txtlongredAguaSP_Mac",
        descripcion:"LONG.AGUA"
    }   
    ];
    return  comp;
}
