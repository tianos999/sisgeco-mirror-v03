function inicializar_cob_generarFacturacionCortada(listaService,fechaActual){
    crearComponentesGFC_Cob(listaService);
    asignarEventosGFC_Cob(fechaActual);    
    iniciarGFC_Cob();
}

function crearComponentesGFC_Cob(listaService){
    $("#btnCerrarGFC_Cob").button();
    $("#btnGenerarFacturacionCortadaGFC_Cob").button();
    $("#btnDescargarGFC_Cob").button();
    estilizaBoton("#btnCerrarGFC_Cob", BTN.CANCELAR);
    estilizaBoton("#btnGenerarFacturacionCortadaGFC_Cob", BTN.GENERAR);
    estilizaBoton("#btnDescargarGFC_Cob", BTN.DESCARGAR_ARCHIVO);
    saltoSiguiente("#txtNumeroContratoGFC_Cob", "#txtFechaCelebracionContratoGFC_Cob");
    saltoSiguiente("#txtFechaCelebracionContratoGFC_Cob", "#btnGenerarFacturacionCortadaGFC_Cob");
    cargaDataAutoComp(listaService, "#txtIdServiceGFC_Cob", "#txtDescServiceGFC_Cob", "#txtNumeroContratoGFC_Cob", function(){});
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGenerarFacturacionCortadaGFC_Cob",null,
        function(){
            generarFacturacionCortadaGFC_Cob();
        },
        null ,"&#191; EST\xC1 SEGURO DE GENERAR FACTURACI&Oacute;N CORTADA ?" );  
    crearDialogMensajeConfirmacion("#dialog-CerrarPestaniaFacturacionCortadaGFC_Cob", null, function(){
        cerrarPestania();
    }, null,"&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A FACTURACI\xD3N CORTADA ?");    
}
function asignarEventosGFC_Cob(fechaActual){
    $("#btnCerrarGFC_Cob").click(function(){
        $("#dialog-CerrarPestaniaFacturacionCortadaGFC_Cob").dialog("open");
    });
    $("#txtFechaCelebracionContratoGFC_Cob").datepicker({
        changeMonth: true, 
        changeYear: true,
        dateFormat:'dd/mm/yy',
        maxDate: fechaActual
        
    });
    $("#btnGenerarFacturacionCortadaGFC_Cob").click(function(){
        var prueba = [{
            id:"#txtIdServiceGFC_Cob",
            descripcion:"SERVICE"
        },{
            id:"#txtNumeroContratoGFC_Cob",
            descripcion:"N&Uacute;MERO_CONTRATO"
        },{
            id:"#txtFechaCelebracionContratoGFC_Cob",
            descripcion:"FECHA_CONTRATO"
        }];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!==0){
            $("#mensajeGFC_Cob").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            $("#mensajeGFC_Cob").html("<span class='lbinfo'>SELECCIONE PAR&Aacute;METROS</span>");
            $("#dialog-ConfirmaGenerarFacturacionCortadaGFC_Cob").dialog("open");
        }
    });
    
    $("#btnDescargarGFC_Cob").click(function(){
        generarReporteFacturacionCortadaGFC_Cob();
    });
}
function generarReporteFacturacionCortadaGFC_Cob(){
    $("#txtIdServiceGFC_Cob").focus();
    var idContratoService= $("#txtHIdCorrContratoServiceGFC_Cob").val();
    $.download('emitirArchivoFacturacionCortada.htm','filename=reporte&format=xls&idContratoService='+idContratoService,"btnDescargarGFC_Cob","mensajeGFC_Cob");
}
function iniciarGFC_Cob(){
    $("#btnDescargarGFC_Cob").hide();
    $("#txtIdServiceGFC_Cob").focus();
}
function generarFacturacionCortadaGFC_Cob(){
    var data = new Object();
    data.idService = $("#txtIdServiceGFC_Cob").val();
    data.numContrato = esn($("#txtNumeroContratoGFC_Cob").val());
    data.fechaContrato = $("#txtFechaCelebracionContratoGFC_Cob").val();
    
    ajaxGeneral("generarFacturacionCortadaGFC_Cob.htm", data, function(){
        $("#btnGenerarFacturacionCortadaGFC_Cob").button("option","disabled",true);
        $("#btnCerrarGFC_Cob").button("option","disabled",true);
        $("#mensajeGFC_Cob").html("<span class='lbinfo'>GENERANDO FACTURACI&Oacute;N CORTADA...</span>");
        $("#txtHIdCorrContratoServiceGFC_Cob").val("");
        $("#btnDescargarGFC_Cob").hide();
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#txtHIdCorrContratoServiceGFC_Cob").val(data);
            $("#mensajeGFC_Cob").html(msg);
            $("#btnDescargarGFC_Cob").show();
        }, function(msg){
            $("#mensajeGFC_Cob").html(msg);
            $("#btnGenerarFacturacionCortadaGFC_Cob").button("option","disabled",false);
        }, function(msg){
            $("#mensajeGFC_Cob").html(msg);
            $("#btnGenerarFacturacionCortadaGFC_Cob").button("option","disabled",false);
        });
    }, function(){
    }, function(){
        $("#btnCerrarGFC_Cob").button("option","disabled",false);
    });
}