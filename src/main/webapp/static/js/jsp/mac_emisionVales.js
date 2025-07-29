/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var necesitaDestinoEV_Mac;
function inicializar_mac_emisionVales(listas){
    crearComponentesEV_Mac(listas);
    asignarEventosEV_Mac();    
    iniciarEV_Mac();
    necesitaDestinoEV_Mac = false;
    
    $("#tabsRegistrarEmisionVale_Mac").tabs('select',0);
    $('#tabsRegistrarEmisionVale_Mac').tabs({
    });       
    chkOtroMotivo();
    inicioEmisionValesEV_Mac(false);
}

function chkOtroMotivo(){    
    $("#chkOtroMotivoGuiaRemision").click(function(){
        if(valch("#chkOtroMotivoGuiaRemision")){
            $("#txtIdMotivoTraslado").val("");
            $("#txtDescMotivoTraslado").val("");            
            adco("#txtIdMotivoTraslado",false);
            $("#taOtroMotivoGuiaRemision").attr("disabled", false);
            $("#taOtroMotivoGuiaRemision").focus();
        }
        else{
            $("#txtIdMotivoTraslado").val("1");
            $("#txtDescMotivoTraslado").val("VENTA");
            adco("#txtIdMotivoTraslado",true);
            $("#taOtroMotivoGuiaRemision").attr("disabled", true);
        }
    });    
}

function crearComponentesEV_Mac(listas){
    $("#btnBuscarSolicitudEV_Mac").button();    
    estilizaBoton("#btnBuscarSolicitudEV_Mac", BTN.BUSCAR);
    $("#btnAddValeEV_Mac").button();    
    estilizaBoton("#btnAddValeEV_Mac", BTN.AGREGAR);
    $("#btnRecargarEV_Mac").button();    
    estilizaBoton("#btnRecargarEV_Mac", BTN.NUEVO);
    $("#btnRegistrarEV_Mac").button();
    estilizaBoton("#btnRegistrarEV_Mac", BTN.GUARDAR);
    $("#btnImprimirEV_Mac").button();
    estilizaBoton("#btnImprimirEV_Mac", BTN.IMPRIMIR);
    $("#btnCerrarEV_Mac").button();
    estilizaBoton("#btnCerrarEV_Mac", BTN.CANCELAR);
    crearTablaValesDesigualesEV_Mac();
    buscaEscogeDocumento({
        input:"#txtNumSolicitudEV_Mac",
        btn:"#btnBuscarSolicitudEV_Mac",
        tipo:TIPO_DOC_BED.SOLICITUD
    });
    saltoSiguiente("#txtDescCisternaEV_Mac", "#txtNumDiasCaducidadEV_Mac", null, null, function(){
        if(necesitaDestinoEV_Mac ===true){
            $("#txtNumZonaDestinoEV_Mac").focus();   
        }        
    });
    saltoSiguiente("#txtNumDiasCaducidadEV_Mac", "#btnAddValeEV_Mac");
    $("#txtDescCisternaEV_Mac").blur(function(){
        $("#txtMarcaPlacaTransporte").val($(this).val());
    });
    $("#txtNumDiasCaducidadEV_Mac").blur(function(){
        if(isNotVacio($(this).val())){
            $("#txtFechaCaducidadEV_Mac").val(obtenerfechaAPartirDeNumeroDeDias(Number($.trim($(this).val()))));
        }        
    });
    crearDialogMensajeConfirmacion("#dialog-realizaEmisionVale", null, function(){
        registrarEmisionValeEV_Mac();
    }, null, "DESEA EMITIR EL(LOS) VALE(S)");
    crearDialogMensajeConfirmacion("#dialog-cierreEmisionVale", null, function(){
        cerrarPestania();
    }, null, "DESEA CERRAR LA EMISION DE VALE");
    
    cargaDataAutoComp(listas.listaMotivoTraslado, "#txtIdMotivoTraslado", "#txtDescMotivoTraslado", "#txtRucTransportistaGuiaRemision", null, null, '8058');
    
    cargaDataAutoComp(listas.listaTipoMedioDespacho, "#txtIdMedioDespachoEV_Mac", "#txtDescMedioDespachoEV_Mac", "#txtIdCisternaEV_Mac", function(idMedio){
        seleccionarTipoMedioDespachoEV_Mac(idMedio);
    }, 1, '8035');
    
    $("#lblNGuiaRemision").html(listas.nroRegGuiaEmision);
    
    asignarValorAC("#txtIdMotivoTraslado", "#txtDescMotivoTraslado", 1);
    $("#txtFechaGuiaRemision_MAC").datepicker({
        firstDay: 1, 
        changeMonth: true, 
        changeYear: true,
        dateFormat:'dd/mm/yy',
        minDate: getFechaActualEV_Mac()
    });
    $("#txtFechaGuiaRemision_MAC").mask("99/99/9999");
}

