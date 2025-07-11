var total_CANREColateral;
function inicia_rec_PagarReciboColateral(isCajeroCerrado,isUsuarioEsRecaudador,isCajaDiaAnteriorCerrada,listaTipoPagoRecibo){
    verificarAccesoUsuarioHost(["#txt_codigoreciboREC1","#txt_codigoreciboREC2","#txt_codigoreciboREC3"], "#btn_buscarrecibo_CANREC", "#mensaCANREC");
    cargaDataAutoComp(listaTipoPagoRecibo, "#txtIdTipoPago_CANREC", "#txtDescTipoPago_CANREC", "#txtImporteEntregado_CANREC",function(id){
        var compHtml = {
            clDivComplemento : ".divComplementoTP_CANREC",
            idTdComplemento : "#tdComplementarios_CANREC",
            idDivComplTarjeta : "#divComplemTarjeta_CANREC",
            idDivComplCheque : "#divComplemCheque_CANREC",
            idDivComplTransferencia : "#divComplemTransferencia_CANREC",
            idDivComplPagoMixto : "#divComplemPagoMixto_CANREC",
            idTxtNumOperacion : "#txtNumOperacionPos_CANREC",
            idTxtCodCheque : "#txtCodCheque_CANREC",
            idTxtCodTransferencia : "#txtCodTransferencia_CANREC",
            idDivDialogPagoMixto : "#dialog-PagoMixto_CANREC",
            idTxtImporteEntregado : "#txtImporteEntregado_CANREC"
        };
        mostrarComplementariosAlPagar(id, compHtml);
    }, 1, null,
        function(){
            obtenerTipoPagoRecibo("#txtIdTipoPago_CANREC", "#txtDescTipoPago_CANREC", "#txtImporteEntregado_CANREC");
        }
    );    
    $("#divcancelarReciboREC").hide();
    $("#btn_buscarrecibo_CANREC").button();
    $("#trEstablecimientoCANREC").hide();
    $("#lbl_establecimientoCANREC").html("&nbsp;");
    $("#txtImporteEntregado_CANREC").attr("disabled",true);
    $("#tbDetRecCol_CANREC").clearGridData();
    estilizaBoton("#btn_buscarrecibo_CANREC", BTN.BUSCAR);
    $("#btn_cancelarrecibo_CANREC").button();
    estilizaBoton("#btn_cancelarrecibo_CANREC", BTN.ACEPTAR);
    $("#btn_cancelarrecibo_CANREC").button('option','disabled',true);
    $("#btnImprimirDuplicadoTicket_CANREC").button();
    estilizaBoton("#btnImprimirDuplicadoTicket_CANREC", BTN.IMPRIMIR);
    $("#btnImprimirDuplicadoTicket_CANREC").hide();
    jQuery("#tbDetRecCol_CANREC").jqGrid({
        datatype: "local",
        height: 'auto',
        width:'700',
        rowNum: 10,
        rowList: [10],
        colNames:['N\u00B0 SERVICIO','DESCRIPCI&Oacute;N', 'MONTO'],
        colModel:[
        {
            name:'num_servicio',
            index:'num_servicio', 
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
            name:'total',
            index:'total', 
            sorttype:'float',
            width:100,
            align:"right",
            sortable:false
        }
        ],
        /*pager: "#ptbDetRecCol_CANREC",*/
        viewrecords: true,
        pager: "#ptbDetRecCol_CANREC",
        loadtext:'cargando',
        emptyrecords: 'No hay resultados',
        caption: "DETALLE DEL RECIBO COLATERAL" 
    });
    $.addBtnImprimir("#tbDetRecCol_CANREC");        
    crearDialogMensajeConfirmacion( "#dialog-ConfirmaPagarCANREC_Cat" , null, function(){
        pagarrecibo();
    }, 
    null, "\u00BFDESEA PAGAR EL RECIBO COLATERAL?");
    crearTablaListaPagoMixto('#tbListTiposPagosPM_CANREC', obtenerListaTipoPagosPagoMixto($.grep(listaTipoPagoRecibo, function(tipoPago){
        return tipoPago.id.toString() !== TIPO_PAGO_RECIBO.PAGO_MIXTO.toString();
    })));
    crearDialogPagoMixto('#dialog-PagoMixto_CANREC', "#tbListTiposPagosPM_CANREC", "#txtImporteEntregado_CANREC", "#mensajePM_CANREC");
    
    buscaEscogeReciboColateral({
        input:"#txt_codigoreciboREC1",
        btn:"#btn_buscarrecibo_CANREC",
        serieRecCol:"#txt_codigoreciboREC1",
        numeroRecCol:"#txt_codigoreciboREC2",
        verificacionRecCol:"#txt_codigoreciboREC3"
    });
    buscaEscogeReciboColateral({
        input:"#txt_codigoreciboREC2",
        btn:"#btn_buscarrecibo_CANREC",
        serieRecCol:"#txt_codigoreciboREC1",
        numeroRecCol:"#txt_codigoreciboREC2",
        verificacionRecCol:"#txt_codigoreciboREC3"
    });
    buscaEscogeReciboColateral({
        input:"#txt_codigoreciboREC3",
        btn:"#btn_buscarrecibo_CANREC",
        serieRecCol:"#txt_codigoreciboREC1",
        numeroRecCol:"#txt_codigoreciboREC2",
        verificacionRecCol:"#txt_codigoreciboREC3"
    });
    
    saltoSiguiente("#txt_codigoreciboREC1", "#txt_codigoreciboREC2");
    saltoSiguiente("#txt_codigoreciboREC2", "#txt_codigoreciboREC3");
    saltoSiguiente("#txt_codigoreciboREC3", "#btn_buscarrecibo_CANREC"); 
    saltoSiguiente("#txtNumOperacionPos_CANREC", "#txtImporteEntregado_CANREC", 'num'); 
    saltoSiguiente("#txtImporteEntregado_CANREC", "#btn_cancelarrecibo_CANREC",'num',2,function(){
        $("#lblVueltoCalculado_CANREC").html("");
        if (trim($("#txtImporteEntregado_CANREC").val()).length!=0)
        {     
            var vuelto = $("#txtImporteEntregado_CANREC").val() - total_CANREColateral;
            if(vuelto >= 0){           
                $("#lblVueltoCalculado_CANREC").html(redondea(vuelto, 2));
                $("#btn_cancelarrecibo_CANREC").button('option','disabled',false);
                setMensaje("#mensaCANREC", "REVISE VUELTO", 2);
                
            }
            else //if(trim($("#txtImporteEntregado_CANREC").val())!=0)
            {
                setMensaje("#mensaCANREC", "IMPORTE ENTREGADO DEBE SER MAYOR AL TOTAL A PAGAR", 3);
                $("#btn_cancelarrecibo_CANREC").button('option','disabled',true);
                $("#txtImporteEntregado_CANREC").focus();
            }
        }
        else{
            $("#btn_cancelarrecibo_CANREC").button('option','disabled',false);
            setMensaje("#mensaCANREC", "RECIBO COLATERAL PENDIENTE DE PAGO", 2);
        }
    }); 
    saltoSiguiente("#txtCodCheque_CANREC", "#txtImporteEntregado_CANREC"); 
    saltoSiguiente("#txtCodTransferencia_CANREC", "#txtImporteEntregado_CANREC");
    
    $("#btn_cancelarrecibo_CANREC").click(function(){
        var compEnvRec_CANREC = [
            {
                id: "#txtIdTipoPago_CANREC",
                descripcion: "TIPO_DE_PAGO"
            }
        ];
        var compHtml = {
            idTxtTipoPago: "#txtIdTipoPago_CANREC",
            idTxtNumOperacion : "#txtNumOperacionPos_CANREC",
            idTxtCodCheque : "#txtCodCheque_CANREC",
            idTxtCodTransferencia : "#txtCodTransferencia_CANREC",
            idTxtImporteEntregado : "#txtImporteEntregado_CANREC"
        };
        addComponentesComplementariosAlPagar(compEnvRec_CANREC, compHtml);
        var msjeCompEnv = evaluarCamposVacios(compEnvRec_CANREC);
        if(isNotVacio(msjeCompEnv.trim())){
            setMensaje("#mensaCANREC", "CAMPOS FALTANTES: "+msjeCompEnv, MSG.FRACASO);
            return;
        }        
        pagarRecibo();
    }); 
    $("#btnVerDetallesPM_CANREC").click(function(){
        $("#dialog-PagoMixto_CANREC").dialog("open");
    });
    $("#btnImprimirDuplicadoTicket_CANREC").click(function () {
        adcoui("#btnImprimirDuplicadoTicket_CANREC", false);
        var idCorrTicket_CANREC = $("#idCorrTicketParaDuplicado_CANREC").val();
        setMensaje("#mensaCANREC", "IMPRIMIENDO DUPLICADO DE TICKET N\xB0 " + idCorrTicket_CANREC, MSG.INFO);
        imprimirTicket_CANREC(idCorrTicket_CANREC, true);
        setMensaje("#mensaCANREC", "DUPLICADO DE TICKET N\xB0 " + idCorrTicket_CANREC, MSG.INFO2);
        adcoui("#btnImprimirDuplicadoTicket_CANREC", true);
    });
    $("#divcancelarReciboREC").show();
    $("#txt_codigoreciboREC1").focus();
    if(eval(isCajeroCerrado)){
        setMensaje("#mensaCANREC","YA SE EFECTU&Oacute SU CIERRE DE CAJA", 3);
        $("#btn_buscarrecibo_CANREC").button("option","disabled",true);
        $("#txt_codigoreciboREC1").attr("disabled",true);
        $("#txt_codigoreciboREC2").attr("disabled",true);
        $("#txt_codigoreciboREC3").attr("disabled",true);
        $("#txtImporteEntregado_CANREC").attr("disabled",true);
    }else{
        if(isUsuarioEsRecaudador!="true"){
            setMensaje("#mensaCANREC",isUsuarioEsRecaudador, 3);
            $("#btn_buscarrecibo_CANREC").button("option","disabled",true);
            $("#txt_codigoreciboREC1").attr("disabled",true);
            $("#txt_codigoreciboREC2").attr("disabled",true);
            $("#txt_codigoreciboREC3").attr("disabled",true);
            $("#txtImporteEntregado_CANREC").attr("disabled",true);
        }else{
            if(isCajaDiaAnteriorCerrada!="true"){
                setMensaje("#mensaCANREC",isCajaDiaAnteriorCerrada, 3);
                $("#btn_buscarrecibo_CANREC").button("option","disabled",true);
                $("#txt_codigoreciboREC1").attr("disabled",true);
                $("#txt_codigoreciboREC2").attr("disabled",true);
                $("#txt_codigoreciboREC3").attr("disabled",true);
                $("#txtImporteEntregado_CANREC").attr("disabled",true);
            }
        }
    }
    $(".divComplementoTP_CANREC").hide();
}

