/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
function inicia_cat_mantenimientoSectorDesague(){
    crearComponentesMSD_Cat();
    asignarEventosMSD_Cat();
    crearTablaSectorMSD_Cat();
}

function crearComponentesMSD_Cat(){
    $("#btnNuevoSectorMSD_Cat").button();
    estilizaBoton("#btnNuevoSectorMSD_Cat", BTN.NUEVO);        
}

function asignarEventosMSD_Cat(){
    $("#btnNuevoSectorMSD_Cat").click(function(){
        cargaDinamicoComercial($("#idFlujoMSD_Cat").val(), "accionRegistrarSector", "#divPadreSectorMSD_Cat");                    
    }); 
}

function editarSectorMSD_Cat(idProvincia, idDistrito, numSector){               
    cargaDinamicoComercial($("#idFlujoMSD_Cat").val(),'accionActualizarSector','#divPadreSectorMSD_Cat',{
        numSector:numSector, 
        idProvincia:idProvincia, 
        idDistrito:idDistrito
    });
}

function crearTablaSectorMSD_Cat(){
    var tabla = "#listSectorMSD_Cat";
    var pie = "#plistSectorMSD_Cat";    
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
        caption: 'Sector Desague',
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
    })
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

function inicia_cat_mantenimientoSectorDesagueDetalle(esNuevo, listaProvincias, usuarioProvincia,usuarioDistrito){    
    crearComponentesMSDD_Cat();        
    if(esNuevo){
        asignarEventosNuevoMSDD_Cat(listaProvincias, usuarioProvincia,usuarioDistrito);
        $("#txtIdProvinciaMSDD_Cat").focus(); 
        $("#tituloMSD_CAT").html("NUEVO SECTOR DE DESAG&Uuml;E");
    }else{
        asignarEventosNoNuevoMSDD_Cat();
        $("#txtDescSectorMSDD_Cat").focusEnd(); 
    }    
}

function asignarEventosNuevoMSDD_Cat(listaProvincias, usuarioProvincia,usuarioDistrito){
    saltoSiguiente("#txtDescSectorMSDD_Cat", "#btnGuardarMSDD_Cat", "num_car");
    $("#btnRegresarMSDD_Cat").click(function(){
        regresarMSDD_Cat();           
    });
    
    $("#chkHabilitadoMSDD_Cat").click(function(){
        if($("#chkHabilitadoMSDD_Cat").is(":checked")){
            $("#lblHabilitadoMSDD_Cat").html("SI");
        } else{
            $("#lblHabilitadoMSDD_Cat").html("NO");
        }
    });
    
    $("#btnGuardarMSDD_Cat").click(function(){   
        var prueba = [
        {
            id:"#txtDescProvinciaMSDD_Cat",
            descripcion:"PROVINCIA"
        },
        {
            id:"#txtDescDistritoMSDD_Cat",
            descripcion:"DISTRITO"
        },
        {
            id:"#txtDescSectorMSDD_Cat",
            descripcion:"DESCRIPCI&Oacute;N"
        }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            setMensaje("#mensajeMSDD_Cat","CAMPOS FALTANTES: "+mensaje, 3 );              
            $("#txtIdProvinciaMSDD_Cat").focus();            
        }
        else{
            $("#dialog-guardarMSDD_Cat").dialog("open");
        }           
    });     
    
    /*Campos editables
    cargaDataAutoComp(listaProvincias, "#txtIdProvinciaMSDD_Cat", "#txtDescProvinciaMSDD_Cat", "#txtIdDistritoMSDD_Cat", 
        function(idProvincia){
            obtenerDistritosUsuario(idProvincia, "#txtIdDistritoMSDD_Cat", "#txtDescDistritoMSDD_Cat", "#txtDescSectorMSDD_Cat");
        });    
    */
   
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,   
        idCompProvincia : "#txtIdProvinciaMSDD_Cat",
        descCompProvincia : "#txtDescProvinciaMSDD_Cat",
        idCompDistrito : "#txtIdDistritoMSDD_Cat",
        descCompDistrito : "#txtDescDistritoMSDD_Cat",            
        idCompSiguiente : "#txtDescSectorMSDD_Cat"
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    
    //    adcoui("#btnEliminarMSDD_Cat", false);
    //    $("#btnEliminarMSDD_Cat").unbind();
    limitarCajaTexto("#txtDescSectorMSDD_Cat", 100);
}

