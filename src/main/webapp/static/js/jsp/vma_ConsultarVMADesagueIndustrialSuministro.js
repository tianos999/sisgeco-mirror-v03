function inicia_adminDesagueIndustrialSuministro_CDESAIND_VMA(num_inscripcion,lista,lista_estado_inspeccion){    
    
    crearComponentesCDESAIND_VMA(lista,lista_estado_inspeccion);
    asignarEventosCDESAIND_VMA();        
    reiniciarCDESAIND_VMA();
    if($.trim(num_inscripcion).length>0)
        muestraSuministroCDESAIND_VMA(num_inscripcion);
}

function reiniciarCDESAIND_VMA(){
 
    $("#divDatosCDESAIND_VMA").find(":input").val("");
    
    setMensaje("#mensajeCDESAIND_VMA", "INGRESE NUMERO DE INSCRIPCION", 1);
    adcoui("#btnBuscarCDESAIND_VMA", true);
    $("#txtNumInscripcionCDESAIND_VMA").removeAttr("disabled");
    $("#txtNumInscripcionCDESAIND_VMA").val("");
    $("#txtNumInscripcionCDESAIND_VMA").focus();
    
    gotoHead();
    
}

function crearComponentesCDESAIND_VMA(lista_desagueIndustrial,lista_estado_inspeccion){
    $("#btnBuscarCDESAIND_VMA").button();     
    $("#btnCerrarCDESAIND_VMA").button();
    estilizaBoton("#btnBuscarCDESAIND_VMA", BTN.BUSCAR);
    estilizaBoton("#btnCerrarCDESAIND_VMA", BTN.CANCELAR);
    crear_TablaInspecciones_CDESAIND_VMA("#tabla_inspecciones_CDESAIND_VMA", "#ptabla_inspecciones_CDESAIND_VMA");
    crearDialogMensajeConfirmacion("#dialog-salirAdminDesagueIndustrialSuministro_CDESAIND_VMA", null,function(){
         cerrarPestania();
    },null,"&#191; DESEA SALIR DE CONSULTAR VMA DE DESAG\xDCE INDUSTRIAL?");
}

function asignarEventosCDESAIND_VMA(){
 
    saltoSiguiente("#txtNumInscripcionCDESAIND_VMA", "#btnBuscarCDESAIND_VMA", 'num');
    saltoSiguiente("#txtIdLongitudDCDESAIND_VMA", "#btnCerrarCDESAIND_VMA", 'num');
    saltoSiguiente("#txtIdLongitudACDESAIND_VMA", "#btnCerrarCDESAIND_VMA", 'num');  
    saltoSiguiente("#txtFechaInspeccionCDESAIND_VMA", "#txtHoraInspeccionCDESAIND_VMA", 'num');  
    saltoSiguiente("#txt_ayg_CDESAIND_VMA", "#txt_dbo_CDESAIND_VMA", 'num',2);  
    saltoSiguiente("#txt_dbo_CDESAIND_VMA", "#txt_dqo_CDESAIND_VMA", 'num',2);  
    saltoSiguiente("#txt_dqo_CDESAIND_VMA", "#txt_sst_CDESAIND_VMA", 'num',2);
    saltoSiguiente("#txt_ayg_CDESAIND_VMA", "#txt_dqo_CDESAIND_VMA", 'num',2);  
    saltoSiguiente("#txt_dqo_CDESAIND_VMA", "#txt_sst_CDESAIND_VMA", 'num',2);  
    
    buscaEscogeSuministro({
        input:'#txtNumInscripcionCDESAIND_VMA',
        btn:'#btnBuscarCDESAIND_VMA'
    });
    $("#btnBuscarCDESAIND_VMA").click(function(){
        if(trim($("#txtNumInscripcionCDESAIND_VMA").val()) != ''){
            $("#btnBuscarCDESAIND_VMA").blur();
            var numInscripcion = trim($("#txtNumInscripcionCDESAIND_VMA").val());
            muestraSuministroCDESAIND_VMA(numInscripcion);
        }
        else if(!isNumeric($("#txtNumInscripcionCDESAIND_VMA").val())){                
            $("#mensajeCDESAIND_VMA").html("<span class='lbFracaso'>SUMINISTRO DEBE SER NUMERO</span>");
            $("#txtNumInscripcionCDESAIND_VMA").focus();
        }
        else{
            $("#mensajeCDESAIND_VMA").html("<span class='lbFracaso'>INGRESE SUMINISTRO</span>");
            $("#txtNumInscripcionCDESAIND_VMA").focus();
        }
    });
    
    $("#btnCerrarCDESAIND_VMA").click(function(){
        $("#dialog-salirAdminDesagueIndustrialSuministro_CDESAIND_VMA").dialog("open");
    });
        
    $("#txtHoraInspeccionCDESAIND_VMA").keypress(function(event){
        if(event.which==13 || event.keyCode==9){
            if(validaHora(this,$("#txtHoraInspeccionCDESAIND_VMA").val(),"#txtFormatoCDESAIND_VMA")){
                $("#txt_ayg_CDESAIND_VMA").focus();
            }else{
                $("#txtHoraInspeccionCDESAIND_VMA").focus();
            }
            return false;
        }
    });
    $("#txtHoraInspeccionCDESAIND_VMA").blur(function(event){
        if(validaHora(this,$("#txtHoraInspeccionCDESAIND_VMA").val(),"#txtFormatoCDESAIND_VMA")){
            $("#txt_ayg_CDESAIND_VMA").focus();
        }else{
            $("#txtHoraInspeccionCDESAIND_VMA").focus();
            
        }
    });        
}

