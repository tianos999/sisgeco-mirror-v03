var total_PRFacturacion;
function inicia_rec_PagarReciboFacturacion(isCajeroCerrado,isUsuarioEsRecaudador,isCajaDiaAnteriorCerrada,listaTipoPagoRecibo){
    $("#btnBuscarRecibo_PRF").button();
    estilizaBoton("#btnBuscarRecibo_PRF", BTN.BUSCAR);
    $("#btnPagarRecibo_PRF").button();
    estilizaBoton("#btnPagarRecibo_PRF", BTN.ACEPTAR);
    $("#txtImporteEntregado_PRF").attr("disabled",true);
    $("#btnPagarRecibo_PRF").button('option','disabled',true);
    cargaDataAutoComp(listaTipoPagoRecibo, "#txtIdTipoPago_PRF", "#txtDescTipoPago_PRF", "#btnPagarRecibo_PRF",null, 1, null,function(){
        obtenerTipoPagoRecibo("#txtIdTipoPago_PRF", "#txtDescTipoPago_PRF", "#btnPagarRecibo_PRF");
    });
    $("#trEstablecimientoPRF").hide();
    creaTabla_PRF();
    $.addBtnImprimir("#tbDetalle_PRF");
    crearDialogMensajeConfirmacion( "#dialog-ConfirmarReciboPagar_PRF" , null, function(){
        pagarReciboFacturacion();
    }, 
    null, "\u00BFDESEA PAGAR EL RECIBO DE FACTURACION?");
        
    saltoSiguiente("#txtSerieRecibo_PRF", "#txtNumeroRecibo_PRF");
    saltoSiguiente("#txtNumeroRecibo_PRF", "#txtVerRecibo_PRF");
    saltoSiguiente("#txtVerRecibo_PRF", "#btnBuscarRecibo_PRF"); 
    saltoSiguiente("#txtIdTipoPago_PRF", "#txtImporteEntregado_PRF");
    saltoSiguiente("#txtImporteEntregado_PRF", "#btnPagarRecibo_PRF","num",2,function(){
        $("#lblVueltoCalculado_PRF").html("");
        if (trim($("#txtImporteEntregado_PRF").val()).length!=0)
        {
            var vuelto = $("#txtImporteEntregado_PRF").val() - total_PRFacturacion;
            if(vuelto >= 0){
                $("#lblVueltoCalculado_PRF").html(redondea(vuelto, 2));
                $("#btnPagarRecibo_PRF").button('option','disabled',false);
                setMensaje("#mensaje_PRF", "REVISE VUELTO", 2);
            }
            else //if(trim($("#txtImporteEntregado_PRF").val())!=0)
            {
                setMensaje("#mensaje_PRF", "IMPORTE ENTREGADO DEBE SER MAYOR AL TOTAL A PAGAR", 3);
                $("#btnPagarRecibo_PRF").button('option','disabled',true);
                $("#txtImporteEntregado_PRF").focus();
            }
        }
        else{
            $("#btnPagarRecibo_PRF").button('option','disabled',false);
            setMensaje("#mensaje_PRF", "RECIBO FACTURACI\xD3N PENDIENTE DE PAGO", 2);
        }
    });
    
    $("#btnBuscarRecibo_PRF").click(function(){  
        detallarReciboFacturacion();
    });
    $("#btnPagarRecibo_PRF").click(function(){
        if($.trim($("#txtIdTipoPago_PRF").val())==""){
            setMensaje("#mensaje_PRF", "SELECCIONE FORMA DE PAGO", 3);
            $("#txtIdTipoPago_PRF").focus();
        }else{
            $("#dialog-ConfirmarReciboPagar_PRF").dialog("open");
        }
    });
    $("#txtSerieRecibo_PRF").focus();
   
    if(eval(isCajeroCerrado)){
        setMensaje("#mensaje_PRF","YA SE EFECTU&Oacute; CIERRE DE CAJA", 3);
        $("#btnBuscarRecibo_PRF").button("option","disabled",true);
        $("#txtSerieRecibo_PRF").attr("disabled",true);
        $("#txtNumeroRecibo_PRF").attr("disabled",true);
        $("#txtVerRecibo_PRF").attr("disabled",true);
        $("#txtImporteEntregado_PRF").attr("disabled",true);
    }else{
        
        if(isUsuarioEsRecaudador!="true"){
            setMensaje("#mensaje_PRF",isUsuarioEsRecaudador, 3);
            $("#btnBuscarRecibo_PRF").button("option","disabled",true);
            $("#txtSerieRecibo_PRF").attr("disabled",true);
            $("#txtNumeroRecibo_PRF").attr("disabled",true);
            $("#txtVerRecibo_PRF").attr("disabled",true);
            $("#txtImporteEntregado_PRF").attr("disabled",true);
        }else{
            if(isCajaDiaAnteriorCerrada!="true"){
                setMensaje("#mensaje_PRF",isCajaDiaAnteriorCerrada, 3);
                $("#btnBuscarRecibo_PRF").button("option","disabled",true);
                $("#txtSerieRecibo_PRF").attr("disabled",true);
                $("#txtNumeroRecibo_PRF").attr("disabled",true);
                $("#txtVerRecibo_PRF").attr("disabled",true);
                $("#txtImporteEntregado_PRF").attr("disabled",true);
            }
        }
        
    }
    buscaEscogeReciboFacturacion({
        input:"#txtVerRecibo_PRF",
        btn:"#btnBuscarRecibo_PRF",
        serieRecFac:"#txtSerieRecibo_PRF",
        numeroRecFac:"#txtNumeroRecibo_PRF",
        verificacionRecFac:"#txtVerRecibo_PRF"
    });
    buscaEscogeReciboFacturacion({
        input:"#txtSerieRecibo_PRF",
        btn:"#btnBuscarRecibo_PRF",
        serieRecFac:"#txtSerieRecibo_PRF",
        numeroRecFac:"#txtNumeroRecibo_PRF",
        verificacionRecFac:"#txtVerRecibo_PRF"
    });
    buscaEscogeReciboFacturacion({
        input:"#txtNumeroRecibo_PRF",
        btn:"#btnBuscarRecibo_PRF",
        serieRecFac:"#txtSerieRecibo_PRF",
        numeroRecFac:"#txtNumeroRecibo_PRF",
        verificacionRecFac:"#txtVerRecibo_PRF"
    });
    crearDialogReapertura_PRF();
}

