/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var tablaReFacSa_Mac = "#listReFacSa_Mac";
var editarTablaReFacSa_Mac = false;
var recibosNotaSA_Mac = [];

function inicializaSA_Mac(periodo){
    creaComponentesSA_Mac();
    asignaEventosSA_Mac(periodo);
    editarTablaReFacSa_Mac = true;
    recibosNotaSA_Mac = [];
//    buscaEscogeDocumento({
//        input:"#txtNroResolucionSUNASSSA_Mac",
//        btn:"#btnBuscarSA_Mac",
//        tipo:TIPO_DOC_BED.APELACION
//    });
    
}
function creaComponentesSA_Mac(){
    $("#btnBuscarSA_Mac").button();    
    $("#btnGuardarSA_Mac").button();
    estilizaBoton("#btnBuscarSA_Mac", BTN.BUSCAR);
    estilizaBoton("#btnGuardarSA_Mac", BTN.GUARDAR);
    crearTablaSa_Mac();   
    crearTablaNotaSA_Mac();
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarSA_Mac", null,function(){
        guardarSolicitudAplicacionSA_Mac();     
        
    },null,"&#191; DESEA REGISTRAR LAS SOLICITUD DE APLICACI&Oacute;N?");
    
    limitarCajaTexto("#txtContenidoSA_Mac", 1000);
    
    crearDialogMensajeConfirmacion("#dialog-detalleReciboSA_Mac", function(){
        var idCorrRecFac = $("#txtHIdCorrRecFacSA_Mac").val();
        var codigo = $("#txtHCodigoFacSA_Mac").val();
        setMensaje("#mensajeReciboSA_Mac", "BUSCANDO RECIBO "+codigo, 1);
        var flag = false;
        $.each(recibosNotaSA_Mac, function(){
            if(this.idCorrRecFac ==idCorrRecFac){
                var conceptosTemp = [];
                for(var j in this.dataConceptos){
                    conceptosTemp.push(this.dataConceptos[j]);
                }
                llenarTablaConceptosSA_Mac(conceptosTemp);
                setMensaje("#mensajeReciboSA_Mac", "RECIBO "+this.recibo+" ENCONTRADO", MSG.INFO2);
                flag = true;
                return;
            }
        });
        if(flag===false){
            obtenerReciboSA_Mac(idCorrRecFac, codigo);
        }
    },function(){
        var dataConceptos = $("#listDetalleSA_Mac").getGridParam('data');
        var conceptos = [];
        
        $.each(dataConceptos, function(){
            if(this.numServicio != P_TOT && this.numServicio != P_DIF){
                conceptos.push(this);
            }
        });
        var tieneContenidoMixto = contenidoMixtoParaNota(conceptos);
        if(tieneContenidoMixto){
            setMensaje("#mensajeReciboSA_Mac", "LA NOTA NO PUEDE SER MIXTA. DEBE SER DE CR\xC9DITO O D\xC9BITO.", MSG.FRACASO);
            return;
        }else{
            setMensaje("#msjSA_Mac", "", MSG.INFO2);
        }
        var recibo = {
            idCorrRecFac : $("#txtHIdCorrRecFacSA_Mac").val(),
            recibo : $("#txtHCodigoFacSA_Mac").val(),
            dataConceptos:conceptos,
            estado : $("#txtHResultadoNotaSA_Mac").val(),
            total : $("#listDetalleSA_Mac").getCell(P_TOT, 'nuevoMonto'),
            totalNota : $("#listDetalleSA_Mac").getCell(P_DIF, 'nuevoMonto')
        };
        var flag = false;            
            rec:
            for(var i in recibosNotaSA_Mac){
                if(recibosNotaSA_Mac[i].idCorrRecFac==recibo.idCorrRecFac){
                    conc:
                    for(var j in recibosNotaSA_Mac[i].dataConceptos){
                        for(var k in recibo.dataConceptos){
                            if(recibosNotaSA_Mac[i].dataConceptos[j].idCorrRecFac == recibo.dataConceptos[k].idCorrRecFac){
                                recibosNotaSA_Mac[i].dataConceptos[j].nuevoMonto = recibo.dataConceptos[k].nuevoMonto;
                                continue conc;
                            }
                        }
                    }
                recibosNotaSA_Mac[i].estado = recibo.estado;
                flag = true;
                break rec;
                }
            }
       
        if(flag===false){
            recibosNotaSA_Mac.push(recibo);
        }
        $(tablaReFacSa_Mac).setCell(recibo.idCorrRecFac, 'nuevoMonto', recibo.total);
        $(tablaReFacSa_Mac).setCell(recibo.idCorrRecFac, 'montoNota', recibo.totalNota);
        var nuevoMonto = $.trim(recibo.total);   
        var montoFacturado = $(tablaReFacSa_Mac).getCell(recibo.idCorrRecFac, 'montoTotal');   
        if(Number(nuevoMonto) >= Number(montoFacturado))
            setMensaje("#msjSA_Mac", "NO SE REBAJ\xd3 EL MONTO A PAGAR DEL RECIBO.", 3);            
        else setMensaje("#msjSA_Mac", "", 0);        
        $("#dialog-detalleReciboSA_Mac").dialog('close');
    },function(){
        $("#dialog-detalleReciboSA_Mac").dialog('close');
    },"", 730,400, null, null, false, "IMPORTES DEL RECIBO");
    
}
function asignaEventosSA_Mac(periodo){
    $("#txtNroResolucionSUNASSSA_Mac").focus();
    saltoSiguiente("#txtNroResolucionSUNASSSA_Mac", "#txtIdAnioSA_Mac");
    saltoSiguiente("#txtIdAnioSA_Mac", "#btnBuscarSA_Mac");
        
    saltoSiguiente("#txtContenidoSA_Mac", "#chkEstablecerPromedioSA_Mac");   
    saltoSiguiente("#txtMetrosCubicosSA_MAc", "#txtPeridosFactuacionSA_MAc");
    saltoSiguiente("#txtPeridosFactuacionSA_MAc", "#btnGuardarSA_Mac");
    //    saltoSiguiente("#txtContenidoSA_Mac", "#btnGuardarSA_Mac");
    $(".textSA_Mac").attr("disabled", true);
    $("#btnBuscarSA_Mac").click(function(){
        adcoui("#btnGuardarSA_Mac", true); 
        var camposFaltantesSA_Mac =[];
        camposFaltantesSA_Mac.push({
                id:"#txtNroResolucionSUNASSSA_Mac",
                descripcion:"N&deg;_DE_RESOLUCI&Oacute;N"
            },

            {
                id:"#txtIdAnioSA_Mac",
                descripcion:"A&Ntilde;O"
            });
        var mensaje = evaluarCamposVacios(camposFaltantesSA_Mac);
        if($.trim(mensaje).length!==0){
            setMensaje("#msjSA_Mac", "CAMPOS FALTANTES: "+mensaje, 3);
            $("#btnBuscarSA_Mac").blur();       
            return;
        }
        buscarApelacionSA_Mac();
    });  
    
    $("#btnGuardarSA_Mac").click(function(){
        var data= [
        {
            id: "#txtContenidoSA_Mac",
            descripcion: "CONTENIDO"
        }
        ];
        if($("#chkEstablecerPromedioSA_Mac").is(":checked")){
            data.push(
            {
                id: "#txtMetrosCubicosSA_MAc",
                descripcion: "METROS_C&Uacute;BICOS"
            } ,
{
                id: "#txtPeridosFactuacionSA_MAc",
                descripcion: "PERIODOS_DE_FACTURACI&Oacute;N"
            }            
            );
        }
        var mensaje = evaluarCamposVacios(data);
        if($.trim(mensaje).length!==0){  
            $("#msjSA_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");     
            return;
        }else{
            var tieneSeleccionados = tieneElementosSeleccSA_Mac();
            
            if(tieneSeleccionados === false && $("#hddIdTipoReclamoProblemaSA_Mac").val() !== ID_TIPO_RECLAMO_PROBLEMA.CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR){
                setMensaje("#msjSA_Mac", "DEBE SELECCIONAR AL MENOS UN RECIBO DE LA TABLA", 3); 
                return;
            }
            //Con nueva tabla
            var numRecibosSeleccionadoNoTienenModoSeleccionado = numRecibosSeleccionadoNoTienenModoSeleccionadoSA_Mac();
            if (numRecibosSeleccionadoNoTienenModoSeleccionado != 0) {
                setMensaje("#msjSA_Mac", "EXISTE " + numRecibosSeleccionadoNoTienenModoSeleccionado + " RECIBO(S) A REFACTURAR QUE NO SE LE HA SELECCIONADO EL MODO.", 3);
                return;
            }
            var numRecibosSeleccionadoModoVolumenVacio = numRecibosSeleccionadoModoVolumenVacioSA_Mac();
            if (numRecibosSeleccionadoModoVolumenVacio != 0) {
                setMensaje("#msjSA_Mac", "EXISTE " + numRecibosSeleccionadoModoVolumenVacio + " RECIBO(S) A REFACTURAR CON MODO \"VOLUMEN\" QUE NO SE HA INGRESADO VOLUMEN NUEVO.", 3);
                return;
            }
            var numRecibosSeleccionadoModoImportesVacio = numRecibosSeleccionadoModoImportesVacioSA_Mac();
            if (numRecibosSeleccionadoModoImportesVacio != 0) {
                setMensaje("#msjSA_Mac", "EXISTE " + numRecibosSeleccionadoModoImportesVacio + " RECIBO(S) A REFACTURAR CON MODO \"IMPORTE\" SIN NUEVO MONTO. CLICK EN BOTON IMPORTES PARA REFACTURAR.", 3);
                return;
            }
            var numRecibosSeleccionadoModoVolumenDecimal = numRecibosSeleccionadoModoVolumenDecimalSA_Mac();
            if (numRecibosSeleccionadoModoVolumenDecimal != 0) {
                setMensaje("#msjSA_Mac", "EXISTE " + numRecibosSeleccionadoModoVolumenDecimal + " RECIBO(S) A REFACTURAR CON MODO \"VOLUMEN\" CUYO NUEVO VOLUMEN ES DECIMAL.", 3);
                return;
            }
            var numRecibosSeleccionadoModoVolumenMayorAVolumenFacturado = numRecibosSeleccionadoModoVolumenMayorAVolumenFacturadoSA_Mac();
            if (numRecibosSeleccionadoModoVolumenMayorAVolumenFacturado != 0) {
                setMensaje("#msjSA_Mac", "EXISTE " + numRecibosSeleccionadoModoVolumenMayorAVolumenFacturado + " RECIBO(S) A REFACTURAR CON MODO \"VOLUMEN\" CUYO NUEVO VOLUMEN ES MENOR O IGUAL AL VOLUMEN FACTURADO.", 3);
                return;
            }
            var numRecibosSeleccionadoModoImportesMontoNuevoMayorIgualMontoFacturado = numRecibosSeleccionadoModoImportesMontoNuevoMayorIgualMontoFacturadoSA_Mac();
            if (numRecibosSeleccionadoModoImportesMontoNuevoMayorIgualMontoFacturado != 0) {
                setMensaje("#msjSA_Mac", "EXISTE " + numRecibosSeleccionadoModoImportesMontoNuevoMayorIgualMontoFacturado + " RECIBO(S) A REFACTURAR CON MODO \"IMPORTES\" CUYO NUEVO MONTO ES MAYOR O IGUAL AL MONTO FACTURADO.", 3);
                return;
            }
            /*
            var debeAsignarNuevoMontoVolumen = tieneVolumenNuevoMontoSeleccSA_Mac();
            if(debeAsignarNuevoMontoVolumen){
                setMensaje("#msjSA_Mac", "HA SELECCIONADO REFACTURAR UN RECIBO; DEBE ASIGNAR NUEVO MONTO O VOLUMEN", 3);
                return;
            }*/
            $("#dialog-ConfirmaGuardarSA_Mac").dialog("open");        
        }
        
    });
    $("#chkEstablecerPromedioSA_Mac").click(function(){
        if($("#chkEstablecerPromedioSA_Mac").is(":checked")){
            $(".txtEstablecePromSa_MAc").attr("disabled", false);            
            $("#txtMetrosCubicosSA_MAc").focus();
        }else{
            $(".txtEstablecePromSa_MAc").attr("disabled", true);
            $(".txtEstablecePromSa_MAc").val("");
        }
    });
    //cargaDataAutoComp(periodo.listaAnio,"#txtIdAnioSA_Mac" ,"#txtDescAnioRCF_Fac","#btnGenerarREP",null, null, "20001");
    crearPeriodo("#hddIdMesSA_Mac","#hddDescMesSA_Mac","#txtIdAnioSA_Mac", "#hddDescAnioSA_Mac",periodo, null, true); 
}
function buscarApelacionSA_Mac(){
   
    var url = "buscarDatosRecursoApelacionParaSolicitudAplicacionDesdeResolucionSUNASS.htm";
    var numResolucionSunass = $("#txtNroResolucionSUNASSSA_Mac").val();
    var anio = $("#txtIdAnioSA_Mac").val();
    ajaxGeneral(url, {
        numResolucionSunass:numResolucionSunass,
        anio: anio
    }, function(){        
        adcoui("#btnBuscarSA_Mac", false);
        setMensaje("#msjSA_Mac", "BUSCANDO RECURSO DE APELACI&Oacute;N...", 1);        
        limpiarComponentesSA_Mac();
        $("#btnBuscarSA_Mac").blur();
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            var dataJSON = JSON.parse(data);
            completaDatosSA_Mac(dataJSON);
            $("#hddNroApelacionSA_Mac").val($("#txtNroResolucionSUNASSSA_Mac").val());
            $("#hddanioResolucionSunassApelacionSA_Mac").val($("#txtIdAnioSA_Mac").val());
            $("#btnGuardarSA_Mac").button("option","disabled",false);
            setMensaje("#msjSA_Mac", mensaje, 2);           
            $(".textSA_Mac").attr("disabled", false);
            $("#txtContenidoSA_Mac").focus();
            $("#hidFechaHoraInicioAtencionSA_Mac").val(dataJSON.fechaHoraInicioAtencion);
        }, function(mensaje){
            setMensaje("#msjSA_Mac", mensaje, 3);
        }, function(mensaje){
            setMensaje("#msjSA_Mac", mensaje, 4);
        });         
    }, function(a,b,errorThrow){
        setMensaje("#msjSA_Mac", errorThrow, 4);
    }, function(){
        adcoui("#btnBuscarSA_Mac", true);

    });  
}
/*
function dataSAmac(){
    var recibosSelecc = [];    
    var listaRecibosFactu = $("#listReFacSa_Mac").getGridParam('data');
    for(var i in listaRecibosFactu){
        if(listaRecibosFactu[i].sel == "SI"){
            var miObjetoRecibo = {};
            miObjetoRecibo.id=listaRecibosFactu[i].id;
            miObjetoRecibo.nuevoMonto=$.trim(listaRecibosFactu[i].nuevoMonto);
            miObjetoRecibo.nuevoVolumen=$("#txtNVSA_Mac"+miObjetoRecibo.id).val();
            miObjetoRecibo.anioFacturacion=$.trim(listaRecibosFactu[i].anioFacturacion);
            miObjetoRecibo.mesFacturacion=$.trim(listaRecibosFactu[i].mesFacturacion);
            miObjetoRecibo.tipoDocumentoPago=$.trim(listaRecibosFactu[i].tipoDocumentoPago);
            miObjetoRecibo.corrRecibo=$.trim(listaRecibosFactu[i].corrRecibo);
            //Ahora se envian mas
            miObjetoRecibo.modo = $("#cmbSelModoSA_Mac"+miObjetoRecibo.id).val();
            miObjetoRecibo.montoNota = $.trim(listaRecibosFactu[i].montoNota);
            if( miObjetoRecibo.modo == "2" )miObjetoRecibo.servconcs = JSON.stringify(getDataDetalleReciboSA_Mac(miObjetoRecibo.id));            
            miObjetoRecibo.tipoNotaGenerada=getTipoNotaGeneradaSA_Mac(listaRecibosFactu[i]);
            recibosSelecc.push(miObjetoRecibo);
        }
    }
    return recibosSelecc;
}
*/
function guardarSolicitudAplicacionSA_Mac(){
    var varMetroCubico =  $.trim($("#txtMetrosCubicosSA_MAc").val()).length != 0 ? $("#txtMetrosCubicosSA_MAc").val():0;
    var varPeriodosFacturacion =  $.trim($("#txtPeridosFactuacionSA_MAc").val()).length != 0 ? $("#txtPeridosFactuacionSA_MAc").val():0;
    var recibosSelecc = [];    
    var listaRecibosFactu = $("#listReFacSa_Mac").getGridParam('data');
    for(var i in listaRecibosFactu)console.log(listaRecibosFactu[i]);
    for(var i in listaRecibosFactu){
        if(listaRecibosFactu[i].sel == "SI"){
            var miObjetoRecibo = {};
            miObjetoRecibo.id=listaRecibosFactu[i].id;
            miObjetoRecibo.nuevoMonto=$.trim(listaRecibosFactu[i].nuevoMonto);
            miObjetoRecibo.nuevoVolumen=$("#txtNVSA_Mac"+miObjetoRecibo.id).val();
            miObjetoRecibo.anioFacturacion=$.trim(listaRecibosFactu[i].anioFacturacion);
            miObjetoRecibo.mesFacturacion=$.trim(listaRecibosFactu[i].mesFacturacion);
            miObjetoRecibo.tipoDocumentoPago=$.trim(listaRecibosFactu[i].tipoDocumentoPago);
            miObjetoRecibo.corrRecibo=$.trim(listaRecibosFactu[i].corrRecibo);
            //Ahora se envian mas
            miObjetoRecibo.modo = $("#cmbSelModoSA_Mac"+miObjetoRecibo.id).val();
            miObjetoRecibo.montoNota = $.trim(listaRecibosFactu[i].montoNota);
            if( miObjetoRecibo.modo == "2" )miObjetoRecibo.servconcs = JSON.stringify(getDataDetalleReciboSA_Mac(miObjetoRecibo.id));            
            miObjetoRecibo.tipoNotaGenerada=getTipoNotaGeneradaSA_Mac(listaRecibosFactu[i]);
            recibosSelecc.push(miObjetoRecibo);
        }
    }
    var data={
        numResolucionSunass : $("#hddNroApelacionSA_Mac").val(),
        anioResolucionSunass : $("#hddanioResolucionSunassApelacionSA_Mac").val(),
        metrosCubicos : varMetroCubico,
        periodosFacturacion : varPeriodosFacturacion,
        establecePromedio : $("#chkEstablecerPromedioSA_Mac").is(":checked"),
        contenido : $("#txtContenidoSA_Mac").val().toUpperCase(),
        listaRecibos: JSON.stringify(recibosSelecc),
        fechaHoraInicioAtencion: $("#hidFechaHoraInicioAtencionSA_Mac").val()
    };
    ajaxGeneral("guardarSolicitudAplicacion.htm", data, function(){        
        adcoui("#btnBuscarSA_Mac", false);
        adcoui("#btnGuardarSA_Mac", false);
        setMensaje("#msjSA_Mac", "GUARDANDO SOLICITUD DE APLICACI&Oacute;N...", 1);          
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){ 
            setMensaje("#msjSA_Mac", mensaje, 2);  
        }, function(mensaje){
            setMensaje("#msjSA_Mac", mensaje, 3);
            adcoui("#btnGuardarSA_Mac", true);
        }, function(mensaje){
            setMensaje("#msjSA_Mac", mensaje, 4);
            adcoui("#btnGuardarSA_Mac", true);
        });         
    }, function(a,b,errorThrow){
        setMensaje("#msjSA_Mac", errorThrow, 4);
    }, function(){
        adcoui("#btnBuscarSA_Mac", true);
    });  
}
function completaDatosSA_Mac(data){
    $("#lblNumReclamoSA_Mac").html(data.numReclamo);
    $("#lblNumInscripcionSA_Mac").html(data.numInscripcion);
    $("#lblNumApelacionSA_Mac").html(data.numApelacion);
    $("#lblEstadoReclamoSA_Mac").html(data.descEstadoReclamo);
    $("#lblResImpugSA_Mac").html(data.numResolucionInpugnacion);
    $("#lblFechaNotificaSA_Mac").html(data.fechaNotifica);
    $("#lblSolicitanteSA_Mac").html(data.numDocSolicitante+" - "+data.nombreSolicitante);
    $("#lblFechaMaxNotificaSA_Mac").html(data.fechaMaxNotificaResol);
    $("#lblTipoProblemaSA_Mac").html(data.idTipoReclamoProblema+" - "+data.descTipoReclamoProblema);   
    $("#hddIdTipoReclamoProblemaSA_Mac").val(data.idTipoReclamoProblema);   
    
    var arrayRecibos = new Array();
    var listaRecibos = data.listaReciboDeReclamo
    for(var i in listaRecibos){
        var objectRecibos = new Object();
        objectRecibos.id = listaRecibos[i].idCorrRecFac;
        objectRecibos.tipoDocumentoPago = listaRecibos[i].tipoDocumentoPago;
        objectRecibos.corrRecibo = listaRecibos[i].idCorrRecFac;
        objectRecibos.codigoRecibo = listaRecibos[i].codigoRecibo;        
        objectRecibos.descEstadoReciboT = listaRecibos[i].descEstadoReciboT;        
        objectRecibos.periodoFact = listaRecibos[i].mesFacturacion+" - "+listaRecibos[i].anioFacturacion;     
        objectRecibos.anioFacturacion = listaRecibos[i].anioFacturacion;
        objectRecibos.mesFacturacion = listaRecibos[i].mesFacturacion;
        objectRecibos.montoTotal = Number(listaRecibos[i].montoTotal).toFixed(2);
        objectRecibos.volumenRefacturado = listaRecibos[i].volumenRefacturado;
        objectRecibos.sel = "NO";
        objectRecibos.selModo = "<select id=\"cmbSelModoSA_Mac"+listaRecibos[i].idCorrRecFac+"\" onclick=\"adVISA_Mac("+listaRecibos[i].idCorrRecFac+",this.value)\" disabled=\"disabled\"><option value=\"0\">Selecc.</option><option value=\"1\">Volumen</option><option value=\"2\">Importes</option></select>";
        objectRecibos.nuevoMonto = "";
        objectRecibos.importes = "<button id=\"btnImportesSA_Mac"+listaRecibos[i].idCorrRecFac+"\" disabled type=\"button\" onclick=\"abrirDialogReciboSA_Mac('"+listaRecibos[i].idCorrRecFac+"','"+listaRecibos[i].idCorrRecFac+"');\" class=\"btnTr\">Importes</button>";
        objectRecibos.nuevoVolumen = "<input id=\"txtNVSA_Mac"+listaRecibos[i].idCorrRecFac+"\" value=\"\" name=\"txtNVSA_Mac"+listaRecibos[i].idCorrRecFac+"\" disabled onclick=\"return entrarTxtNVSA_Mac("+listaRecibos[i].idCorrRecFac+");\" class=\"tdDer\" size=\"6\" maxlength=\"6\" type=\"text\" onkeydown=\"return permiteOnkeyDown(event, \'num\') && enterTxtNVSA_Mac("+listaRecibos[i].idCorrRecFac+",event)\" onblur=\"return salirTxtNVSA_Mac("+listaRecibos[i].idCorrRecFac+");\" />";
        objectRecibos.estadoOriginal = (listaRecibos[i].descEstadoOriginalReciboT.split(" "))[0];
        objectRecibos.volumenFacturado = (listaRecibos[i].volumenFacturado);
        arrayRecibos.push(objectRecibos);
    }
    $(tablaReFacSa_Mac).setDataJQrid(arrayRecibos);    
}
function crearTablaSa_Mac(){
    var data = [];
    var lastSel;
    var boo=false;
    var c = ['id','TipoDocumento','Recibo','Periodo','Estado','Est. Original.','Fecha Canc.','Fecha Venc.','Vol.Fact.','Mon.Fac.','&iquest;Refacturar?','Modo', 'Vol. Nue','Importes','Mon.Nue.','Mon.Nota'];
    //var c = ['id','Recibo','Periodo','Est. Original.','Fecha Canc.','Fecha Venc.','Vol.Fact.','Mont.Fact.','&iquest;Refacturar?','Modo','Vol.Nuev.','Importes','Mont.Nuev.','Mont.Nota'];
    var cm = [
    {
        name:'id',
        index:'id', 
        width:80, 
        align:'center', 
        sortable:false,
        hidden:true,
        key:true
    },{
        name:'tipoDocumentoPago',
        index:'tipoDocumentoPago', 
        width:80, 
        align:'center', 
        sortable:false,
        hidden:true
    }
    ,{
        name:'codigoRecibo',
        index:'codigoRecibo', 
        width:100, 
        align:'center', 
        sortable:false
    },
    {
        name:'periodoFact',
        index:'periodoFact',
        width:50, 
        align:'center', 
        sortable:false
    },
    {
        name:'descEstadoReciboT', 
        index:'descEstadoReciboT',
        width:70,
        align:'center', 
        sortable:false
    },    
    {
        name:'estadoOriginal', 
        index:'estadoOriginal',
        width:70,
        align:'center', 
        sortable:false,
        hidden:true
    },
    {
        name:'fechaCancelacion',
        index:'fechaCancelacion', 
        width:70, 
        align:'center', 
        sortable:false,
        hidden:true
    },
    {
        name:'fechaVencimiento', 
        index:'fechaVencimiento', 
        width:70, 
        align:'center' , 
        sortable:false, 
        hidden: true
    },
    {
        name:'volumenFacturado',
        index:'volumenFacturado', 
        width:40,        
        align:'right', 
        sortable:false
    },
    {
        name:'montoTotal',
        index:'montoTotal', 
        width:60,        
        align:'right', 
        sortable:false
    },{
        name:'sel',
        index:'sel', 
        width:65,
        align:'center', 
        editable:true, 
        sortable:false,
        edittype:"checkbox", 
        editoptions: {
            value:"SI:NO",
            dataEvents:[{
                type:'click',
                fn:function(e,d) {
                            asignarModoRefacturaSA_Mac(lastSel);
                            $(tablaReFacSa_Mac).jqGrid("addRowData", 0, {
                                'id': '0',
                                'tipoDocumentoPago': '',
                                'codigoRecibo': '',
                                'periodoFact': '',
                                'descEstadoReciboT': '',
                                'estadoOriginal': '',
                                'fechaCancelacion': '',
                                'fechaVencimiento': '',
                                'volumenFacturado': '',
                                'montoTotal': '',
                                'sel': 'NO',
                                'selModo': '',
                                'nuevoVolumen': '0',
                                'importes': '',
                                'nuevoMonto': '0',
                                'montoNota': '0'
                            });
                            $("#0").css("display", "none");
                            jQuery(tablaReFacSa_Mac).jqGrid('setSelection', '0');
                            $(tablaReFacSa_Mac).jqGrid('delRowData', '0');
                            actualizarMontoSA_Mac();
                        }
            }]
        }
    },
    {
        name:'selModo',
        index:'selModo',
        width:75, 
        align:"center",
        sortable:false
    },
    {
        name:'nuevoVolumen',
        index:'nuevoVolumen', 
        width:50,
        align:"center",            
        sortable:false
    },{
        name:'importes',
        index:'importes', 
        width:60,
        align:"right", 
        sortable: false,
        editable: false
    },{
        name:'nuevoMonto',
        index:'nuevoMonto', 
        width:60,
        align:"right",            
        sortable:false
    },
    {
        name:'montoNota',
        index:'montoNota',
        width:50,
        hidden:true
    }
    ];
    
    jQuery(tablaReFacSa_Mac).jqGrid({
        data: data,
        datatype: "local",
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        height: '140px',
        width:680,
        rowNum:100000,
        //        rownumbers: true,
        colNames:c,
        scrollrows : true,
        colModel:cm,
        pager: "#pListReFacSa_Mac",
        viewrecords: true,
        sortname: 'periodoFact',
        caption:"LISTADO DE RECIBOS",
        onSelectRow: function(id){
            if ((id && id !== lastSel) || !boo) {
                jQuery(tablaReFacSa_Mac).saveRow(lastSel, true, 'clientArray');
                jQuery(tablaReFacSa_Mac).editRow(id, true);
            }  
            lastSel=id;
        },        
        groupingView : {
            groupField : ['numAuto']
        },
        shrinkToFit:false,
        pgbuttons: false,
        forceFit:false,
        pgtext: null  
    });
    $(tablaReFacSa_Mac +" .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative", 
        "margin": "0em" , 
        "padding":"0" ,  
        "overflow-x":"hidden",  
        "overflow-y":"visible", 
        "text-align":"left"
    });
    $(tablaReFacSa_Mac).setSelection(9, false);
    $(tablaReFacSa_Mac).resetSelection(9);
    $.addBtnImprimir(tablaReFacSa_Mac);
}
function ingresaMontoDatoSA_Mac(id){    
    $(tablaReFacSa_Mac).setCell(id, 'nuevoVolumen', '');
    $(tablaReFacSa_Mac).trigger("reloadGrid");
}
function ingresaVolumenDatoSA_Mac(id){
    $(tablaReFacSa_Mac).setCell(id, 'nuevoMonto','');
    $(tablaReFacSa_Mac).trigger("reloadGrid");
}
function limpiarComponentesSA_Mac(){
    $(".textSA_Mac").attr("disabled", true);
    $(".textSA_Mac").val("");
    $(".textSA_Mac").html("");
    $("#chkEstablecerPromedioSA_Mac").attr("checked",false);
    $("#btnGuardarSA_Mac").button("option","disabled",true);
    $(tablaReFacSa_Mac).clearGridData();
}
function tieneElementosSeleccSA_Mac(){
    
    var data = $(tablaReFacSa_Mac).getGridParam('data');    
    var array = [];    
    for(var i in data){
        if(data[i].sel == "SI"){
            array.push(data[i].id);
        }
    }
    if(array.length >0){
        return true;
    }
    else {
        return false;
    }
}
function tieneVolumenNuevoMontoSeleccSA_Mac() {
    var data = $(tablaReFacSa_Mac).getGridParam('data');
    var flag = false;
    for (var i in data) {
        if (data[i].sel == "SI") {
            if (data[i].nuevoMonto === "" && data[i].nuevoVolumen === "")
                flag = true;
            break;
        }
    }
    return flag;
}

