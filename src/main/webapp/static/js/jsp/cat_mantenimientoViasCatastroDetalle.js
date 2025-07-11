/* 
 * @autor pk
 */
function inicializar_cat_mantenimientoViasCatastroDetalle(){
    $("#btnSaveViaDetalleAdmin").button();
    $("#btnCancelViaDetalleAdmin").button();
    saltoSiguiente("#txtIdViaDetalle_Cat", "#txtIdTipoViaDetalle_Cat");
    saltoSiguiente("#txtDescViaDetalle_Cat", "#btnSaveViaDetalleAdmin");
    estilizaBoton("#btnSaveViaDetalleAdmin",BTN.GUARDAR);
    estilizaBoton("#btnCancelViaDetalleAdmin",BTN.ATRAS_REGRESAR);
    $("#btnCancelViaDetalleAdmin").click(function (){
        var miData = new Object();        
        miData.idProvincia = $("#txtIdProvinciaViaDetalle_Cat").val();
        miData.idDistrito = $("#txtIdDistritoViaDetalle_Cat").val();        
        miData.descProvincia = $("#txtdescProviViaDetalle_Cat").val();
        miData.descDistrito = $("#txtdescDistriViaDetalle_Cat").val();
        cargaDinamicoComercial($("#id_flujo_ViaDetalleAdmin").val(),"accionAdministrarViasAtras","#saveViaDetalleAdmin",miData);
    });
    $("#btnSaveViaDetalleAdmin").click(function(){
        var prueba = [
            {id:"#txtIdViaDetalle_Cat",descripcion:"ID_VIA"},
            {id:"#txtIdTipoViaDetalle_Cat",descripcion:"TIPO_VIA"},
            {id:"#txtDescViaDetalle_Cat",descripcion:"DESCRIPCI&Oacute;N"}            
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensaSaveViaDetalleAdmin_Cat").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#txtDescViaDetalle_Cat").focus();
        }else{
            $("#dialog-guardarViaDetalle").dialog("open");
        }
    });    
}
function after_ready_cat_mantenimientoViasCatastroDetalle(listaTipoVias, idProvincia, descProvi, idDistrito, descDistri, idVia, 
        numVia, descVia, idTipoVia, idViaNeo){
    cargaDataAutoCompConTipo(listaTipoVias, "#txtIdTipoViaDetalle_Cat", "#txtDescIdTipoViaDetalle_Cat","#txtAbrevIdTipoViaDetalle_Cat", "#txtDescViaDetalle_Cat", null, '3004');
        crearDialogMensajeConfirmacion("#dialog-guardarViaDetalle", null,
        function(){guardarViaDetalle();$("#dialog-guardarViaDetalle").dialog("close");},
        null,
        "&#191;EST&Aacute; SEGURO DE GUARDAR V&Iacute;A?");
        $("#txtdescProviViaDetalle_Cat").val(descProvi);
        $("#txtdescDistriViaDetalle_Cat").val( descDistri);        
        $("#txtIdProvinciaViaDetalle_Cat").val( idProvincia);
        $("#txtIdDistritoViaDetalle_Cat").val( idDistrito);
        $("#txtDescViaDetalle_Cat").focus();
        if(idVia!=""){
            $("#txtNumViaDetalle_Cat").val(numVia);
            $("#txtNumViaDetalleAux_Cat").val(numVia);
            $("#txtIdViaDetalle_Cat").val(idVia);
            $("#txtDescViaDetalle_Cat").val(descVia);
            asignarValorACConTipo("#txtIdTipoViaDetalle_Cat", "#txtDescIdTipoViaDetalle_Cat","#txtAbrevIdTipoViaDetalle_Cat", idTipoVia);
        }else{
            $("#tituloMVC_CAT").html("NUEVA V&Iacute;A");
            $("#txtNumViaDetalle_Cat").val("POR GENERAR");
            $("#txtIdViaDetalle_Cat").val( idViaNeo);
            $("#txtIdTipoViaDetalle_Cat").focus();
        }
}
function guardarViaDetalle(){
        var data=new Object();        
        data.idProvi = $("#txtIdProvinciaViaDetalle_Cat").val();
        data.idDistri = $("#txtIdDistritoViaDetalle_Cat").val();
        data.numVia = isNaN($("#txtNumViaDetalle_Cat").val())?-1:$("#txtNumViaDetalle_Cat").val();
        data.idVia = $("#txtIdViaDetalle_Cat").val();
        data.idTipoVia = $("#txtIdTipoViaDetalle_Cat").val();
        data.descTipoVia= $("#txtAbrevIdTipoViaDetalle_Cat").val().toUpperCase();
        data.descVia= $("#txtDescViaDetalle_Cat").val().toUpperCase();
        data.isUpdate = $.trim($("#txtNumViaDetalleAux_Cat").val()).length>0?true:false;
        ajaxGeneral("guardarTbVia.htm", data,function(){
            $("#mensaSaveViaDetalleAdmin_Cat").html("<span class='lbinfo2'>Guardando...</span>");
            $("#btnSaveViaDetalleAdmin").button('option','disabled',true);
            adcoui("#btnCancelViaDetalleAdmin", false);
        }, function(datar){            
            ejecutarSuccessDefault(datar, function(msg,data){
                $("#mensaSaveViaDetalleAdmin_Cat").html(msg + "<span class='lbinfo2'>, REDIRECCIONANDO...</span>");
                $("#txtNumViaDetalle_Cat").val(data);
                setTimeout(function(){
                    $("#btnSaveViaDetalleAdmin").button('option','disabled',false); 
                    var miData = new Object();                    
                    miData.idProvincia = $("#txtIdProvinciaViaDetalle_Cat").val();
                    miData.idDistrito = $("#txtIdDistritoViaDetalle_Cat").val();                    
                    miData.descProvincia = $("#txtdescProviViaDetalle_Cat").val();
                    miData.descDistrito = $("#txtdescDistriViaDetalle_Cat").val();
                    cargaDinamicoComercial($("#id_flujo_ViaDetalleAdmin").val(),"accionAdministrarViasAtras","#saveViaDetalleAdmin",miData);
                },T_NORMAL);
            }, function(msg){
                $("#mensaSaveViaDetalleAdmin_Cat").html(msg);
                $("#btnSaveViaDetalleAdmin").button("option","disabled",false);
                adcoui("#btnCancelViaDetalleAdmin", true);
            }, function(msg){
                $("#mensaSaveViaDetalleAdmin_Cat").html(msg);
                $("#btnSaveViaDetalleAdmin").button("option","disabled",false);
                adcoui("#btnCancelViaDetalleAdmin", true);
            });            
        }, function(){
            
        }, function(){
        });
    }