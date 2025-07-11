var total_CONSU_RFacturacion;
function inicia_fac_consultarReciboFacturacion(){
    $("#btnBuscarRecibo_CONSU_RF").button();
    estilizaBoton("#btnBuscarRecibo_CONSU_RF", BTN.BUSCAR);
    $("#trEstablecimientoPRF").hide();
    creaTabla_CONSU_RF();
    $.addBtnImprimir("#tbDetalle_CONSU_RF");
        
    saltoSiguiente("#txtSerieRecibo_CONSU_RF", "#txtNumeroRecibo_CONSU_RF");
    saltoSiguiente("#txtNumeroRecibo_CONSU_RF", "#txtVerRecibo_CONSU_RF");
    saltoSiguiente("#txtVerRecibo_CONSU_RF", "#btnBuscarRecibo_CONSU_RF");
    
    
    $("#btnBuscarRecibo_CONSU_RF").click(function(){  
        detallarReciboFacturacion_CONSU_RF();
    });
    $("#txtSerieRecibo_CONSU_RF").focus();
    
    buscaEscogeReciboFacturacion({
        input:"#txtVerRecibo_CONSU_RF",
        btn:"#btnBuscarRecibo_CONSU_RF",
        serieRecFac:"#txtSerieRecibo_CONSU_RF",
        numeroRecFac:"#txtNumeroRecibo_CONSU_RF",
        verificacionRecFac:"#txtVerRecibo_CONSU_RF"
    });
    buscaEscogeReciboFacturacion({
        input:"#txtSerieRecibo_CONSU_RF",
        btn:"#btnBuscarRecibo_CONSU_RF",
        serieRecFac:"#txtSerieRecibo_CONSU_RF",
        numeroRecFac:"#txtNumeroRecibo_CONSU_RF",
        verificacionRecFac:"#txtVerRecibo_CONSU_RF"
    });
    buscaEscogeReciboFacturacion({
        input:"#txtNumeroRecibo_CONSU_RF",
        btn:"#btnBuscarRecibo_CONSU_RF",
        serieRecFac:"#txtSerieRecibo_CONSU_RF",
        numeroRecFac:"#txtNumeroRecibo_CONSU_RF",
        verificacionRecFac:"#txtVerRecibo_CONSU_RF"
    });
}

function creaTabla_CONSU_RF(){
    jQuery("#tbDetalle_CONSU_RF").jqGrid({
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
        pager: "ptbDetalle_CONSU_RF",
        emptyrecords: 'No hay resultados',
        caption: "DETALLE DEL RECIBO" 
    });
}
function detallarReciboFacturacion_CONSU_RF(){
    $("#lblNumRecibo_CONSU_RF").val("");
    $("#id_fechaVencimiento_CONSU_RF").val("");
    $("#lblNumSolicitud_CONSU_RF").val("");
    $("#lblNumCliente_CONSU_RF").val("");
    $("#lblNumSuministro_CONSU_RF").val("");
    $("#lblNumDireccion_CONSU_RF").val("");
    $("#tbDetalle_CONSU_RF").clearGridData();
    var serieRecibo = $.trim($("#txtSerieRecibo_CONSU_RF").val()).toUpperCase();
    var codrec=serieRecibo+"-"+$.trim($("#txtNumeroRecibo_CONSU_RF").val())+"-"+$.trim($("#txtVerRecibo_CONSU_RF").val());
    if(codrec.length<5){
        $("#mensaje_CONSU_RF").html('<span class="lbFracaso">Complete los datos por favor.</span>');
        return;
    }
    if($("#txtSerieRecibo_CONSU_RF").val()=='' || $("#txtNumeroRecibo_CONSU_RF").val()=='' || $("#txtVerRecibo_CONSU_RF").val()=='') return;
      
    ajaxGeneral("consultarReciboFacturacion.htm", {
        codrec:codrec
    }, 
    function(){
        $("#btnBuscarRecibo_CONSU_RF").blur();
        $("#btnBuscarRecibo_CONSU_RF").button("option","disabled",true);
        adcoui("#btnBuscarRecibo_CONSU_RF", false);
        $("#mensaje_CONSU_RF").html('<span class="lbinfo">BUSCANDO RECIBO...</span>');
    }, function(datar){
        ejecutarSuccessDefault(datar,
            function(mensaje , data){
                var datare = JSON.parse(data);
                var idTipoPago=datare.idTipoPago;
                var aptoParaPagar= datare.aptoParaPagar;
                var fechaVencimiento = datare.fechaVencimientoRecibo;
                var msg=datare.mensaje;
                $("#btnBuscarRecibo_CONSU_RF").button("option","disabled",false);
                $("#lblNumRecibo_CONSU_RF").val(datare.codigo_recibo);
                $("#id_fechaVencimiento_CONSU_RF").val(fechaVencimiento);
                $("#lblNumSuministro_CONSU_RF").val(datare.nro_suministro);
                $("#lblNumCliente_CONSU_RF").val(datare.nombre_cliente);
                $("#lblNumDireccion_CONSU_RF").val(datare.direccion_suministro);
                var contRow = 1;
                jQuery.each(datare.detalle_recibo,function(){                    
                    this.importe=Number(this.importe).toFixed(2);
                    total_CONSU_RFacturacion = this.importe;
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
                $("#tbDetalle_CONSU_RF").jqGrid('setGridParam',{
                    data:datare.detalle_recibo
                });
                $("#tbDetalle_CONSU_RF").trigger('reloadGrid');
                if(aptoParaPagar==1){//se puede pagar
                    setMensaje("#mensaje_CONSU_RF", msg, 2);
                }else{
                    //if(flagSaneado || flagJudicial || flagEnConvenio || flagAfectadoNota || idEstado!=1 || (idEstado==1 && (idEstadoReciboAnterior==1 || idEstadoReciboAnterior==5 || idEstadoReciboAnterior==6))){
                    setMensaje("#mensaje_CONSU_RF", msg, 3);
                    //$("#txtSerieRecibo_CONSU_RF").focus();
                    $("#txtNumeroRecibo_CONSU_RF").focus();
                }
                
            },function(mensaje){
                $("#mensaje_CONSU_RF").html(mensaje);
                $("#txtSerieRecibo_CONSU_RF").focus();
            },function(mensaje){
                $("#mensaje_CONSU_RF").html(mensaje);
                $("#txtSerieRecibo_CONSU_RF").focus();
            });
    }, function(){}, function(){
        $("#btnBuscarRecibo_CONSU_RF").button("option","disabled",false);
    });
}