function inicializar_cat_adjuntardocumentos(){
    $("#btn_esc_doc").button();
    $("#btn_esc_sube").button();
    estilizaBoton("#btn_esc_sube", BTN.SUBIR_ARCHIVO);
    saltoSiguiente("#txtnumInscripcionSubirFicheroCastro", "#txtIdTipoDocAdjuntoAD_Cat","num");
    saltoSiguiente("#txtnumSolicitudSubirFicheroCastro", "#txtIdTipoDocAdjuntoAD_Cat","num");
    saltoSiguiente("#txtIdTipoDocAdjuntoAD_Cat", "#archivoSubirFicheroCastro");
    
    buscaEscogeSuministro({
        input:'#txtnumInscripcionSubirFicheroCastro',
        btn:'#btn_esc_sube'
    });
    
    buscaEscogeDocumento({
        input:"#txtnumSolicitudSubirFicheroCastro",
        btn:"#btn_esc_sube",
        tipo:TIPO_DOC_BED.SOLICITUD
    }); 
    
    $("#opt1").click(function(){
        $("#txtnumInscripcionSubirFicheroCastro").attr("disabled",false);        
        $("#txtnumSolicitudSubirFicheroCastro").attr("disabled",true);
        $("#btn_esc_doc").button('option','disabled',false);
        $("#btn_esc_doc_sol").button('option','disabled',true);
        $("#txtnumInscripcionSubirFicheroCastro").focus();
        $("#opcionSubirFicheroCastro").val('1');
    });
    $("#opt2").click(function(){
        $("#txtnumInscripcionSubirFicheroCastro").attr("disabled",true);
        $("#txtnumSolicitudSubirFicheroCastro").attr("disabled",false);
        $("#btn_esc_doc").button('option','disabled',true);
        $("#btn_esc_doc_sol").button('option','disabled',false);        
        $("#txtnumSolicitudSubirFicheroCastro").focus();
        $("#opcionSubirFicheroCastro").val('2');
    });
    $("#opt3").click(function(){
        $("#txtnumInscripcionSubirFicheroCastro").attr("disabled",false);
        $("#txtnumSolicitudSubirFicheroCastro").attr("disabled",false);
        $("#btn_esc_doc").button('option','disabled',false);
        $("#btn_esc_doc_sol").button('option','disabled',false);
        $("#txtnumInscripcionSubirFicheroCastro").focus();
        $("#opcionSubirFicheroCastro").val('3');
        saltoSiguiente("#txtnumInscripcionSubirFicheroCastro", "#txtnumSolicitudSubirFicheroCastro");
        saltoSiguiente("#txtnumSolicitudSubirFicheroCastro", "#txtIdTipoDocAdjuntoAD_Cat");
    });
    
    $("#btn_esc_sube").click(function(){ subidmeFicheroCatastroA();});    
}
function subidmeFicheroCatastroA(){
    $("#td_mensaje_subido_esc").html('');
    if($.trim($("#archivoSubirFicheroCastro").val()).length>0){
        if($("#opcionSubirFicheroCastro").val()=='1'){
            if($.trim($("#txtnumInscripcionSubirFicheroCastro").val()).length==0){
                $("#td_mensaje_subido_esc").html('<span class="lbFracaso">ERROR: Ingrese n&uacute;mero de inscripci&oacute;n</span>');
                return;
            }                
        }
        else if($("#opcionSubirFicheroCastro").val()=='2'){
            if($.trim($("#txtnumSolicitudSubirFicheroCastro").val()).length==0){
                $("#td_mensaje_subido_esc").html('<span class="lbFracaso">ERROR: Ingrese n&uacute;mero de solicitud</span>');
                return;
            }                
        }
        else if($("#opcionSubirFicheroCastro").val()=='3'){
            if($.trim($("#txtnumInscripcionSubirFicheroCastro").val()).length==0){
                $("#td_mensaje_subido_esc").html('<span class="lbFracaso">ERROR: Ingrese n&uacute;mero de inscripci&oacute;n</span>');
                return;
            }  
            if($.trim($("#txtnumSolicitudSubirFicheroCastro").val()).length==0){
                $("#td_mensaje_subido_esc").html('<span class="lbFracaso">ERROR: Ingrese n&uacute;mero de solicitud</span>');
                return;
            }                
        }
        if($.trim($("#txtIdTipoDocAdjuntoAD_Cat").val())=='-2'){
            $("#td_mensaje_subido_esc").html('<span class="lbFracaso">ERROR: Seleccione tipo de documento</span>');
            return;
        }            
        $("#btn_esc_sube").button('option','disabled',true);
        $("#td_mensaje_subido_esc").html("");
        $("#dialog-ConfirmSubirArchivoAD_Cat").dialog("open");
    }else{
        $("#td_mensaje_subido_esc").html('<span class="lbFracaso">Complete datos y seleccione archivo</span>');
    }
}