function creaTabla_PRF(){
    jQuery("#tbDetalle_PRF").jqGrid({
        datatype: "local",
        height: 'auto',
        width:'700',
        rowNum: 10,
        rowList: [10],
        colNames:['N\u00B0 Concepto','Descripcion', 'No Imponible', 'Importe'],
        colModel:[
        {
            name:'servicio',
            index:'servicio', 
            width:100,
            align:"center",
            sortable:false
        },

        {
            name:'descripcion',
            index:'descripcion', 
            width:300,
            align:"left",
            sortable:false
        },
        {
            name:'noimponible',
            index:'noimponible', 
            width:150,
            align:"right",
            sortable:false
        },
        {
            name:'importe',
            index:'importe', 
            width:150,
            align:"right",
            sortable:false
        }
        ],
        /*pager: "#ptbDetRecCol_CANREC",*/
        viewrecords: true,
        loadtext:'cargando',
        pager: "ptbDetalle_PRF",
        emptyrecords: 'No hay resultados',
        caption: "DETALLE DEL RECIBO" 
    });
}
function detallarReciboFacturacion(){
    $("#lblNumRecibo_PRF").val("");
    $("#id_fechaVencimiento_PRF").val("");
    $("#lblNumSolicitud_PRF").val("");
    $("#lblNumCliente_PRF").val("");
    $("#lblNumSuministro_PRF").val("");
    $("#lblNumDireccion_PRF").val("");
    $("#txtImporteEntregado_PRF").val("");
    $("#lblVueltoCalculado_PRF").html("");
    $("#tbDetalle_PRF").clearGridData();
    var codrec=$.trim($("#txtSerieRecibo_PRF").val())+"-"+$.trim($("#txtNumeroRecibo_PRF").val())+"-"+$.trim($("#txtVerRecibo_PRF").val());
    if(codrec.length<5){
        $("#mensaje_PRF").html('<span class="lbFracaso">Complete los datos por favor.</span>');
        return;
    }
    if($("#txtSerieRecibo_PRF").val()=='' || $("#txtNumeroRecibo_PRF").val()=='' || $("#txtVerRecibo_PRF").val()=='') return;
      
    ajaxGeneral("detallarrecibofacturacion.htm", {
        codrec:codrec
    }, 
    function(){
        $("#btnBuscarRecibo_PRF").blur();
        $("#btnBuscarRecibo_PRF").button("option","disabled",true);
        adco("#txtImporteEntregado_PRF",false);
        adcoui("#btnBuscarRecibo_PRF", false);
        adcoui("#btnPagarRecibo_PRF", false);
        $("#txtIdTipoPago_PRF").val("");
        $("#txtDescTipoPago_PRF").val("");
        $("#txtIdTipoPago_PRF").attr("disabled",true);
        $("#mensaje_PRF").html('<span class="lbinfo">BUSCANDO RECIBO...</span>');
    }, function(datar){
        ejecutarSuccessDefault(datar,
            function(mensaje , data){
                var datare = JSON.parse(data);
//                var idEstado=datare.idEstado;
//                var idEstadoReciboAnterior=datare.idEstadoReciboAnterior;
                var idTipoPago=datare.idTipoPago;
//                var flagJudicial=datare.flagJudicial;
                //var flagAfectadoNota=datare.flagAfectadoNota;
                //var flagEnConvenio=datare.flagEnConvenio;
                //var flagSaneado=datare.flagSaneado;
                var aptoParaPagar= datare.aptoParaPagar;
                var fechaVencimiento = datare.fechaVencimientoRecibo;
                var msg=datare.mensaje;
                $("#btnBuscarRecibo_PRF").button("option","disabled",false);
                $("#txtIdTipoPago_PRF").attr("disabled",false);
                $("#lblNumRecibo_PRF").val(datare.codigo_recibo);
                $("#id_fechaVencimiento_PRF").val(fechaVencimiento);
                $("#lblNumSuministro_PRF").val(datare.nro_suministro);
                $("#lblNumCliente_PRF").val(datare.nombre_cliente);
                $("#lblNumDireccion_PRF").val(datare.direccion_suministro);
                var contRow = 1;
                jQuery.each(datare.detalle_recibo,function(){                    
                    this.importe=Number(this.importe).toFixed(2);
                    total_PRFacturacion = this.importe;
                    var mas="";
                    if(this.servicio == '-1'){
                        this.servicio = '';
                        this.descripcion='<b>'+this.descripcion+'</b>';
                        this.importe=Number(this.importe).toFixed(2);
                        if(contRow != datare.detalle_recibo.length){
                            this.importe='<b>'+this.importe+'</b>';
                        }else{
                            this.importe="<b class='JQGridFontTotalRow'>"+this.importe+"</b>";
                        }
                        mas=" +";
                    }
                    this.noimponible = this.noimponible == '0' ? '':'<b>'+Number(this.noimponible).toFixed(2)+mas+'</b>';
                    contRow++;
                }); 
                $("#tbDetalle_PRF").jqGrid('setGridParam',{
                    data:datare.detalle_recibo
                });
                $("#tbDetalle_PRF").trigger('reloadGrid');
                if(aptoParaPagar==1){//se puede pagar
                    adcoui("#btnPagarRecibo_PRF",true);
                    adco("#txtImporteEntregado_PRF",true);
                    setMensaje("#mensaje_PRF", msg, 2);
                    $("#txtIdTipoPago_PRF").attr("disabled",false);
                    asignarValorAC("#txtIdTipoPago_PRF", "#txtDescTipoPago_PRF", 1,null);
                    $("#txtIdTipoPago_PRF").focus();
                }else{
                    //if(flagSaneado || flagJudicial || flagEnConvenio || flagAfectadoNota || idEstado!=1 || (idEstado==1 && (idEstadoReciboAnterior==1 || idEstadoReciboAnterior==5 || idEstadoReciboAnterior==6))){
                    setMensaje("#mensaje_PRF", msg, 3);
                    //$("#txtSerieRecibo_PRF").focus();
                    $("#txtNumeroRecibo_PRF").focus();
                    $("#txtIdTipoPago_PRF").attr("disabled",true);
                    if(idTipoPago!="0")asignarValorAC("#txtIdTipoPago_PRF", "#txtDescTipoPago_PRF", idTipoPago);
                    else if(idTipoPago=="0"){
                        $("#txtIdTipoPago_PRF").val("0");
                        $("#txtDescTipoPago_PRF").val("NO ESPECIFICADO");
                    }
                } 
            //$("#mensaje_PRF").html(mensaje);
            //$("#txtIdTipoPago_PRF").focus();
            //asignarValorAC("#txtIdTipoPago_PRF", "#txtDescTipoPago_PRF", 1);
                
            },function(mensaje){
                $("#mensaje_PRF").html(mensaje);
                $("#txtSerieRecibo_PRF").focus();
            },function(mensaje){
                $("#mensaje_PRF").html(mensaje);
                $("#txtSerieRecibo_PRF").focus();
            });
    }, function(){}, function(){
        $("#btnBuscarRecibo_PRF").button("option","disabled",false);
    });
}
function pagarReciboFacturacion(){
    $("#mensaje_PRF").html('<span class="lbinfo">PAGANDO RECIBO...</span>');
    $("#btnBuscarRecibo_PRF").blur();
    var data = {
        codigoRecibo: $("#lblNumRecibo_PRF").val(),
        idTipoPagoT: $.trim($("#txtIdTipoPago_PRF").val()),
        montoEntregado: $.trim($("#txtImporteEntregado_PRF").val()),
        montoVuelto: $.trim($("#lblVueltoCalculado_PRF").html())
    };
//    var codrec=$("#lblNumRecibo_PRF").val();
//    var idTipoPago=$.trim($("#txtIdTipoPago_PRF").val());
    var exito = false;
    ajaxGeneral("pagarReciboFacturacion.htm", {
//        codrec:codrec,
//        idTipoPago:idTipoPago
        datos:JSON.stringify(data)
    }, function(){
        adcoui("#btnBuscarRecibo_PRF", false);
        adcoui("#btnPagarRecibo_PRF", false);
    },
    function(datar){
        ejecutarSuccessDefault(datar,
            function(mensaje , datar){
                var data = JSON.parse(datar);
                $("#mensaje_PRF").html(mensaje);
                $("#txtSerieRecibo_PRF").focus();
                adco("#txtImporteEntregado_PRF",false);
                exito = true;
                $(".cl_recibo_PRF").val("");                
                imprimirTicket_PRF(data.idCorrTicket);
                evaluarSolicitaReapertura_PRF(data);
                $("#txtSerieRecibo_PRF").focus();
            },function(mensaje){
                $("#mensaje_PRF").html(mensaje);
            },function(mensaje){
                $("#mensaje_PRF").html(mensaje);
            });
        adcoui("#btnBuscarRecibo_PRF", true);
    }, function(){}, function(){
        if(exito===false){
            adcoui("#btnPagarRecibo_PRF", true);
            adco("#txtImporteEntregado_PRF",true);
        }
        $("#txtSerieRecibo_PRF").focus();            
    });
}
function imprimirTicket_PRF(idCorrTicket){
    imprimirTicket(idCorrTicket,false);
}
//*****************************************************************************************************************
//**************************************** EMPIEZA SOLICITUD DE REAPERTURA ****************************************
function evaluarSolicitaReapertura_PRF(data) {
    if (data.puedeSolicitarReapertura === true) {
        $("#dialog-EvaluacionReapertura_PRF").dialog("open");
    }
}
function crearDialogReapertura_PRF() {
    crearDialog({
        div: "#dialog-EvaluacionReapertura_PRF",
        escape: true,
        titulo: "SOLICITUD DE REAPERTURA",
        funcionOpen: null,
        ancho: 380,
        alto: 160,
        contenido: "<center>EL SUMINISTRO TIENE CONEXI&Oacute;N CORTADA Y PRESENTA S&Oacute;LO UN RECIBO PENDIENTE, </BR> &#191;DESEA SOLICITAR REAPERTURA?</BR></BR><label id='lblMensajeReapertura_PRF'></label></center>",
        botones: [
            {
                text: "SI, PAGAR HOY",
                click: function() {
                    solicitarReaperturaPagoHoy_PRF();
                }
            },
            {
                text: "SI, PROXIMO MES",
                click: function() {
                    solicitarReaperturaProxMes_PRF();
                }
            }, {
                text: "NO, GRACIAS",
                click: function() {
                    noSolicitarReapertura_PRF();
                }
            }
        ],
        funcionClose: function() {
            adBotonesDialogReapertura_PRF(true);
        }
    });
}
function adBotonesDialogReapertura_PRF(modo) {
    adButtonDialog({
        dialog: "#dialog-EvaluacionReapertura_PRF",
        buttonText: "SI, PAGAR HOY",
        habilitado: modo
    });
    adButtonDialog({
        dialog: "#dialog-EvaluacionReapertura_PRF",
        buttonText: "SI, PROXIMO MES",
        habilitado: modo
    });
    adButtonDialog({
        dialog: "#dialog-EvaluacionReapertura_PRF",
        buttonText: "NO, GRACIAS",
        habilitado: modo
    });
}

