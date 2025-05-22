var total_PRFacturacion;
function inicia_rec_PagarReciboSaneamiento(isCajeroCerrado,isUsuarioEsRecaudador,isCajaDiaAnteriorCerrada,listaTipoPagoRecibo){
    $("#btnBuscarRecibo_PRS").button();
    estilizaBoton("#btnBuscarRecibo_PRS", BTN.BUSCAR);
    $("#btnPagarRecibo_PRS").button();
    estilizaBoton("#btnPagarRecibo_PRS", BTN.ACEPTAR);
    $("#txtImporteEntregado_PRS").attr("disabled",true);
    $("#btnPagarRecibo_PRS").button('option','disabled',true);
    cargaDataAutoComp(listaTipoPagoRecibo, "#txtIdTipoPago_PRS", "#txtDescTipoPago_PRS", "#btnPagarRecibo_PRS",null, 1, null, function(){
        obtenerTipoPagoRecibo("#txtIdTipoPago_PRS", "#txtDescTipoPago_PRS", "#btnPagarRecibo_PRS");
    });
    $("#trEstablecimientoPRS").hide();
    jQuery("#tbDetalle_PRS").jqGrid({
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
        },
        ],
        /*pager: "#ptbDetRecCol_CANREC",*/
        viewrecords: true,
        loadtext:'cargando',
        emptyrecords: 'No hay resultados',
        caption: "DETALLE DEL RECIBO" 
    });
    $.addBtnImprimir("#tbDetalle_PRS");
    crearDialogMensajeConfirmacion( "#dialog-ConfirmarReciboPagar_PRS" , null, function(){
        pagarReciboSaneamiento();
    }, 
    null, "\u00BFDESEA PAGAR EL RECIBO DE FACTURACION?");
        
    saltoSiguiente("#txtSerieRecibo_PRS", "#txtNumeroRecibo_PRS");
    saltoSiguiente("#txtNumeroRecibo_PRS", "#txtVerRecibo_PRS");
    saltoSiguiente("#txtVerRecibo_PRS", "#btnBuscarRecibo_PRS"); 
    saltoSiguiente("#txtIdTipoPago_PRS", "#txtImporteEntregado_PRS");
    saltoSiguiente("#txtImporteEntregado_PRS", "#btnPagarRecibo_PRS","num",2,function(){
        $("#lblVueltoCalculado_PRS").html("");
        if (trim($("#txtImporteEntregado_PRS").val()).length!=0)
        { 
            var vuelto = $("#txtImporteEntregado_PRS").val() - total_PRFacturacion;
            if(vuelto >= 0){              
                $("#lblVueltoCalculado_PRS").html(redondea(vuelto, 2));
                $("#btnPagarRecibo_PRS").button('option','disabled',false);
                setMensaje("#mensaje_PRS", "REVISE VUELTO", 2);
                
            }else// if(trim($("#txtImporteEntregado_PRS").val())!=0)
            {
                setMensaje("#mensaje_PRS", "IMPORTE ENTREGADO DEBE SER MAYOR AL TOTAL A PAGAR", 3);
                $("#btnPagarRecibo_PRS").button('option','disabled',true);
                $("#txtImporteEntregado_PRS").focus();
            }
        }
        else{
            $("#btnPagarRecibo_PRS").button('option','disabled',false);
            setMensaje("#mensaje_PRS", "RECIBO SANEADO", 2);
        }
    });
    
    $("#btnBuscarRecibo_PRS").click(function(){
        detallarReciboSaneamiento();
    })
    $("#btnPagarRecibo_PRS").click(function(){
        if($.trim($("#txtIdTipoPago_PRS").val())==""){
            setMensaje("#mensaje_PRS", "SELECCIONE FORMA DE PAGO", 3);
            $("#txtIdTipoPago_PRS").focus();
        }else{
            $("#dialog-ConfirmarReciboPagar_PRS").dialog("open");
        }
    });    
    $("#txtSerieRecibo_PRS").focus();
   
    if(eval(isCajeroCerrado)){      
        setMensaje("#mensaje_PRS","YA SE EFECTU&Oacute; CIERRE DE CAJA", 3);
        $("#btnBuscarRecibo_PRS").button("option","disabled",true);
        $("#txtSerieRecibo_PRS").attr("disabled",true);
        $("#txtNumeroRecibo_PRS").attr("disabled",true);
        $("#txtVerRecibo_PRS").attr("disabled",true);
        $("#txtImporteEntregado_PRS").attr("disabled",true);
    }else{
        
        if(isUsuarioEsRecaudador!="true"){            
            setMensaje("#mensaje_PRS",isUsuarioEsRecaudador, 3);
            $("#btnBuscarRecibo_PRS").button("option","disabled",true);
            $("#txtSerieRecibo_PRS").attr("disabled",true);
            $("#txtNumeroRecibo_PRS").attr("disabled",true);
            $("#txtVerRecibo_PRS").attr("disabled",true);
            $("#txtImporteEntregado_PRS").attr("disabled",true);
        }else{
            if(isCajaDiaAnteriorCerrada!="true"){
                setMensaje("#mensaje_PRS",isCajaDiaAnteriorCerrada, 3);
                $("#btnBuscarRecibo_PRS").button("option","disabled",true);
                $("#txtSerieRecibo_PRS").attr("disabled",true);
                $("#txtNumeroRecibo_PRS").attr("disabled",true);
                $("#txtVerRecibo_PRS").attr("disabled",true);
                $("#txtImporteEntregado_PRS").attr("disabled",true);
            }
        }
        
    }
}

