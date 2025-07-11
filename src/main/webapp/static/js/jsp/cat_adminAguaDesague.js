/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

var listasAAD_Cat;
var AGUA_DESAGUE = 1;
var AGUA = 2;
var DESAGUE = 3;

function inicia_cat_adminAguaDesague(listas){    
    listasAAD_Cat = listas;
    crearComponentesAAD_Cat();
    asignarEventosAAD_Cat();        
    reiniciarAAD_Cat();
    
}

function reiniciarAAD_Cat(){
    $('#tabs_AdAguaDesague').crearTabs();
    $("#tabs_AdAguaDesague").css("display", "block");
    $("#tabs_AdAguaDesague").find(":input").val("");
    $("#tabs_AdAguaDesague").find(":input").attr("disabled", true);
    $("#divDatosAAD_Cat").find(":input").val("");
    
    setMensaje("#mensajeAAD_Cat", "INGRESE NUMERO DE INSCRIPCION", 1);
    adcoui("#btnNuevoAAD_Cat", false);
    adcoui("#btnAceptarAAD_Cat", false);
    adcoui("#btnBuscarAAD_Cat", true);
    $("#txtNumInscripcionAAD_Cat").removeAttr("disabled");
    $("#txtNumInscripcionAAD_Cat").val("");
    $("#txtNumInscripcionAAD_Cat").focus();
    $("#tabs_AdAguaDesague").tabs('select',0); 
    gotoHead();
    
}

