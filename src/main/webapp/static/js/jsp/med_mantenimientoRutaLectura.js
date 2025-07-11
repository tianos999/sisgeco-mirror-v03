function inicializar_med_mantenimientoRutaLectura(listaProvincias,usuarioProvincia,usuarioDistrito){
    crearComponentesMRL_Med(listaProvincias,usuarioProvincia,usuarioDistrito);        
}

function crearComponentesMRL_Med(listaProvincias,usuarioProvincia,usuarioDistrito){
    $("#btnNuevoMRL_Med").button();
    estilizaBoton("#btnNuevoMRL_Med", BTN.NUEVO);
    $("#btnBuscarMRL_Med").button();
    estilizaBoton("#btnBuscarMRL_Med", BTN.BUSCAR);
    crearTablaMRL_Med();
    asignarEventosMRL_Med();
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaMRL_Med",
        descCompProvincia : "#txtDescProvinciaMRL_Med",
        idCompDistrito : "#txtIdDistritoMRL_Med",
        descCompDistrito : "#txtDescDistritoMRL_Med",
        idCompSiguiente: "#btnBuscarMRL_Med",
        clickIguales : true
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}

function asignarEventosMRL_Med(){
    $("#btnNuevoMRL_Med").click(function(){
        var data=new Object();
        data.idCorrelRuta=-1;
        cargaDinamicoComercial($("#txtHFlujoMRL_Med").val(), "accionAdminRutaLectDetalle", "#divPadreMRL_Med", data);
    });
    
    $("#btnBuscarMRL_Med").click(function(){
        verificarDatosBuscarMRL_Med();
    });
}

function verificarDatosBuscarMRL_Med(){
    
    $("#listaLecMRL_Med").clearGridData();
    $("#listaLecMRL_Med").trigger('reloadGrid');
    $("#listaLecMRL_Med").setCaption("RUTAS DE LECTURA");  
    var compMRL_Cat = [
    {
        id:"#txtIdProvinciaMRL_Med" , 
        descripcion : "ID_PROVINCIA"
    },
    {
        id:"#txtIdDistritoMRL_Med" , 
        descripcion : "ID_DISTRITO"
    }          
    ];        
    var mensaje = evaluarCamposVacios(compMRL_Cat);
    if($.trim(mensaje).length!=0){
        $("#mensajeMRL_Med").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
    }else{
        buscarMRL_Med();            
    }
}

function buscarMRL_Med(){
    var dataToSend = {
        idProvincia:$("#txtIdProvinciaMRL_Med").val(),
        idDistrito:$("#txtIdDistritoMRL_Med").val()
    };
    
    $("#txtHIdProvinciaMRL_Med").val(dataToSend.idProvincia);
    $("#txtHIdDistritoMRL_Med").val(dataToSend.idDistrito);
    
    ajaxGeneral("buscarRutasLecturas_MRL.htm", dataToSend, 
        function(){
            $("#btnNuevoMRL_Med").button("option","disabled",true);
            setMensaje("#mensajeMRL_Med","BUSCANDO...",1);
        },
        function(datar){
            ejecutarSuccessDefault(datar, function(msg,data){
                $("#mensajeMRL_Med").html(msg);
                var listaRutasLect=JSON.parse(data);
                if(listaRutasLect!=null){                    
                    for(var i in listaRutasLect){
                        var n = listaRutasLect[i].id_corr_ruta;
                        var id = "000000000000"+n;                    
                        id= id.substr(id.length-12, 12);
                        listaRutasLect[i].id_corr_ruta="<input type='button' class=btnTr name='btn"+id+"_AUU_Cat' id='btn"+id+"_AUU_Cat' value='"+listaRutasLect[i].id_corr_ruta+"' onclick=actualizarRutaLect_MRL(this.value);  />";
                        listaRutasLect[i].isCerrada=eval(listaRutasLect[i].isCerrada)?"SI":"NO";
                        listaRutasLect[i].habilitado=eval(listaRutasLect[i].habilitado)?"SI":"NO";
                    }                        
                    $("#listaLecMRL_Med").jqGrid('setGridParam',{
                        data: listaRutasLect
                    });
                    $("#btnNuevoMRL_Med").button("option","disabled",false);       
                    $("#listaLecMRL_Med").setCaption("RUTAS DE LECTURA DE PROVINCIA: "+dataToSend.idProvincia+", DISTRITO: "+dataToSend.idDistrito);
                    $("#listaLecMRL_Med").trigger('reloadGrid');                    
                } 
            },
            function(msg){
                $("#mensajeMRL_Med").html(msg);    
                $("#btnNuevoMRL_Med").button("option","disabled",false);  
            },
            function(msg){
                $("#mensajeMRL_Med").html(msg);
                $("#btnNuevoMRL_Med").button("option","disabled",false);  
                                         
            });
        }, function(){},function(){},false);
}

function actualizarRutaLect_MRL(idCorrelRuta){
    var data={
        idCorrelRuta:idCorrelRuta
    };
    cargaDinamicoComercial($("#txtHFlujoMRL_Med").val(), "accionAdminRutaLectDetalle", "#divPadreMRL_Med", data);
}

function crearTablaMRL_Med(){
    jQuery("#listaLecMRL_Med").jqGrid({
        data: {},
        datatype: "local",
        height: 'auto',
        width:730,
        url:"clientArray",
        rowNum: 10,
        rowList: [10,20],
        colNames:['Id. Ruta','Ruta', 'Sector','Grupo','Ruta Cerrada','Nomb. Anterior','Fec. Alta','Fec. Baja','Habilitada'],
        cellsubmit:'clientArray',
        editurl:'clientArray', 
        colModel:[
        {
            name:'id_corr_ruta',
            index:'id_corr_ruta', 
            width:80,
            align:'center',sorttype:"int",
            search:true
        },

        {
            name:'ruta',
            index:'ruta', 
            width:90,
            align:'center', 
            sorttype:'integer'
        },

        {
            name:'Sector',
            index:'Sector', 
            width:70,
            align:'center',
            search:true, 
            sorttype:'integer'
        },

        {
            name:'Grupo',
            index:'Grupo', 
            width:70,
            align:'center',
            search:true, 
            sorttype:'integer'
        },

        {
            name:'isCerrada',
            index:'isCerrada',
            width:70 , 
            align:'center'
        },

        {
            name:'nombreAnterior',
            index:'nombreAnterior', 
            width:70,
            align:'center',
            search:true, 
            sorttype:'integer'
        },

        {
            name:'fechaAlta',
            index:'fechaAlta', 
            width:90,
            align:'center',
            search:true
        },

        {
            name:'fechaBaja',
            index:'fechaBaja', 
            width:90,
            align:'center',
            search:true
        },

        {
            name:'habilitado',
            index:'habilitado',
            width:70 , 
            align:'center'            
        }

        ],
        pager: "#plistaLecMRL_Med",
        viewrecords: true,
        sortname: 'id_corr_ruta',
        
        groupingView : {
            groupField : ['id_corr_ruta']
        },
        caption: "RUTAS DE LECTURA"
    });    
    $.addFuncBuscar("#listaLecMRL_Med");    
    $("#listaLecMRL_Med")[0].triggerToolbar();
    $.addBtnImprimir("#listaLecMRL_Med");
}