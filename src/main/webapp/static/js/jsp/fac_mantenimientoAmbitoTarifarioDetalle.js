function inicializar_fac_mantenimientoAmbitoTarifarioDetalle(){
    crearComponentesMATD_Fac();
    asignarEventosMATD_Fac();    
//    if(miIdAmbitoTarifario!=null && miIdAmbitoTarifario!=""){
//        $("#btnEliminarMATD_Fac").button("option","disabled",false);
//        $("#btnNuevaCategoriaMATD_Fac").button("option","disabled",false);
//        $("#idAmbitoTarifarioMATD_Fac").val(miIdAmbitoTarifario);

//        esNuevoMATD_Fac = false;
//        ajaxGeneral("buscarAmbitoTarifario.htm", {
//            idAmbitoTarifario: $("#idAmbitoTarifarioMATD_Fac").val()
//        }, function(){
//            $("#mensajeRS_Cat").html("<span class='lbinfo2'>BUSCANDO...</span>");
//            bloqueaContenedor('#divMATD_FAC');
//        },
//        function(datar){
//            ejecutarSuccessDefault(datar,function(msg,data){
//                bloqueaContenedor('#divMATD_FAC');
//                $("#mensajeMATD_Fac").html(msg);
//                var datar = JSON.parse(data);
//                $('#txtIdAmbitoTarifarioMTA_Fac').val(datar.idAmbitoTarifario);
//                $('#txtCargoFijoMATD_Fac').val(datar.cargoFijo);
//                $('#txtDescripcionMATD_Fac').val(datar.descripcion); 
//                var listaCategorias = datar.listTO_AmbitoTarifaCategoria;
//                for(var i in listaCategorias){
//                    listaCategorias[i].ambitoTarifarioCategoria=
//                        "<input type='button' class='btnTr' id='btnIdAmbitoTarifaMTD_Fac_"+listaCategorias[i].ambitoTarifarioCategoria+"' onclick='cargaAmbitoTarifarioCategoria("+listaCategorias[i].ambitoTarifarioCategoria+")' value='"+listaCategorias[i].ambitoTarifarioCategoria+"'>";
//                }
//                crearTablaMATD_Fac(listaCategorias);
//            },function(msg){
//                $("#mensajeMATD_Fac").html(msg);
//            },function(msg){
//                $("#mensajeMATD_Fac").html(msg);
//            });
//        },function(){},function(){
//            desbloqueaContenedor('#divMATD_FAC');
//        },false);
//        $("#tituloMATD_Fac").html("Actualizar Ambito tarifario");
//    }
    
    
}

function asignarEventosMATD_Fac(){
    saltoSiguiente("#txtCargoFijoMATD_Fac", "#txtDescripcionMATD_Fac",'num',2);
    saltoSiguiente("#txtDescripcionMATD_Fac", "#btnGuardarMATD_Fac",'num_car',2);
    $("#btnGuardarMATD_Fac").click(function(){
        var cargoFijo = $("#txtCargoFijoMATD_Fac").val();
        if(cargoFijo.length == 0){
            $("#mensajeMATD_Fac").html("<span class='lbFracaso'>CAMPOS FALTANTES: CARGO_FIJO</span>");
            $("#txtCargoFijoMATD_Fac").focus();    
        }
        else{            
            if($("#idAmbitoTarifarioMATD_Fac").val().length>0){
                $("#dialog-ConfirmaModificarMATD_Fac").dialog("open");
            }else{
                $("#dialog-ConfirmaGuardarMATD_Fac").dialog("open");
            }
        }
    });
    $("#btnEliminarMATD_Fac").click(function(){
        $("#dialog-ConfirmaEliminarMATD_Fac").dialog("open");
    });
    $("#btnCancelarMATD_Fac").click(function(){
        cargaDinamicoComercial($("#idFlujoMATD_Fac").val(), "accionMantenimientoAmbitoTarifario", "#divMAT_Fac");
    });
    $("#btnNuevaCategoriaMATD_Fac").click(function(){
        var data = {
            idAmbitoTarifario : $("#idAmbitoTarifarioMATD_Fac").val(),
            descAmbitoTarifario : $("#txtDescripcionMATD_Fac").val()
        };
        cargaDinamicoComercial($("#idFlujoMATD_Fac").val(), "accionNuevoMantenimientoAmbitoTarifaRango", "#divMATD_FAC",data);                    
    });
}
function guardarAmbitoTarifarioMATD_Fac(){        
    var url ="guardarAmbitoTarifario.htm"    
    var data = {        
        idAmbitoTarifario: $("#idAmbitoTarifarioMATD_Fac").val(), 
        cargoFijo: $("#txtCargoFijoMATD_Fac").val(), 
        descripcion: $("#txtDescripcionMATD_Fac").val()
    }                           
    ajaxGeneral(url, data, function(){
        setMensaje("#mensajeMATD_Fac", "GUARDANDO AMBITO TARIFARIO", 1);
        adcoui("#btnGuardarMATD_Fac", false);        
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){ 
            setMensaje("#mensajeMATD_Fac", msg, 0);
            $("#idAmbitoTarifarioMATD_Fac").val(data);
            $("#txtIdAmbitoTarifarioMTA_Fac").val(data);  
            adcoui("#btnNuevaCategoriaMATD_Fac", true);
            adcoui("#btnEliminarMATD_Fac", true);
        }
        ,function(msg){                     
            setMensaje("#mensajeMATD_Fac", msg, 0);
        }, function(msg){
            setMensaje("#mensajeMATD_Fac", msg, 0);
        });
    },function(a,b,msg){
        setMensaje("#mensajeMATD_Fac", msg, 0);
    },function(){
        adcoui("#btnGuardarMATD_Fac", true);
    }, false);
}