function llenarTablaConceptosSA_Mac(dataConceptos, totEq) {

    if (dataConceptos.length !== 0) {
        jQuery.each(dataConceptos, function () {
            var total = this.monto * this.cantidad;
            this.monto = total;
            this.order = this.numServicio;
            if (this.nuevoMonto === undefined) {
                this.nuevoMonto = total;
            }
        });
        dataConceptos.push({
            nuevoMonto: 0,
            monto: 0,
            imponible: false,
            descripcionServicio: "<strong>TOTAL</strong>",
            numServicio: P_TOT,
            order: '',
            idCorrRecFac: '0'
        });
        dataConceptos.push({
            nuevoMonto: 0,
            monto: 0,
            imponible: false,
            descripcionServicio: "<strong>TOTAL DE LA NOTA(NUEVO MONTO - MONTO ORIGINAL)</strong>",
            numServicio: P_DIF,
            order: '',
            idCorrRecFac: '0'
        });
    }
    $("#listDetalleSA_Mac").jqGrid('setGridParam', {
        data: dataConceptos
    });
    $("#listDetalleSA_Mac").trigger('reloadGrid');
    ordenarDataSA_Mac();
    actualizarMontosSA_Mac(totEq);
}

function ordenarDataSA_Mac() {
    var tabla = "#listDetalleSA_Mac";
    var conceptos = $(tabla).getGridParam("data");
    conceptos.sort(compareDetalleRecibo_Fac);
    $(tabla).jqGrid('setGridParam', {
        data: conceptos
    });
    $(tabla).trigger('reloadGrid');
}

