function inicia_cat_mantenimientoSectorAgua(){
    crearComponentesMSA_Cat();
    asignarEventosMSA_Cat();
    crearTablaSectorMSA_Cat();
}

function crearComponentesMSA_Cat(){
    $("#btnNuevoSectorMSA_Cat").button();
    estilizaBoton("#btnNuevoSectorMSA_Cat", BTN.NUEVO);
	
	
	$("#btnImportarSectorMSA_Cat").button();
	estilizaBoton("#btnImportarSectorMSA_Cat", BTN.NUEVO);
	$("#btnImportarSectorMSA_Cat").click(function (){
			importarSectorAguaCatastro();
	});
}

function importarSectorAguaCatastro(){
    var data= new Object();
	data.numZonaSend = '';
	data.idTipoZonaSend = '';
	data.descripcionZonaSend = '';
    cargaDinamicoComercial($("#idFlujoMSA_Cat").val(),"accionAdministrarSectorAguaCatastroImportar","#divPadreSectorMSA_Cat",data);
}

function asignarEventosMSA_Cat(){
    $("#btnNuevoSectorMSA_Cat").click(function(){
        cargaDinamicoComercial($("#idFlujoMSA_Cat").val(), "accionRegistrarSector", "#divPadreSectorMSA_Cat");
    }); 
}

function editarSectorMSA_Cat(idProvincia, idDistrito, numSector){               
    cargaDinamicoComercial($("#idFlujoMSA_Cat").val(),'accionActualizarSector','#divPadreSectorMSA_Cat',{
        numSector:numSector, 
        idProvincia:idProvincia, 
        idDistrito:idDistrito
    });
}

