var total_PRFacturacion;
function inicia_rec_PagosDobles(isCajeroCerrado,isUsuarioEsRecaudador,isCajaDiaAnteriorCerrada){
    crearComponentesPagosDoblesRec_PD();
    asignarEventosPagosDoblesRec_PD();
    evaluarCierreCajeroRec_PD(isCajeroCerrado, isUsuarioEsRecaudador, isCajaDiaAnteriorCerrada);              
}

function buscarReciboPagoDoble(){  
    var exito = false;
    var serieRecibo = $.trim($("#txtSerieReciboRec_PD").val()).toUpperCase();
    var codrec=serieRecibo+"-"+$.trim($("#txtNumeroReciboRec_PD").val())+"-"+$.trim($("#txtVerReciboRec_PD").val());
    if(codrec.length<5){
        $("#mensajeRec_PD").html('<span class="lbFracaso">Complete los datos por favor.</span>');
        $("#txtSerieReciboRec_PD").focus();
        return;
    }
    if($("#txtSerieReciboRec_PD").val()=='' || $("#txtNumeroReciboRec_PD").val()=='' || $("#txtVerReciboRec_PD").val()=='') {
        $("#txtSerieReciboRec_PD").focus();
        return;
    }
    var idTipoDocumentoPagoT = $("#txtHIdTipoDocumentoPagoRec_PD").val();
    if(!isNotVacio(idTipoDocumentoPagoT)){
        setMensaje("#mensajeRec_PD", "POR FAVOR SE\xD1ALE EL TIPO DE DOCUMENTO A PAGAR", MSG.FRACASO);
        return;
    }
    ajaxGeneral("buscarReciboPagoDoble.htm", {
        idTipoDocumentoPagoT: idTipoDocumentoPagoT,
        codRecibo: codrec
    }, 
    function(){
        limpiarComponentesRec_PD();
        $("#btnBuscarReciboRec_PD").blur();
        adcoui("#btnBuscarReciboRec_PD", false);
        adcoui("#btnPagarReciboRec_PD", false);        
        adco("#txtImporteEntregadoRec_PD", false);        
        adco("#txtIdTipoPagoRec_PD", false);
        asignarValorAC("#txtIdTipoPagoRec_PD", "#txtDescTipoPagoRec_PD", "");        
        $(".divComplementoTPRec_PD").hide();
        limpiarComponentesPagoMixto("#tbListTiposPagosPMRec_PD", "#mensajePMRec_PD");
        $("#mensajeRec_PD").html('<span class="lbinfo">BUSCANDO RECIBO...</span>');
    }, function(datar){
        ejecutarSuccessDefault(datar,
            function(mensaje , data){
                var datare = JSON.parse(data);
                llenarDatosBusquedaReciboRec_PD(datare);
                setMensaje("#mensajeRec_PD", mensaje, MSG.INFO2);                
                exito = true;
            },function(mensaje, data){
                if(data !== null && data!==undefined && isNotVacio(data)){
                    var datare = JSON.parse(data);
                    llenarDatosBusquedaReciboRec_PD(datare);                                        
                }                
                setMensaje("#mensajeRec_PD", mensaje, MSG.FRACASO);
            },function(mensaje){
                $("#mensajeRec_PD").html(mensaje);                
            });
    }, function(){}, function(){
        adcoui("#btnBuscarReciboRec_PD", true);
        adco("#txtIdTipoPagoRec_PD", exito);
        adcoui("#btnPagarReciboRec_PD",exito);
        adco("#txtImporteEntregadoRec_PD",exito);
        if(exito){
            asignarValorAC("#txtIdTipoPagoRec_PD", "#txtDescTipoPagoRec_PD", TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO);
            $("#txtIdTipoPagoRec_PD").focus();
        }else{
            $("#txtSerieReciboRec_PD").focus();
        }
    });
}

