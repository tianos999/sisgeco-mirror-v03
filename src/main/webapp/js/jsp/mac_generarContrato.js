var montoPagoContado;
var maxCuotasConvenioFactibilidad;
var montoAPlazo;
var V_TAM_BD_GC_Mac;
var V_TAM_CONV_CONSIDERAR_GC_Mac;
function crearComponentesGC_Mac(listaDuracionContrato, listaFormaPago){
    $("#btnGuardarContratoGC_Mac").button();
    $("#btnImprimirGC_Mac").button();
    $("#btnBuscarFactibilidadGC_Mac").button();
    $("#btnNuevoContratoGC_Mac").button();
    $("#btnAtenderSolicitudGC_Mac").button();
    $("#btnImprimirConvenioGC_Mac").button();
    $("#btnImprimirReciboNotaPagoGC_Mac").button();
    
    estilizaBoton("#btnBuscarFactibilidadGC_Mac",BTN.BUSCAR);
    estilizaBoton("#btnGuardarContratoGC_Mac",BTN.GUARDAR);
    estilizaBoton("#btnImprimirGC_Mac",BTN.IMPRIMIR);
    estilizaBoton("#btnNuevoContratoGC_Mac",BTN.NUEVO);
    estilizaBoton("#btnAtenderSolicitudGC_Mac", BTN.ATENDER_ENVIAR);
    estilizaBoton("#btnImprimirConvenioGC_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnImprimirReciboNotaPagoGC_Mac", BTN.IMPRIMIR);
    
    cargaDataAutoComp(listaDuracionContrato, "#txtIdDuracionServGC_Mac", "#txtDescDuracionServGC_Mac", "#id_nro_meses_tempGC_Mac",function(idDuracion){
        if(idDuracion=="3"){
            habilitarSegunDuracionContrato(true);
        }else {
            habilitarSegunDuracionContrato(false);
        }
    }, null, '4012');

    cargaDataAutoComp(listaFormaPago, "#txtIdFormaPagoGC_Mac", "#txtDescFormaPagoGC_Mac", "#id_montoGC_Mac",function(idFormaPago){
        if(idFormaPago=="2"){
            habilitaSegunFormaPago(true);
            montoPagoContado = $("#id_montoGC_Mac").val();
            $("#id_montoGC_Mac").attr('disabled', false);
        // $("#id_montoGC_Mac").val("");
        }else{
            habilitaSegunFormaPago(false);
            $("#id_montoGC_Mac").val(montoPagoContado);
            $("#id_montoGC_Mac").attr('disabled', true);
        }           
    }, null, "4013");

    crearDialogMensajeConfirmacion("#dialog-generarContratoSuministro", null,
        function(){
            guardarContratoSuministro();
            $("#dialog-generarContratoSuministro").dialog("close");
        },
        null,
        "&#191; EST&Aacute; SEGURO DE GENERAR CONTRATO?");
}

