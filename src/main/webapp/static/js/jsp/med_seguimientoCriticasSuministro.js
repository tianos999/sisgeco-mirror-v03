
function inicializar_med_seguimientoCriticasSuministro(objPeriodoSCS_Med){
    $("#btn_buscarHistoricoLecturasCriticas_SCS_Med").click(function(){
        var compSumiCortesReaperturas_SCS_Med;
        compSumiCortesReaperturas_SCS_Med = [
        {
        id:"#txtMesSCS_Med",
        descripcion:"MES"
        },
        {
            id:"#txtAnioSCS_Med",
            descripcion:"A&Ntilde;O"
        },
        {
            id:"#txt_suministroSCS_Med" , 
            descripcion : "N\u00b0_SUMINISTRO"
        }];
        var mensaje = evaluarCamposVacios(compSumiCortesReaperturas_SCS_Med);
        if($.trim(mensaje).length!=0){
            $("#mensajeSCS_Med").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            $("#id_tabla_HistoricoLecturasCriticas_SCS_Med").jqGrid('setGridParam',{
                data: null
            });
            var numInscripcion = $("#txt_suministroSCS_Med").val();
            var data={
                idPeriodoMes:$("#txtMesSCS_Med").val(),
                idPeriodoAnio:$("#txtAnioSCS_Med").val(),
                numSuministro:numInscripcion
            };
            ajaxGeneral("buscarHistoricoLecturasCriticas.htm",data, function(){
                $("#btn_buscarHistoricoLecturasCriticas_SCS_Med").button("option","disabled",true);
                $("#mensajeSCS_Med").html("<span class='lbinfo2'>BUSCANDO DATOS...</span>");
                $(".label_SCS_Med").val("");
                $("#btn_GenerarReporteSCS_Med").hide();
            },function(datar){
                ejecutarSuccessDefault(datar,function(msg,datat){
                    $("#mensajeSCS_Med").html(msg);
                    var miDatare = JSON.parse(datat);
                    var miData = miDatare.miTOHistoricoLecturasCriticasSuministro;
                    $("#txtNro_SCS_Med").val(numInscripcion);
                    $("#txtNombre_SCS_Med").val(miData.nombre);
                    $("#txtCodCat_SCS_Med").val(miData.codCatastral);
                    $("#txtDir_SCS_Med").val(miData.direccion);
                    var listaHistoricoLecturasCriticasSuministro = miData.listaHistorico;
                    for(var i in listaHistoricoLecturasCriticasSuministro){
                         listaHistoricoLecturasCriticasSuministro[i].flagCriticada=listaHistoricoLecturasCriticasSuministro[i].flagCriticada?"SI":"NO";
                    }
                    $("#id_tabla_HistoricoLecturasCriticas_SCS_Med").jqGrid('setGridParam',{
                        data: listaHistoricoLecturasCriticasSuministro
                    });
                    $("#id_tabla_HistoricoLecturasCriticas_SCS_Med").trigger('reloadGrid');
                    $("#btn_GenerarReporteSCS_Med").show();
                    
                },function(msg){
                    $("#mensajeSCS_Med").html(msg);
                    crearTablaHistoricoLecturasCriticas_SCS_Med();
                },function(msg){
                    $("#mensajeSCS_Med").html(msg);
                });
            }, function(){}, function(){
                $("#btn_buscarHistoricoLecturasCriticas_SCS_Med").button("option","disabled",false);
            }, false);
        }
          
    });
    $("#btn_GenerarReporteSCS_Med").click(function(){
        $("#mensajeSCS_Med").text("");
        var numInscripcion = $("#txt_suministroSCS_Med").val();
        var idPeriodoMes = $("#txtMesSCS_Med").val();
        var idPeriodoAnio = $("#txtAnioSCS_Med").val();
        var compSumiCortesReaperturas_SCS_Med;
        compSumiCortesReaperturas_SCS_Med = [
        {
        id:"#txtMesSCS_Med",
        descripcion:"MES"
        },
        {
            id:"#txtAnioSCS_Med",
            descripcion:"A&Ntilde;O"
        },
        {
            id:"#txt_suministroSCS_Med" , 
            descripcion : "N\u00b0_SUMINISTRO"
        }];
        var mensaje = evaluarCamposVacios(compSumiCortesReaperturas_SCS_Med);
        if($.trim(mensaje).length!=0){
            $("#mensajeSCS_Med").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            $.download('GenerarReporte_SeguimientoLecturasCriticasSuministro.htm','filename=reporte&format=pdf&idPeriodoMes='+idPeriodoMes+'&idPeriodoAnio='+idPeriodoAnio+'&numInscripcion='+numInscripcion+'&tipo_archivo=pdf','btn_GenerarReporteSCS_Med','mensajeSCS_Med',"GENERANDO REPORTE...","REPORTE GENERADO SATISFACTORIAMENTE");
        }
        
    });
    crearPeriodo("#txtMesSCS_Med", "#txtHPeriodoSCS_Med", "#txtAnioSCS_Med", "#txtHPeriodoSCS_Med", objPeriodoSCS_Med, "#txt_suministroSCS_Med");
}