function actualizarMontosSA_Mac(totalesIguales) {
    var tabla = "#listDetalleSA_Mac";
    var servicios = $(tabla).getGridParam("data");

    var montoImponibleOrg = Number(0);
    var montoNoImponibleOrg = Number(0);
    var montoIGVOrg = Number(0);
    var redondeoOrg = Number(0);
    var totalFullOrg = Number(0);
    var totalOrg = Number(0);

    var montoImponible = Number(0);
    var montoNoImponible = Number(0);
    var montoIGV = Number(0);
    var redondeo = Number(0);
    var totalFull = Number(0);
    var total = Number(0);

    var igvUtilizado = Number(0);

    for (var i in servicios) {
        if (servicios[i].numServicio === P_TOT || servicios[i].imponible === false) {
            if (servicios[i].numServicio === P_IGV) {
                montoIGVOrg = Number(servicios[i].monto);
                continue;
            }
            if (servicios[i].numServicio === P_RED) {
                redondeoOrg = Number(servicios[i].monto);
                continue;
            }
            continue;
        }
        montoImponibleOrg += Number(servicios[i].monto);
    }
    igvUtilizado = Number((montoIGVOrg / montoImponibleOrg) * 100).toFixed(0);

    for (var i in servicios) {
        if (servicios[i].numServicio === P_TOT || servicios[i].imponible === false) {
            if (servicios[i].numServicio !== P_DIF && servicios[i].numServicio !== P_IGV && servicios[i].numServicio !== P_RED && servicios[i].numServicio !== P_TOT) {
                montoNoImponible += Number(servicios[i].nuevoMonto);
                montoNoImponibleOrg += Number(servicios[i].monto);
                continue;
            }
            continue;
        }
        montoImponible += Number(servicios[i].nuevoMonto);
    }
    montoImponible = montoImponible.toFixed(2);
    montoNoImponible = montoNoImponible.toFixed(2);
    montoIGV = Number(montoImponible * igvUtilizado / 100).toFixed(2);

    montoImponibleOrg = montoImponibleOrg.toFixed(2);
    montoNoImponibleOrg = montoNoImponibleOrg.toFixed(2);
    montoIGVOrg = Number(montoIGVOrg).toFixed(2);

    totalFullOrg = parseFloat(montoNoImponibleOrg.valueOf()) + parseFloat(montoImponibleOrg.valueOf()) + parseFloat(montoIGVOrg.valueOf());
    totalOrg = totalFullOrg - Math.abs(redondeoOrg);//redondeaMonto(totalFullOrg);    
    redondeoOrg = Number(redondeoOrg).toFixed(2);
    totalOrg = Number(totalOrg).toFixed(2);
    console.log("totalOrg: " + totalOrg);
    var montoTotalFueRedondeadoConCircularAnterior = esMontoTotalConRedondeoAnterior(totalOrg);
    totalFull = parseFloat(montoNoImponible.valueOf()) + parseFloat(montoImponible.valueOf()) + parseFloat(montoIGV.valueOf());
    if (montoTotalFueRedondeadoConCircularAnterior) {
        total = redondeaMontoCircularAnterior(totalFull);
    } else {
        total = redondeaMonto(totalFull);
    }
    redondeo = Number(totalFull - total).toFixed(2);

    $(tabla).setCell(P_IGV, 'nuevoMonto', montoIGV);
    $(tabla).setCell(P_RED, 'nuevoMonto', redondeo);
    $(tabla).setCell(P_TOT, 'nuevoMonto', total);
    $(tabla).setCell(P_TOT, 'monto', totalOrg);
    if (totalesIguales !== undefined && totalesIguales === true) {
        $(tabla).setCell(P_TOT, 'monto', totalOrg);
        $(tabla).setCell(P_RED, 'monto', Math.abs(redondeoOrg));
        $(tabla).setCell(P_DIF, 'nuevoMonto', 0);
        $(tabla).setCell(P_DIF, 'monto', null, 0);
    }
    var totalOriginal = $(tabla).getCell(P_TOT, 'monto');
    var dif = Number(total - totalOriginal).toFixed(2);
    $("#lblResultadoSA_Mac").html("SE GENERAR&Aacute; UNA ");
    if (dif > 0) {
        $("#lblResultadoSA_Mac").show();
        $("#lblResultadoNotaSA_Mac").html("NOTA DE DEBITO");
        $("#txtHResultadoNotaSA_Mac").val("2");
        $(tabla).setCell(P_DIF, 'nuevoMonto', dif);
    } else if (dif < 0) {
        $("#lblResultadoSA_Mac").show();
        $("#lblResultadoNotaSA_Mac").html("NOTA DE CREDITO");
        $("#txtHResultadoNotaSA_Mac").val("1");
        $(tabla).setCell(P_DIF, 'nuevoMonto', dif);
    } else {
        $("#lblResultadoSA_Mac").show();
        $("#txtHResultadoNotaSA_Mac").val("0");
        $("#lblResultadoNotaSA_Mac").html("---");
        $(tabla).setCell(P_DIF, 'nuevoMonto', 0);
    }
    $(tabla).trigger("reloadGrid");
}