function registrarPagoDobleRec_PD(){    
    var exito = false;
    var compHtml = {
        idTxtTipoPago : "#txtIdTipoPagoRec_PD",
        idTxtNumOperacion : "#txtNumOperacionPosRec_PD",
        idTxtCodCheque : "#txtCodChequeRec_PD",
        idTxtCodTransferencia : "#txtCodTransferenciaRec_PD",
        idTxtTotalPagar : "#txtHTotalPagarRec_PD",
        idTxtMontoEntregado : "#txtImporteEntregadoRec_PD",
        idLblMontoVuelto : "#lblVueltoCalculadoRec_PD",
        idTablaPagoMixto: "#tbListTiposPagosPMRec_PD"
    };
    var datosPago = getDatosComponentesComplementariosAlPagar(compHtml);
    datosPago.codigoRecibo = $("#lblNumReciboRec_PD").val();
    datosPago.idTipoDocumentoSustento = $("#txtHIdTipoDocumentoPagoRec_PD").val();
    ajaxGeneral("registrarPagoDobleManual.htm", {
        data: JSON.stringify(datosPago)
    }, function(){
        $("#mensajeRec_PD").html('<span class="lbinfo">REGISTRANDO PAGO DOBLE...</span>');
        $("#btnBuscarReciboRec_PD").blur();
        adcoui("#btnBuscarReciboRec_PD", false);
        adcoui("#btnPagarReciboRec_PD", false);        
        adco("#txtImporteEntregadoRec_PD", false);        
    },
    function(datar){
        ejecutarSuccessDefault(datar,
            function(mensaje , datar){
                var data = JSON.parse(datar);
                $("#mensajeRec_PD").html(mensaje);
                $("#txtSerieReciboRec_PD").focus();
                exito = true;
                $(".cl_reciboRec_PD").val("");
                $("#txtSerieReciboRec_PD").focus();
                imprimirTicket_PAGDOB(data.idCorrTicket);
            },function(mensaje){
                $("#mensajeRec_PD").html(mensaje);
            },function(mensaje){
                $("#mensajeRec_PD").html(mensaje);
            });
        adcoui("#btnBuscarReciboRec_PD", true);
    }, function(){}, function(){
        if(!exito){
            adcoui("#btnPagarReciboRec_PD", true);
            adcoui("#txtImporteEntregadoRec_PD", true);
        }
        $("#txtSerieReciboRec_PD").focus();            
    });
}

function crearComponentesPagosDoblesRec_PD(){
    $("#btnBuscarReciboRec_PD").button();
    estilizaBoton("#btnBuscarReciboRec_PD", BTN.BUSCAR);
    $("#btnPagarReciboRec_PD").button();
    estilizaBoton("#btnPagarReciboRec_PD", BTN.ACEPTAR);
    $("#btnPagarReciboRec_PD").button('option','disabled',true);
    adco("#txtImporteEntregadoRec_PD", false); 
    $("#trEstablecimientoPRF").hide();
    creaTablaRec_PD();
    $.addBtnImprimir("#tbDetalleRec_PD");
    crearDialogMensajeConfirmacion( "#dialog-ConfirmarReciboPagarRec_PD" , null, function(){        
            registrarPagoDobleRec_PD();                
    }, 
    null, "\u00BFDESEA REGISTRAR PAGO DOBLE?");   
    crearTablaListaPagoMixto('#tbListTiposPagosPMRec_PD', obtenerListaTipoPagosPagoMixto($.grep(listasTO.listaTipoPagoRecibo, function(tipoPago){
        return tipoPago.id.toString() !== TIPO_PAGO_RECIBO.PAGO_MIXTO.toString();
    })));
    crearDialogPagoMixto('#dialog-PagoMixtoRec_PD', "#tbListTiposPagosPMRec_PD", "#txtImporteEntregadoRec_PD", "#mensajePMRec_PD");
    cargaDataAutoComp(listasTO.listaTipoPagoRecibo, "#txtIdTipoPagoRec_PD", "#txtDescTipoPagoRec_PD", "#txtImporteEntregadoRec_PD", function(id){
        var compHtml = {
            clDivComplemento : ".divComplementoTPRec_PD",
            idTdComplemento : "#tdComplementariosRec_PD",
            idDivComplTarjeta : "#divComplemTarjetaRec_PD",
            idDivComplCheque : "#divComplemChequeRec_PD",
            idDivComplTransferencia : "#divComplemTransferenciaRec_PD",
            idDivComplPagoMixto : "#divComplemPagoMixtoRec_PD",
            idTxtNumOperacion : "#txtNumOperacionPosRec_PD",
            idTxtCodCheque : "#txtCodChequeRec_PD",
            idTxtCodTransferencia : "#txtCodTransferenciaRec_PD",
            idDivDialogPagoMixto : "#dialog-PagoMixtoRec_PD",
            idTxtImporteEntregado : "#txtImporteEntregadoRec_PD"
        };
        mostrarComplementariosAlPagar(id, compHtml);
    }, 1, null, function() {
        obtenerTipoPagoRecibo("#txtIdTipoPagoRec_PD", "#txtDescTipoPagoRec_PD", "#txtImporteEntregadoRec_PD");
    });
    $(".divComplementoTPRec_PD").hide();
}

