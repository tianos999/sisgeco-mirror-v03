function inicializar_rec_consultarRecibos_Suministro(){
    $("#btnNuevoAUU_Cat").button();
    estilizaBoton("#btnNuevoAUU_Cat", BTN.NUEVO);
    $("#btnBuscar_CRS_Rec").button();
    estilizaBoton("#btnBuscar_CRS_Rec", BTN.BUSCAR);
    saltoSiguiente("#txt_num_inscripcion_CRS_Cat", "#btnBuscar_CRS_Rec", 'num');
    $("#btnBuscar_CRS_Rec").click(function(){        
        if($.trim($("#txt_num_inscripcion_CRS_Cat").val()).length==0){
            $("#mensaje_CRS_Rec").html("<span class='lbFracaso'>INGRESE EL N&Uacute;MERO DE INSCRIPICI&Oacute;N</span>");
            $("#txt_num_inscripcion_CRS_Cat").focus();
            return;
        }
        
        carga_Recibos_Suministro_CRS_Rec($("#txt_num_inscripcion_CRS_Cat").val());                
    });
}
function carga_Recibos_Suministro_CRS_Rec(numInscripcion){    
    ajaxGeneral("consultar_recibos_suministros.htm", {
        nro_inscripcion:numInscripcion
    }, 
    function(){
        bloqueaContenedor("#miDivUnidadUso");
        $(".rstConsultar_CRS_Rec").each(function(){
            $(this).val("");
        });
        $("#lista_recibos_CRS_Rec").clearGridData();
        $("#lista_recibos_CRS_Rec").trigger('reloadGrid');
        setMensaje("#mensaje_CRS_Rec","BUSCANDO...",1);
        adcoui("#btnBuscar_CRS_Rec", false);
        adcoui("#btnNuevoAUU_Cat", false);            
    }, 
    function(datare){ 
        ejecutarSuccessDefault(datare, 
            function(msg,dat){
                setMensaje("#mensaje_CRS_Rec", msg, 0);
                var datar=JSON.parse(dat);
                var header =datar.suministroHeader;     
                $("#txtNumInscripcion_CRS_Rec").val(datar.num_inscripcion);
                $("#txtNombre_CRS_Rec").val(datar.nombre);
                $("#txtDir_CRS_Rec").val(datar.direccion);
                $("#txtCodCat_CRS_Rec").val(datar.cod_catastral); 
                var lista_recibos =datar.data;                    
                if(lista_recibos!=null){                         
                    $("#txtcant_AUUD_Cat").val(lista_recibos.length);                    
                    for(var i in lista_recibos){
                        lista_recibos[i].codigo="<input type='button' class=btnTr name='btn"+lista_recibos[i].codigo+"_AUU_Cat' id='btn"+lista_recibos[i].codigo+"_AUU_Cat' value='"+lista_recibos[i].codigo+"' onclick=mostrar_detalle_recibo_CRS_Rec("+lista_recibos[i].id_corr_recfac+");  />";
                        lista_recibos[i].flag_afectado_nota=eval(lista_recibos[i].flag_afectado_nota)?"SI":"NO";
                        lista_recibos[i].flag_en_convenio=eval(lista_recibos[i].flag_en_convenio)?"SI":"NO";
                        lista_recibos[i].total_pendiente='<div align=right ><strong  >'+eval(lista_recibos[i].total_pendiente).toFixed(2)+'&nbsp;&nbsp;&nbsp;&nbsp;</strong></div>';
                        if($.trim(lista_recibos[i].monto_pagado).length>0){
                            lista_recibos[i].monto_pagado=eval(lista_recibos[i].monto_pagado).toFixed(2);
                        }
                        
                    }                        
                    $("#lista_recibos_CRS_Rec").jqGrid('setGridParam',{
                        data: lista_recibos
                    });
                    adcoui("#btnNuevoAUU_Cat", true);   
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
            $("#lista_recibos_CRS_Rec").trigger('reloadGrid');
            adcoui("#btnBuscar_CRS_Rec", true);
            $("#btnBuscar_CRS_Rec").blur();
            $("#txt_num_inscripcion_CRS_Cat").focus();
            desbloqueaContenedor("#miDivUnidadUso");
        }
        );    
}

function mostrar_detalle_recibo_CRS_Rec(id_rec_corr){
    var data={
        num_inscripcion: $.trim($("#txt_num_inscripcion_CRS_Cat").val()),
        id_recibo:id_rec_corr
    };
    cargaDinamicoComercial($("#idFlujo_CRS_Rec").val(),"accionMostrarDetalleRecibo","#accionConsultarRecibos",data);
}



function crearTabla_CRS_Rec(){
    var lastSel;
    $("#tablaRecibo_CDRS_Rec").html("<table id='lista_recibos_CRS_Rec'></table><div id='plista_recibos_CRS_Rec'></div>");    
    jQuery("#lista_recibos_CRS_Rec").jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',            
        height: 'auto',
        rownumbers: true,
        width:750,
        rowNum: 20,
        rowList: [20,40],                        
        colNames:['ID','CODIGO','ESTADO','PERIODO','FEC. VENCIM.','FEC. PAGO','MONTO RECIBO','MONTO PAGADO','NOTA','CONVENIO'],
        colModel:[
        
        {
            name:'id_corr_recfac',
            index:'id_corr_recfac',
            width:3,
            align:'center',
            hidden:true
        },
        {
            name:'codigo',
            index:'codigo',
            width:3,
            align:'center'
        },
        {
            name:'estado_recibo', 
            index:'estado_recibo',
            width:3,
            align:'left', 
            sortable:false
        },
        {
            name:'periodo',
            index:'periodo',
            width:2,
            align:'center',
            sortable: false
        },

        {
            name:'fecha_vencimiento',
            index:'fecha_vencimiento',
            width:3,
            align:'center'
        },

        {
            name:'fecha_pago',
            index:'fecha_pago',
            width:3,
            align:'center'
        },

        {
            name:'total_pendiente',
            index:'total_pendiente',
            width:3,
            align:'center'
        },
        {
            name:'monto_pagado',
            index:'monto_pagado',
            width:3,
            align:'center'
        },
        {
            name:'flag_afectado_nota',
            index:'flag_afectado_nota',
            width:1,
            align:'center'
        },

        {
            name:'flag_en_convenio',
            index:'flag_en_convenio',
            width:1,
            align:'center'
        }
            
        ],
        pager: "#plista_recibos_CRS_Rec",
        viewrecords: true,
        //sortname: 'periodo',
        
        onSelectRow: function(id){
            if(id && id!==lastSel){                    
                jQuery("#lista_recibos_CRS_Rec").saveRow(lastSel,true,'clientArray');   
                jQuery("#lista_recibos_CRS_Rec").editRow(id,true);
            }  
            lastSel=id
        },
        modal: false,
        groupingView : {
            groupField : ['periodo']
        }
    });
    $.addBtnImprimir("#lista_recibos_CRS_Rec");
}
function after_ready_rec_consultarRecibos_Suministro(numInscripcion){
    crearTabla_CRS_Rec();
    if(numInscripcion!=''){
        $("#txt_num_inscripcion_CRS_Cat").val(numInscripcion);
        carga_Recibos_Suministro_CRS_Rec($("#txt_num_inscripcion_CRS_Cat").val());
    }else{
        $("#btnNuevoAUU_Cat").button("option","disabled",true);
    }
    $("#txt_num_inscripcion_CRS_Cat").focus();
}