function crearTablaHistoricoLecturasCriticas_SCS_Med(){
    var lastSel;
    $("#id_DivTabla_HistoricoLecturasCriticas_SCS_Med").html("<table id='id_tabla_HistoricoLecturasCriticas_SCS_Med'></table><div id='pid_tabla_HistoricoLecturasCriticas_SCS_Med'></div>");
    jQuery("#id_tabla_HistoricoLecturasCriticas_SCS_Med").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: 'auto',
        width:720,
        rowNum: 10,
        rowList: [5,10],
        colNames:['N\xB0 Fila','Cod. Medidor','Fecha Lectura','Lect. Mayor','Lect. Menor','Criticada','Tipo Lectura','Tipo Cr\xEDtica','Observ.'],
        colModel:[
        {
            name:'numFila',
            index:'numFila',
            width:70,
            hidden:true,
            align:'center'
        },
        {
            name:'codMedidor',
            index:'codMedidor',
            width:70,
            align:'center'
        },
        {
            name:'fechaLectura',
            index:'fechaLectura',
            width:70,
            align:'center'
        },

        {
            name:'lecturaMayor',
            index:'lecturaMayor',
            width:60,
            align:'center'
        },
        {
            name:'lecturaMenor',
            index:'lecturaMenor',
            width:80,
            align:'center'
        },
        {
            name:'flagCriticada',
            index:'flagCriticada',
            width:50,
            align:'center'
        },
        {
            name:'tipoLectura',
            index:'tipoLectura',
            width:70,
            align:'center'
        },
        {
            name:'tipoCritica',
            index:'tipoCritica',
            width:70,
            align:'center'
        },
        {
            name:'descObservacion',
            index:'descObservacion',
            width:100,
            align:'left'
        }
        ],
        pager: "#pid_tabla_HistoricoLecturasCriticas_SCS_Med",
        viewrecords: true,
        
        onSelectRow: function(id){
            if(id && id!==lastSel){
                jQuery("#id_tabla_HistoricoLecturasCriticas_SCS_Med").saveRow(lastSel,true,'clientArray');
                jQuery("#id_tabla_HistoricoLecturasCriticas_SCS_Med").editRow(id,true);
            }
            lastSel=id;
        },
        modal: false,
        caption: "HIST&Oacute;RICO LECTURAS/CR&Iacute;TICAS DEL SUMINISTRO"
    }).navGrid('#pid_tabla_HistoricoLecturasCriticas_SCS_Med', {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addBtnImprimir("#id_tabla_HistoricoLecturasCriticas_SCS_Med");
}
function mensajitoSCS_Med(){
    $("#mensajeSCS_Med").html( "<span class='lbFracaso'> PREDIO ANULADO</span>");
}
function after_ready_med_seguimientoCriticasSuministro(){
    saltoSiguiente("#txt_suministroSCS_Med", "#btn_buscarHistoricoLecturasCriticas_SCS_Med");
    $("#btn_buscarHistoricoLecturasCriticas_SCS_Med").button();
    $("#btn_GenerarReporteSCS_Med").button();
    estilizaBoton("#btn_buscarHistoricoLecturasCriticas_SCS_Med", BTN.BUSCAR);
    estilizaBoton("#btn_GenerarReporteSCS_Med", BTN.IMPRIMIR);
    $("#btn_GenerarReporteSCS_Med").hide();
    buscaEscogeSuministro({
        input:"#txt_suministroSCS_Med",
        btn:"#btn_buscarHistoricoLecturasCriticas_SCS_Med"
    });

    crearTablaHistoricoLecturasCriticas_SCS_Med();
    $("#txt_suministroSCS_Med").focus();
}