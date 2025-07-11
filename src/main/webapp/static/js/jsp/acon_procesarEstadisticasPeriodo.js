function inicializar_acon_procesarEstadisticasPeriodo(listaProvincias,usuarioProvincia,
    usuarioDistrito,usuarioZonal){

    obtenerCategorias("#txtIdCategoriaACP", "#txtDescCategoriaACP", "#txtPeriodoACP");
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaACP",
        descCompProvincia : "#txtDescProvinciaACP",
        idCompDistrito : "#txtIdDistritoACP",
        descCompDistrito : "#txtDescDistritoACP",
        idCompSiguiente : "#txtIdCategoriaACP"
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    crearDialogMensajeConfirmacion("#dialog-mensajeConfirmacionPEP_Acon", null,
        function(){
            funcion_acprocesar_estadisticas();
            $("#dialog-mensajeConfirmacionPEP_Acon").dialog('close');
        },
        function(){
            $("#btnACProcesarEstadisticas").button("option","disabled", false);
            $("#dialog-mensajeConfirmacionPEP_Acon").dialog('close');
        },
        "Este periodo ya ha sido procesado anteriormente. &#191;Desea procesarlo otra vez?");
    $("#btnACConsultarPeriodos").click(function(){
        $("#mensajeACPEPPinfo").html("");
        if(verificarEntradasACPEPC()==true)funcion_cargar_acPeriodos_procesados();
    });
    $("#btnACProcesarEstadisticas").click(function(){
        $("#mensaACPEPCinfo").html("");
        if(verificarEntradasACPEPP()==true)funcion_acprocesar();
    });      
    $("#txtPeriodoACP").keypress(function(event){
        if(event.which==13){
            $("#btnACProcesarEstadisticas").focus();
            return false;
        }
    });
$("#txtPeriodoConsultar").keypress(function(event){
    if(event.which==13){
        $("#btnACConsultarPeriodos").focus();
        return false;
    }
});
$("#btnACProcesarEstadisticas").button();
$("#btnACConsultarPeriodos").button();
estilizaBoton("#btnACProcesarEstadisticas", BTN.GENERAR);
estilizaBoton("#btnACConsultarPeriodos", BTN.BUSCAR);
}

function funcion_acprocesar_estadisticas(){
    var data=[];
    data.provincia=$("#txtIdProvinciaACP").val();
    data.distrito=$("#txtIdDistritoACP").val();
    data.categoria=$("#txtIdCategoriaACP").val();
    data.periodo=$("#txtPeriodoACP").val();
    ajaxGeneral( "acprocesarestadisticas.htm", data, 
        function(){
            $("#btnACProcesarEstadisticas").button("option","disabled", true);
        },
        function(datar){
            ejecutarSuccessDefault(datar,
                function(msg,datar){
                    $("#mensajeACPEPPinfo").html(msg);
                    $("#txtPeriodoConsultar").attr("value",$("#txtPeriodoACP").attr("value"));
                    funcion_cargar_acPeriodos_procesados();
                },
                function(msg){
                    $("#mensajeACPEPPinfo").html(msg);
                },
                function(msg){
                    $("#mensajeACPEPPinfo").html(msg);
                });

        },
        function(){},
        function(){
            $("#btnACProcesarEstadisticas").button("option","disabled", false);
            $("#lblProcesandoAC").html("");
            $("#mensajeACPEPPinfo").html("<span class='lbinfo2'>Se ha procesado el periodo: "+$("#txtPeriodoACP").val()+" del distrito "+$("#txtDescDistritoACP").val()+" en la provincia "+$("#txtDescProvinciaACP").val()+" para las categorias "+$("#txtDescCategoriaACP").val()+"</span>");
        });
}