function crearComponentesAAD_Cat(){
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaNuevoAAD_Cat",null,function(){
        reiniciarAAD_Cat();
    }, null, "&#191;DESEA RECARGAR PARA BUSCAR CONEXIONES DE UN NUEVO SUMINISTRO?");    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarAAD_Cat", null,
        function(){
            $("#dialog-ConfirmaGuardarAAD_Cat").dialog("close");
            actualizarConexioneAAD_Cat();
        },null,"&#191;ESTA SEGURO QUE DESEA ACTUALIZAR?");
    
    $("#btnBuscarAAD_Cat").button();     
    $("#btnAceptarAAD_Cat").button();         
    $("#btnNuevoAAD_Cat").button();    
    
    estilizaBoton("#btnNuevoAAD_Cat", BTN.NUEVO);
    estilizaBoton("#btnBuscarAAD_Cat", BTN.BUSCAR);
    estilizaBoton("#btnAceptarAAD_Cat", BTN.EDITAR);
    
    cargaDataAutoComp(listasAAD_Cat.listaSituacionAguaDatComp, "#txtIdSituacionAAAD_Cat", "#txtDescSituacionAAAD_Cat","#txtIdMaterialAAAD_Cat", null,null, "3003");
    cargaDataAutoComp(listasAAD_Cat.listaCaracConexAguaDatComp, "#txtIdCaracteristicaAAAD_Cat", "#txtDescCaracteristicaAAAD_Cat","#txtIdDiametroRedAAAD_Cat",null, null, "3021");
    cargaDataAutoComp(listasAAD_Cat.listaMaterialConaguaDatComp, "#txtIdMaterialAAAD_Cat", "#txtDescMaterialAAAD_Cat","#txtIdSectorAAAD_Cat", null,null, "3011");
    cargaDataAutoComp(listasAAD_Cat.listaDiametroRedConAguaDatComp, "#txtIdDiametroRedAAAD_Cat", "#txtDescDiametroRedAAAD_Cat","#txtIdMaterialCajaAAAD_Cat",null, null, "3029");        
    cargaDataAutoComp(listasAAD_Cat.listaMaterialCajaAguaDatComp, "#txtIdMaterialCajaAAAD_Cat", "#txtDescMaterialCajaAAAD_Cat","#txtIdUbicacionCajaAAAD_Cat",null, null, "3024");
    cargaDataAutoComp(listasAAD_Cat.listaUbicacionCajaAguaDatComp, "#txtIdUbicacionCajaAAAD_Cat", "#txtDescUbicacionCajaAAAD_Cat","#txtIdTipoAbasAAAD_Cat",null, null, "3026");
    cargaDataAutoComp(listasAAD_Cat.listaMarcoTapaAguaDatComp, "#txtIdMarcoTapaAAAD_Cat", "#txtDescMarcoTapaAAAD_Cat","#txtIdEntidadAAAD_Cat", null,null, "3037");
    cargaDataAutoComp(listasAAD_Cat.listaDiametroConAguaDatComp, "#txtIdDiametroAAAD_Cat", "#txtDescDiametroAAAD_Cat","#txtIdMaterialAAAD_Cat", null,null, "3015");
    cargaDataAutoComp(listasAAD_Cat.listaTipoAbasteAguaDatComp, "#txtIdTipoAbasAAAD_Cat", "#txtDescTipoAbasAAAD_Cat","#txtIdMarcoTapaAAAD_Cat", null,null, "3012");
    cargaDataAutoComp(listasAAD_Cat.listaEntidadesEjecutorasDatComp, "#txtIdEntidadAAAD_Cat", "#txtDescEntidadAAAD_Cat","#txtIdOrigenConexionAAAD_Cat", null,null, "3028");
    cargaDataAutoComp(listasAAD_Cat.listaOrigenConexionFisicaDatComp, "#txtIdOrigenConexionAAAD_Cat", "#txtDescOrigenConexionAAAD_Cat","#txtIdSituacionCajaAguaAAAD_Cat",null, null, "3038");
    cargaDataAutoComp(listasAAD_Cat.listaSituacionCajaAguaDatComp, "#txtIdSituacionCajaAguaAAAD_Cat", "#txtDescSituacionCajaAguaAAAD_Cat","#txtIdLongitudAAAD_Cat",null, null, "9063");
    
    cargaDataAutoComp(listasAAD_Cat.listaSituacionAguaDatComp, "#txtIdSituacionDAAD_Cat", "#txtDescSituacionDAAD_Cat","#txtIdDiametroDAAD_Cat",null, null, "3003");
    cargaDataAutoComp(listasAAD_Cat.listaCaracConexDesagueDatComp, "#txtIdCaracteristicaDAAD_Cat", "#txtDescCaracteristicaDAAD_Cat","#txtIdDiametroRedDAAD_Cat", null,null, "3022");
    cargaDataAutoComp(listasAAD_Cat.listaMaterialDesagueDatComp, "#txtIdMaterialDAAD_Cat", "#txtDescMaterialDAAD_Cat","#txtIdSectorDAAD_Cat", null,null, "3014");
    cargaDataAutoComp(listasAAD_Cat.listaDiametroRedConDesaDatComp, "#txtIdDiametroRedDAAD_Cat", "#txtDescDiametroRedDAAD_Cat","#txtIdMaterialCajaDAAD_Cat", null,null, "3030");        
    cargaDataAutoComp(listasAAD_Cat.listaMaterialCajaDesagueDatComp, "#txtIdMaterialCajaDAAD_Cat", "#txtDescMaterialCajaDAAD_Cat","#txtIdUbicacionCajaDAAD_Cat", null,null, "3025");
    cargaDataAutoComp(listasAAD_Cat.listaUbicacionCajaDesagueDatComp, "#txtIdUbicacionCajaDAAD_Cat", "#txtDescUbicacionCajaDAAD_Cat","#txtIdTipoDesechoDAAD_Cat",null, null, "3027");
    cargaDataAutoComp(listasAAD_Cat.listaDiametroConDesaDatComp, "#txtIdDiametroDAAD_Cat", "#txtDescDiametroDAAD_Cat","#txtIdMaterialDAAD_Cat",null, null, "3013");
    cargaDataAutoComp(listasAAD_Cat.listaTipoAbasteDesagueDatComp, "#txtIdTipoDesagueDAAD_Cat", "#txtDescTipoDesagueDAAD_Cat","#txtIdEntidadDAAD_Cat",null, null, "3023");
    cargaDataAutoComp(listasAAD_Cat.listaTipoDesagueDatComp, "#txtIdTipoDesechoDAAD_Cat", "#txtDescTipoDesechoDAAD_Cat","#txtIdTipoDesagueDAAD_Cat",null, null, "3031");
    cargaDataAutoComp(listasAAD_Cat.listaEntidadesEjecutorasDatComp, "#txtIdEntidadDAAD_Cat", "#txtDescEntidadDAAD_Cat","#txtIdOrigenConexionDAAD_Cat",null, null, "3028");
    cargaDataAutoComp(listasAAD_Cat.listaOrigenConexionFisicaDatComp, "#txtIdOrigenConexionDAAD_Cat", "#txtDescOrigenConexionDAAD_Cat","#txt_marco_tapa_agua_desague_SD_Cat", null,null, "3038");
    cargaDataAutoComp(listasAAD_Cat.listaMarcoTapa, "#txt_marco_tapa_agua_desague_SD_Cat", "#txt_marco_tapa_agua_desague_desc_SD_Cat","#txtEstadoAguaCajaDesagueADISD_Cat", null,null, "3037");
    cargaDataAutoComp(listasAAD_Cat.listaEstado, "#txtEstadoAguaCajaDesagueADISD_Cat", "#txtEstadoCajaAguaDesagueDescADISD_Cat","#txt_tipo_caja_desague_SD_Cat", null,null, "3041");
    cargaDataAutoComp(listasAAD_Cat.listaTipoCaja, "#txt_tipo_caja_desague_SD_Cat", "#txt_tipo_caja_desc_desague_SD_Cat","#txtIdLongitudDAAD_Cat", null,null, "3042");
}

