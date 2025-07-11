var flag_mantener_busqueda_PMYO_OPE = false, id_provinciaPMYO_OPE = -1, id_distritoPMYO_OPE = -1, desc_provinciaPMYO_OPE = "", desc_distritoPMYO_OPE = "", id_tipo_programaPMYO_OPE = 0, id_estado_programaPMYO_OPE = 0;
var edicion=false,idCorrInformeTecAutorizacion=null;
function inicializar_OPE_informeTecnicoOperacional() {
    crearComponentesITO_OPE();
    asignarEventosITO_OPE();
}

function crearComponentesITO_OPE() {
    $("#btnBuscarITO_OPE").button();
    $("#btnRegistrarITO_OPE").button();
    $("#btnImprimirITO_OPE").button();
    $("#btnNuevoITO_OPE").button();
    estilizaBoton("#btnBuscarITO_OPE", BTN.BUSCAR);
    estilizaBoton("#btnRegistrarITO_OPE", BTN.GUARDAR);
    estilizaBoton("#btnImprimirITO_OPE", BTN.IMPRIMIR);
    estilizaBoton("#btnNuevoITO_OPE", BTN.NUEVO);
    saltoSiguiente("#txtNumReclamoITO_OPE", "#btnBuscarITO_OPE",'num');
    crearDialogMensajeConfirmacion("#dialog-NuevoITO_OPE", null,
            function() {
                limpiarCamposOpe();
            },
            null, '\u00BFDESEA REALIZAR UN NUEVO INFORME TECNICO OPERACIONAL?',250,150);
    crearDialogMensajeConfirmacion("#dialog-guardarITO_OPE", null,
        function(){
                registrarInformeTecnicoOperacional();
        },null,"&#191; DESEA GUARDAR EL INFORME TECNICO OPERACIONAL?");
    $("#txt_fechaInformeITO_OPE").datepicker({
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        onSelect: function () {
            
        }
    });    
}

function registrarInformeTecnicoOperacional(){
     ajaxGeneral("registrarInformeTecnicoOperacional.htm", {
        numReclamo : $("#txtNumeroReclamoITO_OPE").val(),
        interrupcionAbastecimiento : $("#txtInterrupcionAbastecimientoITO_OPE").is(":checked"),
        reporteInterrupciones: $("#txtReporteInterrupcionesITO_OPE").is(":checked"),
        vpaZona : $("#txtVpaZonaITO_OPE").is(":checked"), 
        vpaOperativo : $("#txtVpaOperativoITO_OPE").is(":checked"), 
        vpaPlanoCurvo : $("#txtVpaPlanoCurvaITO_OPE").is(":checked"), 
        reportePresion: $('#txtReportePresionITO_OPE').val(),
        observaciones: $('#txtObservacionesITO_OPE').val(),
        conclusiones: $('#txtConclusionesITO_OPE').val(),
        fechaInforme:$("#txt_fechaInformeITO_OPE").val(),
        edicion:this.edicion,
        idCorrInformeTecAutorizacion:this.idCorrInformeTecAutorizacion
    }, function(){
        adcoui("#btnRegistrarITO_OPE", false);
        adcoui("#btnImprimirITO_OPE", false);
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(msg,datat){    
                $("#txtHidIdInformeOpe").val(datat);
                $("#mensaITO_OPE").html(msg);
                adcoui("#btnImprimirITO_OPE", true);
            }, function(msg){
                $("#mensaITO_OPE").html(msg);
                adcoui("#btnRegistrarITO_OPE", true);
            },  function(msg){
                $("#mensaITO_OPE").html(msg);
                adcoui("#btnRegistrarITO_OPE", true);
            });        
    }, function(){
        adcoui("#btnRegistrarITO_OPE", true);
    }, function(){},false);
}

