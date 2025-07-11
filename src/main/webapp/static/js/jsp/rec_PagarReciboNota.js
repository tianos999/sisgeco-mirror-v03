var total_CANNOTNota;
function inicia_rec_PagarReciboNota(isCajeroCerrado,isUsuarioEsRecaudador,isCajaDiaAnteriorCerrada,listaTipoPagoRecibo){
    verificarAccesoUsuarioHost(["#txt_codigoreciboNota1","#txt_codigoreciboNota2","#txt_codigoreciboNota3"], "#btn_buscarrecibo_CANNOT", "#mensaCANNOT");
    cargaDataAutoComp(listaTipoPagoRecibo, "#txtIdTipoPago_CANNOT", "#txtDescTipoPago_CANNOT", "#txtImporteEntregado_PRN",function(id){
        var compHtml = {
            clDivComplemento : ".divComplementoTP_CANNOT",
            idTdComplemento : "#tdComplementarios_CANNOT",
            idDivComplTarjeta : "#divComplemTarjeta_CANNOT",
            idDivComplCheque : "#divComplemCheque_CANNOT",
            idDivComplTransferencia : "#divComplemTransferencia_CANNOT",
            idDivComplPagoMixto : "#divComplemPagoMixto_CANNOT",
            idTxtNumOperacion : "#txtNumOperacionPos_CANNOT",
            idTxtCodCheque : "#txtCodCheque_CANNOT",
            idTxtCodTransferencia : "#txtCodTransferencia_CANNOT",
            idDivDialogPagoMixto : "#dialog-PagoMixto_CANNOT",
            idTxtImporteEntregado : "#txtImporteEntregado_PRN"
        };
        mostrarComplementariosAlPagar(id, compHtml);
    }, 1,null,function(){
        obtenerTipoPagoRecibo("#txtIdTipoPago_CANNOT", "#txtDescTipoPago_CANNOT", "#txtImporteEntregado_PRN");
    });
    $("#txtIdTipoPago_CANNOT");
    $("#txtDescTipoPago_CANNOT");
    $("#divcancelarReciboNOT").hide();
    $("#btn_buscarrecibo_CANNOT").button();
    $("#trEstablecimientoCANNOT").hide();
    $("#lbl_establecimientoCANNOT").html("&nbsp;");
    estilizaBoton("#btn_buscarrecibo_CANNOT", BTN.BUSCAR);
    $("#btn_cancelarrecibo_CANNOT").button();
    estilizaBoton("#btn_cancelarrecibo_CANNOT", BTN.ACEPTAR);
    $("#btn_cancelarrecibo_CANNOT").button('option','disabled',true);
    $("#btnImprimirDuplicadoTicket_CANNOT").button();
    estilizaBoton("#btnImprimirDuplicadoTicket_CANNOT", BTN.IMPRIMIR);
    $("#btnImprimirDuplicadoTicket_CANNOT").hide();
    jQuery("#tbDetRecCol_CANNOT").jqGrid({
        datatype: "local",
        height: 'auto',
        width:'700',
        rowNum: 10,
        rowList: [10],
        colNames:['ID CONCEPTO','DESCRIPCI&Oacute;N', 'MONTO'],
        colModel:[
        {
            name:'id_concepto',
            index:'id_concepto', 
            sorttype:"int",
            width:100,
            align:"center",
            sortable:false
        },

        {
            name:'concepto_cargo',
            index:'concepto_cargo', 
            width:300,
            sorttype:"int",
            align:"left",
            sortable:false
        },

        {
            name:'monto_cargado',
            sorttype:"float",
            index:'monto_cargado', 
            width:100,
            align:"right",
            sortable:false
        }
        ],
        pager: "#ptbDetRecCol_CANNOT",
        viewrecords: true,
        loadtext:'cargando',
        emptyrecords: 'No hay resultados',
        caption: "DETALLE DE LA NOTA" 
    });
    $.addBtnImprimir("#tbDetRecCol_CANNOT");
    crearDialogMensajeConfirmacion( "#dialog-ConfirmaPagarCANNOT_Cat" , null, function(){
        pagarreciboNota();
    }, 
    null, "\u00BFDESEA PAGAR LA NOTA?");
    crearTablaListaPagoMixto('#tbListTiposPagosPM_CANNOT', obtenerListaTipoPagosPagoMixto($.grep(listaTipoPagoRecibo, function(tipoPago){
        return tipoPago.id.toString() !== TIPO_PAGO_RECIBO.PAGO_MIXTO.toString();
    })));
    crearDialogPagoMixto('#dialog-PagoMixto_CANNOT', "#tbListTiposPagosPM_CANNOT", "#txtImporteEntregado_PRN", "#mensajePM_CANNOT");
    
    buscaEscogeNotaPago({
        input:"#txt_codigoreciboNota1",
        btn:"#btn_buscarrecibo_CANNOT",
        serieNotPag:"#txt_codigoreciboNota1",
        numeroNotPag:"#txt_codigoreciboNota2",
        verificacionNotPag:"#txt_codigoreciboNota3"
    });
    buscaEscogeNotaPago({
        input:"#txt_codigoreciboNota2",
        btn:"#btn_buscarrecibo_CANNOT",
        serieNotPag:"#txt_codigoreciboNota1",
        numeroNotPag:"#txt_codigoreciboNota2",
        verificacionNotPag:"#txt_codigoreciboNota3"
    });
    buscaEscogeNotaPago({
        input:"#txt_codigoreciboNota3",
        btn:"#btn_buscarrecibo_CANNOT",
        serieNotPag:"#txt_codigoreciboNota1",
        numeroNotPag:"#txt_codigoreciboNota2",
        verificacionNotPag:"#txt_codigoreciboNota3"
    });
    
    saltoSiguiente("#txt_codigoreciboNota1", "#txt_codigoreciboNota2");
    saltoSiguiente("#txt_codigoreciboNota2", "#txt_codigoreciboNota3");
    saltoSiguiente("#txt_codigoreciboNota3", "#btn_buscarrecibo_CANNOT"); 
    saltoSiguiente("#txtNumOperacionPos_CANNOT", "#txtImporteEntregado_PRN", 'num'); 
    saltoSiguiente("#txtImporteEntregado_PRN", "#btn_cancelarrecibo_CANNOT",'num',2,function(){
        $("#lblVueltoCalculado_PRN").html("");
        if (trim($("#txtImporteEntregado_PRN").val()).length!=0)
        {    
            var vuelto = $("#txtImporteEntregado_PRN").val() - total_CANNOTNota;
            if(vuelto >= 0){
                $("#lblVueltoCalculado_PRN").html(redondea(vuelto, 2));
                $("#btn_cancelarrecibo_CANNOT").button('option','disabled',false);
                setMensaje("#mensaCANNOT", "REVISE VUELTO", 2);
                
            }
            else// if(trim($("#txtImporteEntregado_PRN").val()!=0))
            {
                setMensaje("#mensaCANNOT", "IMPORTE ENTREGADO DEBE SER MAYOR AL TOTAL A PAGAR", 3);
                $("#btn_cancelarrecibo_CANNOT").button('option','disabled',true);
                ("#txtImporteEntregado_PRN").focus();
            }
        }
        else{
            $("#btn_cancelarrecibo_CANNOT").button('option','disabled',false);
            setMensaje("#mensaCANNOT", "NOTA PENDIENTE DE PAGO", 2);
        }
    }); 
    saltoSiguiente("#txtCodCheque_CANNOT", "#txtImporteEntregado_PRN"); 
    saltoSiguiente("#txtCodTransferencia_CANNOT", "#txtImporteEntregado_PRN");

    $("#btn_cancelarrecibo_CANNOT").click(function(){
        var compEnvRec_CANNOT = [
            {
                id: "#txtIdTipoPago_CANNOT",
                descripcion: "TIPO_DE_PAGO"
            }
        ];
        var compHtml = {
            idTxtTipoPago: "#txtIdTipoPago_CANNOT",
            idTxtNumOperacion : "#txtNumOperacionPos_CANNOT",
            idTxtCodCheque : "#txtCodCheque_CANNOT",
            idTxtCodTransferencia : "#txtCodTransferencia_CANNOT",
            idTxtImporteEntregado : "#txtImporteEntregado_PRN"
        };
        addComponentesComplementariosAlPagar(compEnvRec_CANNOT, compHtml);
        var msjeCompEnv = evaluarCamposVacios(compEnvRec_CANNOT);
        if(isNotVacio(msjeCompEnv.trim())){
            setMensaje("#mensaCANNOT", "CAMPOS FALTANTES: "+msjeCompEnv, MSG.FRACASO);
            return;
        }        
        pagarReciboNota();
    });
    $("#btnVerDetallesPM_CANNOT").click(function(){
        $("#dialog-PagoMixto_CANNOT").dialog("open");
    });
    $("#btnImprimirDuplicadoTicket_CANNOT").click(function () {
        adcoui("#btnImprimirDuplicadoTicket_CANNOT", false);
        var idCorrTicket_CANNOT = $("#idCorrTicketParaDuplicado_CANNOT").val();
        setMensaje("#mensaCANNOT", "IMPRIMIENDO DUPLICADO DE TICKET N\xB0 " + idCorrTicket_CANNOT, MSG.INFO);
        imprimirTicket_CANNOT(idCorrTicket_CANNOT, true);
        setMensaje("#mensaCANNOT", "DUPLICADO DE TICKET N\xB0 " + idCorrTicket_CANNOT, MSG.INFO2);
        adcoui("#btnImprimirDuplicadoTicket_CANNOT", true);
    });
    $("#divcancelarReciboNOT").show();
    $("#txt_codigoreciboNota1").focus();
    
    if(eval(isCajeroCerrado)){
        setMensaje("#mensaCANNOT","YA SE EFECTU&Oacute; CIERRE DE CAJA", 3);
        $("#btn_buscarrecibo_CANNOT").button("option","disabled",true);
        $("#txt_codigoreciboNota1").attr("disabled",true);
        $("#txt_codigoreciboNota2").attr("disabled",true);
        $("#txt_codigoreciboNota3").attr("disabled",true);
    }else{
        if(isUsuarioEsRecaudador!="true"){
            setMensaje("#mensaCANNOT",isUsuarioEsRecaudador, 3);
            $("#btn_buscarrecibo_CANNOT").button("option","disabled",true);
            $("#txt_codigoreciboNota1").attr("disabled",true);
            $("#txt_codigoreciboNota2").attr("disabled",true);
            $("#txt_codigoreciboNota3").attr("disabled",true);
        }else{
            if(isCajaDiaAnteriorCerrada!="true"){
                setMensaje("#mensaCANNOT",isCajaDiaAnteriorCerrada, 3);
                $("#btn_buscarrecibo_CANNOT").button("option","disabled",true);
                $("#txt_codigoreciboNota1").attr("disabled",true);
                $("#txt_codigoreciboNota2").attr("disabled",true);
                $("#txt_codigoreciboNota3").attr("disabled",true);
            }
        }
    }
    $(".divComplementoTP_CANNOT").hide();
}