function actualizarAmbitoTarifarioMATD_Fac(){        
    var url ="actualizarAmbitoTarifario.htm"    
    var data = {        
        idAmbitoTarifario: $("#idAmbitoTarifarioMATD_Fac").val(), 
        cargoFijo: $("#txtCargoFijoMATD_Fac").val(), 
        descripcion: $("#txtDescripcionMATD_Fac").val()
    }                           
    ajaxGeneral(url, data, function(){
        setMensaje("#mensajeMATD_Fac", "ACTUALIZANDO EL AMBITO TARIFARIO", 1);
        adcoui("#btnGuardarMATD_Fac", false);  
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            setMensaje("#mensajeMATD_Fac", msg, 0);          
        }
        ,function(msg){                     
            setMensaje("#mensajeMATD_Fac", msg, 0);
        }, function(msg){
            setMensaje("#mensajeMATD_Fac", msg, 0);
        });
    }
    ,function(a,b,msg){
        setMensaje("#mensajeMATD_Fac", msg, 0);
    },function(){
        adcoui("#btnGuardarMATD_Fac", true);
    }, false);
}

function adbotonesMATD_Fac(boo){
    adcoui("#btnGuardarMATD_Fac", boo);
    adcoui("#btnEliminarMATD_Fac", boo);
    adcoui("#btnCancelarMATD_Fac", boo);
    adcoui("#btnNuevaCategoriaMATD_Fac", boo);
}

function eliminarAmbitoTarifarioMATD_Fac(){
    var idAmbitoTarifario = $("#idAmbitoTarifarioMATD_Fac").val();      
    ajaxGeneral("deshabilitarAmbitoTarifario.htm", {
        idAmbitoTarifario: idAmbitoTarifario
    }, function(){
        adbotonesMATD_Fac(false);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){            
            $("#mensajeMATD_Fac").html("<span class='lbFracaso'>"+ msg+"</span>");
            setTimeout(function(){
                cargaDinamicoComercial($("#idFlujoMATD_Fac").val(), "accionMantenimientoAmbitoTarifario", "#divMATD_FAC");                    
            }, T_NORMAL);
        }
        ,function(msg){                     
            $("#mensajeMATD_Fac").html(msg);
            adbotonesMATD_Fac(true);
        }, function(msg){
            $("#mensajeMATD_Fac").html(msg);
            adbotonesMATD_Fac(true);
        })
    }, function(){
        adbotonesMATD_Fac(true);
    },function(){        
        }, false);
}

function crearComponentesMATD_Fac(){
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMATD_Fac", null,
        function(){
            guardarAmbitoTarifarioMATD_Fac();
        },null,"&#191; ESTA SEGURO QUE DESEA GUARDAR EL AMBITO TARIFARIO?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaModificarMATD_Fac", null,
        function(){
            actualizarAmbitoTarifarioMATD_Fac();
        },null,"&#191; ESTA SEGURO QUE DESEA MODIFICAR EL AMBITO TARIFARIO ?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaEliminarMATD_Fac", null,
        function(){
            eliminarAmbitoTarifarioMATD_Fac();
        },null,"&#191; ESTA SEGURO QUE DESEA DESHABILITAR EL AMBITO TARIFARIO ?");                      
    crearTablaMATD_Fac("#tablaCategoriasMATD_Fac","#ptablaCategoriasMATD_Fac");
    $("#btnGuardarMATD_Fac").button();
    $("#btnEliminarMATD_Fac").button();
    $("#btnCancelarMATD_Fac").button();
    $("#btnNuevaCategoriaMATD_Fac").button();
    estilizaBoton("#btnGuardarMATD_Fac", BTN.GUARDAR);
    estilizaBoton("#btnEliminarMATD_Fac", BTN.ELIMINAR);
    estilizaBoton("#btnCancelarMATD_Fac", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnNuevaCategoriaMATD_Fac", BTN.AGREGAR);
    $("#txtCargoFijoMATD_Fac").focus();    
    if($("#idAmbitoTarifarioMATD_Fac").val().length===0){
        adcoui("#btnEliminarMATD_Fac", false);
        adcoui("#btnNuevaCategoriaMATD_Fac", false);
    }    
}

function crearTablaMATD_Fac(tabla, pie){    
    var c = ['ID','ID','CATEGOR&iacute;A'];
    var cm = [{
        name:'id',
        index:'id',
        width:3,
        align:'center',  
        sorttype:'int',
        hidden:true
    },{
        name:'acc',
        index:'acc',
        width:1,
        align:'center'
    },{
        name:'descripcion',
        index:'descripcion',
        width:4,
        align:'center'
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:320,
        sortname:'id',
        caption: 'Categorias',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        pager: pie
    });
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
}

function cargaAmbitoTarifarioCategoria(idAmbitoTarifarioCategoria){
    var data = {        
        idAmbitoTarifarioCategoria :idAmbitoTarifarioCategoria               
    }
    cargaDinamicoComercial($("#idFlujoMATD_Fac").val(), "accionActualizarAmbitoTarifaRango", "#divMATD_FAC",data);                    
}