function seleccionarTipoMedioDespachoEV_Mac(idTipoMedioT, placaCisterna){
    if(idTipoMedioT.toString() !== TIPO_MEDIO_DESPACHO.CILINDROS.toString()) {
        $("#txtIdCisternaEV_Mac").val("");
        $("#txtDescCisternaEV_Mac").val("");
        radco("#txtDescCisternaEV_Mac", true);
        adco("#txtDescCisternaEV_Mac", false);
        adco("#txtIdCisternaEV_Mac", true);
        $("#lblPlacaCisterna").html("(*)Placa Cisterna");
        $("#txtIdCisternaEV_Mac").css("display", 'inline');
        obtenerCisternasPorMedioDespacho(idTipoMedioT, "#txtIdCisternaEV_Mac", "#txtDescCisternaEV_Mac", "#txtNumDiasCaducidadEV_Mac", function(){
            $("#txtMarcaPlacaTransporte").val($("#txtDescCisternaEV_Mac").val());
        }, null, null, null, null, function (){
            asignarValorAC("#txtIdCisternaEV_Mac", "#txtDescCisternaEV_Mac", placaCisterna, null, null, true);
            if(placaCisterna!==null && placaCisterna !==undefined && placaCisterna !== '')$("#chkValesIgualesEV_Mac").focus();
        });
    } else {
        $("#txtIdCisternaEV_Mac").val("");
        $("#txtDescCisternaEV_Mac").val("");
        radco("#txtDescCisternaEV_Mac", false);
        adco("#txtDescCisternaEV_Mac", true);
        adco("#txtIdCisternaEV_Mac", false);
        $("#lblPlacaCisterna").html("&nbsp;&nbsp;&nbsp;Placa Cisterna");
        $("#txtIdCisternaEV_Mac").autocomplete("destroy");
        $("#txtDescCisternaEV_Mac").removeClass('autocomp');
        $("#txtIdCisternaEV_Mac").removeClass('autocomp');
        $("#txtIdCisternaEV_Mac").css("display", 'none');
        $("#txtDescCisternaEV_Mac").focus();
    }
}

function asignarEventosEV_Mac(){    
    saltoSiguiente("#txtNumSolicitudEV_Mac", "#btnBuscarSolicitudEV_Mac", "num");
    saltoSiguiente("#txtFechaGuiaRemision_MAC", "#txtDescPuntoPartidaGuiaRemision");
    saltoSiguiente("#txtDescPuntoPartidaGuiaRemision", "#txtPuntoLlegadaGuiaRemision");
    saltoSiguiente("#txtPuntoLlegadaGuiaRemision", "#txtRucTransportistaGuiaRemision");
    saltoSiguiente("#txtRucTransportistaGuiaRemision", "#txtNombresTransportistaGuiaRemision");
    saltoSiguiente("#txtNombresTransportistaGuiaRemision", "#txtMarcaPlacaTransporte");
    saltoSiguiente("#txtMarcaPlacaTransporte", "#txtLicenciaTransporte");
    saltoSiguiente("#txtLicenciaTransporte", "#btnAddValeEV_Mac");
    
    $("#btnBuscarSolicitudEV_Mac").click(function(){
        var numSolicitud = $("#txtNumSolicitudEV_Mac").val();
        if(numSolicitud.length===0){
            setMensaje("#mensajeEV_Mac","INGRESE UN N\xDAMERO DE SOLICITUD PARA CONSULTAR", MSG.INFO);
            $("#txtNumSolicitudEV_Mac").focus();
            return;
        }else{
            buscarSolicitudEV_Mac();
        }
    });
    
    $("#btnRecargarEV_Mac").click(function(){
        cargaDinamicoComercial($("#idFlujoEV_Mac").val(),"recargar","#divPadreEV_Mac"); 
    });
    
    $("#btnAddValeEV_Mac").click(function(){
        evaluarRegistrarEmisionValeEV_Mac();        
    });
    
    $("#btnImprimirEV_Mac").click(function(){
        var idValesGenerados = $("#txtHIdValesGenEV_Mac").val();
        if(idValesGenerados.length ==0){
            setMensaje("#mensajeEV_Mac","NO SE PUEDE IMPRIMIR VALES DEBIDO A QUE NO SE HAN REGISTRADOS LOS VALES",3);
        }else{
            $.download('GenerarRep_Mac_Vale.htm','filename=reporte&format=pdf&idCorrValesSeparadosComa=' + idValesGenerados,"btnImprimirEV_Mac","mensajeEV_Mac","GENERANDO VALES","VALE GENERADO CORRECTAMENTE","OCURRIO UN ERROR AL GENERAR VALE");                   
        }    
    });
    
    $("#btnRegistrarEV_Mac").click(function(){
        var dataPost=$("#listValesDesigualesEV_Mac").getGridParam('data');
        if(dataPost.length===0){
            setMensaje("#mensajeEV_Mac","NO HAY VALES AGREGADOS PARA REGISTRAR. DEBE AGREGAR VALES A LA TABLA",3);
            return;
        }
        $("#dialog-realizaEmisionVale").dialog("open");    
    });
    
    $("#btnCerrarEV_Mac").click(function(){
        $("#dialog-cierreEmisionVale").dialog("open");      
    });      
    
    $("#chkValesIgualesEV_Mac").click(function(){
        var chk= valch("#chkValesIgualesEV_Mac");
        if(chk===true){
            adco("#txtCantidadValesEV_Mac", true);
            radco("#txtCantidadValesEV_Mac", false);
            adco("#txtCantidadM3EV_Mac", false);
            radco("#txtCantidadM3EV_Mac", true); 
            $("#txtCantidadM3EV_Mac").val("");
            $("#txtCantidadValesEV_Mac").focus();            
        }else{
            $("#txtCantidadValesEV_Mac").val("1");
            $("#txtCantidadM3EV_Mac").val("");
            adco("#txtCantidadValesEV_Mac", false);
            radco("#txtCantidadValesEV_Mac", true);
            adco("#txtCantidadM3EV_Mac", true);
            radco("#txtCantidadM3EV_Mac", false);            
            $("#txtCantidadM3EV_Mac").focus();
        }
        $("#listValesDesigualesEV_Mac").clearGridData();
    }); 
    
    saltoSiguiente("#txtCantidadValesEV_Mac", "#txtIdPozoEV_Mac", "num",0, function(){calcularYAsignarTotalEV_Mac();});
    //saltoSiguiente("#txtCantidadM3EV_Mac", "#txtIdPozoEV_Mac", "num",2,function(){calcularYAsignarTotalEV_Mac();});
    saltoSiguiente("#txtCantidadM3EV_Mac", "#txtIdPozoEV_Mac", "num",0,function(){calcularYAsignarTotalEV_Mac();});
//    $("#txtCantidadValesEV_Mac").blur(calcularYAsignarTotalEV_Mac);
//    $("#txtCantidadM3EV_Mac").blur(calcularYAsignarTotalEV_Mac);
}

