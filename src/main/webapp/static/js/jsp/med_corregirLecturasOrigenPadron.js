
function inicializar_med_corregirLecturasOrigenPadron(objPeriodo,listaImpedimentosMedicion,listaObservacionesMedicion){
    crearComponentesCLOP_Med(objPeriodo,listaImpedimentosMedicion,listaObservacionesMedicion);
    asignarEventosCLOP_Med();
    iniciarCLOP_Med();
}

function crearComponentesCLOP_Med(objPeriodo,listaImpedimentosMedicion,listaObservacionesMedicion){
    $("#btnConsultarCLOP_Med").button();
    $("#btnLevantarCLOP_Med").button(); 
    estilizaBoton("#btnConsultarCLOP_Med",BTN.BUSCAR);
    estilizaBoton("#btnLevantarCLOP_Med",BTN.ACEPTAR);
    buscaEscogeSuministro({
        input:'#txtNumInscripcionCLOP_Med',
        btn:'#btnConsultarCLOP_Med'
    });
    $("#txtFechaLevantarCLOP_Med").datepicker({
        showWeek: false,
        firstDay: 1, 
        dateFormat: 'dd/mm/yy', 
        maxDate:$("#fechaActualCLOP_Med").val(), 
        onSelect: function(date) {
            $("#txtFechaLevantarCLOP_Med").focus();
        }
    });
    crearDialogMensajeConfirmacion("#dialog-ConfirmaCorregirLecturaCLOP_Med", function () {
        $('#dialog-ConfirmaCorregirLecturaCLOP_Med').parent().find('.ui-dialog-buttonset button:eq(0)').blur();
    },
        function(){
            levantarCLOP_Med();
        },null,"",700);
    crearPeriodo("#txtMesCLOP_Med", "#txtHPeriodoCLOP_Med", "#txtAnioCLOP_Med", "#txtHPeriodoCLOP_Med", objPeriodo, "#txtNumInscripcionCLOP_Med");
    var listaImpedimentosMedicionTmp = JSON.parse(listaImpedimentosMedicion);
    var listaObservacionesMedicionTmp = JSON.parse(listaObservacionesMedicion);
    var listaImpedimentos= new Array();
    var listaObservaciones= new Array();
    for(var i in listaImpedimentosMedicionTmp){
        listaImpedimentosMedicionTmp[i].descripcion=decodificaHtml(listaImpedimentosMedicionTmp[i].descripcion);
        var ob = new Object();
        ob.id=listaImpedimentosMedicionTmp[i].id;
        ob.descripcion=listaImpedimentosMedicionTmp[i].descripcion;
        listaImpedimentos.push(ob);
    }
    for(var i in listaObservacionesMedicionTmp){
        listaObservacionesMedicionTmp[i].descripcion=decodificaHtml(listaObservacionesMedicionTmp[i].descripcion);
        var ob = new Object();
        ob.id=listaObservacionesMedicionTmp[i].id;
        ob.descripcion=listaObservacionesMedicionTmp[i].descripcion;
        listaObservaciones.push(ob);
    }
    cargaDataAutoComp(listaImpedimentos, "#txtIdImpedimentoCLOP_Med", "#txtDescripcionImpedimentoCLOP_Med", "#txtIdObservacionCLOP_Med");
    cargaDataAutoComp(listaObservaciones, "#txtIdObservacionCLOP_Med", "#txtDescripcionObservacionCLOP_Med", "#btnLevantarCLOP_Med");
}


function verificarDatosCLOP_Med(){
    var compRutaCrit_MTSD = [
    {
        id:"#txtMesCLOP_Med",
        descripcion:"MES"
    },
    {
        id:"#txtAnioCLOP_Med",
        descripcion:"A&Ntilde;O"
    },{
        id:"#txtNumInscripcionCLOP_Med" , 
        descripcion : "NUM_INSCRIPCION"
    }
    ];
    var mensaje = evaluarCamposVacios(compRutaCrit_MTSD);
    if($.trim(mensaje).length!=0){
        setMensaje("#mensajeCLOP_Med","CAMPOS FALTANTES: "+mensaje,3);
        return;
    }
    
    var valida = isNumeric($("#txtNumInscripcionCLOP_Med").val());
    if(valida){
        consultarCLOP_Med();
    }else{
        $("#mensajeCLOP_Med").html("<span class='lbFracaso'>EL N&Uacute;MERO DE INSCRIPCI&Oacute;N SOLO DEBE CONTENER N&Uacute;MEROS</span>");
        $("#txtNumInscripcionCLOP_Med").focus();
    }
}