function asignarEventosAAD_Cat(){
 
    saltoSiguiente("#txtNumInscripcionAAD_Cat", "#btnBuscarAAD_Cat", 'num');
    buscaEscogeSuministro({
        input:'#txtNumInscripcionAAD_Cat',
        btn:'#btnBuscarAAD_Cat'
    });
    saltoSiguiente("#txtIdLongitudDAAD_Cat", "#txtdistanciaCajaIzquierdaDerechaDAAD_Cat");
    saltoSiguiente("#txtdistanciaCajaIzquierdaDerechaDAAD_Cat", "#txtdistanciaCajaDentroFueraDAAD_Cat");
    saltoSiguiente("#txtdistanciaCajaDentroFueraDAAD_Cat", "#txtdistanciaCajaAlPredioDAAD_Cat");
    saltoSiguiente("#txtdistanciaCajaAlPredioDAAD_Cat", "#txtNumPapeletaInscripcionDASS_Cat");
    saltoSiguiente("#txtNumPapeletaInscripcionDASS_Cat", "#btnAceptarAAD_Cat");
    
    saltoSiguiente("#txtIdLongitudAAAD_Cat", "#txtdistanciaCajaIzquierdaDerechaAAAD_Cat");
    saltoSiguiente("#txtdistanciaCajaIzquierdaDerechaAAAD_Cat", "#txtdistanciaCajaDentroFueraAAAD_Cat");
    saltoSiguiente("#txtdistanciaCajaDentroFueraAAAD_Cat", "#txtdistanciaCajaAlPredioAAAD_Cat");
    saltoSiguiente("#txtdistanciaCajaAlPredioAAAD_Cat", "#txtNumPapeletaInscripcionAAAD_Cat");
    saltoSiguiente("#txtNumPapeletaInscripcionAAAD_Cat", "#btnAceptarAAD_Cat");
    
    $("#btnNuevoAAD_Cat").click(function(){
        $("#dialog-ConfirmaNuevoAAD_Cat").dialog("open");
    });
    
    $("#btnBuscarAAD_Cat").click(function(){
        if(trim($("#txtNumInscripcionAAD_Cat").val()) != ''){
            $("#btnBuscarAAD_Cat").blur();            
            $("#btnNuevoAAD_Cat").button("option","disabled",true);
            var numInscripcion = trim($("#txtNumInscripcionAAD_Cat").val());
            muestraSuministroAAD_Cat(numInscripcion);            
            
        }
        else if(!isNumeric($("#txtNumInscripcionAAD_Cat").val())){                
            $("#mensajeAAD_Cat").html("<span class='lbFracaso'>NUMERO DE INSCRIPCION DEBE SER NUMERO</span>");
            $("#txtNumInscripcionAAD_Cat").focus();
        }
        else{
            $("#mensajeAAD_Cat").html("<span class='lbFracaso'>INGRESE NUMERO INSCRIPCION</span>");
            $("#txtNumInscripcionAAD_Cat").focus();
        }
        
    });
    
    $("#btnAceptarAAD_Cat").click(function(){
        var idServicio = $("#idServicio").val();
        if(trim($("#txtNumInscripcionAAD_Cat").val()) == ''){
            $("#mensajeAAD_Cat").html("<span class='lbFracaso'>INGRESE NUMERO INSCRIPCION</span>");
        }
        else if(!evaluaCamposAAD_Cat(idServicio)){
            $("#dialog-ConfirmaGuardarAAD_Cat").dialog("open");
        }
    });
}