function evaluarGuiaRemision(){           
    var comp = [{
            id: "#txtFechaGuiaRemision_MAC",
            descripcion: "FECHA_INICIO_TRAMITE"
        }, {
            id: "#txtDescPuntoPartidaGuiaRemision",
            descripcion: "PUNTO_PARTIDA"
        }, {
            id: "#txtPuntoLlegadaGuiaRemision",
            descripcion: "PUNTO_LLEGADA"
        }
    ]; 
    
    var mensaje = evaluarCamposVacios(comp);
    if($.trim(mensaje).length !==0){
        setMensaje("#mensajeEV_Mac","CAMPOS FALTANTES EN DATOS GU\xCDA REMISI\xD3N: "+mensaje, MSG.FRACASO);
        return true;
    }
    return false;
}

function evaluarRegistrarEmisionValeEV_Mac(){
    setMensaje("#mensajeEV_Mac", "", MSG.INFO);
    var comp = [{
            id:"#txtCantidadValesEV_Mac",
            descripcion:"CANTIDAD_VALES"
        },{
            id:"#txtCantidadM3EV_Mac",
            descripcion:"CANTIDAD_M<sup>3</sup>"
        },{
            id:"#txtIdPozoEV_Mac",
            descripcion:"POZO"
        },{
            id:"#txtIdMedioDespachoEV_Mac",
            descripcion:"MEDIO_DE_DESPACHO"
        }]; 
    
    var idMedio = $("#txtIdMedioDespachoEV_Mac").val();
    
    if(idMedio !== TIPO_MEDIO_DESPACHO.CILINDROS){
        comp.push({
            id:"#txtIdCisternaEV_Mac",
            descripcion:"CISTERNA"
        });
    }    
    $("#tabsRegistrarEmisionVale_Mac").tabs("option", "selected",0 );    
    var mensaje = evaluarCamposVacios(comp);
    if($.trim(mensaje).length !==0){          
        setMensaje("#mensajeEV_Mac","CAMPOS FALTANTES EN DATOS DEL VALE: "+mensaje, MSG.FRACASO);
        return;
    }
    /*Validar destino del agua*/
    if(necesitaDestinoEV_Mac === true){
        var zona = $("#txtNumZonaDestinoEV_Mac").val();
        var via = $("#txtNumViaDestinoEV_Mac").val();
        var referencia = $("#txtReferenciaDestinoEV_Mac").val();
        if(!isNotVacio(zona) && !isNotVacio(via) && !isNotVacio(referencia)){
            setMensaje("#mensajeEV_Mac","DEBE INDICAR AL MENOS UN DATO PARA EL DESTINO DEL AGUA", MSG.FRACASO);
            $("#txtNumZonaDestinoEV_Mac").focus();
            return;
        }
    }
    $("#tabsRegistrarEmisionVale_Mac").tabs("option", "selected",1 );
    if(evaluarGuiaRemision()){        
        return;        
    }    
    $("#tabsRegistrarEmisionVale_Mac").tabs("option", "selected",0 );
    addValeEV_Mac();
}

