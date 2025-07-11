var flagPendienteMarcacionMARD_Rec = false;
function inicializar_rec_marcarAsignarRecDep(){
    crearComponentesMARD_Rec();
    asignarEventosMARD_Rec();    
    iniciarMARD_Rec();
}

function crearComponentesMARD_Rec(){    
    $("#btnMarcarRecaudacionMARD_Rec").button();
    estilizaBoton("#btnMarcarRecaudacionMARD_Rec", BTN.ACEPTAR);
    $("#btnImprimirMARD_Rec").button();
    estilizaBoton("#btnImprimirMARD_Rec", BTN.IMPRIMIR);
    $("#btnContinuarMARD_Rec").button();
    estilizaBoton("#btnContinuarMARD_Rec", BTN.SIGUIENTE);    
    crearDialogMensajeConfirmacion( "#dialog-ConfirmaMarcarMARD_Rec" , null, function(){
        marcarRecaudacionDepositoMARD_Rec();
    },     
    null, "\u00BFEST\xC1 SEGURO DE MARCAR RECAUDACI\xD3N PARA DEP\xD3SITO COMERCIAL?");
    crearDialogosDetallesMARD_Rec();
    crearTablasDetallesMARD_Rec();    
}

function crearBotonesUIMARD_Rec(){
    var idBtnTicket;
    for(var i in lRecPendiente){
        idBtnTicket = '#btnBuscarTicket'+i+'MARD_Rec';
        $(idBtnTicket).button();
        estilizaBoton(idBtnTicket, BTN.BUSCAR);
    }
}

function asignarEventosMARD_Rec(){    
    $("#btnMarcarRecaudacionMARD_Rec").click(function () {
        if(hayTicketParaCadaRecaudacionMARD_Rec() && sonMontosValidosParaDepositoMARD_Rec())$("#dialog-ConfirmaMarcarMARD_Rec").dialog('open');
    });
    $("#btnImprimirMARD_Rec").click(function(){
        imprimirPlanillasDepositoMARD_Rec();
    });    
    $("#chkSoloEfectivoMARD_Rec").click(function(){
        marcarCheckSoloEfectivoMARD_Rec($(this).is(':checked'));
    });
    $("#btnContinuarMARD_Rec").click(function(){
        obtenerRecaudacionPendienteDepositoMARD_Rec();
    });
    saltoSiguiente("#chkSoloEfectivoMARD_Rec", "#btnContinuarMARD_Rec");
}

function eventoSalgoSgteCajasMARD_Rec(){
    var idBtnTicket; var idCajaTicket;
    for(var i in lRecPendiente){
        idBtnTicket = '#btnBuscarTicket'+i+'MARD_Rec';
        idCajaTicket = '#txtTicketDeposito'+i+'MARD_Rec';
        saltoSiguiente(idCajaTicket,idBtnTicket,"num");
    }    
}

function iniciarMARD_Rec(){
    verificarUsuarioEsRecaudadorMARD_Rec();    
    habilitarBotonesPrincMARD_Rec(false);
    $("#divMarcarAsignarRecDepMARD_Rec").css("display","inherit");    
    $("#chkHSoloEfectivoMARD_Rec").hide();
    $("#chkSoloEfectivoMARD_Rec").focus();
}

function crearTablasRecaudacionDepositosMARD_Rec(){    
    var tord;
    var idDivTabla;
    var idTabla;
    var sizeDepositos;
    if(lRecPendiente!==null && lRecPendiente!==undefined && lRecPendiente.length>0){
        sizeDepositos = lRecPendiente.length;
        for(var i in lRecPendiente){
            idDivTabla = 'divTablaRD'+i+'MARD_Rec';
            idTabla = 'tablaRD'+i+'MARD_Rec';
            tord = lRecPendiente[i]; 
            crearHeadTablaDepositoMARD_Rec(i, idDivTabla,tord, sizeDepositos);
            crearTablaDiaDepositoMARD_Rec(tord, idDivTabla, idTabla);
            crearPieTablaDiaDepositoMARD_Rec(i, tord, idDivTabla);            
            actualizarTotalDepositoMARD_Rec('#'+idTabla);
        }
        setMensaje("#mensajeMARD_Rec","INGRESE EL TICKET DE DEP&Oacute;SITO Y DETALLE LA RECAUCI\xD3N A DEPOSITAR",MSG.INFO);
    }else{
        setMensaje("#mensajeMARD_Rec","USTED NO TIENE RECAUDACI\xD3N PENDIENTE POR DEPOSITAR",MSG.FRACASO);
    }
}

