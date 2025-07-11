var arrayComponentes_FACELEC;
function inicializar_facelec_reportes(){
    $("input[name=bREP_FACELEC]").click(function () {
        $("#list48_FACELEC").setSelection($(this).val());
    });
    $("#btnGenerar_FACELEC").click(function() {
        generarReporteFacturacionElectronica();
    });
}
function seleccionarReporteREP_Facelec(sel){
    $("#msj_FACELEC").text("");
    $("#btnGenerar_FACELEC").button("option","disabled", false);
    $(".divReporteFacelec").each(function(){
        $(this).hide();
    });
    $(".divReporteFacelec").find("input[type=text]").val("");
    var componentes = {};
    switch(sel){
        case '1':
            $("#div_Mes_Ano_FACELEC").show();
            $("#div_Rep_ExportarExcel_FACELEC").show();
            asignarValorAC("#txt_id_mes_FACELEC", "#txt_desc_mes_FACELEC", "");
            asignarValorAC("#txt_id_anio_FACELEC", "#txt_desc_anio_FACELEC", "");
            saltoSiguiente("#txt_id_mes_FACELEC", "#txt_id_anio_FACELEC");
            saltoSiguiente("#txt_id_anio_FACELEC", "#btnGenerar_FACELEC");
            $("#txt_id_mes_FACELEC").focus();
            completaValores_FACELEC([1,2]);
            break;
        case '2':
        case '4':
            $("#div_Rango_Fechas_FACELEC").show();
            $("#div_Rep_ExportarExcel_FACELEC").show();
            saltoSiguiente("#txt_fechaInicio_FACELEC", "#txt_fechaFin_FACELEC");
            saltoSiguiente("#txt_fechaFin_FACELEC", "#btnGenerar_FACELEC");
            $("#txt_fechaInicio_FACELEC").focus();
            completaValores_FACELEC([6,7]);
            break;
        case '3':
            $("#div_Rep_ExportarExcel_FACELEC").show();
            completaValores_FACELEC([]);
            break;
    }
}
function habilitar_FACELEC(){
    $("#msj_FACELEC").text("");
    $("#btnGenerar_FACELEC").button("option", "disabled", false);
}
function completaValores_FACELEC(arrComponentes){
    arrayComponentes_FACELEC= [];
    for(var i in arrComponentes){
        switch(arrComponentes[i]){
            case 1:
                arrayComponentes_FACELEC= arrayComponentes_FACELEC.concat([{
                    "id":"#txt_id_mes_FACELEC" , 
                    "descripcion":"MES"
                }]);
                break;
            case 2:
                arrayComponentes_FACELEC= arrayComponentes_FACELEC.concat([{
                    "id":"#txt_id_anio_FACELEC" , 
                    "descripcion":"A&Ntilde;O"
                }]);
                break;
            case 3:
                arrayComponentes_FACELEC= arrayComponentes_FACELEC.concat([{
                    "id":"#txtIdProvincia_FACELEC" , 
                    "descripcion":"PROVINCIA"
                }]);
                break;
            case 4:
                arrayComponentes_FACELEC= arrayComponentes_FACELEC.concat([{
                    "id":"#txtIdDistrito_FACELEC" ,
                    "descripcion":"DISTRITO"
                }]);
                break;
            case 5:
                arrayComponentes_FACELEC= arrayComponentes_FACELEC.concat([{
                    "id":"#txtIdCiclo_FACELEC" , 
                    "descripcion":"CICLO"
                }]);
                break;
            case 6:
                arrayComponentes_FACELEC= arrayComponentes_FACELEC.concat([{
                    "id":"#txt_fechaInicio_FACELEC" , 
                    "descripcion":"FECHA_INICIAL"
                }]);
                break;
            case 7:
                arrayComponentes_FACELEC= arrayComponentes_FACELEC.concat([{
                    "id":"#txt_fechaFin_FACELEC" , 
                    "descripcion":"FECHA_FINAL"
                }]);
                break;
        }
    }
}

function after_ready_facelec_reportes(listaAnio,listaMes,mydataReportesFACELEC){
    cargaDataAutoComp(listaMes,"#txt_id_mes_FACELEC" ,"#txt_desc_mes_FACELEC","#txt_id_anio_FACELEC",null, null, "20002");
    cargaDataAutoComp(listaAnio,"#txt_id_anio_FACELEC" ,"#txt_desc_anio_FACELEC","#btnGenerar_FACELEC",null, null, "20001");
    jQuery("#list48_FACELEC").jqGrid({
        data: mydataReportesFACELEC,
        datatype: "local",
        height: 'auto',
        width: 'auto',
        rowList: [15],
        colNames:['No','Tipo de Reporte', 'Reporte'],
        colModel:[
        {
            name:'id',
            index:'id', 
            width:25, 
            sorttype:"int", 
            align:'center'
        },

        {
            name:'invdate',
            index:'invdate', 
            width:400,
            align:'left',
            classes:'textUpper'
        },

        {
            name:'name',
            index:'name', 
            width:200, 
            align:'center',
            editable:true
        }
        ],
        pager: "#plist48_FACELEC",
        viewrecords: true,
        sortname: 'id',

        groupingView : {
            groupField : ['name']
        },
        onSelectRow:function(rowid,status,e){
            var idRadio = $("#list48_FACELEC input[value='"+rowid+"']").attr("id");
            if(status){
                mdch("#"+idRadio,true);
                seleccionarReporteREP_Facelec(rowid);
            }
        }
    });
    $.addBtnImprimir("#list48_FACELEC");
    $("#btnGenerar_FACELEC").button();
    $("#btnGenerar_FACELEC").button("option","disabled", true);
    
    estilizaBoton("#btnGenerar_FACELEC", BTN.GENERAR);
    $(".divReporteFacelec").each(function(){
        $(this).hide();
    });
    seleccionarRangoFechas_FACELEC();
}
function seleccionarRangoFechas_FACELEC(){
    registrarFechasDependientes("txt_fechaInicio_FACELEC", "txt_fechaFin_FACELEC", null,null, null, true);
}
var todosSectoresFACELEC=true;
function habilitar_FACELEC(){
    $("#msj_FACELEC").text("");
    $("#btnGenerar_FACELEC").button("option", "disabled", false);
}
function generarReporteFacturacionElectronica(){
    $("#msj_FACELEC").text("");
    var formatoExceloPDF_FACELEC_REPORTES = false;
    var nro_reporte = $('input[name=bREP_FACELEC]:checked').attr('value');
    switch (nro_reporte) {
        case '1':
        case '2':
        case '3':
        case '4':
            formatoExceloPDF_FACELEC_REPORTES = true;
            break;
    }
    var mensaje = evaluarCamposVacios(arrayComponentes_FACELEC,null,true);
    if($.trim(mensaje).length!==0) { 
        $("#msj_FACELEC").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
    }else {
        $("#btnGenerar_FACELEC").button("option", "disabled", true);
        var enio=$("#form_FACELEC").serialize();
        $.download('generarReporteFacturacionElectronica.htm', 'filename=reporte&format=' + (formatoExceloPDF_FACELEC_REPORTES ? ($("#chkExcel_FACELEC").is(":checked") ? "xls" : "pdf") : 'pdf') + '&' + enio, "btnGenerar_FACELEC", "msj_FACELEC", "GENERANDO REPORTE",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
        $("#btnGenerar_FACELEC").button("option", "disabled", true);
    }
}