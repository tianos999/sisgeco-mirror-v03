var AGUA_DESAGUE = 1;
var AGUA = 2;
var DESAGUE = 3;

function inicia_adminDesagueIndustrialSuministro_ADIS_VMA(num_inscripcion,lista,lista_estado_inspeccion){    
    
    crearComponentesADIS_VMA(lista,lista_estado_inspeccion);
    asignarEventosADIS_VMA();        
    reiniciarADIS_VMA();
    if($.trim(num_inscripcion).length>0)
        muestraSuministroADIS_VMA(num_inscripcion);
}

function reiniciarADIS_VMA(){
 
    $("#divDatosADIS_VMA").find(":input").val("");
    
    setMensaje("#mensajeADIS_VMA", "INGRESE NUMERO DE INSCRIPCION", 1);
    adcoui("#btnNuevoADIS_VMA", false);
    adcoui("#btnCerrarADIS_VMA", false);
    adcoui("#btnBuscarADIS_VMA", true);
    $("#txtNumInscripcionADIS_VMA").removeAttr("disabled");
    $("#txtNumInscripcionADIS_VMA").val("");
    $("#txtNumInscripcionADIS_VMA").focus();
    
    gotoHead();
    
}

function crearComponentesADIS_VMA(lista_desagueIndustrial,lista_estado_inspeccion){
    /*
    crearDialogMensajeConfirmacion("#dialog-ConfirmaNuevoADIS_VMA",null,function(){
        reiniciarADIS_VMA();
    }, null, "&#191;DESEA RECARGAR PARA BUSCAR CONEXIONES DE UN NUEVO SUMINISTRO?");    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarADIS_VMA", null,
        function(){
            $("#dialog-ConfirmaGuardarADIS_VMA").dialog("close");
            guardarInspeccionADIS_VMA();
        },null,"&#191;ESTA SEGURO QUE DESEA ACTUALIZAR?");*/
    
    $("#btnBuscarADIS_VMA").button();     
    $("#btnCerrarADIS_VMA").button();         
    $("#btnNuevoADIS_VMA").button();    
    
    estilizaBoton("#btnNuevoADIS_VMA", BTN.NUEVO);
    estilizaBoton("#btnBuscarADIS_VMA", BTN.BUSCAR);
    estilizaBoton("#btnCerrarADIS_VMA", BTN.CANCELAR);
    crear_TablaInspecciones_ADIS_VMA("#tabla_inspecciones_ADIS_VMA", "#ptabla_inspecciones_ADIS_VMA");
    crearDialogMensajeConfirmacion("#dialog-salirAdminDesagueIndustrialSuministro_VMA", null,function(){
         cerrarPestania();
    },null,"&#191; DESEA SALIR DE REGISTRAR VMA DE DESAG\xDCE INDUSTRIAL?");
}

