function crearComponentesENOTVOL_Fac(objPeriodo){
    $("#buscarENOTVOL_Fac").button();
    $("#guardar_ENOTVOL_Fac").button();
    $("#btnImprimirReciboNota_ENOTVOL_Fac").button();
    $("#btnBuscarSolicitudENV_Fac").button();
    $("#guardar_ENOTVOL_Fac").button("option","disabled",true);
            
    estilizaBoton("#buscarENOTVOL_Fac",BTN.BUSCAR);
    estilizaBoton("#guardar_ENOTVOL_Fac", BTN.GENERAR);
    estilizaBoton("#btnImprimirReciboNota_ENOTVOL_Fac", BTN.IMPRIMIR);
    estilizaBoton("#btnBuscarSolicitudENV_Fac", BTN.BUSCAR);
    $("#btnImprimirReciboNota_ENOTVOL_Fac").hide();
    crearPeriodo("#txtMesENOTVOL_Fac", "#txtHPeriodoENOTVOL_Fac", "#txtAnioENOTVOL_Fac", "#txtHPeriodoENOTVOL_Fac", objPeriodo, "#buscarENOTVOL_Fac");
    crearTablaImportesReFacturacion_ENOTVOL_Fac();
    
    saltoSiguiente("#txt_consumo_agua_ENOTVOL_Fac", "#txt_consumo_desague_ENOTVOL_Fac", 'num');
    saltoSiguiente("#txt_consumo_desague_ENOTVOL_Fac", "#txt_consumo_area_ENOTVOL_Fac", 'num');
    saltoSiguiente("#txt_consumo_area_ENOTVOL_Fac", "#guardar_ENOTVOL_Fac", 'num',2);
    
    crearDialogMensajeConfirmacion("#dialog-refacturar_importes_ENOTVOL_Fac", null,
        function(){
            $("#dialog-refacturar_importes_ENOTVOL_Fac").dialog("close");
            refacturar_ENOTVOL_Fac();            
        },
        null,
        "&#191; EST&Aacute; SEGURO DE REFACTURAR LOS IMPORTES DEL SUMINISTRO?");
    saltoSiguiente("#txtNroInsBuscarENOTVOL_Fac", "#buscarENOTVOL_Fac");
    buscaEscogeSuministro({
        input:'#txtNroInsBuscarENOTVOL_Fac',
        btn:'#buscarENOTVOL_Fac'
    });
    $(".classOcultaFilasENOTVOL_Fac").hide();
    saltoSiguiente("#txtNumSolicitudENV_Fac", "#btnBuscarSolicitudENV_Fac");
    setMensaje("#mensajesENOTVOL_Fac", "INGRESE N\xDAMERO DE SOLICITUD DE REGULARIZACI\xD3N INTERNA DE CATASTRO, COBRANZA, FACTURACI\xD3N O MEDICI\xD3N", MSG.INFO);
}

function habilitarComponentesENOTVOL_Fac(habilitados) {
    adco("#txtMesENOTVOL_Fac", habilitados);
    adco("#txtAnioENOTVOL_Fac", habilitados);
    adcoui("#buscarENOTVOL_Fac", habilitados);
    //--
}