function asignarEventosGC_Mac(){
    saltoSiguiente("#txt_numContratoGC_Mac", "#btnBuscarFactibilidadGC_Mac", 'num');
    saltoSiguiente("#id_nro_meses_tempGC_Mac" , "#id_chk_ptoGC_Mac", 'num');
    saltoSiguiente("#id_montoGC_Mac" ,"#txtIdFormaPagoGC_Mac" ,'num',2, function(){
        if($("#txtIdFormaPagoGC_Mac").val()=="2"){
            $("#id_plazoGC_Mac").focus();
        }else{
            $("#btnGuardarContratoGC_Mac").focus();
        }
    });
    saltoSiguiente("#id_montoInicialGC_Mac" ,"#id_coutaGC_Mac" ,'num',1, function(){
        
        var montoIni= parseFloat($("#id_montoInicialGC_Mac").val());
        var montoIniMin= parseFloat($("#id_montoInicialGCMin_Mac").val());
        var monto= parseFloat($("#id_montoGC_Mac").val());
        if(montoIni>=montoIniMin)
        {
            if( montoIni < monto){
                montoAPlazo=($("#id_montoGC_Mac").val()-$("#id_montoInicialGC_Mac").val()).toFixed(2);
                $("#id_plazoGC_Mac").val(montoAPlazo);
                $("#nro_coutasGC_Mac").focus();
                $("#mensajeGC_Mac").html("");
            }
            else{
                $("#mensajeGC_Mac").html("<span class='lbFracaso'>MONTO INICIAL DEBE SER MENOR QUE MONTO A NEGOCIAR: "+$("#id_montoGC_Mac").val() +"</span>");
                $("#id_plazoGC_Mac").val('');
                montoAPlazo=0;
                $("#id_montoInicialGC_Mac").val('');
                $("#id_montoInicialGC_Mac").focus();
            }
        }
        else{
            $("#mensajeGC_Mac").html("<span class='lbFracaso'>MONTO INICIAL DEBE SER MAYOR O IGUAL QUE MONTO INICIAL MINIMO: "+$("#id_montoInicialGCMin_Mac").val() +"</span>");
            $("#id_plazoGC_Mac").val('');
            $("#id_montoInicialGC_Mac").val('');
            montoAPlazo=0;
            $("#id_montoInicialGC_Mac").focus();
        }
    });
    saltoSiguiente("#id_plazoGC_Mac" , "#nro_coutasGC_Mac", 'num',2);
    saltoSiguiente("#nro_coutasGC_Mac" , "#id_coutaGC_Mac", 'num',0,function(){
        var numCuotas = $("#nro_coutasGC_Mac").val();
        if(numCuotas!=='' && numCuotas <= maxCuotasConvenioFactibilidad){
            if(numCuotas<=0){
                $("#mensajeGC_Mac").html("<span class='lbFracaso'>N&deg; CUOTAS DEBE SER MAYOR A CERO</span>");
                $("#nro_coutasGC_Mac").focus();
            }else{
                 var tasa = $("#interesGC_Mac").val();
                $("#id_coutaGC_Mac").val(redondea(calcularCuotaFijaConvenio_SISGECO(montoAPlazo,Number(numCuotas),Number(tasa)),2)); //montoAPlazo / Number(numCuotas)
                $("#mensajeGC_Mac").html("");
            }
        }
        else{
            $("#nro_coutasGC_Mac").val('');
            $("#id_coutaGC_Mac").val('');
            $("#nro_coutasGC_Mac").focus();
            if(numCuotas > maxCuotasConvenioFactibilidad){
                $("#mensajeGC_Mac").html("<span class='lbFracaso'>N&deg; CUOTAS NO PUEDE SER MAYOR A "+maxCuotasConvenioFactibilidad+" CUOTAS</span>");
            }
            if(numCuotas===''){
                $("#mensajeGC_Mac").html("<span class='lbFracaso'>INGRESE N&deg; DE CUOTAS</span>");
            }
        }
    });
    saltoSiguiente("#id_coutaGC_Mac" , "#interesGC_Mac", 'num',2);
    saltoSiguiente("#interesGC_Mac" , "#fondoGarantiaGC_Mac", 'num',2);
    saltoSiguiente("#fondoGarantiaGC_Mac" , "#penalidadGC_Mac", 'num');
    saltoSiguiente("#penalidadGC_Mac" , "#btnGuardarContratoGC_Mac", 'num');


    $("#btnBuscarFactibilidadGC_Mac").click(function (){
        if($("#txt_numContratoGC_Mac").val().length>0){
            $("#msjReporteMacGeneraContrato").text("");
            buscarSolicitudContratoGC_Mac();
        }
        else{
            $("#txt_numContratoGC_Mac").focus();
        }
        $("#id_montoGC_Mac").focus();
    });
    
    $("#btnNuevoContratoGC_Mac").click(function(){
        cargaDinamicoComercial($("#hddIdFlujoGC_Mac").val(), "nuevoContratoSuministro", "#Mac_generarContrato");
    });
    
    $("#btnImprimirGC_Mac").click(function () {
        $("#msjReporteMacGeneraContrato").text("");
        var enio=$("#formREP_Mac").serialize();
        enio=$.trim(enio);
        var numContrato =$("#txtNumContratoGC_Mac").val();
        $.download('GenerarRep_Mac_ContratoSuministro.htm','filename=reporte&format=pdf&nro_contrato='+numContrato,"btnImprimirGC_Mac","msjReporteMacGeneraContrato","GENERANDO CONTRATO",
            "CONTRATO GENERADO SATISFACTORIAMENTE","OCURRI&Oacute; UN ERROR EL GENERAR CONTRATO");
    });
    $("#btnAtenderSolicitudGC_Mac").click(function(){
        atenderSolicitudGC_Mac();
    });
    $("#btnImprimirConvenioGC_Mac").click(function () {
        $("#msjReporteMacGeneraContrato").text("");
        var enio=$("#formREP_Mac").serialize();
        enio=$.trim(enio);
        var numContrato =$("#txtNumContratoGC_Mac").val();
        $.download('GenerarRep_Mac_ConvenioPagoExtractoJudicialFactibilidadSuministro.htm','filename=reporte&format=pdf&nro_contrato='+numContrato,"btnImprimirConvenioGC_Mac","msjReporteMacGeneraContrato","GENERANDO CONVENIO",
            "CONVENIO GENERADO SATISFACTORIAMENTE","OCURRI&Oacute; UN ERROR EL GENERAR CONTRATO");
    });
    $("#btnImprimirReciboNotaPagoGC_Mac").click(function () {
        $("#msjReporteMacGeneraContrato").text("");
        var enio=$("#formREP_Mac").serialize();
        enio=$.trim(enio);
        var numContrato =$("#txtNumContratoGC_Mac").val();
        $.download('GenerarRep_Mac_Nota.htm','filename=reporte&format=pdf&nro_contrato='+numContrato,"btnImprimirConvenioGC_Mac","msjReporteMacGeneraContrato","GENERANDO NOTA DE PAGO",
            "NOTA DE PAGO GENERADA SATISFACTORIAMENTE","OCURRI&Oacute; UN ERROR EN GENERAR NOTA PAGO");
    });
    
    $("#btnGuardarContratoGC_Mac").click(function(){
        var esDuracionTemporal=$("#txtIdDuracionServGC_Mac").val();
        var esCredito=$("#txtIdFormaPagoGC_Mac").val();
        var objetoNumMeses,objetoFondoAval,objetoPenalidad;
        var objetoPlazo,objetoMontoIni,objetoNumCouta,objetoInteres;
        if(esDuracionTemporal=="3"){
            objetoNumMeses = {
                id:"#id_nro_meses_tempGC_Mac",
                descripcion:"NRO_MESES"
            };
            objetoFondoAval = {
                id:"#fondoGarantiaGC_Mac",
                descripcion:"FONDO_GARANT&Iacute;A"
            };
            objetoPenalidad = {
                id:"#penalidadGC_Mac",
                descripcion:"PENALIDAD"
            };
        }else{
            objetoNumMeses = {
                id:"#txtNombreClienteGC_Mac",
                descripcion:""
            };
            objetoFondoAval = {
                id:"#txtNombreClienteGC_Mac",
                descripcion:""
            };
            objetoPenalidad = {
                id:"#txtNombreClienteGC_Mac",
                descripcion:""
            };
        }
        if(esCredito=="2"){
            objetoPlazo = {
                id:"#id_plazoGC_Mac",
                descripcion:"PLAZO"
            };
            objetoMontoIni = {
                id:"#id_montoInicialGC_Mac",
                descripcion:"MONTO_INICIAL"
            };
            
            objetoNumCouta = {
                id:"#nro_coutasGC_Mac",
                descripcion:"NRO_CUOTAS"
            };
            objetoInteres = {
                id:"#interesGC_Mac",
                descripcion:"INTER&Eacute;S"
            };
            
        }else{
            objetoPlazo = {
                id:"#txtNombreClienteGC_Mac",
                descripcion:""
            };
            objetoMontoIni = {
                id:"#id_montoInicialGC_Mac",
                descripcion:""
            };
            objetoNumCouta = {
                id:"#txtNombreClienteGC_Mac",
                descripcion:""
            };
            objetoInteres = {
                id:"#txtNombreClienteGC_Mac",
                descripcion:""
            }; 
        }
        var prueba = [
        {
            id:"#txtIdDuracionServGC_Mac",
            descripcion:"DURACI&Oacute;N_SERVICIO"
        },

        {
            id:"#id_montoGC_Mac",
            descripcion:"MONTO"
        },
        objetoNumMeses,
        objetoFondoAval,
        objetoPenalidad,
        objetoPlazo,
        objetoMontoIni,
        objetoNumCouta,
        objetoInteres,
        {
            id:"#txtIdFormaPagoGC_Mac",
            descripcion:"FORMA_PAGO"
        }];
        
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeGC_Mac").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            var mensajeRestrincciones="";
            if($("#txtIdFormaPagoGC_Mac").val()==2){
                var monto = $("#id_montoGC_Mac").val();
                var plazo = $("#id_plazoGC_Mac").val();
                var inicial = parseFloat((monto - plazo).toFixed(2));// toFixed(?) redondea al número de decimales requerido
                var nroCuotas = $("#nro_coutasGC_Mac").val();
                //                var montoInicialMinimo = parseFloat((monto*minCuotaIniConvenioFactibilidadResidencial).toFixed(2));
                //                if(inicial<montoInicialMinimo){
                //                    mensajeRestrincciones = mensajeRestrincciones+"INICIAL NO PUEDE SER MENOR AL "+(minCuotaIniConvenioFactibilidadResidencial*100)+"% DEL MONTO,";
                //                }
                if(nroCuotas>maxCuotasConvenioFactibilidad){
                    mensajeRestrincciones = mensajeRestrincciones+" N&deg; CUOTAS NO PUEDE SER MAYOR A "+maxCuotasConvenioFactibilidad+" CUOTAS";
                }
                if(nroCuotas<=0){
                    mensajeRestrincciones = mensajeRestrincciones+" N&deg; CUOTAS DEBE SER MAYOR A CERO";
                }
                if(mensajeRestrincciones.lastIndexOf(",")==($.trim(mensajeRestrincciones).length-1)){
                    mensajeRestrincciones = mensajeRestrincciones.substring(0,mensajeRestrincciones.lastIndexOf(","));
                }
                //                var couta = plazo/nroCuotas;                
                //                $("#id_coutaGC_Mac").val(couta.toFixed(2));
                $("#hddInicialPagarGC_Mac").val($("#id_montoInicialGC_Mac").val());
            }
            if($.trim(mensajeRestrincciones).length!=0){
                $("#mensajeGC_Mac").html("<span class='lbFracaso'> INCONSISTENCIAS: "+mensajeRestrincciones+"</span>");
                gotoHead();
            }else{
                $("#mensajeGC_Mac").html("");
                $("#dialog-generarContratoSuministro").dialog("open");
            }
        }
        $("#txtIdAreaGenCarga_CAS").focus();
    });
    
}

