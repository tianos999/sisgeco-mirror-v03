/* 
 * @autor pk
 */
function inicializar_rec_mantenimiento_oficinas_recaudadoras(){
    $("#btnNuevaOficinaMOR_Rec").click(function(){        
        cargaDinamicoComercial($("#idFlujoMOR_Rec").val(), "accionMostrarOficinaRecaudacion", "#divPadreMOR_Rec", {
            id_oficina:'-1'
        });
    });
    crearTablaOficinasMOR_Rec();
    crearTabla_Lista_Recaudadores();
    crearTabla_Lista_Supervisores();
    $("#dialog-TablaRecaudadoresMOR_Rec" ).dialog({
        autoOpen: false,
        height: 350,
        width: 530,
        modal: true,

        resizable: false,
        buttons: {
            Cerrar: function() {
                $( this ).dialog( "close" );
            }

        }
    });
    $("#dialog-TablaSupervisoresMOR_Rec" ).dialog({
        autoOpen: false,
        height: 350,
        width: 530,
        modal: true,

        resizable: false,
        buttons: {
            Cerrar: function() {
                $( this ).dialog( "close" );
            }

        }
    });
    
}
function crearTabla_Lista_Recaudadores(){
    jQuery("#listaRecaudadoresMOR_Rec").jqGrid({
        data: {},
        datatype: "local",
        height: "auto", 
        url:"clientArray1",
        width:'500',                
        rowNum: 10,
        rowList: [10,15],
        colNames:['D.N.I.','NOMBRES'],
        cellsubmit:'clientArray1',
        editurl:'clientArray1', 

        colModel:[
        {
            name:'dni',
            index:'id_cargo',
            width:15,
            align:'center'
        },

        {
            name:'nombre',
            index:'cargo',
            width:60,
            align:'center',
            key:true
        }
        ], 
        

        pager: "#plistaRecaudadoresMOR_Rec",
        viewrecords: true,
        groupingView : {
            groupField : ['dni']
        },
        caption: "LISTA DE RECAUDADORES"
    });
    $.addBtnImprimir("#listaRecaudadoresMOR_Rec");
}
function crearTabla_Lista_Supervisores(){
    jQuery("#listaSupervisoresMOR_Rec").jqGrid({
        data: {},
        datatype: "local",
        height: "auto", 
        url:"clientArray1",
        width:'500',                
        rowNum: 10,
        rowList: [10,15],
        colNames:['D.N.I.','NOMBRES'],
        cellsubmit:'clientArray1',
        editurl:'clientArray1', 

        colModel:[
        {
            name:'dni',
            index:'id_cargo',
            width:15,
            align:'center'
        },

        {
            name:'nombre',
            index:'cargo',
            width:60,
            align:'center',
            key:true
        }
        ], 
        

        pager: "#plistaSupervisoresMOR_Rec",
        viewrecords: true,
        groupingView : {
            groupField : ['dni']
        },
        caption: "LISTA DE RECAUDADORES"
    });
    $.addBtnImprimir("#listaSupervisoresMOR_Rec");
}
function after_ready_rec_mantenimiento_oficinas_recaudadoras(usuarioProvincia, usuarioDistrito){
    $("#btnNuevaOficinaMOR_Rec").button();
    estilizaBoton("#btnNuevaOficinaMOR_Rec",BTN.NUEVO);
    ajaxGeneral("cargarListaOficinasRecaudadoras.htm",{
        
            prov:usuarioProvincia, 
            dist:usuarioDistrito
       
    },function(){},
    function(datar){
        ejecutarSuccessDefault(datar, function(msg,datat){
            var dat=JSON.parse(datat);
            $("#listaOficinasMOR_Rec").clearGridData();
            $("#listaOficinasMOR_Rec").trigger('reloadGrid');                
            var lista_oficinas =dat;                                    
            if( lista_oficinas!=null){                      
                for(var i in  lista_oficinas){
                    lista_oficinas[i].cantidad="<input type='button' class=btnTr name='btn"+ lista_oficinas[i].cantidad+"cantidad_MOR_Rec' id='btn"+ lista_oficinas[i].cantidad+"cantidad_MOR_Rec' value='"+ lista_oficinas[i].cantidad+"' onclick=mostrarRecaudadoresMOR_Rec("+lista_oficinas[i].id+");  />";
                    lista_oficinas[i].cantidad2="<input type='button' class=btnTr name='btn"+ lista_oficinas[i].cantidad2+"cantidad2_MOR_Rec' id='btn"+ lista_oficinas[i].cantidad2+"cantidad2_MOR_Rec' value='"+ lista_oficinas[i].cantidad2+"' onclick=mostrarSupervisoresMOR_Rec("+lista_oficinas[i].id+");  />";
                    lista_oficinas[i].id="<input type='button' class=btnTr name='btn"+ lista_oficinas[i].id+"_MOR_Rec' id='btn"+ lista_oficinas[i].id+"_MOR_Rec' value='"+ lista_oficinas[i].id+"' onclick=actualizarMOR_Rec(this.value);  />";
                    lista_oficinas[i].habilitado = (lista_oficinas[i].habilitado == true ? "SI":"NO")
                }                                            
            } 
            $("#listaOficinasMOR_Rec").jqGrid('setGridParam',{
                data: lista_oficinas
            });                
            $("#listaOficinasMOR_Rec").trigger('reloadGrid');
        }, function(msg){},  function(msg){});
    }, function(){},function(){},false);
}