function crearHeadTablaDepositoMARD_Rec(i, idDivTabla, tord, sizeDepositos){
    var idCajaTicket = 'txtTicketDeposito'+i+'MARD_Rec';
    var idCajaHTicket = 'txtHIdCorrTicket'+i+'MARD_Rec';
    var idBtnTicket = 'btnBuscarTicket'+i+'MARD_Rec';
    var isPar = i%2===0;
    var htmlHead = '<div id='+idDivTabla+' style="float:'+(sizeDepositos===1?'none;':(isPar?'left;':'right;'))+'">'                
                +'<table align="center" width="350px" cellspacing="5"><tr><td class=\'tdCent\'>'
                +'<b style=\'font-size: 15px;\'>'+tord.fecha+'</b><span style=\'font-size: 15px;\' class=\'lbinfo spnTicketDepositoMARD_Rec\'></span></td></tr>'
                +'<tr><td class="tdCent"><div class="h30px">TICKET DEP\xD3SITO '
                +'<input type="text" id="'+idCajaTicket+'" name="'+idCajaTicket+'" maxlength="8" size="20"  class="tdCent" '
                +'onkeydown="return permiteOnkeyDown(event, \'num\')" src="'+tord.fecha+'"/> '
                +'<button type="button" id="'+idBtnTicket+'" name="'+idBtnTicket+'" class=\'btnTicketDepositoMARD_Rec\' src="'+idDivTabla+'">BUSCAR</button>'
                +'<input type="hidden" id="'+idCajaHTicket+'" name="'+idCajaHTicket+'"/></div></td></tr></table>';
    $("#divTablasRecPendientesDepMARD_Rec").append(htmlHead);
}

function crearTablaDiaDepositoMARD_Rec(toRecDeposito, idDivTabla, idTabla){    
    var htmlTabla = '<table id='+idTabla+'></table>';
    setDetalleListaDetallesMARD_Rec(idTabla, toRecDeposito.listaDetalles, toRecDeposito.fecha);
    $("#"+idDivTabla).append(htmlTabla);
    $("#"+idTabla).jqGrid({
        datatype: "local",
        data: toRecDeposito.listaDetalles,
        height: 'auto',
        width: 350,
        colNames: ['Id','Tipo Pago', 'Id Tipo Moneda','Moneda/Billete/Tarjeta', 'Detalle', 'Monto'],
        colModel: [
            {
                name: 'id',
                index: 'id',
                key: true,
                hidden: true
            },{
                name: 'tipoPago',
                index: 'tipoPago',
                width: 3,
                align: 'center'
            },{
                name: 'idTipoMoneda',
                index: 'idTipoMoneda',
                width: 3,
                align: 'center',
                hidden: true
            },{
                name: 'tipoMoneda',
                index: 'tipoMoneda',
                width: 2,
                align: 'center',
                sortable: false
            },{
                name: 'detalle',
                index: 'detalle',
                width: 1,
                sortable: false,
                align: 'center',
                summaryType:'max', 
                summaryTpl:'<b>Total</b>'
            },
            {
                name: 'monto',
                index: 'monto',
                width: 1,
                align: 'right',
                sortable: false,
                formatter: {number: {decimalSeparator:".", thousandsSeparator: " ", decimalPlaces: 2, defaultValue: '0.00'}},
                summaryType:'sum', 
                summaryTpl:'<b class=\'totalGrupoTPMRAD_Rec\'>{0}</b>'                
            }
        ],
        viewrecords: true,
        hidegrid: false,
        grouping:true,         
        groupingView : { 
            groupField : ['tipoPago'], 
            groupColumnShow : [false], 
            groupText : ['<b>Tipo Pago: <span class=\'groupTPMRAD_Rec\'>{0}</span></b>'], 
            groupCollapse : true, 
            groupOrder: ['asc'], 
            groupSummary : [true]
        },
        caption: "RECAUDACI\xD3N PENDIENTE DE DEP\xD3SITO - "+toRecDeposito.fecha
    });
    $("#gview_" + idTabla + " > .ui-jqgrid-titlebar").hide();
}

function verificarUsuarioEsRecaudadorMARD_Rec(){
    if(isUsuarioRecaudador !== 'true'){
        habilitarCompBusqMARD_Rec(false);
        setMensaje("#mensajeMARD_Rec", isUsuarioRecaudador, MSG.FRACASO);
    }
}

function habilitarComponentesBusquedaMARD_Rec($btnTicketDeposito,$idTicketDeposito,modo){
    $btnTicketDeposito.button('option','disabled',!modo);
    $idTicketDeposito.attr('disabled',!modo);
}

function llenarDatosDepositoMARD_Rec(idDivDeposito, $idHTicketDeposito,todc){
    $idHTicketDeposito.val(todc.idCorrTicketDeposito);    
    setSpanTicketEncontradoMARD_Rec(idDivDeposito,todc.idCorrTicketDeposito);
}