function asignarEventosPagosDoblesRec_PD(){
    saltoSiguiente("#txtSerieReciboRec_PD", "#txtNumeroReciboRec_PD", 'car');
    saltoSiguiente("#txtNumeroReciboRec_PD", "#txtVerReciboRec_PD", 'num');
    saltoSiguiente("#txtVerReciboRec_PD", "#btnBuscarReciboRec_PD", 'num'); 
    saltoSiguiente("#txtNumOperacionPosRec_PD", "#txtImporteEntregadoRec_PD", 'num'); 
    saltoSiguiente("#txtCodChequeRec_PD", "#txtImporteEntregadoRec_PD"); 
    saltoSiguiente("#txtCodTransferenciaRec_PD", "#txtImporteEntregadoRec_PD");
    saltoSiguiente("#txtImporteEntregadoRec_PD", "#btnPagarReciboRec_PD", "num", 2, function(){
        calcularVueltoRec_PD();
    });
    $("#btnBuscarReciboRec_PD").click(function(){  
        buscarReciboPagoDoble();
    });
    $("#btnPagarReciboRec_PD").click(function(){
        if(!hayCamposEnvioVaciosRec_PD()){
            $("#dialog-ConfirmarReciboPagarRec_PD").dialog("open");
        }        
    });
    busquedaAvanzadaReciboFacturacionRec_PD();
    $("input[name=radTipoReciboRec_PD]").click(function(){
       if($(this).is(":checked")){
           switch($(this).val()){
               case TIPO_DOCUMENTO_PAGO.RECIBO_FACTURACION:
                   setMensaje("#mensajeRec_PD", "INGRESE N\xDAMERO DE RECIBO FACTURACI\xD3N", MSG.INFO);
                   busquedaAvanzadaReciboFacturacionRec_PD();
                   break;
               case TIPO_DOCUMENTO_PAGO.RECIBO_COLATERAL:
                   setMensaje("#mensajeRec_PD", "INGRESE N\xDAMERO DE RECIBO COLATERAL", MSG.INFO);
                   busquedaAvanzadaReciboColateralRec_PD();
                   break;
               case TIPO_DOCUMENTO_PAGO.NOTA:
                   setMensaje("#mensajeRec_PD", "INGRESE N\xDAMERO DE NOTA", MSG.INFO);
                   busquedaAvanzadaNotaRec_PD();
                   break;
           }           
           $("#txtHIdTipoDocumentoPagoRec_PD").val($(this).val());
           $("#txtSerieReciboRec_PD").focus();
           limpiarComponentesRec_PD();
           adcoui("#btnPagarReciboRec_PD", false);
           adco("#txtImporteEntregadoRec_PD", false);
       }
    });
    $("#btnVerDetallesPMRec_PD").click(function(){
        $("#dialog-PagoMixtoRec_PD").dialog("open");
    });
    $("#txtSerieReciboRec_PD").focus();
}

function creaTablaRec_PD(){
    jQuery("#tbDetalleRec_PD").jqGrid({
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
        loadtext:'Cargando',
        pager: "ptbDetalleRec_PD",
        emptyrecords: 'No hay resultados',
        caption: "DETALLE DEL RECIBO" 
    });
}