function obtenerReciboSA_Mac(idCorrRecFac, codigo) {
    var url = "detalleReciboFacturacionNegociacion.htm";
    ajaxGeneral(url, {
        idCorrRecFac: idCorrRecFac
    },
            function () {
                setMensaje("#mensajeReciboSA_Mac", "BUSCANDO RECIBO... " + codigo, 1);
            }, function (datar) {
        ejecutarSuccessDefault(datar,
                function (mensaje, datar) {
                    var dataRecibo = JSON.parse(datar);
                    var dataConceptos = dataRecibo.detalleServConcs;
                    llenarTablaConceptosSA_Mac(dataConceptos, true);
                    setMensaje("#mensajeReciboSA_Mac", mensaje, 2);
                }, function (mensaje) {
            setMensaje("#msjSA_Mac", mensaje, 0);
        }, function (mensaje) {
            setMensaje("#msjSA_Mac", mensaje, 0);
        }, true);
    }, function (a, b, errorThrow) {
        setMensaje("#mensajeReciboSA_Mac", errorThrow, 0);
    }, function () {

    });
}


function asignarModoRefacturaSA_Mac(idCorrRecFac) {
    var data = $(tablaReFacSa_Mac).getGridParam("data");
    var i = 0;
    for (i in data) {
        if (data[i].id == idCorrRecFac) {
            var sel = data[i].sel;
            if (sel == 'SI') {
                adco("#cmbSelModoSA_Mac" + idCorrRecFac, false);
                adco("#btnImportesSA_Mac" + idCorrRecFac, false);
                $("#txtNVSA_Mac" + idCorrRecFac).attr('value', '');
                eliminarRecibosNotaSA_Mac(idCorrRecFac);
                radco("#txtNVSA_Mac" + idCorrRecFac, false);
                adco("#txtNVSA_Mac" + idCorrRecFac, false);
            } else {
                adco("#cmbSelModoSA_Mac" + idCorrRecFac, true);
            }
            break;
        }
    }
    $(tablaReFacSa_Mac).setCell(idCorrRecFac, 'selModo', $("#cmbSelModoSA_Mac" + idCorrRecFac).prop("outerHTML"));
    $(tablaReFacSa_Mac).setCell(idCorrRecFac, 'importes', $("#btnImportesSA_Mac" + idCorrRecFac).prop("outerHTML"));
    $(tablaReFacSa_Mac).setCell(idCorrRecFac, 'nuevoVolumen', $("#txtNVSA_Mac" + idCorrRecFac).prop("outerHTML"));
}

