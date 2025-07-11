function crearComponentesENCNDP_Fac(objPeriodo){
    $("#buscarENCNDP_Fac").button();
    $("#guardar_ENCNDP_Fac").button();
    $("#btnImprimirReciboNota_ENCNDP_Fac").button();
    $("#btnBuscarSolicitudENCNDP_Fac").button();
    $("#guardar_ENCNDP_Fac").button("option","disabled",true);
            
    estilizaBoton("#buscarENCNDP_Fac",BTN.BUSCAR);
    estilizaBoton("#guardar_ENCNDP_Fac", BTN.GENERAR);
    estilizaBoton("#btnImprimirReciboNota_ENCNDP_Fac", BTN.IMPRIMIR);
    estilizaBoton("#btnBuscarSolicitudENCNDP_Fac", BTN.BUSCAR);
    $("#btnImprimirReciboNota_ENCNDP_Fac").hide();
    crearPeriodo("#txtMesENCNDP_Fac", "#txtHPeriodoENCNDP_Fac", "#txtAnioENCNDP_Fac", "#txtHPeriodoENCNDP_Fac", objPeriodo, "#buscarENCNDP_Fac");
    crearTablaImportesReFacturacion_ENCNDP_Fac();
    
    saltoSiguiente("#txt_consumo_agua_ENCNDP_Fac", "#txt_consumo_desague_ENCNDP_Fac", 'num');
    saltoSiguiente("#txt_consumo_desague_ENCNDP_Fac", "#txt_consumo_area_ENCNDP_Fac", 'num');
    saltoSiguiente("#txt_consumo_area_ENCNDP_Fac", "#guardar_ENCNDP_Fac", 'num',2);
    
    crearDialogMensajeConfirmacion("#dialog-refacturar_importes_ENCNDP_Fac", null,
        function(){
            $("#dialog-refacturar_importes_ENCNDP_Fac").dialog("close");
            refacturar_ENCNDP_Fac();            
        },
        null,
        "&#191; EST&Aacute; SEGURO DE GENERAR LA NOTA A SUMINISTRO?");
    saltoSiguiente("#txtNroInsBuscarENCNDP_Fac", "#buscarENCNDP_Fac");
    buscaEscogeSuministro({
        input:'#txtNroInsBuscarENCNDP_Fac',
        btn:'#buscarENCNDP_Fac'
    });
    $(".classOcultaFilasENCNDP_Fac").hide();
    saltoSiguiente("#txtNumSolicitudENCNDP_Fac", "#btnBuscarSolicitudENCNDP_Fac");
    setMensaje("#mensajesENCNDP_Fac", "INGRESE N\xDAMERO DE SOLICITUD DE REGULARIZACI\xD3N INTERNA DE CATASTRO, COBRANZA, FACTURACI\xD3N O MEDICI\xD3N", MSG.INFO);
}

function habilitarComponentesENCNDP_Fac(habilitados) {
    adco("#txtMesENCNDP_Fac", habilitados);
    adco("#txtAnioENCNDP_Fac", habilitados);
    adcoui("#buscarENCNDP_Fac", habilitados);
    //--
}