function setDetalleListaDetallesMARD_Rec(idTabla, listaDetalles, fecRecaudacion){
    var detalle;
    for(var i in listaDetalles){  
        detalle = listaDetalles[i];
        listaDetalles[i].id=i;
        switch (detalle.idTipoPago){
            case TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO:
                listaDetalles[i].detalle = '<input type="number" onkeydown="return permiteOnkeyDown(event, \'num\');" class="txtTipoMonedaMARD_Rec tdCent w80" min="0" src="'+idTabla+"-"+i+'"/>';
                listaDetalles[i].monto = '0.00';
                break;
            case TIPO_PAGO_RECIBO.CHEQUE:
                listaDetalles[i].detalle = '<input type="button" class="btnTr" value="Ver" onclick="mostrarDetallesChequeMARD_Rec(\''+fecRecaudacion+'\')"/>';
                listaDetalles[i].monto = (detalle.monto).toFixed(2);
                break;
            case TIPO_PAGO_RECIBO.TRANSFERENCIA_ELECTRONICA:
                listaDetalles[i].detalle = '<input type="button" class="btnTr" value="Ver" />';
                listaDetalles[i].monto = (detalle.monto).toFixed(2);
                break;
            case TIPO_PAGO_RECIBO.TARJETA_VISA:
                listaDetalles[i].detalle = '<input type="button" class="btnTr" value="Ver" onclick="mostrarDetallesTarjetaMARD_Rec(\''+fecRecaudacion+'\',\''+TIPO_PAGO_RECIBO.TARJETA_VISA+'\')"/>';
                listaDetalles[i].monto = (detalle.monto).toFixed(2);
                break;
            case TIPO_PAGO_RECIBO.TARJETA_MASTERCARD:
                listaDetalles[i].detalle = '<input type="button" class="btnTr" value="Ver" onclick="mostrarDetallesTarjetaMARD_Rec(\''+fecRecaudacion+'\',\''+TIPO_PAGO_RECIBO.TARJETA_MASTERCARD+'\')"/>';
                listaDetalles[i].monto = (detalle.monto).toFixed(2);
                break;
        }
    }
}

function eventCajaBilletesMARD_Rec() {
    $(".txtTipoMonedaMARD_Rec").bind('keyup change click', function(e) {
        if (!$(this).data("previousValue") || $(this).data("previousValue") !== $(this).val()) {
            var datosTabla = $(this).attr("src").split("-"); 
            actualizarImporteBilletesMARD_Rec("#"+datosTabla[0],datosTabla[1], $(this).val());            
            $(this).data("previousValue", $(this).val());
        }
    });
}

function eventBotonTicketDepositoMARD_Rec() {
    $(".btnTicketDepositoMARD_Rec").bind('click', function(e) {        
        buscarTicketDepositoMARD_Rec("#"+$(this).attr("src"),$(this).prev("input"), $(this), $(this).next("input"));
    });
}

function actualizarImporteBilletesMARD_Rec(idTabla, idRow, cantidad){
    var row = $(idTabla).getRowData(idRow);    
    var billete = Number(row.tipoMoneda);
    cantidad = Number(cantidad);
    var monto = billete*cantidad;
    var montoActual = Number($(idTabla).getCell(idRow,"monto"));
    $(idTabla).setCell(idRow,"monto",monto.toFixed(2));
    /*ACTUALIZANDO EL TOTAL POR EFECTIVO*/
    actualizarTotalEfectivoMARD_Rec(idTabla, monto-montoActual);
    actualizarTotalDepositoMARD_Rec(idTabla);
}

function crearPieTablaDiaDepositoMARD_Rec(idx, tord, idDivTabla){
    var idTabla = 'pTablaRD'+idx+'MARD_Rec';
    var htmlPie = "<table id='"+idTabla+"' width='350px'><thead><tr><th class='w70'></th><th class='w30'></th></tr></thead>"
        +"<tbody><tr><td class='tdDer lbinfo'>TOTAL PARA DEP\xD3SITO</td><td><input id='txtTotalDeposito"+idx+"MARD_Rec' class='lbinfo txtLabel bold tdDer' value='0.00' disabled/></td></tr>"
        +"<tr><td class='tdDer lbinfo2'>TOTAL RECAUDADO - "+tord.fecha+"</td><td><input id='txtTotalRecaudado"+idx+"MARD_Rec' class='lbinfo2 txtLabel bold tdDer' value='"+tord.montoTotal.toFixed(2)+"' disabled/></td></tr>"
        +"</tbody></table></div></br>";
    $("#"+idDivTabla).append(htmlPie);
}

function actualizarTotalEfectivoMARD_Rec(idTabla, monto){
    var idGroupEfectivo = getIGroupEfectivoMARD_Rec(idTabla);
    var $idTotalEfect = $("#"+idGroupEfectivo+" ~ .jqfoot").first().find(".totalGrupoTPMRAD_Rec");
    var totalEfect = Number($idTotalEfect.html());
    $idTotalEfect.html((totalEfect+monto).toFixed(2));
}

