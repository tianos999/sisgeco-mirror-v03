/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializaAR_SEG(){
    $("#btnBusUsuarioAR_Seg").button();
    $("#btnGuardarAR_Seg").button();
    $("#btnAgreRolPreAR_Seg").button();
    $("#btnSalirAR_Seg").button();
    estilizaBoton("#btnBusUsuarioAR_Seg", BTN.BUSCAR);
    estilizaBoton("#btnGuardarAR_Seg", BTN.GUARDAR);
    estilizaBoton("#btnAgreRolPreAR_Seg", BTN.AGREGAR);
    estilizaBoton("#btnSalirAR_Seg", BTN.CANCELAR);
    inicializaComponentesAR_SEG();
//    saltoSiguiente("#txtIdUsuarioAR_SEG", "#btnBusUsuarioAR_Seg");
    
}


function after_ready_asignaRoles_SEG(){
    try{
        var dataArbolRoles= JSON.parse($("#div_dataArbolRoles").html());
        adco("#txtIdRolPadre_IRR",true);
        crearArbol("#arbolAR_SEG",dataArbolRoles,true);
        asociarClickDerechoRoles_SEG();
        $("#div_dataArbolRoles").html("");
        //CONTRAER LAS OPCIONES DEL ARBOL
        $("#arbolAR_SEG > div div").click();
    }catch(e){
        setMensaje("#mensaje_IRR", "No se encontraron Roles", 2);
    }
    ajaxListaAutoComplete("listaRolesPredeterminados.htm", null, "#txtidRolPreAR_SEG", "#txtdesRolPreAR_SEG", "#btnAgreRolPreAR_Seg",null,false,null,function(){
        $("#divPadreAR_SEG").show();
    });
    $("#divPadreAR_SEG").show();
    $("#txtIdUsuarioAR_SEG").focus();     
    
    cargaDataAutoComp(getUsuariosAR_SEG(), "#txtIdUsuarioAR_SEG", "#txtNombreUsuarioAR_SEG", "#txtidRolPreAR_SEG",function(){
        verificaBusquedaAR_SEG();
    },null,null,function(){
        obtenerUsuariosHabilitados("#txtIdUsuarioAR_SEG", "#txtNombreUsuarioAR_SEG", "#txtidRolPreAR_SEG",function(){
            verificaBusquedaAR_SEG();
        });
    });    
}


function inicializaComponentesAR_SEG(){
    $("#btnBusUsuarioAR_Seg").click(function(){
        verificaBusquedaAR_SEG();
    });
    
    $("#btnGuardarAR_Seg").click(function(){
        verificaAsignacionRolesAR_SEG();
    });
    
    $("#btnAgreRolPreAR_Seg").click(function(){
        agregarRolPre();
    });
    
    crearDialogMensajeConfirmacion("#dialog-GuardarAR_SEG", null, 
        function(){
            guardarAsignacionAR_SEG();
        },
        null,'\u00BFDESEA GUARDAR LA ASIGNACI\xF3N DE ROLES?');
  
    $("#btnSalirAR_Seg").click(function(){
        cerrarPestania();
    })    ;
    
}

function agregarRolPre(){
    if ($.trim($("#txtidRolPreAR_SEG").val()).length>0){
        var data =  {
            idRolPre : $.trim($("#txtidRolPreAR_SEG").val())
        };
        
        ajaxGeneral("buscarRolPreRoles.htm", data, function(){}, function(datar){
            ejecutarSuccessDefault(datar, function(mensaje,data){
                var roles= JSON.parse(data);
                marcaRoles(roles);
                
            },null);
        }, function(a,b, mensaje){
            setMensaje("#mensaje_IRR", mensaje, 1);
        }, function(){})
    }
}

function verificaBusquedaAR_SEG (){
    if ($.trim($("#txtIdUsuarioAR_SEG").val()).length<=0){
        setMensaje("#mensajeAR_SEG", "DEBE INGRESAR EL ID DE USUARIO", 3);
        limpiaRolesAR_SEG();
        $("#txtUsuarioAR_SEG").val("");
        adcoui("#btnGuardarAR_Seg",false);
        return;
    }
    buscarUsuarioAR_SEG();
}

function verificaAsignacionRolesAR_SEG(){
    if ($.trim($("#txtIdUsuarioAR_SEG").val()).length<=0){
        setMensaje("#mensajeAR_SEG", "Faltan Datos: ID USUARIO", 3);
        return;
    }
    else{
        $("#dialog-GuardarAR_SEG").dialog('open');
    }
}

