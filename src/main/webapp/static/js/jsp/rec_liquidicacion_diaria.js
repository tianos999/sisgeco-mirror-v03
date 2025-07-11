function inicializar_rec_liquidicacion_diaria(listaProvincias,usuarioProvincia,usuarioDistrito){
    crearComponentesLD_Rec(listaProvincias, usuarioProvincia, usuarioDistrito);
    asignarEventosLD_Rec();    
}

function crearComponentesLD_Rec(listaProvincias,usuarioProvincia,usuarioDistrito){
    $("#btnBuscarLD_Rec").button();
    $("#btn_LiquiddarLD_Rec").button();
    estilizaBoton("#btnBuscarLD_Rec",BTN.BUSCAR);
    crearTablaConceptos_LD_Rec();  
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,         
        idCompProvincia : "#txtIdProvinciaLD_Rec",
        descCompProvincia : "#txtDescProvinciaLD_Rec",
        idCompDistrito : "#txtIdDistritoLD_Rec",        
        descCompDistrito : "#txtDescDistritoLD_Rec",
        idCompSiguiente : "#btnBuscarLD_Rec",
        funcionDistrito : null
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    $("#btn_ReporteLiquiddarLD_Rec").button();
    $("#btn_LiquiddarLD_Rec").button("option","disabled",true);
    $("#btn_ReporteLiquiddarLD_Rec").button("option","disabled",true);
    estilizaBoton("#btn_ReporteLiquiddarLD_Rec",BTN.IMPRIMIR);
    estilizaBoton("#btn_LiquiddarLD_Rec",BTN.GENERAR);
}

