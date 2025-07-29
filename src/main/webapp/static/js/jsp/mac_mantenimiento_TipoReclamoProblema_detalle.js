var f_check_esProblema, f_uncheck_esProblema, f_check_esReclamo, f_uncheck_esReclamo;
var listas;
function after_ready_mac_mantenimiento_TipoReclamoProblema_detalle(idProblema, listas) {
    this.listas=listas;
    cargarComponentesMTRPD_Mac(idProblema, listas);    
}

function inicializar_mac_mantenimiento_TipoReclamoProblema_detalle() {
    $("#btnGuardarMTRPD_Mac").click(function () {
                
        if (!$("#rdoReclamoMTRP_Mac").is(":checked") && !$("#rdoProblemaMTRP_Mac").is(":checked")) {
            setMensaje("#mensajeMTRPD_Mac", "DEBE SELECCIONAR SI ES RECLAMO O PROBLEMA", 3);
            $("#rdoReclamoMTRP_Mac").focus();
            return;
        }

        var data = [
            {
                id: "#idClaseMTRP_Mac",
                descripcion: "CLASE_RECLAMO"
            },
            {
                id: "#idTipoMTRP_Mac",
                descripcion: "TIPO_RECLAMO"
            },
            {
                id: "#abreviatura_MTRP_Mac",
                descripcion: "ABREVIATURA"
            },
            {
                id: "#descripcion_MTRP_Mac",
                descripcion: "TASA"
            }/*,
            {
                id: "#idTipo_dias_Plazo2MTRP_Mac",
                descripcion: "TIPO_DIA_RECLAMO"
            },
            {
                id: "#plazo_atencion_reclamo_MTRP_Mac",
                descripcion: "PLAZO_DIAS_RECLAMO"
            }*/,
            {
                id: "#idAreaSiguienteMTRP_Mac",
                descripcion: "AREA_A_DERIVAR"
            }
        ];

        if ($("#cb_is_problema_MTRP_Mac").is(":checked")) {

                    data = data.concat(
                    {
                        id: "#idTipo_dias_PlazoMTRP_Mac",
                        descripcion: "TIPO_DIA_PROBLEMA"
                    },
                    {
                        id: "#plazo_atencion_problema_MTRP_Mac",
                        descripcion: "PLAZO_DIAS_PROBLEMA"
                    }
                    );
        }

        if ($("#cb_is_reclamo_MTRP_Mac").is(":checked")) {

                    data = data.concat(
                    {
                        id: "#idTipo_dias_Plazo2MTRP_Mac",
                        descripcion: "TIPO_DIA_RECLAMO"
                    },
                    {
                        id: "#plazo_atencion_reclamo_MTRP_Mac",
                        descripcion: "PLAZO_DIAS_RECLAMO"
                    }
                    );
        }
        var mensaje = evaluarCamposVacios(data);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeMTRPD_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        }
        else {
            if(!$("#cb_is_problema_MTRP_Mac").is(":checked") && !$("#cb_is_reclamo_MTRP_Mac").is(":checked") ){
                $("#mensajeMTRPD_Mac").html("<span class='lbFracaso'>DEBE INDICAR SI ES UN RECLAMO O PROBLEMA</span>");
                gotoHead();
            }
            else $("#dialog-ConfirmaGuardarMTRPD_Mac").dialog("open");            
        }
    });

    $("#btnEliminarMTRPD_Mac").click(function () { $("#dialog-ConfirmaEliminarMTRPD_Mac").dialog("open");});

    $("#btnRegresarMTRPD_Mac").click(function () { cargaDinamicoComercial($("#idFlujoMTRPD_Mac").val(), "accionRegresarTipoReclamoProblema", "#divMTRPD_Mac", {});});

    $("#btnCancelarMTRPD_Mac").click(function () { cerrarPestania();});
    
    $("#btnAddMedioProbatorioMTRPD_Mac").click(function () { agregarMedioProbatorio();});
    
    f_check_esProblema = function () {
        $("#idTipo_dias_PlazoMTRP_Mac").val("");
        $("#descTipo_dias_PlazoMTRP_Mac").val("");
        $("#plazo_atencion_problema_MTRP_Mac").val("");
        $("#idTipo_dias_PlazoMTRP_Mac").attr("disabled", false);
        $("#plazo_atencion_problema_MTRP_Mac").attr("disabled", false);
        $("#idTipo_dias_PlazoMTRP_Mac").focus();        
        //$("#cb_is_reclamo_MTRP_Mac").attr("checked",true);
    };
    f_uncheck_esProblema = function () {
        $("#idTipo_dias_PlazoMTRP_Mac").val("");
        $("#descTipo_dias_PlazoMTRP_Mac").val("");
        $("#plazo_atencion_problema_MTRP_Mac").val("");
        $("#idTipo_dias_PlazoMTRP_Mac").attr("disabled", true);
        $("#plazo_atencion_problema_MTRP_Mac").attr("disabled", true);
        $("#idTipo_dias_Plazo2MTRP_Mac").focus();        
    };
    f_check_esReclamo = function () {
        $("#idTipo_dias_Plazo2MTRP_Mac").val("");
        $("#descTipo_dias_Plazo2MTRP_Mac").val("");
        $("#plazo_atencion_reclamo_MTRP_Mac").val("");
        $("#idTipo_dias_Plazo2MTRP_Mac").attr("disabled", false);
        $("#plazo_atencion_reclamo_MTRP_Mac").attr("disabled", false);
        $("#idTipo_dias_Plazo2MTRP_Mac").focus();        
    };
    f_uncheck_esReclamo = function () {
        $("#idTipo_dias_Plazo2MTRP_Mac").val("");
        $("#descTipo_dias_Plazo2MTRP_Mac").val("");
        $("#plazo_atencion_reclamo_MTRP_Mac").val("");
        $("#idTipo_dias_Plazo2MTRP_Mac").attr("disabled", true);
        $("#plazo_atencion_reclamo_MTRP_Mac").attr("disabled", true);
        $("#idTipo_dias_PlazoMTRP_Mac").focus();        
    };
    $("#cb_is_problema_MTRP_Mac").click(function () {
        if ($("#cb_is_problema_MTRP_Mac").is(':checked')) {
            f_check_esProblema();
            //if(!$("#cb_is_problema_MTRP_Mac").is(':checked'))f_check_esReclamo();
        } else {
            f_uncheck_esProblema();
            //f_check_esReclamo();
        }
    });

    $("#cb_is_reclamo_MTRP_Mac").click(function () {
        if ($("#cb_is_reclamo_MTRP_Mac").is(':checked')) {
            f_check_esReclamo();
            //f_uncheck_esProblema();
        } else {
            f_uncheck_esReclamo();
            //f_check_esProblema();
        }
    });
        
    //checkChangeAutoExcluyentes("#cb_is_reclamo_MTRP_Mac", "#cb_is_problema_MTRP_Mac");
    
    $("#rdoReclamoMTRP_Mac").click(function(){
        if($("#rdoReclamoMTRP_Mac").is(':checked')){            
            cargaDataAutoComp(listas.listaClaseReclamo, "#idClaseMTRP_Mac", "#descClaseMTRP_Mac", "#idTipoMTRP_Mac", null, 1, '8020');                        
            cargaDataAutoComp(listas.listaTipoReclamo, "#idTipoMTRP_Mac", "#descTipoMTRP_Mac", "#abreviatura_MTRP_Mac", null, 1, '8021');
            $(".cl_MTRP_Mac").attr("disabled", false);
            $("#cb_is_reclamo_MTRP_Mac").attr("checked", true);
            $("#cb_is_reclamo_MTRP_Mac").attr("disabled", true);
            $("#cb_is_problema_MTRP_Mac").attr("checked", false);
            f_check_esReclamo();
            f_uncheck_esProblema();
            $("#descripcion_MTRP_Mac").focus();
            $("#idClaseMTRP_Mac").val("");
            $("#idTipoMTRP_Mac").val("");
        }
    });
    $("#rdoProblemaMTRP_Mac").click(function(){
        if($("#rdoProblemaMTRP_Mac").is(':checked')){            
            cargaDataAutoComp(listas.listaClaseProblema, "#idClaseMTRP_Mac", "#descClaseMTRP_Mac", "#idTipoMTRP_Mac", null, 1, '8020');                        
            cargaDataAutoComp(listas.listaTipoProblema, "#idTipoMTRP_Mac", "#descTipoMTRP_Mac", "#abreviatura_MTRP_Mac", null, 1, '8021');
            $(".cl_MTRP_Mac").attr("disabled", false);
            $("#cb_is_problema_MTRP_Mac").attr("checked", true);
            $("#cb_is_problema_MTRP_Mac").attr("disabled", true);
            $("#cb_is_reclamo_MTRP_Mac").attr("checked", false);
            f_check_esProblema();
            f_uncheck_esReclamo();
            $("#descripcion_MTRP_Mac").focus();
            $("#idClaseMTRP_Mac").val("");
            $("#idTipoMTRP_Mac").val("");
        }    
    });
    
    checkChangeAutoExcluyentes("#cb_is_requiere_inspeccion_MTRP_Mac","#cb_is_requiere_inspeccion_opcional_MTRP_Mac");
    crearTablaMediosProbatorios();
}
function cargarComponentesMTRPD_Mac(idCorrTipoReclamoProblema, listas) {
    /*
    cargaDataAutoComp(listas.listaClaseReclamo, "#idClaseMTRP_Mac", "#descClaseMTRP_Mac", "#idTipoMTRP_Mac", null, null, '8020');
    cargaDataAutoComp(listas.listaTipoReclamo, "#idTipoMTRP_Mac", "#descTipoMTRP_Mac", "#abreviatura_MTRP_Mac", null, null, '8021');
    */    
    cargarListaReclamoMedioProbatorioPorTipoReclamoProblema(listas.listaReclamoMedioProbatorioPorTipoReclamoProblema);
    cargaDataAutoComp(listas.listaSubTipoFacturacion, "#idSubTipoFacturacionMTRP_Mac", "#descSubTipoFacturacionMTRP_Mac", "#idAreaSiguienteMTRP_Mac", null, null, '8023');
    cargaDataAutoComp(listas.listaTipoAreaSolicitud, "#idAreaSiguienteMTRP_Mac", "#descAreaSiguienteMTRP_Mac", "#cb_is_requiere_inspeccion_MTRP_Mac", null, null, '3032');
    cargaDataAutoComp(listas.listaTipoDias, "#idTipo_dias_PlazoMTRP_Mac", "#descTipo_dias_PlazoMTRP_Mac", "#plazo_atencion_problema_MTRP_Mac", null, null, '8022');
    cargaDataAutoComp(listas.listaTipoDias, "#idTipo_dias_Plazo2MTRP_Mac", "#descTipo_dias_Plazo2MTRP_Mac", "#plazo_atencion_reclamo_MTRP_Mac", null, null, '8022');
    cargaDataAutoComp(listas.listaReclamoMedioProbatorio.sort(sortById), "#idMedioProbatorioMTRP_Mac", "#desMedioProbatorioMTRP_Mac", "#btnAddMedioProbatorioMTRPD_Mac", 
        function(idMedioProbatorio, responsable){
            $("#resEmisionMedioProbatorioMTRPD_Mac").val(responsable);            
        }, null, null, function(){
            getListaReclamoMedioProbatorio("#idMedioProbatorioMTRP_Mac", "#desMedioProbatorioMTRP_Mac", "#obsMedioProbatorioMTRP_Mac",             
                function(idMedioProbatorio, responsable){
                    $("#resEmisionMedioProbatorioMTRPD_Mac").val(responsable);                    
                }, null, null                
            );
        },true
    );
    
    saltoSiguiente("#rdoReclamoMTRP_Mac", "#rdoProblemaMTRP_Mac");
    saltoSiguiente("#rdoProblemaMTRP_Mac", "#descripcion_MTRP_Mac");
    saltoSiguiente("#descripcion_MTRP_Mac", "#idClaseMTRP_Mac");
    saltoSiguiente("#idClaseMTRP_Mac", "#idTipoMTRP_Mac");
    saltoSiguiente("#idTipoMTRP_Mac", "#abreviatura_MTRP_Mac");
    saltoSiguiente("#abreviatura_MTRP_Mac", "#idAreaSiguienteMTRP_Mac");    
    saltoSiguiente("#idAreaSiguienteMTRP_Mac", "#idSubTipoFacturacionMTRP_Mac");
    saltoSiguiente("#idSubTipoFacturacionMTRP_Mac   ", "#cb_is_requiere_inspeccion_MTRP_Mac");
    saltoSiguiente("#cb_is_requiere_inspeccion_MTRP_Mac", "#cb_is_requiere_inspeccion_opcional_MTRP_Mac");
    saltoSiguiente("#cb_is_requiere_inspeccion_opcional_MTRP_Mac", "#cb_is_requiere_num_inscripcion_MTRP_Mac");
    saltoSiguiente("#cb_is_requiere_num_inscripcion_MTRP_Mac", "#cb_is_problema_MTRP_Mac");
    saltoSiguiente("#cb_is_problema_MTRP_Mac", "#cb_is_reclamo_MTRP_Mac");
    saltoSiguiente("#cb_is_reclamo_MTRP_Mac", "#idTipo_dias_Plazo2MTRP_Mac");
    saltoSiguiente("#idTipo_dias_Plazo2MTRP_Mac", "#plazo_atencion_reclamo_MTRP_Mac");
    saltoSiguiente("#idTipo_dias_PlazoMTRP_Mac", "#plazo_atencion_problema_MTRP_Mac");
    saltoSiguiente("#plazo_atencion_reclamo_MTRP_Mac", "#btnGuardarMTRPD_Mac");
    saltoSiguiente("#plazo_atencion_problema_MTRP_Mac", "#btnGuardarMTRPD_Mac");    

    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMTRPD_Mac", null,
            function () {
                guardarTipoReclamoProblema();
            }, null, "&#191; ESTA SEGURO QUE DESEA GUARDAR  EL TIPO DE RECLAMO ?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaEliminarMTRPD_Mac", null,
            function () {
                eliminarTipoReclamoProblema();
            }, null, "&#191; ESTA SEGURO QUE DESEA ELIMINAR EL TIPO DE RECLAMO ?");

    /*EN CASE SE KIERA HACER UN HISTORICO DE LA TABLA
     *crearDialogMensajeConfirmacion("#dialog-ConfirmaModificarMTRPD_Mac", null,
     function(){
     modificarDistritoAmbitoTarifario();
     },null,"&#191;  ESTA SEGURO QUE DESEA GUARDAR LA TASA CONVENIO CATEGORIA ?");
     */
    $("#btnGuardarMTRPD_Mac").button();
    $("#btnEliminarMTRPD_Mac").button();
    $("#btnRegresarMTRPD_Mac").button();
    $("#btnCancelarMTRPD_Mac").button();
    $("#btnAddMedioProbatorioMTRPD_Mac").button();

    estilizaBoton("#btnGuardarMTRPD_Mac", BTN.GUARDAR);
    estilizaBoton("#btnEliminarMTRPD_Mac", BTN.ELIMINAR);
    estilizaBoton("#btnRegresarMTRPD_Mac", BTN.ATRAS_REGRESAR)
    estilizaBoton("#btnCancelarMTRPD_Mac", BTN.CANCELAR);
    estilizaBoton("#btnAddMedioProbatorioMTRPD_Mac", BTN.AGREGAR);


    if (eval(idCorrTipoReclamoProblema) > 0) {
        //$("#div_reclamoProblemaMTRP_Mac").show();
        //$("#div_rdoReclamoProblemaMTRP_Mac").hide();
        ajaxGeneral("buscarTipoReclamoProblema.htm", {
            idCorrTipoReclamoProblema: idCorrTipoReclamoProblema
        }, function () {}, function (datar) {
            ejecutarSuccessDefault(datar, function (msg, datat) {
                $("#mensajeMTRP_Mac").html(msg);
                var tbTipoReclamoProblema = JSON.parse(datat);
                asignarClaseTipoReclamoProblema(tbTipoReclamoProblema);
                //asignarValorAC("#idClaseMTRP_Mac", "#descClaseMTRP_Mac", tbTipoReclamoProblema.idClaseReclamoT);
                //asignarValorAC("#idTipoMTRP_Mac", "#descTipoMTRP_Mac", tbTipoReclamoProblema.idTipoReclamoT);
                asignarValorAC("#idAreaSiguienteMTRP_Mac", "#descAreaSiguienteMTRP_Mac", tbTipoReclamoProblema.idAreaSiguienteT);
                $("#abreviatura_MTRP_Mac").val(tbTipoReclamoProblema.abreviaturaSunass);
                if (tbTipoReclamoProblema.idSubtipoFacturacionT !== "") asignarValorAC("#idSubTipoFacturacionMTRP_Mac", "#descSubTipoFacturacionMTRP_Mac", tbTipoReclamoProblema.idSubtipoFacturacionT);                
                asignarValorAC("#idTipo_dias_Plazo2MTRP_Mac", "#descTipo_dias_Plazo2MTRP_Mac", tbTipoReclamoProblema.idTipoDiasTReclamo);
                asignarValorAC("#idTipo_dias_PlazoMTRP_Mac", "#descTipo_dias_PlazoMTRP_Mac", tbTipoReclamoProblema.idTipoDiasTProblema);                
                $("#descripcion_MTRP_Mac").val(tbTipoReclamoProblema.descripcion);                 
                $("#cb_is_problema_MTRP_Mac").attr("checked", tbTipoReclamoProblema.flagEsProblema);
                $("#cb_is_reclamo_MTRP_Mac").attr("checked", tbTipoReclamoProblema.flagEsReclamo);
                $("#cb_is_problema_MTRP_Mac").attr("disabled", tbTipoReclamoProblema.flagEsProblema);
                $("#cb_is_reclamo_MTRP_Mac").attr("disabled", !tbTipoReclamoProblema.flagEsProblema);
                $("#idMTRP_Mac").val(tbTipoReclamoProblema.id);
                //$("#reclamoProblemaMTRP_Mac").val(tbTipoReclamoProblema.reclamoProblema);
                $("#rdoProblemaMTRP_Mac").attr("checked", tbTipoReclamoProblema.flagEsProblema);
                $("#rdoReclamoMTRP_Mac").attr("checked", !tbTipoReclamoProblema.flagEsProblema);
                $("#plazo_atencion_problema_MTRP_Mac").val(tbTipoReclamoProblema.plazoAtencionComoProblema);
                $("#plazo_atencion_reclamo_MTRP_Mac").val(tbTipoReclamoProblema.plazoAtencionComoReclamo);
                if(!tbTipoReclamoProblema.flagEsProblema)f_uncheck_esProblema();
                if(!tbTipoReclamoProblema.flagEsReclamo)f_uncheck_esReclamo();
                $("#cb_is_requiere_inspeccion_MTRP_Mac").attr("checked", tbTipoReclamoProblema.flagRequiereInspeccion);
                $("#cb_is_requiere_inspeccion_opcional_MTRP_Mac").attr("checked", (tbTipoReclamoProblema.flagRequiereInspeccionOpcional));
                $("#cb_is_requiere_num_inscripcion_MTRP_Mac").attr("checked", tbTipoReclamoProblema.flagRequiereNumInscripcion);
                console.log("tbTipoReclamoProblema.flagHabilitado: " + tbTipoReclamoProblema.flagHabilitado)
                $("#cb_habilitado_MTRP_Mac").attr("checked", tbTipoReclamoProblema.flagHabilitado);
                $("#descripcion_MTRP_Mac").focus();
                $("#mensajeMTRPD_Mac").html("<span class='lbinfo2'>ACTUALICE EL TIPO DE RECLAMO</span>");

            }, function (msg) {
                $("#mensajeMTRP_Mac").html(msg);
            }, function (msg) {
                $("#mensajeMTRP_Mac").html(msg);
            })
        }, function () {
        }, function () {
        }, false);
    } else {
        $("#rdoReclamoMTRP_Mac").focus();
        $("#btnEliminarMTRPD_Mac").button("option", "disabled", true);
        $("#mensajeMTRPD_Mac").html("<span class='lbinfo2'>INGRESE EL NUEVO TIPO DE RECLAMO</span>");
        $("#idMTRP_Mac").val("POR GENERAR");
        $("#idTipo_dias_PlazoMTRP_Mac").attr("disabled", true);
        $("#plazo_atencion_problema_MTRP_Mac").attr("disabled", true);
        saltoSiguiente("#plazo_atencion_reclamo_MTRP_Mac", "#btnGuardarMTRPD_Mac");
        //$("#div_reclamoProblemaMTRP_Mac").hide();
        //$("#div_rdoReclamoProblemaMTRP_Mac").show();
        $(".cl_MTRP_Mac").val("");
        $(".cl_MTRP_Mac").attr("disabled", true);
        /*
        $("#reclamoProblemaMTRP_Mac").val("");      
        $("#idTipo_dias_PlazoMTRP_Mac").val("");
        $("#descTipo_dias_PlazoMTRP_Mac").val("");
        $("#plazo_atencion_reclamo_MTRP_Mac").val("");                
        $("#abreviatura_MTRP_Mac").val("");
        */
    }
}
function guardarTipoReclamoProblema() {

    ajaxGeneral("registrar_actualizar_TipoReclamoProblema.htm", {
        id: $("#idMTRP_Mac").val() == "POR GENERAR" ? "-1" : $("#idMTRP_Mac").val(),
        id_clase: $("#idClaseMTRP_Mac").val(),
        id_tipo: $("#idTipoMTRP_Mac").val(),
        abreviatura: $("#abreviatura_MTRP_Mac").val(),
        descripcion: $("#descripcion_MTRP_Mac").val(),
        id_subtipo: $("#idSubTipoFacturacionMTRP_Mac").val(),        
        flag_requiere_inspeccion: ($("#cb_is_requiere_inspeccion_opcional_MTRP_Mac").is(":checked"))? null : $("#cb_is_requiere_inspeccion_MTRP_Mac").is(":checked"),        
        flag_requiere_num_inscripcion: $("#cb_is_requiere_num_inscripcion_MTRP_Mac").is(":checked"),
        flag_problema: $("#cb_is_problema_MTRP_Mac").is(":checked"),
        flag_reclamo: $("#cb_is_reclamo_MTRP_Mac").is(":checked"),
        dias_reclamo: $("#plazo_atencion_reclamo_MTRP_Mac").val(),
        dias_problema: $("#plazo_atencion_problema_MTRP_Mac").val(),
        tipo_dias_reclamo: $("#idTipo_dias_Plazo2MTRP_Mac").val(),
        tipo_dias_problema: $("#idTipo_dias_PlazoMTRP_Mac").val(),
        id_area_siguiente: $("#idAreaSiguienteMTRP_Mac").val(),
        reclamo_problema:  $("#rdoReclamoMTRP_Mac").is(":checked")?RECLAMO_PROBLEMA.RECLAMO:RECLAMO_PROBLEMA.PROBLEMA,
        flag_habilitado: $("#cb_habilitado_MTRP_Mac").is(":checked"),
//        listaMedioProbatorio2: JSON.stringify(getArrayMedioProbatorio()),
        listaMedioProbatorio: JSON.stringify($("#tbMedioProbatorioMTRP_Mac").getGridParam('data'))
    },
    function () {
        $("#btnGuardarMTRPD_Mac").button("option", "disabled", true);
    },
            function (datar) {
                ejecutarSuccessDefault(datar,
                        function (msg, datar) {
                            $("#mensajeMTRPD_Mac").html(msg);

                        },
                        function (msg) {
                            $("#mensajeMTRPD_Mac").html(msg);
                        }, function (msg) {
                    $("#mensajeMTRPD_Mac").html(msg);
                })
            }, function () {
    }, function () {
        $("#btnGuardarMTRPD_Mac").button("option", "disabled", false);
    });

}

