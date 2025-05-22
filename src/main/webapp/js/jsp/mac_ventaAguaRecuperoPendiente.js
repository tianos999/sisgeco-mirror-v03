/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

var TIPO_DOC_VARP_MAC={
    CODIGO_VENTA:0,
    SOLICITUD:1,
    SUMINISTRO:2
}

function inicializar_mac_ventaAguaRecuperoPendiente(){
    crearComponentesVARP_Mac();
    asignarEventosVARP_Mac();    
    iniciarVARP_Mac();
}

function crearComponentesVARP_Mac(){
    $("#btnBuscarVARP_Mac").button();
    estilizaBoton("#btnBuscarVARP_Mac", BTN.BUSCAR);
    $("#btnEjecutarVARP_Mac").button();
    estilizaBoton("#btnEjecutarVARP_Mac", BTN.GENERAR);
    $("#btnNuevoVARP_Mac").button();
    estilizaBoton("#btnNuevoVARP_Mac",BTN.NUEVO);
    $("#btnCerrarVARP_Mac").button();
    estilizaBoton("#btnCerrarVARP_Mac", BTN.CANCELAR);
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaRecuperoVARP_Mac" ,null,
        function(){            
            var codigoVenta  = $.trim($('#lblCodigoVentaVARP_Mac').html());
            ejecutarRecuperoVARP_Mac(codigoVenta);
        }, 
        null, "&#191; DESEA REALIZAR EL RECUPERO ?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaNuevoVARP_Mac" ,null,
        function(){
            cargaDinamicoComercial($("#txtHFlujoVARP_Mac").val(), 'recargar', '#divPadreVARP_Mac');
        }, 
        null, "&#191; DESEA RECARGAR PARA REALIZAR UN NUEVO RECUPERO ?");    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaSalirVARP_Mac" ,null,
        function(){
            cerrarPestania();
        }, 
        null, "&#191; DESEA SALIR DEL RECUPERO DE VENTA DE AGUA ?");
    
}

function iniciarVARP_Mac(){
    $("#divTablaRecuperosVARP_Mac").hide();
    $("#divDatosRecuperoVARP_Mac").show();
    adcoui("#btnEjecutarVARP_Mac", false);
    crearTablaVARP_Mac("#tablaRecuperosVARP_Mac","#ptablaRecuperosVARP_Mac");
    $("#rdoCodigoVARP_Mac").click();
}

function asignarEventosVARP_Mac(){
    $("#btnNuevoVARP_Mac").click(function(){
        $("#dialog-ConfirmaNuevoVARP_Mac").dialog('open');
    });
    $("#btnCerrarVARP_Mac").click(function(){
        $("#dialog-ConfirmaSalirVARP_Mac").dialog('open');
    });
    
    $("#rdoCodigoVARP_Mac").click(function(){        
        $("#txtNumDocumentoVARP_Mac").unbind('keypress');
        $("#txtNumDocumentoVARP_Mac").focus();
        $("#txtNumDocumentoVARP_Mac").attr("placeholder","");
        saltoSiguiente("#txtNumDocumentoVARP_Mac", "#btnBuscarVARP_Mac", 'num');
    });    
    $("#rdoSolicitudVARP_Mac").click(function(){
        $("#txtNumDocumentoVARP_Mac").unbind('keypress');
        buscaEscogeDocumento({
            input:"#txtNumDocumentoVARP_Mac",
            btn:"#btnBuscarVARP_Mac",
            tipo:TIPO_DOC_BED.SOLICITUD
        });
        $("#txtNumDocumentoVARP_Mac").attr("placeholder","B\xdaSQ. AVANZ. F3");
        $("#txtNumDocumentoVARP_Mac").focus();
        saltoSiguiente("#txtNumDocumentoVARP_Mac", "#btnBuscarVARP_Mac", 'num');
    });    
    $("#rdoSuministroVARP_Mac").click(function(){
        if($("#rdoSuministroVARP_Mac").is(":checked")){
            $("#txtNumDocumentoVARP_Mac").unbind('keypress');
            buscaEscogeSuministro({
                input:"#txtNumDocumentoVARP_Mac",
                btn:"#btnBuscarVARP_Mac"
            });                
            $("#txtNumDocumentoVARP_Mac").attr("placeholder","B\xdaSQ. AVANZ. F3");
            $("#txtNumDocumentoVARP_Mac").focus();
            saltoSiguiente("#txtNumDocumentoVARP_Mac", "#btnBuscarVARP_Mac", 'num');
        }
    });   
    $("#btnEjecutarVARP_Mac").click(function(){
        var codigoVenta  = $.trim($('#lblCodigoVentaVARP_Mac').html());
        if(!isNumeric($.trim(codigoVenta))){            
            setMensaje("#mensajeVARP_Mac","DEBE BUSCAR UN CODIGO DE VENTA",3 );            
            return;
        }        
        $("#dialog-ConfirmaRecuperoVARP_Mac").dialog('open');
    });   
    
    $("#btnBuscarVARP_Mac").click(function(){
        var numDoc  = $.trim($('#txtNumDocumentoVARP_Mac').val());
        limpiarDatosVARP_Mac();
        $("#tablaRecuperosVARP_Mac").clearGridData();
        $("#tablaRecuperosVARP_Mac").trigger('reloadGrid');
        $("#divTablaRecuperosVARP_Mac").hide();
        $("#divDatosRecuperoVARP_Mac").show();
        adcoui("#btnEjecutarVARP_Mac", false);
        if(!isNumeric($.trim(numDoc))){
            $("#txtNumDocumentoVARP_Mac").val("");
            setMensaje("#mensajeVARP_Mac","INGRESAR UN N&Uacute;MERO DE DOCUMENTO",3 );
            $("#txtNumDocumentoVARP_Mac").focus();
            return;
        }
        var tipoDoc = getTipoDocVARP_Mac();
        buscarVentaPendienteRecuperoVARP_Mac(numDoc, tipoDoc);        
    });    
}

