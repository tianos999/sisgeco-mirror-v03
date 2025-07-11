function inicializar_cas_adjuntarImagenesImpedimentosCAS(){
    $("#btnSubirImagen_AII_CAS").button();
    estilizaBoton("#btnSubirImagen_AII_CAS", BTN.SUBIR_ARCHIVO);
    saltoSiguiente("#txtIdAccion", "#btnSubirImagen_AII_CAS","num");
    $("#txtIdAccion").focus();
    buscaEscogeAccionConImpedimentoSuministro({
        input:'#txtIdAccion',
        btn:null
    });
    
    $("#btnSubirImagen_AII_CAS").click(function(){ subirImagen_AII_CAS();});
}
function subirImagen_AII_CAS(){
    $("#tdMensajeSubido_AII_CAS").html('');
    if($.trim($("#archivoSubirFicheroImagen").val()).length>0){
        if($.trim($("#txtIdAccion").val()).length==0){
            $("#tdMensajeSubido_AII_CAS").html('<span class="lbFracaso">ERROR: Ingrese id de acci&oacute;n</span>');
            return;
        }
        $("#btnSubirImagen_AII_CAS").button('option','disabled',true);
        $("#tdMensajeSubido_AII_CAS").html("");
        $("#dialog-ConfirmSubirImagenImpedimento_AII_CAS").dialog("open");
    }else{
        $("#tdMensajeSubido_AII_CAS").html('<span class="lbFracaso">Complete datos y seleccione archivo</span>');
    }
}
function uploadImagen_AII_CAS(){
    setMensaje("#tdMensajeSubido_AII_CAS", "SUBIENDO IMAGEN...", 1);
    $.ajax_postup({
        url:$("#flujoSubirImagenImpedimento_AII_CAS").val()+"&_eventId=subiendoImagen",
        file_ele_ids:['archivoSubirFicheroImagen'],
        tamanio:1,        
        data:{
            idAccion:$("#txtIdAccion").val()           
        },
        fracaso:function(mensaje){            
            $("#tdMensajeSubido_AII_CAS").html("<span class='lbFracaso'>"+mensaje+"</span>");
            $("#btnSubirImagen_AII_CAS").button("option","disabled",false);
        },
        success:function(data){ 
            $("#divSubirImagenImpedimento_AII_CAS").html('');
            $("#divSubirImagenImpedimento_AII_CAS").html(data);
        }
    });
}