function crear_TablaInspecciones_CDESAIND_VMA(nombre_tabla,pie_tabla){
    jQuery(nombre_tabla).jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',            
        height: 'auto',
        rownumbers: true,
        width:760,
        rowNum: 20,
        rowList: [20,40],                        
        colNames:['IDKEY','ID','FECHA DE TOMA DE MUESTRA','ESTADO','DBO','DQO','SST','AYG','FACTOR','TIPO DE TOMA DE MUESTRA','FECHA REGISTRO','DNI OPERADOR','NOMBRE OPERADOR'],
        colModel:[
        {
            name:'id',
            index:'id',
            width:10,
            sorttype:"int",
            align:'center',
            key:true,
            hidden:true
        },    
        {
            name:'id_input',
            index:'id_input',
            width:60,sorttype:"int",
            align:'center'
        },    
        {
            name:'fechaInspeccion',
            index:'fechaInspeccion',
            width:160,
            align:'center'
        },

        {
            name:'id_estado',
            index:'id_estado',
            width:100,
            align:'center'
        },

        {
            name:'dbo',
            index:'dbo',
            width:60,
            align:'center'
        },

        {
            name:'dqo',
            index:'dqo',
            width:60,
            align:'center'
        },

        {
            name:'sst',
            index:'sst',
            width:60,
            align:'center'
        },
        {
            name:'ayg',
            index:'ayg',
            width:60,
            align:'center'
        },
        {
            name:'factorAjuste',
            index:'factorAjuste',
            width:60,
            sorttype:"int",
            align:'center'
        },
        {
            name:'tipoTomaMuestra',
            index:'tipoTomaMuestra',
            width:60,
            sorttype:"int",
            align:'center',
            hidden:true
        },
        {
            name:'fechaRegistro',
            index:'fechaRegistro',
            width:100,
            align:'center'
        },
        {
            name:'dniOperador',
            index:'dniOperador',
            width:60,
            sorttype:"int",
            align:'center',
            hidden:true
        },
        {
            name:'nombreOperador',
            index:'nombreOperador',
            width:60,
            sorttype:"int",
            align:'center',
            hidden:true
        }
        ],
        pager: pie_tabla,
        viewrecords: true,
        shrinkToFit: false,
        forceFit: true,
        onSelectRow: function(id){            
            /*if(id && id!==lastSel){                    
                jQuery(nombre_tabla).saveRow(lastSel,true,'clientArray');   
                jQuery(nombre_tabla).editRow(id,true);
            }  
            lastSel=id*/
        },
        modal: false,
        groupingView : {
            groupField : ['fechaInspeccion']
        }
    });
    $.addBtnImprimir(nombre_tabla);
}