function eliminarTipoReclamoProblema() {
    var exito = false;
    ajaxGeneral("eliminar_TipoReclamoProblema.htm", {
        id: $("#idMTRP_Mac").val()
    }, function () {
        adcoui("#btnGuardarMTRPD_Mac", false);
        adcoui("#btnEliminarMTRPD_Mac", false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (msg, datar) {
            $("#mensajeMTRPD_Mac").html(msg);
            exito = true;
        }, function (msg) {
            $("#mensajeMTRPD_Mac").html(msg);
        }, function (msg) {
            $("#mensajeMTRPD_Mac").html(msg);
        });
    }, function () {
    }, function () {
        adcoui("#btnGuardarMTRPD_Mac", !exito);
        adcoui("#btnEliminarMTRPD_Mac", !exito);
    });
}

function asignarClaseTipoReclamoProblema(tbTipoReclamoProblema){
    
    cargaDataAutoComp((tbTipoReclamoProblema.flagEsProblema)? listas.listaClaseProblema:listas.listaClaseReclamo, "#idClaseMTRP_Mac", "#descClaseMTRP_Mac", "#idTipoMTRP_Mac", null, 1, '8020');                
    cargaDataAutoComp((tbTipoReclamoProblema.flagEsProblema)? listas.listaTipoProblema:listas.listaTipoReclamo, "#idTipoMTRP_Mac", "#descTipoMTRP_Mac", "#abreviatura_MTRP_Mac", null, 1, '8021');        
    asignarValorAC("#idClaseMTRP_Mac", "#descClaseMTRP_Mac", (tbTipoReclamoProblema.flagEsProblema)? tbTipoReclamoProblema.idClaseProblemaT:tbTipoReclamoProblema.idClaseReclamoT);
    asignarValorAC("#idTipoMTRP_Mac", "#descTipoMTRP_Mac", (tbTipoReclamoProblema.flagEsProblema)? tbTipoReclamoProblema.idTipoProblemaT:tbTipoReclamoProblema.idTipoReclamoT);
    
}