function actualizarConexioneAAD_Cat(){
    var idServicio = $("#idServicio").val();
    var dataAgua = new Object();
    dataAgua.numInscripcion = $("#txtnum_inscripcionAAD_Cat").val();
    dataAgua.numSector = $("#txtIdSectorAAAD_Cat").val();
    dataAgua.idSituacion = $("#txtIdSituacionAAAD_Cat").val();
    dataAgua.idCaracteristica = $("#txtIdCaracteristicaAAAD_Cat").val();
    dataAgua.idMaterial = $("#txtIdMaterialAAAD_Cat").val();
    dataAgua.idDiametroRed = $("#txtIdDiametroRedAAAD_Cat").val();
    dataAgua.idLongitud = $("#txtIdLongitudAAAD_Cat").val();
    dataAgua.idMaterialCaja = $("#txtIdMaterialCajaAAAD_Cat").val();
    dataAgua.idUbicacionCaja = $("#txtIdUbicacionCajaAAAD_Cat").val();
    dataAgua.idDiametro = $("#txtIdDiametroAAAD_Cat").val();
    dataAgua.idTipoAbas = $("#txtIdTipoAbasAAAD_Cat").val();
    dataAgua.idEntidad = $("#txtIdEntidadAAAD_Cat").val();
    dataAgua.idMarcoTapa= $("#txtIdMarcoTapaAAAD_Cat").val();
    dataAgua.idOrigenConexionFisica= $("#txtIdOrigenConexionAAAD_Cat").val();
    dataAgua.idSituacionCajaAgua= $("#txtIdSituacionCajaAguaAAAD_Cat").val();
    dataAgua.distanciaCajaAguaIzquierdaDerecha =$("#txtdistanciaCajaIzquierdaDerechaAAAD_Cat").val();
    dataAgua.distanciaCajaAguaDentroFuera =$("#txtdistanciaCajaDentroFueraAAAD_Cat").val();
    dataAgua.distanciaCajaAguaAlPredio =$("#txtdistanciaCajaAlPredioAAAD_Cat").val();
    dataAgua.numPapeletaInscripcion=$("#txtNumPapeletaInscripcionAAAD_Cat").val();
    var dataDesague = new Object();
    dataDesague.numInscripcion = $("#txtnum_inscripcionAAD_Cat").val();
    dataDesague.numSector = $("#txtIdSectorDAAD_Cat").val();
    dataDesague.idSituacion = $("#txtIdSituacionDAAD_Cat").val();
    dataDesague.idCaracteristica = $("#txtIdCaracteristicaDAAD_Cat").val();
    dataDesague.idMaterial = $("#txtIdMaterialDAAD_Cat").val();
    dataDesague.idDiametroRed = $("#txtIdDiametroRedDAAD_Cat").val();
    dataDesague.idLongitud = $("#txtIdLongitudDAAD_Cat").val();
    dataDesague.idMaterialCaja = $("#txtIdMaterialCajaDAAD_Cat").val();
    dataDesague.idUbicacionCaja = $("#txtIdUbicacionCajaDAAD_Cat").val();
    dataDesague.idDiametro = $("#txtIdDiametroDAAD_Cat").val();
    dataDesague.idTipoDesague = $("#txtIdTipoDesagueDAAD_Cat").val();
    dataDesague.idTipoDesecho = $("#txtIdTipoDesechoDAAD_Cat").val();
    dataDesague.idEntidad = $("#txtIdEntidadDAAD_Cat").val();
    dataDesague.idOrigenConexionFisica= $("#txtIdOrigenConexionDAAD_Cat").val();       
    dataDesague.idMarcoTapaT= $("#txt_marco_tapa_agua_desague_SD_Cat").val();       
    dataDesague.idEstadoCajaDesagueT= $("#txtEstadoAguaCajaDesagueADISD_Cat").val();       
    dataDesague.idTipoCajaDesagueT= $("#txt_tipo_caja_desague_SD_Cat").val();       
    dataDesague.distanciaCajaDesagueIzquierdaDerecha =$("#txtdistanciaCajaIzquierdaDerechaDAAD_Cat").val();
    dataDesague.distanciaCajaDesagueDentroFuera =$("#txtdistanciaCajaDentroFueraDAAD_Cat").val();
    dataDesague.distanciaCajaDesagueAlPredio =$("#txtdistanciaCajaAlPredioDAAD_Cat").val();
    dataDesague.numPapeletaInscripcionDes=$("#txtNumPapeletaInscripcionDASS_Cat").val();
    switch(idServicio){
        case '2':
            actualizarConexionAAD_Cat("actualizarConexAgua.htm", dataAgua );
            break;
        case '3':
            actualizarConexionAAD_Cat("actualizarConexDesague.htm", dataDesague);
            break;
        case '1':
            actualizarConexionAAD_Cat("actualizarConexAgua.htm", dataAgua );
            actualizarConexionAAD_Cat("actualizarConexDesague.htm", dataDesague);
            break;
    }
}

