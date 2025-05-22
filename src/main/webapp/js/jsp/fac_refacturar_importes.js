/*
 * @autor pk
 */

function crearComponentesRFI_Fac(objPeriodo){
    $("#buscarRFI_Fac").button();
    $("#guardar_RFI_Fac").button();
    $("#btnImprimirReciboNota_RFI_Fac").button();
    $("#guardar_RFI_Fac").button("option","disabled",true);
            
    estilizaBoton("#buscarRFI_Fac",BTN.BUSCAR);
    estilizaBoton("#guardar_RFI_Fac", BTN.GENERAR);
    estilizaBoton("#btnImprimirReciboNota_RFI_Fac", BTN.IMPRIMIR);
    $("#btnImprimirReciboNota_RFI_Fac").hide();
    crearPeriodo("#txtMesRFI_Fac", "#txtHPeriodoRFI_Fac", "#txtAnioRFI_Fac", "#txtHPeriodoRFI_Fac", objPeriodo, "#txtNroInsBuscarRFI_Fac");
    crearTablaImportesReFacturacion_RFI_Fac();
    
    saltoSiguiente("#txt_consumo_agua_RFI_Fac", "#txt_consumo_desague_RFI_Fac", 'num');
    saltoSiguiente("#txt_consumo_desague_RFI_Fac", "#txt_consumo_area_RFI_Fac", 'num');
    saltoSiguiente("#txt_consumo_area_RFI_Fac", "#guardar_RFI_Fac", 'num',2);
    saltoSiguiente("#txtMotivo_RFI_Fac", "#guardar_RFI_Fac");
    crearDialogMensajeConfirmacion("#dialog-refacturar_importes_RFI_Fac", null,
        function(){
            $("#dialog-refacturar_importes_RFI_Fac").dialog("close");
            refacturar_RFI_Fac();            
        },
        null,
        "&#191; EST&Aacute; SEGURO DE REFACTURAR LOS IMPORTES DEL SUMINISTRO?");
    saltoSiguiente("#txtNroInsBuscarRFI_Fac", "#buscarRFI_Fac");
    buscaEscogeSuministro({
        input:'#txtNroInsBuscarRFI_Fac',
        btn:'#buscarRFI_Fac'
    });
    $(".classOcultaFilasRFI_Fac").hide();
}

function asignarEventosRFI_Fac(){
    $("#buscarRFI_Fac").click(function(){
        var prueba =[];
        prueba.push({
            id:"#txtMesRFI_Fac" , 
            descripcion : "MES"
        });
        prueba.push({
            id:"#txtAnioRFI_Fac" , 
            descripcion : "A&Ntilde;O"
        });
        prueba.push({
            id:"#txtNroInsBuscarRFI_Fac" , 
            descripcion : "N&deg;_DE_INSCRIPCI&Oacute;N"
        });
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajesRFI_Fac").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            buscarRFI_Fac();
        }
        
    });
    $("#guardar_RFI_Fac").click(function(){
        var prueba =[];
        prueba.push({
            id:"#txtMesRFI_Fac" , 
            descripcion : "MES"
        });
        prueba.push({
            id:"#txtAnioRFI_Fac" , 
            descripcion : "A&Ntilde;O"
        });
        prueba.push({
            id:"#txtNroInsBuscarRFI_Fac" , 
            descripcion : "N&deg;_DE_INSCRIPCI&Oacute;N"
        });
        prueba.push({
            id:"#txtMotivo_RFI_Fac" , 
            descripcion : "MOTIVO_REFACTURACI&Oacute;N"
        });
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajesRFI_Fac").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            $("#dialog-refacturar_importes_RFI_Fac").dialog("open");
        }
        
    });
    $("#btnImprimirReciboNota_RFI_Fac").click(function () {
        var idCorrNota =$("#hddIdCorrNota_RFI_Fac").val();        
        $.download('GenerarRep_Fact_Nota.htm','filename=reporte&format=pdf&id_corr_nota='+idCorrNota,"btnImprimirReciboNotaEN_Fac","mensajesRFI_Fac","GENERANDO NOTA ",
            "NOTA GENERADA SATISFACTORIAMENTE","OCURRI&Oacute; UN ERROR EL GENERAR NOTA");    
    });
}