function asignarEventosITO_OPE() {
    $("#btnBuscarITO_OPE").click(function () {
       verificarCamposBuscarITO_OPE();
    });
    var mensaje1="NO";
    $("#txtInterrupcionAbastecimientoITO_OPE").click(function () {
        valch('#txtInterrupcionAbastecimientoITO_OPE')===true?mensaje1="SI":mensaje1="NO";
        $("#idInterrupcionAbastecimientoITO_OPE").html(mensaje1);
    });
    $("#txtReporteInterrupcionesITO_OPE").click(function () {
        valch('#txtReporteInterrupcionesITO_OPE')===true?mensaje1="SI":mensaje1="NO";
        $("#idReporteInterrupcionesITO_OPE").html(mensaje1);
    });
    $("#txtVpaZonaITO_OPE").click(function () {
        valch('#txtVpaZonaITO_OPE')===true?mensaje1="SI":mensaje1="NO";
        $("#idVpaZonaITO_OPE").html(mensaje1);
    });
    $("#txtVpaOperativoITO_OPE").click(function () {
        valch('#txtVpaOperativoITO_OPE')===true?mensaje1="SI":mensaje1="NO";
        $("#idVpaOperativoITO_OPE").html(mensaje1);
    });
    $("#txtVpaPlanoCurvaITO_OPE").click(function () {
        valch('#txtVpaPlanoCurvaITO_OPE')===true?mensaje1="SI":mensaje1="NO";
        $("#idVpaPlanoCurvaITO_OPE").html(mensaje1);
    });
    $("#btnRegistrarITO_OPE").click(function(){
         var prueba = [        
        {
            id:"#txtReportePresionITO_OPE",
            descripcion:"REPORTE_PRESION"
        },
        {
            id:"#txtConclusionesITO_OPE",
            descripcion:"CONCLUSIONES"
        },{
            id:"#txtNumeroReclamoITO_OPE",
            descripcion:"NUM_RECLAMO"
        },{
            id:"#txt_fechaInformeITO_OPE",
            descripcion:"FECHA_INFORME"
        }
        ];
        var mensaje = evaluarCamposVaciosITO(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensaITO_OPE").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            $("#dialog-guardarITO_OPE").dialog("open");
        }
    });
    $("#btnImprimirITO_OPE").click(function (){
        imprimirInformeTecnicoOperacional();
    });
      
}
function evaluarCamposVaciosITO(campos){
    var salida ="";
    var faltan = false;
     for(var i in campos){
            salida = salida + evaluarCampoVacioITO(campos[i]);
            if(faltan ===false &&  $.trim(salida).length>0){
                faltan = true;
            }
     }
   var tamanio = salida.split(" ").length;
    if(tamanio >1){
        salida = $.trim(salida);
        salida = replaceAll(salida, " ", "*");
        salida = replaceAll(salida, "*", ", ");
        salida = replaceAll(salida, "_", " ");
    }
    return salida;
}