function asignarEventosENOTVOL_Fac(){
    $("#buscarENOTVOL_Fac").click(function(){
        var prueba =[];
        prueba.push({
            id:"#txtMesENOTVOL_Fac" , 
            descripcion : "MES"
        });
        prueba.push({
            id:"#txtAnioENOTVOL_Fac" , 
            descripcion : "A&Ntilde;O"
        });
        prueba.push({
            id:"#txtNroInsBuscarENOTVOL_Fac" , 
            descripcion : "N&deg;_DE_INSCRIPCI&Oacute;N"
        });
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajesENOTVOL_Fac").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            buscarENOTVOL_Fac();
        }
        
    });
    $("#guardar_ENOTVOL_Fac").click(function(){
        var prueba =[];
        prueba.push({
            id:"#txtMesENOTVOL_Fac" , 
            descripcion : "MES"
        });
        prueba.push({
            id:"#txtAnioENOTVOL_Fac" , 
            descripcion : "A&Ntilde;O"
        });
        prueba.push({
            id:"#txtNroInsBuscarENOTVOL_Fac" , 
            descripcion : "N&deg;_DE_INSCRIPCI&Oacute;N"
        });
        prueba.push({
            id:"#txt_consumo_agua_ENOTVOL_Fac" , 
            descripcion : "CONSUMO"
        });
        if ($.trim($("#txt_num_inscripcion_ENOTVOL_Fac").val()) != $.trim($("#numInscripcionENV_Fac").val())) {
            setMensaje("#mensajesENOTVOL_Fac", "EL N\xDAMERO DE SUMINISTRO DE SOLICITUD NO COINCIDE CON N\xDAMERO DE SUMINISTRO DEL RECIBO", MSG.FRACASO);
            return;
        }
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajesENOTVOL_Fac").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            var consumoNuevo = $("#txt_consumo_agua_ENOTVOL_Fac").val();
            var consumoFacturado = $("#txt_hddConsumo_ENOTVOL_Fac").val();
            if(!validarModificacionVolumen_ENOTVOL_Fac(consumoNuevo, consumoFacturado)){
                $("#mensajesENOTVOL_Fac").html("<span class='lbFracaso'> NUEVO CONSUMO DEBE SER DIFERENTE AL CONSUMO FACTURADO </span>");
                return;
            }
            $("#dialog-refacturar_importes_ENOTVOL_Fac").dialog("open");
        }
        
    });
    $("#btnImprimirReciboNota_ENOTVOL_Fac").click(function () {
        var idCorrNota =$("#hddIdCorrNota_ENOTVOL_Fac").val();        
        $.download('GenerarRep_Fact_Nota.htm','filename=reporte&format=pdf&id_corr_nota='+idCorrNota,"btnImprimirReciboNotaEN_Fac","mensajesENOTVOL_Fac","GENERANDO NOTA ",
            "NOTA GENERADA SATISFACTORIAMENTE","OCURRI&Oacute; UN ERROR EL GENERAR NOTA");    
    });
    $("#btnBuscarSolicitudENV_Fac").click(function () {
        if ($("#btnBuscarSolicitudENV_Fac").attr("value") == "BUSCAR") {
            setMensaje("#mensajesENOTVOL_Fac", "", "");
            if ($("#txtNumSolicitudENV_Fac").val().length == 0) {
                setMensaje("#mensajesENOTVOL_Fac", "INGRESE N\xDAMERO DE SOLICITUD", 3);
                $("#txtNumSolicitudENV_Fac").focus();
                return;
            } else {
                buscarSolicitudENV_Fac();
            }
        } else {
            limpiarENOTVOL_Fac();
            $("#listaImportesENOTVOL_Fac").clearGridData();
            $("#listaImportesENOTVOL_Fac").trigger('reloadGrid');
            $("#guardar_ENOTVOL_Fac").button("option","disabled",true);
            habilitarBusquedaSolicitudENV_Fac(true);
            bloquearComponentesENOTVOL_Fac(true);
            habilitarComponentesENOTVOL_Fac(false);
            $("#txtNumSolicitudENV_Fac").select();
            $("#txtNumSolicitudENV_Fac").focus();
            setMensaje("#mensajesENOTVOL_Fac", "INGRESE N\xDAMERO DE SOLICITUD DE REGULARIZACI\xD3N INTERNA DE CATASTRO, COBRANZA, FACTURACI\xD3N O MEDICI\xD3N", MSG.INFO);
        }
    });
}

function habilitarBusquedaSolicitudENV_Fac(habilitar) {
    adco("#txtNumSolicitudENV_Fac", habilitar);
    $("#btnBuscarSolicitudENV_Fac").attr("value", (habilitar ? "BUSCAR" : "NUEVO"));
}