function ejecutarRecuperoVARP_Mac(codigoVenta){
    
    var url ="ejecutarRecupero.htm";
    var dataToSend = {
        codigoVenta : codigoVenta
    }    
    var exito = false;
    ajaxGeneral(url,dataToSend,
        function(){
            adcoui("#btnEjecutarVARP_Mac", false);
            setMensaje("#mensajeVARP_Mac", "REGISTRANDO PETICION DE RECUPERO ...", 1);
        }, function(datar){
            ejecutarSuccessDefault(datar, 
                function(mensaje, data){                    
                    exito = true;
                    $("#mensajeVARP_Mac").html(mensaje);
                }, 
                function(mensaje){
                    $("#mensajeVARP_Mac").html(mensaje);
                },
                function(mensaje){
                    $("#mensajeVARP_Mac").html(mensaje);
                }
                );            
        }, function(a,b,errorThrow){
            $("#mensajeVARP_Mac").html(errorThrow);
        }, function(){
            adcoui("#btnEjecutarVARP_Mac", !exito);
        //            $("#btnNuevoVARP_Mac").focus();
        });
}

function buscarVentaPendienteRecuperoVARP_Mac(numDoc, tipoDoc){
    var url ="buscarDataCompraVentaAguaRecupero.htm";
    var dataToSend = {
        numDoc : numDoc,
        tipoDoc: tipoDoc
    }
    
    ajaxGeneral(url,dataToSend,
        function(){
            adcoui("#btnBuscarVARP_Mac", false); 
            adcoui("#btnEjecutarVARP_Mac", false);
            setMensaje("#mensajeVARP_Mac", "CARGANDO VENTAS ...", 1);
        }, function(datar){
            ejecutarSuccessDefault(datar, 
                function(mensaje, data){
                    var dataJson = JSON.parse(data);
                    if(dataJson.length>1){       
                        $("#divDatosRecuperoVARP_Mac").hide();
                        $("#divTablaRecuperosVARP_Mac").show();             
                        for(var i in dataJson){
                            var codigoVenta = dataJson[i].codigoVenta;
                            dataJson[i].atender="<button id=\u0027btnAtenderVARP_Mac_"+codigoVenta+"\u0027 type=\u0027button\u0027 class=\u0027btnatend\u0027 onclick=\u0027atenderVARP_Mac("+codigoVenta+");\u0027 ><img src=\u0027imagenes/page-next.png\u0027/></button>";
                        }
                        $("#tablaRecuperosVARP_Mac").setDataJQrid(dataJson);                        
                        $("#tablaRecuperosVARP_Mac").jqGrid('setCaption', 'Recuperos Pendientes del suministro '+numDoc);
                    }else{
                        $("#divTablaRecuperosVARP_Mac").hide();
                        $("#divDatosRecuperoVARP_Mac").show();
                        llenarDatosVARP_Mac(dataJson[0]);
                        adcoui("#btnEjecutarVARP_Mac", true);
                    }
                    $("#mensajeVARP_Mac").html(mensaje);
                }, 
                function(mensaje){
                    $("#mensajeVARP_Mac").html(mensaje);
                },
                function(mensaje){
                    $("#mensajeVARP_Mac").html(mensaje);
                }
                );            
        }, function(a,b,errorThrow){
            $("#mensajeVARP_Mac").html(errorThrow);
        }, function(){
            adcoui("#btnBuscarVARP_Mac", true);
            $("#txtNumDocumentoVARP_Mac").focus();
        });
}