function actualizarTotalDepositoMARD_Rec(idTabla){
    var idxTabla = idTabla.replace(/\D/g,'');
    var $txtTDeposito = $("#txtTotalDeposito"+idxTabla+"MARD_Rec");
    var $txtTRecaudado = $("#txtTotalRecaudado"+idxTabla+"MARD_Rec");
    var montoTotal = getTotalDepositoMARD_Rec(idTabla);
    if(esValidoTotalDepositoMARD_Rec(montoTotal, Number($txtTRecaudado.val()))){
        setMensaje("#mensajeMARD_Rec","", MSG.INFO);
        $txtTDeposito.val(montoTotal.toFixed(2));
        adcoui("#btnMarcarRecaudacionMARD_Rec", true);
    }else{
        setMensaje("#mensajeMARD_Rec","EL MONTO A DEPOSITAR NO DEBE SER MAYOR AL MONTO RECAUDADO", MSG.FRACASO);
        adcoui("#btnMarcarRecaudacionMARD_Rec", false);
    }
}

function getTotalDepositoMARD_Rec(idTabla){
    var montoTotal = Number(0);
    $(idTabla+' .totalGrupoTPMRAD_Rec').each(function(){
        montoTotal+=Number($(this).html());
    });
    return Number(redondea(montoTotal,2));
}

function esValidoTotalDepositoMARD_Rec(mDeposito, mRecaudado){
    return mDeposito<=mRecaudado;
}

function getIGroupEfectivoMARD_Rec(idTabla){
    var idGroup;
    $(idTabla+" .jqgroup .groupTPMRAD_Rec").each(function(){
        var tipoPago = $(this).html();
        if(tipoPago!==null && tipoPago!==undefined && tipoPago!=='' && $.trim(tipoPago).toString()===DESC_TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO){
            idGroup = $(this).parent().parent().parent().attr("id");
        }
    });
    return  idGroup;
}

function buscarTicketDepositoMARD_Rec(idDivDeposito, $idTicketDeposito, $btnTicketDeposito, $idHTicketDeposito){
    if(!hayCamposBusquedaVaciosMARD_Rec($idTicketDeposito)){
        var exito = false;
        var idCorrTicket = $idTicketDeposito.val();
        var fechaRecaudacion = $idTicketDeposito.attr("src");
        ajaxGeneral("buscarTicketDeposito.htm", {
            idCorrTicket: idCorrTicket,
            fechaRecaudacion: fechaRecaudacion
        },
        function() {
            $("#btnBuscarTicketMARD_Rec").blur();        
            setMensaje("#mensajeMARD_Rec", "BUSCANDO TICKET PARA DEP\xD3SITO COMERCIAL...", MSG.INFO);            
            limpiarComponentesDepositoMARD_Rec(idDivDeposito, $idTicketDeposito);            
            habilitarComponentesBusquedaMARD_Rec($btnTicketDeposito,$idTicketDeposito,false);
            habilitarCajasBillMonMARD_Rec(idDivDeposito,false);
            habilitarBotonesVerDetallesMARD_Rec(idDivDeposito, false);
            habilitarBotonesPrincMARD_Rec(false);
            habilitarCompBusqMARD_Rec(false);
            setSpanTicketEncontradoMARD_Rec(idDivDeposito, null);
        }, function(datar) {
            ejecutarSuccessDefault(datar,
                    function(mensaje, data) {
                        setMensaje("#mensajeMARD_Rec", mensaje, MSG.INFO);
                        var datare = JSON.parse(data);
                        llenarDatosDepositoMARD_Rec(idDivDeposito, $idHTicketDeposito,datare);                        
                        exito = true;
                    }, function(mensaje) {
                        setMensaje("#mensajeMARD_Rec", mensaje, MSG.FRACASO);
                    }, function(mensaje) {
                        setMensaje("#mensajeMARD_Rec", mensaje, MSG.EXCEPTION);                        
            });
        }, function() {
        }, function() {
            habilitarCajasBillMonMARD_Rec(idDivDeposito,exito);
            habilitarBotonesVerDetallesMARD_Rec(idDivDeposito,exito);
            habilitarComponentesBusquedaMARD_Rec($btnTicketDeposito,$idTicketDeposito,true);
            habilitarCompBusqMARD_Rec(true);
            adcoui("#btnMarcarRecaudacionMARD_Rec", exito);
            if(!exito){
                $idTicketDeposito.focus();
            }
        });
    }
}

function hayCamposBusquedaVaciosMARD_Rec($idTicketDeposito){
    if(!isNotVacio($idTicketDeposito.val())){
        setMensaje("#mensajeMARD_Rec", "CAMPOS FALTANTES: TICKET DE DEP\xD3SITO", MSG.FRACASO);
        $idTicketDeposito.focus();
        return true;
    }
    return false;
}

function habilitarCajasBillMonMARD_Rec(idDivDeposito,modo){
    $(idDivDeposito+" .txtTipoMonedaMARD_Rec").attr("disabled", !modo);
}

function habilitarBotonesVerDetallesMARD_Rec(idDivDeposito, modo){
    $(idDivDeposito+" .btnTr").attr("disabled", !modo);
}