function actualizarMontoSA_Mac() {
    var montoTotal = 0.00;
    var listaRecibos = $(tablaReFacSa_Mac).getGridParam('data');
    var cantSel = 0;

    for (var i in listaRecibos) {
        if (listaRecibos[i].sel === "SI") {
            montoTotal = parseFloat(montoTotal) ;//+ parseFloat(listaRecibos[i].montoPendiente);
            cantSel++;
        }
    }
    $("#txtCantRecibosSA_Mac").html(cantSel);
}


function eliminarRecibosNotaSA_Mac(idCorrRecFac) {
    $(tablaReFacSa_Mac).setCell(idCorrRecFac, 'nuevoMonto', ' ');
    for (var j in recibosNotaSA_Mac) {
        if (recibosNotaSA_Mac[j].idCorrRecFac == idCorrRecFac) {
            recibosNotaSA_Mac.splice(j, 1);
            break;
        }
    }
}

function adVISA_Mac(idCorrRecFac, valComb) {
    if (valComb == "1") {
        adco("#txtNVSA_Mac" + idCorrRecFac, true);
        radco("#txtNVSA_Mac" + idCorrRecFac, false);
        adco("#btnImportesSA_Mac" + idCorrRecFac, false);
        eliminarRecibosNotaSA_Mac(idCorrRecFac);
        $("#txtNVSA_Mac" + idCorrRecFac).attr('value', '');
    } else if (valComb == "2") {
        $("#txtNVSA_Mac" + idCorrRecFac).attr('value', '');
        adco("#txtNVSA_Mac" + idCorrRecFac, false);
        adco("#btnImportesSA_Mac" + idCorrRecFac, true);
        $(tablaReFacSa_Mac).setCell(idCorrRecFac, "nuevoMonto", ' ');
    } else {
        $("#txtNVSA_Mac" + idCorrRecFac).attr('value', '');
        eliminarRecibosNotaSA_Mac(idCorrRecFac);
        adco("#txtNVSA_Mac" + idCorrRecFac, false);
        adco("#btnImportesSA_Mac" + idCorrRecFac, false);
    }
    $(tablaReFacSa_Mac).setCell(idCorrRecFac, 'importes', $("#btnImportesSA_Mac" + idCorrRecFac).prop("outerHTML"));
    $(tablaReFacSa_Mac).setCell(idCorrRecFac, 'nuevoVolumen', $("#txtNVSA_Mac" + idCorrRecFac).prop("outerHTML"));
}


