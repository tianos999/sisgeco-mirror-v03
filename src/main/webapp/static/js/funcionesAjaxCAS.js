//FUNCIONES AJAX MAIN
function obtenerInfoSuministro(numInscripcion, funcionAntes, funcionExito, funcionError, funcionCompleto){
    ajaxGeneral("obtenerInfoSuministro.htm", {
        numInscripcion:numInscripcion           
    }, function(){
        funcionAntes();
    }, 
    function(datare){
        funcionExito(datare);
    },
    function(jqXHR, textStatus, errorThrown){
        funcionError(jqXHR, textStatus, errorThrown);
    },
    function(){
        funcionCompleto();
    }
    );   
}

function subidmeFicheroCAS(){
    $.ajax_postup({
        url:$("#flujoreg_not_mas_cas").val()+"&_eventId=subelo",
        file_ele_ids:['archivoSubirFicheroSum'],
        success:function(data){
            $("#divRegNot").html(data);
        }
    });
}
function subirFicheroPadronLectura(){
    $.ajax_postup({
        url:$("#flujoreg_pad_lec_mas").val()+"&_eventId=subelo",
        file_ele_ids:['archivoSubirFicheroPadron'],
        success:function(data){
            $("#divsubirPadronLectura").html('');
            $("#divsubirPadronLectura").html(data);
        }
    });
}
function subidmeFicheroPadronLectura(){
    $("#td_mensaje_reg_pad_lec_mas").html('');
    if($.trim($("#archivoSubirFicheroPadron").val()).length>0){
        $("#btn_esc_sube_pad").button('option','disabled',true);
        subirFicheroPadronLectura();
    }else{
        $("#td_mensaje_subido_err_pad").html('<span class="lbinfo2">Complete Datos y seleccione Archivo</span>');
        $("#td_mensaje_reg_pad_lec_mas").html('');
    }
}