function asignarEventosCLOP_Med(){
    saltoSiguiente("#txtNumInscripcionCLOP_Med", "#btnConsultarCLOP_Med", 'num');
    saltoSiguiente("#txtFechaLevantarCLOP_Med","#txtNuevaLecturaCLOP_Med");
    saltoSiguiente("#txtNuevaLecturaCLOP_Med","#txtIdImpedimentoCLOP_Med", 'num');
    $("#btnConsultarCLOP_Med").click(function(){
        verificarDatosCLOP_Med();
    });

    $("#btnLevantarCLOP_Med").click(function(){
        var valida = isNumeric($("#txtNuevaLecturaCLOP_Med").val());
        var fecha= $("#txtFechaLevantarCLOP_Med").val();
        var prueba = [
        {
            id:"#txtNuevaLecturaCLOP_Med",
            descripcion:"NUEVA_LECTURA"
        }
        ,
        {
            id:"#txtFechaLevantarCLOP_Med",
            descripcion:"FECHA_NUEVA_LECTURA"
        }
        ];
        var mensaje =  evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeCLOP_Med").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");//"CAMPOS FALTANTES: "+);
        }else{
            if(valida){
                if(fecha.length>0){
                    validandoLecturaCLOP_Med();
                }
                else{
                    $("#mensajeCLOP_Med").html("<span class='lbFracaso'>INGRESE LA NUEVA FECHA DE LECTURA</span>");
                    $("#txtFechaLevantarCLOP_Med").focus();
                }
            }else{
                $("#mensajeCLOP_Med").html("<span class='lbFracaso'>LA NUEVA LECTURA SOLO DEBE CONTENER N&Uacute;MEROS</span>");
                $("#txtNumInscripcionCLOP_Med").focus();
            }
        }

    });
}

function consultarCLOP_Med(){
    var exito = false;
    var data={
        mes:$("#txtMesCLOP_Med").val(),
        anio:$("#txtAnioCLOP_Med").val(),
        numInscripcion:$("#txtNumInscripcionCLOP_Med").val()
    };
    ajaxGeneral("buscarLecturaSuministroPeriodoParaCorregir.htm", data,
        function(){
            $("#btnConsultarCLOP_Med").button('option','disabled',true);
            setMensaje("#mensajeCLOP_Med","BUSCANDO SUMINISTRO EN EL HIST&Oacute;RICO...",1);
            $(".pdCLOP_Med").val("");
            $(".pdLCLOP_Med").val("");
            $(".pdLCLOP_Med").attr("disabled",true);
            $("#btnLevantarCLOP_Med").button('option','disabled',true);
        }, 
        function(datar){
            ejecutarSuccessDefault(datar, 
                function(mensaje, datare){
                    exito = true;
                    var hc = JSON.parse(datare);
                    llenarCamposCLOP_Med(hc);
                    $("#mensajeCLOP_Med").html(mensaje);
                    $("#btnLevantarCLOP_Med").button('option','disabled',false);
                    $(".pdLCLOP_Med").attr("disabled",false);
                    $("#txtFechaLevantarCLOP_Med").focus();
                }, function(mensaje){
                    $("#mensajeCLOP_Med").html(mensaje);
                }, function(mensaje){
                    $("#mensajeCLOP_Med").html(mensaje);
                });
        }, 
        function(a,b,errorThrow){
            $("#mensajeCLOP_Med").html(errorThrow);
        }, 
        function(){
            $("#btnConsultarCLOP_Med").button('option','disabled',false);
            if(!exito){
                $("#txtNumInscripcionCLOP_Med").focus();
            }
        });
}
    
