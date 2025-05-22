function inicializar_med_ingresarLecturaSuministro(objPeriodo,listaImpedimentosMedicion,listaObservacionesMedicion){
    crearComponentesILS_Med(objPeriodo,listaImpedimentosMedicion,listaObservacionesMedicion);
    asignarEventosILS_Med();
    iniciarILS_Med();
}

function crearComponentesILS_Med(objPeriodo,listaImpedimentosMedicion,listaObservacionesMedicion){
    $("#btnConsultarILS_Med").button();
    $("#btnGuardarLecturaILS_Med").button(); 
    estilizaBoton("#btnConsultarILS_Med",BTN.BUSCAR);
    estilizaBoton("#btnGuardarLecturaILS_Med",BTN.GUARDAR);
    buscaEscogeSuministro({
        input:'#txtNumInscripcionILS_Med',
        btn:'#btnConsultarILS_Med'
    });
    $("#txtFechaLecturaILS_Med").datepicker({
        showWeek: false,
        firstDay: 1, 
        dateFormat: 'dd/mm/yy', 
        maxDate:$("#fechaActualILS_Med").val(), 
        onSelect: function(date) {
            $("#txtFechaLecturaILS_Med").focus();
        }
    });
    crearDialogMensajeConfirmacion("#dialog-ConfirmaIngresarLecturaILS_Med", function () {
        $('#dialog-ConfirmaIngresarLecturaILS_Med').parent().find('.ui-dialog-buttonset button:eq(0)').blur();
    },
        function(){
            ingresarLecturaSuministroILS_Med();
        },null,"",700);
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
    cargaDataAutoComp(listaImpedimentos, "#txtIdImpedimentoILS_Med", "#txtDescripcionImpedimentoILS_Med", "#txtIdObservacionILS_Med");
    cargaDataAutoComp(listaObservaciones, "#txtIdObservacionILS_Med", "#txtDescripcionObservacionILS_Med", "#btnGuardarLecturaILS_Med");
}


function verificarDatosILS_Med(){
    var compRutaCrit_MTSD = [
    {
        id:"#txtNumInscripcionILS_Med" , 
        descripcion : "N\xDAMERO_DE_SUMINISTRO"
    }
    ];
    var mensaje = evaluarCamposVacios(compRutaCrit_MTSD);
    if($.trim(mensaje).length!=0){
        setMensaje("#mensajeILS_Med","CAMPO FALTANTE: "+mensaje,3);
        return;
    }
    
    var valida = isNumeric($("#txtNumInscripcionILS_Med").val());
    if(valida){
        consultarILS_Med();
    }else{
        $("#mensajeILS_Med").html("<span class='lbFracaso'>EL N&Uacute;MERO DE SUMINISTRO SOLO DEBE CONTENER N&Uacute;MEROS</span>");
        $("#txtNumInscripcionILS_Med").focus();
    }
}