function crearTablaMediosProbatorios() {
    
    jQuery("#tbMedioProbatorioMTRP_Mac").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit: 'clientArray',
        height: 'auto',
        //rownumbers: true,
        width: 680,
        rowNum: 15,
        rowList: [10, 20, 30],
        caption: "LISTA DE MEDIOS PROBATORIOS",
        colNames: ['Id', 'Id', 'Medio probatorio', 'Responsable', 'Eliminar'],
        colModel: [
            {name: 'id', index: 'id', width: 1, align: 'center', hidden : true},
            {name: 'id_medio_probatorio', index: 'id_medio_probatorio', width: 1, align: 'center'},
            {name: 'descripcion_medio_probatorio', index: 'descripcion_medio_probatorio', width: 8, align: 'center'},
            {name: 'responsable', index: 'responsable', width: 3, align: 'center'},
//            {name: 'observacion', index: 'observacion', width: 10, align: 'center'},
            {name: 'eliminar', index:'eliminar', width:1, align:'center'}
        ],
        onSelectRow:                
                function(id){ 
                    //scargarFilaSeleccionada();
                }                
        ,
        pager: "#pTbMediosProbatoriosMTRP_Mac",
        viewrecords: true
    });    
}

function agregarMedioProbatorio() {
    
    var campos = [
        {
            id: "#idMedioProbatorioMTRP_Mac",
            descripcion: "ID_MEDIO_PROBATORIO"
        },
        {
            id: "#desMedioProbatorioMTRP_Mac",
            descripcion: "DESCRIPCION_MEDIO_PROBATORIO"
        }
    ];
    var mensaje = evaluarCamposVacios(campos, null, true);
    if ($.trim(mensaje).length != 0) {
        $("#mensajeMTRPD_Mac").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        return;
    }        
        
    var data = $("#tbMedioProbatorioMTRP_Mac").getGridParam('data');    
    if(verificarNumeroMedioProbatorio(data, $("#idMedioProbatorioMTRP_Mac").val())){$("#mensajeMTRPD_Mac").html("<span class='lbFracaso'>YA EST\xC1 EN LISTA MEDIO PROBATORIO N\xB0 " + $("#idMedioProbatorioMTRP_Mac").val() + "</span>"); $("#idMedioProbatorioMTRP_Mac").focus();return;}        
    var nextIndex = 1+data.length;
    var btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick='eliminarMedioProbatorio("+nextIndex+")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    var obj = {
        id:nextIndex,
        id_medio_probatorio:esn($.trim($("#idMedioProbatorioMTRP_Mac").val())),
        descripcion_medio_probatorio: $.trim($("#desMedioProbatorioMTRP_Mac").val()),
        responsable:$.trim($("#resEmisionMedioProbatorioMTRPD_Mac").val()),
//        observacion:$.trim($("#obsMedioProbatorioMTRP_Mac").val()),
        eliminar:btnEliminar
    };
    data.push(obj);
    $("#tbMedioProbatorioMTRP_Mac").setDataJQrid(data);
    $("#idMedioProbatorioMTRP_Mac").focus();
    $(".cl_MP_MTRP_Mac").val("");
}