function detallarReciboSaneamiento(){        
    $("#lblNumRecibo_PRS").val("");
    $("#lblNumSolicitud_PRF").val("");
    $("#lblNumCliente_PRS").val("");
    $("#lblNumDireccion_PRS").val("");
    $("#txtImporteEntregado_PRS").val("");
    $("#lblVueltoCalculado_PRS").html("");
    $("#tbDetalle_PRS").clearGridData();
    var serieRecibo = $.trim($("#txtSerieRecibo_PRS").val()).toUpperCase();
    var codrec=serieRecibo+"-"+$.trim($("#txtNumeroRecibo_PRS").val())+"-"+$.trim($("#txtVerRecibo_PRS").val());
    if(codrec.length<5){        
        $("#mensaje_PRS").html('<span class="lbFracaso">Complete los datos por favor.</span>');
        return;
    } 
    if($("#txtSerieRecibo_PRS").val()=='' || $("#txtNumeroRecibo_PRS").val()=='' || $("#txtVerRecibo_PRS").val()=='') return;
      
    ajaxGeneral("detallarReciboSaneamiento.htm", {
        codrec:codrec
    }, 
    function(){
        $("#btnBuscarRecibo_PRS").blur();
        $("#btnBuscarRecibo_PRS").button("option","disabled",true);
        adcoui("#btnBuscarRecibo_PRS", false);
        adcoui("#btnPagarRecibo_PRS", false);
        $("#txtIdTipoPago_PRS").val("");
        $("#txtDescTipoPago_PRS").val("");
        $("#txtIdTipoPago_PRS").attr("disabled",true);                
        $("#mensaje_PRS").html('<span class="lbinfo">BUSCANDO RECIBO...</span>');
    }, function(datar){
        ejecutarSuccessDefault(datar,
            function(mensaje , data){
                var datare = JSON.parse(data);
                var idEstado=datare.idEstado;
                //var idEstadoReciboAnterior=datare.idEstadoReciboAnterior;
                var idTipoPago=datare.idTipoPago;
                //                var flagJudicial=datare.flagJudicial;
                //                var flagAfectadoNota=datare.flagAfectadoNota;
                //                var flagEnConvenio=datare.flagEnConvenio;
                //                var flagSaneado=datare.flagSaneado;
                var msg=datare.mensaje;
                $("#btnBuscarRecibo_PRS").button("option","disabled",false);
                $("#txtIdTipoPago_PRS").attr("disabled",false);
                $("#lblNumRecibo_PRS").val(datare.codigo_recibo);
                $("#lblNumCliente_PRS").val(datare.nombre_cliente);
                $("#lblNumDireccion_PRS").val(datare.direccion_suministro);
                var contRow = 1;
                jQuery.each(datare.detalle_recibo,function(){
                    this.noimponible = this.noimponible == '0' ? '':'<b>'+Number(this.noimponible).toFixed(2)+' +</b>';
                    this.importe=Number(this.importe).toFixed(2);
                    total_PRFacturacion = this.importe;
                    if(this.servicio == '-1'){
                        this.servicio = '';                       
                        this.descripcion='<b>'+this.descripcion+'</b>';
                        this.importe='<b>'+Number(this.importe).toFixed(2)+'</b>';
                        if(contRow != datare.detalle_recibo.length){
                            this.importe='<b>'+this.importe+'</b>';
                        }else{
                            this.importe="<b class='JQGridFontTotalRow'>"+this.importe+"</b>";
                        }
                    }
                    contRow++;
                }); 
                $("#tbDetalle_PRS").jqGrid('setGridParam',{
                    data:datare.detalle_recibo
                });
                $("#tbDetalle_PRS").trigger('reloadGrid');
                if(idEstado!=1){
                    setMensaje("#mensaje_PRS", msg, 3);
                    //$("#txtSerieRecibo_PRS").focus();
                    $("#txtNumeroRecibo_PRS").focus();
                    $("#txtIdTipoPago_PRS").attr("disabled",true);
                    if(idTipoPago!="0")asignarValorAC("#txtIdTipoPago_PRS", "#txtDescTipoPago_PRS", idTipoPago);                    
                    else if(idTipoPago=="0"){
                        $("#txtIdTipoPago_PRS").val("0");
                        $("#txtDescTipoPago_PRS").val("NO ESPECIFICADO");
                    }
                }else{                    
                    adcoui("#btnPagarRecibo_PRS",true);
                    $("#txtImporteEntregado_PRS").attr("disabled",false);
                    setMensaje("#mensaje_PRS", msg, 2);
                    $("#txtIdTipoPago_PRS").attr("disabled",false);                    
                    asignarValorAC("#txtIdTipoPago_PRS", "#txtDescTipoPago_PRS", 1,null);
                    $("#txtIdTipoPago_PRS").focus();
                } 
            //$("#mensaje_PRS").html(mensaje);
            //$("#txtIdTipoPago_PRS").focus();
            //asignarValorAC("#txtIdTipoPago_PRS", "#txtDescTipoPago_PRS", 1);
                
            },function(mensaje){
                $("#mensaje_PRS").html(mensaje);
                $("#txtSerieRecibo_PRS").focus();
            },function(mensaje){
                $("#mensaje_PRS").html(mensaje);
                $("#txtSerieRecibo_PRS").focus();
            });
    }, function(){}, function(){        
        $("#btnBuscarRecibo_PRS").button("option","disabled",false);
    });
}
function pagarReciboSaneamiento(){
    $("#mensaje_PRS").html('<span class="lbinfo">PAGANDO RECIBO...</span>');
    $("#btnBuscarRecibo_PRS").blur();
//    var codrec=$("#lblNumRecibo_PRS").val();
//    var idTipoPago=$.trim($("#txtIdTipoPago_PRS").val());
     var data = {
        codigoRecibo: $("#lblNumRecibo_PRS").val(),
        idTipoPagoT: $.trim($("#txtIdTipoPago_PRS").val()),
        montoEntregado: $.trim($("#txtImporteEntregado_PRS").val()),
        montoVuelto: $.trim($("#lblVueltoCalculado_PRS").html())
    };
    var exito = false;
    ajaxGeneral("pagarReciboSaneamiento.htm", {
//        codrec:codrec,
//        idTipoPago:idTipoPago
        datos:JSON.stringify(data)
    }, function(){
        adcoui("#btnBuscarRecibo_PRS", false);
    //adcoui("#btnPagarRecibo_PRS", false);
    },
    function(datar){
        ejecutarSuccessDefault(datar,
            function(mensaje , datar){
                var data = JSON.parse(datar);
                $("#mensaje_PRS").html(mensaje);
                $("#txt_codigoreciboREC1").focus();                     
                exito = true;
                imprimirTicket_PRS(data.idCorrTicket);
                if (flagPendienteMarcacionMARD_Rec) {
                        $("#btnContinuarMARD_Rec").click();
                }
            },function(mensaje){
                $("#mensaje_PRS").html(mensaje);
            },function(mensaje){
                $("#mensaje_PRS").html(mensaje);
            });
        adcoui("#btnBuscarRecibo_PRS", true);
    }, function(){}, function(){
        if(exito===false){
            adcoui("#btnPagarRecibo_PRS", true);
        }
        $("#txtSerieRecibo_PRS").focus();
            
    });  
}

function imprimirTicket_PRS(idCorrTicket){
    imprimirTicket(idCorrTicket,false);
}