function pagarReciboNota(){
    $("#dialog-ConfirmaPagarCANNOT_Cat").dialog("open");
}
function pagarreciboNota(){    
    var compHtml = {
        idTxtTipoPago : "#txtIdTipoPago_CANNOT",
        idTxtMontoEntregado : "#txtImporteEntregado_PRN",
        idLblMontoVuelto : "#lblVueltoCalculado_PRN",
        idTxtNumOperacion : "#txtNumOperacionPos_CANNOT",
        idTxtCodCheque : "#txtCodCheque_CANNOT",
        idTxtCodTransferencia : "#txtCodTransferencia_CANNOT",
        idTablaPagoMixto: "#tbListTiposPagosPM_CANNOT"
    };
    var datosPago = getDatosComponentesComplementariosAlPagar(compHtml);
    datosPago.codigoRecibo = $("#id_recan_CANNOT").val();
    var exito = Boolean(false);
    ajaxGeneral("pagarrecibonota.htm", {
        datos:JSON.stringify(datosPago)
    }, function(){
        adcoui("#btn_cancelarrecibo_CANNOT", false);
        adcoui("#btn_buscarrecibo_CANNOT", false);  
        setMensaje("#mensaCANNOT", "PAGANDO NOTA ...", MSG.INFO);
        $("#btn_buscarrecibo_CANNOT").blur();
        $("#idCorrTicketParaDuplicado_CANNOT").val("");
        $("#btnImprimirDuplicadoTicket_CANNOT").hide();
    },
    function(datar){
        ejecutarSuccessDefault(datar,
            function(mensaje , datar){
                var data = JSON.parse(datar);
                $("#mensaCANNOT").html(mensaje);
                $("#txt_codigoreciboNota1").focus();
                exito = true;
                $(".cl_recibo_PRN").val("");
                $("#idCorrTicketParaDuplicado_CANNOT").val(data.idCorrTicket);
                imprimirTicket_CANNOT(data.idCorrTicket,false);
                $("#btnImprimirDuplicadoTicket_CANNOT").show();
                if (flagPendienteMarcacionMARD_Rec) {
                        $("#btnContinuarMARD_Rec").click();
                }
            },function(mensaje){
                $("#mensaCANNOT").html(mensaje);
            },function(mensaje){
                $("#mensaCANNOT").html(mensaje);
            });        
    }, function(){}, function(){
        if(!exito){
            adcoui("#btn_cancelarrecibo_CANNOT", true);
            adco("#txtImporteEntregado_PRN",true);
        }
        $("#txt_codigoreciboNota1").focus();
        adcoui("#btn_buscarrecibo_CANNOT", true);
    });  
}
function detallarReciboNota(){
    $("#txtIdTipoPago_CANNOT").val("");
    $("#txtDescTipoPago_CANNOT").val("");
    $("#txtImporteEntregado_PRN").val("");
    $("#lblVueltoCalculado_PRN").html("");
    $("#id_recan_CANNOT").val("");
    $("#lbl_clienteCANNOT").html("");
    $("#lbl_direccionCANNOT").html("");
    $("#id_solicitud_CANNOT").val("");
    $("#id_fechaVencimiento_CANNOT").val("");
    $("#tbDetRecCol_CANNOT").clearGridData();
    var codrec=$.trim($("#txt_codigoreciboNota1").val())+"-"+$.trim($("#txt_codigoreciboNota2").val())+"-"+$.trim($("#txt_codigoreciboNota3").val());
    if(codrec.length<5){ 
        $("#mensaCANNOT").html('<span class="lbFracaso">Complete los datos por favor.</span>');
        $("#txt_codigoreciboNota1").focus();
        return;
    }
    if($("#txt_codigoreciboNota1").val()=='' || $("#txt_codigoreciboNota2").val()=='' || $("#txt_codigoreciboNota3").val()=='') {
        $("#txt_codigoreciboNota1").focus();
        return;
    }
    $("#trEstablecimientoCANNOT").hide();
    $("#lbl_establecimientoCANNOT").html("&nbsp;");
    ajaxGeneral("detallarrecibonota.htm", {
        codrec:codrec
    }, 
    function(){
        adcoui("#btn_buscarrecibo_CANNOT", false);
        adcoui("#btn_cancelarrecibo_CANNOT", false);
        adco("#txtImporteEntregado_PRN", false);
        $(".divComplementoTP_CANNOT").hide();
        $("#btn_buscarrecibo_CANNOT").unbind();
        $("#mensaCANNOT").html('<span class="lbinfo2">BUSCANDO NOTA...</span>');
        limpiarComponentesPagoMixto("#tbListTiposPagosPM_CANNOT", "#mensajePM_CANNOT");
        $("#idCorrTicketParaDuplicado_CANNOT").val("");
        $("#btnImprimirDuplicadoTicket_CANNOT").hide();
    }, function(datar){
        ejecutarSuccessDefault(datar,
            function(mensaje , datar){
                var datarX=JSON.parse(datar);
                var datare=datarX.data; 
              //var idEstado=datarX.idEstado;
                var idTipoPago=datarX.idTipoPago;
                var fechaVencimiento = datarX.fechaVencimientoRecibo;
                var aptaParaPagar = datarX.aptaParaPagar;
                var msg=datarX.mensaje;
              //var flagJudicial=datare.flagJudicial;
              //var flagEnConvenio=datare.flagEnConvenio;
              //var flagSaneado=datare.flagSaneado;
              //var flagCanceladoAnticipo=datare.flagCanceladoAnticipo;

                if(datare.length!=0){
                    var contRow = 1;
                    $.each(datare.detalleReciboNota,function(){
                        this.monto_cargado=Number(this.monto_cargado).toFixed(2);
                        total_CANNOTNota = this.monto_cargado;
                        if(this.id_concepto=='-1'){
                            this.id_concepto='';
                            this.concepto_cargo='<b>'+this.concepto_cargo+'</b>';                            
                            if(contRow != datare.detalleReciboNota.length){
                                this.monto_cargado='<b>'+this.monto_cargado+'</b>';
                            }else{
                                this.monto_cargado = "<b class='JQGridFontTotalRow'>"+this.monto_cargado+"</b>";
                            }
                            $("#tbDetRecCol_CANNOT").setGridParam({
                                rowNum:$("#tbDetRecCol_CANNOT").getGridParam('rowNum')+3
                            });
                        }
                        contRow++;
                    });
                }
                $("#lbl_clienteCANNOT").html(datare.datosUsuarioReciboNota[0]);
                $("#lbl_direccionCANNOT").html(datare.datosUsuarioReciboNota[1]);
                $("#id_solicitud_CANNOT").val(datare.numSolicitud);
                $("#id_fechaVencimiento_CANNOT").val(fechaVencimiento);
                if(datare.establecimiento != null && datare.establecimiento.length>0){
                    $("#lbl_establecimientoCANNOT").html(datare.establecimiento);
                    $("#trEstablecimientoCANNOT").show();
                }
                $("#tbDetRecCol_CANNOT").jqGrid('setGridParam',{
                    data:datare.detalleReciboNota
                });
                $("#tbDetRecCol_CANNOT").trigger('reloadGrid');
                $("#tbDetRecCol_CANNOT").trigger('reloadGrid');
                $("#id_recan_CANNOT").val(datare.datosUsuarioReciboNota[2]);
                if(aptaParaPagar==1){
                   $("#txtImporteEntregado_PRN").attr("disabled",false);
                    $("#btn_cancelarrecibo_CANNOT").button('option','disabled',false);
                    adco("#txtImporteEntregado_PRN", true);
                    setMensaje("#mensaCANNOT", msg, 2);
                    $("#txtIdTipoPago_CANNOT").attr("disabled",false);
                    asignarValorAC("#txtIdTipoPago_CANNOT", "#txtDescTipoPago_CANNOT", 1, null)
                    $("#txtIdTipoPago_CANNOT").focus();
                    asignarValorAC("#txtIdTipoPago_CANNOT", "#txtDescTipoPago_CANNOT", 1);
                }else{ 
                    setMensaje("#mensaCANNOT", msg, 3);
                    $("#txt_codigoreciboNota1").focus();
                    $("#txtIdTipoPago_CANNOT").attr("disabled",true);
                    $("#txtImporteEntregado_PRN").attr("disabled",true);
                    if(idTipoPago!="0")asignarValorAC("#txtIdTipoPago_CANNOT", "#txtDescTipoPago_CANNOT", idTipoPago);
                    else if(idTipoPago=="0"){
                        $("#txtIdTipoPago_CANNOT").val("0");
                        $("#txtDescTipoPago_CANNOT").val("NO ESPECIFICADO");
                    }
                }
            },function(mensaje){
                $("#mensaCANNOT").html(mensaje);
                $("#txt_codigoreciboNota1").focus(); 
                $("#txtIdTipoPago_CANNOT").attr("disabled",true);
                
            },function(mensaje){
                $("#mensaCANNOT").html(mensaje);
                $("#txt_codigoreciboNota1").focus();
                $("#txtIdTipoPago_CANNOT").attr("disabled",true);
            });
    }, function(){}, function(){
        adcoui("#btn_buscarrecibo_CANNOT", true);
    });
}

function imprimirTicket_CANNOT(idCorrTicket,duplicado){
   imprimirTicket(idCorrTicket,duplicado);
}