function evaluarCierreCajeroRec_PD(isCajeroCerrado, isUsuarioEsRecaudador, isCajaDiaAnteriorCerrada){
    if(eval(isCajeroCerrado)){
        setMensaje("#mensajeRec_PD","YA SE EFECTU&Oacute; CIERRE DE CAJA", 3);
        bloquearComponentesRec_PD();
    }else{        
        if(isUsuarioEsRecaudador!="true"){
            setMensaje("#mensajeRec_PD",isUsuarioEsRecaudador, 3);
            bloquearComponentesRec_PD();
        }else{
            if(isCajaDiaAnteriorCerrada!="true"){
                setMensaje("#mensajeRec_PD",isCajaDiaAnteriorCerrada, 3);
                bloquearComponentesRec_PD();
            }
        }        
    }
}

function bloquearComponentesRec_PD(){
    $("#btnBuscarReciboRec_PD").button("option","disabled",true);
    $("#txtSerieReciboRec_PD").attr("disabled",true);
    $("#txtNumeroReciboRec_PD").attr("disabled",true);
    $("#txtVerReciboRec_PD").attr("disabled",true);
    $("input[name=radTipoReciboRec_PD]").attr("disabled", true);
}

function busquedaAvanzadaReciboFacturacionRec_PD(){
    buscaEscogeReciboFacturacion({
        input:"#txtVerReciboRec_PD",
        btn:"#btnBuscarReciboRec_PD",
        serieRecFac:"#txtSerieReciboRec_PD",
        numeroRecFac:"#txtNumeroReciboRec_PD",
        verificacionRecFac:"#txtVerReciboRec_PD"
    });
    buscaEscogeReciboFacturacion({
        input:"#txtSerieReciboRec_PD",
        btn:"#btnBuscarReciboRec_PD",
        serieRecFac:"#txtSerieReciboRec_PD",
        numeroRecFac:"#txtNumeroReciboRec_PD",
        verificacionRecFac:"#txtVerReciboRec_PD"
    });
    buscaEscogeReciboFacturacion({
        input:"#txtNumeroReciboRec_PD",
        btn:"#btnBuscarReciboRec_PD",
        serieRecFac:"#txtSerieReciboRec_PD",
        numeroRecFac:"#txtNumeroReciboRec_PD",
        verificacionRecFac:"#txtVerReciboRec_PD"
    });
}
function busquedaAvanzadaReciboColateralRec_PD(){
    buscaEscogeReciboColateral({
        input:"#txtVerReciboRec_PD",
        btn:"#btnBuscarReciboRec_PD",
        serieRecCol:"#txtSerieReciboRec_PD",
        numeroRecCol:"#txtNumeroReciboRec_PD",
        verificacionRecCol:"#txtVerReciboRec_PD"
    });
    buscaEscogeReciboColateral({
        input:"#txtSerieReciboRec_PD",
        btn:"#btnBuscarReciboRec_PD",
        serieRecCol:"#txtSerieReciboRec_PD",
        numeroRecCol:"#txtNumeroReciboRec_PD",
        verificacionRecCol:"#txtVerReciboRec_PD"
    });
    buscaEscogeReciboColateral({
        input:"#txtNumeroReciboRec_PD",
        btn:"#btnBuscarReciboRec_PD",
        serieRecCol:"#txtSerieReciboRec_PD",
        numeroRecCol:"#txtNumeroReciboRec_PD",
        verificacionRecCol:"#txtVerReciboRec_PD"
    });    
}

function busquedaAvanzadaNotaRec_PD(){
    buscaEscogeNotaPago({
        input:"#txtVerReciboRec_PD",
        btn:"#btnBuscarReciboRec_PD",
        serieNotPag:"#txtSerieReciboRec_PD",
        numeroNotPag:"#txtNumeroReciboRec_PD",
        verificacionNotPag:"#txtVerReciboRec_PD"
    });    
    buscaEscogeNotaPago({
        input:"#txtSerieReciboRec_PD",
        btn:"#btnBuscarReciboRec_PD",
        serieNotPag:"#txtSerieReciboRec_PD",
        numeroNotPag:"#txtNumeroReciboRec_PD",
        verificacionNotPag:"#txtVerReciboRec_PD"
    });    
    buscaEscogeNotaPago({
        input:"#txtNumeroReciboRec_PD",
        btn:"#btnBuscarReciboRec_PD",
        serieNotPag:"#txtSerieReciboRec_PD",
        numeroNotPag:"#txtNumeroReciboRec_PD",
        verificacionNotPag:"#txtVerReciboRec_PD"
    });    
}