function asignarEventosNoNuevoMSDD_Cat(){
    saltoSiguiente("#txtDescSectorMSDD_Cat", "#btnGuardarMSDD_Cat", "num_car");
    $("#btnRegresarMSDD_Cat").click(function(){
        regresarMSDD_Cat();       
    });
    
    $("#chkHabilitadoMSDD_Cat").click(function(){
        if($("#chkHabilitadoMSDD_Cat").is(":checked")){
            $("#lblHabilitadoMSDD_Cat").html("SI");
        } else{
            $("#lblHabilitadoMSDD_Cat").html("NO");
        }
    });
    
    $("#btnGuardarMSDD_Cat").click(function(){   
        var prueba = [
        {
            id:"#txtDescSectorMSDD_Cat",
            descripcion:"SECTOR"
        }           
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            setMensaje("#mensajeMSDD_Cat","CAMPOS FALTANTES: "+mensaje, 3 ); 
            $("#txtDescSectorMSDD_Cat").focusEnd();             
        }
        else{
            $("#dialog-guardarMSDD_Cat").dialog("open");
        }           
    });     
    
    //    $("#btnEliminarMSDD_Cat").click(function(){                     
    //        $("#dialog-eliminarMSDD_Cat").dialog("open");            
    //    });
    limitarCajaTexto("#txtDescSectorMSDD_Cat", 100);    
}

function crearComponentesMSDD_Cat(){
    $("#btnRegresarMSDD_Cat").button();
    $("#btnGuardarMSDD_Cat").button();
    //    $("#btnEliminarMSDD_Cat").button();
    estilizaBoton("#btnGuardarMSDD_Cat", BTN.GUARDAR);
    //    estilizaBoton("#btnEliminarMSDD_Cat", BTN.ELIMINAR);
    estilizaBoton("#btnRegresarMSDD_Cat", BTN.ATRAS_REGRESAR);    
    
    //    crearDialogMensajeConfirmacion("#dialog-eliminarMSDD_Cat", null,
    //        function(){
    //            eliminarMSDD_Cat();
    //            $("#dialog-eliminarMSDD_Cat").dialog("close");
    //        },
    //        null,"\u00BF Seguro que desea eliminar el Sector de Desague ?");
        
    crearDialogMensajeConfirmacion("#dialog-guardarMSDD_Cat", null,
        function(){
            guardarMSDD_Cat();
        },
        null,"\u00BF Seguro que desea guardar el sector de desag&uuml;e ?");
}

function regresarMSDD_Cat(){
    cargaDinamicoComercial($("#idFlujoMSDD_Cat").val(), "regresar", "#divPadreSectorMSD_Cat");     
}

function guardarMSDD_Cat(){
    var dataPost ={
        esNuevo:$("#esNuevoMSDD_Cat").val(),
        idProvincia:$("#txtIdProvinciaMSDD_Cat").val(),
        idDistrito:$("#txtIdDistritoMSDD_Cat").val(),
        descripcion:$("#txtDescSectorMSDD_Cat").val(),
        numSector:$("#txtNumSectorMSDD_Cat").val(),
        habilitado:$("#chkHabilitadoMSDD_Cat").is(":checked")
    };    
    var exito = false;
    ajaxGeneral("guardarSectorDesague.htm", dataPost, function(){
        adcoui("#btnGuardarMSDD_Cat", false);
        //        adcoui("#btnEliminarMSDD_Cat", false);
        adcoui("#btnRegresarMSDD_Cat", false);
    }, function(datar){
        ejecutarSuccessDefault(datar,  function(mensaje, data){
            exito = true;
            setMensaje("#mensajeMSDD_Cat", mensaje,0);
            
            setTimeout(function(){
                regresarMSDD_Cat();
            }, T_NORMAL);
        },  function(mensaje){
            setMensaje("#mensajeMSDD_Cat", mensaje,0);
        },  function(mensaje){
            setMensaje("#mensajeMSDD_Cat", mensaje,0);
        });
    },  function(a,b,errorThrow){
        setMensaje("#mensajeMSDD_Cat", errorThrow,0);
    }, function(){
        adcoui("#btnRegresarMSDD_Cat", !exito); 
        adcoui("#btnGuardarMSDD_Cat", !exito);
    });
}

//function eliminarMSDD_Cat(){
//    var dataPost ={};    
//    var exito = false;
//    ajaxGeneral(".htm", dataPost, function(){
//        adcoui("#btnGuardarMSDD_Cat", false);
//        adcoui("#btnEliminarMSDD_Cat", false);
//        adcoui("#btnRegresarMSDD_Cat", false);
//    }, function(datar){
//        ejecutarSuccessDefault(datar,  function(data, mensaje){
//            exito = true;            
//            setTimeout(function(){
//                regresarMSDD_Cat();
//            }, T_NORMAL);
//        },  function(mensaje){
//            setMensaje("#mensajeMSDD_Cat", mensaje,0);
//        },  function(mensaje){
//            setMensaje("#mensajeMSDD_Cat", mensaje,0);
//        });
//    },  function(a,b,errorThrow){
//        setMensaje("#mensajeMSDD_Cat", errorThrow,0);
//    }, function(){
//        adcoui("#btnRegresarMSDD_Cat", !exito); 
//        adcoui("#btnEliminarMSDD_Cat", !exito);
//    });
//}