function enterTxtNVSA_Mac(id, event){
    if ( event.which == 13 ) {        
        salirTxtNVSA_Mac(id);
    }    
}
function entrarTxtNVSA_Mac(idCorrRecFac){
    radco("#txtNVSA_Mac"+idCorrRecFac, false);
    $("#txtNVSA_Mac"+idCorrRecFac).focus();    
}

function salirTxtNVSA_Mac(idCorrRecFac){    
    var nueVol = $.trim($("#txtNVSA_Mac"+idCorrRecFac).val());
    if(nueVol%1 != 0 ){
        setMensaje("#msjSA_Mac", "VOLUMEN NUEVO NO PUEDE SER DECIMAL",3);
        $("#txtNVSA_Mac"+idCorrRecFac).focus();
    }else
    {
    var volumenFacturado = $(tablaReFacSa_Mac).getCell(idCorrRecFac, 'volumenFacturado');   
        if(Number(nueVol) >= Number(volumenFacturado)){    
            setMensaje("#msjSA_Mac", "VOLUMEN NUEVO "+ nueVol +" DEBE SER MENOR AL VOLUMEN FACTURADO "+volumenFacturado,3);
            $("#txtNVSA_Mac"+idCorrRecFac).focus();
        }
        else{
            radco("#txtNVSA_Mac"+idCorrRecFac, true);
            $("#txtNVSA_Mac"+idCorrRecFac).attr('value',$("#txtNVSA_Mac"+idCorrRecFac).val());    
            $(tablaReFacSa_Mac).setCell(idCorrRecFac, 'nuevoVolumen',$("#txtNVSA_Mac"+idCorrRecFac).prop("outerHTML"));            
            setMensaje("#msjSA_Mac", "",0);
        }
    }
}