function levantarCLOP_Med(){
    var exito = false;
    
    ajaxGeneral("corregirLecturaOrigenPadron.htm", {
        numHistoricoLectura:$("#txtHNumHistoricoMedidorCLOP_Med").val(), 
        nuevaLectura:$("#txtNuevaLecturaCLOP_Med").val(),
        fechaNuevaLectura:$("#txtFechaLevantarCLOP_Med").val(),
        idImpedimento:$("#txtIdImpedimentoCLOP_Med").val(),
        idObservacion:$("#txtIdObservacionCLOP_Med").val()
    },
    function(){
        $("#btnConsultarCLOP_Med").button('option','disabled',true);
        $("#mensajeCLOP_Med").html("<span class='lbinfo'>CORRIGIENDO LECTURA...</span>");
        $("#btnLevantarCLOP_Med").button('option','disabled',true);
    },
    function(datar){
        ejecutarSuccessDefault(datar
            , function(mensaje, datare){
                exito = true;
                $("#mensajeCLOP_Med").html(mensaje);
                $(".pdLCLOP_Med").attr("disabled",true);
                $("#txtNumInscripcionCLOP_Med").focus();
            }
            , function(mensaje){
                $("#mensajeCLOP_Med").html(mensaje);
            }
            , function(mensaje){
                $("#mensajeCLOP_Med").html(mensaje);
            }
            );
    }, 
    function(a,b,errorThrow){
        $("#mensajeCLOP_Med").html(errorThrow);
    }, 
    function(){
        $("#btnConsultarCLOP_Med").button('option','disabled',false);
        $("#btnLevantarCLOP_Med").button('option','disabled',exito);
    }
    );
}
    