function asignarEventosENCNDP_Fac(){
    $("#buscarENCNDP_Fac").click(function(){
        var prueba =[];
        prueba.push({
            id:"#txtMesENCNDP_Fac" , 
            descripcion : "MES"
        });
        prueba.push({
            id:"#txtAnioENCNDP_Fac" , 
            descripcion : "A&Ntilde;O"
        });
        prueba.push({
            id:"#txtNroInsBuscarENCNDP_Fac" , 
            descripcion : "N&deg;_DE_INSCRIPCI&Oacute;N"
        });
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajesENCNDP_Fac").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            buscarENCNDP_Fac();
        }
        
    });
    $("#guardar_ENCNDP_Fac").click(function(){
        var prueba =[];
        prueba.push({
            id:"#txtMesENCNDP_Fac" , 
            descripcion : "MES"
        });
        prueba.push({
            id:"#txtAnioENCNDP_Fac" , 
            descripcion : "A&Ntilde;O"
        });
        prueba.push({
            id:"#txtNroInsBuscarENCNDP_Fac" , 
            descripcion : "N&deg;_DE_INSCRIPCI&Oacute;N"
        });
        prueba.push({
            id:"#txt_consumo_agua_ENCNDP_Fac" , 
            descripcion : "CONSUMO"
        });
        if ($.trim($("#txt_num_inscripcion_ENCNDP_Fac").val()) != $.trim($("#numInscripcionENCNDP_Fac").val())) {
            setMensaje("#mensajesENCNDP_Fac", "EL N\xDAMERO DE SUMINISTRO DE SOLICITUD NO COINCIDE CON N\xDAMERO DE SUMINISTRO DEL RECIBO", MSG.FRACASO);
            return;
        }
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajesENCNDP_Fac").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            var consumoNuevo = $("#txt_consumo_agua_ENCNDP_Fac").val();
            //verificamos que no se mayor al volumen de la nota de debito
            var consumoNotaDebito = $("#txt_ConsumoFacturadoEnNotaDebito_ENCNDP_Fac").val();
            if (!validarVolumenNuevoMenorIgualVolumenNota_ENCNDP_Fac(consumoNuevo, consumoNotaDebito)) {
                $("#mensajesENCNDP_Fac").html("<span class='lbFracaso'> NUEVO CONSUMO DEBE SER MENOR O IGUAL QUE CONSUMO DE NOTA DE DEBITO</span>");
                return;
            }
            $("#dialog-refacturar_importes_ENCNDP_Fac").dialog("open");
        }
        
    });
    $("#btnImprimirReciboNota_ENCNDP_Fac").click(function () {
        var idCorrNota =$("#hddIdCorrNota_ENCNDP_Fac").val();        
        $.download('GenerarRep_Fact_Nota.htm','filename=reporte&format=pdf&id_corr_nota='+idCorrNota,"btnImprimirReciboNotaEN_Fac","mensajesENCNDP_Fac","GENERANDO NOTA ",
            "NOTA GENERADA SATISFACTORIAMENTE","OCURRI&Oacute; UN ERROR EL GENERAR NOTA");    
    });
    $("#btnBuscarSolicitudENCNDP_Fac").click(function () {
        if ($("#btnBuscarSolicitudENCNDP_Fac").attr("value") == "BUSCAR") {
            setMensaje("#mensajesENCNDP_Fac", "", "");
            if ($("#txtNumSolicitudENCNDP_Fac").val().length == 0) {
                setMensaje("#mensajesENCNDP_Fac", "INGRESE N\xDAMERO DE SOLICITUD", 3);
                $("#txtNumSolicitudENCNDP_Fac").focus();
                return;
            } else {
                buscarSolicitudENCNDP_Fac();
            }
        } else {
            limpiarENCNDP_Fac();
            $("#listaImportesENCNDP_Fac").clearGridData();
            $("#listaImportesENCNDP_Fac").trigger('reloadGrid');
            $("#guardar_ENCNDP_Fac").button("option","disabled",true);
            habilitarBusquedaSolicitudENCNDP_Fac(true);
            bloquearComponentesENCNDP_Fac(true);
            habilitarComponentesENCNDP_Fac(false);
            $("#txtNumSolicitudENCNDP_Fac").select();
            $("#txtNumSolicitudENCNDP_Fac").focus();
            setMensaje("#mensajesENCNDP_Fac", "INGRESE N\xDAMERO DE SOLICITUD DE REGULARIZACI\xD3N INTERNA DE CATASTRO, COBRANZA, FACTURACI\xD3N O MEDICI\xD3N", MSG.INFO);
        }
    });
}

function habilitarBusquedaSolicitudENCNDP_Fac(habilitar) {
    adco("#txtNumSolicitudENCNDP_Fac", habilitar);
    $("#btnBuscarSolicitudENCNDP_Fac").attr("value", (habilitar ? "BUSCAR" : "NUEVO"));
}