function evaluarCampoVacioITO(campo){
    if($.trim($(campo.id).val()).length ===0){
        return campo.descripcion+" ";
    }
    return "";
}
function verificarCamposBuscarITO_OPE() {
    var prueba = [
        {
            id: "#txtNumReclamoITO_OPE",
            descripcion: "N&uacute;mero_de_reclamo"
        }
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if ($.trim(mensaje).length !== 0) {
        setMensaje("#mensaITO_OPE", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
    } else {
        var numReclamo = $("#txtNumReclamoITO_OPE").val();
        obtenerInformeTecinicoOperacional_OPE(numReclamo);
    }
}

function obtenerInformeTecinicoOperacional_OPE(numReclamo) {
      ajaxGeneral("obtenerInformeTecnicoOperacional_OPE.htm",
            {
                numReclamo: numReclamo
            }, function () {
        limpiarCamposOpe();
        $("#btnMostrarPMYO_OPE").blur();
        setMensaje("#mensaITO_OPE", "BUSCANDO RECLAMO...", MSG.INFO);
        adcoui("#btnBuscarITO_OPE", false);
        adcoui("#btnNuevoITO_OPE", false);
       // adcoui("#btnRegistrarITO_OPE",false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, data) {
            var datos = JSON.parse(data);
            $("#txtNumeroReclamoITO_OPE").val(datos.numReclamo);
            $("#txtNombreReclamanteITO_OPE").val(datos.nombreReclamante);
            $("#txtMesesReclamadosITO_OPE").val(datos.mesesReclamados);
            $("#txtSuministroITO_OPE").val(datos.suministro);
            $("#txtUbicacionPredioITO_OPE").val(datos.direccionPredio);
            $("#txtHorarioITO_OPE").val(datos.horarioAtencion);
            $("#txtFuenteAbastecimientoITO_OPE").val(datos.pozo);
            if(datos.idCorrInformeTecAutorizacion!==null){
                mdch("#txtInterrupcionAbastecimientoITO_OPE",datos.flagInterrupcionAbastecimiento);(datos.flagInterrupcionAbastecimiento? $("#idInterrupcionAbastecimientoITO_OPE").html("SI"):"");
                mdch("#txtReporteInterrupcionesITO_OPE",datos.flagReporteInterrupciones);(datos.flagReporteInterrupciones? $("#idReporteInterrupcionesITO_OPE").html("SI"):"");
                mdch("#txtVpaZonaITO_OPE",datos.flagVpaZona);(datos.flagVpaZona? $("#idVpaZonaITO_OPE").html("SI"):"");
                mdch("#txtVpaOperativoITO_OPE",datos.flagVpaOperativo);(datos.flagVpaOperativo? $("#idVpaOperativoITO_OPE").html("SI"):"");
                mdch("#txtVpaPlanoCurvaITO_OPE",datos.flagPlanoCurvo);(datos.flagPlanoCurvo? $("#idVpaPlanoCurvaITO_OPE").html("SI"):"");
                $("#txtReportePresionITO_OPE").val(datos.reportePresion);
                $("#txtObservacionesITO_OPE").val(datos.observacion);
                $("#txtConclusionesITO_OPE").val(datos.conclusion);
                $("#txt_fechaInformeITO_OPE").val(datos.fechaInforme); 
                this.edicion=true;
                this.idCorrInformeTecAutorizacion=datos.idCorrInformeTecAutorizacion;
            }else{this.edicion=false;}
            setMensaje("#mensaITO_OPE", msg, MSG.INFO2);
            adcoui("#btnRegistrarITO_OPE", true);
            adcoui("#btnNuevoITO_OPE", true);
            adcoui("#btnImprimirITO_OPE", false);
        }, function (msg) {
            setMensaje("#mensaITO_OPE", msg, MSG.FRACASO);
            adcoui("#btnNuevoITO_OPE", true);
            adcoui("#btnRegistrarITO_OPE", false);
        }, function (msg) {
            setMensaje("#mensaITO_OPE", msg, MSG.EXCEPTION);
            adcoui("#btnImprimirITO_OPE", true);
            adcoui("#btnRegistrarITO_OPE", false);
        });
    }, function () {
    }, function () {
        adcoui("#btnMostrarPMYO_OPE", true);
        adcoui("#btnNuevoITO_OPE", true);
    });
}

function imprimirInformeTecnicoOperacional(){
    var numInforme =parseInt($("#txtHidIdInformeOpe").val()); //   txtNumeroReclamoITO_OPE
    if(numInforme.length===0){
        setMensaje("#mensaRF_Cat", "NO HAY INFORME TECNICO OPERACIONAL QUE IMPRIMIR", 2);
        return;
    }
    $("#mensaRF_Cat").html("");
    $.download('GenerarInformeTecnicoOperacional.htm','filename=reporte&format=pdf&numInforme=' + numInforme,"btnImprimirRF_Cat","mensajeReporteRF_Cat", "GENERANDO INFORME TECNICO","INFORME TECNICO OPERACIONAL GENERADO CORRECTAMENTE","INFORME TECNICO OPERACIONAL");
}

function limpiarCamposOpe(){
    $(".txtLabelITO_OPE").val("");
    $(".textoEtiqueta").html("NO");
    mdch(".checkboxITO_OPE",false);
    adcoui("#btnRegistrarITO_OPE",false);
    adcoui("#btnImprimirITO_OPE",false);
    adcoui("#btnMostrarPMYO_OPE", false);
    adcoui("#btnBuscarITO_OPE",true);
    $("#txtNumReclamoITO_OPE").val("");
    $("#mensaITO_OPE").html("<span class='lbinfo'> INGRESE NUMERO DE RECLAMO </span>");
    $("#txt_fechaInformeITO_OPE").val("");
    
}
function after_ready_OPE_informeTecnicoOperacional() {
    $("#btnNuevoITO_OPE").click(function() {
        $("#dialog-NuevoITO_OPE").dialog('open');
    });
    adcoui("#btnImprimirITO_OPE",false);
    adcoui("#btnRegistrarITO_OPE",false);
}