function pagarRecibo(){
    $("#dialog-ConfirmaPagarCANREC_Cat").dialog("open");
}

function pagarrecibo(){
    var compHtml = {
        idTxtTipoPago : "#txtIdTipoPago_CANREC",
        idTxtMontoEntregado : "#txtImporteEntregado_CANREC",
        idLblMontoVuelto : "#lblVueltoCalculado_CANREC",
        idTxtNumOperacion : "#txtNumOperacionPos_CANREC",
        idTxtCodCheque : "#txtCodCheque_CANREC",
        idTxtCodTransferencia : "#txtCodTransferencia_CANREC",
        idTablaPagoMixto: "#tbListTiposPagosPM_CANREC"
    };
    var datosPago = getDatosComponentesComplementariosAlPagar(compHtml);
    datosPago.codigoRecibo = $("#id_recan_CANREC").val();
    var exito = Boolean(false);
    ajaxGeneral("pagarrecibocolateral.htm", {
        datos:JSON.stringify(datosPago)
    }, function(){
        $("#btn_buscarrecibo_CANREC").blur();
        setMensaje("#mensaCANREC", "PAGANDO RECIBO COLATERAL ...", MSG.INFO);
        adcoui("#btn_cancelarrecibo_CANREC", false);
        adcoui("#btn_buscarrecibo_CANREC", false);
        $("#idCorrTicketParaDuplicado_CANREC").val("");
        $("#btnImprimirDuplicadoTicket_CANREC").hide();
    },
    function(datar){
        ejecutarSuccessDefault(datar,
            function(mensaje , datar){
                var data = JSON.parse(datar);
                $("#mensaCANREC").html(mensaje);
                $("#txt_codigoreciboREC1").focus();                    
                exito = true;
                $(".cl_recibo_PRC").val("");
                $("#idCorrTicketParaDuplicado_CANREC").val(data.idCorrTicket);
                imprimirTicket_CANREC(data.idCorrTicket,false);
                $("#btnImprimirDuplicadoTicket_CANREC").show();
                if (flagPendienteMarcacionMARD_Rec) {
                        $("#btnContinuarMARD_Rec").click();
                }
            },function(mensaje){
                $("#mensaCANREC").html(mensaje);                
            },function(mensaje){
                $("#mensaCANREC").html(mensaje);
            });        
    }, function(){}, function(){
        if(!exito){
            adcoui("#btn_cancelarrecibo_CANREC", true);
            adco("#txtImporteEntregado_CANREC",true);
        }
        $("#txt_codigoreciboREC1").focus();   
        adcoui("#btn_buscarrecibo_CANREC", true);
    });  
}

