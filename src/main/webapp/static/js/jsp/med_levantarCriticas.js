
function inicializar_med_levantarCriticas(objPeriodo,listaImpedimentosMedicion,listaObservacionesMedicion){
    crearComponentesLC_Med(objPeriodo,listaImpedimentosMedicion,listaObservacionesMedicion);
    asignarEventosLC_Med();
    iniciarLC_Med();
}

function crearComponentesLC_Med(objPeriodo,listaImpedimentosMedicion,listaObservacionesMedicion){
    $("#btnConsultarLC_Med").button();
    $("#btnLevantarLC_Med").button(); 
    estilizaBoton("#btnConsultarLC_Med",BTN.BUSCAR);
    estilizaBoton("#btnLevantarLC_Med",BTN.ACEPTAR);
    buscaEscogeSuministro({
        input:'#txtNumInscripcionLC_Med',
        btn:'#btnConsultarLC_Med'
    });
    $("#txtFechaLevantarLC_Med").datepicker({
        showWeek: false,
        firstDay: 1, 
        dateFormat: 'dd/mm/yy', 
        maxDate:$("#fechaActualLC_Med").val(), 
        onSelect: function(date) {
            $("#txtFechaLevantarLC_Med").focus();
        }
    });
    crearDialogMensajeConfirmacion("#dialog-ConfirmaCancelarLevantarCriticas", null,
        function(){
            levantarLCMed();
        },null,"&#191;ESTA SEGURO QUE DESEA LEVANTAR CRITICA?");
    crearPeriodo("#txtMesLC_Med", "#txtHPeriodoLC_Med", "#txtAnioLC_Med", "#txtHPeriodoLC_Med", objPeriodo, "#txtNumInscripcionLC_Med");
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
    cargaDataAutoComp(listaImpedimentos, "#txtIdImpedimentoLC_Med", "#txtDescripcionImpedimentoLC_Med", "#txtIdObservacionLC_Med");
    cargaDataAutoComp(listaObservaciones, "#txtIdObservacionLC_Med", "#txtDescripcionObservacionLC_Med", "#btnLevantarLC_Med");
}


function verificarDatosLC_Med(){
    var compRutaCrit_MTSD = [
    {
        id:"#txtMesLC_Med",
        descripcion:"MES"
    },
    {
        id:"#txtAnioLC_Med",
        descripcion:"A&Ntilde;O"
    },{
        id:"#txtNumInscripcionLC_Med" , 
        descripcion : "NUM_INSCRIPCION"
    }
    ];
    var mensaje = evaluarCamposVacios(compRutaCrit_MTSD);
    if($.trim(mensaje).length!=0){
        setMensaje("#mensajeLC_Med","CAMPOS FALTANTES: "+mensaje,3);
        return;
    }
    
    var valida = isNumeric($("#txtNumInscripcionLC_Med").val());
    if(valida){
        consultarLC_Med();
    }else{
        $("#mensajeLC_Med").html("<span class='lbFracaso'>EL N&Uacute;MERO DE INSCRIPCI&Oacute;N SOLO DEBE CONTENER N&Uacute;MEROS</span>");
        $("#txtNumInscripcionLC_Med").focus();
    }
}

function asignarEventosLC_Med(){
    saltoSiguiente("#txtNumInscripcionLC_Med", "#btnConsultarLC_Med", 'num');
    saltoSiguiente("#txtFechaLevantarLC_Med","#txtNuevaLecturaLC_Med");
    saltoSiguiente("#txtNuevaLecturaLC_Med","#txtIdImpedimentoLC_Med", 'num');
    $("#btnConsultarLC_Med").click(function(){
        verificarDatosLC_Med();
    });

    $("#btnLevantarLC_Med").click(function(){
        var valida = isNumeric($("#txtNuevaLecturaLC_Med").val());
        var fecha= $("#txtFechaLevantarLC_Med").val();
        var prueba = [
        {
            id:"#txtNuevaLecturaLC_Med",
            descripcion:"NUEVA_LECTURA"
        }
        ,
        {
            id:"#txtFechaLevantarLC_Med",
            descripcion:"FECHA_NUEVA_LECTURA"
        }
        ];
        var mensaje =  evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeLC_Med").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");//"CAMPOS FALTANTES: "+);
        }else{
            if(valida){
                $("#dialog-ConfirmaCancelarLevantarCriticas").dialog("open");
                if(fecha.length>0){
                    
                }
                else{
                    $("#mensajeLC_Med").html("<span class='lbFracaso'>INGRESE LA NUEVA FECHA DE LECTURA</span>");
                    $("#txtFechaLevantarLC_Med").focus();
                }
            }else{
                $("#mensajeLC_Med").html("<span class='lbFracaso'>LA NUEVA LECTURA SOLO DEBE CONTENER N&Uacute;MEROS</span>");
                $("#txtNumInscripcionLC_Med").focus();
            }
        }

    });
}