function calcularYAsignarTotalEV_Mac(){
    var cantidadVales = Number(Number($("#txtCantidadValesEV_Mac").val()).toFixed(0));
    var cantidadM3=0;    
    var totalSol =  Number($("#lblTotalEV_Mac").html()).toFixed(2);
    var compraSol = Number($("#lblCompraM3EV_Mac").html()).toFixed(2);
    var saldo = Number(Number($("#lblSaldoM3EV_Mac").html()).toFixed(2)),cantAcumulada=0,cantTotal=0;
    setMensaje("#mensajeEV_Mac", "", 0);        
    if(valch("#chkValesIgualesEV_Mac")){
        if(cantidadVales == 0){
            $("#txtCantidadValesEV_Mac").val("");
            setMensaje("#mensajeEV_Mac", "INGRESE CANTIDAD DE VALES MAYOR A CERO", 3);
            return;
        }
        cantidadM3 = Number(saldo / cantidadVales).toFixed(2);   
        saldo=Number($("#lblSaldoM3EV_Mac").html()).toFixed(2);
        $("#txtCantidadM3EV_Mac").val(cantidadM3);
        $("#txtCantidadBienTransportadoGuiaRemision").val(cantidadM3);    
        if(cantidadM3 ==0){                            
            $("#txtCantidadM3EV_Mac").val("");
            setMensaje("#mensajeEV_Mac", "CANTIDAD DE METROS CUBICOS DEBE SER MAYOR A CERO", 3);
            return;
        }
        if(cantidadM3 - saldo >0){
            setMensaje("#mensajeEV_Mac", "CANTIDAD DE METROS CUBICOS DEBE SER MENOR AL SALDO "+saldo, 3);
            return;
        }
    }else{
        if(cantidadVales !== 1){
            $("#txtCantidadValesEV_Mac").val("");
            setMensaje("#mensajeEV_Mac", "CANTIDAD DE VALES DEBE SER IGUAL A UNO", 3);
            return;
        }
        cantAcumulada=obtenerCantidadAcumuladaVales();
        cantidadM3=Number(Number($("#txtCantidadM3EV_Mac").val()).toFixed(2));
        if(cantidadM3 == 0){                            
            $("#txtCantidadM3EV_Mac").val("");;
            setMensaje("#mensajeEV_Mac", "INGRESE CANTIDAD DE METROS CUBICOS MAYOR A CERO", 3);
            return;
        }
        cantTotal=Number(Number(cantAcumulada+cantidadM3).toFixed(2));
        if(cantTotal>saldo){
            setMensaje("#mensajeEV_Mac", "CANTIDAD DE METROS CUBICOS NO DEBE SER MAYOR AL SALDO "+Number(saldo-cantAcumulada), 3);
            return;
        }
        $("#txtCantidadBienTransportadoGuiaRemision").val(cantidadM3);    
    }
    
    var producto = Number(cantidadVales * cantidadM3);    
    var precioUnidad = Number(totalSol/ compraSol);
    var totalVale = Number(producto * precioUnidad).toFixed(2);
    precioUnidad = Number(precioUnidad.toFixed(2));
    $("#txtImportexM3EV_Mac").val(precioUnidad);
    $("#txtTotalValeEV_Mac").val(totalVale);   
}

function registrarEmisionValeEV_Mac(){            
    var listVales=obtenerListaValesEnviarEV_Mac();
    var url = "registrarEmisionVale.htm";
    ajaxGeneral(url, {
        listVales: JSON.stringify(listVales)
    }, function(){
        adcoui("#btnRegistrarEV_Mac", false);
        setMensaje("#mensajeEV_Mac", "REGISTRANDO VALE...", 1);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            $("#txtHIdValesGenEV_Mac").val(data);
            adcoui("#btnImprimirEV_Mac", true);
            adcoui("#btnAddValeEV_Mac",false);
            adco("#listValesDesigualesEV_Mac .btnatend",false);
            setMensaje("#mensajeEV_Mac", mensaje, 1);
        }, function(error){
            setMensaje("#mensajeEV_Mac", error, 4);
            adcoui("#btnRegistrarEV_Mac", true);
        },  function(error){
            setMensaje("#mensajeEV_Mac", error, 4);
            adcoui("#btnRegistrarEV_Mac", true);
        });        
    }, function(a,b,error){
        setMensaje("#mensajeEV_Mac", error, 4);
        adcoui("#btnRegistrarEV_Mac", true);
    }, function(){
        //        adcoui("#btnRegistrarEV_Mac", true);
        });    
}