function buscarUsuarioAR_SEG(){
    var data = new Object();
    data.idUsuario= $("#txtIdUsuarioAR_SEG").val().toUpperCase();
    
    ajaxGeneral("buscarUsuarioRoles.htm", data, function(){
        setMensaje("#mensajeAR_SEG", "BUSCANDO USUARIO...", 1);
        limpiaRolesAR_SEG();
        $("#btnBusUsuarioAR_Seg").button("option","disabled",true);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,data){
            var dataJSON= JSON.parse(data);
            $("#txtUsuarioAR_SEG").val(dataJSON.usuario);
            if (dataJSON.flagHabilitado==true){
                setMensaje("#mensajeAR_SEG", mensaje, 1);      
                adcoui("#btnGuardarAR_Seg",true);
            }else{
                setMensaje("#mensajeAR_SEG", "USUARIO NO TIENE ESTADO HABILITADO", 3);        
                adcoui("#btnGuardarAR_Seg",false);
                $("#txtIdUsuarioAR_SEG").focus();
            }
            var lstaRoles = dataJSON.lstaRolesUsuario;
            marcaRoles(lstaRoles);
            
            
        }, function(mensaje){
            adcoui("#btnGuardarAR_Seg",false);
            limpiaRolesAR_SEG();
            setMensaje("#mensajeAR_SEG", mensaje,3);
            $("#txtUsuarioAR_SEG").val("");
            $("#txtIdUsuarioAR_SEG").focus();
        });
    }, function(mensaje){        
        setMensaje("#mensajeAR_SEG", mensaje,4);
    },function(){
        $("#btnBusUsuarioAR_Seg").button("option","disabled",false);
    });
}

function guardarAsignacionAR_SEG(){
    var data = Object();
    
    var arrayRolesUsuario = [];
    arrayRolesUsuario = getDataFromArbolRolesAR();    
    data.idUsuario = $.trim($("#txtIdUsuarioAR_SEG").val()).toUpperCase();
    data.rolesUsuario = JSON.stringify(arrayRolesUsuario );    
    ajaxGeneral("asignarRolesUsuario.htm", data, function(){
        adcoui("#btnGuardarAR_Seg",false);
        setMensaje("#mensajeAR_SEG", "ASIGNANDO ROLES...",1);
    }, function(datar){
        ejecutarSuccessDefault(datar, function (mensaje,data){
            setMensaje("#mensajeAR_SEG", mensaje,2);
        }, function(mensaje){
            setMensaje("#mensajeAR_SEG", mensaje,3);
        }, function(mensaje){
            setMensaje("#mensajeAR_SEG", mensaje,4)
        });
    }, function(mensaje){
        setMensaje("#mensajeAR_SEG", mensaje,4);
    }, function(){
        adcoui("#btnGuardarAR_Seg",true);
    })
}

function getDataFromArbolRolesAR(){
    var listTmp= [];
    listTmp =  devolverTodosMarcados("#arbolAR_SEG");
    var list = [];
    for(var i in listTmp){
        var roles = {};
        roles.idRol = listTmp[i];
        list.push(roles);
    }
    return list;
}

function marcaRoles(listaRoles){
    for (var i in listaRoles){
        marcarSeleccionado(listaRoles[i].idRol);
    }   
}

function limpiaRolesAR_SEG(){
    $("#arbolAR_SEG input:checkbox:checked").each(function(indice,valor){
        mdch(valor,false);
    });
}

function asociarClickDerechoRoles_SEG(){
    $("#arbolAR_SEG .minimizable").each(function(indice,valor){
        $(valor).children().first().contextMenu('clickDerechoRoles', {
            bindings: {
                'menuMDRoles_M': function(t) {
                    cd_marcarTodosAbajo_SEG($(t).attr("id"));
                },
                'menuMDRoles_D': function(t) {
                    cd_desmarcarTodosAbajo_SEG($(t).attr("id"));
                }
            }
        })
    });
}

function cd_marcarTodosAbajo_SEG(id){
    var ArrayClickear = cd_marcardesmarcarBusqueda_SEG(id,1);
    for(var i in ArrayClickear){
        marcarSeleccionado(ArrayClickear[i]);
    }
}
function cd_desmarcarTodosAbajo_SEG(id){
    var ArrayClickear = cd_marcardesmarcarBusqueda_SEG(id,2);
    for(var i in ArrayClickear){
        desmarcarSeleccionado(ArrayClickear[i]);
    }
}
function cd_marcardesmarcarBusqueda_SEG(id,opcion){
    var div_padre=$("#"+id).parent().attr("id"),div_padretemp,selector;
    var ArrayClickear = new Array();
    switch(opcion){
        case 1:
            selector = "#"+div_padre+" :input[type=checkbox]";
            break;
        case 2:
            selector = "#"+div_padre+" input:checkbox:checked";
            break;
    }
    $(selector).each(function(indice,valor){
        div_padretemp = $(valor).parent();
        if(!$(div_padretemp).hasClass("minimizable")){
            ArrayClickear.push(parseInt($(valor).attr("id").substring(6)));
        }
    });
    return ArrayClickear;
}