function buscarSolicitudENCNDP_Fac() {
    var exito = false;
    ajaxGeneral("buscarSolicitudServicioByNumSolicitud.htm", {
        numSolicitud: $.trim($("#txtNumSolicitudENCNDP_Fac").val())
    }, function () {
        $("#numInscripcionENCNDP_Fac").val("");
        setMensaje("#mensajesENCNDP_Fac", "BUSCANDO SOLICITUD N\xB0 " + $("#txtNumSolicitudENCNDP_Fac").val() + " ...", 1);
        adcoui("#btnBuscarSolicitudENCNDP_Fac", false);
        habilitarComponentesENCNDP_Fac(false);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, datare) {
            $("#mensajesENCNDP_Fac").html(mensaje);
            var objetoSolicitud = JSON.parse(datare);
            $("#numInscripcionENCNDP_Fac").val(objetoSolicitud.numInscripcion);
            $("#txtNroInsBuscarENCNDP_Fac").val(objetoSolicitud.numInscripcion);
            exito = true;
            setTimeout(function () {
                $("#txtMesENCNDP_Fac").focus();
            }, 300);
            setMensaje("#mensajesENCNDP_Fac", "INGRESE PER\xCDODO Y A\xD1O", MSG.INFO);
        }, function (mensaje) {
            $("#mensajesENCNDP_Fac").html(mensaje);
            $("#txtNumSolicitudENCNDP_Fac").focus();
        }, function (mensaje) {
            $("#mensajesENCNDP_Fac").html(mensaje);
            $("#txtNumSolicitudENCNDP_Fac").focus();
        })
    }, function (jqXHR, textStatus, mensaje) {
        $("#mensajesENCNDP_Fac").html(mensaje);
    }, function () {
        adcoui("#btnBuscarSolicitudENCNDP_Fac", true);
        habilitarComponentesENCNDP_Fac(exito);
        habilitarBusquedaSolicitudENCNDP_Fac(!exito);
    });
}

function validarModificacionVolumen_ENCNDP_Fac(consumo_nuevo, consumoFacturado) {
    if (consumo_nuevo == consumoFacturado) {
        return false;
    } else {
        return true;
    }
}

function validarVolumenNuevoMenorIgualVolumenNota_ENCNDP_Fac(consumoNuevo, consumoNotaDebito) {
    if (parseInt(consumoNuevo) <= parseInt(consumoNotaDebito)) {
        return true;
    } else {
        return false;
    }
}