function detallarrecibo(){
    
    $("#txtIdTipoPago_CANREC").val("");
    $("#txtDescTipoPago_CANREC").val("");
    $("#id_recan_CANREC").val("");
    $("#lbl_clienteCANREC").html("");
    $("#lbl_direccionCANREC").html("");
    $("#id_solicitud_CANREC").val("");
    $("#id_fechaVencimiento_CANREC").val("");
    $("#txtImporteEntregado_CANREC").val("");
    $("#lblVueltoCalculado_CANREC").html("");
    $("#tbDetRecCol_CANREC").clearGridData();
    var serieRecibo = $.trim($("#txt_codigoreciboREC1").val()).toUpperCase();
    var codrec=serieRecibo+"-"+$.trim($("#txt_codigoreciboREC2").val())+"-"+$.trim($("#txt_codigoreciboREC3").val());
    if(codrec.length<5){
        $("#mensaCANREC").html('<span class="lbFracaso">Complete los datos por favor.</span>');
        $("#txt_codigoreciboREC1").focus();
        return;
    }
    if($("#txt_codigoreciboREC1").val()==='' || $("#txt_codigoreciboREC2").val()==='' || $("#txt_codigoreciboREC3").val()==='') {
        $("#txt_codigoreciboREC1").focus();
        return;
    }
    $("#trEstablecimientoCANREC").hide();
    $("#lbl_establecimientoCANREC").html("&nbsp;");
    ajaxGeneral("detallarrecibocolateral.htm", {        
        codrec:codrec
    }, 
    function(){        
        adcoui("#btn_buscarrecibo_CANREC", false);
        //        adcoui("#btn_cancelarrecibo_CANREC", false);
        //$("#btn_buscarrecibo_CANREC").unbind();
        $("#mensaCANREC").html('<span class="lbinfo">BUSCANDO RECIBO COLATERAL...</span>');
        $(".divComplementoTP_CANREC").hide();
        $("#idCorrTicketParaDuplicado_CANREC").val("");
        $("#btnImprimirDuplicadoTicket_CANREC").hide();
        limpiarComponentesPagoMixto("#tbListTiposPagosPM_CANREC", "#mensajePM_CANREC");
    }, function(datar){
        ejecutarSuccessDefault(datar,
            function(mensaje , datar){
                var datarX=JSON.parse(datar);
                var datare=datarX.data; 
                //var idEstado=datarX.idEstado;
                var idTipoPago=datare.idTipoPago;
                var aptoParaPagar = datarX.aptoParaPagar;
                var fechaVencimiento = datare.fechaVencimientoRecibo;
                var msg=datarX.mensaje;          
                
                if(datare.length!==0){                    
                    var contRow = 1;
                    $.each(datare.detalleRecibo,function(){
                        this.total=Number(this.total).toFixed(2);
                        total_CANREColateral =this.total;                    
                        if(this.num_servicio=='-1'){
                            this.num_servicio='';
                            this.descripcion='<b>'+this.descripcion+'</b>';
                            if(contRow != datare.detalleRecibo.length){
                                this.total='<b>'+this.total+'</b>';
                            }else{
                                this.total="<b class='JQGridFontTotalRow'>"+this.total+"</b>";
                            }
                           
                            $("#tbDetRecCol_CANREC").setGridParam({
                                rowNum:$("#tbDetRecCol_CANREC").getGridParam('rowNum')+3
                            });
                        }
                        contRow++;
                    });                                        
                }
                $("#lbl_clienteCANREC").html(datare.datosUsuarioRecibo[0]);
                $("#lbl_direccionCANREC").html(datare.datosUsuarioRecibo[1]);
                $("#id_solicitud_CANREC").val(datare.numSolicitud);                
                $("#id_fechaVencimiento_CANREC").val(fechaVencimiento);
                if(datare.establecimiento != null && datare.establecimiento.length>0){
                    $("#lbl_establecimientoCANREC").html(datare.establecimiento);
                    $("#trEstablecimientoCANREC").show();
                }
                $("#tbDetRecCol_CANREC").jqGrid('setGridParam',{
                    data:datare.detalleRecibo
                });
                $("#tbDetRecCol_CANREC").trigger('reloadGrid');
                $("#id_recan_CANREC").val(datare.datosUsuarioRecibo[2]);
                               
                if(aptoParaPagar==1){
                    $("#txtImporteEntregado_CANREC").attr("disabled",false);
                    $("#btn_cancelarrecibo_CANREC").button('option','disabled',false);    
                    setMensaje("#mensaCANREC", msg, 2);                    
                    $("#txtIdTipoPago_CANREC").attr("disabled",false);   
                    $("#txtImporteEntregado_CANREC").attr("disabled",false); 
                    asignarValorAC("#txtIdTipoPago_CANREC", "#txtDescTipoPago_CANREC", 1, null)                    
                    $("#txtIdTipoPago_CANREC").focus();                    
                }else{                   
                    setMensaje("#mensaCANREC", msg, 3);
                    $("#txtImporteEntregado_CANREC").attr("disabled",true);                
                    $("#btn_cancelarrecibo_CANREC").button('option','disabled',true); 
                    $("#txtIdTipoPago_CANREC").attr("disabled",true);
                    if(idTipoPago!="0")asignarValorAC("#txtIdTipoPago_CANREC", "#txtDescTipoPago_CANREC", idTipoPago);                    
                    else if(idTipoPago=="0"){
                        $("#txtIdTipoPago_CANREC").val("0");
                        $("#txtDescTipoPago_CANREC").val("NO ESPECIFICADO");
                    }
                    $("#txt_codigoreciboREC2").focus();
                }                
            //$("#txtIdTipoPago_CANREC").focus();
            },function(mensaje){
                $("#mensaCANREC").html(mensaje);
                $("#txt_codigoreciboREC2").focus(); 
                $("#txtIdTipoPago_CANREC").attr("disabled",true);
            },function(mensaje){
                $("#mensaCANREC").html(mensaje);
                $("#txt_codigoreciboREC2").focus();
                $("#txtIdTipoPago_CANREC").attr("disabled",true);
            });
    }, function(){}, function(){
        adcoui("#btn_buscarrecibo_CANREC", true);        
    });
}

function imprimirTicket_CANREC(idCorrTicket,duplicado) {
    imprimirTicket(idCorrTicket, duplicado);
}