function iniciarGC_Mac(numSolicitud,TAM){
    $("#rowEstablecimientGC_Mac").hide();
    $("#txt_numContratoGC_Mac").focus();
    adcoui("#btnGuardarContratoGC_Mac", false);
    adcoui("#btnImprimirGC_Mac", false);
    adcoui("#btnImprimirConvenioGC_Mac", false);
    adcoui("#btnAtenderSolicitudGC_Mac", false);
    adcoui("#btnImprimirReciboNotaPagoGC_Mac", false);
    adcoui("#btnNuevoContratoGC_Mac", false);
    habilitaComponentes(false);
    habilitaSegunFormaPago(false);
    habilitarSegunDuracionContrato(false);
    
    
    buscaEscogeContrato({
        input:"#txt_numContratoGC_Mac",
        btn:"#btnBuscarFactibilidadGC_Mac"
    });
        
    var numSoli = numSolicitud;
    if((numSoli.length>0)){
        $("#txt_numContratoGC_Mac").val(numSoli);
        buscarFactibilidadporNumSolicitud();
    }
    V_TAM_BD_GC_Mac = TAM;
}

function inicializar_mac_generarContrato(numSolicitud, listaDuracionContrato, listaFormaPago,TAM){
    crearComponentesGC_Mac(listaDuracionContrato, listaFormaPago);
    asignarEventosGC_Mac();
    iniciarGC_Mac(numSolicitud,TAM);
}
function guardarContratoSuministro(){
    var chkptoAgua= $("#id_chk_ptoGC_Mac").is(':checked')? true : false;
    var cuotaMensual = $("#id_coutaGC_Mac").val()=="" ? 0 : $("#id_coutaGC_Mac").val();
    var fondoAval = $("#fondoGarantiaGC_Mac").val()=="" ? 0 : $("#fondoGarantiaGC_Mac").val();
    var intereses = $("#interesGC_Mac").val()=="" ? 0.00 : $("#interesGC_Mac").val();
    var montoPagar = $("#id_montoGC_Mac").val()=="" ? 0 : $("#id_montoGC_Mac").val();
    var nroCuotas = $("#nro_coutasGC_Mac").val()=="" ? 0 : $("#nro_coutasGC_Mac").val();
    var nroMeses = $("#id_nro_meses_tempGC_Mac").val()=="" ? 0 : $("#id_nro_meses_tempGC_Mac").val();
    var penali = $("#penalidadGC_Mac").val()=="" ? 0 : $("#penalidadGC_Mac").val();
    var plazoPago = $("#id_plazoGC_Mac").val()=="" ? 0 : $("#id_plazoGC_Mac").val();

    var data=new Object();
    data.num_solicitud =$("#hddNumSolicitudGC_Mac").val();
    data.couta_mensual = cuotaMensual;
    data.flag_pto_agua = chkptoAgua;
    data.fondo_garantia = fondoAval;
    data.id_forma_pago_t = $("#txtIdFormaPagoGC_Mac").val();
    data.id_duracion_contrato_t = $("#txtIdDuracionServGC_Mac").val();
    data.id_tipo_servicio_t = $("#hddTipoConexionGC_Mac").val();
    data.interes = intereses;
    data.monto = montoPagar;
    data.num_coutas = nroCuotas;
    data.num_meses = nroMeses;
    data.penalidad = penali;
    data.plazo = plazoPago;
    data.inicialCuota = $("#hddInicialPagarGC_Mac").val();
    var url_var;
    if(eval($("#rdo_nuevo_GC_Cat").is(":checked"))){
        url_var="generarContratoNuevoSuministro.htm";
        console.log("generarContratoNuevoSuministro.htm");
    }else{
        data.num_contrato=$("#txtNumContratoGC_Mac").val();
        url_var="actualizarContrato_Firmado.htm";
        console.log("actualizarContrato_Firmado.htm");
    }
    
    ajaxGeneral(url_var, data,function(){
        setMensaje("#mensajeGC_Mac", "GUARDANDO...", 1);
        $("#btnGuardarContratoGC_Mac").button("option","disabled",true);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeGC_Mac").html(msg);
            $("#hddNumContratoGenerado_Mac").val(data);
            $("#txtNumContratoGC_Mac").val(data);
            $("#btnGuardarContratoGC_Mac").button("option", "disabled",true);
            if($("#txtIdFormaPagoGC_Mac").val()==='2'){
                $("#btnImprimirConvenioGC_Mac").button("option", "disabled",false);
                $("#btnImprimirReciboNotaPagoGC_Mac").button("option", "disabled",false);
            }
            $("#btnAtenderSolicitudGC_Mac").button("option", "disabled",false);
            $("#btnImprimirGC_Mac").button("option", "disabled",false);
            $("#btnNuevoContratoGC_Mac").button("option", "disabled",false);
            
        }, function(msg){
            $("#mensajeGC_Mac").html(msg);
            $("#btnGuardarContratoGC_Mac").button("option","disabled",false);
        }, function(msg){
            $("#mensajeGC_Mac").html(msg);
            $("#btnGuardarContratoGC_Mac").button("option","disabled",false);
        });
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensajeGC_Mac").html("<span class='lbFracaso'> "+textStatus+"</span>");
    }, function(){

        });
}
function habilitaComponentes(valor){
    //var valh= (valor==true) ? '': 'disabled';
    var valh= (valor==true) ? false: true;
    $("#txtIdDuracionServGC_Mac").attr('disabled',valh);        
    $("#id_chk_ptoGC_Mac").attr('disabled',valh);
    $("#txtIdFormaPagoGC_Mac").attr('disabled',valh);
    $("#id_montoGC_Mac").attr('disabled',valh);
}
function habilitarSegunDuracionContrato(valor){
    //var valh= (valor==true) ? '': 'disabled';
    var valh= (valor==true) ? false: true;
    $("#id_nro_meses_tempGC_Mac").attr('readonly',valh);
    $("#id_nro_meses_tempGC_Mac").val('');
    $("#fondoGarantiaGC_Mac").attr('readonly',valh);
    $("#fondoGarantiaGC_Mac").val('');
    $("#penalidadGC_Mac").attr('readonly',valh);
    $("#penalidadGC_Mac").val('');
}
function habilitaSegunFormaPago(valor){
    //var valh= (valor==true) ? '': 'disabled';
    var valh= (valor==true) ? false: true;
    //    $("#id_plazoGC_Mac").attr('disabled',valh);
    //    $("#id_plazoGC_Mac").val('');
    $("#id_coutaGC_Mac").val('');
    $("#nro_coutasGC_Mac").attr('disabled',valh);
    $("#id_montoInicialGC_Mac").attr('disabled',valh);
    $("#nro_coutasGC_Mac").val('');
    //$("#interesGC_Mac").attr('disabled',valh);
    $("#interesGC_Mac").val('');
}
function reinicializarPorBusqueda_GC_Mac(){
    $("#btnBuscarFactibilidadGC_Mac").blur() ;
    $("#btnBuscarFactibilidadGC_Mac").button("option","disabled",true); 
    $("#btnImprimirConvenioGC_Mac").button("option","disabled",true);
    $("#btnImprimirReciboNotaPagoGC_Mac").button("option","disabled",true);
    $("#btnAtenderSolicitudGC_Mac").button("option","disabled",true);
    $("#btnImprimirGC_Mac").button("option","disabled",true);
    setMensaje("#mensajeGC_Mac","BUSCANDO...",1);
    $("#id_montoGC_Mac").val('');
    $("#rowEstablecimientGC_Mac").hide();
    $("#txtIdDuracionServGC_Mac").val('');
    $("#txtDescDuracionServGC_Mac").val('');
    $("#txtIdFormaPagoGC_Mac").val('');
    $("#txtDescFormaPagoGC_Mac").val('');
    $("#txtNumFactibilidadGC_Mac").val('');
    $("#txtNumSolicitudGC_Mac").val('');
    $("#txtTipoServicioGC_Mac").val('');
    $("#txtNombreClienteGC_Mac").val('');
    $("#txtDireccionPredioGC_Mac").val('');
    $("#txtServiciosFactiblesGC_Mac").val('');
    $("#hddTipoConexionGC_Mac").val('');
    $("#hddNumSolicitudGC_Mac").val('');
    $("#hddInicialPagarGC_Mac").val('');
    $("#id_chk_ptoGC_Mac").attr('checked','');
    habilitaSegunFormaPago(false);
    habilitarSegunDuracionContrato(false);
}
function buscarSolicitudContratoGC_Mac(){
    var id_tipo=eval($("#rdo_nuevo_GC_Cat").is(":checked"))?1:2;
    $(".rstGC_Mac").each(function(){
        $(this).val("");
    });
    bloqueaContenedor($("#Mac_generarContrato"));
    ajaxGeneral("buscarSolicitudContrato.htm", {
        numContrato:$.trim($("#txt_numContratoGC_Mac").val())
    }, function(){
        reinicializarPorBusqueda_GC_Mac();
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);
            
            $("#btnImprimirGC_Mac").button("option", "disabled",true);
            $("#btnGuardarContratoGC_Mac").button("option", "disabled",false); 
            $("#mensajeGC_Mac").html(msg);
            asignarValorAC("#txtIdDuracionServGC_Mac", "#txtDescDuracionServGC_Mac",1);
            if(datat.idFormaPagoT!=0){
                asignarValorAC("#txtIdFormaPagoGC_Mac", "#txtDescFormaPagoGC_Mac",datat.idFormaPagoT);
            }
            else {
                $("#txtIdFormaPagoGC_Mac").val("0");
                $("#txtDescFormaPagoGC_Mac").val("NO SE GENERO PAGO");
            }
            $("#id_montoGC_Mac").val(toNum(datat.monto,2)); 
                        
            if(datat.modificaInicial==true){
                $("#id_cuotaInicialGC_Mac").val(0*100 +"%");
                $("#id_montoInicialGCMin_Mac").val(toNum(0, 2));
            }else{
                $("#id_cuotaInicialGC_Mac").val(datat.cuotaInicial*100 +"%");
                $("#id_montoInicialGCMin_Mac").val(toNum(datat.montoInicial, 2));
            }
            $("#id_montoInicialGC_Mac").val(toNum(datat.montoInicial,2));
            
            if(datat.modificaCuota==true){
                maxCuotasConvenioFactibilidad =999;
                $("#nro_maxCoutasGC_Mac").val("Max. Cuotas: ---");
            }else{
                maxCuotasConvenioFactibilidad = datat.maxNroCuotas;
                $("#nro_maxCoutasGC_Mac").val("Max. Cuotas: "+datat.maxNroCuotas);
            }
            
            montoAPlazo = (datat.monto - datat.montoInicial).toFixed(2);
            $("#id_plazoGC_Mac").val(montoAPlazo);    
            
            $("#txtNumFactibilidadGC_Mac").val(datat.numFactibilidad);
            $("#txtNumSolicitudGC_Mac").val(datat.numSolicitud);
            $("#txtTipoServicioGC_Mac").val(datat.servSolicitados);
            $("#txtNombreClienteGC_Mac").val(datat.idCliente+" - "+datat.nombreCliente);
            $("#txtDireccionPredioGC_Mac").val(datat.direccionCliente);
            $("#txtServiciosFactiblesGC_Mac").val(datat.descServFactibles);
            $("#hddTipoConexionGC_Mac").val(datat.idServFactibles);
            $("#hddNumSolicitudGC_Mac").val(datat.numSolicitudActual);
            if(datat.descripcionEstablecimiento!=null && $.trim(datat.descripcionEstablecimiento).length>0){
                $("#txtEstablecimientoGC_Mac").val(datat.descripcionEstablecimiento);
                $("#rowEstablecimientGC_Mac").show();
            }
            habilitaComponentes((datat.idServFactibles!=0) ?true :0);
            if(datat.idFormaPagoT===2){
                habilitaSegunFormaPago(true);
                V_TAM_CONV_CONSIDERAR_GC_Mac = V_TAM_BD_GC_Mac;//asignarTAM_SegunCategoria(datat.listCategorias,V_TAM_BD_GC_Mac);//V_TAM_BD_GC_Mac;
                $("#interesGC_Mac").val(V_TAM_CONV_CONSIDERAR_GC_Mac);
                $("#txtIdDuracionServGC_Mac").attr('disabled',true);
                $("#id_nro_meses_tempGC_Mac").attr('disabled',true);
                
            //                $("#nro_coutasGC_Mac").keypress(function(e){                    
            //                    if(e.which != 8){
            //                        var campoNumCuotas = $("#nro_coutasGC_Mac").val();
            //                        if(campoNumCuotas <= maxCuotasConvenioFactibilidad && campoNumCuotas.length <=2){
            //                            var numCuotas = campoNumCuotas + String.fromCharCode(e.which);
            //                            $("#id_coutaGC_Mac").val(redondea(montoAPlazo / Number(numCuotas),2))
            //                        }else{
            //                            $("#mensajeGC_Mac").html("<span class='lbFracaso'>N&deg; CUOTAS NO PUEDE SER MAYOR A "+maxCuotasConvenioFactibilidad+" CUOTAS</span>");
            //                        }
            //                       
            //                    }
            //                        
            //                       
            //                });
            }else{
                $("#txtIdDuracionServGC_Mac").focus();
                $("#id_cuotaInicialGC_Mac").val('');
                $("#id_montoInicialGC_Mac").val('');
                $("#id_montoInicialGCMin_Mac").val('');
                $("#nro_maxCoutasGC_Mac").val('');
                $("#id_plazoGC_Mac").val('');
                $("#interesGC_Mac").val("");
            }
            $("#txtIdFormaPagoGC_Mac").attr('disabled', true);
            $("#id_montoGC_Mac").attr('disabled', true);
            if(id_tipo=='2'){
                $("#txtNumContratoGC_Mac").val($("#txt_numContratoGC_Mac").val());
            }else{
                $("#txtNumContratoGC_Mac").val('POR GENERAR');
            }
            $("#txt_numContratoGC_Mac").focus();
        }, function(msg){
            $("#btnGuardarContratoGC_Mac").button("option", "disabled",true);
            $("#mensajeGC_Mac").html(msg);
            $("#txt_numContratoGC_Mac").focus();
        }, function(msg){
            $("#btnGuardarContratoGC_Mac").button("option", "disabled",true);
            $("#mensajeGC_Mac").html(msg);
        });
    }, function(){
        }, function(){
            $("#btnBuscarFactibilidadGC_Mac").button("option","disabled",false);
            desbloqueaContenedor($("#Mac_generarContrato"));
        });
}

function atenderSolicitudGC_Mac(){
    var numsol = $("#hddNumSolicitudGC_Mac").val();
    globalSolicitudAtender=numsol;
    if(!crearTabNuevo('accionDerivarSolicitudes','DERIVAR SOLICITUDES',AREA.MAC)){
        var arr= $("a:contains('DERIVAR SOLICITUDES')");
        if(arr!==undefined && arr!=null && arr.length!=0){
            $("#txtNumBuscarSolicitud_AS").val(numsol);
            setTimeout(function(){
                $("#btnBuscarSolicitud_AS").click();
            },T_SMALL);
            $(arr[0]).click();
        }
    }
}