function llenarCamposCLOP_Med(hc){
    $("#txtFechaLecturaHCCLOP_Med").val(hc.fechaLectura);
    $("#txtAplicaGradualidadHCCLOP_Med").val(hc.flagAplicaGradualidad==true?"SI":"NO");
    $("#txtNumMedidorHCCLOP_Med").val(hc.idMedidor);
    $("#txtLecturaHCCLOP_Med").val(hc.lectura);
    $("#txtEsLecturaCriticadaHCCLOP_Med").val(hc.lecturaFlagCriticada==true?"SI":"NO");
    $("#txtEsLecturaFinalHCCLOP_Med").val(hc.lecturaFlagFinal==true?"SI":"NO");
    $("#txtLevantadaCriticaHCCLOP_Med").val(hc.lecturaLevantamientoCritica);
    $("#txtTipoCriticaHCCLOP_Med").val(hc.lecturaTipoCriticaT);
    $("#txtNumInscripcionHCCLOP_Med").val(hc.numInscripcion);
    $("#txtPeriodoHCCLOP_Med").val(hc.periodo);
    $("#txtObservacionHCCLOP_Med").val(hc.tipoObservacion);
    $("#txtHNumHistoricoMedidorCLOP_Med").val(hc.numHistoricoLectura);
    $("#hiddenNombreTitularSuministroHCCLOP_Med").val(hc.nombreTitularSuministro);
    $("#hiddenIdMedidorPeriodoActualCLOP_Med").val(hc.idMedidor);
    $("#hiddenVolumenPromedioSuministroCLOP_Med").val(hc.volumenPromedioSuministro);
    var meAnteriorParaCriticar = hc.meAnteriorParaCriticar;
    if(meAnteriorParaCriticar!== undefined && meAnteriorParaCriticar!== null){
        $("#txtCategoriaHCCLOP_Med").val(meAnteriorParaCriticar.categoriaSuministro);
        $("#txtLecturaAntHCCLOP_Med").val((meAnteriorParaCriticar.lecturaAnterior==-1?"NO TIENE LECTURA":meAnteriorParaCriticar.lecturaAnterior));
        $("#txtRangoMaxAtipicaHCCLOP_Med").val((meAnteriorParaCriticar.limiteSuperiorCriticaAtipica==-1?"":meAnteriorParaCriticar.limiteSuperiorCriticaAtipica));
        $("#hiddenIdMedidorPeriodoAnteriorCLOP_Med").val(meAnteriorParaCriticar.idMedidor);
        $("#hiddenLecturaPeriodoAnteriorCLOP_Med").val(meAnteriorParaCriticar.lecturaAnterior);
        $("#hiddenLimiteSuperiorCriticaAtipicaCLOP_Med").val(meAnteriorParaCriticar.limiteSuperiorCriticaAtipica);
        $("#hiddenLimiteInferiorCriticaArribaDebajoPromedioCLOP_Med").val(meAnteriorParaCriticar.limiteInferiorCriticaArribaDebajoPromedio);
        $("#hiddenLimiteSuperiorCriticaArribaDebajoPromedioCLOP_Med").val(meAnteriorParaCriticar.limiteSuperiorCriticaArribaDebajoPromedio);
    }
}
function validandoLecturaCLOP_Med(){
    var mensajeConfirmacion = "\u00BFDESEA CORREGIR LECTURA AL SUMINISTRO ";
    mensajeConfirmacion += "<span style='font-size:20pt;color:red;'>" + $("#txtNumInscripcionHCCLOP_Med").val() + "</span> - ";
    mensajeConfirmacion += "<span style='font-size:18pt;color:blue;'>" + $("#hiddenNombreTitularSuministroHCCLOP_Med").val() + "</span>";
    
    var idMedidorPeriodoAnterior = $("#hiddenIdMedidorPeriodoAnteriorCLOP_Med").val();
    var idMedidorPeriodoActual = $("#hiddenIdMedidorPeriodoActualCLOP_Med").val();
    var impedimentoLectura = $("#txtIdImpedimentoCLOP_Med").val();
    if(!isNumeric(impedimentoLectura)){//NO TIENE IMPEDIMENTO DE LECTURA
        if(idMedidorPeriodoAnterior === idMedidorPeriodoActual){
            var lecturaPeriodoAnterior = $("#hiddenLecturaPeriodoAnteriorCLOP_Med").val();
            var lecturaPeriodoActual = $("#txtNuevaLecturaCLOP_Med").val();
            if(lecturaPeriodoAnterior >= 0){
                var limiteSuperiorCriticaAtipica = $("#hiddenLimiteSuperiorCriticaAtipicaCLOP_Med").val();
                var limiteInferiorCriticaArribaDebajoPromedio = $("#hiddenLimiteInferiorCriticaArribaDebajoPromedioCLOP_Med").val();
                var limiteSuperiorCriticaArribaDebajoPromedio = $("#hiddenLimiteSuperiorCriticaArribaDebajoPromedioCLOP_Med").val();
                var consumoCalculado = lecturaPeriodoActual - lecturaPeriodoAnterior;
                if(consumoCalculado < 0){
                        mensajeConfirmacion += " - <span style='font-size:20pt;color:red;'>LECTURA ACTUAL MENOR A LA LECTURA ANTERIOR!!</span>";
                }
                if(consumoCalculado === 0){
                        mensajeConfirmacion += " - <span style='font-size:20pt;color:red;'>SU CONSUMO SER\xC1 CERO!!</span>";
                }else{
                    if(limiteSuperiorCriticaAtipica > 0 && consumoCalculado>limiteSuperiorCriticaAtipica){
                        mensajeConfirmacion += " - <span style='font-size:20pt;color:red;'>SU CONSUMO DE "+consumoCalculado+" m<sup>3</sup> SER\xC1 AT\xCDPICO!!</span>";
                    }else{
                         mensajeConfirmacion += " - <span style='font-size:20pt;color:blue;'>SU CONSUMO SER\xC1 "+consumoCalculado+" m<sup>3</sup></span>";
                    }
                }
            }
            
        }
    }else{
        var volumenPromedioSuministro= $("#hiddenVolumenPromedioSuministroCLOP_Med").val();
        if(volumenPromedioSuministro>=0){
            mensajeConfirmacion += " - <span style='font-size:20pt;color:red;'>SU CONSUMO SER\xC1 PROMEDIO!!</span>";
        }else{
            mensajeConfirmacion += " - <span style='font-size:20pt;color:red;'>SU CONSUMO SER\xC1 ASIGNADO!!</span>";
        }
    }
    mensajeConfirmacion += "?";
    $("#dialog-ConfirmaCorregirLecturaCLOP_Med").html(mensajeConfirmacion);
    $("#dialog-ConfirmaCorregirLecturaCLOP_Med").dialog("open");
}
function iniciarCLOP_Med(){
    $("#btnLevantarCLOP_Med").button('option','disabled',true);
    $(".pdLCLOP_Med").attr("disabled",true);
    $("#txtNumInscripcionCLOP_Med").focus();
}