function actualizarConexionAAD_Cat(url,data){
    ajaxGeneral(url, data,function(){
        $("#mensajeAAD_Cat").html("<span class='lbinfo2'>Guardando...</span>");
        $("#btnAceptarAAD_Cat").button('option','disabled',true);
        bloqueaContenedor("#divAdminAguaDesague");   
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeAAD_Cat").html(msg);
        }, function(msg){
            $("#mensajeAAD_Cat").html(msg);                
           
        }, function(msg){
            $("#mensajeAAD_Cat").html(msg);                
        });            
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensajeAAD_Cat").html(errorThrown);            
        $("#btnAceptarAAD_Cat").button('option','disabled',false);
    }, function(){
        desbloqueaContenedor("#divAdminAguaDesague"); 
        $("#txtNumInscripcionAAD_Cat").attr("disabled", true);
        $("#btnAceptarAAD_Cat").button("option","disabled",false);
    },false);
}

function evaluaCamposAguaAAD_Cat(){
    var comCampos = [
    {
        id:"#txtIdSectorAAAD_Cat", 
        descripcion:"SECTOR_AGUA"
    },

    {
        id:"#txtIdSituacionAAAD_Cat", 
        descripcion:"SITUACION_AGUA"
    },     

    {
        id:"#txtIdCaracteristicaAAAD_Cat", 
        descripcion:"CARACTERISTICA_AGUA"
    },

    {
        id:"#txtIdMaterialAAAD_Cat", 
        descripcion:"MATERIAL_AGUA"
    },

    {
        id:"#txtIdDiametroRedAAAD_Cat", 
        descripcion:"DIAMETRO_RED_AGUA"
    },

    {
        id:"#txtIdLongitudAAAD_Cat", 
        descripcion:"LONGITUD_AGUA"
    },

    {
        id:"#txtIdMaterialCajaAAAD_Cat", 
        descripcion:"MATERIAL_CAJA_AGUA"
    },

    {
        id:"#txtIdUbicacionCajaAAAD_Cat", 
        descripcion:"UBICACION_CAJA_AGUA"
    },

    {
        id:"#txtIdDiametroAAAD_Cat", 
        descripcion:"DIAMETRO_CONEXION_AGUA"
    },

    {
        id:"#txtIdTipoAbasAAAD_Cat", 
        descripcion:"TIPO_ABASTECIMIENTO_AGUA"
    },

    {
        id:"#txtIdEntidadAAAD_Cat", 
        descripcion:"TIPO_ENTIDAD_AGUA"
    } ,
    {
        id:"#txtIdOrigenConexionAAAD_Cat", 
        descripcion:"ORIGEN_CONEXION_FISICA_DE_AGUA"
    },
    {
        id:"#txtIdSituacionCajaAguaAAAD_Cat", 
        descripcion:"SITUACION_CAJA_DE_AGUA"
    }  
    ];
    return comCampos;
}
    
function evaluaCamposDesagueAAD_Cat(){
    var comCampos = [
    {
        id:"#txtIdSectorDAAD_Cat", 
        descripcion:"SECTOR_DESAGUE"
    },

    {
        id:"#txtIdSituacionDAAD_Cat", 
        descripcion:"SITUACION_DESAGUE"
    },     

    {
        id:"#txtIdCaracteristicaDAAD_Cat", 
        descripcion:"CARACTERISTICA_DESAGUE"
    },

    {
        id:"#txtIdMaterialDAAD_Cat", 
        descripcion:"MATERIAL_DESAGUE"
    },

    {
        id:"#txtIdDiametroRedDAAD_Cat", 
        descripcion:"DIAMETRO_RED_DESAGUE"
    },

    {
        id:"#txtIdLongitudDAAD_Cat", 
        descripcion:"LONGITUD_DESAGUE"
    },

    {
        id:"#txtIdMaterialCajaDAAD_Cat", 
        descripcion:"MATERIAL_CAJA_DESAGUE"
    },

    {
        id:"#txtIdUbicacionCajaDAAD_Cat", 
        descripcion:"UBICACION_CAJA_DESAGUE"
    },

    {
        id:"#txtIdDiametroDAAD_Cat", 
        descripcion:"DIAMETRO_CONEXION_DESAGUE"
    },

    {
        id:"#txtIdTipoDesagueDAAD_Cat", 
        descripcion:"TIPO_DESAGUE"
    },

    {
        id:"#txtIdTipoDesechoDAAD_Cat", 
        descripcion:"TIPO_DESECHO_DESAGUE"
    },

    {
        id:"#txtIdEntidadDAAD_Cat", 
        descripcion:"TIPO_ENTIDAD_DESAGUE"
    },

    {
        id:"#txtIdOrigenConexionDAAD_Cat", 
        descripcion:"ORIGEN_CONEXION_FISICA_DE_DESAGUE"
    }  
    ];
    return comCampos;
}
    
