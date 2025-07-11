function inicializar_cat_mantenimientoManzanasDetalle(){
    $("#btnSaveManzanaDetalleAdmin").button();
    $("#btnCancelManzanaDetalleAdmin").button();
    estilizaBoton("#btnSaveManzanaDetalleAdmin",BTN.GUARDAR);
    estilizaBoton("#btnCancelManzanaDetalleAdmin",BTN.ATRAS_REGRESAR);
    $("#btnCancelManzanaDetalleAdmin").click(function (){
        var miData = new Object();
        miData.idSectorComercial = $("#txtIdSectorManzanasDetalle_Cat").val();
        miData.idProvincia = $("#txtIdProvinciaManzanasDetalle_Cat").val();
        miData.idDistrito = $("#txtIdDistritoManzanasDetalle_Cat").val();
        miData.descSectorComercial = $("#txtdescSectorManzanaDetalle_Cat").val();
        miData.descProvincia = $("#txtdescProviManzanaDetalle_Cat").val();
        miData.descDistrito = $("#txtdescDistriManzanaDetalle_Cat").val();
        cargaDinamicoComercial($("#id_flujo_ManzanaDetalleAdmin").val(),"accionAdministrarManzanaAtras","#saveManzanaDetalleAdmin",miData);
    });
    $("#btnSaveManzanaDetalleAdmin").click(function(){
        var prueba = [
            {id:"#txtNuevoIdManzanaDetalle_cat",descripcion:"N\xDAMERO_MANZANA"}            
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensaSaveManzanaDetalleAdmin_Cat").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#txtNuevoIdManzanaDetalle_cat").focus();
        }else{
            $("#dialog-guardarManzanaDetalle").dialog("open");
        }
    });
    saltoSiguiente("#txtNuevoIdManzanaDetalle_cat", "#btnSaveManzanaDetalleAdmin",'num');
    
}
function after_ready_cat_mantenimientoManzanasDetalle(idProvincia,idDistrito,
idSector,idManzana,descProvi,descDistri,descSector,descManzana,cantManzanas){
    crearDialogMensajeConfirmacion("#dialog-guardarManzanaDetalle", null,
    function(){guardarManzanaDetalle();$("#dialog-guardarManzanaDetalle").dialog("close");},
    null,
    "&#191; EST&Aacute; SEGURO DE GUARDAR MANZANA ?");
    $("#txtdescProviManzanaDetalle_Cat").val(descProvi);
    $("#txtdescDistriManzanaDetalle_Cat").val(descDistri);
    $("#txtdescSectorManzanaDetalle_Cat").val(descSector);
    $("#txtIdSectorManzanasDetalle_Cat").val(idSector);
    $("#txtIdProvinciaManzanasDetalle_Cat").val(idProvincia);
    $("#txtIdDistritoManzanasDetalle_Cat").val(idDistrito);
    $("#txtNuevoIdManzanaDetalle_cat").focus();
    if(idManzana!=""){
        $("#txtIdManzanaDetalle_Cat").val(idManzana);
        $("#txtIdManzanaDetalleAux_Cat").val(idManzana);
        $("#txtNuevoIdManzanaDetalle_cat").val(idManzana);
    }else{
        $("#tituloMM_CAT").html("NUEVA MANZANA");
        $("#txtIdManzanaDetalle_Cat").val("");        
    }
}
function guardarManzanaDetalle(){
    var data=new Object();
    data.idSector = $("#txtIdSectorManzanasDetalle_Cat").val();
    data.idProvi = $("#txtIdProvinciaManzanasDetalle_Cat").val();
    data.idDistri = $("#txtIdDistritoManzanasDetalle_Cat").val();
    data.idManzana = $("#txtIdManzanaDetalle_Cat").val();
    data.nuevoIdManzana= $("#txtNuevoIdManzanaDetalle_cat").val();
    data.isUpdate = $.trim($("#txtIdManzanaDetalleAux_Cat").val()).length>0?true:false;
    ajaxGeneral("guardarTbManzana.htm", data,function(){
        $("#mensaSaveManzanaDetalleAdmin_Cat").html("<span class='lbinfo2'>Guardando...</span>");
        $("#btnSaveManzanaDetalleAdmin").button('option','disabled',true);
        adcoui("#btnCancelManzanaDetalleAdmin", false);
    }, function(datar){            
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensaSaveManzanaDetalleAdmin_Cat").html(msg + "<span class='lbinfo2'>, REDIRECCIONANDO...</span>");
            setTimeout(function(){
                $("#btnSaveManzanaDetalleAdmin").button('option','disabled',false); 
                var miData = new Object();
                miData.idSectorComercial = $("#txtIdSectorManzanasDetalle_Cat").val();
                miData.idProvincia = $("#txtIdProvinciaManzanasDetalle_Cat").val();
                miData.idDistrito = $("#txtIdDistritoManzanasDetalle_Cat").val();
                miData.descSectorComercial = $("#txtdescSectorManzanaDetalle_Cat").val();
                miData.descProvincia = $("#txtdescProviManzanaDetalle_Cat").val();
                miData.descDistrito = $("#txtdescDistriManzanaDetalle_Cat").val();
                cargaDinamicoComercial($("#id_flujo_ManzanaDetalleAdmin").val(),"accionAdministrarManzanaAtras","#saveManzanaDetalleAdmin",miData);
            },T_NORMAL);
        }, function(msg){
            $("#mensaSaveManzanaDetalleAdmin_Cat").html(msg);
            $("#btnSaveManzanaDetalleAdmin").button("option","disabled",false);
            adcoui("#btnCancelManzanaDetalleAdmin", true);
        }, function(msg){
            $("#mensaSaveManzanaDetalleAdmin_Cat").html(msg);
            $("#btnSaveManzanaDetalleAdmin").button("option","disabled",false);
            adcoui("#btnCancelManzanaDetalleAdmin", true);
        });            
    }, function(){

    }, function(){

    });
}