function limpiarComponentesDepositoMARD_Rec(idDivDeposito, $idTicketDeposito){
    $idTicketDeposito.val("");
    $(idDivDeposito+" .txtTipoMonedaMARD_Rec").val("");
}

function marcarRecaudacionDepositoMARD_Rec(){        
    var exito = false;
    var lRecDeposito = getRecaudacionDepositoEnviarMARD_Rec();
    var soloEfectivo = valch("#chkHSoloEfectivoMARD_Rec");
    ajaxGeneral("marcarRecaudacionParaDeposito.htm", {
        lRecDeposito: lRecDeposito,
        soloEfectivo: soloEfectivo
    },
    function() {
        setMensaje("#mensajeMARD_Rec", "MARCANDO Y ASIGNANDO RECAUDACI\xD3N PARA DEP\xD3SITO...", MSG.INFO);
        habilitarComponentesBusquedaMARD_Rec($('.btnTicketDepositoMARD_Rec'),$('.btnTicketDepositoMARD_Rec').prev('input'),false);
        habilitarCajasBillMonMARD_Rec("",false);
        habilitarBotonesVerDetallesMARD_Rec("", false);
        habilitarCompBusqMARD_Rec(false);
        habilitarBotonesPrincMARD_Rec(false);
        $("#txtHIdsTicketsMARD_Rec").val("");
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    $("#txtHIdsTicketsMARD_Rec").val(data);
                    setMensaje("#mensajeMARD_Rec", mensaje, MSG.INFO2);
                    exito = true;
                    flagPendienteMarcacionMARD_Rec = false; 
                }, function(mensaje) {
                    setMensaje("#mensajeMARD_Rec", mensaje, MSG.FRACASO);
                }, function(mensaje) {
                    setMensaje("#mensajeMARD_Rec", mensaje, MSG.EXCEPTION);                        
        });
    }, function() {
    }, function() {
        habilitarCajasBillMonMARD_Rec("", !exito);
        habilitarBotonesVerDetallesMARD_Rec("", !exito);
        habilitarComponentesBusquedaMARD_Rec($('.btnTicketDepositoMARD_Rec'),$('.btnTicketDepositoMARD_Rec').prev('input'),!exito);
        habilitarCompBusqMARD_Rec(true);
        adcoui("#btnMarcarRecaudacionMARD_Rec", !exito);
        adcoui("#btnImprimirMARD_Rec", exito);
    });    
}

function sonMontosValidosParaDepositoMARD_Rec(){
    var idTabla;
    var todc;
    var sumTipoPago;
    var totDeposito;
    for(var i in lRecPendiente){
        todc = lRecPendiente[i];
        idTabla = '#tablaRD'+i+'MARD_Rec';
        sumTipoPago = getTotalDepositoMARD_Rec(idTabla);
        totDeposito = Number($("#txtTotalDeposito"+i+"MARD_Rec").val());
        if(sumTipoPago !== totDeposito){
            setMensaje("#mensajeMARD_Rec","LA SUMATORIA DE TOTALES POR TIPO DE PAGO ES DIFERENTE AL TOTAL A DEPOSITAR. REVISE POR FAVOR EL DETALLE "
            +" DE RECAUDACI\xD3N DEL D\xCDA "+todc.fecha,MSG.FRACASO);
            return false;
        }
        if(!esTotalDepositoValidoFechaMARD_Rec(i)){
            setMensaje("#mensajeMARD_Rec","EL MONTO A DEPOSITAR POR EL D\xCDA "+todc.fecha+" ES DIFERENTE AL MONTO RECAUDADO",MSG.FRACASO);
            return false;
        }        
    }
    return true;
}

function hayTicketParaCadaRecaudacionMARD_Rec(){
    var idDivDeposito;
    var todc;
    var idCorrTicket;
    for(var i in lRecPendiente){
        todc = lRecPendiente[i];
        idDivDeposito = '#divTablaRD'+i+'MARD_Rec';
        idCorrTicket = $(idDivDeposito+' input[type=hidden]').val();
        if(idCorrTicket===null || idCorrTicket===undefined || idCorrTicket===''){
            setMensaje("#mensajeMARD_Rec","NO EXISTE TICKET DE DEP\xD3SITO ASIGNADO PARA EL D\xEDA "+todc.fecha,MSG.FRACASO);
            return false;
        }
    }
    return true;
}

function esTotalDepositoValidoFechaMARD_Rec(idx){
    var tDeposito = Number($("#txtTotalDeposito"+idx+"MARD_Rec").val());
    var tRecaudado = Number($("#txtTotalRecaudado"+idx+"MARD_Rec").val());
    return tDeposito === tRecaudado;
}