function getDataPostEV_Mac(){   
    return {
        cantidadM3 : parseInt($("#txtCantidadM3EV_Mac").val()), 
        numCompraVale:$("#txtHNumCompraValeEV_Mac").val(),
        numInscripcion:$("#lblNumInscripcionEV_Mac").html(),
        valesIguales:valch("#chkValesIgualesEV_Mac"),
        idPozo: $("#txtIdPozoEV_Mac").val(),
        descPozo: $("#txtDescPozoEV_Mac").val(),
        idMedioDespacho: $("#txtIdMedioDespachoEV_Mac").val(),
        descMedioDespacho: $("#txtDescMedioDespachoEV_Mac").val(),
        placaCisterna: $("#txtDescCisternaEV_Mac").val().toUpperCase(),
        numZonaDestino:necesitaDestinoEV_Mac? $("#txtNumZonaDestinoEV_Mac").val():"",
        descZona:necesitaDestinoEV_Mac? $("#txtTipoZonaDestinoEV_Mac").val()+" "+$("#txtDescZonaDestinoEV_Mac").val():"",
        numViaDestino:necesitaDestinoEV_Mac?$("#txtNumViaDestinoEV_Mac").val():"",
        descVia:necesitaDestinoEV_Mac? $("#txtTipoViaDestinoEV_Mac").val()+" "+$("#txtDescViaDestinoEV_Mac").val():"",
        referenciaDestino: necesitaDestinoEV_Mac?$("#txtReferenciaDestinoEV_Mac").val():"",
        importeTotalVale: $("#txtTotalValeEV_Mac").val(),        
        numDiasFechaVencimiento: $("#txtNumDiasCaducidadEV_Mac").val(),
        toValeGuiaRemision: obtenerValeGuiaRemisionEV_Mac()
    };    
}

function obtenerValeGuiaRemisionEV_Mac(){
    var isRuc = $.trim($("#lblRucGuiaRemision").html())=="RUC";
    return JSON.stringify({
        fechaTramite: $("#txtFechaGuiaRemision_MAC").val(),
        destinatario: $("#txtDestinatarioGuiaRemision").val(),
        ruc: isRuc?$("#txtRucGuiaRemision").val():'',
        docIdentidad: isRuc?'':$("#txtRucGuiaRemision").val(),        
        puntoPartida: $("#txtDescPuntoPartidaGuiaRemision").val(),
        puntoLlegada: $("#txtPuntoLlegadaGuiaRemision").val(),
        idMotivoTrasladoAguaT: $("#txtIdMotivoTraslado").val(),
        descMotivoTrasladoAguaT: $("#txtDescMotivoTraslado").val(),
        cantidadBien: $("#txtCantidadBienTransportadoGuiaRemision").val(),
        rucTransportista: $("#txtRucTransportistaGuiaRemision").val(),
        denominacionTransportista: $("#txtNombresTransportistaGuiaRemision").val().toUpperCase(),
        marcaPlacaTransporte: $("#txtMarcaPlacaTransporte").val().toUpperCase(),
        licenciaConducirTransporte: $("#txtLicenciaTransporte").val().toUpperCase(),
        flagOtroMotivoTrasladoAgua: valch("#chkOtroMotivoGuiaRemision"),
        otroMotivoTrasladoAgua: $("#taOtroMotivoGuiaRemision").val()
    });
}

function iniciarEV_Mac(){
    $("#divDatosEV_Mac input").attr('disabled', true);
    adcoui("#btnRegistrarEV_Mac", false);
    adcoui("#btnImprimirEV_Mac", false);
    adcoui("#btnAddValeEV_Mac", false);
    $("#tablaValesDesigualesEV_Mac").hide();
    $("#divDatosDestinoEV_Mac").hide();
    $("#txtNumSolicitudEV_Mac").focus();
}

function buscarSolicitudEV_Mac(){
    var numSolicitud = $("#txtNumSolicitudEV_Mac").val();
    var url = "buscarInfoSolicitudEmisionVales.htm";
    var exito=false;
    ajaxGeneral(url,{
        numSolicitud: numSolicitud
    }, function(){
        adcoui("#btnBuscarSolicitudEV_Mac", false);
        setMensaje("#mensajeEV_Mac","BUSCANDO SOLICITUD...", MSG.INFO);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            var d = JSON.parse(data);
            llenarCabeceraEV_Mac(d);
            llenarDatosGuiaRemisionEV_Mac(d);
            exito=d.existeSaldo;
            setMensaje("#mensajeEV_Mac",mensaje, MSG.INFO2);                                
        }, function(error){
            setMensaje("#mensajeEV_Mac",error, MSG.FRACASO);
        }, function(error){
            setMensaje("#mensajeEV_Mac",error, MSG.EXCEPTION);            
        });
    }, function(a,b,error){
        setMensaje("#mensajeEV_Mac",error, MSG.EXCEPTION);
    }, function(){        
        adcoui("#btnBuscarSolicitudEV_Mac", !exito);
        adco("#txtNumSolicitudEV_Mac", !exito);
        inicioEmisionValesEV_Mac(exito);
        if(exito){
            $("#chkValesIgualesEV_Mac").focus();
        }else{
            $("#txtNumSolicitudEV_Mac").focus();
        }
    });
}