function evaluaCamposAguaDesagueAAD_Cat(){
    var comCampos = [];
    var agua = evaluaCamposAguaAAD_Cat();
    for(var i in agua){
        comCampos.push(agua[i]);
    }
    var desague = evaluaCamposDesagueAAD_Cat();    
    for(var i in desague){
        comCampos.push(desague[i]);
    }    
    return comCampos;
}    

function evaluaCamposAAD_Cat(idServicio){
    var comCampos;
    var id = Number(idServicio);
    switch(id){
        case AGUA:
            comCampos = evaluaCamposAguaAAD_Cat();
            break;
        case DESAGUE:
            comCampos = evaluaCamposDesagueAAD_Cat();
            break;
        case AGUA_DESAGUE :
            comCampos = evaluaCamposAguaDesagueAAD_Cat();
            break;     
    }
            
    var mensaje = evaluarCamposVacios(comCampos);
    if($.trim(mensaje).length!=0){  
        $("#mensajeAAD_Cat").html("<span class='lbFracaso'>"+ "CAMPOS FALTANTES: "+mensaje +"</span>");
        return true;
    }
    else{
        return false;
    }
}

function obtenerConexionAgua(dataConexion,listaSector, prov, dist){
    if(dataConexion== null){
        $("#tabs_AdAguaDesague").tabs('select',1); 
        $("#tabs_AdAguaDesague").tabs({
            disabled: [0]
        });
        return;
    }
    $("#formAAAD_Cat").find(":input").removeAttr("disabled");    
    var listaT = [];
    for(var i in listaSector){
        listaT.push({
            id:listaSector[i].numSectorAgua, 
            descripcion:listaSector[i].descripcion
        });
    }
    cargaDataAutoComp(listaT, "#txtIdSectorAAAD_Cat", "#txtDescSectorAAAD_Cat", "#txtIdCaracteristicaAAAD_Cat", null,null, null, function(){
        obtenerSectorAgua_Cat("#txtIdSectorAAAD_Cat", "#txtDescSectorAAAD_Cat", "#txtIdCaracteristicaAAAD_Cat", prov, dist);
    });        
    asignarValorAC("#txtIdSectorAAAD_Cat", "#txtDescSectorAAAD_Cat", dataConexion.numSector);
    asignarValorAC("#txtIdSituacionAAAD_Cat", "#txtDescSituacionAAAD_Cat", dataConexion.idSituacionConaguaT);
    asignarValorAC("#txtIdCaracteristicaAAAD_Cat", "#txtDescCaracteristicaAAAD_Cat", dataConexion.idCaracteristicaAguaT);
    asignarValorAC("#txtIdMaterialAAAD_Cat", "#txtDescMaterialAAAD_Cat", dataConexion.idMaterialConaguaT);
    asignarValorAC("#txtIdDiametroRedAAAD_Cat", "#txtDescDiametroRedAAAD_Cat", dataConexion.idDiametroRedAguaT);
    $("#txtIdLongitudAAAD_Cat").val(dataConexion.longitudConagua);
    asignarValorAC("#txtIdMaterialCajaAAAD_Cat", "#txtDescMaterialCajaAAAD_Cat", dataConexion.idMaterialCajaAguaT);
    asignarValorAC("#txtIdUbicacionCajaAAAD_Cat", "#txtDescUbicacionCajaAAAD_Cat", dataConexion.idUbicacionCajaAguaT);
    asignarValorAC("#txtIdMarcoTapaAAAD_Cat", "#txtDescMarcoTapaAAAD_Cat", dataConexion.idMarcoTapaT);
    asignarValorAC("#txtIdDiametroAAAD_Cat", "#txtDescDiametroAAAD_Cat", dataConexion.idDiametroConaguaT);
    asignarValorAC("#txtIdTipoAbasAAAD_Cat", "#txtDescTipoAbasAAAD_Cat", dataConexion.idTipoAbastecimientoAguaT);
    asignarValorAC("#txtIdEntidadAAAD_Cat", "#txtDescEntidadAAAD_Cat", dataConexion.idEntidadEjecutoraT);
    asignarValorAC("#txtIdOrigenConexionAAAD_Cat", "#txtDescOrigenConexionAAAD_Cat", dataConexion.idOrigenConexionFisicaT);
    asignarValorAC("#txtIdSituacionCajaAguaAAAD_Cat", "#txtDescSituacionCajaAguaAAAD_Cat", dataConexion.idSituacionCajaAguaT);
    $("#txtFechaConexionAAAD_Cat").val(dataConexion.fechaConagua);
    $("#txtdistanciaCajaIzquierdaDerechaAAAD_Cat").val(dataConexion.distanciaCajaIzquierdaDerecha);
    $("#txtdistanciaCajaDentroFueraAAAD_Cat").val(dataConexion.distanciaCajaDentroFuera);
    $("#txtdistanciaCajaAlPredioAAAD_Cat").val(dataConexion.distanciaCajaAguaAlPredio);
    $("#txtNumPapeletaInscripcionAAAD_Cat").val(dataConexion.numPapeletaInscripcion);
    console.log(dataConexion.numPapeletaInscripcion);
//datar.idMaterialMarcoTapaT
}
    
