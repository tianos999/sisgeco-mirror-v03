function iniciar_cmed_envioMedidorLaboratorio(fechaActual,listaMotivoEnvioHM){
    $("#buscar_EML").button();
    $("#btnEnviar_EML").button();
    $("#btnNuevo_EML").button();
    estilizaBoton("#btnNuevo_EML", BTN.NUEVO);
    estilizaBoton("#buscar_EML", BTN.BUSCAR);
    estilizaBoton("#btnEnviar_EML", BTN.ATENDER_ENVIAR);
    var diasAumentarFecha = 5;
    var milisegundos = parseInt(diasAumentarFecha*24*60*60*1000);
    var fechaAumentada = convierteCadenaToFecha(fechaActual,"dd/mm/yyyy");
    var miTiempo = fechaAumentada.getTime();
    fechaAumentada.setTime(miTiempo + milisegundos);
    $("#fecha_EML").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        minDate: fechaActual,
        maxDate: fechaAumentada
    });
    saltoSiguiente("#txtCodMedidor_EML", "#buscar_EML");
    saltoSiguiente("#fecha_EML", "#horaCitacion_EML");
    saltoSiguiente("#horaCitacion_EML", "#lectura_EML");
    saltoSiguiente("#lectura_EML", "#btnEnviar_EML","num");
    saltoSiguiente("#btnEnviar_EML", "#btnNuevo_EML");
    crearDialogMensajeConfirmacion("#dialog-enviarMedidorLaboratorio_EML", null,
        function(){
            enviarMedidorALaboratorio_EML();
        },null,"&#191; DESEA ENVIAR MEDIDOR AL LABORATORIO ?");
    cargaDataAutoComp(listaMotivoEnvioHM, "#txtIdMotivoCambio_EML","#txtDescMotivoCambio_EML", "#fecha_EML",null, null,"401");
    $("#buscar_EML").click(function (){
        buscarMedidor_EML();
    });
    $("#btnEnviar_EML").click(function (){
        validaDatosEnviarMedidorLaboratorio_EML();
    });
    $("#btnNuevo_EML").click(function(){
        cargaDinamicoComercial($("#idFlujo_EML").val(), "accionReiniciarEnvioMedidorLaboratorio", $("#enviarMedidorLaboratorio_EML"), {});
    });
    $("#horaCitacion_EML").mask("Hn:Nn xy");
    $("#horaCitacion_EML").validar12horas();
    $(".componentes_EML").attr("disabled",true);
}
function buscarMedidor_EML(){
    var miData = [
        {
            id: "#txtCodMedidor_EML",
            descripcion: "C&Oacute;DIGO_DEL_MEDIDOR"
        }];
    var mensaje = evaluarCamposVacios(miData);
    if($.trim(mensaje).length!==0){  
        $("#mensa_EML").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
        gotoHead();
        return;
    }
    var dataPost =  {
        id_medidor:$("#txtCodMedidor_EML").val()
    };

    ajaxGeneral('buscarMedidor_envioLaboratorio.htm', dataPost, 
        function (){
            $(".etiquetasSuministroOcultar_EML").hide();
            limpiarEtiquetas_EML();
            $(".componentes_EML").attr("disabled",true);
            $("#buscar_EML").button("option", "disabled",true);
            setMensaje("#mensa_EML","BUSCANDO MEDIDOR...",1);                            
        },
        function (datare){ 
            ejecutarSuccessDefault(datare,
                function(mensaje,datar){
                    var mydata = JSON.parse(datar);
                    $("#mensa_EML").html(mensaje);
                    $("#txt_marca_EML").val(mydata.marca);
                    $("#txt_fec_frab_EML").val(mydata.fechaFabMedidor);
                    $("#txt_capacidad_EML").val(mydata.capacidad);
                    $("#txt_modelo_EML").val(mydata.modelo);
                    $("#txt_diametro_EML").val(decodificaHtml(mydata.diametro));
                    $("#txt_condicion_EML").val(mydata.condicion);
                    $("#txtIdMedidor_EML").val(mydata.idMedidor);
                    $("#txtNumInsccripcion_EML").val(mydata.numInscripcionUlt);
                    $("#txtNombreUsuario_EML").val(mydata.propietarioSuministro);
                    $("#txtDirUsuario_EML").val(mydata.direccionSuministro);
                    if(!isNaN(mydata.numInscripcionUlt)){
                        $(".etiquetasSuministroOcultar_EML").show();
                    }
                    $(".componentes_EML").attr("disabled",false);
                    $("#txtIdMotivoCambio_EML").focus();
                },
                function(mensaje){
                    $("#mensa_EML").html(mensaje);
                },
                function(mensaje){
                    $("#mensa_EML").html(mensaje);
                }
                );

        },
        function (a,b,errorThrow){
            $("#mensa_EML").html(errorThrow);
        },
        function (){
            $("#buscar_EML").button("option", "disabled",false);
            $("#buscar_EML").blur();
        }
        );
}
function limpiarEtiquetas_EML(){
    $("#txtNumInsccripcion_EML").val("");
    $("#txtNombreUsuario_EML").val("");
    $("#txtDirUsuario_EML").val("");
    $("#txtIdMedidor_EML").val("");
    $("#txt_marca_EML").val("");
    $("#txt_fec_frab_EML").val("");
    $("#txt_capacidad_EML").val("");
    $("#txt_modelo_EML").val("");
    $("#txt_diametro_EML").val("");
    $("#txt_condicion_EML").val("");
    asignarValorAC("#txtIdMotivoCambio_EML","#txtDescMotivoCambio_EML","");
    $("#fecha_EML").val("");
    $("#horaCitacion_EML").val("");
}
function validaDatosEnviarMedidorLaboratorio_EML(){
    var miData = [
        {
            id: "#txtIdMedidor_EML",
            descripcion: "C&Oacute;DIGO_DEL_MEDIDOR"
        },
        {
            id: "#txtIdMotivoCambio_EML",
            descripcion: "MOTIVO"
        },
        {
            id: "#fecha_EML",
            descripcion: "FECHA"
        },
        {
            id: "#horaCitacion_EML",
            descripcion: "HORA_CITACI&Oacute;N"
        },
        {
            id: "#lectura_EML",
            descripcion: "LECTURA"
        }];
    var mensaje = evaluarCamposVacios(miData);
    if($.trim(mensaje).length!==0){  
        $("#mensa_EML").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
        gotoHead();
        return;
    }else{
        $("#dialog-enviarMedidorLaboratorio_EML").dialog("open");
    }
}
function enviarMedidorALaboratorio_EML(){
    var dataPost =  {
        id_medidor:$("#txtIdMedidor_EML").val(),
        id_motivo_t:$("#txtIdMotivoCambio_EML").val(),
        fecha_citacion:$("#fecha_EML").val(),
        hora_citacion:esn($("#horaCitacion_EML").val()),
        lectura:$("#lectura_EML").val()
    };

    ajaxGeneral('enviarMedidorALaboratorio.htm', dataPost, 
        function (){
            $("#btnEnviar_EML").button("option", "disabled",true);
            setMensaje("#mensa_EML","ENVIANDO MEDIDOR...",1);                            
        },
        function (datare){
            ejecutarSuccessDefault(datare,
                function(mensaje,datar){
                    $("#mensa_EML").html(mensaje);
                },
                function(mensaje){
                    $("#mensa_EML").html(mensaje);
                    $("#btnEnviar_EML").button("option", "disabled",false);
                },
                function(mensaje){
                    $("#mensa_EML").html(mensaje);
                    $("#btnEnviar_EML").button("option", "disabled",false);
                }
                );

        },
        function (a,b,errorThrow){
            $("#mensa_EML").html(errorThrow);
        },
        function (){
        }
        );
}