function inicioEmisionValesEV_Mac(flag){           
   adco("#chkValesIgualesEV_Mac",flag);
   radco("#chkValesIgualesEV_Mac",!flag);
   adco("#txtCantidadM3EV_Mac",flag);   
   radco("#txtCantidadM3EV_Mac",!flag);   
   adco("#txtIdPozoEV_Mac",flag);   
   radco("#txtIdPozoEV_Mac",!flag);   
   adco("#txtIdMedioDespachoEV_Mac",flag);   
   adco("#txtIdCisternaEV_Mac", flag);
//   adco("#txtDescCisternaEV_Mac",flag);   
//   radco("#txtDescCisternaEV_Mac",!flag);   
   adco("#txtNumDiasCaducidadEV_Mac",flag);   
   radco("#txtNumDiasCaducidadEV_Mac",!flag);   
   adco("#txtFechaGuiaRemision_MAC",flag);   
   radco("#txtFechaGuiaRemision_MAC",!flag);   
   adco("#txtDescPuntoPartidaGuiaRemision",flag);   
   radco("#txtDescPuntoPartidaGuiaRemision",!flag);   
   adco("#txtPuntoLlegadaGuiaRemision",flag);   
   radco("#txtPuntoLlegadaGuiaRemision",!flag);   
   adco("#chkOtroMotivoGuiaRemision",flag);   
   radco("#chkOtroMotivoGuiaRemision",!flag);   
   adco("#txtIdMotivoTraslado",flag);   
   adco("#txtRucTransportistaGuiaRemision",flag);   
   radco("#txtRucTransportistaGuiaRemision",!flag);   
   adco("#txtNombresTransportistaGuiaRemision",flag);   
   radco("#txtNombresTransportistaGuiaRemision",!flag);   
//   adco("#txtMarcaPlacaTransporte",flag);   
//   radco("#txtMarcaPlacaTransporte",!flag);   
   adco("#txtLicenciaTransporte",flag);   
   radco("#txtLicenciaTransporte",!flag);   
   adcoui("#btnRegistrarEV_Mac", flag);
   adcoui("#btnAddValeEV_Mac", flag);
   if(flag)$("#tablaValesDesigualesEV_Mac").show();else $("#tablaValesDesigualesEV_Mac").hide();
}

