var var_numInscripPCM_CM;
function inicia_cmed_pruebaContrastacionMasivo(fechaActual) {
    $("#btnCalcResPCM_CM").click(function(){
        CalcularResultadoPCM_CM();
    });
    $("#btnGuardarPCM_CM").click(function(){
        evaluarPruebaContrastacionPCM_CM();
    });
    $("#btnImprimirPCM_CM").click(function(){
        generarActaContrastacionReportePCM_CM();
    });
    $("#btnCancelarPCM_CM").click(function(){
        $("#dialog-cerrar_GPCM_CM").dialog('open');
    });
     crearDialogMensajeConfirmacion("#dialog-cerrar_GPCM_CM", null, function(){
        cerrarPestania();
    }, null, "&#191; DESEA CERRAR LA VENTA DE PRUEBAS DE CONTRACION MASIVO ?");
    crearDialogMensajeConfirmacion("#dialog-GnrPruebaContr_GPCM_CM", null,
        function(){
            guardarPruebaContrastacionPCM_CM(); 
            $("#dialog-GnrPruebaContr_GPCM_CM").dialog('close');
        }, null, "&#191; Est\u00E1 Seguro de Guardar la Prueba de Contrastaci\u00F3n ?",null,null);
    //####################### READY ####################
    $("#btnBuscarPCM_CM").button();
    $("#btnBusqAvanzadaPCM_CM").button();
    $("#btnGuardarPCM_CM").button();
    $("#btnCalcResPCM_CM").button();
    $("#btnCancelarPCM_CM").button();
    $("#btnImprimirPCM_CM").button();
    estilizaBoton("#btnBuscarPCM_CM", BTN.BUSCAR);
    estilizaBoton("#btnBusqAvanzadaPCM_CM", BTN.BUSCAR);
    estilizaBoton("#btnGuardarPCM_CM", BTN.GUARDAR);
    estilizaBoton("#btnCalcResPCM_CM", BTN.GENERAR);
    estilizaBoton("#btnCancelarPCM_CM", BTN.CANCELAR);
    estilizaBoton("#btnImprimirPCM_CM", BTN.IMPRIMIR);
    //#################################################
    saltoSiguiente("#txtCodMedidorPCM_CM", "#btnBuscarPCM_CM");
    saltoSiguiente("#txtVolInicioPCM_CM", "#txtVolFinPCM_CM");
    saltoSiguiente("#txtVolFinPCM_CM", "#txtFechaPCM_CM");
    saltoSiguiente("#txtFechaPCM_CM", "#txtHoraInicioPCM_CM");
    saltoSiguiente("#txtHoraInicioPCM_CM", "#txtHoraFinPCM_CM",null,null,function(){
            validaHora($("#txtHoraInicioPCM_CM"),$("#txtHoraInicioPCM_CM").val(),"#txtFormatoHF");
    });
    saltoSiguiente("#txtHoraFinPCM_CM", "#txtIdNormaCaudalContrastacionPCM_CM",null,null,function(){
        if(validaHora($("#txtHoraFinPCM_CM"),$("#txtHoraFinPCM_CM").val(),"#txtFormatoHF"))validarHorasPCM_CM();
    });
    
    //===================================================
    saltoSiguiente("#txtP1PCM_CM", "#txtT1PCM_CM");
    saltoSiguiente("#txtT1PCM_CM", "#txtM1PCM_CM");
    saltoSiguiente("#txtM1PCM_CM", "#txtP2PCM_CM");
    saltoSiguiente("#txtP2PCM_CM", "#txtT2PCM_CM");
    saltoSiguiente("#txtT2PCM_CM", "#txtM2PCM_CM");
    saltoSiguiente("#txtM2PCM_CM", "#txtP3PCM_CM");
    saltoSiguiente("#txtP3PCM_CM", "#txtT3PCM_CM");
    saltoSiguiente("#txtT3PCM_CM", "#txtM3PCM_CM");
    saltoSiguiente("#txtM3PCM_CM", "#txtP4PCM_CM");
    saltoSiguiente("#txtP4PCM_CM", "#txtT4PCM_CM");
    saltoSiguiente("#txtT4PCM_CM", "#txtM4PCM_CM");
    saltoSiguiente("#txtM4PCM_CM", "#txtP5PCM_CM");
    saltoSiguiente("#txtP5PCM_CM", "#txtT5PCM_CM");
    saltoSiguiente("#txtT5PCM_CM", "#txtM5PCM_CM");
    saltoSiguiente("#txtM5PCM_CM", "#txtM6PCM_CM");
    saltoSiguiente("#txtM6PCM_CM", "#btnCalcResPCM_CM");
    saltoSiguiente("#txtObsPCM_CM", "#chkManipuladoPCM_CM");
    saltoSiguiente("#chkManipuladoPCM_CM", "#btnGuardarPCM_CM");
    //===================================================
    //#################################################
    $("#txtHoraInicioPCM_CM").mask("Hn:Nn xy");
    $("#txtHoraFinPCM_CM").mask("Hn:Nn xy");
    $("#f1PCM_CM").validate({
        rules:{
            txtFechaPCM_CM:{
                dateITA: true
            }
        },
        messages:{
            txtFechaPCM_CM: "Fecha Invalida"
        }
    });
    $( "#txtFechaPCM_CM" ).datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function(dateText, inst){
            $("#txtFechaPCM_CM").valid();
            $("#txtHoraInicioPCM_CM").focus();
        }
    });
    $("#txtHoraInicioPC").keypress(function(event){
        if(event.which===13 || event.keyCode===9){
            if(validaHora(this,this.value,"#txtFormatoHI")){
                $("#txtHoraFinPC").attr('disabled', false);
                $("#txtHoraFinPC").focus();
            }else{
                $("#txtHoraInicioPC").focus();
                $("#txtHoraFinPC").attr('disabled', true);
            }
            return false;
        }
    });
    $("#txtHoraInicioPC").blur(function(event){
        if(validaHora(this,this.value,"#txtFormatoHI")){
            $("#txtHoraFinPC").attr('disabled', false);
            $("#txtHoraFinPC").focus();
        }else{
            $("#txtHoraInicioPC").focus();
            $("#txtHoraFinPC").attr('disabled', true);
        }
    });
    $("#btnBuscarPCM_CM").click(function(){
        $("#btnBuscarPCM_CM").blur();
        buscarMedidorConUltimoMovimiento($("#txtCodMedidorPCM_CM").val(),$("#divPadrePCM_CM"));
    });
    adcoui("#btnBuscarPCM_CM", false);
    $("#txtCodMedidorPCM_CM").keyup(function(event){
        if($("#txtCodMedidorPCM_CM").val().length>=4){
            adcoui("#btnBuscarPCM_CM", true);
        }
        else{
            adcoui("#btnBuscarPCM_CM", false);
        }
    });
    habilita_deshabilita_componentes_PCM_CM(false);
}
function cargaListasVistaPruebaContrastacionMasiva(listaTipoConstr, listaLugarContrastacion, listaOperador,listaResultado,listaMapre,listaMacro,listaNormaCaudalContrastacion){    
    cargaDataAutoComp(listaTipoConstr, "#txtIdTipoContPCM_CM", "#txtDescTipoContPCM_CM", "#txtIdOperadorPCM_CM",null,null, "205");
    cargaDataAutoComp(listaOperador, "#txtIdOperadorPCM_CM", "#txtDescOperadorPCM_CM", "#txtVolInicioPCM_CM", null,null, "600");
    cargaDataAutoComp(listaResultado, "#txtIdResultadoPCM_CM", "#txtDescResultadoPCM_CM", "#txtIdMaprePCM_CM", null,null, "302");
    cargaDataAutoComp(listaMapre, "#txtIdMaprePCM_CM", "#txtDescMaprePCM_CM", "#txtIdMacroPCM_CM",null, null, "303");
    cargaDataAutoComp(listaLugarContrastacion, "#txtIdLugarCtratcPCM_CM", "#txtDescLugarCtratcPCM_CM", "#txtIdMaprePCM_CM", null,null, "204");
    cargaDataAutoComp(listaMacro, "#txtIdMacroPCM_CM", "#txtDescMacroPCM_CM", "#txtObsPCM_CM", null,null, "304");
    cargaDataAutoComp(listaNormaCaudalContrastacion, "#txtIdNormaCaudalContrastacionPCM_CM", "#txtDescNormaCaudalContrastacionPCM_CM", "#txtP2", function(idNorma){
        escogeNormaCaudalesCOntrastacionPCM_CM(idNorma);
    },null, "703");
}
function validarHorasPCM_CM(){    
    var horaIni = $.trim($("#txtHoraInicioPCM_CM").val()).toUpperCase().split(":");
    var horaFin = $.trim($("#txtHoraFinPCM_CM").val()).toUpperCase().split(":");
    var hhIni = parseInt(horaIni[0],10);
    var mmIni = parseInt(horaIni[1],10);
    var hhFin = parseInt(horaFin[0],10);
    var mmFin = parseInt(horaFin[1],10);        
    var amPmIni = $.trim($("#txtHoraInicioPCM_CM").val()).toUpperCase().split(" ")[1];
    var amPmFin = $.trim($("#txtHoraFinPCM_CM").val()).toUpperCase().split(" ")[1];        
    if((hhFin>=hhIni) &&((amPmFin===amPmIni) || (amPmFin==="PM"))){
        if(hhFin===hhIni){
            if(mmFin<=mmIni){                    
                $("#id_msg_PCM_CM").html("<span class='lbFracaso'>HORA DE INICIO NO PUEDE SER MAYOR A HORA DE FIN</span>");
            }else{
                $("#txtVolInicioPCM_CM").focus();
                $("#id_msg_PCM_CM").html("<span class='lbinfo'>Los Campos con Asterisco(*) son Obligatorios</span>");
            }
        }else{
            $("#txtP1M_CM").focus();
            $("#id_msg_PCM_CM").html("<span class='lbinfo'>Los Campos con Asterisco(*) son Obligatorios</span>");
        }
    }else{
        if((amPmFin==="PM" && amPmIni==="AM")){
            $("#id_msg_PCM_CM").html("<span class='lbinfo'>Los Campos con Asterisco(*) son Obligatorios</span>");
            $("#txtVolInicioPCM_CM").focus();
        }else{
            $("#id_msg_PCM_CM").html("<span class='lbFracaso'>HORA DE INICIO NO PUEDE SER MAYOR A HORA DE FIN</span>");
        }            
    }        
}
function escogeNormaCaudalesCOntrastacionPCM_CM(idNorma){
    var idDiametroMedidor = $("#idDiametroMedMov_PCM_CM").val();
    var caudalPermanente;
    var caudalTransicion;
    var caudalMinimo;
    var isNORMA_005_3_2011 = false;
    switch(idDiametroMedidor){
        case TIPODIAMETRO.DIAMETRO_MEDIA_PULGADA:
            if(idNorma===NORMACAUDALCONTRASTACION.NORMA_005_3_2011){
                isNORMA_005_3_2011 = true;
                caudalPermanente = QPERMANENTE.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_2011_MEDIA_PULGADA;
            }else{
                caudalPermanente = QPERMANENTE.NORMA_005_3_1996_MEDIA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_1996_MEDIA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_1996_MEDIA_PULGADA;
            }
            break;
        case TIPODIAMETRO.DIAMETRO_TRES_CUARTOS_PULGADA:
            if(idNorma===NORMACAUDALCONTRASTACION.NORMA_005_3_2011){  // PARA 3/4" NO PASARON CAUDALES EN NORMA 2011. CAMBIAR CUANDO YA SE TENGAN LOS CAUDALES.
                isNORMA_005_3_2011 = true;
                caudalPermanente = QPERMANENTE.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_2011_MEDIA_PULGADA;
            }else{
                caudalPermanente = QPERMANENTE.NORMA_005_3_1996_TRES_CUARTOS_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_1996_TRES_CUARTOS_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_1996_TRES_CUARTOS_PULGADA;
            }
            break;
        case TIPODIAMETRO.DIAMETRO_UNA_PULGADA:
            if(idNorma===NORMACAUDALCONTRASTACION.NORMA_005_3_2011){ // PARA 1" NO PASARON CAUDALES EN NORMA 2011. CAMBIAR CUANDO YA SE TENGAN LOS CAUDALES.
                isNORMA_005_3_2011 = true;
                caudalPermanente = QPERMANENTE.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_2011_MEDIA_PULGADA;
            }else{
                caudalPermanente = QPERMANENTE.NORMA_005_3_1996_UNA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_1996_UNA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_1996_UNA_PULGADA;
            }
            break;
        case TIPODIAMETRO.DIAMETRO_UNA_Y_MEDIA_PULGADA:
        case TIPODIAMETRO.DIAMETRO_DOS_PULGADAS:
            if(idNorma===NORMACAUDALCONTRASTACION.NORMA_005_3_2011){ // PARA 1y1/2" y 2" NO PASARON CAUDALES EN NORMA 2011. CAMBIAR CUANDO YA SE TENGAN LOS CAUDALES.
                isNORMA_005_3_2011 = true;
                caudalPermanente = QPERMANENTE.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_2011_MEDIA_PULGADA;
            }else{// PARA 1y1/2" y 2" NO PASARON CAUDALES EN NORMA 1996. CAMBIAR CUANDO YA SE TENGAN LOS CAUDALES.
                caudalPermanente = QPERMANENTE.NORMA_005_3_1996_UNA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_1996_UNA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_1996_UNA_PULGADA;
            }
            break;
    }
    if(isNORMA_005_3_2011){
        $("#txtT6PCM_CM").removeClass("txtpcobd");
        $("#txtT6PCM_CM").addClass("txtpcob");
        $("#txtT6PCM_CM").attr('disabled',false);
        saltoSiguiente("#txtT5PCM_CM", "#txtT6PCM_CM");
        saltoSiguiente("#txtT6PCM_CM", "#txtM5PCM_CM");
        $("#txtP1PCM_CM").attr('disabled', false);
        $("#txtT1PCM_CM").attr('disabled', false);
        $("#txtM1PCM_CM").attr('disabled', false);
    }else{
        $("#txtT6PCM_CM").removeClass("txtpcob");
        $("#txtT6PCM_CM").addClass("txtpcobd");
        saltoSiguiente("#txtT5PCM_CM", "#txtM5PCM_CM");
        $("#txtT6PCM_CM").attr('disabled',true);
        $("#txtP1PCM_CM").attr('disabled', true);
        $("#txtT1PCM_CM").attr('disabled', true);
        $("#txtM1PCM_CM").attr('disabled', true);
    }
    $("#txtP1PCM_CM").val(caudalPermanente);
    $("#txtT1PCM_CM").val(caudalTransicion);
    $("#txtM1PCM_CM").val(caudalMinimo);
    $("#txtP2PCM_CM").focus();
}
function habilita_deshabilita_componentes_PCM_CM(valor){
    adco("#txtIdTipoContPCM_CM", valor);
    adco("#txtIdOperadorPCM_CM", valor);
    adco("#txtVolInicioPCM_CM", valor);
    adco("#txtVolFinPCM_CM", valor);
    adco("#txtFechaPCM_CM", valor);
    adco("#txtHoraInicioPCM_CM", valor);
    adco("#txtHoraFinPCM_CM", valor);
    adco("#txtIdNormaCaudalContrastacionPCM_CM", valor);
    adco("#txtIdResultadoPCM_CM", valor);
    adco("#txtIdLugarCtratcPCM_CM", valor);
    adco("#txtIdMaprePCM_CM", valor);
    adco("#txtIdMacroPCM_CM", valor);
    adco("#txtObsPCM_CM", valor);
    adco("#txtP1PCM_CM", valor);
    adco("#txtP2PCM_CM", valor);
    adco("#txtP3PCM_CM", valor);
    adco("#txtP4PCM_CM", valor);
    adco("#txtP5PCM_CM", valor);
    adco("#txtT1PCM_CM", valor);
    adco("#txtT2PCM_CM", valor);
    adco("#txtT3PCM_CM", valor);
    adco("#txtT4PCM_CM", valor);
    adco("#txtT5PCM_CM", valor);
    adco("#txtM1PCM_CM", valor);
    adco("#txtM2PCM_CM", valor);
    adco("#txtM3PCM_CM", valor);
    adco("#txtM4PCM_CM", valor);
    adco("#txtM5PCM_CM", valor);
    adco("#txtM6PCM_CM", valor);
    adco("#chkManipuladoPCM_CM", valor);
    adcoui("#btnCalcResPCM_CM", valor);
    adcoui("#btnGuardarPCM_CM", valor);
    adcoui("#btnImprimirPCM_CM", valor);
}