function asignarEventosADIS_VMA(){
 
    saltoSiguiente("#txtNumInscripcionADIS_VMA", "#btnBuscarADIS_VMA", 'num');
    saltoSiguiente("#txtIdLongitudDADIS_VMA", "#btnCerrarADIS_VMA", 'num');
    saltoSiguiente("#txtIdLongitudAADIS_VMA", "#btnCerrarADIS_VMA", 'num');  
    saltoSiguiente("#txtFechaInspeccionADIS_VMA", "#txtHoraInspeccionADIS_VMA", 'num');  
    saltoSiguiente("#txt_ayg_ADIS_VMA", "#txt_dbo_ADIS_VMA", 'num',2);  
    saltoSiguiente("#txt_dbo_ADIS_VMA", "#txt_dqo_ADIS_VMA", 'num',2);  
    saltoSiguiente("#txt_dqo_ADIS_VMA", "#txt_sst_ADIS_VMA", 'num',2);  
    saltoSiguiente("#txt_sst_ADIS_VMA", "#btnNuevoADIS_VMA", 'num',2);  
    
    saltoSiguiente("#txt_ayg_ADIS_VMA", "#txt_dqo_ADIS_VMA", 'num',2);  
    saltoSiguiente("#txt_dqo_ADIS_VMA", "#txt_sst_ADIS_VMA", 'num',2);  
    
    buscaEscogeSuministro({
        input:'#txtNumInscripcionADIS_VMA',
        btn:'#btnBuscarADIS_VMA'
    });
    $("#btnBuscarADIS_VMA").click(function(){
        if(trim($("#txtNumInscripcionADIS_VMA").val()) != ''){
            $("#btnBuscarADIS_VMA").blur();
            $("#btnCerrarADIS_VMA").button("option","disabled",true);
            $("#btnNuevoADIS_VMA").button("option","disabled",true);
            var numInscripcion = trim($("#txtNumInscripcionADIS_VMA").val());
            muestraSuministroADIS_VMA(numInscripcion);
        }
        else if(!isNumeric($("#txtNumInscripcionADIS_VMA").val())){                
            $("#mensajeADIS_VMA").html("<span class='lbFracaso'>SUMINISTRO DEBE SER NUMERO</span>");
            $("#txtNumInscripcionADIS_VMA").focus();
        }
        else{
            $("#mensajeADIS_VMA").html("<span class='lbFracaso'>INGRESE SUMINISTRO</span>");
            $("#txtNumInscripcionADIS_VMA").focus();
        }
    });
    
    $("#btnNuevoADIS_VMA").click(function(){
        
        var data={
            id: "POR GENERAR",
            factorAjuste:"POR CALCULAR",
            num_inscripcion:$("#txtnum_inscripcionADIS_VMA").val(),
            nombre:$("#txtNombreADIS_VMA").val(),
            conexion: $("#txthiddenConexion_VMA").val(),
            marcoTapa: $("#txthidennMarcoTapa_VMA").val(),
            material: $("#txthiddenMaterial_VMA").val(),
            ubicacion: $("#txthiddenUbicacion_VMA").val(),
            estadoCaja: $("#txthiddenEstadoCaja_VMA").val(),
            tipoCaja: $("#txthiddenTipoCaja_VMA").val(),
            tipoTomaMuestra: "-1",
            flagTrampaGrasa: $("#chkhiddenTrampaGrasa_VMA").is(':checked'),
            existePuntoMuestreo: $("#chkhiddenPuntoMuestreo_VMA").is(':checked'),
            estadoInspeccion:false
        };
        cargaDinamicoComercial($("#txtIdFlujoADIS_VMA").val(),"accionActualizarInspeccionIndustrial","#divAdminSumin_ADIS_VMA",data);
    });
    $("#btnCerrarADIS_VMA").click(function(){
        $("#dialog-salirAdminDesagueIndustrialSuministro_VMA").dialog("open");
    });
        
    $("#txtHoraInspeccionADIS_VMA").keypress(function(event){
        if(event.which==13 || event.keyCode==9){
            if(validaHora(this,$("#txtHoraInspeccionADIS_VMA").val(),"#txtFormatoADIS_VMA")){
                $("#txt_ayg_ADIS_VMA").focus();
            }else{
                $("#txtHoraInspeccionADIS_VMA").focus();
            }
            return false;
        }
    });
    $("#txtHoraInspeccionADIS_VMA").blur(function(event){
        if(validaHora(this,$("#txtHoraInspeccionADIS_VMA").val(),"#txtFormatoADIS_VMA")){
            $("#txt_ayg_ADIS_VMA").focus();
        }else{
            $("#txtHoraInspeccionADIS_VMA").focus();
            
        }
    });        
}