function crearTablaSectorMSA_Cat(){
    var tabla = "#listSectorMSA_Cat";
    var pie = "#plistSectorMSA_Cat";    
    var c = ['ID SECTOR','NUM SECTOR', 'PROVINCIA','ID PROVINCIA','DISTRITO','ID DISTRITO','DESCRIPCI&Oacute;N', 'HABILITADO'];
    var cm = [{
        name:'id',
        index:'id',
        width:2,
        key:true,
        align:'center', 
        hidden:true
    },{
        name:'acc',
        index:'acc',
        width:3,
        align:'center'
    },{
        name:'provincia',
        index:'provincia',
        width:3,
        align:'center'
    },{
        name:'idProvincia',
        index:'idProvincia',
        width:2,
        align:'center', 
        hidden:true
    },
    {
        name:'distrito',
        index:'distrito',
        width:3,
        align:'center'
    },
    {
        name:'idDistrito',
        index:'idDistrito',
        width:2,
        align:'center', 
        hidden:true
    },{
        name:'desc',
        index:'desc',
        width:8,
        align:'center'
    },{
        name:'habilitado',
        index:'habilitado',
        width:3,
        align:'center'
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:550,
        caption: 'Sector Agua',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        
        pager: pie, 
        rownumbers:true
    });
    $(tabla).navGrid(pie, {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addFuncBuscar(tabla);               
    $(tabla).trigger('reloadGrid');
    $(tabla)[0].triggerToolbar();
    $.addBtnImprimir(tabla);
}

function inicia_cat_mantenimientoSectorAguaDetalle(esNuevo, listaProvincias,usuarioProvincia,usuarioDistrito){    
    crearComponentesMSAD_Cat();        
    if(esNuevo){
        asignarEventosNuevoMSAD_Cat(listaProvincias, usuarioProvincia,usuarioDistrito);
        $("#tituloMSA_CAT").html("NUEVO SECTOR DE AGUA");
    }else{
        asignarEventosNoNuevoMSAD_Cat();
        $("#txtDescSectorMSAD_Cat").focusEnd(); 
    }    
}

function asignarEventosNuevoMSAD_Cat(listaProvincias, usuarioProvincia,usuarioDistrito){
    saltoSiguiente("#txtDescSectorMSAD_Cat", "#btnGuardarMSAD_Cat", "num_car");
    $("#btnRegresarMSAD_Cat").click(function(){
        regresarMSAD_Cat();           
    });
    
    $("#chkHabilitadoMSAD_Cat").click(function(){
        if($("#chkHabilitadoMSAD_Cat").is(":checked")){
            $("#lblHabilitadoMSAD_Cat").html("SI");
        } else{
            $("#lblHabilitadoMSAD_Cat").html("NO");
        }
    });
    
    $("#btnGuardarMSAD_Cat").click(function(){   
        var prueba = [
        {
            id:"#txtDescProvinciaMSAD_Cat",
            descripcion:"PROVINCIA"
        },
        {
            id:"#txtDescDistritoMSAD_Cat",
            descripcion:"DISTRITO"
        },
        {
            id:"#txtDescSectorMSAD_Cat",
            descripcion:"DESCRIPCION"
        }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            setMensaje("#mensajeMSAD_Cat","CAMPOS FALTANTES: "+mensaje, 3 );              
            $("#txtIdProvinciaMSAD_Cat").focus();            
        }
        else{
            $("#dialog-guardarMSAD_Cat").dialog("open");
        }           
    });     
    
   
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,   
        idCompProvincia : "#txtIdProvinciaMSAD_Cat",
        descCompProvincia : "#txtDescProvinciaMSAD_Cat",
        idCompDistrito : "#txtIdDistritoMSAD_Cat",
        descCompDistrito : "#txtDescDistritoMSAD_Cat",            
        idCompSiguiente : "#txtDescSectorMSAD_Cat"
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    //    adcoui("#btnEliminarMSAD_Cat", false);
    //    $("#btnEliminarMSAD_Cat").unbind();
    limitarCajaTexto("#txtDescSectorMSAD_Cat", 100);
}

function asignarEventosNoNuevoMSAD_Cat(){
    saltoSiguiente("#txtDescSectorMSAD_Cat", "#btnGuardarMSAD_Cat", "num_car");
    $("#btnRegresarMSAD_Cat").click(function(){
        regresarMSAD_Cat();       
    });
    
    $("#chkHabilitadoMSAD_Cat").click(function(){
        if($("#chkHabilitadoMSAD_Cat").is(":checked")){
            $("#lblHabilitadoMSAD_Cat").html("SI");
        } else{
            $("#lblHabilitadoMSAD_Cat").html("NO");
        }
    });
    
    $("#btnGuardarMSAD_Cat").click(function(){   
        var prueba = [
        {
            id:"#txtDescSectorMSAD_Cat",
            descripcion:"SECTOR"
        }           
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            setMensaje("#mensajeMSAD_Cat","CAMPOS FALTANTES: "+mensaje, 3 ); 
            $("#txtDescSectorMSAD_Cat").focusEnd();             
        }
        else{
            $("#dialog-guardarMSAD_Cat").dialog("open");
        }           
    });     
    
    //    $("#btnEliminarMSAD_Cat").click(function(){                     
    //        $("#dialog-eliminarMSAD_Cat").dialog("open");            
    //    });
    limitarCajaTexto("#txtDescSectorMSAD_Cat", 100);    
}

function crearComponentesMSAD_Cat(){
    $("#btnRegresarMSAD_Cat").button();
    $("#btnGuardarMSAD_Cat").button();
    //    $("#btnEliminarMSAD_Cat").button();
    estilizaBoton("#btnGuardarMSAD_Cat", BTN.GUARDAR);
    //    estilizaBoton("#btnEliminarMSAD_Cat", BTN.ELIMINAR);
    estilizaBoton("#btnRegresarMSAD_Cat", BTN.ATRAS_REGRESAR);    
    
    //    crearDialogMensajeConfirmacion("#dialog-eliminarMSAD_Cat", null,
    //        function(){
    //            eliminarMSAD_Cat();
    //            $("#dialog-eliminarMSAD_Cat").dialog("close");
    //        },
    //        null,"\u00BF Seguro que desea eliminar el Sector de Agua ?");
        
    crearDialogMensajeConfirmacion("#dialog-guardarMSAD_Cat", null,
        function(){
            guardarMSAD_Cat();
        },
        null,"\u00BF Seguro que desea guardar el Sector de Agua ?");
}

function regresarMSAD_Cat(){
    cargaDinamicoComercial($("#idFlujoMSAD_Cat").val(), "regresar", "#divPadreSectorMSA_Cat");     
}

function guardarMSAD_Cat(){
    var dataPost ={
        esNuevo:$("#esNuevoMSAD_Cat").val(),
        idProvincia:$("#txtIdProvinciaMSAD_Cat").val(),
        idDistrito:$("#txtIdDistritoMSAD_Cat").val(),
        descripcion:$("#txtDescSectorMSAD_Cat").val(),
        numSector:$("#txtNumSectorMSAD_Cat").val(),
        habilitado:$("#chkHabilitadoMSAD_Cat").is(":checked")
    };    
    var exito = false;
    ajaxGeneral("guardarSectorAgua.htm", dataPost, function(){
        adcoui("#btnGuardarMSAD_Cat", false);
        //        adcoui("#btnEliminarMSAD_Cat", false);
        adcoui("#btnRegresarMSAD_Cat", false);
    }, function(datar){
        ejecutarSuccessDefault(datar,  function(mensaje, data){
            exito = true;
            setMensaje("#mensajeMSAD_Cat", mensaje,0);
            
            setTimeout(function(){
                regresarMSAD_Cat();
            }, T_NORMAL);
        },  function(mensaje){
            setMensaje("#mensajeMSAD_Cat", mensaje,0);
        },  function(mensaje){
            setMensaje("#mensajeMSAD_Cat", mensaje,0);
        });
    },  function(a,b,errorThrow){
        setMensaje("#mensajeMSAD_Cat", errorThrow,0);
    }, function(){
        adcoui("#btnRegresarMSAD_Cat", !exito); 
        adcoui("#btnGuardarMSAD_Cat", !exito);
    });
}

//function eliminarMSAD_Cat(){
//    var dataPost ={};    
//    var exito = false;
//    ajaxGeneral(".htm", dataPost, function(){
//        adcoui("#btnGuardarMSAD_Cat", false);
//        adcoui("#btnEliminarMSAD_Cat", false);
//        adcoui("#btnRegresarMSAD_Cat", false);
//    }, function(datar){
//        ejecutarSuccessDefault(datar,  function(data, mensaje){
//            exito = true;            
//            setTimeout(function(){
//                regresarMSAD_Cat();
//            }, T_NORMAL);
//        },  function(mensaje){
//            setMensaje("#mensajeMSAD_Cat", mensaje,0);
//        },  function(mensaje){
//            setMensaje("#mensajeMSAD_Cat", mensaje,0);
//        });
//    },  function(a,b,errorThrow){
//        setMensaje("#mensajeMSAD_Cat", errorThrow,0);
//    }, function(){
//        adcoui("#btnRegresarMSAD_Cat", !exito); 
//        adcoui("#btnEliminarMSAD_Cat", !exito);
//    });
//}