function llenarCabeceraEV_Mac(data){
    $("#lblNumSolicitudEV_Mac").html(data.numSolicitud);
    $("#lblCategoriaEV_Mac").html(data.idCategoria+"-"+data.descCategoria);    
    $("#lblFechaSolEV_Mac").html(data.fechaSolicitud);
    $("#lblClienteEV_Mac").html(data.numDocumentoSolicitante+"-"+data.nombreCompleto);
    $("#txtDestinatarioGuiaRemision").val(data.nombreCompleto);       
    $("#lblNumInscripcionEV_Mac").html(data.numInscripcion>0?data.numInscripcion:"");
    $("#lblConceptoVentaEV_Mac").html(data.idConceptoVenta+"-"+data.descConceptoVenta);
    $("#lblMotivoVentaEV_Mac").html(data.idMotivoVenta+"-"+data.descMotivoVenta);
    $("#lblTipoPagoEV_Mac").html(data.idTipoPago+"-"+data.descTipoPago);
    $("#lblTotalEV_Mac").html(Number(data.total).toFixed(2));
    $("#lblCompraM3EV_Mac").html(data.cantidadCompra);
    $("#lblSaldoM3EV_Mac").html(data.cantidadPendiente);
    $("#txtHNumCompraValeEV_Mac").val(data.numCompraVale);    
    $('#txtNumDiasCaducidadEV_Mac').val(data.numDiasVencimientoVale);
    $('#txtFechaCaducidadEV_Mac').val(data.fecVencimientoVale);
     
    cargaDataAutoComp(data.listaPozos, "#txtIdPozoEV_Mac", "#txtDescPozoEV_Mac", "#txtIdMedioDespachoEV_Mac", 
        function(){
            $("#txtDescPuntoPartidaGuiaRemision").val($("#txtDescPozoEV_Mac").val());
        }
    );       
    
    if(data.necesitaDestino=== true){
        necesitaDestinoEV_Mac = true;
        var listaVias = JSON.parse(data.listaVias);       
        var listaZonas = JSON.parse(data.listaZonas);       
        cargaDataAutoCompConTipo(listaVias, "#txtNumViaDestinoEV_Mac",  "#txtDescViaDestinoEV_Mac", "#txtTipoViaDestinoEV_Mac","#txtReferenciaDestinoEV_Mac", 3);
        cargaDataAutoCompConTipo(listaZonas, "#txtNumZonaDestinoEV_Mac", "#txtDescZonaDestinoEV_Mac", "#txtTipoZonaDestinoEV_Mac","#txtNumViaDestinoEV_Mac", 3);
        asignarValorACConTipo("#txtNumViaDestinoEV_Mac", "#txtDescViaDestinoEV_Mac", "#txtTipoViaDestinoEV_Mac", data.numVia);
        asignarValorACConTipo("#txtNumZonaDestinoEV_Mac", "#txtDescZonaDestinoEV_Mac", "#txtTipoZonaDestinoEV_Mac", data.numZona);
        saltoSiguiente("#txtReferenciaDestinoEV_Mac", "#btnRegistrarEV_Mac");
        $("#txtReferenciaDestinoEV_Mac").val(data.referencia);
        $("#divDatosDestinoEV_Mac").show();        
    }
    
    asignarValorAC("#txtIdMedioDespachoEV_Mac", "#txtDescMedioDespachoEV_Mac", data.idTipoMedioDespachoT, function(idMedioDespachoT){
        seleccionarTipoMedioDespachoEV_Mac(idMedioDespachoT, data.placaCisterna);
    });
}
function crearTablaValesDesigualesEV_Mac(){
        $("#tablaValesDesigualesEV_Mac").html("<table id='listValesDesigualesEV_Mac' class='w100'></table><div id='plistValesDesigualesEV_Mac' class='w100'></div>");
        jQuery("#listValesDesigualesEV_Mac").jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: "auto",
        caption: "VALES AGREGADOS",
        width:717,                
        rowNum: 5,
        rowList: [5,10],
        rownumbers: true,
        colNames:['Cantidad (m3)','Cantidad Total','Compra Vale','numInscripcion','valesIguales','Id Pozo','Pozo','id M. Despacho','M. Despacho','P. Cisterna','Num Zona','Zona','Num Via','Via', 'Referencia','Importe Total', 'numDiasFechaVencimiento', '<img src=\u0027resources/imagenes/delete_icon.png\u0027/>', 'toValeGuiaRemision'],
        colModel:[
        {
            name:'cantidadM3',
            index:'cantidadM3',
            width: 4,
            align: 'center'
        },
        {
            name:'cantidadTotal',
            index:'cantidadTotal',
            key: true,
            hidden: true
        },
        {
            name:'numCompraVale',
            index:'numCompraVale',
            hidden: true
        },
        {
            name:'numInscripcion',
            index:'numInscripcion',
            hidden: true
        },
        {
            name:'valesIguales',
            index:'valesIguales',
            hidden: true
        },
        {
            name:'idPozo',
            index:'idPozo',
            hidden:true
        },
        {
            name:'descPozo',
            index:'descPozo',
            width: 5,
            align: 'center'
        },
        {
            name:'idMedioDespacho',
            index:'idMedioDespacho',
            hidden: true
        },
        {
            name:'descMedioDespacho',
            index:'descMedioDespacho',
            width: 5,
            align: 'center'
        },
        {
            name:'placaCisterna',
            index:'placaCisterna',
            width: 4,
            align: 'center'
        },
        {
            name:'numZonaDestino',
            index:'numZonaDestino',
            hidden: true
        },
        {
            name:'descZona',
            index:'descZona',
            width: 5,
            align: 'center'
        },
        {
            name:'numViaDestino',
            index:'numViaDestino',
            hidden: true
        },
        {
            name:'descVia',
            index:'descVia',
            width: 6,
            align: 'center'
        },{
            name:'referenciaDestino',
            index:'referenciaDestino',
            hidden: true
        }, 
        {
            name:'importeTotalVale',
            index:'importeTotalVale',
            width: 3,
            align: 'center'
        },        
        {
            name:'numDiasFechaVencimiento',
            index:'numDiasFechaVencimiento',
            hidden: true
        },        
        {
            name:'btnEliminar',
            index:'btnEliminar', 
            width:3,
            align:'center'
        },
        {
            name:'toValeGuiaRemision',
            index:'toValeGuiaRemision', 
            sorttype: 'String',
            hidden:true
        }
        ],
        pager: "#plistValesDesigualesEV_Mac",
        viewrecords: true,
        hidegrid: false,
        sortname: 'num'            
    });     
    $.addBtnImprimir("#listValesDesigualesEV_Mac");
}

