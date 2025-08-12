/* 
 * @autor pk
 */
function inicializar_mac_mantenimientoTipoReclamoProblema(){
    $("#btnNuevoTipoMTRP_Mac").click(function(){        
        cargaDinamicoComercial($("#idFlujoMTRP_Mac").val(), "accionDetalleTipoReclamoProblema", "#divPadreMTRP_Mac", {
            idCorrTipoReclamoProblema:'-1'
        });
    });
    crearTablaTiposMTRP_Mac();              
}

function after_ready_mac_mantenimientoTipoReclamoProblema(){
    $("#btnNuevoTipoMTRP_Mac").button();
//    estilizaBoton("#btnNuevoServMS_Cat",BTN.NUEVO);
    ajaxGeneral("CargarListaTipoReclamoProblema.htm",{},function(){},
        function(datar){
            ejecutarSuccessDefault(datar, function(msg,datat){
                var dat=JSON.parse(datat);
                $("#listaTiposMTRP_Mac").clearGridData();
                $("#listaTiposMTRP_Mac").trigger('reloadGrid');
                
                var lista_tipo_reclamo =dat;                    
                if( lista_tipo_reclamo!=null){                         
                    
                    for(var i in  lista_tipo_reclamo){
                        lista_tipo_reclamo[i].id1=lista_tipo_reclamo[i].id;
                        lista_tipo_reclamo[i].id="<input type='button' class=btnTr name='btn"+ lista_tipo_reclamo[i].id+"_MTRP_Mac' id='btn"+ lista_tipo_reclamo[i].id+"_MTRP_Mac' value='"+ lista_tipo_reclamo[i].id+"' onclick=actualizarMTRP_Mac(this.value);  />";
                        
                    }                        
                    $("#listaTiposMTRP_Mac").jqGrid('setGridParam',{
                        data: lista_tipo_reclamo
                    });
                    
                }                                
                $("#listaTiposMTRP_Mac").trigger('reloadGrid');
            }, function(msg){},  function(msg){});
        }, function(){},function(){},false);
}

function actualizarMTRP_Mac(idCorrTipoReclamoProblema){
    var data={
        idCorrTipoReclamoProblema: idCorrTipoReclamoProblema
    };    
    cargaDinamicoComercial($("#idFlujoMTRP_Mac").val(),"accionDetalleTipoReclamoProblema","#divPadreMTRP_Mac",data);
}

function crearTablaTiposMTRP_Mac(){
    var lastSel;
    
    jQuery("#listaTiposMTRP_Mac").jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',            
        height: 'auto',
        rownumbers: true,
        width:720,
        rowNum: 50,
        rowList: [10,30,50,70],  
       
        colNames:['Id1','Id','Id Clase','Id Tipo','Problema','Reclamo','Nec. Ins.','Req. Nro Insc.','Descripcion','Abreviatura','Id SubTipo'],
        colModel:[
        {
            name:'id1',
            index:'id1',
            width:1,
            align:'center',
            sorttype:'int', 
            hidden:true
            
        },{
            name:'id',
            index:'id',
            width:20,sorttype:"int",
            align:'center'
        },

        {
            name:'id_clase',
            index:'id_clase',
            width:30,sorttype:"int",
            align:'center'                                  
        },

        {
            name:'id_tipo',
            index:'id_tipo',
            width:30,sorttype:"int",
            align:'center'
        },

        {
            name:'flag_problema',
            index:'flag_problema',
            width:30,
            align:'center'
        },
        
        {
            name:'flag_reclamo',
            index:'flag_reclamo',
            width:30,
            align:'center'
        },
        
        {
            name:'flag_requiere_inspeccion',
            index:'flag_requiere_inspeccion',
            width:30,
            align:'center'
        },
        
        {
            name:'flag_requiere_num_inscripcion',
            index:'flag_requiere_num_inscripcion',
            width:30,
            align:'center'
        },

        {
            name:'descripcion',
            index:'descripcion',
            width:300,
            align:'center'
        },

        {
            name:'abreviatura',
            index:'abreviatura',
            width:20,
            align:'center'
        },

        {
            name:'id_subtipo',
            index:'id_subtipo',
            width:30,
            align:'center'
        }
        ],
        pager: "#plistaTiposMTRP_Mac",
        viewrecords: true,
        sortname: 'id1',
        
        onSelectRow: function(id){
            if(id && id!==lastSel){                    
                jQuery("#listaTiposMTRP_Mac").saveRow(lastSel,true,'clientArray');   
                jQuery("#listaTiposMTRP_Mac").editRow(id,true);
            }  
            lastSel=id
        },
        modal: false,
        groupingView : {
            groupField : ['id1']
        }
    });
    $.addBtnImprimir("#listaTiposMTRP_Mac");    
    $.addFuncBuscar("#listaTiposMTRP_Mac");    
}