function refacturar_RFI_Fac(){
    var data={
        num_inscripcion:$("#txt_num_inscripcion_RFI_Fac").val(),
        consumo_agua:$("#txt_consumo_agua_RFI_Fac").val(),
//        consumo_desague:$("#txt_consumo_desague_RFI_Fac").val(),
        consumo_area:$("#txt_consumo_area_RFI_Fac").val(),
        generarNota:$("#isGenerarNota_RFI_Fac").is(":checked")? true: false,
        idTipoServicioSuministro: $("#hddIdTipoServicioSuministro_RFI_Fac").val(),
        id_periodo_anio:$("#txtAnioRFI_Fac").val(),
        id_periodo_mes:$("#txtMesRFI_Fac").val(),
        consumo_anterior: $("#txt_hddConsumo_RFI_Fac").val(),
        motivo_refacturacion:esn($("#txtMotivo_RFI_Fac").val()),
        numSolicitud: 0
    };
    ajaxGeneral("refacturar_importes.htm", data, 
        function(){
            
            $("#guardar_RFI_Fac").button("option","disabled",true);
            $("#buscarRFI_Fac").button("option","disabled",true);
            $("#mensajesRFI_Fac").html("<span class='lbinfo'>REFACTURANDO IMPORTES DEL CLIENTE...</span>");
            $("#hddIdCorrNota_RFI_Fac").val("");
            $("#btnImprimirReciboNota_RFI_Fac").hide();
        },
        function(datar){
            ejecutarSuccessDefault(datar,
                function(msg,datare){
                    $("#mensajesRFI_Fac").html(msg);
                    if(datare !== null && $.trim(datare).length>0){
                        $("#hddIdCorrNota_RFI_Fac").val(datare);
                        $("#btnImprimirReciboNota_RFI_Fac").show();
                    }
                    
                    //buscarRFI_Fac();
                    $("#mensajesRFI_Fac").html(msg);
                },function(msg){
                    $("#mensajesRFI_Fac").html(msg);
                }, function(msg){
                    $("#mensajesRFI_Fac").html(msg);
                });
        }, 
        function(){},
        function(){
            $("#buscarRFI_Fac").button("option","disabled",false);
        },true);
    
}
function limpiarRFI_Fac(){
    $(".txtCajasRFI_Fac").val("");
}
function buscarRFI_Fac(){
        ajaxGeneral("buscarImportesPreFacturados.htm", {
            num_inscripcion:$("#txtNroInsBuscarRFI_Fac").val(),
            mes:$("#txtMesRFI_Fac").val(),
            anio:$("#txtAnioRFI_Fac").val()
        },
        function(){
            $("#guardar_RFI_Fac").button("option","disabled",true);
            $("#buscarRFI_Fac").button("option","disabled",true);
            limpiarRFI_Fac();
            $("#txt_consumo_agua_RFI_Fac").attr("disabled",true);
            $("#txtMotivo_RFI_Fac").attr("disabled",true);
            $("#txt_consumo_desague_RFI_Fac").attr("disabled",true);
            $("#txt_consumo_area_RFI_Fac").attr("disabled",true);
            $("#mensajesRFI_Fac").html("<span class='lbinfo'>CARGANDO DATOS DEL CLIENTE...</span>");
            $("#isGenerarNota_RFI_Fac").attr("checked", false);
            $("#isGenerarNota_RFI_Fac").attr("disabled",true);
            $("#btnImprimirReciboNota_RFI_Fac").hide();
            $("#hddIdCorrNota_RFI_Fac").val("");
            $("#hddIdTipoServicioSuministro_RFI_Fac").val("");
            $("#txt_hddConsumo_RFI_Fac").val("");
            $("#txtMotivo_RFI_Fac").val("");
        },
        function(datar){
            ejecutarSuccessDefault(datar, 
                function(msg,datat){
                    $("#guardar_RFI_Fac").button("option","disabled",false);
                    $("#buscarRFI_Fac").button("option","disabled",false);
                    $("#mensajesRFI_Fac").html(msg);
                    var obj=JSON.parse(datat);
                    var lista_importes=obj.data;
                    $("#txt_num_inscripcion_RFI_Fac").val($("#txtNroInsBuscarRFI_Fac").val());
                    $("#txt_nombre_RFI_Fac").val(obj.nombre_titular);
                    $("#txt_consumo_RFI_Fac").val(obj.consumo);
                    $("#txt_origen_RFI_Fac").val(obj.origen_consumo);
                    $("#txt_tipo_lectura_RFI_Fac").val(obj.tipo_lectura);
                    $("#txt_fecha_RFI_Fac").val(obj.fecha_lectura);
                    $("#txt_fecha_ant_RFI_Fac").val(obj.fecha_lectura_ant);
                    $("#txt_impedimento_RFI_Fac").val(obj.tipo_impedimento);
                    $("#txt_cant_unidad_RFI_Fac").val(obj.cant_unidad_uso);
                    $("#txt_lectura_RFI_Fac").val(obj.lectura);
                    $("#txt_lectura_ant_RFI_Fac").val(obj.lectura_ant);               
                    $("#txt_consumo_area_RFI_Fac").val(obj.consumo_area);
                    
                    var ultimo = "";
                    var id_serv=parseInt(obj.id_servicio);
                    $("#txt_consumo_agua_RFI_Fac").attr("disabled",false);
                    $("#txtMotivo_RFI_Fac").attr("disabled",false);
                    saltoSiguiente("#txt_consumo_agua_RFI_Fac", "#txtMotivo_RFI_Fac", 'num');
                    ultimo  ="#txt_consumo_agua_RFI_Fac";
                    $("#hddIdTipoServicioSuministro_RFI_Fac").val(obj.id_servicio);
                    if(id_serv==3){
                        $("#txt_consumo_agua_RFI_Fac").val(obj.consumo_desague);
                    }else{
                        $("#txt_consumo_agua_RFI_Fac").val(obj.consumo);
                    }
                    $("#txt_hddConsumo_RFI_Fac").val($("#txt_consumo_agua_RFI_Fac").val());
                    if(parseInt(obj.consumo_area)>0){
                        $("#txt_consumo_area_RFI_Fac").attr("disabled",false);
                        saltoSiguiente(ultimo, "#txt_consumo_area_RFI_Fac", 'num');
                        saltoSiguiente("#txt_consumo_area_RFI_Fac", "#guardar_RFI_Fac", 'num');        
                    }
                    if(eval(obj.is_actual)){
                        $("#guardar_RFI_Fac").button("option","disabled",false);
                    }else{
                        $("#guardar_RFI_Fac").button("option","disabled",true);
                        $("#buscarRFI_Fac").button("option","disabled",false);
                        $("#txt_consumo_agua_RFI_Fac").attr("disabled",true);
                        $("#txtMotivo_RFI_Fac").attr("disabled",true);
                        $("#txt_consumo_desague_RFI_Fac").attr("disabled",true);
                        $("#txt_consumo_area_RFI_Fac").attr("disabled",true);
                            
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
                    $("#listaImportesRFI_Fac").clearGridData();
                    $("#listaImportesRFI_Fac").trigger('reloadGrid');
                    $("#listaImportesRFI_Fac").jqGrid('setGridParam',{
                        data: lista_importes
                    });
                    $("#listaImportesRFI_Fac").trigger('reloadGrid');
                    $("#txt_consumo_agua_RFI_Fac").focus();
                    if(obj.requiereNota){
                        $("#isGenerarNota_RFI_Fac").attr("checked", true);
                    }
                }, function(msg){
                    $("#guardar_RFI_Fac").button("option","disabled",true);
                    $("#buscarRFI_Fac").button("option","disabled",false);
                    $("#mensajesRFI_Fac").html(msg);                    
                    $("#listaImportesRFI_Fac").clearGridData();
                    $("#listaImportesRFI_Fac").trigger('reloadGrid');
                }, function(msg){
                    $("#guardar_RFI_Fac").button("option","disabled",true);
                    $("#mensajesRFI_Fac").html(msg);
                });
        },
        function(){},function(){},false);
    
}

function inicializar_fac_ReFacturar_Importes(objPeriodo){
    crearComponentesRFI_Fac(objPeriodo);
    asignarEventosRFI_Fac();
    bloquearComponentesRFI_Fac(true);
    iniciarRFI_Fac();
}
function bloquearComponentesRFI_Fac(flag){
    $("#txt_consumo_agua_RFI_Fac").attr("disabled",flag);
    $("#txtMotivo_RFI_Fac").attr("disabled",flag);
    $("#txt_consumo_desague_RFI_Fac").attr("disabled",flag);
    $("#txt_consumo_area_RFI_Fac").attr("disabled",flag);
    $("#isGenerarNota_RFI_Fac").attr("disabled",flag);
}
function iniciarRFI_Fac(){
    $("#txtNroInsBuscarRFI_Fac").focus();
}
function crearTablaImportesReFacturacion_RFI_Fac(){
    var lastSel;
    // $("#tablaUnidadUsoAUU_Cat").html("<table id='listUnidadesUsoAUU_Cat'></table><div id='plistUnidadesUsoAUU_Cat'></div>");    
    jQuery("#listaImportesRFI_Fac").jqGrid({            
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
        pager: "#plistaImportesRFI_Fac",
        viewrecords: true,
        pgbuttons: false,
        pgtext: null   ,
        
        onSelectRow: function(id){
            if(id && id!==lastSel){                    
                jQuery("#listaImportesRFI_Fac").saveRow(lastSel,true,'clientArray');   
                jQuery("#listaImportesRFI_Fac").editRow(id,true);
            }  
            lastSel=id;
        },
        modal: false,
        groupingView : {
            groupField : ['cod_cargo']
        }
    });
    $.addBtnImprimir("#listaImportesRFI_Fac");
}