function crear_TablaInspecciones_ADIS_VMA(nombre_tabla,pie_tabla){
    jQuery(nombre_tabla).jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',            
        height: 'auto',
        rownumbers: true,
        width:760,
        rowNum: 20,
        rowList: [20,40],                        
        colNames:['IDKEY','ID','FECHA DE TOMA DE MUESTRA','ESTADO','DBO','DQO','SST','AYG','FACTOR','TIPO DE TOMA DE MUESTRA','FECHA REGISTRO','IMPRIMIR'],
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
            name:'btnImprimirInspeccionVMA',
            index:'btnImprimirInspeccionVMA', 
            width:50, 
            align:'center'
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

function evaluarCamposGuardarADIS_VMA(){
    var verificar_ADIS_VMA = [
   

    {
        id:"#txtidEstadoInspeccionADIS_VMA" , 
        descripcion : "ID_ESTADO_INSPECCION"
    },

    {
        id:"#txtFechaInspeccionADIS_VMA" , 
        descripcion : "FECHA_INSPECCI\xD3N"
    },

    {
        id:"#txt_dbo_ADIS_VMA" , 
        descripcion : "DBO"
    },

    {
        id:"#txtHoraInspeccionADIS_VMA" , 
        descripcion : "HORA"
    },

    {
        id:"#txt_dqo_ADIS_VMA" , 
        descripcion : "DQO"
    },

    {
        id:"#txt_ayg_ADIS_VMA" , 
        descripcion : "AYG"
    },

    {
        id:"#txt_sst_ADIS_VMA" , 
        descripcion : "SST"
    }    
    ];
   
    var mensaje = evaluarCamposVacios(verificar_ADIS_VMA);   
    if($.trim(mensaje).length!=0){
        setMensaje("#mensajeADIS_VMA","CAMPOS FALTANTES: "+mensaje, 3); 
        return false;
    }else{
        setMensaje("#","", 0);
        return true;
    }
}

function muestraSuministroADIS_VMA(num_inscripcion){
    $("#txtNumInscripcionADIS_VMA").val(num_inscripcion);
    ajaxGeneral("cargarDatos_AdminDesaIndusSuministro.htm", {
        numInscripcion:num_inscripcion
    }, 
    function(){
        bloqueaContenedor("#divAdminSumin_ADIS_VMA");
        $("#mensajeADIS_VMA").html("<span class='lbinfo2'>BUSCANDO SUMINISTRO...</span>");  
        $("#btnBuscarADIS_VMA").button("option","disabled",true);
        $("#txtnum_inscripcionADIS_VMA").val('');
        $("#txtNombreADIS_VMA").val('');
        $("#txtDirADIS_VMA").val('');
        $("#txtCodCatADIS_VMA").val('');
        $("#txtTipoSuministroADIS_VMA").val('');
        $("#txtTipoServicioADIS_VMA").val('');
        $("#txthiddenConexion_VMA").val('');
        $("#txthiddenConexionDesc_VMA").val('');
        $("#txthidennMarcoTapa_VMA").val('');
        $("#txthidennMarcoTapaDesc_VMA").val('');
        $("#txthiddenMaterial_VMA").val('');
        $("#txthiddenMaterialDesc_VMA").val('');
        $("#txthiddenUbicacion_VMA").val('');
        $("#txthiddenUbicacionDesc_VMA").val('');
        $("#txthiddenEstadoCaja_VMA").val('');
        $("#txthiddenEstadoCajaDesc_VMA").val('');
        $("#txthiddenTipoCaja_VMA").val('');
        $("#txthiddenTipoCajaDesc_VMA").val('');
        $("#txtUltimoFactorAjusteFacturadoADIS_VMA").val('');
        $("#txtUltimoPeriodoFacturacionFactorAjusteADIS_VMA").val('');
        $("#txtNumInscripcionADIS_VMA").focus();
        //$("#").focus();
        //$("#formADIS_VMA").get(0).reset();
        $("#tabla_inspecciones_ADIS_VMA").clearGridData();
        $("#tabla_inspecciones_ADIS_VMA").trigger('reloadGrid');              
    }, 
    function(datare){
        ejecutarSuccessDefault(datare, 
            function(msg,data){
                               
                var datax=JSON.parse(data);
                var data1 = datax.data1;
                var data2 = datax.data2;
                var data3 = datax.data3;
                var data4 = datax.data4;
                
                $("#mensajeADIS_VMA").html(msg);               
                $("#txtnum_inscripcionADIS_VMA").val(num_inscripcion);
                $("#txtNombreADIS_VMA").val(data1.dni_cliente+" - "+data1.nombreCliente);
                $("#txtCodCatADIS_VMA").val(data1.codCatastral);
                $("#txtDirADIS_VMA").val(data1.direccionPredio); 
                $("#txtTipoSuministroADIS_VMA").val(data1.descTipoSuministro);
                $("#txtTipoServicioADIS_VMA").val(data1.descTipoServicio);
                $("#txtUltimoFactorAjusteFacturadoADIS_VMA").val(data4.ultimoFactorAjusteFacturado);
                $("#txtUltimoPeriodoFacturacionFactorAjusteADIS_VMA").val(data4.ultimoPeriodoFacturacionFactorAjuste);
                
                $("#txthiddenConexion_VMA").val(data3.conexion);
                $("#txthidennMarcoTapa_VMA").val(data3.marcoTapa);
                $("#txthiddenMaterial_VMA").val(data3.material);
                $("#txthiddenUbicacion_VMA").val(data3.ubicacion);
                $("#txthiddenEstadoCaja_VMA").val(data3.estadoCaja);
                $("#txthiddenTipoCaja_VMA").val(data3.tipoCaja);
                $("#txthiddenConexionDesc_VMA").val(data3.desc_conexion);
                $("#txthidennMarcoTapaDesc_VMA").val(data3.desc_material_marcotapa);
                $("#txthiddenMaterialDesc_VMA").val(data3.desc_material);
                $("#txthiddenUbicacionDesc_VMA").val(data3.desc_ubicacion_caja);
                $("#txthiddenEstadoCajaDesc_VMA").val(data3.desc_estadocaja);
                $("#txthiddenTipoCajaDesc_VMA").val(data3.desc_tipocaja);
                var estadoTrampaGrasa = data3.trampaGrasa;
                var existePuntoMuestreo = data3.puntoMuestreo;
                if(estadoTrampaGrasa)$("#chkhiddenTrampaGrasa_VMA").prop("checked", true);                
                else $("#chkhiddenTrampaGrasa_VMA").prop("checked", false);                
                if(existePuntoMuestreo)$("#chkhiddenPuntoMuestreo_VMA").prop("checked", true);
                else $("#chkhiddenPuntoMuestreo_VMA").prop("checked", false);                
                desbloqueaContenedor("#divAdminSumin_ADIS_VMA");
            
                if(data2!==null){
                    for(var i in data2){
                        data2[i].id_input="<input type='button' class=btnTr name='btn"+data2[i].id+"_AUU_VMA' id='btn"+data2[i].id+"_AUU_VMA' value='"+data2[i].id+"' onclick=actualizarADIS_VMA(this.value);  />";
                        data2[i].btnImprimirInspeccionVMA='<button id=\x27btnPrintInspeccionVMA'+data2[i].id+'\x27 class=\u0027btnprint\u0027 type=\u0027button\u0027 title=\u0027Imprimir\u0027  onclick="imprimirInspeccionVMA_Mac(\''+data2[i].id+'\',\'btnPrintInspeccionVMA'+data2[i].id+'\');"><span class=\x27ui-icon ui-icon-print\x27></span></button>';                    
                        data2[i].factorAjuste=data2[i].factorAjuste+" %";
                    }                        
                    $("#tabla_inspecciones_ADIS_VMA").jqGrid('setGridParam',{
                        data: data2
                    });
                    $("#tabla_inspecciones_ADIS_VMA").trigger('reloadGrid');
                }   
                
                $("#btnBuscarADIS_VMA").button("option","disabled",false);
                if(data3.conexionDesagueEsTipoDesechoIndustrial){
                   $("#btnNuevoADIS_VMA").button("option","disabled",false); 
                }else{
                    $("#mensajeADIS_VMA").html("<span class='lbFracaso'>LA CONEXI\xD3N DE DESAG\xDCE DEL SUMINISTRO NO ES DEL TIPO DESECHO INDUSTRIAL</span>");
                }
                $("#btnCerrarADIS_VMA").button("option","disabled",false);
            },                    
            function(msg){
                $("#mensajeADIS_VMA").html(msg);
                desbloqueaContenedor("#divAdminSumin_ADIS_VMA");
               
            }, function(msg){
                $("#mensajeADIS_VMA").html(msg);
            }
            );
    }, 
    function(){
        $("#formAADIS_VMA").find(":input").attr("disabled", "disabled");
        $("#formDADIS_VMA").find(":input").attr("disabled", "disabled");
    }, 
    function(){
        $("#btnBuscarADIS_VMA").button("option","disabled",false);        
    }
    );          
}
function actualizarADIS_VMA(id_inspeccion){         
    var data={
        id: id_inspeccion,
        factorAjuste:$("#tabla_inspecciones_ADIS_VMA").getRowData(id_inspeccion).factorAjuste,
        num_inscripcion:$("#txtnum_inscripcionADIS_VMA").val(),
        nombre:$("#txtNombreADIS_VMA").val(),
        conexion: $("#txthiddenConexion_VMA").val(),
        marcoTapa: $("#txthidennMarcoTapa_VMA").val(),
        material: $("#txthiddenMaterial_VMA").val(),
        ubicacion: $("#txthiddenUbicacion_VMA").val(),
        estadoCaja: $("#txthiddenEstadoCaja_VMA").val(),
        tipoCaja: $("#txthiddenTipoCaja_VMA").val(),
        tipoTomaMuestra: $("#tabla_inspecciones_ADIS_VMA").getRowData(id_inspeccion).tipoTomaMuestra,
        flagTrampaGrasa: $("#chkhiddenTrampaGrasa_VMA").is(':checked'),
        existePuntoMuestreo: $("#chkhiddenPuntoMuestreo_VMA").is(':checked'),
        estadoInspeccion:$("#tabla_inspecciones_ADIS_VMA").getRowData(id_inspeccion).id_estado=="TERMINADA"        
    };
    cargaDinamicoComercial($("#txtIdFlujoADIS_VMA").val(),"accionActualizarInspeccionIndustrial","#divAdminSumin_ADIS_VMA",data);
}

function imprimirInspeccionVMA_Mac(idCorrDesagueIndustrialInspeccion,boton){  
    if(idCorrDesagueIndustrialInspeccion.length===0){
        setMensaje("#mensajeADIS_VMA","NO SE PUEDE IMPRIMIR INSPECCION, NUMERO DE INSPECI\xd3N", 2);
        return;
    }
    $("#mensajeADIS_VMA").html("");            
    $.download('GenerarReporteInspeccionVMA.htm','filename=reporte&format=pdf&idCorrDesagueIndustrialInspeccion=' + idCorrDesagueIndustrialInspeccion,boton,
        "mensajeADIS_VMA","GENERANDO REPORTE DE INSPECCION VMA...","REPORTE DE INSPECCION VMA GENERADO CORRECTAMENTE","OCURRIO UN ERROR AL GENERAR REPORTE DE INSPECCION VMA");

}
  