function limpiarComponentesRec_PD(){
    $("#lblNumReciboRec_PD").val("");
    $("#id_fechaVencimientoRec_PD").val("");
    $("#txtFechaCanceladoRec_PD").val("");
    $("#lblNumSolicitudRec_PD").val("");
    $("#lblNumClienteRec_PD").val("");
    $("#lblNumSuministroRec_PD").val("");
    $("#lblNumDireccionRec_PD").val("");
    $("#tbDetalleRec_PD").clearGridData();
    $("#txtDescTipoPagoRec_PD").val("");
    $("#txtImporteEntregadoRec_PD").val("");
    $("#lblVueltoCalculadoRec_PD").html("");
}

function getDetalleReciboRec_PD(listaDetalle){
    var contRow = 1;
    jQuery.each(listaDetalle,function(){
        this.noimponible = this.noimponible == 0 ? '':Number(this.noimponible).toFixed(2);
        this.importe=(this.importe == 0 && this.servicio != -1)?'':Number(this.importe).toFixed(2);
        total_PRFacturacion = this.importe;
        if(this.servicio == -1){
            this.servicio = '';
            this.descripcion = '<b>'+this.descripcion+'</b>';
            this.noimponible = this.noimponible == 0 ? '':'<b>'+Number(this.noimponible).toFixed(2)+' +</b>';
            if(contRow != listaDetalle.length){
                this.importe='<b>'+this.importe+'</b>';
            }else{
                this.importe="<b class='JQGridFontTotalRow'>"+this.importe+"</b>";
            }
        }
        contRow++;
    });
    return listaDetalle;
}

function getDetalleColateralRec_PD(listaDetalle){
    var contRow = 1;
    $.each(listaDetalle,function(){
        this.importe = Number(this.total).toFixed(2);
        this.servicio = this.num_servicio;
        total_PRFacturacion = this.importe;                    
        if(this.num_servicio == '-1'){
            this.servicio = '';
            this.descripcion = '<b>'+this.descripcion+'</b>';
            if(contRow != listaDetalle.length){
                this.importe = '<b>'+this.importe+'</b>';
            }else{
                this.importe = "<b class='JQGridFontTotalRow'>"+this.importe+"</b>";
            }
        }
        contRow++;
    });
    return listaDetalle;
}

function llenarDatosBusquedaReciboRec_PD(datare){
    $("#lblNumReciboRec_PD").val(datare.codRecibo);
    $("#id_fechaVencimientoRec_PD").val(datare.fechaVencimiento);
    $("#txtFechaCanceladoRec_PD").val(datare.fechaCancelado);
    $("#lblNumSuministroRec_PD").val(datare.numInscripcion==0?'':datare.numInscripcion);
    $("#lblNumClienteRec_PD").val(datare.nombreCliente);
    $("#lblNumDireccionRec_PD").val(datare.direccionSuministro);                
    $("#lblEstablecimientoRec_PD").val(datare.establecimiento);                
    $("#lblNumSolicitudRec_PD").val(datare.numSolicitud==0?'':datare.numSolicitud);                
    setCabeceraTablaDetallePagoDoble();
    $("#tbDetalleRec_PD").jqGrid('setGridParam',{
        data: getDetalleReciboRec_PD(datare.detalleRecibo)
    });
    $("#txtHTotalPagarRec_PD").val(total_PRFacturacion);
    $("#tbDetalleRec_PD").trigger('reloadGrid');
}