function getRecaudacionDepositoEnviarMARD_Rec(){
    var tordAux;
    var to_RecDep;
    var lDetalles;
    var lTODetalles;
    var toDetAux;
    var toDet;
    var idTabla;
    var $txtTotalDeposito;
    var $txtIdCorrTicket;
    var dataSend = [];
    for(var i in lRecPendiente){
        tordAux = lRecPendiente[i];
        lDetalles = tordAux.listaDetalles;
        idTabla = 'tablaRD'+i+'MARD_Rec';
        $txtTotalDeposito = $("#txtTotalDeposito"+i+"MARD_Rec");
        $txtIdCorrTicket = $("#txtHIdCorrTicket"+i+"MARD_Rec");
        lTODetalles = [];
        for(var j in lDetalles){
            toDetAux = lDetalles[j];
            toDet = {};
            if(toDetAux.idTipoPago === TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO){
                toDet.detalle = getDetalleEnvioMARD_Rec(idTabla, toDetAux.id);
            }
            toDet.idTipoMoneda = toDetAux.idTipoMoneda;
            toDet.idTipoPago = toDetAux.idTipoPago;
            lTODetalles.push(toDet);
        }
        to_RecDep = {
            idCorrTicket: $txtIdCorrTicket.val(),
            fecha: tordAux.fecha,
            listaDetalles: lTODetalles,
            montoTotal: $txtTotalDeposito.val()
        };
        dataSend.push(to_RecDep);
    }
    return JSON.stringify(dataSend);
}

function getDetalleEnvioMARD_Rec(idTabla, idRow){
    return $("input[src="+idTabla+"-"+idRow+"]").val();
}

function setSpanTicketEncontradoMARD_Rec(idDivDeposito, idCorrTicket){
    var html = (idCorrTicket!==null && idCorrTicket!==undefined && idCorrTicket!=='')
        ?' - TICKET N\xB0 '+idCorrTicket:'';
    $(idDivDeposito+" .spnTicketDepositoMARD_Rec").html(html);
}

function imprimirPlanillasDepositoMARD_Rec(){
    var idsTickets = $("#txtHIdsTicketsMARD_Rec").val();
    if(idsTickets.length ===0){
        setMensaje("#mensajeMARD_Rec","NO SE PUEDE IMPRIMIR PLANILLAS, NO EXISTE RECAUDACI\xD3N MARCADA PARA DEP\xD3SITO", MSG.FRACASO);
    }else{
        $.download('generarPlanillasDepositoCajero.htm','filename=reporte&format=pdf&idsTickets=' + idsTickets,"btnImprimirMARD_Rec","mensajeMARD_Rec",
        "GENERANDO PLANILLAS DE DEP\xD3SITO. ESPERE POR FAVOR ...","PLANILLAS DE DEP\xD3SITO GENERADO CORRECTAMENTE","OCURRI\xD3 UN ERROR AL GENERAR PLANILLAS DE DEP\xD3SITO");
    }       
}

function mostrarDetallesChequeMARD_Rec(fecRecaudacion){
    $("#txtHFechaRecaudacionMARD_Rec").val(fecRecaudacion);
    $("#dialog-ChequesMARD_Rec").dialog('open');
}

function mostrarDetallesTarjetaMARD_Rec(fecRecaudacion, idTarjeta){
    $("#txtHFechaRecaudacionMARD_Rec").val(fecRecaudacion);
    $("#txtHIdTarjetaMARD_Rec").val(idTarjeta);
    $("#dialog-TarjetasElectronicasMARD_Rec").dialog('open');
}

function crearDialogosDetallesMARD_Rec(){
    crearDialogoChequesMARD_Rec();
    crearDialogoTarjetasMARD_Rec();
}

function crearDialogoChequesMARD_Rec(){
    crearDialog({
        div: "#dialog-ChequesMARD_Rec",
        escape: true,
        titulo: "DETALLES DE CHEQUES RECAUDADOS",
        funcionOpen: function(){
            obtenerDetallesRecaudacionChequeMARD_Rec();
        },
        ancho: 700,
        alto: 460,
        mostrarBotonClose: true,
        botones: [
            {
                text: "CERRAR",
                click: function() {
                    $("#dialog-ChequesMARD_Rec").dialog("close");
                }
            }]
    });
}

function crearDialogoTarjetasMARD_Rec(){
    crearDialog({
        div: "#dialog-TarjetasElectronicasMARD_Rec",
        escape: true,
        titulo: "DETALLES DE OPERACIONES CON TARJETA",
        funcionOpen: function(){
            obtenerDetallesRecaudacionTarjetaMARD_Rec();
        },
        ancho: 500,
        alto: 460,
        mostrarBotonClose: true,
        botones: [
            {
                text: "CERRAR",
                click: function() {
                    $("#dialog-TarjetasElectronicasMARD_Rec").dialog("close");
                }
            }]
    });
}