function buscarMedidorConUltimoMovimiento(medidorBuscado,contenedor){
    if(medidorBuscado.length<4){
        setMensaje("#id_msg_PCM_CM", "LA CANTIDAD MINIMA DE DIGITOS DEL C&Oacute;DIGO DEL MEDIDOR ES 4", 1);
        return;
    }    
    var dataPost = {
        id:medidorBuscado
    };
    ajaxGeneral("cargarMedidorConUltimoMovimiento.htm",dataPost, 
        function(){
            bloqueaContenedor(contenedor);
            limpiarDatosHeadPCM_CM();
            adcoui("#btnBuscarPCM_CM", false);
            habilita_deshabilita_componentes_PCM_CM(false);
            var_numInscripPCM_CM ="";
            setMensaje("#id_msg_PCM_CM", "BUSCANDO ... ", 1);
        },
        function(datar){
            ejecutarSuccessDefault(datar, function(mensaje,datare){
                var datar=JSON.parse(datare);                
                $("#id_msg_PCM_CM").html(mensaje);                
                $("#idMePCM_CM").val(datar.idMedidor);
                var sumi_titular ="";
                if(datar.numInscripcion!==-1){
                    var_numInscripPCM_CM = datar.numInscripcion;
                    sumi_titular = datar.numInscripcion+" / "+datar.titular;
                }else{
                    sumi_titular = datar.titular
                }
                
                $("#numInscripPCM_CM").val(sumi_titular);
                
                $("#estadoMedidorPCM_CM").val(datar.idEstadoMedidor+" - "+datar.descEstadoMedidor);
                $("#direccionMedidorPCM_CM").val(datar.direccion);
                $("#numMovimientosPCM_CM").val(datar.cantMovimientos+" MOVIMIENTO(S)");
                $("#numPruebasPCM_CM").val(datar.cantPruebas+" PRUEBA(S)");
                $("#idDiametroMedMov_PCM_CM").val(datar.idDiametro);                
                if(datar.tieneMovimientos){
                    var ultMov=datar.ultimoMovimiento;
                    $("#numUltMovPCM_CM").val(ultMov.numMovimiento);
                    $("#motivoUltMovPCM_CM").val(ultMov.idMotivo);
                    $("#tipoUltMovPCM_CM").val(ultMov.idTipoMovimiento+" - "+ultMov.descTipoMovimiento);
                    $("#proyectoUltMovPCM_CM").val(ultMov.proyecto);
                    $("#fecUltMovPCM_CM").val(ultMov.fecha);
                    $("#descartadoUltMovPCM_CM").attr("checked",ultMov.descartado);                    
                    $("#numMovPCM_CM").val(ultMov.numMovimiento);
                    $("#numPruebaPCM_CM").val("Por Generar");                    
                    habilita_deshabilita_componentes_PCM_CM(true);
                    if(ultMov.idTipoMovimiento==="002"){
                        $("#chkSegundaPruebaPCM_CM").attr("checked",true);
                    }else{
                        $("#chkSegundaPruebaPCM_CM").attr("checked",false);
                    }
                    consultaErrorMedidorPruebaContrastacionPCM_CM(medidorBuscado);
                    adcoui("#btnImprimirPCM_CM", false);
                    adco("#txtIdResultadoPCM_CM",false);
                    $("#txtIdTipoContPCM_CM").focus();
                }else{
                    $("#txtCodMedidorPCM_CM").focus();
                }
            }, function(mensaje){
                $("#id_msg_PCM_CM").html(mensaje);
            }, function(mensaje){
                $("#id_msg_PCM_CM").html(mensaje);
            });    
        }, function(){
            adcoui("#btnBuscarPCM_CM", true);
            desbloqueaContenedor(contenedor);
        },  function(){
            adcoui("#btnBuscarPCM_CM", true);
            desbloqueaContenedor(contenedor);
        },true);
      
}
function limpiarDatosHeadPCM_CM(){
    $("#idMePCM_CM").val("");
    $("#numInscripPCM_CM").val("");
    $("#estadoMedidorPCM_CM").val("");
    $("#direccionMedidorPCM_CM").val("");
    $("#numMovimientosPCM_CM").val("");
    $("#numPruebasPCM_CM").val("");
    $("#numUltMovPCM_CM").val("");
    $("#motivoUltMovPCM_CM").val("");
    $("#tipoUltMovPCM_CM").val("");
    $("#proyectoUltMovPCM_CM").val("");
    $("#fecUltMovPCM_CM").val("");
    $("#numMovPCM_CM").val("");
    $("#numPruebaPCM_CM").val("");                    
    $("#descartadoUltMovPCM_CM").attr("checked",false);
}
function consultaErrorMedidorPruebaContrastacionPCM_CM(codMedidor){
    ajaxGeneral("consultaERROR.htm", {
        id:codMedidor
    }, function(){},
        function(data){
            try{
                data=JSON.parse(data);
            }catch(ex){
                $("#id_msg_PCM_CM").html(msjErrorJSONData) ;
                return;
            }
            $("#txtP9PCM_CM").val(data[0].txtP9);
            $("#txtT9PCM_CM").val(data[0].txtT9);
            $("#txtM9PCM_CM").val(data[0].txtM9);
        }, function(){}, function(){});
} 
function CalcularResultadoPCM_CM(){
    $("#btnCalcResPCM_CM").button("option","disabled",true);
    $("#msjCalcResPCM_CM").text("");

    if($("#txtP1PCM_CM").val()!=="" & $("#txtP2PCM_CM").val()!=="" & $("#txtP3PCM_CM").val()!=="" & $("#txtP4PCM_CM").val()!=="" & $("#txtP5PCM_CM").val()!==""
        & $("#txtT1PCM_CM").val()!=="" & $("#txtT2PCM_CM").val()!=="" & $("#txtT3PCM_CM").val()!=="" & $("#txtT4PCM_CM").val()!=="" & $("#txtT5PCM_CM").val()!==""
        & $("#txtM1PCM_CM").val()!=="" & $("#txtM2PCM_CM").val()!=="" & $("#txtM3PCM_CM").val()!=="" & $("#txtM4PCM_CM").val()!=="" & $("#txtM5PCM_CM").val()!==""
        & $("#txtM6PCM_CM").val()!==""){
        $("#txtP6PCM_CM").val($("#txtT5PCM_CM").val());
        var idNorma = $("#txtIdNormaCaudalContrastacionPCM_CM").val();
        if(idNorma===NORMACAUDALCONTRASTACION.NORMA_005_3_1996){
            $("#txtT6PCM_CM").val($("#txtM5PCM_CM").val());
        }else{
            if($.trim($("#txtT6PCM_CM").val()).length===0){
                $("#msjCalcResPCM_CM").html("<span class='lbFracaso'>INGRESE LECTURA FINAL AL QTRANSICI&Oacute;N</span>");
                $("#btnCalcResPCM_CM").button("option","disabled",false);
                return;
            }
        }
        ajaxGeneral("calcularPrueba.htm", {
            txtP4:$("#txtP4PCM_CM").val(),
            txtP5:$("#txtP5PCM_CM").val(),
            txtP6:$("#txtP6PCM_CM").val(),
            txtP7:$("#txtP7PCM_CM").val(),
            txtP8:$("#txtP8PCM_CM").val(),
            txtP9:$("#txtP9PCM_CM").val(),
            txtT4:$("#txtT4PCM_CM").val(),
            txtT5:$("#txtT5PCM_CM").val(),
            txtT6:$("#txtT6PCM_CM").val(),
            txtT7:$("#txtT7PCM_CM").val(),
            txtT8:$("#txtT8PCM_CM").val(),
            txtT9:$("#txtT9PCM_CM").val(),
            txtM4:$("#txtM4PCM_CM").val(),
            txtM5:$("#txtM5PCM_CM").val(),
            txtM6:$("#txtM6PCM_CM").val(),
            txtM7:$("#txtM7PCM_CM").val(),
            txtM8:$("#txtM8PCM_CM").val(),
            txtM9:$("#txtM9PCM_CM").val()
        }, function(){},function(data)
        {
            $("#msjCalcResPCM_CM").text("Calculando...");
            try{
                data = JSON.parse(data);
            }catch(ex){
                $("#msjCalcResPCM_CM").html(msjErrorJSONData);
                return;
            }
            $("#txtP7PCM_CM").val(data.txtP7);
            $("#txtP8PCM_CM").val(data.txtP8);
            $("#txtT7PCM_CM").val(data.txtT7);
            $("#txtT8PCM_CM").val(data.txtT8);
            $("#txtM7PCM_CM").val(data.txtM7);
            $("#txtM8PCM_CM").val(data.txtM8);
            asignarValorAC("#txtIdResultadoPCM_CM","#txtDescResultadoPCM_CM",data.cmbResultado);
            $("#txtIdLugarCtratcPCM_CM").focus();
        },
        function(){},
            function()
            {
                $("#btnCalcResPCM_CM").button("option","disabled",false);
                $("#msjCalcResPCM_CM").text("");
                $("#btnCalcResPCM_CM").blur();
            }
            );
    }else{
        $("#msjCalcResPCM_CM").html("<span class='lbFracaso'>Faltan Datos para el C\u00E1lculo</span>");
        $("#btnCalcResPCM_CM").button("option","disabled",false);
    }
    saltoSiguiente("#txtHoraFinPCM_CM","#txtIdNormaCaudalContrastacionPCM_CM");
}
function evaluarPruebaContrastacionPCM_CM(){
    if($("#txtP1PCM_CM").val()!=="" & $("#txtP2PCM_CM").val()!=="" & $("#txtP3PCM_CM").val()!=="" & $("#txtP4PCM_CM").val()!=="" & $("#txtP5PCM_CM").val()!==""
        & $("#txtT1PCM_CM").val()!=="" & $("#txtT2PCM_CM").val()!=="" & $("#txtT3PCM_CM").val()!=="" & $("#txtT4PCM_CM").val()!=="" & $("#txtT5PCM_CM").val()!==""
        & $("#txtM1PCM_CM").val()!=="" & $("#txtM2PCM_CM").val()!=="" & $("#txtM3PCM_CM").val()!=="" & $("#txtM4PCM_CM").val()!=="" & $("#txtM5PCM_CM").val()!==""
        & $("#txtM6PCM_CM").val()!=="" & $("#txtP6PCM_CM").val()!=="" & $("#txtP7PCM_CM").val()!=="" & $("#txtP8PCM_CM").val() !=="" & $("#txtT6PCM_CM").val()!== "" 
        & $("#txtT7PCM_CM").val()!=="" & $("#txtT8PCM_CM").val()!=="" & $("#txtM7PCM_CM").val()!=="" & $("#txtM8PCM_CM").val()!==""){            
        var prueba = [
        {
            id:"#txtHoraInicioPCM_CM",
            descripcion:"HORA_INICIO"
        },

        {
            id:"#txtHoraFinPCM_CM",
            descripcion:"HORA_FIN"
        },

        {
            id:"#txtVolInicioPCM_CM",
            descripcion:"VOL_INICIO"
        },            

        {
            id:"#txtVolFinPCM_CM",
            descripcion:"VOL_FIN"
        },

        {
            id:"#txtIdOperadorPCM_CM",
            descripcion:"OPERADOR"
        },

        {
            id:"#txtFechaPCM_CM",
            descripcion:"FECHA_PRUEBA"
        }
        ];  
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length===0){
            $("#dialog-GnrPruebaContr_GPCM_CM").dialog('open');
        }
        else{
            $('html,body').animate({
                scrollTop:'0px'
            }, 200);
            $("#id_msg_PCM_CM").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }
    }
    else{
        $('html,body').animate({
            scrollTop:'0px'
        }, 200);
        $("#id_msg_PCM_CM").html("<span class='lbFracaso'>CAMPOS FALTANTES PARA EL CALCULO DE LA PRUEBA</span>");
    }
}
function guardarPruebaContrastacionPCM_CM(){        
    var dataPost =  {
        idMed:$("#idMePCM_CM").val(),
        numInscripPC:var_numInscripPCM_CM,
        numPrueba:$("#numPruebaPCM_CM").val(),
        numMovMed:$("#numMovPCM_CM").val(),
        txtFecha:$("#txtFechaPCM_CM").val(),
        txtHoraInicio:$("#txtHoraInicioPCM_CM").val(),
        txtHoraFin:$("#txtHoraFinPCM_CM").val(),
        txtVolInicio:$("#txtVolInicioPCM_CM").val(),
        txtVolFin:$("#txtVolFinPCM_CM").val(),
        txtOperador:$.trim($("#txtIdOperadorPCM_CM").val()),
        chkSegundaPrueba:$("#chkSegundaPruebaPCM_CM").is(":checked")? true: false,
        txtP1:$("#txtP1PCM_CM").val(),
        txtP2:$("#txtP2PCM_CM").val(),
        txtP3:$("#txtP3PCM_CM").val(),
        txtP4:$("#txtP4PCM_CM").val(),
        txtP5:$("#txtP5PCM_CM").val(),
        txtP6:$("#txtP6PCM_CM").val(),
        txtP7:$("#txtP7PCM_CM").val(),
        txtP8:$("#txtP8PCM_CM").val(),
        txtP9:$("#txtP9PCM_CM").val(),
        txtT1:$("#txtT1PCM_CM").val(),
        txtT2:$("#txtT2PCM_CM").val(),
        txtT3:$("#txtT3PCM_CM").val(),
        txtT4:$("#txtT4PCM_CM").val(),
        txtT5:$("#txtT5PCM_CM").val(),
        txtT6:$("#txtT6PCM_CM").val(),
        txtT7:$("#txtT7PCM_CM").val(),
        txtT8:$("#txtT8PCM_CM").val(),
        txtT9:$("#txtT9PCM_CM").val(),
        txtM1:$("#txtM1PCM_CM").val(),
        txtM2:$("#txtM2PCM_CM").val(),
        txtM3:$("#txtM3PCM_CM").val(),
        txtM4:$("#txtM4PCM_CM").val(),
        txtM5:$("#txtM5PCM_CM").val(),
        txtM6:$("#txtM6PCM_CM").val(),
        txtM7:$("#txtM7PCM_CM").val(),
        txtM8:$("#txtM8PCM_CM").val(),
        txtM9:$("#txtM9PCM_CM").val(),
        cmbResultado:$("#txtIdResultadoPCM_CM").val(),
        cmbLugarCtratc:$("#txtIdLugarCtratcPCM_CM").val(),
        cmbMapre:$("#txtIdMaprePCM_CM").val(),
        cmbMacro:$("#txtIdMacroPCM_CM").val(),
        chkManipulado:$("#chkManipuladoPCM_CM").is(":checked")? true: false,
        txtObs:$("#txtObsPCM_CM").val(),
        descartarMedidor : paraDescartarPCM_CM()
    };
    ajaxGeneral("guardarPrueba.htm",dataPost,
        function(){
            $("#btnGuardarPCM_CM").button("option","disabled",true);
        }, 
        function(data){
            ejecutarSuccessDefault(data, 
                function(mensaje, data){
                    $("#id_msg_PCM_CM").html(mensaje);
                    $("#btnImprimirPCM_CM").button("option","disabled",false);
                    $("#numPruebaPCM_CM").val(data);
                    gotoHead();
                }, 
                function(mensaje){
                    $("#id_msg_PCM_CM").html(mensaje);
                    $("#btnGuardarPCM_CM").button("option","disabled",false);
                    $("#btnImprimirPCM_CM").button("option","disabled",true);
                }, 
                function(mensaje){
                    $("#id_msg_PCM_CM").html(mensaje);
                    $("#btnGuardarPCM_CM").button("option","disabled",false);
                    $("#btnImprimirPCM_CM").button("option","disabled",true);
                });
        }, 
        function(){
                    
        }, function(){
                    
        });
}
function paraDescartarPCM_CM(){
    var paraDescartar = false;
    if($("#txtIdResultadoPCM_CM").val()!== TIPORESULTADOPRUEBACONTRASTACION.APROBADO && ($("#txtIdMaprePCM_CM").val()=== TIPOMAPRE.PARACAMBIOKIT ||$("#txtIdMaprePCM_CM").val()=== TIPOMAPRE.DESCARTADOPORDESGASTE)){
        paraDescartar = true;
    }
    return paraDescartar;
}
function generarActaContrastacionReportePCM_CM(){
    $.download('ReporteContrast.htm','filename=reporte&format=pdf&numPruebaC=' + $("#numPruebaPCM_CM").val(),"btnImprimirPCM_CM","id_msg_PCM_CM","GENERANDO REPORTE...","REPORTE GENERADO CORRECTAMENTE");
}