function actualizarMOR_Rec(id_of){
    var data={
        id_oficina: id_of
    };
    cargaDinamicoComercial($("#idFlujoMOR_Rec").val(),"accionMostrarOficinaRecaudacion","#divPadreMOR_Rec",data);
}

function mostrarRecaudadoresMOR_Rec(id_ofi){
    ajaxGeneral("cargarListaRecaudadores_x_Oficina.htm",{
        id_oficina:id_ofi
    },function(){
        $("#listaRecaudadoresMOR_Rec").clearGridData();
        $("#listaRecaudadoresMOR_Rec").trigger('reloadGrid');
    },function(datar){
        ejecutarSuccessDefault(datar,function(msg,datat){
            
            var lista_recaudadores=JSON.parse(datat);
            if(lista_recaudadores.length>0){
                $("#mensajeMORT").html("<span class='lbinfo2'>SE ENCONTRARON "+lista_recaudadores.length+" RECAUDADOR(ES) </span>");
                $("#listaRecaudadoresMOR_Rec").jqGrid('setGridParam',{
                    data: lista_recaudadores
                });
            } else{
                $("#mensajeMORT").html("<span class='lbinfo2'>NO SE ENCONTRARON  RECAUDADORES </span>");
                
            } 
            $("#listaRecaudadoresMOR_Rec").trigger('reloadGrid');
            
            $("#dialog-TablaRecaudadoresMOR_Rec").dialog("open");
            
        }, function(msg){
            $("#mensajeMORT").html(msg);
            $("#listaRecaudadoresMOR_Rec").trigger('reloadGrid');
            $("#dialog-TablaRecaudadoresMOR_Rec").dialog("open");
            
        }, function(msg){});
    }, function(){}, function(){}, false);
    
}

function mostrarSupervisoresMOR_Rec(id_ofi){
    ajaxGeneral("cargarListaSupervisores_x_Oficina.htm",{
        id_oficina:id_ofi
    },function(){
        $("#listaSupervisoresMOR_Rec").clearGridData();
        $("#listaSupervisoresMOR_Rec").trigger('reloadGrid');
    },function(datar){
        ejecutarSuccessDefault(datar,function(msg,datat){
            
            var lista_supervisores=JSON.parse(datat);
            if(lista_supervisores.length>0){
                $("#mensaje2MORT").html("<span class='lbinfo2'>SE ENCONTRARON "+lista_supervisores.length+" SUPERVISOR(ES) </span>");
                $("#listaSupervisoresMOR_Rec").jqGrid('setGridParam',{
                    data: lista_supervisores
                });
            } else{
                $("#mensaje2MORT").html("<span class='lbinfo2'>NO SE ENCONTRARON  RECAUDADORES </span>");
                
            } 
            $("#listaSupervisoresMOR_Rec").trigger('reloadGrid');
            
            $("#dialog-TablaSupervisoresMOR_Rec").dialog("open");
            
        }, function(msg){
            $("#mensaje2MORT").html(msg);
            $("#listaSupervisoresMOR_Rec").trigger('reloadGrid');
            $("#dialog-TablaSupervisoresMOR_Rec").dialog("open");
            
        }, function(msg){});
    }, function(){}, function(){}, false);
    
}

function crearTablaOficinasMOR_Rec(){
    var lastSel;
    
    jQuery("#listaOficinasMOR_Rec").jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',            
        height: 'auto',
        rownumbers: true,
        width:650,
        rowNum: 10,
        rowList: [10,20,40],  
        caption:"Mantenimiento de Oficinas de Recaudacion",
        colNames:['Id','PROVINCIA','DISTRITO','DESCRIPCION','RECAUDADORES','SUPERVISORES','HABILITADO'],
        colModel:[
        {
            name:'id',
            index:'id',
            width:1,
            align:'center'
        },

        {
            name:'provincia',
            index:'provincia',
            width:2,
            align:'center'
        },

        {
            name:'distrito',
            index:'distrito',
            width:2,
            align:'center'
        },

        {
            name:'descripcion',
            index:'descripcion',
            width:5,
            align:'center'
        },

        {
            name:'cantidad',
            index:'cantidad',
            width:1,
            align:'center'
        },

        {
            name:'cantidad2',
            index:'cantidad2',
            width:1,
            align:'center'
        },
        {
            name:'habilitado',
            index:'habilitado',
            width:1,
            align:'center'
        }
        ],
        pager: "#plistaOficinasMOR_Rec",
        viewrecords: true,
        sortname: 'id'
    });
    $.addBtnImprimir("#listaOficinasMOR_Rec");
    $.addFuncBuscar("#listaOficinasMOR_Rec");    
}