function obtenerDetallesRecaudacionChequeMARD_Rec(){
    var fechaRecaudacion = $.trim($("#txtHFechaRecaudacionMARD_Rec").val());
    ajaxGeneral("obtenerRecaudacionChequeDeposito.htm", {
        fechaRecaudacion: fechaRecaudacion
    },
    function() {
        setMensaje("#mensajeMARD_Rec", "OBTENIENDO DETALLES DE LA RECAUDACI\xD3n POR CHEQUE DEL D\xCDA "+fechaRecaudacion+". ESPERE POR FAVOR ...", MSG.INFO);
        $("#tbListaChequesMARD_Rec").clearGridData();
        setMensaje("#mensajeChequeMARD_Rec", "", MSG.INFO);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    setMensaje("#mensajeChequeMARD_Rec", mensaje, MSG.INFO2);
                    var datare = JSON.parse(data);
                    llenarTablaChequesMARD_Rec(datare);
                    indicarDiferenciasChequesMARD_Rec();
                }, function(mensaje) {
                    setMensaje("#mensajeChequeMARD_Rec", mensaje, MSG.FRACASO);
                }, function(mensaje) {
                    setMensaje("#mensajeChequeMARD_Rec", mensaje, MSG.EXCEPTION);                        
        });
    }, function() {
    }, function() {
        setMensaje("#mensajeMARD_Rec", "", MSG.INFO);
    });
}

function obtenerDetallesRecaudacionTarjetaMARD_Rec(){
    var fechaRecaudacion = $.trim($("#txtHFechaRecaudacionMARD_Rec").val());
    var idTarjeta = $.trim($("#txtHIdTarjetaMARD_Rec").val());
    ajaxGeneral("obtenerRecaudacionTarjetaDeposito.htm", {
        fechaRecaudacion: fechaRecaudacion,
        idTarjeta: idTarjeta
    },
    function() {
        setMensaje("#mensajeMARD_Rec", "OBTENIENDO DETALLES DE LA RECAUDACI\xD3n POR TARJETA DEL D\xCDA "+fechaRecaudacion+". ESPERE POR FAVOR ...", MSG.INFO);
        $("#tbListaTarjetasMARD_Rec").clearGridData();
        setMensaje("#mensajeTarjetaMARD_Rec", "", MSG.INFO);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    setMensaje("#mensajeTarjetaMARD_Rec", mensaje, MSG.INFO2);
                    var datare = JSON.parse(data);
                    llenarTablaTarjetasMARD_Rec(datare);
                }, function(mensaje) {
                    setMensaje("#mensajeTarjetaMARD_Rec", mensaje, MSG.FRACASO);
                }, function(mensaje) {
                    setMensaje("#mensajeTarjetaMARD_Rec", mensaje, MSG.EXCEPTION);                        
        });
    }, function() {
    }, function() {
        setMensaje("#mensajeMARD_Rec", "", MSG.INFO);
    });
}

function crearTablasDetallesMARD_Rec(){
    crearTablaChequeMARD_Rec();
    crearTablaTarjetaMARD_Rec();
}

function crearTablaChequeMARD_Rec(){
    $("#tbListaChequesMARD_Rec").jqGrid({
        datatype: "local",
        height: 220,
        width: 650,
        rowNum: 10,
        rowList: [10, 20],
        colNames: ['Ticket Pago','Cod. Cheque Generado','Cod. Cheque', 'Banco','Monto Cheque', 'Monto Pago', 'Diferencia'],
        colModel: [
            {name: 'idCorrTicket',index: 'idCorrTicket', width: 4, align: 'center', key: true},
            {name: 'codChequeGenerado',index: 'codChequeGenerado',width: 4,align: 'center'},
            {name: 'codigoCheque',index: 'codigoCheque',width: 4,align: 'center'},
            {name: 'descBanco',index: 'descBanco', width: 12,align: 'left'},
            {name: 'montoCheque',index: 'montoCheque',width: 4,align: 'right', formatter:'number'},
            {name: 'montoTicket',index: 'montoTicket',width: 4,align: 'right', formatter:'number'},
            {name: 'diferenciaCheque',index: 'diferenciaCheque',width: 4,align: 'right', formatter:'number'}
        ],
        pager: "#pTbListaChequesMARD_Rec",
        viewrecords: true,
        hidegrid: false,
        caption: "LISTA DE CHEQUES"
    });
    $.addFuncBuscar("#tbListaChequesMARD_Rec");
}

function crearTablaTarjetaMARD_Rec(){
    $("#tbListaTarjetasMARD_Rec").jqGrid({
        datatype: "local",
        height: 220,
        width: 450,
        rowNum: 10,
        rowList: [10, 20],
        colNames: ['Num Oper. POS','Suministros','Tickets Pagos', 'Monto'],
        colModel: [
            {name: 'numeroOperacionPos',index: 'numeroOperacionPos', width: 4, align: 'center', key: true},
            {name: 'suministros',index: 'suministros',width: 4,align: 'center'},
            {name: 'ticketsPagos',index: 'ticketsPagos',width: 4,align: 'center'},
            {name: 'monto',index: 'monto',width: 4,align: 'right', formatter:'number'}
        ],
        pager: "#pTbListaTarjetasMARD_Rec",
        viewrecords: true,
        hidegrid: false,
        caption: "LISTA DE OPERACIONES CON TARJETA"
    });
    $.addFuncBuscar("#tbListaTarjetasMARD_Rec");
}

