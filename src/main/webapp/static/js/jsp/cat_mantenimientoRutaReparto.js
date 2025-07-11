function inicializar_cat_mantenimientoRutaReparto(){
    $("#btn_NuevaRutasReparto_MRR").click(function(){
        var data=new Object();
        data.idCorrelRuta=-1;
        cargaDinamicoComercial($("#id_flujoMRR").val(), "accionAdminRutaRepartoDetalle", "#cat_Mant_Tabla_RutasReparto", data);
    });
    $("#btn_BuscarRuta_MRR").click(function(){
        

        
        var compMRL_Cat = [
        {
            id:"#txtId_Provincia_MRR" , 
            descripcion : "PROVINCIA"
        },

        {
            id:"#txtId_Distrito_MRR" , 
            descripcion : "DISTRITO"
        }          
        ];
        
        var mensaje = evaluarCamposVacios(compMRL_Cat);

        if($.trim(mensaje).length!=0){
            $("#mensaje_MRR").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }else{
           
            ajaxGeneral("buscarRutasReparto.htm", {
                idProvincia:$("#txtId_Provincia_MRR").val(),
                idDistrito:$("#txtId_Distrito_MRR").val()
            }, 
            function(){
                $("#btn_NuevaRutasReparto_MRR").button("option","disabled",true);
                adcoui("#btn_BuscarRuta_MRR", false);
                setMensaje("#mensaje_MRR","BUSCANDO...",1);                
            },
            function(datar){
                ejecutarSuccessDefault(datar, function(msg,data){
                    $("#mensaje_MRR").html(msg);
                    var listaRutasReparto=JSON.parse(data);
                    
                    if(listaRutasReparto!=null){                    
                        for(var i in listaRutasReparto){
                            listaRutasReparto[i].id_corr_ruta="<input type='button' class=btnTr name='btn"+listaRutasReparto[i].id_corr_ruta+"_AUU_Cat' id='btn"+listaRutasReparto[i].id_corr_ruta+"_AUU_Cat' value='"+listaRutasReparto[i].id_corr_ruta+"' onclick=actualizarRutaReparto_MRR(this.value);  />";
                            listaRutasReparto[i].habilitado=eval(listaRutasReparto[i].habilitado)?"SI":"NO";
                        }  
                        $("#lista_MantTabRutaReparto_MRR").clearGridData();
                        $("#lista_MantTabRutaReparto_MRR").jqGrid('setGridParam',{
                            data: listaRutasReparto
                        });
                        $("#btn_NuevaRutasReparto_MRR").button("option","disabled",false);       
                        $("#lista_MantTabRutaReparto_MRR").trigger('reloadGrid');                    
                    } 
                },
                function(msg){
                    $("#mensaje_MRR").html(msg);    
                    $("#btn_NuevaRutasReparto_MRR").button("option","disabled",false);  
                },
                function(msg){
                    $("#mensaje_MRR").html(msg);
                    $("#btn_NuevaRutasReparto_MRR").button("option","disabled",false);  
                                         
                });
            }, function(){},function(){
                adcoui("#btn_BuscarRuta_MRR", true);
            },false);
        }
    });
    
 
}
function actualizarRutaReparto_MRR(idCorrelRuta){
    var data=new Object();
    data.idCorrelRuta=idCorrelRuta;
    data.idProvincia=$("#txtId_Provincia_MRR").val();
    data.idDistrito=$("#txtId_Distrito_MRR").val();
    cargaDinamicoComercial($("#id_flujoMRR").val(), "accionAdminRutaRepartoDetalle", "#cat_Mant_Tabla_RutasReparto", data);
}
function after_ready_med_mantenimientoRutaReparto(listaProvincias,usuarioProvincia,
    usuarioDistrito,usuarioZonal){
    $("#btn_NuevaRutasReparto_MRR").button();
    estilizaBoton("#btn_NuevaRutasReparto_MRR", BTN.NUEVO);
    $("#btn_BuscarRuta_MRR").button();
    estilizaBoton("#btn_BuscarRuta_MRR", BTN.BUSCAR);
    

    jQuery("#lista_MantTabRutaReparto_MRR").jqGrid({
        data: {},
        datatype: "local",
        height: 'auto',
        url:"clientArray",
        
        rowNum: 15,
        rowList: [15],
        colNames:['Id. Ruta','Ruta', 'Sector','Grupo','Nomb. Anterior','Fec. Alta','Fec. Baja','Habilitada'],
        cellsubmit:'clientArray',
        editurl:'clientArray', 
        colModel:[
        {
            name:'id_corr_ruta',
            index:'id_corr_ruta', 
            width:50,
            align:'center',
            search:false
        },

        {
            name:'ruta',
            index:'ruta', 
            width:50,
            sorttype:"int",
            align:'center'
        },

        {
            name:'Sector',
            index:'Sector', 
            width:50,
            align:'center',
            sorttype:"int",
            search:false
        },

        {
            name:'Grupo',
            index:'Grupo', 
            width:50,
            align:'center',
            sorttype:"int",
            search:false
        },


        {
            name:'nombreAnterior',
            index:'nombreAnterior', 
            width:90,
            editable:false,
            align:'center',
            sorttype:"int",
            search:true
        },

        {
            name:'fechaAlta',
            index:'fechaAlta', 
            width:70,
            editable:false,
            align:'center',
            search:false
        },
        {
            name:'fechaBaja',
            index:'fechaBaja', 
            width:70,
            editable:false,
            align:'center',
            search:false
        },

        {
            name:'habilitado',
            index:'habilitado',
            width:60 , 
            align:'center',
            editable:true, 
            edittype:"checkbox", 
            editoptions: {
                value:"SI:NO"
            }
        }

        ],
        pager: "#plista_MantTabRutaReparto_MRR",
        viewrecords: true,
        sortname: 'id',        
        groupingView : {
            groupField : ['id']
        },
        caption: "MANTENIMIENTO DE RUTAS DE REPARTO"
    }).navGrid('#plista_MantTabRutaReparto_MRR', {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addFuncBuscar("#lista_MantTabRutaReparto_MRR");    
    $("#lista_MantTabRutaReparto_MRR")[0].triggerToolbar();
    $.addBtnImprimir("#lista_MantTabRutaReparto_MRR");
    
       var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito : usuarioDistrito,
        idCompProvincia : "#txtId_Provincia_MRR",
        descCompProvincia : "#txtDesc_Provincia_MRR",
        idCompDistrito : "#txtId_Distrito_MRR",
        descCompDistrito : "#txtDesc_Distrito_MRR",
        idCompSiguiente: "#btn_BuscarRuta_MRR",
        clickIguales : true
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