function abrirDialogReciboSA_Mac(idCorrRecFac, codigoFac){
    reiniciarDialogRecibosSA_Mac();
    $("#txtHIdCorrRecFacSA_Mac").val(idCorrRecFac);
    $("#txtHCodigoFacSA_Mac").val(codigoFac);
    $("#dialog-detalleReciboSA_Mac").dialog("open");
}

function reiniciarDialogRecibosSA_Mac(){
    $("#listDetalleSA_Mac").clearGridData();
    $("#listDetalleSA_Mac").trigger('reloadGrid');
    $("#lblResultadoSA_Mac").html("SE GENERAR&Aacute; UNA");
    $("#lblResultadoNotaSA_Mac").html("");
    $("#txtHIdCorrRecFacSA_Mac").val("");
    $("#txtHCodigoFacSA_Mac").val("");
}

function getDataDetalleReciboSA_Mac(idCorrRecFac){
    var detalleRecibo = [];
    for(var i in recibosNotaSA_Mac){
        if(recibosNotaSA_Mac[i].idCorrRecFac== idCorrRecFac){
            for(var j in recibosNotaSA_Mac[i].dataConceptos){
                detalleRecibo.push({
                    idCorrRecFac:recibosNotaSA_Mac[i].dataConceptos[j].idCorrRecFac,
                    serv:recibosNotaSA_Mac[i].dataConceptos[j].idConcepto,
                    monto:recibosNotaSA_Mac[i].dataConceptos[j].nuevoMonto
                });
            }
            break;
        }
    }
    return detalleRecibo;
}


function crearTablaNotaSA_Mac(){
    var lastSel;
    var boo=false;
    var tabla = "#listDetalleSA_Mac";
    jQuery(tabla).jqGrid({
        datatype: "local",
        height: 'auto',
        width:'700',
        rowNum: 500,
        rowList: [500],
        colNames:['N\u00B0 Servicio','Serv','Descripcion', 'Monto Original', 'Nuevo Monto','IMPONIBLE','idCorrRecFac'],
        colModel:[
        {
            name:'order',
            index:'order', 
            width:1,            
            align:"center", 
            sorttype:"int",
            sortable:false
        },
        {
            name:'numServicio',
            index:'numServicio', 
            width:1,
            key:true,
            hidden:true,
            align:"center", 
            sortable:false
        },
        {
            name:'descripcionServicio',
            index:'descripcionServicio', 
            width:3,
            align:"left", 
            sortable:false
        },
        {
            name:'monto',
            index:'monto', 
            width:1,
            align:"right", 
            sortable:false,
            formatter:'number'
        },
        {
            name:'nuevoMonto',
            index:'nuevoMonto', 
            width:1,
            align:"right",            
            sortable:false,
            editable:true,
            editrules:{
                number: true,                
                required:true,
                integer:false,
                minValue:0
            },
            editoptions:{
                dataEvents:[
                {
                    type: 'keydown',                     
                    fn: function(e) {                        
                        var p = permiteOnkeyDown(e, "num");
                        if(p && (e.keyCode ? e.keyCode : e.which) === 13){
                            jQuery(tabla).saveRow(lastSel,true,'clientArray');                                                    
                            actualizarMontosSA_Mac();
                        }
                        return p;
                    }
                },{
                    type:'blur',
                    fn:function(e) {
                        jQuery(tabla).saveRow(lastSel,true,'clientArray');
                        actualizarMontosSA_Mac();                        
                    }
                }
                ]
            },
            formatter:'number'
        },{
            name:'imponible',
            index:'imponible', 
            sortable:false, 
            width:1,
            align:"right",
            hidden:true
        },{
            name:'idCorrRecFac',
            index:'idCorrRecFac',             
            hidden:true            
        }
        ],        
        viewrecords: true,        
        loadtext:'cargando',
        emptyrecords: 'No hay resultados',
        onSelectRow: function(id){   
            if(editarTablaReFacSa_Mac!==true){
                return;
            }
//            var servicios = $(tabla).getGridParam("data");
//            for(var i in servicios){                  
//                if(id==servicios[i].numServicio&&servicios[i].imponible===false){
//                    return;
//                }                
//            }      
            if(!esConceptoParaRefacturar(id)){
                return;
            }
            if((id && id!==lastSel)||!boo){                    
                jQuery(tabla).saveRow(lastSel,true,'clientArray');   
                jQuery(tabla).editRow(id,true);
                boo=false;
            }  
            lastSel=id
        },
        afterInsertRow:function (rowid,rowdata,rowelem){
//            if(rowdata.imponible !== true){
            if(!esConceptoParaRefacturar(rowid)){
                var color ='rgb(255,255,120)';
                if(rowdata.numServicio==P_TOT||rowdata.numServicio==P_DIF){
                    color = 'rgb(147,198,131)';
                }
                $("#"+rowid).find('td').each(function(i){
                    $(this).parent().css('background', color);                                                            
                });                
            }
            if(rowdata.numServicio == P_DIF){                    
                $("#"+rowid).find('td').each(function(i){
                    switch(i){
                        case 2:
                            $(this).attr('colspan','2');
                            break;
                        case 3:
                            $(this).css('display','none');
                            break;
                        case 4:
                            $(this).css('font-weight','bold');
                            $(this).css('font-size','13px');
                            break;
                    }                          
                });                 
            }
            if(rowdata.numServicio == P_TOT){                    
                $("#"+rowid).find('td').each(function(i){
                    switch(i){                        
                        case 3:                            
                        case 4:
                            $(this).css('font-weight','bold');
                            $(this).css('font-size','13px');
                            break;
                    }
                });                 
            }
        },        
        caption: "DETALLE DEL RECIBO" 
    });
    $.addBtnImprimir(tabla);
}

