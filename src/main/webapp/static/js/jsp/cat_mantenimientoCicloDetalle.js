function inicializar_cat_mantenimientoCicloDetalle(listaProvinciasMantCiclo,idDistrito){
    saltoSiguiente("#txtIdCicloMCiD_Cat","#txtIdProviMCiD_Cat");
    saltoSiguiente("#txtDescMCiD_Cat","#btnGuardaCicloMCiD_Cat");
    verificarCambiosAC("#txtIdProviMCiD_Cat", ["#txtIdDistriMCiD_Cat", "#txtDescProviMCiD_Cat", "#txtDescDistriMCiD_Cat"]);
    verificarCambiosAC("#txtIdDistriMCiD_Cat", ["#txtDescDistriMCiD_Cat"]);
    cargaDataAutoComp(listaProvinciasMantCiclo, "#txtIdProviMCiD_Cat", "#txtDescProviMCiD_Cat", "#txtIdDistriMCiD_Cat",
    function(idProvincia){
        obtenerDistritos(idProvincia,idDistrito,"#txtIdDistriMCiD_Cat", "#txtDescDistriMCiD_Cat", "#txtDescMCiD_Cat");  
    });
    crearDialogMensajeConfirmacion("#dialog-eliminarCicloMCiD_Cat", null,
    function(){funcion_ajax_eliminar_Ciclo($("#id_flujo_ACiclo").val());$("#dialog-eliminarCicloMCiD_Cat").dialog("close");},
    null,
    "&#191; Seguro que desea eliminar el ciclo ?");

    crearDialogMensajeConfirmacion("#dialog-guardarCicloMCiD_Cat", null,
    function(){actualizar_CicloAjax($("#id_flujo_ACiclo").val());$("#dialog-guardarCicloMCiD_Cat").dialog("close");},
    null,
    "&#191; Seguro que desea guardar el ciclo ?");
    $("#btnGuardaCicloMCiD_Cat").click(function(){
        var prueba = [
            {id:"#txtIdCicloMCiD_Cat",descripcion:"ID"},
            {id:"#txtIdProviMCiD_Cat",descripcion:"PROVINCIA"},
            {id:"#txtIdDistriMCiD_Cat",descripcion:"DISTRITO"},
            {id:"#txtDescMCiD_Cat",descripcion:"DESCRIPCI&Oacute;N"}            
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensaCicloMCiD_Cat").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#txtIdCicloMCiD_Cat").focus();
        }else{
            $("#dialog-guardarCicloMCiD_Cat").dialog("open");
        }
    });
    
    $("#btnEliminarCiclo").click(function(){      
        if($("#txtIdCicloMCiD_Cat").val() !='')
            $("#dialog-eliminarCicloMCiD_Cat").dialog("open");
        else
            $("#mensaCicloMCiD_Cat").html("<span class='lbFracaso'>Campo Faltante : ID</span>")
    });
    
    $("#btnCancelarCicloMCiD_Cat").click(function (){
        cargaDinamicoComercial($("#id_flujo_ACiclo").val(),"accionAtrasMantCiclo","#div_Det_Tabla_Ciclo",null);        
    });
}
function funcion_ajax_eliminar_Ciclo(urlflow){
    var data=new Object();
    data.idCiclo = $("#txtIdCicloMCiD_Cat").val().toUpperCase();
    data.idProvincia = $("#txtIdProviMCiD_Cat").val();
    data.idDistrito = $("#txtIdDistriMCiD_Cat").val();
    ajaxGeneral("eliminarCicloMCiD_Cat.htm", data, function(){
        $("#mensaCicloMCiD_Cat").html("<span class='lbinfo2'>Eliminando ... </span>");
        $("#btnGuardaCicloMCiD_Cat").button('option','disabled',true);
        $("#btnEliminarCiclo").button('option','disabled',true);
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensaCicloMCiD_Cat").html(msg+"<span class='lbinfo2'>, REDIRECCIONANDO...</span>");                
            setTimeout(function(){
                $("#btnGuardaCicloMCiD_Cat").button('option','disabled',false);
                $("#btnEliminarCiclo").button('option','disabled',false);
                cargaDinamicoComercial(urlflow,"accionAtrasMantCiclo","#div_Det_Tabla_Ciclo",null);
            },T_NORMAL);
        }, function(msg){
            $("#mensaCicloMCiD_Cat").html(msg);
            $("#btnEliminarCiclo").button('option','disabled',false);
        }, function(msg){
            $("#mensaCicloMCiD_Cat").html(msg);
            $("#btnEliminarCiclo").button('option','disabled',false);
        });            
    }, function(){

    }, function(){

    });
}