function evaluarCamposGuardarCDESAIND_VMA(){
    var verificar_CDESAIND_VMA = [
   

    {
        id:"#txtidEstadoInspeccionCDESAIND_VMA" , 
        descripcion : "ID_ESTADO_INSPECCION"
    },

    {
        id:"#txtFechaInspeccionCDESAIND_VMA" , 
        descripcion : "FECHA_INSPECCI\xD3N"
    },

    {
        id:"#txt_dbo_CDESAIND_VMA" , 
        descripcion : "DBO"
    },

    {
        id:"#txtHoraInspeccionCDESAIND_VMA" , 
        descripcion : "HORA"
    },

    {
        id:"#txt_dqo_CDESAIND_VMA" , 
        descripcion : "DQO"
    },

    {
        id:"#txt_ayg_CDESAIND_VMA" , 
        descripcion : "AYG"
    },

    {
        id:"#txt_sst_CDESAIND_VMA" , 
        descripcion : "SST"
    }    
    ];
   
    var mensaje = evaluarCamposVacios(verificar_CDESAIND_VMA);   
    if($.trim(mensaje).length!=0){
        setMensaje("#mensajeCDESAIND_VMA","CAMPOS FALTANTES: "+mensaje, 3); 
        return false;
    }else{
        setMensaje("#","", 0);
        return true;
    }
}