function refacturar_ENCNDP_Fac(){
    var data={
        num_inscripcion:$("#txt_num_inscripcion_ENCNDP_Fac").val(),
        consumo_agua:$("#txt_consumo_agua_ENCNDP_Fac").val(),
        consumo_area:$("#txt_consumo_area_ENCNDP_Fac").val(),
        generarNota:$("#isGenerarNota_ENCNDP_Fac").is(":checked")? true: false,
        idTipoServicioSuministro: $("#hddIdTipoServicioSuministro_ENCNDP_Fac").val(),
        id_periodo_anio:$("#txtAnioENCNDP_Fac").val(),
        id_periodo_mes:$("#txtMesENCNDP_Fac").val(),
        consumo_anterior: $("#txt_hddConsumo_ENCNDP_Fac").val(),
        numSolicitud: $("#txtNumSolicitudENCNDP_Fac").val()
    };
    
    ajaxGeneral("generarNotaCreditoPorNotaDebitoProrrateo.htm", data, 
        function(){
            
            $("#guardar_ENCNDP_Fac").button("option","disabled",true);
            $("#buscarENCNDP_Fac").button("option","disabled",true);
            $("#mensajesENCNDP_Fac").html("<span class='lbinfo'>GENERANDO NOTA A CLIENTE...</span>");
            $("#hddIdCorrNota_ENCNDP_Fac").val("");
            $("#btnImprimirReciboNota_ENCNDP_Fac").hide();
        },
        function(datar){
            ejecutarSuccessDefault(datar,
                function(msg,datare){
                    $("#mensajesENCNDP_Fac").html(msg);
                    if(datare !== null && $.trim(datare).length>0){
                        $("#hddIdCorrNota_ENCNDP_Fac").val(datare);
                        $("#btnImprimirReciboNota_ENCNDP_Fac").show();
                    }
                    
                    //buscarENCNDP_Fac();
                    $("#mensajesENCNDP_Fac").html(msg);
                },function(msg){
                    $("#mensajesENCNDP_Fac").html(msg);
                }, function(msg){
                    $("#mensajesENCNDP_Fac").html(msg);
                });
        }, 
        function(){
            $("#guardar_ENCNDP_Fac").button("option","disabled",false);
        },
        function(){
            $("#buscarENCNDP_Fac").button("option","disabled",false);
        },true);
    
}
function limpiarENCNDP_Fac(){
    $(".txtCajasENCNDP_Fac").val("");
}
function buscarENCNDP_Fac(){
        ajaxGeneral("buscarReciboParaEmitirNotaPorNotaDebitoProrrateo.htm", {
            num_inscripcion:$("#txtNroInsBuscarENCNDP_Fac").val(),
            mes:$("#txtMesENCNDP_Fac").val(),
            anio:$("#txtAnioENCNDP_Fac").val(),
            numSolicitud: $("#txtNumSolicitudENCNDP_Fac").val()
        },
        function(){
            $("#guardar_ENCNDP_Fac").button("option","disabled",true);
            $("#buscarENCNDP_Fac").button("option","disabled",true);
            limpiarENCNDP_Fac();
            $("#txt_consumo_agua_ENCNDP_Fac").attr("disabled",true);
            $("#txt_consumo_desague_ENCNDP_Fac").attr("disabled",true);
            $("#txt_consumo_area_ENCNDP_Fac").attr("disabled",true);
            $("#mensajesENCNDP_Fac").html("<span class='lbinfo'>CARGANDO DATOS DEL CLIENTE...</span>");
            $("#isGenerarNota_ENCNDP_Fac").attr("checked", false);
            $("#isGenerarNota_ENCNDP_Fac").attr("disabled",true);
            $("#btnImprimirReciboNota_ENCNDP_Fac").hide();
            $("#hddIdCorrNota_ENCNDP_Fac").val("");
            $("#hddIdTipoServicioSuministro_ENCNDP_Fac").val("");
            $("#txt_hddConsumo_ENCNDP_Fac").val("");
        },
        function(datar){
            ejecutarSuccessDefault(datar, 
                function(msg,datat){
                    $("#guardar_ENCNDP_Fac").button("option","disabled",false);
                    $("#buscarENCNDP_Fac").button("option","disabled",false);
                    $("#mensajesENCNDP_Fac").html(msg);
                    var obj=JSON.parse(datat);
                    var lista_importes=obj.data;
                    $("#txt_num_inscripcion_ENCNDP_Fac").val($("#txtNroInsBuscarENCNDP_Fac").val());
                    $("#txt_nombre_ENCNDP_Fac").val(obj.nombre_titular);
                    $("#txt_consumo_ENCNDP_Fac").val(obj.consumo);
                    $("#txt_origen_ENCNDP_Fac").val(obj.origen_consumo);
                    $("#txt_tipo_lectura_ENCNDP_Fac").val(obj.tipo_lectura);
                    $("#txt_fecha_ENCNDP_Fac").val(obj.fecha_lectura);
                    $("#txt_fecha_ant_ENCNDP_Fac").val(obj.fecha_lectura_ant);
                    $("#txt_impedimento_ENCNDP_Fac").val(obj.tipo_impedimento);
                    $("#txt_cant_unidad_ENCNDP_Fac").val(obj.cant_unidad_uso);
                    $("#txt_lectura_ENCNDP_Fac").val(obj.lectura);
                    $("#txt_lectura_ant_ENCNDP_Fac").val(obj.lectura_ant);               
                    $("#txt_consumo_area_ENCNDP_Fac").val(obj.consumo_area);
                    $("#txt_fecha_cancelado_ENCNDP_Fac").val(obj.fecha_cancelado);
                    $("#txt_ConsumoFacturadoEnNotaDebito_ENCNDP_Fac").val(obj.volumenFacturadoNota);
                    var ultimo = "";
                    var id_serv=parseInt(obj.id_servicio);
                    $("#txt_consumo_agua_ENCNDP_Fac").attr("disabled",false);
                    saltoSiguiente("#txt_consumo_agua_ENCNDP_Fac", "#guardar_ENCNDP_Fac", 'num');
                    ultimo  ="#txt_consumo_agua_ENCNDP_Fac";
                    $("#hddIdTipoServicioSuministro_ENCNDP_Fac").val(obj.id_servicio);                    
                    if(id_serv==3){
                        $("#txt_consumo_agua_ENCNDP_Fac").val(obj.consumo_desague);
                    }else{
                        $("#txt_consumo_agua_ENCNDP_Fac").val(obj.consumo);
                    }
                    $("#txt_hddConsumo_ENCNDP_Fac").val($("#txt_consumo_agua_ENCNDP_Fac").val());
                    if(parseInt(obj.consumo_area)>0){
                        $("#txt_consumo_area_ENCNDP_Fac").attr("disabled",false);
                        saltoSiguiente(ultimo, "#txt_consumo_area_ENCNDP_Fac", 'num');
                        saltoSiguiente("#txt_consumo_area_ENCNDP_Fac", "#guardar_ENCNDP_Fac", 'num');        
                    }
                    if(eval(obj.is_actual)){
                        $("#guardar_ENCNDP_Fac").button("option","disabled",false);
                    }else{
                        $("#guardar_ENCNDP_Fac").button("option","disabled",true);
                        $("#buscarENCNDP_Fac").button("option","disabled",false);
                        $("#txt_consumo_agua_ENCNDP_Fac").attr("disabled",true);
                        $("#txt_consumo_desague_ENCNDP_Fac").attr("disabled",true);
                        $("#txt_consumo_area_ENCNDP_Fac").attr("disabled",true);
                            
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
                    $("#listaImportesENCNDP_Fac").clearGridData();
                    $("#listaImportesENCNDP_Fac").trigger('reloadGrid');
                    $("#listaImportesENCNDP_Fac").jqGrid('setGridParam',{
                        data: lista_importes
                    });
                    $("#listaImportesENCNDP_Fac").trigger('reloadGrid');
                    $("#txt_consumo_agua_ENCNDP_Fac").focus();
                    if(obj.requiereNota){
                        $("#isGenerarNota_ENCNDP_Fac").attr("checked", true);
                    }
                    console.log("obj.id_servicio: " + obj.id_servicio);
                    if(obj.id_servicio !== parseInt(TIPOSERVICIO.AGUA_DESAGUE) && obj.id_servicio !== parseInt(TIPOSERVICIO.AGUA) && obj.id_servicio !== parseInt(TIPOSERVICIO.DESAGUE)){                        
                        var mensajeSuministroSinservicio = $("#mensajesENCNDP_Fac").html();
                        $("#mensajesENCNDP_Fac").html(mensajeSuministroSinservicio + "<span class=\u0027lbFracaso\u0027>" + "NO TIENE CONSUMOS GENERAdOS EN EL PERIODO SELECCIONADO" + "</span>");                                
                        $("#txt_consumo_agua_ENCNDP_Fac").attr("disabled", true);
                        $("#guardar_ENCNDP_Fac").button("option", "disabled", true);
                        $("#txtMesENCNDP_Fac").focus();
                    }else{                        
                        $("#txt_consumo_agua_ENCNDP_Fac").attr("disabled", false);
                        $("#guardar_ENCNDP_Fac").button("option", "disabled", false);
                    }
                }, function(msg){
                    $("#guardar_ENCNDP_Fac").button("option","disabled",true);
                    $("#buscarENCNDP_Fac").button("option","disabled",false);
                    $("#mensajesENCNDP_Fac").html(msg);                    
                    $("#listaImportesENCNDP_Fac").clearGridData();
                    $("#listaImportesENCNDP_Fac").trigger('reloadGrid');
                }, function(msg){
                    $("#guardar_ENCNDP_Fac").button("option","disabled",true);
                    $("#mensajesENCNDP_Fac").html(msg);
                });
        },
        function(){},function(){},false);
    
}

function inicializar_fac_emitirNotaPorProrrateoGenerado(objPeriodo){
    crearComponentesENCNDP_Fac(objPeriodo);
    asignarEventosENCNDP_Fac();
    bloquearComponentesENCNDP_Fac(true);
    iniciarENCNDP_Fac();
    habilitarComponentesENCNDP_Fac(false);
}
function bloquearComponentesENCNDP_Fac(flag){
    $("#txt_consumo_agua_ENCNDP_Fac").attr("disabled",flag);
    $("#txt_consumo_desague_ENCNDP_Fac").attr("disabled",flag);
    $("#txt_consumo_area_ENCNDP_Fac").attr("disabled",flag);
    $("#isGenerarNota_ENCNDP_Fac").attr("disabled",flag);
}
function iniciarENCNDP_Fac(){
    $("#txtNumSolicitudENCNDP_Fac").focus();
    $("#txtNroInsBuscarENCNDP_Fac").attr("disabled",true)
}
function crearTablaImportesReFacturacion_ENCNDP_Fac(){
    var lastSel;
    // $("#tablaUnidadUsoAUU_Cat").html("<table id='listUnidadesUsoAUU_Cat'></table><div id='plistUnidadesUsoAUU_Cat'></div>");    
    jQuery("#listaImportesENCNDP_Fac").jqGrid({            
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
        pager: "#plistaImportesENCNDP_Fac",
        viewrecords: true,
        pgbuttons: false,
        pgtext: null   ,
        
        onSelectRow: function(id){
            if(id && id!==lastSel){                    
                jQuery("#listaImportesENCNDP_Fac").saveRow(lastSel,true,'clientArray');   
                jQuery("#listaImportesENCNDP_Fac").editRow(id,true);
            }  
            lastSel=id;
        },
        modal: false,
        groupingView : {
            groupField : ['cod_cargo']
        }
    });
    $.addBtnImprimir("#listaImportesENCNDP_Fac");
}