function actualizar_CicloAjax(urlflow){
    var data=new Object();
    data.idCiclo = $("#txtIdCicloMCiD_Cat").val().toUpperCase();
    data.idProvincia = $("#txtIdProviMCiD_Cat").val();
    data.idDistrito = $("#txtIdDistriMCiD_Cat").val();
    data.desc= $("#txtDescMCiD_Cat").val().toUpperCase();
    data.isUpdate = $.trim($("#hddIdCicloMCiD_Cat").val()).length>0?true:false;
    ajaxGeneral("guardarCiclos.htm", data,function(){
        $("#mensaCicloMCiD_Cat").html("<span class='lbinfo2'>Guardando...</span>");
        $("#btnGuardaCicloMCiD_Cat").button('option','disabled',true);
        $("#btnEliminarCiclo").button('option','disabled',true);
        adcoui("#btnCancelarCicloMCiD_Cat",false);
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensaCicloMCiD_Cat").html(msg + "<span class='lbinfo2'>, REDIRECCIONANDO...</span>");
            setTimeout(function(){
                $("#btnGuardaCicloMCiD_Cat").button('option','disabled',false);
                $("#btnEliminarCiclo").button('option','disabled',false);
                cargaDinamicoComercial(urlflow,"accionAtrasMantCiclo","#div_Det_Tabla_Ciclo",null);                    
            },T_NORMAL);
        }, function(msg){
            $("#mensaCicloMCiD_Cat").html(msg);
            $("#btnGuardaCicloMCiD_Cat").button("option","disabled",false);
            adcoui("#btnCancelarCicloMCiD_Cat",true);
        }, function(msg){
            $("#mensaCicloMCiD_Cat").html(msg);
            $("#btnGuardaCicloMCiD_Cat").button("option","disabled",false);
            adcoui("#btnCancelarCicloMCiD_Cat",true);
        });            
    }, function(){

    }, function(){

    });
}
function after_ready_cat_mantenimientoCicloDetalle(idProvincia,idDistrito,idCiclo,descriCiclo,vigente){
    $("#btnEliminarCiclo").button();$("#btnGuardaCicloMCiD_Cat").button();$("#btnCancelarCicloMCiD_Cat").button();
    estilizaBoton("#btnGuardaCicloMCiD_Cat", BTN.GUARDAR);
    estilizaBoton("#btnEliminarCiclo", BTN.ELIMINAR);
    estilizaBoton("#btnCancelarCicloMCiD_Cat", BTN.ATRAS_REGRESAR);
    $("#txtIdCicloMCiD_Cat").val(idCiclo);
    $("#hddIdCicloMCiD_Cat").val(idCiclo);
    var idProvinciaUsuario=idProvincia;
    var idDistritoUsuario=idDistrito;
    if(idProvinciaUsuario!=0){
        asignarValorAC("#txtIdProviMCiD_Cat", "#txtDescProviMCiD_Cat", idProvinciaUsuario);
        obtenerDistritos( $("#txtIdProviMCiD_Cat").val(), idDistritoUsuario,"#txtIdDistriMCiD_Cat", "#txtDescDistriMCiD_Cat", "#txtDescMCiD_Cat",null,null, false); 
        if(idDistritoUsuario!=0){              
            asignarValorAC("#txtIdDistriMCiD_Cat", "#txtDescDistriMCiD_Cat", idDistritoUsuario);
        }        
    }      

    $("#txtDescMCiD_Cat").val(descriCiclo);
    if(vigente!= undefined && vigente!= null){
        if(vigente=="true"){
            $("#isVigenteMCiD_Cat").attr("checked", true);
        }else{
            $("#isVigenteMCiD_Cat").attr("checked", false);
        }
    }
    
    adco("#txtIdDistriMCiD_Cat",false);
    $("#txtDescMCiD_Cat").focus();
    $("#isVigenteMCiD_Cat").attr("disabled",true);
    if($("#txtIdCicloMCiD_Cat").val()==''){
        $("#tituloMC_CAT").html("NUEVO CICLO");
        $("#btnEliminarCiclo").button('option','disabled',true);
        $("#txtIdCicloMCiD_Cat").attr('disabled',false);
        $("#txtIdProviMCiD_Cat").attr('disabled',false);
        $("#txtIdDistriMCiD_Cat").attr('disabled',false);
        $("#txtIdCicloMCiD_Cat").focus();
    }
}