function atenderVARP_Mac(codigoVenta){
    limpiarDatosVARP_Mac();
    $("#tablaRecuperosVARP_Mac").setDataJQrid([]); 
    buscarVentaPendienteRecuperoVARP_Mac(codigoVenta, TIPO_DOC_VARP_MAC.CODIGO_VENTA);
    
}

function limpiarDatosVARP_Mac(){
    $("#divDatosRecuperoVARP_Mac label").html("");
}

function llenarDatosVARP_Mac(recupero){
    $("#lblCodigoVentaVARP_Mac").html(recupero.codigoVenta);
    $("#lblNumSolicitudVARP_Mac").html(recupero.numSolicitud);
    $("#lblFechaSolicitudVARP_Mac").html(recupero.fechaSolicitud);
    $("#lblNumInscripcionVARP_Mac").html(recupero.numInscripcion);
    $("#lblCategoriaVARP_Mac").html(recupero.categoriaT.descripcion);
    $("#lblConceptoVentaVARP_Mac").html(recupero.conceptoT.id+"-"+recupero.conceptoT.descripcion);
    $("#lblMotivoVARP_Mac").html(recupero.motivoT.id+"-"+recupero.motivoT.descripcion);
    $("#lblTipoPagoVARP_Mac").html(recupero.pagoT.id+"-"+recupero.pagoT.descripcion);
    $("#lblCantidadVARP_Mac").html(recupero.cantidad);
    $("#lblPrecioVARP_Mac").html(Number(recupero.precioM3).toFixed(2));
    $("#lblMontoVARP_Mac").html(Number(recupero.monto).toFixed(2));
    $("#lblClienteVARP_Mac").html(recupero.docCliente+"-"+recupero.nombreCliente);
    $("#lblDecisionVARP_Mac").html(recupero.decision);
}

function getTipoDocVARP_Mac(){
    if(valch("#rdoCodigoVARP_Mac")===true){
        return TIPO_DOC_VARP_MAC.CODIGO_VENTA;
    }else if(valch("#rdoSolicitudVARP_Mac")===true){
        return TIPO_DOC_VARP_MAC.SOLICITUD;
    }else if(valch("#rdoSuministroVARP_Mac")===true){
        return TIPO_DOC_VARP_MAC.SUMINISTRO;
    }else {
        throw "ELEGIR TIPO DE DOCUMENTO";
    }
}

function crearTablaVARP_Mac(tabla, pie){    
    var c = ['Codigo Venta', 'Solicitud','Num Suministro','Cantidad(m<sup>3</sup>)','Precio', 'Atender'];
    var cm =[ {
        name:'codigoVenta',
        index:'codigoVenta',
        sorttype:"int",
        width:2,
        align:'center'
    },{
        name:'numSolicitud',
        index:'numSolicitud',
        sorttype:"int",
        width:2,
        align:'center'
    },{
        name:'numInscripcion',
        index:'numInscripcion',
        sorttype:"int",
        width:2,
        align:'center'
    },{
        name:'cantidad',
        index:'cantidad',
        sorttype:"int",
        width:2,
        align:'center'
    },{
        name:'precioM3',
        index:'precioM3',
        width:2,
        align:'center'
    },{
        name:'atender',
        index:'atender',
        width:1,
        align:'center'
    }];
    jQuery(tabla).jqGrid({
        colNames:c, 
        colModel:cm, 
        width:700,
        caption: 'Recuperos pendientes',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 15, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        sortname:'codigoVenta',
        sortorder:'desc',
        pager: pie
    });
    $(tabla).trigger('reloadGrid');
}