function eliminarMedioProbatorio(id){
    $("#tbMedioProbatorioMTRP_Mac").delRowData(id);
    $("#tbMedioProbatorioMTRP_Mac").trigger('reloadGrid');
    $("#idMedioProbatorioMTRP_Mac").focus();
}

function cargarListaReclamoMedioProbatorioPorTipoReclamoProblema(listaReclamoMedioProbatorioPorTipoReclamoProblema){
   if(listaReclamoMedioProbatorioPorTipoReclamoProblema.length > 0){
       for(var i = 0 ; i < listaReclamoMedioProbatorioPorTipoReclamoProblema.length; i++){
            var nextIndex = 1+i;
            var btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick='eliminarMedioProbatorio("+nextIndex+")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";        
            var obj = {
                id:nextIndex,
                id_medio_probatorio:esn(listaReclamoMedioProbatorioPorTipoReclamoProblema[i].id),
                descripcion_medio_probatorio: $.trim(listaReclamoMedioProbatorioPorTipoReclamoProblema[i].descripcion),
                responsable:$.trim(listaReclamoMedioProbatorioPorTipoReclamoProblema[i].otroCampo),
        //        observacion:$.trim($("#obsMedioProbatorioMTRP_Mac").val()),
                eliminar:btnEliminar
            };
            //data.push(obj);
            $("#tbMedioProbatorioMTRP_Mac").addRowData(nextIndex, obj);
            //$("#tbMedioProbatorioMTRP_Mac").trigger('reloadGrid');
       }        
   }
}

function verificarNumeroMedioProbatorio(lista, valor) {
    for (var i in lista) {
        if ($.trim(lista[i].id_medio_probatorio) == $.trim(valor)) {
            return true;
        }
    }
    return false;
}

//function getArrayMedioProbatorio(){    
//    var listaMedioProbatorio = $("#tbMedioProbatorioMTRP_Mac").getGridParam('data');
//    var arrayMedioProbatoro = new Array();
//    var i = 0;
//    for (var i in listaMedioProbatorio) {
//        arrayMedioProbatoro[i] = new Object();
//        arrayMedioProbatoro[i].id_medio_probatorio = listaMedioProbatorio[i].id_medio_probatorio;
//        arrayMedioProbatoro[i].descripcion_medio_probatorio = listaMedioProbatorio[i].descripcion_medio_probatorio;
//        arrayMedioProbatoro[i].responsable = listaMedioProbatorio[i].responsable;
//    }
//    return arrayMedioProbatoro;
//}