function asignarEventosILS_Med(){
    saltoSiguiente("#txtNumInscripcionILS_Med", "#btnConsultarILS_Med", 'num');
    saltoSiguiente("#txtFechaLecturaILS_Med","#txtLecturaILS_Med");
    saltoSiguiente("#txtLecturaILS_Med","#txtIdImpedimentoILS_Med", 'num');
    $("#btnConsultarILS_Med").click(function(){
        verificarDatosILS_Med();
    });

    $("#btnGuardarLecturaILS_Med").click(function(){
        var valida = isNumeric($("#txtLecturaILS_Med").val());
        var fecha= $("#txtFechaLecturaILS_Med").val();
        var prueba = [
        {
            id:"#txtLecturaILS_Med",
            descripcion:"NUEVA_LECTURA"
        }
        ,
        {
            id:"#txtFechaLecturaILS_Med",
            descripcion:"FECHA_NUEVA_LECTURA"
        }
        ];
        var mensaje =  evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeILS_Med").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");//"CAMPOS FALTANTES: "+);
        }else{
            if(valida){
                if(fecha.length>0){
                    validandoLecturaILS_Med();
                }
                else{
                    $("#mensajeILS_Med").html("<span class='lbFracaso'>INGRESE LA NUEVA FECHA DE LECTURA</span>");
                    $("#txtFechaLecturaILS_Med").focus();
                }
            }else{
                $("#mensajeILS_Med").html("<span class='lbFracaso'>LA NUEVA LECTURA SOLO DEBE CONTENER N&Uacute;MEROS</span>");
                $("#txtNumInscripcionILS_Med").focus();
            }
        }

    });
}
function validandoLecturaILS_Med(){
    var mensajeConfirmacion = "\u00BFDESEA INGRESAR LECTURA AL SUMINISTRO ";
    mensajeConfirmacion += "<span style='font-size:20pt;color:red;'>" + $("#txtNumInscripcionHCILS_Med").val() + "</span> - ";
    mensajeConfirmacion += "<span style='font-size:18pt;color:blue;'>" + $("#hiddenNombreTitularSuministroHCILS_Med").val() + "</span>";
    
    var idMedidorPeriodoAnterior = $("#hiddenIdMedidorPeriodoAnteriorILS_Med").val();
    var idMedidorPeriodoActual = $("#hiddenIdMedidorPeriodoActualILS_Med").val();
    var impedimentoLectura = $("#txtIdImpedimentoILS_Med").val();
    if(!isNumeric(impedimentoLectura)){//NO TIENE IMPEDIMENTO DE LECTURA
        if(idMedidorPeriodoAnterior === idMedidorPeriodoActual){
            var lecturaPeriodoAnterior = $("#hiddenLecturaPeriodoAnteriorILS_Med").val();
            var lecturaPeriodoActual = $("#txtLecturaILS_Med").val();
            if(lecturaPeriodoAnterior >= 0){
                var limiteSuperiorCriticaAtipica = $("#hiddenLimiteSuperiorCriticaAtipicaILS_Med").val();
                var limiteInferiorCriticaArribaDebajoPromedio = $("#hiddenLimiteInferiorCriticaArribaDebajoPromedioILS_Med").val();
                var limiteSuperiorCriticaArribaDebajoPromedio = $("#hiddenLimiteSuperiorCriticaArribaDebajoPromedioILS_Med").val();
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
        var volumenPromedioSuministro= $("#hiddenVolumenPromedioSuministroILS_Med").val();
        if(volumenPromedioSuministro>=0){
            mensajeConfirmacion += " - <span style='font-size:20pt;color:red;'>SU CONSUMO SER\xC1 PROMEDIO!!</span>";
        }else{
            mensajeConfirmacion += " - <span style='font-size:20pt;color:red;'>SU CONSUMO SER\xC1 ASIGNADO!!</span>";
        }
    }
    mensajeConfirmacion += "?";
    $("#dialog-ConfirmaIngresarLecturaILS_Med").html(mensajeConfirmacion);
    $("#dialog-ConfirmaIngresarLecturaILS_Med").dialog("open");
}
function consultarILS_Med(){
    var exito = false;
    var data={
        numInscripcion:$("#txtNumInscripcionILS_Med").val()
    };
    ajaxGeneral("buscarSuministroParaIngresarLectura.htm", data,
        function(){
            $("#btnConsultarILS_Med").button('option','disabled',true);
            setMensaje("#mensajeILS_Med","BUSCANDO SUMINISTRO...",1);
            $(".pdILS_Med").val("");
            $(".pdLILS_Med").val("");
            $(".pdLILS_Med").attr("disabled",true);
            $("#btnGuardarLecturaILS_Med").button('option','disabled',true);
        }, 
        function(datar){
            ejecutarSuccessDefault(datar, 
                function(mensaje, datare){
                    exito = true;
                    var hc = JSON.parse(datare);
                    llenarCamposILS_Med(hc);
                    $("#mensajeILS_Med").html(mensaje);
                    $("#btnGuardarLecturaILS_Med").button('option','disabled',false);
                    $(".pdLILS_Med").attr("disabled",false);
                    $("#txtFechaLecturaILS_Med").focus();
                }, function(mensaje){
                    $("#mensajeILS_Med").html(mensaje);
                }, function(mensaje){
                    $("#mensajeILS_Med").html(mensaje);
                });
        }, 
        function(a,b,errorThrow){
            $("#mensajeILS_Med").html(errorThrow);
        }, 
        function(){
            $("#btnConsultarILS_Med").button('option','disabled',false);
            if(!exito){
                $("#txtNumInscripcionILS_Med").focus();
            }
        });
}
    
function ingresarLecturaSuministroILS_Med(){
    var exito = false;
    
    ajaxGeneral("ingresarLecturaSuministro.htm", { 
        lectura:$("#txtLecturaILS_Med").val(),
        fechaLectura:$("#txtFechaLecturaILS_Med").val(),
        idImpedimento:$("#txtIdImpedimentoILS_Med").val(),
        idObservacion:$("#txtIdObservacionILS_Med").val(),
        numInscripcion: $("#txtNumInscripcionHCILS_Med").val()
    },
    function(){
        $("#btnConsultarILS_Med").button('option','disabled',true);
        $("#mensajeILS_Med").html("<span class='lbinfo'>CORRIGIENDO LECTURA...</span>");
        $("#btnGuardarLecturaILS_Med").button('option','disabled',true);
    },
    function(datar){
        ejecutarSuccessDefault(datar
            , function(mensaje, datare){
                exito = true;
                $("#mensajeILS_Med").html(mensaje);
                $(".pdLILS_Med").attr("disabled",true);
                $("#txtNumInscripcionILS_Med").focus();
            }
            , function(mensaje){
                $("#mensajeILS_Med").html(mensaje);
            }
            , function(mensaje){
                $("#mensajeILS_Med").html(mensaje);
            }
            );
    }, 
    function(a,b,errorThrow){
        $("#mensajeILS_Med").html(errorThrow);
    }, 
    function(){
        $("#btnConsultarILS_Med").button('option','disabled',false);
        $("#btnGuardarLecturaILS_Med").button('option','disabled',exito);
    }
    );
}
    
function llenarCamposILS_Med(hc){
    $("#txtNumMedidorHCILS_Med").val(hc.numMedidor);
    $("#txtCodCatastralHCILS_Med").val(hc.codCatastral);
    $("#txtDireccionSuministroHCILS_Med").val(decodificaHtml(hc.direccionPredio));
    $("#txtNumInscripcionHCILS_Med").val(hc.numInscripcion);
    $("#txtTitularSuministroHCILS_Med").val(hc.descTipoDocumentoT + "-" + hc.numeroDocumento + " " + hc.nombreCliente);
    $("#hiddenNombreTitularSuministroHCILS_Med").val(hc.nombreCliente);
    $("#hiddenIdMedidorPeriodoActualILS_Med").val(hc.numMedidor);
    $("#hiddenVolumenPromedioSuministroILS_Med").val(hc.volumenPromedioSuministro);
    var meAnteriorParaCriticar = hc.meAnteriorParaCriticar;
    if(meAnteriorParaCriticar!== undefined && meAnteriorParaCriticar!== null){
        $("#txtCategoriaHCILS_Med").val(meAnteriorParaCriticar.categoriaSuministro);
        $("#txtLecturaAntHCILS_Med").val((meAnteriorParaCriticar.lecturaAnterior==-1?"NO TIENE LECTURA":meAnteriorParaCriticar.lecturaAnterior));
        $("#txtRangoMaxAtipicaHCILS_Med").val((meAnteriorParaCriticar.limiteSuperiorCriticaAtipica==-1?"":meAnteriorParaCriticar.limiteSuperiorCriticaAtipica));
        $("#hiddenIdMedidorPeriodoAnteriorILS_Med").val(meAnteriorParaCriticar.idMedidor);
        $("#hiddenLecturaPeriodoAnteriorILS_Med").val(meAnteriorParaCriticar.lecturaAnterior);
        $("#hiddenLimiteSuperiorCriticaAtipicaILS_Med").val(meAnteriorParaCriticar.limiteSuperiorCriticaAtipica);
        $("#hiddenLimiteInferiorCriticaArribaDebajoPromedioILS_Med").val(meAnteriorParaCriticar.limiteInferiorCriticaArribaDebajoPromedio);
        $("#hiddenLimiteSuperiorCriticaArribaDebajoPromedioILS_Med").val(meAnteriorParaCriticar.limiteSuperiorCriticaArribaDebajoPromedio);
    }
}
function iniciarILS_Med(){
    $("#btnGuardarLecturaILS_Med").button('option','disabled',true);
    $(".pdLILS_Med").attr("disabled",true);
    $("#txtNumInscripcionILS_Med").focus();
}