function obtenerConexionDesague(dataConexion, listaSector, prov, dist){
    if(dataConexion== null){ 
        $("#tabs_AdAguaDesague").tabs('select',0);
        $("#tabs_AdAguaDesague").tabs({
            disabled: [1]
        });
        return;
    } 
    $("#formDAAD_Cat").find(":input").removeAttr("disabled");
    var listaT = [];
    for(var i in listaSector){
        listaT.push({
            id:listaSector[i].numSectorDesague, 
            descripcion:listaSector[i].descripcion
        });
    }
    cargaDataAutoComp(listaT, "#txtIdSectorDAAD_Cat", "#txtDescSectorDAAD_Cat", "#txtIdCaracteristicaDAAD_Cat", null,null, null, function(){
        obtenerSectorDesague_Cat( "#txtIdSectorDAAD_Cat", "#txtDescSectorDAAD_Cat", "#txtIdCaracteristicaDAAD_Cat", prov, dist);
    });     
    asignarValorAC("#txtIdSectorDAAD_Cat", "#txtDescSectorDAAD_Cat", dataConexion.numSectorDesague);
    asignarValorAC("#txtIdSituacionDAAD_Cat", "#txtDescSituacionDAAD_Cat", dataConexion.idSituacionCodesaT);
    asignarValorAC("#txtIdCaracteristicaDAAD_Cat", "#txtDescCaracteristicaDAAD_Cat", dataConexion.idCaracteristicaDesagueT);
    asignarValorAC("#txtIdMaterialDAAD_Cat", "#txtDescMaterialDAAD_Cat", dataConexion.idMaterialDesagueT);
    asignarValorAC("#txtIdDiametroRedDAAD_Cat", "#txtDescDiametroRedDAAD_Cat", dataConexion.idDiametroRedColectoraT);
    $("#txtIdLongitudDAAD_Cat").val(dataConexion.longitudCodesa);        
    asignarValorAC("#txtIdMaterialCajaDAAD_Cat", "#txtDescMaterialCajaDAAD_Cat", dataConexion.idMaterialCajaDesagueT);
    asignarValorAC("#txtIdUbicacionCajaDAAD_Cat", "#txtDescUbicacionCajaDAAD_Cat", dataConexion.idUbicacionCajaDesagueT);
    asignarValorAC("#txtIdDiametroDAAD_Cat", "#txtDescDiametroDAAD_Cat", dataConexion.idDiametroCodesaT);
    asignarValorAC("#txtIdTipoDesagueDAAD_Cat", "#txtDescTipoDesagueDAAD_Cat", dataConexion.idTipoDesagueT);
    asignarValorAC("#txtIdTipoDesechoDAAD_Cat", "#txtDescTipoDesechoDAAD_Cat", dataConexion.idTipoDesechoT);
    asignarValorAC("#txtIdEntidadDAAD_Cat", "#txtDescEntidadDAAD_Cat", dataConexion.idEntidadEjecutoraT);
    asignarValorAC("#txtIdOrigenConexionDAAD_Cat", "#txtDescOrigenConexionDAAD_Cat", dataConexion.idOrigenConexionFisicaT);
    asignarValorAC("#txt_marco_tapa_agua_desague_SD_Cat", "#txt_marco_tapa_agua_desague_desc_SD_Cat", dataConexion.idMarcoTapaT);
    asignarValorAC("#txtEstadoAguaCajaDesagueADISD_Cat", "#txtEstadoCajaAguaDesagueDescADISD_Cat", dataConexion.idEstadoCajaDesagueT);
    asignarValorAC("#txt_tipo_caja_desague_SD_Cat", "#txt_tipo_caja_desc_desague_SD_Cat", dataConexion.idTipoCajaDesagueT);
    $("#txtFechaConexionDAAD_Cat").val(dataConexion.fechaCodesa);
    $("#txtdistanciaCajaIzquierdaDerechaDAAD_Cat").val(dataConexion.distanciaCajaIzquierdaDerecha);
    $("#txtdistanciaCajaDentroFueraDAAD_Cat").val(dataConexion.distanciaCajaDentroFuera);
    $("#txtdistanciaCajaAlPredioDAAD_Cat").val(dataConexion.distanciaCajaDesagueAlPredio);
    $("#txtNumPapeletaInscripcionDASS_Cat").val(dataConexion.numPapeletaInscripcionDesc);
    
}       