function llenarTablaChequesMARD_Rec(cheques){
    $("#tbListaChequesMARD_Rec").jqGrid('setGridParam',{
        data: cheques
    });
    $("#tbListaChequesMARD_Rec").trigger('reloadGrid');
}

function llenarTablaTarjetasMARD_Rec(operaciones){
    $("#tbListaTarjetasMARD_Rec").jqGrid('setGridParam',{
        data: operaciones
    });
    $("#tbListaTarjetasMARD_Rec").trigger('reloadGrid');
}

function indicarDiferenciasChequesMARD_Rec(){
    var listCheques = $("#tbListaChequesMARD_Rec").getGridParam('data');
    var cheque;
    for(var i in listCheques){
        cheque = listCheques[i];
        if(cheque.diferenciaCheque>0){//Pintar verde
            $("#tbListaChequesMARD_Rec").setCell(cheque.idCorrTicket, 'diferenciaCheque', cheque.diferenciaCheque, {color: 'green', 'font-weight':'bold'});
        }else if(cheque.diferenciaCheque < 0){//Pintar rojo
            $("#tbListaChequesMARD_Rec").setCell(cheque.idCorrTicket, 'diferenciaCheque', cheque.diferenciaCheque, {color: 'red', 'font-weight':'bold'});
        }
    }
}

function marcarCheckSoloEfectivoMARD_Rec(modo){
    if(modo){
        setMensaje("#mensajeMARD_Rec", "S\xD3LO SE CARGAR\xC1 LO RECAUDADO POR TIPO DE PAGO DINERO EN EFECTIVO. EN CASO EXISTAN PAGOS MIXTOS NO SER\xC1N CONSIDERADOS", MSG.INFO);
    }else{
        setMensaje("#mensajeMARD_Rec", "SE CARGAR\xC1 LO RECAUDADO POR TODOS LOS TIPO DE PAGO EFECTUADOS (ENTREGA TOTAL)", MSG.INFO);
    }
}

function obtenerRecaudacionPendienteDepositoMARD_Rec(){
    var exito = false;
    var soloEfectivo = valch("#chkSoloEfectivoMARD_Rec");
    mdch("#chkHSoloEfectivoMARD_Rec", soloEfectivo);
    ajaxGeneral("obtenerRecaudacionPendienteDeposito.htm", {
        soloEfectivo: soloEfectivo
    },
    function() {
        $("#btnContinuarMARD_Rec").blur();        
        setMensaje("#mensajeMARD_Rec", "OBTENIENDO RECAUDACI\xD3N PENDIENTE A DEPOSITAR. ESPERE POR FAVOR...", MSG.INFO);            
        borrarTablasDetalleMARD_Rec();
        habilitarCompBusqMARD_Rec(false);
        habilitarBotonesPrincMARD_Rec(false);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    setMensaje("#mensajeMARD_Rec", mensaje, MSG.INFO);
                    lRecPendiente  = JSON.parse(data);
                    crearTablasRecaudacionDepositosMARD_Rec();
                    crearBotonesUIMARD_Rec();
                    habilitarCajasBillMonMARD_Rec("", false);
                    habilitarBotonesVerDetallesMARD_Rec("", false);
                    eventCajaBilletesMARD_Rec();
                    eventBotonTicketDepositoMARD_Rec();
                    eventoSalgoSgteCajasMARD_Rec();
                    exito = true;  
                    flagPendienteMarcacionMARD_Rec = true;
                }, function(mensaje) {
                    setMensaje("#mensajeMARD_Rec", mensaje, MSG.FRACASO);
                }, function(mensaje) {
                    setMensaje("#mensajeMARD_Rec", mensaje, MSG.EXCEPTION);                        
        });
    }, function() {
    }, function() {
        habilitarCompBusqMARD_Rec(true);
        adcoui("#btnMarcarRecaudacionMARD_Rec", exito);
        adcoui("#btnImprimirMARD_Rec", false);
        if(exito){
            $("#divTablasRecPendientesDepMARD_Rec input").first().focus();
        }else{
            $("#chkSoloEfectivoMARD_Rec").focus();
        }
    });
}

function borrarTablasDetalleMARD_Rec(){
    $("#divTablasRecPendientesDepMARD_Rec").html("");
}

function habilitarCompBusqMARD_Rec(modo){
    adco("#chkSoloEfectivoMARD_Rec", modo);
    adcoui("#btnContinuarMARD_Rec", modo);
}

function habilitarBotonesPrincMARD_Rec(modo){
    adcoui("#btnMarcarRecaudacionMARD_Rec", modo);
    adcoui("#btnImprimirMARD_Rec", modo);
}
