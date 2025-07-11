function inicializar_rec_consultarDetalleRecibos_Suministro(num_inscrip,id_recibo){
    $("#btnRegresar_CDRS_Rec").button(); 
    $("#btnImprimir_CDRS_Rec").button(); 
    
    estilizaBoton("#btnRegresar_CDRS_Rec", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnImprimir_CDRS_Rec", BTN.IMPRIMIR);
    $("#txtNumInscripcion_CDRS_Rec").val(num_inscrip);
    $("#btnImprimir_CDRS_Rec").click(function(){
        generarReporte_CRS_Rec(id_recibo);
    });
}
function generarReporte_CRS_Rec(id_recibo){    
    $.download('GenerarReciboFacturacionMAC.htm','filename=reporte&format=pdf&id_corr='+id_recibo+'&id_recibo='+id_recibo,"btnImprimir_CDRS_Rec","mensaje_CDRS_Rec");
}
function carga_Detalles_Recibos_Suministro_CRS_Rec(id_rec){    
    ajaxGeneral("consultar_detalle_recibos_suministros.htm", {
        id_recibo:id_rec
    },  
    function(){
        bloqueaContenedor("#miDivUnidadUso");
        
        $("#lista_detalle_recibo_CDRS_Rec").clearGridData();
        $("#lista_detalle_recibo_CDRS_Rec").trigger('reloadGrid');
        setMensaje("#mensaje_CRS_Rec","BUSCANDO...",1);
        adcoui("#btnBuscar_CRS_Rec", false);
        adcoui("#btnNuevoAUU_Cat", false);            
    }, 
    function(datare){ 
        ejecutarSuccessDefault(datare, 
            function(msg,dat){
                setMensaje("#mensaje_CRS_Rec", msg, 0);
                var datar=JSON.parse(dat);
              
               
               
                var lista_detalle_recibos=datar;
                var suma=0;
                if(lista_detalle_recibos!=null){
                    for(var i in lista_detalle_recibos){                                
                        if(lista_detalle_recibos[i].imponi==true){
                            suma=suma+parseFloat(lista_detalle_recibos[i].monto);
                            lista_detalle_recibos[i].imponible='<div align=right >'+eval(lista_detalle_recibos[i].monto).toFixed(2)+'</div>';                            
                        }
                        else{
                            suma=suma+parseFloat(lista_detalle_recibos[i].monto);
                            lista_detalle_recibos[i].no_imponible='<div align=right >'+eval(lista_detalle_recibos[i].monto).toFixed(2)+'</div>';
                        }
                    }              
                    lista_detalle_recibos=lista_detalle_recibos.concat([{
                        cod_cargo:"***",
                        concepto:"<strong>TOTAL A PAGAR</strong>",
                        no_imponible:"",
                        imponible:"<div align=right ><strong  >"+suma.toFixed(2)+"</strong></div>"
                    }]);
                    
                    $("#lista_detalle_recibo_CDRS_Rec").clearGridData();
                    $("#lista_detalle_recibo_CDRS_Rec").trigger('reloadGrid');
                    $("#lista_detalle_recibo_CDRS_Rec").jqGrid('setGridParam',{
                        data: lista_detalle_recibos
                    });
                    $("#lista_detalle_recibo_CDRS_Rec").trigger('reloadGrid');
                }
                              
            },                    
            function(msg){
                $("#mensaje_CRS_Rec").html(msg);            
            }, function(msg){
                $("#mensaje_CRS_Rec").html(msg);            
            });
    }, 
    function(){}, 
        function(){
            $("#lista_detalle_recibo_CDRS_Rec").trigger('reloadGrid');
            adcoui("#btnBuscar_CRS_Rec", true);
            $("#btnBuscar_CRS_Rec").blur();
            $("#txt_num_inscripcion_CRS_Cat").focus();
            desbloqueaContenedor("#miDivUnidadUso");
        }
        );    
}


function regresar_principal_recibo_CRS_Rec(){
    var data={
        num_inscripcion: $.trim($("#txtNumInscripcion_CDRS_Rec").val())
    };
    cargaDinamicoComercial($("#idFlujo_CDRS_Rec").val(),"accionRegresarConsularRecibos","#accionConsultarRecibos",data);
}


function mostrarUnidadUsoAUU_Cat(numInscripcion,accion,flujo,contenedor,numUnidad,vigente,cantUnidUso ){
    var data=new Object();
    data.numInscripcion=numInscripcion;
    data.numUnidad=numUnidad;
    data.vigente=vigente;
    data.cantidadUnidadUso=cantUnidUso;    
    cargaDinamicoComercial(flujo,accion,contenedor,data);    
}

function crearTablaDetalleRecibo_CRS_Cat(){
    var lastSel;
    $("#tablaDetalle_Recibo_CDRS_Rec").html("<table id='lista_detalle_recibo_CDRS_Rec'></table><div id='plista_detalle_recibo_CDRS_Rec'></div>");    
    jQuery("#lista_detalle_recibo_CDRS_Rec").jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',            
        height: 'auto',
        rownumbers: true,
        width:620,
        rowNum: 20,
        rowList: [20,40],                        
        colNames:['CODIGO','CONCEPTO','NO IMPONIBLE','IMPONIBLE'],
        colModel:[
        
        {
            name:'cod_cargo',
            index:'cod_cargo',
            width:2, 
            //sorttype:'int',
            align:'center'
            
        },
        {
            name:'concepto',
            index:'concepto',
            width:5,
            align:'left'
        },

        {
            name:'no_imponible',
            index:'no_imponible',
            width:2,
            align:'center'
        },

        {
            name:'imponible',
            index:'imponible',
            width:2,
            align:'center'
        }
            
        ],
        pager: "#plista_detalle_recibo_CDRS_Rec",
        viewrecords: true,
        //sortname: 'periodo',
        
        onSelectRow: function(id){
            if(id && id!==lastSel){                    
                jQuery("#lista_detalle_recibo_CDRS_Rec").saveRow(lastSel,true,'clientArray');   
                jQuery("#lista_detalle_recibo_CDRS_Rec").editRow(id,true);
            }  
            lastSel=id
        },
        modal: false,
        groupingView : {
            groupField : ['periodo']
        }
    });
    $.addBtnImprimir("#lista_detalle_recibo_CDRS_Rec");
}
function after_ready_rec_consultarDetalleRecibos_Suministro(id_recibo){
    crearTablaDetalleRecibo_CRS_Cat();
    if(id_recibo!=''){
        
        carga_Detalles_Recibos_Suministro_CRS_Rec(id_recibo);
    }else{
        $("#btnNuevoAUU_Cat").button("option","disabled",true);
    }
   
}