function addValeEV_Mac(){
    var tbVale,cantidadAcumulada=0,cantM3,cantTotal;
    var saldo = Number(Number($("#lblSaldoM3EV_Mac").html()).toFixed(2));
    if(!valch("#chkValesIgualesEV_Mac")){
        cantidadAcumulada=obtenerCantidadAcumuladaVales();        
        tbVale=getDataPostEV_Mac();
        cantM3=Number(Number(tbVale.cantidadM3).toFixed(2));
        cantTotal=Number(Number(cantidadAcumulada+cantM3).toFixed(2));
        if(cantTotal>saldo){
            setMensaje("#mensajeEV_Mac", "CANTIDAD DE METROS CUBICOS NO DEBE SER MAYOR AL SALDO "+Number(saldo-cantidadAcumulada), MSG.FRACASO);
            return;
        }
        tbVale.cantidadTotal=cantTotal;
        tbVale.btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 class='btnTr' onclick='eliminarRegistroValesDesigualesEV_Mac(\u0022"+tbVale.cantidadTotal+"\u0022)' ><img src=\u0027resources/imagenes/delete_icon.png\u0027/></button>";
        $("#listValesDesigualesEV_Mac").addRowData(tbVale.cantTotal, tbVale,"last");
        $("#listValesDesigualesEV_Mac").showCol("btnEliminar").trigger('reloadGrid');            
    
    }else{
        $("#listValesDesigualesEV_Mac").clearGridData().trigger('reloadGrid');
        var cantVales = Number($("#txtCantidadValesEV_Mac").val());
        var listVales = [];
        var vale={};
        for(var i=0;i<cantVales;i++){            
            vale = getDataPostEV_Mac();
            vale.importeTotalVale = Number(Number(vale.cantidadM3) * Number($("#txtImportexM3EV_Mac").val())).toFixed(2);
            listVales.push(vale);
            
        }
        asignarCantidadM3ValesIguales(cantVales, saldo,listVales);        
        $("#listValesDesigualesEV_Mac").setDataJQrid(listVales,tbVale,"last");
        $("#listValesDesigualesEV_Mac").hideCol("btnEliminar").trigger('reloadGrid');
        
    }    
}

function obtenerCantidadAcumuladaVales(){
    return $("#listValesDesigualesEV_Mac").getCol("cantidadM3",false,"sum");
}

function eliminarRegistroValesDesigualesEV_Mac(id){
     jQuery("#listValesDesigualesEV_Mac").delRowData(id); 
    $("#listValesDesigualesEV_Mac").trigger('reloadGrid');
}

function limpiarDatosValeEV_Mac(){
    $("#txtCantidadM3EV_Mac").val("");
    $("#txtImportexM3EV_Mac").val("0");
    $("#txtTotalValeEV_Mac").val("0.00");
    $("#txtIdPozoEV_Mac").val("");
    $("#txtDescPozoEV_Mac").val("");
    $("#txtIdMedioDespachoEV_Mac").val("");
    $("#txtDescMedioDespachoEV_Mac").val("");
    $("#txtIdCisternaEV_Mac").val("");
    $("#txtDescCisternaEV_Mac").val("");
    $("#txtNumZonaDestinoEV_Mac").val("");
    $("#txtTipoZonaDestinoEV_Mac").val("");
    $("#txtDescZonaDestinoEV_Mac").val("");
    $("#txtNumViaDestinoEV_Mac").val("");
    $("#txtTipoViaDestinoEV_Mac").val("");
    $("#txtDescViaDestinoEV_Mac").val("");
    setMensaje("#mensajeEV_Mac","", MSG.INFO);
    $("#txtCantidadM3EV_Mac").focus();
}

function asignarCantidadM3ValesIguales(cantVales,saldo,listVales){
    var cantM3=parseInt((saldo/cantVales));
    var mod=saldo % cantVales;
    if(mod>0){
        for(var i in listVales){
            if(i<mod)listVales[i].cantidadM3=cantM3+1;
            listVales[i].importeTotalVale=Number(listVales[i].cantidadM3 * Number($("#txtImportexM3EV_Mac").val())).toFixed(2);
        }
    }
}

function obtenerListaValesEnviarEV_Mac(){
    var lista = $("#listValesDesigualesEV_Mac").getGridParam('data');
    for(var i in lista){
        delete lista[i].btnEliminar;
        delete lista[i].descMedioDespacho;
        delete lista[i].descZona;
        delete lista[i].descVia;
        delete lista[i].cantidadTotal;
    }
    return lista;
}

function llenarDatosGuiaRemisionEV_Mac(datos){
    var toGuia = datos.toGuiaRemision;
    $("#txtRucTransportistaGuiaRemision").val(toGuia.rucTransportista);
    $("#txtNombresTransportistaGuiaRemision").val(toGuia.denominacionTransportista);
    $("#txtMarcaPlacaTransporte").val(toGuia.marcaPlacaTransporte);
    $("#txtLicenciaTransporte").val(toGuia.licenciaConducirTransporte);
    $("#txtRucGuiaRemision").val(datos.numDocumentoSolicitante);
    $("#lblRucGuiaRemision").html(datos.descTipDocSolicitante); 
    $("#txtPuntoLlegadaGuiaRemision").val(datos.direccion);
}