function muestraSuministroCDESAIND_VMA(num_inscripcion){
    $("#txtNumInscripcionCDESAIND_VMA").val(num_inscripcion);
    ajaxGeneral("cargarDatos_AdminDesaIndusSuministro.htm", {
            numInscripcion:num_inscripcion
        }, 
        function(){
            bloqueaContenedor("#divAdminSumin_CDESAIND_VMA");
            $("#mensajeCDESAIND_VMA").html("<span class='lbinfo2'>BUSCANDO SUMINISTRO...</span>");  
            $("#btnBuscarCDESAIND_VMA").button("option","disabled",true);
            $("#btnCerrarCDESAIND_VMA").button("option","disabled",true);
            $("#txtnum_inscripcionCDESAIND_VMA").val('');
            $("#txtNombreCDESAIND_VMA").val('');
            $("#txtDirCDESAIND_VMA").val('');
            $("#txtCodCatCDESAIND_VMA").val('');
            $("#txtTipoSuministroCDESAIND_VMA").val('');
            $("#txtTipoServicioCDESAIND_VMA").val('');
            $("#txthiddenConexion_VMA").val('');
            $("#txthiddenConexionDesc_CDESAIND_VMA").val('');
            $("#txthidennMarcoTapa_CDESAIND_VMA").val('');
            $("#txthidennMarcoTapaDesc_CDESAIND_VMA").val('');
            $("#txthiddenMaterial_CDESAIND_VMA").val('');
            $("#txthiddenMaterialDesc_CDESAIND_VMA").val('');
            $("#txthiddenUbicacion_CDESAIND_VMA").val('');
            $("#txthiddenUbicacionDesc_CDESAIND_VMA").val('');
            $("#txthiddenEstadoCaja_CDESAIND_VMA").val('');
            $("#txthiddenEstadoCajaDesc_CDESAIND_VMA").val('');
            $("#txthiddenTipoCaja_CDESAIND_VMA").val('');
            $("#txthiddenTipoCajaDesc_CDESAIND_VMA").val('');
            $("#txtUltimoFactorAjusteFacturadoCDESAIND_VMA").val('');
            $("#txtUltimoPeriodoFacturacionFactorAjusteCDESAIND_VMA").val('');
            $("#txtNumInscripcionCDESAIND_VMA").focus();
            //$("#").focus();
            //$("#formCDESAIND_VMA").get(0).reset();
            $("#tabla_inspecciones_CDESAIND_VMA").clearGridData();
            $("#tabla_inspecciones_CDESAIND_VMA").trigger('reloadGrid');              
        }, 
        function(datare){
            ejecutarSuccessDefault(datare, 
                function(msg,data){

                    var datax=JSON.parse(data);
                    var data1 = datax.data1;
                    var data2 = datax.data2;
                    var data3 = datax.data3;
                    var data4 = datax.data4;

                    $("#mensajeCDESAIND_VMA").html(msg);               
                    $("#txtnum_inscripcionCDESAIND_VMA").val(num_inscripcion);
                    $("#txtNombreCDESAIND_VMA").val(data1.dni_cliente+" - "+data1.nombreCliente);
                    $("#txtCodCatCDESAIND_VMA").val(data1.codCatastral);
                    $("#txtDirCDESAIND_VMA").val(data1.direccionPredio); 
                    $("#txtTipoSuministroCDESAIND_VMA").val(data1.descTipoSuministro);
                    $("#txtTipoServicioCDESAIND_VMA").val(data1.descTipoServicio);
                    $("#txtUltimoFactorAjusteFacturadoCDESAIND_VMA").val(data4.ultimoFactorAjusteFacturado);
                    $("#txtUltimoPeriodoFacturacionFactorAjusteCDESAIND_VMA").val(data4.ultimoPeriodoFacturacionFactorAjuste);

                    $("#txthiddenConexion_VMA").val(data3.conexion);
                    $("#txthidennMarcoTapa_CDESAIND_VMA").val(data3.marcoTapa);
                    $("#txthiddenMaterial_CDESAIND_VMA").val(data3.material);
                    $("#txthiddenUbicacion_CDESAIND_VMA").val(data3.ubicacion);
                    $("#txthiddenEstadoCaja_CDESAIND_VMA").val(data3.estadoCaja);
                    $("#txthiddenTipoCaja_CDESAIND_VMA").val(data3.tipoCaja);
                    $("#txthiddenConexionDesc_CDESAIND_VMA").val(data3.desc_conexion);
                    $("#txthidennMarcoTapaDesc_CDESAIND_VMA").val(data3.desc_material_marcotapa);
                    $("#txthiddenMaterialDesc_CDESAIND_VMA").val(data3.desc_material);
                    $("#txthiddenUbicacionDesc_CDESAIND_VMA").val(data3.desc_ubicacion_caja);
                    $("#txthiddenEstadoCajaDesc_CDESAIND_VMA").val(data3.desc_estadocaja);
                    $("#txthiddenTipoCajaDesc_CDESAIND_VMA").val(data3.desc_tipocaja);
                    var estadoTrampaGrasa = data3.trampaGrasa;
                    var existePuntoMuestreo = data3.puntoMuestreo;
                    if(estadoTrampaGrasa)$("#chkhiddenTrampaGrasa_CDESAIND_VMA").prop("checked", true);                
                    else $("#chkhiddenTrampaGrasa_CDESAIND_VMA").prop("checked", false);                
                    if(existePuntoMuestreo)$("#chkhiddenPuntoMuestreo_CDESAIND_VMA").prop("checked", true);
                    else $("#chkhiddenPuntoMuestreo_CDESAIND_VMA").prop("checked", false);                
                    desbloqueaContenedor("#divAdminSumin_CDESAIND_VMA");

                    if(data2!==null){
                        for(var i in data2){
                            data2[i].id_input="<input type='button' class=btnTr name='btn"+data2[i].id+"_CDESAIND_VMA' id='btn"+data2[i].id+"_CDESAIND_VMA' value='"+data2[i].id+"' onclick=consultarDetalle_CDESAIND_VMA(this.value);  />";
//                            data2[i].btnImprimirInspeccionVMA='<button id=\x27btnPrintInspeccionVMA'+data2[i].id+'\x27 class=\u0027btnprint\u0027 type=\u0027button\u0027 title=\u0027Imprimir\u0027  onclick="imprimirInspeccion_CDESAIND_VMA(\''+data2[i].id+'\',\'btnPrintInspeccionVMA'+data2[i].id+'\');"><span class=\x27ui-icon ui-icon-print\x27></span></button>';                    
                            data2[i].factorAjuste=data2[i].factorAjuste+" %";
                        }                        
                        $("#tabla_inspecciones_CDESAIND_VMA").jqGrid('setGridParam',{
                            data: data2
                        });
                        $("#tabla_inspecciones_CDESAIND_VMA").trigger('reloadGrid');
                    }   

                    $("#btnBuscarCDESAIND_VMA").button("option","disabled",false);
                    if(!data3.conexionDesagueEsTipoDesechoIndustrial){
                        $("#mensajeCDESAIND_VMA").html("<span class='lbFracaso'>LA CONEXI\xD3N DE DESAG\xDCE DEL SUMINISTRO NO ES DEL TIPO DESECHO INDUSTRIAL</span>");
                    }

                },                    
                function(msg){
                    $("#mensajeCDESAIND_VMA").html(msg);
                    desbloqueaContenedor("#divAdminSumin_CDESAIND_VMA");

                }, function(msg){
                    $("#mensajeCDESAIND_VMA").html(msg);
                }
            );
        }, 
        function(){
            $("#formACDESAIND_VMA").find(":input").attr("disabled", "disabled");
            $("#formDCDESAIND_VMA").find(":input").attr("disabled", "disabled");
        }, 
        function(){
            $("#btnBuscarCDESAIND_VMA").button("option","disabled",false);
            $("#btnCerrarCDESAIND_VMA").button("option","disabled",false);
        }
    );          
}
function consultarDetalle_CDESAIND_VMA(id_inspeccion){         
    var data={
        id: id_inspeccion,
        factorAjuste:$("#tabla_inspecciones_CDESAIND_VMA").getRowData(id_inspeccion).factorAjuste,
        num_inscripcion:$("#txtnum_inscripcionCDESAIND_VMA").val(),
        nombre:$("#txtNombreCDESAIND_VMA").val(),
        conexion: $("#txthiddenConexion_VMA").val(),
        marcoTapa: $("#txthidennMarcoTapa_CDESAIND_VMA").val(),
        material: $("#txthiddenMaterial_CDESAIND_VMA").val(),
        ubicacion: $("#txthiddenUbicacion_CDESAIND_VMA").val(),
        estadoCaja: $("#txthiddenEstadoCaja_CDESAIND_VMA").val(),
        tipoCaja: $("#txthiddenTipoCaja_CDESAIND_VMA").val(),
        tipoTomaMuestra: $("#tabla_inspecciones_CDESAIND_VMA").getRowData(id_inspeccion).tipoTomaMuestra,
        flagTrampaGrasa: $("#chkhiddenTrampaGrasa_CDESAIND_VMA").is(':checked'),
        existePuntoMuestreo: $("#chkhiddenPuntoMuestreo_CDESAIND_VMA").is(':checked'),
        estadoInspeccion:$("#tabla_inspecciones_CDESAIND_VMA").getRowData(id_inspeccion).id_estado=="TERMINADA",
        dniOperador:$("#tabla_inspecciones_CDESAIND_VMA").getRowData(id_inspeccion).dniOperador,
        nombreOperador:$("#tabla_inspecciones_CDESAIND_VMA").getRowData(id_inspeccion).nombreOperador
    };
    cargaDinamicoComercial($("#txtIdFlujoCDESAIND_VMA").val(),"accionConsultarInspeccionIndustrialDetalle","#divAdminSumin_CDESAIND_VMA",data);
}

function imprimirInspeccion_CDESAIND_VMA(idCorrDesagueIndustrialInspeccion,boton){  
    if(idCorrDesagueIndustrialInspeccion.length===0){
        setMensaje("#mensajeCDESAIND_VMA","NO SE PUEDE IMPRIMIR INSPECCION, NUMERO DE INSPECI\xd3N", 2);
        return;
    }
    $("#mensajeCDESAIND_VMA").html("");            
    $.download('GenerarReporteInspeccionVMA.htm','filename=reporte&format=pdf&idCorrDesagueIndustrialInspeccion=' + idCorrDesagueIndustrialInspeccion,boton,
        "mensajeCDESAIND_VMA","GENERANDO REPORTE DE INSPECCION VMA...","REPORTE DE INSPECCION VMA GENERADO CORRECTAMENTE","OCURRIO UN ERROR AL GENERAR REPORTE DE INSPECCION VMA");

}