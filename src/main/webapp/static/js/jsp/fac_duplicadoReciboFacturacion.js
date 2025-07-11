function inicializar_fac_duplicadoReciboFacturacion(objPeriodo){
    crearComponentesDRF_Fac(objPeriodo);
    asignarEventosDRF_Fac(objPeriodo.listaTipoMotivoImpresion);
    iniciarDRF_Fac();
}
function crearComponentesDRF_Fac(objPeriodo){
    $("#btnImprimirDRF_Fac").button();
    $("#btnBuscarAvanzadaDRF_Fac").button();
    estilizaBoton("#btnImprimirDRF_Fac",BTN.IMPRIMIR);
    estilizaBoton("#btnBuscarAvanzadaDRF_Fac", BTN.BUSCAR);
    buscaEscogeSuministro({
        input:'#txtNumInscripcionDRF_Fac',
        btn:null
    });
    crearPeriodo("#txtMesDRF_Fac", "#txtHPeriodoDRF_Fac", "#txtAnioDRF_Fac", "#txtHPeriodoDRF_Fac", objPeriodo, "#txtNumInscripcionDRF_Fac");
}
function asignarEventosDRF_Fac(listaTipoMotivoImpresion){
    saltoSiguiente("#txtNumInscripcionDRF_Fac", "#txtIdMotivoImpresionDuplicadoDRF_Fac", 'num');
    cargaDataAutoComp(listaTipoMotivoImpresion, "#txtIdMotivoImpresionDuplicadoDRF_Fac", "#txtDescMotivoImpresionDuplicadoDRF_Fac", "#btnImprimirDRF_Fac", null, 1, '9038');
    $("#btnImprimirDRF_Fac").click(function(){
        verificarDatosDRF_Fac();
    });
    $("#btnBuscarAvanzadaDRF_Fac").click(function () {
        $("#btnBuscarAvanzadaDRF_Fac").button('option', 'disabled', true);
        var comp = {
            input: '#txtNumInscripcionDRF_Fac',
            btn: null
        };
        busquedaAvanzadaButton(comp);
        $("#btnBuscarAvanzadaDRF_Fac").button('option', 'disabled', false);
    });
}
function iniciarDRF_Fac(){
    $("#txtNumInscripcionDRF_Fac").focus();
}
function verificarDatosDRF_Fac(){
    var compRutaCrit_MTSD = [
    {
        id:"#txtMesDRF_Fac",
        descripcion:"MES"
    },
    {
        id:"#txtAnioDRF_Fac",
        descripcion:"A&Ntilde;O"
    },{
        id:"#txtNumInscripcionDRF_Fac" , 
        descripcion : "SUMINISTRO"
    },{
        id:"#txtIdMotivoImpresionDuplicadoDRF_Fac" , 
        descripcion : "MOTIVO_DE_IMPRESI\xD3N"
    }
    ];
    var mensaje = evaluarCamposVacios(compRutaCrit_MTSD);
    if($.trim(mensaje).length!=0){
        setMensaje("#mensajeDRF_Fac","CAMPOS FALTANTES: "+mensaje,3);
        return;
    }
    imprimirDRF_Fac();
}
function imprimirDRF_Fac(){
    var exito = false;
    var numSuministro = $("#txtNumInscripcionDRF_Fac").val();
    var idPeriodoAnio = $("#txtAnioDRF_Fac").val();
    var idPeriodoMes = $("#txtMesDRF_Fac").val();
    var idMotivoImpresion = $("#txtIdMotivoImpresionDuplicadoDRF_Fac").val();
    var data={
        idPeriodoMes:idPeriodoMes,
        idPeriodoAnio:idPeriodoAnio,
        numSuministro:numSuministro,
        idMotivoImpresion: idMotivoImpresion
    };
    ajaxGeneral("verificarReciboFacturacionBySuministroPeriodo.htm", data,
        function(){
            $("#btnImprimirDRF_Fac").button('option','disabled',true);
            $("#btnBuscarAvanzadaDRF_Fac").button('option', 'disabled', true);
            setMensaje("#mensajeDRF_Fac","BUSCANDO...",1);
        }, 
        function(datar){
            ejecutarSuccessDefault(datar, 
                function(mensaje, datare){
                    exito = true;
                    $("#mensajeDRF_Fac").html(mensaje);
                    $.download('duplicadoReciboFacturacionBySuministroPeriodo.htm', 'filename=DuplicadoReciboFacturacion&format=pdf&numSuministro=' + numSuministro+'&idPeriodoAnio='+idPeriodoAnio+'&idPeriodoMes='+idPeriodoMes, "btnImprimirDRF_Fac", "mensajeDRF_Fac", "GENERANDO RECIBO FACTURACI\xD3N", "RECIBO GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR RECIBO");
                }, function(mensaje){
                    $("#mensajeDRF_Fac").html(mensaje);
                }, function(mensaje){
                    $("#mensajeDRF_Fac").html(mensaje);
                });
        }, 
        function(a,b,errorThrow){
            $("#mensajeDRF_Fac").html(errorThrow);
        }, 
        function(){
            $("#btnImprimirDRF_Fac").button('option','disabled',false);
            $("#btnBuscarAvanzadaDRF_Fac").button('option', 'disabled', false);
            if(!exito){
                $("#txtNumInscripcionDRF_Fac").focus();
            }
        });
}