function setCabeceraTablaDetallePagoDoble(){
    var tipoDocumentoPago = $("#txtHIdTipoDocumentoPagoRec_PD").val();
    switch(tipoDocumentoPago){
       case TIPO_DOCUMENTO_PAGO.RECIBO_FACTURACION:
           $("#tbDetalleRec_PD").setLabel('servicio','N\u00B0 Concepto');
           $("#tbDetalleRec_PD").setLabel('importe','Importe');
           $("#tbDetalleRec_PD").showCol('noimponible');           
           $("label[for=lblNumReciboRec_PD]").html("N\xB0 Recibo Facturaci\xF3n");
           $("label[for=lblNumDireccionRec_PD]").html("Direcci\xF3n Suministro");
           $("#tdComplmementariosRec_PD").hide();
           break;
       case TIPO_DOCUMENTO_PAGO.NOTA:
           $("#tbDetalleRec_PD").setLabel('servicio','Id Concepto');
           $("#tbDetalleRec_PD").setLabel('importe','Monto');
           $("#tbDetalleRec_PD").hideCol('noimponible');           
           $("label[for=lblNumReciboRec_PD]").html("N\xB0 Nota");
           $("label[for=lblNumDireccionRec_PD]").html("Direcci\xF3n Cliente");
           $("#tdComplmementariosRec_PD").show();
           break;
       case TIPO_DOCUMENTO_PAGO.RECIBO_COLATERAL:
           $("#tbDetalleRec_PD").setLabel('servicio','N\xB0 Servicio');
           $("#tbDetalleRec_PD").setLabel('importe','Monto');
           $("#tbDetalleRec_PD").hideCol('noimponible');           
           $("label[for=lblNumReciboRec_PD]").html("N\xB0 Recibo Colateral");
           $("label[for=lblNumDireccionRec_PD]").html("Direcci\xF3n Cliente");
           $("#tdComplmementariosRec_PD").show();
           break;
   }
}

function imprimirTicket_PAGDOB(idCorrTicket) {
    imprimirTicket(idCorrTicket,false);
}

function hayCamposEnvioVaciosRec_PD(){
    var compEnvRec_PD = [
        {
            id: "#txtIdTipoPagoRec_PD",
            descripcion: "TIPO_DE_PAGO"
        }
    ];
    var compHtml = {
        idTxtTipoPago: "#txtIdTipoPagoRec_PD",
        idTxtNumOperacion : "#txtNumOperacionPosRec_PD",
        idTxtCodCheque : "#txtCodChequeRec_PD",
        idTxtCodTransferencia : "#txtCodTransferenciaRec_PD",
        idTxtImporteEntregado : "#txtImporteEntregadoRec_PD"
    };
    addComponentesComplementariosAlPagar(compEnvRec_PD, compHtml);
    var msjeCompEnv = evaluarCamposVacios(compEnvRec_PD);
    if(isNotVacio(msjeCompEnv.trim())){
        setMensaje("#mensajeRec_PD", "CAMPOS FALTANTES: "+msjeCompEnv, MSG.FRACASO);
        return true;
    }    
    return false;
}

function calcularVueltoRec_PD(){
    $("#lblVueltoCalculadoRec_PD").html("");
    if ($("#txtImporteEntregadoRec_PD").val().trim().length !== 0)
    {
        var vuelto = $("#txtImporteEntregadoRec_PD").val() - $("#txtHTotalPagarRec_PD").val();
        if (vuelto >= 0) {
            $("#lblVueltoCalculadoRec_PD").html(redondea(vuelto, 2));
            adcoui("#btnPagarReciboRec_PD", true);
            setMensaje("#mensajeRec_PD", "REVISE VUELTO", MSG.INFO2);
        }
        else{
            setMensaje("#mensajeRec_PD", "IMPORTE ENTREGADO DEBE SER MAYOR AL TOTAL A PAGAR", MSG.FRACASO);
            adcoui("#btnPagarReciboRec_PD", false);
            $("#txtImporteEntregadoRec_PD").focus();
        }
    }
    else {
        adcoui("#btnPagarReciboRec_PD", true);
        setMensaje("#mensajeRec_PD", "PROCEDA A REALIZAR EL PAGO", MSG.INFO2);
    }
}