function buscarSolicitudENV_Fac() {
    var exito = false;
    ajaxGeneral("buscarSolicitudServicioByNumSolicitud.htm", {
        numSolicitud: $.trim($("#txtNumSolicitudENV_Fac").val())
    }, function () {
        $("#numInscripcionENV_Fac").val("");
        setMensaje("#mensajesENOTVOL_Fac", "BUSCANDO SOLICITUD N\xB0 " + $("#txtNumSolicitudENV_Fac").val() + " ...", 1);
        adcoui("#btnBuscarSolicitudENV_Fac", false);
        habilitarComponentesENOTVOL_Fac(false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajesENOTVOL_Fac").html(mensaje);
            var objetoSolicitud = JSON.parse(datare);
            $("#numInscripcionENV_Fac").val(objetoSolicitud.numInscripcion);
            $("#txtNroInsBuscarENOTVOL_Fac").val(objetoSolicitud.numInscripcion);
            exito = true;
            setTimeout(function () {
                $("#txtMesENOTVOL_Fac").focus();
            }, 300);
            setMensaje("#mensajesENOTVOL_Fac", "INGRESE PER\xCDODO Y A\xD1O", MSG.INFO);
        }, function (mensaje) {
            $("#mensajesENOTVOL_Fac").html(mensaje);
            $("#txtNumSolicitudENV_Fac").focus();
        }, function (mensaje) {
            $("#mensajesENOTVOL_Fac").html(mensaje);
            $("#txtNumSolicitudENV_Fac").focus();
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajesENOTVOL_Fac").html(mensaje);
    }, function () {
        adcoui("#btnBuscarSolicitudENV_Fac", true);
        habilitarComponentesENOTVOL_Fac(exito);
        habilitarBusquedaSolicitudENV_Fac(!exito);
    });
}

function validarModificacionVolumen_ENOTVOL_Fac(consumo_nuevo, consumoFacturado){
    if(consumo_nuevo==consumoFacturado){
        return false;
    }else {
        return true;
    }
    
}
function refacturar_ENOTVOL_Fac(){
    var data={
        num_inscripcion:$("#txt_num_inscripcion_ENOTVOL_Fac").val(),
        consumo_agua:$("#txt_consumo_agua_ENOTVOL_Fac").val(),
//        consumo_desague:$("#txt_consumo_desague_ENOTVOL_Fac").val(),
        consumo_area:$("#txt_consumo_area_ENOTVOL_Fac").val(),
        generarNota:$("#isGenerarNota_ENOTVOL_Fac").is(":checked")? true: false,
        idTipoServicioSuministro: $("#hddIdTipoServicioSuministro_ENOTVOL_Fac").val(),
        id_periodo_anio:$("#txtAnioENOTVOL_Fac").val(),
        id_periodo_mes:$("#txtMesENOTVOL_Fac").val(),
        consumo_anterior: $("#txt_hddConsumo_ENOTVOL_Fac").val(),
        numSolicitud: $("#txtNumSolicitudENV_Fac").val()
    };
    
    ajaxGeneral("refacturar_importes.htm", data, 
        function(){
            
            $("#guardar_ENOTVOL_Fac").button("option","disabled",true);
            $("#buscarENOTVOL_Fac").button("option","disabled",true);
            $("#mensajesENOTVOL_Fac").html("<span class='lbinfo'>REFACTURANDO IMPORTES DEL CLIENTE...</span>");
            $("#hddIdCorrNota_ENOTVOL_Fac").val("");
            $("#btnImprimirReciboNota_ENOTVOL_Fac").hide();
        },
        function(datar){
            ejecutarSuccessDefault(datar,
                function(msg,datare){
                    $("#mensajesENOTVOL_Fac").html(msg);
                    if(datare !== null && $.trim(datare).length>0){
                        $("#hddIdCorrNota_ENOTVOL_Fac").val(datare);
                        $("#btnImprimirReciboNota_ENOTVOL_Fac").show();
                    }
                    
                    //buscarENOTVOL_Fac();
                    $("#mensajesENOTVOL_Fac").html(msg);
                },function(msg){
                    $("#mensajesENOTVOL_Fac").html(msg);
                }, function(msg){
                    $("#mensajesENOTVOL_Fac").html(msg);
                });
        }, 
        function(){
            $("#guardar_ENOTVOL_Fac").button("option","disabled",false);
        },
        function(){
            $("#buscarENOTVOL_Fac").button("option","disabled",false);
        },true);
    
}
function limpiarENOTVOL_Fac(){
    $(".txtCajasENOTVOL_Fac").val("");
}
function buscarENOTVOL_Fac(){
        ajaxGeneral("buscarImportesFacturadosParaEmitirNota.htm", {
            num_inscripcion:$("#txtNroInsBuscarENOTVOL_Fac").val(),
            mes:$("#txtMesENOTVOL_Fac").val(),
            anio:$("#txtAnioENOTVOL_Fac").val(),
            numSolicitud: $("#txtNumSolicitudENV_Fac").val()
        },
        function(){
            $("#guardar_ENOTVOL_Fac").button("option","disabled",true);
            $("#buscarENOTVOL_Fac").button("option","disabled",true);
            limpiarENOTVOL_Fac();
            $("#txt_consumo_agua_ENOTVOL_Fac").attr("disabled",true);
            $("#txt_consumo_desague_ENOTVOL_Fac").attr("disabled",true);
            $("#txt_consumo_area_ENOTVOL_Fac").attr("disabled",true);
            $("#mensajesENOTVOL_Fac").html("<span class='lbinfo'>CARGANDO DATOS DEL CLIENTE...</span>");
            $("#isGenerarNota_ENOTVOL_Fac").attr("checked", false);
            $("#isGenerarNota_ENOTVOL_Fac").attr("disabled",true);
            $("#btnImprimirReciboNota_ENOTVOL_Fac").hide();
            $("#hddIdCorrNota_ENOTVOL_Fac").val("");
            $("#hddIdTipoServicioSuministro_ENOTVOL_Fac").val("");
            $("#txt_hddConsumo_ENOTVOL_Fac").val("");
        },
        function(datar){
            ejecutarSuccessDefault(datar, 
                function(msg,datat){
                    $("#guardar_ENOTVOL_Fac").button("option","disabled",false);
                    $("#buscarENOTVOL_Fac").button("option","disabled",false);
                    $("#mensajesENOTVOL_Fac").html(msg);
                    var obj=JSON.parse(datat);
                    var lista_importes=obj.data;
                    $("#txt_num_inscripcion_ENOTVOL_Fac").val($("#txtNroInsBuscarENOTVOL_Fac").val());
                    $("#txt_nombre_ENOTVOL_Fac").val(obj.nombre_titular);
                    $("#txt_consumo_ENOTVOL_Fac").val(obj.consumo);
                    $("#txt_origen_ENOTVOL_Fac").val(obj.origen_consumo);
                    $("#txt_tipo_lectura_ENOTVOL_Fac").val(obj.tipo_lectura);
                    $("#txt_fecha_ENOTVOL_Fac").val(obj.fecha_lectura);
                    $("#txt_fecha_ant_ENOTVOL_Fac").val(obj.fecha_lectura_ant);
                    $("#txt_impedimento_ENOTVOL_Fac").val(obj.tipo_impedimento);
                    $("#txt_cant_unidad_ENOTVOL_Fac").val(obj.cant_unidad_uso);
                    $("#txt_lectura_ENOTVOL_Fac").val(obj.lectura);
                    $("#txt_lectura_ant_ENOTVOL_Fac").val(obj.lectura_ant);               
                    $("#txt_consumo_area_ENOTVOL_Fac").val(obj.consumo_area);
                    $("#txt_fecha_cancelado_ENOTVOL_Fac").val(obj.fecha_cancelado);
                    
                    var ultimo = "";
                    var id_serv=parseInt(obj.id_servicio);
                    $("#txt_consumo_agua_ENOTVOL_Fac").attr("disabled",false);
                    saltoSiguiente("#txt_consumo_agua_ENOTVOL_Fac", "#guardar_ENOTVOL_Fac", 'num');
                    ultimo  ="#txt_consumo_agua_ENOTVOL_Fac";
                    $("#hddIdTipoServicioSuministro_ENOTVOL_Fac").val(obj.id_servicio);                    
                    if(id_serv==3){
                        $("#txt_consumo_agua_ENOTVOL_Fac").val(obj.consumo_desague);
                    }else{
                        $("#txt_consumo_agua_ENOTVOL_Fac").val(obj.consumo);
                    }
                    $("#txt_hddConsumo_ENOTVOL_Fac").val($("#txt_consumo_agua_ENOTVOL_Fac").val());
                    if(parseInt(obj.consumo_area)>0){
                        $("#txt_consumo_area_ENOTVOL_Fac").attr("disabled",false);
                        saltoSiguiente(ultimo, "#txt_consumo_area_ENOTVOL_Fac", 'num');
                        saltoSiguiente("#txt_consumo_area_ENOTVOL_Fac", "#guardar_ENOTVOL_Fac", 'num');        
                    }
                    if(eval(obj.is_actual)){
                        $("#guardar_ENOTVOL_Fac").button("option","disabled",false);
                    }else{
                        $("#guardar_ENOTVOL_Fac").button("option","disabled",true);
                        $("#buscarENOTVOL_Fac").button("option","disabled",false);
                        $("#txt_consumo_agua_ENOTVOL_Fac").attr("disabled",true);
                        $("#txt_consumo_desague_ENOTVOL_Fac").attr("disabled",true);
                        $("#txt_consumo_area_ENOTVOL_Fac").attr("disabled",true);
                            
                    }
                                               
                    var suma=0;
                    if(lista_importes!=null){
                        for(var i in lista_importes){
                                
                            if(lista_importes[i].flag_impo==true){
                                suma=suma+parseFloat(lista_importes[i].monto_imponible);
                                lista_importes[i].monto_imponible='<div align=right >'+eval(lista_importes[i].monto_imponible).toFixed(2)+'</div>';
                            
                            }
                            else{
                                suma=suma+parseFloat(lista_importes[i].no_imponible);
                                lista_importes[i].no_imponible='<div align=right >'+eval(lista_importes[i].no_imponible).toFixed(2)+'</div>';
                            }
                        }              
                        lista_importes=lista_importes.concat([{
                            cod_cargo:"***",
                            concepto:"<strong>TOTAL A PAGAR</strong>",
                            no_imponible:"",
                            monto_imponible:"<div align='right'><strong  class='JQGridFontTotalRow'>"+suma.toFixed(2)+"</strong></div>"
                        }]);
                    }
                    $("#listaImportesENOTVOL_Fac").clearGridData();
                    $("#listaImportesENOTVOL_Fac").trigger('reloadGrid');
                    $("#listaImportesENOTVOL_Fac").jqGrid('setGridParam',{
                        data: lista_importes
                    });
                    $("#listaImportesENOTVOL_Fac").trigger('reloadGrid');
                    $("#txt_consumo_agua_ENOTVOL_Fac").focus();
                    if(obj.requiereNota){
                        $("#isGenerarNota_ENOTVOL_Fac").attr("checked", true);
                    }
                    console.log("obj.id_servicio: " + obj.id_servicio);
                    if(obj.id_servicio !== parseInt(TIPOSERVICIO.AGUA_DESAGUE) && obj.id_servicio !== parseInt(TIPOSERVICIO.AGUA) && obj.id_servicio !== parseInt(TIPOSERVICIO.DESAGUE)){                        
                        var mensajeSuministroSinservicio = $("#mensajesENOTVOL_Fac").html();
                        $("#mensajesENOTVOL_Fac").html(mensajeSuministroSinservicio + "<span class=\u0027lbFracaso\u0027>" + "NO TIENE CONSUMOS GENERAdOS EN EL PERIODO SELECCIONADO" + "</span>");                                
                        $("#txt_consumo_agua_ENOTVOL_Fac").attr("disabled", true);
                        $("#guardar_ENOTVOL_Fac").button("option", "disabled", true);
                        $("#txtMesENOTVOL_Fac").focus();
                    }else{                        
                        $("#txt_consumo_agua_ENOTVOL_Fac").attr("disabled", false);
                        $("#guardar_ENOTVOL_Fac").button("option", "disabled", false);
                    }
                }, function(msg){
                    $("#guardar_ENOTVOL_Fac").button("option","disabled",true);
                    $("#buscarENOTVOL_Fac").button("option","disabled",false);
                    $("#mensajesENOTVOL_Fac").html(msg);                    
                    $("#listaImportesENOTVOL_Fac").clearGridData();
                    $("#listaImportesENOTVOL_Fac").trigger('reloadGrid');
                }, function(msg){
                    $("#guardar_ENOTVOL_Fac").button("option","disabled",true);
                    $("#mensajesENOTVOL_Fac").html(msg);
                });
        },
        function(){},function(){},false);
    
}

function inicializar_fac_emitirNotaVolumen(objPeriodo){
    crearComponentesENOTVOL_Fac(objPeriodo);
    asignarEventosENOTVOL_Fac();
    bloquearComponentesENOTVOL_Fac(true);
    iniciarENOTVOL_Fac();
    habilitarComponentesENOTVOL_Fac(false);
}
function bloquearComponentesENOTVOL_Fac(flag){
    $("#txt_consumo_agua_ENOTVOL_Fac").attr("disabled",flag);
    $("#txt_consumo_desague_ENOTVOL_Fac").attr("disabled",flag);
    $("#txt_consumo_area_ENOTVOL_Fac").attr("disabled",flag);
    $("#isGenerarNota_ENOTVOL_Fac").attr("disabled",flag);
}
function iniciarENOTVOL_Fac(){
    $("#txtNumSolicitudENV_Fac").focus();
    $("#txtNroInsBuscarENOTVOL_Fac").attr("disabled",true)
}
function crearTablaImportesReFacturacion_ENOTVOL_Fac(){
    var lastSel;
    // $("#tablaUnidadUsoAUU_Cat").html("<table id='listUnidadesUsoAUU_Cat'></table><div id='plistUnidadesUsoAUU_Cat'></div>");    
    jQuery("#listaImportesENOTVOL_Fac").jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',            
        height: 'auto',
        rownumbers: true,
        width:650,
        rowNum:100000,                 
        colNames:['Cod.Concepto','Concepto','No Imponible','Imponible'],
        colModel:[
        {
            name:'cod_cargo',
            index:'cod_cargo',
            width:2,
            sorttype:"int",
            align:'center'
        },

        {
            name:'concepto',
            index:'concepto',
            width:20,
            align:'left'
        },

        {
            name:'no_imponible',
            index:'no_imponible',
            width:4,
            align:'center'
        },

        {
            name:'monto_imponible',
            index:'monto_imponible',
            width:4,
            align:'center'
        }
        ],
        pager: "#plistaImportesENOTVOL_Fac",
        viewrecords: true,
        pgbuttons: false,
        pgtext: null   ,
        
        onSelectRow: function(id){
            if(id && id!==lastSel){                    
                jQuery("#listaImportesENOTVOL_Fac").saveRow(lastSel,true,'clientArray');   
                jQuery("#listaImportesENOTVOL_Fac").editRow(id,true);
            }  
            lastSel=id;
        },
        modal: false,
        groupingView : {
            groupField : ['cod_cargo']
        }
    });
    $.addBtnImprimir("#listaImportesENOTVOL_Fac");
}