function getTipoNotaGeneradaSA_Mac(reciboRefacturado) {
    var tipoNotaGenerada = 0;
    if ($.trim(reciboRefacturado.fechaCancelacion) === "") {
        //MODO VOLUMEN
        if ($("#cmbSelModoSA_Mac" + reciboRefacturado.idCorrRecFac).val() === "1") {
            var nuevoVolumen = $.trim($("#txtNVSA_Mac" + reciboRefacturado.idCorrRecFac).val());
            var volumenFacturado = reciboRefacturado.volumenFacturado;
            if (Number(nuevoVolumen) < Number(volumenFacturado))
                tipoNotaGenerada = TIPO_NOTA_GENERADA.CREDITO;
            else
                tipoNotaGenerada = TIPO_NOTA_GENERADA.DEBITO;
        }
        //MODO IMPORTES
        else {
            var nuevoMonto = $.trim(reciboRefacturado.nuevoMonto);
            var montoFacturado = $.trim(reciboRefacturado.montoTotal);
            if (Number(nuevoMonto) < Number(montoFacturado))
                tipoNotaGenerada = TIPO_NOTA_GENERADA.CREDITO;
            else
                tipoNotaGenerada = TIPO_NOTA_GENERADA.DEBITO;
        }
    }
    return tipoNotaGenerada;
}

function numRecibosSeleccionadoNoTienenModoSeleccionadoSA_Mac() {
    var data = $(tablaReFacSa_Mac).getGridParam('data');
    var numRecibosSeleccionadoNoTienenModoSeleccionado = 0;
    for (var i in data)
        if (data[i].sel === "SI") {
            if ($("#cmbSelModoSA_Mac" + data[i].corrRecibo).val() === "0") {
                numRecibosSeleccionadoNoTienenModoSeleccionado++;
            }
        }
    return numRecibosSeleccionadoNoTienenModoSeleccionado;
}

function numRecibosSeleccionadoModoVolumenVacioSA_Mac(){
    var data = $(tablaReFacSa_Mac).getGridParam('data');
    var numRecibosSeleccionadoModoVolumenVacio=0;
    for(var i in data)
        if(data[i].sel === "SI"){
            if($("#cmbSelModoSA_Mac"+data[i].corrRecibo).val()==="1"){
                if($.trim($("#txtNVSA_Mac"+data[i].corrRecibo).val())==="")
                    numRecibosSeleccionadoModoVolumenVacio++;
            }
        }
    return numRecibosSeleccionadoModoVolumenVacio;
}

function numRecibosSeleccionadoModoImportesVacioSA_Mac(){
    var data = $(tablaReFacSa_Mac).getGridParam('data');
    var numRecibosSeleccionadoModoImportesVacio=0;
    for(var i in data)
        if(data[i].sel === "SI"){
            if($("#cmbSelModoSA_Mac"+data[i].corrRecibo).val()==="2"){
                if($.trim(data[i].nuevoMonto)==="")
                    numRecibosSeleccionadoModoImportesVacio++;
            }
        }
    return numRecibosSeleccionadoModoImportesVacio;
}

function numRecibosSeleccionadoModoVolumenDecimalSA_Mac(){
    var data = $(tablaReFacSa_Mac).getGridParam('data');
    var numRecibosSeleccionadoModoVolumenDecimal=0;
    for(var i in data)
        if(data[i].sel === "SI"){
            if($("#cmbSelModoSA_Mac"+data[i].corrRecibo).val()==="1"){
                var nueVol=$.trim($("#txtNVSA_Mac"+data[i].corrRecibo).val());
                if(nueVol%1 != 0)
                    numRecibosSeleccionadoModoVolumenDecimal++;
            }
        }
    return numRecibosSeleccionadoModoVolumenDecimal;
}

function numRecibosSeleccionadoModoVolumenMayorAVolumenFacturadoSA_Mac(){
    var data = $(tablaReFacSa_Mac).getGridParam('data');
    var numRecibosSeleccionadoModoVolumenMayorAVolumenFacturado=0;
    for(var i in data)
        if(data[i].sel === "SI"){
            if($("#cmbSelModoSA_Mac"+data[i].corrRecibo).val()==="1"){
                var nueVol=$.trim($("#txtNVSA_Mac"+data[i].corrRecibo).val());                
                var volumenFacturado = $(tablaReFacSa_Mac).getCell(data[i].corrRecibo, 'volumenFacturado');   
                if(Number(nueVol) >= Number(volumenFacturado))
                    numRecibosSeleccionadoModoVolumenMayorAVolumenFacturado++;
            }
        }
    return numRecibosSeleccionadoModoVolumenMayorAVolumenFacturado;
}

function numRecibosSeleccionadoModoImportesMontoNuevoMayorIgualMontoFacturadoSA_Mac(){
    var data = $(tablaReFacSa_Mac).getGridParam('data');
    var numRecibosSeleccionadoModoImportesMontoNuevoMayorIgualMontoFacturado=0;
    for(var i in data)
        if(data[i].sel === "SI"){
            if($("#cmbSelModoSA_Mac"+data[i].corrRecibo).val()==="2"){
                var nuevoMonto=$.trim($(tablaReFacSa_Mac).getCell(data[i].corrRecibo, 'nuevoMonto'));                
                var montoFacturado = $(tablaReFacSa_Mac).getCell(data[i].corrRecibo, 'montoTotal');   
                if(Number(nuevoMonto) >= Number(montoFacturado))
                    numRecibosSeleccionadoModoImportesMontoNuevoMayorIgualMontoFacturado++;
            }
        }
    return numRecibosSeleccionadoModoImportesMontoNuevoMayorIgualMontoFacturado;
}