function consultarLC_Med(){
    var exito = false;
    var data={
        mes:$("#txtMesLC_Med").val(),
        anio:$("#txtAnioLC_Med").val(),
        numInscripcion:$("#txtNumInscripcionLC_Med").val()
    };
    ajaxGeneral("buscarLecturaSuministroPeriodoParaLevantar.htm", data,
        function(){
            $("#btnConsultarLC_Med").button('option','disabled',true);
            setMensaje("#mensajeLC_Med","BUSCANDO SUMINISTRO EN EL HIST&Oacute;RICO...",1);
            $(".pdLC_Med").val("");
            $(".pdLCNL_Med").val("");
            $(".pdLCNL_Med").attr("disabled",true);
            $("#btnLevantarLC_Med").button('option','disabled',true);
        }, 
        function(datar){
            ejecutarSuccessDefault(datar, 
                function(mensaje, datare){
                    exito = true;
                    var hc = JSON.parse(datare);
                    llenarCamposLCMed(hc);
                    $("#mensajeLC_Med").html(mensaje);
                    $("#btnLevantarLC_Med").button('option','disabled',false);
                    $(".pdLCNL_Med").attr("disabled",false);
                    $("#txtFechaLevantarLC_Med").focus();
                }, function(mensaje){
                    $("#mensajeLC_Med").html(mensaje);
                }, function(mensaje){
                    $("#mensajeLC_Med").html(mensaje);
                });
        }, 
        function(a,b,errorThrow){
            $("#mensajeLC_Med").html(errorThrow);
        }, 
        function(){
            $("#btnConsultarLC_Med").button('option','disabled',false);
            if(!exito){
                $("#txtNumInscripcionLC_Med").focus();
            }
        });
}
    
function levantarLCMed(){
    var exito = false;
    
    ajaxGeneral("levantarCriticaLectura.htm", {
        numHistoricoLectura:$("#txtHNumHistoricoMedidorLC_Med").val(), 
        nuevaLectura:$("#txtNuevaLecturaLC_Med").val(),
        fechaNuevaLectura:$("#txtFechaLevantarLC_Med").val(),
        idImpedimento:$("#txtIdImpedimentoLC_Med").val(),
        idObservacion:$("#txtIdObservacionLC_Med").val()
    },
    function(){
        $("#btnConsultarLC_Med").button('option','disabled',true);
        $("#mensajeLC_Med").html("<span class='lbinfo'>LEVANTANDO LA CR&Iacute;TICA DE LECTURA...</span>");
        $("#btnLevantarLC_Med").button('option','disabled',true);
    },
    function(datar){
        ejecutarSuccessDefault(datar
            , function(mensaje, datare){
                exito = true;
                $("#mensajeLC_Med").html(mensaje);
                $(".pdLCNL_Med").attr("disabled",true);
                $("#txtNumInscripcionLC_Med").focus();
            }
            , function(mensaje){
                $("#mensajeLC_Med").html(mensaje);
            }
            , function(mensaje){
                $("#mensajeLC_Med").html(mensaje);
            }
            );
    }, 
    function(a,b,errorThrow){
        $("#mensajeLC_Med").html(errorThrow);
    }, 
    function(){
        $("#btnConsultarLC_Med").button('option','disabled',false);
        $("#btnLevantarLC_Med").button('option','disabled',exito);
    }
    );
}
    
function llenarCamposLCMed(hc){
    $("#txtFechaLecturaHCLC_Med").val(hc.fechaLectura);
    $("#txtAplicaGradualidadHCLC_Med").val(hc.flagAplicaGradualidad==true?"SI":"NO");
    $("#txtNumMedidorHCLC_Med").val(hc.idMedidor);
    $("#txtLecturaHCLC_Med").val(hc.lectura);
    $("#txtEsLecturaCriticadaHCLC_Med").val(hc.lecturaFlagCriticada==true?"SI":"NO");
    $("#txtEsLecturaFinalHCLC_Med").val(hc.lecturaFlagFinal==true?"SI":"NO");
    $("#txtLevantadaCriticaHCLC_Med").val(hc.lecturaLevantamientoCritica);
    $("#txtTipoCriticaHCLC_Med").val(hc.lecturaTipoCriticaT);
    $("#txtNumInscripcionHCLC_Med").val(hc.numInscripcion);
    $("#txtPeriodoHCLC_Med").val(hc.periodo);
    $("#txtObservacionHCLC_Med").val(hc.tipoObservacion);
    $("#txtHNumHistoricoMedidorLC_Med").val(hc.numHistoricoLectura);
    
}
function iniciarLC_Med(){
    $("#btnLevantarLC_Med").button('option','disabled',true);
    $(".pdLCNL_Med").attr("disabled",true);
    $("#txtNumInscripcionLC_Med").focus();
}