function solicitarServicioReapertura_PRF(sol) {
    var exito = false;
    ajaxGeneral(sol.URL, sol.dataPost, function() {
        setMensaje(sol.idLblMsg, "REGISTRANDO SOLICITUD...", MSG.INFO);
        adBotonesDialogReapertura_PRF(false);
    }, function(datar) {
        ejecutarSuccessDefault(datar, function(mensaje, data) {
            setMensaje("#mensaje_PRF", mensaje, MSG.INFO2);
            imprimeReciboColateral_PRF(JSON.parse(data));
            exito = true;
        }, function(mensaje) {
            setMensaje(sol.idLblMsg, mensaje, MSG.FRACASO);
        }, function(mensaje) {
            setMensaje(sol.idLblMsg, mensaje, MSG.FRACASO);
        });
    }, function(a, b, error) {
        setMensaje(sol.idLblMsg, mensaje, MSG.EXCEPTION);
    }, function() {
        if (exito !== true) {
            adBotonesDialogReapertura_PRF(true);
        } else {
            $("#dialog-EvaluacionReapertura_PRF").dialog("close");
            if (sol.funcionExito !== undefined && sol.funcionExito !== null) {
                sol.funcionExito();
            }
        }
    });
}

function solicitarReaperturaProxMes_PRF() {
    var solicitud = {
        numInscripcion: $("#lblNumSuministro_PRF").val(),
        idLblMsg: "#lblMensajeReapertura_PRF",
        dataPost: {
            numInscripcion: $("#lblNumSuministro_PRF").val()
        },
        URL: "solicitudReaperturaProxMes.htm"
    };
    console.log("pmes");
    solicitarServicioReapertura_PRF(solicitud);
}

function solicitarReaperturaPagoHoy_PRF() {
    var solicitud = {
        numInscripcion: $("#lblNumSuministro_PRF").val(),
        idLblMsg: "#lblMensajeReapertura_PRF",
        dataPost: {
            numInscripcion: $("#lblNumSuministro_PRF").val()
        },
        URL: "solicitudReaperturaSimple.htm"
    };
    console.log("hoy");
    solicitarServicioReapertura_PRF(solicitud);
}
function noSolicitarReapertura_PRF() {
    $("#dialog-EvaluacionReapertura_PRF").dialog("close");
}
function imprimeReciboColateral_PRF(data) {
    if (data.generaRecibo === true) {        
        $.download('GenerarRep_Mac_Recibo_Solitud.htm', 'filename=reporte&format=pdf&nro_solicitud=' + data.numSolicitud, "", "", "", "", "");
        return;
    }
}