function asignarEventosLD_Rec(){
     registrarFechasDependientes("fecha_LD_Rec",null, null,null ,null, true);
     var f = new Date(); 
     $("#fecha_LD_Rec").val(convierteFormatoFecha(f,"dd/mm/yyyy"));
     $("#btnBuscarLD_Rec").click(function(){
        var verificar_LD = [
        {
            id:"#txtIdProvinciaLD_Rec" ,
            descripcion : "ID_PROVINCIA"
        },

        {
            id:"#txtIdDistritoLD_Rec" , 
            descripcion : "ID_DISTRITO"
        }
        ];
        var mensaje = evaluarCamposVacios(verificar_LD);
        if($.trim(mensaje).length!=0){
            $("#mensaliquidacion_LD").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }else{
        
            var data={
                fecha:$("#fecha_LD_Rec").val(),
                id_provincia:$("#txtIdProvinciaLD_Rec").val(),
                id_distrito:$("#txtIdDistritoLD_Rec").val()
            }
            ajaxGeneral("buscar_liquidacion_dia.htm",data , function(){
                $("#btn_LiquiddarLD_Rec").button("option","disabled",true);
                $("#btn_ReporteLiquiddarLD_Rec").button("option","disabled",true);
                $("#btnBuscarLD_Rec").button("option","disabled",true);                
                setMensaje("#mensaliquidacion_LD","BUSCANDO...",1);
            },
            function(datar){
                ejecutarSuccessDefault(datar, 
                    function(msg,datas){
                        $("#mensaliquidacion_LD").html(msg);
                        var datat=JSON.parse(datas);
                        var lista=datat.data;
                
                        if(datat.num_liquidacion=='0'){
                            var totalImporte = 0;
                            for(var i in lista){
                                totalImporte = totalImporte + parseFloat(eval(lista[i].importe).toFixed(2));
                                lista[i].importe='<div align=right >'+eval(lista[i].importe).toFixed(2)+'</div>';
                                if($.trim(lista[i].cod_concepto)=='103'){
                                    lista[i].concepto='<div align=right ><b>'+lista[i].concepto+'</b></div>';
                                    lista[i].importe='<div align=right ><b>'+lista[i].importe+'</b></div>';
                                }
                            }
                            $("#hdd_totalImporte_Rec").val(totalImporte);
                            $("#btn_LiquiddarLD_Rec").button("option","disabled",false);
                            $("#btn_LiquiddarLD_Rec").focus();
                        }else{
                    
                            $("#num_liquidacion_LD_Rec").val(datat.num_liquidacion);
                            $("#btn_LiquiddarLD_Rec").button("option","disabled",true);
                            $("#btn_ReporteLiquiddarLD_Rec").button("option","disabled",false);
                            $("#btn_ReporteLiquiddarLD_Rec").focus();
                        }
                        $("#tablaConceptosLD_Rec").clearGridData();
                        $("#tablaConceptosLD_Rec").jqGrid('setGridParam',{
                            data: lista
                        });
                        $("#tablaConceptosLD_Rec").trigger('reloadGrid');
                        $("#btnBuscarLD_Rec").button("option","disabled",false);
                
                
                    },function(msg){
                        $("#btnBuscarLD_Rec").button("option","disabled",false);
                        $("#mensaliquidacion_LD").html(msg);
                        $("#tablaConceptosLD_Rec").clearGridData();
                        $("#tablaConceptosLD_Rec").trigger('reloadGrid');
                    },function(msg){
                        $("#btnBuscarLD_Rec").button("option","disabled",false);
                        $("#mensaliquidacion_LD").html(msg);
                    });
            },
            function(){},
                function(){}, true);
        }
    });
    
    $("#btn_LiquiddarLD_Rec").click(function(){
        
        var data={
            fecha:$("#fecha_LD_Rec").val(),
            id_provincia:$("#txtIdProvinciaLD_Rec").val(),
            id_distrito:$("#txtIdDistritoLD_Rec").val(),
            total_importe: $("#hdd_totalImporte_Rec").val()         
        }
        ajaxGeneral("guardar_liquidacion_dia.htm", data, function(){
            $("#btn_LiquiddarLD_Rec").button("option","disabled",true);
        },
        function(datar){
            ejecutarSuccessDefault(datar, function(msg,datas){
                var num=JSON.parse(datas);
                $("#mensaliquidacion_LD").html(msg);
                $("#num_liquidacion_LD_Rec").val(num);
                $("#btn_ReporteLiquiddarLD_Rec").button("option","disabled",false);
                $("#btn_ReporteLiquiddarLD_Rec").focus();
                console.log(data.fecha);
                $("#hdd_id_provinciaLD_Rec").val(data.fecha);
                $("#hdd_id_distritoLD_Rec").val(data.id_provincia);
                $("#hdd_id_fechaLD_Rec").val(data.id_distrito);
                
            }, function(msg){
                $("#mensaliquidacion_LD").html(msg);
                $("#btn_LiquiddarLD_Rec").button("option","disabled",false);
            }, function(msg){
                $("#mensaliquidacion_LD").html(msg);
                $("#btn_LiquiddarLD_Rec").button("option","disabled",false);
            });
        },function(){ $("#btn_LiquiddarLD_Rec").button("option","disabled",false);},function(){},true)
        
    });
    $("#btn_ReporteLiquiddarLD_Rec").click(function(){
        var num_liquidacion=$("#num_liquidacion_LD_Rec").val();
        var fecha=$("#fecha_LD_Rec").val();
        var id_provincia=$("#txtIdProvinciaLD_Rec").val();
        var id_distrito=$("#txtIdDistritoLD_Rec").val();        
        $.download('GenerarReporteLiquidacionDiaria.htm','filename=reporte&format=pdf&num_liquidacion='+num_liquidacion+'&id_provincia='+id_provincia+'&id_distrito='+id_distrito+'&fecha='+fecha,"btn_ReporteLiquiddarLD_Rec","mensaliquidacion_LD", "GENERANDO REPORTE...", "REPORTE DE LIQUIDACI\xD3N GENERADO");    
        setMensaje("#mensaliquidacion_LD","REPORTE DE LIQUIDACI\xD3N GENERADO",2)
    });
}
function crearTablaConceptos_LD_Rec(){
    var lastSel;    
    jQuery("#tablaConceptosLD_Rec").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',            
        height: 'auto',
        rownumbers: true,
        width:700,
        rowNum: 10,
        rowList: [5,10],                        
        colNames:['Cod.','Concepto','Importe', 'Cuenta'],
        colModel:[
        {
            name:'cod_concepto',
            index:'cod_concepto',
            width:2, sorttype:'int',
            align:'center'
        },

        {
            name:'concepto',
            index:'concepto',
            width:10,
            align:'left'
        },

        {
            name:'importe',
            index:'importe', sorttype:'float',
            width:4,
            align:'center'
        },
        
        {
            name:'numero_cuenta',
            index:'numero_cuenta',
            width:4,
            align:'center'
        }
        ],
        pager: "#ptablaConceptosLD_Rec",
        viewrecords: true,
        sortname: 'cod_concepto',
        
        onSelectRow: function(id){
            if(id && id!==lastSel){
                jQuery("#tablaConceptosLD_Rec").saveRow(lastSel,true,'clientArray');
                jQuery("#tablaConceptosLD_Rec").editRow(id,true);
            }  
            lastSel=id
        },
        modal: false,
        groupingView : {
            groupField : ['cod_concepto']
        },
        caption: "CONCEPTOS"
    });
    $.addBtnImprimir("#tablaConceptosLD_Rec");
}