function muestraSuministroAAD_Cat(numInscripcion){ 
    ajaxGeneral("buscarSuministroConexiones.htm", {
        numInscripcion:numInscripcion
    }, 
    function(){ 
        $("#formAAAD_Cat").find(":input").attr("disabled", "disabled");
        $("#formDAAD_Cat").find(":input").attr("disabled", "disabled");
        bloqueaContenedor("#divAdminAguaDesague");
        $("#mensajeAAD_Cat").html("<span class='lbinfo2'>BUSCANDO SUMINISTRO...</span>");  
        $("#btnBuscarAAD_Cat").button("option","disabled",true);
        $("#txtnum_inscripcionAAD_Cat").val('');
        $("#txtNombreAAD_Cat").val('');
        $("#txtDirAAD_Cat").val('');
        $("#txtDescGrupoAAD_Cat").val('');
        $("#txtCodCatAAD_Cat").val('');
        $("#txtTipoServicioAAD_Cat").val('');            
        $("#formAAAD_Cat").get(0).reset();
        $("#formDAAD_Cat").get(0).reset();
        $("#tabs_AdAguaDesague").tabs({
            disabled:[]
        });
        $("#txtNumInscripcionAAD_Cat").focus();
    }, 
    function(datare){
        ejecutarSuccessDefault(datare, 
            function(msg,dat){                
                $("#mensajeAAD_Cat").html(msg);                
                var datar=JSON.parse(dat);    
                var header = datar.suministroHeader;
                $("#txtnum_inscripcionAAD_Cat").val(header.numInscripcion);
                $("#txtNombreAAD_Cat").val(header.dni_cliente+" - "+header.nombreCliente);
                $("#txtDirAAD_Cat").val(header.direccionPredio);                
                $("#txtCodCatAAD_Cat").val(header.codCatastral);
                $("#txtTipoServicioAAD_Cat").val(header.descTipoServicio);
                $("#idServicio").val(header.idTipoServicio);
                $("#txtNContratoAAD_Cat").val(header.idNumContrato);
                obtenerConexionAgua(datar.conexionAgua, datar.listaSectorAguas, header.provincia,  header.distrito);
                obtenerConexionDesague(datar.conexionDesague,datar.listaSectorDesagues,header.provincia,  header.distrito);
                desbloqueaContenedor("#divAdminAguaDesague");
                adcoui("#btnNuevoAAD_Cat", true);
                adcoui("#btnAceptarAAD_Cat", true);                 
                $("#txtIdSituacionAAAD_Cat").attr("disabled", true);
                $("#txtIdSituacionDAAD_Cat").attr("disabled", true);
                /*
                if(parseInt(header.idTipoServicio)==1||parseInt(header.idTipoServicio)==2){
                    $("#txtIdTipoAbasAAAD_Cat").focus();
                }else{
                    $("#txtIdSectorDAAD_Cat").focus();
                }
                */
                if(header.descGrupo!=''){
                    $("#txtDescGrupoAAD_Cat").val(header.descGrupo);
                }else{
                    $("#txtDescGrupoAAD_Cat").val('SIN GRUPO');
                }
            },                    
            function(msg){
                $("#mensajeAAD_Cat").html(msg);
                desbloqueaContenedor("#divAdminAguaDesague");
                $("#formAAAD_Cat").find(":input").attr("disabled", "disabled");
                $("#formDAAD_Cat").find(":input").attr("disabled", "disabled");
            }, function(msg){
                $("#mensajeAAD_Cat").html(msg);
            }
            );
    }, 
    function(){
        $("#formAAAD_Cat").find(":input").attr("disabled", "disabled");
        $("#formDAAD_Cat").find(":input").attr("disabled", "disabled");
    }, 
    function(){
        $("#btnBuscarAAD_Cat").button("option","disabled",false);
    }
    );
    
}
