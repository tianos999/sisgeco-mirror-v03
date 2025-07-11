/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function iniciaAsignaRolPredeterminado(){
    $("#btnBusUsuarioRPU_Seg").button();
    estilizaBoton("#btnBusUsuarioRPU_Seg", BTN.BUSCAR);
    $("#btnAsignarUsuarioRPU_Seg").button();
    estilizaBoton("#btnAsignarUsuarioRPU_Seg", BTN.AGREGAR);
    saltoSiguiente("#txtIdUsuarioRPU_Seg", "#btnBusUsuarioRPU_Seg");
    
    inicializaComponentesAsignaRoles();
    
}
function inicializaComponentesAsignaRoles(){
    
    $("#btnBusUsuarioRPU_Seg").click(function(){
        if ($.trim($("#txtIdUsuarioRPU_Seg").val()).length<0){
            setMensaje("#mensaje_RPU", "INGRESE ID DE USUARIO", 1);
        }
        else{
            buscarUsuarioARP_SEG();
        }
    })
    
    $("#btnAsignarUsuarioRPU_Seg").click(function(){
        if ($.trim($("#txtIdUsuarioRPU_Seg").val()).length==0){
            setMensaje("#mensaje_RPU", "INGRESE ID DE USUARIO", 3);
        }
        else{
            if ($.trim($("#idRolPreRPU_Seg").val()).length==0){
                setMensaje("#mensaje_RPU", "SELECCIONE UN ROL PREDETERMINADO PARA ASIGNAR", 3);
            }
            else{
                asignaRoles();
            }
        }
        
    })
    
    
    $("#txtIdUsuarioRPU_Seg").focus();
}


function asignaRoles(){
    var data = new Object();
    data.idUsuario= $("#txtIdUsuarioRPU_Seg").val();
    data.numRolPre= $("#idRolPreRPU_Seg").val();
    
    ajaxGeneral("asignarRoles.htm", data, function(){
        setMensaje("#mensaje_RPU", "ASIGNANDO ROL A USUARIO", 1);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,data){
            setMensaje("#mensaje_RPU", mensaje, 2);    
        }, function(mensaje){
            setMensaje("#mensaje_RPU", mensaje, 3);
            $("#idRolPreRPU_Seg").focus();
        } ,function(mensaje){
            setMensaje("#mensaje_RPU", mensaje, 4);
        } )
    }, function(){}, function(){
            $("#txtIdUsuarioRPU_Seg").focus();
    })
}

function buscarUsuarioARP_SEG(){
    var data = new Object();
    data.idUsuario= $("#txtIdUsuarioRPU_Seg").val().toUpperCase();
    
    
    ajaxGeneral("buscarUsuario.htm", data, function(){
        setMensaje("#mensaje_RPU", "BUSCANDO USUARIO", 1);
        adco("#btnAsignarUsuarioRPU_Seg",false);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,data){
            var dataJSON= JSON.parse(data);
            $("#txtNombreUsuarioRPU_Seg").val(dataJSON.usuario);
            if (dataJSON.flagHabilitado==true){
                adcoui("#btnAsignarUsuarioRPU_Seg",true);    
                setMensaje("#mensaje_RPU", mensaje, 1);      
                llenaListaRolPre();
                $("#idRolPreRPU_Seg").focus();
                
            }else{
                setMensaje("#mensaje_RPU", "USUARIO NO TIENE ESTADO HABILITADO", 3);        
                adcoui("#btnAsignarUsuarioRPU_Seg",false); 
                $("#txtIdUsuarioRPU_Seg").focus();
            }
        }, function(mensaje){
            setMensaje("#mensaje_RPU", mensaje,3);
            $("#txtIdUsuarioRPU_Seg").focus();
        });
    }, function(mensaje){
        setMensaje("#mensaje_RPU", mensaje,4);
    },function(){})
}

function llenaListaRolPre(){
    ajaxListaAutoComplete("listaRolesPredeterminados.htm", null, "#idRolPreRPU_Seg", "#desRolPreRPU_Seg", "#btnAsignarUsuarioRPU_Seg");
}